// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                zy8 zy8Var = (zy8) view;
                zy8Var.requestFocus();
                ol.F3(zy8Var);
                break;
            default:
                n52 n52Var2 = (n52) view;
                n52Var2.requestFocus();
                ol.F3(n52Var2);
                break;
        }
    }
}
