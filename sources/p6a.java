// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class p6a {
    public String e;
    public String f;
    public String g;
    public long h;
    public long i;
    public int j;
    public double k;
    public long l;
    public long m;
    public final /* synthetic */ u6a o;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final ArrayList d = new ArrayList();
    public int n = ConnectionsManager.DEFAULT_DATACENTER_ID;

    public p6a(u6a u6aVar) {
        this.o = u6aVar;
    }

    public final void a(String str, long j, float f) {
        this.b.put(str, Float.valueOf(f));
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.c;
        hashMap.put(str, valueOf);
        this.i = 0L;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            this.i = ((Long) ((Map.Entry) it.next()).getValue()).longValue() + this.i;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.i;
        if (j2 != this.m) {
            if (elapsedRealtime != this.l) {
                double d = (j2 - r0) / ((elapsedRealtime - r2) / 1000.0d);
                double d2 = this.k;
                if (d2 == 0.0d) {
                    this.k = d;
                } else {
                    d = (d * 0.01d) + (0.99d * d2);
                    this.k = d;
                }
                this.n = (int) (((this.h - j2) * 1000) / d);
                this.m = j2;
                this.l = elapsedRealtime;
            }
        }
        int i = (int) ((j2 / this.h) * 100.0f);
        if (this.j != i) {
            this.j = i;
            this.o.getNotificationCenter().k(jq7.y1, this.e);
        }
    }

    public final void b() {
        zle zleVar = new zle();
        zleVar.user_id = new l6c();
        zleVar.title = this.f;
        zleVar.short_name = this.e;
        String str = this.g;
        if (str != null) {
            zleVar.software = str;
        }
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            b5c b5cVar = ((o6a) arrayList.get(i)).f;
            if (b5cVar != null) {
                zleVar.stickers.add(b5cVar);
            }
        }
        this.o.getConnectionsManager().sendRequest(zleVar, new m6a(this, zleVar, (byte) 4));
    }
}
