// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class oub {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public stb f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public rub n;
    public sub o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        stb stbVar = this.f;
        if (stbVar == null) {
            WeakReference weakReference = this.e;
            stbVar = weakReference != null ? (stb) weakReference.get() : null;
        }
        return uub.P(i, i2, b, f, stbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, stb stbVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (stbVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = stbVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = stbVar;
        } else {
            this.e = new WeakReference(stbVar);
            this.f = null;
        }
    }
}
