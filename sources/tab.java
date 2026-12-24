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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;

    public /* synthetic */ tab(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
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
        tdb tdbVar;
        String str;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        ogb C;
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
        keb kebVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 14;
        byte b3 = 0;
        byte b4 = 1;
        long j5 = 0;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                ieb iebVar = mebVar.Z1;
                f81 f81Var = mebVar.e2;
                udb udbVar = mebVar.M2.h;
                ImageReceiver imageReceiver = (udbVar == null || (tdbVar = udbVar.c) == null) ? null : ((wdb) tdbVar).d;
                yg0 yg0Var = iebVar.d[0];
                if (imageReceiver != null && yg0Var != null && yg0Var.getImageReceiver() != null) {
                    vj9 x = imageReceiver.x();
                    vj9 x2 = yg0Var.getImageReceiver().x();
                    if (x2 != null) {
                        if (x != null) {
                            x2.P(false, x.p());
                        }
                    } else if (x != null) {
                        imageReceiver.f();
                        yg0Var.setImageDrawable(x);
                    }
                }
                iebVar.b.setAlpha(1.0f);
                iebVar.c.setAlpha(0.0f);
                if (!mebVar.o2 || mebVar.T1 == null || mebVar.D2 == null || mebVar.v1() < 0 || mebVar.D2.b(mebVar.v1()) < 0) {
                    f81Var.setFilled(true);
                    f81Var.i(xo6.M0(2131747393, null), true, true);
                    f81Var.g(null, true);
                    f81Var.setOnClickListener(new qab(mebVar, (byte) 17));
                    break;
                } else {
                    f81Var.setFilled(false);
                    int b5 = mebVar.D2.b(mebVar.v1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) xo6.M0(2131749722, null));
                    Object obj = mebVar.D2.get(b5);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new co(document, f81Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    f81Var.i(spannableStringBuilder, r5, r5);
                    f81Var.g(null, r5);
                    f81Var.setOnClickListener(new sab(mebVar, b5, r5));
                    break;
                }
                break;
            case 1:
                if (mebVar.q1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(mebVar.q1().title);
                    sb.append(" #");
                    str = yz6.k(mebVar.q1().num, ',', sb);
                } else {
                    str = "";
                }
                w51 I = mebVar.j().I(R.raw.gift_upgrade, xo6.M0(2131749716, null), cn.W2(xo6.a0(null, null, 2131749717, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                ps4 ps4Var = mebVar.U1;
                if (ps4Var != null) {
                    ps4Var.c(true);
                    break;
                }
                break;
            case 2:
                mebVar.m1.B0(((meb) mebVar.S2.d).R2.length - 1);
                break;
            case 3:
                mebVar.dismiss();
                break;
            case 4:
                if (mebVar.w3 != null) {
                    long j6 = 0;
                    for (int i4 = 0; i4 < mebVar.w3.invoice.prices.size(); i4++) {
                        j6 += mebVar.w3.invoice.prices.get(i4).amount;
                    }
                    Context context = mebVar.getContext();
                    ArrayList arrayList = mebVar.t3;
                    h8c h8cVar = mebVar.K0;
                    keb kebVar2 = new keb(context, h8cVar);
                    kebVar2.U1 = arrayList;
                    float f = kebVar2.v0 / cn.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(kebVar2.getContext(), R.drawable.star, 0, 0, h8cVar);
                    kebVar2.V1 = limitPreviewView;
                    float f2 = 14.0f;
                    limitPreviewView.setTranslationY(-cn.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = mgf.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = kebVar2.R1;
                    linearLayout.addView(limitPreviewView, s);
                    kebVar2.U0(j6);
                    int i5 = l8c.A6;
                    TextView b6 = lpf.b(context, 20.0f, i5, true, null);
                    dg9.q(b6, 17, null, 2131749735);
                    kebVar2.setTitle(xo6.M0(2131749735, null));
                    linearLayout.addView(b6, mgf.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b7 = lpf.b(context, 14.0f, i5, false, null);
                    dg9.q(b7, 17, null, 2131749736);
                    linearLayout.addView(b7, mgf.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(kebVar2.a).getCurrentTime();
                    r3c r3cVar = new r3c(context, h8cVar);
                    int i6 = 0;
                    boolean z4 = false;
                    while (true) {
                        float f3 = f2;
                        if (i6 >= arrayList.size()) {
                            if (!z4) {
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj2 = arrayList.get(i7);
                                    i7++;
                                    TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2 = (TL_stars.StarGiftUpgradePrice) obj2;
                                    Date date = new Date(starGiftUpgradePrice2.date * 1000);
                                    r3cVar.g(xo6.D0().o0().format(date) + ", " + xo6.D0().p0().format(date), djb.j1(false, "⭐️ ".concat(xo6.E((int) starGiftUpgradePrice2.upgrade_stars, ',')), 0.8f, null), null, null);
                                }
                            }
                            float f4 = f + f3;
                            linearLayout.addView(r3cVar, mgf.s(-1, -2, 7, f4, 16.0f, f4, 15.0f));
                            TextView b8 = lpf.b(context, 12.0f, l8c.s6, false, null);
                            dg9.q(b8, 17, null, 2131749738);
                            linearLayout.addView(b8, mgf.t(-1, -2, 17, 32, 0, 32, 15));
                            float f5 = kebVar2.v0 / cn.p;
                            FrameLayout frameLayout = new FrameLayout(kebVar2.getContext());
                            kebVar2.S1 = frameLayout;
                            n9c.h(l8c.b5, kebVar2.K0, frameLayout);
                            View view = new View(kebVar2.getContext());
                            n9c.h(l8c.X6, kebVar2.K0, view);
                            kebVar2.S1.addView(view, mgf.a(-1.0f, 1.0f / cn.p, 55));
                            f81 f81Var2 = new f81(kebVar2.K0, kebVar2.getContext(), true);
                            kebVar2.T1 = f81Var2;
                            float f6 = f5 + 16.0f;
                            kebVar2.S1.addView(f81Var2, mgf.d(-1, 48.0f, j38.D1, f6, 16.0f, f6, 16.0f));
                            kebVar2.b.addView(kebVar2.S1, mgf.e(-1, -2, 87));
                            uo9 uo9Var = kebVar2.m1;
                            uo9Var.setPadding(uo9Var.getPaddingLeft(), uo9Var.getPaddingTop(), uo9Var.getPaddingRight(), cn.M(80.0f) + uo9Var.getPaddingBottom());
                            kebVar2.T1.i(meb.k2(xo6.M0(2131743334, null)), false, true);
                            kebVar2.T1.setOnClickListener(new rxa(kebVar2, (byte) 11));
                            mebVar.n2 = kebVar2;
                            kebVar2.show();
                            break;
                        } else {
                            if (currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i)).date)) {
                                Date date2 = new Date(r11.date * 1000);
                                r3cVar.g(xo6.D0().o0().format(date2) + ", " + xo6.D0().p0().format(date2), djb.j1(false, "⭐️ ".concat(xo6.E((int) r11.upgrade_stars, ',')), 0.8f, null), null, null);
                                z4 = true;
                            }
                            i6++;
                            f2 = f3;
                        }
                    }
                }
                break;
            case 5:
                e T = LaunchActivity.T();
                mebVar.dismiss();
                if (T != null) {
                    T.presentFragment(new d2c());
                    break;
                }
                break;
            case 6:
                mebVar.dismiss();
                break;
            case 7:
                new z19((e) new mx0(mebVar, b2), 12, false).show();
                break;
            case 8:
                eb9 eb9Var = mebVar.o3;
                if (eb9Var != null) {
                    eb9Var.run();
                }
                mebVar.dismiss();
                break;
            case 9:
                eb9 eb9Var2 = mebVar.o3;
                if (eb9Var2 != null) {
                    eb9Var2.run();
                }
                mebVar.dismiss();
                break;
            case 10:
                new iq5(mebVar.getContext()).show();
                break;
            case 11:
                eb9 eb9Var3 = mebVar.o3;
                if (eb9Var3 != null) {
                    eb9Var3.run();
                }
                mebVar.dismiss();
                break;
            case 12:
                mebVar.e2.setLoading(false);
                mebVar.D2(0, true, null);
                break;
            case 13:
                meb mebVar2 = this.b;
                f81 f81Var3 = mebVar2.e2;
                if (!f81Var3.U) {
                    TL_stars.InputSavedStarGift t1 = mebVar2.t1();
                    fi7 fi7Var = mebVar2.E2;
                    if (fi7Var == null || (message = fi7Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = mebVar2.C2;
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
                    f81Var3.setLoading(true);
                    TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift = new TLMethod_payments_saveStarGift();
                    tLMethod_payments_saveStarGift.unsave = z5;
                    tLMethod_payments_saveStarGift.stargift = t1;
                    if (mebVar2.C2 == null || (C = ygb.v(mebVar2.a, false).C(mebVar2.R1, false)) == null) {
                        z2 = false;
                    } else {
                        C.n(mebVar2.C2, tLMethod_payments_saveStarGift.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(mebVar2.a).sendRequest(tLMethod_payments_saveStarGift, new ie7(mebVar2, z2, document3, z5, tLMethod_payments_saveStarGift));
                    break;
                }
                break;
            case 14:
                final meb mebVar3 = this.b;
                long e = hwc.h(mebVar3.a).e();
                final TL_stars.InputSavedStarGift t12 = mebVar3.t1();
                if (t12 != null) {
                    fi7 fi7Var2 = mebVar3.E2;
                    if (fi7Var2 != null) {
                        i2 = fi7Var2.k.date;
                        boolean a4 = fi7Var2.a4();
                        TLRPC.Message message3 = mebVar3.E2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                long n2 = peer != null ? km3.n(peer) : a4 ? fi7.E0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? km3.n(peer2) : a4 ? e : fi7.E0(mebVar3.E2.k);
                                j = 2666000;
                                j2 = tL_messageActionStarGift2.convert_stars;
                                long j7 = n2;
                                j3 = e;
                                j4 = j7;
                            }
                        }
                    } else {
                        j = 2666000;
                        TL_stars.SavedStarGift savedStarGift2 = mebVar3.C2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : km3.n(savedStarGift2.from_id);
                            j2 = mebVar3.C2.convert_stars;
                            j3 = e;
                            j4 = mebVar3.R1;
                        }
                    }
                    int max = Math.max(1, (((int) pq7.v1(mebVar3.a).r4.K3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(mebVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mebVar3.K0, mebVar3.getContext());
                    String M0 = xo6.M0(2131750105, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = cn.W2(xo6.G(max, "Gift2ConvertText2", (uwc.C(n) || n == j) ? xo6.M0(2131744399, null) : km3.s(n), xo6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j4;
                    final long j9 = j3;
                    final long j10 = j2;
                    alertDialog$Builder.j(xo6.M0(2131750112, null), new we() { // from class: jcb
                        @Override // we
                        public final void y(ef efVar2, int i8) {
                            meb mebVar4 = meb.this;
                            TL_stars.InputSavedStarGift inputSavedStarGift = t12;
                            long j11 = j8;
                            long j12 = j9;
                            long j13 = j10;
                            mebVar4.getClass();
                            ef efVar3 = new ef(3, null, a.b);
                            efVar3.r(500L);
                            TLMethod_payments_convertStarGift tLMethod_payments_convertStarGift = new TLMethod_payments_convertStarGift();
                            tLMethod_payments_convertStarGift.stargift = inputSavedStarGift;
                            ConnectionsManager.getInstance(mebVar4.a).sendRequest(tLMethod_payments_convertStarGift, new hbb(mebVar4, efVar3, j11, j12, j13));
                        }
                    });
                    j19.z(null, 2131752532, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                pr2[] pr2VarArr = mebVar.x3;
                f81 f81Var4 = mebVar.e2;
                if (mebVar.c3.b == 1 && !mebVar.L) {
                    TL_stars.InputSavedStarGift t13 = mebVar.t1();
                    fi7 fi7Var3 = mebVar.E2;
                    if (fi7Var3 != null) {
                        TLRPC.MessageAction messageAction3 = fi7Var3.k.action;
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
                        TL_stars.SavedStarGift savedStarGift3 = mebVar.C2;
                        if (savedStarGift3 != null) {
                            long j12 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j12 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(mebVar.a).getCurrentTime();
                    if (mebVar.u3 != null) {
                        for (int i8 = 0; i8 < mebVar.u3.size(); i8++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) mebVar.u3.get(i8);
                            if (starGiftUpgradePrice.date >= currentTime2) {
                                i3 = i8;
                                if (mebVar.w3 != null) {
                                    for (int i9 = 0; i9 < mebVar.w3.invoice.prices.size(); i9++) {
                                        j5 += mebVar.w3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j13 = j5;
                                if (i3 > 0 && !mebVar.v3) {
                                    mebVar.v3 = true;
                                    if (mebVar.u3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            mebVar.u3.remove(0);
                                        }
                                    }
                                    TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = pq7.v1(mebVar.a).m1(mebVar.R1);
                                        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = mebVar.t2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = t13;
                                        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = sz0.u(mebVar.K0, false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                    }
                                    ConnectionsManager.getInstance(mebVar.a).sendRequest(tLMethod_payments_getPaymentForm, new kcb(mebVar, b4));
                                }
                                if (z3) {
                                    f81Var4.i(djb.c1(xo6.a0(null, null, 2131749744, Long.valueOf(j13)), 1.13f, pr2VarArr), true, true);
                                } else {
                                    f81Var4.i(djb.c1(xo6.a0(null, null, 2131749945, Long.valueOf(j13)), 1.13f, pr2VarArr), true, true);
                                }
                                kebVar = mebVar.n2;
                                if (kebVar != null) {
                                    kebVar.U0(j13);
                                }
                                if (starGiftUpgradePrice == null) {
                                    int i11 = starGiftUpgradePrice.date - currentTime2;
                                    String h0 = i11 < 86400 ? cn.h0(i11, false, true) : xo6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    jp jpVar = f81Var4.e;
                                    jpVar.E = false;
                                    jpVar.F = true;
                                    jpVar.G = true;
                                    jpVar.H = false;
                                    jpVar.I = false;
                                    f81Var4.g(xo6.a0(null, null, 2131749743, h0), true);
                                    cn.h3(mebVar.y3, 1000L);
                                    break;
                                } else {
                                    f81Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    i3 = -1;
                    if (mebVar.w3 != null) {
                    }
                    long j132 = j5;
                    if (i3 > 0) {
                        mebVar.v3 = true;
                        if (mebVar.u3 != null) {
                        }
                        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm2 = new TLMethod_payments_getPaymentForm();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = sz0.u(mebVar.K0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(mebVar.a).sendRequest(tLMethod_payments_getPaymentForm2, new kcb(mebVar, b4));
                    }
                    if (z3) {
                    }
                    kebVar = mebVar.n2;
                    if (kebVar != null) {
                    }
                    if (starGiftUpgradePrice == null) {
                    }
                }
                break;
            case 16:
                mebVar.onBackPressed();
                break;
            case 17:
                TL_stars.SavedStarGift savedStarGift4 = mebVar.C2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    ogb C2 = ygb.v(mebVar.a, false).C(mebVar.R1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = mebVar.C2;
                        C2.n(savedStarGift5, savedStarGift5.unsaved);
                    }
                    TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift2 = new TLMethod_payments_saveStarGift();
                    tLMethod_payments_saveStarGift2.stargift = mebVar.t1();
                    tLMethod_payments_saveStarGift2.unsave = mebVar.C2.unsaved;
                    ConnectionsManager.getInstance(mebVar.a).sendRequest(tLMethod_payments_saveStarGift2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = mebVar.C2;
                boolean z6 = savedStarGift6.pinned_to_top;
                if (((pgb) mebVar.D2).r(savedStarGift6, !z6, false)) {
                    new rb9(mebVar.getContext(), mebVar.R1, mebVar.C2, mebVar.K0, new cbb(mebVar, b3)).show();
                    break;
                } else if (z6) {
                    ax2.v(null, 2131749747, mebVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    mebVar.j().I(R.raw.ic_pin, xo6.M0(2131749954, null), xo6.M0(2131749955, null)).j();
                    break;
                }
            case 18:
                mebVar.f2();
                break;
            case 19:
                mebVar.W1();
                break;
            case 20:
                mebVar.V1();
                break;
            case 21:
                mebVar.X1();
                break;
            case 22:
                long p1 = mebVar.p1();
                if (p1 != 0) {
                    mebVar.Y1(p1);
                    break;
                }
                break;
            case 23:
                meb mebVar4 = this.b;
                TL_stars.InputSavedStarGift t14 = mebVar4.t1();
                if (t14 != null) {
                    long e2 = hwc.h(mebVar4.a).e();
                    fi7 fi7Var4 = mebVar4.E2;
                    if (fi7Var4 != null && (message2 = fi7Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = km3.n(peer3);
                            }
                            long j14 = e2;
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, mebVar4.K0, mebVar4.getContext());
                            String M02 = xo6.M0(2131750097, null);
                            ef efVar2 = alertDialog$Builder2.a;
                            efVar2.V = M02;
                            efVar2.X = xo6.M0(2131750096, null);
                            alertDialog$Builder2.j(xo6.M0(2131751521, null), new mv0((Object) mebVar4, (Object) t14, j14, (byte) 9));
                            alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (mebVar4.C2 != null) {
                        e2 = mebVar4.R1;
                        long j142 = e2;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, mebVar4.K0, mebVar4.getContext());
                        String M022 = xo6.M0(2131750097, null);
                        ef efVar22 = alertDialog$Builder22.a;
                        efVar22.V = M022;
                        efVar22.X = xo6.M0(2131750096, null);
                        alertDialog$Builder22.j(xo6.M0(2131751521, null), new mv0((Object) mebVar4, (Object) t14, j142, (byte) 9));
                        alertDialog$Builder22.g(xo6.M0(2131752532, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                mebVar.T1(true);
                break;
            case 25:
                mebVar.Q1();
                break;
            case 26:
                mebVar.N1();
                break;
            case 27:
                mebVar.y2();
                break;
            case 28:
                mebVar.w2();
                break;
            default:
                mebVar.dismiss();
                e T2 = LaunchActivity.T();
                TL_stars.TL_starGiftUnique A1 = mebVar.A1();
                if (T2 != null && A1 != null) {
                    gq3 gq3Var = new gq3(rl4.k(4, "onlySelect", "dialogsType", true));
                    gq3Var.H2 = new kl8(mebVar, A1, gq3Var, b2);
                    T2.presentFragment(gq3Var);
                    break;
                }
                break;
        }
    }
}
