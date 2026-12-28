// default package

import android.util.Pair;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class u81 {
    public final long a;
    public HashMap b;
    public HashMap c;
    public HashMap d;

    public u81() {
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

    public final void c(int i, Object obj, d8f d8fVar) {
        Pair pair = new Pair(Integer.valueOf(i), obj);
        HashMap hashMap = this.c;
        byte b = 9;
        if (hashMap != null && hashMap.get(pair) != null) {
            nm.h3(new fx0(this, pair, d8fVar, b));
            return;
        }
        HashMap hashMap2 = this.b;
        Object obj2 = hashMap2 == null ? null : hashMap2.get(pair);
        if (obj2 != null && !i(pair)) {
            d8fVar.a(obj2);
        } else {
            nm.h3(new fx0(this, pair, d8fVar, b));
            e(i, obj, new e((Object) this, (Object) pair, obj, i, (byte) 4));
        }
    }

    public final void d(int i, Integer num) {
        if (this.d != null) {
            Pair pair = new Pair(Integer.valueOf(i), num);
            this.d.remove(pair);
            if (this instanceof gi7) {
                h(pair.hashCode(), 0L);
            }
        }
    }

    public void e(int i, Object obj, w7f w7fVar) {
        ((e) w7fVar).a(0L, null);
    }

    public void f(int i, Object obj, long j, t81 t81Var) {
        o2e o2eVar = new o2e();
        o2eVar.emoticon = (String) obj;
        o2eVar.hash = j;
        ConnectionsManager.getInstance(i).sendRequest(o2eVar, new di7(t81Var, (byte) 3));
    }

    public final boolean i(Pair pair) {
        HashMap hashMap = this.d;
        Long l = hashMap != null ? (Long) hashMap.get(pair) : null;
        if ((this instanceof gi7) && l == null) {
            int hashCode = pair.hashCode();
            l = Long.valueOf(((gi7) this).e.d4.getLong("effects_last_" + hashCode, 0L));
        }
        return l == null || System.currentTimeMillis() - l.longValue() >= this.a;
    }

    public boolean j(Object obj) {
        return true;
    }

    public u81(int i) {
        this.a = i;
    }

    public void h(int i, long j) {
    }

    public void g(int i, Object obj, Object obj2) {
    }
}
