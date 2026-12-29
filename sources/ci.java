// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                c61 c61Var = (c61) view;
                c61Var.requestFocus();
                nm.J3(c61Var);
                break;
            case 3:
                l52 l52Var = (l52) view;
                l52Var.requestFocus();
                nm.J3(l52Var);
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
                l52 l52Var2 = (l52) view;
                l52Var2.requestFocus();
                nm.J3(l52Var2);
                break;
        }
    }
}
