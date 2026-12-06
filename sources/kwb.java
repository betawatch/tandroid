// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kwb {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public nvb f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public nwb n;
    public owb o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        nvb nvbVar = this.f;
        if (nvbVar == null) {
            WeakReference weakReference = this.e;
            nvbVar = weakReference != null ? (nvb) weakReference.get() : null;
        }
        return qwb.P(i, i2, b, f, nvbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, nvb nvbVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (nvbVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = nvbVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = nvbVar;
        } else {
            this.e = new WeakReference(nvbVar);
            this.f = null;
        }
    }
}
