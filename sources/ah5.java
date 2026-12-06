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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class ah5 extends e implements ut7, wa4, View.OnClickListener, w9d {
    public ct4 E;
    public boolean F;
    public g91 G;
    public final long H;
    public final long I;
    public TLRPC.ChatFull J;
    public qm6 K;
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
    public ih5 Y;
    public ih5 Z;
    public final byte a;
    public qm6 a0;
    public final xa4 b;
    public ArrayList b0;
    public final in0 c;
    public ih5 c0;
    public yo4 d;
    public int d0;
    public e91 e;
    public ld8 e0;
    public wt4 f;
    public boolean f0;
    public final HashSet g0;
    public rg5 h;
    public boolean h0;
    public boolean i0;
    public ArrayList j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public ce9 n;
    public int n0;
    public int o0;
    public final Rect p0;
    public final at3 q0;
    public l96 r;
    public final q35 r0;
    public pab s;
    public jpc s0;
    public final ArrayList t0;
    public final RectF u0;
    public final RectF v0;
    public yg5 w;
    public vg5 x;
    public ug5 y;

    public ah5(Bundle bundle) {
        super(bundle);
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        n63 n63Var = n63.h;
        this.b = new xa4(3, this, n63Var, 350L);
        this.c = new in0(4, this, n63Var, 350L, false);
        this.a0 = new qm6();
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
            this.L = getMessagesController().n4.H3.f() - 1;
        } else {
            this.L = i2 == 0 ? getMessagesController().S2 : getMessagesController().R2;
        }
        if (i >= 31) {
            this.q0 = new at3(false);
            this.r0 = new q35(null);
        } else {
            this.q0 = null;
            this.r0 = null;
        }
    }

    @Override // w9d
    public final View S() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.Qi));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.n6));
        hashSet.add(Integer.valueOf(svb.Pi));
        hashSet.add(Integer.valueOf(svb.Oi));
        hashSet.add(Integer.valueOf(svb.e7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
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
            this.actionBar.setTitle(fg6.M0(2131752500, null));
        } else if (z4) {
            this.actionBar.setTitle(fg6.M0(2131748032, null));
        } else if (z) {
            long j = this.I;
            a aVar = this.actionBar;
            if (j != 0) {
                aVar.setTitle(fg6.M0(2131752500, null));
            } else {
                aVar.setTitle(fg6.M0(2131749247, null));
            }
        } else {
            int i2 = this.V;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i2 == 2) {
                    aVar2.setTitle(fg6.M0(2131750763, null));
                } else if (i2 == 1) {
                    aVar2.setTitle(fg6.M0(2131754254, null));
                } else {
                    aVar2.setTitle(fg6.M0(2131754252, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i2 == 2) {
                    aVar3.setTitle(fg6.M0(2131750687, null));
                } else if (i2 == 1) {
                    aVar3.setTitle(fg6.M0(2131748036, null));
                } else {
                    aVar3.setTitle(fg6.M0(2131748034, null));
                }
            } else {
                this.actionBar.setTitle(fg6.M0(i == 0 ? 2131748017 : 2131748033, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 23));
        this.f = new wt4(context, this.resourceProvider);
        byte b4 = 25;
        ld ldVar = new ld(b4, context, this);
        this.fragmentView = ldVar;
        ldVar.setFocusableInTouchMode(true);
        ldVar.setDescendantFocusability(131072);
        rg5 rg5Var = new rg5(this, context, this.currentAccount);
        this.h = rg5Var;
        rg5Var.setDelegate(new ng5(this, b));
        this.h.getSpansContainer().setOnClickListener(new og5(this, b2));
        rg5 rg5Var2 = this.h;
        this.a0 = rg5Var2.b;
        this.b0 = rg5Var2.c;
        w0();
        this.f.r.setOnEditorActionListener(new t6(this, (byte) 11));
        this.f.r.setOnKeyListener(new sg5(this, b));
        this.f.r.addTextChangedListener(new d7(this, b4));
        ArrayList arrayList = this.j0;
        if (arrayList != null) {
            t0(arrayList, this.k0, this.l0);
        }
        wn4 wn4Var = new wn4(context, null);
        wn4Var.setViewType(6);
        wn4Var.x = false;
        pab pabVar = new pab(context, wn4Var, 1, null);
        this.s = pabVar;
        pabVar.addView(wn4Var);
        this.s.e(true, false);
        this.s.d.setText(fg6.M0(2131747846, null));
        this.r = new l96(1, false);
        ce9 ce9Var = new ce9(context, null);
        this.n = ce9Var;
        ce9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        ce9 ce9Var2 = this.n;
        yg5 yg5Var = new yg5(this, context);
        this.w = yg5Var;
        ce9Var2.setAdapter(yg5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        this.n.setVerticalScrollbarPosition(fg6.a0 ? 1 : 2);
        ce9 ce9Var3 = this.n;
        float f = -this.a;
        ldVar.addView(ce9Var3, n0f.d(-1, -1.0f, yt7.D1, 0.0f, f, 0.0f, f));
        ldVar.addView(this.s);
        this.n.setOnItemClickListener(new l0(this, context, (byte) 13));
        this.n.setOnScrollListener(new lq2(this, (byte) 18));
        ce9 ce9Var4 = this.n;
        ce9Var4.X1 = true;
        ce9Var4.Y1 = false;
        ct4 ct4Var = new ct4(this.resourceProvider, context, false);
        this.E = ct4Var;
        if (z2 || z3 || z) {
            ct4Var.c.setImageResource(R.drawable.floating_check);
        } else {
            je0 je0Var = new je0(false);
            je0Var.l = (short) 180;
            je0Var.invalidateSelf();
            this.E.c.setImageDrawable(je0Var);
        }
        if (!z4) {
            ldVar.addView(this.E, ct4.b());
        }
        this.E.setOnClickListener(new og5(this, b3));
        this.E.e(this.F, false);
        this.E.setContentDescription(fg6.M0(2131747929, null));
        byte b5 = 3;
        if (z4) {
            this.G = new g91(this, context);
            View view = new View(context);
            qwb.h(svb.d7, this.resourceProvider, view);
            this.G.addView(view, n0f.d(-1, 1.0f / ul.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(ul.M(14.0f), ul.M(14.0f), ul.M(14.0f), ul.M(14.0f));
            this.G.addView(linearLayout, n0f.e(-1, -2, 87));
            g61 g61Var = new g61(this.resourceProvider, context, true);
            g61Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new ro2(R.drawable.profile_phone, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) fg6.M0(2131749228, null));
            g61Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(g61Var, n0f.q(-1, 48, 1.0f, yt7.D1, 0, 0, 6, 0));
            g61Var.setOnClickListener(new og5(this, b5));
            g61 g61Var2 = new g61(this.resourceProvider, context, true);
            g61Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new ro2(R.drawable.profile_video, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) fg6.M0(2131749229, null));
            g61Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(g61Var2, n0f.q(-1, 48, 1.0f, yt7.D1, 6, 0, 0, 0));
            g61Var2.setOnClickListener(new og5(this, (byte) 4));
            ldVar.addView(this.G, n0f.e(-1, -2, 87));
            i0();
        }
        x0();
        yo4 yo4Var = new yo4(this, context);
        this.d = yo4Var;
        ldVar.addView(yo4Var, n0f.e(-1, 0, 48));
        ldVar.addView(this.actionBar);
        ldVar.addView(this.f, n0f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        ldVar.addView(this.h);
        ce9 ce9Var5 = this.n;
        Objects.requireNonNull(ce9Var5);
        this.s0 = new jpc(ce9Var5, ldVar, new qg5(ce9Var5, (byte) 0));
        this.n.H0(new pg5(this, b5));
        e91 e91Var = new e91(context, this.parentLayout);
        this.e = e91Var;
        ((in0) e91Var.c).a(false, false);
        ldVar.addView(this.e, n0f.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        View view2 = this.fragmentView;
        ng5 ng5Var = new ng5(this, b5);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(view2, ng5Var);
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.N) {
            yg5 yg5Var = this.w;
            if (yg5Var != null) {
                yg5Var.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == yt7.T) {
                removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.n != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.n.getChildCount();
            int i3 = qh7.w5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.n.getChildAt(i4);
                if (childAt instanceof jh5) {
                    ((jh5) childAt).f(intValue);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void g0() {
        at3 at3Var;
        if (Build.VERSION.SDK_INT < 31 || (at3Var = this.q0) == null) {
            return;
        }
        int M = ul.M(48.0f);
        int M2 = ul.M(48.0f) + this.d0;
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
        at3Var.g((this.G == null || this.c.e <= 0.0f) ? 1 : 2, this.t0);
        at3Var.e(this.s0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        arrayList.add(new swb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l7));
        arrayList.add(new swb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.m7));
        arrayList.add(new swb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.n7));
        arrayList.add(new swb(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.c7));
        arrayList.add(new swb(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h6));
        arrayList.add(new swb(this.n, 4, new Class[]{jh5.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.Pi));
        arrayList.add(new swb(this.n, 4, new Class[]{jh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.i7));
        arrayList.add(new swb(this.n, 4, new Class[]{jh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.j7));
        arrayList.add(new swb(this.n, 4, new Class[]{jh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.k7));
        arrayList.add(new swb(this.h.getSpansContainer(), 0, new Class[]{ih5.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ri));
        arrayList.add(new swb(this.h.getSpansContainer(), 0, new Class[]{ih5.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Si));
        arrayList.add(new swb(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G6));
        arrayList.add(new swb(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.y6));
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
                            String M0 = fg6.M0(2131743323, null);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = M0;
                            wdVar.U = fg6.M0(2131746447, null);
                            alertDialog$Builder.j(fg6.M0(2131754201, null), new ng5(this, b));
                            alertDialog$Builder.g(fg6.M0(2131747255, null), new ng5(this, (byte) 2));
                            showDialog(wdVar);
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
        g91 g91Var = this.G;
        if (g91Var == null) {
            return;
        }
        float f = this.c.e;
        g91Var.setTranslationY((1.0f - f) * ul.M(12.0f));
        this.G.setAlpha(f);
        this.G.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        ct4 ct4Var = this.E;
        if (ct4Var != null) {
            ct4Var.setTranslationY(-Math.max(this.n0, this.o0));
        }
    }

    public final void k0() {
        if (this.n.e1()) {
            this.n.setClipBounds(null);
            return;
        }
        int M = (int) ((ul.M(76.0f) + this.n0) * this.c.e);
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + ul.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int x = ez6.x(b, this.n.getMeasuredHeight(), M);
        Rect rect = this.p0;
        rect.set(0, measuredHeight, measuredWidth, x);
        this.n.setClipBounds(rect);
    }

    public final void l0() {
        int M = this.R ? ul.M(76.0f) : 0;
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + ul.M(r3 + 48) + ((int) this.b.f), 0, ul.M(this.a) + this.n0 + M);
        this.s.setPadding(0, 0, 0, this.n0);
    }

    public final void m0() {
        long j;
        int childCount = this.n.getChildCount();
        byte b = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof jh5) {
                jh5 jh5Var = (jh5) childAt;
                Object object = jh5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    if (object instanceof String) {
                        String str = (String) object;
                        if ("premium".equalsIgnoreCase(str)) {
                            jh5Var.c(this.Y != null, true);
                            jh5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            jh5Var.c(this.Z != null, true);
                            jh5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    qm6 qm6Var = this.K;
                    if (qm6Var == null || qm6Var.h(j) < 0) {
                        jh5Var.c(this.a0.h(j) >= 0, true);
                        jh5Var.setCheckBoxEnabled(true);
                    } else {
                        jh5Var.c(true, false);
                        jh5Var.setCheckBoxEnabled(false);
                    }
                }
            } else if (childAt instanceof w95) {
                this.n.getClass();
                if (RecyclerView.S(childAt) == this.w.w) {
                    ((w95) childAt).a((this.Y == null && this.a0.i()) ? "" : fg6.M0(2131751415, null), new og5(this, b));
                }
            }
        }
    }

    public final void n0(Canvas canvas, RectF rectF, Paint paint) {
        q35 q35Var;
        canvas.drawRect(rectF, paint);
        if (!fma.f() || (q35Var = this.r0) == null) {
            return;
        }
        q35Var.B(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
        int alpha = paint.getAlpha();
        paint.setAlpha(yt7.H2);
        canvas.drawRect(rectF, paint);
        paint.setAlpha(alpha);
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
        ih5 ih5Var = (ih5) view;
        if (ih5Var.E) {
            this.c0 = null;
            this.h.c(ih5Var);
            x0();
            m0();
            return;
        }
        ih5 ih5Var2 = this.c0;
        if (ih5Var2 != null) {
            ih5Var2.a();
        }
        this.c0 = ih5Var;
        ih5Var.b();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yt7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, yt7.T);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yt7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yt7.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            wt4 wt4Var = this.f;
            if (wt4Var != null) {
                wt4Var.updateColors();
            }
            ct4 ct4Var = this.E;
            if (ct4Var != null) {
                ct4Var.updateColors();
            }
            y0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // w9d
    public final void p(zad zadVar) {
        this.o0 = zadVar.a.f(8).d;
        j0();
    }

    public final void p0(Context context, View view, int i) {
        long j;
        yg5 yg5Var = this.w;
        byte b = 0;
        if (i == yg5Var.x) {
            int i2 = this.currentAccount;
            nvb nvbVar = this.resourceProvider;
            pg5 pg5Var = new pg5(this, b);
            wd wdVar = new wd(3, null, context);
            wdVar.t(500L);
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(createconferencecall, new iv0(i2, (Object) wdVar, (Object) context, (Object) nvbVar, (Object) pg5Var, (byte) 1));
            return;
        }
        long j2 = this.I;
        if (i == 0 && yg5Var.G != 0 && !yg5Var.n) {
            ld8 ld8Var = new ld8(context, this, this.J, this.H, j2 != 0);
            this.e0 = ld8Var;
            showDialog(ld8Var);
            return;
        }
        if (view instanceof jh5) {
            jh5 jh5Var = (jh5) view;
            if (jh5Var.r) {
                ih5 ih5Var = this.Y;
                if (ih5Var == null) {
                    ih5 ih5Var2 = new ih5(this.f.r.getContext(), "premium");
                    this.Y = ih5Var2;
                    this.h.a(ih5Var2);
                    this.Y.setOnClickListener(this);
                } else {
                    this.h.c(ih5Var);
                    this.Y = null;
                }
                m0();
                return;
            }
            if (jh5Var.s) {
                ih5 ih5Var3 = this.Z;
                if (ih5Var3 == null) {
                    ih5 ih5Var4 = new ih5(this.f.r.getContext(), "miniapps");
                    this.Z = ih5Var4;
                    this.h.a(ih5Var4);
                    this.Z.setOnClickListener(this);
                } else {
                    this.h.c(ih5Var3);
                    this.Z = null;
                }
                m0();
                return;
            }
            Object object = jh5Var.getObject();
            boolean z = object instanceof TLRPC.User;
            if (z) {
                j = ((TLRPC.User) object).id;
            } else if (!(object instanceof TLRPC.Chat)) {
                return;
            } else {
                j = -((TLRPC.Chat) object).id;
            }
            qm6 qm6Var = this.K;
            if (qm6Var == null || qm6Var.h(j) < 0) {
                if (jh5Var.P) {
                    int i3 = -this.m0;
                    this.m0 = i3;
                    ul.C3(i3, jh5Var, null);
                    by0.E.a();
                    String r = j >= 0 ? ijc.r(qh7.s1(this.currentAccount).X1(Long.valueOf(j))) : "";
                    (qh7.s1(this.currentAccount).N3() ? h41.b0(this).Q(R.raw.star_premium_2, 36, ul.U2(fg6.a0(null, null, 2131743357, r))) : h41.b0(this).K(R.raw.star_premium_2, ul.U2(fg6.a0(null, null, 2131743357, r)), fg6.M0(2131743356, null), new pg5(this, (byte) 2))).j();
                    return;
                }
                ih5 ih5Var5 = (ih5) this.a0.f(j);
                if (ih5Var5 != null) {
                    this.h.c(ih5Var5);
                } else {
                    int i4 = this.L;
                    if (i4 != 0 && this.a0.m() == i4) {
                        return;
                    }
                    if (this.N == 0 && this.a0.m() == getMessagesController().Q2) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = fg6.M0(R.string.AppName, null);
                        wd wdVar2 = alertDialog$Builder.a;
                        wdVar2.S = M0;
                        wdVar2.U = fg6.M0(2131744967, null);
                        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                        showDialog(wdVar2);
                        return;
                    }
                    if (z) {
                        TLRPC.User user = (TLRPC.User) object;
                        if (this.S && user.bot) {
                            if (j2 != 0) {
                                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                boolean w = se2.w(4, M02);
                                wd wdVar3 = alertDialog$Builder2.a;
                                if (w) {
                                    wdVar3.S = fg6.M0(2131754454, null);
                                    wdVar3.U = fg6.M0(2131754453, null);
                                    alertDialog$Builder2.j(fg6.M0(2131754459, null), new c64(this, user, (byte) 6));
                                    alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                                } else {
                                    wdVar3.U = fg6.M0(2131752540, null);
                                    alertDialog$Builder2.j(fg6.M0(2131747506, null), null);
                                }
                                showDialog(wdVar3);
                                return;
                            }
                            if (user.bot_nochats) {
                                try {
                                    h41.b0(this).t(fg6.M0(2131753094, null), null).j();
                                    return;
                                } catch (Exception e) {
                                    if4.g(e, true);
                                    return;
                                }
                            }
                        }
                        getMessagesController().j4(user, !this.U, false);
                    } else if (object instanceof TLRPC.Chat) {
                        getMessagesController().b4((TLRPC.Chat) object, !this.U);
                    }
                    ih5 ih5Var6 = new ih5(this.f.r.getContext(), object);
                    this.h.a(ih5Var6);
                    ih5Var6.setOnClickListener(this);
                }
                x0();
                if (this.U || this.T) {
                    ul.G3(this.f.r);
                } else {
                    m0();
                }
                if (this.f.r.length() > 0) {
                    this.f.r.setText((CharSequence) null);
                }
            }
        }
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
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
        wt4 wt4Var = this.f;
        xa4 xa4Var2 = this.b;
        wt4Var.setTranslationY(xa4Var2.f);
        k0();
        this.e.setTranslationY(ul.M(48.0f) + xa4Var2.f);
        this.d.invalidate();
        int paddingTop2 = this.n.getPaddingTop();
        if (paddingTop2 == paddingTop || ((in0) this.e.c).f) {
            return;
        }
        this.n.scrollBy(0, paddingTop - paddingTop2);
    }

    public final void q0(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.a0.m(); i2++) {
            arrayList.add(getMessagesController().X1(Long.valueOf(this.a0.j(i2))));
        }
        ug5 ug5Var = this.y;
        if (ug5Var != null) {
            ug5Var.g(i, arrayList);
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
                    qh7 messagesController = getMessagesController();
                    messagesController.getClass();
                    if (!arrayList.isEmpty()) {
                        TLRPC.TL_channels_inviteToChannel tL_channels_inviteToChannel = new TLRPC.TL_channels_inviteToChannel();
                        tL_channels_inviteToChannel.channel = messagesController.h1(j);
                        tL_channels_inviteToChannel.users = arrayList;
                        messagesController.getConnectionsManager().sendRequest(tL_channels_inviteToChannel, new jd7((Object) messagesController, (Object) tL_channels_inviteToChannel, j, (byte) 7));
                    }
                    getNotificationCenter().k(yt7.s, new Object[0]);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", j);
                    bundle.putBoolean("just_created_chat", true);
                    presentFragment(new gw1(bundle), true);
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
                        vg5 vg5Var = this.x;
                        if (vg5Var != null) {
                            vg5Var.a(arrayList2, this.Y != null, this.Z != null);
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
                    presentFragment(new gh5(bundle2));
                    return true;
                }
            } else if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String G = fg6.G(this.a0.m(), "AddManyMembersAlertTitle", new Object[0]);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = G;
                StringBuilder sb = new StringBuilder();
                for (int i6 = 0; i6 < this.a0.m(); i6++) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.a0.j(i6)));
                    if (X1 != null) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append("**");
                        sb.append(nx2.m(0, X1.first_name, X1.last_name));
                        sb.append("**");
                    }
                }
                qh7 messagesController2 = getMessagesController();
                if (j == 0) {
                    j = this.I;
                }
                TLRPC.Chat M0 = messagesController2.M0(Long.valueOf(j));
                if (this.a0.m() > 5) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ul.U2(fg6.G(this.a0.m(), "AddManyMembersAlertNamesText", M0 != null ? M0.title : "")));
                    String format = String.format("%d", Integer.valueOf(this.a0.m()));
                    int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new vfc(ul.o()), indexOf, format.length() + indexOf, 33);
                    }
                    wdVar.U = spannableStringBuilder;
                } else {
                    wdVar.U = ul.U2(fg6.a0(null, null, 2131754392, sb, M0 != null ? M0.title : ""));
                }
                ni2[] ni2VarArr = new ni2[1];
                if (!se2.T(M0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    ni2 ni2Var = new ni2(1, this.resourceProvider, getParentActivity());
                    ni2VarArr[0] = ni2Var;
                    ni2Var.setBackground(svb.M0(false));
                    ni2VarArr[0].setMultiline(true);
                    if (this.a0.m() == 1) {
                        ni2VarArr[0].e(ul.U2(fg6.a0(null, null, 2131754386, ijc.k(getMessagesController().X1(Long.valueOf(this.a0.j(0))), true))), "", true, false, false);
                    } else {
                        ni2VarArr[0].e(fg6.M0(2131754391, null), "", true, false, false);
                    }
                    ni2VarArr[0].setPadding(fg6.a0 ? ul.M(16.0f) : ul.M(8.0f), 0, fg6.a0 ? ul.M(8.0f) : ul.M(16.0f), 0);
                    linearLayout.addView(ni2VarArr[0], n0f.o(-1, -2));
                    ni2VarArr[0].setOnClickListener(new xe(ni2VarArr, (byte) 3));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(fg6.M0(2131754479, null), new c64(this, ni2VarArr, (byte) 7));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                showDialog(wdVar);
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
        rg5 rg5Var = this.h;
        if (rg5Var == null) {
            this.j0 = arrayList;
            this.k0 = z;
            this.l0 = z2;
            return;
        }
        ih5 ih5Var = this.Y;
        if (z) {
            if (ih5Var == null) {
                ih5 ih5Var2 = new ih5(getParentActivity(), "premium");
                this.Y = ih5Var2;
                this.h.a(ih5Var2);
                this.Y.setOnClickListener(this);
            }
        } else if (ih5Var != null) {
            rg5Var.c(ih5Var);
            this.Y = null;
        }
        ih5 ih5Var3 = this.Z;
        if (z2) {
            if (ih5Var3 == null) {
                ih5 ih5Var4 = new ih5(getParentActivity(), "miniApps");
                this.Z = ih5Var4;
                this.h.a(ih5Var4);
                this.Z.setOnClickListener(this);
            }
        } else if (ih5Var3 != null) {
            this.h.c(ih5Var3);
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
                ih5 ih5Var5 = new ih5(getParentActivity(), M0);
                this.h.a(ih5Var5);
                ih5Var5.setOnClickListener(this);
            }
        }
        zt4 zt4Var = this.h.d;
        AnimatorSet animatorSet = zt4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            zt4Var.a.setupEndValues();
            zt4Var.a.cancel();
        }
        ul.X3(this.n);
    }

    public final void u0(int i) {
        if (this.isPaused) {
            return;
        }
        ul.L(this.n, new kn3((Object) this, i, (byte) 16));
    }

    public final void v0() {
        if (this.G == null) {
            return;
        }
        this.c.a(!this.a0.i(), true);
    }

    public final void w0() {
        yg5 yg5Var;
        n7 n7Var = this.f.r;
        if (n7Var == null) {
            return;
        }
        if (this.N == 2) {
            n7Var.setHint(fg6.M0(2131754389, null));
            return;
        }
        if (this.S || ((yg5Var = this.w) != null && yg5Var.H == 0)) {
            n7Var.setHint(fg6.M0(2131745442, null));
            return;
        }
        if (this.P || this.Q) {
            n7Var.setHint(fg6.M0(2131745441, null));
        } else if (this.R) {
            n7Var.setHint(fg6.M0(2131748031, null));
        } else {
            n7Var.setHint(fg6.M0(2131745268, null));
        }
    }

    public final void x0() {
        boolean z = this.P;
        int i = this.N;
        boolean z2 = this.S;
        if (!z && !this.Q && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(fg6.G(this.a0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.a0.i();
                int i3 = this.L;
                if (i2) {
                    this.actionBar.setSubtitle(fg6.a0(null, null, 2131748363, fg6.G(i3 + (this.R ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(fg6.J0(this.a0.m(), "MembersCountSelected"), Integer.valueOf(this.a0.m()), Integer.valueOf(i3)));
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
            ce9 ce9Var = this.n;
            if (ce9Var != null) {
                ce9Var.E1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            rg5 rg5Var = this.h;
            if (rg5Var == null || rg5Var.getSpansContainer() == null) {
                return;
            }
            ViewGroup spansContainer = this.h.getSpansContainer();
            for (int i = 0; i < spansContainer.getChildCount(); i++) {
                View childAt = spansContainer.getChildAt(i);
                if (childAt instanceof ih5) {
                    childAt.invalidate();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // w9d
    public final void Q() {
    }

    public void r0(HashSet hashSet) {
    }

    @Override // w9d
    public final void x() {
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
