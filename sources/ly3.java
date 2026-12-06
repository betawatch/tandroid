// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ly3 extends mt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final boolean R = wc6.e(8200);
    public final /* synthetic */ ny3 S;

    public ly3(ny3 ny3Var) {
        this.S = ny3Var;
    }

    public static void m(Canvas canvas, jm jmVar, my3 my3Var, float f) {
        if (jmVar != null) {
            jmVar.setAlpha((int) (f * 255.0f));
            jmVar.draw(canvas);
        } else if (my3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = my3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), my3Var.f.x());
            my3Var.f.setAlpha(f);
            my3Var.f.h(canvas, null);
            canvas.restore();
        }
    }

    @Override // mt3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        if (this.P == null) {
            return;
        }
        boolean z = true;
        boolean z2 = this.S.d0() || this.P.size() <= 4 || !this.R;
        if (!z2) {
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                if (((my3) this.P.get(i3)).getScale() != 1.0f) {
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

    @Override // mt3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            my3 my3Var = (my3) arrayList.get(i);
            my3Var.getClass();
            jm jmVar = my3Var.d;
            if (jmVar != null) {
                jmVar.setColorFilter(this.S.q3);
            }
            my3Var.r.h(canvas, my3Var.n[this.L]);
            i++;
        }
    }

    @Override // mt3
    public final void d(Canvas canvas, float f) {
        jm jmVar;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            for (int i = 0; i < this.P.size(); i++) {
                my3 my3Var = (my3) this.P.get(i);
                my3Var.getClass();
                float scale = my3Var.getScale();
                float alpha = my3Var.getAlpha() * f;
                Rect rect = ul.Q;
                rect.set(my3Var.getPaddingLeft() + ((int) my3Var.getX()), my3Var.getPaddingTop(), (my3Var.getWidth() + ((int) my3Var.getX())) - my3Var.getPaddingRight(), my3Var.getHeight() - my3Var.getPaddingBottom());
                jm jmVar2 = my3Var.d;
                if (jmVar2 != null) {
                    jmVar2.setBounds(rect);
                }
                ImageReceiver imageReceiver = my3Var.f;
                if (imageReceiver != null) {
                    imageReceiver.j0(rect);
                }
                PorterDuffColorFilter porterDuffColorFilter = this.S.q3;
                if (porterDuffColorFilter != null && (jmVar = my3Var.d) != null) {
                    jmVar.setColorFilter(porterDuffColorFilter);
                }
                if (scale != 1.0f) {
                    canvas.save();
                    canvas.scale(scale, scale, rect.centerX(), rect.centerY());
                    m(canvas, jmVar2, my3Var, alpha);
                    canvas.restore();
                } else {
                    m(canvas, jmVar2, my3Var, alpha);
                }
            }
            canvas.restore();
        }
    }

    @Override // mt3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.invalidate();
                return;
            }
            ur5 ur5Var = ((my3) arrayList.get(i)).n[this.L];
            if (ur5Var != null) {
                ur5Var.c();
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f7  */
    @Override // mt3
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
            my3 my3Var = (my3) this.P.get(i2);
            my3Var.getClass();
            ur5[] ur5VarArr = my3Var.n;
            jm jmVar = my3Var.d;
            ImageReceiver imageReceiver = jmVar != null ? jmVar.k : my3Var.f;
            if (imageReceiver != null) {
                imageReceiver.setAlpha(my3Var.getAlpha());
                jm jmVar2 = my3Var.d;
                if (jmVar2 != null) {
                    jmVar2.setColorFilter(this.S.q3);
                }
                int i3 = this.L;
                ur5 Q = imageReceiver.Q(ur5VarArr[i3], i3);
                ur5VarArr[i3] = Q;
                Q.c = j;
                my3Var.r = imageReceiver;
                if (imageReceiver.y() != null) {
                    my3Var.r.y().R(j);
                }
                if (my3Var.r.m() != null) {
                    my3Var.r.m().D(j);
                }
                Rect rect = ul.Q;
                rect.set(my3Var.getPaddingLeft(), my3Var.getPaddingTop(), my3Var.getWidth() - my3Var.getPaddingRight(), my3Var.getHeight() - my3Var.getPaddingBottom());
                d99 y = imageReceiver.y();
                if (y == null || (i = y.c) == 0) {
                    ym m = imageReceiver.m();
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
                            rect.offset((my3Var.getLeft() + ((int) my3Var.getTranslationX())) - this.O, 0);
                            ur5VarArr[i3].d(rect);
                            arrayList.add(my3Var);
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
                rect.offset((my3Var.getLeft() + ((int) my3Var.getTranslationX())) - this.O, 0);
                ur5VarArr[i3].d(rect);
                arrayList.add(my3Var);
            }
        }
    }
}
