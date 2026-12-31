// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nj extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final /* synthetic */ vv7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj(Activity activity, mj mjVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = mjVar;
        this.c = new ore(":", 18.0f, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ore oreVar;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = ave.A6;
                ((ore) obj).c((getWidth() - ((ore) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, ave.v0(null, i, false), canvas);
                if (!rf6.c0) {
                    boolean z = ((mj) this.e).getValue() % 24 < 12;
                    if (this.b != z || (oreVar = (ore) this.d) == null) {
                        this.b = z;
                        oreVar = new ore(z ? "AM" : "PM", 18.0f, null);
                        this.d = oreVar;
                    }
                    oreVar.c((getWidth() / 2.0f) + pm.M(43.0f), (getHeight() / 2.0f) + pm.M(1.0f), 1.0f, ave.v0(null, i, false), canvas);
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
        vv7 vv7Var = this.e;
        Object obj = this.c;
        switch (b) {
            case 1:
                rj rjVar = (rj) vv7Var;
                qj qjVar = (qj) this.d;
                vv7 vv7Var2 = (vv7) obj;
                this.b = true;
                Point point = pm.q;
                i3 = point.x <= point.y ? 5 : 3;
                vv7Var2.setItemCount(i3);
                qjVar.setItemCount(i3);
                rjVar.setItemCount(i3);
                vv7Var2.getLayoutParams().height = pm.M(42.0f) * i3;
                qjVar.getLayoutParams().height = pm.M(42.0f) * i3;
                rjVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
                uj ujVar = (uj) vv7Var;
                sj sjVar = (sj) this.d;
                vv7 vv7Var3 = (vv7) obj;
                this.b = true;
                Point point2 = pm.q;
                i3 = point2.x <= point2.y ? 5 : 3;
                vv7Var3.setItemCount(i3);
                sjVar.setItemCount(i3);
                ujVar.setItemCount(i3);
                vv7Var3.getLayoutParams().height = pm.M(42.0f) * i3;
                sjVar.getLayoutParams().height = pm.M(42.0f) * i3;
                ujVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 3:
                yj yjVar = (yj) vv7Var;
                xj xjVar = (xj) this.d;
                vv7 vv7Var4 = (vv7) obj;
                this.b = true;
                Point point3 = pm.q;
                i3 = point3.x <= point3.y ? 5 : 3;
                vv7Var4.setItemCount(i3);
                xjVar.setItemCount(i3);
                yjVar.setItemCount(i3);
                vv7Var4.getLayoutParams().height = pm.M(42.0f) * i3;
                xjVar.getLayoutParams().height = pm.M(42.0f) * i3;
                yjVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 4:
                bk bkVar = (bk) vv7Var;
                ak akVar = (ak) this.d;
                vv7 vv7Var5 = (vv7) obj;
                this.b = true;
                Point point4 = pm.q;
                i3 = point4.x <= point4.y ? 5 : 3;
                vv7Var5.setItemCount(i3);
                akVar.setItemCount(i3);
                bkVar.setItemCount(i3);
                vv7Var5.getLayoutParams().height = pm.M(42.0f) * i3;
                akVar.getLayoutParams().height = pm.M(42.0f) * i3;
                bkVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 5:
                gk gkVar = (gk) this.d;
                fk fkVar = (fk) obj;
                this.b = true;
                Point point5 = pm.q;
                i3 = point5.x <= point5.y ? 5 : 3;
                fkVar.setItemCount(i3);
                fkVar.getLayoutParams().height = pm.M(42.0f) * i3;
                gkVar.setItemCount(i3);
                gkVar.getLayoutParams().height = pm.M(42.0f) * i3;
                vv7Var.setItemCount(i3);
                vv7Var.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 6:
                nk nkVar = (nk) vv7Var;
                mk mkVar = (mk) this.d;
                vv7 vv7Var6 = (vv7) obj;
                this.b = true;
                Point point6 = pm.q;
                i3 = point6.x <= point6.y ? 5 : 3;
                vv7Var6.setItemCount(i3);
                mkVar.setItemCount(i3);
                nkVar.setItemCount(i3);
                vv7Var6.getLayoutParams().height = pm.M(42.0f) * i3;
                mkVar.getLayoutParams().height = pm.M(42.0f) * i3;
                nkVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 7:
                this.b = true;
                vv7 vv7Var7 = (vv7) obj;
                vv7Var7.setItemCount(5);
                mc5 mc5Var = (mc5) this.d;
                mc5Var.setItemCount(5);
                nc5 nc5Var = (nc5) vv7Var;
                nc5Var.setItemCount(5);
                vv7Var7.getLayoutParams().height = pm.M(54.0f) * 5;
                mc5Var.getLayoutParams().height = pm.M(54.0f) * 5;
                nc5Var.getLayoutParams().height = pm.M(54.0f) * 5;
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
    public /* synthetic */ nj(Context context, vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = vv7Var;
        this.d = vv7Var2;
        this.e = vv7Var3;
        this.b = false;
    }
}
