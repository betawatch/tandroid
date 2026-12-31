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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uo8 extends FrameLayout {
    public final t1 H;
    public final wf0 I;
    public final TextView J;
    public final TextView K;
    public final k61 L;
    public final TextView M;
    public boolean N;
    public int O;
    public int P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public fn2 V;
    public fn2 W;
    public final e a;
    public am a0;
    public final int b;
    public final fn2[] b0;
    public final pgf c;
    public final ro8 c0;
    public mtc d;
    public final ArrayList e;
    public int f;
    public boolean h;
    public final ArrayList n;
    public int r;
    public boolean s;
    public boolean w;
    public String x;
    public final FrameLayout y;

    public uo8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.O = -1;
        this.P = 0;
        this.S = -1;
        this.b0 = new fn2[1];
        this.c0 = new ro8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        pgf pgfVar = new pgf(activity, currentAccount, 0, false, new un8(this, (byte) 3), new kv7(this, (byte) 23), null, null);
        this.c = pgfVar;
        pgfVar.l(new ak1(this, eVar, (byte) 8));
        addView(pgfVar, g2i.e(-1, -1, ws7.D1));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        t1 t1Var = new t1((byte) 10, activity, false);
        this.H = t1Var;
        t1Var.setOrientation(1);
        frameLayout.addView(t1Var, g2i.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        wf0 wf0Var = new wf0(activity);
        this.I = wf0Var;
        wf0Var.setVisibility(8);
        t1Var.addView(wf0Var, g2i.t(ws7.N1, ws7.N1, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.J = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        t1Var.addView(textView, g2i.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.K = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        t1Var.addView(textView2, g2i.t(-2, -2, 1, 0, 9, 0, 0));
        k61 k61Var = new k61(null, activity, true);
        k61Var.setRoundRadius(24);
        this.L = k61Var;
        t1Var.addView(k61Var, g2i.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.M = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        t1Var.addView(textView3, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, g2i.e(-1, -1, ws7.D1));
        pgfVar.setHideIfEmpty(false);
        pgfVar.setEmptyView(frameLayout);
        pgfVar.a2 = true;
        pgfVar.b2 = false;
        c();
        d();
    }

    public final void a(boolean z) {
        long j;
        mtc mtcVar;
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
        gg7 w1 = gg7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        h3e h3eVar = new h3e();
        String str = this.x;
        if (str == null) {
            str = "";
        }
        h3eVar.query = str;
        h3eVar.limit = 30;
        if (isEmpty) {
            ArrayList arrayList = this.e;
            if (arrayList.isEmpty()) {
                h3eVar.offset_peer = new p4c();
            } else {
                z77 z77Var = (z77) c50.g(1, arrayList);
                h3eVar.offset_rate = this.f;
                h3eVar.offset_id = z77Var.Q1();
                h3eVar.offset_peer = w1.p1(z77Var.k.peer_id);
            }
        } else {
            ArrayList arrayList2 = this.n;
            if (arrayList2.isEmpty()) {
                h3eVar.offset_peer = new p4c();
            } else {
                z77 z77Var2 = (z77) c50.g(1, arrayList2);
                h3eVar.offset_rate = this.r;
                h3eVar.offset_id = z77Var2.Q1();
                h3eVar.offset_peer = w1.p1(z77Var2.k.peer_id);
            }
        }
        if (!z || (mtcVar = this.d) == null) {
            j = 0;
        } else {
            h3eVar.flags |= 4;
            j = mtcVar.stars_amount;
            h3eVar.allow_paid_stars = j;
        }
        this.O = connectionsManager.sendRequest(h3eVar, new b30(this, w1, isEmpty, h3eVar, z, j, connectionsManager), 1024);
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
        x1e x1eVar = new x1e();
        if (!TextUtils.isEmpty(str)) {
            x1eVar.query = str;
        }
        this.S = ConnectionsManager.getInstance(i2).sendRequest(x1eVar, new zg5(this, (byte) 16));
    }

    public final void c() {
        this.y.setBackgroundColor(ave.v0(null, ave.X5, false));
        this.J.setTextColor(ave.v0(null, ave.A6, false));
        int i = ave.s6;
        this.M.setTextColor(ave.v0(null, i, false));
        this.K.setTextColor(ave.v0(null, i, false));
        pgf pgfVar = this.c;
        pgfVar.setAdapter(null);
        pgfVar.setAdapter(pgfVar.j3);
        if (this.a0 != null) {
            this.a0 = null;
            d();
        }
    }

    public final void d() {
        mtc mtcVar;
        ro8 ro8Var = this.c0;
        pm.r(ro8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = zhf.h(i).p();
        TextView textView = this.K;
        TextView textView2 = this.J;
        wf0 wf0Var = this.I;
        TextView textView3 = this.M;
        final byte b = 1;
        final byte b2 = 0;
        k61 k61Var = this.L;
        if (!p) {
            wf0Var.setVisibility(8);
            textView2.setText(rf6.M0(2131745242, null));
            textView.setText(rf6.M0(2131745243, null));
            k61Var.setVisibility(0);
            k61Var.i(rf6.M0(2131745257, null), true, true);
            k61Var.g(null, true);
            k61Var.setOnClickListener(new View.OnClickListener(this) { // from class: so8
                public final /* synthetic */ uo8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    uo8 uo8Var = this.b;
                    switch (b3) {
                        case 0:
                            uo8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            break;
                        case 1:
                            uo8Var.L.setLoading(true);
                            uo8Var.a(true);
                            break;
                        default:
                            uo8Var.L.setLoading(true);
                            uo8Var.a(false);
                            break;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(rf6.M0(2131745244, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (wf0Var.getImageReceiver().W == null) {
                wf0Var.setImageDrawable(new a79(R.raw.utyan_empty, pm.M(130.0f), pm.M(130.0f)));
            }
            wf0Var.setVisibility(0);
            textView2.setText(rf6.M0(2131745246, null));
            textView.setText(rf6.a0(null, null, 2131745245, TextUtils.ellipsize(this.x, textView.getPaint(), pm.M(100.0f), TextUtils.TruncateAt.END)));
            k61Var.setVisibility(8);
            textView3.setVisibility(8);
            return;
        }
        final byte b3 = 2;
        if (!TextUtils.isEmpty(this.x) && (mtcVar = this.d) != null && (mtcVar.flags & 2) != 0 && currentTime < mtcVar.wait_till) {
            wf0Var.setVisibility(8);
            textView2.setText(rf6.M0(2131745250, null));
            textView.setText(rf6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            k61Var.setVisibility(0);
            k61Var.i(n2b.d1(rf6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.b0), true, true);
            StringBuilder sb = new StringBuilder(i3 > 0 ? vp1.o(i3, ":") : "");
            sb.append(i5 < 10 ? loa.k(i5, "0") : Integer.valueOf(i5));
            sb.append(":");
            sb.append(i6 < 10 ? loa.k(i6, "0") : Integer.valueOf(i6));
            k61Var.g(rf6.a0(null, null, 2131745256, sb.toString()), true);
            k61Var.e.r(false, true);
            k61Var.setOnClickListener(new View.OnClickListener(this) { // from class: so8
                public final /* synthetic */ uo8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b;
                    uo8 uo8Var = this.b;
                    switch (b32) {
                        case 0:
                            uo8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            break;
                        case 1:
                            uo8Var.L.setLoading(true);
                            uo8Var.a(true);
                            break;
                        default:
                            uo8Var.L.setLoading(true);
                            uo8Var.a(false);
                            break;
                    }
                }
            });
            pm.i3(ro8Var, 1000L);
            textView3.setVisibility(8);
            return;
        }
        if (!arrayList.isEmpty() || this.w || TextUtils.isEmpty(this.x)) {
            wf0Var.setVisibility(8);
            textView2.setText(rf6.M0(2131745242, null));
            textView.setText(rf6.M0(2131745243, null));
            k61Var.setVisibility(8);
            if (this.d == null) {
                textView3.setVisibility(8);
                return;
            }
            textView3.setVisibility(0);
            mtc mtcVar2 = this.d;
            int i7 = mtcVar2.remains;
            if (i7 < 1) {
                i7 = mtcVar2.total_daily;
            }
            textView3.setText(rf6.H(',', "SearchPostsFreeSearches", i7));
            return;
        }
        wf0Var.setVisibility(8);
        textView2.setText(rf6.M0(2131745242, null));
        textView.setText(rf6.M0(2131745243, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
        if (this.V == null) {
            fn2 fn2Var = new fn2(R.drawable.smiles_tab_search, 0);
            this.V = fn2Var;
            fn2Var.L = 0.79f;
            fn2Var.M = 0.79f;
        }
        if (this.a0 == null) {
            this.a0 = new am((byte) 3, ave.s(ave.v0(null, ave.xi, false), ave.q1(0.75f, ave.v0(null, ave.Bi, false))), false);
        }
        spannableStringBuilder.setSpan(this.V, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) rf6.M0(2131745261, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(TextUtils.ellipsize(this.x, k61Var.getTextPaint(), pm.M(100.0f), TextUtils.TruncateAt.END));
        spannableStringBuilder.setSpan(this.a0, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " >");
        fn2 fn2Var2 = this.W;
        if (fn2Var2 == null) {
            fn2Var2 = new fn2(R.drawable.msg_mini_forumarrow, 0);
            this.W = fn2Var2;
            fn2Var2.L = 1.05f;
            fn2Var2.M = 1.05f;
        }
        spannableStringBuilder.setSpan(fn2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        k61Var.setVisibility(0);
        k61Var.i(spannableStringBuilder, true, true);
        k61Var.d.r(false, false);
        k61Var.g(null, true);
        k61Var.setOnClickListener(new View.OnClickListener(this) { // from class: so8
            public final /* synthetic */ uo8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                uo8 uo8Var = this.b;
                switch (b32) {
                    case 0:
                        uo8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                        break;
                    case 1:
                        uo8Var.L.setLoading(true);
                        uo8Var.a(true);
                        break;
                    default:
                        uo8Var.L.setLoading(true);
                        uo8Var.a(false);
                        break;
                }
            }
        });
        if (this.d == null) {
            textView3.setVisibility(8);
            return;
        }
        textView3.setVisibility(0);
        mtc mtcVar3 = this.d;
        int i8 = mtcVar3.remains;
        if (i8 < 1) {
            i8 = mtcVar3.total_daily;
        }
        textView3.setText(rf6.H(',', "SearchPostsFreeSearches", i8));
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
        gg7.g1().edit().putInt("searchpostsnew", gg7.g1().getInt("searchpostsnew", 0) + 1).apply();
        l0b.v(this.b, false).m();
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
