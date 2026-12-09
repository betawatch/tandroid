// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fxb {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public iwb f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public ixb n;
    public jxb o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        iwb iwbVar = this.f;
        if (iwbVar == null) {
            WeakReference weakReference = this.e;
            iwbVar = weakReference != null ? (iwb) weakReference.get() : null;
        }
        return lxb.P(i, i2, b, f, iwbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, iwb iwbVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (iwbVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = iwbVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = iwbVar;
        } else {
            this.e = new WeakReference(iwbVar);
            this.f = null;
        }
    }
}
