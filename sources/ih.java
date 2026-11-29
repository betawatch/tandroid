// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ ih(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                nj njVar = (nj) view;
                njVar.requestFocus();
                hm.E3(njVar);
                break;
            case 1:
                pz pzVar = (pz) view;
                pzVar.requestFocus();
                hm.E3(pzVar);
                break;
            case 2:
                k51 k51Var = (k51) view;
                k51Var.requestFocus();
                hm.E3(k51Var);
                break;
            case 3:
                g52 g52Var = (g52) view;
                g52Var.requestFocus();
                hm.E3(g52Var);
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
                ew8 ew8Var = (ew8) view;
                ew8Var.requestFocus();
                hm.E3(ew8Var);
                break;
            default:
                g52 g52Var2 = (g52) view;
                g52Var2.requestFocus();
                hm.E3(g52Var2);
                break;
        }
    }
}
