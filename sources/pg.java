// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ pg(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ui uiVar = (ui) view;
                uiVar.requestFocus();
                ol.F3(uiVar);
                break;
            case 1:
                oz ozVar = (oz) view;
                ozVar.requestFocus();
                ol.F3(ozVar);
                break;
            case 2:
                i51 i51Var = (i51) view;
                i51Var.requestFocus();
                ol.F3(i51Var);
                break;
            case 3:
                n52 n52Var = (n52) view;
                n52Var.requestFocus();
                ol.F3(n52Var);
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
                yy8 yy8Var = (yy8) view;
                yy8Var.requestFocus();
                ol.F3(yy8Var);
                break;
            default:
                n52 n52Var2 = (n52) view;
                n52Var2.requestFocus();
                ol.F3(n52Var2);
                break;
        }
    }
}
