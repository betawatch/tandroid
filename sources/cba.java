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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public abstract class cba extends FrameLayout implements kvb, ut7 {
    public static final /* synthetic */ int c0 = 0;
    public jba E;
    public bba F;
    public bba G;
    public qdb H;
    public int I;
    public boolean J;
    public final gd9 K;
    public final dkb L;
    public final paa M;
    public final qaa N;
    public final ax9 O;
    public final qaa P;
    public final uaa Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public Drawable V;
    public boolean W;
    public final View a;
    public long a0;
    public final View b;
    public int b0;
    public final FrameLayout c;
    public final cq d;
    public byte e;
    public taa f;
    public final TextView h;
    public int n;
    public final laa r;
    public final b83 s;
    public final int w;
    public final yaa x;
    public final ah4 y;

    public cba(dkb dkbVar, Context context, qaa qaaVar, ax9 ax9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new qaa();
        this.N = qaaVar;
        this.O = ax9Var;
        b83 b83Var = dkbVar.E;
        this.s = b83Var;
        this.L = dkbVar;
        this.w = dkbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        qwb.X(textView, svb.j5, b83Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        textView.setPadding(ul.M(21.0f), ul.M(6.0f), ul.M(21.0f), ul.M(8.0f));
        uaa uaaVar = new uaa(this, getContext());
        this.Q = uaaVar;
        laa laaVar = new laa(this, context, b83Var);
        this.r = laaVar;
        laaVar.setClipToPadding(false);
        this.K = new gd9(laaVar, true);
        ah4 ah4Var = new ah4(0, laaVar);
        this.y = ah4Var;
        laaVar.setLayoutManager(ah4Var);
        laaVar.setNestedScrollingEnabled(true);
        yaa yaaVar = new yaa(this);
        this.x = yaaVar;
        laaVar.setAdapter(yaaVar);
        addView(laaVar);
        this.d = new cq(laaVar);
        laaVar.setOnScrollListener(new wr7(this, (byte) 22));
        laaVar.setOnItemClickListener(new l0(this, dkbVar, (byte) 21));
        laaVar.setOnItemLongClickListener(new oaa(this, dkbVar));
        yaaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = svb.h5;
        int w0 = svb.w0(i, b83Var);
        this.b0 = w0;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        frameLayout.addView(view, n0f.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        qwb.h(i, b83Var, view2);
        frameLayout.addView(view2, n0f.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(uaaVar);
        frameLayout.addView(textView);
        paa paaVar = new paa(this, getContext(), b83Var);
        this.M = paaVar;
        paaVar.setHint(fg6.M0(2131745509, null));
        frameLayout.addView(paaVar, n0f.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) qh7.s1(i).g0.x.f(storyItem.dialogId);
            bba bbaVar = sparseArray == null ? null : (bba) sparseArray.get(storyItem.id);
            TL_stories.StoryViews storyViews = storyItem.views;
            int i2 = storyViews == null ? 0 : storyViews.views_count;
            if (bbaVar != null) {
                if (bbaVar.a == i2) {
                    return;
                } else {
                    bbaVar.d();
                }
            }
            bba bbaVar2 = new bba(i, j, storyItem);
            bbaVar2.c();
            if (sparseArray == null) {
                qm6 qm6Var = qh7.s1(i).g0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                qm6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, bbaVar2);
        }
    }

    public final void a() {
        if (this.F == null || this.y.M0() <= this.x.c.size() - 10) {
            return;
        }
        this.F.c();
    }

    public final boolean b(TL_stories.StoryView storyView) {
        ufb ufbVar;
        mhb mhbVar;
        if (storyView == null) {
            return true;
        }
        int i = this.w;
        if (qh7.s1(i).O1().M(storyView) || qh7.s1(i).z0.indexOfKey(storyView.user_id) >= 0) {
            return false;
        }
        TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(storyView.user_id));
        jba jbaVar = this.E;
        if (jbaVar == null) {
            return true;
        }
        TL_stories.StoryItem storyItem = jbaVar.a;
        if (storyItem != null) {
            if (storyItem.parsedPrivacy == null) {
                storyItem.parsedPrivacy = new mhb(i, storyItem.privacy);
            }
            return this.E.a.parsedPrivacy.b(X1);
        }
        udb udbVar = jbaVar.b;
        if (udbVar == null || (ufbVar = udbVar.c) == null || (mhbVar = ufbVar.E0) == null) {
            return true;
        }
        return mhbVar.b(X1);
    }

    public final void c(bba bbaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        yaa yaaVar = this.x;
        int size = yaaVar.c.size();
        qaa qaaVar = this.P;
        if (TextUtils.isEmpty(qaaVar.c) && !qaaVar.b) {
            h();
        }
        yaaVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = bbaVar.i;
            if (bbaVar != this.F || this.I >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.I; i < arrayList.size(); i++) {
                TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                    storyItem.dialogId = ai3.n(tL_storyReactionPublicRepost.peer_id);
                    arrayList2.add(storyItem);
                }
            }
            this.I = arrayList.size();
            if (arrayList2.isEmpty()) {
                return;
            }
            this.H.F(arrayList2);
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int S;
        int i3 = 0;
        if (i == yt7.A5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = qh7.s1(i4).g0.x(uic.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            jba jbaVar = this.E;
                            jbaVar.b = null;
                            jbaVar.a = storyItem;
                            f(this.a0, jbaVar);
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
        if (i != yt7.d3) {
            return;
        }
        while (true) {
            laa laaVar = this.r;
            if (i3 >= laaVar.getChildCount()) {
                return;
            }
            View childAt = laaVar.getChildAt(i3);
            if ((childAt instanceof fa9) && (S = RecyclerView.S(childAt)) >= 0) {
                yaa yaaVar = this.x;
                if (S < yaaVar.c.size()) {
                    ((fa9) childAt).a(true, b(((vaa) yaaVar.c.get(S)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        laa laaVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            laaVar = this.r;
            if (i2 >= laaVar.getChildCount()) {
                break;
            }
            View childAt = laaVar.getChildAt(i2);
            int T = RecyclerView.T(childAt);
            if (T < i || i == -1) {
                view = childAt;
                i = T;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : laaVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            gba gbaVar = (gba) this;
            int intValue = ((Integer) gbaVar.getTag()).intValue();
            kba kbaVar = gbaVar.d0.e;
            eba ebaVar = kbaVar.h;
            if (intValue == kbaVar.F.getCurrentItem()) {
                ebaVar.setAlpha(Utilities.i(f / kbaVar.d, 1.0f, 0.0f));
                ebaVar.setTranslationY((-(kbaVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-ul.M(6.0f), max, ul.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != laaVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = laaVar.getPaddingTop() / 2.0f;
                cq cqVar = this.d;
                if (translationY > paddingTop) {
                    cqVar.z((int) (-(laaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    cqVar.z((int) frameLayout.getTranslationY());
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
        canvas.clipRect(0, ul.M(this.e), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    public final void e() {
        bba bbaVar = this.F;
        if (bbaVar != null) {
            bbaVar.r.remove(this);
        }
        bba bbaVar2 = this.G;
        this.F = bbaVar2;
        if (bbaVar2 == null) {
            return;
        }
        ArrayList arrayList = bbaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, jba jbaVar) {
        this.a0 = j;
        this.E = jbaVar;
        h();
        g(false);
        if (jbaVar == null || jbaVar.a == null) {
            return;
        }
        xv7 n = xv7.n(this.w);
        int i = jbaVar.a.id;
        if (j == n.getUserConfig().e()) {
            xv7.l0.b(new qv7(n, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        qaa qaaVar = this.P;
        boolean z2 = qaaVar.b;
        uaa uaaVar = this.Q;
        if (z2 != uaaVar.s || !z) {
            ValueAnimator valueAnimator = uaaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                uaaVar.x.cancel();
            }
            uaaVar.s = z2;
            if (z) {
                uaaVar.e.set(uaaVar.n);
                uaaVar.f = uaaVar.c.getAlpha();
                uaaVar.h = uaaVar.d.getAlpha();
                uaaVar.r = 0.0f;
                uaaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                uaaVar.x = ofFloat;
                ofFloat.addUpdateListener(new n49(uaaVar, (byte) 29));
                uaaVar.x.addListener(new g59((Object) uaaVar, (byte) 15));
                uaaVar.x.setDuration(250L);
                uaaVar.x.setInterpolator(n63.f);
                uaaVar.x.start();
            } else {
                uaaVar.r = 1.0f;
                uaaVar.invalidate();
            }
        }
        boolean z3 = qaaVar.a;
        yh9 yh9Var = uaaVar.w;
        if (z3) {
            bba bbaVar = this.F;
            i = (bbaVar == null || !bbaVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        yh9Var.a(i, z);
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
        bba bbaVar;
        bba bbaVar2;
        bba bbaVar3;
        bba bbaVar4;
        TL_stories.StoryViews storyViews;
        bba bbaVar5;
        ArrayList arrayList;
        this.S = false;
        this.U = false;
        this.T = false;
        TL_stories.StoryItem storyItem = this.E.a;
        paa paaVar = this.M;
        TextView textView = this.h;
        uaa uaaVar = this.Q;
        if (storyItem != null) {
            TL_stories.StoryViews storyViews2 = storyItem.views;
            if (storyViews2 != null) {
                int i = storyViews2.views_count;
                j = 0;
                this.S = i >= 15;
                int i2 = storyViews2.reactions_count;
                boolean z = j21.a;
                this.T = i2 >= 10;
                this.U = (storyItem.dialogId < 0 || i < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
            } else {
                j = 0;
            }
            int i3 = this.w;
            SparseArray sparseArray = (SparseArray) qh7.s1(i3).g0.x.f(storyItem.dialogId);
            bba bbaVar6 = sparseArray != null ? (bba) sparseArray.get(storyItem.id) : null;
            this.G = bbaVar6;
            TL_stories.StoryViews storyViews3 = storyItem.views;
            int i4 = storyViews3 == null ? 0 : storyViews3.views_count;
            qaa qaaVar = this.P;
            if (bbaVar6 != null) {
                if (bbaVar6.f || bbaVar6.a == i4) {
                    bbaVar6.e(qaaVar, this.U, this.T);
                    bbaVar = this.F;
                    if (bbaVar != null) {
                        bbaVar.r.remove(this);
                    }
                    bbaVar2 = this.G;
                    this.F = bbaVar2;
                    if (bbaVar2 != null && this.J) {
                        arrayList = bbaVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    bbaVar3 = this.F;
                    if (bbaVar3 != null || !bbaVar3.j || uic.h(i3).p()) {
                        bbaVar4 = this.F;
                        if (!bbaVar4.e || bbaVar4.m || !bbaVar4.g.isEmpty() || !this.F.i.isEmpty() || !TextUtils.isEmpty(this.F.s.c)) {
                            storyViews = storyItem.views;
                            if (storyViews != null || storyViews.views_count == 0) {
                                this.S = false;
                                this.T = false;
                                this.U = false;
                                textView.setText(fg6.M0(this.F.f ? 2131746062 : 2131743131, null));
                                paaVar.setVisibility(8);
                                uaaVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                uaaVar.setVisibility(0);
                                bba bbaVar7 = this.F;
                                if (bbaVar7.k) {
                                    textView.setText(fg6.M0(bbaVar7.f ? 2131746062 : 2131743131, null));
                                    this.S = false;
                                    this.T = false;
                                    this.U = false;
                                } else {
                                    if (bbaVar7.b() < 20 && this.F.b() < storyItem.views.views_count) {
                                        bbaVar5 = this.F;
                                        if (!bbaVar5.e && !bbaVar5.m) {
                                            this.S = false;
                                            this.T = false;
                                            this.U = false;
                                            textView.setText(fg6.M0(bbaVar5.f ? 2131746062 : 2131743131, null));
                                        }
                                    }
                                    bbaVar5 = this.F;
                                    this.S = !bbaVar5.f && storyItem.views.views_count >= 15;
                                    TL_stories.StoryViews storyViews4 = storyItem.views;
                                    int i5 = storyViews4.reactions_count;
                                    boolean z2 = j21.a;
                                    this.T = i5 >= 5;
                                    this.U = (storyItem.dialogId < j || storyViews4.views_count < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
                                    textView.setText(fg6.M0(bbaVar5.f ? 2131746062 : 2131743131, null));
                                }
                                paaVar.setVisibility(this.S ? 0 : 8);
                                this.e = this.S ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.S = false;
                    this.T = false;
                    this.U = false;
                    textView.setText(fg6.M0(this.F.f ? 2131746062 : 2131743131, null));
                    paaVar.setVisibility(8);
                    uaaVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    bbaVar6.d();
                }
            }
            bba bbaVar8 = new bba(i3, this.a0, storyItem);
            this.G = bbaVar8;
            bbaVar8.e(qaaVar, this.U, this.T);
            this.G.c();
            if (sparseArray != null) {
                sparseArray.put(storyItem.id, this.G);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(storyItem.id, this.G);
                qh7.s1(i3).g0.x.k(storyItem.dialogId, sparseArray2);
            }
            bbaVar = this.F;
            if (bbaVar != null) {
            }
            bbaVar2 = this.G;
            this.F = bbaVar2;
            if (bbaVar2 != null) {
                arrayList = bbaVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            bbaVar3 = this.F;
            if (bbaVar3 != null) {
            }
            bbaVar4 = this.F;
            if (!bbaVar4.e) {
            }
            storyViews = storyItem.views;
            if (storyViews != null) {
            }
            this.S = false;
            this.T = false;
            this.U = false;
            textView.setText(fg6.M0(this.F.f ? 2131746062 : 2131743131, null));
            paaVar.setVisibility(8);
            uaaVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(fg6.M0(2131743397, null));
            paaVar.setVisibility(8);
            uaaVar.setVisibility(8);
        }
        uaaVar.a.setVisibility(this.T ? 0 : 8);
        uaaVar.c.setVisibility(this.U ? 0 : 8);
        uaaVar.d.setVisibility(this.U ? 0 : 8);
        if (this.U) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = ul.M(this.e - 8);
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).topMargin = ul.M(this.e - 17);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        bba bbaVar = this.F;
        if (bbaVar != null) {
            ArrayList arrayList = bbaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        yt7.f(i).b(this, yt7.A5);
        yt7.f(i).b(this, yt7.d3);
        setTag(R.id.bulletin_delegate_tag, new yy(this, (byte) 18));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        bba bbaVar = this.F;
        if (bbaVar != null) {
            bbaVar.r.remove(this);
        }
        int i = this.w;
        yt7.f(i).n(this, yt7.A5);
        yt7.f(i).n(this, yt7.d3);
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
        laa laaVar = this.r;
        if (f != laaVar.getPaddingBottom()) {
            laaVar.setPadding(0, (int) f, 0, 0);
            laaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override // kvb
    public final void updateColors() {
        try {
            int w0 = svb.w0(svb.h5, this.s);
            View view = this.a;
            if (view == null || w0 == this.b0) {
                return;
            }
            this.b0 = w0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{w0, 0}));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
