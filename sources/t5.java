// default package

import android.view.View;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class t5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a b;

    public /* synthetic */ t5(a aVar, byte b) {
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
                    e6 e6Var = aVar.y0;
                    if (e6Var != null) {
                        e6Var.b(-1);
                        break;
                    }
                }
                break;
        }
    }
}
