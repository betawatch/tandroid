// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ume {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public ule f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public xme n;
    public yme o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        ule uleVar = this.f;
        if (uleVar == null) {
            WeakReference weakReference = this.e;
            uleVar = weakReference != null ? (ule) weakReference.get() : null;
        }
        return ane.P(i, i2, b, f, uleVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, ule uleVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (uleVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = uleVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = uleVar;
        } else {
            this.e = new WeakReference(uleVar);
            this.f = null;
        }
    }
}
