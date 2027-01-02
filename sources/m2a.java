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
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class m2a extends ScrollView implements xue {
    public final un H;
    public final LinearGradient I;
    public final Paint J;
    public final Matrix K;
    public boolean L;
    public int M;
    public float N;
    public final ave a;
    public final n7 b;
    public final int c;
    public final l2a d;
    public final ArrayList e;
    public we5 f;
    public boolean h;
    public xjf n;
    public int r;
    public final un s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public m2a(Context context, ave aveVar) {
        super(context);
        this.e = new ArrayList();
        q33 q33Var = q33.h;
        this.s = new un(this, 0L, 300L, q33Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.H = new un(this, 0L, 300L, q33Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.I = linearGradient2;
        Paint paint2 = new Paint(1);
        this.J = paint2;
        this.K = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = aveVar;
        setVerticalScrollBarEnabled(false);
        int v0 = eve.v0(null, eve.X5, false);
        this.r = v0;
        pm.z3(this, v0);
        l2a l2aVar = new l2a(this, context);
        this.d = l2aVar;
        addView(l2aVar, f2i.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 6, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        fwe.l(n7Var, 34, eve.Gi, aveVar);
        fwe.X(n7Var, eve.A6, aveVar);
        int i = eve.Hi;
        fwe.l(n7Var, 30, i, aveVar);
        fwe.l(n7Var, 36, i, aveVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | jq7.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        n7Var.setGravity((md6.a0 ? 5 : 3) | 16);
        l2aVar.addView(n7Var);
        n7Var.setHintText(md6.M0(2131745365, null));
        this.c = (int) n7Var.getPaint().measureText(md6.M0(2131745365, null));
        n7Var.addTextChangedListener(new jx4(this, (byte) 26));
    }

    public final void a(View view, HashSet hashSet, Runnable runnable) {
        if (this.e.contains(view)) {
            we5 we5Var = (we5) view;
            if (!we5Var.H) {
                we5 we5Var2 = this.f;
                if (we5Var2 != null) {
                    we5Var2.a();
                    this.f = null;
                }
                this.f = we5Var;
                we5Var.b();
                return;
            }
            this.f = null;
            l2a l2aVar = this.d;
            m2a m2aVar = (m2a) l2aVar.n;
            m2aVar.L = true;
            m2aVar.e.remove(we5Var);
            we5Var.setOnClickListener(null);
            l2aVar.c();
            l2aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            l2aVar.b = animatorSet;
            animatorSet.addListener(new t38((Object) l2aVar, (Object) we5Var, (byte) 18));
            ArrayList arrayList = l2aVar.h;
            arrayList.clear();
            arrayList.add(we5Var);
            ArrayList arrayList2 = l2aVar.d;
            arrayList2.clear();
            l2aVar.e.clear();
            arrayList2.add(we5Var);
            ArrayList arrayList3 = l2aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(we5Var, (Property<we5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(we5Var, (Property<we5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(we5Var, (Property<we5, Float>) View.ALPHA, 1.0f, 0.0f));
            l2aVar.requestLayout();
            hashSet.remove(Long.valueOf(we5Var.getUid()));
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
        rd7 rd7Var;
        Object obj;
        ArrayList arrayList3 = arrayList;
        rd7 w1 = rd7.w1(yhf.w0);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                break;
            }
            we5 we5Var = (we5) arrayList2.get(i2);
            if (!hashSet.contains(Long.valueOf(we5Var.getUid()))) {
                arrayList4.add(we5Var);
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
                            ujd ujdVar = (ujd) obj2;
                            rd7Var = w1;
                            if (ujdVar.default_name.hashCode() == longValue) {
                                obj = ujdVar;
                                break;
                            } else {
                                arrayList3 = arrayList;
                                w1 = rd7Var;
                            }
                        }
                    }
                    rd7Var = w1;
                    obj = b2;
                    if (obj != null) {
                        we5 we5Var2 = new we5(getContext(), obj, null, true, this.a);
                        we5Var2.setOnClickListener(new zy4(this, hashSet, runnable, (byte) 20));
                        arrayList5.add(we5Var2);
                    }
                } else {
                    if (((we5) arrayList2.get(i3)).getUid() == longValue) {
                        rd7Var = w1;
                        break;
                    }
                    i3++;
                }
            }
            arrayList3 = arrayList;
            w1 = rd7Var;
        }
        if (!arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            l2a l2aVar = this.d;
            ArrayList arrayList6 = l2aVar.e;
            ArrayList arrayList7 = l2aVar.d;
            ArrayList arrayList8 = l2aVar.f;
            m2a m2aVar = (m2a) l2aVar.n;
            m2aVar.L = true;
            ArrayList arrayList9 = m2aVar.e;
            arrayList9.removeAll(arrayList4);
            arrayList9.addAll(arrayList5);
            ArrayList arrayList10 = l2aVar.h;
            arrayList10.clear();
            arrayList10.addAll(arrayList4);
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((we5) arrayList4.get(i5)).setOnClickListener(null);
            }
            l2aVar.c();
            Object[] objArr = 0;
            if (z) {
                l2aVar.c = false;
                AnimatorSet animatorSet = new AnimatorSet();
                l2aVar.b = animatorSet;
                animatorSet.addListener(new k2a(l2aVar, arrayList4, objArr == true ? 1 : 0));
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
                    we5 we5Var3 = (we5) arrayList4.get(i6);
                    arrayList6.add(we5Var3);
                    arrayList8.add(ObjectAnimator.ofFloat(we5Var3, (Property<we5, Float>) property3, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(we5Var3, (Property<we5, Float>) property2, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(we5Var3, (Property<we5, Float>) property, 1.0f, 0.0f));
                    i6++;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    we5 we5Var4 = (we5) arrayList5.get(i7);
                    arrayList7.add(we5Var4);
                    arrayList8.add(ObjectAnimator.ofFloat(we5Var4, (Property<we5, Float>) property3, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(we5Var4, (Property<we5, Float>) property2, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(we5Var4, (Property<we5, Float>) property, 0.0f, 1.0f));
                }
                i = 0;
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    l2aVar.removeView((View) arrayList4.get(i8));
                }
                arrayList10.clear();
                l2aVar.b = null;
                i = 0;
                l2aVar.c = false;
                m2aVar.b.setAllowDrawCursor(true);
            }
            for (int i9 = i; i9 < arrayList5.size(); i9++) {
                l2aVar.addView((View) arrayList5.get(i9));
            }
            l2aVar.requestLayout();
        }
        this.b.setOnKeyListener(new j2a(this, hashSet, runnable));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float scrollY = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY, getWidth(), getHeight() + r0, jq7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float e = this.s.e(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (e * 255.0f));
        canvas.drawRect(0.0f, scrollY, getWidth(), pm.M(8.0f) + r0, paint);
        float e2 = this.H.e(canScrollVertically(1));
        Matrix matrix2 = this.K;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + r0) - pm.M(8.0f));
        this.I.setLocalMatrix(matrix2);
        Paint paint2 = this.J;
        paint2.setAlpha((int) (e2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + r0) - pm.M(8.0f), getWidth(), getHeight() + r0, paint2);
        canvas.restore();
        canvas.restore();
    }

    public EditTextBoldCursor getEditText() {
        return this.b;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(150.0f), TLObject.FLAG_31));
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.L) {
            this.L = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = s98.u(20.0f, this.M, rect.top);
        rect.bottom = s98.u(50.0f, this.M, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.N = f;
        l2a l2aVar = this.d;
        if (l2aVar != null) {
            l2aVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(xjf xjfVar) {
        this.n = xjfVar;
    }

    public void setText(CharSequence charSequence) {
        this.h = true;
        this.b.setText(charSequence);
        this.h = false;
    }

    @Override // xue
    public final void updateColors() {
        try {
            int v0 = eve.v0(null, eve.X5, false);
            int i = this.r;
            if (i == 0 || v0 == i) {
                return;
            }
            this.r = v0;
            pm.z3(this, v0);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
