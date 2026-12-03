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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np0 implements kic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ np0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // kic
    public final void a(Object obj, Object obj2, Object obj3) {
        String str;
        String str2;
        String str3;
        long j;
        long j2;
        rgb rgbVar;
        long j3 = 0;
        str = "NULL_ERROR";
        String str4 = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                rp0 rp0Var = (rp0) this.b;
                iic iicVar = (iic) this.c;
                Boolean bool = (Boolean) obj;
                ek0 ek0Var = (ek0) obj2;
                fk0 fk0Var = (fk0) obj3;
                rp0Var.getClass();
                if (ek0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            fk0Var = rp0Var.g(true);
                        }
                        String str5 = rp0Var.g;
                        if (fk0Var != null) {
                            str4 = !TextUtils.isEmpty(str5) ? new String(fk0Var.b.doFinal(Utilities.v(rp0Var.g)), StandardCharsets.UTF_8) : rp0Var.g;
                        } else if (!TextUtils.isEmpty(str5)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        ue4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                iicVar.a(bool, str4);
                return;
            case 1:
                ua2 ua2Var = (ua2) this.b;
                View view = (View) this.c;
                ua2Var.getClass();
                ua2Var.F0 = ((Boolean) obj).booleanValue();
                ua2Var.H0 = ((Boolean) obj2).booleanValue();
                ua2Var.I0 = ((Boolean) obj3).booleanValue();
                jc0 jc0Var = ua2Var.e;
                int M = ol.M(ua2Var.F0 ? 16.0f : 32.0f);
                if (jc0Var.getRoundRadius()[0] != M) {
                    ValueAnimator valueAnimator = jc0Var.y;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(jc0Var.getRoundRadius()[0], M);
                    jc0Var.y = ofInt;
                    ofInt.addUpdateListener(new ze0(jc0Var, (byte) 0));
                    jc0Var.y.setDuration(200L);
                    jc0Var.y.start();
                }
                ((pqb) view).setChecked(ua2Var.F0);
                ua2Var.u0(false, true);
                if (ua2Var.O0) {
                    return;
                }
                TLRPC.Chat chat = ua2Var.x0;
                if (chat.forum == ua2Var.F0 && chat.forum_tabs == ua2Var.H0 && chat.forum_sidebar == ua2Var.I0) {
                    return;
                }
                if (!ne2.T(chat) && ua2Var.F0) {
                    Context parentActivity = ua2Var.getParentActivity();
                    if (parentActivity == null) {
                        parentActivity = LaunchActivity.H1;
                    }
                    if (parentActivity == null) {
                        parentActivity = a.b;
                    }
                    if (parentActivity != null) {
                        pd pdVar = new pd(3, null, parentActivity);
                        ua2Var.O0 = true;
                        pdVar.q(250L);
                        ua2Var.getMessagesController().R(ua2Var.getParentActivity(), ua2Var.w0, ua2Var, new e92(ua2Var, pdVar, r6), null);
                        return;
                    }
                    return;
                }
                TLRPC.Chat chat2 = ua2Var.x0;
                boolean z = chat2.forum_tabs != ua2Var.H0;
                r6 = chat2.forum_sidebar == ua2Var.I0 ? (byte) 0 : (byte) 1;
                ua2Var.getMessagesController().n5(ua2Var.w0, ua2Var.F0, ua2Var.H0, ua2Var.I0);
                TLRPC.Chat chat3 = ua2Var.x0;
                chat3.forum = ua2Var.F0;
                chat3.forum_tabs = ua2Var.H0;
                chat3.forum_sidebar = ua2Var.I0;
                if (z || r6 != 0) {
                    ua2Var.v0(z);
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                iic iicVar2 = (iic) this.c;
                TL_wallet.secretPhraseParts secretphraseparts = (TL_wallet.secretPhraseParts) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (secretphraseparts == null) {
                    if (tL_error == null || (str2 = tL_error.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    c.m("getSecretPhrase: no secret parts: ".concat(str2));
                    if (tL_error != null && (str3 = tL_error.text) != null) {
                        str = str3;
                    }
                    iicVar2.a(null, str);
                    return;
                }
                final s55 s55Var = new s55(iicVar2, (byte) 0);
                ArrayList<Integer> arrayList = secretphraseparts.dcs;
                if (arrayList.size() <= 0) {
                    c.m("getSecretPhrase: no secret parts, zero dcs");
                    s55Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
                    return;
                }
                final pd pdVar2 = new pd(3, null, c.C());
                pdVar2.q(500L);
                final long key_generate_temporary_private_key = ConferenceCall.key_generate_temporary_private_key();
                byte[] key_to_public_key = ConferenceCall.key_to_public_key(key_generate_temporary_private_key);
                final boolean[] zArr = new boolean[arrayList.size()];
                final TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr = new TL_wallet.encryptedSecretPhrasePart[arrayList.size()];
                final TLRPC.TL_error[] tL_errorArr = new TLRPC.TL_error[arrayList.size()];
                for (final int i = 0; i < arrayList.size(); i++) {
                    final int intValue = arrayList.get(i).intValue();
                    c.S("getSecretPhrase: requesting " + i + " part from dc" + intValue);
                    TL_wallet.fetchEncryptedSecretPhrasePart fetchencryptedsecretphrasepart = new TL_wallet.fetchEncryptedSecretPhrasePart();
                    fetchencryptedsecretphrasepart.token = secretphraseparts.token;
                    fetchencryptedsecretphrasepart.public_key = key_to_public_key;
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(fetchencryptedsecretphrasepart, new pc(b), new iic() { // from class: y55
                        @Override // iic
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr2 = encryptedsecretphrasepartArr;
                            TLRPC.TL_error[] tL_errorArr2 = tL_errorArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            s55 s55Var2 = s55Var;
                            pd pdVar3 = pdVar2;
                            boolean z2 = true;
                            zArr2[i2] = true;
                            encryptedsecretphrasepartArr2[i2] = (TL_wallet.encryptedSecretPhrasePart) obj4;
                            tL_errorArr2[i2] = (TLRPC.TL_error) obj5;
                            c.S("getSecretPhrase: received " + i2 + " part from dc" + i3);
                            for (int i4 = 0; i4 < zArr2.length; i4++) {
                                if (!zArr2[i4]) {
                                    z2 = false;
                                }
                            }
                            if (z2) {
                                c.S("getSecretPhrase: received all parts");
                                p pVar = new p(cVar2, pdVar3, s55Var2, (byte) 19);
                                for (int i5 = 0; i5 < encryptedsecretphrasepartArr2.length; i5++) {
                                    TL_wallet.encryptedSecretPhrasePart encryptedsecretphrasepart = encryptedsecretphrasepartArr2[i5];
                                    if (encryptedsecretphrasepart == null) {
                                        TLRPC.TL_error tL_error2 = tL_errorArr2[i5];
                                        StringBuilder m = cn9.m(i5, "getSecretPhrase: part ", ": ");
                                        String str6 = tL_error2.text;
                                        if (str6 == null) {
                                            str6 = "NULL_ERROR";
                                        }
                                        m.append(str6);
                                        c.m(m.toString());
                                        String str7 = tL_error2.text;
                                        pVar.a(null, str7 != null ? str7 : "NULL_ERROR");
                                        return;
                                    }
                                    if (encryptedsecretphrasepart.data.length < 33) {
                                        StringBuilder m2 = cn9.m(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                        m2.append(encryptedsecretphrasepartArr2[i5].data.length);
                                        m2.append(")");
                                        c.m(m2.toString());
                                        pVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                        return;
                                    }
                                }
                                Utilities.d.c(new ee7((Object) cVar2, (Object) encryptedsecretphrasepartArr2, j4, (Object) pVar, (byte) 8));
                            }
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                jzc jzcVar = (jzc) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null) {
                    cVar2.C0(walletState);
                    jzcVar.a(null);
                    return;
                }
                String str6 = tL_error2.text;
                if (str6 == null) {
                    str6 = "NULL_ERROR";
                }
                c.m("failed to disable backup: ".concat(str6));
                String str7 = tL_error2.text;
                jzcVar.a(str7 != null ? str7 : "NULL_ERROR");
                return;
            case 4:
                c cVar3 = (c) this.b;
                ow9 ow9Var = (ow9) this.c;
                TL_wallet.WalletState walletState2 = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    String str8 = tL_error3.text;
                    ow9Var.a(str8 != null ? str8 : "NULL_ERROR");
                    return;
                } else {
                    cVar3.C0(walletState2);
                    cVar3.c0();
                    ow9Var.a(null);
                    return;
                }
            case 5:
                aa8 aa8Var = (aa8) this.b;
                md6 md6Var = (md6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = aa8Var.O;
                if (((Boolean) obj2).booleanValue()) {
                    TL_phone.deleteGroupCallParticipantMessages deletegroupcallparticipantmessages = new TL_phone.deleteGroupCallParticipantMessages();
                    deletegroupcallparticipantmessages.call = aa8Var.P;
                    deletegroupcallparticipantmessages.participant = yg7.s1(i2).j1(md6Var.c);
                    deletegroupcallparticipantmessages.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallparticipantmessages, null);
                    long j4 = md6Var.c;
                    ArrayList arrayList2 = aa8Var.r;
                    ArrayList arrayList3 = aa8Var.s;
                    int i3 = 0;
                    boolean z2 = false;
                    while (i3 < arrayList2.size()) {
                        if (((md6) arrayList2.get(i3)).c == j4) {
                            md6 md6Var2 = (md6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((nd6) arrayList3.get(i4)).f.contains(md6Var2)) {
                                        ((nd6) arrayList3.get(i4)).f.remove(md6Var2);
                                        if (((nd6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z2 = true;
                                        } else {
                                            aa8Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            aa8Var.e.O(true);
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
                        Collections.sort(arrayList3, new b23(aa8Var, (byte) 27));
                        aa8Var.n.O(true);
                        aa8Var.s();
                    }
                } else {
                    j = 0;
                    TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                    deletegroupcallmessages.call = aa8Var.P;
                    deletegroupcallmessages.messages.add(Integer.valueOf(md6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallmessages, null);
                    aa8Var.b(md6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (aa8Var.N >= j) {
                        yg7.s1(i2).u(aa8Var.N);
                        return;
                    } else {
                        yg7.s1(i2).c0(-aa8Var.N, yg7.s1(i2).j1(md6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                dhb dhbVar = (dhb) this.b;
                wc1 wc1Var = (wc1) this.c;
                File file = (File) obj;
                String str9 = (String) obj2;
                Long l = (Long) obj3;
                nhb nhbVar = dhbVar.S1;
                chb chbVar = nhbVar.Y0;
                if (chbVar != null) {
                    chbVar.P = false;
                    chbVar.b();
                    chb chbVar2 = nhbVar.Y0;
                    chbVar2.m(0L);
                    hyb hybVar = chbVar2.G;
                    if (hybVar != null) {
                        hybVar.setProgress(0L);
                    }
                }
                vdb vdbVar = nhbVar.L1;
                if (vdbVar != null) {
                    vdbVar.o0 = file;
                    vdbVar.p0 = str9;
                    vdbVar.q0 = l.longValue();
                    vdb vdbVar2 = nhbVar.L1;
                    vdbVar2.s0 = 0.0f;
                    vdbVar2.t0 = 1.0f;
                    vdbVar2.r0 = 0L;
                    vdbVar2.u0 = 1.0f;
                    nhbVar.t();
                    if (nhbVar.Y0 == null || (rgbVar = nhbVar.w1) == null) {
                        wc1Var.a(false);
                        return;
                    }
                    yu9 l0 = rgbVar.l0(nhbVar.L1.p0, true);
                    dhbVar.setHasRoundVideo(true);
                    nhbVar.Y0.s(nhbVar.L1, l0, true);
                    ol.r(wc1Var.h);
                    wc1Var.a.destroy(true, null);
                    l0.setDraw(false);
                    wc1Var.post(new zo9(wc1Var, l0, (byte) 9));
                    return;
                }
                return;
        }
    }
}
