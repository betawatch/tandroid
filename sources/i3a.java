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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class i3a extends FrameLayout implements xue, fq7 {
    public static final /* synthetic */ int f0 = 0;
    public o3a H;
    public h3a I;
    public h3a J;
    public i3b K;
    public int L;
    public boolean M;
    public final f79 N;
    public final v9b O;
    public final w2a P;
    public final x2a Q;
    public final tg9 R;
    public final x2a S;
    public final b3a T;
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
    public a3a f;
    public final TextView h;
    public int n;
    public final t2a r;
    public final e53 s;
    public final int w;
    public final st x;
    public final qe4 y;

    public i3a(v9b v9bVar, Context context, x2a x2aVar, tg9 tg9Var) {
        super(context);
        this.e = (byte) 96;
        this.S = new x2a();
        this.Q = x2aVar;
        this.R = tg9Var;
        e53 e53Var = v9bVar.H;
        this.s = e53Var;
        this.O = v9bVar;
        this.w = v9bVar.h;
        TextView textView = new TextView(context);
        this.h = textView;
        fwe.X(textView, eve.d5, e53Var);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setPadding(pm.M(21.0f), pm.M(6.0f), pm.M(21.0f), pm.M(8.0f));
        b3a b3aVar = new b3a(this, getContext());
        this.T = b3aVar;
        t2a t2aVar = new t2a(this, context, e53Var);
        this.r = t2aVar;
        t2aVar.setClipToPadding(false);
        this.N = new f79(t2aVar, true);
        qe4 qe4Var = new qe4(0, t2aVar);
        this.y = qe4Var;
        t2aVar.setLayoutManager(qe4Var);
        t2aVar.setNestedScrollingEnabled(true);
        st stVar = new st(this);
        this.x = stVar;
        t2aVar.setAdapter(stVar);
        addView(t2aVar);
        this.d = new yq((a89) t2aVar, (byte) 14);
        t2aVar.setOnScrollListener(new d67(this, (byte) 27));
        t2aVar.setOnItemClickListener(new k0(this, v9bVar, (byte) 21));
        t2aVar.setOnItemLongClickListener(new lq8(this, v9bVar, false, (byte) 8));
        stVar.h0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        View view = new View(getContext());
        this.a = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = eve.b5;
        int u0 = eve.u0(i, e53Var);
        this.e0 = u0;
        view.setBackground(new GradientDrawable(orientation, new int[]{u0, 0}));
        frameLayout.addView(view, f2i.d(-1, 8.0f, 0, 0.0f, this.e - 8, 0.0f, 0.0f));
        View view2 = new View(getContext());
        this.b = view2;
        fwe.h(i, e53Var, view2);
        frameLayout.addView(view2, f2i.d(-1, 10.0f, 0, 0.0f, this.e - 17, 0.0f, 0.0f));
        frameLayout.addView(b3aVar);
        frameLayout.addView(textView);
        w2a w2aVar = new w2a(this, getContext(), e53Var);
        this.P = w2aVar;
        w2aVar.setHint(md6.M0(2131745365, null));
        frameLayout.addView(w2aVar, f2i.d(-1, -1.0f, 51, 0.0f, 36.0f, 0.0f, 0.0f));
        addView(frameLayout);
    }

    public static void d(int i, long j, i0d i0dVar) {
        if (i0dVar != null) {
            SparseArray sparseArray = (SparseArray) rd7.w1(i).j0.x.f(i0dVar.dialogId);
            h3a h3aVar = sparseArray == null ? null : (h3a) sparseArray.get(i0dVar.id);
            c1d c1dVar = i0dVar.views;
            int i2 = c1dVar == null ? 0 : c1dVar.views_count;
            if (h3aVar != null) {
                if (h3aVar.a == i2) {
                    return;
                } else {
                    h3aVar.d();
                }
            }
            h3a h3aVar2 = new h3a(i, j, i0dVar);
            h3aVar2.c();
            if (sparseArray == null) {
                xj6 xj6Var = rd7.w1(i).j0.x;
                long j2 = i0dVar.dialogId;
                sparseArray = new SparseArray();
                xj6Var.k(j2, sparseArray);
            }
            sparseArray.put(i0dVar.id, h3aVar2);
        }
    }

    public final void a() {
        if (this.I == null || this.y.M0() <= ((ArrayList) this.x.d).size() - 10) {
            return;
        }
        this.I.c();
    }

    public final boolean b(x0d x0dVar) {
        s5b s5bVar;
        h7b h7bVar;
        if (x0dVar == null) {
            return true;
        }
        int i = this.w;
        if (rd7.w1(i).S1().M(x0dVar) || rd7.w1(i).C0.indexOfKey(x0dVar.user_id) >= 0) {
            return false;
        }
        w8d b2 = rd7.w1(i).b2(Long.valueOf(x0dVar.user_id));
        o3a o3aVar = this.H;
        if (o3aVar == null) {
            return true;
        }
        i0d i0dVar = o3aVar.a;
        if (i0dVar != null) {
            if (i0dVar.parsedPrivacy == null) {
                i0dVar.parsedPrivacy = new h7b(i, i0dVar.privacy);
            }
            return this.H.a.parsedPrivacy.b(b2);
        }
        n3b n3bVar = o3aVar.b;
        if (n3bVar == null || (s5bVar = n3bVar.c) == null || (h7bVar = s5bVar.E0) == null) {
            return true;
        }
        return h7bVar.b(b2);
    }

    public final void c(h3a h3aVar) {
        w0d w0dVar;
        i0d i0dVar;
        st stVar = this.x;
        int size = ((ArrayList) stVar.d).size();
        x2a x2aVar = this.S;
        if (TextUtils.isEmpty(x2aVar.c) && !x2aVar.b) {
            h();
        }
        stVar.h0();
        this.N.b(size - 1);
        a();
        if (this.K != null) {
            ArrayList arrayList = h3aVar.i;
            if (h3aVar != this.I || this.L >= arrayList.size()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = this.L; i < arrayList.size(); i++) {
                t0d t0dVar = (t0d) arrayList.get(i);
                if ((t0dVar instanceof w0d) && (i0dVar = (w0dVar = (w0d) t0dVar).story) != null) {
                    i0dVar.dialogId = pth.n(w0dVar.peer_id);
                    arrayList2.add(i0dVar);
                }
            }
            this.L = arrayList.size();
            if (arrayList2.isEmpty()) {
                return;
            }
            this.K.F(arrayList2);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int U;
        int i3 = 0;
        if (i == jq7.E5) {
            if (this.H.b != null) {
                int i4 = this.w;
                nmc x = rd7.w1(i4).j0.x(yhf.h(i4).n);
                if (x != null) {
                    while (i3 < x.stories.size()) {
                        i0d i0dVar = x.stories.get(i3);
                        String str = i0dVar.attachPath;
                        if (str != null && str.equals(this.H.b.e)) {
                            o3a o3aVar = this.H;
                            o3aVar.b = null;
                            o3aVar.a = i0dVar;
                            f(this.d0, o3aVar);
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
        if (i != jq7.d3) {
            return;
        }
        while (true) {
            t2a t2aVar = this.r;
            if (i3 >= t2aVar.getChildCount()) {
                return;
            }
            View childAt = t2aVar.getChildAt(i3);
            if ((childAt instanceof p49) && (U = RecyclerView.U(childAt)) >= 0) {
                st stVar = this.x;
                if (U < ((ArrayList) stVar.d).size()) {
                    ((p49) childAt).a(true, b(((c3a) ((ArrayList) stVar.d).get(U)).b) ? 1.0f : 0.5f);
                }
            }
            i3++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        t2a t2aVar;
        View view = null;
        int i = -1;
        int i2 = 0;
        while (true) {
            t2aVar = this.r;
            if (i2 >= t2aVar.getChildCount()) {
                break;
            }
            View childAt = t2aVar.getChildAt(i2);
            int V = RecyclerView.V(childAt);
            if (V < i || i == -1) {
                view = childAt;
                i = V;
            }
            i2++;
        }
        int max = i == 0 ? (int) Math.max(0.0f, view.getY()) : i > 0 ? 0 : t2aVar.getPaddingTop();
        FrameLayout frameLayout = this.c;
        float f = max;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            l3a l3aVar = (l3a) this;
            int intValue = ((Integer) l3aVar.getTag()).intValue();
            p3a p3aVar = l3aVar.g0.e;
            j3a j3aVar = p3aVar.h;
            if (intValue == p3aVar.I.getCurrentItem()) {
                j3aVar.setAlpha(Utilities.i(f / p3aVar.d, 1.0f, 0.0f));
                j3aVar.setTranslationY((-(p3aVar.d - f)) / 2.0f);
            }
        }
        this.b0.setBounds(-pm.M(6.0f), max, pm.M(6.0f) + getMeasuredWidth(), getMeasuredHeight());
        this.b0.draw(canvas);
        if (this.c0) {
            this.c0 = false;
            if (frameLayout.getTranslationY() != 0.0f && frameLayout.getTranslationY() != t2aVar.getPaddingTop()) {
                float translationY = frameLayout.getTranslationY();
                float paddingTop = t2aVar.getPaddingTop() / 2.0f;
                yq yqVar = this.d;
                if (translationY > paddingTop) {
                    yqVar.R((int) (-(t2aVar.getPaddingTop() - frameLayout.getTranslationY())));
                } else {
                    yqVar.R((int) frameLayout.getTranslationY());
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
        h3a h3aVar = this.I;
        if (h3aVar != null) {
            h3aVar.r.remove(this);
        }
        h3a h3aVar2 = this.J;
        this.I = h3aVar2;
        if (h3aVar2 == null) {
            return;
        }
        ArrayList arrayList = h3aVar2.r;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.I.e(this.S, this.a0, this.W);
        this.x.h0();
        this.y.g1(0, (int) (getTopOffset() - this.r.getPaddingTop()));
    }

    public final void f(long j, o3a o3aVar) {
        this.d0 = j;
        this.H = o3aVar;
        h();
        g(false);
        if (o3aVar == null || o3aVar.a == null) {
            return;
        }
        is7 o = is7.o(this.w);
        int i = o3aVar.a.id;
        if (j == o.getUserConfig().e()) {
            is7.o0.b(new cs7(o, i, (byte) 5));
        }
    }

    public final void g(boolean z) {
        int i;
        x2a x2aVar = this.S;
        boolean z2 = x2aVar.b;
        b3a b3aVar = this.T;
        if (z2 != b3aVar.s || !z) {
            ValueAnimator valueAnimator = b3aVar.x;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                b3aVar.x.cancel();
            }
            b3aVar.s = z2;
            if (z) {
                b3aVar.e.set(b3aVar.n);
                b3aVar.f = b3aVar.c.getAlpha();
                b3aVar.h = b3aVar.d.getAlpha();
                b3aVar.r = 0.0f;
                b3aVar.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                b3aVar.x = ofFloat;
                ofFloat.addUpdateListener(new vx9(b3aVar, (byte) 5));
                b3aVar.x.addListener(new yp8((Object) b3aVar, (byte) 22));
                b3aVar.x.setDuration(250L);
                b3aVar.x.setInterpolator(q33.f);
                b3aVar.x.start();
            } else {
                b3aVar.r = 1.0f;
                b3aVar.invalidate();
            }
        }
        boolean z3 = x2aVar.a;
        tb9 tb9Var = b3aVar.w;
        if (z3) {
            h3a h3aVar = this.I;
            i = (h3aVar == null || !h3aVar.f) ? R.drawable.menu_views_reactions3 : R.drawable.menu_views_reposts3;
        } else {
            i = R.drawable.menu_views_recent3;
        }
        tb9Var.a(i, z);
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
        h3a h3aVar;
        h3a h3aVar2;
        h3a h3aVar3;
        h3a h3aVar4;
        c1d c1dVar;
        h3a h3aVar5;
        ArrayList arrayList;
        this.V = false;
        this.a0 = false;
        this.W = false;
        i0d i0dVar = this.H.a;
        w2a w2aVar = this.P;
        TextView textView = this.h;
        b3a b3aVar = this.T;
        if (i0dVar != null) {
            c1d c1dVar2 = i0dVar.views;
            if (c1dVar2 != null) {
                int i = c1dVar2.views_count;
                j = 0;
                this.V = i >= 15;
                int i2 = c1dVar2.reactions_count;
                boolean z = i21.a;
                this.W = i2 >= 10;
                this.a0 = (i0dVar.dialogId < 0 || i < 20 || i0dVar.contacts || i0dVar.close_friends || i0dVar.selected_contacts) ? false : true;
            } else {
                j = 0;
            }
            int i3 = this.w;
            SparseArray sparseArray = (SparseArray) rd7.w1(i3).j0.x.f(i0dVar.dialogId);
            h3a h3aVar6 = sparseArray != null ? (h3a) sparseArray.get(i0dVar.id) : null;
            this.J = h3aVar6;
            c1d c1dVar3 = i0dVar.views;
            int i4 = c1dVar3 == null ? 0 : c1dVar3.views_count;
            x2a x2aVar = this.S;
            if (h3aVar6 != null) {
                if (h3aVar6.f || h3aVar6.a == i4) {
                    h3aVar6.e(x2aVar, this.a0, this.W);
                    h3aVar = this.I;
                    if (h3aVar != null) {
                        h3aVar.r.remove(this);
                    }
                    h3aVar2 = this.J;
                    this.I = h3aVar2;
                    if (h3aVar2 != null && this.M) {
                        arrayList = h3aVar2.r;
                        if (!arrayList.contains(this)) {
                            arrayList.add(this);
                        }
                    }
                    h3aVar3 = this.I;
                    if (h3aVar3 != null || !h3aVar3.j || yhf.h(i3).p()) {
                        h3aVar4 = this.I;
                        if (!h3aVar4.e || h3aVar4.m || !h3aVar4.g.isEmpty() || !this.I.i.isEmpty() || !TextUtils.isEmpty(this.I.s.c)) {
                            c1dVar = i0dVar.views;
                            if (c1dVar != null || c1dVar.views_count == 0) {
                                this.V = false;
                                this.W = false;
                                this.a0 = false;
                                textView.setText(md6.M0(this.I.f ? 2131745918 : 2131742884, null));
                                w2aVar.setVisibility(8);
                                b3aVar.setVisibility(8);
                                this.e = (byte) 46;
                            } else {
                                b3aVar.setVisibility(0);
                                h3a h3aVar7 = this.I;
                                if (h3aVar7.k) {
                                    textView.setText(md6.M0(h3aVar7.f ? 2131745918 : 2131742884, null));
                                    this.V = false;
                                    this.W = false;
                                    this.a0 = false;
                                } else {
                                    if (h3aVar7.b() < 20 && this.I.b() < i0dVar.views.views_count) {
                                        h3aVar5 = this.I;
                                        if (!h3aVar5.e && !h3aVar5.m) {
                                            this.V = false;
                                            this.W = false;
                                            this.a0 = false;
                                            textView.setText(md6.M0(h3aVar5.f ? 2131745918 : 2131742884, null));
                                        }
                                    }
                                    h3aVar5 = this.I;
                                    this.V = !h3aVar5.f && i0dVar.views.views_count >= 15;
                                    c1d c1dVar4 = i0dVar.views;
                                    int i5 = c1dVar4.reactions_count;
                                    boolean z2 = i21.a;
                                    this.W = i5 >= 5;
                                    this.a0 = (i0dVar.dialogId < j || c1dVar4.views_count < 20 || i0dVar.contacts || i0dVar.close_friends || i0dVar.selected_contacts) ? false : true;
                                    textView.setText(md6.M0(h3aVar5.f ? 2131745918 : 2131742884, null));
                                }
                                w2aVar.setVisibility(this.V ? 0 : 8);
                                this.e = this.V ? (byte) 96 : (byte) 46;
                            }
                        }
                    }
                    this.V = false;
                    this.W = false;
                    this.a0 = false;
                    textView.setText(md6.M0(this.I.f ? 2131745918 : 2131742884, null));
                    w2aVar.setVisibility(8);
                    b3aVar.setVisibility(8);
                    this.e = (byte) 46;
                } else {
                    h3aVar6.d();
                }
            }
            h3a h3aVar8 = new h3a(i3, this.d0, i0dVar);
            this.J = h3aVar8;
            h3aVar8.e(x2aVar, this.a0, this.W);
            this.J.c();
            if (sparseArray != null) {
                sparseArray.put(i0dVar.id, this.J);
            } else {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(i0dVar.id, this.J);
                rd7.w1(i3).j0.x.k(i0dVar.dialogId, sparseArray2);
            }
            h3aVar = this.I;
            if (h3aVar != null) {
            }
            h3aVar2 = this.J;
            this.I = h3aVar2;
            if (h3aVar2 != null) {
                arrayList = h3aVar2.r;
                if (!arrayList.contains(this)) {
                }
            }
            h3aVar3 = this.I;
            if (h3aVar3 != null) {
            }
            h3aVar4 = this.I;
            if (!h3aVar4.e) {
            }
            c1dVar = i0dVar.views;
            if (c1dVar != null) {
            }
            this.V = false;
            this.W = false;
            this.a0 = false;
            textView.setText(md6.M0(this.I.f ? 2131745918 : 2131742884, null));
            w2aVar.setVisibility(8);
            b3aVar.setVisibility(8);
            this.e = (byte) 46;
        } else {
            this.e = (byte) 46;
            textView.setText(md6.M0(2131743151, null));
            w2aVar.setVisibility(8);
            b3aVar.setVisibility(8);
        }
        b3aVar.a.setVisibility(this.W ? 0 : 8);
        b3aVar.c.setVisibility(this.a0 ? 0 : 8);
        b3aVar.d.setVisibility(this.a0 ? 0 : 8);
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
        h3a h3aVar = this.I;
        if (h3aVar != null) {
            ArrayList arrayList = h3aVar.r;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            this.I.p.clear();
        }
        this.x.h0();
        int i = this.w;
        jq7.f(i).b(this, jq7.E5);
        jq7.f(i).b(this, jq7.d3);
        setTag(R.id.bulletin_delegate_tag, new oz(this, (byte) 20));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.M = false;
        h3a h3aVar = this.I;
        if (h3aVar != null) {
            h3aVar.r.remove(this);
        }
        int i = this.w;
        jq7.f(i).n(this, jq7.E5);
        jq7.f(i).n(this, jq7.d3);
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
        t2a t2aVar = this.r;
        if (f != t2aVar.getPaddingBottom()) {
            t2aVar.setPadding(0, (int) f, 0, 0);
            t2aVar.requestLayout();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.b0 = drawable;
    }

    @Override // xue
    public final void updateColors() {
        try {
            int u0 = eve.u0(eve.b5, this.s);
            View view = this.a;
            if (view == null || u0 == this.e0) {
                return;
            }
            this.e0 = u0;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u0, 0}));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
