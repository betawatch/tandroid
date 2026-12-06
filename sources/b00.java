// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class b00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dy0 b;

    public /* synthetic */ b00(dy0 dy0Var, byte b) {
        this.a = b;
        this.b = dy0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        dy0 dy0Var = this.b;
        switch (b) {
            case 0:
                dy0Var.run();
                break;
            default:
                RectF rectF = ProfileActivity.s7;
                dy0Var.run();
                break;
        }
    }
}
