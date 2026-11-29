// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hx3 extends ns3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = ga6.e(8200);
    public final /* synthetic */ jx3 S;

    public hx3(jx3 jx3Var) {
        this.S = jx3Var;
    }

    public static void m(Canvas canvas, wm wmVar, ix3 ix3Var, float f) {
        if (wmVar != null) {
            wmVar.setAlpha((int) (f * 255.0f));
            wmVar.draw(canvas);
        } else if (ix3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = ix3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), ix3Var.f.x());
            ix3Var.f.setAlpha(f);
            ix3Var.f.h(canvas, null);
            canvas.restore();
        }
    }

    @Override // ns3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        if (this.P == null) {
            return;
        }
        boolean z = true;
        boolean z2 = this.S.d0() || this.P.size() <= 4 || !this.R;
        if (!z2) {
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                if (((ix3) this.P.get(i3)).getScale() != 1.0f) {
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

    @Override // ns3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            ix3 ix3Var = (ix3) arrayList.get(i);
            ix3Var.getClass();
            wm wmVar = ix3Var.d;
            if (wmVar != null) {
                wmVar.setColorFilter(this.S.p3);
            }
            ix3Var.r.h(canvas, ix3Var.n[this.L]);
            i++;
        }
    }

    @Override // ns3
    public final void d(Canvas canvas, float f) {
        wm wmVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                ix3 ix3Var = (ix3) this.P.get(i);
                ix3Var.getClass();
                float scale = ix3Var.getScale();
                float alpha = ix3Var.getAlpha() * f;
                Rect rect = hm.Q;
                rect.set(ix3Var.getPaddingLeft() + ((int) ix3Var.getX()), ix3Var.getPaddingTop(), (ix3Var.getWidth() + ((int) ix3Var.getX())) - ix3Var.getPaddingRight(), ix3Var.getHeight() - ix3Var.getPaddingBottom());
                wm wmVar2 = ix3Var.d;
                if (wmVar2 != null) {
                    wmVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = ix3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.p3;
                if (porterDuffColorFilter != null && (wmVar = ix3Var.d) != null) {
                    wmVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, wmVar2, ix3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, wmVar2, ix3Var, alpha);
                }
            }
            canvas.restore();
        }
    }

    @Override // ns3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.invalidate();
                return;
            }
            gp5 gp5Var = ((ix3) arrayList.get(i)).n[this.L];
            if (gp5Var != null) {
                gp5Var.c();
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f7  */
    @Override // ns3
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
            ix3 ix3Var = (ix3) this.P.get(i2);
            ix3Var.getClass();
            gp5[] gp5VarArr = ix3Var.n;
            wm wmVar = ix3Var.d;
            ImageReceiver imageReceiver = wmVar != null ? wmVar.k : ix3Var.f;
            if (imageReceiver != null) {
                imageReceiver.setAlpha(ix3Var.getAlpha());
                wm wmVar2 = ix3Var.d;
                if (wmVar2 != null) {
                    wmVar2.setColorFilter(this.S.p3);
                }
                int i3 = this.L;
                gp5 Q = imageReceiver.Q(gp5VarArr[i3], i3);
                gp5VarArr[i3] = Q;
                Q.c = j;
                ix3Var.r = imageReceiver;
                if (imageReceiver.y() != null) {
                    ix3Var.r.y().Q(j);
                }
                if (ix3Var.r.m() != null) {
                    ix3Var.r.m().D(j);
                }
                Rect rect = hm.Q;
                rect.set(ix3Var.getPaddingLeft(), ix3Var.getPaddingTop(), ix3Var.getWidth() - ix3Var.getPaddingRight(), ix3Var.getHeight() - ix3Var.getPaddingBottom());
                q49 y = imageReceiver.y();
                if (y == null || (i = y.c) == 0) {
                    ln m = imageReceiver.m();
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
                            rect.offset((ix3Var.getLeft() + ((int) ix3Var.getTranslationX())) - this.O, 0);
                            gp5VarArr[i3].d(rect);
                            arrayList.add(ix3Var);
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
                rect.offset((ix3Var.getLeft() + ((int) ix3Var.getTranslationX())) - this.O, 0);
                gp5VarArr[i3].d(rect);
                arrayList.add(ix3Var);
            }
        }
    }
}
