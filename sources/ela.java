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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class ela extends FrameLayout implements ypd, m28 {
    public static final /* synthetic */ int f0 = 0;
    public kla H;
    public dla I;
    public dla J;
    public iob K;
    public int L;
    public boolean M;
    public final um9 N;
    public final gvb O;
    public final rka P;
    public final ska Q;
    public final sw9 R;
    public final ska S;
    public final wka T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final View a;
    public boolean a0;
    public final View b;
    public Drawable b0;
    public final FrameLayout c;
    public boolean c0;
    public final jr d;
    public long d0;
    public byte e;
    public int e0;
    public vka f;
    public final TextView h;
    public int n;
    public final nka r;
    public final ta3 s;
    public final int w;
    public final ala x;
    public final em4 y;

    public ela(gvb gvbVar, Context context, ska skaVar, sw9 sw9Var) {
        super(context);
        this.e = (byte) 96;
        this.S = new ska();
        this.Q = skaVar;
        this.R = sw9Var;
        ta3 ta3Var = gvbVar.H;
        this.s = ta3Var;
        this.O = gvbVar;
        this.w = gvbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        hrd.X(textView, fqd.d5, ta3Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setPadding(an.M(21.0f), an.M(6.0f), an.M(21.0f), an.M(8.0f));
        wka wkaVar = new wka(this, getContext());
        this.T = wkaVar;
        nka nkaVar = new nka(this, context, ta3Var);
        this.r = nkaVar;
        nkaVar.setClipToPadding(false);
        this.N = new um9(nkaVar, true);
        em4 em4Var = new em4(0, nkaVar);
        this.y = em4Var;
        nkaVar.setLayoutManager(em4Var);
        nkaVar.setNestedScrollingEnabled(true);
        ala alaVar = new ala(this);
        this.x = alaVar;
        nkaVar.setAdapter(alaVar);
        addView(nkaVar);
        this.d = new jr(nkaVar, (byte) 13);
        nkaVar.setOnScrollListener(new nj7(this, (byte) 24));
        nkaVar.setOnItemClickListener(new k0(this, gvbVar, (byte) 21));
        nkaVar.setOnItemLongClickListener(new qka(this, gvbVar));
        alaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = fqd.b5;
        int u0 = fqd.u0(i, ta3Var);
        this.e0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, hyg.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        hrd.h(i, ta3Var, view2);
        frameLayout.addView(view2, hyg.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(wkaVar);
        frameLayout.addView(textView);
        rka rkaVar = new rka(this, getContext(), ta3Var);
        this.P = rkaVar;
        rkaVar.setHint(oo6.M0(2131745398, null));
        frameLayout.addView(rkaVar, hyg.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) wp7.w1(i).j0.x.f(storyItem.dialogId);
            dla dlaVar = sparseArray == null ? null : (dla) sparseArray.get(storyItem.id);
            TL_stories.StoryViews storyViews = storyItem.views;
            int i2 = storyViews == null ? 0 : storyViews.views_count;
            if (dlaVar != null) {
                if (dlaVar.a == i2) {
                    return;
                } else {
                    dlaVar.d();
                }
            }
            dla dlaVar2 = new dla(i, j, storyItem);
            dlaVar2.c();
            if (sparseArray == null) {
                dv6 dv6Var = wp7.w1(i).j0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                dv6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, dlaVar2);
        }
    }

    public final void a() {
        if (this.I == null || this.y.M0() <= this.x.c.size() - 10) {
            return;
        }
        this.I.c();
    }

    public final boolean b(TL_stories.StoryView storyView) {
        vqb vqbVar;
        osb osbVar;
        if (storyView == null) {
            return true;
        }
        int i = this.w;
        if (wp7.w1(i).S1().M(storyView) || wp7.w1(i).C0.indexOfKey(storyView.user_id) >= 0) {
            return false;
        }
        TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(storyView.user_id));
        kla klaVar = this.H;
        if (klaVar == null) {
            return true;
        }
        TL_stories.StoryItem storyItem = klaVar.a;
        if (storyItem != null) {
            if (storyItem.parsedPrivacy == null) {
                storyItem.parsedPrivacy = new osb(i, storyItem.privacy);
            }
            return this.H.a.parsedPrivacy.b(b2);
        }
        mob mobVar = klaVar.b;
        if (mobVar == null || (vqbVar = mobVar.c) == null || (osbVar = vqbVar.E0) == null) {
            return true;
        }
        return osbVar.b(b2);
    }

    public final void c(dla dlaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        ala alaVar = this.x;
        int size = alaVar.c.size();
        ska skaVar = this.S;
        if (TextUtils.isEmpty(skaVar.c) && !skaVar.b) {
            h();
        }
        alaVar.E();
        this.N.b(size - 1);
        a();
        if (this.K != null) {
            ArrayList arrayList = dlaVar.i;
            if (dlaVar != this.I || this.L >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.L; i < arrayList.size(); i++) {
                TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                    storyItem.dialogId = cm3.n(tL_storyReactionPublicRepost.peer_id);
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

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int U;
        int i3 = 0;
        if (i == q28.E5) {
            if (this.H.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = wp7.w1(i4).j0.x(aee.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.H.b.e)) {
                            kla klaVar = this.H;
                            klaVar.b = null;
                            klaVar.a = storyItem;
                            f(this.d0, klaVar);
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
        if (i != q28.d3) {
            return;
        }
        while (true) {
            nka nkaVar = this.r;
            if (i3 >= nkaVar.getChildCount()) {
                return;
            }
            View childAt = nkaVar.getChildAt(i3);
            if ((childAt instanceof tj9) && (U = RecyclerView.U(childAt)) >= 0) {
                ala alaVar = this.x;
                if (U < alaVar.c.size()) {
                    ((tj9) childAt).a(true, b(((xka) alaVar.c.get(U)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        nka nkaVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            nkaVar = this.r;
            if (i2 >= nkaVar.getChildCount()) {
                break;
            }
            View childAt = nkaVar.getChildAt(i2);
            int V = RecyclerView.V(childAt);
            if (V < i || i == -1) {
                view = childAt;
                i = V;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : nkaVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            hla hlaVar = (hla) this;
            int intValue = ((Integer) hlaVar.getTag()).intValue();
            lla llaVar = hlaVar.g0.e;
            fla flaVar = llaVar.h;
            if (intValue == llaVar.I.getCurrentItem()) {
                flaVar.setAlpha(Utilities.i(f / llaVar.d, 1.0f, 0.0f));
                flaVar.setTranslationY((-(llaVar.d - f)) / 2.0f);
            }
        }
        this.b0.setBounds(-an.M(6.0f), max, an.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.b0.draw(canvas);
        if (this.c0) {
            this.c0 = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != nkaVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = nkaVar.getPaddingTop() / 2.0f;
                jr jrVar = this.d;
                if (translationY > paddingTop) {
                    jrVar.A((int) (-(nkaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    jrVar.A((int) frameLayout.getTranslationY());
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
        canvas.clipRect(0, an.M(this.e), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    public final void e() {
        dla dlaVar = this.I;
        if (dlaVar != null) {
            dlaVar.r.remove(this);
        }
        dla dlaVar2 = this.J;
        this.I = dlaVar2;
        if (dlaVar2 == null) {
            return;
        }
        ArrayList arrayList = dlaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.I.e(this.S, this.a0, this.W);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, kla klaVar) {
        this.d0 = j;
        this.H = klaVar;
        h();
        g(false);
        if (klaVar == null || klaVar.a == null) {
            return;
        }
        o48 n = o48.n(this.w);
        int i = klaVar.a.id;
        if (j == n.getUserConfig().e()) {
            o48.o0.b(new i48(n, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        ska skaVar = this.S;
        boolean z2 = skaVar.b;
        wka wkaVar = this.T;
        if (z2 != wkaVar.s || !z) {
            ValueAnimator valueAnimator = wkaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                wkaVar.x.cancel();
            }
            wkaVar.s = z2;
            if (z) {
                wkaVar.e.set(wkaVar.n);
                wkaVar.f = wkaVar.c.getAlpha();
                wkaVar.h = wkaVar.d.getAlpha();
                wkaVar.r = 0.0f;
                wkaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                wkaVar.x = ofFloat;
                ofFloat.addUpdateListener(new gfa(wkaVar, (byte) 5));
                wkaVar.x.addListener(new f49((Object) wkaVar, (byte) 21));
                wkaVar.x.setDuration(250L);
                wkaVar.x.setInterpolator(c93.f);
                wkaVar.x.start();
            } else {
                wkaVar.r = 1.0f;
                wkaVar.invalidate();
            }
        }
        boolean z3 = skaVar.a;
        kr9 kr9Var = wkaVar.w;
        if (z3) {
            dla dlaVar = this.I;
            i = (dlaVar == null || !dlaVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        kr9Var.a(i, z);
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
        dla dlaVar;
        dla dlaVar2;
        dla dlaVar3;
        dla dlaVar4;
        TL_stories.StoryViews storyViews;
        dla dlaVar5;
        ArrayList arrayList;
        this.V = false;
        this.a0 = false;
        this.W = false;
        TL_stories.StoryItem storyItem = this.H.a;
        rka rkaVar = this.P;
        TextView textView = this.h;
        wka wkaVar = this.T;
        if (storyItem != null) {
            TL_stories.StoryViews storyViews2 = storyItem.views;
            if (storyViews2 != null) {
                int i = storyViews2.views_count;
                j = 0;
                this.V = i >= 15;
                int i2 = storyViews2.reactions_count;
                boolean z = z31.a;
                this.W = i2 >= 10;
                this.a0 = (storyItem.dialogId < 0 || i < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
            } else {
                j = 0;
            }
            int i3 = this.w;
            SparseArray sparseArray = (SparseArray) wp7.w1(i3).j0.x.f(storyItem.dialogId);
            dla dlaVar6 = sparseArray != null ? (dla) sparseArray.get(storyItem.id) : null;
            this.J = dlaVar6;
            TL_stories.StoryViews storyViews3 = storyItem.views;
            int i4 = storyViews3 == null ? 0 : storyViews3.views_count;
            ska skaVar = this.S;
            if (dlaVar6 != null) {
                if (dlaVar6.f || dlaVar6.a == i4) {
                    dlaVar6.e(skaVar, this.a0, this.W);
                    dlaVar = this.I;
                    if (dlaVar != null) {
                        dlaVar.r.remove(this);
                    }
                    dlaVar2 = this.J;
                    this.I = dlaVar2;
                    if (dlaVar2 != null && this.M) {
                        arrayList = dlaVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    dlaVar3 = this.I;
                    if (dlaVar3 != null || !dlaVar3.j || aee.h(i3).p()) {
                        dlaVar4 = this.I;
                        if (!dlaVar4.e || dlaVar4.m || !dlaVar4.g.isEmpty() || !this.I.i.isEmpty() || !TextUtils.isEmpty(this.I.s.c)) {
                            storyViews = storyItem.views;
                            if (storyViews != null || storyViews.views_count == 0) {
                                this.V = false;
                                this.W = false;
                                this.a0 = false;
                                textView.setText(oo6.M0(this.I.f ? 2131745951 : 2131742983, null));
                                rkaVar.setVisibility(8);
                                wkaVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                wkaVar.setVisibility(0);
                                dla dlaVar7 = this.I;
                                if (dlaVar7.k) {
                                    textView.setText(oo6.M0(dlaVar7.f ? 2131745951 : 2131742983, null));
                                    this.V = false;
                                    this.W = false;
                                    this.a0 = false;
                                } else {
                                    if (dlaVar7.b() < 20 && this.I.b() < storyItem.views.views_count) {
                                        dlaVar5 = this.I;
                                        if (!dlaVar5.e && !dlaVar5.m) {
                                            this.V = false;
                                            this.W = false;
                                            this.a0 = false;
                                            textView.setText(oo6.M0(dlaVar5.f ? 2131745951 : 2131742983, null));
                                        }
                                    }
                                    dlaVar5 = this.I;
                                    this.V = !dlaVar5.f && storyItem.views.views_count >= 15;
                                    TL_stories.StoryViews storyViews4 = storyItem.views;
                                    int i5 = storyViews4.reactions_count;
                                    boolean z2 = z31.a;
                                    this.W = i5 >= 5;
                                    this.a0 = (storyItem.dialogId < j || storyViews4.views_count < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
                                    textView.setText(oo6.M0(dlaVar5.f ? 2131745951 : 2131742983, null));
                                }
                                rkaVar.setVisibility(this.V ? 0 : 8);
                                this.e = this.V ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.V = false;
                    this.W = false;
                    this.a0 = false;
                    textView.setText(oo6.M0(this.I.f ? 2131745951 : 2131742983, null));
                    rkaVar.setVisibility(8);
                    wkaVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    dlaVar6.d();
                }
            }
            dla dlaVar8 = new dla(i3, this.d0, storyItem);
            this.J = dlaVar8;
            dlaVar8.e(skaVar, this.a0, this.W);
            this.J.c();
            if (sparseArray != null) {
                sparseArray.put(storyItem.id, this.J);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(storyItem.id, this.J);
                wp7.w1(i3).j0.x.k(storyItem.dialogId, sparseArray2);
            }
            dlaVar = this.I;
            if (dlaVar != null) {
            }
            dlaVar2 = this.J;
            this.I = dlaVar2;
            if (dlaVar2 != null) {
                arrayList = dlaVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            dlaVar3 = this.I;
            if (dlaVar3 != null) {
            }
            dlaVar4 = this.I;
            if (!dlaVar4.e) {
            }
            storyViews = storyItem.views;
            if (storyViews != null) {
            }
            this.V = false;
            this.W = false;
            this.a0 = false;
            textView.setText(oo6.M0(this.I.f ? 2131745951 : 2131742983, null));
            rkaVar.setVisibility(8);
            wkaVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(oo6.M0(2131743249, null));
            rkaVar.setVisibility(8);
            wkaVar.setVisibility(8);
        }
        wkaVar.a.setVisibility(this.W ? 0 : 8);
        wkaVar.c.setVisibility(this.a0 ? 0 : 8);
        wkaVar.d.setVisibility(this.a0 ? 0 : 8);
        if (this.a0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = an.M(this.e - 8);
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).topMargin = an.M(this.e - 17);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        dla dlaVar = this.I;
        if (dlaVar != null) {
            ArrayList arrayList = dlaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.I.p.clear();
        }
        this.x.E();
        int i = this.w;
        q28.f(i).b(this, q28.E5);
        q28.f(i).b(this, q28.d3);
        setTag(R.id.bulletin_delegate_tag, new i00(this, (byte) 20));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.M = false;
        dla dlaVar = this.I;
        if (dlaVar != null) {
            dlaVar.r.remove(this);
        }
        int i = this.w;
        q28.f(i).n(this, q28.E5);
        q28.f(i).n(this, q28.d3);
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
        nka nkaVar = this.r;
        if (f != nkaVar.getPaddingBottom()) {
            nkaVar.setPadding(0, (int) f, 0, 0);
            nkaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.b0 = drawable;
    }

    @Override // ypd
    public final void updateColors() {
        try {
            int u0 = fqd.u0(fqd.b5, this.s);
            View view = this.a;
            if (view == null || u0 == this.e0) {
                return;
            }
            this.e0 = u0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
