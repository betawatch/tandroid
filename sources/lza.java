// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class lza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;

    public /* synthetic */ lza(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x01b9, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01a6, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01bb, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ec  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ?? r5;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        j2b j2bVar;
        String str;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        e5b C;
        TLRPC.Message message;
        long j;
        int i2;
        long n;
        long j2;
        long j3;
        long j4;
        String str2;
        boolean z3;
        jqc jqcVar;
        int i3;
        a3b a3bVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 14;
        byte b3 = 0;
        long j5 = 0;
        byte b4 = 1;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                y2b y2bVar = c3bVar.Z1;
                v61 v61Var = c3bVar.e2;
                k2b k2bVar = c3bVar.M2.h;
                ImageReceiver imageReceiver = (k2bVar == null || (j2bVar = k2bVar.c) == null) ? null : ((m2b) j2bVar).d;
                cg0 cg0Var = y2bVar.d[0];
                if (imageReceiver != null && cg0Var != null && cg0Var.getImageReceiver() != null) {
                    pa9 x = imageReceiver.x();
                    pa9 x2 = cg0Var.getImageReceiver().x();
                    if (x2 != null) {
                        if (x != null) {
                            x2.P(false, x.p());
                        }
                    } else if (x != null) {
                        imageReceiver.f();
                        cg0Var.setImageDrawable(x);
                    }
                }
                y2bVar.b.setAlpha(1.0f);
                y2bVar.c.setAlpha(0.0f);
                if (!c3bVar.o2 || c3bVar.T1 == null || c3bVar.D2 == null || c3bVar.v1() < 0 || c3bVar.D2.b(c3bVar.v1()) < 0) {
                    v61Var.setFilled(true);
                    v61Var.i(ki6.M0(2131747396, null), true, true);
                    v61Var.g(null, true);
                    v61Var.setOnClickListener(new hza(c3bVar, (byte) 17));
                    break;
                } else {
                    v61Var.setFilled(false);
                    int b5 = c3bVar.D2.b(c3bVar.v1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ki6.M0(2131749721, null));
                    Object obj = c3bVar.D2.get(b5);
                    if (!(obj instanceof dmc) || (starGift = ((dmc) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new nn(document, v61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    v61Var.i(spannableStringBuilder, r5, r5);
                    v61Var.g(null, r5);
                    v61Var.setOnClickListener(new kza(c3bVar, b5, r5));
                    break;
                }
                break;
            case 1:
                if (c3bVar.q1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(c3bVar.q1().title);
                    sb.append(" #");
                    str = ss6.m(c3bVar.q1().num, ',', sb);
                } else {
                    str = "";
                }
                n41 I = c3bVar.i().I(R.raw.gift_upgrade, ki6.M0(2131749715, null), nm.X2(ki6.a0(null, null, 2131749716, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                lo4 lo4Var = c3bVar.U1;
                if (lo4Var != null) {
                    lo4Var.c(true);
                    break;
                }
                break;
            case 2:
                c3bVar.m1.B0(((c3b) c3bVar.S2.d).R2.length - 1);
                break;
            case 3:
                c3bVar.dismiss();
                break;
            case 4:
                if (c3bVar.w3 != null) {
                    long j6 = 0;
                    for (int i4 = 0; i4 < c3bVar.w3.invoice.prices.size(); i4++) {
                        j6 += c3bVar.w3.invoice.prices.get(i4).amount;
                    }
                    Context context = c3bVar.getContext();
                    ArrayList arrayList = c3bVar.t3;
                    wie wieVar = c3bVar.K0;
                    a3b a3bVar2 = new a3b(context, wieVar);
                    a3bVar2.U1 = arrayList;
                    float f = a3bVar2.v0 / nm.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(a3bVar2.getContext(), R.drawable.star, 0, 0, wieVar);
                    a3bVar2.V1 = limitPreviewView;
                    float f2 = 14.0f;
                    limitPreviewView.setTranslationY(-nm.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = nqh.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = a3bVar2.R1;
                    linearLayout.addView(limitPreviewView, s);
                    a3bVar2.U0(j6);
                    int i5 = aje.A6;
                    TextView b6 = c0i.b(context, 20.0f, i5, true, null);
                    g59.p(b6, 17, null, 2131749734);
                    a3bVar2.setTitle(ki6.M0(2131749734, null));
                    linearLayout.addView(b6, nqh.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b7 = c0i.b(context, 14.0f, i5, false, null);
                    g59.p(b7, 17, null, 2131749735);
                    linearLayout.addView(b7, nqh.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(a3bVar2.a).getCurrentTime();
                    nee neeVar = new nee(context, wieVar);
                    int i6 = 0;
                    boolean z4 = false;
                    while (true) {
                        float f3 = f2;
                        if (i6 >= arrayList.size()) {
                            if (!z4) {
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj2 = arrayList.get(i7);
                                    i7++;
                                    jqc jqcVar2 = (jqc) obj2;
                                    Date date = new Date(jqcVar2.date * 1000);
                                    neeVar.g(ki6.D0().o0().format(date) + ", " + ki6.D0().p0().format(date), s7b.j1(false, "⭐️ ".concat(ki6.E((int) jqcVar2.upgrade_stars, ',')), 0.8f, null), null, null);
                                }
                            }
                            float f4 = f + f3;
                            linearLayout.addView(neeVar, nqh.s(-1, -2, 7, f4, 16.0f, f4, 15.0f));
                            TextView b8 = c0i.b(context, 12.0f, aje.s6, false, null);
                            g59.p(b8, 17, null, 2131749737);
                            linearLayout.addView(b8, nqh.t(-1, -2, 17, 32, 0, 32, 15));
                            float f5 = a3bVar2.v0 / nm.p;
                            FrameLayout frameLayout = new FrameLayout(a3bVar2.getContext());
                            a3bVar2.S1 = frameLayout;
                            cke.h(aje.b5, a3bVar2.K0, frameLayout);
                            View view = new View(a3bVar2.getContext());
                            cke.h(aje.X6, a3bVar2.K0, view);
                            a3bVar2.S1.addView(view, nqh.a(-1.0f, 1.0f / nm.p, 55));
                            v61 v61Var2 = new v61(a3bVar2.K0, a3bVar2.getContext(), true);
                            a3bVar2.T1 = v61Var2;
                            float f6 = f5 + 16.0f;
                            a3bVar2.S1.addView(v61Var2, nqh.d(-1, 48.0f, yv7.D1, f6, 16.0f, f6, 16.0f));
                            a3bVar2.b.addView(a3bVar2.S1, nqh.e(-1, -2, 87));
                            kf9 kf9Var = a3bVar2.m1;
                            kf9Var.setPadding(kf9Var.getPaddingLeft(), kf9Var.getPaddingTop(), kf9Var.getPaddingRight(), nm.M(80.0f) + kf9Var.getPaddingBottom());
                            a3bVar2.T1.i(c3b.k2(ki6.M0(2131743337, null)), false, true);
                            a3bVar2.T1.setOnClickListener(new dja(a3bVar2, (byte) 12));
                            c3bVar.n2 = a3bVar2;
                            a3bVar2.show();
                            break;
                        } else {
                            if (currentTime <= ((jqc) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((jqc) arrayList.get(i)).date)) {
                                Date date2 = new Date(r13.date * 1000);
                                neeVar.g(ki6.D0().o0().format(date2) + ", " + ki6.D0().p0().format(date2), s7b.j1(false, "⭐️ ".concat(ki6.E((int) r13.upgrade_stars, ',')), 0.8f, null), null, null);
                                z4 = true;
                            }
                            i6++;
                            f2 = f3;
                        }
                    }
                }
                break;
            case 5:
                e T = LaunchActivity.T();
                c3bVar.dismiss();
                if (T != null) {
                    T.presentFragment(new ade());
                    break;
                }
                break;
            case 6:
                c3bVar.dismiss();
                break;
            case 7:
                new lt8((e) new hw0(c3bVar, b2), 12, false).show();
                break;
            case 8:
                h29 h29Var = c3bVar.o3;
                if (h29Var != null) {
                    h29Var.run();
                }
                c3bVar.dismiss();
                break;
            case 9:
                h29 h29Var2 = c3bVar.o3;
                if (h29Var2 != null) {
                    h29Var2.run();
                }
                c3bVar.dismiss();
                break;
            case 10:
                new up2(c3bVar.getContext()).show();
                break;
            case 11:
                h29 h29Var3 = c3bVar.o3;
                if (h29Var3 != null) {
                    h29Var3.run();
                }
                c3bVar.dismiss();
                break;
            case 12:
                c3b c3bVar2 = this.b;
                v61 v61Var3 = c3bVar2.e2;
                if (!v61Var3.U) {
                    f7c t1 = c3bVar2.t1();
                    xa7 xa7Var = c3bVar2.E2;
                    if (xa7Var == null || (message = xa7Var.k) == null) {
                        dmc dmcVar = c3bVar2.C2;
                        if (dmcVar != null) {
                            z = !dmcVar.unsaved;
                            document2 = dmcVar.gift.getDocument();
                        }
                    } else {
                        ibc ibcVar = message.action;
                        if (ibcVar instanceof cec) {
                            cec cecVar = (cec) ibcVar;
                            z = cecVar.saved;
                            document2 = cecVar.gift.getDocument();
                        } else if (ibcVar instanceof gec) {
                            gec gecVar = (gec) ibcVar;
                            z = gecVar.saved;
                            document2 = gecVar.gift.getDocument();
                        }
                    }
                    TLRPC.Document document3 = document2;
                    boolean z5 = z;
                    v61Var3.setLoading(true);
                    v6e v6eVar = new v6e();
                    v6eVar.unsave = z5;
                    v6eVar.stargift = t1;
                    if (c3bVar2.C2 == null || (C = o5b.v(c3bVar2.a, false).C(c3bVar2.R1, false)) == null) {
                        z2 = false;
                    } else {
                        C.n(c3bVar2.C2, v6eVar.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(c3bVar2.a).sendRequest(v6eVar, new c77(c3bVar2, z2, document3, z5, v6eVar));
                    break;
                }
                break;
            case 13:
                c3bVar.e2.setLoading(false);
                c3bVar.D2(0, true, null);
                break;
            case 14:
                final c3b c3bVar3 = this.b;
                long e = b6f.h(c3bVar3.a).e();
                final f7c t12 = c3bVar3.t1();
                if (t12 != null) {
                    xa7 xa7Var2 = c3bVar3.E2;
                    if (xa7Var2 != null) {
                        i2 = xa7Var2.k.date;
                        boolean b42 = xa7Var2.b4();
                        TLRPC.Message message3 = c3bVar3.E2.k;
                        if (message3 != null) {
                            ibc ibcVar2 = message3.action;
                            if (ibcVar2 instanceof cec) {
                                cec cecVar2 = (cec) ibcVar2;
                                cic cicVar = cecVar2.peer;
                                long n2 = cicVar != null ? fj3.n(cicVar) : b42 ? xa7.E0(message3) : e;
                                cic cicVar2 = cecVar2.from_id;
                                n = cicVar2 != null ? fj3.n(cicVar2) : b42 ? e : xa7.E0(c3bVar3.E2.k);
                                j = 2666000;
                                j2 = cecVar2.convert_stars;
                                long j7 = n2;
                                j3 = e;
                                j4 = j7;
                            }
                        }
                    } else {
                        j = 2666000;
                        dmc dmcVar2 = c3bVar3.C2;
                        if (dmcVar2 != null) {
                            i2 = dmcVar2.date;
                            n = ((dmcVar2.flags & 2) == 0 || dmcVar2.name_hidden) ? 2666000L : fj3.n(dmcVar2.from_id);
                            j2 = c3bVar3.C2.convert_stars;
                            j3 = e;
                            j4 = c3bVar3.R1;
                        }
                    }
                    int max = Math.max(1, (((int) gj7.w1(c3bVar3.a).r4.L3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(c3bVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c3bVar3.K0, c3bVar3.getContext());
                    String M0 = ki6.M0(2131750104, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = nm.X2(ki6.G(max, "Gift2ConvertText2", (n6f.C(n) || n == j) ? ki6.M0(2131744402, null) : fj3.s(n), ki6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j4;
                    final long j9 = j3;
                    final long j10 = j2;
                    alertDialog$Builder.j(ki6.M0(2131750111, null), new re() { // from class: a1b
                        @Override // re
                        public final void u(ze zeVar2, int i8) {
                            c3b c3bVar4 = c3b.this;
                            f7c f7cVar = t12;
                            long j11 = j8;
                            long j12 = j9;
                            long j13 = j10;
                            c3bVar4.getClass();
                            ze zeVar3 = new ze(3, null, a.b);
                            zeVar3.r(500L);
                            z4e z4eVar = new z4e();
                            z4eVar.stargift = f7cVar;
                            ConnectionsManager.getInstance(c3bVar4.a).sendRequest(z4eVar, new rza(c3bVar4, zeVar3, j11, j12, j13));
                        }
                    });
                    vs8.z(null, 2131752532, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                so2[] so2VarArr = c3bVar.x3;
                v61 v61Var4 = c3bVar.e2;
                if (c3bVar.c3.b == 1 && !c3bVar.L) {
                    f7c t13 = c3bVar.t1();
                    xa7 xa7Var3 = c3bVar.E2;
                    if (xa7Var3 != null) {
                        ibc ibcVar3 = xa7Var3.k.action;
                        if (ibcVar3 instanceof cec) {
                            cec cecVar3 = (cec) ibcVar3;
                            long j11 = cecVar3.upgrade_stars;
                            str2 = cecVar3.prepaid_upgrade_hash;
                            if (j11 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    } else {
                        dmc dmcVar3 = c3bVar.C2;
                        if (dmcVar3 != null) {
                            long j12 = dmcVar3.upgrade_stars;
                            str2 = dmcVar3.prepaid_upgrade_hash;
                            if (j12 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(c3bVar.a).getCurrentTime();
                    if (c3bVar.u3 != null) {
                        for (int i8 = 0; i8 < c3bVar.u3.size(); i8++) {
                            jqcVar = (jqc) c3bVar.u3.get(i8);
                            if (jqcVar.date >= currentTime2) {
                                i3 = i8;
                                if (c3bVar.w3 != null) {
                                    for (int i9 = 0; i9 < c3bVar.w3.invoice.prices.size(); i9++) {
                                        j5 += c3bVar.w3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j13 = j5;
                                if (i3 > 0 && !c3bVar.v3) {
                                    c3bVar.v3 = true;
                                    if (c3bVar.u3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            c3bVar.u3.remove(0);
                                        }
                                    }
                                    q5e q5eVar = new q5e();
                                    if (TextUtils.isEmpty(str2)) {
                                        v4c v4cVar = new v4c();
                                        v4cVar.hash = str2;
                                        v4cVar.peer = gj7.w1(c3bVar.a).n1(c3bVar.R1);
                                        q5eVar.invoice = v4cVar;
                                    } else {
                                        y4c y4cVar = new y4c();
                                        y4cVar.keep_original_details = c3bVar.t2.a.q;
                                        y4cVar.stargift = t13;
                                        q5eVar.invoice = y4cVar;
                                    }
                                    u = ny0.u(c3bVar.K0, false);
                                    if (u != null) {
                                        vxb vxbVar = new vxb();
                                        q5eVar.theme_params = vxbVar;
                                        vxbVar.data = u.toString();
                                    }
                                    ConnectionsManager.getInstance(c3bVar.a).sendRequest(q5eVar, new b1b(c3bVar, b4));
                                }
                                if (z3) {
                                    v61Var4.i(s7b.c1(ki6.a0(null, null, 2131749743, Long.valueOf(j13)), 1.13f, so2VarArr), true, true);
                                } else {
                                    v61Var4.i(s7b.c1(ki6.a0(null, null, 2131749944, Long.valueOf(j13)), 1.13f, so2VarArr), true, true);
                                }
                                a3bVar = c3bVar.n2;
                                if (a3bVar != null) {
                                    a3bVar.U0(j13);
                                }
                                if (jqcVar == null) {
                                    int i11 = jqcVar.date - currentTime2;
                                    String h0 = i11 < 86400 ? nm.h0(i11, false, true) : ki6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    uo uoVar = v61Var4.e;
                                    uoVar.E = false;
                                    uoVar.F = true;
                                    uoVar.G = true;
                                    uoVar.H = false;
                                    uoVar.I = false;
                                    v61Var4.g(ki6.a0(null, null, 2131749742, h0), true);
                                    nm.i3(c3bVar.y3, 1000L);
                                    break;
                                } else {
                                    v61Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    jqcVar = null;
                    i3 = -1;
                    if (c3bVar.w3 != null) {
                    }
                    long j132 = j5;
                    if (i3 > 0) {
                        c3bVar.v3 = true;
                        if (c3bVar.u3 != null) {
                        }
                        q5e q5eVar2 = new q5e();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = ny0.u(c3bVar.K0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(c3bVar.a).sendRequest(q5eVar2, new b1b(c3bVar, b4));
                    }
                    if (z3) {
                    }
                    a3bVar = c3bVar.n2;
                    if (a3bVar != null) {
                    }
                    if (jqcVar == null) {
                    }
                }
                break;
            case 16:
                c3bVar.onBackPressed();
                break;
            case 17:
                dmc dmcVar4 = c3bVar.C2;
                if (dmcVar4.unsaved) {
                    dmcVar4.unsaved = false;
                    e5b C2 = o5b.v(c3bVar.a, false).C(c3bVar.R1, false);
                    if (C2 != null) {
                        dmc dmcVar5 = c3bVar.C2;
                        C2.n(dmcVar5, dmcVar5.unsaved);
                    }
                    v6e v6eVar2 = new v6e();
                    v6eVar2.stargift = c3bVar.t1();
                    v6eVar2.unsave = c3bVar.C2.unsaved;
                    ConnectionsManager.getInstance(c3bVar.a).sendRequest(v6eVar2, null, 64);
                }
                dmc dmcVar6 = c3bVar.C2;
                boolean z6 = dmcVar6.pinned_to_top;
                if (((f5b) c3bVar.D2).r(dmcVar6, !z6, false)) {
                    new s29(c3bVar.getContext(), c3bVar.R1, c3bVar.C2, c3bVar.K0, new sza(c3bVar, b3)).show();
                    break;
                } else if (z6) {
                    du2.v(null, 2131749746, c3bVar.i(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    c3bVar.i().I(R.raw.ic_pin, ki6.M0(2131749953, null), ki6.M0(2131749954, null)).j();
                    break;
                }
            case 18:
                c3bVar.f2();
                break;
            case 19:
                c3bVar.W1();
                break;
            case 20:
                c3bVar.V1();
                break;
            case 21:
                c3bVar.X1();
                break;
            case 22:
                long p1 = c3bVar.p1();
                if (p1 != 0) {
                    c3bVar.Y1(p1);
                    break;
                }
                break;
            case 23:
                c3b c3bVar4 = this.b;
                f7c t14 = c3bVar4.t1();
                if (t14 != null) {
                    long e2 = b6f.h(c3bVar4.a).e();
                    xa7 xa7Var4 = c3bVar4.E2;
                    if (xa7Var4 != null && (message2 = xa7Var4.k) != null) {
                        ibc ibcVar4 = message2.action;
                        if (ibcVar4 instanceof cec) {
                            cic cicVar3 = ((cec) ibcVar4).peer;
                            if (cicVar3 != null) {
                                e2 = fj3.n(cicVar3);
                            }
                            long j14 = e2;
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, c3bVar4.K0, c3bVar4.getContext());
                            String M02 = ki6.M0(2131750096, null);
                            ze zeVar2 = alertDialog$Builder2.a;
                            zeVar2.V = M02;
                            zeVar2.X = ki6.M0(2131750095, null);
                            alertDialog$Builder2.j(ki6.M0(2131751521, null), new hu0((Object) c3bVar4, (Object) t14, j14, (byte) 9));
                            alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (c3bVar4.C2 != null) {
                        e2 = c3bVar4.R1;
                        long j142 = e2;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, c3bVar4.K0, c3bVar4.getContext());
                        String M022 = ki6.M0(2131750096, null);
                        ze zeVar22 = alertDialog$Builder22.a;
                        zeVar22.V = M022;
                        zeVar22.X = ki6.M0(2131750095, null);
                        alertDialog$Builder22.j(ki6.M0(2131751521, null), new hu0((Object) c3bVar4, (Object) t14, j142, (byte) 9));
                        alertDialog$Builder22.g(ki6.M0(2131752532, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                c3bVar.T1(true);
                break;
            case 25:
                c3bVar.Q1();
                break;
            case 26:
                c3bVar.N1();
                break;
            case 27:
                c3bVar.y2();
                break;
            case 28:
                c3bVar.w2();
                break;
            default:
                c3bVar.dismiss();
                e T2 = LaunchActivity.T();
                TL_stars.TL_starGiftUnique A1 = c3bVar.A1();
                if (T2 != null && A1 != null) {
                    zm3 zm3Var = new zm3(rh4.k(4, "onlySelect", "dialogsType", true));
                    zm3Var.H2 = new bd8(c3bVar, A1, zm3Var, b2);
                    T2.presentFragment(zm3Var);
                    break;
                }
                break;
        }
    }
}
