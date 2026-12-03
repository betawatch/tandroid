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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class i86 extends lz0 implements zr7 {
    public static final /* synthetic */ int N2 = 0;
    public pb9 A2;
    public final e B2;
    public tb C2;
    public h86 D2;
    public boolean E2;
    public TLRPC.Chat F2;
    public final lm4 G2;
    public Runnable H2;
    public int I2;
    public final a61 J2;
    public int K2;
    public int L2;
    public String M2;
    public int O1;
    public boolean P1;
    public int Q1;
    public long R1;
    public TL_stories.TL_premium_boostsStatus S1;
    public xh1 T1;
    public g86 U1;
    public boolean V1;
    public boolean W1;
    public ld2 X1;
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
    public f86 o2;
    public final HashSet p2;
    public final ArrayList q2;
    public final ArrayList r2;
    public ArrayList s2;
    public ArrayList t2;
    public ArrayList u2;
    public w76 v2;
    public final TextView w2;
    public a61 x2;
    public Runnable y2;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i86(int i, int i2, rtb rtbVar, Context context, e eVar) {
        super(context, eVar, false, b1(i), rtbVar);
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
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new r76(this, b));
        } else if (i == 5) {
            this.z2 = true;
            s1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new r76(this, b3));
        }
        r1();
        if (i == 32 || c1()) {
            lm4 lm4Var = new lm4(getContext());
            this.G2 = lm4Var;
            this.c.addView(lm4Var, sye.c(-1.0f, -1));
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
            textView.setTypeface(ol.o());
            textView.setText(this.v2.getTextView().getText());
            uub.X(textView, wtb.Ji, rtbVar);
            textView.setOnClickListener(new q76(this, b));
            int M = ol.M(8.0f);
            int i3 = wtb.Fi;
            int v0 = wtb.v0(i3, rtbVar);
            int i4 = wtb.d6;
            int o = lo2.o(wtb.v0(i4, rtbVar), ds7.E1);
            eg0 i0 = wtb.i0(M, M, M, M, v0, o, o);
            qub M2 = uub.M(i3);
            qub g = uub.g(i4, ds7.E1);
            textView.setBackground(i0);
            uub.j(textView, i0, M2, g, rtbVar);
        }
        if (i == 32) {
            ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            a61 a61Var = new a61(rtbVar, context, true);
            this.J2 = a61Var;
            a61Var.k();
            a61Var.i(of6.M0(2131753610, null), false, true);
            a61Var.setOnClickListener(new q76(this, b2));
            this.b.addView(a61Var, sye.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new s76(this, (byte) 3));
        }
        if (i == 19 || i == 18) {
            this.b.post(new s76(this, (byte) 4));
        }
    }

    public static h86 a1(int i, int i2) {
        h86 h86Var = new h86();
        h86Var.a = 0;
        h86Var.b = null;
        h86Var.c = null;
        h86Var.d = null;
        h86Var.e = 0;
        h86Var.f = 0;
        if (i == 0) {
            h86Var.e = yg7.s1(i2).l4.n1.f();
            h86Var.f = yg7.s1(i2).l4.o1.f();
            h86Var.a = R.drawable.msg_limit_pin;
            h86Var.b = of6.a0("LimitReachedPinDialogs", null, 2131748697, Integer.valueOf(h86Var.e), Integer.valueOf(h86Var.f));
            h86Var.c = of6.a0("LimitReachedPinDialogsPremium", null, 2131748695, Integer.valueOf(h86Var.f));
            h86Var.d = of6.a0("LimitReachedPinDialogsLocked", null, 2131748696, Integer.valueOf(h86Var.e));
            return h86Var;
        }
        if (i == 33) {
            h86Var.e = yg7.s1(i2).l4.r2.f();
            h86Var.f = yg7.s1(i2).l4.s2.f();
            h86Var.a = R.drawable.msg_limit_pin;
            h86Var.b = of6.a0(null, null, 2131748694, Integer.valueOf(h86Var.e), Integer.valueOf(h86Var.f));
            h86Var.c = of6.a0(null, null, 2131748692, Integer.valueOf(h86Var.f));
            h86Var.d = of6.a0(null, null, 2131748693, Integer.valueOf(h86Var.e));
            return h86Var;
        }
        if (i == 2) {
            h86Var.e = yg7.s1(i2).l4.r3.f();
            h86Var.f = yg7.s1(i2).l4.p1.f();
            h86Var.a = R.drawable.msg_limit_links;
            h86Var.b = of6.a0("LimitReachedPublicLinks", null, 2131748690, Integer.valueOf(h86Var.e), Integer.valueOf(h86Var.f));
            h86Var.c = of6.a0("LimitReachedPublicLinksPremium", null, 2131748688, Integer.valueOf(h86Var.f));
            h86Var.d = of6.a0("LimitReachedPublicLinksLocked", null, 2131748689, Integer.valueOf(h86Var.e));
            return h86Var;
        }
        if (i == 12) {
            h86Var.e = yg7.s1(i2).l4.E1.f();
            h86Var.f = yg7.s1(i2).l4.D3.f();
            h86Var.a = R.drawable.msg_limit_links;
            h86Var.b = of6.a0("LimitReachedFolderLinks", null, 2131748703, Integer.valueOf(h86Var.e), Integer.valueOf(h86Var.f));
            h86Var.c = of6.a0("LimitReachedFolderLinksPremium", null, 2131748701, Integer.valueOf(h86Var.f));
            h86Var.d = of6.a0("LimitReachedFolderLinksLocked", null, 2131748702, Integer.valueOf(h86Var.e));
            return h86Var;
        }
        if (i == 13) {
            h86Var.e = yg7.s1(i2).l4.N1.f();
            h86Var.f = yg7.s1(i2).l4.E3.f();
            h86Var.a = R.drawable.msg_limit_folder;
            h86Var.b = of6.a0("LimitReachedSharedFolders", null, 2131748686, Integer.valueOf(h86Var.e), Integer.valueOf(h86Var.f));
            h86Var.c = of6.a0("LimitReachedSharedFoldersPremium", null, 2131748684, Integer.valueOf(h86Var.f));
            h86Var.d = of6.a0("LimitReachedSharedFoldersLocked", null, 2131748685, Integer.valueOf(h86Var.e));
            return h86Var;
        }
        if (i == 3) {
            h86Var.e = yg7.s1(i2).l4.j1.f();
            h86Var.f = yg7.s1(i2).l4.k1.f();
            h86Var.a = R.drawable.msg_limit_folder;
            h86Var.b = of6.a0("LimitReachedFolders", null, 2131748700, Integer.valueOf(h86Var.e), Integer.valueOf(h86Var.f));
            h86Var.c = of6.a0("LimitReachedFoldersPremium", null, 2131748698, Integer.valueOf(h86Var.f));
            h86Var.d = of6.a0("LimitReachedFoldersLocked", null, 2131748699, Integer.valueOf(h86Var.e));
            return h86Var;
        }
        if (i == 4) {
            h86Var.e = yg7.s1(i2).l4.l1.f();
            h86Var.f = yg7.s1(i2).l4.m1.f();
            h86Var.a = R.drawable.msg_limit_chats;
            h86Var.b = of6.a0("LimitReachedChatInFolders", null, 2131748718, Integer.valueOf(h86Var.e), Integer.valueOf(h86Var.f));
            h86Var.c = of6.a0("LimitReachedChatInFoldersPremium", null, 2131748716, Integer.valueOf(h86Var.f));
            h86Var.d = of6.a0("LimitReachedChatInFoldersLocked", null, 2131748717, Integer.valueOf(h86Var.e));
            return h86Var;
        }
        if (i == 5) {
            h86Var.e = yg7.s1(i2).l4.v3.f();
            h86Var.f = yg7.s1(i2).l4.w3.f();
            h86Var.a = R.drawable.msg_limit_groups;
            h86Var.b = of6.a0("LimitReachedCommunities", null, 2131748715, Integer.valueOf(h86Var.e), Integer.valueOf(h86Var.f));
            h86Var.c = of6.a0("LimitReachedCommunitiesPremium", null, 2131748713, Integer.valueOf(h86Var.f));
            h86Var.d = of6.a0("LimitReachedCommunitiesLocked", null, 2131748714, Integer.valueOf(h86Var.e));
            return h86Var;
        }
        if (i == 6) {
            h86Var.e = 100;
            h86Var.f = ds7.d3;
            h86Var.a = R.drawable.msg_limit_folder;
            h86Var.b = of6.a0("LimitReachedFileSize", null, 2131748706, "2 GB", "4 GB");
            h86Var.c = of6.a0("LimitReachedFileSizePremium", null, 2131748704, "4 GB");
            h86Var.d = of6.a0("LimitReachedFileSizeLocked", null, 2131748705, "2 GB");
            return h86Var;
        }
        if (i == 7) {
            h86Var.e = 3;
            h86Var.f = 4;
            h86Var.a = R.drawable.msg_limit_accounts;
            h86Var.b = of6.a0("LimitReachedAccounts", null, 2131748720, 3, Integer.valueOf(h86Var.f));
            h86Var.c = of6.a0("LimitReachedAccountsPremium", null, 2131748719, Integer.valueOf(h86Var.f));
            h86Var.d = of6.a0("LimitReachedAccountsPremium", null, 2131748719, Integer.valueOf(h86Var.e));
            return h86Var;
        }
        if (i == 11) {
            h86Var.e = 0;
            h86Var.f = 0;
            h86Var.a = R.drawable.msg_limit_links;
            h86Var.b = of6.a0("LimitReachedAccounts", null, 2131748720, 0, Integer.valueOf(h86Var.f));
            h86Var.c = "";
            h86Var.d = "";
            return h86Var;
        }
        if (i == 14) {
            h86Var.e = yg7.s1(i2).l4.F1.f();
            h86Var.f = yg7.s1(i2).l4.G1.f();
            h86Var.a = R.drawable.msg_limit_stories;
            h86Var.b = of6.H(',', "LimitReachedStoriesCount2First", h86Var.e) + "\n" + of6.H(',', "LimitReachedStoriesCount2Second", h86Var.f);
            h86Var.c = of6.H(',', "LimitReachedStoriesCount2Premium", h86Var.f);
            h86Var.d = of6.H(',', "LimitReachedStoriesCount2Premium", h86Var.e);
            return h86Var;
        }
        if (i == 15) {
            h86Var.e = yg7.s1(i2).l4.J1.f();
            h86Var.f = yg7.s1(i2).l4.K1.f();
            h86Var.a = R.drawable.msg_limit_stories;
            h86Var.b = of6.a0("LimitReachedStoriesWeekly", null, 2131748672, Integer.valueOf(h86Var.e), Integer.valueOf(h86Var.f));
            h86Var.c = of6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748671, Integer.valueOf(h86Var.f));
            h86Var.d = of6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748671, Integer.valueOf(h86Var.e));
            return h86Var;
        }
        if (i == 16) {
            h86Var.e = yg7.s1(i2).l4.L1.f();
            h86Var.f = yg7.s1(i2).l4.M1.f();
            h86Var.a = R.drawable.msg_limit_stories;
            h86Var.b = of6.a0("LimitReachedStoriesMonthly", null, 2131748674, Integer.valueOf(h86Var.e), Integer.valueOf(h86Var.f));
            h86Var.c = of6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748673, Integer.valueOf(h86Var.f));
            h86Var.d = of6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748673, Integer.valueOf(h86Var.e));
            return h86Var;
        }
        if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return h86Var;
        }
        h86Var.e = yg7.s1(i2).l4.L1.f();
        h86Var.f = yg7.s1(i2).l4.M1.f();
        h86Var.a = R.drawable.filled_limit_boost;
        h86Var.b = of6.a0("LimitReachedStoriesMonthly", null, 2131748674, Integer.valueOf(h86Var.e), Integer.valueOf(h86Var.f));
        h86Var.c = of6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748673, Integer.valueOf(h86Var.f));
        h86Var.d = of6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748673, Integer.valueOf(h86Var.e));
        return h86Var;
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

    public static void i1(e eVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, xh1 xh1Var, long j, boolean z) {
        if (tL_premium_boostsStatus == null || xh1Var == null || eVar.getContext() == null) {
            return;
        }
        i86 i86Var = new i86(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
        i86Var.m1(xh1Var);
        i86Var.l1(tL_premium_boostsStatus, true);
        i86Var.n1(j);
        if (z) {
            eVar.showDialog(i86Var);
        } else {
            i86Var.show();
        }
    }

    @Override // lz0
    public final kc9 B0(lc9 lc9Var) {
        return new a86(this);
    }

    @Override // lz0
    public final CharSequence E0() {
        int i = this.Y1;
        if (i == 11) {
            return of6.M0(2131752365, null);
        }
        if (i == 34) {
            return of6.M0(2131752595, null);
        }
        if (i == 35) {
            return of6.M0(2131743515, null);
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
                return of6.M0(2131743515, null);
            case 19:
            case ds7.S /* 30 */:
                return of6.M0(d1() ? 2131753610 : 2131753648, null);
            case 31:
                return of6.M0(2131753585, null);
            case 32:
                return of6.M0(2131753610, null);
            default:
                return of6.M0(2131748721, null);
        }
    }

    @Override // lz0
    public final void K0(osa osaVar) {
        int i;
        Context context = osaVar.getContext();
        a61 a61Var = new a61(this.H0, context, true);
        this.x2 = a61Var;
        a61Var.setFlickeringLoading(true);
        this.x2.i(of6.M0(2131753649, null), false, true);
        byte b = 2;
        this.x2.setOnClickListener(new q76(this, b));
        w76 w76Var = new w76(this, context, this.H0);
        this.v2 = w76Var;
        d5f.b(w76Var, 0.02f, 1.2f);
        if (!this.o1 && (i = this.Y1) != 18) {
            byte b2 = 20;
            if (i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                tb tbVar = new tb(b2, context, this);
                this.C2 = tbVar;
                uub.h(wtb.h5, this.H0, tbVar);
                osaVar.addView(this.C2, sye.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        }
        w76 w76Var2 = this.v2;
        float f = (this.s0 / ol.p) + 16.0f;
        osaVar.addView(w76Var2, sye.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = ol.M(72.0f);
        lc9 lc9Var = this.j1;
        lc9Var.setPadding(0, 0, 0, M);
        lc9Var.setClipToPadding(false);
        lc9Var.setClipChildren(false);
        lc9Var.setOnItemClickListener(new uj4(this, (byte) 9));
        lc9Var.setOnItemLongClickListener(new t76(this, b));
        byte b3 = 3;
        this.v2.w.setOnClickListener(new qz5(this, context, b3));
        this.v2.h.setOnClickListener(new q76(this, b3));
        this.A2 = new pb9(lc9Var, true);
    }

    public final void T0(final je6 je6Var, boolean z) {
        if (!je6Var.a() || z) {
            final byte b = 1;
            je6Var.setLoading(true);
            yg7.s1(this.a).G0();
            long j = this.R1;
            int i = this.T1.g;
            final byte b2 = 0;
            lo0.a(-j, Arrays.asList(Integer.valueOf(i)), new pic(this) { // from class: v76
                public final /* synthetic */ i86 b;

                {
                    this.b = this;
                }

                @Override // pic
                public final void a(Object obj) {
                    byte b3 = b2;
                    je6 je6Var2 = je6Var;
                    i86 i86Var = this.b;
                    switch (b3) {
                        case 0:
                            yg7.s1(i86Var.a).G0().a(i86Var.R1, new st(i86Var, je6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    ol.e3(new nk5(i86Var, je6Var2, (byte) 29), intValue * 1000);
                                    break;
                                } else {
                                    vn0.g(intValue);
                                }
                            }
                            je6Var2.setLoading(false);
                            break;
                    }
                }
            }, new pic(this) { // from class: v76
                public final /* synthetic */ i86 b;

                {
                    this.b = this;
                }

                @Override // pic
                public final void a(Object obj) {
                    byte b3 = b;
                    je6 je6Var2 = je6Var;
                    i86 i86Var = this.b;
                    switch (b3) {
                        case 0:
                            yg7.s1(i86Var.a).G0().a(i86Var.R1, new st(i86Var, je6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    ol.e3(new nk5(i86Var, je6Var2, (byte) 29), intValue * 1000);
                                    break;
                                } else {
                                    vn0.g(intValue);
                                }
                            }
                            je6Var2.setLoading(false);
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
        a61 a61Var = this.J2;
        if (a61Var == null || !a61Var.isAttachedToWindow()) {
            T0(this.v2, false);
        } else {
            T0(a61Var, false);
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
        yg7 s1 = yg7.s1(i);
        long j2 = -j;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j2));
        if (TextUtils.isEmpty(ne2.K(M0, false))) {
            return my6.n(j2, "https://t.me/boost/?c=");
        }
        return "https://t.me/boost/" + ne2.K(M0, false);
    }

    public final String X0(boolean z) {
        String str;
        int i;
        if (this.Y1 == 32) {
            TLRPC.Chat Z0 = Z0();
            TLRPC.ChatFull N0 = yg7.s1(this.a).N0(-this.R1);
            return of6.G(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), "BoostingRemoveRestrictionsSubtitle", Z0 == null ? "" : Z0.title);
        }
        TLRPC.Chat M0 = yg7.s1(this.a).M0(Long.valueOf(-this.R1));
        if (M0 == null) {
            str = of6.M0(d1() ? 2131754872 : 2131754900, null);
        } else {
            str = M0.title;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        boolean z2 = tL_premium_boostsStatus.boosts == tL_premium_boostsStatus.current_level_boosts;
        if (e1() && this.S1.next_level_boosts != 0 && z) {
            i = d1() ? 2131749166 : 2131752316;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.S1;
            int i2 = tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts;
            return of6.a0(null, null, i, str, of6.G(i2, "MoreBoosts", Integer.valueOf(i2)));
        }
        if (z2 && this.T1.d) {
            if (this.S1.level == 1) {
                return of6.a0(null, null, d1() ? 2131749239 : 2131752416, new Object[0]);
            }
            return of6.a0(null, null, d1() ? 2131749238 : 2131752415, Integer.valueOf(this.S1.level), of6.G(this.S1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.T1.d;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus3 = this.S1;
        if (z3) {
            if (tL_premium_boostsStatus3.level == 0) {
                i = d1() ? 2131749166 : 2131752316;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus4 = this.S1;
                int i3 = tL_premium_boostsStatus4.next_level_boosts - tL_premium_boostsStatus4.boosts;
                return of6.a0(null, null, i, str, of6.G(i3, "MoreBoosts", Integer.valueOf(i3)));
            }
            if (tL_premium_boostsStatus3.next_level_boosts == 0) {
                return of6.a0(null, null, d1() ? 2131749238 : 2131752415, Integer.valueOf(this.S1.level), of6.G(this.S1.level + 1, "BoostStories", new Object[0]));
            }
            i = d1() ? 2131749166 : 2131752316;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus5 = this.S1;
            int i4 = tL_premium_boostsStatus5.next_level_boosts - tL_premium_boostsStatus5.boosts;
            return of6.a0(null, null, i, str, of6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        if (tL_premium_boostsStatus3.level == 0) {
            i = d1() ? 2131749166 : 2131752316;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus6 = this.S1;
            int i5 = tL_premium_boostsStatus6.next_level_boosts - tL_premium_boostsStatus6.boosts;
            return of6.a0(null, null, i, str, of6.G(i5, "MoreBoosts", Integer.valueOf(i5)));
        }
        if (tL_premium_boostsStatus3.next_level_boosts == 0) {
            return of6.a0(null, null, d1() ? 2131749238 : 2131752415, Integer.valueOf(this.S1.level), of6.G(this.S1.level + 1, "BoostStories", new Object[0]));
        }
        i = d1() ? 2131749166 : 2131752316;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus7 = this.S1;
        int i6 = tL_premium_boostsStatus7.next_level_boosts - tL_premium_boostsStatus7.boosts;
        return of6.a0(null, null, i, str, of6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
    }

    public final String Y0() {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus.next_level_boosts == 0) {
            return of6.a0("BoostsMaxLevelReached", null, 2131753143, new Object[0]);
        }
        if (tL_premium_boostsStatus.level > 0 && !this.T1.d) {
            return of6.M0(d1() ? 2131753610 : 2131753648, null);
        }
        boolean z = this.V1;
        int i = this.Y1;
        if (!z) {
            if (i == 32) {
                return of6.M0(d1() ? 2131753610 : 2131753648, null);
            }
            if (this.T1.d) {
                return of6.M0(d1() ? 2131742383 : 2131742385, null);
            }
            return of6.M0(d1() ? 2131753512 : 2131753513, null);
        }
        if (i == 32) {
            return of6.M0(d1() ? 2131753610 : 2131753648, null);
        }
        TLRPC.Chat M0 = yg7.s1(this.a).M0(Long.valueOf(-this.R1));
        if (this.T1.d) {
            return of6.a0("YouBoostedChannel2", null, 2131742384, M0.title);
        }
        return of6.M0(d1() ? 2131753610 : 2131753648, null);
    }

    public final TLRPC.Chat Z0() {
        return yg7.s1(this.a).M0(Long.valueOf(-this.R1));
    }

    public final boolean c1() {
        int i = this.Y1;
        return i == 19 || i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 27 || i == 28 || i == 23 || i == 30 || i == 35;
    }

    public final boolean d1() {
        return !ne2.V(yg7.s1(this.a).M0(Long.valueOf(-this.R1)));
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull N0;
        if (i != ds7.W2) {
            if (i != ds7.V2) {
                if (i == ds7.U2) {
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
            if (this.Y1 == 32 && (N0 = yg7.s1(this.a).N0(-this.R1)) != null) {
                N0.boosts_applied += intValue;
            }
            f1();
            l1(tL_premium_boostsStatus, this.V1);
            xh1 xh1Var = this.T1;
            xh1Var.m = this.S1.next_level_boosts <= 0;
            xh1Var.l = true;
            xh1Var.a(tL_premium_myBoosts);
            if (h1()) {
                t31 Q = new b41(this.c, this.H0).Q(R.raw.ic_boosts_replace, 30, of6.G(intValue, "BoostingReassignedFromPlural", of6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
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
        if (lastFragment instanceof ha2) {
            List fragmentStack = eVar.getParentLayout().getFragmentStack();
            e eVar2 = fragmentStack.size() >= 2 ? (e) cq1.m(2, fragmentStack) : null;
            e eVar3 = fragmentStack.size() >= 3 ? (e) cq1.m(3, fragmentStack) : null;
            r6 = fragmentStack.size() >= 4 ? (e) cq1.m(4, fragmentStack) : null;
            if (eVar2 instanceof ua2) {
                ((ActionBarLayout) eVar.getParentLayout()).c0(eVar2, false);
            }
            dismiss();
            if (!booleanValue) {
                lastFragment.finishFragment();
                vn0.f(eVar3, chat, false);
                return;
            } else {
                if (eVar3 instanceof ProfileActivity) {
                    ((ActionBarLayout) eVar.getParentLayout()).c0(eVar3, false);
                }
                lastFragment.finishFragment();
                vn0.f(r6, chat, true);
                return;
            }
        }
        if ((lastFragment instanceof bw1) && booleanValue) {
            vn0.f(lastFragment, chat, true);
            return;
        }
        if ((lastFragment instanceof xi1) && booleanValue) {
            List fragmentStack2 = eVar.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                e eVar4 = (e) fragmentStack2.get(size);
                if ((eVar4 instanceof bw1) || (eVar4 instanceof rl3)) {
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
                vn0.f(r6, chat, true);
                return;
            }
            return;
        }
        nhb nhbVar = nhb.H2;
        if (!booleanValue) {
            if (nhbVar == null || !nhbVar.d) {
                dismiss();
                vn0.f(LaunchActivity.Q(), chat, false);
                return;
            }
            bw1 ga = bw1.ga(-chat.id);
            LaunchActivity.Q().presentFragment(ga, false, false);
            nhb.w();
            dismiss();
            vn0.f(ga, chat, false);
            return;
        }
        if (nhbVar != null && nhbVar.d) {
            bw1 ga2 = bw1.ga(-chat.id);
            LaunchActivity.Q().presentFragment(ga2, false, false);
            nhb.w();
            dismiss();
            vn0.f(ga2, chat, true);
            return;
        }
        List fragmentStack3 = eVar.getParentLayout().getFragmentStack();
        r6 = fragmentStack3.size() >= 2 ? (e) cq1.m(2, fragmentStack3) : null;
        eVar.finishFragment();
        dismiss();
        if (r6 instanceof bw1) {
            vn0.f(r6, chat, true);
        }
    }

    public final boolean e1() {
        return c1() && ne2.N(Z0());
    }

    public final void f1() {
        f86 f86Var = this.o2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        int i = tL_premium_boostsStatus.boosts;
        int i2 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.current_level_boosts;
        f86Var.b++;
        f86Var.a = yze.a((i - r2) / i2, 0.0f, 1.0f);
        f86Var.a0 = true;
        f86Var.b0 = f86Var.n;
        f86Var.j(i, true);
        f86Var.J.requestLayout();
        f86Var.requestLayout();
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
        ds7 f6 = ds7.f(this.a);
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        xh1 xh1Var = this.T1;
        xh1Var.getClass();
        xh1 xh1Var2 = new xh1();
        xh1Var2.a = xh1Var.a;
        xh1Var2.b = xh1Var.b;
        xh1Var2.c = xh1Var.c;
        xh1Var2.d = xh1Var.d;
        xh1Var2.e = xh1Var.e;
        xh1Var2.g = xh1Var.g;
        xh1Var2.h = xh1Var.h;
        xh1Var2.i = xh1Var.i;
        xh1Var2.j = xh1Var.j;
        xh1Var2.k = xh1Var.k;
        xh1Var2.m = xh1Var.m;
        byte b = 2;
        f6.m(ds7.q3, tL_premium_boostsStatus, xh1Var2, Long.valueOf(this.R1));
        a61 a61Var = this.J2;
        if (a61Var != null) {
            TLRPC.ChatFull N0 = yg7.s1(this.a).N0(-this.R1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (max == 0) {
                ds7.f(this.a).m(ds7.p3, new Object[0]);
                dismiss();
                return false;
            }
            a61Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new h7(b));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.U1, transitionSet);
        g86 g86Var = this.U1;
        jn0 jn0Var = g86Var.c;
        int indexOfChild = g86Var.indexOfChild(g86Var.b);
        i86 i86Var = g86Var.e;
        if (i86Var.V1) {
            int indexOfChild2 = g86Var.indexOfChild(g86Var.d);
            g86Var.removeView(g86Var.d);
            g86Var.d.removeView(g86Var.a);
            g86Var.d.removeView(jn0Var);
            LinearLayout linearLayout = new LinearLayout(g86Var.getContext());
            g86Var.d = linearLayout;
            linearLayout.setOrientation(0);
            g86Var.d.setWeightSum(1.0f);
            g86Var.d.addView(g86Var.a, sye.p(-2, -2, 1.0f, 0));
            g86Var.d.addView(jn0Var, sye.t(-2, -2, 48, 0, 2, 0, 0));
            g86Var.addView(g86Var.d, indexOfChild2, sye.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = g86Var.indexOfChild(g86Var.a);
            g86Var.removeView(g86Var.a);
            TextView textView = new TextView(g86Var.getContext());
            g86Var.a = textView;
            textView.setTypeface(ol.o());
            g86Var.a.setTextSize(1, 20.0f);
            uub.X(g86Var.a, wtb.G6, i86Var.H0);
            g86Var.a.setGravity(17);
            g86Var.addView(g86Var.a, indexOfChild3, sye.t(-2, -2, 1, 0, 22, 0, 0));
        }
        g86Var.removeView(g86Var.b);
        TextView textView2 = new TextView(g86Var.getContext());
        g86Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = g86Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), g86Var.b.getLineSpacingMultiplier() * 1.1f);
        g86Var.b.setGravity(1);
        uub.X(g86Var.b, wtb.G6, i86Var.H0);
        g86Var.addView(g86Var.b, indexOfChild, sye.t(-2, -2, 1, 24, -2, 24, 17));
        this.U1.a.setText(Y0());
        TextView textView4 = this.U1.b;
        sr srVar = yg7.s1(this.a).l4;
        boolean d1 = d1();
        int i6 = this.Y1;
        String str = null;
        if (i6 == 20) {
            str = of6.a0(null, null, d1 ? 2131749164 : 2131752313, Integer.valueOf(V0()));
        } else if (i6 == 24) {
            str = of6.a0(null, null, d1 ? 2131749160 : 2131752310, Integer.valueOf(V0()));
        } else if (i6 == 29) {
            str = of6.a0(null, null, 2131749163, Integer.valueOf(srVar.n2.f()));
        } else if (i6 == 30) {
            str = of6.a0(null, null, 2131752307, Integer.valueOf(srVar.d2.f()));
        } else if (i6 == 35) {
            str = of6.a0(null, null, 2131752314, Integer.valueOf(srVar.e2.f()));
        } else if (i6 == 25) {
            if (d1) {
                f5 = srVar.m2.f();
                i5 = 2131749161;
            } else {
                f5 = srVar.h2.f();
                i5 = 2131752311;
            }
            str = of6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i6 == 26) {
            if (d1) {
                f4 = srVar.m2.f();
                i4 = 2131749156;
            } else {
                f4 = srVar.h2.f();
                i4 = 2131752305;
            }
            str = of6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i6 == 27) {
            str = of6.a0(null, null, d1 ? 2131749158 : 2131752308, Integer.valueOf(srVar.f2.f()));
        } else if (i6 == 28) {
            if (d1) {
                f3 = srVar.o2.f();
                i3 = 2131749159;
            } else {
                f3 = srVar.g2.f();
                i3 = 2131752309;
            }
            str = of6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i6 == 22) {
            if (d1) {
                f2 = srVar.l2.f();
                i2 = 2131749157;
            } else {
                f2 = srVar.p2.f();
                i2 = 2131752306;
            }
            str = of6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i6 == 23) {
            if (d1) {
                f = srVar.i2.f();
                i = 2131749162;
            } else {
                f = srVar.q2.f();
                i = 2131752312;
            }
            str = of6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = X0(false);
        }
        textView4.setText(ol.T2(str));
        q1();
        lm4 lm4Var = this.G2;
        lm4Var.c(false);
        try {
            lm4Var.performHapticFeedback(3);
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
        String G = of6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.m2;
            int i = this.a;
            if (z) {
                pdVar.U = ol.T2(of6.a0("RevokeLinkAlertChannel", null, 2131745735, yg7.s1(i).N2 + "/" + ne2.K(chat, false), chat.title));
            } else {
                pdVar.U = ol.T2(of6.a0("RevokeLinkAlert", null, 2131745736, yg7.s1(i).N2 + "/" + ne2.K(chat, false), chat.title));
            }
        } else if (this.m2) {
            pdVar.U = ol.T2(of6.a0("RevokeLinksAlertChannel", null, 2131745732, new Object[0]));
        } else {
            pdVar.U = ol.T2(of6.a0("RevokeLinksAlert", null, 2131745733, new Object[0]));
        }
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        alertDialog$Builder.j(of6.M0(2131745738, null), new x54(this, arrayList, (byte) 17));
        pdVar.show();
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, this.H0);
        }
    }

    public final void k1(HashMap hashMap) {
        String str;
        HashMap hashMap2 = hashMap;
        if (TextUtils.isEmpty(this.M2)) {
            TLRPC.ChatFull N0 = yg7.s1(this.a).N0(this.F2.id);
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
            long M1 = yg7.s1(this.a).M1(user.id);
            if (M1 <= 0) {
                M1 = uh3.j(yg7.s1(this.a).O2(user.id));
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
            qj.Z(this.a, arrayList3, 1, new wl3(this, (byte) 21));
            return;
        }
        Iterator it2 = hashSet.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            TLRPC.User user2 = (TLRPC.User) it2.next();
            long longValue = hashMap2 == null ? 0L : ((Long) hashMap2.get(Long.valueOf(user2.id))).longValue();
            boolean z3 = z;
            Iterator it3 = it2;
            ada b = ada.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.Q = longValue;
            cda.B(this.a).q0(b);
            if (b.Q > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            ol.d3(new s76(this, (byte) 2));
        }
        dismiss();
    }

    @Override // ky0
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
            ue4.g(e, true);
        }
    }

    public final void l1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        this.S1 = tL_premium_boostsStatus;
        this.V1 = z;
        s1();
    }

    public final void m1(xh1 xh1Var) {
        this.T1 = xh1Var;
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
        this.P1 = !TextUtils.isEmpty(str) || ne2.y(3, chat);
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
        if ((i2 == 11 || i2 == 34) && !yg7.s1(this.a).L3()) {
            if (((arrayList3 == null || arrayList3.isEmpty()) && (arrayList2 == null || arrayList2.size() < this.s2.size())) || arrayList3 == null || arrayList2 == null) {
                return;
            }
            if (!(arrayList3.size() == 1 && arrayList2.size() == 1) && arrayList2.size() < arrayList3.size()) {
                return;
            }
            w76 w76Var = this.v2;
            if (w76Var != null && w76Var.getParent() != null) {
                ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            }
            tb tbVar = this.C2;
            if (tbVar != null && tbVar.getParent() != null) {
                ((ViewGroup) this.C2.getParent()).removeView(this.C2);
            }
            lc9 lc9Var = this.j1;
            if (lc9Var != null) {
                lc9Var.setPadding(0, 0, 0, 0);
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.f(this.a).b(this, ds7.W2);
        ds7.f(this.a).b(this, ds7.V2);
        ds7.f(this.a).b(this, ds7.U2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.a).n(this, ds7.W2);
        ds7.f(this.a).n(this, ds7.V2);
        ds7.f(this.a).n(this, ds7.U2);
    }

    public final void p1() {
        int i;
        this.l2 = new ArrayList();
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        int i2 = tL_premium_boostsStatus != null ? tL_premium_boostsStatus.level + 1 : 1;
        if (this.Y1 == 31) {
            i2 = 1;
        }
        yg7 s1 = yg7.s1(this.a);
        sr srVar = s1.l4;
        pg7 pg7Var = s1.F3;
        int max = Math.max(10, pg7Var != null ? pg7Var.e(d1()) : 0);
        pg7 pg7Var2 = s1.G3;
        int max2 = Math.max(max, pg7Var2 != null ? pg7Var2.e(d1()) : 0);
        int max3 = d1() ? Math.max(Math.max(Math.max(Math.max(Math.max(max2, srVar.j2.f()), srVar.l2.f()), srVar.i2.f()), srVar.m2.f()), srVar.o2.f()) : Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max2, srVar.f2.f()), srVar.g2.f()), srVar.h2.f()), srVar.p2.f()), srVar.q2.f()), srVar.d2.f()), srVar.e2.f());
        ArrayList arrayList = null;
        while (i2 <= max3) {
            boolean d1 = d1();
            ArrayList arrayList2 = new ArrayList();
            yg7 s12 = yg7.s1(this.a);
            sr srVar2 = s12.l4;
            if (!d1 && i2 >= srVar2.e2.f()) {
                arrayList2.add(c86.a(R.drawable.menu_feature_translate, 2131753645));
            }
            c86 b = c86.b(R.drawable.menu_feature_stories, i2, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!d1) {
                c86 b2 = c86.b(R.drawable.menu_feature_reactions, i2, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            pg7 pg7Var3 = s12.F3;
            int a = pg7Var3 != null ? pg7Var3.a(i2, false) : 0;
            pg7 pg7Var4 = s12.G3;
            int a2 = pg7Var4 != null ? pg7Var4.a(i2, d1) : 0;
            if (!d1 && a > 0) {
                arrayList2.add(c86.b(R.drawable.menu_feature_color_name, 7, "BoostFeatureNameColor"));
            }
            if (!d1 && a > 0) {
                arrayList2.add(c86.b(R.drawable.menu_feature_links, a, "BoostFeatureReplyColor"));
            }
            if (!d1 && i2 >= srVar2.f2.f()) {
                arrayList2.add(c86.a(R.drawable.menu_feature_links2, 2131753618));
            }
            if (a2 > 0) {
                arrayList2.add(c86.b(R.drawable.menu_feature_color_profile, a2, d1 ? "BoostFeatureProfileColorGroup" : "BoostFeatureProfileColor"));
            }
            if (d1 && i2 >= srVar2.n2.f()) {
                arrayList2.add(c86.a(R.drawable.menu_feature_pack, 2131753636));
            }
            if (d1 ? i2 >= srVar2.o2.f() : i2 >= srVar2.g2.f()) {
                arrayList2.add(c86.a(R.drawable.menu_feature_cover, d1 ? 2131753622 : 2131753623));
            }
            if (d1 && i2 >= srVar2.j2.f()) {
                arrayList2.add(c86.a(R.drawable.menu_feature_voice, 2131753613));
            }
            if (d1 ? i2 >= srVar2.m2.f() : i2 >= srVar2.h2.f()) {
                arrayList2.add(new c86(R.drawable.menu_feature_status, 2131753632, -1, "1000+", null));
            }
            if (d1 ? i2 >= srVar2.l2.f() : i2 >= srVar2.p2.f()) {
                arrayList2.add(c86.b(R.drawable.menu_feature_wallpaper, 8, d1 ? "BoostFeatureBackgroundGroup" : "BoostFeatureBackground"));
            }
            if (d1 ? i2 >= srVar2.i2.f() : i2 >= srVar2.q2.f()) {
                arrayList2.add(c86.a(R.drawable.menu_feature_custombg, d1 ? 2131753637 : 2131753638));
            }
            if (!d1 && i2 >= srVar2.d2.f()) {
                arrayList2.add(c86.a(R.drawable.menu_feature_noads, 2131753614));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (0; i < arrayList.size(); i + 1) {
                    c86 c86Var = (c86) arrayList.get(i);
                    c86 c86Var2 = (c86) arrayList2.get(i);
                    int i3 = c86Var.e;
                    i = (c86Var2 != null && ((c86Var.f && i3 > 2) || (c86Var.a == c86Var2.a && c86Var.b == c86Var2.b && TextUtils.equals(c86Var.c, c86Var2.c) && TextUtils.equals(c86Var.d, c86Var2.d) && i3 == c86Var2.e))) ? i + 1 : 0;
                }
                i2++;
            }
            ArrayList arrayList3 = this.l2;
            arrayList3.add(new b86(i2, arrayList3.isEmpty()));
            this.l2.addAll(arrayList2);
            arrayList = arrayList2;
            i2++;
        }
    }

    public final void q1() {
        String str = null;
        if (this.a2) {
            this.v2.c(of6.M0(2131748876, null), false, false);
            return;
        }
        int i = this.Y1;
        if (i != 19 && i != 32 && !e1()) {
            HashSet hashSet = this.p2;
            if (i != 11 && i != 34) {
                if (hashSet.size() <= 0) {
                    w76 w76Var = this.v2;
                    w76Var.r = false;
                    w76Var.d(true);
                    return;
                } else {
                    if (i == 2) {
                        str = of6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i == 5) {
                        str = of6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.v2.c(str, true, true);
                    return;
                }
            }
            w76 w76Var2 = this.v2;
            if (w76Var2.J == null) {
                b03 b03Var = new b03(w76Var2.getContext(), null);
                w76Var2.J = b03Var;
                b03Var.setGravity(3);
                b03 b03Var2 = w76Var2.J;
                int i2 = wtb.Fi;
                int i3 = wtb.Ji;
                a03 a03Var = b03Var2.a;
                a03Var.v = i2;
                a03Var.w = i3;
                a03Var.b = 0.8f;
                w76Var2.setClipChildren(false);
                w76Var2.addView(w76Var2.J, sye.e(-1, 24, 16));
            }
            if (this.P1) {
                int size = hashSet.size();
                w76 w76Var3 = this.v2;
                if (size > 0) {
                    w76Var3.c(of6.M0(2131745334, null), true, true);
                } else {
                    w76Var3.c(of6.M0(2131754550, null), true, true);
                }
            } else {
                this.v2.c(of6.M0(2131751998, null), true, true);
            }
            this.v2.J.a.c(hashSet.size(), true);
            this.v2.invalidate();
            return;
        }
        xh1 xh1Var = this.T1;
        boolean z = xh1Var.a;
        if ((z || xh1Var.b) && !xh1Var.l && !xh1Var.d) {
            boolean z2 = xh1Var.m;
            w76 w76Var4 = this.v2;
            if (z2) {
                w76Var4.c(of6.M0(2131747545, null), true, true);
                return;
            } else {
                w76Var4.r = false;
                w76Var4.d(true);
                return;
            }
        }
        a61 a61Var = this.J2;
        if (z) {
            boolean k = lo0.k();
            w76 w76Var5 = this.v2;
            if (k) {
                w76Var5.c(of6.M0(2131753576, null), true, true);
            } else {
                w76Var5.c(of6.M0(d1() ? 2131753610 : 2131753648, null), true, true);
            }
            this.x2.i(of6.M0(2131753649, null), true, true);
            if (a61Var != null) {
                a61Var.i(of6.M0(2131753610, null), true, true);
                return;
            }
            return;
        }
        if (xh1Var.m) {
            this.x2.i(of6.M0(2131747545, null), true, true);
            if (a61Var != null) {
                a61Var.i(of6.M0(2131747545, null), true, true);
            }
            this.v2.c(of6.M0(2131747545, null), true, true);
            return;
        }
        if (lo0.k()) {
            if (a61Var != null) {
                a61Var.i(of6.M0(2131753610, null), true, true);
            }
            this.x2.i(of6.M0(2131753649, null), true, true);
            this.v2.c(of6.M0(2131753576, null), true, true);
            return;
        }
        if (a61Var != null) {
            a61Var.i(of6.M0(2131747545, null), true, true);
        }
        this.x2.i(of6.M0(2131747545, null), true, true);
        this.v2.c(of6.M0(2131747545, null), true, true);
    }

    public final void r1() {
        String M0;
        if (this.a2) {
            this.v2.c(of6.M0(2131748876, null), false, false);
            return;
        }
        int i = this.Y1;
        if (i == 19 || i == 32 || e1()) {
            boolean k = lo0.k();
            w76 w76Var = this.v2;
            if (!k) {
                w76Var.f.setText(of6.M0(d1() ? 2131753610 : 2131753648, null));
                return;
            }
            rp8 rp8Var = w76Var.f;
            xh1 xh1Var = this.T1;
            if (xh1Var == null || !xh1Var.d) {
                M0 = of6.M0(d1() ? 2131753610 : 2131753648, null);
            } else {
                M0 = of6.M0(2131753576, null);
            }
            rp8Var.setText(M0);
            xh1 xh1Var2 = this.T1;
            if (xh1Var2 == null || !xh1Var2.m) {
                return;
            }
            this.v2.f.setText(of6.M0(2131747545, null));
            return;
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new mo2(R.drawable.msg_copy_filled, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) of6.M0(2131751719, null));
            this.v2.f.setText(spannableStringBuilder);
            return;
        }
        if (xgc.h(this.a).p() || yg7.s1(this.a).L3() || this.E2) {
            this.v2.f.setText(of6.M0(2131747545, null));
            w76 w76Var2 = this.v2;
            w76Var2.E.p = null;
            w76Var2.G.setVisibility(8);
            return;
        }
        this.v2.f.setText(of6.M0(2131748945, null));
        h86 h86Var = this.D2;
        if (h86Var == null) {
            w76 w76Var3 = this.v2;
            w76Var3.E.p = null;
            w76Var3.G.setVisibility(8);
            return;
        }
        int i2 = h86Var.e;
        int i3 = i2 + 1;
        int i4 = h86Var.f;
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
        w76 w76Var4 = this.v2;
        w76Var4.E.p = null;
        w76Var4.G.setVisibility(8);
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
            if (i != 19 || ne2.N(Z0())) {
                this.q1 = 0.24f;
                int i2 = this.b2;
                this.b2 = i2 + 1;
                this.Q1 = i2;
                if (yg7.s1(this.a).l4.Y1.f) {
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
                        if (!yg7.s1(this.a).L3()) {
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
