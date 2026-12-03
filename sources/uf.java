// default package

import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ LinearLayout c;

    public /* synthetic */ uf(LinearLayout linearLayout, int[] iArr) {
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
                    t79 t79Var = (t79) linearLayout.getChildAt(i);
                    t79Var.c.a(t79Var == view, true);
                }
                iArr[0] = wqb.f[((Integer) view.getTag()).intValue()];
                break;
            default:
                iArr[0] = ((Integer) view.getTag()).intValue();
                int childCount2 = linearLayout.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    View childAt = linearLayout.getChildAt(i2);
                    if (childAt instanceof t79) {
                        ((t79) childAt).c.a(childAt == view, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ uf(int[] iArr, LinearLayout linearLayout) {
        this.b = iArr;
        this.c = linearLayout;
    }
}
