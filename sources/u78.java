// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class u78 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f98 b;

    public /* synthetic */ u78(f98 f98Var, byte b) {
        this.a = b;
        this.b = f98Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        f98 f98Var = this.b;
        switch (b) {
            case 0:
                if (!f98Var.p0(true)) {
                    uv5 I = uv5.I(f98Var.n0.w, f98Var.f0, view);
                    I.b(R.drawable.msg_edit, md6.M0(2131748446, null), new r78(f98Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, md6.M0(2131748445, null), new r78(f98Var, (byte) 7), f98Var.o3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                f98Var.p0.j(f98Var.p0(false));
                break;
        }
        return true;
    }
}
