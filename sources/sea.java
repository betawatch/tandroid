// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sea extends nm9 {
    public final /* synthetic */ tea g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sea(tea teaVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, h8c h8cVar) {
        super(null, i, view, tL_reactionCount, true, h8cVar);
        this.g0 = teaVar;
    }

    @Override // nm9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.k != 1.0f;
    }

    @Override // nm9
    public final boolean h() {
        return !e();
    }

    @Override // nm9
    public final int i() {
        return 18;
    }

    @Override // nm9
    public final void s(float f) {
        int i = this.h;
        tea teaVar = this.g0;
        boolean z = teaVar.e;
        uea ueaVar = teaVar.s;
        this.M = or2.f(f, i, l8c.u0(z ? l8c.ok : l8c.gb, ueaVar.c));
        int f2 = or2.f(f, this.f, teaVar.e ? l8c.u0(l8c.lk, ueaVar.c) : 0);
        this.N = f2;
        this.M = l8c.s(f2, this.M);
        this.O = or2.f(f, this.g, teaVar.e ? 1526726655 : l8c.u0(l8c.hb, ueaVar.c));
    }
}
