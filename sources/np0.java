// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class np0 extends gh0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public np0(Context context, wie wieVar) {
        super(context, wieVar);
        this.d.setTypeface(nm.o());
    }

    @Override // gh0
    public final boolean b() {
        return !(this instanceof op0);
    }

    @Override // gh0
    public void d() {
        this.c.setLayoutParams(nqh.d(40, 40.0f, (ki6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = ki6.a0;
        this.d.setLayoutParams(nqh.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = ki6.a0;
        this.e.setLayoutParams(nqh.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(nqh.d(22, 22.0f, (ki6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
