// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class d7 extends hl2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(f44 f44Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = f44Var;
        this.f = ol.M(7.0f);
    }

    @Override // hl2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((r7) obj).c.b.s0;
            case 1:
                return xtb.v0(xtb.Bf, (stb) obj);
            case 2:
                return xtb.v0(xtb.Bf, ((f44) obj).H.a2);
            case 3:
                return xtb.v0(xtb.Q5, ((n1a) obj).e);
            default:
                return xtb.v0(xtb.Bf, ((p5a) obj).G.a1);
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
        this.f = ol.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(p5a p5aVar) {
        super(1.25f);
        this.h = (byte) 4;
        this.i = p5aVar;
        this.f = ol.M(7.0f);
    }
}
