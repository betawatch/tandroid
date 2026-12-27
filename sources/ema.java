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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class ema extends FrameLayout implements hrd, a38 {
    public static final /* synthetic */ int f0 = 0;
    public kma H;
    public dma I;
    public dma J;
    public hpb K;
    public int L;
    public boolean M;
    public final tn9 N;
    public final ewb O;
    public final rla P;
    public final sla Q;
    public final rx9 R;
    public final sla S;
    public final wla T;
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
    public vla f;
    public final TextView h;
    public int n;
    public final nla r;
    public final ua3 s;
    public final int w;
    public final ama x;
    public final fm4 y;

    public ema(ewb ewbVar, Context context, sla slaVar, rx9 rx9Var) {
        super(context);
        this.e = (byte) 96;
        this.S = new sla();
        this.Q = slaVar;
        this.R = rx9Var;
        ua3 ua3Var = ewbVar.H;
        this.s = ua3Var;
        this.O = ewbVar;
        this.w = ewbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        qsd.X(textView, ord.d5, ua3Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setPadding(an.M(21.0f), an.M(6.0f), an.M(21.0f), an.M(8.0f));
        wla wlaVar = new wla(this, getContext());
        this.T = wlaVar;
        nla nlaVar = new nla(this, context, ua3Var);
        this.r = nlaVar;
        nlaVar.setClipToPadding(false);
        this.N = new tn9(nlaVar, true);
        fm4 fm4Var = new fm4(0, nlaVar);
        this.y = fm4Var;
        nlaVar.setLayoutManager(fm4Var);
        nlaVar.setNestedScrollingEnabled(true);
        ama amaVar = new ama(this);
        this.x = amaVar;
        nlaVar.setAdapter(amaVar);
        addView(nlaVar);
        this.d = new jr(nlaVar, (byte) 13);
        nlaVar.setOnScrollListener(new bk7(this, (byte) 24));
        nlaVar.setOnItemClickListener(new k0(this, ewbVar, (byte) 21));
        nlaVar.setOnItemLongClickListener(new qla(this, ewbVar));
        amaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = ord.b5;
        int u0 = ord.u0(i, ua3Var);
        this.e0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, tzg.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        qsd.h(i, ua3Var, view2);
        frameLayout.addView(view2, tzg.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(wlaVar);
        frameLayout.addView(textView);
        rla rlaVar = new rla(this, getContext(), ua3Var);
        this.P = rlaVar;
        rlaVar.setHint(qo6.M0(2131745398, null));
        frameLayout.addView(rlaVar, tzg.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) kq7.w1(i).j0.x.f(storyItem.dialogId);
            dma dmaVar = sparseArray == null ? null : (dma) sparseArray.get(storyItem.id);
            TL_stories.StoryViews storyViews = storyItem.views;
            int i2 = storyViews == null ? 0 : storyViews.views_count;
            if (dmaVar != null) {
                if (dmaVar.a == i2) {
                    return;
                } else {
                    dmaVar.d();
                }
            }
            dma dmaVar2 = new dma(i, j, storyItem);
            dmaVar2.c();
            if (sparseArray == null) {
                fv6 fv6Var = kq7.w1(i).j0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                fv6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, dmaVar2);
        }
    }

    public final void a() {
        if (this.I == null || this.y.M0() <= this.x.c.size() - 10) {
            return;
        }
        this.I.c();
    }

    public final boolean b(TL_stories.StoryView storyView) {
        urb urbVar;
        ntb ntbVar;
        if (storyView == null) {
            return true;
        }
        int i = this.w;
        if (kq7.w1(i).S1().M(storyView) || kq7.w1(i).C0.indexOfKey(storyView.user_id) >= 0) {
            return false;
        }
        TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(storyView.user_id));
        kma kmaVar = this.H;
        if (kmaVar == null) {
            return true;
        }
        TL_stories.StoryItem storyItem = kmaVar.a;
        if (storyItem != null) {
            if (storyItem.parsedPrivacy == null) {
                storyItem.parsedPrivacy = new ntb(i, storyItem.privacy);
            }
            return this.H.a.parsedPrivacy.b(b2);
        }
        mpb mpbVar = kmaVar.b;
        if (mpbVar == null || (urbVar = mpbVar.c) == null || (ntbVar = urbVar.E0) == null) {
            return true;
        }
        return ntbVar.b(b2);
    }

    public final void c(dma dmaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        ama amaVar = this.x;
        int size = amaVar.c.size();
        sla slaVar = this.S;
        if (TextUtils.isEmpty(slaVar.c) && !slaVar.b) {
            h();
        }
        amaVar.E();
        this.N.b(size - 1);
        a();
        if (this.K != null) {
            ArrayList arrayList = dmaVar.i;
            if (dmaVar != this.I || this.L >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.L; i < arrayList.size(); i++) {
                TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                    storyItem.dialogId = dm3.n(tL_storyReactionPublicRepost.peer_id);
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

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int U;
        int i3 = 0;
        if (i == e38.E5) {
            if (this.H.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = kq7.w1(i4).j0.x(mfe.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.H.b.e)) {
                            kma kmaVar = this.H;
                            kmaVar.b = null;
                            kmaVar.a = storyItem;
                            f(this.d0, kmaVar);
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
        if (i != e38.d3) {
            return;
        }
        while (true) {
            nla nlaVar = this.r;
            if (i3 >= nlaVar.getChildCount()) {
                return;
            }
            View childAt = nlaVar.getChildAt(i3);
            if ((childAt instanceof tk9) && (U = RecyclerView.U(childAt)) >= 0) {
                ama amaVar = this.x;
                if (U < amaVar.c.size()) {
                    ((tk9) childAt).a(true, b(((xla) amaVar.c.get(U)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        nla nlaVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            nlaVar = this.r;
            if (i2 >= nlaVar.getChildCount()) {
                break;
            }
            View childAt = nlaVar.getChildAt(i2);
            int V = RecyclerView.V(childAt);
            if (V < i || i == -1) {
                view = childAt;
                i = V;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : nlaVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            hma hmaVar = (hma) this;
            int intValue = ((Integer) hmaVar.getTag()).intValue();
            lma lmaVar = hmaVar.g0.e;
            fma fmaVar = lmaVar.h;
            if (intValue == lmaVar.I.getCurrentItem()) {
                fmaVar.setAlpha(Utilities.i(f / lmaVar.d, 1.0f, 0.0f));
                fmaVar.setTranslationY((-(lmaVar.d - f)) / 2.0f);
            }
        }
        this.b0.setBounds(-an.M(6.0f), max, an.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.b0.draw(canvas);
        if (this.c0) {
            this.c0 = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != nlaVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = nlaVar.getPaddingTop() / 2.0f;
                jr jrVar = this.d;
                if (translationY > paddingTop) {
                    jrVar.A((int) (-(nlaVar.getPaddingTop() - frameLayout.getTranslationY())));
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
        dma dmaVar = this.I;
        if (dmaVar != null) {
            dmaVar.r.remove(this);
        }
        dma dmaVar2 = this.J;
        this.I = dmaVar2;
        if (dmaVar2 == null) {
            return;
        }
        ArrayList arrayList = dmaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.I.e(this.S, this.a0, this.W);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, kma kmaVar) {
        this.d0 = j;
        this.H = kmaVar;
        h();
        g(false);
        if (kmaVar == null || kmaVar.a == null) {
            return;
        }
        c58 n = c58.n(this.w);
        int i = kmaVar.a.id;
        if (j == n.getUserConfig().e()) {
            c58.o0.b(new w48(n, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        sla slaVar = this.S;
        boolean z2 = slaVar.b;
        wla wlaVar = this.T;
        if (z2 != wlaVar.s || !z) {
            ValueAnimator valueAnimator = wlaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                wlaVar.x.cancel();
            }
            wlaVar.s = z2;
            if (z) {
                wlaVar.e.set(wlaVar.n);
                wlaVar.f = wlaVar.c.getAlpha();
                wlaVar.h = wlaVar.d.getAlpha();
                wlaVar.r = 0.0f;
                wlaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                wlaVar.x = ofFloat;
                ofFloat.addUpdateListener(new fga(wlaVar, (byte) 5));
                wlaVar.x.addListener(new e59((Object) wlaVar, (byte) 21));
                wlaVar.x.setDuration(250L);
                wlaVar.x.setInterpolator(d93.f);
                wlaVar.x.start();
            } else {
                wlaVar.r = 1.0f;
                wlaVar.invalidate();
            }
        }
        boolean z3 = slaVar.a;
        js9 js9Var = wlaVar.w;
        if (z3) {
            dma dmaVar = this.I;
            i = (dmaVar == null || !dmaVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        js9Var.a(i, z);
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
        dma dmaVar;
        dma dmaVar2;
        dma dmaVar3;
        dma dmaVar4;
        TL_stories.StoryViews storyViews;
        dma dmaVar5;
        ArrayList arrayList;
        this.V = false;
        this.a0 = false;
        this.W = false;
        TL_stories.StoryItem storyItem = this.H.a;
        rla rlaVar = this.P;
        TextView textView = this.h;
        wla wlaVar = this.T;
        if (storyItem != null) {
            TL_stories.StoryViews storyViews2 = storyItem.views;
            if (storyViews2 != null) {
                int i = storyViews2.views_count;
                j = 0;
                this.V = i >= 15;
                int i2 = storyViews2.reactions_count;
                boolean z = a41.a;
                this.W = i2 >= 10;
                this.a0 = (storyItem.dialogId < 0 || i < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
            } else {
                j = 0;
            }
            int i3 = this.w;
            SparseArray sparseArray = (SparseArray) kq7.w1(i3).j0.x.f(storyItem.dialogId);
            dma dmaVar6 = sparseArray != null ? (dma) sparseArray.get(storyItem.id) : null;
            this.J = dmaVar6;
            TL_stories.StoryViews storyViews3 = storyItem.views;
            int i4 = storyViews3 == null ? 0 : storyViews3.views_count;
            sla slaVar = this.S;
            if (dmaVar6 != null) {
                if (dmaVar6.f || dmaVar6.a == i4) {
                    dmaVar6.e(slaVar, this.a0, this.W);
                    dmaVar = this.I;
                    if (dmaVar != null) {
                        dmaVar.r.remove(this);
                    }
                    dmaVar2 = this.J;
                    this.I = dmaVar2;
                    if (dmaVar2 != null && this.M) {
                        arrayList = dmaVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    dmaVar3 = this.I;
                    if (dmaVar3 != null || !dmaVar3.j || mfe.h(i3).p()) {
                        dmaVar4 = this.I;
                        if (!dmaVar4.e || dmaVar4.m || !dmaVar4.g.isEmpty() || !this.I.i.isEmpty() || !TextUtils.isEmpty(this.I.s.c)) {
                            storyViews = storyItem.views;
                            if (storyViews != null || storyViews.views_count == 0) {
                                this.V = false;
                                this.W = false;
                                this.a0 = false;
                                textView.setText(qo6.M0(this.I.f ? 2131745951 : 2131742983, null));
                                rlaVar.setVisibility(8);
                                wlaVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                wlaVar.setVisibility(0);
                                dma dmaVar7 = this.I;
                                if (dmaVar7.k) {
                                    textView.setText(qo6.M0(dmaVar7.f ? 2131745951 : 2131742983, null));
                                    this.V = false;
                                    this.W = false;
                                    this.a0 = false;
                                } else {
                                    if (dmaVar7.b() < 20 && this.I.b() < storyItem.views.views_count) {
                                        dmaVar5 = this.I;
                                        if (!dmaVar5.e && !dmaVar5.m) {
                                            this.V = false;
                                            this.W = false;
                                            this.a0 = false;
                                            textView.setText(qo6.M0(dmaVar5.f ? 2131745951 : 2131742983, null));
                                        }
                                    }
                                    dmaVar5 = this.I;
                                    this.V = !dmaVar5.f && storyItem.views.views_count >= 15;
                                    TL_stories.StoryViews storyViews4 = storyItem.views;
                                    int i5 = storyViews4.reactions_count;
                                    boolean z2 = a41.a;
                                    this.W = i5 >= 5;
                                    this.a0 = (storyItem.dialogId < j || storyViews4.views_count < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
                                    textView.setText(qo6.M0(dmaVar5.f ? 2131745951 : 2131742983, null));
                                }
                                rlaVar.setVisibility(this.V ? 0 : 8);
                                this.e = this.V ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.V = false;
                    this.W = false;
                    this.a0 = false;
                    textView.setText(qo6.M0(this.I.f ? 2131745951 : 2131742983, null));
                    rlaVar.setVisibility(8);
                    wlaVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    dmaVar6.d();
                }
            }
            dma dmaVar8 = new dma(i3, this.d0, storyItem);
            this.J = dmaVar8;
            dmaVar8.e(slaVar, this.a0, this.W);
            this.J.c();
            if (sparseArray != null) {
                sparseArray.put(storyItem.id, this.J);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(storyItem.id, this.J);
                kq7.w1(i3).j0.x.k(storyItem.dialogId, sparseArray2);
            }
            dmaVar = this.I;
            if (dmaVar != null) {
            }
            dmaVar2 = this.J;
            this.I = dmaVar2;
            if (dmaVar2 != null) {
                arrayList = dmaVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            dmaVar3 = this.I;
            if (dmaVar3 != null) {
            }
            dmaVar4 = this.I;
            if (!dmaVar4.e) {
            }
            storyViews = storyItem.views;
            if (storyViews != null) {
            }
            this.V = false;
            this.W = false;
            this.a0 = false;
            textView.setText(qo6.M0(this.I.f ? 2131745951 : 2131742983, null));
            rlaVar.setVisibility(8);
            wlaVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(qo6.M0(2131743249, null));
            rlaVar.setVisibility(8);
            wlaVar.setVisibility(8);
        }
        wlaVar.a.setVisibility(this.W ? 0 : 8);
        wlaVar.c.setVisibility(this.a0 ? 0 : 8);
        wlaVar.d.setVisibility(this.a0 ? 0 : 8);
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
        dma dmaVar = this.I;
        if (dmaVar != null) {
            ArrayList arrayList = dmaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.I.p.clear();
        }
        this.x.E();
        int i = this.w;
        e38.f(i).b(this, e38.E5);
        e38.f(i).b(this, e38.d3);
        setTag(R.id.bulletin_delegate_tag, new i00(this, (byte) 20));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.M = false;
        dma dmaVar = this.I;
        if (dmaVar != null) {
            dmaVar.r.remove(this);
        }
        int i = this.w;
        e38.f(i).n(this, e38.E5);
        e38.f(i).n(this, e38.d3);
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
        nla nlaVar = this.r;
        if (f != nlaVar.getPaddingBottom()) {
            nlaVar.setPadding(0, (int) f, 0, 0);
            nlaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.b0 = drawable;
    }

    @Override // hrd
    public final void updateColors() {
        try {
            int u0 = ord.u0(ord.b5, this.s);
            View view = this.a;
            if (view == null || u0 == this.e0) {
                return;
            }
            this.e0 = u0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
