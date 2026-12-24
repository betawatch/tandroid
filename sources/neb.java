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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class neb extends bi9 implements h0c {
    public static final leb F3 = new leb();
    public static final meb G3 = new meb();
    public final gn A3;
    public final RectF B3;
    public final RectF C3;
    public final RectF D3;
    public boolean E3;
    public float f3;
    public keb[] g3;
    public final feb h3;
    public final gn i3;
    public Drawable j3;
    public Drawable k3;
    public Paint l3;
    public final Paint m3;
    public int n3;
    public int o3;
    public cqc p3;
    public cqc q3;
    public boolean r3;
    public boolean s3;
    public g19 t3;
    public int u3;
    public cqc v3;
    public float w3;
    public ValueAnimator x3;
    public boolean y3;
    public final gn z3;

    public neb(int i, k0c k0cVar, Context context) {
        super(context, k0cVar);
        this.f3 = 6.5f;
        this.g3 = null;
        a73 a73Var = a73.h;
        this.i3 = new gn(360L, this, a73Var);
        Paint paint = new Paint(1);
        this.m3 = paint;
        this.u3 = -1;
        this.w3 = 0.0f;
        this.y3 = true;
        this.z3 = new gn(350L, this, a73Var);
        this.A3 = new gn(350L, this, a73Var);
        this.B3 = new RectF();
        this.C3 = new RectF();
        this.D3 = new RectF();
        setPadding(0, 0, bm.M(2.0f), 0);
        feb febVar = new feb(this);
        this.h3 = febVar;
        setAdapter(febVar);
        cc6 cc6Var = new cc6();
        setLayoutManager(cc6Var);
        cc6Var.i1(0);
        setSelectorRadius(bm.M(15.0f));
        setSelectorType(1);
        int i2 = p0c.c6;
        r1c.l(this, 20, i2, k0cVar);
        paint.setColor(p0c.u0(i2, this.o2));
        setWillNotDraw(false);
        setOnItemClickListener(new fe9(this, (byte) 17));
        long currentTimeMillis = System.currentTimeMillis();
        F3.c(znc.t0, Integer.valueOf(i), new c24(this, currentTimeMillis, (byte) 1));
    }

    public static void I1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - bm.M(1.0f);
        if (view instanceof jeb) {
            jeb jebVar = (jeb) view;
            f = ho4.z(1.0f, jebVar.F, 0.15f, 0.85f) * jebVar.E;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (!(childAt instanceof jeb)) {
            return -childAt.getLeft();
        }
        return Math.max(0, getHeight() * (RecyclerView.U(childAt) - 1)) + this.n3 + (-childAt.getLeft());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCategoriesShownT(float f) {
        this.w3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof jeb) {
                float s = bm.s(f, (getChildCount() - 1) - RecyclerView.U(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((jeb) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean J1() {
        return nf6.e(8200);
    }

    public final void K1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        keb[] kebVarArr;
        this.g3 = new keb[tL_messages_emojiGroups.groups.size()];
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            kebVarArr = this.g3;
            if (i >= size) {
                break;
            }
            TLRPC.EmojiGroup emojiGroup = tL_messages_emojiGroups.groups.get(i);
            keb kebVar = new keb();
            kebVar.c = emojiGroup.icon_emoji_id;
            if (emojiGroup instanceof TLRPC.TL_emojiGroupPremium) {
                kebVar.a = "premium";
            } else {
                kebVar.a = TextUtils.concat((CharSequence[]) emojiGroup.emoticons.toArray(new String[0])).toString();
            }
            kebVar.b = emojiGroup instanceof TLRPC.TL_emojiGroupGreeting;
            kebVar.d = emojiGroup.title;
            kebVarArr[i] = kebVar;
            i++;
        }
        this.g3 = M1(kebVarArr);
        this.h3.f();
        setCategoriesShownT(0.0f);
        R1(this.y3, System.currentTimeMillis() - j > 16);
    }

    public final /* synthetic */ void L1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void N1() {
        int M = (bm.M(34.0f) * this.u3) + ((-getScrollToStartWidth()) - Math.max(0, this.o3));
        scrollBy(M, 0);
        post(new mcb((tz3) this, M));
    }

    public final void O1() {
        C0(-getScrollToStartWidth(), 0, a73.h);
    }

    public void P1(int i) {
        if (this.u3 < 0 && i >= 0) {
            this.A3.f(true, i);
        }
        this.u3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof jeb) {
                ((jeb) childAt).l(this.u3 == RecyclerView.U(childAt) - 1, true);
            }
        }
        invalidate();
    }

    public final void Q1(keb kebVar) {
        int i;
        if (this.g3 != null) {
            i = 0;
            while (true) {
                keb[] kebVarArr = this.g3;
                if (i >= kebVarArr.length) {
                    break;
                } else if (kebVarArr[i] == kebVar) {
                    break;
                } else {
                    i++;
                }
            }
            P1(i);
        }
        i = -1;
        P1(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void R1(boolean z, boolean z2) {
        this.y3 = z;
        byte b = 0;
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
        ofFloat.addUpdateListener(new bca(this, (byte) 21));
        this.x3.addListener(new eeb(this, b));
        this.x3.setInterpolator(a73.h);
        this.x3.setDuration((this.g3 == null ? 5 : r6.length) * 120);
        this.x3.start();
    }

    @Override // bi9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            View H = H(motionEvent.getX(), motionEvent.getY());
            if (!(H instanceof jeb) || H.getAlpha() < 0.5f) {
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
        if (this.l3 != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = TLObject.FLAG_31;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt instanceof jeb) {
                    i = Math.min(i, childAt.getLeft());
                    i2 = Math.max(i2, childAt.getRight());
                }
            }
            if (i < i2) {
                int z = (int) ho4.z(1.0f, this.w3, bm.M(32.0f) + getWidth(), i);
                int z2 = (int) ho4.z(1.0f, this.w3, bm.M(32.0f) + getWidth(), i2);
                canvas2 = canvas;
                canvas2.drawRect(z, 0.0f, z2, getHeight(), this.l3);
                if (z2 < getWidth() && (drawable2 = this.j3) != null) {
                    drawable2.setAlpha(xw7.d4);
                    Drawable drawable3 = this.j3;
                    drawable3.setBounds(z2, 0, drawable3.getIntrinsicWidth() + z2, getHeight());
                    this.j3.draw(canvas2);
                }
                f = this.z3.f(false, this.u3 < 0 ? 1.0f : 0.0f);
                int i4 = this.u3;
                gn gnVar = this.A3;
                float f2 = i4 < 0 ? gnVar.f(false, i4) : gnVar.c;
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
                    Paint paint = this.m3;
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * f));
                    if (view != null && view2 != null) {
                        float f4 = max == max2 ? 0.5f : (f3 - max) / (max2 - max);
                        RectF rectF = this.B3;
                        I1(view, rectF);
                        RectF rectF2 = this.C3;
                        I1(view2, rectF2);
                        RectF rectF3 = this.D3;
                        bm.Z1(f4, rectF, rectF2, rectF3);
                        canvas2.drawRoundRect(rectF3, bm.M(15.0f), bm.M(15.0f), paint);
                    }
                    paint.setAlpha(alpha);
                }
                super.draw(canvas2);
                drawable = this.j3;
                if (drawable == null) {
                    drawable.setAlpha((int) (this.i3.f(false, (canScrollHorizontally(-1) && this.s3) ? 1.0f : 0.0f) * 255.0f * this.w3));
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
        f = this.z3.f(false, this.u3 < 0 ? 1.0f : 0.0f);
        int i42 = this.u3;
        gn gnVar2 = this.A3;
        if (i42 < 0) {
        }
        if (f > 0.0f) {
        }
        super.draw(canvas2);
        drawable = this.j3;
        if (drawable == null) {
        }
    }

    public int getCategoryIndex() {
        return this.u3;
    }

    public keb getSelectedCategory() {
        int i;
        keb[] kebVarArr = this.g3;
        if (kebVarArr == null || (i = this.u3) < 0 || i >= kebVarArr.length) {
            return null;
        }
        return kebVarArr[i];
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        R1(this.y3, false);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        g19 g19Var = this.t3;
        if (g19Var != null) {
            g19Var.requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        boolean z;
        boolean z2;
        cqc cqcVar;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt instanceof jeb) {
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
            cqc cqcVar2 = this.p3;
            if (cqcVar2 != null) {
                cqcVar2.a(Integer.valueOf(z2 ? Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3)) : 0));
            }
            invalidate();
        } else if (z3 && (cqcVar = this.p3) != null) {
            cqcVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3))));
        }
        if (this.s3 != z) {
            this.s3 = z;
            cqc cqcVar3 = this.q3;
            if (cqcVar3 != null) {
                cqcVar3.a(Boolean.valueOf(z));
            }
            invalidate();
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

    public void setOnCategoryClick(cqc cqcVar) {
        this.v3 = cqcVar;
    }

    public void setOnScrollFully(cqc cqcVar) {
        this.q3 = cqcVar;
    }

    public void setOnScrollIntoOccupiedWidth(cqc cqcVar) {
        this.p3 = cqcVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.f3 = f;
    }

    @Override // h0c
    public final void updateColors() {
        try {
            this.m3.setColor(p0c.u0(p0c.c6, this.o2));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public keb[] M1(keb[] kebVarArr) {
        return kebVarArr;
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
