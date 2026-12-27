// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                hk hkVar = (hk) view;
                hkVar.requestFocus();
                an.J3(hkVar);
                break;
            case 1:
                e10 e10Var = (e10) view;
                e10Var.requestFocus();
                an.J3(e10Var);
                break;
            case 2:
                d71 d71Var = (d71) view;
                d71Var.requestFocus();
                an.J3(d71Var);
                break;
            case 3:
                j72 j72Var = (j72) view;
                j72Var.requestFocus();
                an.J3(j72Var);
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
                j72 j72Var2 = (j72) view;
                j72Var2.requestFocus();
                an.J3(j72Var2);
                break;
        }
    }
}
