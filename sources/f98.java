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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f98 extends d6 {
    public final /* synthetic */ u98 a;

    public f98(u98 u98Var) {
        this.a = u98Var;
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
        u98 u98Var = this.a;
        int i6 = u98Var.b;
        if (i == -1) {
            if (u98Var.P0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                u98Var.O0(false);
            }
            u98Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (u98Var.getParentActivity() != null) {
                id6 id6Var = new id6(u98Var.getParentActivity(), null);
                String M0 = ki6.M0(2131747201, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new pj(this, ki6.M0(2131747199, null), (byte) 2), indexOf, lastIndexOf - 1, 33);
                }
                id6Var.setText(spannableStringBuilder);
                id6Var.setTextSize(1, 16.0f);
                izb.G(id6Var, gyb.e5, null);
                izb.C(id6Var, gyb.f5, null);
                id6Var.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                id6Var.setMovementMethod(new xl((byte) 0));
                izb.X(id6Var, gyb.d5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u98Var.getParentActivity());
                alertDialog$Builder.n(id6Var);
                String M02 = ki6.M0(2131747200, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M02;
                alertDialog$Builder.g(ki6.M0(2131752000, null), null);
                u98Var.showDialog(deVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                u98Var.F1(false);
                return;
            }
            if (i6 == 7) {
                u98Var.K1[u98Var.J1].h(null);
                return;
            }
            j28 j28Var = new j28(this, (byte) 7);
            yt4 yt4Var = new yt4(this, j28Var, false, (byte) 15);
            if (i6 == 4) {
                if (u98Var.f) {
                    obj = u98Var.e1;
                } else if (u98Var.R0()) {
                    return;
                } else {
                    obj = u98Var.Z[0].getText().toString();
                }
                u98Var.C1.c(u98Var.F, obj, null, null, null, null, null, null, null, null, j28Var, yt4Var);
            } else if (i6 == 3) {
                if (u98Var.f) {
                    i5 = ((e) u98Var).currentAccount;
                    str = ilc.h(i5).f().phone;
                } else {
                    if (u98Var.R0()) {
                        return;
                    }
                    str = u98Var.Z[1].getText().toString() + u98Var.Z[2].getText().toString();
                }
                u98Var.C1.c(u98Var.F, str, null, null, null, null, null, null, null, null, j28Var, yt4Var);
            } else if (i6 == 2) {
                if (!u98Var.p1.isEmpty() || u98Var.R0()) {
                    return;
                }
                String str2 = u98Var.a;
                if (str2 == null || str2.equals(u98Var.g1())) {
                    u98Var.finishFragment();
                    return;
                }
                if (!u98Var.w0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", u98Var.Z[0].getText().toString());
                        jSONObject.put("street_line2", u98Var.Z[1].getText().toString());
                        jSONObject.put("post_code", u98Var.Z[2].getText().toString());
                        jSONObject.put("city", u98Var.Z[3].getText().toString());
                        jSONObject.put("state", u98Var.Z[4].getText().toString());
                        jSONObject.put("country_code", u98Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = u98Var.x1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = u98Var.y1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    u98Var.C1.c(u98Var.F, null, jSONObject != null ? jSONObject.toString() : null, u98Var.G, null, u98Var.j1, u98Var.k1, u98Var.l1, null, null, j28Var, yt4Var);
                }
                jSONObject = null;
                hashMap = u98Var.x1;
                if (hashMap != null) {
                }
                hashMap2 = u98Var.y1;
                if (hashMap2 != null) {
                }
                u98Var.C1.c(u98Var.F, null, jSONObject != null ? jSONObject.toString() : null, u98Var.G, null, u98Var.j1, u98Var.k1, u98Var.l1, null, null, j28Var, yt4Var);
            } else if (i6 == 1) {
                if (!c(j28Var, yt4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = u98Var.Z[0].getText().toString();
                verifyemail.verification = tL_emailVerificationCode;
                i2 = ((e) u98Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new jv0(this, j28Var, yt4Var, verifyemail, (byte) 14));
                i3 = ((e) u98Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) u98Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            u98Var.R1(true, true);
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
    public final boolean c(j28 j28Var, yt4 yt4Var) {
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
        u98 u98Var = this.a;
        int[] iArr = u98Var.y;
        boolean[] zArr = u98Var.u0;
        char c4 = 0;
        if (!u98Var.p1.isEmpty() || u98Var.R0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        n7a n7aVar = null;
        ?? r15 = 1;
        if (u98Var.v0) {
            u98Var.v0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    u98Var.Z[i5].setErrorText(ki6.M0(2131747091, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? ki6.D0().S0(u98Var.b0[c4].getText().toString(), r15, r15) : u98Var.Z[c4].getText().toString();
                        String S02 = zArr[r15] ? ki6.D0().S0(u98Var.b0[r15].getText().toString(), r15, r15) : u98Var.Z[r15].getText().toString();
                        String S03 = zArr[c5] ? ki6.D0().S0(u98Var.b0[c5].getText().toString(), r15, r15) : u98Var.Z[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            u98Var.D1(u98Var.Z[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u98Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = ki6.a0("PassportNameCheckAlert", null, 2131747145, objArr);
                            de deVar = alertDialog$Builder.a;
                            deVar.U = a0;
                            deVar.S = ki6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(ki6.M0(2131751313, null), new ei(this, S0, S02, S03, j28Var, yt4Var, (byte) 4));
                            alertDialog$Builder.g(ki6.M0(2131751294, null), new qh(this, i3, (byte) 16));
                            u98Var.showDialog(deVar);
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
        String str = u98Var.a;
        if (str == null || str.equals(u98Var.g1())) {
            u98Var.finishFragment();
            return r16;
        }
        try {
            if (u98Var.w0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(u98Var.t1);
                if (u98Var.F.native_names) {
                    if (u98Var.r0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", u98Var.b0[r16].getText().toString());
                        hashMap3.put("middle_name_native", u98Var.b0[r17].getText().toString());
                        hashMap3.put("last_name_native", u98Var.b0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", u98Var.Z[r16].getText().toString());
                        hashMap3.put("middle_name_native", u98Var.Z[r17].getText().toString());
                        hashMap3.put("last_name_native", u98Var.Z[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", u98Var.Z[r16].getText().toString());
                hashMap3.put("middle_name", u98Var.Z[r17].getText().toString());
                hashMap3.put("last_name", u98Var.Z[c].getText().toString());
                hashMap3.put("birth_date", u98Var.Z[i].getText().toString());
                hashMap3.put("gender", u98Var.x);
                hashMap3.put("country_code", u98Var.s);
                hashMap3.put("residence_country_code", u98Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new qs7(this, (byte) 5));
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
        if (u98Var.G != null) {
            HashMap hashMap4 = new HashMap(u98Var.u1);
            hashMap4.put("document_no", u98Var.Z[7].getText().toString());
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
                Collections.sort(arrayList2, new qs7(this, (byte) 6));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = u98Var.x1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = u98Var.y1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            a98 a98Var = u98Var.C1;
            TLRPC.TL_secureRequiredType tL_secureRequiredType = u98Var.F;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            TLRPC.TL_secureRequiredType tL_secureRequiredType2 = u98Var.G;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            n7a n7aVar2 = u98Var.k1;
            ArrayList arrayList3 = u98Var.l1;
            n7a n7aVar3 = u98Var.m1;
            linearLayout = u98Var.g0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                n7aVar = u98Var.n1;
            }
            a98Var.c(tL_secureRequiredType, null, jSONObject3, tL_secureRequiredType2, jSONObject4, null, n7aVar2, arrayList3, n7aVar3, n7aVar, j28Var, yt4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = u98Var.x1;
        if (hashMap != null) {
        }
        hashMap2 = u98Var.y1;
        if (hashMap2 != null) {
        }
        a98 a98Var2 = u98Var.C1;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = u98Var.F;
        if (jSONObject == null) {
        }
        TLRPC.TL_secureRequiredType tL_secureRequiredType22 = u98Var.G;
        if (jSONObject2 == null) {
        }
        n7a n7aVar22 = u98Var.k1;
        ArrayList arrayList32 = u98Var.l1;
        n7a n7aVar32 = u98Var.m1;
        linearLayout = u98Var.g0;
        if (linearLayout != null) {
            n7aVar = u98Var.n1;
        }
        a98Var2.c(tL_secureRequiredType3, null, jSONObject3, tL_secureRequiredType22, jSONObject4, null, n7aVar22, arrayList32, n7aVar32, n7aVar, j28Var, yt4Var);
        return r17;
    }
}
