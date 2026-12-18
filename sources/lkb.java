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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class lkb extends bn9 implements c6c {
    public static final jkb J3 = new jkb();
    public static final kkb K3 = new kkb();
    public float A3;
    public ValueAnimator B3;
    public boolean C3;
    public final hn D3;
    public final hn E3;
    public final RectF F3;
    public final RectF G3;
    public final RectF H3;
    public boolean I3;
    public float j3;
    public ikb[] k3;
    public final dkb l3;
    public final hn m3;
    public Drawable n3;
    public Drawable o3;
    public Paint p3;
    public final Paint q3;
    public int r3;
    public int s3;
    public yvc t3;
    public yvc u3;
    public boolean v3;
    public boolean w3;
    public l69 x3;
    public int y3;
    public yvc z3;

    public lkb(int i, f6c f6cVar, Context context) {
        super(context, f6cVar);
        this.j3 = 6.5f;
        this.k3 = null;
        i83 i83Var = i83.h;
        this.m3 = new hn(360L, this, i83Var);
        Paint paint = new Paint(1);
        this.q3 = paint;
        this.y3 = -1;
        this.A3 = 0.0f;
        this.C3 = true;
        this.D3 = new hn(350L, this, i83Var);
        this.E3 = new hn(350L, this, i83Var);
        this.F3 = new RectF();
        this.G3 = new RectF();
        this.H3 = new RectF();
        setPadding(0, 0, cm.M(2.0f), 0);
        dkb dkbVar = new dkb(this);
        this.l3 = dkbVar;
        setAdapter(dkbVar);
        ug6 ug6Var = new ug6();
        setLayoutManager(ug6Var);
        ug6Var.i1(0);
        setSelectorRadius(cm.M(15.0f));
        setSelectorType(1);
        int i2 = j6c.c6;
        m7c.l(this, 20, i2, f6cVar);
        paint.setColor(j6c.u0(i2, this.r2));
        setWillNotDraw(false);
        setOnItemClickListener(new fj9(this, (byte) 17));
        long currentTimeMillis = System.currentTimeMillis();
        J3.c(ztc.w0, Integer.valueOf(i), new y44(this, currentTimeMillis, (byte) 1));
    }

    public static void H1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - cm.M(1.0f);
        if (view instanceof hkb) {
            hkb hkbVar = (hkb) view;
            f = nk4.z(1.0f, hkbVar.I, 0.15f, 0.85f) * hkbVar.H;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (!(childAt instanceof hkb)) {
            return -childAt.getLeft();
        }
        return Math.max(0, getHeight() * (RecyclerView.U(childAt) - 1)) + this.r3 + (-childAt.getLeft());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCategoriesShownT(float f) {
        this.A3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof hkb) {
                float s = cm.s(f, (getChildCount() - 1) - RecyclerView.U(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((hkb) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean I1() {
        return fk6.e(8200);
    }

    public final void J1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        ikb[] ikbVarArr;
        this.k3 = new ikb[tL_messages_emojiGroups.groups.size()];
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            ikbVarArr = this.k3;
            if (i >= size) {
                break;
            }
            TLRPC.EmojiGroup emojiGroup = tL_messages_emojiGroups.groups.get(i);
            ikb ikbVar = new ikb();
            ikbVar.c = emojiGroup.icon_emoji_id;
            if (emojiGroup instanceof TLRPC.TL_emojiGroupPremium) {
                ikbVar.a = "premium";
            } else {
                ikbVar.a = TextUtils.concat((CharSequence[]) emojiGroup.emoticons.toArray(new String[0])).toString();
            }
            ikbVar.b = emojiGroup instanceof TLRPC.TL_emojiGroupGreeting;
            ikbVar.d = emojiGroup.title;
            ikbVarArr[i] = ikbVar;
            i++;
        }
        this.k3 = L1(ikbVarArr);
        this.l3.f();
        setCategoriesShownT(0.0f);
        Q1(this.C3, System.currentTimeMillis() - j > 16);
    }

    public final /* synthetic */ void K1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void M1() {
        int M = (cm.M(34.0f) * this.y3) + ((-getScrollToStartWidth()) - Math.max(0, this.s3));
        scrollBy(M, 0);
        post(new ibb((n24) this, M));
    }

    public final void N1() {
        C0(-getScrollToStartWidth(), 0, i83.h);
    }

    public void O1(int i) {
        if (this.y3 < 0 && i >= 0) {
            this.E3.e(true, i);
        }
        this.y3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof hkb) {
                ((hkb) childAt).l(this.y3 == RecyclerView.U(childAt) - 1, true);
            }
        }
        invalidate();
    }

    public final void P1(ikb ikbVar) {
        int i;
        if (this.k3 != null) {
            i = 0;
            while (true) {
                ikb[] ikbVarArr = this.k3;
                if (i >= ikbVarArr.length) {
                    break;
                } else if (ikbVarArr[i] == ikbVar) {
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
        this.C3 = z;
        byte b = 0;
        ?? r5 = z;
        if (this.k3 == null) {
            r5 = 0;
        }
        if (this.A3 == ((float) r5)) {
            return;
        }
        ValueAnimator valueAnimator = this.B3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.B3 = null;
        }
        if (!z2) {
            setCategoriesShownT(r5 != 0 ? 1.0f : 0.0f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.A3, r5 != 0 ? 1.0f : 0.0f);
        this.B3 = ofFloat;
        ofFloat.addUpdateListener(new vha(this, (byte) 22));
        this.B3.addListener(new ckb(this, b));
        this.B3.setInterpolator(i83.h);
        this.B3.setDuration((this.k3 == null ? 5 : r6.length) * 120);
        this.B3.start();
    }

    @Override // bn9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            View H = H(motionEvent.getX(), motionEvent.getY());
            if (!(H instanceof hkb) || H.getAlpha() < 0.5f) {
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
        if (this.p3 != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = TLObject.FLAG_31;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt instanceof hkb) {
                    i = Math.min(i, childAt.getLeft());
                    i2 = Math.max(i2, childAt.getRight());
                }
            }
            if (i < i2) {
                int z = (int) nk4.z(1.0f, this.A3, cm.M(32.0f) + getWidth(), i);
                int z2 = (int) nk4.z(1.0f, this.A3, cm.M(32.0f) + getWidth(), i2);
                canvas2 = canvas;
                canvas2.drawRect(z, 0.0f, z2, getHeight(), this.p3);
                if (z2 < getWidth() && (drawable2 = this.n3) != null) {
                    drawable2.setAlpha(v18.d4);
                    Drawable drawable3 = this.n3;
                    drawable3.setBounds(z2, 0, drawable3.getIntrinsicWidth() + z2, getHeight());
                    this.n3.draw(canvas2);
                }
                e = this.D3.e(false, this.y3 < 0 ? 1.0f : 0.0f);
                int i4 = this.y3;
                hn hnVar = this.E3;
                float e2 = i4 < 0 ? hnVar.e(false, i4) : hnVar.c;
                if (e > 0.0f) {
                    float f = e2 + 1.0f;
                    double d = f;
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
                    Paint paint = this.q3;
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * e));
                    if (view != null && view2 != null) {
                        float f2 = max == max2 ? 0.5f : (f - max) / (max2 - max);
                        RectF rectF = this.F3;
                        H1(view, rectF);
                        RectF rectF2 = this.G3;
                        H1(view2, rectF2);
                        RectF rectF3 = this.H3;
                        cm.Y1(f2, rectF, rectF2, rectF3);
                        canvas2.drawRoundRect(rectF3, cm.M(15.0f), cm.M(15.0f), paint);
                    }
                    paint.setAlpha(alpha);
                }
                super.draw(canvas2);
                drawable = this.n3;
                if (drawable == null) {
                    drawable.setAlpha((int) (this.m3.e(false, (canScrollHorizontally(-1) && this.w3) ? 1.0f : 0.0f) * 255.0f * this.A3));
                    if (this.n3.getAlpha() > 0) {
                        Drawable drawable4 = this.n3;
                        drawable4.setBounds(0, 0, drawable4.getIntrinsicWidth(), getHeight());
                        this.n3.draw(canvas2);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        e = this.D3.e(false, this.y3 < 0 ? 1.0f : 0.0f);
        int i42 = this.y3;
        hn hnVar2 = this.E3;
        if (i42 < 0) {
        }
        if (e > 0.0f) {
        }
        super.draw(canvas2);
        drawable = this.n3;
        if (drawable == null) {
        }
    }

    public int getCategoryIndex() {
        return this.y3;
    }

    public ikb getSelectedCategory() {
        int i;
        ikb[] ikbVarArr = this.k3;
        if (ikbVarArr == null || (i = this.y3) < 0 || i >= ikbVarArr.length) {
            return null;
        }
        return ikbVarArr[i];
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Q1(this.C3, false);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l69 l69Var = this.x3;
        if (l69Var != null) {
            l69Var.requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        boolean z;
        boolean z2;
        yvc yvcVar;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt instanceof hkb) {
                z = true;
            } else {
                z2 = childAt.getRight() <= this.s3;
                z = false;
            }
        } else {
            z = false;
            z2 = false;
        }
        boolean z3 = this.v3;
        if (z3 != z2) {
            this.v3 = z2;
            yvc yvcVar2 = this.t3;
            if (yvcVar2 != null) {
                yvcVar2.a(Integer.valueOf(z2 ? Math.max(0, getScrollToStartWidth() - (this.r3 - this.s3)) : 0));
            }
            invalidate();
        } else if (z3 && (yvcVar = this.t3) != null) {
            yvcVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.r3 - this.s3))));
        }
        if (this.w3 != z) {
            this.w3 = z;
            yvc yvcVar3 = this.u3;
            if (yvcVar3 != null) {
                yvcVar3.a(Boolean.valueOf(z));
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Paint paint = this.p3;
        if (paint == null) {
            paint = new Paint(1);
            this.p3 = paint;
        }
        paint.setColor(i);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.gradient_right).mutate();
        this.n3 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.gradient_left).mutate();
        this.o3 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(i, mode));
    }

    public void setDontOccupyWidth(int i) {
        this.s3 = i;
    }

    public void setOnCategoryClick(yvc yvcVar) {
        this.z3 = yvcVar;
    }

    public void setOnScrollFully(yvc yvcVar) {
        this.u3 = yvcVar;
    }

    public void setOnScrollIntoOccupiedWidth(yvc yvcVar) {
        this.t3 = yvcVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.j3 = f;
    }

    @Override // c6c
    public final void updateColors() {
        try {
            this.q3.setColor(j6c.u0(j6c.c6, this.r2));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public ikb[] L1(ikb[] ikbVarArr) {
        return ikbVarArr;
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
