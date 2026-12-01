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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp0 implements qhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bp0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // qhc
    public final void a(Object obj, Object obj2, Object obj3) {
        String str;
        String str2;
        String str3;
        long j;
        long j2;
        zfb zfbVar;
        long j3 = 0;
        str = "NULL_ERROR";
        String str4 = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                fp0 fp0Var = (fp0) this.b;
                ohc ohcVar = (ohc) this.c;
                Boolean bool = (Boolean) obj;
                rj0 rj0Var = (rj0) obj2;
                sj0 sj0Var = (sj0) obj3;
                fp0Var.getClass();
                if (rj0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            sj0Var = fp0Var.g(true);
                        }
                        String str5 = fp0Var.g;
                        if (sj0Var != null) {
                            str4 = !TextUtils.isEmpty(str5) ? new String(sj0Var.b.doFinal(Utilities.v(fp0Var.g)), StandardCharsets.UTF_8) : fp0Var.g;
                        } else if (!TextUtils.isEmpty(str5)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        zd4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                ohcVar.a(bool, str4);
                return;
            case 1:
                ha2 ha2Var = (ha2) this.b;
                View view = (View) this.c;
                ha2Var.getClass();
                ha2Var.F0 = ((Boolean) obj).booleanValue();
                ha2Var.H0 = ((Boolean) obj2).booleanValue();
                ha2Var.I0 = ((Boolean) obj3).booleanValue();
                wb0 wb0Var = ha2Var.e;
                int M = gl.M(ha2Var.F0 ? 16.0f : 32.0f);
                if (wb0Var.getRoundRadius()[0] != M) {
                    ValueAnimator valueAnimator = wb0Var.y;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(wb0Var.getRoundRadius()[0], M);
                    wb0Var.y = ofInt;
                    ofInt.addUpdateListener(new me0(wb0Var, (byte) 0));
                    wb0Var.y.setDuration(200L);
                    wb0Var.y.start();
                }
                ((xpb) view).setChecked(ha2Var.F0);
                ha2Var.u0(false, true);
                if (ha2Var.O0) {
                    return;
                }
                TLRPC.Chat chat = ha2Var.x0;
                if (chat.forum == ha2Var.F0 && chat.forum_tabs == ha2Var.H0 && chat.forum_sidebar == ha2Var.I0) {
                    return;
                }
                if (!ae2.T(chat) && ha2Var.F0) {
                    Context parentActivity = ha2Var.getParentActivity();
                    if (parentActivity == null) {
                        parentActivity = LaunchActivity.H1;
                    }
                    if (parentActivity == null) {
                        parentActivity = a.b;
                    }
                    if (parentActivity != null) {
                        hd hdVar = new hd(3, null, parentActivity);
                        ha2Var.O0 = true;
                        hdVar.q(250L);
                        ha2Var.getMessagesController().R(ha2Var.getParentActivity(), ha2Var.w0, ha2Var, new r82(ha2Var, hdVar, r6), null);
                        return;
                    }
                    return;
                }
                TLRPC.Chat chat2 = ha2Var.x0;
                boolean z = chat2.forum_tabs != ha2Var.H0;
                r6 = chat2.forum_sidebar == ha2Var.I0 ? (byte) 0 : (byte) 1;
                ha2Var.getMessagesController().o5(ha2Var.w0, ha2Var.F0, ha2Var.H0, ha2Var.I0);
                TLRPC.Chat chat3 = ha2Var.x0;
                chat3.forum = ha2Var.F0;
                chat3.forum_tabs = ha2Var.H0;
                chat3.forum_sidebar = ha2Var.I0;
                if (z || r6 != 0) {
                    ha2Var.v0(z);
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                ohc ohcVar2 = (ohc) this.c;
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
                    ohcVar2.a(null, str);
                    return;
                }
                final y45 y45Var = new y45(ohcVar2, (byte) 0);
                ArrayList<Integer> arrayList = secretphraseparts.dcs;
                if (arrayList.size() <= 0) {
                    c.m("getSecretPhrase: no secret parts, zero dcs");
                    y45Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
                    return;
                }
                final hd hdVar2 = new hd(3, null, c.C());
                hdVar2.q(500L);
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
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(fetchencryptedsecretphrasepart, new hc(b), new ohc() { // from class: e55
                        @Override // ohc
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr2 = encryptedsecretphrasepartArr;
                            TLRPC.TL_error[] tL_errorArr2 = tL_errorArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            y45 y45Var2 = y45Var;
                            hd hdVar3 = hdVar2;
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
                                p pVar = new p(cVar2, hdVar3, y45Var2, (byte) 19);
                                for (int i5 = 0; i5 < encryptedsecretphrasepartArr2.length; i5++) {
                                    TL_wallet.encryptedSecretPhrasePart encryptedsecretphrasepart = encryptedsecretphrasepartArr2[i5];
                                    if (encryptedsecretphrasepart == null) {
                                        TLRPC.TL_error tL_error2 = tL_errorArr2[i5];
                                        StringBuilder l = nm9.l(i5, "getSecretPhrase: part ", ": ");
                                        String str6 = tL_error2.text;
                                        if (str6 == null) {
                                            str6 = "NULL_ERROR";
                                        }
                                        l.append(str6);
                                        c.m(l.toString());
                                        String str7 = tL_error2.text;
                                        pVar.a(null, str7 != null ? str7 : "NULL_ERROR");
                                        return;
                                    }
                                    if (encryptedsecretphrasepart.data.length < 33) {
                                        StringBuilder l2 = nm9.l(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                        l2.append(encryptedsecretphrasepartArr2[i5].data.length);
                                        l2.append(")");
                                        c.m(l2.toString());
                                        pVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                        return;
                                    }
                                }
                                Utilities.d.c(new md7((Object) cVar2, (Object) encryptedsecretphrasepartArr2, j4, (Object) pVar, (byte) 8));
                            }
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                pyc pycVar = (pyc) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null) {
                    cVar2.C0(walletState);
                    pycVar.a(null);
                    return;
                }
                String str6 = tL_error2.text;
                if (str6 == null) {
                    str6 = "NULL_ERROR";
                }
                c.m("failed to disable backup: ".concat(str6));
                String str7 = tL_error2.text;
                pycVar.a(str7 != null ? str7 : "NULL_ERROR");
                return;
            case 4:
                c cVar3 = (c) this.b;
                zv9 zv9Var = (zv9) this.c;
                TL_wallet.WalletState walletState2 = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    String str8 = tL_error3.text;
                    zv9Var.a(str8 != null ? str8 : "NULL_ERROR");
                    return;
                } else {
                    cVar3.C0(walletState2);
                    cVar3.c0();
                    zv9Var.a(null);
                    return;
                }
            case 5:
                l98 l98Var = (l98) this.b;
                sc6 sc6Var = (sc6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = l98Var.O;
                if (((Boolean) obj2).booleanValue()) {
                    TL_phone.deleteGroupCallParticipantMessages deletegroupcallparticipantmessages = new TL_phone.deleteGroupCallParticipantMessages();
                    deletegroupcallparticipantmessages.call = l98Var.P;
                    deletegroupcallparticipantmessages.participant = fg7.s1(i2).j1(sc6Var.c);
                    deletegroupcallparticipantmessages.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallparticipantmessages, null);
                    long j4 = sc6Var.c;
                    ArrayList arrayList2 = l98Var.r;
                    ArrayList arrayList3 = l98Var.s;
                    int i3 = 0;
                    boolean z2 = false;
                    while (i3 < arrayList2.size()) {
                        if (((sc6) arrayList2.get(i3)).c == j4) {
                            sc6 sc6Var2 = (sc6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((tc6) arrayList3.get(i4)).f.contains(sc6Var2)) {
                                        ((tc6) arrayList3.get(i4)).f.remove(sc6Var2);
                                        if (((tc6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z2 = true;
                                        } else {
                                            l98Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            l98Var.e.O(true);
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
                        Collections.sort(arrayList3, new i13(l98Var, (byte) 27));
                        l98Var.n.O(true);
                        l98Var.s();
                    }
                } else {
                    j = 0;
                    TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                    deletegroupcallmessages.call = l98Var.P;
                    deletegroupcallmessages.messages.add(Integer.valueOf(sc6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallmessages, null);
                    l98Var.b(sc6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (l98Var.N >= j) {
                        fg7.s1(i2).u(l98Var.N);
                        return;
                    } else {
                        fg7.s1(i2).c0(-l98Var.N, fg7.s1(i2).j1(sc6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                lgb lgbVar = (lgb) this.b;
                kc1 kc1Var = (kc1) this.c;
                File file = (File) obj;
                String str9 = (String) obj2;
                Long l = (Long) obj3;
                vgb vgbVar = lgbVar.S1;
                kgb kgbVar = vgbVar.Y0;
                if (kgbVar != null) {
                    kgbVar.P = false;
                    kgbVar.b();
                    kgb kgbVar2 = vgbVar.Y0;
                    kgbVar2.m(0L);
                    pxb pxbVar = kgbVar2.G;
                    if (pxbVar != null) {
                        pxbVar.setProgress(0L);
                    }
                }
                ddb ddbVar = vgbVar.L1;
                if (ddbVar != null) {
                    ddbVar.o0 = file;
                    ddbVar.p0 = str9;
                    ddbVar.q0 = l.longValue();
                    ddb ddbVar2 = vgbVar.L1;
                    ddbVar2.s0 = 0.0f;
                    ddbVar2.t0 = 1.0f;
                    ddbVar2.r0 = 0L;
                    ddbVar2.u0 = 1.0f;
                    vgbVar.t();
                    if (vgbVar.Y0 == null || (zfbVar = vgbVar.w1) == null) {
                        kc1Var.a(false);
                        return;
                    }
                    ju9 j0 = zfbVar.j0(vgbVar.L1.p0, true);
                    lgbVar.setHasRoundVideo(true);
                    vgbVar.Y0.s(vgbVar.L1, j0, true);
                    gl.r(kc1Var.h);
                    kc1Var.a.destroy(true, null);
                    j0.setDraw(false);
                    kc1Var.post(new ko9(kc1Var, j0, (byte) 9));
                    return;
                }
                return;
        }
    }
}
