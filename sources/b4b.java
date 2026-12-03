// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class b4b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u4b b;

    public /* synthetic */ b4b(u4b u4bVar, byte b) {
        this.a = b;
        this.b = u4bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        u4b u4bVar = this.b;
        switch (b) {
            case 0:
                if (u4bVar.e > 0 && (Q = LaunchActivity.Q()) != null) {
                    yg0 yg0Var = new yg0();
                    yg0Var.a = true;
                    Q.showAsSheet(new f5b(), yg0Var);
                    break;
                }
                break;
            default:
                if (u4bVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    yg0 yg0Var2 = new yg0();
                    yg0Var2.a = true;
                    Q2.showAsSheet(new f5b(), yg0Var2);
                    break;
                }
                break;
        }
    }
}
