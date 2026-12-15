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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class jv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jv0(io6 io6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = io6Var;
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
                bm.f3(new sg7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                zw0 zw0Var = (zw0) obj4;
                zw0Var.getClass();
                bm.f3(new wf7((Object) zw0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
                break;
            case 2:
                dh1 dh1Var = (dh1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                de deVar = (de) obj;
                ih1 ih1Var = dh1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (ih1Var.B0 == null) {
                            ih1Var.B0 = new HashMap();
                        }
                        ih1Var.B0.put(Long.valueOf(user.id), user);
                    }
                }
                bm.f3(new sg7((Object) dh1Var, (Object) tL_chatInviteExported, (Object) tL_messages_exportedChatInvite, (Object) zArr, (Object) deVar, (byte) 14));
                break;
            case 3:
                bm.f3(new kp1((pc2) obj4, (de[]) obj3, (TLRPC.Chat) obj2, (ej5) obj, (byte) 8));
                break;
            case 4:
                bm.f3(new sg7(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 23));
                break;
            case 5:
                bm.f3(new sg7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 28));
                break;
            case 6:
                bm.f3(new wf7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 7:
                zj6 zj6Var = (zj6) obj4;
                yj6 yj6Var = (yj6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        zj6Var.b.remove(yj6Var);
                        zj6Var.a.l(yj6Var.a);
                        zj6Var.l(yj6Var, 1);
                        zj6Var.G.delete(iArr[0]);
                        bm.f3(new uj6(zj6Var, yj6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((tL_messages_editMessage.flags & 8) != 0) {
                        yj6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < updates.updates.size()) {
                        TLRPC.Update update = updates.updates.get(i2);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            yj6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            yj6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        zj6Var.l(yj6Var, 0);
                    }
                    zj6Var.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 8:
                io6 io6Var = (io6) obj4;
                io6Var.getClass();
                bm.f3(new j25((byte) 15, (Object) io6Var, obj2, obj, obj3, tL_error));
                break;
            case 9:
                bm.f3(new wf7((m77) obj4, (String) obj2, tL_error, tLObject, (ij7) obj3, (wl7) obj));
                break;
            case 10:
                ij7 ij7Var = (ij7) obj4;
                qxb qxbVar = (qxb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = t5d.e(qxbVar.b);
                if (wallPaper != null) {
                    try {
                        uf4 fileLoader = ij7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        bm.E(e, uf4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                bm.f3(new wf7((Object) ij7Var, (Object) wallPaper, (Object) tL_wallPaperSettings, (Object) qxbVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                ij7 ij7Var2 = (ij7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        ij7Var2.i0(chat, user2, chat2, i3);
                    }
                    ij7Var2.W3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    break;
                }
                break;
            case 12:
                bm.f3(new wf7(obj4, obj3, (Object) tLObject, (Object) tL_error, obj, obj2, (byte) 24));
                break;
            case 13:
                bm.f3(new wf7((o98) obj4, tL_error, (String) obj2, (u88) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                break;
            case 14:
                bm.f3(new y88(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 0));
                break;
            case 15:
                bm.f3(new y88((byte) 3, obj4, obj3, obj2, obj, tL_error));
                break;
            case 16:
                bm.f3(new y88(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 7));
                break;
            case 17:
                bm.f3(new wf7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 26));
                break;
            case 18:
                bm.f3(new y88((Object) tLObject, obj4, obj3, obj2, obj, (byte) 17));
                break;
            case 19:
                p6a p6aVar = (p6a) obj4;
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
                            bm.f3(new sh7(activity, deVar2, b2));
                            break;
                        } else {
                            wl7 messagesStorage = p6aVar.getMessagesStorage();
                            byte[] bArr2 = messages_dhconfig.p;
                            messagesStorage.I();
                            messagesStorage.y = bArr2;
                            wl7 messagesStorage2 = p6aVar.getMessagesStorage();
                            int i5 = messages_dhconfig.g;
                            messagesStorage2.I();
                            messagesStorage2.E = i5;
                            wl7 messagesStorage3 = p6aVar.getMessagesStorage();
                            int i6 = messages_dhconfig.version;
                            messagesStorage3.I();
                            messagesStorage3.x = i6;
                            wl7 messagesStorage4 = p6aVar.getMessagesStorage();
                            wl7 messagesStorage5 = p6aVar.getMessagesStorage();
                            messagesStorage5.I();
                            int i7 = messagesStorage5.x;
                            wl7 messagesStorage6 = p6aVar.getMessagesStorage();
                            messagesStorage6.I();
                            int i8 = messagesStorage6.E;
                            wl7 messagesStorage7 = p6aVar.getMessagesStorage();
                            messagesStorage7.I();
                            messagesStorage4.a.b(new ir1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    p6aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(r0.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    wl7 messagesStorage8 = p6aVar.getMessagesStorage();
                    messagesStorage8.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = p6aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    p6aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new ro0((Object) p6aVar, (Object) activity, (Object) deVar2, (Object) bArr3, (Object) user3, (byte) 14), 2);
                    break;
                } else {
                    p6aVar.f.clear();
                    bm.f3(new l6a(p6aVar, activity, deVar2, false ? 1 : 0));
                    break;
                }
            case 20:
                nga ngaVar = (nga) obj4;
                xa7 xa7Var = (xa7) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                ro6 ro6Var = ngaVar.x;
                if (tL_error == null) {
                    ro6Var.k(xa7Var.E1(), 0L);
                    ngaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    ro6Var.k(xa7Var.E1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                bm.f3(new aq9((Object) ngaVar, (Object) str2, (Object) runnable, (byte) 17));
                break;
            case 21:
                bm.f3(new m6a(obj4, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 6));
                break;
            case 22:
                p4b p4bVar = (p4b) obj4;
                p4bVar.getClass();
                bm.f3(new m6a((Object) p4bVar, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 5));
                break;
            case 23:
                bm.f3(new k6b(obj4, obj3, tLObject, obj2, obj, (byte) 2));
                break;
            case 24:
                bm.f3(new m6a(obj4, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 25:
                q6b q6bVar = (q6b) obj4;
                q6bVar.getClass();
                bm.f3(new m6a((Object) q6bVar, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 11));
                break;
            case 26:
                sj8 sj8Var = (sj8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                q2b q2bVar = (q2b) obj;
                if (tL_error != null && vg4.r(tL_error.text) && obj3 != null) {
                    vg4.n(sj8Var.a).u(new Object[]{tL_messages_getAttachedStickers, q2bVar}, obj3);
                    break;
                } else {
                    q2bVar.run(tLObject, tL_error);
                    break;
                }
            case 27:
                bm.f3(new k6b(obj4, obj3, tLObject, obj2, obj, (byte) 4));
                break;
            default:
                whb whbVar = (whb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                rv9 rv9Var = (rv9) obj;
                if (tL_error != null && vg4.r(tL_error.text) && storyItem != null) {
                    vg4.n(whbVar.a).u(new Object[]{tL_messages_getAttachedStickers2, rv9Var}, storyItem);
                    break;
                } else {
                    rv9Var.run(tLObject, tL_error);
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
