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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;

    public /* synthetic */ hwa(wza wzaVar, byte b) {
        this.a = b;
        this.b = wzaVar;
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
        dza dzaVar;
        String str;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        x1b C;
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
        uza uzaVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 1;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                sza szaVar = wzaVar.W1;
                o51 o51Var = wzaVar.b2;
                eza ezaVar = wzaVar.G2.h;
                ImageReceiver imageReceiver = (ezaVar == null || (dzaVar = ezaVar.c) == null) ? null : ((gza) dzaVar).d;
                ne0 ne0Var = szaVar.d[0];
                if (imageReceiver != null && ne0Var != null && ne0Var.getImageReceiver() != null) {
                    r69 y = imageReceiver.y();
                    r69 y2 = ne0Var.getImageReceiver().y();
                    if (y2 != null) {
                        if (y != null) {
                            y2.O(false, y.o());
                        }
                    } else if (y != null) {
                        imageReceiver.f();
                        ne0Var.setImageDrawable(y);
                    }
                }
                szaVar.b.setAlpha(1.0f);
                szaVar.c.setAlpha(0.0f);
                if (!wzaVar.i2 || wzaVar.Q1 == null || wzaVar.x2 == null || wzaVar.r1() < 0 || wzaVar.x2.b(wzaVar.r1()) < 0) {
                    o51Var.setFilled(true);
                    o51Var.i(ve6.M0(2131747550, null), true, true);
                    o51Var.g(null, true);
                    o51Var.setOnClickListener(new fwa(wzaVar, (byte) 10));
                    break;
                } else {
                    o51Var.setFilled(false);
                    int b4 = wzaVar.x2.b(wzaVar.r1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ve6.M0(2131749793, null));
                    Object obj = wzaVar.x2.get(b4);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new gm(document, o51Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    o51Var.i(spannableStringBuilder, r5, r5);
                    o51Var.g(null, r5);
                    o51Var.setOnClickListener(new gwa(wzaVar, b4, r5));
                    break;
                }
                break;
            case 1:
                if (wzaVar.m1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(wzaVar.m1().title);
                    sb.append(" #");
                    str = sw6.m(wzaVar.m1().num, ',', sb);
                } else {
                    str = "";
                }
                h31 I = wzaVar.j().I(R.raw.gift_upgrade, ve6.M0(2131749787, null), gl.T2(ve6.a0(null, null, 2131749788, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                sl4 sl4Var = wzaVar.R1;
                if (sl4Var != null) {
                    sl4Var.c(true);
                    break;
                }
                break;
            case 2:
                wzaVar.j1.z0(((wza) wzaVar.K2.d).J2.length - 1);
                break;
            case 3:
                wzaVar.dismiss();
                break;
            case 4:
                if (wzaVar.m3 != null) {
                    long j4 = 0;
                    for (int i4 = 0; i4 < wzaVar.m3.invoice.prices.size(); i4++) {
                        j4 += wzaVar.m3.invoice.prices.get(i4).amount;
                    }
                    Context context = wzaVar.getContext();
                    ArrayList arrayList = wzaVar.j3;
                    ysb ysbVar = wzaVar.H0;
                    uza uzaVar2 = new uza(context, ysbVar);
                    uzaVar2.R1 = arrayList;
                    float f = uzaVar2.s0 / gl.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(uzaVar2.getContext(), R.drawable.star, 0, 0, ysbVar);
                    uzaVar2.S1 = limitPreviewView;
                    limitPreviewView.setTranslationY(-gl.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = uxe.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = uzaVar2.O1;
                    linearLayout.addView(limitPreviewView, s);
                    uzaVar2.T0(j4);
                    int i5 = ctb.G6;
                    TextView b5 = u5f.b(context, 20.0f, i5, true, null);
                    mm9.p(b5, 17, null, 2131749806);
                    uzaVar2.setTitle(ve6.M0(2131749806, null));
                    linearLayout.addView(b5, uxe.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b6 = u5f.b(context, 14.0f, i5, false, null);
                    mm9.p(b6, 17, null, 2131749807);
                    linearLayout.addView(b6, uxe.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(uzaVar2.a).getCurrentTime();
                    kob kobVar = new kob(context, ysbVar);
                    boolean z4 = false;
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        if (currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i)).date)) {
                            Date date = new Date(r9.date * 1000);
                            kobVar.g(ve6.D0().o0().format(date) + ", " + ve6.D0().p0().format(date), l4b.a1(false, "⭐️ ".concat(ve6.E((int) r9.upgrade_stars, ',')), 0.8f, null), null, null);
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
                            kobVar.g(ve6.D0().o0().format(date2) + ", " + ve6.D0().p0().format(date2), l4b.a1(false, "⭐️ ".concat(ve6.E((int) starGiftUpgradePrice2.upgrade_stars, ',')), 0.8f, null), null, null);
                        }
                    }
                    float f2 = f + 14.0f;
                    linearLayout.addView(kobVar, uxe.s(-1, -2, 7, f2, 16.0f, f2, 15.0f));
                    TextView b7 = u5f.b(context, 12.0f, ctb.y6, false, null);
                    mm9.p(b7, 17, null, 2131749809);
                    linearLayout.addView(b7, uxe.t(-1, -2, 17, 32, 0, 32, 15));
                    float f3 = uzaVar2.s0 / gl.p;
                    FrameLayout frameLayout = new FrameLayout(uzaVar2.getContext());
                    uzaVar2.P1 = frameLayout;
                    aub.h(ctb.h5, uzaVar2.H0, frameLayout);
                    View view = new View(uzaVar2.getContext());
                    aub.h(ctb.d7, uzaVar2.H0, view);
                    uzaVar2.P1.addView(view, uxe.a(-1.0f, 1.0f / gl.p, 55));
                    o51 o51Var2 = new o51(uzaVar2.H0, uzaVar2.getContext(), true);
                    uzaVar2.Q1 = o51Var2;
                    float f4 = f3 + 16.0f;
                    uzaVar2.P1.addView(o51Var2, uxe.d(-1, 48.0f, nr7.D1, f4, 16.0f, f4, 16.0f));
                    uzaVar2.b.addView(uzaVar2.P1, uxe.e(-1, -2, 87));
                    tb9 tb9Var = uzaVar2.j1;
                    tb9Var.setPadding(tb9Var.getPaddingLeft(), tb9Var.getPaddingTop(), tb9Var.getPaddingRight(), gl.M(80.0f) + tb9Var.getPaddingBottom());
                    uzaVar2.Q1.i(wza.f2(ve6.M0(2131743535, null)), false, true);
                    uzaVar2.Q1.setOnClickListener(new mxa(uzaVar2, (byte) 3));
                    wzaVar.h2 = uzaVar2;
                    uzaVar2.show();
                    break;
                }
                break;
            case 5:
                wzaVar.dismiss();
                break;
            case 6:
                new np8((e) new cv0(wzaVar, (byte) 13), 12, false).show();
                break;
            case 7:
                iy8 iy8Var = wzaVar.e3;
                if (iy8Var != null) {
                    iy8Var.run();
                }
                wzaVar.dismiss();
                break;
            case 8:
                new xg5(wzaVar.getContext()).show();
                break;
            case 9:
                iy8 iy8Var2 = wzaVar.e3;
                if (iy8Var2 != null) {
                    iy8Var2.run();
                }
                wzaVar.dismiss();
                break;
            case 10:
                Bundle bundle = new Bundle();
                long j5 = wzaVar.O1;
                if (j5 >= 0) {
                    bundle.putLong("user_id", j5);
                } else {
                    bundle.putLong("chat_id", -j5);
                }
                if (j5 == bgc.h(wzaVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                wza.b2(new ProfileActivity(bundle, null));
                break;
            case 11:
                iy8 iy8Var3 = wzaVar.e3;
                if (iy8Var3 != null) {
                    iy8Var3.run();
                }
                wzaVar.dismiss();
                break;
            case 12:
                wza wzaVar2 = this.b;
                o51 o51Var3 = wzaVar2.b2;
                if (!o51Var3.R) {
                    TL_stars.InputSavedStarGift p1 = wzaVar2.p1();
                    a87 a87Var = wzaVar2.y2;
                    if (a87Var == null || (message = a87Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = wzaVar2.w2;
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
                    if (wzaVar2.w2 == null || (C = i2b.v(wzaVar2.a, false).C(wzaVar2.O1, false)) == null) {
                        z2 = false;
                    } else {
                        C.m(wzaVar2.w2, savestargift.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(wzaVar2.a).sendRequest(savestargift, new b47(wzaVar2, z2, document3, z5, savestargift));
                    break;
                }
                break;
            case 13:
                wzaVar.b2.setLoading(false);
                wzaVar.u2(0, true, null);
                break;
            case 14:
                final wza wzaVar3 = this.b;
                final long e = bgc.h(wzaVar3.a).e();
                final TL_stars.InputSavedStarGift p12 = wzaVar3.p1();
                if (p12 != null) {
                    a87 a87Var2 = wzaVar3.y2;
                    if (a87Var2 != null) {
                        i2 = a87Var2.k.date;
                        boolean O3 = a87Var2.O3();
                        TLRPC.Message message3 = wzaVar3.y2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                j3 = peer != null ? bh3.n(peer) : O3 ? a87.B0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? bh3.n(peer2) : O3 ? e : a87.B0(wzaVar3.y2.k);
                                j = 2666000;
                                j2 = tL_messageActionStarGift2.convert_stars;
                            }
                        }
                    } else {
                        j = 2666000;
                        TL_stars.SavedStarGift savedStarGift2 = wzaVar3.w2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : bh3.n(savedStarGift2.from_id);
                            j2 = wzaVar3.w2.convert_stars;
                            j3 = wzaVar3.O1;
                        }
                    }
                    long j6 = n;
                    final long j7 = j3;
                    int max = Math.max(1, (((int) fg7.s1(wzaVar3.a).l4.E3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(wzaVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wzaVar3.H0, wzaVar3.getContext());
                    String M0 = ve6.M0(2131750177, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = gl.T2(ve6.G(max, "Gift2ConvertText2", (ogc.C(j6) || j6 == j) ? ve6.M0(2131744598, null) : bh3.s(j6), ve6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j2;
                    alertDialog$Builder.j(ve6.M0(2131750184, null), new ed() { // from class: vxa
                        @Override // ed
                        public final void r(hd hdVar2, int i8) {
                            wza wzaVar4 = wza.this;
                            TL_stars.InputSavedStarGift inputSavedStarGift = p12;
                            long j9 = j7;
                            long j10 = e;
                            long j11 = j8;
                            wzaVar4.getClass();
                            hd hdVar3 = new hd(3, null, a.b);
                            hdVar3.q(500L);
                            TL_stars.convertStarGift convertstargift = new TL_stars.convertStarGift();
                            convertstargift.stargift = inputSavedStarGift;
                            ConnectionsManager.getInstance(wzaVar4.a).sendRequest(convertstargift, new xwa(wzaVar4, hdVar3, j9, j10, j11));
                        }
                    });
                    yo8.y(null, 2131752562, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                zn2[] zn2VarArr = wzaVar.n3;
                o51 o51Var4 = wzaVar.b2;
                if (wzaVar.S2.b == 1 && !wzaVar.I) {
                    TL_stars.InputSavedStarGift p13 = wzaVar.p1();
                    a87 a87Var3 = wzaVar.y2;
                    if (a87Var3 != null) {
                        TLRPC.MessageAction messageAction3 = a87Var3.k.action;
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
                        TL_stars.SavedStarGift savedStarGift3 = wzaVar.w2;
                        if (savedStarGift3 != null) {
                            long j10 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j10 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(wzaVar.a).getCurrentTime();
                    long j11 = 0;
                    if (wzaVar.k3 != null) {
                        for (int i8 = 0; i8 < wzaVar.k3.size(); i8++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) wzaVar.k3.get(i8);
                            if (starGiftUpgradePrice.date >= currentTime2) {
                                i3 = i8;
                                if (wzaVar.m3 != null) {
                                    for (int i9 = 0; i9 < wzaVar.m3.invoice.prices.size(); i9++) {
                                        j11 += wzaVar.m3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j12 = j11;
                                if (i3 > 0 && !wzaVar.l3) {
                                    wzaVar.l3 = true;
                                    if (wzaVar.k3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            wzaVar.k3.remove(0);
                                        }
                                    }
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = fg7.s1(wzaVar.a).j1(wzaVar.O1);
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = wzaVar.n2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = p13;
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = ix0.u(wzaVar.H0, false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                        tL_payments_getPaymentForm.flags |= 1;
                                    }
                                    ConnectionsManager.getInstance(wzaVar.a).sendRequest(tL_payments_getPaymentForm, new xxa(wzaVar, b3));
                                }
                                if (z3) {
                                    o51Var4.i(l4b.T0(ve6.a0(null, null, 2131749815, Long.valueOf(j12)), 1.13f, zn2VarArr), true, true);
                                } else {
                                    o51Var4.i(l4b.T0(ve6.a0(null, null, 2131750017, Long.valueOf(j12)), 1.13f, zn2VarArr), true, true);
                                }
                                uzaVar = wzaVar.h2;
                                if (uzaVar != null) {
                                    uzaVar.T0(j12);
                                }
                                if (starGiftUpgradePrice == null) {
                                    int i11 = starGiftUpgradePrice.date - currentTime2;
                                    String h0 = i11 < 86400 ? gl.h0(i11, false, true) : ve6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    gn gnVar = o51Var4.e;
                                    gnVar.E = false;
                                    gnVar.F = true;
                                    gnVar.G = true;
                                    gnVar.H = false;
                                    gnVar.I = false;
                                    o51Var4.g(ve6.a0(null, null, 2131749814, h0), true);
                                    gl.e3(wzaVar.o3, 1000L);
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
                    if (wzaVar.m3 != null) {
                    }
                    long j122 = j11;
                    if (i3 > 0) {
                        wzaVar.l3 = true;
                        if (wzaVar.k3 != null) {
                        }
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = ix0.u(wzaVar.H0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(wzaVar.a).sendRequest(tL_payments_getPaymentForm2, new xxa(wzaVar, b3));
                    }
                    if (z3) {
                    }
                    uzaVar = wzaVar.h2;
                    if (uzaVar != null) {
                    }
                    if (starGiftUpgradePrice == null) {
                    }
                }
                break;
            case 16:
                wzaVar.onBackPressed();
                break;
            case 17:
                TL_stars.SavedStarGift savedStarGift4 = wzaVar.w2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    x1b C2 = i2b.v(wzaVar.a, false).C(wzaVar.O1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = wzaVar.w2;
                        C2.m(savedStarGift5, savedStarGift5.unsaved);
                    }
                    TL_stars.saveStarGift savestargift2 = new TL_stars.saveStarGift();
                    savestargift2.stargift = wzaVar.p1();
                    savestargift2.unsave = wzaVar.w2.unsaved;
                    ConnectionsManager.getInstance(wzaVar.a).sendRequest(savestargift2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = wzaVar.w2;
                boolean z6 = savedStarGift6.pinned_to_top;
                if (((z1b) wzaVar.x2).q(savedStarGift6, !z6, false)) {
                    new vy8(wzaVar.getContext(), wzaVar.O1, wzaVar.w2, wzaVar.H0, new ig0(wzaVar, (byte) 7)).show();
                    break;
                } else if (z6) {
                    et2.u(null, 2131749818, wzaVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    wzaVar.j().I(R.raw.ic_pin, ve6.M0(2131750026, null), ve6.M0(2131750027, null)).j();
                    break;
                }
            case 18:
                wzaVar.a2();
                break;
            case 19:
                wzaVar.R1();
                break;
            case 20:
                wzaVar.Q1();
                break;
            case 21:
                wzaVar.S1();
                break;
            case 22:
                long l1 = wzaVar.l1();
                if (l1 != 0) {
                    wzaVar.T1(l1);
                    break;
                }
                break;
            case 23:
                wza wzaVar4 = this.b;
                TL_stars.InputSavedStarGift p14 = wzaVar4.p1();
                if (p14 != null) {
                    long e2 = bgc.h(wzaVar4.a).e();
                    a87 a87Var4 = wzaVar4.y2;
                    if (a87Var4 != null && (message2 = a87Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = bh3.n(peer3);
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wzaVar4.H0, wzaVar4.getContext());
                            String M02 = ve6.M0(2131750169, null);
                            hd hdVar2 = alertDialog$Builder2.a;
                            hdVar2.S = M02;
                            hdVar2.U = ve6.M0(2131750168, null);
                            alertDialog$Builder2.j(ve6.M0(2131751555, null), new bt0((Object) wzaVar4, (Object) p14, e2, (byte) 9));
                            alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (wzaVar4.w2 != null) {
                        e2 = wzaVar4.O1;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, wzaVar4.H0, wzaVar4.getContext());
                        String M022 = ve6.M0(2131750169, null);
                        hd hdVar22 = alertDialog$Builder22.a;
                        hdVar22.S = M022;
                        hdVar22.U = ve6.M0(2131750168, null);
                        alertDialog$Builder22.j(ve6.M0(2131751555, null), new bt0((Object) wzaVar4, (Object) p14, e2, (byte) 9));
                        alertDialog$Builder22.g(ve6.M0(2131752562, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                wzaVar.O1(true);
                break;
            case 25:
                wzaVar.L1();
                break;
            case 26:
                wzaVar.I1();
                break;
            case 27:
                TL_stars.TL_starGiftUnique v1 = wzaVar.v1();
                new vx7(wzaVar.a, bh3.n(v1.owner_id), new hwa(wzaVar, b2), wzaVar.H0, wzaVar.getContext(), v1).show();
                break;
            case 28:
                TL_stars.TL_starGiftUnique v12 = wzaVar.v1();
                new dz4(wzaVar.a, bh3.n(v12.owner_id), new hwa(wzaVar, (byte) 5), wzaVar.H0, wzaVar.getContext(), v12).show();
                break;
            default:
                wzaVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique v13 = wzaVar.v1();
                if (S != null && v13 != null) {
                    yk3 yk3Var = new yk3(of4.j(4, "onlySelect", "dialogsType", true));
                    yk3Var.E2 = new x88((Object) wzaVar, (Object) v13, (Object) yk3Var, (byte) 14);
                    S.presentFragment(yk3Var);
                    break;
                }
                break;
        }
    }
}
