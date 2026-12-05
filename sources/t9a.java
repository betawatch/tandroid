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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class t9a extends ScrollView implements evb {
    public final um E;
    public final LinearGradient F;
    public final Paint G;
    public final Matrix H;
    public boolean I;
    public int J;
    public float K;
    public final hvb a;
    public final m7 b;
    public final int c;
    public final s9a d;
    public final ArrayList e;
    public ch5 f;
    public boolean h;
    public fkc n;
    public int r;
    public final um s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public t9a(Context context, hvb hvbVar) {
        super(context);
        this.e = new ArrayList();
        j63 j63Var = j63.h;
        this.s = new um(this, 0L, 300L, j63Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.E = new um(this, 0L, 300L, j63Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.F = linearGradient2;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = hvbVar;
        setVerticalScrollBarEnabled(false);
        int w0 = lvb.w0(null, lvb.d6, false);
        this.r = w0;
        pl.w3(this, w0);
        s9a s9aVar = new s9a(this, context);
        this.d = s9aVar;
        addView(s9aVar, j0f.c(-2.0f, -1));
        m7 m7Var = new m7((byte) 6, context, this);
        this.b = m7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            m7Var.setRevealOnFocusHint(false);
        }
        m7Var.setTextSize(1, 16.0f);
        jwb.l(m7Var, 34, lvb.Oi, hvbVar);
        jwb.X(m7Var, lvb.G6, hvbVar);
        int i = lvb.Pi;
        jwb.l(m7Var, 30, i, hvbVar);
        jwb.l(m7Var, 36, i, hvbVar);
        m7Var.setCursorWidth(1.5f);
        m7Var.setInputType(m7Var.getInputType() | rt7.F2);
        m7Var.setSingleLine(true);
        m7Var.setBackgroundDrawable(null);
        m7Var.setVerticalScrollBarEnabled(false);
        m7Var.setHorizontalScrollBarEnabled(false);
        m7Var.setTextIsSelectable(false);
        m7Var.setPadding(0, 0, 0, 0);
        m7Var.setImeOptions(268435462);
        m7Var.setGravity((ag6.a0 ? 5 : 3) | 16);
        s9aVar.addView(m7Var);
        m7Var.setHintText(ag6.M0(2131745508, null));
        this.c = (int) m7Var.getPaint().measureText(ag6.M0(2131745508, null));
        m7Var.addTextChangedListener(new am6(this, (byte) 12));
    }

    public final void a(View view, HashSet hashSet, Runnable runnable) {
        if (this.e.contains(view)) {
            ch5 ch5Var = (ch5) view;
            if (!ch5Var.E) {
                ch5 ch5Var2 = this.f;
                if (ch5Var2 != null) {
                    ch5Var2.a();
                    this.f = null;
                }
                this.f = ch5Var;
                ch5Var.b();
                return;
            }
            this.f = null;
            s9a s9aVar = this.d;
            t9a t9aVar = (t9a) s9aVar.n;
            t9aVar.I = true;
            t9aVar.e.remove(ch5Var);
            ch5Var.setOnClickListener(null);
            s9aVar.c();
            s9aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            s9aVar.b = animatorSet;
            animatorSet.addListener(new ik8((Object) s9aVar, (Object) ch5Var, (byte) 15));
            ArrayList arrayList = s9aVar.h;
            arrayList.clear();
            arrayList.add(ch5Var);
            ArrayList arrayList2 = s9aVar.d;
            arrayList2.clear();
            s9aVar.e.clear();
            arrayList2.add(ch5Var);
            ArrayList arrayList3 = s9aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(ch5Var, (Property<ch5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ch5Var, (Property<ch5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ch5Var, (Property<ch5, Float>) View.ALPHA, 1.0f, 0.0f));
            s9aVar.requestLayout();
            hashSet.remove(Long.valueOf(ch5Var.getUid()));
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
        kh7 kh7Var;
        Object obj;
        ArrayList arrayList3 = arrayList;
        kh7 s1 = kh7.s1(nic.t0);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                break;
            }
            ch5 ch5Var = (ch5) arrayList2.get(i2);
            if (!hashSet.contains(Long.valueOf(ch5Var.getUid()))) {
                arrayList4.add(ch5Var);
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
                            kh7Var = s1;
                            if (tL_help_country.default_name.hashCode() == longValue) {
                                obj = tL_help_country;
                                break;
                            } else {
                                arrayList3 = arrayList;
                                s1 = kh7Var;
                            }
                        }
                    }
                    kh7Var = s1;
                    obj = X1;
                    if (obj != null) {
                        ch5 ch5Var2 = new ch5(getContext(), obj, null, true, this.a);
                        ch5Var2.setOnClickListener(new d05(this, hashSet, runnable, (byte) 20));
                        arrayList5.add(ch5Var2);
                    }
                } else {
                    if (((ch5) arrayList2.get(i3)).getUid() == longValue) {
                        kh7Var = s1;
                        break;
                    }
                    i3++;
                }
            }
            arrayList3 = arrayList;
            s1 = kh7Var;
        }
        if (!arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            s9a s9aVar = this.d;
            ArrayList arrayList6 = s9aVar.e;
            ArrayList arrayList7 = s9aVar.d;
            ArrayList arrayList8 = s9aVar.f;
            t9a t9aVar = (t9a) s9aVar.n;
            t9aVar.I = true;
            ArrayList arrayList9 = t9aVar.e;
            arrayList9.removeAll(arrayList4);
            arrayList9.addAll(arrayList5);
            ArrayList arrayList10 = s9aVar.h;
            arrayList10.clear();
            arrayList10.addAll(arrayList4);
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((ch5) arrayList4.get(i5)).setOnClickListener(null);
            }
            s9aVar.c();
            Object[] objArr = 0;
            if (z) {
                s9aVar.c = false;
                AnimatorSet animatorSet = new AnimatorSet();
                s9aVar.b = animatorSet;
                animatorSet.addListener(new r9a(s9aVar, arrayList4, objArr == true ? 1 : 0));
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
                    ch5 ch5Var3 = (ch5) arrayList4.get(i6);
                    arrayList6.add(ch5Var3);
                    arrayList8.add(ObjectAnimator.ofFloat(ch5Var3, (Property<ch5, Float>) property3, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(ch5Var3, (Property<ch5, Float>) property2, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(ch5Var3, (Property<ch5, Float>) property, 1.0f, 0.0f));
                    i6++;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    ch5 ch5Var4 = (ch5) arrayList5.get(i7);
                    arrayList7.add(ch5Var4);
                    arrayList8.add(ObjectAnimator.ofFloat(ch5Var4, (Property<ch5, Float>) property3, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(ch5Var4, (Property<ch5, Float>) property2, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(ch5Var4, (Property<ch5, Float>) property, 0.0f, 1.0f));
                }
                i = 0;
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    s9aVar.removeView((View) arrayList4.get(i8));
                }
                arrayList10.clear();
                s9aVar.b = null;
                i = 0;
                s9aVar.c = false;
                t9aVar.b.setAllowDrawCursor(true);
            }
            for (int i9 = i; i9 < arrayList5.size(); i9++) {
                s9aVar.addView((View) arrayList5.get(i9));
            }
            s9aVar.requestLayout();
        }
        this.b.setOnKeyListener(new q9a(this, hashSet, runnable));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float scrollY = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY, getWidth(), getHeight() + r0, rt7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float d = this.s.d(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (d * 255.0f));
        canvas.drawRect(0.0f, scrollY, getWidth(), pl.M(8.0f) + r0, paint);
        float d2 = this.E.d(canScrollVertically(1));
        Matrix matrix2 = this.H;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + r0) - pl.M(8.0f));
        this.F.setLocalMatrix(matrix2);
        Paint paint2 = this.G;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + r0) - pl.M(8.0f), getWidth(), getHeight() + r0, paint2);
        canvas.restore();
        canvas.restore();
    }

    public EditTextBoldCursor getEditText() {
        return this.b;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(150.0f), TLObject.FLAG_31));
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.I) {
            this.I = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = io9.v(20.0f, this.J, rect.top);
        rect.bottom = io9.v(50.0f, this.J, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.K = f;
        s9a s9aVar = this.d;
        if (s9aVar != null) {
            s9aVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(fkc fkcVar) {
        this.n = fkcVar;
    }

    public void setText(CharSequence charSequence) {
        this.h = true;
        this.b.setText(charSequence);
        this.h = false;
    }

    @Override // evb
    public final void updateColors() {
        try {
            int w0 = lvb.w0(null, lvb.d6, false);
            int i = this.r;
            if (i == 0 || w0 == i) {
                return;
            }
            this.r = w0;
            pl.w3(this, w0);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
