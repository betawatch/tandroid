// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ ci(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                xj xjVar = (xj) view;
                xjVar.requestFocus();
                nm.J3(xjVar);
                break;
            case 1:
                p00 p00Var = (p00) view;
                p00Var.requestFocus();
                nm.J3(p00Var);
                break;
            case 2:
                b61 b61Var = (b61) view;
                b61Var.requestFocus();
                nm.J3(b61Var);
                break;
            case 3:
                k52 k52Var = (k52) view;
                k52Var.requestFocus();
                nm.J3(k52Var);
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
            default:
                k52 k52Var2 = (k52) view;
                k52Var2.requestFocus();
                nm.J3(k52Var2);
                break;
        }
    }
}
