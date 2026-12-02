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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;

    public /* synthetic */ bxa(q0b q0bVar, byte b) {
        this.a = b;
        this.b = q0bVar;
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
        xza xzaVar;
        String str;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        s2b C;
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
        o0b o0bVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 1;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                m0b m0bVar = q0bVar.W1;
                a61 a61Var = q0bVar.b2;
                yza yzaVar = q0bVar.G2.h;
                ImageReceiver imageReceiver = (yzaVar == null || (xzaVar = yzaVar.c) == null) ? null : ((a0b) xzaVar).d;
                af0 af0Var = m0bVar.d[0];
                if (imageReceiver != null && af0Var != null && af0Var.getImageReceiver() != null) {
                    l79 y = imageReceiver.y();
                    l79 y2 = af0Var.getImageReceiver().y();
                    if (y2 != null) {
                        if (y != null) {
                            y2.O(false, y.o());
                        }
                    } else if (y != null) {
                        imageReceiver.f();
                        af0Var.setImageDrawable(y);
                    }
                }
                m0bVar.b.setAlpha(1.0f);
                m0bVar.c.setAlpha(0.0f);
                if (!q0bVar.i2 || q0bVar.Q1 == null || q0bVar.x2 == null || q0bVar.r1() < 0 || q0bVar.x2.b(q0bVar.r1()) < 0) {
                    a61Var.setFilled(true);
                    a61Var.i(pf6.M0(2131747545, null), true, true);
                    a61Var.g(null, true);
                    a61Var.setOnClickListener(new zwa(q0bVar, (byte) 10));
                    break;
                } else {
                    a61Var.setFilled(false);
                    int b4 = q0bVar.x2.b(q0bVar.r1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) pf6.M0(2131749793, null));
                    Object obj = q0bVar.x2.get(b4);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new om(document, a61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    a61Var.i(spannableStringBuilder, r5, r5);
                    a61Var.g(null, r5);
                    a61Var.setOnClickListener(new axa(q0bVar, b4, r5));
                    break;
                }
                break;
            case 1:
                if (q0bVar.m1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(q0bVar.m1().title);
                    sb.append(" #");
                    str = ny6.m(q0bVar.m1().num, ',', sb);
                } else {
                    str = "";
                }
                t31 I = q0bVar.j().I(R.raw.gift_upgrade, pf6.M0(2131749787, null), ol.T2(pf6.a0(null, null, 2131749788, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                mm4 mm4Var = q0bVar.R1;
                if (mm4Var != null) {
                    mm4Var.c(true);
                    break;
                }
                break;
            case 2:
                q0bVar.j1.z0(((q0b) q0bVar.K2.d).J2.length - 1);
                break;
            case 3:
                q0bVar.dismiss();
                break;
            case 4:
                if (q0bVar.m3 != null) {
                    long j4 = 0;
                    for (int i4 = 0; i4 < q0bVar.m3.invoice.prices.size(); i4++) {
                        j4 += q0bVar.m3.invoice.prices.get(i4).amount;
                    }
                    Context context = q0bVar.getContext();
                    ArrayList arrayList = q0bVar.j3;
                    stb stbVar = q0bVar.H0;
                    o0b o0bVar2 = new o0b(context, stbVar);
                    o0bVar2.R1 = arrayList;
                    float f = o0bVar2.s0 / ol.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(o0bVar2.getContext(), R.drawable.star, 0, 0, stbVar);
                    o0bVar2.S1 = limitPreviewView;
                    limitPreviewView.setTranslationY(-ol.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = tye.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = o0bVar2.O1;
                    linearLayout.addView(limitPreviewView, s);
                    o0bVar2.T0(j4);
                    int i5 = xtb.G6;
                    TextView b5 = u6f.b(context, 20.0f, i5, true, null);
                    dn9.q(b5, 17, null, 2131749806);
                    o0bVar2.setTitle(pf6.M0(2131749806, null));
                    linearLayout.addView(b5, tye.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b6 = u6f.b(context, 14.0f, i5, false, null);
                    dn9.q(b6, 17, null, 2131749807);
                    linearLayout.addView(b6, tye.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(o0bVar2.a).getCurrentTime();
                    epb epbVar = new epb(context, stbVar);
                    boolean z4 = false;
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        if (currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i)).date)) {
                            Date date = new Date(r9.date * 1000);
                            epbVar.g(pf6.D0().o0().format(date) + ", " + pf6.D0().p0().format(date), f5b.b1(false, "⭐️ ".concat(pf6.E((int) r9.upgrade_stars, ',')), 0.8f, null), null, null);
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
                            epbVar.g(pf6.D0().o0().format(date2) + ", " + pf6.D0().p0().format(date2), f5b.b1(false, "⭐️ ".concat(pf6.E((int) starGiftUpgradePrice2.upgrade_stars, ',')), 0.8f, null), null, null);
                        }
                    }
                    float f2 = f + 14.0f;
                    linearLayout.addView(epbVar, tye.s(-1, -2, 7, f2, 16.0f, f2, 15.0f));
                    TextView b7 = u6f.b(context, 12.0f, xtb.y6, false, null);
                    dn9.q(b7, 17, null, 2131749809);
                    linearLayout.addView(b7, tye.t(-1, -2, 17, 32, 0, 32, 15));
                    float f3 = o0bVar2.s0 / ol.p;
                    FrameLayout frameLayout = new FrameLayout(o0bVar2.getContext());
                    o0bVar2.P1 = frameLayout;
                    vub.h(xtb.h5, o0bVar2.H0, frameLayout);
                    View view = new View(o0bVar2.getContext());
                    vub.h(xtb.d7, o0bVar2.H0, view);
                    o0bVar2.P1.addView(view, tye.a(-1.0f, 1.0f / ol.p, 55));
                    a61 a61Var2 = new a61(o0bVar2.H0, o0bVar2.getContext(), true);
                    o0bVar2.Q1 = a61Var2;
                    float f4 = f3 + 16.0f;
                    o0bVar2.P1.addView(a61Var2, tye.d(-1, 48.0f, es7.D1, f4, 16.0f, f4, 16.0f));
                    o0bVar2.b.addView(o0bVar2.P1, tye.e(-1, -2, 87));
                    mc9 mc9Var = o0bVar2.j1;
                    mc9Var.setPadding(mc9Var.getPaddingLeft(), mc9Var.getPaddingTop(), mc9Var.getPaddingRight(), ol.M(80.0f) + mc9Var.getPaddingBottom());
                    o0bVar2.Q1.i(q0b.f2(pf6.M0(2131743529, null)), false, true);
                    o0bVar2.Q1.setOnClickListener(new gya(o0bVar2, (byte) 3));
                    q0bVar.h2 = o0bVar2;
                    o0bVar2.show();
                    break;
                }
                break;
            case 5:
                q0bVar.dismiss();
                break;
            case 6:
                new dq8((e) new ov0(q0bVar, (byte) 13), 12, false).show();
                break;
            case 7:
                az8 az8Var = q0bVar.e3;
                if (az8Var != null) {
                    az8Var.run();
                }
                q0bVar.dismiss();
                break;
            case 8:
                new rh5(q0bVar.getContext()).show();
                break;
            case 9:
                az8 az8Var2 = q0bVar.e3;
                if (az8Var2 != null) {
                    az8Var2.run();
                }
                q0bVar.dismiss();
                break;
            case 10:
                Bundle bundle = new Bundle();
                long j5 = q0bVar.O1;
                if (j5 >= 0) {
                    bundle.putLong("user_id", j5);
                } else {
                    bundle.putLong("chat_id", -j5);
                }
                if (j5 == ygc.h(q0bVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                q0b.b2(new ProfileActivity(bundle, null));
                break;
            case 11:
                az8 az8Var3 = q0bVar.e3;
                if (az8Var3 != null) {
                    az8Var3.run();
                }
                q0bVar.dismiss();
                break;
            case 12:
                q0b q0bVar2 = this.b;
                a61 a61Var3 = q0bVar2.b2;
                if (!a61Var3.R) {
                    TL_stars.InputSavedStarGift p1 = q0bVar2.p1();
                    t87 t87Var = q0bVar2.y2;
                    if (t87Var == null || (message = t87Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = q0bVar2.w2;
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
                    if (q0bVar2.w2 == null || (C = c3b.v(q0bVar2.a, false).C(q0bVar2.O1, false)) == null) {
                        z2 = false;
                    } else {
                        C.m(q0bVar2.w2, savestargift.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(q0bVar2.a).sendRequest(savestargift, new u47(q0bVar2, z2, document3, z5, savestargift));
                    break;
                }
                break;
            case 13:
                q0bVar.b2.setLoading(false);
                q0bVar.u2(0, true, null);
                break;
            case 14:
                final q0b q0bVar3 = this.b;
                final long e = ygc.h(q0bVar3.a).e();
                final TL_stars.InputSavedStarGift p12 = q0bVar3.p1();
                if (p12 != null) {
                    t87 t87Var2 = q0bVar3.y2;
                    if (t87Var2 != null) {
                        i2 = t87Var2.k.date;
                        boolean O3 = t87Var2.O3();
                        TLRPC.Message message3 = q0bVar3.y2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                j3 = peer != null ? uh3.n(peer) : O3 ? t87.B0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? uh3.n(peer2) : O3 ? e : t87.B0(q0bVar3.y2.k);
                                j = 2666000;
                                j2 = tL_messageActionStarGift2.convert_stars;
                            }
                        }
                    } else {
                        j = 2666000;
                        TL_stars.SavedStarGift savedStarGift2 = q0bVar3.w2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : uh3.n(savedStarGift2.from_id);
                            j2 = q0bVar3.w2.convert_stars;
                            j3 = q0bVar3.O1;
                        }
                    }
                    long j6 = n;
                    final long j7 = j3;
                    int max = Math.max(1, (((int) zg7.s1(q0bVar3.a).l4.E3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(q0bVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, q0bVar3.H0, q0bVar3.getContext());
                    String M0 = pf6.M0(2131750177, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = ol.T2(pf6.G(max, "Gift2ConvertText2", (mhc.C(j6) || j6 == j) ? pf6.M0(2131744592, null) : uh3.s(j6), pf6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j2;
                    alertDialog$Builder.j(pf6.M0(2131750184, null), new md() { // from class: pya
                        @Override // md
                        public final void n(pd pdVar2, int i8) {
                            q0b q0bVar4 = q0b.this;
                            TL_stars.InputSavedStarGift inputSavedStarGift = p12;
                            long j9 = j7;
                            long j10 = e;
                            long j11 = j8;
                            q0bVar4.getClass();
                            pd pdVar3 = new pd(3, null, a.b);
                            pdVar3.q(500L);
                            TL_stars.convertStarGift convertstargift = new TL_stars.convertStarGift();
                            convertstargift.stargift = inputSavedStarGift;
                            ConnectionsManager.getInstance(q0bVar4.a).sendRequest(convertstargift, new rxa(q0bVar4, pdVar3, j9, j10, j11));
                        }
                    });
                    op8.y(null, 2131752562, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                mo2[] mo2VarArr = q0bVar.n3;
                a61 a61Var4 = q0bVar.b2;
                if (q0bVar.S2.b == 1 && !q0bVar.I) {
                    TL_stars.InputSavedStarGift p13 = q0bVar.p1();
                    t87 t87Var3 = q0bVar.y2;
                    if (t87Var3 != null) {
                        TLRPC.MessageAction messageAction3 = t87Var3.k.action;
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
                        TL_stars.SavedStarGift savedStarGift3 = q0bVar.w2;
                        if (savedStarGift3 != null) {
                            long j10 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j10 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(q0bVar.a).getCurrentTime();
                    long j11 = 0;
                    if (q0bVar.k3 != null) {
                        for (int i8 = 0; i8 < q0bVar.k3.size(); i8++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) q0bVar.k3.get(i8);
                            if (starGiftUpgradePrice.date >= currentTime2) {
                                i3 = i8;
                                if (q0bVar.m3 != null) {
                                    for (int i9 = 0; i9 < q0bVar.m3.invoice.prices.size(); i9++) {
                                        j11 += q0bVar.m3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j12 = j11;
                                if (i3 > 0 && !q0bVar.l3) {
                                    q0bVar.l3 = true;
                                    if (q0bVar.k3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            q0bVar.k3.remove(0);
                                        }
                                    }
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = zg7.s1(q0bVar.a).j1(q0bVar.O1);
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = q0bVar.n2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = p13;
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = ux0.u(q0bVar.H0, false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                        tL_payments_getPaymentForm.flags |= 1;
                                    }
                                    ConnectionsManager.getInstance(q0bVar.a).sendRequest(tL_payments_getPaymentForm, new rya(q0bVar, b3));
                                }
                                if (z3) {
                                    a61Var4.i(f5b.U0(pf6.a0(null, null, 2131749815, Long.valueOf(j12)), 1.13f, mo2VarArr), true, true);
                                } else {
                                    a61Var4.i(f5b.U0(pf6.a0(null, null, 2131750017, Long.valueOf(j12)), 1.13f, mo2VarArr), true, true);
                                }
                                o0bVar = q0bVar.h2;
                                if (o0bVar != null) {
                                    o0bVar.T0(j12);
                                }
                                if (starGiftUpgradePrice == null) {
                                    int i11 = starGiftUpgradePrice.date - currentTime2;
                                    String h0 = i11 < 86400 ? ol.h0(i11, false, true) : pf6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    tn tnVar = a61Var4.e;
                                    tnVar.E = false;
                                    tnVar.F = true;
                                    tnVar.G = true;
                                    tnVar.H = false;
                                    tnVar.I = false;
                                    a61Var4.g(pf6.a0(null, null, 2131749814, h0), true);
                                    ol.e3(q0bVar.o3, 1000L);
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
                    if (q0bVar.m3 != null) {
                    }
                    long j122 = j11;
                    if (i3 > 0) {
                        q0bVar.l3 = true;
                        if (q0bVar.k3 != null) {
                        }
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = ux0.u(q0bVar.H0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(q0bVar.a).sendRequest(tL_payments_getPaymentForm2, new rya(q0bVar, b3));
                    }
                    if (z3) {
                    }
                    o0bVar = q0bVar.h2;
                    if (o0bVar != null) {
                    }
                    if (starGiftUpgradePrice == null) {
                    }
                }
                break;
            case 16:
                q0bVar.onBackPressed();
                break;
            case 17:
                TL_stars.SavedStarGift savedStarGift4 = q0bVar.w2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    s2b C2 = c3b.v(q0bVar.a, false).C(q0bVar.O1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = q0bVar.w2;
                        C2.m(savedStarGift5, savedStarGift5.unsaved);
                    }
                    TL_stars.saveStarGift savestargift2 = new TL_stars.saveStarGift();
                    savestargift2.stargift = q0bVar.p1();
                    savestargift2.unsave = q0bVar.w2.unsaved;
                    ConnectionsManager.getInstance(q0bVar.a).sendRequest(savestargift2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = q0bVar.w2;
                boolean z6 = savedStarGift6.pinned_to_top;
                if (((t2b) q0bVar.x2).q(savedStarGift6, !z6, false)) {
                    new nz8(q0bVar.getContext(), q0bVar.O1, q0bVar.w2, q0bVar.H0, new vg0(q0bVar, (byte) 7)).show();
                    break;
                } else if (z6) {
                    wt2.v(null, 2131749818, q0bVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    q0bVar.j().I(R.raw.ic_pin, pf6.M0(2131750026, null), pf6.M0(2131750027, null)).j();
                    break;
                }
            case 18:
                q0bVar.a2();
                break;
            case 19:
                q0bVar.R1();
                break;
            case 20:
                q0bVar.Q1();
                break;
            case 21:
                q0bVar.S1();
                break;
            case 22:
                long l1 = q0bVar.l1();
                if (l1 != 0) {
                    q0bVar.T1(l1);
                    break;
                }
                break;
            case 23:
                q0b q0bVar4 = this.b;
                TL_stars.InputSavedStarGift p14 = q0bVar4.p1();
                if (p14 != null) {
                    long e2 = ygc.h(q0bVar4.a).e();
                    t87 t87Var4 = q0bVar4.y2;
                    if (t87Var4 != null && (message2 = t87Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = uh3.n(peer3);
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, q0bVar4.H0, q0bVar4.getContext());
                            String M02 = pf6.M0(2131750169, null);
                            pd pdVar2 = alertDialog$Builder2.a;
                            pdVar2.S = M02;
                            pdVar2.U = pf6.M0(2131750168, null);
                            alertDialog$Builder2.j(pf6.M0(2131751555, null), new nt0((Object) q0bVar4, (Object) p14, e2, (byte) 9));
                            alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (q0bVar4.w2 != null) {
                        e2 = q0bVar4.O1;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, q0bVar4.H0, q0bVar4.getContext());
                        String M022 = pf6.M0(2131750169, null);
                        pd pdVar22 = alertDialog$Builder22.a;
                        pdVar22.S = M022;
                        pdVar22.U = pf6.M0(2131750168, null);
                        alertDialog$Builder22.j(pf6.M0(2131751555, null), new nt0((Object) q0bVar4, (Object) p14, e2, (byte) 9));
                        alertDialog$Builder22.g(pf6.M0(2131752562, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                q0bVar.O1(true);
                break;
            case 25:
                q0bVar.L1();
                break;
            case 26:
                q0bVar.I1();
                break;
            case 27:
                TL_stars.TL_starGiftUnique v1 = q0bVar.v1();
                new my7(q0bVar.a, uh3.n(v1.owner_id), new bxa(q0bVar, b2), q0bVar.H0, q0bVar.getContext(), v1).show();
                break;
            case 28:
                TL_stars.TL_starGiftUnique v12 = q0bVar.v1();
                new xz4(q0bVar.a, uh3.n(v12.owner_id), new bxa(q0bVar, (byte) 5), q0bVar.H0, q0bVar.getContext(), v12).show();
                break;
            default:
                q0bVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique v13 = q0bVar.v1();
                if (S != null && v13 != null) {
                    rl3 rl3Var = new rl3(jg4.j(4, "onlySelect", "dialogsType", true));
                    rl3Var.E2 = new o98((Object) q0bVar, (Object) v13, (Object) rl3Var, (byte) 14);
                    S.presentFragment(rl3Var);
                    break;
                }
                break;
        }
    }
}
