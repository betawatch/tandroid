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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mu0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mu0(xk6 xk6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = xk6Var;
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
                gl.d3(new wd7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                cw0 cw0Var = (cw0) obj4;
                cw0Var.getClass();
                gl.d3(new jc7((Object) cw0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
                break;
            case 2:
                fg1 fg1Var = (fg1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                hd hdVar = (hd) obj;
                kg1 kg1Var = fg1Var.a.n;
                if (tL_error == null) {
                    tL_messages_exportedChatInvite = (TLRPC.TL_messages_exportedChatInvite) tLObject;
                    for (int i = 0; i < tL_messages_exportedChatInvite.users.size(); i++) {
                        TLRPC.User user = tL_messages_exportedChatInvite.users.get(i);
                        if (kg1Var.B0 == null) {
                            kg1Var.B0 = new HashMap();
                        }
                        kg1Var.B0.put(Long.valueOf(user.id), user);
                    }
                }
                gl.d3(new wd7((Object) fg1Var, (Object) tL_chatInviteExported, (Object) tL_messages_exportedChatInvite, (Object) zArr, (Object) hdVar, (byte) 14));
                break;
            case 3:
                gl.d3(new po1((pb2) obj4, (hd[]) obj3, (TLRPC.Chat) obj2, (xf5) obj, (byte) 8));
                break;
            case 4:
                gl.d3(new wd7(obj4, tL_error, obj3, obj2, obj, (byte) 23));
                break;
            case 5:
                gl.d3(new wd7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 28));
                break;
            case 6:
                gl.d3(new jc7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 7:
                og6 og6Var = (og6) obj4;
                ng6 ng6Var = (ng6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        og6Var.b.remove(ng6Var);
                        og6Var.a.l(ng6Var.a);
                        og6Var.l(ng6Var, 1);
                        og6Var.G.delete(iArr[0]);
                        gl.d3(new jg6(og6Var, ng6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((tL_messages_editMessage.flags & 8) != 0) {
                        ng6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < updates.updates.size()) {
                        TLRPC.Update update = updates.updates.get(i2);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            ng6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            ng6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        og6Var.l(ng6Var, 0);
                    }
                    og6Var.getMessagesController().Y3(updates, false);
                    break;
                }
                break;
            case 8:
                xk6 xk6Var = (xk6) obj4;
                xk6Var.getClass();
                gl.d3(new hz4((Object) xk6Var, tL_error, obj2, obj, obj3, (byte) 15));
                break;
            case 9:
                gl.d3(new jc7((o47) obj4, (String) obj2, tL_error, tLObject, (fg7) obj3, (vi7) obj));
                break;
            case 10:
                fg7 fg7Var = (fg7) obj4;
                zsb zsbVar = (zsb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = x0d.e(zsbVar.b);
                if (wallPaper != null) {
                    try {
                        ud4 fileLoader = fg7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        gl.E(e, ud4.L(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                gl.d3(new jc7((Object) fg7Var, (Object) wallPaper, (Object) tL_wallPaperSettings, (Object) zsbVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                fg7 fg7Var2 = (fg7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        fg7Var2.i0(chat, user2, chat2, i3);
                    }
                    fg7Var2.V3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    break;
                }
                break;
            case 12:
                gl.d3(new jc7((l58) obj4, tL_error, (String) obj2, (s48) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                break;
            case 13:
                gl.d3(new jt7((v48) obj4, tL_error, (ja7) obj3, (zo4) obj2, (TL_account.verifyEmail) obj, (byte) 1));
                break;
            case 14:
                gl.d3(new jt7((ya8) obj4, (pdb) obj3, tL_error, (TL_stories.StoryItem) obj2, (xeb) obj, (byte) 4));
                break;
            case 15:
                gl.d3(new jt7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (TL_account.setGlobalPrivacySettings) obj, (byte) 8));
                break;
            case 16:
                gl.d3(new jc7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 25));
                break;
            case 17:
                r2a r2aVar = (r2a) obj4;
                Activity activity = (Activity) obj3;
                hd hdVar2 = (hd) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr = messages_dhconfig.p;
                        int i4 = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            gl.d3(new re7(activity, hdVar2, (byte) 1));
                            break;
                        } else {
                            vi7 messagesStorage = r2aVar.getMessagesStorage();
                            byte[] bArr2 = messages_dhconfig.p;
                            messagesStorage.I();
                            messagesStorage.y = bArr2;
                            vi7 messagesStorage2 = r2aVar.getMessagesStorage();
                            int i5 = messages_dhconfig.g;
                            messagesStorage2.I();
                            messagesStorage2.E = i5;
                            vi7 messagesStorage3 = r2aVar.getMessagesStorage();
                            int i6 = messages_dhconfig.version;
                            messagesStorage3.I();
                            messagesStorage3.x = i6;
                            vi7 messagesStorage4 = r2aVar.getMessagesStorage();
                            vi7 messagesStorage5 = r2aVar.getMessagesStorage();
                            messagesStorage5.I();
                            int i7 = messagesStorage5.x;
                            vi7 messagesStorage6 = r2aVar.getMessagesStorage();
                            messagesStorage6.I();
                            int i8 = messagesStorage6.E;
                            vi7 messagesStorage7 = r2aVar.getMessagesStorage();
                            messagesStorage7.I();
                            messagesStorage4.a.c(new oq1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    r2aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(r0.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    vi7 messagesStorage8 = r2aVar.getMessagesStorage();
                    messagesStorage8.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = r2aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    r2aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new tn0((Object) r2aVar, (Object) activity, (Object) hdVar2, (Object) bArr3, (Object) user3, (byte) 14), 2);
                    break;
                } else {
                    r2aVar.f.clear();
                    gl.d3(new o2a(r2aVar, activity, hdVar2, false ? 1 : 0));
                    break;
                }
            case 18:
                oca ocaVar = (oca) obj4;
                z77 z77Var = (z77) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                fl6 fl6Var = ocaVar.x;
                if (tL_error == null) {
                    fl6Var.k(z77Var.D1(), 0L);
                    ocaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    fl6Var.k(z77Var.D1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                gl.d3(new sr9((Object) ocaVar, (Object) str2, (Object) runnable, (byte) 13));
                break;
            case 19:
                gl.d3(new n6a(obj4, tLObject, obj3, obj2, obj, tL_error, (byte) 5));
                break;
            case 20:
                xza xzaVar = (xza) obj4;
                xzaVar.getClass();
                gl.d3(new n6a((Object) xzaVar, tLObject, obj3, obj2, obj, tL_error, (byte) 4));
                break;
            case 21:
                gl.d3(new t1b((j2b) obj4, (hd) obj3, tLObject, (TL_stars.InputSavedStarGift) obj2, (vhc) obj, (byte) 1));
                break;
            case 22:
                gl.d3(new n6a(obj4, tLObject, obj3, obj2, obj, tL_error, (byte) 9));
                break;
            case 23:
                z1b z1bVar = (z1b) obj4;
                z1bVar.getClass();
                gl.d3(new n6a((Object) z1bVar, tLObject, obj3, obj2, obj, tL_error, (byte) 10));
                break;
            case 24:
                rf8 rf8Var = (rf8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                gxa gxaVar = (gxa) obj;
                if (tL_error != null && ue4.r(tL_error.text) && obj3 != null) {
                    ue4.n(rf8Var.a).u(new Object[]{tL_messages_getAttachedStickers, gxaVar}, obj3);
                    break;
                } else {
                    gxaVar.run(tLObject, tL_error);
                    break;
                }
            case 25:
                gl.d3(new t1b((aab) obj4, (TLRPC.TL_messages_getStickers) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 3));
                break;
            default:
                ddb ddbVar = (ddb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                su9 su9Var = (su9) obj;
                if (tL_error != null && ue4.r(tL_error.text) && storyItem != null) {
                    ue4.n(ddbVar.a).u(new Object[]{tL_messages_getAttachedStickers2, su9Var}, storyItem);
                    break;
                } else {
                    su9Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ mu0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ mu0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public /* synthetic */ mu0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
