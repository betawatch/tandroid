// default package

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import com.android.billingclient.api.Purchase;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fo0(h3a h3aVar, TLRPC.DecryptedMessage decryptedMessage, TLRPC.EncryptedChat encryptedChat, TLRPC.Message message, t87 t87Var, String str) {
        this.a = (byte) 15;
        this.e = h3aVar;
        this.b = decryptedMessage;
        this.c = encryptedChat;
        this.d = message;
        this.f = t87Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26, types: [int] */
    /* JADX WARN: Type inference failed for: r5v44 */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.Document document;
        TLRPC.Photo photo;
        byte b = this.a;
        byte b2 = 21;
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
                ol.d3(new ve7(tL_error, (qic) obj5, tLObject, (zg7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (qic) obj, (byte) 2));
                break;
            case 1:
                ol.d3(new ve7(tL_error, (qic) obj5, tLObject, (zg7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (qic) obj, (byte) 3));
                break;
            case 2:
                ol.d3(new cd7((Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 5));
                break;
            case 3:
                ol.d3(new cd7(obj5, obj4, obj3, (String) obj2, tLObject, obj, (byte) 7));
                break;
            case 4:
                ol.d3(new ve7((as7) obj5, tL_error, (TLObject) obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 5:
                ol.d3(new ve7((lv1) obj5, (pd) obj4, tLObject, (HashSet) obj3, (TLRPC.TL_inputGroupCallInviteMessage) obj2, (t87) obj, tL_error));
                break;
            case 6:
                String str2 = LaunchActivity.C1;
                ol.d3(new ve7((LaunchActivity) obj5, (pd) obj4, tL_error, (String) obj3, (Bundle) obj2, tLObject, (TL_account.sendConfirmPhoneCode) obj));
                break;
            case 7:
                al6 al6Var = (al6) obj5;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj4;
                Purchase purchase = (Purchase) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                z95 z95Var = (z95) obj;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        ol.d3(new qc6(z95Var, (byte) 13));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = zg7.z0(updates, TL_update.TL_updateSentPhoneCode.class);
                    int size = z0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = z0.get(i2);
                        i2++;
                        ol.d3(new pw5(al6Var, tL_inputStorePaymentAuthCode, (TL_update.TL_updateSentPhoneCode) obj6, (byte) 29));
                    }
                    al6Var.w.getMessagesController().X3(updates, false);
                    aj0.h().d(purchase, tL_payments_canPurchaseStore.purpose, null);
                    ol.d3(new wk6(al6Var, b3));
                    break;
                }
                break;
            case 8:
                ol.d3(new ve7((as7) obj5, tL_error, tLObject, obj4, obj3, obj2, obj, (byte) 14));
                break;
            case 9:
                ol.d3(new cd7((Object) tL_error, obj5, obj4, obj3, obj2, obj, (byte) 20));
                break;
            case 10:
                final zg7 zg7Var = (zg7) obj4;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) obj5;
                final wtb wtbVar = (wtb) obj3;
                TLRPC.TL_inputThemeSettings tL_inputThemeSettings = (TLRPC.TL_inputThemeSettings) obj2;
                final vtb vtbVar = (vtb) obj;
                String l = tL_theme != null ? tL_theme.title : wtbVar.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf > 0) {
                    l = l.substring(0, lastIndexOf);
                }
                if (tLObject == null) {
                    ol.d3(new jl6(zg7Var, wtbVar, vtbVar, b2));
                    break;
                } else {
                    TLRPC.Document document2 = (TLRPC.Document) tLObject;
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_inputDocument.access_hash = document2.access_hash;
                    tL_inputDocument.id = document2.id;
                    tL_inputDocument.file_reference = document2.file_reference;
                    if (tL_theme != null && tL_theme.creator) {
                        TL_account.updateTheme updatetheme = new TL_account.updateTheme();
                        TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
                        tL_inputTheme.id = tL_theme.id;
                        tL_inputTheme.access_hash = tL_theme.access_hash;
                        updatetheme.theme = tL_inputTheme;
                        updatetheme.slug = tL_theme.slug;
                        int i3 = updatetheme.flags;
                        updatetheme.title = l;
                        updatetheme.document = tL_inputDocument;
                        updatetheme.flags = i3 | 7;
                        if (tL_inputThemeSettings != null) {
                            updatetheme.settings = tL_inputThemeSettings;
                            updatetheme.flags = i3 | 15;
                        }
                        updatetheme.format = "android";
                        zg7Var.getConnectionsManager().sendRequest(updatetheme, new RequestDelegate() { // from class: pd7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b4) {
                                    case 0:
                                        final byte b5 = 0;
                                        final zg7 zg7Var2 = zg7Var;
                                        final wtb wtbVar2 = wtbVar;
                                        final vtb vtbVar2 = vtbVar;
                                        ol.d3(new Runnable() { // from class: ae7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b5;
                                                vtb vtbVar3 = vtbVar2;
                                                wtb wtbVar3 = wtbVar2;
                                                TLObject tLObject3 = tLObject2;
                                                zg7 zg7Var3 = zg7Var2;
                                                switch (b6) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            zg7Var3.getNotificationCenter().k(es7.M2, wtbVar3, vtbVar3);
                                                            break;
                                                        } else {
                                                            xtb.G1(wtbVar3, vtbVar3, (TLRPC.TL_theme) tLObject3, zg7Var3.currentAccount, false);
                                                            zg7Var3.h2(wtbVar3, vtbVar3, wtbVar3 == xtb.J);
                                                            zg7Var3.getNotificationCenter().k(es7.L2, wtbVar3, vtbVar3);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            zg7Var3.getNotificationCenter().k(es7.M2, wtbVar3, vtbVar3);
                                                            break;
                                                        } else {
                                                            xtb.G1(wtbVar3, vtbVar3, (TLRPC.TL_theme) tLObject3, zg7Var3.currentAccount, false);
                                                            zg7Var3.getNotificationCenter().k(es7.L2, wtbVar3, vtbVar3);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b6 = 1;
                                        final zg7 zg7Var3 = zg7Var;
                                        final wtb wtbVar3 = wtbVar;
                                        final vtb vtbVar3 = vtbVar;
                                        ol.d3(new Runnable() { // from class: ae7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b62 = b6;
                                                vtb vtbVar32 = vtbVar3;
                                                wtb wtbVar32 = wtbVar3;
                                                TLObject tLObject3 = tLObject2;
                                                zg7 zg7Var32 = zg7Var3;
                                                switch (b62) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            zg7Var32.getNotificationCenter().k(es7.M2, wtbVar32, vtbVar32);
                                                            break;
                                                        } else {
                                                            xtb.G1(wtbVar32, vtbVar32, (TLRPC.TL_theme) tLObject3, zg7Var32.currentAccount, false);
                                                            zg7Var32.h2(wtbVar32, vtbVar32, wtbVar32 == xtb.J);
                                                            zg7Var32.getNotificationCenter().k(es7.L2, wtbVar32, vtbVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            zg7Var32.getNotificationCenter().k(es7.M2, wtbVar32, vtbVar32);
                                                            break;
                                                        } else {
                                                            xtb.G1(wtbVar32, vtbVar32, (TLRPC.TL_theme) tLObject3, zg7Var32.currentAccount, false);
                                                            zg7Var32.getNotificationCenter().k(es7.L2, wtbVar32, vtbVar32);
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
                        TL_account.createTheme createtheme = new TL_account.createTheme();
                        createtheme.document = tL_inputDocument;
                        createtheme.flags |= 4;
                        if (tL_theme != null && !TextUtils.isEmpty(tL_theme.slug)) {
                            str = tL_theme.slug;
                        }
                        createtheme.slug = str;
                        createtheme.title = l;
                        if (tL_inputThemeSettings != null) {
                            createtheme.settings = tL_inputThemeSettings;
                            createtheme.flags |= 8;
                        }
                        zg7Var.getConnectionsManager().sendRequest(createtheme, new RequestDelegate() { // from class: pd7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (i) {
                                    case 0:
                                        final byte b5 = 0;
                                        final zg7 zg7Var2 = zg7Var;
                                        final wtb wtbVar2 = wtbVar;
                                        final vtb vtbVar2 = vtbVar;
                                        ol.d3(new Runnable() { // from class: ae7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b62 = b5;
                                                vtb vtbVar32 = vtbVar2;
                                                wtb wtbVar32 = wtbVar2;
                                                TLObject tLObject3 = tLObject2;
                                                zg7 zg7Var32 = zg7Var2;
                                                switch (b62) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            zg7Var32.getNotificationCenter().k(es7.M2, wtbVar32, vtbVar32);
                                                            break;
                                                        } else {
                                                            xtb.G1(wtbVar32, vtbVar32, (TLRPC.TL_theme) tLObject3, zg7Var32.currentAccount, false);
                                                            zg7Var32.h2(wtbVar32, vtbVar32, wtbVar32 == xtb.J);
                                                            zg7Var32.getNotificationCenter().k(es7.L2, wtbVar32, vtbVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            zg7Var32.getNotificationCenter().k(es7.M2, wtbVar32, vtbVar32);
                                                            break;
                                                        } else {
                                                            xtb.G1(wtbVar32, vtbVar32, (TLRPC.TL_theme) tLObject3, zg7Var32.currentAccount, false);
                                                            zg7Var32.getNotificationCenter().k(es7.L2, wtbVar32, vtbVar32);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b6 = 1;
                                        final zg7 zg7Var3 = zg7Var;
                                        final wtb wtbVar3 = wtbVar;
                                        final vtb vtbVar3 = vtbVar;
                                        ol.d3(new Runnable() { // from class: ae7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b62 = b6;
                                                vtb vtbVar32 = vtbVar3;
                                                wtb wtbVar32 = wtbVar3;
                                                TLObject tLObject3 = tLObject2;
                                                zg7 zg7Var32 = zg7Var3;
                                                switch (b62) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            zg7Var32.getNotificationCenter().k(es7.M2, wtbVar32, vtbVar32);
                                                            break;
                                                        } else {
                                                            xtb.G1(wtbVar32, vtbVar32, (TLRPC.TL_theme) tLObject3, zg7Var32.currentAccount, false);
                                                            zg7Var32.h2(wtbVar32, vtbVar32, wtbVar32 == xtb.J);
                                                            zg7Var32.getNotificationCenter().k(es7.L2, wtbVar32, vtbVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            zg7Var32.getNotificationCenter().k(es7.M2, wtbVar32, vtbVar32);
                                                            break;
                                                        } else {
                                                            xtb.G1(wtbVar32, vtbVar32, (TLRPC.TL_theme) tLObject3, zg7Var32.currentAccount, false);
                                                            zg7Var32.getNotificationCenter().k(es7.L2, wtbVar32, vtbVar32);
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
            case 11:
                zg7 zg7Var2 = (zg7) obj4;
                pd pdVar = (pd) obj5;
                er1 er1Var = (er1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    ol.d3(new cd7((Object) zg7Var2, (Object) pdVar, (Object) er1Var, (Object) tLObject, (Object) eVar, (Object) bundle, (byte) 21));
                    break;
                }
                break;
            case 12:
                ol.d3(new cd7(obj5, obj4, obj3, (String) obj2, tLObject, obj, (byte) 23));
                break;
            case 13:
                ol.d3(new ve7((h58) obj5, tLObject, (String) obj4, (TLRPC.TL_secureRequiredType) obj3, (i58) obj2, tL_error, (tp4) obj));
                break;
            case 14:
                h3a h3aVar = (h3a) obj5;
                Activity activity = (Activity) obj4;
                pd pdVar2 = (pd) obj3;
                byte[] bArr = (byte[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tL_error != null) {
                    h3aVar.f.clear();
                    ol.d3(new e3a(h3aVar, activity, pdVar2, b4));
                    break;
                } else {
                    ol.d3(new cd7((Object) h3aVar, (Object) activity, (Object) pdVar2, (Object) tLObject, (Object) bArr, (Object) user, (byte) 29));
                    break;
                }
            case 15:
                h3a h3aVar2 = (h3a) obj5;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj4;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj3;
                TLRPC.Message message = (TLRPC.Message) obj2;
                t87 t87Var = (t87) obj;
                if (tL_error == null && (decryptedMessage.action instanceof TLRPC.TL_decryptedMessageActionNotifyLayer)) {
                    TLRPC.EncryptedChat a1 = h3aVar2.getMessagesController().a1(Integer.valueOf(encryptedChat.id));
                    TLRPC.EncryptedChat encryptedChat2 = a1 == null ? encryptedChat : a1;
                    byte[] bArr2 = encryptedChat2.key_hash;
                    if (bArr2 == null) {
                        byte[] bArr3 = encryptedChat2.auth_key;
                        Typeface typeface = ol.a;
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
                            h3aVar2.getMessagesStorage().X1(encryptedChat2);
                        } catch (Throwable th) {
                            ve4.g(th, true);
                        }
                    }
                    h3aVar2.a.remove(Integer.valueOf(encryptedChat2.id));
                    int i4 = encryptedChat2.layer;
                    Typeface typeface2 = ol.a;
                    encryptedChat2.layer = (i4 & (-65536)) | es7.g2;
                    pj7 messagesStorage = h3aVar2.getMessagesStorage();
                    messagesStorage.a.c(new oh7(messagesStorage, encryptedChat2, (byte) 2));
                }
                if (tL_error != null) {
                    h3aVar2.getMessagesStorage().N0(0, message);
                    ol.d3(new ap9(h3aVar2, message, b2));
                    break;
                } else {
                    String str3 = message.attachPath;
                    TLRPC.messages_SentEncryptedMessage messages_sentencryptedmessage = (TLRPC.messages_SentEncryptedMessage) tLObject;
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
                        TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
                        if ((decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) || (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                            message.date = messages_sentencryptedmessage.date;
                        }
                    }
                    if (t87Var != null) {
                        TLRPC.EncryptedFile encryptedFile = messages_sentencryptedmessage.file;
                        if (encryptedFile instanceof TLRPC.TL_encryptedFile) {
                            TLRPC.Message message2 = t87Var.k;
                            TLRPC.MessageMedia messageMedia = message2.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (photo = messageMedia.photo) != null) {
                                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) z00.g(1, photo.sizes);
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
                                File file = new File(qe4.A(4), str4.concat(".jpg"));
                                h3aVar2.getFileLoader().getClass();
                                file.renameTo(qe4.J(photoSize));
                                cr5.z().O(str4, str5, dr5.i(photoSize, message2.media.photo), true);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(message2);
                                h3aVar2.getMessagesStorage().k1(arrayList, false, true, false, 0, false, 0, 0L);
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
                                ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                                document3.thumbs = arrayList2;
                                document3.dc_id = encryptedFile.dc_id;
                                if (arrayList2.isEmpty()) {
                                    TLRPC.TL_photoSizeEmpty tL_photoSizeEmpty = new TLRPC.TL_photoSizeEmpty();
                                    tL_photoSizeEmpty.type = "s";
                                    message2.media.document.thumbs.add(tL_photoSizeEmpty);
                                }
                                String str6 = message2.attachPath;
                                if (str6 != null && str6.startsWith(qe4.A(4).getAbsolutePath())) {
                                    File file2 = new File(message2.attachPath);
                                    qe4 fileLoader = h3aVar2.getFileLoader();
                                    TLRPC.Document document4 = message2.media.document;
                                    fileLoader.getClass();
                                    if (file2.renameTo(qe4.J(document4))) {
                                        t87Var.z0 = t87Var.y0;
                                        t87Var.y0 = false;
                                        message2.attachPath = "";
                                    }
                                }
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(message2);
                                h3aVar2.getMessagesStorage().k1(arrayList3, false, true, false, 0, false, 0, 0L);
                            }
                            i = t87Var.o1();
                        }
                    }
                    h3aVar2.getMessagesStorage().a.c(new v76((Object) h3aVar2, (Object) message, (Object) messages_sentencryptedmessage, i, (byte) 26));
                    break;
                }
                break;
            case 16:
                ol.d3(new d7a(obj5, (Object) tL_error, obj4, obj3, obj2, obj, (byte) 0));
                break;
            case 17:
                ol.d3(new d7a(obj5, (Object) tLObject, obj4, obj3, obj2, obj, (byte) 3));
                break;
            case 18:
                ol.d3(new ve7((c3b) obj5, tLObject, (t87) obj4, (TLRPC.InputInvoice) obj3, (qic) obj2, (b41) obj, tL_error));
                break;
            case 19:
                ol.d3(new d7a(obj5, (Object) tLObject, obj4, obj3, obj2, obj, (byte) 11));
                break;
            default:
                ol.d3(new d7a(obj5, (Object) tLObject, obj4, obj3, obj2, obj, (byte) 16));
                break;
        }
    }

    public /* synthetic */ fo0(zg7 zg7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
    }

    public /* synthetic */ fo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
