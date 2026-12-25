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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class mla extends FrameLayout implements w6c, r28 {
    public static final /* synthetic */ int f0 = 0;
    public sla H;
    public lla I;
    public lla J;
    public pob K;
    public int L;
    public boolean M;
    public final zm9 N;
    public final nvb O;
    public final zka P;
    public final ala Q;
    public final yw9 R;
    public final ala S;
    public final ela T;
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
    public dla f;
    public final TextView h;
    public int n;
    public final uka r;
    public final ab3 s;
    public final int w;
    public final ila x;
    public final km4 y;

    public mla(nvb nvbVar, Context context, ala alaVar, yw9 yw9Var) {
        super(context);
        this.e = (byte) 96;
        this.S = new ala();
        this.Q = alaVar;
        this.R = yw9Var;
        ab3 ab3Var = nvbVar.H;
        this.s = ab3Var;
        this.O = nvbVar;
        this.w = nvbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        f8c.X(textView, d7c.d5, ab3Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setPadding(cn.M(21.0f), cn.M(6.0f), cn.M(21.0f), cn.M(8.0f));
        ela elaVar = new ela(this, getContext());
        this.T = elaVar;
        uka ukaVar = new uka(this, context, ab3Var);
        this.r = ukaVar;
        ukaVar.setClipToPadding(false);
        this.N = new zm9(ukaVar, true);
        km4 km4Var = new km4(0, ukaVar);
        this.y = km4Var;
        ukaVar.setLayoutManager(km4Var);
        ukaVar.setNestedScrollingEnabled(true);
        ila ilaVar = new ila(this);
        this.x = ilaVar;
        ukaVar.setAdapter(ilaVar);
        addView(ukaVar);
        this.d = new lr(ukaVar, (byte) 13);
        ukaVar.setOnScrollListener(new wj7(this, (byte) 24));
        ukaVar.setOnItemClickListener(new k0(this, nvbVar, (byte) 21));
        ukaVar.setOnItemLongClickListener(new xka(this, nvbVar));
        ilaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = d7c.b5;
        int u0 = d7c.u0(i, ab3Var);
        this.e0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, eff.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        f8c.h(i, ab3Var, view2);
        frameLayout.addView(view2, eff.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(elaVar);
        frameLayout.addView(textView);
        zka zkaVar = new zka(this, getContext(), ab3Var);
        this.P = zkaVar;
        zkaVar.setHint(uo6.M0(2131745398, null));
        frameLayout.addView(zkaVar, eff.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) cq7.w1(i).j0.x.f(storyItem.dialogId);
            lla llaVar = sparseArray == null ? null : (lla) sparseArray.get(storyItem.id);
            TL_stories.StoryViews storyViews = storyItem.views;
            int i2 = storyViews == null ? 0 : storyViews.views_count;
            if (llaVar != null) {
                if (llaVar.a == i2) {
                    return;
                } else {
                    llaVar.d();
                }
            }
            lla llaVar2 = new lla(i, j, storyItem);
            llaVar2.c();
            if (sparseArray == null) {
                jv6 jv6Var = cq7.w1(i).j0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                jv6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, llaVar2);
        }
    }

    public final void a() {
        if (this.I == null || this.y.M0() <= this.x.c.size() - 10) {
            return;
        }
        this.I.c();
    }

    public final boolean b(TL_stories.StoryView storyView) {
        crb crbVar;
        wsb wsbVar;
        if (storyView == null) {
            return true;
        }
        int i = this.w;
        if (cq7.w1(i).S1().M(storyView) || cq7.w1(i).C0.indexOfKey(storyView.user_id) >= 0) {
            return false;
        }
        TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(storyView.user_id));
        sla slaVar = this.H;
        if (slaVar == null) {
            return true;
        }
        TL_stories.StoryItem storyItem = slaVar.a;
        if (storyItem != null) {
            if (storyItem.parsedPrivacy == null) {
                storyItem.parsedPrivacy = new wsb(i, storyItem.privacy);
            }
            return this.H.a.parsedPrivacy.b(b2);
        }
        tob tobVar = slaVar.b;
        if (tobVar == null || (crbVar = tobVar.c) == null || (wsbVar = crbVar.E0) == null) {
            return true;
        }
        return wsbVar.b(b2);
    }

    public final void c(lla llaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        ila ilaVar = this.x;
        int size = ilaVar.c.size();
        ala alaVar = this.S;
        if (TextUtils.isEmpty(alaVar.c) && !alaVar.b) {
            h();
        }
        ilaVar.E();
        this.N.b(size - 1);
        a();
        if (this.K != null) {
            ArrayList arrayList = llaVar.i;
            if (llaVar != this.I || this.L >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.L; i < arrayList.size(); i++) {
                TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                    storyItem.dialogId = im3.n(tL_storyReactionPublicRepost.peer_id);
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

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int U;
        int i3 = 0;
        if (i == v28.E5) {
            if (this.H.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = cq7.w1(i4).j0.x(yuc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.H.b.e)) {
                            sla slaVar = this.H;
                            slaVar.b = null;
                            slaVar.a = storyItem;
                            f(this.d0, slaVar);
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
        if (i != v28.d3) {
            return;
        }
        while (true) {
            uka ukaVar = this.r;
            if (i3 >= ukaVar.getChildCount()) {
                return;
            }
            View childAt = ukaVar.getChildAt(i3);
            if ((childAt instanceof yj9) && (U = RecyclerView.U(childAt)) >= 0) {
                ila ilaVar = this.x;
                if (U < ilaVar.c.size()) {
                    ((yj9) childAt).a(true, b(((fla) ilaVar.c.get(U)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        uka ukaVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            ukaVar = this.r;
            if (i2 >= ukaVar.getChildCount()) {
                break;
            }
            View childAt = ukaVar.getChildAt(i2);
            int V = RecyclerView.V(childAt);
            if (V < i || i == -1) {
                view = childAt;
                i = V;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : ukaVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            pla plaVar = (pla) this;
            int intValue = ((Integer) plaVar.getTag()).intValue();
            tla tlaVar = plaVar.g0.e;
            nla nlaVar = tlaVar.h;
            if (intValue == tlaVar.I.getCurrentItem()) {
                nlaVar.setAlpha(Utilities.i(f / tlaVar.d, 1.0f, 0.0f));
                nlaVar.setTranslationY((-(tlaVar.d - f)) / 2.0f);
            }
        }
        this.b0.setBounds(-cn.M(6.0f), max, cn.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.b0.draw(canvas);
        if (this.c0) {
            this.c0 = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != ukaVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = ukaVar.getPaddingTop() / 2.0f;
                lr lrVar = this.d;
                if (translationY > paddingTop) {
                    lrVar.z((int) (-(ukaVar.getPaddingTop() - frameLayout.getTranslationY())));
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
        lla llaVar = this.I;
        if (llaVar != null) {
            llaVar.r.remove(this);
        }
        lla llaVar2 = this.J;
        this.I = llaVar2;
        if (llaVar2 == null) {
            return;
        }
        ArrayList arrayList = llaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.I.e(this.S, this.a0, this.W);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, sla slaVar) {
        this.d0 = j;
        this.H = slaVar;
        h();
        g(false);
        if (slaVar == null || slaVar.a == null) {
            return;
        }
        t48 n = t48.n(this.w);
        int i = slaVar.a.id;
        if (j == n.getUserConfig().e()) {
            t48.o0.b(new n48(n, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        ala alaVar = this.S;
        boolean z2 = alaVar.b;
        ela elaVar = this.T;
        if (z2 != elaVar.s || !z) {
            ValueAnimator valueAnimator = elaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                elaVar.x.cancel();
            }
            elaVar.s = z2;
            if (z) {
                elaVar.e.set(elaVar.n);
                elaVar.f = elaVar.c.getAlpha();
                elaVar.h = elaVar.d.getAlpha();
                elaVar.r = 0.0f;
                elaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                elaVar.x = ofFloat;
                ofFloat.addUpdateListener(new nfa(elaVar, (byte) 5));
                elaVar.x.addListener(new k49((Object) elaVar, (byte) 20));
                elaVar.x.setDuration(250L);
                elaVar.x.setInterpolator(k93.f);
                elaVar.x.start();
            } else {
                elaVar.r = 1.0f;
                elaVar.invalidate();
            }
        }
        boolean z3 = alaVar.a;
        pr9 pr9Var = elaVar.w;
        if (z3) {
            lla llaVar = this.I;
            i = (llaVar == null || !llaVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        pr9Var.a(i, z);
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
        lla llaVar;
        lla llaVar2;
        lla llaVar3;
        lla llaVar4;
        TL_stories.StoryViews storyViews;
        lla llaVar5;
        ArrayList arrayList;
        this.V = false;
        this.a0 = false;
        this.W = false;
        TL_stories.StoryItem storyItem = this.H.a;
        zka zkaVar = this.P;
        TextView textView = this.h;
        ela elaVar = this.T;
        if (storyItem != null) {
            TL_stories.StoryViews storyViews2 = storyItem.views;
            if (storyViews2 != null) {
                int i = storyViews2.views_count;
                j = 0;
                this.V = i >= 15;
                int i2 = storyViews2.reactions_count;
                boolean z = e41.a;
                this.W = i2 >= 10;
                this.a0 = (storyItem.dialogId < 0 || i < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
            } else {
                j = 0;
            }
            int i3 = this.w;
            SparseArray sparseArray = (SparseArray) cq7.w1(i3).j0.x.f(storyItem.dialogId);
            lla llaVar6 = sparseArray != null ? (lla) sparseArray.get(storyItem.id) : null;
            this.J = llaVar6;
            TL_stories.StoryViews storyViews3 = storyItem.views;
            int i4 = storyViews3 == null ? 0 : storyViews3.views_count;
            ala alaVar = this.S;
            if (llaVar6 != null) {
                if (llaVar6.f || llaVar6.a == i4) {
                    llaVar6.e(alaVar, this.a0, this.W);
                    llaVar = this.I;
                    if (llaVar != null) {
                        llaVar.r.remove(this);
                    }
                    llaVar2 = this.J;
                    this.I = llaVar2;
                    if (llaVar2 != null && this.M) {
                        arrayList = llaVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    llaVar3 = this.I;
                    if (llaVar3 != null || !llaVar3.j || yuc.h(i3).p()) {
                        llaVar4 = this.I;
                        if (!llaVar4.e || llaVar4.m || !llaVar4.g.isEmpty() || !this.I.i.isEmpty() || !TextUtils.isEmpty(this.I.s.c)) {
                            storyViews = storyItem.views;
                            if (storyViews != null || storyViews.views_count == 0) {
                                this.V = false;
                                this.W = false;
                                this.a0 = false;
                                textView.setText(uo6.M0(this.I.f ? 2131745951 : 2131742983, null));
                                zkaVar.setVisibility(8);
                                elaVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                elaVar.setVisibility(0);
                                lla llaVar7 = this.I;
                                if (llaVar7.k) {
                                    textView.setText(uo6.M0(llaVar7.f ? 2131745951 : 2131742983, null));
                                    this.V = false;
                                    this.W = false;
                                    this.a0 = false;
                                } else {
                                    if (llaVar7.b() < 20 && this.I.b() < storyItem.views.views_count) {
                                        llaVar5 = this.I;
                                        if (!llaVar5.e && !llaVar5.m) {
                                            this.V = false;
                                            this.W = false;
                                            this.a0 = false;
                                            textView.setText(uo6.M0(llaVar5.f ? 2131745951 : 2131742983, null));
                                        }
                                    }
                                    llaVar5 = this.I;
                                    this.V = !llaVar5.f && storyItem.views.views_count >= 15;
                                    TL_stories.StoryViews storyViews4 = storyItem.views;
                                    int i5 = storyViews4.reactions_count;
                                    boolean z2 = e41.a;
                                    this.W = i5 >= 5;
                                    this.a0 = (storyItem.dialogId < j || storyViews4.views_count < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
                                    textView.setText(uo6.M0(llaVar5.f ? 2131745951 : 2131742983, null));
                                }
                                zkaVar.setVisibility(this.V ? 0 : 8);
                                this.e = this.V ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.V = false;
                    this.W = false;
                    this.a0 = false;
                    textView.setText(uo6.M0(this.I.f ? 2131745951 : 2131742983, null));
                    zkaVar.setVisibility(8);
                    elaVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    llaVar6.d();
                }
            }
            lla llaVar8 = new lla(i3, this.d0, storyItem);
            this.J = llaVar8;
            llaVar8.e(alaVar, this.a0, this.W);
            this.J.c();
            if (sparseArray != null) {
                sparseArray.put(storyItem.id, this.J);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(storyItem.id, this.J);
                cq7.w1(i3).j0.x.k(storyItem.dialogId, sparseArray2);
            }
            llaVar = this.I;
            if (llaVar != null) {
            }
            llaVar2 = this.J;
            this.I = llaVar2;
            if (llaVar2 != null) {
                arrayList = llaVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            llaVar3 = this.I;
            if (llaVar3 != null) {
            }
            llaVar4 = this.I;
            if (!llaVar4.e) {
            }
            storyViews = storyItem.views;
            if (storyViews != null) {
            }
            this.V = false;
            this.W = false;
            this.a0 = false;
            textView.setText(uo6.M0(this.I.f ? 2131745951 : 2131742983, null));
            zkaVar.setVisibility(8);
            elaVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(uo6.M0(2131743249, null));
            zkaVar.setVisibility(8);
            elaVar.setVisibility(8);
        }
        elaVar.a.setVisibility(this.W ? 0 : 8);
        elaVar.c.setVisibility(this.a0 ? 0 : 8);
        elaVar.d.setVisibility(this.a0 ? 0 : 8);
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
        lla llaVar = this.I;
        if (llaVar != null) {
            ArrayList arrayList = llaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.I.p.clear();
        }
        this.x.E();
        int i = this.w;
        v28.f(i).b(this, v28.E5);
        v28.f(i).b(this, v28.d3);
        setTag(R.id.bulletin_delegate_tag, new k00(this, (byte) 20));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.M = false;
        lla llaVar = this.I;
        if (llaVar != null) {
            llaVar.r.remove(this);
        }
        int i = this.w;
        v28.f(i).n(this, v28.E5);
        v28.f(i).n(this, v28.d3);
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
        uka ukaVar = this.r;
        if (f != ukaVar.getPaddingBottom()) {
            ukaVar.setPadding(0, (int) f, 0, 0);
            ukaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.b0 = drawable;
    }

    @Override // w6c
    public final void updateColors() {
        try {
            int u0 = d7c.u0(d7c.b5, this.s);
            View view = this.a;
            if (view == null || u0 == this.e0) {
                return;
            }
            this.e0 = u0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
