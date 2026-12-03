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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class k86 extends mz0 implements as7 {
    public static final /* synthetic */ int N2 = 0;
    public qb9 A2;
    public final e B2;
    public tb C2;
    public j86 D2;
    public boolean E2;
    public TLRPC.Chat F2;
    public final mm4 G2;
    public Runnable H2;
    public int I2;
    public final b61 J2;
    public int K2;
    public int L2;
    public String M2;
    public int O1;
    public boolean P1;
    public int Q1;
    public long R1;
    public TL_stories.TL_premium_boostsStatus S1;
    public yh1 T1;
    public i86 U1;
    public boolean V1;
    public boolean W1;
    public md2 X1;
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
    public h86 o2;
    public final HashSet p2;
    public final ArrayList q2;
    public final ArrayList r2;
    public ArrayList s2;
    public ArrayList t2;
    public ArrayList u2;
    public y76 v2;
    public final TextView w2;
    public b61 x2;
    public Runnable y2;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k86(int i, int i2, stb stbVar, Context context, e eVar) {
        super(context, eVar, false, b1(i), stbVar);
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
        H(wtb.v0(wtb.h5, this.H0));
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
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new t76(this, b));
        } else if (i == 5) {
            this.z2 = true;
            s1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new t76(this, b3));
        }
        r1();
        if (i == 32 || c1()) {
            mm4 mm4Var = new mm4(getContext());
            this.G2 = mm4Var;
            this.c.addView(mm4Var, sye.c(-1.0f, -1));
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35 || i == 31) {
            ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            tb tbVar = this.C2;
            if (tbVar != null) {
                ((ViewGroup) tbVar.getParent()).removeView(this.C2);
            }
            this.j1.setPadding(0, 0, 0, 0);
            TextView textView = new TextView(context);
            this.w2 = textView;
            textView.setGravity(17);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine(true);
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(pl.o());
            textView.setText(this.v2.getTextView().getText());
            uub.X(textView, wtb.Ji, stbVar);
            textView.setOnClickListener(new s76(this, b));
            int M = pl.M(8.0f);
            int i3 = wtb.Fi;
            int v0 = wtb.v0(i3, stbVar);
            int i4 = wtb.d6;
            int o = mo2.o(wtb.v0(i4, stbVar), es7.E1);
            fg0 i0 = wtb.i0(M, M, M, M, v0, o, o);
            qub M2 = uub.M(i3);
            qub g = uub.g(i4, es7.E1);
            textView.setBackground(i0);
            uub.j(textView, i0, M2, g, stbVar);
        }
        if (i == 32) {
            ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            b61 b61Var = new b61(stbVar, context, true);
            this.J2 = b61Var;
            b61Var.k();
            b61Var.i(qf6.M0(2131753610, null), false, true);
            b61Var.setOnClickListener(new s76(this, b2));
            this.b.addView(b61Var, sye.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new u76(this, (byte) 3));
        }
        if (i == 19 || i == 18) {
            this.b.post(new u76(this, (byte) 4));
        }
    }

    public static j86 a1(int i, int i2) {
        j86 j86Var = new j86();
        j86Var.a = 0;
        j86Var.b = null;
        j86Var.c = null;
        j86Var.d = null;
        j86Var.e = 0;
        j86Var.f = 0;
        if (i == 0) {
            j86Var.e = ah7.s1(i2).n4.n1.f();
            j86Var.f = ah7.s1(i2).n4.o1.f();
            j86Var.a = R.drawable.msg_limit_pin;
            j86Var.b = qf6.a0("LimitReachedPinDialogs", null, 2131748697, Integer.valueOf(j86Var.e), Integer.valueOf(j86Var.f));
            j86Var.c = qf6.a0("LimitReachedPinDialogsPremium", null, 2131748695, Integer.valueOf(j86Var.f));
            j86Var.d = qf6.a0("LimitReachedPinDialogsLocked", null, 2131748696, Integer.valueOf(j86Var.e));
            return j86Var;
        }
        if (i == 33) {
            j86Var.e = ah7.s1(i2).n4.r2.f();
            j86Var.f = ah7.s1(i2).n4.s2.f();
            j86Var.a = R.drawable.msg_limit_pin;
            j86Var.b = qf6.a0(null, null, 2131748694, Integer.valueOf(j86Var.e), Integer.valueOf(j86Var.f));
            j86Var.c = qf6.a0(null, null, 2131748692, Integer.valueOf(j86Var.f));
            j86Var.d = qf6.a0(null, null, 2131748693, Integer.valueOf(j86Var.e));
            return j86Var;
        }
        if (i == 2) {
            j86Var.e = ah7.s1(i2).n4.r3.f();
            j86Var.f = ah7.s1(i2).n4.p1.f();
            j86Var.a = R.drawable.msg_limit_links;
            j86Var.b = qf6.a0("LimitReachedPublicLinks", null, 2131748690, Integer.valueOf(j86Var.e), Integer.valueOf(j86Var.f));
            j86Var.c = qf6.a0("LimitReachedPublicLinksPremium", null, 2131748688, Integer.valueOf(j86Var.f));
            j86Var.d = qf6.a0("LimitReachedPublicLinksLocked", null, 2131748689, Integer.valueOf(j86Var.e));
            return j86Var;
        }
        if (i == 12) {
            j86Var.e = ah7.s1(i2).n4.E1.f();
            j86Var.f = ah7.s1(i2).n4.D3.f();
            j86Var.a = R.drawable.msg_limit_links;
            j86Var.b = qf6.a0("LimitReachedFolderLinks", null, 2131748703, Integer.valueOf(j86Var.e), Integer.valueOf(j86Var.f));
            j86Var.c = qf6.a0("LimitReachedFolderLinksPremium", null, 2131748701, Integer.valueOf(j86Var.f));
            j86Var.d = qf6.a0("LimitReachedFolderLinksLocked", null, 2131748702, Integer.valueOf(j86Var.e));
            return j86Var;
        }
        if (i == 13) {
            j86Var.e = ah7.s1(i2).n4.N1.f();
            j86Var.f = ah7.s1(i2).n4.E3.f();
            j86Var.a = R.drawable.msg_limit_folder;
            j86Var.b = qf6.a0("LimitReachedSharedFolders", null, 2131748686, Integer.valueOf(j86Var.e), Integer.valueOf(j86Var.f));
            j86Var.c = qf6.a0("LimitReachedSharedFoldersPremium", null, 2131748684, Integer.valueOf(j86Var.f));
            j86Var.d = qf6.a0("LimitReachedSharedFoldersLocked", null, 2131748685, Integer.valueOf(j86Var.e));
            return j86Var;
        }
        if (i == 3) {
            j86Var.e = ah7.s1(i2).n4.j1.f();
            j86Var.f = ah7.s1(i2).n4.k1.f();
            j86Var.a = R.drawable.msg_limit_folder;
            j86Var.b = qf6.a0("LimitReachedFolders", null, 2131748700, Integer.valueOf(j86Var.e), Integer.valueOf(j86Var.f));
            j86Var.c = qf6.a0("LimitReachedFoldersPremium", null, 2131748698, Integer.valueOf(j86Var.f));
            j86Var.d = qf6.a0("LimitReachedFoldersLocked", null, 2131748699, Integer.valueOf(j86Var.e));
            return j86Var;
        }
        if (i == 4) {
            j86Var.e = ah7.s1(i2).n4.l1.f();
            j86Var.f = ah7.s1(i2).n4.m1.f();
            j86Var.a = R.drawable.msg_limit_chats;
            j86Var.b = qf6.a0("LimitReachedChatInFolders", null, 2131748718, Integer.valueOf(j86Var.e), Integer.valueOf(j86Var.f));
            j86Var.c = qf6.a0("LimitReachedChatInFoldersPremium", null, 2131748716, Integer.valueOf(j86Var.f));
            j86Var.d = qf6.a0("LimitReachedChatInFoldersLocked", null, 2131748717, Integer.valueOf(j86Var.e));
            return j86Var;
        }
        if (i == 5) {
            j86Var.e = ah7.s1(i2).n4.v3.f();
            j86Var.f = ah7.s1(i2).n4.w3.f();
            j86Var.a = R.drawable.msg_limit_groups;
            j86Var.b = qf6.a0("LimitReachedCommunities", null, 2131748715, Integer.valueOf(j86Var.e), Integer.valueOf(j86Var.f));
            j86Var.c = qf6.a0("LimitReachedCommunitiesPremium", null, 2131748713, Integer.valueOf(j86Var.f));
            j86Var.d = qf6.a0("LimitReachedCommunitiesLocked", null, 2131748714, Integer.valueOf(j86Var.e));
            return j86Var;
        }
        if (i == 6) {
            j86Var.e = 100;
            j86Var.f = es7.d3;
            j86Var.a = R.drawable.msg_limit_folder;
            j86Var.b = qf6.a0("LimitReachedFileSize", null, 2131748706, "2 GB", "4 GB");
            j86Var.c = qf6.a0("LimitReachedFileSizePremium", null, 2131748704, "4 GB");
            j86Var.d = qf6.a0("LimitReachedFileSizeLocked", null, 2131748705, "2 GB");
            return j86Var;
        }
        if (i == 7) {
            j86Var.e = 3;
            j86Var.f = 4;
            j86Var.a = R.drawable.msg_limit_accounts;
            j86Var.b = qf6.a0("LimitReachedAccounts", null, 2131748720, 3, Integer.valueOf(j86Var.f));
            j86Var.c = qf6.a0("LimitReachedAccountsPremium", null, 2131748719, Integer.valueOf(j86Var.f));
            j86Var.d = qf6.a0("LimitReachedAccountsPremium", null, 2131748719, Integer.valueOf(j86Var.e));
            return j86Var;
        }
        if (i == 11) {
            j86Var.e = 0;
            j86Var.f = 0;
            j86Var.a = R.drawable.msg_limit_links;
            j86Var.b = qf6.a0("LimitReachedAccounts", null, 2131748720, 0, Integer.valueOf(j86Var.f));
            j86Var.c = "";
            j86Var.d = "";
            return j86Var;
        }
        if (i == 14) {
            j86Var.e = ah7.s1(i2).n4.F1.f();
            j86Var.f = ah7.s1(i2).n4.G1.f();
            j86Var.a = R.drawable.msg_limit_stories;
            j86Var.b = qf6.H(',', "LimitReachedStoriesCount2First", j86Var.e) + "\n" + qf6.H(',', "LimitReachedStoriesCount2Second", j86Var.f);
            j86Var.c = qf6.H(',', "LimitReachedStoriesCount2Premium", j86Var.f);
            j86Var.d = qf6.H(',', "LimitReachedStoriesCount2Premium", j86Var.e);
            return j86Var;
        }
        if (i == 15) {
            j86Var.e = ah7.s1(i2).n4.J1.f();
            j86Var.f = ah7.s1(i2).n4.K1.f();
            j86Var.a = R.drawable.msg_limit_stories;
            j86Var.b = qf6.a0("LimitReachedStoriesWeekly", null, 2131748672, Integer.valueOf(j86Var.e), Integer.valueOf(j86Var.f));
            j86Var.c = qf6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748671, Integer.valueOf(j86Var.f));
            j86Var.d = qf6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748671, Integer.valueOf(j86Var.e));
            return j86Var;
        }
        if (i == 16) {
            j86Var.e = ah7.s1(i2).n4.L1.f();
            j86Var.f = ah7.s1(i2).n4.M1.f();
            j86Var.a = R.drawable.msg_limit_stories;
            j86Var.b = qf6.a0("LimitReachedStoriesMonthly", null, 2131748674, Integer.valueOf(j86Var.e), Integer.valueOf(j86Var.f));
            j86Var.c = qf6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748673, Integer.valueOf(j86Var.f));
            j86Var.d = qf6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748673, Integer.valueOf(j86Var.e));
            return j86Var;
        }
        if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return j86Var;
        }
        j86Var.e = ah7.s1(i2).n4.L1.f();
        j86Var.f = ah7.s1(i2).n4.M1.f();
        j86Var.a = R.drawable.filled_limit_boost;
        j86Var.b = qf6.a0("LimitReachedStoriesMonthly", null, 2131748674, Integer.valueOf(j86Var.e), Integer.valueOf(j86Var.f));
        j86Var.c = qf6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748673, Integer.valueOf(j86Var.f));
        j86Var.d = qf6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748673, Integer.valueOf(j86Var.e));
        return j86Var;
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

    public static void i1(e eVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, yh1 yh1Var, long j, boolean z) {
        if (tL_premium_boostsStatus == null || yh1Var == null || eVar.getContext() == null) {
            return;
        }
        k86 k86Var = new k86(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
        k86Var.m1(yh1Var);
        k86Var.l1(tL_premium_boostsStatus, true);
        k86Var.n1(j);
        if (z) {
            eVar.showDialog(k86Var);
        } else {
            k86Var.show();
        }
    }

    @Override // mz0
    public final lc9 B0(mc9 mc9Var) {
        return new c86(this);
    }

    @Override // mz0
    public final CharSequence E0() {
        int i = this.Y1;
        if (i == 11) {
            return qf6.M0(2131752365, null);
        }
        if (i == 34) {
            return qf6.M0(2131752595, null);
        }
        if (i == 35) {
            return qf6.M0(2131743512, null);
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
                return qf6.M0(2131743512, null);
            case 19:
            case es7.S /* 30 */:
                return qf6.M0(d1() ? 2131753610 : 2131753648, null);
            case 31:
                return qf6.M0(2131753585, null);
            case 32:
                return qf6.M0(2131753610, null);
            default:
                return qf6.M0(2131748721, null);
        }
    }

    @Override // mz0
    public final void K0(psa psaVar) {
        int i;
        Context context = psaVar.getContext();
        b61 b61Var = new b61(this.H0, context, true);
        this.x2 = b61Var;
        b61Var.setFlickeringLoading(true);
        this.x2.i(qf6.M0(2131753649, null), false, true);
        byte b = 2;
        this.x2.setOnClickListener(new s76(this, b));
        y76 y76Var = new y76(this, context, this.H0);
        this.v2 = y76Var;
        d5f.b(y76Var, 0.02f, 1.2f);
        if (!this.o1 && (i = this.Y1) != 18) {
            byte b2 = 20;
            if (i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                tb tbVar = new tb(b2, context, this);
                this.C2 = tbVar;
                uub.h(wtb.h5, this.H0, tbVar);
                psaVar.addView(this.C2, sye.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        }
        y76 y76Var2 = this.v2;
        float f = (this.s0 / pl.p) + 16.0f;
        psaVar.addView(y76Var2, sye.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = pl.M(72.0f);
        mc9 mc9Var = this.j1;
        mc9Var.setPadding(0, 0, 0, M);
        mc9Var.setClipToPadding(false);
        mc9Var.setClipChildren(false);
        mc9Var.setOnItemClickListener(new vj4(this, (byte) 9));
        mc9Var.setOnItemLongClickListener(new v76(this, b));
        byte b3 = 3;
        this.v2.w.setOnClickListener(new sz5(this, context, b3));
        this.v2.h.setOnClickListener(new s76(this, b3));
        this.A2 = new qb9(mc9Var, true);
    }

    public final void T0(final le6 le6Var, boolean z) {
        if (!le6Var.a() || z) {
            final byte b = 1;
            le6Var.setLoading(true);
            ah7.s1(this.a).G0();
            long j = this.R1;
            int i = this.T1.g;
            final byte b2 = 0;
            mo0.a(-j, Arrays.asList(Integer.valueOf(i)), new qic(this) { // from class: x76
                public final /* synthetic */ k86 b;

                {
                    this.b = this;
                }

                @Override // qic
                public final void a(Object obj) {
                    byte b3 = b2;
                    le6 le6Var2 = le6Var;
                    k86 k86Var = this.b;
                    switch (b3) {
                        case 0:
                            ah7.s1(k86Var.a).G0().a(k86Var.R1, new tt(k86Var, le6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    pl.f3(new pk5(k86Var, le6Var2, (byte) 29), intValue * 1000);
                                    break;
                                } else {
                                    wn0.g(intValue);
                                }
                            }
                            le6Var2.setLoading(false);
                            break;
                    }
                }
            }, new qic(this) { // from class: x76
                public final /* synthetic */ k86 b;

                {
                    this.b = this;
                }

                @Override // qic
                public final void a(Object obj) {
                    byte b3 = b;
                    le6 le6Var2 = le6Var;
                    k86 k86Var = this.b;
                    switch (b3) {
                        case 0:
                            ah7.s1(k86Var.a).G0().a(k86Var.R1, new tt(k86Var, le6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    pl.f3(new pk5(k86Var, le6Var2, (byte) 29), intValue * 1000);
                                    break;
                                } else {
                                    wn0.g(intValue);
                                }
                            }
                            le6Var2.setLoading(false);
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
        b61 b61Var = this.J2;
        if (b61Var == null || !b61Var.isAttachedToWindow()) {
            T0(this.v2, false);
        } else {
            T0(b61Var, false);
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
        ah7 s1 = ah7.s1(i);
        long j2 = -j;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j2));
        if (TextUtils.isEmpty(oe2.K(M0, false))) {
            return x07.n(j2, "https://t.me/boost/?c=");
        }
        return "https://t.me/boost/" + oe2.K(M0, false);
    }

    public final String X0(boolean z) {
        String str;
        int i;
        if (this.Y1 == 32) {
            TLRPC.Chat Z0 = Z0();
            TLRPC.ChatFull N0 = ah7.s1(this.a).N0(-this.R1);
            return qf6.G(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), "BoostingRemoveRestrictionsSubtitle", Z0 == null ? "" : Z0.title);
        }
        TLRPC.Chat M0 = ah7.s1(this.a).M0(Long.valueOf(-this.R1));
        if (M0 == null) {
            str = qf6.M0(d1() ? 2131754872 : 2131754900, null);
        } else {
            str = M0.title;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        boolean z2 = tL_premium_boostsStatus.boosts == tL_premium_boostsStatus.current_level_boosts;
        if (e1() && this.S1.next_level_boosts != 0 && z) {
            i = d1() ? 2131749166 : 2131752316;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.S1;
            int i2 = tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts;
            return qf6.a0(null, null, i, str, qf6.G(i2, "MoreBoosts", Integer.valueOf(i2)));
        }
        if (z2 && this.T1.d) {
            if (this.S1.level == 1) {
                return qf6.a0(null, null, d1() ? 2131749239 : 2131752416, new Object[0]);
            }
            return qf6.a0(null, null, d1() ? 2131749238 : 2131752415, Integer.valueOf(this.S1.level), qf6.G(this.S1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.T1.d;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus3 = this.S1;
        if (z3) {
            if (tL_premium_boostsStatus3.level == 0) {
                i = d1() ? 2131749166 : 2131752316;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus4 = this.S1;
                int i3 = tL_premium_boostsStatus4.next_level_boosts - tL_premium_boostsStatus4.boosts;
                return qf6.a0(null, null, i, str, qf6.G(i3, "MoreBoosts", Integer.valueOf(i3)));
            }
            if (tL_premium_boostsStatus3.next_level_boosts == 0) {
                return qf6.a0(null, null, d1() ? 2131749238 : 2131752415, Integer.valueOf(this.S1.level), qf6.G(this.S1.level + 1, "BoostStories", new Object[0]));
            }
            i = d1() ? 2131749166 : 2131752316;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus5 = this.S1;
            int i4 = tL_premium_boostsStatus5.next_level_boosts - tL_premium_boostsStatus5.boosts;
            return qf6.a0(null, null, i, str, qf6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        if (tL_premium_boostsStatus3.level == 0) {
            i = d1() ? 2131749166 : 2131752316;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus6 = this.S1;
            int i5 = tL_premium_boostsStatus6.next_level_boosts - tL_premium_boostsStatus6.boosts;
            return qf6.a0(null, null, i, str, qf6.G(i5, "MoreBoosts", Integer.valueOf(i5)));
        }
        if (tL_premium_boostsStatus3.next_level_boosts == 0) {
            return qf6.a0(null, null, d1() ? 2131749238 : 2131752415, Integer.valueOf(this.S1.level), qf6.G(this.S1.level + 1, "BoostStories", new Object[0]));
        }
        i = d1() ? 2131749166 : 2131752316;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus7 = this.S1;
        int i6 = tL_premium_boostsStatus7.next_level_boosts - tL_premium_boostsStatus7.boosts;
        return qf6.a0(null, null, i, str, qf6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
    }

    public final String Y0() {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus.next_level_boosts == 0) {
            return qf6.a0("BoostsMaxLevelReached", null, 2131753143, new Object[0]);
        }
        if (tL_premium_boostsStatus.level > 0 && !this.T1.d) {
            return qf6.M0(d1() ? 2131753610 : 2131753648, null);
        }
        boolean z = this.V1;
        int i = this.Y1;
        if (!z) {
            if (i == 32) {
                return qf6.M0(d1() ? 2131753610 : 2131753648, null);
            }
            if (this.T1.d) {
                return qf6.M0(d1() ? 2131742380 : 2131742382, null);
            }
            return qf6.M0(d1() ? 2131753512 : 2131753513, null);
        }
        if (i == 32) {
            return qf6.M0(d1() ? 2131753610 : 2131753648, null);
        }
        TLRPC.Chat M0 = ah7.s1(this.a).M0(Long.valueOf(-this.R1));
        if (this.T1.d) {
            return qf6.a0("YouBoostedChannel2", null, 2131742381, M0.title);
        }
        return qf6.M0(d1() ? 2131753610 : 2131753648, null);
    }

    public final TLRPC.Chat Z0() {
        return ah7.s1(this.a).M0(Long.valueOf(-this.R1));
    }

    public final boolean c1() {
        int i = this.Y1;
        return i == 19 || i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 27 || i == 28 || i == 23 || i == 30 || i == 35;
    }

    public final boolean d1() {
        return !oe2.V(ah7.s1(this.a).M0(Long.valueOf(-this.R1)));
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull N0;
        if (i != es7.W2) {
            if (i != es7.V2) {
                if (i == es7.U2) {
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
            if (this.Y1 == 32 && (N0 = ah7.s1(this.a).N0(-this.R1)) != null) {
                N0.boosts_applied += intValue;
            }
            f1();
            l1(tL_premium_boostsStatus, this.V1);
            yh1 yh1Var = this.T1;
            yh1Var.m = this.S1.next_level_boosts <= 0;
            yh1Var.l = true;
            yh1Var.a(tL_premium_myBoosts);
            if (h1()) {
                u31 Q = new c41(this.c, this.H0).Q(R.raw.ic_boosts_replace, 30, qf6.G(intValue, "BoostingReassignedFromPlural", qf6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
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
        if (lastFragment instanceof ia2) {
            List fragmentStack = eVar.getParentLayout().getFragmentStack();
            e eVar2 = fragmentStack.size() >= 2 ? (e) dq1.n(2, fragmentStack) : null;
            e eVar3 = fragmentStack.size() >= 3 ? (e) dq1.n(3, fragmentStack) : null;
            r6 = fragmentStack.size() >= 4 ? (e) dq1.n(4, fragmentStack) : null;
            if (eVar2 instanceof va2) {
                ((ActionBarLayout) eVar.getParentLayout()).c0(eVar2, false);
            }
            dismiss();
            if (!booleanValue) {
                lastFragment.finishFragment();
                wn0.f(eVar3, chat, false);
                return;
            } else {
                if (eVar3 instanceof ProfileActivity) {
                    ((ActionBarLayout) eVar.getParentLayout()).c0(eVar3, false);
                }
                lastFragment.finishFragment();
                wn0.f(r6, chat, true);
                return;
            }
        }
        if ((lastFragment instanceof cw1) && booleanValue) {
            wn0.f(lastFragment, chat, true);
            return;
        }
        if ((lastFragment instanceof yi1) && booleanValue) {
            List fragmentStack2 = eVar.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                e eVar4 = (e) fragmentStack2.get(size);
                if ((eVar4 instanceof cw1) || (eVar4 instanceof sl3)) {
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
                wn0.f(r6, chat, true);
                return;
            }
            return;
        }
        ohb ohbVar = ohb.H2;
        if (!booleanValue) {
            if (ohbVar == null || !ohbVar.d) {
                dismiss();
                wn0.f(LaunchActivity.Q(), chat, false);
                return;
            }
            cw1 ga = cw1.ga(-chat.id);
            LaunchActivity.Q().presentFragment(ga, false, false);
            ohb.w();
            dismiss();
            wn0.f(ga, chat, false);
            return;
        }
        if (ohbVar != null && ohbVar.d) {
            cw1 ga2 = cw1.ga(-chat.id);
            LaunchActivity.Q().presentFragment(ga2, false, false);
            ohb.w();
            dismiss();
            wn0.f(ga2, chat, true);
            return;
        }
        List fragmentStack3 = eVar.getParentLayout().getFragmentStack();
        r6 = fragmentStack3.size() >= 2 ? (e) dq1.n(2, fragmentStack3) : null;
        eVar.finishFragment();
        dismiss();
        if (r6 instanceof cw1) {
            wn0.f(r6, chat, true);
        }
    }

    public final boolean e1() {
        return c1() && oe2.N(Z0());
    }

    public final void f1() {
        h86 h86Var = this.o2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        int i = tL_premium_boostsStatus.boosts;
        int i2 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.current_level_boosts;
        h86Var.b++;
        h86Var.a = yze.a((i - r2) / i2, 0.0f, 1.0f);
        h86Var.a0 = true;
        h86Var.b0 = h86Var.n;
        h86Var.j(i, true);
        h86Var.J.requestLayout();
        h86Var.requestLayout();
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
        es7 f6 = es7.f(this.a);
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        yh1 yh1Var = this.T1;
        yh1Var.getClass();
        yh1 yh1Var2 = new yh1();
        yh1Var2.a = yh1Var.a;
        yh1Var2.b = yh1Var.b;
        yh1Var2.c = yh1Var.c;
        yh1Var2.d = yh1Var.d;
        yh1Var2.e = yh1Var.e;
        yh1Var2.g = yh1Var.g;
        yh1Var2.h = yh1Var.h;
        yh1Var2.i = yh1Var.i;
        yh1Var2.j = yh1Var.j;
        yh1Var2.k = yh1Var.k;
        yh1Var2.m = yh1Var.m;
        byte b = 2;
        f6.m(es7.q3, tL_premium_boostsStatus, yh1Var2, Long.valueOf(this.R1));
        b61 b61Var = this.J2;
        if (b61Var != null) {
            TLRPC.ChatFull N0 = ah7.s1(this.a).N0(-this.R1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (max == 0) {
                es7.f(this.a).m(es7.p3, new Object[0]);
                dismiss();
                return false;
            }
            b61Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new h7(b));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.U1, transitionSet);
        i86 i86Var = this.U1;
        kn0 kn0Var = i86Var.c;
        int indexOfChild = i86Var.indexOfChild(i86Var.b);
        k86 k86Var = i86Var.e;
        if (k86Var.V1) {
            int indexOfChild2 = i86Var.indexOfChild(i86Var.d);
            i86Var.removeView(i86Var.d);
            i86Var.d.removeView(i86Var.a);
            i86Var.d.removeView(kn0Var);
            LinearLayout linearLayout = new LinearLayout(i86Var.getContext());
            i86Var.d = linearLayout;
            linearLayout.setOrientation(0);
            i86Var.d.setWeightSum(1.0f);
            i86Var.d.addView(i86Var.a, sye.p(-2, -2, 1.0f, 0));
            i86Var.d.addView(kn0Var, sye.t(-2, -2, 48, 0, 2, 0, 0));
            i86Var.addView(i86Var.d, indexOfChild2, sye.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = i86Var.indexOfChild(i86Var.a);
            i86Var.removeView(i86Var.a);
            TextView textView = new TextView(i86Var.getContext());
            i86Var.a = textView;
            textView.setTypeface(pl.o());
            i86Var.a.setTextSize(1, 20.0f);
            uub.X(i86Var.a, wtb.G6, k86Var.H0);
            i86Var.a.setGravity(17);
            i86Var.addView(i86Var.a, indexOfChild3, sye.t(-2, -2, 1, 0, 22, 0, 0));
        }
        i86Var.removeView(i86Var.b);
        TextView textView2 = new TextView(i86Var.getContext());
        i86Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = i86Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), i86Var.b.getLineSpacingMultiplier() * 1.1f);
        i86Var.b.setGravity(1);
        uub.X(i86Var.b, wtb.G6, k86Var.H0);
        i86Var.addView(i86Var.b, indexOfChild, sye.t(-2, -2, 1, 24, -2, 24, 17));
        this.U1.a.setText(Y0());
        TextView textView4 = this.U1.b;
        tr trVar = ah7.s1(this.a).n4;
        boolean d1 = d1();
        int i6 = this.Y1;
        String str = null;
        if (i6 == 20) {
            str = qf6.a0(null, null, d1 ? 2131749164 : 2131752313, Integer.valueOf(V0()));
        } else if (i6 == 24) {
            str = qf6.a0(null, null, d1 ? 2131749160 : 2131752310, Integer.valueOf(V0()));
        } else if (i6 == 29) {
            str = qf6.a0(null, null, 2131749163, Integer.valueOf(trVar.n2.f()));
        } else if (i6 == 30) {
            str = qf6.a0(null, null, 2131752307, Integer.valueOf(trVar.d2.f()));
        } else if (i6 == 35) {
            str = qf6.a0(null, null, 2131752314, Integer.valueOf(trVar.e2.f()));
        } else if (i6 == 25) {
            if (d1) {
                f5 = trVar.m2.f();
                i5 = 2131749161;
            } else {
                f5 = trVar.h2.f();
                i5 = 2131752311;
            }
            str = qf6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i6 == 26) {
            if (d1) {
                f4 = trVar.m2.f();
                i4 = 2131749156;
            } else {
                f4 = trVar.h2.f();
                i4 = 2131752305;
            }
            str = qf6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i6 == 27) {
            str = qf6.a0(null, null, d1 ? 2131749158 : 2131752308, Integer.valueOf(trVar.f2.f()));
        } else if (i6 == 28) {
            if (d1) {
                f3 = trVar.o2.f();
                i3 = 2131749159;
            } else {
                f3 = trVar.g2.f();
                i3 = 2131752309;
            }
            str = qf6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i6 == 22) {
            if (d1) {
                f2 = trVar.l2.f();
                i2 = 2131749157;
            } else {
                f2 = trVar.p2.f();
                i2 = 2131752306;
            }
            str = qf6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i6 == 23) {
            if (d1) {
                f = trVar.i2.f();
                i = 2131749162;
            } else {
                f = trVar.q2.f();
                i = 2131752312;
            }
            str = qf6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = X0(false);
        }
        textView4.setText(pl.U2(str));
        q1();
        mm4 mm4Var = this.G2;
        mm4Var.c(false);
        try {
            mm4Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
        this.U1.c.a(this.T1.i, true);
        this.j1.C0(0);
        if (i6 == 32) {
            this.U1.c.setVisibility(8);
        }
        return true;
    }

    public final void j1(ArrayList arrayList) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String G = qf6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.m2;
            int i = this.a;
            if (z) {
                qdVar.U = pl.U2(qf6.a0("RevokeLinkAlertChannel", null, 2131745732, ah7.s1(i).P2 + "/" + oe2.K(chat, false), chat.title));
            } else {
                qdVar.U = pl.U2(qf6.a0("RevokeLinkAlert", null, 2131745733, ah7.s1(i).P2 + "/" + oe2.K(chat, false), chat.title));
            }
        } else if (this.m2) {
            qdVar.U = pl.U2(qf6.a0("RevokeLinksAlertChannel", null, 2131745729, new Object[0]));
        } else {
            qdVar.U = pl.U2(qf6.a0("RevokeLinksAlert", null, 2131745730, new Object[0]));
        }
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.j(qf6.M0(2131745735, null), new y54(this, arrayList, (byte) 17));
        qdVar.show();
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, this.H0);
        }
    }

    public final void k1(HashMap hashMap) {
        String str;
        HashMap hashMap2 = hashMap;
        if (TextUtils.isEmpty(this.M2)) {
            TLRPC.ChatFull N0 = ah7.s1(this.a).N0(this.F2.id);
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
            long M1 = ah7.s1(this.a).M1(user.id);
            if (M1 <= 0) {
                M1 = vh3.j(ah7.s1(this.a).P2(user.id));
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
            rj.Z(this.a, arrayList3, 1, new xl3(this, (byte) 21));
            return;
        }
        Iterator it2 = hashSet.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            TLRPC.User user2 = (TLRPC.User) it2.next();
            long longValue = hashMap2 == null ? 0L : ((Long) hashMap2.get(Long.valueOf(user2.id))).longValue();
            boolean z3 = z;
            Iterator it3 = it2;
            bda b = bda.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.Q = longValue;
            dda.B(this.a).q0(b);
            if (b.Q > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            pl.e3(new u76(this, (byte) 2));
        }
        dismiss();
    }

    @Override // ly0
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.K2 || (v0 = wtb.v0(wtb.h5, this.H0)) == this.F0) {
                return;
            }
            this.F0 = v0;
            this.K2 = v0;
            t0(v0);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void l1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        this.S1 = tL_premium_boostsStatus;
        this.V1 = z;
        s1();
    }

    public final void m1(yh1 yh1Var) {
        this.T1 = yh1Var;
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
        this.P1 = !TextUtils.isEmpty(str) || oe2.y(3, chat);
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
        if ((i2 == 11 || i2 == 34) && !ah7.s1(this.a).N3()) {
            if (((arrayList3 == null || arrayList3.isEmpty()) && (arrayList2 == null || arrayList2.size() < this.s2.size())) || arrayList3 == null || arrayList2 == null) {
                return;
            }
            if (!(arrayList3.size() == 1 && arrayList2.size() == 1) && arrayList2.size() < arrayList3.size()) {
                return;
            }
            y76 y76Var = this.v2;
            if (y76Var != null && y76Var.getParent() != null) {
                ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            }
            tb tbVar = this.C2;
            if (tbVar != null && tbVar.getParent() != null) {
                ((ViewGroup) this.C2.getParent()).removeView(this.C2);
            }
            mc9 mc9Var = this.j1;
            if (mc9Var != null) {
                mc9Var.setPadding(0, 0, 0, 0);
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.a).b(this, es7.W2);
        es7.f(this.a).b(this, es7.V2);
        es7.f(this.a).b(this, es7.U2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.a).n(this, es7.W2);
        es7.f(this.a).n(this, es7.V2);
        es7.f(this.a).n(this, es7.U2);
    }

    public final void p1() {
        int i;
        this.l2 = new ArrayList();
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        int i2 = tL_premium_boostsStatus != null ? tL_premium_boostsStatus.level + 1 : 1;
        if (this.Y1 == 31) {
            i2 = 1;
        }
        ah7 s1 = ah7.s1(this.a);
        tr trVar = s1.n4;
        rg7 rg7Var = s1.H3;
        int max = Math.max(10, rg7Var != null ? rg7Var.e(d1()) : 0);
        rg7 rg7Var2 = s1.I3;
        int max2 = Math.max(max, rg7Var2 != null ? rg7Var2.e(d1()) : 0);
        int max3 = d1() ? Math.max(Math.max(Math.max(Math.max(Math.max(max2, trVar.j2.f()), trVar.l2.f()), trVar.i2.f()), trVar.m2.f()), trVar.o2.f()) : Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max2, trVar.f2.f()), trVar.g2.f()), trVar.h2.f()), trVar.p2.f()), trVar.q2.f()), trVar.d2.f()), trVar.e2.f());
        ArrayList arrayList = null;
        while (i2 <= max3) {
            boolean d1 = d1();
            ArrayList arrayList2 = new ArrayList();
            ah7 s12 = ah7.s1(this.a);
            tr trVar2 = s12.n4;
            if (!d1 && i2 >= trVar2.e2.f()) {
                arrayList2.add(e86.a(R.drawable.menu_feature_translate, 2131753645));
            }
            e86 b = e86.b(R.drawable.menu_feature_stories, i2, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!d1) {
                e86 b2 = e86.b(R.drawable.menu_feature_reactions, i2, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            rg7 rg7Var3 = s12.H3;
            int a = rg7Var3 != null ? rg7Var3.a(i2, false) : 0;
            rg7 rg7Var4 = s12.I3;
            int a2 = rg7Var4 != null ? rg7Var4.a(i2, d1) : 0;
            if (!d1 && a > 0) {
                arrayList2.add(e86.b(R.drawable.menu_feature_color_name, 7, "BoostFeatureNameColor"));
            }
            if (!d1 && a > 0) {
                arrayList2.add(e86.b(R.drawable.menu_feature_links, a, "BoostFeatureReplyColor"));
            }
            if (!d1 && i2 >= trVar2.f2.f()) {
                arrayList2.add(e86.a(R.drawable.menu_feature_links2, 2131753618));
            }
            if (a2 > 0) {
                arrayList2.add(e86.b(R.drawable.menu_feature_color_profile, a2, d1 ? "BoostFeatureProfileColorGroup" : "BoostFeatureProfileColor"));
            }
            if (d1 && i2 >= trVar2.n2.f()) {
                arrayList2.add(e86.a(R.drawable.menu_feature_pack, 2131753636));
            }
            if (d1 ? i2 >= trVar2.o2.f() : i2 >= trVar2.g2.f()) {
                arrayList2.add(e86.a(R.drawable.menu_feature_cover, d1 ? 2131753622 : 2131753623));
            }
            if (d1 && i2 >= trVar2.j2.f()) {
                arrayList2.add(e86.a(R.drawable.menu_feature_voice, 2131753613));
            }
            if (d1 ? i2 >= trVar2.m2.f() : i2 >= trVar2.h2.f()) {
                arrayList2.add(new e86(R.drawable.menu_feature_status, 2131753632, -1, "1000+", null));
            }
            if (d1 ? i2 >= trVar2.l2.f() : i2 >= trVar2.p2.f()) {
                arrayList2.add(e86.b(R.drawable.menu_feature_wallpaper, 8, d1 ? "BoostFeatureBackgroundGroup" : "BoostFeatureBackground"));
            }
            if (d1 ? i2 >= trVar2.i2.f() : i2 >= trVar2.q2.f()) {
                arrayList2.add(e86.a(R.drawable.menu_feature_custombg, d1 ? 2131753637 : 2131753638));
            }
            if (!d1 && i2 >= trVar2.d2.f()) {
                arrayList2.add(e86.a(R.drawable.menu_feature_noads, 2131753614));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (0; i < arrayList.size(); i + 1) {
                    e86 e86Var = (e86) arrayList.get(i);
                    e86 e86Var2 = (e86) arrayList2.get(i);
                    int i3 = e86Var.e;
                    i = (e86Var2 != null && ((e86Var.f && i3 > 2) || (e86Var.a == e86Var2.a && e86Var.b == e86Var2.b && TextUtils.equals(e86Var.c, e86Var2.c) && TextUtils.equals(e86Var.d, e86Var2.d) && i3 == e86Var2.e))) ? i + 1 : 0;
                }
                i2++;
            }
            ArrayList arrayList3 = this.l2;
            arrayList3.add(new d86(i2, arrayList3.isEmpty()));
            this.l2.addAll(arrayList2);
            arrayList = arrayList2;
            i2++;
        }
    }

    public final void q1() {
        String str = null;
        if (this.a2) {
            this.v2.c(qf6.M0(2131748876, null), false, false);
            return;
        }
        int i = this.Y1;
        if (i != 19 && i != 32 && !e1()) {
            HashSet hashSet = this.p2;
            if (i != 11 && i != 34) {
                if (hashSet.size() <= 0) {
                    y76 y76Var = this.v2;
                    y76Var.r = false;
                    y76Var.d(true);
                    return;
                } else {
                    if (i == 2) {
                        str = qf6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i == 5) {
                        str = qf6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.v2.c(str, true, true);
                    return;
                }
            }
            y76 y76Var2 = this.v2;
            if (y76Var2.J == null) {
                c03 c03Var = new c03(y76Var2.getContext(), null);
                y76Var2.J = c03Var;
                c03Var.setGravity(3);
                c03 c03Var2 = y76Var2.J;
                int i2 = wtb.Fi;
                int i3 = wtb.Ji;
                b03 b03Var = c03Var2.a;
                b03Var.v = i2;
                b03Var.w = i3;
                b03Var.b = 0.8f;
                y76Var2.setClipChildren(false);
                y76Var2.addView(y76Var2.J, sye.e(-1, 24, 16));
            }
            if (this.P1) {
                int size = hashSet.size();
                y76 y76Var3 = this.v2;
                if (size > 0) {
                    y76Var3.c(qf6.M0(2131745331, null), true, true);
                } else {
                    y76Var3.c(qf6.M0(2131754550, null), true, true);
                }
            } else {
                this.v2.c(qf6.M0(2131751998, null), true, true);
            }
            this.v2.J.a.c(hashSet.size(), true);
            this.v2.invalidate();
            return;
        }
        yh1 yh1Var = this.T1;
        boolean z = yh1Var.a;
        if ((z || yh1Var.b) && !yh1Var.l && !yh1Var.d) {
            boolean z2 = yh1Var.m;
            y76 y76Var4 = this.v2;
            if (z2) {
                y76Var4.c(qf6.M0(2131747545, null), true, true);
                return;
            } else {
                y76Var4.r = false;
                y76Var4.d(true);
                return;
            }
        }
        b61 b61Var = this.J2;
        if (z) {
            boolean k = mo0.k();
            y76 y76Var5 = this.v2;
            if (k) {
                y76Var5.c(qf6.M0(2131753576, null), true, true);
            } else {
                y76Var5.c(qf6.M0(d1() ? 2131753610 : 2131753648, null), true, true);
            }
            this.x2.i(qf6.M0(2131753649, null), true, true);
            if (b61Var != null) {
                b61Var.i(qf6.M0(2131753610, null), true, true);
                return;
            }
            return;
        }
        if (yh1Var.m) {
            this.x2.i(qf6.M0(2131747545, null), true, true);
            if (b61Var != null) {
                b61Var.i(qf6.M0(2131747545, null), true, true);
            }
            this.v2.c(qf6.M0(2131747545, null), true, true);
            return;
        }
        if (mo0.k()) {
            if (b61Var != null) {
                b61Var.i(qf6.M0(2131753610, null), true, true);
            }
            this.x2.i(qf6.M0(2131753649, null), true, true);
            this.v2.c(qf6.M0(2131753576, null), true, true);
            return;
        }
        if (b61Var != null) {
            b61Var.i(qf6.M0(2131747545, null), true, true);
        }
        this.x2.i(qf6.M0(2131747545, null), true, true);
        this.v2.c(qf6.M0(2131747545, null), true, true);
    }

    public final void r1() {
        String M0;
        if (this.a2) {
            this.v2.c(qf6.M0(2131748876, null), false, false);
            return;
        }
        int i = this.Y1;
        if (i == 19 || i == 32 || e1()) {
            boolean k = mo0.k();
            y76 y76Var = this.v2;
            if (!k) {
                y76Var.f.setText(qf6.M0(d1() ? 2131753610 : 2131753648, null));
                return;
            }
            sp8 sp8Var = y76Var.f;
            yh1 yh1Var = this.T1;
            if (yh1Var == null || !yh1Var.d) {
                M0 = qf6.M0(d1() ? 2131753610 : 2131753648, null);
            } else {
                M0 = qf6.M0(2131753576, null);
            }
            sp8Var.setText(M0);
            yh1 yh1Var2 = this.T1;
            if (yh1Var2 == null || !yh1Var2.m) {
                return;
            }
            this.v2.f.setText(qf6.M0(2131747545, null));
            return;
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new no2(R.drawable.msg_copy_filled, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) qf6.M0(2131751719, null));
            this.v2.f.setText(spannableStringBuilder);
            return;
        }
        if (ygc.h(this.a).p() || ah7.s1(this.a).N3() || this.E2) {
            this.v2.f.setText(qf6.M0(2131747545, null));
            y76 y76Var2 = this.v2;
            y76Var2.E.p = null;
            y76Var2.G.setVisibility(8);
            return;
        }
        this.v2.f.setText(qf6.M0(2131748945, null));
        j86 j86Var = this.D2;
        if (j86Var == null) {
            y76 y76Var3 = this.v2;
            y76Var3.E.p = null;
            y76Var3.G.setVisibility(8);
            return;
        }
        int i2 = j86Var.e;
        int i3 = i2 + 1;
        int i4 = j86Var.f;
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
        y76 y76Var4 = this.v2;
        y76Var4.E.p = null;
        y76Var4.G.setVisibility(8);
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
            if (i != 19 || oe2.N(Z0())) {
                this.q1 = 0.24f;
                int i2 = this.b2;
                this.b2 = i2 + 1;
                this.Q1 = i2;
                if (ah7.s1(this.a).n4.Y1.f) {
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
                        if (!ah7.s1(this.a).N3()) {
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
