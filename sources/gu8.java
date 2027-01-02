// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gu8 extends View {
    public static final String[] s = {"🎉", "🎆", "🎈"};
    public final ProfileActivity a;
    public ox6 b;
    public ox6 c;
    public final PointF d;
    public boolean e;
    public boolean f;
    public float h;
    public long n;
    public boolean r;

    public gu8(ProfileActivity profileActivity, ox6 ox6Var) {
        super(profileActivity.getParentActivity());
        this.d = new PointF();
        this.h = 1.0f;
        this.r = false;
        this.a = profileActivity;
        this.b = ox6Var;
    }

    public final boolean a() {
        ox6 ox6Var = this.b;
        if (!ox6Var.c || this.h < 1.0f) {
            return false;
        }
        if (((fu8) ox6Var.f).x() != null) {
            ((fu8) this.b.f).x().J(0, false, false);
            ((fu8) this.b.f).x().D(true);
        }
        this.r = true;
        this.h = 0.0f;
        invalidate();
        return true;
    }

    public final void b(ox6 ox6Var) {
        if (this.b == ox6Var || ox6Var == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) ox6Var.g;
        if (this.r) {
            this.c = ox6Var;
            return;
        }
        if (this.f) {
            for (int i = 0; i < ((ArrayList) this.b.g).size(); i++) {
                ((fu8) ((ArrayList) this.b.g).get(i)).n0(null);
            }
            this.f = false;
        }
        ox6 ox6Var2 = this.b;
        ArrayList arrayList2 = (ArrayList) ox6Var2.k;
        arrayList2.remove(this);
        if (arrayList2.isEmpty() && ox6Var2.e) {
            ox6Var2.c(true);
            ox6Var2.e = false;
        }
        this.b = ox6Var;
        if (this.f) {
            return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((fu8) arrayList.get(i2)).n0(this);
        }
        this.f = true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((ArrayList) this.b.k).add(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f) {
            for (int i = 0; i < ((ArrayList) this.b.g).size(); i++) {
                ((fu8) ((ArrayList) this.b.g).get(i)).n0(null);
            }
            this.f = false;
        }
        ox6 ox6Var = this.b;
        ArrayList arrayList = (ArrayList) ox6Var.k;
        arrayList.remove(this);
        if (arrayList.isEmpty() && ox6Var.e) {
            ox6Var.c(true);
            ox6Var.e = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.b.c) {
            boolean z = true;
            if (!this.f) {
                for (int i = 0; i < ((ArrayList) this.b.g).size(); i++) {
                    ((fu8) ((ArrayList) this.b.g).get(i)).n0(this);
                }
                this.f = true;
                if (!this.e) {
                    this.e = true;
                    post(new xs8(this, (byte) 2));
                }
            }
            if (this.r) {
                long currentTimeMillis = System.currentTimeMillis();
                this.h = Utilities.i(this.h + (Utilities.k(currentTimeMillis - this.n, 20L, 0L) / 4200.0f), 1.0f, 0.0f);
                this.n = currentTimeMillis;
                ProfileActivity profileActivity = this.a;
                cs8 cs8Var = profileActivity.a;
                int i2 = profileActivity.Y2;
                PointF pointF = this.d;
                float f = 2.0f;
                if (i2 >= 0) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= cs8Var.getChildCount()) {
                            break;
                        }
                        View childAt = cs8Var.getChildAt(i3);
                        if (i2 == RecyclerView.U(childAt) && (childAt instanceof gse)) {
                            coa coaVar = ((gse) childAt).a;
                            pointF.set(coaVar.getX() + childAt.getX() + cs8Var.getX() + pm.M(12.0f), (coaVar.getMeasuredHeight() / 2.0f) + coaVar.getY() + childAt.getY() + cs8Var.getY());
                            break;
                        }
                        i3++;
                    }
                }
                float f2 = pw3.f();
                ((fu8) this.b.f).g0((getWidth() - pm.M(f2)) / 2.0f, Math.max(0.0f, pointF.y - (pm.M(f2) * 0.5f)), pm.M(f2), pm.M(f2));
                canvas.save();
                canvas.scale(-1.0f, 1.0f, getWidth() / 2.0f, 0.0f);
                ((fu8) this.b.f).g(canvas);
                ((fu8) this.b.f).setAlpha(1.0f - ((this.h - 0.9f) / 0.1f));
                canvas.restore();
                int M = pm.M(110.0f);
                int size = ((ArrayList) this.b.d).size() - 1;
                while (size >= 0) {
                    fu8 fu8Var = (fu8) ((ArrayList) this.b.d).get(size);
                    float f3 = size;
                    float s2 = pm.s(this.h, f3, ((ArrayList) this.b.d).size(), 1.8f);
                    float f4 = M;
                    float f5 = 0.88f * f4;
                    boolean z2 = z;
                    float c = b50.c(f5, ((ArrayList) this.b.d).size() - 1, getWidth(), f);
                    float f6 = pointF.x;
                    float f7 = f;
                    float f8 = pointF.y;
                    float f9 = ((c - f6) * s2) + (f5 * f3) + f6;
                    float pow = f8 - ((f8 + f4) * ((float) Math.pow(this.h, 2.0d)));
                    float interpolation = q33.h.getInterpolation(Utilities.i(s2 / 0.4f, 1.0f, 0.0f));
                    float f10 = (f4 / f7) * interpolation;
                    float f11 = f4 * interpolation;
                    fu8Var.g0(f9 - f10, pow - f10, f11, f11);
                    fu8Var.g(canvas);
                    size--;
                    z = z2;
                    f = f7;
                }
                if (this.h < 1.0f) {
                    invalidate();
                    return;
                }
                this.r = false;
                b(this.c);
                this.c = null;
            }
        }
    }
}
