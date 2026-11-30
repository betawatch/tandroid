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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class o56 extends oy0 implements ap7 {
    public static final /* synthetic */ int R2 = 0;
    public final TextView A2;
    public d51 B2;
    public Runnable C2;
    public boolean D2;
    public q89 E2;
    public final e F2;
    public sb G2;
    public n56 H2;
    public boolean I2;
    public TLRPC.Chat J2;
    public final pk4 K2;
    public Runnable L2;
    public int M2;
    public final d51 N2;
    public int O2;
    public int P2;
    public String Q2;
    public int S1;
    public boolean T1;
    public int U1;
    public long V1;
    public TL_stories.TL_premium_boostsStatus W1;
    public yg1 X1;
    public m56 Y1;
    public boolean Z1;
    public boolean a2;
    public ec2 b2;
    public final int c2;
    public final ArrayList d2;
    public boolean e2;
    public int f2;
    public int g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public int l2;
    public int m2;
    public int n2;
    public int o2;
    public ArrayList p2;
    public boolean q2;
    public int r2;
    public l56 s2;
    public final HashSet t2;
    public final ArrayList u2;
    public final ArrayList v2;
    public ArrayList w2;
    public ArrayList x2;
    public ArrayList y2;
    public c56 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o56(int i, int i2, kqb kqbVar, Context context, e eVar) {
        super(context, eVar, false, h1(i), kqbVar);
        byte b = 0;
        this.U1 = -1;
        this.a2 = false;
        this.d2 = new ArrayList();
        this.g2 = -1;
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        this.k2 = -1;
        this.l2 = -1;
        this.m2 = -1;
        this.n2 = -1;
        this.o2 = -1;
        this.r2 = -1;
        this.t2 = new HashSet();
        this.u2 = new ArrayList();
        this.v2 = new ArrayList();
        this.w2 = new ArrayList();
        this.x2 = new ArrayList();
        this.y2 = new ArrayList();
        this.D2 = false;
        this.M2 = 0;
        this.P2 = -4;
        K(pqb.v0(pqb.h5, this.J0));
        this.O2 = this.H0;
        this.F2 = eVar;
        this.a = i2;
        this.c2 = i;
        X0();
        y1();
        byte b2 = 1;
        byte b3 = 2;
        if (i == 2) {
            this.D2 = true;
            y1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new x46(this, b));
        } else if (i == 5) {
            this.D2 = true;
            y1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new x46(this, b3));
        }
        x1();
        if (i == 32 || i1()) {
            pk4 pk4Var = new pk4(getContext());
            this.K2 = pk4Var;
            this.c.addView(pk4Var, que.c(-1.0f, -1));
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35 || i == 31) {
            ((ViewGroup) this.z2.getParent()).removeView(this.z2);
            sb sbVar = this.G2;
            if (sbVar != null) {
                ((ViewGroup) sbVar.getParent()).removeView(this.G2);
            }
            this.n1.setPadding(0, 0, 0, 0);
            TextView textView = new TextView(context);
            this.A2 = textView;
            textView.setGravity(17);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine(true);
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(gl.o());
            textView.setText(this.z2.getTextView().getText());
            nrb.X(textView, pqb.Ji, kqbVar);
            textView.setOnClickListener(new w46(this, b));
            int M = gl.M(8.0f);
            int i3 = pqb.Fi;
            int v0 = pqb.v0(i3, kqbVar);
            int i4 = pqb.d6;
            int o = en2.o(pqb.v0(i4, kqbVar), ep7.E1);
            hf0 i0 = pqb.i0(M, M, M, M, v0, o, o);
            jrb M2 = nrb.M(i3);
            jrb g = nrb.g(i4, ep7.E1);
            textView.setBackground(i0);
            nrb.j(textView, i0, M2, g, kqbVar);
        }
        if (i == 32) {
            ((ViewGroup) this.z2.getParent()).removeView(this.z2);
            d51 d51Var = new d51(kqbVar, context, true);
            this.N2 = d51Var;
            d51Var.k();
            d51Var.i(sc6.M0(2131753610, null), false, true);
            d51Var.setOnClickListener(new w46(this, b2));
            this.b.addView(d51Var, que.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new y46(this, (byte) 3));
        }
        if (i == 19 || i == 18) {
            this.b.post(new y46(this, (byte) 4));
        }
    }

    public static n56 g1(int i, int i2) {
        n56 n56Var = new n56();
        n56Var.a = 0;
        n56Var.b = null;
        n56Var.c = null;
        n56Var.d = null;
        n56Var.e = 0;
        n56Var.f = 0;
        if (i == 0) {
            n56Var.e = ce7.s1(i2).l4.l1.f();
            n56Var.f = ce7.s1(i2).l4.m1.f();
            n56Var.a = R.drawable.msg_limit_pin;
            n56Var.b = sc6.a0("LimitReachedPinDialogs", null, 2131748700, Integer.valueOf(n56Var.e), Integer.valueOf(n56Var.f));
            n56Var.c = sc6.a0("LimitReachedPinDialogsPremium", null, 2131748698, Integer.valueOf(n56Var.f));
            n56Var.d = sc6.a0("LimitReachedPinDialogsLocked", null, 2131748699, Integer.valueOf(n56Var.e));
            return n56Var;
        }
        if (i == 33) {
            n56Var.e = ce7.s1(i2).l4.p2.f();
            n56Var.f = ce7.s1(i2).l4.q2.f();
            n56Var.a = R.drawable.msg_limit_pin;
            n56Var.b = sc6.a0(null, null, 2131748697, Integer.valueOf(n56Var.e), Integer.valueOf(n56Var.f));
            n56Var.c = sc6.a0(null, null, 2131748695, Integer.valueOf(n56Var.f));
            n56Var.d = sc6.a0(null, null, 2131748696, Integer.valueOf(n56Var.e));
            return n56Var;
        }
        if (i == 2) {
            n56Var.e = ce7.s1(i2).l4.p3.f();
            n56Var.f = ce7.s1(i2).l4.n1.f();
            n56Var.a = R.drawable.msg_limit_links;
            n56Var.b = sc6.a0("LimitReachedPublicLinks", null, 2131748693, Integer.valueOf(n56Var.e), Integer.valueOf(n56Var.f));
            n56Var.c = sc6.a0("LimitReachedPublicLinksPremium", null, 2131748691, Integer.valueOf(n56Var.f));
            n56Var.d = sc6.a0("LimitReachedPublicLinksLocked", null, 2131748692, Integer.valueOf(n56Var.e));
            return n56Var;
        }
        if (i == 12) {
            n56Var.e = ce7.s1(i2).l4.C1.f();
            n56Var.f = ce7.s1(i2).l4.B3.f();
            n56Var.a = R.drawable.msg_limit_links;
            n56Var.b = sc6.a0("LimitReachedFolderLinks", null, 2131748706, Integer.valueOf(n56Var.e), Integer.valueOf(n56Var.f));
            n56Var.c = sc6.a0("LimitReachedFolderLinksPremium", null, 2131748704, Integer.valueOf(n56Var.f));
            n56Var.d = sc6.a0("LimitReachedFolderLinksLocked", null, 2131748705, Integer.valueOf(n56Var.e));
            return n56Var;
        }
        if (i == 13) {
            n56Var.e = ce7.s1(i2).l4.L1.f();
            n56Var.f = ce7.s1(i2).l4.C3.f();
            n56Var.a = R.drawable.msg_limit_folder;
            n56Var.b = sc6.a0("LimitReachedSharedFolders", null, 2131748689, Integer.valueOf(n56Var.e), Integer.valueOf(n56Var.f));
            n56Var.c = sc6.a0("LimitReachedSharedFoldersPremium", null, 2131748687, Integer.valueOf(n56Var.f));
            n56Var.d = sc6.a0("LimitReachedSharedFoldersLocked", null, 2131748688, Integer.valueOf(n56Var.e));
            return n56Var;
        }
        if (i == 3) {
            n56Var.e = ce7.s1(i2).l4.h1.f();
            n56Var.f = ce7.s1(i2).l4.i1.f();
            n56Var.a = R.drawable.msg_limit_folder;
            n56Var.b = sc6.a0("LimitReachedFolders", null, 2131748703, Integer.valueOf(n56Var.e), Integer.valueOf(n56Var.f));
            n56Var.c = sc6.a0("LimitReachedFoldersPremium", null, 2131748701, Integer.valueOf(n56Var.f));
            n56Var.d = sc6.a0("LimitReachedFoldersLocked", null, 2131748702, Integer.valueOf(n56Var.e));
            return n56Var;
        }
        if (i == 4) {
            n56Var.e = ce7.s1(i2).l4.j1.f();
            n56Var.f = ce7.s1(i2).l4.k1.f();
            n56Var.a = R.drawable.msg_limit_chats;
            n56Var.b = sc6.a0("LimitReachedChatInFolders", null, 2131748721, Integer.valueOf(n56Var.e), Integer.valueOf(n56Var.f));
            n56Var.c = sc6.a0("LimitReachedChatInFoldersPremium", null, 2131748719, Integer.valueOf(n56Var.f));
            n56Var.d = sc6.a0("LimitReachedChatInFoldersLocked", null, 2131748720, Integer.valueOf(n56Var.e));
            return n56Var;
        }
        if (i == 5) {
            n56Var.e = ce7.s1(i2).l4.t3.f();
            n56Var.f = ce7.s1(i2).l4.u3.f();
            n56Var.a = R.drawable.msg_limit_groups;
            n56Var.b = sc6.a0("LimitReachedCommunities", null, 2131748718, Integer.valueOf(n56Var.e), Integer.valueOf(n56Var.f));
            n56Var.c = sc6.a0("LimitReachedCommunitiesPremium", null, 2131748716, Integer.valueOf(n56Var.f));
            n56Var.d = sc6.a0("LimitReachedCommunitiesLocked", null, 2131748717, Integer.valueOf(n56Var.e));
            return n56Var;
        }
        if (i == 6) {
            n56Var.e = 100;
            n56Var.f = ep7.d3;
            n56Var.a = R.drawable.msg_limit_folder;
            n56Var.b = sc6.a0("LimitReachedFileSize", null, 2131748709, "2 GB", "4 GB");
            n56Var.c = sc6.a0("LimitReachedFileSizePremium", null, 2131748707, "4 GB");
            n56Var.d = sc6.a0("LimitReachedFileSizeLocked", null, 2131748708, "2 GB");
            return n56Var;
        }
        if (i == 7) {
            n56Var.e = 3;
            n56Var.f = 4;
            n56Var.a = R.drawable.msg_limit_accounts;
            n56Var.b = sc6.a0("LimitReachedAccounts", null, 2131748723, 3, Integer.valueOf(n56Var.f));
            n56Var.c = sc6.a0("LimitReachedAccountsPremium", null, 2131748722, Integer.valueOf(n56Var.f));
            n56Var.d = sc6.a0("LimitReachedAccountsPremium", null, 2131748722, Integer.valueOf(n56Var.e));
            return n56Var;
        }
        if (i == 11) {
            n56Var.e = 0;
            n56Var.f = 0;
            n56Var.a = R.drawable.msg_limit_links;
            n56Var.b = sc6.a0("LimitReachedAccounts", null, 2131748723, 0, Integer.valueOf(n56Var.f));
            n56Var.c = "";
            n56Var.d = "";
            return n56Var;
        }
        if (i == 14) {
            n56Var.e = ce7.s1(i2).l4.D1.f();
            n56Var.f = ce7.s1(i2).l4.E1.f();
            n56Var.a = R.drawable.msg_limit_stories;
            n56Var.b = sc6.H(',', "LimitReachedStoriesCount2First", n56Var.e) + "\n" + sc6.H(',', "LimitReachedStoriesCount2Second", n56Var.f);
            n56Var.c = sc6.H(',', "LimitReachedStoriesCount2Premium", n56Var.f);
            n56Var.d = sc6.H(',', "LimitReachedStoriesCount2Premium", n56Var.e);
            return n56Var;
        }
        if (i == 15) {
            n56Var.e = ce7.s1(i2).l4.H1.f();
            n56Var.f = ce7.s1(i2).l4.I1.f();
            n56Var.a = R.drawable.msg_limit_stories;
            n56Var.b = sc6.a0("LimitReachedStoriesWeekly", null, 2131748675, Integer.valueOf(n56Var.e), Integer.valueOf(n56Var.f));
            n56Var.c = sc6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748674, Integer.valueOf(n56Var.f));
            n56Var.d = sc6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748674, Integer.valueOf(n56Var.e));
            return n56Var;
        }
        if (i == 16) {
            n56Var.e = ce7.s1(i2).l4.J1.f();
            n56Var.f = ce7.s1(i2).l4.K1.f();
            n56Var.a = R.drawable.msg_limit_stories;
            n56Var.b = sc6.a0("LimitReachedStoriesMonthly", null, 2131748677, Integer.valueOf(n56Var.e), Integer.valueOf(n56Var.f));
            n56Var.c = sc6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748676, Integer.valueOf(n56Var.f));
            n56Var.d = sc6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748676, Integer.valueOf(n56Var.e));
            return n56Var;
        }
        if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return n56Var;
        }
        n56Var.e = ce7.s1(i2).l4.J1.f();
        n56Var.f = ce7.s1(i2).l4.K1.f();
        n56Var.a = R.drawable.filled_limit_boost;
        n56Var.b = sc6.a0("LimitReachedStoriesMonthly", null, 2131748677, Integer.valueOf(n56Var.e), Integer.valueOf(n56Var.f));
        n56Var.c = sc6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748676, Integer.valueOf(n56Var.f));
        n56Var.d = sc6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748676, Integer.valueOf(n56Var.e));
        return n56Var;
    }

    public static boolean h1(int i) {
        return i == 0 || i == 33 || i == 3 || i == 4 || i == 6 || i == 7 || i == 12 || i == 13 || i == 14 || i == 15 || i == 16;
    }

    public static String m1(int i) {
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

    public static void o1(e eVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, yg1 yg1Var, long j, boolean z) {
        if (tL_premium_boostsStatus == null || yg1Var == null || eVar.getContext() == null) {
            return;
        }
        o56 o56Var = new o56(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
        o56Var.s1(yg1Var);
        o56Var.r1(tL_premium_boostsStatus, true);
        o56Var.t1(j);
        if (z) {
            eVar.showDialog(o56Var);
        } else {
            o56Var.show();
        }
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        return new g56(this);
    }

    @Override // oy0
    public final CharSequence K0() {
        int i = this.c2;
        if (i == 11) {
            return sc6.M0(2131752365, null);
        }
        if (i == 34) {
            return sc6.M0(2131752595, null);
        }
        if (i == 35) {
            return sc6.M0(2131743521, null);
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
                return sc6.M0(2131743521, null);
            case 19:
            case ep7.S /* 30 */:
                return sc6.M0(j1() ? 2131753610 : 2131753648, null);
            case 31:
                return sc6.M0(2131753585, null);
            case 32:
                return sc6.M0(2131753610, null);
            default:
                return sc6.M0(2131748724, null);
        }
    }

    @Override // oy0
    public final void Q0(jpa jpaVar) {
        int i;
        Context context = jpaVar.getContext();
        d51 d51Var = new d51(this.J0, context, true);
        this.B2 = d51Var;
        d51Var.setFlickeringLoading(true);
        this.B2.i(sc6.M0(2131753649, null), false, true);
        byte b = 2;
        this.B2.setOnClickListener(new w46(this, b));
        c56 c56Var = new c56(this, context, this.J0);
        this.z2 = c56Var;
        g1f.b(c56Var, 0.02f, 1.2f);
        if (!this.s1 && (i = this.c2) != 18) {
            byte b2 = 20;
            if (i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                sb sbVar = new sb(b2, context, this);
                this.G2 = sbVar;
                nrb.h(pqb.h5, this.J0, sbVar);
                jpaVar.addView(this.G2, que.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        }
        c56 c56Var2 = this.z2;
        float f = (this.u0 / gl.p) + 16.0f;
        jpaVar.addView(c56Var2, que.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = gl.M(72.0f);
        l99 l99Var = this.n1;
        l99Var.setPadding(0, 0, 0, M);
        l99Var.setClipToPadding(false);
        l99Var.setClipChildren(false);
        l99Var.setOnItemClickListener(new wh4(this, (byte) 9));
        l99Var.setOnItemLongClickListener(new z46(this, b));
        byte b3 = 3;
        this.z2.w.setOnClickListener(new vw5(this, context, b3));
        this.z2.h.setOnClickListener(new w46(this, b3));
        this.E2 = new q89(l99Var, true);
    }

    public final void Z0(final ob6 ob6Var, boolean z) {
        if (!ob6Var.a() || z) {
            final byte b = 1;
            ob6Var.setLoading(true);
            ce7.s1(this.a).G0();
            long j = this.V1;
            int i = this.X1.g;
            final byte b2 = 0;
            on0.a(-j, Arrays.asList(Integer.valueOf(i)), new gfc(this) { // from class: b56
                public final /* synthetic */ o56 b;

                {
                    this.b = this;
                }

                @Override // gfc
                public final void a(Object obj) {
                    byte b3 = b2;
                    ob6 ob6Var2 = ob6Var;
                    o56 o56Var = this.b;
                    switch (b3) {
                        case 0:
                            ce7.s1(o56Var.a).G0().a(o56Var.V1, new ft(o56Var, ob6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 24));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    gl.e3(new sh5(o56Var, ob6Var2, (byte) 29), intValue * 1000);
                                    break;
                                } else {
                                    ym0.g(intValue);
                                }
                            }
                            ob6Var2.setLoading(false);
                            break;
                    }
                }
            }, new gfc(this) { // from class: b56
                public final /* synthetic */ o56 b;

                {
                    this.b = this;
                }

                @Override // gfc
                public final void a(Object obj) {
                    byte b3 = b;
                    ob6 ob6Var2 = ob6Var;
                    o56 o56Var = this.b;
                    switch (b3) {
                        case 0:
                            ce7.s1(o56Var.a).G0().a(o56Var.V1, new ft(o56Var, ob6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 24));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    gl.e3(new sh5(o56Var, ob6Var2, (byte) 29), intValue * 1000);
                                    break;
                                } else {
                                    ym0.g(intValue);
                                }
                            }
                            ob6Var2.setLoading(false);
                            break;
                    }
                }
            });
        }
    }

    public final void a1() {
        if (this.B2.isAttachedToWindow()) {
            Z0(this.B2, false);
            return;
        }
        d51 d51Var = this.N2;
        if (d51Var == null || !d51Var.isAttachedToWindow()) {
            Z0(this.z2, false);
        } else {
            Z0(d51Var, false);
        }
    }

    public int b1() {
        return 0;
    }

    public final String c1() {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.W1;
        if (tL_premium_boostsStatus != null && !TextUtils.isEmpty(tL_premium_boostsStatus.boost_url)) {
            return this.W1.boost_url;
        }
        int i = this.a;
        long j = this.V1;
        ce7 s1 = ce7.s1(i);
        long j2 = -j;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j2));
        if (TextUtils.isEmpty(fd2.K(M0, false))) {
            return uv6.n(j2, "https://t.me/boost/?c=");
        }
        return "https://t.me/boost/" + fd2.K(M0, false);
    }

    public final String d1(boolean z) {
        String str;
        int i;
        if (this.c2 == 32) {
            TLRPC.Chat f1 = f1();
            TLRPC.ChatFull N0 = ce7.s1(this.a).N0(-this.V1);
            return sc6.G(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), "BoostingRemoveRestrictionsSubtitle", f1 == null ? "" : f1.title);
        }
        TLRPC.Chat M0 = ce7.s1(this.a).M0(Long.valueOf(-this.V1));
        if (M0 == null) {
            str = sc6.M0(j1() ? 2131754872 : 2131754900, null);
        } else {
            str = M0.title;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.W1;
        boolean z2 = tL_premium_boostsStatus.boosts == tL_premium_boostsStatus.current_level_boosts;
        if (k1() && this.W1.next_level_boosts != 0 && z) {
            i = j1() ? 2131749166 : 2131752316;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.W1;
            int i2 = tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts;
            return sc6.a0(null, null, i, str, sc6.G(i2, "MoreBoosts", Integer.valueOf(i2)));
        }
        if (z2 && this.X1.d) {
            if (this.W1.level == 1) {
                return sc6.a0(null, null, j1() ? 2131749239 : 2131752416, new Object[0]);
            }
            return sc6.a0(null, null, j1() ? 2131749238 : 2131752415, Integer.valueOf(this.W1.level), sc6.G(this.W1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.X1.d;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus3 = this.W1;
        if (z3) {
            if (tL_premium_boostsStatus3.level == 0) {
                i = j1() ? 2131749166 : 2131752316;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus4 = this.W1;
                int i3 = tL_premium_boostsStatus4.next_level_boosts - tL_premium_boostsStatus4.boosts;
                return sc6.a0(null, null, i, str, sc6.G(i3, "MoreBoosts", Integer.valueOf(i3)));
            }
            if (tL_premium_boostsStatus3.next_level_boosts == 0) {
                return sc6.a0(null, null, j1() ? 2131749238 : 2131752415, Integer.valueOf(this.W1.level), sc6.G(this.W1.level + 1, "BoostStories", new Object[0]));
            }
            i = j1() ? 2131749166 : 2131752316;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus5 = this.W1;
            int i4 = tL_premium_boostsStatus5.next_level_boosts - tL_premium_boostsStatus5.boosts;
            return sc6.a0(null, null, i, str, sc6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        if (tL_premium_boostsStatus3.level == 0) {
            i = j1() ? 2131749166 : 2131752316;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus6 = this.W1;
            int i5 = tL_premium_boostsStatus6.next_level_boosts - tL_premium_boostsStatus6.boosts;
            return sc6.a0(null, null, i, str, sc6.G(i5, "MoreBoosts", Integer.valueOf(i5)));
        }
        if (tL_premium_boostsStatus3.next_level_boosts == 0) {
            return sc6.a0(null, null, j1() ? 2131749238 : 2131752415, Integer.valueOf(this.W1.level), sc6.G(this.W1.level + 1, "BoostStories", new Object[0]));
        }
        i = j1() ? 2131749166 : 2131752316;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus7 = this.W1;
        int i6 = tL_premium_boostsStatus7.next_level_boosts - tL_premium_boostsStatus7.boosts;
        return sc6.a0(null, null, i, str, sc6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull N0;
        if (i != ep7.X2) {
            if (i != ep7.W2) {
                if (i == ep7.V2) {
                    dismiss();
                    return;
                }
                return;
            }
            TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) objArr[3];
            if (tL_premium_boostsStatus == null || this.X1 == null) {
                return;
            }
            this.W1.boosts += intValue;
            if (this.c2 == 32 && (N0 = ce7.s1(this.a).N0(-this.V1)) != null) {
                N0.boosts_applied += intValue;
            }
            l1();
            r1(tL_premium_boostsStatus, this.Z1);
            yg1 yg1Var = this.X1;
            yg1Var.m = this.W1.next_level_boosts <= 0;
            yg1Var.l = true;
            yg1Var.a(tL_premium_myBoosts);
            if (n1()) {
                w21 Q = new e31(this.c, this.J0).Q(R.raw.ic_boosts_replace, 30, sc6.G(intValue, "BoostingReassignedFromPlural", sc6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                Q.j = 4000;
                Q.k(true);
                return;
            }
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
        boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
        e eVar = this.r1;
        e lastFragment = eVar.getParentLayout().getLastFragment();
        if (lastFragment instanceof z82) {
            List fragmentStack = eVar.getParentLayout().getFragmentStack();
            e eVar2 = fragmentStack.size() >= 2 ? (e) dp1.m(2, fragmentStack) : null;
            e eVar3 = fragmentStack.size() >= 3 ? (e) dp1.m(3, fragmentStack) : null;
            r6 = fragmentStack.size() >= 4 ? (e) dp1.m(4, fragmentStack) : null;
            if (eVar2 instanceof m92) {
                ((ActionBarLayout) eVar.getParentLayout()).c0(eVar2, false);
            }
            dismiss();
            if (!booleanValue) {
                lastFragment.finishFragment();
                ym0.f(eVar3, chat, false);
                return;
            } else {
                if (eVar3 instanceof ProfileActivity) {
                    ((ActionBarLayout) eVar.getParentLayout()).c0(eVar3, false);
                }
                lastFragment.finishFragment();
                ym0.f(r6, chat, true);
                return;
            }
        }
        if ((lastFragment instanceof cv1) && booleanValue) {
            ym0.f(lastFragment, chat, true);
            return;
        }
        if ((lastFragment instanceof yh1) && booleanValue) {
            List fragmentStack2 = eVar.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                e eVar4 = (e) fragmentStack2.get(size);
                if ((eVar4 instanceof cv1) || (eVar4 instanceof dk3)) {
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
                ym0.f(r6, chat, true);
                return;
            }
            return;
        }
        jeb jebVar = jeb.G2;
        if (!booleanValue) {
            if (jebVar == null || !jebVar.d) {
                dismiss();
                ym0.f(LaunchActivity.Q(), chat, false);
                return;
            }
            cv1 ga = cv1.ga(-chat.id);
            LaunchActivity.Q().presentFragment(ga, false, false);
            jeb.w();
            dismiss();
            ym0.f(ga, chat, false);
            return;
        }
        if (jebVar != null && jebVar.d) {
            cv1 ga2 = cv1.ga(-chat.id);
            LaunchActivity.Q().presentFragment(ga2, false, false);
            jeb.w();
            dismiss();
            ym0.f(ga2, chat, true);
            return;
        }
        List fragmentStack3 = eVar.getParentLayout().getFragmentStack();
        r6 = fragmentStack3.size() >= 2 ? (e) dp1.m(2, fragmentStack3) : null;
        eVar.finishFragment();
        dismiss();
        if (r6 instanceof cv1) {
            ym0.f(r6, chat, true);
        }
    }

    public final String e1() {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.W1;
        if (tL_premium_boostsStatus.next_level_boosts == 0) {
            return sc6.a0("BoostsMaxLevelReached", null, 2131753143, new Object[0]);
        }
        if (tL_premium_boostsStatus.level > 0 && !this.X1.d) {
            return sc6.M0(j1() ? 2131753610 : 2131753648, null);
        }
        boolean z = this.Z1;
        int i = this.c2;
        if (!z) {
            if (i == 32) {
                return sc6.M0(j1() ? 2131753610 : 2131753648, null);
            }
            if (this.X1.d) {
                return sc6.M0(j1() ? 2131742462 : 2131742464, null);
            }
            return sc6.M0(j1() ? 2131753512 : 2131753513, null);
        }
        if (i == 32) {
            return sc6.M0(j1() ? 2131753610 : 2131753648, null);
        }
        TLRPC.Chat M0 = ce7.s1(this.a).M0(Long.valueOf(-this.V1));
        if (this.X1.d) {
            return sc6.a0("YouBoostedChannel2", null, 2131742463, M0.title);
        }
        return sc6.M0(j1() ? 2131753610 : 2131753648, null);
    }

    public final TLRPC.Chat f1() {
        return ce7.s1(this.a).M0(Long.valueOf(-this.V1));
    }

    public final boolean i1() {
        int i = this.c2;
        return i == 19 || i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 27 || i == 28 || i == 23 || i == 30 || i == 35;
    }

    public final boolean j1() {
        return !fd2.V(ce7.s1(this.a).M0(Long.valueOf(-this.V1)));
    }

    public final boolean k1() {
        return i1() && fd2.N(f1());
    }

    public final void l1() {
        l56 l56Var = this.s2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.W1;
        int i = tL_premium_boostsStatus.boosts;
        int i2 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.current_level_boosts;
        l56Var.b++;
        l56Var.a = bwe.a((i - r2) / i2, 0.0f, 1.0f);
        l56Var.a0 = true;
        l56Var.b0 = l56Var.n;
        l56Var.j(i, true);
        l56Var.J.requestLayout();
        l56Var.requestLayout();
    }

    public final boolean n1() {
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
        ep7 f6 = ep7.f(this.a);
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.W1;
        yg1 yg1Var = this.X1;
        yg1Var.getClass();
        yg1 yg1Var2 = new yg1();
        yg1Var2.a = yg1Var.a;
        yg1Var2.b = yg1Var.b;
        yg1Var2.c = yg1Var.c;
        yg1Var2.d = yg1Var.d;
        yg1Var2.e = yg1Var.e;
        yg1Var2.g = yg1Var.g;
        yg1Var2.h = yg1Var.h;
        yg1Var2.i = yg1Var.i;
        yg1Var2.j = yg1Var.j;
        yg1Var2.k = yg1Var.k;
        yg1Var2.m = yg1Var.m;
        byte b = 2;
        f6.m(ep7.r3, tL_premium_boostsStatus, yg1Var2, Long.valueOf(this.V1));
        d51 d51Var = this.N2;
        if (d51Var != null) {
            TLRPC.ChatFull N0 = ce7.s1(this.a).N0(-this.V1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (max == 0) {
                ep7.f(this.a).m(ep7.q3, new Object[0]);
                dismiss();
                return false;
            }
            d51Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new h7(b));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.Y1, transitionSet);
        m56 m56Var = this.Y1;
        mm0 mm0Var = m56Var.c;
        int indexOfChild = m56Var.indexOfChild(m56Var.b);
        o56 o56Var = m56Var.e;
        if (o56Var.Z1) {
            int indexOfChild2 = m56Var.indexOfChild(m56Var.d);
            m56Var.removeView(m56Var.d);
            m56Var.d.removeView(m56Var.a);
            m56Var.d.removeView(mm0Var);
            LinearLayout linearLayout = new LinearLayout(m56Var.getContext());
            m56Var.d = linearLayout;
            linearLayout.setOrientation(0);
            m56Var.d.setWeightSum(1.0f);
            m56Var.d.addView(m56Var.a, que.p(-2, -2, 1.0f, 0));
            m56Var.d.addView(mm0Var, que.t(-2, -2, 48, 0, 2, 0, 0));
            m56Var.addView(m56Var.d, indexOfChild2, que.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = m56Var.indexOfChild(m56Var.a);
            m56Var.removeView(m56Var.a);
            TextView textView = new TextView(m56Var.getContext());
            m56Var.a = textView;
            textView.setTypeface(gl.o());
            m56Var.a.setTextSize(1, 20.0f);
            nrb.X(m56Var.a, pqb.G6, o56Var.J0);
            m56Var.a.setGravity(17);
            m56Var.addView(m56Var.a, indexOfChild3, que.t(-2, -2, 1, 0, 22, 0, 0));
        }
        m56Var.removeView(m56Var.b);
        TextView textView2 = new TextView(m56Var.getContext());
        m56Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = m56Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), m56Var.b.getLineSpacingMultiplier() * 1.1f);
        m56Var.b.setGravity(1);
        nrb.X(m56Var.b, pqb.G6, o56Var.J0);
        m56Var.addView(m56Var.b, indexOfChild, que.t(-2, -2, 1, 24, -2, 24, 17));
        this.Y1.a.setText(e1());
        TextView textView4 = this.Y1.b;
        gr grVar = ce7.s1(this.a).l4;
        boolean j1 = j1();
        int i6 = this.c2;
        String str = null;
        if (i6 == 20) {
            str = sc6.a0(null, null, j1 ? 2131749164 : 2131752313, Integer.valueOf(b1()));
        } else if (i6 == 24) {
            str = sc6.a0(null, null, j1 ? 2131749160 : 2131752310, Integer.valueOf(b1()));
        } else if (i6 == 29) {
            str = sc6.a0(null, null, 2131749163, Integer.valueOf(grVar.l2.f()));
        } else if (i6 == 30) {
            str = sc6.a0(null, null, 2131752307, Integer.valueOf(grVar.b2.f()));
        } else if (i6 == 35) {
            str = sc6.a0(null, null, 2131752314, Integer.valueOf(grVar.c2.f()));
        } else if (i6 == 25) {
            if (j1) {
                f5 = grVar.k2.f();
                i5 = 2131749161;
            } else {
                f5 = grVar.f2.f();
                i5 = 2131752311;
            }
            str = sc6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i6 == 26) {
            if (j1) {
                f4 = grVar.k2.f();
                i4 = 2131749156;
            } else {
                f4 = grVar.f2.f();
                i4 = 2131752305;
            }
            str = sc6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i6 == 27) {
            str = sc6.a0(null, null, j1 ? 2131749158 : 2131752308, Integer.valueOf(grVar.d2.f()));
        } else if (i6 == 28) {
            if (j1) {
                f3 = grVar.m2.f();
                i3 = 2131749159;
            } else {
                f3 = grVar.e2.f();
                i3 = 2131752309;
            }
            str = sc6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i6 == 22) {
            if (j1) {
                f2 = grVar.j2.f();
                i2 = 2131749157;
            } else {
                f2 = grVar.n2.f();
                i2 = 2131752306;
            }
            str = sc6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i6 == 23) {
            if (j1) {
                f = grVar.g2.f();
                i = 2131749162;
            } else {
                f = grVar.o2.f();
                i = 2131752312;
            }
            str = sc6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = d1(false);
        }
        textView4.setText(gl.T2(str));
        w1();
        pk4 pk4Var = this.K2;
        pk4Var.c(false);
        try {
            pk4Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
        this.Y1.c.a(this.X1.i, true);
        this.n1.B0(0);
        if (i6 == 32) {
            this.Y1.c.setVisibility(8);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.f(this.a).b(this, ep7.X2);
        ep7.f(this.a).b(this, ep7.W2);
        ep7.f(this.a).b(this, ep7.V2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.a).n(this, ep7.X2);
        ep7.f(this.a).n(this, ep7.W2);
        ep7.f(this.a).n(this, ep7.V2);
    }

    @Override // nx0
    public final void p0() {
        int v0;
        super.p0();
        try {
            if (this.G0 >= 0 || this.H0 != this.O2 || (v0 = pqb.v0(pqb.h5, this.J0)) == this.H0) {
                return;
            }
            this.H0 = v0;
            this.O2 = v0;
            y0(v0);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void p1(ArrayList arrayList) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        String G = sc6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.q2;
            int i = this.a;
            if (z) {
                hdVar.U = gl.T2(sc6.a0("RevokeLinkAlertChannel", null, 2131745740, ce7.s1(i).N2 + "/" + fd2.K(chat, false), chat.title));
            } else {
                hdVar.U = gl.T2(sc6.a0("RevokeLinkAlert", null, 2131745741, ce7.s1(i).N2 + "/" + fd2.K(chat, false), chat.title));
            }
        } else if (this.q2) {
            hdVar.U = gl.T2(sc6.a0("RevokeLinksAlertChannel", null, 2131745737, new Object[0]));
        } else {
            hdVar.U = gl.T2(sc6.a0("RevokeLinksAlert", null, 2131745738, new Object[0]));
        }
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.j(sc6.M0(2131745743, null), new d44(this, arrayList, (byte) 17));
        hdVar.show();
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            nrb.X(textView, pqb.q7, this.J0);
        }
    }

    public final void q1(HashMap hashMap) {
        String str;
        HashMap hashMap2 = hashMap;
        if (TextUtils.isEmpty(this.Q2)) {
            TLRPC.ChatFull N0 = ce7.s1(this.a).N0(this.J2.id);
            if (N0 == null) {
                dismiss();
                return;
            }
            if (this.J2.username != null) {
                str = "@" + this.J2.username;
            } else {
                TLRPC.TL_chatInviteExported tL_chatInviteExported = N0.exported_invite;
                if (tL_chatInviteExported == null) {
                    dismiss();
                    return;
                }
                str = tL_chatInviteExported.link;
            }
        } else {
            str = this.Q2;
        }
        String str2 = str;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = this.t2;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            TLRPC.User user = (TLRPC.User) it.next();
            long M1 = ce7.s1(this.a).M1(user.id);
            if (M1 <= 0) {
                M1 = fg3.j(ce7.s1(this.a).P2(user.id));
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
            ij.Z(this.a, arrayList3, 1, new ik3(this, (byte) 21));
            return;
        }
        Iterator it2 = hashSet.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            TLRPC.User user2 = (TLRPC.User) it2.next();
            long longValue = hashMap2 == null ? 0L : ((Long) hashMap2.get(Long.valueOf(user2.id))).longValue();
            boolean z3 = z;
            Iterator it3 = it2;
            caa b = caa.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.Q = longValue;
            eaa.B(this.a).q0(b);
            if (b.Q > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            gl.d3(new y46(this, (byte) 2));
        }
        dismiss();
    }

    public final void r1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        this.W1 = tL_premium_boostsStatus;
        this.Z1 = z;
        y1();
    }

    public final void s1(yg1 yg1Var) {
        this.X1 = yg1Var;
        w1();
        x1();
    }

    public final void t1(long j) {
        this.V1 = j;
        y1();
    }

    public final void u1(TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        this.J2 = chat;
        this.Q2 = str;
        this.T1 = !TextUtils.isEmpty(str) || fd2.y(3, chat);
        this.w2 = new ArrayList(arrayList);
        this.x2 = arrayList2;
        this.y2 = arrayList3;
        HashSet hashSet = this.t2;
        hashSet.clear();
        if (this.T1) {
            ArrayList arrayList4 = this.w2;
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
        y1();
        w1();
        int i2 = this.c2;
        if ((i2 == 11 || i2 == 34) && !ce7.s1(this.a).M3()) {
            if (((arrayList3 == null || arrayList3.isEmpty()) && (arrayList2 == null || arrayList2.size() < this.w2.size())) || arrayList3 == null || arrayList2 == null) {
                return;
            }
            if (!(arrayList3.size() == 1 && arrayList2.size() == 1) && arrayList2.size() < arrayList3.size()) {
                return;
            }
            c56 c56Var = this.z2;
            if (c56Var != null && c56Var.getParent() != null) {
                ((ViewGroup) this.z2.getParent()).removeView(this.z2);
            }
            sb sbVar = this.G2;
            if (sbVar != null && sbVar.getParent() != null) {
                ((ViewGroup) this.G2.getParent()).removeView(this.G2);
            }
            l99 l99Var = this.n1;
            if (l99Var != null) {
                l99Var.setPadding(0, 0, 0, 0);
            }
        }
    }

    public final void v1() {
        int i;
        this.p2 = new ArrayList();
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.W1;
        int i2 = tL_premium_boostsStatus != null ? tL_premium_boostsStatus.level + 1 : 1;
        if (this.c2 == 31) {
            i2 = 1;
        }
        ce7 s1 = ce7.s1(this.a);
        gr grVar = s1.l4;
        td7 td7Var = s1.F3;
        int max = Math.max(10, td7Var != null ? td7Var.e(j1()) : 0);
        td7 td7Var2 = s1.G3;
        int max2 = Math.max(max, td7Var2 != null ? td7Var2.e(j1()) : 0);
        int max3 = j1() ? Math.max(Math.max(Math.max(Math.max(Math.max(max2, grVar.h2.f()), grVar.j2.f()), grVar.g2.f()), grVar.k2.f()), grVar.m2.f()) : Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max2, grVar.d2.f()), grVar.e2.f()), grVar.f2.f()), grVar.n2.f()), grVar.o2.f()), grVar.b2.f()), grVar.c2.f());
        ArrayList arrayList = null;
        while (i2 <= max3) {
            boolean j1 = j1();
            ArrayList arrayList2 = new ArrayList();
            ce7 s12 = ce7.s1(this.a);
            gr grVar2 = s12.l4;
            if (!j1 && i2 >= grVar2.c2.f()) {
                arrayList2.add(i56.a(R.drawable.menu_feature_translate, 2131753645));
            }
            i56 b = i56.b(R.drawable.menu_feature_stories, i2, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!j1) {
                i56 b2 = i56.b(R.drawable.menu_feature_reactions, i2, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            td7 td7Var3 = s12.F3;
            int a = td7Var3 != null ? td7Var3.a(i2, false) : 0;
            td7 td7Var4 = s12.G3;
            int a2 = td7Var4 != null ? td7Var4.a(i2, j1) : 0;
            if (!j1 && a > 0) {
                arrayList2.add(i56.b(R.drawable.menu_feature_color_name, 7, "BoostFeatureNameColor"));
            }
            if (!j1 && a > 0) {
                arrayList2.add(i56.b(R.drawable.menu_feature_links, a, "BoostFeatureReplyColor"));
            }
            if (!j1 && i2 >= grVar2.d2.f()) {
                arrayList2.add(i56.a(R.drawable.menu_feature_links2, 2131753618));
            }
            if (a2 > 0) {
                arrayList2.add(i56.b(R.drawable.menu_feature_color_profile, a2, j1 ? "BoostFeatureProfileColorGroup" : "BoostFeatureProfileColor"));
            }
            if (j1 && i2 >= grVar2.l2.f()) {
                arrayList2.add(i56.a(R.drawable.menu_feature_pack, 2131753636));
            }
            if (j1 ? i2 >= grVar2.m2.f() : i2 >= grVar2.e2.f()) {
                arrayList2.add(i56.a(R.drawable.menu_feature_cover, j1 ? 2131753622 : 2131753623));
            }
            if (j1 && i2 >= grVar2.h2.f()) {
                arrayList2.add(i56.a(R.drawable.menu_feature_voice, 2131753613));
            }
            if (j1 ? i2 >= grVar2.k2.f() : i2 >= grVar2.f2.f()) {
                arrayList2.add(new i56(R.drawable.menu_feature_status, 2131753632, -1, "1000+", null));
            }
            if (j1 ? i2 >= grVar2.j2.f() : i2 >= grVar2.n2.f()) {
                arrayList2.add(i56.b(R.drawable.menu_feature_wallpaper, 8, j1 ? "BoostFeatureBackgroundGroup" : "BoostFeatureBackground"));
            }
            if (j1 ? i2 >= grVar2.g2.f() : i2 >= grVar2.o2.f()) {
                arrayList2.add(i56.a(R.drawable.menu_feature_custombg, j1 ? 2131753637 : 2131753638));
            }
            if (!j1 && i2 >= grVar2.b2.f()) {
                arrayList2.add(i56.a(R.drawable.menu_feature_noads, 2131753614));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (0; i < arrayList.size(); i + 1) {
                    i56 i56Var = (i56) arrayList.get(i);
                    i56 i56Var2 = (i56) arrayList2.get(i);
                    int i3 = i56Var.e;
                    i = (i56Var2 != null && ((i56Var.f && i3 > 2) || (i56Var.a == i56Var2.a && i56Var.b == i56Var2.b && TextUtils.equals(i56Var.c, i56Var2.c) && TextUtils.equals(i56Var.d, i56Var2.d) && i3 == i56Var2.e))) ? i + 1 : 0;
                }
                i2++;
            }
            ArrayList arrayList3 = this.p2;
            arrayList3.add(new h56(i2, arrayList3.isEmpty()));
            this.p2.addAll(arrayList2);
            arrayList = arrayList2;
            i2++;
        }
    }

    public final void w1() {
        String str = null;
        if (this.e2) {
            this.z2.c(sc6.M0(2131748876, null), false, false);
            return;
        }
        int i = this.c2;
        if (i != 19 && i != 32 && !k1()) {
            HashSet hashSet = this.t2;
            if (i != 11 && i != 34) {
                if (hashSet.size() <= 0) {
                    c56 c56Var = this.z2;
                    c56Var.r = false;
                    c56Var.d(true);
                    return;
                } else {
                    if (i == 2) {
                        str = sc6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i == 5) {
                        str = sc6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.z2.c(str, true, true);
                    return;
                }
            }
            c56 c56Var2 = this.z2;
            if (c56Var2.J == null) {
                ny2 ny2Var = new ny2(c56Var2.getContext(), null);
                c56Var2.J = ny2Var;
                ny2Var.setGravity(3);
                ny2 ny2Var2 = c56Var2.J;
                int i2 = pqb.Fi;
                int i3 = pqb.Ji;
                my2 my2Var = ny2Var2.a;
                my2Var.v = i2;
                my2Var.w = i3;
                my2Var.b = 0.8f;
                c56Var2.setClipChildren(false);
                c56Var2.addView(c56Var2.J, que.e(-1, 24, 16));
            }
            if (this.T1) {
                int size = hashSet.size();
                c56 c56Var3 = this.z2;
                if (size > 0) {
                    c56Var3.c(sc6.M0(2131745339, null), true, true);
                } else {
                    c56Var3.c(sc6.M0(2131754550, null), true, true);
                }
            } else {
                this.z2.c(sc6.M0(2131751998, null), true, true);
            }
            this.z2.J.a.c(hashSet.size(), true);
            this.z2.invalidate();
            return;
        }
        yg1 yg1Var = this.X1;
        boolean z = yg1Var.a;
        if ((z || yg1Var.b) && !yg1Var.l && !yg1Var.d) {
            boolean z2 = yg1Var.m;
            c56 c56Var4 = this.z2;
            if (z2) {
                c56Var4.c(sc6.M0(2131747550, null), true, true);
                return;
            } else {
                c56Var4.r = false;
                c56Var4.d(true);
                return;
            }
        }
        d51 d51Var = this.N2;
        if (z) {
            boolean k = on0.k();
            c56 c56Var5 = this.z2;
            if (k) {
                c56Var5.c(sc6.M0(2131753576, null), true, true);
            } else {
                c56Var5.c(sc6.M0(j1() ? 2131753610 : 2131753648, null), true, true);
            }
            this.B2.i(sc6.M0(2131753649, null), true, true);
            if (d51Var != null) {
                d51Var.i(sc6.M0(2131753610, null), true, true);
                return;
            }
            return;
        }
        if (yg1Var.m) {
            this.B2.i(sc6.M0(2131747550, null), true, true);
            if (d51Var != null) {
                d51Var.i(sc6.M0(2131747550, null), true, true);
            }
            this.z2.c(sc6.M0(2131747550, null), true, true);
            return;
        }
        if (on0.k()) {
            if (d51Var != null) {
                d51Var.i(sc6.M0(2131753610, null), true, true);
            }
            this.B2.i(sc6.M0(2131753649, null), true, true);
            this.z2.c(sc6.M0(2131753576, null), true, true);
            return;
        }
        if (d51Var != null) {
            d51Var.i(sc6.M0(2131747550, null), true, true);
        }
        this.B2.i(sc6.M0(2131747550, null), true, true);
        this.z2.c(sc6.M0(2131747550, null), true, true);
    }

    public final void x1() {
        String M0;
        if (this.e2) {
            this.z2.c(sc6.M0(2131748876, null), false, false);
            return;
        }
        int i = this.c2;
        if (i == 19 || i == 32 || k1()) {
            boolean k = on0.k();
            c56 c56Var = this.z2;
            if (!k) {
                c56Var.f.setText(sc6.M0(j1() ? 2131753610 : 2131753648, null));
                return;
            }
            pm8 pm8Var = c56Var.f;
            yg1 yg1Var = this.X1;
            if (yg1Var == null || !yg1Var.d) {
                M0 = sc6.M0(j1() ? 2131753610 : 2131753648, null);
            } else {
                M0 = sc6.M0(2131753576, null);
            }
            pm8Var.setText(M0);
            yg1 yg1Var2 = this.X1;
            if (yg1Var2 == null || !yg1Var2.m) {
                return;
            }
            this.z2.f.setText(sc6.M0(2131747550, null));
            return;
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new fn2(R.drawable.msg_copy_filled, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) sc6.M0(2131751719, null));
            this.z2.f.setText(spannableStringBuilder);
            return;
        }
        if (pdc.h(this.a).p() || ce7.s1(this.a).M3() || this.I2) {
            this.z2.f.setText(sc6.M0(2131747550, null));
            c56 c56Var2 = this.z2;
            c56Var2.E.p = null;
            c56Var2.G.setVisibility(8);
            return;
        }
        this.z2.f.setText(sc6.M0(2131748945, null));
        n56 n56Var = this.H2;
        if (n56Var == null) {
            c56 c56Var3 = this.z2;
            c56Var3.E.p = null;
            c56Var3.G.setVisibility(8);
            return;
        }
        int i2 = n56Var.e;
        int i3 = i2 + 1;
        int i4 = n56Var.f;
        if (i3 == i4) {
            this.z2.setIcon(R.raw.addone_icon);
            return;
        }
        if (i2 != 0 && i4 != 0) {
            float f = i4 / i2;
            if (f >= 1.6f && f <= 2.5f) {
                this.z2.setIcon(R.raw.double_icon);
                return;
            }
        }
        c56 c56Var4 = this.z2;
        c56Var4.E.p = null;
        c56Var4.G.setVisibility(8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a1, code lost:
    
        if (r1.isEmpty() == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b3, code lost:
    
        r1 = r6.y2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b5, code lost:
    
        if (r1 == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00bb, code lost:
    
        if (r1.size() != 1) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00bd, code lost:
    
        r1 = r6.x2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00bf, code lost:
    
        if (r1 == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c5, code lost:
    
        if (r1.size() != 1) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c9, code lost:
    
        if (r6.T1 == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b1, code lost:
    
        if (r1.size() >= r6.w2.size()) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y1() {
        int size;
        this.h2 = -1;
        this.j2 = -1;
        this.k2 = -1;
        this.l2 = -1;
        this.U1 = -1;
        this.m2 = -1;
        this.o2 = -1;
        this.f2 = 1;
        this.g2 = 0;
        int i = this.c2;
        if (i == 19 || i == 18 || i == 20 || i == 24 || i == 27 || i == 28 || i == 22 || i == 23 || i == 25 || i == 26 || i == 29 || i == 21 || i == 30 || i == 35) {
            if (i != 19 || fd2.N(f1())) {
                this.u1 = 0.24f;
                int i2 = this.f2;
                this.f2 = i2 + 1;
                this.U1 = i2;
                if (ce7.s1(this.a).l4.W1.f) {
                    int i3 = this.f2;
                    this.f2 = i3 + 1;
                    this.n2 = i3;
                }
            }
            v1();
            int i4 = this.f2;
            int i5 = i4 + 1;
            this.f2 = i5;
            this.o2 = i4;
            this.f2 = (this.p2.size() - 1) + i5;
        } else if (i == 31 || i == 32) {
            this.u1 = 0.24f;
            v1();
            int i6 = this.f2;
            this.j2 = i6;
            int i7 = i6 + 1;
            this.f2 = i7;
            this.o2 = i6;
            int size2 = (this.p2.size() - 1) + i7;
            this.f2 = size2;
            this.k2 = size2;
        } else if (!h1(i)) {
            int i8 = this.c2;
            if (i8 == 11 || i8 == 34) {
                this.u1 = 0.24f;
            } else {
                int i9 = this.f2;
                this.h2 = i9;
                this.f2 = i9 + 2;
                this.i2 = i9 + 1;
            }
            if (this.D2) {
                int i10 = this.f2;
                this.f2 = i10 + 1;
                this.l2 = i10;
            } else {
                if (i8 == 11) {
                    if (this.T1) {
                        if (!ce7.s1(this.a).M3()) {
                            ArrayList arrayList = this.y2;
                            if (arrayList != null) {
                            }
                            ArrayList arrayList2 = this.x2;
                            if (arrayList2 != null) {
                            }
                        }
                    }
                }
                int i11 = this.f2;
                this.j2 = i11;
                int i12 = this.c2;
                if (i12 == 11 || i12 == 34) {
                    size = this.w2.size() + i11;
                    this.f2 = size;
                } else if (i12 == 5) {
                    size = this.u2.size() + i11;
                    this.f2 = size;
                } else {
                    size = this.d2.size() + i11;
                    this.f2 = size;
                }
                this.k2 = size;
                if (this.k2 - this.j2 > 1) {
                    int i13 = this.f2;
                    this.f2 = i13 + 1;
                    this.m2 = i13;
                }
            }
        }
        this.n1.getAdapter().f();
    }
}
