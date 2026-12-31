// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cba {
    public String e;
    public String f;
    public String g;
    public long h;
    public long i;
    public int j;
    public double k;
    public long l;
    public long m;
    public final /* synthetic */ hba o;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final ArrayList d = new ArrayList();
    public int n = ConnectionsManager.DEFAULT_DATACENTER_ID;

    public cba(hba hbaVar) {
        this.o = hbaVar;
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
            this.o.getNotificationCenter().k(ws7.y1, this.e);
        }
    }

    public final void b() {
        rle rleVar = new rle();
        rleVar.user_id = new b8c();
        rleVar.title = this.f;
        rleVar.short_name = this.e;
        String str = this.g;
        if (str != null) {
            rleVar.software = str;
        }
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            r6c r6cVar = ((bba) arrayList.get(i)).f;
            if (r6cVar != null) {
                rleVar.stickers.add(r6cVar);
            }
        }
        this.o.getConnectionsManager().sendRequest(rleVar, new yaa(this, rleVar, (byte) 3));
    }
}
