// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class po1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy5 b;

    public /* synthetic */ po1(sy5 sy5Var, uc ucVar) {
        this.a = (byte) 1;
        this.b = sy5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sy5 sy5Var = this.b;
        switch (b) {
            case 0:
                sy5Var.s();
                break;
            case 1:
                if (sy5Var.Q) {
                    sy5Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                sy5Var.s();
                break;
            default:
                sy5Var.s();
                break;
        }
    }

    public /* synthetic */ po1(sy5 sy5Var, byte b) {
        this.a = b;
        this.b = sy5Var;
    }
}
