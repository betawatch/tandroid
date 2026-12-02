// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ hg(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                mi miVar = (mi) view;
                miVar.requestFocus();
                gl.F3(miVar);
                break;
            case 1:
                bz bzVar = (bz) view;
                bzVar.requestFocus();
                gl.F3(bzVar);
                break;
            case 2:
                w41 w41Var = (w41) view;
                w41Var.requestFocus();
                gl.F3(w41Var);
                break;
            case 3:
                a52 a52Var = (a52) view;
                a52Var.requestFocus();
                gl.F3(a52Var);
                break;
            case 4:
                DatePicker datePicker = (DatePicker) view;
                int childCount = datePicker.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = datePicker.getChildAt(i);
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    layoutParams.width = -1;
                    childAt.setLayoutParams(layoutParams);
                }
                break;
            case 5:
                iy8 iy8Var = (iy8) view;
                iy8Var.requestFocus();
                gl.F3(iy8Var);
                break;
            default:
                a52 a52Var2 = (a52) view;
                a52Var2.requestFocus();
                gl.F3(a52Var2);
                break;
        }
    }
}
