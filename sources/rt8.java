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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rt8 extends FrameLayout {
    public final t1 H;
    public final cg0 I;
    public final TextView J;
    public final TextView K;
    public final w61 L;
    public final TextView M;
    public boolean N;
    public int O;
    public int P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public to2 V;
    public to2 W;
    public final e a;
    public yl a0;
    public final int b;
    public final to2[] b0;
    public final l8f c;
    public final ot8 c0;
    public dpc d;
    public final ArrayList e;
    public int f;
    public boolean h;
    public final ArrayList n;
    public int r;
    public boolean s;
    public boolean w;
    public String x;
    public final FrameLayout y;

    public rt8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.O = -1;
        this.P = 0;
        this.S = -1;
        this.b0 = new to2[1];
        this.c0 = new ot8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        l8f l8fVar = new l8f(activity, currentAccount, 0, false, new ps8(this, (byte) 3), new c18(this, (byte) 21), null, null);
        this.c = l8fVar;
        l8fVar.l(new sk1(this, eVar, (byte) 8));
        addView(l8fVar, euh.e(-1, -1, ex7.D1));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        t1 t1Var = new t1((byte) 10, activity, false);
        this.H = t1Var;
        t1Var.setOrientation(1);
        frameLayout.addView(t1Var, euh.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        cg0 cg0Var = new cg0(activity);
        this.I = cg0Var;
        cg0Var.setVisibility(8);
        t1Var.addView(cg0Var, euh.t(ex7.N1, ex7.N1, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.J = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        t1Var.addView(textView, euh.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.K = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        t1Var.addView(textView2, euh.t(-2, -2, 1, 0, 9, 0, 0));
        w61 w61Var = new w61(null, activity, true);
        w61Var.setRoundRadius(24);
        this.L = w61Var;
        t1Var.addView(w61Var, euh.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.M = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        t1Var.addView(textView3, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, euh.e(-1, -1, ex7.D1));
        l8fVar.setHideIfEmpty(false);
        l8fVar.setEmptyView(frameLayout);
        l8fVar.a2 = true;
        l8fVar.b2 = false;
        c();
        d();
    }

    public final void a(boolean z) {
        long j;
        dpc dpcVar;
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
        mk7 w1 = mk7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        fud fudVar = new fud();
        String str = this.x;
        if (str == null) {
            str = "";
        }
        fudVar.query = str;
        fudVar.limit = 30;
        if (isEmpty) {
            ArrayList arrayList = this.e;
            if (arrayList.isEmpty()) {
                fudVar.offset_peer = new o8c();
            } else {
                dc7 dc7Var = (dc7) h50.g(1, arrayList);
                fudVar.offset_rate = this.f;
                fudVar.offset_id = dc7Var.Q1();
                fudVar.offset_peer = w1.p1(dc7Var.k.peer_id);
            }
        } else {
            ArrayList arrayList2 = this.n;
            if (arrayList2.isEmpty()) {
                fudVar.offset_peer = new o8c();
            } else {
                dc7 dc7Var2 = (dc7) h50.g(1, arrayList2);
                fudVar.offset_rate = this.r;
                fudVar.offset_id = dc7Var2.Q1();
                fudVar.offset_peer = w1.p1(dc7Var2.k.peer_id);
            }
        }
        if (!z || (dpcVar = this.d) == null) {
            j = 0;
        } else {
            fudVar.flags |= 4;
            j = dpcVar.stars_amount;
            fudVar.allow_paid_stars = j;
        }
        this.O = connectionsManager.sendRequest(fudVar, new g30(this, w1, isEmpty, fudVar, z, j, connectionsManager), 1024);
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
        vsd vsdVar = new vsd();
        if (!TextUtils.isEmpty(str)) {
            vsdVar.query = str;
        }
        this.S = ConnectionsManager.getInstance(i2).sendRequest(vsdVar, new yj5(this, (byte) 16));
    }

    public final void c() {
        this.y.setBackgroundColor(yle.v0(null, yle.X5, false));
        this.J.setTextColor(yle.v0(null, yle.A6, false));
        int i = yle.s6;
        this.M.setTextColor(yle.v0(null, i, false));
        this.K.setTextColor(yle.v0(null, i, false));
        l8f l8fVar = this.c;
        l8fVar.setAdapter(null);
        l8fVar.setAdapter(l8fVar.j3);
        if (this.a0 != null) {
            this.a0 = null;
            d();
        }
    }

    public final void d() {
        dpc dpcVar;
        ot8 ot8Var = this.c0;
        nm.r(ot8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = t9f.h(i).p();
        TextView textView = this.K;
        TextView textView2 = this.J;
        cg0 cg0Var = this.I;
        TextView textView3 = this.M;
        final byte b = 1;
        final byte b2 = 0;
        w61 w61Var = this.L;
        if (!p) {
            cg0Var.setVisibility(8);
            textView2.setText(fj6.M0(2131745242, null));
            textView.setText(fj6.M0(2131745243, null));
            w61Var.setVisibility(0);
            w61Var.i(fj6.M0(2131745257, null), true, true);
            w61Var.g(null, true);
            w61Var.setOnClickListener(new View.OnClickListener(this) { // from class: pt8
                public final /* synthetic */ rt8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    rt8 rt8Var = this.b;
                    switch (b3) {
                        case 0:
                            rt8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            break;
                        case 1:
                            rt8Var.L.setLoading(true);
                            rt8Var.a(true);
                            break;
                        default:
                            rt8Var.L.setLoading(true);
                            rt8Var.a(false);
                            break;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(fj6.M0(2131745244, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (cg0Var.getImageReceiver().W == null) {
                cg0Var.setImageDrawable(new ic9(R.raw.utyan_empty, nm.M(130.0f), nm.M(130.0f)));
            }
            cg0Var.setVisibility(0);
            textView2.setText(fj6.M0(2131745246, null));
            textView.setText(fj6.a0(null, null, 2131745245, TextUtils.ellipsize(this.x, textView.getPaint(), nm.M(100.0f), TextUtils.TruncateAt.END)));
            w61Var.setVisibility(8);
            textView3.setVisibility(8);
            return;
        }
        final byte b3 = 2;
        if (!TextUtils.isEmpty(this.x) && (dpcVar = this.d) != null && (dpcVar.flags & 2) != 0 && currentTime < dpcVar.wait_till) {
            cg0Var.setVisibility(8);
            textView2.setText(fj6.M0(2131745250, null));
            textView.setText(fj6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            w61Var.setVisibility(0);
            w61Var.i(l9b.c1(fj6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.b0), true, true);
            StringBuilder sb = new StringBuilder(i3 > 0 ? oq1.o(i3, ":") : "");
            sb.append(i5 < 10 ? mob.j(i5, "0") : Integer.valueOf(i5));
            sb.append(":");
            sb.append(i6 < 10 ? mob.j(i6, "0") : Integer.valueOf(i6));
            w61Var.g(fj6.a0(null, null, 2131745256, sb.toString()), true);
            w61Var.e.r(false, true);
            w61Var.setOnClickListener(new View.OnClickListener(this) { // from class: pt8
                public final /* synthetic */ rt8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b;
                    rt8 rt8Var = this.b;
                    switch (b32) {
                        case 0:
                            rt8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            break;
                        case 1:
                            rt8Var.L.setLoading(true);
                            rt8Var.a(true);
                            break;
                        default:
                            rt8Var.L.setLoading(true);
                            rt8Var.a(false);
                            break;
                    }
                }
            });
            nm.i3(ot8Var, 1000L);
            textView3.setVisibility(8);
            return;
        }
        if (!arrayList.isEmpty() || this.w || TextUtils.isEmpty(this.x)) {
            cg0Var.setVisibility(8);
            textView2.setText(fj6.M0(2131745242, null));
            textView.setText(fj6.M0(2131745243, null));
            w61Var.setVisibility(8);
            if (this.d == null) {
                textView3.setVisibility(8);
                return;
            }
            textView3.setVisibility(0);
            dpc dpcVar2 = this.d;
            int i7 = dpcVar2.remains;
            if (i7 < 1) {
                i7 = dpcVar2.total_daily;
            }
            textView3.setText(fj6.H(',', "SearchPostsFreeSearches", i7));
            return;
        }
        cg0Var.setVisibility(8);
        textView2.setText(fj6.M0(2131745242, null));
        textView.setText(fj6.M0(2131745243, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
        if (this.V == null) {
            to2 to2Var = new to2(R.drawable.smiles_tab_search, 0);
            this.V = to2Var;
            to2Var.L = 0.79f;
            to2Var.M = 0.79f;
        }
        if (this.a0 == null) {
            this.a0 = new yl((byte) 3, yle.s(yle.v0(null, yle.xi, false), yle.q1(0.75f, yle.v0(null, yle.Bi, false))), false);
        }
        spannableStringBuilder.setSpan(this.V, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) fj6.M0(2131745261, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(TextUtils.ellipsize(this.x, w61Var.getTextPaint(), nm.M(100.0f), TextUtils.TruncateAt.END));
        spannableStringBuilder.setSpan(this.a0, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " >");
        to2 to2Var2 = this.W;
        if (to2Var2 == null) {
            to2Var2 = new to2(R.drawable.msg_mini_forumarrow, 0);
            this.W = to2Var2;
            to2Var2.L = 1.05f;
            to2Var2.M = 1.05f;
        }
        spannableStringBuilder.setSpan(to2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        w61Var.setVisibility(0);
        w61Var.i(spannableStringBuilder, true, true);
        w61Var.d.r(false, false);
        w61Var.g(null, true);
        w61Var.setOnClickListener(new View.OnClickListener(this) { // from class: pt8
            public final /* synthetic */ rt8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                rt8 rt8Var = this.b;
                switch (b32) {
                    case 0:
                        rt8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                        break;
                    case 1:
                        rt8Var.L.setLoading(true);
                        rt8Var.a(true);
                        break;
                    default:
                        rt8Var.L.setLoading(true);
                        rt8Var.a(false);
                        break;
                }
            }
        });
        if (this.d == null) {
            textView3.setVisibility(8);
            return;
        }
        textView3.setVisibility(0);
        dpc dpcVar3 = this.d;
        int i8 = dpcVar3.remains;
        if (i8 < 1) {
            i8 = dpcVar3.total_daily;
        }
        textView3.setText(fj6.H(',', "SearchPostsFreeSearches", i8));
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
        mk7.g1().edit().putInt("searchpostsnew", mk7.g1().getInt("searchpostsnew", 0) + 1).apply();
        h7b.v(this.b, false).m();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.N) {
            return;
        }
        super.requestLayout();
    }

    public void setKeyboardHeight(int i) {
        this.H.animate().translationY((-i) / 2.0f).setDuration(250L).setInterpolator(ib.w).start();
    }
}
