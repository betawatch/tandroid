// default package

import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ LinearLayout c;

    public /* synthetic */ gh(LinearLayout linearLayout, int[] iArr) {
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
                    i79 i79Var = (i79) linearLayout.getChildAt(i);
                    i79Var.c.a(i79Var == view, true);
                }
                iArr[0] = xre.f[((Integer) view.getTag()).intValue()];
                break;
            default:
                iArr[0] = ((Integer) view.getTag()).intValue();
                int childCount2 = linearLayout.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    View childAt = linearLayout.getChildAt(i2);
                    if (childAt instanceof i79) {
                        ((i79) childAt).c.a(childAt == view, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ gh(int[] iArr, LinearLayout linearLayout) {
        this.b = iArr;
        this.c = linearLayout;
    }
}
