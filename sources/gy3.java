// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gy3 extends ht3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = hc6.e(8200);
    public final /* synthetic */ iy3 S;

    public gy3(iy3 iy3Var) {
        this.S = iy3Var;
    }

    public static void m(Canvas canvas, em emVar, hy3 hy3Var, float f) {
        if (emVar != null) {
            emVar.setAlpha((int) (f * 255.0f));
            emVar.draw(canvas);
        } else if (hy3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = hy3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), hy3Var.f.x());
            hy3Var.f.setAlpha(f);
            hy3Var.f.h(canvas, null);
            canvas.restore();
        }
    }

    @Override // ht3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        if (this.P == null) {
            return;
        }
        boolean z = true;
        boolean z2 = this.S.d0() || this.P.size() <= 4 || !this.R;
        if (!z2) {
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                if (((hy3) this.P.get(i3)).getScale() != 1.0f) {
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

    @Override // ht3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            hy3 hy3Var = (hy3) arrayList.get(i);
            hy3Var.getClass();
            em emVar = hy3Var.d;
            if (emVar != null) {
                emVar.setColorFilter(this.S.p3);
            }
            hy3Var.r.h(canvas, hy3Var.n[this.L]);
            i++;
        }
    }

    @Override // ht3
    public final void d(Canvas canvas, float f) {
        em emVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                hy3 hy3Var = (hy3) this.P.get(i);
                hy3Var.getClass();
                float scale = hy3Var.getScale();
                float alpha = hy3Var.getAlpha() * f;
                Rect rect = pl.Q;
                rect.set(hy3Var.getPaddingLeft() + ((int) hy3Var.getX()), hy3Var.getPaddingTop(), (hy3Var.getWidth() + ((int) hy3Var.getX())) - hy3Var.getPaddingRight(), hy3Var.getHeight() - hy3Var.getPaddingBottom());
                em emVar2 = hy3Var.d;
                if (emVar2 != null) {
                    emVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = hy3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.p3;
                if (porterDuffColorFilter != null && (emVar = hy3Var.d) != null) {
                    emVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, emVar2, hy3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, emVar2, hy3Var, alpha);
                }
            }
            canvas.restore();
        }
    }

    @Override // ht3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.invalidate();
                return;
            }
            gr5 gr5Var = ((hy3) arrayList.get(i)).n[this.L];
            if (gr5Var != null) {
                gr5Var.c();
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f7  */
    @Override // ht3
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
            hy3 hy3Var = (hy3) this.P.get(i2);
            hy3Var.getClass();
            gr5[] gr5VarArr = hy3Var.n;
            em emVar = hy3Var.d;
            ImageReceiver imageReceiver = emVar != null ? emVar.k : hy3Var.f;
            if (imageReceiver != null) {
                imageReceiver.setAlpha(hy3Var.getAlpha());
                em emVar2 = hy3Var.d;
                if (emVar2 != null) {
                    emVar2.setColorFilter(this.S.p3);
                }
                int i3 = this.L;
                gr5 Q = imageReceiver.Q(gr5VarArr[i3], i3);
                gr5VarArr[i3] = Q;
                Q.c = j;
                hy3Var.r = imageReceiver;
                if (imageReceiver.y() != null) {
                    hy3Var.r.y().R(j);
                }
                if (hy3Var.r.m() != null) {
                    hy3Var.r.m().D(j);
                }
                Rect rect = pl.Q;
                rect.set(hy3Var.getPaddingLeft(), hy3Var.getPaddingTop(), hy3Var.getWidth() - hy3Var.getPaddingRight(), hy3Var.getHeight() - hy3Var.getPaddingBottom());
                l79 y = imageReceiver.y();
                if (y == null || (i = y.c) == 0) {
                    tm m = imageReceiver.m();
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
                            rect.offset((hy3Var.getLeft() + ((int) hy3Var.getTranslationX())) - this.O, 0);
                            gr5VarArr[i3].d(rect);
                            arrayList.add(hy3Var);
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
                rect.offset((hy3Var.getLeft() + ((int) hy3Var.getTranslationX())) - this.O, 0);
                gr5VarArr[i3].d(rect);
                arrayList.add(hy3Var);
            }
        }
    }
}
