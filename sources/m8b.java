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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class m8b extends lc9 implements otb {
    public static final k8b F3 = new k8b();
    public static final l8b G3 = new l8b();
    public final tm A3;
    public final RectF B3;
    public final RectF C3;
    public final RectF D3;
    public boolean E3;
    public float f3;
    public j8b[] g3;
    public final e8b h3;
    public final tm i3;
    public Drawable j3;
    public Drawable k3;
    public Paint l3;
    public final Paint m3;
    public int n3;
    public int o3;
    public pic p3;
    public pic q3;
    public boolean r3;
    public boolean s3;
    public xv8 t3;
    public int u3;
    public pic v3;
    public float w3;
    public ValueAnimator x3;
    public boolean y3;
    public final tm z3;

    public m8b(int i, rtb rtbVar, Context context) {
        super(context, rtbVar);
        this.f3 = 6.5f;
        this.g3 = null;
        j63 j63Var = j63.h;
        this.i3 = new tm(360L, this, j63Var);
        Paint paint = new Paint(1);
        this.m3 = paint;
        this.u3 = -1;
        this.w3 = 0.0f;
        this.y3 = true;
        this.z3 = new tm(350L, this, j63Var);
        this.A3 = new tm(350L, this, j63Var);
        this.B3 = new RectF();
        this.C3 = new RectF();
        this.D3 = new RectF();
        setPadding(0, 0, ol.M(2.0f), 0);
        e8b e8bVar = new e8b(this);
        this.h3 = e8bVar;
        setAdapter(e8bVar);
        u86 u86Var = new u86();
        setLayoutManager(u86Var);
        u86Var.i1(0);
        setSelectorRadius(ol.M(15.0f));
        setSelectorType(1);
        int i2 = wtb.i6;
        uub.l(this, 20, i2, rtbVar);
        paint.setColor(wtb.v0(i2, this.o2));
        setWillNotDraw(false);
        setOnItemClickListener(new c99(this, (byte) 16));
        long currentTimeMillis = System.currentTimeMillis();
        F3.c(xgc.t0, Integer.valueOf(i), new f14(this, currentTimeMillis, (byte) 1));
    }

    public static void H1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - ol.M(1.0f);
        if (view instanceof i8b) {
            i8b i8bVar = (i8b) view;
            f = ig4.A(1.0f, i8bVar.F, 0.15f, 0.85f) * i8bVar.E;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (!(childAt instanceof i8b)) {
            return -childAt.getLeft();
        }
        return Math.max(0, getHeight() * (RecyclerView.S(childAt) - 1)) + this.n3 + (-childAt.getLeft());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCategoriesShownT(float f) {
        this.w3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof i8b) {
                float s = ol.s(f, (getChildCount() - 1) - RecyclerView.S(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((i8b) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean I1() {
        return fc6.e(8200);
    }

    public final void J1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        j8b[] j8bVarArr;
        this.g3 = new j8b[tL_messages_emojiGroups.groups.size()];
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            j8bVarArr = this.g3;
            if (i >= size) {
                break;
            }
            TLRPC.EmojiGroup emojiGroup = tL_messages_emojiGroups.groups.get(i);
            j8b j8bVar = new j8b();
            j8bVar.c = emojiGroup.icon_emoji_id;
            if (emojiGroup instanceof TLRPC.TL_emojiGroupPremium) {
                j8bVar.a = "premium";
            } else {
                j8bVar.a = TextUtils.concat((CharSequence[]) emojiGroup.emoticons.toArray(new String[0])).toString();
            }
            j8bVar.b = emojiGroup instanceof TLRPC.TL_emojiGroupGreeting;
            j8bVar.d = emojiGroup.title;
            j8bVarArr[i] = j8bVar;
            i++;
        }
        this.g3 = L1(j8bVarArr);
        this.h3.f();
        setCategoriesShownT(0.0f);
        Q1(this.y3, System.currentTimeMillis() - j > 16);
    }

    public final /* synthetic */ void K1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void M1() {
        int M = (ol.M(34.0f) * this.u3) + ((-getScrollToStartWidth()) - Math.max(0, this.o3));
        scrollBy(M, 0);
        post(new eoa((uy3) this, M));
    }

    public final void N1() {
        A0(-getScrollToStartWidth(), 0, j63.h);
    }

    public void O1(int i) {
        if (this.u3 < 0 && i >= 0) {
            this.A3.e(true, i);
        }
        this.u3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof i8b) {
                ((i8b) childAt).l(this.u3 == RecyclerView.S(childAt) - 1, true);
            }
        }
        invalidate();
    }

    public final void P1(j8b j8bVar) {
        int i;
        if (this.g3 != null) {
            i = 0;
            while (true) {
                j8b[] j8bVarArr = this.g3;
                if (i >= j8bVarArr.length) {
                    break;
                } else if (j8bVarArr[i] == j8bVar) {
                    break;
                } else {
                    i++;
                }
            }
            O1(i);
        }
        i = -1;
        O1(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void Q1(boolean z, boolean z2) {
        this.y3 = z;
        ?? r5 = z;
        if (this.g3 == null) {
            r5 = 0;
        }
        if (this.w3 == ((float) r5)) {
            return;
        }
        ValueAnimator valueAnimator = this.x3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x3 = null;
        }
        if (!z2) {
            setCategoriesShownT(r5 != 0 ? 1.0f : 0.0f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, r5 != 0 ? 1.0f : 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new cja(this, (byte) 14));
        this.x3.addListener(new qb9((Object) this, (byte) 23));
        this.x3.setInterpolator(j63.h);
        this.x3.setDuration((this.g3 == null ? 5 : r6.length) * 120);
        this.x3.start();
    }

    @Override // lc9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            View F = F(motionEvent.getX(), motionEvent.getY());
            if (!(F instanceof i8b) || F.getAlpha() < 0.5f) {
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
        float e;
        Drawable drawable;
        Drawable drawable2;
        if (this.l3 != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = TLObject.FLAG_31;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt instanceof i8b) {
                    i = Math.min(i, childAt.getLeft());
                    i2 = Math.max(i2, childAt.getRight());
                }
            }
            if (i < i2) {
                int A = (int) ig4.A(1.0f, this.w3, ol.M(32.0f) + getWidth(), i);
                int A2 = (int) ig4.A(1.0f, this.w3, ol.M(32.0f) + getWidth(), i2);
                canvas2 = canvas;
                canvas2.drawRect(A, 0.0f, A2, getHeight(), this.l3);
                if (A2 < getWidth() && (drawable2 = this.j3) != null) {
                    drawable2.setAlpha(ds7.d4);
                    Drawable drawable3 = this.j3;
                    drawable3.setBounds(A2, 0, drawable3.getIntrinsicWidth() + A2, getHeight());
                    this.j3.draw(canvas2);
                }
                e = this.z3.e(false, this.u3 < 0 ? 1.0f : 0.0f);
                int i4 = this.u3;
                tm tmVar = this.A3;
                float e2 = i4 < 0 ? tmVar.e(false, i4) : tmVar.c;
                if (e > 0.0f) {
                    float f = e2 + 1.0f;
                    double d = f;
                    int max = Math.max(1, (int) Math.floor(d));
                    int max2 = Math.max(1, (int) Math.ceil(d));
                    View view = null;
                    View view2 = null;
                    for (int i5 = 0; i5 < getChildCount(); i5++) {
                        View childAt2 = getChildAt(i5);
                        int S = RecyclerView.S(childAt2);
                        if (S == max) {
                            view = childAt2;
                        }
                        if (S == max2) {
                            view2 = childAt2;
                        }
                        if (view != null && view2 != null) {
                            break;
                        }
                    }
                    Paint paint = this.m3;
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * e));
                    if (view != null && view2 != null) {
                        float f2 = max == max2 ? 0.5f : (f - max) / (max2 - max);
                        RectF rectF = this.B3;
                        H1(view, rectF);
                        RectF rectF2 = this.C3;
                        H1(view2, rectF2);
                        RectF rectF3 = this.D3;
                        ol.W1(f2, rectF, rectF2, rectF3);
                        canvas2.drawRoundRect(rectF3, ol.M(15.0f), ol.M(15.0f), paint);
                    }
                    paint.setAlpha(alpha);
                }
                super.draw(canvas2);
                drawable = this.j3;
                if (drawable == null) {
                    drawable.setAlpha((int) (this.i3.e(false, (canScrollHorizontally(-1) && this.s3) ? 1.0f : 0.0f) * 255.0f * this.w3));
                    if (this.j3.getAlpha() > 0) {
                        Drawable drawable4 = this.j3;
                        drawable4.setBounds(0, 0, drawable4.getIntrinsicWidth(), getHeight());
                        this.j3.draw(canvas2);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        e = this.z3.e(false, this.u3 < 0 ? 1.0f : 0.0f);
        int i42 = this.u3;
        tm tmVar2 = this.A3;
        if (i42 < 0) {
        }
        if (e > 0.0f) {
        }
        super.draw(canvas2);
        drawable = this.j3;
        if (drawable == null) {
        }
    }

    public int getCategoryIndex() {
        return this.u3;
    }

    public j8b getSelectedCategory() {
        int i;
        j8b[] j8bVarArr = this.g3;
        if (j8bVarArr == null || (i = this.u3) < 0 || i >= j8bVarArr.length) {
            return null;
        }
        return j8bVarArr[i];
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        boolean z;
        boolean z2;
        pic picVar;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt instanceof i8b) {
                z = true;
            } else {
                z2 = childAt.getRight() <= this.o3;
                z = false;
            }
        } else {
            z = false;
            z2 = false;
        }
        boolean z3 = this.r3;
        if (z3 != z2) {
            this.r3 = z2;
            pic picVar2 = this.p3;
            if (picVar2 != null) {
                picVar2.a(Integer.valueOf(z2 ? Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3)) : 0));
            }
            invalidate();
        } else if (z3 && (picVar = this.p3) != null) {
            picVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3))));
        }
        if (this.s3 != z) {
            this.s3 = z;
            pic picVar3 = this.q3;
            if (picVar3 != null) {
                picVar3.a(Boolean.valueOf(z));
            }
            invalidate();
        }
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Q1(this.y3, false);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        xv8 xv8Var = this.t3;
        if (xv8Var != null) {
            xv8Var.requestLayout();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Paint paint = this.l3;
        if (paint == null) {
            paint = new Paint(1);
            this.l3 = paint;
        }
        paint.setColor(i);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.gradient_right).mutate();
        this.j3 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.gradient_left).mutate();
        this.k3 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(i, mode));
    }

    public void setDontOccupyWidth(int i) {
        this.o3 = i;
    }

    public void setOnCategoryClick(pic picVar) {
        this.v3 = picVar;
    }

    public void setOnScrollFully(pic picVar) {
        this.q3 = picVar;
    }

    public void setOnScrollIntoOccupiedWidth(pic picVar) {
        this.p3 = picVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.f3 = f;
    }

    @Override // otb
    public final void updateColors() {
        try {
            this.m3.setColor(wtb.v0(wtb.i6, this.o2));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public j8b[] L1(j8b[] j8bVarArr) {
        return j8bVarArr;
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
