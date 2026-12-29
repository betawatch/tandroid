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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class f1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;

    public /* synthetic */ f1b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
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
        c4b c4bVar;
        String str;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        x6b C;
        TLRPC.Message message;
        long j;
        int i2;
        long n;
        long j2;
        long j3;
        long j4;
        String str2;
        boolean z3;
        btc btcVar;
        int i3;
        t4b t4bVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 14;
        byte b3 = 0;
        long j5 = 0;
        byte b4 = 1;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                r4b r4bVar = v4bVar.Z1;
                w61 w61Var = v4bVar.e2;
                d4b d4bVar = v4bVar.M2.h;
                ImageReceiver imageReceiver = (d4bVar == null || (c4bVar = d4bVar.c) == null) ? null : ((f4b) c4bVar).d;
                cg0 cg0Var = r4bVar.d[0];
                if (imageReceiver != null && cg0Var != null && cg0Var.getImageReceiver() != null) {
                    ic9 x = imageReceiver.x();
                    ic9 x2 = cg0Var.getImageReceiver().x();
                    if (x2 != null) {
                        if (x != null) {
                            x2.P(false, x.p());
                        }
                    } else if (x != null) {
                        imageReceiver.f();
                        cg0Var.setImageDrawable(x);
                    }
                }
                r4bVar.b.setAlpha(1.0f);
                r4bVar.c.setAlpha(0.0f);
                if (!v4bVar.o2 || v4bVar.T1 == null || v4bVar.D2 == null || v4bVar.v1() < 0 || v4bVar.D2.b(v4bVar.v1()) < 0) {
                    w61Var.setFilled(true);
                    w61Var.i(fj6.M0(2131747363, null), true, true);
                    w61Var.g(null, true);
                    w61Var.setOnClickListener(new b1b(v4bVar, (byte) 17));
                    break;
                } else {
                    w61Var.setFilled(false);
                    int b5 = v4bVar.D2.b(v4bVar.v1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) fj6.M0(2131749721, null));
                    Object obj = v4bVar.D2.get(b5);
                    if (!(obj instanceof voc) || (starGift = ((voc) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new nn(document, w61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    w61Var.i(spannableStringBuilder, r5, r5);
                    w61Var.g(null, r5);
                    w61Var.setOnClickListener(new e1b(v4bVar, b5, r5));
                    break;
                }
                break;
            case 1:
                if (v4bVar.q1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(v4bVar.q1().title);
                    sb.append(" #");
                    str = zt6.m(v4bVar.q1().num, ',', sb);
                } else {
                    str = "";
                }
                o41 I = v4bVar.i().I(R.raw.gift_upgrade, fj6.M0(2131749715, null), nm.X2(fj6.a0(null, null, 2131749716, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                mo4 mo4Var = v4bVar.U1;
                if (mo4Var != null) {
                    mo4Var.c(true);
                    break;
                }
                break;
            case 2:
                v4bVar.m1.B0(((v4b) v4bVar.S2.d).R2.length - 1);
                break;
            case 3:
                v4bVar.dismiss();
                break;
            case 4:
                if (v4bVar.w3 != null) {
                    long j6 = 0;
                    for (int i4 = 0; i4 < v4bVar.w3.invoice.prices.size(); i4++) {
                        j6 += v4bVar.w3.invoice.prices.get(i4).amount;
                    }
                    Context context = v4bVar.getContext();
                    ArrayList arrayList = v4bVar.t3;
                    ule uleVar = v4bVar.K0;
                    t4b t4bVar2 = new t4b(context, uleVar);
                    t4bVar2.U1 = arrayList;
                    float f = t4bVar2.v0 / nm.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(t4bVar2.getContext(), R.drawable.star, 0, 0, uleVar);
                    t4bVar2.V1 = limitPreviewView;
                    float f2 = 14.0f;
                    limitPreviewView.setTranslationY(-nm.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = euh.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = t4bVar2.R1;
                    linearLayout.addView(limitPreviewView, s);
                    t4bVar2.U0(j6);
                    int i5 = yle.A6;
                    TextView b6 = s3i.b(context, 20.0f, i5, true, null);
                    y69.p(b6, 17, null, 2131749734);
                    t4bVar2.setTitle(fj6.M0(2131749734, null));
                    linearLayout.addView(b6, euh.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b7 = s3i.b(context, 14.0f, i5, false, null);
                    y69.p(b7, 17, null, 2131749735);
                    linearLayout.addView(b7, euh.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(t4bVar2.a).getCurrentTime();
                    jhe jheVar = new jhe(context, uleVar);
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
                                    btc btcVar2 = (btc) obj2;
                                    Date date = new Date(btcVar2.date * 1000);
                                    jheVar.g(fj6.D0().o0().format(date) + ", " + fj6.D0().p0().format(date), l9b.j1(false, "⭐️ ".concat(fj6.E((int) btcVar2.upgrade_stars, ',')), 0.8f, null), null, null);
                                }
                            }
                            float f4 = f + f3;
                            linearLayout.addView(jheVar, euh.s(-1, -2, 7, f4, 16.0f, f4, 15.0f));
                            TextView b8 = s3i.b(context, 12.0f, yle.s6, false, null);
                            y69.p(b8, 17, null, 2131749737);
                            linearLayout.addView(b8, euh.t(-1, -2, 17, 32, 0, 32, 15));
                            float f5 = t4bVar2.v0 / nm.p;
                            FrameLayout frameLayout = new FrameLayout(t4bVar2.getContext());
                            t4bVar2.S1 = frameLayout;
                            ane.h(yle.b5, t4bVar2.K0, frameLayout);
                            View view = new View(t4bVar2.getContext());
                            ane.h(yle.X6, t4bVar2.K0, view);
                            t4bVar2.S1.addView(view, euh.a(-1.0f, 1.0f / nm.p, 55));
                            w61 w61Var2 = new w61(t4bVar2.K0, t4bVar2.getContext(), true);
                            t4bVar2.T1 = w61Var2;
                            float f6 = f5 + 16.0f;
                            t4bVar2.S1.addView(w61Var2, euh.d(-1, 48.0f, ex7.D1, f6, 16.0f, f6, 16.0f));
                            t4bVar2.b.addView(t4bVar2.S1, euh.e(-1, -2, 87));
                            ch9 ch9Var = t4bVar2.m1;
                            ch9Var.setPadding(ch9Var.getPaddingLeft(), ch9Var.getPaddingTop(), ch9Var.getPaddingRight(), nm.M(80.0f) + ch9Var.getPaddingBottom());
                            t4bVar2.T1.i(v4b.k2(fj6.M0(2131743303, null)), false, true);
                            t4bVar2.T1.setOnClickListener(new yka(t4bVar2, (byte) 12));
                            v4bVar.n2 = t4bVar2;
                            t4bVar2.show();
                            break;
                        } else {
                            if (currentTime <= ((btc) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((btc) arrayList.get(i)).date)) {
                                Date date2 = new Date(r13.date * 1000);
                                jheVar.g(fj6.D0().o0().format(date2) + ", " + fj6.D0().p0().format(date2), l9b.j1(false, "⭐️ ".concat(fj6.E((int) r13.upgrade_stars, ',')), 0.8f, null), null, null);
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
                v4bVar.dismiss();
                if (T != null) {
                    T.presentFragment(new wfe());
                    break;
                }
                break;
            case 6:
                v4bVar.dismiss();
                break;
            case 7:
                new dv8((e) new hw0(v4bVar, b2), 12, false).show();
                break;
            case 8:
                y39 y39Var = v4bVar.o3;
                if (y39Var != null) {
                    y39Var.run();
                }
                v4bVar.dismiss();
                break;
            case 9:
                y39 y39Var2 = v4bVar.o3;
                if (y39Var2 != null) {
                    y39Var2.run();
                }
                v4bVar.dismiss();
                break;
            case 10:
                new vp2(v4bVar.getContext()).show();
                break;
            case 11:
                y39 y39Var3 = v4bVar.o3;
                if (y39Var3 != null) {
                    y39Var3.run();
                }
                v4bVar.dismiss();
                break;
            case 12:
                v4b v4bVar2 = this.b;
                w61 w61Var3 = v4bVar2.e2;
                if (!w61Var3.U) {
                    w9c t1 = v4bVar2.t1();
                    dc7 dc7Var = v4bVar2.E2;
                    if (dc7Var == null || (message = dc7Var.k) == null) {
                        voc vocVar = v4bVar2.C2;
                        if (vocVar != null) {
                            z = !vocVar.unsaved;
                            document2 = vocVar.gift.getDocument();
                        }
                    } else {
                        aec aecVar = message.action;
                        if (aecVar instanceof ugc) {
                            ugc ugcVar = (ugc) aecVar;
                            z = ugcVar.saved;
                            document2 = ugcVar.gift.getDocument();
                        } else if (aecVar instanceof ygc) {
                            ygc ygcVar = (ygc) aecVar;
                            z = ygcVar.saved;
                            document2 = ygcVar.gift.getDocument();
                        }
                    }
                    TLRPC.Document document3 = document2;
                    boolean z5 = z;
                    w61Var3.setLoading(true);
                    s9e s9eVar = new s9e();
                    s9eVar.unsave = z5;
                    s9eVar.stargift = t1;
                    if (v4bVar2.C2 == null || (C = h7b.v(v4bVar2.a, false).C(v4bVar2.R1, false)) == null) {
                        z2 = false;
                    } else {
                        C.n(v4bVar2.C2, s9eVar.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(v4bVar2.a).sendRequest(s9eVar, new j87(v4bVar2, z2, document3, z5, s9eVar));
                    break;
                }
                break;
            case 13:
                v4bVar.e2.setLoading(false);
                v4bVar.D2(0, true, null);
                break;
            case 14:
                final v4b v4bVar3 = this.b;
                long e = t9f.h(v4bVar3.a).e();
                final w9c t12 = v4bVar3.t1();
                if (t12 != null) {
                    dc7 dc7Var2 = v4bVar3.E2;
                    if (dc7Var2 != null) {
                        i2 = dc7Var2.k.date;
                        boolean c4 = dc7Var2.c4();
                        TLRPC.Message message3 = v4bVar3.E2.k;
                        if (message3 != null) {
                            aec aecVar2 = message3.action;
                            if (aecVar2 instanceof ugc) {
                                ugc ugcVar2 = (ugc) aecVar2;
                                ukc ukcVar = ugcVar2.peer;
                                long n2 = ukcVar != null ? gj3.n(ukcVar) : c4 ? dc7.E0(message3) : e;
                                ukc ukcVar2 = ugcVar2.from_id;
                                n = ukcVar2 != null ? gj3.n(ukcVar2) : c4 ? e : dc7.E0(v4bVar3.E2.k);
                                j = 2666000;
                                j2 = ugcVar2.convert_stars;
                                long j7 = n2;
                                j3 = e;
                                j4 = j7;
                            }
                        }
                    } else {
                        j = 2666000;
                        voc vocVar2 = v4bVar3.C2;
                        if (vocVar2 != null) {
                            i2 = vocVar2.date;
                            n = ((vocVar2.flags & 2) == 0 || vocVar2.name_hidden) ? 2666000L : gj3.n(vocVar2.from_id);
                            j2 = v4bVar3.C2.convert_stars;
                            j3 = e;
                            j4 = v4bVar3.R1;
                        }
                    }
                    int max = Math.max(1, (((int) mk7.w1(v4bVar3.a).r4.N3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(v4bVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v4bVar3.K0, v4bVar3.getContext());
                    String M0 = fj6.M0(2131750104, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = nm.X2(fj6.G(max, "Gift2ConvertText2", (faf.C(n) || n == j) ? fj6.M0(2131744369, null) : gj3.s(n), fj6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j4;
                    final long j9 = j3;
                    final long j10 = j2;
                    alertDialog$Builder.j(fj6.M0(2131750111, null), new re() { // from class: t2b
                        @Override // re
                        public final void u(ze zeVar2, int i8) {
                            v4b v4bVar4 = v4b.this;
                            w9c w9cVar = t12;
                            long j11 = j8;
                            long j12 = j9;
                            long j13 = j10;
                            v4bVar4.getClass();
                            ze zeVar3 = new ze(3, null, a.b);
                            zeVar3.r(500L);
                            w7e w7eVar = new w7e();
                            w7eVar.stargift = w9cVar;
                            ConnectionsManager.getInstance(v4bVar4.a).sendRequest(w7eVar, new l1b(v4bVar4, zeVar3, j11, j12, j13));
                        }
                    });
                    nu8.z(null, 2131752532, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                to2[] to2VarArr = v4bVar.x3;
                w61 w61Var4 = v4bVar.e2;
                if (v4bVar.c3.b == 1 && !v4bVar.L) {
                    w9c t13 = v4bVar.t1();
                    dc7 dc7Var3 = v4bVar.E2;
                    if (dc7Var3 != null) {
                        aec aecVar3 = dc7Var3.k.action;
                        if (aecVar3 instanceof ugc) {
                            ugc ugcVar3 = (ugc) aecVar3;
                            long j11 = ugcVar3.upgrade_stars;
                            str2 = ugcVar3.prepaid_upgrade_hash;
                            if (j11 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    } else {
                        voc vocVar3 = v4bVar.C2;
                        if (vocVar3 != null) {
                            long j12 = vocVar3.upgrade_stars;
                            str2 = vocVar3.prepaid_upgrade_hash;
                            if (j12 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(v4bVar.a).getCurrentTime();
                    if (v4bVar.u3 != null) {
                        for (int i8 = 0; i8 < v4bVar.u3.size(); i8++) {
                            btcVar = (btc) v4bVar.u3.get(i8);
                            if (btcVar.date >= currentTime2) {
                                i3 = i8;
                                if (v4bVar.w3 != null) {
                                    for (int i9 = 0; i9 < v4bVar.w3.invoice.prices.size(); i9++) {
                                        j5 += v4bVar.w3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j13 = j5;
                                if (i3 > 0 && !v4bVar.v3) {
                                    v4bVar.v3 = true;
                                    if (v4bVar.u3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            v4bVar.u3.remove(0);
                                        }
                                    }
                                    n8e n8eVar = new n8e();
                                    if (TextUtils.isEmpty(str2)) {
                                        m7c m7cVar = new m7c();
                                        m7cVar.hash = str2;
                                        m7cVar.peer = mk7.w1(v4bVar.a).n1(v4bVar.R1);
                                        n8eVar.invoice = m7cVar;
                                    } else {
                                        p7c p7cVar = new p7c();
                                        p7cVar.keep_original_details = v4bVar.t2.a.q;
                                        p7cVar.stargift = t13;
                                        n8eVar.invoice = p7cVar;
                                    }
                                    u = ny0.u(v4bVar.K0, false);
                                    if (u != null) {
                                        d0c d0cVar = new d0c();
                                        n8eVar.theme_params = d0cVar;
                                        d0cVar.data = u.toString();
                                    }
                                    ConnectionsManager.getInstance(v4bVar.a).sendRequest(n8eVar, new u2b(v4bVar, b4));
                                }
                                if (z3) {
                                    w61Var4.i(l9b.c1(fj6.a0(null, null, 2131749743, Long.valueOf(j13)), 1.13f, to2VarArr), true, true);
                                } else {
                                    w61Var4.i(l9b.c1(fj6.a0(null, null, 2131749944, Long.valueOf(j13)), 1.13f, to2VarArr), true, true);
                                }
                                t4bVar = v4bVar.n2;
                                if (t4bVar != null) {
                                    t4bVar.U0(j13);
                                }
                                if (btcVar == null) {
                                    int i11 = btcVar.date - currentTime2;
                                    String h0 = i11 < 86400 ? nm.h0(i11, false, true) : fj6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    uo uoVar = w61Var4.e;
                                    uoVar.E = false;
                                    uoVar.F = true;
                                    uoVar.G = true;
                                    uoVar.H = false;
                                    uoVar.I = false;
                                    w61Var4.g(fj6.a0(null, null, 2131749742, h0), true);
                                    nm.i3(v4bVar.y3, 1000L);
                                    break;
                                } else {
                                    w61Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    btcVar = null;
                    i3 = -1;
                    if (v4bVar.w3 != null) {
                    }
                    long j132 = j5;
                    if (i3 > 0) {
                        v4bVar.v3 = true;
                        if (v4bVar.u3 != null) {
                        }
                        n8e n8eVar2 = new n8e();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = ny0.u(v4bVar.K0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(v4bVar.a).sendRequest(n8eVar2, new u2b(v4bVar, b4));
                    }
                    if (z3) {
                    }
                    t4bVar = v4bVar.n2;
                    if (t4bVar != null) {
                    }
                    if (btcVar == null) {
                    }
                }
                break;
            case 16:
                v4bVar.onBackPressed();
                break;
            case 17:
                voc vocVar4 = v4bVar.C2;
                if (vocVar4.unsaved) {
                    vocVar4.unsaved = false;
                    x6b C2 = h7b.v(v4bVar.a, false).C(v4bVar.R1, false);
                    if (C2 != null) {
                        voc vocVar5 = v4bVar.C2;
                        C2.n(vocVar5, vocVar5.unsaved);
                    }
                    s9e s9eVar2 = new s9e();
                    s9eVar2.stargift = v4bVar.t1();
                    s9eVar2.unsave = v4bVar.C2.unsaved;
                    ConnectionsManager.getInstance(v4bVar.a).sendRequest(s9eVar2, null, 64);
                }
                voc vocVar6 = v4bVar.C2;
                boolean z6 = vocVar6.pinned_to_top;
                if (((y6b) v4bVar.D2).r(vocVar6, !z6, false)) {
                    new k49(v4bVar.getContext(), v4bVar.R1, v4bVar.C2, v4bVar.K0, new m1b(v4bVar, b3)).show();
                    break;
                } else if (z6) {
                    eu2.v(null, 2131749746, v4bVar.i(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    v4bVar.i().I(R.raw.ic_pin, fj6.M0(2131749953, null), fj6.M0(2131749954, null)).j();
                    break;
                }
            case 18:
                v4bVar.f2();
                break;
            case 19:
                v4bVar.W1();
                break;
            case 20:
                v4bVar.V1();
                break;
            case 21:
                v4bVar.X1();
                break;
            case 22:
                long p1 = v4bVar.p1();
                if (p1 != 0) {
                    v4bVar.Y1(p1);
                    break;
                }
                break;
            case 23:
                v4b v4bVar4 = this.b;
                w9c t14 = v4bVar4.t1();
                if (t14 != null) {
                    long e2 = t9f.h(v4bVar4.a).e();
                    dc7 dc7Var4 = v4bVar4.E2;
                    if (dc7Var4 != null && (message2 = dc7Var4.k) != null) {
                        aec aecVar4 = message2.action;
                        if (aecVar4 instanceof ugc) {
                            ukc ukcVar3 = ((ugc) aecVar4).peer;
                            if (ukcVar3 != null) {
                                e2 = gj3.n(ukcVar3);
                            }
                            long j14 = e2;
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, v4bVar4.K0, v4bVar4.getContext());
                            String M02 = fj6.M0(2131750096, null);
                            ze zeVar2 = alertDialog$Builder2.a;
                            zeVar2.V = M02;
                            zeVar2.X = fj6.M0(2131750095, null);
                            alertDialog$Builder2.j(fj6.M0(2131751521, null), new hu0((Object) v4bVar4, (Object) t14, j14, (byte) 9));
                            alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (v4bVar4.C2 != null) {
                        e2 = v4bVar4.R1;
                        long j142 = e2;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, v4bVar4.K0, v4bVar4.getContext());
                        String M022 = fj6.M0(2131750096, null);
                        ze zeVar22 = alertDialog$Builder22.a;
                        zeVar22.V = M022;
                        zeVar22.X = fj6.M0(2131750095, null);
                        alertDialog$Builder22.j(fj6.M0(2131751521, null), new hu0((Object) v4bVar4, (Object) t14, j142, (byte) 9));
                        alertDialog$Builder22.g(fj6.M0(2131752532, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                v4bVar.T1(true);
                break;
            case 25:
                v4bVar.Q1();
                break;
            case 26:
                v4bVar.N1();
                break;
            case 27:
                v4bVar.y2();
                break;
            case 28:
                v4bVar.w2();
                break;
            default:
                v4bVar.dismiss();
                e T2 = LaunchActivity.T();
                TL_stars.TL_starGiftUnique A1 = v4bVar.A1();
                if (T2 != null && A1 != null) {
                    an3 an3Var = new an3(sh4.k(4, "onlySelect", "dialogsType", true));
                    an3Var.H2 = new ue8(v4bVar, A1, an3Var, b2);
                    T2.presentFragment(an3Var);
                    break;
                }
                break;
        }
    }
}
