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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ou5 extends ny0 {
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
    public final ju5 M1;
    public final e N1;
    public final eu5 O1;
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
    public pk6 c2;
    public boolean d2;
    public boolean e2;
    public int f2;
    public final cvb k1;
    public final HashMap l1;
    public final nlb m1;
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
    public ou5(final Context context, final cvb cvbVar, final nlb nlbVar, final HashMap hashMap, final e eVar, final long j, boolean z, boolean z2) {
        super(context, false);
        boolean z3;
        byte b = 0;
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        byte b2 = 1;
        this.d2 = true;
        this.e2 = false;
        this.k1 = cvbVar;
        this.l1 = hashMap;
        this.N1 = eVar;
        this.m1 = nlbVar;
        this.Z1 = j;
        this.U1 = z;
        this.a2 = z2;
        int i = eve.U6;
        p0(eve.u0(i, this.K0));
        G(i);
        this.f2 = this.I0;
        this.d0 = -1;
        if (hashMap == null) {
            this.l1 = new HashMap();
        }
        this.b2 = ConnectionsManager.getInstance(this.a).getCurrentTime() - (System.currentTimeMillis() / 1000);
        da2 da2Var = new da2(this, context);
        this.b = da2Var;
        da2Var.setWillNotDraw(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1(), 51);
        layoutParams.topMargin = pm.M(48.0f);
        View view = new View(context);
        this.R1 = view;
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        eu5 eu5Var = new eu5(b, context, this);
        this.O1 = eu5Var;
        eu5Var.z1();
        eu5Var.setTag(14);
        getContext();
        h66 h66Var = new h66(1, false);
        eu5Var.setLayoutManager(h66Var);
        ju5 ju5Var = new ju5(this);
        this.M1 = ju5Var;
        eu5Var.setAdapter(ju5Var);
        eu5Var.setVerticalScrollBarEnabled(false);
        eu5Var.setClipToPadding(false);
        eu5Var.setNestedScrollingEnabled(true);
        eu5Var.setOnScrollListener(new tj1(this, h66Var, (byte) 4));
        eu5Var.setOnItemClickListener(new o79() { // from class: au5
            /* JADX WARN: Removed duplicated region for block: B:35:0x0087  */
            /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
            @Override // o79
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void f(int i2, View view2) {
                HashMap hashMap2;
                inb inbVar;
                inb inbVar2;
                w8d w8dVar;
                TLRPC.ChannelParticipant channelParticipant;
                ou5 ou5Var = ou5.this;
                int i3 = ou5Var.q1;
                cvb cvbVar2 = cvbVar;
                if (i2 == i3 && cvbVar2.admin_id == yhf.h(ou5Var.a).n) {
                    return;
                }
                int i4 = ou5Var.v1;
                boolean z4 = i2 >= i4 && i2 < ou5Var.w1;
                int i5 = ou5Var.y1;
                boolean z5 = i2 >= i5 && i2 < ou5Var.z1;
                int i6 = ou5Var.H1;
                boolean z6 = i2 >= i6 && i2 < ou5Var.I1;
                if ((i2 != ou5Var.q1 && !z4 && !z6) || (hashMap2 = hashMap) == null) {
                    return;
                }
                long j2 = cvbVar2.admin_id;
                if (z4) {
                    inbVar2 = (inb) ou5Var.W1.get(i2 - i4);
                    j2 = inbVar2.user_id;
                } else if (z5) {
                    inbVar2 = (inb) ou5Var.X1.get(i2 - i5);
                    j2 = inbVar2.user_id;
                } else {
                    if (!z6) {
                        inbVar = null;
                        w8dVar = (w8d) hashMap2.get(Long.valueOf(j2));
                        if (w8dVar == null) {
                            rd7.w1(yhf.w0).n4(w8dVar, false, false);
                            if (!z4 || cvbVar2.subscription_pricing == null) {
                                pm.i3(new vt5(ou5Var, w8dVar, eVar, (byte) 1), 100L);
                                ou5Var.dismiss();
                                return;
                            }
                            nlb nlbVar2 = nlbVar;
                            if (nlbVar2 != null && nlbVar2.participants != null) {
                                for (int i7 = 0; i7 < nlbVar2.participants.participants.size(); i7++) {
                                    if (nlbVar2.participants.participants.get(i7).user_id == j2 && (nlbVar2.participants.participants.get(i7) instanceof TLRPC.TL_chatChannelParticipant)) {
                                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) nlbVar2.participants.participants.get(i7)).channelParticipant;
                                        break;
                                    }
                                }
                            }
                            channelParticipant = null;
                            Context context2 = context;
                            long j3 = j;
                            if (channelParticipant != null) {
                                ou5.C0(context2, ou5Var.a, -j3, cvbVar2.subscription_pricing, inbVar, channelParticipant, ou5Var.K0);
                                return;
                            }
                            bf bfVar = new bf(3, null, context2);
                            bfVar.r(120L);
                            rd7.w1(ou5Var.a).M0(rd7.w1(ou5Var.a).O0(Long.valueOf(j3)), w8dVar, new cu5(ou5Var, bfVar, context2, j3, cvbVar2, inbVar, (byte) 0));
                            return;
                        }
                        return;
                    }
                    inbVar2 = (inb) ou5Var.Y1.get(i2 - i6);
                    j2 = inbVar2.user_id;
                }
                inbVar = inbVar2;
                w8dVar = (w8d) hashMap2.get(Long.valueOf(j2));
                if (w8dVar == null) {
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
            textView.setText(md6.M0(2131748791, null));
            this.V1 = false;
            textView.setVisibility(4);
            textView.setAlpha(0.0f);
            z3 = false;
        } else {
            if (cvbVar.expired) {
                textView.setText(md6.M0(2131750798, null));
            } else if (cvbVar.revoked) {
                textView.setText(md6.M0(2131745542, null));
            } else {
                textView.setText(md6.M0(2131748791, null));
            }
            this.V1 = true;
            z3 = true;
        }
        if (!TextUtils.isEmpty(cvbVar.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cvbVar.title);
            lw3.l(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false);
            textView.setText(spannableStringBuilder);
        }
        this.b.addView(eu5Var, f2i.d(-1, -1.0f, 51, 0.0f, !z3 ? 0.0f : 44.0f, 0.0f, 0.0f));
        this.b.addView(textView, f2i.d(-1, z3 ? 50.0f : 44.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        F0();
        A0();
        if (hashMap == null || hashMap.get(Long.valueOf(cvbVar.admin_id)) == null) {
            wne wneVar = new wne();
            wneVar.id.add(rd7.w1(yhf.w0).s1(cvbVar.admin_id));
            ConnectionsManager.getInstance(yhf.w0).sendRequest(wneVar, new df5(this, b2));
        }
        updateColors();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r12v3, types: [android.view.View, vf0] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r1v17, types: [android.view.View, rqe] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.View, android.widget.TextView, x76] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    public static void C0(Context context, int i, long j, jyc jycVar, inb inbVar, TLRPC.ChannelParticipant channelParticipant, ave aveVar) {
        boolean z;
        int i2;
        String str;
        ny0 g = s98.g(1, aveVar, context, false);
        ny0[] ny0VarArr = new ny0[1];
        ?? j2 = s98.j(context, 1);
        j2.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        ?? frameLayout = new FrameLayout(context);
        j2.addView(frameLayout, f2i.t(-1, -2, 7, 0, 0, 0, 10));
        ?? vf0Var = new vf0(context);
        vf0Var.setRoundRadius(pm.M(50.0f));
        md0 md0Var = new md0((ave) null);
        if (j >= 0) {
            z = 0;
            w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
            md0Var.p(b2);
            vf0Var.h(b2, md0Var);
        } else {
            z = 0;
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
            md0Var.o(O0);
            vf0Var.h(O0, md0Var);
        }
        frameLayout.addView(vf0Var, f2i.e(100, 100, 17));
        Drawable drawable = context.getResources().getDrawable(R.drawable.star_small_outline);
        int i3 = eve.b5;
        int u0 = eve.u0(i3, aveVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.star_small_inner);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        fwe.x(imageView, drawable, i3, aveVar, mode);
        frameLayout.addView(imageView, f2i.e(28, 28, 17));
        imageView.setTranslationX(pm.M(34.0f));
        imageView.setTranslationY(pm.M(35.0f));
        imageView.setScaleX(1.1f);
        imageView.setScaleY(1.1f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(drawable2);
        frameLayout.addView(imageView2, f2i.e(28, 28, 17));
        imageView2.setTranslationX(pm.M(34.0f));
        imageView2.setTranslationY(pm.M(35.0f));
        TextView textView = new TextView(context);
        vd4.x(textView, eve.d5, aveVar, 1, 20.0f);
        s98.o(textView, 17, null, 2131744385);
        TextView i4 = dja.i(j2, textView, f2i.t(-1, -2, 17, 20, 0, 20, 4), context);
        i4.setTextSize(1, 14.0f);
        i4.setGravity(17);
        int i5 = eve.v6;
        fwe.X(i4, i5, aveVar);
        int i6 = jycVar.period;
        if (i6 == 2592000) {
            Object[] objArr = new Object[1];
            objArr[z] = Long.valueOf(jycVar.amount);
            i4.setText(oxa.j1(z, md6.a0(null, null, 2131744397, objArr), 0.8f, null));
            i2 = i5;
        } else {
            boolean z2 = z;
            String str2 = i6 == 300 ? "5min" : "min";
            Locale locale = Locale.US;
            i2 = i5;
            Object[] objArr2 = new Object[2];
            objArr2[z2 ? 1 : 0] = Long.valueOf(jycVar.amount);
            objArr2[1] = str2;
            i4.setText(oxa.j1(z2, String.format(locale, "⭐%1$d/%2$s", objArr2), 0.8f, null));
        }
        TextView i7 = dja.i(j2, i4, f2i.t(-1, -2, 17, 20, 0, 20, 4), context);
        i7.setTextSize(1, 14.0f);
        i7.setGravity(17);
        fwe.X(i7, i2, aveVar);
        int i8 = jycVar.period;
        if (i8 == 2592000) {
            i7.setText(md6.a0(null, null, 2131744472, vj0.h().e((int) ((jycVar.amount / 1000.0d) * rd7.w1(i).r4.K3.i), "USD")));
        } else {
            i7.setText(String.format(Locale.US, "appx. %1$s per %2$s", vj0.h().e((int) (rd7.w1(i).r4.K3.i * (jycVar.amount / 1000.0d)), "USD"), i8 == 300 ? "5min" : "min"));
        }
        j2.addView(i7, f2i.t(-1, -2, 17, 20, 0, 20, 4));
        ?? rqeVar = new rqe(context, aveVar);
        ?? x76Var = new x76(context, aveVar);
        x76Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        x76Var.setEllipsize(TextUtils.TruncateAt.END);
        int i9 = eve.Rc;
        fwe.X(x76Var, i9, aveVar);
        fwe.G(x76Var, i9, aveVar);
        x76Var.setTextSize(1, 14.0f);
        x76Var.setSingleLine(true);
        x76Var.setDisablePaddingsOffsetY(true);
        zd0 zd0Var = new zd0(24.0f, i, x76Var);
        w8d b22 = rd7.w1(i).b2(Long.valueOf(inbVar.user_id));
        boolean z3 = b22 == null;
        String r = hif.r(b22);
        zd0Var.e(b22);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) r));
        spannableStringBuilder.setSpan(zd0Var, 0, 1, 33);
        spannableStringBuilder.setSpan(new fu5(ny0VarArr, inbVar), 3, spannableStringBuilder.length(), 33);
        x76Var.setText(spannableStringBuilder);
        if (z3) {
            str = null;
        } else {
            str = null;
            rqeVar.m(x76Var, md6.M0(2131744473, null));
        }
        rqeVar.g(md6.M0(2131744468, str), md6.a0(null, null, 2131742030, md6.D0().r0().format(new Date(inbVar.date * 1000)), md6.D0().o0().format(new Date(inbVar.date * 1000))), null, null);
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (channelParticipant != null) {
            rqeVar.g(md6.M0(channelParticipant.subscription_until_date > currentTime ? 2131744469 : 2131744471, null), md6.a0(null, null, 2131742030, md6.D0().r0().format(new Date(channelParticipant.subscription_until_date * 1000)), md6.D0().o0().format(new Date(channelParticipant.subscription_until_date * 1000))), null, null);
        }
        j2.addView(rqeVar, f2i.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
        x76 x76Var2 = new x76(context, aveVar);
        fwe.X(x76Var2, eve.t6, aveVar);
        fwe.G(x76Var2, i9, aveVar);
        x76Var2.setTextSize(1, 14.0f);
        x76Var2.setText(pm.S2(md6.M0(2131744335, null), -1, 0, new wg1(context, (byte) 4), null));
        x76Var2.setGravity(17);
        j2.addView(x76Var2, f2i.k(14.0f, 15.0f, 14.0f, 15.0f, -1, -2));
        e61 e61Var = new e61(aveVar, context, true);
        e61Var.i(md6.M0(2131747363, null), false, true);
        j2.addView(e61Var, f2i.o(-1, 48));
        e61Var.setOnClickListener(new i5(ny0VarArr, (byte) 2));
        g.Q = j2;
        ny0VarArr[0] = g;
        g.U0 = false;
        g.D();
        ny0VarArr[0].show();
    }

    public static void D0(View view) {
        if (view instanceof bh5) {
            ((bh5) view).getTextView().setTextColor(eve.v0(null, eve.F6, false));
            return;
        }
        if (view instanceof s66) {
            ((s66) view).h();
        } else if (view instanceof mse) {
            fwe.X(((mse) view).getTextView(), eve.v6, null);
        } else if (view instanceof vhf) {
            ((vhf) view).i(0);
        }
    }

    public final void A0() {
        final boolean z;
        final boolean z2;
        if (this.J1) {
            return;
        }
        cvb cvbVar = this.k1;
        int i = cvbVar.usage;
        ArrayList arrayList = this.W1;
        boolean z3 = i > arrayList.size();
        int i2 = cvbVar.subscription_expired;
        ArrayList arrayList2 = this.X1;
        final boolean z4 = i2 > arrayList2.size();
        boolean z5 = cvbVar.request_needed;
        ArrayList arrayList3 = this.Y1;
        final boolean z6 = z5 && cvbVar.requested > arrayList3.size();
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
        u9e u9eVar = new u9e();
        u9eVar.link = cvbVar.link;
        u9eVar.peer = rd7.w1(yhf.w0).n1(-this.Z1);
        u9eVar.requested = z2;
        u9eVar.subscription_expired = z;
        if (arrayList4.isEmpty()) {
            u9eVar.offset_user = new i6c();
        } else {
            inb inbVar = (inb) arrayList4.get(arrayList4.size() - 1);
            u9eVar.offset_user = rd7.w1(this.a).u1((w8d) this.l1.get(Long.valueOf(inbVar.user_id)));
            u9eVar.offset_date = inbVar.date;
        }
        this.J1 = true;
        ConnectionsManager.getInstance(yhf.w0).sendRequest(u9eVar, new RequestDelegate() { // from class: bu5
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final bvb bvbVar) {
                final ou5 ou5Var = ou5.this;
                final ArrayList arrayList5 = arrayList4;
                final boolean z7 = z2;
                final boolean z8 = z;
                final boolean z9 = z6;
                final boolean z10 = z4;
                pm.h3(new Runnable() { // from class: du5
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
                        ou5 ou5Var2 = ou5.this;
                        if (bvbVar == null) {
                            vld vldVar = (vld) tLObject;
                            ArrayList<inb> arrayList6 = vldVar.importers;
                            ArrayList arrayList7 = arrayList5;
                            arrayList7.addAll(arrayList6);
                            for (int i3 = 0; i3 < vldVar.users.size(); i3++) {
                                w8d w8dVar = vldVar.users.get(i3);
                                ou5Var2.l1.put(Long.valueOf(w8dVar.id), w8dVar);
                            }
                            boolean z11 = true;
                            if (!z7) {
                                boolean z12 = z8;
                                boolean z13 = z9;
                                if (z12) {
                                    ou5Var2.K1 = z11;
                                    ou5Var2.F0();
                                } else {
                                    ou5Var2.K1 = z11;
                                    ou5Var2.F0();
                                }
                            }
                        }
                        ou5Var2.J1 = false;
                    }
                });
            }
        });
    }

    public final void B0(boolean z) {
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
        this.Q1.addListener(new ph4(this, z, (byte) 7));
        this.Q1.start();
    }

    public final void E0() {
        eu5 eu5Var = this.O1;
        int childCount = eu5Var.getChildCount();
        View view = this.R1;
        TextView textView = this.P1;
        if (childCount <= 0) {
            int paddingTop = eu5Var.getPaddingTop();
            this.S1 = paddingTop;
            eu5Var.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.S1);
            view.setTranslationY(this.S1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = eu5Var.getChildAt(0);
        k79 k79Var = (k79) eu5Var.J(childAt);
        int top = childAt.getTop();
        if (top < 0 || k79Var == null || k79Var.b() != 0) {
            B0(true);
        } else {
            B0(false);
            i = top;
        }
        if (this.S1 != i) {
            this.S1 = i;
            eu5Var.setTopGlowOffset(i);
            if (textView != null) {
                textView.setTranslationY(this.S1);
            }
            view.setTranslationY(this.S1);
            this.b.invalidate();
        }
    }

    public final void F0() {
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
        cvb cvbVar = this.k1;
        if (cvbVar.subscription_pricing != null) {
            int i2 = i + 1;
            this.n1 = i;
            i += 2;
            this.L1 = i;
            this.o1 = i2;
        }
        this.p1 = i;
        this.L1 = i + 2;
        this.q1 = i + 1;
        int i3 = cvbVar.usage;
        ArrayList arrayList = this.W1;
        int size = arrayList.size();
        ArrayList arrayList2 = this.Y1;
        ArrayList arrayList3 = this.X1;
        boolean z3 = i3 > size || cvbVar.subscription_expired > arrayList3.size() || (cvbVar.request_needed && cvbVar.requested > arrayList2.size());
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

    @Override // ny0
    public final void m0() {
        int i;
        super.m0();
        try {
            int u0 = eve.u0(eve.U6, this.K0);
            if (this.t0 != null) {
                p0(u0);
            }
            if (this.H0 < 0 && (i = this.I0) == this.f2 && u0 != i) {
                this.I0 = u0;
                this.f2 = u0;
                u0(u0);
            }
            z0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        this.e2 = false;
    }

    public final void updateColors() {
        TextView textView = this.P1;
        if (textView != null) {
            textView.setTextColor(eve.v0(null, eve.d5, false));
            textView.setLinkTextColor(eve.v0(null, eve.e5, false));
            textView.setHighlightColor(eve.v0(null, eve.f5, false));
            if (!this.V1) {
                textView.setBackgroundColor(eve.v0(null, eve.X5, false));
            }
        }
        int v0 = eve.v0(null, eve.u5, false);
        eu5 eu5Var = this.O1;
        eu5Var.setGlowColor(v0);
        this.R1.setBackgroundColor(eve.v0(null, eve.P5, false));
        p0(eve.v0(null, eve.U6, false));
        int hiddenChildCount = eu5Var.getHiddenChildCount();
        for (int i = 0; i < eu5Var.getChildCount(); i++) {
            D0(eu5Var.getChildAt(i));
        }
        for (int i2 = 0; i2 < hiddenChildCount; i2++) {
            D0(eu5Var.Z(i2));
        }
        int cachedChildCount = eu5Var.getCachedChildCount();
        for (int i3 = 0; i3 < cachedChildCount; i3++) {
            D0(eu5Var.S(i3));
        }
        int attachedScrapChildCount = eu5Var.getAttachedScrapChildCount();
        for (int i4 = 0; i4 < attachedScrapChildCount; i4++) {
            D0(eu5Var.R(i4));
        }
        this.b.invalidate();
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        TextView textView = this.P1;
        if (textView != null) {
            try {
                textView.setTextColor(eve.v0(null, eve.d5, false));
                textView.setLinkTextColor(eve.v0(null, eve.e5, false));
                textView.setHighlightColor(eve.v0(null, eve.f5, false));
                if (!this.V1) {
                    textView.setBackgroundColor(eve.v0(null, eve.X5, false));
                }
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        eu5 eu5Var = this.O1;
        if (eu5Var != null) {
            eu5Var.setGlowColor(eve.v0(null, eve.u5, false));
        }
        View view = this.R1;
        if (view != null) {
            view.setBackgroundColor(eve.v0(null, eve.P5, false));
        }
    }
}
