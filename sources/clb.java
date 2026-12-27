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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class clb extends pn9 implements ypd {
    public static final alb I3 = new alb();
    public static final blb J3 = new blb();
    public ValueAnimator A3;
    public boolean B3;
    public final go C3;
    public final go D3;
    public final RectF E3;
    public final RectF F3;
    public final RectF G3;
    public boolean H3;
    public float i3;
    public zkb[] j3;
    public final ukb k3;
    public final go l3;
    public Drawable m3;
    public Drawable n3;
    public Paint o3;
    public final Paint p3;
    public int q3;
    public int r3;
    public ege s3;
    public ege t3;
    public boolean u3;
    public boolean v3;
    public v69 w3;
    public int x3;
    public ege y3;
    public float z3;

    public clb(int i, bqd bqdVar, Context context) {
        super(context, bqdVar);
        this.i3 = 6.5f;
        this.j3 = null;
        c93 c93Var = c93.h;
        this.l3 = new go(360L, this, c93Var);
        Paint paint = new Paint(1);
        this.p3 = paint;
        this.x3 = -1;
        this.z3 = 0.0f;
        this.B3 = true;
        this.C3 = new go(350L, this, c93Var);
        this.D3 = new go(350L, this, c93Var);
        this.E3 = new RectF();
        this.F3 = new RectF();
        this.G3 = new RectF();
        setPadding(0, 0, an.M(2.0f), 0);
        ukb ukbVar = new ukb(this);
        this.k3 = ukbVar;
        setAdapter(ukbVar);
        vh6 vh6Var = new vh6();
        setLayoutManager(vh6Var);
        vh6Var.i1(0);
        setSelectorRadius(an.M(15.0f));
        setSelectorType(1);
        int i2 = fqd.c6;
        hrd.l(this, 20, i2, bqdVar);
        paint.setColor(fqd.u0(i2, this.r2));
        setWillNotDraw(false);
        setOnItemClickListener(new if9(this, (byte) 18));
        long currentTimeMillis = System.currentTimeMillis();
        I3.c(aee.w0, Integer.valueOf(i), new y54(this, currentTimeMillis, (byte) 1));
    }

    public static void J1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - an.M(1.0f);
        if (view instanceof ykb) {
            ykb ykbVar = (ykb) view;
            f = jl4.z(1.0f, ykbVar.I, 0.15f, 0.85f) * ykbVar.H;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (!(childAt instanceof ykb)) {
            return -childAt.getLeft();
        }
        return Math.max(0, getHeight() * (RecyclerView.U(childAt) - 1)) + this.q3 + (-childAt.getLeft());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCategoriesShownT(float f) {
        this.z3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ykb) {
                float s = an.s(f, (getChildCount() - 1) - RecyclerView.U(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((ykb) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean K1() {
        return gl6.e(8200);
    }

    public final void L1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        zkb[] zkbVarArr;
        this.j3 = new zkb[tL_messages_emojiGroups.groups.size()];
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            zkbVarArr = this.j3;
            if (i >= size) {
                break;
            }
            TLRPC.EmojiGroup emojiGroup = tL_messages_emojiGroups.groups.get(i);
            zkb zkbVar = new zkb();
            zkbVar.c = emojiGroup.icon_emoji_id;
            if (emojiGroup instanceof TLRPC.TL_emojiGroupPremium) {
                zkbVar.a = "premium";
            } else {
                zkbVar.a = TextUtils.concat((CharSequence[]) emojiGroup.emoticons.toArray(new String[0])).toString();
            }
            zkbVar.b = emojiGroup instanceof TLRPC.TL_emojiGroupGreeting;
            zkbVar.d = emojiGroup.title;
            zkbVarArr[i] = zkbVar;
            i++;
        }
        this.j3 = N1(zkbVarArr);
        this.k3.f();
        setCategoriesShownT(0.0f);
        S1(this.B3, System.currentTimeMillis() - j > 16);
    }

    public final /* synthetic */ void M1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void O1() {
        int M = (an.M(34.0f) * this.x3) + ((-getScrollToStartWidth()) - Math.max(0, this.r3));
        scrollBy(M, 0);
        post(new ubb((p34) this, M));
    }

    public final void P1() {
        C0(-getScrollToStartWidth(), 0, c93.h);
    }

    public void Q1(int i) {
        if (this.x3 < 0 && i >= 0) {
            this.D3.f(true, i);
        }
        this.x3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof ykb) {
                ((ykb) childAt).l(this.x3 == RecyclerView.U(childAt) - 1, true);
            }
        }
        invalidate();
    }

    public final void R1(zkb zkbVar) {
        int i;
        if (this.j3 != null) {
            i = 0;
            while (true) {
                zkb[] zkbVarArr = this.j3;
                if (i >= zkbVarArr.length) {
                    break;
                } else if (zkbVarArr[i] == zkbVar) {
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
        ofFloat.addUpdateListener(new gfa(this, (byte) 24));
        this.A3.addListener(new xbb(this, (byte) 3));
        this.A3.setInterpolator(c93.h);
        this.A3.setDuration((this.j3 == null ? 5 : r6.length) * 120);
        this.A3.start();
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            View H = H(motionEvent.getX(), motionEvent.getY());
            if (!(H instanceof ykb) || H.getAlpha() < 0.5f) {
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
                if (childAt instanceof ykb) {
                    i = Math.min(i, childAt.getLeft());
                    i2 = Math.max(i2, childAt.getRight());
                }
            }
            if (i < i2) {
                int z = (int) jl4.z(1.0f, this.z3, an.M(32.0f) + getWidth(), i);
                int z2 = (int) jl4.z(1.0f, this.z3, an.M(32.0f) + getWidth(), i2);
                canvas2 = canvas;
                canvas2.drawRect(z, 0.0f, z2, getHeight(), this.o3);
                if (z2 < getWidth() && (drawable2 = this.m3) != null) {
                    drawable2.setAlpha(q28.d4);
                    Drawable drawable3 = this.m3;
                    drawable3.setBounds(z2, 0, drawable3.getIntrinsicWidth() + z2, getHeight());
                    this.m3.draw(canvas2);
                }
                f = this.C3.f(false, this.x3 < 0 ? 1.0f : 0.0f);
                int i4 = this.x3;
                go goVar = this.D3;
                float f2 = i4 < 0 ? goVar.f(false, i4) : goVar.c;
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
                        an.Z1(f4, rectF, rectF2, rectF3);
                        canvas2.drawRoundRect(rectF3, an.M(15.0f), an.M(15.0f), paint);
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
        go goVar2 = this.D3;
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

    public zkb getSelectedCategory() {
        int i;
        zkb[] zkbVarArr = this.j3;
        if (zkbVarArr == null || (i = this.x3) < 0 || i >= zkbVarArr.length) {
            return null;
        }
        return zkbVarArr[i];
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        S1(this.B3, false);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        v69 v69Var = this.w3;
        if (v69Var != null) {
            v69Var.requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        boolean z;
        boolean z2;
        ege egeVar;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt instanceof ykb) {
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
            ege egeVar2 = this.s3;
            if (egeVar2 != null) {
                egeVar2.a(Integer.valueOf(z2 ? Math.max(0, getScrollToStartWidth() - (this.q3 - this.r3)) : 0));
            }
            invalidate();
        } else if (z3 && (egeVar = this.s3) != null) {
            egeVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.q3 - this.r3))));
        }
        if (this.v3 != z) {
            this.v3 = z;
            ege egeVar3 = this.t3;
            if (egeVar3 != null) {
                egeVar3.a(Boolean.valueOf(z));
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

    public void setOnCategoryClick(ege egeVar) {
        this.y3 = egeVar;
    }

    public void setOnScrollFully(ege egeVar) {
        this.t3 = egeVar;
    }

    public void setOnScrollIntoOccupiedWidth(ege egeVar) {
        this.s3 = egeVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.i3 = f;
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.p3.setColor(fqd.u0(fqd.c6, this.r2));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public zkb[] N1(zkb[] zkbVarArr) {
        return zkbVarArr;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
