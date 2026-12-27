// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f7 extends ao2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(x84 x84Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = x84Var;
        this.f = an.M(7.0f);
    }

    @Override // ao2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((t7) obj).c.b.v0;
            case 1:
                return ord.u0(ord.vf, (krd) obj);
            case 2:
                return ord.u0(ord.vf, ((x84) obj).K.d2);
            case 3:
                return ((n65) obj).q;
            case 4:
                return ord.u0(ord.K5, ((aea) obj).e);
            default:
                return ord.u0(ord.vf, ((hia) obj).J.d1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(n65 n65Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = n65Var;
    }

    public /* synthetic */ f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(krd krdVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = krdVar;
        this.f = an.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(hia hiaVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = hiaVar;
        this.f = an.M(7.0f);
    }
}
