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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public abstract class ada extends FrameLayout implements zxb, qv7 {
    public static final /* synthetic */ int c0 = 0;
    public gda E;
    public zca F;
    public zca G;
    public zfb H;
    public int I;
    public boolean J;
    public final kf9 K;
    public final smb L;
    public final nca M;
    public final oca N;
    public final kp9 O;
    public final oca P;
    public final sca Q;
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
    public final kq d;
    public byte e;
    public rca f;
    public final TextView h;
    public int n;
    public final jca r;
    public final s83 s;
    public final int w;
    public final wca x;
    public final th4 y;

    public ada(smb smbVar, Context context, oca ocaVar, kp9 kp9Var) {
        super(context);
        this.e = (byte) 96;
        this.P = new oca();
        this.N = ocaVar;
        this.O = kp9Var;
        s83 s83Var = smbVar.E;
        this.s = s83Var;
        this.L = smbVar;
        this.w = smbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        izb.X(textView, gyb.d5, s83Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(21.0f), bm.M(6.0f), bm.M(21.0f), bm.M(8.0f));
        sca scaVar = new sca(this, getContext());
        this.Q = scaVar;
        jca jcaVar = new jca(this, context, s83Var);
        this.r = jcaVar;
        jcaVar.setClipToPadding(false);
        this.K = new kf9(jcaVar, true);
        th4 th4Var = new th4(0, jcaVar);
        this.y = th4Var;
        jcaVar.setLayoutManager(th4Var);
        jcaVar.setNestedScrollingEnabled(true);
        wca wcaVar = new wca(this);
        this.x = wcaVar;
        jcaVar.setAdapter(wcaVar);
        addView(jcaVar);
        this.d = new kq(jcaVar);
        jcaVar.setOnScrollListener(new cp7(this, (byte) 23));
        jcaVar.setOnItemClickListener(new l0(this, smbVar, (byte) 21));
        jcaVar.setOnItemLongClickListener(new mca(this, smbVar));
        wcaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = gyb.b5;
        int u0 = gyb.u0(i, s83Var);
        this.b0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, l3f.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        izb.h(i, s83Var, view2);
        frameLayout.addView(view2, l3f.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(scaVar);
        frameLayout.addView(textView);
        nca ncaVar = new nca(this, getContext(), s83Var);
        this.M = ncaVar;
        ncaVar.setHint(ki6.M0(2131745476, null));
        frameLayout.addView(ncaVar, l3f.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) oj7.s1(i).g0.x.f(storyItem.dialogId);
            zca zcaVar = sparseArray == null ? null : (zca) sparseArray.get(storyItem.id);
            TL_stories.StoryViews storyViews = storyItem.views;
            int i2 = storyViews == null ? 0 : storyViews.views_count;
            if (zcaVar != null) {
                if (zcaVar.a == i2) {
                    return;
                } else {
                    zcaVar.d();
                }
            }
            zca zcaVar2 = new zca(i, j, storyItem);
            zcaVar2.c();
            if (sparseArray == null) {
                wo6 wo6Var = oj7.s1(i).g0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                wo6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, zcaVar2);
        }
    }

    public final void a() {
        if (this.F == null || this.y.M0() <= this.x.c.size() - 10) {
            return;
        }
        this.F.c();
    }

    public final boolean b(TL_stories.StoryView storyView) {
        iib iibVar;
        bkb bkbVar;
        if (storyView == null) {
            return true;
        }
        int i = this.w;
        if (oj7.s1(i).O1().M(storyView) || oj7.s1(i).z0.indexOfKey(storyView.user_id) >= 0) {
            return false;
        }
        TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(storyView.user_id));
        gda gdaVar = this.E;
        if (gdaVar == null) {
            return true;
        }
        TL_stories.StoryItem storyItem = gdaVar.a;
        if (storyItem != null) {
            if (storyItem.parsedPrivacy == null) {
                storyItem.parsedPrivacy = new bkb(i, storyItem.privacy);
            }
            return this.E.a.parsedPrivacy.b(X1);
        }
        dgb dgbVar = gdaVar.b;
        if (dgbVar == null || (iibVar = dgbVar.c) == null || (bkbVar = iibVar.E0) == null) {
            return true;
        }
        return bkbVar.b(X1);
    }

    public final void c(zca zcaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        wca wcaVar = this.x;
        int size = wcaVar.c.size();
        oca ocaVar = this.P;
        if (TextUtils.isEmpty(ocaVar.c) && !ocaVar.b) {
            h();
        }
        wcaVar.E();
        this.K.b(size - 1);
        a();
        if (this.H != null) {
            ArrayList arrayList = zcaVar.i;
            if (zcaVar != this.F || this.I >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.I; i < arrayList.size(); i++) {
                TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                    storyItem.dialogId = si3.n(tL_storyReactionPublicRepost.peer_id);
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

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int T;
        int i3 = 0;
        if (i == uv7.A5) {
            if (this.E.b != null) {
                int i4 = this.w;
                TL_stories.PeerStories x = oj7.s1(i4).g0.x(ilc.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.E.b.e)) {
                            gda gdaVar = this.E;
                            gdaVar.b = null;
                            gdaVar.a = storyItem;
                            f(this.a0, gdaVar);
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
        if (i != uv7.d3) {
            return;
        }
        while (true) {
            jca jcaVar = this.r;
            if (i3 >= jcaVar.getChildCount()) {
                return;
            }
            View childAt = jcaVar.getChildAt(i3);
            if ((childAt instanceof ic9) && (T = RecyclerView.T(childAt)) >= 0) {
                wca wcaVar = this.x;
                if (T < wcaVar.c.size()) {
                    ((ic9) childAt).a(true, b(((tca) wcaVar.c.get(T)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jca jcaVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            jcaVar = this.r;
            if (i2 >= jcaVar.getChildCount()) {
                break;
            }
            View childAt = jcaVar.getChildAt(i2);
            int U = RecyclerView.U(childAt);
            if (U < i || i == -1) {
                view = childAt;
                i = U;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : jcaVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            dda ddaVar = (dda) this;
            int intValue = ((Integer) ddaVar.getTag()).intValue();
            hda hdaVar = ddaVar.d0.e;
            bda bdaVar = hdaVar.h;
            if (intValue == hdaVar.F.getCurrentItem()) {
                bdaVar.setAlpha(Utilities.i(f / hdaVar.d, 1.0f, 0.0f));
                bdaVar.setTranslationY((-(hdaVar.d - f)) / 2.0f);
            }
        }
        this.V.setBounds(-bm.M(6.0f), max, bm.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.V.draw(canvas);
        if (this.W) {
            this.W = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != jcaVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = jcaVar.getPaddingTop() / 2.0f;
                kq kqVar = this.d;
                if (translationY > paddingTop) {
                    kqVar.y((int) (-(jcaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    kqVar.y((int) frameLayout.getTranslationY());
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
        canvas.clipRect(0, bm.M(this.e), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    public final void e() {
        zca zcaVar = this.F;
        if (zcaVar != null) {
            zcaVar.r.remove(this);
        }
        zca zcaVar2 = this.G;
        this.F = zcaVar2;
        if (zcaVar2 == null) {
            return;
        }
        ArrayList arrayList = zcaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.F.e(this.P, this.U, this.T);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, gda gdaVar) {
        this.a0 = j;
        this.E = gdaVar;
        h();
        g(false);
        if (gdaVar == null || gdaVar.a == null) {
            return;
        }
        sx7 n = sx7.n(this.w);
        int i = gdaVar.a.id;
        if (j == n.getUserConfig().e()) {
            sx7.l0.b(new mx7(n, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        oca ocaVar = this.P;
        boolean z2 = ocaVar.b;
        sca scaVar = this.Q;
        if (z2 != scaVar.s || !z) {
            ValueAnimator valueAnimator = scaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                scaVar.x.cancel();
            }
            scaVar.s = z2;
            if (z) {
                scaVar.e.set(scaVar.n);
                scaVar.f = scaVar.c.getAlpha();
                scaVar.h = scaVar.d.getAlpha();
                scaVar.r = 0.0f;
                scaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                scaVar.x = ofFloat;
                ofFloat.addUpdateListener(new gaa(scaVar, (byte) 2));
                scaVar.x.addListener(new c19((Object) scaVar, (byte) 18));
                scaVar.x.setDuration(250L);
                scaVar.x.setInterpolator(f73.f);
                scaVar.x.start();
            } else {
                scaVar.r = 1.0f;
                scaVar.invalidate();
            }
        }
        boolean z3 = ocaVar.a;
        ak9 ak9Var = scaVar.w;
        if (z3) {
            zca zcaVar = this.F;
            i = (zcaVar == null || !zcaVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        ak9Var.a(i, z);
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
        zca zcaVar;
        zca zcaVar2;
        zca zcaVar3;
        zca zcaVar4;
        TL_stories.StoryViews storyViews;
        zca zcaVar5;
        ArrayList arrayList;
        this.S = false;
        this.U = false;
        this.T = false;
        TL_stories.StoryItem storyItem = this.E.a;
        nca ncaVar = this.M;
        TextView textView = this.h;
        sca scaVar = this.Q;
        if (storyItem != null) {
            TL_stories.StoryViews storyViews2 = storyItem.views;
            if (storyViews2 != null) {
                int i = storyViews2.views_count;
                j = 0;
                this.S = i >= 15;
                int i2 = storyViews2.reactions_count;
                boolean z = o21.a;
                this.T = i2 >= 10;
                this.U = (storyItem.dialogId < 0 || i < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
            } else {
                j = 0;
            }
            int i3 = this.w;
            SparseArray sparseArray = (SparseArray) oj7.s1(i3).g0.x.f(storyItem.dialogId);
            zca zcaVar6 = sparseArray != null ? (zca) sparseArray.get(storyItem.id) : null;
            this.G = zcaVar6;
            TL_stories.StoryViews storyViews3 = storyItem.views;
            int i4 = storyViews3 == null ? 0 : storyViews3.views_count;
            oca ocaVar = this.P;
            if (zcaVar6 != null) {
                if (zcaVar6.f || zcaVar6.a == i4) {
                    zcaVar6.e(ocaVar, this.U, this.T);
                    zcaVar = this.F;
                    if (zcaVar != null) {
                        zcaVar.r.remove(this);
                    }
                    zcaVar2 = this.G;
                    this.F = zcaVar2;
                    if (zcaVar2 != null && this.J) {
                        arrayList = zcaVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    zcaVar3 = this.F;
                    if (zcaVar3 != null || !zcaVar3.j || ilc.h(i3).p()) {
                        zcaVar4 = this.F;
                        if (!zcaVar4.e || zcaVar4.m || !zcaVar4.g.isEmpty() || !this.F.i.isEmpty() || !TextUtils.isEmpty(this.F.s.c)) {
                            storyViews = storyItem.views;
                            if (storyViews != null || storyViews.views_count == 0) {
                                this.S = false;
                                this.T = false;
                                this.U = false;
                                textView.setText(ki6.M0(this.F.f ? 2131746029 : 2131743092, null));
                                ncaVar.setVisibility(8);
                                scaVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                scaVar.setVisibility(0);
                                zca zcaVar7 = this.F;
                                if (zcaVar7.k) {
                                    textView.setText(ki6.M0(zcaVar7.f ? 2131746029 : 2131743092, null));
                                    this.S = false;
                                    this.T = false;
                                    this.U = false;
                                } else {
                                    if (zcaVar7.b() < 20 && this.F.b() < storyItem.views.views_count) {
                                        zcaVar5 = this.F;
                                        if (!zcaVar5.e && !zcaVar5.m) {
                                            this.S = false;
                                            this.T = false;
                                            this.U = false;
                                            textView.setText(ki6.M0(zcaVar5.f ? 2131746029 : 2131743092, null));
                                        }
                                    }
                                    zcaVar5 = this.F;
                                    this.S = !zcaVar5.f && storyItem.views.views_count >= 15;
                                    TL_stories.StoryViews storyViews4 = storyItem.views;
                                    int i5 = storyViews4.reactions_count;
                                    boolean z2 = o21.a;
                                    this.T = i5 >= 5;
                                    this.U = (storyItem.dialogId < j || storyViews4.views_count < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
                                    textView.setText(ki6.M0(zcaVar5.f ? 2131746029 : 2131743092, null));
                                }
                                ncaVar.setVisibility(this.S ? 0 : 8);
                                this.e = this.S ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.S = false;
                    this.T = false;
                    this.U = false;
                    textView.setText(ki6.M0(this.F.f ? 2131746029 : 2131743092, null));
                    ncaVar.setVisibility(8);
                    scaVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    zcaVar6.d();
                }
            }
            zca zcaVar8 = new zca(i3, this.a0, storyItem);
            this.G = zcaVar8;
            zcaVar8.e(ocaVar, this.U, this.T);
            this.G.c();
            if (sparseArray != null) {
                sparseArray.put(storyItem.id, this.G);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(storyItem.id, this.G);
                oj7.s1(i3).g0.x.k(storyItem.dialogId, sparseArray2);
            }
            zcaVar = this.F;
            if (zcaVar != null) {
            }
            zcaVar2 = this.G;
            this.F = zcaVar2;
            if (zcaVar2 != null) {
                arrayList = zcaVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            zcaVar3 = this.F;
            if (zcaVar3 != null) {
            }
            zcaVar4 = this.F;
            if (!zcaVar4.e) {
            }
            storyViews = storyItem.views;
            if (storyViews != null) {
            }
            this.S = false;
            this.T = false;
            this.U = false;
            textView.setText(ki6.M0(this.F.f ? 2131746029 : 2131743092, null));
            ncaVar.setVisibility(8);
            scaVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(ki6.M0(2131743358, null));
            ncaVar.setVisibility(8);
            scaVar.setVisibility(8);
        }
        scaVar.a.setVisibility(this.T ? 0 : 8);
        scaVar.c.setVisibility(this.U ? 0 : 8);
        scaVar.d.setVisibility(this.U ? 0 : 8);
        if (this.U) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = bm.M(this.e - 8);
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).topMargin = bm.M(this.e - 17);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        zca zcaVar = this.F;
        if (zcaVar != null) {
            ArrayList arrayList = zcaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.F.p.clear();
        }
        this.x.E();
        int i = this.w;
        uv7.f(i).b(this, uv7.A5);
        uv7.f(i).b(this, uv7.d3);
        setTag(R.id.bulletin_delegate_tag, new dz(this, (byte) 19));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        zca zcaVar = this.F;
        if (zcaVar != null) {
            zcaVar.r.remove(this);
        }
        int i = this.w;
        uv7.f(i).n(this, uv7.A5);
        uv7.f(i).n(this, uv7.d3);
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
        jca jcaVar = this.r;
        if (f != jcaVar.getPaddingBottom()) {
            jcaVar.setPadding(0, (int) f, 0, 0);
            jcaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.V = drawable;
    }

    @Override // zxb
    public final void updateColors() {
        try {
            int u0 = gyb.u0(gyb.b5, this.s);
            View view = this.a;
            if (view == null || u0 == this.b0) {
                return;
            }
            this.b0 = u0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
