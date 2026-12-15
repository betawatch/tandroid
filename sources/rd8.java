// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rd8 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf8 b;

    public /* synthetic */ rd8(hf8 hf8Var, byte b) {
        this.a = b;
        this.b = hf8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        hf8 hf8Var = this.b;
        switch (b) {
            case 0:
                if (!hf8Var.p0(true)) {
                    v06 I = v06.I(hf8Var.k0.w, hf8Var.c0, view);
                    I.b(R.drawable.msg_edit, ki6.M0(2131748528, null), new od8(hf8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, ki6.M0(2131748527, null), new od8(hf8Var, (byte) 7), hf8Var.l3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                hf8Var.m0.j(hf8Var.p0(false));
                break;
        }
        return true;
    }
}
