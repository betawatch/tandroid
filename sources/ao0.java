// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class ao0 extends sf0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public ao0(Context context, atb atbVar) {
        super(context, atbVar);
        this.d.setTypeface(gl.o());
    }

    @Override // sf0
    public final boolean b() {
        return !(this instanceof bo0);
    }

    @Override // sf0
    public void d() {
        this.c.setLayoutParams(vxe.d(40, 40.0f, (ue6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = ue6.a0;
        this.d.setLayoutParams(vxe.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = ue6.a0;
        this.e.setLayoutParams(vxe.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(vxe.d(22, 22.0f, (ue6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
