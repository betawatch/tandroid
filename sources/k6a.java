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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public abstract class k6a extends FrameLayout implements hqb, ap7 {
    public static final /* synthetic */ int c0 = 0;
    public q6a E;
    public j6a F;
    public j6a G;
    public n8b H;
    public int I;
    public boolean J;
    public final q89 K;
    public final cfb L;
    public final x5a M;
    public final y5a N;
    public final ak9 O;
    public final y5a P;
    public final c6a Q;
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
    public b6a f;
    public final TextView h;
    public int n;
    public final t5a r;
    public final g63 s;
    public final int w;
    public final g6a x;
    public final pe4 y;

    public k6a(cfb cfbVar, Context context, y5a y5aVar, ak9 ak9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new y5a();
        this.N = y5aVar;
        this.O = ak9Var;
        g63 g63Var = cfbVar.E;
        this.s = g63Var;
        this.L = cfbVar;
        this.w = cfbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        nrb.X(textView, pqb.j5, g63Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setPadding(gl.M(21.0f), gl.M(6.0f), gl.M(21.0f), gl.M(8.0f));
        c6a c6aVar = new c6a(this, getContext());
        this.Q = c6aVar;
        t5a t5aVar = new t5a(this, context, g63Var);
        this.r = t5aVar;
        t5aVar.setClipToPadding(false);
        this.K = new q89(t5aVar, true);
        pe4 pe4Var = new pe4(0, t5aVar);
        this.y = pe4Var;
        t5aVar.setLayoutManager(pe4Var);
        t5aVar.setNestedScrollingEnabled(true);
        g6a g6aVar = new g6a(this);
        this.x = g6aVar;
        t5aVar.setAdapter(g6aVar);
        addView(t5aVar);
        this.d = new kp(t5aVar);
        t5aVar.setOnScrollListener(new cb8(this, (byte) 20));
        t5aVar.setOnItemClickListener(new l0(this, cfbVar, (byte) 21));
        t5aVar.setOnItemLongClickListener(new w5a(this, cfbVar));
        g6aVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = pqb.h5;
        int v0 = pqb.v0(i, g63Var);
        this.b0 = v0;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        frameLayout.addView(view, que.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        nrb.h(i, g63Var, view2);
        frameLayout.addView(view2, que.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(c6aVar);
        frameLayout.addView(textView);
        x5a x5aVar = new x5a(this, getContext(), g63Var);
        this.M = x5aVar;
        x5aVar.setHint(sc6.M0(2131745556, null));
        frameLayout.addView(x5aVar, que.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) ce7.s1(i).e0.x.f(storyItem.dialogId);
            j6a j6aVar = sparseArray == null ? null : (j6a) sparseArray.get(storyItem.id);
            TL_stories.StoryViews storyViews = storyItem.views;
            int i2 = storyViews == null ? 0 : storyViews.views_count;
            if (j6aVar != null) {
                if (j6aVar.a == i2) {
                    return;
                } else {
                    j6aVar.d();
                }
            }
            j6a j6aVar2 = new j6a(i, j, storyItem);
            j6aVar2.c();
            if (sparseArray == null) {
                ej6 ej6Var = ce7.s1(i).e0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                ej6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, j6aVar2);
        }
    }

    public final void a() {
        if (this.F == null || this.y.M0() <= this.x.c.size() - 10) {
            return;
        }
        this.F.c();
    }

    public final boolean b(TL_stories.StoryView storyView) {
        rab rabVar;
        mcb mcbVar;
        if (storyView == null) {
            return true;
        }
        int i = this.w;
        if (ce7.s1(i).O1().M(storyView) || ce7.s1(i).x0.indexOfKey(storyView.user_id) >= 0) {
            return false;
        }
        TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(storyView.user_id));
        q6a q6aVar = this.E;
        if (q6aVar == null) {
            return true;
        }
        TL_stories.StoryItem storyItem = q6aVar.a;
        if (storyItem != null) {
            if (storyItem.parsedPrivacy == null) {
                storyItem.parsedPrivacy = new mcb(i, storyItem.privacy);
            }
            return this.E.a.parsedPrivacy.b(X1);
        }
        r8b r8bVar = q6aVar.b;
        if (r8bVar == null || (rabVar = r8bVar.c) == null || (mcbVar = rabVar.E0) == null) {
            return true;
        }
        return mcbVar.b(X1);
    }

    public final void c(j6a j6aVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        g6a g6aVar = this.x;
        int size = g6aVar.c.size();
        y5a y5aVar = this.P;
        if (TextUtils.isEmpty(y5aVar.c) && !y5aVar.b) {
            h();
        }
        g6aVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = j6aVar.i;
            if (j6aVar != this.F || this.I >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.I; i < arrayList.size(); i++) {
                TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                    storyItem.dialogId = fg3.n(tL_storyReactionPublicRepost.peer_id);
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

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int S;
        int i3 = 0;
        if (i == ep7.y5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = ce7.s1(i4).e0.x(pdc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            q6a q6aVar = this.E;
                            q6aVar.b = null;
                            q6aVar.a = storyItem;
                            f(this.a0, q6aVar);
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
        if (i != ep7.c3) {
            return;
        }
        while (true) {
            t5a t5aVar = this.r;
            if (i3 >= t5aVar.getChildCount()) {
                return;
            }
            View childAt = t5aVar.getChildAt(i3);
            if ((childAt instanceof m59) && (S = RecyclerView.S(childAt)) >= 0) {
                g6a g6aVar = this.x;
                if (S < g6aVar.c.size()) {
                    ((m59) childAt).a(true, b(((d6a) g6aVar.c.get(S)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        t5a t5aVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            t5aVar = this.r;
            if (i2 >= t5aVar.getChildCount()) {
                break;
            }
            View childAt = t5aVar.getChildAt(i2);
            int T = RecyclerView.T(childAt);
            if (T < i || i == -1) {
                view = childAt;
                i = T;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : t5aVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            n6a n6aVar = (n6a) this;
            int intValue = ((Integer) n6aVar.getTag()).intValue();
            r6a r6aVar = n6aVar.d0.e;
            l6a l6aVar = r6aVar.h;
            if (intValue == r6aVar.F.getCurrentItem()) {
                l6aVar.setAlpha(Utilities.i(f / r6aVar.d, 1.0f, 0.0f));
                l6aVar.setTranslationY((-(r6aVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-gl.M(6.0f), max, gl.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != t5aVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = t5aVar.getPaddingTop() / 2.0f;
                kp kpVar = this.d;
                if (translationY > paddingTop) {
                    kpVar.z((int) (-(t5aVar.getPaddingTop() - frameLayout.getTranslationY())));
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
        canvas.clipRect(0, gl.M(this.e), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    public final void e() {
        j6a j6aVar = this.F;
        if (j6aVar != null) {
            j6aVar.r.remove(this);
        }
        j6a j6aVar2 = this.G;
        this.F = j6aVar2;
        if (j6aVar2 == null) {
            return;
        }
        ArrayList arrayList = j6aVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, q6a q6aVar) {
        this.a0 = j;
        this.E = q6aVar;
        h();
        g(false);
        if (q6aVar == null || q6aVar.a == null) {
            return;
        }
        dr7 n = dr7.n(this.w);
        int i = q6aVar.a.id;
        if (j == n.getUserConfig().e()) {
            dr7.l0.c(new wq7(n, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        y5a y5aVar = this.P;
        boolean z2 = y5aVar.b;
        c6a c6aVar = this.Q;
        if (z2 != c6aVar.s || !z) {
            ValueAnimator valueAnimator = c6aVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                c6aVar.x.cancel();
            }
            c6aVar.s = z2;
            if (z) {
                c6aVar.e.set(c6aVar.n);
                c6aVar.f = c6aVar.c.getAlpha();
                c6aVar.h = c6aVar.d.getAlpha();
                c6aVar.r = 0.0f;
                c6aVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                c6aVar.x = ofFloat;
                ofFloat.addUpdateListener(new k69(c6aVar, (byte) 21));
                c6aVar.x.addListener(new zq9((Object) c6aVar, (byte) 9));
                c6aVar.x.setDuration(250L);
                c6aVar.x.setInterpolator(t43.f);
                c6aVar.x.start();
            } else {
                c6aVar.r = 1.0f;
                c6aVar.invalidate();
            }
        }
        boolean z3 = y5aVar.a;
        gd9 gd9Var = c6aVar.w;
        if (z3) {
            j6a j6aVar = this.F;
            i = (j6aVar == null || !j6aVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        gd9Var.a(i, z);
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
        j6a j6aVar;
        j6a j6aVar2;
        j6a j6aVar3;
        j6a j6aVar4;
        TL_stories.StoryViews storyViews;
        j6a j6aVar5;
        ArrayList arrayList;
        this.S = false;
        this.U = false;
        this.T = false;
        TL_stories.StoryItem storyItem = this.E.a;
        x5a x5aVar = this.M;
        TextView textView = this.h;
        c6a c6aVar = this.Q;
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
            SparseArray sparseArray = (SparseArray) ce7.s1(i3).e0.x.f(storyItem.dialogId);
            j6a j6aVar6 = sparseArray != null ? (j6a) sparseArray.get(storyItem.id) : null;
            this.G = j6aVar6;
            TL_stories.StoryViews storyViews3 = storyItem.views;
            int i4 = storyViews3 == null ? 0 : storyViews3.views_count;
            y5a y5aVar = this.P;
            if (j6aVar6 != null) {
                if (j6aVar6.f || j6aVar6.a == i4) {
                    j6aVar6.e(y5aVar, this.U, this.T);
                    j6aVar = this.F;
                    if (j6aVar != null) {
                        j6aVar.r.remove(this);
                    }
                    j6aVar2 = this.G;
                    this.F = j6aVar2;
                    if (j6aVar2 != null && this.J) {
                        arrayList = j6aVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    j6aVar3 = this.F;
                    if (j6aVar3 != null || !j6aVar3.j || pdc.h(i3).p()) {
                        j6aVar4 = this.F;
                        if (!j6aVar4.e || j6aVar4.m || !j6aVar4.g.isEmpty() || !this.F.i.isEmpty() || !TextUtils.isEmpty(this.F.s.c)) {
                            storyViews = storyItem.views;
                            if (storyViews != null || storyViews.views_count == 0) {
                                this.S = false;
                                this.T = false;
                                this.U = false;
                                textView.setText(sc6.M0(this.F.f ? 2131746106 : 2131743181, null));
                                x5aVar.setVisibility(8);
                                c6aVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                c6aVar.setVisibility(0);
                                j6a j6aVar7 = this.F;
                                if (j6aVar7.k) {
                                    textView.setText(sc6.M0(j6aVar7.f ? 2131746106 : 2131743181, null));
                                    this.S = false;
                                    this.T = false;
                                    this.U = false;
                                } else {
                                    if (j6aVar7.b() < 20 && this.F.b() < storyItem.views.views_count) {
                                        j6aVar5 = this.F;
                                        if (!j6aVar5.e && !j6aVar5.m) {
                                            this.S = false;
                                            this.T = false;
                                            this.U = false;
                                            textView.setText(sc6.M0(j6aVar5.f ? 2131746106 : 2131743181, null));
                                        }
                                    }
                                    j6aVar5 = this.F;
                                    this.S = !j6aVar5.f && storyItem.views.views_count >= 15;
                                    TL_stories.StoryViews storyViews4 = storyItem.views;
                                    int i5 = storyViews4.reactions_count;
                                    boolean z2 = g11.a;
                                    this.T = i5 >= 5;
                                    this.U = (storyItem.dialogId < j || storyViews4.views_count < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
                                    textView.setText(sc6.M0(j6aVar5.f ? 2131746106 : 2131743181, null));
                                }
                                x5aVar.setVisibility(this.S ? 0 : 8);
                                this.e = this.S ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.S = false;
                    this.T = false;
                    this.U = false;
                    textView.setText(sc6.M0(this.F.f ? 2131746106 : 2131743181, null));
                    x5aVar.setVisibility(8);
                    c6aVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    j6aVar6.d();
                }
            }
            j6a j6aVar8 = new j6a(i3, this.a0, storyItem);
            this.G = j6aVar8;
            j6aVar8.e(y5aVar, this.U, this.T);
            this.G.c();
            if (sparseArray != null) {
                sparseArray.put(storyItem.id, this.G);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(storyItem.id, this.G);
                ce7.s1(i3).e0.x.k(storyItem.dialogId, sparseArray2);
            }
            j6aVar = this.F;
            if (j6aVar != null) {
            }
            j6aVar2 = this.G;
            this.F = j6aVar2;
            if (j6aVar2 != null) {
                arrayList = j6aVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            j6aVar3 = this.F;
            if (j6aVar3 != null) {
            }
            j6aVar4 = this.F;
            if (!j6aVar4.e) {
            }
            storyViews = storyItem.views;
            if (storyViews != null) {
            }
            this.S = false;
            this.T = false;
            this.U = false;
            textView.setText(sc6.M0(this.F.f ? 2131746106 : 2131743181, null));
            x5aVar.setVisibility(8);
            c6aVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(sc6.M0(2131743447, null));
            x5aVar.setVisibility(8);
            c6aVar.setVisibility(8);
        }
        c6aVar.a.setVisibility(this.T ? 0 : 8);
        c6aVar.c.setVisibility(this.U ? 0 : 8);
        c6aVar.d.setVisibility(this.U ? 0 : 8);
        if (this.U) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = gl.M(this.e - 8);
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).topMargin = gl.M(this.e - 17);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        j6a j6aVar = this.F;
        if (j6aVar != null) {
            ArrayList arrayList = j6aVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        ep7.f(i).b(this, ep7.y5);
        ep7.f(i).b(this, ep7.c3);
        setTag(R.id.bulletin_delegate_tag, new s10(this, (byte) 18));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        j6a j6aVar = this.F;
        if (j6aVar != null) {
            j6aVar.r.remove(this);
        }
        int i = this.w;
        ep7.f(i).n(this, ep7.y5);
        ep7.f(i).n(this, ep7.c3);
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
        t5a t5aVar = this.r;
        if (f != t5aVar.getPaddingBottom()) {
            t5aVar.setPadding(0, (int) f, 0, 0);
            t5aVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override // hqb
    public final void updateColors() {
        try {
            int v0 = pqb.v0(pqb.h5, this.s);
            View view = this.a;
            if (view == null || v0 == this.b0) {
                return;
            }
            this.b0 = v0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v0, 0}));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
