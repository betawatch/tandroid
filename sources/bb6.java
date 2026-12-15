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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class bb6 extends wz0 implements nv7 {
    public static final /* synthetic */ int N2 = 0;
    public hf9 A2;
    public final e B2;
    public wb C2;
    public ab6 D2;
    public boolean E2;
    public TLRPC.Chat F2;
    public final qn4 G2;
    public Runnable H2;
    public int I2;
    public final o61 J2;
    public int K2;
    public int L2;
    public String M2;
    public int O1;
    public boolean P1;
    public int Q1;
    public long R1;
    public TL_stories.TL_premium_boostsStatus S1;
    public ii1 T1;
    public za6 U1;
    public boolean V1;
    public boolean W1;
    public yd2 X1;
    public final int Y1;
    public final ArrayList Z1;
    public boolean a2;
    public int b2;
    public int c2;
    public int d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public ArrayList l2;
    public boolean m2;
    public int n2;
    public ya6 o2;
    public final HashSet p2;
    public final ArrayList q2;
    public final ArrayList r2;
    public ArrayList s2;
    public ArrayList t2;
    public ArrayList u2;
    public pa6 v2;
    public final TextView w2;
    public o61 x2;
    public Runnable y2;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb6(int i, int i2, yxb yxbVar, Context context, e eVar) {
        super(context, eVar, false, b1(i), yxbVar);
        byte b = 0;
        this.Q1 = -1;
        this.W1 = false;
        this.Z1 = new ArrayList();
        this.c2 = -1;
        this.d2 = -1;
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        this.k2 = -1;
        this.n2 = -1;
        this.p2 = new HashSet();
        this.q2 = new ArrayList();
        this.r2 = new ArrayList();
        this.s2 = new ArrayList();
        this.t2 = new ArrayList();
        this.u2 = new ArrayList();
        this.z2 = false;
        this.I2 = 0;
        this.L2 = -4;
        H(cyb.u0(cyb.b5, this.H0));
        this.K2 = this.F0;
        this.B2 = eVar;
        this.a = i2;
        this.Y1 = i;
        R0();
        s1();
        byte b2 = 1;
        byte b3 = 2;
        if (i == 2) {
            this.z2 = true;
            s1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new ka6(this, b));
        } else if (i == 5) {
            this.z2 = true;
            s1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new ka6(this, b3));
        }
        r1();
        if (i == 32 || c1()) {
            qn4 qn4Var = new qn4(getContext());
            this.G2 = qn4Var;
            this.c.addView(qn4Var, h3f.c(-1.0f, -1));
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35 || i == 31) {
            ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            wb wbVar = this.C2;
            if (wbVar != null) {
                ((ViewGroup) wbVar.getParent()).removeView(this.C2);
            }
            this.j1.setPadding(0, 0, 0, 0);
            TextView textView = new TextView(context);
            this.w2 = textView;
            textView.setGravity(17);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine(true);
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(bm.o());
            textView.setText(this.v2.getTextView().getText());
            ezb.X(textView, cyb.Bi, yxbVar);
            textView.setOnClickListener(new ja6(this, b));
            int M = bm.M(8.0f);
            int i3 = cyb.xi;
            int u0 = cyb.u0(i3, yxbVar);
            int i4 = cyb.X5;
            int o = hp2.o(cyb.u0(i4, yxbVar), rv7.E1);
            wv9 g0 = cyb.g0(M, M, M, M, u0, o, o);
            azb M2 = ezb.M(i3);
            azb g = ezb.g(i4, rv7.E1);
            textView.setBackground(g0);
            ezb.j(textView, g0, M2, g, yxbVar);
        }
        if (i == 32) {
            ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            o61 o61Var = new o61(yxbVar, context, true);
            this.J2 = o61Var;
            o61Var.k();
            o61Var.i(hi6.M0(2131753612, null), false, true);
            o61Var.setOnClickListener(new ja6(this, b2));
            this.b.addView(o61Var, h3f.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new la6(this, (byte) 3));
        }
        if (i == 19 || i == 18) {
            this.b.post(new la6(this, (byte) 4));
        }
    }

    public static ab6 a1(int i, int i2) {
        ab6 ab6Var = new ab6();
        ab6Var.a = 0;
        ab6Var.b = null;
        ab6Var.c = null;
        ab6Var.d = null;
        ab6Var.e = 0;
        ab6Var.f = 0;
        if (i == 0) {
            ab6Var.e = lj7.s1(i2).n4.m1.f();
            ab6Var.f = lj7.s1(i2).n4.n1.f();
            ab6Var.a = R.drawable.msg_limit_pin;
            ab6Var.b = hi6.a0("LimitReachedPinDialogs", null, 2131748672, Integer.valueOf(ab6Var.e), Integer.valueOf(ab6Var.f));
            ab6Var.c = hi6.a0("LimitReachedPinDialogsPremium", null, 2131748670, Integer.valueOf(ab6Var.f));
            ab6Var.d = hi6.a0("LimitReachedPinDialogsLocked", null, 2131748671, Integer.valueOf(ab6Var.e));
            return ab6Var;
        }
        if (i == 33) {
            ab6Var.e = lj7.s1(i2).n4.q2.f();
            ab6Var.f = lj7.s1(i2).n4.r2.f();
            ab6Var.a = R.drawable.msg_limit_pin;
            ab6Var.b = hi6.a0(null, null, 2131748669, Integer.valueOf(ab6Var.e), Integer.valueOf(ab6Var.f));
            ab6Var.c = hi6.a0(null, null, 2131748667, Integer.valueOf(ab6Var.f));
            ab6Var.d = hi6.a0(null, null, 2131748668, Integer.valueOf(ab6Var.e));
            return ab6Var;
        }
        if (i == 2) {
            ab6Var.e = lj7.s1(i2).n4.q3.f();
            ab6Var.f = lj7.s1(i2).n4.o1.f();
            ab6Var.a = R.drawable.msg_limit_links;
            ab6Var.b = hi6.a0("LimitReachedPublicLinks", null, 2131748665, Integer.valueOf(ab6Var.e), Integer.valueOf(ab6Var.f));
            ab6Var.c = hi6.a0("LimitReachedPublicLinksPremium", null, 2131748663, Integer.valueOf(ab6Var.f));
            ab6Var.d = hi6.a0("LimitReachedPublicLinksLocked", null, 2131748664, Integer.valueOf(ab6Var.e));
            return ab6Var;
        }
        if (i == 12) {
            ab6Var.e = lj7.s1(i2).n4.D1.f();
            ab6Var.f = lj7.s1(i2).n4.C3.f();
            ab6Var.a = R.drawable.msg_limit_links;
            ab6Var.b = hi6.a0("LimitReachedFolderLinks", null, 2131748678, Integer.valueOf(ab6Var.e), Integer.valueOf(ab6Var.f));
            ab6Var.c = hi6.a0("LimitReachedFolderLinksPremium", null, 2131748676, Integer.valueOf(ab6Var.f));
            ab6Var.d = hi6.a0("LimitReachedFolderLinksLocked", null, 2131748677, Integer.valueOf(ab6Var.e));
            return ab6Var;
        }
        if (i == 13) {
            ab6Var.e = lj7.s1(i2).n4.M1.f();
            ab6Var.f = lj7.s1(i2).n4.D3.f();
            ab6Var.a = R.drawable.msg_limit_folder;
            ab6Var.b = hi6.a0("LimitReachedSharedFolders", null, 2131748661, Integer.valueOf(ab6Var.e), Integer.valueOf(ab6Var.f));
            ab6Var.c = hi6.a0("LimitReachedSharedFoldersPremium", null, 2131748659, Integer.valueOf(ab6Var.f));
            ab6Var.d = hi6.a0("LimitReachedSharedFoldersLocked", null, 2131748660, Integer.valueOf(ab6Var.e));
            return ab6Var;
        }
        if (i == 3) {
            ab6Var.e = lj7.s1(i2).n4.i1.f();
            ab6Var.f = lj7.s1(i2).n4.j1.f();
            ab6Var.a = R.drawable.msg_limit_folder;
            ab6Var.b = hi6.a0("LimitReachedFolders", null, 2131748675, Integer.valueOf(ab6Var.e), Integer.valueOf(ab6Var.f));
            ab6Var.c = hi6.a0("LimitReachedFoldersPremium", null, 2131748673, Integer.valueOf(ab6Var.f));
            ab6Var.d = hi6.a0("LimitReachedFoldersLocked", null, 2131748674, Integer.valueOf(ab6Var.e));
            return ab6Var;
        }
        if (i == 4) {
            ab6Var.e = lj7.s1(i2).n4.k1.f();
            ab6Var.f = lj7.s1(i2).n4.l1.f();
            ab6Var.a = R.drawable.msg_limit_chats;
            ab6Var.b = hi6.a0("LimitReachedChatInFolders", null, 2131748693, Integer.valueOf(ab6Var.e), Integer.valueOf(ab6Var.f));
            ab6Var.c = hi6.a0("LimitReachedChatInFoldersPremium", null, 2131748691, Integer.valueOf(ab6Var.f));
            ab6Var.d = hi6.a0("LimitReachedChatInFoldersLocked", null, 2131748692, Integer.valueOf(ab6Var.e));
            return ab6Var;
        }
        if (i == 5) {
            ab6Var.e = lj7.s1(i2).n4.u3.f();
            ab6Var.f = lj7.s1(i2).n4.v3.f();
            ab6Var.a = R.drawable.msg_limit_groups;
            ab6Var.b = hi6.a0("LimitReachedCommunities", null, 2131748690, Integer.valueOf(ab6Var.e), Integer.valueOf(ab6Var.f));
            ab6Var.c = hi6.a0("LimitReachedCommunitiesPremium", null, 2131748688, Integer.valueOf(ab6Var.f));
            ab6Var.d = hi6.a0("LimitReachedCommunitiesLocked", null, 2131748689, Integer.valueOf(ab6Var.e));
            return ab6Var;
        }
        if (i == 6) {
            ab6Var.e = 100;
            ab6Var.f = rv7.d3;
            ab6Var.a = R.drawable.msg_limit_folder;
            ab6Var.b = hi6.a0("LimitReachedFileSize", null, 2131748681, "2 GB", "4 GB");
            ab6Var.c = hi6.a0("LimitReachedFileSizePremium", null, 2131748679, "4 GB");
            ab6Var.d = hi6.a0("LimitReachedFileSizeLocked", null, 2131748680, "2 GB");
            return ab6Var;
        }
        if (i == 7) {
            ab6Var.e = 3;
            ab6Var.f = 4;
            ab6Var.a = R.drawable.msg_limit_accounts;
            ab6Var.b = hi6.a0("LimitReachedAccounts", null, 2131748695, 3, Integer.valueOf(ab6Var.f));
            ab6Var.c = hi6.a0("LimitReachedAccountsPremium", null, 2131748694, Integer.valueOf(ab6Var.f));
            ab6Var.d = hi6.a0("LimitReachedAccountsPremium", null, 2131748694, Integer.valueOf(ab6Var.e));
            return ab6Var;
        }
        if (i == 11) {
            ab6Var.e = 0;
            ab6Var.f = 0;
            ab6Var.a = R.drawable.msg_limit_links;
            ab6Var.b = hi6.a0("LimitReachedAccounts", null, 2131748695, 0, Integer.valueOf(ab6Var.f));
            ab6Var.c = "";
            ab6Var.d = "";
            return ab6Var;
        }
        if (i == 14) {
            ab6Var.e = lj7.s1(i2).n4.E1.f();
            ab6Var.f = lj7.s1(i2).n4.F1.f();
            ab6Var.a = R.drawable.msg_limit_stories;
            ab6Var.b = hi6.H(',', "LimitReachedStoriesCount2First", ab6Var.e) + "\n" + hi6.H(',', "LimitReachedStoriesCount2Second", ab6Var.f);
            ab6Var.c = hi6.H(',', "LimitReachedStoriesCount2Premium", ab6Var.f);
            ab6Var.d = hi6.H(',', "LimitReachedStoriesCount2Premium", ab6Var.e);
            return ab6Var;
        }
        if (i == 15) {
            ab6Var.e = lj7.s1(i2).n4.I1.f();
            ab6Var.f = lj7.s1(i2).n4.J1.f();
            ab6Var.a = R.drawable.msg_limit_stories;
            ab6Var.b = hi6.a0("LimitReachedStoriesWeekly", null, 2131748647, Integer.valueOf(ab6Var.e), Integer.valueOf(ab6Var.f));
            ab6Var.c = hi6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748646, Integer.valueOf(ab6Var.f));
            ab6Var.d = hi6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748646, Integer.valueOf(ab6Var.e));
            return ab6Var;
        }
        if (i == 16) {
            ab6Var.e = lj7.s1(i2).n4.K1.f();
            ab6Var.f = lj7.s1(i2).n4.L1.f();
            ab6Var.a = R.drawable.msg_limit_stories;
            ab6Var.b = hi6.a0("LimitReachedStoriesMonthly", null, 2131748649, Integer.valueOf(ab6Var.e), Integer.valueOf(ab6Var.f));
            ab6Var.c = hi6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748648, Integer.valueOf(ab6Var.f));
            ab6Var.d = hi6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748648, Integer.valueOf(ab6Var.e));
            return ab6Var;
        }
        if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return ab6Var;
        }
        ab6Var.e = lj7.s1(i2).n4.K1.f();
        ab6Var.f = lj7.s1(i2).n4.L1.f();
        ab6Var.a = R.drawable.filled_limit_boost;
        ab6Var.b = hi6.a0("LimitReachedStoriesMonthly", null, 2131748649, Integer.valueOf(ab6Var.e), Integer.valueOf(ab6Var.f));
        ab6Var.c = hi6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748648, Integer.valueOf(ab6Var.f));
        ab6Var.d = hi6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748648, Integer.valueOf(ab6Var.e));
        return ab6Var;
    }

    public static boolean b1(int i) {
        return i == 0 || i == 33 || i == 3 || i == 4 || i == 6 || i == 7 || i == 12 || i == 13 || i == 14 || i == 15 || i == 16;
    }

    public static String g1(int i) {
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

    public static void i1(e eVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, ii1 ii1Var, long j, boolean z) {
        if (tL_premium_boostsStatus == null || ii1Var == null || eVar.getContext() == null) {
            return;
        }
        bb6 bb6Var = new bb6(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
        bb6Var.m1(ii1Var);
        bb6Var.l1(tL_premium_boostsStatus, true);
        bb6Var.n1(j);
        if (z) {
            eVar.showDialog(bb6Var);
        } else {
            bb6Var.show();
        }
    }

    @Override // wz0
    public final cg9 B0(dg9 dg9Var) {
        return new ta6(this);
    }

    @Override // wz0
    public final CharSequence E0() {
        int i = this.Y1;
        if (i == 11) {
            return hi6.M0(2131752367, null);
        }
        if (i == 34) {
            return hi6.M0(2131752597, null);
        }
        if (i == 35) {
            return hi6.M0(2131743432, null);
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
                return hi6.M0(2131743432, null);
            case 19:
            case rv7.S /* 30 */:
                return hi6.M0(d1() ? 2131753612 : 2131753650, null);
            case 31:
                return hi6.M0(2131753587, null);
            case 32:
                return hi6.M0(2131753612, null);
            default:
                return hi6.M0(2131748696, null);
        }
    }

    @Override // wz0
    public final void K0(mwa mwaVar) {
        int i;
        Context context = mwaVar.getContext();
        o61 o61Var = new o61(this.H0, context, true);
        this.x2 = o61Var;
        o61Var.setFlickeringLoading(true);
        this.x2.i(hi6.M0(2131753651, null), false, true);
        byte b = 2;
        this.x2.setOnClickListener(new ja6(this, b));
        pa6 pa6Var = new pa6(this, context, this.H0);
        this.v2 = pa6Var;
        r9f.b(pa6Var, 0.02f, 1.2f);
        if (!this.o1 && (i = this.Y1) != 18) {
            byte b2 = 20;
            if (i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                wb wbVar = new wb(b2, context, this);
                this.C2 = wbVar;
                ezb.h(cyb.b5, this.H0, wbVar);
                mwaVar.addView(this.C2, h3f.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        }
        pa6 pa6Var2 = this.v2;
        float f = (this.s0 / bm.p) + 16.0f;
        mwaVar.addView(pa6Var2, h3f.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = bm.M(72.0f);
        dg9 dg9Var = this.j1;
        dg9Var.setPadding(0, 0, 0, M);
        dg9Var.setClipToPadding(false);
        dg9Var.setClipChildren(false);
        dg9Var.setOnItemClickListener(new zk4(this, (byte) 10));
        dg9Var.setOnItemLongClickListener(new ma6(this, b));
        this.v2.w.setOnClickListener(new ey5(this, context, (byte) 6));
        this.v2.h.setOnClickListener(new ja6(this, (byte) 3));
        this.A2 = new hf9(dg9Var, true);
    }

    public final void T0(final ch6 ch6Var, boolean z) {
        if (!ch6Var.a() || z) {
            final byte b = 1;
            ch6Var.setLoading(true);
            lj7.s1(this.a).G0();
            long j = this.R1;
            int i = this.T1.g;
            final byte b2 = 0;
            xo0.a(-j, Arrays.asList(Integer.valueOf(i)), new xmc(this) { // from class: oa6
                public final /* synthetic */ bb6 b;

                {
                    this.b = this;
                }

                @Override // xmc
                public final void a(Object obj) {
                    byte b3 = b2;
                    ch6 ch6Var2 = ch6Var;
                    bb6 bb6Var = this.b;
                    switch (b3) {
                        case 0:
                            lj7.s1(bb6Var.a).G0().a(bb6Var.R1, new rd(bb6Var, ch6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    bm.g3(new z76(bb6Var, ch6Var2, (byte) 3), intValue * 1000);
                                    break;
                                } else {
                                    ho0.g(intValue);
                                }
                            }
                            ch6Var2.setLoading(false);
                            break;
                    }
                }
            }, new xmc(this) { // from class: oa6
                public final /* synthetic */ bb6 b;

                {
                    this.b = this;
                }

                @Override // xmc
                public final void a(Object obj) {
                    byte b3 = b;
                    ch6 ch6Var2 = ch6Var;
                    bb6 bb6Var = this.b;
                    switch (b3) {
                        case 0:
                            lj7.s1(bb6Var.a).G0().a(bb6Var.R1, new rd(bb6Var, ch6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    bm.g3(new z76(bb6Var, ch6Var2, (byte) 3), intValue * 1000);
                                    break;
                                } else {
                                    ho0.g(intValue);
                                }
                            }
                            ch6Var2.setLoading(false);
                            break;
                    }
                }
            });
        }
    }

    public final void U0() {
        if (this.x2.isAttachedToWindow()) {
            T0(this.x2, false);
            return;
        }
        o61 o61Var = this.J2;
        if (o61Var == null || !o61Var.isAttachedToWindow()) {
            T0(this.v2, false);
        } else {
            T0(o61Var, false);
        }
    }

    public int V0() {
        return 0;
    }

    public final String W0() {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus != null && !TextUtils.isEmpty(tL_premium_boostsStatus.boost_url)) {
            return this.S1.boost_url;
        }
        int i = this.a;
        long j = this.R1;
        lj7 s1 = lj7.s1(i);
        long j2 = -j;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j2));
        if (TextUtils.isEmpty(bf2.K(M0, false))) {
            return d37.n(j2, "https://t.me/boost/?c=");
        }
        return "https://t.me/boost/" + bf2.K(M0, false);
    }

    public final String X0(boolean z) {
        String str;
        int i;
        if (this.Y1 == 32) {
            TLRPC.Chat Z0 = Z0();
            TLRPC.ChatFull N0 = lj7.s1(this.a).N0(-this.R1);
            return hi6.G(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), "BoostingRemoveRestrictionsSubtitle", Z0 == null ? "" : Z0.title);
        }
        TLRPC.Chat M0 = lj7.s1(this.a).M0(Long.valueOf(-this.R1));
        if (M0 == null) {
            str = hi6.M0(d1() ? 2131754872 : 2131754900, null);
        } else {
            str = M0.title;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        boolean z2 = tL_premium_boostsStatus.boosts == tL_premium_boostsStatus.current_level_boosts;
        if (e1() && this.S1.next_level_boosts != 0 && z) {
            i = d1() ? 2131749141 : 2131752318;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.S1;
            int i2 = tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts;
            return hi6.a0(null, null, i, str, hi6.G(i2, "MoreBoosts", Integer.valueOf(i2)));
        }
        if (z2 && this.T1.d) {
            if (this.S1.level == 1) {
                return hi6.a0(null, null, d1() ? 2131749214 : 2131752418, new Object[0]);
            }
            return hi6.a0(null, null, d1() ? 2131749213 : 2131752417, Integer.valueOf(this.S1.level), hi6.G(this.S1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.T1.d;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus3 = this.S1;
        if (z3) {
            if (tL_premium_boostsStatus3.level == 0) {
                i = d1() ? 2131749141 : 2131752318;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus4 = this.S1;
                int i3 = tL_premium_boostsStatus4.next_level_boosts - tL_premium_boostsStatus4.boosts;
                return hi6.a0(null, null, i, str, hi6.G(i3, "MoreBoosts", Integer.valueOf(i3)));
            }
            if (tL_premium_boostsStatus3.next_level_boosts == 0) {
                return hi6.a0(null, null, d1() ? 2131749213 : 2131752417, Integer.valueOf(this.S1.level), hi6.G(this.S1.level + 1, "BoostStories", new Object[0]));
            }
            i = d1() ? 2131749141 : 2131752318;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus5 = this.S1;
            int i4 = tL_premium_boostsStatus5.next_level_boosts - tL_premium_boostsStatus5.boosts;
            return hi6.a0(null, null, i, str, hi6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        if (tL_premium_boostsStatus3.level == 0) {
            i = d1() ? 2131749141 : 2131752318;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus6 = this.S1;
            int i5 = tL_premium_boostsStatus6.next_level_boosts - tL_premium_boostsStatus6.boosts;
            return hi6.a0(null, null, i, str, hi6.G(i5, "MoreBoosts", Integer.valueOf(i5)));
        }
        if (tL_premium_boostsStatus3.next_level_boosts == 0) {
            return hi6.a0(null, null, d1() ? 2131749213 : 2131752417, Integer.valueOf(this.S1.level), hi6.G(this.S1.level + 1, "BoostStories", new Object[0]));
        }
        i = d1() ? 2131749141 : 2131752318;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus7 = this.S1;
        int i6 = tL_premium_boostsStatus7.next_level_boosts - tL_premium_boostsStatus7.boosts;
        return hi6.a0(null, null, i, str, hi6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
    }

    public final String Y0() {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus.next_level_boosts == 0) {
            return hi6.a0("BoostsMaxLevelReached", null, 2131753145, new Object[0]);
        }
        if (tL_premium_boostsStatus.level > 0 && !this.T1.d) {
            return hi6.M0(d1() ? 2131753612 : 2131753650, null);
        }
        boolean z = this.V1;
        int i = this.Y1;
        if (!z) {
            if (i == 32) {
                return hi6.M0(d1() ? 2131753612 : 2131753650, null);
            }
            if (this.T1.d) {
                return hi6.M0(d1() ? 2131742296 : 2131742298, null);
            }
            return hi6.M0(d1() ? 2131753514 : 2131753515, null);
        }
        if (i == 32) {
            return hi6.M0(d1() ? 2131753612 : 2131753650, null);
        }
        TLRPC.Chat M0 = lj7.s1(this.a).M0(Long.valueOf(-this.R1));
        if (this.T1.d) {
            return hi6.a0("YouBoostedChannel2", null, 2131742297, M0.title);
        }
        return hi6.M0(d1() ? 2131753612 : 2131753650, null);
    }

    public final TLRPC.Chat Z0() {
        return lj7.s1(this.a).M0(Long.valueOf(-this.R1));
    }

    public final boolean c1() {
        int i = this.Y1;
        return i == 19 || i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 27 || i == 28 || i == 23 || i == 30 || i == 35;
    }

    public final boolean d1() {
        return !bf2.V(lj7.s1(this.a).M0(Long.valueOf(-this.R1)));
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull N0;
        if (i != rv7.Y2) {
            if (i != rv7.X2) {
                if (i == rv7.W2) {
                    dismiss();
                    return;
                }
                return;
            }
            TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) objArr[3];
            if (tL_premium_boostsStatus == null || this.T1 == null) {
                return;
            }
            this.S1.boosts += intValue;
            if (this.Y1 == 32 && (N0 = lj7.s1(this.a).N0(-this.R1)) != null) {
                N0.boosts_applied += intValue;
            }
            f1();
            l1(tL_premium_boostsStatus, this.V1);
            ii1 ii1Var = this.T1;
            ii1Var.m = this.S1.next_level_boosts <= 0;
            ii1Var.l = true;
            ii1Var.a(tL_premium_myBoosts);
            if (h1()) {
                e41 Q = new m41(this.c, this.H0).Q(R.raw.ic_boosts_replace, 30, hi6.G(intValue, "BoostingReassignedFromPlural", hi6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                Q.j = 4000;
                Q.k(true);
                return;
            }
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
        boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
        e eVar = this.n1;
        e lastFragment = eVar.getParentLayout().getLastFragment();
        if (lastFragment instanceof ra2) {
            List fragmentStack = eVar.getParentLayout().getFragmentStack();
            e eVar2 = fragmentStack.size() >= 2 ? (e) ds1.p(2, fragmentStack) : null;
            e eVar3 = fragmentStack.size() >= 3 ? (e) ds1.p(3, fragmentStack) : null;
            r6 = fragmentStack.size() >= 4 ? (e) ds1.p(4, fragmentStack) : null;
            if (eVar2 instanceof fb2) {
                ((ActionBarLayout) eVar.getParentLayout()).b0(eVar2, false);
            }
            dismiss();
            if (!booleanValue) {
                lastFragment.finishFragment();
                ho0.f(eVar3, chat, false);
                return;
            } else {
                if (eVar3 instanceof ProfileActivity) {
                    ((ActionBarLayout) eVar.getParentLayout()).b0(eVar3, false);
                }
                lastFragment.finishFragment();
                ho0.f(r6, chat, true);
                return;
            }
        }
        if ((lastFragment instanceof gw1) && booleanValue) {
            ho0.f(lastFragment, chat, true);
            return;
        }
        if ((lastFragment instanceof ij1) && booleanValue) {
            List fragmentStack2 = eVar.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                e eVar4 = (e) fragmentStack2.get(size);
                if ((eVar4 instanceof gw1) || (eVar4 instanceof om3)) {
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
                    ((ActionBarLayout) eVar.getParentLayout()).b0((e) obj, false);
                }
                eVar.finishFragment();
                dismiss();
                ho0.f(r6, chat, true);
                return;
            }
            return;
        }
        ulb ulbVar = ulb.H2;
        if (!booleanValue) {
            if (ulbVar == null || !ulbVar.d) {
                dismiss();
                ho0.f(LaunchActivity.Q(), chat, false);
                return;
            }
            gw1 da = gw1.da(-chat.id);
            LaunchActivity.Q().presentFragment(da, false, false);
            ulb.w();
            dismiss();
            ho0.f(da, chat, false);
            return;
        }
        if (ulbVar != null && ulbVar.d) {
            gw1 da2 = gw1.da(-chat.id);
            LaunchActivity.Q().presentFragment(da2, false, false);
            ulb.w();
            dismiss();
            ho0.f(da2, chat, true);
            return;
        }
        List fragmentStack3 = eVar.getParentLayout().getFragmentStack();
        r6 = fragmentStack3.size() >= 2 ? (e) ds1.p(2, fragmentStack3) : null;
        eVar.finishFragment();
        dismiss();
        if (r6 instanceof gw1) {
            ho0.f(r6, chat, true);
        }
    }

    public final boolean e1() {
        return c1() && bf2.N(Z0());
    }

    public final void f1() {
        ya6 ya6Var = this.o2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        int i = tL_premium_boostsStatus.boosts;
        int i2 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.current_level_boosts;
        ya6Var.b++;
        ya6Var.a = m4f.a((i - r2) / i2, 0.0f, 1.0f);
        ya6Var.a0 = true;
        ya6Var.b0 = ya6Var.n;
        ya6Var.j(i, true);
        ya6Var.J.requestLayout();
        ya6Var.requestLayout();
    }

    public final boolean h1() {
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
        rv7 f6 = rv7.f(this.a);
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        ii1 ii1Var = this.T1;
        ii1Var.getClass();
        ii1 ii1Var2 = new ii1();
        ii1Var2.a = ii1Var.a;
        ii1Var2.b = ii1Var.b;
        ii1Var2.c = ii1Var.c;
        ii1Var2.d = ii1Var.d;
        ii1Var2.e = ii1Var.e;
        ii1Var2.g = ii1Var.g;
        ii1Var2.h = ii1Var.h;
        ii1Var2.i = ii1Var.i;
        ii1Var2.j = ii1Var.j;
        ii1Var2.k = ii1Var.k;
        ii1Var2.m = ii1Var.m;
        byte b = 2;
        f6.m(rv7.s3, tL_premium_boostsStatus, ii1Var2, Long.valueOf(this.R1));
        o61 o61Var = this.J2;
        if (o61Var != null) {
            TLRPC.ChatFull N0 = lj7.s1(this.a).N0(-this.R1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (max == 0) {
                rv7.f(this.a).m(rv7.r3, new Object[0]);
                dismiss();
                return false;
            }
            o61Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new j7(b));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.U1, transitionSet);
        za6 za6Var = this.U1;
        vn0 vn0Var = za6Var.c;
        int indexOfChild = za6Var.indexOfChild(za6Var.b);
        bb6 bb6Var = za6Var.e;
        if (bb6Var.V1) {
            int indexOfChild2 = za6Var.indexOfChild(za6Var.d);
            za6Var.removeView(za6Var.d);
            za6Var.d.removeView(za6Var.a);
            za6Var.d.removeView(vn0Var);
            LinearLayout linearLayout = new LinearLayout(za6Var.getContext());
            za6Var.d = linearLayout;
            linearLayout.setOrientation(0);
            za6Var.d.setWeightSum(1.0f);
            za6Var.d.addView(za6Var.a, h3f.p(-2, -2, 1.0f, 0));
            za6Var.d.addView(vn0Var, h3f.t(-2, -2, 48, 0, 2, 0, 0));
            za6Var.addView(za6Var.d, indexOfChild2, h3f.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = za6Var.indexOfChild(za6Var.a);
            za6Var.removeView(za6Var.a);
            TextView textView = new TextView(za6Var.getContext());
            za6Var.a = textView;
            textView.setTypeface(bm.o());
            za6Var.a.setTextSize(1, 20.0f);
            ezb.X(za6Var.a, cyb.A6, bb6Var.H0);
            za6Var.a.setGravity(17);
            za6Var.addView(za6Var.a, indexOfChild3, h3f.t(-2, -2, 1, 0, 22, 0, 0));
        }
        za6Var.removeView(za6Var.b);
        TextView textView2 = new TextView(za6Var.getContext());
        za6Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = za6Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), za6Var.b.getLineSpacingMultiplier() * 1.1f);
        za6Var.b.setGravity(1);
        ezb.X(za6Var.b, cyb.A6, bb6Var.H0);
        za6Var.addView(za6Var.b, indexOfChild, h3f.t(-2, -2, 1, 24, -2, 24, 17));
        this.U1.a.setText(Y0());
        TextView textView4 = this.U1.b;
        gs gsVar = lj7.s1(this.a).n4;
        boolean d1 = d1();
        int i6 = this.Y1;
        String str = null;
        if (i6 == 20) {
            str = hi6.a0(null, null, d1 ? 2131749139 : 2131752315, Integer.valueOf(V0()));
        } else if (i6 == 24) {
            str = hi6.a0(null, null, d1 ? 2131749135 : 2131752312, Integer.valueOf(V0()));
        } else if (i6 == 29) {
            str = hi6.a0(null, null, 2131749138, Integer.valueOf(gsVar.m2.f()));
        } else if (i6 == 30) {
            str = hi6.a0(null, null, 2131752309, Integer.valueOf(gsVar.c2.f()));
        } else if (i6 == 35) {
            str = hi6.a0(null, null, 2131752316, Integer.valueOf(gsVar.d2.f()));
        } else if (i6 == 25) {
            if (d1) {
                f5 = gsVar.l2.f();
                i5 = 2131749136;
            } else {
                f5 = gsVar.g2.f();
                i5 = 2131752313;
            }
            str = hi6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i6 == 26) {
            if (d1) {
                f4 = gsVar.l2.f();
                i4 = 2131749131;
            } else {
                f4 = gsVar.g2.f();
                i4 = 2131752307;
            }
            str = hi6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i6 == 27) {
            str = hi6.a0(null, null, d1 ? 2131749133 : 2131752310, Integer.valueOf(gsVar.e2.f()));
        } else if (i6 == 28) {
            if (d1) {
                f3 = gsVar.n2.f();
                i3 = 2131749134;
            } else {
                f3 = gsVar.f2.f();
                i3 = 2131752311;
            }
            str = hi6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i6 == 22) {
            if (d1) {
                f2 = gsVar.k2.f();
                i2 = 2131749132;
            } else {
                f2 = gsVar.o2.f();
                i2 = 2131752308;
            }
            str = hi6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i6 == 23) {
            if (d1) {
                f = gsVar.h2.f();
                i = 2131749137;
            } else {
                f = gsVar.p2.f();
                i = 2131752314;
            }
            str = hi6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = X0(false);
        }
        textView4.setText(bm.V2(str));
        q1();
        qn4 qn4Var = this.G2;
        qn4Var.c(false);
        try {
            qn4Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
        this.U1.c.a(this.T1.i, true);
        this.j1.D0(0);
        if (i6 == 32) {
            this.U1.c.setVisibility(8);
        }
        return true;
    }

    public final void j1(ArrayList arrayList) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String G = hi6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        de deVar = alertDialog$Builder.a;
        deVar.S = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.m2;
            int i = this.a;
            if (z) {
                deVar.U = bm.V2(hi6.a0("RevokeLinkAlertChannel", null, 2131745660, lj7.s1(i).P2 + "/" + bf2.K(chat, false), chat.title));
            } else {
                deVar.U = bm.V2(hi6.a0("RevokeLinkAlert", null, 2131745661, lj7.s1(i).P2 + "/" + bf2.K(chat, false), chat.title));
            }
        } else if (this.m2) {
            deVar.U = bm.V2(hi6.a0("RevokeLinksAlertChannel", null, 2131745657, new Object[0]));
        } else {
            deVar.U = bm.V2(hi6.a0("RevokeLinksAlert", null, 2131745658, new Object[0]));
        }
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        alertDialog$Builder.j(hi6.M0(2131745663, null), new u64(this, arrayList, (byte) 18));
        deVar.show();
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            ezb.X(textView, cyb.k7, this.H0);
        }
    }

    public final void k1(HashMap hashMap) {
        String str;
        HashMap hashMap2 = hashMap;
        if (TextUtils.isEmpty(this.M2)) {
            TLRPC.ChatFull N0 = lj7.s1(this.a).N0(this.F2.id);
            if (N0 == null) {
                dismiss();
                return;
            }
            if (this.F2.username != null) {
                str = "@" + this.F2.username;
            } else {
                TLRPC.TL_chatInviteExported tL_chatInviteExported = N0.exported_invite;
                if (tL_chatInviteExported == null) {
                    dismiss();
                    return;
                }
                str = tL_chatInviteExported.link;
            }
        } else {
            str = this.M2;
        }
        String str2 = str;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = this.p2;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            TLRPC.User user = (TLRPC.User) it.next();
            long M1 = lj7.s1(this.a).M1(user.id);
            if (M1 <= 0) {
                M1 = si3.j(lj7.s1(this.a).P2(user.id));
            }
            (M1 >= 0 ? arrayList : arrayList2).add(user);
        }
        int i = 0;
        boolean z = true;
        if (hashMap2 == null && !arrayList.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                arrayList3.add(Long.valueOf(((TLRPC.User) obj).id));
            }
            dk.Z(this.a, arrayList3, 1, new bi3(this, (byte) 23));
            return;
        }
        Iterator it2 = hashSet.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            TLRPC.User user2 = (TLRPC.User) it2.next();
            long longValue = hashMap2 == null ? 0L : ((Long) hashMap2.get(Long.valueOf(user2.id))).longValue();
            boolean z3 = z;
            Iterator it3 = it2;
            oga b = oga.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.S = longValue;
            qga.B(this.a).q0(b);
            if (b.S > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            bm.f3(new la6(this, (byte) 2));
        }
        dismiss();
    }

    @Override // vy0
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.K2 || (u0 = cyb.u0(cyb.b5, this.H0)) == this.F0) {
                return;
            }
            this.F0 = u0;
            this.K2 = u0;
            t0(u0);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void l1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        this.S1 = tL_premium_boostsStatus;
        this.V1 = z;
        s1();
    }

    public final void m1(ii1 ii1Var) {
        this.T1 = ii1Var;
        q1();
        r1();
    }

    public final void n1(long j) {
        this.R1 = j;
        s1();
    }

    public final void o1(TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        this.F2 = chat;
        this.M2 = str;
        this.P1 = !TextUtils.isEmpty(str) || bf2.y(3, chat);
        this.s2 = new ArrayList(arrayList);
        this.t2 = arrayList2;
        this.u2 = arrayList3;
        HashSet hashSet = this.p2;
        hashSet.clear();
        if (this.P1) {
            ArrayList arrayList4 = this.s2;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                TLRPC.User user = (TLRPC.User) obj;
                if (arrayList2 == null || !arrayList2.contains(Long.valueOf(user.id))) {
                    hashSet.add(user);
                }
            }
        }
        s1();
        q1();
        int i2 = this.Y1;
        if ((i2 == 11 || i2 == 34) && !lj7.s1(this.a).N3()) {
            if (((arrayList3 == null || arrayList3.isEmpty()) && (arrayList2 == null || arrayList2.size() < this.s2.size())) || arrayList3 == null || arrayList2 == null) {
                return;
            }
            if (!(arrayList3.size() == 1 && arrayList2.size() == 1) && arrayList2.size() < arrayList3.size()) {
                return;
            }
            pa6 pa6Var = this.v2;
            if (pa6Var != null && pa6Var.getParent() != null) {
                ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            }
            wb wbVar = this.C2;
            if (wbVar != null && wbVar.getParent() != null) {
                ((ViewGroup) this.C2.getParent()).removeView(this.C2);
            }
            dg9 dg9Var = this.j1;
            if (dg9Var != null) {
                dg9Var.setPadding(0, 0, 0, 0);
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.f(this.a).b(this, rv7.Y2);
        rv7.f(this.a).b(this, rv7.X2);
        rv7.f(this.a).b(this, rv7.W2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.f(this.a).n(this, rv7.Y2);
        rv7.f(this.a).n(this, rv7.X2);
        rv7.f(this.a).n(this, rv7.W2);
    }

    public final void p1() {
        int i;
        this.l2 = new ArrayList();
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        int i2 = tL_premium_boostsStatus != null ? tL_premium_boostsStatus.level + 1 : 1;
        if (this.Y1 == 31) {
            i2 = 1;
        }
        lj7 s1 = lj7.s1(this.a);
        gs gsVar = s1.n4;
        bj7 bj7Var = s1.H3;
        int max = Math.max(10, bj7Var != null ? bj7Var.e(d1()) : 0);
        bj7 bj7Var2 = s1.I3;
        int max2 = Math.max(max, bj7Var2 != null ? bj7Var2.e(d1()) : 0);
        int max3 = d1() ? Math.max(Math.max(Math.max(Math.max(Math.max(max2, gsVar.i2.f()), gsVar.k2.f()), gsVar.h2.f()), gsVar.l2.f()), gsVar.n2.f()) : Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max2, gsVar.e2.f()), gsVar.f2.f()), gsVar.g2.f()), gsVar.o2.f()), gsVar.p2.f()), gsVar.c2.f()), gsVar.d2.f());
        ArrayList arrayList = null;
        while (i2 <= max3) {
            boolean d1 = d1();
            ArrayList arrayList2 = new ArrayList();
            lj7 s12 = lj7.s1(this.a);
            gs gsVar2 = s12.n4;
            if (!d1 && i2 >= gsVar2.d2.f()) {
                arrayList2.add(va6.a(R.drawable.menu_feature_translate, 2131753647));
            }
            va6 b = va6.b(R.drawable.menu_feature_stories, i2, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!d1) {
                va6 b2 = va6.b(R.drawable.menu_feature_reactions, i2, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            bj7 bj7Var3 = s12.H3;
            int a = bj7Var3 != null ? bj7Var3.a(i2, false) : 0;
            bj7 bj7Var4 = s12.I3;
            int a2 = bj7Var4 != null ? bj7Var4.a(i2, d1) : 0;
            if (!d1 && a > 0) {
                arrayList2.add(va6.b(R.drawable.menu_feature_color_name, 7, "BoostFeatureNameColor"));
            }
            if (!d1 && a > 0) {
                arrayList2.add(va6.b(R.drawable.menu_feature_links, a, "BoostFeatureReplyColor"));
            }
            if (!d1 && i2 >= gsVar2.e2.f()) {
                arrayList2.add(va6.a(R.drawable.menu_feature_links2, 2131753620));
            }
            if (a2 > 0) {
                arrayList2.add(va6.b(R.drawable.menu_feature_color_profile, a2, d1 ? "BoostFeatureProfileColorGroup" : "BoostFeatureProfileColor"));
            }
            if (d1 && i2 >= gsVar2.m2.f()) {
                arrayList2.add(va6.a(R.drawable.menu_feature_pack, 2131753638));
            }
            if (d1 ? i2 >= gsVar2.n2.f() : i2 >= gsVar2.f2.f()) {
                arrayList2.add(va6.a(R.drawable.menu_feature_cover, d1 ? 2131753624 : 2131753625));
            }
            if (d1 && i2 >= gsVar2.i2.f()) {
                arrayList2.add(va6.a(R.drawable.menu_feature_voice, 2131753615));
            }
            if (d1 ? i2 >= gsVar2.l2.f() : i2 >= gsVar2.g2.f()) {
                arrayList2.add(new va6(R.drawable.menu_feature_status, 2131753634, -1, "1000+", null));
            }
            if (d1 ? i2 >= gsVar2.k2.f() : i2 >= gsVar2.o2.f()) {
                arrayList2.add(va6.b(R.drawable.menu_feature_wallpaper, 8, d1 ? "BoostFeatureBackgroundGroup" : "BoostFeatureBackground"));
            }
            if (d1 ? i2 >= gsVar2.h2.f() : i2 >= gsVar2.p2.f()) {
                arrayList2.add(va6.a(R.drawable.menu_feature_custombg, d1 ? 2131753639 : 2131753640));
            }
            if (!d1 && i2 >= gsVar2.c2.f()) {
                arrayList2.add(va6.a(R.drawable.menu_feature_noads, 2131753616));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (0; i < arrayList.size(); i + 1) {
                    va6 va6Var = (va6) arrayList.get(i);
                    va6 va6Var2 = (va6) arrayList2.get(i);
                    int i3 = va6Var.e;
                    i = (va6Var2 != null && ((va6Var.f && i3 > 2) || (va6Var.a == va6Var2.a && va6Var.b == va6Var2.b && TextUtils.equals(va6Var.c, va6Var2.c) && TextUtils.equals(va6Var.d, va6Var2.d) && i3 == va6Var2.e))) ? i + 1 : 0;
                }
                i2++;
            }
            ArrayList arrayList3 = this.l2;
            arrayList3.add(new ua6(i2, arrayList3.isEmpty()));
            this.l2.addAll(arrayList2);
            arrayList = arrayList2;
            i2++;
        }
    }

    public final void q1() {
        String str = null;
        if (this.a2) {
            this.v2.c(hi6.M0(2131748851, null), false, false);
            return;
        }
        int i = this.Y1;
        if (i != 19 && i != 32 && !e1()) {
            HashSet hashSet = this.p2;
            if (i != 11 && i != 34) {
                if (hashSet.size() <= 0) {
                    pa6 pa6Var = this.v2;
                    pa6Var.r = false;
                    pa6Var.d(true);
                    return;
                } else {
                    if (i == 2) {
                        str = hi6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i == 5) {
                        str = hi6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.v2.c(str, true, true);
                    return;
                }
            }
            pa6 pa6Var2 = this.v2;
            if (pa6Var2.J == null) {
                v03 v03Var = new v03(pa6Var2.getContext(), null);
                pa6Var2.J = v03Var;
                v03Var.setGravity(3);
                v03 v03Var2 = pa6Var2.J;
                int i2 = cyb.xi;
                int i3 = cyb.Bi;
                u03 u03Var = v03Var2.a;
                u03Var.u = i2;
                u03Var.v = i3;
                u03Var.b = 0.8f;
                pa6Var2.setClipChildren(false);
                pa6Var2.addView(pa6Var2.J, h3f.e(-1, 24, 16));
            }
            if (this.P1) {
                int size = hashSet.size();
                pa6 pa6Var3 = this.v2;
                if (size > 0) {
                    pa6Var3.c(hi6.M0(2131745253, null), true, true);
                } else {
                    pa6Var3.c(hi6.M0(2131754550, null), true, true);
                }
            } else {
                this.v2.c(hi6.M0(2131752000, null), true, true);
            }
            this.v2.J.a.c(hashSet.size(), true);
            this.v2.invalidate();
            return;
        }
        ii1 ii1Var = this.T1;
        boolean z = ii1Var.a;
        if ((z || ii1Var.b) && !ii1Var.l && !ii1Var.d) {
            boolean z2 = ii1Var.m;
            pa6 pa6Var4 = this.v2;
            if (z2) {
                pa6Var4.c(hi6.M0(2131747473, null), true, true);
                return;
            } else {
                pa6Var4.r = false;
                pa6Var4.d(true);
                return;
            }
        }
        o61 o61Var = this.J2;
        if (z) {
            boolean k = xo0.k();
            pa6 pa6Var5 = this.v2;
            if (k) {
                pa6Var5.c(hi6.M0(2131753578, null), true, true);
            } else {
                pa6Var5.c(hi6.M0(d1() ? 2131753612 : 2131753650, null), true, true);
            }
            this.x2.i(hi6.M0(2131753651, null), true, true);
            if (o61Var != null) {
                o61Var.i(hi6.M0(2131753612, null), true, true);
                return;
            }
            return;
        }
        if (ii1Var.m) {
            this.x2.i(hi6.M0(2131747473, null), true, true);
            if (o61Var != null) {
                o61Var.i(hi6.M0(2131747473, null), true, true);
            }
            this.v2.c(hi6.M0(2131747473, null), true, true);
            return;
        }
        if (xo0.k()) {
            if (o61Var != null) {
                o61Var.i(hi6.M0(2131753612, null), true, true);
            }
            this.x2.i(hi6.M0(2131753651, null), true, true);
            this.v2.c(hi6.M0(2131753578, null), true, true);
            return;
        }
        if (o61Var != null) {
            o61Var.i(hi6.M0(2131747473, null), true, true);
        }
        this.x2.i(hi6.M0(2131747473, null), true, true);
        this.v2.c(hi6.M0(2131747473, null), true, true);
    }

    public final void r1() {
        String M0;
        if (this.a2) {
            this.v2.c(hi6.M0(2131748851, null), false, false);
            return;
        }
        int i = this.Y1;
        if (i == 19 || i == 32 || e1()) {
            boolean k = xo0.k();
            pa6 pa6Var = this.v2;
            if (!k) {
                pa6Var.f.setText(hi6.M0(d1() ? 2131753612 : 2131753650, null));
                return;
            }
            gt8 gt8Var = pa6Var.f;
            ii1 ii1Var = this.T1;
            if (ii1Var == null || !ii1Var.d) {
                M0 = hi6.M0(d1() ? 2131753612 : 2131753650, null);
            } else {
                M0 = hi6.M0(2131753578, null);
            }
            gt8Var.setText(M0);
            ii1 ii1Var2 = this.T1;
            if (ii1Var2 == null || !ii1Var2.m) {
                return;
            }
            this.v2.f.setText(hi6.M0(2131747473, null));
            return;
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new ip2(R.drawable.msg_copy_filled, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) hi6.M0(2131751721, null));
            this.v2.f.setText(spannableStringBuilder);
            return;
        }
        if (dlc.h(this.a).p() || lj7.s1(this.a).N3() || this.E2) {
            this.v2.f.setText(hi6.M0(2131747473, null));
            pa6 pa6Var2 = this.v2;
            pa6Var2.E.p = null;
            pa6Var2.G.setVisibility(8);
            return;
        }
        this.v2.f.setText(hi6.M0(2131748920, null));
        ab6 ab6Var = this.D2;
        if (ab6Var == null) {
            pa6 pa6Var3 = this.v2;
            pa6Var3.E.p = null;
            pa6Var3.G.setVisibility(8);
            return;
        }
        int i2 = ab6Var.e;
        int i3 = i2 + 1;
        int i4 = ab6Var.f;
        if (i3 == i4) {
            this.v2.setIcon(R.raw.addone_icon);
            return;
        }
        if (i2 != 0 && i4 != 0) {
            float f = i4 / i2;
            if (f >= 1.6f && f <= 2.5f) {
                this.v2.setIcon(R.raw.double_icon);
                return;
            }
        }
        pa6 pa6Var4 = this.v2;
        pa6Var4.E.p = null;
        pa6Var4.G.setVisibility(8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a1, code lost:
    
        if (r1.isEmpty() == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b3, code lost:
    
        r1 = r6.u2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b5, code lost:
    
        if (r1 == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00bb, code lost:
    
        if (r1.size() != 1) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00bd, code lost:
    
        r1 = r6.t2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00bf, code lost:
    
        if (r1 == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c5, code lost:
    
        if (r1.size() != 1) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c9, code lost:
    
        if (r6.P1 == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b1, code lost:
    
        if (r1.size() >= r6.s2.size()) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s1() {
        int size;
        this.d2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        this.h2 = -1;
        this.Q1 = -1;
        this.i2 = -1;
        this.k2 = -1;
        this.b2 = 1;
        this.c2 = 0;
        int i = this.Y1;
        if (i == 19 || i == 18 || i == 20 || i == 24 || i == 27 || i == 28 || i == 22 || i == 23 || i == 25 || i == 26 || i == 29 || i == 21 || i == 30 || i == 35) {
            if (i != 19 || bf2.N(Z0())) {
                this.q1 = 0.24f;
                int i2 = this.b2;
                this.b2 = i2 + 1;
                this.Q1 = i2;
                if (lj7.s1(this.a).n4.X1.f) {
                    int i3 = this.b2;
                    this.b2 = i3 + 1;
                    this.j2 = i3;
                }
            }
            p1();
            int i4 = this.b2;
            int i5 = i4 + 1;
            this.b2 = i5;
            this.k2 = i4;
            this.b2 = (this.l2.size() - 1) + i5;
        } else if (i == 31 || i == 32) {
            this.q1 = 0.24f;
            p1();
            int i6 = this.b2;
            this.f2 = i6;
            int i7 = i6 + 1;
            this.b2 = i7;
            this.k2 = i6;
            int size2 = (this.l2.size() - 1) + i7;
            this.b2 = size2;
            this.g2 = size2;
        } else if (!b1(i)) {
            int i8 = this.Y1;
            if (i8 == 11 || i8 == 34) {
                this.q1 = 0.24f;
            } else {
                int i9 = this.b2;
                this.d2 = i9;
                this.b2 = i9 + 2;
                this.e2 = i9 + 1;
            }
            if (this.z2) {
                int i10 = this.b2;
                this.b2 = i10 + 1;
                this.h2 = i10;
            } else {
                if (i8 == 11) {
                    if (this.P1) {
                        if (!lj7.s1(this.a).N3()) {
                            ArrayList arrayList = this.u2;
                            if (arrayList != null) {
                            }
                            ArrayList arrayList2 = this.t2;
                            if (arrayList2 != null) {
                            }
                        }
                    }
                }
                int i11 = this.b2;
                this.f2 = i11;
                int i12 = this.Y1;
                if (i12 == 11 || i12 == 34) {
                    size = this.s2.size() + i11;
                    this.b2 = size;
                } else if (i12 == 5) {
                    size = this.q2.size() + i11;
                    this.b2 = size;
                } else {
                    size = this.Z1.size() + i11;
                    this.b2 = size;
                }
                this.g2 = size;
                if (this.g2 - this.f2 > 1) {
                    int i13 = this.b2;
                    this.b2 = i13 + 1;
                    this.i2 = i13;
                }
            }
        }
        this.j1.getAdapter().f();
    }
}
