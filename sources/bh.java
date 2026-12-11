// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ bh(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                gj gjVar = (gj) view;
                gjVar.requestFocus();
                am.H3(gjVar);
                break;
            case 1:
                zz zzVar = (zz) view;
                zzVar.requestFocus();
                am.H3(zzVar);
                break;
            case 2:
                t51 t51Var = (t51) view;
                t51Var.requestFocus();
                am.H3(t51Var);
                break;
            case 3:
                s52 s52Var = (s52) view;
                s52Var.requestFocus();
                am.H3(s52Var);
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
                am.H3(s52Var2);
                break;
        }
    }
}
