// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class te4 {
    public final cf4 a;
    public final int b;
    public final String c;
    public final ArrayList d = new ArrayList();
    public final wy3 e = new wy3((Object) this, (byte) 22);

    public te4(int i, String str) {
        this.b = i;
        this.c = ue4.i(i);
        this.a = new cf4(new as3((byte) 28), str, this);
    }

    public final void a() {
        LinkedHashMap linkedHashMap;
        HashMap hashMap;
        nm.r(this.e);
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        int i = 0;
        ue4.a(ue4.k.d(0, 0, elapsedRealtime, true));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ze4 ze4Var = (ze4) obj;
            p5c j = ue4.j(this.b, ze4Var.c, 0L, ze4Var.a, ze4Var.b);
            if (j != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(ze4Var.c);
                sb.append(j instanceof s5c ? "/" + ze4Var.a + ":" + ze4Var.b : "");
                String sb2 = sb.toString();
                if (!linkedHashMap2.containsKey(sb2)) {
                    linkedHashMap2.put(sb2, new ArrayList());
                }
                ((ArrayList) linkedHashMap2.get(sb2)).add(ze4Var);
                hashMap2.put(sb2, j);
            }
        }
        arrayList.clear();
        Iterator it = linkedHashMap2.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            List list = (List) linkedHashMap2.get(str);
            ArrayList arrayList2 = new ArrayList();
            int i3 = i;
            while (i3 < list.size()) {
                int i4 = i3 + 100;
                arrayList2.add(list.subList(i3, Math.min(list.size(), i4)));
                i3 = i4;
            }
            int size2 = arrayList2.size();
            int i5 = i;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                z1e z1eVar = new z1e();
                z1eVar.metrics = new ArrayList<>();
                z1eVar.peer = (p5c) hashMap2.get(str);
                z1eVar.metrics = new ArrayList<>();
                for (ze4 ze4Var2 : (List) obj2) {
                    a5c a5cVar = new a5c();
                    int i6 = ze4Var2.e;
                    ve4 ve4Var = ze4Var2.j;
                    a5cVar.msg_id = i6;
                    Iterator it2 = it;
                    a5cVar.view_id = ze4Var2.d;
                    a5cVar.time_in_view_ms = ze4Var2.f;
                    a5cVar.active_time_in_view_ms = ze4Var2.g;
                    a5cVar.height_to_viewport_ratio_permille = ze4Var2.h;
                    a5cVar.seen_range_ratio_permille = ze4Var2.i;
                    a5cVar.flags = 24;
                    a5cVar.surface = ze4Var2.k;
                    a5cVar.event_time = ze4Var2.l;
                    if (ve4Var != null) {
                        String str2 = ve4Var.c;
                        int i7 = str2 != null ? 4 : 0;
                        Long l = ve4Var.a;
                        a5cVar.flags = 24 | i7 | (l != null ? 3 : 0);
                        long longValue = l != null ? l.longValue() : 0L;
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                        a5cVar.recommendation_id = longValue;
                        a5cVar.recommendation_rank = ve4Var.b;
                        a5cVar.recommendation_role = str2;
                    } else {
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                    }
                    z1eVar.metrics.add(a5cVar);
                    linkedHashMap2 = linkedHashMap;
                    hashMap2 = hashMap;
                    it = it2;
                }
                ue4.k(this.c, this.b, z1eVar, new ag1((byte) 2), elapsedRealtime + 3600);
                linkedHashMap2 = linkedHashMap2;
                hashMap2 = hashMap2;
                it = it;
            }
            i = 0;
        }
    }
}
