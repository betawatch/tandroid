// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                e71 e71Var = (e71) view;
                e71Var.requestFocus();
                an.J3(e71Var);
                break;
            case 3:
                k72 k72Var = (k72) view;
                k72Var.requestFocus();
                an.J3(k72Var);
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
                k72 k72Var2 = (k72) view;
                k72Var2.requestFocus();
                an.J3(k72Var2);
                break;
        }
    }
}
