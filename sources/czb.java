// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class czb {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public cyb f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public fzb n;
    public gzb o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        cyb cybVar = this.f;
        if (cybVar == null) {
            WeakReference weakReference = this.e;
            cybVar = weakReference != null ? (cyb) weakReference.get() : null;
        }
        return izb.P(i, i2, b, f, cybVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, cyb cybVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (cybVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = cybVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = cybVar;
        } else {
            this.e = new WeakReference(cybVar);
            this.f = null;
        }
    }
}
