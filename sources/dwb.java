// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dwb {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public hvb f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public gwb n;
    public hwb o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        return weakReference != null && weakReference.get() == null;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        hvb hvbVar = this.f;
        if (hvbVar == null) {
            WeakReference weakReference = this.e;
            hvbVar = weakReference != null ? (hvb) weakReference.get() : null;
        }
        return jwb.P(i, i2, b, f, hvbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2, int i3, float f, hvb hvbVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (hvbVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = hvbVar.getClass();
        if (cls.isSynthetic() || cls.getName().contains("$$Lambda") || cls.getName().contains("$$ExternalSynthetic")) {
            this.e = null;
            this.f = hvbVar;
        } else {
            this.e = new WeakReference(hvbVar);
            this.f = null;
        }
    }
}
