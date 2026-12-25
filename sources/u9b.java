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
import org.telegram.tlgen.TLMethod_payments_convertStarGift;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class u9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;

    public /* synthetic */ u9b(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x01b5, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01a2, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b7, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e8  */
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
        ucb ucbVar;
        String str;
        LinearLayout linearLayout;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        pfb C;
        TLRPC.Message message;
        long j;
        int i2;
        long n;
        long j2;
        long j3;
        long j4;
        String str2;
        boolean z3;
        TL_stars.StarGiftUpgradePrice starGiftUpgradePrice;
        int i3;
        ldb ldbVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 14;
        byte b3 = 0;
        byte b4 = 1;
        long j5 = 0;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                jdb jdbVar = ndbVar.Z1;
                d81 d81Var = ndbVar.e2;
                vcb vcbVar = ndbVar.M2.h;
                ImageReceiver imageReceiver = (vcbVar == null || (ucbVar = vcbVar.c) == null) ? null : ((xcb) ucbVar).d;
                yg0 yg0Var = jdbVar.d[0];
                if (imageReceiver != null && yg0Var != null && yg0Var.getImageReceiver() != null) {
                    vi9 x = imageReceiver.x();
                    vi9 x2 = yg0Var.getImageReceiver().x();
                    if (x2 != null) {
                        if (x != null) {
                            x2.P(false, x.p());
                        }
                    } else if (x != null) {
                        imageReceiver.f();
                        yg0Var.setImageDrawable(x);
                    }
                }
                jdbVar.b.setAlpha(1.0f);
                jdbVar.c.setAlpha(0.0f);
                if (!ndbVar.o2 || ndbVar.T1 == null || ndbVar.D2 == null || ndbVar.v1() < 0 || ndbVar.D2.b(ndbVar.v1()) < 0) {
                    d81Var.setFilled(true);
                    d81Var.i(uo6.M0(2131747396, null), true, true);
                    d81Var.g(null, true);
                    d81Var.setOnClickListener(new r9b(ndbVar, (byte) 16));
                    break;
                } else {
                    d81Var.setFilled(false);
                    int b5 = ndbVar.D2.b(ndbVar.v1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) uo6.M0(2131749721, null));
                    Object obj = ndbVar.D2.get(b5);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new co(document, d81Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    d81Var.i(spannableStringBuilder, r5, r5);
                    d81Var.g(null, r5);
                    d81Var.setOnClickListener(new t9b(ndbVar, b5, r5));
                    break;
                }
                break;
            case 1:
                if (ndbVar.q1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ndbVar.q1().title);
                    sb.append(" #");
                    str = jz6.l(ndbVar.q1().num, ',', sb);
                } else {
                    str = "";
                }
                u51 I = ndbVar.j().I(R.raw.gift_upgrade, uo6.M0(2131749715, null), cn.W2(uo6.a0(null, null, 2131749716, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                ns4 ns4Var = ndbVar.U1;
                if (ns4Var != null) {
                    ns4Var.c(true);
                    break;
                }
                break;
            case 2:
                ndbVar.m1.B0(((ndb) ndbVar.S2.d).R2.length - 1);
                break;
            case 3:
                ndbVar.dismiss();
                break;
            case 4:
                if (ndbVar.w3 != null) {
                    long j6 = 0;
                    for (int i4 = 0; i4 < ndbVar.w3.invoice.prices.size(); i4++) {
                        j6 += ndbVar.w3.invoice.prices.get(i4).amount;
                    }
                    Context context = ndbVar.getContext();
                    ArrayList arrayList = ndbVar.t3;
                    z6c z6cVar = ndbVar.K0;
                    ldb ldbVar2 = new ldb(context, z6cVar);
                    ldbVar2.U1 = arrayList;
                    float f = ldbVar2.v0 / cn.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(ldbVar2.getContext(), R.drawable.star, 0, 0, z6cVar);
                    ldbVar2.V1 = limitPreviewView;
                    float f2 = 14.0f;
                    limitPreviewView.setTranslationY(-cn.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = eff.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout2 = ldbVar2.R1;
                    linearLayout2.addView(limitPreviewView, s);
                    ldbVar2.U0(j6);
                    int i5 = d7c.A6;
                    TextView b6 = eof.b(context, 20.0f, i5, true, null);
                    hd9.p(b6, 17, null, 2131749734);
                    ldbVar2.setTitle(uo6.M0(2131749734, null));
                    linearLayout2.addView(b6, eff.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b7 = eof.b(context, 14.0f, i5, false, null);
                    hd9.p(b7, 17, null, 2131749735);
                    linearLayout2.addView(b7, eff.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(ldbVar2.a).getCurrentTime();
                    l2c l2cVar = new l2c(context, z6cVar);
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
                                    l2cVar.g(uo6.D0().o0().format(date) + ", " + uo6.D0().p0().format(date), eib.j1(false, "⭐️ ".concat(uo6.E((int) starGiftUpgradePrice2.upgrade_stars, ',')), 0.8f, null), null, null);
                                }
                            }
                            float f4 = f + f3;
                            linearLayout3.addView(l2cVar, eff.s(-1, -2, 7, f4, 16.0f, f4, 15.0f));
                            TextView b8 = eof.b(context, 12.0f, d7c.s6, false, null);
                            hd9.p(b8, 17, null, 2131749737);
                            linearLayout3.addView(b8, eff.t(-1, -2, 17, 32, 0, 32, 15));
                            float f5 = ldbVar2.v0 / cn.p;
                            FrameLayout frameLayout = new FrameLayout(ldbVar2.getContext());
                            ldbVar2.S1 = frameLayout;
                            f8c.h(d7c.b5, ldbVar2.K0, frameLayout);
                            View view = new View(ldbVar2.getContext());
                            f8c.h(d7c.X6, ldbVar2.K0, view);
                            ldbVar2.S1.addView(view, eff.a(-1.0f, 1.0f / cn.p, 55));
                            d81 d81Var2 = new d81(ldbVar2.K0, ldbVar2.getContext(), true);
                            ldbVar2.T1 = d81Var2;
                            float f6 = f5 + 16.0f;
                            ldbVar2.S1.addView(d81Var2, eff.d(-1, 48.0f, v28.D1, f6, 16.0f, f6, 16.0f));
                            ldbVar2.b.addView(ldbVar2.S1, eff.e(-1, -2, 87));
                            un9 un9Var = ldbVar2.m1;
                            un9Var.setPadding(un9Var.getPaddingLeft(), un9Var.getPaddingTop(), un9Var.getPaddingRight(), cn.M(80.0f) + un9Var.getPaddingBottom());
                            ldbVar2.T1.i(ndb.k2(uo6.M0(2131743337, null)), false, true);
                            ldbVar2.T1.setOnClickListener(new usa(ldbVar2, (byte) 12));
                            ndbVar.n2 = ldbVar2;
                            ldbVar2.show();
                            break;
                        } else {
                            if (currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i)).date)) {
                                linearLayout = linearLayout2;
                                Date date2 = new Date(r12.date * 1000);
                                l2cVar.g(uo6.D0().o0().format(date2) + ", " + uo6.D0().p0().format(date2), eib.j1(false, "⭐️ ".concat(uo6.E((int) r12.upgrade_stars, ',')), 0.8f, null), null, null);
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
                e T = LaunchActivity.T();
                ndbVar.dismiss();
                if (T != null) {
                    T.presentFragment(new x0c());
                    break;
                }
                break;
            case 6:
                ndbVar.dismiss();
                break;
            case 7:
                new a19((e) new lx0(ndbVar, b2), 12, false).show();
                break;
            case 8:
                fa9 fa9Var = ndbVar.o3;
                if (fa9Var != null) {
                    fa9Var.run();
                }
                ndbVar.dismiss();
                break;
            case 9:
                fa9 fa9Var2 = ndbVar.o3;
                if (fa9Var2 != null) {
                    fa9Var2.run();
                }
                ndbVar.dismiss();
                break;
            case 10:
                new eq5(ndbVar.getContext()).show();
                break;
            case 11:
                fa9 fa9Var3 = ndbVar.o3;
                if (fa9Var3 != null) {
                    fa9Var3.run();
                }
                ndbVar.dismiss();
                break;
            case 12:
                ndbVar.e2.setLoading(false);
                ndbVar.D2(0, true, null);
                break;
            case 13:
                ndb ndbVar2 = this.b;
                d81 d81Var3 = ndbVar2.e2;
                if (!d81Var3.U) {
                    TL_stars.InputSavedStarGift t1 = ndbVar2.t1();
                    qh7 qh7Var = ndbVar2.E2;
                    if (qh7Var == null || (message = qh7Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = ndbVar2.C2;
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
                    boolean z5 = z;
                    d81Var3.setLoading(true);
                    TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift = new TLMethod_payments_saveStarGift();
                    tLMethod_payments_saveStarGift.unsave = z5;
                    tLMethod_payments_saveStarGift.stargift = t1;
                    if (ndbVar2.C2 == null || (C = zfb.v(ndbVar2.a, false).C(ndbVar2.R1, false)) == null) {
                        z2 = false;
                    } else {
                        C.n(ndbVar2.C2, tLMethod_payments_saveStarGift.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(ndbVar2.a).sendRequest(tLMethod_payments_saveStarGift, new sd7(ndbVar2, z2, document3, z5, tLMethod_payments_saveStarGift));
                    break;
                }
                break;
            case 14:
                final ndb ndbVar3 = this.b;
                long e = yuc.h(ndbVar3.a).e();
                final TL_stars.InputSavedStarGift t12 = ndbVar3.t1();
                if (t12 != null) {
                    qh7 qh7Var2 = ndbVar3.E2;
                    if (qh7Var2 != null) {
                        i2 = qh7Var2.k.date;
                        boolean a4 = qh7Var2.a4();
                        TLRPC.Message message3 = ndbVar3.E2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                long n2 = peer != null ? im3.n(peer) : a4 ? qh7.E0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? im3.n(peer2) : a4 ? e : qh7.E0(ndbVar3.E2.k);
                                j = 2666000;
                                j2 = tL_messageActionStarGift2.convert_stars;
                                long j7 = n2;
                                j3 = e;
                                j4 = j7;
                            }
                        }
                    } else {
                        j = 2666000;
                        TL_stars.SavedStarGift savedStarGift2 = ndbVar3.C2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : im3.n(savedStarGift2.from_id);
                            j2 = ndbVar3.C2.convert_stars;
                            j3 = e;
                            j4 = ndbVar3.R1;
                        }
                    }
                    int max = Math.max(1, (((int) cq7.w1(ndbVar3.a).r4.K3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(ndbVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ndbVar3.K0, ndbVar3.getContext());
                    String M0 = uo6.M0(2131750104, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = cn.W2(uo6.G(max, "Gift2ConvertText2", (lvc.C(n) || n == j) ? uo6.M0(2131744402, null) : im3.s(n), uo6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j4;
                    final long j9 = j3;
                    final long j10 = j2;
                    alertDialog$Builder.j(uo6.M0(2131750111, null), new we() { // from class: lbb
                        @Override // we
                        public final void y(ef efVar2, int i8) {
                            ndb ndbVar4 = ndb.this;
                            TL_stars.InputSavedStarGift inputSavedStarGift = t12;
                            long j11 = j8;
                            long j12 = j9;
                            long j13 = j10;
                            ndbVar4.getClass();
                            ef efVar3 = new ef(3, null, a.b);
                            efVar3.r(500L);
                            TLMethod_payments_convertStarGift tLMethod_payments_convertStarGift = new TLMethod_payments_convertStarGift();
                            tLMethod_payments_convertStarGift.stargift = inputSavedStarGift;
                            ConnectionsManager.getInstance(ndbVar4.a).sendRequest(tLMethod_payments_convertStarGift, new iab(ndbVar4, efVar3, j11, j12, j13));
                        }
                    });
                    k09.z(null, 2131752532, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                nr2[] nr2VarArr = ndbVar.x3;
                d81 d81Var4 = ndbVar.e2;
                if (ndbVar.c3.b == 1 && !ndbVar.L) {
                    TL_stars.InputSavedStarGift t13 = ndbVar.t1();
                    qh7 qh7Var3 = ndbVar.E2;
                    if (qh7Var3 != null) {
                        TLRPC.MessageAction messageAction3 = qh7Var3.k.action;
                        if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction3;
                            long j11 = tL_messageActionStarGift3.upgrade_stars;
                            str2 = tL_messageActionStarGift3.prepaid_upgrade_hash;
                            if (j11 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    } else {
                        TL_stars.SavedStarGift savedStarGift3 = ndbVar.C2;
                        if (savedStarGift3 != null) {
                            long j12 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j12 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(ndbVar.a).getCurrentTime();
                    if (ndbVar.u3 != null) {
                        for (int i8 = 0; i8 < ndbVar.u3.size(); i8++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) ndbVar.u3.get(i8);
                            if (starGiftUpgradePrice.date >= currentTime2) {
                                i3 = i8;
                                if (ndbVar.w3 != null) {
                                    for (int i9 = 0; i9 < ndbVar.w3.invoice.prices.size(); i9++) {
                                        j5 += ndbVar.w3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j13 = j5;
                                if (i3 > 0 && !ndbVar.v3) {
                                    ndbVar.v3 = true;
                                    if (ndbVar.u3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            ndbVar.u3.remove(0);
                                        }
                                    }
                                    TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = cq7.w1(ndbVar.a).n1(ndbVar.R1);
                                        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = ndbVar.t2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = t13;
                                        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = rz0.u(ndbVar.K0, false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                    }
                                    ConnectionsManager.getInstance(ndbVar.a).sendRequest(tLMethod_payments_getPaymentForm, new mbb(ndbVar, b4));
                                }
                                if (z3) {
                                    d81Var4.i(eib.c1(uo6.a0(null, null, 2131749743, Long.valueOf(j13)), 1.13f, nr2VarArr), true, true);
                                } else {
                                    d81Var4.i(eib.c1(uo6.a0(null, null, 2131749944, Long.valueOf(j13)), 1.13f, nr2VarArr), true, true);
                                }
                                ldbVar = ndbVar.n2;
                                if (ldbVar != null) {
                                    ldbVar.U0(j13);
                                }
                                if (starGiftUpgradePrice == null) {
                                    int i11 = starGiftUpgradePrice.date - currentTime2;
                                    String h0 = i11 < 86400 ? cn.h0(i11, false, true) : uo6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    jp jpVar = d81Var4.e;
                                    jpVar.E = false;
                                    jpVar.F = true;
                                    jpVar.G = true;
                                    jpVar.H = false;
                                    jpVar.I = false;
                                    d81Var4.g(uo6.a0(null, null, 2131749742, h0), true);
                                    cn.h3(ndbVar.y3, 1000L);
                                    break;
                                } else {
                                    d81Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    i3 = -1;
                    if (ndbVar.w3 != null) {
                    }
                    long j132 = j5;
                    if (i3 > 0) {
                        ndbVar.v3 = true;
                        if (ndbVar.u3 != null) {
                        }
                        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm2 = new TLMethod_payments_getPaymentForm();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = rz0.u(ndbVar.K0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(ndbVar.a).sendRequest(tLMethod_payments_getPaymentForm2, new mbb(ndbVar, b4));
                    }
                    if (z3) {
                    }
                    ldbVar = ndbVar.n2;
                    if (ldbVar != null) {
                    }
                    if (starGiftUpgradePrice == null) {
                    }
                }
                break;
            case 16:
                ndbVar.onBackPressed();
                break;
            case 17:
                TL_stars.SavedStarGift savedStarGift4 = ndbVar.C2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    pfb C2 = zfb.v(ndbVar.a, false).C(ndbVar.R1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = ndbVar.C2;
                        C2.n(savedStarGift5, savedStarGift5.unsaved);
                    }
                    TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift2 = new TLMethod_payments_saveStarGift();
                    tLMethod_payments_saveStarGift2.stargift = ndbVar.t1();
                    tLMethod_payments_saveStarGift2.unsave = ndbVar.C2.unsaved;
                    ConnectionsManager.getInstance(ndbVar.a).sendRequest(tLMethod_payments_saveStarGift2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = ndbVar.C2;
                boolean z6 = savedStarGift6.pinned_to_top;
                if (((qfb) ndbVar.D2).r(savedStarGift6, !z6, false)) {
                    new sa9(ndbVar.getContext(), ndbVar.R1, ndbVar.C2, ndbVar.K0, new cab(ndbVar, b3)).show();
                    break;
                } else if (z6) {
                    yw2.v(null, 2131749746, ndbVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    ndbVar.j().I(R.raw.ic_pin, uo6.M0(2131749953, null), uo6.M0(2131749954, null)).j();
                    break;
                }
            case 18:
                ndbVar.f2();
                break;
            case 19:
                ndbVar.W1();
                break;
            case 20:
                ndbVar.V1();
                break;
            case 21:
                ndbVar.X1();
                break;
            case 22:
                long p1 = ndbVar.p1();
                if (p1 != 0) {
                    ndbVar.Y1(p1);
                    break;
                }
                break;
            case 23:
                ndb ndbVar4 = this.b;
                TL_stars.InputSavedStarGift t14 = ndbVar4.t1();
                if (t14 != null) {
                    long e2 = yuc.h(ndbVar4.a).e();
                    qh7 qh7Var4 = ndbVar4.E2;
                    if (qh7Var4 != null && (message2 = qh7Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = im3.n(peer3);
                            }
                            long j14 = e2;
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ndbVar4.K0, ndbVar4.getContext());
                            String M02 = uo6.M0(2131750096, null);
                            ef efVar2 = alertDialog$Builder2.a;
                            efVar2.V = M02;
                            efVar2.X = uo6.M0(2131750095, null);
                            alertDialog$Builder2.j(uo6.M0(2131751521, null), new lv0((Object) ndbVar4, (Object) t14, j14, (byte) 9));
                            alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (ndbVar4.C2 != null) {
                        e2 = ndbVar4.R1;
                        long j142 = e2;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, ndbVar4.K0, ndbVar4.getContext());
                        String M022 = uo6.M0(2131750096, null);
                        ef efVar22 = alertDialog$Builder22.a;
                        efVar22.V = M022;
                        efVar22.X = uo6.M0(2131750095, null);
                        alertDialog$Builder22.j(uo6.M0(2131751521, null), new lv0((Object) ndbVar4, (Object) t14, j142, (byte) 9));
                        alertDialog$Builder22.g(uo6.M0(2131752532, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                ndbVar.T1(true);
                break;
            case 25:
                ndbVar.Q1();
                break;
            case 26:
                ndbVar.N1();
                break;
            case 27:
                ndbVar.y2();
                break;
            case 28:
                ndbVar.w2();
                break;
            default:
                ndbVar.dismiss();
                e T2 = LaunchActivity.T();
                TL_stars.TL_starGiftUnique A1 = ndbVar.A1();
                if (T2 != null && A1 != null) {
                    eq3 eq3Var = new eq3(pl4.k(4, "onlySelect", "dialogsType", true));
                    eq3Var.H2 = new jk8(ndbVar, A1, eq3Var, b2);
                    T2.presentFragment(eq3Var);
                    break;
                }
                break;
        }
    }
}
