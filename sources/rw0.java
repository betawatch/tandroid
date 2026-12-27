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
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rw0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rw0(vu6 vu6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = vu6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kkc kkcVar = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                an.h3(new jn7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                hy0 hy0Var = (hy0) obj4;
                hy0Var.getClass();
                an.h3(new fl7((Object) hy0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
                break;
            case 2:
                oi1 oi1Var = (oi1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                df dfVar = (df) obj;
                ti1 ti1Var = oi1Var.a.n;
                if (tL_error == null) {
                    kkcVar = (kkc) tLObject;
                    for (int i = 0; i < kkcVar.users.size(); i++) {
                        TLRPC.User user = kkcVar.users.get(i);
                        if (ti1Var.E0 == null) {
                            ti1Var.E0 = new HashMap();
                        }
                        ti1Var.E0.put(Long.valueOf(user.id), user);
                    }
                }
                an.h3(new jn7((Object) oi1Var, (Object) tL_chatInviteExported, (Object) kkcVar, (Object) zArr, (Object) dfVar, (byte) 14));
                break;
            case 3:
                an.h3(new wq1((ke2) obj4, (df[]) obj3, (TLRPC.Chat) obj2, (yo5) obj, (byte) 8));
                break;
            case 4:
                an.h3(new jn7(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 23));
                break;
            case 5:
                an.h3(new jn7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 29));
                break;
            case 6:
                an.h3(new fl7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 11));
                break;
            case 7:
                jq6 jq6Var = (jq6) obj4;
                iq6 iq6Var = (iq6) obj3;
                int[] iArr = (int[]) obj2;
                s3d s3dVar = (s3d) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        jq6Var.b.remove(iq6Var);
                        jq6Var.a.l(iq6Var.a);
                        jq6Var.l(iq6Var, 1);
                        jq6Var.J.delete(iArr[0]);
                        an.h3(new eq6(jq6Var, iq6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((s3dVar.flags & 8) != 0) {
                        iq6Var.g = s3dVar.media.proximity_notification_radius;
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < updates.updates.size()) {
                        p8c p8cVar = updates.updates.get(i2);
                        if (p8cVar instanceof nac) {
                            iq6Var.h.k = ((nac) p8cVar).message;
                        } else if (p8cVar instanceof kac) {
                            iq6Var.h.k = ((kac) p8cVar).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        jq6Var.l(iq6Var, 0);
                    }
                    jq6Var.getMessagesController().f4(updates, false);
                    break;
                }
                break;
            case 8:
                vu6 vu6Var = (vu6) obj4;
                vu6Var.getClass();
                an.h3(new i75((Object) vu6Var, tL_error, obj2, obj, obj3, (byte) 16));
                break;
            case 9:
                an.h3(new fl7((zd7) obj4, (String) obj2, tL_error, tLObject, (wp7) obj3, (ms7) obj));
                break;
            case 10:
                wp7 wp7Var = (wp7) obj4;
                aqd aqdVar = (aqd) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = w0f.e(aqdVar.b);
                if (wallPaper != null) {
                    try {
                        gk4 fileLoader = wp7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        an.E(e, gk4.M(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                an.h3(new fl7((Object) wp7Var, (Object) wallPaper, (Object) tL_wallPaperSettings, (Object) aqdVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                wp7 wp7Var2 = (wp7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        wp7Var2.j0(chat, user2, chat2, i3);
                    }
                    wp7Var2.c4(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    break;
                }
                break;
            case 12:
                an.h3(new fl7(obj4, obj3, (Object) tLObject, (Object) tL_error, obj, obj2, (byte) 26));
                break;
            case 13:
                an.h3(new fl7((rg8) obj4, tL_error, (String) obj2, (yf8) obj3, tLObject, (wsc) obj));
                break;
            case 14:
                an.h3(new cs7((cg8) obj4, tL_error, (e28) obj3, (ts4) obj2, (fuc) obj, (byte) 3));
                break;
            case 15:
                an.h3(new cs7((fm8) obj4, (yob) obj3, tL_error, (TL_stories.StoryItem) obj2, (osb) obj, (byte) 6));
                break;
            case 16:
                an.h3(new cs7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (btc) obj, (byte) 10));
                break;
            case 17:
                an.h3(new fl7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 28));
                break;
            case 18:
                uea ueaVar = (uea) obj4;
                Activity activity = (Activity) obj3;
                df dfVar2 = (df) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    ekc ekcVar = (ekc) tLObject;
                    if (tLObject instanceof fkc) {
                        byte[] bArr = ekcVar.p;
                        int i4 = ekcVar.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            an.h3(new jo7(activity, dfVar2, (byte) 1));
                            break;
                        } else {
                            ms7 messagesStorage = ueaVar.getMessagesStorage();
                            byte[] bArr2 = ekcVar.p;
                            messagesStorage.J();
                            messagesStorage.y = bArr2;
                            ms7 messagesStorage2 = ueaVar.getMessagesStorage();
                            int i5 = ekcVar.g;
                            messagesStorage2.J();
                            messagesStorage2.H = i5;
                            ms7 messagesStorage3 = ueaVar.getMessagesStorage();
                            int i6 = ekcVar.version;
                            messagesStorage3.J();
                            messagesStorage3.x = i6;
                            ms7 messagesStorage4 = ueaVar.getMessagesStorage();
                            ms7 messagesStorage5 = ueaVar.getMessagesStorage();
                            messagesStorage5.J();
                            int i7 = messagesStorage5.x;
                            ms7 messagesStorage6 = ueaVar.getMessagesStorage();
                            messagesStorage6.J();
                            int i8 = messagesStorage6.H;
                            ms7 messagesStorage7 = ueaVar.getMessagesStorage();
                            messagesStorage7.J();
                            messagesStorage4.a.b(new ts1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ ekcVar.random[i9]);
                    }
                    ueaVar.getMessagesStorage().J();
                    BigInteger valueOf = BigInteger.valueOf(r0.H);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    ms7 messagesStorage8 = ueaVar.getMessagesStorage();
                    messagesStorage8.J();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    w8d w8dVar = new w8d();
                    w8dVar.g_a = byteArray;
                    w8dVar.user_id = ueaVar.getMessagesController().u1(user3);
                    w8dVar.random_id = Utilities.b.nextInt();
                    ueaVar.getConnectionsManager().sendRequest(w8dVar, new dq0((Object) ueaVar, (Object) activity, (Object) dfVar2, (Object) bArr3, (Object) user3, (byte) 13), 2);
                    break;
                } else {
                    ueaVar.f.clear();
                    an.h3(new qea(ueaVar, activity, dfVar2, false ? 1 : 0));
                    break;
                }
            case 19:
                xoa xoaVar = (xoa) obj4;
                hh7 hh7Var = (hh7) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                dv6 dv6Var = xoaVar.x;
                if (tL_error == null) {
                    dv6Var.k(hh7Var.H1(), 0L);
                    xoaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    dv6Var.k(hh7Var.H1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                an.h3(new dg9((Object) xoaVar, (Object) str2, (Object) runnable, (byte) 24));
                break;
            case 20:
                hdb hdbVar = (hdb) obj4;
                hdbVar.getClass();
                an.h3(new gaa(hdbVar, tLObject, (CharSequence) obj3, (TL_stars.TL_starGiftUnique) obj2, (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj, tL_error, (byte) 7));
                break;
            case 21:
                an.h3(new gaa((hdb) obj4, tLObject, (a85[]) obj3, (Long) obj2, (hxa) obj, tL_error, (byte) 8));
                break;
            case 22:
                an.h3(new qeb((tfb) obj4, (df) obj3, tLObject, (m3c) obj2, (ege) obj, (byte) 2));
                break;
            case 23:
                an.h3(new gaa((tfb) obj4, tLObject, (hh7) obj3, (TLRPC.TL_inputInvoiceMessage) obj2, (sq1) obj, tL_error, (byte) 12));
                break;
            case 24:
                jfb jfbVar = (jfb) obj4;
                jfbVar.getClass();
                an.h3(new gaa(jfbVar, tLObject, (TL_stars.TL_starGiftCollection) obj3, (kfb) obj2, (ege) obj, tL_error, (byte) 13));
                break;
            case 25:
                xq8 xq8Var = (xq8) obj4;
                d4d d4dVar = (d4d) obj2;
                z2b z2bVar = (z2b) obj;
                if (tL_error != null && il4.r(tL_error.text) && obj3 != null) {
                    il4.n(xq8Var.a).u(new Object[]{d4dVar, z2bVar}, obj3);
                    break;
                } else {
                    z2bVar.run(tLObject, tL_error);
                    break;
                }
            case 26:
                an.h3(new qeb((inb) obj4, (a7d) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 6));
                break;
            default:
                vqb vqbVar = (vqb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                d4d d4dVar2 = (d4d) obj2;
                sia siaVar = (sia) obj;
                if (tL_error != null && il4.r(tL_error.text) && storyItem != null) {
                    il4.n(vqbVar.a).u(new Object[]{d4dVar2, siaVar}, storyItem);
                    break;
                } else {
                    siaVar.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ rw0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ rw0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public /* synthetic */ rw0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
