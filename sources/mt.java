// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mt implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ hq7 d;

    public /* synthetic */ mt(ef7 ef7Var, long j, int i) {
        this.d = ef7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hq7 hq7Var = this.d;
        switch (b) {
            case 0:
                hl.d3(new aa7((o) hq7Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                ef7 ef7Var = (ef7) hq7Var;
                ef7Var.i5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ mt(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
