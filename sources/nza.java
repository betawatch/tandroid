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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;

    public /* synthetic */ nza(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x0232, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x021f, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0234, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0316  */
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
        String str2;
        boolean z3;
        TL_stars.StarGiftUpgradePrice starGiftUpgradePrice;
        int i3;
        b3b b3bVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 12;
        byte b3 = 14;
        byte b4 = 1;
        long j4 = 0;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                z2b z2bVar = d3bVar.W1;
                l61 l61Var = d3bVar.b2;
                k2b k2bVar = d3bVar.J2.h;
                ImageReceiver imageReceiver = (k2bVar == null || (j2bVar = k2bVar.c) == null) ? null : ((m2b) j2bVar).d;
                lf0 lf0Var = z2bVar.d[0];
                if (imageReceiver != null && lf0Var != null && lf0Var.getImageReceiver() != null) {
                    z99 y = imageReceiver.y();
                    z99 y2 = lf0Var.getImageReceiver().y();
                    if (y2 != null) {
                        if (y != null) {
                            y2.P(false, y.p());
                        }
                    } else if (y != null) {
                        imageReceiver.f();
                        lf0Var.setImageDrawable(y);
                    }
                }
                z2bVar.b.setAlpha(1.0f);
                z2bVar.c.setAlpha(0.0f);
                if (!d3bVar.l2 || d3bVar.Q1 == null || d3bVar.A2 == null || d3bVar.s1() < 0 || d3bVar.A2.b(d3bVar.s1()) < 0) {
                    l61Var.setFilled(true);
                    l61Var.i(jh6.M0(2131747489, null), true, true);
                    l61Var.g(null, true);
                    l61Var.setOnClickListener(new lza(d3bVar, b2));
                    break;
                } else {
                    l61Var.setFilled(false);
                    int b5 = d3bVar.A2.b(d3bVar.s1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) jh6.M0(2131749796, null));
                    Object obj = d3bVar.A2.get(b5);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new an(document, l61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    l61Var.i(spannableStringBuilder, r5, r5);
                    l61Var.g(null, r5);
                    l61Var.setOnClickListener(new mza(d3bVar, b5, r5));
                    break;
                }
                break;
            case 1:
                if (d3bVar.n1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(d3bVar.n1().title);
                    sb.append(" #");
                    str = xz6.m(d3bVar.n1().num, ',', sb);
                } else {
                    str = "";
                }
                e41 I = d3bVar.j().I(R.raw.gift_upgrade, jh6.M0(2131749790, null), am.V2(jh6.a0(null, null, 2131749791, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                an4 an4Var = d3bVar.R1;
                if (an4Var != null) {
                    an4Var.c(true);
                    break;
                }
                break;
            case 2:
                d3bVar.j1.z0(((d3b) d3bVar.O2.d).N2.length - 1);
                break;
            case 3:
                d3bVar.dismiss();
                break;
            case 4:
                if (d3bVar.q3 != null) {
                    long j5 = 0;
                    for (int i4 = 0; i4 < d3bVar.q3.invoice.prices.size(); i4++) {
                        j5 += d3bVar.q3.invoice.prices.get(i4).amount;
                    }
                    Context context = d3bVar.getContext();
                    ArrayList arrayList = d3bVar.n3;
                    ewb ewbVar = d3bVar.H0;
                    b3b b3bVar2 = new b3b(context, ewbVar);
                    b3bVar2.R1 = arrayList;
                    float f = b3bVar2.s0 / am.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(b3bVar2.getContext(), R.drawable.star, 0, 0, ewbVar);
                    b3bVar2.S1 = limitPreviewView;
                    limitPreviewView.setTranslationY(-am.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = b1f.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = b3bVar2.O1;
                    linearLayout.addView(limitPreviewView, s);
                    b3bVar2.T0(j5);
                    int i5 = jwb.G6;
                    TextView b6 = e9f.b(context, 20.0f, i5, true, null);
                    gp9.q(b6, 17, null, 2131749809);
                    b3bVar2.setTitle(jh6.M0(2131749809, null));
                    linearLayout.addView(b6, b1f.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b7 = e9f.b(context, 14.0f, i5, false, null);
                    gp9.q(b7, 17, null, 2131749810);
                    linearLayout.addView(b7, b1f.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(b3bVar2.a).getCurrentTime();
                    qrb qrbVar = new qrb(context, ewbVar);
                    boolean z4 = false;
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        if (currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i)).date)) {
                            Date date = new Date(r10.date * 1000);
                            qrbVar.g(jh6.D0().o0().format(date) + ", " + jh6.D0().p0().format(date), t7b.c1(false, "⭐️ ".concat(jh6.E((int) r10.upgrade_stars, ',')), 0.8f, null), null, null);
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
                            qrbVar.g(jh6.D0().o0().format(date2) + ", " + jh6.D0().p0().format(date2), t7b.c1(false, "⭐️ ".concat(jh6.E((int) starGiftUpgradePrice2.upgrade_stars, ',')), 0.8f, null), null, null);
                        }
                    }
                    float f2 = f + 14.0f;
                    linearLayout.addView(qrbVar, b1f.s(-1, -2, 7, f2, 16.0f, f2, 15.0f));
                    TextView b8 = e9f.b(context, 12.0f, jwb.y6, false, null);
                    gp9.q(b8, 17, null, 2131749812);
                    linearLayout.addView(b8, b1f.t(-1, -2, 17, 32, 0, 32, 15));
                    float f3 = b3bVar2.s0 / am.p;
                    FrameLayout frameLayout = new FrameLayout(b3bVar2.getContext());
                    b3bVar2.P1 = frameLayout;
                    hxb.h(jwb.h5, b3bVar2.H0, frameLayout);
                    View view = new View(b3bVar2.getContext());
                    hxb.h(jwb.d7, b3bVar2.H0, view);
                    b3bVar2.P1.addView(view, b1f.a(-1.0f, 1.0f / am.p, 55));
                    l61 l61Var2 = new l61(b3bVar2.H0, b3bVar2.getContext(), true);
                    b3bVar2.Q1 = l61Var2;
                    float f4 = f3 + 16.0f;
                    b3bVar2.P1.addView(l61Var2, b1f.d(-1, 48.0f, ru7.D1, f4, 16.0f, f4, 16.0f));
                    b3bVar2.b.addView(b3bVar2.P1, b1f.e(-1, -2, 87));
                    ye9 ye9Var = b3bVar2.j1;
                    ye9Var.setPadding(ye9Var.getPaddingLeft(), ye9Var.getPaddingTop(), ye9Var.getPaddingRight(), am.M(80.0f) + ye9Var.getPaddingBottom());
                    b3bVar2.Q1.i(d3b.h2(jh6.M0(2131743462, null)), false, true);
                    b3bVar2.Q1.setOnClickListener(new opa(b3bVar2, (byte) 9));
                    d3bVar.k2 = b3bVar2;
                    b3bVar2.show();
                    break;
                }
                break;
            case 5:
                d3bVar.dismiss();
                break;
            case 6:
                new os8((e) new zv0(d3bVar, b3), 12, false).show();
                break;
            case 7:
                p19 p19Var = d3bVar.i3;
                if (p19Var != null) {
                    p19Var.run();
                }
                d3bVar.dismiss();
                break;
            case 8:
                new jj5(d3bVar.getContext()).show();
                break;
            case 9:
                p19 p19Var2 = d3bVar.i3;
                if (p19Var2 != null) {
                    p19Var2.run();
                }
                d3bVar.dismiss();
                break;
            case 10:
                p19 p19Var3 = d3bVar.i3;
                if (p19Var3 != null) {
                    p19Var3.run();
                }
                d3bVar.dismiss();
                break;
            case 11:
                d3b d3bVar2 = this.b;
                l61 l61Var3 = d3bVar2.b2;
                if (!l61Var3.R) {
                    TL_stars.InputSavedStarGift q1 = d3bVar2.q1();
                    ca7 ca7Var = d3bVar2.B2;
                    if (ca7Var == null || (message = ca7Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = d3bVar2.z2;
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
                    l61Var3.setLoading(true);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.unsave = z5;
                    savestargift.stargift = q1;
                    if (d3bVar2.z2 == null || (C = o5b.v(d3bVar2.a, false).C(d3bVar2.O1, false)) == null) {
                        z2 = false;
                    } else {
                        C.n(d3bVar2.z2, savestargift.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(d3bVar2.a).sendRequest(savestargift, new d67(d3bVar2, z2, document3, z5, savestargift));
                    break;
                }
                break;
            case 12:
                d3bVar.b2.setLoading(false);
                d3bVar.x2(0, true, null);
                break;
            case 13:
                final d3b d3bVar3 = this.b;
                final long e = djc.h(d3bVar3.a).e();
                final TL_stars.InputSavedStarGift q12 = d3bVar3.q1();
                if (q12 != null) {
                    ca7 ca7Var2 = d3bVar3.B2;
                    if (ca7Var2 != null) {
                        i2 = ca7Var2.k.date;
                        boolean P3 = ca7Var2.P3();
                        TLRPC.Message message3 = d3bVar3.B2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                j3 = peer != null ? fi3.n(peer) : P3 ? ca7.B0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? fi3.n(peer2) : P3 ? e : ca7.B0(d3bVar3.B2.k);
                                j = 2666000;
                                j2 = tL_messageActionStarGift2.convert_stars;
                            }
                        }
                    } else {
                        j = 2666000;
                        TL_stars.SavedStarGift savedStarGift2 = d3bVar3.z2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : fi3.n(savedStarGift2.from_id);
                            j2 = d3bVar3.z2.convert_stars;
                            j3 = d3bVar3.O1;
                        }
                    }
                    long j6 = n;
                    final long j7 = j3;
                    int max = Math.max(1, (((int) li7.s1(d3bVar3.a).n4.F3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(d3bVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d3bVar3.H0, d3bVar3.getContext());
                    String M0 = jh6.M0(2131750179, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M0;
                    ceVar.U = am.V2(jh6.G(max, "Gift2ConvertText2", (rjc.C(j6) || j6 == j) ? jh6.M0(2131744525, null) : fi3.s(j6), jh6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j2;
                    alertDialog$Builder.j(jh6.M0(2131750186, null), new ud() { // from class: b1b
                        @Override // ud
                        public final void p(ce ceVar2, int i8) {
                            d3b d3bVar4 = d3b.this;
                            TL_stars.InputSavedStarGift inputSavedStarGift = q12;
                            long j9 = j7;
                            long j10 = e;
                            long j11 = j8;
                            d3bVar4.getClass();
                            ce ceVar3 = new ce(3, null, a.b);
                            ceVar3.r(500L);
                            TL_stars.convertStarGift convertstargift = new TL_stars.convertStarGift();
                            convertstargift.stargift = inputSavedStarGift;
                            ConnectionsManager.getInstance(d3bVar4.a).sendRequest(convertstargift, new vza(d3bVar4, ceVar3, j9, j10, j11));
                        }
                    });
                    zr8.y(null, 2131752564, alertDialog$Builder, null);
                    break;
                }
                break;
            case 14:
                wo2[] wo2VarArr = d3bVar.r3;
                l61 l61Var4 = d3bVar.b2;
                if (d3bVar.W2.b == 1 && !d3bVar.I) {
                    TL_stars.InputSavedStarGift q13 = d3bVar.q1();
                    ca7 ca7Var3 = d3bVar.B2;
                    if (ca7Var3 != null) {
                        TLRPC.MessageAction messageAction3 = ca7Var3.k.action;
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
                        TL_stars.SavedStarGift savedStarGift3 = d3bVar.z2;
                        if (savedStarGift3 != null) {
                            long j10 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j10 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(d3bVar.a).getCurrentTime();
                    if (d3bVar.o3 != null) {
                        for (int i8 = 0; i8 < d3bVar.o3.size(); i8++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) d3bVar.o3.get(i8);
                            if (starGiftUpgradePrice.date >= currentTime2) {
                                i3 = i8;
                                if (d3bVar.q3 != null) {
                                    for (int i9 = 0; i9 < d3bVar.q3.invoice.prices.size(); i9++) {
                                        j4 += d3bVar.q3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j11 = j4;
                                if (i3 > 0 && !d3bVar.p3) {
                                    d3bVar.p3 = true;
                                    if (d3bVar.o3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            d3bVar.o3.remove(0);
                                        }
                                    }
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = li7.s1(d3bVar.a).j1(d3bVar.O1);
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = d3bVar.q2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = q13;
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = fy0.u(d3bVar.H0, false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                        tL_payments_getPaymentForm.flags |= 1;
                                    }
                                    ConnectionsManager.getInstance(d3bVar.a).sendRequest(tL_payments_getPaymentForm, new d1b(d3bVar, b4));
                                }
                                if (z3) {
                                    l61Var4.i(t7b.V0(jh6.a0(null, null, 2131749818, Long.valueOf(j11)), 1.13f, wo2VarArr), true, true);
                                } else {
                                    l61Var4.i(t7b.V0(jh6.a0(null, null, 2131750019, Long.valueOf(j11)), 1.13f, wo2VarArr), true, true);
                                }
                                b3bVar = d3bVar.k2;
                                if (b3bVar != null) {
                                    b3bVar.T0(j11);
                                }
                                if (starGiftUpgradePrice == null) {
                                    int i11 = starGiftUpgradePrice.date - currentTime2;
                                    String h0 = i11 < 86400 ? am.h0(i11, false, true) : jh6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    ho hoVar = l61Var4.e;
                                    hoVar.E = false;
                                    hoVar.F = true;
                                    hoVar.G = true;
                                    hoVar.H = false;
                                    hoVar.I = false;
                                    l61Var4.g(jh6.a0(null, null, 2131749817, h0), true);
                                    am.g3(d3bVar.s3, 1000L);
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
                    if (d3bVar.q3 != null) {
                    }
                    long j112 = j4;
                    if (i3 > 0) {
                        d3bVar.p3 = true;
                        if (d3bVar.o3 != null) {
                        }
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = fy0.u(d3bVar.H0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(d3bVar.a).sendRequest(tL_payments_getPaymentForm2, new d1b(d3bVar, b4));
                    }
                    if (z3) {
                    }
                    b3bVar = d3bVar.k2;
                    if (b3bVar != null) {
                    }
                    if (starGiftUpgradePrice == null) {
                    }
                }
                break;
            case 15:
                d3bVar.onBackPressed();
                break;
            case 16:
                Bundle bundle = new Bundle();
                long j12 = d3bVar.O1;
                if (j12 >= 0) {
                    bundle.putLong("user_id", j12);
                } else {
                    bundle.putLong("chat_id", -j12);
                }
                if (j12 == djc.h(d3bVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                d3b.d2(new ProfileActivity(bundle, null));
                break;
            case 17:
                TL_stars.SavedStarGift savedStarGift4 = d3bVar.z2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    e5b C2 = o5b.v(d3bVar.a, false).C(d3bVar.O1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = d3bVar.z2;
                        C2.n(savedStarGift5, savedStarGift5.unsaved);
                    }
                    TL_stars.saveStarGift savestargift2 = new TL_stars.saveStarGift();
                    savestargift2.stargift = d3bVar.q1();
                    savestargift2.unsave = d3bVar.z2.unsaved;
                    ConnectionsManager.getInstance(d3bVar.a).sendRequest(savestargift2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = d3bVar.z2;
                boolean z6 = savedStarGift6.pinned_to_top;
                if (((f5b) d3bVar.A2).r(savedStarGift6, !z6, false)) {
                    new c29(d3bVar.getContext(), d3bVar.O1, d3bVar.z2, d3bVar.H0, new gh0(d3bVar, (byte) 7)).show();
                    break;
                } else if (z6) {
                    ku2.u(null, 2131749821, d3bVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    d3bVar.j().I(R.raw.ic_pin, jh6.M0(2131750028, null), jh6.M0(2131750029, null)).j();
                    break;
                }
            case 18:
                d3bVar.c2();
                break;
            case 19:
                d3bVar.T1();
                break;
            case 20:
                d3bVar.S1();
                break;
            case 21:
                d3bVar.U1();
                break;
            case 22:
                long m1 = d3bVar.m1();
                if (m1 != 0) {
                    d3bVar.V1(m1);
                    break;
                }
                break;
            case 23:
                d3b d3bVar4 = this.b;
                TL_stars.InputSavedStarGift q14 = d3bVar4.q1();
                if (q14 != null) {
                    long e2 = djc.h(d3bVar4.a).e();
                    ca7 ca7Var4 = d3bVar4.B2;
                    if (ca7Var4 != null && (message2 = ca7Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = fi3.n(peer3);
                            }
                            long j13 = e2;
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, d3bVar4.H0, d3bVar4.getContext());
                            String M02 = jh6.M0(2131750171, null);
                            ce ceVar2 = alertDialog$Builder2.a;
                            ceVar2.S = M02;
                            ceVar2.U = jh6.M0(2131750170, null);
                            alertDialog$Builder2.j(jh6.M0(2131751557, null), new yt0((Object) d3bVar4, (Object) q14, j13, (byte) 9));
                            alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (d3bVar4.z2 != null) {
                        e2 = d3bVar4.O1;
                        long j132 = e2;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, d3bVar4.H0, d3bVar4.getContext());
                        String M022 = jh6.M0(2131750171, null);
                        ce ceVar22 = alertDialog$Builder22.a;
                        ceVar22.S = M022;
                        ceVar22.U = jh6.M0(2131750170, null);
                        alertDialog$Builder22.j(jh6.M0(2131751557, null), new yt0((Object) d3bVar4, (Object) q14, j132, (byte) 9));
                        alertDialog$Builder22.g(jh6.M0(2131752564, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                d3bVar.Q1(true);
                break;
            case 25:
                d3bVar.N1();
                break;
            case 26:
                d3bVar.K1();
                break;
            case 27:
                TL_stars.TL_starGiftUnique x1 = d3bVar.x1();
                new v08(d3bVar.a, fi3.n(x1.owner_id), new nza(d3bVar, (byte) 3), d3bVar.H0, d3bVar.getContext(), x1).show();
                break;
            case 28:
                TL_stars.TL_starGiftUnique x12 = d3bVar.x1();
                new q15(d3bVar.a, fi3.n(x12.owner_id), new nza(d3bVar, (byte) 5), d3bVar.H0, d3bVar.getContext(), x12).show();
                break;
            default:
                d3bVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique x13 = d3bVar.x1();
                if (S != null && x13 != null) {
                    am3 am3Var = new am3(ah4.j(4, "onlySelect", "dialogsType", true));
                    am3Var.E2 = new zb8(d3bVar, x13, am3Var, b3);
                    S.presentFragment(am3Var);
                    break;
                }
                break;
        }
    }
}
