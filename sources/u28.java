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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u28 extends d6 {
    public final /* synthetic */ j38 a;

    public u28(j38 j38Var) {
        this.a = j38Var;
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
        j38 j38Var = this.a;
        int i6 = j38Var.b;
        if (i == -1) {
            if (j38Var.O0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                j38Var.N0(false);
            }
            j38Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (j38Var.getParentActivity() != null) {
                n86 n86Var = new n86(j38Var.getParentActivity(), null);
                String M0 = nd6.M0(2131747254, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new vj((byte) 2, this, nd6.M0(2131747252, null)), indexOf, lastIndexOf - 1, 33);
                }
                n86Var.setText(spannableStringBuilder);
                n86Var.setTextSize(1, 16.0f);
                asb.G(n86Var, brb.k5, null);
                asb.C(n86Var, brb.l5, null);
                n86Var.setPadding(hm.L(23.0f), 0, hm.L(23.0f), 0);
                n86Var.setMovementMethod(new dm((byte) 0));
                asb.X(n86Var, brb.j5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j38Var.getParentActivity());
                alertDialog$Builder.n(n86Var);
                String M02 = nd6.M0(2131747253, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M02;
                alertDialog$Builder.g(nd6.M0(2131751974, null), null);
                j38Var.showDialog(ieVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                j38Var.E1(false);
                return;
            }
            if (i6 == 7) {
                j38Var.K1[j38Var.J1].h(null);
                return;
            }
            c97 c97Var = new c97(this, (byte) 25);
            do4 do4Var = new do4(this, c97Var, false, (byte) 16);
            if (i6 == 4) {
                if (j38Var.f) {
                    obj = j38Var.e1;
                } else if (j38Var.Q0()) {
                    return;
                } else {
                    obj = j38Var.Z[0].getText().toString();
                }
                j38Var.C1.c(j38Var.F, obj, null, null, null, null, null, null, null, null, c97Var, do4Var);
            } else if (i6 == 3) {
                if (j38Var.f) {
                    i5 = ((e) j38Var).currentAccount;
                    str = aec.h(i5).f().phone;
                } else {
                    if (j38Var.Q0()) {
                        return;
                    }
                    str = j38Var.Z[1].getText().toString() + j38Var.Z[2].getText().toString();
                }
                j38Var.C1.c(j38Var.F, str, null, null, null, null, null, null, null, null, c97Var, do4Var);
            } else if (i6 == 2) {
                if (!j38Var.p1.isEmpty() || j38Var.Q0()) {
                    return;
                }
                String str2 = j38Var.a;
                if (str2 == null || str2.equals(j38Var.f1())) {
                    j38Var.finishFragment();
                    return;
                }
                if (!j38Var.w0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", j38Var.Z[0].getText().toString());
                        jSONObject.put("street_line2", j38Var.Z[1].getText().toString());
                        jSONObject.put("post_code", j38Var.Z[2].getText().toString());
                        jSONObject.put("city", j38Var.Z[3].getText().toString());
                        jSONObject.put("state", j38Var.Z[4].getText().toString());
                        jSONObject.put("country_code", j38Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = j38Var.x1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = j38Var.y1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    j38Var.C1.c(j38Var.F, null, jSONObject != null ? jSONObject.toString() : null, j38Var.G, null, j38Var.j1, j38Var.k1, j38Var.l1, null, null, c97Var, do4Var);
                }
                jSONObject = null;
                hashMap = j38Var.x1;
                if (hashMap != null) {
                }
                hashMap2 = j38Var.y1;
                if (hashMap2 != null) {
                }
                j38Var.C1.c(j38Var.F, null, jSONObject != null ? jSONObject.toString() : null, j38Var.G, null, j38Var.j1, j38Var.k1, j38Var.l1, null, null, c97Var, do4Var);
            } else if (i6 == 1) {
                if (!c(c97Var, do4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = j38Var.Z[0].getText().toString();
                verifyemail.verification = tL_emailVerificationCode;
                i2 = ((e) j38Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new av0(this, c97Var, do4Var, verifyemail, (byte) 13));
                i3 = ((e) j38Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) j38Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            j38Var.Q1(true, true);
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
    public final boolean c(c97 c97Var, do4 do4Var) {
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
        j38 j38Var = this.a;
        int[] iArr = j38Var.y;
        boolean[] zArr = j38Var.u0;
        char c4 = 0;
        if (!j38Var.p1.isEmpty() || j38Var.Q0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        h1a h1aVar = null;
        ?? r15 = 1;
        if (j38Var.v0) {
            j38Var.v0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    j38Var.Z[i5].setErrorText(nd6.M0(2131747144, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? nd6.D0().S0(j38Var.b0[c4].getText().toString(), r15, r15) : j38Var.Z[c4].getText().toString();
                        String S02 = zArr[r15] ? nd6.D0().S0(j38Var.b0[r15].getText().toString(), r15, r15) : j38Var.Z[r15].getText().toString();
                        String S03 = zArr[c5] ? nd6.D0().S0(j38Var.b0[c5].getText().toString(), r15, r15) : j38Var.Z[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            j38Var.C1(j38Var.Z[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j38Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = nd6.a0("PassportNameCheckAlert", null, 2131747198, objArr);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.U = a0;
                            ieVar.S = nd6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(nd6.M0(2131751287, null), new ki(this, S0, S02, S03, c97Var, do4Var, (byte) 4));
                            alertDialog$Builder.g(nd6.M0(2131751268, null), new wh(this, i3, (byte) 17));
                            j38Var.showDialog(ieVar);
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
        String str = j38Var.a;
        if (str == null || str.equals(j38Var.f1())) {
            j38Var.finishFragment();
            return r16;
        }
        try {
            if (j38Var.w0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(j38Var.t1);
                if (j38Var.F.native_names) {
                    if (j38Var.r0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", j38Var.b0[r16].getText().toString());
                        hashMap3.put("middle_name_native", j38Var.b0[r17].getText().toString());
                        hashMap3.put("last_name_native", j38Var.b0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", j38Var.Z[r16].getText().toString());
                        hashMap3.put("middle_name_native", j38Var.Z[r17].getText().toString());
                        hashMap3.put("last_name_native", j38Var.Z[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", j38Var.Z[r16].getText().toString());
                hashMap3.put("middle_name", j38Var.Z[r17].getText().toString());
                hashMap3.put("last_name", j38Var.Z[c].getText().toString());
                hashMap3.put("birth_date", j38Var.Z[i].getText().toString());
                hashMap3.put("gender", j38Var.x);
                hashMap3.put("country_code", j38Var.s);
                hashMap3.put("residence_country_code", j38Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new jo7(this, (byte) 4));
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
        if (j38Var.G != null) {
            HashMap hashMap4 = new HashMap(j38Var.u1);
            hashMap4.put("document_no", j38Var.Z[7].getText().toString());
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
                Collections.sort(arrayList2, new jo7(this, (byte) 5));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = j38Var.x1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = j38Var.y1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            r28 r28Var = j38Var.C1;
            TLRPC.TL_secureRequiredType tL_secureRequiredType = j38Var.F;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            TLRPC.TL_secureRequiredType tL_secureRequiredType2 = j38Var.G;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            h1a h1aVar2 = j38Var.k1;
            ArrayList arrayList3 = j38Var.l1;
            h1a h1aVar3 = j38Var.m1;
            linearLayout = j38Var.g0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                h1aVar = j38Var.n1;
            }
            r28Var.c(tL_secureRequiredType, null, jSONObject3, tL_secureRequiredType2, jSONObject4, null, h1aVar2, arrayList3, h1aVar3, h1aVar, c97Var, do4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = j38Var.x1;
        if (hashMap != null) {
        }
        hashMap2 = j38Var.y1;
        if (hashMap2 != null) {
        }
        r28 r28Var2 = j38Var.C1;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = j38Var.F;
        if (jSONObject == null) {
        }
        TLRPC.TL_secureRequiredType tL_secureRequiredType22 = j38Var.G;
        if (jSONObject2 == null) {
        }
        h1a h1aVar22 = j38Var.k1;
        ArrayList arrayList32 = j38Var.l1;
        h1a h1aVar32 = j38Var.m1;
        linearLayout = j38Var.g0;
        if (linearLayout != null) {
            h1aVar = j38Var.n1;
        }
        r28Var2.c(tL_secureRequiredType3, null, jSONObject3, tL_secureRequiredType22, jSONObject4, null, h1aVar22, arrayList32, h1aVar32, h1aVar, c97Var, do4Var);
        return r17;
    }
}
