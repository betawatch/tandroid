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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ rg7(d88 d88Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, e88 e88Var, TLRPC.TL_error tL_error, kt4 kt4Var) {
        this.a = (byte) 16;
        this.b = d88Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = e88Var;
        this.d = tL_error;
        this.n = kt4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a() {
        boolean z;
        TLRPC.TL_messages_sendEncryptedFile tL_messages_sendEncryptedFile;
        t5a t5aVar = (t5a) this.b;
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.f;
        TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) this.h;
        TLRPC.Message message = (TLRPC.Message) this.c;
        TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.d;
        pa7 pa7Var = (pa7) this.e;
        String str = (String) this.n;
        try {
            TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
            int i = encryptedChat.layer;
            Typeface typeface = bm.a;
            tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i & 65535), Math.max(46, bm.Y0(encryptedChat.layer)));
            tL_decryptedMessageLayer.message = decryptedMessage;
            byte[] bArr = new byte[15];
            tL_decryptedMessageLayer.random_bytes = bArr;
            SecureRandom secureRandom = Utilities.b;
            secureRandom.nextBytes(bArr);
            int i2 = encryptedChat.seq_in;
            if (i2 == 0) {
                try {
                    if (encryptedChat.seq_out == 0) {
                        if (encryptedChat.admin_id == t5aVar.getUserConfig().e()) {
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
                    mf4.g(e, z);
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
                    i5 = t5aVar.getConnectionsManager().getCurrentTime();
                    encryptedChat.key_create_date = i5;
                }
                short s = (short) (encryptedChat.key_use_count_out + 1);
                encryptedChat.key_use_count_out = s;
                if ((s >= 100 || i5 < t5aVar.getConnectionsManager().getCurrentTime() - 604800) && encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                    t5aVar.o(encryptedChat);
                }
                ml7 messagesStorage = t5aVar.getMessagesStorage();
                messagesStorage.a.b(new ox6((Object) messagesStorage, (Object) encryptedChat, z2, (byte) 5));
                message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                ml7 messagesStorage2 = t5aVar.getMessagesStorage();
                messagesStorage2.a.b(new hn2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
            } else {
                tL_decryptedMessageLayer.in_seq_no = i3;
                tL_decryptedMessageLayer.out_seq_no = message.seq_out;
            }
            if (o21.a) {
                mf4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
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
            boolean z3 = encryptedChat.admin_id != t5aVar.getUserConfig().e();
            byte[] bArr4 = encryptedChat.auth_key;
            int i6 = z3 ? 8 : 0;
            ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
            System.arraycopy(Utilities.p(bArr4, 88 + i6, byteBuffer, 0, byteBuffer.limit()), 8, bArr3, 0, 16);
            nativeByteBuffer.reuse();
            kt4 A = kt4.A(2, z3, encryptedChat.auth_key, bArr3);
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
            t5aVar.getConnectionsManager().sendRequest(tL_messages_sendEncryptedFile, new qo0(t5aVar, decryptedMessage, encryptedChat, message, pa7Var, str), 64);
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
        pgb m;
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
                xi7 xi7Var = (xi7) obj7;
                Context context = (Context) obj5;
                de deVar = (de) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                ((gl7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                    dk.c0(xi7Var.currentAccount, tL_error, eVar, tL_messages_migrateChat, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                xi7 xi7Var2 = (xi7) obj7;
                Activity activity = (Activity) obj5;
                de deVar2 = (de) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                xi7Var2.getClass();
                ((dl7) obj6).g(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        deVar2.dismiss();
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                    }
                    dk.c0(xi7Var2.currentAccount, tL_error2, eVar2, tL_channels_convertToGigagroup, Boolean.FALSE);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                bp0 bp0Var = (bp0) obj6;
                TLObject tLObject = (TLObject) obj5;
                xi7 xi7Var3 = (xi7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar3 = (e) obj2;
                bp0 bp0Var2 = (bp0) obj;
                if (tL_error3 != null) {
                    bp0Var.a(tL_error3);
                    break;
                } else {
                    if (tLObject instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                        paymentForm.invoice.recurring = true;
                        xi7Var3.k4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoicePremiumGiftCode, eVar3);
                    } else {
                        pVar = tLObject instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject) : null;
                    }
                    if (pVar != null) {
                        pVar.a1 = new o(bp0Var2, bp0Var, b2);
                        LaunchActivity.Q().showAsSheet(pVar, new jh0());
                        break;
                    } else {
                        bp0Var.a(null);
                        break;
                    }
                }
            case 3:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                glc glcVar = (glc) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                xi7 xi7Var4 = (xi7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode2 = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar4 = (e) obj2;
                glc glcVar2 = (glc) obj;
                if (tL_error4 != null) {
                    glcVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                        paymentForm2.invoice.recurring = true;
                        xi7Var4.k4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoicePremiumGiftCode2, eVar4);
                    } else {
                        pVar2 = tLObject2 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject2) : null;
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new o(glcVar2, glcVar, (byte) 22);
                        LaunchActivity.Q().showAsSheet(pVar2, new jh0());
                        break;
                    } else {
                        glcVar.a(null);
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
                    File w = pgb.w(njc.t0, "jpg");
                    fn fnVar = new fn(file, true, 0L, 0, null, null, null, 0L, njc.t0, true, a1, a12, null, 0, true);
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
                            mf4.g(e, true);
                            w = null;
                            m = pgb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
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
                            mf4.g(e, true);
                            w = null;
                            m = pgb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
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
                    m = pgb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                    m.k0 = i5;
                    m.l0 = i6;
                    m.z();
                } else {
                    m = pgb.m(file, ((Integer) bm.M0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && njc.h(zw0Var.N).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        enc encVar = new enc();
                        encVar.a = (byte) 7;
                        encVar.b = (byte) -1;
                        encVar.l = -1;
                        zb6 zb6Var = new zb6();
                        encVar.a0 = zb6Var;
                        zb6Var.c = str2;
                        if (str3 != null) {
                            zb6Var.a |= 2;
                            zb6Var.b = str3;
                        }
                        m.T0.add(encVar);
                    }
                    gkb.D(zw0Var.a0, njc.t0).U(null, m);
                    deVar3.b(500L);
                    break;
                } else {
                    deVar3.b(500L);
                }
                break;
            case 5:
                kw1 kw1Var = (kw1) obj7;
                pa7 pa7Var = (pa7) obj5;
                vd2 vd2Var = (vd2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                j2a j2aVar = (j2a) obj;
                ((wz5) obj6).G0 = true;
                if (!TextUtils.isEmpty(pa7Var.z)) {
                    str4 = vd2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(pa7Var.v)) {
                    str4 = vd2Var.getMessageObject().v.toString();
                }
                bm.G(kw1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                j2aVar.dismiss();
                break;
            case 6:
                kw1 kw1Var2 = (kw1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                bo1 bo1Var = (bo1) obj4;
                String str5 = (String) obj2;
                or1 or1Var = (or1) obj;
                boolean z = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && (tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    bo1Var.a(tLObject3, Boolean.valueOf(z));
                    break;
                } else {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str5;
                    or1Var.b = new hn1(kw1Var2, kw1Var2.getConnectionsManager().sendRequest(tL_contacts_resolveUsername, new ek1((Object) kw1Var2, (Object) or1Var, (Object) bo1Var, z, (byte) 1)), (byte) 9);
                    or1Var.d();
                    break;
                }
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = (TLRPC.TL_inputGroupCallInviteMessage) obj2;
                pa7 pa7Var2 = (pa7) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                kw1 kw1Var3 = ((uv1) obj7).a;
                ((de) obj4).dismiss();
                if (tLObject5 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                    kw1Var3.getMessagesController().k4(groupcall.users, false);
                    kw1Var3.getMessagesController().d4(groupcall.chats, false);
                    if (groupcall.participants.isEmpty()) {
                        kw1Var3.showDialog(new r33(kw1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = kw1Var3.getParentActivity();
                        i = ((e) kw1Var3).currentAccount;
                        ptc.g(parentActivity, i, tL_inputGroupCallInviteMessage, pa7Var2.k.action.video, groupcall.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        kw1Var3.showDialog(new r33(kw1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        m41.b0(kw1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                ma5 ma5Var = (ma5) obj7;
                h85 h85Var = (h85) obj6;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                ha5 ha5Var = (ha5) obj2;
                u75 u75Var = (u75) obj;
                ma5Var.getClass();
                try {
                    bm.f3(new vo0((Object) ma5Var, (Object) ha5Var, (Object) tonconnectsession, (Object) str6, (Object) bArr, (Object) ma5.r(h85Var, tonconnectsession, str6, bArr, ha5Var.a, ha5Var.b, ha5Var.d, null, ma5Var.f.getCurrentTime()), (Object) u75Var, (Object) h85Var, (byte) 3));
                    break;
                } catch (Exception e6) {
                    bm.f3(new k95(u75Var, ma5.h("prepare connect", e6), b4));
                    return;
                }
            case 9:
                ma5 ma5Var2 = (ma5) obj7;
                ha5 ha5Var2 = (ha5) obj6;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj5;
                ja5 ja5Var = (ja5) obj2;
                byte[] bArr2 = ja5Var.b;
                u75 u75Var2 = (u75) obj;
                if (ma5Var2.c(ha5Var2, tonconnectsession2, (String) obj4, (byte[]) obj3)) {
                    TL_wallet.tonConnectSubmitConnectResult tonconnectsubmitconnectresult = new TL_wallet.tonConnectSubmitConnectResult();
                    tonconnectsubmitconnectresult.session_id = tonconnectsession2.id;
                    tonconnectsubmitconnectresult.challenge_answer = bArr2;
                    tonconnectsubmitconnectresult.body = ja5Var.c;
                    tonconnectsubmitconnectresult.trace_id = ha5Var2.c;
                    ma5Var2.f.sendRequestTyped(tonconnectsubmitconnectresult, new tc(b4), new p((Object) ma5Var2, (Object) ja5Var, (Object) u75Var2, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr2, (byte) 0);
                    u75Var2.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 10:
                ma5 ma5Var3 = (ma5) obj7;
                h85 h85Var2 = (h85) obj6;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj5;
                String str7 = (String) obj4;
                byte[] bArr3 = (byte[]) obj3;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj2;
                u75 u75Var3 = (u75) obj;
                ma5Var3.getClass();
                try {
                    bm.f3(new lf7((Object) ma5Var3, str7, (Object) bArr3, (Object) u75Var3, (Object) tonconnectsession3, (Object) ma5.t(h85Var2, tonconnectsession3, str7, bArr3, tonconnectnexteventid.event_id), (byte) 12));
                    break;
                } catch (Exception e7) {
                    u75Var3.a(ma5.h("prepare disconnect", e7));
                    return;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                za5 za5Var = (za5) obj5;
                uq7 uq7Var = za5Var.a;
                xa5 xa5Var = za5Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    m41.c0(str8);
                    za5Var.d = false;
                    if (!za5Var.f) {
                        za5Var.f = true;
                        xa5Var.a();
                    }
                    if (!za5Var.e) {
                        uq7Var.dismiss();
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
                    za5Var.d = false;
                    if (!za5Var.f) {
                        za5Var.f = true;
                        xa5Var.d(tL_widgetQueryTypeSignData);
                    }
                    if (!za5Var.e) {
                        uq7Var.dismiss();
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
                ((de) obj4).dismiss();
                if (tL_error7 == null) {
                    nn6 nn6Var = new nn6();
                    nn6Var.H = str10;
                    nn6Var.I = bundle;
                    nn6Var.J = (TLRPC.TL_auth_sentCode) tLObject6;
                    nn6Var.G = (byte) 1;
                    launchActivity.t0(nn6Var);
                    break;
                } else {
                    dk.c0(launchActivity.P, tL_error7, launchActivity.N().getLastFragment(), sendconfirmphonecode, new Object[0]);
                    break;
                }
            case 13:
                wm6 wm6Var = (wm6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                tb5 tb5Var = (tb5) obj;
                if (((pj0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                            TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                            tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON2;
                            tL_dataJSON2.data = purchase.a;
                            tL_inputStorePaymentAuthCode.restore = true;
                            tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentAuthCode;
                            wm6Var.w.getConnectionsManager().sendRequest(tL_payments_assignPlayMarketTransaction, new qo0((Object) wm6Var, (Object) tL_inputStorePaymentAuthCode, (Object) purchase, (Object) tL_payments_canPurchaseStore, (Object) tb5Var, (byte) 7), 74);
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
                xo3 xo3Var = (xo3) obj2;
                TLObject tLObject8 = (TLObject) obj;
                nn6 nn6Var2 = mn6Var.h0;
                mn6Var.N = false;
                if (tL_error8 != null) {
                    String str14 = tL_error8.text;
                    if (str14 != null) {
                        if (str14.contains("SESSION_PASSWORD_NEEDED")) {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i3 = ((e) nn6Var2).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(getpassword, new zy3(mn6Var, str13, (byte) 23), 10);
                        } else if (tL_error8.text.contains("PHONE_NUMBER_INVALID")) {
                            nn6.A1(nn6Var2, str13, xo3Var, false);
                        } else if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131750640, "FloodWait"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131746952, "PhoneNumberFlood"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_BANNED")) {
                            nn6.A1(nn6Var2, str13, xo3Var, true);
                        } else if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131748921, null));
                        } else if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                            nn6Var2.K1(0, true, null, true);
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, "CodeExpired"));
                        } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131750640, "FloodWait"));
                        } else if (tL_error8.code != -1000) {
                            i2 = ((e) nn6Var2).currentAccount;
                            dk.c0(i2, tL_error8, nn6Var2, tLObject8, (String) xo3Var.c);
                        }
                    }
                } else if (tLObject7 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject7).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            nn6Var2.u0 = tL_help_termsOfService;
                        }
                        nn6Var2.K1(5, true, bundle2, false);
                    } else {
                        nn6Var2.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    nn6Var2.q1(bundle2, (TLRPC.auth_SentCode) tLObject7, true);
                }
                if (!nn6Var2.t0) {
                    nn6Var2.y1(false, true);
                    break;
                }
                break;
            case 15:
                dy6 dy6Var = (dy6) obj7;
                dy6Var.getMessagesController().k4((ArrayList) obj6, true);
                dy6Var.getMessagesController().d4((ArrayList) obj5, true);
                dy6Var.o1 = false;
                dy6Var.n1 = true;
                dy6Var.j1 = (ArrayList) obj4;
                dy6Var.k1 = (ArrayList) obj3;
                dy6Var.l1 = (ArrayList) obj2;
                dy6Var.m1 = (ArrayList) obj;
                dy6Var.o();
                dy6Var.getNotificationCenter().k(84, new Object[0]);
                dy6Var.getNotificationCenter().k(85, new Object[0]);
                dy6Var.getNotificationCenter().k(86, new Object[0]);
                dy6Var.getNotificationCenter().k(87, new Object[0]);
                if (Math.abs(dy6Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z2 = o21.a;
                    break;
                } else {
                    dy6Var.P0(false);
                    break;
                }
            case 16:
                TLObject tLObject9 = (TLObject) obj6;
                String str15 = (String) obj5;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) obj4;
                e88 e88Var = (e88) obj2;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj3;
                kt4 kt4Var = (kt4) obj;
                w88 w88Var = ((d88) obj7).p.d;
                if (tLObject9 != null) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject9;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str15);
                    hashMap.put("pattern", sentemailcode.email_pattern);
                    w88 w88Var2 = new w88(6, w88Var.E, w88Var.K, tL_secureRequiredType, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
                    i4 = ((e) w88Var).currentAccount;
                    ((e) w88Var2).currentAccount = i4;
                    w88Var2.U0 = sentemailcode.length;
                    w88Var2.f1 = w88Var.f1;
                    w88Var2.d1 = w88Var.d1;
                    w88Var2.C1 = e88Var;
                    w88Var.presentFragment(w88Var2, true);
                    break;
                } else {
                    w88Var.P1(kh6.M0(2131747241, null), tL_error9.text);
                    if (kt4Var != null) {
                        kt4Var.G(tL_error9.text, str15);
                        break;
                    }
                }
                break;
            case 17:
                a();
                break;
            case 18:
                ((boolean[]) obj6)[0] = true;
                ((s5b) obj7).Z((String) obj5, (TLRPC.ChatInvite) obj4, new x3b((boolean[]) obj3, (zkc) obj2, (glc) obj));
                break;
            case 19:
                s5b s5bVar = (s5b) obj7;
                List list2 = (List) obj6;
                kz4 kz4Var = (kz4) obj5;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj4;
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) obj3;
                pj0 pj0Var = (pj0) obj2;
                Activity activity2 = (Activity) obj;
                if (list2.isEmpty()) {
                    bm.f3(new h4b(kz4Var, b4));
                    break;
                } else {
                    xw8 xw8Var = (xw8) list2.get(0);
                    uw8 a = xw8Var.a();
                    if (a == null) {
                        bm.f3(new h4b(kz4Var, b3));
                        break;
                    } else {
                        tL_inputStorePaymentStarsGift.currency = a.c;
                        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, lj0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentStarsGift;
                        ConnectionsManager.getInstance(s5bVar.a).sendRequest(tL_payments_canPurchaseStore2, new uo0(xw8Var, pj0Var, (zkc) kz4Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list2, (byte) 4));
                        break;
                    }
                }
            case 20:
                s5b s5bVar2 = (s5b) obj7;
                TLObject tLObject10 = (TLObject) obj6;
                pa7 pa7Var3 = (pa7) obj5;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj4;
                glc glcVar3 = (glc) obj2;
                m41 m41Var = (m41) obj;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj3;
                if (tLObject10 instanceof TLRPC.TL_payments_paymentFormStars) {
                    s5bVar2.Y(pa7Var3, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject10, glcVar3);
                    break;
                } else {
                    glcVar3.a(Boolean.FALSE);
                    m41Var.Q(R.raw.error, 36, kh6.a0(null, null, 2131743466, tL_error10 != null ? tL_error10.text : "FAILED_GETTING_FORM")).j();
                    break;
                }
            case 21:
                p8b p8bVar = (p8b) obj7;
                df6[] df6VarArr = (df6[]) obj6;
                int[] iArr2 = (int[]) obj5;
                RectF rectF = (RectF) obj4;
                View view = (View) obj3;
                cd9 cd9Var = (cd9) obj2;
                zc9 zc9Var = (zc9) obj;
                if (p8bVar.j1) {
                    df6 df6Var = df6VarArr[0];
                    if (df6Var == null) {
                        df6Var = p8bVar.F1.c(p8bVar.G1);
                        df6VarArr[0] = df6Var;
                    }
                    if (df6Var != null) {
                        df6Var.setDrawStar(false);
                        df6Var.getLocationInWindow(iArr2);
                        TextView textView = df6Var.F;
                        wo2[] wo2VarArr = df6Var.H;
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
                    rectF.set(bm.M(4.0f) + iArr2[0] + cd9Var.b + zc9Var.w, ((zc9Var.A - bm.M(22.0f)) / 2.0f) + iArr2[1] + cd9Var.c + zc9Var.x, bm.M(26.0f) + iArr2[0] + cd9Var.b + zc9Var.w, ((bm.M(22.0f) + zc9Var.A) / 2.0f) + iArr2[1] + cd9Var.c + zc9Var.x);
                    break;
                }
                break;
            default:
                ndc ndcVar = (ndc) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                ndcVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = dcc.H0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                ndcVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                ndcVar.L.remove((ldc) obj2);
                ((gu) obj).run();
                break;
        }
    }

    public /* synthetic */ rg7(zu7 zu7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = zu7Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = obj;
        this.c = obj2;
        this.e = obj3;
        this.n = obj4;
    }

    public /* synthetic */ rg7(uv1 uv1Var, de deVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, pa7 pa7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = uv1Var;
        this.c = deVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = pa7Var;
        this.d = tL_error;
    }

    public /* synthetic */ rg7(s5b s5bVar, TLObject tLObject, pa7 pa7Var, TLRPC.InputInvoice inputInvoice, glc glcVar, m41 m41Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 20;
        this.b = s5bVar;
        this.f = tLObject;
        this.h = pa7Var;
        this.c = inputInvoice;
        this.e = glcVar;
        this.n = m41Var;
        this.d = tL_error;
    }

    public /* synthetic */ rg7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ rg7(TLRPC.TL_error tL_error, glc glcVar, TLObject tLObject, xi7 xi7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, glc glcVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = glcVar;
        this.h = tLObject;
        this.b = xi7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = glcVar2;
    }

    public /* synthetic */ rg7(LaunchActivity launchActivity, de deVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TL_account.sendConfirmPhoneCode sendconfirmphonecode) {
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
