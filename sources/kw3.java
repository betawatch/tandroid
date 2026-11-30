// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kw3 extends pr3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = l96.e(8200);
    public final /* synthetic */ mw3 S;

    public kw3(mw3 mw3Var) {
        this.S = mw3Var;
    }

    public static void m(Canvas canvas, vl vlVar, lw3 lw3Var, float f) {
        if (vlVar != null) {
            vlVar.setAlpha((int) (f * 255.0f));
            vlVar.draw(canvas);
        } else if (lw3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = lw3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), lw3Var.f.x());
            lw3Var.f.setAlpha(f);
            lw3Var.f.h(canvas, null);
            canvas.restore();
        }
    }

    @Override // pr3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        if (this.P == null) {
            return;
        }
        boolean z = true;
        boolean z2 = this.S.d0() || this.P.size() <= 4 || !this.R;
        if (!z2) {
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                if (((lw3) this.P.get(i3)).getScale() != 1.0f) {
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

    @Override // pr3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            lw3 lw3Var = (lw3) arrayList.get(i);
            lw3Var.getClass();
            vl vlVar = lw3Var.d;
            if (vlVar != null) {
                vlVar.setColorFilter(this.S.p3);
            }
            lw3Var.r.h(canvas, lw3Var.n[this.L]);
            i++;
        }
    }

    @Override // pr3
    public final void d(Canvas canvas, float f) {
        vl vlVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                lw3 lw3Var = (lw3) this.P.get(i);
                lw3Var.getClass();
                float scale = lw3Var.getScale();
                float alpha = lw3Var.getAlpha() * f;
                Rect rect = gl.Q;
                rect.set(lw3Var.getPaddingLeft() + ((int) lw3Var.getX()), lw3Var.getPaddingTop(), (lw3Var.getWidth() + ((int) lw3Var.getX())) - lw3Var.getPaddingRight(), lw3Var.getHeight() - lw3Var.getPaddingBottom());
                vl vlVar2 = lw3Var.d;
                if (vlVar2 != null) {
                    vlVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = lw3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.p3;
                if (porterDuffColorFilter != null && (vlVar = lw3Var.d) != null) {
                    vlVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, vlVar2, lw3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, vlVar2, lw3Var, alpha);
                }
            }
            canvas.restore();
        }
    }

    @Override // pr3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.invalidate();
                return;
            }
            ko5 ko5Var = ((lw3) arrayList.get(i)).n[this.L];
            if (ko5Var != null) {
                ko5Var.c();
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f7  */
    @Override // pr3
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
            lw3 lw3Var = (lw3) this.P.get(i2);
            lw3Var.getClass();
            ko5[] ko5VarArr = lw3Var.n;
            vl vlVar = lw3Var.d;
            ImageReceiver imageReceiver = vlVar != null ? vlVar.k : lw3Var.f;
            if (imageReceiver != null) {
                imageReceiver.setAlpha(lw3Var.getAlpha());
                vl vlVar2 = lw3Var.d;
                if (vlVar2 != null) {
                    vlVar2.setColorFilter(this.S.p3);
                }
                int i3 = this.L;
                ko5 Q = imageReceiver.Q(ko5VarArr[i3], i3);
                ko5VarArr[i3] = Q;
                Q.c = j;
                lw3Var.r = imageReceiver;
                if (imageReceiver.y() != null) {
                    lw3Var.r.y().Q(j);
                }
                if (lw3Var.r.m() != null) {
                    lw3Var.r.m().D(j);
                }
                Rect rect = gl.Q;
                rect.set(lw3Var.getPaddingLeft(), lw3Var.getPaddingTop(), lw3Var.getWidth() - lw3Var.getPaddingRight(), lw3Var.getHeight() - lw3Var.getPaddingBottom());
                j49 y = imageReceiver.y();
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
                            rect.offset((lw3Var.getLeft() + ((int) lw3Var.getTranslationX())) - this.O, 0);
                            ko5VarArr[i3].d(rect);
                            arrayList.add(lw3Var);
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
                rect.offset((lw3Var.getLeft() + ((int) lw3Var.getTranslationX())) - this.O, 0);
                ko5VarArr[i3].d(rect);
                arrayList.add(lw3Var);
            }
        }
    }
}
