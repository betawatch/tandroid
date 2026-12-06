// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lx5 extends qy0 {
    public static final /* synthetic */ int d2 = 0;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public final gx5 J1;
    public final e K1;
    public final xw5 L1;
    public final TextView M1;
    public AnimatorSet N1;
    public final View O1;
    public int P1;
    public boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final long W1;
    public final boolean X1;
    public final long Y1;
    public sg1 Z1;
    public boolean a2;
    public boolean b2;
    public int c2;
    public final TLRPC.TL_chatInviteExported h1;
    public final HashMap i1;
    public final TLRPC.ChatFull j1;
    public int k1;
    public int l1;
    public int m1;
    public int n1;
    public int o1;
    public int p1;
    public int q1;
    public int r1;
    public int s1;
    public int t1;
    public int u1;
    public int v1;
    public int w1;
    public int x1;
    public int y1;
    public int z1;

    public lx5(final Context context, final TLRPC.TL_chatInviteExported tL_chatInviteExported, final TLRPC.ChatFull chatFull, final HashMap hashMap, final e eVar, final long j, boolean z, boolean z2) {
        super(context, false);
        this.T1 = new ArrayList();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        boolean z3 = true;
        this.a2 = true;
        this.b2 = false;
        this.h1 = tL_chatInviteExported;
        this.i1 = hashMap;
        this.K1 = eVar;
        this.j1 = chatFull;
        this.W1 = j;
        this.R1 = z;
        this.X1 = z2;
        int i = svb.a7;
        o0(svb.w0(i, this.H0));
        H(i);
        this.c2 = this.F0;
        this.a0 = -1;
        if (hashMap == null) {
            this.i1 = new HashMap();
        }
        this.Y1 = ConnectionsManager.getInstance(this.a).getCurrentTime() - (System.currentTimeMillis() / 1000);
        ww5 ww5Var = new ww5(this, context);
        this.b = ww5Var;
        ww5Var.setWillNotDraw(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ul.g1(), 51);
        layoutParams.topMargin = ul.M(48.0f);
        View view = new View(context);
        this.O1 = view;
        view.setAlpha(0.0f);
        byte b = 4;
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        xw5 xw5Var = new xw5(this, context);
        this.L1 = xw5Var;
        xw5Var.y1();
        xw5Var.setTag(14);
        getContext();
        l96 l96Var = new l96(1, false);
        xw5Var.setLayoutManager(l96Var);
        gx5 gx5Var = new gx5(this);
        this.J1 = gx5Var;
        xw5Var.setAdapter(gx5Var);
        xw5Var.setVerticalScrollBarEnabled(false);
        xw5Var.setClipToPadding(false);
        xw5Var.setNestedScrollingEnabled(true);
        xw5Var.setOnScrollListener(new yw5(this, l96Var));
        xw5Var.setOnItemClickListener(new qd9() { // from class: sw5
            /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
            /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
            @Override // qd9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i2, View view2) {
                HashMap hashMap2;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter2;
                TLRPC.User user;
                TLRPC.ChannelParticipant channelParticipant;
                lx5 lx5Var = lx5.this;
                int i3 = lx5Var.n1;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                if (i2 == i3 && tL_chatInviteExported2.admin_id == uic.h(lx5Var.a).n) {
                    return;
                }
                int i4 = lx5Var.s1;
                boolean z4 = i2 >= i4 && i2 < lx5Var.t1;
                int i5 = lx5Var.v1;
                boolean z5 = i2 >= i5 && i2 < lx5Var.w1;
                int i6 = lx5Var.E1;
                boolean z6 = i2 >= i6 && i2 < lx5Var.F1;
                if ((i2 != lx5Var.n1 && !z4 && !z6) || (hashMap2 = hashMap) == null) {
                    return;
                }
                long j2 = tL_chatInviteExported2.admin_id;
                if (z4) {
                    tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) lx5Var.T1.get(i2 - i4);
                    j2 = tL_chatInviteImporter2.user_id;
                } else if (z5) {
                    tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) lx5Var.U1.get(i2 - i5);
                    j2 = tL_chatInviteImporter2.user_id;
                } else {
                    if (!z6) {
                        tL_chatInviteImporter = null;
                        user = (TLRPC.User) hashMap2.get(Long.valueOf(j2));
                        if (user == null) {
                            qh7.s1(uic.t0).j4(user, false, false);
                            if (!z4 || tL_chatInviteExported2.subscription_pricing == null) {
                                ul.f3(new ei4((Object) lx5Var, (Object) user, (Object) eVar, (byte) 29), 100L);
                                lx5Var.dismiss();
                                return;
                            }
                            TLRPC.ChatFull chatFull2 = chatFull;
                            if (chatFull2 != null && chatFull2.participants != null) {
                                for (int i7 = 0; i7 < chatFull2.participants.participants.size(); i7++) {
                                    if (chatFull2.participants.participants.get(i7).user_id == j2 && (chatFull2.participants.participants.get(i7) instanceof TLRPC.TL_chatChannelParticipant)) {
                                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatFull2.participants.participants.get(i7)).channelParticipant;
                                        break;
                                    }
                                }
                            }
                            channelParticipant = null;
                            Context context2 = context;
                            long j3 = j;
                            if (channelParticipant != null) {
                                lx5.B0(context2, lx5Var.a, -j3, tL_chatInviteExported2.subscription_pricing, tL_chatInviteImporter, channelParticipant, lx5Var.H0);
                                return;
                            }
                            wd wdVar = new wd(3, null, context2);
                            wdVar.t(120L);
                            qh7.s1(lx5Var.a).K0(qh7.s1(lx5Var.a).M0(Long.valueOf(j3)), user, new uw5(lx5Var, wdVar, context2, j3, tL_chatInviteExported2, tL_chatInviteImporter, (byte) 0));
                            return;
                        }
                        return;
                    }
                    tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) lx5Var.V1.get(i2 - i6);
                    j2 = tL_chatInviteImporter2.user_id;
                }
                tL_chatInviteImporter = tL_chatInviteImporter2;
                user = (TLRPC.User) hashMap2.get(Long.valueOf(j2));
                if (user == null) {
                }
            }
        });
        TextView textView = new TextView(context);
        this.M1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setTextSize(1, 20.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(ul.M(23.0f), 0, ul.M(23.0f), 0);
        textView.setGravity(16);
        textView.setTypeface(ul.o());
        if (z) {
            textView.setText(fg6.M0(2131748896, null));
            this.S1 = false;
            textView.setVisibility(4);
            textView.setAlpha(0.0f);
            z3 = false;
        } else {
            if (tL_chatInviteExported.expired) {
                textView.setText(fg6.M0(2131750833, null));
            } else if (tL_chatInviteExported.revoked) {
                textView.setText(fg6.M0(2131745686, null));
            } else {
                textView.setText(fg6.M0(2131748896, null));
            }
            this.S1 = true;
        }
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            yx3.l(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false);
            textView.setText(spannableStringBuilder);
        }
        this.b.addView(xw5Var, n0f.d(-1, -1.0f, 51, 0.0f, !z3 ? 0.0f : 44.0f, 0.0f, 0.0f));
        this.b.addView(textView, n0f.d(-1, z3 ? 50.0f : 44.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        E0();
        z0();
        if (hashMap == null || hashMap.get(Long.valueOf(tL_chatInviteExported.admin_id)) == null) {
            TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
            tL_users_getUsers.id.add(qh7.s1(uic.t0).o1(tL_chatInviteExported.admin_id));
            ConnectionsManager.getInstance(uic.t0).sendRequest(tL_users_getUsers, new v55(this, b));
        }
        updateColors();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r12v3, types: [android.view.View, gf0] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r1v17, types: [android.view.View, zqb] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.View, android.widget.TextView, db6] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    public static void B0(Context context, int i, long j, TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, TLRPC.ChannelParticipant channelParticipant, nvb nvbVar) {
        boolean z;
        int i2;
        String str;
        qy0 h = to9.h(1, nvbVar, context, false);
        qy0[] qy0VarArr = new qy0[1];
        ?? j2 = to9.j(context, 1);
        j2.setPadding(ul.M(16.0f), ul.M(20.0f), ul.M(16.0f), ul.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        ?? frameLayout = new FrameLayout(context);
        j2.addView(frameLayout, n0f.t(-1, -2, 7, 0, 0, 0, 10));
        ?? gf0Var = new gf0(context);
        gf0Var.setRoundRadius(ul.M(50.0f));
        uc0 uc0Var = new uc0((nvb) null);
        if (j >= 0) {
            z = 0;
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
            uc0Var.q(X1);
            gf0Var.g(X1, uc0Var);
        } else {
            z = 0;
            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
            uc0Var.p(M0);
            gf0Var.g(M0, uc0Var);
        }
        frameLayout.addView(gf0Var, n0f.e(100, 100, 17));
        Drawable drawable = context.getResources().getDrawable(R.drawable.star_small_outline);
        int i3 = svb.h5;
        int w0 = svb.w0(i3, nvbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.star_small_inner);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        qwb.x(imageView, drawable, i3, nvbVar, mode);
        frameLayout.addView(imageView, n0f.e(28, 28, 17));
        imageView.setTranslationX(ul.M(34.0f));
        imageView.setTranslationY(ul.M(35.0f));
        imageView.setScaleX(1.1f);
        imageView.setScaleY(1.1f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(drawable2);
        frameLayout.addView(imageView2, n0f.e(28, 28, 17));
        imageView2.setTranslationX(ul.M(34.0f));
        imageView2.setTranslationY(ul.M(35.0f));
        TextView textView = new TextView(context);
        xg4.w(textView, svb.j5, nvbVar, 1, 20.0f);
        to9.q(textView, 17, null, 2131744570);
        TextView m = er8.m(j2, textView, n0f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        int i4 = svb.B6;
        qwb.X(m, i4, nvbVar);
        int i5 = tL_starsSubscriptionPricing.period;
        if (i5 == 2592000) {
            Object[] objArr = new Object[1];
            objArr[z] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            m.setText(c7b.b1(z, fg6.a0(null, null, 2131744582, objArr), 0.8f, null));
            i2 = i4;
        } else {
            boolean z2 = z;
            String str2 = i5 == 300 ? "5min" : "min";
            Locale locale = Locale.US;
            i2 = i4;
            Object[] objArr2 = new Object[2];
            objArr2[z2 ? 1 : 0] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            objArr2[1] = str2;
            m.setText(c7b.b1(z2, String.format(locale, "⭐%1$d/%2$s", objArr2), 0.8f, null));
        }
        TextView m2 = er8.m(j2, m, n0f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m2.setTextSize(1, 14.0f);
        m2.setGravity(17);
        qwb.X(m2, i2, nvbVar);
        int i6 = tL_starsSubscriptionPricing.period;
        if (i6 == 2592000) {
            m2.setText(fg6.a0(null, null, 2131744657, gj0.h().e((int) ((tL_starsSubscriptionPricing.amount / 1000.0d) * qh7.s1(i).n4.D3.i), "USD")));
        } else {
            m2.setText(String.format(Locale.US, "appx. %1$s per %2$s", gj0.h().e((int) (qh7.s1(i).n4.D3.i * (tL_starsSubscriptionPricing.amount / 1000.0d)), "USD"), i6 == 300 ? "5min" : "min"));
        }
        j2.addView(m2, n0f.t(-1, -2, 17, 20, 0, 20, 4));
        ?? zqbVar = new zqb(context, nvbVar);
        ?? db6Var = new db6(context, nvbVar);
        db6Var.setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(12.66f), ul.M(9.33f));
        db6Var.setEllipsize(TextUtils.TruncateAt.END);
        int i7 = svb.Xc;
        qwb.X(db6Var, i7, nvbVar);
        qwb.G(db6Var, i7, nvbVar);
        db6Var.setTextSize(1, 14.0f);
        db6Var.setSingleLine(true);
        db6Var.setDisablePaddingsOffsetY(true);
        jd0 jd0Var = new jd0(24.0f, i, db6Var);
        TLRPC.User X12 = qh7.s1(i).X1(Long.valueOf(tL_chatInviteImporter.user_id));
        boolean z3 = X12 == null;
        String r = ijc.r(X12);
        jd0Var.e(X12);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) r));
        spannableStringBuilder.setSpan(jd0Var, 0, 1, 33);
        spannableStringBuilder.setSpan(new zw5(qy0VarArr, tL_chatInviteImporter), 3, spannableStringBuilder.length(), 33);
        db6Var.setText(spannableStringBuilder);
        if (z3) {
            str = null;
        } else {
            str = null;
            zqbVar.m(db6Var, fg6.M0(2131744658, null));
        }
        zqbVar.g(fg6.M0(2131744653, str), fg6.a0(null, null, 2131742283, fg6.D0().r0().format(new Date(tL_chatInviteImporter.date * 1000)), fg6.D0().o0().format(new Date(tL_chatInviteImporter.date * 1000))), null, null);
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (channelParticipant != null) {
            zqbVar.g(fg6.M0(channelParticipant.subscription_until_date > currentTime ? 2131744654 : 2131744656, null), fg6.a0(null, null, 2131742283, fg6.D0().r0().format(new Date(channelParticipant.subscription_until_date * 1000)), fg6.D0().o0().format(new Date(channelParticipant.subscription_until_date * 1000))), null, null);
        }
        j2.addView(zqbVar, n0f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
        db6 db6Var2 = new db6(context, nvbVar);
        qwb.X(db6Var2, svb.z6, nvbVar);
        qwb.G(db6Var2, i7, nvbVar);
        db6Var2.setTextSize(1, 14.0f);
        db6Var2.setText(ul.P2(fg6.M0(2131744525, null), -1, 0, new eh1(context, (byte) 4), null));
        db6Var2.setGravity(17);
        j2.addView(db6Var2, n0f.k(14.0f, 15.0f, 14.0f, 15.0f, -1, -2));
        g61 g61Var = new g61(nvbVar, context, true);
        g61Var.i(fg6.M0(2131747506, null), false, true);
        j2.addView(g61Var, n0f.o(-1, 48));
        g61Var.setOnClickListener(new g5(qy0VarArr, (byte) 2));
        h.N = j2;
        qy0VarArr[0] = h;
        h.R0 = false;
        h.F();
        qy0VarArr[0].show();
    }

    public static void C0(View view) {
        if (view instanceof vj5) {
            ((vj5) view).getTextView().setTextColor(svb.x0(null, svb.L6, false));
            return;
        }
        if (view instanceof w96) {
            ((w96) view).f();
        } else if (view instanceof atb) {
            qwb.X(((atb) view).getTextView(), svb.B6, null);
        } else if (view instanceof ric) {
            ((ric) view).i(0);
        }
    }

    @Override // qy0
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z) {
        Integer num;
        View view = this.O1;
        Object tag = view.getTag();
        if (z) {
            if (tag == null) {
                return;
            } else {
                num = null;
            }
        } else if (tag != null) {
            return;
        } else {
            num = 1;
        }
        view.setTag(num);
        TextView textView = this.M1;
        if (z) {
            view.setVisibility(0);
            textView.setVisibility(0);
        }
        AnimatorSet animatorSet = this.N1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.N1 = animatorSet2;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z ? 1.0f : 0.0f));
        if (!this.S1) {
            this.N1.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, z ? 1.0f : 0.0f));
        }
        this.N1.setDuration(150L);
        this.N1.addListener(new oi4((byte) 8, this, z));
        this.N1.start();
    }

    public final void D0() {
        xw5 xw5Var = this.L1;
        int childCount = xw5Var.getChildCount();
        View view = this.O1;
        TextView textView = this.M1;
        if (childCount <= 0) {
            int paddingTop = xw5Var.getPaddingTop();
            this.P1 = paddingTop;
            xw5Var.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.P1);
            view.setTranslationY(this.P1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = xw5Var.getChildAt(0);
        md9 md9Var = (md9) xw5Var.H(childAt);
        int top = childAt.getTop();
        if (top < 0 || md9Var == null || md9Var.b() != 0) {
            A0(true);
        } else {
            A0(false);
            i = top;
        }
        if (this.P1 != i) {
            this.P1 = i;
            xw5Var.setTopGlowOffset(i);
            if (textView != null) {
                textView.setTranslationY(this.P1);
            }
            view.setTranslationY(this.P1);
            this.b.invalidate();
        }
    }

    public final void E0() {
        int i;
        boolean z = false;
        this.I1 = 0;
        this.o1 = -1;
        this.p1 = -1;
        this.q1 = -1;
        this.r1 = -1;
        this.s1 = -1;
        this.t1 = -1;
        this.A1 = -1;
        this.B1 = -1;
        this.x1 = -1;
        this.y1 = -1;
        this.C1 = -1;
        this.D1 = -1;
        this.E1 = -1;
        this.F1 = -1;
        this.z1 = -1;
        this.k1 = -1;
        this.l1 = -1;
        this.u1 = -1;
        this.v1 = -1;
        this.w1 = -1;
        boolean z2 = true;
        if (this.R1) {
            i = 0;
        } else {
            this.x1 = 0;
            this.I1 = 2;
            this.y1 = 1;
            i = 2;
        }
        TLRPC.TL_chatInviteExported tL_chatInviteExported = this.h1;
        if (tL_chatInviteExported.subscription_pricing != null) {
            int i2 = i + 1;
            this.k1 = i;
            i += 2;
            this.I1 = i;
            this.l1 = i2;
        }
        this.m1 = i;
        this.I1 = i + 2;
        this.n1 = i + 1;
        int i3 = tL_chatInviteExported.usage;
        boolean z3 = i3 > 0 || tL_chatInviteExported.usage_limit > 0 || tL_chatInviteExported.requested > 0 || tL_chatInviteExported.subscription_expired > 0;
        ArrayList arrayList = this.T1;
        int size = arrayList.size();
        ArrayList arrayList2 = this.V1;
        ArrayList arrayList3 = this.U1;
        boolean z4 = i3 > size || tL_chatInviteExported.subscription_expired > arrayList3.size() || (tL_chatInviteExported.request_needed && tL_chatInviteExported.requested > arrayList2.size());
        if (!arrayList.isEmpty()) {
            int i4 = this.I1;
            int i5 = i4 + 1;
            this.I1 = i5;
            this.r1 = i4;
            this.s1 = i5;
            int size2 = arrayList.size() + i5;
            this.I1 = size2;
            this.t1 = size2;
            z = true;
        }
        if (!arrayList3.isEmpty()) {
            int i6 = this.I1;
            int i7 = i6 + 1;
            this.I1 = i7;
            this.u1 = i6;
            this.v1 = i7;
            int size3 = arrayList3.size() + i7;
            this.I1 = size3;
            this.w1 = size3;
            z = true;
        }
        if (arrayList2.isEmpty()) {
            z2 = z;
        } else {
            int i8 = this.I1;
            int i9 = i8 + 1;
            this.I1 = i9;
            this.D1 = i8;
            this.E1 = i9;
            int size4 = arrayList2.size() + i9;
            this.I1 = size4;
            this.F1 = size4;
        }
        if ((z3 || z4) && !z2) {
            int i10 = this.I1;
            this.o1 = i10;
            this.z1 = i10 + 1;
            this.I1 = i10 + 3;
            this.A1 = i10 + 2;
        }
        this.J1.f();
    }

    @Override // qy0
    public final void l0() {
        int i;
        super.l0();
        try {
            int w0 = svb.w0(svb.a7, this.H0);
            if (this.q0 != null) {
                o0(w0);
            }
            if (this.E0 < 0 && (i = this.F0) == this.c2 && w0 != i) {
                this.F0 = w0;
                this.c2 = w0;
                t0(w0);
            }
            y0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // qy0, android.app.Dialog
    public final void show() {
        super.show();
        this.b2 = false;
    }

    public final void updateColors() {
        TextView textView = this.M1;
        if (textView != null) {
            textView.setTextColor(svb.x0(null, svb.j5, false));
            textView.setLinkTextColor(svb.x0(null, svb.k5, false));
            textView.setHighlightColor(svb.x0(null, svb.l5, false));
            if (!this.S1) {
                textView.setBackgroundColor(svb.x0(null, svb.d6, false));
            }
        }
        int x0 = svb.x0(null, svb.A5, false);
        xw5 xw5Var = this.L1;
        xw5Var.setGlowColor(x0);
        this.O1.setBackgroundColor(svb.x0(null, svb.V5, false));
        o0(svb.x0(null, svb.a7, false));
        int hiddenChildCount = xw5Var.getHiddenChildCount();
        for (int i = 0; i < xw5Var.getChildCount(); i++) {
            C0(xw5Var.getChildAt(i));
        }
        for (int i2 = 0; i2 < hiddenChildCount; i2++) {
            C0(xw5Var.X(i2));
        }
        int cachedChildCount = xw5Var.getCachedChildCount();
        for (int i3 = 0; i3 < cachedChildCount; i3++) {
            C0(xw5Var.Q(i3));
        }
        int attachedScrapChildCount = xw5Var.getAttachedScrapChildCount();
        for (int i4 = 0; i4 < attachedScrapChildCount; i4++) {
            C0(xw5Var.P(i4));
        }
        this.b.invalidate();
    }

    public final void y0() {
        TextView textView = this.M1;
        if (textView != null) {
            try {
                textView.setTextColor(svb.x0(null, svb.j5, false));
                textView.setLinkTextColor(svb.x0(null, svb.k5, false));
                textView.setHighlightColor(svb.x0(null, svb.l5, false));
                if (!this.S1) {
                    textView.setBackgroundColor(svb.x0(null, svb.d6, false));
                }
            } catch (Exception e) {
                if4.g(e, true);
                return;
            }
        }
        xw5 xw5Var = this.L1;
        if (xw5Var != null) {
            xw5Var.setGlowColor(svb.x0(null, svb.A5, false));
        }
        View view = this.O1;
        if (view != null) {
            view.setBackgroundColor(svb.x0(null, svb.V5, false));
        }
    }

    public final void z0() {
        final boolean z;
        final boolean z2;
        if (this.G1) {
            return;
        }
        TLRPC.TL_chatInviteExported tL_chatInviteExported = this.h1;
        int i = tL_chatInviteExported.usage;
        ArrayList arrayList = this.T1;
        boolean z3 = i > arrayList.size();
        int i2 = tL_chatInviteExported.subscription_expired;
        ArrayList arrayList2 = this.U1;
        final boolean z4 = i2 > arrayList2.size();
        boolean z5 = tL_chatInviteExported.request_needed;
        ArrayList arrayList3 = this.V1;
        final boolean z6 = z5 && tL_chatInviteExported.requested > arrayList3.size();
        if (z3) {
            z2 = false;
            z = false;
        } else if (z4) {
            z2 = false;
            z = true;
        } else {
            if (!z6) {
                return;
            }
            z = false;
            z2 = true;
        }
        final ArrayList arrayList4 = z2 ? arrayList3 : z ? arrayList2 : arrayList;
        TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
        tL_messages_getChatInviteImporters.flags |= 2;
        tL_messages_getChatInviteImporters.link = tL_chatInviteExported.link;
        tL_messages_getChatInviteImporters.peer = qh7.s1(uic.t0).j1(-this.W1);
        tL_messages_getChatInviteImporters.requested = z2;
        tL_messages_getChatInviteImporters.subscription_expired = z;
        if (arrayList4.isEmpty()) {
            tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
        } else {
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList4.get(arrayList4.size() - 1);
            tL_messages_getChatInviteImporters.offset_user = qh7.s1(this.a).q1((TLRPC.User) this.i1.get(Long.valueOf(tL_chatInviteImporter.user_id)));
            tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
        }
        this.G1 = true;
        ConnectionsManager.getInstance(uic.t0).sendRequest(tL_messages_getChatInviteImporters, new RequestDelegate() { // from class: tw5
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final lx5 lx5Var = lx5.this;
                final ArrayList arrayList5 = arrayList4;
                final boolean z7 = z2;
                final boolean z8 = z;
                final boolean z9 = z6;
                final boolean z10 = z4;
                ul.e3(new Runnable() { // from class: vw5
                    /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
                    
                        if (r4.size() < r1.count) goto L25;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:12:0x005e, code lost:
                    
                        r5 = false;
                     */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        lx5 lx5Var2 = lx5.this;
                        if (tL_error == null) {
                            TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject;
                            ArrayList<TLRPC.TL_chatInviteImporter> arrayList6 = tL_messages_chatInviteImporters.importers;
                            ArrayList arrayList7 = arrayList5;
                            arrayList7.addAll(arrayList6);
                            for (int i3 = 0; i3 < tL_messages_chatInviteImporters.users.size(); i3++) {
                                TLRPC.User user = tL_messages_chatInviteImporters.users.get(i3);
                                lx5Var2.i1.put(Long.valueOf(user.id), user);
                            }
                            boolean z11 = true;
                            if (!z7) {
                                boolean z12 = z8;
                                boolean z13 = z9;
                                if (z12) {
                                    lx5Var2.H1 = z11;
                                    lx5Var2.E0();
                                } else {
                                    lx5Var2.H1 = z11;
                                    lx5Var2.E0();
                                }
                            }
                        }
                        lx5Var2.G1 = false;
                    }
                });
            }
        });
    }
}
