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
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.tlgen.TLMethod_channels_getInactiveChannels;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class rh6 extends k11 implements f38 {
    public static final /* synthetic */ int Q2 = 0;
    public f81 A2;
    public Runnable B2;
    public boolean C2;
    public zn9 D2;
    public final e E2;
    public wb F2;
    public qh6 G2;
    public boolean H2;
    public TLRPC.Chat I2;
    public final ps4 J2;
    public Runnable K2;
    public int L2;
    public final f81 M2;
    public int N2;
    public int O2;
    public String P2;
    public int R1;
    public boolean S1;
    public int T1;
    public long U1;
    public TL_stories.TL_premium_boostsStatus V1;
    public ak1 W1;
    public ph6 X1;
    public boolean Y1;
    public boolean Z1;
    public eg2 a2;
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
    public oh6 r2;
    public final HashSet s2;
    public final ArrayList t2;
    public final ArrayList u2;
    public ArrayList v2;
    public ArrayList w2;
    public ArrayList x2;
    public fh6 y2;
    public final TextView z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh6(int i, int i2, h8c h8cVar, Context context, e eVar) {
        super(context, eVar, false, c1(i), h8cVar);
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
        F(l8c.u0(l8c.b5, this.K0));
        this.N2 = this.I0;
        this.E2 = eVar;
        this.a = i2;
        this.b2 = i;
        S0();
        t1();
        byte b2 = 1;
        byte b3 = 2;
        if (i == 2) {
            this.C2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new ah6(this, b));
        } else if (i == 5) {
            this.C2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_channels_getInactiveChannels(), new ah6(this, b3));
        }
        s1();
        if (i == 32 || d1()) {
            ps4 ps4Var = new ps4(getContext());
            this.J2 = ps4Var;
            this.c.addView(ps4Var, mgf.c(-1.0f, -1));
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
            textView.setTypeface(cn.o());
            textView.setText(this.y2.getTextView().getText());
            n9c.X(textView, l8c.Bi, h8cVar);
            textView.setOnClickListener(new zg6(this, b));
            int M = cn.M(8.0f);
            int i3 = l8c.xi;
            int u0 = l8c.u0(i3, h8cVar);
            int i4 = l8c.X5;
            int p = or2.p(l8c.u0(i4, h8cVar), j38.E1);
            l4a h0 = l8c.h0(M, M, M, M, u0, p, p);
            j9c M2 = n9c.M(i3);
            j9c g = n9c.g(i4, j38.E1);
            textView.setBackground(h0);
            n9c.j(textView, h0, M2, g, h8cVar);
        }
        if (i == 32) {
            ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            f81 f81Var = new f81(h8cVar, context, true);
            this.M2 = f81Var;
            f81Var.k();
            f81Var.i(xo6.M0(2131753580, null), false, true);
            f81Var.setOnClickListener(new zg6(this, b2));
            this.b.addView(f81Var, mgf.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new bh6(this, (byte) 3));
        }
        if (i == 19 || i == 18) {
            this.b.post(new bh6(this, (byte) 4));
        }
    }

    public static qh6 b1(int i, int i2) {
        qh6 qh6Var = new qh6();
        qh6Var.a = 0;
        qh6Var.d = null;
        qh6Var.e = null;
        qh6Var.f = null;
        qh6Var.b = 0;
        qh6Var.c = 0;
        if (i == 0) {
            qh6Var.b = pq7.v1(i2).r4.s1.f();
            qh6Var.c = pq7.v1(i2).r4.t1.f();
            qh6Var.a = R.drawable.msg_limit_pin;
            qh6Var.d = xo6.a0("LimitReachedPinDialogs", null, 2131748590, Integer.valueOf(qh6Var.b), Integer.valueOf(qh6Var.c));
            qh6Var.e = xo6.a0("LimitReachedPinDialogsPremium", null, 2131748588, Integer.valueOf(qh6Var.c));
            qh6Var.f = xo6.a0("LimitReachedPinDialogsLocked", null, 2131748589, Integer.valueOf(qh6Var.b));
            return qh6Var;
        }
        if (i == 33) {
            qh6Var.b = pq7.v1(i2).r4.w2.f();
            qh6Var.c = pq7.v1(i2).r4.x2.f();
            qh6Var.a = R.drawable.msg_limit_pin;
            qh6Var.d = xo6.a0(null, null, 2131748587, Integer.valueOf(qh6Var.b), Integer.valueOf(qh6Var.c));
            qh6Var.e = xo6.a0(null, null, 2131748585, Integer.valueOf(qh6Var.c));
            qh6Var.f = xo6.a0(null, null, 2131748586, Integer.valueOf(qh6Var.b));
            return qh6Var;
        }
        if (i == 2) {
            qh6Var.b = pq7.v1(i2).r4.w3.f();
            qh6Var.c = pq7.v1(i2).r4.u1.f();
            qh6Var.a = R.drawable.msg_limit_links;
            qh6Var.d = xo6.a0("LimitReachedPublicLinks", null, 2131748583, Integer.valueOf(qh6Var.b), Integer.valueOf(qh6Var.c));
            qh6Var.e = xo6.a0("LimitReachedPublicLinksPremium", null, 2131748581, Integer.valueOf(qh6Var.c));
            qh6Var.f = xo6.a0("LimitReachedPublicLinksLocked", null, 2131748582, Integer.valueOf(qh6Var.b));
            return qh6Var;
        }
        if (i == 12) {
            qh6Var.b = pq7.v1(i2).r4.J1.f();
            qh6Var.c = pq7.v1(i2).r4.I3.f();
            qh6Var.a = R.drawable.msg_limit_links;
            qh6Var.d = xo6.a0("LimitReachedFolderLinks", null, 2131748596, Integer.valueOf(qh6Var.b), Integer.valueOf(qh6Var.c));
            qh6Var.e = xo6.a0("LimitReachedFolderLinksPremium", null, 2131748594, Integer.valueOf(qh6Var.c));
            qh6Var.f = xo6.a0("LimitReachedFolderLinksLocked", null, 2131748595, Integer.valueOf(qh6Var.b));
            return qh6Var;
        }
        if (i == 13) {
            qh6Var.b = pq7.v1(i2).r4.S1.f();
            qh6Var.c = pq7.v1(i2).r4.J3.f();
            qh6Var.a = R.drawable.msg_limit_folder;
            qh6Var.d = xo6.a0("LimitReachedSharedFolders", null, 2131748579, Integer.valueOf(qh6Var.b), Integer.valueOf(qh6Var.c));
            qh6Var.e = xo6.a0("LimitReachedSharedFoldersPremium", null, 2131748577, Integer.valueOf(qh6Var.c));
            qh6Var.f = xo6.a0("LimitReachedSharedFoldersLocked", null, 2131748578, Integer.valueOf(qh6Var.b));
            return qh6Var;
        }
        if (i == 3) {
            qh6Var.b = pq7.v1(i2).r4.o1.f();
            qh6Var.c = pq7.v1(i2).r4.p1.f();
            qh6Var.a = R.drawable.msg_limit_folder;
            qh6Var.d = xo6.a0("LimitReachedFolders", null, 2131748593, Integer.valueOf(qh6Var.b), Integer.valueOf(qh6Var.c));
            qh6Var.e = xo6.a0("LimitReachedFoldersPremium", null, 2131748591, Integer.valueOf(qh6Var.c));
            qh6Var.f = xo6.a0("LimitReachedFoldersLocked", null, 2131748592, Integer.valueOf(qh6Var.b));
            return qh6Var;
        }
        if (i == 4) {
            qh6Var.b = pq7.v1(i2).r4.q1.f();
            qh6Var.c = pq7.v1(i2).r4.r1.f();
            qh6Var.a = R.drawable.msg_limit_chats;
            qh6Var.d = xo6.a0("LimitReachedChatInFolders", null, 2131748611, Integer.valueOf(qh6Var.b), Integer.valueOf(qh6Var.c));
            qh6Var.e = xo6.a0("LimitReachedChatInFoldersPremium", null, 2131748609, Integer.valueOf(qh6Var.c));
            qh6Var.f = xo6.a0("LimitReachedChatInFoldersLocked", null, 2131748610, Integer.valueOf(qh6Var.b));
            return qh6Var;
        }
        if (i == 5) {
            qh6Var.b = pq7.v1(i2).r4.A3.f();
            qh6Var.c = pq7.v1(i2).r4.B3.f();
            qh6Var.a = R.drawable.msg_limit_groups;
            qh6Var.d = xo6.a0("LimitReachedCommunities", null, 2131748608, Integer.valueOf(qh6Var.b), Integer.valueOf(qh6Var.c));
            qh6Var.e = xo6.a0("LimitReachedCommunitiesPremium", null, 2131748606, Integer.valueOf(qh6Var.c));
            qh6Var.f = xo6.a0("LimitReachedCommunitiesLocked", null, 2131748607, Integer.valueOf(qh6Var.b));
            return qh6Var;
        }
        if (i == 6) {
            qh6Var.b = 100;
            qh6Var.c = j38.d3;
            qh6Var.a = R.drawable.msg_limit_folder;
            qh6Var.d = xo6.a0("LimitReachedFileSize", null, 2131748599, "2 GB", "4 GB");
            qh6Var.e = xo6.a0("LimitReachedFileSizePremium", null, 2131748597, "4 GB");
            qh6Var.f = xo6.a0("LimitReachedFileSizeLocked", null, 2131748598, "2 GB");
            return qh6Var;
        }
        if (i == 7) {
            qh6Var.b = 3;
            qh6Var.c = 4;
            qh6Var.a = R.drawable.msg_limit_accounts;
            qh6Var.d = xo6.a0("LimitReachedAccounts", null, 2131748613, 3, Integer.valueOf(qh6Var.c));
            qh6Var.e = xo6.a0("LimitReachedAccountsPremium", null, 2131748612, Integer.valueOf(qh6Var.c));
            qh6Var.f = xo6.a0("LimitReachedAccountsPremium", null, 2131748612, Integer.valueOf(qh6Var.b));
            return qh6Var;
        }
        if (i == 11) {
            qh6Var.b = 0;
            qh6Var.c = 0;
            qh6Var.a = R.drawable.msg_limit_links;
            qh6Var.d = xo6.a0("LimitReachedAccounts", null, 2131748613, 0, Integer.valueOf(qh6Var.c));
            qh6Var.e = "";
            qh6Var.f = "";
            return qh6Var;
        }
        if (i == 14) {
            qh6Var.b = pq7.v1(i2).r4.K1.f();
            qh6Var.c = pq7.v1(i2).r4.L1.f();
            qh6Var.a = R.drawable.msg_limit_stories;
            qh6Var.d = xo6.H(',', "LimitReachedStoriesCount2First", qh6Var.b) + "\n" + xo6.H(',', "LimitReachedStoriesCount2Second", qh6Var.c);
            qh6Var.e = xo6.H(',', "LimitReachedStoriesCount2Premium", qh6Var.c);
            qh6Var.f = xo6.H(',', "LimitReachedStoriesCount2Premium", qh6Var.b);
            return qh6Var;
        }
        if (i == 15) {
            qh6Var.b = pq7.v1(i2).r4.O1.f();
            qh6Var.c = pq7.v1(i2).r4.P1.f();
            qh6Var.a = R.drawable.msg_limit_stories;
            qh6Var.d = xo6.a0("LimitReachedStoriesWeekly", null, 2131748565, Integer.valueOf(qh6Var.b), Integer.valueOf(qh6Var.c));
            qh6Var.e = xo6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748564, Integer.valueOf(qh6Var.c));
            qh6Var.f = xo6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748564, Integer.valueOf(qh6Var.b));
            return qh6Var;
        }
        if (i == 16) {
            qh6Var.b = pq7.v1(i2).r4.Q1.f();
            qh6Var.c = pq7.v1(i2).r4.R1.f();
            qh6Var.a = R.drawable.msg_limit_stories;
            qh6Var.d = xo6.a0("LimitReachedStoriesMonthly", null, 2131748567, Integer.valueOf(qh6Var.b), Integer.valueOf(qh6Var.c));
            qh6Var.e = xo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748566, Integer.valueOf(qh6Var.c));
            qh6Var.f = xo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748566, Integer.valueOf(qh6Var.b));
            return qh6Var;
        }
        if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return qh6Var;
        }
        qh6Var.b = pq7.v1(i2).r4.Q1.f();
        qh6Var.c = pq7.v1(i2).r4.R1.f();
        qh6Var.a = R.drawable.filled_limit_boost;
        qh6Var.d = xo6.a0("LimitReachedStoriesMonthly", null, 2131748567, Integer.valueOf(qh6Var.b), Integer.valueOf(qh6Var.c));
        qh6Var.e = xo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748566, Integer.valueOf(qh6Var.c));
        qh6Var.f = xo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748566, Integer.valueOf(qh6Var.b));
        return qh6Var;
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

    public static void j1(e eVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, ak1 ak1Var, long j, boolean z) {
        if (tL_premium_boostsStatus == null || ak1Var == null || eVar.getContext() == null) {
            return;
        }
        rh6 rh6Var = new rh6(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
        rh6Var.n1(ak1Var);
        rh6Var.m1(tL_premium_boostsStatus, true);
        rh6Var.o1(j);
        if (z) {
            eVar.showDialog(rh6Var);
        } else {
            rh6Var.show();
        }
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        return new jh6(this);
    }

    @Override // k11
    public final CharSequence F0() {
        int i = this.b2;
        if (i == 11) {
            return xo6.M0(2131752332, null);
        }
        if (i == 34) {
            return xo6.M0(2131752565, null);
        }
        if (i == 35) {
            return xo6.M0(2131743320, null);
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
                return xo6.M0(2131743320, null);
            case 19:
            case j38.S /* 30 */:
                return xo6.M0(e1() ? 2131753580 : 2131753618, null);
            case 31:
                return xo6.M0(2131753555, null);
            case 32:
                return xo6.M0(2131753580, null);
            default:
                return xo6.M0(2131748614, null);
        }
    }

    @Override // k11
    public final void L0(i6b i6bVar) {
        int i;
        Context context = i6bVar.getContext();
        f81 f81Var = new f81(this.K0, context, true);
        this.A2 = f81Var;
        f81Var.setFlickeringLoading(true);
        this.A2.i(xo6.M0(2131753619, null), false, true);
        byte b = 2;
        this.A2.setOnClickListener(new zg6(this, b));
        fh6 fh6Var = new fh6(this, context, this.K0);
        this.y2 = fh6Var;
        anf.b(fh6Var, 0.02f, 1.2f);
        if (!this.r1 && (i = this.b2) != 18) {
            byte b2 = 20;
            if (i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                wb wbVar = new wb(b2, context, this);
                this.F2 = wbVar;
                n9c.h(l8c.b5, this.K0, wbVar);
                i6bVar.addView(this.F2, mgf.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        }
        fh6 fh6Var2 = this.y2;
        float f = (this.v0 / cn.p) + 16.0f;
        i6bVar.addView(fh6Var2, mgf.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = cn.M(72.0f);
        uo9 uo9Var = this.m1;
        uo9Var.setPadding(0, 0, 0, M);
        uo9Var.setClipToPadding(false);
        uo9Var.setClipChildren(false);
        uo9Var.setOnItemClickListener(new ep4(this, (byte) 11));
        uo9Var.setOnItemLongClickListener(new ch6(this, b));
        this.y2.y.setOnClickListener(new r46(this, context, (byte) 6));
        this.y2.r.setOnClickListener(new zg6(this, (byte) 3));
        this.D2 = new zn9(uo9Var, true);
    }

    public final void U0(final sn6 sn6Var, boolean z) {
        if (!sn6Var.a() || z) {
            final byte b = 1;
            sn6Var.setLoading(true);
            pq7.v1(this.a).H0();
            long j = this.U1;
            int i = this.W1.g;
            final byte b2 = 0;
            nq0.a(-j, Arrays.asList(Integer.valueOf(i)), new kyc(this) { // from class: eh6
                public final /* synthetic */ rh6 b;

                {
                    this.b = this;
                }

                @Override // kyc
                public final void a(Object obj) {
                    byte b3 = b2;
                    sn6 sn6Var2 = sn6Var;
                    rh6 rh6Var = this.b;
                    switch (b3) {
                        case 0:
                            pq7.v1(rh6Var.a).H0().a(rh6Var.U1, new se(rh6Var, sn6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    cn.h3(new pc6(rh6Var, sn6Var2, (byte) 12), intValue * 1000);
                                    break;
                                } else {
                                    xp0.g(intValue);
                                }
                            }
                            sn6Var2.setLoading(false);
                            break;
                    }
                }
            }, new kyc(this) { // from class: eh6
                public final /* synthetic */ rh6 b;

                {
                    this.b = this;
                }

                @Override // kyc
                public final void a(Object obj) {
                    byte b3 = b;
                    sn6 sn6Var2 = sn6Var;
                    rh6 rh6Var = this.b;
                    switch (b3) {
                        case 0:
                            pq7.v1(rh6Var.a).H0().a(rh6Var.U1, new se(rh6Var, sn6Var2, (TL_stories.TL_premium_myBoosts) obj, (byte) 25));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    cn.h3(new pc6(rh6Var, sn6Var2, (byte) 12), intValue * 1000);
                                    break;
                                } else {
                                    xp0.g(intValue);
                                }
                            }
                            sn6Var2.setLoading(false);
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
        f81 f81Var = this.M2;
        if (f81Var == null || !f81Var.isAttachedToWindow()) {
            U0(this.y2, false);
        } else {
            U0(f81Var, false);
        }
    }

    public int W0() {
        return 0;
    }

    public final String X0() {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        if (tL_premium_boostsStatus != null && !TextUtils.isEmpty(tL_premium_boostsStatus.boost_url)) {
            return this.V1.boost_url;
        }
        int i = this.a;
        long j = this.U1;
        pq7 v1 = pq7.v1(i);
        long j2 = -j;
        TLRPC.Chat N0 = v1.N0(Long.valueOf(j2));
        if (TextUtils.isEmpty(hh2.K(N0, false))) {
            return yz6.l(j2, "https://t.me/boost/?c=");
        }
        return "https://t.me/boost/" + hh2.K(N0, false);
    }

    public final String Y0(boolean z) {
        String str;
        int i;
        if (this.b2 == 32) {
            TLRPC.Chat a1 = a1();
            TLRPC.ChatFull O0 = pq7.v1(this.a).O0(-this.U1);
            return xo6.G(Math.max(O0.boosts_unrestrict - O0.boosts_applied, 0), "BoostingRemoveRestrictionsSubtitle", a1 == null ? "" : a1.title);
        }
        TLRPC.Chat N0 = pq7.v1(this.a).N0(Long.valueOf(-this.U1));
        if (N0 == null) {
            str = xo6.M0(e1() ? 2131754872 : 2131754900, null);
        } else {
            str = N0.title;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        boolean z2 = tL_premium_boostsStatus.boosts == tL_premium_boostsStatus.current_level_boosts;
        if (f1() && this.V1.next_level_boosts != 0 && z) {
            i = e1() ? 2131749059 : 2131752283;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.V1;
            int i2 = tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts;
            return xo6.a0(null, null, i, str, xo6.G(i2, "MoreBoosts", Integer.valueOf(i2)));
        }
        if (z2 && this.W1.d) {
            if (this.V1.level == 1) {
                return xo6.a0(null, null, e1() ? 2131749132 : 2131752386, new Object[0]);
            }
            return xo6.a0(null, null, e1() ? 2131749131 : 2131752385, Integer.valueOf(this.V1.level), xo6.G(this.V1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.W1.d;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus3 = this.V1;
        if (z3) {
            if (tL_premium_boostsStatus3.level == 0) {
                i = e1() ? 2131749059 : 2131752283;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus4 = this.V1;
                int i3 = tL_premium_boostsStatus4.next_level_boosts - tL_premium_boostsStatus4.boosts;
                return xo6.a0(null, null, i, str, xo6.G(i3, "MoreBoosts", Integer.valueOf(i3)));
            }
            if (tL_premium_boostsStatus3.next_level_boosts == 0) {
                return xo6.a0(null, null, e1() ? 2131749131 : 2131752385, Integer.valueOf(this.V1.level), xo6.G(this.V1.level + 1, "BoostStories", new Object[0]));
            }
            i = e1() ? 2131749059 : 2131752283;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus5 = this.V1;
            int i4 = tL_premium_boostsStatus5.next_level_boosts - tL_premium_boostsStatus5.boosts;
            return xo6.a0(null, null, i, str, xo6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        if (tL_premium_boostsStatus3.level == 0) {
            i = e1() ? 2131749059 : 2131752283;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus6 = this.V1;
            int i5 = tL_premium_boostsStatus6.next_level_boosts - tL_premium_boostsStatus6.boosts;
            return xo6.a0(null, null, i, str, xo6.G(i5, "MoreBoosts", Integer.valueOf(i5)));
        }
        if (tL_premium_boostsStatus3.next_level_boosts == 0) {
            return xo6.a0(null, null, e1() ? 2131749131 : 2131752385, Integer.valueOf(this.V1.level), xo6.G(this.V1.level + 1, "BoostStories", new Object[0]));
        }
        i = e1() ? 2131749059 : 2131752283;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus7 = this.V1;
        int i6 = tL_premium_boostsStatus7.next_level_boosts - tL_premium_boostsStatus7.boosts;
        return xo6.a0(null, null, i, str, xo6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
    }

    public final String Z0() {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        if (tL_premium_boostsStatus.next_level_boosts == 0) {
            return xo6.a0("BoostsMaxLevelReached", null, 2131753113, new Object[0]);
        }
        if (tL_premium_boostsStatus.level > 0 && !this.W1.d) {
            return xo6.M0(e1() ? 2131753580 : 2131753618, null);
        }
        boolean z = this.Y1;
        int i = this.b2;
        if (!z) {
            if (i == 32) {
                return xo6.M0(e1() ? 2131753580 : 2131753618, null);
            }
            if (this.W1.d) {
                return xo6.M0(e1() ? 2131742182 : 2131742184, null);
            }
            return xo6.M0(e1() ? 2131753482 : 2131753483, null);
        }
        if (i == 32) {
            return xo6.M0(e1() ? 2131753580 : 2131753618, null);
        }
        TLRPC.Chat N0 = pq7.v1(this.a).N0(Long.valueOf(-this.U1));
        if (this.W1.d) {
            return xo6.a0("YouBoostedChannel2", null, 2131742183, N0.title);
        }
        return xo6.M0(e1() ? 2131753580 : 2131753618, null);
    }

    public final TLRPC.Chat a1() {
        return pq7.v1(this.a).N0(Long.valueOf(-this.U1));
    }

    public final boolean d1() {
        int i = this.b2;
        return i == 19 || i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 27 || i == 28 || i == 23 || i == 30 || i == 35;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull O0;
        if (i != j38.Y2) {
            if (i != j38.X2) {
                if (i == j38.W2) {
                    dismiss();
                    return;
                }
                return;
            }
            TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) objArr[3];
            if (tL_premium_boostsStatus == null || this.W1 == null) {
                return;
            }
            this.V1.boosts += intValue;
            if (this.b2 == 32 && (O0 = pq7.v1(this.a).O0(-this.U1)) != null) {
                O0.boosts_applied += intValue;
            }
            g1();
            m1(tL_premium_boostsStatus, this.Y1);
            ak1 ak1Var = this.W1;
            ak1Var.m = this.V1.next_level_boosts <= 0;
            ak1Var.l = true;
            ak1Var.a(tL_premium_myBoosts);
            if (i1()) {
                w51 Q = new d61(this.c, this.K0).Q(R.raw.ic_boosts_replace, 30, xo6.G(intValue, "BoostingReassignedFromPlural", xo6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
                Q.j = 4000;
                Q.k(true);
                return;
            }
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
        boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
        e eVar = this.q1;
        e lastFragment = eVar.getParentLayout().getLastFragment();
        if (lastFragment instanceof vc2) {
            List fragmentStack = eVar.getParentLayout().getFragmentStack();
            e eVar2 = fragmentStack.size() >= 2 ? (e) ds1.n(2, fragmentStack) : null;
            e eVar3 = fragmentStack.size() >= 3 ? (e) ds1.n(3, fragmentStack) : null;
            r6 = fragmentStack.size() >= 4 ? (e) ds1.n(4, fragmentStack) : null;
            if (eVar2 instanceof jd2) {
                ((ActionBarLayout) eVar.getParentLayout()).c0(eVar2, false);
            }
            dismiss();
            if (!booleanValue) {
                lastFragment.finishFragment();
                xp0.f(eVar3, chat, false);
                return;
            } else {
                if (eVar3 instanceof ProfileActivity) {
                    ((ActionBarLayout) eVar.getParentLayout()).c0(eVar3, false);
                }
                lastFragment.finishFragment();
                xp0.f(r6, chat, true);
                return;
            }
        }
        if ((lastFragment instanceof yx1) && booleanValue) {
            xp0.f(lastFragment, chat, true);
            return;
        }
        if ((lastFragment instanceof al1) && booleanValue) {
            List fragmentStack2 = eVar.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                e eVar4 = (e) fragmentStack2.get(size);
                if ((eVar4 instanceof yx1) || (eVar4 instanceof gq3)) {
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
                xp0.f(r6, chat, true);
                return;
            }
            return;
        }
        svb svbVar = svb.K2;
        if (!booleanValue) {
            if (svbVar == null || !svbVar.d) {
                dismiss();
                xp0.f(LaunchActivity.R(), chat, false);
                return;
            }
            yx1 na = yx1.na(-chat.id);
            LaunchActivity.R().presentFragment(na, false, false);
            svb.w();
            dismiss();
            xp0.f(na, chat, false);
            return;
        }
        if (svbVar != null && svbVar.d) {
            yx1 na2 = yx1.na(-chat.id);
            LaunchActivity.R().presentFragment(na2, false, false);
            svb.w();
            dismiss();
            xp0.f(na2, chat, true);
            return;
        }
        List fragmentStack3 = eVar.getParentLayout().getFragmentStack();
        r6 = fragmentStack3.size() >= 2 ? (e) ds1.n(2, fragmentStack3) : null;
        eVar.finishFragment();
        dismiss();
        if (r6 instanceof yx1) {
            xp0.f(r6, chat, true);
        }
    }

    public final boolean e1() {
        return !hh2.V(pq7.v1(this.a).N0(Long.valueOf(-this.U1)));
    }

    public final boolean f1() {
        return d1() && hh2.N(a1());
    }

    public final void g1() {
        oh6 oh6Var = this.r2;
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        int i = tL_premium_boostsStatus.boosts;
        int i2 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.current_level_boosts;
        oh6Var.b++;
        oh6Var.a = qhf.a((i - r2) / i2, 0.0f, 1.0f);
        oh6Var.d0 = true;
        oh6Var.e0 = oh6Var.n;
        oh6Var.j(i, true);
        oh6Var.M.requestLayout();
        oh6Var.requestLayout();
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
        j38 f6 = j38.f(this.a);
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        ak1 ak1Var = this.W1;
        ak1Var.getClass();
        ak1 ak1Var2 = new ak1();
        ak1Var2.a = ak1Var.a;
        ak1Var2.b = ak1Var.b;
        ak1Var2.c = ak1Var.c;
        ak1Var2.d = ak1Var.d;
        ak1Var2.e = ak1Var.e;
        ak1Var2.g = ak1Var.g;
        ak1Var2.h = ak1Var.h;
        ak1Var2.i = ak1Var.i;
        ak1Var2.j = ak1Var.j;
        ak1Var2.k = ak1Var.k;
        ak1Var2.m = ak1Var.m;
        byte b = 2;
        f6.m(j38.v3, tL_premium_boostsStatus, ak1Var2, Long.valueOf(this.U1));
        f81 f81Var = this.M2;
        if (f81Var != null) {
            TLRPC.ChatFull O0 = pq7.v1(this.a).O0(-this.U1);
            int max = Math.max(O0.boosts_unrestrict - O0.boosts_applied, 0);
            if (max == 0) {
                j38.f(this.a).m(j38.u3, new Object[0]);
                dismiss();
                return false;
            }
            f81Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new j7(b));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.X1, transitionSet);
        ph6 ph6Var = this.X1;
        mp0 mp0Var = ph6Var.c;
        int indexOfChild = ph6Var.indexOfChild(ph6Var.b);
        rh6 rh6Var = ph6Var.e;
        if (rh6Var.Y1) {
            int indexOfChild2 = ph6Var.indexOfChild(ph6Var.d);
            ph6Var.removeView(ph6Var.d);
            ph6Var.d.removeView(ph6Var.a);
            ph6Var.d.removeView(mp0Var);
            LinearLayout linearLayout = new LinearLayout(ph6Var.getContext());
            ph6Var.d = linearLayout;
            linearLayout.setOrientation(0);
            ph6Var.d.setWeightSum(1.0f);
            ph6Var.d.addView(ph6Var.a, mgf.p(-2, -2, 1.0f, 0));
            ph6Var.d.addView(mp0Var, mgf.t(-2, -2, 48, 0, 2, 0, 0));
            ph6Var.addView(ph6Var.d, indexOfChild2, mgf.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = ph6Var.indexOfChild(ph6Var.a);
            ph6Var.removeView(ph6Var.a);
            TextView textView = new TextView(ph6Var.getContext());
            ph6Var.a = textView;
            textView.setTypeface(cn.o());
            ph6Var.a.setTextSize(1, 20.0f);
            n9c.X(ph6Var.a, l8c.A6, rh6Var.K0);
            ph6Var.a.setGravity(17);
            ph6Var.addView(ph6Var.a, indexOfChild3, mgf.t(-2, -2, 1, 0, 22, 0, 0));
        }
        ph6Var.removeView(ph6Var.b);
        TextView textView2 = new TextView(ph6Var.getContext());
        ph6Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = ph6Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), ph6Var.b.getLineSpacingMultiplier() * 1.1f);
        ph6Var.b.setGravity(1);
        n9c.X(ph6Var.b, l8c.A6, rh6Var.K0);
        ph6Var.addView(ph6Var.b, indexOfChild, mgf.t(-2, -2, 1, 24, -2, 24, 17));
        this.X1.a.setText(Z0());
        TextView textView4 = this.X1.b;
        ht htVar = pq7.v1(this.a).r4;
        boolean e1 = e1();
        int i6 = this.b2;
        String str = null;
        if (i6 == 20) {
            str = xo6.a0(null, null, e1 ? 2131749057 : 2131752280, Integer.valueOf(W0()));
        } else if (i6 == 24) {
            str = xo6.a0(null, null, e1 ? 2131749053 : 2131752277, Integer.valueOf(W0()));
        } else if (i6 == 29) {
            str = xo6.a0(null, null, 2131749056, Integer.valueOf(htVar.s2.f()));
        } else if (i6 == 30) {
            str = xo6.a0(null, null, 2131752274, Integer.valueOf(htVar.i2.f()));
        } else if (i6 == 35) {
            str = xo6.a0(null, null, 2131752281, Integer.valueOf(htVar.j2.f()));
        } else if (i6 == 25) {
            if (e1) {
                f5 = htVar.r2.f();
                i5 = 2131749054;
            } else {
                f5 = htVar.m2.f();
                i5 = 2131752278;
            }
            str = xo6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i6 == 26) {
            if (e1) {
                f4 = htVar.r2.f();
                i4 = 2131749049;
            } else {
                f4 = htVar.m2.f();
                i4 = 2131752272;
            }
            str = xo6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i6 == 27) {
            str = xo6.a0(null, null, e1 ? 2131749051 : 2131752275, Integer.valueOf(htVar.k2.f()));
        } else if (i6 == 28) {
            if (e1) {
                f3 = htVar.t2.f();
                i3 = 2131749052;
            } else {
                f3 = htVar.l2.f();
                i3 = 2131752276;
            }
            str = xo6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i6 == 22) {
            if (e1) {
                f2 = htVar.q2.f();
                i2 = 2131749050;
            } else {
                f2 = htVar.u2.f();
                i2 = 2131752273;
            }
            str = xo6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i6 == 23) {
            if (e1) {
                f = htVar.n2.f();
                i = 2131749055;
            } else {
                f = htVar.v2.f();
                i = 2131752279;
            }
            str = xo6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = Y0(false);
        }
        textView4.setText(cn.W2(str));
        r1();
        ps4 ps4Var = this.J2;
        ps4Var.c(false);
        try {
            ps4Var.performHapticFeedback(3);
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
        String G = xo6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        ef efVar = alertDialog$Builder.a;
        efVar.V = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.p2;
            int i = this.a;
            if (z) {
                efVar.X = cn.W2(xo6.a0("RevokeLinkAlertChannel", null, 2131745579, pq7.v1(i).S2 + "/" + hh2.K(chat, false), chat.title));
            } else {
                efVar.X = cn.W2(xo6.a0("RevokeLinkAlert", null, 2131745580, pq7.v1(i).S2 + "/" + hh2.K(chat, false), chat.title));
            }
        } else if (this.p2) {
            efVar.X = cn.W2(xo6.a0("RevokeLinksAlertChannel", null, 2131745576, new Object[0]));
        } else {
            efVar.X = cn.W2(xo6.a0("RevokeLinksAlert", null, 2131745577, new Object[0]));
        }
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.j(xo6.M0(2131745582, null), new x44(this, arrayList, (byte) 20));
        efVar.show();
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, this.K0);
        }
    }

    @Override // i01
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.H0 >= 0 || this.I0 != this.N2 || (u0 = l8c.u0(l8c.b5, this.K0)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.N2 = u0;
            t0(u0);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void l1(HashMap hashMap) {
        String str;
        HashMap hashMap2 = hashMap;
        if (TextUtils.isEmpty(this.P2)) {
            TLRPC.ChatFull O0 = pq7.v1(this.a).O0(this.I2.id);
            if (O0 == null) {
                dismiss();
                return;
            }
            if (this.I2.username != null) {
                str = "@" + this.I2.username;
            } else {
                TLRPC.TL_chatInviteExported tL_chatInviteExported = O0.exported_invite;
                if (tL_chatInviteExported == null) {
                    dismiss();
                    return;
                }
                str = tL_chatInviteExported.link;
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
            TLRPC.User user = (TLRPC.User) it.next();
            long P1 = pq7.v1(this.a).P1(user.id);
            if (P1 <= 0) {
                P1 = km3.j(pq7.v1(this.a).S2(user.id));
            }
            (P1 >= 0 ? arrayList : arrayList2).add(user);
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
            el.Z(this.a, arrayList3, 1, new lq3(this, (byte) 22));
            return;
        }
        Iterator it2 = hashSet.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            TLRPC.User user2 = (TLRPC.User) it2.next();
            long longValue = hashMap2 == null ? 0L : ((Long) hashMap2.get(Long.valueOf(user2.id))).longValue();
            boolean z3 = z;
            Iterator it3 = it2;
            cqa b = cqa.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.S = longValue;
            eqa.B(this.a).q0(b);
            if (b.S > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            cn.g3(new bh6(this, (byte) 2));
        }
        dismiss();
    }

    public final void m1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        this.V1 = tL_premium_boostsStatus;
        this.Y1 = z;
        t1();
    }

    public final void n1(ak1 ak1Var) {
        this.W1 = ak1Var;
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
        j38.f(this.a).b(this, j38.Y2);
        j38.f(this.a).b(this, j38.X2);
        j38.f(this.a).b(this, j38.W2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.a).n(this, j38.Y2);
        j38.f(this.a).n(this, j38.X2);
        j38.f(this.a).n(this, j38.W2);
    }

    public final void p1(TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        this.I2 = chat;
        this.P2 = str;
        this.S1 = !TextUtils.isEmpty(str) || hh2.y(3, chat);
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
                TLRPC.User user = (TLRPC.User) obj;
                if (arrayList2 == null || !arrayList2.contains(Long.valueOf(user.id))) {
                    hashSet.add(user);
                }
            }
        }
        t1();
        r1();
        int i2 = this.b2;
        if ((i2 == 11 || i2 == 34) && !pq7.v1(this.a).R3()) {
            if (((arrayList3 == null || arrayList3.isEmpty()) && (arrayList2 == null || arrayList2.size() < this.v2.size())) || arrayList3 == null || arrayList2 == null) {
                return;
            }
            if (!(arrayList3.size() == 1 && arrayList2.size() == 1) && arrayList2.size() < arrayList3.size()) {
                return;
            }
            fh6 fh6Var = this.y2;
            if (fh6Var != null && fh6Var.getParent() != null) {
                ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            }
            wb wbVar = this.F2;
            if (wbVar != null && wbVar.getParent() != null) {
                ((ViewGroup) this.F2.getParent()).removeView(this.F2);
            }
            uo9 uo9Var = this.m1;
            if (uo9Var != null) {
                uo9Var.setPadding(0, 0, 0, 0);
            }
        }
    }

    public final void q1() {
        int i;
        this.o2 = new ArrayList();
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.V1;
        int i2 = tL_premium_boostsStatus != null ? tL_premium_boostsStatus.level + 1 : 1;
        if (this.b2 == 31) {
            i2 = 1;
        }
        pq7 v1 = pq7.v1(this.a);
        ht htVar = v1.r4;
        gq7 gq7Var = v1.K3;
        int max = Math.max(10, gq7Var != null ? gq7Var.e(e1()) : 0);
        gq7 gq7Var2 = v1.L3;
        int max2 = Math.max(max, gq7Var2 != null ? gq7Var2.e(e1()) : 0);
        int max3 = e1() ? Math.max(Math.max(Math.max(Math.max(Math.max(max2, htVar.o2.f()), htVar.q2.f()), htVar.n2.f()), htVar.r2.f()), htVar.t2.f()) : Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max2, htVar.k2.f()), htVar.l2.f()), htVar.m2.f()), htVar.u2.f()), htVar.v2.f()), htVar.i2.f()), htVar.j2.f());
        ArrayList arrayList = null;
        while (i2 <= max3) {
            boolean e1 = e1();
            ArrayList arrayList2 = new ArrayList();
            pq7 v12 = pq7.v1(this.a);
            ht htVar2 = v12.r4;
            if (!e1 && i2 >= htVar2.j2.f()) {
                arrayList2.add(lh6.a(R.drawable.menu_feature_translate, 2131753615));
            }
            lh6 b = lh6.b(R.drawable.menu_feature_stories, i2, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!e1) {
                lh6 b2 = lh6.b(R.drawable.menu_feature_reactions, i2, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            gq7 gq7Var3 = v12.K3;
            int a = gq7Var3 != null ? gq7Var3.a(i2, false) : 0;
            gq7 gq7Var4 = v12.L3;
            int a2 = gq7Var4 != null ? gq7Var4.a(i2, e1) : 0;
            if (!e1 && a > 0) {
                arrayList2.add(lh6.b(R.drawable.menu_feature_color_name, 7, "BoostFeatureNameColor"));
            }
            if (!e1 && a > 0) {
                arrayList2.add(lh6.b(R.drawable.menu_feature_links, a, "BoostFeatureReplyColor"));
            }
            if (!e1 && i2 >= htVar2.k2.f()) {
                arrayList2.add(lh6.a(R.drawable.menu_feature_links2, 2131753588));
            }
            if (a2 > 0) {
                arrayList2.add(lh6.b(R.drawable.menu_feature_color_profile, a2, e1 ? "BoostFeatureProfileColorGroup" : "BoostFeatureProfileColor"));
            }
            if (e1 && i2 >= htVar2.s2.f()) {
                arrayList2.add(lh6.a(R.drawable.menu_feature_pack, 2131753606));
            }
            if (e1 ? i2 >= htVar2.t2.f() : i2 >= htVar2.l2.f()) {
                arrayList2.add(lh6.a(R.drawable.menu_feature_cover, e1 ? 2131753592 : 2131753593));
            }
            if (e1 && i2 >= htVar2.o2.f()) {
                arrayList2.add(lh6.a(R.drawable.menu_feature_voice, 2131753583));
            }
            if (e1 ? i2 >= htVar2.r2.f() : i2 >= htVar2.m2.f()) {
                arrayList2.add(new lh6(R.drawable.menu_feature_status, 2131753602, -1, "1000+", null));
            }
            if (e1 ? i2 >= htVar2.q2.f() : i2 >= htVar2.u2.f()) {
                arrayList2.add(lh6.b(R.drawable.menu_feature_wallpaper, 8, e1 ? "BoostFeatureBackgroundGroup" : "BoostFeatureBackground"));
            }
            if (e1 ? i2 >= htVar2.n2.f() : i2 >= htVar2.v2.f()) {
                arrayList2.add(lh6.a(R.drawable.menu_feature_custombg, e1 ? 2131753607 : 2131753608));
            }
            if (!e1 && i2 >= htVar2.i2.f()) {
                arrayList2.add(lh6.a(R.drawable.menu_feature_noads, 2131753584));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (0; i < arrayList.size(); i + 1) {
                    lh6 lh6Var = (lh6) arrayList.get(i);
                    lh6 lh6Var2 = (lh6) arrayList2.get(i);
                    int i3 = lh6Var.e;
                    i = (lh6Var2 != null && ((lh6Var.f && i3 > 2) || (lh6Var.a == lh6Var2.a && lh6Var.b == lh6Var2.b && TextUtils.equals(lh6Var.c, lh6Var2.c) && TextUtils.equals(lh6Var.d, lh6Var2.d) && i3 == lh6Var2.e))) ? i + 1 : 0;
                }
                i2++;
            }
            ArrayList arrayList3 = this.o2;
            arrayList3.add(new kh6(i2, arrayList3.isEmpty()));
            this.o2.addAll(arrayList2);
            arrayList = arrayList2;
            i2++;
        }
    }

    public final void r1() {
        String str = null;
        if (this.d2) {
            this.y2.c(xo6.M0(2131748769, null), false, false);
            return;
        }
        int i = this.b2;
        if (i != 19 && i != 32 && !f1()) {
            HashSet hashSet = this.s2;
            if (i != 11 && i != 34) {
                if (hashSet.size() <= 0) {
                    fh6 fh6Var = this.y2;
                    fh6Var.w = false;
                    fh6Var.d(true);
                    return;
                } else {
                    if (i == 2) {
                        str = xo6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i == 5) {
                        str = xo6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.y2.c(str, true, true);
                    return;
                }
            }
            fh6 fh6Var2 = this.y2;
            if (fh6Var2.O == null) {
                c33 c33Var = new c33(fh6Var2.getContext(), null);
                fh6Var2.O = c33Var;
                c33Var.setGravity(3);
                c33 c33Var2 = fh6Var2.O;
                int i2 = l8c.xi;
                int i3 = l8c.Bi;
                b33 b33Var = c33Var2.a;
                b33Var.u = i2;
                b33Var.v = i3;
                b33Var.b = 0.8f;
                fh6Var2.setClipChildren(false);
                fh6Var2.addView(fh6Var2.O, mgf.e(-1, 24, 16));
            }
            if (this.S1) {
                int size = hashSet.size();
                fh6 fh6Var3 = this.y2;
                if (size > 0) {
                    fh6Var3.c(xo6.M0(2131745172, null), true, true);
                } else {
                    fh6Var3.c(xo6.M0(2131754550, null), true, true);
                }
            } else {
                this.y2.c(xo6.M0(2131751964, null), true, true);
            }
            this.y2.O.a.c(hashSet.size(), true);
            this.y2.invalidate();
            return;
        }
        ak1 ak1Var = this.W1;
        boolean z = ak1Var.a;
        if ((z || ak1Var.b) && !ak1Var.l && !ak1Var.d) {
            boolean z2 = ak1Var.m;
            fh6 fh6Var4 = this.y2;
            if (z2) {
                fh6Var4.c(xo6.M0(2131747393, null), true, true);
                return;
            } else {
                fh6Var4.w = false;
                fh6Var4.d(true);
                return;
            }
        }
        f81 f81Var = this.M2;
        if (z) {
            boolean k = nq0.k();
            fh6 fh6Var5 = this.y2;
            if (k) {
                fh6Var5.c(xo6.M0(2131753546, null), true, true);
            } else {
                fh6Var5.c(xo6.M0(e1() ? 2131753580 : 2131753618, null), true, true);
            }
            this.A2.i(xo6.M0(2131753619, null), true, true);
            if (f81Var != null) {
                f81Var.i(xo6.M0(2131753580, null), true, true);
                return;
            }
            return;
        }
        if (ak1Var.m) {
            this.A2.i(xo6.M0(2131747393, null), true, true);
            if (f81Var != null) {
                f81Var.i(xo6.M0(2131747393, null), true, true);
            }
            this.y2.c(xo6.M0(2131747393, null), true, true);
            return;
        }
        if (nq0.k()) {
            if (f81Var != null) {
                f81Var.i(xo6.M0(2131753580, null), true, true);
            }
            this.A2.i(xo6.M0(2131753619, null), true, true);
            this.y2.c(xo6.M0(2131753546, null), true, true);
            return;
        }
        if (f81Var != null) {
            f81Var.i(xo6.M0(2131747393, null), true, true);
        }
        this.A2.i(xo6.M0(2131747393, null), true, true);
        this.y2.c(xo6.M0(2131747393, null), true, true);
    }

    public final void s1() {
        String M0;
        if (this.d2) {
            this.y2.c(xo6.M0(2131748769, null), false, false);
            return;
        }
        int i = this.b2;
        if (i == 19 || i == 32 || f1()) {
            boolean k = nq0.k();
            fh6 fh6Var = this.y2;
            if (!k) {
                fh6Var.n.setText(xo6.M0(e1() ? 2131753580 : 2131753618, null));
                return;
            }
            o19 o19Var = fh6Var.n;
            ak1 ak1Var = this.W1;
            if (ak1Var == null || !ak1Var.d) {
                M0 = xo6.M0(e1() ? 2131753580 : 2131753618, null);
            } else {
                M0 = xo6.M0(2131753546, null);
            }
            o19Var.setText(M0);
            ak1 ak1Var2 = this.W1;
            if (ak1Var2 == null || !ak1Var2.m) {
                return;
            }
            this.y2.n.setText(xo6.M0(2131747393, null));
            return;
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new pr2(R.drawable.msg_copy_filled, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) xo6.M0(2131751685, null));
            this.y2.n.setText(spannableStringBuilder);
            return;
        }
        if (hwc.h(this.a).p() || pq7.v1(this.a).R3() || this.H2) {
            this.y2.n.setText(xo6.M0(2131747393, null));
            fh6 fh6Var2 = this.y2;
            fh6Var2.J.p = null;
            fh6Var2.L.setVisibility(8);
            return;
        }
        this.y2.n.setText(xo6.M0(2131748838, null));
        qh6 qh6Var = this.G2;
        if (qh6Var == null) {
            fh6 fh6Var3 = this.y2;
            fh6Var3.J.p = null;
            fh6Var3.L.setVisibility(8);
            return;
        }
        int i2 = qh6Var.b;
        int i3 = i2 + 1;
        int i4 = qh6Var.c;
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
        fh6 fh6Var4 = this.y2;
        fh6Var4.J.p = null;
        fh6Var4.L.setVisibility(8);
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
            if (i != 19 || hh2.N(a1())) {
                this.t1 = 0.24f;
                int i2 = this.e2;
                this.e2 = i2 + 1;
                this.T1 = i2;
                if (pq7.v1(this.a).r4.d2.f) {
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
                        if (!pq7.v1(this.a).R3()) {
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
