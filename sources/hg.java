// default package

import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ LinearLayout c;

    public /* synthetic */ hg(LinearLayout linearLayout, int[] iArr) {
        this.c = linearLayout;
        this.b = iArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        LinearLayout linearLayout = this.c;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    kd9 kd9Var = (kd9) linearLayout.getChildAt(i);
                    kd9Var.c.a(kd9Var == view, true);
                }
                iArr[0] = mxb.f[((Integer) view.getTag()).intValue()];
                break;
            default:
                iArr[0] = ((Integer) view.getTag()).intValue();
                int childCount2 = linearLayout.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    View childAt = linearLayout.getChildAt(i2);
                    if (childAt instanceof kd9) {
                        ((kd9) childAt).c.a(childAt == view, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ hg(int[] iArr, LinearLayout linearLayout) {
        this.b = iArr;
        this.c = linearLayout;
    }
}
