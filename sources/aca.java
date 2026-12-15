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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class aca extends ScrollView implements xxb {
    public final gn E;
    public final LinearGradient F;
    public final Paint G;
    public final Matrix H;
    public boolean I;
    public int J;
    public float K;
    public final ayb a;
    public final n7 b;
    public final int c;
    public final zba d;
    public final ArrayList e;
    public jj5 f;
    public boolean h;
    public zmc n;
    public int r;
    public final gn s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public aca(Context context, ayb aybVar) {
        super(context);
        this.e = new ArrayList();
        f73 f73Var = f73.h;
        this.s = new gn(this, 0L, 300L, f73Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.E = new gn(this, 0L, 300L, f73Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.F = linearGradient2;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = aybVar;
        setVerticalScrollBarEnabled(false);
        int v0 = eyb.v0(null, eyb.X5, false);
        this.r = v0;
        bm.x3(this, v0);
        zba zbaVar = new zba(this, context);
        this.d = zbaVar;
        addView(zbaVar, j3f.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 6, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        gzb.l(n7Var, 34, eyb.Gi, aybVar);
        gzb.X(n7Var, eyb.A6, aybVar);
        int i = eyb.Hi;
        gzb.l(n7Var, 30, i, aybVar);
        gzb.l(n7Var, 36, i, aybVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | sv7.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        n7Var.setGravity((ii6.a0 ? 5 : 3) | 16);
        zbaVar.addView(n7Var);
        n7Var.setHintText(ii6.M0(2131745476, null));
        this.c = (int) n7Var.getPaint().measureText(ii6.M0(2131745476, null));
        n7Var.addTextChangedListener(new qm6(this, (byte) 14));
    }

    public final void a(View view, HashSet hashSet, Runnable runnable) {
        if (this.e.contains(view)) {
            jj5 jj5Var = (jj5) view;
            if (!jj5Var.E) {
                jj5 jj5Var2 = this.f;
                if (jj5Var2 != null) {
                    jj5Var2.a();
                    this.f = null;
                }
                this.f = jj5Var;
                jj5Var.b();
                return;
            }
            this.f = null;
            zba zbaVar = this.d;
            aca acaVar = (aca) zbaVar.n;
            acaVar.I = true;
            acaVar.e.remove(jj5Var);
            jj5Var.setOnClickListener(null);
            zbaVar.c();
            zbaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            zbaVar.b = animatorSet;
            animatorSet.addListener(new a98((Object) zbaVar, (Object) jj5Var, (byte) 17));
            ArrayList arrayList = zbaVar.h;
            arrayList.clear();
            arrayList.add(jj5Var);
            ArrayList arrayList2 = zbaVar.d;
            arrayList2.clear();
            zbaVar.e.clear();
            arrayList2.add(jj5Var);
            ArrayList arrayList3 = zbaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(jj5Var, (Property<jj5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(jj5Var, (Property<jj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(jj5Var, (Property<jj5, Float>) View.ALPHA, 1.0f, 0.0f));
            zbaVar.requestLayout();
            hashSet.remove(Long.valueOf(jj5Var.getUid()));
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
        mj7 mj7Var;
        Object obj;
        ArrayList arrayList3 = arrayList;
        mj7 s1 = mj7.s1(glc.t0);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                break;
            }
            jj5 jj5Var = (jj5) arrayList2.get(i2);
            if (!hashSet.contains(Long.valueOf(jj5Var.getUid()))) {
                arrayList4.add(jj5Var);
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
                            mj7Var = s1;
                            if (tL_help_country.default_name.hashCode() == longValue) {
                                obj = tL_help_country;
                                break;
                            } else {
                                arrayList3 = arrayList;
                                s1 = mj7Var;
                            }
                        }
                    }
                    mj7Var = s1;
                    obj = X1;
                    if (obj != null) {
                        jj5 jj5Var2 = new jj5(getContext(), obj, null, true, this.a);
                        jj5Var2.setOnClickListener(new ux4(this, hashSet, runnable, (byte) 21));
                        arrayList5.add(jj5Var2);
                    }
                } else {
                    if (((jj5) arrayList2.get(i3)).getUid() == longValue) {
                        mj7Var = s1;
                        break;
                    }
                    i3++;
                }
            }
            arrayList3 = arrayList;
            s1 = mj7Var;
        }
        if (!arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            zba zbaVar = this.d;
            ArrayList arrayList6 = zbaVar.e;
            ArrayList arrayList7 = zbaVar.d;
            ArrayList arrayList8 = zbaVar.f;
            aca acaVar = (aca) zbaVar.n;
            acaVar.I = true;
            ArrayList arrayList9 = acaVar.e;
            arrayList9.removeAll(arrayList4);
            arrayList9.addAll(arrayList5);
            ArrayList arrayList10 = zbaVar.h;
            arrayList10.clear();
            arrayList10.addAll(arrayList4);
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((jj5) arrayList4.get(i5)).setOnClickListener(null);
            }
            zbaVar.c();
            Object[] objArr = 0;
            if (z) {
                zbaVar.c = false;
                AnimatorSet animatorSet = new AnimatorSet();
                zbaVar.b = animatorSet;
                animatorSet.addListener(new yba(zbaVar, arrayList4, objArr == true ? 1 : 0));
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
                    jj5 jj5Var3 = (jj5) arrayList4.get(i6);
                    arrayList6.add(jj5Var3);
                    arrayList8.add(ObjectAnimator.ofFloat(jj5Var3, (Property<jj5, Float>) property3, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(jj5Var3, (Property<jj5, Float>) property2, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(jj5Var3, (Property<jj5, Float>) property, 1.0f, 0.0f));
                    i6++;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    jj5 jj5Var4 = (jj5) arrayList5.get(i7);
                    arrayList7.add(jj5Var4);
                    arrayList8.add(ObjectAnimator.ofFloat(jj5Var4, (Property<jj5, Float>) property3, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(jj5Var4, (Property<jj5, Float>) property2, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(jj5Var4, (Property<jj5, Float>) property, 0.0f, 1.0f));
                }
                i = 0;
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    zbaVar.removeView((View) arrayList4.get(i8));
                }
                arrayList10.clear();
                zbaVar.b = null;
                i = 0;
                zbaVar.c = false;
                acaVar.b.setAllowDrawCursor(true);
            }
            for (int i9 = i; i9 < arrayList5.size(); i9++) {
                zbaVar.addView((View) arrayList5.get(i9));
            }
            zbaVar.requestLayout();
        }
        this.b.setOnKeyListener(new xba(this, hashSet, runnable));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float scrollY = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY, getWidth(), getHeight() + r0, sv7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float d = this.s.d(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (d * 255.0f));
        canvas.drawRect(0.0f, scrollY, getWidth(), bm.M(8.0f) + r0, paint);
        float d2 = this.E.d(canScrollVertically(1));
        Matrix matrix2 = this.H;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + r0) - bm.M(8.0f));
        this.F.setLocalMatrix(matrix2);
        Paint paint2 = this.G;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + r0) - bm.M(8.0f), getWidth(), getHeight() + r0, paint2);
        canvas.restore();
        canvas.restore();
    }

    public EditTextBoldCursor getEditText() {
        return this.b;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(150.0f), TLObject.FLAG_31));
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.I) {
            this.I = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = qs9.v(20.0f, this.J, rect.top);
        rect.bottom = qs9.v(50.0f, this.J, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.K = f;
        zba zbaVar = this.d;
        if (zbaVar != null) {
            zbaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(zmc zmcVar) {
        this.n = zmcVar;
    }

    public void setText(CharSequence charSequence) {
        this.h = true;
        this.b.setText(charSequence);
        this.h = false;
    }

    @Override // xxb
    public final void updateColors() {
        try {
            int v0 = eyb.v0(null, eyb.X5, false);
            int i = this.r;
            if (i == 0 || v0 == i) {
                return;
            }
            this.r = v0;
            bm.x3(this, v0);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
