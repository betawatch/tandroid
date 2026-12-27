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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class kh6 extends e11 implements a38 {
    public static final /* synthetic */ int Q2 = 0;
    public z71 A2;
    public Runnable B2;
    public boolean C2;
    public tn9 D2;
    public final e E2;
    public wb F2;
    public jh6 G2;
    public boolean H2;
    public TLRPC.Chat I2;
    public final hs4 J2;
    public Runnable K2;
    public int L2;
    public final z71 M2;
    public int N2;
    public int O2;
    public String P2;
    public int R1;
    public boolean S1;
    public int T1;
    public long U1;
    public opc V1;
    public uj1 W1;
    public ih6 X1;
    public boolean Y1;
    public boolean Z1;
    public wf2 a2;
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
    public hh6 r2;
    public final HashSet s2;
    public final ArrayList t2;
    public final ArrayList u2;
    public ArrayList v2;
    public ArrayList w2;
    public ArrayList x2;
    public yg6 y2;
    public final TextView z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh6(int i, int i2, krd krdVar, Context context, e eVar) {
        super(context, eVar, false, c1(i), krdVar);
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
        E(ord.u0(ord.b5, this.K0));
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
            ConnectionsManager.getInstance(this.a).sendRequest(new pyc(), new tg6(this, b));
        } else if (i == 5) {
            this.C2 = true;
            t1();
            ConnectionsManager.getInstance(this.a).sendRequest(new asc((byte) 12), new tg6(this, b3));
        }
        s1();
        if (i == 32 || d1()) {
            hs4 hs4Var = new hs4(getContext());
            this.J2 = hs4Var;
            this.c.addView(hs4Var, tzg.c(-1.0f, -1));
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
            qsd.X(textView, ord.Bi, krdVar);
            textView.setOnClickListener(new sg6(this, b));
            int M = an.M(8.0f);
            int i3 = ord.xi;
            int u0 = ord.u0(i3, krdVar);
            int i4 = ord.X5;
            int p = gr2.p(ord.u0(i4, krdVar), e38.E1);
            e4a h0 = ord.h0(M, M, M, M, u0, p, p);
            msd M2 = qsd.M(i3);
            msd g = qsd.g(i4, e38.E1);
            textView.setBackground(h0);
            qsd.j(textView, h0, M2, g, krdVar);
        }
        if (i == 32) {
            ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            z71 z71Var = new z71(krdVar, context, true);
            this.M2 = z71Var;
            z71Var.k();
            z71Var.i(qo6.M0(2131753580, null), false, true);
            z71Var.setOnClickListener(new sg6(this, b2));
            this.b.addView(z71Var, tzg.d(-1, 48.0f, 80, 16.0f, 2.0f, 16.0f, 12.0f));
            this.b.post(new ug6(this, (byte) 3));
        }
        if (i == 19 || i == 18) {
            this.b.post(new ug6(this, (byte) 4));
        }
    }

    public static jh6 b1(int i, int i2) {
        jh6 jh6Var = new jh6();
        jh6Var.a = 0;
        jh6Var.d = null;
        jh6Var.e = null;
        jh6Var.f = null;
        jh6Var.b = 0;
        jh6Var.c = 0;
        if (i == 0) {
            jh6Var.b = kq7.w1(i2).r4.u1.f();
            jh6Var.c = kq7.w1(i2).r4.v1.f();
            jh6Var.a = R.drawable.msg_limit_pin;
            jh6Var.d = qo6.a0("LimitReachedPinDialogs", null, 2131748593, Integer.valueOf(jh6Var.b), Integer.valueOf(jh6Var.c));
            jh6Var.e = qo6.a0("LimitReachedPinDialogsPremium", null, 2131748591, Integer.valueOf(jh6Var.c));
            jh6Var.f = qo6.a0("LimitReachedPinDialogsLocked", null, 2131748592, Integer.valueOf(jh6Var.b));
            return jh6Var;
        }
        if (i == 33) {
            jh6Var.b = kq7.w1(i2).r4.y2.f();
            jh6Var.c = kq7.w1(i2).r4.z2.f();
            jh6Var.a = R.drawable.msg_limit_pin;
            jh6Var.d = qo6.a0(null, null, 2131748590, Integer.valueOf(jh6Var.b), Integer.valueOf(jh6Var.c));
            jh6Var.e = qo6.a0(null, null, 2131748588, Integer.valueOf(jh6Var.c));
            jh6Var.f = qo6.a0(null, null, 2131748589, Integer.valueOf(jh6Var.b));
            return jh6Var;
        }
        if (i == 2) {
            jh6Var.b = kq7.w1(i2).r4.y3.f();
            jh6Var.c = kq7.w1(i2).r4.w1.f();
            jh6Var.a = R.drawable.msg_limit_links;
            jh6Var.d = qo6.a0("LimitReachedPublicLinks", null, 2131748586, Integer.valueOf(jh6Var.b), Integer.valueOf(jh6Var.c));
            jh6Var.e = qo6.a0("LimitReachedPublicLinksPremium", null, 2131748584, Integer.valueOf(jh6Var.c));
            jh6Var.f = qo6.a0("LimitReachedPublicLinksLocked", null, 2131748585, Integer.valueOf(jh6Var.b));
            return jh6Var;
        }
        if (i == 12) {
            jh6Var.b = kq7.w1(i2).r4.L1.f();
            jh6Var.c = kq7.w1(i2).r4.K3.f();
            jh6Var.a = R.drawable.msg_limit_links;
            jh6Var.d = qo6.a0("LimitReachedFolderLinks", null, 2131748599, Integer.valueOf(jh6Var.b), Integer.valueOf(jh6Var.c));
            jh6Var.e = qo6.a0("LimitReachedFolderLinksPremium", null, 2131748597, Integer.valueOf(jh6Var.c));
            jh6Var.f = qo6.a0("LimitReachedFolderLinksLocked", null, 2131748598, Integer.valueOf(jh6Var.b));
            return jh6Var;
        }
        if (i == 13) {
            jh6Var.b = kq7.w1(i2).r4.U1.f();
            jh6Var.c = kq7.w1(i2).r4.L3.f();
            jh6Var.a = R.drawable.msg_limit_folder;
            jh6Var.d = qo6.a0("LimitReachedSharedFolders", null, 2131748582, Integer.valueOf(jh6Var.b), Integer.valueOf(jh6Var.c));
            jh6Var.e = qo6.a0("LimitReachedSharedFoldersPremium", null, 2131748580, Integer.valueOf(jh6Var.c));
            jh6Var.f = qo6.a0("LimitReachedSharedFoldersLocked", null, 2131748581, Integer.valueOf(jh6Var.b));
            return jh6Var;
        }
        if (i == 3) {
            jh6Var.b = kq7.w1(i2).r4.q1.f();
            jh6Var.c = kq7.w1(i2).r4.r1.f();
            jh6Var.a = R.drawable.msg_limit_folder;
            jh6Var.d = qo6.a0("LimitReachedFolders", null, 2131748596, Integer.valueOf(jh6Var.b), Integer.valueOf(jh6Var.c));
            jh6Var.e = qo6.a0("LimitReachedFoldersPremium", null, 2131748594, Integer.valueOf(jh6Var.c));
            jh6Var.f = qo6.a0("LimitReachedFoldersLocked", null, 2131748595, Integer.valueOf(jh6Var.b));
            return jh6Var;
        }
        if (i == 4) {
            jh6Var.b = kq7.w1(i2).r4.s1.f();
            jh6Var.c = kq7.w1(i2).r4.t1.f();
            jh6Var.a = R.drawable.msg_limit_chats;
            jh6Var.d = qo6.a0("LimitReachedChatInFolders", null, 2131748614, Integer.valueOf(jh6Var.b), Integer.valueOf(jh6Var.c));
            jh6Var.e = qo6.a0("LimitReachedChatInFoldersPremium", null, 2131748612, Integer.valueOf(jh6Var.c));
            jh6Var.f = qo6.a0("LimitReachedChatInFoldersLocked", null, 2131748613, Integer.valueOf(jh6Var.b));
            return jh6Var;
        }
        if (i == 5) {
            jh6Var.b = kq7.w1(i2).r4.C3.f();
            jh6Var.c = kq7.w1(i2).r4.D3.f();
            jh6Var.a = R.drawable.msg_limit_groups;
            jh6Var.d = qo6.a0("LimitReachedCommunities", null, 2131748611, Integer.valueOf(jh6Var.b), Integer.valueOf(jh6Var.c));
            jh6Var.e = qo6.a0("LimitReachedCommunitiesPremium", null, 2131748609, Integer.valueOf(jh6Var.c));
            jh6Var.f = qo6.a0("LimitReachedCommunitiesLocked", null, 2131748610, Integer.valueOf(jh6Var.b));
            return jh6Var;
        }
        if (i == 6) {
            jh6Var.b = 100;
            jh6Var.c = e38.d3;
            jh6Var.a = R.drawable.msg_limit_folder;
            jh6Var.d = qo6.a0("LimitReachedFileSize", null, 2131748602, "2 GB", "4 GB");
            jh6Var.e = qo6.a0("LimitReachedFileSizePremium", null, 2131748600, "4 GB");
            jh6Var.f = qo6.a0("LimitReachedFileSizeLocked", null, 2131748601, "2 GB");
            return jh6Var;
        }
        if (i == 7) {
            jh6Var.b = 3;
            jh6Var.c = 4;
            jh6Var.a = R.drawable.msg_limit_accounts;
            jh6Var.d = qo6.a0("LimitReachedAccounts", null, 2131748616, 3, Integer.valueOf(jh6Var.c));
            jh6Var.e = qo6.a0("LimitReachedAccountsPremium", null, 2131748615, Integer.valueOf(jh6Var.c));
            jh6Var.f = qo6.a0("LimitReachedAccountsPremium", null, 2131748615, Integer.valueOf(jh6Var.b));
            return jh6Var;
        }
        if (i == 11) {
            jh6Var.b = 0;
            jh6Var.c = 0;
            jh6Var.a = R.drawable.msg_limit_links;
            jh6Var.d = qo6.a0("LimitReachedAccounts", null, 2131748616, 0, Integer.valueOf(jh6Var.c));
            jh6Var.e = "";
            jh6Var.f = "";
            return jh6Var;
        }
        if (i == 14) {
            jh6Var.b = kq7.w1(i2).r4.M1.f();
            jh6Var.c = kq7.w1(i2).r4.N1.f();
            jh6Var.a = R.drawable.msg_limit_stories;
            jh6Var.d = qo6.H(',', "LimitReachedStoriesCount2First", jh6Var.b) + "\n" + qo6.H(',', "LimitReachedStoriesCount2Second", jh6Var.c);
            jh6Var.e = qo6.H(',', "LimitReachedStoriesCount2Premium", jh6Var.c);
            jh6Var.f = qo6.H(',', "LimitReachedStoriesCount2Premium", jh6Var.b);
            return jh6Var;
        }
        if (i == 15) {
            jh6Var.b = kq7.w1(i2).r4.Q1.f();
            jh6Var.c = kq7.w1(i2).r4.R1.f();
            jh6Var.a = R.drawable.msg_limit_stories;
            jh6Var.d = qo6.a0("LimitReachedStoriesWeekly", null, 2131748568, Integer.valueOf(jh6Var.b), Integer.valueOf(jh6Var.c));
            jh6Var.e = qo6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748567, Integer.valueOf(jh6Var.c));
            jh6Var.f = qo6.a0("LimitReachedStoriesWeeklyPremium", null, 2131748567, Integer.valueOf(jh6Var.b));
            return jh6Var;
        }
        if (i == 16) {
            jh6Var.b = kq7.w1(i2).r4.S1.f();
            jh6Var.c = kq7.w1(i2).r4.T1.f();
            jh6Var.a = R.drawable.msg_limit_stories;
            jh6Var.d = qo6.a0("LimitReachedStoriesMonthly", null, 2131748570, Integer.valueOf(jh6Var.b), Integer.valueOf(jh6Var.c));
            jh6Var.e = qo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(jh6Var.c));
            jh6Var.f = qo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(jh6Var.b));
            return jh6Var;
        }
        if (i != 18 && i != 32 && i != 20 && i != 24 && i != 27 && i != 28 && i != 25 && i != 30 && i != 35 && i != 29 && i != 22 && i != 23 && i != 19 && i != 21 && i != 26) {
            return jh6Var;
        }
        jh6Var.b = kq7.w1(i2).r4.S1.f();
        jh6Var.c = kq7.w1(i2).r4.T1.f();
        jh6Var.a = R.drawable.filled_limit_boost;
        jh6Var.d = qo6.a0("LimitReachedStoriesMonthly", null, 2131748570, Integer.valueOf(jh6Var.b), Integer.valueOf(jh6Var.c));
        jh6Var.e = qo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(jh6Var.c));
        jh6Var.f = qo6.a0("LimitReachedStoriesMonthlyPremium", null, 2131748569, Integer.valueOf(jh6Var.b));
        return jh6Var;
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

    public static void j1(e eVar, opc opcVar, uj1 uj1Var, long j, boolean z) {
        if (opcVar == null || uj1Var == null || eVar.getContext() == null) {
            return;
        }
        kh6 kh6Var = new kh6(32, eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getContext(), eVar);
        kh6Var.n1(uj1Var);
        kh6Var.m1(opcVar, true);
        kh6Var.o1(j);
        if (z) {
            eVar.showDialog(kh6Var);
        } else {
            kh6Var.show();
        }
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        return new ch6(this);
    }

    @Override // e11
    public final CharSequence F0() {
        int i = this.b2;
        if (i == 11) {
            return qo6.M0(2131752332, null);
        }
        if (i == 34) {
            return qo6.M0(2131752565, null);
        }
        if (i == 35) {
            return qo6.M0(2131743323, null);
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
                return qo6.M0(2131743323, null);
            case 19:
            case e38.S /* 30 */:
                return qo6.M0(e1() ? 2131753580 : 2131753618, null);
            case 31:
                return qo6.M0(2131753555, null);
            case 32:
                return qo6.M0(2131753580, null);
            default:
                return qo6.M0(2131748617, null);
        }
    }

    @Override // e11
    public final void L0(b6b b6bVar) {
        int i;
        Context context = b6bVar.getContext();
        z71 z71Var = new z71(this.K0, context, true);
        this.A2 = z71Var;
        z71Var.setFlickeringLoading(true);
        this.A2.i(qo6.M0(2131753619, null), false, true);
        byte b = 2;
        this.A2.setOnClickListener(new sg6(this, b));
        yg6 yg6Var = new yg6(this, context, this.K0);
        this.y2 = yg6Var;
        m6h.b(yg6Var, 0.02f, 1.2f);
        if (!this.r1 && (i = this.b2) != 18) {
            byte b2 = 20;
            if (i != 20 && i != 24 && i != 25 && i != 26 && i != 29 && i != 22 && i != 23 && i != 21 && i != 27 && i != 28 && i != 30 && i != 35) {
                wb wbVar = new wb(b2, context, this);
                this.F2 = wbVar;
                qsd.h(ord.b5, this.K0, wbVar);
                b6bVar.addView(this.F2, tzg.d(-1, 72.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        }
        yg6 yg6Var2 = this.y2;
        float f = (this.v0 / an.p) + 16.0f;
        b6bVar.addView(yg6Var2, tzg.d(-1, 48.0f, 80, f, 0.0f, f, 12.0f));
        int M = an.M(72.0f);
        oo9 oo9Var = this.m1;
        oo9Var.setPadding(0, 0, 0, M);
        oo9Var.setClipToPadding(false);
        oo9Var.setClipChildren(false);
        oo9Var.setOnItemClickListener(new uo4(this, (byte) 11));
        oo9Var.setOnItemLongClickListener(new vg6(this, b));
        this.y2.y.setOnClickListener(new j46(this, context, (byte) 6));
        this.y2.r.setOnClickListener(new sg6(this, (byte) 3));
        this.D2 = new tn9(oo9Var, true);
    }

    public final void U0(final ln6 ln6Var, boolean z) {
        if (!ln6Var.a() || z) {
            final byte b = 1;
            ln6Var.setLoading(true);
            kq7.w1(this.a).I0();
            long j = this.U1;
            int i = this.W1.g;
            final byte b2 = 0;
            jq0.a(-j, Arrays.asList(Integer.valueOf(i)), new qhe(this) { // from class: xg6
                public final /* synthetic */ kh6 b;

                {
                    this.b = this;
                }

                @Override // qhe
                public final void a(Object obj) {
                    byte b3 = b2;
                    ln6 ln6Var2 = ln6Var;
                    kh6 kh6Var = this.b;
                    switch (b3) {
                        case 0:
                            kq7.w1(kh6Var.a).I0().a(kh6Var.U1, new vo7(kh6Var, ln6Var2, (ppc) obj, (byte) 26));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    an.i3(new hc6(kh6Var, ln6Var2, (byte) 12), intValue * 1000);
                                    break;
                                } else {
                                    tp0.g(intValue);
                                }
                            }
                            ln6Var2.setLoading(false);
                            break;
                    }
                }
            }, new qhe(this) { // from class: xg6
                public final /* synthetic */ kh6 b;

                {
                    this.b = this;
                }

                @Override // qhe
                public final void a(Object obj) {
                    byte b3 = b;
                    ln6 ln6Var2 = ln6Var;
                    kh6 kh6Var = this.b;
                    switch (b3) {
                        case 0:
                            kq7.w1(kh6Var.a).I0().a(kh6Var.U1, new vo7(kh6Var, ln6Var2, (ppc) obj, (byte) 26));
                            break;
                        default:
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                int intValue = Utilities.z(tL_error.text).intValue();
                                if (intValue <= 5) {
                                    an.i3(new hc6(kh6Var, ln6Var2, (byte) 12), intValue * 1000);
                                    break;
                                } else {
                                    tp0.g(intValue);
                                }
                            }
                            ln6Var2.setLoading(false);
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
        z71 z71Var = this.M2;
        if (z71Var == null || !z71Var.isAttachedToWindow()) {
            U0(this.y2, false);
        } else {
            U0(z71Var, false);
        }
    }

    public int W0() {
        return 0;
    }

    public final String X0() {
        opc opcVar = this.V1;
        if (opcVar != null && !TextUtils.isEmpty(opcVar.boost_url)) {
            return this.V1.boost_url;
        }
        int i = this.a;
        long j = this.U1;
        kq7 w1 = kq7.w1(i);
        long j2 = -j;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(j2));
        if (TextUtils.isEmpty(yg2.K(O0, false))) {
            return qz6.m(j2, "https://t.me/boost/?c=");
        }
        return "https://t.me/boost/" + yg2.K(O0, false);
    }

    public final String Y0(boolean z) {
        String str;
        int i;
        if (this.b2 == 32) {
            TLRPC.Chat a1 = a1();
            TLRPC.ChatFull P0 = kq7.w1(this.a).P0(-this.U1);
            return qo6.G(Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0), "BoostingRemoveRestrictionsSubtitle", a1 == null ? "" : a1.title);
        }
        TLRPC.Chat O0 = kq7.w1(this.a).O0(Long.valueOf(-this.U1));
        if (O0 == null) {
            str = qo6.M0(e1() ? 2131754872 : 2131754900, null);
        } else {
            str = O0.title;
        }
        opc opcVar = this.V1;
        boolean z2 = opcVar.boosts == opcVar.current_level_boosts;
        if (f1() && this.V1.next_level_boosts != 0 && z) {
            i = e1() ? 2131749062 : 2131752283;
            opc opcVar2 = this.V1;
            int i2 = opcVar2.next_level_boosts - opcVar2.boosts;
            return qo6.a0(null, null, i, str, qo6.G(i2, "MoreBoosts", Integer.valueOf(i2)));
        }
        if (z2 && this.W1.d) {
            if (this.V1.level == 1) {
                return qo6.a0(null, null, e1() ? 2131749135 : 2131752386, new Object[0]);
            }
            return qo6.a0(null, null, e1() ? 2131749134 : 2131752385, Integer.valueOf(this.V1.level), qo6.G(this.V1.level, "BoostStories", new Object[0]));
        }
        boolean z3 = this.W1.d;
        opc opcVar3 = this.V1;
        if (z3) {
            if (opcVar3.level == 0) {
                i = e1() ? 2131749062 : 2131752283;
                opc opcVar4 = this.V1;
                int i3 = opcVar4.next_level_boosts - opcVar4.boosts;
                return qo6.a0(null, null, i, str, qo6.G(i3, "MoreBoosts", Integer.valueOf(i3)));
            }
            if (opcVar3.next_level_boosts == 0) {
                return qo6.a0(null, null, e1() ? 2131749134 : 2131752385, Integer.valueOf(this.V1.level), qo6.G(this.V1.level + 1, "BoostStories", new Object[0]));
            }
            i = e1() ? 2131749062 : 2131752283;
            opc opcVar5 = this.V1;
            int i4 = opcVar5.next_level_boosts - opcVar5.boosts;
            return qo6.a0(null, null, i, str, qo6.G(i4, "MoreBoosts", Integer.valueOf(i4)));
        }
        if (opcVar3.level == 0) {
            i = e1() ? 2131749062 : 2131752283;
            opc opcVar6 = this.V1;
            int i5 = opcVar6.next_level_boosts - opcVar6.boosts;
            return qo6.a0(null, null, i, str, qo6.G(i5, "MoreBoosts", Integer.valueOf(i5)));
        }
        if (opcVar3.next_level_boosts == 0) {
            return qo6.a0(null, null, e1() ? 2131749134 : 2131752385, Integer.valueOf(this.V1.level), qo6.G(this.V1.level + 1, "BoostStories", new Object[0]));
        }
        i = e1() ? 2131749062 : 2131752283;
        opc opcVar7 = this.V1;
        int i6 = opcVar7.next_level_boosts - opcVar7.boosts;
        return qo6.a0(null, null, i, str, qo6.G(i6, "MoreBoosts", Integer.valueOf(i6)));
    }

    public final String Z0() {
        opc opcVar = this.V1;
        if (opcVar.next_level_boosts == 0) {
            return qo6.a0("BoostsMaxLevelReached", null, 2131753113, new Object[0]);
        }
        if (opcVar.level > 0 && !this.W1.d) {
            return qo6.M0(e1() ? 2131753580 : 2131753618, null);
        }
        boolean z = this.Y1;
        int i = this.b2;
        if (!z) {
            if (i == 32) {
                return qo6.M0(e1() ? 2131753580 : 2131753618, null);
            }
            if (this.W1.d) {
                return qo6.M0(e1() ? 2131742185 : 2131742187, null);
            }
            return qo6.M0(e1() ? 2131753482 : 2131753483, null);
        }
        if (i == 32) {
            return qo6.M0(e1() ? 2131753580 : 2131753618, null);
        }
        TLRPC.Chat O0 = kq7.w1(this.a).O0(Long.valueOf(-this.U1));
        if (this.W1.d) {
            return qo6.a0("YouBoostedChannel2", null, 2131742186, O0.title);
        }
        return qo6.M0(e1() ? 2131753580 : 2131753618, null);
    }

    public final TLRPC.Chat a1() {
        return kq7.w1(this.a).O0(Long.valueOf(-this.U1));
    }

    public final boolean d1() {
        int i = this.b2;
        return i == 19 || i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 27 || i == 28 || i == 23 || i == 30 || i == 35;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull P0;
        if (i != e38.Y2) {
            if (i != e38.X2) {
                if (i == e38.W2) {
                    dismiss();
                    return;
                }
                return;
            }
            ppc ppcVar = (ppc) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            int intValue2 = ((Integer) objArr[2]).intValue();
            opc opcVar = (opc) objArr[3];
            if (opcVar == null || this.W1 == null) {
                return;
            }
            this.V1.boosts += intValue;
            if (this.b2 == 32 && (P0 = kq7.w1(this.a).P0(-this.U1)) != null) {
                P0.boosts_applied += intValue;
            }
            g1();
            m1(opcVar, this.Y1);
            uj1 uj1Var = this.W1;
            uj1Var.m = this.V1.next_level_boosts <= 0;
            uj1Var.l = true;
            uj1Var.a(ppcVar);
            if (i1()) {
                q51 Q = new x51(this.c, this.K0).Q(R.raw.ic_boosts_replace, 30, qo6.G(intValue, "BoostingReassignedFromPlural", qo6.G(intValue2, "BoostingFromOtherChannel", new Object[0])));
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
        if (lastFragment instanceof nc2) {
            List fragmentStack = eVar.getParentLayout().getFragmentStack();
            e eVar2 = fragmentStack.size() >= 2 ? (e) xr1.n(2, fragmentStack) : null;
            e eVar3 = fragmentStack.size() >= 3 ? (e) xr1.n(3, fragmentStack) : null;
            r6 = fragmentStack.size() >= 4 ? (e) xr1.n(4, fragmentStack) : null;
            if (eVar2 instanceof cd2) {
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
        if ((lastFragment instanceof rx1) && booleanValue) {
            tp0.f(lastFragment, chat, true);
            return;
        }
        if ((lastFragment instanceof uk1) && booleanValue) {
            List fragmentStack2 = eVar.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            for (int size = fragmentStack2.size() - 2; size >= 0; size--) {
                e eVar4 = (e) fragmentStack2.get(size);
                if ((eVar4 instanceof rx1) || (eVar4 instanceof zp3)) {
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
        lvb lvbVar = lvb.K2;
        if (!booleanValue) {
            if (lvbVar == null || !lvbVar.d) {
                dismiss();
                tp0.f(LaunchActivity.R(), chat, false);
                return;
            }
            rx1 ra = rx1.ra(-chat.id);
            LaunchActivity.R().presentFragment(ra, false, false);
            lvb.w();
            dismiss();
            tp0.f(ra, chat, false);
            return;
        }
        if (lvbVar != null && lvbVar.d) {
            rx1 ra2 = rx1.ra(-chat.id);
            LaunchActivity.R().presentFragment(ra2, false, false);
            lvb.w();
            dismiss();
            tp0.f(ra2, chat, true);
            return;
        }
        List fragmentStack3 = eVar.getParentLayout().getFragmentStack();
        r6 = fragmentStack3.size() >= 2 ? (e) xr1.n(2, fragmentStack3) : null;
        eVar.finishFragment();
        dismiss();
        if (r6 instanceof rx1) {
            tp0.f(r6, chat, true);
        }
    }

    public final boolean e1() {
        return !yg2.V(kq7.w1(this.a).O0(Long.valueOf(-this.U1)));
    }

    public final boolean f1() {
        return d1() && yg2.N(a1());
    }

    public final void g1() {
        hh6 hh6Var = this.r2;
        opc opcVar = this.V1;
        int i = opcVar.boosts;
        int i2 = opcVar.next_level_boosts - opcVar.current_level_boosts;
        hh6Var.b++;
        hh6Var.a = x0h.a((i - r2) / i2, 0.0f, 1.0f);
        hh6Var.d0 = true;
        hh6Var.e0 = hh6Var.n;
        hh6Var.j(i, true);
        hh6Var.M.requestLayout();
        hh6Var.requestLayout();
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
        e38 f6 = e38.f(this.a);
        opc opcVar = this.V1;
        uj1 uj1Var = this.W1;
        uj1Var.getClass();
        uj1 uj1Var2 = new uj1();
        uj1Var2.a = uj1Var.a;
        uj1Var2.b = uj1Var.b;
        uj1Var2.c = uj1Var.c;
        uj1Var2.d = uj1Var.d;
        uj1Var2.e = uj1Var.e;
        uj1Var2.g = uj1Var.g;
        uj1Var2.h = uj1Var.h;
        uj1Var2.i = uj1Var.i;
        uj1Var2.j = uj1Var.j;
        uj1Var2.k = uj1Var.k;
        uj1Var2.m = uj1Var.m;
        byte b = 2;
        f6.m(e38.v3, opcVar, uj1Var2, Long.valueOf(this.U1));
        z71 z71Var = this.M2;
        if (z71Var != null) {
            TLRPC.ChatFull P0 = kq7.w1(this.a).P0(-this.U1);
            int max = Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0);
            if (max == 0) {
                e38.f(this.a).m(e38.u3, new Object[0]);
                dismiss();
                return false;
            }
            z71Var.c(max, true);
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new j7(b));
        transitionSet.setOrdering(0);
        TransitionManager.beginDelayedTransition(this.X1, transitionSet);
        ih6 ih6Var = this.X1;
        ip0 ip0Var = ih6Var.c;
        int indexOfChild = ih6Var.indexOfChild(ih6Var.b);
        kh6 kh6Var = ih6Var.e;
        if (kh6Var.Y1) {
            int indexOfChild2 = ih6Var.indexOfChild(ih6Var.d);
            ih6Var.removeView(ih6Var.d);
            ih6Var.d.removeView(ih6Var.a);
            ih6Var.d.removeView(ip0Var);
            LinearLayout linearLayout = new LinearLayout(ih6Var.getContext());
            ih6Var.d = linearLayout;
            linearLayout.setOrientation(0);
            ih6Var.d.setWeightSum(1.0f);
            ih6Var.d.addView(ih6Var.a, tzg.p(-2, -2, 1.0f, 0));
            ih6Var.d.addView(ip0Var, tzg.t(-2, -2, 48, 0, 2, 0, 0));
            ih6Var.addView(ih6Var.d, indexOfChild2, tzg.t(-2, -2, 1, 25, 22, 12, 9));
        } else {
            int indexOfChild3 = ih6Var.indexOfChild(ih6Var.a);
            ih6Var.removeView(ih6Var.a);
            TextView textView = new TextView(ih6Var.getContext());
            ih6Var.a = textView;
            textView.setTypeface(an.o());
            ih6Var.a.setTextSize(1, 20.0f);
            qsd.X(ih6Var.a, ord.A6, kh6Var.K0);
            ih6Var.a.setGravity(17);
            ih6Var.addView(ih6Var.a, indexOfChild3, tzg.t(-2, -2, 1, 0, 22, 0, 0));
        }
        ih6Var.removeView(ih6Var.b);
        TextView textView2 = new TextView(ih6Var.getContext());
        ih6Var.b = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = ih6Var.b;
        textView3.setLineSpacing(textView3.getLineSpacingExtra(), ih6Var.b.getLineSpacingMultiplier() * 1.1f);
        ih6Var.b.setGravity(1);
        qsd.X(ih6Var.b, ord.A6, kh6Var.K0);
        ih6Var.addView(ih6Var.b, indexOfChild, tzg.t(-2, -2, 1, 24, -2, 24, 17));
        this.X1.a.setText(Z0());
        TextView textView4 = this.X1.b;
        ft ftVar = kq7.w1(this.a).r4;
        boolean e1 = e1();
        int i6 = this.b2;
        String str = null;
        if (i6 == 20) {
            str = qo6.a0(null, null, e1 ? 2131749060 : 2131752280, Integer.valueOf(W0()));
        } else if (i6 == 24) {
            str = qo6.a0(null, null, e1 ? 2131749056 : 2131752277, Integer.valueOf(W0()));
        } else if (i6 == 29) {
            str = qo6.a0(null, null, 2131749059, Integer.valueOf(ftVar.u2.f()));
        } else if (i6 == 30) {
            str = qo6.a0(null, null, 2131752274, Integer.valueOf(ftVar.k2.f()));
        } else if (i6 == 35) {
            str = qo6.a0(null, null, 2131752281, Integer.valueOf(ftVar.l2.f()));
        } else if (i6 == 25) {
            if (e1) {
                f5 = ftVar.t2.f();
                i5 = 2131749057;
            } else {
                f5 = ftVar.o2.f();
                i5 = 2131752278;
            }
            str = qo6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i6 == 26) {
            if (e1) {
                f4 = ftVar.t2.f();
                i4 = 2131749052;
            } else {
                f4 = ftVar.o2.f();
                i4 = 2131752272;
            }
            str = qo6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i6 == 27) {
            str = qo6.a0(null, null, e1 ? 2131749054 : 2131752275, Integer.valueOf(ftVar.m2.f()));
        } else if (i6 == 28) {
            if (e1) {
                f3 = ftVar.v2.f();
                i3 = 2131749055;
            } else {
                f3 = ftVar.n2.f();
                i3 = 2131752276;
            }
            str = qo6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i6 == 22) {
            if (e1) {
                f2 = ftVar.s2.f();
                i2 = 2131749053;
            } else {
                f2 = ftVar.w2.f();
                i2 = 2131752273;
            }
            str = qo6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i6 == 23) {
            if (e1) {
                f = ftVar.p2.f();
                i = 2131749058;
            } else {
                f = ftVar.x2.f();
                i = 2131752279;
            }
            str = qo6.a0(null, null, i, Integer.valueOf(f));
        }
        if (str == null) {
            str = Y0(false);
        }
        textView4.setText(an.X2(str));
        r1();
        hs4 hs4Var = this.J2;
        hs4Var.c(false);
        try {
            hs4Var.performHapticFeedback(3);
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
        String G = qo6.G(arrayList.size(), "RevokeLinks", new Object[0]);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = G;
        if (arrayList.size() == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(0);
            boolean z = this.p2;
            int i = this.a;
            if (z) {
                dfVar.X = an.X2(qo6.a0("RevokeLinkAlertChannel", null, 2131745582, kq7.w1(i).S2 + "/" + yg2.K(chat, false), chat.title));
            } else {
                dfVar.X = an.X2(qo6.a0("RevokeLinkAlert", null, 2131745583, kq7.w1(i).S2 + "/" + yg2.K(chat, false), chat.title));
            }
        } else if (this.p2) {
            dfVar.X = an.X2(qo6.a0("RevokeLinksAlertChannel", null, 2131745579, new Object[0]));
        } else {
            dfVar.X = an.X2(qo6.a0("RevokeLinksAlert", null, 2131745580, new Object[0]));
        }
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.j(qo6.M0(2131745585, null), new j04(this, arrayList, (byte) 21));
        dfVar.show();
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, this.K0);
        }
    }

    public final void l1(HashMap hashMap) {
        String str;
        HashMap hashMap2 = hashMap;
        if (TextUtils.isEmpty(this.P2)) {
            TLRPC.ChatFull P0 = kq7.w1(this.a).P0(this.I2.id);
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
            long Q1 = kq7.w1(this.a).Q1(user.id);
            if (Q1 <= 0) {
                Q1 = dm3.j(kq7.w1(this.a).T2(user.id));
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
            dl.Z(this.a, arrayList3, 1, new eq3(this, (byte) 23));
            return;
        }
        Iterator it2 = hashSet.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            TLRPC.User user2 = (TLRPC.User) it2.next();
            long longValue = hashMap2 == null ? 0L : ((Long) hashMap2.get(Long.valueOf(user2.id))).longValue();
            boolean z3 = z;
            Iterator it3 = it2;
            upa b = upa.b(str2, user2.id, null, null, null, true, null, null, null, false, 0, 0, null, false);
            b.S = longValue;
            wpa.B(this.a).q0(b);
            if (b.S > 0) {
                z2 = z3;
            }
            hashMap2 = hashMap;
            z = z3;
            it2 = it3;
        }
        if (!z2) {
            an.h3(new ug6(this, (byte) 2));
        }
        dismiss();
    }

    @Override // d01
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 >= 0 || this.I0 != this.N2 || (u0 = ord.u0(ord.b5, this.K0)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.N2 = u0;
            u0(u0);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void m1(opc opcVar, boolean z) {
        this.V1 = opcVar;
        this.Y1 = z;
        t1();
    }

    public final void n1(uj1 uj1Var) {
        this.W1 = uj1Var;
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
        e38.f(this.a).b(this, e38.Y2);
        e38.f(this.a).b(this, e38.X2);
        e38.f(this.a).b(this, e38.W2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.a).n(this, e38.Y2);
        e38.f(this.a).n(this, e38.X2);
        e38.f(this.a).n(this, e38.W2);
    }

    public final void p1(TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        this.I2 = chat;
        this.P2 = str;
        this.S1 = !TextUtils.isEmpty(str) || yg2.y(3, chat);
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
        if ((i2 == 11 || i2 == 34) && !kq7.w1(this.a).T3()) {
            if (((arrayList3 == null || arrayList3.isEmpty()) && (arrayList2 == null || arrayList2.size() < this.v2.size())) || arrayList3 == null || arrayList2 == null) {
                return;
            }
            if (!(arrayList3.size() == 1 && arrayList2.size() == 1) && arrayList2.size() < arrayList3.size()) {
                return;
            }
            yg6 yg6Var = this.y2;
            if (yg6Var != null && yg6Var.getParent() != null) {
                ((ViewGroup) this.y2.getParent()).removeView(this.y2);
            }
            wb wbVar = this.F2;
            if (wbVar != null && wbVar.getParent() != null) {
                ((ViewGroup) this.F2.getParent()).removeView(this.F2);
            }
            oo9 oo9Var = this.m1;
            if (oo9Var != null) {
                oo9Var.setPadding(0, 0, 0, 0);
            }
        }
    }

    public final void q1() {
        int i;
        this.o2 = new ArrayList();
        opc opcVar = this.V1;
        int i2 = opcVar != null ? opcVar.level + 1 : 1;
        if (this.b2 == 31) {
            i2 = 1;
        }
        kq7 w1 = kq7.w1(this.a);
        ft ftVar = w1.r4;
        bq7 bq7Var = w1.K3;
        int max = Math.max(10, bq7Var != null ? bq7Var.e(e1()) : 0);
        bq7 bq7Var2 = w1.L3;
        int max2 = Math.max(max, bq7Var2 != null ? bq7Var2.e(e1()) : 0);
        int max3 = e1() ? Math.max(Math.max(Math.max(Math.max(Math.max(max2, ftVar.q2.f()), ftVar.s2.f()), ftVar.p2.f()), ftVar.t2.f()), ftVar.v2.f()) : Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(max2, ftVar.m2.f()), ftVar.n2.f()), ftVar.o2.f()), ftVar.w2.f()), ftVar.x2.f()), ftVar.k2.f()), ftVar.l2.f());
        ArrayList arrayList = null;
        while (i2 <= max3) {
            boolean e1 = e1();
            ArrayList arrayList2 = new ArrayList();
            kq7 w12 = kq7.w1(this.a);
            ft ftVar2 = w12.r4;
            if (!e1 && i2 >= ftVar2.l2.f()) {
                arrayList2.add(eh6.a(R.drawable.menu_feature_translate, 2131753615));
            }
            eh6 b = eh6.b(R.drawable.menu_feature_stories, i2, "BoostFeatureStoriesPerDay");
            b.f = true;
            arrayList2.add(b);
            if (!e1) {
                eh6 b2 = eh6.b(R.drawable.menu_feature_reactions, i2, "BoostFeatureCustomReaction");
                b2.f = true;
                arrayList2.add(b2);
            }
            bq7 bq7Var3 = w12.K3;
            int a = bq7Var3 != null ? bq7Var3.a(i2, false) : 0;
            bq7 bq7Var4 = w12.L3;
            int a2 = bq7Var4 != null ? bq7Var4.a(i2, e1) : 0;
            if (!e1 && a > 0) {
                arrayList2.add(eh6.b(R.drawable.menu_feature_color_name, 7, "BoostFeatureNameColor"));
            }
            if (!e1 && a > 0) {
                arrayList2.add(eh6.b(R.drawable.menu_feature_links, a, "BoostFeatureReplyColor"));
            }
            if (!e1 && i2 >= ftVar2.m2.f()) {
                arrayList2.add(eh6.a(R.drawable.menu_feature_links2, 2131753588));
            }
            if (a2 > 0) {
                arrayList2.add(eh6.b(R.drawable.menu_feature_color_profile, a2, e1 ? "BoostFeatureProfileColorGroup" : "BoostFeatureProfileColor"));
            }
            if (e1 && i2 >= ftVar2.u2.f()) {
                arrayList2.add(eh6.a(R.drawable.menu_feature_pack, 2131753606));
            }
            if (e1 ? i2 >= ftVar2.v2.f() : i2 >= ftVar2.n2.f()) {
                arrayList2.add(eh6.a(R.drawable.menu_feature_cover, e1 ? 2131753592 : 2131753593));
            }
            if (e1 && i2 >= ftVar2.q2.f()) {
                arrayList2.add(eh6.a(R.drawable.menu_feature_voice, 2131753583));
            }
            if (e1 ? i2 >= ftVar2.t2.f() : i2 >= ftVar2.o2.f()) {
                arrayList2.add(new eh6(R.drawable.menu_feature_status, 2131753602, -1, "1000+", null));
            }
            if (e1 ? i2 >= ftVar2.s2.f() : i2 >= ftVar2.w2.f()) {
                arrayList2.add(eh6.b(R.drawable.menu_feature_wallpaper, 8, e1 ? "BoostFeatureBackgroundGroup" : "BoostFeatureBackground"));
            }
            if (e1 ? i2 >= ftVar2.p2.f() : i2 >= ftVar2.x2.f()) {
                arrayList2.add(eh6.a(R.drawable.menu_feature_custombg, e1 ? 2131753607 : 2131753608));
            }
            if (!e1 && i2 >= ftVar2.k2.f()) {
                arrayList2.add(eh6.a(R.drawable.menu_feature_noads, 2131753584));
            }
            Collections.reverse(arrayList2);
            if (arrayList != null && arrayList.size() == arrayList2.size()) {
                for (0; i < arrayList.size(); i + 1) {
                    eh6 eh6Var = (eh6) arrayList.get(i);
                    eh6 eh6Var2 = (eh6) arrayList2.get(i);
                    int i3 = eh6Var.e;
                    i = (eh6Var2 != null && ((eh6Var.f && i3 > 2) || (eh6Var.a == eh6Var2.a && eh6Var.b == eh6Var2.b && TextUtils.equals(eh6Var.c, eh6Var2.c) && TextUtils.equals(eh6Var.d, eh6Var2.d) && i3 == eh6Var2.e))) ? i + 1 : 0;
                }
                i2++;
            }
            ArrayList arrayList3 = this.o2;
            arrayList3.add(new dh6(i2, arrayList3.isEmpty()));
            this.o2.addAll(arrayList2);
            arrayList = arrayList2;
            i2++;
        }
    }

    public final void r1() {
        String str = null;
        if (this.d2) {
            this.y2.c(qo6.M0(2131748772, null), false, false);
            return;
        }
        int i = this.b2;
        if (i != 19 && i != 32 && !f1()) {
            HashSet hashSet = this.s2;
            if (i != 11 && i != 34) {
                if (hashSet.size() <= 0) {
                    yg6 yg6Var = this.y2;
                    yg6Var.w = false;
                    yg6Var.d(true);
                    return;
                } else {
                    if (i == 2) {
                        str = qo6.G(hashSet.size(), "RevokeLinks", new Object[0]);
                    } else if (i == 5) {
                        str = qo6.G(hashSet.size(), "LeaveCommunities", new Object[0]);
                    }
                    this.y2.c(str, true, true);
                    return;
                }
            }
            yg6 yg6Var2 = this.y2;
            if (yg6Var2.O == null) {
                u23 u23Var = new u23(yg6Var2.getContext(), null);
                yg6Var2.O = u23Var;
                u23Var.setGravity(3);
                u23 u23Var2 = yg6Var2.O;
                int i2 = ord.xi;
                int i3 = ord.Bi;
                t23 t23Var = u23Var2.a;
                t23Var.u = i2;
                t23Var.v = i3;
                t23Var.b = 0.8f;
                yg6Var2.setClipChildren(false);
                yg6Var2.addView(yg6Var2.O, tzg.e(-1, 24, 16));
            }
            if (this.S1) {
                int size = hashSet.size();
                yg6 yg6Var3 = this.y2;
                if (size > 0) {
                    yg6Var3.c(qo6.M0(2131745175, null), true, true);
                } else {
                    yg6Var3.c(qo6.M0(2131754550, null), true, true);
                }
            } else {
                this.y2.c(qo6.M0(2131751964, null), true, true);
            }
            this.y2.O.a.c(hashSet.size(), true);
            this.y2.invalidate();
            return;
        }
        uj1 uj1Var = this.W1;
        boolean z = uj1Var.a;
        if ((z || uj1Var.b) && !uj1Var.l && !uj1Var.d) {
            boolean z2 = uj1Var.m;
            yg6 yg6Var4 = this.y2;
            if (z2) {
                yg6Var4.c(qo6.M0(2131747396, null), true, true);
                return;
            } else {
                yg6Var4.w = false;
                yg6Var4.d(true);
                return;
            }
        }
        z71 z71Var = this.M2;
        if (z) {
            boolean k = jq0.k();
            yg6 yg6Var5 = this.y2;
            if (k) {
                yg6Var5.c(qo6.M0(2131753546, null), true, true);
            } else {
                yg6Var5.c(qo6.M0(e1() ? 2131753580 : 2131753618, null), true, true);
            }
            this.A2.i(qo6.M0(2131753619, null), true, true);
            if (z71Var != null) {
                z71Var.i(qo6.M0(2131753580, null), true, true);
                return;
            }
            return;
        }
        if (uj1Var.m) {
            this.A2.i(qo6.M0(2131747396, null), true, true);
            if (z71Var != null) {
                z71Var.i(qo6.M0(2131747396, null), true, true);
            }
            this.y2.c(qo6.M0(2131747396, null), true, true);
            return;
        }
        if (jq0.k()) {
            if (z71Var != null) {
                z71Var.i(qo6.M0(2131753580, null), true, true);
            }
            this.A2.i(qo6.M0(2131753619, null), true, true);
            this.y2.c(qo6.M0(2131753546, null), true, true);
            return;
        }
        if (z71Var != null) {
            z71Var.i(qo6.M0(2131747396, null), true, true);
        }
        this.A2.i(qo6.M0(2131747396, null), true, true);
        this.y2.c(qo6.M0(2131747396, null), true, true);
    }

    public final void s1() {
        String M0;
        if (this.d2) {
            this.y2.c(qo6.M0(2131748772, null), false, false);
            return;
        }
        int i = this.b2;
        if (i == 19 || i == 32 || f1()) {
            boolean k = jq0.k();
            yg6 yg6Var = this.y2;
            if (!k) {
                yg6Var.n.setText(qo6.M0(e1() ? 2131753580 : 2131753618, null));
                return;
            }
            l19 l19Var = yg6Var.n;
            uj1 uj1Var = this.W1;
            if (uj1Var == null || !uj1Var.d) {
                M0 = qo6.M0(e1() ? 2131753580 : 2131753618, null);
            } else {
                M0 = qo6.M0(2131753546, null);
            }
            l19Var.setText(M0);
            uj1 uj1Var2 = this.W1;
            if (uj1Var2 == null || !uj1Var2.m) {
                return;
            }
            this.y2.n.setText(qo6.M0(2131747396, null));
            return;
        }
        if (i == 18 || i == 20 || i == 24 || i == 25 || i == 26 || i == 29 || i == 22 || i == 23 || i == 21 || i == 27 || i == 28 || i == 30 || i == 35) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
            spannableStringBuilder.setSpan(new hr2(R.drawable.msg_copy_filled, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) qo6.M0(2131751685, null));
            this.y2.n.setText(spannableStringBuilder);
            return;
        }
        if (mfe.h(this.a).p() || kq7.w1(this.a).T3() || this.H2) {
            this.y2.n.setText(qo6.M0(2131747396, null));
            yg6 yg6Var2 = this.y2;
            yg6Var2.J.p = null;
            yg6Var2.L.setVisibility(8);
            return;
        }
        this.y2.n.setText(qo6.M0(2131748841, null));
        jh6 jh6Var = this.G2;
        if (jh6Var == null) {
            yg6 yg6Var3 = this.y2;
            yg6Var3.J.p = null;
            yg6Var3.L.setVisibility(8);
            return;
        }
        int i2 = jh6Var.b;
        int i3 = i2 + 1;
        int i4 = jh6Var.c;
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
        yg6 yg6Var4 = this.y2;
        yg6Var4.J.p = null;
        yg6Var4.L.setVisibility(8);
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
            if (i != 19 || yg2.N(a1())) {
                this.t1 = 0.24f;
                int i2 = this.e2;
                this.e2 = i2 + 1;
                this.T1 = i2;
                if (kq7.w1(this.a).r4.f2.f) {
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
                        if (!kq7.w1(this.a).T3()) {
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
