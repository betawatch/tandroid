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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ua8 extends d6 {
    public final /* synthetic */ jb8 a;

    public ua8(jb8 jb8Var) {
        this.a = jb8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x020d  */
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
        jb8 jb8Var = this.a;
        int i6 = jb8Var.b;
        if (i == -1) {
            if (jb8Var.P0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                jb8Var.O0(false);
            }
            jb8Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (jb8Var.getParentActivity() != null) {
                ud6 ud6Var = new ud6(jb8Var.getParentActivity(), null);
                String M0 = wi6.M0(2131747152, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new pj(this, wi6.M0(2131747150, null), (byte) 2), indexOf, lastIndexOf - 1, 33);
                }
                ud6Var.setText(spannableStringBuilder);
                ud6Var.setTextSize(1, 16.0f);
                r1c.G(ud6Var, p0c.e5, null);
                r1c.C(ud6Var, p0c.f5, null);
                ud6Var.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                ud6Var.setMovementMethod(new xl((byte) 0));
                r1c.X(ud6Var, p0c.d5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jb8Var.getParentActivity());
                alertDialog$Builder.n(ud6Var);
                String M02 = wi6.M0(2131747151, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M02;
                alertDialog$Builder.g(wi6.M0(2131751997, null), null);
                jb8Var.showDialog(deVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                jb8Var.F1(false);
                return;
            }
            if (i6 == 7) {
                jb8Var.K1[jb8Var.J1].h(null);
                return;
            }
            a58 a58Var = new a58(this, (byte) 6);
            xq4 xq4Var = new xq4(this, a58Var, false, (byte) 16);
            if (i6 == 4) {
                if (jb8Var.f) {
                    obj = jb8Var.e1;
                } else if (jb8Var.R0()) {
                    return;
                } else {
                    obj = jb8Var.Z[0].getText().toString();
                }
                jb8Var.C1.c(jb8Var.F, obj, null, null, null, null, null, null, null, null, a58Var, xq4Var);
            } else if (i6 == 3) {
                if (jb8Var.f) {
                    i5 = ((e) jb8Var).currentAccount;
                    str = znc.h(i5).f().phone;
                } else {
                    if (jb8Var.R0()) {
                        return;
                    }
                    str = jb8Var.Z[1].getText().toString() + jb8Var.Z[2].getText().toString();
                }
                jb8Var.C1.c(jb8Var.F, str, null, null, null, null, null, null, null, null, a58Var, xq4Var);
            } else if (i6 == 2) {
                if (!jb8Var.p1.isEmpty() || jb8Var.R0()) {
                    return;
                }
                String str2 = jb8Var.a;
                if (str2 == null || str2.equals(jb8Var.g1())) {
                    jb8Var.finishFragment();
                    return;
                }
                if (!jb8Var.w0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", jb8Var.Z[0].getText().toString());
                        jSONObject.put("street_line2", jb8Var.Z[1].getText().toString());
                        jSONObject.put("post_code", jb8Var.Z[2].getText().toString());
                        jSONObject.put("city", jb8Var.Z[3].getText().toString());
                        jSONObject.put("state", jb8Var.Z[4].getText().toString());
                        jSONObject.put("country_code", jb8Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = jb8Var.x1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = jb8Var.y1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    jb8Var.C1.c(jb8Var.F, null, jSONObject != null ? jSONObject.toString() : null, jb8Var.G, null, jb8Var.j1, jb8Var.k1, jb8Var.l1, null, null, a58Var, xq4Var);
                }
                jSONObject = null;
                hashMap = jb8Var.x1;
                if (hashMap != null) {
                }
                hashMap2 = jb8Var.y1;
                if (hashMap2 != null) {
                }
                jb8Var.C1.c(jb8Var.F, null, jSONObject != null ? jSONObject.toString() : null, jb8Var.G, null, jb8Var.j1, jb8Var.k1, jb8Var.l1, null, null, a58Var, xq4Var);
            } else if (i6 == 1) {
                if (!c(a58Var, xq4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                TLMethod_account_verifyEmail tLMethod_account_verifyEmail = new TLMethod_account_verifyEmail();
                tLMethod_account_verifyEmail.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = jb8Var.Z[0].getText().toString();
                tLMethod_account_verifyEmail.verification = tL_emailVerificationCode;
                i2 = ((e) jb8Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_verifyEmail, new fv0(this, a58Var, xq4Var, tLMethod_account_verifyEmail, (byte) 14));
                i3 = ((e) jb8Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) jb8Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            jb8Var.R1(true, true);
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
    public final boolean c(a58 a58Var, xq4 xq4Var) {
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
        jb8 jb8Var = this.a;
        int[] iArr = jb8Var.y;
        boolean[] zArr = jb8Var.u0;
        char c4 = 0;
        if (!jb8Var.p1.isEmpty() || jb8Var.R0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        i9a i9aVar = null;
        ?? r15 = 1;
        if (jb8Var.v0) {
            jb8Var.v0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    jb8Var.Z[i5].setErrorText(wi6.M0(2131747042, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? wi6.D0().S0(jb8Var.b0[c4].getText().toString(), r15, r15) : jb8Var.Z[c4].getText().toString();
                        String S02 = zArr[r15] ? wi6.D0().S0(jb8Var.b0[r15].getText().toString(), r15, r15) : jb8Var.Z[r15].getText().toString();
                        String S03 = zArr[c5] ? wi6.D0().S0(jb8Var.b0[c5].getText().toString(), r15, r15) : jb8Var.Z[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            jb8Var.D1(jb8Var.Z[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jb8Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = wi6.a0("PassportNameCheckAlert", null, 2131747096, objArr);
                            de deVar = alertDialog$Builder.a;
                            deVar.U = a0;
                            deVar.S = wi6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(wi6.M0(2131751310, null), new ei(this, S0, S02, S03, a58Var, xq4Var, (byte) 4));
                            alertDialog$Builder.g(wi6.M0(2131751291, null), new qh(this, i3, (byte) 15));
                            jb8Var.showDialog(deVar);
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
        String str = jb8Var.a;
        if (str == null || str.equals(jb8Var.g1())) {
            jb8Var.finishFragment();
            return r16;
        }
        try {
            if (jb8Var.w0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(jb8Var.t1);
                if (jb8Var.F.native_names) {
                    if (jb8Var.r0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", jb8Var.b0[r16].getText().toString());
                        hashMap3.put("middle_name_native", jb8Var.b0[r17].getText().toString());
                        hashMap3.put("last_name_native", jb8Var.b0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", jb8Var.Z[r16].getText().toString());
                        hashMap3.put("middle_name_native", jb8Var.Z[r17].getText().toString());
                        hashMap3.put("last_name_native", jb8Var.Z[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", jb8Var.Z[r16].getText().toString());
                hashMap3.put("middle_name", jb8Var.Z[r17].getText().toString());
                hashMap3.put("last_name", jb8Var.Z[c].getText().toString());
                hashMap3.put("birth_date", jb8Var.Z[i].getText().toString());
                hashMap3.put("gender", jb8Var.x);
                hashMap3.put("country_code", jb8Var.s);
                hashMap3.put("residence_country_code", jb8Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new wt7(this, (byte) 5));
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
        if (jb8Var.G != null) {
            HashMap hashMap4 = new HashMap(jb8Var.u1);
            hashMap4.put("document_no", jb8Var.Z[7].getText().toString());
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
                Collections.sort(arrayList2, new wt7(this, (byte) 6));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = jb8Var.x1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = jb8Var.y1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            qa8 qa8Var = jb8Var.C1;
            TLRPC.TL_secureRequiredType tL_secureRequiredType = jb8Var.F;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            TLRPC.TL_secureRequiredType tL_secureRequiredType2 = jb8Var.G;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            i9a i9aVar2 = jb8Var.k1;
            ArrayList arrayList3 = jb8Var.l1;
            i9a i9aVar3 = jb8Var.m1;
            linearLayout = jb8Var.g0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                i9aVar = jb8Var.n1;
            }
            qa8Var.c(tL_secureRequiredType, null, jSONObject3, tL_secureRequiredType2, jSONObject4, null, i9aVar2, arrayList3, i9aVar3, i9aVar, a58Var, xq4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = jb8Var.x1;
        if (hashMap != null) {
        }
        hashMap2 = jb8Var.y1;
        if (hashMap2 != null) {
        }
        qa8 qa8Var2 = jb8Var.C1;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = jb8Var.F;
        if (jSONObject == null) {
        }
        TLRPC.TL_secureRequiredType tL_secureRequiredType22 = jb8Var.G;
        if (jSONObject2 == null) {
        }
        i9a i9aVar22 = jb8Var.k1;
        ArrayList arrayList32 = jb8Var.l1;
        i9a i9aVar32 = jb8Var.m1;
        linearLayout = jb8Var.g0;
        if (linearLayout != null) {
            i9aVar = jb8Var.n1;
        }
        qa8Var2.c(tL_secureRequiredType3, null, jSONObject3, tL_secureRequiredType22, jSONObject4, null, i9aVar22, arrayList32, i9aVar32, i9aVar, a58Var, xq4Var);
        return r17;
    }
}
