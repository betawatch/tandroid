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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class k58 extends d6 {
    public final /* synthetic */ a68 a;

    public k58(a68 a68Var) {
        this.a = a68Var;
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
        a68 a68Var = this.a;
        int i6 = a68Var.b;
        if (i == -1) {
            if (a68Var.O0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                a68Var.N0(false);
            }
            a68Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (a68Var.getParentActivity() != null) {
                ma6 ma6Var = new ma6(a68Var.getParentActivity(), null);
                String M0 = of6.M0(2131747273, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new cj(this, of6.M0(2131747271, null), (byte) 2), indexOf, lastIndexOf - 1, 33);
                }
                ma6Var.setText(spannableStringBuilder);
                ma6Var.setTextSize(1, 16.0f);
                uub.G(ma6Var, wtb.k5, null);
                uub.C(ma6Var, wtb.l5, null);
                ma6Var.setPadding(ol.M(23.0f), 0, ol.M(23.0f), 0);
                ma6Var.setMovementMethod(new kl((byte) 0));
                uub.X(ma6Var, wtb.j5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(a68Var.getParentActivity());
                alertDialog$Builder.n(ma6Var);
                String M02 = of6.M0(2131747272, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M02;
                alertDialog$Builder.g(of6.M0(2131751998, null), null);
                a68Var.showDialog(pdVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                a68Var.E1(false);
                return;
            }
            if (i6 == 7) {
                a68Var.K1[a68Var.J1].h(null);
                return;
            }
            nf7 nf7Var = new nf7(this, (byte) 27);
            sp4 sp4Var = new sp4(this, nf7Var, false, (byte) 16);
            if (i6 == 4) {
                if (a68Var.f) {
                    obj = a68Var.e1;
                } else if (a68Var.Q0()) {
                    return;
                } else {
                    obj = a68Var.Z[0].getText().toString();
                }
                a68Var.C1.c(a68Var.F, obj, null, null, null, null, null, null, null, null, nf7Var, sp4Var);
            } else if (i6 == 3) {
                if (a68Var.f) {
                    i5 = ((e) a68Var).currentAccount;
                    str = xgc.h(i5).f().phone;
                } else {
                    if (a68Var.Q0()) {
                        return;
                    }
                    str = a68Var.Z[1].getText().toString() + a68Var.Z[2].getText().toString();
                }
                a68Var.C1.c(a68Var.F, str, null, null, null, null, null, null, null, null, nf7Var, sp4Var);
            } else if (i6 == 2) {
                if (!a68Var.p1.isEmpty() || a68Var.Q0()) {
                    return;
                }
                String str2 = a68Var.a;
                if (str2 == null || str2.equals(a68Var.f1())) {
                    a68Var.finishFragment();
                    return;
                }
                if (!a68Var.w0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", a68Var.Z[0].getText().toString());
                        jSONObject.put("street_line2", a68Var.Z[1].getText().toString());
                        jSONObject.put("post_code", a68Var.Z[2].getText().toString());
                        jSONObject.put("city", a68Var.Z[3].getText().toString());
                        jSONObject.put("state", a68Var.Z[4].getText().toString());
                        jSONObject.put("country_code", a68Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = a68Var.x1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = a68Var.y1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    a68Var.C1.c(a68Var.F, null, jSONObject != null ? jSONObject.toString() : null, a68Var.G, null, a68Var.j1, a68Var.k1, a68Var.l1, null, null, nf7Var, sp4Var);
                }
                jSONObject = null;
                hashMap = a68Var.x1;
                if (hashMap != null) {
                }
                hashMap2 = a68Var.y1;
                if (hashMap2 != null) {
                }
                a68Var.C1.c(a68Var.F, null, jSONObject != null ? jSONObject.toString() : null, a68Var.G, null, a68Var.j1, a68Var.k1, a68Var.l1, null, null, nf7Var, sp4Var);
            } else if (i6 == 1) {
                if (!c(nf7Var, sp4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = a68Var.Z[0].getText().toString();
                verifyemail.verification = tL_emailVerificationCode;
                i2 = ((e) a68Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new yu0(this, nf7Var, sp4Var, verifyemail, (byte) 13));
                i3 = ((e) a68Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) a68Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            a68Var.Q1(true, true);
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
    public final boolean c(nf7 nf7Var, sp4 sp4Var) {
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
        a68 a68Var = this.a;
        int[] iArr = a68Var.y;
        boolean[] zArr = a68Var.u0;
        char c4 = 0;
        if (!a68Var.p1.isEmpty() || a68Var.Q0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        y3a y3aVar = null;
        ?? r15 = 1;
        if (a68Var.v0) {
            a68Var.v0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    a68Var.Z[i5].setErrorText(of6.M0(2131747163, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? of6.D0().S0(a68Var.b0[c4].getText().toString(), r15, r15) : a68Var.Z[c4].getText().toString();
                        String S02 = zArr[r15] ? of6.D0().S0(a68Var.b0[r15].getText().toString(), r15, r15) : a68Var.Z[r15].getText().toString();
                        String S03 = zArr[c5] ? of6.D0().S0(a68Var.b0[c5].getText().toString(), r15, r15) : a68Var.Z[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            a68Var.C1(a68Var.Z[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(a68Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = of6.a0("PassportNameCheckAlert", null, 2131747217, objArr);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.U = a0;
                            pdVar.S = of6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(of6.M0(2131751311, null), new rh(this, S0, S02, S03, nf7Var, sp4Var, (byte) 4));
                            alertDialog$Builder.g(of6.M0(2131751292, null), new dh(this, i3, (byte) 17));
                            a68Var.showDialog(pdVar);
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
        String str = a68Var.a;
        if (str == null || str.equals(a68Var.f1())) {
            a68Var.finishFragment();
            return r16;
        }
        try {
            if (a68Var.w0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(a68Var.t1);
                if (a68Var.F.native_names) {
                    if (a68Var.r0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", a68Var.b0[r16].getText().toString());
                        hashMap3.put("middle_name_native", a68Var.b0[r17].getText().toString());
                        hashMap3.put("last_name_native", a68Var.b0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", a68Var.Z[r16].getText().toString());
                        hashMap3.put("middle_name_native", a68Var.Z[r17].getText().toString());
                        hashMap3.put("last_name_native", a68Var.Z[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", a68Var.Z[r16].getText().toString());
                hashMap3.put("middle_name", a68Var.Z[r17].getText().toString());
                hashMap3.put("last_name", a68Var.Z[c].getText().toString());
                hashMap3.put("birth_date", a68Var.Z[i].getText().toString());
                hashMap3.put("gender", a68Var.x);
                hashMap3.put("country_code", a68Var.s);
                hashMap3.put("residence_country_code", a68Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new oq7(this, (byte) 4));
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
        if (a68Var.G != null) {
            HashMap hashMap4 = new HashMap(a68Var.u1);
            hashMap4.put("document_no", a68Var.Z[7].getText().toString());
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
                Collections.sort(arrayList2, new oq7(this, (byte) 5));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = a68Var.x1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = a68Var.y1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            h58 h58Var = a68Var.C1;
            TLRPC.TL_secureRequiredType tL_secureRequiredType = a68Var.F;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            TLRPC.TL_secureRequiredType tL_secureRequiredType2 = a68Var.G;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            y3a y3aVar2 = a68Var.k1;
            ArrayList arrayList3 = a68Var.l1;
            y3a y3aVar3 = a68Var.m1;
            linearLayout = a68Var.g0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                y3aVar = a68Var.n1;
            }
            h58Var.c(tL_secureRequiredType, null, jSONObject3, tL_secureRequiredType2, jSONObject4, null, y3aVar2, arrayList3, y3aVar3, y3aVar, nf7Var, sp4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = a68Var.x1;
        if (hashMap != null) {
        }
        hashMap2 = a68Var.y1;
        if (hashMap2 != null) {
        }
        h58 h58Var2 = a68Var.C1;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = a68Var.F;
        if (jSONObject == null) {
        }
        TLRPC.TL_secureRequiredType tL_secureRequiredType22 = a68Var.G;
        if (jSONObject2 == null) {
        }
        y3a y3aVar22 = a68Var.k1;
        ArrayList arrayList32 = a68Var.l1;
        y3a y3aVar32 = a68Var.m1;
        linearLayout = a68Var.g0;
        if (linearLayout != null) {
            y3aVar = a68Var.n1;
        }
        h58Var2.c(tL_secureRequiredType3, null, jSONObject3, tL_secureRequiredType22, jSONObject4, null, y3aVar22, arrayList32, y3aVar32, y3aVar, nf7Var, sp4Var);
        return r17;
    }
}
