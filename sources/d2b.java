// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d2b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w2b b;

    public /* synthetic */ d2b(w2b w2bVar, byte b) {
        this.a = b;
        this.b = w2bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        w2b w2bVar = this.b;
        switch (b) {
            case 0:
                if (w2bVar.e > 0 && (Q = LaunchActivity.Q()) != null) {
                    bg0 bg0Var = new bg0();
                    bg0Var.a = true;
                    Q.showAsSheet(new h3b(), bg0Var);
                    break;
                }
                break;
            default:
                if (w2bVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    bg0 bg0Var2 = new bg0();
                    bg0Var2.a = true;
                    Q2.showAsSheet(new h3b(), bg0Var2);
                    break;
                }
                break;
        }
    }
}
