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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rw0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rw0(xu6 xu6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = xu6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        slc slcVar = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                an.h3(new yn7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                hy0 hy0Var = (hy0) obj4;
                hy0Var.getClass();
                an.h3(new ul7((Object) hy0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
                break;
            case 2:
                pi1 pi1Var = (pi1) obj4;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                boolean[] zArr = (boolean[]) obj2;
                df dfVar = (df) obj;
                ui1 ui1Var = pi1Var.a.n;
                if (tL_error == null) {
                    slcVar = (slc) tLObject;
                    for (int i = 0; i < slcVar.users.size(); i++) {
                        TLRPC.User user = slcVar.users.get(i);
                        if (ui1Var.E0 == null) {
                            ui1Var.E0 = new HashMap();
                        }
                        ui1Var.E0.put(Long.valueOf(user.id), user);
                    }
                }
                an.h3(new yn7((Object) pi1Var, (Object) tL_chatInviteExported, (Object) slcVar, (Object) zArr, (Object) dfVar, (byte) 14));
                break;
            case 3:
                an.h3(new xq1((le2) obj4, (df[]) obj3, (TLRPC.Chat) obj2, (ap5) obj, (byte) 8));
                break;
            case 4:
                an.h3(new yn7(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 23));
                break;
            case 5:
                an.h3(new yn7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 29));
                break;
            case 6:
                an.h3(new ul7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 11));
                break;
            case 7:
                lq6 lq6Var = (lq6) obj4;
                kq6 kq6Var = (kq6) obj3;
                int[] iArr = (int[]) obj2;
                a5d a5dVar = (a5d) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        lq6Var.b.remove(kq6Var);
                        lq6Var.a.l(kq6Var.a);
                        lq6Var.l(kq6Var, 1);
                        lq6Var.J.delete(iArr[0]);
                        an.h3(new gq6(lq6Var, kq6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((a5dVar.flags & 8) != 0) {
                        kq6Var.g = a5dVar.media.proximity_notification_radius;
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < updates.updates.size()) {
                        x9c x9cVar = updates.updates.get(i2);
                        if (x9cVar instanceof vbc) {
                            kq6Var.h.k = ((vbc) x9cVar).message;
                        } else if (x9cVar instanceof sbc) {
                            kq6Var.h.k = ((sbc) x9cVar).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        lq6Var.l(kq6Var, 0);
                    }
                    lq6Var.getMessagesController().f4(updates, false);
                    break;
                }
                break;
            case 8:
                xu6 xu6Var = (xu6) obj4;
                xu6Var.getClass();
                an.h3(new j75((Object) xu6Var, tL_error, obj2, obj, obj3, (byte) 16));
                break;
            case 9:
                an.h3(new ul7((ne7) obj4, (String) obj2, tL_error, tLObject, (kq7) obj3, (at7) obj));
                break;
            case 10:
                kq7 kq7Var = (kq7) obj4;
                jrd jrdVar = (jrd) obj3;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) obj;
                String str = (String) obj2;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject;
                File e = l2f.e(jrdVar.b);
                if (wallPaper != null) {
                    try {
                        hk4 fileLoader = kq7Var.getFileLoader();
                        TLRPC.Document document = wallPaper.document;
                        fileLoader.getClass();
                        an.E(e, hk4.M(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                an.h3(new ul7((Object) kq7Var, (Object) wallPaper, (Object) tL_wallPaperSettings, (Object) jrdVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                kq7 kq7Var2 = (kq7) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i3 = tL_messages_affectedHistory.offset;
                    if (i3 > 0) {
                        kq7Var2.j0(chat, user2, chat2, i3);
                    }
                    kq7Var2.c4(tL_messages_affectedHistory.pts, tL_messages_affectedHistory.pts_count, chat.id);
                    break;
                }
                break;
            case 12:
                an.h3(new ul7(obj4, obj3, (Object) tLObject, (Object) tL_error, obj, obj2, (byte) 26));
                break;
            case 13:
                an.h3(new ul7((rh8) obj4, tL_error, (String) obj2, (yg8) obj3, tLObject, (euc) obj));
                break;
            case 14:
                an.h3(new qs7((ch8) obj4, tL_error, (s28) obj3, (us4) obj2, (nvc) obj, (byte) 3));
                break;
            case 15:
                an.h3(new qs7((fn8) obj4, (lpb) obj3, tL_error, (TL_stories.StoryItem) obj2, (ntb) obj, (byte) 6));
                break;
            case 16:
                an.h3(new qs7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (TLRPC.GlobalPrivacySettings) obj2, (juc) obj, (byte) 10));
                break;
            case 17:
                an.h3(new ul7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 28));
                break;
            case 18:
                tfa tfaVar = (tfa) obj4;
                Activity activity = (Activity) obj3;
                df dfVar2 = (df) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                if (tL_error == null) {
                    mlc mlcVar = (mlc) tLObject;
                    if (tLObject instanceof nlc) {
                        byte[] bArr = mlcVar.p;
                        int i4 = mlcVar.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            an.h3(new xo7(activity, dfVar2, (byte) 1));
                            break;
                        } else {
                            at7 messagesStorage = tfaVar.getMessagesStorage();
                            byte[] bArr2 = mlcVar.p;
                            messagesStorage.J();
                            messagesStorage.y = bArr2;
                            at7 messagesStorage2 = tfaVar.getMessagesStorage();
                            int i5 = mlcVar.g;
                            messagesStorage2.J();
                            messagesStorage2.H = i5;
                            at7 messagesStorage3 = tfaVar.getMessagesStorage();
                            int i6 = mlcVar.version;
                            messagesStorage3.J();
                            messagesStorage3.x = i6;
                            at7 messagesStorage4 = tfaVar.getMessagesStorage();
                            at7 messagesStorage5 = tfaVar.getMessagesStorage();
                            messagesStorage5.J();
                            int i7 = messagesStorage5.x;
                            at7 messagesStorage6 = tfaVar.getMessagesStorage();
                            messagesStorage6.J();
                            int i8 = messagesStorage6.H;
                            at7 messagesStorage7 = tfaVar.getMessagesStorage();
                            messagesStorage7.J();
                            messagesStorage4.a.b(new us1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ mlcVar.random[i9]);
                    }
                    tfaVar.getMessagesStorage().J();
                    BigInteger valueOf = BigInteger.valueOf(r0.H);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    at7 messagesStorage8 = tfaVar.getMessagesStorage();
                    messagesStorage8.J();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    gad gadVar = new gad();
                    gadVar.g_a = byteArray;
                    gadVar.user_id = tfaVar.getMessagesController().u1(user3);
                    gadVar.random_id = Utilities.b.nextInt();
                    tfaVar.getConnectionsManager().sendRequest(gadVar, new dq0((Object) tfaVar, (Object) activity, (Object) dfVar2, (Object) bArr3, (Object) user3, (byte) 13), 2);
                    break;
                } else {
                    tfaVar.f.clear();
                    an.h3(new pfa(tfaVar, activity, dfVar2, false ? 1 : 0));
                    break;
                }
            case 19:
                wpa wpaVar = (wpa) obj4;
                vh7 vh7Var = (vh7) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                fv6 fv6Var = wpaVar.x;
                if (tL_error == null) {
                    fv6Var.k(vh7Var.H1(), 0L);
                    wpaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    fv6Var.k(vh7Var.H1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                an.h3(new zc9(wpaVar, str2, runnable, (byte) 25));
                break;
            case 20:
                geb gebVar = (geb) obj4;
                gebVar.getClass();
                an.h3(new fba(gebVar, tLObject, (CharSequence) obj3, (TL_stars.TL_starGiftUnique) obj2, (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj, tL_error, (byte) 7));
                break;
            case 21:
                an.h3(new fba((geb) obj4, tLObject, (b85[]) obj3, (Long) obj2, (kta) obj, tL_error, (byte) 8));
                break;
            case 22:
                an.h3(new pfb((sgb) obj4, (df) obj3, tLObject, (t4c) obj2, (qhe) obj, (byte) 2));
                break;
            case 23:
                an.h3(new fba((sgb) obj4, tLObject, (vh7) obj3, (TLRPC.TL_inputInvoiceMessage) obj2, (tq1) obj, tL_error, (byte) 12));
                break;
            case 24:
                igb igbVar = (igb) obj4;
                igbVar.getClass();
                an.h3(new fba(igbVar, tLObject, (TL_stars.TL_starGiftCollection) obj3, (jgb) obj2, (qhe) obj, tL_error, (byte) 13));
                break;
            case 25:
                xr8 xr8Var = (xr8) obj4;
                l5d l5dVar = (l5d) obj2;
                x3b x3bVar = (x3b) obj;
                if (tL_error != null && jl4.r(tL_error.text) && obj3 != null) {
                    jl4.n(xr8Var.a).u(new Object[]{l5dVar, x3bVar}, obj3);
                    break;
                } else {
                    x3bVar.run(tLObject, tL_error);
                    break;
                }
            case 26:
                an.h3(new pfb((hob) obj4, (k8d) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 6));
                break;
            default:
                urb urbVar = (urb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                l5d l5dVar2 = (l5d) obj2;
                sja sjaVar = (sja) obj;
                if (tL_error != null && jl4.r(tL_error.text) && storyItem != null) {
                    jl4.n(urbVar.a).u(new Object[]{l5dVar2, sjaVar}, storyItem);
                    break;
                } else {
                    sjaVar.run(tLObject, tL_error);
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
