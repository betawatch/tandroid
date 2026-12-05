// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hy3 extends it3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = rc6.e(8200);
    public final /* synthetic */ jy3 S;

    public hy3(jy3 jy3Var) {
        this.S = jy3Var;
    }

    public static void m(Canvas canvas, em emVar, iy3 iy3Var, float f) {
        if (emVar != null) {
            emVar.setAlpha((int) (f * 255.0f));
            emVar.draw(canvas);
        } else if (iy3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = iy3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), iy3Var.f.x());
            iy3Var.f.setAlpha(f);
            iy3Var.f.h(canvas, null);
            canvas.restore();
        }
    }

    @Override // it3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        if (this.P == null) {
            return;
        }
        boolean z = true;
        boolean z2 = this.S.d0() || this.P.size() <= 4 || !this.R;
        if (!z2) {
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                if (((iy3) this.P.get(i3)).getScale() != 1.0f) {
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

    @Override // it3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            iy3 iy3Var = (iy3) arrayList.get(i);
            iy3Var.getClass();
            em emVar = iy3Var.d;
            if (emVar != null) {
                emVar.setColorFilter(this.S.p3);
            }
            iy3Var.r.h(canvas, iy3Var.n[this.L]);
            i++;
        }
    }

    @Override // it3
    public final void d(Canvas canvas, float f) {
        em emVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                iy3 iy3Var = (iy3) this.P.get(i);
                iy3Var.getClass();
                float scale = iy3Var.getScale();
                float alpha = iy3Var.getAlpha() * f;
                Rect rect = pl.Q;
                rect.set(iy3Var.getPaddingLeft() + ((int) iy3Var.getX()), iy3Var.getPaddingTop(), (iy3Var.getWidth() + ((int) iy3Var.getX())) - iy3Var.getPaddingRight(), iy3Var.getHeight() - iy3Var.getPaddingBottom());
                em emVar2 = iy3Var.d;
                if (emVar2 != null) {
                    emVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = iy3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.p3;
                if (porterDuffColorFilter != null && (emVar = iy3Var.d) != null) {
                    emVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, emVar2, iy3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, emVar2, iy3Var, alpha);
                }
            }
            canvas.restore();
        }
    }

    @Override // it3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.invalidate();
                return;
            }
            nr5 nr5Var = ((iy3) arrayList.get(i)).n[this.L];
            if (nr5Var != null) {
                nr5Var.c();
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f7  */
    @Override // it3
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
            iy3 iy3Var = (iy3) this.P.get(i2);
            iy3Var.getClass();
            nr5[] nr5VarArr = iy3Var.n;
            em emVar = iy3Var.d;
            ImageReceiver imageReceiver = emVar != null ? emVar.k : iy3Var.f;
            if (imageReceiver != null) {
                imageReceiver.setAlpha(iy3Var.getAlpha());
                em emVar2 = iy3Var.d;
                if (emVar2 != null) {
                    emVar2.setColorFilter(this.S.p3);
                }
                int i3 = this.L;
                nr5 Q = imageReceiver.Q(nr5VarArr[i3], i3);
                nr5VarArr[i3] = Q;
                Q.c = j;
                iy3Var.r = imageReceiver;
                if (imageReceiver.y() != null) {
                    iy3Var.r.y().R(j);
                }
                if (iy3Var.r.m() != null) {
                    iy3Var.r.m().D(j);
                }
                Rect rect = pl.Q;
                rect.set(iy3Var.getPaddingLeft(), iy3Var.getPaddingTop(), iy3Var.getWidth() - iy3Var.getPaddingRight(), iy3Var.getHeight() - iy3Var.getPaddingBottom());
                u89 y = imageReceiver.y();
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
                            rect.offset((iy3Var.getLeft() + ((int) iy3Var.getTranslationX())) - this.O, 0);
                            nr5VarArr[i3].d(rect);
                            arrayList.add(iy3Var);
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
                rect.offset((iy3Var.getLeft() + ((int) iy3Var.getTranslationX())) - this.O, 0);
                nr5VarArr[i3].d(rect);
                arrayList.add(iy3Var);
            }
        }
    }
}
