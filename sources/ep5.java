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
import org.telegram.tlgen.TLMethod_channels_inviteToChannel;
import org.telegram.tlgen.TLMethod_phone_createConferenceCall;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class ep5 extends e implements f38, hg4, View.OnClickListener, opd {
    public wy4 H;
    public boolean I;
    public fb1 J;
    public final long K;
    public final long L;
    public TLRPC.ChatFull M;
    public mv6 N;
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
    public final ig4 b;
    public lp5 b0;
    public final fp0 c;
    public lp5 c0;
    public dd d;
    public mv6 d0;
    public eb1 e;
    public ArrayList e0;
    public oz4 f;
    public lp5 f0;
    public int g0;
    public vo5 h;
    public rn8 h0;
    public boolean i0;
    public final HashSet j0;
    public boolean k0;
    public boolean l0;
    public ArrayList m0;
    public uo9 n;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public di6 r;
    public int r0;
    public omb s;
    public final Rect s0;
    public final qx3 t0;
    public final lb5 u0;
    public p4d v0;
    public cp5 w;
    public final ArrayList w0;
    public zo5 x;
    public final RectF x0;
    public yo5 y;
    public final RectF y0;

    public ep5(Bundle bundle) {
        super(bundle);
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        m93 m93Var = m93.h;
        this.b = new ig4(3, this, m93Var, 350L);
        this.c = new fp0(4, this, m93Var, 350L, false);
        this.d0 = new mv6();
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
            this.O = getMessagesController().r4.L3.f() - 1;
        } else {
            this.O = i2 == 0 ? getMessagesController().V2 : getMessagesController().U2;
        }
        if (i >= 31) {
            this.t0 = new qx3(false);
            this.u0 = new lb5(null);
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
                        arrayList.add(getMessagesController().t1(getMessagesController().a2(Long.valueOf(this.d0.j(i3)))));
                    }
                    pq7 messagesController = getMessagesController();
                    messagesController.getClass();
                    if (!arrayList.isEmpty()) {
                        TLMethod_channels_inviteToChannel tLMethod_channels_inviteToChannel = new TLMethod_channels_inviteToChannel();
                        tLMethod_channels_inviteToChannel.channel = messagesController.i1(j);
                        tLMethod_channels_inviteToChannel.users = arrayList;
                        messagesController.getConnectionsManager().sendRequest(tLMethod_channels_inviteToChannel, new im7((Object) messagesController, (Object) tLMethod_channels_inviteToChannel, j, (byte) 7));
                    }
                    getNotificationCenter().k(j38.s, new Object[0]);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", j);
                    bundle.putBoolean("just_created_chat", true);
                    presentFragment(new yx1(bundle), true);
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
                        zo5 zo5Var = this.x;
                        if (zo5Var != null) {
                            zo5Var.a(arrayList2, this.b0 != null, this.c0 != null);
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
                    presentFragment(new jp5(bundle2));
                    return true;
                }
            } else if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String G = xo6.G(this.d0.m(), "AddManyMembersAlertTitle", new Object[0]);
                ef efVar = alertDialog$Builder.a;
                efVar.V = G;
                StringBuilder sb = new StringBuilder();
                for (int i6 = 0; i6 < this.d0.m(); i6++) {
                    TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.d0.j(i6)));
                    if (a2 != null) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append("**");
                        sb.append(j03.m(0, a2.first_name, a2.last_name));
                        sb.append("**");
                    }
                }
                pq7 messagesController2 = getMessagesController();
                if (j == 0) {
                    j = this.L;
                }
                TLRPC.Chat N0 = messagesController2.N0(Long.valueOf(j));
                if (this.d0.m() > 5) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cn.W2(xo6.G(this.d0.m(), "AddManyMembersAlertNamesText", N0 != null ? N0.title : "")));
                    String format = String.format("%d", Integer.valueOf(this.d0.m()));
                    int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new etc(cn.o()), indexOf, format.length() + indexOf, 33);
                    }
                    efVar.X = spannableStringBuilder;
                } else {
                    efVar.X = cn.W2(xo6.a0(null, null, 2131754392, sb, N0 != null ? N0.title : ""));
                }
                jl2[] jl2VarArr = new jl2[1];
                if (!hh2.T(N0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    jl2 jl2Var = new jl2(1, this.resourceProvider, getParentActivity());
                    jl2VarArr[0] = jl2Var;
                    jl2Var.setBackground(l8c.L0(false));
                    jl2VarArr[0].setMultiline(true);
                    if (this.d0.m() == 1) {
                        jl2VarArr[0].e(cn.W2(xo6.a0(null, null, 2131754386, uwc.k(getMessagesController().a2(Long.valueOf(this.d0.j(0))), true))), "", true, false, false);
                    } else {
                        jl2VarArr[0].e(xo6.M0(2131754391, null), "", true, false, false);
                    }
                    jl2VarArr[0].setPadding(xo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, xo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                    linearLayout.addView(jl2VarArr[0], mgf.o(-1, -2));
                    jl2VarArr[0].setOnClickListener(new fg(jl2VarArr, (byte) 3));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(xo6.M0(2131754479, null), new x44(this, jl2VarArr, (byte) 9));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                showDialog(efVar);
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
        vo5 vo5Var = this.h;
        if (vo5Var == null) {
            this.m0 = arrayList;
            this.n0 = z;
            this.o0 = z2;
            return;
        }
        lp5 lp5Var = this.b0;
        if (z) {
            if (lp5Var == null) {
                lp5 lp5Var2 = new lp5(getParentActivity(), "premium");
                this.b0 = lp5Var2;
                this.h.a(lp5Var2);
                this.b0.setOnClickListener(this);
            }
        } else if (lp5Var != null) {
            vo5Var.c(lp5Var);
            this.b0 = null;
        }
        lp5 lp5Var3 = this.c0;
        if (z2) {
            if (lp5Var3 == null) {
                lp5 lp5Var4 = new lp5(getParentActivity(), "miniApps");
                this.c0 = lp5Var4;
                this.h.a(lp5Var4);
                this.c0.setOnClickListener(this);
            }
        } else if (lp5Var3 != null) {
            this.h.c(lp5Var3);
            this.c0 = null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Long l = (Long) obj;
            long longValue = l.longValue();
            Object N0 = longValue < 0 ? getMessagesController().N0(Long.valueOf(-longValue)) : getMessagesController().a2(l);
            if (N0 != null) {
                lp5 lp5Var5 = new lp5(getParentActivity(), N0);
                this.h.a(lp5Var5);
                lp5Var5.setOnClickListener(this);
            }
        }
        rz4 rz4Var = this.h.d;
        AnimatorSet animatorSet = rz4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            rz4Var.a.setupEndValues();
            rz4Var.a.cancel();
        }
        cn.Z3(this.n);
    }

    public final void C0(int i) {
        if (this.isPaused) {
            return;
        }
        cn.L(this.n, new n53((Object) this, i, (byte) 16));
    }

    public final void D0() {
        if (this.J == null) {
            return;
        }
        this.c.a(!this.d0.i(), true);
    }

    public final void E0() {
        cp5 cp5Var;
        n7 n7Var = this.f.r;
        if (n7Var == null) {
            return;
        }
        if (this.Q == 2) {
            n7Var.setHint(xo6.M0(2131754389, null));
            return;
        }
        if (this.V || ((cp5Var = this.w) != null && cp5Var.K == 0)) {
            n7Var.setHint(xo6.M0(2131745328, null));
            return;
        }
        if (this.S || this.T) {
            n7Var.setHint(xo6.M0(2131745327, null));
        } else if (this.U) {
            n7Var.setHint(xo6.M0(2131747918, null));
        } else {
            n7Var.setHint(xo6.M0(2131745148, null));
        }
    }

    public final void F0() {
        boolean z = this.S;
        int i = this.Q;
        boolean z2 = this.V;
        if (!z && !this.T && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(xo6.G(this.d0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.d0.i();
                int i3 = this.O;
                if (i2) {
                    this.actionBar.setSubtitle(xo6.a0(null, null, 2131748255, xo6.G(i3 + (this.U ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(xo6.J0(this.d0.m(), "MembersCountSelected"), Integer.valueOf(this.d0.m()), Integer.valueOf(i3)));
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
            uo9 uo9Var = this.n;
            if (uo9Var != null) {
                uo9Var.F1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            vo5 vo5Var = this.h;
            if (vo5Var == null || vo5Var.getSpansContainer() == null) {
                return;
            }
            ViewGroup spansContainer = this.h.getSpansContainer();
            for (int i = 0; i < spansContainer.getChildCount(); i++) {
                View childAt = spansContainer.getChildAt(i);
                if (childAt instanceof lp5) {
                    childAt.invalidate();
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // opd
    public final View X() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.Ki));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.h6));
        hashSet.add(Integer.valueOf(l8c.Ji));
        hashSet.add(Integer.valueOf(l8c.Ii));
        hashSet.add(Integer.valueOf(l8c.Y6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return o0(true);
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
            this.actionBar.setTitle(xo6.M0(2131752469, null));
        } else if (z4) {
            this.actionBar.setTitle(xo6.M0(2131747919, null));
        } else if (z) {
            long j = this.L;
            a aVar = this.actionBar;
            if (j != 0) {
                aVar.setTitle(xo6.M0(2131752469, null));
            } else {
                aVar.setTitle(xo6.M0(2131749139, null));
            }
        } else {
            int i2 = this.Y;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i2 == 2) {
                    aVar2.setTitle(xo6.M0(2131750728, null));
                } else if (i2 == 1) {
                    aVar2.setTitle(xo6.M0(2131754222, null));
                } else {
                    aVar2.setTitle(xo6.M0(2131754220, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i2 == 2) {
                    aVar3.setTitle(xo6.M0(2131750652, null));
                } else if (i2 == 1) {
                    aVar3.setTitle(xo6.M0(2131747923, null));
                } else {
                    aVar3.setTitle(xo6.M0(2131747921, null));
                }
            } else {
                this.actionBar.setTitle(xo6.M0(i == 0 ? 2131747904 : 2131747920, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 24));
        this.f = new oz4(context, this.resourceProvider);
        me meVar = new me((byte) 26, context, (Object) this);
        this.fragmentView = meVar;
        meVar.setFocusableInTouchMode(true);
        meVar.setDescendantFocusability(131072);
        vo5 vo5Var = new vo5(this, context, this.currentAccount);
        this.h = vo5Var;
        vo5Var.setDelegate(new ro5(this, b));
        this.h.getSpansContainer().setOnClickListener(new so5(this, b2));
        vo5 vo5Var2 = this.h;
        this.d0 = vo5Var2.b;
        this.e0 = vo5Var2.c;
        E0();
        this.f.r.setOnEditorActionListener(new t6(this, (byte) 14));
        this.f.r.setOnKeyListener(new wo5(this, b));
        this.f.r.addTextChangedListener(new d7(this, (byte) 27));
        ArrayList arrayList = this.m0;
        if (arrayList != null) {
            B0(arrayList, this.n0, this.o0);
        }
        pt4 pt4Var = new pt4(context, null);
        pt4Var.setViewType(6);
        pt4Var.x = false;
        omb ombVar = new omb(context, pt4Var, 1, null);
        this.s = ombVar;
        ombVar.addView(pt4Var);
        this.s.e(true, false);
        this.s.d.setText(xo6.M0(2131747733, null));
        this.r = new di6(1, false);
        uo9 uo9Var = new uo9(context, null);
        this.n = uo9Var;
        uo9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        uo9 uo9Var2 = this.n;
        cp5 cp5Var = new cp5(this, context);
        this.w = cp5Var;
        uo9Var2.setAdapter(cp5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        this.n.setVerticalScrollbarPosition(xo6.a0 ? 1 : 2);
        uo9 uo9Var3 = this.n;
        float f = -this.a;
        meVar.addView(uo9Var3, mgf.d(-1, -1.0f, j38.D1, 0.0f, f, 0.0f, f));
        meVar.addView(this.s);
        this.n.setOnItemClickListener(new k0(this, context, (byte) 13));
        this.n.setOnScrollListener(new bt2(this, (byte) 20));
        uo9 uo9Var4 = this.n;
        uo9Var4.a2 = true;
        uo9Var4.b2 = false;
        wy4 wy4Var = new wy4(this.resourceProvider, context, false);
        this.H = wy4Var;
        if (z2 || z3 || z) {
            wy4Var.c.setImageResource(R.drawable.floating_check);
        } else {
            ag0 ag0Var = new ag0(false);
            ag0Var.l = (short) 180;
            ag0Var.invalidateSelf();
            this.H.c.setImageDrawable(ag0Var);
        }
        if (!z4) {
            meVar.addView(this.H, wy4.b());
        }
        this.H.setOnClickListener(new so5(this, b3));
        this.H.e(this.I, false);
        this.H.setContentDescription(xo6.M0(2131747816, null));
        byte b4 = 3;
        if (z4) {
            this.J = new fb1(this, context);
            View view = new View(context);
            n9c.h(l8c.X6, this.resourceProvider, view);
            this.J.addView(view, mgf.d(-1, 1.0f / cn.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(cn.M(14.0f), cn.M(14.0f), cn.M(14.0f), cn.M(14.0f));
            this.J.addView(linearLayout, mgf.e(-1, -2, 87));
            f81 f81Var = new f81(this.resourceProvider, context, true);
            f81Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new pr2(R.drawable.profile_phone, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) xo6.M0(2131749120, null));
            f81Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(f81Var, mgf.q(-1, 48, 1.0f, j38.D1, 0, 0, 6, 0));
            f81Var.setOnClickListener(new so5(this, b4));
            f81 f81Var2 = new f81(this.resourceProvider, context, true);
            f81Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new pr2(R.drawable.profile_video, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) xo6.M0(2131749121, null));
            f81Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(f81Var2, mgf.q(-1, 48, 1.0f, j38.D1, 6, 0, 0, 0));
            f81Var2.setOnClickListener(new so5(this, (byte) 4));
            meVar.addView(this.J, mgf.e(-1, -2, 87));
            p0();
        }
        F0();
        dd ddVar = new dd(this, context);
        this.d = ddVar;
        meVar.addView(ddVar, mgf.e(-1, 0, 48));
        meVar.addView(this.actionBar);
        meVar.addView(this.f, mgf.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        meVar.addView(this.h);
        uo9 uo9Var5 = this.n;
        Objects.requireNonNull(uo9Var5);
        this.v0 = new p4d(uo9Var5, meVar, new uo5(uo9Var5, (byte) 0));
        this.n.J0(new to5(this, b4));
        eb1 eb1Var = new eb1(context, this.parentLayout);
        this.e = eb1Var;
        ((fp0) eb1Var.c).a(false, false);
        meVar.addView(this.e, mgf.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        View view2 = this.fragmentView;
        ro5 ro5Var = new ro5(this, b4);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(view2, ro5Var);
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.N) {
            cp5 cp5Var = this.w;
            if (cp5Var != null) {
                cp5Var.f();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == j38.T) {
                removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.n != null) {
            int intValue = ((Integer) objArr[0]).intValue();
            int childCount = this.n.getChildCount();
            int i3 = pq7.A5;
            if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.n.getChildAt(i4);
                if (childAt instanceof mp5) {
                    ((mp5) childAt).f(intValue);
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
        arrayList.add(new p9c(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        arrayList.add(new p9c(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f7));
        arrayList.add(new p9c(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.g7));
        arrayList.add(new p9c(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.h7));
        arrayList.add(new p9c(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.W6));
        arrayList.add(new p9c(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b6));
        arrayList.add(new p9c(this.n, 4, new Class[]{mp5.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.Ji));
        arrayList.add(new p9c(this.n, 4, new Class[]{mp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.c7));
        arrayList.add(new p9c(this.n, 4, new Class[]{mp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.d7));
        arrayList.add(new p9c(this.n, 4, new Class[]{mp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.e7));
        arrayList.add(new p9c(this.h.getSpansContainer(), 0, new Class[]{lp5.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Li));
        arrayList.add(new p9c(this.h.getSpansContainer(), 0, new Class[]{lp5.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Mi));
        arrayList.add(new p9c(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A6));
        arrayList.add(new p9c(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.s6));
        if (this.h0 != null) {
            arrayList.addAll(new ArrayList());
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        qx3 qx3Var;
        if (Build.VERSION.SDK_INT < 31 || (qx3Var = this.t0) == null) {
            return;
        }
        int M = cn.M(48.0f);
        int M2 = cn.M(48.0f) + this.g0;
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
        qx3Var.g((this.J == null || this.c.e <= 0.0f) ? 1 : 2, this.w0);
        qx3Var.e(this.v0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o0(boolean z) {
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
                            String M0 = xo6.M0(2131743172, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            efVar.X = xo6.M0(2131746333, null);
                            alertDialog$Builder.j(xo6.M0(2131754169, null), new ro5(this, b));
                            alertDialog$Builder.g(xo6.M0(2131747142, null), new ro5(this, (byte) 2));
                            showDialog(efVar);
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
        if (o0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        lp5 lp5Var = (lp5) view;
        if (lp5Var.H) {
            this.f0 = null;
            this.h.c(lp5Var);
            F0();
            t0();
            return;
        }
        lp5 lp5Var2 = this.f0;
        if (lp5Var2 != null) {
            lp5Var2.a();
        }
        this.f0 = lp5Var;
        lp5Var.b();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, j38.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, j38.T);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, j38.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, j38.T);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            oz4 oz4Var = this.f;
            if (oz4Var != null) {
                oz4Var.updateColors();
            }
            wy4 wy4Var = this.H;
            if (wy4Var != null) {
                wy4Var.updateColors();
            }
            G0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void p0() {
        fb1 fb1Var = this.J;
        if (fb1Var == null) {
            return;
        }
        float f = this.c.e;
        fb1Var.setTranslationY((1.0f - f) * cn.M(12.0f));
        this.J.setAlpha(f);
        this.J.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // opd
    public final void q(rqd rqdVar) {
        this.r0 = rqdVar.a.f(8).d;
        q0();
    }

    public final void q0() {
        wy4 wy4Var = this.H;
        if (wy4Var != null) {
            wy4Var.setTranslationY(-Math.max(this.q0, this.r0));
        }
    }

    public final void r0() {
        if (this.n.f1()) {
            this.n.setClipBounds(null);
            return;
        }
        int M = (int) ((cn.M(76.0f) + this.q0) * this.c.e);
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + cn.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int y = yz6.y(b, this.n.getMeasuredHeight(), M);
        Rect rect = this.s0;
        rect.set(0, measuredHeight, measuredWidth, y);
        this.n.setClipBounds(rect);
    }

    public final void s0() {
        int M = this.U ? cn.M(76.0f) : 0;
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + cn.M(r3 + 48) + ((int) this.b.f), 0, cn.M(this.a) + this.q0 + M);
        this.s.setPadding(0, 0, 0, this.q0);
    }

    public final void t0() {
        long j;
        int childCount = this.n.getChildCount();
        byte b = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof mp5) {
                mp5 mp5Var = (mp5) childAt;
                Object object = mp5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    if (object instanceof String) {
                        String str = (String) object;
                        if ("premium".equalsIgnoreCase(str)) {
                            mp5Var.c(this.b0 != null, true);
                            mp5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            mp5Var.c(this.c0 != null, true);
                            mp5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    mv6 mv6Var = this.N;
                    if (mv6Var == null || mv6Var.h(j) < 0) {
                        mp5Var.c(this.d0.h(j) >= 0, true);
                        mp5Var.setCheckBoxEnabled(true);
                    } else {
                        mp5Var.c(true, false);
                        mp5Var.setCheckBoxEnabled(false);
                    }
                }
            } else if (childAt instanceof vh5) {
                this.n.getClass();
                if (RecyclerView.U(childAt) == this.w.w) {
                    ((vh5) childAt).a((this.b0 == null && this.d0.i()) ? "" : xo6.M0(2131751380, null), new so5(this, b));
                }
            }
        }
    }

    public final void u0(Canvas canvas, RectF rectF, Paint paint) {
        lb5 lb5Var;
        canvas.drawRect(rectF, paint);
        if (!yxa.f() || (lb5Var = this.u0) == null) {
            return;
        }
        lb5Var.h(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
        int alpha = paint.getAlpha();
        paint.setAlpha(j38.H2);
        canvas.drawRect(rectF, paint);
        paint.setAlpha(alpha);
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i != 3) {
            if (i == 4) {
                p0();
                r0();
                return;
            }
            return;
        }
        int paddingTop = this.n.getPaddingTop();
        s0();
        oz4 oz4Var = this.f;
        ig4 ig4Var2 = this.b;
        oz4Var.setTranslationY(ig4Var2.f);
        r0();
        this.e.setTranslationY(cn.M(48.0f) + ig4Var2.f);
        this.d.invalidate();
        int paddingTop2 = this.n.getPaddingTop();
        if (paddingTop2 == paddingTop || ((fp0) this.e.c).f) {
            return;
        }
        this.n.scrollBy(0, paddingTop - paddingTop2);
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
        cp5 cp5Var = this.w;
        byte b = 0;
        if (i == cp5Var.x) {
            int i2 = this.currentAccount;
            h8c h8cVar = this.resourceProvider;
            to5 to5Var = new to5(this, b);
            ef efVar = new ef(3, null, context);
            efVar.r(500L);
            TLMethod_phone_createConferenceCall tLMethod_phone_createConferenceCall = new TLMethod_phone_createConferenceCall();
            tLMethod_phone_createConferenceCall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_createConferenceCall, new ax0(i2, (Object) efVar, (Object) context, (Object) h8cVar, (Object) to5Var, (byte) 1));
            return;
        }
        long j2 = this.L;
        if (i == 0 && cp5Var.J != 0 && !cp5Var.n) {
            rn8 rn8Var = new rn8(context, this, this.M, this.K, j2 != 0);
            this.h0 = rn8Var;
            showDialog(rn8Var);
            return;
        }
        if (view instanceof mp5) {
            mp5 mp5Var = (mp5) view;
            if (mp5Var.r) {
                lp5 lp5Var = this.b0;
                if (lp5Var == null) {
                    lp5 lp5Var2 = new lp5(this.f.r.getContext(), "premium");
                    this.b0 = lp5Var2;
                    this.h.a(lp5Var2);
                    this.b0.setOnClickListener(this);
                } else {
                    this.h.c(lp5Var);
                    this.b0 = null;
                }
                t0();
                return;
            }
            if (mp5Var.s) {
                lp5 lp5Var3 = this.c0;
                if (lp5Var3 == null) {
                    lp5 lp5Var4 = new lp5(this.f.r.getContext(), "miniapps");
                    this.c0 = lp5Var4;
                    this.h.a(lp5Var4);
                    this.c0.setOnClickListener(this);
                } else {
                    this.h.c(lp5Var3);
                    this.c0 = null;
                }
                t0();
                return;
            }
            Object object = mp5Var.getObject();
            boolean z = object instanceof TLRPC.User;
            if (z) {
                j = ((TLRPC.User) object).id;
            } else if (!(object instanceof TLRPC.Chat)) {
                return;
            } else {
                j = -((TLRPC.Chat) object).id;
            }
            mv6 mv6Var = this.N;
            if (mv6Var == null || mv6Var.h(j) < 0) {
                if (mp5Var.S) {
                    int i3 = -this.p0;
                    this.p0 = i3;
                    cn.E3(i3, mp5Var, null);
                    tz0.H.a();
                    String r = j >= 0 ? uwc.r(pq7.v1(this.currentAccount).a2(Long.valueOf(j))) : "";
                    (pq7.v1(this.currentAccount).R3() ? d61.b0(this).Q(R.raw.star_premium_2, 36, cn.W2(xo6.a0(null, null, 2131743206, r))) : d61.b0(this).K(R.raw.star_premium_2, cn.W2(xo6.a0(null, null, 2131743206, r)), xo6.M0(2131743205, null), new to5(this, (byte) 2))).j();
                    return;
                }
                lp5 lp5Var5 = (lp5) this.d0.f(j);
                if (lp5Var5 != null) {
                    this.h.c(lp5Var5);
                } else {
                    int i4 = this.O;
                    if (i4 != 0 && this.d0.m() == i4) {
                        return;
                    }
                    if (this.Q == 0 && this.d0.m() == getMessagesController().T2) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = xo6.M0(R.string.AppName, null);
                        ef efVar2 = alertDialog$Builder.a;
                        efVar2.V = M0;
                        efVar2.X = xo6.M0(2131744818, null);
                        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                        showDialog(efVar2);
                        return;
                    }
                    if (z) {
                        TLRPC.User user = (TLRPC.User) object;
                        if (this.V && user.bot) {
                            if (j2 != 0) {
                                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j2));
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                boolean w = hh2.w(4, N0);
                                ef efVar3 = alertDialog$Builder2.a;
                                if (w) {
                                    efVar3.V = xo6.M0(2131754454, null);
                                    efVar3.X = xo6.M0(2131754453, null);
                                    alertDialog$Builder2.j(xo6.M0(2131754459, null), new x44(this, user, (byte) 8));
                                    alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                                } else {
                                    efVar3.X = xo6.M0(2131752509, null);
                                    alertDialog$Builder2.j(xo6.M0(2131747393, null), null);
                                }
                                showDialog(efVar3);
                                return;
                            }
                            if (user.bot_nochats) {
                                try {
                                    d61.b0(this).t(xo6.M0(2131753063, null), null).j();
                                    return;
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                    return;
                                }
                            }
                        }
                        getMessagesController().n4(user, !this.X, false);
                    } else if (object instanceof TLRPC.Chat) {
                        getMessagesController().f4((TLRPC.Chat) object, !this.X);
                    }
                    lp5 lp5Var6 = new lp5(this.f.r.getContext(), object);
                    this.h.a(lp5Var6);
                    lp5Var6.setOnClickListener(this);
                }
                F0();
                if (this.X || this.W) {
                    cn.I3(this.f.r);
                } else {
                    t0();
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
            arrayList.add(getMessagesController().a2(Long.valueOf(this.d0.j(i2))));
        }
        yo5 yo5Var = this.y;
        if (yo5Var != null) {
            yo5Var.h(i, arrayList);
        }
        finishFragment();
    }

    @Override // opd
    public final void V() {
    }

    @Override // opd
    public final void z() {
    }

    public void z0(HashSet hashSet) {
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
