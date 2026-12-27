// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class li4 {
    public final ui4 a;
    public final int b;
    public final String c;
    public final ArrayList d = new ArrayList();
    public final f24 e = new f24((Object) this, (byte) 20);

    public li4(int i, String str) {
        this.b = i;
        this.c = mi4.i(i);
        this.a = new ui4(new av3((byte) 28), str, this);
    }

    public final void a() {
        LinkedHashMap linkedHashMap;
        HashMap hashMap;
        an.r(this.e);
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        int i = 0;
        mi4.a(mi4.k.b(0, 0, elapsedRealtime, true));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qi4 qi4Var = (qi4) obj;
            TLRPC.InputPeer j = mi4.j(this.b, qi4Var.c, 0L, qi4Var.a, qi4Var.b);
            if (j != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(qi4Var.c);
                sb.append(j instanceof TLRPC.TL_inputPeerChannelFromMessage ? "/" + qi4Var.a + ":" + qi4Var.b : "");
                String sb2 = sb.toString();
                if (!linkedHashMap2.containsKey(sb2)) {
                    linkedHashMap2.put(sb2, new ArrayList());
                }
                ((ArrayList) linkedHashMap2.get(sb2)).add(qi4Var);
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
                r8d r8dVar = new r8d();
                r8dVar.metrics = new ArrayList<>();
                r8dVar.peer = (TLRPC.InputPeer) hashMap2.get(str);
                r8dVar.metrics = new ArrayList<>();
                for (qi4 qi4Var2 : (List) obj2) {
                    TLRPC.TL_inputMessageReadMetric tL_inputMessageReadMetric = new TLRPC.TL_inputMessageReadMetric();
                    int i6 = qi4Var2.e;
                    ni4 ni4Var = qi4Var2.j;
                    tL_inputMessageReadMetric.msg_id = i6;
                    Iterator it2 = it;
                    tL_inputMessageReadMetric.view_id = qi4Var2.d;
                    tL_inputMessageReadMetric.time_in_view_ms = qi4Var2.f;
                    tL_inputMessageReadMetric.active_time_in_view_ms = qi4Var2.g;
                    tL_inputMessageReadMetric.height_to_viewport_ratio_permille = qi4Var2.h;
                    tL_inputMessageReadMetric.seen_range_ratio_permille = qi4Var2.i;
                    tL_inputMessageReadMetric.flags = 24;
                    tL_inputMessageReadMetric.surface = qi4Var2.k;
                    tL_inputMessageReadMetric.event_time = qi4Var2.l;
                    if (ni4Var != null) {
                        String str2 = ni4Var.c;
                        int i7 = str2 != null ? 4 : 0;
                        Long l = ni4Var.a;
                        tL_inputMessageReadMetric.flags = 24 | i7 | (l != null ? 3 : 0);
                        long longValue = l != null ? l.longValue() : 0L;
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                        tL_inputMessageReadMetric.recommendation_id = longValue;
                        tL_inputMessageReadMetric.recommendation_rank = ni4Var.b;
                        tL_inputMessageReadMetric.recommendation_role = str2;
                    } else {
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                    }
                    r8dVar.metrics.add(tL_inputMessageReadMetric);
                    linkedHashMap2 = linkedHashMap;
                    hashMap2 = hashMap;
                    it = it2;
                }
                mi4.k(this.c, this.b, r8dVar, new bj2((byte) 0), elapsedRealtime + 3600);
                linkedHashMap2 = linkedHashMap2;
                hashMap2 = hashMap2;
                i = 0;
                it = it;
            }
        }
    }
}
