// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class c81 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ c81(zz6 zz6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = zz6Var;
        this.e = arrayList;
        this.b = j;
        this.c = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.String] */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ((t81) this.d).y0(this.c, this.b, (i81) this.e);
                return;
            case 1:
                fb5 fb5Var = (fb5) this.d;
                long j = this.b;
                boolean z = this.c;
                fn3 fn3Var = (fn3) this.e;
                fb5Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        fb5Var.f = null;
                    } catch (Exception e) {
                        fb5Var.m(e);
                        r1 = e instanceof db5 ? e.getMessage() : "STORAGE_BROKEN";
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((pa5) it.next()).close();
                        }
                    }
                    try {
                        synchronized (fb5.g) {
                            try {
                                fb5Var.c(j);
                                eb5 s = fb5Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !fb5.i(fb5Var.a)) {
                                        throw new db5("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        fb5Var.b(j, false);
                                        for (String str : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str, fb5Var.h(s, str, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), fb5Var.j(s, (String) entry.getKey(), (pa5) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (fb5.g) {
                                        fb5Var.c(j);
                                        fb5Var.w(s, linkedHashMap);
                                        fb5Var.d(s);
                                    }
                                }
                                Iterator it2 = linkedHashMap.values().iterator();
                                while (it2.hasNext()) {
                                    ((pa5) it2.next()).close();
                                }
                                fb5Var.e(arrayList);
                                nm.h3(new qh7((Object) fb5Var, (Object) fn3Var, j, (Object) r1, (byte) 9));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    Iterator it3 = linkedHashMap.values().iterator();
                    while (it3.hasNext()) {
                        ((pa5) it3.next()).close();
                    }
                    fb5Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                rf6 rf6Var = (rf6) this.d;
                long j2 = this.b;
                String str2 = (String) this.e;
                boolean z2 = this.c;
                if (rf6Var.x.d) {
                    qe5 qe5Var = rf6Var.x.a;
                    int i = rf6Var.a;
                    og5 og5Var = qe5Var.a;
                    if (i == 0) {
                        ukc ukcVar = og5Var.t2;
                        if (ukcVar != null) {
                            og5Var.j3.a(og5Var.m1.a, dc7.G1(ukcVar), j2, str2, z2);
                            return;
                        }
                        return;
                    }
                    oe2 oe2Var = og5Var.S2;
                    r1 = oe2Var != null ? (u3c) oe2Var.p.get(i) : null;
                    if (r1 != null) {
                        og5Var.j3.a(og5Var.m1.a, dc7.G1(r1.peer), j2, str2, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                zz6 zz6Var = (zz6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    zz6Var.t0[z3 ? 1 : 0] = j3;
                }
                zz6Var.A0[z3 ? 1 : 0] = false;
                zz6Var.O0(z3, false);
                return;
            case 4:
                zz6 zz6Var2 = (zz6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof sed) {
                    sed sedVar = (sed) tLObject;
                    zz6Var2.w1(z4, sedVar.sets, sedVar.unread, sedVar.premium, false, (int) (System.currentTimeMillis() / 1000), sedVar.hash);
                    return;
                } else {
                    if (!(tLObject instanceof ted)) {
                        zz6Var2.w1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                        return;
                    }
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    nm.h3(new ox6(zz6Var2, z4, currentTimeMillis, b));
                    zz6Var2.L1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                }
            case 5:
                mk7 mk7Var = (mk7) this.d;
                long j5 = this.b;
                sp6 sp6Var = (sp6) this.e;
                boolean z5 = this.c;
                mk7Var.v1.k(j5, sp6Var);
                if (z5) {
                    mk7Var.w1.delete(j5);
                    mk7Var.d3(j5, false);
                    mk7Var.getNotificationCenter().k(ex7.w1, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                mk7 mk7Var2 = (mk7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof odd) {
                    ArrayList<bxb> arrayList3 = ((odd) tLObject2).chats;
                    mk7Var2.h4(arrayList3, false);
                    nj7 nj7Var = new nj7();
                    nj7Var.a = z6;
                    nj7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof qdd) {
                        nj7Var.c = Math.max(0, ((qdd) tLObject2).count - arrayList3.size());
                    } else if (!mk7Var2.getUserConfig().p()) {
                        boolean z7 = z21.a;
                    }
                    mk7Var2.W4.put(Long.valueOf(j6), nj7Var);
                    mk7Var2.getNotificationCenter().k(ex7.l3, Long.valueOf(j6));
                    return;
                }
                if (tLObject2 instanceof qld) {
                    ArrayList<k2d> arrayList4 = ((qld) tLObject2).users;
                    mk7Var2.o4(arrayList4, false);
                    nj7 nj7Var2 = new nj7();
                    nj7Var2.a = z6;
                    nj7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof sld) {
                        nj7Var2.c = Math.max(0, ((sld) tLObject2).count - arrayList4.size());
                    } else if (!mk7Var2.getUserConfig().p()) {
                        boolean z8 = z21.a;
                    }
                    mk7Var2.W4.put(Long.valueOf(j6), nj7Var2);
                    mk7Var2.getNotificationCenter().k(ex7.l3, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                mk7 mk7Var3 = (mk7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    mk7Var3.getNotificationCenter().k(2, 64);
                }
                mk7Var3.E5(0, j7, arrayList5);
                mk7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((cn7) this.d).getMessagesController().Q4(null, (tle) this.e, this.c, this.b);
                return;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.d;
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.o7;
                profileActivity.getMessagesController().S1().r0(j8, arrayList6, z10, null);
                return;
            case 10:
                x3f x3fVar = (x3f) this.d;
                long j9 = this.b;
                dc7 dc7Var = (dc7) this.e;
                boolean z11 = this.c;
                if (x3fVar.F(j9) && LocalTranslate.g()) {
                    x3fVar.O(dc7Var, x3fVar.o(j9), z11);
                    return;
                }
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public /* synthetic */ c81(ph0 ph0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = ph0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ c81(byte b, long j, ax7 ax7Var, Object obj, boolean z) {
        this.a = b;
        this.d = ax7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public /* synthetic */ c81(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public /* synthetic */ c81(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
