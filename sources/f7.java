// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f7 extends io2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(d94 d94Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = d94Var;
        this.f = cn.M(7.0f);
    }

    @Override // io2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((t7) obj).c.b.v0;
            case 1:
                return l8c.u0(l8c.vf, (h8c) obj);
            case 2:
                return l8c.u0(l8c.vf, ((d94) obj).K.d2);
            case 3:
                return ((t65) obj).q;
            case 4:
                return l8c.u0(l8c.K5, ((iea) obj).e);
            default:
                return l8c.u0(l8c.vf, ((pia) obj).J.d1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(t65 t65Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = t65Var;
    }

    public /* synthetic */ f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(h8c h8cVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = h8cVar;
        this.f = cn.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(pia piaVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = piaVar;
        this.f = cn.M(7.0f);
    }
}
