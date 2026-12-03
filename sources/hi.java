// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class hi extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final /* synthetic */ fv7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi(Activity activity, gi giVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = giVar;
        this.c = new nqb(":", 18.0f, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        nqb nqbVar;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = xtb.G6;
                ((nqb) obj).c((getWidth() - ((nqb) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, xtb.w0(null, i, false), canvas);
                if (!pf6.c0) {
                    boolean z = ((gi) this.e).getValue() % 24 < 12;
                    if (this.b != z || (nqbVar = (nqb) this.d) == null) {
                        this.b = z;
                        nqbVar = new nqb(z ? "AM" : "PM", 18.0f, null);
                        this.d = nqbVar;
                    }
                    nqbVar.c((getWidth() / 2.0f) + ol.M(43.0f), (getHeight() / 2.0f) + ol.M(1.0f), 1.0f, xtb.w0(null, i, false), canvas);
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
        fv7 fv7Var = this.e;
        switch (b) {
            case 1:
                li liVar = (li) fv7Var;
                ki kiVar = (ki) this.d;
                fv7 fv7Var2 = (fv7) obj;
                this.b = true;
                Point point = ol.q;
                i3 = point.x > point.y ? 3 : 5;
                fv7Var2.setItemCount(i3);
                kiVar.setItemCount(i3);
                liVar.setItemCount(i3);
                fv7Var2.getLayoutParams().height = ol.M(42.0f) * i3;
                kiVar.getLayoutParams().height = ol.M(42.0f) * i3;
                liVar.getLayoutParams().height = ol.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
                oi oiVar = (oi) fv7Var;
                mi miVar = (mi) this.d;
                fv7 fv7Var3 = (fv7) obj;
                this.b = true;
                Point point2 = ol.q;
                i3 = point2.x > point2.y ? 3 : 5;
                fv7Var3.setItemCount(i3);
                miVar.setItemCount(i3);
                oiVar.setItemCount(i3);
                fv7Var3.getLayoutParams().height = ol.M(42.0f) * i3;
                miVar.getLayoutParams().height = ol.M(42.0f) * i3;
                oiVar.getLayoutParams().height = ol.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 3:
                ti tiVar = (ti) fv7Var;
                si siVar = (si) this.d;
                fv7 fv7Var4 = (fv7) obj;
                this.b = true;
                Point point3 = ol.q;
                i3 = point3.x > point3.y ? 3 : 5;
                fv7Var4.setItemCount(i3);
                siVar.setItemCount(i3);
                tiVar.setItemCount(i3);
                fv7Var4.getLayoutParams().height = ol.M(42.0f) * i3;
                siVar.getLayoutParams().height = ol.M(42.0f) * i3;
                tiVar.getLayoutParams().height = ol.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 4:
                wi wiVar = (wi) fv7Var;
                vi viVar = (vi) this.d;
                fv7 fv7Var5 = (fv7) obj;
                this.b = true;
                Point point4 = ol.q;
                i3 = point4.x > point4.y ? 3 : 5;
                fv7Var5.setItemCount(i3);
                viVar.setItemCount(i3);
                wiVar.setItemCount(i3);
                fv7Var5.getLayoutParams().height = ol.M(42.0f) * i3;
                viVar.getLayoutParams().height = ol.M(42.0f) * i3;
                wiVar.getLayoutParams().height = ol.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 5:
                bj bjVar = (bj) this.d;
                aj ajVar = (aj) obj;
                this.b = true;
                Point point5 = ol.q;
                i3 = point5.x > point5.y ? 3 : 5;
                ajVar.setItemCount(i3);
                ajVar.getLayoutParams().height = ol.M(42.0f) * i3;
                bjVar.setItemCount(i3);
                bjVar.getLayoutParams().height = ol.M(42.0f) * i3;
                fv7Var.setItemCount(i3);
                fv7Var.getLayoutParams().height = ol.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 6:
                fv7 fv7Var6 = (fv7) this.d;
                fv7 fv7Var7 = (fv7) obj;
                this.b = true;
                Point point6 = ol.q;
                i3 = point6.x > point6.y ? 3 : 5;
                fv7Var7.setItemCount(i3);
                fv7Var6.setItemCount(i3);
                fv7Var.setItemCount(i3);
                fv7Var7.getLayoutParams().height = ol.M(42.0f) * i3;
                fv7Var6.getLayoutParams().height = ol.M(42.0f) * i3;
                fv7Var.getLayoutParams().height = ol.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 7:
                jj jjVar = (jj) fv7Var;
                ij ijVar = (ij) this.d;
                fv7 fv7Var8 = (fv7) obj;
                this.b = true;
                Point point7 = ol.q;
                i3 = point7.x > point7.y ? 3 : 5;
                fv7Var8.setItemCount(i3);
                ijVar.setItemCount(i3);
                jjVar.setItemCount(i3);
                fv7Var8.getLayoutParams().height = ol.M(42.0f) * i3;
                ijVar.getLayoutParams().height = ol.M(42.0f) * i3;
                jjVar.getLayoutParams().height = ol.M(42.0f) * i3;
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
    public /* synthetic */ hi(Context context, fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = fv7Var;
        this.d = fv7Var2;
        this.e = fv7Var3;
        this.b = false;
    }
}
