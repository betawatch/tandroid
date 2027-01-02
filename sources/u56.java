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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class u56 extends nz0 implements fq7 {
    public static final /* synthetic */ int Q2 = 0;
    public e61 A2;
    public Runnable B2;
    public boolean C2;
    public f79 D2;
    public final e E2;
    public wb F2;
    public t56 G2;
    public boolean H2;
    public jlb I2;
    public final gk4 J2;
    public Runnable K2;
    public int L2;
    public final e61 M2;
    public int N2;
    public int O2;
    public String P2;
    public int R1;
    public boolean S1;
    public int T1;
    public long U1;
    public usd V1;
    public ph1 W1;
    public s56 X1;
    public boolean Y1;
    public boolean Z1;
    public nb2 a2;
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
    public r56 r2;
    public final HashSet s2;
    public final ArrayList t2;
    public final ArrayList u2;
    public ArrayList v2;
    public ArrayList w2;
    public ArrayList x2;
    public k56 y2;
    public final TextView z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u56(int i, int i2, ave aveVar, Context context, e eVar) {
        super(context, eVar, false, c1(i), aveVar);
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
        E(eve.u0(eve.b5, this.K0));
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
            ConnectionsManager.getInstance(this.a).sendRequest(new u2e(), new f56(this, b));
        } else if (i == 5) {
            this.C2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new jwd(b2), new f56(this, b4));
        }
        s1();
        if (i == 32 || d1()) {
            gk4 gk4Var = new gk4(getContext());
            this.J2 = gk4Var;
            this.c.addView(gk4Var, f2i.c(-1.0f, -1));
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35 || i == 31) {
            ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            wb wbVar = this.F2;
            if (wbVar != null) {
                ((ViewGroup) wbVar.getParent()).removeView(this.F2);
            }
            this.m1.setPadding(0, 0, 0, 0);
            TextView textView = new TextView(context);
            this.z2 = textView;
            textView.setGravity(17);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine(true);
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(pm.o());
            textView.setText(this.y2.getTextView().getText());
            fwe.X(textView, eve.Bi, aveVar);
            textView.setOnClickListener(new e56(this, b));
            int M = pm.M(8.0f);
            int i3 = eve.xi;
            int u0 = eve.u0(i3, aveVar);
            int i4 = eve.X5;
            int p = im2.p(eve.u0(i4, aveVar), jq7.E1);
            km9 h0 = eve.h0(M, M, M, M, u0, p, p);
            bwe M2 = fwe.M(i3);
            bwe g = fwe.g(i4, jq7.E1);
            textView.setBackground(h0);
            fwe.j(textView, h0, M2, g, aveVar);
        }
        if (i == 32) {
            ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            e61 e61Var = new e61(aveVar, context, true);
            this.M2 = e61Var;
            e61Var.k();
            e61Var.i(md6.M0(2131753580, null), false, true);
            e61Var.setOnClickListener(new e56(this, b3));
            this.b.addView(e61Var, f2i.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new h56(this, (byte) 3));
        }
        if (i == 19 || i == 18) {
            this.b.post(new h56(this, (byte) 4));
        }
    }

    public static t56 b1(int i, int i2) {
        t56 t56Var = new t56();
        t56Var.a = 0;
        t56Var.d = null;
        t56Var.e = null;
        t56Var.f = null;
        t56Var.b = 0;
        t56Var.c = 0;
        if (i == 0) {
            t56Var.b = rd7.w1(i2).r4.v1.f();
            t56Var.c = rd7.w1(i2).r4.w1.f();
            t56Var.a = R.drawable.msg_limit_pin;
            t56Var.d = md6.a0("LimitReachedPinDialogs", null, 2131748590, Integer.valueOf(t56Var.b), Integer.valueOf(t56Var.c));
            t56Var.e = md6.a0("LimitReachedPinDialogsPremium", null, 2131748588, Integer.valueOf(t56Var.c));
            t56Var.f = md6.a0("LimitReachedPinDialogsLocked", null, 2131748589, Integer.valueOf(t56Var.b));
            return t56Var;
        }
        if (i == 33) {
            t56Var.b = rd7.w1(i2).r4.z2.f();
            t56Var.c = rd7.w1(i2).r4.A2.f();
            t56Var.a = R.drawable.msg_limit_pin;
            t56Var.d = md6.a0(null, null, 2131748587, Integer.valueOf(t56Var.b), Integer.valueOf(t56Var.c));
            t56Var.e = md6.a0(null, null, 2131748585, Integer.valueOf(t56Var.c));
            t56Var.f = md6.a0(null, null, 2131748586, Integer.valueOf(t56Var.b));
            return t56Var;
        }
        if (i == 2) {
            t56Var.b = rd7.w1(i2).r4.z3.f();
            t56Var.c = rd7.w1(i2).r4.x1.f();
            t56Var.a = R.drawable.msg_limit_links;
            t56Var.d = md6.a0("LimitReachedPublicLinks", null, 2131748583, Integer.valueOf(t56Var.b), Integer.valueOf(t56Var.c));
            t56Var.e = md6.a0("LimitReachedPublicLinksPremium", null, 2131748581, Integer.valueOf(t56Var.c));
            t56Var.f = md6.a0("LimitReachedPublicLinksLocked", null, 2131748582, Integer.valueOf(t56Var.b));
            return t56Var;
        }
        if (i == 12) {
            t56Var.b = rd7.w1(i2).r4.M1.f();
            t56Var.c = rd7.w1(i2).r4.L3.f();
            t56Var.a = R.drawable.msg_limit_links;
            t56Var.d = md6.a0("LimitReachedFolderLinks", null, 2131748596, Integer.valueOf(t56Var.b), Integer.valueOf(t56Var.c));
            t56Var.e = md6.a0("LimitReachedFolderLinksPremium", null, 2131748594, Integer.valueOf(t56Var.c));
            t56Var.f = md6.a0("LimitReachedFolderLinksLocked", null, 2131748595, Integer.valueOf(t56Var.b));
            return t56Var;
        }
        if (i == 13) {
            t56Var.b = rd7.w1(i2).r4.V1.f();
            t56Var.c = rd7.w1(i2).r4.M3.f();
            t56Var.a = R.drawable.msg_limit_folder;
            t56Var.d = md6.a0("LimitReachedSharedFolders", null, 2131748579, Integer.valueOf(t56Var.b), Integer.valueOf(t56Var.c));
            t56Var.e = md6.a0("LimitReachedSharedFoldersPremium", null, 2131748577, Integer.valueOf(t56Var.c));
            t56Var.f = md6.a0("LimitReachedSharedFoldersLocked", null, 2131748578, Integer.valueOf(t56Var.b));
            return t56Var;
        }
        if (i == 3) {
            t56Var.b = rd7.w1(i2).r4.r1.f();
            t56Var.c = rd7.w1(i2).r4.s1.f();
            t56Var.a = R.drawable.msg_limit_folder;
            t56Var.d = md6.a0("LimitReachedFolders", null, 2131748593, Integer.valueOf(t56Var.b), Integer.valueOf(t56Var.c));
            t56Var.e = md6.a0("LimitReachedFoldersPremium", null, 2131748591, Integer.valueOf(t56Var.c));
            t56Var.f = md6.a0("LimitReachedFoldersLocked", null, 2131748592, Integer.valueOf(t56Var.b));
            return t56Var;
        }
        if (i == 4) {
            t56Var.b = rd7.w1(i2).r4.t1.f();
            t56Var.c = rd7.w1(i2).r4.u1.f();
            t56Var.a = R.drawable.msg_limit_chats;
            t56Var.d = md6.a0("LimitReachedChatInFolders", null, 2131748611, Integer.valueOf(t56Var.b), Integer.valueOf(t56Var.c));
            t56Var.e = md6.a0("LimitReachedChatInFoldersPremium", null, 2131748609, Integer.valueOf(t56Var.c));
            t56Var.f = md6.a0("LimitReachedChatInFoldersLocked", null, 2131748610, Integer.valueOf(t56Var.b));
            return t56Var;
        }
        if (i == 5) {
            t56Var.b = rd7.w1(i2).r4.D3.f();
            t56Var.c = rd7.w1(i2).r4.E3.f();
            t56Var.a = R.drawable.msg_limit_groups;
            t56Var.d = md6.a0("LimitReachedCommunities", null, 2131748608, Integer.valueOf(t56Var.b), Integer.valueOf(t56Var.c));
            t56Var.e = md6.a0("LimitReachedCommunitiesPremium", null, 2131748606, Integer.valueOf(t56Var.c));
            t56Var.f = md6.a0("LimitReachedCommunitiesLocked", null, 2131748607, Integer.valueOf(t56Var.b));
            return t56Var;
        }
        if (i == 6) {
            t56Var.b = 100;
            t56Var.c = jq7.d3;
            t56Var.a = R.drawable.msg_limit_folder;
            t56Var.d = md6.a0("LimitReachedFileSize", null, 2131748599, "2 GB", "4 GB");
            t56Var.e = md6.a0("LimitReachedFileSizePremium", null, 2131748597, "4 GB");
            t56Var.f = md6.a0("LimitReachedFileSizeLocked", null, 2131748598, "2 GB");
            return t56Var;
        }
        if (i == 7) {
            t56Var.b = 3;
            t56Var.c = 4;
            t56Var.a = R.drawable.msg_limit_accounts;
            t56Var.d = md6.a0("LimitReachedAccounts", null, 2131748613, 3, Integer.valueOf(t56Var.c));
            t56Var.e = md6.a0("LimitReachedAccountsPremium", null, 2131748612, Integer.valueOf(t56Var.c));
            t56Var.f = md6.a0("LimitReachedAccountsPremium", null, 2131748612, Integer.valueOf(t56Var.b));
            return t56Var;
        }
        if (i == 11) {
            t56Var.b = 0;
            t56Var.c = 0;
            t56Var.a = R.drawable.msg_limit_links;
            t56Var.d = md6.a0("LimitReachedAccounts", null, 2131748613, 0, Integer.valueOf(t56Var.c));
            t56Var.e = "";
            t56Var.f = "";
            return t56Var;
        }
        if (i == 14) {
            t56Var.b = rd7.w1(i2).r4.N1.f();
            t56Var.c = rd7.w1(i2).r4.O1.f();
            t56Var.a = R.drawable.msg_limit_stories;
            t56Var.d = md6.H(',', "LimitReachedStoriesCount2First", t56Var.b) + "\n" + md6.H(',', "LimitReachedStoriesCount2Second", t56Var.c);
            t56Var.e = md6.H(',', "LimitReachedStoriesCount2Premium", t56Var.c);
            t56Var.f = md6.H(',', "LimitReachedStoriesCount2Premium", t56Var.b);
            return t56Var;
        }
        if (i == 15) {
            t56Var.b = rd7.w1(i2).r4.R1.f();
            t56Var.c = rd7.w1(i2).r4.S1.f();
            t56Var.a = R.drawable.msg_limit_stories;
            t56Var.d = md6.a0("LimitReachedStoriesWeekly", null, 2131748565, Integer.valueOf(t56Var.b), Integer.valueOf(t56Var.c));
            t56Var.e = md6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748564, Integer.valueOf(t56Var.c));
            t56Var.f = md6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748564, Integer.valueOf(t56Var.b));
            return t56Var;
        }
        if (i == 16) {
            t56Var.b = rd7.w1(i2).r4.T1.f();
            t56Var.c = rd7.w1(i2).r4.U1.f();
            t56Var.a = R.drawable.msg_limit_stories;
            t56Var.d = md6.a0("LimitReachedStoriesMonthly", null, 2131748567, Integer.valueOf(t56Var.b), Integer.valueOf(t56Var.c));
            t56Var.e = md6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748566, Integer.valueOf(t56Var.c));
            t56Var.f = md6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748566, Integer.valueOf(t56Var.b));
            return t56Var;
        }
        if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return t56Var;
        }
        t56Var.b = rd7.w1(i2).r4.T1.f();
        t56Var.c = rd7.w1(i2).r4.U1.f();
        t56Var.a = R.drawable.filled_limit_boost;
        t56Var.d = md6.a0("LimitReachedStoriesMonthly", null, 2131748567, Integer.valueOf(t56Var.b), Integer.valueOf(t56Var.c));
        t56Var.e = md6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748566, Integer.valueOf(t56Var.c));
        t56Var.f = md6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748566, Integer.valueOf(t56Var.b));
        return t56Var;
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

    public static void j1(e eVar, usd usdVar, ph1 ph1Var, long j, boolean z) {
        if (usdVar == null || ph1Var == null || eVar.getContext() == null) {
            return;
        }
        u56 u56Var = new u56(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
        u56Var.n1(ph1Var);
        u56Var.m1(usdVar, true);
        u56Var.o1(j);
        if (z) {
            eVar.showDialog(u56Var);
        } else {
            u56Var.show();
        }
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        return new xc(this, (byte) 14);
    }

    @Override // nz0
    public final CharSequence F0() {
        int i = this.b2;
        if (i == 11) {
            return md6.M0(2131752332, null);
        }
        if (i == 34) {
            return md6.M0(2131752565, null);
        }
        if (i == 35) {
            return md6.M0(2131743225, null);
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
                return md6.M0(2131743225, null);
            case 19:
            case jq7.S /* 30 */:
                return md6.M0(e1() ? 2131753580 : 2131753618, null);
            case 31:
                return md6.M0(2131753555, null);
            case 32:
                return md6.M0(2131753580, null);
            default:
                return md6.M0(2131748614, null);
        }
    }

    @Override // nz0
    public final void L0(gla glaVar) {
        int i;
        Context context = glaVar.getContext();
        e61 e61Var = new e61(this.K0, context, true);
        this.A2 = e61Var;
        e61Var.setFlickeringLoading(true);
        this.A2.i(md6.M0(2131753619, null), false, true);
        byte b = 2;
        this.A2.setOnClickListener(new e56(this, b));
        k56 k56Var = new k56(this, context, this.K0);
        this.y2 = k56Var;
        bai.b(k56Var, 0.02f, 1.2f);
        if (!this.r1 && (i = this.b2) != 18 && i != 20 && i != 24 && i != 25 && i != 26 && i != 29) {
            byte b2 = 22;
            if (i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                wb wbVar = new wb(b2, context, this);
                this.F2 = wbVar;
                fwe.h(eve.b5, this.K0, wbVar);
                glaVar.addView(this.F2, f2i.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        }
        k56 k56Var2 = this.y2;
        float f = (this.v0 / pm.p) + 16.0f;
        glaVar.addView(k56Var2, f2i.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = pm.M(72.0f);
        a89 a89Var = this.m1;
        a89Var.setPadding(0, 0, 0, M);
        a89Var.setClipToPadding(false);
        a89Var.setClipChildren(false);
        a89Var.setOnItemClickListener(new ah4(this, (byte) 11));
        a89Var.setOnItemLongClickListener(new i56(this, b));
        this.y2.y.setOnClickListener(new iv5(this, context, (byte) 5));
        this.y2.r.setOnClickListener(new e56(this, (byte) 3));
        this.D2 = new f79(a89Var, true);
    }

    public final void U0(final tb6 tb6Var, boolean z) {
        if (!tb6Var.a() || z) {
            final byte b = 1;
            tb6Var.setLoading(true);
            rd7.w1(this.a).I0();
            long j = this.U1;
            int i = this.W1.g;
            final byte b2 = 0;
            cp0.a(-j, Arrays.asList(Integer.valueOf(i)), new xjf(this) { // from class: j56
                public final /* synthetic */ u56 b;

                {
                    this.b = this;
                }

                @Override // xjf
                public final void a(Object obj) {
                    byte b3 = b2;
                    tb6 tb6Var2 = tb6Var;
                    u56 u56Var = this.b;
                    switch (b3) {
                        case 0:
                            rd7.w1(u56Var.a).I0().B(u56Var.U1, new ec7(u56Var, tb6Var2, (vsd) obj, (byte) 27));
                            break;
                        default:
                            bvb bvbVar = (bvb) obj;
                            if (bvbVar.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.A(bvbVar.text).intValue();
                                if (intValue <= 5) {
                                    pm.i3(new y06(u56Var, tb6Var2, (byte) 12), intValue * 1000);
                                    break;
                                } else {
                                    q3h.g(intValue);
                                }
                            }
                            tb6Var2.setLoading(false);
                            break;
                    }
                }
            }, new xjf(this) { // from class: j56
                public final /* synthetic */ u56 b;

                {
                    this.b = this;
                }

                @Override // xjf
                public final void a(Object obj) {
                    byte b3 = b;
                    tb6 tb6Var2 = tb6Var;
                    u56 u56Var = this.b;
                    switch (b3) {
                        case 0:
                            rd7.w1(u56Var.a).I0().B(u56Var.U1, new ec7(u56Var, tb6Var2, (vsd) obj, (byte) 27));
                            break;
                        default:
                            bvb bvbVar = (bvb) obj;
                            if (bvbVar.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.A(bvbVar.text).intValue();
                                if (intValue <= 5) {
                                    pm.i3(new y06(u56Var, tb6Var2, (byte) 12), intValue * 1000);
                                    break;
                                } else {
                                    q3h.g(intValue);
                                }
                            }
                            tb6Var2.setLoading(false);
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
        e61 e61Var = this.M2;
        if (e61Var == null || !e61Var.isAttachedToWindow()) {
            U0(this.y2, false);
        } else {
            U0(e61Var, false);
        }
    }

    public int W0() {
        return 0;
    }

    public final String X0() {
        usd usdVar = this.V1;
        if (usdVar != null && !TextUtils.isEmpty(usdVar.boost_url)) {
            return this.V1.boost_url;
        }
        int i = this.a;
        long j = this.U1;
        rd7 w1 = rd7.w1(i);
        long j2 = -j;
        jlb O0 = w1.O0(Long.valueOf(j2));
        if (TextUtils.isEmpty(lc2.K(false, O0))) {
            return tm6.o(j2, "https://t.me/boost/?c=");
        }
        return "https://t.me/boost/" + lc2.K(false, O0);
    }

    public final String Y0(boolean z) {
        String str;
        int i;
        if (this.b2 == 32) {
            jlb a1 = a1();
            nlb P0 = rd7.w1(this.a).P0(-this.U1);
            return md6.G(Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0), "BoostingRemoveRestrictionsSubtitle", a1 == null ? "" : a1.title);
        }
        jlb O0 = rd7.w1(this.a).O0(Long.valueOf(-this.U1));
        if (O0 == null) {
            str = md6.M0(e1() ? 2131754872 : 2131754900, null);
        } else {
            str = O0.title;
        }
        usd usdVar = this.V1;
        boolean z2 = usdVar.boosts == usdVar.current_level_boosts;
        if (f1() && this.V1.next_level_boosts != 0 && z) {
            i = e1() ? 2131749062 : 2131752283;
            usd usdVar2 = this.V1;
            int i2 = usdVar2.next_level_boosts - usdVar2.boosts;
            return md6.a0(null, null, i, str, md6.G(i2, "MoreBoosts", Integer.valueOf(i2)));
        }
        if (z2 && this.W1.d) {
            if (this.V1.level == 1) {
                return md6.a0(null, null, e1() ? 2131749135 : 2131752386, new Object[0]);
            }
            return md6.a0(null, null, e1() ? 2131749134 : 2131752385, Integer.valueOf(this.V1.level), md6.G(this.V1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.W1.d;
        usd usdVar3 = this.V1;
        if (z3) {
            if (usdVar3.level == 0) {
                i = e1() ? 2131749062 : 2131752283;
                usd usdVar4 = this.V1;
                int i3 = usdVar4.next_level_boosts - usdVar4.boosts;
                return md6.a0(null, null, i, str, md6.G(i3, "MoreBoosts", Integer.valueOf(i3)));
            }
            if (usdVar3.next_level_boosts == 0) {
                return md6.a0(null, null, e1() ? 2131749134 : 2131752385, Integer.valueOf(this.V1.level), md6.G(this.V1.level + 1, "BoostStories", new Object[0]));
            }
            i = e1() ? 2131749062 : 2131752283;
            usd usdVar5 = this.V1;
            int i4 = usdVar5.next_level_boosts - usdVar5.boosts;
            return md6.a0(null, null, i, str, md6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        if (usdVar3.level == 0) {
            i = e1() ? 2131749062 : 2131752283;
            usd usdVar6 = this.V1;
            int i5 = usdVar6.next_level_boosts - usdVar6.boosts;
            return md6.a0(null, null, i, str, md6.G(i5, "MoreBoosts", Integer.valueOf(i5)));
        }
        if (usdVar3.next_level_boosts == 0) {
            return md6.a0(null, null, e1() ? 2131749134 : 2131752385, Integer.valueOf(this.V1.level), md6.G(this.V1.level + 1, "BoostStories", new Object[0]));
        }
        i = e1() ? 2131749062 : 2131752283;
        usd usdVar7 = this.V1;
        int i6 = usdVar7.next_level_boosts - usdVar7.boosts;
        return md6.a0(null, null, i, str, md6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
    }

    public final String Z0() {
        usd usdVar = this.V1;
        if (usdVar.next_level_boosts == 0) {
            return md6.a0("BoostsMaxLevelReached", null, 2131753113, new Object[0]);
        }
        if (usdVar.level > 0 && !this.W1.d) {
            return md6.M0(e1() ? 2131753580 : 2131753618, null);
        }
        boolean z = this.Y1;
        int i = this.b2;
        if (!z) {
            if (i == 32) {
                return md6.M0(e1() ? 2131753580 : 2131753618, null);
            }
            if (this.W1.d) {
                return md6.M0(e1() ? 2131742086 : 2131742088, null);
            }
            return md6.M0(e1() ? 2131753482 : 2131753483, null);
        }
        if (i == 32) {
            return md6.M0(e1() ? 2131753580 : 2131753618, null);
        }
        jlb O0 = rd7.w1(this.a).O0(Long.valueOf(-this.U1));
        if (this.W1.d) {
            return md6.a0("YouBoostedChannel2", null, 2131742087, O0.title);
        }
        return md6.M0(e1() ? 2131753580 : 2131753618, null);
    }

    public final jlb a1() {
        return rd7.w1(this.a).O0(Long.valueOf(-this.U1));
    }

    public final boolean d1() {
        int i = this.b2;
        return i == 19 || i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 27 || i == 28 || i == 23 || i == 30 || i == 35;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nlb P0;
        if (i != jq7.Y2) {
            if (i != jq7.X2) {
                if (i == jq7.W2) {
                    dismiss();
                    return;
                }
                return;
            }
            vsd vsdVar = (vsd) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            usd usdVar = (usd) objArr[3];
            if (usdVar == null || this.W1 == null) {
                return;
            }
            this.V1.boosts += intValue;
            if (this.b2 == 32 && (P0 = rd7.w1(this.a).P0(-this.U1)) != null) {
                P0.boosts_applied += intValue;
            }
            g1();
            m1(usdVar, this.Y1);
            ph1 ph1Var = this.W1;
            ph1Var.m = this.V1.next_level_boosts <= 0;
            ph1Var.l = true;
            ph1Var.a(vsdVar);
            if (i1()) {
                w31 Q = new d41(this.c, this.K0).Q(R.raw.ic_boosts_replace, 30, md6.G(intValue, "BoostingReassignedFromPlural", md6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                Q.j = 4000;
                Q.k(true);
                return;
            }
            return;
        }
        jlb jlbVar = (jlb) objArr[0];
        boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
        e eVar = this.q1;
        e lastFragment = eVar.getParentLayout().getLastFragment();
        if (lastFragment instanceof m82) {
            List fragmentStack = eVar.getParentLayout().getFragmentStack();
            e eVar2 = fragmentStack.size() >= 2 ? (e) op1.n(2, fragmentStack) : null;
            e eVar3 = fragmentStack.size() >= 3 ? (e) op1.n(3, fragmentStack) : null;
            r6 = fragmentStack.size() >= 4 ? (e) op1.n(4, fragmentStack) : null;
            if (eVar2 instanceof b92) {
                ((ActionBarLayout) eVar.getParentLayout()).c0(eVar2, false);
            }
            dismiss();
            if (!booleanValue) {
                lastFragment.finishFragment();
                q3h.f(eVar3, jlbVar, false);
                return;
            } else {
                if (eVar3 instanceof ProfileActivity) {
                    ((ActionBarLayout) eVar.getParentLayout()).c0(eVar3, false);
                }
                lastFragment.finishFragment();
                q3h.f(r6, jlbVar, true);
                return;
            }
        }
        if ((lastFragment instanceof ku1) && booleanValue) {
            q3h.f(lastFragment, jlbVar, true);
            return;
        }
        if ((lastFragment instanceof mi1) && booleanValue) {
            List fragmentStack2 = eVar.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                e eVar4 = (e) fragmentStack2.get(size);
                if ((eVar4 instanceof ku1) || (eVar4 instanceof dk3)) {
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
                q3h.f(r6, jlbVar, true);
                return;
            }
            return;
        }
        e9b e9bVar = e9b.K2;
        if (!booleanValue) {
            if (e9bVar == null || !e9bVar.d) {
                dismiss();
                q3h.f(LaunchActivity.R(), jlbVar, false);
                return;
            }
            ku1 ra = ku1.ra(-jlbVar.id);
            LaunchActivity.R().presentFragment(ra, false, false);
            e9b.w();
            dismiss();
            q3h.f(ra, jlbVar, false);
            return;
        }
        if (e9bVar != null && e9bVar.d) {
            ku1 ra2 = ku1.ra(-jlbVar.id);
            LaunchActivity.R().presentFragment(ra2, false, false);
            e9b.w();
            dismiss();
            q3h.f(ra2, jlbVar, true);
            return;
        }
        List fragmentStack3 = eVar.getParentLayout().getFragmentStack();
        r6 = fragmentStack3.size() >= 2 ? (e) op1.n(2, fragmentStack3) : null;
        eVar.finishFragment();
        dismiss();
        if (r6 instanceof ku1) {
            q3h.f(r6, jlbVar, true);
        }
    }

    public final boolean e1() {
        return !lc2.V(rd7.w1(this.a).O0(Long.valueOf(-this.U1)));
    }

    public final boolean f1() {
        return d1() && lc2.N(a1());
    }

    public final void g1() {
        r56 r56Var = this.r2;
        usd usdVar = this.V1;
        int i = usdVar.boosts;
        int i2 = usdVar.next_level_boosts - usdVar.current_level_boosts;
        r56Var.b++;
        r56Var.a = s3i.a((i - r2) / i2, 0.0f, 1.0f);
        r56Var.d0 = true;
        r56Var.e0 = r56Var.n;
        r56Var.j(i, true);
        r56Var.M.requestLayout();
        r56Var.requestLayout();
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
        jq7 f6 = jq7.f(this.a);
        usd usdVar = this.V1;
        ph1 ph1Var = this.W1;
        ph1Var.getClass();
        ph1 ph1Var2 = new ph1();
        ph1Var2.a = ph1Var.a;
        ph1Var2.b = ph1Var.b;
        ph1Var2.c = ph1Var.c;
        ph1Var2.d = ph1Var.d;
        ph1Var2.e = ph1Var.e;
        ph1Var2.g = ph1Var.g;
        ph1Var2.h = ph1Var.h;
        ph1Var2.i = ph1Var.i;
        ph1Var2.j = ph1Var.j;
        ph1Var2.k = ph1Var.k;
        ph1Var2.m = ph1Var.m;
        byte b = 2;
        f6.m(jq7.v3, usdVar, ph1Var2, Long.valueOf(this.U1));
        e61 e61Var = this.M2;
        if (e61Var != null) {
            nlb P0 = rd7.w1(this.a).P0(-this.U1);
            int max = Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0);
            if (max == 0) {
                jq7.f(this.a).m(jq7.u3, new Object[0]);
                dismiss();
                return false;
            }
            e61Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new j7(b));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.X1, transitionSet);
        s56 s56Var = this.X1;
        do0 do0Var = s56Var.c;
        int indexOfChild = s56Var.indexOfChild(s56Var.b);
        u56 u56Var = s56Var.e;
        if (u56Var.Y1) {
            int indexOfChild2 = s56Var.indexOfChild(s56Var.d);
            s56Var.removeView(s56Var.d);
            s56Var.d.removeView(s56Var.a);
            s56Var.d.removeView(do0Var);
            LinearLayout linearLayout = new LinearLayout(s56Var.getContext());
            s56Var.d = linearLayout;
            linearLayout.setOrientation(0);
            s56Var.d.setWeightSum(1.0f);
            s56Var.d.addView(s56Var.a, f2i.p(-2, -2, 1.0f, 0));
            s56Var.d.addView(do0Var, f2i.t(-2, -2, 48, 0, 2, 0, 0));
            s56Var.addView(s56Var.d, indexOfChild2, f2i.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = s56Var.indexOfChild(s56Var.a);
            s56Var.removeView(s56Var.a);
            TextView textView = new TextView(s56Var.getContext());
            s56Var.a = textView;
            textView.setTypeface(pm.o());
            s56Var.a.setTextSize(1, 20.0f);
            fwe.X(s56Var.a, eve.A6, u56Var.K0);
            s56Var.a.setGravity(17);
            s56Var.addView(s56Var.a, indexOfChild3, f2i.t(-2, -2, 1, 0, 22, 0, 0));
        }
        s56Var.removeView(s56Var.b);
        TextView textView2 = new TextView(s56Var.getContext());
        s56Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = s56Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), s56Var.b.getLineSpacingMultiplier() * 1.1f);
        s56Var.b.setGravity(1);
        fwe.X(s56Var.b, eve.A6, u56Var.K0);
        s56Var.addView(s56Var.b, indexOfChild, f2i.t(-2, -2, 1, 24, -2, 24, 17));
        this.X1.a.setText(Z0());
        TextView textView4 = this.X1.b;
        us usVar = rd7.w1(this.a).r4;
        boolean e1 = e1();
        int i6 = this.b2;
        String str = null;
        if (i6 == 20) {
            str = md6.a0(null, null, e1 ? 2131749060 : 2131752280, Integer.valueOf(W0()));
        } else if (i6 == 24) {
            str = md6.a0(null, null, e1 ? 2131749056 : 2131752277, Integer.valueOf(W0()));
        } else if (i6 == 29) {
            str = md6.a0(null, null, 2131749059, Integer.valueOf(usVar.v2.f()));
        } else if (i6 == 30) {
            str = md6.a0(null, null, 2131752274, Integer.valueOf(usVar.l2.f()));
        } else if (i6 == 35) {
            str = md6.a0(null, null, 2131752281, Integer.valueOf(usVar.m2.f()));
        } else if (i6 == 25) {
            if (e1) {
                f5 = usVar.u2.f();
                i5 = 2131749057;
            } else {
                f5 = usVar.p2.f();
                i5 = 2131752278;
            }
            str = md6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i6 == 26) {
            if (e1) {
                f4 = usVar.u2.f();
                i4 = 2131749052;
            } else {
                f4 = usVar.p2.f();
                i4 = 2131752272;
            }
            str = md6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i6 == 27) {
            str = md6.a0(null, null, e1 ? 2131749054 : 2131752275, Integer.valueOf(usVar.n2.f()));
        } else if (i6 == 28) {
            if (e1) {
                f3 = usVar.w2.f();
                i3 = 2131749055;
            } else {
                f3 = usVar.o2.f();
                i3 = 2131752276;
            }
            str = md6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i6 == 22) {
            if (e1) {
                f2 = usVar.t2.f();
                i2 = 2131749053;
            } else {
                f2 = usVar.x2.f();
                i2 = 2131752273;
            }
            str = md6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i6 == 23) {
            if (e1) {
                f = usVar.q2.f();
                i = 2131749058;
            } else {
                f = usVar.y2.f();
                i = 2131752279;
            }
            str = md6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = Y0(false);
        }
        textView4.setText(pm.X2(str));
        r1();
        gk4 gk4Var = this.J2;
        gk4Var.c(false);
        try {
            gk4Var.performHapticFeedback(3);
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
        String G = md6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = G;
        if (arrayList.size() == 1) {
            jlb jlbVar = (jlb) arrayList.get(0);
            boolean z = this.p2;
            int i = this.a;
            if (z) {
                bfVar.X = pm.X2(md6.a0("RevokeLinkAlertChannel", null, 2131745549, rd7.w1(i).S2 + "/" + lc2.K(false, jlbVar), jlbVar.title));
            } else {
                bfVar.X = pm.X2(md6.a0("RevokeLinkAlert", null, 2131745550, rd7.w1(i).S2 + "/" + lc2.K(false, jlbVar), jlbVar.title));
            }
        } else if (this.p2) {
            bfVar.X = pm.X2(md6.a0("RevokeLinksAlertChannel", null, 2131745546, new Object[0]));
        } else {
            bfVar.X = pm.X2(md6.a0("RevokeLinksAlert", null, 2131745547, new Object[0]));
        }
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        alertDialog$Builder.j(md6.M0(2131745552, null), new ju3(this, arrayList, (byte) 21));
        bfVar.show();
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            fwe.X(textView, eve.k7, this.K0);
        }
    }

    public final void l1(HashMap hashMap) {
        String str;
        HashMap hashMap2 = hashMap;
        if (TextUtils.isEmpty(this.P2)) {
            nlb P0 = rd7.w1(this.a).P0(this.I2.id);
            if (P0 == null) {
                dismiss();
                return;
            }
            if (this.I2.username != null) {
                str = "@" + this.I2.username;
            } else {
                cvb cvbVar = P0.exported_invite;
                if (cvbVar == null) {
                    dismiss();
                    return;
                }
                str = cvbVar.link;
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
            w8d w8dVar = (w8d) it.next();
            long Q1 = rd7.w1(this.a).Q1(w8dVar.id);
            if (Q1 <= 0) {
                Q1 = pth.j(rd7.w1(this.a).R2(w8dVar.id));
            }
            (Q1 >= 0 ? arrayList : arrayList2).add(w8dVar);
        }
        int i = 0;
        boolean z = true;
        if (hashMap2 == null && !arrayList.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                arrayList3.add(Long.valueOf(((w8d) obj).id));
            }
            sk.Z(this.a, arrayList3, 1, new ik3(this, (byte) 23));
            return;
        }
        Iterator it2 = hashSet.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            w8d w8dVar2 = (w8d) it2.next();
            long longValue = hashMap2 == null ? 0L : ((Long) hashMap2.get(Long.valueOf(w8dVar2.id))).longValue();
            boolean z3 = z;
            Iterator it3 = it2;
            s6a f = s6a.f(str2, w8dVar2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            f.S = longValue;
            u6a.B(this.a).q0(f);
            if (f.S > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            pm.h3(new h56(this, (byte) 2));
        }
        dismiss();
    }

    @Override // ny0
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 >= 0 || this.I0 != this.N2 || (u0 = eve.u0(eve.b5, this.K0)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.N2 = u0;
            u0(u0);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void m1(usd usdVar, boolean z) {
        this.V1 = usdVar;
        this.Y1 = z;
        t1();
    }

    public final void n1(ph1 ph1Var) {
        this.W1 = ph1Var;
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
        jq7.f(this.a).b(this, jq7.Y2);
        jq7.f(this.a).b(this, jq7.X2);
        jq7.f(this.a).b(this, jq7.W2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.a).n(this, jq7.Y2);
        jq7.f(this.a).n(this, jq7.X2);
        jq7.f(this.a).n(this, jq7.W2);
    }

    public final void p1(jlb jlbVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        this.I2 = jlbVar;
        this.P2 = str;
        this.S1 = !TextUtils.isEmpty(str) || lc2.y(3, jlbVar);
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
                w8d w8dVar = (w8d) obj;
                if (arrayList2 == null || !arrayList2.contains(Long.valueOf(w8dVar.id))) {
                    hashSet.add(w8dVar);
                }
            }
        }
        t1();
        r1();
        int i2 = this.b2;
        if ((i2 == 11 || i2 == 34) && !rd7.w1(this.a).R3()) {
            if (((arrayList3 == null || arrayList3.isEmpty()) && (arrayList2 == null || arrayList2.size() < this.v2.size())) || arrayList3 == null || arrayList2 == null) {
                return;
            }
            if (!(arrayList3.size() == 1 && arrayList2.size() == 1) && arrayList2.size() < arrayList3.size()) {
                return;
            }
            k56 k56Var = this.y2;
            if (k56Var != null && k56Var.getParent() != null) {
                ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            }
            wb wbVar = this.F2;
            if (wbVar != null && wbVar.getParent() != null) {
                ((ViewGroup) this.F2.getParent()).removeView(this.F2);
            }
            a89 a89Var = this.m1;
            if (a89Var != null) {
                a89Var.setPadding(0, 0, 0, 0);
            }
        }
    }

    public final void q1() {
        int i;
        this.o2 = new ArrayList();
        usd usdVar = this.V1;
        int i2 = usdVar != null ? usdVar.level + 1 : 1;
        if (this.b2 == 31) {
            i2 = 1;
        }
        rd7 w1 = rd7.w1(this.a);
        us usVar = w1.r4;
        vz0 vz0Var = w1.K3;
        int max = Math.max(10, vz0Var != null ? vz0Var.i(e1()) : 0);
        vz0 vz0Var2 = w1.L3;
        int max2 = Math.max(max, vz0Var2 != null ? vz0Var2.i(e1()) : 0);
        int max3 = e1() ? Math.max(Math.max(Math.max(Math.max(Math.max(max2, usVar.r2.f()), usVar.t2.f()), usVar.q2.f()), usVar.u2.f()), usVar.w2.f()) : Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max2, usVar.n2.f()), usVar.o2.f()), usVar.p2.f()), usVar.x2.f()), usVar.y2.f()), usVar.l2.f()), usVar.m2.f());
        ArrayList arrayList = null;
        while (i2 <= max3) {
            boolean e1 = e1();
            ArrayList arrayList2 = new ArrayList();
            rd7 w12 = rd7.w1(this.a);
            us usVar2 = w12.r4;
            if (!e1 && i2 >= usVar2.m2.f()) {
                arrayList2.add(o56.a(R.drawable.menu_feature_translate, 2131753615));
            }
            o56 b = o56.b(R.drawable.menu_feature_stories, i2, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!e1) {
                o56 b2 = o56.b(R.drawable.menu_feature_reactions, i2, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            vz0 vz0Var3 = w12.K3;
            int a = vz0Var3 != null ? vz0Var3.a(i2, false) : 0;
            vz0 vz0Var4 = w12.L3;
            int a2 = vz0Var4 != null ? vz0Var4.a(i2, e1) : 0;
            if (!e1 && a > 0) {
                arrayList2.add(o56.b(R.drawable.menu_feature_color_name, 7, "BoostFeatureNameColor"));
            }
            if (!e1 && a > 0) {
                arrayList2.add(o56.b(R.drawable.menu_feature_links, a, "BoostFeatureReplyColor"));
            }
            if (!e1 && i2 >= usVar2.n2.f()) {
                arrayList2.add(o56.a(R.drawable.menu_feature_links2, 2131753588));
            }
            if (a2 > 0) {
                arrayList2.add(o56.b(R.drawable.menu_feature_color_profile, a2, e1 ? "BoostFeatureProfileColorGroup" : "BoostFeatureProfileColor"));
            }
            if (e1 && i2 >= usVar2.v2.f()) {
                arrayList2.add(o56.a(R.drawable.menu_feature_pack, 2131753606));
            }
            if (e1 ? i2 >= usVar2.w2.f() : i2 >= usVar2.o2.f()) {
                arrayList2.add(o56.a(R.drawable.menu_feature_cover, e1 ? 2131753592 : 2131753593));
            }
            if (e1 && i2 >= usVar2.r2.f()) {
                arrayList2.add(o56.a(R.drawable.menu_feature_voice, 2131753583));
            }
            if (e1 ? i2 >= usVar2.u2.f() : i2 >= usVar2.p2.f()) {
                arrayList2.add(new o56(R.drawable.menu_feature_status, 2131753602, -1, "1000+", null));
            }
            if (e1 ? i2 >= usVar2.t2.f() : i2 >= usVar2.x2.f()) {
                arrayList2.add(o56.b(R.drawable.menu_feature_wallpaper, 8, e1 ? "BoostFeatureBackgroundGroup" : "BoostFeatureBackground"));
            }
            if (e1 ? i2 >= usVar2.q2.f() : i2 >= usVar2.y2.f()) {
                arrayList2.add(o56.a(R.drawable.menu_feature_custombg, e1 ? 2131753607 : 2131753608));
            }
            if (!e1 && i2 >= usVar2.l2.f()) {
                arrayList2.add(o56.a(R.drawable.menu_feature_noads, 2131753584));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (0; i < arrayList.size(); i + 1) {
                    o56 o56Var = (o56) arrayList.get(i);
                    o56 o56Var2 = (o56) arrayList2.get(i);
                    int i3 = o56Var.e;
                    i = (o56Var2 != null && ((o56Var.f && i3 > 2) || (o56Var.a == o56Var2.a && o56Var.b == o56Var2.b && TextUtils.equals(o56Var.c, o56Var2.c) && TextUtils.equals(o56Var.d, o56Var2.d) && i3 == o56Var2.e))) ? i + 1 : 0;
                }
                i2++;
            }
            ArrayList arrayList3 = this.o2;
            arrayList3.add(new n56(i2, arrayList3.isEmpty()));
            this.o2.addAll(arrayList2);
            arrayList = arrayList2;
            i2++;
        }
    }

    public final void r1() {
        String str = null;
        if (this.d2) {
            this.y2.c(md6.M0(2131748772, null), false, false);
            return;
        }
        int i = this.b2;
        if (i != 19 && i != 32 && !f1()) {
            HashSet hashSet = this.s2;
            if (i != 11 && i != 34) {
                if (hashSet.size() <= 0) {
                    k56 k56Var = this.y2;
                    k56Var.w = false;
                    k56Var.d(true);
                    return;
                } else {
                    if (i == 2) {
                        str = md6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i == 5) {
                        str = md6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.y2.c(str, true, true);
                    return;
                }
            }
            k56 k56Var2 = this.y2;
            if (k56Var2.O == null) {
                mx2 mx2Var = new mx2(k56Var2.getContext(), null);
                k56Var2.O = mx2Var;
                mx2Var.setGravity(3);
                mx2 mx2Var2 = k56Var2.O;
                int i2 = eve.xi;
                int i3 = eve.Bi;
                lx2 lx2Var = mx2Var2.a;
                lx2Var.u = i2;
                lx2Var.v = i3;
                lx2Var.b = 0.8f;
                k56Var2.setClipChildren(false);
                k56Var2.addView(k56Var2.O, f2i.e(-1, 24, 16));
            }
            if (this.S1) {
                int size = hashSet.size();
                k56 k56Var3 = this.y2;
                if (size > 0) {
                    k56Var3.c(md6.M0(2131745142, null), true, true);
                } else {
                    k56Var3.c(md6.M0(2131754550, null), true, true);
                }
            } else {
                this.y2.c(md6.M0(2131751964, null), true, true);
            }
            this.y2.O.a.c(hashSet.size(), true);
            this.y2.invalidate();
            return;
        }
        ph1 ph1Var = this.W1;
        boolean z = ph1Var.a;
        if ((z || ph1Var.b) && !ph1Var.l && !ph1Var.d) {
            boolean z2 = ph1Var.m;
            k56 k56Var4 = this.y2;
            if (z2) {
                k56Var4.c(md6.M0(2131747363, null), true, true);
                return;
            } else {
                k56Var4.w = false;
                k56Var4.d(true);
                return;
            }
        }
        e61 e61Var = this.M2;
        if (z) {
            boolean k = cp0.k();
            k56 k56Var5 = this.y2;
            if (k) {
                k56Var5.c(md6.M0(2131753546, null), true, true);
            } else {
                k56Var5.c(md6.M0(e1() ? 2131753580 : 2131753618, null), true, true);
            }
            this.A2.i(md6.M0(2131753619, null), true, true);
            if (e61Var != null) {
                e61Var.i(md6.M0(2131753580, null), true, true);
                return;
            }
            return;
        }
        if (ph1Var.m) {
            this.A2.i(md6.M0(2131747363, null), true, true);
            if (e61Var != null) {
                e61Var.i(md6.M0(2131747363, null), true, true);
            }
            this.y2.c(md6.M0(2131747363, null), true, true);
            return;
        }
        if (cp0.k()) {
            if (e61Var != null) {
                e61Var.i(md6.M0(2131753580, null), true, true);
            }
            this.A2.i(md6.M0(2131753619, null), true, true);
            this.y2.c(md6.M0(2131753546, null), true, true);
            return;
        }
        if (e61Var != null) {
            e61Var.i(md6.M0(2131747363, null), true, true);
        }
        this.A2.i(md6.M0(2131747363, null), true, true);
        this.y2.c(md6.M0(2131747363, null), true, true);
    }

    public final void s1() {
        String M0;
        if (this.d2) {
            this.y2.c(md6.M0(2131748772, null), false, false);
            return;
        }
        int i = this.b2;
        if (i == 19 || i == 32 || f1()) {
            boolean k = cp0.k();
            k56 k56Var = this.y2;
            if (!k) {
                k56Var.n.setText(md6.M0(e1() ? 2131753580 : 2131753618, null));
                return;
            }
            vm8 vm8Var = k56Var.n;
            ph1 ph1Var = this.W1;
            if (ph1Var == null || !ph1Var.d) {
                M0 = md6.M0(e1() ? 2131753580 : 2131753618, null);
            } else {
                M0 = md6.M0(2131753546, null);
            }
            vm8Var.setText(M0);
            ph1 ph1Var2 = this.W1;
            if (ph1Var2 == null || !ph1Var2.m) {
                return;
            }
            this.y2.n.setText(md6.M0(2131747363, null));
            return;
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new jm2(R.drawable.msg_copy_filled, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) md6.M0(2131751685, null));
            this.y2.n.setText(spannableStringBuilder);
            return;
        }
        if (yhf.h(this.a).p() || rd7.w1(this.a).R3() || this.H2) {
            this.y2.n.setText(md6.M0(2131747363, null));
            k56 k56Var2 = this.y2;
            k56Var2.J.p = null;
            k56Var2.L.setVisibility(8);
            return;
        }
        this.y2.n.setText(md6.M0(2131748841, null));
        t56 t56Var = this.G2;
        if (t56Var == null) {
            k56 k56Var3 = this.y2;
            k56Var3.J.p = null;
            k56Var3.L.setVisibility(8);
            return;
        }
        int i2 = t56Var.b;
        int i3 = i2 + 1;
        int i4 = t56Var.c;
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
        k56 k56Var4 = this.y2;
        k56Var4.J.p = null;
        k56Var4.L.setVisibility(8);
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
            if (i != 19 || lc2.N(a1())) {
                this.t1 = 0.24f;
                int i2 = this.e2;
                this.e2 = i2 + 1;
                this.T1 = i2;
                if (rd7.w1(this.a).r4.g2.f) {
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
                        if (!rd7.w1(this.a).R3()) {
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
