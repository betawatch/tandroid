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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class r7a extends FrameLayout implements qrb, hq7 {
    public static final /* synthetic */ int c0 = 0;
    public x7a E;
    public q7a F;
    public q7a G;
    public u9b H;
    public int I;
    public boolean J;
    public final w99 K;
    public final jgb L;
    public final e7a M;
    public final f7a N;
    public final hl9 O;
    public final f7a P;
    public final j7a Q;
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
    public final kp d;
    public byte e;
    public i7a f;
    public final TextView h;
    public int n;
    public final a7a r;
    public final j63 s;
    public final int w;
    public final n7a x;
    public final ve4 y;

    public r7a(jgb jgbVar, Context context, f7a f7aVar, hl9 hl9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new f7a();
        this.N = f7aVar;
        this.O = hl9Var;
        j63 j63Var = jgbVar.E;
        this.s = j63Var;
        this.L = jgbVar;
        this.w = jgbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        vsb.X(textView, xrb.j5, j63Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        textView.setPadding(hl.M(21.0f), hl.M(6.0f), hl.M(21.0f), hl.M(8.0f));
        j7a j7aVar = new j7a(this, getContext());
        this.Q = j7aVar;
        a7a a7aVar = new a7a(this, context, j63Var);
        this.r = a7aVar;
        a7aVar.setClipToPadding(false);
        this.K = new w99(a7aVar, true);
        ve4 ve4Var = new ve4(0, a7aVar);
        this.y = ve4Var;
        a7aVar.setLayoutManager(ve4Var);
        a7aVar.setNestedScrollingEnabled(true);
        n7a n7aVar = new n7a(this);
        this.x = n7aVar;
        a7aVar.setAdapter(n7aVar);
        addView(a7aVar);
        this.d = new kp(a7aVar);
        a7aVar.setOnScrollListener(new jc8(this, (byte) 20));
        a7aVar.setOnItemClickListener(new l0(this, jgbVar, (byte) 21));
        a7aVar.setOnItemLongClickListener(new d7a(this, jgbVar));
        n7aVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = xrb.h5;
        int v0 = xrb.v0(i, j63Var);
        this.b0 = v0;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        frameLayout.addView(view, rwe.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        vsb.h(i, j63Var, view2);
        frameLayout.addView(view2, rwe.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(j7aVar);
        frameLayout.addView(textView);
        e7a e7aVar = new e7a(this, getContext(), j63Var);
        this.M = e7aVar;
        e7aVar.setHint(xd6.M0(2131745556, null));
        frameLayout.addView(e7aVar, rwe.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) ef7.s1(i).e0.x.f(storyItem.dialogId);
            q7a q7aVar = sparseArray == null ? null : (q7a) sparseArray.get(storyItem.id);
            TL_stories.StoryViews storyViews = storyItem.views;
            int i2 = storyViews == null ? 0 : storyViews.views_count;
            if (q7aVar != null) {
                if (q7aVar.a == i2) {
                    return;
                } else {
                    q7aVar.d();
                }
            }
            q7a q7aVar2 = new q7a(i, j, storyItem);
            q7aVar2.c();
            if (sparseArray == null) {
                ik6 ik6Var = ef7.s1(i).e0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                ik6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, q7aVar2);
        }
    }

    public final void a() {
        if (this.F == null || this.y.M0() <= this.x.c.size() - 10) {
            return;
        }
        this.F.c();
    }

    public final boolean b(TL_stories.StoryView storyView) {
        zbb zbbVar;
        sdb sdbVar;
        if (storyView == null) {
            return true;
        }
        int i = this.w;
        if (ef7.s1(i).O1().M(storyView) || ef7.s1(i).x0.indexOfKey(storyView.user_id) >= 0) {
            return false;
        }
        TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(storyView.user_id));
        x7a x7aVar = this.E;
        if (x7aVar == null) {
            return true;
        }
        TL_stories.StoryItem storyItem = x7aVar.a;
        if (storyItem != null) {
            if (storyItem.parsedPrivacy == null) {
                storyItem.parsedPrivacy = new sdb(i, storyItem.privacy);
            }
            return this.E.a.parsedPrivacy.b(X1);
        }
        y9b y9bVar = x7aVar.b;
        if (y9bVar == null || (zbbVar = y9bVar.c) == null || (sdbVar = zbbVar.E0) == null) {
            return true;
        }
        return sdbVar.b(X1);
    }

    public final void c(q7a q7aVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        n7a n7aVar = this.x;
        int size = n7aVar.c.size();
        f7a f7aVar = this.P;
        if (TextUtils.isEmpty(f7aVar.c) && !f7aVar.b) {
            h();
        }
        n7aVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = q7aVar.i;
            if (q7aVar != this.F || this.I >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.I; i < arrayList.size(); i++) {
                TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                    storyItem.dialogId = ig3.n(tL_storyReactionPublicRepost.peer_id);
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

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int S;
        int i3 = 0;
        if (i == lq7.y5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = ef7.s1(i4).e0.x(wec.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            x7a x7aVar = this.E;
                            x7aVar.b = null;
                            x7aVar.a = storyItem;
                            f(this.a0, x7aVar);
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
        if (i != lq7.b3) {
            return;
        }
        while (true) {
            a7a a7aVar = this.r;
            if (i3 >= a7aVar.getChildCount()) {
                return;
            }
            View childAt = a7aVar.getChildAt(i3);
            if ((childAt instanceof s69) && (S = RecyclerView.S(childAt)) >= 0) {
                n7a n7aVar = this.x;
                if (S < n7aVar.c.size()) {
                    ((s69) childAt).a(true, b(((k7a) n7aVar.c.get(S)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a7a a7aVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            a7aVar = this.r;
            if (i2 >= a7aVar.getChildCount()) {
                break;
            }
            View childAt = a7aVar.getChildAt(i2);
            int T = RecyclerView.T(childAt);
            if (T < i || i == -1) {
                view = childAt;
                i = T;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : a7aVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            u7a u7aVar = (u7a) this;
            int intValue = ((Integer) u7aVar.getTag()).intValue();
            y7a y7aVar = u7aVar.d0.e;
            s7a s7aVar = y7aVar.h;
            if (intValue == y7aVar.F.getCurrentItem()) {
                s7aVar.setAlpha(Utilities.i(f / y7aVar.d, 1.0f, 0.0f));
                s7aVar.setTranslationY((-(y7aVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-hl.M(6.0f), max, hl.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != a7aVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = a7aVar.getPaddingTop() / 2.0f;
                kp kpVar = this.d;
                if (translationY > paddingTop) {
                    kpVar.z((int) (-(a7aVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    kpVar.z((int) frameLayout.getTranslationY());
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
        canvas.clipRect(0, hl.M(this.e), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    public final void e() {
        q7a q7aVar = this.F;
        if (q7aVar != null) {
            q7aVar.r.remove(this);
        }
        q7a q7aVar2 = this.G;
        this.F = q7aVar2;
        if (q7aVar2 == null) {
            return;
        }
        ArrayList arrayList = q7aVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, x7a x7aVar) {
        this.a0 = j;
        this.E = x7aVar;
        h();
        g(false);
        if (x7aVar == null || x7aVar.a == null) {
            return;
        }
        ls7 n = ls7.n(this.w);
        int i = x7aVar.a.id;
        if (j == n.getUserConfig().e()) {
            ls7.l0.c(new es7(n, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        f7a f7aVar = this.P;
        boolean z2 = f7aVar.b;
        j7a j7aVar = this.Q;
        if (z2 != j7aVar.s || !z) {
            ValueAnimator valueAnimator = j7aVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                j7aVar.x.cancel();
            }
            j7aVar.s = z2;
            if (z) {
                j7aVar.e.set(j7aVar.n);
                j7aVar.f = j7aVar.c.getAlpha();
                j7aVar.h = j7aVar.d.getAlpha();
                j7aVar.r = 0.0f;
                j7aVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                j7aVar.x = ofFloat;
                ofFloat.addUpdateListener(new q79(j7aVar, (byte) 21));
                j7aVar.x.addListener(new gs9((Object) j7aVar, (byte) 9));
                j7aVar.x.setDuration(250L);
                j7aVar.x.setInterpolator(v43.f);
                j7aVar.x.start();
            } else {
                j7aVar.r = 1.0f;
                j7aVar.invalidate();
            }
        }
        boolean z3 = f7aVar.a;
        ne9 ne9Var = j7aVar.w;
        if (z3) {
            q7a q7aVar = this.F;
            i = (q7aVar == null || !q7aVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        ne9Var.a(i, z);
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
        q7a q7aVar;
        q7a q7aVar2;
        q7a q7aVar3;
        q7a q7aVar4;
        TL_stories.StoryViews storyViews;
        q7a q7aVar5;
        ArrayList arrayList;
        this.S = false;
        this.U = false;
        this.T = false;
        TL_stories.StoryItem storyItem = this.E.a;
        e7a e7aVar = this.M;
        TextView textView = this.h;
        j7a j7aVar = this.Q;
        if (storyItem != null) {
            TL_stories.StoryViews storyViews2 = storyItem.views;
            if (storyViews2 != null) {
                int i = storyViews2.views_count;
                j = 0;
                this.S = i >= 15;
                int i2 = storyViews2.reactions_count;
                boolean z = g11.a;
                this.T = i2 >= 10;
                this.U = (storyItem.dialogId < 0 || i < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
            } else {
                j = 0;
            }
            int i3 = this.w;
            SparseArray sparseArray = (SparseArray) ef7.s1(i3).e0.x.f(storyItem.dialogId);
            q7a q7aVar6 = sparseArray != null ? (q7a) sparseArray.get(storyItem.id) : null;
            this.G = q7aVar6;
            TL_stories.StoryViews storyViews3 = storyItem.views;
            int i4 = storyViews3 == null ? 0 : storyViews3.views_count;
            f7a f7aVar = this.P;
            if (q7aVar6 != null) {
                if (q7aVar6.f || q7aVar6.a == i4) {
                    q7aVar6.e(f7aVar, this.U, this.T);
                    q7aVar = this.F;
                    if (q7aVar != null) {
                        q7aVar.r.remove(this);
                    }
                    q7aVar2 = this.G;
                    this.F = q7aVar2;
                    if (q7aVar2 != null && this.J) {
                        arrayList = q7aVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    q7aVar3 = this.F;
                    if (q7aVar3 != null || !q7aVar3.j || wec.h(i3).p()) {
                        q7aVar4 = this.F;
                        if (!q7aVar4.e || q7aVar4.m || !q7aVar4.g.isEmpty() || !this.F.i.isEmpty() || !TextUtils.isEmpty(this.F.s.c)) {
                            storyViews = storyItem.views;
                            if (storyViews != null || storyViews.views_count == 0) {
                                this.S = false;
                                this.T = false;
                                this.U = false;
                                textView.setText(xd6.M0(this.F.f ? 2131746106 : 2131743181, null));
                                e7aVar.setVisibility(8);
                                j7aVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                j7aVar.setVisibility(0);
                                q7a q7aVar7 = this.F;
                                if (q7aVar7.k) {
                                    textView.setText(xd6.M0(q7aVar7.f ? 2131746106 : 2131743181, null));
                                    this.S = false;
                                    this.T = false;
                                    this.U = false;
                                } else {
                                    if (q7aVar7.b() < 20 && this.F.b() < storyItem.views.views_count) {
                                        q7aVar5 = this.F;
                                        if (!q7aVar5.e && !q7aVar5.m) {
                                            this.S = false;
                                            this.T = false;
                                            this.U = false;
                                            textView.setText(xd6.M0(q7aVar5.f ? 2131746106 : 2131743181, null));
                                        }
                                    }
                                    q7aVar5 = this.F;
                                    this.S = !q7aVar5.f && storyItem.views.views_count >= 15;
                                    TL_stories.StoryViews storyViews4 = storyItem.views;
                                    int i5 = storyViews4.reactions_count;
                                    boolean z2 = g11.a;
                                    this.T = i5 >= 5;
                                    this.U = (storyItem.dialogId < j || storyViews4.views_count < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
                                    textView.setText(xd6.M0(q7aVar5.f ? 2131746106 : 2131743181, null));
                                }
                                e7aVar.setVisibility(this.S ? 0 : 8);
                                this.e = this.S ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.S = false;
                    this.T = false;
                    this.U = false;
                    textView.setText(xd6.M0(this.F.f ? 2131746106 : 2131743181, null));
                    e7aVar.setVisibility(8);
                    j7aVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    q7aVar6.d();
                }
            }
            q7a q7aVar8 = new q7a(i3, this.a0, storyItem);
            this.G = q7aVar8;
            q7aVar8.e(f7aVar, this.U, this.T);
            this.G.c();
            if (sparseArray != null) {
                sparseArray.put(storyItem.id, this.G);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(storyItem.id, this.G);
                ef7.s1(i3).e0.x.k(storyItem.dialogId, sparseArray2);
            }
            q7aVar = this.F;
            if (q7aVar != null) {
            }
            q7aVar2 = this.G;
            this.F = q7aVar2;
            if (q7aVar2 != null) {
                arrayList = q7aVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            q7aVar3 = this.F;
            if (q7aVar3 != null) {
            }
            q7aVar4 = this.F;
            if (!q7aVar4.e) {
            }
            storyViews = storyItem.views;
            if (storyViews != null) {
            }
            this.S = false;
            this.T = false;
            this.U = false;
            textView.setText(xd6.M0(this.F.f ? 2131746106 : 2131743181, null));
            e7aVar.setVisibility(8);
            j7aVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(xd6.M0(2131743447, null));
            e7aVar.setVisibility(8);
            j7aVar.setVisibility(8);
        }
        j7aVar.a.setVisibility(this.T ? 0 : 8);
        j7aVar.c.setVisibility(this.U ? 0 : 8);
        j7aVar.d.setVisibility(this.U ? 0 : 8);
        if (this.U) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = hl.M(this.e - 8);
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).topMargin = hl.M(this.e - 17);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        q7a q7aVar = this.F;
        if (q7aVar != null) {
            ArrayList arrayList = q7aVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        lq7.f(i).b(this, lq7.y5);
        lq7.f(i).b(this, lq7.b3);
        setTag(R.id.bulletin_delegate_tag, new s10(this, (byte) 18));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        q7a q7aVar = this.F;
        if (q7aVar != null) {
            q7aVar.r.remove(this);
        }
        int i = this.w;
        lq7.f(i).n(this, lq7.y5);
        lq7.f(i).n(this, lq7.b3);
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
        a7a a7aVar = this.r;
        if (f != a7aVar.getPaddingBottom()) {
            a7aVar.setPadding(0, (int) f, 0, 0);
            a7aVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override // qrb
    public final void updateColors() {
        try {
            int v0 = xrb.v0(xrb.h5, this.s);
            View view = this.a;
            if (view == null || v0 == this.b0) {
                return;
            }
            this.b0 = v0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v0, 0}));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
