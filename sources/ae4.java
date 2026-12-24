// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_reportReadMetrics;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ae4 {
    public final ie4 a;
    public final int b;
    public final String c;
    public final ArrayList d = new ArrayList();
    public final nz3 e = new nz3((Object) this, (byte) 15);

    public ae4(int i, String str) {
        this.b = i;
        this.c = be4.i(i);
        this.a = new ie4(new xu3((byte) 22), str, this);
    }

    public final void a() {
        LinkedHashMap linkedHashMap;
        HashMap hashMap;
        bm.r(this.e);
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        int i = 0;
        be4.a(be4.k.d(0, 0, elapsedRealtime, true));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            fe4 fe4Var = (fe4) obj;
            TLRPC.InputPeer j = be4.j(this.b, fe4Var.c, 0L, fe4Var.a, fe4Var.b);
            if (j != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(fe4Var.c);
                sb.append(j instanceof TLRPC.TL_inputPeerChannelFromMessage ? "/" + fe4Var.a + ":" + fe4Var.b : "");
                String sb2 = sb.toString();
                if (!linkedHashMap2.containsKey(sb2)) {
                    linkedHashMap2.put(sb2, new ArrayList());
                }
                ((ArrayList) linkedHashMap2.get(sb2)).add(fe4Var);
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
                TLMethod_messages_reportReadMetrics tLMethod_messages_reportReadMetrics = new TLMethod_messages_reportReadMetrics();
                tLMethod_messages_reportReadMetrics.peer = (TLRPC.InputPeer) hashMap2.get(str);
                tLMethod_messages_reportReadMetrics.metrics = new ArrayList<>();
                for (fe4 fe4Var2 : (List) obj2) {
                    TLRPC.TL_inputMessageReadMetric tL_inputMessageReadMetric = new TLRPC.TL_inputMessageReadMetric();
                    int i6 = fe4Var2.e;
                    ce4 ce4Var = fe4Var2.j;
                    tL_inputMessageReadMetric.msg_id = i6;
                    Iterator it2 = it;
                    tL_inputMessageReadMetric.view_id = fe4Var2.d;
                    tL_inputMessageReadMetric.time_in_view_ms = fe4Var2.f;
                    tL_inputMessageReadMetric.active_time_in_view_ms = fe4Var2.g;
                    tL_inputMessageReadMetric.height_to_viewport_ratio_permille = fe4Var2.h;
                    tL_inputMessageReadMetric.seen_range_ratio_permille = fe4Var2.i;
                    tL_inputMessageReadMetric.flags = 24;
                    tL_inputMessageReadMetric.surface = fe4Var2.k;
                    tL_inputMessageReadMetric.event_time = fe4Var2.l;
                    if (ce4Var != null) {
                        String str2 = ce4Var.c;
                        int i7 = str2 != null ? 4 : 0;
                        Long l = ce4Var.a;
                        tL_inputMessageReadMetric.flags = 24 | i7 | (l != null ? 3 : 0);
                        long longValue = l != null ? l.longValue() : 0L;
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                        tL_inputMessageReadMetric.recommendation_id = longValue;
                        tL_inputMessageReadMetric.recommendation_rank = ce4Var.b;
                        tL_inputMessageReadMetric.recommendation_role = str2;
                    } else {
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                    }
                    tLMethod_messages_reportReadMetrics.metrics.add(tL_inputMessageReadMetric);
                    linkedHashMap2 = linkedHashMap;
                    hashMap2 = hashMap;
                    it = it2;
                }
                be4.k(this.c, this.b, tLMethod_messages_reportReadMetrics, new eh2((byte) 0), elapsedRealtime + 3600);
                linkedHashMap2 = linkedHashMap2;
                hashMap2 = hashMap2;
                i = 0;
                it = it;
            }
        }
    }
}
