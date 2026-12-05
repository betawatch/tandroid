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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2b b;

    public /* synthetic */ pya(d2b d2bVar, byte b) {
        this.a = b;
        this.b = d2bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x01eb, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01d8, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01ed, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0220  */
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
        k1b k1bVar;
        String str;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        e4b C;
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
        b2b b2bVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 1;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                z1b z1bVar = d2bVar.W1;
                b61 b61Var = d2bVar.b2;
                l1b l1bVar = d2bVar.G2.h;
                ImageReceiver imageReceiver = (l1bVar == null || (k1bVar = l1bVar.c) == null) ? null : ((n1b) k1bVar).d;
                bf0 bf0Var = z1bVar.d[0];
                if (imageReceiver != null && bf0Var != null && bf0Var.getImageReceiver() != null) {
                    u89 y = imageReceiver.y();
                    u89 y2 = bf0Var.getImageReceiver().y();
                    if (y2 != null) {
                        if (y != null) {
                            y2.P(false, y.p());
                        }
                    } else if (y != null) {
                        imageReceiver.f();
                        bf0Var.setImageDrawable(y);
                    }
                }
                z1bVar.b.setAlpha(1.0f);
                z1bVar.c.setAlpha(0.0f);
                if (!d2bVar.i2 || d2bVar.Q1 == null || d2bVar.x2 == null || d2bVar.r1() < 0 || d2bVar.x2.b(d2bVar.r1()) < 0) {
                    b61Var.setFilled(true);
                    b61Var.i(ag6.M0(2131747505, null), true, true);
                    b61Var.g(null, true);
                    b61Var.setOnClickListener(new nya(d2bVar, (byte) 10));
                    break;
                } else {
                    b61Var.setFilled(false);
                    int b3 = d2bVar.x2.b(d2bVar.r1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ag6.M0(2131749793, null));
                    Object obj = d2bVar.x2.get(b3);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new pm(document, b61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    b61Var.i(spannableStringBuilder, r5, r5);
                    b61Var.g(null, r5);
                    b61Var.setOnClickListener(new oya(d2bVar, b3, r5));
                    break;
                }
                break;
            case 1:
                if (d2bVar.m1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(d2bVar.m1().title);
                    sb.append(" #");
                    str = wx6.m(d2bVar.m1().num, ',', sb);
                } else {
                    str = "";
                }
                u31 I = d2bVar.j().I(R.raw.gift_upgrade, ag6.M0(2131749787, null), pl.U2(ag6.a0(null, null, 2131749788, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                vm4 vm4Var = d2bVar.R1;
                if (vm4Var != null) {
                    vm4Var.c(true);
                    break;
                }
                break;
            case 2:
                d2bVar.j1.z0(((d2b) d2bVar.K2.d).J2.length - 1);
                break;
            case 3:
                d2bVar.dismiss();
                break;
            case 4:
                if (d2bVar.m3 != null) {
                    long j4 = 0;
                    for (int i4 = 0; i4 < d2bVar.m3.invoice.prices.size(); i4++) {
                        j4 += d2bVar.m3.invoice.prices.get(i4).amount;
                    }
                    Context context = d2bVar.getContext();
                    ArrayList arrayList = d2bVar.j3;
                    hvb hvbVar = d2bVar.H0;
                    b2b b2bVar2 = new b2b(context, hvbVar);
                    b2bVar2.R1 = arrayList;
                    float f = b2bVar2.s0 / pl.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(b2bVar2.getContext(), R.drawable.star, 0, 0, hvbVar);
                    b2bVar2.S1 = limitPreviewView;
                    limitPreviewView.setTranslationY(-pl.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = j0f.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = b2bVar2.O1;
                    linearLayout.addView(limitPreviewView, s);
                    b2bVar2.T0(j4);
                    int i5 = lvb.G6;
                    TextView b4 = n8f.b(context, 20.0f, i5, true, null);
                    io9.p(b4, 17, null, 2131749806);
                    b2bVar2.setTitle(ag6.M0(2131749806, null));
                    linearLayout.addView(b4, j0f.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b5 = n8f.b(context, 14.0f, i5, false, null);
                    io9.p(b5, 17, null, 2131749807);
                    linearLayout.addView(b5, j0f.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(b2bVar2.a).getCurrentTime();
                    rqb rqbVar = new rqb(context, hvbVar);
                    boolean z4 = false;
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        if (currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i)).date)) {
                            Date date = new Date(r9.date * 1000);
                            rqbVar.g(ag6.D0().o0().format(date) + ", " + ag6.D0().p0().format(date), t6b.b1(false, "⭐️ ".concat(ag6.E((int) r9.upgrade_stars, ',')), 0.8f, null), null, null);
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
                            rqbVar.g(ag6.D0().o0().format(date2) + ", " + ag6.D0().p0().format(date2), t6b.b1(false, "⭐️ ".concat(ag6.E((int) starGiftUpgradePrice2.upgrade_stars, ',')), 0.8f, null), null, null);
                        }
                    }
                    float f2 = f + 14.0f;
                    linearLayout.addView(rqbVar, j0f.s(-1, -2, 7, f2, 16.0f, f2, 15.0f));
                    TextView b6 = n8f.b(context, 12.0f, lvb.y6, false, null);
                    io9.p(b6, 17, null, 2131749809);
                    linearLayout.addView(b6, j0f.t(-1, -2, 17, 32, 0, 32, 15));
                    float f3 = b2bVar2.s0 / pl.p;
                    FrameLayout frameLayout = new FrameLayout(b2bVar2.getContext());
                    b2bVar2.P1 = frameLayout;
                    jwb.h(lvb.h5, b2bVar2.H0, frameLayout);
                    View view = new View(b2bVar2.getContext());
                    jwb.h(lvb.d7, b2bVar2.H0, view);
                    b2bVar2.P1.addView(view, j0f.a(-1.0f, 1.0f / pl.p, 55));
                    b61 b61Var2 = new b61(b2bVar2.H0, b2bVar2.getContext(), true);
                    b2bVar2.Q1 = b61Var2;
                    float f4 = f3 + 16.0f;
                    b2bVar2.P1.addView(b61Var2, j0f.d(-1, 48.0f, rt7.D1, f4, 16.0f, f4, 16.0f));
                    b2bVar2.b.addView(b2bVar2.P1, j0f.e(-1, -2, 87));
                    td9 td9Var = b2bVar2.j1;
                    td9Var.setPadding(td9Var.getPaddingLeft(), td9Var.getPaddingTop(), td9Var.getPaddingRight(), pl.M(80.0f) + td9Var.getPaddingBottom());
                    b2bVar2.Q1.i(d2b.f2(ag6.M0(2131743484, null)), false, true);
                    b2bVar2.Q1.setOnClickListener(new dya(b2bVar2, (byte) 4));
                    d2bVar.h2 = b2bVar2;
                    b2bVar2.show();
                    break;
                }
                break;
            case 5:
                d2bVar.dismiss();
                break;
            case 6:
                new mr8((e) new pv0(d2bVar, (byte) 13), 12, false).show();
                break;
            case 7:
                i09 i09Var = d2bVar.e3;
                if (i09Var != null) {
                    i09Var.run();
                }
                d2bVar.dismiss();
                break;
            case 8:
                new ai5(d2bVar.getContext()).show();
                break;
            case 9:
                i09 i09Var2 = d2bVar.e3;
                if (i09Var2 != null) {
                    i09Var2.run();
                }
                d2bVar.dismiss();
                break;
            case 10:
                Bundle bundle = new Bundle();
                long j5 = d2bVar.O1;
                if (j5 >= 0) {
                    bundle.putLong("user_id", j5);
                } else {
                    bundle.putLong("chat_id", -j5);
                }
                if (j5 == nic.h(d2bVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                d2b.b2(new ProfileActivity(bundle, null));
                break;
            case 11:
                i09 i09Var3 = d2bVar.e3;
                if (i09Var3 != null) {
                    i09Var3.run();
                }
                d2bVar.dismiss();
                break;
            case 12:
                d2b d2bVar2 = this.b;
                b61 b61Var3 = d2bVar2.b2;
                if (!b61Var3.R) {
                    TL_stars.InputSavedStarGift p1 = d2bVar2.p1();
                    e97 e97Var = d2bVar2.y2;
                    if (e97Var == null || (message = e97Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = d2bVar2.w2;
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
                    b61Var3.setLoading(true);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.unsave = z5;
                    savestargift.stargift = p1;
                    if (d2bVar2.w2 == null || (C = o4b.v(d2bVar2.a, false).C(d2bVar2.O1, false)) == null) {
                        z2 = false;
                    } else {
                        C.n(d2bVar2.w2, savestargift.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(d2bVar2.a).sendRequest(savestargift, new f57(d2bVar2, z2, document3, z5, savestargift));
                    break;
                }
                break;
            case 13:
                d2bVar.b2.setLoading(false);
                d2bVar.u2(0, true, null);
                break;
            case 14:
                final d2b d2bVar3 = this.b;
                final long e = nic.h(d2bVar3.a).e();
                final TL_stars.InputSavedStarGift p12 = d2bVar3.p1();
                if (p12 != null) {
                    e97 e97Var2 = d2bVar3.y2;
                    if (e97Var2 != null) {
                        i2 = e97Var2.k.date;
                        boolean P3 = e97Var2.P3();
                        TLRPC.Message message3 = d2bVar3.y2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                j3 = peer != null ? uh3.n(peer) : P3 ? e97.B0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? uh3.n(peer2) : P3 ? e : e97.B0(d2bVar3.y2.k);
                                j = 2666000;
                                j2 = tL_messageActionStarGift2.convert_stars;
                            }
                        }
                    } else {
                        j = 2666000;
                        TL_stars.SavedStarGift savedStarGift2 = d2bVar3.w2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : uh3.n(savedStarGift2.from_id);
                            j2 = d2bVar3.w2.convert_stars;
                            j3 = d2bVar3.O1;
                        }
                    }
                    long j6 = n;
                    final long j7 = j3;
                    int max = Math.max(1, (((int) kh7.s1(d2bVar3.a).n4.G3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(d2bVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d2bVar3.H0, d2bVar3.getContext());
                    String M0 = ag6.M0(2131750177, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = pl.U2(ag6.G(max, "Gift2ConvertText2", (bjc.C(j6) || j6 == j) ? ag6.M0(2131744547, null) : uh3.s(j6), ag6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j2;
                    alertDialog$Builder.j(ag6.M0(2131750184, null), new nd() { // from class: c0b
                        @Override // nd
                        public final void n(qd qdVar2, int i8) {
                            d2b d2bVar4 = d2b.this;
                            TL_stars.InputSavedStarGift inputSavedStarGift = p12;
                            long j9 = j7;
                            long j10 = e;
                            long j11 = j8;
                            d2bVar4.getClass();
                            qd qdVar3 = new qd(3, null, a.b);
                            qdVar3.q(500L);
                            TL_stars.convertStarGift convertstargift = new TL_stars.convertStarGift();
                            convertstargift.stargift = inputSavedStarGift;
                            ConnectionsManager.getInstance(d2bVar4.a).sendRequest(convertstargift, new fza(d2bVar4, qdVar3, j9, j10, j11));
                        }
                    });
                    xq8.y(null, 2131752562, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                no2[] no2VarArr = d2bVar.n3;
                b61 b61Var4 = d2bVar.b2;
                if (d2bVar.S2.b == 1 && !d2bVar.I) {
                    TL_stars.InputSavedStarGift p13 = d2bVar.p1();
                    e97 e97Var3 = d2bVar.y2;
                    if (e97Var3 != null) {
                        TLRPC.MessageAction messageAction3 = e97Var3.k.action;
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
                        TL_stars.SavedStarGift savedStarGift3 = d2bVar.w2;
                        if (savedStarGift3 != null) {
                            long j10 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j10 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(d2bVar.a).getCurrentTime();
                    long j11 = 0;
                    if (d2bVar.k3 != null) {
                        for (int i8 = 0; i8 < d2bVar.k3.size(); i8++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) d2bVar.k3.get(i8);
                            if (starGiftUpgradePrice.date >= currentTime2) {
                                i3 = i8;
                                if (d2bVar.m3 != null) {
                                    for (int i9 = 0; i9 < d2bVar.m3.invoice.prices.size(); i9++) {
                                        j11 += d2bVar.m3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j12 = j11;
                                if (i3 > 0 && !d2bVar.l3) {
                                    d2bVar.l3 = true;
                                    if (d2bVar.k3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            d2bVar.k3.remove(0);
                                        }
                                    }
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = kh7.s1(d2bVar.a).j1(d2bVar.O1);
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = d2bVar.n2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = p13;
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = vx0.u(d2bVar.H0, false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                        tL_payments_getPaymentForm.flags |= 1;
                                    }
                                    ConnectionsManager.getInstance(d2bVar.a).sendRequest(tL_payments_getPaymentForm, new e0b(d2bVar, b2));
                                }
                                if (z3) {
                                    b61Var4.i(t6b.U0(ag6.a0(null, null, 2131749815, Long.valueOf(j12)), 1.13f, no2VarArr), true, true);
                                } else {
                                    b61Var4.i(t6b.U0(ag6.a0(null, null, 2131750017, Long.valueOf(j12)), 1.13f, no2VarArr), true, true);
                                }
                                b2bVar = d2bVar.h2;
                                if (b2bVar != null) {
                                    b2bVar.T0(j12);
                                }
                                if (starGiftUpgradePrice == null) {
                                    int i11 = starGiftUpgradePrice.date - currentTime2;
                                    String h0 = i11 < 86400 ? pl.h0(i11, false, true) : ag6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    un unVar = b61Var4.e;
                                    unVar.E = false;
                                    unVar.F = true;
                                    unVar.G = true;
                                    unVar.H = false;
                                    unVar.I = false;
                                    b61Var4.g(ag6.a0(null, null, 2131749814, h0), true);
                                    pl.f3(d2bVar.o3, 1000L);
                                    break;
                                } else {
                                    b61Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    i3 = -1;
                    if (d2bVar.m3 != null) {
                    }
                    long j122 = j11;
                    if (i3 > 0) {
                        d2bVar.l3 = true;
                        if (d2bVar.k3 != null) {
                        }
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = vx0.u(d2bVar.H0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(d2bVar.a).sendRequest(tL_payments_getPaymentForm2, new e0b(d2bVar, b2));
                    }
                    if (z3) {
                    }
                    b2bVar = d2bVar.h2;
                    if (b2bVar != null) {
                    }
                    if (starGiftUpgradePrice == null) {
                    }
                }
                break;
            case 16:
                d2bVar.onBackPressed();
                break;
            case 17:
                TL_stars.SavedStarGift savedStarGift4 = d2bVar.w2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    e4b C2 = o4b.v(d2bVar.a, false).C(d2bVar.O1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = d2bVar.w2;
                        C2.n(savedStarGift5, savedStarGift5.unsaved);
                    }
                    TL_stars.saveStarGift savestargift2 = new TL_stars.saveStarGift();
                    savestargift2.stargift = d2bVar.p1();
                    savestargift2.unsave = d2bVar.w2.unsaved;
                    ConnectionsManager.getInstance(d2bVar.a).sendRequest(savestargift2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = d2bVar.w2;
                boolean z6 = savedStarGift6.pinned_to_top;
                if (((f4b) d2bVar.x2).r(savedStarGift6, !z6, false)) {
                    new v09(d2bVar.getContext(), d2bVar.O1, d2bVar.w2, d2bVar.H0, new wg0(d2bVar, (byte) 7)).show();
                    break;
                } else if (z6) {
                    zt2.u(null, 2131749818, d2bVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    d2bVar.j().I(R.raw.ic_pin, ag6.M0(2131750026, null), ag6.M0(2131750027, null)).j();
                    break;
                }
            case 18:
                d2bVar.a2();
                break;
            case 19:
                d2bVar.R1();
                break;
            case 20:
                d2bVar.Q1();
                break;
            case 21:
                d2bVar.S1();
                break;
            case 22:
                long l1 = d2bVar.l1();
                if (l1 != 0) {
                    d2bVar.T1(l1);
                    break;
                }
                break;
            case 23:
                d2b d2bVar4 = this.b;
                TL_stars.InputSavedStarGift p14 = d2bVar4.p1();
                if (p14 != null) {
                    long e2 = nic.h(d2bVar4.a).e();
                    e97 e97Var4 = d2bVar4.y2;
                    if (e97Var4 != null && (message2 = e97Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = uh3.n(peer3);
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, d2bVar4.H0, d2bVar4.getContext());
                            String M02 = ag6.M0(2131750169, null);
                            qd qdVar2 = alertDialog$Builder2.a;
                            qdVar2.S = M02;
                            qdVar2.U = ag6.M0(2131750168, null);
                            alertDialog$Builder2.j(ag6.M0(2131751555, null), new ot0((Object) d2bVar4, (Object) p14, e2, (byte) 9));
                            alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (d2bVar4.w2 != null) {
                        e2 = d2bVar4.O1;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, d2bVar4.H0, d2bVar4.getContext());
                        String M022 = ag6.M0(2131750169, null);
                        qd qdVar22 = alertDialog$Builder22.a;
                        qdVar22.S = M022;
                        qdVar22.U = ag6.M0(2131750168, null);
                        alertDialog$Builder22.j(ag6.M0(2131751555, null), new ot0((Object) d2bVar4, (Object) p14, e2, (byte) 9));
                        alertDialog$Builder22.g(ag6.M0(2131752562, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                d2bVar.O1(true);
                break;
            case 25:
                d2bVar.L1();
                break;
            case 26:
                d2bVar.I1();
                break;
            case 27:
                TL_stars.TL_starGiftUnique v1 = d2bVar.v1();
                new uz7(d2bVar.a, uh3.n(v1.owner_id), new pya(d2bVar, (byte) 3), d2bVar.H0, d2bVar.getContext(), v1).show();
                break;
            case 28:
                TL_stars.TL_starGiftUnique v12 = d2bVar.v1();
                new g05(d2bVar.a, uh3.n(v12.owner_id), new pya(d2bVar, (byte) 5), d2bVar.H0, d2bVar.getContext(), v12).show();
                break;
            default:
                d2bVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique v13 = d2bVar.v1();
                if (S != null && v13 != null) {
                    rl3 rl3Var = new rl3(tg4.j(4, "onlySelect", "dialogsType", true));
                    rl3Var.E2 = new wa8((Object) d2bVar, (Object) v13, (Object) rl3Var, (byte) 14);
                    S.presentFragment(rl3Var);
                    break;
                }
                break;
        }
    }
}
