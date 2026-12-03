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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class ng5 extends e implements as7, ta4, View.OnClickListener, a8d {
    public ss4 E;
    public boolean F;
    public b91 G;
    public final long H;
    public final long I;
    public TLRPC.ChatFull J;
    public bm6 K;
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
    public vg5 Y;
    public vg5 Z;
    public final byte a;
    public bm6 a0;
    public final ua4 b;
    public ArrayList b0;
    public final dn0 c;
    public vg5 c0;
    public po4 d;
    public int d0;
    public z81 e;
    public wb8 e0;
    public kt4 f;
    public boolean f0;
    public final HashSet g0;
    public eg5 h;
    public boolean h0;
    public boolean i0;
    public ArrayList j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public mc9 n;
    public int n0;
    public int o0;
    public final Rect p0;
    public final vs3 q0;
    public w86 r;
    public final c35 r0;
    public t8b s;
    public nnc s0;
    public final ArrayList t0;
    public final RectF u0;
    public final RectF v0;
    public lg5 w;
    public ig5 x;
    public hg5 y;

    public ng5(Bundle bundle) {
        super(bundle);
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        k63 k63Var = k63.h;
        this.b = new ua4(3, this, k63Var, 350L);
        this.c = new dn0(4, this, k63Var, 350L, false);
        this.a0 = new bm6();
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
            this.L = getMessagesController().n4.G3.f() - 1;
        } else {
            this.L = i2 == 0 ? getMessagesController().S2 : getMessagesController().R2;
        }
        if (i >= 31) {
            this.q0 = new vs3(false);
            this.r0 = new c35(null);
        } else {
            this.q0 = null;
            this.r0 = null;
        }
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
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
        kt4 kt4Var = this.f;
        ua4 ua4Var2 = this.b;
        kt4Var.setTranslationY(ua4Var2.f);
        k0();
        this.e.setTranslationY(pl.M(48.0f) + ua4Var2.f);
        this.d.invalidate();
        int paddingTop2 = this.n.getPaddingTop();
        if (paddingTop2 == paddingTop || ((dn0) this.e.c).f) {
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
            this.actionBar.setTitle(qf6.M0(2131752499, null));
        } else if (z4) {
            this.actionBar.setTitle(qf6.M0(2131748031, null));
        } else if (z) {
            long j = this.I;
            a aVar = this.actionBar;
            if (j != 0) {
                aVar.setTitle(qf6.M0(2131752499, null));
            } else {
                aVar.setTitle(qf6.M0(2131749246, null));
            }
        } else {
            int i2 = this.V;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i2 == 2) {
                    aVar2.setTitle(qf6.M0(2131750762, null));
                } else if (i2 == 1) {
                    aVar2.setTitle(qf6.M0(2131754254, null));
                } else {
                    aVar2.setTitle(qf6.M0(2131754252, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i2 == 2) {
                    aVar3.setTitle(qf6.M0(2131750686, null));
                } else if (i2 == 1) {
                    aVar3.setTitle(qf6.M0(2131748035, null));
                } else {
                    aVar3.setTitle(qf6.M0(2131748033, null));
                }
            } else {
                this.actionBar.setTitle(qf6.M0(i == 0 ? 2131748016 : 2131748032, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 23));
        this.f = new kt4(context, this.resourceProvider);
        byte b4 = 25;
        hd hdVar = new hd(b4, context, this);
        this.fragmentView = hdVar;
        hdVar.setFocusableInTouchMode(true);
        hdVar.setDescendantFocusability(131072);
        eg5 eg5Var = new eg5(this, context, this.currentAccount);
        this.h = eg5Var;
        eg5Var.setDelegate(new ag5(this, b));
        this.h.getSpansContainer().setOnClickListener(new bg5(this, b2));
        eg5 eg5Var2 = this.h;
        this.a0 = eg5Var2.b;
        this.b0 = eg5Var2.c;
        w0();
        this.f.r.setOnEditorActionListener(new j(this, (byte) 12));
        this.f.r.setOnKeyListener(new fg5(this, b));
        this.f.r.addTextChangedListener(new b7(this, b4));
        ArrayList arrayList = this.j0;
        if (arrayList != null) {
            t0(arrayList, this.k0, this.l0);
        }
        mn4 mn4Var = new mn4(context, null);
        mn4Var.setViewType(6);
        mn4Var.x = false;
        t8b t8bVar = new t8b(context, mn4Var, 1, null);
        this.s = t8bVar;
        t8bVar.addView(mn4Var);
        this.s.e(true, false);
        this.s.d.setText(qf6.M0(2131747885, null));
        this.r = new w86(1, false);
        mc9 mc9Var = new mc9(context, null);
        this.n = mc9Var;
        mc9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        mc9 mc9Var2 = this.n;
        lg5 lg5Var = new lg5(this, context);
        this.w = lg5Var;
        mc9Var2.setAdapter(lg5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        this.n.setVerticalScrollbarPosition(qf6.a0 ? 1 : 2);
        mc9 mc9Var3 = this.n;
        float f = -this.a;
        hdVar.addView(mc9Var3, sye.d(-1, -1.0f, es7.D1, 0.0f, f, 0.0f, f));
        hdVar.addView(this.s);
        this.n.setOnItemClickListener(new l0(this, context, (byte) 13));
        this.n.setOnScrollListener(new hq2(this, (byte) 18));
        mc9 mc9Var4 = this.n;
        mc9Var4.X1 = true;
        mc9Var4.Y1 = false;
        ss4 ss4Var = new ss4(this.resourceProvider, context, false);
        this.E = ss4Var;
        if (z2 || z3 || z) {
            ss4Var.c.setImageResource(R.drawable.floating_check);
        } else {
            ee0 ee0Var = new ee0(false);
            ee0Var.l = (short) 180;
            ee0Var.invalidateSelf();
            this.E.c.setImageDrawable(ee0Var);
        }
        if (!z4) {
            hdVar.addView(this.E, ss4.b());
        }
        this.E.setOnClickListener(new bg5(this, b3));
        this.E.e(this.F, false);
        this.E.setContentDescription(qf6.M0(2131747968, null));
        byte b5 = 3;
        if (z4) {
            this.G = new b91(this, context);
            View view = new View(context);
            uub.h(wtb.d7, this.resourceProvider, view);
            this.G.addView(view, sye.d(-1, 1.0f / pl.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(pl.M(14.0f), pl.M(14.0f), pl.M(14.0f), pl.M(14.0f));
            this.G.addView(linearLayout, sye.e(-1, -2, 87));
            b61 b61Var = new b61(this.resourceProvider, context, true);
            b61Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new no2(R.drawable.profile_phone, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) qf6.M0(2131749227, null));
            b61Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(b61Var, sye.q(-1, 48, 1.0f, es7.D1, 0, 0, 6, 0));
            b61Var.setOnClickListener(new bg5(this, b5));
            b61 b61Var2 = new b61(this.resourceProvider, context, true);
            b61Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new no2(R.drawable.profile_video, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) qf6.M0(2131749228, null));
            b61Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(b61Var2, sye.q(-1, 48, 1.0f, es7.D1, 6, 0, 0, 0));
            b61Var2.setOnClickListener(new bg5(this, (byte) 4));
            hdVar.addView(this.G, sye.e(-1, -2, 87));
            i0();
        }
        x0();
        po4 po4Var = new po4(this, context);
        this.d = po4Var;
        hdVar.addView(po4Var, sye.e(-1, 0, 48));
        hdVar.addView(this.actionBar);
        hdVar.addView(this.f, sye.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        hdVar.addView(this.h);
        mc9 mc9Var5 = this.n;
        Objects.requireNonNull(mc9Var5);
        this.s0 = new nnc(mc9Var5, hdVar, new dg5(mc9Var5, (byte) 0));
        this.n.H0(new cg5(this, b5));
        z81 z81Var = new z81(context, this.parentLayout);
        this.e = z81Var;
        ((dn0) z81Var.c).a(false, false);
        hdVar.addView(this.e, sye.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        View view2 = this.fragmentView;
        ag5 ag5Var = new ag5(this, b5);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(view2, ag5Var);
        return this.fragmentView;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.N) {
            lg5 lg5Var = this.w;
            if (lg5Var != null) {
                lg5Var.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == es7.R) {
                removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.n != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.n.getChildCount();
            int i3 = ah7.u5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.n.getChildAt(i4);
                if (childAt instanceof wg5) {
                    ((wg5) childAt).f(intValue);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void g0() {
        vs3 vs3Var;
        if (Build.VERSION.SDK_INT < 31 || (vs3Var = this.q0) == null) {
            return;
        }
        int M = pl.M(48.0f);
        int M2 = pl.M(48.0f) + this.d0;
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
        vs3Var.g((this.G == null || this.c.e <= 0.0f) ? 1 : 2, this.t0);
        vs3Var.e(this.s0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
        arrayList.add(new wub(this.n, 4, new Class[]{wg5.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.Ri));
        arrayList.add(new wub(this.n, 4, new Class[]{wg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.i7));
        arrayList.add(new wub(this.n, 4, new Class[]{wg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.j7));
        arrayList.add(new wub(this.n, 4, new Class[]{wg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.k7));
        arrayList.add(new wub(this.h.getSpansContainer(), 0, new Class[]{vg5.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ti));
        arrayList.add(new wub(this.h.getSpansContainer(), 0, new Class[]{vg5.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ui));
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
                            String M0 = qf6.M0(2131743365, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            qdVar.U = qf6.M0(2131746486, null);
                            alertDialog$Builder.j(qf6.M0(2131754201, null), new ag5(this, b));
                            alertDialog$Builder.g(qf6.M0(2131747294, null), new ag5(this, (byte) 2));
                            showDialog(qdVar);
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
        b91 b91Var = this.G;
        if (b91Var == null) {
            return;
        }
        float f = this.c.e;
        b91Var.setTranslationY((1.0f - f) * pl.M(12.0f));
        this.G.setAlpha(f);
        this.G.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        ss4 ss4Var = this.E;
        if (ss4Var != null) {
            ss4Var.setTranslationY(-Math.max(this.n0, this.o0));
        }
    }

    public final void k0() {
        if (this.n.d1()) {
            this.n.setClipBounds(null);
            return;
        }
        int M = (int) ((pl.M(76.0f) + this.n0) * this.c.e);
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + pl.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int x = x07.x(b, this.n.getMeasuredHeight(), M);
        Rect rect = this.p0;
        rect.set(0, measuredHeight, measuredWidth, x);
        this.n.setClipBounds(rect);
    }

    public final void l0() {
        int M = this.R ? pl.M(76.0f) : 0;
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + pl.M(r3 + 48) + ((int) this.b.f), 0, pl.M(this.a) + this.n0 + M);
        this.s.setPadding(0, 0, 0, this.n0);
    }

    public final void m0() {
        long j;
        int childCount = this.n.getChildCount();
        byte b = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof wg5) {
                wg5 wg5Var = (wg5) childAt;
                Object object = wg5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    if (object instanceof String) {
                        String str = (String) object;
                        if ("premium".equalsIgnoreCase(str)) {
                            wg5Var.c(this.Y != null, true);
                            wg5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            wg5Var.c(this.Z != null, true);
                            wg5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    bm6 bm6Var = this.K;
                    if (bm6Var == null || bm6Var.h(j) < 0) {
                        wg5Var.c(this.a0.h(j) >= 0, true);
                        wg5Var.setCheckBoxEnabled(true);
                    } else {
                        wg5Var.c(true, false);
                        wg5Var.setCheckBoxEnabled(false);
                    }
                }
            } else if (childAt instanceof i95) {
                this.n.getClass();
                if (RecyclerView.S(childAt) == this.w.w) {
                    ((i95) childAt).a((this.Y == null && this.a0.i()) ? "" : qf6.M0(2131751414, null), new bg5(this, b));
                }
            }
        }
    }

    public final void n0(Canvas canvas, RectF rectF, Paint paint) {
        c35 c35Var;
        canvas.drawRect(rectF, paint);
        if (Build.VERSION.SDK_INT < 29 || !mka.f() || (c35Var = this.r0) == null) {
            return;
        }
        c35Var.e(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
        int alpha = paint.getAlpha();
        paint.setAlpha(es7.H2);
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
        vg5 vg5Var = (vg5) view;
        if (vg5Var.E) {
            this.c0 = null;
            this.h.c(vg5Var);
            x0();
            m0();
            return;
        }
        vg5 vg5Var2 = this.c0;
        if (vg5Var2 != null) {
            vg5Var2.a();
        }
        this.c0 = vg5Var;
        vg5Var.b();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, es7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, es7.R);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, es7.R);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            kt4 kt4Var = this.f;
            if (kt4Var != null) {
                kt4Var.updateColors();
            }
            ss4 ss4Var = this.E;
            if (ss4Var != null) {
                ss4Var.updateColors();
            }
            y0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // a8d
    public final void p(d9d d9dVar) {
        this.o0 = d9dVar.a.f(8).d;
        j0();
    }

    public final void p0(Context context, View view, int i) {
        long j;
        lg5 lg5Var = this.w;
        byte b = 0;
        if (i == lg5Var.x) {
            int i2 = this.currentAccount;
            stb stbVar = this.resourceProvider;
            cg5 cg5Var = new cg5(this, b);
            qd qdVar = new qd(3, null, context);
            qdVar.q(500L);
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(createconferencecall, new dv0(i2, (Object) qdVar, (Object) context, (Object) stbVar, (Object) cg5Var, (byte) 1));
            return;
        }
        long j2 = this.I;
        if (i == 0 && lg5Var.G != 0 && !lg5Var.n) {
            wb8 wb8Var = new wb8(context, this, this.J, this.H, j2 != 0);
            this.e0 = wb8Var;
            showDialog(wb8Var);
            return;
        }
        if (view instanceof wg5) {
            wg5 wg5Var = (wg5) view;
            if (wg5Var.r) {
                vg5 vg5Var = this.Y;
                if (vg5Var == null) {
                    vg5 vg5Var2 = new vg5(this.f.r.getContext(), "premium");
                    this.Y = vg5Var2;
                    this.h.a(vg5Var2);
                    this.Y.setOnClickListener(this);
                } else {
                    this.h.c(vg5Var);
                    this.Y = null;
                }
                m0();
                return;
            }
            if (wg5Var.s) {
                vg5 vg5Var3 = this.Z;
                if (vg5Var3 == null) {
                    vg5 vg5Var4 = new vg5(this.f.r.getContext(), "miniapps");
                    this.Z = vg5Var4;
                    this.h.a(vg5Var4);
                    this.Z.setOnClickListener(this);
                } else {
                    this.h.c(vg5Var3);
                    this.Z = null;
                }
                m0();
                return;
            }
            Object object = wg5Var.getObject();
            boolean z = object instanceof TLRPC.User;
            if (z) {
                j = ((TLRPC.User) object).id;
            } else if (!(object instanceof TLRPC.Chat)) {
                return;
            } else {
                j = -((TLRPC.Chat) object).id;
            }
            bm6 bm6Var = this.K;
            if (bm6Var == null || bm6Var.h(j) < 0) {
                if (wg5Var.P) {
                    int i3 = -this.m0;
                    this.m0 = i3;
                    pl.C3(i3, wg5Var, null);
                    wx0.E.a();
                    String r = j >= 0 ? mhc.r(ah7.s1(this.currentAccount).X1(Long.valueOf(j))) : "";
                    (ah7.s1(this.currentAccount).N3() ? c41.b0(this).Q(R.raw.star_premium_2, 36, pl.U2(qf6.a0(null, null, 2131743399, r))) : c41.b0(this).K(R.raw.star_premium_2, pl.U2(qf6.a0(null, null, 2131743399, r)), qf6.M0(2131743398, null), new cg5(this, (byte) 2))).j();
                    return;
                }
                vg5 vg5Var5 = (vg5) this.a0.f(j);
                if (vg5Var5 != null) {
                    this.h.c(vg5Var5);
                } else {
                    int i4 = this.L;
                    if (i4 != 0 && this.a0.m() == i4) {
                        return;
                    }
                    if (this.N == 0 && this.a0.m() == getMessagesController().Q2) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = qf6.M0(R.string.AppName, null);
                        qd qdVar2 = alertDialog$Builder.a;
                        qdVar2.S = M0;
                        qdVar2.U = qf6.M0(2131745007, null);
                        alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                        showDialog(qdVar2);
                        return;
                    }
                    if (z) {
                        TLRPC.User user = (TLRPC.User) object;
                        if (this.S && user.bot) {
                            if (j2 != 0) {
                                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                boolean w = oe2.w(4, M02);
                                qd qdVar3 = alertDialog$Builder2.a;
                                if (w) {
                                    qdVar3.S = qf6.M0(2131754454, null);
                                    qdVar3.U = qf6.M0(2131754453, null);
                                    alertDialog$Builder2.j(qf6.M0(2131754459, null), new y54(this, user, (byte) 6));
                                    alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                                } else {
                                    qdVar3.U = qf6.M0(2131752539, null);
                                    alertDialog$Builder2.j(qf6.M0(2131747545, null), null);
                                }
                                showDialog(qdVar3);
                                return;
                            }
                            if (user.bot_nochats) {
                                try {
                                    c41.b0(this).t(qf6.M0(2131753093, null), null).j();
                                    return;
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                    return;
                                }
                            }
                        }
                        getMessagesController().j4(user, !this.U, false);
                    } else if (object instanceof TLRPC.Chat) {
                        getMessagesController().b4((TLRPC.Chat) object, !this.U);
                    }
                    vg5 vg5Var6 = new vg5(this.f.r.getContext(), object);
                    this.h.a(vg5Var6);
                    vg5Var6.setOnClickListener(this);
                }
                x0();
                if (this.U || this.T) {
                    pl.G3(this.f.r);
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
        hg5 hg5Var = this.y;
        if (hg5Var != null) {
            hg5Var.g(i, arrayList);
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
                    ah7 messagesController = getMessagesController();
                    messagesController.getClass();
                    if (!arrayList.isEmpty()) {
                        TLRPC.TL_channels_inviteToChannel tL_channels_inviteToChannel = new TLRPC.TL_channels_inviteToChannel();
                        tL_channels_inviteToChannel.channel = messagesController.h1(j);
                        tL_channels_inviteToChannel.users = arrayList;
                        messagesController.getConnectionsManager().sendRequest(tL_channels_inviteToChannel, new qc7((Object) messagesController, (Object) tL_channels_inviteToChannel, j, (byte) 7));
                    }
                    getNotificationCenter().k(es7.s, new Object[0]);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", j);
                    bundle.putBoolean("just_created_chat", true);
                    presentFragment(new cw1(bundle), true);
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
                        ig5 ig5Var = this.x;
                        if (ig5Var != null) {
                            ig5Var.a(arrayList2, this.Y != null, this.Z != null);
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
                    presentFragment(new tg5(bundle2));
                    return true;
                }
            } else if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String G = qf6.G(this.a0.m(), "AddManyMembersAlertTitle", new Object[0]);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = G;
                StringBuilder sb = new StringBuilder();
                for (int i6 = 0; i6 < this.a0.m(); i6++) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.a0.j(i6)));
                    if (X1 != null) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append("**");
                        sb.append(jx2.m(0, X1.first_name, X1.last_name));
                        sb.append("**");
                    }
                }
                ah7 messagesController2 = getMessagesController();
                if (j == 0) {
                    j = this.I;
                }
                TLRPC.Chat M0 = messagesController2.M0(Long.valueOf(j));
                if (this.a0.m() > 5) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pl.U2(qf6.G(this.a0.m(), "AddManyMembersAlertNamesText", M0 != null ? M0.title : "")));
                    String format = String.format("%d", Integer.valueOf(this.a0.m()));
                    int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new zdc(pl.o()), indexOf, format.length() + indexOf, 33);
                    }
                    qdVar.U = spannableStringBuilder;
                } else {
                    qdVar.U = pl.U2(qf6.a0(null, null, 2131754392, sb, M0 != null ? M0.title : ""));
                }
                ji2[] ji2VarArr = new ji2[1];
                if (!oe2.T(M0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    ji2 ji2Var = new ji2(1, this.resourceProvider, getParentActivity());
                    ji2VarArr[0] = ji2Var;
                    ji2Var.setBackground(wtb.L0(false));
                    ji2VarArr[0].setMultiline(true);
                    if (this.a0.m() == 1) {
                        ji2VarArr[0].e(pl.U2(qf6.a0(null, null, 2131754386, mhc.k(getMessagesController().X1(Long.valueOf(this.a0.j(0))), true))), "", true, false, false);
                    } else {
                        ji2VarArr[0].e(qf6.M0(2131754391, null), "", true, false, false);
                    }
                    ji2VarArr[0].setPadding(qf6.a0 ? pl.M(16.0f) : pl.M(8.0f), 0, qf6.a0 ? pl.M(8.0f) : pl.M(16.0f), 0);
                    linearLayout.addView(ji2VarArr[0], sye.o(-1, -2));
                    ji2VarArr[0].setOnClickListener(new re(ji2VarArr, (byte) 3));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(qf6.M0(2131754479, null), new y54(this, ji2VarArr, (byte) 7));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                showDialog(qdVar);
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
        eg5 eg5Var = this.h;
        if (eg5Var == null) {
            this.j0 = arrayList;
            this.k0 = z;
            this.l0 = z2;
            return;
        }
        vg5 vg5Var = this.Y;
        if (z) {
            if (vg5Var == null) {
                vg5 vg5Var2 = new vg5(getParentActivity(), "premium");
                this.Y = vg5Var2;
                this.h.a(vg5Var2);
                this.Y.setOnClickListener(this);
            }
        } else if (vg5Var != null) {
            eg5Var.c(vg5Var);
            this.Y = null;
        }
        vg5 vg5Var3 = this.Z;
        if (z2) {
            if (vg5Var3 == null) {
                vg5 vg5Var4 = new vg5(getParentActivity(), "miniApps");
                this.Z = vg5Var4;
                this.h.a(vg5Var4);
                this.Z.setOnClickListener(this);
            }
        } else if (vg5Var3 != null) {
            this.h.c(vg5Var3);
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
                vg5 vg5Var5 = new vg5(getParentActivity(), M0);
                this.h.a(vg5Var5);
                vg5Var5.setOnClickListener(this);
            }
        }
        nt4 nt4Var = this.h.d;
        AnimatorSet animatorSet = nt4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            nt4Var.a.setupEndValues();
            nt4Var.a.cancel();
        }
        pl.X3(this.n);
    }

    public final void u0(int i) {
        if (this.isPaused) {
            return;
        }
        pl.L(this.n, new fn3((Object) this, i, (byte) 16));
    }

    public final void v0() {
        if (this.G == null) {
            return;
        }
        this.c.a(!this.a0.i(), true);
    }

    public final void w0() {
        lg5 lg5Var;
        l7 l7Var = this.f.r;
        if (l7Var == null) {
            return;
        }
        if (this.N == 2) {
            l7Var.setHint(qf6.M0(2131754389, null));
            return;
        }
        if (this.S || ((lg5Var = this.w) != null && lg5Var.H == 0)) {
            l7Var.setHint(qf6.M0(2131745482, null));
            return;
        }
        if (this.P || this.Q) {
            l7Var.setHint(qf6.M0(2131745481, null));
        } else if (this.R) {
            l7Var.setHint(qf6.M0(2131748030, null));
        } else {
            l7Var.setHint(qf6.M0(2131745308, null));
        }
    }

    public final void x0() {
        boolean z = this.P;
        int i = this.N;
        boolean z2 = this.S;
        if (!z && !this.Q && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(qf6.G(this.a0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.a0.i();
                int i3 = this.L;
                if (i2) {
                    this.actionBar.setSubtitle(qf6.a0(null, null, 2131748362, qf6.G(i3 + (this.R ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(qf6.J0(this.a0.m(), "MembersCountSelected"), Integer.valueOf(this.a0.m()), Integer.valueOf(i3)));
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
            mc9 mc9Var = this.n;
            if (mc9Var != null) {
                mc9Var.E1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            eg5 eg5Var = this.h;
            if (eg5Var == null || eg5Var.getSpansContainer() == null) {
                return;
            }
            ViewGroup spansContainer = this.h.getSpansContainer();
            for (int i = 0; i < spansContainer.getChildCount(); i++) {
                View childAt = spansContainer.getChildAt(i);
                if (childAt instanceof vg5) {
                    childAt.invalidate();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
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

    @Override // ta4
    public final void G(float f, int i) {
    }
}
