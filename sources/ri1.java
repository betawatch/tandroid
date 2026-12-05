// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri1 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi1 b;

    public /* synthetic */ ri1(vi1 vi1Var, byte b) {
        this.a = b;
        this.b = vi1Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        vi1 vi1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof nyb) {
                    view.setBackgroundColor(lvb.v0(lvb.i5, vi1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof nyb) {
                    nyb nybVar = (nyb) view;
                    nybVar.setFallbackWallpaper(nybVar.H.a.b ? null : vi1Var.w);
                    break;
                }
                break;
        }
    }
}
