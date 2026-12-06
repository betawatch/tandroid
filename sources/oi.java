// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oi extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final /* synthetic */ ww7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi(Activity activity, ni niVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = niVar;
        this.c = new hsb(":", 18.0f, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hsb hsbVar;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = svb.G6;
                ((hsb) obj).c((getWidth() - ((hsb) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, svb.x0(null, i, false), canvas);
                if (!fg6.c0) {
                    boolean z = ((ni) this.e).getValue() % 24 < 12;
                    if (this.b != z || (hsbVar = (hsb) this.d) == null) {
                        this.b = z;
                        hsbVar = new hsb(z ? "AM" : "PM", 18.0f, null);
                        this.d = hsbVar;
                    }
                    hsbVar.c((getWidth() / 2.0f) + ul.M(43.0f), (getHeight() / 2.0f) + ul.M(1.0f), 1.0f, svb.x0(null, i, false), canvas);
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
        ww7 ww7Var = this.e;
        switch (b) {
            case 1:
                si siVar = (si) ww7Var;
                ri riVar = (ri) this.d;
                ww7 ww7Var2 = (ww7) obj;
                this.b = true;
                Point point = ul.q;
                i3 = point.x > point.y ? 3 : 5;
                ww7Var2.setItemCount(i3);
                riVar.setItemCount(i3);
                siVar.setItemCount(i3);
                ww7Var2.getLayoutParams().height = ul.M(42.0f) * i3;
                riVar.getLayoutParams().height = ul.M(42.0f) * i3;
                siVar.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
                vi viVar = (vi) ww7Var;
                ti tiVar = (ti) this.d;
                ww7 ww7Var3 = (ww7) obj;
                this.b = true;
                Point point2 = ul.q;
                i3 = point2.x > point2.y ? 3 : 5;
                ww7Var3.setItemCount(i3);
                tiVar.setItemCount(i3);
                viVar.setItemCount(i3);
                ww7Var3.getLayoutParams().height = ul.M(42.0f) * i3;
                tiVar.getLayoutParams().height = ul.M(42.0f) * i3;
                viVar.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 3:
                aj ajVar = (aj) ww7Var;
                zi ziVar = (zi) this.d;
                ww7 ww7Var4 = (ww7) obj;
                this.b = true;
                Point point3 = ul.q;
                i3 = point3.x > point3.y ? 3 : 5;
                ww7Var4.setItemCount(i3);
                ziVar.setItemCount(i3);
                ajVar.setItemCount(i3);
                ww7Var4.getLayoutParams().height = ul.M(42.0f) * i3;
                ziVar.getLayoutParams().height = ul.M(42.0f) * i3;
                ajVar.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 4:
                dj djVar = (dj) ww7Var;
                cj cjVar = (cj) this.d;
                ww7 ww7Var5 = (ww7) obj;
                this.b = true;
                Point point4 = ul.q;
                i3 = point4.x > point4.y ? 3 : 5;
                ww7Var5.setItemCount(i3);
                cjVar.setItemCount(i3);
                djVar.setItemCount(i3);
                ww7Var5.getLayoutParams().height = ul.M(42.0f) * i3;
                cjVar.getLayoutParams().height = ul.M(42.0f) * i3;
                djVar.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 5:
                ij ijVar = (ij) this.d;
                hj hjVar = (hj) obj;
                this.b = true;
                Point point5 = ul.q;
                i3 = point5.x > point5.y ? 3 : 5;
                hjVar.setItemCount(i3);
                hjVar.getLayoutParams().height = ul.M(42.0f) * i3;
                ijVar.setItemCount(i3);
                ijVar.getLayoutParams().height = ul.M(42.0f) * i3;
                ww7Var.setItemCount(i3);
                ww7Var.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 6:
                ww7 ww7Var6 = (ww7) this.d;
                ww7 ww7Var7 = (ww7) obj;
                this.b = true;
                Point point6 = ul.q;
                i3 = point6.x > point6.y ? 3 : 5;
                ww7Var7.setItemCount(i3);
                ww7Var6.setItemCount(i3);
                ww7Var.setItemCount(i3);
                ww7Var7.getLayoutParams().height = ul.M(42.0f) * i3;
                ww7Var6.getLayoutParams().height = ul.M(42.0f) * i3;
                ww7Var.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 7:
                qj qjVar = (qj) ww7Var;
                pj pjVar = (pj) this.d;
                ww7 ww7Var8 = (ww7) obj;
                this.b = true;
                Point point7 = ul.q;
                i3 = point7.x > point7.y ? 3 : 5;
                ww7Var8.setItemCount(i3);
                pjVar.setItemCount(i3);
                qjVar.setItemCount(i3);
                ww7Var8.getLayoutParams().height = ul.M(42.0f) * i3;
                pjVar.getLayoutParams().height = ul.M(42.0f) * i3;
                qjVar.getLayoutParams().height = ul.M(42.0f) * i3;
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
    public /* synthetic */ oi(Context context, ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = ww7Var;
        this.d = ww7Var2;
        this.e = ww7Var3;
        this.b = false;
    }
}
