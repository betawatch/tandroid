// default package

import android.app.Activity;
import android.os.SystemClock;
import java.io.File;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jv0(nn6 nn6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = nn6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite = null;
        byte b2 = 1;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                am.f3(new vf7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                zw0 zw0Var = (zw0) obj4;
                zw0Var.getClass();
                am.f3(new ze7((Object) zw0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
                break;
            case 2:
                ah1 ah1Var = (ah1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                ce ceVar = (ce) obj;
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
                am.f3(new vf7((Object) ah1Var, (Object) tL_chatInviteExported, (Object) tL_messages_exportedChatInvite, (Object) zArr, (Object) ceVar, (byte) 14));
                break;
            case 3:
                am.f3(new lp1((kc2) obj4, (ce[]) obj3, (TLRPC.Chat) obj2, (ji5) obj, (byte) 8));
                break;
            case 4:
                am.f3(new vf7(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 23));
                break;
            case 5:
                am.f3(new vf7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 28));
                break;
            case 6:
                am.f3(new ze7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 7:
                dj6 dj6Var = (dj6) obj4;
                cj6 cj6Var = (cj6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        dj6Var.b.remove(cj6Var);
                        dj6Var.a.l(cj6Var.a);
                        dj6Var.l(cj6Var, 1);
                        dj6Var.G.delete(iArr[0]);
                        am.f3(new yi6(dj6Var, cj6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((tL_messages_editMessage.flags & 8) != 0) {
                        cj6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < updates.updates.size()) {
                        TLRPC.Update update = updates.updates.get(i2);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            cj6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            cj6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        dj6Var.l(cj6Var, 0);
                    }
                    dj6Var.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 8:
                nn6 nn6Var = (nn6) obj4;
                nn6Var.getClass();
                am.f3(new v15((byte) 15, (Object) nn6Var, obj2, obj, obj3, tL_error));
                break;
            case 9:
                am.f3(new ze7((r67) obj4, (String) obj2, tL_error, tLObject, (li7) obj3, (zk7) obj));
                break;
            case 10:
                li7 li7Var = (li7) obj4;
                dwb dwbVar = (dwb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = a4d.e(dwbVar.b);
                if (wallPaper != null) {
                    try {
                        gf4 fileLoader = li7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        am.E(e, gf4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                am.f3(new ze7((Object) li7Var, (Object) wallPaper, (Object) tL_wallPaperSettings, (Object) dwbVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                li7 li7Var2 = (li7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        li7Var2.i0(chat, user2, chat2, i3);
                    }
                    li7Var2.W3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    break;
                }
                break;
            case 12:
                am.f3(new ze7(obj4, obj3, (Object) tLObject, (Object) tL_error, obj, obj2, (byte) 24));
                break;
            case 13:
                am.f3(new ze7((m88) obj4, tL_error, (String) obj2, (t78) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                break;
            case 14:
                am.f3(new w78(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 0));
                break;
            case 15:
                am.f3(new w78((byte) 3, obj4, obj3, obj2, obj, tL_error));
                break;
            case 16:
                am.f3(new w78(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 7));
                break;
            case 17:
                am.f3(new ze7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 26));
                break;
            case 18:
                am.f3(new w78((Object) tLObject, obj4, obj3, obj2, obj, (byte) 17));
                break;
            case 19:
                l5a l5aVar = (l5a) obj4;
                Activity activity = (Activity) obj3;
                ce ceVar2 = (ce) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            am.f3(new vg7(activity, ceVar2, b2));
                            break;
                        } else {
                            zk7 messagesStorage = l5aVar.getMessagesStorage();
                            byte[] bArr2 = messages_dhconfig.p;
                            messagesStorage.I();
                            messagesStorage.y = bArr2;
                            zk7 messagesStorage2 = l5aVar.getMessagesStorage();
                            int i5 = messages_dhconfig.g;
                            messagesStorage2.I();
                            messagesStorage2.E = i5;
                            zk7 messagesStorage3 = l5aVar.getMessagesStorage();
                            int i6 = messages_dhconfig.version;
                            messagesStorage3.I();
                            messagesStorage3.x = i6;
                            zk7 messagesStorage4 = l5aVar.getMessagesStorage();
                            zk7 messagesStorage5 = l5aVar.getMessagesStorage();
                            messagesStorage5.I();
                            int i7 = messagesStorage5.x;
                            zk7 messagesStorage6 = l5aVar.getMessagesStorage();
                            messagesStorage6.I();
                            int i8 = messagesStorage6.E;
                            zk7 messagesStorage7 = l5aVar.getMessagesStorage();
                            messagesStorage7.I();
                            messagesStorage4.a.b(new kr1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    l5aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(r0.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    zk7 messagesStorage8 = l5aVar.getMessagesStorage();
                    messagesStorage8.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = l5aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    l5aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new ro0((Object) l5aVar, (Object) activity, (Object) ceVar2, (Object) bArr3, (Object) user3, (byte) 14), 2);
                    break;
                } else {
                    l5aVar.f.clear();
                    am.f3(new h5a(l5aVar, activity, ceVar2, false ? 1 : 0));
                    break;
                }
            case 20:
                ifa ifaVar = (ifa) obj4;
                ca7 ca7Var = (ca7) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                vn6 vn6Var = ifaVar.x;
                if (tL_error == null) {
                    vn6Var.k(ca7Var.E1(), 0L);
                    ifaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    vn6Var.k(ca7Var.E1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                am.f3(new ep9((Object) ifaVar, str2, (Object) runnable, (byte) 15));
                break;
            case 21:
                am.f3(new i5a(obj4, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 6));
                break;
            case 22:
                d3b d3bVar = (d3b) obj4;
                d3bVar.getClass();
                am.f3(new i5a((Object) d3bVar, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 5));
                break;
            case 23:
                am.f3(new y4b(obj4, obj3, tLObject, obj2, obj, (byte) 2));
                break;
            case 24:
                am.f3(new i5a(obj4, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 25:
                e5b e5bVar = (e5b) obj4;
                e5bVar.getClass();
                am.f3(new i5a((Object) e5bVar, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 11));
                break;
            case 26:
                ri8 ri8Var = (ri8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                g1b g1bVar = (g1b) obj;
                if (tL_error != null && hg4.r(tL_error.text) && obj3 != null) {
                    hg4.n(ri8Var.a).u(new Object[]{tL_messages_getAttachedStickers, g1bVar}, obj3);
                    break;
                } else {
                    g1bVar.run(tLObject, tL_error);
                    break;
                }
            case 27:
                am.f3(new y4b(obj4, obj3, tLObject, obj2, obj, (byte) 4));
                break;
            default:
                kgb kgbVar = (kgb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                lu9 lu9Var = (lu9) obj;
                if (tL_error != null && hg4.r(tL_error.text) && storyItem != null) {
                    hg4.n(kgbVar.a).u(new Object[]{tL_messages_getAttachedStickers2, lu9Var}, storyItem);
                    break;
                } else {
                    lu9Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ jv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ jv0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public /* synthetic */ jv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
