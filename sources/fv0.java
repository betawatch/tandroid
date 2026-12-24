// default package

import android.app.Activity;
import android.os.SystemClock;
import android.util.LongSparseArray;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_sendVerifyPhoneCode;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_getAttachedStickers;
import org.telegram.tlgen.TLMethod_messages_getStickers;
import org.telegram.tlgen.TLMethod_messages_requestEncryption;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fv0(cp6 cp6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = cp6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                bm.g3(new di7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                vw0 vw0Var = (vw0) obj4;
                vw0Var.getClass();
                bm.g3(new gg7((Object) vw0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
                break;
            case 2:
                ah1 ah1Var = (ah1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                de deVar = (de) obj;
                fh1 fh1Var = ah1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (fh1Var.B0 == null) {
                            fh1Var.B0 = new HashMap();
                        }
                        fh1Var.B0.put(Long.valueOf(user.id), user);
                    }
                }
                bm.g3(new di7((Object) ah1Var, (Object) tL_chatInviteExported, (Object) tL_messages_exportedChatInvite, (Object) zArr, (Object) deVar, (byte) 14));
                break;
            case 3:
                bm.g3(new hp1((oc2) obj4, (de[]) obj3, (TLRPC.Chat) obj2, (uj5) obj, (byte) 8));
                break;
            case 4:
                bm.g3(new di7((byte) 23, obj4, obj3, obj2, obj, tL_error));
                break;
            case 5:
                bm.g3(new di7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 29));
                break;
            case 6:
                bm.g3(new gg7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 11));
                break;
            case 7:
                qk6 qk6Var = (qk6) obj4;
                pk6 pk6Var = (pk6) obj3;
                int[] iArr = (int[]) obj2;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        qk6Var.b.remove(pk6Var);
                        qk6Var.a.l(pk6Var.a);
                        qk6Var.l(pk6Var, 1);
                        qk6Var.G.delete(iArr[0]);
                        bm.g3(new lk6(qk6Var, pk6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((tLMethod_messages_editMessage.flags & 8) != 0) {
                        pk6Var.g = tLMethod_messages_editMessage.media.proximity_notification_radius;
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < updates.updates.size()) {
                        TLRPC.Update update = updates.updates.get(i2);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            pk6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            pk6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        qk6Var.l(pk6Var, 0);
                    }
                    qk6Var.getMessagesController().b4(updates, false);
                    break;
                }
                break;
            case 8:
                cp6 cp6Var = (cp6) obj4;
                cp6Var.getClass();
                bm.g3(new n25((byte) 16, (Object) cp6Var, obj2, obj, obj3, tL_error));
                break;
            case 9:
                bm.g3(new gg7((u87) obj4, (String) obj2, tL_error, tLObject, (pk7) obj3, (en7) obj));
                break;
            case 10:
                pk7 pk7Var = (pk7) obj4;
                j0c j0cVar = (j0c) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = o9d.e(j0cVar.b);
                if (wallPaper != null) {
                    try {
                        uf4 fileLoader = pk7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        bm.E(e, uf4.M(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                bm.g3(new gg7((Object) pk7Var, (Object) wallPaper, (Object) tL_wallPaperSettings, (Object) j0cVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                pk7 pk7Var2 = (pk7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        pk7Var2.i0(chat, user2, chat2, i3);
                    }
                    pk7Var2.Y3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    break;
                }
                break;
            case 12:
                bm.g3(new gg7(obj4, obj3, (Object) tLObject, (Object) tL_error, obj, obj2, (byte) 25));
                break;
            case 13:
                bm.g3(new gg7((jb8) obj4, tL_error, (String) obj2, (qa8) obj3, tLObject, (TLMethod_account_sendVerifyPhoneCode) obj));
                break;
            case 14:
                bm.g3(new ht7(obj4, tL_error, obj3, obj2, (TLObject) obj, (byte) 2));
                break;
            case 15:
                bm.g3(new ht7((byte) 5, obj4, obj3, obj2, obj, tL_error));
                break;
            case 16:
                bm.g3(new ht7(obj4, tL_error, obj3, obj2, (TLObject) obj, (byte) 9));
                break;
            case 17:
                bm.g3(new gg7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 27));
                break;
            case 18:
                bm.g3(new ht7((Object) tLObject, obj4, obj3, obj2, obj, (byte) 19));
                break;
            case 19:
                q8a q8aVar = (q8a) obj4;
                Activity activity = (Activity) obj3;
                de deVar2 = (de) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            bm.g3(new bj7(activity, deVar2, (byte) 1));
                            break;
                        } else {
                            en7 messagesStorage = q8aVar.getMessagesStorage();
                            byte[] bArr2 = messages_dhconfig.p;
                            messagesStorage.I();
                            messagesStorage.y = bArr2;
                            en7 messagesStorage2 = q8aVar.getMessagesStorage();
                            int i5 = messages_dhconfig.g;
                            messagesStorage2.I();
                            messagesStorage2.E = i5;
                            en7 messagesStorage3 = q8aVar.getMessagesStorage();
                            int i6 = messages_dhconfig.version;
                            messagesStorage3.I();
                            messagesStorage3.x = i6;
                            en7 messagesStorage4 = q8aVar.getMessagesStorage();
                            en7 messagesStorage5 = q8aVar.getMessagesStorage();
                            messagesStorage5.I();
                            int i7 = messagesStorage5.x;
                            en7 messagesStorage6 = q8aVar.getMessagesStorage();
                            messagesStorage6.I();
                            int i8 = messagesStorage6.E;
                            en7 messagesStorage7 = q8aVar.getMessagesStorage();
                            messagesStorage7.I();
                            messagesStorage4.a.b(new cr1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    q8aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(r0.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    en7 messagesStorage8 = q8aVar.getMessagesStorage();
                    messagesStorage8.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLMethod_messages_requestEncryption tLMethod_messages_requestEncryption = new TLMethod_messages_requestEncryption();
                    tLMethod_messages_requestEncryption.g_a = byteArray;
                    tLMethod_messages_requestEncryption.user_id = q8aVar.getMessagesController().s1(user3);
                    tLMethod_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    q8aVar.getConnectionsManager().sendRequest(tLMethod_messages_requestEncryption, new po0((Object) q8aVar, (Object) activity, (Object) deVar2, (Object) bArr3, (Object) user3, (byte) 13), 2);
                    break;
                } else {
                    q8aVar.f.clear();
                    bm.g3(new n8a(q8aVar, activity, deVar2, false ? 1 : 0));
                    break;
                }
            case 20:
                pia piaVar = (pia) obj4;
                fc7 fc7Var = (fc7) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                kp6 kp6Var = piaVar.x;
                if (tL_error == null) {
                    kp6Var.k(fc7Var.H1(), 0L);
                    piaVar.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    kp6Var.k(fc7Var.H1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                bm.g3(new za9(piaVar, str2, runnable, (byte) 23));
                break;
            case 21:
                o6b o6bVar = (o6b) obj4;
                o6bVar.getClass();
                bm.g3(new f4a(o6bVar, tLObject, (CharSequence) obj3, (TL_stars.TL_starGiftUnique) obj2, (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj, tL_error, (byte) 6));
                break;
            case 22:
                bm.g3(new f4a((o6b) obj4, tLObject, (e35[]) obj3, (Long) obj2, (dra) obj, tL_error, (byte) 7));
                break;
            case 23:
                bm.g3(new y7b((a9b) obj4, (de) obj3, tLObject, (TL_stars.InputSavedStarGift) obj2, (cqc) obj, (byte) 4));
                break;
            case 24:
                bm.g3(new f4a((a9b) obj4, tLObject, (fc7) obj3, (TLRPC.TL_inputInvoiceMessage) obj2, (ep1) obj, tL_error, (byte) 11));
                break;
            case 25:
                q8b q8bVar = (q8b) obj4;
                q8bVar.getClass();
                bm.g3(new f4a(q8bVar, tLObject, (TL_stars.TL_starGiftCollection) obj3, (r8b) obj2, (cqc) obj, tL_error, (byte) 12));
                break;
            case 26:
                ol8 ol8Var = (ol8) obj4;
                TLMethod_messages_getAttachedStickers tLMethod_messages_getAttachedStickers = (TLMethod_messages_getAttachedStickers) obj2;
                nwa nwaVar = (nwa) obj;
                if (tL_error != null && vg4.r(tL_error.text) && obj3 != null) {
                    vg4.n(ol8Var.a).u(new Object[]{tLMethod_messages_getAttachedStickers, nwaVar}, obj3);
                    break;
                } else {
                    nwaVar.run(tLObject, tL_error);
                    break;
                }
            case 27:
                bm.g3(new y7b((tgb) obj4, (TLMethod_messages_getStickers) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 6));
                break;
            default:
                hkb hkbVar = (hkb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLMethod_messages_getAttachedStickers tLMethod_messages_getAttachedStickers2 = (TLMethod_messages_getAttachedStickers) obj2;
                mca mcaVar = (mca) obj;
                if (tL_error != null && vg4.r(tL_error.text) && storyItem != null) {
                    vg4.n(hkbVar.a).u(new Object[]{tLMethod_messages_getAttachedStickers2, mcaVar}, storyItem);
                    break;
                } else {
                    mcaVar.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ fv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ fv0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public /* synthetic */ fv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
