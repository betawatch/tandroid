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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ eg7(s78 s78Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, t78 t78Var, TLRPC.TL_error tL_error, it4 it4Var) {
        this.a = (byte) 16;
        this.b = s78Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = t78Var;
        this.d = tL_error;
        this.n = it4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a() {
        boolean z;
        SecureRandom secureRandom;
        TLRPC.TL_messages_sendEncryptedFile tL_messages_sendEncryptedFile;
        l5a l5aVar = (l5a) this.b;
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.f;
        TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) this.h;
        TLRPC.Message message = (TLRPC.Message) this.c;
        TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.d;
        ca7 ca7Var = (ca7) this.e;
        String str = (String) this.n;
        try {
            TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
            int i = encryptedChat.layer;
            Typeface typeface = am.a;
            tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i & 65535), Math.max(46, am.Y0(encryptedChat.layer)));
            tL_decryptedMessageLayer.message = decryptedMessage;
            byte[] bArr = new byte[15];
            tL_decryptedMessageLayer.random_bytes = bArr;
            SecureRandom secureRandom2 = Utilities.b;
            secureRandom2.nextBytes(bArr);
            int i2 = encryptedChat.seq_in;
            if (i2 == 0) {
                try {
                    if (encryptedChat.seq_out == 0) {
                        if (encryptedChat.admin_id == l5aVar.getUserConfig().e()) {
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
                    lf4.g(e, z);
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
                    i5 = l5aVar.getConnectionsManager().getCurrentTime();
                    encryptedChat.key_create_date = i5;
                }
                short s = (short) (encryptedChat.key_use_count_out + 1);
                encryptedChat.key_use_count_out = s;
                if (s < 100) {
                    if (i5 >= l5aVar.getConnectionsManager().getCurrentTime() - 604800) {
                        secureRandom = secureRandom2;
                        zk7 messagesStorage = l5aVar.getMessagesStorage();
                        messagesStorage.a.b(new jx6(messagesStorage, encryptedChat, z2, b));
                        message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                        message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                        zk7 messagesStorage2 = l5aVar.getMessagesStorage();
                        messagesStorage2.a.b(new hn2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
                    }
                }
                secureRandom = secureRandom2;
                if (encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                    l5aVar.o(encryptedChat);
                }
                zk7 messagesStorage3 = l5aVar.getMessagesStorage();
                messagesStorage3.a.b(new jx6(messagesStorage3, encryptedChat, z2, b));
                message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                zk7 messagesStorage22 = l5aVar.getMessagesStorage();
                messagesStorage22.a.b(new hn2(messagesStorage22, message.id, message.seq_in, message.seq_out, (byte) 1));
            } else {
                secureRandom = secureRandom2;
                tL_decryptedMessageLayer.in_seq_no = i3;
                tL_decryptedMessageLayer.out_seq_no = message.seq_out;
            }
            if (o21.a) {
                lf4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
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
            boolean z3 = encryptedChat.admin_id != l5aVar.getUserConfig().e();
            byte[] bArr4 = encryptedChat.auth_key;
            int i6 = z3 ? 8 : 0;
            ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
            System.arraycopy(Utilities.p(bArr4, 88 + i6, byteBuffer, 0, byteBuffer.limit()), 8, bArr3, 0, 16);
            nativeByteBuffer.reuse();
            it4 z4 = it4.z(2, z3, encryptedChat.auth_key, bArr3);
            Utilities.c(nativeByteBuffer2.buffer, (byte[]) z4.b, (byte[]) z4.c, true, false, 0, nativeByteBuffer2.limit());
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
            l5aVar.getConnectionsManager().sendRequest(tL_messages_sendEncryptedFile, new ro0(l5aVar, decryptedMessage, encryptedChat, message, ca7Var, str), 64);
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
        kgb m;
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
                li7 li7Var = (li7) obj7;
                Context context = (Context) obj5;
                ce ceVar = (ce) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                ((tk7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        ceVar.dismiss();
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                    ck.c0(li7Var.currentAccount, tL_error, eVar, tL_messages_migrateChat, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                li7 li7Var2 = (li7) obj7;
                Activity activity = (Activity) obj5;
                ce ceVar2 = (ce) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                li7Var2.getClass();
                ((qk7) obj6).f(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        ceVar2.dismiss();
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                    }
                    ck.c0(li7Var2.currentAccount, tL_error2, eVar2, tL_channels_convertToGigagroup, Boolean.FALSE);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                cp0 cp0Var = (cp0) obj6;
                TLObject tLObject = (TLObject) obj5;
                li7 li7Var3 = (li7) obj7;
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
                        li7Var3.k4(paymentForm.users, false);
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
                xkc xkcVar = (xkc) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                li7 li7Var4 = (li7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode2 = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar4 = (e) obj2;
                xkc xkcVar2 = (xkc) obj;
                if (tL_error4 != null) {
                    xkcVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                        paymentForm2.invoice.recurring = true;
                        li7Var4.k4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoicePremiumGiftCode2, eVar4);
                    } else {
                        pVar2 = tLObject2 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject2) : null;
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new o(xkcVar2, xkcVar, (byte) 22);
                        LaunchActivity.Q().showAsSheet(pVar2, new kh0());
                        break;
                    } else {
                        xkcVar.a(null);
                        break;
                    }
                }
            case 4:
                zw0 zw0Var = (zw0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                ce ceVar3 = (ce) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i5 = iArr[1];
                    int i6 = iArr[2];
                    int a1 = i5 > am.a1(false) ? am.a1(false) : i5;
                    int a12 = i6 > am.a1(false) ? am.a1(false) : i6;
                    File w = kgb.w(djc.t0, "jpg");
                    en enVar = new en(file, true, 0L, 0, null, null, null, 0L, djc.t0, true, a1, a12, null, 0, true);
                    Bitmap p = enVar.p();
                    enVar.u();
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
                            lf4.g(e, true);
                            w = null;
                            m = kgb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            ceVar3.b(500L);
                            return;
                        }
                        try {
                            p.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(w));
                        } catch (Exception e5) {
                            e = e5;
                            lf4.g(e, true);
                            w = null;
                            m = kgb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            ceVar3.b(500L);
                            return;
                        }
                    } else {
                        c = 4;
                    }
                    m = kgb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                    m.k0 = i5;
                    m.l0 = i6;
                    m.z();
                } else {
                    m = kgb.m(file, ((Integer) am.M0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && djc.h(zw0Var.N).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        umc umcVar = new umc();
                        umcVar.a = (byte) 7;
                        umcVar.b = (byte) -1;
                        umcVar.l = -1;
                        yb6 yb6Var = new yb6();
                        umcVar.a0 = yb6Var;
                        yb6Var.c = str2;
                        if (str3 != null) {
                            yb6Var.a |= 2;
                            yb6Var.b = str3;
                        }
                        m.T0.add(umcVar);
                    }
                    bkb.D(zw0Var.a0, djc.t0).U(null, m);
                    ceVar3.b(500L);
                    break;
                } else {
                    ceVar3.b(500L);
                }
                break;
            case 5:
                hw1 hw1Var = (hw1) obj7;
                ca7 ca7Var = (ca7) obj5;
                td2 td2Var = (td2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                a2a a2aVar = (a2a) obj;
                ((uz5) obj6).G0 = true;
                if (!TextUtils.isEmpty(ca7Var.z)) {
                    str4 = td2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(ca7Var.v)) {
                    str4 = td2Var.getMessageObject().v.toString();
                }
                am.G(hw1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                a2aVar.dismiss();
                break;
            case 6:
                hw1 hw1Var2 = (hw1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                yn1 yn1Var = (yn1) obj4;
                String str5 = (String) obj2;
                mr1 mr1Var = (mr1) obj;
                boolean z = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && (tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    yn1Var.a(tLObject3, Boolean.valueOf(z));
                    break;
                } else {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str5;
                    mr1Var.b = new en1(hw1Var2, hw1Var2.getConnectionsManager().sendRequest(tL_contacts_resolveUsername, new bk1((Object) hw1Var2, (Object) mr1Var, (Object) yn1Var, z, (byte) 1)), (byte) 9);
                    mr1Var.d();
                    break;
                }
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = (TLRPC.TL_inputGroupCallInviteMessage) obj2;
                ca7 ca7Var2 = (ca7) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                hw1 hw1Var3 = ((rv1) obj7).a;
                ((ce) obj4).dismiss();
                if (tLObject5 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                    hw1Var3.getMessagesController().k4(groupcall.users, false);
                    hw1Var3.getMessagesController().d4(groupcall.chats, false);
                    if (groupcall.participants.isEmpty()) {
                        hw1Var3.showDialog(new p33(hw1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = hw1Var3.getParentActivity();
                        i = ((e) hw1Var3).currentAccount;
                        gtc.g(parentActivity, i, tL_inputGroupCallInviteMessage, ca7Var2.k.action.video, groupcall.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        hw1Var3.showDialog(new p33(hw1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        m41.b0(hw1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                la5 la5Var = (la5) obj7;
                g85 g85Var = (g85) obj6;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                ga5 ga5Var = (ga5) obj2;
                t75 t75Var = (t75) obj;
                la5Var.getClass();
                try {
                    am.f3(new wo0((Object) la5Var, (Object) ga5Var, (Object) tonconnectsession, (Object) str6, (Object) bArr, (Object) la5.r(g85Var, tonconnectsession, str6, bArr, ga5Var.a, ga5Var.b, ga5Var.d, null, la5Var.f.getCurrentTime()), (Object) t75Var, (Object) g85Var, (byte) 3));
                    break;
                } catch (Exception e6) {
                    am.f3(new j95(t75Var, la5.h("prepare connect", e6), b4));
                    return;
                }
            case 9:
                la5 la5Var2 = (la5) obj7;
                ga5 ga5Var2 = (ga5) obj6;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj5;
                ia5 ia5Var = (ia5) obj2;
                byte[] bArr2 = ia5Var.b;
                t75 t75Var2 = (t75) obj;
                if (la5Var2.c(ga5Var2, tonconnectsession2, (String) obj4, (byte[]) obj3)) {
                    TL_wallet.tonConnectSubmitConnectResult tonconnectsubmitconnectresult = new TL_wallet.tonConnectSubmitConnectResult();
                    tonconnectsubmitconnectresult.session_id = tonconnectsession2.id;
                    tonconnectsubmitconnectresult.challenge_answer = bArr2;
                    tonconnectsubmitconnectresult.body = ia5Var.c;
                    tonconnectsubmitconnectresult.trace_id = ga5Var2.c;
                    la5Var2.f.sendRequestTyped(tonconnectsubmitconnectresult, new sc(b4), new p((Object) la5Var2, (Object) ia5Var, (Object) t75Var2, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr2, (byte) 0);
                    t75Var2.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 10:
                la5 la5Var3 = (la5) obj7;
                g85 g85Var2 = (g85) obj6;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj5;
                String str7 = (String) obj4;
                byte[] bArr3 = (byte[]) obj3;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj2;
                t75 t75Var3 = (t75) obj;
                la5Var3.getClass();
                try {
                    am.f3(new ze7((Object) la5Var3, str7, (Object) bArr3, (Object) t75Var3, (Object) tonconnectsession3, (Object) la5.t(g85Var2, tonconnectsession3, str7, bArr3, tonconnectnexteventid.event_id), (byte) 12));
                    break;
                } catch (Exception e7) {
                    t75Var3.a(la5.h("prepare disconnect", e7));
                    return;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                ya5 ya5Var = (ya5) obj5;
                hq7 hq7Var = ya5Var.a;
                wa5 wa5Var = ya5Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    m41.c0(str8);
                    ya5Var.d = false;
                    if (!ya5Var.f) {
                        ya5Var.f = true;
                        wa5Var.a();
                    }
                    if (!ya5Var.e) {
                        hq7Var.dismiss();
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
                    ya5Var.d = false;
                    if (!ya5Var.f) {
                        ya5Var.f = true;
                        wa5Var.d(tL_widgetQueryTypeSignData);
                    }
                    if (!ya5Var.e) {
                        hq7Var.dismiss();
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
                ((ce) obj4).dismiss();
                if (tL_error7 == null) {
                    nn6 nn6Var = new nn6();
                    nn6Var.H = str10;
                    nn6Var.I = bundle;
                    nn6Var.J = (TLRPC.TL_auth_sentCode) tLObject6;
                    nn6Var.G = (byte) 1;
                    launchActivity.t0(nn6Var);
                    break;
                } else {
                    ck.c0(launchActivity.P, tL_error7, launchActivity.N().getLastFragment(), sendconfirmphonecode, new Object[0]);
                    break;
                }
            case 13:
                wm6 wm6Var = (wm6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                tb5 tb5Var = (tb5) obj;
                if (((qj0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                            TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                            tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON2;
                            tL_dataJSON2.data = purchase.a;
                            tL_inputStorePaymentAuthCode.restore = true;
                            tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentAuthCode;
                            wm6Var.w.getConnectionsManager().sendRequest(tL_payments_assignPlayMarketTransaction, new ro0((Object) wm6Var, (Object) tL_inputStorePaymentAuthCode, (Object) purchase, (Object) tL_payments_canPurchaseStore, (Object) tb5Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                tb5Var.run();
                break;
            case 14:
                mn6 mn6Var = (mn6) obj7;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                TLObject tLObject7 = (TLObject) obj6;
                Bundle bundle2 = (Bundle) obj5;
                String str13 = (String) obj4;
                wo3 wo3Var = (wo3) obj2;
                TLObject tLObject8 = (TLObject) obj;
                nn6 nn6Var2 = mn6Var.h0;
                mn6Var.N = false;
                if (tL_error8 != null) {
                    String str14 = tL_error8.text;
                    if (str14 != null) {
                        if (str14.contains("SESSION_PASSWORD_NEEDED")) {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i3 = ((e) nn6Var2).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(getpassword, new xy3(mn6Var, str13, (byte) 23), 10);
                        } else if (tL_error8.text.contains("PHONE_NUMBER_INVALID")) {
                            nn6.B1(nn6Var2, str13, wo3Var, false);
                        } else if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131750641, "FloodWait"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131746944, "PhoneNumberFlood"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_BANNED")) {
                            nn6.B1(nn6Var2, str13, wo3Var, true);
                        } else if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131748913, null));
                        } else if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                            nn6Var2.L1(0, true, null, true);
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131750641, "FloodWait"));
                        } else if (tL_error8.code != -1000) {
                            i2 = ((e) nn6Var2).currentAccount;
                            ck.c0(i2, tL_error8, nn6Var2, tLObject8, (String) wo3Var.c);
                        }
                    }
                } else if (tLObject7 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject7).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            nn6Var2.u0 = tL_help_termsOfService;
                        }
                        nn6Var2.L1(5, true, bundle2, false);
                    } else {
                        nn6Var2.D1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    nn6Var2.r1(bundle2, (TLRPC.auth_SentCode) tLObject7, true);
                }
                if (!nn6Var2.t0) {
                    nn6Var2.z1(false, true);
                    break;
                }
                break;
            case 15:
                rx6 rx6Var = (rx6) obj7;
                rx6Var.getMessagesController().k4((ArrayList) obj6, true);
                rx6Var.getMessagesController().d4((ArrayList) obj5, true);
                rx6Var.o1 = false;
                rx6Var.n1 = true;
                rx6Var.j1 = (ArrayList) obj4;
                rx6Var.k1 = (ArrayList) obj3;
                rx6Var.l1 = (ArrayList) obj2;
                rx6Var.m1 = (ArrayList) obj;
                rx6Var.o();
                rx6Var.getNotificationCenter().k(84, new Object[0]);
                rx6Var.getNotificationCenter().k(85, new Object[0]);
                rx6Var.getNotificationCenter().k(86, new Object[0]);
                rx6Var.getNotificationCenter().k(87, new Object[0]);
                if (Math.abs(rx6Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z2 = o21.a;
                    break;
                } else {
                    rx6Var.P0(false);
                    break;
                }
            case 16:
                TLObject tLObject9 = (TLObject) obj6;
                String str15 = (String) obj5;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) obj4;
                t78 t78Var = (t78) obj2;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj3;
                it4 it4Var = (it4) obj;
                m88 m88Var = ((s78) obj7).p.d;
                if (tLObject9 != null) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject9;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str15);
                    hashMap.put("pattern", sentemailcode.email_pattern);
                    m88 m88Var2 = new m88(6, m88Var.E, m88Var.K, tL_secureRequiredType, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
                    i4 = ((e) m88Var).currentAccount;
                    ((e) m88Var2).currentAccount = i4;
                    m88Var2.U0 = sentemailcode.length;
                    m88Var2.f1 = m88Var.f1;
                    m88Var2.d1 = m88Var.d1;
                    m88Var2.C1 = t78Var;
                    m88Var.presentFragment(m88Var2, true);
                    break;
                } else {
                    m88Var.Q1(jh6.M0(2131747233, null), tL_error9.text);
                    if (it4Var != null) {
                        it4Var.G(tL_error9.text, str15);
                        break;
                    }
                }
                break;
            case 17:
                a();
                break;
            case 18:
                ((boolean[]) obj6)[0] = true;
                ((o5b) obj7).Z((String) obj5, (TLRPC.ChatInvite) obj4, new t3b((boolean[]) obj3, (qkc) obj2, (xkc) obj));
                break;
            case 19:
                o5b o5bVar = (o5b) obj7;
                List list2 = (List) obj6;
                iz4 iz4Var = (iz4) obj5;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj4;
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) obj3;
                qj0 qj0Var = (qj0) obj2;
                Activity activity2 = (Activity) obj;
                if (list2.isEmpty()) {
                    am.f3(new d4b(iz4Var, b4));
                    break;
                } else {
                    ow8 ow8Var = (ow8) list2.get(0);
                    lw8 a = ow8Var.a();
                    if (a == null) {
                        am.f3(new d4b(iz4Var, b3));
                        break;
                    } else {
                        tL_inputStorePaymentStarsGift.currency = a.c;
                        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentStarsGift;
                        ConnectionsManager.getInstance(o5bVar.a).sendRequest(tL_payments_canPurchaseStore2, new vo0(ow8Var, qj0Var, (qkc) iz4Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list2, (byte) 4));
                        break;
                    }
                }
            case 20:
                o5b o5bVar2 = (o5b) obj7;
                TLObject tLObject10 = (TLObject) obj6;
                ca7 ca7Var3 = (ca7) obj5;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj4;
                xkc xkcVar3 = (xkc) obj2;
                m41 m41Var = (m41) obj;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj3;
                if (tLObject10 instanceof TLRPC.TL_payments_paymentFormStars) {
                    o5bVar2.Y(ca7Var3, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject10, xkcVar3);
                    break;
                } else {
                    xkcVar3.a(Boolean.FALSE);
                    m41Var.Q(R.raw.error, 36, jh6.a0(null, null, 2131743452, tL_error10 != null ? tL_error10.text : "FAILED_GETTING_FORM")).j();
                    break;
                }
            case 21:
                k8b k8bVar = (k8b) obj7;
                cf6[] cf6VarArr = (cf6[]) obj6;
                int[] iArr2 = (int[]) obj5;
                RectF rectF = (RectF) obj4;
                View view = (View) obj3;
                tc9 tc9Var = (tc9) obj2;
                qc9 qc9Var = (qc9) obj;
                if (k8bVar.j1) {
                    cf6 cf6Var = cf6VarArr[0];
                    if (cf6Var == null) {
                        cf6Var = k8bVar.F1.c(k8bVar.G1);
                        cf6VarArr[0] = cf6Var;
                    }
                    if (cf6Var != null) {
                        cf6Var.setDrawStar(false);
                        cf6Var.getLocationInWindow(iArr2);
                        TextView textView = cf6Var.F;
                        wo2[] wo2VarArr = cf6Var.H;
                        if (wo2VarArr[0] != null && textView.getLayout() != null) {
                            float x = textView.getX() + textView.getPaddingLeft() + wo2VarArr[0].r;
                            float y = textView.getY() + textView.getPaddingTop() + wo2VarArr[0].s;
                            rectF.set(x, y, r1.c.getBounds().width() + x, wo2VarArr[0].c.getBounds().height() + y);
                        }
                        rectF.offset(iArr2[0], iArr2[1]);
                        break;
                    }
                } else {
                    view.getLocationInWindow(iArr2);
                    rectF.set(am.M(4.0f) + iArr2[0] + tc9Var.b + qc9Var.w, ((qc9Var.A - am.M(22.0f)) / 2.0f) + iArr2[1] + tc9Var.c + qc9Var.x, am.M(26.0f) + iArr2[0] + tc9Var.b + qc9Var.w, ((am.M(22.0f) + qc9Var.A) / 2.0f) + iArr2[1] + tc9Var.c + qc9Var.x);
                    break;
                }
                break;
            default:
                hdc hdcVar = (hdc) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                hdcVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = xbc.H0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                hdcVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                hdcVar.L.remove((fdc) obj2);
                ((gu) obj).run();
                break;
        }
    }

    public /* synthetic */ eg7(nu7 nu7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = nu7Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = obj;
        this.c = obj2;
        this.e = obj3;
        this.n = obj4;
    }

    public /* synthetic */ eg7(rv1 rv1Var, ce ceVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, ca7 ca7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = rv1Var;
        this.c = ceVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = ca7Var;
        this.d = tL_error;
    }

    public /* synthetic */ eg7(o5b o5bVar, TLObject tLObject, ca7 ca7Var, TLRPC.InputInvoice inputInvoice, xkc xkcVar, m41 m41Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 20;
        this.b = o5bVar;
        this.f = tLObject;
        this.h = ca7Var;
        this.c = inputInvoice;
        this.e = xkcVar;
        this.n = m41Var;
        this.d = tL_error;
    }

    public /* synthetic */ eg7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ eg7(TLRPC.TL_error tL_error, xkc xkcVar, TLObject tLObject, li7 li7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, xkc xkcVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = xkcVar;
        this.h = tLObject;
        this.b = li7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = xkcVar2;
    }

    public /* synthetic */ eg7(LaunchActivity launchActivity, ce ceVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TL_account.sendConfirmPhoneCode sendconfirmphonecode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = ceVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = sendconfirmphonecode;
    }
}
