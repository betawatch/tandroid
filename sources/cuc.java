// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cuc implements yt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iuc b;

    public /* synthetic */ cuc(iuc iucVar, byte b) {
        this.a = b;
        this.b = iucVar;
    }

    @Override // yt3
    public final void a(uua uuaVar, float f, float f2) {
        byte b = this.a;
        iuc iucVar = this.b;
        switch (b) {
            case 0:
                iucVar.C = f;
                iucVar.a.invalidate();
                break;
            case 1:
                iucVar.c0 = f;
                rl1 rl1Var = iucVar.a;
                rl1Var.invalidate();
                if (rl1Var.getParent() instanceof View) {
                    ((View) rl1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                iucVar.a0 = f;
                rl1 rl1Var2 = iucVar.a;
                rl1Var2.invalidate();
                if (rl1Var2.getParent() instanceof View) {
                    ((View) rl1Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
