// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tz(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        byte b2 = 3;
        int i2 = -1;
        Object obj = this.b;
        switch (b) {
            case 0:
                d00 d00Var = (d00) obj;
                d00Var.Y1.setTranslationX(d00Var.X1.getAnimatedWidth() + am.M(28.0f));
                break;
            case 1:
                ((v00) obj).onBackPressed();
                break;
            case 2:
                hl4 hl4Var = (hl4) obj;
                ((Context) hl4Var.b).unregisterReceiver((y00) hl4Var.c);
                break;
            case 3:
                y00 y00Var = (y00) obj;
                if (y00Var.c.a) {
                    y00Var.a.a.v1(3, false);
                    break;
                }
                break;
            case 4:
                ((d10) obj).o();
                break;
            case 5:
                ((o30) obj).n.n1.setVisibility(8);
                break;
            case 6:
                wd6 wd6Var = (wd6) obj;
                wd6Var.getClass();
                if (Thread.currentThread() == wd6Var.a) {
                    wd6Var.e(-1, new f10(b2));
                    break;
                }
                break;
            case 7:
                ((h80) ((i80) obj).d).v();
                break;
            case 8:
                ld0 ld0Var = (ld0) obj;
                if (!ld0Var.x) {
                    ld0Var.x = true;
                    a2a.d(new c(ld0Var, (byte) 13));
                    break;
                }
                break;
            case 9:
                le0 le0Var = (le0) obj;
                le0Var.b.h3.O(true);
                le0Var.a0(true);
                break;
            case 10:
                qf0 qf0Var = (qf0) obj;
                new j7b(qf0Var.getContext(), qf0Var.b).show();
                break;
            case 11:
                try {
                    ((Bitmap) obj).recycle();
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 12:
                gm0 gm0Var = (gm0) obj;
                gm0Var.o = true;
                gm0Var.d.invalidate();
                break;
            case 13:
                fm0 fm0Var = (fm0) obj;
                if (!fm0Var.a) {
                    gm0 gm0Var2 = fm0Var.d;
                    Bitmap[] bitmapArr = gm0Var2.g;
                    Canvas[] canvasArr = gm0Var2.h;
                    gm0Var2.g = gm0Var2.f;
                    gm0Var2.h = gm0Var2.i;
                    gm0Var2.f = bitmapArr;
                    gm0Var2.i = canvasArr;
                    gm0Var2.k = false;
                    k91 k91Var = gm0Var2.d;
                    if (k91Var != null) {
                        k91Var.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                cn0 cn0Var = ((hn0) obj).t;
                if (cn0Var != null) {
                    cn0Var.d();
                    break;
                }
                break;
            case 15:
                cn0 cn0Var2 = (cn0) obj;
                cn0Var2.o = (Bitmap) cn0Var2.n.c;
                cn0Var2.d();
                break;
            case 16:
                mn0 mn0Var = (mn0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < mn0Var.a.getChildCount()) {
                        View childAt = mn0Var.a.getChildAt(i3);
                        mn0Var.a.getClass();
                        i2 = RecyclerView.S(childAt);
                        if (i2 < 0) {
                            i3++;
                        } else {
                            i = childAt.getTop();
                        }
                    } else {
                        i = 0;
                    }
                }
                mn0Var.a.h3.O(true);
                ya yaVar = mn0Var.a;
                if (i2 < 0) {
                    yaVar.g3.g1(0, 0);
                    break;
                } else {
                    yaVar.g3.g1(i2, i);
                    break;
                }
            case 17:
                fb fbVar = ((mn0) ((ln0) obj).c).f;
                if (fbVar != null) {
                    fbVar.d();
                    break;
                }
                break;
            case 18:
                ((cp0) obj).a(null);
                break;
            case 19:
                ((fp0) obj).a(null);
                break;
            case 20:
                ((t75) obj).a(Collections.EMPTY_LIST);
                break;
            case 21:
                ((rq0) obj).invalidateSelf();
                break;
            case 22:
                ((sq0) obj).invalidateSelf();
                break;
            case 23:
                ((uq0) obj).d();
                break;
            case 24:
                hr0 hr0Var = (hr0) obj;
                am.r(hr0Var.b0);
                hr0Var.N = false;
                hr0Var.invalidate();
                break;
            case 25:
                ((gr0) obj).invalidateSelf();
                break;
            case 26:
                ps0 ps0Var = (ps0) obj;
                zna znaVar = ps0Var.a0;
                zdb zdbVar = ps0Var.a;
                znaVar.a(zdbVar == null ? "" : zdbVar.E);
                break;
            case 27:
                ((at0) obj).e();
                break;
            case 28:
            default:
                ((bt0) obj).c();
                break;
        }
    }
}
