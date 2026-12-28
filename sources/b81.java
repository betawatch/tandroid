// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b81 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ b81(sy6 sy6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = sy6Var;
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
                ((s81) this.d).y0(this.c, this.b, (h81) this.e);
                return;
            case 1:
                db5 db5Var = (db5) this.d;
                long j = this.b;
                boolean z = this.c;
                en3 en3Var = (en3) this.e;
                db5Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        db5Var.f = null;
                    } catch (Exception e) {
                        db5Var.m(e);
                        r1 = e instanceof bb5 ? e.getMessage() : "STORAGE_BROKEN";
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((oa5) it.next()).close();
                        }
                    }
                    try {
                        synchronized (db5.g) {
                            try {
                                db5Var.c(j);
                                cb5 s = db5Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !db5.i(db5Var.a)) {
                                        throw new bb5("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        db5Var.b(j, false);
                                        for (String str : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str, db5Var.h(s, str, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), db5Var.j(s, (String) entry.getKey(), (oa5) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (db5.g) {
                                        db5Var.c(j);
                                        db5Var.w(s, linkedHashMap);
                                        db5Var.d(s);
                                    }
                                }
                                Iterator it2 = linkedHashMap.values().iterator();
                                while (it2.hasNext()) {
                                    ((oa5) it2.next()).close();
                                }
                                db5Var.e(arrayList);
                                nm.h3(new kg7((Object) db5Var, (Object) en3Var, j, (Object) r1, (byte) 9));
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
                        ((oa5) it3.next()).close();
                    }
                    db5Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                nf6 nf6Var = (nf6) this.d;
                long j2 = this.b;
                String str2 = (String) this.e;
                boolean z2 = this.c;
                if (nf6Var.x.d) {
                    oe5 oe5Var = nf6Var.x.a;
                    int i = nf6Var.a;
                    mg5 mg5Var = oe5Var.a;
                    if (i == 0) {
                        cic cicVar = mg5Var.t2;
                        if (cicVar != null) {
                            mg5Var.j3.a(mg5Var.m1.a, xa7.G1(cicVar), j2, str2, z2);
                            return;
                        }
                        return;
                    }
                    ne2 ne2Var = mg5Var.S2;
                    r1 = ne2Var != null ? (d1c) ne2Var.p.get(i) : null;
                    if (r1 != null) {
                        mg5Var.j3.a(mg5Var.m1.a, xa7.G1(r1.peer), j2, str2, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                sy6 sy6Var = (sy6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    sy6Var.t0[z3 ? 1 : 0] = j3;
                }
                sy6Var.A0[z3 ? 1 : 0] = false;
                sy6Var.O0(z3, false);
                return;
            case 4:
                sy6 sy6Var2 = (sy6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof ybd) {
                    ybd ybdVar = (ybd) tLObject;
                    sy6Var2.w1(z4, ybdVar.sets, ybdVar.unread, ybdVar.premium, false, (int) (System.currentTimeMillis() / 1000), ybdVar.hash);
                    return;
                } else {
                    if (!(tLObject instanceof zbd)) {
                        sy6Var2.w1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                        return;
                    }
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    nm.h3(new iw6(sy6Var2, z4, currentTimeMillis, b));
                    sy6Var2.L1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                }
            case 5:
                gj7 gj7Var = (gj7) this.d;
                long j5 = this.b;
                xo6 xo6Var = (xo6) this.e;
                boolean z5 = this.c;
                gj7Var.v1.k(j5, xo6Var);
                if (z5) {
                    gj7Var.w1.delete(j5);
                    gj7Var.f3(j5, false);
                    gj7Var.getNotificationCenter().k(yv7.w1, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                gj7 gj7Var2 = (gj7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof uad) {
                    ArrayList<tub> arrayList3 = ((uad) tLObject2).chats;
                    gj7Var2.j4(arrayList3, false);
                    ii7 ii7Var = new ii7();
                    ii7Var.a = z6;
                    ii7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof wad) {
                        ii7Var.c = Math.max(0, ((wad) tLObject2).count - arrayList3.size());
                    } else if (!gj7Var2.getUserConfig().p()) {
                        boolean z7 = y21.a;
                    }
                    gj7Var2.W4.put(Long.valueOf(j6), ii7Var);
                    gj7Var2.getNotificationCenter().k(yv7.l3, Long.valueOf(j6));
                    return;
                }
                if (tLObject2 instanceof wid) {
                    ArrayList<qzc> arrayList4 = ((wid) tLObject2).users;
                    gj7Var2.q4(arrayList4, false);
                    ii7 ii7Var2 = new ii7();
                    ii7Var2.a = z6;
                    ii7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof yid) {
                        ii7Var2.c = Math.max(0, ((yid) tLObject2).count - arrayList4.size());
                    } else if (!gj7Var2.getUserConfig().p()) {
                        boolean z8 = y21.a;
                    }
                    gj7Var2.W4.put(Long.valueOf(j6), ii7Var2);
                    gj7Var2.getNotificationCenter().k(yv7.l3, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                gj7 gj7Var3 = (gj7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    gj7Var3.getNotificationCenter().k(2, 64);
                }
                gj7Var3.G5(0, j7, arrayList5);
                gj7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((xl7) this.d).getMessagesController().S4(null, (vie) this.e, this.c, this.b);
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

    public /* synthetic */ b81(ph0 ph0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = ph0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ b81(byte b, long j, uv7 uv7Var, Object obj, boolean z) {
        this.a = b;
        this.d = uv7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public /* synthetic */ b81(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public /* synthetic */ b81(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
