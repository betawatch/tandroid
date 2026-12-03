// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class oub {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public rtb f;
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
        rtb rtbVar = this.f;
        if (rtbVar == null) {
            WeakReference weakReference = this.e;
            rtbVar = weakReference != null ? (rtb) weakReference.get() : null;
        }
        return uub.P(i, i2, b, f, rtbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, rtb rtbVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (rtbVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = rtbVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = rtbVar;
        } else {
            this.e = new WeakReference(rtbVar);
            this.f = null;
        }
    }
}
