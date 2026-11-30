// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class pn0 extends if0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public pn0(Context context, trb trbVar) {
        super(context, trbVar);
        this.d.setTypeface(hl.o());
    }

    @Override // if0
    public final boolean b() {
        return !(this instanceof qn0);
    }

    @Override // if0
    public void d() {
        this.c.setLayoutParams(rwe.d(40, 40.0f, (xd6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = xd6.a0;
        this.d.setLayoutParams(rwe.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = xd6.a0;
        this.e.setLayoutParams(rwe.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(rwe.d(22, 22.0f, (xd6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
