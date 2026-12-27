// default package

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import com.android.billingclient.api.Purchase;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dq0(uea ueaVar, TLRPC.DecryptedMessage decryptedMessage, TLRPC.EncryptedChat encryptedChat, TLRPC.Message message, hh7 hh7Var, String str) {
        this.a = (byte) 14;
        this.e = ueaVar;
        this.b = decryptedMessage;
        this.c = encryptedChat;
        this.d = message;
        this.f = hh7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24, types: [int] */
    /* JADX WARN: Type inference failed for: r5v42 */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.Document document;
        TLRPC.Photo photo;
        byte b = this.a;
        byte b2 = 22;
        String str = "";
        byte b3 = 4;
        final int i = 0;
        i = 0;
        final byte b4 = 1;
        Object obj = this.f;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                an.h3(new mn7(tL_error, (ege) obj5, tLObject, (wp7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (ege) obj, (byte) 2));
                break;
            case 1:
                an.h3(new mn7(tL_error, (ege) obj5, tLObject, (wp7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (ege) obj, (byte) 3));
                break;
            case 2:
                an.h3(new fl7((Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 5));
                break;
            case 3:
                an.h3(new fl7(obj5, obj4, obj3, (String) obj2, tLObject, obj, (byte) 7));
                break;
            case 4:
                an.h3(new mn7((qx1) obj5, tL_error, (TLObject) obj4, tLObject, (jp1) obj3, (String) obj2, (vs1) obj));
                break;
            case 5:
                an.h3(new mn7((ax1) obj5, (df) obj4, tLObject, (HashSet) obj3, (TLRPC.TL_inputGroupCallInviteMessage) obj2, (hh7) obj, tL_error));
                break;
            case 6:
                String str2 = LaunchActivity.I1;
                an.h3(new mn7((LaunchActivity) obj5, (df) obj4, tL_error, (String) obj3, (Bundle) obj2, tLObject, (usc) obj));
                break;
            case 7:
                fu6 fu6Var = (fu6) obj5;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj4;
                Purchase purchase = (Purchase) obj3;
                jbd jbdVar = (jbd) obj2;
                mi5 mi5Var = (mi5) obj;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        an.h3(new k46(mi5Var, b2));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList A0 = wp7.A0(updates, odc.class);
                    int size = A0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = A0.get(i2);
                        i2++;
                        an.h3(new pt6((Object) fu6Var, (Object) tL_inputStorePaymentAuthCode, obj6, (byte) 5));
                    }
                    fu6Var.w.getMessagesController().f4(updates, false);
                    vk0.h().d(purchase, jbdVar.purpose, null);
                    an.h3(new bu6(fu6Var, b3));
                    break;
                }
                break;
            case 8:
                an.h3(new fl7((Object) tL_error, obj5, obj4, obj3, obj2, obj, (byte) 22));
                break;
            case 9:
                final wp7 wp7Var = (wp7) obj4;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) obj5;
                final eqd eqdVar = (eqd) obj3;
                TLRPC.TL_inputThemeSettings tL_inputThemeSettings = (TLRPC.TL_inputThemeSettings) obj2;
                final dqd dqdVar = (dqd) obj;
                String l = tL_theme != null ? tL_theme.title : eqdVar.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf > 0) {
                    l = l.substring(0, lastIndexOf);
                }
                if (tLObject == null) {
                    an.h3(new pt6((Object) wp7Var, (Object) eqdVar, (Object) dqdVar, (byte) 24));
                    break;
                } else {
                    TLRPC.Document document2 = (TLRPC.Document) tLObject;
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_inputDocument.access_hash = document2.access_hash;
                    tL_inputDocument.id = document2.id;
                    tL_inputDocument.file_reference = document2.file_reference;
                    if (tL_theme != null && tL_theme.creator) {
                        ztc ztcVar = new ztc();
                        b4c b4cVar = new b4c();
                        b4cVar.id = tL_theme.id;
                        b4cVar.access_hash = tL_theme.access_hash;
                        ztcVar.theme = b4cVar;
                        ztcVar.slug = tL_theme.slug;
                        ztcVar.title = l;
                        ztcVar.document = tL_inputDocument;
                        if (tL_inputThemeSettings != null) {
                            ArrayList<TLRPC.TL_inputThemeSettings> arrayList = new ArrayList<>();
                            ztcVar.settings = arrayList;
                            arrayList.add(tL_inputThemeSettings);
                        }
                        ztcVar.format = "android";
                        wp7Var.getConnectionsManager().sendRequest(ztcVar, new RequestDelegate() { // from class: el7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b4) {
                                    case 0:
                                        final byte b5 = 0;
                                        final wp7 wp7Var2 = wp7Var;
                                        final eqd eqdVar2 = eqdVar;
                                        final dqd dqdVar2 = dqdVar;
                                        an.h3(new Runnable() { // from class: bn7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b5;
                                                dqd dqdVar3 = dqdVar2;
                                                eqd eqdVar3 = eqdVar2;
                                                TLObject tLObject3 = tLObject2;
                                                wp7 wp7Var3 = wp7Var2;
                                                switch (b6) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            wp7Var3.getNotificationCenter().k(q28.O2, eqdVar3, dqdVar3);
                                                            break;
                                                        } else {
                                                            fqd.I1(eqdVar3, dqdVar3, (TLRPC.TL_theme) tLObject3, wp7Var3.currentAccount, false);
                                                            wp7Var3.l2(eqdVar3, dqdVar3, eqdVar3 == fqd.J);
                                                            wp7Var3.getNotificationCenter().k(q28.N2, eqdVar3, dqdVar3);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            wp7Var3.getNotificationCenter().k(q28.O2, eqdVar3, dqdVar3);
                                                            break;
                                                        } else {
                                                            fqd.I1(eqdVar3, dqdVar3, (TLRPC.TL_theme) tLObject3, wp7Var3.currentAccount, false);
                                                            wp7Var3.getNotificationCenter().k(q28.N2, eqdVar3, dqdVar3);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b6 = 1;
                                        final wp7 wp7Var3 = wp7Var;
                                        final eqd eqdVar3 = eqdVar;
                                        final dqd dqdVar3 = dqdVar;
                                        an.h3(new Runnable() { // from class: bn7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b62 = b6;
                                                dqd dqdVar32 = dqdVar3;
                                                eqd eqdVar32 = eqdVar3;
                                                TLObject tLObject3 = tLObject2;
                                                wp7 wp7Var32 = wp7Var3;
                                                switch (b62) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            wp7Var32.getNotificationCenter().k(q28.O2, eqdVar32, dqdVar32);
                                                            break;
                                                        } else {
                                                            fqd.I1(eqdVar32, dqdVar32, (TLRPC.TL_theme) tLObject3, wp7Var32.currentAccount, false);
                                                            wp7Var32.l2(eqdVar32, dqdVar32, eqdVar32 == fqd.J);
                                                            wp7Var32.getNotificationCenter().k(q28.N2, eqdVar32, dqdVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            wp7Var32.getNotificationCenter().k(q28.O2, eqdVar32, dqdVar32);
                                                            break;
                                                        } else {
                                                            fqd.I1(eqdVar32, dqdVar32, (TLRPC.TL_theme) tLObject3, wp7Var32.currentAccount, false);
                                                            wp7Var32.getNotificationCenter().k(q28.N2, eqdVar32, dqdVar32);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        jqc jqcVar = new jqc();
                        jqcVar.document = tL_inputDocument;
                        if (tL_theme != null && !TextUtils.isEmpty(tL_theme.slug)) {
                            str = tL_theme.slug;
                        }
                        jqcVar.slug = str;
                        jqcVar.title = l;
                        if (tL_inputThemeSettings != null) {
                            ArrayList<TLRPC.TL_inputThemeSettings> arrayList2 = new ArrayList<>();
                            jqcVar.settings = arrayList2;
                            arrayList2.add(tL_inputThemeSettings);
                        }
                        wp7Var.getConnectionsManager().sendRequest(jqcVar, new RequestDelegate() { // from class: el7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (i) {
                                    case 0:
                                        final byte b5 = 0;
                                        final wp7 wp7Var2 = wp7Var;
                                        final eqd eqdVar2 = eqdVar;
                                        final dqd dqdVar2 = dqdVar;
                                        an.h3(new Runnable() { // from class: bn7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b62 = b5;
                                                dqd dqdVar32 = dqdVar2;
                                                eqd eqdVar32 = eqdVar2;
                                                TLObject tLObject3 = tLObject2;
                                                wp7 wp7Var32 = wp7Var2;
                                                switch (b62) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            wp7Var32.getNotificationCenter().k(q28.O2, eqdVar32, dqdVar32);
                                                            break;
                                                        } else {
                                                            fqd.I1(eqdVar32, dqdVar32, (TLRPC.TL_theme) tLObject3, wp7Var32.currentAccount, false);
                                                            wp7Var32.l2(eqdVar32, dqdVar32, eqdVar32 == fqd.J);
                                                            wp7Var32.getNotificationCenter().k(q28.N2, eqdVar32, dqdVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            wp7Var32.getNotificationCenter().k(q28.O2, eqdVar32, dqdVar32);
                                                            break;
                                                        } else {
                                                            fqd.I1(eqdVar32, dqdVar32, (TLRPC.TL_theme) tLObject3, wp7Var32.currentAccount, false);
                                                            wp7Var32.getNotificationCenter().k(q28.N2, eqdVar32, dqdVar32);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b6 = 1;
                                        final wp7 wp7Var3 = wp7Var;
                                        final eqd eqdVar3 = eqdVar;
                                        final dqd dqdVar3 = dqdVar;
                                        an.h3(new Runnable() { // from class: bn7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b62 = b6;
                                                dqd dqdVar32 = dqdVar3;
                                                eqd eqdVar32 = eqdVar3;
                                                TLObject tLObject3 = tLObject2;
                                                wp7 wp7Var32 = wp7Var3;
                                                switch (b62) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            wp7Var32.getNotificationCenter().k(q28.O2, eqdVar32, dqdVar32);
                                                            break;
                                                        } else {
                                                            fqd.I1(eqdVar32, dqdVar32, (TLRPC.TL_theme) tLObject3, wp7Var32.currentAccount, false);
                                                            wp7Var32.l2(eqdVar32, dqdVar32, eqdVar32 == fqd.J);
                                                            wp7Var32.getNotificationCenter().k(q28.N2, eqdVar32, dqdVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            wp7Var32.getNotificationCenter().k(q28.O2, eqdVar32, dqdVar32);
                                                            break;
                                                        } else {
                                                            fqd.I1(eqdVar32, dqdVar32, (TLRPC.TL_theme) tLObject3, wp7Var32.currentAccount, false);
                                                            wp7Var32.getNotificationCenter().k(q28.N2, eqdVar32, dqdVar32);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
                break;
            case 10:
                wp7 wp7Var2 = (wp7) obj4;
                df dfVar = (df) obj5;
                ws1 ws1Var = (ws1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    an.h3(new fl7((Object) wp7Var2, (Object) dfVar, (Object) ws1Var, (Object) tLObject, (Object) eVar, (Object) bundle, (byte) 23));
                    break;
                }
                break;
            case 11:
                an.h3(new fl7(obj5, obj4, obj3, (String) obj2, tLObject, obj, (byte) 25));
                break;
            case 12:
                an.h3(new mn7((xf8) obj5, tLObject, (String) obj4, (w6c) obj3, (yf8) obj2, tL_error, (ts4) obj));
                break;
            case 13:
                uea ueaVar = (uea) obj5;
                Activity activity = (Activity) obj4;
                df dfVar2 = (df) obj3;
                byte[] bArr = (byte[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tL_error != null) {
                    ueaVar.f.clear();
                    an.h3(new qea(ueaVar, activity, dfVar2, b4));
                    break;
                } else {
                    an.h3(new gaa(ueaVar, activity, dfVar2, tLObject, bArr, user, (byte) 2));
                    break;
                }
            case 14:
                uea ueaVar2 = (uea) obj5;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj4;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj3;
                TLRPC.Message message = (TLRPC.Message) obj2;
                hh7 hh7Var = (hh7) obj;
                if (tL_error == null && (decryptedMessage.action instanceof TLRPC.TL_decryptedMessageActionNotifyLayer)) {
                    TLRPC.EncryptedChat c1 = ueaVar2.getMessagesController().c1(Integer.valueOf(encryptedChat.id));
                    TLRPC.EncryptedChat encryptedChat2 = c1 == null ? encryptedChat : c1;
                    byte[] bArr2 = encryptedChat2.key_hash;
                    if (bArr2 == null) {
                        byte[] bArr3 = encryptedChat2.auth_key;
                        Typeface typeface = an.a;
                        byte[] bArr4 = new byte[16];
                        System.arraycopy(Utilities.n(bArr3), 0, bArr4, 0, 16);
                        encryptedChat2.key_hash = bArr4;
                        bArr2 = bArr4;
                    }
                    if (bArr2.length == 16) {
                        try {
                            byte[] o = Utilities.o(r0.length, encryptedChat.auth_key);
                            byte[] bArr5 = new byte[36];
                            System.arraycopy(encryptedChat.key_hash, 0, bArr5, 0, 16);
                            System.arraycopy(o, 0, bArr5, 16, 20);
                            encryptedChat2.key_hash = bArr5;
                            ueaVar2.getMessagesStorage().b2(encryptedChat2);
                        } catch (Throwable th) {
                            lk4.g(th, true);
                        }
                    }
                    ueaVar2.a.remove(Integer.valueOf(encryptedChat2.id));
                    int i3 = encryptedChat2.layer;
                    Typeface typeface2 = an.a;
                    encryptedChat2.layer = (i3 & (-65536)) | q28.g2;
                    ms7 messagesStorage = ueaVar2.getMessagesStorage();
                    messagesStorage.a.b(new kq7(messagesStorage, encryptedChat2, (byte) 2));
                }
                if (tL_error != null) {
                    ueaVar2.getMessagesStorage().R0(0, message);
                    an.h3(new wz9(ueaVar2, message, b2));
                    break;
                } else {
                    String str3 = message.attachPath;
                    bmc bmcVar = (bmc) tLObject;
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
                        TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
                        if ((decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) || (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                            message.date = bmcVar.date;
                        }
                    }
                    if (hh7Var != null) {
                        TLRPC.EncryptedFile encryptedFile = bmcVar.file;
                        if (encryptedFile instanceof TLRPC.TL_encryptedFile) {
                            TLRPC.Message message2 = hh7Var.k;
                            TLRPC.MessageMedia messageMedia = message2.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (photo = messageMedia.photo) != null) {
                                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) w50.g(1, photo.sizes);
                                String str4 = photoSize.location.volume_id + "_" + photoSize.location.local_id;
                                TLRPC.TL_fileEncryptedLocation tL_fileEncryptedLocation = new TLRPC.TL_fileEncryptedLocation();
                                photoSize.location = tL_fileEncryptedLocation;
                                TLRPC.DecryptedMessageMedia decryptedMessageMedia = decryptedMessage.media;
                                tL_fileEncryptedLocation.key = decryptedMessageMedia.key;
                                tL_fileEncryptedLocation.iv = decryptedMessageMedia.iv;
                                tL_fileEncryptedLocation.dc_id = encryptedFile.dc_id;
                                tL_fileEncryptedLocation.volume_id = encryptedFile.id;
                                tL_fileEncryptedLocation.secret = encryptedFile.access_hash;
                                tL_fileEncryptedLocation.local_id = encryptedFile.key_fingerprint;
                                String str5 = photoSize.location.volume_id + "_" + photoSize.location.local_id;
                                File file = new File(gk4.B(4), str4.concat(".jpg"));
                                ueaVar2.getFileLoader().getClass();
                                file.renameTo(gk4.L(photoSize));
                                lz5.z().O(str4, str5, mz5.i(photoSize, message2.media.photo), true);
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(message2);
                                ueaVar2.getMessagesStorage().o1(arrayList3, false, true, false, 0, false, 0, 0L);
                            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = messageMedia.document) != null) {
                                messageMedia.document = new TLRPC.TL_documentEncrypted();
                                TLRPC.Document document3 = message2.media.document;
                                document3.id = encryptedFile.id;
                                document3.access_hash = encryptedFile.access_hash;
                                document3.date = document.date;
                                document3.attributes = document.attributes;
                                document3.mime_type = document.mime_type;
                                document3.size = encryptedFile.size;
                                TLRPC.DecryptedMessageMedia decryptedMessageMedia2 = decryptedMessage.media;
                                document3.key = decryptedMessageMedia2.key;
                                document3.iv = decryptedMessageMedia2.iv;
                                ArrayList<TLRPC.PhotoSize> arrayList4 = document.thumbs;
                                document3.thumbs = arrayList4;
                                document3.dc_id = encryptedFile.dc_id;
                                if (arrayList4.isEmpty()) {
                                    TLRPC.TL_photoSizeEmpty tL_photoSizeEmpty = new TLRPC.TL_photoSizeEmpty();
                                    tL_photoSizeEmpty.type = "s";
                                    message2.media.document.thumbs.add(tL_photoSizeEmpty);
                                }
                                String str6 = message2.attachPath;
                                if (str6 != null && str6.startsWith(gk4.B(4).getAbsolutePath())) {
                                    File file2 = new File(message2.attachPath);
                                    gk4 fileLoader = ueaVar2.getFileLoader();
                                    TLRPC.Document document4 = message2.media.document;
                                    fileLoader.getClass();
                                    if (file2.renameTo(gk4.L(document4))) {
                                        hh7Var.z0 = hh7Var.y0;
                                        hh7Var.y0 = false;
                                        message2.attachPath = "";
                                    }
                                }
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(message2);
                                ueaVar2.getMessagesStorage().o1(arrayList5, false, true, false, 0, false, 0, 0L);
                            }
                            i = hh7Var.s1();
                        }
                    }
                    ueaVar2.getMessagesStorage().a.b(new ug6((Object) ueaVar2, (Object) message, (Object) bmcVar, i, (byte) 27));
                    break;
                }
                break;
            case 15:
                an.h3(new gaa((fja) obj5, tL_error, (w2c) obj4, (TLRPC.User) obj3, (TwoStepVerificationActivity) obj2, (bxc) obj, (byte) 3));
                break;
            case 16:
                an.h3(new gaa((xoa) obj5, tLObject, (TLRPC.InputMedia) obj4, (joa) obj3, (String) obj2, (hh7) obj, (byte) 6));
                break;
            case 17:
                an.h3(new mn7((tfb) obj5, tLObject, (hh7) obj4, (TLRPC.InputInvoice) obj3, (ege) obj2, (w51) obj, tL_error));
                break;
            case 18:
                an.h3(new gaa((cnb) obj5, tLObject, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj, (byte) 14));
                break;
            default:
                an.h3(new gaa((int[]) obj5, tLObject, (wp7) obj4, (TLRPC.User[]) obj3, (j2f) obj2, (l82) obj, (byte) 19));
                break;
        }
    }

    public /* synthetic */ dq0(wp7 wp7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
    }

    public /* synthetic */ dq0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
