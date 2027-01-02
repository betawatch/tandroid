// default package

import android.util.Pair;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tp6 {
    public final int a;
    public izb b;
    public long c = -9223372036854775807L;
    public final ArrayList d = new ArrayList();
    public final rw5 e = new rw5(this, (byte) 26);

    public tp6(int i) {
        this.a = i;
    }

    public final void a() {
        if (this.b == null) {
            return;
        }
        e();
        this.b = null;
    }

    public final z54 b(m64 m64Var) {
        return new z54(this, m64Var, (byte) 1);
    }

    public final long c() {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        long j = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Pair pair = (Pair) obj;
            j += ((Long) pair.second).longValue() - ((Long) pair.first).longValue();
        }
        return j;
    }

    public final void d(long j, long j2) {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size() || ((Long) ((Pair) arrayList.get(i)).first).longValue() > j) {
                break;
            } else {
                i++;
            }
        }
        arrayList.add(i, new Pair(Long.valueOf(j), Long.valueOf(j2)));
        int max = Math.max(0, i - 1);
        while (max < arrayList.size() - 1) {
            Pair pair = (Pair) arrayList.get(max);
            int i2 = max + 1;
            Pair pair2 = (Pair) arrayList.get(i2);
            if (((Long) pair.second).longValue() >= ((Long) pair2.first).longValue()) {
                arrayList.set(max, new Pair((Long) pair.first, Long.valueOf(Math.max(((Long) pair.second).longValue(), ((Long) pair2.second).longValue()))));
                arrayList.remove(i2);
            } else {
                max = i2;
            }
        }
    }

    public final void e() {
        pm.r(this.e);
        if (this.b == null || c() < 3000) {
            return;
        }
        aee aeeVar = new aee();
        aeeVar.id = this.b;
        aeeVar.listened_duration = (int) Math.round(c() / 1000.0d);
        ConnectionsManager.getInstance(this.a).sendRequest(aeeVar, null);
        this.c = -9223372036854775807L;
        this.d.clear();
    }

    public final void f(izb izbVar) {
        pm.r(this.e);
        if (izbVar.id == 0) {
            izbVar = null;
        }
        this.b = izbVar;
        this.c = -9223372036854775807L;
        this.d.clear();
    }
}
