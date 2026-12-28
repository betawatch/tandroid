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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class jj5 extends e implements uv7, kc4, View.OnClickListener, dzf {
    public qu4 H;
    public boolean I;
    public u91 J;
    public final long K;
    public final long L;
    public vub M;
    public xo6 N;
    public final int O;
    public String P;
    public final int Q;
    public final boolean R;
    public final boolean S;
    public final boolean T;
    public final boolean U;
    public final boolean V;
    public boolean W;
    public boolean X;
    public final int Y;
    public final boolean Z;
    public final byte a;
    public final boolean a0;
    public final lc4 b;
    public pj5 b0;
    public final fo0 c;
    public pj5 c0;
    public zc d;
    public xo6 d0;
    public t91 e;
    public ArrayList e0;
    public iv4 f;
    public pj5 f0;
    public int g0;
    public bj5 h;
    public jf8 h0;
    public boolean i0;
    public final HashSet j0;
    public boolean k0;
    public boolean l0;
    public ArrayList m0;
    public kf9 n;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public tb6 r;
    public int r0;
    public zab s;
    public final Rect s0;
    public final iu3 t0;
    public final d75 u0;
    public ief v0;
    public hj5 w;
    public final ArrayList w0;
    public ej5 x;
    public final RectF x0;
    public dj5 y;
    public final RectF y0;

    public jj5(Bundle bundle) {
        super(bundle);
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        h63 h63Var = h63.h;
        this.b = new lc4(3, this, h63Var, 350L);
        this.c = new fo0(4, this, h63Var, 350L, false);
        this.d0 = new xo6();
        this.e0 = new ArrayList();
        this.j0 = new HashSet();
        this.p0 = -4;
        this.s0 = new Rect();
        ArrayList arrayList = new ArrayList(2);
        this.w0 = arrayList;
        RectF rectF = new RectF();
        this.x0 = rectF;
        RectF rectF2 = new RectF();
        this.y0 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        int i2 = bundle.getInt("chatType", 0);
        this.Q = i2;
        this.R = bundle.getBoolean("forImport", false);
        boolean z = bundle.getBoolean("isAlwaysShare", false);
        this.S = z;
        boolean z2 = bundle.getBoolean("isNeverShare", false);
        this.T = z2;
        boolean z3 = bundle.getBoolean("isCall", false);
        this.U = z3;
        boolean z4 = bundle.getBoolean("addToGroup", false);
        this.V = z4;
        this.Y = bundle.getInt("chatAddType", 0);
        this.Z = bundle.getBoolean("allowPremium", false);
        this.a0 = bundle.getBoolean("allowMiniapps", false);
        this.K = bundle.getLong("chatId");
        this.L = bundle.getLong("channelId");
        if (z || z2 || z4) {
            this.O = 0;
        } else if (z3) {
            this.O = getMessagesController().r4.M3.f() - 1;
        } else {
            this.O = i2 == 0 ? getMessagesController().V2 : getMessagesController().U2;
        }
        if (i >= 31) {
            this.t0 = new iu3(false);
            this.u0 = new d75(null);
        } else {
            this.t0 = null;
            this.u0 = null;
        }
    }

    public final boolean A0() {
        boolean i = this.d0.i();
        boolean z = this.V;
        int i2 = this.Q;
        if (!i || i2 == 2 || !z) {
            long j = this.K;
            if (!z) {
                if (i2 == 2) {
                    ArrayList<b9c> arrayList = new ArrayList<>();
                    for (int i3 = 0; i3 < this.d0.m(); i3++) {
                        arrayList.add(getMessagesController().u1(getMessagesController().b2(Long.valueOf(this.d0.j(i3)))));
                    }
                    gj7 messagesController = getMessagesController();
                    messagesController.getClass();
                    if (!arrayList.isEmpty()) {
                        brd brdVar = new brd();
                        brdVar.channel = messagesController.j1(j);
                        brdVar.users = arrayList;
                        messagesController.getConnectionsManager().sendRequest(brdVar, new xe7((Object) messagesController, (Object) brdVar, j, (byte) 8));
                    }
                    getNotificationCenter().k(yv7.s, new Object[0]);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", j);
                    bundle.putBoolean("just_created_chat", true);
                    presentFragment(new yv1(bundle), true);
                    return true;
                }
                if (this.I) {
                    if (z) {
                        y0(0);
                        return true;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < this.d0.m(); i4++) {
                        arrayList2.add(Long.valueOf(this.d0.j(i4)));
                    }
                    if (this.S || this.T) {
                        ej5 ej5Var = this.x;
                        if (ej5Var != null) {
                            ej5Var.a(arrayList2, this.b0 != null, this.c0 != null);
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
                    bundle2.putBoolean("forImport", this.R);
                    presentFragment(new nj5(bundle2));
                    return true;
                }
            } else if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String G = ki6.G(this.d0.m(), "AddManyMembersAlertTitle", new Object[0]);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = G;
                StringBuilder sb = new StringBuilder();
                for (int i6 = 0; i6 < this.d0.m(); i6++) {
                    qzc b2 = getMessagesController().b2(Long.valueOf(this.d0.j(i6)));
                    if (b2 != null) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append("**");
                        sb.append(hx2.m(0, b2.first_name, b2.last_name));
                        sb.append("**");
                    }
                }
                gj7 messagesController2 = getMessagesController();
                if (j == 0) {
                    j = this.L;
                }
                tub O0 = messagesController2.O0(Long.valueOf(j));
                if (this.d0.m() > 5) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nm.X2(ki6.G(this.d0.m(), "AddManyMembersAlertNamesText", O0 != null ? O0.title : "")));
                    String format = String.format("%d", Integer.valueOf(this.d0.m()));
                    int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new a3f(nm.o()), indexOf, format.length() + indexOf, 33);
                    }
                    zeVar.X = spannableStringBuilder;
                } else {
                    zeVar.X = nm.X2(ki6.a0(null, null, 2131754392, sb, O0 != null ? O0.title : ""));
                }
                ni2[] ni2VarArr = new ni2[1];
                if (!pe2.T(O0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    ni2 ni2Var = new ni2(1, this.resourceProvider, getParentActivity());
                    ni2VarArr[0] = ni2Var;
                    ni2Var.setBackground(aje.L0(false));
                    ni2VarArr[0].setMultiline(true);
                    if (this.d0.m() == 1) {
                        ni2VarArr[0].e(nm.X2(ki6.a0(null, null, 2131754386, n6f.k(getMessagesController().b2(Long.valueOf(this.d0.j(0))), true))), "", true, false, false);
                    } else {
                        ni2VarArr[0].e(ki6.M0(2131754391, null), "", true, false, false);
                    }
                    ni2VarArr[0].setPadding(ki6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, ki6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                    linearLayout.addView(ni2VarArr[0], nqh.o(-1, -2));
                    ni2VarArr[0].setOnClickListener(new si(ni2VarArr, (byte) 3));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(ki6.M0(2131754479, null), new ix3(this, ni2VarArr, (byte) 10));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                showDialog(zeVar);
                return true;
            }
        }
        return false;
    }

    public final void B0(ArrayList arrayList, boolean z, boolean z2) {
        HashSet hashSet = this.j0;
        hashSet.clear();
        hashSet.addAll(arrayList);
        this.k0 = z;
        this.l0 = z2;
        bj5 bj5Var = this.h;
        if (bj5Var == null) {
            this.m0 = arrayList;
            this.n0 = z;
            this.o0 = z2;
            return;
        }
        pj5 pj5Var = this.b0;
        if (z) {
            if (pj5Var == null) {
                pj5 pj5Var2 = new pj5(getParentActivity(), "premium");
                this.b0 = pj5Var2;
                this.h.a(pj5Var2);
                this.b0.setOnClickListener(this);
            }
        } else if (pj5Var != null) {
            bj5Var.c(pj5Var);
            this.b0 = null;
        }
        pj5 pj5Var3 = this.c0;
        if (z2) {
            if (pj5Var3 == null) {
                pj5 pj5Var4 = new pj5(getParentActivity(), "miniApps");
                this.c0 = pj5Var4;
                this.h.a(pj5Var4);
                this.c0.setOnClickListener(this);
            }
        } else if (pj5Var3 != null) {
            this.h.c(pj5Var3);
            this.c0 = null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Long l = (Long) obj;
            long longValue = l.longValue();
            Object O0 = longValue < 0 ? getMessagesController().O0(Long.valueOf(-longValue)) : getMessagesController().b2(l);
            if (O0 != null) {
                pj5 pj5Var5 = new pj5(getParentActivity(), O0);
                this.h.a(pj5Var5);
                pj5Var5.setOnClickListener(this);
            }
        }
        lv4 lv4Var = this.h.d;
        AnimatorSet animatorSet = lv4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            lv4Var.a.setupEndValues();
            lv4Var.a.cancel();
        }
        nm.a4(this.n);
    }

    public final void C0(int i) {
        if (this.isPaused) {
            return;
        }
        nm.L(this.n, new k23((Object) this, i, (byte) 16));
    }

    public final void D0() {
        if (this.J == null) {
            return;
        }
        this.c.a(!this.d0.i(), true);
    }

    public final void E0() {
        hj5 hj5Var;
        l7 l7Var = this.f.r;
        if (l7Var == null) {
            return;
        }
        if (this.Q == 2) {
            l7Var.setHint(ki6.M0(2131754389, null));
            return;
        }
        if (this.V || ((hj5Var = this.w) != null && hj5Var.K == 0)) {
            l7Var.setHint(ki6.M0(2131745331, null));
            return;
        }
        if (this.S || this.T) {
            l7Var.setHint(ki6.M0(2131745330, null));
        } else if (this.U) {
            l7Var.setHint(ki6.M0(2131747921, null));
        } else {
            l7Var.setHint(ki6.M0(2131745151, null));
        }
    }

    public final void F0() {
        boolean z = this.S;
        int i = this.Q;
        boolean z2 = this.V;
        if (!z && !this.T && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(ki6.G(this.d0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.d0.i();
                int i3 = this.O;
                if (i2) {
                    this.actionBar.setSubtitle(ki6.a0(null, null, 2131748258, ki6.G(i3 + (this.U ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(ki6.J0(this.d0.m(), "MembersCountSelected"), Integer.valueOf(this.d0.m()), Integer.valueOf(i3)));
                }
            }
        }
        if (i == 2 || !z2) {
            return;
        }
        if (this.I && this.e0.isEmpty()) {
            this.H.e(false, true);
            this.I = false;
        } else {
            if (this.I || this.e0.isEmpty()) {
                return;
            }
            this.H.e(true, true);
            this.I = true;
        }
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i != 3) {
            if (i == 4) {
                q0();
                s0();
                return;
            }
            return;
        }
        int paddingTop = this.n.getPaddingTop();
        t0();
        iv4 iv4Var = this.f;
        lc4 lc4Var2 = this.b;
        iv4Var.setTranslationY(lc4Var2.f);
        s0();
        this.e.setTranslationY(nm.M(48.0f) + lc4Var2.f);
        this.d.invalidate();
        int paddingTop2 = this.n.getPaddingTop();
        if (paddingTop2 == paddingTop || ((fo0) this.e.c).f) {
            return;
        }
        this.n.scrollBy(0, paddingTop - paddingTop2);
    }

    public final void G0() {
        try {
            kf9 kf9Var = this.n;
            if (kf9Var != null) {
                kf9Var.F1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            bj5 bj5Var = this.h;
            if (bj5Var == null || bj5Var.getSpansContainer() == null) {
                return;
            }
            ViewGroup spansContainer = this.h.getSpansContainer();
            for (int i = 0; i < spansContainer.getChildCount(); i++) {
                View childAt = spansContainer.getChildAt(i);
                if (childAt instanceof pj5) {
                    childAt.invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // dzf
    public final View Y() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.Ki));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.h6));
        hashSet.add(Integer.valueOf(aje.Ji));
        hashSet.add(Integer.valueOf(aje.Ii));
        hashSet.add(Integer.valueOf(aje.Y6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return p0(true);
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
        this.X = false;
        this.W = false;
        this.e0.clear();
        this.d0.b();
        this.f0 = null;
        boolean z = this.V;
        byte b2 = 1;
        int i = this.Q;
        byte b3 = 2;
        if (i == 2) {
            this.I = true;
        } else {
            this.I = !z;
        }
        this.actionBar.setBackgroundColor(0);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        boolean isEmpty = TextUtils.isEmpty(this.P);
        boolean z2 = this.T;
        boolean z3 = this.S;
        boolean z4 = this.U;
        if (!isEmpty) {
            this.actionBar.setTitle(this.P);
        } else if (i == 2) {
            this.actionBar.setTitle(ki6.M0(2131752469, null));
        } else if (z4) {
            this.actionBar.setTitle(ki6.M0(2131747922, null));
        } else if (z) {
            long j = this.L;
            a aVar = this.actionBar;
            if (j != 0) {
                aVar.setTitle(ki6.M0(2131752469, null));
            } else {
                aVar.setTitle(ki6.M0(2131749142, null));
            }
        } else {
            int i2 = this.Y;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i2 == 2) {
                    aVar2.setTitle(ki6.M0(2131750728, null));
                } else if (i2 == 1) {
                    aVar2.setTitle(ki6.M0(2131754222, null));
                } else {
                    aVar2.setTitle(ki6.M0(2131754220, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i2 == 2) {
                    aVar3.setTitle(ki6.M0(2131750652, null));
                } else if (i2 == 1) {
                    aVar3.setTitle(ki6.M0(2131747926, null));
                } else {
                    aVar3.setTitle(ki6.M0(2131747924, null));
                }
            } else {
                this.actionBar.setTitle(ki6.M0(i == 0 ? 2131747907 : 2131747923, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 24));
        this.f = new iv4(context, this.resourceProvider);
        ie ieVar = new ie((byte) 28, context, (Object) this);
        this.fragmentView = ieVar;
        ieVar.setFocusableInTouchMode(true);
        ieVar.setDescendantFocusability(131072);
        bj5 bj5Var = new bj5(this, context, this.currentAccount);
        this.h = bj5Var;
        bj5Var.setDelegate(new xi5(this, b));
        this.h.getSpansContainer().setOnClickListener(new yi5(this, b2));
        bj5 bj5Var2 = this.h;
        this.d0 = bj5Var2.b;
        this.e0 = bj5Var2.c;
        E0();
        this.f.r.setOnEditorActionListener(new s6(this, (byte) 14));
        this.f.r.setOnKeyListener(new cj5(this, b));
        this.f.r.addTextChangedListener(new h25(this, b3));
        ArrayList arrayList = this.m0;
        if (arrayList != null) {
            B0(arrayList, this.n0, this.o0);
        }
        kp4 kp4Var = new kp4(context, null);
        kp4Var.setViewType(6);
        kp4Var.x = false;
        zab zabVar = new zab(context, kp4Var, 1, null);
        this.s = zabVar;
        zabVar.addView(kp4Var);
        this.s.e(true, false);
        this.s.d.setText(ki6.M0(2131747736, null));
        this.r = new tb6(1, false);
        kf9 kf9Var = new kf9(context, null);
        this.n = kf9Var;
        kf9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        kf9 kf9Var2 = this.n;
        hj5 hj5Var = new hj5(this, context);
        this.w = hj5Var;
        kf9Var2.setAdapter(hj5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        this.n.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        kf9 kf9Var3 = this.n;
        float f = -this.a;
        ieVar.addView(kf9Var3, nqh.d(-1, -1.0f, yv7.D1, 0.0f, f, 0.0f, f));
        ieVar.addView(this.s);
        this.n.setOnItemClickListener(new k0(this, context, (byte) 13));
        this.n.setOnScrollListener(new eq2(this, (byte) 20));
        kf9 kf9Var4 = this.n;
        kf9Var4.a2 = true;
        kf9Var4.b2 = false;
        qu4 qu4Var = new qu4(this.resourceProvider, context, false);
        this.H = qu4Var;
        if (z2 || z3 || z) {
            qu4Var.c.setImageResource(R.drawable.floating_check);
        } else {
            ff0 ff0Var = new ff0(false);
            ff0Var.l = (short) 180;
            ff0Var.invalidateSelf();
            this.H.c.setImageDrawable(ff0Var);
        }
        if (!z4) {
            ieVar.addView(this.H, qu4.b());
        }
        this.H.setOnClickListener(new yi5(this, b3));
        this.H.e(this.I, false);
        this.H.setContentDescription(ki6.M0(2131747819, null));
        byte b4 = 3;
        if (z4) {
            this.J = new u91(this, context);
            View view = new View(context);
            cke.h(aje.X6, this.resourceProvider, view);
            this.J.addView(view, nqh.d(-1, 1.0f / nm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(nm.M(14.0f), nm.M(14.0f), nm.M(14.0f), nm.M(14.0f));
            this.J.addView(linearLayout, nqh.e(-1, -2, 87));
            v61 v61Var = new v61(this.resourceProvider, context, true);
            v61Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new so2(R.drawable.profile_phone, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ki6.M0(2131749123, null));
            v61Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(v61Var, nqh.q(-1, 48, 1.0f, yv7.D1, 0, 0, 6, 0));
            v61Var.setOnClickListener(new yi5(this, b4));
            v61 v61Var2 = new v61(this.resourceProvider, context, true);
            v61Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new so2(R.drawable.profile_video, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) ki6.M0(2131749124, null));
            v61Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(v61Var2, nqh.q(-1, 48, 1.0f, yv7.D1, 6, 0, 0, 0));
            v61Var2.setOnClickListener(new yi5(this, (byte) 4));
            ieVar.addView(this.J, nqh.e(-1, -2, 87));
            q0();
        }
        F0();
        zc zcVar = new zc(this, context);
        this.d = zcVar;
        ieVar.addView(zcVar, nqh.e(-1, 0, 48));
        ieVar.addView(this.actionBar);
        ieVar.addView(this.f, nqh.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        ieVar.addView(this.h);
        kf9 kf9Var5 = this.n;
        Objects.requireNonNull(kf9Var5);
        this.v0 = new ief(kf9Var5, ieVar, new aj5(kf9Var5, (byte) 0));
        this.n.J0(new zi5(this, b4));
        t91 t91Var = new t91(context, this.parentLayout);
        this.e = t91Var;
        ((fo0) t91Var.c).a(false, false);
        ieVar.addView(this.e, nqh.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        View view2 = this.fragmentView;
        xi5 xi5Var = new xi5(this, b4);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(view2, xi5Var);
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.N) {
            hj5 hj5Var = this.w;
            if (hj5Var != null) {
                hj5Var.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == yv7.T) {
                removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.n != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.n.getChildCount();
            int i3 = gj7.A5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.n.getChildAt(i4);
                if (childAt instanceof qj5) {
                    ((qj5) childAt).f(intValue);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f7));
        arrayList.add(new eke(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.g7));
        arrayList.add(new eke(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.h7));
        arrayList.add(new eke(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.W6));
        arrayList.add(new eke(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b6));
        arrayList.add(new eke(this.n, 4, new Class[]{qj5.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.Ji));
        arrayList.add(new eke(this.n, 4, new Class[]{qj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.c7));
        arrayList.add(new eke(this.n, 4, new Class[]{qj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.d7));
        arrayList.add(new eke(this.n, 4, new Class[]{qj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.e7));
        arrayList.add(new eke(this.h.getSpansContainer(), 0, new Class[]{pj5.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Li));
        arrayList.add(new eke(this.h.getSpansContainer(), 0, new Class[]{pj5.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Mi));
        arrayList.add(new eke(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A6));
        arrayList.add(new eke(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.s6));
        if (this.h0 != null) {
            arrayList.addAll(new ArrayList());
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void o0() {
        iu3 iu3Var;
        if (Build.VERSION.SDK_INT < 31 || (iu3Var = this.t0) == null) {
            return;
        }
        int M = nm.M(48.0f);
        int M2 = nm.M(48.0f) + this.g0;
        float measuredWidth = this.fragmentView.getMeasuredWidth();
        float measuredHeight = this.actionBar.getMeasuredHeight() + M2;
        RectF rectF = this.x0;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        float f = -M;
        rectF.inset(0.0f, f);
        if (this.J != null) {
            float measuredHeight2 = this.fragmentView.getMeasuredHeight() - this.J.getMeasuredHeight();
            float measuredWidth2 = this.fragmentView.getMeasuredWidth();
            float measuredHeight3 = this.fragmentView.getMeasuredHeight();
            RectF rectF2 = this.y0;
            rectF2.set(0.0f, measuredHeight2, measuredWidth2, measuredHeight3);
            rectF2.inset(0.0f, f);
        }
        iu3Var.g((this.J == null || this.c.e <= 0.0f) ? 1 : 2, this.w0);
        iu3Var.e(this.v0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (p0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        pj5 pj5Var = (pj5) view;
        if (pj5Var.H) {
            this.f0 = null;
            this.h.c(pj5Var);
            F0();
            u0();
            return;
        }
        pj5 pj5Var2 = this.f0;
        if (pj5Var2 != null) {
            pj5Var2.a();
        }
        this.f0 = pj5Var;
        pj5Var.b();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yv7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, yv7.T);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yv7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yv7.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            iv4 iv4Var = this.f;
            if (iv4Var != null) {
                iv4Var.updateColors();
            }
            qu4 qu4Var = this.H;
            if (qu4Var != null) {
                qu4Var.updateColors();
            }
            G0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p0(boolean z) {
        boolean z2;
        byte b = 1;
        if (this.i0) {
            HashSet hashSet = new HashSet();
            for (int i = 0; i < this.d0.m(); i++) {
                hashSet.add(Long.valueOf(this.d0.j(i)));
            }
            boolean z3 = this.k0;
            boolean z4 = this.b0 == null;
            HashSet hashSet2 = this.j0;
            if (z3 != z4) {
                if (this.l0 != (this.c0 == null) && hashSet.size() == hashSet2.size()) {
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
                            String M0 = ki6.M0(2131743175, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            zeVar.X = ki6.M0(2131746336, null);
                            alertDialog$Builder.j(ki6.M0(2131754169, null), new xi5(this, b));
                            alertDialog$Builder.g(ki6.M0(2131747145, null), new xi5(this, (byte) 2));
                            showDialog(zeVar);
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

    public final void q0() {
        u91 u91Var = this.J;
        if (u91Var == null) {
            return;
        }
        float f = this.c.e;
        u91Var.setTranslationY((1.0f - f) * nm.M(12.0f));
        this.J.setAlpha(f);
        this.J.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // dzf
    public final void r(g0g g0gVar) {
        this.r0 = g0gVar.a.f(8).d;
        r0();
    }

    public final void r0() {
        qu4 qu4Var = this.H;
        if (qu4Var != null) {
            qu4Var.setTranslationY(-Math.max(this.q0, this.r0));
        }
    }

    public final void s0() {
        if (this.n.f1()) {
            this.n.setClipBounds(null);
            return;
        }
        int M = (int) ((nm.M(76.0f) + this.q0) * this.c.e);
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + nm.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int A = ss6.A(b, this.n.getMeasuredHeight(), M);
        Rect rect = this.s0;
        rect.set(0, measuredHeight, measuredWidth, A);
        this.n.setClipBounds(rect);
    }

    public final void t0() {
        int M = this.U ? nm.M(76.0f) : 0;
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + nm.M(r3 + 48) + ((int) this.b.f), 0, nm.M(this.a) + this.q0 + M);
        this.s.setPadding(0, 0, 0, this.q0);
    }

    public final void u0() {
        long j;
        int childCount = this.n.getChildCount();
        byte b = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof qj5) {
                qj5 qj5Var = (qj5) childAt;
                Object object = qj5Var.getObject();
                if (object instanceof qzc) {
                    j = ((qzc) object).id;
                } else if (object instanceof tub) {
                    j = -((tub) object).id;
                } else {
                    if (object instanceof String) {
                        String str = (String) object;
                        if ("premium".equalsIgnoreCase(str)) {
                            qj5Var.c(this.b0 != null, true);
                            qj5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            qj5Var.c(this.c0 != null, true);
                            qj5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    xo6 xo6Var = this.N;
                    if (xo6Var == null || xo6Var.h(j) < 0) {
                        qj5Var.c(this.d0.h(j) >= 0, true);
                        qj5Var.setCheckBoxEnabled(true);
                    } else {
                        qj5Var.c(true, false);
                        qj5Var.setCheckBoxEnabled(false);
                    }
                }
            } else if (childAt instanceof id5) {
                this.n.getClass();
                if (RecyclerView.U(childAt) == this.w.w) {
                    ((id5) childAt).a((this.b0 == null && this.d0.i()) ? "" : ki6.M0(2131751380, null), new yi5(this, b));
                }
            }
        }
    }

    public final void v0(Canvas canvas, RectF rectF, Paint paint) {
        d75 d75Var;
        canvas.drawRect(rectF, paint);
        if (!fna.f() || (d75Var = this.u0) == null) {
            return;
        }
        d75Var.n(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
        int alpha = paint.getAlpha();
        paint.setAlpha(yv7.H2);
        canvas.drawRect(rectF, paint);
        paint.setAlpha(alpha);
    }

    public final HashSet w0() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.d0.m(); i++) {
            hashSet.add(Long.valueOf(this.d0.j(i)));
        }
        return hashSet;
    }

    public final void x0(Context context, View view, int i) {
        long j;
        hj5 hj5Var = this.w;
        byte b = 0;
        if (i == hj5Var.x) {
            int i2 = this.currentAccount;
            wie wieVar = this.resourceProvider;
            zi5 zi5Var = new zi5(this, b);
            ze zeVar = new ze(3, null, context);
            zeVar.r(500L);
            n7e n7eVar = new n7e();
            n7eVar.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(n7eVar, new vv0(i2, (Object) zeVar, (Object) context, (Object) wieVar, (Object) zi5Var, (byte) 1));
            return;
        }
        long j2 = this.L;
        if (i == 0 && hj5Var.J != 0 && !hj5Var.n) {
            jf8 jf8Var = new jf8(context, this, this.M, this.K, j2 != 0);
            this.h0 = jf8Var;
            showDialog(jf8Var);
            return;
        }
        if (view instanceof qj5) {
            qj5 qj5Var = (qj5) view;
            if (qj5Var.r) {
                pj5 pj5Var = this.b0;
                if (pj5Var == null) {
                    pj5 pj5Var2 = new pj5(this.f.r.getContext(), "premium");
                    this.b0 = pj5Var2;
                    this.h.a(pj5Var2);
                    this.b0.setOnClickListener(this);
                } else {
                    this.h.c(pj5Var);
                    this.b0 = null;
                }
                u0();
                return;
            }
            if (qj5Var.s) {
                pj5 pj5Var3 = this.c0;
                if (pj5Var3 == null) {
                    pj5 pj5Var4 = new pj5(this.f.r.getContext(), "miniapps");
                    this.c0 = pj5Var4;
                    this.h.a(pj5Var4);
                    this.c0.setOnClickListener(this);
                } else {
                    this.h.c(pj5Var3);
                    this.c0 = null;
                }
                u0();
                return;
            }
            Object object = qj5Var.getObject();
            boolean z = object instanceof qzc;
            if (z) {
                j = ((qzc) object).id;
            } else if (!(object instanceof tub)) {
                return;
            } else {
                j = -((tub) object).id;
            }
            xo6 xo6Var = this.N;
            if (xo6Var == null || xo6Var.h(j) < 0) {
                if (qj5Var.S) {
                    int i3 = -this.p0;
                    this.p0 = i3;
                    nm.F3(i3, qj5Var, null);
                    oy0.H.a();
                    String r = j >= 0 ? n6f.r(gj7.w1(this.currentAccount).b2(Long.valueOf(j))) : "";
                    (gj7.w1(this.currentAccount).T3() ? u41.b0(this).Q(R.raw.star_premium_2, 36, nm.X2(ki6.a0(null, null, 2131743209, r))) : u41.b0(this).K(R.raw.star_premium_2, nm.X2(ki6.a0(null, null, 2131743209, r)), ki6.M0(2131743208, null), new zi5(this, (byte) 2))).j();
                    return;
                }
                pj5 pj5Var5 = (pj5) this.d0.f(j);
                if (pj5Var5 != null) {
                    this.h.c(pj5Var5);
                } else {
                    int i4 = this.O;
                    if (i4 != 0 && this.d0.m() == i4) {
                        return;
                    }
                    if (this.Q == 0 && this.d0.m() == getMessagesController().T2) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = ki6.M0(R.string.AppName, null);
                        ze zeVar2 = alertDialog$Builder.a;
                        zeVar2.V = M0;
                        zeVar2.X = ki6.M0(2131744821, null);
                        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                        showDialog(zeVar2);
                        return;
                    }
                    if (z) {
                        qzc qzcVar = (qzc) object;
                        if (this.V && qzcVar.bot) {
                            if (j2 != 0) {
                                tub O0 = getMessagesController().O0(Long.valueOf(j2));
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                boolean w = pe2.w(4, O0);
                                ze zeVar3 = alertDialog$Builder2.a;
                                if (w) {
                                    zeVar3.V = ki6.M0(2131754454, null);
                                    zeVar3.X = ki6.M0(2131754453, null);
                                    alertDialog$Builder2.j(ki6.M0(2131754459, null), new ix3(this, qzcVar, (byte) 9));
                                    alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                } else {
                                    zeVar3.X = ki6.M0(2131752509, null);
                                    alertDialog$Builder2.j(ki6.M0(2131747396, null), null);
                                }
                                showDialog(zeVar3);
                                return;
                            }
                            if (qzcVar.bot_nochats) {
                                try {
                                    u41.b0(this).t(ki6.M0(2131753063, null), null).j();
                                    return;
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                    return;
                                }
                            }
                        }
                        getMessagesController().p4(qzcVar, !this.X, false);
                    } else if (object instanceof tub) {
                        getMessagesController().h4((tub) object, !this.X);
                    }
                    pj5 pj5Var6 = new pj5(this.f.r.getContext(), object);
                    this.h.a(pj5Var6);
                    pj5Var6.setOnClickListener(this);
                }
                F0();
                if (this.X || this.W) {
                    nm.J3(this.f.r);
                } else {
                    u0();
                }
                if (this.f.r.length() > 0) {
                    this.f.r.setText((CharSequence) null);
                }
            }
        }
    }

    public final void y0(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.d0.m(); i2++) {
            arrayList.add(getMessagesController().b2(Long.valueOf(this.d0.j(i2))));
        }
        dj5 dj5Var = this.y;
        if (dj5Var != null) {
            dj5Var.g(i, arrayList);
        }
        finishFragment();
    }

    @Override // dzf
    public final void W() {
    }

    @Override // dzf
    public final void z() {
    }

    public void z0(HashSet hashSet) {
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
