// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_checkSearchPostsFlood;
import org.telegram.tlgen.TLMethod_channels_searchPosts;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n09 extends FrameLayout {
    public final t1 H;
    public final yg0 I;
    public final TextView J;
    public final TextView K;
    public final f81 L;
    public final TextView M;
    public boolean N;
    public int O;
    public int P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public pr2 V;
    public pr2 W;
    public final e a;
    public nm a0;
    public final int b;
    public final pr2[] b0;
    public final yuc c;
    public final k09 c0;
    public TLRPC.SearchPostsFlood d;
    public final ArrayList e;
    public int f;
    public boolean h;
    public final ArrayList n;
    public int r;
    public boolean s;
    public boolean w;
    public String x;
    public final FrameLayout y;

    public n09(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.O = -1;
        this.P = 0;
        this.S = -1;
        this.b0 = new pr2[1];
        this.c0 = new k09(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        yuc yucVar = new yuc(activity, currentAccount, 0, false, new mz8(this, (byte) 3), new xc8(this, (byte) 18), null, null);
        this.c = yucVar;
        yucVar.l(new im1(this, eVar, (byte) 7));
        addView(yucVar, mgf.e(-1, -1, j38.D1));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        t1 t1Var = new t1((byte) 7, activity, false);
        this.H = t1Var;
        t1Var.setOrientation(1);
        frameLayout.addView(t1Var, mgf.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        yg0 yg0Var = new yg0(activity);
        this.I = yg0Var;
        yg0Var.setVisibility(8);
        t1Var.addView(yg0Var, mgf.t(j38.N1, j38.N1, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.J = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        t1Var.addView(textView, mgf.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.K = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        t1Var.addView(textView2, mgf.t(-2, -2, 1, 0, 9, 0, 0));
        f81 f81Var = new f81(null, activity, true);
        f81Var.setRoundRadius(24);
        this.L = f81Var;
        t1Var.addView(f81Var, mgf.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.M = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        t1Var.addView(textView3, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, mgf.e(-1, -1, j38.D1));
        yucVar.setHideIfEmpty(false);
        yucVar.setEmptyView(frameLayout);
        yucVar.a2 = true;
        yucVar.b2 = false;
        c();
        d();
    }

    public final void a(boolean z) {
        long j;
        TLRPC.SearchPostsFlood searchPostsFlood;
        if (this.w) {
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        if (isEmpty) {
            if (this.h) {
                return;
            }
        } else if (this.s || this.d == null) {
            return;
        }
        this.w = true;
        int i = this.b;
        pq7 v1 = pq7.v1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        TLMethod_channels_searchPosts tLMethod_channels_searchPosts = new TLMethod_channels_searchPosts();
        String str = this.x;
        if (str == null) {
            str = "";
        }
        tLMethod_channels_searchPosts.query = str;
        tLMethod_channels_searchPosts.limit = 30;
        if (isEmpty) {
            ArrayList arrayList = this.e;
            if (arrayList.isEmpty()) {
                tLMethod_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                fi7 fi7Var = (fi7) y50.g(1, arrayList);
                tLMethod_channels_searchPosts.offset_rate = this.f;
                tLMethod_channels_searchPosts.offset_id = fi7Var.P1();
                tLMethod_channels_searchPosts.offset_peer = v1.p1(fi7Var.k.peer_id);
            }
        } else {
            ArrayList arrayList2 = this.n;
            if (arrayList2.isEmpty()) {
                tLMethod_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                fi7 fi7Var2 = (fi7) y50.g(1, arrayList2);
                tLMethod_channels_searchPosts.offset_rate = this.r;
                tLMethod_channels_searchPosts.offset_id = fi7Var2.P1();
                tLMethod_channels_searchPosts.offset_peer = v1.p1(fi7Var2.k.peer_id);
            }
        }
        if (!z || (searchPostsFlood = this.d) == null) {
            j = 0;
        } else {
            tLMethod_channels_searchPosts.flags |= 4;
            j = searchPostsFlood.stars_amount;
            tLMethod_channels_searchPosts.allow_paid_stars = j;
        }
        this.O = connectionsManager.sendRequest(tLMethod_channels_searchPosts, new x30(this, v1, isEmpty, tLMethod_channels_searchPosts, z, j, connectionsManager), 1024);
        d();
        this.c.j3.O(true);
    }

    public final void b(String str) {
        int i = this.S;
        int i2 = this.b;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.S, true);
            this.S = -1;
        }
        if (!this.Q) {
            this.R = this.U && !(this.n.isEmpty() && this.s);
        }
        this.Q = true;
        TLMethod_channels_checkSearchPostsFlood tLMethod_channels_checkSearchPostsFlood = new TLMethod_channels_checkSearchPostsFlood();
        if (!TextUtils.isEmpty(str)) {
            tLMethod_channels_checkSearchPostsFlood.query = str;
        }
        this.S = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_channels_checkSearchPostsFlood, new uk5(this, (byte) 17));
    }

    public final void c() {
        this.y.setBackgroundColor(l8c.v0(null, l8c.X5, false));
        this.J.setTextColor(l8c.v0(null, l8c.A6, false));
        int i = l8c.s6;
        this.M.setTextColor(l8c.v0(null, i, false));
        this.K.setTextColor(l8c.v0(null, i, false));
        yuc yucVar = this.c;
        yucVar.setAdapter(null);
        yucVar.setAdapter(yucVar.j3);
        if (this.a0 != null) {
            this.a0 = null;
            d();
        }
    }

    public final void d() {
        TLRPC.SearchPostsFlood searchPostsFlood;
        k09 k09Var = this.c0;
        cn.r(k09Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = hwc.h(i).p();
        TextView textView = this.K;
        TextView textView2 = this.J;
        yg0 yg0Var = this.I;
        TextView textView3 = this.M;
        final byte b = 1;
        final byte b2 = 0;
        f81 f81Var = this.L;
        if (!p) {
            yg0Var.setVisibility(8);
            textView2.setText(xo6.M0(2131745272, null));
            textView.setText(xo6.M0(2131745273, null));
            f81Var.setVisibility(0);
            f81Var.i(xo6.M0(2131745287, null), true, true);
            f81Var.g(null, true);
            f81Var.setOnClickListener(new View.OnClickListener(this) { // from class: l09
                public final /* synthetic */ n09 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    n09 n09Var = this.b;
                    switch (b3) {
                        case 0:
                            n09Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            break;
                        case 1:
                            n09Var.L.setLoading(true);
                            n09Var.a(true);
                            break;
                        default:
                            n09Var.L.setLoading(true);
                            n09Var.a(false);
                            break;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(xo6.M0(2131745274, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (yg0Var.getImageReceiver().W == null) {
                yg0Var.setImageDrawable(new vj9(R.raw.utyan_empty, cn.M(130.0f), cn.M(130.0f)));
            }
            yg0Var.setVisibility(0);
            textView2.setText(xo6.M0(2131745276, null));
            textView.setText(xo6.a0(null, null, 2131745275, TextUtils.ellipsize(this.x, textView.getPaint(), cn.M(100.0f), TextUtils.TruncateAt.END)));
            f81Var.setVisibility(8);
            textView3.setVisibility(8);
            return;
        }
        final byte b3 = 2;
        if (!TextUtils.isEmpty(this.x) && (searchPostsFlood = this.d) != null && (searchPostsFlood.flags & 2) != 0 && currentTime < searchPostsFlood.wait_till) {
            yg0Var.setVisibility(8);
            textView2.setText(xo6.M0(2131745280, null));
            textView.setText(xo6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            f81Var.setVisibility(0);
            f81Var.i(djb.c1(xo6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.b0), true, true);
            StringBuilder sb = new StringBuilder(i3 > 0 ? ds1.o(i3, ":") : "");
            sb.append(i5 < 10 ? dg9.m(i5, "0") : Integer.valueOf(i5));
            sb.append(":");
            sb.append(i6 < 10 ? dg9.m(i6, "0") : Integer.valueOf(i6));
            f81Var.g(xo6.a0(null, null, 2131745286, sb.toString()), true);
            f81Var.e.r(false, true);
            f81Var.setOnClickListener(new View.OnClickListener(this) { // from class: l09
                public final /* synthetic */ n09 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b;
                    n09 n09Var = this.b;
                    switch (b32) {
                        case 0:
                            n09Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            break;
                        case 1:
                            n09Var.L.setLoading(true);
                            n09Var.a(true);
                            break;
                        default:
                            n09Var.L.setLoading(true);
                            n09Var.a(false);
                            break;
                    }
                }
            });
            cn.h3(k09Var, 1000L);
            textView3.setVisibility(8);
            return;
        }
        if (!arrayList.isEmpty() || this.w || TextUtils.isEmpty(this.x)) {
            yg0Var.setVisibility(8);
            textView2.setText(xo6.M0(2131745272, null));
            textView.setText(xo6.M0(2131745273, null));
            f81Var.setVisibility(8);
            if (this.d == null) {
                textView3.setVisibility(8);
                return;
            }
            textView3.setVisibility(0);
            TLRPC.SearchPostsFlood searchPostsFlood2 = this.d;
            int i7 = searchPostsFlood2.remains;
            if (i7 < 1) {
                i7 = searchPostsFlood2.total_daily;
            }
            textView3.setText(xo6.H(',', "SearchPostsFreeSearches", i7));
            return;
        }
        yg0Var.setVisibility(8);
        textView2.setText(xo6.M0(2131745272, null));
        textView.setText(xo6.M0(2131745273, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
        if (this.V == null) {
            pr2 pr2Var = new pr2(R.drawable.smiles_tab_search, 0);
            this.V = pr2Var;
            pr2Var.L = 0.79f;
            pr2Var.M = 0.79f;
        }
        if (this.a0 == null) {
            this.a0 = new nm((byte) 3, l8c.s(l8c.v0(null, l8c.xi, false), l8c.q1(0.75f, l8c.v0(null, l8c.Bi, false))), false);
        }
        spannableStringBuilder.setSpan(this.V, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) xo6.M0(2131745291, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(TextUtils.ellipsize(this.x, f81Var.getTextPaint(), cn.M(100.0f), TextUtils.TruncateAt.END));
        spannableStringBuilder.setSpan(this.a0, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " >");
        pr2 pr2Var2 = this.W;
        if (pr2Var2 == null) {
            pr2Var2 = new pr2(R.drawable.msg_mini_forumarrow, 0);
            this.W = pr2Var2;
            pr2Var2.L = 1.05f;
            pr2Var2.M = 1.05f;
        }
        spannableStringBuilder.setSpan(pr2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        f81Var.setVisibility(0);
        f81Var.i(spannableStringBuilder, true, true);
        f81Var.d.r(false, false);
        f81Var.g(null, true);
        f81Var.setOnClickListener(new View.OnClickListener(this) { // from class: l09
            public final /* synthetic */ n09 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                n09 n09Var = this.b;
                switch (b32) {
                    case 0:
                        n09Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                        break;
                    case 1:
                        n09Var.L.setLoading(true);
                        n09Var.a(true);
                        break;
                    default:
                        n09Var.L.setLoading(true);
                        n09Var.a(false);
                        break;
                }
            }
        });
        if (this.d == null) {
            textView3.setVisibility(8);
            return;
        }
        textView3.setVisibility(0);
        TLRPC.SearchPostsFlood searchPostsFlood3 = this.d;
        int i8 = searchPostsFlood3.remains;
        if (i8 < 1) {
            i8 = searchPostsFlood3.total_daily;
        }
        textView3.setText(xo6.H(',', "SearchPostsFreeSearches", i8));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.d == null) {
            b(null);
        }
        if (this.T) {
            return;
        }
        this.T = true;
        pq7.f1().edit().putInt("searchpostsnew", pq7.f1().getInt("searchpostsnew", 0) + 1).apply();
        ygb.v(this.b, false).m();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.N) {
            return;
        }
        super.requestLayout();
    }

    public void setKeyboardHeight(int i) {
        this.H.animate().translationY((-i) / 2.0f).setDuration(250L).setInterpolator(kb.w).start();
    }
}
