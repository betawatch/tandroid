// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ ch(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                hj hjVar = (hj) view;
                hjVar.requestFocus();
                bm.I3(hjVar);
                break;
            case 1:
                b00 b00Var = (b00) view;
                b00Var.requestFocus();
                bm.I3(b00Var);
                break;
            case 2:
                q51 q51Var = (q51) view;
                q51Var.requestFocus();
                bm.I3(q51Var);
                break;
            case 3:
                m52 m52Var = (m52) view;
                m52Var.requestFocus();
                bm.I3(m52Var);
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
                m52 m52Var2 = (m52) view;
                m52Var2.requestFocus();
                bm.I3(m52Var2);
                break;
        }
    }
}
