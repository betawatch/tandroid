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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d98 extends d6 {
    public final /* synthetic */ s98 a;

    public d98(s98 s98Var) {
        this.a = s98Var;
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
        s98 s98Var = this.a;
        int i6 = s98Var.b;
        if (i == -1) {
            if (s98Var.P0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                s98Var.O0(false);
            }
            s98Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (s98Var.getParentActivity() != null) {
                gd6 gd6Var = new gd6(s98Var.getParentActivity(), null);
                String M0 = ii6.M0(2131747201, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new pj(this, ii6.M0(2131747199, null), (byte) 2), indexOf, lastIndexOf - 1, 33);
                }
                gd6Var.setText(spannableStringBuilder);
                gd6Var.setTextSize(1, 16.0f);
                gzb.G(gd6Var, eyb.e5, null);
                gzb.C(gd6Var, eyb.f5, null);
                gd6Var.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                gd6Var.setMovementMethod(new xl((byte) 0));
                gzb.X(gd6Var, eyb.d5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(s98Var.getParentActivity());
                alertDialog$Builder.n(gd6Var);
                String M02 = ii6.M0(2131747200, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M02;
                alertDialog$Builder.g(ii6.M0(2131752000, null), null);
                s98Var.showDialog(deVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                s98Var.F1(false);
                return;
            }
            if (i6 == 7) {
                s98Var.K1[s98Var.J1].h(null);
                return;
            }
            j38 j38Var = new j38(this, (byte) 6);
            yt4 yt4Var = new yt4(this, j38Var, false, (byte) 15);
            if (i6 == 4) {
                if (s98Var.f) {
                    obj = s98Var.e1;
                } else if (s98Var.R0()) {
                    return;
                } else {
                    obj = s98Var.Z[0].getText().toString();
                }
                s98Var.C1.c(s98Var.F, obj, null, null, null, null, null, null, null, null, j38Var, yt4Var);
            } else if (i6 == 3) {
                if (s98Var.f) {
                    i5 = ((e) s98Var).currentAccount;
                    str = glc.h(i5).f().phone;
                } else {
                    if (s98Var.R0()) {
                        return;
                    }
                    str = s98Var.Z[1].getText().toString() + s98Var.Z[2].getText().toString();
                }
                s98Var.C1.c(s98Var.F, str, null, null, null, null, null, null, null, null, j38Var, yt4Var);
            } else if (i6 == 2) {
                if (!s98Var.p1.isEmpty() || s98Var.R0()) {
                    return;
                }
                String str2 = s98Var.a;
                if (str2 == null || str2.equals(s98Var.g1())) {
                    s98Var.finishFragment();
                    return;
                }
                if (!s98Var.w0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", s98Var.Z[0].getText().toString());
                        jSONObject.put("street_line2", s98Var.Z[1].getText().toString());
                        jSONObject.put("post_code", s98Var.Z[2].getText().toString());
                        jSONObject.put("city", s98Var.Z[3].getText().toString());
                        jSONObject.put("state", s98Var.Z[4].getText().toString());
                        jSONObject.put("country_code", s98Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = s98Var.x1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = s98Var.y1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    s98Var.C1.c(s98Var.F, null, jSONObject != null ? jSONObject.toString() : null, s98Var.G, null, s98Var.j1, s98Var.k1, s98Var.l1, null, null, j38Var, yt4Var);
                }
                jSONObject = null;
                hashMap = s98Var.x1;
                if (hashMap != null) {
                }
                hashMap2 = s98Var.y1;
                if (hashMap2 != null) {
                }
                s98Var.C1.c(s98Var.F, null, jSONObject != null ? jSONObject.toString() : null, s98Var.G, null, s98Var.j1, s98Var.k1, s98Var.l1, null, null, j38Var, yt4Var);
            } else if (i6 == 1) {
                if (!c(j38Var, yt4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = s98Var.Z[0].getText().toString();
                verifyemail.verification = tL_emailVerificationCode;
                i2 = ((e) s98Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new jv0(this, j38Var, yt4Var, verifyemail, (byte) 14));
                i3 = ((e) s98Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) s98Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            s98Var.R1(true, true);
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
    public final boolean c(j38 j38Var, yt4 yt4Var) {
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
        s98 s98Var = this.a;
        int[] iArr = s98Var.y;
        boolean[] zArr = s98Var.u0;
        char c4 = 0;
        if (!s98Var.p1.isEmpty() || s98Var.R0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        l7a l7aVar = null;
        ?? r15 = 1;
        if (s98Var.v0) {
            s98Var.v0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    s98Var.Z[i5].setErrorText(ii6.M0(2131747091, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? ii6.D0().S0(s98Var.b0[c4].getText().toString(), r15, r15) : s98Var.Z[c4].getText().toString();
                        String S02 = zArr[r15] ? ii6.D0().S0(s98Var.b0[r15].getText().toString(), r15, r15) : s98Var.Z[r15].getText().toString();
                        String S03 = zArr[c5] ? ii6.D0().S0(s98Var.b0[c5].getText().toString(), r15, r15) : s98Var.Z[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            s98Var.D1(s98Var.Z[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(s98Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = ii6.a0("PassportNameCheckAlert", null, 2131747145, objArr);
                            de deVar = alertDialog$Builder.a;
                            deVar.U = a0;
                            deVar.S = ii6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(ii6.M0(2131751313, null), new ei(this, S0, S02, S03, j38Var, yt4Var, (byte) 4));
                            alertDialog$Builder.g(ii6.M0(2131751294, null), new qh(this, i3, (byte) 16));
                            s98Var.showDialog(deVar);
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
        String str = s98Var.a;
        if (str == null || str.equals(s98Var.g1())) {
            s98Var.finishFragment();
            return r16;
        }
        try {
            if (s98Var.w0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(s98Var.t1);
                if (s98Var.F.native_names) {
                    if (s98Var.r0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", s98Var.b0[r16].getText().toString());
                        hashMap3.put("middle_name_native", s98Var.b0[r17].getText().toString());
                        hashMap3.put("last_name_native", s98Var.b0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", s98Var.Z[r16].getText().toString());
                        hashMap3.put("middle_name_native", s98Var.Z[r17].getText().toString());
                        hashMap3.put("last_name_native", s98Var.Z[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", s98Var.Z[r16].getText().toString());
                hashMap3.put("middle_name", s98Var.Z[r17].getText().toString());
                hashMap3.put("last_name", s98Var.Z[c].getText().toString());
                hashMap3.put("birth_date", s98Var.Z[i].getText().toString());
                hashMap3.put("gender", s98Var.x);
                hashMap3.put("country_code", s98Var.s);
                hashMap3.put("residence_country_code", s98Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new os7(this, (byte) 5));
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
        if (s98Var.G != null) {
            HashMap hashMap4 = new HashMap(s98Var.u1);
            hashMap4.put("document_no", s98Var.Z[7].getText().toString());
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
                Collections.sort(arrayList2, new os7(this, (byte) 6));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = s98Var.x1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = s98Var.y1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            y88 y88Var = s98Var.C1;
            TLRPC.TL_secureRequiredType tL_secureRequiredType = s98Var.F;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            TLRPC.TL_secureRequiredType tL_secureRequiredType2 = s98Var.G;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            l7a l7aVar2 = s98Var.k1;
            ArrayList arrayList3 = s98Var.l1;
            l7a l7aVar3 = s98Var.m1;
            linearLayout = s98Var.g0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                l7aVar = s98Var.n1;
            }
            y88Var.c(tL_secureRequiredType, null, jSONObject3, tL_secureRequiredType2, jSONObject4, null, l7aVar2, arrayList3, l7aVar3, l7aVar, j38Var, yt4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = s98Var.x1;
        if (hashMap != null) {
        }
        hashMap2 = s98Var.y1;
        if (hashMap2 != null) {
        }
        y88 y88Var2 = s98Var.C1;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = s98Var.F;
        if (jSONObject == null) {
        }
        TLRPC.TL_secureRequiredType tL_secureRequiredType22 = s98Var.G;
        if (jSONObject2 == null) {
        }
        l7a l7aVar22 = s98Var.k1;
        ArrayList arrayList32 = s98Var.l1;
        l7a l7aVar32 = s98Var.m1;
        linearLayout = s98Var.g0;
        if (linearLayout != null) {
            l7aVar = s98Var.n1;
        }
        y88Var2.c(tL_secureRequiredType3, null, jSONObject3, tL_secureRequiredType22, jSONObject4, null, l7aVar22, arrayList32, l7aVar32, l7aVar, j38Var, yt4Var);
        return r17;
    }
}
