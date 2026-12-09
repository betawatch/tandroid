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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3b b;

    public /* synthetic */ tza(h3b h3bVar, byte b) {
        this.a = b;
        this.b = h3bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x01ff, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01ec, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0201, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0232  */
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
        o2b o2bVar;
        String str;
        LinearLayout linearLayout;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        i5b C;
        TLRPC.Message message;
        int i2;
        long n;
        long j;
        long j2;
        long j3;
        String str2;
        boolean z3;
        TL_stars.StarGiftUpgradePrice starGiftUpgradePrice;
        int i3;
        f3b f3bVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 13;
        byte b3 = 7;
        byte b4 = 1;
        long j4 = 0;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                d3b d3bVar = h3bVar.W1;
                l61 l61Var = h3bVar.b2;
                p2b p2bVar = h3bVar.G2.h;
                ImageReceiver imageReceiver = (p2bVar == null || (o2bVar = p2bVar.c) == null) ? null : ((r2b) o2bVar).d;
                lf0 lf0Var = d3bVar.d[0];
                if (imageReceiver != null && lf0Var != null && lf0Var.getImageReceiver() != null) {
                    ia9 y = imageReceiver.y();
                    ia9 y2 = lf0Var.getImageReceiver().y();
                    if (y2 != null) {
                        if (y != null) {
                            y2.P(false, y.p());
                        }
                    } else if (y != null) {
                        imageReceiver.f();
                        lf0Var.setImageDrawable(y);
                    }
                }
                d3bVar.b.setAlpha(1.0f);
                d3bVar.c.setAlpha(0.0f);
                if (!h3bVar.i2 || h3bVar.Q1 == null || h3bVar.x2 == null || h3bVar.r1() < 0 || h3bVar.x2.b(h3bVar.r1()) < 0) {
                    l61Var.setFilled(true);
                    l61Var.i(kh6.M0(2131747497, null), true, true);
                    l61Var.g(null, true);
                    l61Var.setOnClickListener(new rza(h3bVar, b2));
                    break;
                } else {
                    l61Var.setFilled(false);
                    int b5 = h3bVar.x2.b(h3bVar.r1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) kh6.M0(2131749795, null));
                    Object obj = h3bVar.x2.get(b5);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new bn(document, l61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    l61Var.i(spannableStringBuilder, r5, r5);
                    l61Var.g(null, r5);
                    l61Var.setOnClickListener(new sza(h3bVar, b5, r5));
                    break;
                }
                break;
            case 1:
                if (h3bVar.m1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(h3bVar.m1().title);
                    sb.append(" #");
                    str = j07.m(h3bVar.m1().num, ',', sb);
                } else {
                    str = "";
                }
                e41 I = h3bVar.j().I(R.raw.gift_upgrade, kh6.M0(2131749789, null), bm.V2(kh6.a0(null, null, 2131749790, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                bn4 bn4Var = h3bVar.R1;
                if (bn4Var != null) {
                    bn4Var.c(true);
                    break;
                }
                break;
            case 2:
                h3bVar.j1.z0(((h3b) h3bVar.L2.d).K2.length - 1);
                break;
            case 3:
                h3bVar.dismiss();
                break;
            case 4:
                if (h3bVar.n3 != null) {
                    long j5 = 0;
                    for (int i4 = 0; i4 < h3bVar.n3.invoice.prices.size(); i4++) {
                        j5 += h3bVar.n3.invoice.prices.get(i4).amount;
                    }
                    Context context = h3bVar.getContext();
                    ArrayList arrayList = h3bVar.k3;
                    iwb iwbVar = h3bVar.H0;
                    f3b f3bVar2 = new f3b(context, iwbVar);
                    f3bVar2.R1 = arrayList;
                    float f = f3bVar2.s0 / bm.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(f3bVar2.getContext(), R.drawable.star, 0, 0, iwbVar);
                    f3bVar2.S1 = limitPreviewView;
                    float f2 = 14.0f;
                    limitPreviewView.setTranslationY(-bm.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = k1f.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout2 = f3bVar2.O1;
                    linearLayout2.addView(limitPreviewView, s);
                    f3bVar2.T0(j5);
                    int i5 = nwb.G6;
                    TextView b6 = n9f.b(context, 20.0f, i5, true, null);
                    op9.q(b6, 17, null, 2131749808);
                    f3bVar2.setTitle(kh6.M0(2131749808, null));
                    linearLayout2.addView(b6, k1f.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b7 = n9f.b(context, 14.0f, i5, false, null);
                    op9.q(b7, 17, null, 2131749809);
                    linearLayout2.addView(b7, k1f.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(f3bVar2.a).getCurrentTime();
                    urb urbVar = new urb(context, iwbVar);
                    int i6 = 0;
                    boolean z4 = false;
                    while (true) {
                        float f3 = f2;
                        if (i6 >= arrayList.size()) {
                            LinearLayout linearLayout3 = linearLayout2;
                            if (!z4) {
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj2 = arrayList.get(i7);
                                    i7++;
                                    TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2 = (TL_stars.StarGiftUpgradePrice) obj2;
                                    Date date = new Date(starGiftUpgradePrice2.date * 1000);
                                    urbVar.g(kh6.D0().o0().format(date) + ", " + kh6.D0().p0().format(date), y7b.b1(false, "⭐️ ".concat(kh6.E((int) starGiftUpgradePrice2.upgrade_stars, ',')), 0.8f, null), null, null);
                                }
                            }
                            float f4 = f + f3;
                            linearLayout3.addView(urbVar, k1f.s(-1, -2, 7, f4, 16.0f, f4, 15.0f));
                            TextView b8 = n9f.b(context, 12.0f, nwb.y6, false, null);
                            op9.q(b8, 17, null, 2131749811);
                            linearLayout3.addView(b8, k1f.t(-1, -2, 17, 32, 0, 32, 15));
                            float f5 = f3bVar2.s0 / bm.p;
                            FrameLayout frameLayout = new FrameLayout(f3bVar2.getContext());
                            f3bVar2.P1 = frameLayout;
                            lxb.h(nwb.h5, f3bVar2.H0, frameLayout);
                            View view = new View(f3bVar2.getContext());
                            lxb.h(nwb.d7, f3bVar2.H0, view);
                            f3bVar2.P1.addView(view, k1f.a(-1.0f, 1.0f / bm.p, 55));
                            l61 l61Var2 = new l61(f3bVar2.H0, f3bVar2.getContext(), true);
                            f3bVar2.Q1 = l61Var2;
                            float f6 = f5 + 16.0f;
                            f3bVar2.P1.addView(l61Var2, k1f.d(-1, 48.0f, dv7.D1, f6, 16.0f, f6, 16.0f));
                            f3bVar2.b.addView(f3bVar2.P1, k1f.e(-1, -2, 87));
                            hf9 hf9Var = f3bVar2.j1;
                            hf9Var.setPadding(hf9Var.getPaddingLeft(), hf9Var.getPaddingTop(), hf9Var.getPaddingRight(), bm.M(80.0f) + hf9Var.getPaddingBottom());
                            f3bVar2.Q1.i(h3b.f2(kh6.M0(2131743476, null)), false, true);
                            f3bVar2.Q1.setOnClickListener(new lra(f3bVar2, (byte) 7));
                            h3bVar.h2 = f3bVar2;
                            f3bVar2.show();
                            break;
                        } else {
                            if (currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i)).date)) {
                                linearLayout = linearLayout2;
                                Date date2 = new Date(r12.date * 1000);
                                urbVar.g(kh6.D0().o0().format(date2) + ", " + kh6.D0().p0().format(date2), y7b.b1(false, "⭐️ ".concat(kh6.E((int) r12.upgrade_stars, ',')), 0.8f, null), null, null);
                                z4 = true;
                            } else {
                                linearLayout = linearLayout2;
                            }
                            i6++;
                            linearLayout2 = linearLayout;
                            f2 = f3;
                        }
                    }
                }
                break;
            case 5:
                h3bVar.dismiss();
                break;
            case 6:
                new ys8((e) new zv0(h3bVar, b2), 12, false).show();
                break;
            case 7:
                a29 a29Var = h3bVar.f3;
                if (a29Var != null) {
                    a29Var.run();
                }
                h3bVar.dismiss();
                break;
            case 8:
                new kj5(h3bVar.getContext()).show();
                break;
            case 9:
                a29 a29Var2 = h3bVar.f3;
                if (a29Var2 != null) {
                    a29Var2.run();
                }
                h3bVar.dismiss();
                break;
            case 10:
                a29 a29Var3 = h3bVar.f3;
                if (a29Var3 != null) {
                    a29Var3.run();
                }
                h3bVar.dismiss();
                break;
            case 11:
                h3b h3bVar2 = this.b;
                l61 l61Var3 = h3bVar2.b2;
                if (!l61Var3.R) {
                    TL_stars.InputSavedStarGift p1 = h3bVar2.p1();
                    pa7 pa7Var = h3bVar2.y2;
                    if (pa7Var == null || (message = pa7Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = h3bVar2.w2;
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
                    TLRPC.Document document3 = document2;
                    l61Var3.setLoading(true);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.unsave = z;
                    savestargift.stargift = p1;
                    if (h3bVar2.w2 == null || (C = s5b.v(h3bVar2.a, false).C(h3bVar2.O1, false)) == null) {
                        z2 = false;
                    } else {
                        C.n(h3bVar2.w2, savestargift.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(h3bVar2.a).sendRequest(savestargift, new p67(h3bVar2, z2, document3, z, savestargift));
                    break;
                }
                break;
            case 12:
                h3bVar.b2.setLoading(false);
                h3bVar.v2(0, true, null);
                break;
            case 13:
                final h3b h3bVar3 = this.b;
                final long e = njc.h(h3bVar3.a).e();
                final TL_stars.InputSavedStarGift p12 = h3bVar3.p1();
                if (p12 != null) {
                    pa7 pa7Var2 = h3bVar3.y2;
                    if (pa7Var2 != null) {
                        i2 = pa7Var2.k.date;
                        boolean P3 = pa7Var2.P3();
                        TLRPC.Message message3 = h3bVar3.y2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                long n2 = peer != null ? gi3.n(peer) : P3 ? pa7.B0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? gi3.n(peer2) : P3 ? e : pa7.B0(h3bVar3.y2.k);
                                j = tL_messageActionStarGift2.convert_stars;
                                j3 = n2;
                                j2 = 2666000;
                            }
                        }
                    } else {
                        TL_stars.SavedStarGift savedStarGift2 = h3bVar3.w2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : gi3.n(savedStarGift2.from_id);
                            j = h3bVar3.w2.convert_stars;
                            j2 = 2666000;
                            j3 = h3bVar3.O1;
                        }
                    }
                    final long j6 = j3;
                    int max = Math.max(1, (((int) xi7.s1(h3bVar3.a).n4.G3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(h3bVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h3bVar3.H0, h3bVar3.getContext());
                    String M0 = kh6.M0(2131750178, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = bm.V2(kh6.G(max, "Gift2ConvertText2", (bkc.C(n) || n == j2) ? kh6.M0(2131744539, null) : gi3.s(n), kh6.H(',', "Gift2ConvertStars", (int) j)));
                    final long j7 = j;
                    alertDialog$Builder.j(kh6.M0(2131750185, null), new vd() { // from class: g1b
                        @Override // vd
                        public final void m(de deVar2, int i8) {
                            h3b h3bVar4 = h3b.this;
                            TL_stars.InputSavedStarGift inputSavedStarGift = p12;
                            long j8 = j6;
                            long j9 = e;
                            long j10 = j7;
                            h3bVar4.getClass();
                            de deVar3 = new de(3, null, a.b);
                            deVar3.r(500L);
                            TL_stars.convertStarGift convertstargift = new TL_stars.convertStarGift();
                            convertstargift.stargift = inputSavedStarGift;
                            ConnectionsManager.getInstance(h3bVar4.a).sendRequest(convertstargift, new f0b(h3bVar4, deVar3, j8, j9, j10));
                        }
                    });
                    js8.y(null, 2131752563, alertDialog$Builder, null);
                    break;
                }
                break;
            case 14:
                wo2[] wo2VarArr = h3bVar.o3;
                l61 l61Var4 = h3bVar.b2;
                if (h3bVar.T2.b == 1 && !h3bVar.I) {
                    TL_stars.InputSavedStarGift p13 = h3bVar.p1();
                    pa7 pa7Var3 = h3bVar.y2;
                    if (pa7Var3 != null) {
                        TLRPC.MessageAction messageAction3 = pa7Var3.k.action;
                        if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction3;
                            long j8 = tL_messageActionStarGift3.upgrade_stars;
                            str2 = tL_messageActionStarGift3.prepaid_upgrade_hash;
                            if (j8 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    } else {
                        TL_stars.SavedStarGift savedStarGift3 = h3bVar.w2;
                        if (savedStarGift3 != null) {
                            long j9 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j9 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(h3bVar.a).getCurrentTime();
                    if (h3bVar.l3 != null) {
                        for (int i8 = 0; i8 < h3bVar.l3.size(); i8++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) h3bVar.l3.get(i8);
                            if (starGiftUpgradePrice.date >= currentTime2) {
                                i3 = i8;
                                if (h3bVar.n3 != null) {
                                    for (int i9 = 0; i9 < h3bVar.n3.invoice.prices.size(); i9++) {
                                        j4 += h3bVar.n3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j10 = j4;
                                if (i3 > 0 && !h3bVar.m3) {
                                    h3bVar.m3 = true;
                                    if (h3bVar.l3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            h3bVar.l3.remove(0);
                                        }
                                    }
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = xi7.s1(h3bVar.a).j1(h3bVar.O1);
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = h3bVar.n2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = p13;
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = fy0.u(h3bVar.H0, false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                        tL_payments_getPaymentForm.flags |= 1;
                                    }
                                    ConnectionsManager.getInstance(h3bVar.a).sendRequest(tL_payments_getPaymentForm, new i1b(h3bVar, b4));
                                }
                                if (z3) {
                                    l61Var4.i(y7b.U0(kh6.a0(null, null, 2131749817, Long.valueOf(j10)), 1.13f, wo2VarArr), true, true);
                                } else {
                                    l61Var4.i(y7b.U0(kh6.a0(null, null, 2131750018, Long.valueOf(j10)), 1.13f, wo2VarArr), true, true);
                                }
                                f3bVar = h3bVar.h2;
                                if (f3bVar != null) {
                                    f3bVar.T0(j10);
                                }
                                if (starGiftUpgradePrice == null) {
                                    int i11 = starGiftUpgradePrice.date - currentTime2;
                                    String h0 = i11 < 86400 ? bm.h0(i11, false, true) : kh6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    ho hoVar = l61Var4.e;
                                    hoVar.E = false;
                                    hoVar.F = true;
                                    hoVar.G = true;
                                    hoVar.H = false;
                                    hoVar.I = false;
                                    l61Var4.g(kh6.a0(null, null, 2131749816, h0), true);
                                    bm.g3(h3bVar.p3, 1000L);
                                    break;
                                } else {
                                    l61Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    i3 = -1;
                    if (h3bVar.n3 != null) {
                    }
                    long j102 = j4;
                    if (i3 > 0) {
                        h3bVar.m3 = true;
                        if (h3bVar.l3 != null) {
                        }
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = fy0.u(h3bVar.H0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(h3bVar.a).sendRequest(tL_payments_getPaymentForm2, new i1b(h3bVar, b4));
                    }
                    if (z3) {
                    }
                    f3bVar = h3bVar.h2;
                    if (f3bVar != null) {
                    }
                    if (starGiftUpgradePrice == null) {
                    }
                }
                break;
            case 15:
                h3bVar.onBackPressed();
                break;
            case 16:
                TL_stars.SavedStarGift savedStarGift4 = h3bVar.w2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    i5b C2 = s5b.v(h3bVar.a, false).C(h3bVar.O1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = h3bVar.w2;
                        C2.n(savedStarGift5, savedStarGift5.unsaved);
                    }
                    TL_stars.saveStarGift savestargift2 = new TL_stars.saveStarGift();
                    savestargift2.stargift = h3bVar.p1();
                    savestargift2.unsave = h3bVar.w2.unsaved;
                    ConnectionsManager.getInstance(h3bVar.a).sendRequest(savestargift2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = h3bVar.w2;
                boolean z5 = savedStarGift6.pinned_to_top;
                if (((j5b) h3bVar.x2).r(savedStarGift6, !z5, false)) {
                    new n29(h3bVar.getContext(), h3bVar.O1, h3bVar.w2, h3bVar.H0, new gh0(h3bVar, b3)).show();
                    break;
                } else if (z5) {
                    lu2.u(null, 2131749820, h3bVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    h3bVar.j().I(R.raw.ic_pin, kh6.M0(2131750027, null), kh6.M0(2131750028, null)).j();
                    break;
                }
            case 17:
                h3bVar.a2();
                break;
            case 18:
                h3bVar.R1();
                break;
            case 19:
                h3bVar.Q1();
                break;
            case 20:
                h3bVar.S1();
                break;
            case 21:
                long l1 = h3bVar.l1();
                if (l1 != 0) {
                    h3bVar.T1(l1);
                    break;
                }
                break;
            case 22:
                h3b h3bVar4 = this.b;
                TL_stars.InputSavedStarGift p14 = h3bVar4.p1();
                if (p14 != null) {
                    long e2 = njc.h(h3bVar4.a).e();
                    pa7 pa7Var4 = h3bVar4.y2;
                    if (pa7Var4 != null && (message2 = pa7Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = gi3.n(peer3);
                            }
                            long j11 = e2;
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, h3bVar4.H0, h3bVar4.getContext());
                            String M02 = kh6.M0(2131750170, null);
                            de deVar2 = alertDialog$Builder2.a;
                            deVar2.S = M02;
                            deVar2.U = kh6.M0(2131750169, null);
                            alertDialog$Builder2.j(kh6.M0(2131751556, null), new yt0((Object) h3bVar4, (Object) p14, j11, (byte) 9));
                            alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (h3bVar4.w2 != null) {
                        e2 = h3bVar4.O1;
                        long j112 = e2;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, h3bVar4.H0, h3bVar4.getContext());
                        String M022 = kh6.M0(2131750170, null);
                        de deVar22 = alertDialog$Builder22.a;
                        deVar22.S = M022;
                        deVar22.U = kh6.M0(2131750169, null);
                        alertDialog$Builder22.j(kh6.M0(2131751556, null), new yt0((Object) h3bVar4, (Object) p14, j112, (byte) 9));
                        alertDialog$Builder22.g(kh6.M0(2131752563, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 23:
                h3bVar.O1(true);
                break;
            case 24:
                h3bVar.L1();
                break;
            case 25:
                h3bVar.I1();
                break;
            case 26:
                TL_stars.TL_starGiftUnique v1 = h3bVar.v1();
                new g18(h3bVar.a, gi3.n(v1.owner_id), new tza(h3bVar, (byte) 3), h3bVar.H0, h3bVar.getContext(), v1).show();
                break;
            case 27:
                TL_stars.TL_starGiftUnique v12 = h3bVar.v1();
                new q15(h3bVar.a, gi3.n(v12.owner_id), new tza(h3bVar, (byte) 5), h3bVar.H0, h3bVar.getContext(), v12).show();
                break;
            case 28:
                h3bVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique v13 = h3bVar.v1();
                if (S != null && v13 != null) {
                    bm3 bm3Var = new bm3(bh4.j(4, "onlySelect", "dialogsType", true));
                    bm3Var.E2 = new ic8((Object) h3bVar, (Object) v13, (Object) bm3Var, (byte) 14);
                    S.presentFragment(bm3Var);
                    break;
                }
                break;
            default:
                h3bVar.V1();
                break;
        }
    }
}
