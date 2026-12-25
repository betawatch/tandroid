// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class tk8 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm8 b;

    public /* synthetic */ tk8(jm8 jm8Var, byte b) {
        this.a = b;
        this.b = jm8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        jm8 jm8Var = this.b;
        switch (b) {
            case 0:
                if (!jm8Var.p0(true)) {
                    d76 I = d76.I(jm8Var.n0.w, jm8Var.f0, view);
                    I.b(R.drawable.msg_edit, uo6.M0(2131748449, null), new qk8(jm8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, uo6.M0(2131748448, null), new qk8(jm8Var, (byte) 7), jm8Var.o3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                jm8Var.p0.j(jm8Var.p0(false));
                break;
        }
        return true;
    }
}
