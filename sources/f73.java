// default package

import android.os.Bundle;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class f73 {
    public Object a;

    public f73(byte b) {
        switch (b) {
            case 2:
                this.a = new Object();
                break;
            case 3:
            default:
                this.a = new LinkedHashMap();
                break;
            case 4:
                this.a = new HashMap();
                break;
        }
    }

    public abstract Object a(Object obj);

    public Object b(e73 e73Var) {
        return null;
    }

    public final Object c(Object obj) {
        synchronized (((HashMap) this.a)) {
            if (((HashMap) this.a).containsKey(obj)) {
                return ((HashMap) this.a).get(obj);
            }
            Object a = a(obj);
            ((HashMap) this.a).put(obj, a);
            return a;
        }
    }

    public void d() {
        synchronized (this.a) {
        }
    }

    public final void e() {
        synchronized (this) {
        }
    }

    public final void f() {
        synchronized (this) {
        }
        e();
    }

    public final void g() {
        synchronized (this) {
        }
    }

    public /* synthetic */ f73(Object obj) {
        this.a = obj;
    }

    public f73(String str, Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    public f73(tmd tmdVar, String str, wuf wufVar) {
        this.a = tmdVar;
    }
}
