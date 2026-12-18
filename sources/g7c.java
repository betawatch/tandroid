// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g7c {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public f6c f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public j7c n;
    public k7c o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        f6c f6cVar = this.f;
        if (f6cVar == null) {
            WeakReference weakReference = this.e;
            f6cVar = weakReference != null ? (f6c) weakReference.get() : null;
        }
        return m7c.P(i, i2, b, f, f6cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, f6c f6cVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (f6cVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = f6cVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = f6cVar;
        } else {
            this.e = new WeakReference(f6cVar);
            this.f = null;
        }
    }
}
