// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f7 extends fn2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(w74 w74Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = w74Var;
        this.f = cm.M(7.0f);
    }

    @Override // fn2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((t7) obj).c.b.v0;
            case 1:
                return j6c.u0(j6c.vf, (f6c) obj);
            case 2:
                return j6c.u0(j6c.vf, ((w74) obj).K.d2);
            case 3:
                return ((m55) obj).q;
            case 4:
                return j6c.u0(j6c.K5, ((tca) obj).e);
            default:
                return j6c.u0(j6c.vf, ((zga) obj).J.d1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(m55 m55Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = m55Var;
    }

    public /* synthetic */ f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(f6c f6cVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = f6cVar;
        this.f = cm.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(zga zgaVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = zgaVar;
        this.f = cm.M(7.0f);
    }
}
