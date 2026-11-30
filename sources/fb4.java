// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fb4 {
    public final nb4 a;
    public final int b;
    public final String c;
    public final ArrayList d = new ArrayList();
    public final xw3 e = new xw3((Object) this, (byte) 14);

    public fb4(int i, String str) {
        this.b = i;
        this.c = gb4.i(i);
        this.a = new nb4(new js3((byte) 23), str, this);
    }

    public final void a() {
        LinkedHashMap linkedHashMap;
        HashMap hashMap;
        hl.r(this.e);
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        int i = 0;
        gb4.a(gb4.j.d(0, 0, elapsedRealtime, true));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            kb4 kb4Var = (kb4) obj;
            TLRPC.InputPeer j = gb4.j(this.b, kb4Var.c, 0L, kb4Var.a, kb4Var.b);
            if (j != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(kb4Var.c);
                sb.append(j instanceof TLRPC.TL_inputPeerChannelFromMessage ? "/" + kb4Var.a + ":" + kb4Var.b : "");
                String sb2 = sb.toString();
                if (!linkedHashMap2.containsKey(sb2)) {
                    linkedHashMap2.put(sb2, new ArrayList());
                }
                ((ArrayList) linkedHashMap2.get(sb2)).add(kb4Var);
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
                TLRPC.TL_messages_reportReadMetrics tL_messages_reportReadMetrics = new TLRPC.TL_messages_reportReadMetrics();
                tL_messages_reportReadMetrics.peer = (TLRPC.InputPeer) hashMap2.get(str);
                tL_messages_reportReadMetrics.metrics = new ArrayList<>();
                for (kb4 kb4Var2 : (List) obj2) {
                    TLRPC.TL_inputMessageReadMetric tL_inputMessageReadMetric = new TLRPC.TL_inputMessageReadMetric();
                    int i6 = kb4Var2.e;
                    hb4 hb4Var = kb4Var2.j;
                    tL_inputMessageReadMetric.msg_id = i6;
                    Iterator it2 = it;
                    tL_inputMessageReadMetric.view_id = kb4Var2.d;
                    tL_inputMessageReadMetric.time_in_view_ms = kb4Var2.f;
                    tL_inputMessageReadMetric.active_time_in_view_ms = kb4Var2.g;
                    tL_inputMessageReadMetric.height_to_viewport_ratio_permille = kb4Var2.h;
                    tL_inputMessageReadMetric.seen_range_ratio_permille = kb4Var2.i;
                    tL_inputMessageReadMetric.flags = 24;
                    tL_inputMessageReadMetric.surface = kb4Var2.k;
                    tL_inputMessageReadMetric.event_time = kb4Var2.l;
                    if (hb4Var != null) {
                        String str2 = hb4Var.c;
                        int i7 = str2 != null ? 4 : 0;
                        Long l = hb4Var.a;
                        tL_inputMessageReadMetric.flags = 24 | i7 | (l != null ? 3 : 0);
                        long longValue = l != null ? l.longValue() : 0L;
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                        tL_inputMessageReadMetric.recommendation_id = longValue;
                        tL_inputMessageReadMetric.recommendation_rank = hb4Var.b;
                        tL_inputMessageReadMetric.recommendation_role = str2;
                    } else {
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                    }
                    tL_messages_reportReadMetrics.metrics.add(tL_inputMessageReadMetric);
                    linkedHashMap2 = linkedHashMap;
                    hashMap2 = hashMap;
                    it = it2;
                }
                gb4.k(this.c, this.b, tL_messages_reportReadMetrics, new hf2((byte) 0), elapsedRealtime + 3600);
                linkedHashMap2 = linkedHashMap2;
                hashMap2 = hashMap2;
                i = 0;
                it = it;
            }
        }
    }
}
