// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class gp0 extends ah0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public gp0(Context context, wue wueVar) {
        super(context, wueVar);
        this.d.setTypeface(pm.o());
    }

    @Override // ah0
    public final boolean b() {
        return !(this instanceof hp0);
    }

    @Override // ah0
    public void d() {
        this.c.setLayoutParams(g2i.d(40, 40.0f, (rf6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = rf6.a0;
        this.d.setLayoutParams(g2i.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = rf6.a0;
        this.e.setLayoutParams(g2i.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(g2i.d(22, 22.0f, (rf6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
