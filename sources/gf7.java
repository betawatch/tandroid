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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ gf7(r68 r68Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, s68 s68Var, TLRPC.TL_error tL_error, cq4 cq4Var) {
        this.a = (byte) 16;
        this.b = r68Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = s68Var;
        this.d = tL_error;
        this.n = cq4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a() {
        boolean z;
        SecureRandom secureRandom;
        TLRPC.TL_messages_sendEncryptedFile tL_messages_sendEncryptedFile;
        p4a p4aVar = (p4a) this.b;
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.f;
        TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) this.h;
        TLRPC.Message message = (TLRPC.Message) this.c;
        TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.d;
        e97 e97Var = (e97) this.e;
        String str = (String) this.n;
        try {
            TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
            int i = encryptedChat.layer;
            Typeface typeface = pl.a;
            tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i & 65535), Math.max(46, pl.X0(encryptedChat.layer)));
            tL_decryptedMessageLayer.message = decryptedMessage;
            byte[] bArr = new byte[15];
            tL_decryptedMessageLayer.random_bytes = bArr;
            SecureRandom secureRandom2 = Utilities.b;
            secureRandom2.nextBytes(bArr);
            int i2 = encryptedChat.seq_in;
            if (i2 == 0) {
                try {
                    if (encryptedChat.seq_out == 0) {
                        if (encryptedChat.admin_id == p4aVar.getUserConfig().e()) {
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
                    ef4.g(e, z);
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
                    i5 = p4aVar.getConnectionsManager().getCurrentTime();
                    encryptedChat.key_create_date = i5;
                }
                short s = (short) (encryptedChat.key_use_count_out + 1);
                encryptedChat.key_use_count_out = s;
                if (s < 100) {
                    if (i5 >= p4aVar.getConnectionsManager().getCurrentTime() - 604800) {
                        secureRandom = secureRandom2;
                        ak7 messagesStorage = p4aVar.getMessagesStorage();
                        messagesStorage.a.b(new dw6(messagesStorage, encryptedChat, z2, b));
                        message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                        message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                        ak7 messagesStorage2 = p4aVar.getMessagesStorage();
                        messagesStorage2.a.b(new ym2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
                    }
                }
                secureRandom = secureRandom2;
                if (encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                    p4aVar.o(encryptedChat);
                }
                ak7 messagesStorage3 = p4aVar.getMessagesStorage();
                messagesStorage3.a.b(new dw6(messagesStorage3, encryptedChat, z2, b));
                message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                ak7 messagesStorage22 = p4aVar.getMessagesStorage();
                messagesStorage22.a.b(new ym2(messagesStorage22, message.id, message.seq_in, message.seq_out, (byte) 1));
            } else {
                secureRandom = secureRandom2;
                tL_decryptedMessageLayer.in_seq_no = i3;
                tL_decryptedMessageLayer.out_seq_no = message.seq_out;
            }
            if (e21.a) {
                ef4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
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
            boolean z3 = encryptedChat.admin_id != p4aVar.getUserConfig().e();
            byte[] bArr4 = encryptedChat.auth_key;
            int i6 = z3 ? 8 : 0;
            ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
            System.arraycopy(Utilities.p(bArr4, 88 + i6, byteBuffer, 0, byteBuffer.limit()), 8, bArr3, 0, 16);
            nativeByteBuffer.reuse();
            cq4 Y = cq4.Y(2, z3, encryptedChat.auth_key, bArr3);
            Utilities.c(nativeByteBuffer2.buffer, (byte[]) Y.b, (byte[]) Y.c, true, false, 0, nativeByteBuffer2.limit());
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
            p4aVar.getConnectionsManager().sendRequest(tL_messages_sendEncryptedFile, new go0(p4aVar, decryptedMessage, encryptedChat, message, e97Var, str), 64);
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
        lfb m;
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
                kh7 kh7Var = (kh7) obj7;
                Context context = (Context) obj5;
                qd qdVar = (qd) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                ((uj7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        qdVar.dismiss();
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                    rj.c0(kh7Var.currentAccount, tL_error, eVar, tL_messages_migrateChat, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                kh7 kh7Var2 = (kh7) obj7;
                Activity activity = (Activity) obj5;
                qd qdVar2 = (qd) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                kh7Var2.getClass();
                ((rj7) obj6).g(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        qdVar2.dismiss();
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                    }
                    rj.c0(kh7Var2.currentAccount, tL_error2, eVar2, tL_channels_convertToGigagroup, Boolean.FALSE);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                ro0 ro0Var = (ro0) obj6;
                TLObject tLObject = (TLObject) obj5;
                kh7 kh7Var3 = (kh7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar3 = (e) obj2;
                ro0 ro0Var2 = (ro0) obj;
                if (tL_error3 != null) {
                    ro0Var.a(tL_error3);
                    break;
                } else {
                    if (tLObject instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                        paymentForm.invoice.recurring = true;
                        kh7Var3.k4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoicePremiumGiftCode, eVar3);
                    } else {
                        pVar = tLObject instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject) : null;
                    }
                    if (pVar != null) {
                        pVar.a1 = new o(ro0Var2, ro0Var, b2);
                        LaunchActivity.Q().showAsSheet(pVar, new zg0());
                        break;
                    } else {
                        ro0Var.a(null);
                        break;
                    }
                }
            case 3:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                fkc fkcVar = (fkc) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                kh7 kh7Var4 = (kh7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode2 = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar4 = (e) obj2;
                fkc fkcVar2 = (fkc) obj;
                if (tL_error4 != null) {
                    fkcVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                        paymentForm2.invoice.recurring = true;
                        kh7Var4.k4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoicePremiumGiftCode2, eVar4);
                    } else {
                        pVar2 = tLObject2 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject2) : null;
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new o(fkcVar2, fkcVar, (byte) 22);
                        LaunchActivity.Q().showAsSheet(pVar2, new zg0());
                        break;
                    } else {
                        fkcVar.a(null);
                        break;
                    }
                }
            case 4:
                pw0 pw0Var = (pw0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                qd qdVar3 = (qd) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i5 = iArr[1];
                    int i6 = iArr[2];
                    int Z0 = i5 > pl.Z0(false) ? pl.Z0(false) : i5;
                    int Z02 = i6 > pl.Z0(false) ? pl.Z0(false) : i6;
                    File w = lfb.w(nic.t0, "jpg");
                    tm tmVar = new tm(file, true, 0L, 0, null, null, null, 0L, nic.t0, true, Z0, Z02, null, 0, true);
                    Bitmap p = tmVar.p();
                    tmVar.u();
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
                            ef4.g(e, true);
                            w = null;
                            m = lfb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            qdVar3.b(500L);
                            return;
                        }
                        try {
                            p.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(w));
                        } catch (Exception e5) {
                            e = e5;
                            ef4.g(e, true);
                            w = null;
                            m = lfb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            qdVar3.b(500L);
                            return;
                        }
                    } else {
                        c = 4;
                    }
                    m = lfb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                    m.k0 = i5;
                    m.l0 = i6;
                    m.z();
                } else {
                    m = lfb.m(file, ((Integer) pl.M0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && nic.h(pw0Var.N).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        cmc cmcVar = new cmc();
                        cmcVar.a = (byte) 7;
                        cmcVar.b = (byte) -1;
                        cmcVar.l = -1;
                        pa6 pa6Var = new pa6();
                        cmcVar.a0 = pa6Var;
                        pa6Var.c = str2;
                        if (str3 != null) {
                            pa6Var.a |= 2;
                            pa6Var.b = str3;
                        }
                        m.T0.add(cmcVar);
                    }
                    bjb.D(pw0Var.a0, nic.t0).U(null, m);
                    qdVar3.b(500L);
                    break;
                } else {
                    qdVar3.b(500L);
                }
                break;
            case 5:
                bw1 bw1Var = (bw1) obj7;
                e97 e97Var = (e97) obj5;
                ld2 ld2Var = (ld2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                d1a d1aVar = (d1a) obj;
                ((ny5) obj6).F0 = true;
                if (!TextUtils.isEmpty(e97Var.z)) {
                    str4 = ld2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(e97Var.v)) {
                    str4 = ld2Var.getMessageObject().v.toString();
                }
                pl.G(bw1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                d1aVar.dismiss();
                break;
            case 6:
                bw1 bw1Var2 = (bw1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                qn1 qn1Var = (qn1) obj4;
                String str5 = (String) obj2;
                dr1 dr1Var = (dr1) obj;
                boolean z = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && (tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    qn1Var.a(tLObject3, Boolean.valueOf(z));
                    break;
                } else {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str5;
                    dr1Var.b = new wm1(bw1Var2, bw1Var2.getConnectionsManager().sendRequest(tL_contacts_resolveUsername, new tj1((Object) bw1Var2, (Object) dr1Var, (Object) qn1Var, z, (byte) 1)), (byte) 9);
                    dr1Var.d();
                    break;
                }
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = (TLRPC.TL_inputGroupCallInviteMessage) obj2;
                e97 e97Var2 = (e97) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                bw1 bw1Var3 = ((lv1) obj7).a;
                ((qd) obj4).dismiss();
                if (tLObject5 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                    bw1Var3.getMessagesController().k4(groupcall.users, false);
                    bw1Var3.getMessagesController().d4(groupcall.chats, false);
                    if (groupcall.participants.isEmpty()) {
                        bw1Var3.showDialog(new g33(bw1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = bw1Var3.getParentActivity();
                        i = ((e) bw1Var3).currentAccount;
                        psc.g(parentActivity, i, tL_inputGroupCallInviteMessage, e97Var2.k.action.video, groupcall.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        bw1Var3.showDialog(new g33(bw1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        c41.b0(bw1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                b95 b95Var = (b95) obj7;
                v65 v65Var = (v65) obj6;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                w85 w85Var = (w85) obj2;
                d75 d75Var = (d75) obj;
                b95Var.getClass();
                try {
                    pl.e3(new lo0((Object) b95Var, (Object) w85Var, (Object) tonconnectsession, (Object) str6, (Object) bArr, (Object) b95.r(v65Var, tonconnectsession, str6, bArr, w85Var.a, w85Var.b, w85Var.d, null, b95Var.f.getCurrentTime()), (Object) d75Var, (Object) v65Var, (byte) 3));
                    break;
                } catch (Exception e6) {
                    pl.e3(new z75(d75Var, b95.h("prepare connect", e6), b4));
                    return;
                }
            case 9:
                b95 b95Var2 = (b95) obj7;
                w85 w85Var2 = (w85) obj6;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj5;
                y85 y85Var = (y85) obj2;
                byte[] bArr2 = y85Var.b;
                d75 d75Var2 = (d75) obj;
                if (b95Var2.c(w85Var2, tonconnectsession2, (String) obj4, (byte[]) obj3)) {
                    TL_wallet.tonConnectSubmitConnectResult tonconnectsubmitconnectresult = new TL_wallet.tonConnectSubmitConnectResult();
                    tonconnectsubmitconnectresult.session_id = tonconnectsession2.id;
                    tonconnectsubmitconnectresult.challenge_answer = bArr2;
                    tonconnectsubmitconnectresult.body = y85Var.c;
                    tonconnectsubmitconnectresult.trace_id = w85Var2.c;
                    b95Var2.f.sendRequestTyped(tonconnectsubmitconnectresult, new qc(b4), new p((Object) b95Var2, (Object) y85Var, (Object) d75Var2, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr2, (byte) 0);
                    d75Var2.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 10:
                b95 b95Var3 = (b95) obj7;
                v65 v65Var2 = (v65) obj6;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj5;
                String str7 = (String) obj4;
                byte[] bArr3 = (byte[]) obj3;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj2;
                d75 d75Var3 = (d75) obj;
                b95Var3.getClass();
                try {
                    pl.e3(new nd7((Object) b95Var3, str7, (Object) bArr3, (Object) d75Var3, (Object) tonconnectsession3, (Object) b95.t(v65Var2, tonconnectsession3, str7, bArr3, tonconnectnexteventid.event_id), (byte) 12));
                    break;
                } catch (Exception e7) {
                    d75Var3.a(b95.h("prepare disconnect", e7));
                    return;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                o95 o95Var = (o95) obj5;
                gp7 gp7Var = o95Var.a;
                m95 m95Var = o95Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    c41.c0(str8);
                    o95Var.d = false;
                    if (!o95Var.f) {
                        o95Var.f = true;
                        m95Var.a();
                    }
                    if (!o95Var.e) {
                        gp7Var.dismiss();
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
                    o95Var.d = false;
                    if (!o95Var.f) {
                        o95Var.f = true;
                        m95Var.d(tL_widgetQueryTypeSignData);
                    }
                    if (!o95Var.e) {
                        gp7Var.dismiss();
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
                ((qd) obj4).dismiss();
                if (tL_error7 == null) {
                    dm6 dm6Var = new dm6();
                    dm6Var.H = str10;
                    dm6Var.I = bundle;
                    dm6Var.J = (TLRPC.TL_auth_sentCode) tLObject6;
                    dm6Var.G = (byte) 1;
                    launchActivity.t0(dm6Var);
                    break;
                } else {
                    rj.c0(launchActivity.P, tL_error7, launchActivity.N().getLastFragment(), sendconfirmphonecode, new Object[0]);
                    break;
                }
            case 13:
                ml6 ml6Var = (ml6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                ia5 ia5Var = (ia5) obj;
                if (((fj0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                            TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                            tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON2;
                            tL_dataJSON2.data = purchase.a;
                            tL_inputStorePaymentAuthCode.restore = true;
                            tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentAuthCode;
                            ml6Var.w.getConnectionsManager().sendRequest(tL_payments_assignPlayMarketTransaction, new go0((Object) ml6Var, (Object) tL_inputStorePaymentAuthCode, (Object) purchase, (Object) tL_payments_canPurchaseStore, (Object) ia5Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                ia5Var.run();
                break;
            case 14:
                cm6 cm6Var = (cm6) obj7;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                TLObject tLObject7 = (TLObject) obj6;
                Bundle bundle2 = (Bundle) obj5;
                String str13 = (String) obj4;
                oo3 oo3Var = (oo3) obj2;
                TLObject tLObject8 = (TLObject) obj;
                dm6 dm6Var2 = cm6Var.h0;
                cm6Var.N = false;
                if (tL_error8 != null) {
                    String str14 = tL_error8.text;
                    if (str14 != null) {
                        if (str14.contains("SESSION_PASSWORD_NEEDED")) {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i3 = ((e) dm6Var2).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(getpassword, new ry3(cm6Var, str13, (byte) 23), 10);
                        } else if (tL_error8.text.contains("PHONE_NUMBER_INVALID")) {
                            dm6.A1(dm6Var2, str13, oo3Var, false);
                        } else if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131750639, "FloodWait"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131746960, "PhoneNumberFlood"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_BANNED")) {
                            dm6.A1(dm6Var2, str13, oo3Var, true);
                        } else if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131748929, null));
                        } else if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                            dm6Var2.J1(0, true, null, true);
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, "CodeExpired"));
                        } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131750639, "FloodWait"));
                        } else if (tL_error8.code != -1000) {
                            i2 = ((e) dm6Var2).currentAccount;
                            rj.c0(i2, tL_error8, dm6Var2, tLObject8, (String) oo3Var.c);
                        }
                    }
                } else if (tLObject7 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject7).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            dm6Var2.s0 = tL_help_termsOfService;
                        }
                        dm6Var2.J1(5, true, bundle2, false);
                    } else {
                        dm6Var2.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    dm6Var2.q1(bundle2, (TLRPC.auth_SentCode) tLObject7, true);
                }
                if (!dm6Var2.r0) {
                    dm6Var2.y1(false, true);
                    break;
                }
                break;
            case 15:
                sw6 sw6Var = (sw6) obj7;
                sw6Var.getMessagesController().k4((ArrayList) obj6, true);
                sw6Var.getMessagesController().d4((ArrayList) obj5, true);
                sw6Var.o1 = false;
                sw6Var.n1 = true;
                sw6Var.j1 = (ArrayList) obj4;
                sw6Var.k1 = (ArrayList) obj3;
                sw6Var.l1 = (ArrayList) obj2;
                sw6Var.m1 = (ArrayList) obj;
                sw6Var.o();
                sw6Var.getNotificationCenter().k(84, new Object[0]);
                sw6Var.getNotificationCenter().k(85, new Object[0]);
                sw6Var.getNotificationCenter().k(86, new Object[0]);
                sw6Var.getNotificationCenter().k(87, new Object[0]);
                if (Math.abs(sw6Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z2 = e21.a;
                    break;
                } else {
                    sw6Var.P0(false);
                    break;
                }
            case 16:
                TLObject tLObject9 = (TLObject) obj6;
                String str15 = (String) obj5;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) obj4;
                s68 s68Var = (s68) obj2;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj3;
                cq4 cq4Var = (cq4) obj;
                k78 k78Var = ((r68) obj7).p.d;
                if (tLObject9 != null) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject9;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str15);
                    hashMap.put("pattern", sentemailcode.email_pattern);
                    k78 k78Var2 = new k78(6, k78Var.E, k78Var.K, tL_secureRequiredType, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
                    i4 = ((e) k78Var).currentAccount;
                    ((e) k78Var2).currentAccount = i4;
                    k78Var2.U0 = sentemailcode.length;
                    k78Var2.f1 = k78Var.f1;
                    k78Var2.d1 = k78Var.d1;
                    k78Var2.C1 = s68Var;
                    k78Var.presentFragment(k78Var2, true);
                    break;
                } else {
                    k78Var.P1(ag6.M0(2131747249, null), tL_error9.text);
                    if (cq4Var != null) {
                        cq4Var.b0(tL_error9.text, str15);
                        break;
                    }
                }
                break;
            case 17:
                a();
                break;
            case 18:
                ((boolean[]) obj6)[0] = true;
                ((o4b) obj7).Z((String) obj5, (TLRPC.ChatInvite) obj4, new t2b((boolean[]) obj3, (yjc) obj2, (fkc) obj));
                break;
            case 19:
                o4b o4bVar = (o4b) obj7;
                List list2 = (List) obj6;
                az4 az4Var = (az4) obj5;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj4;
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) obj3;
                fj0 fj0Var = (fj0) obj2;
                Activity activity2 = (Activity) obj;
                if (list2.isEmpty()) {
                    pl.e3(new d3b(az4Var, b4));
                    break;
                } else {
                    nv8 nv8Var = (nv8) list2.get(0);
                    kv8 a = nv8Var.a();
                    if (a == null) {
                        pl.e3(new d3b(az4Var, b3));
                        break;
                    } else {
                        tL_inputStorePaymentStarsGift.currency = a.c;
                        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentStarsGift;
                        ConnectionsManager.getInstance(o4bVar.a).sendRequest(tL_payments_canPurchaseStore2, new ko0(nv8Var, fj0Var, (yjc) az4Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list2, (byte) 4));
                        break;
                    }
                }
            case 20:
                o4b o4bVar2 = (o4b) obj7;
                TLObject tLObject10 = (TLObject) obj6;
                e97 e97Var3 = (e97) obj5;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj4;
                fkc fkcVar3 = (fkc) obj2;
                c41 c41Var = (c41) obj;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj3;
                if (tLObject10 instanceof TLRPC.TL_payments_paymentFormStars) {
                    o4bVar2.Y(e97Var3, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject10, fkcVar3);
                    break;
                } else {
                    fkcVar3.a(Boolean.FALSE);
                    c41Var.Q(R.raw.error, 36, ag6.a0(null, null, 2131743474, tL_error10 != null ? tL_error10.text : "FAILED_GETTING_FORM")).j();
                    break;
                }
            case 21:
                k7b k7bVar = (k7b) obj7;
                td6[] td6VarArr = (td6[]) obj6;
                int[] iArr2 = (int[]) obj5;
                RectF rectF = (RectF) obj4;
                View view = (View) obj3;
                ob9 ob9Var = (ob9) obj2;
                lb9 lb9Var = (lb9) obj;
                if (k7bVar.j1) {
                    td6 td6Var = td6VarArr[0];
                    if (td6Var == null) {
                        td6Var = k7bVar.F1.c(k7bVar.G1);
                        td6VarArr[0] = td6Var;
                    }
                    if (td6Var != null) {
                        td6Var.setDrawStar(false);
                        td6Var.getLocationInWindow(iArr2);
                        TextView textView = td6Var.F;
                        no2[] no2VarArr = td6Var.H;
                        if (no2VarArr[0] != null && textView.getLayout() != null) {
                            float x = textView.getX() + textView.getPaddingLeft() + no2VarArr[0].r;
                            float y = textView.getY() + textView.getPaddingTop() + no2VarArr[0].s;
                            rectF.set(x, y, r1.c.getBounds().width() + x, no2VarArr[0].c.getBounds().height() + y);
                        }
                        rectF.offset(iArr2[0], iArr2[1]);
                        break;
                    }
                } else {
                    view.getLocationInWindow(iArr2);
                    rectF.set(pl.M(4.0f) + iArr2[0] + ob9Var.b + lb9Var.w, ((lb9Var.A - pl.M(22.0f)) / 2.0f) + iArr2[1] + ob9Var.c + lb9Var.x, pl.M(26.0f) + iArr2[0] + ob9Var.b + lb9Var.w, ((pl.M(22.0f) + lb9Var.A) / 2.0f) + iArr2[1] + ob9Var.c + lb9Var.x);
                    break;
                }
                break;
            default:
                ncc nccVar = (ncc) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                nccVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = dbc.H0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                nccVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                nccVar.L.remove((lcc) obj2);
                ((wt) obj).run();
                break;
        }
    }

    public /* synthetic */ gf7(nt7 nt7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = nt7Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = obj;
        this.c = obj2;
        this.e = obj3;
        this.n = obj4;
    }

    public /* synthetic */ gf7(lv1 lv1Var, qd qdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, e97 e97Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = lv1Var;
        this.c = qdVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = e97Var;
        this.d = tL_error;
    }

    public /* synthetic */ gf7(o4b o4bVar, TLObject tLObject, e97 e97Var, TLRPC.InputInvoice inputInvoice, fkc fkcVar, c41 c41Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 20;
        this.b = o4bVar;
        this.f = tLObject;
        this.h = e97Var;
        this.c = inputInvoice;
        this.e = fkcVar;
        this.n = c41Var;
        this.d = tL_error;
    }

    public /* synthetic */ gf7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ gf7(TLRPC.TL_error tL_error, fkc fkcVar, TLObject tLObject, kh7 kh7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, fkc fkcVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = fkcVar;
        this.h = tLObject;
        this.b = kh7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = fkcVar2;
    }

    public /* synthetic */ gf7(LaunchActivity launchActivity, qd qdVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TL_account.sendConfirmPhoneCode sendconfirmphonecode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = qdVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = sendconfirmphonecode;
    }
}
