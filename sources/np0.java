// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class np0 extends gh0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public np0(Context context, ule uleVar) {
        super(context, uleVar);
        this.d.setTypeface(nm.o());
    }

    @Override // gh0
    public final boolean b() {
        return !(this instanceof op0);
    }

    @Override // gh0
    public void d() {
        this.c.setLayoutParams(euh.d(40, 40.0f, (fj6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = fj6.a0;
        this.d.setLayoutParams(euh.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = fj6.a0;
        this.e.setLayoutParams(euh.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(euh.d(22, 22.0f, (fj6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
