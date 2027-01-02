// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ gi(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                zj zjVar = (zj) view;
                zjVar.requestFocus();
                pm.J3(zjVar);
                break;
            case 1:
                k00 k00Var = (k00) view;
                k00Var.requestFocus();
                pm.J3(k00Var);
                break;
            case 2:
                k51 k51Var = (k51) view;
                k51Var.requestFocus();
                pm.J3(k51Var);
                break;
            case 3:
                u32 u32Var = (u32) view;
                u32Var.requestFocus();
                pm.J3(u32Var);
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
                u32 u32Var2 = (u32) view;
                u32Var2.requestFocus();
                pm.J3(u32Var2);
                break;
        }
    }
}
