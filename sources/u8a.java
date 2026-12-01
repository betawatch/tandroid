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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class u8a extends FrameLayout implements vsb, jr7 {
    public static final /* synthetic */ int c0 = 0;
    public a9a E;
    public t8a F;
    public t8a G;
    public yab H;
    public int I;
    public boolean J;
    public final xa9 K;
    public final nhb L;
    public final h8a M;
    public final i8a N;
    public final km9 O;
    public final i8a P;
    public final m8a Q;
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
    public final jp d;
    public byte e;
    public l8a f;
    public final TextView h;
    public int n;
    public final d8a r;
    public final d73 s;
    public final int w;
    public final q8a x;
    public final rf4 y;

    public u8a(nhb nhbVar, Context context, i8a i8aVar, km9 km9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new i8a();
        this.N = i8aVar;
        this.O = km9Var;
        d73 d73Var = nhbVar.E;
        this.s = d73Var;
        this.L = nhbVar;
        this.w = nhbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        aub.X(textView, ctb.j5, d73Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setPadding(gl.M(21.0f), gl.M(6.0f), gl.M(21.0f), gl.M(8.0f));
        m8a m8aVar = new m8a(this, getContext());
        this.Q = m8aVar;
        d8a d8aVar = new d8a(this, context, d73Var);
        this.r = d8aVar;
        d8aVar.setClipToPadding(false);
        this.K = new xa9(d8aVar, true);
        rf4 rf4Var = new rf4(0, d8aVar);
        this.y = rf4Var;
        d8aVar.setLayoutManager(rf4Var);
        d8aVar.setNestedScrollingEnabled(true);
        q8a q8aVar = new q8a(this);
        this.x = q8aVar;
        d8aVar.setAdapter(q8aVar);
        addView(d8aVar);
        this.d = new jp(d8aVar);
        byte b = 21;
        d8aVar.setOnScrollListener(new vt7(this, b));
        d8aVar.setOnItemClickListener(new l0(this, nhbVar, b));
        d8aVar.setOnItemLongClickListener(new g8a(this, nhbVar));
        q8aVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = ctb.h5;
        int v0 = ctb.v0(i, d73Var);
        this.b0 = v0;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        frameLayout.addView(view, uxe.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        aub.h(i, d73Var, view2);
        frameLayout.addView(view2, uxe.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(m8aVar);
        frameLayout.addView(textView);
        h8a h8aVar = new h8a(this, getContext(), d73Var);
        this.M = h8aVar;
        h8aVar.setHint(ve6.M0(2131745556, null));
        frameLayout.addView(h8aVar, uxe.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) fg7.s1(i).e0.x.f(storyItem.dialogId);
            t8a t8aVar = sparseArray == null ? null : (t8a) sparseArray.get(storyItem.id);
            TL_stories.StoryViews storyViews = storyItem.views;
            int i2 = storyViews == null ? 0 : storyViews.views_count;
            if (t8aVar != null) {
                if (t8aVar.a == i2) {
                    return;
                } else {
                    t8aVar.d();
                }
            }
            t8a t8aVar2 = new t8a(i, j, storyItem);
            t8aVar2.c();
            if (sparseArray == null) {
                gl6 gl6Var = fg7.s1(i).e0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                gl6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, t8aVar2);
        }
    }

    public final void a() {
        if (this.F == null || this.y.M0() <= this.x.c.size() - 10) {
            return;
        }
        this.F.c();
    }

    public final boolean b(TL_stories.StoryView storyView) {
        cdb cdbVar;
        web webVar;
        if (storyView == null) {
            return true;
        }
        int i = this.w;
        if (fg7.s1(i).O1().M(storyView) || fg7.s1(i).x0.indexOfKey(storyView.user_id) >= 0) {
            return false;
        }
        TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(storyView.user_id));
        a9a a9aVar = this.E;
        if (a9aVar == null) {
            return true;
        }
        TL_stories.StoryItem storyItem = a9aVar.a;
        if (storyItem != null) {
            if (storyItem.parsedPrivacy == null) {
                storyItem.parsedPrivacy = new web(i, storyItem.privacy);
            }
            return this.E.a.parsedPrivacy.b(X1);
        }
        cbb cbbVar = a9aVar.b;
        if (cbbVar == null || (cdbVar = cbbVar.c) == null || (webVar = cdbVar.E0) == null) {
            return true;
        }
        return webVar.b(X1);
    }

    public final void c(t8a t8aVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        q8a q8aVar = this.x;
        int size = q8aVar.c.size();
        i8a i8aVar = this.P;
        if (TextUtils.isEmpty(i8aVar.c) && !i8aVar.b) {
            h();
        }
        q8aVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = t8aVar.i;
            if (t8aVar != this.F || this.I >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.I; i < arrayList.size(); i++) {
                TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                    storyItem.dialogId = bh3.n(tL_storyReactionPublicRepost.peer_id);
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

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int S;
        int i3 = 0;
        if (i == nr7.y5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = fg7.s1(i4).e0.x(bgc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            a9a a9aVar = this.E;
                            a9aVar.b = null;
                            a9aVar.a = storyItem;
                            f(this.a0, a9aVar);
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
        if (i != nr7.b3) {
            return;
        }
        while (true) {
            d8a d8aVar = this.r;
            if (i3 >= d8aVar.getChildCount()) {
                return;
            }
            View childAt = d8aVar.getChildAt(i3);
            if ((childAt instanceof u79) && (S = RecyclerView.S(childAt)) >= 0) {
                q8a q8aVar = this.x;
                if (S < q8aVar.c.size()) {
                    ((u79) childAt).a(true, b(((n8a) q8aVar.c.get(S)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        d8a d8aVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            d8aVar = this.r;
            if (i2 >= d8aVar.getChildCount()) {
                break;
            }
            View childAt = d8aVar.getChildAt(i2);
            int T = RecyclerView.T(childAt);
            if (T < i || i == -1) {
                view = childAt;
                i = T;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : d8aVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            x8a x8aVar = (x8a) this;
            int intValue = ((Integer) x8aVar.getTag()).intValue();
            b9a b9aVar = x8aVar.d0.e;
            v8a v8aVar = b9aVar.h;
            if (intValue == b9aVar.F.getCurrentItem()) {
                v8aVar.setAlpha(Utilities.i(f / b9aVar.d, 1.0f, 0.0f));
                v8aVar.setTranslationY((-(b9aVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-gl.M(6.0f), max, gl.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != d8aVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = d8aVar.getPaddingTop() / 2.0f;
                jp jpVar = this.d;
                if (translationY > paddingTop) {
                    jpVar.z((int) (-(d8aVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    jpVar.z((int) frameLayout.getTranslationY());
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
        t8a t8aVar = this.F;
        if (t8aVar != null) {
            t8aVar.r.remove(this);
        }
        t8a t8aVar2 = this.G;
        this.F = t8aVar2;
        if (t8aVar2 == null) {
            return;
        }
        ArrayList arrayList = t8aVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, a9a a9aVar) {
        this.a0 = j;
        this.E = a9aVar;
        h();
        g(false);
        if (a9aVar == null || a9aVar.a == null) {
            return;
        }
        ot7 n = ot7.n(this.w);
        int i = a9aVar.a.id;
        if (j == n.getUserConfig().e()) {
            ot7.l0.c(new ht7(n, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        i8a i8aVar = this.P;
        boolean z2 = i8aVar.b;
        m8a m8aVar = this.Q;
        if (z2 != m8aVar.s || !z) {
            ValueAnimator valueAnimator = m8aVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                m8aVar.x.cancel();
            }
            m8aVar.s = z2;
            if (z) {
                m8aVar.e.set(m8aVar.n);
                m8aVar.f = m8aVar.c.getAlpha();
                m8aVar.h = m8aVar.d.getAlpha();
                m8aVar.r = 0.0f;
                m8aVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                m8aVar.x = ofFloat;
                ofFloat.addUpdateListener(new w79(m8aVar, (byte) 25));
                m8aVar.x.addListener(new ya9((Object) m8aVar, (byte) 11));
                m8aVar.x.setDuration(250L);
                m8aVar.x.setInterpolator(q53.f);
                m8aVar.x.start();
            } else {
                m8aVar.r = 1.0f;
                m8aVar.invalidate();
            }
        }
        boolean z3 = i8aVar.a;
        rf9 rf9Var = m8aVar.w;
        if (z3) {
            t8a t8aVar = this.F;
            i = (t8aVar == null || !t8aVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        rf9Var.a(i, z);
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
        t8a t8aVar;
        t8a t8aVar2;
        t8a t8aVar3;
        t8a t8aVar4;
        TL_stories.StoryViews storyViews;
        t8a t8aVar5;
        ArrayList arrayList;
        this.S = false;
        this.U = false;
        this.T = false;
        TL_stories.StoryItem storyItem = this.E.a;
        h8a h8aVar = this.M;
        TextView textView = this.h;
        m8a m8aVar = this.Q;
        if (storyItem != null) {
            TL_stories.StoryViews storyViews2 = storyItem.views;
            if (storyViews2 != null) {
                int i = storyViews2.views_count;
                j = 0;
                this.S = i >= 15;
                int i2 = storyViews2.reactions_count;
                boolean z = r11.a;
                this.T = i2 >= 10;
                this.U = (storyItem.dialogId < 0 || i < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
            } else {
                j = 0;
            }
            int i3 = this.w;
            SparseArray sparseArray = (SparseArray) fg7.s1(i3).e0.x.f(storyItem.dialogId);
            t8a t8aVar6 = sparseArray != null ? (t8a) sparseArray.get(storyItem.id) : null;
            this.G = t8aVar6;
            TL_stories.StoryViews storyViews3 = storyItem.views;
            int i4 = storyViews3 == null ? 0 : storyViews3.views_count;
            i8a i8aVar = this.P;
            if (t8aVar6 != null) {
                if (t8aVar6.f || t8aVar6.a == i4) {
                    t8aVar6.e(i8aVar, this.U, this.T);
                    t8aVar = this.F;
                    if (t8aVar != null) {
                        t8aVar.r.remove(this);
                    }
                    t8aVar2 = this.G;
                    this.F = t8aVar2;
                    if (t8aVar2 != null && this.J) {
                        arrayList = t8aVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    t8aVar3 = this.F;
                    if (t8aVar3 != null || !t8aVar3.j || bgc.h(i3).p()) {
                        t8aVar4 = this.F;
                        if (!t8aVar4.e || t8aVar4.m || !t8aVar4.g.isEmpty() || !this.F.i.isEmpty() || !TextUtils.isEmpty(this.F.s.c)) {
                            storyViews = storyItem.views;
                            if (storyViews != null || storyViews.views_count == 0) {
                                this.S = false;
                                this.T = false;
                                this.U = false;
                                textView.setText(ve6.M0(this.F.f ? 2131746106 : 2131743181, null));
                                h8aVar.setVisibility(8);
                                m8aVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                m8aVar.setVisibility(0);
                                t8a t8aVar7 = this.F;
                                if (t8aVar7.k) {
                                    textView.setText(ve6.M0(t8aVar7.f ? 2131746106 : 2131743181, null));
                                    this.S = false;
                                    this.T = false;
                                    this.U = false;
                                } else {
                                    if (t8aVar7.b() < 20 && this.F.b() < storyItem.views.views_count) {
                                        t8aVar5 = this.F;
                                        if (!t8aVar5.e && !t8aVar5.m) {
                                            this.S = false;
                                            this.T = false;
                                            this.U = false;
                                            textView.setText(ve6.M0(t8aVar5.f ? 2131746106 : 2131743181, null));
                                        }
                                    }
                                    t8aVar5 = this.F;
                                    this.S = !t8aVar5.f && storyItem.views.views_count >= 15;
                                    TL_stories.StoryViews storyViews4 = storyItem.views;
                                    int i5 = storyViews4.reactions_count;
                                    boolean z2 = r11.a;
                                    this.T = i5 >= 5;
                                    this.U = (storyItem.dialogId < j || storyViews4.views_count < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
                                    textView.setText(ve6.M0(t8aVar5.f ? 2131746106 : 2131743181, null));
                                }
                                h8aVar.setVisibility(this.S ? 0 : 8);
                                this.e = this.S ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.S = false;
                    this.T = false;
                    this.U = false;
                    textView.setText(ve6.M0(this.F.f ? 2131746106 : 2131743181, null));
                    h8aVar.setVisibility(8);
                    m8aVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    t8aVar6.d();
                }
            }
            t8a t8aVar8 = new t8a(i3, this.a0, storyItem);
            this.G = t8aVar8;
            t8aVar8.e(i8aVar, this.U, this.T);
            this.G.c();
            if (sparseArray != null) {
                sparseArray.put(storyItem.id, this.G);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(storyItem.id, this.G);
                fg7.s1(i3).e0.x.k(storyItem.dialogId, sparseArray2);
            }
            t8aVar = this.F;
            if (t8aVar != null) {
            }
            t8aVar2 = this.G;
            this.F = t8aVar2;
            if (t8aVar2 != null) {
                arrayList = t8aVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            t8aVar3 = this.F;
            if (t8aVar3 != null) {
            }
            t8aVar4 = this.F;
            if (!t8aVar4.e) {
            }
            storyViews = storyItem.views;
            if (storyViews != null) {
            }
            this.S = false;
            this.T = false;
            this.U = false;
            textView.setText(ve6.M0(this.F.f ? 2131746106 : 2131743181, null));
            h8aVar.setVisibility(8);
            m8aVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(ve6.M0(2131743447, null));
            h8aVar.setVisibility(8);
            m8aVar.setVisibility(8);
        }
        m8aVar.a.setVisibility(this.T ? 0 : 8);
        m8aVar.c.setVisibility(this.U ? 0 : 8);
        m8aVar.d.setVisibility(this.U ? 0 : 8);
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
        t8a t8aVar = this.F;
        if (t8aVar != null) {
            ArrayList arrayList = t8aVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        nr7.f(i).b(this, nr7.y5);
        nr7.f(i).b(this, nr7.b3);
        setTag(R.id.bulletin_delegate_tag, new fy(this, (byte) 18));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        t8a t8aVar = this.F;
        if (t8aVar != null) {
            t8aVar.r.remove(this);
        }
        int i = this.w;
        nr7.f(i).n(this, nr7.y5);
        nr7.f(i).n(this, nr7.b3);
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
        d8a d8aVar = this.r;
        if (f != d8aVar.getPaddingBottom()) {
            d8aVar.setPadding(0, (int) f, 0, 0);
            d8aVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override // vsb
    public final void updateColors() {
        try {
            int v0 = ctb.v0(ctb.h5, this.s);
            View view = this.a;
            if (view == null || v0 == this.b0) {
                return;
            }
            this.b0 = v0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v0, 0}));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
