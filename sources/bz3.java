// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bz3 extends cu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = we6.e(8200);
    public final /* synthetic */ dz3 S;

    public bz3(dz3 dz3Var) {
        this.S = dz3Var;
    }

    public static void m(Canvas canvas, qm qmVar, cz3 cz3Var, float f) {
        if (qmVar != null) {
            qmVar.setAlpha((int) (f * 255.0f));
            qmVar.draw(canvas);
        } else if (cz3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = cz3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), cz3Var.f.x());
            cz3Var.f.setAlpha(f);
            cz3Var.f.h(canvas, null);
            canvas.restore();
        }
    }

    @Override // cu3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        if (this.P == null) {
            return;
        }
        boolean z = true;
        boolean z2 = this.S.e0() || this.P.size() <= 4 || !this.R;
        if (!z2) {
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                if (((cz3) this.P.get(i3)).getScale() != 1.0f) {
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

    @Override // cu3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            cz3 cz3Var = (cz3) arrayList.get(i);
            cz3Var.getClass();
            qm qmVar = cz3Var.d;
            if (qmVar != null) {
                qmVar.setColorFilter(this.S.q3);
            }
            cz3Var.r.h(canvas, cz3Var.n[this.L]);
            i++;
        }
    }

    @Override // cu3
    public final void d(Canvas canvas, float f) {
        qm qmVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                cz3 cz3Var = (cz3) this.P.get(i);
                cz3Var.getClass();
                float scale = cz3Var.getScale();
                float alpha = cz3Var.getAlpha() * f;
                Rect rect = bm.Q;
                rect.set(cz3Var.getPaddingLeft() + ((int) cz3Var.getX()), cz3Var.getPaddingTop(), (cz3Var.getWidth() + ((int) cz3Var.getX())) - cz3Var.getPaddingRight(), cz3Var.getHeight() - cz3Var.getPaddingBottom());
                qm qmVar2 = cz3Var.d;
                if (qmVar2 != null) {
                    qmVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = cz3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.q3;
                if (porterDuffColorFilter != null && (qmVar = cz3Var.d) != null) {
                    qmVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, qmVar2, cz3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, qmVar2, cz3Var, alpha);
                }
            }
            canvas.restore();
        }
    }

    @Override // cu3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.invalidate();
                return;
            }
            st5 st5Var = ((cz3) arrayList.get(i)).n[this.L];
            if (st5Var != null) {
                st5Var.c();
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f7  */
    @Override // cu3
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
            cz3 cz3Var = (cz3) this.P.get(i2);
            cz3Var.getClass();
            st5[] st5VarArr = cz3Var.n;
            qm qmVar = cz3Var.d;
            ImageReceiver imageReceiver = qmVar != null ? qmVar.k : cz3Var.f;
            if (imageReceiver != null) {
                imageReceiver.setAlpha(cz3Var.getAlpha());
                qm qmVar2 = cz3Var.d;
                if (qmVar2 != null) {
                    qmVar2.setColorFilter(this.S.q3);
                }
                int i3 = this.L;
                st5 Q = imageReceiver.Q(st5VarArr[i3], i3);
                st5VarArr[i3] = Q;
                Q.c = j;
                cz3Var.r = imageReceiver;
                if (imageReceiver.y() != null) {
                    cz3Var.r.y().R(j);
                }
                if (cz3Var.r.m() != null) {
                    cz3Var.r.m().D(j);
                }
                Rect rect = bm.Q;
                rect.set(cz3Var.getPaddingLeft(), cz3Var.getPaddingTop(), cz3Var.getWidth() - cz3Var.getPaddingRight(), cz3Var.getHeight() - cz3Var.getPaddingBottom());
                ab9 y = imageReceiver.y();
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
                            rect.offset((cz3Var.getLeft() + ((int) cz3Var.getTranslationX())) - this.O, 0);
                            st5VarArr[i3].d(rect);
                            arrayList.add(cz3Var);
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
                rect.offset((cz3Var.getLeft() + ((int) cz3Var.getTranslationX())) - this.O, 0);
                st5VarArr[i3].d(rect);
                arrayList.add(cz3Var);
            }
        }
    }
}
