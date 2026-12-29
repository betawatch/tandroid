// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d7 extends ml2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(i34 i34Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = i34Var;
        this.f = nm.M(7.0f);
    }

    @Override // ml2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((r7) obj).c.b.v0;
            case 1:
                return yle.u0(yle.vf, (ule) obj);
            case 2:
                return yle.u0(yle.vf, ((i34) obj).K.d2);
            case 3:
                return ((n25) obj).q;
            case 4:
                return yle.u0(yle.K5, ((b6a) obj).e);
            default:
                return yle.u0(yle.vf, ((iaa) obj).J.d1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(n25 n25Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = n25Var;
    }

    public /* synthetic */ d7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(ule uleVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = uleVar;
        this.f = nm.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(iaa iaaVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = iaaVar;
        this.f = nm.M(7.0f);
    }
}
