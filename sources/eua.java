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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;

    public /* synthetic */ eua(sxa sxaVar, byte b) {
        this.a = b;
        this.b = sxaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x01f1, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01de, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01f3, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0226  */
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
        zwa zwaVar;
        String str;
        LinearLayout linearLayout;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        uza C;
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
        qxa qxaVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 1;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                oxa oxaVar = sxaVar.a2;
                c61 c61Var = sxaVar.f2;
                axa axaVar = sxaVar.K2.h;
                ImageReceiver imageReceiver = (axaVar == null || (zwaVar = axaVar.c) == null) ? null : ((cxa) zwaVar).d;
                df0 df0Var = oxaVar.d[0];
                if (imageReceiver != null && df0Var != null && df0Var.getImageReceiver() != null) {
                    q49 y = imageReceiver.y();
                    q49 y2 = df0Var.getImageReceiver().y();
                    if (y2 != null) {
                        if (y != null) {
                            y2.O(false, y.o());
                        }
                    } else if (y != null) {
                        imageReceiver.f();
                        df0Var.setImageDrawable(y);
                    }
                }
                oxaVar.b.setAlpha(1.0f);
                oxaVar.c.setAlpha(0.0f);
                if (!sxaVar.m2 || sxaVar.U1 == null || sxaVar.B2 == null || sxaVar.x1() < 0 || sxaVar.B2.b(sxaVar.x1()) < 0) {
                    c61Var.setFilled(true);
                    c61Var.i(nd6.M0(2131747526, null), true, true);
                    c61Var.g(null, true);
                    c61Var.setOnClickListener(new cua(sxaVar, (byte) 10));
                    break;
                } else {
                    c61Var.setFilled(false);
                    int b4 = sxaVar.B2.b(sxaVar.x1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) nd6.M0(2131749769, null));
                    Object obj = sxaVar.B2.get(b4);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new hn(document, c61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    c61Var.i(spannableStringBuilder, r5, r5);
                    c61Var.g(null, r5);
                    c61Var.setOnClickListener(new dua(sxaVar, b4, r5));
                    break;
                }
                break;
            case 1:
                if (sxaVar.s1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(sxaVar.s1().title);
                    sb.append(" #");
                    str = ow6.m(sxaVar.s1().num, ',', sb);
                } else {
                    str = "";
                }
                v31 I = sxaVar.j().I(R.raw.gift_upgrade, nd6.M0(2131749763, null), hm.S2(nd6.a0(null, null, 2131749764, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                xk4 xk4Var = sxaVar.V1;
                if (xk4Var != null) {
                    xk4Var.c(true);
                    break;
                }
                break;
            case 2:
                sxaVar.n1.x0(((sxa) sxaVar.O2.d).N2.length - 1);
                break;
            case 3:
                sxaVar.dismiss();
                break;
            case 4:
                if (sxaVar.q3 != null) {
                    long j4 = 0;
                    for (int i4 = 0; i4 < sxaVar.q3.invoice.prices.size(); i4++) {
                        j4 += sxaVar.q3.invoice.prices.get(i4).amount;
                    }
                    Context context = sxaVar.getContext();
                    ArrayList arrayList = sxaVar.n3;
                    wqb wqbVar = sxaVar.J0;
                    qxa qxaVar2 = new qxa(context, wqbVar);
                    qxaVar2.V1 = arrayList;
                    float f = qxaVar2.u0 / hm.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(qxaVar2.getContext(), R.drawable.star, 0, 0, wqbVar);
                    qxaVar2.W1 = limitPreviewView;
                    limitPreviewView.setTranslationY(-hm.L(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = dve.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout2 = qxaVar2.S1;
                    linearLayout2.addView(limitPreviewView, s);
                    qxaVar2.Z0(j4);
                    int i5 = brb.G6;
                    TextView b5 = k3f.b(context, 20.0f, i5, true, null);
                    mk9.q(b5, 17, null, 2131749782);
                    qxaVar2.setTitle(nd6.M0(2131749782, null));
                    linearLayout2.addView(b5, dve.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b6 = k3f.b(context, 14.0f, i5, false, null);
                    mk9.q(b6, 17, null, 2131749783);
                    linearLayout2.addView(b6, dve.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(qxaVar2.a).getCurrentTime();
                    hmb hmbVar = new hmb(context, wqbVar);
                    int i6 = 0;
                    boolean z4 = false;
                    while (i6 < arrayList.size()) {
                        if (currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i)).date)) {
                            Date date = new Date(r10.date * 1000);
                            String str3 = nd6.D0().o0().format(date) + ", " + nd6.D0().p0().format(date);
                            String E = nd6.E((int) r10.upgrade_stars, ',');
                            linearLayout = linearLayout2;
                            hmbVar.g(str3, h2b.b1(false, "⭐️ ".concat(E), 0.8f, null), null, null);
                            z4 = true;
                        } else {
                            linearLayout = linearLayout2;
                        }
                        i6++;
                        linearLayout2 = linearLayout;
                    }
                    LinearLayout linearLayout3 = linearLayout2;
                    if (!z4) {
                        int size = arrayList.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj2 = arrayList.get(i7);
                            i7++;
                            TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2 = (TL_stars.StarGiftUpgradePrice) obj2;
                            Date date2 = new Date(starGiftUpgradePrice2.date * 1000);
                            hmbVar.g(nd6.D0().o0().format(date2) + ", " + nd6.D0().p0().format(date2), h2b.b1(false, "⭐️ ".concat(nd6.E((int) starGiftUpgradePrice2.upgrade_stars, ',')), 0.8f, null), null, null);
                        }
                    }
                    float f2 = f + 14.0f;
                    linearLayout3.addView(hmbVar, dve.s(-1, -2, 7, f2, 16.0f, f2, 15.0f));
                    TextView b7 = k3f.b(context, 12.0f, brb.y6, false, null);
                    mk9.q(b7, 17, null, 2131749785);
                    linearLayout3.addView(b7, dve.t(-1, -2, 17, 32, 0, 32, 15));
                    float f3 = qxaVar2.u0 / hm.p;
                    FrameLayout frameLayout = new FrameLayout(qxaVar2.getContext());
                    qxaVar2.T1 = frameLayout;
                    asb.h(brb.h5, qxaVar2.J0, frameLayout);
                    View view = new View(qxaVar2.getContext());
                    asb.h(brb.d7, qxaVar2.J0, view);
                    qxaVar2.T1.addView(view, dve.a(-1.0f, 1.0f / hm.p, 55));
                    c61 c61Var2 = new c61(qxaVar2.J0, qxaVar2.getContext(), true);
                    qxaVar2.U1 = c61Var2;
                    float f4 = f3 + 16.0f;
                    qxaVar2.T1.addView(c61Var2, dve.d(-1, 48.0f, op7.D1, f4, 16.0f, f4, 16.0f));
                    qxaVar2.b.addView(qxaVar2.T1, dve.e(-1, -2, 87));
                    u99 u99Var = qxaVar2.n1;
                    u99Var.setPadding(u99Var.getPaddingLeft(), u99Var.getPaddingTop(), u99Var.getPaddingRight(), hm.L(80.0f) + u99Var.getPaddingBottom());
                    qxaVar2.U1.i(sxa.l2(nd6.M0(2131743511, null)), false, true);
                    qxaVar2.U1.setOnClickListener(new ama(qxaVar2, (byte) 6));
                    sxaVar.l2 = qxaVar2;
                    qxaVar2.show();
                    break;
                }
                break;
            case 5:
                sxaVar.dismiss();
                break;
            case 6:
                new jn8((e) new qv0(sxaVar, (byte) 13), 12, false).show();
                break;
            case 7:
                gw8 gw8Var = sxaVar.i3;
                if (gw8Var != null) {
                    gw8Var.run();
                }
                sxaVar.dismiss();
                break;
            case 8:
                new qf5(sxaVar.getContext()).show();
                break;
            case 9:
                gw8 gw8Var2 = sxaVar.i3;
                if (gw8Var2 != null) {
                    gw8Var2.run();
                }
                sxaVar.dismiss();
                break;
            case 10:
                Bundle bundle = new Bundle();
                long j5 = sxaVar.S1;
                if (j5 >= 0) {
                    bundle.putLong("user_id", j5);
                } else {
                    bundle.putLong("chat_id", -j5);
                }
                if (j5 == aec.h(sxaVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                sxa.h2(new ProfileActivity(bundle, null));
                break;
            case 11:
                gw8 gw8Var3 = sxaVar.i3;
                if (gw8Var3 != null) {
                    gw8Var3.run();
                }
                sxaVar.dismiss();
                break;
            case 12:
                sxa sxaVar2 = this.b;
                c61 c61Var3 = sxaVar2.f2;
                if (!c61Var3.R) {
                    TL_stars.InputSavedStarGift v1 = sxaVar2.v1();
                    s67 s67Var = sxaVar2.C2;
                    if (s67Var == null || (message = s67Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = sxaVar2.A2;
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
                    c61Var3.setLoading(true);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.unsave = z5;
                    savestargift.stargift = v1;
                    if (sxaVar2.A2 == null || (C = e0b.v(sxaVar2.a, false).C(sxaVar2.S1, false)) == null) {
                        z2 = false;
                    } else {
                        C.m(sxaVar2.A2, savestargift.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(sxaVar2.a).sendRequest(savestargift, new u27(sxaVar2, z2, document3, z5, savestargift));
                    break;
                }
                break;
            case 13:
                sxaVar.f2.setLoading(false);
                sxaVar.A2(0, true, null);
                break;
            case 14:
                final sxa sxaVar3 = this.b;
                final long e = aec.h(sxaVar3.a).e();
                final TL_stars.InputSavedStarGift v12 = sxaVar3.v1();
                if (v12 != null) {
                    s67 s67Var2 = sxaVar3.C2;
                    if (s67Var2 != null) {
                        i2 = s67Var2.k.date;
                        boolean O3 = s67Var2.O3();
                        TLRPC.Message message3 = sxaVar3.C2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                j3 = peer != null ? fh3.n(peer) : O3 ? s67.B0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? fh3.n(peer2) : O3 ? e : s67.B0(sxaVar3.C2.k);
                                j = 2666000;
                                j2 = tL_messageActionStarGift2.convert_stars;
                            }
                        }
                    } else {
                        j = 2666000;
                        TL_stars.SavedStarGift savedStarGift2 = sxaVar3.A2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : fh3.n(savedStarGift2.from_id);
                            j2 = sxaVar3.A2.convert_stars;
                            j3 = sxaVar3.S1;
                        }
                    }
                    long j6 = n;
                    final long j7 = j3;
                    int max = Math.max(1, (((int) ye7.t1(sxaVar3.a).m4.D3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(sxaVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sxaVar3.J0, sxaVar3.getContext());
                    String M0 = nd6.M0(2131750153, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = hm.S2(nd6.G(max, "Gift2ConvertText2", (nec.C(j6) || j6 == j) ? nd6.M0(2131744574, null) : fh3.s(j6), nd6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j2;
                    alertDialog$Builder.j(nd6.M0(2131750160, null), new fe() { // from class: qva
                        @Override // fe
                        public final void v(ie ieVar2, int i8) {
                            sxa sxaVar4 = sxa.this;
                            TL_stars.InputSavedStarGift inputSavedStarGift = v12;
                            long j9 = j7;
                            long j10 = e;
                            long j11 = j8;
                            sxaVar4.getClass();
                            ie ieVar3 = new ie(3, null, a.b);
                            ieVar3.q(500L);
                            TL_stars.convertStarGift convertstargift = new TL_stars.convertStarGift();
                            convertstargift.stargift = inputSavedStarGift;
                            ConnectionsManager.getInstance(sxaVar4.a).sendRequest(convertstargift, new uua(sxaVar4, ieVar3, j9, j10, j11));
                        }
                    });
                    um8.y(null, 2131752538, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                do2[] do2VarArr = sxaVar.r3;
                c61 c61Var4 = sxaVar.f2;
                if (sxaVar.W2.b == 1 && !sxaVar.J) {
                    TL_stars.InputSavedStarGift v13 = sxaVar.v1();
                    s67 s67Var3 = sxaVar.C2;
                    if (s67Var3 != null) {
                        TLRPC.MessageAction messageAction3 = s67Var3.k.action;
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
                        TL_stars.SavedStarGift savedStarGift3 = sxaVar.A2;
                        if (savedStarGift3 != null) {
                            long j10 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j10 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(sxaVar.a).getCurrentTime();
                    long j11 = 0;
                    if (sxaVar.o3 != null) {
                        for (int i8 = 0; i8 < sxaVar.o3.size(); i8++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) sxaVar.o3.get(i8);
                            if (starGiftUpgradePrice.date >= currentTime2) {
                                i3 = i8;
                                if (sxaVar.q3 != null) {
                                    for (int i9 = 0; i9 < sxaVar.q3.invoice.prices.size(); i9++) {
                                        j11 += sxaVar.q3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j12 = j11;
                                if (i3 > 0 && !sxaVar.p3) {
                                    sxaVar.p3 = true;
                                    if (sxaVar.o3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            sxaVar.o3.remove(0);
                                        }
                                    }
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ye7.t1(sxaVar.a).k1(sxaVar.S1);
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = sxaVar.r2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = v13;
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = wx0.u(sxaVar.J0, false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                        tL_payments_getPaymentForm.flags |= 1;
                                    }
                                    ConnectionsManager.getInstance(sxaVar.a).sendRequest(tL_payments_getPaymentForm, new sva(sxaVar, b3));
                                }
                                if (z3) {
                                    c61Var4.i(h2b.U0(nd6.a0(null, null, 2131749791, Long.valueOf(j12)), 1.13f, do2VarArr), true, true);
                                } else {
                                    c61Var4.i(h2b.U0(nd6.a0(null, null, 2131749993, Long.valueOf(j12)), 1.13f, do2VarArr), true, true);
                                }
                                qxaVar = sxaVar.l2;
                                if (qxaVar != null) {
                                    qxaVar.Z0(j12);
                                }
                                if (starGiftUpgradePrice == null) {
                                    int i11 = starGiftUpgradePrice.date - currentTime2;
                                    String g0 = i11 < 86400 ? hm.g0(i11, false, true) : nd6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    io ioVar = c61Var4.e;
                                    ioVar.E = false;
                                    ioVar.F = true;
                                    ioVar.G = true;
                                    ioVar.H = false;
                                    ioVar.I = false;
                                    c61Var4.g(nd6.a0(null, null, 2131749790, g0), true);
                                    hm.d3(sxaVar.s3, 1000L);
                                    break;
                                } else {
                                    c61Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    i3 = -1;
                    if (sxaVar.q3 != null) {
                    }
                    long j122 = j11;
                    if (i3 > 0) {
                        sxaVar.p3 = true;
                        if (sxaVar.o3 != null) {
                        }
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = wx0.u(sxaVar.J0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(sxaVar.a).sendRequest(tL_payments_getPaymentForm2, new sva(sxaVar, b3));
                    }
                    if (z3) {
                    }
                    qxaVar = sxaVar.l2;
                    if (qxaVar != null) {
                    }
                    if (starGiftUpgradePrice == null) {
                    }
                }
                break;
            case 16:
                sxaVar.onBackPressed();
                break;
            case 17:
                TL_stars.SavedStarGift savedStarGift4 = sxaVar.A2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    uza C2 = e0b.v(sxaVar.a, false).C(sxaVar.S1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = sxaVar.A2;
                        C2.m(savedStarGift5, savedStarGift5.unsaved);
                    }
                    TL_stars.saveStarGift savestargift2 = new TL_stars.saveStarGift();
                    savestargift2.stargift = sxaVar.v1();
                    savestargift2.unsave = sxaVar.A2.unsaved;
                    ConnectionsManager.getInstance(sxaVar.a).sendRequest(savestargift2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = sxaVar.A2;
                boolean z6 = savedStarGift6.pinned_to_top;
                if (((vza) sxaVar.B2).q(savedStarGift6, !z6, false)) {
                    new tw8(sxaVar.getContext(), sxaVar.S1, sxaVar.A2, sxaVar.J0, new yg0(sxaVar, b2)).show();
                    break;
                } else if (z6) {
                    ht2.v(null, 2131749794, sxaVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    sxaVar.j().I(R.raw.ic_pin, nd6.M0(2131750002, null), nd6.M0(2131750003, null)).j();
                    break;
                }
            case 18:
                sxaVar.g2();
                break;
            case 19:
                sxaVar.X1();
                break;
            case 20:
                sxaVar.W1();
                break;
            case 21:
                sxaVar.Y1();
                break;
            case 22:
                long r1 = sxaVar.r1();
                if (r1 != 0) {
                    sxaVar.Z1(r1);
                    break;
                }
                break;
            case 23:
                sxa sxaVar4 = this.b;
                TL_stars.InputSavedStarGift v14 = sxaVar4.v1();
                if (v14 != null) {
                    long e2 = aec.h(sxaVar4.a).e();
                    s67 s67Var4 = sxaVar4.C2;
                    if (s67Var4 != null && (message2 = s67Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = fh3.n(peer3);
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, sxaVar4.J0, sxaVar4.getContext());
                            String M02 = nd6.M0(2131750145, null);
                            ie ieVar2 = alertDialog$Builder2.a;
                            ieVar2.S = M02;
                            ieVar2.U = nd6.M0(2131750144, null);
                            alertDialog$Builder2.j(nd6.M0(2131751531, null), new qt0((Object) sxaVar4, (Object) v14, e2, (byte) 9));
                            alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (sxaVar4.A2 != null) {
                        e2 = sxaVar4.S1;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, sxaVar4.J0, sxaVar4.getContext());
                        String M022 = nd6.M0(2131750145, null);
                        ie ieVar22 = alertDialog$Builder22.a;
                        ieVar22.S = M022;
                        ieVar22.U = nd6.M0(2131750144, null);
                        alertDialog$Builder22.j(nd6.M0(2131751531, null), new qt0((Object) sxaVar4, (Object) v14, e2, (byte) 9));
                        alertDialog$Builder22.g(nd6.M0(2131752538, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                sxaVar.U1(true);
                break;
            case 25:
                sxaVar.R1();
                break;
            case 26:
                sxaVar.O1();
                break;
            case 27:
                TL_stars.TL_starGiftUnique B1 = sxaVar.B1();
                new tv7(sxaVar.a, fh3.n(B1.owner_id), new eua(sxaVar, (byte) 3), sxaVar.J0, sxaVar.getContext(), B1).show();
                break;
            case 28:
                TL_stars.TL_starGiftUnique B12 = sxaVar.B1();
                new hy4(sxaVar.a, fh3.n(B12.owner_id), new eua(sxaVar, (byte) 5), sxaVar.J0, sxaVar.getContext(), B12).show();
                break;
            default:
                sxaVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique B13 = sxaVar.B1();
                if (S != null && B13 != null) {
                    bl3 bl3Var = new bl3(te4.j(4, "onlySelect", "dialogsType", true));
                    bl3Var.E2 = new w68((Object) sxaVar, (Object) B13, (Object) bl3Var, (byte) 14);
                    S.presentFragment(bl3Var);
                    break;
                }
                break;
        }
    }
}
