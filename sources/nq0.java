// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class nq0 extends ci0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public nq0(Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.d.setTypeface(cn.o());
    }

    @Override // ci0
    public final boolean b() {
        return !(this instanceof oq0);
    }

    @Override // ci0
    public void d() {
        this.c.setLayoutParams(eff.d(40, 40.0f, (uo6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = uo6.a0;
        this.d.setLayoutParams(eff.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = uo6.a0;
        this.e.setLayoutParams(eff.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(eff.d(22, 22.0f, (uo6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
