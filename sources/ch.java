// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ ch(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                hj hjVar = (hj) view;
                hjVar.requestFocus();
                bm.H3(hjVar);
                break;
            case 1:
                a00 a00Var = (a00) view;
                a00Var.requestFocus();
                bm.H3(a00Var);
                break;
            case 2:
                t51 t51Var = (t51) view;
                t51Var.requestFocus();
                bm.H3(t51Var);
                break;
            case 3:
                s52 s52Var = (s52) view;
                s52Var.requestFocus();
                bm.H3(s52Var);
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
                s52 s52Var2 = (s52) view;
                s52Var2.requestFocus();
                bm.H3(s52Var2);
                break;
        }
    }
}
