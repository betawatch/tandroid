// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ f91(c57 c57Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = c57Var;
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
                ((w91) this.d).y0(this.c, this.b, (l91) this.e);
                return;
            case 1:
                ff5 ff5Var = (ff5) this.d;
                long j = this.b;
                boolean z = this.c;
                dq3 dq3Var = (dq3) this.e;
                ff5Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        ff5Var.f = null;
                    } catch (Exception e) {
                        ff5Var.m(e);
                        r1 = e instanceof df5 ? e.getMessage() : "STORAGE_BROKEN";
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((qe5) it.next()).close();
                        }
                    }
                    try {
                        synchronized (ff5.g) {
                            try {
                                ff5Var.c(j);
                                ef5 s = ff5Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !ff5.i(ff5Var.a)) {
                                        throw new df5("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        ff5Var.b(j, false);
                                        for (String str : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str, ff5Var.h(s, str, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), ff5Var.j(s, (String) entry.getKey(), (qe5) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (ff5.g) {
                                        ff5Var.c(j);
                                        ff5Var.w(s, linkedHashMap);
                                        ff5Var.d(s);
                                    }
                                }
                                Iterator it2 = linkedHashMap.values().iterator();
                                while (it2.hasNext()) {
                                    ((qe5) it2.next()).close();
                                }
                                ff5Var.e(arrayList);
                                an.h3(new dn7((Object) ff5Var, (Object) dq3Var, j, (Object) r1, (byte) 9));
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
                        ((qe5) it3.next()).close();
                    }
                    ff5Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                rl6 rl6Var = (rl6) this.d;
                long j2 = this.b;
                String str2 = (String) this.e;
                boolean z2 = this.c;
                if (rl6Var.x.d) {
                    rj5 rj5Var = rl6Var.x.a;
                    int i = rl6Var.a;
                    nl5 nl5Var = rj5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = nl5Var.t2;
                        if (peer != null) {
                            nl5Var.j3.a(nl5Var.m1.a, hh7.F1(peer), j2, str2, z2);
                            return;
                        }
                        return;
                    }
                    vg2 vg2Var = nl5Var.S2;
                    r1 = vg2Var != null ? (TLRPC.GroupCallParticipant) vg2Var.p.get(i) : null;
                    if (r1 != null) {
                        nl5Var.j3.a(nl5Var.m1.a, hh7.F1(r1.peer), j2, str2, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                c57 c57Var = (c57) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    c57Var.t0[z3 ? 1 : 0] = j3;
                }
                c57Var.A0[z3 ? 1 : 0] = false;
                c57Var.O0(z3, false);
                return;
            case 4:
                c57 c57Var2 = (c57) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof rkc) {
                    rkc rkcVar = (rkc) tLObject;
                    c57Var2.w1(z4, rkcVar.sets, rkcVar.unread, rkcVar.premium, false, (int) (System.currentTimeMillis() / 1000), rkcVar.hash);
                    return;
                } else {
                    if (!(tLObject instanceof skc)) {
                        c57Var2.w1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                        return;
                    }
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    an.h3(new p27(c57Var2, z4, currentTimeMillis, b));
                    c57Var2.L1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                }
            case 5:
                wp7 wp7Var = (wp7) this.d;
                long j5 = this.b;
                dv6 dv6Var = (dv6) this.e;
                boolean z5 = this.c;
                wp7Var.v1.k(j5, dv6Var);
                if (z5) {
                    wp7Var.w1.delete(j5);
                    wp7Var.f3(j5, false);
                    wp7Var.getNotificationCenter().k(q28.w1, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                wp7 wp7Var2 = (wp7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof yjc) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((yjc) tLObject2).chats;
                    wp7Var2.j4(arrayList3, false);
                    xo7 xo7Var = new xo7();
                    xo7Var.a = z6;
                    xo7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof akc) {
                        xo7Var.c = Math.max(0, ((akc) tLObject2).count - arrayList3.size());
                    } else if (!wp7Var2.getUserConfig().p()) {
                        boolean z7 = z31.a;
                    }
                    wp7Var2.W4.put(Long.valueOf(j6), xo7Var);
                    wp7Var2.getNotificationCenter().k(q28.l3, Long.valueOf(j6));
                    return;
                }
                if (tLObject2 instanceof fpc) {
                    ArrayList<TLRPC.User> arrayList4 = ((fpc) tLObject2).users;
                    wp7Var2.q4(arrayList4, false);
                    xo7 xo7Var2 = new xo7();
                    xo7Var2.a = z6;
                    xo7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof hpc) {
                        xo7Var2.c = Math.max(0, ((hpc) tLObject2).count - arrayList4.size());
                    } else if (!wp7Var2.getUserConfig().p()) {
                        boolean z8 = z31.a;
                    }
                    wp7Var2.W4.put(Long.valueOf(j6), xo7Var2);
                    wp7Var2.getNotificationCenter().k(q28.l3, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                wp7 wp7Var3 = (wp7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    wp7Var3.getNotificationCenter().k(2, 64);
                }
                wp7Var3.G5(0, j7, arrayList5);
                wp7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((ms7) this.d).getMessagesController().S4(null, (aqd) this.e, this.c, this.b);
                return;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.d;
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.o7;
                profileActivity.getMessagesController().S1().r0(j8, arrayList6, z10, null);
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public /* synthetic */ f91(ii0 ii0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = ii0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ f91(byte b, long j, m28 m28Var, Object obj, boolean z) {
        this.a = b;
        this.d = m28Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public /* synthetic */ f91(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public /* synthetic */ f91(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
