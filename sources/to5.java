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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class to5 extends e implements m28, zf4, View.OnClickListener, e7f {
    public py4 H;
    public boolean I;
    public ya1 J;
    public final long K;
    public final long L;
    public TLRPC.ChatFull M;
    public dv6 N;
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
    public final ag4 b;
    public ap5 b0;
    public final bp0 c;
    public ap5 c0;
    public dd d;
    public dv6 d0;
    public xa1 e;
    public ArrayList e0;
    public hz4 f;
    public ap5 f0;
    public int g0;
    public ko5 h;
    public nm8 h0;
    public boolean i0;
    public final HashSet j0;
    public boolean k0;
    public boolean l0;
    public ArrayList m0;
    public pn9 n;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public vh6 r;
    public int r0;
    public ilb s;
    public final Rect s0;
    public final jx3 t0;
    public final eb5 u0;
    public gme v0;
    public ro5 w;
    public final ArrayList w0;
    public oo5 x;
    public final RectF x0;
    public no5 y;
    public final RectF y0;

    public to5(Bundle bundle) {
        super(bundle);
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        c93 c93Var = c93.h;
        this.b = new ag4(3, this, c93Var, 350L);
        this.c = new bp0(4, this, c93Var, 350L, false);
        this.d0 = new dv6();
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
            this.t0 = new jx3(false);
            this.u0 = new eb5(null);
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
                    ArrayList<TLRPC.InputUser> arrayList = new ArrayList<>();
                    for (int i3 = 0; i3 < this.d0.m(); i3++) {
                        arrayList.add(getMessagesController().u1(getMessagesController().b2(Long.valueOf(this.d0.j(i3)))));
                    }
                    wp7 messagesController = getMessagesController();
                    messagesController.getClass();
                    if (!arrayList.isEmpty()) {
                        qxc qxcVar = new qxc();
                        qxcVar.channel = messagesController.j1(j);
                        qxcVar.users = arrayList;
                        messagesController.getConnectionsManager().sendRequest(qxcVar, new kl7((Object) messagesController, (Object) qxcVar, j, (byte) 7));
                    }
                    getNotificationCenter().k(q28.s, new Object[0]);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", j);
                    bundle.putBoolean("just_created_chat", true);
                    presentFragment(new qx1(bundle), true);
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
                        oo5 oo5Var = this.x;
                        if (oo5Var != null) {
                            oo5Var.a(arrayList2, this.b0 != null, this.c0 != null);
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
                    presentFragment(new yo5(bundle2));
                    return true;
                }
            } else if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String G = oo6.G(this.d0.m(), "AddManyMembersAlertTitle", new Object[0]);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = G;
                StringBuilder sb = new StringBuilder();
                for (int i6 = 0; i6 < this.d0.m(); i6++) {
                    TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.d0.j(i6)));
                    if (b2 != null) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append("**");
                        sb.append(a03.m(0, b2.first_name, b2.last_name));
                        sb.append("**");
                    }
                }
                wp7 messagesController2 = getMessagesController();
                if (j == 0) {
                    j = this.L;
                }
                TLRPC.Chat O0 = messagesController2.O0(Long.valueOf(j));
                if (this.d0.m() > 5) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(an.X2(oo6.G(this.d0.m(), "AddManyMembersAlertNamesText", O0 != null ? O0.title : "")));
                    String format = String.format("%d", Integer.valueOf(this.d0.m()));
                    int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new wae(an.o()), indexOf, format.length() + indexOf, 33);
                    }
                    dfVar.X = spannableStringBuilder;
                } else {
                    dfVar.X = an.X2(oo6.a0(null, null, 2131754392, sb, O0 != null ? O0.title : ""));
                }
                zk2[] zk2VarArr = new zk2[1];
                if (!xg2.T(O0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    zk2 zk2Var = new zk2(1, this.resourceProvider, getParentActivity());
                    zk2VarArr[0] = zk2Var;
                    zk2Var.setBackground(fqd.L0(false));
                    zk2VarArr[0].setMultiline(true);
                    if (this.d0.m() == 1) {
                        zk2VarArr[0].e(an.X2(oo6.a0(null, null, 2131754386, nee.k(getMessagesController().b2(Long.valueOf(this.d0.j(0))), true))), "", true, false, false);
                    } else {
                        zk2VarArr[0].e(oo6.M0(2131754391, null), "", true, false, false);
                    }
                    zk2VarArr[0].setPadding(oo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, oo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                    linearLayout.addView(zk2VarArr[0], hyg.o(-1, -2));
                    zk2VarArr[0].setOnClickListener(new eg(zk2VarArr, (byte) 3));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(oo6.M0(2131754479, null), new i04(this, zk2VarArr, (byte) 10));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                showDialog(dfVar);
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
        ko5 ko5Var = this.h;
        if (ko5Var == null) {
            this.m0 = arrayList;
            this.n0 = z;
            this.o0 = z2;
            return;
        }
        ap5 ap5Var = this.b0;
        if (z) {
            if (ap5Var == null) {
                ap5 ap5Var2 = new ap5(getParentActivity(), "premium");
                this.b0 = ap5Var2;
                this.h.a(ap5Var2);
                this.b0.setOnClickListener(this);
            }
        } else if (ap5Var != null) {
            ko5Var.c(ap5Var);
            this.b0 = null;
        }
        ap5 ap5Var3 = this.c0;
        if (z2) {
            if (ap5Var3 == null) {
                ap5 ap5Var4 = new ap5(getParentActivity(), "miniApps");
                this.c0 = ap5Var4;
                this.h.a(ap5Var4);
                this.c0.setOnClickListener(this);
            }
        } else if (ap5Var3 != null) {
            this.h.c(ap5Var3);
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
                ap5 ap5Var5 = new ap5(getParentActivity(), O0);
                this.h.a(ap5Var5);
                ap5Var5.setOnClickListener(this);
            }
        }
        kz4 kz4Var = this.h.d;
        AnimatorSet animatorSet = kz4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            kz4Var.a.setupEndValues();
            kz4Var.a.cancel();
        }
        an.a4(this.n);
    }

    public final void C0(int i) {
        if (this.isPaused) {
            return;
        }
        an.L(this.n, new e53((Object) this, i, (byte) 16));
    }

    public final void D0() {
        if (this.J == null) {
            return;
        }
        this.c.a(!this.d0.i(), true);
    }

    public final void E0() {
        ro5 ro5Var;
        n7 n7Var = this.f.r;
        if (n7Var == null) {
            return;
        }
        if (this.Q == 2) {
            n7Var.setHint(oo6.M0(2131754389, null));
            return;
        }
        if (this.V || ((ro5Var = this.w) != null && ro5Var.K == 0)) {
            n7Var.setHint(oo6.M0(2131745331, null));
            return;
        }
        if (this.S || this.T) {
            n7Var.setHint(oo6.M0(2131745330, null));
        } else if (this.U) {
            n7Var.setHint(oo6.M0(2131747921, null));
        } else {
            n7Var.setHint(oo6.M0(2131745151, null));
        }
    }

    public final void F0() {
        boolean z = this.S;
        int i = this.Q;
        boolean z2 = this.V;
        if (!z && !this.T && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(oo6.G(this.d0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.d0.i();
                int i3 = this.O;
                if (i2) {
                    this.actionBar.setSubtitle(oo6.a0(null, null, 2131748258, oo6.G(i3 + (this.U ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(oo6.J0(this.d0.m(), "MembersCountSelected"), Integer.valueOf(this.d0.m()), Integer.valueOf(i3)));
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
            pn9 pn9Var = this.n;
            if (pn9Var != null) {
                pn9Var.F1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            ko5 ko5Var = this.h;
            if (ko5Var == null || ko5Var.getSpansContainer() == null) {
                return;
            }
            ViewGroup spansContainer = this.h.getSpansContainer();
            for (int i = 0; i < spansContainer.getChildCount(); i++) {
                View childAt = spansContainer.getChildAt(i);
                if (childAt instanceof ap5) {
                    childAt.invalidate();
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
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
        hz4 hz4Var = this.f;
        ag4 ag4Var2 = this.b;
        hz4Var.setTranslationY(ag4Var2.f);
        s0();
        this.e.setTranslationY(an.M(48.0f) + ag4Var2.f);
        this.d.invalidate();
        int paddingTop2 = this.n.getPaddingTop();
        if (paddingTop2 == paddingTop || ((bp0) this.e.c).f) {
            return;
        }
        this.n.scrollBy(0, paddingTop - paddingTop2);
    }

    @Override // e7f
    public final View X() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.Ki));
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.h6));
        hashSet.add(Integer.valueOf(fqd.Ji));
        hashSet.add(Integer.valueOf(fqd.Ii));
        hashSet.add(Integer.valueOf(fqd.Y6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
        hashSet.add(Integer.valueOf(fqd.X5));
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
            this.actionBar.setTitle(oo6.M0(2131752469, null));
        } else if (z4) {
            this.actionBar.setTitle(oo6.M0(2131747922, null));
        } else if (z) {
            long j = this.L;
            a aVar = this.actionBar;
            if (j != 0) {
                aVar.setTitle(oo6.M0(2131752469, null));
            } else {
                aVar.setTitle(oo6.M0(2131749142, null));
            }
        } else {
            int i2 = this.Y;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i2 == 2) {
                    aVar2.setTitle(oo6.M0(2131750728, null));
                } else if (i2 == 1) {
                    aVar2.setTitle(oo6.M0(2131754222, null));
                } else {
                    aVar2.setTitle(oo6.M0(2131754220, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i2 == 2) {
                    aVar3.setTitle(oo6.M0(2131750652, null));
                } else if (i2 == 1) {
                    aVar3.setTitle(oo6.M0(2131747926, null));
                } else {
                    aVar3.setTitle(oo6.M0(2131747924, null));
                }
            } else {
                this.actionBar.setTitle(oo6.M0(i == 0 ? 2131747907 : 2131747923, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new rk2(this, (byte) 24));
        this.f = new hz4(context, this.resourceProvider);
        me meVar = new me((byte) 26, context, (Object) this);
        this.fragmentView = meVar;
        meVar.setFocusableInTouchMode(true);
        meVar.setDescendantFocusability(131072);
        ko5 ko5Var = new ko5(this, context, this.currentAccount);
        this.h = ko5Var;
        ko5Var.setDelegate(new go5(this, b));
        this.h.getSpansContainer().setOnClickListener(new ho5(this, b2));
        ko5 ko5Var2 = this.h;
        this.d0 = ko5Var2.b;
        this.e0 = ko5Var2.c;
        E0();
        this.f.r.setOnEditorActionListener(new t6(this, (byte) 14));
        this.f.r.setOnKeyListener(new lo5(this, b));
        this.f.r.addTextChangedListener(new d7(this, (byte) 27));
        ArrayList arrayList = this.m0;
        if (arrayList != null) {
            B0(arrayList, this.n0, this.o0);
        }
        ht4 ht4Var = new ht4(context, null);
        ht4Var.setViewType(6);
        ht4Var.x = false;
        ilb ilbVar = new ilb(context, ht4Var, 1, null);
        this.s = ilbVar;
        ilbVar.addView(ht4Var);
        this.s.e(true, false);
        this.s.d.setText(oo6.M0(2131747736, null));
        this.r = new vh6(1, false);
        pn9 pn9Var = new pn9(context, null);
        this.n = pn9Var;
        pn9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        pn9 pn9Var2 = this.n;
        ro5 ro5Var = new ro5(this, context);
        this.w = ro5Var;
        pn9Var2.setAdapter(ro5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        this.n.setVerticalScrollbarPosition(oo6.a0 ? 1 : 2);
        pn9 pn9Var3 = this.n;
        float f = -this.a;
        meVar.addView(pn9Var3, hyg.d(-1, -1.0f, q28.D1, 0.0f, f, 0.0f, f));
        meVar.addView(this.s);
        this.n.setOnItemClickListener(new k0(this, context, (byte) 13));
        this.n.setOnScrollListener(new ss2(this, (byte) 20));
        pn9 pn9Var4 = this.n;
        pn9Var4.a2 = true;
        pn9Var4.b2 = false;
        py4 py4Var = new py4(this.resourceProvider, context, false);
        this.H = py4Var;
        if (z2 || z3 || z) {
            py4Var.c.setImageResource(R.drawable.floating_check);
        } else {
            yf0 yf0Var = new yf0(false);
            yf0Var.l = (short) 180;
            yf0Var.invalidateSelf();
            this.H.c.setImageDrawable(yf0Var);
        }
        if (!z4) {
            meVar.addView(this.H, py4.b());
        }
        this.H.setOnClickListener(new ho5(this, b3));
        this.H.e(this.I, false);
        this.H.setContentDescription(oo6.M0(2131747819, null));
        byte b4 = 3;
        if (z4) {
            this.J = new ya1(this, context);
            View view = new View(context);
            hrd.h(fqd.X6, this.resourceProvider, view);
            this.J.addView(view, hyg.d(-1, 1.0f / an.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(an.M(14.0f), an.M(14.0f), an.M(14.0f), an.M(14.0f));
            this.J.addView(linearLayout, hyg.e(-1, -2, 87));
            y71 y71Var = new y71(this.resourceProvider, context, true);
            y71Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new gr2(R.drawable.profile_phone, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) oo6.M0(2131749123, null));
            y71Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(y71Var, hyg.q(-1, 48, 1.0f, q28.D1, 0, 0, 6, 0));
            y71Var.setOnClickListener(new ho5(this, b4));
            y71 y71Var2 = new y71(this.resourceProvider, context, true);
            y71Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new gr2(R.drawable.profile_video, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) oo6.M0(2131749124, null));
            y71Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(y71Var2, hyg.q(-1, 48, 1.0f, q28.D1, 6, 0, 0, 0));
            y71Var2.setOnClickListener(new ho5(this, (byte) 4));
            meVar.addView(this.J, hyg.e(-1, -2, 87));
            q0();
        }
        F0();
        dd ddVar = new dd(this, context);
        this.d = ddVar;
        meVar.addView(ddVar, hyg.e(-1, 0, 48));
        meVar.addView(this.actionBar);
        meVar.addView(this.f, hyg.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        meVar.addView(this.h);
        pn9 pn9Var5 = this.n;
        Objects.requireNonNull(pn9Var5);
        this.v0 = new gme(pn9Var5, meVar, new jo5(pn9Var5, (byte) 0));
        this.n.J0(new io5(this, b4));
        xa1 xa1Var = new xa1(context, this.parentLayout);
        this.e = xa1Var;
        ((bp0) xa1Var.c).a(false, false);
        meVar.addView(this.e, hyg.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        View view2 = this.fragmentView;
        go5 go5Var = new go5(this, b4);
        WeakHashMap weakHashMap = dme.a;
        vle.i(view2, go5Var);
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.N) {
            ro5 ro5Var = this.w;
            if (ro5Var != null) {
                ro5Var.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == q28.T) {
                removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.n != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.n.getChildCount();
            int i3 = wp7.A5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.n.getChildAt(i4);
                if (childAt instanceof bp5) {
                    ((bp5) childAt).f(intValue);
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
        arrayList.add(new jrd(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
        arrayList.add(new jrd(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.f7));
        arrayList.add(new jrd(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.g7));
        arrayList.add(new jrd(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.h7));
        arrayList.add(new jrd(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.W6));
        arrayList.add(new jrd(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.b6));
        arrayList.add(new jrd(this.n, 4, new Class[]{bp5.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.Ji));
        arrayList.add(new jrd(this.n, 4, new Class[]{bp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.c7));
        arrayList.add(new jrd(this.n, 4, new Class[]{bp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.d7));
        arrayList.add(new jrd(this.n, 4, new Class[]{bp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.e7));
        arrayList.add(new jrd(this.h.getSpansContainer(), 0, new Class[]{ap5.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Li));
        arrayList.add(new jrd(this.h.getSpansContainer(), 0, new Class[]{ap5.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Mi));
        arrayList.add(new jrd(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.A6));
        arrayList.add(new jrd(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.s6));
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
        jx3 jx3Var;
        if (Build.VERSION.SDK_INT < 31 || (jx3Var = this.t0) == null) {
            return;
        }
        int M = an.M(48.0f);
        int M2 = an.M(48.0f) + this.g0;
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
        jx3Var.g((this.J == null || this.c.e <= 0.0f) ? 1 : 2, this.w0);
        jx3Var.e(this.v0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
        ap5 ap5Var = (ap5) view;
        if (ap5Var.H) {
            this.f0 = null;
            this.h.c(ap5Var);
            F0();
            u0();
            return;
        }
        ap5 ap5Var2 = this.f0;
        if (ap5Var2 != null) {
            ap5Var2.a();
        }
        this.f0 = ap5Var;
        ap5Var.b();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, q28.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, q28.T);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, q28.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, q28.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            hz4 hz4Var = this.f;
            if (hz4Var != null) {
                hz4Var.updateColors();
            }
            py4 py4Var = this.H;
            if (py4Var != null) {
                py4Var.updateColors();
            }
            G0();
        } catch (Exception e) {
            lk4.g(e, true);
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
                            String M0 = oo6.M0(2131743175, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            dfVar.X = oo6.M0(2131746336, null);
                            alertDialog$Builder.j(oo6.M0(2131754169, null), new go5(this, b));
                            alertDialog$Builder.g(oo6.M0(2131747145, null), new go5(this, (byte) 2));
                            showDialog(dfVar);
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

    @Override // e7f
    public final void q(h8f h8fVar) {
        this.r0 = h8fVar.a.f(8).d;
        r0();
    }

    public final void q0() {
        ya1 ya1Var = this.J;
        if (ya1Var == null) {
            return;
        }
        float f = this.c.e;
        ya1Var.setTranslationY((1.0f - f) * an.M(12.0f));
        this.J.setAlpha(f);
        this.J.setVisibility(f > 0.0f ? 0 : 8);
    }

    public final void r0() {
        py4 py4Var = this.H;
        if (py4Var != null) {
            py4Var.setTranslationY(-Math.max(this.q0, this.r0));
        }
    }

    public final void s0() {
        if (this.n.f1()) {
            this.n.setClipBounds(null);
            return;
        }
        int M = (int) ((an.M(76.0f) + this.q0) * this.c.e);
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + an.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int z = cz6.z(b, this.n.getMeasuredHeight(), M);
        Rect rect = this.s0;
        rect.set(0, measuredHeight, measuredWidth, z);
        this.n.setClipBounds(rect);
    }

    public final void t0() {
        int M = this.U ? an.M(76.0f) : 0;
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + an.M(r3 + 48) + ((int) this.b.f), 0, an.M(this.a) + this.q0 + M);
        this.s.setPadding(0, 0, 0, this.q0);
    }

    public final void u0() {
        long j;
        int childCount = this.n.getChildCount();
        byte b = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof bp5) {
                bp5 bp5Var = (bp5) childAt;
                Object object = bp5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    if (object instanceof String) {
                        String str = (String) object;
                        if ("premium".equalsIgnoreCase(str)) {
                            bp5Var.c(this.b0 != null, true);
                            bp5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            bp5Var.c(this.c0 != null, true);
                            bp5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    dv6 dv6Var = this.N;
                    if (dv6Var == null || dv6Var.h(j) < 0) {
                        bp5Var.c(this.d0.h(j) >= 0, true);
                        bp5Var.setCheckBoxEnabled(true);
                    } else {
                        bp5Var.c(true, false);
                        bp5Var.setCheckBoxEnabled(false);
                    }
                }
            } else if (childAt instanceof kh5) {
                this.n.getClass();
                if (RecyclerView.U(childAt) == this.w.w) {
                    ((kh5) childAt).a((this.b0 == null && this.d0.i()) ? "" : oo6.M0(2131751380, null), new ho5(this, b));
                }
            }
        }
    }

    public final void v0(Canvas canvas, RectF rectF, Paint paint) {
        eb5 eb5Var;
        canvas.drawRect(rectF, paint);
        if (!pwa.f() || (eb5Var = this.u0) == null) {
            return;
        }
        eb5Var.h(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
        int alpha = paint.getAlpha();
        paint.setAlpha(q28.H2);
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
        ro5 ro5Var = this.w;
        byte b = 0;
        if (i == ro5Var.x) {
            int i2 = this.currentAccount;
            bqd bqdVar = this.resourceProvider;
            io5 io5Var = new io5(this, b);
            df dfVar = new df(3, null, context);
            dfVar.r(500L);
            fed fedVar = new fed();
            fedVar.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(fedVar, new vw0(i2, (Object) dfVar, (Object) context, (Object) bqdVar, (Object) io5Var, (byte) 1));
            return;
        }
        long j2 = this.L;
        if (i == 0 && ro5Var.J != 0 && !ro5Var.n) {
            nm8 nm8Var = new nm8(context, this, this.M, this.K, j2 != 0);
            this.h0 = nm8Var;
            showDialog(nm8Var);
            return;
        }
        if (view instanceof bp5) {
            bp5 bp5Var = (bp5) view;
            if (bp5Var.r) {
                ap5 ap5Var = this.b0;
                if (ap5Var == null) {
                    ap5 ap5Var2 = new ap5(this.f.r.getContext(), "premium");
                    this.b0 = ap5Var2;
                    this.h.a(ap5Var2);
                    this.b0.setOnClickListener(this);
                } else {
                    this.h.c(ap5Var);
                    this.b0 = null;
                }
                u0();
                return;
            }
            if (bp5Var.s) {
                ap5 ap5Var3 = this.c0;
                if (ap5Var3 == null) {
                    ap5 ap5Var4 = new ap5(this.f.r.getContext(), "miniapps");
                    this.c0 = ap5Var4;
                    this.h.a(ap5Var4);
                    this.c0.setOnClickListener(this);
                } else {
                    this.h.c(ap5Var3);
                    this.c0 = null;
                }
                u0();
                return;
            }
            Object object = bp5Var.getObject();
            boolean z = object instanceof TLRPC.User;
            if (z) {
                j = ((TLRPC.User) object).id;
            } else if (!(object instanceof TLRPC.Chat)) {
                return;
            } else {
                j = -((TLRPC.Chat) object).id;
            }
            dv6 dv6Var = this.N;
            if (dv6Var == null || dv6Var.h(j) < 0) {
                if (bp5Var.S) {
                    int i3 = -this.p0;
                    this.p0 = i3;
                    an.F3(i3, bp5Var, null);
                    oz0.H.a();
                    String r = j >= 0 ? nee.r(wp7.w1(this.currentAccount).b2(Long.valueOf(j))) : "";
                    (wp7.w1(this.currentAccount).T3() ? w51.b0(this).Q(R.raw.star_premium_2, 36, an.X2(oo6.a0(null, null, 2131743209, r))) : w51.b0(this).K(R.raw.star_premium_2, an.X2(oo6.a0(null, null, 2131743209, r)), oo6.M0(2131743208, null), new io5(this, (byte) 2))).j();
                    return;
                }
                ap5 ap5Var5 = (ap5) this.d0.f(j);
                if (ap5Var5 != null) {
                    this.h.c(ap5Var5);
                } else {
                    int i4 = this.O;
                    if (i4 != 0 && this.d0.m() == i4) {
                        return;
                    }
                    if (this.Q == 0 && this.d0.m() == getMessagesController().T2) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = oo6.M0(R.string.AppName, null);
                        df dfVar2 = alertDialog$Builder.a;
                        dfVar2.V = M0;
                        dfVar2.X = oo6.M0(2131744821, null);
                        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                        showDialog(dfVar2);
                        return;
                    }
                    if (z) {
                        TLRPC.User user = (TLRPC.User) object;
                        if (this.V && user.bot) {
                            if (j2 != 0) {
                                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j2));
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                boolean w = xg2.w(4, O0);
                                df dfVar3 = alertDialog$Builder2.a;
                                if (w) {
                                    dfVar3.V = oo6.M0(2131754454, null);
                                    dfVar3.X = oo6.M0(2131754453, null);
                                    alertDialog$Builder2.j(oo6.M0(2131754459, null), new i04(this, user, (byte) 9));
                                    alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                                } else {
                                    dfVar3.X = oo6.M0(2131752509, null);
                                    alertDialog$Builder2.j(oo6.M0(2131747396, null), null);
                                }
                                showDialog(dfVar3);
                                return;
                            }
                            if (user.bot_nochats) {
                                try {
                                    w51.b0(this).t(oo6.M0(2131753063, null), null).j();
                                    return;
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                    return;
                                }
                            }
                        }
                        getMessagesController().p4(user, !this.X, false);
                    } else if (object instanceof TLRPC.Chat) {
                        getMessagesController().h4((TLRPC.Chat) object, !this.X);
                    }
                    ap5 ap5Var6 = new ap5(this.f.r.getContext(), object);
                    this.h.a(ap5Var6);
                    ap5Var6.setOnClickListener(this);
                }
                F0();
                if (this.X || this.W) {
                    an.J3(this.f.r);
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
        no5 no5Var = this.y;
        if (no5Var != null) {
            no5Var.h(i, arrayList);
        }
        finishFragment();
    }

    @Override // e7f
    public final void V() {
    }

    @Override // e7f
    public final void y() {
    }

    public void z0(HashSet hashSet) {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
