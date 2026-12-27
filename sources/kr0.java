// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kr0 implements zfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kr0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // zfe
    public final void a(Object obj, Object obj2, Object obj3) {
        String str;
        String str2;
        String str3;
        long j;
        long j2;
        rtb rtbVar;
        long j3 = 0;
        str = "NULL_ERROR";
        String str4 = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                or0 or0Var = (or0) this.b;
                xfe xfeVar = (xfe) this.c;
                Boolean bool = (Boolean) obj;
                yl0 yl0Var = (yl0) obj2;
                zl0 zl0Var = (zl0) obj3;
                or0Var.getClass();
                if (yl0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            zl0Var = or0Var.g(true);
                        }
                        String str5 = or0Var.g;
                        if (zl0Var != null) {
                            str4 = !TextUtils.isEmpty(str5) ? new String(zl0Var.b.doFinal(Utilities.v(or0Var.g)), StandardCharsets.UTF_8) : or0Var.g;
                        } else if (!TextUtils.isEmpty(str5)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        lk4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                xfeVar.a(bool, str4);
                return;
            case 1:
                bd2 bd2Var = (bd2) this.b;
                View view = (View) this.c;
                bd2Var.getClass();
                bd2Var.J0 = ((Boolean) obj).booleanValue();
                bd2Var.L0 = ((Boolean) obj2).booleanValue();
                bd2Var.M0 = ((Boolean) obj3).booleanValue();
                ee0 ee0Var = bd2Var.e;
                int M = an.M(bd2Var.J0 ? 16.0f : 32.0f);
                if (ee0Var.getRoundRadius()[0] != M) {
                    ValueAnimator valueAnimator = ee0Var.y;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(ee0Var.getRoundRadius()[0], M);
                    ee0Var.y = ofInt;
                    ofInt.addUpdateListener(new ug0(ee0Var, (byte) 0));
                    ee0Var.y.setDuration(200L);
                    ee0Var.y.start();
                }
                ((ymd) view).setChecked(bd2Var.J0);
                bd2Var.C0(false, true);
                if (bd2Var.S0) {
                    return;
                }
                TLRPC.Chat chat = bd2Var.B0;
                if (chat.forum == bd2Var.J0 && chat.forum_tabs == bd2Var.L0 && chat.forum_sidebar == bd2Var.M0) {
                    return;
                }
                if (!xg2.T(chat) && bd2Var.J0) {
                    Context parentActivity = bd2Var.getParentActivity();
                    if (parentActivity == null) {
                        parentActivity = LaunchActivity.N1;
                    }
                    if (parentActivity == null) {
                        parentActivity = a.b;
                    }
                    if (parentActivity != null) {
                        df dfVar = new df(3, null, parentActivity);
                        bd2Var.S0 = true;
                        dfVar.r(250L);
                        bd2Var.getMessagesController().R(bd2Var.getParentActivity(), bd2Var.A0, bd2Var, new db2(bd2Var, dfVar, r6), null);
                        return;
                    }
                    return;
                }
                TLRPC.Chat chat2 = bd2Var.B0;
                boolean z = chat2.forum_tabs != bd2Var.L0;
                r6 = chat2.forum_sidebar == bd2Var.M0 ? (byte) 0 : (byte) 1;
                bd2Var.getMessagesController().v5(bd2Var.A0, bd2Var.J0, bd2Var.L0, bd2Var.M0);
                TLRPC.Chat chat3 = bd2Var.B0;
                chat3.forum = bd2Var.J0;
                chat3.forum_tabs = bd2Var.L0;
                chat3.forum_sidebar = bd2Var.M0;
                if (z || r6 != 0) {
                    bd2Var.D0(z);
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                xfe xfeVar2 = (xfe) this.c;
                ppc ppcVar = (ppc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (ppcVar == null) {
                    if (tL_error == null || (str2 = tL_error.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    c.o("getSecretPhrase: no secret parts: ".concat(str2));
                    if (tL_error != null && (str3 = tL_error.text) != null) {
                        str = str3;
                    }
                    xfeVar2.a(null, str);
                    return;
                }
                final zd5 zd5Var = new zd5(xfeVar2, (byte) 0);
                ArrayList<Integer> arrayList = ppcVar.dcs;
                if (arrayList.size() <= 0) {
                    c.o("getSecretPhrase: no secret parts, zero dcs");
                    zd5Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
                    return;
                }
                final df dfVar2 = new df(3, null, c.E());
                dfVar2.r(500L);
                final long key_generate_temporary_private_key = ConferenceCall.key_generate_temporary_private_key();
                byte[] key_to_public_key = ConferenceCall.key_to_public_key(key_generate_temporary_private_key);
                final boolean[] zArr = new boolean[arrayList.size()];
                final jpc[] jpcVarArr = new jpc[arrayList.size()];
                final TLRPC.TL_error[] tL_errorArr = new TLRPC.TL_error[arrayList.size()];
                for (final int i = 0; i < arrayList.size(); i++) {
                    final int intValue = arrayList.get(i).intValue();
                    c.V("getSecretPhrase: requesting " + i + " part from dc" + intValue);
                    pid pidVar = new pid();
                    pidVar.token = ppcVar.token;
                    pidVar.public_key = key_to_public_key;
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(pidVar, new oc(b), new xfe() { // from class: ce5
                        @Override // xfe
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            jpc[] jpcVarArr2 = jpcVarArr;
                            TLRPC.TL_error[] tL_errorArr2 = tL_errorArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            zd5 zd5Var2 = zd5Var;
                            df dfVar3 = dfVar2;
                            boolean z2 = true;
                            zArr2[i2] = true;
                            jpcVarArr2[i2] = (jpc) obj4;
                            tL_errorArr2[i2] = (TLRPC.TL_error) obj5;
                            c.V("getSecretPhrase: received " + i2 + " part from dc" + i3);
                            for (int i4 = 0; i4 < zArr2.length; i4++) {
                                if (!zArr2[i4]) {
                                    z2 = false;
                                }
                            }
                            if (z2) {
                                c.V("getSecretPhrase: received all parts");
                                o oVar = new o(cVar2, dfVar3, zd5Var2, (byte) 19);
                                for (int i5 = 0; i5 < jpcVarArr2.length; i5++) {
                                    jpc jpcVar = jpcVarArr2[i5];
                                    if (jpcVar == null) {
                                        TLRPC.TL_error tL_error2 = tL_errorArr2[i5];
                                        StringBuilder l = uwb.l(i5, "getSecretPhrase: part ", ": ");
                                        String str6 = tL_error2.text;
                                        if (str6 == null) {
                                            str6 = "NULL_ERROR";
                                        }
                                        l.append(str6);
                                        c.o(l.toString());
                                        String str7 = tL_error2.text;
                                        oVar.a(null, str7 != null ? str7 : "NULL_ERROR");
                                        return;
                                    }
                                    if (jpcVar.data.length < 33) {
                                        StringBuilder l2 = uwb.l(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                        l2.append(jpcVarArr2[i5].data.length);
                                        l2.append(")");
                                        c.o(l2.toString());
                                        oVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                        return;
                                    }
                                }
                                Utilities.d.b(new dn7((Object) cVar2, (Object) jpcVarArr2, j4, (Object) oVar, (byte) 8));
                            }
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                oye oyeVar = (oye) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null) {
                    cVar2.G0(walletState);
                    oyeVar.a(null);
                    return;
                }
                String str6 = tL_error2.text;
                if (str6 == null) {
                    str6 = "NULL_ERROR";
                }
                c.o("failed to disable backup: ".concat(str6));
                String str7 = tL_error2.text;
                oyeVar.a(str7 != null ? str7 : "NULL_ERROR");
                return;
            case 4:
                c cVar3 = (c) this.b;
                jye jyeVar = (jye) this.c;
                TL_wallet.WalletState walletState2 = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    String str8 = tL_error3.text;
                    jyeVar.a(str8 != null ? str8 : "NULL_ERROR");
                    return;
                } else {
                    cVar3.G0(walletState2);
                    cVar3.f0();
                    jyeVar.a(null);
                    return;
                }
            case 5:
                tk8 tk8Var = (tk8) this.b;
                mm6 mm6Var = (mm6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = tk8Var.R;
                if (((Boolean) obj2).booleanValue()) {
                    ked kedVar = new ked();
                    kedVar.call = tk8Var.S;
                    kedVar.participant = wp7.w1(i2).n1(mm6Var.c);
                    kedVar.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(kedVar, null);
                    long j4 = mm6Var.c;
                    ArrayList arrayList2 = tk8Var.r;
                    ArrayList arrayList3 = tk8Var.s;
                    int i3 = 0;
                    boolean z2 = false;
                    while (i3 < arrayList2.size()) {
                        if (((mm6) arrayList2.get(i3)).c == j4) {
                            mm6 mm6Var2 = (mm6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((nm6) arrayList3.get(i4)).f.contains(mm6Var2)) {
                                        ((nm6) arrayList3.get(i4)).f.remove(mm6Var2);
                                        if (((nm6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z2 = true;
                                        } else {
                                            tk8Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            tk8Var.e.O(true);
                            i3--;
                        } else {
                            j2 = j3;
                        }
                        i3++;
                        j3 = j2;
                    }
                    j = j3;
                    if (z2) {
                        ConnectionsManager.getInstance(i2).getCurrentTime();
                        Collections.sort(arrayList3, new u43(tk8Var));
                        tk8Var.n.O(true);
                        tk8Var.s();
                    }
                } else {
                    j = 0;
                    jed jedVar = new jed();
                    jedVar.call = tk8Var.S;
                    jedVar.messages.add(Integer.valueOf(mm6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(jedVar, null);
                    tk8Var.b(mm6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (tk8Var.Q >= j) {
                        wp7.w1(i2).u(tk8Var.Q);
                        return;
                    } else {
                        wp7.w1(i2).d0(-tk8Var.Q, wp7.w1(i2).n1(mm6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                dub dubVar = (dub) this.b;
                ue1 ue1Var = (ue1) this.c;
                File file = (File) obj;
                String str9 = (String) obj2;
                Long l = (Long) obj3;
                nub nubVar = dubVar.V1;
                cub cubVar = nubVar.b1;
                if (cubVar != null) {
                    cubVar.S = false;
                    cubVar.b();
                    cub cubVar2 = nubVar.b1;
                    cubVar2.m(0L);
                    bvd bvdVar = cubVar2.J;
                    if (bvdVar != null) {
                        bvdVar.setProgress(0L);
                    }
                }
                vqb vqbVar = nubVar.O1;
                if (vqbVar != null) {
                    vqbVar.o0 = file;
                    vqbVar.p0 = str9;
                    vqbVar.q0 = l.longValue();
                    vqb vqbVar2 = nubVar.O1;
                    vqbVar2.s0 = 0.0f;
                    vqbVar2.t0 = 1.0f;
                    vqbVar2.r0 = 0L;
                    vqbVar2.u0 = 1.0f;
                    nubVar.t();
                    if (nubVar.b1 == null || (rtbVar = nubVar.z1) == null) {
                        ue1Var.a(false);
                        return;
                    }
                    l6a d0 = rtbVar.d0(nubVar.O1.p0, true);
                    dubVar.setHasRoundVideo(true);
                    nubVar.b1.s(nubVar.O1, d0, true);
                    an.r(ue1Var.h);
                    ue1Var.a.destroy(true, null);
                    d0.setDraw(false);
                    ue1Var.post(new wz9(ue1Var, d0, (byte) 10));
                    return;
                }
                return;
        }
    }
}
