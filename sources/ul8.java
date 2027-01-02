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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ul8 extends FrameLayout {
    public final t1 H;
    public final vf0 I;
    public final TextView J;
    public final TextView K;
    public final e61 L;
    public final TextView M;
    public boolean N;
    public int O;
    public int P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public jm2 V;
    public jm2 W;
    public final e a;
    public am a0;
    public final int b;
    public final jm2[] b0;
    public final ogf c;
    public final rl8 c0;
    public etc d;
    public final ArrayList e;
    public int f;
    public boolean h;
    public final ArrayList n;
    public int r;
    public boolean s;
    public boolean w;
    public String x;
    public final FrameLayout y;

    public ul8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.O = -1;
        this.P = 0;
        this.S = -1;
        this.b0 = new jm2[1];
        this.c0 = new rl8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        ogf ogfVar = new ogf(activity, currentAccount, 0, false, new uk8(this, (byte) 3), new ws7(this, (byte) 23), null, null);
        this.c = ogfVar;
        ogfVar.l(new tj1(this, eVar, (byte) 8));
        addView(ogfVar, f2i.e(-1, -1, jq7.D1));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        t1 t1Var = new t1((byte) 11, activity, false);
        this.H = t1Var;
        t1Var.setOrientation(1);
        frameLayout.addView(t1Var, f2i.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        vf0 vf0Var = new vf0(activity);
        this.I = vf0Var;
        vf0Var.setVisibility(8);
        t1Var.addView(vf0Var, f2i.t(jq7.N1, jq7.N1, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.J = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        t1Var.addView(textView, f2i.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.K = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        t1Var.addView(textView2, f2i.t(-2, -2, 1, 0, 9, 0, 0));
        e61 e61Var = new e61(null, activity, true);
        e61Var.setRoundRadius(24);
        this.L = e61Var;
        t1Var.addView(e61Var, f2i.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.M = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        t1Var.addView(textView3, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, f2i.e(-1, -1, jq7.D1));
        ogfVar.setHideIfEmpty(false);
        ogfVar.setEmptyView(frameLayout);
        ogfVar.a2 = true;
        ogfVar.b2 = false;
        c();
        d();
    }

    public final void a(boolean z) {
        long j;
        etc etcVar;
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
        rd7 w1 = rd7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        m3e m3eVar = new m3e();
        String str = this.x;
        if (str == null) {
            str = "";
        }
        m3eVar.query = str;
        m3eVar.limit = 30;
        if (isEmpty) {
            ArrayList arrayList = this.e;
            if (arrayList.isEmpty()) {
                m3eVar.offset_peer = new z2c();
            } else {
                n57 n57Var = (n57) b50.g(1, arrayList);
                m3eVar.offset_rate = this.f;
                m3eVar.offset_id = n57Var.Q1();
                m3eVar.offset_peer = w1.p1(n57Var.k.peer_id);
            }
        } else {
            ArrayList arrayList2 = this.n;
            if (arrayList2.isEmpty()) {
                m3eVar.offset_peer = new z2c();
            } else {
                n57 n57Var2 = (n57) b50.g(1, arrayList2);
                m3eVar.offset_rate = this.r;
                m3eVar.offset_id = n57Var2.Q1();
                m3eVar.offset_peer = w1.p1(n57Var2.k.peer_id);
            }
        }
        if (!z || (etcVar = this.d) == null) {
            j = 0;
        } else {
            m3eVar.flags |= 4;
            j = etcVar.stars_amount;
            m3eVar.allow_paid_stars = j;
        }
        this.O = connectionsManager.sendRequest(m3eVar, new a30(this, w1, isEmpty, m3eVar, z, j, connectionsManager), 1024);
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
        c2e c2eVar = new c2e();
        if (!TextUtils.isEmpty(str)) {
            c2eVar.query = str;
        }
        this.S = ConnectionsManager.getInstance(i2).sendRequest(c2eVar, new df5(this, (byte) 16));
    }

    public final void c() {
        this.y.setBackgroundColor(eve.v0(null, eve.X5, false));
        this.J.setTextColor(eve.v0(null, eve.A6, false));
        int i = eve.s6;
        this.M.setTextColor(eve.v0(null, i, false));
        this.K.setTextColor(eve.v0(null, i, false));
        ogf ogfVar = this.c;
        ogfVar.setAdapter(null);
        ogfVar.setAdapter(ogfVar.j3);
        if (this.a0 != null) {
            this.a0 = null;
            d();
        }
    }

    public final void d() {
        etc etcVar;
        rl8 rl8Var = this.c0;
        pm.r(rl8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = yhf.h(i).p();
        TextView textView = this.K;
        TextView textView2 = this.J;
        vf0 vf0Var = this.I;
        TextView textView3 = this.M;
        final byte b = 1;
        final byte b2 = 0;
        e61 e61Var = this.L;
        if (!p) {
            vf0Var.setVisibility(8);
            textView2.setText(md6.M0(2131745242, null));
            textView.setText(md6.M0(2131745243, null));
            e61Var.setVisibility(0);
            e61Var.i(md6.M0(2131745257, null), true, true);
            e61Var.g(null, true);
            e61Var.setOnClickListener(new View.OnClickListener(this) { // from class: sl8
                public final /* synthetic */ ul8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    ul8 ul8Var = this.b;
                    switch (b3) {
                        case 0:
                            ul8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            break;
                        case 1:
                            ul8Var.L.setLoading(true);
                            ul8Var.a(true);
                            break;
                        default:
                            ul8Var.L.setLoading(true);
                            ul8Var.a(false);
                            break;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(md6.M0(2131745244, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (vf0Var.getImageReceiver().W == null) {
                vf0Var.setImageDrawable(new n39(R.raw.utyan_empty, pm.M(130.0f), pm.M(130.0f)));
            }
            vf0Var.setVisibility(0);
            textView2.setText(md6.M0(2131745246, null));
            textView.setText(md6.a0(null, null, 2131745245, TextUtils.ellipsize(this.x, textView.getPaint(), pm.M(100.0f), TextUtils.TruncateAt.END)));
            e61Var.setVisibility(8);
            textView3.setVisibility(8);
            return;
        }
        final byte b3 = 2;
        if (!TextUtils.isEmpty(this.x) && (etcVar = this.d) != null && (etcVar.flags & 2) != 0 && currentTime < etcVar.wait_till) {
            vf0Var.setVisibility(8);
            textView2.setText(md6.M0(2131745250, null));
            textView.setText(md6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            e61Var.setVisibility(0);
            e61Var.i(oxa.d1(md6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.b0), true, true);
            StringBuilder sb = new StringBuilder(i3 > 0 ? op1.o(i3, ":") : "");
            sb.append(i5 < 10 ? dja.j(i5, "0") : Integer.valueOf(i5));
            sb.append(":");
            sb.append(i6 < 10 ? dja.j(i6, "0") : Integer.valueOf(i6));
            e61Var.g(md6.a0(null, null, 2131745256, sb.toString()), true);
            e61Var.e.r(false, true);
            e61Var.setOnClickListener(new View.OnClickListener(this) { // from class: sl8
                public final /* synthetic */ ul8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b;
                    ul8 ul8Var = this.b;
                    switch (b32) {
                        case 0:
                            ul8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            break;
                        case 1:
                            ul8Var.L.setLoading(true);
                            ul8Var.a(true);
                            break;
                        default:
                            ul8Var.L.setLoading(true);
                            ul8Var.a(false);
                            break;
                    }
                }
            });
            pm.i3(rl8Var, 1000L);
            textView3.setVisibility(8);
            return;
        }
        if (!arrayList.isEmpty() || this.w || TextUtils.isEmpty(this.x)) {
            vf0Var.setVisibility(8);
            textView2.setText(md6.M0(2131745242, null));
            textView.setText(md6.M0(2131745243, null));
            e61Var.setVisibility(8);
            if (this.d == null) {
                textView3.setVisibility(8);
                return;
            }
            textView3.setVisibility(0);
            etc etcVar2 = this.d;
            int i7 = etcVar2.remains;
            if (i7 < 1) {
                i7 = etcVar2.total_daily;
            }
            textView3.setText(md6.H(',', "SearchPostsFreeSearches", i7));
            return;
        }
        vf0Var.setVisibility(8);
        textView2.setText(md6.M0(2131745242, null));
        textView.setText(md6.M0(2131745243, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
        if (this.V == null) {
            jm2 jm2Var = new jm2(R.drawable.smiles_tab_search, 0);
            this.V = jm2Var;
            jm2Var.L = 0.79f;
            jm2Var.M = 0.79f;
        }
        if (this.a0 == null) {
            this.a0 = new am((byte) 3, eve.s(eve.v0(null, eve.xi, false), eve.q1(0.75f, eve.v0(null, eve.Bi, false))), false);
        }
        spannableStringBuilder.setSpan(this.V, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) md6.M0(2131745261, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(TextUtils.ellipsize(this.x, e61Var.getTextPaint(), pm.M(100.0f), TextUtils.TruncateAt.END));
        spannableStringBuilder.setSpan(this.a0, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " >");
        jm2 jm2Var2 = this.W;
        if (jm2Var2 == null) {
            jm2Var2 = new jm2(R.drawable.msg_mini_forumarrow, 0);
            this.W = jm2Var2;
            jm2Var2.L = 1.05f;
            jm2Var2.M = 1.05f;
        }
        spannableStringBuilder.setSpan(jm2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        e61Var.setVisibility(0);
        e61Var.i(spannableStringBuilder, true, true);
        e61Var.d.r(false, false);
        e61Var.g(null, true);
        e61Var.setOnClickListener(new View.OnClickListener(this) { // from class: sl8
            public final /* synthetic */ ul8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                ul8 ul8Var = this.b;
                switch (b32) {
                    case 0:
                        ul8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                        break;
                    case 1:
                        ul8Var.L.setLoading(true);
                        ul8Var.a(true);
                        break;
                    default:
                        ul8Var.L.setLoading(true);
                        ul8Var.a(false);
                        break;
                }
            }
        });
        if (this.d == null) {
            textView3.setVisibility(8);
            return;
        }
        textView3.setVisibility(0);
        etc etcVar3 = this.d;
        int i8 = etcVar3.remains;
        if (i8 < 1) {
            i8 = etcVar3.total_daily;
        }
        textView3.setText(md6.H(',', "SearchPostsFreeSearches", i8));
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
        rd7.g1().edit().putInt("searchpostsnew", rd7.g1().getInt("searchpostsnew", 0) + 1).apply();
        nva.v(this.b, false).m();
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
