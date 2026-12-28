// default package

import android.view.View;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a b;

    public /* synthetic */ r5(a aVar, byte b) {
        this.a = b;
        this.b = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Runnable runnable;
        byte b = this.a;
        a aVar = this.b;
        switch (b) {
            case 0:
                if (!aVar.r0 && (runnable = aVar.n0) != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!aVar.N && aVar.r0) {
                    aVar.t(true);
                    break;
                } else {
                    c6 c6Var = aVar.y0;
                    if (c6Var != null) {
                        c6Var.b(-1);
                        break;
                    }
                }
                break;
        }
    }
}
