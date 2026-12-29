// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lj extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final /* synthetic */ c08 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj(Activity activity, kj kjVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = kjVar;
        this.c = new mie(":", 18.0f, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        mie mieVar;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = yle.A6;
                ((mie) obj).c((getWidth() - ((mie) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, yle.v0(null, i, false), canvas);
                if (!fj6.c0) {
                    boolean z = ((kj) this.e).getValue() % 24 < 12;
                    if (this.b != z || (mieVar = (mie) this.d) == null) {
                        this.b = z;
                        mieVar = new mie(z ? "AM" : "PM", 18.0f, null);
                        this.d = mieVar;
                    }
                    mieVar.c((getWidth() / 2.0f) + nm.M(43.0f), (getHeight() / 2.0f) + nm.M(1.0f), 1.0f, yle.v0(null, i, false), canvas);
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
        c08 c08Var = this.e;
        Object obj = this.c;
        switch (b) {
            case 1:
                pj pjVar = (pj) c08Var;
                oj ojVar = (oj) this.d;
                c08 c08Var2 = (c08) obj;
                this.b = true;
                Point point = nm.q;
                i3 = point.x <= point.y ? 5 : 3;
                c08Var2.setItemCount(i3);
                ojVar.setItemCount(i3);
                pjVar.setItemCount(i3);
                c08Var2.getLayoutParams().height = nm.M(42.0f) * i3;
                ojVar.getLayoutParams().height = nm.M(42.0f) * i3;
                pjVar.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
                sj sjVar = (sj) c08Var;
                qj qjVar = (qj) this.d;
                c08 c08Var3 = (c08) obj;
                this.b = true;
                Point point2 = nm.q;
                i3 = point2.x <= point2.y ? 5 : 3;
                c08Var3.setItemCount(i3);
                qjVar.setItemCount(i3);
                sjVar.setItemCount(i3);
                c08Var3.getLayoutParams().height = nm.M(42.0f) * i3;
                qjVar.getLayoutParams().height = nm.M(42.0f) * i3;
                sjVar.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 3:
                wj wjVar = (wj) c08Var;
                vj vjVar = (vj) this.d;
                c08 c08Var4 = (c08) obj;
                this.b = true;
                Point point3 = nm.q;
                i3 = point3.x <= point3.y ? 5 : 3;
                c08Var4.setItemCount(i3);
                vjVar.setItemCount(i3);
                wjVar.setItemCount(i3);
                c08Var4.getLayoutParams().height = nm.M(42.0f) * i3;
                vjVar.getLayoutParams().height = nm.M(42.0f) * i3;
                wjVar.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 4:
                zj zjVar = (zj) c08Var;
                yj yjVar = (yj) this.d;
                c08 c08Var5 = (c08) obj;
                this.b = true;
                Point point4 = nm.q;
                i3 = point4.x <= point4.y ? 5 : 3;
                c08Var5.setItemCount(i3);
                yjVar.setItemCount(i3);
                zjVar.setItemCount(i3);
                c08Var5.getLayoutParams().height = nm.M(42.0f) * i3;
                yjVar.getLayoutParams().height = nm.M(42.0f) * i3;
                zjVar.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 5:
                ek ekVar = (ek) this.d;
                dk dkVar = (dk) obj;
                this.b = true;
                Point point5 = nm.q;
                i3 = point5.x <= point5.y ? 5 : 3;
                dkVar.setItemCount(i3);
                dkVar.getLayoutParams().height = nm.M(42.0f) * i3;
                ekVar.setItemCount(i3);
                ekVar.getLayoutParams().height = nm.M(42.0f) * i3;
                c08Var.setItemCount(i3);
                c08Var.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 6:
                lk lkVar = (lk) c08Var;
                kk kkVar = (kk) this.d;
                c08 c08Var6 = (c08) obj;
                this.b = true;
                Point point6 = nm.q;
                i3 = point6.x <= point6.y ? 5 : 3;
                c08Var6.setItemCount(i3);
                kkVar.setItemCount(i3);
                lkVar.setItemCount(i3);
                c08Var6.getLayoutParams().height = nm.M(42.0f) * i3;
                kkVar.getLayoutParams().height = nm.M(42.0f) * i3;
                lkVar.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 7:
                this.b = true;
                c08 c08Var7 = (c08) obj;
                c08Var7.setItemCount(5);
                hf5 hf5Var = (hf5) this.d;
                hf5Var.setItemCount(5);
                if5 if5Var = (if5) c08Var;
                if5Var.setItemCount(5);
                c08Var7.getLayoutParams().height = nm.M(54.0f) * 5;
                hf5Var.getLayoutParams().height = nm.M(54.0f) * 5;
                if5Var.getLayoutParams().height = nm.M(54.0f) * 5;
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
    public /* synthetic */ lj(Context context, c08 c08Var, c08 c08Var2, c08 c08Var3, byte b) {
        super(context);
        this.a = b;
        this.c = c08Var;
        this.d = c08Var2;
        this.e = c08Var3;
        this.b = false;
    }
}
