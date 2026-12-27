// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f7 extends zn2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(w84 w84Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = w84Var;
        this.f = an.M(7.0f);
    }

    @Override // zn2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((t7) obj).c.b.v0;
            case 1:
                return fqd.u0(fqd.vf, (bqd) obj);
            case 2:
                return fqd.u0(fqd.vf, ((w84) obj).K.d2);
            case 3:
                return ((m65) obj).q;
            case 4:
                return fqd.u0(fqd.K5, ((bda) obj).e);
            default:
                return fqd.u0(fqd.vf, ((hha) obj).J.d1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(m65 m65Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = m65Var;
    }

    public /* synthetic */ f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(bqd bqdVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = bqdVar;
        this.f = an.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(hha hhaVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = hhaVar;
        this.f = an.M(7.0f);
    }
}
