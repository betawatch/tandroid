// default package

import android.content.Context;
import android.os.Bundle;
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
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class axa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0b b;

    public /* synthetic */ axa(p0b p0bVar, byte b) {
        this.a = b;
        this.b = p0bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x01ec, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01d9, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01ee, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0221  */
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
        wza wzaVar;
        String str;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        r2b C;
        TLRPC.Message message;
        long j;
        int i2;
        long n;
        long j2;
        long j3;
        String str2;
        boolean z3;
        TL_stars.StarGiftUpgradePrice starGiftUpgradePrice;
        int i3;
        n0b n0bVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 1;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                l0b l0bVar = p0bVar.W1;
                a61 a61Var = p0bVar.b2;
                xza xzaVar = p0bVar.G2.h;
                ImageReceiver imageReceiver = (xzaVar == null || (wzaVar = xzaVar.c) == null) ? null : ((zza) wzaVar).d;
                af0 af0Var = l0bVar.d[0];
                if (imageReceiver != null && af0Var != null && af0Var.getImageReceiver() != null) {
                    k79 y = imageReceiver.y();
                    k79 y2 = af0Var.getImageReceiver().y();
                    if (y2 != null) {
                        if (y != null) {
                            y2.P(false, y.p());
                        }
                    } else if (y != null) {
                        imageReceiver.f();
                        af0Var.setImageDrawable(y);
                    }
                }
                l0bVar.b.setAlpha(1.0f);
                l0bVar.c.setAlpha(0.0f);
                if (!p0bVar.i2 || p0bVar.Q1 == null || p0bVar.x2 == null || p0bVar.r1() < 0 || p0bVar.x2.b(p0bVar.r1()) < 0) {
                    a61Var.setFilled(true);
                    a61Var.i(of6.M0(2131747545, null), true, true);
                    a61Var.g(null, true);
                    a61Var.setOnClickListener(new ywa(p0bVar, (byte) 10));
                    break;
                } else {
                    a61Var.setFilled(false);
                    int b4 = p0bVar.x2.b(p0bVar.r1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) of6.M0(2131749793, null));
                    Object obj = p0bVar.x2.get(b4);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new om(document, a61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    a61Var.i(spannableStringBuilder, r5, r5);
                    a61Var.g(null, r5);
                    a61Var.setOnClickListener(new zwa(p0bVar, b4, r5));
                    break;
                }
                break;
            case 1:
                if (p0bVar.m1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(p0bVar.m1().title);
                    sb.append(" #");
                    str = my6.m(p0bVar.m1().num, ',', sb);
                } else {
                    str = "";
                }
                t31 I = p0bVar.j().I(R.raw.gift_upgrade, of6.M0(2131749787, null), ol.T2(of6.a0(null, null, 2131749788, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                lm4 lm4Var = p0bVar.R1;
                if (lm4Var != null) {
                    lm4Var.c(true);
                    break;
                }
                break;
            case 2:
                p0bVar.j1.z0(((p0b) p0bVar.K2.d).J2.length - 1);
                break;
            case 3:
                p0bVar.dismiss();
                break;
            case 4:
                if (p0bVar.m3 != null) {
                    long j4 = 0;
                    for (int i4 = 0; i4 < p0bVar.m3.invoice.prices.size(); i4++) {
                        j4 += p0bVar.m3.invoice.prices.get(i4).amount;
                    }
                    Context context = p0bVar.getContext();
                    ArrayList arrayList = p0bVar.j3;
                    rtb rtbVar = p0bVar.H0;
                    n0b n0bVar2 = new n0b(context, rtbVar);
                    n0bVar2.R1 = arrayList;
                    float f = n0bVar2.s0 / ol.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(n0bVar2.getContext(), R.drawable.star, 0, 0, rtbVar);
                    n0bVar2.S1 = limitPreviewView;
                    limitPreviewView.setTranslationY(-ol.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = sye.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = n0bVar2.O1;
                    linearLayout.addView(limitPreviewView, s);
                    n0bVar2.T0(j4);
                    int i5 = wtb.G6;
                    TextView b5 = t6f.b(context, 20.0f, i5, true, null);
                    cn9.q(b5, 17, null, 2131749806);
                    n0bVar2.setTitle(of6.M0(2131749806, null));
                    linearLayout.addView(b5, sye.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b6 = t6f.b(context, 14.0f, i5, false, null);
                    cn9.q(b6, 17, null, 2131749807);
                    linearLayout.addView(b6, sye.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(n0bVar2.a).getCurrentTime();
                    dpb dpbVar = new dpb(context, rtbVar);
                    boolean z4 = false;
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        if (currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i)).date)) {
                            Date date = new Date(r9.date * 1000);
                            dpbVar.g(of6.D0().o0().format(date) + ", " + of6.D0().p0().format(date), e5b.b1(false, "⭐️ ".concat(of6.E((int) r9.upgrade_stars, ',')), 0.8f, null), null, null);
                            z4 = true;
                        }
                    }
                    if (!z4) {
                        int size = arrayList.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj2 = arrayList.get(i7);
                            i7++;
                            TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2 = (TL_stars.StarGiftUpgradePrice) obj2;
                            Date date2 = new Date(starGiftUpgradePrice2.date * 1000);
                            dpbVar.g(of6.D0().o0().format(date2) + ", " + of6.D0().p0().format(date2), e5b.b1(false, "⭐️ ".concat(of6.E((int) starGiftUpgradePrice2.upgrade_stars, ',')), 0.8f, null), null, null);
                        }
                    }
                    float f2 = f + 14.0f;
                    linearLayout.addView(dpbVar, sye.s(-1, -2, 7, f2, 16.0f, f2, 15.0f));
                    TextView b7 = t6f.b(context, 12.0f, wtb.y6, false, null);
                    cn9.q(b7, 17, null, 2131749809);
                    linearLayout.addView(b7, sye.t(-1, -2, 17, 32, 0, 32, 15));
                    float f3 = n0bVar2.s0 / ol.p;
                    FrameLayout frameLayout = new FrameLayout(n0bVar2.getContext());
                    n0bVar2.P1 = frameLayout;
                    uub.h(wtb.h5, n0bVar2.H0, frameLayout);
                    View view = new View(n0bVar2.getContext());
                    uub.h(wtb.d7, n0bVar2.H0, view);
                    n0bVar2.P1.addView(view, sye.a(-1.0f, 1.0f / ol.p, 55));
                    a61 a61Var2 = new a61(n0bVar2.H0, n0bVar2.getContext(), true);
                    n0bVar2.Q1 = a61Var2;
                    float f4 = f3 + 16.0f;
                    n0bVar2.P1.addView(a61Var2, sye.d(-1, 48.0f, ds7.D1, f4, 16.0f, f4, 16.0f));
                    n0bVar2.b.addView(n0bVar2.P1, sye.e(-1, -2, 87));
                    lc9 lc9Var = n0bVar2.j1;
                    lc9Var.setPadding(lc9Var.getPaddingLeft(), lc9Var.getPaddingTop(), lc9Var.getPaddingRight(), ol.M(80.0f) + lc9Var.getPaddingBottom());
                    n0bVar2.Q1.i(p0b.f2(of6.M0(2131743529, null)), false, true);
                    n0bVar2.Q1.setOnClickListener(new fya(n0bVar2, (byte) 3));
                    p0bVar.h2 = n0bVar2;
                    n0bVar2.show();
                    break;
                }
                break;
            case 5:
                p0bVar.dismiss();
                break;
            case 6:
                new cq8((e) new ov0(p0bVar, (byte) 13), 12, false).show();
                break;
            case 7:
                zy8 zy8Var = p0bVar.e3;
                if (zy8Var != null) {
                    zy8Var.run();
                }
                p0bVar.dismiss();
                break;
            case 8:
                new qh5(p0bVar.getContext()).show();
                break;
            case 9:
                zy8 zy8Var2 = p0bVar.e3;
                if (zy8Var2 != null) {
                    zy8Var2.run();
                }
                p0bVar.dismiss();
                break;
            case 10:
                Bundle bundle = new Bundle();
                long j5 = p0bVar.O1;
                if (j5 >= 0) {
                    bundle.putLong("user_id", j5);
                } else {
                    bundle.putLong("chat_id", -j5);
                }
                if (j5 == xgc.h(p0bVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                p0b.b2(new ProfileActivity(bundle, null));
                break;
            case 11:
                zy8 zy8Var3 = p0bVar.e3;
                if (zy8Var3 != null) {
                    zy8Var3.run();
                }
                p0bVar.dismiss();
                break;
            case 12:
                p0b p0bVar2 = this.b;
                a61 a61Var3 = p0bVar2.b2;
                if (!a61Var3.R) {
                    TL_stars.InputSavedStarGift p1 = p0bVar2.p1();
                    s87 s87Var = p0bVar2.y2;
                    if (s87Var == null || (message = s87Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = p0bVar2.w2;
                        if (savedStarGift != null) {
                            z = !savedStarGift.unsaved;
                            document2 = savedStarGift.gift.getDocument();
                        }
                    } else {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                            z = tL_messageActionStarGift.saved;
                            document2 = tL_messageActionStarGift.gift.getDocument();
                        } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                            z = tL_messageActionStarGiftUnique.saved;
                            document2 = tL_messageActionStarGiftUnique.gift.getDocument();
                        }
                    }
                    boolean z5 = z;
                    TLRPC.Document document3 = document2;
                    a61Var3.setLoading(true);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.unsave = z5;
                    savestargift.stargift = p1;
                    if (p0bVar2.w2 == null || (C = b3b.v(p0bVar2.a, false).C(p0bVar2.O1, false)) == null) {
                        z2 = false;
                    } else {
                        C.m(p0bVar2.w2, savestargift.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(p0bVar2.a).sendRequest(savestargift, new t47(p0bVar2, z2, document3, z5, savestargift));
                    break;
                }
                break;
            case 13:
                p0bVar.b2.setLoading(false);
                p0bVar.u2(0, true, null);
                break;
            case 14:
                final p0b p0bVar3 = this.b;
                final long e = xgc.h(p0bVar3.a).e();
                final TL_stars.InputSavedStarGift p12 = p0bVar3.p1();
                if (p12 != null) {
                    s87 s87Var2 = p0bVar3.y2;
                    if (s87Var2 != null) {
                        i2 = s87Var2.k.date;
                        boolean O3 = s87Var2.O3();
                        TLRPC.Message message3 = p0bVar3.y2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                j3 = peer != null ? uh3.n(peer) : O3 ? s87.B0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? uh3.n(peer2) : O3 ? e : s87.B0(p0bVar3.y2.k);
                                j = 2666000;
                                j2 = tL_messageActionStarGift2.convert_stars;
                            }
                        }
                    } else {
                        j = 2666000;
                        TL_stars.SavedStarGift savedStarGift2 = p0bVar3.w2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : uh3.n(savedStarGift2.from_id);
                            j2 = p0bVar3.w2.convert_stars;
                            j3 = p0bVar3.O1;
                        }
                    }
                    long j6 = n;
                    final long j7 = j3;
                    int max = Math.max(1, (((int) yg7.s1(p0bVar3.a).l4.F3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(p0bVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, p0bVar3.H0, p0bVar3.getContext());
                    String M0 = of6.M0(2131750177, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = ol.T2(of6.G(max, "Gift2ConvertText2", (lhc.C(j6) || j6 == j) ? of6.M0(2131744592, null) : uh3.s(j6), of6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j2;
                    alertDialog$Builder.j(of6.M0(2131750184, null), new md() { // from class: oya
                        @Override // md
                        public final void n(pd pdVar2, int i8) {
                            p0b p0bVar4 = p0b.this;
                            TL_stars.InputSavedStarGift inputSavedStarGift = p12;
                            long j9 = j7;
                            long j10 = e;
                            long j11 = j8;
                            p0bVar4.getClass();
                            pd pdVar3 = new pd(3, null, a.b);
                            pdVar3.q(500L);
                            TL_stars.convertStarGift convertstargift = new TL_stars.convertStarGift();
                            convertstargift.stargift = inputSavedStarGift;
                            ConnectionsManager.getInstance(p0bVar4.a).sendRequest(convertstargift, new qxa(p0bVar4, pdVar3, j9, j10, j11));
                        }
                    });
                    np8.y(null, 2131752562, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                mo2[] mo2VarArr = p0bVar.n3;
                a61 a61Var4 = p0bVar.b2;
                if (p0bVar.S2.b == 1 && !p0bVar.I) {
                    TL_stars.InputSavedStarGift p13 = p0bVar.p1();
                    s87 s87Var3 = p0bVar.y2;
                    if (s87Var3 != null) {
                        TLRPC.MessageAction messageAction3 = s87Var3.k.action;
                        if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction3;
                            long j9 = tL_messageActionStarGift3.upgrade_stars;
                            str2 = tL_messageActionStarGift3.prepaid_upgrade_hash;
                            if (j9 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    } else {
                        TL_stars.SavedStarGift savedStarGift3 = p0bVar.w2;
                        if (savedStarGift3 != null) {
                            long j10 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j10 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(p0bVar.a).getCurrentTime();
                    long j11 = 0;
                    if (p0bVar.k3 != null) {
                        for (int i8 = 0; i8 < p0bVar.k3.size(); i8++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) p0bVar.k3.get(i8);
                            if (starGiftUpgradePrice.date >= currentTime2) {
                                i3 = i8;
                                if (p0bVar.m3 != null) {
                                    for (int i9 = 0; i9 < p0bVar.m3.invoice.prices.size(); i9++) {
                                        j11 += p0bVar.m3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j12 = j11;
                                if (i3 > 0 && !p0bVar.l3) {
                                    p0bVar.l3 = true;
                                    if (p0bVar.k3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            p0bVar.k3.remove(0);
                                        }
                                    }
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = yg7.s1(p0bVar.a).j1(p0bVar.O1);
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = p0bVar.n2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = p13;
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = ux0.u(p0bVar.H0, false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                        tL_payments_getPaymentForm.flags |= 1;
                                    }
                                    ConnectionsManager.getInstance(p0bVar.a).sendRequest(tL_payments_getPaymentForm, new qya(p0bVar, b3));
                                }
                                if (z3) {
                                    a61Var4.i(e5b.U0(of6.a0(null, null, 2131749815, Long.valueOf(j12)), 1.13f, mo2VarArr), true, true);
                                } else {
                                    a61Var4.i(e5b.U0(of6.a0(null, null, 2131750017, Long.valueOf(j12)), 1.13f, mo2VarArr), true, true);
                                }
                                n0bVar = p0bVar.h2;
                                if (n0bVar != null) {
                                    n0bVar.T0(j12);
                                }
                                if (starGiftUpgradePrice == null) {
                                    int i11 = starGiftUpgradePrice.date - currentTime2;
                                    String h0 = i11 < 86400 ? ol.h0(i11, false, true) : of6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    tn tnVar = a61Var4.e;
                                    tnVar.E = false;
                                    tnVar.F = true;
                                    tnVar.G = true;
                                    tnVar.H = false;
                                    tnVar.I = false;
                                    a61Var4.g(of6.a0(null, null, 2131749814, h0), true);
                                    ol.e3(p0bVar.o3, 1000L);
                                    break;
                                } else {
                                    a61Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    i3 = -1;
                    if (p0bVar.m3 != null) {
                    }
                    long j122 = j11;
                    if (i3 > 0) {
                        p0bVar.l3 = true;
                        if (p0bVar.k3 != null) {
                        }
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = ux0.u(p0bVar.H0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(p0bVar.a).sendRequest(tL_payments_getPaymentForm2, new qya(p0bVar, b3));
                    }
                    if (z3) {
                    }
                    n0bVar = p0bVar.h2;
                    if (n0bVar != null) {
                    }
                    if (starGiftUpgradePrice == null) {
                    }
                }
                break;
            case 16:
                p0bVar.onBackPressed();
                break;
            case 17:
                TL_stars.SavedStarGift savedStarGift4 = p0bVar.w2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    r2b C2 = b3b.v(p0bVar.a, false).C(p0bVar.O1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = p0bVar.w2;
                        C2.m(savedStarGift5, savedStarGift5.unsaved);
                    }
                    TL_stars.saveStarGift savestargift2 = new TL_stars.saveStarGift();
                    savestargift2.stargift = p0bVar.p1();
                    savestargift2.unsave = p0bVar.w2.unsaved;
                    ConnectionsManager.getInstance(p0bVar.a).sendRequest(savestargift2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = p0bVar.w2;
                boolean z6 = savedStarGift6.pinned_to_top;
                if (((s2b) p0bVar.x2).q(savedStarGift6, !z6, false)) {
                    new mz8(p0bVar.getContext(), p0bVar.O1, p0bVar.w2, p0bVar.H0, new vg0(p0bVar, (byte) 7)).show();
                    break;
                } else if (z6) {
                    wt2.v(null, 2131749818, p0bVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    p0bVar.j().I(R.raw.ic_pin, of6.M0(2131750026, null), of6.M0(2131750027, null)).j();
                    break;
                }
            case 18:
                p0bVar.a2();
                break;
            case 19:
                p0bVar.R1();
                break;
            case 20:
                p0bVar.Q1();
                break;
            case 21:
                p0bVar.S1();
                break;
            case 22:
                long l1 = p0bVar.l1();
                if (l1 != 0) {
                    p0bVar.T1(l1);
                    break;
                }
                break;
            case 23:
                p0b p0bVar4 = this.b;
                TL_stars.InputSavedStarGift p14 = p0bVar4.p1();
                if (p14 != null) {
                    long e2 = xgc.h(p0bVar4.a).e();
                    s87 s87Var4 = p0bVar4.y2;
                    if (s87Var4 != null && (message2 = s87Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = uh3.n(peer3);
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, p0bVar4.H0, p0bVar4.getContext());
                            String M02 = of6.M0(2131750169, null);
                            pd pdVar2 = alertDialog$Builder2.a;
                            pdVar2.S = M02;
                            pdVar2.U = of6.M0(2131750168, null);
                            alertDialog$Builder2.j(of6.M0(2131751555, null), new nt0((Object) p0bVar4, (Object) p14, e2, (byte) 9));
                            alertDialog$Builder2.g(of6.M0(2131752562, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (p0bVar4.w2 != null) {
                        e2 = p0bVar4.O1;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, p0bVar4.H0, p0bVar4.getContext());
                        String M022 = of6.M0(2131750169, null);
                        pd pdVar22 = alertDialog$Builder22.a;
                        pdVar22.S = M022;
                        pdVar22.U = of6.M0(2131750168, null);
                        alertDialog$Builder22.j(of6.M0(2131751555, null), new nt0((Object) p0bVar4, (Object) p14, e2, (byte) 9));
                        alertDialog$Builder22.g(of6.M0(2131752562, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                p0bVar.O1(true);
                break;
            case 25:
                p0bVar.L1();
                break;
            case 26:
                p0bVar.I1();
                break;
            case 27:
                TL_stars.TL_starGiftUnique v1 = p0bVar.v1();
                new ly7(p0bVar.a, uh3.n(v1.owner_id), new axa(p0bVar, b2), p0bVar.H0, p0bVar.getContext(), v1).show();
                break;
            case 28:
                TL_stars.TL_starGiftUnique v12 = p0bVar.v1();
                new wz4(p0bVar.a, uh3.n(v12.owner_id), new axa(p0bVar, (byte) 5), p0bVar.H0, p0bVar.getContext(), v12).show();
                break;
            default:
                p0bVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique v13 = p0bVar.v1();
                if (S != null && v13 != null) {
                    rl3 rl3Var = new rl3(ig4.j(4, "onlySelect", "dialogsType", true));
                    rl3Var.E2 = new n98((Object) p0bVar, (Object) v13, (Object) rl3Var, (byte) 14);
                    S.presentFragment(rl3Var);
                    break;
                }
                break;
        }
    }
}
