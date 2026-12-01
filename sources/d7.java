// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d7 extends uk2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(l34 l34Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = l34Var;
        this.f = gl.M(7.0f);
    }

    @Override // uk2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((r7) obj).c.b.s0;
            case 1:
                return ctb.v0(ctb.Bf, (ysb) obj);
            case 2:
                return ctb.v0(ctb.Bf, ((l34) obj).H.a2);
            case 3:
                return ctb.v0(ctb.Q5, ((v0a) obj).e);
            default:
                return ctb.v0(ctb.Bf, ((y4a) obj).G.a1);
        }
    }

    public /* synthetic */ d7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(ysb ysbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = ysbVar;
        this.f = gl.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(y4a y4aVar) {
        super(1.25f);
        this.h = (byte) 4;
        this.i = y4aVar;
        this.f = gl.M(7.0f);
    }
}
