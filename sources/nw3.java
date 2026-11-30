// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nw3 extends sr3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = oa6.e(8200);
    public final /* synthetic */ pw3 S;

    public nw3(pw3 pw3Var) {
        this.S = pw3Var;
    }

    public static void m(Canvas canvas, wl wlVar, ow3 ow3Var, float f) {
        if (wlVar != null) {
            wlVar.setAlpha((int) (f * 255.0f));
            wlVar.draw(canvas);
        } else if (ow3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = ow3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), ow3Var.f.x());
            ow3Var.f.setAlpha(f);
            ow3Var.f.h(canvas, null);
            canvas.restore();
        }
    }

    @Override // sr3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        if (this.P == null) {
            return;
        }
        boolean z = true;
        boolean z2 = this.S.d0() || this.P.size() <= 4 || !this.R;
        if (!z2) {
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                if (((ow3) this.P.get(i3)).getScale() != 1.0f) {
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

    @Override // sr3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            ow3 ow3Var = (ow3) arrayList.get(i);
            ow3Var.getClass();
            wl wlVar = ow3Var.d;
            if (wlVar != null) {
                wlVar.setColorFilter(this.S.p3);
            }
            ow3Var.r.h(canvas, ow3Var.n[this.L]);
            i++;
        }
    }

    @Override // sr3
    public final void d(Canvas canvas, float f) {
        wl wlVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                ow3 ow3Var = (ow3) this.P.get(i);
                ow3Var.getClass();
                float scale = ow3Var.getScale();
                float alpha = ow3Var.getAlpha() * f;
                Rect rect = hl.Q;
                rect.set(ow3Var.getPaddingLeft() + ((int) ow3Var.getX()), ow3Var.getPaddingTop(), (ow3Var.getWidth() + ((int) ow3Var.getX())) - ow3Var.getPaddingRight(), ow3Var.getHeight() - ow3Var.getPaddingBottom());
                wl wlVar2 = ow3Var.d;
                if (wlVar2 != null) {
                    wlVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = ow3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.p3;
                if (porterDuffColorFilter != null && (wlVar = ow3Var.d) != null) {
                    wlVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, wlVar2, ow3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, wlVar2, ow3Var, alpha);
                }
            }
            canvas.restore();
        }
    }

    @Override // sr3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.invalidate();
                return;
            }
            op5 op5Var = ((ow3) arrayList.get(i)).n[this.L];
            if (op5Var != null) {
                op5Var.c();
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f7  */
    @Override // sr3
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
            ow3 ow3Var = (ow3) this.P.get(i2);
            ow3Var.getClass();
            op5[] op5VarArr = ow3Var.n;
            wl wlVar = ow3Var.d;
            ImageReceiver imageReceiver = wlVar != null ? wlVar.k : ow3Var.f;
            if (imageReceiver != null) {
                imageReceiver.setAlpha(ow3Var.getAlpha());
                wl wlVar2 = ow3Var.d;
                if (wlVar2 != null) {
                    wlVar2.setColorFilter(this.S.p3);
                }
                int i3 = this.L;
                op5 Q = imageReceiver.Q(op5VarArr[i3], i3);
                op5VarArr[i3] = Q;
                Q.c = j;
                ow3Var.r = imageReceiver;
                if (imageReceiver.y() != null) {
                    ow3Var.r.y().Q(j);
                }
                if (ow3Var.r.m() != null) {
                    ow3Var.r.m().D(j);
                }
                Rect rect = hl.Q;
                rect.set(ow3Var.getPaddingLeft(), ow3Var.getPaddingTop(), ow3Var.getWidth() - ow3Var.getPaddingRight(), ow3Var.getHeight() - ow3Var.getPaddingBottom());
                p59 y = imageReceiver.y();
                if (y == null || (i = y.c) == 0) {
                    lm m = imageReceiver.m();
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
                            rect.offset((ow3Var.getLeft() + ((int) ow3Var.getTranslationX())) - this.O, 0);
                            op5VarArr[i3].d(rect);
                            arrayList.add(ow3Var);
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
                rect.offset((ow3Var.getLeft() + ((int) ow3Var.getTranslationX())) - this.O, 0);
                op5VarArr[i3].d(rect);
                arrayList.add(ow3Var);
            }
        }
    }
}
