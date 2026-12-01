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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u48 extends d6 {
    public final /* synthetic */ j58 a;

    public u48(j58 j58Var) {
        this.a = j58Var;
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
        j58 j58Var = this.a;
        int i6 = j58Var.b;
        if (i == -1) {
            if (j58Var.N0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                j58Var.M0(false);
            }
            j58Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (j58Var.getParentActivity() != null) {
                t96 t96Var = new t96(j58Var.getParentActivity(), null);
                String M0 = ve6.M0(2131747278, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new ui(this, ve6.M0(2131747276, null), (byte) 2), indexOf, lastIndexOf - 1, 33);
                }
                t96Var.setText(spannableStringBuilder);
                t96Var.setTextSize(1, 16.0f);
                aub.G(t96Var, ctb.k5, null);
                aub.C(t96Var, ctb.l5, null);
                t96Var.setPadding(gl.M(23.0f), 0, gl.M(23.0f), 0);
                t96Var.setMovementMethod(new cl((byte) 0));
                aub.X(t96Var, ctb.j5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j58Var.getParentActivity());
                alertDialog$Builder.n(t96Var);
                String M02 = ve6.M0(2131747277, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M02;
                alertDialog$Builder.g(ve6.M0(2131751998, null), null);
                j58Var.showDialog(hdVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                j58Var.D1(false);
                return;
            }
            if (i6 == 7) {
                j58Var.K1[j58Var.J1].h(null);
                return;
            }
            gg7 gg7Var = new gg7(this, (byte) 25);
            ap4 ap4Var = new ap4(this, gg7Var, false, (byte) 16);
            if (i6 == 4) {
                if (j58Var.f) {
                    obj = j58Var.e1;
                } else if (j58Var.P0()) {
                    return;
                } else {
                    obj = j58Var.Z[0].getText().toString();
                }
                j58Var.C1.c(j58Var.F, obj, null, null, null, null, null, null, null, null, gg7Var, ap4Var);
            } else if (i6 == 3) {
                if (j58Var.f) {
                    i5 = ((e) j58Var).currentAccount;
                    str = bgc.h(i5).f().phone;
                } else {
                    if (j58Var.P0()) {
                        return;
                    }
                    str = j58Var.Z[1].getText().toString() + j58Var.Z[2].getText().toString();
                }
                j58Var.C1.c(j58Var.F, str, null, null, null, null, null, null, null, null, gg7Var, ap4Var);
            } else if (i6 == 2) {
                if (!j58Var.p1.isEmpty() || j58Var.P0()) {
                    return;
                }
                String str2 = j58Var.a;
                if (str2 == null || str2.equals(j58Var.e1())) {
                    j58Var.finishFragment();
                    return;
                }
                if (!j58Var.w0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", j58Var.Z[0].getText().toString());
                        jSONObject.put("street_line2", j58Var.Z[1].getText().toString());
                        jSONObject.put("post_code", j58Var.Z[2].getText().toString());
                        jSONObject.put("city", j58Var.Z[3].getText().toString());
                        jSONObject.put("state", j58Var.Z[4].getText().toString());
                        jSONObject.put("country_code", j58Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = j58Var.x1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = j58Var.y1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    j58Var.C1.c(j58Var.F, null, jSONObject != null ? jSONObject.toString() : null, j58Var.G, null, j58Var.j1, j58Var.k1, j58Var.l1, null, null, gg7Var, ap4Var);
                }
                jSONObject = null;
                hashMap = j58Var.x1;
                if (hashMap != null) {
                }
                hashMap2 = j58Var.y1;
                if (hashMap2 != null) {
                }
                j58Var.C1.c(j58Var.F, null, jSONObject != null ? jSONObject.toString() : null, j58Var.G, null, j58Var.j1, j58Var.k1, j58Var.l1, null, null, gg7Var, ap4Var);
            } else if (i6 == 1) {
                if (!c(gg7Var, ap4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = j58Var.Z[0].getText().toString();
                verifyemail.verification = tL_emailVerificationCode;
                i2 = ((e) j58Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new mu0(this, gg7Var, ap4Var, verifyemail, (byte) 13));
                i3 = ((e) j58Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) j58Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            j58Var.P1(true, true);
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
    public final boolean c(gg7 gg7Var, ap4 ap4Var) {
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
        j58 j58Var = this.a;
        int[] iArr = j58Var.y;
        boolean[] zArr = j58Var.u0;
        char c4 = 0;
        if (!j58Var.p1.isEmpty() || j58Var.P0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        i3a i3aVar = null;
        ?? r15 = 1;
        if (j58Var.v0) {
            j58Var.v0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    j58Var.Z[i5].setErrorText(ve6.M0(2131747168, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? ve6.D0().S0(j58Var.b0[c4].getText().toString(), r15, r15) : j58Var.Z[c4].getText().toString();
                        String S02 = zArr[r15] ? ve6.D0().S0(j58Var.b0[r15].getText().toString(), r15, r15) : j58Var.Z[r15].getText().toString();
                        String S03 = zArr[c5] ? ve6.D0().S0(j58Var.b0[c5].getText().toString(), r15, r15) : j58Var.Z[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            j58Var.B1(j58Var.Z[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j58Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = ve6.a0("PassportNameCheckAlert", null, 2131747222, objArr);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.U = a0;
                            hdVar.S = ve6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(ve6.M0(2131751311, null), new jh(this, S0, S02, S03, gg7Var, ap4Var, (byte) 4));
                            alertDialog$Builder.g(ve6.M0(2131751292, null), new vg(this, i3, (byte) 17));
                            j58Var.showDialog(hdVar);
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
        String str = j58Var.a;
        if (str == null || str.equals(j58Var.e1())) {
            j58Var.finishFragment();
            return r16;
        }
        try {
            if (j58Var.w0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(j58Var.t1);
                if (j58Var.F.native_names) {
                    if (j58Var.r0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", j58Var.b0[r16].getText().toString());
                        hashMap3.put("middle_name_native", j58Var.b0[r17].getText().toString());
                        hashMap3.put("last_name_native", j58Var.b0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", j58Var.Z[r16].getText().toString());
                        hashMap3.put("middle_name_native", j58Var.Z[r17].getText().toString());
                        hashMap3.put("last_name_native", j58Var.Z[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", j58Var.Z[r16].getText().toString());
                hashMap3.put("middle_name", j58Var.Z[r17].getText().toString());
                hashMap3.put("last_name", j58Var.Z[c].getText().toString());
                hashMap3.put("birth_date", j58Var.Z[i].getText().toString());
                hashMap3.put("gender", j58Var.x);
                hashMap3.put("country_code", j58Var.s);
                hashMap3.put("residence_country_code", j58Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new yp7(this, (byte) 4));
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
        if (j58Var.G != null) {
            HashMap hashMap4 = new HashMap(j58Var.u1);
            hashMap4.put("document_no", j58Var.Z[7].getText().toString());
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
                Collections.sort(arrayList2, new yp7(this, (byte) 5));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = j58Var.x1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = j58Var.y1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            r48 r48Var = j58Var.C1;
            TLRPC.TL_secureRequiredType tL_secureRequiredType = j58Var.F;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            TLRPC.TL_secureRequiredType tL_secureRequiredType2 = j58Var.G;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            i3a i3aVar2 = j58Var.k1;
            ArrayList arrayList3 = j58Var.l1;
            i3a i3aVar3 = j58Var.m1;
            linearLayout = j58Var.g0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                i3aVar = j58Var.n1;
            }
            r48Var.c(tL_secureRequiredType, null, jSONObject3, tL_secureRequiredType2, jSONObject4, null, i3aVar2, arrayList3, i3aVar3, i3aVar, gg7Var, ap4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = j58Var.x1;
        if (hashMap != null) {
        }
        hashMap2 = j58Var.y1;
        if (hashMap2 != null) {
        }
        r48 r48Var2 = j58Var.C1;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = j58Var.F;
        if (jSONObject == null) {
        }
        TLRPC.TL_secureRequiredType tL_secureRequiredType22 = j58Var.G;
        if (jSONObject2 == null) {
        }
        i3a i3aVar22 = j58Var.k1;
        ArrayList arrayList32 = j58Var.l1;
        i3a i3aVar32 = j58Var.m1;
        linearLayout = j58Var.g0;
        if (linearLayout != null) {
            i3aVar = j58Var.n1;
        }
        r48Var2.c(tL_secureRequiredType3, null, jSONObject3, tL_secureRequiredType22, jSONObject4, null, i3aVar22, arrayList32, i3aVar32, i3aVar, gg7Var, ap4Var);
        return r17;
    }
}
