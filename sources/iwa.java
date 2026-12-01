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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;

    public /* synthetic */ iwa(xza xzaVar, byte b) {
        this.a = b;
        this.b = xzaVar;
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
        eza ezaVar;
        String str;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        z1b C;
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
        vza vzaVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 1;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                tza tzaVar = xzaVar.W1;
                o51 o51Var = xzaVar.b2;
                fza fzaVar = xzaVar.G2.h;
                ImageReceiver imageReceiver = (fzaVar == null || (ezaVar = fzaVar.c) == null) ? null : ((hza) ezaVar).d;
                ne0 ne0Var = tzaVar.d[0];
                if (imageReceiver != null && ne0Var != null && ne0Var.getImageReceiver() != null) {
                    t69 y = imageReceiver.y();
                    t69 y2 = ne0Var.getImageReceiver().y();
                    if (y2 != null) {
                        if (y != null) {
                            y2.O(false, y.o());
                        }
                    } else if (y != null) {
                        imageReceiver.f();
                        ne0Var.setImageDrawable(y);
                    }
                }
                tzaVar.b.setAlpha(1.0f);
                tzaVar.c.setAlpha(0.0f);
                if (!xzaVar.i2 || xzaVar.Q1 == null || xzaVar.x2 == null || xzaVar.r1() < 0 || xzaVar.x2.b(xzaVar.r1()) < 0) {
                    o51Var.setFilled(true);
                    o51Var.i(ue6.M0(2131747548, null), true, true);
                    o51Var.g(null, true);
                    o51Var.setOnClickListener(new gwa(xzaVar, (byte) 10));
                    break;
                } else {
                    o51Var.setFilled(false);
                    int b4 = xzaVar.x2.b(xzaVar.r1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ue6.M0(2131749793, null));
                    Object obj = xzaVar.x2.get(b4);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new gm(document, o51Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    o51Var.i(spannableStringBuilder, r5, r5);
                    o51Var.g(null, r5);
                    o51Var.setOnClickListener(new hwa(xzaVar, b4, r5));
                    break;
                }
                break;
            case 1:
                if (xzaVar.m1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(xzaVar.m1().title);
                    sb.append(" #");
                    str = rw6.m(xzaVar.m1().num, ',', sb);
                } else {
                    str = "";
                }
                h31 I = xzaVar.j().I(R.raw.gift_upgrade, ue6.M0(2131749787, null), gl.T2(ue6.a0(null, null, 2131749788, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                rl4 rl4Var = xzaVar.R1;
                if (rl4Var != null) {
                    rl4Var.c(true);
                    break;
                }
                break;
            case 2:
                xzaVar.j1.z0(((xza) xzaVar.K2.d).J2.length - 1);
                break;
            case 3:
                xzaVar.dismiss();
                break;
            case 4:
                if (xzaVar.m3 != null) {
                    long j4 = 0;
                    for (int i4 = 0; i4 < xzaVar.m3.invoice.prices.size(); i4++) {
                        j4 += xzaVar.m3.invoice.prices.get(i4).amount;
                    }
                    Context context = xzaVar.getContext();
                    ArrayList arrayList = xzaVar.j3;
                    atb atbVar = xzaVar.H0;
                    vza vzaVar2 = new vza(context, atbVar);
                    vzaVar2.R1 = arrayList;
                    float f = vzaVar2.s0 / gl.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(vzaVar2.getContext(), R.drawable.star, 0, 0, atbVar);
                    vzaVar2.S1 = limitPreviewView;
                    limitPreviewView.setTranslationY(-gl.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = vxe.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = vzaVar2.O1;
                    linearLayout.addView(limitPreviewView, s);
                    vzaVar2.T0(j4);
                    int i5 = etb.G6;
                    TextView b5 = v5f.b(context, 20.0f, i5, true, null);
                    nm9.p(b5, 17, null, 2131749806);
                    vzaVar2.setTitle(ue6.M0(2131749806, null));
                    linearLayout.addView(b5, vxe.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b6 = v5f.b(context, 14.0f, i5, false, null);
                    nm9.p(b6, 17, null, 2131749807);
                    linearLayout.addView(b6, vxe.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(vzaVar2.a).getCurrentTime();
                    lob lobVar = new lob(context, atbVar);
                    boolean z4 = false;
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        if (currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i)).date)) {
                            Date date = new Date(r9.date * 1000);
                            lobVar.g(ue6.D0().o0().format(date) + ", " + ue6.D0().p0().format(date), m4b.b1(false, "⭐️ ".concat(ue6.E((int) r9.upgrade_stars, ',')), 0.8f, null), null, null);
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
                            lobVar.g(ue6.D0().o0().format(date2) + ", " + ue6.D0().p0().format(date2), m4b.b1(false, "⭐️ ".concat(ue6.E((int) starGiftUpgradePrice2.upgrade_stars, ',')), 0.8f, null), null, null);
                        }
                    }
                    float f2 = f + 14.0f;
                    linearLayout.addView(lobVar, vxe.s(-1, -2, 7, f2, 16.0f, f2, 15.0f));
                    TextView b7 = v5f.b(context, 12.0f, etb.y6, false, null);
                    nm9.p(b7, 17, null, 2131749809);
                    linearLayout.addView(b7, vxe.t(-1, -2, 17, 32, 0, 32, 15));
                    float f3 = vzaVar2.s0 / gl.p;
                    FrameLayout frameLayout = new FrameLayout(vzaVar2.getContext());
                    vzaVar2.P1 = frameLayout;
                    cub.h(etb.h5, vzaVar2.H0, frameLayout);
                    View view = new View(vzaVar2.getContext());
                    cub.h(etb.d7, vzaVar2.H0, view);
                    vzaVar2.P1.addView(view, vxe.a(-1.0f, 1.0f / gl.p, 55));
                    o51 o51Var2 = new o51(vzaVar2.H0, vzaVar2.getContext(), true);
                    vzaVar2.Q1 = o51Var2;
                    float f4 = f3 + 16.0f;
                    vzaVar2.P1.addView(o51Var2, vxe.d(-1, 48.0f, or7.D1, f4, 16.0f, f4, 16.0f));
                    vzaVar2.b.addView(vzaVar2.P1, vxe.e(-1, -2, 87));
                    ub9 ub9Var = vzaVar2.j1;
                    ub9Var.setPadding(ub9Var.getPaddingLeft(), ub9Var.getPaddingTop(), ub9Var.getPaddingRight(), gl.M(80.0f) + ub9Var.getPaddingBottom());
                    vzaVar2.Q1.i(xza.f2(ue6.M0(2131743533, null)), false, true);
                    vzaVar2.Q1.setOnClickListener(new nxa(vzaVar2, (byte) 3));
                    xzaVar.h2 = vzaVar2;
                    vzaVar2.show();
                    break;
                }
                break;
            case 5:
                xzaVar.dismiss();
                break;
            case 6:
                new op8((e) new cv0(xzaVar, (byte) 13), 12, false).show();
                break;
            case 7:
                jy8 jy8Var = xzaVar.e3;
                if (jy8Var != null) {
                    jy8Var.run();
                }
                xzaVar.dismiss();
                break;
            case 8:
                new wg5(xzaVar.getContext()).show();
                break;
            case 9:
                jy8 jy8Var2 = xzaVar.e3;
                if (jy8Var2 != null) {
                    jy8Var2.run();
                }
                xzaVar.dismiss();
                break;
            case 10:
                Bundle bundle = new Bundle();
                long j5 = xzaVar.O1;
                if (j5 >= 0) {
                    bundle.putLong("user_id", j5);
                } else {
                    bundle.putLong("chat_id", -j5);
                }
                if (j5 == dgc.h(xzaVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                xza.b2(new ProfileActivity(bundle, null));
                break;
            case 11:
                jy8 jy8Var3 = xzaVar.e3;
                if (jy8Var3 != null) {
                    jy8Var3.run();
                }
                xzaVar.dismiss();
                break;
            case 12:
                xza xzaVar2 = this.b;
                o51 o51Var3 = xzaVar2.b2;
                if (!o51Var3.R) {
                    TL_stars.InputSavedStarGift p1 = xzaVar2.p1();
                    z77 z77Var = xzaVar2.y2;
                    if (z77Var == null || (message = z77Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = xzaVar2.w2;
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
                    o51Var3.setLoading(true);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.unsave = z5;
                    savestargift.stargift = p1;
                    if (xzaVar2.w2 == null || (C = j2b.v(xzaVar2.a, false).C(xzaVar2.O1, false)) == null) {
                        z2 = false;
                    } else {
                        C.m(xzaVar2.w2, savestargift.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(xzaVar2.a).sendRequest(savestargift, new a47(xzaVar2, z2, document3, z5, savestargift));
                    break;
                }
                break;
            case 13:
                xzaVar.b2.setLoading(false);
                xzaVar.u2(0, true, null);
                break;
            case 14:
                final xza xzaVar3 = this.b;
                final long e = dgc.h(xzaVar3.a).e();
                final TL_stars.InputSavedStarGift p12 = xzaVar3.p1();
                if (p12 != null) {
                    z77 z77Var2 = xzaVar3.y2;
                    if (z77Var2 != null) {
                        i2 = z77Var2.k.date;
                        boolean O3 = z77Var2.O3();
                        TLRPC.Message message3 = xzaVar3.y2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                j3 = peer != null ? bh3.n(peer) : O3 ? z77.B0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? bh3.n(peer2) : O3 ? e : z77.B0(xzaVar3.y2.k);
                                j = 2666000;
                                j2 = tL_messageActionStarGift2.convert_stars;
                            }
                        }
                    } else {
                        j = 2666000;
                        TL_stars.SavedStarGift savedStarGift2 = xzaVar3.w2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : bh3.n(savedStarGift2.from_id);
                            j2 = xzaVar3.w2.convert_stars;
                            j3 = xzaVar3.O1;
                        }
                    }
                    long j6 = n;
                    final long j7 = j3;
                    int max = Math.max(1, (((int) fg7.s1(xzaVar3.a).l4.E3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(xzaVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xzaVar3.H0, xzaVar3.getContext());
                    String M0 = ue6.M0(2131750177, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = gl.T2(ue6.G(max, "Gift2ConvertText2", (rgc.C(j6) || j6 == j) ? ue6.M0(2131744596, null) : bh3.s(j6), ue6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j2;
                    alertDialog$Builder.j(ue6.M0(2131750184, null), new ed() { // from class: wxa
                        @Override // ed
                        public final void r(hd hdVar2, int i8) {
                            xza xzaVar4 = xza.this;
                            TL_stars.InputSavedStarGift inputSavedStarGift = p12;
                            long j9 = j7;
                            long j10 = e;
                            long j11 = j8;
                            xzaVar4.getClass();
                            hd hdVar3 = new hd(3, null, a.b);
                            hdVar3.q(500L);
                            TL_stars.convertStarGift convertstargift = new TL_stars.convertStarGift();
                            convertstargift.stargift = inputSavedStarGift;
                            ConnectionsManager.getInstance(xzaVar4.a).sendRequest(convertstargift, new ywa(xzaVar4, hdVar3, j9, j10, j11));
                        }
                    });
                    zo8.y(null, 2131752562, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                zn2[] zn2VarArr = xzaVar.n3;
                o51 o51Var4 = xzaVar.b2;
                if (xzaVar.S2.b == 1 && !xzaVar.I) {
                    TL_stars.InputSavedStarGift p13 = xzaVar.p1();
                    z77 z77Var3 = xzaVar.y2;
                    if (z77Var3 != null) {
                        TLRPC.MessageAction messageAction3 = z77Var3.k.action;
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
                        TL_stars.SavedStarGift savedStarGift3 = xzaVar.w2;
                        if (savedStarGift3 != null) {
                            long j10 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j10 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(xzaVar.a).getCurrentTime();
                    long j11 = 0;
                    if (xzaVar.k3 != null) {
                        for (int i8 = 0; i8 < xzaVar.k3.size(); i8++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) xzaVar.k3.get(i8);
                            if (starGiftUpgradePrice.date >= currentTime2) {
                                i3 = i8;
                                if (xzaVar.m3 != null) {
                                    for (int i9 = 0; i9 < xzaVar.m3.invoice.prices.size(); i9++) {
                                        j11 += xzaVar.m3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j12 = j11;
                                if (i3 > 0 && !xzaVar.l3) {
                                    xzaVar.l3 = true;
                                    if (xzaVar.k3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            xzaVar.k3.remove(0);
                                        }
                                    }
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = fg7.s1(xzaVar.a).j1(xzaVar.O1);
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = xzaVar.n2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = p13;
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = ix0.u(xzaVar.H0, false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                        tL_payments_getPaymentForm.flags |= 1;
                                    }
                                    ConnectionsManager.getInstance(xzaVar.a).sendRequest(tL_payments_getPaymentForm, new yxa(xzaVar, b3));
                                }
                                if (z3) {
                                    o51Var4.i(m4b.U0(ue6.a0(null, null, 2131749815, Long.valueOf(j12)), 1.13f, zn2VarArr), true, true);
                                } else {
                                    o51Var4.i(m4b.U0(ue6.a0(null, null, 2131750017, Long.valueOf(j12)), 1.13f, zn2VarArr), true, true);
                                }
                                vzaVar = xzaVar.h2;
                                if (vzaVar != null) {
                                    vzaVar.T0(j12);
                                }
                                if (starGiftUpgradePrice == null) {
                                    int i11 = starGiftUpgradePrice.date - currentTime2;
                                    String h0 = i11 < 86400 ? gl.h0(i11, false, true) : ue6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    gn gnVar = o51Var4.e;
                                    gnVar.E = false;
                                    gnVar.F = true;
                                    gnVar.G = true;
                                    gnVar.H = false;
                                    gnVar.I = false;
                                    o51Var4.g(ue6.a0(null, null, 2131749814, h0), true);
                                    gl.e3(xzaVar.o3, 1000L);
                                    break;
                                } else {
                                    o51Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    i3 = -1;
                    if (xzaVar.m3 != null) {
                    }
                    long j122 = j11;
                    if (i3 > 0) {
                        xzaVar.l3 = true;
                        if (xzaVar.k3 != null) {
                        }
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = ix0.u(xzaVar.H0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(xzaVar.a).sendRequest(tL_payments_getPaymentForm2, new yxa(xzaVar, b3));
                    }
                    if (z3) {
                    }
                    vzaVar = xzaVar.h2;
                    if (vzaVar != null) {
                    }
                    if (starGiftUpgradePrice == null) {
                    }
                }
                break;
            case 16:
                xzaVar.onBackPressed();
                break;
            case 17:
                TL_stars.SavedStarGift savedStarGift4 = xzaVar.w2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    z1b C2 = j2b.v(xzaVar.a, false).C(xzaVar.O1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = xzaVar.w2;
                        C2.m(savedStarGift5, savedStarGift5.unsaved);
                    }
                    TL_stars.saveStarGift savestargift2 = new TL_stars.saveStarGift();
                    savestargift2.stargift = xzaVar.p1();
                    savestargift2.unsave = xzaVar.w2.unsaved;
                    ConnectionsManager.getInstance(xzaVar.a).sendRequest(savestargift2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = xzaVar.w2;
                boolean z6 = savedStarGift6.pinned_to_top;
                if (((a2b) xzaVar.x2).q(savedStarGift6, !z6, false)) {
                    new wy8(xzaVar.getContext(), xzaVar.O1, xzaVar.w2, xzaVar.H0, new ig0(xzaVar, (byte) 7)).show();
                    break;
                } else if (z6) {
                    et2.u(null, 2131749818, xzaVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    xzaVar.j().I(R.raw.ic_pin, ue6.M0(2131750026, null), ue6.M0(2131750027, null)).j();
                    break;
                }
            case 18:
                xzaVar.a2();
                break;
            case 19:
                xzaVar.R1();
                break;
            case 20:
                xzaVar.Q1();
                break;
            case 21:
                xzaVar.S1();
                break;
            case 22:
                long l1 = xzaVar.l1();
                if (l1 != 0) {
                    xzaVar.T1(l1);
                    break;
                }
                break;
            case 23:
                xza xzaVar4 = this.b;
                TL_stars.InputSavedStarGift p14 = xzaVar4.p1();
                if (p14 != null) {
                    long e2 = dgc.h(xzaVar4.a).e();
                    z77 z77Var4 = xzaVar4.y2;
                    if (z77Var4 != null && (message2 = z77Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = bh3.n(peer3);
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, xzaVar4.H0, xzaVar4.getContext());
                            String M02 = ue6.M0(2131750169, null);
                            hd hdVar2 = alertDialog$Builder2.a;
                            hdVar2.S = M02;
                            hdVar2.U = ue6.M0(2131750168, null);
                            alertDialog$Builder2.j(ue6.M0(2131751555, null), new bt0((Object) xzaVar4, (Object) p14, e2, (byte) 9));
                            alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (xzaVar4.w2 != null) {
                        e2 = xzaVar4.O1;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, xzaVar4.H0, xzaVar4.getContext());
                        String M022 = ue6.M0(2131750169, null);
                        hd hdVar22 = alertDialog$Builder22.a;
                        hdVar22.S = M022;
                        hdVar22.U = ue6.M0(2131750168, null);
                        alertDialog$Builder22.j(ue6.M0(2131751555, null), new bt0((Object) xzaVar4, (Object) p14, e2, (byte) 9));
                        alertDialog$Builder22.g(ue6.M0(2131752562, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                xzaVar.O1(true);
                break;
            case 25:
                xzaVar.L1();
                break;
            case 26:
                xzaVar.I1();
                break;
            case 27:
                TL_stars.TL_starGiftUnique v1 = xzaVar.v1();
                new wx7(xzaVar.a, bh3.n(v1.owner_id), new iwa(xzaVar, b2), xzaVar.H0, xzaVar.getContext(), v1).show();
                break;
            case 28:
                TL_stars.TL_starGiftUnique v12 = xzaVar.v1();
                new cz4(xzaVar.a, bh3.n(v12.owner_id), new iwa(xzaVar, (byte) 5), xzaVar.H0, xzaVar.getContext(), v12).show();
                break;
            default:
                xzaVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique v13 = xzaVar.v1();
                if (S != null && v13 != null) {
                    yk3 yk3Var = new yk3(nf4.j(4, "onlySelect", "dialogsType", true));
                    yk3Var.E2 = new y88((Object) xzaVar, (Object) v13, (Object) yk3Var, (byte) 14);
                    S.presentFragment(yk3Var);
                    break;
                }
                break;
        }
    }
}
