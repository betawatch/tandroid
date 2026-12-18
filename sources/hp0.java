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
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hp0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hp0(lea leaVar, TLRPC.DecryptedMessage decryptedMessage, TLRPC.EncryptedChat encryptedChat, TLRPC.Message message, ug7 ug7Var, String str) {
        this.a = (byte) 15;
        this.e = leaVar;
        this.b = decryptedMessage;
        this.c = encryptedChat;
        this.d = message;
        this.f = ug7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02d7  */
    /* JADX WARN: Type inference failed for: r6v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26, types: [int] */
    /* JADX WARN: Type inference failed for: r6v45 */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ug7 ug7Var;
        TLRPC.Document document;
        TLRPC.Photo photo;
        byte b = this.a;
        String str = "";
        byte b2 = 2;
        byte b3 = 16;
        byte b4 = 4;
        final int i = 0;
        i = 0;
        Object obj = this.f;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                cm.f3(new wm7(tL_error, (yvc) obj5, tLObject, (ep7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (yvc) obj, (byte) 2));
                break;
            case 1:
                cm.f3(new wm7(tL_error, (yvc) obj5, tLObject, (ep7) obj4, (TLRPC.TL_inputInvoicePremiumGiftCode) obj3, (e) obj2, (yvc) obj, (byte) 3));
                break;
            case 2:
                cm.f3(new rl7((Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 5));
                break;
            case 3:
                cm.f3(new rl7(obj5, obj4, obj3, (String) obj2, tLObject, obj, (byte) 7));
                break;
            case 4:
                cm.f3(new wm7((r18) obj5, tL_error, (TLObject) obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 5:
                cm.f3(new wm7((jw1) obj5, (ee) obj4, tLObject, (HashSet) obj3, (TLRPC.TL_inputGroupCallInviteMessage) obj2, (ug7) obj, tL_error));
                break;
            case 6:
                String str2 = LaunchActivity.G1;
                cm.f3(new wm7((LaunchActivity) obj5, (ee) obj4, tL_error, (String) obj3, (Bundle) obj2, tLObject, (TL_account.sendConfirmPhoneCode) obj));
                break;
            case 7:
                dt6 dt6Var = (dt6) obj5;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj4;
                Purchase purchase = (Purchase) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                yf5 yf5Var = (yf5) obj;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        cm.f3(new nd6(yf5Var, b3));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = ep7.z0(updates, TL_update.TL_updateSentPhoneCode.class);
                    int size = z0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = z0.get(i2);
                        i2++;
                        cm.f3(new qs6((Object) dt6Var, (Object) tL_inputStorePaymentAuthCode, obj6, b2));
                    }
                    dt6Var.w.getMessagesController().Z3(updates, false);
                    yj0.h().d(purchase, tL_payments_canPurchaseStore.purpose, null);
                    cm.f3(new zs6(dt6Var, b4));
                    break;
                }
                break;
            case 8:
                cm.f3(new wm7((r18) obj5, tL_error, tLObject, obj4, obj3, obj2, obj, (byte) 14));
                break;
            case 9:
                cm.f3(new rl7((Object) tL_error, obj5, obj4, obj3, obj2, obj, (byte) 21));
                break;
            case 10:
                final ep7 ep7Var = (ep7) obj4;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) obj5;
                final i6c i6cVar = (i6c) obj3;
                TLRPC.TL_inputThemeSettings tL_inputThemeSettings = (TLRPC.TL_inputThemeSettings) obj2;
                final h6c h6cVar = (h6c) obj;
                String l = tL_theme != null ? tL_theme.title : i6cVar.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf > 0) {
                    l = l.substring(0, lastIndexOf);
                }
                if (tLObject == null) {
                    cm.f3(new qs6((Object) ep7Var, (Object) i6cVar, (Object) h6cVar, (byte) 22));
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
                        final byte b5 = 1;
                        ep7Var.getConnectionsManager().sendRequest(updatetheme, new RequestDelegate() { // from class: cl7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b5) {
                                    case 0:
                                        final byte b6 = 1;
                                        final ep7 ep7Var2 = ep7Var;
                                        final i6c i6cVar2 = i6cVar;
                                        final h6c h6cVar2 = h6cVar;
                                        cm.f3(new Runnable() { // from class: im7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b6;
                                                h6c h6cVar3 = h6cVar2;
                                                i6c i6cVar3 = i6cVar2;
                                                TLObject tLObject3 = tLObject2;
                                                ep7 ep7Var3 = ep7Var2;
                                                switch (b7) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            ep7Var3.getNotificationCenter().k(v18.O2, i6cVar3, h6cVar3);
                                                            break;
                                                        } else {
                                                            j6c.H1(i6cVar3, h6cVar3, (TLRPC.TL_theme) tLObject3, ep7Var3.currentAccount, false);
                                                            ep7Var3.getNotificationCenter().k(v18.N2, i6cVar3, h6cVar3);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            ep7Var3.getNotificationCenter().k(v18.O2, i6cVar3, h6cVar3);
                                                            break;
                                                        } else {
                                                            j6c.H1(i6cVar3, h6cVar3, (TLRPC.TL_theme) tLObject3, ep7Var3.currentAccount, false);
                                                            ep7Var3.h2(i6cVar3, h6cVar3, i6cVar3 == j6c.J);
                                                            ep7Var3.getNotificationCenter().k(v18.N2, i6cVar3, h6cVar3);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b7 = 0;
                                        final ep7 ep7Var3 = ep7Var;
                                        final i6c i6cVar3 = i6cVar;
                                        final h6c h6cVar3 = h6cVar;
                                        cm.f3(new Runnable() { // from class: im7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b7;
                                                h6c h6cVar32 = h6cVar3;
                                                i6c i6cVar32 = i6cVar3;
                                                TLObject tLObject3 = tLObject2;
                                                ep7 ep7Var32 = ep7Var3;
                                                switch (b72) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            ep7Var32.getNotificationCenter().k(v18.O2, i6cVar32, h6cVar32);
                                                            break;
                                                        } else {
                                                            j6c.H1(i6cVar32, h6cVar32, (TLRPC.TL_theme) tLObject3, ep7Var32.currentAccount, false);
                                                            ep7Var32.getNotificationCenter().k(v18.N2, i6cVar32, h6cVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            ep7Var32.getNotificationCenter().k(v18.O2, i6cVar32, h6cVar32);
                                                            break;
                                                        } else {
                                                            j6c.H1(i6cVar32, h6cVar32, (TLRPC.TL_theme) tLObject3, ep7Var32.currentAccount, false);
                                                            ep7Var32.h2(i6cVar32, h6cVar32, i6cVar32 == j6c.J);
                                                            ep7Var32.getNotificationCenter().k(v18.N2, i6cVar32, h6cVar32);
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
                        ep7Var.getConnectionsManager().sendRequest(createtheme, new RequestDelegate() { // from class: cl7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (i) {
                                    case 0:
                                        final byte b6 = 1;
                                        final ep7 ep7Var2 = ep7Var;
                                        final i6c i6cVar2 = i6cVar;
                                        final h6c h6cVar2 = h6cVar;
                                        cm.f3(new Runnable() { // from class: im7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b6;
                                                h6c h6cVar32 = h6cVar2;
                                                i6c i6cVar32 = i6cVar2;
                                                TLObject tLObject3 = tLObject2;
                                                ep7 ep7Var32 = ep7Var2;
                                                switch (b72) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            ep7Var32.getNotificationCenter().k(v18.O2, i6cVar32, h6cVar32);
                                                            break;
                                                        } else {
                                                            j6c.H1(i6cVar32, h6cVar32, (TLRPC.TL_theme) tLObject3, ep7Var32.currentAccount, false);
                                                            ep7Var32.getNotificationCenter().k(v18.N2, i6cVar32, h6cVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            ep7Var32.getNotificationCenter().k(v18.O2, i6cVar32, h6cVar32);
                                                            break;
                                                        } else {
                                                            j6c.H1(i6cVar32, h6cVar32, (TLRPC.TL_theme) tLObject3, ep7Var32.currentAccount, false);
                                                            ep7Var32.h2(i6cVar32, h6cVar32, i6cVar32 == j6c.J);
                                                            ep7Var32.getNotificationCenter().k(v18.N2, i6cVar32, h6cVar32);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b7 = 0;
                                        final ep7 ep7Var3 = ep7Var;
                                        final i6c i6cVar3 = i6cVar;
                                        final h6c h6cVar3 = h6cVar;
                                        cm.f3(new Runnable() { // from class: im7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b7;
                                                h6c h6cVar32 = h6cVar3;
                                                i6c i6cVar32 = i6cVar3;
                                                TLObject tLObject3 = tLObject2;
                                                ep7 ep7Var32 = ep7Var3;
                                                switch (b72) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            ep7Var32.getNotificationCenter().k(v18.O2, i6cVar32, h6cVar32);
                                                            break;
                                                        } else {
                                                            j6c.H1(i6cVar32, h6cVar32, (TLRPC.TL_theme) tLObject3, ep7Var32.currentAccount, false);
                                                            ep7Var32.getNotificationCenter().k(v18.N2, i6cVar32, h6cVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof TLRPC.TL_theme)) {
                                                            ep7Var32.getNotificationCenter().k(v18.O2, i6cVar32, h6cVar32);
                                                            break;
                                                        } else {
                                                            j6c.H1(i6cVar32, h6cVar32, (TLRPC.TL_theme) tLObject3, ep7Var32.currentAccount, false);
                                                            ep7Var32.h2(i6cVar32, h6cVar32, i6cVar32 == j6c.J);
                                                            ep7Var32.getNotificationCenter().k(v18.N2, i6cVar32, h6cVar32);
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
                ep7 ep7Var2 = (ep7) obj4;
                ee eeVar = (ee) obj5;
                fs1 fs1Var = (fs1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    cm.f3(new rl7((Object) ep7Var2, (Object) eeVar, (Object) fs1Var, (Object) tLObject, (Object) eVar, (Object) bundle, (byte) 22));
                    break;
                }
                break;
            case 12:
                cm.f3(new rl7(obj5, obj4, obj3, (String) obj2, tLObject, obj, (byte) 24));
                break;
            case 13:
                cm.f3(new wm7((pf8) obj5, tLObject, (String) obj4, (TLRPC.TL_secureRequiredType) obj3, (qf8) obj2, tL_error, (lu4) obj));
                break;
            case 14:
                lea leaVar = (lea) obj5;
                Activity activity = (Activity) obj4;
                ee eeVar2 = (ee) obj3;
                byte[] bArr = (byte[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tL_error != null) {
                    leaVar.f.clear();
                    cm.f3(new iea(leaVar, activity, eeVar2, (byte) 1));
                    break;
                } else {
                    cm.f3(new aaa(leaVar, activity, eeVar2, tLObject, bArr, user, (byte) 1));
                    break;
                }
            case 15:
                lea leaVar2 = (lea) obj5;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj4;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj3;
                TLRPC.Message message = (TLRPC.Message) obj2;
                ug7 ug7Var2 = (ug7) obj;
                if (tL_error == null && (decryptedMessage.action instanceof TLRPC.TL_decryptedMessageActionNotifyLayer)) {
                    TLRPC.EncryptedChat a1 = leaVar2.getMessagesController().a1(Integer.valueOf(encryptedChat.id));
                    TLRPC.EncryptedChat encryptedChat2 = a1 == null ? encryptedChat : a1;
                    byte[] bArr2 = encryptedChat2.key_hash;
                    if (bArr2 == null) {
                        byte[] bArr3 = encryptedChat2.auth_key;
                        Typeface typeface = cm.a;
                        byte[] bArr4 = new byte[16];
                        System.arraycopy(Utilities.n(bArr3), 0, bArr4, 0, 16);
                        encryptedChat2.key_hash = bArr4;
                        bArr2 = bArr4;
                    }
                    if (bArr2.length == 16) {
                        try {
                            ug7Var = ug7Var2;
                            try {
                                byte[] o = Utilities.o(r0.length, encryptedChat.auth_key);
                                byte[] bArr5 = new byte[36];
                                System.arraycopy(encryptedChat.key_hash, 0, bArr5, 0, 16);
                                System.arraycopy(o, 0, bArr5, 16, 20);
                                encryptedChat2.key_hash = bArr5;
                                leaVar2.getMessagesStorage().a2(encryptedChat2);
                            } catch (Throwable th) {
                                th = th;
                                pj4.g(th, true);
                                leaVar2.a.remove(Integer.valueOf(encryptedChat2.id));
                                int i4 = encryptedChat2.layer;
                                Typeface typeface2 = cm.a;
                                encryptedChat2.layer = (i4 & (-65536)) | v18.g2;
                                sr7 messagesStorage = leaVar2.getMessagesStorage();
                                messagesStorage.a.b(new sp7(messagesStorage, encryptedChat2, b2));
                                if (tL_error == null) {
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            ug7Var = ug7Var2;
                        }
                    } else {
                        ug7Var = ug7Var2;
                    }
                    leaVar2.a.remove(Integer.valueOf(encryptedChat2.id));
                    int i42 = encryptedChat2.layer;
                    Typeface typeface22 = cm.a;
                    encryptedChat2.layer = (i42 & (-65536)) | v18.g2;
                    sr7 messagesStorage2 = leaVar2.getMessagesStorage();
                    messagesStorage2.a.b(new sp7(messagesStorage2, encryptedChat2, b2));
                } else {
                    ug7Var = ug7Var2;
                }
                if (tL_error == null) {
                    leaVar2.getMessagesStorage().Q0(0, message);
                    cm.f3(new ay9(leaVar2, message, (byte) 23));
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
                    if (ug7Var != null) {
                        TLRPC.EncryptedFile encryptedFile = messages_sentencryptedmessage.file;
                        if (encryptedFile instanceof TLRPC.TL_encryptedFile) {
                            ug7 ug7Var3 = ug7Var;
                            TLRPC.Message message2 = ug7Var3.k;
                            TLRPC.MessageMedia messageMedia = message2.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (photo = messageMedia.photo) != null) {
                                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) y40.g(1, photo.sizes);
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
                                File file = new File(kj4.A(4), str4.concat(".jpg"));
                                leaVar2.getFileLoader().getClass();
                                file.renameTo(kj4.K(photoSize));
                                py5.z().O(str4, str5, qy5.i(photoSize, message2.media.photo), true);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(message2);
                                leaVar2.getMessagesStorage().n1(arrayList, false, true, false, 0, false, 0, 0L);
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
                                if (str6 != null && str6.startsWith(kj4.A(4).getAbsolutePath())) {
                                    File file2 = new File(message2.attachPath);
                                    kj4 fileLoader = leaVar2.getFileLoader();
                                    TLRPC.Document document4 = message2.media.document;
                                    fileLoader.getClass();
                                    if (file2.renameTo(kj4.K(document4))) {
                                        ug7Var3.z0 = ug7Var3.y0;
                                        ug7Var3.y0 = false;
                                        message2.attachPath = "";
                                    }
                                }
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(message2);
                                leaVar2.getMessagesStorage().n1(arrayList3, false, true, false, 0, false, 0, 0L);
                            }
                            i = ug7Var3.p1();
                        }
                    }
                    leaVar2.getMessagesStorage().a.b(new uf6((Object) leaVar2, (Object) message, (Object) messages_sentencryptedmessage, i, (byte) 29));
                    break;
                }
                break;
            case 16:
                cm.f3(new aaa((wia) obj5, tL_error, (TLRPC.TL_inputCheckPasswordSRP) obj4, (TLRPC.User) obj3, (TwoStepVerificationActivity) obj2, (TLRPC.TL_channels_editCreator) obj, (byte) 2));
                break;
            case 17:
                cm.f3(new aaa((noa) obj5, tLObject, (TLRPC.InputMedia) obj4, (zna) obj3, (String) obj2, (ug7) obj, (byte) 5));
                break;
            case 18:
                cm.f3(new wm7((afb) obj5, tLObject, (ug7) obj4, (TLRPC.InputInvoice) obj3, (yvc) obj2, (d51) obj, tL_error));
                break;
            case 19:
                cm.f3(new aaa((lmb) obj5, tLObject, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj, (byte) 13));
                break;
            default:
                cm.f3(new aaa((int[]) obj5, tLObject, (ep7) obj4, (TLRPC.User[]) obj3, (did) obj2, (w72) obj, (byte) 19));
                break;
        }
    }

    public /* synthetic */ hp0(ep7 ep7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
    }

    public /* synthetic */ hp0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
