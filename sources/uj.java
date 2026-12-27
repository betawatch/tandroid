// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class uj extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final /* synthetic */ c68 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj(Activity activity, tj tjVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = tjVar;
        this.c = new eod(":", 18.0f, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        eod eodVar;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = ord.A6;
                ((eod) obj).c((getWidth() - ((eod) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, ord.v0(null, i, false), canvas);
                if (!qo6.c0) {
                    boolean z = ((tj) this.e).getValue() % 24 < 12;
                    if (this.b != z || (eodVar = (eod) this.d) == null) {
                        this.b = z;
                        eodVar = new eod(z ? "AM" : "PM", 18.0f, null);
                        this.d = eodVar;
                    }
                    eodVar.c((getWidth() / 2.0f) + an.M(43.0f), (getHeight() / 2.0f) + an.M(1.0f), 1.0f, ord.v0(null, i, false), canvas);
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
        c68 c68Var = this.e;
        switch (b) {
            case 1:
                yj yjVar = (yj) c68Var;
                xj xjVar = (xj) this.d;
                c68 c68Var2 = (c68) obj;
                this.b = true;
                Point point = an.q;
                i3 = point.x > point.y ? 3 : 5;
                c68Var2.setItemCount(i3);
                xjVar.setItemCount(i3);
                yjVar.setItemCount(i3);
                c68Var2.getLayoutParams().height = an.M(42.0f) * i3;
                xjVar.getLayoutParams().height = an.M(42.0f) * i3;
                yjVar.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
                bk bkVar = (bk) c68Var;
                zj zjVar = (zj) this.d;
                c68 c68Var3 = (c68) obj;
                this.b = true;
                Point point2 = an.q;
                i3 = point2.x > point2.y ? 3 : 5;
                c68Var3.setItemCount(i3);
                zjVar.setItemCount(i3);
                bkVar.setItemCount(i3);
                c68Var3.getLayoutParams().height = an.M(42.0f) * i3;
                zjVar.getLayoutParams().height = an.M(42.0f) * i3;
                bkVar.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 3:
                gk gkVar = (gk) c68Var;
                fk fkVar = (fk) this.d;
                c68 c68Var4 = (c68) obj;
                this.b = true;
                Point point3 = an.q;
                i3 = point3.x > point3.y ? 3 : 5;
                c68Var4.setItemCount(i3);
                fkVar.setItemCount(i3);
                gkVar.setItemCount(i3);
                c68Var4.getLayoutParams().height = an.M(42.0f) * i3;
                fkVar.getLayoutParams().height = an.M(42.0f) * i3;
                gkVar.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 4:
                jk jkVar = (jk) c68Var;
                ik ikVar = (ik) this.d;
                c68 c68Var5 = (c68) obj;
                this.b = true;
                Point point4 = an.q;
                i3 = point4.x > point4.y ? 3 : 5;
                c68Var5.setItemCount(i3);
                ikVar.setItemCount(i3);
                jkVar.setItemCount(i3);
                c68Var5.getLayoutParams().height = an.M(42.0f) * i3;
                ikVar.getLayoutParams().height = an.M(42.0f) * i3;
                jkVar.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 5:
                ok okVar = (ok) this.d;
                nk nkVar = (nk) obj;
                this.b = true;
                Point point5 = an.q;
                i3 = point5.x > point5.y ? 3 : 5;
                nkVar.setItemCount(i3);
                nkVar.getLayoutParams().height = an.M(42.0f) * i3;
                okVar.setItemCount(i3);
                okVar.getLayoutParams().height = an.M(42.0f) * i3;
                c68Var.setItemCount(i3);
                c68Var.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 6:
                c68 c68Var6 = (c68) this.d;
                c68 c68Var7 = (c68) obj;
                this.b = true;
                Point point6 = an.q;
                i3 = point6.x > point6.y ? 3 : 5;
                c68Var7.setItemCount(i3);
                c68Var6.setItemCount(i3);
                c68Var.setItemCount(i3);
                c68Var7.getLayoutParams().height = an.M(42.0f) * i3;
                c68Var6.getLayoutParams().height = an.M(42.0f) * i3;
                c68Var.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 7:
                wk wkVar = (wk) c68Var;
                vk vkVar = (vk) this.d;
                c68 c68Var8 = (c68) obj;
                this.b = true;
                Point point7 = an.q;
                i3 = point7.x > point7.y ? 3 : 5;
                c68Var8.setItemCount(i3);
                vkVar.setItemCount(i3);
                wkVar.setItemCount(i3);
                c68Var8.getLayoutParams().height = an.M(42.0f) * i3;
                vkVar.getLayoutParams().height = an.M(42.0f) * i3;
                wkVar.getLayoutParams().height = an.M(42.0f) * i3;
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
    public /* synthetic */ uj(Context context, c68 c68Var, c68 c68Var2, c68 c68Var3, byte b) {
        super(context);
        this.a = b;
        this.c = c68Var;
        this.d = c68Var2;
        this.e = c68Var3;
        this.b = false;
    }
}
