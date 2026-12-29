// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ef8 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg8 b;

    public /* synthetic */ ef8(tg8 tg8Var, byte b) {
        this.a = b;
        this.b = tg8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        tg8 tg8Var = this.b;
        switch (b) {
            case 0:
                if (!tg8Var.p0(true)) {
                    h16 I = h16.I(tg8Var.n0.w, tg8Var.f0, view);
                    I.b(R.drawable.msg_edit, fj6.M0(2131748446, null), new bf8(tg8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, fj6.M0(2131748445, null), new bf8(tg8Var, (byte) 7), tg8Var.o3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                tg8Var.p0.j(tg8Var.p0(false));
                break;
        }
        return true;
    }
}
