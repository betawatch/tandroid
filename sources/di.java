// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ di(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ik ikVar = (ik) view;
                ikVar.requestFocus();
                cn.I3(ikVar);
                break;
            case 1:
                g10 g10Var = (g10) view;
                g10Var.requestFocus();
                cn.I3(g10Var);
                break;
            case 2:
                k71 k71Var = (k71) view;
                k71Var.requestFocus();
                cn.I3(k71Var);
                break;
            case 3:
                r72 r72Var = (r72) view;
                r72Var.requestFocus();
                cn.I3(r72Var);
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
                r72 r72Var2 = (r72) view;
                r72Var2.requestFocus();
                cn.I3(r72Var2);
                break;
        }
    }
}
