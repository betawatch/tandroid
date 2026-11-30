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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ in0(h0a h0aVar, TLRPC.DecryptedMessage decryptedMessage, TLRPC.EncryptedChat encryptedChat, TLRPC.Message message, y57 y57Var, String str) {
        this.a = (byte) 15;
        this.e = h0aVar;
        this.b = decryptedMessage;
        this.c = encryptedChat;
        this.d = message;
        this.f = y57Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26, types: [int] */
    /* JADX WARN: Type inference failed for: r5v39 */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.Document document;
        TLRPC.Photo photo;
        byte b = this.a;
        String str = "";
        byte b2 = 4;
        final byte b3 = 1;
        final int i = 0;
        i = 0;
        Object obj = this.f;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                gl.d3(new zb7(tL_error, (gfc) obj5, tLObject, (ce7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (gfc) obj, (byte) 2));
                break;
            case 1:
                gl.d3(new zb7(tL_error, (gfc) obj5, tLObject, (ce7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (gfc) obj, (byte) 3));
                break;
            case 2:
                gl.d3(new ga7((Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 5));
                break;
            case 3:
                gl.d3(new ga7(obj5, obj4, obj3, (String) obj2, tLObject, obj, (byte) 7));
                break;
            case 4:
                gl.d3(new zb7((ap7) obj5, tL_error, (TLObject) obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 5:
                gl.d3(new zb7((mu1) obj5, (hd) obj4, tLObject, (HashSet) obj3, (TLRPC.TL_inputGroupCallInviteMessage) obj2, (y57) obj, tL_error));
                break;
            case 6:
                String str2 = LaunchActivity.C1;
                gl.d3(new zb7((LaunchActivity) obj5, (hd) obj4, tL_error, (String) obj3, (Bundle) obj2, tLObject, (TL_account.sendConfirmPhoneCode) obj));
                break;
            case 7:
                ei6 ei6Var = (ei6) obj5;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj4;
                Purchase purchase = (Purchase) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                d75 d75Var = (d75) obj;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        gl.d3(new gb6(d75Var, (byte) 9));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = ce7.z0(updates, TL_update.TL_updateSentPhoneCode.class);
                    int size = z0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = z0.get(i2);
                        i2++;
                        gl.d3(new di6(ei6Var, tL_inputStorePaymentAuthCode, (TL_update.TL_updateSentPhoneCode) obj6, i));
                    }
                    ei6Var.w.getMessagesController().Y3(updates, false);
                    di0.h().d(purchase, tL_payments_canPurchaseStore.purpose, null);
                    gl.d3(new zh6(ei6Var, b2));
                    break;
                }
                break;
            case 8:
                gl.d3(new zb7((ap7) obj5, tL_error, tLObject, obj4, obj3, obj2, obj, (byte) 14));
                break;
            case 9:
                gl.d3(new ga7((Object) tL_error, obj5, obj4, obj3, obj2, obj, (byte) 18));
                break;
            case 10:
                final ce7 ce7Var = (ce7) obj4;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) obj5;
                final oqb oqbVar = (oqb) obj3;
                TLRPC.TL_inputThemeSettings tL_inputThemeSettings = (TLRPC.TL_inputThemeSettings) obj2;
                final nqb nqbVar = (nqb) obj;
                String l = tL_theme != null ? tL_theme.title : oqbVar.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf > 0) {
                    l = l.substring(0, lastIndexOf);
                }
                if (tLObject == null) {
                    gl.d3(new di6(ce7Var, oqbVar, nqbVar, (byte) 22));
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
                        ce7Var.getConnectionsManager().sendRequest(updatetheme, new RequestDelegate() { // from class: ta7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b3) {
                                    case 0:
                                        final byte b4 = 0;
                                        final ce7 ce7Var2 = ce7Var;
                                        final oqb oqbVar2 = oqbVar;
                                        final nqb nqbVar2 = nqbVar;
                                        gl.d3(new Runnable() { // from class: eb7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b5 = b4;
                                                nqb nqbVar3 = nqbVar2;
                                                oqb oqbVar3 = oqbVar2;
                                                TLObject tLObject3 = tLObject2;
                                                ce7 ce7Var3 = ce7Var2;
                                                switch (b5) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            ce7Var3.getNotificationCenter().k(ep7.N2, oqbVar3, nqbVar3);
                                                            break;
                                                        } else {
                                                            pqb.G1(oqbVar3, nqbVar3, (TLRPC.TL_theme) tLObject3, ce7Var3.currentAccount, false);
                                                            ce7Var3.h2(oqbVar3, nqbVar3, oqbVar3 == pqb.J);
                                                            ce7Var3.getNotificationCenter().k(ep7.M2, oqbVar3, nqbVar3);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            ce7Var3.getNotificationCenter().k(ep7.N2, oqbVar3, nqbVar3);
                                                            break;
                                                        } else {
                                                            pqb.G1(oqbVar3, nqbVar3, (TLRPC.TL_theme) tLObject3, ce7Var3.currentAccount, false);
                                                            ce7Var3.getNotificationCenter().k(ep7.M2, oqbVar3, nqbVar3);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b5 = 1;
                                        final ce7 ce7Var3 = ce7Var;
                                        final oqb oqbVar3 = oqbVar;
                                        final nqb nqbVar3 = nqbVar;
                                        gl.d3(new Runnable() { // from class: eb7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b52 = b5;
                                                nqb nqbVar32 = nqbVar3;
                                                oqb oqbVar32 = oqbVar3;
                                                TLObject tLObject3 = tLObject2;
                                                ce7 ce7Var32 = ce7Var3;
                                                switch (b52) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            ce7Var32.getNotificationCenter().k(ep7.N2, oqbVar32, nqbVar32);
                                                            break;
                                                        } else {
                                                            pqb.G1(oqbVar32, nqbVar32, (TLRPC.TL_theme) tLObject3, ce7Var32.currentAccount, false);
                                                            ce7Var32.h2(oqbVar32, nqbVar32, oqbVar32 == pqb.J);
                                                            ce7Var32.getNotificationCenter().k(ep7.M2, oqbVar32, nqbVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            ce7Var32.getNotificationCenter().k(ep7.N2, oqbVar32, nqbVar32);
                                                            break;
                                                        } else {
                                                            pqb.G1(oqbVar32, nqbVar32, (TLRPC.TL_theme) tLObject3, ce7Var32.currentAccount, false);
                                                            ce7Var32.getNotificationCenter().k(ep7.M2, oqbVar32, nqbVar32);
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
                        ce7Var.getConnectionsManager().sendRequest(createtheme, new RequestDelegate() { // from class: ta7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (i) {
                                    case 0:
                                        final byte b4 = 0;
                                        final ce7 ce7Var2 = ce7Var;
                                        final oqb oqbVar2 = oqbVar;
                                        final nqb nqbVar2 = nqbVar;
                                        gl.d3(new Runnable() { // from class: eb7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b52 = b4;
                                                nqb nqbVar32 = nqbVar2;
                                                oqb oqbVar32 = oqbVar2;
                                                TLObject tLObject3 = tLObject2;
                                                ce7 ce7Var32 = ce7Var2;
                                                switch (b52) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            ce7Var32.getNotificationCenter().k(ep7.N2, oqbVar32, nqbVar32);
                                                            break;
                                                        } else {
                                                            pqb.G1(oqbVar32, nqbVar32, (TLRPC.TL_theme) tLObject3, ce7Var32.currentAccount, false);
                                                            ce7Var32.h2(oqbVar32, nqbVar32, oqbVar32 == pqb.J);
                                                            ce7Var32.getNotificationCenter().k(ep7.M2, oqbVar32, nqbVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            ce7Var32.getNotificationCenter().k(ep7.N2, oqbVar32, nqbVar32);
                                                            break;
                                                        } else {
                                                            pqb.G1(oqbVar32, nqbVar32, (TLRPC.TL_theme) tLObject3, ce7Var32.currentAccount, false);
                                                            ce7Var32.getNotificationCenter().k(ep7.M2, oqbVar32, nqbVar32);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b5 = 1;
                                        final ce7 ce7Var3 = ce7Var;
                                        final oqb oqbVar3 = oqbVar;
                                        final nqb nqbVar3 = nqbVar;
                                        gl.d3(new Runnable() { // from class: eb7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b52 = b5;
                                                nqb nqbVar32 = nqbVar3;
                                                oqb oqbVar32 = oqbVar3;
                                                TLObject tLObject3 = tLObject2;
                                                ce7 ce7Var32 = ce7Var3;
                                                switch (b52) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            ce7Var32.getNotificationCenter().k(ep7.N2, oqbVar32, nqbVar32);
                                                            break;
                                                        } else {
                                                            pqb.G1(oqbVar32, nqbVar32, (TLRPC.TL_theme) tLObject3, ce7Var32.currentAccount, false);
                                                            ce7Var32.h2(oqbVar32, nqbVar32, oqbVar32 == pqb.J);
                                                            ce7Var32.getNotificationCenter().k(ep7.M2, oqbVar32, nqbVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            ce7Var32.getNotificationCenter().k(ep7.N2, oqbVar32, nqbVar32);
                                                            break;
                                                        } else {
                                                            pqb.G1(oqbVar32, nqbVar32, (TLRPC.TL_theme) tLObject3, ce7Var32.currentAccount, false);
                                                            ce7Var32.getNotificationCenter().k(ep7.M2, oqbVar32, nqbVar32);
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
                ce7 ce7Var2 = (ce7) obj4;
                hd hdVar = (hd) obj5;
                fq1 fq1Var = (fq1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    gl.d3(new ga7((Object) ce7Var2, (Object) hdVar, (Object) fq1Var, (Object) tLObject, (Object) eVar, (Object) bundle, (byte) 19));
                    break;
                }
                break;
            case 12:
                gl.d3(new ga7(obj5, obj4, obj3, (String) obj2, tLObject, obj, (byte) 21));
                break;
            case 13:
                gl.d3(new zb7((g28) obj5, tLObject, (String) obj4, (TLRPC.TL_secureRequiredType) obj3, (h28) obj2, tL_error, (rn4) obj));
                break;
            case 14:
                h0a h0aVar = (h0a) obj5;
                Activity activity = (Activity) obj4;
                hd hdVar2 = (hd) obj3;
                byte[] bArr = (byte[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tL_error != null) {
                    h0aVar.f.clear();
                    gl.d3(new e0a(h0aVar, activity, hdVar2, b3));
                    break;
                } else {
                    gl.d3(new ga7((Object) h0aVar, (Object) activity, (Object) hdVar2, (Object) tLObject, (Object) bArr, (Object) user, (byte) 27));
                    break;
                }
            case 15:
                h0a h0aVar2 = (h0a) obj5;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj4;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj3;
                TLRPC.Message message = (TLRPC.Message) obj2;
                y57 y57Var = (y57) obj;
                if (tL_error == null && (decryptedMessage.action instanceof TLRPC.TL_decryptedMessageActionNotifyLayer)) {
                    TLRPC.EncryptedChat a1 = h0aVar2.getMessagesController().a1(Integer.valueOf(encryptedChat.id));
                    TLRPC.EncryptedChat encryptedChat2 = a1 == null ? encryptedChat : a1;
                    byte[] bArr2 = encryptedChat2.key_hash;
                    if (bArr2 == null) {
                        byte[] bArr3 = encryptedChat2.auth_key;
                        Typeface typeface = gl.a;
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
                            h0aVar2.getMessagesStorage().X1(encryptedChat2);
                        } catch (Throwable th) {
                            yc4.g(th, true);
                        }
                    }
                    h0aVar2.a.remove(Integer.valueOf(encryptedChat2.id));
                    int i4 = encryptedChat2.layer;
                    Typeface typeface2 = gl.a;
                    encryptedChat2.layer = (i4 & (-65536)) | ep7.g2;
                    rg7 messagesStorage = h0aVar2.getMessagesStorage();
                    messagesStorage.a.c(new se7(messagesStorage, encryptedChat2, (byte) 2));
                }
                if (tL_error != null) {
                    h0aVar2.getMessagesStorage().N0(0, message);
                    gl.d3(new ep9(h0aVar2, message, (byte) 19));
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
                    if (y57Var != null) {
                        TLRPC.EncryptedFile encryptedFile = messages_sentencryptedmessage.file;
                        if (encryptedFile instanceof TLRPC.TL_encryptedFile) {
                            TLRPC.Message message2 = y57Var.k;
                            TLRPC.MessageMedia messageMedia = message2.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (photo = messageMedia.photo) != null) {
                                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) b00.g(1, photo.sizes);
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
                                File file = new File(tc4.A(4), str4.concat(".jpg"));
                                h0aVar2.getFileLoader().getClass();
                                file.renameTo(tc4.J(photoSize));
                                ho5.z().N(str4, str5, io5.i(photoSize, message2.media.photo), true);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(message2);
                                h0aVar2.getMessagesStorage().k1(arrayList, false, true, false, 0, false, 0, 0L);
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
                                if (str6 != null && str6.startsWith(tc4.A(4).getAbsolutePath())) {
                                    File file2 = new File(message2.attachPath);
                                    tc4 fileLoader = h0aVar2.getFileLoader();
                                    TLRPC.Document document4 = message2.media.document;
                                    fileLoader.getClass();
                                    if (file2.renameTo(tc4.J(document4))) {
                                        y57Var.z0 = y57Var.y0;
                                        y57Var.y0 = false;
                                        message2.attachPath = "";
                                    }
                                }
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(message2);
                                h0aVar2.getMessagesStorage().k1(arrayList3, false, true, false, 0, false, 0, 0L);
                            }
                            i = y57Var.o1();
                        }
                    }
                    h0aVar2.getMessagesStorage().a.c(new a56((Object) h0aVar2, (Object) message, (Object) messages_sentencryptedmessage, i, (byte) 25));
                    break;
                }
                break;
            case 16:
                gl.d3(new ga7(obj5, (Object) tL_error, obj4, obj3, obj2, obj, (byte) 28));
                break;
            case 17:
                gl.d3(new r8a((eaa) obj5, tLObject, (TLRPC.InputMedia) obj4, (p9a) obj3, (String) obj2, (y57) obj));
                break;
            case 18:
                gl.d3(new zb7((wza) obj5, tLObject, (y57) obj4, (TLRPC.InputInvoice) obj3, (gfc) obj2, (e31) obj, tL_error));
                break;
            case 19:
                gl.d3(new r8a((i7b) obj5, tLObject, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj, (byte) 9));
                break;
            default:
                gl.d3(new r8a((int[]) obj5, tLObject, (ce7) obj4, (TLRPC.User[]) obj3, (ozc) obj2, (k52) obj, (byte) 14));
                break;
        }
    }

    public /* synthetic */ in0(ce7 ce7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
    }

    public /* synthetic */ in0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
