// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ dh(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ij ijVar = (ij) view;
                ijVar.requestFocus();
                cm.H3(ijVar);
                break;
            case 1:
                g00 g00Var = (g00) view;
                g00Var.requestFocus();
                cm.H3(g00Var);
                break;
            case 2:
                k61 k61Var = (k61) view;
                k61Var.requestFocus();
                cm.H3(k61Var);
                break;
            case 3:
                u62 u62Var = (u62) view;
                u62Var.requestFocus();
                cm.H3(u62Var);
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
                u62 u62Var2 = (u62) view;
                u62Var2.requestFocus();
                cm.H3(u62Var2);
                break;
        }
    }
}
