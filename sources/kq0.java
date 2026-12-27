// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class kq0 extends zh0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public kq0(Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.d.setTypeface(an.o());
    }

    @Override // zh0
    public final boolean b() {
        return !(this instanceof lq0);
    }

    @Override // zh0
    public void d() {
        this.c.setLayoutParams(hyg.d(40, 40.0f, (oo6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = oo6.a0;
        this.d.setLayoutParams(hyg.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = oo6.a0;
        this.e.setLayoutParams(hyg.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(hyg.d(22, 22.0f, (oo6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
