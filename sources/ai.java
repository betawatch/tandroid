// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ai extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final /* synthetic */ kt7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai(Activity activity, zh zhVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = zhVar;
        this.c = new mob(":", 18.0f, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        mob mobVar;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = xrb.G6;
                ((mob) obj).c((getWidth() - ((mob) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, xrb.w0(null, i, false), canvas);
                if (!xd6.c0) {
                    boolean z = ((zh) this.e).getValue() % 24 < 12;
                    if (this.b != z || (mobVar = (mob) this.d) == null) {
                        this.b = z;
                        mobVar = new mob(z ? "AM" : "PM", 18.0f, null);
                        this.d = mobVar;
                    }
                    mobVar.c((getWidth() / 2.0f) + hl.M(43.0f), (getHeight() / 2.0f) + hl.M(1.0f), 1.0f, xrb.w0(null, i, false), canvas);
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
        kt7 kt7Var = this.e;
        switch (b) {
            case 1:
                ei eiVar = (ei) kt7Var;
                di diVar = (di) this.d;
                kt7 kt7Var2 = (kt7) obj;
                this.b = true;
                Point point = hl.q;
                i3 = point.x > point.y ? 3 : 5;
                kt7Var2.setItemCount(i3);
                diVar.setItemCount(i3);
                eiVar.setItemCount(i3);
                kt7Var2.getLayoutParams().height = hl.M(42.0f) * i3;
                diVar.getLayoutParams().height = hl.M(42.0f) * i3;
                eiVar.getLayoutParams().height = hl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 2:
                hi hiVar = (hi) kt7Var;
                fi fiVar = (fi) this.d;
                kt7 kt7Var3 = (kt7) obj;
                this.b = true;
                Point point2 = hl.q;
                i3 = point2.x > point2.y ? 3 : 5;
                kt7Var3.setItemCount(i3);
                fiVar.setItemCount(i3);
                hiVar.setItemCount(i3);
                kt7Var3.getLayoutParams().height = hl.M(42.0f) * i3;
                fiVar.getLayoutParams().height = hl.M(42.0f) * i3;
                hiVar.getLayoutParams().height = hl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 3:
                mi miVar = (mi) kt7Var;
                li liVar = (li) this.d;
                kt7 kt7Var4 = (kt7) obj;
                this.b = true;
                Point point3 = hl.q;
                i3 = point3.x > point3.y ? 3 : 5;
                kt7Var4.setItemCount(i3);
                liVar.setItemCount(i3);
                miVar.setItemCount(i3);
                kt7Var4.getLayoutParams().height = hl.M(42.0f) * i3;
                liVar.getLayoutParams().height = hl.M(42.0f) * i3;
                miVar.getLayoutParams().height = hl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 4:
                pi piVar = (pi) kt7Var;
                oi oiVar = (oi) this.d;
                kt7 kt7Var5 = (kt7) obj;
                this.b = true;
                Point point4 = hl.q;
                i3 = point4.x > point4.y ? 3 : 5;
                kt7Var5.setItemCount(i3);
                oiVar.setItemCount(i3);
                piVar.setItemCount(i3);
                kt7Var5.getLayoutParams().height = hl.M(42.0f) * i3;
                oiVar.getLayoutParams().height = hl.M(42.0f) * i3;
                piVar.getLayoutParams().height = hl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 5:
                ui uiVar = (ui) this.d;
                ti tiVar = (ti) obj;
                this.b = true;
                Point point5 = hl.q;
                i3 = point5.x > point5.y ? 3 : 5;
                tiVar.setItemCount(i3);
                tiVar.getLayoutParams().height = hl.M(42.0f) * i3;
                uiVar.setItemCount(i3);
                uiVar.getLayoutParams().height = hl.M(42.0f) * i3;
                kt7Var.setItemCount(i3);
                kt7Var.getLayoutParams().height = hl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 6:
                kt7 kt7Var6 = (kt7) this.d;
                kt7 kt7Var7 = (kt7) obj;
                this.b = true;
                Point point6 = hl.q;
                i3 = point6.x > point6.y ? 3 : 5;
                kt7Var7.setItemCount(i3);
                kt7Var6.setItemCount(i3);
                kt7Var.setItemCount(i3);
                kt7Var7.getLayoutParams().height = hl.M(42.0f) * i3;
                kt7Var6.getLayoutParams().height = hl.M(42.0f) * i3;
                kt7Var.getLayoutParams().height = hl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            case 7:
                cj cjVar = (cj) kt7Var;
                bj bjVar = (bj) this.d;
                kt7 kt7Var8 = (kt7) obj;
                this.b = true;
                Point point7 = hl.q;
                i3 = point7.x > point7.y ? 3 : 5;
                kt7Var8.setItemCount(i3);
                bjVar.setItemCount(i3);
                cjVar.setItemCount(i3);
                kt7Var8.getLayoutParams().height = hl.M(42.0f) * i3;
                bjVar.getLayoutParams().height = hl.M(42.0f) * i3;
                cjVar.getLayoutParams().height = hl.M(42.0f) * i3;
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
    public /* synthetic */ ai(Context context, kt7 kt7Var, kt7 kt7Var2, kt7 kt7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = kt7Var;
        this.d = kt7Var2;
        this.e = kt7Var3;
        this.b = false;
    }
}
