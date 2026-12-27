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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cg8 extends d6 {
    public final /* synthetic */ rg8 a;

    public cg8(rg8 rg8Var) {
        this.a = rg8Var;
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
        rg8 rg8Var = this.a;
        int i6 = rg8Var.b;
        if (i == -1) {
            if (rg8Var.W0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                rg8Var.V0(false);
            }
            rg8Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (rg8Var.getParentActivity() != null) {
                nj6 nj6Var = new nj6(rg8Var.getParentActivity(), null);
                String M0 = oo6.M0(2131747124, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new pk((byte) 2, this, oo6.M0(2131747122, null)), indexOf, lastIndexOf - 1, 33);
                }
                nj6Var.setText(spannableStringBuilder);
                nj6Var.setTextSize(1, 16.0f);
                hrd.G(nj6Var, fqd.e5, null);
                hrd.C(nj6Var, fqd.f5, null);
                nj6Var.setPadding(an.M(23.0f), 0, an.M(23.0f), 0);
                nj6Var.setMovementMethod(new wm((byte) 0));
                hrd.X(nj6Var, fqd.d5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rg8Var.getParentActivity());
                alertDialog$Builder.n(nj6Var);
                String M02 = oo6.M0(2131747123, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M02;
                alertDialog$Builder.g(oo6.M0(2131751964, null), null);
                rg8Var.showDialog(dfVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                rg8Var.M1(false);
                return;
            }
            if (i6 == 7) {
                rg8Var.N1[rg8Var.M1].h(null);
                return;
            }
            e28 e28Var = new e28(this, (byte) 14);
            ts4 ts4Var = new ts4(this, e28Var, false, (byte) 18);
            if (i6 == 4) {
                if (rg8Var.f) {
                    obj = rg8Var.h1;
                } else if (rg8Var.Y0()) {
                    return;
                } else {
                    obj = rg8Var.c0[0].getText().toString();
                }
                rg8Var.F1.c(rg8Var.I, obj, null, null, null, null, null, null, null, null, e28Var, ts4Var);
            } else if (i6 == 3) {
                if (rg8Var.f) {
                    i5 = ((e) rg8Var).currentAccount;
                    str = aee.h(i5).f().phone;
                } else {
                    if (rg8Var.Y0()) {
                        return;
                    }
                    str = rg8Var.c0[1].getText().toString() + rg8Var.c0[2].getText().toString();
                }
                rg8Var.F1.c(rg8Var.I, str, null, null, null, null, null, null, null, null, e28Var, ts4Var);
            } else if (i6 == 2) {
                if (!rg8Var.s1.isEmpty() || rg8Var.Y0()) {
                    return;
                }
                String str2 = rg8Var.a;
                if (str2 == null || str2.equals(rg8Var.n1())) {
                    rg8Var.finishFragment();
                    return;
                }
                if (!rg8Var.z0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", rg8Var.c0[0].getText().toString());
                        jSONObject.put("street_line2", rg8Var.c0[1].getText().toString());
                        jSONObject.put("post_code", rg8Var.c0[2].getText().toString());
                        jSONObject.put("city", rg8Var.c0[3].getText().toString());
                        jSONObject.put("state", rg8Var.c0[4].getText().toString());
                        jSONObject.put("country_code", rg8Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = rg8Var.A1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = rg8Var.B1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    rg8Var.F1.c(rg8Var.I, null, jSONObject != null ? jSONObject.toString() : null, rg8Var.J, null, rg8Var.m1, rg8Var.n1, rg8Var.o1, null, null, e28Var, ts4Var);
                }
                jSONObject = null;
                hashMap = rg8Var.A1;
                if (hashMap != null) {
                }
                hashMap2 = rg8Var.B1;
                if (hashMap2 != null) {
                }
                rg8Var.F1.c(rg8Var.I, null, jSONObject != null ? jSONObject.toString() : null, rg8Var.J, null, rg8Var.m1, rg8Var.n1, rg8Var.o1, null, null, e28Var, ts4Var);
            } else if (i6 == 1) {
                if (!c(e28Var, ts4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                fuc fucVar = new fuc();
                fucVar.purpose = new m1c((byte) 1);
                j1c j1cVar = new j1c();
                j1cVar.code = rg8Var.c0[0].getText().toString();
                fucVar.verification = j1cVar;
                i2 = ((e) rg8Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(fucVar, new rw0(this, e28Var, ts4Var, fucVar, (byte) 14));
                i3 = ((e) rg8Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) rg8Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            rg8Var.Y1(true, true);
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
    public final boolean c(e28 e28Var, ts4 ts4Var) {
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
        rg8 rg8Var = this.a;
        int[] iArr = rg8Var.y;
        boolean[] zArr = rg8Var.x0;
        char c4 = 0;
        if (!rg8Var.s1.isEmpty() || rg8Var.Y0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        nfa nfaVar = null;
        ?? r15 = 1;
        if (rg8Var.y0) {
            rg8Var.y0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    rg8Var.c0[i5].setErrorText(oo6.M0(2131747014, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? oo6.D0().S0(rg8Var.e0[c4].getText().toString(), r15, r15) : rg8Var.c0[c4].getText().toString();
                        String S02 = zArr[r15] ? oo6.D0().S0(rg8Var.e0[r15].getText().toString(), r15, r15) : rg8Var.c0[r15].getText().toString();
                        String S03 = zArr[c5] ? oo6.D0().S0(rg8Var.e0[c5].getText().toString(), r15, r15) : rg8Var.c0[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            rg8Var.K1(rg8Var.c0[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rg8Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = oo6.a0("PassportNameCheckAlert", null, 2131747068, objArr);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.X = a0;
                            dfVar.V = oo6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(oo6.M0(2131751277, null), new ej(this, S0, S02, S03, e28Var, ts4Var, (byte) 4));
                            alertDialog$Builder.g(oo6.M0(2131751258, null), new qi(this, i3, (byte) 18));
                            rg8Var.showDialog(dfVar);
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
        String str = rg8Var.a;
        if (str == null || str.equals(rg8Var.n1())) {
            rg8Var.finishFragment();
            return r16;
        }
        try {
            if (rg8Var.z0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(rg8Var.w1);
                if (rg8Var.I.native_names) {
                    if (rg8Var.u0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", rg8Var.e0[r16].getText().toString());
                        hashMap3.put("middle_name_native", rg8Var.e0[r17].getText().toString());
                        hashMap3.put("last_name_native", rg8Var.e0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", rg8Var.c0[r16].getText().toString());
                        hashMap3.put("middle_name_native", rg8Var.c0[r17].getText().toString());
                        hashMap3.put("last_name_native", rg8Var.c0[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", rg8Var.c0[r16].getText().toString());
                hashMap3.put("middle_name", rg8Var.c0[r17].getText().toString());
                hashMap3.put("last_name", rg8Var.c0[c].getText().toString());
                hashMap3.put("birth_date", rg8Var.c0[i].getText().toString());
                hashMap3.put("gender", rg8Var.x);
                hashMap3.put("country_code", rg8Var.s);
                hashMap3.put("residence_country_code", rg8Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new ev7(this, (byte) 6));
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
        if (rg8Var.J != null) {
            HashMap hashMap4 = new HashMap(rg8Var.x1);
            hashMap4.put("document_no", rg8Var.c0[7].getText().toString());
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
                Collections.sort(arrayList2, new ev7(this, (byte) 7));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = rg8Var.A1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = rg8Var.B1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            yf8 yf8Var = rg8Var.F1;
            w6c w6cVar = rg8Var.I;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            w6c w6cVar2 = rg8Var.J;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            nfa nfaVar2 = rg8Var.n1;
            ArrayList arrayList3 = rg8Var.o1;
            nfa nfaVar3 = rg8Var.p1;
            linearLayout = rg8Var.j0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                nfaVar = rg8Var.q1;
            }
            yf8Var.c(w6cVar, null, jSONObject3, w6cVar2, jSONObject4, null, nfaVar2, arrayList3, nfaVar3, nfaVar, e28Var, ts4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = rg8Var.A1;
        if (hashMap != null) {
        }
        hashMap2 = rg8Var.B1;
        if (hashMap2 != null) {
        }
        yf8 yf8Var2 = rg8Var.F1;
        w6c w6cVar3 = rg8Var.I;
        if (jSONObject == null) {
        }
        w6c w6cVar22 = rg8Var.J;
        if (jSONObject2 == null) {
        }
        nfa nfaVar22 = rg8Var.n1;
        ArrayList arrayList32 = rg8Var.o1;
        nfa nfaVar32 = rg8Var.p1;
        linearLayout = rg8Var.j0;
        if (linearLayout != null) {
            nfaVar = rg8Var.q1;
        }
        yf8Var2.c(w6cVar3, null, jSONObject3, w6cVar22, jSONObject4, null, nfaVar22, arrayList32, nfaVar32, nfaVar, e28Var, ts4Var);
        return r17;
    }
}
