// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class psb {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public trb f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public ssb n;
    public tsb o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        trb trbVar = this.f;
        if (trbVar == null) {
            WeakReference weakReference = this.e;
            trbVar = weakReference != null ? (trb) weakReference.get() : null;
        }
        return vsb.P(i, i2, b, f, trbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, trb trbVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (trbVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = trbVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = trbVar;
        } else {
            this.e = new WeakReference(trbVar);
            this.f = null;
        }
    }
}
