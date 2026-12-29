// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ru0 extends e implements ax7 {
    public final wk1 H;
    public final wk1 I;
    public final wk1 J;
    public final wk1 K;
    public final wk1 L;
    public final wk1 M;
    public final SpannableStringBuilder N;
    public k9b O;
    public FrameLayout P;
    public FrameLayout Q;
    public qjf R;
    public boolean S;
    public int T;
    public t1 U;
    public LinearLayout V;
    public RelativeSizeSpan W;
    public vo X;
    public vo Y;
    public ou0 Z;
    public final boolean a;
    public boolean a0;
    public final long b;
    public boolean b0;
    public final boolean c;
    public long c0;
    public v92 d;
    public wc d0;
    public l8f e;
    public vb e0;
    public fua f;
    public w61 f0;
    public final to2[] g0;
    public vv8 h;
    public t1 h0;
    public RelativeSizeSpan i0;
    public vo j0;
    public vo k0;
    public w61 l0;
    public double m0;
    public int n;
    public o41 n0;
    public SpannableStringBuilder o0;
    public SpannableStringBuilder p0;
    public SpannableStringBuilder q0;
    public View r;
    public boolean r0;
    public fo0 s;
    public fbb s0;
    public fbb t0;
    public DecimalFormat u0;
    public SpannableStringBuilder v0;
    public yid w;
    public final eu0 w0;
    public htc x;
    public final int x0;
    public fbb y;

    /* JADX WARN: Multi-variable type inference failed */
    public ru0(int i, long j) {
        super(null);
        this.n = -1;
        this.H = wk1.a("XTR", fj6.M0(2131752904, null));
        this.I = wk1.a("XTR", fj6.M0(2131752902, null));
        this.J = wk1.a("XTR", fj6.M0(2131752901, null));
        this.K = wk1.a("TON", fj6.M0(2131752979, null));
        this.L = wk1.a("TON", fj6.M0(2131752978, null));
        this.M = wk1.a("TON", fj6.M0(2131752977, null));
        this.a0 = false;
        this.b0 = true;
        this.g0 = new to2[1];
        this.w0 = new eu0(this, (byte) 0);
        this.x0 = -1;
        this.a = i;
        this.b = j;
        boolean z = j == getUserConfig().e();
        this.c = z;
        if (i == 0) {
            bv0.g(this.currentAccount).r(j);
            if (!z) {
                bv0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            bv0 g = bv0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            g.j(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
        }
        this.N = nm.I2(nm.S2(z ? fj6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().r4.I2.f()) : fj6.M0(2131752900, null), -1, 0, new eu0(this, (byte) 2), null), true);
    }

    public static String F0(int i) {
        int i2 = i / 86400;
        int i3 = i - (86400 * i2);
        int i4 = i3 / 3600;
        int i5 = i3 - (i4 * 3600);
        int i6 = i5 / 60;
        int i7 = i5 - (i6 * 60);
        if (i2 == 0) {
            return i4 == 0 ? String.format(Locale.ENGLISH, "%02d:%02d", Integer.valueOf(i6), Integer.valueOf(i7)) : String.format(Locale.ENGLISH, "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i6), Integer.valueOf(i7));
        }
        Locale locale = Locale.ENGLISH;
        return fj6.a0(null, null, 2131746854, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    public final void A0() {
        showDialog(zk1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void B0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        int i;
        if (tL_error == null) {
            twoStepVerificationActivity.B0();
            twoStepVerificationActivity.finishFragment();
            if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
                f21.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
                return;
            } else {
                if (tLObject instanceof zid) {
                    this.b0 = true;
                    f21.w(getParentActivity(), ((zid) tLObject).url, false);
                    return;
                }
                return;
            }
        }
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new rnd(), new rf7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            v41.e0(tL_error);
            return;
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.B0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = fj6.M0(2131751220, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(activity);
        int i2 = yle.d5;
        ane.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((fj6.a0 ? 5 : 3) | 48);
        textView.setText(nm.X2(fj6.M0(2131742175, null)));
        linearLayout.addView(textView, euh.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(fj6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), fj6.a0 ? 0 : nm.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(activity);
        ane.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((fj6.a0 ? 5 : 3) | 48);
        textView2.setText(nm.X2(fj6.M0(2131751223, null)));
        if (fj6.a0) {
            linearLayout2.addView(textView2, euh.o(-1, -2));
            linearLayout2.addView(imageView, euh.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, euh.o(-2, -2));
            linearLayout2.addView(textView2, euh.o(-1, -2));
        }
        LinearLayout m = sh4.m(activity, 0);
        linearLayout.addView(m, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(fj6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), fj6.a0 ? 0 : nm.M(11.0f), 0);
        ane.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(activity);
        ane.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((fj6.a0 ? 5 : 3) | 48);
        textView3.setText(nm.X2(fj6.M0(2131751222, null)));
        if (fj6.a0) {
            m.addView(textView3, euh.o(-1, -2));
            i = 5;
            m.addView(imageView2, euh.r(-2, -2, 5));
        } else {
            i = 5;
            m.addView(imageView2, euh.o(-2, -2));
            m.addView(textView3, euh.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(fj6.M0(2131751214, null), new fu0(this));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        } else {
            TextView textView4 = new TextView(activity);
            ane.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            y69.p(textView4, (fj6.a0 ? i : 3) | 48, null, 2131751221);
            linearLayout.addView(textView4, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(fj6.M0(2131747363, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(zeVar);
        } else {
            showDialog(zeVar);
        }
    }

    public final void C0() {
        o41.e();
        yid h = bv0.g(this.currentAccount).h(this.b, false);
        long j = h == null ? 0L : h.status.available_balance.amount;
        if (j < getMessagesController().r4.I2.f()) {
            this.b0 = true;
            this.c0 = j;
        } else {
            this.b0 = false;
            j = getMessagesController().r4.I2.f();
            this.c0 = j;
        }
        this.a0 = true;
        this.d0.setText(Long.toString(j));
        wc wcVar = this.d0;
        wcVar.setSelection(wcVar.getText().length());
        this.a0 = false;
        eu0 eu0Var = this.w0;
        nm.r(eu0Var);
        eu0Var.run();
    }

    public final void D0(v6f v6fVar) {
        boolean J = v6fVar.J(e9b.class);
        Object obj = v6fVar.H;
        if (J) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            ule resourceProvider = getResourceProvider();
            l9b.t1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
            return;
        }
        if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            zk1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) v6fVar.H, this.b, this.resourceProvider);
        } else if (v6fVar.d == 2) {
            presentFragment(new bi1(this.b));
        }
    }

    public final void E0(TL_stars.StarsAmount starsAmount, int i) {
        if (this.X == null || this.Y == null) {
            return;
        }
        long j = (long) (this.m0 * starsAmount.amount * 100.0d);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l9b.j1(false, TextUtils.concat("XTR ", l9b.P0(starsAmount, 0.8f, ' ')), 1.0f, null));
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(this.W, indexOf, spannableStringBuilder.length(), 33);
        }
        this.X.setText(spannableStringBuilder);
        this.Y.setText("≈" + ck0.h().e(j, "USD"));
        this.Z.setVisibility(j > 0 ? 0 : 8);
        if (this.b0) {
            this.a0 = true;
            wc wcVar = this.d0;
            long j2 = starsAmount.amount;
            this.c0 = j2;
            wcVar.setText(Long.toString(j2));
            wc wcVar2 = this.d0;
            wcVar2.setSelection(wcVar2.getText().length());
            this.a0 = false;
            this.e0.setEnabled(this.c0 > 0);
        }
        this.T = i;
        eu0 eu0Var = this.w0;
        nm.r(eu0Var);
        eu0Var.run();
    }

    public final void G0() {
        View view = this.r;
        if (view == null) {
            return;
        }
        fo0 fo0Var = this.s;
        view.setTranslationY(this.f != null ? (-(1.0f - (fo0Var == null ? 0.0f : fo0Var.e))) * nm.M(44.0f) : 0.0f);
    }

    public final void H0() {
        vb vbVar = this.e0;
        if (!vbVar.h0 || vbVar.U) {
            return;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        byte b = 1;
        if (this.T > currentTime) {
            this.n0 = v41.b0(this).Q(R.raw.timer_3, 36, nm.X2(fj6.a0(null, null, 2131752895, F0(this.T - currentTime)))).j();
            return;
        }
        if (this.c0 < getMessagesController().r4.I2.f()) {
            v41.b0(this).M(getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate(), nm.S2(fj6.G((int) getMessagesController().r4.I2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new eu0(this, b), null)).j();
            return;
        }
        long j = this.c0;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        hu0 hu0Var = new hu0((Object) this, j, (Object) twoStepVerificationActivity, (byte) 0);
        twoStepVerificationActivity.c0 = (byte) 1;
        twoStepVerificationActivity.e0 = hu0Var;
        this.e0.setLoading(true);
        twoStepVerificationActivity.F0(new gu0(this, twoStepVerificationActivity, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v131, types: [android.widget.FrameLayout] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        fua fuaVar;
        byte b = 1;
        if (this.a || !this.c) {
            fua fuaVar2 = new fua(context);
            this.f = fuaVar2;
            fuaVar2.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new oag(this));
            fua fuaVar3 = this.f;
            fuaVar3.getClass();
            this.h = new vv8((byte) 10, context, fuaVar3);
            fuaVar = this.f;
        } else {
            this.f = null;
            this.h = null;
            fuaVar = new FrameLayout(context);
        }
        FrameLayout frameLayout = fuaVar;
        frameLayout.setBackgroundColor(getThemedColor(yle.U6));
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        this.d = new v92(context, null, false, getResourceProvider());
        k2d b2 = getMessagesController().b2(Long.valueOf(this.b));
        this.d.k(b2, true);
        this.simpleActionBar.setTitle(faf.r(b2));
        boolean z6 = this.a;
        gva gvaVar = this.simpleActionBar;
        if (z6) {
            gvaVar.setSubtitle(fj6.M0(2131752891, null));
        } else {
            gvaVar.setSubtitle(fj6.M0(2131752892, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 11));
        this.simpleActionBar.setBackground(null);
        k9b k9bVar = (this.a || this.f == null) ? null : new k9b(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        this.O = k9bVar;
        if (this.a) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.P = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.P.setClipToPadding(false);
            eh9 eh9Var = new eh9(context, this.resourceProvider, this.f);
            this.R = eh9Var;
            eh9Var.setAdapter(new pu0(this, context, eh9Var));
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.Q = frameLayout3;
            frameLayout3.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
            this.Q.addView(eh9Var.l(-2, true), euh.e(-1, 48, 48));
            this.P.addView(eh9Var, euh.c(-1.0f, -1));
        } else if (k9bVar != null) {
            this.R = k9bVar.getViewPager();
            this.Q = this.O.getTabsContainer();
        }
        t1 t1Var = new t1(b, context, z);
        this.U = t1Var;
        t1Var.setOrientation(1);
        t1 t1Var2 = this.U;
        int i = yle.X5;
        ane.h(i, getResourceProvider(), t1Var2);
        this.U.setPadding(0, 0, 0, nm.M(17.0f));
        vo voVar = new vo(context, false, true, true);
        this.X = voVar;
        voVar.setTypeface(nm.o());
        vo voVar2 = this.X;
        int i2 = yle.A6;
        ane.U(voVar2, i2, getResourceProvider());
        this.X.setTextSize(nm.M(32.0f));
        this.X.setGravity(17);
        this.W = new RelativeSizeSpan(0.6770833f);
        this.U.addView(this.X, euh.t(-1, 38, 49, 22, 15, 22, 0));
        vo voVar3 = new vo(context, true, true, true);
        this.Y = voVar3;
        voVar3.setGravity(17);
        vo voVar4 = this.Y;
        int i3 = yle.s6;
        ane.U(voVar4, i3, getResourceProvider());
        this.Y.setTextSize(nm.M(14.0f));
        this.U.addView(this.Y, euh.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        ou0 ou0Var = new ou0(z5 ? 1 : 0, context, this);
        this.Z = ou0Var;
        ou0Var.setText(fj6.M0(2131752896, null));
        this.Z.setLeftPadding(nm.M(36.0f));
        wc wcVar = new wc(context, b);
        this.d0 = wcVar;
        wcVar.setFocusable(false);
        ane.X(this.d0, i2, getResourceProvider());
        this.d0.setCursorSize(nm.M(20.0f));
        this.d0.setCursorWidth(1.5f);
        this.d0.setBackground(null);
        this.d0.setTextSize(1, 18.0f);
        this.d0.setMaxLines(1);
        int M = nm.M(16.0f);
        this.d0.setPadding(nm.M(6.0f), M, M, M);
        this.d0.setInputType(2);
        this.d0.setTypeface(Typeface.DEFAULT);
        ane.C(this.d0, yle.fg, getResourceProvider());
        ane.y(this.d0, yle.gg, getResourceProvider());
        byte b3 = 3;
        byte b4 = 5;
        this.d0.setGravity(fj6.a0 ? 5 : 3);
        this.d0.setOnFocusChangeListener(new lu0(this, z4 ? 1 : 0));
        this.d0.addTextChangedListener(new u(this, b4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, euh.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.d0, euh.p(-1, -2, 1.0f, ex7.D1));
        this.Z.e(this.d0);
        this.Z.addView(linearLayout, euh.e(-1, -2, 48));
        this.d0.setOnEditorActionListener(new s6(this, b3));
        this.U.addView(this.Z, euh.t(-1, -2, 1, 18, 14, 18, 2));
        this.Z.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.V = linearLayout2;
        linearLayout2.setOrientation(0);
        vb vbVar = new vb(context, true, getResourceProvider(), b3);
        vbVar.setRoundRadius(24);
        this.e0 = vbVar;
        vbVar.setEnabled(mk7.w1(this.currentAccount).r4.l3.f);
        this.e0.i(fj6.M0(2131752912, null), false, true);
        vb vbVar2 = this.e0;
        final boolean z7 = z3 ? 1 : 0;
        vbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: nu0
            public final /* synthetic */ ru0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = z7;
                ru0 ru0Var = this.b;
                switch (b5) {
                    case 0:
                        ru0Var.H0();
                        break;
                    default:
                        ru0Var.y0(view);
                        break;
                }
            }
        });
        w61 w61Var = new w61(getResourceProvider(), context, true);
        w61Var.setRoundRadius(24);
        this.f0 = w61Var;
        w61Var.setEnabled(true);
        this.f0.i(fj6.M0(2131747975, null), false, true);
        this.f0.setOnClickListener(new s(this, context, (byte) 24));
        this.V.addView(this.e0, euh.p(-1, 48, 1.0f, ex7.D1));
        if (!this.c) {
            this.V.addView(new Space(context), euh.p(8, 48, 0.0f, ex7.D1));
            this.V.addView(this.f0, euh.p(-1, 48, 1.0f, ex7.D1));
        }
        this.U.addView(this.V, euh.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var3 = new t1((byte) 2, context, z2 ? 1 : 0);
        this.h0 = t1Var3;
        t1Var3.setOrientation(1);
        ane.h(i, this.resourceProvider, this.h0);
        this.h0.setPadding(0, 0, 0, nm.M(17.0f));
        vo voVar5 = new vo(context, false, true, true);
        this.j0 = voVar5;
        voVar5.setTypeface(nm.o());
        ane.U(this.j0, i2, this.resourceProvider);
        this.j0.setTextSize(nm.M(32.0f));
        this.j0.setGravity(17);
        this.i0 = new RelativeSizeSpan(0.6770833f);
        this.h0.addView(this.j0, euh.t(-1, 38, 49, 22, 15, 22, 0));
        vo voVar6 = new vo(context, true, true, true);
        this.k0 = voVar6;
        voVar6.setGravity(17);
        ane.U(this.k0, i3, this.resourceProvider);
        this.k0.setTextSize(nm.M(14.0f));
        this.h0.addView(this.k0, euh.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        w61 w61Var2 = new w61(this.resourceProvider, context, true);
        w61Var2.setRoundRadius(24);
        this.l0 = w61Var2;
        w61Var2.setEnabled(mk7.w1(this.currentAccount).r4.l3.f);
        final byte b5 = 1;
        this.l0.i(fj6.M0(this.c ? 2131747976 : 2131747952, null), false, true);
        this.l0.setVisibility(8);
        this.l0.setOnClickListener(new View.OnClickListener(this) { // from class: nu0
            public final /* synthetic */ ru0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b5;
                ru0 ru0Var = this.b;
                switch (b52) {
                    case 0:
                        ru0Var.H0();
                        break;
                    default:
                        ru0Var.y0(view);
                        break;
                }
            }
        });
        this.h0.addView(this.l0, euh.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        l8f l8fVar = new l8f(this, new iu0(this, (byte) 1), new fu0(this), new pn0(this, (byte) 7));
        this.e = l8fVar;
        l8fVar.z1();
        l8f l8fVar2 = this.e;
        l8fVar2.j3.r = false;
        l8fVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        fua fuaVar4 = this.f;
        l8f l8fVar3 = this.e;
        if (fuaVar4 != null) {
            getParentActivity();
            jh2 jh2Var = new jh2((Object) fuaVar4, (byte) 5);
            l8fVar3.i3 = jh2Var;
            l8fVar3.setLayoutManager(jh2Var);
            this.f.v(this.e, new fu0(this));
            this.f.y(this.a ? this.P : this.O, this.R, new fu0(this));
            FrameLayout frameLayout4 = this.Q;
            this.f.z(frameLayout4);
            frameLayout4.setLayoutParams(euh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout.addView(l8fVar3, euh.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout;
        getBaseSimpleGlass().j(frameLayout, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        frameLayout.addView(this.r, frameLayout.indexOfChild(this.f != null ? this.Q : this.simpleActionBar), euh.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        fo0 fo0Var = new fo0(0, new fu0(this), i63.h, 380L, false);
        this.s = fo0Var;
        fua fuaVar5 = this.f;
        fo0Var.a(fuaVar5 != null && fuaVar5.i0, false);
        if (this.f != null) {
            getBaseSimpleGlass().o = this.f;
            k9b k9bVar2 = this.O;
            d65 d65Var = this.glassEngine;
            if (k9bVar2 != null) {
                k9bVar2.setGlassEngine(d65Var);
            } else {
                d65Var.c(this.R);
            }
            getBaseSimpleGlass().p = new ci0(this, new bf(frameLayout, (byte) 1), (byte) 2);
            View view = this.Q;
            in0 c = getBaseSimpleGlass().c.c(view, null, false);
            c.q(awg.m(this.resourceProvider));
            c.r(nm.M(9.66f));
            c.s(nm.M(18.0f));
            view.setBackground(c);
        }
        nm.F2(this.d.e);
        frameLayout.addView(this.d.e, euh.e(42, 42, 53));
        u0();
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.I3 && ((Long) objArr[0]).longValue() == this.b) {
            v0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return nm.B(yle.v0(null, yle.X5, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        qjf qjfVar = this.R;
        if (qjfVar == null || !qjfVar.canScrollHorizontally(-1)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.I3);
        v0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.S = true;
        ex7.f(this.currentAccount).n(this, ex7.I3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        u0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            v92 v92Var = this.d;
            if (v92Var != null) {
                v92Var.i(yle.v0(null, yle.xj, false), yle.v0(null, yle.yj, false));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void u0() {
        if (this.e != null) {
            nm.A3(this.d.e, 0, ((a.getCurrentActionBarHeight() - nm.M(42.0f)) / 2) + this.mSystemInsets.b, nm.M(6.0f), 0);
            l8f l8fVar = this.e;
            ex5 ex5Var = this.mSystemInsets;
            di0.i(l8fVar, ex5Var.b, ex5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                fua fuaVar = this.f;
                fuaVar.C();
                fuaVar.requestLayout();
                fuaVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b + (this.f != null ? nm.M(44.0f) : 0);
                ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
                if (layoutParams.height != currentActionBarHeight) {
                    layoutParams.height = currentActionBarHeight;
                    this.r.setLayoutParams(layoutParams);
                }
                G0();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        em1 em1Var;
        ArrayList arrayList;
        yid h = bv0.g(this.currentAccount).h(this.b, false);
        if (h == this.w) {
            if ((h == null ? null : h.status) == this.x) {
                return;
            }
        }
        this.w = h;
        this.x = h == null ? null : h.status;
        if (h != null) {
            this.m0 = h.usd_rate;
            fbb o0 = sbb.o0(h.revenue_graph, fj6.M0(2131752906, null), 2, false);
            this.y = o0;
            if (o0 != null && (em1Var = o0.d) != null && (arrayList = em1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                fbb fbbVar = this.y;
                fbbVar.h = true;
                ((dm1) fbbVar.d.d.get(0)).g = yle.hk;
                this.y.d.h = (float) ((1.0d / this.m0) / 100.0d);
            }
            htc htcVar = h.status;
            E0(htcVar.available_balance, htcVar.next_withdrawal_at);
            l8f l8fVar = this.e;
            if (l8fVar != null) {
                fua fuaVar = this.f;
                boolean z = fuaVar != null && fuaVar.i0;
                l8fVar.j3.O(fuaVar == null);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    public final void w0(ArrayList arrayList) {
        int i;
        htc htcVar;
        int i2;
        htc htcVar2;
        this.n = -1;
        bv0 g = bv0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(v6f.h(2, this.x0, this.y));
            arrayList.add(v6f.D(-1, null));
            arrayList.add(v6f.b(fj6.M0(2131752905, null)));
            yid h = g.h(this.b, false);
            if (h != null && (htcVar2 = h.status) != null) {
                wk1 wk1Var = this.H;
                wk1Var.a = false;
                wk1Var.g = true;
                TL_stars.StarsAmount starsAmount = htcVar2.available_balance;
                wk1Var.i = starsAmount;
                wk1Var.h = "XTR";
                wk1Var.f = "USD";
                double d = starsAmount.amount;
                double d2 = this.m0;
                wk1Var.j = (long) (d * d2 * 100.0d);
                wk1 wk1Var2 = this.I;
                wk1Var2.a = false;
                wk1Var2.g = true;
                wk1Var2.i = htcVar2.current_balance;
                wk1Var2.h = "XTR";
                wk1Var2.j = (long) (r5.amount * d2 * 100.0d);
                wk1Var2.f = "USD";
                wk1 wk1Var3 = this.J;
                wk1Var3.a = false;
                wk1Var3.g = true;
                wk1Var3.i = htcVar2.overall_revenue;
                wk1Var3.h = "XTR";
                wk1Var3.j = (long) (r5.amount * d2 * 100.0d);
                wk1Var3.f = "USD";
                E0(starsAmount, htcVar2.next_withdrawal_at);
                this.V.setVisibility(h.status.withdrawal_enabled ? 0 : 8);
            }
            arrayList.add(v6f.w(this.H));
            arrayList.add(v6f.w(this.I));
            arrayList.add(v6f.w(this.J));
            arrayList.add(v6f.D(-2, fj6.M0(this.c ? 2131745168 : 2131752903, null)));
            arrayList.add(v6f.b(fj6.M0(2131752915, null)));
            arrayList.add(v6f.j(1, this.U));
            arrayList.add(v6f.D(-3, this.N));
            if (this.c) {
                return;
            }
            if (getMessagesController().r4.U2.f) {
                arrayList.add(zb.i(2, yle.u0(yle.dk, this.resourceProvider), bb2.j0(fj6.M0(2131753100, null)), fj6.M0(2131753101, null)));
                arrayList.add(v6f.D(-4, null));
            }
            this.n = arrayList.size();
            arrayList.add(v6f.n(this.h, -2));
            return;
        }
        if (z) {
            yid j = g.j(this.b, true);
            byte b = 3;
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.o0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = nm.I2(nm.S2(fj6.a0(null, null, 2131752991, 50), -1, 3, new eu0(this, b), this.resourceProvider), true);
                    this.o0 = spannableStringBuilder;
                }
                arrayList.add(v6f.g(spannableStringBuilder));
            }
            fbb fbbVar = this.s0;
            if (fbbVar == null && j != null) {
                fbbVar = sbb.o0(j.top_hours_graph, fj6.M0(2131752993, null), 0, false);
                this.s0 = fbbVar;
                if (fbbVar != null) {
                    fbbVar.n = true;
                }
            }
            if (fbbVar != null && !fbbVar.l) {
                arrayList.add(v6f.h(5, this.x0, fbbVar));
                arrayList.add(v6f.D(-1, null));
            }
            fbb fbbVar2 = this.t0;
            if (fbbVar2 != null || j == null) {
                i = 2;
            } else {
                ytc ytcVar = j.revenue_graph;
                if (ytcVar != null) {
                    ytcVar.rate = (float) (1.0E7d / j.usd_rate);
                }
                i = 2;
                fbbVar2 = sbb.o0(ytcVar, fj6.M0(2131752992, null), 2, false);
                this.t0 = fbbVar2;
            }
            if (fbbVar2 != null && !fbbVar2.l) {
                arrayList.add(v6f.h(i, this.x0, fbbVar2));
                arrayList.add(v6f.D(-2, null));
            }
            if (!this.r0 && j != null && (htcVar = j.status) != null) {
                double d3 = j.usd_rate;
                wk1 wk1Var4 = this.K;
                long j2 = htcVar.available_balance.amount;
                wk1Var4.d = j2;
                double d4 = j2 / 1.0E9d;
                long j3 = (long) (d4 * d3 * 100.0d);
                wk1Var4.e = j3;
                if (this.u0 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    this.u0 = decimalFormat;
                    i2 = 2;
                    decimalFormat.setMinimumFractionDigits(2);
                    this.u0.setMaximumFractionDigits(6);
                    this.u0.setGroupingUsed(false);
                } else {
                    i2 = 2;
                }
                DecimalFormat decimalFormat2 = this.u0;
                if (d4 <= 1.5d) {
                    i2 = 6;
                }
                decimalFormat2.setMaximumFractionDigits(i2);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(zk1.L("TON " + this.u0.format(d4), this.j0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.i0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.j0.setText(spannableStringBuilder2);
                this.k0.setText("≈" + ck0.h().e(j3, "USD"));
                this.K.f = "USD";
                wk1 wk1Var5 = this.L;
                htc htcVar3 = j.status;
                long j4 = htcVar3.current_balance.amount;
                wk1Var5.d = j4;
                wk1Var5.e = (long) ((j4 / 1.0E9d) * d3 * 100.0d);
                wk1Var5.f = "USD";
                wk1 wk1Var6 = this.M;
                wk1Var6.a = true;
                long j5 = htcVar3.overall_revenue.amount;
                wk1Var6.d = j5;
                wk1Var6.e = (long) ((j5 / 1.0E9d) * d3 * 100.0d);
                wk1Var6.f = "USD";
                this.r0 = true;
                this.l0.setVisibility((htcVar3.available_balance.amount <= 0 || !htcVar3.withdrawal_enabled) ? 8 : 0);
            }
            if (this.r0) {
                arrayList.add(v6f.b(fj6.M0(2131752980, null)));
                arrayList.add(v6f.w(this.K));
                arrayList.add(v6f.w(this.L));
                arrayList.add(v6f.w(this.M));
                SpannableStringBuilder spannableStringBuilder3 = this.p0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = nm.I2(nm.S2(fj6.M0(2131752976, null), -1, 3, new eu0(this, (byte) 4), this.resourceProvider), true);
                    this.p0 = spannableStringBuilder3;
                }
                arrayList.add(v6f.D(-4, spannableStringBuilder3));
            }
            arrayList.add(v6f.b(fj6.M0(2131752997, null)));
            arrayList.add(v6f.k(this.h0));
            SpannableStringBuilder spannableStringBuilder4 = this.q0;
            if (spannableStringBuilder4 == null) {
                spannableStringBuilder4 = nm.I2(nm.S2(fj6.M0(mk7.w1(this.currentAccount).r4.l3.f ? 2131752996 : 2131752994, null), -1, 3, new eu0(this, (byte) 5), null), true);
                this.q0 = spannableStringBuilder4;
            }
            arrayList.add(v6f.D(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(v6f.n(this.h, -2));
        }
    }

    public final void x0(boolean z, long j, n5c n5cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        g9e g9eVar;
        Activity parentActivity = getParentActivity();
        k2d f = t9f.h(this.currentAccount).f();
        if (parentActivity == null || f == null) {
            return;
        }
        long j2 = this.b;
        if (z) {
            g9eVar = new g9e();
            g9eVar.ton = false;
            g9eVar.peer = mk7.w1(this.currentAccount).n1(j2);
            if (n5cVar == null) {
                n5cVar = new o5c();
            }
            g9eVar.password = n5cVar;
            g9eVar.flags |= 2;
            g9eVar.amount = j;
        } else {
            g9eVar = new g9e();
            g9eVar.ton = true;
            g9eVar.peer = mk7.w1(this.currentAccount).n1(j2);
            if (n5cVar == null) {
                n5cVar = new o5c();
            }
            g9eVar.password = n5cVar;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(g9eVar, new ju0(this, twoStepVerificationActivity, parentActivity, z, j));
    }

    public final void y0(View view) {
        if (!view.isEnabled() || this.l0.U) {
            return;
        }
        if (this.c && l95.c(this.currentAccount)) {
            l95.g(this, this.K.d, new iu0(this, (byte) 0));
            return;
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        n nVar = new n(this, twoStepVerificationActivity, (byte) 24);
        twoStepVerificationActivity.c0 = (byte) 1;
        twoStepVerificationActivity.e0 = nVar;
        this.l0.setLoading(true);
        twoStepVerificationActivity.F0(new gu0(this, twoStepVerificationActivity, (byte) 0));
    }

    public final void z0(Context context, View view) {
        if (view.isEnabled()) {
            w61 w61Var = this.f0;
            if (w61Var.U) {
                return;
            }
            w61Var.setLoading(true);
            e9e e9eVar = new e9e();
            e9eVar.peer = mk7.w1(this.currentAccount).n1(this.b);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(e9eVar, new wm(this, context, (byte) 5));
        }
    }
}
