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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ce7(q48 q48Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, r48 r48Var, TLRPC.TL_error tL_error, ap4 ap4Var) {
        this.a = (byte) 16;
        this.b = q48Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = r48Var;
        this.d = tL_error;
        this.n = ap4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a() {
        boolean z;
        SecureRandom secureRandom;
        TLRPC.TL_messages_sendEncryptedFile tL_messages_sendEncryptedFile;
        q2a q2aVar = (q2a) this.b;
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.f;
        TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) this.h;
        TLRPC.Message message = (TLRPC.Message) this.c;
        TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.d;
        a87 a87Var = (a87) this.e;
        String str = (String) this.n;
        try {
            TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
            int i = encryptedChat.layer;
            Typeface typeface = gl.a;
            tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i & 65535), Math.max(46, gl.X0(encryptedChat.layer)));
            tL_decryptedMessageLayer.message = decryptedMessage;
            byte[] bArr = new byte[15];
            tL_decryptedMessageLayer.random_bytes = bArr;
            SecureRandom secureRandom2 = Utilities.b;
            secureRandom2.nextBytes(bArr);
            int i2 = encryptedChat.seq_in;
            if (i2 == 0) {
                try {
                    if (encryptedChat.seq_out == 0) {
                        if (encryptedChat.admin_id == q2aVar.getUserConfig().e()) {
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
                    ae4.g(e, z);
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
                    i5 = q2aVar.getConnectionsManager().getCurrentTime();
                    encryptedChat.key_create_date = i5;
                }
                short s = (short) (encryptedChat.key_use_count_out + 1);
                encryptedChat.key_use_count_out = s;
                if (s < 100) {
                    if (i5 >= q2aVar.getConnectionsManager().getCurrentTime() - 604800) {
                        secureRandom = secureRandom2;
                        vi7 messagesStorage = q2aVar.getMessagesStorage();
                        messagesStorage.a.c(new zu6(messagesStorage, encryptedChat, z2, b));
                        message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                        message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                        vi7 messagesStorage2 = q2aVar.getMessagesStorage();
                        messagesStorage2.a.c(new km2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
                    }
                }
                secureRandom = secureRandom2;
                if (encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                    q2aVar.o(encryptedChat);
                }
                vi7 messagesStorage3 = q2aVar.getMessagesStorage();
                messagesStorage3.a.c(new zu6(messagesStorage3, encryptedChat, z2, b));
                message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                vi7 messagesStorage22 = q2aVar.getMessagesStorage();
                messagesStorage22.a.c(new km2(messagesStorage22, message.id, message.seq_in, message.seq_out, (byte) 1));
            } else {
                secureRandom = secureRandom2;
                tL_decryptedMessageLayer.in_seq_no = i3;
                tL_decryptedMessageLayer.out_seq_no = message.seq_out;
            }
            if (r11.a) {
                ae4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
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
            boolean z3 = encryptedChat.admin_id != q2aVar.getUserConfig().e();
            byte[] bArr4 = encryptedChat.auth_key;
            int i6 = z3 ? 8 : 0;
            ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
            System.arraycopy(Utilities.p(bArr4, 88 + i6, byteBuffer, 0, byteBuffer.limit()), 8, bArr3, 0, 16);
            nativeByteBuffer.reuse();
            ap4 U = ap4.U(2, z3, encryptedChat.auth_key, bArr3);
            Utilities.c(nativeByteBuffer2.buffer, (byte[]) U.b, (byte[]) U.c, true, false, 0, nativeByteBuffer2.limit());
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
            q2aVar.getConnectionsManager().sendRequest(tL_messages_sendEncryptedFile, new tn0(q2aVar, decryptedMessage, encryptedChat, message, a87Var, str), 64);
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
        cdb m;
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
                fg7 fg7Var = (fg7) obj7;
                Context context = (Context) obj5;
                hd hdVar = (hd) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                ((qi7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        hdVar.dismiss();
                    } catch (Exception e) {
                        ae4.g(e, true);
                    }
                    ij.c0(fg7Var.currentAccount, tL_error, eVar, tL_messages_migrateChat, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                fg7 fg7Var2 = (fg7) obj7;
                Activity activity = (Activity) obj5;
                hd hdVar2 = (hd) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                fg7Var2.getClass();
                ((ni7) obj6).i(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        hdVar2.dismiss();
                    } catch (Exception e2) {
                        ae4.g(e2, true);
                    }
                    ij.c0(fg7Var2.currentAccount, tL_error2, eVar2, tL_channels_convertToGigagroup, Boolean.FALSE);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                eo0 eo0Var = (eo0) obj6;
                TLObject tLObject = (TLObject) obj5;
                fg7 fg7Var3 = (fg7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar3 = (e) obj2;
                eo0 eo0Var2 = (eo0) obj;
                if (tL_error3 != null) {
                    eo0Var.a(tL_error3);
                    break;
                } else {
                    if (tLObject instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                        paymentForm.invoice.recurring = true;
                        fg7Var3.j4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoicePremiumGiftCode, eVar3);
                    } else {
                        pVar = tLObject instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject) : null;
                    }
                    if (pVar != null) {
                        pVar.a1 = new o(eo0Var2, eo0Var, b2);
                        LaunchActivity.Q().showAsSheet(pVar, new lg0());
                        break;
                    } else {
                        eo0Var.a(null);
                        break;
                    }
                }
            case 3:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                shc shcVar = (shc) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                fg7 fg7Var4 = (fg7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode2 = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar4 = (e) obj2;
                shc shcVar2 = (shc) obj;
                if (tL_error4 != null) {
                    shcVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                        paymentForm2.invoice.recurring = true;
                        fg7Var4.j4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoicePremiumGiftCode2, eVar4);
                    } else {
                        pVar2 = tLObject2 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject2) : null;
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new o(shcVar2, shcVar, (byte) 22);
                        LaunchActivity.Q().showAsSheet(pVar2, new lg0());
                        break;
                    } else {
                        shcVar.a(null);
                        break;
                    }
                }
            case 4:
                cw0 cw0Var = (cw0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                hd hdVar3 = (hd) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i5 = iArr[1];
                    int i6 = iArr[2];
                    int Z0 = i5 > gl.Z0(false) ? gl.Z0(false) : i5;
                    int Z02 = i6 > gl.Z0(false) ? gl.Z0(false) : i6;
                    File w = cdb.w(bgc.t0, "jpg");
                    km kmVar = new km(file, true, 0L, 0, null, null, null, 0L, bgc.t0, true, Z0, Z02, null, 0, true);
                    Bitmap p = kmVar.p();
                    kmVar.u();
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
                            ae4.g(e, true);
                            w = null;
                            m = cdb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            hdVar3.b(500L);
                            return;
                        }
                        try {
                            p.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(w));
                        } catch (Exception e5) {
                            e = e5;
                            ae4.g(e, true);
                            w = null;
                            m = cdb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            hdVar3.b(500L);
                            return;
                        }
                    } else {
                        c = 4;
                    }
                    m = cdb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                    m.k0 = i5;
                    m.l0 = i6;
                    m.z();
                } else {
                    m = cdb.m(file, ((Integer) gl.M0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && bgc.h(cw0Var.N).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        qjc qjcVar = new qjc();
                        qjcVar.a = (byte) 7;
                        qjcVar.b = (byte) -1;
                        qjcVar.l = -1;
                        k96 k96Var = new k96();
                        qjcVar.a0 = k96Var;
                        k96Var.c = str2;
                        if (str3 != null) {
                            k96Var.a |= 2;
                            k96Var.b = str3;
                        }
                        m.T0.add(qjcVar);
                    }
                    ugb.D(cw0Var.a0, bgc.t0).U(null, m);
                    hdVar3.b(500L);
                    break;
                } else {
                    hdVar3.b(500L);
                }
                break;
            case 5:
                ov1 ov1Var = (ov1) obj7;
                a87 a87Var = (a87) obj5;
                yc2 yc2Var = (yc2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                fz9 fz9Var = (fz9) obj;
                ((ix5) obj6).y0 = true;
                if (!TextUtils.isEmpty(a87Var.z)) {
                    str4 = yc2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(a87Var.v)) {
                    str4 = yc2Var.getMessageObject().v.toString();
                }
                gl.G(ov1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                fz9Var.dismiss();
                break;
            case 6:
                ov1 ov1Var2 = (ov1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                dn1 dn1Var = (dn1) obj4;
                String str5 = (String) obj2;
                qq1 qq1Var = (qq1) obj;
                boolean z = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && (tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    dn1Var.a(tLObject3, Boolean.valueOf(z));
                    break;
                } else {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str5;
                    qq1Var.b = new im1(ov1Var2, ov1Var2.getConnectionsManager().sendRequest(tL_contacts_resolveUsername, new gj1((Object) ov1Var2, (Object) qq1Var, (Object) dn1Var, z, (byte) 1)), (byte) 9);
                    qq1Var.d();
                    break;
                }
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = (TLRPC.TL_inputGroupCallInviteMessage) obj2;
                a87 a87Var2 = (a87) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                ov1 ov1Var3 = ((yu1) obj7).a;
                ((hd) obj4).dismiss();
                if (tLObject5 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                    ov1Var3.getMessagesController().j4(groupcall.users, false);
                    ov1Var3.getMessagesController().c4(groupcall.chats, false);
                    if (groupcall.participants.isEmpty()) {
                        ov1Var3.showDialog(new n23(ov1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = ov1Var3.getParentActivity();
                        i = ((e) ov1Var3).currentAccount;
                        dqc.g(parentActivity, i, tL_inputGroupCallInviteMessage, a87Var2.k.action.video, groupcall.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        ov1Var3.showDialog(new n23(ov1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        p31.b0(ov1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                y75 y75Var = (y75) obj7;
                s55 s55Var = (s55) obj6;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                t75 t75Var = (t75) obj2;
                a65 a65Var = (a65) obj;
                y75Var.getClass();
                try {
                    gl.d3(new yn0((Object) y75Var, (Object) t75Var, (Object) tonconnectsession, (Object) str6, (Object) bArr, (Object) y75.r(s55Var, tonconnectsession, str6, bArr, t75Var.a, t75Var.b, t75Var.d, null, y75Var.f.getCurrentTime()), (Object) a65Var, (Object) s55Var, (byte) 3));
                    break;
                } catch (Exception e6) {
                    gl.d3(new w65(a65Var, y75.h("prepare connect", e6), b4));
                    return;
                }
            case 9:
                y75 y75Var2 = (y75) obj7;
                t75 t75Var2 = (t75) obj6;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj5;
                v75 v75Var = (v75) obj2;
                byte[] bArr2 = v75Var.b;
                a65 a65Var2 = (a65) obj;
                if (y75Var2.c(t75Var2, tonconnectsession2, (String) obj4, (byte[]) obj3)) {
                    TL_wallet.tonConnectSubmitConnectResult tonconnectsubmitconnectresult = new TL_wallet.tonConnectSubmitConnectResult();
                    tonconnectsubmitconnectresult.session_id = tonconnectsession2.id;
                    tonconnectsubmitconnectresult.challenge_answer = bArr2;
                    tonconnectsubmitconnectresult.body = v75Var.c;
                    tonconnectsubmitconnectresult.trace_id = t75Var2.c;
                    y75Var2.f.sendRequestTyped(tonconnectsubmitconnectresult, new hc(b4), new p((Object) y75Var2, (Object) v75Var, (Object) a65Var2, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr2, (byte) 0);
                    a65Var2.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 10:
                y75 y75Var3 = (y75) obj7;
                s55 s55Var2 = (s55) obj6;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj5;
                String str7 = (String) obj4;
                byte[] bArr3 = (byte[]) obj3;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj2;
                a65 a65Var3 = (a65) obj;
                y75Var3.getClass();
                try {
                    gl.d3(new jc7((Object) y75Var3, str7, (Object) bArr3, (Object) a65Var3, (Object) tonconnectsession3, (Object) y75.t(s55Var2, tonconnectsession3, str7, bArr3, tonconnectnexteventid.event_id), (byte) 12));
                    break;
                } catch (Exception e7) {
                    a65Var3.a(y75.h("prepare disconnect", e7));
                    return;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                l85 l85Var = (l85) obj5;
                fo7 fo7Var = l85Var.a;
                j85 j85Var = l85Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    p31.c0(str8);
                    l85Var.d = false;
                    if (!l85Var.f) {
                        l85Var.f = true;
                        j85Var.a();
                    }
                    if (!l85Var.e) {
                        fo7Var.dismiss();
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
                    l85Var.d = false;
                    if (!l85Var.f) {
                        l85Var.f = true;
                        j85Var.d(tL_widgetQueryTypeSignData);
                    }
                    if (!l85Var.e) {
                        fo7Var.dismiss();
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
                ((hd) obj4).dismiss();
                if (tL_error7 == null) {
                    yk6 yk6Var = new yk6();
                    yk6Var.H = str10;
                    yk6Var.I = bundle;
                    yk6Var.J = (TLRPC.TL_auth_sentCode) tLObject6;
                    yk6Var.G = (byte) 1;
                    launchActivity.t0(yk6Var);
                    break;
                } else {
                    ij.c0(launchActivity.P, tL_error7, launchActivity.N().getLastFragment(), sendconfirmphonecode, new Object[0]);
                    break;
                }
            case 13:
                gk6 gk6Var = (gk6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                f95 f95Var = (f95) obj;
                if (((ri0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                            TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                            tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON2;
                            tL_dataJSON2.data = purchase.a;
                            tL_inputStorePaymentAuthCode.restore = true;
                            tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentAuthCode;
                            gk6Var.w.getConnectionsManager().sendRequest(tL_payments_assignPlayMarketTransaction, new tn0((Object) gk6Var, (Object) tL_inputStorePaymentAuthCode, (Object) purchase, (Object) tL_payments_canPurchaseStore, (Object) f95Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                f95Var.run();
                break;
            case 14:
                xk6 xk6Var = (xk6) obj7;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                TLObject tLObject7 = (TLObject) obj6;
                Bundle bundle2 = (Bundle) obj5;
                String str13 = (String) obj4;
                vn3 vn3Var = (vn3) obj2;
                TLObject tLObject8 = (TLObject) obj;
                yk6 yk6Var2 = xk6Var.h0;
                xk6Var.N = false;
                if (tL_error8 != null) {
                    String str14 = tL_error8.text;
                    if (str14 != null) {
                        if (str14.contains("SESSION_PASSWORD_NEEDED")) {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i3 = ((e) yk6Var2).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(getpassword, new wx3(xk6Var, str13, (byte) 23), 10);
                        } else if (tL_error8.text.contains("PHONE_NUMBER_INVALID")) {
                            yk6.z1(yk6Var2, str13, vn3Var, false);
                        } else if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                            yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131750639, "FloodWait"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                            yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131747005, "PhoneNumberFlood"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_BANNED")) {
                            yk6.z1(yk6Var2, str13, vn3Var, true);
                        } else if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                            yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131748929, null));
                        } else if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                            yk6Var2.I1(0, true, null, true);
                            yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131751978, "CodeExpired"));
                        } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                            yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131750639, "FloodWait"));
                        } else if (tL_error8.code != -1000) {
                            i2 = ((e) yk6Var2).currentAccount;
                            ij.c0(i2, tL_error8, yk6Var2, tLObject8, (String) vn3Var.c);
                        }
                    }
                } else if (tLObject7 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject7).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            yk6Var2.s0 = tL_help_termsOfService;
                        }
                        yk6Var2.I1(5, true, bundle2, false);
                    } else {
                        yk6Var2.B1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    yk6Var2.p1(bundle2, (TLRPC.auth_SentCode) tLObject7, true);
                }
                if (!yk6Var2.r0) {
                    yk6Var2.x1(false, true);
                    break;
                }
                break;
            case 15:
                ov6 ov6Var = (ov6) obj7;
                ov6Var.getMessagesController().j4((ArrayList) obj6, true);
                ov6Var.getMessagesController().c4((ArrayList) obj5, true);
                ov6Var.o1 = false;
                ov6Var.n1 = true;
                ov6Var.j1 = (ArrayList) obj4;
                ov6Var.k1 = (ArrayList) obj3;
                ov6Var.l1 = (ArrayList) obj2;
                ov6Var.m1 = (ArrayList) obj;
                ov6Var.o();
                ov6Var.getNotificationCenter().k(82, new Object[0]);
                ov6Var.getNotificationCenter().k(83, new Object[0]);
                ov6Var.getNotificationCenter().k(84, new Object[0]);
                ov6Var.getNotificationCenter().k(85, new Object[0]);
                if (Math.abs(ov6Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z2 = r11.a;
                    break;
                } else {
                    ov6Var.P0(false);
                    break;
                }
            case 16:
                TLObject tLObject9 = (TLObject) obj6;
                String str15 = (String) obj5;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) obj4;
                r48 r48Var = (r48) obj2;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj3;
                ap4 ap4Var = (ap4) obj;
                j58 j58Var = ((q48) obj7).p.d;
                if (tLObject9 != null) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject9;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str15);
                    hashMap.put("pattern", sentemailcode.email_pattern);
                    j58 j58Var2 = new j58(6, j58Var.E, j58Var.K, tL_secureRequiredType, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
                    i4 = ((e) j58Var).currentAccount;
                    ((e) j58Var2).currentAccount = i4;
                    j58Var2.U0 = sentemailcode.length;
                    j58Var2.f1 = j58Var.f1;
                    j58Var2.d1 = j58Var.d1;
                    j58Var2.C1 = r48Var;
                    j58Var.presentFragment(j58Var2, true);
                    break;
                } else {
                    j58Var.O1(ve6.M0(2131747294, null), tL_error9.text);
                    if (ap4Var != null) {
                        ap4Var.b0(tL_error9.text, str15);
                        break;
                    }
                }
                break;
            case 17:
                a();
                break;
            case 18:
                ((boolean[]) obj6)[0] = true;
                ((i2b) obj7).Z((String) obj5, (TLRPC.ChatInvite) obj4, new m0b((boolean[]) obj3, (lhc) obj2, (shc) obj));
                break;
            case 19:
                i2b i2bVar = (i2b) obj7;
                List list2 = (List) obj6;
                xx4 xx4Var = (xx4) obj5;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj4;
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) obj3;
                ri0 ri0Var = (ri0) obj2;
                Activity activity2 = (Activity) obj;
                if (list2.isEmpty()) {
                    gl.d3(new w0b(xx4Var, b4));
                    break;
                } else {
                    ot8 ot8Var = (ot8) list2.get(0);
                    lt8 a = ot8Var.a();
                    if (a == null) {
                        gl.d3(new w0b(xx4Var, b3));
                        break;
                    } else {
                        tL_inputStorePaymentStarsGift.currency = a.c;
                        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, ni0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentStarsGift;
                        ConnectionsManager.getInstance(i2bVar.a).sendRequest(tL_payments_canPurchaseStore2, new xn0(ot8Var, ri0Var, (lhc) xx4Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list2, (byte) 4));
                        break;
                    }
                }
            case 20:
                i2b i2bVar2 = (i2b) obj7;
                TLObject tLObject10 = (TLObject) obj6;
                a87 a87Var3 = (a87) obj5;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj4;
                shc shcVar3 = (shc) obj2;
                p31 p31Var = (p31) obj;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj3;
                if (tLObject10 instanceof TLRPC.TL_payments_paymentFormStars) {
                    i2bVar2.Y(a87Var3, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject10, shcVar3);
                    break;
                } else {
                    shcVar3.a(Boolean.FALSE);
                    p31Var.Q(R.raw.error, 36, ve6.a0(null, null, 2131743525, tL_error10 != null ? tL_error10.text : "FAILED_GETTING_FORM")).j();
                    break;
                }
            case 21:
                c5b c5bVar = (c5b) obj7;
                oc6[] oc6VarArr = (oc6[]) obj6;
                int[] iArr2 = (int[]) obj5;
                RectF rectF = (RectF) obj4;
                View view = (View) obj3;
                n99 n99Var = (n99) obj2;
                k99 k99Var = (k99) obj;
                if (c5bVar.j1) {
                    oc6 oc6Var = oc6VarArr[0];
                    if (oc6Var == null) {
                        oc6Var = c5bVar.F1.c(c5bVar.G1);
                        oc6VarArr[0] = oc6Var;
                    }
                    if (oc6Var != null) {
                        oc6Var.setDrawStar(false);
                        oc6Var.getLocationInWindow(iArr2);
                        TextView textView = oc6Var.F;
                        zn2[] zn2VarArr = oc6Var.H;
                        if (zn2VarArr[0] != null && textView.getLayout() != null) {
                            float x = textView.getX() + textView.getPaddingLeft() + zn2VarArr[0].r;
                            float y = textView.getY() + textView.getPaddingTop() + zn2VarArr[0].s;
                            rectF.set(x, y, r1.c.getBounds().width() + x, zn2VarArr[0].c.getBounds().height() + y);
                        }
                        rectF.offset(iArr2[0], iArr2[1]);
                        break;
                    }
                } else {
                    view.getLocationInWindow(iArr2);
                    rectF.set(gl.M(4.0f) + iArr2[0] + n99Var.b + k99Var.w, ((k99Var.A - gl.M(22.0f)) / 2.0f) + iArr2[1] + n99Var.c + k99Var.x, gl.M(26.0f) + iArr2[0] + n99Var.b + k99Var.w, ((gl.M(22.0f) + k99Var.A) / 2.0f) + iArr2[1] + n99Var.c + k99Var.x);
                    break;
                }
                break;
            default:
                dac dacVar = (dac) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                dacVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = u8c.G0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                dacVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                dacVar.K.remove((bac) obj2);
                ((ht) obj).run();
                break;
        }
    }

    public /* synthetic */ ce7(jr7 jr7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = jr7Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = obj;
        this.c = obj2;
        this.e = obj3;
        this.n = obj4;
    }

    public /* synthetic */ ce7(yu1 yu1Var, hd hdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, a87 a87Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = yu1Var;
        this.c = hdVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = a87Var;
        this.d = tL_error;
    }

    public /* synthetic */ ce7(i2b i2bVar, TLObject tLObject, a87 a87Var, TLRPC.InputInvoice inputInvoice, shc shcVar, p31 p31Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 20;
        this.b = i2bVar;
        this.f = tLObject;
        this.h = a87Var;
        this.c = inputInvoice;
        this.e = shcVar;
        this.n = p31Var;
        this.d = tL_error;
    }

    public /* synthetic */ ce7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ ce7(TLRPC.TL_error tL_error, shc shcVar, TLObject tLObject, fg7 fg7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, shc shcVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = shcVar;
        this.h = tLObject;
        this.b = fg7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = shcVar2;
    }

    public /* synthetic */ ce7(LaunchActivity launchActivity, hd hdVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TL_account.sendConfirmPhoneCode sendconfirmphonecode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = hdVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = sendconfirmphonecode;
    }
}
