// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ue4 {
    public final df4 a;
    public final int b;
    public final String c;
    public final ArrayList d = new ArrayList();
    public final xy3 e = new xy3((Object) this, (byte) 22);

    public ue4(int i, String str) {
        this.b = i;
        this.c = ve4.i(i);
        this.a = new df4(new bs3((byte) 27), str, this);
    }

    public final void a() {
        LinkedHashMap linkedHashMap;
        HashMap hashMap;
        nm.r(this.e);
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        int i = 0;
        ve4.a(ve4.k.d(0, 0, elapsedRealtime, true));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            af4 af4Var = (af4) obj;
            g8c j = ve4.j(this.b, af4Var.c, 0L, af4Var.a, af4Var.b);
            if (j != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(af4Var.c);
                sb.append(j instanceof j8c ? "/" + af4Var.a + ":" + af4Var.b : "");
                String sb2 = sb.toString();
                if (!linkedHashMap2.containsKey(sb2)) {
                    linkedHashMap2.put(sb2, new ArrayList());
                }
                ((ArrayList) linkedHashMap2.get(sb2)).add(af4Var);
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
                w4e w4eVar = new w4e();
                w4eVar.metrics = new ArrayList<>();
                w4eVar.peer = (g8c) hashMap2.get(str);
                w4eVar.metrics = new ArrayList<>();
                for (af4 af4Var2 : (List) obj2) {
                    r7c r7cVar = new r7c();
                    int i6 = af4Var2.e;
                    we4 we4Var = af4Var2.j;
                    r7cVar.msg_id = i6;
                    Iterator it2 = it;
                    r7cVar.view_id = af4Var2.d;
                    r7cVar.time_in_view_ms = af4Var2.f;
                    r7cVar.active_time_in_view_ms = af4Var2.g;
                    r7cVar.height_to_viewport_ratio_permille = af4Var2.h;
                    r7cVar.seen_range_ratio_permille = af4Var2.i;
                    r7cVar.flags = 24;
                    r7cVar.surface = af4Var2.k;
                    r7cVar.event_time = af4Var2.l;
                    if (we4Var != null) {
                        String str2 = we4Var.c;
                        int i7 = str2 != null ? 4 : 0;
                        Long l = we4Var.a;
                        r7cVar.flags = 24 | i7 | (l != null ? 3 : 0);
                        long longValue = l != null ? l.longValue() : 0L;
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                        r7cVar.recommendation_id = longValue;
                        r7cVar.recommendation_rank = we4Var.b;
                        r7cVar.recommendation_role = str2;
                    } else {
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                    }
                    w4eVar.metrics.add(r7cVar);
                    linkedHashMap2 = linkedHashMap;
                    hashMap2 = hashMap;
                    it = it2;
                }
                ve4.k(this.c, this.b, w4eVar, new bg1((byte) 2), elapsedRealtime + 3600);
                linkedHashMap2 = linkedHashMap2;
                hashMap2 = hashMap2;
                it = it;
            }
            i = 0;
        }
    }
}
