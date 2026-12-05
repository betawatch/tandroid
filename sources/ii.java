// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ii extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final /* synthetic */ pw7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii(Activity activity, hi hiVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = hiVar;
        this.c = new asb(":", 18.0f, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        asb asbVar;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = lvb.G6;
                ((asb) obj).c((getWidth() - ((asb) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, lvb.w0(null, i, false), canvas);
                if (!ag6.c0) {
                    boolean z = ((hi) this.e).getValue() % 24 < 12;
                    if (this.b != z || (asbVar = (asb) this.d) == null) {
                        this.b = z;
                        asbVar = new asb(z ? "AM" : "PM", 18.0f, null);
                        this.d = asbVar;
                    }
                    asbVar.c((getWidth() / 2.0f) + pl.M(43.0f), (getHeight() / 2.0f) + pl.M(1.0f), 1.0f, lvb.w0(null, i, false), canvas);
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
        pw7 pw7Var = this.e;
        switch (b) {
            case 1:
                mi miVar = (mi) pw7Var;
                li liVar = (li) this.d;
                pw7 pw7Var2 = (pw7) obj;
                this.b = true;
                Point point = pl.q;
                i3 = point.x > point.y ? 3 : 5;
                pw7Var2.setItemCount(i3);
                liVar.setItemCount(i3);
                miVar.setItemCount(i3);
                pw7Var2.getLayoutParams().height = pl.M(42.0f) * i3;
                liVar.getLayoutParams().height = pl.M(42.0f) * i3;
                miVar.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
                pi piVar = (pi) pw7Var;
                ni niVar = (ni) this.d;
                pw7 pw7Var3 = (pw7) obj;
                this.b = true;
                Point point2 = pl.q;
                i3 = point2.x > point2.y ? 3 : 5;
                pw7Var3.setItemCount(i3);
                niVar.setItemCount(i3);
                piVar.setItemCount(i3);
                pw7Var3.getLayoutParams().height = pl.M(42.0f) * i3;
                niVar.getLayoutParams().height = pl.M(42.0f) * i3;
                piVar.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 3:
                ui uiVar = (ui) pw7Var;
                ti tiVar = (ti) this.d;
                pw7 pw7Var4 = (pw7) obj;
                this.b = true;
                Point point3 = pl.q;
                i3 = point3.x > point3.y ? 3 : 5;
                pw7Var4.setItemCount(i3);
                tiVar.setItemCount(i3);
                uiVar.setItemCount(i3);
                pw7Var4.getLayoutParams().height = pl.M(42.0f) * i3;
                tiVar.getLayoutParams().height = pl.M(42.0f) * i3;
                uiVar.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 4:
                xi xiVar = (xi) pw7Var;
                wi wiVar = (wi) this.d;
                pw7 pw7Var5 = (pw7) obj;
                this.b = true;
                Point point4 = pl.q;
                i3 = point4.x > point4.y ? 3 : 5;
                pw7Var5.setItemCount(i3);
                wiVar.setItemCount(i3);
                xiVar.setItemCount(i3);
                pw7Var5.getLayoutParams().height = pl.M(42.0f) * i3;
                wiVar.getLayoutParams().height = pl.M(42.0f) * i3;
                xiVar.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 5:
                cj cjVar = (cj) this.d;
                bj bjVar = (bj) obj;
                this.b = true;
                Point point5 = pl.q;
                i3 = point5.x > point5.y ? 3 : 5;
                bjVar.setItemCount(i3);
                bjVar.getLayoutParams().height = pl.M(42.0f) * i3;
                cjVar.setItemCount(i3);
                cjVar.getLayoutParams().height = pl.M(42.0f) * i3;
                pw7Var.setItemCount(i3);
                pw7Var.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 6:
                pw7 pw7Var6 = (pw7) this.d;
                pw7 pw7Var7 = (pw7) obj;
                this.b = true;
                Point point6 = pl.q;
                i3 = point6.x > point6.y ? 3 : 5;
                pw7Var7.setItemCount(i3);
                pw7Var6.setItemCount(i3);
                pw7Var.setItemCount(i3);
                pw7Var7.getLayoutParams().height = pl.M(42.0f) * i3;
                pw7Var6.getLayoutParams().height = pl.M(42.0f) * i3;
                pw7Var.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 7:
                kj kjVar = (kj) pw7Var;
                jj jjVar = (jj) this.d;
                pw7 pw7Var8 = (pw7) obj;
                this.b = true;
                Point point7 = pl.q;
                i3 = point7.x > point7.y ? 3 : 5;
                pw7Var8.setItemCount(i3);
                jjVar.setItemCount(i3);
                kjVar.setItemCount(i3);
                pw7Var8.getLayoutParams().height = pl.M(42.0f) * i3;
                jjVar.getLayoutParams().height = pl.M(42.0f) * i3;
                kjVar.getLayoutParams().height = pl.M(42.0f) * i3;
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
    public /* synthetic */ ii(Context context, pw7 pw7Var, pw7 pw7Var2, pw7 pw7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = pw7Var;
        this.d = pw7Var2;
        this.e = pw7Var3;
        this.b = false;
    }
}
