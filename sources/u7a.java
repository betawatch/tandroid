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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class u7a extends FrameLayout implements tue, ss7 {
    public static final /* synthetic */ int f0 = 0;
    public a8a H;
    public t7a I;
    public t7a J;
    public n8b K;
    public int L;
    public boolean M;
    public final wa9 N;
    public final efb O;
    public final i7a P;
    public final j7a Q;
    public final pk9 R;
    public final j7a S;
    public final n7a T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final View a;
    public boolean a0;
    public final View b;
    public Drawable b0;
    public final FrameLayout c;
    public boolean c0;
    public final yq d;
    public long d0;
    public byte e;
    public int e0;
    public m7a f;
    public final TextView h;
    public int n;
    public final f7a r;
    public final j63 s;
    public final int w;
    public final st x;
    public final jg4 y;

    public u7a(efb efbVar, Context context, j7a j7aVar, pk9 pk9Var) {
        super(context);
        this.e = (byte) 96;
        this.S = new j7a();
        this.Q = j7aVar;
        this.R = pk9Var;
        j63 j63Var = efbVar.H;
        this.s = j63Var;
        this.O = efbVar;
        this.w = efbVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        bwe.X(textView, ave.d5, j63Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setPadding(pm.M(21.0f), pm.M(6.0f), pm.M(21.0f), pm.M(8.0f));
        n7a n7aVar = new n7a(this, getContext());
        this.T = n7aVar;
        f7a f7aVar = new f7a(this, context, j63Var);
        this.r = f7aVar;
        f7aVar.setClipToPadding(false);
        this.N = new wa9(f7aVar, true);
        jg4 jg4Var = new jg4(0, f7aVar);
        this.y = jg4Var;
        f7aVar.setLayoutManager(jg4Var);
        f7aVar.setNestedScrollingEnabled(true);
        st stVar = new st(this);
        this.x = stVar;
        f7aVar.setAdapter(stVar);
        addView(f7aVar);
        this.d = new yq((rb9) f7aVar, (byte) 14);
        f7aVar.setOnScrollListener(new q87(this, (byte) 27));
        f7aVar.setOnItemClickListener(new k0(this, efbVar, (byte) 21));
        f7aVar.setOnItemLongClickListener(new xc9(this, efbVar, false, (byte) 6));
        stVar.j0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = ave.b5;
        int u0 = ave.u0(i, j63Var);
        this.e0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, g2i.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        bwe.h(i, j63Var, view2);
        frameLayout.addView(view2, g2i.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(n7aVar);
        frameLayout.addView(textView);
        i7a i7aVar = new i7a(this, getContext(), j63Var);
        this.P = i7aVar;
        i7aVar.setHint(rf6.M0(2131745365, null));
        frameLayout.addView(i7aVar, g2i.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, e0d e0dVar) {
        if (e0dVar != null) {
            SparseArray sparseArray = (SparseArray) gg7.w1(i).j0.x.f(e0dVar.dialogId);
            t7a t7aVar = sparseArray == null ? null : (t7a) sparseArray.get(e0dVar.id);
            x0d x0dVar = e0dVar.views;
            int i2 = x0dVar == null ? 0 : x0dVar.views_count;
            if (t7aVar != null) {
                if (t7aVar.a == i2) {
                    return;
                } else {
                    t7aVar.d();
                }
            }
            t7a t7aVar2 = new t7a(i, j, e0dVar);
            t7aVar2.c();
            if (sparseArray == null) {
                bm6 bm6Var = gg7.w1(i).j0.x;
                long j2 = e0dVar.dialogId;
                sparseArray = new SparseArray();
                bm6Var.k(j2, sparseArray);
            }
            sparseArray.put(e0dVar.id, t7aVar2);
        }
    }

    public final void a() {
        if (this.I == null || this.y.M0() <= ((ArrayList) this.x.d).size() - 10) {
            return;
        }
        this.I.c();
    }

    public final boolean b(s0d s0dVar) {
        bbb bbbVar;
        rcb rcbVar;
        if (s0dVar == null) {
            return true;
        }
        int i = this.w;
        if (gg7.w1(i).S1().M(s0dVar) || gg7.w1(i).C0.indexOfKey(s0dVar.user_id) >= 0) {
            return false;
        }
        s8d b2 = gg7.w1(i).b2(Long.valueOf(s0dVar.user_id));
        a8a a8aVar = this.H;
        if (a8aVar == null) {
            return true;
        }
        e0d e0dVar = a8aVar.a;
        if (e0dVar != null) {
            if (e0dVar.parsedPrivacy == null) {
                e0dVar.parsedPrivacy = new rcb(i, e0dVar.privacy);
            }
            return this.H.a.parsedPrivacy.b(b2);
        }
        s8b s8bVar = a8aVar.b;
        if (s8bVar == null || (bbbVar = s8bVar.c) == null || (rcbVar = bbbVar.E0) == null) {
            return true;
        }
        return rcbVar.b(b2);
    }

    public final void c(t7a t7aVar) {
        r0d r0dVar;
        e0d e0dVar;
        st stVar = this.x;
        int size = ((ArrayList) stVar.d).size();
        j7a j7aVar = this.S;
        if (TextUtils.isEmpty(j7aVar.c) && !j7aVar.b) {
            h();
        }
        stVar.j0();
        this.N.b(size - 1);
        a();
        if (this.K != null) {
            ArrayList arrayList = t7aVar.i;
            if (t7aVar != this.I || this.L >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.L; i < arrayList.size(); i++) {
                o0d o0dVar = (o0d) arrayList.get(i);
                if ((o0dVar instanceof r0d) && (e0dVar = (r0dVar = (r0d) o0dVar).story) != null) {
                    e0dVar.dialogId = nth.n(r0dVar.peer_id);
                    arrayList2.add(e0dVar);
                }
            }
            this.L = arrayList.size();
            if (arrayList2.isEmpty()) {
                return;
            }
            this.K.F(arrayList2);
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int U;
        int i3 = 0;
        if (i == ws7.E5) {
            if (this.H.b != null) {
                int i4 = this.w;
                qnc x = gg7.w1(i4).j0.x(zhf.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        e0d e0dVar = x.stories.get(i3);
                        String str = e0dVar.attachPath;
                        if (str != null && str.equals(this.H.b.e)) {
                            a8a a8aVar = this.H;
                            a8aVar.b = null;
                            a8aVar.a = e0dVar;
                            f(this.d0, a8aVar);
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
        if (i != ws7.d3) {
            return;
        }
        while (true) {
            f7a f7aVar = this.r;
            if (i3 >= f7aVar.getChildCount()) {
                return;
            }
            View childAt = f7aVar.getChildAt(i3);
            if ((childAt instanceof d89) && (U = RecyclerView.U(childAt)) >= 0) {
                st stVar = this.x;
                if (U < ((ArrayList) stVar.d).size()) {
                    ((d89) childAt).a(true, b(((o7a) ((ArrayList) stVar.d).get(U)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        f7a f7aVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            f7aVar = this.r;
            if (i2 >= f7aVar.getChildCount()) {
                break;
            }
            View childAt = f7aVar.getChildAt(i2);
            int V = RecyclerView.V(childAt);
            if (V < i || i == -1) {
                view = childAt;
                i = V;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : f7aVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            x7a x7aVar = (x7a) this;
            int intValue = ((Integer) x7aVar.getTag()).intValue();
            b8a b8aVar = x7aVar.g0.e;
            v7a v7aVar = b8aVar.h;
            if (intValue == b8aVar.I.getCurrentItem()) {
                v7aVar.setAlpha(Utilities.i(f / b8aVar.d, 1.0f, 0.0f));
                v7aVar.setTranslationY((-(b8aVar.d - f)) / 2.0f);
            }
        }
        this.b0.setBounds(-pm.M(6.0f), max, pm.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.b0.draw(canvas);
        if (this.c0) {
            this.c0 = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != f7aVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = f7aVar.getPaddingTop() / 2.0f;
                yq yqVar = this.d;
                if (translationY > paddingTop) {
                    yqVar.B((int) (-(f7aVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    yqVar.B((int) frameLayout.getTranslationY());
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
        canvas.clipRect(0, pm.M(this.e), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    public final void e() {
        t7a t7aVar = this.I;
        if (t7aVar != null) {
            t7aVar.r.remove(this);
        }
        t7a t7aVar2 = this.J;
        this.I = t7aVar2;
        if (t7aVar2 == null) {
            return;
        }
        ArrayList arrayList = t7aVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.I.e(this.S, this.a0, this.W);
        this.x.j0();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, a8a a8aVar) {
        this.d0 = j;
        this.H = a8aVar;
        h();
        g(false);
        if (a8aVar == null || a8aVar.a == null) {
            return;
        }
        vu7 o = vu7.o(this.w);
        int i = a8aVar.a.id;
        if (j == o.getUserConfig().e()) {
            vu7.o0.b(new pu7(o, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        j7a j7aVar = this.S;
        boolean z2 = j7aVar.b;
        n7a n7aVar = this.T;
        if (z2 != n7aVar.s || !z) {
            ValueAnimator valueAnimator = n7aVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                n7aVar.x.cancel();
            }
            n7aVar.s = z2;
            if (z) {
                n7aVar.e.set(n7aVar.n);
                n7aVar.f = n7aVar.c.getAlpha();
                n7aVar.h = n7aVar.d.getAlpha();
                n7aVar.r = 0.0f;
                n7aVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                n7aVar.x = ofFloat;
                ofFloat.addUpdateListener(new f2a(n7aVar, (byte) 5));
                n7aVar.x.addListener(new bt8((Object) n7aVar, (byte) 22));
                n7aVar.x.setDuration(250L);
                n7aVar.x.setInterpolator(t43.f);
                n7aVar.x.start();
            } else {
                n7aVar.r = 1.0f;
                n7aVar.invalidate();
            }
        }
        boolean z3 = j7aVar.a;
        mf9 mf9Var = n7aVar.w;
        if (z3) {
            t7a t7aVar = this.I;
            i = (t7aVar == null || !t7aVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        mf9Var.a(i, z);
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
        t7a t7aVar;
        t7a t7aVar2;
        t7a t7aVar3;
        t7a t7aVar4;
        x0d x0dVar;
        t7a t7aVar5;
        ArrayList arrayList;
        this.V = false;
        this.a0 = false;
        this.W = false;
        e0d e0dVar = this.H.a;
        i7a i7aVar = this.P;
        TextView textView = this.h;
        n7a n7aVar = this.T;
        if (e0dVar != null) {
            x0d x0dVar2 = e0dVar.views;
            if (x0dVar2 != null) {
                int i = x0dVar2.views_count;
                j = 0;
                this.V = i >= 15;
                int i2 = x0dVar2.reactions_count;
                boolean z = n21.a;
                this.W = i2 >= 10;
                this.a0 = (e0dVar.dialogId < 0 || i < 20 || e0dVar.contacts || e0dVar.close_friends || e0dVar.selected_contacts) ? false : true;
            } else {
                j = 0;
            }
            int i3 = this.w;
            SparseArray sparseArray = (SparseArray) gg7.w1(i3).j0.x.f(e0dVar.dialogId);
            t7a t7aVar6 = sparseArray != null ? (t7a) sparseArray.get(e0dVar.id) : null;
            this.J = t7aVar6;
            x0d x0dVar3 = e0dVar.views;
            int i4 = x0dVar3 == null ? 0 : x0dVar3.views_count;
            j7a j7aVar = this.S;
            if (t7aVar6 != null) {
                if (t7aVar6.f || t7aVar6.a == i4) {
                    t7aVar6.e(j7aVar, this.a0, this.W);
                    t7aVar = this.I;
                    if (t7aVar != null) {
                        t7aVar.r.remove(this);
                    }
                    t7aVar2 = this.J;
                    this.I = t7aVar2;
                    if (t7aVar2 != null && this.M) {
                        arrayList = t7aVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    t7aVar3 = this.I;
                    if (t7aVar3 != null || !t7aVar3.j || zhf.h(i3).p()) {
                        t7aVar4 = this.I;
                        if (!t7aVar4.e || t7aVar4.m || !t7aVar4.g.isEmpty() || !this.I.i.isEmpty() || !TextUtils.isEmpty(this.I.s.c)) {
                            x0dVar = e0dVar.views;
                            if (x0dVar != null || x0dVar.views_count == 0) {
                                this.V = false;
                                this.W = false;
                                this.a0 = false;
                                textView.setText(rf6.M0(this.I.f ? 2131745918 : 2131742946, null));
                                i7aVar.setVisibility(8);
                                n7aVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                n7aVar.setVisibility(0);
                                t7a t7aVar7 = this.I;
                                if (t7aVar7.k) {
                                    textView.setText(rf6.M0(t7aVar7.f ? 2131745918 : 2131742946, null));
                                    this.V = false;
                                    this.W = false;
                                    this.a0 = false;
                                } else {
                                    if (t7aVar7.b() < 20 && this.I.b() < e0dVar.views.views_count) {
                                        t7aVar5 = this.I;
                                        if (!t7aVar5.e && !t7aVar5.m) {
                                            this.V = false;
                                            this.W = false;
                                            this.a0 = false;
                                            textView.setText(rf6.M0(t7aVar5.f ? 2131745918 : 2131742946, null));
                                        }
                                    }
                                    t7aVar5 = this.I;
                                    this.V = !t7aVar5.f && e0dVar.views.views_count >= 15;
                                    x0d x0dVar4 = e0dVar.views;
                                    int i5 = x0dVar4.reactions_count;
                                    boolean z2 = n21.a;
                                    this.W = i5 >= 5;
                                    this.a0 = (e0dVar.dialogId < j || x0dVar4.views_count < 20 || e0dVar.contacts || e0dVar.close_friends || e0dVar.selected_contacts) ? false : true;
                                    textView.setText(rf6.M0(t7aVar5.f ? 2131745918 : 2131742946, null));
                                }
                                i7aVar.setVisibility(this.V ? 0 : 8);
                                this.e = this.V ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.V = false;
                    this.W = false;
                    this.a0 = false;
                    textView.setText(rf6.M0(this.I.f ? 2131745918 : 2131742946, null));
                    i7aVar.setVisibility(8);
                    n7aVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    t7aVar6.d();
                }
            }
            t7a t7aVar8 = new t7a(i3, this.d0, e0dVar);
            this.J = t7aVar8;
            t7aVar8.e(j7aVar, this.a0, this.W);
            this.J.c();
            if (sparseArray != null) {
                sparseArray.put(e0dVar.id, this.J);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(e0dVar.id, this.J);
                gg7.w1(i3).j0.x.k(e0dVar.dialogId, sparseArray2);
            }
            t7aVar = this.I;
            if (t7aVar != null) {
            }
            t7aVar2 = this.J;
            this.I = t7aVar2;
            if (t7aVar2 != null) {
                arrayList = t7aVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            t7aVar3 = this.I;
            if (t7aVar3 != null) {
            }
            t7aVar4 = this.I;
            if (!t7aVar4.e) {
            }
            x0dVar = e0dVar.views;
            if (x0dVar != null) {
            }
            this.V = false;
            this.W = false;
            this.a0 = false;
            textView.setText(rf6.M0(this.I.f ? 2131745918 : 2131742946, null));
            i7aVar.setVisibility(8);
            n7aVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(rf6.M0(2131743213, null));
            i7aVar.setVisibility(8);
            n7aVar.setVisibility(8);
        }
        n7aVar.a.setVisibility(this.W ? 0 : 8);
        n7aVar.c.setVisibility(this.a0 ? 0 : 8);
        n7aVar.d.setVisibility(this.a0 ? 0 : 8);
        if (this.a0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = pm.M(this.e - 8);
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).topMargin = pm.M(this.e - 17);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        t7a t7aVar = this.I;
        if (t7aVar != null) {
            ArrayList arrayList = t7aVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.I.p.clear();
        }
        this.x.j0();
        int i = this.w;
        ws7.f(i).b(this, ws7.E5);
        ws7.f(i).b(this, ws7.d3);
        setTag(R.id.bulletin_delegate_tag, new pz(this, (byte) 20));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.M = false;
        t7a t7aVar = this.I;
        if (t7aVar != null) {
            t7aVar.r.remove(this);
        }
        int i = this.w;
        ws7.f(i).n(this, ws7.E5);
        ws7.f(i).n(this, ws7.d3);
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
        f7a f7aVar = this.r;
        if (f != f7aVar.getPaddingBottom()) {
            f7aVar.setPadding(0, (int) f, 0, 0);
            f7aVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.b0 = drawable;
    }

    @Override // tue
    public final void updateColors() {
        try {
            int u0 = ave.u0(ave.b5, this.s);
            View view = this.a;
            if (view == null || u0 == this.e0) {
                return;
            }
            this.e0 = u0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
