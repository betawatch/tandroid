// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tj extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ c08 c;
    public final /* synthetic */ c08 d;
    public final /* synthetic */ c08 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tj(Context context, c08 c08Var, c08 c08Var2, c08 c08Var3, byte b) {
        super(context);
        this.a = b;
        this.c = c08Var;
        this.d = c08Var2;
        this.e = c08Var3;
        this.b = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        c08 c08Var = this.c;
        c08 c08Var2 = this.d;
        c08 c08Var3 = this.e;
        switch (b) {
            case 0:
                this.b = true;
                Point point = nm.q;
                i3 = point.x > point.y ? 3 : 5;
                c08Var.setItemCount(i3);
                c08Var2.setItemCount(i3);
                c08Var3.setItemCount(i3);
                c08Var.getLayoutParams().height = nm.M(42.0f) * i3;
                c08Var2.getLayoutParams().height = nm.M(42.0f) * i3;
                c08Var3.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                this.b = true;
                Point point2 = nm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                c08Var.setItemCount(i3);
                c08Var2.setItemCount(i3);
                c08Var3.setItemCount(i3);
                c08Var.getLayoutParams().height = nm.M(42.0f) * i3;
                c08Var2.getLayoutParams().height = nm.M(42.0f) * i3;
                c08Var3.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }
}
