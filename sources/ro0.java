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
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ro0(l5a l5aVar, TLRPC.DecryptedMessage decryptedMessage, TLRPC.EncryptedChat encryptedChat, TLRPC.Message message, ca7 ca7Var, String str) {
        this.a = (byte) 15;
        this.e = l5aVar;
        this.b = decryptedMessage;
        this.c = encryptedChat;
        this.d = message;
        this.f = ca7Var;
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
        String str = "";
        byte b2 = 16;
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
                am.f3(new eg7(tL_error, (xkc) obj5, tLObject, (li7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (xkc) obj, (byte) 2));
                break;
            case 1:
                am.f3(new eg7(tL_error, (xkc) obj5, tLObject, (li7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (xkc) obj, (byte) 3));
                break;
            case 2:
                am.f3(new ze7((Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 5));
                break;
            case 3:
                am.f3(new ze7(obj5, obj4, obj3, (String) obj2, tLObject, obj, (byte) 7));
                break;
            case 4:
                am.f3(new eg7((nu7) obj5, tL_error, (TLObject) obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 5:
                am.f3(new eg7((rv1) obj5, (ce) obj4, tLObject, (HashSet) obj3, (TLRPC.TL_inputGroupCallInviteMessage) obj2, (ca7) obj, tL_error));
                break;
            case 6:
                String str2 = LaunchActivity.D1;
                am.f3(new eg7((LaunchActivity) obj5, (ce) obj4, tL_error, (String) obj3, (Bundle) obj2, tLObject, (TL_account.sendConfirmPhoneCode) obj));
                break;
            case 7:
                wm6 wm6Var = (wm6) obj5;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj4;
                Purchase purchase = (Purchase) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                tb5 tb5Var = (tb5) obj;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        am.f3(new s76(tb5Var, b2));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = li7.z0(updates, TL_update.TL_updateSentPhoneCode.class);
                    int size = z0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = z0.get(i2);
                        i2++;
                        am.f3(new vm6(wm6Var, tL_inputStorePaymentAuthCode, (TL_update.TL_updateSentPhoneCode) obj6, b4));
                    }
                    wm6Var.w.getMessagesController().Z3(updates, false);
                    mj0.h().d(purchase, tL_payments_canPurchaseStore.purpose, null);
                    am.f3(new rm6(wm6Var, b3));
                    break;
                }
                break;
            case 8:
                am.f3(new eg7((nu7) obj5, tL_error, tLObject, obj4, obj3, obj2, obj, (byte) 14));
                break;
            case 9:
                am.f3(new ze7((Object) tL_error, obj5, obj4, obj3, obj2, obj, (byte) 20));
                break;
            case 10:
                final li7 li7Var = (li7) obj4;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) obj5;
                final iwb iwbVar = (iwb) obj3;
                TLRPC.TL_inputThemeSettings tL_inputThemeSettings = (TLRPC.TL_inputThemeSettings) obj2;
                final hwb hwbVar = (hwb) obj;
                String l = tL_theme != null ? tL_theme.title : iwbVar.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf > 0) {
                    l = l.substring(0, lastIndexOf);
                }
                if (tLObject == null) {
                    am.f3(new vm6((Object) li7Var, (Object) iwbVar, (Object) hwbVar, (byte) 21));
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
                        li7Var.getConnectionsManager().sendRequest(updatetheme, new RequestDelegate() { // from class: ke7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b4) {
                                    case 0:
                                        final byte b5 = 1;
                                        final li7 li7Var2 = li7Var;
                                        final iwb iwbVar2 = iwbVar;
                                        final hwb hwbVar2 = hwbVar;
                                        am.f3(new Runnable() { // from class: qf7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b5;
                                                hwb hwbVar3 = hwbVar2;
                                                iwb iwbVar3 = iwbVar2;
                                                TLObject tLObject3 = tLObject2;
                                                li7 li7Var3 = li7Var2;
                                                switch (b6) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            li7Var3.getNotificationCenter().k(ru7.O2, iwbVar3, hwbVar3);
                                                            break;
                                                        } else {
                                                            jwb.I1(iwbVar3, hwbVar3, (TLRPC.TL_theme) tLObject3, li7Var3.currentAccount, false);
                                                            li7Var3.getNotificationCenter().k(ru7.N2, iwbVar3, hwbVar3);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            li7Var3.getNotificationCenter().k(ru7.O2, iwbVar3, hwbVar3);
                                                            break;
                                                        } else {
                                                            jwb.I1(iwbVar3, hwbVar3, (TLRPC.TL_theme) tLObject3, li7Var3.currentAccount, false);
                                                            li7Var3.h2(iwbVar3, hwbVar3, iwbVar3 == jwb.J);
                                                            li7Var3.getNotificationCenter().k(ru7.N2, iwbVar3, hwbVar3);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b6 = 0;
                                        final li7 li7Var3 = li7Var;
                                        final iwb iwbVar3 = iwbVar;
                                        final hwb hwbVar3 = hwbVar;
                                        am.f3(new Runnable() { // from class: qf7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b62 = b6;
                                                hwb hwbVar32 = hwbVar3;
                                                iwb iwbVar32 = iwbVar3;
                                                TLObject tLObject3 = tLObject2;
                                                li7 li7Var32 = li7Var3;
                                                switch (b62) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            li7Var32.getNotificationCenter().k(ru7.O2, iwbVar32, hwbVar32);
                                                            break;
                                                        } else {
                                                            jwb.I1(iwbVar32, hwbVar32, (TLRPC.TL_theme) tLObject3, li7Var32.currentAccount, false);
                                                            li7Var32.getNotificationCenter().k(ru7.N2, iwbVar32, hwbVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            li7Var32.getNotificationCenter().k(ru7.O2, iwbVar32, hwbVar32);
                                                            break;
                                                        } else {
                                                            jwb.I1(iwbVar32, hwbVar32, (TLRPC.TL_theme) tLObject3, li7Var32.currentAccount, false);
                                                            li7Var32.h2(iwbVar32, hwbVar32, iwbVar32 == jwb.J);
                                                            li7Var32.getNotificationCenter().k(ru7.N2, iwbVar32, hwbVar32);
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
                        li7Var.getConnectionsManager().sendRequest(createtheme, new RequestDelegate() { // from class: ke7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (i) {
                                    case 0:
                                        final byte b5 = 1;
                                        final li7 li7Var2 = li7Var;
                                        final iwb iwbVar2 = iwbVar;
                                        final hwb hwbVar2 = hwbVar;
                                        am.f3(new Runnable() { // from class: qf7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b62 = b5;
                                                hwb hwbVar32 = hwbVar2;
                                                iwb iwbVar32 = iwbVar2;
                                                TLObject tLObject3 = tLObject2;
                                                li7 li7Var32 = li7Var2;
                                                switch (b62) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            li7Var32.getNotificationCenter().k(ru7.O2, iwbVar32, hwbVar32);
                                                            break;
                                                        } else {
                                                            jwb.I1(iwbVar32, hwbVar32, (TLRPC.TL_theme) tLObject3, li7Var32.currentAccount, false);
                                                            li7Var32.getNotificationCenter().k(ru7.N2, iwbVar32, hwbVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            li7Var32.getNotificationCenter().k(ru7.O2, iwbVar32, hwbVar32);
                                                            break;
                                                        } else {
                                                            jwb.I1(iwbVar32, hwbVar32, (TLRPC.TL_theme) tLObject3, li7Var32.currentAccount, false);
                                                            li7Var32.h2(iwbVar32, hwbVar32, iwbVar32 == jwb.J);
                                                            li7Var32.getNotificationCenter().k(ru7.N2, iwbVar32, hwbVar32);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b6 = 0;
                                        final li7 li7Var3 = li7Var;
                                        final iwb iwbVar3 = iwbVar;
                                        final hwb hwbVar3 = hwbVar;
                                        am.f3(new Runnable() { // from class: qf7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b62 = b6;
                                                hwb hwbVar32 = hwbVar3;
                                                iwb iwbVar32 = iwbVar3;
                                                TLObject tLObject3 = tLObject2;
                                                li7 li7Var32 = li7Var3;
                                                switch (b62) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            li7Var32.getNotificationCenter().k(ru7.O2, iwbVar32, hwbVar32);
                                                            break;
                                                        } else {
                                                            jwb.I1(iwbVar32, hwbVar32, (TLRPC.TL_theme) tLObject3, li7Var32.currentAccount, false);
                                                            li7Var32.getNotificationCenter().k(ru7.N2, iwbVar32, hwbVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            li7Var32.getNotificationCenter().k(ru7.O2, iwbVar32, hwbVar32);
                                                            break;
                                                        } else {
                                                            jwb.I1(iwbVar32, hwbVar32, (TLRPC.TL_theme) tLObject3, li7Var32.currentAccount, false);
                                                            li7Var32.h2(iwbVar32, hwbVar32, iwbVar32 == jwb.J);
                                                            li7Var32.getNotificationCenter().k(ru7.N2, iwbVar32, hwbVar32);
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
                li7 li7Var2 = (li7) obj4;
                ce ceVar = (ce) obj5;
                nr1 nr1Var = (nr1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    am.f3(new ze7((Object) li7Var2, (Object) ceVar, (Object) nr1Var, (Object) tLObject, (Object) eVar, (Object) bundle, (byte) 21));
                    break;
                }
                break;
            case 12:
                am.f3(new ze7(obj5, obj4, obj3, (String) obj2, tLObject, obj, (byte) 23));
                break;
            case 13:
                am.f3(new eg7((s78) obj5, tLObject, (String) obj4, (TLRPC.TL_secureRequiredType) obj3, (t78) obj2, tL_error, (it4) obj));
                break;
            case 14:
                l5a l5aVar = (l5a) obj5;
                Activity activity = (Activity) obj4;
                ce ceVar2 = (ce) obj3;
                byte[] bArr = (byte[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tL_error != null) {
                    l5aVar.f.clear();
                    am.f3(new h5a(l5aVar, activity, ceVar2, b4));
                    break;
                } else {
                    am.f3(new i5a((Object) l5aVar, (Object) activity, (Object) ceVar2, (Object) tLObject, (Object) bArr, (Object) user, (byte) 0));
                    break;
                }
            case 15:
                l5a l5aVar2 = (l5a) obj5;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj4;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj3;
                TLRPC.Message message = (TLRPC.Message) obj2;
                ca7 ca7Var = (ca7) obj;
                if (tL_error == null && (decryptedMessage.action instanceof TLRPC.TL_decryptedMessageActionNotifyLayer)) {
                    TLRPC.EncryptedChat a1 = l5aVar2.getMessagesController().a1(Integer.valueOf(encryptedChat.id));
                    TLRPC.EncryptedChat encryptedChat2 = a1 == null ? encryptedChat : a1;
                    byte[] bArr2 = encryptedChat2.key_hash;
                    if (bArr2 == null) {
                        byte[] bArr3 = encryptedChat2.auth_key;
                        Typeface typeface = am.a;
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
                            l5aVar2.getMessagesStorage().Y1(encryptedChat2);
                        } catch (Throwable th) {
                            lf4.g(th, true);
                        }
                    }
                    l5aVar2.a.remove(Integer.valueOf(encryptedChat2.id));
                    int i4 = encryptedChat2.layer;
                    Typeface typeface2 = am.a;
                    encryptedChat2.layer = (i4 & (-65536)) | ru7.g2;
                    zk7 messagesStorage = l5aVar2.getMessagesStorage();
                    messagesStorage.a.b(new zi7(messagesStorage, encryptedChat2, (byte) 2));
                }
                if (tL_error != null) {
                    l5aVar2.getMessagesStorage().O0(0, message);
                    am.f3(new nx9((Object) l5aVar2, (Object) message, (byte) 9));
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
                    if (ca7Var != null) {
                        TLRPC.EncryptedFile encryptedFile = messages_sentencryptedmessage.file;
                        if (encryptedFile instanceof TLRPC.TL_encryptedFile) {
                            TLRPC.Message message2 = ca7Var.k;
                            TLRPC.MessageMedia messageMedia = message2.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (photo = messageMedia.photo) != null) {
                                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) j10.g(1, photo.sizes);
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
                                File file = new File(gf4.A(4), str4.concat(".jpg"));
                                l5aVar2.getFileLoader().getClass();
                                file.renameTo(gf4.K(photoSize));
                                us5.z().O(str4, str5, vs5.i(photoSize, message2.media.photo), true);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(message2);
                                l5aVar2.getMessagesStorage().l1(arrayList, false, true, false, 0, false, 0, 0L);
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
                                if (str6 != null && str6.startsWith(gf4.A(4).getAbsolutePath())) {
                                    File file2 = new File(message2.attachPath);
                                    gf4 fileLoader = l5aVar2.getFileLoader();
                                    TLRPC.Document document4 = message2.media.document;
                                    fileLoader.getClass();
                                    if (file2.renameTo(gf4.K(document4))) {
                                        ca7Var.z0 = ca7Var.y0;
                                        ca7Var.y0 = false;
                                        message2.attachPath = "";
                                    }
                                }
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(message2);
                                l5aVar2.getMessagesStorage().l1(arrayList3, false, true, false, 0, false, 0, 0L);
                            }
                            i = ca7Var.p1();
                        }
                    }
                    l5aVar2.getMessagesStorage().a.b(new p96((Object) l5aVar2, (Object) message, (Object) messages_sentencryptedmessage, i, (byte) 29));
                    break;
                }
                break;
            case 16:
                am.f3(new i5a((s9a) obj5, tL_error, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TLRPC.User) obj3, (TwoStepVerificationActivity) obj2, (TLRPC.TL_channels_editCreator) obj));
                break;
            case 17:
                am.f3(new i5a(obj5, tLObject, obj4, obj3, obj2, obj, (byte) 4));
                break;
            case 18:
                am.f3(new eg7((o5b) obj5, tLObject, (ca7) obj4, (TLRPC.InputInvoice) obj3, (xkc) obj2, (m41) obj, tL_error));
                break;
            case 19:
                am.f3(new i5a(obj5, tLObject, obj4, obj3, obj2, obj, (byte) 12));
                break;
            default:
                am.f3(new i5a(obj5, tLObject, obj4, obj3, obj2, obj, (byte) 17));
                break;
        }
    }

    public /* synthetic */ ro0(li7 li7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = li7Var;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ro0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
