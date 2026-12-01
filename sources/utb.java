// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class utb {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public ysb f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public xtb n;
    public ytb o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        ysb ysbVar = this.f;
        if (ysbVar == null) {
            WeakReference weakReference = this.e;
            ysbVar = weakReference != null ? (ysb) weakReference.get() : null;
        }
        return aub.P(i, i2, b, f, ysbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, ysb ysbVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (ysbVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = ysbVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = ysbVar;
        } else {
            this.e = new WeakReference(ysbVar);
            this.f = null;
        }
    }
}
