// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ui extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final /* synthetic */ oy7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui(Activity activity, ti tiVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = tiVar;
        this.c = new tub(":", 18.0f, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tub tubVar;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = cyb.A6;
                ((tub) obj).c((getWidth() - ((tub) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, cyb.v0(null, i, false), canvas);
                if (!hi6.c0) {
                    boolean z = ((ti) this.e).getValue() % 24 < 12;
                    if (this.b != z || (tubVar = (tub) this.d) == null) {
                        this.b = z;
                        tubVar = new tub(z ? "AM" : "PM", 18.0f, null);
                        this.d = tubVar;
                    }
                    tubVar.c((getWidth() / 2.0f) + bm.M(43.0f), (getHeight() / 2.0f) + bm.M(1.0f), 1.0f, cyb.v0(null, i, false), canvas);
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
        oy7 oy7Var = this.e;
        switch (b) {
            case 1:
                yi yiVar = (yi) oy7Var;
                xi xiVar = (xi) this.d;
                oy7 oy7Var2 = (oy7) obj;
                this.b = true;
                Point point = bm.q;
                i3 = point.x > point.y ? 3 : 5;
                oy7Var2.setItemCount(i3);
                xiVar.setItemCount(i3);
                yiVar.setItemCount(i3);
                oy7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
                xiVar.getLayoutParams().height = bm.M(42.0f) * i3;
                yiVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
                bj bjVar = (bj) oy7Var;
                zi ziVar = (zi) this.d;
                oy7 oy7Var3 = (oy7) obj;
                this.b = true;
                Point point2 = bm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                oy7Var3.setItemCount(i3);
                ziVar.setItemCount(i3);
                bjVar.setItemCount(i3);
                oy7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
                ziVar.getLayoutParams().height = bm.M(42.0f) * i3;
                bjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 3:
                gj gjVar = (gj) oy7Var;
                fj fjVar = (fj) this.d;
                oy7 oy7Var4 = (oy7) obj;
                this.b = true;
                Point point3 = bm.q;
                i3 = point3.x > point3.y ? 3 : 5;
                oy7Var4.setItemCount(i3);
                fjVar.setItemCount(i3);
                gjVar.setItemCount(i3);
                oy7Var4.getLayoutParams().height = bm.M(42.0f) * i3;
                fjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                gjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 4:
                jj jjVar = (jj) oy7Var;
                ij ijVar = (ij) this.d;
                oy7 oy7Var5 = (oy7) obj;
                this.b = true;
                Point point4 = bm.q;
                i3 = point4.x > point4.y ? 3 : 5;
                oy7Var5.setItemCount(i3);
                ijVar.setItemCount(i3);
                jjVar.setItemCount(i3);
                oy7Var5.getLayoutParams().height = bm.M(42.0f) * i3;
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
                oy7Var.setItemCount(i3);
                oy7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 6:
                oy7 oy7Var6 = (oy7) this.d;
                oy7 oy7Var7 = (oy7) obj;
                this.b = true;
                Point point6 = bm.q;
                i3 = point6.x > point6.y ? 3 : 5;
                oy7Var7.setItemCount(i3);
                oy7Var6.setItemCount(i3);
                oy7Var.setItemCount(i3);
                oy7Var7.getLayoutParams().height = bm.M(42.0f) * i3;
                oy7Var6.getLayoutParams().height = bm.M(42.0f) * i3;
                oy7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 7:
                wj wjVar = (wj) oy7Var;
                vj vjVar = (vj) this.d;
                oy7 oy7Var8 = (oy7) obj;
                this.b = true;
                Point point7 = bm.q;
                i3 = point7.x > point7.y ? 3 : 5;
                oy7Var8.setItemCount(i3);
                vjVar.setItemCount(i3);
                wjVar.setItemCount(i3);
                oy7Var8.getLayoutParams().height = bm.M(42.0f) * i3;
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
    public /* synthetic */ ui(Context context, oy7 oy7Var, oy7 oy7Var2, oy7 oy7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = oy7Var;
        this.d = oy7Var2;
        this.e = oy7Var3;
        this.b = false;
    }
}
