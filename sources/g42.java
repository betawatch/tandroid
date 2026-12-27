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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class g42 extends FrameLayout {
    public boolean H;
    public int I;
    public final f42 J;
    public final f42 K;
    public final f42 L;
    public CharSequence a;
    public int b;
    public final bqd c;
    public final s42 d;
    public pn9 e;
    public int f;
    public int h;
    public boolean n;
    public boolean r;
    public final ArrayList s;
    public final ArrayList w;
    public final RectF x;
    public View y;

    public g42(s42 s42Var, bqd bqdVar, Context context) {
        super(context);
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new RectF();
        this.J = new f42(this, (byte) 0);
        this.K = new f42(this, (byte) 1);
        this.L = new f42(this, (byte) 2);
        this.c = bqdVar;
        this.d = s42Var;
    }

    public abstract void L(int i, int i2);

    public boolean O(int i) {
        return false;
    }

    public boolean W(boolean z, int i, int i2, long j, boolean z2) {
        return false;
    }

    public boolean X() {
        return !(this instanceof z72);
    }

    public boolean Y() {
        return true;
    }

    public boolean Z() {
        return !(this instanceof sa2);
    }

    public final void a(pn9 pn9Var) {
        s42 s42Var = this.d;
        if (s42Var.K4 != null) {
            s42Var.e.b(pn9Var);
        }
    }

    public boolean a0() {
        return !(this instanceof l72);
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
            rn0.c(canvas, rectF, (View) this.w.get(i), this.J);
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
                rn0.c(canvas, rectF, view, this.K);
            } else {
                drawChild(canvas, view, getDrawingTime());
            }
        }
    }

    public int getButtonsHideOffset() {
        return an.M(r() != 0 ? 12.0f : 17.0f);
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

    public n42 getHeaderSpec() {
        n42 n42Var = new n42();
        n42Var.a = this.a;
        n42Var.f = this.b;
        n42Var.j = this instanceof na2;
        n42Var.k = p();
        return n42Var;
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
        return an.M(4.0f);
    }

    public ArrayList<jrd> getThemeDescriptions() {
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
        boolean z2 = z31.a;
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
        pn9 pn9Var = this.e;
        if (pn9Var != null) {
            arrayList.add(pn9Var);
        }
    }

    public boolean k() {
        return this instanceof l72;
    }

    public boolean l() {
        return this instanceof l72;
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

    public void setBlur3Capture(pn9 pn9Var) {
        s42 s42Var = this.d;
        if (s42Var.K4 != null) {
            s42Var.e.b(pn9Var);
        }
        this.e = pn9Var;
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

    public void K() {
    }

    public void M() {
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

    public void N(int i) {
    }

    public void R(n00 n00Var) {
    }

    public void T(g42 g42Var) {
    }

    public void b0(hs hsVar) {
    }

    public void c(Editable editable) {
    }

    public void y(int i) {
    }

    public void F(float f, float f2) {
    }
}
