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
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ev0(im6 im6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = im6Var;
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
                ul.e3(new cf7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                uw0 uw0Var = (uw0) obj4;
                uw0Var.getClass();
                ul.e3(new ge7((Object) uw0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
                break;
            case 2:
                yg1 yg1Var = (yg1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                wd wdVar = (wd) obj;
                dh1 dh1Var = yg1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (dh1Var.B0 == null) {
                            dh1Var.B0 = new HashMap();
                        }
                        dh1Var.B0.put(Long.valueOf(user.id), user);
                    }
                }
                ul.e3(new cf7((Object) yg1Var, (Object) tL_chatInviteExported, (Object) tL_messages_exportedChatInvite, (Object) zArr, (Object) wdVar, (byte) 14));
                break;
            case 3:
                ul.e3(new jp1((hc2) obj4, (wd[]) obj3, (TLRPC.Chat) obj2, (gh5) obj, (byte) 8));
                break;
            case 4:
                ul.e3(new cf7(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 23));
                break;
            case 5:
                ul.e3(new cf7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 28));
                break;
            case 6:
                ul.e3(new ge7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 7:
                zh6 zh6Var = (zh6) obj4;
                yh6 yh6Var = (yh6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        zh6Var.b.remove(yh6Var);
                        zh6Var.a.l(yh6Var.a);
                        zh6Var.l(yh6Var, 1);
                        zh6Var.G.delete(iArr[0]);
                        ul.e3(new uh6(zh6Var, yh6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((tL_messages_editMessage.flags & 8) != 0) {
                        yh6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < updates.updates.size()) {
                        TLRPC.Update update = updates.updates.get(i2);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            yh6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            yh6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        zh6Var.l(yh6Var, 0);
                    }
                    zh6Var.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 8:
                im6 im6Var = (im6) obj4;
                im6Var.getClass();
                ul.e3(new r05((byte) 15, (Object) im6Var, obj2, obj, obj3, tL_error));
                break;
            case 9:
                ul.e3(new ge7((z57) obj4, (String) obj2, tL_error, tLObject, (qh7) obj3, (gk7) obj));
                break;
            case 10:
                qh7 qh7Var = (qh7) obj4;
                mvb mvbVar = (mvb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = p3d.e(mvbVar.b);
                if (wallPaper != null) {
                    try {
                        df4 fileLoader = qh7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        ul.E(e, df4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                ul.e3(new ge7((Object) qh7Var, (Object) wallPaper, (Object) tL_wallPaperSettings, (Object) mvbVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                qh7 qh7Var2 = (qh7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        qh7Var2.i0(chat, user2, chat2, i3);
                    }
                    qh7Var2.W3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    break;
                }
                break;
            case 12:
                ul.e3(new ge7(obj4, obj3, (Object) tLObject, (Object) tL_error, obj, obj2, (byte) 24));
                break;
            case 13:
                ul.e3(new ge7((r78) obj4, tL_error, (String) obj2, (z68) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                break;
            case 14:
                ul.e3(new rv7((c78) obj4, tL_error, (k58) obj3, (et4) obj2, (TL_account.verifyEmail) obj, (byte) 1));
                break;
            case 15:
                ul.e3(new rv7((dd8) obj4, (geb) obj3, tL_error, (TL_stories.StoryItem) obj2, (mhb) obj, (byte) 4));
                break;
            case 16:
                ul.e3(new rv7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 8));
                break;
            case 17:
                ul.e3(new ge7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 26));
                break;
            case 18:
                z4a z4aVar = (z4a) obj4;
                Activity activity = (Activity) obj3;
                wd wdVar2 = (wd) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            ul.e3(new cg7(activity, wdVar2, (byte) 1));
                            break;
                        } else {
                            gk7 messagesStorage = z4aVar.getMessagesStorage();
                            byte[] bArr2 = messages_dhconfig.p;
                            messagesStorage.I();
                            messagesStorage.y = bArr2;
                            gk7 messagesStorage2 = z4aVar.getMessagesStorage();
                            int i5 = messages_dhconfig.g;
                            messagesStorage2.I();
                            messagesStorage2.E = i5;
                            gk7 messagesStorage3 = z4aVar.getMessagesStorage();
                            int i6 = messages_dhconfig.version;
                            messagesStorage3.I();
                            messagesStorage3.x = i6;
                            gk7 messagesStorage4 = z4aVar.getMessagesStorage();
                            gk7 messagesStorage5 = z4aVar.getMessagesStorage();
                            messagesStorage5.I();
                            int i7 = messagesStorage5.x;
                            gk7 messagesStorage6 = z4aVar.getMessagesStorage();
                            messagesStorage6.I();
                            int i8 = messagesStorage6.E;
                            gk7 messagesStorage7 = z4aVar.getMessagesStorage();
                            messagesStorage7.I();
                            messagesStorage4.a.b(new hr1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    z4aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(r0.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    gk7 messagesStorage8 = z4aVar.getMessagesStorage();
                    messagesStorage8.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = z4aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    z4aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new lo0((Object) z4aVar, (Object) activity, (Object) wdVar2, (Object) bArr3, (Object) user3, (byte) 14), 2);
                    break;
                } else {
                    z4aVar.f.clear();
                    ul.e3(new v4a(z4aVar, activity, wdVar2, false ? 1 : 0));
                    break;
                }
            case 19:
                vea veaVar = (vea) obj4;
                k97 k97Var = (k97) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                qm6 qm6Var = veaVar.x;
                if (tL_error == null) {
                    qm6Var.k(k97Var.E1(), 0L);
                    veaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    qm6Var.k(k97Var.E1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                ul.e3(new et9(veaVar, str2, runnable, (byte) 14));
                break;
            case 20:
                ul.e3(new w4a(obj4, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 6));
                break;
            case 21:
                m2b m2bVar = (m2b) obj4;
                m2bVar.getClass();
                ul.e3(new w4a((Object) m2bVar, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 5));
                break;
            case 22:
                ul.e3(new h4b(obj4, obj3, tLObject, obj2, obj, (byte) 2));
                break;
            case 23:
                ul.e3(new w4a(obj4, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 24:
                n4b n4bVar = (n4b) obj4;
                n4bVar.getClass();
                ul.e3(new w4a((Object) n4bVar, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 11));
                break;
            case 25:
                vh8 vh8Var = (vh8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                xza xzaVar = (xza) obj;
                if (tL_error != null && eg4.r(tL_error.text) && obj3 != null) {
                    eg4.n(vh8Var.a).u(new Object[]{tL_messages_getAttachedStickers, xzaVar}, obj3);
                    break;
                } else {
                    xzaVar.run(tLObject, tL_error);
                    break;
                }
            case 26:
                ul.e3(new h4b(obj4, obj3, tLObject, obj2, obj, (byte) 4));
                break;
            default:
                ufb ufbVar = (ufb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                yt9 yt9Var = (yt9) obj;
                if (tL_error != null && eg4.r(tL_error.text) && storyItem != null) {
                    eg4.n(ufbVar.a).u(new Object[]{tL_messages_getAttachedStickers2, yt9Var}, storyItem);
                    break;
                } else {
                    yt9Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ ev0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ ev0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public /* synthetic */ ev0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
