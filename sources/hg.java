// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                hy8 hy8Var = (hy8) view;
                hy8Var.requestFocus();
                gl.F3(hy8Var);
                break;
            default:
                a52 a52Var2 = (a52) view;
                a52Var2.requestFocus();
                gl.F3(a52Var2);
                break;
        }
    }
}
