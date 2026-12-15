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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4b b;

    public /* synthetic */ b1b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x01cc, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01b8, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01ce, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0231  */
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
        z3b z3bVar;
        String str;
        int i;
        boolean z;
        boolean z2;
        TLRPC.Document document2;
        boolean z3;
        u6b C;
        TLRPC.Message message;
        long j;
        int i2;
        long n;
        long j2;
        long j3;
        long j4;
        String str2;
        boolean z4;
        long j5;
        TL_stars.StarGiftUpgradePrice starGiftUpgradePrice;
        int i3;
        r4b r4bVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 1;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                p4b p4bVar = t4bVar.W1;
                o61 o61Var = t4bVar.b2;
                a4b a4bVar = t4bVar.J2.h;
                ImageReceiver imageReceiver = (a4bVar == null || (z3bVar = a4bVar.c) == null) ? null : ((c4b) z3bVar).d;
                mf0 mf0Var = p4bVar.d[0];
                if (imageReceiver != null && mf0Var != null && mf0Var.getImageReceiver() != null) {
                    eb9 y = imageReceiver.y();
                    eb9 y2 = mf0Var.getImageReceiver().y();
                    if (y2 != null) {
                        if (y != null) {
                            y2.P(false, y.p());
                        }
                    } else if (y != null) {
                        imageReceiver.f();
                        mf0Var.setImageDrawable(y);
                    }
                }
                p4bVar.b.setAlpha(1.0f);
                p4bVar.c.setAlpha(0.0f);
                if (!t4bVar.l2 || t4bVar.Q1 == null || t4bVar.A2 == null || t4bVar.s1() < 0 || t4bVar.A2.b(t4bVar.s1()) < 0) {
                    o61Var.setFilled(true);
                    o61Var.i(ii6.M0(2131747473, null), true, true);
                    o61Var.g(null, true);
                    o61Var.setOnClickListener(new z0b(t4bVar, (byte) 13));
                    break;
                } else {
                    o61Var.setFilled(false);
                    int b3 = t4bVar.A2.b(t4bVar.s1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ii6.M0(2131749792, null));
                    Object obj = t4bVar.A2.get(b3);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new bn(document, o61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    o61Var.i(spannableStringBuilder, r5, r5);
                    o61Var.g(null, r5);
                    o61Var.setOnClickListener(new a1b(t4bVar, b3, r5));
                    break;
                }
                break;
            case 1:
                if (t4bVar.n1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(t4bVar.n1().title);
                    sb.append(" #");
                    str = e37.m(t4bVar.n1().num, ',', sb);
                } else {
                    str = "";
                }
                e41 I = t4bVar.j().I(R.raw.gift_upgrade, ii6.M0(2131749786, null), bm.V2(ii6.a0(null, null, 2131749787, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                rn4 rn4Var = t4bVar.R1;
                if (rn4Var != null) {
                    rn4Var.c(true);
                    break;
                }
                break;
            case 2:
                t4bVar.j1.A0(((t4b) t4bVar.O2.d).N2.length - 1);
                break;
            case 3:
                t4bVar.dismiss();
                break;
            case 4:
                if (t4bVar.q3 != null) {
                    long j6 = 0;
                    for (int i4 = 0; i4 < t4bVar.q3.invoice.prices.size(); i4++) {
                        j6 += t4bVar.q3.invoice.prices.get(i4).amount;
                    }
                    Context context = t4bVar.getContext();
                    ArrayList arrayList = t4bVar.n3;
                    ayb aybVar = t4bVar.H0;
                    r4b r4bVar2 = new r4b(context, aybVar);
                    r4bVar2.R1 = arrayList;
                    float f = r4bVar2.s0 / bm.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(r4bVar2.getContext(), R.drawable.star, 0, 0, aybVar);
                    r4bVar2.S1 = limitPreviewView;
                    float f2 = 14.0f;
                    limitPreviewView.setTranslationY(-bm.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = j3f.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = r4bVar2.O1;
                    linearLayout.addView(limitPreviewView, s);
                    r4bVar2.T0(j6);
                    int i5 = eyb.A6;
                    TextView b4 = mbf.b(context, 20.0f, i5, true, null);
                    qs9.p(b4, 17, null, 2131749805);
                    r4bVar2.setTitle(ii6.M0(2131749805, null));
                    linearLayout.addView(b4, j3f.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b5 = mbf.b(context, 14.0f, i5, false, null);
                    qs9.p(b5, 17, null, 2131749806);
                    linearLayout.addView(b5, j3f.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(r4bVar2.a).getCurrentTime();
                    mtb mtbVar = new mtb(context, aybVar);
                    int i6 = 0;
                    boolean z5 = false;
                    while (true) {
                        float f3 = f2;
                        if (i6 >= arrayList.size()) {
                            if (!z5) {
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj2 = arrayList.get(i7);
                                    i7++;
                                    TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2 = (TL_stars.StarGiftUpgradePrice) obj2;
                                    Date date = new Date(starGiftUpgradePrice2.date * 1000);
                                    mtbVar.g(ii6.D0().o0().format(date) + ", " + ii6.D0().p0().format(date), k9b.c1(false, "⭐️ ".concat(ii6.E((int) starGiftUpgradePrice2.upgrade_stars, ',')), 0.8f, null), null, null);
                                }
                            }
                            float f4 = f + f3;
                            linearLayout.addView(mtbVar, j3f.s(-1, -2, 7, f4, 16.0f, f4, 15.0f));
                            TextView b6 = mbf.b(context, 12.0f, eyb.s6, false, null);
                            qs9.p(b6, 17, null, 2131749808);
                            linearLayout.addView(b6, j3f.t(-1, -2, 17, 32, 0, 32, 15));
                            float f5 = r4bVar2.s0 / bm.p;
                            FrameLayout frameLayout = new FrameLayout(r4bVar2.getContext());
                            r4bVar2.P1 = frameLayout;
                            gzb.h(eyb.b5, r4bVar2.H0, frameLayout);
                            View view = new View(r4bVar2.getContext());
                            gzb.h(eyb.X6, r4bVar2.H0, view);
                            r4bVar2.P1.addView(view, j3f.a(-1.0f, 1.0f / bm.p, 55));
                            o61 o61Var2 = new o61(r4bVar2.H0, r4bVar2.getContext(), true);
                            r4bVar2.Q1 = o61Var2;
                            float f6 = f5 + 16.0f;
                            r4bVar2.P1.addView(o61Var2, j3f.d(-1, 48.0f, sv7.D1, f6, 16.0f, f6, 16.0f));
                            r4bVar2.b.addView(r4bVar2.P1, j3f.e(-1, -2, 87));
                            eg9 eg9Var = r4bVar2.j1;
                            eg9Var.setPadding(eg9Var.getPaddingLeft(), eg9Var.getPaddingTop(), eg9Var.getPaddingRight(), bm.M(80.0f) + eg9Var.getPaddingBottom());
                            r4bVar2.Q1.i(t4b.g2(ii6.M0(2131743446, null)), false, true);
                            r4bVar2.Q1.setOnClickListener(new nra(r4bVar2, (byte) 8));
                            t4bVar.k2 = r4bVar2;
                            r4bVar2.show();
                            break;
                        } else {
                            if (currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i)).date)) {
                                Date date2 = new Date(r15.date * 1000);
                                mtbVar.g(ii6.D0().o0().format(date2) + ", " + ii6.D0().p0().format(date2), k9b.c1(false, "⭐️ ".concat(ii6.E((int) r15.upgrade_stars, ',')), 0.8f, null), null, null);
                                z5 = true;
                            }
                            i6++;
                            f2 = f3;
                        }
                    }
                }
                break;
            case 5:
                e S = LaunchActivity.S();
                t4bVar.dismiss();
                if (S != null) {
                    S.presentFragment(new yrb());
                    break;
                }
                break;
            case 6:
                t4bVar.dismiss();
                break;
            case 7:
                new hk5(t4bVar.getContext()).show();
                break;
            case 8:
                new st8((e) new zv0(t4bVar, (byte) 14), 12, false).show();
                break;
            case 9:
                w29 w29Var = t4bVar.i3;
                if (w29Var != null) {
                    w29Var.run();
                }
                t4bVar.dismiss();
                break;
            case 10:
                w29 w29Var2 = t4bVar.i3;
                if (w29Var2 != null) {
                    w29Var2.run();
                }
                t4bVar.dismiss();
                break;
            case 11:
                w29 w29Var3 = t4bVar.i3;
                if (w29Var3 != null) {
                    w29Var3.run();
                }
                t4bVar.dismiss();
                break;
            case 12:
                t4b t4bVar2 = this.b;
                o61 o61Var3 = t4bVar2.b2;
                if (!o61Var3.R) {
                    TL_stars.InputSavedStarGift q1 = t4bVar2.q1();
                    bb7 bb7Var = t4bVar2.B2;
                    if (bb7Var == null || (message = bb7Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = t4bVar2.z2;
                        if (savedStarGift != null) {
                            z = true;
                            z2 = !savedStarGift.unsaved;
                            document2 = savedStarGift.gift.getDocument();
                        }
                    } else {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                            z2 = tL_messageActionStarGift.saved;
                            document2 = tL_messageActionStarGift.gift.getDocument();
                        } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                            z2 = tL_messageActionStarGiftUnique.saved;
                            document2 = tL_messageActionStarGiftUnique.gift.getDocument();
                        }
                        z = true;
                    }
                    TLRPC.Document document3 = document2;
                    boolean z6 = z2;
                    o61Var3.setLoading(z);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.unsave = z6;
                    savestargift.stargift = q1;
                    if (t4bVar2.z2 == null || (C = e7b.v(t4bVar2.a, false).C(t4bVar2.O1, false)) == null) {
                        z3 = false;
                    } else {
                        C.n(t4bVar2.z2, savestargift.unsave);
                        z3 = true;
                    }
                    ConnectionsManager.getInstance(t4bVar2.a).sendRequest(savestargift, new c77(t4bVar2, z3, document3, z6, savestargift));
                    break;
                }
                break;
            case 13:
                t4bVar.b2.setLoading(false);
                t4bVar.w2(0, true, null);
                break;
            case 14:
                final t4b t4bVar3 = this.b;
                final long e = glc.h(t4bVar3.a).e();
                final TL_stars.InputSavedStarGift q12 = t4bVar3.q1();
                if (q12 != null) {
                    bb7 bb7Var2 = t4bVar3.B2;
                    if (bb7Var2 != null) {
                        i2 = bb7Var2.k.date;
                        boolean Q3 = bb7Var2.Q3();
                        TLRPC.Message message3 = t4bVar3.B2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            j = 2666000;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                j3 = peer != null ? si3.n(peer) : Q3 ? bb7.B0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? si3.n(peer2) : Q3 ? e : bb7.B0(t4bVar3.B2.k);
                                j2 = tL_messageActionStarGift2.convert_stars;
                            }
                        }
                    } else {
                        j = 2666000;
                        TL_stars.SavedStarGift savedStarGift2 = t4bVar3.z2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : si3.n(savedStarGift2.from_id);
                            j2 = t4bVar3.z2.convert_stars;
                            j3 = t4bVar3.O1;
                        }
                    }
                    int max = Math.max(1, (((int) mj7.s1(t4bVar3.a).n4.E3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(t4bVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t4bVar3.H0, t4bVar3.getContext());
                    String M0 = ii6.M0(2131750175, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = bm.V2(ii6.G(max, "Gift2ConvertText2", (tlc.C(n) || n == j) ? ii6.M0(2131744509, null) : si3.s(n), ii6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j7 = j2;
                    final long j8 = j3;
                    alertDialog$Builder.j(ii6.M0(2131750182, null), new vd() { // from class: p2b
                        @Override // vd
                        public final void o(de deVar2, int i8) {
                            t4b t4bVar4 = t4b.this;
                            TL_stars.InputSavedStarGift inputSavedStarGift = q12;
                            long j9 = j8;
                            long j10 = e;
                            long j11 = j7;
                            t4bVar4.getClass();
                            de deVar3 = new de(3, null, a.b);
                            deVar3.r(500L);
                            TL_stars.convertStarGift convertstargift = new TL_stars.convertStarGift();
                            convertstargift.stargift = inputSavedStarGift;
                            ConnectionsManager.getInstance(t4bVar4.a).sendRequest(convertstargift, new g1b(t4bVar4, deVar3, j9, j10, j11));
                        }
                    });
                    dt8.z(null, 2131752564, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                Bundle bundle = new Bundle();
                long j9 = t4bVar.O1;
                if (j9 >= 0) {
                    bundle.putLong("user_id", j9);
                } else {
                    bundle.putLong("chat_id", -j9);
                }
                if (j9 == glc.h(t4bVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                t4b.d2(new ProfileActivity(bundle, null));
                break;
            case 16:
                ip2[] ip2VarArr = t4bVar.r3;
                o61 o61Var4 = t4bVar.b2;
                if (t4bVar.W2.b == 1 && !t4bVar.I) {
                    TL_stars.InputSavedStarGift q13 = t4bVar.q1();
                    bb7 bb7Var3 = t4bVar.B2;
                    if (bb7Var3 != null) {
                        TLRPC.MessageAction messageAction3 = bb7Var3.k.action;
                        if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction3;
                            j4 = 0;
                            long j10 = tL_messageActionStarGift3.upgrade_stars;
                            str2 = tL_messageActionStarGift3.prepaid_upgrade_hash;
                            if (j10 <= 0) {
                                break;
                            }
                            z4 = false;
                        }
                    } else {
                        j4 = 0;
                        TL_stars.SavedStarGift savedStarGift3 = t4bVar.z2;
                        if (savedStarGift3 != null) {
                            long j11 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j11 <= 0) {
                                break;
                            }
                            z4 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(t4bVar.a).getCurrentTime();
                    if (t4bVar.o3 != null) {
                        j5 = j4;
                        for (int i8 = 0; i8 < t4bVar.o3.size(); i8++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) t4bVar.o3.get(i8);
                            if (starGiftUpgradePrice.date >= currentTime2) {
                                i3 = i8;
                                if (t4bVar.q3 != null) {
                                    for (int i9 = 0; i9 < t4bVar.q3.invoice.prices.size(); i9++) {
                                        j5 += t4bVar.q3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j12 = j5;
                                if (i3 > 0 && !t4bVar.p3) {
                                    t4bVar.p3 = true;
                                    if (t4bVar.o3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            t4bVar.o3.remove(0);
                                        }
                                    }
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = mj7.s1(t4bVar.a).j1(t4bVar.O1);
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = t4bVar.q2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = q13;
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = fy0.u(t4bVar.H0, false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                        tL_payments_getPaymentForm.flags |= 1;
                                    }
                                    ConnectionsManager.getInstance(t4bVar.a).sendRequest(tL_payments_getPaymentForm, new r2b(t4bVar, b2));
                                }
                                if (z4) {
                                    o61Var4.i(k9b.V0(ii6.a0(null, null, 2131749814, Long.valueOf(j12)), 1.13f, ip2VarArr), true, true);
                                } else {
                                    o61Var4.i(k9b.V0(ii6.a0(null, null, 2131750015, Long.valueOf(j12)), 1.13f, ip2VarArr), true, true);
                                }
                                r4bVar = t4bVar.k2;
                                if (r4bVar != null) {
                                    r4bVar.T0(j12);
                                }
                                if (starGiftUpgradePrice == null) {
                                    int i11 = starGiftUpgradePrice.date - currentTime2;
                                    String h0 = i11 < 86400 ? bm.h0(i11, false, true) : ii6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    io ioVar = o61Var4.e;
                                    ioVar.E = false;
                                    ioVar.F = true;
                                    ioVar.G = true;
                                    ioVar.H = false;
                                    ioVar.I = false;
                                    o61Var4.g(ii6.a0(null, null, 2131749813, h0), true);
                                    bm.g3(t4bVar.s3, 1000L);
                                    break;
                                } else {
                                    o61Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    } else {
                        j5 = j4;
                    }
                    starGiftUpgradePrice = null;
                    i3 = -1;
                    if (t4bVar.q3 != null) {
                    }
                    long j122 = j5;
                    if (i3 > 0) {
                        t4bVar.p3 = true;
                        if (t4bVar.o3 != null) {
                        }
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = fy0.u(t4bVar.H0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(t4bVar.a).sendRequest(tL_payments_getPaymentForm2, new r2b(t4bVar, b2));
                    }
                    if (z4) {
                    }
                    r4bVar = t4bVar.k2;
                    if (r4bVar != null) {
                    }
                    if (starGiftUpgradePrice == null) {
                    }
                }
                break;
            case 17:
                t4bVar.onBackPressed();
                break;
            case 18:
                TL_stars.SavedStarGift savedStarGift4 = t4bVar.z2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    u6b C2 = e7b.v(t4bVar.a, false).C(t4bVar.O1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = t4bVar.z2;
                        C2.n(savedStarGift5, savedStarGift5.unsaved);
                    }
                    TL_stars.saveStarGift savestargift2 = new TL_stars.saveStarGift();
                    savestargift2.stargift = t4bVar.q1();
                    savestargift2.unsave = t4bVar.z2.unsaved;
                    ConnectionsManager.getInstance(t4bVar.a).sendRequest(savestargift2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = t4bVar.z2;
                boolean z7 = savedStarGift6.pinned_to_top;
                if (((v6b) t4bVar.A2).r(savedStarGift6, !z7, false)) {
                    new j39(t4bVar.getContext(), t4bVar.O1, t4bVar.z2, t4bVar.H0, new m1b(t4bVar, b2)).show();
                    break;
                } else if (z7) {
                    zu2.u(null, 2131749817, t4bVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    t4bVar.j().I(R.raw.ic_pin, ii6.M0(2131750024, null), ii6.M0(2131750025, null)).j();
                    break;
                }
            case 19:
                t4bVar.c2();
                break;
            case 20:
                t4bVar.T1();
                break;
            case 21:
                t4bVar.S1();
                break;
            case 22:
                t4bVar.U1();
                break;
            case 23:
                long m1 = t4bVar.m1();
                if (m1 != 0) {
                    t4bVar.V1(m1);
                    break;
                }
                break;
            case 24:
                t4b t4bVar4 = this.b;
                TL_stars.InputSavedStarGift q14 = t4bVar4.q1();
                if (q14 != null) {
                    long e2 = glc.h(t4bVar4.a).e();
                    bb7 bb7Var4 = t4bVar4.B2;
                    if (bb7Var4 != null && (message2 = bb7Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = si3.n(peer3);
                            }
                            long j13 = e2;
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, t4bVar4.H0, t4bVar4.getContext());
                            String M02 = ii6.M0(2131750167, null);
                            de deVar2 = alertDialog$Builder2.a;
                            deVar2.S = M02;
                            deVar2.U = ii6.M0(2131750166, null);
                            alertDialog$Builder2.j(ii6.M0(2131751557, null), new yt0((Object) t4bVar4, (Object) q14, j13, (byte) 9));
                            alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (t4bVar4.z2 != null) {
                        e2 = t4bVar4.O1;
                        long j132 = e2;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, t4bVar4.H0, t4bVar4.getContext());
                        String M022 = ii6.M0(2131750167, null);
                        de deVar22 = alertDialog$Builder22.a;
                        deVar22.S = M022;
                        deVar22.U = ii6.M0(2131750166, null);
                        alertDialog$Builder22.j(ii6.M0(2131751557, null), new yt0((Object) t4bVar4, (Object) q14, j132, (byte) 9));
                        alertDialog$Builder22.g(ii6.M0(2131752564, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 25:
                t4bVar.Q1(true);
                break;
            case 26:
                t4bVar.N1();
                break;
            case 27:
                t4bVar.K1();
                break;
            case 28:
                TL_stars.TL_starGiftUnique x1 = t4bVar.x1();
                new b28(t4bVar.a, si3.n(x1.owner_id), new b1b(t4bVar, (byte) 3), t4bVar.H0, t4bVar.getContext(), x1).show();
                break;
            default:
                TL_stars.TL_starGiftUnique x12 = t4bVar.x1();
                new h25(t4bVar.a, si3.n(x12.owner_id), new b1b(t4bVar, (byte) 6), t4bVar.H0, t4bVar.getContext(), x12).show();
                break;
        }
    }
}
