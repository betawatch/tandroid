// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class t02 extends FrameLayout {
    public boolean H;
    public int I;
    public final s02 J;
    public final s02 K;
    public final s02 L;
    public CharSequence a;
    public int b;
    public final ave c;
    public final f12 d;
    public a89 e;
    public int f;
    public int h;
    public boolean n;
    public boolean r;
    public final ArrayList s;
    public final ArrayList w;
    public final RectF x;
    public View y;

    public t02(f12 f12Var, ave aveVar, Context context) {
        super(context);
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new RectF();
        this.J = new s02(this, (byte) 0);
        this.K = new s02(this, (byte) 1);
        this.L = new s02(this, (byte) 2);
        this.c = aveVar;
        this.d = f12Var;
    }

    public abstract void M(int i, int i2);

    public boolean P(int i) {
        return false;
    }

    public boolean W(boolean z, int i, int i2, long j, boolean z2) {
        return false;
    }

    public boolean X() {
        return !(this instanceof k42);
    }

    public boolean Y() {
        return true;
    }

    public boolean Z() {
        return !(this instanceof x62);
    }

    public final void a(a89 a89Var) {
        f12 f12Var = this.d;
        if (f12Var.K4 != null) {
            f12Var.e.b(a89Var);
        }
    }

    public boolean a0() {
        return !(this instanceof w32);
    }

    public boolean b() {
        return getImeMode() == 0;
    }

    public boolean d() {
        return true;
    }

    public boolean e() {
        return true;
    }

    public void f(Canvas canvas, RectF rectF) {
        ArrayList arrayList = this.s;
        arrayList.clear();
        j(arrayList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            h(canvas, rectF, (View) arrayList.get(i), false);
        }
        arrayList.clear();
    }

    public final void g(Canvas canvas, RectF rectF) {
        int i = this.I;
        if (i >= 0) {
            this.I = i - 1;
            mm0.c(canvas, rectF, (View) this.w.get(i), this.J);
            return;
        }
        View view = this.y;
        float width = view.getWidth();
        float height = view.getHeight();
        RectF rectF2 = this.x;
        rectF2.set(0.0f, 0.0f, width, height);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            matrix.mapRect(rectF2);
        }
        rectF2.offset(view.getLeft(), view.getTop());
        if (RectF.intersects(rectF2, rectF)) {
            if (this.H) {
                mm0.c(canvas, rectF, view, this.K);
            } else {
                drawChild(canvas, view, getDrawingTime());
            }
        }
    }

    public int getButtonsHideOffset() {
        return pm.M(r() != 0 ? 12.0f : 17.0f);
    }

    public int getCurrentItemTop() {
        return 0;
    }

    public int getCustomActionBarBackground() {
        return 0;
    }

    public int getCustomBackground() {
        return 0;
    }

    public int getFirstOffset() {
        return 0;
    }

    public a12 getHeaderSpec() {
        a12 a12Var = new a12();
        a12Var.a = this.a;
        a12Var.f = this.b;
        a12Var.j = this instanceof s62;
        a12Var.k = p();
        return a12Var;
    }

    public final CharSequence getHeaderTitle() {
        return this.a;
    }

    public int getImeMode() {
        return 0;
    }

    public RecyclerView getKeyboardList() {
        return this.e;
    }

    public int getListTopPadding() {
        return 0;
    }

    public int getOwnEmojiPadding() {
        return 0;
    }

    public View getOwnEmojiPanelView() {
        return null;
    }

    public int getOwnEmojiSearchPadding() {
        return 0;
    }

    public int getSelectedItemsCount() {
        return 0;
    }

    public int getSheetTopMoveDelta() {
        return pm.M(4.0f);
    }

    public ArrayList<hwe> getThemeDescriptions() {
        return null;
    }

    public final void h(Canvas canvas, RectF rectF, View view, boolean z) {
        if (view == null || view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return;
        }
        ArrayList arrayList = this.w;
        arrayList.clear();
        ViewParent parent = view.getParent();
        while ((parent instanceof View) && parent != this) {
            arrayList.add((View) parent);
            parent = parent.getParent();
        }
        if (parent != this) {
            arrayList.clear();
            return;
        }
        boolean z2 = i21.a;
        this.y = view;
        this.H = z;
        this.I = arrayList.size() - 1;
        try {
            g(canvas, rectF);
        } finally {
            this.y = null;
            arrayList.clear();
        }
    }

    public void j(ArrayList arrayList) {
        a89 a89Var = this.e;
        if (a89Var != null) {
            arrayList.add(a89Var);
        }
    }

    public boolean k() {
        return this instanceof w32;
    }

    public boolean l() {
        return this instanceof w32;
    }

    public boolean m() {
        return false;
    }

    public final void o() {
        this.d.e.g();
    }

    public boolean p() {
        return false;
    }

    public boolean q() {
        return false;
    }

    public int r() {
        return 0;
    }

    public boolean s() {
        return false;
    }

    public void setBlur3Capture(a89 a89Var) {
        f12 f12Var = this.d;
        if (f12Var.K4 != null) {
            f12Var.e.b(a89Var);
        }
        this.e = a89Var;
    }

    public final void setHeaderBackIcon(int i) {
        this.b = i;
        this.d.D(true);
    }

    public final void setHeaderTitle(CharSequence charSequence) {
        this.a = charSequence;
        this.d.D(true);
    }

    public boolean v(MotionEvent motionEvent) {
        return false;
    }

    public boolean x() {
        return false;
    }

    public boolean z() {
        return true;
    }

    public void B() {
    }

    public void C() {
    }

    public void E() {
    }

    public void G() {
    }

    public void J() {
    }

    public void L() {
    }

    public void N() {
    }

    public void S() {
    }

    public void U() {
    }

    public void V() {
    }

    public void i() {
    }

    public void n() {
    }

    public void t() {
    }

    public void u() {
    }

    public void w() {
    }

    public void A(boolean z) {
    }

    public void D(float f) {
    }

    public void H(boolean z) {
    }

    public void I(int i) {
    }

    public void O(int i) {
    }

    public void Q(tz tzVar) {
    }

    public void T(t02 t02Var) {
    }

    public void b0(wr wrVar) {
    }

    public void c(Editable editable) {
    }

    public void y(int i) {
    }

    public void F(float f, float f2) {
    }
}
