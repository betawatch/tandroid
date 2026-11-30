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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r38 extends d6 {
    public final /* synthetic */ g48 a;

    public r38(g48 g48Var) {
        this.a = g48Var;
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
        g48 g48Var = this.a;
        int i6 = g48Var.b;
        if (i == -1) {
            if (g48Var.N0(true)) {
                return;
            }
            if (i6 == 0 || i6 == 5) {
                g48Var.M0(false);
            }
            g48Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (g48Var.getParentActivity() != null) {
                v86 v86Var = new v86(g48Var.getParentActivity(), null);
                String M0 = xd6.M0(2131747278, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf(42);
                int lastIndexOf = M0.lastIndexOf(42);
                if (indexOf != -1 && lastIndexOf != -1) {
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new vi(this, xd6.M0(2131747276, null), (byte) 2), indexOf, lastIndexOf - 1, 33);
                }
                v86Var.setText(spannableStringBuilder);
                v86Var.setTextSize(1, 16.0f);
                vsb.G(v86Var, xrb.k5, null);
                vsb.C(v86Var, xrb.l5, null);
                v86Var.setPadding(hl.M(23.0f), 0, hl.M(23.0f), 0);
                v86Var.setMovementMethod(new dl((byte) 0));
                vsb.X(v86Var, xrb.j5, null);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(g48Var.getParentActivity());
                alertDialog$Builder.n(v86Var);
                String M02 = xd6.M0(2131747277, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M02;
                alertDialog$Builder.g(xd6.M0(2131751998, null), null);
                g48Var.showDialog(idVar);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i6 == 5) {
                g48Var.D1(false);
                return;
            }
            if (i6 == 7) {
                g48Var.K1[g48Var.J1].h(null);
                return;
            }
            qg7 qg7Var = new qg7(this, (byte) 24);
            wn4 wn4Var = new wn4(this, qg7Var, false, (byte) 17);
            if (i6 == 4) {
                if (g48Var.f) {
                    obj = g48Var.e1;
                } else if (g48Var.P0()) {
                    return;
                } else {
                    obj = g48Var.Z[0].getText().toString();
                }
                g48Var.C1.c(g48Var.F, obj, null, null, null, null, null, null, null, null, qg7Var, wn4Var);
            } else if (i6 == 3) {
                if (g48Var.f) {
                    i5 = ((e) g48Var).currentAccount;
                    str = wec.h(i5).f().phone;
                } else {
                    if (g48Var.P0()) {
                        return;
                    }
                    str = g48Var.Z[1].getText().toString() + g48Var.Z[2].getText().toString();
                }
                g48Var.C1.c(g48Var.F, str, null, null, null, null, null, null, null, null, qg7Var, wn4Var);
            } else if (i6 == 2) {
                if (!g48Var.p1.isEmpty() || g48Var.P0()) {
                    return;
                }
                String str2 = g48Var.a;
                if (str2 == null || str2.equals(g48Var.e1())) {
                    g48Var.finishFragment();
                    return;
                }
                if (!g48Var.w0) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("street_line1", g48Var.Z[0].getText().toString());
                        jSONObject.put("street_line2", g48Var.Z[1].getText().toString());
                        jSONObject.put("post_code", g48Var.Z[2].getText().toString());
                        jSONObject.put("city", g48Var.Z[3].getText().toString());
                        jSONObject.put("state", g48Var.Z[4].getText().toString());
                        jSONObject.put("country_code", g48Var.s);
                    } catch (Exception unused) {
                    }
                    hashMap = g48Var.x1;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    hashMap2 = g48Var.y1;
                    if (hashMap2 != null) {
                        hashMap2.clear();
                    }
                    g48Var.C1.c(g48Var.F, null, jSONObject != null ? jSONObject.toString() : null, g48Var.G, null, g48Var.j1, g48Var.k1, g48Var.l1, null, null, qg7Var, wn4Var);
                }
                jSONObject = null;
                hashMap = g48Var.x1;
                if (hashMap != null) {
                }
                hashMap2 = g48Var.y1;
                if (hashMap2 != null) {
                }
                g48Var.C1.c(g48Var.F, null, jSONObject != null ? jSONObject.toString() : null, g48Var.G, null, g48Var.j1, g48Var.k1, g48Var.l1, null, null, qg7Var, wn4Var);
            } else if (i6 == 1) {
                if (!c(qg7Var, wn4Var)) {
                    return;
                }
            } else if (i6 == 6) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = g48Var.Z[0].getText().toString();
                verifyemail.verification = tL_emailVerificationCode;
                i2 = ((e) g48Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new au0(this, qg7Var, wn4Var, verifyemail, (byte) 13));
                i3 = ((e) g48Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                i4 = ((e) g48Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i4);
            }
            g48Var.P1(true, true);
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
    public final boolean c(qg7 qg7Var, wn4 wn4Var) {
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
        g48 g48Var = this.a;
        int[] iArr = g48Var.y;
        boolean[] zArr = g48Var.u0;
        char c4 = 0;
        if (!g48Var.p1.isEmpty() || g48Var.P0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        g2a g2aVar = null;
        ?? r15 = 1;
        if (g48Var.v0) {
            g48Var.v0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    g48Var.Z[i5].setErrorText(xd6.M0(2131747168, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? xd6.D0().S0(g48Var.b0[c4].getText().toString(), r15, r15) : g48Var.Z[c4].getText().toString();
                        String S02 = zArr[r15] ? xd6.D0().S0(g48Var.b0[r15].getText().toString(), r15, r15) : g48Var.Z[r15].getText().toString();
                        String S03 = zArr[c5] ? xd6.D0().S0(g48Var.b0[c5].getText().toString(), r15, r15) : g48Var.Z[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            g48Var.B1(g48Var.Z[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(g48Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = xd6.a0("PassportNameCheckAlert", null, 2131747222, objArr);
                            id idVar = alertDialog$Builder.a;
                            idVar.U = a0;
                            idVar.S = xd6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(xd6.M0(2131751311, null), new kh(this, S0, S02, S03, qg7Var, wn4Var, (byte) 4));
                            alertDialog$Builder.g(xd6.M0(2131751292, null), new wg(this, i3, (byte) 17));
                            g48Var.showDialog(idVar);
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
        String str = g48Var.a;
        if (str == null || str.equals(g48Var.e1())) {
            g48Var.finishFragment();
            return r16;
        }
        try {
            if (g48Var.w0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(g48Var.t1);
                if (g48Var.F.native_names) {
                    if (g48Var.r0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", g48Var.b0[r16].getText().toString());
                        hashMap3.put("middle_name_native", g48Var.b0[r17].getText().toString());
                        hashMap3.put("last_name_native", g48Var.b0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", g48Var.Z[r16].getText().toString());
                        hashMap3.put("middle_name_native", g48Var.Z[r17].getText().toString());
                        hashMap3.put("last_name_native", g48Var.Z[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", g48Var.Z[r16].getText().toString());
                hashMap3.put("middle_name", g48Var.Z[r17].getText().toString());
                hashMap3.put("last_name", g48Var.Z[c].getText().toString());
                hashMap3.put("birth_date", g48Var.Z[i].getText().toString());
                hashMap3.put("gender", g48Var.x);
                hashMap3.put("country_code", g48Var.s);
                hashMap3.put("residence_country_code", g48Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new xo7(this, (byte) 4));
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
        if (g48Var.G != null) {
            HashMap hashMap4 = new HashMap(g48Var.u1);
            hashMap4.put("document_no", g48Var.Z[7].getText().toString());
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
                Collections.sort(arrayList2, new xo7(this, (byte) 5));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = g48Var.x1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = g48Var.y1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            o38 o38Var = g48Var.C1;
            TLRPC.TL_secureRequiredType tL_secureRequiredType = g48Var.F;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            TLRPC.TL_secureRequiredType tL_secureRequiredType2 = g48Var.G;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            g2a g2aVar2 = g48Var.k1;
            ArrayList arrayList3 = g48Var.l1;
            g2a g2aVar3 = g48Var.m1;
            linearLayout = g48Var.g0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                g2aVar = g48Var.n1;
            }
            o38Var.c(tL_secureRequiredType, null, jSONObject3, tL_secureRequiredType2, jSONObject4, null, g2aVar2, arrayList3, g2aVar3, g2aVar, qg7Var, wn4Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = g48Var.x1;
        if (hashMap != null) {
        }
        hashMap2 = g48Var.y1;
        if (hashMap2 != null) {
        }
        o38 o38Var2 = g48Var.C1;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = g48Var.F;
        if (jSONObject == null) {
        }
        TLRPC.TL_secureRequiredType tL_secureRequiredType22 = g48Var.G;
        if (jSONObject2 == null) {
        }
        g2a g2aVar22 = g48Var.k1;
        ArrayList arrayList32 = g48Var.l1;
        g2a g2aVar32 = g48Var.m1;
        linearLayout = g48Var.g0;
        if (linearLayout != null) {
            g2aVar = g48Var.n1;
        }
        o38Var2.c(tL_secureRequiredType3, null, jSONObject3, tL_secureRequiredType22, jSONObject4, null, g2aVar22, arrayList32, g2aVar32, g2aVar, qg7Var, wn4Var);
        return r17;
    }
}
