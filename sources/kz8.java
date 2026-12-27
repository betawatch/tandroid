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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kz8 extends FrameLayout {
    public final t1 H;
    public final vg0 I;
    public final TextView J;
    public final TextView K;
    public final y71 L;
    public final TextView M;
    public boolean N;
    public int O;
    public int P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public gr2 V;
    public gr2 W;
    public final e a;
    public lm a0;
    public final int b;
    public final gr2[] b0;
    public final qce c;
    public final hz8 c0;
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

    public kz8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.O = -1;
        this.P = 0;
        this.S = -1;
        this.b0 = new gr2[1];
        this.c0 = new hz8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        qce qceVar = new qce(activity, currentAccount, 0, false, new hy8(this, (byte) 3), new yb8(this, (byte) 17), null, null);
        this.c = qceVar;
        qceVar.l(new bm1(this, eVar, (byte) 7));
        addView(qceVar, hyg.e(-1, -1, q28.D1));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        t1 t1Var = new t1((byte) 7, activity, false);
        this.H = t1Var;
        t1Var.setOrientation(1);
        frameLayout.addView(t1Var, hyg.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        vg0 vg0Var = new vg0(activity);
        this.I = vg0Var;
        vg0Var.setVisibility(8);
        t1Var.addView(vg0Var, hyg.t(q28.N1, q28.N1, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.J = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        t1Var.addView(textView, hyg.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.K = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        t1Var.addView(textView2, hyg.t(-2, -2, 1, 0, 9, 0, 0));
        y71 y71Var = new y71(null, activity, true);
        y71Var.setRoundRadius(24);
        this.L = y71Var;
        t1Var.addView(y71Var, hyg.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.M = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        t1Var.addView(textView3, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, hyg.e(-1, -1, q28.D1));
        qceVar.setHideIfEmpty(false);
        qceVar.setEmptyView(frameLayout);
        qceVar.a2 = true;
        qceVar.b2 = false;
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
        wp7 w1 = wp7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        zxc zxcVar = new zxc();
        String str = this.x;
        if (str == null) {
            str = "";
        }
        zxcVar.query = str;
        zxcVar.limit = 30;
        if (isEmpty) {
            ArrayList arrayList = this.e;
            if (arrayList.isEmpty()) {
                zxcVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                hh7 hh7Var = (hh7) w50.g(1, arrayList);
                zxcVar.offset_rate = this.f;
                zxcVar.offset_id = hh7Var.P1();
                zxcVar.offset_peer = w1.q1(hh7Var.k.peer_id);
            }
        } else {
            ArrayList arrayList2 = this.n;
            if (arrayList2.isEmpty()) {
                zxcVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                hh7 hh7Var2 = (hh7) w50.g(1, arrayList2);
                zxcVar.offset_rate = this.r;
                zxcVar.offset_id = hh7Var2.P1();
                zxcVar.offset_peer = w1.q1(hh7Var2.k.peer_id);
            }
        }
        if (!z || (searchPostsFlood = this.d) == null) {
            j = 0;
        } else {
            zxcVar.flags |= 4;
            j = searchPostsFlood.stars_amount;
            zxcVar.allow_paid_stars = j;
        }
        this.O = connectionsManager.sendRequest(zxcVar, new v30(this, w1, isEmpty, zxcVar, z, j, connectionsManager), 1024);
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
        pwc pwcVar = new pwc();
        if (!TextUtils.isEmpty(str)) {
            pwcVar.query = str;
        }
        this.S = ConnectionsManager.getInstance(i2).sendRequest(pwcVar, new jk5(this, (byte) 17));
    }

    public final void c() {
        this.y.setBackgroundColor(fqd.v0(null, fqd.X5, false));
        this.J.setTextColor(fqd.v0(null, fqd.A6, false));
        int i = fqd.s6;
        this.M.setTextColor(fqd.v0(null, i, false));
        this.K.setTextColor(fqd.v0(null, i, false));
        qce qceVar = this.c;
        qceVar.setAdapter(null);
        qceVar.setAdapter(qceVar.j3);
        if (this.a0 != null) {
            this.a0 = null;
            d();
        }
    }

    public final void d() {
        TLRPC.SearchPostsFlood searchPostsFlood;
        hz8 hz8Var = this.c0;
        an.r(hz8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = aee.h(i).p();
        TextView textView = this.K;
        TextView textView2 = this.J;
        vg0 vg0Var = this.I;
        TextView textView3 = this.M;
        final byte b = 1;
        final byte b2 = 0;
        y71 y71Var = this.L;
        if (!p) {
            vg0Var.setVisibility(8);
            textView2.setText(oo6.M0(2131745275, null));
            textView.setText(oo6.M0(2131745276, null));
            y71Var.setVisibility(0);
            y71Var.i(oo6.M0(2131745290, null), true, true);
            y71Var.g(null, true);
            y71Var.setOnClickListener(new View.OnClickListener(this) { // from class: iz8
                public final /* synthetic */ kz8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    kz8 kz8Var = this.b;
                    switch (b3) {
                        case 0:
                            kz8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            break;
                        case 1:
                            kz8Var.L.setLoading(true);
                            kz8Var.a(true);
                            break;
                        default:
                            kz8Var.L.setLoading(true);
                            kz8Var.a(false);
                            break;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(oo6.M0(2131745277, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (vg0Var.getImageReceiver().W == null) {
                vg0Var.setImageDrawable(new qi9(R.raw.utyan_empty, an.M(130.0f), an.M(130.0f)));
            }
            vg0Var.setVisibility(0);
            textView2.setText(oo6.M0(2131745279, null));
            textView.setText(oo6.a0(null, null, 2131745278, TextUtils.ellipsize(this.x, textView.getPaint(), an.M(100.0f), TextUtils.TruncateAt.END)));
            y71Var.setVisibility(8);
            textView3.setVisibility(8);
            return;
        }
        final byte b3 = 2;
        if (!TextUtils.isEmpty(this.x) && (searchPostsFlood = this.d) != null && (searchPostsFlood.flags & 2) != 0 && currentTime < searchPostsFlood.wait_till) {
            vg0Var.setVisibility(8);
            textView2.setText(oo6.M0(2131745283, null));
            textView.setText(oo6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            y71Var.setVisibility(0);
            y71Var.i(xhb.c1(oo6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.b0), true, true);
            StringBuilder sb = new StringBuilder(i3 > 0 ? wr1.o(i3, ":") : "");
            sb.append(i5 < 10 ? uwb.i(i5, "0") : Integer.valueOf(i5));
            sb.append(":");
            sb.append(i6 < 10 ? uwb.i(i6, "0") : Integer.valueOf(i6));
            y71Var.g(oo6.a0(null, null, 2131745289, sb.toString()), true);
            y71Var.e.r(false, true);
            y71Var.setOnClickListener(new View.OnClickListener(this) { // from class: iz8
                public final /* synthetic */ kz8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b;
                    kz8 kz8Var = this.b;
                    switch (b32) {
                        case 0:
                            kz8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            break;
                        case 1:
                            kz8Var.L.setLoading(true);
                            kz8Var.a(true);
                            break;
                        default:
                            kz8Var.L.setLoading(true);
                            kz8Var.a(false);
                            break;
                    }
                }
            });
            an.i3(hz8Var, 1000L);
            textView3.setVisibility(8);
            return;
        }
        if (!arrayList.isEmpty() || this.w || TextUtils.isEmpty(this.x)) {
            vg0Var.setVisibility(8);
            textView2.setText(oo6.M0(2131745275, null));
            textView.setText(oo6.M0(2131745276, null));
            y71Var.setVisibility(8);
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
            textView3.setText(oo6.H(',', "SearchPostsFreeSearches", i7));
            return;
        }
        vg0Var.setVisibility(8);
        textView2.setText(oo6.M0(2131745275, null));
        textView.setText(oo6.M0(2131745276, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
        if (this.V == null) {
            gr2 gr2Var = new gr2(R.drawable.smiles_tab_search, 0);
            this.V = gr2Var;
            gr2Var.L = 0.79f;
            gr2Var.M = 0.79f;
        }
        if (this.a0 == null) {
            this.a0 = new lm((byte) 3, fqd.s(fqd.v0(null, fqd.xi, false), fqd.q1(0.75f, fqd.v0(null, fqd.Bi, false))), false);
        }
        spannableStringBuilder.setSpan(this.V, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) oo6.M0(2131745294, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(TextUtils.ellipsize(this.x, y71Var.getTextPaint(), an.M(100.0f), TextUtils.TruncateAt.END));
        spannableStringBuilder.setSpan(this.a0, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " >");
        gr2 gr2Var2 = this.W;
        if (gr2Var2 == null) {
            gr2Var2 = new gr2(R.drawable.msg_mini_forumarrow, 0);
            this.W = gr2Var2;
            gr2Var2.L = 1.05f;
            gr2Var2.M = 1.05f;
        }
        spannableStringBuilder.setSpan(gr2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        y71Var.setVisibility(0);
        y71Var.i(spannableStringBuilder, true, true);
        y71Var.d.r(false, false);
        y71Var.g(null, true);
        y71Var.setOnClickListener(new View.OnClickListener(this) { // from class: iz8
            public final /* synthetic */ kz8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                kz8 kz8Var = this.b;
                switch (b32) {
                    case 0:
                        kz8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                        break;
                    case 1:
                        kz8Var.L.setLoading(true);
                        kz8Var.a(true);
                        break;
                    default:
                        kz8Var.L.setLoading(true);
                        kz8Var.a(false);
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
        textView3.setText(oo6.H(',', "SearchPostsFreeSearches", i8));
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
        wp7.g1().edit().putInt("searchpostsnew", wp7.g1().getInt("searchpostsnew", 0) + 1).apply();
        tfb.v(this.b, false).m();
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
