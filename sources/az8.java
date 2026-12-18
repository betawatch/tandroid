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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class az8 extends FrameLayout {
    public final t1 H;
    public final xf0 I;
    public final TextView J;
    public final TextView K;
    public final f71 L;
    public final TextView M;
    public boolean N;
    public int O;
    public int P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public mq2 V;
    public mq2 W;
    public final e a;
    public nl a0;
    public final int b;
    public final mq2[] b0;
    public final qsc c;
    public final xy8 c0;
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

    public az8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.O = -1;
        this.P = 0;
        this.S = -1;
        this.b0 = new mq2[1];
        this.c0 = new xy8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        qsc qscVar = new qsc(activity, currentAccount, 0, false, new zx8(this, (byte) 3), new td8(this, (byte) 15), null, null);
        this.c = qscVar;
        qscVar.l(new kl1(this, eVar, (byte) 7));
        addView(qscVar, zdf.e(-1, -1, v18.D1));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        t1 t1Var = new t1((byte) 7, activity, false);
        this.H = t1Var;
        t1Var.setOrientation(1);
        frameLayout.addView(t1Var, zdf.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        xf0 xf0Var = new xf0(activity);
        this.I = xf0Var;
        xf0Var.setVisibility(8);
        t1Var.addView(xf0Var, zdf.t(v18.N1, v18.N1, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.J = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        t1Var.addView(textView, zdf.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.K = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        t1Var.addView(textView2, zdf.t(-2, -2, 1, 0, 9, 0, 0));
        f71 f71Var = new f71(null, activity, true);
        f71Var.setRoundRadius(24);
        this.L = f71Var;
        t1Var.addView(f71Var, zdf.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.M = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        t1Var.addView(textView3, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, zdf.e(-1, -1, v18.D1));
        qscVar.setHideIfEmpty(false);
        qscVar.setEmptyView(frameLayout);
        qscVar.a2 = true;
        qscVar.b2 = false;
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
        ep7 s1 = ep7.s1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
        tL_channels_searchPosts.flags |= 2;
        tL_channels_searchPosts.query = this.x;
        tL_channels_searchPosts.limit = 30;
        if (isEmpty) {
            ArrayList arrayList = this.e;
            if (arrayList.isEmpty()) {
                tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                ug7 ug7Var = (ug7) y40.g(1, arrayList);
                tL_channels_searchPosts.offset_rate = this.f;
                tL_channels_searchPosts.offset_id = ug7Var.M1();
                tL_channels_searchPosts.offset_peer = s1.m1(ug7Var.k.peer_id);
            }
        } else {
            ArrayList arrayList2 = this.n;
            if (arrayList2.isEmpty()) {
                tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                ug7 ug7Var2 = (ug7) y40.g(1, arrayList2);
                tL_channels_searchPosts.offset_rate = this.r;
                tL_channels_searchPosts.offset_id = ug7Var2.M1();
                tL_channels_searchPosts.offset_peer = s1.m1(ug7Var2.k.peer_id);
            }
        }
        if (!z || (searchPostsFlood = this.d) == null) {
            j = 0;
        } else {
            tL_channels_searchPosts.flags |= 4;
            j = searchPostsFlood.stars_amount;
            tL_channels_searchPosts.allow_paid_stars = j;
        }
        this.O = connectionsManager.sendRequest(tL_channels_searchPosts, new w20(this, s1, isEmpty, tL_channels_searchPosts, z, j, connectionsManager), 1024);
        d();
        this.c.k3.O(true);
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
        TLRPC.TL_channels_checkSearchPostsFlood tL_channels_checkSearchPostsFlood = new TLRPC.TL_channels_checkSearchPostsFlood();
        if (!TextUtils.isEmpty(str)) {
            tL_channels_checkSearchPostsFlood.flags |= 1;
            tL_channels_checkSearchPostsFlood.query = str;
        }
        this.S = ConnectionsManager.getInstance(i2).sendRequest(tL_channels_checkSearchPostsFlood, new ic5(this, (byte) 19));
    }

    public final void c() {
        this.y.setBackgroundColor(j6c.v0(null, j6c.X5, false));
        this.J.setTextColor(j6c.v0(null, j6c.A6, false));
        int i = j6c.s6;
        this.M.setTextColor(j6c.v0(null, i, false));
        this.K.setTextColor(j6c.v0(null, i, false));
        qsc qscVar = this.c;
        qscVar.setAdapter(null);
        qscVar.setAdapter(qscVar.k3);
        if (this.a0 != null) {
            this.a0 = null;
            d();
        }
    }

    public final void d() {
        TLRPC.SearchPostsFlood searchPostsFlood;
        xy8 xy8Var = this.c0;
        cm.r(xy8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = ztc.h(i).p();
        TextView textView = this.K;
        TextView textView2 = this.J;
        xf0 xf0Var = this.I;
        TextView textView3 = this.M;
        final byte b = 1;
        final byte b2 = 0;
        f71 f71Var = this.L;
        if (!p) {
            xf0Var.setVisibility(8);
            textView2.setText(on6.M0(2131745317, null));
            textView.setText(on6.M0(2131745318, null));
            f71Var.setVisibility(0);
            f71Var.i(on6.M0(2131745332, null), true, true);
            f71Var.g(null, true);
            f71Var.setOnClickListener(new View.OnClickListener(this) { // from class: yy8
                public final /* synthetic */ az8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    az8 az8Var = this.b;
                    switch (b3) {
                        case 0:
                            az8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            break;
                        case 1:
                            az8Var.L.setLoading(true);
                            az8Var.a(true);
                            break;
                        default:
                            az8Var.L.setLoading(true);
                            az8Var.a(false);
                            break;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(on6.M0(2131745319, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (xf0Var.getImageReceiver().W == null) {
                xf0Var.setImageDrawable(new bi9(R.raw.utyan_empty, cm.M(130.0f), cm.M(130.0f)));
            }
            xf0Var.setVisibility(0);
            textView2.setText(on6.M0(2131745321, null));
            textView.setText(on6.a0(null, null, 2131745320, TextUtils.ellipsize(this.x, textView.getPaint(), cm.M(100.0f), TextUtils.TruncateAt.END)));
            f71Var.setVisibility(8);
            textView3.setVisibility(8);
            return;
        }
        final byte b3 = 2;
        if (!TextUtils.isEmpty(this.x) && (searchPostsFlood = this.d) != null && (searchPostsFlood.flags & 2) != 0 && currentTime < searchPostsFlood.wait_till) {
            xf0Var.setVisibility(8);
            textView2.setText(on6.M0(2131745325, null));
            textView.setText(on6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            f71Var.setVisibility(0);
            f71Var.i(fhb.c1(on6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.b0), true, true);
            StringBuilder sb = new StringBuilder(i3 > 0 ? fr1.o(i3, ":") : "");
            sb.append(i5 < 10 ? le9.l(i5, "0") : Integer.valueOf(i5));
            sb.append(":");
            sb.append(i6 < 10 ? le9.l(i6, "0") : Integer.valueOf(i6));
            f71Var.g(on6.a0(null, null, 2131745331, sb.toString()), true);
            f71Var.e.r(false, true);
            f71Var.setOnClickListener(new View.OnClickListener(this) { // from class: yy8
                public final /* synthetic */ az8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b;
                    az8 az8Var = this.b;
                    switch (b32) {
                        case 0:
                            az8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            break;
                        case 1:
                            az8Var.L.setLoading(true);
                            az8Var.a(true);
                            break;
                        default:
                            az8Var.L.setLoading(true);
                            az8Var.a(false);
                            break;
                    }
                }
            });
            cm.g3(xy8Var, 1000L);
            textView3.setVisibility(8);
            return;
        }
        if (!arrayList.isEmpty() || this.w || TextUtils.isEmpty(this.x)) {
            xf0Var.setVisibility(8);
            textView2.setText(on6.M0(2131745317, null));
            textView.setText(on6.M0(2131745318, null));
            f71Var.setVisibility(8);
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
            textView3.setText(on6.H(',', "SearchPostsFreeSearches", i7));
            return;
        }
        xf0Var.setVisibility(8);
        textView2.setText(on6.M0(2131745317, null));
        textView.setText(on6.M0(2131745318, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
        if (this.V == null) {
            mq2 mq2Var = new mq2(R.drawable.smiles_tab_search, 0);
            this.V = mq2Var;
            mq2Var.L = 0.79f;
            mq2Var.M = 0.79f;
        }
        if (this.a0 == null) {
            this.a0 = new nl((byte) 3, j6c.s(j6c.v0(null, j6c.xi, false), j6c.p1(0.75f, j6c.v0(null, j6c.Bi, false))), false);
        }
        spannableStringBuilder.setSpan(this.V, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) on6.M0(2131745336, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(TextUtils.ellipsize(this.x, f71Var.getTextPaint(), cm.M(100.0f), TextUtils.TruncateAt.END));
        spannableStringBuilder.setSpan(this.a0, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " >");
        mq2 mq2Var2 = this.W;
        if (mq2Var2 == null) {
            mq2Var2 = new mq2(R.drawable.msg_mini_forumarrow, 0);
            this.W = mq2Var2;
            mq2Var2.L = 1.05f;
            mq2Var2.M = 1.05f;
        }
        spannableStringBuilder.setSpan(mq2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        f71Var.setVisibility(0);
        f71Var.i(spannableStringBuilder, true, true);
        f71Var.d.r(false, false);
        f71Var.g(null, true);
        f71Var.setOnClickListener(new View.OnClickListener(this) { // from class: yy8
            public final /* synthetic */ az8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                az8 az8Var = this.b;
                switch (b32) {
                    case 0:
                        az8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                        break;
                    case 1:
                        az8Var.L.setLoading(true);
                        az8Var.a(true);
                        break;
                    default:
                        az8Var.L.setLoading(true);
                        az8Var.a(false);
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
        textView3.setText(on6.H(',', "SearchPostsFreeSearches", i8));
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
        ep7.e1().edit().putInt("searchpostsnew", ep7.e1().getInt("searchpostsnew", 0) + 1).apply();
        afb.v(this.b, false).m();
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
