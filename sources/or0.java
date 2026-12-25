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
import org.telegram.tlgen.TLMethod_phone_deleteGroupCallMessages;
import org.telegram.tlgen.TLMethod_phone_deleteGroupCallParticipantMessages;
import org.telegram.tlgen.TLMethod_wallet_fetchEncryptedSecretPhrasePart;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class or0 implements xwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ or0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // xwc
    public final void a(Object obj, Object obj2, Object obj3) {
        String str;
        String str2;
        String str3;
        long j;
        long j2;
        ytb ytbVar;
        long j3 = 0;
        str = "NULL_ERROR";
        String str4 = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                sr0 sr0Var = (sr0) this.b;
                vwc vwcVar = (vwc) this.c;
                Boolean bool = (Boolean) obj;
                bm0 bm0Var = (bm0) obj2;
                cm0 cm0Var = (cm0) obj3;
                sr0Var.getClass();
                if (bm0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            cm0Var = sr0Var.g(true);
                        }
                        String str5 = sr0Var.g;
                        if (cm0Var != null) {
                            str4 = !TextUtils.isEmpty(str5) ? new String(cm0Var.b.doFinal(Utilities.v(sr0Var.g)), StandardCharsets.UTF_8) : sr0Var.g;
                        } else if (!TextUtils.isEmpty(str5)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        rk4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                vwcVar.a(bool, str4);
                return;
            case 1:
                id2 id2Var = (id2) this.b;
                View view = (View) this.c;
                id2Var.getClass();
                id2Var.J0 = ((Boolean) obj).booleanValue();
                id2Var.L0 = ((Boolean) obj2).booleanValue();
                id2Var.M0 = ((Boolean) obj3).booleanValue();
                ge0 ge0Var = id2Var.e;
                int M = cn.M(id2Var.J0 ? 16.0f : 32.0f);
                if (ge0Var.getRoundRadius()[0] != M) {
                    ValueAnimator valueAnimator = ge0Var.y;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(ge0Var.getRoundRadius()[0], M);
                    ge0Var.y = ofInt;
                    ofInt.addUpdateListener(new xg0(ge0Var, (byte) 0));
                    ge0Var.y.setDuration(200L);
                    ge0Var.y.start();
                }
                ((w3c) view).setChecked(id2Var.J0);
                id2Var.C0(false, true);
                if (id2Var.S0) {
                    return;
                }
                TLRPC.Chat chat = id2Var.B0;
                if (chat.forum == id2Var.J0 && chat.forum_tabs == id2Var.L0 && chat.forum_sidebar == id2Var.M0) {
                    return;
                }
                if (!fh2.T(chat) && id2Var.J0) {
                    Context parentActivity = id2Var.getParentActivity();
                    if (parentActivity == null) {
                        parentActivity = LaunchActivity.N1;
                    }
                    if (parentActivity == null) {
                        parentActivity = a.b;
                    }
                    if (parentActivity != null) {
                        ef efVar = new ef(3, null, parentActivity);
                        id2Var.S0 = true;
                        efVar.r(250L);
                        id2Var.getMessagesController().R(id2Var.getParentActivity(), id2Var.A0, id2Var, new jb2(id2Var, efVar, r6), null);
                        return;
                    }
                    return;
                }
                TLRPC.Chat chat2 = id2Var.B0;
                boolean z = chat2.forum_tabs != id2Var.L0;
                r6 = chat2.forum_sidebar == id2Var.M0 ? (byte) 0 : (byte) 1;
                id2Var.getMessagesController().u5(id2Var.A0, id2Var.J0, id2Var.L0, id2Var.M0);
                TLRPC.Chat chat3 = id2Var.B0;
                chat3.forum = id2Var.J0;
                chat3.forum_tabs = id2Var.L0;
                chat3.forum_sidebar = id2Var.M0;
                if (z || r6 != 0) {
                    id2Var.D0(z);
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                vwc vwcVar2 = (vwc) this.c;
                TL_wallet.secretPhraseParts secretphraseparts = (TL_wallet.secretPhraseParts) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (secretphraseparts == null) {
                    if (tL_error == null || (str2 = tL_error.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    c.o("getSecretPhrase: no secret parts: ".concat(str2));
                    if (tL_error != null && (str3 = tL_error.text) != null) {
                        str = str3;
                    }
                    vwcVar2.a(null, str);
                    return;
                }
                final ae5 ae5Var = new ae5(vwcVar2, (byte) 0);
                ArrayList<Integer> arrayList = secretphraseparts.dcs;
                if (arrayList.size() <= 0) {
                    c.o("getSecretPhrase: no secret parts, zero dcs");
                    ae5Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
                    return;
                }
                final ef efVar2 = new ef(3, null, c.E());
                efVar2.r(500L);
                final long key_generate_temporary_private_key = ConferenceCall.key_generate_temporary_private_key();
                byte[] key_to_public_key = ConferenceCall.key_to_public_key(key_generate_temporary_private_key);
                final boolean[] zArr = new boolean[arrayList.size()];
                final TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr = new TL_wallet.encryptedSecretPhrasePart[arrayList.size()];
                final TLRPC.TL_error[] tL_errorArr = new TLRPC.TL_error[arrayList.size()];
                for (final int i = 0; i < arrayList.size(); i++) {
                    final int intValue = arrayList.get(i).intValue();
                    c.V("getSecretPhrase: requesting " + i + " part from dc" + intValue);
                    TLMethod_wallet_fetchEncryptedSecretPhrasePart tLMethod_wallet_fetchEncryptedSecretPhrasePart = new TLMethod_wallet_fetchEncryptedSecretPhrasePart();
                    tLMethod_wallet_fetchEncryptedSecretPhrasePart.token = secretphraseparts.token;
                    tLMethod_wallet_fetchEncryptedSecretPhrasePart.public_key = key_to_public_key;
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(tLMethod_wallet_fetchEncryptedSecretPhrasePart, new oc(b), new vwc() { // from class: he5
                        @Override // vwc
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr2 = encryptedsecretphrasepartArr;
                            TLRPC.TL_error[] tL_errorArr2 = tL_errorArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            ae5 ae5Var2 = ae5Var;
                            ef efVar3 = efVar2;
                            boolean z2 = true;
                            zArr2[i2] = true;
                            encryptedsecretphrasepartArr2[i2] = (TL_wallet.encryptedSecretPhrasePart) obj4;
                            tL_errorArr2[i2] = (TLRPC.TL_error) obj5;
                            c.V("getSecretPhrase: received " + i2 + " part from dc" + i3);
                            for (int i4 = 0; i4 < zArr2.length; i4++) {
                                if (!zArr2[i4]) {
                                    z2 = false;
                                }
                            }
                            if (z2) {
                                c.V("getSecretPhrase: received all parts");
                                o oVar = new o(cVar2, efVar3, ae5Var2, (byte) 19);
                                for (int i5 = 0; i5 < encryptedsecretphrasepartArr2.length; i5++) {
                                    TL_wallet.encryptedSecretPhrasePart encryptedsecretphrasepart = encryptedsecretphrasepartArr2[i5];
                                    if (encryptedsecretphrasepart == null) {
                                        TLRPC.TL_error tL_error2 = tL_errorArr2[i5];
                                        StringBuilder l = bxb.l(i5, "getSecretPhrase: part ", ": ");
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
                                    if (encryptedsecretphrasepart.data.length < 33) {
                                        StringBuilder l2 = bxb.l(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                        l2.append(encryptedsecretphrasepartArr2[i5].data.length);
                                        l2.append(")");
                                        c.o(l2.toString());
                                        oVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                        return;
                                    }
                                }
                                Utilities.d.b(new bn7((Object) cVar2, (Object) encryptedsecretphrasepartArr2, j4, (Object) oVar, (byte) 8));
                            }
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                mfd mfdVar = (mfd) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null) {
                    cVar2.G0(walletState);
                    mfdVar.a(null);
                    return;
                }
                String str6 = tL_error2.text;
                if (str6 == null) {
                    str6 = "NULL_ERROR";
                }
                c.o("failed to disable backup: ".concat(str6));
                String str7 = tL_error2.text;
                mfdVar.a(str7 != null ? str7 : "NULL_ERROR");
                return;
            case 4:
                c cVar3 = (c) this.b;
                gfd gfdVar = (gfd) this.c;
                TL_wallet.WalletState walletState2 = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    String str8 = tL_error3.text;
                    gfdVar.a(str8 != null ? str8 : "NULL_ERROR");
                    return;
                } else {
                    cVar3.G0(walletState2);
                    cVar3.f0();
                    gfdVar.a(null);
                    return;
                }
            case 5:
                yk8 yk8Var = (yk8) this.b;
                sm6 sm6Var = (sm6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = yk8Var.R;
                if (((Boolean) obj2).booleanValue()) {
                    TLMethod_phone_deleteGroupCallParticipantMessages tLMethod_phone_deleteGroupCallParticipantMessages = new TLMethod_phone_deleteGroupCallParticipantMessages();
                    tLMethod_phone_deleteGroupCallParticipantMessages.call = yk8Var.S;
                    tLMethod_phone_deleteGroupCallParticipantMessages.participant = cq7.w1(i2).n1(sm6Var.c);
                    tLMethod_phone_deleteGroupCallParticipantMessages.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_deleteGroupCallParticipantMessages, null);
                    long j4 = sm6Var.c;
                    ArrayList arrayList2 = yk8Var.r;
                    ArrayList arrayList3 = yk8Var.s;
                    int i3 = 0;
                    boolean z2 = false;
                    while (i3 < arrayList2.size()) {
                        if (((sm6) arrayList2.get(i3)).c == j4) {
                            sm6 sm6Var2 = (sm6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((tm6) arrayList3.get(i4)).f.contains(sm6Var2)) {
                                        ((tm6) arrayList3.get(i4)).f.remove(sm6Var2);
                                        if (((tm6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z2 = true;
                                        } else {
                                            yk8Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            yk8Var.e.O(true);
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
                        Collections.sort(arrayList3, new b53(yk8Var));
                        yk8Var.n.O(true);
                        yk8Var.s();
                    }
                } else {
                    j = 0;
                    TLMethod_phone_deleteGroupCallMessages tLMethod_phone_deleteGroupCallMessages = new TLMethod_phone_deleteGroupCallMessages();
                    tLMethod_phone_deleteGroupCallMessages.call = yk8Var.S;
                    tLMethod_phone_deleteGroupCallMessages.messages.add(Integer.valueOf(sm6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_deleteGroupCallMessages, null);
                    yk8Var.b(sm6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (yk8Var.Q >= j) {
                        cq7.w1(i2).u(yk8Var.Q);
                        return;
                    } else {
                        cq7.w1(i2).d0(-yk8Var.Q, cq7.w1(i2).n1(sm6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                kub kubVar = (kub) this.b;
                ze1 ze1Var = (ze1) this.c;
                File file = (File) obj;
                String str9 = (String) obj2;
                Long l = (Long) obj3;
                uub uubVar = kubVar.V1;
                jub jubVar = uubVar.b1;
                if (jubVar != null) {
                    jubVar.S = false;
                    jubVar.b();
                    jub jubVar2 = uubVar.b1;
                    jubVar2.m(0L);
                    acc accVar = jubVar2.J;
                    if (accVar != null) {
                        accVar.setProgress(0L);
                    }
                }
                crb crbVar = uubVar.O1;
                if (crbVar != null) {
                    crbVar.o0 = file;
                    crbVar.p0 = str9;
                    crbVar.q0 = l.longValue();
                    crb crbVar2 = uubVar.O1;
                    crbVar2.s0 = 0.0f;
                    crbVar2.t0 = 1.0f;
                    crbVar2.r0 = 0L;
                    crbVar2.u0 = 1.0f;
                    uubVar.t();
                    if (uubVar.b1 == null || (ytbVar = uubVar.z1) == null) {
                        ze1Var.a(false);
                        return;
                    }
                    r6a d0 = ytbVar.d0(uubVar.O1.p0, true);
                    kubVar.setHasRoundVideo(true);
                    uubVar.b1.s(uubVar.O1, d0, true);
                    cn.r(ze1Var.h);
                    ze1Var.a.destroy(true, null);
                    d0.setDraw(false);
                    ze1Var.post(new qy9(ze1Var, d0, (byte) 11));
                    return;
                }
                return;
        }
    }
}
