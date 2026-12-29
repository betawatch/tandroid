// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class kb6 extends d01 implements ax7 {
    public static final /* synthetic */ int Q2 = 0;
    public w61 A2;
    public Runnable B2;
    public boolean C2;
    public hg9 D2;
    public final e E2;
    public ub F2;
    public jb6 G2;
    public boolean H2;
    public bxb I2;
    public final mo4 J2;
    public Runnable K2;
    public int L2;
    public final w61 M2;
    public int N2;
    public int O2;
    public String P2;
    public int R1;
    public boolean S1;
    public int T1;
    public long U1;
    public ujd V1;
    public ki1 W1;
    public ib6 X1;
    public boolean Y1;
    public boolean Z1;
    public pd2 a2;
    public final int b2;
    public final ArrayList c2;
    public boolean d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public int l2;
    public int m2;
    public int n2;
    public ArrayList o2;
    public boolean p2;
    public int q2;
    public hb6 r2;
    public final HashSet s2;
    public final ArrayList t2;
    public final ArrayList u2;
    public ArrayList v2;
    public ArrayList w2;
    public ArrayList x2;
    public ab6 y2;
    public final TextView z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb6(int i, int i2, ule uleVar, Context context, e eVar) {
        super(context, eVar, false, c1(i), uleVar);
        byte b = 0;
        this.T1 = -1;
        this.Z1 = false;
        this.c2 = new ArrayList();
        this.f2 = -1;
        this.g2 = -1;
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        this.k2 = -1;
        this.l2 = -1;
        this.m2 = -1;
        this.n2 = -1;
        this.q2 = -1;
        this.s2 = new HashSet();
        this.t2 = new ArrayList();
        this.u2 = new ArrayList();
        this.v2 = new ArrayList();
        this.w2 = new ArrayList();
        this.x2 = new ArrayList();
        this.C2 = false;
        this.L2 = 0;
        this.O2 = -4;
        E(yle.u0(yle.b5, this.K0));
        this.N2 = this.I0;
        this.E2 = eVar;
        this.a = i2;
        this.b2 = i;
        S0();
        t1();
        byte b2 = 19;
        byte b3 = 1;
        byte b4 = 2;
        if (i == 2) {
            this.C2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new ntd(), new va6(this, b));
        } else if (i == 5) {
            this.C2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new cnd(b2), new va6(this, b4));
        }
        s1();
        if (i == 32 || d1()) {
            mo4 mo4Var = new mo4(getContext());
            this.J2 = mo4Var;
            this.c.addView(mo4Var, euh.c(-1.0f, -1));
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35 || i == 31) {
            ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            ub ubVar = this.F2;
            if (ubVar != null) {
                ((ViewGroup) ubVar.getParent()).removeView(this.F2);
            }
            this.m1.setPadding(0, 0, 0, 0);
            TextView textView = new TextView(context);
            this.z2 = textView;
            textView.setGravity(17);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine(true);
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(nm.o());
            textView.setText(this.y2.getTextView().getText());
            ane.X(textView, yle.Bi, uleVar);
            textView.setOnClickListener(new ua6(this, b));
            int M = nm.M(8.0f);
            int i3 = yle.xi;
            int u0 = yle.u0(i3, uleVar);
            int i4 = yle.X5;
            int p = so2.p(yle.u0(i4, uleVar), ex7.E1);
            qw9 h0 = yle.h0(M, M, M, M, u0, p, p);
            wme M2 = ane.M(i3);
            wme g = ane.g(i4, ex7.E1);
            textView.setBackground(h0);
            ane.j(textView, h0, M2, g, uleVar);
        }
        if (i == 32) {
            ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            w61 w61Var = new w61(uleVar, context, true);
            this.M2 = w61Var;
            w61Var.k();
            w61Var.i(fj6.M0(2131753580, null), false, true);
            w61Var.setOnClickListener(new ua6(this, b3));
            this.b.addView(w61Var, euh.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new wa6(this, (byte) 3));
        }
        if (i == 19 || i == 18) {
            this.b.post(new wa6(this, (byte) 4));
        }
    }

    public static jb6 b1(int i, int i2) {
        jb6 jb6Var = new jb6();
        jb6Var.a = 0;
        jb6Var.d = null;
        jb6Var.e = null;
        jb6Var.f = null;
        jb6Var.b = 0;
        jb6Var.c = 0;
        if (i == 0) {
            jb6Var.b = mk7.w1(i2).r4.v1.f();
            jb6Var.c = mk7.w1(i2).r4.w1.f();
            jb6Var.a = R.drawable.msg_limit_pin;
            jb6Var.d = fj6.a0("LimitReachedPinDialogs", null, 2131748590, Integer.valueOf(jb6Var.b), Integer.valueOf(jb6Var.c));
            jb6Var.e = fj6.a0("LimitReachedPinDialogsPremium", null, 2131748588, Integer.valueOf(jb6Var.c));
            jb6Var.f = fj6.a0("LimitReachedPinDialogsLocked", null, 2131748589, Integer.valueOf(jb6Var.b));
            return jb6Var;
        }
        if (i == 33) {
            jb6Var.b = mk7.w1(i2).r4.z2.f();
            jb6Var.c = mk7.w1(i2).r4.A2.f();
            jb6Var.a = R.drawable.msg_limit_pin;
            jb6Var.d = fj6.a0(null, null, 2131748587, Integer.valueOf(jb6Var.b), Integer.valueOf(jb6Var.c));
            jb6Var.e = fj6.a0(null, null, 2131748585, Integer.valueOf(jb6Var.c));
            jb6Var.f = fj6.a0(null, null, 2131748586, Integer.valueOf(jb6Var.b));
            return jb6Var;
        }
        if (i == 2) {
            jb6Var.b = mk7.w1(i2).r4.z3.f();
            jb6Var.c = mk7.w1(i2).r4.x1.f();
            jb6Var.a = R.drawable.msg_limit_links;
            jb6Var.d = fj6.a0("LimitReachedPublicLinks", null, 2131748583, Integer.valueOf(jb6Var.b), Integer.valueOf(jb6Var.c));
            jb6Var.e = fj6.a0("LimitReachedPublicLinksPremium", null, 2131748581, Integer.valueOf(jb6Var.c));
            jb6Var.f = fj6.a0("LimitReachedPublicLinksLocked", null, 2131748582, Integer.valueOf(jb6Var.b));
            return jb6Var;
        }
        if (i == 12) {
            jb6Var.b = mk7.w1(i2).r4.M1.f();
            jb6Var.c = mk7.w1(i2).r4.L3.f();
            jb6Var.a = R.drawable.msg_limit_links;
            jb6Var.d = fj6.a0("LimitReachedFolderLinks", null, 2131748596, Integer.valueOf(jb6Var.b), Integer.valueOf(jb6Var.c));
            jb6Var.e = fj6.a0("LimitReachedFolderLinksPremium", null, 2131748594, Integer.valueOf(jb6Var.c));
            jb6Var.f = fj6.a0("LimitReachedFolderLinksLocked", null, 2131748595, Integer.valueOf(jb6Var.b));
            return jb6Var;
        }
        if (i == 13) {
            jb6Var.b = mk7.w1(i2).r4.V1.f();
            jb6Var.c = mk7.w1(i2).r4.M3.f();
            jb6Var.a = R.drawable.msg_limit_folder;
            jb6Var.d = fj6.a0("LimitReachedSharedFolders", null, 2131748579, Integer.valueOf(jb6Var.b), Integer.valueOf(jb6Var.c));
            jb6Var.e = fj6.a0("LimitReachedSharedFoldersPremium", null, 2131748577, Integer.valueOf(jb6Var.c));
            jb6Var.f = fj6.a0("LimitReachedSharedFoldersLocked", null, 2131748578, Integer.valueOf(jb6Var.b));
            return jb6Var;
        }
        if (i == 3) {
            jb6Var.b = mk7.w1(i2).r4.r1.f();
            jb6Var.c = mk7.w1(i2).r4.s1.f();
            jb6Var.a = R.drawable.msg_limit_folder;
            jb6Var.d = fj6.a0("LimitReachedFolders", null, 2131748593, Integer.valueOf(jb6Var.b), Integer.valueOf(jb6Var.c));
            jb6Var.e = fj6.a0("LimitReachedFoldersPremium", null, 2131748591, Integer.valueOf(jb6Var.c));
            jb6Var.f = fj6.a0("LimitReachedFoldersLocked", null, 2131748592, Integer.valueOf(jb6Var.b));
            return jb6Var;
        }
        if (i == 4) {
            jb6Var.b = mk7.w1(i2).r4.t1.f();
            jb6Var.c = mk7.w1(i2).r4.u1.f();
            jb6Var.a = R.drawable.msg_limit_chats;
            jb6Var.d = fj6.a0("LimitReachedChatInFolders", null, 2131748611, Integer.valueOf(jb6Var.b), Integer.valueOf(jb6Var.c));
            jb6Var.e = fj6.a0("LimitReachedChatInFoldersPremium", null, 2131748609, Integer.valueOf(jb6Var.c));
            jb6Var.f = fj6.a0("LimitReachedChatInFoldersLocked", null, 2131748610, Integer.valueOf(jb6Var.b));
            return jb6Var;
        }
        if (i == 5) {
            jb6Var.b = mk7.w1(i2).r4.D3.f();
            jb6Var.c = mk7.w1(i2).r4.E3.f();
            jb6Var.a = R.drawable.msg_limit_groups;
            jb6Var.d = fj6.a0("LimitReachedCommunities", null, 2131748608, Integer.valueOf(jb6Var.b), Integer.valueOf(jb6Var.c));
            jb6Var.e = fj6.a0("LimitReachedCommunitiesPremium", null, 2131748606, Integer.valueOf(jb6Var.c));
            jb6Var.f = fj6.a0("LimitReachedCommunitiesLocked", null, 2131748607, Integer.valueOf(jb6Var.b));
            return jb6Var;
        }
        if (i == 6) {
            jb6Var.b = 100;
            jb6Var.c = ex7.d3;
            jb6Var.a = R.drawable.msg_limit_folder;
            jb6Var.d = fj6.a0("LimitReachedFileSize", null, 2131748599, "2 GB", "4 GB");
            jb6Var.e = fj6.a0("LimitReachedFileSizePremium", null, 2131748597, "4 GB");
            jb6Var.f = fj6.a0("LimitReachedFileSizeLocked", null, 2131748598, "2 GB");
            return jb6Var;
        }
        if (i == 7) {
            jb6Var.b = 3;
            jb6Var.c = 4;
            jb6Var.a = R.drawable.msg_limit_accounts;
            jb6Var.d = fj6.a0("LimitReachedAccounts", null, 2131748613, 3, Integer.valueOf(jb6Var.c));
            jb6Var.e = fj6.a0("LimitReachedAccountsPremium", null, 2131748612, Integer.valueOf(jb6Var.c));
            jb6Var.f = fj6.a0("LimitReachedAccountsPremium", null, 2131748612, Integer.valueOf(jb6Var.b));
            return jb6Var;
        }
        if (i == 11) {
            jb6Var.b = 0;
            jb6Var.c = 0;
            jb6Var.a = R.drawable.msg_limit_links;
            jb6Var.d = fj6.a0("LimitReachedAccounts", null, 2131748613, 0, Integer.valueOf(jb6Var.c));
            jb6Var.e = "";
            jb6Var.f = "";
            return jb6Var;
        }
        if (i == 14) {
            jb6Var.b = mk7.w1(i2).r4.N1.f();
            jb6Var.c = mk7.w1(i2).r4.O1.f();
            jb6Var.a = R.drawable.msg_limit_stories;
            jb6Var.d = fj6.H(',', "LimitReachedStoriesCount2First", jb6Var.b) + "\n" + fj6.H(',', "LimitReachedStoriesCount2Second", jb6Var.c);
            jb6Var.e = fj6.H(',', "LimitReachedStoriesCount2Premium", jb6Var.c);
            jb6Var.f = fj6.H(',', "LimitReachedStoriesCount2Premium", jb6Var.b);
            return jb6Var;
        }
        if (i == 15) {
            jb6Var.b = mk7.w1(i2).r4.R1.f();
            jb6Var.c = mk7.w1(i2).r4.S1.f();
            jb6Var.a = R.drawable.msg_limit_stories;
            jb6Var.d = fj6.a0("LimitReachedStoriesWeekly", null, 2131748565, Integer.valueOf(jb6Var.b), Integer.valueOf(jb6Var.c));
            jb6Var.e = fj6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748564, Integer.valueOf(jb6Var.c));
            jb6Var.f = fj6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748564, Integer.valueOf(jb6Var.b));
            return jb6Var;
        }
        if (i == 16) {
            jb6Var.b = mk7.w1(i2).r4.T1.f();
            jb6Var.c = mk7.w1(i2).r4.U1.f();
            jb6Var.a = R.drawable.msg_limit_stories;
            jb6Var.d = fj6.a0("LimitReachedStoriesMonthly", null, 2131748567, Integer.valueOf(jb6Var.b), Integer.valueOf(jb6Var.c));
            jb6Var.e = fj6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748566, Integer.valueOf(jb6Var.c));
            jb6Var.f = fj6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748566, Integer.valueOf(jb6Var.b));
            return jb6Var;
        }
        if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return jb6Var;
        }
        jb6Var.b = mk7.w1(i2).r4.T1.f();
        jb6Var.c = mk7.w1(i2).r4.U1.f();
        jb6Var.a = R.drawable.filled_limit_boost;
        jb6Var.d = fj6.a0("LimitReachedStoriesMonthly", null, 2131748567, Integer.valueOf(jb6Var.b), Integer.valueOf(jb6Var.c));
        jb6Var.e = fj6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748566, Integer.valueOf(jb6Var.c));
        jb6Var.f = fj6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748566, Integer.valueOf(jb6Var.b));
        return jb6Var;
    }

    public static boolean c1(int i) {
        return i == 0 || i == 33 || i == 3 || i == 4 || i == 6 || i == 7 || i == 12 || i == 13 || i == 14 || i == 15 || i == 16;
    }

    public static String h1(int i) {
        switch (i) {
            case 0:
                return "double_limits__dialog_pinned";
            case 1:
            case 7:
            case 11:
            default:
                return null;
            case 2:
                return "double_limits__channels_public";
            case 3:
                return "double_limits__dialog_filters";
            case 4:
                return "double_limits__dialog_filters_chats";
            case 5:
                return "double_limits__channels";
            case 6:
                return "double_limits__upload_max_fileparts";
            case 8:
                return "double_limits__caption_length";
            case 9:
                return "double_limits__saved_gifs";
            case 10:
                return "double_limits__stickers_faved";
            case 12:
                return "double_limits__chatlist_invites";
            case 13:
                return "double_limits__chatlists_joined";
        }
    }

    public static void j1(e eVar, ujd ujdVar, ki1 ki1Var, long j, boolean z) {
        if (ujdVar == null || ki1Var == null || eVar.getContext() == null) {
            return;
        }
        kb6 kb6Var = new kb6(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
        kb6Var.n1(ki1Var);
        kb6Var.m1(ujdVar, true);
        kb6Var.o1(j);
        if (z) {
            eVar.showDialog(kb6Var);
        } else {
            kb6Var.show();
        }
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        return new vc(this, (byte) 10);
    }

    @Override // d01
    public final CharSequence F0() {
        int i = this.b2;
        if (i == 11) {
            return fj6.M0(2131752332, null);
        }
        if (i == 34) {
            return fj6.M0(2131752565, null);
        }
        if (i == 35) {
            return fj6.M0(2131743289, null);
        }
        switch (i) {
            case 18:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
                return fj6.M0(2131743289, null);
            case 19:
            case ex7.S /* 30 */:
                return fj6.M0(e1() ? 2131753580 : 2131753618, null);
            case 31:
                return fj6.M0(2131753555, null);
            case 32:
                return fj6.M0(2131753580, null);
            default:
                return fj6.M0(2131748614, null);
        }
    }

    @Override // d01
    public final void L0(uwa uwaVar) {
        int i;
        Context context = uwaVar.getContext();
        w61 w61Var = new w61(this.K0, context, true);
        this.A2 = w61Var;
        w61Var.setFlickeringLoading(true);
        this.A2.i(fj6.M0(2131753619, null), false, true);
        byte b = 2;
        this.A2.setOnClickListener(new ua6(this, b));
        ab6 ab6Var = new ab6(this, context, this.K0);
        this.y2 = ab6Var;
        u0i.b(ab6Var, 0.02f, 1.2f);
        if (!this.r1 && (i = this.b2) != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23) {
            byte b2 = 21;
            if (i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                ub ubVar = new ub(b2, context, this);
                this.F2 = ubVar;
                ane.h(yle.b5, this.K0, ubVar);
                uwaVar.addView(this.F2, euh.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        }
        ab6 ab6Var2 = this.y2;
        float f = (this.v0 / nm.p) + 16.0f;
        uwaVar.addView(ab6Var2, euh.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = nm.M(72.0f);
        ch9 ch9Var = this.m1;
        ch9Var.setPadding(0, 0, 0, M);
        ch9Var.setClipToPadding(false);
        ch9Var.setClipChildren(false);
        ch9Var.setOnItemClickListener(new el4(this, (byte) 11));
        ch9Var.setOnItemLongClickListener(new xa6(this, b));
        this.y2.y.setOnClickListener(new wy5(this, context, (byte) 6));
        this.y2.r.setOnClickListener(new ua6(this, (byte) 3));
        this.D2 = new hg9(ch9Var, true);
    }

    public final void U0(final jh6 jh6Var, boolean z) {
        if (!jh6Var.a() || z) {
            final byte b = 1;
            jh6Var.setLoading(true);
            mk7.w1(this.a).I0();
            long j = this.U1;
            int i = this.W1.g;
            final byte b2 = 0;
            mp0.a(-j, Arrays.asList(Integer.valueOf(i)), new ubf(this) { // from class: za6
                public final /* synthetic */ kb6 b;

                {
                    this.b = this;
                }

                @Override // ubf
                public final void a(Object obj) {
                    byte b3 = b2;
                    jh6 jh6Var2 = jh6Var;
                    kb6 kb6Var = this.b;
                    switch (b3) {
                        case 0:
                            mk7.w1(kb6Var.a).I0().a(kb6Var.U1, new xi7(kb6Var, jh6Var2, (vjd) obj, (byte) 27));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.A(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    nm.i3(new m66(kb6Var, jh6Var2, (byte) 12), intValue * 1000);
                                    break;
                                } else {
                                    xo0.g(intValue);
                                }
                            }
                            jh6Var2.setLoading(false);
                            break;
                    }
                }
            }, new ubf(this) { // from class: za6
                public final /* synthetic */ kb6 b;

                {
                    this.b = this;
                }

                @Override // ubf
                public final void a(Object obj) {
                    byte b3 = b;
                    jh6 jh6Var2 = jh6Var;
                    kb6 kb6Var = this.b;
                    switch (b3) {
                        case 0:
                            mk7.w1(kb6Var.a).I0().a(kb6Var.U1, new xi7(kb6Var, jh6Var2, (vjd) obj, (byte) 27));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.A(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    nm.i3(new m66(kb6Var, jh6Var2, (byte) 12), intValue * 1000);
                                    break;
                                } else {
                                    xo0.g(intValue);
                                }
                            }
                            jh6Var2.setLoading(false);
                            break;
                    }
                }
            });
        }
    }

    public final void V0() {
        if (this.A2.isAttachedToWindow()) {
            U0(this.A2, false);
            return;
        }
        w61 w61Var = this.M2;
        if (w61Var == null || !w61Var.isAttachedToWindow()) {
            U0(this.y2, false);
        } else {
            U0(w61Var, false);
        }
    }

    public int W0() {
        return 0;
    }

    public final String X0() {
        ujd ujdVar = this.V1;
        if (ujdVar != null && !TextUtils.isEmpty(ujdVar.boost_url)) {
            return this.V1.boost_url;
        }
        int i = this.a;
        long j = this.U1;
        mk7 w1 = mk7.w1(i);
        long j2 = -j;
        bxb O0 = w1.O0(Long.valueOf(j2));
        if (TextUtils.isEmpty(qe2.K(O0, false))) {
            return zt6.n(j2, "https://t.me/boost/?c=");
        }
        return "https://t.me/boost/" + qe2.K(O0, false);
    }

    public final String Y0(boolean z) {
        String str;
        int i;
        if (this.b2 == 32) {
            bxb a1 = a1();
            dxb P0 = mk7.w1(this.a).P0(-this.U1);
            return fj6.G(Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0), "BoostingRemoveRestrictionsSubtitle", a1 == null ? "" : a1.title);
        }
        bxb O0 = mk7.w1(this.a).O0(Long.valueOf(-this.U1));
        if (O0 == null) {
            str = fj6.M0(e1() ? 2131754872 : 2131754900, null);
        } else {
            str = O0.title;
        }
        ujd ujdVar = this.V1;
        boolean z2 = ujdVar.boosts == ujdVar.current_level_boosts;
        if (f1() && this.V1.next_level_boosts != 0 && z) {
            i = e1() ? 2131749062 : 2131752283;
            ujd ujdVar2 = this.V1;
            int i2 = ujdVar2.next_level_boosts - ujdVar2.boosts;
            return fj6.a0(null, null, i, str, fj6.G(i2, "MoreBoosts", Integer.valueOf(i2)));
        }
        if (z2 && this.W1.d) {
            if (this.V1.level == 1) {
                return fj6.a0(null, null, e1() ? 2131749135 : 2131752386, new Object[0]);
            }
            return fj6.a0(null, null, e1() ? 2131749134 : 2131752385, Integer.valueOf(this.V1.level), fj6.G(this.V1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.W1.d;
        ujd ujdVar3 = this.V1;
        if (z3) {
            if (ujdVar3.level == 0) {
                i = e1() ? 2131749062 : 2131752283;
                ujd ujdVar4 = this.V1;
                int i3 = ujdVar4.next_level_boosts - ujdVar4.boosts;
                return fj6.a0(null, null, i, str, fj6.G(i3, "MoreBoosts", Integer.valueOf(i3)));
            }
            if (ujdVar3.next_level_boosts == 0) {
                return fj6.a0(null, null, e1() ? 2131749134 : 2131752385, Integer.valueOf(this.V1.level), fj6.G(this.V1.level + 1, "BoostStories", new Object[0]));
            }
            i = e1() ? 2131749062 : 2131752283;
            ujd ujdVar5 = this.V1;
            int i4 = ujdVar5.next_level_boosts - ujdVar5.boosts;
            return fj6.a0(null, null, i, str, fj6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        if (ujdVar3.level == 0) {
            i = e1() ? 2131749062 : 2131752283;
            ujd ujdVar6 = this.V1;
            int i5 = ujdVar6.next_level_boosts - ujdVar6.boosts;
            return fj6.a0(null, null, i, str, fj6.G(i5, "MoreBoosts", Integer.valueOf(i5)));
        }
        if (ujdVar3.next_level_boosts == 0) {
            return fj6.a0(null, null, e1() ? 2131749134 : 2131752385, Integer.valueOf(this.V1.level), fj6.G(this.V1.level + 1, "BoostStories", new Object[0]));
        }
        i = e1() ? 2131749062 : 2131752283;
        ujd ujdVar7 = this.V1;
        int i6 = ujdVar7.next_level_boosts - ujdVar7.boosts;
        return fj6.a0(null, null, i, str, fj6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
    }

    public final String Z0() {
        ujd ujdVar = this.V1;
        if (ujdVar.next_level_boosts == 0) {
            return fj6.a0("BoostsMaxLevelReached", null, 2131753113, new Object[0]);
        }
        if (ujdVar.level > 0 && !this.W1.d) {
            return fj6.M0(e1() ? 2131753580 : 2131753618, null);
        }
        boolean z = this.Y1;
        int i = this.b2;
        if (!z) {
            if (i == 32) {
                return fj6.M0(e1() ? 2131753580 : 2131753618, null);
            }
            if (this.W1.d) {
                return fj6.M0(e1() ? 2131742150 : 2131742152, null);
            }
            return fj6.M0(e1() ? 2131753482 : 2131753483, null);
        }
        if (i == 32) {
            return fj6.M0(e1() ? 2131753580 : 2131753618, null);
        }
        bxb O0 = mk7.w1(this.a).O0(Long.valueOf(-this.U1));
        if (this.W1.d) {
            return fj6.a0("YouBoostedChannel2", null, 2131742151, O0.title);
        }
        return fj6.M0(e1() ? 2131753580 : 2131753618, null);
    }

    public final bxb a1() {
        return mk7.w1(this.a).O0(Long.valueOf(-this.U1));
    }

    public final boolean d1() {
        int i = this.b2;
        return i == 19 || i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 27 || i == 28 || i == 23 || i == 30 || i == 35;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dxb P0;
        if (i != ex7.Y2) {
            if (i != ex7.X2) {
                if (i == ex7.W2) {
                    dismiss();
                    return;
                }
                return;
            }
            vjd vjdVar = (vjd) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            ujd ujdVar = (ujd) objArr[3];
            if (ujdVar == null || this.W1 == null) {
                return;
            }
            this.V1.boosts += intValue;
            if (this.b2 == 32 && (P0 = mk7.w1(this.a).P0(-this.U1)) != null) {
                P0.boosts_applied += intValue;
            }
            g1();
            m1(ujdVar, this.Y1);
            ki1 ki1Var = this.W1;
            ki1Var.m = this.V1.next_level_boosts <= 0;
            ki1Var.l = true;
            ki1Var.a(vjdVar);
            if (i1()) {
                o41 Q = new v41(this.c, this.K0).Q(R.raw.ic_boosts_replace, 30, fj6.G(intValue, "BoostingReassignedFromPlural", fj6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                Q.j = 4000;
                Q.k(true);
                return;
            }
            return;
        }
        bxb bxbVar = (bxb) objArr[0];
        boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
        e eVar = this.q1;
        e lastFragment = eVar.getParentLayout().getLastFragment();
        if (lastFragment instanceof ma2) {
            List fragmentStack = eVar.getParentLayout().getFragmentStack();
            e eVar2 = fragmentStack.size() >= 2 ? (e) oq1.n(2, fragmentStack) : null;
            e eVar3 = fragmentStack.size() >= 3 ? (e) oq1.n(3, fragmentStack) : null;
            r6 = fragmentStack.size() >= 4 ? (e) oq1.n(4, fragmentStack) : null;
            if (eVar2 instanceof bb2) {
                ((ActionBarLayout) eVar.getParentLayout()).c0(eVar2, false);
            }
            dismiss();
            if (!booleanValue) {
                lastFragment.finishFragment();
                xo0.f(eVar3, bxbVar, false);
                return;
            } else {
                if (eVar3 instanceof ProfileActivity) {
                    ((ActionBarLayout) eVar.getParentLayout()).c0(eVar3, false);
                }
                lastFragment.finishFragment();
                xo0.f(r6, bxbVar, true);
                return;
            }
        }
        if ((lastFragment instanceof yv1) && booleanValue) {
            xo0.f(lastFragment, bxbVar, true);
            return;
        }
        if ((lastFragment instanceof kj1) && booleanValue) {
            List fragmentStack2 = eVar.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                e eVar4 = (e) fragmentStack2.get(size);
                if ((eVar4 instanceof yv1) || (eVar4 instanceof an3)) {
                    r6 = eVar4;
                    break;
                }
                arrayList.add(eVar4);
            }
            if (r6 != null) {
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((ActionBarLayout) eVar.getParentLayout()).c0((e) obj, false);
                }
                eVar.finishFragment();
                dismiss();
                xo0.f(r6, bxbVar, true);
                return;
            }
            return;
        }
        rlb rlbVar = rlb.K2;
        if (!booleanValue) {
            if (rlbVar == null || !rlbVar.d) {
                dismiss();
                xo0.f(LaunchActivity.R(), bxbVar, false);
                return;
            }
            yv1 ra = yv1.ra(-bxbVar.id);
            LaunchActivity.R().presentFragment(ra, false, false);
            rlb.w();
            dismiss();
            xo0.f(ra, bxbVar, false);
            return;
        }
        if (rlbVar != null && rlbVar.d) {
            yv1 ra2 = yv1.ra(-bxbVar.id);
            LaunchActivity.R().presentFragment(ra2, false, false);
            rlb.w();
            dismiss();
            xo0.f(ra2, bxbVar, true);
            return;
        }
        List fragmentStack3 = eVar.getParentLayout().getFragmentStack();
        r6 = fragmentStack3.size() >= 2 ? (e) oq1.n(2, fragmentStack3) : null;
        eVar.finishFragment();
        dismiss();
        if (r6 instanceof yv1) {
            xo0.f(r6, bxbVar, true);
        }
    }

    public final boolean e1() {
        return !qe2.V(mk7.w1(this.a).O0(Long.valueOf(-this.U1)));
    }

    public final boolean f1() {
        return d1() && qe2.N(a1());
    }

    public final void g1() {
        hb6 hb6Var = this.r2;
        ujd ujdVar = this.V1;
        int i = ujdVar.boosts;
        int i2 = ujdVar.next_level_boosts - ujdVar.current_level_boosts;
        hb6Var.b++;
        hb6Var.a = mvh.a((i - r2) / i2, 0.0f, 1.0f);
        hb6Var.d0 = true;
        hb6Var.e0 = hb6Var.n;
        hb6Var.j(i, true);
        hb6Var.M.requestLayout();
        hb6Var.requestLayout();
    }

    public final boolean i1() {
        int f;
        int i;
        int f2;
        int i2;
        int f3;
        int i3;
        int f4;
        int i4;
        int f5;
        int i5;
        ex7 f6 = ex7.f(this.a);
        ujd ujdVar = this.V1;
        ki1 ki1Var = this.W1;
        ki1Var.getClass();
        ki1 ki1Var2 = new ki1();
        ki1Var2.a = ki1Var.a;
        ki1Var2.b = ki1Var.b;
        ki1Var2.c = ki1Var.c;
        ki1Var2.d = ki1Var.d;
        ki1Var2.e = ki1Var.e;
        ki1Var2.g = ki1Var.g;
        ki1Var2.h = ki1Var.h;
        ki1Var2.i = ki1Var.i;
        ki1Var2.j = ki1Var.j;
        ki1Var2.k = ki1Var.k;
        ki1Var2.m = ki1Var.m;
        byte b = 2;
        f6.m(ex7.v3, ujdVar, ki1Var2, Long.valueOf(this.U1));
        w61 w61Var = this.M2;
        if (w61Var != null) {
            dxb P0 = mk7.w1(this.a).P0(-this.U1);
            int max = Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0);
            if (max == 0) {
                ex7.f(this.a).m(ex7.u3, new Object[0]);
                dismiss();
                return false;
            }
            w61Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new h7(b));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.X1, transitionSet);
        ib6 ib6Var = this.X1;
        mo0 mo0Var = ib6Var.c;
        int indexOfChild = ib6Var.indexOfChild(ib6Var.b);
        kb6 kb6Var = ib6Var.e;
        if (kb6Var.Y1) {
            int indexOfChild2 = ib6Var.indexOfChild(ib6Var.d);
            ib6Var.removeView(ib6Var.d);
            ib6Var.d.removeView(ib6Var.a);
            ib6Var.d.removeView(mo0Var);
            LinearLayout linearLayout = new LinearLayout(ib6Var.getContext());
            ib6Var.d = linearLayout;
            linearLayout.setOrientation(0);
            ib6Var.d.setWeightSum(1.0f);
            ib6Var.d.addView(ib6Var.a, euh.p(-2, -2, 1.0f, 0));
            ib6Var.d.addView(mo0Var, euh.t(-2, -2, 48, 0, 2, 0, 0));
            ib6Var.addView(ib6Var.d, indexOfChild2, euh.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = ib6Var.indexOfChild(ib6Var.a);
            ib6Var.removeView(ib6Var.a);
            TextView textView = new TextView(ib6Var.getContext());
            ib6Var.a = textView;
            textView.setTypeface(nm.o());
            ib6Var.a.setTextSize(1, 20.0f);
            ane.X(ib6Var.a, yle.A6, kb6Var.K0);
            ib6Var.a.setGravity(17);
            ib6Var.addView(ib6Var.a, indexOfChild3, euh.t(-2, -2, 1, 0, 22, 0, 0));
        }
        ib6Var.removeView(ib6Var.b);
        TextView textView2 = new TextView(ib6Var.getContext());
        ib6Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = ib6Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), ib6Var.b.getLineSpacingMultiplier() * 1.1f);
        ib6Var.b.setGravity(1);
        ane.X(ib6Var.b, yle.A6, kb6Var.K0);
        ib6Var.addView(ib6Var.b, indexOfChild, euh.t(-2, -2, 1, 24, -2, 24, 17));
        this.X1.a.setText(Z0());
        TextView textView4 = this.X1.b;
        ss ssVar = mk7.w1(this.a).r4;
        boolean e1 = e1();
        int i6 = this.b2;
        String str = null;
        if (i6 == 20) {
            str = fj6.a0(null, null, e1 ? 2131749060 : 2131752280, Integer.valueOf(W0()));
        } else if (i6 == 24) {
            str = fj6.a0(null, null, e1 ? 2131749056 : 2131752277, Integer.valueOf(W0()));
        } else if (i6 == 29) {
            str = fj6.a0(null, null, 2131749059, Integer.valueOf(ssVar.v2.f()));
        } else if (i6 == 30) {
            str = fj6.a0(null, null, 2131752274, Integer.valueOf(ssVar.l2.f()));
        } else if (i6 == 35) {
            str = fj6.a0(null, null, 2131752281, Integer.valueOf(ssVar.m2.f()));
        } else if (i6 == 25) {
            if (e1) {
                f5 = ssVar.u2.f();
                i5 = 2131749057;
            } else {
                f5 = ssVar.p2.f();
                i5 = 2131752278;
            }
            str = fj6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i6 == 26) {
            if (e1) {
                f4 = ssVar.u2.f();
                i4 = 2131749052;
            } else {
                f4 = ssVar.p2.f();
                i4 = 2131752272;
            }
            str = fj6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i6 == 27) {
            str = fj6.a0(null, null, e1 ? 2131749054 : 2131752275, Integer.valueOf(ssVar.n2.f()));
        } else if (i6 == 28) {
            if (e1) {
                f3 = ssVar.w2.f();
                i3 = 2131749055;
            } else {
                f3 = ssVar.o2.f();
                i3 = 2131752276;
            }
            str = fj6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i6 == 22) {
            if (e1) {
                f2 = ssVar.t2.f();
                i2 = 2131749053;
            } else {
                f2 = ssVar.x2.f();
                i2 = 2131752273;
            }
            str = fj6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i6 == 23) {
            if (e1) {
                f = ssVar.q2.f();
                i = 2131749058;
            } else {
                f = ssVar.y2.f();
                i = 2131752279;
            }
            str = fj6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = Y0(false);
        }
        textView4.setText(nm.X2(str));
        r1();
        mo4 mo4Var = this.J2;
        mo4Var.c(false);
        try {
            mo4Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
        this.X1.c.a(this.W1.i, true);
        this.m1.E0(0);
        if (i6 == 32) {
            this.X1.c.setVisibility(8);
        }
        return true;
    }

    public final void k1(ArrayList arrayList) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String G = fj6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = G;
        if (arrayList.size() == 1) {
            bxb bxbVar = (bxb) arrayList.get(0);
            boolean z = this.p2;
            int i = this.a;
            if (z) {
                zeVar.X = nm.X2(fj6.a0("RevokeLinkAlertChannel", null, 2131745549, mk7.w1(i).S2 + "/" + qe2.K(bxbVar, false), bxbVar.title));
            } else {
                zeVar.X = nm.X2(fj6.a0("RevokeLinkAlert", null, 2131745550, mk7.w1(i).S2 + "/" + qe2.K(bxbVar, false), bxbVar.title));
            }
        } else if (this.p2) {
            zeVar.X = nm.X2(fj6.a0("RevokeLinksAlertChannel", null, 2131745546, new Object[0]));
        } else {
            zeVar.X = nm.X2(fj6.a0("RevokeLinksAlert", null, 2131745547, new Object[0]));
        }
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.j(fj6.M0(2131745552, null), new jx3(this, arrayList, (byte) 21));
        zeVar.show();
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            ane.X(textView, yle.k7, this.K0);
        }
    }

    public final void l1(HashMap hashMap) {
        String str;
        HashMap hashMap2 = hashMap;
        if (TextUtils.isEmpty(this.P2)) {
            dxb P0 = mk7.w1(this.a).P0(this.I2.id);
            if (P0 == null) {
                dismiss();
                return;
            }
            if (this.I2.username != null) {
                str = "@" + this.I2.username;
            } else {
                o2c o2cVar = P0.exported_invite;
                if (o2cVar == null) {
                    dismiss();
                    return;
                }
                str = o2cVar.link;
            }
        } else {
            str = this.P2;
        }
        String str2 = str;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = this.s2;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            k2d k2dVar = (k2d) it.next();
            long Q1 = mk7.w1(this.a).Q1(k2dVar.id);
            if (Q1 <= 0) {
                Q1 = gj3.j(mk7.w1(this.a).R2(k2dVar.id));
            }
            (Q1 >= 0 ? arrayList : arrayList2).add(k2dVar);
        }
        int i = 0;
        boolean z = true;
        if (hashMap2 == null && !arrayList.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                arrayList3.add(Long.valueOf(((k2d) obj).id));
            }
            qk.Z(this.a, arrayList3, 1, new fn3(this, (byte) 23));
            return;
        }
        Iterator it2 = hashSet.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            k2d k2dVar2 = (k2d) it2.next();
            long longValue = hashMap2 == null ? 0L : ((Long) hashMap2.get(Long.valueOf(k2dVar2.id))).longValue();
            boolean z3 = z;
            Iterator it3 = it2;
            mha c = mha.c(str2, k2dVar2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            c.S = longValue;
            oha.B(this.a).q0(c);
            if (c.S > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            nm.h3(new wa6(this, (byte) 2));
        }
        dismiss();
    }

    @Override // dz0
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 >= 0 || this.I0 != this.N2 || (u0 = yle.u0(yle.b5, this.K0)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.N2 = u0;
            u0(u0);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void m1(ujd ujdVar, boolean z) {
        this.V1 = ujdVar;
        this.Y1 = z;
        t1();
    }

    public final void n1(ki1 ki1Var) {
        this.W1 = ki1Var;
        r1();
        s1();
    }

    public final void o1(long j) {
        this.U1 = j;
        t1();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.a).b(this, ex7.Y2);
        ex7.f(this.a).b(this, ex7.X2);
        ex7.f(this.a).b(this, ex7.W2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.a).n(this, ex7.Y2);
        ex7.f(this.a).n(this, ex7.X2);
        ex7.f(this.a).n(this, ex7.W2);
    }

    public final void p1(bxb bxbVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        this.I2 = bxbVar;
        this.P2 = str;
        this.S1 = !TextUtils.isEmpty(str) || qe2.y(3, bxbVar);
        this.v2 = new ArrayList(arrayList);
        this.w2 = arrayList2;
        this.x2 = arrayList3;
        HashSet hashSet = this.s2;
        hashSet.clear();
        if (this.S1) {
            ArrayList arrayList4 = this.v2;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                k2d k2dVar = (k2d) obj;
                if (arrayList2 == null || !arrayList2.contains(Long.valueOf(k2dVar.id))) {
                    hashSet.add(k2dVar);
                }
            }
        }
        t1();
        r1();
        int i2 = this.b2;
        if ((i2 == 11 || i2 == 34) && !mk7.w1(this.a).R3()) {
            if (((arrayList3 == null || arrayList3.isEmpty()) && (arrayList2 == null || arrayList2.size() < this.v2.size())) || arrayList3 == null || arrayList2 == null) {
                return;
            }
            if (!(arrayList3.size() == 1 && arrayList2.size() == 1) && arrayList2.size() < arrayList3.size()) {
                return;
            }
            ab6 ab6Var = this.y2;
            if (ab6Var != null && ab6Var.getParent() != null) {
                ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            }
            ub ubVar = this.F2;
            if (ubVar != null && ubVar.getParent() != null) {
                ((ViewGroup) this.F2.getParent()).removeView(this.F2);
            }
            ch9 ch9Var = this.m1;
            if (ch9Var != null) {
                ch9Var.setPadding(0, 0, 0, 0);
            }
        }
    }

    public final void q1() {
        int i;
        this.o2 = new ArrayList();
        ujd ujdVar = this.V1;
        int i2 = ujdVar != null ? ujdVar.level + 1 : 1;
        if (this.b2 == 31) {
            i2 = 1;
        }
        mk7 w1 = mk7.w1(this.a);
        ss ssVar = w1.r4;
        l01 l01Var = w1.K3;
        int max = Math.max(10, l01Var != null ? l01Var.i(e1()) : 0);
        l01 l01Var2 = w1.L3;
        int max2 = Math.max(max, l01Var2 != null ? l01Var2.i(e1()) : 0);
        int max3 = e1() ? Math.max(Math.max(Math.max(Math.max(Math.max(max2, ssVar.r2.f()), ssVar.t2.f()), ssVar.q2.f()), ssVar.u2.f()), ssVar.w2.f()) : Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max2, ssVar.n2.f()), ssVar.o2.f()), ssVar.p2.f()), ssVar.x2.f()), ssVar.y2.f()), ssVar.l2.f()), ssVar.m2.f());
        ArrayList arrayList = null;
        while (i2 <= max3) {
            boolean e1 = e1();
            ArrayList arrayList2 = new ArrayList();
            mk7 w12 = mk7.w1(this.a);
            ss ssVar2 = w12.r4;
            if (!e1 && i2 >= ssVar2.m2.f()) {
                arrayList2.add(eb6.a(R.drawable.menu_feature_translate, 2131753615));
            }
            eb6 b = eb6.b(R.drawable.menu_feature_stories, i2, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!e1) {
                eb6 b2 = eb6.b(R.drawable.menu_feature_reactions, i2, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            l01 l01Var3 = w12.K3;
            int a = l01Var3 != null ? l01Var3.a(i2, false) : 0;
            l01 l01Var4 = w12.L3;
            int a2 = l01Var4 != null ? l01Var4.a(i2, e1) : 0;
            if (!e1 && a > 0) {
                arrayList2.add(eb6.b(R.drawable.menu_feature_color_name, 7, "BoostFeatureNameColor"));
            }
            if (!e1 && a > 0) {
                arrayList2.add(eb6.b(R.drawable.menu_feature_links, a, "BoostFeatureReplyColor"));
            }
            if (!e1 && i2 >= ssVar2.n2.f()) {
                arrayList2.add(eb6.a(R.drawable.menu_feature_links2, 2131753588));
            }
            if (a2 > 0) {
                arrayList2.add(eb6.b(R.drawable.menu_feature_color_profile, a2, e1 ? "BoostFeatureProfileColorGroup" : "BoostFeatureProfileColor"));
            }
            if (e1 && i2 >= ssVar2.v2.f()) {
                arrayList2.add(eb6.a(R.drawable.menu_feature_pack, 2131753606));
            }
            if (e1 ? i2 >= ssVar2.w2.f() : i2 >= ssVar2.o2.f()) {
                arrayList2.add(eb6.a(R.drawable.menu_feature_cover, e1 ? 2131753592 : 2131753593));
            }
            if (e1 && i2 >= ssVar2.r2.f()) {
                arrayList2.add(eb6.a(R.drawable.menu_feature_voice, 2131753583));
            }
            if (e1 ? i2 >= ssVar2.u2.f() : i2 >= ssVar2.p2.f()) {
                arrayList2.add(new eb6(R.drawable.menu_feature_status, 2131753602, -1, "1000+", null));
            }
            if (e1 ? i2 >= ssVar2.t2.f() : i2 >= ssVar2.x2.f()) {
                arrayList2.add(eb6.b(R.drawable.menu_feature_wallpaper, 8, e1 ? "BoostFeatureBackgroundGroup" : "BoostFeatureBackground"));
            }
            if (e1 ? i2 >= ssVar2.q2.f() : i2 >= ssVar2.y2.f()) {
                arrayList2.add(eb6.a(R.drawable.menu_feature_custombg, e1 ? 2131753607 : 2131753608));
            }
            if (!e1 && i2 >= ssVar2.l2.f()) {
                arrayList2.add(eb6.a(R.drawable.menu_feature_noads, 2131753584));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (0; i < arrayList.size(); i + 1) {
                    eb6 eb6Var = (eb6) arrayList.get(i);
                    eb6 eb6Var2 = (eb6) arrayList2.get(i);
                    int i3 = eb6Var.e;
                    i = (eb6Var2 != null && ((eb6Var.f && i3 > 2) || (eb6Var.a == eb6Var2.a && eb6Var.b == eb6Var2.b && TextUtils.equals(eb6Var.c, eb6Var2.c) && TextUtils.equals(eb6Var.d, eb6Var2.d) && i3 == eb6Var2.e))) ? i + 1 : 0;
                }
                i2++;
            }
            ArrayList arrayList3 = this.o2;
            arrayList3.add(new db6(i2, arrayList3.isEmpty()));
            this.o2.addAll(arrayList2);
            arrayList = arrayList2;
            i2++;
        }
    }

    public final void r1() {
        String str = null;
        if (this.d2) {
            this.y2.c(fj6.M0(2131748772, null), false, false);
            return;
        }
        int i = this.b2;
        if (i != 19 && i != 32 && !f1()) {
            HashSet hashSet = this.s2;
            if (i != 11 && i != 34) {
                if (hashSet.size() <= 0) {
                    ab6 ab6Var = this.y2;
                    ab6Var.w = false;
                    ab6Var.d(true);
                    return;
                } else {
                    if (i == 2) {
                        str = fj6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i == 5) {
                        str = fj6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.y2.c(str, true, true);
                    return;
                }
            }
            ab6 ab6Var2 = this.y2;
            if (ab6Var2.O == null) {
                b03 b03Var = new b03(ab6Var2.getContext(), null);
                ab6Var2.O = b03Var;
                b03Var.setGravity(3);
                b03 b03Var2 = ab6Var2.O;
                int i2 = yle.xi;
                int i3 = yle.Bi;
                a03 a03Var = b03Var2.a;
                a03Var.u = i2;
                a03Var.v = i3;
                a03Var.b = 0.8f;
                ab6Var2.setClipChildren(false);
                ab6Var2.addView(ab6Var2.O, euh.e(-1, 24, 16));
            }
            if (this.S1) {
                int size = hashSet.size();
                ab6 ab6Var3 = this.y2;
                if (size > 0) {
                    ab6Var3.c(fj6.M0(2131745142, null), true, true);
                } else {
                    ab6Var3.c(fj6.M0(2131754550, null), true, true);
                }
            } else {
                this.y2.c(fj6.M0(2131751964, null), true, true);
            }
            this.y2.O.a.c(hashSet.size(), true);
            this.y2.invalidate();
            return;
        }
        ki1 ki1Var = this.W1;
        boolean z = ki1Var.a;
        if ((z || ki1Var.b) && !ki1Var.l && !ki1Var.d) {
            boolean z2 = ki1Var.m;
            ab6 ab6Var4 = this.y2;
            if (z2) {
                ab6Var4.c(fj6.M0(2131747363, null), true, true);
                return;
            } else {
                ab6Var4.w = false;
                ab6Var4.d(true);
                return;
            }
        }
        w61 w61Var = this.M2;
        if (z) {
            boolean k = mp0.k();
            ab6 ab6Var5 = this.y2;
            if (k) {
                ab6Var5.c(fj6.M0(2131753546, null), true, true);
            } else {
                ab6Var5.c(fj6.M0(e1() ? 2131753580 : 2131753618, null), true, true);
            }
            this.A2.i(fj6.M0(2131753619, null), true, true);
            if (w61Var != null) {
                w61Var.i(fj6.M0(2131753580, null), true, true);
                return;
            }
            return;
        }
        if (ki1Var.m) {
            this.A2.i(fj6.M0(2131747363, null), true, true);
            if (w61Var != null) {
                w61Var.i(fj6.M0(2131747363, null), true, true);
            }
            this.y2.c(fj6.M0(2131747363, null), true, true);
            return;
        }
        if (mp0.k()) {
            if (w61Var != null) {
                w61Var.i(fj6.M0(2131753580, null), true, true);
            }
            this.A2.i(fj6.M0(2131753619, null), true, true);
            this.y2.c(fj6.M0(2131753546, null), true, true);
            return;
        }
        if (w61Var != null) {
            w61Var.i(fj6.M0(2131747363, null), true, true);
        }
        this.A2.i(fj6.M0(2131747363, null), true, true);
        this.y2.c(fj6.M0(2131747363, null), true, true);
    }

    public final void s1() {
        String M0;
        if (this.d2) {
            this.y2.c(fj6.M0(2131748772, null), false, false);
            return;
        }
        int i = this.b2;
        if (i == 19 || i == 32 || f1()) {
            boolean k = mp0.k();
            ab6 ab6Var = this.y2;
            if (!k) {
                ab6Var.n.setText(fj6.M0(e1() ? 2131753580 : 2131753618, null));
                return;
            }
            su8 su8Var = ab6Var.n;
            ki1 ki1Var = this.W1;
            if (ki1Var == null || !ki1Var.d) {
                M0 = fj6.M0(e1() ? 2131753580 : 2131753618, null);
            } else {
                M0 = fj6.M0(2131753546, null);
            }
            su8Var.setText(M0);
            ki1 ki1Var2 = this.W1;
            if (ki1Var2 == null || !ki1Var2.m) {
                return;
            }
            this.y2.n.setText(fj6.M0(2131747363, null));
            return;
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new to2(R.drawable.msg_copy_filled, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) fj6.M0(2131751685, null));
            this.y2.n.setText(spannableStringBuilder);
            return;
        }
        if (t9f.h(this.a).p() || mk7.w1(this.a).R3() || this.H2) {
            this.y2.n.setText(fj6.M0(2131747363, null));
            ab6 ab6Var2 = this.y2;
            ab6Var2.J.p = null;
            ab6Var2.L.setVisibility(8);
            return;
        }
        this.y2.n.setText(fj6.M0(2131748841, null));
        jb6 jb6Var = this.G2;
        if (jb6Var == null) {
            ab6 ab6Var3 = this.y2;
            ab6Var3.J.p = null;
            ab6Var3.L.setVisibility(8);
            return;
        }
        int i2 = jb6Var.b;
        int i3 = i2 + 1;
        int i4 = jb6Var.c;
        if (i3 == i4) {
            this.y2.setIcon(R.raw.addone_icon);
            return;
        }
        if (i2 != 0 && i4 != 0) {
            float f = i4 / i2;
            if (f >= 1.6f && f <= 2.5f) {
                this.y2.setIcon(R.raw.double_icon);
                return;
            }
        }
        ab6 ab6Var4 = this.y2;
        ab6Var4.J.p = null;
        ab6Var4.L.setVisibility(8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a1, code lost:
    
        if (r1.isEmpty() == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b3, code lost:
    
        r1 = r6.x2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b5, code lost:
    
        if (r1 == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00bb, code lost:
    
        if (r1.size() != 1) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00bd, code lost:
    
        r1 = r6.w2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00bf, code lost:
    
        if (r1 == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c5, code lost:
    
        if (r1.size() != 1) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c9, code lost:
    
        if (r6.S1 == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b1, code lost:
    
        if (r1.size() >= r6.v2.size()) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t1() {
        int size;
        this.g2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        this.k2 = -1;
        this.T1 = -1;
        this.l2 = -1;
        this.n2 = -1;
        this.e2 = 1;
        this.f2 = 0;
        int i = this.b2;
        if (i == 19 || i == 18 || i == 20 || i == 24 || i == 27 || i == 28 || i == 22 || i == 23 || i == 25 || i == 26 || i == 29 || i == 21 || i == 30 || i == 35) {
            if (i != 19 || qe2.N(a1())) {
                this.t1 = 0.24f;
                int i2 = this.e2;
                this.e2 = i2 + 1;
                this.T1 = i2;
                if (mk7.w1(this.a).r4.g2.f) {
                    int i3 = this.e2;
                    this.e2 = i3 + 1;
                    this.m2 = i3;
                }
            }
            q1();
            int i4 = this.e2;
            int i5 = i4 + 1;
            this.e2 = i5;
            this.n2 = i4;
            this.e2 = (this.o2.size() - 1) + i5;
        } else if (i == 31 || i == 32) {
            this.t1 = 0.24f;
            q1();
            int i6 = this.e2;
            this.i2 = i6;
            int i7 = i6 + 1;
            this.e2 = i7;
            this.n2 = i6;
            int size2 = (this.o2.size() - 1) + i7;
            this.e2 = size2;
            this.j2 = size2;
        } else if (!c1(i)) {
            int i8 = this.b2;
            if (i8 == 11 || i8 == 34) {
                this.t1 = 0.24f;
            } else {
                int i9 = this.e2;
                this.g2 = i9;
                this.e2 = i9 + 2;
                this.h2 = i9 + 1;
            }
            if (this.C2) {
                int i10 = this.e2;
                this.e2 = i10 + 1;
                this.k2 = i10;
            } else {
                if (i8 == 11) {
                    if (this.S1) {
                        if (!mk7.w1(this.a).R3()) {
                            ArrayList arrayList = this.x2;
                            if (arrayList != null) {
                            }
                            ArrayList arrayList2 = this.w2;
                            if (arrayList2 != null) {
                            }
                        }
                    }
                }
                int i11 = this.e2;
                this.i2 = i11;
                int i12 = this.b2;
                if (i12 == 11 || i12 == 34) {
                    size = this.v2.size() + i11;
                    this.e2 = size;
                } else if (i12 == 5) {
                    size = this.t2.size() + i11;
                    this.e2 = size;
                } else {
                    size = this.c2.size() + i11;
                    this.e2 = size;
                }
                this.j2 = size;
                if (this.j2 - this.i2 > 1) {
                    int i13 = this.e2;
                    this.e2 = i13 + 1;
                    this.l2 = i13;
                }
            }
        }
        this.m1.getAdapter().f();
    }
}
