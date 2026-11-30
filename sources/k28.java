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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class k28 extends d6 {
    public final /* synthetic */ z28 a;

    public k28(z28 z28Var) {
        this.a = z28Var;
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
        z28 z28Var = this.a;
        int i6 = z28Var.b;
        if (i == -1) {
            if (z28Var.N0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                z28Var.M0(false);
            }
            z28Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (z28Var.getParentActivity() != null) {
                s76 s76Var = new s76(z28Var.getParentActivity(), null);
                String M0 = sc6.M0(2131747278, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new ui((byte) 2, this, sc6.M0(2131747276, null)), indexOf, lastIndexOf - 1, 33);
                }
                s76Var.setText(spannableStringBuilder);
                s76Var.setTextSize(1, 16.0f);
                nrb.G(s76Var, pqb.k5, null);
                nrb.C(s76Var, pqb.l5, null);
                s76Var.setPadding(gl.M(23.0f), 0, gl.M(23.0f), 0);
                s76Var.setMovementMethod(new cl((byte) 0));
                nrb.X(s76Var, pqb.j5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z28Var.getParentActivity());
                alertDialog$Builder.n(s76Var);
                String M02 = sc6.M0(2131747277, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M02;
                alertDialog$Builder.g(sc6.M0(2131751998, null), null);
                z28Var.showDialog(hdVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                z28Var.D1(false);
                return;
            }
            if (i6 == 7) {
                z28Var.K1[z28Var.J1].h(null);
                return;
            }
            vi7 vi7Var = new vi7(this, (byte) 23);
            rn4 rn4Var = new rn4(this, vi7Var, false, (byte) 17);
            if (i6 == 4) {
                if (z28Var.f) {
                    obj = z28Var.e1;
                } else if (z28Var.P0()) {
                    return;
                } else {
                    obj = z28Var.Z[0].getText().toString();
                }
                z28Var.C1.c(z28Var.F, obj, null, null, null, null, null, null, null, null, vi7Var, rn4Var);
            } else if (i6 == 3) {
                if (z28Var.f) {
                    i5 = ((e) z28Var).currentAccount;
                    str = pdc.h(i5).f().phone;
                } else {
                    if (z28Var.P0()) {
                        return;
                    }
                    str = z28Var.Z[1].getText().toString() + z28Var.Z[2].getText().toString();
                }
                z28Var.C1.c(z28Var.F, str, null, null, null, null, null, null, null, null, vi7Var, rn4Var);
            } else if (i6 == 2) {
                if (!z28Var.p1.isEmpty() || z28Var.P0()) {
                    return;
                }
                String str2 = z28Var.a;
                if (str2 == null || str2.equals(z28Var.e1())) {
                    z28Var.finishFragment();
                    return;
                }
                if (!z28Var.w0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", z28Var.Z[0].getText().toString());
                        jSONObject.put("street_line2", z28Var.Z[1].getText().toString());
                        jSONObject.put("post_code", z28Var.Z[2].getText().toString());
                        jSONObject.put("city", z28Var.Z[3].getText().toString());
                        jSONObject.put("state", z28Var.Z[4].getText().toString());
                        jSONObject.put("country_code", z28Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = z28Var.x1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = z28Var.y1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    z28Var.C1.c(z28Var.F, null, jSONObject != null ? jSONObject.toString() : null, z28Var.G, null, z28Var.j1, z28Var.k1, z28Var.l1, null, null, vi7Var, rn4Var);
                }
                jSONObject = null;
                hashMap = z28Var.x1;
                if (hashMap != null) {
                }
                hashMap2 = z28Var.y1;
                if (hashMap2 != null) {
                }
                z28Var.C1.c(z28Var.F, null, jSONObject != null ? jSONObject.toString() : null, z28Var.G, null, z28Var.j1, z28Var.k1, z28Var.l1, null, null, vi7Var, rn4Var);
            } else if (i6 == 1) {
                if (!c(vi7Var, rn4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = z28Var.Z[0].getText().toString();
                verifyemail.verification = tL_emailVerificationCode;
                i2 = ((e) z28Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new au0(this, vi7Var, rn4Var, verifyemail, (byte) 13));
                i3 = ((e) z28Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) z28Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            z28Var.P1(true, true);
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
    public final boolean c(vi7 vi7Var, rn4 rn4Var) {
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
        z28 z28Var = this.a;
        int[] iArr = z28Var.y;
        boolean[] zArr = z28Var.u0;
        char c4 = 0;
        if (!z28Var.p1.isEmpty() || z28Var.P0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        z0a z0aVar = null;
        ?? r15 = 1;
        if (z28Var.v0) {
            z28Var.v0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    z28Var.Z[i5].setErrorText(sc6.M0(2131747168, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? sc6.D0().S0(z28Var.b0[c4].getText().toString(), r15, r15) : z28Var.Z[c4].getText().toString();
                        String S02 = zArr[r15] ? sc6.D0().S0(z28Var.b0[r15].getText().toString(), r15, r15) : z28Var.Z[r15].getText().toString();
                        String S03 = zArr[c5] ? sc6.D0().S0(z28Var.b0[c5].getText().toString(), r15, r15) : z28Var.Z[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            z28Var.B1(z28Var.Z[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z28Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = sc6.a0("PassportNameCheckAlert", null, 2131747222, objArr);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.U = a0;
                            hdVar.S = sc6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(sc6.M0(2131751311, null), new jh(this, S0, S02, S03, vi7Var, rn4Var, (byte) 4));
                            alertDialog$Builder.g(sc6.M0(2131751292, null), new vg(this, i3, (byte) 17));
                            z28Var.showDialog(hdVar);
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
        String str = z28Var.a;
        if (str == null || str.equals(z28Var.e1())) {
            z28Var.finishFragment();
            return r16;
        }
        try {
            if (z28Var.w0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(z28Var.t1);
                if (z28Var.F.native_names) {
                    if (z28Var.r0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", z28Var.b0[r16].getText().toString());
                        hashMap3.put("middle_name_native", z28Var.b0[r17].getText().toString());
                        hashMap3.put("last_name_native", z28Var.b0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", z28Var.Z[r16].getText().toString());
                        hashMap3.put("middle_name_native", z28Var.Z[r17].getText().toString());
                        hashMap3.put("last_name_native", z28Var.Z[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", z28Var.Z[r16].getText().toString());
                hashMap3.put("middle_name", z28Var.Z[r17].getText().toString());
                hashMap3.put("last_name", z28Var.Z[c].getText().toString());
                hashMap3.put("birth_date", z28Var.Z[i].getText().toString());
                hashMap3.put("gender", z28Var.x);
                hashMap3.put("country_code", z28Var.s);
                hashMap3.put("residence_country_code", z28Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new sn7(this, (byte) 4));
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
        if (z28Var.G != null) {
            HashMap hashMap4 = new HashMap(z28Var.u1);
            hashMap4.put("document_no", z28Var.Z[7].getText().toString());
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
                Collections.sort(arrayList2, new sn7(this, (byte) 5));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = z28Var.x1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = z28Var.y1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            h28 h28Var = z28Var.C1;
            TLRPC.TL_secureRequiredType tL_secureRequiredType = z28Var.F;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            TLRPC.TL_secureRequiredType tL_secureRequiredType2 = z28Var.G;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            z0a z0aVar2 = z28Var.k1;
            ArrayList arrayList3 = z28Var.l1;
            z0a z0aVar3 = z28Var.m1;
            linearLayout = z28Var.g0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                z0aVar = z28Var.n1;
            }
            h28Var.c(tL_secureRequiredType, null, jSONObject3, tL_secureRequiredType2, jSONObject4, null, z0aVar2, arrayList3, z0aVar3, z0aVar, vi7Var, rn4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = z28Var.x1;
        if (hashMap != null) {
        }
        hashMap2 = z28Var.y1;
        if (hashMap2 != null) {
        }
        h28 h28Var2 = z28Var.C1;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = z28Var.F;
        if (jSONObject == null) {
        }
        TLRPC.TL_secureRequiredType tL_secureRequiredType22 = z28Var.G;
        if (jSONObject2 == null) {
        }
        z0a z0aVar22 = z28Var.k1;
        ArrayList arrayList32 = z28Var.l1;
        z0a z0aVar32 = z28Var.m1;
        linearLayout = z28Var.g0;
        if (linearLayout != null) {
            z0aVar = z28Var.n1;
        }
        h28Var2.c(tL_secureRequiredType3, null, jSONObject3, tL_secureRequiredType22, jSONObject4, null, z0aVar22, arrayList32, z0aVar32, z0aVar, vi7Var, rn4Var);
        return r17;
    }
}
