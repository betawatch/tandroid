// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dz3 extends eu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = ye6.e(8200);
    public final /* synthetic */ fz3 S;

    public dz3(fz3 fz3Var) {
        this.S = fz3Var;
    }

    public static void m(Canvas canvas, qm qmVar, ez3 ez3Var, float f) {
        if (qmVar != null) {
            qmVar.setAlpha((int) (f * 255.0f));
            qmVar.draw(canvas);
        } else if (ez3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = ez3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), ez3Var.f.x());
            ez3Var.f.setAlpha(f);
            ez3Var.f.h(canvas, null);
            canvas.restore();
        }
    }

    @Override // eu3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        if (this.P == null) {
            return;
        }
        boolean z = true;
        boolean z2 = this.S.e0() || this.P.size() <= 4 || !this.R;
        if (!z2) {
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                if (((ez3) this.P.get(i3)).getScale() != 1.0f) {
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

    @Override // eu3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            ez3 ez3Var = (ez3) arrayList.get(i);
            ez3Var.getClass();
            qm qmVar = ez3Var.d;
            if (qmVar != null) {
                qmVar.setColorFilter(this.S.q3);
            }
            ez3Var.r.h(canvas, ez3Var.n[this.L]);
            i++;
        }
    }

    @Override // eu3
    public final void d(Canvas canvas, float f) {
        qm qmVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                ez3 ez3Var = (ez3) this.P.get(i);
                ez3Var.getClass();
                float scale = ez3Var.getScale();
                float alpha = ez3Var.getAlpha() * f;
                Rect rect = bm.Q;
                rect.set(ez3Var.getPaddingLeft() + ((int) ez3Var.getX()), ez3Var.getPaddingTop(), (ez3Var.getWidth() + ((int) ez3Var.getX())) - ez3Var.getPaddingRight(), ez3Var.getHeight() - ez3Var.getPaddingBottom());
                qm qmVar2 = ez3Var.d;
                if (qmVar2 != null) {
                    qmVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = ez3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.q3;
                if (porterDuffColorFilter != null && (qmVar = ez3Var.d) != null) {
                    qmVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, qmVar2, ez3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, qmVar2, ez3Var, alpha);
                }
            }
            canvas.restore();
        }
    }

    @Override // eu3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.invalidate();
                return;
            }
            ut5 ut5Var = ((ez3) arrayList.get(i)).n[this.L];
            if (ut5Var != null) {
                ut5Var.c();
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f7  */
    @Override // eu3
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
            ez3 ez3Var = (ez3) this.P.get(i2);
            ez3Var.getClass();
            ut5[] ut5VarArr = ez3Var.n;
            qm qmVar = ez3Var.d;
            ImageReceiver imageReceiver = qmVar != null ? qmVar.k : ez3Var.f;
            if (imageReceiver != null) {
                imageReceiver.setAlpha(ez3Var.getAlpha());
                qm qmVar2 = ez3Var.d;
                if (qmVar2 != null) {
                    qmVar2.setColorFilter(this.S.q3);
                }
                int i3 = this.L;
                ut5 Q = imageReceiver.Q(ut5VarArr[i3], i3);
                ut5VarArr[i3] = Q;
                Q.c = j;
                ez3Var.r = imageReceiver;
                if (imageReceiver.y() != null) {
                    ez3Var.r.y().R(j);
                }
                if (ez3Var.r.m() != null) {
                    ez3Var.r.m().D(j);
                }
                Rect rect = bm.Q;
                rect.set(ez3Var.getPaddingLeft(), ez3Var.getPaddingTop(), ez3Var.getWidth() - ez3Var.getPaddingRight(), ez3Var.getHeight() - ez3Var.getPaddingBottom());
                db9 y = imageReceiver.y();
                if (y == null || (i = y.c) == 0) {
                    fn m = imageReceiver.m();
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
                            rect.offset((ez3Var.getLeft() + ((int) ez3Var.getTranslationX())) - this.O, 0);
                            ut5VarArr[i3].d(rect);
                            arrayList.add(ez3Var);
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
                rect.offset((ez3Var.getLeft() + ((int) ez3Var.getTranslationX())) - this.O, 0);
                ut5VarArr[i3].d(rect);
                arrayList.add(ez3Var);
            }
        }
    }
}
