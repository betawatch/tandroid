// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class oq0 extends ci0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public oq0(Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.d.setTypeface(cn.o());
    }

    @Override // ci0
    public final boolean b() {
        return !(this instanceof pq0);
    }

    @Override // ci0
    public void d() {
        this.c.setLayoutParams(mgf.d(40, 40.0f, (xo6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = xo6.a0;
        this.d.setLayoutParams(mgf.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = xo6.a0;
        this.e.setLayoutParams(mgf.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(mgf.d(22, 22.0f, (xo6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
