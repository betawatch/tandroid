// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hrb {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public kqb f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public krb n;
    public lrb o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        kqb kqbVar = this.f;
        if (kqbVar == null) {
            WeakReference weakReference = this.e;
            kqbVar = weakReference != null ? (kqb) weakReference.get() : null;
        }
        return nrb.P(i, i2, b, f, kqbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, kqb kqbVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (kqbVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = kqbVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = kqbVar;
        } else {
            this.e = new WeakReference(kqbVar);
            this.f = null;
        }
    }
}
