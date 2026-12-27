// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class gka extends ScrollView implements ypd {
    public final go H;
    public final LinearGradient I;
    public final Paint J;
    public final Matrix K;
    public boolean L;
    public int M;
    public float N;
    public final bqd a;
    public final n7 b;
    public final int c;
    public final fka d;
    public final ArrayList e;
    public ap5 f;
    public boolean h;
    public ege n;
    public int r;
    public final go s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public gka(Context context, bqd bqdVar) {
        super(context);
        this.e = new ArrayList();
        c93 c93Var = c93.h;
        this.s = new go(this, 0L, 300L, c93Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.H = new go(this, 0L, 300L, c93Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.I = linearGradient2;
        Paint paint2 = new Paint(1);
        this.J = paint2;
        this.K = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = bqdVar;
        setVerticalScrollBarEnabled(false);
        int v0 = fqd.v0(null, fqd.X5, false);
        this.r = v0;
        an.z3(this, v0);
        fka fkaVar = new fka(this, context);
        this.d = fkaVar;
        addView(fkaVar, hyg.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 6, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        hrd.l(n7Var, 34, fqd.Gi, bqdVar);
        hrd.X(n7Var, fqd.A6, bqdVar);
        int i = fqd.Hi;
        hrd.l(n7Var, 30, i, bqdVar);
        hrd.l(n7Var, 36, i, bqdVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | q28.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        n7Var.setGravity((oo6.a0 ? 5 : 3) | 16);
        fkaVar.addView(n7Var);
        n7Var.setHintText(oo6.M0(2131745398, null));
        this.c = (int) n7Var.getPaint().measureText(oo6.M0(2131745398, null));
        n7Var.addTextChangedListener(new gs6(this, (byte) 16));
    }

    public final void a(View view, HashSet hashSet, Runnable runnable) {
        if (this.e.contains(view)) {
            ap5 ap5Var = (ap5) view;
            if (!ap5Var.H) {
                ap5 ap5Var2 = this.f;
                if (ap5Var2 != null) {
                    ap5Var2.a();
                    this.f = null;
                }
                this.f = ap5Var;
                ap5Var.b();
                return;
            }
            this.f = null;
            fka fkaVar = this.d;
            gka gkaVar = (gka) fkaVar.n;
            gkaVar.L = true;
            gkaVar.e.remove(ap5Var);
            ap5Var.setOnClickListener(null);
            fkaVar.c();
            fkaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            fkaVar.b = animatorSet;
            animatorSet.addListener(new ag8((Object) fkaVar, (Object) ap5Var, (byte) 17));
            ArrayList arrayList = fkaVar.h;
            arrayList.clear();
            arrayList.add(ap5Var);
            ArrayList arrayList2 = fkaVar.d;
            arrayList2.clear();
            fkaVar.e.clear();
            arrayList2.add(ap5Var);
            ArrayList arrayList3 = fkaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) View.ALPHA, 1.0f, 0.0f));
            fkaVar.requestLayout();
            hashSet.remove(Long.valueOf(ap5Var.getUid()));
            runnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(boolean z, HashSet hashSet, Runnable runnable, ArrayList arrayList) {
        ArrayList arrayList2;
        int i;
        Property property;
        Property property2;
        Property property3;
        wp7 wp7Var;
        Object obj;
        ArrayList arrayList3 = arrayList;
        wp7 w1 = wp7.w1(aee.w0);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                break;
            }
            ap5 ap5Var = (ap5) arrayList2.get(i2);
            if (!hashSet.contains(Long.valueOf(ap5Var.getUid()))) {
                arrayList4.add(ap5Var);
            }
            i2++;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList2.size()) {
                    Object b2 = longValue >= 0 ? w1.b2(l) : w1.O0(Long.valueOf(-longValue));
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            TLRPC.TL_help_country tL_help_country = (TLRPC.TL_help_country) obj2;
                            wp7Var = w1;
                            if (tL_help_country.default_name.hashCode() == longValue) {
                                obj = tL_help_country;
                                break;
                            } else {
                                arrayList3 = arrayList;
                                w1 = wp7Var;
                            }
                        }
                    }
                    wp7Var = w1;
                    obj = b2;
                    if (obj != null) {
                        ap5 ap5Var2 = new ap5(getContext(), obj, null, true, this.a);
                        ap5Var2.setOnClickListener(new k75(this, hashSet, runnable, (byte) 20));
                        arrayList5.add(ap5Var2);
                    }
                } else {
                    if (((ap5) arrayList2.get(i3)).getUid() == longValue) {
                        wp7Var = w1;
                        break;
                    }
                    i3++;
                }
            }
            arrayList3 = arrayList;
            w1 = wp7Var;
        }
        if (!arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            fka fkaVar = this.d;
            ArrayList arrayList6 = fkaVar.e;
            ArrayList arrayList7 = fkaVar.d;
            ArrayList arrayList8 = fkaVar.f;
            gka gkaVar = (gka) fkaVar.n;
            gkaVar.L = true;
            ArrayList arrayList9 = gkaVar.e;
            arrayList9.removeAll(arrayList4);
            arrayList9.addAll(arrayList5);
            ArrayList arrayList10 = fkaVar.h;
            arrayList10.clear();
            arrayList10.addAll(arrayList4);
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((ap5) arrayList4.get(i5)).setOnClickListener(null);
            }
            fkaVar.c();
            Object[] objArr = 0;
            if (z) {
                fkaVar.c = false;
                AnimatorSet animatorSet = new AnimatorSet();
                fkaVar.b = animatorSet;
                animatorSet.addListener(new eka(fkaVar, arrayList4, objArr == true ? 1 : 0));
                arrayList8.clear();
                arrayList7.clear();
                arrayList6.clear();
                int i6 = 0;
                while (true) {
                    int size2 = arrayList4.size();
                    property = View.ALPHA;
                    property2 = View.SCALE_Y;
                    property3 = View.SCALE_X;
                    if (i6 >= size2) {
                        break;
                    }
                    ap5 ap5Var3 = (ap5) arrayList4.get(i6);
                    arrayList6.add(ap5Var3);
                    arrayList8.add(ObjectAnimator.ofFloat(ap5Var3, (Property<ap5, Float>) property3, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(ap5Var3, (Property<ap5, Float>) property2, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(ap5Var3, (Property<ap5, Float>) property, 1.0f, 0.0f));
                    i6++;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    ap5 ap5Var4 = (ap5) arrayList5.get(i7);
                    arrayList7.add(ap5Var4);
                    arrayList8.add(ObjectAnimator.ofFloat(ap5Var4, (Property<ap5, Float>) property3, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(ap5Var4, (Property<ap5, Float>) property2, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(ap5Var4, (Property<ap5, Float>) property, 0.0f, 1.0f));
                }
                i = 0;
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    fkaVar.removeView((View) arrayList4.get(i8));
                }
                arrayList10.clear();
                fkaVar.b = null;
                i = 0;
                fkaVar.c = false;
                gkaVar.b.setAllowDrawCursor(true);
            }
            for (int i9 = i; i9 < arrayList5.size(); i9++) {
                fkaVar.addView((View) arrayList5.get(i9));
            }
            fkaVar.requestLayout();
        }
        this.b.setOnKeyListener(new dka(this, hashSet, runnable));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float scrollY = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY, getWidth(), getHeight() + r0, q28.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float e = this.s.e(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (e * 255.0f));
        canvas.drawRect(0.0f, scrollY, getWidth(), an.M(8.0f) + r0, paint);
        float e2 = this.H.e(canScrollVertically(1));
        Matrix matrix2 = this.K;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + r0) - an.M(8.0f));
        this.I.setLocalMatrix(matrix2);
        Paint paint2 = this.J;
        paint2.setAlpha((int) (e2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + r0) - an.M(8.0f), getWidth(), getHeight() + r0, paint2);
        canvas.restore();
        canvas.restore();
    }

    public EditTextBoldCursor getEditText() {
        return this.b;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(150.0f), TLObject.FLAG_31));
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.L) {
            this.L = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = dd9.v(20.0f, this.M, rect.top);
        rect.bottom = dd9.v(50.0f, this.M, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.N = f;
        fka fkaVar = this.d;
        if (fkaVar != null) {
            fkaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(ege egeVar) {
        this.n = egeVar;
    }

    public void setText(CharSequence charSequence) {
        this.h = true;
        this.b.setText(charSequence);
        this.h = false;
    }

    @Override // ypd
    public final void updateColors() {
        try {
            int v0 = fqd.v0(null, fqd.X5, false);
            int i = this.r;
            if (i == 0 || v0 == i) {
                return;
            }
            this.r = v0;
            an.z3(this, v0);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
