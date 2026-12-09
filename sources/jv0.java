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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                bm.f3(new ig7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                zw0 zw0Var = (zw0) obj4;
                zw0Var.getClass();
                bm.f3(new lf7((Object) zw0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
                break;
            case 2:
                ch1 ch1Var = (ch1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                de deVar = (de) obj;
                hh1 hh1Var = ch1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (hh1Var.B0 == null) {
                            hh1Var.B0 = new HashMap();
                        }
                        hh1Var.B0.put(Long.valueOf(user.id), user);
                    }
                }
                bm.f3(new ig7((Object) ch1Var, (Object) tL_chatInviteExported, (Object) tL_messages_exportedChatInvite, (Object) zArr, (Object) deVar, (byte) 14));
                break;
            case 3:
                bm.f3(new np1((mc2) obj4, (de[]) obj3, (TLRPC.Chat) obj2, (ki5) obj, (byte) 8));
                break;
            case 4:
                bm.f3(new ig7(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 23));
                break;
            case 5:
                bm.f3(new ig7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 28));
                break;
            case 6:
                bm.f3(new lf7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 7:
                ej6 ej6Var = (ej6) obj4;
                dj6 dj6Var = (dj6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        ej6Var.b.remove(dj6Var);
                        ej6Var.a.l(dj6Var.a);
                        ej6Var.l(dj6Var, 1);
                        ej6Var.G.delete(iArr[0]);
                        bm.f3(new zi6(ej6Var, dj6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((tL_messages_editMessage.flags & 8) != 0) {
                        dj6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < updates.updates.size()) {
                        TLRPC.Update update = updates.updates.get(i2);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            dj6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            dj6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        ej6Var.l(dj6Var, 0);
                    }
                    ej6Var.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 8:
                nn6 nn6Var = (nn6) obj4;
                nn6Var.getClass();
                bm.f3(new v15((byte) 15, (Object) nn6Var, obj2, obj, obj3, tL_error));
                break;
            case 9:
                bm.f3(new lf7((d77) obj4, (String) obj2, tL_error, tLObject, (xi7) obj3, (ml7) obj));
                break;
            case 10:
                xi7 xi7Var = (xi7) obj4;
                hwb hwbVar = (hwb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = k4d.e(hwbVar.b);
                if (wallPaper != null) {
                    try {
                        hf4 fileLoader = xi7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        bm.E(e, hf4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                bm.f3(new lf7((Object) xi7Var, (Object) wallPaper, (Object) tL_wallPaperSettings, (Object) hwbVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                xi7 xi7Var2 = (xi7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        xi7Var2.i0(chat, user2, chat2, i3);
                    }
                    xi7Var2.W3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    break;
                }
                break;
            case 12:
                bm.f3(new lf7(obj4, obj3, (Object) tLObject, (Object) tL_error, obj, obj2, (byte) 24));
                break;
            case 13:
                bm.f3(new lf7((w88) obj4, tL_error, (String) obj2, (e88) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                break;
            case 14:
                bm.f3(new ww7((h88) obj4, tL_error, (o28) obj3, (kt4) obj2, (TL_account.verifyEmail) obj, (byte) 1));
                break;
            case 15:
                bm.f3(new ww7((ie8) obj4, (xdb) obj3, tL_error, (TL_stories.StoryItem) obj2, (iib) obj, (byte) 4));
                break;
            case 16:
                bm.f3(new ww7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 8));
                break;
            case 17:
                bm.f3(new lf7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 26));
                break;
            case 18:
                bm.f3(new ww7(tLObject, (HashMap) obj4, (boolean[]) obj3, (g05) obj2, (wd8) obj, (byte) 19));
                break;
            case 19:
                jl9 jl9Var = (jl9) obj4;
                jl9Var.getClass();
                bm.f3(new ww7(jl9Var, tLObject, (TL_stars.StarGift) obj3, (int[]) obj2, (g05) obj, (byte) 18));
                break;
            case 20:
                t5a t5aVar = (t5a) obj4;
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
                            bm.f3(new ih7(activity, deVar2, b2));
                            break;
                        } else {
                            ml7 messagesStorage = t5aVar.getMessagesStorage();
                            byte[] bArr2 = messages_dhconfig.p;
                            messagesStorage.I();
                            messagesStorage.y = bArr2;
                            ml7 messagesStorage2 = t5aVar.getMessagesStorage();
                            int i5 = messages_dhconfig.g;
                            messagesStorage2.I();
                            messagesStorage2.E = i5;
                            ml7 messagesStorage3 = t5aVar.getMessagesStorage();
                            int i6 = messages_dhconfig.version;
                            messagesStorage3.I();
                            messagesStorage3.x = i6;
                            ml7 messagesStorage4 = t5aVar.getMessagesStorage();
                            ml7 messagesStorage5 = t5aVar.getMessagesStorage();
                            messagesStorage5.I();
                            int i7 = messagesStorage5.x;
                            ml7 messagesStorage6 = t5aVar.getMessagesStorage();
                            messagesStorage6.I();
                            int i8 = messagesStorage6.E;
                            ml7 messagesStorage7 = t5aVar.getMessagesStorage();
                            messagesStorage7.I();
                            messagesStorage4.a.b(new mr1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    t5aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(r0.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    ml7 messagesStorage8 = t5aVar.getMessagesStorage();
                    messagesStorage8.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = t5aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    t5aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new qo0((Object) t5aVar, (Object) activity, (Object) deVar2, (Object) bArr3, (Object) user3, (byte) 14), 2);
                    break;
                } else {
                    t5aVar.f.clear();
                    bm.f3(new p5a(t5aVar, activity, deVar2, false ? 1 : 0));
                    break;
                }
            case 21:
                qfa qfaVar = (qfa) obj4;
                pa7 pa7Var = (pa7) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                wn6 wn6Var = qfaVar.x;
                if (tL_error == null) {
                    wn6Var.k(pa7Var.E1(), 0L);
                    qfaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    wn6Var.k(pa7Var.E1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                bm.f3(new zt9(qfaVar, str2, runnable, (byte) 14));
                break;
            case 22:
                bm.f3(new q5a(obj4, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 5));
                break;
            case 23:
                h3b h3bVar = (h3b) obj4;
                h3bVar.getClass();
                bm.f3(new q5a((Object) h3bVar, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 6));
                break;
            case 24:
                bm.f3(new q4b((s5b) obj4, (de) obj3, tLObject, (TL_stars.InputSavedStarGift) obj2, (glc) obj, (byte) 4));
                break;
            case 25:
                bm.f3(new q5a(obj4, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 26:
                i5b i5bVar = (i5b) obj4;
                i5bVar.getClass();
                bm.f3(new q5a((Object) i5bVar, tLObject, obj3, obj2, obj, (Object) tL_error, (byte) 11));
                break;
            case 27:
                aj8 aj8Var = (aj8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                u0b u0bVar = (u0b) obj;
                if (tL_error != null && ig4.r(tL_error.text) && obj3 != null) {
                    ig4.n(aj8Var.a).u(new Object[]{tL_messages_getAttachedStickers, u0bVar}, obj3);
                    break;
                } else {
                    u0bVar.run(tLObject, tL_error);
                    break;
                }
            case 28:
                bm.f3(new q4b((ldb) obj4, (TLRPC.TL_messages_getStickers) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 6));
                break;
            default:
                pgb pgbVar = (pgb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                uu9 uu9Var = (uu9) obj;
                if (tL_error != null && ig4.r(tL_error.text) && storyItem != null) {
                    ig4.n(pgbVar.a).u(new Object[]{tL_messages_getAttachedStickers2, uu9Var}, storyItem);
                    break;
                } else {
                    uu9Var.run(tLObject, tL_error);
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
