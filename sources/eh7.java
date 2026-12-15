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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class eh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ eh7(w88 w88Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, x88 x88Var, TLRPC.TL_error tL_error, xt4 xt4Var) {
        this.a = (byte) 16;
        this.b = w88Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = x88Var;
        this.d = tL_error;
        this.n = xt4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a() {
        boolean z;
        SecureRandom secureRandom;
        TLRPC.TL_messages_sendEncryptedFile tL_messages_sendEncryptedFile;
        s6a s6aVar = (s6a) this.b;
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.f;
        TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) this.h;
        TLRPC.Message message = (TLRPC.Message) this.c;
        TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.d;
        ab7 ab7Var = (ab7) this.e;
        String str = (String) this.n;
        try {
            TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
            int i = encryptedChat.layer;
            Typeface typeface = bm.a;
            tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i & 65535), Math.max(46, bm.Y0(encryptedChat.layer)));
            tL_decryptedMessageLayer.message = decryptedMessage;
            byte[] bArr = new byte[15];
            tL_decryptedMessageLayer.random_bytes = bArr;
            SecureRandom secureRandom2 = Utilities.b;
            secureRandom2.nextBytes(bArr);
            int i2 = encryptedChat.seq_in;
            if (i2 == 0) {
                try {
                    if (encryptedChat.seq_out == 0) {
                        if (encryptedChat.admin_id == s6aVar.getUserConfig().e()) {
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
                    bg4.g(e, z);
                    return;
                }
            }
            int i3 = message.seq_in;
            byte b = 4;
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
                    i5 = s6aVar.getConnectionsManager().getCurrentTime();
                    encryptedChat.key_create_date = i5;
                }
                short s = (short) (encryptedChat.key_use_count_out + 1);
                encryptedChat.key_use_count_out = s;
                if (s < 100) {
                    if (i5 >= s6aVar.getConnectionsManager().getCurrentTime() - 604800) {
                        secureRandom = secureRandom2;
                        zl7 messagesStorage = s6aVar.getMessagesStorage();
                        messagesStorage.a.b(new hy6(messagesStorage, encryptedChat, z2, b));
                        message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                        message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                        zl7 messagesStorage2 = s6aVar.getMessagesStorage();
                        messagesStorage2.a.b(new tn2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
                    }
                }
                secureRandom = secureRandom2;
                if (encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                    s6aVar.o(encryptedChat);
                }
                zl7 messagesStorage3 = s6aVar.getMessagesStorage();
                messagesStorage3.a.b(new hy6(messagesStorage3, encryptedChat, z2, b));
                message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                zl7 messagesStorage22 = s6aVar.getMessagesStorage();
                messagesStorage22.a.b(new tn2(messagesStorage22, message.id, message.seq_in, message.seq_out, (byte) 1));
            } else {
                secureRandom = secureRandom2;
                tL_decryptedMessageLayer.in_seq_no = i3;
                tL_decryptedMessageLayer.out_seq_no = message.seq_out;
            }
            if (o21.a) {
                bg4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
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
            boolean z3 = encryptedChat.admin_id != s6aVar.getUserConfig().e();
            byte[] bArr4 = encryptedChat.auth_key;
            int i6 = z3 ? 8 : 0;
            ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
            System.arraycopy(Utilities.p(bArr4, 88 + i6, byteBuffer, 0, byteBuffer.limit()), 8, bArr3, 0, 16);
            nativeByteBuffer.reuse();
            xt4 D = xt4.D(2, z3, encryptedChat.auth_key, bArr3);
            Utilities.c(nativeByteBuffer2.buffer, (byte[]) D.b, (byte[]) D.c, true, false, 0, nativeByteBuffer2.limit());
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
            s6aVar.getConnectionsManager().sendRequest(tL_messages_sendEncryptedFile, new ro0(s6aVar, decryptedMessage, encryptedChat, message, ab7Var, str), 64);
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
        dib m;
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
                lj7 lj7Var = (lj7) obj7;
                Context context = (Context) obj5;
                de deVar = (de) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                ((tl7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        bg4.g(e, true);
                    }
                    dk.c0(lj7Var.currentAccount, tL_error, eVar, tL_messages_migrateChat, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                lj7 lj7Var2 = (lj7) obj7;
                Activity activity = (Activity) obj5;
                de deVar2 = (de) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                lj7Var2.getClass();
                ((ql7) obj6).n(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        deVar2.dismiss();
                    } catch (Exception e2) {
                        bg4.g(e2, true);
                    }
                    dk.c0(lj7Var2.currentAccount, tL_error2, eVar2, tL_channels_convertToGigagroup, Boolean.FALSE);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                cp0 cp0Var = (cp0) obj6;
                TLObject tLObject = (TLObject) obj5;
                lj7 lj7Var3 = (lj7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar3 = (e) obj2;
                cp0 cp0Var2 = (cp0) obj;
                if (tL_error3 != null) {
                    cp0Var.a(tL_error3);
                    break;
                } else {
                    if (tLObject instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                        paymentForm.invoice.recurring = true;
                        lj7Var3.k4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoicePremiumGiftCode, eVar3);
                    } else {
                        pVar = tLObject instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject) : null;
                    }
                    if (pVar != null) {
                        pVar.a1 = new o(cp0Var2, cp0Var, b2);
                        LaunchActivity.Q().showAsSheet(pVar, new kh0());
                        break;
                    } else {
                        cp0Var.a(null);
                        break;
                    }
                }
            case 3:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                xmc xmcVar = (xmc) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                lj7 lj7Var4 = (lj7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode2 = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar4 = (e) obj2;
                xmc xmcVar2 = (xmc) obj;
                if (tL_error4 != null) {
                    xmcVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                        paymentForm2.invoice.recurring = true;
                        lj7Var4.k4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoicePremiumGiftCode2, eVar4);
                    } else {
                        pVar2 = tLObject2 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject2) : null;
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new o(xmcVar2, xmcVar, (byte) 22);
                        LaunchActivity.Q().showAsSheet(pVar2, new kh0());
                        break;
                    } else {
                        xmcVar.a(null);
                        break;
                    }
                }
            case 4:
                zw0 zw0Var = (zw0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                de deVar3 = (de) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i5 = iArr[1];
                    int i6 = iArr[2];
                    int a1 = i5 > bm.a1(false) ? bm.a1(false) : i5;
                    int a12 = i6 > bm.a1(false) ? bm.a1(false) : i6;
                    File w = dib.w(dlc.t0, "jpg");
                    fn fnVar = new fn(file, true, 0L, 0, null, null, null, 0L, dlc.t0, true, a1, a12, null, 0, true);
                    Bitmap p = fnVar.p();
                    fnVar.u();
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
                            bg4.g(e, true);
                            w = null;
                            m = dib.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            deVar3.b(500L);
                            return;
                        }
                        try {
                            p.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(w));
                        } catch (Exception e5) {
                            e = e5;
                            bg4.g(e, true);
                            w = null;
                            m = dib.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            deVar3.b(500L);
                            return;
                        }
                    } else {
                        c = 4;
                    }
                    m = dib.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                    m.k0 = i5;
                    m.l0 = i6;
                    m.z();
                } else {
                    m = dib.m(file, ((Integer) bm.M0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && dlc.h(zw0Var.N).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        voc vocVar = new voc();
                        vocVar.a = (byte) 7;
                        vocVar.b = (byte) -1;
                        vocVar.l = -1;
                        wc6 wc6Var = new wc6();
                        vocVar.a0 = wc6Var;
                        wc6Var.c = str2;
                        if (str3 != null) {
                            wc6Var.a |= 2;
                            wc6Var.b = str3;
                        }
                        m.T0.add(vocVar);
                    }
                    ulb.D(zw0Var.a0, dlc.t0).U(null, m);
                    deVar3.b(500L);
                    break;
                } else {
                    deVar3.b(500L);
                }
                break;
            case 5:
                gw1 gw1Var = (gw1) obj7;
                ab7 ab7Var = (ab7) obj5;
                yd2 yd2Var = (yd2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                j3a j3aVar = (j3a) obj;
                ((s06) obj6).G0 = true;
                if (!TextUtils.isEmpty(ab7Var.z)) {
                    str4 = yd2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(ab7Var.v)) {
                    str4 = yd2Var.getMessageObject().v.toString();
                }
                bm.G(gw1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                j3aVar.dismiss();
                break;
            case 6:
                gw1 gw1Var2 = (gw1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                xn1 xn1Var = (xn1) obj4;
                String str5 = (String) obj2;
                kr1 kr1Var = (kr1) obj;
                boolean z = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && (tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    xn1Var.a(tLObject3, Boolean.valueOf(z));
                    break;
                } else {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str5;
                    kr1Var.b = new dn1(gw1Var2, gw1Var2.getConnectionsManager().sendRequest(tL_contacts_resolveUsername, new ek1((Object) gw1Var2, (Object) kr1Var, (Object) xn1Var, z, (byte) 1)), (byte) 9);
                    kr1Var.d();
                    break;
                }
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = (TLRPC.TL_inputGroupCallInviteMessage) obj2;
                ab7 ab7Var2 = (ab7) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                gw1 gw1Var3 = ((qv1) obj7).a;
                ((de) obj4).dismiss();
                if (tLObject5 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                    gw1Var3.getMessagesController().k4(groupcall.users, false);
                    gw1Var3.getMessagesController().d4(groupcall.chats, false);
                    if (groupcall.participants.isEmpty()) {
                        gw1Var3.showDialog(new c43(gw1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = gw1Var3.getParentActivity();
                        i = ((e) gw1Var3).currentAccount;
                        hvc.g(parentActivity, i, tL_inputGroupCallInviteMessage, ab7Var2.k.action.video, groupcall.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        gw1Var3.showDialog(new c43(gw1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        m41.b0(gw1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                eb5 eb5Var = (eb5) obj7;
                y85 y85Var = (y85) obj6;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                za5 za5Var = (za5) obj2;
                l85 l85Var = (l85) obj;
                eb5Var.getClass();
                try {
                    bm.f3(new wo0((Object) eb5Var, (Object) za5Var, (Object) tonconnectsession, (Object) str6, (Object) bArr, (Object) eb5.r(y85Var, tonconnectsession, str6, bArr, za5Var.a, za5Var.b, za5Var.d, null, eb5Var.f.getCurrentTime()), (Object) l85Var, (Object) y85Var, (byte) 3));
                    break;
                } catch (Exception e6) {
                    bm.f3(new ca5(l85Var, eb5.h("prepare connect", e6), b4));
                    return;
                }
            case 9:
                eb5 eb5Var2 = (eb5) obj7;
                za5 za5Var2 = (za5) obj6;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj5;
                bb5 bb5Var = (bb5) obj2;
                byte[] bArr2 = bb5Var.b;
                l85 l85Var2 = (l85) obj;
                if (eb5Var2.c(za5Var2, tonconnectsession2, (String) obj4, (byte[]) obj3)) {
                    TL_wallet.tonConnectSubmitConnectResult tonconnectsubmitconnectresult = new TL_wallet.tonConnectSubmitConnectResult();
                    tonconnectsubmitconnectresult.session_id = tonconnectsession2.id;
                    tonconnectsubmitconnectresult.challenge_answer = bArr2;
                    tonconnectsubmitconnectresult.body = bb5Var.c;
                    tonconnectsubmitconnectresult.trace_id = za5Var2.c;
                    eb5Var2.f.sendRequestTyped(tonconnectsubmitconnectresult, new tc(b4), new p((Object) eb5Var2, (Object) bb5Var, (Object) l85Var2, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr2, (byte) 0);
                    l85Var2.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 10:
                eb5 eb5Var3 = (eb5) obj7;
                y85 y85Var2 = (y85) obj6;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj5;
                String str7 = (String) obj4;
                byte[] bArr3 = (byte[]) obj3;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj2;
                l85 l85Var3 = (l85) obj;
                eb5Var3.getClass();
                try {
                    bm.f3(new zf7((Object) eb5Var3, str7, (Object) bArr3, (Object) l85Var3, (Object) tonconnectsession3, (Object) eb5.t(y85Var2, tonconnectsession3, str7, bArr3, tonconnectnexteventid.event_id), (byte) 12));
                    break;
                } catch (Exception e7) {
                    l85Var3.a(eb5.h("prepare disconnect", e7));
                    return;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                sb5 sb5Var = (sb5) obj5;
                gr7 gr7Var = sb5Var.a;
                qb5 qb5Var = sb5Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    m41.c0(str8);
                    sb5Var.d = false;
                    if (!sb5Var.f) {
                        sb5Var.f = true;
                        qb5Var.a();
                    }
                    if (!sb5Var.e) {
                        gr7Var.dismiss();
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
                    sb5Var.d = false;
                    if (!sb5Var.f) {
                        sb5Var.f = true;
                        qb5Var.d(tL_widgetQueryTypeSignData);
                    }
                    if (!sb5Var.e) {
                        gr7Var.dismiss();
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
                String str11 = LaunchActivity.D1;
                ((de) obj4).dismiss();
                if (tL_error7 == null) {
                    ko6 ko6Var = new ko6();
                    ko6Var.H = str10;
                    ko6Var.I = bundle;
                    ko6Var.J = (TLRPC.TL_auth_sentCode) tLObject6;
                    ko6Var.G = (byte) 1;
                    launchActivity.t0(ko6Var);
                    break;
                } else {
                    dk.c0(launchActivity.P, tL_error7, launchActivity.N().getLastFragment(), sendconfirmphonecode, new Object[0]);
                    break;
                }
            case 13:
                un6 un6Var = (un6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                gb5 gb5Var = (gb5) obj;
                if (((qj0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                            TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                            tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON2;
                            tL_dataJSON2.data = purchase.a;
                            tL_inputStorePaymentAuthCode.restore = true;
                            tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentAuthCode;
                            un6Var.w.getConnectionsManager().sendRequest(tL_payments_assignPlayMarketTransaction, new ro0((Object) un6Var, (Object) tL_inputStorePaymentAuthCode, (Object) purchase, (Object) tL_payments_canPurchaseStore, (Object) gb5Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                gb5Var.run();
                break;
            case 14:
                jo6 jo6Var = (jo6) obj7;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                TLObject tLObject7 = (TLObject) obj6;
                Bundle bundle2 = (Bundle) obj5;
                String str13 = (String) obj4;
                lp3 lp3Var = (lp3) obj2;
                TLObject tLObject8 = (TLObject) obj;
                ko6 ko6Var2 = jo6Var.h0;
                jo6Var.N = false;
                if (tL_error8 != null) {
                    String str14 = tL_error8.text;
                    if (str14 != null) {
                        if (str14.contains("SESSION_PASSWORD_NEEDED")) {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i3 = ((e) ko6Var2).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(getpassword, new nz3(jo6Var, str13, (byte) 23), 10);
                        } else if (tL_error8.text.contains("PHONE_NUMBER_INVALID")) {
                            ko6.B1(ko6Var2, str13, lp3Var, false);
                        } else if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                            ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131750641, "FloodWait"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                            ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131746928, "PhoneNumberFlood"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_BANNED")) {
                            ko6.B1(ko6Var2, str13, lp3Var, true);
                        } else if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                            ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131748904, null));
                        } else if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                            ko6Var2.L1(0, true, null, true);
                            ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                            ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131750641, "FloodWait"));
                        } else if (tL_error8.code != -1000) {
                            i2 = ((e) ko6Var2).currentAccount;
                            dk.c0(i2, tL_error8, ko6Var2, tLObject8, (String) lp3Var.c);
                        }
                    }
                } else if (tLObject7 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject7).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            ko6Var2.u0 = tL_help_termsOfService;
                        }
                        ko6Var2.L1(5, true, bundle2, false);
                    } else {
                        ko6Var2.D1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    ko6Var2.r1(bundle2, (TLRPC.auth_SentCode) tLObject7, true);
                }
                if (!ko6Var2.t0) {
                    ko6Var2.z1(false, true);
                    break;
                }
                break;
            case 15:
                py6 py6Var = (py6) obj7;
                py6Var.getMessagesController().k4((ArrayList) obj6, true);
                py6Var.getMessagesController().d4((ArrayList) obj5, true);
                py6Var.o1 = false;
                py6Var.n1 = true;
                py6Var.j1 = (ArrayList) obj4;
                py6Var.k1 = (ArrayList) obj3;
                py6Var.l1 = (ArrayList) obj2;
                py6Var.m1 = (ArrayList) obj;
                py6Var.o();
                py6Var.getNotificationCenter().k(84, new Object[0]);
                py6Var.getNotificationCenter().k(85, new Object[0]);
                py6Var.getNotificationCenter().k(86, new Object[0]);
                py6Var.getNotificationCenter().k(87, new Object[0]);
                if (Math.abs(py6Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z2 = o21.a;
                    break;
                } else {
                    py6Var.P0(false);
                    break;
                }
            case 16:
                TLObject tLObject9 = (TLObject) obj6;
                String str15 = (String) obj5;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) obj4;
                x88 x88Var = (x88) obj2;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj3;
                xt4 xt4Var = (xt4) obj;
                r98 r98Var = ((w88) obj7).p.d;
                if (tLObject9 != null) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject9;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str15);
                    hashMap.put("pattern", sentemailcode.email_pattern);
                    r98 r98Var2 = new r98(6, r98Var.E, r98Var.K, tL_secureRequiredType, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
                    i4 = ((e) r98Var).currentAccount;
                    ((e) r98Var2).currentAccount = i4;
                    r98Var2.U0 = sentemailcode.length;
                    r98Var2.f1 = r98Var.f1;
                    r98Var2.d1 = r98Var.d1;
                    r98Var2.C1 = x88Var;
                    r98Var.presentFragment(r98Var2, true);
                    break;
                } else {
                    r98Var.Q1(hi6.M0(2131747217, null), tL_error9.text);
                    if (xt4Var != null) {
                        xt4Var.S(tL_error9.text, str15);
                        break;
                    }
                }
                break;
            case 17:
                a();
                break;
            case 18:
                ((boolean[]) obj6)[0] = true;
                ((d7b) obj7).Z((String) obj5, (TLRPC.ChatInvite) obj4, new i5b((boolean[]) obj3, (qmc) obj2, (xmc) obj));
                break;
            case 19:
                d7b d7bVar = (d7b) obj7;
                List list2 = (List) obj6;
                yz4 yz4Var = (yz4) obj5;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj4;
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) obj3;
                qj0 qj0Var = (qj0) obj2;
                Activity activity2 = (Activity) obj;
                if (list2.isEmpty()) {
                    bm.f3(new s5b(yz4Var, b4));
                    break;
                } else {
                    rx8 rx8Var = (rx8) list2.get(0);
                    ox8 a = rx8Var.a();
                    if (a == null) {
                        bm.f3(new s5b(yz4Var, b3));
                        break;
                    } else {
                        tL_inputStorePaymentStarsGift.currency = a.c;
                        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentStarsGift;
                        ConnectionsManager.getInstance(d7bVar.a).sendRequest(tL_payments_canPurchaseStore2, new vo0(rx8Var, qj0Var, (qmc) yz4Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list2, (byte) 4));
                        break;
                    }
                }
            case 20:
                d7b d7bVar2 = (d7b) obj7;
                TLObject tLObject10 = (TLObject) obj6;
                ab7 ab7Var3 = (ab7) obj5;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj4;
                xmc xmcVar3 = (xmc) obj2;
                m41 m41Var = (m41) obj;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj3;
                if (tLObject10 instanceof TLRPC.TL_payments_paymentFormStars) {
                    d7bVar2.Y(ab7Var3, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject10, xmcVar3);
                    break;
                } else {
                    xmcVar3.a(Boolean.FALSE);
                    m41Var.Q(R.raw.error, 36, hi6.a0(null, null, 2131743436, tL_error10 != null ? tL_error10.text : "FAILED_GETTING_FORM")).j();
                    break;
                }
            case 21:
                aab aabVar = (aab) obj7;
                ag6[] ag6VarArr = (ag6[]) obj6;
                int[] iArr2 = (int[]) obj5;
                RectF rectF = (RectF) obj4;
                View view = (View) obj3;
                yd9 yd9Var = (yd9) obj2;
                vd9 vd9Var = (vd9) obj;
                if (aabVar.j1) {
                    ag6 ag6Var = ag6VarArr[0];
                    if (ag6Var == null) {
                        ag6Var = aabVar.F1.c(aabVar.G1);
                        ag6VarArr[0] = ag6Var;
                    }
                    if (ag6Var != null) {
                        ag6Var.setDrawStar(false);
                        ag6Var.getLocationInWindow(iArr2);
                        TextView textView = ag6Var.F;
                        ip2[] ip2VarArr = ag6Var.H;
                        if (ip2VarArr[0] != null && textView.getLayout() != null) {
                            float x = textView.getX() + textView.getPaddingLeft() + ip2VarArr[0].r;
                            float y = textView.getY() + textView.getPaddingTop() + ip2VarArr[0].s;
                            rectF.set(x, y, r1.c.getBounds().width() + x, ip2VarArr[0].c.getBounds().height() + y);
                        }
                        rectF.offset(iArr2[0], iArr2[1]);
                        break;
                    }
                } else {
                    view.getLocationInWindow(iArr2);
                    rectF.set(bm.M(4.0f) + iArr2[0] + yd9Var.b + vd9Var.w, ((vd9Var.A - bm.M(22.0f)) / 2.0f) + iArr2[1] + yd9Var.c + vd9Var.x, bm.M(26.0f) + iArr2[0] + yd9Var.b + vd9Var.w, ((bm.M(22.0f) + vd9Var.A) / 2.0f) + iArr2[1] + yd9Var.c + vd9Var.x);
                    break;
                }
                break;
            default:
                hfc hfcVar = (hfc) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                hfcVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = xdc.H0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                hfcVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                hfcVar.L.remove((ffc) obj2);
                ((hu) obj).run();
                break;
        }
    }

    public /* synthetic */ eh7(nv7 nv7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = nv7Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = obj;
        this.c = obj2;
        this.e = obj3;
        this.n = obj4;
    }

    public /* synthetic */ eh7(qv1 qv1Var, de deVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, ab7 ab7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = qv1Var;
        this.c = deVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = ab7Var;
        this.d = tL_error;
    }

    public /* synthetic */ eh7(d7b d7bVar, TLObject tLObject, ab7 ab7Var, TLRPC.InputInvoice inputInvoice, xmc xmcVar, m41 m41Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 20;
        this.b = d7bVar;
        this.f = tLObject;
        this.h = ab7Var;
        this.c = inputInvoice;
        this.e = xmcVar;
        this.n = m41Var;
        this.d = tL_error;
    }

    public /* synthetic */ eh7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ eh7(TLRPC.TL_error tL_error, xmc xmcVar, TLObject tLObject, lj7 lj7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, xmc xmcVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = xmcVar;
        this.h = tLObject;
        this.b = lj7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = xmcVar2;
    }

    public /* synthetic */ eh7(LaunchActivity launchActivity, de deVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TL_account.sendConfirmPhoneCode sendconfirmphonecode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = deVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = sendconfirmphonecode;
    }
}
