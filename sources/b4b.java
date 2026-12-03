// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
                    zg0 zg0Var = new zg0();
                    zg0Var.a = true;
                    Q.showAsSheet(new f5b(), zg0Var);
                    break;
                }
                break;
            default:
                if (u4bVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    zg0 zg0Var2 = new zg0();
                    zg0Var2.a = true;
                    Q2.showAsSheet(new f5b(), zg0Var2);
                    break;
                }
                break;
        }
    }
}
