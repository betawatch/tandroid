// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ksd {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public krd f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public nsd n;
    public osd o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        krd krdVar = this.f;
        if (krdVar == null) {
            WeakReference weakReference = this.e;
            krdVar = weakReference != null ? (krd) weakReference.get() : null;
        }
        return qsd.P(i, i2, b, f, krdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, krd krdVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (krdVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = krdVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = krdVar;
        } else {
            this.e = new WeakReference(krdVar);
            this.f = null;
        }
    }
}
