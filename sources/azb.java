// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class azb {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public ayb f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public dzb n;
    public ezb o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        ayb aybVar = this.f;
        if (aybVar == null) {
            WeakReference weakReference = this.e;
            aybVar = weakReference != null ? (ayb) weakReference.get() : null;
        }
        return gzb.P(i, i2, b, f, aybVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, ayb aybVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (aybVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = aybVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = aybVar;
        } else {
            this.e = new WeakReference(aybVar);
            this.f = null;
        }
    }
}
