// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class op0 extends bh0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public op0(Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.d.setTypeface(cm.o());
    }

    @Override // bh0
    public final boolean b() {
        return !(this instanceof pp0);
    }

    @Override // bh0
    public void d() {
        this.c.setLayoutParams(zdf.d(40, 40.0f, (on6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = on6.a0;
        this.d.setLayoutParams(zdf.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = on6.a0;
        this.e.setLayoutParams(zdf.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(zdf.d(22, 22.0f, (on6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
