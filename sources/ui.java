// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ui extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final /* synthetic */ ry7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui(Activity activity, ti tiVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = tiVar;
        this.c = new xub(":", 18.0f, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xub xubVar;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = gyb.A6;
                ((xub) obj).c((getWidth() - ((xub) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, gyb.v0(null, i, false), canvas);
                if (!ki6.c0) {
                    boolean z = ((ti) this.e).getValue() % 24 < 12;
                    if (this.b != z || (xubVar = (xub) this.d) == null) {
                        this.b = z;
                        xubVar = new xub(z ? "AM" : "PM", 18.0f, null);
                        this.d = xubVar;
                    }
                    xubVar.c((getWidth() / 2.0f) + bm.M(43.0f), (getHeight() / 2.0f) + bm.M(1.0f), 1.0f, gyb.v0(null, i, false), canvas);
                }
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        Object obj = this.c;
        ry7 ry7Var = this.e;
        switch (b) {
            case 1:
                yi yiVar = (yi) ry7Var;
                xi xiVar = (xi) this.d;
                ry7 ry7Var2 = (ry7) obj;
                this.b = true;
                Point point = bm.q;
                i3 = point.x > point.y ? 3 : 5;
                ry7Var2.setItemCount(i3);
                xiVar.setItemCount(i3);
                yiVar.setItemCount(i3);
                ry7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
                xiVar.getLayoutParams().height = bm.M(42.0f) * i3;
                yiVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
                bj bjVar = (bj) ry7Var;
                zi ziVar = (zi) this.d;
                ry7 ry7Var3 = (ry7) obj;
                this.b = true;
                Point point2 = bm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                ry7Var3.setItemCount(i3);
                ziVar.setItemCount(i3);
                bjVar.setItemCount(i3);
                ry7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
                ziVar.getLayoutParams().height = bm.M(42.0f) * i3;
                bjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 3:
                gj gjVar = (gj) ry7Var;
                fj fjVar = (fj) this.d;
                ry7 ry7Var4 = (ry7) obj;
                this.b = true;
                Point point3 = bm.q;
                i3 = point3.x > point3.y ? 3 : 5;
                ry7Var4.setItemCount(i3);
                fjVar.setItemCount(i3);
                gjVar.setItemCount(i3);
                ry7Var4.getLayoutParams().height = bm.M(42.0f) * i3;
                fjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                gjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 4:
                jj jjVar = (jj) ry7Var;
                ij ijVar = (ij) this.d;
                ry7 ry7Var5 = (ry7) obj;
                this.b = true;
                Point point4 = bm.q;
                i3 = point4.x > point4.y ? 3 : 5;
                ry7Var5.setItemCount(i3);
                ijVar.setItemCount(i3);
                jjVar.setItemCount(i3);
                ry7Var5.getLayoutParams().height = bm.M(42.0f) * i3;
                ijVar.getLayoutParams().height = bm.M(42.0f) * i3;
                jjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 5:
                oj ojVar = (oj) this.d;
                nj njVar = (nj) obj;
                this.b = true;
                Point point5 = bm.q;
                i3 = point5.x > point5.y ? 3 : 5;
                njVar.setItemCount(i3);
                njVar.getLayoutParams().height = bm.M(42.0f) * i3;
                ojVar.setItemCount(i3);
                ojVar.getLayoutParams().height = bm.M(42.0f) * i3;
                ry7Var.setItemCount(i3);
                ry7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 6:
                ry7 ry7Var6 = (ry7) this.d;
                ry7 ry7Var7 = (ry7) obj;
                this.b = true;
                Point point6 = bm.q;
                i3 = point6.x > point6.y ? 3 : 5;
                ry7Var7.setItemCount(i3);
                ry7Var6.setItemCount(i3);
                ry7Var.setItemCount(i3);
                ry7Var7.getLayoutParams().height = bm.M(42.0f) * i3;
                ry7Var6.getLayoutParams().height = bm.M(42.0f) * i3;
                ry7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 7:
                wj wjVar = (wj) ry7Var;
                vj vjVar = (vj) this.d;
                ry7 ry7Var8 = (ry7) obj;
                this.b = true;
                Point point7 = bm.q;
                i3 = point7.x > point7.y ? 3 : 5;
                ry7Var8.setItemCount(i3);
                vjVar.setItemCount(i3);
                wjVar.setItemCount(i3);
                ry7Var8.getLayoutParams().height = bm.M(42.0f) * i3;
                vjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                wjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 1:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            case 2:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            case 3:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            case 4:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            case 5:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            case 6:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            case 7:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui(Context context, ry7 ry7Var, ry7 ry7Var2, ry7 ry7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = ry7Var;
        this.d = ry7Var2;
        this.e = ry7Var3;
        this.b = false;
    }
}
