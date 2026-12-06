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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c78 extends d6 {
    public final /* synthetic */ r78 a;

    public c78(r78 r78Var) {
        this.a = r78Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x020c  */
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
        r78 r78Var = this.a;
        int i6 = r78Var.b;
        if (i == -1) {
            if (r78Var.O0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                r78Var.N0(false);
            }
            r78Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (r78Var.getParentActivity() != null) {
                db6 db6Var = new db6(r78Var.getParentActivity(), null);
                String M0 = fg6.M0(2131747234, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new jj(this, fg6.M0(2131747232, null), (byte) 2), indexOf, lastIndexOf - 1, 33);
                }
                db6Var.setText(spannableStringBuilder);
                db6Var.setTextSize(1, 16.0f);
                qwb.G(db6Var, svb.k5, null);
                qwb.C(db6Var, svb.l5, null);
                db6Var.setPadding(ul.M(23.0f), 0, ul.M(23.0f), 0);
                db6Var.setMovementMethod(new ql((byte) 0));
                qwb.X(db6Var, svb.j5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r78Var.getParentActivity());
                alertDialog$Builder.n(db6Var);
                String M02 = fg6.M0(2131747233, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M02;
                alertDialog$Builder.g(fg6.M0(2131751999, null), null);
                r78Var.showDialog(wdVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                r78Var.E1(false);
                return;
            }
            if (i6 == 7) {
                r78Var.K1[r78Var.J1].h(null);
                return;
            }
            k58 k58Var = new k58(this, (byte) 2);
            et4 et4Var = new et4(this, k58Var, false, (byte) 15);
            if (i6 == 4) {
                if (r78Var.f) {
                    obj = r78Var.e1;
                } else if (r78Var.Q0()) {
                    return;
                } else {
                    obj = r78Var.Z[0].getText().toString();
                }
                r78Var.C1.c(r78Var.F, obj, null, null, null, null, null, null, null, null, k58Var, et4Var);
            } else if (i6 == 3) {
                if (r78Var.f) {
                    i5 = ((e) r78Var).currentAccount;
                    str = uic.h(i5).f().phone;
                } else {
                    if (r78Var.Q0()) {
                        return;
                    }
                    str = r78Var.Z[1].getText().toString() + r78Var.Z[2].getText().toString();
                }
                r78Var.C1.c(r78Var.F, str, null, null, null, null, null, null, null, null, k58Var, et4Var);
            } else if (i6 == 2) {
                if (!r78Var.p1.isEmpty() || r78Var.Q0()) {
                    return;
                }
                String str2 = r78Var.a;
                if (str2 == null || str2.equals(r78Var.f1())) {
                    r78Var.finishFragment();
                    return;
                }
                if (!r78Var.w0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", r78Var.Z[0].getText().toString());
                        jSONObject.put("street_line2", r78Var.Z[1].getText().toString());
                        jSONObject.put("post_code", r78Var.Z[2].getText().toString());
                        jSONObject.put("city", r78Var.Z[3].getText().toString());
                        jSONObject.put("state", r78Var.Z[4].getText().toString());
                        jSONObject.put("country_code", r78Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = r78Var.x1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = r78Var.y1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    r78Var.C1.c(r78Var.F, null, jSONObject != null ? jSONObject.toString() : null, r78Var.G, null, r78Var.j1, r78Var.k1, r78Var.l1, null, null, k58Var, et4Var);
                }
                jSONObject = null;
                hashMap = r78Var.x1;
                if (hashMap != null) {
                }
                hashMap2 = r78Var.y1;
                if (hashMap2 != null) {
                }
                r78Var.C1.c(r78Var.F, null, jSONObject != null ? jSONObject.toString() : null, r78Var.G, null, r78Var.j1, r78Var.k1, r78Var.l1, null, null, k58Var, et4Var);
            } else if (i6 == 1) {
                if (!c(k58Var, et4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = r78Var.Z[0].getText().toString();
                verifyemail.verification = tL_emailVerificationCode;
                i2 = ((e) r78Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new ev0(this, k58Var, et4Var, verifyemail, (byte) 14));
                i3 = ((e) r78Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) r78Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            r78Var.Q1(true, true);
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
    public final boolean c(k58 k58Var, et4 et4Var) {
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
        r78 r78Var = this.a;
        int[] iArr = r78Var.y;
        boolean[] zArr = r78Var.u0;
        char c4 = 0;
        if (!r78Var.p1.isEmpty() || r78Var.Q0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        r5a r5aVar = null;
        ?? r15 = 1;
        if (r78Var.v0) {
            r78Var.v0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    r78Var.Z[i5].setErrorText(fg6.M0(2131747124, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? fg6.D0().S0(r78Var.b0[c4].getText().toString(), r15, r15) : r78Var.Z[c4].getText().toString();
                        String S02 = zArr[r15] ? fg6.D0().S0(r78Var.b0[r15].getText().toString(), r15, r15) : r78Var.Z[r15].getText().toString();
                        String S03 = zArr[c5] ? fg6.D0().S0(r78Var.b0[c5].getText().toString(), r15, r15) : r78Var.Z[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            r78Var.C1(r78Var.Z[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r78Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = fg6.a0("PassportNameCheckAlert", null, 2131747178, objArr);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.U = a0;
                            wdVar.S = fg6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(fg6.M0(2131751312, null), new yh(this, S0, S02, S03, k58Var, et4Var, (byte) 4));
                            alertDialog$Builder.g(fg6.M0(2131751293, null), new kh(this, i3, (byte) 17));
                            r78Var.showDialog(wdVar);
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
        String str = r78Var.a;
        if (str == null || str.equals(r78Var.f1())) {
            r78Var.finishFragment();
            return r16;
        }
        try {
            if (r78Var.w0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(r78Var.t1);
                if (r78Var.F.native_names) {
                    if (r78Var.r0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", r78Var.b0[r16].getText().toString());
                        hashMap3.put("middle_name_native", r78Var.b0[r17].getText().toString());
                        hashMap3.put("last_name_native", r78Var.b0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", r78Var.Z[r16].getText().toString());
                        hashMap3.put("middle_name_native", r78Var.Z[r17].getText().toString());
                        hashMap3.put("last_name_native", r78Var.Z[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", r78Var.Z[r16].getText().toString());
                hashMap3.put("middle_name", r78Var.Z[r17].getText().toString());
                hashMap3.put("last_name", r78Var.Z[c].getText().toString());
                hashMap3.put("birth_date", r78Var.Z[i].getText().toString());
                hashMap3.put("gender", r78Var.x);
                hashMap3.put("country_code", r78Var.s);
                hashMap3.put("residence_country_code", r78Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new ir7(this, (byte) 4));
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
        if (r78Var.G != null) {
            HashMap hashMap4 = new HashMap(r78Var.u1);
            hashMap4.put("document_no", r78Var.Z[7].getText().toString());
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
                Collections.sort(arrayList2, new ir7(this, (byte) 5));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = r78Var.x1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = r78Var.y1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            z68 z68Var = r78Var.C1;
            TLRPC.TL_secureRequiredType tL_secureRequiredType = r78Var.F;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            TLRPC.TL_secureRequiredType tL_secureRequiredType2 = r78Var.G;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            r5a r5aVar2 = r78Var.k1;
            ArrayList arrayList3 = r78Var.l1;
            r5a r5aVar3 = r78Var.m1;
            linearLayout = r78Var.g0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                r5aVar = r78Var.n1;
            }
            z68Var.c(tL_secureRequiredType, null, jSONObject3, tL_secureRequiredType2, jSONObject4, null, r5aVar2, arrayList3, r5aVar3, r5aVar, k58Var, et4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = r78Var.x1;
        if (hashMap != null) {
        }
        hashMap2 = r78Var.y1;
        if (hashMap2 != null) {
        }
        z68 z68Var2 = r78Var.C1;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = r78Var.F;
        if (jSONObject == null) {
        }
        TLRPC.TL_secureRequiredType tL_secureRequiredType22 = r78Var.G;
        if (jSONObject2 == null) {
        }
        r5a r5aVar22 = r78Var.k1;
        ArrayList arrayList32 = r78Var.l1;
        r5a r5aVar32 = r78Var.m1;
        linearLayout = r78Var.g0;
        if (linearLayout != null) {
            r5aVar = r78Var.n1;
        }
        z68Var2.c(tL_secureRequiredType3, null, jSONObject3, tL_secureRequiredType22, jSONObject4, null, r5aVar22, arrayList32, r5aVar32, r5aVar, k58Var, et4Var);
        return r17;
    }
}
