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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class eb6 extends wz0 implements qv7 {
    public static final /* synthetic */ int N2 = 0;
    public kf9 A2;
    public final e B2;
    public wb C2;
    public db6 D2;
    public boolean E2;
    public TLRPC.Chat F2;
    public final rn4 G2;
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
    public cb6 U1;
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
    public bb6 o2;
    public final HashSet p2;
    public final ArrayList q2;
    public final ArrayList r2;
    public ArrayList s2;
    public ArrayList t2;
    public ArrayList u2;
    public sa6 v2;
    public final TextView w2;
    public o61 x2;
    public Runnable y2;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb6(int i, int i2, cyb cybVar, Context context, e eVar) {
        super(context, eVar, false, b1(i), cybVar);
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
        H(gyb.u0(gyb.b5, this.H0));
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
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new na6(this, b));
        } else if (i == 5) {
            this.z2 = true;
            s1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new na6(this, b3));
        }
        r1();
        if (i == 32 || c1()) {
            rn4 rn4Var = new rn4(getContext());
            this.G2 = rn4Var;
            this.c.addView(rn4Var, l3f.c(-1.0f, -1));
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
            izb.X(textView, gyb.Bi, cybVar);
            textView.setOnClickListener(new ma6(this, b));
            int M = bm.M(8.0f);
            int i3 = gyb.xi;
            int u0 = gyb.u0(i3, cybVar);
            int i4 = gyb.X5;
            int o = hp2.o(gyb.u0(i4, cybVar), uv7.E1);
            zv9 g0 = gyb.g0(M, M, M, M, u0, o, o);
            ezb M2 = izb.M(i3);
            ezb g = izb.g(i4, uv7.E1);
            textView.setBackground(g0);
            izb.j(textView, g0, M2, g, cybVar);
        }
        if (i == 32) {
            ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            o61 o61Var = new o61(cybVar, context, true);
            this.J2 = o61Var;
            o61Var.k();
            o61Var.i(ki6.M0(2131753612, null), false, true);
            o61Var.setOnClickListener(new ma6(this, b2));
            this.b.addView(o61Var, l3f.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new oa6(this, (byte) 3));
        }
        if (i == 19 || i == 18) {
            this.b.post(new oa6(this, (byte) 4));
        }
    }

    public static db6 a1(int i, int i2) {
        db6 db6Var = new db6();
        db6Var.a = 0;
        db6Var.b = null;
        db6Var.c = null;
        db6Var.d = null;
        db6Var.e = 0;
        db6Var.f = 0;
        if (i == 0) {
            db6Var.e = oj7.s1(i2).n4.m1.f();
            db6Var.f = oj7.s1(i2).n4.n1.f();
            db6Var.a = R.drawable.msg_limit_pin;
            db6Var.b = ki6.a0("LimitReachedPinDialogs", null, 2131748672, Integer.valueOf(db6Var.e), Integer.valueOf(db6Var.f));
            db6Var.c = ki6.a0("LimitReachedPinDialogsPremium", null, 2131748670, Integer.valueOf(db6Var.f));
            db6Var.d = ki6.a0("LimitReachedPinDialogsLocked", null, 2131748671, Integer.valueOf(db6Var.e));
            return db6Var;
        }
        if (i == 33) {
            db6Var.e = oj7.s1(i2).n4.q2.f();
            db6Var.f = oj7.s1(i2).n4.r2.f();
            db6Var.a = R.drawable.msg_limit_pin;
            db6Var.b = ki6.a0(null, null, 2131748669, Integer.valueOf(db6Var.e), Integer.valueOf(db6Var.f));
            db6Var.c = ki6.a0(null, null, 2131748667, Integer.valueOf(db6Var.f));
            db6Var.d = ki6.a0(null, null, 2131748668, Integer.valueOf(db6Var.e));
            return db6Var;
        }
        if (i == 2) {
            db6Var.e = oj7.s1(i2).n4.q3.f();
            db6Var.f = oj7.s1(i2).n4.o1.f();
            db6Var.a = R.drawable.msg_limit_links;
            db6Var.b = ki6.a0("LimitReachedPublicLinks", null, 2131748665, Integer.valueOf(db6Var.e), Integer.valueOf(db6Var.f));
            db6Var.c = ki6.a0("LimitReachedPublicLinksPremium", null, 2131748663, Integer.valueOf(db6Var.f));
            db6Var.d = ki6.a0("LimitReachedPublicLinksLocked", null, 2131748664, Integer.valueOf(db6Var.e));
            return db6Var;
        }
        if (i == 12) {
            db6Var.e = oj7.s1(i2).n4.D1.f();
            db6Var.f = oj7.s1(i2).n4.C3.f();
            db6Var.a = R.drawable.msg_limit_links;
            db6Var.b = ki6.a0("LimitReachedFolderLinks", null, 2131748678, Integer.valueOf(db6Var.e), Integer.valueOf(db6Var.f));
            db6Var.c = ki6.a0("LimitReachedFolderLinksPremium", null, 2131748676, Integer.valueOf(db6Var.f));
            db6Var.d = ki6.a0("LimitReachedFolderLinksLocked", null, 2131748677, Integer.valueOf(db6Var.e));
            return db6Var;
        }
        if (i == 13) {
            db6Var.e = oj7.s1(i2).n4.M1.f();
            db6Var.f = oj7.s1(i2).n4.D3.f();
            db6Var.a = R.drawable.msg_limit_folder;
            db6Var.b = ki6.a0("LimitReachedSharedFolders", null, 2131748661, Integer.valueOf(db6Var.e), Integer.valueOf(db6Var.f));
            db6Var.c = ki6.a0("LimitReachedSharedFoldersPremium", null, 2131748659, Integer.valueOf(db6Var.f));
            db6Var.d = ki6.a0("LimitReachedSharedFoldersLocked", null, 2131748660, Integer.valueOf(db6Var.e));
            return db6Var;
        }
        if (i == 3) {
            db6Var.e = oj7.s1(i2).n4.i1.f();
            db6Var.f = oj7.s1(i2).n4.j1.f();
            db6Var.a = R.drawable.msg_limit_folder;
            db6Var.b = ki6.a0("LimitReachedFolders", null, 2131748675, Integer.valueOf(db6Var.e), Integer.valueOf(db6Var.f));
            db6Var.c = ki6.a0("LimitReachedFoldersPremium", null, 2131748673, Integer.valueOf(db6Var.f));
            db6Var.d = ki6.a0("LimitReachedFoldersLocked", null, 2131748674, Integer.valueOf(db6Var.e));
            return db6Var;
        }
        if (i == 4) {
            db6Var.e = oj7.s1(i2).n4.k1.f();
            db6Var.f = oj7.s1(i2).n4.l1.f();
            db6Var.a = R.drawable.msg_limit_chats;
            db6Var.b = ki6.a0("LimitReachedChatInFolders", null, 2131748693, Integer.valueOf(db6Var.e), Integer.valueOf(db6Var.f));
            db6Var.c = ki6.a0("LimitReachedChatInFoldersPremium", null, 2131748691, Integer.valueOf(db6Var.f));
            db6Var.d = ki6.a0("LimitReachedChatInFoldersLocked", null, 2131748692, Integer.valueOf(db6Var.e));
            return db6Var;
        }
        if (i == 5) {
            db6Var.e = oj7.s1(i2).n4.u3.f();
            db6Var.f = oj7.s1(i2).n4.v3.f();
            db6Var.a = R.drawable.msg_limit_groups;
            db6Var.b = ki6.a0("LimitReachedCommunities", null, 2131748690, Integer.valueOf(db6Var.e), Integer.valueOf(db6Var.f));
            db6Var.c = ki6.a0("LimitReachedCommunitiesPremium", null, 2131748688, Integer.valueOf(db6Var.f));
            db6Var.d = ki6.a0("LimitReachedCommunitiesLocked", null, 2131748689, Integer.valueOf(db6Var.e));
            return db6Var;
        }
        if (i == 6) {
            db6Var.e = 100;
            db6Var.f = uv7.d3;
            db6Var.a = R.drawable.msg_limit_folder;
            db6Var.b = ki6.a0("LimitReachedFileSize", null, 2131748681, "2 GB", "4 GB");
            db6Var.c = ki6.a0("LimitReachedFileSizePremium", null, 2131748679, "4 GB");
            db6Var.d = ki6.a0("LimitReachedFileSizeLocked", null, 2131748680, "2 GB");
            return db6Var;
        }
        if (i == 7) {
            db6Var.e = 3;
            db6Var.f = 4;
            db6Var.a = R.drawable.msg_limit_accounts;
            db6Var.b = ki6.a0("LimitReachedAccounts", null, 2131748695, 3, Integer.valueOf(db6Var.f));
            db6Var.c = ki6.a0("LimitReachedAccountsPremium", null, 2131748694, Integer.valueOf(db6Var.f));
            db6Var.d = ki6.a0("LimitReachedAccountsPremium", null, 2131748694, Integer.valueOf(db6Var.e));
            return db6Var;
        }
        if (i == 11) {
            db6Var.e = 0;
            db6Var.f = 0;
            db6Var.a = R.drawable.msg_limit_links;
            db6Var.b = ki6.a0("LimitReachedAccounts", null, 2131748695, 0, Integer.valueOf(db6Var.f));
            db6Var.c = "";
            db6Var.d = "";
            return db6Var;
        }
        if (i == 14) {
            db6Var.e = oj7.s1(i2).n4.E1.f();
            db6Var.f = oj7.s1(i2).n4.F1.f();
            db6Var.a = R.drawable.msg_limit_stories;
            db6Var.b = ki6.H(',', "LimitReachedStoriesCount2First", db6Var.e) + "\n" + ki6.H(',', "LimitReachedStoriesCount2Second", db6Var.f);
            db6Var.c = ki6.H(',', "LimitReachedStoriesCount2Premium", db6Var.f);
            db6Var.d = ki6.H(',', "LimitReachedStoriesCount2Premium", db6Var.e);
            return db6Var;
        }
        if (i == 15) {
            db6Var.e = oj7.s1(i2).n4.I1.f();
            db6Var.f = oj7.s1(i2).n4.J1.f();
            db6Var.a = R.drawable.msg_limit_stories;
            db6Var.b = ki6.a0("LimitReachedStoriesWeekly", null, 2131748647, Integer.valueOf(db6Var.e), Integer.valueOf(db6Var.f));
            db6Var.c = ki6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748646, Integer.valueOf(db6Var.f));
            db6Var.d = ki6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748646, Integer.valueOf(db6Var.e));
            return db6Var;
        }
        if (i == 16) {
            db6Var.e = oj7.s1(i2).n4.K1.f();
            db6Var.f = oj7.s1(i2).n4.L1.f();
            db6Var.a = R.drawable.msg_limit_stories;
            db6Var.b = ki6.a0("LimitReachedStoriesMonthly", null, 2131748649, Integer.valueOf(db6Var.e), Integer.valueOf(db6Var.f));
            db6Var.c = ki6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748648, Integer.valueOf(db6Var.f));
            db6Var.d = ki6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748648, Integer.valueOf(db6Var.e));
            return db6Var;
        }
        if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return db6Var;
        }
        db6Var.e = oj7.s1(i2).n4.K1.f();
        db6Var.f = oj7.s1(i2).n4.L1.f();
        db6Var.a = R.drawable.filled_limit_boost;
        db6Var.b = ki6.a0("LimitReachedStoriesMonthly", null, 2131748649, Integer.valueOf(db6Var.e), Integer.valueOf(db6Var.f));
        db6Var.c = ki6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748648, Integer.valueOf(db6Var.f));
        db6Var.d = ki6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748648, Integer.valueOf(db6Var.e));
        return db6Var;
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
        eb6 eb6Var = new eb6(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
        eb6Var.m1(ii1Var);
        eb6Var.l1(tL_premium_boostsStatus, true);
        eb6Var.n1(j);
        if (z) {
            eVar.showDialog(eb6Var);
        } else {
            eb6Var.show();
        }
    }

    @Override // wz0
    public final fg9 B0(gg9 gg9Var) {
        return new wa6(this);
    }

    @Override // wz0
    public final CharSequence E0() {
        int i = this.Y1;
        if (i == 11) {
            return ki6.M0(2131752367, null);
        }
        if (i == 34) {
            return ki6.M0(2131752597, null);
        }
        if (i == 35) {
            return ki6.M0(2131743432, null);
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
                return ki6.M0(2131743432, null);
            case 19:
            case uv7.S /* 30 */:
                return ki6.M0(d1() ? 2131753612 : 2131753650, null);
            case 31:
                return ki6.M0(2131753587, null);
            case 32:
                return ki6.M0(2131753612, null);
            default:
                return ki6.M0(2131748696, null);
        }
    }

    @Override // wz0
    public final void K0(pwa pwaVar) {
        int i;
        Context context = pwaVar.getContext();
        o61 o61Var = new o61(this.H0, context, true);
        this.x2 = o61Var;
        o61Var.setFlickeringLoading(true);
        this.x2.i(ki6.M0(2131753651, null), false, true);
        byte b = 2;
        this.x2.setOnClickListener(new ma6(this, b));
        sa6 sa6Var = new sa6(this, context, this.H0);
        this.v2 = sa6Var;
        v9f.b(sa6Var, 0.02f, 1.2f);
        if (!this.o1 && (i = this.Y1) != 18) {
            byte b2 = 20;
            if (i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                wb wbVar = new wb(b2, context, this);
                this.C2 = wbVar;
                izb.h(gyb.b5, this.H0, wbVar);
                pwaVar.addView(this.C2, l3f.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        }
        sa6 sa6Var2 = this.v2;
        float f = (this.s0 / bm.p) + 16.0f;
        pwaVar.addView(sa6Var2, l3f.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = bm.M(72.0f);
        gg9 gg9Var = this.j1;
        gg9Var.setPadding(0, 0, 0, M);
        gg9Var.setClipToPadding(false);
        gg9Var.setClipChildren(false);
        gg9Var.setOnItemClickListener(new al4(this, (byte) 10));
        gg9Var.setOnItemLongClickListener(new pa6(this, b));
        this.v2.w.setOnClickListener(new hy5(this, context, (byte) 6));
        this.v2.h.setOnClickListener(new ma6(this, (byte) 3));
        this.A2 = new kf9(gg9Var, true);
    }

    public final void T0(final fh6 fh6Var, boolean z) {
        if (!fh6Var.a() || z) {
            final byte b = 1;
            fh6Var.setLoading(true);
            oj7.s1(this.a).G0();
            long j = this.R1;
            int i = this.T1.g;
            final byte b2 = 0;
            xo0.a(-j, Arrays.asList(Integer.valueOf(i)), new cnc(this) { // from class: ra6
                public final /* synthetic */ eb6 b;

                {
                    this.b = this;
                }

                @Override // cnc
                public final void a(Object obj) {
                    byte b3 = b2;
                    fh6 fh6Var2 = fh6Var;
                    eb6 eb6Var = this.b;
                    switch (b3) {
                        case 0:
                            oj7.s1(eb6Var.a).G0().a(eb6Var.R1, new rd(eb6Var, fh6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    bm.g3(new d86(eb6Var, fh6Var2, (byte) 3), intValue * 1000);
                                    break;
                                } else {
                                    ho0.g(intValue);
                                }
                            }
                            fh6Var2.setLoading(false);
                            break;
                    }
                }
            }, new cnc(this) { // from class: ra6
                public final /* synthetic */ eb6 b;

                {
                    this.b = this;
                }

                @Override // cnc
                public final void a(Object obj) {
                    byte b3 = b;
                    fh6 fh6Var2 = fh6Var;
                    eb6 eb6Var = this.b;
                    switch (b3) {
                        case 0:
                            oj7.s1(eb6Var.a).G0().a(eb6Var.R1, new rd(eb6Var, fh6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    bm.g3(new d86(eb6Var, fh6Var2, (byte) 3), intValue * 1000);
                                    break;
                                } else {
                                    ho0.g(intValue);
                                }
                            }
                            fh6Var2.setLoading(false);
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
        oj7 s1 = oj7.s1(i);
        long j2 = -j;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j2));
        if (TextUtils.isEmpty(bf2.K(M0, false))) {
            return g37.n(j2, "https://t.me/boost/?c=");
        }
        return "https://t.me/boost/" + bf2.K(M0, false);
    }

    public final String X0(boolean z) {
        String str;
        int i;
        if (this.Y1 == 32) {
            TLRPC.Chat Z0 = Z0();
            TLRPC.ChatFull N0 = oj7.s1(this.a).N0(-this.R1);
            return ki6.G(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), "BoostingRemoveRestrictionsSubtitle", Z0 == null ? "" : Z0.title);
        }
        TLRPC.Chat M0 = oj7.s1(this.a).M0(Long.valueOf(-this.R1));
        if (M0 == null) {
            str = ki6.M0(d1() ? 2131754872 : 2131754900, null);
        } else {
            str = M0.title;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        boolean z2 = tL_premium_boostsStatus.boosts == tL_premium_boostsStatus.current_level_boosts;
        if (e1() && this.S1.next_level_boosts != 0 && z) {
            i = d1() ? 2131749141 : 2131752318;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.S1;
            int i2 = tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts;
            return ki6.a0(null, null, i, str, ki6.G(i2, "MoreBoosts", Integer.valueOf(i2)));
        }
        if (z2 && this.T1.d) {
            if (this.S1.level == 1) {
                return ki6.a0(null, null, d1() ? 2131749214 : 2131752418, new Object[0]);
            }
            return ki6.a0(null, null, d1() ? 2131749213 : 2131752417, Integer.valueOf(this.S1.level), ki6.G(this.S1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.T1.d;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus3 = this.S1;
        if (z3) {
            if (tL_premium_boostsStatus3.level == 0) {
                i = d1() ? 2131749141 : 2131752318;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus4 = this.S1;
                int i3 = tL_premium_boostsStatus4.next_level_boosts - tL_premium_boostsStatus4.boosts;
                return ki6.a0(null, null, i, str, ki6.G(i3, "MoreBoosts", Integer.valueOf(i3)));
            }
            if (tL_premium_boostsStatus3.next_level_boosts == 0) {
                return ki6.a0(null, null, d1() ? 2131749213 : 2131752417, Integer.valueOf(this.S1.level), ki6.G(this.S1.level + 1, "BoostStories", new Object[0]));
            }
            i = d1() ? 2131749141 : 2131752318;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus5 = this.S1;
            int i4 = tL_premium_boostsStatus5.next_level_boosts - tL_premium_boostsStatus5.boosts;
            return ki6.a0(null, null, i, str, ki6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        if (tL_premium_boostsStatus3.level == 0) {
            i = d1() ? 2131749141 : 2131752318;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus6 = this.S1;
            int i5 = tL_premium_boostsStatus6.next_level_boosts - tL_premium_boostsStatus6.boosts;
            return ki6.a0(null, null, i, str, ki6.G(i5, "MoreBoosts", Integer.valueOf(i5)));
        }
        if (tL_premium_boostsStatus3.next_level_boosts == 0) {
            return ki6.a0(null, null, d1() ? 2131749213 : 2131752417, Integer.valueOf(this.S1.level), ki6.G(this.S1.level + 1, "BoostStories", new Object[0]));
        }
        i = d1() ? 2131749141 : 2131752318;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus7 = this.S1;
        int i6 = tL_premium_boostsStatus7.next_level_boosts - tL_premium_boostsStatus7.boosts;
        return ki6.a0(null, null, i, str, ki6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
    }

    public final String Y0() {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        if (tL_premium_boostsStatus.next_level_boosts == 0) {
            return ki6.a0("BoostsMaxLevelReached", null, 2131753145, new Object[0]);
        }
        if (tL_premium_boostsStatus.level > 0 && !this.T1.d) {
            return ki6.M0(d1() ? 2131753612 : 2131753650, null);
        }
        boolean z = this.V1;
        int i = this.Y1;
        if (!z) {
            if (i == 32) {
                return ki6.M0(d1() ? 2131753612 : 2131753650, null);
            }
            if (this.T1.d) {
                return ki6.M0(d1() ? 2131742296 : 2131742298, null);
            }
            return ki6.M0(d1() ? 2131753514 : 2131753515, null);
        }
        if (i == 32) {
            return ki6.M0(d1() ? 2131753612 : 2131753650, null);
        }
        TLRPC.Chat M0 = oj7.s1(this.a).M0(Long.valueOf(-this.R1));
        if (this.T1.d) {
            return ki6.a0("YouBoostedChannel2", null, 2131742297, M0.title);
        }
        return ki6.M0(d1() ? 2131753612 : 2131753650, null);
    }

    public final TLRPC.Chat Z0() {
        return oj7.s1(this.a).M0(Long.valueOf(-this.R1));
    }

    public final boolean c1() {
        int i = this.Y1;
        return i == 19 || i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 27 || i == 28 || i == 23 || i == 30 || i == 35;
    }

    public final boolean d1() {
        return !bf2.V(oj7.s1(this.a).M0(Long.valueOf(-this.R1)));
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull N0;
        if (i != uv7.Y2) {
            if (i != uv7.X2) {
                if (i == uv7.W2) {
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
            if (this.Y1 == 32 && (N0 = oj7.s1(this.a).N0(-this.R1)) != null) {
                N0.boosts_applied += intValue;
            }
            f1();
            l1(tL_premium_boostsStatus, this.V1);
            ii1 ii1Var = this.T1;
            ii1Var.m = this.S1.next_level_boosts <= 0;
            ii1Var.l = true;
            ii1Var.a(tL_premium_myBoosts);
            if (h1()) {
                e41 Q = new m41(this.c, this.H0).Q(R.raw.ic_boosts_replace, 30, ki6.G(intValue, "BoostingReassignedFromPlural", ki6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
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
        zlb zlbVar = zlb.H2;
        if (!booleanValue) {
            if (zlbVar == null || !zlbVar.d) {
                dismiss();
                ho0.f(LaunchActivity.Q(), chat, false);
                return;
            }
            gw1 da = gw1.da(-chat.id);
            LaunchActivity.Q().presentFragment(da, false, false);
            zlb.w();
            dismiss();
            ho0.f(da, chat, false);
            return;
        }
        if (zlbVar != null && zlbVar.d) {
            gw1 da2 = gw1.da(-chat.id);
            LaunchActivity.Q().presentFragment(da2, false, false);
            zlb.w();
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
        bb6 bb6Var = this.o2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        int i = tL_premium_boostsStatus.boosts;
        int i2 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.current_level_boosts;
        bb6Var.b++;
        bb6Var.a = q4f.a((i - r2) / i2, 0.0f, 1.0f);
        bb6Var.a0 = true;
        bb6Var.b0 = bb6Var.n;
        bb6Var.j(i, true);
        bb6Var.J.requestLayout();
        bb6Var.requestLayout();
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
        uv7 f6 = uv7.f(this.a);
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
        f6.m(uv7.s3, tL_premium_boostsStatus, ii1Var2, Long.valueOf(this.R1));
        o61 o61Var = this.J2;
        if (o61Var != null) {
            TLRPC.ChatFull N0 = oj7.s1(this.a).N0(-this.R1);
            int max = Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0);
            if (max == 0) {
                uv7.f(this.a).m(uv7.r3, new Object[0]);
                dismiss();
                return false;
            }
            o61Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new j7(b));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.U1, transitionSet);
        cb6 cb6Var = this.U1;
        vn0 vn0Var = cb6Var.c;
        int indexOfChild = cb6Var.indexOfChild(cb6Var.b);
        eb6 eb6Var = cb6Var.e;
        if (eb6Var.V1) {
            int indexOfChild2 = cb6Var.indexOfChild(cb6Var.d);
            cb6Var.removeView(cb6Var.d);
            cb6Var.d.removeView(cb6Var.a);
            cb6Var.d.removeView(vn0Var);
            LinearLayout linearLayout = new LinearLayout(cb6Var.getContext());
            cb6Var.d = linearLayout;
            linearLayout.setOrientation(0);
            cb6Var.d.setWeightSum(1.0f);
            cb6Var.d.addView(cb6Var.a, l3f.p(-2, -2, 1.0f, 0));
            cb6Var.d.addView(vn0Var, l3f.t(-2, -2, 48, 0, 2, 0, 0));
            cb6Var.addView(cb6Var.d, indexOfChild2, l3f.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = cb6Var.indexOfChild(cb6Var.a);
            cb6Var.removeView(cb6Var.a);
            TextView textView = new TextView(cb6Var.getContext());
            cb6Var.a = textView;
            textView.setTypeface(bm.o());
            cb6Var.a.setTextSize(1, 20.0f);
            izb.X(cb6Var.a, gyb.A6, eb6Var.H0);
            cb6Var.a.setGravity(17);
            cb6Var.addView(cb6Var.a, indexOfChild3, l3f.t(-2, -2, 1, 0, 22, 0, 0));
        }
        cb6Var.removeView(cb6Var.b);
        TextView textView2 = new TextView(cb6Var.getContext());
        cb6Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = cb6Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), cb6Var.b.getLineSpacingMultiplier() * 1.1f);
        cb6Var.b.setGravity(1);
        izb.X(cb6Var.b, gyb.A6, eb6Var.H0);
        cb6Var.addView(cb6Var.b, indexOfChild, l3f.t(-2, -2, 1, 24, -2, 24, 17));
        this.U1.a.setText(Y0());
        TextView textView4 = this.U1.b;
        gs gsVar = oj7.s1(this.a).n4;
        boolean d1 = d1();
        int i6 = this.Y1;
        String str = null;
        if (i6 == 20) {
            str = ki6.a0(null, null, d1 ? 2131749139 : 2131752315, Integer.valueOf(V0()));
        } else if (i6 == 24) {
            str = ki6.a0(null, null, d1 ? 2131749135 : 2131752312, Integer.valueOf(V0()));
        } else if (i6 == 29) {
            str = ki6.a0(null, null, 2131749138, Integer.valueOf(gsVar.m2.f()));
        } else if (i6 == 30) {
            str = ki6.a0(null, null, 2131752309, Integer.valueOf(gsVar.c2.f()));
        } else if (i6 == 35) {
            str = ki6.a0(null, null, 2131752316, Integer.valueOf(gsVar.d2.f()));
        } else if (i6 == 25) {
            if (d1) {
                f5 = gsVar.l2.f();
                i5 = 2131749136;
            } else {
                f5 = gsVar.g2.f();
                i5 = 2131752313;
            }
            str = ki6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i6 == 26) {
            if (d1) {
                f4 = gsVar.l2.f();
                i4 = 2131749131;
            } else {
                f4 = gsVar.g2.f();
                i4 = 2131752307;
            }
            str = ki6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i6 == 27) {
            str = ki6.a0(null, null, d1 ? 2131749133 : 2131752310, Integer.valueOf(gsVar.e2.f()));
        } else if (i6 == 28) {
            if (d1) {
                f3 = gsVar.n2.f();
                i3 = 2131749134;
            } else {
                f3 = gsVar.f2.f();
                i3 = 2131752311;
            }
            str = ki6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i6 == 22) {
            if (d1) {
                f2 = gsVar.k2.f();
                i2 = 2131749132;
            } else {
                f2 = gsVar.o2.f();
                i2 = 2131752308;
            }
            str = ki6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i6 == 23) {
            if (d1) {
                f = gsVar.h2.f();
                i = 2131749137;
            } else {
                f = gsVar.p2.f();
                i = 2131752314;
            }
            str = ki6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = X0(false);
        }
        textView4.setText(bm.V2(str));
        q1();
        rn4 rn4Var = this.G2;
        rn4Var.c(false);
        try {
            rn4Var.performHapticFeedback(3);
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
        String G = ki6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        de deVar = alertDialog$Builder.a;
        deVar.S = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.m2;
            int i = this.a;
            if (z) {
                deVar.U = bm.V2(ki6.a0("RevokeLinkAlertChannel", null, 2131745660, oj7.s1(i).P2 + "/" + bf2.K(chat, false), chat.title));
            } else {
                deVar.U = bm.V2(ki6.a0("RevokeLinkAlert", null, 2131745661, oj7.s1(i).P2 + "/" + bf2.K(chat, false), chat.title));
            }
        } else if (this.m2) {
            deVar.U = bm.V2(ki6.a0("RevokeLinksAlertChannel", null, 2131745657, new Object[0]));
        } else {
            deVar.U = bm.V2(ki6.a0("RevokeLinksAlert", null, 2131745658, new Object[0]));
        }
        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        alertDialog$Builder.j(ki6.M0(2131745663, null), new v64(this, arrayList, (byte) 18));
        deVar.show();
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            izb.X(textView, gyb.k7, this.H0);
        }
    }

    public final void k1(HashMap hashMap) {
        String str;
        HashMap hashMap2 = hashMap;
        if (TextUtils.isEmpty(this.M2)) {
            TLRPC.ChatFull N0 = oj7.s1(this.a).N0(this.F2.id);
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
            long M1 = oj7.s1(this.a).M1(user.id);
            if (M1 <= 0) {
                M1 = si3.j(oj7.s1(this.a).P2(user.id));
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
            rga b = rga.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.S = longValue;
            tga.B(this.a).q0(b);
            if (b.S > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            bm.f3(new oa6(this, (byte) 2));
        }
        dismiss();
    }

    @Override // vy0
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.K2 || (u0 = gyb.u0(gyb.b5, this.H0)) == this.F0) {
                return;
            }
            this.F0 = u0;
            this.K2 = u0;
            t0(u0);
        } catch (Exception e) {
            cg4.g(e, true);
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
        if ((i2 == 11 || i2 == 34) && !oj7.s1(this.a).N3()) {
            if (((arrayList3 == null || arrayList3.isEmpty()) && (arrayList2 == null || arrayList2.size() < this.s2.size())) || arrayList3 == null || arrayList2 == null) {
                return;
            }
            if (!(arrayList3.size() == 1 && arrayList2.size() == 1) && arrayList2.size() < arrayList3.size()) {
                return;
            }
            sa6 sa6Var = this.v2;
            if (sa6Var != null && sa6Var.getParent() != null) {
                ((ViewGroup) this.v2.getParent()).removeView(this.v2);
            }
            wb wbVar = this.C2;
            if (wbVar != null && wbVar.getParent() != null) {
                ((ViewGroup) this.C2.getParent()).removeView(this.C2);
            }
            gg9 gg9Var = this.j1;
            if (gg9Var != null) {
                gg9Var.setPadding(0, 0, 0, 0);
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.f(this.a).b(this, uv7.Y2);
        uv7.f(this.a).b(this, uv7.X2);
        uv7.f(this.a).b(this, uv7.W2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.a).n(this, uv7.Y2);
        uv7.f(this.a).n(this, uv7.X2);
        uv7.f(this.a).n(this, uv7.W2);
    }

    public final void p1() {
        int i;
        this.l2 = new ArrayList();
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.S1;
        int i2 = tL_premium_boostsStatus != null ? tL_premium_boostsStatus.level + 1 : 1;
        if (this.Y1 == 31) {
            i2 = 1;
        }
        oj7 s1 = oj7.s1(this.a);
        gs gsVar = s1.n4;
        ej7 ej7Var = s1.H3;
        int max = Math.max(10, ej7Var != null ? ej7Var.e(d1()) : 0);
        ej7 ej7Var2 = s1.I3;
        int max2 = Math.max(max, ej7Var2 != null ? ej7Var2.e(d1()) : 0);
        int max3 = d1() ? Math.max(Math.max(Math.max(Math.max(Math.max(max2, gsVar.i2.f()), gsVar.k2.f()), gsVar.h2.f()), gsVar.l2.f()), gsVar.n2.f()) : Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max2, gsVar.e2.f()), gsVar.f2.f()), gsVar.g2.f()), gsVar.o2.f()), gsVar.p2.f()), gsVar.c2.f()), gsVar.d2.f());
        ArrayList arrayList = null;
        while (i2 <= max3) {
            boolean d1 = d1();
            ArrayList arrayList2 = new ArrayList();
            oj7 s12 = oj7.s1(this.a);
            gs gsVar2 = s12.n4;
            if (!d1 && i2 >= gsVar2.d2.f()) {
                arrayList2.add(ya6.a(R.drawable.menu_feature_translate, 2131753647));
            }
            ya6 b = ya6.b(R.drawable.menu_feature_stories, i2, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!d1) {
                ya6 b2 = ya6.b(R.drawable.menu_feature_reactions, i2, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            ej7 ej7Var3 = s12.H3;
            int a = ej7Var3 != null ? ej7Var3.a(i2, false) : 0;
            ej7 ej7Var4 = s12.I3;
            int a2 = ej7Var4 != null ? ej7Var4.a(i2, d1) : 0;
            if (!d1 && a > 0) {
                arrayList2.add(ya6.b(R.drawable.menu_feature_color_name, 7, "BoostFeatureNameColor"));
            }
            if (!d1 && a > 0) {
                arrayList2.add(ya6.b(R.drawable.menu_feature_links, a, "BoostFeatureReplyColor"));
            }
            if (!d1 && i2 >= gsVar2.e2.f()) {
                arrayList2.add(ya6.a(R.drawable.menu_feature_links2, 2131753620));
            }
            if (a2 > 0) {
                arrayList2.add(ya6.b(R.drawable.menu_feature_color_profile, a2, d1 ? "BoostFeatureProfileColorGroup" : "BoostFeatureProfileColor"));
            }
            if (d1 && i2 >= gsVar2.m2.f()) {
                arrayList2.add(ya6.a(R.drawable.menu_feature_pack, 2131753638));
            }
            if (d1 ? i2 >= gsVar2.n2.f() : i2 >= gsVar2.f2.f()) {
                arrayList2.add(ya6.a(R.drawable.menu_feature_cover, d1 ? 2131753624 : 2131753625));
            }
            if (d1 && i2 >= gsVar2.i2.f()) {
                arrayList2.add(ya6.a(R.drawable.menu_feature_voice, 2131753615));
            }
            if (d1 ? i2 >= gsVar2.l2.f() : i2 >= gsVar2.g2.f()) {
                arrayList2.add(new ya6(R.drawable.menu_feature_status, 2131753634, -1, "1000+", null));
            }
            if (d1 ? i2 >= gsVar2.k2.f() : i2 >= gsVar2.o2.f()) {
                arrayList2.add(ya6.b(R.drawable.menu_feature_wallpaper, 8, d1 ? "BoostFeatureBackgroundGroup" : "BoostFeatureBackground"));
            }
            if (d1 ? i2 >= gsVar2.h2.f() : i2 >= gsVar2.p2.f()) {
                arrayList2.add(ya6.a(R.drawable.menu_feature_custombg, d1 ? 2131753639 : 2131753640));
            }
            if (!d1 && i2 >= gsVar2.c2.f()) {
                arrayList2.add(ya6.a(R.drawable.menu_feature_noads, 2131753616));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (0; i < arrayList.size(); i + 1) {
                    ya6 ya6Var = (ya6) arrayList.get(i);
                    ya6 ya6Var2 = (ya6) arrayList2.get(i);
                    int i3 = ya6Var.e;
                    i = (ya6Var2 != null && ((ya6Var.f && i3 > 2) || (ya6Var.a == ya6Var2.a && ya6Var.b == ya6Var2.b && TextUtils.equals(ya6Var.c, ya6Var2.c) && TextUtils.equals(ya6Var.d, ya6Var2.d) && i3 == ya6Var2.e))) ? i + 1 : 0;
                }
                i2++;
            }
            ArrayList arrayList3 = this.l2;
            arrayList3.add(new xa6(i2, arrayList3.isEmpty()));
            this.l2.addAll(arrayList2);
            arrayList = arrayList2;
            i2++;
        }
    }

    public final void q1() {
        String str = null;
        if (this.a2) {
            this.v2.c(ki6.M0(2131748851, null), false, false);
            return;
        }
        int i = this.Y1;
        if (i != 19 && i != 32 && !e1()) {
            HashSet hashSet = this.p2;
            if (i != 11 && i != 34) {
                if (hashSet.size() <= 0) {
                    sa6 sa6Var = this.v2;
                    sa6Var.r = false;
                    sa6Var.d(true);
                    return;
                } else {
                    if (i == 2) {
                        str = ki6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i == 5) {
                        str = ki6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.v2.c(str, true, true);
                    return;
                }
            }
            sa6 sa6Var2 = this.v2;
            if (sa6Var2.J == null) {
                v03 v03Var = new v03(sa6Var2.getContext(), null);
                sa6Var2.J = v03Var;
                v03Var.setGravity(3);
                v03 v03Var2 = sa6Var2.J;
                int i2 = gyb.xi;
                int i3 = gyb.Bi;
                u03 u03Var = v03Var2.a;
                u03Var.u = i2;
                u03Var.v = i3;
                u03Var.b = 0.8f;
                sa6Var2.setClipChildren(false);
                sa6Var2.addView(sa6Var2.J, l3f.e(-1, 24, 16));
            }
            if (this.P1) {
                int size = hashSet.size();
                sa6 sa6Var3 = this.v2;
                if (size > 0) {
                    sa6Var3.c(ki6.M0(2131745253, null), true, true);
                } else {
                    sa6Var3.c(ki6.M0(2131754550, null), true, true);
                }
            } else {
                this.v2.c(ki6.M0(2131752000, null), true, true);
            }
            this.v2.J.a.c(hashSet.size(), true);
            this.v2.invalidate();
            return;
        }
        ii1 ii1Var = this.T1;
        boolean z = ii1Var.a;
        if ((z || ii1Var.b) && !ii1Var.l && !ii1Var.d) {
            boolean z2 = ii1Var.m;
            sa6 sa6Var4 = this.v2;
            if (z2) {
                sa6Var4.c(ki6.M0(2131747473, null), true, true);
                return;
            } else {
                sa6Var4.r = false;
                sa6Var4.d(true);
                return;
            }
        }
        o61 o61Var = this.J2;
        if (z) {
            boolean k = xo0.k();
            sa6 sa6Var5 = this.v2;
            if (k) {
                sa6Var5.c(ki6.M0(2131753578, null), true, true);
            } else {
                sa6Var5.c(ki6.M0(d1() ? 2131753612 : 2131753650, null), true, true);
            }
            this.x2.i(ki6.M0(2131753651, null), true, true);
            if (o61Var != null) {
                o61Var.i(ki6.M0(2131753612, null), true, true);
                return;
            }
            return;
        }
        if (ii1Var.m) {
            this.x2.i(ki6.M0(2131747473, null), true, true);
            if (o61Var != null) {
                o61Var.i(ki6.M0(2131747473, null), true, true);
            }
            this.v2.c(ki6.M0(2131747473, null), true, true);
            return;
        }
        if (xo0.k()) {
            if (o61Var != null) {
                o61Var.i(ki6.M0(2131753612, null), true, true);
            }
            this.x2.i(ki6.M0(2131753651, null), true, true);
            this.v2.c(ki6.M0(2131753578, null), true, true);
            return;
        }
        if (o61Var != null) {
            o61Var.i(ki6.M0(2131747473, null), true, true);
        }
        this.x2.i(ki6.M0(2131747473, null), true, true);
        this.v2.c(ki6.M0(2131747473, null), true, true);
    }

    public final void r1() {
        String M0;
        if (this.a2) {
            this.v2.c(ki6.M0(2131748851, null), false, false);
            return;
        }
        int i = this.Y1;
        if (i == 19 || i == 32 || e1()) {
            boolean k = xo0.k();
            sa6 sa6Var = this.v2;
            if (!k) {
                sa6Var.f.setText(ki6.M0(d1() ? 2131753612 : 2131753650, null));
                return;
            }
            jt8 jt8Var = sa6Var.f;
            ii1 ii1Var = this.T1;
            if (ii1Var == null || !ii1Var.d) {
                M0 = ki6.M0(d1() ? 2131753612 : 2131753650, null);
            } else {
                M0 = ki6.M0(2131753578, null);
            }
            jt8Var.setText(M0);
            ii1 ii1Var2 = this.T1;
            if (ii1Var2 == null || !ii1Var2.m) {
                return;
            }
            this.v2.f.setText(ki6.M0(2131747473, null));
            return;
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new ip2(R.drawable.msg_copy_filled, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) ki6.M0(2131751721, null));
            this.v2.f.setText(spannableStringBuilder);
            return;
        }
        if (ilc.h(this.a).p() || oj7.s1(this.a).N3() || this.E2) {
            this.v2.f.setText(ki6.M0(2131747473, null));
            sa6 sa6Var2 = this.v2;
            sa6Var2.E.p = null;
            sa6Var2.G.setVisibility(8);
            return;
        }
        this.v2.f.setText(ki6.M0(2131748920, null));
        db6 db6Var = this.D2;
        if (db6Var == null) {
            sa6 sa6Var3 = this.v2;
            sa6Var3.E.p = null;
            sa6Var3.G.setVisibility(8);
            return;
        }
        int i2 = db6Var.e;
        int i3 = i2 + 1;
        int i4 = db6Var.f;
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
        sa6 sa6Var4 = this.v2;
        sa6Var4.E.p = null;
        sa6Var4.G.setVisibility(8);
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
                if (oj7.s1(this.a).n4.X1.f) {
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
                        if (!oj7.s1(this.a).N3()) {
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
