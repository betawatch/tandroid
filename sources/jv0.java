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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class jv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jv0(no6 no6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = no6Var;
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
                bm.f3(new yg7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                zw0 zw0Var = (zw0) obj4;
                zw0Var.getClass();
                bm.f3(new cg7((Object) zw0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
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
                bm.f3(new yg7((Object) dh1Var, (Object) tL_chatInviteExported, (Object) tL_messages_exportedChatInvite, (Object) zArr, (Object) deVar, (byte) 14));
                break;
            case 3:
                bm.f3(new kp1((pc2) obj4, (de[]) obj3, (TLRPC.Chat) obj2, (jj5) obj, (byte) 8));
                break;
            case 4:
                bm.f3(new yg7(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 23));
                break;
            case 5:
                bm.f3(new yg7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 28));
                break;
            case 6:
                bm.f3(new cg7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 7:
                ek6 ek6Var = (ek6) obj4;
                dk6 dk6Var = (dk6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        ek6Var.b.remove(dk6Var);
                        ek6Var.a.l(dk6Var.a);
                        ek6Var.l(dk6Var, 1);
                        ek6Var.G.delete(iArr[0]);
                        bm.f3(new zj6(ek6Var, dk6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((tL_messages_editMessage.flags & 8) != 0) {
                        dk6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < updates.updates.size()) {
                        TLRPC.Update update = updates.updates.get(i2);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            dk6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            dk6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        ek6Var.l(dk6Var, 0);
                    }
                    ek6Var.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 8:
                no6 no6Var = (no6) obj4;
                no6Var.getClass();
                bm.f3(new o25((byte) 15, (Object) no6Var, obj2, obj, obj3, tL_error));
                break;
            case 9:
                bm.f3(new cg7((s77) obj4, (String) obj2, tL_error, tLObject, (oj7) obj3, (cm7) obj));
                break;
            case 10:
                oj7 oj7Var = (oj7) obj4;
                byb bybVar = (byb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = h6d.e(bybVar.b);
                if (wallPaper != null) {
                    try {
                        xf4 fileLoader = oj7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        bm.E(e, xf4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                bm.f3(new cg7((Object) oj7Var, (Object) wallPaper, (Object) tL_wallPaperSettings, (Object) bybVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                oj7 oj7Var2 = (oj7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        oj7Var2.i0(chat, user2, chat2, i3);
                    }
                    oj7Var2.W3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    break;
                }
                break;
            case 12:
                bm.f3(new cg7(obj4, obj3, (Object) tLObject, (Object) tL_error, obj, obj2, (byte) 24));
                break;
            case 13:
                bm.f3(new cg7((u98) obj4, tL_error, (String) obj2, (a98) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                break;
            case 14:
                bm.f3(new e98(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 0));
                break;
            case 15:
                bm.f3(new e98((byte) 3, obj4, obj3, obj2, obj, tL_error));
                break;
            case 16:
                bm.f3(new e98(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 7));
                break;
            case 17:
                bm.f3(new cg7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 26));
                break;
            case 18:
                bm.f3(new e98((Object) tLObject, obj4, obj3, obj2, obj, (byte) 17));
                break;
            case 19:
                v6a v6aVar = (v6a) obj4;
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
                            bm.f3(new yh7(activity, deVar2, b2));
                            break;
                        } else {
                            cm7 messagesStorage = v6aVar.getMessagesStorage();
                            byte[] bArr2 = messages_dhconfig.p;
                            messagesStorage.I();
                            messagesStorage.y = bArr2;
                            cm7 messagesStorage2 = v6aVar.getMessagesStorage();
                            int i5 = messages_dhconfig.g;
                            messagesStorage2.I();
                            messagesStorage2.E = i5;
                            cm7 messagesStorage3 = v6aVar.getMessagesStorage();
                            int i6 = messages_dhconfig.version;
                            messagesStorage3.I();
                            messagesStorage3.x = i6;
                            cm7 messagesStorage4 = v6aVar.getMessagesStorage();
                            cm7 messagesStorage5 = v6aVar.getMessagesStorage();
                            messagesStorage5.I();
                            int i7 = messagesStorage5.x;
                            cm7 messagesStorage6 = v6aVar.getMessagesStorage();
                            messagesStorage6.I();
                            int i8 = messagesStorage6.E;
                            cm7 messagesStorage7 = v6aVar.getMessagesStorage();
                            messagesStorage7.I();
                            messagesStorage4.a.b(new ir1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    v6aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(r0.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    cm7 messagesStorage8 = v6aVar.getMessagesStorage();
                    messagesStorage8.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = v6aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    v6aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new ro0((Object) v6aVar, (Object) activity, (Object) deVar2, (Object) bArr3, (Object) user3, (byte) 14), 2);
                    break;
                } else {
                    v6aVar.f.clear();
                    bm.f3(new r6a(v6aVar, activity, deVar2, false ? 1 : 0));
                    break;
                }
            case 20:
                tga tgaVar = (tga) obj4;
                db7 db7Var = (db7) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                wo6 wo6Var = tgaVar.x;
                if (tL_error == null) {
                    wo6Var.k(db7Var.E1(), 0L);
                    tgaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    wo6Var.k(db7Var.E1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                bm.f3(new hq9((Object) tgaVar, (Object) str2, (Object) runnable, (byte) 17));
                break;
            case 21:
                bm.f3(new s6a(obj4, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 6));
                break;
            case 22:
                v4b v4bVar = (v4b) obj4;
                v4bVar.getClass();
                bm.f3(new s6a((Object) v4bVar, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 5));
                break;
            case 23:
                bm.f3(new q6b(obj4, obj3, tLObject, obj2, obj, (byte) 2));
                break;
            case 24:
                bm.f3(new s6a(obj4, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 25:
                w6b w6bVar = (w6b) obj4;
                w6bVar.getClass();
                bm.f3(new s6a((Object) w6bVar, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 11));
                break;
            case 26:
                yj8 yj8Var = (yj8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                w2b w2bVar = (w2b) obj;
                if (tL_error != null && yg4.r(tL_error.text) && obj3 != null) {
                    yg4.n(yj8Var.a).u(new Object[]{tL_messages_getAttachedStickers, w2bVar}, obj3);
                    break;
                } else {
                    w2bVar.run(tLObject, tL_error);
                    break;
                }
            case 27:
                bm.f3(new q6b(obj4, obj3, tLObject, obj2, obj, (byte) 4));
                break;
            default:
                iib iibVar = (iib) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                xv9 xv9Var = (xv9) obj;
                if (tL_error != null && yg4.r(tL_error.text) && storyItem != null) {
                    yg4.n(iibVar.a).u(new Object[]{tL_messages_getAttachedStickers2, xv9Var}, storyItem);
                    break;
                } else {
                    xv9Var.run(tLObject, tL_error);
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
