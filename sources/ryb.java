// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ryb {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public rxb f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public uyb n;
    public vyb o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        rxb rxbVar = this.f;
        if (rxbVar == null) {
            WeakReference weakReference = this.e;
            rxbVar = weakReference != null ? (rxb) weakReference.get() : null;
        }
        return xyb.P(i, i2, b, f, rxbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, rxb rxbVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (rxbVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = rxbVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = rxbVar;
        } else {
            this.e = new WeakReference(rxbVar);
            this.f = null;
        }
    }
}
