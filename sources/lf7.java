// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.android.billingclient.api.Purchase;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.p;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ lf7(y68 y68Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, z68 z68Var, TLRPC.TL_error tL_error, et4 et4Var) {
        this.a = (byte) 16;
        this.b = y68Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = z68Var;
        this.d = tL_error;
        this.n = et4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a() {
        boolean z;
        TLRPC.TL_messages_sendEncryptedFile tL_messages_sendEncryptedFile;
        z4a z4aVar = (z4a) this.b;
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.f;
        TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) this.h;
        TLRPC.Message message = (TLRPC.Message) this.c;
        TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.d;
        k97 k97Var = (k97) this.e;
        String str = (String) this.n;
        try {
            TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
            int i = encryptedChat.layer;
            Typeface typeface = ul.a;
            tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i & 65535), Math.max(46, ul.X0(encryptedChat.layer)));
            tL_decryptedMessageLayer.message = decryptedMessage;
            byte[] bArr = new byte[15];
            tL_decryptedMessageLayer.random_bytes = bArr;
            SecureRandom secureRandom = Utilities.b;
            secureRandom.nextBytes(bArr);
            int i2 = encryptedChat.seq_in;
            if (i2 == 0) {
                try {
                    if (encryptedChat.seq_out == 0) {
                        if (encryptedChat.admin_id == z4aVar.getUserConfig().e()) {
                            encryptedChat.seq_out = 1;
                            i2 = -2;
                            encryptedChat.seq_in = -2;
                        } else {
                            i2 = -1;
                            encryptedChat.seq_in = -1;
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    z = true;
                    if4.g(e, z);
                    return;
                }
            }
            int i3 = message.seq_in;
            boolean z2 = false;
            if (i3 == 0 && message.seq_out == 0) {
                if (i2 <= 0) {
                    i2 += 2;
                }
                tL_decryptedMessageLayer.in_seq_no = i2;
                int i4 = encryptedChat.seq_out;
                tL_decryptedMessageLayer.out_seq_no = i4;
                encryptedChat.seq_out = i4 + 2;
                int i5 = encryptedChat.key_create_date;
                if (i5 == 0) {
                    i5 = z4aVar.getConnectionsManager().getCurrentTime();
                    encryptedChat.key_create_date = i5;
                }
                short s = (short) (encryptedChat.key_use_count_out + 1);
                encryptedChat.key_use_count_out = s;
                if ((s >= 100 || i5 < z4aVar.getConnectionsManager().getCurrentTime() - 604800) && encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                    z4aVar.o(encryptedChat);
                }
                gk7 messagesStorage = z4aVar.getMessagesStorage();
                messagesStorage.a.b(new jw6((Object) messagesStorage, (Object) encryptedChat, z2, (byte) 5));
                message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                gk7 messagesStorage2 = z4aVar.getMessagesStorage();
                messagesStorage2.a.b(new cn2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
            } else {
                tL_decryptedMessageLayer.in_seq_no = i3;
                tL_decryptedMessageLayer.out_seq_no = message.seq_out;
            }
            if (j21.a) {
                if4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
            }
            int objectSize = tL_decryptedMessageLayer.getObjectSize();
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(objectSize + 4);
            nativeByteBuffer.writeInt32(objectSize);
            tL_decryptedMessageLayer.serializeToStream(nativeByteBuffer);
            int length = nativeByteBuffer.length();
            int nextInt = (length % 16 != 0 ? 16 - (length % 16) : 0) + ((secureRandom.nextInt(3) + 2) << 4);
            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(length + nextInt);
            nativeByteBuffer.position(0);
            nativeByteBuffer2.writeBytes(nativeByteBuffer);
            if (nextInt != 0) {
                byte[] bArr2 = new byte[nextInt];
                secureRandom.nextBytes(bArr2);
                nativeByteBuffer2.writeBytes(bArr2);
            }
            byte[] bArr3 = new byte[16];
            boolean z3 = encryptedChat.admin_id != z4aVar.getUserConfig().e();
            byte[] bArr4 = encryptedChat.auth_key;
            int i6 = z3 ? 8 : 0;
            ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
            System.arraycopy(Utilities.p(bArr4, 88 + i6, byteBuffer, 0, byteBuffer.limit()), 8, bArr3, 0, 16);
            nativeByteBuffer.reuse();
            et4 A = et4.A(2, z3, encryptedChat.auth_key, bArr3);
            Utilities.c(nativeByteBuffer2.buffer, (byte[]) A.b, (byte[]) A.c, true, false, 0, nativeByteBuffer2.limit());
            NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(24 + nativeByteBuffer2.length());
            nativeByteBuffer2.position(0);
            nativeByteBuffer3.writeInt64(encryptedChat.key_fingerprint);
            nativeByteBuffer3.writeBytes(bArr3);
            nativeByteBuffer3.writeBytes(nativeByteBuffer2);
            nativeByteBuffer2.reuse();
            nativeByteBuffer3.position(0);
            if (inputEncryptedFile != null) {
                TLRPC.TL_messages_sendEncryptedFile tL_messages_sendEncryptedFile2 = new TLRPC.TL_messages_sendEncryptedFile();
                tL_messages_sendEncryptedFile2.silent = message.silent;
                tL_messages_sendEncryptedFile2.data = nativeByteBuffer3;
                tL_messages_sendEncryptedFile2.random_id = decryptedMessage.random_id;
                TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat = new TLRPC.TL_inputEncryptedChat();
                tL_messages_sendEncryptedFile2.peer = tL_inputEncryptedChat;
                tL_inputEncryptedChat.chat_id = encryptedChat.id;
                tL_inputEncryptedChat.access_hash = encryptedChat.access_hash;
                tL_messages_sendEncryptedFile2.file = inputEncryptedFile;
                tL_messages_sendEncryptedFile = tL_messages_sendEncryptedFile2;
            } else if (decryptedMessage instanceof TLRPC.TL_decryptedMessageService) {
                TLRPC.TL_messages_sendEncryptedService tL_messages_sendEncryptedService = new TLRPC.TL_messages_sendEncryptedService();
                tL_messages_sendEncryptedService.data = nativeByteBuffer3;
                tL_messages_sendEncryptedService.random_id = decryptedMessage.random_id;
                TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat2 = new TLRPC.TL_inputEncryptedChat();
                tL_messages_sendEncryptedService.peer = tL_inputEncryptedChat2;
                tL_inputEncryptedChat2.chat_id = encryptedChat.id;
                tL_inputEncryptedChat2.access_hash = encryptedChat.access_hash;
                tL_messages_sendEncryptedFile = tL_messages_sendEncryptedService;
            } else {
                TLRPC.TL_messages_sendEncrypted tL_messages_sendEncrypted = new TLRPC.TL_messages_sendEncrypted();
                tL_messages_sendEncrypted.silent = message.silent;
                tL_messages_sendEncrypted.data = nativeByteBuffer3;
                tL_messages_sendEncrypted.random_id = decryptedMessage.random_id;
                TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat3 = new TLRPC.TL_inputEncryptedChat();
                tL_messages_sendEncrypted.peer = tL_inputEncryptedChat3;
                tL_inputEncryptedChat3.chat_id = encryptedChat.id;
                tL_inputEncryptedChat3.access_hash = encryptedChat.access_hash;
                tL_messages_sendEncryptedFile = tL_messages_sendEncrypted;
            }
            z4aVar.getConnectionsManager().sendRequest(tL_messages_sendEncryptedFile, new lo0(z4aVar, decryptedMessage, encryptedChat, message, k97Var, str), 64);
        } catch (Exception e2) {
            e = e2;
            z = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:239:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x07c6  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0799  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        p pVar;
        p pVar2;
        ufb m;
        char c;
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        byte b2 = 21;
        byte b3 = 1;
        byte b4 = 0;
        Object obj = this.n;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.h;
        Object obj6 = this.f;
        Object obj7 = this.b;
        switch (b) {
            case 0:
                qh7 qh7Var = (qh7) obj7;
                Context context = (Context) obj5;
                wd wdVar = (wd) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                ((ak7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        wdVar.dismiss();
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                    xj.c0(qh7Var.currentAccount, tL_error, eVar, tL_messages_migrateChat, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                qh7 qh7Var2 = (qh7) obj7;
                Activity activity = (Activity) obj5;
                wd wdVar2 = (wd) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                qh7Var2.getClass();
                ((xj7) obj6).i(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        wdVar2.dismiss();
                    } catch (Exception e2) {
                        if4.g(e2, true);
                    }
                    xj.c0(qh7Var2.currentAccount, tL_error2, eVar2, tL_channels_convertToGigagroup, Boolean.FALSE);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                wo0 wo0Var = (wo0) obj6;
                TLObject tLObject = (TLObject) obj5;
                qh7 qh7Var3 = (qh7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar3 = (e) obj2;
                wo0 wo0Var2 = (wo0) obj;
                if (tL_error3 != null) {
                    wo0Var.a(tL_error3);
                    break;
                } else {
                    if (tLObject instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                        paymentForm.invoice.recurring = true;
                        qh7Var3.k4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoicePremiumGiftCode, eVar3);
                    } else {
                        pVar = tLObject instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject) : null;
                    }
                    if (pVar != null) {
                        pVar.a1 = new o(wo0Var2, wo0Var, b2);
                        LaunchActivity.Q().showAsSheet(pVar, new eh0());
                        break;
                    } else {
                        wo0Var.a(null);
                        break;
                    }
                }
            case 3:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                mkc mkcVar = (mkc) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                qh7 qh7Var4 = (qh7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode2 = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar4 = (e) obj2;
                mkc mkcVar2 = (mkc) obj;
                if (tL_error4 != null) {
                    mkcVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                        paymentForm2.invoice.recurring = true;
                        qh7Var4.k4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoicePremiumGiftCode2, eVar4);
                    } else {
                        pVar2 = tLObject2 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject2) : null;
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new o(mkcVar2, mkcVar, (byte) 22);
                        LaunchActivity.Q().showAsSheet(pVar2, new eh0());
                        break;
                    } else {
                        mkcVar.a(null);
                        break;
                    }
                }
            case 4:
                uw0 uw0Var = (uw0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                wd wdVar3 = (wd) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i5 = iArr[1];
                    int i6 = iArr[2];
                    int Z0 = i5 > ul.Z0(false) ? ul.Z0(false) : i5;
                    int Z02 = i6 > ul.Z0(false) ? ul.Z0(false) : i6;
                    File w = ufb.w(uic.t0, "jpg");
                    ym ymVar = new ym(file, true, 0L, 0, null, null, null, 0L, uic.t0, true, Z0, Z02, null, 0, true);
                    Bitmap p = ymVar.p();
                    ymVar.u();
                    if (p != null) {
                        try {
                            c = 4;
                        } catch (Exception e3) {
                            e = e3;
                            c = 4;
                        }
                        try {
                        } catch (Exception e4) {
                            e = e4;
                            if4.g(e, true);
                            w = null;
                            m = ufb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            wdVar3.d(500L);
                            return;
                        }
                        try {
                            p.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(w));
                        } catch (Exception e5) {
                            e = e5;
                            if4.g(e, true);
                            w = null;
                            m = ufb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            wdVar3.d(500L);
                            return;
                        }
                    } else {
                        c = 4;
                    }
                    m = ufb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                    m.k0 = i5;
                    m.l0 = i6;
                    m.z();
                } else {
                    m = ufb.m(file, ((Integer) ul.M0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && uic.h(uw0Var.N).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        jmc jmcVar = new jmc();
                        jmcVar.a = (byte) 7;
                        jmcVar.b = (byte) -1;
                        jmcVar.l = -1;
                        ua6 ua6Var = new ua6();
                        jmcVar.a0 = ua6Var;
                        ua6Var.c = str2;
                        if (str3 != null) {
                            ua6Var.a |= 2;
                            ua6Var.b = str3;
                        }
                        m.T0.add(jmcVar);
                    }
                    kjb.D(uw0Var.a0, uic.t0).U(null, m);
                    wdVar3.d(500L);
                    break;
                } else {
                    wdVar3.d(500L);
                }
                break;
            case 5:
                gw1 gw1Var = (gw1) obj7;
                k97 k97Var = (k97) obj5;
                qd2 qd2Var = (qd2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                o1a o1aVar = (o1a) obj;
                ((sy5) obj6).G0 = true;
                if (!TextUtils.isEmpty(k97Var.z)) {
                    str4 = qd2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(k97Var.v)) {
                    str4 = qd2Var.getMessageObject().v.toString();
                }
                ul.G(gw1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                o1aVar.dismiss();
                break;
            case 6:
                gw1 gw1Var2 = (gw1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                wn1 wn1Var = (wn1) obj4;
                String str5 = (String) obj2;
                jr1 jr1Var = (jr1) obj;
                boolean z = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && (tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    wn1Var.a(tLObject3, Boolean.valueOf(z));
                    break;
                } else {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str5;
                    jr1Var.b = new cn1(gw1Var2, gw1Var2.getConnectionsManager().sendRequest(tL_contacts_resolveUsername, new zj1((Object) gw1Var2, (Object) jr1Var, (Object) wn1Var, z, (byte) 1)), (byte) 9);
                    jr1Var.d();
                    break;
                }
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = (TLRPC.TL_inputGroupCallInviteMessage) obj2;
                k97 k97Var2 = (k97) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                gw1 gw1Var3 = ((qv1) obj7).a;
                ((wd) obj4).dismiss();
                if (tLObject5 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                    gw1Var3.getMessagesController().k4(groupcall.users, false);
                    gw1Var3.getMessagesController().d4(groupcall.chats, false);
                    if (groupcall.participants.isEmpty()) {
                        gw1Var3.showDialog(new l33(gw1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = gw1Var3.getParentActivity();
                        i = ((e) gw1Var3).currentAccount;
                        xsc.g(parentActivity, i, tL_inputGroupCallInviteMessage, k97Var2.k.action.video, groupcall.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        gw1Var3.showDialog(new l33(gw1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        h41.b0(gw1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                h95 h95Var = (h95) obj7;
                b75 b75Var = (b75) obj6;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                c95 c95Var = (c95) obj2;
                j75 j75Var = (j75) obj;
                h95Var.getClass();
                try {
                    ul.e3(new qo0((Object) h95Var, (Object) c95Var, (Object) tonconnectsession, (Object) str6, (Object) bArr, (Object) h95.r(b75Var, tonconnectsession, str6, bArr, c95Var.a, c95Var.b, c95Var.d, null, h95Var.f.getCurrentTime()), (Object) j75Var, (Object) b75Var, (byte) 3));
                    break;
                } catch (Exception e6) {
                    ul.e3(new f85(j75Var, h95.h("prepare connect", e6), b4));
                    return;
                }
            case 9:
                h95 h95Var2 = (h95) obj7;
                c95 c95Var2 = (c95) obj6;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj5;
                e95 e95Var = (e95) obj2;
                byte[] bArr2 = e95Var.b;
                j75 j75Var2 = (j75) obj;
                if (h95Var2.c(c95Var2, tonconnectsession2, (String) obj4, (byte[]) obj3)) {
                    TL_wallet.tonConnectSubmitConnectResult tonconnectsubmitconnectresult = new TL_wallet.tonConnectSubmitConnectResult();
                    tonconnectsubmitconnectresult.session_id = tonconnectsession2.id;
                    tonconnectsubmitconnectresult.challenge_answer = bArr2;
                    tonconnectsubmitconnectresult.body = e95Var.c;
                    tonconnectsubmitconnectresult.trace_id = c95Var2.c;
                    h95Var2.f.sendRequestTyped(tonconnectsubmitconnectresult, new sc(b4), new p((Object) h95Var2, (Object) e95Var, (Object) j75Var2, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr2, (byte) 0);
                    j75Var2.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 10:
                h95 h95Var3 = (h95) obj7;
                b75 b75Var2 = (b75) obj6;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj5;
                String str7 = (String) obj4;
                byte[] bArr3 = (byte[]) obj3;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj2;
                j75 j75Var3 = (j75) obj;
                h95Var3.getClass();
                try {
                    ul.e3(new ge7((Object) h95Var3, str7, (Object) bArr3, (Object) j75Var3, (Object) tonconnectsession3, (Object) h95.t(b75Var2, tonconnectsession3, str7, bArr3, tonconnectnexteventid.event_id), (byte) 12));
                    break;
                } catch (Exception e7) {
                    j75Var3.a(h95.h("prepare disconnect", e7));
                    return;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                u95 u95Var = (u95) obj5;
                mp7 mp7Var = u95Var.a;
                s95 s95Var = u95Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    h41.c0(str8);
                    u95Var.d = false;
                    if (!u95Var.f) {
                        u95Var.f = true;
                        s95Var.a();
                    }
                    if (!u95Var.e) {
                        mp7Var.dismiss();
                        break;
                    }
                } else {
                    TLRPC.TL_widgetQueryTypeSignData tL_widgetQueryTypeSignData = new TLRPC.TL_widgetQueryTypeSignData();
                    TLRPC.TL_userWallet tL_userWallet = new TLRPC.TL_userWallet();
                    tL_userWallet.address = str9;
                    tL_userWallet.balance = cVar.A();
                    if (bArr5 != null) {
                        tL_userWallet.public_key = bArr4;
                        tL_userWallet.state_init = bArr5;
                    }
                    tL_widgetQueryTypeSignData.wallet = tL_userWallet;
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_widgetQueryTypeSignData.sign_data = tL_dataJSON;
                    tL_dataJSON.data = jSONObject.toString();
                    u95Var.d = false;
                    if (!u95Var.f) {
                        u95Var.f = true;
                        s95Var.d(tL_widgetQueryTypeSignData);
                    }
                    if (!u95Var.e) {
                        mp7Var.dismiss();
                        break;
                    }
                }
                break;
            case 12:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj3;
                String str10 = (String) obj6;
                Bundle bundle = (Bundle) obj5;
                TLObject tLObject6 = (TLObject) obj2;
                TL_account.sendConfirmPhoneCode sendconfirmphonecode = (TL_account.sendConfirmPhoneCode) obj;
                String str11 = LaunchActivity.C1;
                ((wd) obj4).dismiss();
                if (tL_error7 == null) {
                    im6 im6Var = new im6();
                    im6Var.H = str10;
                    im6Var.I = bundle;
                    im6Var.J = (TLRPC.TL_auth_sentCode) tLObject6;
                    im6Var.G = (byte) 1;
                    launchActivity.t0(im6Var);
                    break;
                } else {
                    xj.c0(launchActivity.P, tL_error7, launchActivity.N().getLastFragment(), sendconfirmphonecode, new Object[0]);
                    break;
                }
            case 13:
                rl6 rl6Var = (rl6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                oa5 oa5Var = (oa5) obj;
                if (((kj0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                            TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                            tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON2;
                            tL_dataJSON2.data = purchase.a;
                            tL_inputStorePaymentAuthCode.restore = true;
                            tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentAuthCode;
                            rl6Var.w.getConnectionsManager().sendRequest(tL_payments_assignPlayMarketTransaction, new lo0((Object) rl6Var, (Object) tL_inputStorePaymentAuthCode, (Object) purchase, (Object) tL_payments_canPurchaseStore, (Object) oa5Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                oa5Var.run();
                break;
            case 14:
                hm6 hm6Var = (hm6) obj7;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                TLObject tLObject7 = (TLObject) obj6;
                Bundle bundle2 = (Bundle) obj5;
                String str13 = (String) obj4;
                uo3 uo3Var = (uo3) obj2;
                TLObject tLObject8 = (TLObject) obj;
                im6 im6Var2 = hm6Var.h0;
                hm6Var.N = false;
                if (tL_error8 != null) {
                    String str14 = tL_error8.text;
                    if (str14 != null) {
                        if (str14.contains("SESSION_PASSWORD_NEEDED")) {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i3 = ((e) im6Var2).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(getpassword, new vy3(hm6Var, str13, (byte) 23), 10);
                        } else if (tL_error8.text.contains("PHONE_NUMBER_INVALID")) {
                            im6.A1(im6Var2, str13, uo3Var, false);
                        } else if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131750640, "FloodWait"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131746961, "PhoneNumberFlood"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_BANNED")) {
                            im6.A1(im6Var2, str13, uo3Var, true);
                        } else if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131748930, null));
                        } else if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                            im6Var2.J1(0, true, null, true);
                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
                        } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131750640, "FloodWait"));
                        } else if (tL_error8.code != -1000) {
                            i2 = ((e) im6Var2).currentAccount;
                            xj.c0(i2, tL_error8, im6Var2, tLObject8, (String) uo3Var.c);
                        }
                    }
                } else if (tLObject7 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject7).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            im6Var2.s0 = tL_help_termsOfService;
                        }
                        im6Var2.J1(5, true, bundle2, false);
                    } else {
                        im6Var2.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    im6Var2.q1(bundle2, (TLRPC.auth_SentCode) tLObject7, true);
                }
                if (!im6Var2.r0) {
                    im6Var2.y1(false, true);
                    break;
                }
                break;
            case 15:
                yw6 yw6Var = (yw6) obj7;
                yw6Var.getMessagesController().k4((ArrayList) obj6, true);
                yw6Var.getMessagesController().d4((ArrayList) obj5, true);
                yw6Var.o1 = false;
                yw6Var.n1 = true;
                yw6Var.j1 = (ArrayList) obj4;
                yw6Var.k1 = (ArrayList) obj3;
                yw6Var.l1 = (ArrayList) obj2;
                yw6Var.m1 = (ArrayList) obj;
                yw6Var.o();
                yw6Var.getNotificationCenter().k(84, new Object[0]);
                yw6Var.getNotificationCenter().k(85, new Object[0]);
                yw6Var.getNotificationCenter().k(86, new Object[0]);
                yw6Var.getNotificationCenter().k(87, new Object[0]);
                if (Math.abs(yw6Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z2 = j21.a;
                    break;
                } else {
                    yw6Var.P0(false);
                    break;
                }
            case 16:
                TLObject tLObject9 = (TLObject) obj6;
                String str15 = (String) obj5;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) obj4;
                z68 z68Var = (z68) obj2;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj3;
                et4 et4Var = (et4) obj;
                r78 r78Var = ((y68) obj7).p.d;
                if (tLObject9 != null) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject9;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str15);
                    hashMap.put("pattern", sentemailcode.email_pattern);
                    r78 r78Var2 = new r78(6, r78Var.E, r78Var.K, tL_secureRequiredType, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
                    i4 = ((e) r78Var).currentAccount;
                    ((e) r78Var2).currentAccount = i4;
                    r78Var2.U0 = sentemailcode.length;
                    r78Var2.f1 = r78Var.f1;
                    r78Var2.d1 = r78Var.d1;
                    r78Var2.C1 = z68Var;
                    r78Var.presentFragment(r78Var2, true);
                    break;
                } else {
                    r78Var.P1(fg6.M0(2131747250, null), tL_error9.text);
                    if (et4Var != null) {
                        et4Var.H(tL_error9.text, str15);
                        break;
                    }
                }
                break;
            case 17:
                a();
                break;
            case 18:
                ((boolean[]) obj6)[0] = true;
                ((x4b) obj7).Z((String) obj5, (TLRPC.ChatInvite) obj4, new c3b((boolean[]) obj3, (fkc) obj2, (mkc) obj));
                break;
            case 19:
                x4b x4bVar = (x4b) obj7;
                List list2 = (List) obj6;
                gz4 gz4Var = (gz4) obj5;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj4;
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) obj3;
                kj0 kj0Var = (kj0) obj2;
                Activity activity2 = (Activity) obj;
                if (list2.isEmpty()) {
                    ul.e3(new m3b(gz4Var, b4));
                    break;
                } else {
                    sv8 sv8Var = (sv8) list2.get(0);
                    pv8 a = sv8Var.a();
                    if (a == null) {
                        ul.e3(new m3b(gz4Var, b3));
                        break;
                    } else {
                        tL_inputStorePaymentStarsGift.currency = a.c;
                        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, gj0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentStarsGift;
                        ConnectionsManager.getInstance(x4bVar.a).sendRequest(tL_payments_canPurchaseStore2, new po0(sv8Var, kj0Var, (fkc) gz4Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list2, (byte) 4));
                        break;
                    }
                }
            case 20:
                x4b x4bVar2 = (x4b) obj7;
                TLObject tLObject10 = (TLObject) obj6;
                k97 k97Var3 = (k97) obj5;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj4;
                mkc mkcVar3 = (mkc) obj2;
                h41 h41Var = (h41) obj;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj3;
                if (tLObject10 instanceof TLRPC.TL_payments_paymentFormStars) {
                    x4bVar2.Y(k97Var3, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject10, mkcVar3);
                    break;
                } else {
                    mkcVar3.a(Boolean.FALSE);
                    h41Var.Q(R.raw.error, 36, fg6.a0(null, null, 2131743475, tL_error10 != null ? tL_error10.text : "FAILED_GETTING_FORM")).j();
                    break;
                }
            case 21:
                t7b t7bVar = (t7b) obj7;
                yd6[] yd6VarArr = (yd6[]) obj6;
                int[] iArr2 = (int[]) obj5;
                RectF rectF = (RectF) obj4;
                View view = (View) obj3;
                xb9 xb9Var = (xb9) obj2;
                ub9 ub9Var = (ub9) obj;
                if (t7bVar.j1) {
                    yd6 yd6Var = yd6VarArr[0];
                    if (yd6Var == null) {
                        yd6Var = t7bVar.F1.c(t7bVar.G1);
                        yd6VarArr[0] = yd6Var;
                    }
                    if (yd6Var != null) {
                        yd6Var.setDrawStar(false);
                        yd6Var.getLocationInWindow(iArr2);
                        TextView textView = yd6Var.F;
                        ro2[] ro2VarArr = yd6Var.H;
                        if (ro2VarArr[0] != null && textView.getLayout() != null) {
                            float x = textView.getX() + textView.getPaddingLeft() + ro2VarArr[0].r;
                            float y = textView.getY() + textView.getPaddingTop() + ro2VarArr[0].s;
                            rectF.set(x, y, r1.c.getBounds().width() + x, ro2VarArr[0].c.getBounds().height() + y);
                        }
                        rectF.offset(iArr2[0], iArr2[1]);
                        break;
                    }
                } else {
                    view.getLocationInWindow(iArr2);
                    rectF.set(ul.M(4.0f) + iArr2[0] + xb9Var.b + ub9Var.w, ((ub9Var.A - ul.M(22.0f)) / 2.0f) + iArr2[1] + xb9Var.c + ub9Var.x, ul.M(26.0f) + iArr2[0] + xb9Var.b + ub9Var.w, ((ul.M(22.0f) + ub9Var.A) / 2.0f) + iArr2[1] + xb9Var.c + ub9Var.x);
                    break;
                }
                break;
            default:
                tcc tccVar = (tcc) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                tccVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = jbc.H0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                tccVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                tccVar.L.remove((rcc) obj2);
                ((bu) obj).run();
                break;
        }
    }

    public /* synthetic */ lf7(ut7 ut7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = ut7Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = obj;
        this.c = obj2;
        this.e = obj3;
        this.n = obj4;
    }

    public /* synthetic */ lf7(qv1 qv1Var, wd wdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, k97 k97Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = qv1Var;
        this.c = wdVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = k97Var;
        this.d = tL_error;
    }

    public /* synthetic */ lf7(x4b x4bVar, TLObject tLObject, k97 k97Var, TLRPC.InputInvoice inputInvoice, mkc mkcVar, h41 h41Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 20;
        this.b = x4bVar;
        this.f = tLObject;
        this.h = k97Var;
        this.c = inputInvoice;
        this.e = mkcVar;
        this.n = h41Var;
        this.d = tL_error;
    }

    public /* synthetic */ lf7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ lf7(TLRPC.TL_error tL_error, mkc mkcVar, TLObject tLObject, qh7 qh7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, mkc mkcVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = mkcVar;
        this.h = tLObject;
        this.b = qh7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = mkcVar2;
    }

    public /* synthetic */ lf7(LaunchActivity launchActivity, wd wdVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TL_account.sendConfirmPhoneCode sendconfirmphonecode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = wdVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = sendconfirmphonecode;
    }
}
