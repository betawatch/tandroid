// default package

import android.util.Pair;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_searchCustomEmoji;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class k81 {
    public final long a;
    public HashMap b;
    public HashMap c;
    public HashMap d;

    public k81() {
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

    public final void c(int i, Object obj, cqc cqcVar) {
        Pair pair = new Pair(Integer.valueOf(i), obj);
        HashMap hashMap = this.c;
        byte b = 9;
        if (hashMap != null && hashMap.get(pair) != null) {
            bm.g3(new tw0(this, pair, cqcVar, b));
            return;
        }
        HashMap hashMap2 = this.b;
        Object obj2 = hashMap2 == null ? null : hashMap2.get(pair);
        if (obj2 != null && !i(pair)) {
            cqcVar.a(obj2);
        } else {
            bm.g3(new tw0(this, pair, cqcVar, b));
            e(i, obj, new f((Object) this, (Object) pair, obj, i, (byte) 4));
        }
    }

    public final void d(int i, Integer num) {
        if (this.d != null) {
            Pair pair = new Pair(Integer.valueOf(i), num);
            this.d.remove(pair);
            if (this instanceof oj7) {
                h(pair.hashCode(), 0L);
            }
        }
    }

    public void e(int i, Object obj, vpc vpcVar) {
        ((f) vpcVar).a(0L, null);
    }

    public void f(int i, Object obj, long j, j81 j81Var) {
        TLMethod_messages_searchCustomEmoji tLMethod_messages_searchCustomEmoji = new TLMethod_messages_searchCustomEmoji();
        tLMethod_messages_searchCustomEmoji.emoticon = (String) obj;
        tLMethod_messages_searchCustomEmoji.hash = j;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_searchCustomEmoji, new lj7(j81Var, (byte) 3));
    }

    public final boolean i(Pair pair) {
        HashMap hashMap = this.d;
        Long l = hashMap != null ? (Long) hashMap.get(pair) : null;
        if ((this instanceof oj7) && l == null) {
            int hashCode = pair.hashCode();
            l = Long.valueOf(((oj7) this).e.a4.getLong("effects_last_" + hashCode, 0L));
        }
        return l == null || System.currentTimeMillis() - l.longValue() >= this.a;
    }

    public boolean j(Object obj) {
        return true;
    }

    public k81(int i) {
        this.a = i;
    }

    public void h(int i, long j) {
    }

    public void g(int i, Object obj, Object obj2) {
    }
}
