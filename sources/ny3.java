// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ny3 extends ot3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = ae6.e(8200);
    public final /* synthetic */ py3 S;

    public ny3(py3 py3Var) {
        this.S = py3Var;
    }

    public static void m(Canvas canvas, pm pmVar, oy3 oy3Var, float f) {
        if (pmVar != null) {
            pmVar.setAlpha((int) (f * 255.0f));
            pmVar.draw(canvas);
        } else if (oy3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = oy3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), oy3Var.f.x());
            oy3Var.f.setAlpha(f);
            oy3Var.f.h(canvas, null);
            canvas.restore();
        }
    }

    @Override // ot3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        if (this.P == null) {
            return;
        }
        boolean z = true;
        boolean z2 = this.S.d0() || this.P.size() <= 4 || !this.R;
        if (!z2) {
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                if (((oy3) this.P.get(i3)).getScale() != 1.0f) {
                    break;
                }
            }
        }
        z = z2;
        if (!z) {
            super.a(canvas, j, i, i2, f);
            return;
        }
        i(System.currentTimeMillis());
        d(canvas, f);
        k();
    }

    @Override // ot3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            oy3 oy3Var = (oy3) arrayList.get(i);
            oy3Var.getClass();
            pm pmVar = oy3Var.d;
            if (pmVar != null) {
                pmVar.setColorFilter(this.S.q3);
            }
            oy3Var.r.h(canvas, oy3Var.n[this.L]);
            i++;
        }
    }

    @Override // ot3
    public final void d(Canvas canvas, float f) {
        pm pmVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                oy3 oy3Var = (oy3) this.P.get(i);
                oy3Var.getClass();
                float scale = oy3Var.getScale();
                float alpha = oy3Var.getAlpha() * f;
                Rect rect = am.Q;
                rect.set(oy3Var.getPaddingLeft() + ((int) oy3Var.getX()), oy3Var.getPaddingTop(), (oy3Var.getWidth() + ((int) oy3Var.getX())) - oy3Var.getPaddingRight(), oy3Var.getHeight() - oy3Var.getPaddingBottom());
                pm pmVar2 = oy3Var.d;
                if (pmVar2 != null) {
                    pmVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = oy3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.q3;
                if (porterDuffColorFilter != null && (pmVar = oy3Var.d) != null) {
                    pmVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, pmVar2, oy3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, pmVar2, oy3Var, alpha);
                }
            }
            canvas.restore();
        }
    }

    @Override // ot3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.invalidate();
                return;
            }
            xs5 xs5Var = ((oy3) arrayList.get(i)).n[this.L];
            if (xs5Var != null) {
                xs5Var.c();
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f7  */
    @Override // ot3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(long j) {
        float intrinsicWidth;
        float width;
        int height;
        float f;
        int i;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i2 = 0; i2 < this.P.size(); i2++) {
            oy3 oy3Var = (oy3) this.P.get(i2);
            oy3Var.getClass();
            xs5[] xs5VarArr = oy3Var.n;
            pm pmVar = oy3Var.d;
            ImageReceiver imageReceiver = pmVar != null ? pmVar.k : oy3Var.f;
            if (imageReceiver != null) {
                imageReceiver.setAlpha(oy3Var.getAlpha());
                pm pmVar2 = oy3Var.d;
                if (pmVar2 != null) {
                    pmVar2.setColorFilter(this.S.q3);
                }
                int i3 = this.L;
                xs5 Q = imageReceiver.Q(xs5VarArr[i3], i3);
                xs5VarArr[i3] = Q;
                Q.c = j;
                oy3Var.r = imageReceiver;
                if (imageReceiver.y() != null) {
                    oy3Var.r.y().R(j);
                }
                if (oy3Var.r.m() != null) {
                    oy3Var.r.m().D(j);
                }
                Rect rect = am.Q;
                rect.set(oy3Var.getPaddingLeft(), oy3Var.getPaddingTop(), oy3Var.getWidth() - oy3Var.getPaddingRight(), oy3Var.getHeight() - oy3Var.getPaddingBottom());
                z99 y = imageReceiver.y();
                if (y == null || (i = y.c) == 0) {
                    en m = imageReceiver.m();
                    if (m == null || m.getIntrinsicHeight() == 0) {
                        Bitmap n = imageReceiver.n();
                        if (n != null) {
                            width = n.getWidth();
                            height = n.getHeight();
                        } else {
                            Drawable drawable = imageReceiver.n0;
                            intrinsicWidth = (drawable == null || drawable.getIntrinsicHeight() == 0) ? 1.0f : drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
                            if (intrinsicWidth >= 1.0f) {
                                float height2 = (rect.height() * intrinsicWidth) / 2.0f;
                                int centerX = (int) (rect.centerX() - height2);
                                rect.left = centerX;
                                rect.right = (int) (rect.centerX() + height2);
                            } else if (intrinsicWidth > 1.0f) {
                                float width2 = (rect.width() / intrinsicWidth) / 2.0f;
                                int centerY = (int) (rect.centerY() - width2);
                                rect.top = centerY;
                                rect.bottom = (int) (rect.centerY() + width2);
                            }
                            rect.offset((oy3Var.getLeft() + ((int) oy3Var.getTranslationX())) - this.O, 0);
                            xs5VarArr[i3].d(rect);
                            arrayList.add(oy3Var);
                        }
                    } else {
                        width = m.getIntrinsicWidth();
                        height = m.getIntrinsicHeight();
                    }
                    f = height;
                } else {
                    width = y.b;
                    f = i;
                }
                intrinsicWidth = width / f;
                if (intrinsicWidth >= 1.0f) {
                }
                rect.offset((oy3Var.getLeft() + ((int) oy3Var.getTranslationX())) - this.O, 0);
                xs5VarArr[i3].d(rect);
                arrayList.add(oy3Var);
            }
        }
    }
}
