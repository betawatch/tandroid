// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nj extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final /* synthetic */ gt7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj(Activity activity, mj mjVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = mjVar;
        this.c = new tre(":", 18.0f, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tre treVar;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = eve.A6;
                ((tre) obj).c((getWidth() - ((tre) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, eve.v0(null, i, false), canvas);
                if (!md6.c0) {
                    boolean z = ((mj) this.e).getValue() % 24 < 12;
                    if (this.b != z || (treVar = (tre) this.d) == null) {
                        this.b = z;
                        treVar = new tre(z ? "AM" : "PM", 18.0f, null);
                        this.d = treVar;
                    }
                    treVar.c((getWidth() / 2.0f) + pm.M(43.0f), (getHeight() / 2.0f) + pm.M(1.0f), 1.0f, eve.v0(null, i, false), canvas);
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
        gt7 gt7Var = this.e;
        Object obj = this.c;
        switch (b) {
            case 1:
                rj rjVar = (rj) gt7Var;
                qj qjVar = (qj) this.d;
                gt7 gt7Var2 = (gt7) obj;
                this.b = true;
                Point point = pm.q;
                i3 = point.x <= point.y ? 5 : 3;
                gt7Var2.setItemCount(i3);
                qjVar.setItemCount(i3);
                rjVar.setItemCount(i3);
                gt7Var2.getLayoutParams().height = pm.M(42.0f) * i3;
                qjVar.getLayoutParams().height = pm.M(42.0f) * i3;
                rjVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
                uj ujVar = (uj) gt7Var;
                sj sjVar = (sj) this.d;
                gt7 gt7Var3 = (gt7) obj;
                this.b = true;
                Point point2 = pm.q;
                i3 = point2.x <= point2.y ? 5 : 3;
                gt7Var3.setItemCount(i3);
                sjVar.setItemCount(i3);
                ujVar.setItemCount(i3);
                gt7Var3.getLayoutParams().height = pm.M(42.0f) * i3;
                sjVar.getLayoutParams().height = pm.M(42.0f) * i3;
                ujVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 3:
                yj yjVar = (yj) gt7Var;
                xj xjVar = (xj) this.d;
                gt7 gt7Var4 = (gt7) obj;
                this.b = true;
                Point point3 = pm.q;
                i3 = point3.x <= point3.y ? 5 : 3;
                gt7Var4.setItemCount(i3);
                xjVar.setItemCount(i3);
                yjVar.setItemCount(i3);
                gt7Var4.getLayoutParams().height = pm.M(42.0f) * i3;
                xjVar.getLayoutParams().height = pm.M(42.0f) * i3;
                yjVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 4:
                bk bkVar = (bk) gt7Var;
                ak akVar = (ak) this.d;
                gt7 gt7Var5 = (gt7) obj;
                this.b = true;
                Point point4 = pm.q;
                i3 = point4.x <= point4.y ? 5 : 3;
                gt7Var5.setItemCount(i3);
                akVar.setItemCount(i3);
                bkVar.setItemCount(i3);
                gt7Var5.getLayoutParams().height = pm.M(42.0f) * i3;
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
                gt7Var.setItemCount(i3);
                gt7Var.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 6:
                nk nkVar = (nk) gt7Var;
                mk mkVar = (mk) this.d;
                gt7 gt7Var6 = (gt7) obj;
                this.b = true;
                Point point6 = pm.q;
                i3 = point6.x <= point6.y ? 5 : 3;
                gt7Var6.setItemCount(i3);
                mkVar.setItemCount(i3);
                nkVar.setItemCount(i3);
                gt7Var6.getLayoutParams().height = pm.M(42.0f) * i3;
                mkVar.getLayoutParams().height = pm.M(42.0f) * i3;
                nkVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 7:
                this.b = true;
                gt7 gt7Var7 = (gt7) obj;
                gt7Var7.setItemCount(5);
                qa5 qa5Var = (qa5) this.d;
                qa5Var.setItemCount(5);
                ra5 ra5Var = (ra5) gt7Var;
                ra5Var.setItemCount(5);
                gt7Var7.getLayoutParams().height = pm.M(54.0f) * 5;
                qa5Var.getLayoutParams().height = pm.M(54.0f) * 5;
                ra5Var.getLayoutParams().height = pm.M(54.0f) * 5;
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
    public /* synthetic */ nj(Context context, gt7 gt7Var, gt7 gt7Var2, gt7 gt7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = gt7Var;
        this.d = gt7Var2;
        this.e = gt7Var3;
        this.b = false;
    }
}
