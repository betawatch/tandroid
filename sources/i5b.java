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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class i5b extends l99 implements hqb {
    public static final g5b F3 = new g5b();
    public static final h5b G3 = new h5b();
    public final lm A3;
    public final RectF B3;
    public final RectF C3;
    public final RectF D3;
    public boolean E3;
    public float f3;
    public f5b[] g3;
    public final a5b h3;
    public final lm i3;
    public Drawable j3;
    public Drawable k3;
    public Paint l3;
    public final Paint m3;
    public int n3;
    public int o3;
    public gfc p3;
    public gfc q3;
    public boolean r3;
    public boolean s3;
    public vs8 t3;
    public int u3;
    public gfc v3;
    public float w3;
    public ValueAnimator x3;
    public boolean y3;
    public final lm z3;

    public i5b(int i, kqb kqbVar, Context context) {
        super(context, kqbVar);
        this.f3 = 6.5f;
        this.g3 = null;
        t43 t43Var = t43.h;
        this.i3 = new lm(360L, this, t43Var);
        Paint paint = new Paint(1);
        this.m3 = paint;
        this.u3 = -1;
        this.w3 = 0.0f;
        this.y3 = true;
        this.z3 = new lm(350L, this, t43Var);
        this.A3 = new lm(350L, this, t43Var);
        this.B3 = new RectF();
        this.C3 = new RectF();
        this.D3 = new RectF();
        setPadding(0, 0, gl.M(2.0f), 0);
        a5b a5bVar = new a5b(this);
        this.h3 = a5bVar;
        setAdapter(a5bVar);
        a66 a66Var = new a66();
        setLayoutManager(a66Var);
        a66Var.i1(0);
        setSelectorRadius(gl.M(15.0f));
        setSelectorType(1);
        int i2 = pqb.i6;
        nrb.l(this, 20, i2, kqbVar);
        paint.setColor(pqb.v0(i2, this.o2));
        setWillNotDraw(false);
        setOnItemClickListener(new b69(this, (byte) 16));
        long currentTimeMillis = System.currentTimeMillis();
        F3.c(pdc.t0, Integer.valueOf(i), new lz3(this, currentTimeMillis, (byte) 1));
    }

    public static void D1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - gl.M(1.0f);
        if (view instanceof e5b) {
            e5b e5bVar = (e5b) view;
            f = me4.A(1.0f, e5bVar.F, 0.15f, 0.85f) * e5bVar.E;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (!(childAt instanceof e5b)) {
            return -childAt.getLeft();
        }
        return Math.max(0, getHeight() * (RecyclerView.S(childAt) - 1)) + this.n3 + (-childAt.getLeft());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCategoriesShownT(float f) {
        this.w3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof e5b) {
                float s = gl.s(f, (getChildCount() - 1) - RecyclerView.S(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((e5b) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean E1() {
        return l96.e(8200);
    }

    public final void F1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        f5b[] f5bVarArr;
        this.g3 = new f5b[tL_messages_emojiGroups.groups.size()];
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            f5bVarArr = this.g3;
            if (i >= size) {
                break;
            }
            TLRPC.EmojiGroup emojiGroup = tL_messages_emojiGroups.groups.get(i);
            f5b f5bVar = new f5b();
            f5bVar.c = emojiGroup.icon_emoji_id;
            if (emojiGroup instanceof TLRPC.TL_emojiGroupPremium) {
                f5bVar.a = "premium";
            } else {
                f5bVar.a = TextUtils.concat((CharSequence[]) emojiGroup.emoticons.toArray(new String[0])).toString();
            }
            f5bVar.b = emojiGroup instanceof TLRPC.TL_emojiGroupGreeting;
            f5bVar.d = emojiGroup.title;
            f5bVarArr[i] = f5bVar;
            i++;
        }
        this.g3 = H1(f5bVarArr);
        this.h3.f();
        setCategoriesShownT(0.0f);
        M1(this.y3, System.currentTimeMillis() - j > 16);
    }

    public final /* synthetic */ void G1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void I1() {
        int M = (gl.M(34.0f) * this.u3) + ((-getScrollToStartWidth()) - Math.max(0, this.o3));
        scrollBy(M, 0);
        post(new epa((ax3) this, M));
    }

    public final void J1() {
        z0(-getScrollToStartWidth(), 0, t43.h);
    }

    public void K1(int i) {
        if (this.u3 < 0 && i >= 0) {
            this.A3.e(true, i);
        }
        this.u3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof e5b) {
                ((e5b) childAt).l(this.u3 == RecyclerView.S(childAt) - 1, true);
            }
        }
        invalidate();
    }

    public final void L1(f5b f5bVar) {
        int i;
        if (this.g3 != null) {
            i = 0;
            while (true) {
                f5b[] f5bVarArr = this.g3;
                if (i >= f5bVarArr.length) {
                    break;
                } else if (f5bVarArr[i] == f5bVar) {
                    break;
                } else {
                    i++;
                }
            }
            K1(i);
        }
        i = -1;
        K1(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void M1(boolean z, boolean z2) {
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
        ofFloat.addUpdateListener(new hoa(this, (byte) 10));
        this.x3.addListener(new zq9((Object) this, (byte) 21));
        this.x3.setInterpolator(t43.h);
        this.x3.setDuration((this.g3 == null ? 5 : r6.length) * 120);
        this.x3.start();
    }

    @Override // l99, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            View F = F(motionEvent.getX(), motionEvent.getY());
            if (!(F instanceof e5b) || F.getAlpha() < 0.5f) {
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
                if (childAt instanceof e5b) {
                    i = Math.min(i, childAt.getLeft());
                    i2 = Math.max(i2, childAt.getRight());
                }
            }
            if (i < i2) {
                int A = (int) me4.A(1.0f, this.w3, gl.M(32.0f) + getWidth(), i);
                int A2 = (int) me4.A(1.0f, this.w3, gl.M(32.0f) + getWidth(), i2);
                canvas2 = canvas;
                canvas2.drawRect(A, 0.0f, A2, getHeight(), this.l3);
                if (A2 < getWidth() && (drawable2 = this.j3) != null) {
                    drawable2.setAlpha(ep7.d4);
                    Drawable drawable3 = this.j3;
                    drawable3.setBounds(A2, 0, drawable3.getIntrinsicWidth() + A2, getHeight());
                    this.j3.draw(canvas2);
                }
                e = this.z3.e(false, this.u3 < 0 ? 1.0f : 0.0f);
                int i4 = this.u3;
                lm lmVar = this.A3;
                float e2 = i4 < 0 ? lmVar.e(false, i4) : lmVar.c;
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
                        D1(view, rectF);
                        RectF rectF2 = this.C3;
                        D1(view2, rectF2);
                        RectF rectF3 = this.D3;
                        gl.W1(f2, rectF, rectF2, rectF3);
                        canvas2.drawRoundRect(rectF3, gl.M(15.0f), gl.M(15.0f), paint);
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
        lm lmVar2 = this.A3;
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

    public f5b getSelectedCategory() {
        int i;
        f5b[] f5bVarArr = this.g3;
        if (f5bVarArr == null || (i = this.u3) < 0 || i >= f5bVarArr.length) {
            return null;
        }
        return f5bVarArr[i];
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        boolean z;
        boolean z2;
        gfc gfcVar;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt instanceof e5b) {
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
            gfc gfcVar2 = this.p3;
            if (gfcVar2 != null) {
                gfcVar2.a(Integer.valueOf(z2 ? Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3)) : 0));
            }
            invalidate();
        } else if (z3 && (gfcVar = this.p3) != null) {
            gfcVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3))));
        }
        if (this.s3 != z) {
            this.s3 = z;
            gfc gfcVar3 = this.q3;
            if (gfcVar3 != null) {
                gfcVar3.a(Boolean.valueOf(z));
            }
            invalidate();
        }
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        M1(this.y3, false);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        vs8 vs8Var = this.t3;
        if (vs8Var != null) {
            vs8Var.requestLayout();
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

    public void setOnCategoryClick(gfc gfcVar) {
        this.v3 = gfcVar;
    }

    public void setOnScrollFully(gfc gfcVar) {
        this.q3 = gfcVar;
    }

    public void setOnScrollIntoOccupiedWidth(gfc gfcVar) {
        this.p3 = gfcVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.f3 = f;
    }

    @Override // hqb
    public final void updateColors() {
        try {
            this.m3.setColor(pqb.v0(pqb.i6, this.o2));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public f5b[] H1(f5b[] f5bVarArr) {
        return f5bVarArr;
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
