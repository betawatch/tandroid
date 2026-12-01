// default package

import android.os.Bundle;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class i33 {
    public Object a;

    public i33(byte b) {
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

    public Object b(h33 h33Var) {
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

    public /* synthetic */ i33(Object obj) {
        this.a = obj;
    }

    public i33(String str, Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    public i33(i4d i4dVar, String str, qi5 qi5Var) {
        this.a = i4dVar;
    }
}
