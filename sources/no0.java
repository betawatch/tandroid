// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class no0 extends gg0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public no0(Context context, stb stbVar) {
        super(context, stbVar);
        this.d.setTypeface(pl.o());
    }

    @Override // gg0
    public final boolean b() {
        return !(this instanceof oo0);
    }

    @Override // gg0
    public void d() {
        this.c.setLayoutParams(sye.d(40, 40.0f, (qf6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = qf6.a0;
        this.d.setLayoutParams(sye.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = qf6.a0;
        this.e.setLayoutParams(sye.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(sye.d(22, 22.0f, (qf6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
