// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d7 extends ll2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(h34 h34Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = h34Var;
        this.f = nm.M(7.0f);
    }

    @Override // ll2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((r7) obj).c.b.v0;
            case 1:
                return aje.u0(aje.vf, (wie) obj);
            case 2:
                return aje.u0(aje.vf, ((h34) obj).K.d2);
            case 3:
                return ((m25) obj).q;
            case 4:
                return aje.u0(aje.K5, ((g4a) obj).e);
            default:
                return aje.u0(aje.vf, ((n8a) obj).J.d1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(m25 m25Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = m25Var;
    }

    public /* synthetic */ d7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(wie wieVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = wieVar;
        this.f = nm.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(n8a n8aVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = n8aVar;
        this.f = nm.M(7.0f);
    }
}
