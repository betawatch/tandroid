// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class lx3 extends ms3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = mb6.e(8200);
    public final /* synthetic */ nx3 S;

    public lx3(nx3 nx3Var) {
        this.S = nx3Var;
    }

    public static void m(Canvas canvas, vl vlVar, mx3 mx3Var, float f) {
        if (vlVar != null) {
            vlVar.setAlpha((int) (f * 255.0f));
            vlVar.draw(canvas);
        } else if (mx3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = mx3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), mx3Var.f.x());
            mx3Var.f.setAlpha(f);
            mx3Var.f.h(canvas, null);
            canvas.restore();
        }
    }

    @Override // ms3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        if (this.P == null) {
            return;
        }
        boolean z = true;
        boolean z2 = this.S.d0() || this.P.size() <= 4 || !this.R;
        if (!z2) {
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                if (((mx3) this.P.get(i3)).getScale() != 1.0f) {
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

    @Override // ms3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            mx3 mx3Var = (mx3) arrayList.get(i);
            mx3Var.getClass();
            vl vlVar = mx3Var.d;
            if (vlVar != null) {
                vlVar.setColorFilter(this.S.p3);
            }
            mx3Var.r.h(canvas, mx3Var.n[this.L]);
            i++;
        }
    }

    @Override // ms3
    public final void d(Canvas canvas, float f) {
        vl vlVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                mx3 mx3Var = (mx3) this.P.get(i);
                mx3Var.getClass();
                float scale = mx3Var.getScale();
                float alpha = mx3Var.getAlpha() * f;
                Rect rect = gl.Q;
                rect.set(mx3Var.getPaddingLeft() + ((int) mx3Var.getX()), mx3Var.getPaddingTop(), (mx3Var.getWidth() + ((int) mx3Var.getX())) - mx3Var.getPaddingRight(), mx3Var.getHeight() - mx3Var.getPaddingBottom());
                vl vlVar2 = mx3Var.d;
                if (vlVar2 != null) {
                    vlVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = mx3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.p3;
                if (porterDuffColorFilter != null && (vlVar = mx3Var.d) != null) {
                    vlVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, vlVar2, mx3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, vlVar2, mx3Var, alpha);
                }
            }
            canvas.restore();
        }
    }

    @Override // ms3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.invalidate();
                return;
            }
            kq5 kq5Var = ((mx3) arrayList.get(i)).n[this.L];
            if (kq5Var != null) {
                kq5Var.c();
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f7  */
    @Override // ms3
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
            mx3 mx3Var = (mx3) this.P.get(i2);
            mx3Var.getClass();
            kq5[] kq5VarArr = mx3Var.n;
            vl vlVar = mx3Var.d;
            ImageReceiver imageReceiver = vlVar != null ? vlVar.k : mx3Var.f;
            if (imageReceiver != null) {
                imageReceiver.setAlpha(mx3Var.getAlpha());
                vl vlVar2 = mx3Var.d;
                if (vlVar2 != null) {
                    vlVar2.setColorFilter(this.S.p3);
                }
                int i3 = this.L;
                kq5 Q = imageReceiver.Q(kq5VarArr[i3], i3);
                kq5VarArr[i3] = Q;
                Q.c = j;
                mx3Var.r = imageReceiver;
                if (imageReceiver.y() != null) {
                    mx3Var.r.y().Q(j);
                }
                if (mx3Var.r.m() != null) {
                    mx3Var.r.m().D(j);
                }
                Rect rect = gl.Q;
                rect.set(mx3Var.getPaddingLeft(), mx3Var.getPaddingTop(), mx3Var.getWidth() - mx3Var.getPaddingRight(), mx3Var.getHeight() - mx3Var.getPaddingBottom());
                t69 y = imageReceiver.y();
                if (y == null || (i = y.c) == 0) {
                    km m = imageReceiver.m();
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
                            rect.offset((mx3Var.getLeft() + ((int) mx3Var.getTranslationX())) - this.O, 0);
                            kq5VarArr[i3].d(rect);
                            arrayList.add(mx3Var);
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
                rect.offset((mx3Var.getLeft() + ((int) mx3Var.getTranslationX())) - this.O, 0);
                kq5VarArr[i3].d(rect);
                arrayList.add(mx3Var);
            }
        }
    }
}
