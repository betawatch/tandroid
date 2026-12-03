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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class lg5 extends e implements zr7, sa4, View.OnClickListener, a8d {
    public qs4 E;
    public boolean F;
    public a91 G;
    public final long H;
    public final long I;
    public TLRPC.ChatFull J;
    public zl6 K;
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
    public tg5 Y;
    public tg5 Z;
    public final byte a;
    public zl6 a0;
    public final ta4 b;
    public ArrayList b0;
    public final cn0 c;
    public tg5 c0;
    public no4 d;
    public int d0;
    public y81 e;
    public vb8 e0;
    public it4 f;
    public boolean f0;
    public final HashSet g0;
    public cg5 h;
    public boolean h0;
    public boolean i0;
    public ArrayList j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public lc9 n;
    public int n0;
    public int o0;
    public final Rect p0;
    public final us3 q0;
    public u86 r;
    public final a35 r0;
    public s8b s;
    public mnc s0;
    public final ArrayList t0;
    public final RectF u0;
    public final RectF v0;
    public jg5 w;
    public gg5 x;
    public fg5 y;

    public lg5(Bundle bundle) {
        super(bundle);
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        j63 j63Var = j63.h;
        this.b = new ta4(3, this, j63Var, 350L);
        this.c = new cn0(4, this, j63Var, 350L, false);
        this.a0 = new zl6();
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
            this.L = getMessagesController().l4.G3.f() - 1;
        } else {
            this.L = i2 == 0 ? getMessagesController().Q2 : getMessagesController().P2;
        }
        if (i >= 31) {
            this.q0 = new us3(false);
            this.r0 = new a35(null);
        } else {
            this.q0 = null;
            this.r0 = null;
        }
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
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
        it4 it4Var = this.f;
        ta4 ta4Var2 = this.b;
        it4Var.setTranslationY(ta4Var2.f);
        k0();
        this.e.setTranslationY(ol.M(48.0f) + ta4Var2.f);
        this.d.invalidate();
        int paddingTop2 = this.n.getPaddingTop();
        if (paddingTop2 == paddingTop || ((cn0) this.e.c).f) {
            return;
        }
        this.n.scrollBy(0, paddingTop - paddingTop2);
    }

    @Override // a8d
    public final View S() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.Si));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.n6));
        hashSet.add(Integer.valueOf(wtb.Ri));
        hashSet.add(Integer.valueOf(wtb.Qi));
        hashSet.add(Integer.valueOf(wtb.e7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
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
            this.actionBar.setTitle(of6.M0(2131752499, null));
        } else if (z4) {
            this.actionBar.setTitle(of6.M0(2131748031, null));
        } else if (z) {
            long j = this.I;
            a aVar = this.actionBar;
            if (j != 0) {
                aVar.setTitle(of6.M0(2131752499, null));
            } else {
                aVar.setTitle(of6.M0(2131749246, null));
            }
        } else {
            int i2 = this.V;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i2 == 2) {
                    aVar2.setTitle(of6.M0(2131750762, null));
                } else if (i2 == 1) {
                    aVar2.setTitle(of6.M0(2131754254, null));
                } else {
                    aVar2.setTitle(of6.M0(2131754252, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i2 == 2) {
                    aVar3.setTitle(of6.M0(2131750686, null));
                } else if (i2 == 1) {
                    aVar3.setTitle(of6.M0(2131748035, null));
                } else {
                    aVar3.setTitle(of6.M0(2131748033, null));
                }
            } else {
                this.actionBar.setTitle(of6.M0(i == 0 ? 2131748016 : 2131748032, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 23));
        this.f = new it4(context, this.resourceProvider);
        byte b4 = 25;
        gd gdVar = new gd(b4, context, this);
        this.fragmentView = gdVar;
        gdVar.setFocusableInTouchMode(true);
        gdVar.setDescendantFocusability(131072);
        cg5 cg5Var = new cg5(this, context, this.currentAccount);
        this.h = cg5Var;
        cg5Var.setDelegate(new yf5(this, b));
        this.h.getSpansContainer().setOnClickListener(new zf5(this, b2));
        cg5 cg5Var2 = this.h;
        this.a0 = cg5Var2.b;
        this.b0 = cg5Var2.c;
        w0();
        this.f.r.setOnEditorActionListener(new j(this, (byte) 12));
        this.f.r.setOnKeyListener(new dg5(this, b));
        this.f.r.addTextChangedListener(new b7(this, b4));
        ArrayList arrayList = this.j0;
        if (arrayList != null) {
            t0(arrayList, this.k0, this.l0);
        }
        kn4 kn4Var = new kn4(context, null);
        kn4Var.setViewType(6);
        kn4Var.x = false;
        s8b s8bVar = new s8b(context, kn4Var, 1, null);
        this.s = s8bVar;
        s8bVar.addView(kn4Var);
        this.s.e(true, false);
        this.s.d.setText(of6.M0(2131747885, null));
        this.r = new u86(1, false);
        lc9 lc9Var = new lc9(context, null);
        this.n = lc9Var;
        lc9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        lc9 lc9Var2 = this.n;
        jg5 jg5Var = new jg5(this, context);
        this.w = jg5Var;
        lc9Var2.setAdapter(jg5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        this.n.setVerticalScrollbarPosition(of6.a0 ? 1 : 2);
        lc9 lc9Var3 = this.n;
        float f = -this.a;
        gdVar.addView(lc9Var3, sye.d(-1, -1.0f, ds7.D1, 0.0f, f, 0.0f, f));
        gdVar.addView(this.s);
        this.n.setOnItemClickListener(new l0(this, context, (byte) 13));
        this.n.setOnScrollListener(new gq2(this, (byte) 18));
        lc9 lc9Var4 = this.n;
        lc9Var4.X1 = true;
        lc9Var4.Y1 = false;
        qs4 qs4Var = new qs4(this.resourceProvider, context, false);
        this.E = qs4Var;
        if (z2 || z3 || z) {
            qs4Var.c.setImageResource(R.drawable.floating_check);
        } else {
            de0 de0Var = new de0(false);
            de0Var.l = (short) 180;
            de0Var.invalidateSelf();
            this.E.c.setImageDrawable(de0Var);
        }
        if (!z4) {
            gdVar.addView(this.E, qs4.b());
        }
        this.E.setOnClickListener(new zf5(this, b3));
        this.E.e(this.F, false);
        this.E.setContentDescription(of6.M0(2131747968, null));
        byte b5 = 3;
        if (z4) {
            this.G = new a91(this, context);
            View view = new View(context);
            uub.h(wtb.d7, this.resourceProvider, view);
            this.G.addView(view, sye.d(-1, 1.0f / ol.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(ol.M(14.0f), ol.M(14.0f), ol.M(14.0f), ol.M(14.0f));
            this.G.addView(linearLayout, sye.e(-1, -2, 87));
            a61 a61Var = new a61(this.resourceProvider, context, true);
            a61Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new mo2(R.drawable.profile_phone, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) of6.M0(2131749227, null));
            a61Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(a61Var, sye.q(-1, 48, 1.0f, ds7.D1, 0, 0, 6, 0));
            a61Var.setOnClickListener(new zf5(this, b5));
            a61 a61Var2 = new a61(this.resourceProvider, context, true);
            a61Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new mo2(R.drawable.profile_video, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) of6.M0(2131749228, null));
            a61Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(a61Var2, sye.q(-1, 48, 1.0f, ds7.D1, 6, 0, 0, 0));
            a61Var2.setOnClickListener(new zf5(this, (byte) 4));
            gdVar.addView(this.G, sye.e(-1, -2, 87));
            i0();
        }
        x0();
        no4 no4Var = new no4(this, context);
        this.d = no4Var;
        gdVar.addView(no4Var, sye.e(-1, 0, 48));
        gdVar.addView(this.actionBar);
        gdVar.addView(this.f, sye.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        gdVar.addView(this.h);
        lc9 lc9Var5 = this.n;
        Objects.requireNonNull(lc9Var5);
        this.s0 = new mnc(lc9Var5, gdVar, new bg5(lc9Var5, (byte) 0));
        this.n.H0(new ag5(this, b5));
        y81 y81Var = new y81(context, this.parentLayout);
        this.e = y81Var;
        ((cn0) y81Var.c).a(false, false);
        gdVar.addView(this.e, sye.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        View view2 = this.fragmentView;
        yf5 yf5Var = new yf5(this, b5);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(view2, yf5Var);
        return this.fragmentView;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.N) {
            jg5 jg5Var = this.w;
            if (jg5Var != null) {
                jg5Var.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == ds7.R) {
                removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.n != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.n.getChildCount();
            int i3 = yg7.s5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.n.getChildAt(i4);
                if (childAt instanceof ug5) {
                    ((ug5) childAt).f(intValue);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void g0() {
        us3 us3Var;
        if (Build.VERSION.SDK_INT < 31 || (us3Var = this.q0) == null) {
            return;
        }
        int M = ol.M(48.0f);
        int M2 = ol.M(48.0f) + this.d0;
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
        us3Var.g((this.G == null || this.c.e <= 0.0f) ? 1 : 2, this.t0);
        us3Var.e(this.s0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l7));
        arrayList.add(new wub(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.m7));
        arrayList.add(new wub(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.n7));
        arrayList.add(new wub(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
        arrayList.add(new wub(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h6));
        arrayList.add(new wub(this.n, 4, new Class[]{ug5.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.Ri));
        arrayList.add(new wub(this.n, 4, new Class[]{ug5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.i7));
        arrayList.add(new wub(this.n, 4, new Class[]{ug5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.j7));
        arrayList.add(new wub(this.n, 4, new Class[]{ug5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.k7));
        arrayList.add(new wub(this.h.getSpansContainer(), 0, new Class[]{tg5.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ti));
        arrayList.add(new wub(this.h.getSpansContainer(), 0, new Class[]{tg5.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ui));
        arrayList.add(new wub(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G6));
        arrayList.add(new wub(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.y6));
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
                            String M0 = of6.M0(2131743367, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            pdVar.U = of6.M0(2131746486, null);
                            alertDialog$Builder.j(of6.M0(2131754201, null), new yf5(this, b));
                            alertDialog$Builder.g(of6.M0(2131747294, null), new yf5(this, (byte) 2));
                            showDialog(pdVar);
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
        a91 a91Var = this.G;
        if (a91Var == null) {
            return;
        }
        float f = this.c.e;
        a91Var.setTranslationY((1.0f - f) * ol.M(12.0f));
        this.G.setAlpha(f);
        this.G.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        qs4 qs4Var = this.E;
        if (qs4Var != null) {
            qs4Var.setTranslationY(-Math.max(this.n0, this.o0));
        }
    }

    public final void k0() {
        if (this.n.d1()) {
            this.n.setClipBounds(null);
            return;
        }
        int M = (int) ((ol.M(76.0f) + this.n0) * this.c.e);
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + ol.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int x = my6.x(b, this.n.getMeasuredHeight(), M);
        Rect rect = this.p0;
        rect.set(0, measuredHeight, measuredWidth, x);
        this.n.setClipBounds(rect);
    }

    public final void l0() {
        int M = this.R ? ol.M(76.0f) : 0;
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + ol.M(r3 + 48) + ((int) this.b.f), 0, ol.M(this.a) + this.n0 + M);
        this.s.setPadding(0, 0, 0, this.n0);
    }

    public final void m0() {
        long j;
        int childCount = this.n.getChildCount();
        byte b = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof ug5) {
                ug5 ug5Var = (ug5) childAt;
                Object object = ug5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    if (object instanceof String) {
                        String str = (String) object;
                        if ("premium".equalsIgnoreCase(str)) {
                            ug5Var.c(this.Y != null, true);
                            ug5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            ug5Var.c(this.Z != null, true);
                            ug5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    zl6 zl6Var = this.K;
                    if (zl6Var == null || zl6Var.h(j) < 0) {
                        ug5Var.c(this.a0.h(j) >= 0, true);
                        ug5Var.setCheckBoxEnabled(true);
                    } else {
                        ug5Var.c(true, false);
                        ug5Var.setCheckBoxEnabled(false);
                    }
                }
            } else if (childAt instanceof g95) {
                this.n.getClass();
                if (RecyclerView.S(childAt) == this.w.w) {
                    ((g95) childAt).a((this.Y == null && this.a0.i()) ? "" : of6.M0(2131751414, null), new zf5(this, b));
                }
            }
        }
    }

    public final void n0(Canvas canvas, RectF rectF, Paint paint) {
        a35 a35Var;
        canvas.drawRect(rectF, paint);
        if (Build.VERSION.SDK_INT < 29 || !lka.f() || (a35Var = this.r0) == null) {
            return;
        }
        a35Var.e(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
        int alpha = paint.getAlpha();
        paint.setAlpha(ds7.H2);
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
        tg5 tg5Var = (tg5) view;
        if (tg5Var.E) {
            this.c0 = null;
            this.h.c(tg5Var);
            x0();
            m0();
            return;
        }
        tg5 tg5Var2 = this.c0;
        if (tg5Var2 != null) {
            tg5Var2.a();
        }
        this.c0 = tg5Var;
        tg5Var.b();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ds7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ds7.R);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ds7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ds7.R);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            it4 it4Var = this.f;
            if (it4Var != null) {
                it4Var.updateColors();
            }
            qs4 qs4Var = this.E;
            if (qs4Var != null) {
                qs4Var.updateColors();
            }
            y0();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // a8d
    public final void p(d9d d9dVar) {
        this.o0 = d9dVar.a.f(8).d;
        j0();
    }

    public final void p0(Context context, View view, int i) {
        long j;
        jg5 jg5Var = this.w;
        byte b = 0;
        if (i == jg5Var.x) {
            int i2 = this.currentAccount;
            rtb rtbVar = this.resourceProvider;
            ag5 ag5Var = new ag5(this, b);
            pd pdVar = new pd(3, null, context);
            pdVar.q(500L);
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(createconferencecall, new cv0(i2, (Object) pdVar, (Object) context, (Object) rtbVar, (Object) ag5Var, (byte) 1));
            return;
        }
        long j2 = this.I;
        if (i == 0 && jg5Var.G != 0 && !jg5Var.n) {
            vb8 vb8Var = new vb8(context, this, this.J, this.H, j2 != 0);
            this.e0 = vb8Var;
            showDialog(vb8Var);
            return;
        }
        if (view instanceof ug5) {
            ug5 ug5Var = (ug5) view;
            if (ug5Var.r) {
                tg5 tg5Var = this.Y;
                if (tg5Var == null) {
                    tg5 tg5Var2 = new tg5(this.f.r.getContext(), "premium");
                    this.Y = tg5Var2;
                    this.h.a(tg5Var2);
                    this.Y.setOnClickListener(this);
                } else {
                    this.h.c(tg5Var);
                    this.Y = null;
                }
                m0();
                return;
            }
            if (ug5Var.s) {
                tg5 tg5Var3 = this.Z;
                if (tg5Var3 == null) {
                    tg5 tg5Var4 = new tg5(this.f.r.getContext(), "miniapps");
                    this.Z = tg5Var4;
                    this.h.a(tg5Var4);
                    this.Z.setOnClickListener(this);
                } else {
                    this.h.c(tg5Var3);
                    this.Z = null;
                }
                m0();
                return;
            }
            Object object = ug5Var.getObject();
            boolean z = object instanceof TLRPC.User;
            if (z) {
                j = ((TLRPC.User) object).id;
            } else if (!(object instanceof TLRPC.Chat)) {
                return;
            } else {
                j = -((TLRPC.Chat) object).id;
            }
            zl6 zl6Var = this.K;
            if (zl6Var == null || zl6Var.h(j) < 0) {
                if (ug5Var.P) {
                    int i3 = -this.m0;
                    this.m0 = i3;
                    ol.B3(i3, ug5Var, null);
                    vx0.E.a();
                    String r = j >= 0 ? lhc.r(yg7.s1(this.currentAccount).X1(Long.valueOf(j))) : "";
                    (yg7.s1(this.currentAccount).L3() ? b41.b0(this).Q(R.raw.star_premium_2, 36, ol.T2(of6.a0(null, null, 2131743401, r))) : b41.b0(this).K(R.raw.star_premium_2, ol.T2(of6.a0(null, null, 2131743401, r)), of6.M0(2131743400, null), new ag5(this, (byte) 2))).j();
                    return;
                }
                tg5 tg5Var5 = (tg5) this.a0.f(j);
                if (tg5Var5 != null) {
                    this.h.c(tg5Var5);
                } else {
                    int i4 = this.L;
                    if (i4 != 0 && this.a0.m() == i4) {
                        return;
                    }
                    if (this.N == 0 && this.a0.m() == getMessagesController().O2) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = of6.M0(R.string.AppName, null);
                        pd pdVar2 = alertDialog$Builder.a;
                        pdVar2.S = M0;
                        pdVar2.U = of6.M0(2131745009, null);
                        alertDialog$Builder.j(of6.M0(2131747545, null), null);
                        showDialog(pdVar2);
                        return;
                    }
                    if (z) {
                        TLRPC.User user = (TLRPC.User) object;
                        if (this.S && user.bot) {
                            if (j2 != 0) {
                                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                boolean w = ne2.w(4, M02);
                                pd pdVar3 = alertDialog$Builder2.a;
                                if (w) {
                                    pdVar3.S = of6.M0(2131754454, null);
                                    pdVar3.U = of6.M0(2131754453, null);
                                    alertDialog$Builder2.j(of6.M0(2131754459, null), new x54(this, user, (byte) 6));
                                    alertDialog$Builder2.g(of6.M0(2131752562, null), null);
                                } else {
                                    pdVar3.U = of6.M0(2131752539, null);
                                    alertDialog$Builder2.j(of6.M0(2131747545, null), null);
                                }
                                showDialog(pdVar3);
                                return;
                            }
                            if (user.bot_nochats) {
                                try {
                                    b41.b0(this).t(of6.M0(2131753093, null), null).j();
                                    return;
                                } catch (Exception e) {
                                    ue4.g(e, true);
                                    return;
                                }
                            }
                        }
                        getMessagesController().h4(user, !this.U, false);
                    } else if (object instanceof TLRPC.Chat) {
                        getMessagesController().Z3((TLRPC.Chat) object, !this.U);
                    }
                    tg5 tg5Var6 = new tg5(this.f.r.getContext(), object);
                    this.h.a(tg5Var6);
                    tg5Var6.setOnClickListener(this);
                }
                x0();
                if (this.U || this.T) {
                    ol.F3(this.f.r);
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
        fg5 fg5Var = this.y;
        if (fg5Var != null) {
            fg5Var.g(i, arrayList);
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
                    yg7 messagesController = getMessagesController();
                    messagesController.getClass();
                    if (!arrayList.isEmpty()) {
                        TLRPC.TL_channels_inviteToChannel tL_channels_inviteToChannel = new TLRPC.TL_channels_inviteToChannel();
                        tL_channels_inviteToChannel.channel = messagesController.h1(j);
                        tL_channels_inviteToChannel.users = arrayList;
                        messagesController.getConnectionsManager().sendRequest(tL_channels_inviteToChannel, new rc7((Object) messagesController, (Object) tL_channels_inviteToChannel, j, (byte) 7));
                    }
                    getNotificationCenter().k(ds7.s, new Object[0]);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", j);
                    bundle.putBoolean("just_created_chat", true);
                    presentFragment(new bw1(bundle), true);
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
                        gg5 gg5Var = this.x;
                        if (gg5Var != null) {
                            gg5Var.a(arrayList2, this.Y != null, this.Z != null);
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
                    presentFragment(new rg5(bundle2));
                    return true;
                }
            } else if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String G = of6.G(this.a0.m(), "AddManyMembersAlertTitle", new Object[0]);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = G;
                StringBuilder sb = new StringBuilder();
                for (int i6 = 0; i6 < this.a0.m(); i6++) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.a0.j(i6)));
                    if (X1 != null) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append("**");
                        sb.append(ix2.m(0, X1.first_name, X1.last_name));
                        sb.append("**");
                    }
                }
                yg7 messagesController2 = getMessagesController();
                if (j == 0) {
                    j = this.I;
                }
                TLRPC.Chat M0 = messagesController2.M0(Long.valueOf(j));
                if (this.a0.m() > 5) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ol.T2(of6.G(this.a0.m(), "AddManyMembersAlertNamesText", M0 != null ? M0.title : "")));
                    String format = String.format("%d", Integer.valueOf(this.a0.m()));
                    int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new ydc(ol.o()), indexOf, format.length() + indexOf, 33);
                    }
                    pdVar.U = spannableStringBuilder;
                } else {
                    pdVar.U = ol.T2(of6.a0(null, null, 2131754392, sb, M0 != null ? M0.title : ""));
                }
                ii2[] ii2VarArr = new ii2[1];
                if (!ne2.T(M0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    ii2 ii2Var = new ii2(1, this.resourceProvider, getParentActivity());
                    ii2VarArr[0] = ii2Var;
                    ii2Var.setBackground(wtb.L0(false));
                    ii2VarArr[0].setMultiline(true);
                    if (this.a0.m() == 1) {
                        ii2VarArr[0].e(ol.T2(of6.a0(null, null, 2131754386, lhc.k(getMessagesController().X1(Long.valueOf(this.a0.j(0))), true))), "", true, false, false);
                    } else {
                        ii2VarArr[0].e(of6.M0(2131754391, null), "", true, false, false);
                    }
                    ii2VarArr[0].setPadding(of6.a0 ? ol.M(16.0f) : ol.M(8.0f), 0, of6.a0 ? ol.M(8.0f) : ol.M(16.0f), 0);
                    linearLayout.addView(ii2VarArr[0], sye.o(-1, -2));
                    ii2VarArr[0].setOnClickListener(new qe(ii2VarArr, (byte) 3));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(of6.M0(2131754479, null), new x54(this, ii2VarArr, (byte) 7));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                showDialog(pdVar);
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
        cg5 cg5Var = this.h;
        if (cg5Var == null) {
            this.j0 = arrayList;
            this.k0 = z;
            this.l0 = z2;
            return;
        }
        tg5 tg5Var = this.Y;
        if (z) {
            if (tg5Var == null) {
                tg5 tg5Var2 = new tg5(getParentActivity(), "premium");
                this.Y = tg5Var2;
                this.h.a(tg5Var2);
                this.Y.setOnClickListener(this);
            }
        } else if (tg5Var != null) {
            cg5Var.c(tg5Var);
            this.Y = null;
        }
        tg5 tg5Var3 = this.Z;
        if (z2) {
            if (tg5Var3 == null) {
                tg5 tg5Var4 = new tg5(getParentActivity(), "miniApps");
                this.Z = tg5Var4;
                this.h.a(tg5Var4);
                this.Z.setOnClickListener(this);
            }
        } else if (tg5Var3 != null) {
            this.h.c(tg5Var3);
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
                tg5 tg5Var5 = new tg5(getParentActivity(), M0);
                this.h.a(tg5Var5);
                tg5Var5.setOnClickListener(this);
            }
        }
        lt4 lt4Var = this.h.d;
        AnimatorSet animatorSet = lt4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            lt4Var.a.setupEndValues();
            lt4Var.a.cancel();
        }
        ol.W3(this.n);
    }

    public final void u0(int i) {
        if (this.isPaused) {
            return;
        }
        ol.L(this.n, new en3((Object) this, i, (byte) 16));
    }

    public final void v0() {
        if (this.G == null) {
            return;
        }
        this.c.a(!this.a0.i(), true);
    }

    public final void w0() {
        jg5 jg5Var;
        l7 l7Var = this.f.r;
        if (l7Var == null) {
            return;
        }
        if (this.N == 2) {
            l7Var.setHint(of6.M0(2131754389, null));
            return;
        }
        if (this.S || ((jg5Var = this.w) != null && jg5Var.H == 0)) {
            l7Var.setHint(of6.M0(2131745484, null));
            return;
        }
        if (this.P || this.Q) {
            l7Var.setHint(of6.M0(2131745483, null));
        } else if (this.R) {
            l7Var.setHint(of6.M0(2131748030, null));
        } else {
            l7Var.setHint(of6.M0(2131745310, null));
        }
    }

    public final void x0() {
        boolean z = this.P;
        int i = this.N;
        boolean z2 = this.S;
        if (!z && !this.Q && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(of6.G(this.a0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.a0.i();
                int i3 = this.L;
                if (i2) {
                    this.actionBar.setSubtitle(of6.a0(null, null, 2131748362, of6.G(i3 + (this.R ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(of6.J0(this.a0.m(), "MembersCountSelected"), Integer.valueOf(this.a0.m()), Integer.valueOf(i3)));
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
            lc9 lc9Var = this.n;
            if (lc9Var != null) {
                lc9Var.E1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            cg5 cg5Var = this.h;
            if (cg5Var == null || cg5Var.getSpansContainer() == null) {
                return;
            }
            ViewGroup spansContainer = this.h.getSpansContainer();
            for (int i = 0; i < spansContainer.getChildCount(); i++) {
                View childAt = spansContainer.getChildAt(i);
                if (childAt instanceof tg5) {
                    childAt.invalidate();
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // a8d
    public final void Q() {
    }

    public void r0(HashSet hashSet) {
    }

    @Override // a8d
    public final void w() {
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
