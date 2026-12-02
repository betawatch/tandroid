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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class l58 extends d6 {
    public final /* synthetic */ b68 a;

    public l58(b68 b68Var) {
        this.a = b68Var;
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
        b68 b68Var = this.a;
        int i6 = b68Var.b;
        if (i == -1) {
            if (b68Var.O0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                b68Var.N0(false);
            }
            b68Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (b68Var.getParentActivity() != null) {
                na6 na6Var = new na6(b68Var.getParentActivity(), null);
                String M0 = pf6.M0(2131747273, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new cj(this, pf6.M0(2131747271, null), (byte) 2), indexOf, lastIndexOf - 1, 33);
                }
                na6Var.setText(spannableStringBuilder);
                na6Var.setTextSize(1, 16.0f);
                vub.G(na6Var, xtb.k5, null);
                vub.C(na6Var, xtb.l5, null);
                na6Var.setPadding(ol.M(23.0f), 0, ol.M(23.0f), 0);
                na6Var.setMovementMethod(new kl((byte) 0));
                vub.X(na6Var, xtb.j5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b68Var.getParentActivity());
                alertDialog$Builder.n(na6Var);
                String M02 = pf6.M0(2131747272, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M02;
                alertDialog$Builder.g(pf6.M0(2131751998, null), null);
                b68Var.showDialog(pdVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                b68Var.E1(false);
                return;
            }
            if (i6 == 7) {
                b68Var.K1[b68Var.J1].h(null);
                return;
            }
            of7 of7Var = new of7(this, (byte) 27);
            tp4 tp4Var = new tp4(this, of7Var, false, (byte) 16);
            if (i6 == 4) {
                if (b68Var.f) {
                    obj = b68Var.e1;
                } else if (b68Var.Q0()) {
                    return;
                } else {
                    obj = b68Var.Z[0].getText().toString();
                }
                b68Var.C1.c(b68Var.F, obj, null, null, null, null, null, null, null, null, of7Var, tp4Var);
            } else if (i6 == 3) {
                if (b68Var.f) {
                    i5 = ((e) b68Var).currentAccount;
                    str = ygc.h(i5).f().phone;
                } else {
                    if (b68Var.Q0()) {
                        return;
                    }
                    str = b68Var.Z[1].getText().toString() + b68Var.Z[2].getText().toString();
                }
                b68Var.C1.c(b68Var.F, str, null, null, null, null, null, null, null, null, of7Var, tp4Var);
            } else if (i6 == 2) {
                if (!b68Var.p1.isEmpty() || b68Var.Q0()) {
                    return;
                }
                String str2 = b68Var.a;
                if (str2 == null || str2.equals(b68Var.f1())) {
                    b68Var.finishFragment();
                    return;
                }
                if (!b68Var.w0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", b68Var.Z[0].getText().toString());
                        jSONObject.put("street_line2", b68Var.Z[1].getText().toString());
                        jSONObject.put("post_code", b68Var.Z[2].getText().toString());
                        jSONObject.put("city", b68Var.Z[3].getText().toString());
                        jSONObject.put("state", b68Var.Z[4].getText().toString());
                        jSONObject.put("country_code", b68Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = b68Var.x1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = b68Var.y1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    b68Var.C1.c(b68Var.F, null, jSONObject != null ? jSONObject.toString() : null, b68Var.G, null, b68Var.j1, b68Var.k1, b68Var.l1, null, null, of7Var, tp4Var);
                }
                jSONObject = null;
                hashMap = b68Var.x1;
                if (hashMap != null) {
                }
                hashMap2 = b68Var.y1;
                if (hashMap2 != null) {
                }
                b68Var.C1.c(b68Var.F, null, jSONObject != null ? jSONObject.toString() : null, b68Var.G, null, b68Var.j1, b68Var.k1, b68Var.l1, null, null, of7Var, tp4Var);
            } else if (i6 == 1) {
                if (!c(of7Var, tp4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = b68Var.Z[0].getText().toString();
                verifyemail.verification = tL_emailVerificationCode;
                i2 = ((e) b68Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new yu0(this, of7Var, tp4Var, verifyemail, (byte) 13));
                i3 = ((e) b68Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) b68Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            b68Var.Q1(true, true);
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
    public final boolean c(of7 of7Var, tp4 tp4Var) {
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
        b68 b68Var = this.a;
        int[] iArr = b68Var.y;
        boolean[] zArr = b68Var.u0;
        char c4 = 0;
        if (!b68Var.p1.isEmpty() || b68Var.Q0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        z3a z3aVar = null;
        ?? r15 = 1;
        if (b68Var.v0) {
            b68Var.v0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    b68Var.Z[i5].setErrorText(pf6.M0(2131747163, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? pf6.D0().S0(b68Var.b0[c4].getText().toString(), r15, r15) : b68Var.Z[c4].getText().toString();
                        String S02 = zArr[r15] ? pf6.D0().S0(b68Var.b0[r15].getText().toString(), r15, r15) : b68Var.Z[r15].getText().toString();
                        String S03 = zArr[c5] ? pf6.D0().S0(b68Var.b0[c5].getText().toString(), r15, r15) : b68Var.Z[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            b68Var.C1(b68Var.Z[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b68Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = pf6.a0("PassportNameCheckAlert", null, 2131747217, objArr);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.U = a0;
                            pdVar.S = pf6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(pf6.M0(2131751311, null), new rh(this, S0, S02, S03, of7Var, tp4Var, (byte) 4));
                            alertDialog$Builder.g(pf6.M0(2131751292, null), new dh(this, i3, (byte) 17));
                            b68Var.showDialog(pdVar);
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
        String str = b68Var.a;
        if (str == null || str.equals(b68Var.f1())) {
            b68Var.finishFragment();
            return r16;
        }
        try {
            if (b68Var.w0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(b68Var.t1);
                if (b68Var.F.native_names) {
                    if (b68Var.r0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", b68Var.b0[r16].getText().toString());
                        hashMap3.put("middle_name_native", b68Var.b0[r17].getText().toString());
                        hashMap3.put("last_name_native", b68Var.b0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", b68Var.Z[r16].getText().toString());
                        hashMap3.put("middle_name_native", b68Var.Z[r17].getText().toString());
                        hashMap3.put("last_name_native", b68Var.Z[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", b68Var.Z[r16].getText().toString());
                hashMap3.put("middle_name", b68Var.Z[r17].getText().toString());
                hashMap3.put("last_name", b68Var.Z[c].getText().toString());
                hashMap3.put("birth_date", b68Var.Z[i].getText().toString());
                hashMap3.put("gender", b68Var.x);
                hashMap3.put("country_code", b68Var.s);
                hashMap3.put("residence_country_code", b68Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new pq7(this, (byte) 4));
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
        if (b68Var.G != null) {
            HashMap hashMap4 = new HashMap(b68Var.u1);
            hashMap4.put("document_no", b68Var.Z[7].getText().toString());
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
                Collections.sort(arrayList2, new pq7(this, (byte) 5));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = b68Var.x1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = b68Var.y1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            i58 i58Var = b68Var.C1;
            TLRPC.TL_secureRequiredType tL_secureRequiredType = b68Var.F;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            TLRPC.TL_secureRequiredType tL_secureRequiredType2 = b68Var.G;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            z3a z3aVar2 = b68Var.k1;
            ArrayList arrayList3 = b68Var.l1;
            z3a z3aVar3 = b68Var.m1;
            linearLayout = b68Var.g0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                z3aVar = b68Var.n1;
            }
            i58Var.c(tL_secureRequiredType, null, jSONObject3, tL_secureRequiredType2, jSONObject4, null, z3aVar2, arrayList3, z3aVar3, z3aVar, of7Var, tp4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = b68Var.x1;
        if (hashMap != null) {
        }
        hashMap2 = b68Var.y1;
        if (hashMap2 != null) {
        }
        i58 i58Var2 = b68Var.C1;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = b68Var.F;
        if (jSONObject == null) {
        }
        TLRPC.TL_secureRequiredType tL_secureRequiredType22 = b68Var.G;
        if (jSONObject2 == null) {
        }
        z3a z3aVar22 = b68Var.k1;
        ArrayList arrayList32 = b68Var.l1;
        z3a z3aVar32 = b68Var.m1;
        linearLayout = b68Var.g0;
        if (linearLayout != null) {
            z3aVar = b68Var.n1;
        }
        i58Var2.c(tL_secureRequiredType3, null, jSONObject3, tL_secureRequiredType22, jSONObject4, null, z3aVar22, arrayList32, z3aVar32, z3aVar, of7Var, tp4Var);
        return r17;
    }
}
