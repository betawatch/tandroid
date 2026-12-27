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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class s56 extends d01 {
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
    public final n56 M1;
    public final e N1;
    public final f56 O1;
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
    public ki1 c2;
    public boolean d2;
    public boolean e2;
    public int f2;
    public final TLRPC.TL_chatInviteExported k1;
    public final HashMap l1;
    public final TLRPC.ChatFull m1;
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

    public s56(final Context context, final TLRPC.TL_chatInviteExported tL_chatInviteExported, final TLRPC.ChatFull chatFull, final HashMap hashMap, final e eVar, final long j, boolean z, boolean z2) {
        super(context, false);
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        boolean z3 = true;
        this.d2 = true;
        this.e2 = false;
        this.k1 = tL_chatInviteExported;
        this.l1 = hashMap;
        this.N1 = eVar;
        this.m1 = chatFull;
        this.Z1 = j;
        this.U1 = z;
        this.a2 = z2;
        int i = ord.U6;
        p0(ord.u0(i, this.K0));
        G(i);
        this.f2 = this.I0;
        this.d0 = -1;
        if (hashMap == null) {
            this.l1 = new HashMap();
        }
        this.b2 = ConnectionsManager.getInstance(this.a).getCurrentTime() - (System.currentTimeMillis() / 1000);
        e56 e56Var = new e56(this, context);
        this.b = e56Var;
        e56Var.setWillNotDraw(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, an.i1(), 51);
        layoutParams.topMargin = an.M(48.0f);
        View view = new View(context);
        this.R1 = view;
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        f56 f56Var = new f56(this, context);
        this.O1 = f56Var;
        f56Var.z1();
        f56Var.setTag(14);
        getContext();
        xh6 xh6Var = new xh6(1, false);
        f56Var.setLayoutManager(xh6Var);
        n56 n56Var = new n56(this);
        this.M1 = n56Var;
        f56Var.setAdapter(n56Var);
        f56Var.setVerticalScrollBarEnabled(false);
        f56Var.setClipToPadding(false);
        f56Var.setNestedScrollingEnabled(true);
        f56Var.setOnScrollListener(new g56(this, xh6Var));
        f56Var.setOnItemClickListener(new co9() { // from class: z46
            /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
            /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
            @Override // co9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void e(int i2, View view2) {
                HashMap hashMap2;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter2;
                TLRPC.User user;
                TLRPC.ChannelParticipant channelParticipant;
                s56 s56Var = s56.this;
                int i3 = s56Var.q1;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                if (i2 == i3 && tL_chatInviteExported2.admin_id == mfe.h(s56Var.a).n) {
                    return;
                }
                int i4 = s56Var.v1;
                boolean z4 = i2 >= i4 && i2 < s56Var.w1;
                int i5 = s56Var.y1;
                boolean z5 = i2 >= i5 && i2 < s56Var.z1;
                int i6 = s56Var.H1;
                boolean z6 = i2 >= i6 && i2 < s56Var.I1;
                if ((i2 != s56Var.q1 && !z4 && !z6) || (hashMap2 = hashMap) == null) {
                    return;
                }
                long j2 = tL_chatInviteExported2.admin_id;
                if (z4) {
                    tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) s56Var.W1.get(i2 - i4);
                    j2 = tL_chatInviteImporter2.user_id;
                } else if (z5) {
                    tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) s56Var.X1.get(i2 - i5);
                    j2 = tL_chatInviteImporter2.user_id;
                } else {
                    if (!z6) {
                        tL_chatInviteImporter = null;
                        user = (TLRPC.User) hashMap2.get(Long.valueOf(j2));
                        if (user == null) {
                            kq7.w1(mfe.w0).p4(user, false, false);
                            if (!z4 || tL_chatInviteExported2.subscription_pricing == null) {
                                an.i3(new c56(s56Var, user, eVar, (byte) 0), 100L);
                                s56Var.dismiss();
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
                                s56.C0(context2, s56Var.a, -j3, tL_chatInviteExported2.subscription_pricing, tL_chatInviteImporter, channelParticipant, s56Var.K0);
                                return;
                            }
                            df dfVar = new df(3, null, context2);
                            dfVar.r(120L);
                            kq7.w1(s56Var.a).M0(kq7.w1(s56Var.a).O0(Long.valueOf(j3)), user, new b56(s56Var, dfVar, context2, j3, tL_chatInviteExported2, tL_chatInviteImporter, (byte) 0));
                            return;
                        }
                        return;
                    }
                    tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) s56Var.Y1.get(i2 - i6);
                    j2 = tL_chatInviteImporter2.user_id;
                }
                tL_chatInviteImporter = tL_chatInviteImporter2;
                user = (TLRPC.User) hashMap2.get(Long.valueOf(j2));
                if (user == null) {
                }
            }
        });
        TextView textView = new TextView(context);
        this.P1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setTextSize(1, 20.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(an.M(23.0f), 0, an.M(23.0f), 0);
        textView.setGravity(16);
        textView.setTypeface(an.o());
        if (z) {
            textView.setText(qo6.M0(2131748791, null));
            this.V1 = false;
            textView.setVisibility(4);
            textView.setAlpha(0.0f);
            z3 = false;
        } else {
            if (tL_chatInviteExported.expired) {
                textView.setText(qo6.M0(2131750798, null));
            } else if (tL_chatInviteExported.revoked) {
                textView.setText(qo6.M0(2131745575, null));
            } else {
                textView.setText(qo6.M0(2131748791, null));
            }
            this.V1 = true;
        }
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            p24.l(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false);
            textView.setText(spannableStringBuilder);
        }
        this.b.addView(f56Var, tzg.d(-1, -1.0f, 51, 0.0f, !z3 ? 0.0f : 44.0f, 0.0f, 0.0f));
        this.b.addView(textView, tzg.d(-1, z3 ? 50.0f : 44.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        F0();
        A0();
        if (hashMap == null || hashMap.get(Long.valueOf(tL_chatInviteExported.admin_id)) == null) {
            ujd ujdVar = new ujd();
            ujdVar.id.add(kq7.w1(mfe.w0).s1(tL_chatInviteExported.admin_id));
            ConnectionsManager.getInstance(mfe.w0).sendRequest(ujdVar, new lk5(this, (byte) 2));
        }
        updateColors();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r12v3, types: [android.view.View, vg0] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r1v17, types: [android.view.View, wmd] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.View, android.widget.TextView, pj6] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    public static void C0(Context context, int i, long j, i9c i9cVar, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, TLRPC.ChannelParticipant channelParticipant, krd krdVar) {
        boolean z;
        int i2;
        String str;
        d01 h = de9.h(1, krdVar, context, false);
        d01[] d01VarArr = new d01[1];
        ?? j2 = de9.j(context, 1);
        j2.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        ?? frameLayout = new FrameLayout(context);
        j2.addView(frameLayout, tzg.t(-1, -2, 7, 0, 0, 0, 10));
        ?? vg0Var = new vg0(context);
        vg0Var.setRoundRadius(an.M(50.0f));
        je0 je0Var = new je0((krd) null);
        if (j >= 0) {
            z = 0;
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
            je0Var.q(b2);
            vg0Var.g(b2, je0Var);
        } else {
            z = 0;
            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
            je0Var.p(O0);
            vg0Var.g(O0, je0Var);
        }
        frameLayout.addView(vg0Var, tzg.e(100, 100, 17));
        Drawable drawable = context.getResources().getDrawable(R.drawable.star_small_outline);
        int i3 = ord.b5;
        int u0 = ord.u0(i3, krdVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.star_small_inner);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        qsd.x(imageView, drawable, i3, krdVar, mode);
        frameLayout.addView(imageView, tzg.e(28, 28, 17));
        imageView.setTranslationX(an.M(34.0f));
        imageView.setTranslationY(an.M(35.0f));
        imageView.setScaleX(1.1f);
        imageView.setScaleY(1.1f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(drawable2);
        frameLayout.addView(imageView2, tzg.e(28, 28, 17));
        imageView2.setTranslationX(an.M(34.0f));
        imageView2.setTranslationY(an.M(35.0f));
        TextView textView = new TextView(context);
        kl4.w(textView, ord.d5, krdVar, 1, 20.0f);
        de9.p(textView, 17, null, 2131744424);
        TextView l = de9.l(j2, textView, tzg.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        int i4 = ord.v6;
        qsd.X(l, i4, krdVar);
        int i5 = i9cVar.period;
        if (i5 == 2592000) {
            Object[] objArr = new Object[1];
            objArr[z] = Long.valueOf(i9cVar.amount);
            l.setText(wib.j1(z, qo6.a0(null, null, 2131744436, objArr), 0.8f, null));
            i2 = i4;
        } else {
            boolean z2 = z;
            String str2 = i5 == 300 ? "5min" : "min";
            Locale locale = Locale.US;
            i2 = i4;
            Object[] objArr2 = new Object[2];
            objArr2[z2 ? 1 : 0] = Long.valueOf(i9cVar.amount);
            objArr2[1] = str2;
            l.setText(wib.j1(z2, String.format(locale, "⭐%1$d/%2$s", objArr2), 0.8f, null));
        }
        TextView l2 = de9.l(j2, l, tzg.t(-1, -2, 17, 20, 0, 20, 4), context);
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        qsd.X(l2, i2, krdVar);
        int i6 = i9cVar.period;
        if (i6 == 2592000) {
            l2.setText(qo6.a0(null, null, 2131744511, vk0.h().e((int) ((i9cVar.amount / 1000.0d) * kq7.w1(i).r4.J3.i), "USD")));
        } else {
            l2.setText(String.format(Locale.US, "appx. %1$s per %2$s", vk0.h().e((int) (kq7.w1(i).r4.J3.i * (i9cVar.amount / 1000.0d)), "USD"), i6 == 300 ? "5min" : "min"));
        }
        j2.addView(l2, tzg.t(-1, -2, 17, 20, 0, 20, 4));
        ?? wmdVar = new wmd(context, krdVar);
        ?? pj6Var = new pj6(context, krdVar);
        pj6Var.setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
        pj6Var.setEllipsize(TextUtils.TruncateAt.END);
        int i7 = ord.Rc;
        qsd.X(pj6Var, i7, krdVar);
        qsd.G(pj6Var, i7, krdVar);
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setSingleLine(true);
        pj6Var.setDisablePaddingsOffsetY(true);
        ye0 ye0Var = new ye0(24.0f, i, pj6Var);
        TLRPC.User b22 = kq7.w1(i).b2(Long.valueOf(tL_chatInviteImporter.user_id));
        boolean z3 = b22 == null;
        String r = zfe.r(b22);
        ye0Var.e(b22);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) r));
        spannableStringBuilder.setSpan(ye0Var, 0, 1, 33);
        spannableStringBuilder.setSpan(new h56(d01VarArr, tL_chatInviteImporter), 3, spannableStringBuilder.length(), 33);
        pj6Var.setText(spannableStringBuilder);
        if (z3) {
            str = null;
        } else {
            str = null;
            wmdVar.m(pj6Var, qo6.M0(2131744512, null));
        }
        wmdVar.g(qo6.M0(2131744507, str), qo6.a0(null, null, 2131742129, qo6.D0().r0().format(new Date(tL_chatInviteImporter.date * 1000)), qo6.D0().o0().format(new Date(tL_chatInviteImporter.date * 1000))), null, null);
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (channelParticipant != null) {
            wmdVar.g(qo6.M0(channelParticipant.subscription_until_date > currentTime ? 2131744508 : 2131744510, null), qo6.a0(null, null, 2131742129, qo6.D0().r0().format(new Date(channelParticipant.subscription_until_date * 1000)), qo6.D0().o0().format(new Date(channelParticipant.subscription_until_date * 1000))), null, null);
        }
        j2.addView(wmdVar, tzg.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
        pj6 pj6Var2 = new pj6(context, krdVar);
        qsd.X(pj6Var2, ord.t6, krdVar);
        qsd.G(pj6Var2, i7, krdVar);
        pj6Var2.setTextSize(1, 14.0f);
        pj6Var2.setText(an.S2(qo6.M0(2131744379, null), -1, 0, new cj1(context, (byte) 4), null));
        pj6Var2.setGravity(17);
        j2.addView(pj6Var2, tzg.k(14.0f, 15.0f, 14.0f, 15.0f, -1, -2));
        z71 z71Var = new z71(krdVar, context, true);
        z71Var.i(qo6.M0(2131747396, null), false, true);
        j2.addView(z71Var, tzg.o(-1, 48));
        z71Var.setOnClickListener(new g5(d01VarArr, (byte) 2));
        h.Q = j2;
        d01VarArr[0] = h;
        h.U0 = false;
        h.D();
        d01VarArr[0].show();
    }

    public static void D0(View view) {
        if (view instanceof or5) {
            ((or5) view).getTextView().setTextColor(ord.v0(null, ord.F6, false));
            return;
        }
        if (view instanceof ji6) {
            ((ji6) view).h();
        } else if (view instanceof xod) {
            qsd.X(((xod) view).getTextView(), ord.v6, null);
        } else if (view instanceof jfe) {
            ((jfe) view).i(0);
        }
    }

    public final void A0() {
        final boolean z;
        final boolean z2;
        if (this.J1) {
            return;
        }
        TLRPC.TL_chatInviteExported tL_chatInviteExported = this.k1;
        int i = tL_chatInviteExported.usage;
        ArrayList arrayList = this.W1;
        boolean z3 = i > arrayList.size();
        int i2 = tL_chatInviteExported.subscription_expired;
        ArrayList arrayList2 = this.X1;
        final boolean z4 = i2 > arrayList2.size();
        boolean z5 = tL_chatInviteExported.request_needed;
        ArrayList arrayList3 = this.Y1;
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
        r5d r5dVar = new r5d();
        r5dVar.link = tL_chatInviteExported.link;
        r5dVar.peer = kq7.w1(mfe.w0).n1(-this.Z1);
        r5dVar.requested = z2;
        r5dVar.subscription_expired = z;
        if (arrayList4.isEmpty()) {
            r5dVar.offset_user = new TLRPC.TL_inputUserEmpty();
        } else {
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList4.get(arrayList4.size() - 1);
            r5dVar.offset_user = kq7.w1(this.a).u1((TLRPC.User) this.l1.get(Long.valueOf(tL_chatInviteImporter.user_id)));
            r5dVar.offset_date = tL_chatInviteImporter.date;
        }
        this.J1 = true;
        ConnectionsManager.getInstance(mfe.w0).sendRequest(r5dVar, new RequestDelegate() { // from class: a56
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final s56 s56Var = s56.this;
                final ArrayList arrayList5 = arrayList4;
                final boolean z7 = z2;
                final boolean z8 = z;
                final boolean z9 = z6;
                final boolean z10 = z4;
                an.h3(new Runnable() { // from class: d56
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
                        s56 s56Var2 = s56.this;
                        if (tL_error == null) {
                            clc clcVar = (clc) tLObject;
                            ArrayList<TLRPC.TL_chatInviteImporter> arrayList6 = clcVar.importers;
                            ArrayList arrayList7 = arrayList5;
                            arrayList7.addAll(arrayList6);
                            for (int i3 = 0; i3 < clcVar.users.size(); i3++) {
                                TLRPC.User user = clcVar.users.get(i3);
                                s56Var2.l1.put(Long.valueOf(user.id), user);
                            }
                            boolean z11 = true;
                            if (!z7) {
                                boolean z12 = z8;
                                boolean z13 = z9;
                                if (z12) {
                                    s56Var2.K1 = z11;
                                    s56Var2.F0();
                                } else {
                                    s56Var2.K1 = z11;
                                    s56Var2.F0();
                                }
                            }
                        }
                        s56Var2.J1 = false;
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
        this.Q1.addListener(new pp4((byte) 7, this, z));
        this.Q1.start();
    }

    public final void E0() {
        f56 f56Var = this.O1;
        int childCount = f56Var.getChildCount();
        View view = this.R1;
        TextView textView = this.P1;
        if (childCount <= 0) {
            int paddingTop = f56Var.getPaddingTop();
            this.S1 = paddingTop;
            f56Var.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.S1);
            view.setTranslationY(this.S1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = f56Var.getChildAt(0);
        yn9 yn9Var = (yn9) f56Var.J(childAt);
        int top = childAt.getTop();
        if (top < 0 || yn9Var == null || yn9Var.b() != 0) {
            B0(true);
        } else {
            B0(false);
            i = top;
        }
        if (this.S1 != i) {
            this.S1 = i;
            f56Var.setTopGlowOffset(i);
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
        TLRPC.TL_chatInviteExported tL_chatInviteExported = this.k1;
        if (tL_chatInviteExported.subscription_pricing != null) {
            int i2 = i + 1;
            this.n1 = i;
            i += 2;
            this.L1 = i;
            this.o1 = i2;
        }
        this.p1 = i;
        this.L1 = i + 2;
        this.q1 = i + 1;
        int i3 = tL_chatInviteExported.usage;
        boolean z3 = i3 > 0 || tL_chatInviteExported.usage_limit > 0 || tL_chatInviteExported.requested > 0 || tL_chatInviteExported.subscription_expired > 0;
        ArrayList arrayList = this.W1;
        int size = arrayList.size();
        ArrayList arrayList2 = this.Y1;
        ArrayList arrayList3 = this.X1;
        boolean z4 = i3 > size || tL_chatInviteExported.subscription_expired > arrayList3.size() || (tL_chatInviteExported.request_needed && tL_chatInviteExported.requested > arrayList2.size());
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
        if ((z3 || z4) && !z2) {
            int i10 = this.L1;
            this.r1 = i10;
            this.C1 = i10 + 1;
            this.L1 = i10 + 3;
            this.D1 = i10 + 2;
        }
        this.M1.f();
    }

    @Override // d01
    public final void m0() {
        int i;
        super.m0();
        try {
            int u0 = ord.u0(ord.U6, this.K0);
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
            mk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        this.e2 = false;
    }

    public final void updateColors() {
        TextView textView = this.P1;
        if (textView != null) {
            textView.setTextColor(ord.v0(null, ord.d5, false));
            textView.setLinkTextColor(ord.v0(null, ord.e5, false));
            textView.setHighlightColor(ord.v0(null, ord.f5, false));
            if (!this.V1) {
                textView.setBackgroundColor(ord.v0(null, ord.X5, false));
            }
        }
        int v0 = ord.v0(null, ord.u5, false);
        f56 f56Var = this.O1;
        f56Var.setGlowColor(v0);
        this.R1.setBackgroundColor(ord.v0(null, ord.P5, false));
        p0(ord.v0(null, ord.U6, false));
        int hiddenChildCount = f56Var.getHiddenChildCount();
        for (int i = 0; i < f56Var.getChildCount(); i++) {
            D0(f56Var.getChildAt(i));
        }
        for (int i2 = 0; i2 < hiddenChildCount; i2++) {
            D0(f56Var.Z(i2));
        }
        int cachedChildCount = f56Var.getCachedChildCount();
        for (int i3 = 0; i3 < cachedChildCount; i3++) {
            D0(f56Var.S(i3));
        }
        int attachedScrapChildCount = f56Var.getAttachedScrapChildCount();
        for (int i4 = 0; i4 < attachedScrapChildCount; i4++) {
            D0(f56Var.R(i4));
        }
        this.b.invalidate();
    }

    @Override // d01
    public final boolean z() {
        return false;
    }

    public final void z0() {
        TextView textView = this.P1;
        if (textView != null) {
            try {
                textView.setTextColor(ord.v0(null, ord.d5, false));
                textView.setLinkTextColor(ord.v0(null, ord.e5, false));
                textView.setHighlightColor(ord.v0(null, ord.f5, false));
                if (!this.V1) {
                    textView.setBackgroundColor(ord.v0(null, ord.X5, false));
                }
            } catch (Exception e) {
                mk4.g(e, true);
                return;
            }
        }
        f56 f56Var = this.O1;
        if (f56Var != null) {
            f56Var.setGlowColor(ord.v0(null, ord.u5, false));
        }
        View view = this.R1;
        if (view != null) {
            view.setBackgroundColor(ord.v0(null, ord.P5, false));
        }
    }
}
