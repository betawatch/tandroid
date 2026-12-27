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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ih6 extends e11 implements m28 {
    public static final /* synthetic */ int Q2 = 0;
    public y71 A2;
    public Runnable B2;
    public boolean C2;
    public um9 D2;
    public final e E2;
    public wb F2;
    public hh6 G2;
    public boolean H2;
    public TLRPC.Chat I2;
    public final gs4 J2;
    public Runnable K2;
    public int L2;
    public final y71 M2;
    public int N2;
    public int O2;
    public String P2;
    public int R1;
    public boolean S1;
    public int T1;
    public long U1;
    public goc V1;
    public tj1 W1;
    public gh6 X1;
    public boolean Y1;
    public boolean Z1;
    public vf2 a2;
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
    public fh6 r2;
    public final HashSet s2;
    public final ArrayList t2;
    public final ArrayList u2;
    public ArrayList v2;
    public ArrayList w2;
    public ArrayList x2;
    public wg6 y2;
    public final TextView z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih6(int i, int i2, bqd bqdVar, Context context, e eVar) {
        super(context, eVar, false, c1(i), bqdVar);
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
        E(fqd.u0(fqd.b5, this.K0));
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
            ConnectionsManager.getInstance(this.a).sendRequest(new hxc(), new rg6(this, b));
        } else if (i == 5) {
            this.C2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new sqc((byte) 12), new rg6(this, b3));
        }
        s1();
        if (i == 32 || d1()) {
            gs4 gs4Var = new gs4(getContext());
            this.J2 = gs4Var;
            this.c.addView(gs4Var, hyg.c(-1.0f, -1));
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
            textView.setTypeface(an.o());
            textView.setText(this.y2.getTextView().getText());
            hrd.X(textView, fqd.Bi, bqdVar);
            textView.setOnClickListener(new qg6(this, b));
            int M = an.M(8.0f);
            int i3 = fqd.xi;
            int u0 = fqd.u0(i3, bqdVar);
            int i4 = fqd.X5;
            int p = fr2.p(fqd.u0(i4, bqdVar), q28.E1);
            f3a h0 = fqd.h0(M, M, M, M, u0, p, p);
            drd M2 = hrd.M(i3);
            drd g = hrd.g(i4, q28.E1);
            textView.setBackground(h0);
            hrd.j(textView, h0, M2, g, bqdVar);
        }
        if (i == 32) {
            ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            y71 y71Var = new y71(bqdVar, context, true);
            this.M2 = y71Var;
            y71Var.k();
            y71Var.i(oo6.M0(2131753580, null), false, true);
            y71Var.setOnClickListener(new qg6(this, b2));
            this.b.addView(y71Var, hyg.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new sg6(this, (byte) 3));
        }
        if (i == 19 || i == 18) {
            this.b.post(new sg6(this, (byte) 4));
        }
    }

    public static hh6 b1(int i, int i2) {
        hh6 hh6Var = new hh6();
        hh6Var.a = 0;
        hh6Var.d = null;
        hh6Var.e = null;
        hh6Var.f = null;
        hh6Var.b = 0;
        hh6Var.c = 0;
        if (i == 0) {
            hh6Var.b = wp7.w1(i2).r4.t1.f();
            hh6Var.c = wp7.w1(i2).r4.u1.f();
            hh6Var.a = R.drawable.msg_limit_pin;
            hh6Var.d = oo6.a0("LimitReachedPinDialogs", null, 2131748593, Integer.valueOf(hh6Var.b), Integer.valueOf(hh6Var.c));
            hh6Var.e = oo6.a0("LimitReachedPinDialogsPremium", null, 2131748591, Integer.valueOf(hh6Var.c));
            hh6Var.f = oo6.a0("LimitReachedPinDialogsLocked", null, 2131748592, Integer.valueOf(hh6Var.b));
            return hh6Var;
        }
        if (i == 33) {
            hh6Var.b = wp7.w1(i2).r4.x2.f();
            hh6Var.c = wp7.w1(i2).r4.y2.f();
            hh6Var.a = R.drawable.msg_limit_pin;
            hh6Var.d = oo6.a0(null, null, 2131748590, Integer.valueOf(hh6Var.b), Integer.valueOf(hh6Var.c));
            hh6Var.e = oo6.a0(null, null, 2131748588, Integer.valueOf(hh6Var.c));
            hh6Var.f = oo6.a0(null, null, 2131748589, Integer.valueOf(hh6Var.b));
            return hh6Var;
        }
        if (i == 2) {
            hh6Var.b = wp7.w1(i2).r4.x3.f();
            hh6Var.c = wp7.w1(i2).r4.v1.f();
            hh6Var.a = R.drawable.msg_limit_links;
            hh6Var.d = oo6.a0("LimitReachedPublicLinks", null, 2131748586, Integer.valueOf(hh6Var.b), Integer.valueOf(hh6Var.c));
            hh6Var.e = oo6.a0("LimitReachedPublicLinksPremium", null, 2131748584, Integer.valueOf(hh6Var.c));
            hh6Var.f = oo6.a0("LimitReachedPublicLinksLocked", null, 2131748585, Integer.valueOf(hh6Var.b));
            return hh6Var;
        }
        if (i == 12) {
            hh6Var.b = wp7.w1(i2).r4.K1.f();
            hh6Var.c = wp7.w1(i2).r4.J3.f();
            hh6Var.a = R.drawable.msg_limit_links;
            hh6Var.d = oo6.a0("LimitReachedFolderLinks", null, 2131748599, Integer.valueOf(hh6Var.b), Integer.valueOf(hh6Var.c));
            hh6Var.e = oo6.a0("LimitReachedFolderLinksPremium", null, 2131748597, Integer.valueOf(hh6Var.c));
            hh6Var.f = oo6.a0("LimitReachedFolderLinksLocked", null, 2131748598, Integer.valueOf(hh6Var.b));
            return hh6Var;
        }
        if (i == 13) {
            hh6Var.b = wp7.w1(i2).r4.T1.f();
            hh6Var.c = wp7.w1(i2).r4.K3.f();
            hh6Var.a = R.drawable.msg_limit_folder;
            hh6Var.d = oo6.a0("LimitReachedSharedFolders", null, 2131748582, Integer.valueOf(hh6Var.b), Integer.valueOf(hh6Var.c));
            hh6Var.e = oo6.a0("LimitReachedSharedFoldersPremium", null, 2131748580, Integer.valueOf(hh6Var.c));
            hh6Var.f = oo6.a0("LimitReachedSharedFoldersLocked", null, 2131748581, Integer.valueOf(hh6Var.b));
            return hh6Var;
        }
        if (i == 3) {
            hh6Var.b = wp7.w1(i2).r4.p1.f();
            hh6Var.c = wp7.w1(i2).r4.q1.f();
            hh6Var.a = R.drawable.msg_limit_folder;
            hh6Var.d = oo6.a0("LimitReachedFolders", null, 2131748596, Integer.valueOf(hh6Var.b), Integer.valueOf(hh6Var.c));
            hh6Var.e = oo6.a0("LimitReachedFoldersPremium", null, 2131748594, Integer.valueOf(hh6Var.c));
            hh6Var.f = oo6.a0("LimitReachedFoldersLocked", null, 2131748595, Integer.valueOf(hh6Var.b));
            return hh6Var;
        }
        if (i == 4) {
            hh6Var.b = wp7.w1(i2).r4.r1.f();
            hh6Var.c = wp7.w1(i2).r4.s1.f();
            hh6Var.a = R.drawable.msg_limit_chats;
            hh6Var.d = oo6.a0("LimitReachedChatInFolders", null, 2131748614, Integer.valueOf(hh6Var.b), Integer.valueOf(hh6Var.c));
            hh6Var.e = oo6.a0("LimitReachedChatInFoldersPremium", null, 2131748612, Integer.valueOf(hh6Var.c));
            hh6Var.f = oo6.a0("LimitReachedChatInFoldersLocked", null, 2131748613, Integer.valueOf(hh6Var.b));
            return hh6Var;
        }
        if (i == 5) {
            hh6Var.b = wp7.w1(i2).r4.B3.f();
            hh6Var.c = wp7.w1(i2).r4.C3.f();
            hh6Var.a = R.drawable.msg_limit_groups;
            hh6Var.d = oo6.a0("LimitReachedCommunities", null, 2131748611, Integer.valueOf(hh6Var.b), Integer.valueOf(hh6Var.c));
            hh6Var.e = oo6.a0("LimitReachedCommunitiesPremium", null, 2131748609, Integer.valueOf(hh6Var.c));
            hh6Var.f = oo6.a0("LimitReachedCommunitiesLocked", null, 2131748610, Integer.valueOf(hh6Var.b));
            return hh6Var;
        }
        if (i == 6) {
            hh6Var.b = 100;
            hh6Var.c = q28.d3;
            hh6Var.a = R.drawable.msg_limit_folder;
            hh6Var.d = oo6.a0("LimitReachedFileSize", null, 2131748602, "2 GB", "4 GB");
            hh6Var.e = oo6.a0("LimitReachedFileSizePremium", null, 2131748600, "4 GB");
            hh6Var.f = oo6.a0("LimitReachedFileSizeLocked", null, 2131748601, "2 GB");
            return hh6Var;
        }
        if (i == 7) {
            hh6Var.b = 3;
            hh6Var.c = 4;
            hh6Var.a = R.drawable.msg_limit_accounts;
            hh6Var.d = oo6.a0("LimitReachedAccounts", null, 2131748616, 3, Integer.valueOf(hh6Var.c));
            hh6Var.e = oo6.a0("LimitReachedAccountsPremium", null, 2131748615, Integer.valueOf(hh6Var.c));
            hh6Var.f = oo6.a0("LimitReachedAccountsPremium", null, 2131748615, Integer.valueOf(hh6Var.b));
            return hh6Var;
        }
        if (i == 11) {
            hh6Var.b = 0;
            hh6Var.c = 0;
            hh6Var.a = R.drawable.msg_limit_links;
            hh6Var.d = oo6.a0("LimitReachedAccounts", null, 2131748616, 0, Integer.valueOf(hh6Var.c));
            hh6Var.e = "";
            hh6Var.f = "";
            return hh6Var;
        }
        if (i == 14) {
            hh6Var.b = wp7.w1(i2).r4.L1.f();
            hh6Var.c = wp7.w1(i2).r4.M1.f();
            hh6Var.a = R.drawable.msg_limit_stories;
            hh6Var.d = oo6.H(',', "LimitReachedStoriesCount2First", hh6Var.b) + "\n" + oo6.H(',', "LimitReachedStoriesCount2Second", hh6Var.c);
            hh6Var.e = oo6.H(',', "LimitReachedStoriesCount2Premium", hh6Var.c);
            hh6Var.f = oo6.H(',', "LimitReachedStoriesCount2Premium", hh6Var.b);
            return hh6Var;
        }
        if (i == 15) {
            hh6Var.b = wp7.w1(i2).r4.P1.f();
            hh6Var.c = wp7.w1(i2).r4.Q1.f();
            hh6Var.a = R.drawable.msg_limit_stories;
            hh6Var.d = oo6.a0("LimitReachedStoriesWeekly", null, 2131748568, Integer.valueOf(hh6Var.b), Integer.valueOf(hh6Var.c));
            hh6Var.e = oo6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748567, Integer.valueOf(hh6Var.c));
            hh6Var.f = oo6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748567, Integer.valueOf(hh6Var.b));
            return hh6Var;
        }
        if (i == 16) {
            hh6Var.b = wp7.w1(i2).r4.R1.f();
            hh6Var.c = wp7.w1(i2).r4.S1.f();
            hh6Var.a = R.drawable.msg_limit_stories;
            hh6Var.d = oo6.a0("LimitReachedStoriesMonthly", null, 2131748570, Integer.valueOf(hh6Var.b), Integer.valueOf(hh6Var.c));
            hh6Var.e = oo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(hh6Var.c));
            hh6Var.f = oo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(hh6Var.b));
            return hh6Var;
        }
        if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return hh6Var;
        }
        hh6Var.b = wp7.w1(i2).r4.R1.f();
        hh6Var.c = wp7.w1(i2).r4.S1.f();
        hh6Var.a = R.drawable.filled_limit_boost;
        hh6Var.d = oo6.a0("LimitReachedStoriesMonthly", null, 2131748570, Integer.valueOf(hh6Var.b), Integer.valueOf(hh6Var.c));
        hh6Var.e = oo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(hh6Var.c));
        hh6Var.f = oo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(hh6Var.b));
        return hh6Var;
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

    public static void j1(e eVar, goc gocVar, tj1 tj1Var, long j, boolean z) {
        if (gocVar == null || tj1Var == null || eVar.getContext() == null) {
            return;
        }
        ih6 ih6Var = new ih6(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
        ih6Var.n1(tj1Var);
        ih6Var.m1(gocVar, true);
        ih6Var.o1(j);
        if (z) {
            eVar.showDialog(ih6Var);
        } else {
            ih6Var.show();
        }
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        return new ah6(this);
    }

    @Override // e11
    public final CharSequence F0() {
        int i = this.b2;
        if (i == 11) {
            return oo6.M0(2131752332, null);
        }
        if (i == 34) {
            return oo6.M0(2131752565, null);
        }
        if (i == 35) {
            return oo6.M0(2131743323, null);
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
                return oo6.M0(2131743323, null);
            case 19:
            case q28.S /* 30 */:
                return oo6.M0(e1() ? 2131753580 : 2131753618, null);
            case 31:
                return oo6.M0(2131753555, null);
            case 32:
                return oo6.M0(2131753580, null);
            default:
                return oo6.M0(2131748617, null);
        }
    }

    @Override // e11
    public final void L0(c5b c5bVar) {
        int i;
        Context context = c5bVar.getContext();
        y71 y71Var = new y71(this.K0, context, true);
        this.A2 = y71Var;
        y71Var.setFlickeringLoading(true);
        this.A2.i(oo6.M0(2131753619, null), false, true);
        byte b = 2;
        this.A2.setOnClickListener(new qg6(this, b));
        wg6 wg6Var = new wg6(this, context, this.K0);
        this.y2 = wg6Var;
        y4h.b(wg6Var, 0.02f, 1.2f);
        if (!this.r1 && (i = this.b2) != 18) {
            byte b2 = 20;
            if (i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                wb wbVar = new wb(b2, context, this);
                this.F2 = wbVar;
                hrd.h(fqd.b5, this.K0, wbVar);
                c5bVar.addView(this.F2, hyg.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        }
        wg6 wg6Var2 = this.y2;
        float f = (this.v0 / an.p) + 16.0f;
        c5bVar.addView(wg6Var2, hyg.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = an.M(72.0f);
        pn9 pn9Var = this.m1;
        pn9Var.setPadding(0, 0, 0, M);
        pn9Var.setClipToPadding(false);
        pn9Var.setClipChildren(false);
        pn9Var.setOnItemClickListener(new to4(this, (byte) 11));
        pn9Var.setOnItemLongClickListener(new tg6(this, b));
        this.y2.y.setOnClickListener(new h46(this, context, (byte) 6));
        this.y2.r.setOnClickListener(new qg6(this, (byte) 3));
        this.D2 = new um9(pn9Var, true);
    }

    public final void U0(final jn6 jn6Var, boolean z) {
        if (!jn6Var.a() || z) {
            final byte b = 1;
            jn6Var.setLoading(true);
            wp7.w1(this.a).I0();
            long j = this.U1;
            int i = this.W1.g;
            final byte b2 = 0;
            jq0.a(-j, Arrays.asList(Integer.valueOf(i)), new ege(this) { // from class: vg6
                public final /* synthetic */ ih6 b;

                {
                    this.b = this;
                }

                @Override // ege
                public final void a(Object obj) {
                    byte b3 = b2;
                    jn6 jn6Var2 = jn6Var;
                    ih6 ih6Var = this.b;
                    switch (b3) {
                        case 0:
                            wp7.w1(ih6Var.a).I0().a(ih6Var.U1, new ho7(ih6Var, jn6Var2, (hoc) obj, (byte) 26));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    an.i3(new fc6(ih6Var, jn6Var2, (byte) 12), intValue * 1000);
                                    break;
                                } else {
                                    tp0.g(intValue);
                                }
                            }
                            jn6Var2.setLoading(false);
                            break;
                    }
                }
            }, new ege(this) { // from class: vg6
                public final /* synthetic */ ih6 b;

                {
                    this.b = this;
                }

                @Override // ege
                public final void a(Object obj) {
                    byte b3 = b;
                    jn6 jn6Var2 = jn6Var;
                    ih6 ih6Var = this.b;
                    switch (b3) {
                        case 0:
                            wp7.w1(ih6Var.a).I0().a(ih6Var.U1, new ho7(ih6Var, jn6Var2, (hoc) obj, (byte) 26));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    an.i3(new fc6(ih6Var, jn6Var2, (byte) 12), intValue * 1000);
                                    break;
                                } else {
                                    tp0.g(intValue);
                                }
                            }
                            jn6Var2.setLoading(false);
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
        y71 y71Var = this.M2;
        if (y71Var == null || !y71Var.isAttachedToWindow()) {
            U0(this.y2, false);
        } else {
            U0(y71Var, false);
        }
    }

    public int W0() {
        return 0;
    }

    public final String X0() {
        goc gocVar = this.V1;
        if (gocVar != null && !TextUtils.isEmpty(gocVar.boost_url)) {
            return this.V1.boost_url;
        }
        int i = this.a;
        long j = this.U1;
        wp7 w1 = wp7.w1(i);
        long j2 = -j;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(j2));
        if (TextUtils.isEmpty(xg2.K(O0, false))) {
            return cz6.m(j2, "https://t.me/boost/?c=");
        }
        return "https://t.me/boost/" + xg2.K(O0, false);
    }

    public final String Y0(boolean z) {
        String str;
        int i;
        if (this.b2 == 32) {
            TLRPC.Chat a1 = a1();
            TLRPC.ChatFull P0 = wp7.w1(this.a).P0(-this.U1);
            return oo6.G(Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0), "BoostingRemoveRestrictionsSubtitle", a1 == null ? "" : a1.title);
        }
        TLRPC.Chat O0 = wp7.w1(this.a).O0(Long.valueOf(-this.U1));
        if (O0 == null) {
            str = oo6.M0(e1() ? 2131754872 : 2131754900, null);
        } else {
            str = O0.title;
        }
        goc gocVar = this.V1;
        boolean z2 = gocVar.boosts == gocVar.current_level_boosts;
        if (f1() && this.V1.next_level_boosts != 0 && z) {
            i = e1() ? 2131749062 : 2131752283;
            goc gocVar2 = this.V1;
            int i2 = gocVar2.next_level_boosts - gocVar2.boosts;
            return oo6.a0(null, null, i, str, oo6.G(i2, "MoreBoosts", Integer.valueOf(i2)));
        }
        if (z2 && this.W1.d) {
            if (this.V1.level == 1) {
                return oo6.a0(null, null, e1() ? 2131749135 : 2131752386, new Object[0]);
            }
            return oo6.a0(null, null, e1() ? 2131749134 : 2131752385, Integer.valueOf(this.V1.level), oo6.G(this.V1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.W1.d;
        goc gocVar3 = this.V1;
        if (z3) {
            if (gocVar3.level == 0) {
                i = e1() ? 2131749062 : 2131752283;
                goc gocVar4 = this.V1;
                int i3 = gocVar4.next_level_boosts - gocVar4.boosts;
                return oo6.a0(null, null, i, str, oo6.G(i3, "MoreBoosts", Integer.valueOf(i3)));
            }
            if (gocVar3.next_level_boosts == 0) {
                return oo6.a0(null, null, e1() ? 2131749134 : 2131752385, Integer.valueOf(this.V1.level), oo6.G(this.V1.level + 1, "BoostStories", new Object[0]));
            }
            i = e1() ? 2131749062 : 2131752283;
            goc gocVar5 = this.V1;
            int i4 = gocVar5.next_level_boosts - gocVar5.boosts;
            return oo6.a0(null, null, i, str, oo6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        if (gocVar3.level == 0) {
            i = e1() ? 2131749062 : 2131752283;
            goc gocVar6 = this.V1;
            int i5 = gocVar6.next_level_boosts - gocVar6.boosts;
            return oo6.a0(null, null, i, str, oo6.G(i5, "MoreBoosts", Integer.valueOf(i5)));
        }
        if (gocVar3.next_level_boosts == 0) {
            return oo6.a0(null, null, e1() ? 2131749134 : 2131752385, Integer.valueOf(this.V1.level), oo6.G(this.V1.level + 1, "BoostStories", new Object[0]));
        }
        i = e1() ? 2131749062 : 2131752283;
        goc gocVar7 = this.V1;
        int i6 = gocVar7.next_level_boosts - gocVar7.boosts;
        return oo6.a0(null, null, i, str, oo6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
    }

    public final String Z0() {
        goc gocVar = this.V1;
        if (gocVar.next_level_boosts == 0) {
            return oo6.a0("BoostsMaxLevelReached", null, 2131753113, new Object[0]);
        }
        if (gocVar.level > 0 && !this.W1.d) {
            return oo6.M0(e1() ? 2131753580 : 2131753618, null);
        }
        boolean z = this.Y1;
        int i = this.b2;
        if (!z) {
            if (i == 32) {
                return oo6.M0(e1() ? 2131753580 : 2131753618, null);
            }
            if (this.W1.d) {
                return oo6.M0(e1() ? 2131742185 : 2131742187, null);
            }
            return oo6.M0(e1() ? 2131753482 : 2131753483, null);
        }
        if (i == 32) {
            return oo6.M0(e1() ? 2131753580 : 2131753618, null);
        }
        TLRPC.Chat O0 = wp7.w1(this.a).O0(Long.valueOf(-this.U1));
        if (this.W1.d) {
            return oo6.a0("YouBoostedChannel2", null, 2131742186, O0.title);
        }
        return oo6.M0(e1() ? 2131753580 : 2131753618, null);
    }

    public final TLRPC.Chat a1() {
        return wp7.w1(this.a).O0(Long.valueOf(-this.U1));
    }

    public final boolean d1() {
        int i = this.b2;
        return i == 19 || i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 27 || i == 28 || i == 23 || i == 30 || i == 35;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull P0;
        if (i != q28.Y2) {
            if (i != q28.X2) {
                if (i == q28.W2) {
                    dismiss();
                    return;
                }
                return;
            }
            hoc hocVar = (hoc) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            goc gocVar = (goc) objArr[3];
            if (gocVar == null || this.W1 == null) {
                return;
            }
            this.V1.boosts += intValue;
            if (this.b2 == 32 && (P0 = wp7.w1(this.a).P0(-this.U1)) != null) {
                P0.boosts_applied += intValue;
            }
            g1();
            m1(gocVar, this.Y1);
            tj1 tj1Var = this.W1;
            tj1Var.m = this.V1.next_level_boosts <= 0;
            tj1Var.l = true;
            tj1Var.a(hocVar);
            if (i1()) {
                p51 Q = new w51(this.c, this.K0).Q(R.raw.ic_boosts_replace, 30, oo6.G(intValue, "BoostingReassignedFromPlural", oo6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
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
        if (lastFragment instanceof mc2) {
            List fragmentStack = eVar.getParentLayout().getFragmentStack();
            e eVar2 = fragmentStack.size() >= 2 ? (e) wr1.n(2, fragmentStack) : null;
            e eVar3 = fragmentStack.size() >= 3 ? (e) wr1.n(3, fragmentStack) : null;
            r6 = fragmentStack.size() >= 4 ? (e) wr1.n(4, fragmentStack) : null;
            if (eVar2 instanceof bd2) {
                ((ActionBarLayout) eVar.getParentLayout()).c0(eVar2, false);
            }
            dismiss();
            if (!booleanValue) {
                lastFragment.finishFragment();
                tp0.f(eVar3, chat, false);
                return;
            } else {
                if (eVar3 instanceof ProfileActivity) {
                    ((ActionBarLayout) eVar.getParentLayout()).c0(eVar3, false);
                }
                lastFragment.finishFragment();
                tp0.f(r6, chat, true);
                return;
            }
        }
        if ((lastFragment instanceof qx1) && booleanValue) {
            tp0.f(lastFragment, chat, true);
            return;
        }
        if ((lastFragment instanceof tk1) && booleanValue) {
            List fragmentStack2 = eVar.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                e eVar4 = (e) fragmentStack2.get(size);
                if ((eVar4 instanceof qx1) || (eVar4 instanceof yp3)) {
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
                tp0.f(r6, chat, true);
                return;
            }
            return;
        }
        nub nubVar = nub.K2;
        if (!booleanValue) {
            if (nubVar == null || !nubVar.d) {
                dismiss();
                tp0.f(LaunchActivity.R(), chat, false);
                return;
            }
            qx1 ra = qx1.ra(-chat.id);
            LaunchActivity.R().presentFragment(ra, false, false);
            nub.w();
            dismiss();
            tp0.f(ra, chat, false);
            return;
        }
        if (nubVar != null && nubVar.d) {
            qx1 ra2 = qx1.ra(-chat.id);
            LaunchActivity.R().presentFragment(ra2, false, false);
            nub.w();
            dismiss();
            tp0.f(ra2, chat, true);
            return;
        }
        List fragmentStack3 = eVar.getParentLayout().getFragmentStack();
        r6 = fragmentStack3.size() >= 2 ? (e) wr1.n(2, fragmentStack3) : null;
        eVar.finishFragment();
        dismiss();
        if (r6 instanceof qx1) {
            tp0.f(r6, chat, true);
        }
    }

    public final boolean e1() {
        return !xg2.V(wp7.w1(this.a).O0(Long.valueOf(-this.U1)));
    }

    public final boolean f1() {
        return d1() && xg2.N(a1());
    }

    public final void g1() {
        fh6 fh6Var = this.r2;
        goc gocVar = this.V1;
        int i = gocVar.boosts;
        int i2 = gocVar.next_level_boosts - gocVar.current_level_boosts;
        fh6Var.b++;
        fh6Var.a = lzg.a((i - r2) / i2, 0.0f, 1.0f);
        fh6Var.d0 = true;
        fh6Var.e0 = fh6Var.n;
        fh6Var.j(i, true);
        fh6Var.M.requestLayout();
        fh6Var.requestLayout();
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
        q28 f6 = q28.f(this.a);
        goc gocVar = this.V1;
        tj1 tj1Var = this.W1;
        tj1Var.getClass();
        tj1 tj1Var2 = new tj1();
        tj1Var2.a = tj1Var.a;
        tj1Var2.b = tj1Var.b;
        tj1Var2.c = tj1Var.c;
        tj1Var2.d = tj1Var.d;
        tj1Var2.e = tj1Var.e;
        tj1Var2.g = tj1Var.g;
        tj1Var2.h = tj1Var.h;
        tj1Var2.i = tj1Var.i;
        tj1Var2.j = tj1Var.j;
        tj1Var2.k = tj1Var.k;
        tj1Var2.m = tj1Var.m;
        byte b = 2;
        f6.m(q28.v3, gocVar, tj1Var2, Long.valueOf(this.U1));
        y71 y71Var = this.M2;
        if (y71Var != null) {
            TLRPC.ChatFull P0 = wp7.w1(this.a).P0(-this.U1);
            int max = Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0);
            if (max == 0) {
                q28.f(this.a).m(q28.u3, new Object[0]);
                dismiss();
                return false;
            }
            y71Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new j7(b));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.X1, transitionSet);
        gh6 gh6Var = this.X1;
        ip0 ip0Var = gh6Var.c;
        int indexOfChild = gh6Var.indexOfChild(gh6Var.b);
        ih6 ih6Var = gh6Var.e;
        if (ih6Var.Y1) {
            int indexOfChild2 = gh6Var.indexOfChild(gh6Var.d);
            gh6Var.removeView(gh6Var.d);
            gh6Var.d.removeView(gh6Var.a);
            gh6Var.d.removeView(ip0Var);
            LinearLayout linearLayout = new LinearLayout(gh6Var.getContext());
            gh6Var.d = linearLayout;
            linearLayout.setOrientation(0);
            gh6Var.d.setWeightSum(1.0f);
            gh6Var.d.addView(gh6Var.a, hyg.p(-2, -2, 1.0f, 0));
            gh6Var.d.addView(ip0Var, hyg.t(-2, -2, 48, 0, 2, 0, 0));
            gh6Var.addView(gh6Var.d, indexOfChild2, hyg.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = gh6Var.indexOfChild(gh6Var.a);
            gh6Var.removeView(gh6Var.a);
            TextView textView = new TextView(gh6Var.getContext());
            gh6Var.a = textView;
            textView.setTypeface(an.o());
            gh6Var.a.setTextSize(1, 20.0f);
            hrd.X(gh6Var.a, fqd.A6, ih6Var.K0);
            gh6Var.a.setGravity(17);
            gh6Var.addView(gh6Var.a, indexOfChild3, hyg.t(-2, -2, 1, 0, 22, 0, 0));
        }
        gh6Var.removeView(gh6Var.b);
        TextView textView2 = new TextView(gh6Var.getContext());
        gh6Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = gh6Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), gh6Var.b.getLineSpacingMultiplier() * 1.1f);
        gh6Var.b.setGravity(1);
        hrd.X(gh6Var.b, fqd.A6, ih6Var.K0);
        gh6Var.addView(gh6Var.b, indexOfChild, hyg.t(-2, -2, 1, 24, -2, 24, 17));
        this.X1.a.setText(Z0());
        TextView textView4 = this.X1.b;
        ft ftVar = wp7.w1(this.a).r4;
        boolean e1 = e1();
        int i6 = this.b2;
        String str = null;
        if (i6 == 20) {
            str = oo6.a0(null, null, e1 ? 2131749060 : 2131752280, Integer.valueOf(W0()));
        } else if (i6 == 24) {
            str = oo6.a0(null, null, e1 ? 2131749056 : 2131752277, Integer.valueOf(W0()));
        } else if (i6 == 29) {
            str = oo6.a0(null, null, 2131749059, Integer.valueOf(ftVar.t2.f()));
        } else if (i6 == 30) {
            str = oo6.a0(null, null, 2131752274, Integer.valueOf(ftVar.j2.f()));
        } else if (i6 == 35) {
            str = oo6.a0(null, null, 2131752281, Integer.valueOf(ftVar.k2.f()));
        } else if (i6 == 25) {
            if (e1) {
                f5 = ftVar.s2.f();
                i5 = 2131749057;
            } else {
                f5 = ftVar.n2.f();
                i5 = 2131752278;
            }
            str = oo6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i6 == 26) {
            if (e1) {
                f4 = ftVar.s2.f();
                i4 = 2131749052;
            } else {
                f4 = ftVar.n2.f();
                i4 = 2131752272;
            }
            str = oo6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i6 == 27) {
            str = oo6.a0(null, null, e1 ? 2131749054 : 2131752275, Integer.valueOf(ftVar.l2.f()));
        } else if (i6 == 28) {
            if (e1) {
                f3 = ftVar.u2.f();
                i3 = 2131749055;
            } else {
                f3 = ftVar.m2.f();
                i3 = 2131752276;
            }
            str = oo6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i6 == 22) {
            if (e1) {
                f2 = ftVar.r2.f();
                i2 = 2131749053;
            } else {
                f2 = ftVar.v2.f();
                i2 = 2131752273;
            }
            str = oo6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i6 == 23) {
            if (e1) {
                f = ftVar.o2.f();
                i = 2131749058;
            } else {
                f = ftVar.w2.f();
                i = 2131752279;
            }
            str = oo6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = Y0(false);
        }
        textView4.setText(an.X2(str));
        r1();
        gs4 gs4Var = this.J2;
        gs4Var.c(false);
        try {
            gs4Var.performHapticFeedback(3);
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
        String G = oo6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.p2;
            int i = this.a;
            if (z) {
                dfVar.X = an.X2(oo6.a0("RevokeLinkAlertChannel", null, 2131745582, wp7.w1(i).S2 + "/" + xg2.K(chat, false), chat.title));
            } else {
                dfVar.X = an.X2(oo6.a0("RevokeLinkAlert", null, 2131745583, wp7.w1(i).S2 + "/" + xg2.K(chat, false), chat.title));
            }
        } else if (this.p2) {
            dfVar.X = an.X2(oo6.a0("RevokeLinksAlertChannel", null, 2131745579, new Object[0]));
        } else {
            dfVar.X = an.X2(oo6.a0("RevokeLinksAlert", null, 2131745580, new Object[0]));
        }
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        alertDialog$Builder.j(oo6.M0(2131745585, null), new i04(this, arrayList, (byte) 21));
        dfVar.show();
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            hrd.X(textView, fqd.k7, this.K0);
        }
    }

    public final void l1(HashMap hashMap) {
        String str;
        HashMap hashMap2 = hashMap;
        if (TextUtils.isEmpty(this.P2)) {
            TLRPC.ChatFull P0 = wp7.w1(this.a).P0(this.I2.id);
            if (P0 == null) {
                dismiss();
                return;
            }
            if (this.I2.username != null) {
                str = "@" + this.I2.username;
            } else {
                TLRPC.TL_chatInviteExported tL_chatInviteExported = P0.exported_invite;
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
            long Q1 = wp7.w1(this.a).Q1(user.id);
            if (Q1 <= 0) {
                Q1 = cm3.j(wp7.w1(this.a).T2(user.id));
            }
            (Q1 >= 0 ? arrayList : arrayList2).add(user);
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
            dl.Z(this.a, arrayList3, 1, new dq3(this, (byte) 23));
            return;
        }
        Iterator it2 = hashSet.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            TLRPC.User user2 = (TLRPC.User) it2.next();
            long longValue = hashMap2 == null ? 0L : ((Long) hashMap2.get(Long.valueOf(user2.id))).longValue();
            boolean z3 = z;
            Iterator it3 = it2;
            voa b = voa.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.S = longValue;
            xoa.B(this.a).q0(b);
            if (b.S > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            an.h3(new sg6(this, (byte) 2));
        }
        dismiss();
    }

    @Override // d01
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 >= 0 || this.I0 != this.N2 || (u0 = fqd.u0(fqd.b5, this.K0)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.N2 = u0;
            u0(u0);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void m1(goc gocVar, boolean z) {
        this.V1 = gocVar;
        this.Y1 = z;
        t1();
    }

    public final void n1(tj1 tj1Var) {
        this.W1 = tj1Var;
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
        q28.f(this.a).b(this, q28.Y2);
        q28.f(this.a).b(this, q28.X2);
        q28.f(this.a).b(this, q28.W2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.a).n(this, q28.Y2);
        q28.f(this.a).n(this, q28.X2);
        q28.f(this.a).n(this, q28.W2);
    }

    public final void p1(TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        this.I2 = chat;
        this.P2 = str;
        this.S1 = !TextUtils.isEmpty(str) || xg2.y(3, chat);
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
        if ((i2 == 11 || i2 == 34) && !wp7.w1(this.a).T3()) {
            if (((arrayList3 == null || arrayList3.isEmpty()) && (arrayList2 == null || arrayList2.size() < this.v2.size())) || arrayList3 == null || arrayList2 == null) {
                return;
            }
            if (!(arrayList3.size() == 1 && arrayList2.size() == 1) && arrayList2.size() < arrayList3.size()) {
                return;
            }
            wg6 wg6Var = this.y2;
            if (wg6Var != null && wg6Var.getParent() != null) {
                ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            }
            wb wbVar = this.F2;
            if (wbVar != null && wbVar.getParent() != null) {
                ((ViewGroup) this.F2.getParent()).removeView(this.F2);
            }
            pn9 pn9Var = this.m1;
            if (pn9Var != null) {
                pn9Var.setPadding(0, 0, 0, 0);
            }
        }
    }

    public final void q1() {
        int i;
        this.o2 = new ArrayList();
        goc gocVar = this.V1;
        int i2 = gocVar != null ? gocVar.level + 1 : 1;
        if (this.b2 == 31) {
            i2 = 1;
        }
        wp7 w1 = wp7.w1(this.a);
        ft ftVar = w1.r4;
        np7 np7Var = w1.K3;
        int max = Math.max(10, np7Var != null ? np7Var.e(e1()) : 0);
        np7 np7Var2 = w1.L3;
        int max2 = Math.max(max, np7Var2 != null ? np7Var2.e(e1()) : 0);
        int max3 = e1() ? Math.max(Math.max(Math.max(Math.max(Math.max(max2, ftVar.p2.f()), ftVar.r2.f()), ftVar.o2.f()), ftVar.s2.f()), ftVar.u2.f()) : Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max2, ftVar.l2.f()), ftVar.m2.f()), ftVar.n2.f()), ftVar.v2.f()), ftVar.w2.f()), ftVar.j2.f()), ftVar.k2.f());
        ArrayList arrayList = null;
        while (i2 <= max3) {
            boolean e1 = e1();
            ArrayList arrayList2 = new ArrayList();
            wp7 w12 = wp7.w1(this.a);
            ft ftVar2 = w12.r4;
            if (!e1 && i2 >= ftVar2.k2.f()) {
                arrayList2.add(ch6.a(R.drawable.menu_feature_translate, 2131753615));
            }
            ch6 b = ch6.b(R.drawable.menu_feature_stories, i2, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!e1) {
                ch6 b2 = ch6.b(R.drawable.menu_feature_reactions, i2, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            np7 np7Var3 = w12.K3;
            int a = np7Var3 != null ? np7Var3.a(i2, false) : 0;
            np7 np7Var4 = w12.L3;
            int a2 = np7Var4 != null ? np7Var4.a(i2, e1) : 0;
            if (!e1 && a > 0) {
                arrayList2.add(ch6.b(R.drawable.menu_feature_color_name, 7, "BoostFeatureNameColor"));
            }
            if (!e1 && a > 0) {
                arrayList2.add(ch6.b(R.drawable.menu_feature_links, a, "BoostFeatureReplyColor"));
            }
            if (!e1 && i2 >= ftVar2.l2.f()) {
                arrayList2.add(ch6.a(R.drawable.menu_feature_links2, 2131753588));
            }
            if (a2 > 0) {
                arrayList2.add(ch6.b(R.drawable.menu_feature_color_profile, a2, e1 ? "BoostFeatureProfileColorGroup" : "BoostFeatureProfileColor"));
            }
            if (e1 && i2 >= ftVar2.t2.f()) {
                arrayList2.add(ch6.a(R.drawable.menu_feature_pack, 2131753606));
            }
            if (e1 ? i2 >= ftVar2.u2.f() : i2 >= ftVar2.m2.f()) {
                arrayList2.add(ch6.a(R.drawable.menu_feature_cover, e1 ? 2131753592 : 2131753593));
            }
            if (e1 && i2 >= ftVar2.p2.f()) {
                arrayList2.add(ch6.a(R.drawable.menu_feature_voice, 2131753583));
            }
            if (e1 ? i2 >= ftVar2.s2.f() : i2 >= ftVar2.n2.f()) {
                arrayList2.add(new ch6(R.drawable.menu_feature_status, 2131753602, -1, "1000+", null));
            }
            if (e1 ? i2 >= ftVar2.r2.f() : i2 >= ftVar2.v2.f()) {
                arrayList2.add(ch6.b(R.drawable.menu_feature_wallpaper, 8, e1 ? "BoostFeatureBackgroundGroup" : "BoostFeatureBackground"));
            }
            if (e1 ? i2 >= ftVar2.o2.f() : i2 >= ftVar2.w2.f()) {
                arrayList2.add(ch6.a(R.drawable.menu_feature_custombg, e1 ? 2131753607 : 2131753608));
            }
            if (!e1 && i2 >= ftVar2.j2.f()) {
                arrayList2.add(ch6.a(R.drawable.menu_feature_noads, 2131753584));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (0; i < arrayList.size(); i + 1) {
                    ch6 ch6Var = (ch6) arrayList.get(i);
                    ch6 ch6Var2 = (ch6) arrayList2.get(i);
                    int i3 = ch6Var.e;
                    i = (ch6Var2 != null && ((ch6Var.f && i3 > 2) || (ch6Var.a == ch6Var2.a && ch6Var.b == ch6Var2.b && TextUtils.equals(ch6Var.c, ch6Var2.c) && TextUtils.equals(ch6Var.d, ch6Var2.d) && i3 == ch6Var2.e))) ? i + 1 : 0;
                }
                i2++;
            }
            ArrayList arrayList3 = this.o2;
            arrayList3.add(new bh6(i2, arrayList3.isEmpty()));
            this.o2.addAll(arrayList2);
            arrayList = arrayList2;
            i2++;
        }
    }

    public final void r1() {
        String str = null;
        if (this.d2) {
            this.y2.c(oo6.M0(2131748772, null), false, false);
            return;
        }
        int i = this.b2;
        if (i != 19 && i != 32 && !f1()) {
            HashSet hashSet = this.s2;
            if (i != 11 && i != 34) {
                if (hashSet.size() <= 0) {
                    wg6 wg6Var = this.y2;
                    wg6Var.w = false;
                    wg6Var.d(true);
                    return;
                } else {
                    if (i == 2) {
                        str = oo6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i == 5) {
                        str = oo6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.y2.c(str, true, true);
                    return;
                }
            }
            wg6 wg6Var2 = this.y2;
            if (wg6Var2.O == null) {
                t23 t23Var = new t23(wg6Var2.getContext(), null);
                wg6Var2.O = t23Var;
                t23Var.setGravity(3);
                t23 t23Var2 = wg6Var2.O;
                int i2 = fqd.xi;
                int i3 = fqd.Bi;
                s23 s23Var = t23Var2.a;
                s23Var.u = i2;
                s23Var.v = i3;
                s23Var.b = 0.8f;
                wg6Var2.setClipChildren(false);
                wg6Var2.addView(wg6Var2.O, hyg.e(-1, 24, 16));
            }
            if (this.S1) {
                int size = hashSet.size();
                wg6 wg6Var3 = this.y2;
                if (size > 0) {
                    wg6Var3.c(oo6.M0(2131745175, null), true, true);
                } else {
                    wg6Var3.c(oo6.M0(2131754550, null), true, true);
                }
            } else {
                this.y2.c(oo6.M0(2131751964, null), true, true);
            }
            this.y2.O.a.c(hashSet.size(), true);
            this.y2.invalidate();
            return;
        }
        tj1 tj1Var = this.W1;
        boolean z = tj1Var.a;
        if ((z || tj1Var.b) && !tj1Var.l && !tj1Var.d) {
            boolean z2 = tj1Var.m;
            wg6 wg6Var4 = this.y2;
            if (z2) {
                wg6Var4.c(oo6.M0(2131747396, null), true, true);
                return;
            } else {
                wg6Var4.w = false;
                wg6Var4.d(true);
                return;
            }
        }
        y71 y71Var = this.M2;
        if (z) {
            boolean k = jq0.k();
            wg6 wg6Var5 = this.y2;
            if (k) {
                wg6Var5.c(oo6.M0(2131753546, null), true, true);
            } else {
                wg6Var5.c(oo6.M0(e1() ? 2131753580 : 2131753618, null), true, true);
            }
            this.A2.i(oo6.M0(2131753619, null), true, true);
            if (y71Var != null) {
                y71Var.i(oo6.M0(2131753580, null), true, true);
                return;
            }
            return;
        }
        if (tj1Var.m) {
            this.A2.i(oo6.M0(2131747396, null), true, true);
            if (y71Var != null) {
                y71Var.i(oo6.M0(2131747396, null), true, true);
            }
            this.y2.c(oo6.M0(2131747396, null), true, true);
            return;
        }
        if (jq0.k()) {
            if (y71Var != null) {
                y71Var.i(oo6.M0(2131753580, null), true, true);
            }
            this.A2.i(oo6.M0(2131753619, null), true, true);
            this.y2.c(oo6.M0(2131753546, null), true, true);
            return;
        }
        if (y71Var != null) {
            y71Var.i(oo6.M0(2131747396, null), true, true);
        }
        this.A2.i(oo6.M0(2131747396, null), true, true);
        this.y2.c(oo6.M0(2131747396, null), true, true);
    }

    public final void s1() {
        String M0;
        if (this.d2) {
            this.y2.c(oo6.M0(2131748772, null), false, false);
            return;
        }
        int i = this.b2;
        if (i == 19 || i == 32 || f1()) {
            boolean k = jq0.k();
            wg6 wg6Var = this.y2;
            if (!k) {
                wg6Var.n.setText(oo6.M0(e1() ? 2131753580 : 2131753618, null));
                return;
            }
            l09 l09Var = wg6Var.n;
            tj1 tj1Var = this.W1;
            if (tj1Var == null || !tj1Var.d) {
                M0 = oo6.M0(e1() ? 2131753580 : 2131753618, null);
            } else {
                M0 = oo6.M0(2131753546, null);
            }
            l09Var.setText(M0);
            tj1 tj1Var2 = this.W1;
            if (tj1Var2 == null || !tj1Var2.m) {
                return;
            }
            this.y2.n.setText(oo6.M0(2131747396, null));
            return;
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new gr2(R.drawable.msg_copy_filled, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) oo6.M0(2131751685, null));
            this.y2.n.setText(spannableStringBuilder);
            return;
        }
        if (aee.h(this.a).p() || wp7.w1(this.a).T3() || this.H2) {
            this.y2.n.setText(oo6.M0(2131747396, null));
            wg6 wg6Var2 = this.y2;
            wg6Var2.J.p = null;
            wg6Var2.L.setVisibility(8);
            return;
        }
        this.y2.n.setText(oo6.M0(2131748841, null));
        hh6 hh6Var = this.G2;
        if (hh6Var == null) {
            wg6 wg6Var3 = this.y2;
            wg6Var3.J.p = null;
            wg6Var3.L.setVisibility(8);
            return;
        }
        int i2 = hh6Var.b;
        int i3 = i2 + 1;
        int i4 = hh6Var.c;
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
        wg6 wg6Var4 = this.y2;
        wg6Var4.J.p = null;
        wg6Var4.L.setVisibility(8);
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
            if (i != 19 || xg2.N(a1())) {
                this.t1 = 0.24f;
                int i2 = this.e2;
                this.e2 = i2 + 1;
                this.T1 = i2;
                if (wp7.w1(this.a).r4.e2.f) {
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
                        if (!wp7.w1(this.a).T3()) {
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
