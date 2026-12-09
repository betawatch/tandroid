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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h88 extends d6 {
    public final /* synthetic */ w88 a;

    public h88(w88 w88Var) {
        this.a = w88Var;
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
        w88 w88Var = this.a;
        int i6 = w88Var.b;
        if (i == -1) {
            if (w88Var.O0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                w88Var.N0(false);
            }
            w88Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (w88Var.getParentActivity() != null) {
                ic6 ic6Var = new ic6(w88Var.getParentActivity(), null);
                String M0 = kh6.M0(2131747225, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new pj(this, kh6.M0(2131747223, null), (byte) 2), indexOf, lastIndexOf - 1, 33);
                }
                ic6Var.setText(spannableStringBuilder);
                ic6Var.setTextSize(1, 16.0f);
                lxb.G(ic6Var, nwb.k5, null);
                lxb.C(ic6Var, nwb.l5, null);
                ic6Var.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                ic6Var.setMovementMethod(new xl((byte) 0));
                lxb.X(ic6Var, nwb.j5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w88Var.getParentActivity());
                alertDialog$Builder.n(ic6Var);
                String M02 = kh6.M0(2131747224, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M02;
                alertDialog$Builder.g(kh6.M0(2131751999, null), null);
                w88Var.showDialog(deVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                w88Var.E1(false);
                return;
            }
            if (i6 == 7) {
                w88Var.K1[w88Var.J1].h(null);
                return;
            }
            o28 o28Var = new o28(this, (byte) 6);
            kt4 kt4Var = new kt4(this, o28Var, false, (byte) 15);
            if (i6 == 4) {
                if (w88Var.f) {
                    obj = w88Var.e1;
                } else if (w88Var.Q0()) {
                    return;
                } else {
                    obj = w88Var.Z[0].getText().toString();
                }
                w88Var.C1.c(w88Var.F, obj, null, null, null, null, null, null, null, null, o28Var, kt4Var);
            } else if (i6 == 3) {
                if (w88Var.f) {
                    i5 = ((e) w88Var).currentAccount;
                    str = njc.h(i5).f().phone;
                } else {
                    if (w88Var.Q0()) {
                        return;
                    }
                    str = w88Var.Z[1].getText().toString() + w88Var.Z[2].getText().toString();
                }
                w88Var.C1.c(w88Var.F, str, null, null, null, null, null, null, null, null, o28Var, kt4Var);
            } else if (i6 == 2) {
                if (!w88Var.p1.isEmpty() || w88Var.Q0()) {
                    return;
                }
                String str2 = w88Var.a;
                if (str2 == null || str2.equals(w88Var.f1())) {
                    w88Var.finishFragment();
                    return;
                }
                if (!w88Var.w0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", w88Var.Z[0].getText().toString());
                        jSONObject.put("street_line2", w88Var.Z[1].getText().toString());
                        jSONObject.put("post_code", w88Var.Z[2].getText().toString());
                        jSONObject.put("city", w88Var.Z[3].getText().toString());
                        jSONObject.put("state", w88Var.Z[4].getText().toString());
                        jSONObject.put("country_code", w88Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = w88Var.x1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = w88Var.y1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    w88Var.C1.c(w88Var.F, null, jSONObject != null ? jSONObject.toString() : null, w88Var.G, null, w88Var.j1, w88Var.k1, w88Var.l1, null, null, o28Var, kt4Var);
                }
                jSONObject = null;
                hashMap = w88Var.x1;
                if (hashMap != null) {
                }
                hashMap2 = w88Var.y1;
                if (hashMap2 != null) {
                }
                w88Var.C1.c(w88Var.F, null, jSONObject != null ? jSONObject.toString() : null, w88Var.G, null, w88Var.j1, w88Var.k1, w88Var.l1, null, null, o28Var, kt4Var);
            } else if (i6 == 1) {
                if (!c(o28Var, kt4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = w88Var.Z[0].getText().toString();
                verifyemail.verification = tL_emailVerificationCode;
                i2 = ((e) w88Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new jv0(this, o28Var, kt4Var, verifyemail, (byte) 14));
                i3 = ((e) w88Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) w88Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            w88Var.Q1(true, true);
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
    public final boolean c(o28 o28Var, kt4 kt4Var) {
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
        w88 w88Var = this.a;
        int[] iArr = w88Var.y;
        boolean[] zArr = w88Var.u0;
        char c4 = 0;
        if (!w88Var.p1.isEmpty() || w88Var.Q0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        l6a l6aVar = null;
        ?? r15 = 1;
        if (w88Var.v0) {
            w88Var.v0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    w88Var.Z[i5].setErrorText(kh6.M0(2131747115, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? kh6.D0().S0(w88Var.b0[c4].getText().toString(), r15, r15) : w88Var.Z[c4].getText().toString();
                        String S02 = zArr[r15] ? kh6.D0().S0(w88Var.b0[r15].getText().toString(), r15, r15) : w88Var.Z[r15].getText().toString();
                        String S03 = zArr[c5] ? kh6.D0().S0(w88Var.b0[c5].getText().toString(), r15, r15) : w88Var.Z[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            w88Var.C1(w88Var.Z[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w88Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = kh6.a0("PassportNameCheckAlert", null, 2131747169, objArr);
                            de deVar = alertDialog$Builder.a;
                            deVar.U = a0;
                            deVar.S = kh6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(kh6.M0(2131751312, null), new ei(this, S0, S02, S03, o28Var, kt4Var, (byte) 4));
                            alertDialog$Builder.g(kh6.M0(2131751293, null), new qh(this, i3, (byte) 17));
                            w88Var.showDialog(deVar);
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
        String str = w88Var.a;
        if (str == null || str.equals(w88Var.f1())) {
            w88Var.finishFragment();
            return r16;
        }
        try {
            if (w88Var.w0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(w88Var.t1);
                if (w88Var.F.native_names) {
                    if (w88Var.r0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", w88Var.b0[r16].getText().toString());
                        hashMap3.put("middle_name_native", w88Var.b0[r17].getText().toString());
                        hashMap3.put("last_name_native", w88Var.b0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", w88Var.Z[r16].getText().toString());
                        hashMap3.put("middle_name_native", w88Var.Z[r17].getText().toString());
                        hashMap3.put("last_name_native", w88Var.Z[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", w88Var.Z[r16].getText().toString());
                hashMap3.put("middle_name", w88Var.Z[r17].getText().toString());
                hashMap3.put("last_name", w88Var.Z[c].getText().toString());
                hashMap3.put("birth_date", w88Var.Z[i].getText().toString());
                hashMap3.put("gender", w88Var.x);
                hashMap3.put("country_code", w88Var.s);
                hashMap3.put("residence_country_code", w88Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new bs7(this, (byte) 5));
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
        if (w88Var.G != null) {
            HashMap hashMap4 = new HashMap(w88Var.u1);
            hashMap4.put("document_no", w88Var.Z[7].getText().toString());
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
                Collections.sort(arrayList2, new bs7(this, (byte) 6));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = w88Var.x1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = w88Var.y1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            e88 e88Var = w88Var.C1;
            TLRPC.TL_secureRequiredType tL_secureRequiredType = w88Var.F;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            TLRPC.TL_secureRequiredType tL_secureRequiredType2 = w88Var.G;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            l6a l6aVar2 = w88Var.k1;
            ArrayList arrayList3 = w88Var.l1;
            l6a l6aVar3 = w88Var.m1;
            linearLayout = w88Var.g0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                l6aVar = w88Var.n1;
            }
            e88Var.c(tL_secureRequiredType, null, jSONObject3, tL_secureRequiredType2, jSONObject4, null, l6aVar2, arrayList3, l6aVar3, l6aVar, o28Var, kt4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = w88Var.x1;
        if (hashMap != null) {
        }
        hashMap2 = w88Var.y1;
        if (hashMap2 != null) {
        }
        e88 e88Var2 = w88Var.C1;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = w88Var.F;
        if (jSONObject == null) {
        }
        TLRPC.TL_secureRequiredType tL_secureRequiredType22 = w88Var.G;
        if (jSONObject2 == null) {
        }
        l6a l6aVar22 = w88Var.k1;
        ArrayList arrayList32 = w88Var.l1;
        l6a l6aVar32 = w88Var.m1;
        linearLayout = w88Var.g0;
        if (linearLayout != null) {
            l6aVar = w88Var.n1;
        }
        e88Var2.c(tL_secureRequiredType3, null, jSONObject3, tL_secureRequiredType22, jSONObject4, null, l6aVar22, arrayList32, l6aVar32, l6aVar, o28Var, kt4Var);
        return r17;
    }
}
