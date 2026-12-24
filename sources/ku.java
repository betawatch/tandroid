// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ku implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ tw7 d;

    public /* synthetic */ ku(pk7 pk7Var, long j, int i) {
        this.d = pk7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        tw7 tw7Var = this.d;
        switch (b) {
            case 0:
                bm.g3(new kf7((o) tw7Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                pk7 pk7Var = (pk7) tw7Var;
                pk7Var.m5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ku(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
