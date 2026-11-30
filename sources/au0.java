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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class au0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ au0(vi6 vi6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = vi6Var;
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
                gl.d3(new tb7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                rv0 rv0Var = (rv0) obj4;
                rv0Var.getClass();
                gl.d3(new ga7((Object) rv0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
                break;
            case 2:
                tf1 tf1Var = (tf1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                hd hdVar = (hd) obj;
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
                gl.d3(new tb7((Object) tf1Var, (Object) tL_chatInviteExported, (Object) tL_messages_exportedChatInvite, (Object) zArr, (Object) hdVar, (byte) 14));
                break;
            case 3:
                gl.d3(new co1((ua2) obj4, (hd[]) obj3, (TLRPC.Chat) obj2, (vd5) obj, (byte) 8));
                break;
            case 4:
                gl.d3(new tb7(obj4, tL_error, obj3, obj2, obj, (byte) 23));
                break;
            case 5:
                gl.d3(new tb7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 28));
                break;
            case 6:
                gl.d3(new ga7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 9));
                break;
            case 7:
                me6 me6Var = (me6) obj4;
                le6 le6Var = (le6) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        me6Var.b.remove(le6Var);
                        me6Var.a.l(le6Var.a);
                        me6Var.l(le6Var, 1);
                        me6Var.G.delete(iArr[0]);
                        gl.d3(new he6(me6Var, le6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((tL_messages_editMessage.flags & 8) != 0) {
                        le6Var.g = tL_messages_editMessage.media.proximity_notification_radius;
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < updates.updates.size()) {
                        TLRPC.Update update = updates.updates.get(i2);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            le6Var.h.k = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            le6Var.h.k = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        me6Var.l(le6Var, 0);
                    }
                    me6Var.getMessagesController().Y3(updates, false);
                    break;
                }
                break;
            case 8:
                vi6 vi6Var = (vi6) obj4;
                vi6Var.getClass();
                gl.d3(new qx4((Object) vi6Var, tL_error, obj2, obj, obj3, (byte) 15));
                break;
            case 9:
                gl.d3(new ga7((o27) obj4, (String) obj2, tL_error, tLObject, (ce7) obj3, (rg7) obj));
                break;
            case 10:
                ce7 ce7Var = (ce7) obj4;
                jqb jqbVar = (jqb) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = byc.e(jqbVar.b);
                if (wallPaper != null) {
                    try {
                        tc4 fileLoader = ce7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        gl.E(e, tc4.K(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                gl.d3(new ga7((Object) ce7Var, (Object) wallPaper, (Object) tL_wallPaperSettings, (Object) jqbVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                ce7 ce7Var2 = (ce7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        ce7Var2.i0(chat, user2, chat2, i3);
                    }
                    ce7Var2.V3(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    break;
                }
                break;
            case 12:
                gl.d3(new ga7((z28) obj4, tL_error, (String) obj2, (h28) obj3, tLObject, (TL_account.sendVerifyPhoneCode) obj));
                break;
            case 13:
                gl.d3(new xq7(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 1));
                break;
            case 14:
                gl.d3(new xq7(obj4, obj3, (Object) tL_error, obj2, obj, (byte) 4));
                break;
            case 15:
                gl.d3(new xq7(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 8));
                break;
            case 16:
                gl.d3(new ga7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 23));
                break;
            case 17:
                h0a h0aVar = (h0a) obj4;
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
                            gl.d3(new oc7(activity, hdVar2, (byte) 1));
                            break;
                        } else {
                            rg7 messagesStorage = h0aVar.getMessagesStorage();
                            byte[] bArr2 = messages_dhconfig.p;
                            messagesStorage.I();
                            messagesStorage.y = bArr2;
                            rg7 messagesStorage2 = h0aVar.getMessagesStorage();
                            int i5 = messages_dhconfig.g;
                            messagesStorage2.I();
                            messagesStorage2.E = i5;
                            rg7 messagesStorage3 = h0aVar.getMessagesStorage();
                            int i6 = messages_dhconfig.version;
                            messagesStorage3.I();
                            messagesStorage3.x = i6;
                            rg7 messagesStorage4 = h0aVar.getMessagesStorage();
                            rg7 messagesStorage5 = h0aVar.getMessagesStorage();
                            messagesStorage5.I();
                            int i7 = messagesStorage5.x;
                            rg7 messagesStorage6 = h0aVar.getMessagesStorage();
                            messagesStorage6.I();
                            int i8 = messagesStorage6.E;
                            rg7 messagesStorage7 = h0aVar.getMessagesStorage();
                            messagesStorage7.I();
                            messagesStorage4.a.c(new cq1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i9]);
                    }
                    h0aVar.getMessagesStorage().I();
                    BigInteger valueOf = BigInteger.valueOf(r0.E);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    rg7 messagesStorage8 = h0aVar.getMessagesStorage();
                    messagesStorage8.I();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    TLRPC.TL_messages_requestEncryption tL_messages_requestEncryption = new TLRPC.TL_messages_requestEncryption();
                    tL_messages_requestEncryption.g_a = byteArray;
                    tL_messages_requestEncryption.user_id = h0aVar.getMessagesController().q1(user3);
                    tL_messages_requestEncryption.random_id = Utilities.b.nextInt();
                    h0aVar.getConnectionsManager().sendRequest(tL_messages_requestEncryption, new in0((Object) h0aVar, (Object) activity, (Object) hdVar2, (Object) bArr3, (Object) user3, (byte) 14), 2);
                    break;
                } else {
                    h0aVar.f.clear();
                    gl.d3(new e0a(h0aVar, activity, hdVar2, false ? 1 : 0));
                    break;
                }
            case 18:
                eaa eaaVar = (eaa) obj4;
                y57 y57Var = (y57) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                ej6 ej6Var = eaaVar.x;
                if (tL_error == null) {
                    ej6Var.k(y57Var.D1(), 0L);
                    eaaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    ej6Var.k(y57Var.D1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                gl.d3(new hp9((Object) eaaVar, (Object) str2, (Object) runnable, (byte) 13));
                break;
            case 19:
                gl.d3(new r8a((kxa) obj4, tLObject, (yx4[]) obj3, (Long) obj2, (hp9) obj, tL_error, (byte) 3));
                break;
            case 20:
                kxa kxaVar = (kxa) obj4;
                kxaVar.getClass();
                gl.d3(new r8a(kxaVar, tLObject, (CharSequence) obj3, (TL_stars.TL_starGiftUnique) obj2, (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj, tL_error, (byte) 2));
                break;
            case 21:
                gl.d3(new hza((wza) obj4, (hd) obj3, tLObject, (TL_stars.InputSavedStarGift) obj2, (gfc) obj, (byte) 1));
                break;
            case 22:
                gl.d3(new r8a((wza) obj4, tLObject, (y57) obj3, (TLRPC.TL_inputInvoiceMessage) obj2, (io1) obj, tL_error, (byte) 7));
                break;
            case 23:
                mza mzaVar = (mza) obj4;
                mzaVar.getClass();
                gl.d3(new r8a(mzaVar, tLObject, (TL_stars.TL_starGiftCollection) obj3, (nza) obj2, (gfc) obj, tL_error, (byte) 8));
                break;
            case 24:
                ed8 ed8Var = (ed8) obj4;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                tua tuaVar = (tua) obj;
                if (tL_error != null && td4.r(tL_error.text) && obj3 != null) {
                    td4.n(ed8Var.a).u(new Object[]{tL_messages_getAttachedStickers, tuaVar}, obj3);
                    break;
                } else {
                    tuaVar.run(tLObject, tL_error);
                    break;
                }
            case 25:
                gl.d3(new hza((o7b) obj4, (TLRPC.TL_messages_getStickers) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 3));
                break;
            default:
                rab rabVar = (rab) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers2 = (TLRPC.TL_messages_getAttachedStickers) obj2;
                is9 is9Var = (is9) obj;
                if (tL_error != null && td4.r(tL_error.text) && storyItem != null) {
                    td4.n(rabVar.a).u(new Object[]{tL_messages_getAttachedStickers2, is9Var}, storyItem);
                    break;
                } else {
                    is9Var.run(tLObject, tL_error);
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
