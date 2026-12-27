// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uj extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final /* synthetic */ o58 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj(Activity activity, tj tjVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = tjVar;
        this.c = new vmd(":", 18.0f, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vmd vmdVar;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = fqd.A6;
                ((vmd) obj).c((getWidth() - ((vmd) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, fqd.v0(null, i, false), canvas);
                if (!oo6.c0) {
                    boolean z = ((tj) this.e).getValue() % 24 < 12;
                    if (this.b != z || (vmdVar = (vmd) this.d) == null) {
                        this.b = z;
                        vmdVar = new vmd(z ? "AM" : "PM", 18.0f, null);
                        this.d = vmdVar;
                    }
                    vmdVar.c((getWidth() / 2.0f) + an.M(43.0f), (getHeight() / 2.0f) + an.M(1.0f), 1.0f, fqd.v0(null, i, false), canvas);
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
        o58 o58Var = this.e;
        switch (b) {
            case 1:
                yj yjVar = (yj) o58Var;
                xj xjVar = (xj) this.d;
                o58 o58Var2 = (o58) obj;
                this.b = true;
                Point point = an.q;
                i3 = point.x > point.y ? 3 : 5;
                o58Var2.setItemCount(i3);
                xjVar.setItemCount(i3);
                yjVar.setItemCount(i3);
                o58Var2.getLayoutParams().height = an.M(42.0f) * i3;
                xjVar.getLayoutParams().height = an.M(42.0f) * i3;
                yjVar.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
                bk bkVar = (bk) o58Var;
                zj zjVar = (zj) this.d;
                o58 o58Var3 = (o58) obj;
                this.b = true;
                Point point2 = an.q;
                i3 = point2.x > point2.y ? 3 : 5;
                o58Var3.setItemCount(i3);
                zjVar.setItemCount(i3);
                bkVar.setItemCount(i3);
                o58Var3.getLayoutParams().height = an.M(42.0f) * i3;
                zjVar.getLayoutParams().height = an.M(42.0f) * i3;
                bkVar.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 3:
                gk gkVar = (gk) o58Var;
                fk fkVar = (fk) this.d;
                o58 o58Var4 = (o58) obj;
                this.b = true;
                Point point3 = an.q;
                i3 = point3.x > point3.y ? 3 : 5;
                o58Var4.setItemCount(i3);
                fkVar.setItemCount(i3);
                gkVar.setItemCount(i3);
                o58Var4.getLayoutParams().height = an.M(42.0f) * i3;
                fkVar.getLayoutParams().height = an.M(42.0f) * i3;
                gkVar.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 4:
                jk jkVar = (jk) o58Var;
                ik ikVar = (ik) this.d;
                o58 o58Var5 = (o58) obj;
                this.b = true;
                Point point4 = an.q;
                i3 = point4.x > point4.y ? 3 : 5;
                o58Var5.setItemCount(i3);
                ikVar.setItemCount(i3);
                jkVar.setItemCount(i3);
                o58Var5.getLayoutParams().height = an.M(42.0f) * i3;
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
                o58Var.setItemCount(i3);
                o58Var.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 6:
                o58 o58Var6 = (o58) this.d;
                o58 o58Var7 = (o58) obj;
                this.b = true;
                Point point6 = an.q;
                i3 = point6.x > point6.y ? 3 : 5;
                o58Var7.setItemCount(i3);
                o58Var6.setItemCount(i3);
                o58Var.setItemCount(i3);
                o58Var7.getLayoutParams().height = an.M(42.0f) * i3;
                o58Var6.getLayoutParams().height = an.M(42.0f) * i3;
                o58Var.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 7:
                wk wkVar = (wk) o58Var;
                vk vkVar = (vk) this.d;
                o58 o58Var8 = (o58) obj;
                this.b = true;
                Point point7 = an.q;
                i3 = point7.x > point7.y ? 3 : 5;
                o58Var8.setItemCount(i3);
                vkVar.setItemCount(i3);
                wkVar.setItemCount(i3);
                o58Var8.getLayoutParams().height = an.M(42.0f) * i3;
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
    public /* synthetic */ uj(Context context, o58 o58Var, o58 o58Var2, o58 o58Var3, byte b) {
        super(context);
        this.a = b;
        this.c = o58Var;
        this.d = o58Var2;
        this.e = o58Var3;
        this.b = false;
    }
}
