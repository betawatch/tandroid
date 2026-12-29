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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class rv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rv0(kp6 kp6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = kp6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        led ledVar = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                nm.h3(new yh7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                hx0 hx0Var = (hx0) obj4;
                hx0Var.getClass();
                nm.h3(new qg7((Object) hx0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) tL_error, obj, (byte) 3));
                break;
            case 2:
                gh1 gh1Var = (gh1) obj4;
                o2c o2cVar = (o2c) obj3;
                boolean[] zArr = (boolean[]) obj2;
                ze zeVar = (ze) obj;
                kh1 kh1Var = gh1Var.a.n;
                if (tL_error == null) {
                    ledVar = (led) tLObject;
                    for (int i = 0; i < ledVar.users.size(); i++) {
                        k2d k2dVar = ledVar.users.get(i);
                        if (kh1Var.E0 == null) {
                            kh1Var.E0 = new HashMap();
                        }
                        kh1Var.E0.put(Long.valueOf(k2dVar.id), k2dVar);
                    }
                }
                nm.h3(new yh7((Object) gh1Var, (Object) o2cVar, (Object) ledVar, (Object) zArr, (Object) zeVar, (byte) 14));
                break;
            case 3:
                nm.h3(new qp1((ec2) obj4, (ze[]) obj3, (bxb) obj2, (pj5) obj, (byte) 8));
                break;
            case 4:
                nm.h3(new yh7(obj4, (Object) tL_error, obj3, obj2, obj, (byte) 23));
                break;
            case 5:
                nm.h3(new yh7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 29));
                break;
            case 6:
                nm.h3(new qg7(obj4, obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 11));
                break;
            case 7:
                zk6 zk6Var = (zk6) obj4;
                yk6 yk6Var = (yk6) obj3;
                int[] iArr = (int[]) obj2;
                xzd xzdVar = (xzd) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        zk6Var.b.remove(yk6Var);
                        zk6Var.a.l(yk6Var.a);
                        zk6Var.l(yk6Var, 1);
                        zk6Var.J.delete(iArr[0]);
                        nm.h3(new uk6(zk6Var, yk6Var, (byte) 1));
                        break;
                    }
                } else {
                    if ((xzdVar.flags & 8) != 0) {
                        yk6Var.g = xzdVar.media.proximity_notification_radius;
                    }
                    y1d y1dVar = (y1d) tLObject;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < y1dVar.updates.size()) {
                        rvc rvcVar = y1dVar.updates.get(i2);
                        if (rvcVar instanceof pxc) {
                            yk6Var.h.k = ((pxc) rvcVar).message;
                        } else if (rvcVar instanceof mxc) {
                            yk6Var.h.k = ((mxc) rvcVar).message;
                        } else {
                            i2++;
                            z = z;
                        }
                        z = true;
                        i2++;
                        z = z;
                    }
                    if (z) {
                        zk6Var.l(yk6Var, 0);
                    }
                    zk6Var.getMessagesController().d4(y1dVar, false);
                    break;
                }
                break;
            case 8:
                kp6 kp6Var = (kp6) obj4;
                kp6Var.getClass();
                nm.h3(new j35((Object) kp6Var, tL_error, obj2, obj, obj3, (byte) 16));
                break;
            case 9:
                nm.h3(new qg7((w87) obj4, (String) obj2, tL_error, tLObject, (mk7) obj3, (cn7) obj));
                break;
            case 10:
                mk7 mk7Var = (mk7) obj4;
                tle tleVar = (tle) obj3;
                o4d o4dVar = (o4d) obj;
                String str = (String) obj2;
                m4d m4dVar = (m4d) tLObject;
                File e = qwf.e(tleVar.b);
                if (m4dVar != null) {
                    try {
                        pg4 fileLoader = mk7Var.getFileLoader();
                        TLRPC.Document document = m4dVar.document;
                        fileLoader.getClass();
                        nm.E(e, pg4.M(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                nm.h3(new qg7((Object) mk7Var, (Object) m4dVar, (Object) o4dVar, (Object) tleVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 11:
                mk7 mk7Var2 = (mk7) obj4;
                bxb bxbVar = (bxb) obj3;
                k2d k2dVar2 = (k2d) obj2;
                bxb bxbVar2 = (bxb) obj;
                if (tL_error == null) {
                    qcd qcdVar = (qcd) tLObject;
                    int i3 = qcdVar.offset;
                    if (i3 > 0) {
                        mk7Var2.j0(bxbVar, k2dVar2, bxbVar2, i3);
                    }
                    mk7Var2.a4(qcdVar.pts, qcdVar.pts_count, bxbVar.id);
                    break;
                }
                break;
            case 12:
                nm.h3(new qg7(obj4, obj3, (Object) tLObject, (Object) tL_error, obj, obj2, (byte) 26));
                break;
            case 13:
                nm.h3(new qg7((mb8) obj4, tL_error, (String) obj2, (l01) obj3, tLObject, (epd) obj));
                break;
            case 14:
                nm.h3(new rm7((ya8) obj4, tL_error, (kv7) obj3, (kf4) obj2, (nqd) obj, (byte) 3));
                break;
            case 15:
                nm.h3(new rm7((tg8) obj4, (ufb) obj3, tL_error, (TL_stories.StoryItem) obj2, (vjb) obj, (byte) 6));
                break;
            case 16:
                nm.h3(new rm7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (o3c) obj2, (jpd) obj, (byte) 10));
                break;
            case 17:
                nm.h3(new qg7(obj4, (Object) tLObject, obj3, (Object) tL_error, obj, obj2, (byte) 28));
                break;
            case 18:
                t7a t7aVar = (t7a) obj4;
                Activity activity = (Activity) obj3;
                ze zeVar2 = (ze) obj2;
                k2d k2dVar3 = (k2d) obj;
                if (tL_error == null) {
                    udd uddVar = (udd) tLObject;
                    if (tLObject instanceof vdd) {
                        byte[] bArr = uddVar.p;
                        int i4 = uddVar.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            nm.h3(new yi7(activity, zeVar2, (byte) 1));
                            break;
                        } else {
                            cn7 messagesStorage = t7aVar.getMessagesStorage();
                            byte[] bArr2 = uddVar.p;
                            messagesStorage.K();
                            messagesStorage.y = bArr2;
                            cn7 messagesStorage2 = t7aVar.getMessagesStorage();
                            int i5 = uddVar.g;
                            messagesStorage2.K();
                            messagesStorage2.H = i5;
                            cn7 messagesStorage3 = t7aVar.getMessagesStorage();
                            int i6 = uddVar.version;
                            messagesStorage3.K();
                            messagesStorage3.x = i6;
                            cn7 messagesStorage4 = t7aVar.getMessagesStorage();
                            cn7 messagesStorage5 = t7aVar.getMessagesStorage();
                            messagesStorage5.K();
                            int i7 = messagesStorage5.x;
                            cn7 messagesStorage6 = t7aVar.getMessagesStorage();
                            messagesStorage6.K();
                            int i8 = messagesStorage6.H;
                            cn7 messagesStorage7 = t7aVar.getMessagesStorage();
                            messagesStorage7.K();
                            messagesStorage4.a.b(new kr1((Object) messagesStorage4, i7, i8, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ uddVar.random[i9]);
                    }
                    t7aVar.getMessagesStorage().K();
                    BigInteger valueOf = BigInteger.valueOf(r0.H);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    cn7 messagesStorage8 = t7aVar.getMessagesStorage();
                    messagesStorage8.K();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    b5e b5eVar = new b5e();
                    b5eVar.g_a = byteArray;
                    b5eVar.user_id = t7aVar.getMessagesController().u1(k2dVar3);
                    b5eVar.random_id = Utilities.b.nextInt();
                    t7aVar.getConnectionsManager().sendRequest(b5eVar, new hp0((Object) t7aVar, (Object) activity, (Object) zeVar2, (Object) bArr3, (Object) k2dVar3, (byte) 13), 2);
                    break;
                } else {
                    t7aVar.f.clear();
                    nm.h3(new q7a(t7aVar, activity, zeVar2, false ? 1 : 0));
                    break;
                }
            case 19:
                oha ohaVar = (oha) obj4;
                dc7 dc7Var = (dc7) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                sp6 sp6Var = ohaVar.x;
                if (tL_error == null) {
                    sp6Var.k(dc7Var.I1(), 0L);
                    ohaVar.getMessagesController().d4((y1d) tLObject, false);
                    sp6Var.k(dc7Var.I1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                nm.h3(new e49(ohaVar, str2, runnable, (byte) 26));
                break;
            case 20:
                v4b v4bVar = (v4b) obj4;
                v4bVar.getClass();
                nm.h3(new i3a(v4bVar, tLObject, (CharSequence) obj3, (TL_stars.TL_starGiftUnique) obj2, (l7c) obj, tL_error, (byte) 7));
                break;
            case 21:
                nm.h3(new i3a((v4b) obj4, tLObject, (a45[]) obj3, (Long) obj2, (uka) obj, tL_error, (byte) 8));
                break;
            case 22:
                nm.h3(new g6b((h7b) obj4, (ze) obj3, tLObject, (w9c) obj2, (ubf) obj, (byte) 2));
                break;
            case 23:
                nm.h3(new i3a((h7b) obj4, tLObject, (dc7) obj3, (e7c) obj2, (jp1) obj, tL_error, (byte) 9));
                break;
            case 24:
                x6b x6bVar = (x6b) obj4;
                x6bVar.getClass();
                nm.h3(new i3a(x6bVar, tLObject, (atc) obj3, (y6b) obj2, (ubf) obj, tL_error, (byte) 13));
                break;
            case 25:
                gl8 gl8Var = (gl8) obj4;
                h0e h0eVar = (h0e) obj2;
                sua suaVar = (sua) obj;
                if (tL_error != null && rh4.r(tL_error.text) && obj3 != null) {
                    rh4.n(gl8Var.a).u(new Object[]{h0eVar, suaVar}, obj3);
                    break;
                } else {
                    suaVar.run(tLObject, tL_error);
                    break;
                }
            case 26:
                nm.h3(new g6b((reb) obj4, (f3e) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 6));
                break;
            default:
                fib fibVar = (fib) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                h0e h0eVar2 = (h0e) obj2;
                dra draVar = (dra) obj;
                if (tL_error != null && rh4.r(tL_error.text) && storyItem != null) {
                    rh4.n(fibVar.a).u(new Object[]{h0eVar2, draVar}, storyItem);
                    break;
                } else {
                    draVar.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ rv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ rv0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public /* synthetic */ rv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
