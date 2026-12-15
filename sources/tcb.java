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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class tcb extends gg9 implements zxb {
    public static final rcb G3 = new rcb();
    public static final scb H3 = new scb();
    public final gn A3;
    public final gn B3;
    public final RectF C3;
    public final RectF D3;
    public final RectF E3;
    public boolean F3;
    public float g3;
    public qcb[] h3;
    public final lcb i3;
    public final gn j3;
    public Drawable k3;
    public Drawable l3;
    public Paint m3;
    public final Paint n3;
    public int o3;
    public int p3;
    public cnc q3;
    public cnc r3;
    public boolean s3;
    public boolean t3;
    public sz8 u3;
    public int v3;
    public cnc w3;
    public float x3;
    public ValueAnimator y3;
    public boolean z3;

    public tcb(int i, cyb cybVar, Context context) {
        super(context, cybVar);
        this.g3 = 6.5f;
        this.h3 = null;
        f73 f73Var = f73.h;
        this.j3 = new gn(360L, this, f73Var);
        Paint paint = new Paint(1);
        this.n3 = paint;
        this.v3 = -1;
        this.x3 = 0.0f;
        this.z3 = true;
        this.A3 = new gn(350L, this, f73Var);
        this.B3 = new gn(350L, this, f73Var);
        this.C3 = new RectF();
        this.D3 = new RectF();
        this.E3 = new RectF();
        setPadding(0, 0, bm.M(2.0f), 0);
        lcb lcbVar = new lcb(this);
        this.i3 = lcbVar;
        setAdapter(lcbVar);
        qb6 qb6Var = new qb6();
        setLayoutManager(qb6Var);
        qb6Var.i1(0);
        setSelectorRadius(bm.M(15.0f));
        setSelectorType(1);
        int i2 = gyb.c6;
        izb.l(this, 20, i2, cybVar);
        paint.setColor(gyb.u0(i2, this.o2));
        setWillNotDraw(false);
        setOnItemClickListener(new jc9(this, (byte) 17));
        long currentTimeMillis = System.currentTimeMillis();
        G3.c(ilc.t0, Integer.valueOf(i), new d24(this, currentTimeMillis, (byte) 1));
    }

    public static void H1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - bm.M(1.0f);
        if (view instanceof pcb) {
            pcb pcbVar = (pcb) view;
            f = jo4.z(1.0f, pcbVar.F, 0.15f, 0.85f) * pcbVar.E;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (!(childAt instanceof pcb)) {
            return -childAt.getLeft();
        }
        return Math.max(0, getHeight() * (RecyclerView.T(childAt) - 1)) + this.o3 + (-childAt.getLeft());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCategoriesShownT(float f) {
        this.x3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof pcb) {
                float s = bm.s(f, (getChildCount() - 1) - RecyclerView.T(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((pcb) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean I1() {
        return bf6.e(8200);
    }

    public final void J1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        qcb[] qcbVarArr;
        this.h3 = new qcb[tL_messages_emojiGroups.groups.size()];
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            qcbVarArr = this.h3;
            if (i >= size) {
                break;
            }
            TLRPC.EmojiGroup emojiGroup = tL_messages_emojiGroups.groups.get(i);
            qcb qcbVar = new qcb();
            qcbVar.c = emojiGroup.icon_emoji_id;
            if (emojiGroup instanceof TLRPC.TL_emojiGroupPremium) {
                qcbVar.a = "premium";
            } else {
                qcbVar.a = TextUtils.concat((CharSequence[]) emojiGroup.emoticons.toArray(new String[0])).toString();
            }
            qcbVar.b = emojiGroup instanceof TLRPC.TL_emojiGroupGreeting;
            qcbVar.d = emojiGroup.title;
            qcbVarArr[i] = qcbVar;
            i++;
        }
        this.h3 = L1(qcbVarArr);
        this.i3.f();
        setCategoriesShownT(0.0f);
        Q1(this.z3, System.currentTimeMillis() - j > 16);
    }

    public final /* synthetic */ void K1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void M1() {
        int M = (bm.M(34.0f) * this.v3) + ((-getScrollToStartWidth()) - Math.max(0, this.p3));
        scrollBy(M, 0);
        post(new g8b((tz3) this, M));
    }

    public final void N1() {
        B0(-getScrollToStartWidth(), 0, f73.h);
    }

    public void O1(int i) {
        if (this.v3 < 0 && i >= 0) {
            this.B3.e(true, i);
        }
        this.v3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof pcb) {
                ((pcb) childAt).l(this.v3 == RecyclerView.T(childAt) - 1, true);
            }
        }
        invalidate();
    }

    public final void P1(qcb qcbVar) {
        int i;
        if (this.h3 != null) {
            i = 0;
            while (true) {
                qcb[] qcbVarArr = this.h3;
                if (i >= qcbVarArr.length) {
                    break;
                } else if (qcbVarArr[i] == qcbVar) {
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
        this.z3 = z;
        byte b = 0;
        ?? r5 = z;
        if (this.h3 == null) {
            r5 = 0;
        }
        if (this.x3 == ((float) r5)) {
            return;
        }
        ValueAnimator valueAnimator = this.y3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.y3 = null;
        }
        if (!z2) {
            setCategoriesShownT(r5 != 0 ? 1.0f : 0.0f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x3, r5 != 0 ? 1.0f : 0.0f);
        this.y3 = ofFloat;
        ofFloat.addUpdateListener(new gaa(this, (byte) 21));
        this.y3.addListener(new kcb(this, b));
        this.y3.setInterpolator(f73.h);
        this.y3.setDuration((this.h3 == null ? 5 : r6.length) * 120);
        this.y3.start();
    }

    @Override // gg9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            View G = G(motionEvent.getX(), motionEvent.getY());
            if (!(G instanceof pcb) || G.getAlpha() < 0.5f) {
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
        if (this.m3 != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = TLObject.FLAG_31;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt instanceof pcb) {
                    i = Math.min(i, childAt.getLeft());
                    i2 = Math.max(i2, childAt.getRight());
                }
            }
            if (i < i2) {
                int z = (int) jo4.z(1.0f, this.x3, bm.M(32.0f) + getWidth(), i);
                int z2 = (int) jo4.z(1.0f, this.x3, bm.M(32.0f) + getWidth(), i2);
                canvas2 = canvas;
                canvas2.drawRect(z, 0.0f, z2, getHeight(), this.m3);
                if (z2 < getWidth() && (drawable2 = this.k3) != null) {
                    drawable2.setAlpha(uv7.d4);
                    Drawable drawable3 = this.k3;
                    drawable3.setBounds(z2, 0, drawable3.getIntrinsicWidth() + z2, getHeight());
                    this.k3.draw(canvas2);
                }
                e = this.A3.e(false, this.v3 < 0 ? 1.0f : 0.0f);
                int i4 = this.v3;
                gn gnVar = this.B3;
                float e2 = i4 < 0 ? gnVar.e(false, i4) : gnVar.c;
                if (e > 0.0f) {
                    float f = e2 + 1.0f;
                    double d = f;
                    int max = Math.max(1, (int) Math.floor(d));
                    int max2 = Math.max(1, (int) Math.ceil(d));
                    View view = null;
                    View view2 = null;
                    for (int i5 = 0; i5 < getChildCount(); i5++) {
                        View childAt2 = getChildAt(i5);
                        int T = RecyclerView.T(childAt2);
                        if (T == max) {
                            view = childAt2;
                        }
                        if (T == max2) {
                            view2 = childAt2;
                        }
                        if (view != null && view2 != null) {
                            break;
                        }
                    }
                    Paint paint = this.n3;
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * e));
                    if (view != null && view2 != null) {
                        float f2 = max == max2 ? 0.5f : (f - max) / (max2 - max);
                        RectF rectF = this.C3;
                        H1(view, rectF);
                        RectF rectF2 = this.D3;
                        H1(view2, rectF2);
                        RectF rectF3 = this.E3;
                        bm.Y1(f2, rectF, rectF2, rectF3);
                        canvas2.drawRoundRect(rectF3, bm.M(15.0f), bm.M(15.0f), paint);
                    }
                    paint.setAlpha(alpha);
                }
                super.draw(canvas2);
                drawable = this.k3;
                if (drawable == null) {
                    drawable.setAlpha((int) (this.j3.e(false, (canScrollHorizontally(-1) && this.t3) ? 1.0f : 0.0f) * 255.0f * this.x3));
                    if (this.k3.getAlpha() > 0) {
                        Drawable drawable4 = this.k3;
                        drawable4.setBounds(0, 0, drawable4.getIntrinsicWidth(), getHeight());
                        this.k3.draw(canvas2);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        e = this.A3.e(false, this.v3 < 0 ? 1.0f : 0.0f);
        int i42 = this.v3;
        gn gnVar2 = this.B3;
        if (i42 < 0) {
        }
        if (e > 0.0f) {
        }
        super.draw(canvas2);
        drawable = this.k3;
        if (drawable == null) {
        }
    }

    public int getCategoryIndex() {
        return this.v3;
    }

    public qcb getSelectedCategory() {
        int i;
        qcb[] qcbVarArr = this.h3;
        if (qcbVarArr == null || (i = this.v3) < 0 || i >= qcbVarArr.length) {
            return null;
        }
        return qcbVarArr[i];
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Q1(this.z3, false);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        sz8 sz8Var = this.u3;
        if (sz8Var != null) {
            sz8Var.requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        boolean z;
        boolean z2;
        cnc cncVar;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt instanceof pcb) {
                z = true;
            } else {
                z2 = childAt.getRight() <= this.p3;
                z = false;
            }
        } else {
            z = false;
            z2 = false;
        }
        boolean z3 = this.s3;
        if (z3 != z2) {
            this.s3 = z2;
            cnc cncVar2 = this.q3;
            if (cncVar2 != null) {
                cncVar2.a(Integer.valueOf(z2 ? Math.max(0, getScrollToStartWidth() - (this.o3 - this.p3)) : 0));
            }
            invalidate();
        } else if (z3 && (cncVar = this.q3) != null) {
            cncVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.o3 - this.p3))));
        }
        if (this.t3 != z) {
            this.t3 = z;
            cnc cncVar3 = this.r3;
            if (cncVar3 != null) {
                cncVar3.a(Boolean.valueOf(z));
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Paint paint = this.m3;
        if (paint == null) {
            paint = new Paint(1);
            this.m3 = paint;
        }
        paint.setColor(i);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.gradient_right).mutate();
        this.k3 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.gradient_left).mutate();
        this.l3 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(i, mode));
    }

    public void setDontOccupyWidth(int i) {
        this.p3 = i;
    }

    public void setOnCategoryClick(cnc cncVar) {
        this.w3 = cncVar;
    }

    public void setOnScrollFully(cnc cncVar) {
        this.r3 = cncVar;
    }

    public void setOnScrollIntoOccupiedWidth(cnc cncVar) {
        this.q3 = cncVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.g3 = f;
    }

    @Override // zxb
    public final void updateColors() {
        try {
            this.n3.setColor(gyb.u0(gyb.c6, this.o2));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public qcb[] L1(qcb[] qcbVarArr) {
        return qcbVarArr;
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
