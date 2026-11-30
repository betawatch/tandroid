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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class au0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ au0(ak6 ak6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = ak6Var;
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
                hl.d3(new vc7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                rv0 rv0Var = (rv0) obj4;
                rv0Var.getClass();
                hl.d3(new ib7((Object) rv0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
                break;
            case 2:
                tf1 tf1Var = (tf1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                id idVar = (id) obj;
                yf1 yf1Var = tf1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (yf1Var.B0 == null) {
                            yf1Var.B0 = new HashMap();
                        }
                        yf1Var.B0.put(Long.valueOf(user.id), user);
                    }
                }
                hl.d3(new vc7((Object) tf1Var, (Object) tL_chatInviteExported, (Object) tL_messages_exportedChatInvite, (Object) zArr, (Object) idVar, (byte) 14));
                break;
            case 3:
                hl.d3(new co1((va2) obj4, (id[]) obj3, (TLRPC.Chat) obj2, (ze5) obj, (byte) 8));
                break;
            case 4:
                hl.d3(new vc7(obj4, tL_error, obj3, obj2, obj, (byte) 23));
                break;
            case 5:
                hl.d3(new vc7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 28));
                break;
            case 6:
                hl.d3(new ib7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 7:
                rf6 rf6Var = (rf6) obj4;
                qf6 qf6Var = (qf6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        rf6Var.b.remove(qf6Var);
                        rf6Var.a.l(qf6Var.a);
                        rf6Var.l(qf6Var, 1);
                        rf6Var.G.delete(iArr[0]);
                        hl.d3(new mf6(rf6Var, qf6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((tL_messages_editMessage.flags & 8) != 0) {
                        qf6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < updates.updates.size()) {
                        TLRPC.Update update = updates.updates.get(i2);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            qf6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            qf6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        rf6Var.l(qf6Var, 0);
                    }
                    rf6Var.getMessagesController().Y3(updates, false);
                    break;
                }
                break;
            case 8:
                ak6 ak6Var = (ak6) obj4;
                ak6Var.getClass();
                hl.d3(new ly4((Object) ak6Var, tL_error, obj2, obj, obj3, (byte) 15));
                break;
            case 9:
                hl.d3(new ib7((q37) obj4, (String) obj2, tL_error, tLObject, (ef7) obj3, (uh7) obj));
                break;
            case 10:
                ef7 ef7Var = (ef7) obj4;
                srb srbVar = (srb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = tzc.e(srbVar.b);
                if (wallPaper != null) {
                    try {
                        zc4 fileLoader = ef7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        hl.E(e, zc4.K(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                hl.d3(new ib7((Object) ef7Var, (Object) wallPaper, (Object) tL_wallPaperSettings, (Object) srbVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                ef7 ef7Var2 = (ef7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        ef7Var2.i0(chat, user2, chat2, i3);
                    }
                    ef7Var2.V3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    break;
                }
                break;
            case 12:
                hl.d3(new ib7((g48) obj4, tL_error, (String) obj2, (o38) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                break;
            case 13:
                hl.d3(new fs7((r38) obj4, tL_error, (qg7) obj3, (wn4) obj2, (TL_account.verifyEmail) obj, (byte) 1));
                break;
            case 14:
                hl.d3(new fs7((t98) obj4, (pcb) obj3, tL_error, (TL_stories.StoryItem) obj2, (sdb) obj, (byte) 4));
                break;
            case 15:
                hl.d3(new fs7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 8));
                break;
            case 16:
                hl.d3(new ib7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 25));
                break;
            case 17:
                o1a o1aVar = (o1a) obj4;
                Activity activity = (Activity) obj3;
                id idVar2 = (id) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            hl.d3(new qd7(activity, idVar2, (byte) 1));
                            break;
                        } else {
                            uh7 messagesStorage = o1aVar.getMessagesStorage();
                            byte[] bArr2 = messages_dhconfig.p;
                            messagesStorage.I();
                            messagesStorage.y = bArr2;
                            uh7 messagesStorage2 = o1aVar.getMessagesStorage();
                            int i5 = messages_dhconfig.g;
                            messagesStorage2.I();
                            messagesStorage2.E = i5;
                            uh7 messagesStorage3 = o1aVar.getMessagesStorage();
                            int i6 = messages_dhconfig.version;
                            messagesStorage3.I();
                            messagesStorage3.x = i6;
                            uh7 messagesStorage4 = o1aVar.getMessagesStorage();
                            uh7 messagesStorage5 = o1aVar.getMessagesStorage();
                            messagesStorage5.I();
                            int i7 = messagesStorage5.x;
                            uh7 messagesStorage6 = o1aVar.getMessagesStorage();
                            messagesStorage6.I();
                            int i8 = messagesStorage6.E;
                            uh7 messagesStorage7 = o1aVar.getMessagesStorage();
                            messagesStorage7.I();
                            messagesStorage4.a.c(new cq1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    o1aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(r0.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    uh7 messagesStorage8 = o1aVar.getMessagesStorage();
                    messagesStorage8.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = o1aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    o1aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new in0((Object) o1aVar, (Object) activity, (Object) idVar2, (Object) bArr3, (Object) user3, (byte) 14), 2);
                    break;
                } else {
                    o1aVar.f.clear();
                    hl.d3(new l1a(o1aVar, activity, idVar2, false ? 1 : 0));
                    break;
                }
            case 18:
                kba kbaVar = (kba) obj4;
                a77 a77Var = (a77) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                ik6 ik6Var = kbaVar.x;
                if (tL_error == null) {
                    ik6Var.k(a77Var.D1(), 0L);
                    kbaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    ik6Var.k(a77Var.D1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                hl.d3(new oq9((Object) kbaVar, (Object) str2, (Object) runnable, (byte) 13));
                break;
            case 19:
                hl.d3(new k5a(obj4, tLObject, obj3, obj2, obj, tL_error, (byte) 5));
                break;
            case 20:
                sya syaVar = (sya) obj4;
                syaVar.getClass();
                hl.d3(new k5a((Object) syaVar, tLObject, obj3, obj2, obj, tL_error, (byte) 4));
                break;
            case 21:
                hl.d3(new o0b((e1b) obj4, (id) obj3, tLObject, (TL_stars.InputSavedStarGift) obj2, (ngc) obj, (byte) 1));
                break;
            case 22:
                hl.d3(new k5a(obj4, tLObject, obj3, obj2, obj, tL_error, (byte) 9));
                break;
            case 23:
                t0b t0bVar = (t0b) obj4;
                t0bVar.getClass();
                hl.d3(new k5a((Object) t0bVar, tLObject, obj3, obj2, obj, tL_error, (byte) 10));
                break;
            case 24:
                me8 me8Var = (me8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                bwa bwaVar = (bwa) obj;
                if (tL_error != null && zd4.r(tL_error.text) && obj3 != null) {
                    zd4.n(me8Var.a).u(new Object[]{tL_messages_getAttachedStickers, bwaVar}, obj3);
                    break;
                } else {
                    bwaVar.run(tLObject, tL_error);
                    break;
                }
            case 25:
                hl.d3(new o0b((v8b) obj4, (TLRPC.TL_messages_getStickers) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 3));
                break;
            default:
                zbb zbbVar = (zbb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                pt9 pt9Var = (pt9) obj;
                if (tL_error != null && zd4.r(tL_error.text) && storyItem != null) {
                    zd4.n(zbbVar.a).u(new Object[]{tL_messages_getAttachedStickers2, pt9Var}, storyItem);
                    break;
                } else {
                    pt9Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ au0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ au0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public /* synthetic */ au0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
