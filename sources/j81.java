// default package

import android.util.Pair;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class j81 {
    public final long a;
    public HashMap b;
    public HashMap c;
    public HashMap d;

    public j81() {
        this(240000);
    }

    public final void a(Pair pair, Object obj) {
        if (j(pair.second)) {
            HashMap hashMap = this.b;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.b = hashMap;
            }
            hashMap.put(pair, obj);
        }
    }

    public boolean b(Object obj) {
        return false;
    }

    public final void c(int i, Object obj, yjf yjfVar) {
        Pair pair = new Pair(Integer.valueOf(i), obj);
        HashMap hashMap = this.c;
        byte b = 10;
        if (hashMap != null && hashMap.get(pair) != null) {
            pm.h3(new zv0(this, pair, yjfVar, b));
            return;
        }
        HashMap hashMap2 = this.b;
        Object obj2 = hashMap2 == null ? null : hashMap2.get(pair);
        if (obj2 != null && !i(pair)) {
            yjfVar.a(obj2);
        } else {
            pm.h3(new zv0(this, pair, yjfVar, b));
            e(i, obj, new e((Object) this, (Object) pair, obj, i, (byte) 4));
        }
    }

    public final void d(int i, Integer num) {
        if (this.d != null) {
            Pair pair = new Pair(Integer.valueOf(i), num);
            this.d.remove(pair);
            if (this instanceof ff7) {
                h(pair.hashCode(), 0L);
            }
        }
    }

    public void e(int i, Object obj, rjf rjfVar) {
        ((e) rjfVar).a(0L, null);
    }

    public abstract void f(int i, Object obj, long j, i81 i81Var);

    public final boolean i(Pair pair) {
        HashMap hashMap = this.d;
        Long l = hashMap != null ? (Long) hashMap.get(pair) : null;
        if ((this instanceof ff7) && l == null) {
            int hashCode = pair.hashCode();
            l = Long.valueOf(((ff7) this).e.d4.getLong("effects_last_" + hashCode, 0L));
        }
        return l == null || System.currentTimeMillis() - l.longValue() >= this.a;
    }

    public boolean j(Object obj) {
        return true;
    }

    public j81(int i) {
        this.a = i;
    }

    public void h(int i, long j) {
    }

    public void g(int i, Object obj, Object obj2) {
    }
}
