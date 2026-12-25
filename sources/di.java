// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                i71 i71Var = (i71) view;
                i71Var.requestFocus();
                cn.I3(i71Var);
                break;
            case 3:
                p72 p72Var = (p72) view;
                p72Var.requestFocus();
                cn.I3(p72Var);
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
                p72 p72Var2 = (p72) view;
                p72Var2.requestFocus();
                cn.I3(p72Var2);
                break;
        }
    }
}
