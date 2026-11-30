// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                py pyVar = (py) view;
                pyVar.requestFocus();
                gl.F3(pyVar);
                break;
            case 2:
                l41 l41Var = (l41) view;
                l41Var.requestFocus();
                gl.F3(l41Var);
                break;
            case 3:
                k42 k42Var = (k42) view;
                k42Var.requestFocus();
                gl.F3(k42Var);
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
                vv8 vv8Var = (vv8) view;
                vv8Var.requestFocus();
                gl.F3(vv8Var);
                break;
            default:
                k42 k42Var2 = (k42) view;
                k42Var2.requestFocus();
                gl.F3(k42Var2);
                break;
        }
    }
}
