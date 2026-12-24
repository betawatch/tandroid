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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pr0 implements fyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pr0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // fyc
    public final void a(Object obj, Object obj2, Object obj3) {
        String str;
        String str2;
        String str3;
        long j;
        long j2;
        xub xubVar;
        long j3 = 0;
        str = "NULL_ERROR";
        String str4 = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                tr0 tr0Var = (tr0) this.b;
                dyc dycVar = (dyc) this.c;
                Boolean bool = (Boolean) obj;
                bm0 bm0Var = (bm0) obj2;
                cm0 cm0Var = (cm0) obj3;
                tr0Var.getClass();
                if (bm0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            cm0Var = tr0Var.g(true);
                        }
                        String str5 = tr0Var.g;
                        if (cm0Var != null) {
                            str4 = !TextUtils.isEmpty(str5) ? new String(cm0Var.b.doFinal(Utilities.v(tr0Var.g)), StandardCharsets.UTF_8) : tr0Var.g;
                        } else if (!TextUtils.isEmpty(str5)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        tk4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                dycVar.a(bool, str4);
                return;
            case 1:
                jd2 jd2Var = (jd2) this.b;
                View view = (View) this.c;
                jd2Var.getClass();
                jd2Var.J0 = ((Boolean) obj).booleanValue();
                jd2Var.L0 = ((Boolean) obj2).booleanValue();
                jd2Var.M0 = ((Boolean) obj3).booleanValue();
                ge0 ge0Var = jd2Var.e;
                int M = cn.M(jd2Var.J0 ? 16.0f : 32.0f);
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
                ((c5c) view).setChecked(jd2Var.J0);
                jd2Var.C0(false, true);
                if (jd2Var.S0) {
                    return;
                }
                TLRPC.Chat chat = jd2Var.B0;
                if (chat.forum == jd2Var.J0 && chat.forum_tabs == jd2Var.L0 && chat.forum_sidebar == jd2Var.M0) {
                    return;
                }
                if (!hh2.T(chat) && jd2Var.J0) {
                    Context parentActivity = jd2Var.getParentActivity();
                    if (parentActivity == null) {
                        parentActivity = LaunchActivity.O1;
                    }
                    if (parentActivity == null) {
                        parentActivity = a.b;
                    }
                    if (parentActivity != null) {
                        ef efVar = new ef(3, null, parentActivity);
                        jd2Var.S0 = true;
                        efVar.r(250L);
                        jd2Var.getMessagesController().R(jd2Var.getParentActivity(), jd2Var.A0, jd2Var, new lb2(jd2Var, efVar, r6), null);
                        return;
                    }
                    return;
                }
                TLRPC.Chat chat2 = jd2Var.B0;
                boolean z = chat2.forum_tabs != jd2Var.L0;
                r6 = chat2.forum_sidebar == jd2Var.M0 ? (byte) 0 : (byte) 1;
                jd2Var.getMessagesController().t5(jd2Var.A0, jd2Var.J0, jd2Var.L0, jd2Var.M0);
                TLRPC.Chat chat3 = jd2Var.B0;
                chat3.forum = jd2Var.J0;
                chat3.forum_tabs = jd2Var.L0;
                chat3.forum_sidebar = jd2Var.M0;
                if (z || r6 != 0) {
                    jd2Var.D0(z);
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                dyc dycVar2 = (dyc) this.c;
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
                    dycVar2.a(null, str);
                    return;
                }
                final ee5 ee5Var = new ee5(dycVar2, (byte) 0);
                ArrayList<Integer> arrayList = secretphraseparts.dcs;
                if (arrayList.size() <= 0) {
                    c.o("getSecretPhrase: no secret parts, zero dcs");
                    ee5Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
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
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(tLMethod_wallet_fetchEncryptedSecretPhrasePart, new oc(b), new dyc() { // from class: le5
                        @Override // dyc
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr2 = encryptedsecretphrasepartArr;
                            TLRPC.TL_error[] tL_errorArr2 = tL_errorArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            ee5 ee5Var2 = ee5Var;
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
                                o oVar = new o(cVar2, efVar3, ee5Var2, (byte) 19);
                                for (int i5 = 0; i5 < encryptedsecretphrasepartArr2.length; i5++) {
                                    TL_wallet.encryptedSecretPhrasePart encryptedsecretphrasepart = encryptedsecretphrasepartArr2[i5];
                                    if (encryptedsecretphrasepart == null) {
                                        TLRPC.TL_error tL_error2 = tL_errorArr2[i5];
                                        StringBuilder k = xyb.k(i5, "getSecretPhrase: part ", ": ");
                                        String str6 = tL_error2.text;
                                        if (str6 == null) {
                                            str6 = "NULL_ERROR";
                                        }
                                        k.append(str6);
                                        c.o(k.toString());
                                        String str7 = tL_error2.text;
                                        oVar.a(null, str7 != null ? str7 : "NULL_ERROR");
                                        return;
                                    }
                                    if (encryptedsecretphrasepart.data.length < 33) {
                                        StringBuilder k2 = xyb.k(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                        k2.append(encryptedsecretphrasepartArr2[i5].data.length);
                                        k2.append(")");
                                        c.o(k2.toString());
                                        oVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                        return;
                                    }
                                }
                                Utilities.d.b(new qn7((Object) cVar2, (Object) encryptedsecretphrasepartArr2, j4, (Object) oVar, (byte) 8));
                            }
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                tgd tgdVar = (tgd) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null) {
                    cVar2.G0(walletState);
                    tgdVar.a(null);
                    return;
                }
                String str6 = tL_error2.text;
                if (str6 == null) {
                    str6 = "NULL_ERROR";
                }
                c.o("failed to disable backup: ".concat(str6));
                String str7 = tL_error2.text;
                tgdVar.a(str7 != null ? str7 : "NULL_ERROR");
                return;
            case 4:
                c cVar3 = (c) this.b;
                scd scdVar = (scd) this.c;
                TL_wallet.WalletState walletState2 = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    String str8 = tL_error3.text;
                    scdVar.a(str8 != null ? str8 : "NULL_ERROR");
                    return;
                } else {
                    cVar3.G0(walletState2);
                    cVar3.f0();
                    scdVar.a(null);
                    return;
                }
            case 5:
                yl8 yl8Var = (yl8) this.b;
                vm6 vm6Var = (vm6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = yl8Var.R;
                if (((Boolean) obj2).booleanValue()) {
                    TLMethod_phone_deleteGroupCallParticipantMessages tLMethod_phone_deleteGroupCallParticipantMessages = new TLMethod_phone_deleteGroupCallParticipantMessages();
                    tLMethod_phone_deleteGroupCallParticipantMessages.call = yl8Var.S;
                    tLMethod_phone_deleteGroupCallParticipantMessages.participant = pq7.v1(i2).m1(vm6Var.c);
                    tLMethod_phone_deleteGroupCallParticipantMessages.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_deleteGroupCallParticipantMessages, null);
                    long j4 = vm6Var.c;
                    ArrayList arrayList2 = yl8Var.r;
                    ArrayList arrayList3 = yl8Var.s;
                    int i3 = 0;
                    boolean z2 = false;
                    while (i3 < arrayList2.size()) {
                        if (((vm6) arrayList2.get(i3)).c == j4) {
                            vm6 vm6Var2 = (vm6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((wm6) arrayList3.get(i4)).f.contains(vm6Var2)) {
                                        ((wm6) arrayList3.get(i4)).f.remove(vm6Var2);
                                        if (((wm6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z2 = true;
                                        } else {
                                            yl8Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            yl8Var.e.O(true);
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
                        Collections.sort(arrayList3, new d53(yl8Var));
                        yl8Var.n.O(true);
                        yl8Var.s();
                    }
                } else {
                    j = 0;
                    TLMethod_phone_deleteGroupCallMessages tLMethod_phone_deleteGroupCallMessages = new TLMethod_phone_deleteGroupCallMessages();
                    tLMethod_phone_deleteGroupCallMessages.call = yl8Var.S;
                    tLMethod_phone_deleteGroupCallMessages.messages.add(Integer.valueOf(vm6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_deleteGroupCallMessages, null);
                    yl8Var.b(vm6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (yl8Var.Q >= j) {
                        pq7.v1(i2).u(yl8Var.Q);
                        return;
                    } else {
                        pq7.v1(i2).c0(-yl8Var.Q, pq7.v1(i2).m1(vm6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                jvb jvbVar = (jvb) this.b;
                bf1 bf1Var = (bf1) this.c;
                File file = (File) obj;
                String str9 = (String) obj2;
                Long l = (Long) obj3;
                svb svbVar = jvbVar.V1;
                ivb ivbVar = svbVar.b1;
                if (ivbVar != null) {
                    ivbVar.S = false;
                    ivbVar.b();
                    ivb ivbVar2 = svbVar.b1;
                    ivbVar2.m(0L);
                    kdc kdcVar = ivbVar2.J;
                    if (kdcVar != null) {
                        kdcVar.setProgress(0L);
                    }
                }
                bsb bsbVar = svbVar.O1;
                if (bsbVar != null) {
                    bsbVar.o0 = file;
                    bsbVar.p0 = str9;
                    bsbVar.q0 = l.longValue();
                    bsb bsbVar2 = svbVar.O1;
                    bsbVar2.s0 = 0.0f;
                    bsbVar2.t0 = 1.0f;
                    bsbVar2.r0 = 0L;
                    bsbVar2.u0 = 1.0f;
                    svbVar.t();
                    if (svbVar.b1 == null || (xubVar = svbVar.z1) == null) {
                        bf1Var.a(false);
                        return;
                    }
                    r7a d0 = xubVar.d0(svbVar.O1.p0, true);
                    jvbVar.setHasRoundVideo(true);
                    svbVar.b1.s(svbVar.O1, d0, true);
                    cn.r(bf1Var.h);
                    bf1Var.a.destroy(true, null);
                    d0.setDraw(false);
                    bf1Var.post(new hw9(bf1Var, d0, (byte) 15));
                    return;
                }
                return;
        }
    }
}
