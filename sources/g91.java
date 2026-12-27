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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ g91(q57 q57Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = q57Var;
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
                ((x91) this.d).y0(this.c, this.b, (m91) this.e);
                return;
            case 1:
                hf5 hf5Var = (hf5) this.d;
                long j = this.b;
                boolean z = this.c;
                eq3 eq3Var = (eq3) this.e;
                hf5Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        hf5Var.f = null;
                    } catch (Exception e) {
                        hf5Var.m(e);
                        r1 = e instanceof ff5 ? e.getMessage() : "STORAGE_BROKEN";
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((re5) it.next()).close();
                        }
                    }
                    try {
                        synchronized (hf5.g) {
                            try {
                                hf5Var.c(j);
                                gf5 s = hf5Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !hf5.i(hf5Var.a)) {
                                        throw new ff5("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        hf5Var.b(j, false);
                                        for (String str : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str, hf5Var.h(s, str, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), hf5Var.j(s, (String) entry.getKey(), (re5) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (hf5.g) {
                                        hf5Var.c(j);
                                        hf5Var.w(s, linkedHashMap);
                                        hf5Var.d(s);
                                    }
                                }
                                Iterator it2 = linkedHashMap.values().iterator();
                                while (it2.hasNext()) {
                                    ((re5) it2.next()).close();
                                }
                                hf5Var.e(arrayList);
                                an.h3(new sn7((Object) hf5Var, (Object) eq3Var, j, (Object) r1, (byte) 9));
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
                        ((re5) it3.next()).close();
                    }
                    hf5Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                tl6 tl6Var = (tl6) this.d;
                long j2 = this.b;
                String str2 = (String) this.e;
                boolean z2 = this.c;
                if (tl6Var.x.d) {
                    tj5 tj5Var = tl6Var.x.a;
                    int i = tl6Var.a;
                    pl5 pl5Var = tj5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = pl5Var.t2;
                        if (peer != null) {
                            pl5Var.j3.a(pl5Var.m1.a, vh7.F1(peer), j2, str2, z2);
                            return;
                        }
                        return;
                    }
                    wg2 wg2Var = pl5Var.S2;
                    r1 = wg2Var != null ? (TLRPC.GroupCallParticipant) wg2Var.p.get(i) : null;
                    if (r1 != null) {
                        pl5Var.j3.a(pl5Var.m1.a, vh7.F1(r1.peer), j2, str2, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                q57 q57Var = (q57) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    q57Var.t0[z3 ? 1 : 0] = j3;
                }
                q57Var.A0[z3 ? 1 : 0] = false;
                q57Var.O0(z3, false);
                return;
            case 4:
                q57 q57Var2 = (q57) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof zlc) {
                    zlc zlcVar = (zlc) tLObject;
                    q57Var2.w1(z4, zlcVar.sets, zlcVar.unread, zlcVar.premium, false, (int) (System.currentTimeMillis() / 1000), zlcVar.hash);
                    return;
                } else {
                    if (!(tLObject instanceof amc)) {
                        q57Var2.w1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                        return;
                    }
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    an.h3(new d37(q57Var2, z4, currentTimeMillis, b));
                    q57Var2.L1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                }
            case 5:
                kq7 kq7Var = (kq7) this.d;
                long j5 = this.b;
                fv6 fv6Var = (fv6) this.e;
                boolean z5 = this.c;
                kq7Var.v1.k(j5, fv6Var);
                if (z5) {
                    kq7Var.w1.delete(j5);
                    kq7Var.f3(j5, false);
                    kq7Var.getNotificationCenter().k(e38.w1, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                kq7 kq7Var2 = (kq7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof glc) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((glc) tLObject2).chats;
                    kq7Var2.j4(arrayList3, false);
                    lp7 lp7Var = new lp7();
                    lp7Var.a = z6;
                    lp7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof ilc) {
                        lp7Var.c = Math.max(0, ((ilc) tLObject2).count - arrayList3.size());
                    } else if (!kq7Var2.getUserConfig().p()) {
                        boolean z7 = a41.a;
                    }
                    kq7Var2.W4.put(Long.valueOf(j6), lp7Var);
                    kq7Var2.getNotificationCenter().k(e38.l3, Long.valueOf(j6));
                    return;
                }
                if (tLObject2 instanceof nqc) {
                    ArrayList<TLRPC.User> arrayList4 = ((nqc) tLObject2).users;
                    kq7Var2.q4(arrayList4, false);
                    lp7 lp7Var2 = new lp7();
                    lp7Var2.a = z6;
                    lp7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof pqc) {
                        lp7Var2.c = Math.max(0, ((pqc) tLObject2).count - arrayList4.size());
                    } else if (!kq7Var2.getUserConfig().p()) {
                        boolean z8 = a41.a;
                    }
                    kq7Var2.W4.put(Long.valueOf(j6), lp7Var2);
                    kq7Var2.getNotificationCenter().k(e38.l3, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                kq7 kq7Var3 = (kq7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    kq7Var3.getNotificationCenter().k(2, 64);
                }
                kq7Var3.G5(0, j7, arrayList5);
                kq7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((at7) this.d).getMessagesController().S4(null, (jrd) this.e, this.c, this.b);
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

    public /* synthetic */ g91(ii0 ii0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = ii0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ g91(byte b, long j, a38 a38Var, Object obj, boolean z) {
        this.a = b;
        this.d = a38Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public /* synthetic */ g91(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public /* synthetic */ g91(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
