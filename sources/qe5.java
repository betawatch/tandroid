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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class qe5 extends e implements fq7, s84, View.OnClickListener, iag {
    public jq4 H;
    public boolean I;
    public a10 J;
    public final long K;
    public final long L;
    public nlb M;
    public xj6 N;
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
    public final t84 b;
    public we5 b0;
    public final wn0 c;
    public we5 c0;
    public bd d;
    public xj6 d0;
    public c91 e;
    public ArrayList e0;
    public br4 f;
    public we5 f0;
    public int g0;
    public ie5 h;
    public n98 h0;
    public boolean i0;
    public final HashSet j0;
    public boolean k0;
    public boolean l0;
    public ArrayList m0;
    public a89 n;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public h66 r;
    public int r0;
    public r0b s;
    public final Rect s0;
    public final kr3 t0;
    public final o25 u0;
    public hqf v0;
    public oe5 w;
    public final ArrayList w0;
    public le5 x;
    public final RectF x0;
    public ke5 y;
    public final RectF y0;

    public qe5(Bundle bundle) {
        super(bundle);
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        q33 q33Var = q33.h;
        this.b = new t84(3, this, q33Var, 350L);
        this.c = new wn0(4, this, q33Var, 350L, false);
        this.d0 = new xj6();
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
            this.O = getMessagesController().r4.O3.f() - 1;
        } else {
            this.O = i2 == 0 ? getMessagesController().V2 : getMessagesController().U2;
        }
        if (i >= 31) {
            this.t0 = new kr3(false);
            this.u0 = new o25(null);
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
                    ArrayList<g6c> arrayList = new ArrayList<>();
                    for (int i3 = 0; i3 < this.d0.m(); i3++) {
                        arrayList.add(getMessagesController().u1(getMessagesController().b2(Long.valueOf(this.d0.j(i3)))));
                    }
                    rd7 messagesController = getMessagesController();
                    messagesController.getClass();
                    if (!arrayList.isEmpty()) {
                        d3e d3eVar = new d3e();
                        d3eVar.channel = messagesController.j1(j);
                        d3eVar.users = arrayList;
                        messagesController.getConnectionsManager().sendRequest(d3eVar, new r97((Object) messagesController, (Object) d3eVar, j, (byte) 8));
                    }
                    getNotificationCenter().k(jq7.s, new Object[0]);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", j);
                    bundle.putBoolean("just_created_chat", true);
                    presentFragment(new ku1(bundle), true);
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
                        le5 le5Var = this.x;
                        if (le5Var != null) {
                            le5Var.a(arrayList2, this.b0 != null, this.c0 != null);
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
                    presentFragment(new ue5(bundle2));
                    return true;
                }
            } else if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String G = md6.G(this.d0.m(), "AddManyMembersAlertTitle", new Object[0]);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = G;
                StringBuilder sb = new StringBuilder();
                for (int i6 = 0; i6 < this.d0.m(); i6++) {
                    w8d b2 = getMessagesController().b2(Long.valueOf(this.d0.j(i6)));
                    if (b2 != null) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append("**");
                        sb.append(wu2.m(0, b2.first_name, b2.last_name));
                        sb.append("**");
                    }
                }
                rd7 messagesController2 = getMessagesController();
                if (j == 0) {
                    j = this.L;
                }
                jlb O0 = messagesController2.O0(Long.valueOf(j));
                if (this.d0.m() > 5) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.X2(md6.G(this.d0.m(), "AddManyMembersAlertNamesText", O0 != null ? O0.title : "")));
                    String format = String.format("%d", Integer.valueOf(this.d0.m()));
                    int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new wef(pm.o()), indexOf, format.length() + indexOf, 33);
                    }
                    bfVar.X = spannableStringBuilder;
                } else {
                    bfVar.X = pm.X2(md6.a0(null, null, 2131754392, sb, O0 != null ? O0.title : ""));
                }
                gg2[] gg2VarArr = new gg2[1];
                if (!lc2.T(O0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    gg2 gg2Var = new gg2(1, this.resourceProvider, getParentActivity());
                    gg2VarArr[0] = gg2Var;
                    gg2Var.setBackground(eve.L0(false));
                    gg2VarArr[0].setMultiline(true);
                    if (this.d0.m() == 1) {
                        gg2VarArr[0].e(pm.X2(md6.a0(null, null, 2131754386, hif.k(getMessagesController().b2(Long.valueOf(this.d0.j(0))), true))), "", true, false, false);
                    } else {
                        gg2VarArr[0].e(md6.M0(2131754391, null), "", true, false, false);
                    }
                    gg2VarArr[0].setPadding(md6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, md6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                    linearLayout.addView(gg2VarArr[0], f2i.o(-1, -2));
                    gg2VarArr[0].setOnClickListener(new cg(gg2VarArr, (byte) 3));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(md6.M0(2131754479, null), new ju3(this, gg2VarArr, (byte) 10));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                showDialog(bfVar);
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
        ie5 ie5Var = this.h;
        if (ie5Var == null) {
            this.m0 = arrayList;
            this.n0 = z;
            this.o0 = z2;
            return;
        }
        we5 we5Var = this.b0;
        if (z) {
            if (we5Var == null) {
                we5 we5Var2 = new we5(getParentActivity(), "premium");
                this.b0 = we5Var2;
                this.h.a(we5Var2);
                this.b0.setOnClickListener(this);
            }
        } else if (we5Var != null) {
            ie5Var.c(we5Var);
            this.b0 = null;
        }
        we5 we5Var3 = this.c0;
        if (z2) {
            if (we5Var3 == null) {
                we5 we5Var4 = new we5(getParentActivity(), "miniApps");
                this.c0 = we5Var4;
                this.h.a(we5Var4);
                this.c0.setOnClickListener(this);
            }
        } else if (we5Var3 != null) {
            this.h.c(we5Var3);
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
                we5 we5Var5 = new we5(getParentActivity(), O0);
                this.h.a(we5Var5);
                we5Var5.setOnClickListener(this);
            }
        }
        er4 er4Var = this.h.d;
        AnimatorSet animatorSet = er4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            er4Var.a.setupEndValues();
            er4Var.a.cancel();
        }
        pm.a4(this.n);
    }

    public final void C0(int i) {
        if (this.isPaused) {
            return;
        }
        pm.L(this.n, new wz2((Object) this, i, (byte) 16));
    }

    public final void D0() {
        if (this.J == null) {
            return;
        }
        this.c.a(!this.d0.i(), true);
    }

    public final void E0() {
        oe5 oe5Var;
        n7 n7Var = this.f.r;
        if (n7Var == null) {
            return;
        }
        if (this.Q == 2) {
            n7Var.setHint(md6.M0(2131754389, null));
            return;
        }
        if (this.V || ((oe5Var = this.w) != null && oe5Var.K == 0)) {
            n7Var.setHint(md6.M0(2131745298, null));
            return;
        }
        if (this.S || this.T) {
            n7Var.setHint(md6.M0(2131745297, null));
        } else if (this.U) {
            n7Var.setHint(md6.M0(2131747888, null));
        } else {
            n7Var.setHint(md6.M0(2131745118, null));
        }
    }

    public final void F0() {
        boolean z = this.S;
        int i = this.Q;
        boolean z2 = this.V;
        if (!z && !this.T && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(md6.G(this.d0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.d0.i();
                int i3 = this.O;
                if (i2) {
                    this.actionBar.setSubtitle(md6.a0(null, null, 2131748225, md6.G(i3 + (this.U ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(md6.J0(this.d0.m(), "MembersCountSelected"), Integer.valueOf(this.d0.m()), Integer.valueOf(i3)));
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

    public final void G0() {
        try {
            a89 a89Var = this.n;
            if (a89Var != null) {
                a89Var.F1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            ie5 ie5Var = this.h;
            if (ie5Var == null || ie5Var.getSpansContainer() == null) {
                return;
            }
            ViewGroup spansContainer = this.h.getSpansContainer();
            for (int i = 0; i < spansContainer.getChildCount(); i++) {
                View childAt = spansContainer.getChildAt(i);
                if (childAt instanceof we5) {
                    childAt.invalidate();
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i != 3) {
            if (i == 4) {
                p0();
                s0();
                return;
            }
            return;
        }
        int paddingTop = this.n.getPaddingTop();
        t0();
        br4 br4Var = this.f;
        t84 t84Var2 = this.b;
        br4Var.setTranslationY(t84Var2.f);
        s0();
        this.e.setTranslationY(pm.M(48.0f) + t84Var2.f);
        this.d.invalidate();
        int paddingTop2 = this.n.getPaddingTop();
        if (paddingTop2 == paddingTop || ((wn0) this.e.c).f) {
            return;
        }
        this.n.scrollBy(0, paddingTop - paddingTop2);
    }

    @Override // iag
    public final View Y() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.Ki));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.h6));
        hashSet.add(Integer.valueOf(eve.Ji));
        hashSet.add(Integer.valueOf(eve.Ii));
        hashSet.add(Integer.valueOf(eve.Y6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
        hashSet.add(Integer.valueOf(eve.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return n0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        a createActionBar = super.createActionBar(context);
        createActionBar.setAddToContainer(false);
        return createActionBar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        byte b = 0;
        this.X = false;
        this.W = false;
        this.e0.clear();
        this.d0.b();
        this.f0 = null;
        boolean z = this.V;
        byte b2 = 1;
        int i2 = this.Q;
        byte b3 = 2;
        if (i2 == 2) {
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
        } else if (i2 == 2) {
            this.actionBar.setTitle(md6.M0(2131752469, null));
        } else if (z4) {
            this.actionBar.setTitle(md6.M0(2131747889, null));
        } else if (z) {
            long j = this.L;
            a aVar = this.actionBar;
            if (j != 0) {
                aVar.setTitle(md6.M0(2131752469, null));
            } else {
                aVar.setTitle(md6.M0(2131749142, null));
            }
        } else {
            int i3 = this.Y;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i3 == 2) {
                    aVar2.setTitle(md6.M0(2131750728, null));
                } else if (i3 == 1) {
                    aVar2.setTitle(md6.M0(2131754222, null));
                } else {
                    aVar2.setTitle(md6.M0(2131754220, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i3 == 2) {
                    aVar3.setTitle(md6.M0(2131750652, null));
                } else if (i3 == 1) {
                    aVar3.setTitle(md6.M0(2131747893, null));
                } else {
                    aVar3.setTitle(md6.M0(2131747891, null));
                }
            } else {
                this.actionBar.setTitle(md6.M0(i2 == 0 ? 2131747874 : 2131747890, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 25));
        this.f = new br4(context, this.resourceProvider);
        ke keVar = new ke((byte) 28, context, (Object) this);
        this.fragmentView = keVar;
        keVar.setFocusableInTouchMode(true);
        keVar.setDescendantFocusability(131072);
        ie5 ie5Var = new ie5(this, context, this.currentAccount);
        this.h = ie5Var;
        ie5Var.setDelegate(new ee5(this, b));
        this.h.getSpansContainer().setOnClickListener(new fe5(this, b2));
        ie5 ie5Var2 = this.h;
        this.d0 = ie5Var2.b;
        this.e0 = ie5Var2.c;
        E0();
        this.f.r.setOnEditorActionListener(new u6(this, (byte) 14));
        this.f.r.setOnKeyListener(new je5(this, b));
        byte b4 = 4;
        this.f.r.addTextChangedListener(new jx4(this, b4));
        ArrayList arrayList = this.m0;
        if (arrayList != null) {
            B0(arrayList, this.n0, this.o0);
        }
        fl4 fl4Var = new fl4(context, null);
        fl4Var.setViewType(6);
        fl4Var.x = false;
        r0b r0bVar = new r0b(context, fl4Var, 1, null);
        this.s = r0bVar;
        r0bVar.addView(fl4Var);
        this.s.e(true, false);
        this.s.d.setText(md6.M0(2131747703, null));
        this.r = new h66(1, false);
        a89 a89Var = new a89(context, null);
        this.n = a89Var;
        a89Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        a89 a89Var2 = this.n;
        oe5 oe5Var = new oe5(this, context);
        this.w = oe5Var;
        a89Var2.setAdapter(oe5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        this.n.setVerticalScrollbarPosition(md6.a0 ? 1 : 2);
        a89 a89Var3 = this.n;
        float f = -this.a;
        keVar.addView(a89Var3, f2i.d(-1, -1.0f, jq7.D1, 0.0f, f, 0.0f, f));
        keVar.addView(this.s);
        this.n.setOnItemClickListener(new k0(this, context, (byte) 13));
        this.n.setOnScrollListener(new un2(this, (byte) 21));
        a89 a89Var4 = this.n;
        a89Var4.a2 = true;
        a89Var4.b2 = false;
        jq4 jq4Var = new jq4(this.resourceProvider, context, false);
        this.H = jq4Var;
        if (z2 || z3 || z) {
            jq4Var.c.setImageResource(R.drawable.floating_check);
        } else {
            ye0 ye0Var = new ye0(false);
            ye0Var.l = (short) 180;
            ye0Var.invalidateSelf();
            this.H.c.setImageDrawable(ye0Var);
        }
        if (!z4) {
            keVar.addView(this.H, jq4.b());
        }
        this.H.setOnClickListener(new fe5(this, b3));
        this.H.e(this.I, false);
        this.H.setContentDescription(md6.M0(2131747786, null));
        byte b5 = 3;
        if (z4) {
            this.J = new a10(this, context);
            View view = new View(context);
            fwe.h(eve.X6, this.resourceProvider, view);
            this.J.addView(view, f2i.d(-1, 1.0f / pm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(pm.M(14.0f), pm.M(14.0f), pm.M(14.0f), pm.M(14.0f));
            this.J.addView(linearLayout, f2i.e(-1, -2, 87));
            e61 e61Var = new e61(this.resourceProvider, context, true);
            e61Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new jm2(R.drawable.profile_phone, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) md6.M0(2131749123, null));
            e61Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(e61Var, f2i.q(-1, 48, 1.0f, jq7.D1, 0, 0, 6, 0));
            e61Var.setOnClickListener(new fe5(this, b5));
            e61 e61Var2 = new e61(this.resourceProvider, context, true);
            e61Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new jm2(R.drawable.profile_video, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) md6.M0(2131749124, null));
            e61Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(e61Var2, f2i.q(-1, 48, 1.0f, jq7.D1, 6, 0, 0, 0));
            e61Var2.setOnClickListener(new fe5(this, b4));
            i = -1;
            keVar.addView(this.J, f2i.e(-1, -2, 87));
            p0();
        } else {
            i = -1;
        }
        F0();
        bd bdVar = new bd(this, context);
        this.d = bdVar;
        keVar.addView(bdVar, f2i.e(i, 0, 48));
        keVar.addView(this.actionBar);
        keVar.addView(this.f, f2i.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        keVar.addView(this.h);
        a89 a89Var5 = this.n;
        Objects.requireNonNull(a89Var5);
        this.v0 = new hqf(a89Var5, keVar, new he5(a89Var5, (byte) 0));
        this.n.J0(new ge5(this, b5));
        c91 c91Var = new c91(context, this.parentLayout);
        this.e = c91Var;
        ((wn0) c91Var.c).a(false, false);
        keVar.addView(this.e, f2i.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        View view2 = this.fragmentView;
        ee5 ee5Var = new ee5(this, b5);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(view2, ee5Var);
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.N) {
            oe5 oe5Var = this.w;
            if (oe5Var != null) {
                oe5Var.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == jq7.T) {
                removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.n != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.n.getChildCount();
            int i3 = rd7.A5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.n.getChildAt(i4);
                if (childAt instanceof xe5) {
                    ((xe5) childAt).f(intValue);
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
        arrayList.add(new hwe(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        arrayList.add(new hwe(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.f7));
        arrayList.add(new hwe(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.g7));
        arrayList.add(new hwe(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.h7));
        arrayList.add(new hwe(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.W6));
        arrayList.add(new hwe(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b6));
        arrayList.add(new hwe(this.n, 4, new Class[]{xe5.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.Ji));
        arrayList.add(new hwe(this.n, 4, new Class[]{xe5.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.c7));
        arrayList.add(new hwe(this.n, 4, new Class[]{xe5.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.d7));
        arrayList.add(new hwe(this.n, 4, new Class[]{xe5.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.e7));
        arrayList.add(new hwe(this.h.getSpansContainer(), 0, new Class[]{we5.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Li));
        arrayList.add(new hwe(this.h.getSpansContainer(), 0, new Class[]{we5.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Mi));
        arrayList.add(new hwe(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.A6));
        arrayList.add(new hwe(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.s6));
        if (this.h0 != null) {
            arrayList.addAll(new ArrayList());
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0() {
        kr3 kr3Var;
        if (Build.VERSION.SDK_INT < 31 || (kr3Var = this.t0) == null) {
            return;
        }
        int M = pm.M(48.0f);
        int M2 = pm.M(48.0f) + this.g0;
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
        kr3Var.g((this.J == null || this.c.e <= 0.0f) ? 1 : 2, this.w0);
        kr3Var.e(this.v0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n0(boolean z) {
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
                            String M0 = md6.M0(2131743077, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            bfVar.X = md6.M0(2131746303, null);
                            alertDialog$Builder.j(md6.M0(2131754169, null), new ee5(this, b));
                            alertDialog$Builder.g(md6.M0(2131747112, null), new ee5(this, (byte) 2));
                            showDialog(bfVar);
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (n0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        we5 we5Var = (we5) view;
        if (we5Var.H) {
            this.f0 = null;
            this.h.c(we5Var);
            F0();
            u0();
            return;
        }
        we5 we5Var2 = this.f0;
        if (we5Var2 != null) {
            we5Var2.a();
        }
        this.f0 = we5Var;
        we5Var.b();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, jq7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, jq7.T);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, jq7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, jq7.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            br4 br4Var = this.f;
            if (br4Var != null) {
                br4Var.updateColors();
            }
            jq4 jq4Var = this.H;
            if (jq4Var != null) {
                jq4Var.updateColors();
            }
            G0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void p0() {
        a10 a10Var = this.J;
        if (a10Var == null) {
            return;
        }
        float f = this.c.e;
        a10Var.setTranslationY((1.0f - f) * pm.M(12.0f));
        this.J.setAlpha(f);
        this.J.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // iag
    public final void q(mbg mbgVar) {
        this.r0 = mbgVar.a.f(8).d;
        r0();
    }

    public final void r0() {
        jq4 jq4Var = this.H;
        if (jq4Var != null) {
            jq4Var.setTranslationY(-Math.max(this.q0, this.r0));
        }
    }

    public final void s0() {
        if (this.n.f1()) {
            this.n.setClipBounds(null);
            return;
        }
        int M = (int) ((pm.M(76.0f) + this.q0) * this.c.e);
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + pm.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int B = tm6.B(b, this.n.getMeasuredHeight(), M);
        Rect rect = this.s0;
        rect.set(0, measuredHeight, measuredWidth, B);
        this.n.setClipBounds(rect);
    }

    public final void t0() {
        int M = this.U ? pm.M(76.0f) : 0;
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + pm.M(r3 + 48) + ((int) this.b.f), 0, pm.M(this.a) + this.q0 + M);
        this.s.setPadding(0, 0, 0, this.q0);
    }

    public final void u0() {
        long j;
        int childCount = this.n.getChildCount();
        byte b = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof xe5) {
                xe5 xe5Var = (xe5) childAt;
                Object object = xe5Var.getObject();
                if (object instanceof w8d) {
                    j = ((w8d) object).id;
                } else if (object instanceof jlb) {
                    j = -((jlb) object).id;
                } else {
                    if (object instanceof String) {
                        String str = (String) object;
                        if ("premium".equalsIgnoreCase(str)) {
                            xe5Var.c(this.b0 != null, true);
                            xe5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            xe5Var.c(this.c0 != null, true);
                            xe5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    xj6 xj6Var = this.N;
                    if (xj6Var == null || xj6Var.h(j) < 0) {
                        xe5Var.c(this.d0.h(j) >= 0, true);
                        xe5Var.setCheckBoxEnabled(true);
                    } else {
                        xe5Var.c(true, false);
                        xe5Var.setCheckBoxEnabled(false);
                    }
                }
            } else if (childAt instanceof u85) {
                this.n.getClass();
                if (RecyclerView.U(childAt) == this.w.w) {
                    ((u85) childAt).a((this.b0 == null && this.d0.i()) ? "" : md6.M0(2131751380, null), new fe5(this, b));
                }
            }
        }
    }

    public final void v0(Canvas canvas, RectF rectF, Paint paint) {
        o25 o25Var;
        canvas.drawRect(rectF, paint);
        if (!yda.f() || (o25Var = this.u0) == null) {
            return;
        }
        o25Var.f(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
        int alpha = paint.getAlpha();
        paint.setAlpha(jq7.H2);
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
        oe5 oe5Var = this.w;
        byte b = 0;
        if (i == oe5Var.x) {
            int i2 = this.currentAccount;
            ave aveVar = this.resourceProvider;
            ge5 ge5Var = new ge5(this, b);
            bf bfVar = new bf(3, null, context);
            bfVar.r(500L);
            tje tjeVar = new tje();
            tjeVar.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(tjeVar, new gv0(i2, (Object) bfVar, (Object) context, (Object) aveVar, (Object) ge5Var, (byte) 1));
            return;
        }
        long j2 = this.L;
        if (i == 0 && oe5Var.J != 0 && !oe5Var.n) {
            n98 n98Var = new n98(context, this, this.M, this.K, j2 != 0);
            this.h0 = n98Var;
            showDialog(n98Var);
            return;
        }
        if (view instanceof xe5) {
            xe5 xe5Var = (xe5) view;
            if (xe5Var.r) {
                we5 we5Var = this.b0;
                if (we5Var == null) {
                    we5 we5Var2 = new we5(this.f.r.getContext(), "premium");
                    this.b0 = we5Var2;
                    this.h.a(we5Var2);
                    this.b0.setOnClickListener(this);
                } else {
                    this.h.c(we5Var);
                    this.b0 = null;
                }
                u0();
                return;
            }
            if (xe5Var.s) {
                we5 we5Var3 = this.c0;
                if (we5Var3 == null) {
                    we5 we5Var4 = new we5(this.f.r.getContext(), "miniapps");
                    this.c0 = we5Var4;
                    this.h.a(we5Var4);
                    this.c0.setOnClickListener(this);
                } else {
                    this.h.c(we5Var3);
                    this.c0 = null;
                }
                u0();
                return;
            }
            Object object = xe5Var.getObject();
            boolean z = object instanceof w8d;
            if (z) {
                j = ((w8d) object).id;
            } else if (!(object instanceof jlb)) {
                return;
            } else {
                j = -((jlb) object).id;
            }
            xj6 xj6Var = this.N;
            if (xj6Var == null || xj6Var.h(j) < 0) {
                if (xe5Var.S) {
                    int i3 = -this.p0;
                    this.p0 = i3;
                    pm.F3(i3, xe5Var, null);
                    yx0.H.a();
                    String r = j >= 0 ? hif.r(rd7.w1(this.currentAccount).b2(Long.valueOf(j))) : "";
                    (rd7.w1(this.currentAccount).R3() ? d41.b0(this).Q(R.raw.star_premium_2, 36, pm.X2(md6.a0(null, null, 2131743111, r))) : d41.b0(this).K(R.raw.star_premium_2, pm.X2(md6.a0(null, null, 2131743111, r)), md6.M0(2131743110, null), new ge5(this, (byte) 2))).j();
                    return;
                }
                we5 we5Var5 = (we5) this.d0.f(j);
                if (we5Var5 != null) {
                    this.h.c(we5Var5);
                } else {
                    int i4 = this.O;
                    if (i4 != 0 && this.d0.m() == i4) {
                        return;
                    }
                    if (this.Q == 0 && this.d0.m() == getMessagesController().T2) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = md6.M0(R.string.AppName, null);
                        bf bfVar2 = alertDialog$Builder.a;
                        bfVar2.V = M0;
                        bfVar2.X = md6.M0(2131744786, null);
                        alertDialog$Builder.j(md6.M0(2131747363, null), null);
                        showDialog(bfVar2);
                        return;
                    }
                    if (z) {
                        w8d w8dVar = (w8d) object;
                        if (this.V && w8dVar.bot) {
                            if (j2 != 0) {
                                jlb O0 = getMessagesController().O0(Long.valueOf(j2));
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                boolean w = lc2.w(4, O0);
                                bf bfVar3 = alertDialog$Builder2.a;
                                if (w) {
                                    bfVar3.V = md6.M0(2131754454, null);
                                    bfVar3.X = md6.M0(2131754453, null);
                                    alertDialog$Builder2.j(md6.M0(2131754459, null), new ju3(this, w8dVar, (byte) 9));
                                    alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                                } else {
                                    bfVar3.X = md6.M0(2131752509, null);
                                    alertDialog$Builder2.j(md6.M0(2131747363, null), null);
                                }
                                showDialog(bfVar3);
                                return;
                            }
                            if (w8dVar.bot_nochats) {
                                try {
                                    d41.b0(this).t(md6.M0(2131753063, null), null).j();
                                    return;
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                    return;
                                }
                            }
                        }
                        getMessagesController().n4(w8dVar, !this.X, false);
                    } else if (object instanceof jlb) {
                        getMessagesController().f4(!this.X, (jlb) object);
                    }
                    we5 we5Var6 = new we5(this.f.r.getContext(), object);
                    this.h.a(we5Var6);
                    we5Var6.setOnClickListener(this);
                }
                F0();
                if (this.X || this.W) {
                    pm.J3(this.f.r);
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
        ke5 ke5Var = this.y;
        if (ke5Var != null) {
            ke5Var.h(i, arrayList);
        }
        finishFragment();
    }

    @Override // iag
    public final void W() {
    }

    @Override // iag
    public final void y() {
    }

    public void z0(HashSet hashSet) {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
