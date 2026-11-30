// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ ig(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ni niVar = (ni) view;
                niVar.requestFocus();
                hl.F3(niVar);
                break;
            case 1:
                py pyVar = (py) view;
                pyVar.requestFocus();
                hl.F3(pyVar);
                break;
            case 2:
                l41 l41Var = (l41) view;
                l41Var.requestFocus();
                hl.F3(l41Var);
                break;
            case 3:
                k42 k42Var = (k42) view;
                k42Var.requestFocus();
                hl.F3(k42Var);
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
                ex8 ex8Var = (ex8) view;
                ex8Var.requestFocus();
                hl.F3(ex8Var);
                break;
            default:
                k42 k42Var2 = (k42) view;
                k42Var2.requestFocus();
                hl.F3(k42Var2);
                break;
        }
    }
}
