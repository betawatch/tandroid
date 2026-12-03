// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fy3 extends gt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = gc6.e(8200);
    public final /* synthetic */ hy3 S;

    public fy3(hy3 hy3Var) {
        this.S = hy3Var;
    }

    public static void m(Canvas canvas, dm dmVar, gy3 gy3Var, float f) {
        if (dmVar != null) {
            dmVar.setAlpha((int) (f * 255.0f));
            dmVar.draw(canvas);
        } else if (gy3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = gy3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), gy3Var.f.x());
            gy3Var.f.setAlpha(f);
            gy3Var.f.h(canvas, null);
            canvas.restore();
        }
    }

    @Override // gt3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        if (this.P == null) {
            return;
        }
        boolean z = true;
        boolean z2 = this.S.d0() || this.P.size() <= 4 || !this.R;
        if (!z2) {
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                if (((gy3) this.P.get(i3)).getScale() != 1.0f) {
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

    @Override // gt3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            gy3 gy3Var = (gy3) arrayList.get(i);
            gy3Var.getClass();
            dm dmVar = gy3Var.d;
            if (dmVar != null) {
                dmVar.setColorFilter(this.S.p3);
            }
            gy3Var.r.h(canvas, gy3Var.n[this.L]);
            i++;
        }
    }

    @Override // gt3
    public final void d(Canvas canvas, float f) {
        dm dmVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                gy3 gy3Var = (gy3) this.P.get(i);
                gy3Var.getClass();
                float scale = gy3Var.getScale();
                float alpha = gy3Var.getAlpha() * f;
                Rect rect = ol.Q;
                rect.set(gy3Var.getPaddingLeft() + ((int) gy3Var.getX()), gy3Var.getPaddingTop(), (gy3Var.getWidth() + ((int) gy3Var.getX())) - gy3Var.getPaddingRight(), gy3Var.getHeight() - gy3Var.getPaddingBottom());
                dm dmVar2 = gy3Var.d;
                if (dmVar2 != null) {
                    dmVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = gy3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.p3;
                if (porterDuffColorFilter != null && (dmVar = gy3Var.d) != null) {
                    dmVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, dmVar2, gy3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, dmVar2, gy3Var, alpha);
                }
            }
            canvas.restore();
        }
    }

    @Override // gt3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.invalidate();
                return;
            }
            fr5 fr5Var = ((gy3) arrayList.get(i)).n[this.L];
            if (fr5Var != null) {
                fr5Var.c();
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f7  */
    @Override // gt3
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
            gy3 gy3Var = (gy3) this.P.get(i2);
            gy3Var.getClass();
            fr5[] fr5VarArr = gy3Var.n;
            dm dmVar = gy3Var.d;
            ImageReceiver imageReceiver = dmVar != null ? dmVar.k : gy3Var.f;
            if (imageReceiver != null) {
                imageReceiver.setAlpha(gy3Var.getAlpha());
                dm dmVar2 = gy3Var.d;
                if (dmVar2 != null) {
                    dmVar2.setColorFilter(this.S.p3);
                }
                int i3 = this.L;
                fr5 Q = imageReceiver.Q(fr5VarArr[i3], i3);
                fr5VarArr[i3] = Q;
                Q.c = j;
                gy3Var.r = imageReceiver;
                if (imageReceiver.y() != null) {
                    gy3Var.r.y().Q(j);
                }
                if (gy3Var.r.m() != null) {
                    gy3Var.r.m().D(j);
                }
                Rect rect = ol.Q;
                rect.set(gy3Var.getPaddingLeft(), gy3Var.getPaddingTop(), gy3Var.getWidth() - gy3Var.getPaddingRight(), gy3Var.getHeight() - gy3Var.getPaddingBottom());
                l79 y = imageReceiver.y();
                if (y == null || (i = y.c) == 0) {
                    sm m = imageReceiver.m();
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
                            rect.offset((gy3Var.getLeft() + ((int) gy3Var.getTranslationX())) - this.O, 0);
                            fr5VarArr[i3].d(rect);
                            arrayList.add(gy3Var);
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
                rect.offset((gy3Var.getLeft() + ((int) gy3Var.getTranslationX())) - this.O, 0);
                fr5VarArr[i3].d(rect);
                arrayList.add(gy3Var);
            }
        }
    }
}
