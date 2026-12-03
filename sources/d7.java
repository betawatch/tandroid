// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class d7 extends il2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(g44 g44Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = g44Var;
        this.f = pl.M(7.0f);
    }

    @Override // il2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((r7) obj).c.b.s0;
            case 1:
                return wtb.v0(wtb.Bf, (stb) obj);
            case 2:
                return wtb.v0(wtb.Bf, ((g44) obj).H.a2);
            case 3:
                return wtb.v0(wtb.Q5, ((n1a) obj).e);
            default:
                return wtb.v0(wtb.Bf, ((p5a) obj).G.a1);
        }
    }

    public /* synthetic */ d7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(stb stbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = stbVar;
        this.f = pl.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(p5a p5aVar) {
        super(1.25f);
        this.h = (byte) 4;
        this.i = p5aVar;
        this.f = pl.M(7.0f);
    }
}
