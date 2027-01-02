// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class l0b extends a89 implements xue {
    public static final k0b I3 = new k0b(0);
    public static final k0b J3 = new k0b(1);
    public ValueAnimator A3;
    public boolean B3;
    public final un C3;
    public final un D3;
    public final RectF E3;
    public final RectF F3;
    public final RectF G3;
    public boolean H3;
    public float i3;
    public j0b[] j3;
    public final e0b k3;
    public final un l3;
    public Drawable m3;
    public Drawable n3;
    public Paint o3;
    public final Paint p3;
    public int q3;
    public int r3;
    public xjf s3;
    public xjf t3;
    public boolean u3;
    public boolean v3;
    public zf8 w3;
    public int x3;
    public xjf y3;
    public float z3;

    public l0b(int i, ave aveVar, Context context) {
        super(context, aveVar);
        this.i3 = 6.5f;
        this.j3 = null;
        q33 q33Var = q33.h;
        this.l3 = new un(360L, this, q33Var);
        Paint paint = new Paint(1);
        this.p3 = paint;
        this.x3 = -1;
        this.z3 = 0.0f;
        this.B3 = true;
        this.C3 = new un(350L, this, q33Var);
        this.D3 = new un(350L, this, q33Var);
        this.E3 = new RectF();
        this.F3 = new RectF();
        this.G3 = new RectF();
        setPadding(0, 0, pm.M(2.0f), 0);
        e0b e0bVar = new e0b(this);
        this.k3 = e0bVar;
        setAdapter(e0bVar);
        h66 h66Var = new h66();
        setLayoutManager(h66Var);
        h66Var.i1(0);
        setSelectorRadius(pm.M(15.0f));
        setSelectorType(1);
        int i2 = eve.c6;
        fwe.l(this, 20, i2, aveVar);
        paint.setColor(eve.u0(i2, this.r2));
        setWillNotDraw(false);
        setOnItemClickListener(new k09(this, (byte) 18));
        long currentTimeMillis = System.currentTimeMillis();
        I3.c(yhf.w0, Integer.valueOf(i), new mz3(this, currentTimeMillis, (byte) 1));
    }

    public static void J1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - pm.M(1.0f);
        if (view instanceof i0b) {
            i0b i0bVar = (i0b) view;
            f = vd4.A(1.0f, i0bVar.I, 0.15f, 0.85f) * i0bVar.H;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (!(childAt instanceof i0b)) {
            return -childAt.getLeft();
        }
        return Math.max(0, getHeight() * (RecyclerView.U(childAt) - 1)) + this.q3 + (-childAt.getLeft());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCategoriesShownT(float f) {
        this.z3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof i0b) {
                float s = pm.s(f, (getChildCount() - 1) - RecyclerView.U(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((i0b) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean K1() {
        return a3i.e(8200);
    }

    public final void L1(umd umdVar, long j) {
        j0b[] j0bVarArr;
        this.j3 = new j0b[umdVar.groups.size()];
        int i = 0;
        while (true) {
            int size = umdVar.groups.size();
            j0bVarArr = this.j3;
            if (i >= size) {
                break;
            }
            mtb mtbVar = umdVar.groups.get(i);
            j0b j0bVar = new j0b();
            j0bVar.c = mtbVar.icon_emoji_id;
            if (mtbVar instanceof ptb) {
                j0bVar.a = "premium";
            } else {
                j0bVar.a = TextUtils.concat((CharSequence[]) mtbVar.emoticons.toArray(new String[0])).toString();
            }
            j0bVar.b = mtbVar instanceof otb;
            j0bVar.d = mtbVar.title;
            j0bVarArr[i] = j0bVar;
            i++;
        }
        this.j3 = N1(j0bVarArr);
        this.k3.f();
        setCategoriesShownT(0.0f);
        S1(this.B3, System.currentTimeMillis() - j > 16);
    }

    public final /* synthetic */ void M1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void O1() {
        int M = (pm.M(34.0f) * this.x3) + ((-getScrollToStartWidth()) - Math.max(0, this.r3));
        scrollBy(M, 0);
        post(new kqa((kx3) this, M));
    }

    public final void P1() {
        C0(-getScrollToStartWidth(), 0, q33.h);
    }

    public void Q1(int i) {
        if (this.x3 < 0 && i >= 0) {
            this.D3.f(true, i);
        }
        this.x3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof i0b) {
                ((i0b) childAt).l(this.x3 == RecyclerView.U(childAt) - 1, true);
            }
        }
        invalidate();
    }

    public final void R1(j0b j0bVar) {
        int i;
        if (this.j3 != null) {
            i = 0;
            while (true) {
                j0b[] j0bVarArr = this.j3;
                if (i >= j0bVarArr.length) {
                    break;
                } else if (j0bVarArr[i] == j0bVar) {
                    break;
                } else {
                    i++;
                }
            }
            Q1(i);
        }
        i = -1;
        Q1(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void S1(boolean z, boolean z2) {
        this.B3 = z;
        ?? r5 = z;
        if (this.j3 == null) {
            r5 = 0;
        }
        if (this.z3 == ((float) r5)) {
            return;
        }
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.A3 = null;
        }
        if (!z2) {
            setCategoriesShownT(r5 != 0 ? 1.0f : 0.0f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z3, r5 != 0 ? 1.0f : 0.0f);
        this.A3 = ofFloat;
        ofFloat.addUpdateListener(new vx9(this, (byte) 24));
        this.A3.addListener(new qna(this, (byte) 4));
        this.A3.setInterpolator(q33.h);
        this.A3.setDuration((this.j3 == null ? 5 : r6.length) * 120);
        this.A3.start();
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            View H = H(motionEvent.getX(), motionEvent.getY());
            if (!(H instanceof i0b) || H.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x008f  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        float f;
        Drawable drawable;
        Drawable drawable2;
        if (this.o3 != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = TLObject.FLAG_31;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt instanceof i0b) {
                    i = Math.min(i, childAt.getLeft());
                    i2 = Math.max(i2, childAt.getRight());
                }
            }
            if (i < i2) {
                int A = (int) vd4.A(1.0f, this.z3, pm.M(32.0f) + getWidth(), i);
                int A2 = (int) vd4.A(1.0f, this.z3, pm.M(32.0f) + getWidth(), i2);
                canvas2 = canvas;
                canvas2.drawRect(A, 0.0f, A2, getHeight(), this.o3);
                if (A2 < getWidth() && (drawable2 = this.m3) != null) {
                    drawable2.setAlpha(jq7.d4);
                    Drawable drawable3 = this.m3;
                    drawable3.setBounds(A2, 0, drawable3.getIntrinsicWidth() + A2, getHeight());
                    this.m3.draw(canvas2);
                }
                f = this.C3.f(false, this.x3 < 0 ? 1.0f : 0.0f);
                int i4 = this.x3;
                un unVar = this.D3;
                float f2 = i4 < 0 ? unVar.f(false, i4) : unVar.c;
                if (f > 0.0f) {
                    float f3 = f2 + 1.0f;
                    double d = f3;
                    int max = Math.max(1, (int) Math.floor(d));
                    int max2 = Math.max(1, (int) Math.ceil(d));
                    View view = null;
                    View view2 = null;
                    for (int i5 = 0; i5 < getChildCount(); i5++) {
                        View childAt2 = getChildAt(i5);
                        int U = RecyclerView.U(childAt2);
                        if (U == max) {
                            view = childAt2;
                        }
                        if (U == max2) {
                            view2 = childAt2;
                        }
                        if (view != null && view2 != null) {
                            break;
                        }
                    }
                    Paint paint = this.p3;
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * f));
                    if (view != null && view2 != null) {
                        float f4 = max == max2 ? 0.5f : (f3 - max) / (max2 - max);
                        RectF rectF = this.E3;
                        J1(view, rectF);
                        RectF rectF2 = this.F3;
                        J1(view2, rectF2);
                        RectF rectF3 = this.G3;
                        pm.Z1(f4, rectF, rectF2, rectF3);
                        canvas2.drawRoundRect(rectF3, pm.M(15.0f), pm.M(15.0f), paint);
                    }
                    paint.setAlpha(alpha);
                }
                super.draw(canvas2);
                drawable = this.m3;
                if (drawable == null) {
                    drawable.setAlpha((int) (this.l3.f(false, (canScrollHorizontally(-1) && this.v3) ? 1.0f : 0.0f) * 255.0f * this.z3));
                    if (this.m3.getAlpha() > 0) {
                        Drawable drawable4 = this.m3;
                        drawable4.setBounds(0, 0, drawable4.getIntrinsicWidth(), getHeight());
                        this.m3.draw(canvas2);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        f = this.C3.f(false, this.x3 < 0 ? 1.0f : 0.0f);
        int i42 = this.x3;
        un unVar2 = this.D3;
        if (i42 < 0) {
        }
        if (f > 0.0f) {
        }
        super.draw(canvas2);
        drawable = this.m3;
        if (drawable == null) {
        }
    }

    public int getCategoryIndex() {
        return this.x3;
    }

    public j0b getSelectedCategory() {
        int i;
        j0b[] j0bVarArr = this.j3;
        if (j0bVarArr == null || (i = this.x3) < 0 || i >= j0bVarArr.length) {
            return null;
        }
        return j0bVarArr[i];
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        S1(this.B3, false);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        zf8 zf8Var = this.w3;
        if (zf8Var != null) {
            zf8Var.requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        boolean z;
        boolean z2;
        xjf xjfVar;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt instanceof i0b) {
                z = true;
            } else {
                z2 = childAt.getRight() <= this.r3;
                z = false;
            }
        } else {
            z = false;
            z2 = false;
        }
        boolean z3 = this.u3;
        if (z3 != z2) {
            this.u3 = z2;
            xjf xjfVar2 = this.s3;
            if (xjfVar2 != null) {
                xjfVar2.a(Integer.valueOf(z2 ? Math.max(0, getScrollToStartWidth() - (this.q3 - this.r3)) : 0));
            }
            invalidate();
        } else if (z3 && (xjfVar = this.s3) != null) {
            xjfVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.q3 - this.r3))));
        }
        if (this.v3 != z) {
            this.v3 = z;
            xjf xjfVar3 = this.t3;
            if (xjfVar3 != null) {
                xjfVar3.a(Boolean.valueOf(z));
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Paint paint = this.o3;
        if (paint == null) {
            paint = new Paint(1);
            this.o3 = paint;
        }
        paint.setColor(i);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.gradient_right).mutate();
        this.m3 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.gradient_left).mutate();
        this.n3 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(i, mode));
    }

    public void setDontOccupyWidth(int i) {
        this.r3 = i;
    }

    public void setOnCategoryClick(xjf xjfVar) {
        this.y3 = xjfVar;
    }

    public void setOnScrollFully(xjf xjfVar) {
        this.t3 = xjfVar;
    }

    public void setOnScrollIntoOccupiedWidth(xjf xjfVar) {
        this.s3 = xjfVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.i3 = f;
    }

    @Override // xue
    public final void updateColors() {
        try {
            this.p3.setColor(eve.u0(eve.c6, this.r2));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public j0b[] N1(j0b[] j0bVarArr) {
        return j0bVarArr;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
