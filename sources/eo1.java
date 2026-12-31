// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class eo1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx5 b;

    public /* synthetic */ eo1(wx5 wx5Var, ud udVar) {
        this.a = (byte) 1;
        this.b = wx5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wx5 wx5Var = this.b;
        switch (b) {
            case 0:
                wx5Var.s();
                break;
            case 1:
                if (wx5Var.Q) {
                    wx5Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.m9;
                wx5Var.s();
                break;
            default:
                wx5Var.s();
                break;
        }
    }

    public /* synthetic */ eo1(wx5 wx5Var, byte b) {
        this.a = b;
        this.b = wx5Var;
    }
}
