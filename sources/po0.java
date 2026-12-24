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
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_createTheme;
import org.telegram.tlgen.TLMethod_account_sendConfirmPhoneCode;
import org.telegram.tlgen.TLMethod_account_updateTheme;
import org.telegram.tlgen.TLMethod_channels_editCreator_layer222;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ po0(q8a q8aVar, TLRPC.DecryptedMessage decryptedMessage, TLRPC.EncryptedChat encryptedChat, TLRPC.Message message, fc7 fc7Var, String str) {
        this.a = (byte) 14;
        this.e = q8aVar;
        this.b = decryptedMessage;
        this.c = encryptedChat;
        this.d = message;
        this.f = fc7Var;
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
                bm.g3(new li7(tL_error, (cqc) obj5, tLObject, (pk7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (cqc) obj, (byte) 2));
                break;
            case 1:
                bm.g3(new li7(tL_error, (cqc) obj5, tLObject, (pk7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (cqc) obj, (byte) 3));
                break;
            case 2:
                bm.g3(new gg7((Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 5));
                break;
            case 3:
                bm.g3(new gg7(obj5, obj4, obj3, (String) obj2, tLObject, obj, (byte) 7));
                break;
            case 4:
                bm.g3(new li7((zv1) obj5, tL_error, (TLObject) obj4, tLObject, (tn1) obj3, (String) obj2, (er1) obj));
                break;
            case 5:
                bm.g3(new li7((jv1) obj5, (de) obj4, tLObject, (HashSet) obj3, (TLRPC.TL_inputGroupCallInviteMessage) obj2, (fc7) obj, tL_error));
                break;
            case 6:
                String str2 = LaunchActivity.G1;
                bm.g3(new li7((LaunchActivity) obj5, (de) obj4, tL_error, (String) obj3, (Bundle) obj2, tLObject, (TLMethod_account_sendConfirmPhoneCode) obj));
                break;
            case 7:
                ko6 ko6Var = (ko6) obj5;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj4;
                Purchase purchase = (Purchase) obj3;
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = (TLMethod_payments_canPurchaseStore) obj2;
                hd5 hd5Var = (hd5) obj;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        bm.g3(new v86(hd5Var, b2));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = pk7.z0(updates, TL_update.TL_updateSentPhoneCode.class);
                    int size = z0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = z0.get(i2);
                        i2++;
                        bm.g3(new vn6(ko6Var, tL_inputStorePaymentAuthCode, (TL_update.TL_updateSentPhoneCode) obj6, b3));
                    }
                    ko6Var.w.getMessagesController().b4(updates, false);
                    mj0.h().d(purchase, tLMethod_payments_canPurchaseStore.purpose, null);
                    bm.g3(new go6(ko6Var, b3));
                    break;
                }
                break;
            case 8:
                bm.g3(new gg7((Object) tL_error, obj5, obj4, obj3, obj2, obj, (byte) 21));
                break;
            case 9:
                final pk7 pk7Var = (pk7) obj4;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) obj5;
                final o0c o0cVar = (o0c) obj3;
                TLRPC.TL_inputThemeSettings tL_inputThemeSettings = (TLRPC.TL_inputThemeSettings) obj2;
                final n0c n0cVar = (n0c) obj;
                String l = tL_theme != null ? tL_theme.title : o0cVar.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf > 0) {
                    l = l.substring(0, lastIndexOf);
                }
                if (tLObject == null) {
                    bm.g3(new vn6(pk7Var, o0cVar, n0cVar, (byte) 22));
                    break;
                } else {
                    TLRPC.Document document2 = (TLRPC.Document) tLObject;
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_inputDocument.access_hash = document2.access_hash;
                    tL_inputDocument.id = document2.id;
                    tL_inputDocument.file_reference = document2.file_reference;
                    if (tL_theme != null && tL_theme.creator) {
                        TLMethod_account_updateTheme tLMethod_account_updateTheme = new TLMethod_account_updateTheme();
                        TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
                        tL_inputTheme.id = tL_theme.id;
                        tL_inputTheme.access_hash = tL_theme.access_hash;
                        tLMethod_account_updateTheme.theme = tL_inputTheme;
                        tLMethod_account_updateTheme.slug = tL_theme.slug;
                        tLMethod_account_updateTheme.title = l;
                        tLMethod_account_updateTheme.document = tL_inputDocument;
                        if (tL_inputThemeSettings != null) {
                            ArrayList<TLRPC.TL_inputThemeSettings> arrayList = new ArrayList<>();
                            tLMethod_account_updateTheme.settings = arrayList;
                            arrayList.add(tL_inputThemeSettings);
                        }
                        tLMethod_account_updateTheme.format = "android";
                        pk7Var.getConnectionsManager().sendRequest(tLMethod_account_updateTheme, new RequestDelegate() { // from class: eg7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b4) {
                                    case 0:
                                        final byte b5 = 0;
                                        final pk7 pk7Var2 = pk7Var;
                                        final o0c o0cVar2 = o0cVar;
                                        final n0c n0cVar2 = n0cVar;
                                        bm.g3(new Runnable() { // from class: yh7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b5;
                                                n0c n0cVar3 = n0cVar2;
                                                o0c o0cVar3 = o0cVar2;
                                                TLObject tLObject3 = tLObject2;
                                                pk7 pk7Var3 = pk7Var2;
                                                switch (b6) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            pk7Var3.getNotificationCenter().k(xw7.O2, o0cVar3, n0cVar3);
                                                            break;
                                                        } else {
                                                            p0c.H1(o0cVar3, n0cVar3, (TLRPC.TL_theme) tLObject3, pk7Var3.currentAccount, false);
                                                            pk7Var3.j2(o0cVar3, n0cVar3, o0cVar3 == p0c.J);
                                                            pk7Var3.getNotificationCenter().k(xw7.N2, o0cVar3, n0cVar3);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            pk7Var3.getNotificationCenter().k(xw7.O2, o0cVar3, n0cVar3);
                                                            break;
                                                        } else {
                                                            p0c.H1(o0cVar3, n0cVar3, (TLRPC.TL_theme) tLObject3, pk7Var3.currentAccount, false);
                                                            pk7Var3.getNotificationCenter().k(xw7.N2, o0cVar3, n0cVar3);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b6 = 1;
                                        final pk7 pk7Var3 = pk7Var;
                                        final o0c o0cVar3 = o0cVar;
                                        final n0c n0cVar3 = n0cVar;
                                        bm.g3(new Runnable() { // from class: yh7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b62 = b6;
                                                n0c n0cVar32 = n0cVar3;
                                                o0c o0cVar32 = o0cVar3;
                                                TLObject tLObject3 = tLObject2;
                                                pk7 pk7Var32 = pk7Var3;
                                                switch (b62) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            pk7Var32.getNotificationCenter().k(xw7.O2, o0cVar32, n0cVar32);
                                                            break;
                                                        } else {
                                                            p0c.H1(o0cVar32, n0cVar32, (TLRPC.TL_theme) tLObject3, pk7Var32.currentAccount, false);
                                                            pk7Var32.j2(o0cVar32, n0cVar32, o0cVar32 == p0c.J);
                                                            pk7Var32.getNotificationCenter().k(xw7.N2, o0cVar32, n0cVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            pk7Var32.getNotificationCenter().k(xw7.O2, o0cVar32, n0cVar32);
                                                            break;
                                                        } else {
                                                            p0c.H1(o0cVar32, n0cVar32, (TLRPC.TL_theme) tLObject3, pk7Var32.currentAccount, false);
                                                            pk7Var32.getNotificationCenter().k(xw7.N2, o0cVar32, n0cVar32);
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
                        TLMethod_account_createTheme tLMethod_account_createTheme = new TLMethod_account_createTheme();
                        tLMethod_account_createTheme.document = tL_inputDocument;
                        if (tL_theme != null && !TextUtils.isEmpty(tL_theme.slug)) {
                            str = tL_theme.slug;
                        }
                        tLMethod_account_createTheme.slug = str;
                        tLMethod_account_createTheme.title = l;
                        if (tL_inputThemeSettings != null) {
                            ArrayList<TLRPC.TL_inputThemeSettings> arrayList2 = new ArrayList<>();
                            tLMethod_account_createTheme.settings = arrayList2;
                            arrayList2.add(tL_inputThemeSettings);
                        }
                        pk7Var.getConnectionsManager().sendRequest(tLMethod_account_createTheme, new RequestDelegate() { // from class: eg7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (i) {
                                    case 0:
                                        final byte b5 = 0;
                                        final pk7 pk7Var2 = pk7Var;
                                        final o0c o0cVar2 = o0cVar;
                                        final n0c n0cVar2 = n0cVar;
                                        bm.g3(new Runnable() { // from class: yh7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b62 = b5;
                                                n0c n0cVar32 = n0cVar2;
                                                o0c o0cVar32 = o0cVar2;
                                                TLObject tLObject3 = tLObject2;
                                                pk7 pk7Var32 = pk7Var2;
                                                switch (b62) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            pk7Var32.getNotificationCenter().k(xw7.O2, o0cVar32, n0cVar32);
                                                            break;
                                                        } else {
                                                            p0c.H1(o0cVar32, n0cVar32, (TLRPC.TL_theme) tLObject3, pk7Var32.currentAccount, false);
                                                            pk7Var32.j2(o0cVar32, n0cVar32, o0cVar32 == p0c.J);
                                                            pk7Var32.getNotificationCenter().k(xw7.N2, o0cVar32, n0cVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            pk7Var32.getNotificationCenter().k(xw7.O2, o0cVar32, n0cVar32);
                                                            break;
                                                        } else {
                                                            p0c.H1(o0cVar32, n0cVar32, (TLRPC.TL_theme) tLObject3, pk7Var32.currentAccount, false);
                                                            pk7Var32.getNotificationCenter().k(xw7.N2, o0cVar32, n0cVar32);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b6 = 1;
                                        final pk7 pk7Var3 = pk7Var;
                                        final o0c o0cVar3 = o0cVar;
                                        final n0c n0cVar3 = n0cVar;
                                        bm.g3(new Runnable() { // from class: yh7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b62 = b6;
                                                n0c n0cVar32 = n0cVar3;
                                                o0c o0cVar32 = o0cVar3;
                                                TLObject tLObject3 = tLObject2;
                                                pk7 pk7Var32 = pk7Var3;
                                                switch (b62) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            pk7Var32.getNotificationCenter().k(xw7.O2, o0cVar32, n0cVar32);
                                                            break;
                                                        } else {
                                                            p0c.H1(o0cVar32, n0cVar32, (TLRPC.TL_theme) tLObject3, pk7Var32.currentAccount, false);
                                                            pk7Var32.j2(o0cVar32, n0cVar32, o0cVar32 == p0c.J);
                                                            pk7Var32.getNotificationCenter().k(xw7.N2, o0cVar32, n0cVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            pk7Var32.getNotificationCenter().k(xw7.O2, o0cVar32, n0cVar32);
                                                            break;
                                                        } else {
                                                            p0c.H1(o0cVar32, n0cVar32, (TLRPC.TL_theme) tLObject3, pk7Var32.currentAccount, false);
                                                            pk7Var32.getNotificationCenter().k(xw7.N2, o0cVar32, n0cVar32);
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
                pk7 pk7Var2 = (pk7) obj4;
                de deVar = (de) obj5;
                fr1 fr1Var = (fr1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    bm.g3(new gg7((Object) pk7Var2, (Object) deVar, (Object) fr1Var, (Object) tLObject, (Object) eVar, (Object) bundle, (byte) 22));
                    break;
                }
                break;
            case 11:
                bm.g3(new gg7(obj5, obj4, obj3, (String) obj2, tLObject, obj, (byte) 24));
                break;
            case 12:
                bm.g3(new li7((pa8) obj5, tLObject, (String) obj4, (TLRPC.TL_secureRequiredType) obj3, (qa8) obj2, tL_error, (xq4) obj));
                break;
            case 13:
                q8a q8aVar = (q8a) obj5;
                Activity activity = (Activity) obj4;
                de deVar2 = (de) obj3;
                byte[] bArr = (byte[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tL_error != null) {
                    q8aVar.f.clear();
                    bm.g3(new n8a(q8aVar, activity, deVar2, b4));
                    break;
                } else {
                    bm.g3(new f4a(q8aVar, activity, deVar2, tLObject, bArr, user, (byte) 1));
                    break;
                }
            case 14:
                q8a q8aVar2 = (q8a) obj5;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj4;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj3;
                TLRPC.Message message = (TLRPC.Message) obj2;
                fc7 fc7Var = (fc7) obj;
                if (tL_error == null && (decryptedMessage.action instanceof TLRPC.TL_decryptedMessageActionNotifyLayer)) {
                    TLRPC.EncryptedChat a1 = q8aVar2.getMessagesController().a1(Integer.valueOf(encryptedChat.id));
                    TLRPC.EncryptedChat encryptedChat2 = a1 == null ? encryptedChat : a1;
                    byte[] bArr2 = encryptedChat2.key_hash;
                    if (bArr2 == null) {
                        byte[] bArr3 = encryptedChat2.auth_key;
                        Typeface typeface = bm.a;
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
                            q8aVar2.getMessagesStorage().a2(encryptedChat2);
                        } catch (Throwable th) {
                            zf4.g(th, true);
                        }
                    }
                    q8aVar2.a.remove(Integer.valueOf(encryptedChat2.id));
                    int i3 = encryptedChat2.layer;
                    Typeface typeface2 = bm.a;
                    encryptedChat2.layer = (i3 & (-65536)) | xw7.g2;
                    en7 messagesStorage = q8aVar2.getMessagesStorage();
                    messagesStorage.a.b(new dl7(messagesStorage, encryptedChat2, (byte) 2));
                }
                if (tL_error != null) {
                    q8aVar2.getMessagesStorage().Q0(0, message);
                    bm.g3(new ay9(q8aVar2, message, (byte) 15));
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
                    if (fc7Var != null) {
                        TLRPC.EncryptedFile encryptedFile = messages_sentencryptedmessage.file;
                        if (encryptedFile instanceof TLRPC.TL_encryptedFile) {
                            TLRPC.Message message2 = fc7Var.k;
                            TLRPC.MessageMedia messageMedia = message2.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (photo = messageMedia.photo) != null) {
                                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) o40.h(1, photo.sizes);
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
                                File file = new File(uf4.B(4), str4.concat(".jpg"));
                                q8aVar2.getFileLoader().getClass();
                                file.renameTo(uf4.L(photoSize));
                                fu5.z().O(str4, str5, gu5.i(photoSize, message2.media.photo), true);
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(message2);
                                q8aVar2.getMessagesStorage().n1(arrayList3, false, true, false, 0, false, 0, 0L);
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
                                if (str6 != null && str6.startsWith(uf4.B(4).getAbsolutePath())) {
                                    File file2 = new File(message2.attachPath);
                                    uf4 fileLoader = q8aVar2.getFileLoader();
                                    TLRPC.Document document4 = message2.media.document;
                                    fileLoader.getClass();
                                    if (file2.renameTo(uf4.L(document4))) {
                                        fc7Var.z0 = fc7Var.y0;
                                        fc7Var.y0 = false;
                                        message2.attachPath = "";
                                    }
                                }
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(message2);
                                q8aVar2.getMessagesStorage().n1(arrayList5, false, true, false, 0, false, 0, 0L);
                            }
                            i = fc7Var.s1();
                        }
                    }
                    q8aVar2.getMessagesStorage().a.b(new cb6((Object) q8aVar2, (Object) message, (Object) messages_sentencryptedmessage, i, (byte) 27));
                    break;
                }
                break;
            case 15:
                bm.g3(new f4a((yca) obj5, tL_error, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TLRPC.User) obj3, (TwoStepVerificationActivity) obj2, (TLMethod_channels_editCreator_layer222) obj, (byte) 2));
                break;
            case 16:
                bm.g3(new f4a((pia) obj5, tLObject, (TLRPC.InputMedia) obj4, (bia) obj3, (String) obj2, (fc7) obj, (byte) 5));
                break;
            case 17:
                bm.g3(new li7((a9b) obj5, tLObject, (fc7) obj4, (TLRPC.InputInvoice) obj3, (cqc) obj2, (j41) obj, tL_error));
                break;
            case 18:
                bm.g3(new f4a((ngb) obj5, tLObject, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj, (byte) 13));
                break;
            default:
                bm.g3(new f4a((int[]) obj5, tLObject, (pk7) obj4, (TLRPC.User[]) obj3, (dbd) obj2, (o62) obj, (byte) 18));
                break;
        }
    }

    public /* synthetic */ po0(pk7 pk7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
    }

    public /* synthetic */ po0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
