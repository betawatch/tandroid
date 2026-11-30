// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw5 b;

    public /* synthetic */ sn1(jw5 jw5Var, kc kcVar) {
        this.a = (byte) 1;
        this.b = jw5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jw5 jw5Var = this.b;
        switch (b) {
            case 0:
                jw5Var.s();
                break;
            case 1:
                if (jw5Var.O) {
                    jw5Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                jw5Var.s();
                break;
            default:
                jw5Var.s();
                break;
        }
    }

    public /* synthetic */ sn1(jw5 jw5Var, byte b) {
        this.a = b;
        this.b = jw5Var;
    }
}
