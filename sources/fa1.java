// default package

import android.util.Pair;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_searchCustomEmoji;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class fa1 {
    public final long a;
    public HashMap b;
    public HashMap c;
    public HashMap d;

    public fa1() {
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

    public final void c(int i, Object obj, kyc kycVar) {
        Pair pair = new Pair(Integer.valueOf(i), obj);
        HashMap hashMap = this.c;
        byte b = 9;
        if (hashMap != null && hashMap.get(pair) != null) {
            cn.g3(new ky0(this, pair, kycVar, b));
            return;
        }
        HashMap hashMap2 = this.b;
        Object obj2 = hashMap2 == null ? null : hashMap2.get(pair);
        if (obj2 != null && !i(pair)) {
            kycVar.a(obj2);
        } else {
            cn.g3(new ky0(this, pair, kycVar, b));
            e(i, obj, new e((Object) this, (Object) pair, obj, i, (byte) 4));
        }
    }

    public final void d(int i, Integer num) {
        if (this.d != null) {
            Pair pair = new Pair(Integer.valueOf(i), num);
            this.d.remove(pair);
            if (this instanceof op7) {
                h(pair.hashCode(), 0L);
            }
        }
    }

    public void e(int i, Object obj, dyc dycVar) {
        ((e) dycVar).a(0L, null);
    }

    public void f(int i, Object obj, long j, ea1 ea1Var) {
        TLMethod_messages_searchCustomEmoji tLMethod_messages_searchCustomEmoji = new TLMethod_messages_searchCustomEmoji();
        tLMethod_messages_searchCustomEmoji.emoticon = (String) obj;
        tLMethod_messages_searchCustomEmoji.hash = j;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_searchCustomEmoji, new lp7(ea1Var, (byte) 3));
    }

    public final boolean i(Pair pair) {
        HashMap hashMap = this.d;
        Long l = hashMap != null ? (Long) hashMap.get(pair) : null;
        if ((this instanceof op7) && l == null) {
            int hashCode = pair.hashCode();
            l = Long.valueOf(((op7) this).e.d4.getLong("effects_last_" + hashCode, 0L));
        }
        return l == null || System.currentTimeMillis() - l.longValue() >= this.a;
    }

    public boolean j(Object obj) {
        return true;
    }

    public fa1(int i) {
        this.a = i;
    }

    public void h(int i, long j) {
    }

    public void g(int i, Object obj, Object obj2) {
    }
}
