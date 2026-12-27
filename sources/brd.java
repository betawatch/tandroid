// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class brd {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public bqd f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public erd n;
    public frd o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        bqd bqdVar = this.f;
        if (bqdVar == null) {
            WeakReference weakReference = this.e;
            bqdVar = weakReference != null ? (bqd) weakReference.get() : null;
        }
        return hrd.P(i, i2, b, f, bqdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, bqd bqdVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (bqdVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = bqdVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = bqdVar;
        } else {
            this.e = new WeakReference(bqdVar);
            this.f = null;
        }
    }
}
