// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class py3 extends qt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = be6.e(8200);
    public final /* synthetic */ ry3 S;

    public py3(ry3 ry3Var) {
        this.S = ry3Var;
    }

    public static void m(Canvas canvas, qm qmVar, qy3 qy3Var, float f) {
        if (qmVar != null) {
            qmVar.setAlpha((int) (f * 255.0f));
            qmVar.draw(canvas);
        } else if (qy3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = qy3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), qy3Var.f.x());
            qy3Var.f.setAlpha(f);
            qy3Var.f.h(canvas, null);
            canvas.restore();
        }
    }

    @Override // qt3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        if (this.P == null) {
            return;
        }
        boolean z = true;
        boolean z2 = this.S.d0() || this.P.size() <= 4 || !this.R;
        if (!z2) {
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                if (((qy3) this.P.get(i3)).getScale() != 1.0f) {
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

    @Override // qt3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            qy3 qy3Var = (qy3) arrayList.get(i);
            qy3Var.getClass();
            qm qmVar = qy3Var.d;
            if (qmVar != null) {
                qmVar.setColorFilter(this.S.q3);
            }
            qy3Var.r.h(canvas, qy3Var.n[this.L]);
            i++;
        }
    }

    @Override // qt3
    public final void d(Canvas canvas, float f) {
        qm qmVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                qy3 qy3Var = (qy3) this.P.get(i);
                qy3Var.getClass();
                float scale = qy3Var.getScale();
                float alpha = qy3Var.getAlpha() * f;
                Rect rect = bm.Q;
                rect.set(qy3Var.getPaddingLeft() + ((int) qy3Var.getX()), qy3Var.getPaddingTop(), (qy3Var.getWidth() + ((int) qy3Var.getX())) - qy3Var.getPaddingRight(), qy3Var.getHeight() - qy3Var.getPaddingBottom());
                qm qmVar2 = qy3Var.d;
                if (qmVar2 != null) {
                    qmVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = qy3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.q3;
                if (porterDuffColorFilter != null && (qmVar = qy3Var.d) != null) {
                    qmVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, qmVar2, qy3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, qmVar2, qy3Var, alpha);
                }
            }
            canvas.restore();
        }
    }

    @Override // qt3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.invalidate();
                return;
            }
            ys5 ys5Var = ((qy3) arrayList.get(i)).n[this.L];
            if (ys5Var != null) {
                ys5Var.c();
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f7  */
    @Override // qt3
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
            qy3 qy3Var = (qy3) this.P.get(i2);
            qy3Var.getClass();
            ys5[] ys5VarArr = qy3Var.n;
            qm qmVar = qy3Var.d;
            ImageReceiver imageReceiver = qmVar != null ? qmVar.k : qy3Var.f;
            if (imageReceiver != null) {
                imageReceiver.setAlpha(qy3Var.getAlpha());
                qm qmVar2 = qy3Var.d;
                if (qmVar2 != null) {
                    qmVar2.setColorFilter(this.S.q3);
                }
                int i3 = this.L;
                ys5 Q = imageReceiver.Q(ys5VarArr[i3], i3);
                ys5VarArr[i3] = Q;
                Q.c = j;
                qy3Var.r = imageReceiver;
                if (imageReceiver.y() != null) {
                    qy3Var.r.y().R(j);
                }
                if (qy3Var.r.m() != null) {
                    qy3Var.r.m().D(j);
                }
                Rect rect = bm.Q;
                rect.set(qy3Var.getPaddingLeft(), qy3Var.getPaddingTop(), qy3Var.getWidth() - qy3Var.getPaddingRight(), qy3Var.getHeight() - qy3Var.getPaddingBottom());
                ia9 y = imageReceiver.y();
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
                            rect.offset((qy3Var.getLeft() + ((int) qy3Var.getTranslationX())) - this.O, 0);
                            ys5VarArr[i3].d(rect);
                            arrayList.add(qy3Var);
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
                rect.offset((qy3Var.getLeft() + ((int) qy3Var.getTranslationX())) - this.O, 0);
                ys5VarArr[i3].d(rect);
                arrayList.add(qy3Var);
            }
        }
    }
}
