// default package

import android.os.Bundle;
import android.view.MotionEvent;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class i13 {
    public Object a;

    public i13(byte b) {
        switch (b) {
            case 2:
                this.a = new Object();
                break;
            case 4:
                this.a = new HashMap();
                break;
            case 8:
                this.a = new String[0];
                break;
            default:
                this.a = new LinkedHashMap();
                break;
        }
    }

    public boolean a() {
        return false;
    }

    public abstract Object b(Object obj);

    public Object c(h13 h13Var) {
        return null;
    }

    public final Object d(Object obj) {
        synchronized (((HashMap) this.a)) {
            if (((HashMap) this.a).containsKey(obj)) {
                return ((HashMap) this.a).get(obj);
            }
            Object b = b(obj);
            ((HashMap) this.a).put(obj, b);
            return b;
        }
    }

    public String[] e() {
        return (String[]) this.a;
    }

    public boolean f() {
        return false;
    }

    public boolean g(mx mxVar, MotionEvent motionEvent) {
        return false;
    }

    public boolean h(mx mxVar, k09 k09Var, MotionEvent motionEvent) {
        return false;
    }

    public abstract void j(vzc vzcVar, boolean z);

    public abstract void k(vzc vzcVar);

    public void l() {
        synchronized (this.a) {
        }
    }

    public final void m() {
        synchronized (this) {
        }
    }

    public void n(String[] strArr) {
        this.a = strArr;
    }

    public final void o() {
        synchronized (this) {
        }
        m();
    }

    public final void p() {
        synchronized (this) {
        }
    }

    public /* synthetic */ i13(Object obj) {
        this.a = obj;
    }

    public i13(String str, Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    public i13(r7g r7gVar, String str, cri criVar) {
        this.a = r7gVar;
    }

    public void i(int i, dsb dsbVar, Object obj, boolean z) {
    }
}
