// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                o52 o52Var = (o52) view;
                o52Var.requestFocus();
                pl.G3(o52Var);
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
                az8 az8Var = (az8) view;
                az8Var.requestFocus();
                pl.G3(az8Var);
                break;
            default:
                o52 o52Var2 = (o52) view;
                o52Var2.requestFocus();
                pl.G3(o52Var2);
                break;
        }
    }
}
