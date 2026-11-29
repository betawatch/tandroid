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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class t5a extends ScrollView implements tqb {
    public final mn E;
    public final LinearGradient F;
    public final Paint G;
    public final Matrix H;
    public boolean I;
    public int J;
    public float K;
    public final wqb a;
    public final l7 b;
    public final int c;
    public final s5a d;
    public final ArrayList e;
    public te5 f;
    public boolean h;
    public rfc n;
    public int r;
    public final mn s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public t5a(Context context, wqb wqbVar) {
        super(context);
        this.e = new ArrayList();
        r53 r53Var = r53.h;
        this.s = new mn(this, 0L, 300L, r53Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.E = new mn(this, 0L, 300L, r53Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.F = linearGradient2;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = wqbVar;
        setVerticalScrollBarEnabled(false);
        int w0 = brb.w0(null, brb.d6, false);
        this.r = w0;
        hm.u3(this, w0);
        s5a s5aVar = new s5a(this, context);
        this.d = s5aVar;
        addView(s5aVar, dve.c(-2.0f, -1));
        l7 l7Var = new l7((byte) 6, context, this);
        this.b = l7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            l7Var.setRevealOnFocusHint(false);
        }
        l7Var.setTextSize(1, 16.0f);
        asb.l(l7Var, 34, brb.Oi, wqbVar);
        asb.X(l7Var, brb.G6, wqbVar);
        int i = brb.Pi;
        asb.l(l7Var, 30, i, wqbVar);
        asb.l(l7Var, 36, i, wqbVar);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | op7.F2);
        l7Var.setSingleLine(true);
        l7Var.setBackgroundDrawable(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setTextIsSelectable(false);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setImeOptions(268435462);
        l7Var.setGravity((nd6.a0 ? 5 : 3) | 16);
        s5aVar.addView(l7Var);
        l7Var.setHintText(nd6.M0(2131745532, null));
        this.c = (int) l7Var.getPaint().measureText(nd6.M0(2131745532, null));
        l7Var.addTextChangedListener(new ti6(this, (byte) 13));
    }

    public final void a(View view, HashSet hashSet, Runnable runnable) {
        if (this.e.contains(view)) {
            te5 te5Var = (te5) view;
            if (!te5Var.E) {
                te5 te5Var2 = this.f;
                if (te5Var2 != null) {
                    te5Var2.a();
                    this.f = null;
                }
                this.f = te5Var;
                te5Var.b();
                return;
            }
            this.f = null;
            s5a s5aVar = this.d;
            t5a t5aVar = (t5a) s5aVar.n;
            t5aVar.I = true;
            t5aVar.e.remove(te5Var);
            te5Var.setOnClickListener(null);
            s5aVar.c();
            s5aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            s5aVar.b = animatorSet;
            animatorSet.addListener(new gg8((Object) s5aVar, (Object) te5Var, (byte) 15));
            ArrayList arrayList = s5aVar.h;
            arrayList.clear();
            arrayList.add(te5Var);
            ArrayList arrayList2 = s5aVar.d;
            arrayList2.clear();
            s5aVar.e.clear();
            arrayList2.add(te5Var);
            ArrayList arrayList3 = s5aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(te5Var, (Property<te5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(te5Var, (Property<te5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(te5Var, (Property<te5, Float>) View.ALPHA, 1.0f, 0.0f));
            s5aVar.requestLayout();
            hashSet.remove(Long.valueOf(te5Var.getUid()));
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
        ye7 ye7Var;
        Object obj;
        ArrayList arrayList3 = arrayList;
        ye7 t1 = ye7.t1(aec.t0);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                break;
            }
            te5 te5Var = (te5) arrayList2.get(i2);
            if (!hashSet.contains(Long.valueOf(te5Var.getUid()))) {
                arrayList4.add(te5Var);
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
                    Object Y1 = longValue >= 0 ? t1.Y1(l) : t1.N0(Long.valueOf(-longValue));
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            TLRPC.TL_help_country tL_help_country = (TLRPC.TL_help_country) obj2;
                            ye7Var = t1;
                            if (tL_help_country.default_name.hashCode() == longValue) {
                                obj = tL_help_country;
                                break;
                            } else {
                                arrayList3 = arrayList;
                                t1 = ye7Var;
                            }
                        }
                    }
                    ye7Var = t1;
                    obj = Y1;
                    if (obj != null) {
                        te5 te5Var2 = new te5(getContext(), obj, null, true, this.a);
                        te5Var2.setOnClickListener(new ey4(this, hashSet, runnable, (byte) 20));
                        arrayList5.add(te5Var2);
                    }
                } else {
                    if (((te5) arrayList2.get(i3)).getUid() == longValue) {
                        ye7Var = t1;
                        break;
                    }
                    i3++;
                }
            }
            arrayList3 = arrayList;
            t1 = ye7Var;
        }
        if (!arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            s5a s5aVar = this.d;
            ArrayList arrayList6 = s5aVar.e;
            ArrayList arrayList7 = s5aVar.d;
            ArrayList arrayList8 = s5aVar.f;
            t5a t5aVar = (t5a) s5aVar.n;
            t5aVar.I = true;
            ArrayList arrayList9 = t5aVar.e;
            arrayList9.removeAll(arrayList4);
            arrayList9.addAll(arrayList5);
            ArrayList arrayList10 = s5aVar.h;
            arrayList10.clear();
            arrayList10.addAll(arrayList4);
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((te5) arrayList4.get(i5)).setOnClickListener(null);
            }
            s5aVar.c();
            Object[] objArr = 0;
            if (z) {
                s5aVar.c = false;
                AnimatorSet animatorSet = new AnimatorSet();
                s5aVar.b = animatorSet;
                animatorSet.addListener(new r5a(s5aVar, arrayList4, objArr == true ? 1 : 0));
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
                    te5 te5Var3 = (te5) arrayList4.get(i6);
                    arrayList6.add(te5Var3);
                    arrayList8.add(ObjectAnimator.ofFloat(te5Var3, (Property<te5, Float>) property3, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(te5Var3, (Property<te5, Float>) property2, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(te5Var3, (Property<te5, Float>) property, 1.0f, 0.0f));
                    i6++;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    te5 te5Var4 = (te5) arrayList5.get(i7);
                    arrayList7.add(te5Var4);
                    arrayList8.add(ObjectAnimator.ofFloat(te5Var4, (Property<te5, Float>) property3, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(te5Var4, (Property<te5, Float>) property2, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(te5Var4, (Property<te5, Float>) property, 0.0f, 1.0f));
                }
                i = 0;
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    s5aVar.removeView((View) arrayList4.get(i8));
                }
                arrayList10.clear();
                s5aVar.b = null;
                i = 0;
                s5aVar.c = false;
                t5aVar.b.setAllowDrawCursor(true);
            }
            for (int i9 = i; i9 < arrayList5.size(); i9++) {
                s5aVar.addView((View) arrayList5.get(i9));
            }
            s5aVar.requestLayout();
        }
        this.b.setOnKeyListener(new q5a(this, hashSet, runnable));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float scrollY = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY, getWidth(), getHeight() + r0, op7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float d = this.s.d(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (d * 255.0f));
        canvas.drawRect(0.0f, scrollY, getWidth(), hm.L(8.0f) + r0, paint);
        float d2 = this.E.d(canScrollVertically(1));
        Matrix matrix2 = this.H;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + r0) - hm.L(8.0f));
        this.F.setLocalMatrix(matrix2);
        Paint paint2 = this.G;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + r0) - hm.L(8.0f), getWidth(), getHeight() + r0, paint2);
        canvas.restore();
        canvas.restore();
    }

    public EditTextBoldCursor getEditText() {
        return this.b;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(150.0f), TLObject.FLAG_31));
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.I) {
            this.I = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = mk9.w(20.0f, this.J, rect.top);
        rect.bottom = mk9.w(50.0f, this.J, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.K = f;
        s5a s5aVar = this.d;
        if (s5aVar != null) {
            s5aVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(rfc rfcVar) {
        this.n = rfcVar;
    }

    public void setText(CharSequence charSequence) {
        this.h = true;
        this.b.setText(charSequence);
        this.h = false;
    }

    @Override // tqb
    public final void updateColors() {
        try {
            int w0 = brb.w0(null, brb.d6, false);
            int i = this.r;
            if (i == 0 || w0 == i) {
                return;
            }
            this.r = w0;
            hm.u3(this, w0);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
