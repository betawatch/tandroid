// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ez3 extends fu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = bf6.e(8200);
    public final /* synthetic */ gz3 S;

    public ez3(gz3 gz3Var) {
        this.S = gz3Var;
    }

    public static void m(Canvas canvas, qm qmVar, fz3 fz3Var, float f) {
        if (qmVar != null) {
            qmVar.setAlpha((int) (f * 255.0f));
            qmVar.draw(canvas);
        } else if (fz3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = fz3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), fz3Var.f.x());
            fz3Var.f.setAlpha(f);
            fz3Var.f.h(canvas, null);
            canvas.restore();
        }
    }

    @Override // fu3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        if (this.P == null) {
            return;
        }
        boolean z = true;
        boolean z2 = this.S.e0() || this.P.size() <= 4 || !this.R;
        if (!z2) {
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                if (((fz3) this.P.get(i3)).getScale() != 1.0f) {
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

    @Override // fu3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            fz3 fz3Var = (fz3) arrayList.get(i);
            fz3Var.getClass();
            qm qmVar = fz3Var.d;
            if (qmVar != null) {
                qmVar.setColorFilter(this.S.q3);
            }
            fz3Var.r.h(canvas, fz3Var.n[this.L]);
            i++;
        }
    }

    @Override // fu3
    public final void d(Canvas canvas, float f) {
        qm qmVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                fz3 fz3Var = (fz3) this.P.get(i);
                fz3Var.getClass();
                float scale = fz3Var.getScale();
                float alpha = fz3Var.getAlpha() * f;
                Rect rect = bm.Q;
                rect.set(fz3Var.getPaddingLeft() + ((int) fz3Var.getX()), fz3Var.getPaddingTop(), (fz3Var.getWidth() + ((int) fz3Var.getX())) - fz3Var.getPaddingRight(), fz3Var.getHeight() - fz3Var.getPaddingBottom());
                qm qmVar2 = fz3Var.d;
                if (qmVar2 != null) {
                    qmVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = fz3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.q3;
                if (porterDuffColorFilter != null && (qmVar = fz3Var.d) != null) {
                    qmVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, qmVar2, fz3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, qmVar2, fz3Var, alpha);
                }
            }
            canvas.restore();
        }
    }

    @Override // fu3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.invalidate();
                return;
            }
            xt5 xt5Var = ((fz3) arrayList.get(i)).n[this.L];
            if (xt5Var != null) {
                xt5Var.c();
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f7  */
    @Override // fu3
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
            fz3 fz3Var = (fz3) this.P.get(i2);
            fz3Var.getClass();
            xt5[] xt5VarArr = fz3Var.n;
            qm qmVar = fz3Var.d;
            ImageReceiver imageReceiver = qmVar != null ? qmVar.k : fz3Var.f;
            if (imageReceiver != null) {
                imageReceiver.setAlpha(fz3Var.getAlpha());
                qm qmVar2 = fz3Var.d;
                if (qmVar2 != null) {
                    qmVar2.setColorFilter(this.S.q3);
                }
                int i3 = this.L;
                xt5 Q = imageReceiver.Q(xt5VarArr[i3], i3);
                xt5VarArr[i3] = Q;
                Q.c = j;
                fz3Var.r = imageReceiver;
                if (imageReceiver.y() != null) {
                    fz3Var.r.y().R(j);
                }
                if (fz3Var.r.m() != null) {
                    fz3Var.r.m().D(j);
                }
                Rect rect = bm.Q;
                rect.set(fz3Var.getPaddingLeft(), fz3Var.getPaddingTop(), fz3Var.getWidth() - fz3Var.getPaddingRight(), fz3Var.getHeight() - fz3Var.getPaddingBottom());
                gb9 y = imageReceiver.y();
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
                            rect.offset((fz3Var.getLeft() + ((int) fz3Var.getTranslationX())) - this.O, 0);
                            xt5VarArr[i3].d(rect);
                            arrayList.add(fz3Var);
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
                rect.offset((fz3Var.getLeft() + ((int) fz3Var.getTranslationX())) - this.O, 0);
                xt5VarArr[i3].d(rect);
                arrayList.add(fz3Var);
            }
        }
    }
}
