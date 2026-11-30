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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class t6a extends ScrollView implements qrb {
    public final mm E;
    public final LinearGradient F;
    public final Paint G;
    public final Matrix H;
    public boolean I;
    public int J;
    public float K;
    public final trb a;
    public final l7 b;
    public final int c;
    public final s6a d;
    public final ArrayList e;
    public bf5 f;
    public boolean h;
    public ngc n;
    public int r;
    public final mm s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public t6a(Context context, trb trbVar) {
        super(context);
        this.e = new ArrayList();
        v43 v43Var = v43.h;
        this.s = new mm(this, 0L, 300L, v43Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, hl.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.E = new mm(this, 0L, 300L, v43Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, hl.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.F = linearGradient2;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = trbVar;
        setVerticalScrollBarEnabled(false);
        int w0 = xrb.w0(null, xrb.d6, false);
        this.r = w0;
        hl.v3(this, w0);
        s6a s6aVar = new s6a(this, context);
        this.d = s6aVar;
        addView(s6aVar, rwe.c(-2.0f, -1));
        l7 l7Var = new l7((byte) 6, context, this);
        this.b = l7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            l7Var.setRevealOnFocusHint(false);
        }
        l7Var.setTextSize(1, 16.0f);
        vsb.l(l7Var, 34, xrb.Oi, trbVar);
        vsb.X(l7Var, xrb.G6, trbVar);
        int i = xrb.Pi;
        vsb.l(l7Var, 30, i, trbVar);
        vsb.l(l7Var, 36, i, trbVar);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | lq7.F2);
        l7Var.setSingleLine(true);
        l7Var.setBackgroundDrawable(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setTextIsSelectable(false);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setImeOptions(268435462);
        l7Var.setGravity((xd6.a0 ? 5 : 3) | 16);
        s6aVar.addView(l7Var);
        l7Var.setHintText(xd6.M0(2131745556, null));
        this.c = (int) l7Var.getPaint().measureText(xd6.M0(2131745556, null));
        l7Var.addTextChangedListener(new xj6(this, (byte) 12));
    }

    public final void a(View view, HashSet hashSet, Runnable runnable) {
        if (this.e.contains(view)) {
            bf5 bf5Var = (bf5) view;
            if (!bf5Var.E) {
                bf5 bf5Var2 = this.f;
                if (bf5Var2 != null) {
                    bf5Var2.a();
                    this.f = null;
                }
                this.f = bf5Var;
                bf5Var.b();
                return;
            }
            this.f = null;
            s6a s6aVar = this.d;
            t6a t6aVar = (t6a) s6aVar.n;
            t6aVar.I = true;
            t6aVar.e.remove(bf5Var);
            bf5Var.setOnClickListener(null);
            s6aVar.c();
            s6aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            s6aVar.b = animatorSet;
            animatorSet.addListener(new fh8((Object) s6aVar, (Object) bf5Var, (byte) 15));
            ArrayList arrayList = s6aVar.h;
            arrayList.clear();
            arrayList.add(bf5Var);
            ArrayList arrayList2 = s6aVar.d;
            arrayList2.clear();
            s6aVar.e.clear();
            arrayList2.add(bf5Var);
            ArrayList arrayList3 = s6aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(bf5Var, (Property<bf5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(bf5Var, (Property<bf5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(bf5Var, (Property<bf5, Float>) View.ALPHA, 1.0f, 0.0f));
            s6aVar.requestLayout();
            hashSet.remove(Long.valueOf(bf5Var.getUid()));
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
        ef7 ef7Var;
        Object obj;
        ArrayList arrayList3 = arrayList;
        ef7 s1 = ef7.s1(wec.t0);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                break;
            }
            bf5 bf5Var = (bf5) arrayList2.get(i2);
            if (!hashSet.contains(Long.valueOf(bf5Var.getUid()))) {
                arrayList4.add(bf5Var);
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
                    Object X1 = longValue >= 0 ? s1.X1(l) : s1.M0(Long.valueOf(-longValue));
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            TLRPC.TL_help_country tL_help_country = (TLRPC.TL_help_country) obj2;
                            ef7Var = s1;
                            if (tL_help_country.default_name.hashCode() == longValue) {
                                obj = tL_help_country;
                                break;
                            } else {
                                arrayList3 = arrayList;
                                s1 = ef7Var;
                            }
                        }
                    }
                    ef7Var = s1;
                    obj = X1;
                    if (obj != null) {
                        bf5 bf5Var2 = new bf5(getContext(), obj, null, true, this.a);
                        bf5Var2.setOnClickListener(new dy4(this, hashSet, runnable, (byte) 20));
                        arrayList5.add(bf5Var2);
                    }
                } else {
                    if (((bf5) arrayList2.get(i3)).getUid() == longValue) {
                        ef7Var = s1;
                        break;
                    }
                    i3++;
                }
            }
            arrayList3 = arrayList;
            s1 = ef7Var;
        }
        if (!arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            s6a s6aVar = this.d;
            ArrayList arrayList6 = s6aVar.e;
            ArrayList arrayList7 = s6aVar.d;
            ArrayList arrayList8 = s6aVar.f;
            t6a t6aVar = (t6a) s6aVar.n;
            t6aVar.I = true;
            ArrayList arrayList9 = t6aVar.e;
            arrayList9.removeAll(arrayList4);
            arrayList9.addAll(arrayList5);
            ArrayList arrayList10 = s6aVar.h;
            arrayList10.clear();
            arrayList10.addAll(arrayList4);
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((bf5) arrayList4.get(i5)).setOnClickListener(null);
            }
            s6aVar.c();
            Object[] objArr = 0;
            if (z) {
                s6aVar.c = false;
                AnimatorSet animatorSet = new AnimatorSet();
                s6aVar.b = animatorSet;
                animatorSet.addListener(new r6a(s6aVar, arrayList4, objArr == true ? 1 : 0));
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
                    bf5 bf5Var3 = (bf5) arrayList4.get(i6);
                    arrayList6.add(bf5Var3);
                    arrayList8.add(ObjectAnimator.ofFloat(bf5Var3, (Property<bf5, Float>) property3, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(bf5Var3, (Property<bf5, Float>) property2, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(bf5Var3, (Property<bf5, Float>) property, 1.0f, 0.0f));
                    i6++;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    bf5 bf5Var4 = (bf5) arrayList5.get(i7);
                    arrayList7.add(bf5Var4);
                    arrayList8.add(ObjectAnimator.ofFloat(bf5Var4, (Property<bf5, Float>) property3, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(bf5Var4, (Property<bf5, Float>) property2, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(bf5Var4, (Property<bf5, Float>) property, 0.0f, 1.0f));
                }
                i = 0;
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    s6aVar.removeView((View) arrayList4.get(i8));
                }
                arrayList10.clear();
                s6aVar.b = null;
                i = 0;
                s6aVar.c = false;
                t6aVar.b.setAllowDrawCursor(true);
            }
            for (int i9 = i; i9 < arrayList5.size(); i9++) {
                s6aVar.addView((View) arrayList5.get(i9));
            }
            s6aVar.requestLayout();
        }
        this.b.setOnKeyListener(new q6a(this, hashSet, runnable));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float scrollY = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY, getWidth(), getHeight() + r0, lq7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float d = this.s.d(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (d * 255.0f));
        canvas.drawRect(0.0f, scrollY, getWidth(), hl.M(8.0f) + r0, paint);
        float d2 = this.E.d(canScrollVertically(1));
        Matrix matrix2 = this.H;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + r0) - hl.M(8.0f));
        this.F.setLocalMatrix(matrix2);
        Paint paint2 = this.G;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + r0) - hl.M(8.0f), getWidth(), getHeight() + r0, paint2);
        canvas.restore();
        canvas.restore();
    }

    public EditTextBoldCursor getEditText() {
        return this.b;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(150.0f), TLObject.FLAG_31));
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.I) {
            this.I = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = jl9.v(20.0f, this.J, rect.top);
        rect.bottom = jl9.v(50.0f, this.J, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.K = f;
        s6a s6aVar = this.d;
        if (s6aVar != null) {
            s6aVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(ngc ngcVar) {
        this.n = ngcVar;
    }

    public void setText(CharSequence charSequence) {
        this.h = true;
        this.b.setText(charSequence);
        this.h = false;
    }

    @Override // qrb
    public final void updateColors() {
        try {
            int w0 = xrb.w0(null, xrb.d6, false);
            int i = this.r;
            if (i == 0 || w0 == i) {
                return;
            }
            this.r = w0;
            hl.v3(this, w0);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
