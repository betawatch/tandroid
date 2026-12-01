// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class rf5 extends e implements kr7, y94, View.OnClickListener, c7d {
    public xr4 E;
    public boolean F;
    public o81 G;
    public final long H;
    public final long I;
    public TLRPC.ChatFull J;
    public fl6 K;
    public final int L;
    public String M;
    public final int N;
    public final boolean O;
    public final boolean P;
    public final boolean Q;
    public final boolean R;
    public final boolean S;
    public boolean T;
    public boolean U;
    public final int V;
    public final boolean W;
    public final boolean X;
    public zf5 Y;
    public zf5 Z;
    public final byte a;
    public fl6 a0;
    public final z94 b;
    public ArrayList b0;
    public final qm0 c;
    public zf5 c0;
    public un4 d;
    public int d0;
    public m81 e;
    public gb8 e0;
    public ps4 f;
    public boolean f0;
    public final HashSet g0;
    public if5 h;
    public boolean h0;
    public boolean i0;
    public ArrayList j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public ub9 n;
    public int n0;
    public int o0;
    public final Rect p0;
    public final as3 q0;
    public a86 r;
    public final g25 r0;
    public a8b s;
    public smc s0;
    public final ArrayList t0;
    public final RectF u0;
    public final RectF v0;
    public pf5 w;
    public mf5 x;
    public lf5 y;

    public rf5(Bundle bundle) {
        super(bundle);
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        q53 q53Var = q53.h;
        this.b = new z94(3, this, q53Var, 350L);
        this.c = new qm0(4, this, q53Var, 350L, false);
        this.a0 = new fl6();
        this.b0 = new ArrayList();
        this.g0 = new HashSet();
        this.m0 = -4;
        this.p0 = new Rect();
        ArrayList arrayList = new ArrayList(2);
        this.t0 = arrayList;
        RectF rectF = new RectF();
        this.u0 = rectF;
        RectF rectF2 = new RectF();
        this.v0 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        int i2 = bundle.getInt("chatType", 0);
        this.N = i2;
        this.O = bundle.getBoolean("forImport", false);
        boolean z = bundle.getBoolean("isAlwaysShare", false);
        this.P = z;
        boolean z2 = bundle.getBoolean("isNeverShare", false);
        this.Q = z2;
        boolean z3 = bundle.getBoolean("isCall", false);
        this.R = z3;
        boolean z4 = bundle.getBoolean("addToGroup", false);
        this.S = z4;
        this.V = bundle.getInt("chatAddType", 0);
        this.W = bundle.getBoolean("allowPremium", false);
        this.X = bundle.getBoolean("allowMiniapps", false);
        this.H = bundle.getLong("chatId");
        this.I = bundle.getLong("channelId");
        if (z || z2 || z4) {
            this.L = 0;
        } else if (z3) {
            this.L = getMessagesController().l4.F3.f() - 1;
        } else {
            this.L = i2 == 0 ? getMessagesController().Q2 : getMessagesController().P2;
        }
        if (i >= 31) {
            this.q0 = new as3(false);
            this.r0 = new g25(null);
        } else {
            this.q0 = null;
            this.r0 = null;
        }
    }

    @Override // c7d
    public final View S() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.Si));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.y6));
        hashSet.add(Integer.valueOf(etb.n6));
        hashSet.add(Integer.valueOf(etb.Ri));
        hashSet.add(Integer.valueOf(etb.Qi));
        hashSet.add(Integer.valueOf(etb.e7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return h0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        a createActionBar = super.createActionBar(context);
        createActionBar.setAddToContainer(false);
        return createActionBar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.U = false;
        this.T = false;
        this.b0.clear();
        this.a0.b();
        this.c0 = null;
        boolean z = this.S;
        byte b2 = 1;
        int i = this.N;
        byte b3 = 2;
        if (i == 2) {
            this.F = true;
        } else {
            this.F = !z;
        }
        this.actionBar.setBackgroundColor(0);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        boolean isEmpty = TextUtils.isEmpty(this.M);
        boolean z2 = this.Q;
        boolean z3 = this.P;
        boolean z4 = this.R;
        if (!isEmpty) {
            this.actionBar.setTitle(this.M);
        } else if (i == 2) {
            this.actionBar.setTitle(ue6.M0(2131752499, null));
        } else if (z4) {
            this.actionBar.setTitle(ue6.M0(2131748034, null));
        } else if (z) {
            long j = this.I;
            a aVar = this.actionBar;
            if (j != 0) {
                aVar.setTitle(ue6.M0(2131752499, null));
            } else {
                aVar.setTitle(ue6.M0(2131749246, null));
            }
        } else {
            int i2 = this.V;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i2 == 2) {
                    aVar2.setTitle(ue6.M0(2131750762, null));
                } else if (i2 == 1) {
                    aVar2.setTitle(ue6.M0(2131754254, null));
                } else {
                    aVar2.setTitle(ue6.M0(2131754252, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i2 == 2) {
                    aVar3.setTitle(ue6.M0(2131750686, null));
                } else if (i2 == 1) {
                    aVar3.setTitle(ue6.M0(2131748038, null));
                } else {
                    aVar3.setTitle(ue6.M0(2131748036, null));
                }
            } else {
                this.actionBar.setTitle(ue6.M0(i == 0 ? 2131748019 : 2131748035, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 23));
        this.f = new ps4(context, this.resourceProvider);
        byte b4 = 25;
        yc ycVar = new yc(b4, context, this);
        this.fragmentView = ycVar;
        ycVar.setFocusableInTouchMode(true);
        ycVar.setDescendantFocusability(131072);
        if5 if5Var = new if5(this, context, this.currentAccount);
        this.h = if5Var;
        if5Var.setDelegate(new ef5(this, b));
        this.h.getSpansContainer().setOnClickListener(new ff5(this, b2));
        if5 if5Var2 = this.h;
        this.a0 = if5Var2.b;
        this.b0 = if5Var2.c;
        w0();
        this.f.r.setOnEditorActionListener(new j(this, (byte) 12));
        this.f.r.setOnKeyListener(new jf5(this, b));
        this.f.r.addTextChangedListener(new b7(this, b4));
        ArrayList arrayList = this.j0;
        if (arrayList != null) {
            t0(arrayList, this.k0, this.l0);
        }
        rm4 rm4Var = new rm4(context, null);
        rm4Var.setViewType(6);
        rm4Var.x = false;
        a8b a8bVar = new a8b(context, rm4Var, 1, null);
        this.s = a8bVar;
        a8bVar.addView(rm4Var);
        this.s.e(true, false);
        this.s.d.setText(ue6.M0(2131747888, null));
        this.r = new a86(1, false);
        ub9 ub9Var = new ub9(context, null);
        this.n = ub9Var;
        ub9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        ub9 ub9Var2 = this.n;
        pf5 pf5Var = new pf5(this, context);
        this.w = pf5Var;
        ub9Var2.setAdapter(pf5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        this.n.setVerticalScrollbarPosition(ue6.a0 ? 1 : 2);
        ub9 ub9Var3 = this.n;
        float f = -this.a;
        ycVar.addView(ub9Var3, vxe.d(-1, -1.0f, or7.D1, 0.0f, f, 0.0f, f));
        ycVar.addView(this.s);
        this.n.setOnItemClickListener(new l0(this, context, (byte) 13));
        this.n.setOnScrollListener(new tp2(this, (byte) 18));
        ub9 ub9Var4 = this.n;
        ub9Var4.X1 = true;
        ub9Var4.Y1 = false;
        xr4 xr4Var = new xr4(this.resourceProvider, context, false);
        this.E = xr4Var;
        if (z2 || z3 || z) {
            xr4Var.c.setImageResource(R.drawable.floating_check);
        } else {
            qd0 qd0Var = new qd0(false);
            qd0Var.l = (short) 180;
            qd0Var.invalidateSelf();
            this.E.c.setImageDrawable(qd0Var);
        }
        if (!z4) {
            ycVar.addView(this.E, xr4.b());
        }
        this.E.setOnClickListener(new ff5(this, b3));
        this.E.e(this.F, false);
        this.E.setContentDescription(ue6.M0(2131747971, null));
        byte b5 = 3;
        if (z4) {
            this.G = new o81(this, context);
            View view = new View(context);
            cub.h(etb.d7, this.resourceProvider, view);
            this.G.addView(view, vxe.d(-1, 1.0f / gl.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(gl.M(14.0f), gl.M(14.0f), gl.M(14.0f), gl.M(14.0f));
            this.G.addView(linearLayout, vxe.e(-1, -2, 87));
            o51 o51Var = new o51(this.resourceProvider, context, true);
            o51Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new zn2(R.drawable.profile_phone, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ue6.M0(2131749227, null));
            o51Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(o51Var, vxe.q(-1, 48, 1.0f, or7.D1, 0, 0, 6, 0));
            o51Var.setOnClickListener(new ff5(this, b5));
            o51 o51Var2 = new o51(this.resourceProvider, context, true);
            o51Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new zn2(R.drawable.profile_video, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) ue6.M0(2131749228, null));
            o51Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(o51Var2, vxe.q(-1, 48, 1.0f, or7.D1, 6, 0, 0, 0));
            o51Var2.setOnClickListener(new ff5(this, (byte) 4));
            ycVar.addView(this.G, vxe.e(-1, -2, 87));
            i0();
        }
        x0();
        un4 un4Var = new un4(this, context);
        this.d = un4Var;
        ycVar.addView(un4Var, vxe.e(-1, 0, 48));
        ycVar.addView(this.actionBar);
        ycVar.addView(this.f, vxe.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        ycVar.addView(this.h);
        ub9 ub9Var5 = this.n;
        Objects.requireNonNull(ub9Var5);
        this.s0 = new smc(ub9Var5, ycVar, new hf5(ub9Var5, (byte) 0));
        this.n.H0(new gf5(this, b5));
        m81 m81Var = new m81(context, this.parentLayout);
        this.e = m81Var;
        ((qm0) m81Var.c).a(false, false);
        ycVar.addView(this.e, vxe.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        View view2 = this.fragmentView;
        ef5 ef5Var = new ef5(this, b5);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(view2, ef5Var);
        return this.fragmentView;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.N) {
            pf5 pf5Var = this.w;
            if (pf5Var != null) {
                pf5Var.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == or7.R) {
                removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.n != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.n.getChildCount();
            int i3 = fg7.s5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.n.getChildAt(i4);
                if (childAt instanceof ag5) {
                    ((ag5) childAt).f(intValue);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void g0() {
        as3 as3Var;
        if (Build.VERSION.SDK_INT < 31 || (as3Var = this.q0) == null) {
            return;
        }
        int M = gl.M(48.0f);
        int M2 = gl.M(48.0f) + this.d0;
        float measuredWidth = this.fragmentView.getMeasuredWidth();
        float measuredHeight = this.actionBar.getMeasuredHeight() + M2;
        RectF rectF = this.u0;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        float f = -M;
        rectF.inset(0.0f, f);
        if (this.G != null) {
            float measuredHeight2 = this.fragmentView.getMeasuredHeight() - this.G.getMeasuredHeight();
            float measuredWidth2 = this.fragmentView.getMeasuredWidth();
            float measuredHeight3 = this.fragmentView.getMeasuredHeight();
            RectF rectF2 = this.v0;
            rectF2.set(0.0f, measuredHeight2, measuredWidth2, measuredHeight3);
            rectF2.inset(0.0f, f);
        }
        as3Var.g((this.G == null || this.c.e <= 0.0f) ? 1 : 2, this.t0);
        as3Var.e(this.s0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        arrayList.add(new eub(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l7));
        arrayList.add(new eub(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.m7));
        arrayList.add(new eub(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.n7));
        arrayList.add(new eub(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.c7));
        arrayList.add(new eub(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.h6));
        arrayList.add(new eub(this.n, 4, new Class[]{ag5.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.Ri));
        arrayList.add(new eub(this.n, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.i7));
        arrayList.add(new eub(this.n, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.j7));
        arrayList.add(new eub(this.n, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.k7));
        arrayList.add(new eub(this.h.getSpansContainer(), 0, new Class[]{zf5.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Ti));
        arrayList.add(new eub(this.h.getSpansContainer(), 0, new Class[]{zf5.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Ui));
        arrayList.add(new eub(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.G6));
        arrayList.add(new eub(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.y6));
        if (this.e0 != null) {
            arrayList.addAll(new ArrayList());
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h0(boolean z) {
        boolean z2;
        byte b = 1;
        if (this.f0) {
            HashSet hashSet = new HashSet();
            for (int i = 0; i < this.a0.m(); i++) {
                hashSet.add(Long.valueOf(this.a0.j(i)));
            }
            boolean z3 = this.h0;
            boolean z4 = this.Y == null;
            HashSet hashSet2 = this.g0;
            if (z3 != z4) {
                if (this.i0 != (this.Z == null) && hashSet.size() == hashSet2.size()) {
                    z2 = false;
                    if (!z2) {
                        Iterator it = hashSet.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Long l = (Long) it.next();
                            l.getClass();
                            if (!hashSet2.contains(l)) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    if (z2) {
                        if (z) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                            String M0 = ue6.M0(2131743371, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            hdVar.U = ue6.M0(2131746489, null);
                            alertDialog$Builder.j(ue6.M0(2131754201, null), new ef5(this, b));
                            alertDialog$Builder.g(ue6.M0(2131747297, null), new ef5(this, (byte) 2));
                            showDialog(hdVar);
                        }
                        return false;
                    }
                }
            }
            z2 = true;
            if (!z2) {
            }
            if (z2) {
            }
        }
        return true;
    }

    public final void i0() {
        o81 o81Var = this.G;
        if (o81Var == null) {
            return;
        }
        float f = this.c.e;
        o81Var.setTranslationY((1.0f - f) * gl.M(12.0f));
        this.G.setAlpha(f);
        this.G.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        xr4 xr4Var = this.E;
        if (xr4Var != null) {
            xr4Var.setTranslationY(-Math.max(this.n0, this.o0));
        }
    }

    public final void k0() {
        if (this.n.d1()) {
            this.n.setClipBounds(null);
            return;
        }
        int M = (int) ((gl.M(76.0f) + this.n0) * this.c.e);
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + gl.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int y = rw6.y(b, this.n.getMeasuredHeight(), M);
        Rect rect = this.p0;
        rect.set(0, measuredHeight, measuredWidth, y);
        this.n.setClipBounds(rect);
    }

    public final void l0() {
        int M = this.R ? gl.M(76.0f) : 0;
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + gl.M(r3 + 48) + ((int) this.b.f), 0, gl.M(this.a) + this.n0 + M);
        this.s.setPadding(0, 0, 0, this.n0);
    }

    public final void m0() {
        long j;
        int childCount = this.n.getChildCount();
        byte b = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof ag5) {
                ag5 ag5Var = (ag5) childAt;
                Object object = ag5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    if (object instanceof String) {
                        String str = (String) object;
                        if ("premium".equalsIgnoreCase(str)) {
                            ag5Var.c(this.Y != null, true);
                            ag5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            ag5Var.c(this.Z != null, true);
                            ag5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    fl6 fl6Var = this.K;
                    if (fl6Var == null || fl6Var.h(j) < 0) {
                        ag5Var.c(this.a0.h(j) >= 0, true);
                        ag5Var.setCheckBoxEnabled(true);
                    } else {
                        ag5Var.c(true, false);
                        ag5Var.setCheckBoxEnabled(false);
                    }
                }
            } else if (childAt instanceof m85) {
                this.n.getClass();
                if (RecyclerView.S(childAt) == this.w.w) {
                    ((m85) childAt).a((this.Y == null && this.a0.i()) ? "" : ue6.M0(2131751414, null), new ff5(this, b));
                }
            }
        }
    }

    public final void n0(Canvas canvas, RectF rectF, Paint paint) {
        g25 g25Var;
        canvas.drawRect(rectF, paint);
        if (Build.VERSION.SDK_INT < 29 || !wja.f() || (g25Var = this.r0) == null) {
            return;
        }
        g25Var.e(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
        int alpha = paint.getAlpha();
        paint.setAlpha(or7.H2);
        canvas.drawRect(rectF, paint);
        paint.setAlpha(alpha);
    }

    @Override // c7d
    public final void o(f8d f8dVar) {
        this.o0 = f8dVar.a.f(8).d;
        j0();
    }

    public final HashSet o0() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.a0.m(); i++) {
            hashSet.add(Long.valueOf(this.a0.j(i)));
        }
        return hashSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (h0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zf5 zf5Var = (zf5) view;
        if (zf5Var.E) {
            this.c0 = null;
            this.h.c(zf5Var);
            x0();
            m0();
            return;
        }
        zf5 zf5Var2 = this.c0;
        if (zf5Var2 != null) {
            zf5Var2.a();
        }
        this.c0 = zf5Var;
        zf5Var.b();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, or7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, or7.R);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, or7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, or7.R);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ps4 ps4Var = this.f;
            if (ps4Var != null) {
                ps4Var.updateColors();
            }
            xr4 xr4Var = this.E;
            if (xr4Var != null) {
                xr4Var.updateColors();
            }
            y0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void p0(Context context, View view, int i) {
        long j;
        pf5 pf5Var = this.w;
        byte b = 0;
        if (i == pf5Var.x) {
            int i2 = this.currentAccount;
            atb atbVar = this.resourceProvider;
            gf5 gf5Var = new gf5(this, b);
            hd hdVar = new hd(3, null, context);
            hdVar.q(500L);
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(createconferencecall, new qu0(i2, (Object) hdVar, (Object) context, (Object) atbVar, (Object) gf5Var, (byte) 1));
            return;
        }
        long j2 = this.I;
        if (i == 0 && pf5Var.G != 0 && !pf5Var.n) {
            gb8 gb8Var = new gb8(context, this, this.J, this.H, j2 != 0);
            this.e0 = gb8Var;
            showDialog(gb8Var);
            return;
        }
        if (view instanceof ag5) {
            ag5 ag5Var = (ag5) view;
            if (ag5Var.r) {
                zf5 zf5Var = this.Y;
                if (zf5Var == null) {
                    zf5 zf5Var2 = new zf5(this.f.r.getContext(), "premium");
                    this.Y = zf5Var2;
                    this.h.a(zf5Var2);
                    this.Y.setOnClickListener(this);
                } else {
                    this.h.c(zf5Var);
                    this.Y = null;
                }
                m0();
                return;
            }
            if (ag5Var.s) {
                zf5 zf5Var3 = this.Z;
                if (zf5Var3 == null) {
                    zf5 zf5Var4 = new zf5(this.f.r.getContext(), "miniapps");
                    this.Z = zf5Var4;
                    this.h.a(zf5Var4);
                    this.Z.setOnClickListener(this);
                } else {
                    this.h.c(zf5Var3);
                    this.Z = null;
                }
                m0();
                return;
            }
            Object object = ag5Var.getObject();
            boolean z = object instanceof TLRPC.User;
            if (z) {
                j = ((TLRPC.User) object).id;
            } else if (!(object instanceof TLRPC.Chat)) {
                return;
            } else {
                j = -((TLRPC.Chat) object).id;
            }
            fl6 fl6Var = this.K;
            if (fl6Var == null || fl6Var.h(j) < 0) {
                if (ag5Var.P) {
                    int i3 = -this.m0;
                    this.m0 = i3;
                    gl.B3(i3, ag5Var, null);
                    jx0.E.a();
                    String r = j >= 0 ? rgc.r(fg7.s1(this.currentAccount).X1(Long.valueOf(j))) : "";
                    (fg7.s1(this.currentAccount).M3() ? p31.b0(this).Q(R.raw.star_premium_2, 36, gl.T2(ue6.a0(null, null, 2131743405, r))) : p31.b0(this).K(R.raw.star_premium_2, gl.T2(ue6.a0(null, null, 2131743405, r)), ue6.M0(2131743404, null), new gf5(this, (byte) 2))).j();
                    return;
                }
                zf5 zf5Var5 = (zf5) this.a0.f(j);
                if (zf5Var5 != null) {
                    this.h.c(zf5Var5);
                } else {
                    int i4 = this.L;
                    if (i4 != 0 && this.a0.m() == i4) {
                        return;
                    }
                    if (this.N == 0 && this.a0.m() == getMessagesController().O2) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = ue6.M0(R.string.AppName, null);
                        hd hdVar2 = alertDialog$Builder.a;
                        hdVar2.S = M0;
                        hdVar2.U = ue6.M0(2131745012, null);
                        alertDialog$Builder.j(ue6.M0(2131747548, null), null);
                        showDialog(hdVar2);
                        return;
                    }
                    if (z) {
                        TLRPC.User user = (TLRPC.User) object;
                        if (this.S && user.bot) {
                            if (j2 != 0) {
                                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                boolean w = ae2.w(4, M02);
                                hd hdVar3 = alertDialog$Builder2.a;
                                if (w) {
                                    hdVar3.S = ue6.M0(2131754454, null);
                                    hdVar3.U = ue6.M0(2131754453, null);
                                    alertDialog$Builder2.j(ue6.M0(2131754459, null), new c54(this, user, (byte) 6));
                                    alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                                } else {
                                    hdVar3.U = ue6.M0(2131752539, null);
                                    alertDialog$Builder2.j(ue6.M0(2131747548, null), null);
                                }
                                showDialog(hdVar3);
                                return;
                            }
                            if (user.bot_nochats) {
                                try {
                                    p31.b0(this).t(ue6.M0(2131753093, null), null).j();
                                    return;
                                } catch (Exception e) {
                                    zd4.g(e, true);
                                    return;
                                }
                            }
                        }
                        getMessagesController().i4(user, !this.U, false);
                    } else if (object instanceof TLRPC.Chat) {
                        getMessagesController().a4((TLRPC.Chat) object, !this.U);
                    }
                    zf5 zf5Var6 = new zf5(this.f.r.getContext(), object);
                    this.h.a(zf5Var6);
                    zf5Var6.setOnClickListener(this);
                }
                x0();
                if (this.U || this.T) {
                    gl.F3(this.f.r);
                } else {
                    m0();
                }
                if (this.f.r.length() > 0) {
                    this.f.r.setText((CharSequence) null);
                }
            }
        }
    }

    public final void q0(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.a0.m(); i2++) {
            arrayList.add(getMessagesController().X1(Long.valueOf(this.a0.j(i2))));
        }
        lf5 lf5Var = this.y;
        if (lf5Var != null) {
            lf5Var.g(i, arrayList);
        }
        finishFragment();
    }

    public final boolean s0() {
        boolean i = this.a0.i();
        boolean z = this.S;
        int i2 = this.N;
        if (!i || i2 == 2 || !z) {
            long j = this.H;
            if (!z) {
                if (i2 == 2) {
                    ArrayList<TLRPC.InputUser> arrayList = new ArrayList<>();
                    for (int i3 = 0; i3 < this.a0.m(); i3++) {
                        arrayList.add(getMessagesController().q1(getMessagesController().X1(Long.valueOf(this.a0.j(i3)))));
                    }
                    fg7 messagesController = getMessagesController();
                    messagesController.getClass();
                    if (!arrayList.isEmpty()) {
                        TLRPC.TL_channels_inviteToChannel tL_channels_inviteToChannel = new TLRPC.TL_channels_inviteToChannel();
                        tL_channels_inviteToChannel.channel = messagesController.h1(j);
                        tL_channels_inviteToChannel.users = arrayList;
                        messagesController.getConnectionsManager().sendRequest(tL_channels_inviteToChannel, new zb7((Object) messagesController, (Object) tL_channels_inviteToChannel, j, (byte) 7));
                    }
                    getNotificationCenter().k(or7.s, new Object[0]);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", j);
                    bundle.putBoolean("just_created_chat", true);
                    presentFragment(new ov1(bundle), true);
                    return true;
                }
                if (this.F) {
                    if (z) {
                        q0(0);
                        return true;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < this.a0.m(); i4++) {
                        arrayList2.add(Long.valueOf(this.a0.j(i4)));
                    }
                    if (this.P || this.Q) {
                        mf5 mf5Var = this.x;
                        if (mf5Var != null) {
                            mf5Var.a(arrayList2, this.Y != null, this.Z != null);
                        }
                        finishFragment();
                        return true;
                    }
                    Bundle bundle2 = new Bundle();
                    int size = arrayList2.size();
                    long[] jArr = new long[size];
                    for (int i5 = 0; i5 < size; i5++) {
                        jArr[i5] = ((Long) arrayList2.get(i5)).longValue();
                    }
                    bundle2.putLongArray("result", jArr);
                    bundle2.putInt("chatType", i2);
                    bundle2.putBoolean("forImport", this.O);
                    presentFragment(new xf5(bundle2));
                    return true;
                }
            } else if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String G = ue6.G(this.a0.m(), "AddManyMembersAlertTitle", new Object[0]);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = G;
                StringBuilder sb = new StringBuilder();
                for (int i6 = 0; i6 < this.a0.m(); i6++) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.a0.j(i6)));
                    if (X1 != null) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append("**");
                        sb.append(pw2.m(0, X1.first_name, X1.last_name));
                        sb.append("**");
                    }
                }
                fg7 messagesController2 = getMessagesController();
                if (j == 0) {
                    j = this.I;
                }
                TLRPC.Chat M0 = messagesController2.M0(Long.valueOf(j));
                if (this.a0.m() > 5) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gl.T2(ue6.G(this.a0.m(), "AddManyMembersAlertNamesText", M0 != null ? M0.title : "")));
                    String format = String.format("%d", Integer.valueOf(this.a0.m()));
                    int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new edc(gl.o()), indexOf, format.length() + indexOf, 33);
                    }
                    hdVar.U = spannableStringBuilder;
                } else {
                    hdVar.U = gl.T2(ue6.a0(null, null, 2131754392, sb, M0 != null ? M0.title : ""));
                }
                vh2[] vh2VarArr = new vh2[1];
                if (!ae2.T(M0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    vh2 vh2Var = new vh2(1, this.resourceProvider, getParentActivity());
                    vh2VarArr[0] = vh2Var;
                    vh2Var.setBackground(etb.L0(false));
                    vh2VarArr[0].setMultiline(true);
                    if (this.a0.m() == 1) {
                        vh2VarArr[0].e(gl.T2(ue6.a0(null, null, 2131754386, rgc.k(getMessagesController().X1(Long.valueOf(this.a0.j(0))), true))), "", true, false, false);
                    } else {
                        vh2VarArr[0].e(ue6.M0(2131754391, null), "", true, false, false);
                    }
                    vh2VarArr[0].setPadding(ue6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, ue6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                    linearLayout.addView(vh2VarArr[0], vxe.o(-1, -2));
                    vh2VarArr[0].setOnClickListener(new ie(vh2VarArr, (byte) 3));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(ue6.M0(2131754479, null), new c54(this, vh2VarArr, (byte) 7));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                showDialog(hdVar);
                return true;
            }
        }
        return false;
    }

    public final void t0(ArrayList arrayList, boolean z, boolean z2) {
        HashSet hashSet = this.g0;
        hashSet.clear();
        hashSet.addAll(arrayList);
        this.h0 = z;
        this.i0 = z2;
        if5 if5Var = this.h;
        if (if5Var == null) {
            this.j0 = arrayList;
            this.k0 = z;
            this.l0 = z2;
            return;
        }
        zf5 zf5Var = this.Y;
        if (z) {
            if (zf5Var == null) {
                zf5 zf5Var2 = new zf5(getParentActivity(), "premium");
                this.Y = zf5Var2;
                this.h.a(zf5Var2);
                this.Y.setOnClickListener(this);
            }
        } else if (zf5Var != null) {
            if5Var.c(zf5Var);
            this.Y = null;
        }
        zf5 zf5Var3 = this.Z;
        if (z2) {
            if (zf5Var3 == null) {
                zf5 zf5Var4 = new zf5(getParentActivity(), "miniApps");
                this.Z = zf5Var4;
                this.h.a(zf5Var4);
                this.Z.setOnClickListener(this);
            }
        } else if (zf5Var3 != null) {
            this.h.c(zf5Var3);
            this.Z = null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Long l = (Long) obj;
            long longValue = l.longValue();
            Object M0 = longValue < 0 ? getMessagesController().M0(Long.valueOf(-longValue)) : getMessagesController().X1(l);
            if (M0 != null) {
                zf5 zf5Var5 = new zf5(getParentActivity(), M0);
                this.h.a(zf5Var5);
                zf5Var5.setOnClickListener(this);
            }
        }
        ss4 ss4Var = this.h.d;
        AnimatorSet animatorSet = ss4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            ss4Var.a.setupEndValues();
            ss4Var.a.cancel();
        }
        gl.W3(this.n);
    }

    public final void u0(int i) {
        if (this.isPaused) {
            return;
        }
        gl.L(this.n, new lm3((Object) this, i, (byte) 15));
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i != 3) {
            if (i == 4) {
                i0();
                k0();
                return;
            }
            return;
        }
        int paddingTop = this.n.getPaddingTop();
        l0();
        ps4 ps4Var = this.f;
        z94 z94Var2 = this.b;
        ps4Var.setTranslationY(z94Var2.f);
        k0();
        this.e.setTranslationY(gl.M(48.0f) + z94Var2.f);
        this.d.invalidate();
        int paddingTop2 = this.n.getPaddingTop();
        if (paddingTop2 == paddingTop || ((qm0) this.e.c).f) {
            return;
        }
        this.n.scrollBy(0, paddingTop - paddingTop2);
    }

    public final void v0() {
        if (this.G == null) {
            return;
        }
        this.c.a(!this.a0.i(), true);
    }

    public final void w0() {
        pf5 pf5Var;
        l7 l7Var = this.f.r;
        if (l7Var == null) {
            return;
        }
        if (this.N == 2) {
            l7Var.setHint(ue6.M0(2131754389, null));
            return;
        }
        if (this.S || ((pf5Var = this.w) != null && pf5Var.H == 0)) {
            l7Var.setHint(ue6.M0(2131745487, null));
            return;
        }
        if (this.P || this.Q) {
            l7Var.setHint(ue6.M0(2131745486, null));
        } else if (this.R) {
            l7Var.setHint(ue6.M0(2131748033, null));
        } else {
            l7Var.setHint(ue6.M0(2131745313, null));
        }
    }

    public final void x0() {
        boolean z = this.P;
        int i = this.N;
        boolean z2 = this.S;
        if (!z && !this.Q && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(ue6.G(this.a0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.a0.i();
                int i3 = this.L;
                if (i2) {
                    this.actionBar.setSubtitle(ue6.a0(null, null, 2131748365, ue6.G(i3 + (this.R ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(ue6.J0(this.a0.m(), "MembersCountSelected"), Integer.valueOf(this.a0.m()), Integer.valueOf(i3)));
                }
            }
        }
        if (i == 2 || !z2) {
            return;
        }
        if (this.F && this.b0.isEmpty()) {
            this.E.e(false, true);
            this.F = false;
        } else {
            if (this.F || this.b0.isEmpty()) {
                return;
            }
            this.E.e(true, true);
            this.F = true;
        }
    }

    public final void y0() {
        try {
            ub9 ub9Var = this.n;
            if (ub9Var != null) {
                ub9Var.D1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            if5 if5Var = this.h;
            if (if5Var == null || if5Var.getSpansContainer() == null) {
                return;
            }
            ViewGroup spansContainer = this.h.getSpansContainer();
            for (int i = 0; i < spansContainer.getChildCount(); i++) {
                View childAt = spansContainer.getChildAt(i);
                if (childAt instanceof zf5) {
                    childAt.invalidate();
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // c7d
    public final void Q() {
    }

    @Override // c7d
    public final void w() {
    }

    public void r0(HashSet hashSet) {
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
