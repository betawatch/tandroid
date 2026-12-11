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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ny5 extends vy0 {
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
    public final iy5 J1;
    public final e K1;
    public final ay5 L1;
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
    public ug1 Z1;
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

    public ny5(final Context context, final TLRPC.TL_chatInviteExported tL_chatInviteExported, final TLRPC.ChatFull chatFull, final HashMap hashMap, final e eVar, final long j, boolean z, boolean z2) {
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
        int i = jwb.a7;
        o0(jwb.w0(i, this.H0));
        H(i);
        this.c2 = this.F0;
        this.a0 = -1;
        if (hashMap == null) {
            this.i1 = new HashMap();
        }
        this.Y1 = ConnectionsManager.getInstance(this.a).getCurrentTime() - (System.currentTimeMillis() / 1000);
        zx5 zx5Var = new zx5(this, context);
        this.b = zx5Var;
        zx5Var.setWillNotDraw(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, am.h1(), 51);
        layoutParams.topMargin = am.M(48.0f);
        View view = new View(context);
        this.O1 = view;
        view.setAlpha(0.0f);
        byte b = 4;
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        ay5 ay5Var = new ay5(this, context);
        this.L1 = ay5Var;
        ay5Var.y1();
        ay5Var.setTag(14);
        getContext();
        pa6 pa6Var = new pa6(1, false);
        ay5Var.setLayoutManager(pa6Var);
        iy5 iy5Var = new iy5(this);
        this.J1 = iy5Var;
        ay5Var.setAdapter(iy5Var);
        ay5Var.setVerticalScrollBarEnabled(false);
        ay5Var.setClipToPadding(false);
        ay5Var.setNestedScrollingEnabled(true);
        ay5Var.setOnScrollListener(new by5(this, pa6Var));
        ay5Var.setOnItemClickListener(new me9() { // from class: vx5
            /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
            /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
            @Override // me9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i2, View view2) {
                HashMap hashMap2;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter2;
                TLRPC.User user;
                TLRPC.ChannelParticipant channelParticipant;
                ny5 ny5Var = ny5.this;
                int i3 = ny5Var.n1;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                if (i2 == i3 && tL_chatInviteExported2.admin_id == djc.h(ny5Var.a).n) {
                    return;
                }
                int i4 = ny5Var.s1;
                boolean z4 = i2 >= i4 && i2 < ny5Var.t1;
                int i5 = ny5Var.v1;
                boolean z5 = i2 >= i5 && i2 < ny5Var.w1;
                int i6 = ny5Var.E1;
                boolean z6 = i2 >= i6 && i2 < ny5Var.F1;
                if ((i2 != ny5Var.n1 && !z4 && !z6) || (hashMap2 = hashMap) == null) {
                    return;
                }
                long j2 = tL_chatInviteExported2.admin_id;
                if (z4) {
                    tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) ny5Var.T1.get(i2 - i4);
                    j2 = tL_chatInviteImporter2.user_id;
                } else if (z5) {
                    tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) ny5Var.U1.get(i2 - i5);
                    j2 = tL_chatInviteImporter2.user_id;
                } else {
                    if (!z6) {
                        tL_chatInviteImporter = null;
                        user = (TLRPC.User) hashMap2.get(Long.valueOf(j2));
                        if (user == null) {
                            li7.s1(djc.t0).j4(user, false, false);
                            if (!z4 || tL_chatInviteExported2.subscription_pricing == null) {
                                am.g3(new qi4((Object) ny5Var, (Object) user, (Object) eVar, (byte) 27), 100L);
                                ny5Var.dismiss();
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
                                ny5.B0(context2, ny5Var.a, -j3, tL_chatInviteExported2.subscription_pricing, tL_chatInviteImporter, channelParticipant, ny5Var.H0);
                                return;
                            }
                            ce ceVar = new ce(3, null, context2);
                            ceVar.r(120L);
                            li7.s1(ny5Var.a).K0(li7.s1(ny5Var.a).M0(Long.valueOf(j3)), user, new xx5(ny5Var, ceVar, context2, j3, tL_chatInviteExported2, tL_chatInviteImporter, (byte) 0));
                            return;
                        }
                        return;
                    }
                    tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) ny5Var.V1.get(i2 - i6);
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
        textView.setPadding(am.M(23.0f), 0, am.M(23.0f), 0);
        textView.setGravity(16);
        textView.setTypeface(am.o());
        if (z) {
            textView.setText(jh6.M0(2131748879, null));
            this.S1 = false;
            textView.setVisibility(4);
            textView.setAlpha(0.0f);
            z3 = false;
        } else {
            if (tL_chatInviteExported.expired) {
                textView.setText(jh6.M0(2131750834, null));
            } else if (tL_chatInviteExported.revoked) {
                textView.setText(jh6.M0(2131745669, null));
            } else {
                textView.setText(jh6.M0(2131748879, null));
            }
            this.S1 = true;
        }
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            ay3.l(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false);
            textView.setText(spannableStringBuilder);
        }
        this.b.addView(ay5Var, b1f.d(-1, -1.0f, 51, 0.0f, !z3 ? 0.0f : 44.0f, 0.0f, 0.0f));
        this.b.addView(textView, b1f.d(-1, z3 ? 50.0f : 44.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        E0();
        z0();
        if (hashMap == null || hashMap.get(Long.valueOf(tL_chatInviteExported.admin_id)) == null) {
            TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
            tL_users_getUsers.id.add(li7.s1(djc.t0).o1(tL_chatInviteExported.admin_id));
            ConnectionsManager.getInstance(djc.t0).sendRequest(tL_users_getUsers, new z65(this, b));
        }
        updateColors();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r12v3, types: [android.view.View, lf0] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r1v17, types: [android.view.View, qrb] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.View, android.widget.TextView, hc6] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    public static void B0(Context context, int i, long j, TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, TLRPC.ChannelParticipant channelParticipant, ewb ewbVar) {
        boolean z;
        int i2;
        String str;
        vy0 h = gp9.h(1, ewbVar, context, false);
        vy0[] vy0VarArr = new vy0[1];
        ?? j2 = gp9.j(context, 1);
        j2.setPadding(am.M(16.0f), am.M(20.0f), am.M(16.0f), am.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        ?? frameLayout = new FrameLayout(context);
        j2.addView(frameLayout, b1f.t(-1, -2, 7, 0, 0, 0, 10));
        ?? lf0Var = new lf0(context);
        lf0Var.setRoundRadius(am.M(50.0f));
        zc0 zc0Var = new zc0((ewb) null);
        if (j >= 0) {
            z = 0;
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
            zc0Var.q(X1);
            lf0Var.g(X1, zc0Var);
        } else {
            z = 0;
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
            zc0Var.p(M0);
            lf0Var.g(M0, zc0Var);
        }
        frameLayout.addView(lf0Var, b1f.e(100, 100, 17));
        Drawable drawable = context.getResources().getDrawable(R.drawable.star_small_outline);
        int i3 = jwb.h5;
        int w0 = jwb.w0(i3, ewbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.star_small_inner);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        hxb.x(imageView, drawable, i3, ewbVar, mode);
        frameLayout.addView(imageView, b1f.e(28, 28, 17));
        imageView.setTranslationX(am.M(34.0f));
        imageView.setTranslationY(am.M(35.0f));
        imageView.setScaleX(1.1f);
        imageView.setScaleY(1.1f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(drawable2);
        frameLayout.addView(imageView2, b1f.e(28, 28, 17));
        imageView2.setTranslationX(am.M(34.0f));
        imageView2.setTranslationY(am.M(35.0f));
        TextView textView = new TextView(context);
        ah4.w(textView, jwb.j5, ewbVar, 1, 20.0f);
        gp9.q(textView, 17, null, 2131744547);
        TextView m = zr8.m(j2, textView, b1f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        int i4 = jwb.B6;
        hxb.X(m, i4, ewbVar);
        int i5 = tL_starsSubscriptionPricing.period;
        if (i5 == 2592000) {
            Object[] objArr = new Object[1];
            objArr[z] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            m.setText(t7b.c1(z, jh6.a0(null, null, 2131744559, objArr), 0.8f, null));
            i2 = i4;
        } else {
            boolean z2 = z;
            String str2 = i5 == 300 ? "5min" : "min";
            Locale locale = Locale.US;
            i2 = i4;
            Object[] objArr2 = new Object[2];
            objArr2[z2 ? 1 : 0] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            objArr2[1] = str2;
            m.setText(t7b.c1(z2, String.format(locale, "⭐%1$d/%2$s", objArr2), 0.8f, null));
        }
        TextView m2 = zr8.m(j2, m, b1f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m2.setTextSize(1, 14.0f);
        m2.setGravity(17);
        hxb.X(m2, i2, ewbVar);
        int i6 = tL_starsSubscriptionPricing.period;
        if (i6 == 2592000) {
            m2.setText(jh6.a0(null, null, 2131744634, mj0.h().e((int) ((tL_starsSubscriptionPricing.amount / 1000.0d) * li7.s1(i).n4.C3.i), "USD")));
        } else {
            m2.setText(String.format(Locale.US, "appx. %1$s per %2$s", mj0.h().e((int) (li7.s1(i).n4.C3.i * (tL_starsSubscriptionPricing.amount / 1000.0d)), "USD"), i6 == 300 ? "5min" : "min"));
        }
        j2.addView(m2, b1f.t(-1, -2, 17, 20, 0, 20, 4));
        ?? qrbVar = new qrb(context, ewbVar);
        ?? hc6Var = new hc6(context, ewbVar);
        hc6Var.setPadding(am.M(12.66f), am.M(9.33f), am.M(12.66f), am.M(9.33f));
        hc6Var.setEllipsize(TextUtils.TruncateAt.END);
        int i7 = jwb.Xc;
        hxb.X(hc6Var, i7, ewbVar);
        hxb.G(hc6Var, i7, ewbVar);
        hc6Var.setTextSize(1, 14.0f);
        hc6Var.setSingleLine(true);
        hc6Var.setDisablePaddingsOffsetY(true);
        od0 od0Var = new od0(24.0f, i, hc6Var);
        TLRPC.User X12 = li7.s1(i).X1(Long.valueOf(tL_chatInviteImporter.user_id));
        boolean z3 = X12 == null;
        String r = rjc.r(X12);
        od0Var.e(X12);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) r));
        spannableStringBuilder.setSpan(od0Var, 0, 1, 33);
        spannableStringBuilder.setSpan(new cy5(vy0VarArr, tL_chatInviteImporter), 3, spannableStringBuilder.length(), 33);
        hc6Var.setText(spannableStringBuilder);
        if (z3) {
            str = null;
        } else {
            str = null;
            qrbVar.m(hc6Var, jh6.M0(2131744635, null));
        }
        qrbVar.g(jh6.M0(2131744630, str), jh6.a0(null, null, 2131742260, jh6.D0().r0().format(new Date(tL_chatInviteImporter.date * 1000)), jh6.D0().o0().format(new Date(tL_chatInviteImporter.date * 1000))), null, null);
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (channelParticipant != null) {
            qrbVar.g(jh6.M0(channelParticipant.subscription_until_date > currentTime ? 2131744631 : 2131744633, null), jh6.a0(null, null, 2131742260, jh6.D0().r0().format(new Date(channelParticipant.subscription_until_date * 1000)), jh6.D0().o0().format(new Date(channelParticipant.subscription_until_date * 1000))), null, null);
        }
        j2.addView(qrbVar, b1f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
        hc6 hc6Var2 = new hc6(context, ewbVar);
        hxb.X(hc6Var2, jwb.z6, ewbVar);
        hxb.G(hc6Var2, i7, ewbVar);
        hc6Var2.setTextSize(1, 14.0f);
        hc6Var2.setText(am.Q2(jh6.M0(2131744502, null), -1, 0, new gh1(context, (byte) 4), null));
        hc6Var2.setGravity(17);
        j2.addView(hc6Var2, b1f.k(14.0f, 15.0f, 14.0f, 15.0f, -1, -2));
        l61 l61Var = new l61(ewbVar, context, true);
        l61Var.i(jh6.M0(2131747489, null), false, true);
        j2.addView(l61Var, b1f.o(-1, 48));
        l61Var.setOnClickListener(new g5(vy0VarArr, (byte) 2));
        h.N = j2;
        vy0VarArr[0] = h;
        h.R0 = false;
        h.F();
        vy0VarArr[0].show();
    }

    public static void C0(View view) {
        if (view instanceof yk5) {
            ((yk5) view).getTextView().setTextColor(jwb.x0(null, jwb.L6, false));
            return;
        }
        if (view instanceof bb6) {
            ((bb6) view).h();
        } else if (view instanceof rtb) {
            hxb.X(((rtb) view).getTextView(), jwb.B6, null);
        } else if (view instanceof ajc) {
            ((ajc) view).i(0);
        }
    }

    @Override // vy0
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
        this.N1.addListener(new ri4((byte) 8, this, z));
        this.N1.start();
    }

    public final void D0() {
        ay5 ay5Var = this.L1;
        int childCount = ay5Var.getChildCount();
        View view = this.O1;
        TextView textView = this.M1;
        if (childCount <= 0) {
            int paddingTop = ay5Var.getPaddingTop();
            this.P1 = paddingTop;
            ay5Var.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.P1);
            view.setTranslationY(this.P1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = ay5Var.getChildAt(0);
        ie9 ie9Var = (ie9) ay5Var.H(childAt);
        int top = childAt.getTop();
        if (top < 0 || ie9Var == null || ie9Var.b() != 0) {
            A0(true);
        } else {
            A0(false);
            i = top;
        }
        if (this.P1 != i) {
            this.P1 = i;
            ay5Var.setTopGlowOffset(i);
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

    @Override // vy0
    public final void l0() {
        int i;
        super.l0();
        try {
            int w0 = jwb.w0(jwb.a7, this.H0);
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
            lf4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        this.b2 = false;
    }

    public final void updateColors() {
        TextView textView = this.M1;
        if (textView != null) {
            textView.setTextColor(jwb.x0(null, jwb.j5, false));
            textView.setLinkTextColor(jwb.x0(null, jwb.k5, false));
            textView.setHighlightColor(jwb.x0(null, jwb.l5, false));
            if (!this.S1) {
                textView.setBackgroundColor(jwb.x0(null, jwb.d6, false));
            }
        }
        int x0 = jwb.x0(null, jwb.A5, false);
        ay5 ay5Var = this.L1;
        ay5Var.setGlowColor(x0);
        this.O1.setBackgroundColor(jwb.x0(null, jwb.V5, false));
        o0(jwb.x0(null, jwb.a7, false));
        int hiddenChildCount = ay5Var.getHiddenChildCount();
        for (int i = 0; i < ay5Var.getChildCount(); i++) {
            C0(ay5Var.getChildAt(i));
        }
        for (int i2 = 0; i2 < hiddenChildCount; i2++) {
            C0(ay5Var.X(i2));
        }
        int cachedChildCount = ay5Var.getCachedChildCount();
        for (int i3 = 0; i3 < cachedChildCount; i3++) {
            C0(ay5Var.Q(i3));
        }
        int attachedScrapChildCount = ay5Var.getAttachedScrapChildCount();
        for (int i4 = 0; i4 < attachedScrapChildCount; i4++) {
            C0(ay5Var.P(i4));
        }
        this.b.invalidate();
    }

    public final void y0() {
        TextView textView = this.M1;
        if (textView != null) {
            try {
                textView.setTextColor(jwb.x0(null, jwb.j5, false));
                textView.setLinkTextColor(jwb.x0(null, jwb.k5, false));
                textView.setHighlightColor(jwb.x0(null, jwb.l5, false));
                if (!this.S1) {
                    textView.setBackgroundColor(jwb.x0(null, jwb.d6, false));
                }
            } catch (Exception e) {
                lf4.g(e, true);
                return;
            }
        }
        ay5 ay5Var = this.L1;
        if (ay5Var != null) {
            ay5Var.setGlowColor(jwb.x0(null, jwb.A5, false));
        }
        View view = this.O1;
        if (view != null) {
            view.setBackgroundColor(jwb.x0(null, jwb.V5, false));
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
        tL_messages_getChatInviteImporters.peer = li7.s1(djc.t0).j1(-this.W1);
        tL_messages_getChatInviteImporters.requested = z2;
        tL_messages_getChatInviteImporters.subscription_expired = z;
        if (arrayList4.isEmpty()) {
            tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
        } else {
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList4.get(arrayList4.size() - 1);
            tL_messages_getChatInviteImporters.offset_user = li7.s1(this.a).q1((TLRPC.User) this.i1.get(Long.valueOf(tL_chatInviteImporter.user_id)));
            tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
        }
        this.G1 = true;
        ConnectionsManager.getInstance(djc.t0).sendRequest(tL_messages_getChatInviteImporters, new RequestDelegate() { // from class: wx5
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final ny5 ny5Var = ny5.this;
                final ArrayList arrayList5 = arrayList4;
                final boolean z7 = z2;
                final boolean z8 = z;
                final boolean z9 = z6;
                final boolean z10 = z4;
                am.f3(new Runnable() { // from class: yx5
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
                        ny5 ny5Var2 = ny5.this;
                        if (tL_error == null) {
                            TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject;
                            ArrayList<TLRPC.TL_chatInviteImporter> arrayList6 = tL_messages_chatInviteImporters.importers;
                            ArrayList arrayList7 = arrayList5;
                            arrayList7.addAll(arrayList6);
                            for (int i3 = 0; i3 < tL_messages_chatInviteImporters.users.size(); i3++) {
                                TLRPC.User user = tL_messages_chatInviteImporters.users.get(i3);
                                ny5Var2.i1.put(Long.valueOf(user.id), user);
                            }
                            boolean z11 = true;
                            if (!z7) {
                                boolean z12 = z8;
                                boolean z13 = z9;
                                if (z12) {
                                    ny5Var2.H1 = z11;
                                    ny5Var2.E0();
                                } else {
                                    ny5Var2.H1 = z11;
                                    ny5Var2.E0();
                                }
                            }
                        }
                        ny5Var2.G1 = false;
                    }
                });
            }
        });
    }
}
