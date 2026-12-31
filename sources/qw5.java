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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qw5 extends sy0 {
    public static final /* synthetic */ int g2 = 0;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public int H1;
    public int I1;
    public boolean J1;
    public boolean K1;
    public int L1;
    public final lw5 M1;
    public final e N1;
    public final gw5 O1;
    public final TextView P1;
    public AnimatorSet Q1;
    public final View R1;
    public int S1;
    public boolean T1;
    public final boolean U1;
    public final boolean V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final long Z1;
    public final boolean a2;
    public final long b2;
    public jt2 c2;
    public boolean d2;
    public boolean e2;
    public int f2;
    public final kxb k1;
    public final HashMap l1;
    public final lqb m1;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw5(final Context context, final kxb kxbVar, final lqb lqbVar, final HashMap hashMap, final e eVar, final long j, boolean z, boolean z2) {
        super(context, false);
        boolean z3;
        byte b = 0;
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        byte b2 = 1;
        this.d2 = true;
        this.e2 = false;
        this.k1 = kxbVar;
        this.l1 = hashMap;
        this.N1 = eVar;
        this.m1 = lqbVar;
        this.Z1 = j;
        this.U1 = z;
        this.a2 = z2;
        int i = ave.U6;
        o0(ave.u0(i, this.K0));
        F(i);
        this.f2 = this.I0;
        this.d0 = -1;
        if (hashMap == null) {
            this.l1 = new HashMap();
        }
        this.b2 = ConnectionsManager.getInstance(this.a).getCurrentTime() - (System.currentTimeMillis() / 1000);
        ya2 ya2Var = new ya2(this, context);
        this.b = ya2Var;
        ya2Var.setWillNotDraw(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1(), 51);
        layoutParams.topMargin = pm.M(48.0f);
        View view = new View(context);
        this.R1 = view;
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        gw5 gw5Var = new gw5(b, context, this);
        this.O1 = gw5Var;
        gw5Var.z1();
        gw5Var.setTag(14);
        getContext();
        l86 l86Var = new l86(1, false);
        gw5Var.setLayoutManager(l86Var);
        lw5 lw5Var = new lw5(this);
        this.M1 = lw5Var;
        gw5Var.setAdapter(lw5Var);
        gw5Var.setVerticalScrollBarEnabled(false);
        gw5Var.setClipToPadding(false);
        gw5Var.setNestedScrollingEnabled(true);
        gw5Var.setOnScrollListener(new ak1(this, l86Var, (byte) 4));
        gw5Var.setOnItemClickListener(new fb9() { // from class: cw5
            /* JADX WARN: Removed duplicated region for block: B:35:0x0087  */
            /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
            @Override // fb9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void f(int i2, View view2) {
                HashMap hashMap2;
                csb csbVar;
                csb csbVar2;
                s8d s8dVar;
                TLRPC.ChannelParticipant channelParticipant;
                qw5 qw5Var = qw5.this;
                int i3 = qw5Var.q1;
                kxb kxbVar2 = kxbVar;
                if (i2 == i3 && kxbVar2.admin_id == zhf.h(qw5Var.a).n) {
                    return;
                }
                int i4 = qw5Var.v1;
                boolean z4 = i2 >= i4 && i2 < qw5Var.w1;
                int i5 = qw5Var.y1;
                boolean z5 = i2 >= i5 && i2 < qw5Var.z1;
                int i6 = qw5Var.H1;
                boolean z6 = i2 >= i6 && i2 < qw5Var.I1;
                if ((i2 != qw5Var.q1 && !z4 && !z6) || (hashMap2 = hashMap) == null) {
                    return;
                }
                long j2 = kxbVar2.admin_id;
                if (z4) {
                    csbVar2 = (csb) qw5Var.W1.get(i2 - i4);
                    j2 = csbVar2.user_id;
                } else if (z5) {
                    csbVar2 = (csb) qw5Var.X1.get(i2 - i5);
                    j2 = csbVar2.user_id;
                } else {
                    if (!z6) {
                        csbVar = null;
                        s8dVar = (s8d) hashMap2.get(Long.valueOf(j2));
                        if (s8dVar == null) {
                            gg7.w1(zhf.w0).n4(s8dVar, false, false);
                            if (!z4 || kxbVar2.subscription_pricing == null) {
                                pm.i3(new vv5(qw5Var, s8dVar, eVar, (byte) 1), 100L);
                                qw5Var.dismiss();
                                return;
                            }
                            lqb lqbVar2 = lqbVar;
                            if (lqbVar2 != null && lqbVar2.participants != null) {
                                for (int i7 = 0; i7 < lqbVar2.participants.participants.size(); i7++) {
                                    if (lqbVar2.participants.participants.get(i7).user_id == j2 && (lqbVar2.participants.participants.get(i7) instanceof TLRPC.TL_chatChannelParticipant)) {
                                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) lqbVar2.participants.participants.get(i7)).channelParticipant;
                                        break;
                                    }
                                }
                            }
                            channelParticipant = null;
                            Context context2 = context;
                            long j3 = j;
                            if (channelParticipant != null) {
                                qw5.B0(context2, qw5Var.a, -j3, kxbVar2.subscription_pricing, csbVar, channelParticipant, qw5Var.K0);
                                return;
                            }
                            bf bfVar = new bf(3, null, context2);
                            bfVar.r(120L);
                            gg7.w1(qw5Var.a).M0(gg7.w1(qw5Var.a).O0(Long.valueOf(j3)), s8dVar, new ew5(qw5Var, bfVar, context2, j3, kxbVar2, csbVar, (byte) 0));
                            return;
                        }
                        return;
                    }
                    csbVar2 = (csb) qw5Var.Y1.get(i2 - i6);
                    j2 = csbVar2.user_id;
                }
                csbVar = csbVar2;
                s8dVar = (s8d) hashMap2.get(Long.valueOf(j2));
                if (s8dVar == null) {
                }
            }
        });
        TextView textView = new TextView(context);
        this.P1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setTextSize(1, 20.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(pm.M(23.0f), 0, pm.M(23.0f), 0);
        textView.setGravity(16);
        textView.setTypeface(pm.o());
        if (z) {
            textView.setText(rf6.M0(2131748791, null));
            this.V1 = false;
            textView.setVisibility(4);
            textView.setAlpha(0.0f);
            z3 = false;
        } else {
            if (kxbVar.expired) {
                textView.setText(rf6.M0(2131750798, null));
            } else if (kxbVar.revoked) {
                textView.setText(rf6.M0(2131745542, null));
            } else {
                textView.setText(rf6.M0(2131748791, null));
            }
            this.V1 = true;
            z3 = true;
        }
        if (!TextUtils.isEmpty(kxbVar.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kxbVar.title);
            wx3.l(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false);
            textView.setText(spannableStringBuilder);
        }
        this.b.addView(gw5Var, g2i.d(-1, -1.0f, 51, 0.0f, !z3 ? 0.0f : 44.0f, 0.0f, 0.0f));
        this.b.addView(textView, g2i.d(-1, z3 ? 50.0f : 44.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        E0();
        z0();
        if (hashMap == null || hashMap.get(Long.valueOf(kxbVar.admin_id)) == null) {
            one oneVar = new one();
            oneVar.id.add(gg7.w1(zhf.w0).s1(kxbVar.admin_id));
            ConnectionsManager.getInstance(zhf.w0).sendRequest(oneVar, new zg5(this, b2));
        }
        updateColors();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r12v3, types: [android.view.View, wf0] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r1v17, types: [android.view.View, mqe] */
    /* JADX WARN: Type inference failed for: r2v13, types: [aa6, android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    public static void B0(Context context, int i, long j, gyc gycVar, csb csbVar, TLRPC.ChannelParticipant channelParticipant, wue wueVar) {
        boolean z;
        int i2;
        String str;
        sy0 g = dd8.g(1, wueVar, context, false);
        sy0[] sy0VarArr = new sy0[1];
        ?? j2 = dd8.j(context, 1);
        j2.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        ?? frameLayout = new FrameLayout(context);
        j2.addView(frameLayout, g2i.t(-1, -2, 7, 0, 0, 0, 10));
        ?? wf0Var = new wf0(context);
        wf0Var.setRoundRadius(pm.M(50.0f));
        nd0 nd0Var = new nd0((wue) null);
        if (j >= 0) {
            z = 0;
            s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
            nd0Var.p(b2);
            wf0Var.g(b2, nd0Var);
        } else {
            z = 0;
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
            nd0Var.o(O0);
            wf0Var.g(O0, nd0Var);
        }
        frameLayout.addView(wf0Var, g2i.e(100, 100, 17));
        Drawable drawable = context.getResources().getDrawable(R.drawable.star_small_outline);
        int i3 = ave.b5;
        int u0 = ave.u0(i3, wueVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.star_small_inner);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        bwe.x(imageView, drawable, i3, wueVar, mode);
        frameLayout.addView(imageView, g2i.e(28, 28, 17));
        imageView.setTranslationX(pm.M(34.0f));
        imageView.setTranslationY(pm.M(35.0f));
        imageView.setScaleX(1.1f);
        imageView.setScaleY(1.1f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(drawable2);
        frameLayout.addView(imageView2, g2i.e(28, 28, 17));
        imageView2.setTranslationX(pm.M(34.0f));
        imageView2.setTranslationY(pm.M(35.0f));
        TextView textView = new TextView(context);
        of4.x(textView, ave.d5, wueVar, 1, 20.0f);
        dd8.o(textView, 17, null, 2131744389);
        TextView l = dd8.l(j2, textView, g2i.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        int i4 = ave.v6;
        bwe.X(l, i4, wueVar);
        int i5 = gycVar.period;
        if (i5 == 2592000) {
            Object[] objArr = new Object[1];
            objArr[z] = Long.valueOf(gycVar.amount);
            l.setText(n2b.j1(z, rf6.a0(null, null, 2131744401, objArr), 0.8f, null));
            i2 = i4;
        } else {
            boolean z2 = z;
            String str2 = i5 == 300 ? "5min" : "min";
            Locale locale = Locale.US;
            i2 = i4;
            Object[] objArr2 = new Object[2];
            objArr2[z2 ? 1 : 0] = Long.valueOf(gycVar.amount);
            objArr2[1] = str2;
            l.setText(n2b.j1(z2, String.format(locale, "⭐%1$d/%2$s", objArr2), 0.8f, null));
        }
        TextView l2 = dd8.l(j2, l, g2i.t(-1, -2, 17, 20, 0, 20, 4), context);
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        bwe.X(l2, i2, wueVar);
        int i6 = gycVar.period;
        if (i6 == 2592000) {
            l2.setText(rf6.a0(null, null, 2131744476, wj0.h().e((int) ((gycVar.amount / 1000.0d) * gg7.w1(i).r4.K3.i), "USD")));
        } else {
            l2.setText(String.format(Locale.US, "appx. %1$s per %2$s", wj0.h().e((int) (gg7.w1(i).r4.K3.i * (gycVar.amount / 1000.0d)), "USD"), i6 == 300 ? "5min" : "min"));
        }
        j2.addView(l2, g2i.t(-1, -2, 17, 20, 0, 20, 4));
        ?? mqeVar = new mqe(context, wueVar);
        ?? aa6Var = new aa6(context, wueVar);
        aa6Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        aa6Var.setEllipsize(TextUtils.TruncateAt.END);
        int i7 = ave.Rc;
        bwe.X(aa6Var, i7, wueVar);
        bwe.G(aa6Var, i7, wueVar);
        aa6Var.setTextSize(1, 14.0f);
        aa6Var.setSingleLine(true);
        aa6Var.setDisablePaddingsOffsetY(true);
        ae0 ae0Var = new ae0(24.0f, i, aa6Var);
        s8d b22 = gg7.w1(i).b2(Long.valueOf(csbVar.user_id));
        boolean z3 = b22 == null;
        String r = iif.r(b22);
        ae0Var.e(b22);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) r));
        spannableStringBuilder.setSpan(ae0Var, 0, 1, 33);
        spannableStringBuilder.setSpan(new hw5(sy0VarArr, csbVar), 3, spannableStringBuilder.length(), 33);
        aa6Var.setText(spannableStringBuilder);
        if (z3) {
            str = null;
        } else {
            str = null;
            mqeVar.m(aa6Var, rf6.M0(2131744477, null));
        }
        mqeVar.g(rf6.M0(2131744472, str), rf6.a0(null, null, 2131742092, rf6.D0().r0().format(new Date(csbVar.date * 1000)), rf6.D0().o0().format(new Date(csbVar.date * 1000))), null, null);
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (channelParticipant != null) {
            mqeVar.g(rf6.M0(channelParticipant.subscription_until_date > currentTime ? 2131744473 : 2131744475, null), rf6.a0(null, null, 2131742092, rf6.D0().r0().format(new Date(channelParticipant.subscription_until_date * 1000)), rf6.D0().o0().format(new Date(channelParticipant.subscription_until_date * 1000))), null, null);
        }
        j2.addView(mqeVar, g2i.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
        aa6 aa6Var2 = new aa6(context, wueVar);
        bwe.X(aa6Var2, ave.t6, wueVar);
        bwe.G(aa6Var2, i7, wueVar);
        aa6Var2.setTextSize(1, 14.0f);
        aa6Var2.setText(pm.S2(rf6.M0(2131744344, null), -1, 0, new ch1(context, (byte) 4), null));
        aa6Var2.setGravity(17);
        j2.addView(aa6Var2, g2i.k(14.0f, 15.0f, 14.0f, 15.0f, -1, -2));
        k61 k61Var = new k61(wueVar, context, true);
        k61Var.i(rf6.M0(2131747363, null), false, true);
        j2.addView(k61Var, g2i.o(-1, 48));
        k61Var.setOnClickListener(new i5(sy0VarArr, (byte) 2));
        g.Q = j2;
        sy0VarArr[0] = g;
        g.U0 = false;
        g.D();
        sy0VarArr[0].show();
    }

    public static void C0(View view) {
        if (view instanceof xi5) {
            ((xi5) view).getTextView().setTextColor(ave.v0(null, ave.F6, false));
            return;
        }
        if (view instanceof w86) {
            ((w86) view).h();
        } else if (view instanceof hse) {
            bwe.X(((hse) view).getTextView(), ave.v6, null);
        } else if (view instanceof whf) {
            ((whf) view).i(0);
        }
    }

    public final void A0(boolean z) {
        Integer num;
        View view = this.R1;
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
        TextView textView = this.P1;
        if (z) {
            view.setVisibility(0);
            textView.setVisibility(0);
        }
        AnimatorSet animatorSet = this.Q1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.Q1 = animatorSet2;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z ? 1.0f : 0.0f));
        if (!this.V1) {
            this.Q1.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, z ? 1.0f : 0.0f));
        }
        this.Q1.setDuration(150L);
        this.Q1.addListener(new ij4(this, z, (byte) 7));
        this.Q1.start();
    }

    public final void D0() {
        gw5 gw5Var = this.O1;
        int childCount = gw5Var.getChildCount();
        View view = this.R1;
        TextView textView = this.P1;
        if (childCount <= 0) {
            int paddingTop = gw5Var.getPaddingTop();
            this.S1 = paddingTop;
            gw5Var.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.S1);
            view.setTranslationY(this.S1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = gw5Var.getChildAt(0);
        bb9 bb9Var = (bb9) gw5Var.J(childAt);
        int top = childAt.getTop();
        if (top < 0 || bb9Var == null || bb9Var.b() != 0) {
            A0(true);
        } else {
            A0(false);
            i = top;
        }
        if (this.S1 != i) {
            this.S1 = i;
            gw5Var.setTopGlowOffset(i);
            if (textView != null) {
                textView.setTranslationY(this.S1);
            }
            view.setTranslationY(this.S1);
            this.b.invalidate();
        }
    }

    public final void E0() {
        int i;
        boolean z = false;
        this.L1 = 0;
        this.r1 = -1;
        this.s1 = -1;
        this.t1 = -1;
        this.u1 = -1;
        this.v1 = -1;
        this.w1 = -1;
        this.D1 = -1;
        this.E1 = -1;
        this.A1 = -1;
        this.B1 = -1;
        this.F1 = -1;
        this.G1 = -1;
        this.H1 = -1;
        this.I1 = -1;
        this.C1 = -1;
        this.n1 = -1;
        this.o1 = -1;
        this.x1 = -1;
        this.y1 = -1;
        this.z1 = -1;
        boolean z2 = true;
        if (this.U1) {
            i = 0;
        } else {
            this.A1 = 0;
            this.L1 = 2;
            this.B1 = 1;
            i = 2;
        }
        kxb kxbVar = this.k1;
        if (kxbVar.subscription_pricing != null) {
            int i2 = i + 1;
            this.n1 = i;
            i += 2;
            this.L1 = i;
            this.o1 = i2;
        }
        this.p1 = i;
        this.L1 = i + 2;
        this.q1 = i + 1;
        int i3 = kxbVar.usage;
        ArrayList arrayList = this.W1;
        int size = arrayList.size();
        ArrayList arrayList2 = this.Y1;
        ArrayList arrayList3 = this.X1;
        boolean z3 = i3 > size || kxbVar.subscription_expired > arrayList3.size() || (kxbVar.request_needed && kxbVar.requested > arrayList2.size());
        if (!arrayList.isEmpty()) {
            int i4 = this.L1;
            int i5 = i4 + 1;
            this.L1 = i5;
            this.u1 = i4;
            this.v1 = i5;
            int size2 = arrayList.size() + i5;
            this.L1 = size2;
            this.w1 = size2;
            z = true;
        }
        if (!arrayList3.isEmpty()) {
            int i6 = this.L1;
            int i7 = i6 + 1;
            this.L1 = i7;
            this.x1 = i6;
            this.y1 = i7;
            int size3 = arrayList3.size() + i7;
            this.L1 = size3;
            this.z1 = size3;
            z = true;
        }
        if (arrayList2.isEmpty()) {
            z2 = z;
        } else {
            int i8 = this.L1;
            int i9 = i8 + 1;
            this.L1 = i9;
            this.G1 = i8;
            this.H1 = i9;
            int size4 = arrayList2.size() + i9;
            this.L1 = size4;
            this.I1 = size4;
        }
        if (z3 && !z2) {
            int i10 = this.L1;
            this.r1 = i10;
            this.C1 = i10 + 1;
            this.L1 = i10 + 3;
            this.D1 = i10 + 2;
        }
        this.M1.f();
    }

    @Override // sy0
    public final void l0() {
        int i;
        super.l0();
        try {
            int u0 = ave.u0(ave.U6, this.K0);
            if (this.t0 != null) {
                o0(u0);
            }
            if (this.H0 < 0 && (i = this.I0) == this.f2 && u0 != i) {
                this.I0 = u0;
                this.f2 = u0;
                t0(u0);
            }
            y0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // sy0, android.app.Dialog
    public final void show() {
        super.show();
        this.e2 = false;
    }

    public final void updateColors() {
        TextView textView = this.P1;
        if (textView != null) {
            textView.setTextColor(ave.v0(null, ave.d5, false));
            textView.setLinkTextColor(ave.v0(null, ave.e5, false));
            textView.setHighlightColor(ave.v0(null, ave.f5, false));
            if (!this.V1) {
                textView.setBackgroundColor(ave.v0(null, ave.X5, false));
            }
        }
        int v0 = ave.v0(null, ave.u5, false);
        gw5 gw5Var = this.O1;
        gw5Var.setGlowColor(v0);
        this.R1.setBackgroundColor(ave.v0(null, ave.P5, false));
        o0(ave.v0(null, ave.U6, false));
        int hiddenChildCount = gw5Var.getHiddenChildCount();
        for (int i = 0; i < gw5Var.getChildCount(); i++) {
            C0(gw5Var.getChildAt(i));
        }
        for (int i2 = 0; i2 < hiddenChildCount; i2++) {
            C0(gw5Var.Z(i2));
        }
        int cachedChildCount = gw5Var.getCachedChildCount();
        for (int i3 = 0; i3 < cachedChildCount; i3++) {
            C0(gw5Var.S(i3));
        }
        int attachedScrapChildCount = gw5Var.getAttachedScrapChildCount();
        for (int i4 = 0; i4 < attachedScrapChildCount; i4++) {
            C0(gw5Var.R(i4));
        }
        this.b.invalidate();
    }

    public final void y0() {
        TextView textView = this.P1;
        if (textView != null) {
            try {
                textView.setTextColor(ave.v0(null, ave.d5, false));
                textView.setLinkTextColor(ave.v0(null, ave.e5, false));
                textView.setHighlightColor(ave.v0(null, ave.f5, false));
                if (!this.V1) {
                    textView.setBackgroundColor(ave.v0(null, ave.X5, false));
                }
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        gw5 gw5Var = this.O1;
        if (gw5Var != null) {
            gw5Var.setGlowColor(ave.v0(null, ave.u5, false));
        }
        View view = this.R1;
        if (view != null) {
            view.setBackgroundColor(ave.v0(null, ave.P5, false));
        }
    }

    @Override // sy0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        final boolean z;
        final boolean z2;
        if (this.J1) {
            return;
        }
        kxb kxbVar = this.k1;
        int i = kxbVar.usage;
        ArrayList arrayList = this.W1;
        boolean z3 = i > arrayList.size();
        int i2 = kxbVar.subscription_expired;
        ArrayList arrayList2 = this.X1;
        final boolean z4 = i2 > arrayList2.size();
        boolean z5 = kxbVar.request_needed;
        ArrayList arrayList3 = this.Y1;
        final boolean z6 = z5 && kxbVar.requested > arrayList3.size();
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
        p9e p9eVar = new p9e();
        p9eVar.link = kxbVar.link;
        p9eVar.peer = gg7.w1(zhf.w0).n1(-this.Z1);
        p9eVar.requested = z2;
        p9eVar.subscription_expired = z;
        if (arrayList4.isEmpty()) {
            p9eVar.offset_user = new y7c();
        } else {
            csb csbVar = (csb) arrayList4.get(arrayList4.size() - 1);
            p9eVar.offset_user = gg7.w1(this.a).u1((s8d) this.l1.get(Long.valueOf(csbVar.user_id)));
            p9eVar.offset_date = csbVar.date;
        }
        this.J1 = true;
        ConnectionsManager.getInstance(zhf.w0).sendRequest(p9eVar, new RequestDelegate() { // from class: dw5
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final jxb jxbVar) {
                final qw5 qw5Var = qw5.this;
                final ArrayList arrayList5 = arrayList4;
                final boolean z7 = z2;
                final boolean z8 = z;
                final boolean z9 = z6;
                final boolean z10 = z4;
                pm.h3(new Runnable() { // from class: fw5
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
                        qw5 qw5Var2 = qw5.this;
                        if (jxbVar == null) {
                            rld rldVar = (rld) tLObject;
                            ArrayList<csb> arrayList6 = rldVar.importers;
                            ArrayList arrayList7 = arrayList5;
                            arrayList7.addAll(arrayList6);
                            for (int i3 = 0; i3 < rldVar.users.size(); i3++) {
                                s8d s8dVar = rldVar.users.get(i3);
                                qw5Var2.l1.put(Long.valueOf(s8dVar.id), s8dVar);
                            }
                            boolean z11 = true;
                            if (!z7) {
                                boolean z12 = z8;
                                boolean z13 = z9;
                                if (z12) {
                                    qw5Var2.K1 = z11;
                                    qw5Var2.E0();
                                } else {
                                    qw5Var2.K1 = z11;
                                    qw5Var2.E0();
                                }
                            }
                        }
                        qw5Var2.J1 = false;
                    }
                });
            }
        });
    }
}
