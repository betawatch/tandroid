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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ av0(rj6 rj6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = rj6Var;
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
                hm.c3(new pc7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                qw0 qw0Var = (qw0) obj4;
                qw0Var.getClass();
                hm.c3(new cb7((kp7) qw0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
                break;
            case 2:
                rg1 rg1Var = (rg1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                ie ieVar = (ie) obj;
                wg1 wg1Var = rg1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (wg1Var.B0 == null) {
                            wg1Var.B0 = new HashMap();
                        }
                        wg1Var.B0.put(Long.valueOf(user.id), user);
                    }
                }
                hm.c3(new pc7((Object) rg1Var, (Object) tL_chatInviteExported, (Object) tL_messages_exportedChatInvite, (Object) zArr, (Object) ieVar, (byte) 14));
                break;
            case 3:
                hm.c3(new bp1((rb2) obj4, (ie[]) obj3, (TLRPC.Chat) obj2, (re5) obj, (byte) 8));
                break;
            case 4:
                hm.c3(new pc7(obj4, tL_error, obj3, obj2, obj, (byte) 23));
                break;
            case 5:
                hm.c3(new pc7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 28));
                break;
            case 6:
                hm.c3(new cb7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 9));
                break;
            case 7:
                hf6 hf6Var = (hf6) obj4;
                gf6 gf6Var = (gf6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        hf6Var.b.remove(gf6Var);
                        hf6Var.a.l(gf6Var.a);
                        hf6Var.l(gf6Var, 1);
                        hf6Var.G.delete(iArr[0]);
                        hm.c3(new cf6(hf6Var, gf6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((tL_messages_editMessage.flags & 8) != 0) {
                        gf6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < updates.updates.size()) {
                        TLRPC.Update update = updates.updates.get(i2);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            gf6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            gf6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        hf6Var.l(gf6Var, 0);
                    }
                    hf6Var.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 8:
                rj6 rj6Var = (rj6) obj4;
                rj6Var.getClass();
                hm.c3(new my4((Object) rj6Var, tL_error, obj2, obj, obj3, (byte) 15));
                break;
            case 9:
                hm.c3(new cb7((i37) obj4, (String) obj2, tL_error, tLObject, (ye7) obj3, (nh7) obj));
                break;
            case 10:
                ye7 ye7Var = (ye7) obj4;
                vqb vqbVar = (vqb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = lyc.e(vqbVar.b);
                if (wallPaper != null) {
                    try {
                        ad4 fileLoader = ye7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        hm.E(e, ad4.J(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                hm.c3(new cb7((Object) ye7Var, (Object) wallPaper, (Object) tL_wallPaperSettings, (Object) vqbVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                ye7 ye7Var2 = (ye7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        ye7Var2.i0(chat, user2, chat2, i3);
                    }
                    ye7Var2.W3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    break;
                }
                break;
            case 12:
                hm.c3(new cb7((j38) obj4, tL_error, (String) obj2, (r28) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                break;
            case 13:
                hm.c3(new hr7((u28) obj4, tL_error, (c97) obj3, (do4) obj2, (TL_account.verifyEmail) obj, (byte) 1));
                break;
            case 14:
                hm.c3(new hr7((x88) obj4, (wbb) obj3, tL_error, (TL_stories.StoryItem) obj2, (ucb) obj, (byte) 4));
                break;
            case 15:
                hm.c3(new hr7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 8));
                break;
            case 16:
                hm.c3(new cb7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 21));
                break;
            case 17:
                p0a p0aVar = (p0a) obj4;
                Activity activity = (Activity) obj3;
                ie ieVar2 = (ie) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            hm.c3(new kd7(activity, ieVar2, (byte) 1));
                            break;
                        } else {
                            nh7 messagesStorage = p0aVar.getMessagesStorage();
                            byte[] bArr2 = messages_dhconfig.p;
                            messagesStorage.I();
                            messagesStorage.y = bArr2;
                            nh7 messagesStorage2 = p0aVar.getMessagesStorage();
                            int i5 = messages_dhconfig.g;
                            messagesStorage2.I();
                            messagesStorage2.E = i5;
                            nh7 messagesStorage3 = p0aVar.getMessagesStorage();
                            int i6 = messages_dhconfig.version;
                            messagesStorage3.I();
                            messagesStorage3.x = i6;
                            nh7 messagesStorage4 = p0aVar.getMessagesStorage();
                            nh7 messagesStorage5 = p0aVar.getMessagesStorage();
                            messagesStorage5.I();
                            int i7 = messagesStorage5.x;
                            nh7 messagesStorage6 = p0aVar.getMessagesStorage();
                            messagesStorage6.I();
                            int i8 = messagesStorage6.E;
                            nh7 messagesStorage7 = p0aVar.getMessagesStorage();
                            messagesStorage7.I();
                            messagesStorage4.a.c(new ar1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    p0aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(r0.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    nh7 messagesStorage8 = p0aVar.getMessagesStorage();
                    messagesStorage8.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = p0aVar.getMessagesController().r1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    p0aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new io0((Object) p0aVar, (Object) activity, (Object) ieVar2, (Object) bArr3, (Object) user3, (byte) 13), 2);
                    break;
                } else {
                    p0aVar.f.clear();
                    hm.c3(new m0a(p0aVar, activity, ieVar2, false ? 1 : 0));
                    break;
                }
            case 18:
                jaa jaaVar = (jaa) obj4;
                s67 s67Var = (s67) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                zj6 zj6Var = jaaVar.x;
                if (tL_error == null) {
                    zj6Var.k(s67Var.D1(), 0L);
                    jaaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    zj6Var.k(s67Var.D1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                hm.c3(new cu9((Object) jaaVar, (Object) str2, (Object) runnable, (byte) 7));
                break;
            case 19:
                hm.c3(new zua((sxa) obj4, tLObject, (uy4[]) obj3, (Long) obj2, (cu9) obj, tL_error, (byte) 1));
                break;
            case 20:
                sxa sxaVar = (sxa) obj4;
                sxaVar.getClass();
                hm.c3(new zua(sxaVar, tLObject, (CharSequence) obj3, (TL_stars.TL_starGiftUnique) obj2, (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj, tL_error, (byte) 0));
                break;
            case 21:
                hm.c3(new pza((e0b) obj4, (ie) obj3, tLObject, (TL_stars.InputSavedStarGift) obj2, (rfc) obj, (byte) 1));
                break;
            case 22:
                hm.c3(new zua((e0b) obj4, tLObject, (s67) obj3, (TLRPC.TL_inputInvoiceMessage) obj2, (zo1) obj, tL_error, (byte) 5));
                break;
            case 23:
                uza uzaVar = (uza) obj4;
                uzaVar.getClass();
                hm.c3(new zua(uzaVar, tLObject, (TL_stars.TL_starGiftCollection) obj3, (vza) obj2, (rfc) obj, tL_error, (byte) 6));
                break;
            case 24:
                od8 od8Var = (od8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                dva dvaVar = (dva) obj;
                if (tL_error != null && ae4.r(tL_error.text) && obj3 != null) {
                    ae4.n(od8Var.a).u(new Object[]{tL_messages_getAttachedStickers, dvaVar}, obj3);
                    break;
                } else {
                    dvaVar.run(tLObject, tL_error);
                    break;
                }
            case 25:
                hm.c3(new pza((v7b) obj4, (TLRPC.TL_messages_getStickers) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 3));
                break;
            default:
                zab zabVar = (zab) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                qs9 qs9Var = (qs9) obj;
                if (tL_error != null && ae4.r(tL_error.text) && storyItem != null) {
                    ae4.n(zabVar.a).u(new Object[]{tL_messages_getAttachedStickers2, qs9Var}, storyItem);
                    break;
                } else {
                    qs9Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ av0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ av0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public /* synthetic */ av0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
