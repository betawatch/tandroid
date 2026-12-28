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
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class cca extends FrameLayout implements tie, uv7 {
    public static final /* synthetic */ int f0 = 0;
    public ica H;
    public bca I;
    public bca J;
    public ydb K;
    public int L;
    public boolean M;
    public final pe9 N;
    public final qkb O;
    public final pba P;
    public final qba Q;
    public final mo9 R;
    public final qba S;
    public final uba T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final View a;
    public boolean a0;
    public final View b;
    public Drawable b0;
    public final FrameLayout c;
    public boolean c0;
    public final wq d;
    public long d0;
    public byte e;
    public int e0;
    public tba f;
    public final TextView h;
    public int n;
    public final lba r;
    public final x73 s;
    public final int w;
    public final yba x;
    public final mi4 y;

    public cca(qkb qkbVar, Context context, qba qbaVar, mo9 mo9Var) {
        super(context);
        this.e = (byte) 96;
        this.S = new qba();
        this.Q = qbaVar;
        this.R = mo9Var;
        x73 x73Var = qkbVar.H;
        this.s = x73Var;
        this.O = qkbVar;
        this.w = qkbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        cke.X(textView, aje.d5, x73Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setPadding(nm.M(21.0f), nm.M(6.0f), nm.M(21.0f), nm.M(8.0f));
        uba ubaVar = new uba(this, getContext());
        this.T = ubaVar;
        lba lbaVar = new lba(this, context, x73Var);
        this.r = lbaVar;
        lbaVar.setClipToPadding(false);
        this.N = new pe9(lbaVar, true);
        mi4 mi4Var = new mi4(0, lbaVar);
        this.y = mi4Var;
        lbaVar.setLayoutManager(mi4Var);
        lbaVar.setNestedScrollingEnabled(true);
        yba ybaVar = new yba(this);
        this.x = ybaVar;
        lbaVar.setAdapter(ybaVar);
        addView(lbaVar);
        this.d = new wq(lbaVar, (byte) 13);
        lbaVar.setOnScrollListener(new rc7(this, (byte) 26));
        lbaVar.setOnItemClickListener(new k0(this, qkbVar, (byte) 21));
        lbaVar.setOnItemLongClickListener(new oba(this, qkbVar));
        ybaVar.E();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = aje.b5;
        int u0 = aje.u0(i, x73Var);
        this.e0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, nqh.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        cke.h(i, x73Var, view2);
        frameLayout.addView(view2, nqh.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(ubaVar);
        frameLayout.addView(textView);
        pba pbaVar = new pba(this, getContext(), x73Var);
        this.P = pbaVar;
        pbaVar.setHint(ki6.M0(2131745398, null));
        frameLayout.addView(pbaVar, nqh.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem != null) {
            SparseArray sparseArray = (SparseArray) gj7.w1(i).j0.x.f(storyItem.dialogId);
            bca bcaVar = sparseArray == null ? null : (bca) sparseArray.get(storyItem.id);
            dsc dscVar = storyItem.views;
            int i2 = dscVar == null ? 0 : dscVar.views_count;
            if (bcaVar != null) {
                if (bcaVar.a == i2) {
                    return;
                } else {
                    bcaVar.d();
                }
            }
            bca bcaVar2 = new bca(i, j, storyItem);
            bcaVar2.c();
            if (sparseArray == null) {
                xo6 xo6Var = gj7.w1(i).j0.x;
                long j2 = storyItem.dialogId;
                sparseArray = new SparseArray();
                xo6Var.k(j2, sparseArray);
            }
            sparseArray.put(storyItem.id, bcaVar2);
        }
    }

    public final void a() {
        if (this.I == null || this.y.M0() <= this.x.c.size() - 10) {
            return;
        }
        this.I.c();
    }

    public final boolean b(zrc zrcVar) {
        kgb kgbVar;
        aib aibVar;
        if (zrcVar == null) {
            return true;
        }
        int i = this.w;
        if (gj7.w1(i).S1().M(zrcVar) || gj7.w1(i).C0.indexOfKey(zrcVar.user_id) >= 0) {
            return false;
        }
        qzc b2 = gj7.w1(i).b2(Long.valueOf(zrcVar.user_id));
        ica icaVar = this.H;
        if (icaVar == null) {
            return true;
        }
        TL_stories.StoryItem storyItem = icaVar.a;
        if (storyItem != null) {
            if (storyItem.parsedPrivacy == null) {
                storyItem.parsedPrivacy = new aib(i, storyItem.privacy);
            }
            return this.H.a.parsedPrivacy.b(b2);
        }
        ceb cebVar = icaVar.b;
        if (cebVar == null || (kgbVar = cebVar.c) == null || (aibVar = kgbVar.E0) == null) {
            return true;
        }
        return aibVar.b(b2);
    }

    public final void c(bca bcaVar) {
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        yba ybaVar = this.x;
        int size = ybaVar.c.size();
        qba qbaVar = this.S;
        if (TextUtils.isEmpty(qbaVar.c) && !qbaVar.b) {
            h();
        }
        ybaVar.E();
        this.N.b(size - 1);
        a();
        if (this.K != null) {
            ArrayList arrayList = bcaVar.i;
            if (bcaVar != this.I || this.L >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.L; i < arrayList.size(); i++) {
                TL_stories.StoryReaction storyReaction = (TL_stories.StoryReaction) arrayList.get(i);
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction).story) != null) {
                    storyItem.dialogId = fj3.n(tL_storyReactionPublicRepost.peer_id);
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

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int U;
        int i3 = 0;
        if (i == yv7.E5) {
            if (this.H.b != null) {
                int i4 = this.w;
                nic x = gj7.w1(i4).j0.x(b6f.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        TL_stories.StoryItem storyItem = x.stories.get(i3);
                        String str = storyItem.attachPath;
                        if (str != null && str.equals(this.H.b.e)) {
                            ica icaVar = this.H;
                            icaVar.b = null;
                            icaVar.a = storyItem;
                            f(this.d0, icaVar);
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
        if (i != yv7.d3) {
            return;
        }
        while (true) {
            lba lbaVar = this.r;
            if (i3 >= lbaVar.getChildCount()) {
                return;
            }
            View childAt = lbaVar.getChildAt(i3);
            if ((childAt instanceof sb9) && (U = RecyclerView.U(childAt)) >= 0) {
                yba ybaVar = this.x;
                if (U < ybaVar.c.size()) {
                    ((sb9) childAt).a(true, b(((vba) ybaVar.c.get(U)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lba lbaVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            lbaVar = this.r;
            if (i2 >= lbaVar.getChildCount()) {
                break;
            }
            View childAt = lbaVar.getChildAt(i2);
            int V = RecyclerView.V(childAt);
            if (V < i || i == -1) {
                view = childAt;
                i = V;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : lbaVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            fca fcaVar = (fca) this;
            int intValue = ((Integer) fcaVar.getTag()).intValue();
            jca jcaVar = fcaVar.g0.e;
            dca dcaVar = jcaVar.h;
            if (intValue == jcaVar.I.getCurrentItem()) {
                dcaVar.setAlpha(Utilities.i(f / jcaVar.d, 1.0f, 0.0f));
                dcaVar.setTranslationY((-(jcaVar.d - f)) / 2.0f);
            }
        }
        this.b0.setBounds(-nm.M(6.0f), max, nm.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.b0.draw(canvas);
        if (this.c0) {
            this.c0 = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != lbaVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = lbaVar.getPaddingTop() / 2.0f;
                wq wqVar = this.d;
                if (translationY > paddingTop) {
                    wqVar.z((int) (-(lbaVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    wqVar.z((int) frameLayout.getTranslationY());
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
        canvas.clipRect(0, nm.M(this.e), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    public final void e() {
        bca bcaVar = this.I;
        if (bcaVar != null) {
            bcaVar.r.remove(this);
        }
        bca bcaVar2 = this.J;
        this.I = bcaVar2;
        if (bcaVar2 == null) {
            return;
        }
        ArrayList arrayList = bcaVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.I.e(this.S, this.a0, this.W);
        this.x.E();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, ica icaVar) {
        this.d0 = j;
        this.H = icaVar;
        h();
        g(false);
        if (icaVar == null || icaVar.a == null) {
            return;
        }
        xx7 n = xx7.n(this.w);
        int i = icaVar.a.id;
        if (j == n.getUserConfig().e()) {
            xx7.o0.b(new rx7(n, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        qba qbaVar = this.S;
        boolean z2 = qbaVar.b;
        uba ubaVar = this.T;
        if (z2 != ubaVar.s || !z) {
            ValueAnimator valueAnimator = ubaVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ubaVar.x.cancel();
            }
            ubaVar.s = z2;
            if (z) {
                ubaVar.e.set(ubaVar.n);
                ubaVar.f = ubaVar.c.getAlpha();
                ubaVar.h = ubaVar.d.getAlpha();
                ubaVar.r = 0.0f;
                ubaVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ubaVar.x = ofFloat;
                ofFloat.addUpdateListener(new k6a(ubaVar, (byte) 5));
                ubaVar.x.addListener(new kw8((Object) ubaVar, (byte) 22));
                ubaVar.x.setDuration(250L);
                ubaVar.x.setInterpolator(h63.f);
                ubaVar.x.start();
            } else {
                ubaVar.r = 1.0f;
                ubaVar.invalidate();
            }
        }
        boolean z3 = qbaVar.a;
        fj9 fj9Var = ubaVar.w;
        if (z3) {
            bca bcaVar = this.I;
            i = (bcaVar == null || !bcaVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        fj9Var.a(i, z);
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
        bca bcaVar;
        bca bcaVar2;
        bca bcaVar3;
        bca bcaVar4;
        dsc dscVar;
        bca bcaVar5;
        ArrayList arrayList;
        this.V = false;
        this.a0 = false;
        this.W = false;
        TL_stories.StoryItem storyItem = this.H.a;
        pba pbaVar = this.P;
        TextView textView = this.h;
        uba ubaVar = this.T;
        if (storyItem != null) {
            dsc dscVar2 = storyItem.views;
            if (dscVar2 != null) {
                int i = dscVar2.views_count;
                j = 0;
                this.V = i >= 15;
                int i2 = dscVar2.reactions_count;
                boolean z = y21.a;
                this.W = i2 >= 10;
                this.a0 = (storyItem.dialogId < 0 || i < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
            } else {
                j = 0;
            }
            int i3 = this.w;
            SparseArray sparseArray = (SparseArray) gj7.w1(i3).j0.x.f(storyItem.dialogId);
            bca bcaVar6 = sparseArray != null ? (bca) sparseArray.get(storyItem.id) : null;
            this.J = bcaVar6;
            dsc dscVar3 = storyItem.views;
            int i4 = dscVar3 == null ? 0 : dscVar3.views_count;
            qba qbaVar = this.S;
            if (bcaVar6 != null) {
                if (bcaVar6.f || bcaVar6.a == i4) {
                    bcaVar6.e(qbaVar, this.a0, this.W);
                    bcaVar = this.I;
                    if (bcaVar != null) {
                        bcaVar.r.remove(this);
                    }
                    bcaVar2 = this.J;
                    this.I = bcaVar2;
                    if (bcaVar2 != null && this.M) {
                        arrayList = bcaVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    bcaVar3 = this.I;
                    if (bcaVar3 != null || !bcaVar3.j || b6f.h(i3).p()) {
                        bcaVar4 = this.I;
                        if (!bcaVar4.e || bcaVar4.m || !bcaVar4.g.isEmpty() || !this.I.i.isEmpty() || !TextUtils.isEmpty(this.I.s.c)) {
                            dscVar = storyItem.views;
                            if (dscVar != null || dscVar.views_count == 0) {
                                this.V = false;
                                this.W = false;
                                this.a0 = false;
                                textView.setText(ki6.M0(this.I.f ? 2131745951 : 2131742983, null));
                                pbaVar.setVisibility(8);
                                ubaVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                ubaVar.setVisibility(0);
                                bca bcaVar7 = this.I;
                                if (bcaVar7.k) {
                                    textView.setText(ki6.M0(bcaVar7.f ? 2131745951 : 2131742983, null));
                                    this.V = false;
                                    this.W = false;
                                    this.a0 = false;
                                } else {
                                    if (bcaVar7.b() < 20 && this.I.b() < storyItem.views.views_count) {
                                        bcaVar5 = this.I;
                                        if (!bcaVar5.e && !bcaVar5.m) {
                                            this.V = false;
                                            this.W = false;
                                            this.a0 = false;
                                            textView.setText(ki6.M0(bcaVar5.f ? 2131745951 : 2131742983, null));
                                        }
                                    }
                                    bcaVar5 = this.I;
                                    this.V = !bcaVar5.f && storyItem.views.views_count >= 15;
                                    dsc dscVar4 = storyItem.views;
                                    int i5 = dscVar4.reactions_count;
                                    boolean z2 = y21.a;
                                    this.W = i5 >= 5;
                                    this.a0 = (storyItem.dialogId < j || dscVar4.views_count < 20 || storyItem.contacts || storyItem.close_friends || storyItem.selected_contacts) ? false : true;
                                    textView.setText(ki6.M0(bcaVar5.f ? 2131745951 : 2131742983, null));
                                }
                                pbaVar.setVisibility(this.V ? 0 : 8);
                                this.e = this.V ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.V = false;
                    this.W = false;
                    this.a0 = false;
                    textView.setText(ki6.M0(this.I.f ? 2131745951 : 2131742983, null));
                    pbaVar.setVisibility(8);
                    ubaVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    bcaVar6.d();
                }
            }
            bca bcaVar8 = new bca(i3, this.d0, storyItem);
            this.J = bcaVar8;
            bcaVar8.e(qbaVar, this.a0, this.W);
            this.J.c();
            if (sparseArray != null) {
                sparseArray.put(storyItem.id, this.J);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(storyItem.id, this.J);
                gj7.w1(i3).j0.x.k(storyItem.dialogId, sparseArray2);
            }
            bcaVar = this.I;
            if (bcaVar != null) {
            }
            bcaVar2 = this.J;
            this.I = bcaVar2;
            if (bcaVar2 != null) {
                arrayList = bcaVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            bcaVar3 = this.I;
            if (bcaVar3 != null) {
            }
            bcaVar4 = this.I;
            if (!bcaVar4.e) {
            }
            dscVar = storyItem.views;
            if (dscVar != null) {
            }
            this.V = false;
            this.W = false;
            this.a0 = false;
            textView.setText(ki6.M0(this.I.f ? 2131745951 : 2131742983, null));
            pbaVar.setVisibility(8);
            ubaVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(ki6.M0(2131743249, null));
            pbaVar.setVisibility(8);
            ubaVar.setVisibility(8);
        }
        ubaVar.a.setVisibility(this.W ? 0 : 8);
        ubaVar.c.setVisibility(this.a0 ? 0 : 8);
        ubaVar.d.setVisibility(this.a0 ? 0 : 8);
        if (this.a0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = nm.M(this.e - 8);
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).topMargin = nm.M(this.e - 17);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        bca bcaVar = this.I;
        if (bcaVar != null) {
            ArrayList arrayList = bcaVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.I.p.clear();
        }
        this.x.E();
        int i = this.w;
        yv7.f(i).b(this, yv7.E5);
        yv7.f(i).b(this, yv7.d3);
        setTag(R.id.bulletin_delegate_tag, new tz(this, (byte) 20));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.M = false;
        bca bcaVar = this.I;
        if (bcaVar != null) {
            bcaVar.r.remove(this);
        }
        int i = this.w;
        yv7.f(i).n(this, yv7.E5);
        yv7.f(i).n(this, yv7.d3);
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
        lba lbaVar = this.r;
        if (f != lbaVar.getPaddingBottom()) {
            lbaVar.setPadding(0, (int) f, 0, 0);
            lbaVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.b0 = drawable;
    }

    @Override // tie
    public final void updateColors() {
        try {
            int u0 = aje.u0(aje.b5, this.s);
            View view = this.a;
            if (view == null || u0 == this.e0) {
                return;
            }
            this.e0 = u0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
