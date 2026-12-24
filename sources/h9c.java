// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h9c {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public h8c f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public k9c n;
    public l9c o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        h8c h8cVar = this.f;
        if (h8cVar == null) {
            WeakReference weakReference = this.e;
            h8cVar = weakReference != null ? (h8c) weakReference.get() : null;
        }
        return n9c.P(i, i2, b, f, h8cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, h8c h8cVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (h8cVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = h8cVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = h8cVar;
        } else {
            this.e = new WeakReference(h8cVar);
            this.f = null;
        }
    }
}
