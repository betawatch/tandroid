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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;

    public /* synthetic */ dva(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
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
        zxa zxaVar;
        String str;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        t0b C;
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
        qya qyaVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 1;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                oya oyaVar = syaVar.a2;
                d51 d51Var = syaVar.f2;
                aya ayaVar = syaVar.K2.h;
                ImageReceiver imageReceiver = (ayaVar == null || (zxaVar = ayaVar.c) == null) ? null : ((cya) zxaVar).d;
                de0 de0Var = oyaVar.d[0];
                if (imageReceiver != null && de0Var != null && de0Var.getImageReceiver() != null) {
                    p59 y = imageReceiver.y();
                    p59 y2 = de0Var.getImageReceiver().y();
                    if (y2 != null) {
                        if (y != null) {
                            y2.O(false, y.o());
                        }
                    } else if (y != null) {
                        imageReceiver.f();
                        de0Var.setImageDrawable(y);
                    }
                }
                oyaVar.b.setAlpha(1.0f);
                oyaVar.c.setAlpha(0.0f);
                if (!syaVar.m2 || syaVar.U1 == null || syaVar.B2 == null || syaVar.x1() < 0 || syaVar.B2.b(syaVar.x1()) < 0) {
                    d51Var.setFilled(true);
                    d51Var.i(xd6.M0(2131747550, null), true, true);
                    d51Var.g(null, true);
                    d51Var.setOnClickListener(new bva(syaVar, (byte) 10));
                    break;
                } else {
                    d51Var.setFilled(false);
                    int b4 = syaVar.B2.b(syaVar.x1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) xd6.M0(2131749793, null));
                    Object obj = syaVar.B2.get(b4);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new hm(document, d51Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    d51Var.i(spannableStringBuilder, r5, r5);
                    d51Var.g(null, r5);
                    d51Var.setOnClickListener(new cva(syaVar, b4, r5));
                    break;
                }
                break;
            case 1:
                if (syaVar.s1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(syaVar.s1().title);
                    sb.append(" #");
                    str = uv6.m(syaVar.s1().num, ',', sb);
                } else {
                    str = "";
                }
                w21 I = syaVar.j().I(R.raw.gift_upgrade, xd6.M0(2131749787, null), hl.T2(xd6.a0(null, null, 2131749788, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                uk4 uk4Var = syaVar.V1;
                if (uk4Var != null) {
                    uk4Var.c(true);
                    break;
                }
                break;
            case 2:
                syaVar.n1.y0(((sya) syaVar.O2.d).N2.length - 1);
                break;
            case 3:
                syaVar.dismiss();
                break;
            case 4:
                if (syaVar.q3 != null) {
                    long j4 = 0;
                    for (int i4 = 0; i4 < syaVar.q3.invoice.prices.size(); i4++) {
                        j4 += syaVar.q3.invoice.prices.get(i4).amount;
                    }
                    Context context = syaVar.getContext();
                    ArrayList arrayList = syaVar.n3;
                    trb trbVar = syaVar.J0;
                    qya qyaVar2 = new qya(context, trbVar);
                    qyaVar2.V1 = arrayList;
                    float f = qyaVar2.u0 / hl.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(qyaVar2.getContext(), R.drawable.star, 0, 0, trbVar);
                    qyaVar2.W1 = limitPreviewView;
                    limitPreviewView.setTranslationY(-hl.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = rwe.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = qyaVar2.S1;
                    linearLayout.addView(limitPreviewView, s);
                    qyaVar2.Z0(j4);
                    int i5 = xrb.G6;
                    TextView b5 = r4f.b(context, 20.0f, i5, true, null);
                    jl9.p(b5, 17, null, 2131749806);
                    qyaVar2.setTitle(xd6.M0(2131749806, null));
                    linearLayout.addView(b5, rwe.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b6 = r4f.b(context, 14.0f, i5, false, null);
                    jl9.p(b6, 17, null, 2131749807);
                    linearLayout.addView(b6, rwe.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(qyaVar2.a).getCurrentTime();
                    fnb fnbVar = new fnb(context, trbVar);
                    boolean z4 = false;
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        if (currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i)).date)) {
                            Date date = new Date(r9.date * 1000);
                            fnbVar.g(xd6.D0().o0().format(date) + ", " + xd6.D0().p0().format(date), h3b.a1(false, "⭐️ ".concat(xd6.E((int) r9.upgrade_stars, ',')), 0.8f, null), null, null);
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
                            fnbVar.g(xd6.D0().o0().format(date2) + ", " + xd6.D0().p0().format(date2), h3b.a1(false, "⭐️ ".concat(xd6.E((int) starGiftUpgradePrice2.upgrade_stars, ',')), 0.8f, null), null, null);
                        }
                    }
                    float f2 = f + 14.0f;
                    linearLayout.addView(fnbVar, rwe.s(-1, -2, 7, f2, 16.0f, f2, 15.0f));
                    TextView b7 = r4f.b(context, 12.0f, xrb.y6, false, null);
                    jl9.p(b7, 17, null, 2131749809);
                    linearLayout.addView(b7, rwe.t(-1, -2, 17, 32, 0, 32, 15));
                    float f3 = qyaVar2.u0 / hl.p;
                    FrameLayout frameLayout = new FrameLayout(qyaVar2.getContext());
                    qyaVar2.T1 = frameLayout;
                    vsb.h(xrb.h5, qyaVar2.J0, frameLayout);
                    View view = new View(qyaVar2.getContext());
                    vsb.h(xrb.d7, qyaVar2.J0, view);
                    qyaVar2.T1.addView(view, rwe.a(-1.0f, 1.0f / hl.p, 55));
                    d51 d51Var2 = new d51(qyaVar2.J0, qyaVar2.getContext(), true);
                    qyaVar2.U1 = d51Var2;
                    float f4 = f3 + 16.0f;
                    qyaVar2.T1.addView(d51Var2, rwe.d(-1, 48.0f, lq7.D1, f4, 16.0f, f4, 16.0f));
                    qyaVar2.b.addView(qyaVar2.T1, rwe.e(-1, -2, 87));
                    ra9 ra9Var = qyaVar2.n1;
                    ra9Var.setPadding(ra9Var.getPaddingLeft(), ra9Var.getPaddingTop(), ra9Var.getPaddingRight(), hl.M(80.0f) + ra9Var.getPaddingBottom());
                    qyaVar2.U1.i(sya.l2(xd6.M0(2131743535, null)), false, true);
                    qyaVar2.U1.setOnClickListener(new iwa(qyaVar2, (byte) 3));
                    syaVar.l2 = qyaVar2;
                    qyaVar2.show();
                    break;
                }
                break;
            case 5:
                syaVar.dismiss();
                break;
            case 6:
                new io8((e) new qu0(syaVar, (byte) 13), 12, false).show();
                break;
            case 7:
                fx8 fx8Var = syaVar.i3;
                if (fx8Var != null) {
                    fx8Var.run();
                }
                syaVar.dismiss();
                break;
            case 8:
                new zf5(syaVar.getContext()).show();
                break;
            case 9:
                fx8 fx8Var2 = syaVar.i3;
                if (fx8Var2 != null) {
                    fx8Var2.run();
                }
                syaVar.dismiss();
                break;
            case 10:
                Bundle bundle = new Bundle();
                long j5 = syaVar.S1;
                if (j5 >= 0) {
                    bundle.putLong("user_id", j5);
                } else {
                    bundle.putLong("chat_id", -j5);
                }
                if (j5 == wec.h(syaVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                sya.h2(new ProfileActivity(bundle, null));
                break;
            case 11:
                fx8 fx8Var3 = syaVar.i3;
                if (fx8Var3 != null) {
                    fx8Var3.run();
                }
                syaVar.dismiss();
                break;
            case 12:
                sya syaVar2 = this.b;
                d51 d51Var3 = syaVar2.f2;
                if (!d51Var3.R) {
                    TL_stars.InputSavedStarGift v1 = syaVar2.v1();
                    a77 a77Var = syaVar2.C2;
                    if (a77Var == null || (message = a77Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = syaVar2.A2;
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
                    d51Var3.setLoading(true);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.unsave = z5;
                    savestargift.stargift = v1;
                    if (syaVar2.A2 == null || (C = e1b.v(syaVar2.a, false).C(syaVar2.S1, false)) == null) {
                        z2 = false;
                    } else {
                        C.m(syaVar2.A2, savestargift.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(syaVar2.a).sendRequest(savestargift, new c37(syaVar2, z2, document3, z5, savestargift));
                    break;
                }
                break;
            case 13:
                syaVar.f2.setLoading(false);
                syaVar.A2(0, true, null);
                break;
            case 14:
                final sya syaVar3 = this.b;
                final long e = wec.h(syaVar3.a).e();
                final TL_stars.InputSavedStarGift v12 = syaVar3.v1();
                if (v12 != null) {
                    a77 a77Var2 = syaVar3.C2;
                    if (a77Var2 != null) {
                        i2 = a77Var2.k.date;
                        boolean O3 = a77Var2.O3();
                        TLRPC.Message message3 = syaVar3.C2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                j3 = peer != null ? ig3.n(peer) : O3 ? a77.B0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? ig3.n(peer2) : O3 ? e : a77.B0(syaVar3.C2.k);
                                j = 2666000;
                                j2 = tL_messageActionStarGift2.convert_stars;
                            }
                        }
                    } else {
                        j = 2666000;
                        TL_stars.SavedStarGift savedStarGift2 = syaVar3.A2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : ig3.n(savedStarGift2.from_id);
                            j2 = syaVar3.A2.convert_stars;
                            j3 = syaVar3.S1;
                        }
                    }
                    long j6 = n;
                    final long j7 = j3;
                    int max = Math.max(1, (((int) ef7.s1(syaVar3.a).l4.E3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(syaVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, syaVar3.J0, syaVar3.getContext());
                    String M0 = xd6.M0(2131750177, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M0;
                    idVar.U = hl.T2(xd6.G(max, "Gift2ConvertText2", (jfc.C(j6) || j6 == j) ? xd6.M0(2131744598, null) : ig3.s(j6), xd6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j2;
                    alertDialog$Builder.j(xd6.M0(2131750184, null), new fd() { // from class: rwa
                        @Override // fd
                        public final void u(id idVar2, int i8) {
                            sya syaVar4 = sya.this;
                            TL_stars.InputSavedStarGift inputSavedStarGift = v12;
                            long j9 = j7;
                            long j10 = e;
                            long j11 = j8;
                            syaVar4.getClass();
                            id idVar3 = new id(3, null, a.b);
                            idVar3.q(500L);
                            TL_stars.convertStarGift convertstargift = new TL_stars.convertStarGift();
                            convertstargift.stargift = inputSavedStarGift;
                            ConnectionsManager.getInstance(syaVar4.a).sendRequest(convertstargift, new tva(syaVar4, idVar3, j9, j10, j11));
                        }
                    });
                    tn8.y(null, 2131752562, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                gn2[] gn2VarArr = syaVar.r3;
                d51 d51Var4 = syaVar.f2;
                if (syaVar.W2.b == 1 && !syaVar.J) {
                    TL_stars.InputSavedStarGift v13 = syaVar.v1();
                    a77 a77Var3 = syaVar.C2;
                    if (a77Var3 != null) {
                        TLRPC.MessageAction messageAction3 = a77Var3.k.action;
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
                        TL_stars.SavedStarGift savedStarGift3 = syaVar.A2;
                        if (savedStarGift3 != null) {
                            long j10 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j10 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(syaVar.a).getCurrentTime();
                    long j11 = 0;
                    if (syaVar.o3 != null) {
                        for (int i8 = 0; i8 < syaVar.o3.size(); i8++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) syaVar.o3.get(i8);
                            if (starGiftUpgradePrice.date >= currentTime2) {
                                i3 = i8;
                                if (syaVar.q3 != null) {
                                    for (int i9 = 0; i9 < syaVar.q3.invoice.prices.size(); i9++) {
                                        j11 += syaVar.q3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j12 = j11;
                                if (i3 > 0 && !syaVar.p3) {
                                    syaVar.p3 = true;
                                    if (syaVar.o3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            syaVar.o3.remove(0);
                                        }
                                    }
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ef7.s1(syaVar.a).j1(syaVar.S1);
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = syaVar.r2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = v13;
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = xw0.u(syaVar.J0, false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                        tL_payments_getPaymentForm.flags |= 1;
                                    }
                                    ConnectionsManager.getInstance(syaVar.a).sendRequest(tL_payments_getPaymentForm, new twa(syaVar, b3));
                                }
                                if (z3) {
                                    d51Var4.i(h3b.T0(xd6.a0(null, null, 2131749815, Long.valueOf(j12)), 1.13f, gn2VarArr), true, true);
                                } else {
                                    d51Var4.i(h3b.T0(xd6.a0(null, null, 2131750017, Long.valueOf(j12)), 1.13f, gn2VarArr), true, true);
                                }
                                qyaVar = syaVar.l2;
                                if (qyaVar != null) {
                                    qyaVar.Z0(j12);
                                }
                                if (starGiftUpgradePrice == null) {
                                    int i11 = starGiftUpgradePrice.date - currentTime2;
                                    String h0 = i11 < 86400 ? hl.h0(i11, false, true) : xd6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    hn hnVar = d51Var4.e;
                                    hnVar.E = false;
                                    hnVar.F = true;
                                    hnVar.G = true;
                                    hnVar.H = false;
                                    hnVar.I = false;
                                    d51Var4.g(xd6.a0(null, null, 2131749814, h0), true);
                                    hl.e3(syaVar.s3, 1000L);
                                    break;
                                } else {
                                    d51Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    i3 = -1;
                    if (syaVar.q3 != null) {
                    }
                    long j122 = j11;
                    if (i3 > 0) {
                        syaVar.p3 = true;
                        if (syaVar.o3 != null) {
                        }
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = xw0.u(syaVar.J0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(syaVar.a).sendRequest(tL_payments_getPaymentForm2, new twa(syaVar, b3));
                    }
                    if (z3) {
                    }
                    qyaVar = syaVar.l2;
                    if (qyaVar != null) {
                    }
                    if (starGiftUpgradePrice == null) {
                    }
                }
                break;
            case 16:
                syaVar.onBackPressed();
                break;
            case 17:
                TL_stars.SavedStarGift savedStarGift4 = syaVar.A2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    t0b C2 = e1b.v(syaVar.a, false).C(syaVar.S1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = syaVar.A2;
                        C2.m(savedStarGift5, savedStarGift5.unsaved);
                    }
                    TL_stars.saveStarGift savestargift2 = new TL_stars.saveStarGift();
                    savestargift2.stargift = syaVar.v1();
                    savestargift2.unsave = syaVar.A2.unsaved;
                    ConnectionsManager.getInstance(syaVar.a).sendRequest(savestargift2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = syaVar.A2;
                boolean z6 = savedStarGift6.pinned_to_top;
                if (((v0b) syaVar.B2).q(savedStarGift6, !z6, false)) {
                    new sx8(syaVar.getContext(), syaVar.S1, syaVar.A2, syaVar.J0, new yf0(syaVar, (byte) 6)).show();
                    break;
                } else if (z6) {
                    ls2.u(null, 2131749818, syaVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    syaVar.j().I(R.raw.ic_pin, xd6.M0(2131750026, null), xd6.M0(2131750027, null)).j();
                    break;
                }
            case 18:
                syaVar.g2();
                break;
            case 19:
                syaVar.X1();
                break;
            case 20:
                syaVar.W1();
                break;
            case 21:
                syaVar.Y1();
                break;
            case 22:
                long r1 = syaVar.r1();
                if (r1 != 0) {
                    syaVar.Z1(r1);
                    break;
                }
                break;
            case 23:
                sya syaVar4 = this.b;
                TL_stars.InputSavedStarGift v14 = syaVar4.v1();
                if (v14 != null) {
                    long e2 = wec.h(syaVar4.a).e();
                    a77 a77Var4 = syaVar4.C2;
                    if (a77Var4 != null && (message2 = a77Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = ig3.n(peer3);
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, syaVar4.J0, syaVar4.getContext());
                            String M02 = xd6.M0(2131750169, null);
                            id idVar2 = alertDialog$Builder2.a;
                            idVar2.S = M02;
                            idVar2.U = xd6.M0(2131750168, null);
                            alertDialog$Builder2.j(xd6.M0(2131751555, null), new ps0((Object) syaVar4, (Object) v14, e2, (byte) 9));
                            alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (syaVar4.A2 != null) {
                        e2 = syaVar4.S1;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, syaVar4.J0, syaVar4.getContext());
                        String M022 = xd6.M0(2131750169, null);
                        id idVar22 = alertDialog$Builder22.a;
                        idVar22.S = M022;
                        idVar22.U = xd6.M0(2131750168, null);
                        alertDialog$Builder22.j(xd6.M0(2131751555, null), new ps0((Object) syaVar4, (Object) v14, e2, (byte) 9));
                        alertDialog$Builder22.g(xd6.M0(2131752562, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                syaVar.U1(true);
                break;
            case 25:
                syaVar.R1();
                break;
            case 26:
                syaVar.O1();
                break;
            case 27:
                TL_stars.TL_starGiftUnique B1 = syaVar.B1();
                new rw7(syaVar.a, ig3.n(B1.owner_id), new dva(syaVar, b2), syaVar.J0, syaVar.getContext(), B1).show();
                break;
            case 28:
                TL_stars.TL_starGiftUnique B12 = syaVar.B1();
                new gy4(syaVar.a, ig3.n(B12.owner_id), new dva(syaVar, (byte) 5), syaVar.J0, syaVar.getContext(), B12).show();
                break;
            default:
                syaVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique B13 = syaVar.B1();
                if (S != null && B13 != null) {
                    gk3 gk3Var = new gk3(se4.j(4, "onlySelect", "dialogsType", true));
                    gk3Var.E2 = new u78((Object) syaVar, (Object) B13, (Object) gk3Var, (byte) 14);
                    S.presentFragment(gk3Var);
                    break;
                }
                break;
        }
    }
}
