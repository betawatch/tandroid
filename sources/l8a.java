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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class l8a extends ScrollView implements otb {
    public final tm E;
    public final LinearGradient F;
    public final Paint G;
    public final Matrix H;
    public boolean I;
    public int J;
    public float K;
    public final rtb a;
    public final l7 b;
    public final int c;
    public final k8a d;
    public final ArrayList e;
    public tg5 f;
    public boolean h;
    public pic n;
    public int r;
    public final tm s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public l8a(Context context, rtb rtbVar) {
        super(context);
        this.e = new ArrayList();
        j63 j63Var = j63.h;
        this.s = new tm(this, 0L, 300L, j63Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.E = new tm(this, 0L, 300L, j63Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.F = linearGradient2;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = rtbVar;
        setVerticalScrollBarEnabled(false);
        int w0 = wtb.w0(null, wtb.d6, false);
        this.r = w0;
        ol.v3(this, w0);
        k8a k8aVar = new k8a(this, context);
        this.d = k8aVar;
        addView(k8aVar, sye.c(-2.0f, -1));
        l7 l7Var = new l7((byte) 6, context, this);
        this.b = l7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            l7Var.setRevealOnFocusHint(false);
        }
        l7Var.setTextSize(1, 16.0f);
        uub.l(l7Var, 34, wtb.Oi, rtbVar);
        uub.X(l7Var, wtb.G6, rtbVar);
        int i = wtb.Pi;
        uub.l(l7Var, 30, i, rtbVar);
        uub.l(l7Var, 36, i, rtbVar);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | ds7.F2);
        l7Var.setSingleLine(true);
        l7Var.setBackgroundDrawable(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setTextIsSelectable(false);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setImeOptions(268435462);
        l7Var.setGravity((of6.a0 ? 5 : 3) | 16);
        k8aVar.addView(l7Var);
        l7Var.setHintText(of6.M0(2131745551, null));
        this.c = (int) l7Var.getPaint().measureText(of6.M0(2131745551, null));
        l7Var.addTextChangedListener(new ol6(this, (byte) 12));
    }

    public final void a(View view, HashSet hashSet, Runnable runnable) {
        if (this.e.contains(view)) {
            tg5 tg5Var = (tg5) view;
            if (!tg5Var.E) {
                tg5 tg5Var2 = this.f;
                if (tg5Var2 != null) {
                    tg5Var2.a();
                    this.f = null;
                }
                this.f = tg5Var;
                tg5Var.b();
                return;
            }
            this.f = null;
            k8a k8aVar = this.d;
            l8a l8aVar = (l8a) k8aVar.n;
            l8aVar.I = true;
            l8aVar.e.remove(tg5Var);
            tg5Var.setOnClickListener(null);
            k8aVar.c();
            k8aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            k8aVar.b = animatorSet;
            animatorSet.addListener(new zi8((Object) k8aVar, (Object) tg5Var, (byte) 15));
            ArrayList arrayList = k8aVar.h;
            arrayList.clear();
            arrayList.add(tg5Var);
            ArrayList arrayList2 = k8aVar.d;
            arrayList2.clear();
            k8aVar.e.clear();
            arrayList2.add(tg5Var);
            ArrayList arrayList3 = k8aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(tg5Var, (Property<tg5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(tg5Var, (Property<tg5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(tg5Var, (Property<tg5, Float>) View.ALPHA, 1.0f, 0.0f));
            k8aVar.requestLayout();
            hashSet.remove(Long.valueOf(tg5Var.getUid()));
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
        yg7 yg7Var;
        Object obj;
        ArrayList arrayList3 = arrayList;
        yg7 s1 = yg7.s1(xgc.t0);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                break;
            }
            tg5 tg5Var = (tg5) arrayList2.get(i2);
            if (!hashSet.contains(Long.valueOf(tg5Var.getUid()))) {
                arrayList4.add(tg5Var);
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
                            yg7Var = s1;
                            if (tL_help_country.default_name.hashCode() == longValue) {
                                obj = tL_help_country;
                                break;
                            } else {
                                arrayList3 = arrayList;
                                s1 = yg7Var;
                            }
                        }
                    }
                    yg7Var = s1;
                    obj = X1;
                    if (obj != null) {
                        tg5 tg5Var2 = new tg5(getContext(), obj, null, true, this.a);
                        tg5Var2.setOnClickListener(new tz4(this, hashSet, runnable, (byte) 20));
                        arrayList5.add(tg5Var2);
                    }
                } else {
                    if (((tg5) arrayList2.get(i3)).getUid() == longValue) {
                        yg7Var = s1;
                        break;
                    }
                    i3++;
                }
            }
            arrayList3 = arrayList;
            s1 = yg7Var;
        }
        if (!arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            k8a k8aVar = this.d;
            ArrayList arrayList6 = k8aVar.e;
            ArrayList arrayList7 = k8aVar.d;
            ArrayList arrayList8 = k8aVar.f;
            l8a l8aVar = (l8a) k8aVar.n;
            l8aVar.I = true;
            ArrayList arrayList9 = l8aVar.e;
            arrayList9.removeAll(arrayList4);
            arrayList9.addAll(arrayList5);
            ArrayList arrayList10 = k8aVar.h;
            arrayList10.clear();
            arrayList10.addAll(arrayList4);
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((tg5) arrayList4.get(i5)).setOnClickListener(null);
            }
            k8aVar.c();
            Object[] objArr = 0;
            if (z) {
                k8aVar.c = false;
                AnimatorSet animatorSet = new AnimatorSet();
                k8aVar.b = animatorSet;
                animatorSet.addListener(new j8a(k8aVar, arrayList4, objArr == true ? 1 : 0));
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
                    tg5 tg5Var3 = (tg5) arrayList4.get(i6);
                    arrayList6.add(tg5Var3);
                    arrayList8.add(ObjectAnimator.ofFloat(tg5Var3, (Property<tg5, Float>) property3, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(tg5Var3, (Property<tg5, Float>) property2, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(tg5Var3, (Property<tg5, Float>) property, 1.0f, 0.0f));
                    i6++;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    tg5 tg5Var4 = (tg5) arrayList5.get(i7);
                    arrayList7.add(tg5Var4);
                    arrayList8.add(ObjectAnimator.ofFloat(tg5Var4, (Property<tg5, Float>) property3, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(tg5Var4, (Property<tg5, Float>) property2, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(tg5Var4, (Property<tg5, Float>) property, 0.0f, 1.0f));
                }
                i = 0;
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    k8aVar.removeView((View) arrayList4.get(i8));
                }
                arrayList10.clear();
                k8aVar.b = null;
                i = 0;
                k8aVar.c = false;
                l8aVar.b.setAllowDrawCursor(true);
            }
            for (int i9 = i; i9 < arrayList5.size(); i9++) {
                k8aVar.addView((View) arrayList5.get(i9));
            }
            k8aVar.requestLayout();
        }
        this.b.setOnKeyListener(new i8a(this, hashSet, runnable));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float scrollY = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY, getWidth(), getHeight() + r0, ds7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float d = this.s.d(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (d * 255.0f));
        canvas.drawRect(0.0f, scrollY, getWidth(), ol.M(8.0f) + r0, paint);
        float d2 = this.E.d(canScrollVertically(1));
        Matrix matrix2 = this.H;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + r0) - ol.M(8.0f));
        this.F.setLocalMatrix(matrix2);
        Paint paint2 = this.G;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + r0) - ol.M(8.0f), getWidth(), getHeight() + r0, paint2);
        canvas.restore();
        canvas.restore();
    }

    public EditTextBoldCursor getEditText() {
        return this.b;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(150.0f), TLObject.FLAG_31));
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.I) {
            this.I = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = cn9.w(20.0f, this.J, rect.top);
        rect.bottom = cn9.w(50.0f, this.J, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.K = f;
        k8a k8aVar = this.d;
        if (k8aVar != null) {
            k8aVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(pic picVar) {
        this.n = picVar;
    }

    public void setText(CharSequence charSequence) {
        this.h = true;
        this.b.setText(charSequence);
        this.h = false;
    }

    @Override // otb
    public final void updateColors() {
        try {
            int w0 = wtb.w0(null, wtb.d6, false);
            int i = this.r;
            if (i == 0 || w0 == i) {
                return;
            }
            this.r = w0;
            ol.v3(this, w0);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
