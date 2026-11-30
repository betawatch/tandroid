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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ bd7(n38 n38Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, o38 o38Var, TLRPC.TL_error tL_error, wn4 wn4Var) {
        this.a = (byte) 16;
        this.b = n38Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = o38Var;
        this.d = tL_error;
        this.n = wn4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a() {
        boolean z;
        SecureRandom secureRandom;
        TLRPC.TL_messages_sendEncryptedFile tL_messages_sendEncryptedFile;
        o1a o1aVar = (o1a) this.b;
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.f;
        TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) this.h;
        TLRPC.Message message = (TLRPC.Message) this.c;
        TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.d;
        a77 a77Var = (a77) this.e;
        String str = (String) this.n;
        try {
            TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
            int i = encryptedChat.layer;
            Typeface typeface = hl.a;
            tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i & 65535), Math.max(46, hl.X0(encryptedChat.layer)));
            tL_decryptedMessageLayer.message = decryptedMessage;
            byte[] bArr = new byte[15];
            tL_decryptedMessageLayer.random_bytes = bArr;
            SecureRandom secureRandom2 = Utilities.b;
            secureRandom2.nextBytes(bArr);
            int i2 = encryptedChat.seq_in;
            if (i2 == 0) {
                try {
                    if (encryptedChat.seq_out == 0) {
                        if (encryptedChat.admin_id == o1aVar.getUserConfig().e()) {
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
                    ed4.g(e, z);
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
                    i5 = o1aVar.getConnectionsManager().getCurrentTime();
                    encryptedChat.key_create_date = i5;
                }
                short s = (short) (encryptedChat.key_use_count_out + 1);
                encryptedChat.key_use_count_out = s;
                if (s < 100) {
                    if (i5 >= o1aVar.getConnectionsManager().getCurrentTime() - 604800) {
                        secureRandom = secureRandom2;
                        uh7 messagesStorage = o1aVar.getMessagesStorage();
                        messagesStorage.a.c(new bu6(messagesStorage, encryptedChat, z2, b));
                        message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                        message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                        uh7 messagesStorage2 = o1aVar.getMessagesStorage();
                        messagesStorage2.a.c(new rl2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
                    }
                }
                secureRandom = secureRandom2;
                if (encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                    o1aVar.o(encryptedChat);
                }
                uh7 messagesStorage3 = o1aVar.getMessagesStorage();
                messagesStorage3.a.c(new bu6(messagesStorage3, encryptedChat, z2, b));
                message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                uh7 messagesStorage22 = o1aVar.getMessagesStorage();
                messagesStorage22.a.c(new rl2(messagesStorage22, message.id, message.seq_in, message.seq_out, (byte) 1));
            } else {
                secureRandom = secureRandom2;
                tL_decryptedMessageLayer.in_seq_no = i3;
                tL_decryptedMessageLayer.out_seq_no = message.seq_out;
            }
            if (g11.a) {
                ed4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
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
            boolean z3 = encryptedChat.admin_id != o1aVar.getUserConfig().e();
            byte[] bArr4 = encryptedChat.auth_key;
            int i6 = z3 ? 8 : 0;
            ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
            System.arraycopy(Utilities.p(bArr4, 88 + i6, byteBuffer, 0, byteBuffer.limit()), 8, bArr3, 0, 16);
            nativeByteBuffer.reuse();
            wn4 U = wn4.U(2, z3, encryptedChat.auth_key, bArr3);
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
            o1aVar.getConnectionsManager().sendRequest(tL_messages_sendEncryptedFile, new in0(o1aVar, decryptedMessage, encryptedChat, message, a77Var, str), 64);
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
        zbb m;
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
                ef7 ef7Var = (ef7) obj7;
                Context context = (Context) obj5;
                id idVar = (id) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                ((ph7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        idVar.dismiss();
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                    jj.c0(ef7Var.currentAccount, tL_error, eVar, tL_messages_migrateChat, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                ef7 ef7Var2 = (ef7) obj7;
                Activity activity = (Activity) obj5;
                id idVar2 = (id) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                ef7Var2.getClass();
                ((mh7) obj6).A(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        idVar2.dismiss();
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                    }
                    jj.c0(ef7Var2.currentAccount, tL_error2, eVar2, tL_channels_convertToGigagroup, Boolean.FALSE);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                tn0 tn0Var = (tn0) obj6;
                TLObject tLObject = (TLObject) obj5;
                ef7 ef7Var3 = (ef7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar3 = (e) obj2;
                tn0 tn0Var2 = (tn0) obj;
                if (tL_error3 != null) {
                    tn0Var.a(tL_error3);
                    break;
                } else {
                    if (tLObject instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                        paymentForm.invoice.recurring = true;
                        ef7Var3.j4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoicePremiumGiftCode, eVar3);
                    } else {
                        pVar = tLObject instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject) : null;
                    }
                    if (pVar != null) {
                        pVar.a1 = new o(tn0Var2, tn0Var, b2);
                        LaunchActivity.Q().showAsSheet(pVar, new bg0());
                        break;
                    } else {
                        tn0Var.a(null);
                        break;
                    }
                }
            case 3:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                ngc ngcVar = (ngc) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                ef7 ef7Var4 = (ef7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode2 = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar4 = (e) obj2;
                ngc ngcVar2 = (ngc) obj;
                if (tL_error4 != null) {
                    ngcVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                        paymentForm2.invoice.recurring = true;
                        ef7Var4.j4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoicePremiumGiftCode2, eVar4);
                    } else {
                        pVar2 = tLObject2 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject2) : null;
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new o(ngcVar2, ngcVar, (byte) 22);
                        LaunchActivity.Q().showAsSheet(pVar2, new bg0());
                        break;
                    } else {
                        ngcVar.a(null);
                        break;
                    }
                }
            case 4:
                rv0 rv0Var = (rv0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                id idVar3 = (id) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i5 = iArr[1];
                    int i6 = iArr[2];
                    int Z0 = i5 > hl.Z0(false) ? hl.Z0(false) : i5;
                    int Z02 = i6 > hl.Z0(false) ? hl.Z0(false) : i6;
                    File w = zbb.w(wec.t0, "jpg");
                    lm lmVar = new lm(file, true, 0L, 0, null, null, null, 0L, wec.t0, true, Z0, Z02, null, 0, true);
                    Bitmap p = lmVar.p();
                    lmVar.u();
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
                            ed4.g(e, true);
                            w = null;
                            m = zbb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            idVar3.b(500L);
                            return;
                        }
                        try {
                            p.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(w));
                        } catch (Exception e5) {
                            e = e5;
                            ed4.g(e, true);
                            w = null;
                            m = zbb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            idVar3.b(500L);
                            return;
                        }
                    } else {
                        c = 4;
                    }
                    m = zbb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                    m.k0 = i5;
                    m.l0 = i6;
                    m.z();
                } else {
                    m = zbb.m(file, ((Integer) hl.M0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && wec.h(rv0Var.N).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        lic licVar = new lic();
                        licVar.a = (byte) 7;
                        licVar.b = (byte) -1;
                        licVar.l = -1;
                        m86 m86Var = new m86();
                        licVar.a0 = m86Var;
                        m86Var.c = str2;
                        if (str3 != null) {
                            m86Var.a |= 2;
                            m86Var.b = str3;
                        }
                        m.T0.add(licVar);
                    }
                    qfb.D(rv0Var.a0, wec.t0).U(null, m);
                    idVar3.b(500L);
                    break;
                } else {
                    idVar3.b(500L);
                }
                break;
            case 5:
                cv1 cv1Var = (cv1) obj7;
                a77 a77Var = (a77) obj5;
                fc2 fc2Var = (fc2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                dy9 dy9Var = (dy9) obj;
                ((jw5) obj6).y0 = true;
                if (!TextUtils.isEmpty(a77Var.z)) {
                    str4 = fc2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(a77Var.v)) {
                    str4 = fc2Var.getMessageObject().v.toString();
                }
                hl.G(cv1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                dy9Var.dismiss();
                break;
            case 6:
                cv1 cv1Var2 = (cv1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                rm1 rm1Var = (rm1) obj4;
                String str5 = (String) obj2;
                eq1 eq1Var = (eq1) obj;
                boolean z = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && (tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    rm1Var.a(tLObject3, Boolean.valueOf(z));
                    break;
                } else {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str5;
                    eq1Var.b = new wl1(cv1Var2, cv1Var2.getConnectionsManager().sendRequest(tL_contacts_resolveUsername, new ui1((Object) cv1Var2, (Object) eq1Var, (Object) rm1Var, z, (byte) 1)), (byte) 9);
                    eq1Var.d();
                    break;
                }
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = (TLRPC.TL_inputGroupCallInviteMessage) obj2;
                a77 a77Var2 = (a77) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                cv1 cv1Var3 = ((mu1) obj7).a;
                ((id) obj4).dismiss();
                if (tLObject5 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                    cv1Var3.getMessagesController().j4(groupcall.users, false);
                    cv1Var3.getMessagesController().c4(groupcall.chats, false);
                    if (groupcall.participants.isEmpty()) {
                        cv1Var3.showDialog(new t13(cv1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = cv1Var3.getParentActivity();
                        i = ((e) cv1Var3).currentAccount;
                        yoc.g(parentActivity, i, tL_inputGroupCallInviteMessage, a77Var2.k.action.video, groupcall.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        cv1Var3.showDialog(new t13(cv1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        e31.b0(cv1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                a75 a75Var = (a75) obj7;
                u45 u45Var = (u45) obj6;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                v65 v65Var = (v65) obj2;
                c55 c55Var = (c55) obj;
                a75Var.getClass();
                try {
                    hl.d3(new nn0((Object) a75Var, (Object) v65Var, (Object) tonconnectsession, (Object) str6, (Object) bArr, (Object) a75.r(u45Var, tonconnectsession, str6, bArr, v65Var.a, v65Var.b, v65Var.d, null, a75Var.f.getCurrentTime()), (Object) c55Var, (Object) u45Var, (byte) 3));
                    break;
                } catch (Exception e6) {
                    hl.d3(new y55(c55Var, a75.h("prepare connect", e6), b4));
                    return;
                }
            case 9:
                a75 a75Var2 = (a75) obj7;
                v65 v65Var2 = (v65) obj6;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj5;
                x65 x65Var = (x65) obj2;
                byte[] bArr2 = x65Var.b;
                c55 c55Var2 = (c55) obj;
                if (a75Var2.c(v65Var2, tonconnectsession2, (String) obj4, (byte[]) obj3)) {
                    TL_wallet.tonConnectSubmitConnectResult tonconnectsubmitconnectresult = new TL_wallet.tonConnectSubmitConnectResult();
                    tonconnectsubmitconnectresult.session_id = tonconnectsession2.id;
                    tonconnectsubmitconnectresult.challenge_answer = bArr2;
                    tonconnectsubmitconnectresult.body = x65Var.c;
                    tonconnectsubmitconnectresult.trace_id = v65Var2.c;
                    a75Var2.f.sendRequestTyped(tonconnectsubmitconnectresult, new ic(b4), new p((Object) a75Var2, (Object) x65Var, (Object) c55Var2, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr2, (byte) 0);
                    c55Var2.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 10:
                a75 a75Var3 = (a75) obj7;
                u45 u45Var2 = (u45) obj6;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj5;
                String str7 = (String) obj4;
                byte[] bArr3 = (byte[]) obj3;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj2;
                c55 c55Var3 = (c55) obj;
                a75Var3.getClass();
                try {
                    hl.d3(new ib7((Object) a75Var3, str7, (Object) bArr3, (Object) c55Var3, (Object) tonconnectsession3, (Object) a75.t(u45Var2, tonconnectsession3, str7, bArr3, tonconnectnexteventid.event_id), (byte) 12));
                    break;
                } catch (Exception e7) {
                    c55Var3.a(a75.h("prepare disconnect", e7));
                    return;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                n75 n75Var = (n75) obj5;
                fn7 fn7Var = n75Var.a;
                l75 l75Var = n75Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    e31.c0(str8);
                    n75Var.d = false;
                    if (!n75Var.f) {
                        n75Var.f = true;
                        l75Var.a();
                    }
                    if (!n75Var.e) {
                        fn7Var.dismiss();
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
                    n75Var.d = false;
                    if (!n75Var.f) {
                        n75Var.f = true;
                        l75Var.d(tL_widgetQueryTypeSignData);
                    }
                    if (!n75Var.e) {
                        fn7Var.dismiss();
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
                ((id) obj4).dismiss();
                if (tL_error7 == null) {
                    ak6 ak6Var = new ak6();
                    ak6Var.H = str10;
                    ak6Var.I = bundle;
                    ak6Var.J = (TLRPC.TL_auth_sentCode) tLObject6;
                    ak6Var.G = (byte) 1;
                    launchActivity.t0(ak6Var);
                    break;
                } else {
                    jj.c0(launchActivity.P, tL_error7, launchActivity.N().getLastFragment(), sendconfirmphonecode, new Object[0]);
                    break;
                }
            case 13:
                jj6 jj6Var = (jj6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                h85 h85Var = (h85) obj;
                if (((gi0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                            TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                            tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON2;
                            tL_dataJSON2.data = purchase.a;
                            tL_inputStorePaymentAuthCode.restore = true;
                            tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentAuthCode;
                            jj6Var.w.getConnectionsManager().sendRequest(tL_payments_assignPlayMarketTransaction, new in0((Object) jj6Var, (Object) tL_inputStorePaymentAuthCode, (Object) purchase, (Object) tL_payments_canPurchaseStore, (Object) h85Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                h85Var.run();
                break;
            case 14:
                zj6 zj6Var = (zj6) obj7;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                TLObject tLObject7 = (TLObject) obj6;
                Bundle bundle2 = (Bundle) obj5;
                String str13 = (String) obj4;
                cn3 cn3Var = (cn3) obj2;
                TLObject tLObject8 = (TLObject) obj;
                ak6 ak6Var2 = zj6Var.h0;
                zj6Var.N = false;
                if (tL_error8 != null) {
                    String str14 = tL_error8.text;
                    if (str14 != null) {
                        if (str14.contains("SESSION_PASSWORD_NEEDED")) {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i3 = ((e) ak6Var2).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(getpassword, new yw3(zj6Var, str13, (byte) 23), 10);
                        } else if (tL_error8.text.contains("PHONE_NUMBER_INVALID")) {
                            ak6.z1(ak6Var2, str13, cn3Var, false);
                        } else if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131750639, "FloodWait"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131747005, "PhoneNumberFlood"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_BANNED")) {
                            ak6.z1(ak6Var2, str13, cn3Var, true);
                        } else if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131748929, null));
                        } else if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                            ak6Var2.I1(0, true, null, true);
                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, "CodeExpired"));
                        } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131750639, "FloodWait"));
                        } else if (tL_error8.code != -1000) {
                            i2 = ((e) ak6Var2).currentAccount;
                            jj.c0(i2, tL_error8, ak6Var2, tLObject8, (String) cn3Var.c);
                        }
                    }
                } else if (tLObject7 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject7).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            ak6Var2.s0 = tL_help_termsOfService;
                        }
                        ak6Var2.I1(5, true, bundle2, false);
                    } else {
                        ak6Var2.B1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    ak6Var2.p1(bundle2, (TLRPC.auth_SentCode) tLObject7, true);
                }
                if (!ak6Var2.r0) {
                    ak6Var2.x1(false, true);
                    break;
                }
                break;
            case 15:
                qu6 qu6Var = (qu6) obj7;
                qu6Var.getMessagesController().j4((ArrayList) obj6, true);
                qu6Var.getMessagesController().c4((ArrayList) obj5, true);
                qu6Var.o1 = false;
                qu6Var.n1 = true;
                qu6Var.j1 = (ArrayList) obj4;
                qu6Var.k1 = (ArrayList) obj3;
                qu6Var.l1 = (ArrayList) obj2;
                qu6Var.m1 = (ArrayList) obj;
                qu6Var.o();
                qu6Var.getNotificationCenter().k(82, new Object[0]);
                qu6Var.getNotificationCenter().k(83, new Object[0]);
                qu6Var.getNotificationCenter().k(84, new Object[0]);
                qu6Var.getNotificationCenter().k(85, new Object[0]);
                if (Math.abs(qu6Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z2 = g11.a;
                    break;
                } else {
                    qu6Var.P0(false);
                    break;
                }
            case 16:
                TLObject tLObject9 = (TLObject) obj6;
                String str15 = (String) obj5;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) obj4;
                o38 o38Var = (o38) obj2;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj3;
                wn4 wn4Var = (wn4) obj;
                g48 g48Var = ((n38) obj7).p.d;
                if (tLObject9 != null) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject9;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str15);
                    hashMap.put("pattern", sentemailcode.email_pattern);
                    g48 g48Var2 = new g48(6, g48Var.E, g48Var.K, tL_secureRequiredType, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
                    i4 = ((e) g48Var).currentAccount;
                    ((e) g48Var2).currentAccount = i4;
                    g48Var2.U0 = sentemailcode.length;
                    g48Var2.f1 = g48Var.f1;
                    g48Var2.d1 = g48Var.d1;
                    g48Var2.C1 = o38Var;
                    g48Var.presentFragment(g48Var2, true);
                    break;
                } else {
                    g48Var.O1(xd6.M0(2131747294, null), tL_error9.text);
                    if (wn4Var != null) {
                        wn4Var.Z(tL_error9.text, str15);
                        break;
                    }
                }
                break;
            case 17:
                a();
                break;
            case 18:
                ((boolean[]) obj6)[0] = true;
                ((e1b) obj7).Z((String) obj5, (TLRPC.ChatInvite) obj4, new iza((boolean[]) obj3, (ggc) obj2, (ngc) obj));
                break;
            case 19:
                e1b e1bVar = (e1b) obj7;
                List list2 = (List) obj6;
                ax4 ax4Var = (ax4) obj5;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj4;
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) obj3;
                gi0 gi0Var = (gi0) obj2;
                Activity activity2 = (Activity) obj;
                if (list2.isEmpty()) {
                    hl.d3(new sza(ax4Var, b4));
                    break;
                } else {
                    ls8 ls8Var = (ls8) list2.get(0);
                    is8 a = ls8Var.a();
                    if (a == null) {
                        hl.d3(new sza(ax4Var, b3));
                        break;
                    } else {
                        tL_inputStorePaymentStarsGift.currency = a.c;
                        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, di0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentStarsGift;
                        ConnectionsManager.getInstance(e1bVar.a).sendRequest(tL_payments_canPurchaseStore2, new mn0(ls8Var, gi0Var, (ggc) ax4Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list2, (byte) 4));
                        break;
                    }
                }
            case 20:
                e1b e1bVar2 = (e1b) obj7;
                TLObject tLObject10 = (TLObject) obj6;
                a77 a77Var3 = (a77) obj5;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj4;
                ngc ngcVar3 = (ngc) obj2;
                e31 e31Var = (e31) obj;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj3;
                if (tLObject10 instanceof TLRPC.TL_payments_paymentFormStars) {
                    e1bVar2.Y(a77Var3, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject10, ngcVar3);
                    break;
                } else {
                    ngcVar3.a(Boolean.FALSE);
                    e31Var.Q(R.raw.error, 36, xd6.a0(null, null, 2131743525, tL_error10 != null ? tL_error10.text : "FAILED_GETTING_FORM")).j();
                    break;
                }
            case 21:
                y3b y3bVar = (y3b) obj7;
                qb6[] qb6VarArr = (qb6[]) obj6;
                int[] iArr2 = (int[]) obj5;
                RectF rectF = (RectF) obj4;
                View view = (View) obj3;
                l89 l89Var = (l89) obj2;
                i89 i89Var = (i89) obj;
                if (y3bVar.n1) {
                    qb6 qb6Var = qb6VarArr[0];
                    if (qb6Var == null) {
                        qb6Var = y3bVar.J1.c(y3bVar.K1);
                        qb6VarArr[0] = qb6Var;
                    }
                    if (qb6Var != null) {
                        qb6Var.setDrawStar(false);
                        qb6Var.getLocationInWindow(iArr2);
                        TextView textView = qb6Var.F;
                        gn2[] gn2VarArr = qb6Var.H;
                        if (gn2VarArr[0] != null && textView.getLayout() != null) {
                            float x = textView.getX() + textView.getPaddingLeft() + gn2VarArr[0].r;
                            float y = textView.getY() + textView.getPaddingTop() + gn2VarArr[0].s;
                            rectF.set(x, y, r1.c.getBounds().width() + x, gn2VarArr[0].c.getBounds().height() + y);
                        }
                        rectF.offset(iArr2[0], iArr2[1]);
                        break;
                    }
                } else {
                    view.getLocationInWindow(iArr2);
                    rectF.set(hl.M(4.0f) + iArr2[0] + l89Var.b + i89Var.w, ((i89Var.A - hl.M(22.0f)) / 2.0f) + iArr2[1] + l89Var.c + i89Var.x, hl.M(26.0f) + iArr2[0] + l89Var.b + i89Var.w, ((hl.M(22.0f) + i89Var.A) / 2.0f) + iArr2[1] + l89Var.c + i89Var.x);
                    break;
                }
                break;
            default:
                y8c y8cVar = (y8c) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                y8cVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = p7c.M0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                y8cVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                y8cVar.K.remove((w8c) obj2);
                ((jt) obj).run();
                break;
        }
    }

    public /* synthetic */ bd7(hq7 hq7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = hq7Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = obj;
        this.c = obj2;
        this.e = obj3;
        this.n = obj4;
    }

    public /* synthetic */ bd7(mu1 mu1Var, id idVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, a77 a77Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = mu1Var;
        this.c = idVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = a77Var;
        this.d = tL_error;
    }

    public /* synthetic */ bd7(e1b e1bVar, TLObject tLObject, a77 a77Var, TLRPC.InputInvoice inputInvoice, ngc ngcVar, e31 e31Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 20;
        this.b = e1bVar;
        this.f = tLObject;
        this.h = a77Var;
        this.c = inputInvoice;
        this.e = ngcVar;
        this.n = e31Var;
        this.d = tL_error;
    }

    public /* synthetic */ bd7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ bd7(TLRPC.TL_error tL_error, ngc ngcVar, TLObject tLObject, ef7 ef7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, ngc ngcVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = ngcVar;
        this.h = tLObject;
        this.b = ef7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = ngcVar2;
    }

    public /* synthetic */ bd7(LaunchActivity launchActivity, id idVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TL_account.sendConfirmPhoneCode sendconfirmphonecode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = idVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = sendconfirmphonecode;
    }
}
