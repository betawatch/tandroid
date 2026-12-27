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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ch8 extends d6 {
    public final /* synthetic */ rh8 a;

    public ch8(rh8 rh8Var) {
        this.a = rh8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x020e  */
    @Override // d6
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
        rh8 rh8Var = this.a;
        int i6 = rh8Var.b;
        if (i == -1) {
            if (rh8Var.W0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                rh8Var.V0(false);
            }
            rh8Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (rh8Var.getParentActivity() != null) {
                pj6 pj6Var = new pj6(rh8Var.getParentActivity(), null);
                String M0 = qo6.M0(2131747124, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new pk((byte) 2, this, qo6.M0(2131747122, null)), indexOf, lastIndexOf - 1, 33);
                }
                pj6Var.setText(spannableStringBuilder);
                pj6Var.setTextSize(1, 16.0f);
                qsd.G(pj6Var, ord.e5, null);
                qsd.C(pj6Var, ord.f5, null);
                pj6Var.setPadding(an.M(23.0f), 0, an.M(23.0f), 0);
                pj6Var.setMovementMethod(new wm((byte) 0));
                qsd.X(pj6Var, ord.d5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rh8Var.getParentActivity());
                alertDialog$Builder.n(pj6Var);
                String M02 = qo6.M0(2131747123, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M02;
                alertDialog$Builder.g(qo6.M0(2131751964, null), null);
                rh8Var.showDialog(dfVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                rh8Var.M1(false);
                return;
            }
            if (i6 == 7) {
                rh8Var.N1[rh8Var.M1].h(null);
                return;
            }
            s28 s28Var = new s28(this, (byte) 14);
            us4 us4Var = new us4(this, s28Var, false, (byte) 18);
            if (i6 == 4) {
                if (rh8Var.f) {
                    obj = rh8Var.h1;
                } else if (rh8Var.Y0()) {
                    return;
                } else {
                    obj = rh8Var.c0[0].getText().toString();
                }
                rh8Var.F1.c(rh8Var.I, obj, null, null, null, null, null, null, null, null, s28Var, us4Var);
            } else if (i6 == 3) {
                if (rh8Var.f) {
                    i5 = ((e) rh8Var).currentAccount;
                    str = mfe.h(i5).f().phone;
                } else {
                    if (rh8Var.Y0()) {
                        return;
                    }
                    str = rh8Var.c0[1].getText().toString() + rh8Var.c0[2].getText().toString();
                }
                rh8Var.F1.c(rh8Var.I, str, null, null, null, null, null, null, null, null, s28Var, us4Var);
            } else if (i6 == 2) {
                if (!rh8Var.s1.isEmpty() || rh8Var.Y0()) {
                    return;
                }
                String str2 = rh8Var.a;
                if (str2 == null || str2.equals(rh8Var.n1())) {
                    rh8Var.finishFragment();
                    return;
                }
                if (!rh8Var.z0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", rh8Var.c0[0].getText().toString());
                        jSONObject.put("street_line2", rh8Var.c0[1].getText().toString());
                        jSONObject.put("post_code", rh8Var.c0[2].getText().toString());
                        jSONObject.put("city", rh8Var.c0[3].getText().toString());
                        jSONObject.put("state", rh8Var.c0[4].getText().toString());
                        jSONObject.put("country_code", rh8Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = rh8Var.A1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = rh8Var.B1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    rh8Var.F1.c(rh8Var.I, null, jSONObject != null ? jSONObject.toString() : null, rh8Var.J, null, rh8Var.m1, rh8Var.n1, rh8Var.o1, null, null, s28Var, us4Var);
                }
                jSONObject = null;
                hashMap = rh8Var.A1;
                if (hashMap != null) {
                }
                hashMap2 = rh8Var.B1;
                if (hashMap2 != null) {
                }
                rh8Var.F1.c(rh8Var.I, null, jSONObject != null ? jSONObject.toString() : null, rh8Var.J, null, rh8Var.m1, rh8Var.n1, rh8Var.o1, null, null, s28Var, us4Var);
            } else if (i6 == 1) {
                if (!c(s28Var, us4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                nvc nvcVar = new nvc();
                nvcVar.purpose = new t2c((byte) 1);
                q2c q2cVar = new q2c();
                q2cVar.code = rh8Var.c0[0].getText().toString();
                nvcVar.verification = q2cVar;
                i2 = ((e) rh8Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(nvcVar, new rw0(this, s28Var, us4Var, nvcVar, (byte) 14));
                i3 = ((e) rh8Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) rh8Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            rh8Var.Y1(true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0303  */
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
    public final boolean c(s28 s28Var, us4 us4Var) {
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
        rh8 rh8Var = this.a;
        int[] iArr = rh8Var.y;
        boolean[] zArr = rh8Var.x0;
        char c4 = 0;
        if (!rh8Var.s1.isEmpty() || rh8Var.Y0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        mga mgaVar = null;
        ?? r15 = 1;
        if (rh8Var.y0) {
            rh8Var.y0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    rh8Var.c0[i5].setErrorText(qo6.M0(2131747014, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? qo6.D0().S0(rh8Var.e0[c4].getText().toString(), r15, r15) : rh8Var.c0[c4].getText().toString();
                        String S02 = zArr[r15] ? qo6.D0().S0(rh8Var.e0[r15].getText().toString(), r15, r15) : rh8Var.c0[r15].getText().toString();
                        String S03 = zArr[c5] ? qo6.D0().S0(rh8Var.e0[c5].getText().toString(), r15, r15) : rh8Var.c0[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            rh8Var.K1(rh8Var.c0[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rh8Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = qo6.a0("PassportNameCheckAlert", null, 2131747068, objArr);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.X = a0;
                            dfVar.V = qo6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(qo6.M0(2131751277, null), new ej(this, S0, S02, S03, s28Var, us4Var, (byte) 4));
                            alertDialog$Builder.g(qo6.M0(2131751258, null), new qi(this, i3, (byte) 18));
                            rh8Var.showDialog(dfVar);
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
        String str = rh8Var.a;
        if (str == null || str.equals(rh8Var.n1())) {
            rh8Var.finishFragment();
            return r16;
        }
        try {
            if (rh8Var.z0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(rh8Var.w1);
                if (rh8Var.I.native_names) {
                    if (rh8Var.u0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", rh8Var.e0[r16].getText().toString());
                        hashMap3.put("middle_name_native", rh8Var.e0[r17].getText().toString());
                        hashMap3.put("last_name_native", rh8Var.e0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", rh8Var.c0[r16].getText().toString());
                        hashMap3.put("middle_name_native", rh8Var.c0[r17].getText().toString());
                        hashMap3.put("last_name_native", rh8Var.c0[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", rh8Var.c0[r16].getText().toString());
                hashMap3.put("middle_name", rh8Var.c0[r17].getText().toString());
                hashMap3.put("last_name", rh8Var.c0[c].getText().toString());
                hashMap3.put("birth_date", rh8Var.c0[i].getText().toString());
                hashMap3.put("gender", rh8Var.x);
                hashMap3.put("country_code", rh8Var.s);
                hashMap3.put("residence_country_code", rh8Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new sv7(this, (byte) 6));
                    int size = arrayList.size();
                    for (int i6 = r16; i6 < size; i6++) {
                        String str2 = (String) arrayList.get(i6);
                        jSONObject.put(str2, hashMap3.get(str2));
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
            jSONObject = null;
            jSONObject2 = null;
        }
        if (rh8Var.J != null) {
            HashMap hashMap4 = new HashMap(rh8Var.x1);
            hashMap4.put("document_no", rh8Var.c0[7].getText().toString());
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
            jSONObject2 = new JSONObject();
            try {
                ArrayList arrayList2 = new ArrayList(hashMap4.keySet());
                Collections.sort(arrayList2, new sv7(this, (byte) 7));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = rh8Var.A1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = rh8Var.B1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            yg8 yg8Var = rh8Var.F1;
            e8c e8cVar = rh8Var.I;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            e8c e8cVar2 = rh8Var.J;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            mga mgaVar2 = rh8Var.n1;
            ArrayList arrayList3 = rh8Var.o1;
            mga mgaVar3 = rh8Var.p1;
            linearLayout = rh8Var.j0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                mgaVar = rh8Var.q1;
            }
            yg8Var.c(e8cVar, null, jSONObject3, e8cVar2, jSONObject4, null, mgaVar2, arrayList3, mgaVar3, mgaVar, s28Var, us4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = rh8Var.A1;
        if (hashMap != null) {
        }
        hashMap2 = rh8Var.B1;
        if (hashMap2 != null) {
        }
        yg8 yg8Var2 = rh8Var.F1;
        e8c e8cVar3 = rh8Var.I;
        if (jSONObject == null) {
        }
        e8c e8cVar22 = rh8Var.J;
        if (jSONObject2 == null) {
        }
        mga mgaVar22 = rh8Var.n1;
        ArrayList arrayList32 = rh8Var.o1;
        mga mgaVar32 = rh8Var.p1;
        linearLayout = rh8Var.j0;
        if (linearLayout != null) {
            mgaVar = rh8Var.q1;
        }
        yg8Var2.c(e8cVar3, null, jSONObject3, e8cVar22, jSONObject4, null, mgaVar22, arrayList32, mgaVar32, mgaVar, s28Var, us4Var);
        return r17;
    }
}
