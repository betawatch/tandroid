// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class mma extends FrameLayout implements e8c, f38 {
    public static final /* synthetic */ int f0 = 0;
    public sma H;
    public lma I;
    public lma J;
    public opb K;
    public int L;
    public boolean M;
    public final zn9 N;
    public final lwb O;
    public final zla P;
    public final ama Q;
    public final fz9 R;
    public final ama S;
    public final ema T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final View a;
    public boolean a0;
    public final View b;
    public Drawable b0;
    public final FrameLayout c;
    public boolean c0;
    public final lr d;
    public long d0;
    public byte e;
    public int e0;
    public dma f;
    public final TextView h;
    public int n;
    public final vla r;
    public final cb3 s;
    public final int w;
    public final ima x;
    public final mm4 y;

    public mma(lwb lwbVar, Context context, ama amaVar, fz9 fz9Var) {
        super(context);
        this.e = (byte) 96;
        this.S = new ama();
        this.Q = amaVar;
        this.R = fz9Var;
        cb3 cb3Var = lwbVar.H;
        this.s = cb3Var;
        this.O = lwbVar;
        this.w = lwbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        n9c.X(textView, l8c.d5, cb3Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setPadding(cn.M(21.0f), cn.M(6.0f), cn.M(21.0f), cn.M(8.0f));
        ema emaVar = new ema(this, getContext());
        this.T = emaVar;
        vla vlaVar = new vla(this, context, cb3Var);
        this.r = vlaVar;
        vlaVar.setClipToPadding(false);
        this.N = new zn9(vlaVar, true);
        mm4 mm4Var = new mm4(0, vlaVar);
        this.y = mm4Var;
        vlaVar.setLayoutManager(mm4Var);
        vlaVar.setNestedScrollingEnabled(true);
        ima imaVar = new ima(this);
        this.x = imaVar;
        vlaVar.setAdapter(imaVar);
        addView(vlaVar);
        this.d = new lr(vlaVar, (byte) 13);
        vlaVar.setOnScrollListener(new lk7(this, (byte) 24));
        vlaVar.setOnItemClickListener(new k0(this, lwbVar, (byte) 21));
        vlaVar.setOnItemLongClickListener(new yla(this, lwbVar));
        imaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = l8c.b5;
        int u0 = l8c.u0(i, cb3Var);
        this.e0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, mgf.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        n9c.h(i, cb3Var, view2);
        frameLayout.addView(view2, mgf.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(emaVar);
        frameLayout.addView(textView);
        zla zlaVar = new zla(this, getContext(), cb3Var);
        this.P = zlaVar;
        zlaVar.setHint(xo6.M0(2131745395, null));
        frameLayout.addView(zlaVar, mgf.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) pq7.v1(i).j0.x.f(storyItem.dialogId);
            lma lmaVar = sparseArray == null ? null : (lma) sparseArray.get(storyItem.id);
            TL_stories.StoryViews storyViews = storyItem.views;
            int i2 = storyViews == null ? 0 : storyViews.views_count;
            if (lmaVar != null) {
                if (lmaVar.a == i2) {
                    return;
                } else {
                    lmaVar.d();
                }
            }
            lma lmaVar2 = new lma(i, j, storyItem);
            lmaVar2.c();
            if (sparseArray == null) {
                mv6 mv6Var = pq7.v1(i).j0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                mv6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, lmaVar2);
        }
    }

    public final void a() {
        if (this.I == null || this.y.M0() <= this.x.c.size() - 10) {
            return;
        }
        this.I.c();
    }

    public final boolean b(TL_stories.StoryView storyView) {
        bsb bsbVar;
        utb utbVar;
        if (storyView == null) {
            return true;
        }
        int i = this.w;
        if (pq7.v1(i).R1().M(storyView) || pq7.v1(i).C0.indexOfKey(storyView.user_id) >= 0) {
            return false;
        }
        TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(storyView.user_id));
        sma smaVar = this.H;
        if (smaVar == null) {
            return true;
        }
        TL_stories.StoryItem storyItem = smaVar.a;
        if (storyItem != null) {
            if (storyItem.parsedPrivacy == null) {
                storyItem.parsedPrivacy = new utb(i, storyItem.privacy);
            }
            return this.H.a.parsedPrivacy.b(a2);
        }
        tpb tpbVar = smaVar.b;
        if (tpbVar == null || (bsbVar = tpbVar.c) == null || (utbVar = bsbVar.E0) == null) {
            return true;
        }
        return utbVar.b(a2);
    }

    public final void c(lma lmaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        ima imaVar = this.x;
        int size = imaVar.c.size();
        ama amaVar = this.S;
        if (TextUtils.isEmpty(amaVar.c) && !amaVar.b) {
            h();
        }
        imaVar.E();
        this.N.b(size - 1);
        a();
        if (this.K != null) {
            ArrayList arrayList = lmaVar.i;
            if (lmaVar != this.I || this.L >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.L; i < arrayList.size(); i++) {
                TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                    storyItem.dialogId = km3.n(tL_storyReactionPublicRepost.peer_id);
                    arrayList2.add(storyItem);
                }
            }
            this.L = arrayList.size();
            if (arrayList2.isEmpty()) {
                return;
            }
            this.K.F(arrayList2);
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int U;
        int i3 = 0;
        if (i == j38.E5) {
            if (this.H.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = pq7.v1(i4).j0.x(hwc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.H.b.e)) {
                            sma smaVar = this.H;
                            smaVar.b = null;
                            smaVar.a = storyItem;
                            f(this.d0, smaVar);
                            return;
                        }
                        i3++;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i != j38.d3) {
            return;
        }
        while (true) {
            vla vlaVar = this.r;
            if (i3 >= vlaVar.getChildCount()) {
                return;
            }
            View childAt = vlaVar.getChildAt(i3);
            if ((childAt instanceof zk9) && (U = RecyclerView.U(childAt)) >= 0) {
                ima imaVar = this.x;
                if (U < imaVar.c.size()) {
                    ((zk9) childAt).a(true, b(((fma) imaVar.c.get(U)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vla vlaVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            vlaVar = this.r;
            if (i2 >= vlaVar.getChildCount()) {
                break;
            }
            View childAt = vlaVar.getChildAt(i2);
            int V = RecyclerView.V(childAt);
            if (V < i || i == -1) {
                view = childAt;
                i = V;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : vlaVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            pma pmaVar = (pma) this;
            int intValue = ((Integer) pmaVar.getTag()).intValue();
            tma tmaVar = pmaVar.g0.e;
            nma nmaVar = tmaVar.h;
            if (intValue == tmaVar.I.getCurrentItem()) {
                nmaVar.setAlpha(Utilities.i(f / tmaVar.d, 1.0f, 0.0f));
                nmaVar.setTranslationY((-(tmaVar.d - f)) / 2.0f);
            }
        }
        this.b0.setBounds(-cn.M(6.0f), max, cn.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.b0.draw(canvas);
        if (this.c0) {
            this.c0 = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != vlaVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = vlaVar.getPaddingTop() / 2.0f;
                lr lrVar = this.d;
                if (translationY > paddingTop) {
                    lrVar.z((int) (-(vlaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    lrVar.z((int) frameLayout.getTranslationY());
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.r) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, cn.M(this.e), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    public final void e() {
        lma lmaVar = this.I;
        if (lmaVar != null) {
            lmaVar.r.remove(this);
        }
        lma lmaVar2 = this.J;
        this.I = lmaVar2;
        if (lmaVar2 == null) {
            return;
        }
        ArrayList arrayList = lmaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.I.e(this.S, this.a0, this.W);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, sma smaVar) {
        this.d0 = j;
        this.H = smaVar;
        h();
        g(false);
        if (smaVar == null || smaVar.a == null) {
            return;
        }
        h58 n = h58.n(this.w);
        int i = smaVar.a.id;
        if (j == n.getUserConfig().e()) {
            h58.o0.b(new b58(n, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        ama amaVar = this.S;
        boolean z2 = amaVar.b;
        ema emaVar = this.T;
        if (z2 != emaVar.s || !z) {
            ValueAnimator valueAnimator = emaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                emaVar.x.cancel();
            }
            emaVar.s = z2;
            if (z) {
                emaVar.e.set(emaVar.n);
                emaVar.f = emaVar.c.getAlpha();
                emaVar.h = emaVar.d.getAlpha();
                emaVar.r = 0.0f;
                emaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                emaVar.x = ofFloat;
                ofFloat.addUpdateListener(new mia(emaVar, (byte) 4));
                emaVar.x.addListener(new j59((Object) emaVar, (byte) 20));
                emaVar.x.setDuration(250L);
                emaVar.x.setInterpolator(m93.f);
                emaVar.x.start();
            } else {
                emaVar.r = 1.0f;
                emaVar.invalidate();
            }
        }
        boolean z3 = amaVar.a;
        ps9 ps9Var = emaVar.w;
        if (z3) {
            lma lmaVar = this.I;
            i = (lmaVar == null || !lmaVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        ps9Var.a(i, z);
    }

    public float getTopOffset() {
        return this.c.getTranslationY();
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        long j;
        lma lmaVar;
        lma lmaVar2;
        lma lmaVar3;
        lma lmaVar4;
        TL_stories.StoryViews storyViews;
        lma lmaVar5;
        ArrayList arrayList;
        this.V = false;
        this.a0 = false;
        this.W = false;
        TL_stories.StoryItem storyItem = this.H.a;
        zla zlaVar = this.P;
        TextView textView = this.h;
        ema emaVar = this.T;
        if (storyItem != null) {
            TL_stories.StoryViews storyViews2 = storyItem.views;
            if (storyViews2 != null) {
                int i = storyViews2.views_count;
                j = 0;
                this.V = i >= 15;
                int i2 = storyViews2.reactions_count;
                boolean z = g41.a;
                this.W = i2 >= 10;
                this.a0 = (storyItem.dialogId < 0 || i < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
            } else {
                j = 0;
            }
            int i3 = this.w;
            SparseArray sparseArray = (SparseArray) pq7.v1(i3).j0.x.f(storyItem.dialogId);
            lma lmaVar6 = sparseArray != null ? (lma) sparseArray.get(storyItem.id) : null;
            this.J = lmaVar6;
            TL_stories.StoryViews storyViews3 = storyItem.views;
            int i4 = storyViews3 == null ? 0 : storyViews3.views_count;
            ama amaVar = this.S;
            if (lmaVar6 != null) {
                if (lmaVar6.f || lmaVar6.a == i4) {
                    lmaVar6.e(amaVar, this.a0, this.W);
                    lmaVar = this.I;
                    if (lmaVar != null) {
                        lmaVar.r.remove(this);
                    }
                    lmaVar2 = this.J;
                    this.I = lmaVar2;
                    if (lmaVar2 != null && this.M) {
                        arrayList = lmaVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    lmaVar3 = this.I;
                    if (lmaVar3 != null || !lmaVar3.j || hwc.h(i3).p()) {
                        lmaVar4 = this.I;
                        if (!lmaVar4.e || lmaVar4.m || !lmaVar4.g.isEmpty() || !this.I.i.isEmpty() || !TextUtils.isEmpty(this.I.s.c)) {
                            storyViews = storyItem.views;
                            if (storyViews != null || storyViews.views_count == 0) {
                                this.V = false;
                                this.W = false;
                                this.a0 = false;
                                textView.setText(xo6.M0(this.I.f ? 2131745948 : 2131742980, null));
                                zlaVar.setVisibility(8);
                                emaVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                emaVar.setVisibility(0);
                                lma lmaVar7 = this.I;
                                if (lmaVar7.k) {
                                    textView.setText(xo6.M0(lmaVar7.f ? 2131745948 : 2131742980, null));
                                    this.V = false;
                                    this.W = false;
                                    this.a0 = false;
                                } else {
                                    if (lmaVar7.b() < 20 && this.I.b() < storyItem.views.views_count) {
                                        lmaVar5 = this.I;
                                        if (!lmaVar5.e && !lmaVar5.m) {
                                            this.V = false;
                                            this.W = false;
                                            this.a0 = false;
                                            textView.setText(xo6.M0(lmaVar5.f ? 2131745948 : 2131742980, null));
                                        }
                                    }
                                    lmaVar5 = this.I;
                                    this.V = !lmaVar5.f && storyItem.views.views_count >= 15;
                                    TL_stories.StoryViews storyViews4 = storyItem.views;
                                    int i5 = storyViews4.reactions_count;
                                    boolean z2 = g41.a;
                                    this.W = i5 >= 5;
                                    this.a0 = (storyItem.dialogId < j || storyViews4.views_count < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
                                    textView.setText(xo6.M0(lmaVar5.f ? 2131745948 : 2131742980, null));
                                }
                                zlaVar.setVisibility(this.V ? 0 : 8);
                                this.e = this.V ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.V = false;
                    this.W = false;
                    this.a0 = false;
                    textView.setText(xo6.M0(this.I.f ? 2131745948 : 2131742980, null));
                    zlaVar.setVisibility(8);
                    emaVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    lmaVar6.d();
                }
            }
            lma lmaVar8 = new lma(i3, this.d0, storyItem);
            this.J = lmaVar8;
            lmaVar8.e(amaVar, this.a0, this.W);
            this.J.c();
            if (sparseArray != null) {
                sparseArray.put(storyItem.id, this.J);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(storyItem.id, this.J);
                pq7.v1(i3).j0.x.k(storyItem.dialogId, sparseArray2);
            }
            lmaVar = this.I;
            if (lmaVar != null) {
            }
            lmaVar2 = this.J;
            this.I = lmaVar2;
            if (lmaVar2 != null) {
                arrayList = lmaVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            lmaVar3 = this.I;
            if (lmaVar3 != null) {
            }
            lmaVar4 = this.I;
            if (!lmaVar4.e) {
            }
            storyViews = storyItem.views;
            if (storyViews != null) {
            }
            this.V = false;
            this.W = false;
            this.a0 = false;
            textView.setText(xo6.M0(this.I.f ? 2131745948 : 2131742980, null));
            zlaVar.setVisibility(8);
            emaVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(xo6.M0(2131743246, null));
            zlaVar.setVisibility(8);
            emaVar.setVisibility(8);
        }
        emaVar.a.setVisibility(this.W ? 0 : 8);
        emaVar.c.setVisibility(this.a0 ? 0 : 8);
        emaVar.d.setVisibility(this.a0 ? 0 : 8);
        if (this.a0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = cn.M(this.e - 8);
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).topMargin = cn.M(this.e - 17);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        lma lmaVar = this.I;
        if (lmaVar != null) {
            ArrayList arrayList = lmaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.I.p.clear();
        }
        this.x.E();
        int i = this.w;
        j38.f(i).b(this, j38.E5);
        j38.f(i).b(this, j38.d3);
        setTag(R.id.bulletin_delegate_tag, new k00(this, (byte) 20));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.M = false;
        lma lmaVar = this.I;
        if (lmaVar != null) {
            lmaVar.r.remove(this);
        }
        int i = this.w;
        j38.f(i).n(this, j38.E5);
        j38.f(i).n(this, j38.d3);
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getY() < this.c.getTranslationY()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getY() < this.c.getTranslationY()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListBottomPadding(float f) {
        vla vlaVar = this.r;
        if (f != vlaVar.getPaddingBottom()) {
            vlaVar.setPadding(0, (int) f, 0, 0);
            vlaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.b0 = drawable;
    }

    @Override // e8c
    public final void updateColors() {
        try {
            int u0 = l8c.u0(l8c.b5, this.s);
            View view = this.a;
            if (view == null || u0 == this.e0) {
                return;
            }
            this.e0 = u0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
