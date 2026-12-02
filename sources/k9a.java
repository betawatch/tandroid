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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public abstract class k9a extends FrameLayout implements ptb, as7 {
    public static final /* synthetic */ int c0 = 0;
    public q9a E;
    public j9a F;
    public j9a G;
    public sbb H;
    public int I;
    public boolean J;
    public final qb9 K;
    public final hib L;
    public final x8a M;
    public final y8a N;
    public final bn9 O;
    public final y8a P;
    public final c9a Q;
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
    public final wp d;
    public byte e;
    public b9a f;
    public final TextView h;
    public int n;
    public final t8a r;
    public final w73 s;
    public final int w;
    public final g9a x;
    public final mg4 y;

    public k9a(hib hibVar, Context context, y8a y8aVar, bn9 bn9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new y8a();
        this.N = y8aVar;
        this.O = bn9Var;
        w73 w73Var = hibVar.E;
        this.s = w73Var;
        this.L = hibVar;
        this.w = hibVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        vub.X(textView, xtb.j5, w73Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setPadding(ol.M(21.0f), ol.M(6.0f), ol.M(21.0f), ol.M(8.0f));
        c9a c9aVar = new c9a(this, getContext());
        this.Q = c9aVar;
        t8a t8aVar = new t8a(this, context, w73Var);
        this.r = t8aVar;
        t8aVar.setClipToPadding(false);
        this.K = new qb9(t8aVar, true);
        mg4 mg4Var = new mg4(0, t8aVar);
        this.y = mg4Var;
        t8aVar.setLayoutManager(mg4Var);
        t8aVar.setNestedScrollingEnabled(true);
        g9a g9aVar = new g9a(this);
        this.x = g9aVar;
        t8aVar.setAdapter(g9aVar);
        addView(t8aVar);
        this.d = new wp(t8aVar);
        byte b = 21;
        t8aVar.setOnScrollListener(new mu7(this, b));
        t8aVar.setOnItemClickListener(new l0(this, hibVar, b));
        t8aVar.setOnItemLongClickListener(new w8a(this, hibVar));
        g9aVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = xtb.h5;
        int v0 = xtb.v0(i, w73Var);
        this.b0 = v0;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        frameLayout.addView(view, tye.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        vub.h(i, w73Var, view2);
        frameLayout.addView(view2, tye.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(c9aVar);
        frameLayout.addView(textView);
        x8a x8aVar = new x8a(this, getContext(), w73Var);
        this.M = x8aVar;
        x8aVar.setHint(pf6.M0(2131745551, null));
        frameLayout.addView(x8aVar, tye.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) zg7.s1(i).e0.x.f(storyItem.dialogId);
            j9a j9aVar = sparseArray == null ? null : (j9a) sparseArray.get(storyItem.id);
            TL_stories.StoryViews storyViews = storyItem.views;
            int i2 = storyViews == null ? 0 : storyViews.views_count;
            if (j9aVar != null) {
                if (j9aVar.a == i2) {
                    return;
                } else {
                    j9aVar.d();
                }
            }
            j9a j9aVar2 = new j9a(i, j, storyItem);
            j9aVar2.c();
            if (sparseArray == null) {
                am6 am6Var = zg7.s1(i).e0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                am6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, j9aVar2);
        }
    }

    public final void a() {
        if (this.F == null || this.y.M0() <= this.x.c.size() - 10) {
            return;
        }
        this.F.c();
    }

    public final boolean b(TL_stories.StoryView storyView) {
        wdb wdbVar;
        qfb qfbVar;
        if (storyView == null) {
            return true;
        }
        int i = this.w;
        if (zg7.s1(i).O1().M(storyView) || zg7.s1(i).x0.indexOfKey(storyView.user_id) >= 0) {
            return false;
        }
        TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(storyView.user_id));
        q9a q9aVar = this.E;
        if (q9aVar == null) {
            return true;
        }
        TL_stories.StoryItem storyItem = q9aVar.a;
        if (storyItem != null) {
            if (storyItem.parsedPrivacy == null) {
                storyItem.parsedPrivacy = new qfb(i, storyItem.privacy);
            }
            return this.E.a.parsedPrivacy.b(X1);
        }
        wbb wbbVar = q9aVar.b;
        if (wbbVar == null || (wdbVar = wbbVar.c) == null || (qfbVar = wdbVar.E0) == null) {
            return true;
        }
        return qfbVar.b(X1);
    }

    public final void c(j9a j9aVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        g9a g9aVar = this.x;
        int size = g9aVar.c.size();
        y8a y8aVar = this.P;
        if (TextUtils.isEmpty(y8aVar.c) && !y8aVar.b) {
            h();
        }
        g9aVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = j9aVar.i;
            if (j9aVar != this.F || this.I >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.I; i < arrayList.size(); i++) {
                TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                    storyItem.dialogId = uh3.n(tL_storyReactionPublicRepost.peer_id);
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

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int S;
        int i3 = 0;
        if (i == es7.y5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = zg7.s1(i4).e0.x(ygc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            q9a q9aVar = this.E;
                            q9aVar.b = null;
                            q9aVar.a = storyItem;
                            f(this.a0, q9aVar);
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
        if (i != es7.b3) {
            return;
        }
        while (true) {
            t8a t8aVar = this.r;
            if (i3 >= t8aVar.getChildCount()) {
                return;
            }
            View childAt = t8aVar.getChildAt(i3);
            if ((childAt instanceof n89) && (S = RecyclerView.S(childAt)) >= 0) {
                g9a g9aVar = this.x;
                if (S < g9aVar.c.size()) {
                    ((n89) childAt).a(true, b(((d9a) g9aVar.c.get(S)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        t8a t8aVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            t8aVar = this.r;
            if (i2 >= t8aVar.getChildCount()) {
                break;
            }
            View childAt = t8aVar.getChildAt(i2);
            int T = RecyclerView.T(childAt);
            if (T < i || i == -1) {
                view = childAt;
                i = T;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : t8aVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            n9a n9aVar = (n9a) this;
            int intValue = ((Integer) n9aVar.getTag()).intValue();
            r9a r9aVar = n9aVar.d0.e;
            l9a l9aVar = r9aVar.h;
            if (intValue == r9aVar.F.getCurrentItem()) {
                l9aVar.setAlpha(Utilities.i(f / r9aVar.d, 1.0f, 0.0f));
                l9aVar.setTranslationY((-(r9aVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-ol.M(6.0f), max, ol.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != t8aVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = t8aVar.getPaddingTop() / 2.0f;
                wp wpVar = this.d;
                if (translationY > paddingTop) {
                    wpVar.z((int) (-(t8aVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    wpVar.z((int) frameLayout.getTranslationY());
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
        canvas.clipRect(0, ol.M(this.e), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    public final void e() {
        j9a j9aVar = this.F;
        if (j9aVar != null) {
            j9aVar.r.remove(this);
        }
        j9a j9aVar2 = this.G;
        this.F = j9aVar2;
        if (j9aVar2 == null) {
            return;
        }
        ArrayList arrayList = j9aVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, q9a q9aVar) {
        this.a0 = j;
        this.E = q9aVar;
        h();
        g(false);
        if (q9aVar == null || q9aVar.a == null) {
            return;
        }
        fu7 n = fu7.n(this.w);
        int i = q9aVar.a.id;
        if (j == n.getUserConfig().e()) {
            fu7.l0.c(new yt7(n, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        y8a y8aVar = this.P;
        boolean z2 = y8aVar.b;
        c9a c9aVar = this.Q;
        if (z2 != c9aVar.s || !z) {
            ValueAnimator valueAnimator = c9aVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                c9aVar.x.cancel();
            }
            c9aVar.s = z2;
            if (z) {
                c9aVar.e.set(c9aVar.n);
                c9aVar.f = c9aVar.c.getAlpha();
                c9aVar.h = c9aVar.d.getAlpha();
                c9aVar.r = 0.0f;
                c9aVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                c9aVar.x = ofFloat;
                ofFloat.addUpdateListener(new p89(c9aVar, (byte) 25));
                c9aVar.x.addListener(new rb9((Object) c9aVar, (byte) 11));
                c9aVar.x.setDuration(250L);
                c9aVar.x.setInterpolator(j63.f);
                c9aVar.x.start();
            } else {
                c9aVar.r = 1.0f;
                c9aVar.invalidate();
            }
        }
        boolean z3 = y8aVar.a;
        ig9 ig9Var = c9aVar.w;
        if (z3) {
            j9a j9aVar = this.F;
            i = (j9aVar == null || !j9aVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        ig9Var.a(i, z);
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
        j9a j9aVar;
        j9a j9aVar2;
        j9a j9aVar3;
        j9a j9aVar4;
        TL_stories.StoryViews storyViews;
        j9a j9aVar5;
        ArrayList arrayList;
        this.S = false;
        this.U = false;
        this.T = false;
        TL_stories.StoryItem storyItem = this.E.a;
        x8a x8aVar = this.M;
        TextView textView = this.h;
        c9a c9aVar = this.Q;
        if (storyItem != null) {
            TL_stories.StoryViews storyViews2 = storyItem.views;
            if (storyViews2 != null) {
                int i = storyViews2.views_count;
                j = 0;
                this.S = i >= 15;
                int i2 = storyViews2.reactions_count;
                boolean z = d21.a;
                this.T = i2 >= 10;
                this.U = (storyItem.dialogId < 0 || i < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
            } else {
                j = 0;
            }
            int i3 = this.w;
            SparseArray sparseArray = (SparseArray) zg7.s1(i3).e0.x.f(storyItem.dialogId);
            j9a j9aVar6 = sparseArray != null ? (j9a) sparseArray.get(storyItem.id) : null;
            this.G = j9aVar6;
            TL_stories.StoryViews storyViews3 = storyItem.views;
            int i4 = storyViews3 == null ? 0 : storyViews3.views_count;
            y8a y8aVar = this.P;
            if (j9aVar6 != null) {
                if (j9aVar6.f || j9aVar6.a == i4) {
                    j9aVar6.e(y8aVar, this.U, this.T);
                    j9aVar = this.F;
                    if (j9aVar != null) {
                        j9aVar.r.remove(this);
                    }
                    j9aVar2 = this.G;
                    this.F = j9aVar2;
                    if (j9aVar2 != null && this.J) {
                        arrayList = j9aVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    j9aVar3 = this.F;
                    if (j9aVar3 != null || !j9aVar3.j || ygc.h(i3).p()) {
                        j9aVar4 = this.F;
                        if (!j9aVar4.e || j9aVar4.m || !j9aVar4.g.isEmpty() || !this.F.i.isEmpty() || !TextUtils.isEmpty(this.F.s.c)) {
                            storyViews = storyItem.views;
                            if (storyViews != null || storyViews.views_count == 0) {
                                this.S = false;
                                this.T = false;
                                this.U = false;
                                textView.setText(pf6.M0(this.F.f ? 2131746101 : 2131743175, null));
                                x8aVar.setVisibility(8);
                                c9aVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                c9aVar.setVisibility(0);
                                j9a j9aVar7 = this.F;
                                if (j9aVar7.k) {
                                    textView.setText(pf6.M0(j9aVar7.f ? 2131746101 : 2131743175, null));
                                    this.S = false;
                                    this.T = false;
                                    this.U = false;
                                } else {
                                    if (j9aVar7.b() < 20 && this.F.b() < storyItem.views.views_count) {
                                        j9aVar5 = this.F;
                                        if (!j9aVar5.e && !j9aVar5.m) {
                                            this.S = false;
                                            this.T = false;
                                            this.U = false;
                                            textView.setText(pf6.M0(j9aVar5.f ? 2131746101 : 2131743175, null));
                                        }
                                    }
                                    j9aVar5 = this.F;
                                    this.S = !j9aVar5.f && storyItem.views.views_count >= 15;
                                    TL_stories.StoryViews storyViews4 = storyItem.views;
                                    int i5 = storyViews4.reactions_count;
                                    boolean z2 = d21.a;
                                    this.T = i5 >= 5;
                                    this.U = (storyItem.dialogId < j || storyViews4.views_count < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
                                    textView.setText(pf6.M0(j9aVar5.f ? 2131746101 : 2131743175, null));
                                }
                                x8aVar.setVisibility(this.S ? 0 : 8);
                                this.e = this.S ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.S = false;
                    this.T = false;
                    this.U = false;
                    textView.setText(pf6.M0(this.F.f ? 2131746101 : 2131743175, null));
                    x8aVar.setVisibility(8);
                    c9aVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    j9aVar6.d();
                }
            }
            j9a j9aVar8 = new j9a(i3, this.a0, storyItem);
            this.G = j9aVar8;
            j9aVar8.e(y8aVar, this.U, this.T);
            this.G.c();
            if (sparseArray != null) {
                sparseArray.put(storyItem.id, this.G);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(storyItem.id, this.G);
                zg7.s1(i3).e0.x.k(storyItem.dialogId, sparseArray2);
            }
            j9aVar = this.F;
            if (j9aVar != null) {
            }
            j9aVar2 = this.G;
            this.F = j9aVar2;
            if (j9aVar2 != null) {
                arrayList = j9aVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            j9aVar3 = this.F;
            if (j9aVar3 != null) {
            }
            j9aVar4 = this.F;
            if (!j9aVar4.e) {
            }
            storyViews = storyItem.views;
            if (storyViews != null) {
            }
            this.S = false;
            this.T = false;
            this.U = false;
            textView.setText(pf6.M0(this.F.f ? 2131746101 : 2131743175, null));
            x8aVar.setVisibility(8);
            c9aVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(pf6.M0(2131743441, null));
            x8aVar.setVisibility(8);
            c9aVar.setVisibility(8);
        }
        c9aVar.a.setVisibility(this.T ? 0 : 8);
        c9aVar.c.setVisibility(this.U ? 0 : 8);
        c9aVar.d.setVisibility(this.U ? 0 : 8);
        if (this.U) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = ol.M(this.e - 8);
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).topMargin = ol.M(this.e - 17);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        j9a j9aVar = this.F;
        if (j9aVar != null) {
            ArrayList arrayList = j9aVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        es7.f(i).b(this, es7.y5);
        es7.f(i).b(this, es7.b3);
        setTag(R.id.bulletin_delegate_tag, new sy(this, (byte) 18));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        j9a j9aVar = this.F;
        if (j9aVar != null) {
            j9aVar.r.remove(this);
        }
        int i = this.w;
        es7.f(i).n(this, es7.y5);
        es7.f(i).n(this, es7.b3);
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
        t8a t8aVar = this.r;
        if (f != t8aVar.getPaddingBottom()) {
            t8aVar.setPadding(0, (int) f, 0, 0);
            t8aVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override // ptb
    public final void updateColors() {
        try {
            int v0 = xtb.v0(xtb.h5, this.s);
            View view = this.a;
            if (view == null || v0 == this.b0) {
                return;
            }
            this.b0 = v0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v0, 0}));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
