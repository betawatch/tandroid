// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class g98 extends c6 {
    public final /* synthetic */ u98 a;

    public g98(u98 u98Var) {
        this.a = u98Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x020e  */
    @Override // c6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        JSONObject jSONObject;
        HashMap hashMap;
        HashMap hashMap2;
        String str;
        int i5;
        String obj;
        u98 u98Var = this.a;
        int i6 = u98Var.b;
        if (i == -1) {
            if (u98Var.W0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                u98Var.V0(false);
            }
            u98Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (u98Var.getParentActivity() != null) {
                kd6 kd6Var = new kd6(u98Var.getParentActivity(), null);
                String M0 = ki6.M0(2131747124, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new jj(this, ki6.M0(2131747122, null), (byte) 3), indexOf, lastIndexOf - 1, 33);
                }
                kd6Var.setText(spannableStringBuilder);
                kd6Var.setTextSize(1, 16.0f);
                cke.G(kd6Var, aje.e5, null);
                cke.C(kd6Var, aje.f5, null);
                kd6Var.setPadding(nm.M(23.0f), 0, nm.M(23.0f), 0);
                kd6Var.setMovementMethod(new jm((byte) 0));
                cke.X(kd6Var, aje.d5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u98Var.getParentActivity());
                alertDialog$Builder.n(kd6Var);
                String M02 = ki6.M0(2131747123, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M02;
                alertDialog$Builder.g(ki6.M0(2131751964, null), null);
                u98Var.showDialog(zeVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                u98Var.M1(false);
                return;
            }
            if (i6 == 7) {
                u98Var.N1[u98Var.M1].h(null);
                return;
            }
            su7 su7Var = new su7(this, (byte) 16);
            jf4 jf4Var = new jf4(this, su7Var, false, (byte) 22);
            if (i6 == 4) {
                if (u98Var.f) {
                    obj = u98Var.h1;
                } else if (u98Var.Y0()) {
                    return;
                } else {
                    obj = u98Var.c0[0].getText().toString();
                }
                u98Var.F1.p(u98Var.I, obj, null, null, null, null, null, null, null, null, su7Var, jf4Var);
            } else if (i6 == 3) {
                if (u98Var.f) {
                    i5 = ((e) u98Var).currentAccount;
                    str = b6f.h(i5).f().phone;
                } else {
                    if (u98Var.Y0()) {
                        return;
                    }
                    str = u98Var.c0[1].getText().toString() + u98Var.c0[2].getText().toString();
                }
                u98Var.F1.p(u98Var.I, str, null, null, null, null, null, null, null, null, su7Var, jf4Var);
            } else if (i6 == 2) {
                if (!u98Var.s1.isEmpty() || u98Var.Y0()) {
                    return;
                }
                String str2 = u98Var.a;
                if (str2 == null || str2.equals(u98Var.n1())) {
                    u98Var.finishFragment();
                    return;
                }
                if (!u98Var.z0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", u98Var.c0[0].getText().toString());
                        jSONObject.put("street_line2", u98Var.c0[1].getText().toString());
                        jSONObject.put("post_code", u98Var.c0[2].getText().toString());
                        jSONObject.put("city", u98Var.c0[3].getText().toString());
                        jSONObject.put("state", u98Var.c0[4].getText().toString());
                        jSONObject.put("country_code", u98Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = u98Var.A1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = u98Var.B1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    u98Var.F1.p(u98Var.I, null, jSONObject != null ? jSONObject.toString() : null, u98Var.J, null, u98Var.m1, u98Var.n1, u98Var.o1, null, null, su7Var, jf4Var);
                }
                jSONObject = null;
                hashMap = u98Var.A1;
                if (hashMap != null) {
                }
                hashMap2 = u98Var.B1;
                if (hashMap2 != null) {
                }
                u98Var.F1.p(u98Var.I, null, jSONObject != null ? jSONObject.toString() : null, u98Var.J, null, u98Var.m1, u98Var.n1, u98Var.o1, null, null, su7Var, jf4Var);
            } else if (i6 == 1) {
                if (!c(su7Var, jf4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                snd sndVar = new snd();
                sndVar.purpose = new yyb((byte) 1);
                vyb vybVar = new vyb();
                vybVar.code = u98Var.c0[0].getText().toString();
                sndVar.verification = vybVar;
                i2 = ((e) u98Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(sndVar, new rv0(this, su7Var, jf4Var, sndVar, (byte) 14));
                i3 = ((e) u98Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) u98Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            u98Var.Y1(true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0304  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(su7 su7Var, jf4 jf4Var) {
        ?? r16;
        int i;
        char c;
        ?? r17;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        HashMap hashMap;
        HashMap hashMap2;
        LinearLayout linearLayout;
        char c2;
        int i2;
        char c3;
        boolean z;
        int i3;
        u98 u98Var = this.a;
        int[] iArr = u98Var.y;
        boolean[] zArr = u98Var.x0;
        char c4 = 0;
        if (!u98Var.s1.isEmpty() || u98Var.Y0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        r6a r6aVar = null;
        ?? r15 = 1;
        if (u98Var.y0) {
            u98Var.y0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    u98Var.c0[i5].setErrorText(ki6.M0(2131747014, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? ki6.D0().S0(u98Var.e0[c4].getText().toString(), r15, r15) : u98Var.c0[c4].getText().toString();
                        String S02 = zArr[r15] ? ki6.D0().S0(u98Var.e0[r15].getText().toString(), r15, r15) : u98Var.c0[r15].getText().toString();
                        String S03 = zArr[c5] ? ki6.D0().S0(u98Var.e0[c5].getText().toString(), r15, r15) : u98Var.c0[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            u98Var.K1(u98Var.c0[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u98Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = ki6.a0("PassportNameCheckAlert", null, 2131747068, objArr);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.X = a0;
                            zeVar.V = ki6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(ki6.M0(2131751277, null), new ui(this, S0, S02, S03, su7Var, jf4Var, (byte) 4));
                            alertDialog$Builder.g(ki6.M0(2131751258, null), new oi(this, i3, (byte) 18));
                            u98Var.showDialog(zeVar);
                        }
                        z2 = z;
                        i5 = i3 + 1;
                        c4 = c2;
                        r15 = z;
                        c5 = c3;
                        i4 = i2;
                    }
                }
                c2 = c4;
                i2 = i4;
                c3 = c5;
                z = r15;
                i3 = i5;
                i5 = i3 + 1;
                c4 = c2;
                r15 = z;
                c5 = c3;
                i4 = i2;
            }
            boolean z3 = c4;
            i = i4;
            c = c5;
            r17 = r15;
            r16 = z3;
            if (z2) {
                return z3;
            }
        } else {
            r16 = 0;
            i = 3;
            c = 2;
            r17 = 1;
        }
        String str = u98Var.a;
        if (str == null || str.equals(u98Var.n1())) {
            u98Var.finishFragment();
            return r16;
        }
        try {
            if (u98Var.z0) {
                jSONObject2 = null;
            } else {
                HashMap hashMap3 = new HashMap(u98Var.w1);
                if (u98Var.I.native_names) {
                    if (u98Var.u0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", u98Var.e0[r16].getText().toString());
                        hashMap3.put("middle_name_native", u98Var.e0[r17].getText().toString());
                        hashMap3.put("last_name_native", u98Var.e0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", u98Var.c0[r16].getText().toString());
                        hashMap3.put("middle_name_native", u98Var.c0[r17].getText().toString());
                        hashMap3.put("last_name_native", u98Var.c0[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", u98Var.c0[r16].getText().toString());
                hashMap3.put("middle_name", u98Var.c0[r17].getText().toString());
                hashMap3.put("last_name", u98Var.c0[c].getText().toString());
                hashMap3.put("birth_date", u98Var.c0[i].getText().toString());
                hashMap3.put("gender", u98Var.x);
                hashMap3.put("country_code", u98Var.s);
                hashMap3.put("residence_country_code", u98Var.w);
                jSONObject2 = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new yk7(this, (byte) 7));
                    int size = arrayList.size();
                    for (int i6 = r16; i6 < size; i6++) {
                        String str2 = (String) arrayList.get(i6);
                        jSONObject2.put(str2, hashMap3.get(str2));
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
            jSONObject = null;
            jSONObject2 = null;
        }
        if (u98Var.J != null) {
            HashMap hashMap4 = new HashMap(u98Var.x1);
            hashMap4.put("document_no", u98Var.c0[7].getText().toString());
            if (iArr[r16] != 0) {
                Locale locale = Locale.US;
                Integer valueOf = Integer.valueOf(iArr[c]);
                Integer valueOf2 = Integer.valueOf(iArr[r17]);
                Integer valueOf3 = Integer.valueOf(iArr[r16]);
                Object[] objArr2 = new Object[i];
                objArr2[r16] = valueOf;
                objArr2[r17] = valueOf2;
                objArr2[c] = valueOf3;
                hashMap4.put("expiry_date", String.format(locale, "%02d.%02d.%d", objArr2));
            } else {
                hashMap4.put("expiry_date", "");
            }
            jSONObject = new JSONObject();
            try {
                ArrayList arrayList2 = new ArrayList(hashMap4.keySet());
                Collections.sort(arrayList2, new yk7(this, (byte) 8));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = u98Var.A1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = u98Var.B1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            l01 l01Var = u98Var.F1;
            cnc cncVar = u98Var.I;
            String jSONObject3 = jSONObject2 == null ? jSONObject2.toString() : null;
            cnc cncVar2 = u98Var.J;
            String jSONObject4 = jSONObject == null ? jSONObject.toString() : null;
            r6a r6aVar2 = u98Var.n1;
            ArrayList arrayList3 = u98Var.o1;
            r6a r6aVar3 = u98Var.p1;
            linearLayout = u98Var.j0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                r6aVar = u98Var.q1;
            }
            l01Var.p(cncVar, null, jSONObject3, cncVar2, jSONObject4, null, r6aVar2, arrayList3, r6aVar3, r6aVar, su7Var, jf4Var);
            return r17;
        }
        jSONObject = null;
        hashMap = u98Var.A1;
        if (hashMap != null) {
        }
        hashMap2 = u98Var.B1;
        if (hashMap2 != null) {
        }
        l01 l01Var2 = u98Var.F1;
        cnc cncVar3 = u98Var.I;
        if (jSONObject2 == null) {
        }
        cnc cncVar22 = u98Var.J;
        if (jSONObject == null) {
        }
        r6a r6aVar22 = u98Var.n1;
        ArrayList arrayList32 = u98Var.o1;
        r6a r6aVar32 = u98Var.p1;
        linearLayout = u98Var.j0;
        if (linearLayout != null) {
            r6aVar = u98Var.q1;
        }
        l01Var2.p(cncVar3, null, jSONObject3, cncVar22, jSONObject4, null, r6aVar22, arrayList32, r6aVar32, r6aVar, su7Var, jf4Var);
        return r17;
    }
}
