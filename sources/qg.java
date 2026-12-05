// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ qg(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                vi viVar = (vi) view;
                viVar.requestFocus();
                pl.G3(viVar);
                break;
            case 1:
                pz pzVar = (pz) view;
                pzVar.requestFocus();
                pl.G3(pzVar);
                break;
            case 2:
                j51 j51Var = (j51) view;
                j51Var.requestFocus();
                pl.G3(j51Var);
                break;
            case 3:
                n52 n52Var = (n52) view;
                n52Var.requestFocus();
                pl.G3(n52Var);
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
                h09 h09Var = (h09) view;
                h09Var.requestFocus();
                pl.G3(h09Var);
                break;
            default:
                n52 n52Var2 = (n52) view;
                n52Var2.requestFocus();
                pl.G3(n52Var2);
                break;
        }
    }
}
