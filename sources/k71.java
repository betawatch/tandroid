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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ k71(ut6 ut6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = ut6Var;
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
                ((b81) this.d).y0(this.c, this.b, (q71) this.e);
                return;
            case 1:
                p65 p65Var = (p65) this.d;
                long j = this.b;
                boolean z = this.c;
                ik3 ik3Var = (ik3) this.e;
                p65Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        p65Var.f = null;
                    } catch (Exception e) {
                        p65Var.m(e);
                        r1 = e instanceof n65 ? e.getMessage() : "STORAGE_BROKEN";
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((z55) it.next()).close();
                        }
                    }
                    try {
                        synchronized (p65.g) {
                            try {
                                p65Var.c(j);
                                o65 s = p65Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !p65.i(p65Var.a)) {
                                        throw new n65("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        p65Var.b(j, false);
                                        for (String str : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str, p65Var.h(s, str, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), p65Var.j(s, (String) entry.getKey(), (z55) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (p65.g) {
                                        p65Var.c(j);
                                        p65Var.w(s, linkedHashMap);
                                        p65Var.d(s);
                                    }
                                }
                                Iterator it2 = linkedHashMap.values().iterator();
                                while (it2.hasNext()) {
                                    ((z55) it2.next()).close();
                                }
                                p65Var.e(arrayList);
                                pm.h3(new qa7((Object) p65Var, (Object) ik3Var, j, (Object) r1, (byte) 9));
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
                        ((z55) it3.next()).close();
                    }
                    p65Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                ba6 ba6Var = (ba6) this.d;
                long j2 = this.b;
                String str2 = (String) this.e;
                boolean z2 = this.c;
                if (ba6Var.x.d) {
                    aa5 aa5Var = ba6Var.x.a;
                    int i = ba6Var.a;
                    vb5 vb5Var = aa5Var.a;
                    if (i == 0) {
                        ylc ylcVar = vb5Var.t2;
                        if (ylcVar != null) {
                            vb5Var.j3.a(vb5Var.m1.a, n57.G1(ylcVar), j2, str2, z2);
                            return;
                        }
                        return;
                    }
                    jc2 jc2Var = vb5Var.S2;
                    r1 = jc2Var != null ? (pwb) jc2Var.p.get(i) : null;
                    if (r1 != null) {
                        vb5Var.j3.a(vb5Var.m1.a, n57.G1(r1.peer), j2, str2, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ut6 ut6Var = (ut6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    ut6Var.t0[z3 ? 1 : 0] = j3;
                }
                ut6Var.A0[z3 ? 1 : 0] = false;
                ut6Var.O0(z3, false);
                return;
            case 4:
                ut6 ut6Var2 = (ut6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof end) {
                    end endVar = (end) tLObject;
                    ut6Var2.w1(z4, endVar.sets, endVar.unread, endVar.premium, false, (int) (System.currentTimeMillis() / 1000), endVar.hash);
                    return;
                } else {
                    if (!(tLObject instanceof fnd)) {
                        ut6Var2.w1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                        return;
                    }
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    pm.h3(new kr6(ut6Var2, z4, currentTimeMillis, b));
                    ut6Var2.L1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                }
            case 5:
                rd7 rd7Var = (rd7) this.d;
                long j5 = this.b;
                xj6 xj6Var = (xj6) this.e;
                boolean z5 = this.c;
                rd7Var.v1.k(j5, xj6Var);
                if (z5) {
                    rd7Var.w1.delete(j5);
                    rd7Var.d3(j5, false);
                    rd7Var.getNotificationCenter().k(jq7.w1, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                rd7 rd7Var2 = (rd7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof zld) {
                    ArrayList<jlb> arrayList3 = ((zld) tLObject2).chats;
                    rd7Var2.h4(arrayList3, false);
                    sc7 sc7Var = new sc7();
                    sc7Var.a = z6;
                    sc7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof bmd) {
                        sc7Var.c = Math.max(0, ((bmd) tLObject2).count - arrayList3.size());
                    } else if (!rd7Var2.getUserConfig().p()) {
                        boolean z7 = i21.a;
                    }
                    rd7Var2.W4.put(Long.valueOf(j6), sc7Var);
                    rd7Var2.getNotificationCenter().k(jq7.l3, Long.valueOf(j6));
                    return;
                }
                if (tLObject2 instanceof qud) {
                    ArrayList<w8d> arrayList4 = ((qud) tLObject2).users;
                    rd7Var2.o4(arrayList4, false);
                    sc7 sc7Var2 = new sc7();
                    sc7Var2.a = z6;
                    sc7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof sud) {
                        sc7Var2.c = Math.max(0, ((sud) tLObject2).count - arrayList4.size());
                    } else if (!rd7Var2.getUserConfig().p()) {
                        boolean z8 = i21.a;
                    }
                    rd7Var2.W4.put(Long.valueOf(j6), sc7Var2);
                    rd7Var2.getNotificationCenter().k(jq7.l3, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                rd7 rd7Var3 = (rd7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    rd7Var3.getNotificationCenter().k(2, 64);
                }
                rd7Var3.E5(0, j7, arrayList5);
                rd7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((hg7) this.d).getMessagesController().Q4(null, (zue) this.e, this.c, this.b);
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
                fcf fcfVar = (fcf) this.d;
                long j9 = this.b;
                n57 n57Var = (n57) this.e;
                boolean z11 = this.c;
                if (fcfVar.F(j9) && LocalTranslate.g()) {
                    fcfVar.O(n57Var, fcfVar.o(j9), z11);
                    return;
                }
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public /* synthetic */ k71(ih0 ih0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = ih0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ k71(byte b, long j, fq7 fq7Var, Object obj, boolean z) {
        this.a = b;
        this.d = fq7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public /* synthetic */ k71(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public /* synthetic */ k71(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
