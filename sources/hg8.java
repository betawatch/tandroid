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
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_verifyEmail;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hg8 extends d6 {
    public final /* synthetic */ wg8 a;

    public hg8(wg8 wg8Var) {
        this.a = wg8Var;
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
        wg8 wg8Var = this.a;
        int i6 = wg8Var.b;
        if (i == -1) {
            if (wg8Var.W0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                wg8Var.V0(false);
            }
            wg8Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (wg8Var.getParentActivity() != null) {
                tj6 tj6Var = new tj6(wg8Var.getParentActivity(), null);
                String M0 = uo6.M0(2131747124, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new qk((byte) 2, this, uo6.M0(2131747122, null)), indexOf, lastIndexOf - 1, 33);
                }
                tj6Var.setText(spannableStringBuilder);
                tj6Var.setTextSize(1, 16.0f);
                f8c.G(tj6Var, d7c.e5, null);
                f8c.C(tj6Var, d7c.f5, null);
                tj6Var.setPadding(cn.M(23.0f), 0, cn.M(23.0f), 0);
                tj6Var.setMovementMethod(new ym((byte) 0));
                f8c.X(tj6Var, d7c.d5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg8Var.getParentActivity());
                alertDialog$Builder.n(tj6Var);
                String M02 = uo6.M0(2131747123, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M02;
                alertDialog$Builder.g(uo6.M0(2131751964, null), null);
                wg8Var.showDialog(efVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                wg8Var.M1(false);
                return;
            }
            if (i6 == 7) {
                wg8Var.N1[wg8Var.M1].h(null);
                return;
            }
            p18 p18Var = new p18(this, (byte) 16);
            at4 at4Var = new at4(this, p18Var, false, (byte) 18);
            if (i6 == 4) {
                if (wg8Var.f) {
                    obj = wg8Var.h1;
                } else if (wg8Var.Y0()) {
                    return;
                } else {
                    obj = wg8Var.c0[0].getText().toString();
                }
                wg8Var.F1.c(wg8Var.I, obj, null, null, null, null, null, null, null, null, p18Var, at4Var);
            } else if (i6 == 3) {
                if (wg8Var.f) {
                    i5 = ((e) wg8Var).currentAccount;
                    str = yuc.h(i5).f().phone;
                } else {
                    if (wg8Var.Y0()) {
                        return;
                    }
                    str = wg8Var.c0[1].getText().toString() + wg8Var.c0[2].getText().toString();
                }
                wg8Var.F1.c(wg8Var.I, str, null, null, null, null, null, null, null, null, p18Var, at4Var);
            } else if (i6 == 2) {
                if (!wg8Var.s1.isEmpty() || wg8Var.Y0()) {
                    return;
                }
                String str2 = wg8Var.a;
                if (str2 == null || str2.equals(wg8Var.n1())) {
                    wg8Var.finishFragment();
                    return;
                }
                if (!wg8Var.z0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", wg8Var.c0[0].getText().toString());
                        jSONObject.put("street_line2", wg8Var.c0[1].getText().toString());
                        jSONObject.put("post_code", wg8Var.c0[2].getText().toString());
                        jSONObject.put("city", wg8Var.c0[3].getText().toString());
                        jSONObject.put("state", wg8Var.c0[4].getText().toString());
                        jSONObject.put("country_code", wg8Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = wg8Var.A1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = wg8Var.B1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    wg8Var.F1.c(wg8Var.I, null, jSONObject != null ? jSONObject.toString() : null, wg8Var.J, null, wg8Var.m1, wg8Var.n1, wg8Var.o1, null, null, p18Var, at4Var);
                }
                jSONObject = null;
                hashMap = wg8Var.A1;
                if (hashMap != null) {
                }
                hashMap2 = wg8Var.B1;
                if (hashMap2 != null) {
                }
                wg8Var.F1.c(wg8Var.I, null, jSONObject != null ? jSONObject.toString() : null, wg8Var.J, null, wg8Var.m1, wg8Var.n1, wg8Var.o1, null, null, p18Var, at4Var);
            } else if (i6 == 1) {
                if (!c(p18Var, at4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                TLMethod_account_verifyEmail tLMethod_account_verifyEmail = new TLMethod_account_verifyEmail();
                tLMethod_account_verifyEmail.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = wg8Var.c0[0].getText().toString();
                tLMethod_account_verifyEmail.verification = tL_emailVerificationCode;
                i2 = ((e) wg8Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_verifyEmail, new vw0(this, p18Var, at4Var, tLMethod_account_verifyEmail, (byte) 14));
                i3 = ((e) wg8Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) wg8Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            wg8Var.Y1(true, true);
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
    public final boolean c(p18 p18Var, at4 at4Var) {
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
        wg8 wg8Var = this.a;
        int[] iArr = wg8Var.y;
        boolean[] zArr = wg8Var.x0;
        char c4 = 0;
        if (!wg8Var.s1.isEmpty() || wg8Var.Y0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        ufa ufaVar = null;
        ?? r15 = 1;
        if (wg8Var.y0) {
            wg8Var.y0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    wg8Var.c0[i5].setErrorText(uo6.M0(2131747014, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? uo6.D0().S0(wg8Var.e0[c4].getText().toString(), r15, r15) : wg8Var.c0[c4].getText().toString();
                        String S02 = zArr[r15] ? uo6.D0().S0(wg8Var.e0[r15].getText().toString(), r15, r15) : wg8Var.c0[r15].getText().toString();
                        String S03 = zArr[c5] ? uo6.D0().S0(wg8Var.e0[c5].getText().toString(), r15, r15) : wg8Var.c0[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            wg8Var.K1(wg8Var.c0[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg8Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = uo6.a0("PassportNameCheckAlert", null, 2131747068, objArr);
                            ef efVar = alertDialog$Builder.a;
                            efVar.X = a0;
                            efVar.V = uo6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(uo6.M0(2131751277, null), new fj(this, S0, S02, S03, p18Var, at4Var, (byte) 4));
                            alertDialog$Builder.g(uo6.M0(2131751258, null), new ri(this, i3, (byte) 18));
                            wg8Var.showDialog(efVar);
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
        String str = wg8Var.a;
        if (str == null || str.equals(wg8Var.n1())) {
            wg8Var.finishFragment();
            return r16;
        }
        try {
            if (wg8Var.z0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(wg8Var.w1);
                if (wg8Var.I.native_names) {
                    if (wg8Var.u0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", wg8Var.e0[r16].getText().toString());
                        hashMap3.put("middle_name_native", wg8Var.e0[r17].getText().toString());
                        hashMap3.put("last_name_native", wg8Var.e0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", wg8Var.c0[r16].getText().toString());
                        hashMap3.put("middle_name_native", wg8Var.c0[r17].getText().toString());
                        hashMap3.put("last_name_native", wg8Var.c0[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", wg8Var.c0[r16].getText().toString());
                hashMap3.put("middle_name", wg8Var.c0[r17].getText().toString());
                hashMap3.put("last_name", wg8Var.c0[c].getText().toString());
                hashMap3.put("birth_date", wg8Var.c0[i].getText().toString());
                hashMap3.put("gender", wg8Var.x);
                hashMap3.put("country_code", wg8Var.s);
                hashMap3.put("residence_country_code", wg8Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new iv7(this, (byte) 6));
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
        if (wg8Var.J != null) {
            HashMap hashMap4 = new HashMap(wg8Var.x1);
            hashMap4.put("document_no", wg8Var.c0[7].getText().toString());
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
                Collections.sort(arrayList2, new iv7(this, (byte) 7));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = wg8Var.A1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = wg8Var.B1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            dg8 dg8Var = wg8Var.F1;
            TLRPC.TL_secureRequiredType tL_secureRequiredType = wg8Var.I;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            TLRPC.TL_secureRequiredType tL_secureRequiredType2 = wg8Var.J;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            ufa ufaVar2 = wg8Var.n1;
            ArrayList arrayList3 = wg8Var.o1;
            ufa ufaVar3 = wg8Var.p1;
            linearLayout = wg8Var.j0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                ufaVar = wg8Var.q1;
            }
            dg8Var.c(tL_secureRequiredType, null, jSONObject3, tL_secureRequiredType2, jSONObject4, null, ufaVar2, arrayList3, ufaVar3, ufaVar, p18Var, at4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = wg8Var.A1;
        if (hashMap != null) {
        }
        hashMap2 = wg8Var.B1;
        if (hashMap2 != null) {
        }
        dg8 dg8Var2 = wg8Var.F1;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = wg8Var.I;
        if (jSONObject == null) {
        }
        TLRPC.TL_secureRequiredType tL_secureRequiredType22 = wg8Var.J;
        if (jSONObject2 == null) {
        }
        ufa ufaVar22 = wg8Var.n1;
        ArrayList arrayList32 = wg8Var.o1;
        ufa ufaVar32 = wg8Var.p1;
        linearLayout = wg8Var.j0;
        if (linearLayout != null) {
            ufaVar = wg8Var.q1;
        }
        dg8Var2.c(tL_secureRequiredType3, null, jSONObject3, tL_secureRequiredType22, jSONObject4, null, ufaVar22, arrayList32, ufaVar32, ufaVar, p18Var, at4Var);
        return r17;
    }
}
