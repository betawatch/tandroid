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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;

    public /* synthetic */ mab(geb gebVar, byte b) {
        this.a = b;
        this.b = gebVar;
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
        ndb ndbVar;
        String str;
        LinearLayout linearLayout;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        igb C;
        TLRPC.Message message;
        long j;
        int i2;
        long n;
        long j2;
        long j3;
        long j4;
        String str2;
        boolean z3;
        g9c g9cVar;
        int i3;
        eeb eebVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 14;
        byte b3 = 0;
        byte b4 = 1;
        long j5 = 0;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                ceb cebVar = gebVar.Z1;
                z71 z71Var = gebVar.e2;
                odb odbVar = gebVar.M2.h;
                ImageReceiver imageReceiver = (odbVar == null || (ndbVar = odbVar.c) == null) ? null : ((qdb) ndbVar).d;
                vg0 vg0Var = cebVar.d[0];
                if (imageReceiver != null && vg0Var != null && vg0Var.getImageReceiver() != null) {
                    qj9 x = imageReceiver.x();
                    qj9 x2 = vg0Var.getImageReceiver().x();
                    if (x2 != null) {
                        if (x != null) {
                            x2.P(false, x.p());
                        }
                    } else if (x != null) {
                        imageReceiver.f();
                        vg0Var.setImageDrawable(x);
                    }
                }
                cebVar.b.setAlpha(1.0f);
                cebVar.c.setAlpha(0.0f);
                if (!gebVar.o2 || gebVar.T1 == null || gebVar.D2 == null || gebVar.v1() < 0 || gebVar.D2.b(gebVar.v1()) < 0) {
                    z71Var.setFilled(true);
                    z71Var.i(qo6.M0(2131747396, null), true, true);
                    z71Var.g(null, true);
                    z71Var.setOnClickListener(new jab(gebVar, (byte) 16));
                    break;
                } else {
                    z71Var.setFilled(false);
                    int b5 = gebVar.D2.b(gebVar.v1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) qo6.M0(2131749721, null));
                    Object obj = gebVar.D2.get(b5);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new ao(document, z71Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    z71Var.i(spannableStringBuilder, r5, r5);
                    z71Var.g(null, r5);
                    z71Var.setOnClickListener(new lab(gebVar, b5, r5));
                    break;
                }
                break;
            case 1:
                if (gebVar.q1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(gebVar.q1().title);
                    sb.append(" #");
                    str = qz6.l(gebVar.q1().num, ',', sb);
                } else {
                    str = "";
                }
                q51 I = gebVar.j().I(R.raw.gift_upgrade, qo6.M0(2131749715, null), an.X2(qo6.a0(null, null, 2131749716, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                hs4 hs4Var = gebVar.U1;
                if (hs4Var != null) {
                    hs4Var.c(true);
                    break;
                }
                break;
            case 2:
                gebVar.m1.B0(((geb) gebVar.S2.d).R2.length - 1);
                break;
            case 3:
                gebVar.dismiss();
                break;
            case 4:
                if (gebVar.w3 != null) {
                    long j6 = 0;
                    for (int i4 = 0; i4 < gebVar.w3.invoice.prices.size(); i4++) {
                        j6 += gebVar.w3.invoice.prices.get(i4).amount;
                    }
                    Context context = gebVar.getContext();
                    ArrayList arrayList = gebVar.t3;
                    krd krdVar = gebVar.K0;
                    eeb eebVar2 = new eeb(context, krdVar);
                    eebVar2.U1 = arrayList;
                    float f = eebVar2.v0 / an.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(eebVar2.getContext(), R.drawable.star, 0, 0, krdVar);
                    eebVar2.V1 = limitPreviewView;
                    float f2 = 14.0f;
                    limitPreviewView.setTranslationY(-an.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = tzg.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout2 = eebVar2.R1;
                    linearLayout2.addView(limitPreviewView, s);
                    eebVar2.U0(j6);
                    int i5 = ord.A6;
                    TextView b6 = c9h.b(context, 20.0f, i5, true, null);
                    de9.p(b6, 17, null, 2131749734);
                    eebVar2.setTitle(qo6.M0(2131749734, null));
                    linearLayout2.addView(b6, tzg.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b7 = c9h.b(context, 14.0f, i5, false, null);
                    de9.p(b7, 17, null, 2131749735);
                    linearLayout2.addView(b7, tzg.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(eebVar2.a).getCurrentTime();
                    wmd wmdVar = new wmd(context, krdVar);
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
                                    g9c g9cVar2 = (g9c) obj2;
                                    Date date = new Date(g9cVar2.date * 1000);
                                    wmdVar.g(qo6.D0().o0().format(date) + ", " + qo6.D0().p0().format(date), wib.j1(false, "⭐️ ".concat(qo6.E((int) g9cVar2.upgrade_stars, ',')), 0.8f, null), null, null);
                                }
                            }
                            float f4 = f + f3;
                            linearLayout3.addView(wmdVar, tzg.s(-1, -2, 7, f4, 16.0f, f4, 15.0f));
                            TextView b8 = c9h.b(context, 12.0f, ord.s6, false, null);
                            de9.p(b8, 17, null, 2131749737);
                            linearLayout3.addView(b8, tzg.t(-1, -2, 17, 32, 0, 32, 15));
                            float f5 = eebVar2.v0 / an.p;
                            FrameLayout frameLayout = new FrameLayout(eebVar2.getContext());
                            eebVar2.S1 = frameLayout;
                            qsd.h(ord.b5, eebVar2.K0, frameLayout);
                            View view = new View(eebVar2.getContext());
                            qsd.h(ord.X6, eebVar2.K0, view);
                            eebVar2.S1.addView(view, tzg.a(-1.0f, 1.0f / an.p, 55));
                            z71 z71Var2 = new z71(eebVar2.K0, eebVar2.getContext(), true);
                            eebVar2.T1 = z71Var2;
                            float f6 = f5 + 16.0f;
                            eebVar2.S1.addView(z71Var2, tzg.d(-1, 48.0f, e38.D1, f6, 16.0f, f6, 16.0f));
                            eebVar2.b.addView(eebVar2.S1, tzg.e(-1, -2, 87));
                            oo9 oo9Var = eebVar2.m1;
                            oo9Var.setPadding(oo9Var.getPaddingLeft(), oo9Var.getPaddingTop(), oo9Var.getPaddingRight(), an.M(80.0f) + oo9Var.getPaddingBottom());
                            eebVar2.T1.i(geb.k2(qo6.M0(2131743337, null)), false, true);
                            eebVar2.T1.setOnClickListener(new nta(eebVar2, (byte) 12));
                            gebVar.n2 = eebVar2;
                            eebVar2.show();
                            break;
                        } else {
                            if (currentTime <= ((g9c) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((g9c) arrayList.get(i)).date)) {
                                linearLayout = linearLayout2;
                                Date date2 = new Date(r12.date * 1000);
                                wmdVar.g(qo6.D0().o0().format(date2) + ", " + qo6.D0().p0().format(date2), wib.j1(false, "⭐️ ".concat(qo6.E((int) r12.upgrade_stars, ',')), 0.8f, null), null, null);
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
                gebVar.dismiss();
                if (T != null) {
                    T.presentFragment(new ild());
                    break;
                }
                break;
            case 6:
                gebVar.dismiss();
                break;
            case 7:
                new w19((e) new hx0(gebVar, b2), 12, false).show();
                break;
            case 8:
                ab9 ab9Var = gebVar.o3;
                if (ab9Var != null) {
                    ab9Var.run();
                }
                gebVar.dismiss();
                break;
            case 9:
                ab9 ab9Var2 = gebVar.o3;
                if (ab9Var2 != null) {
                    ab9Var2.run();
                }
                gebVar.dismiss();
                break;
            case 10:
                new zp5(gebVar.getContext()).show();
                break;
            case 11:
                ab9 ab9Var3 = gebVar.o3;
                if (ab9Var3 != null) {
                    ab9Var3.run();
                }
                gebVar.dismiss();
                break;
            case 12:
                geb gebVar2 = this.b;
                z71 z71Var3 = gebVar2.e2;
                if (!z71Var3.U) {
                    t4c t1 = gebVar2.t1();
                    vh7 vh7Var = gebVar2.E2;
                    if (vh7Var == null || (message = vh7Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = gebVar2.C2;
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
                    z71Var3.setLoading(true);
                    xed xedVar = new xed();
                    xedVar.unsave = z5;
                    xedVar.stargift = t1;
                    if (gebVar2.C2 == null || (C = sgb.v(gebVar2.a, false).C(gebVar2.R1, false)) == null) {
                        z2 = false;
                    } else {
                        C.n(gebVar2.C2, xedVar.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(gebVar2.a).sendRequest(xedVar, new ae7(gebVar2, z2, document3, z5, xedVar));
                    break;
                }
                break;
            case 13:
                gebVar.e2.setLoading(false);
                gebVar.D2(0, true, null);
                break;
            case 14:
                final geb gebVar3 = this.b;
                long e = mfe.h(gebVar3.a).e();
                final t4c t12 = gebVar3.t1();
                if (t12 != null) {
                    vh7 vh7Var2 = gebVar3.E2;
                    if (vh7Var2 != null) {
                        i2 = vh7Var2.k.date;
                        boolean a4 = vh7Var2.a4();
                        TLRPC.Message message3 = gebVar3.E2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                long n2 = peer != null ? dm3.n(peer) : a4 ? vh7.E0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? dm3.n(peer2) : a4 ? e : vh7.E0(gebVar3.E2.k);
                                j = 2666000;
                                j2 = tL_messageActionStarGift2.convert_stars;
                                long j7 = n2;
                                j3 = e;
                                j4 = j7;
                            }
                        }
                    } else {
                        j = 2666000;
                        TL_stars.SavedStarGift savedStarGift2 = gebVar3.C2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : dm3.n(savedStarGift2.from_id);
                            j2 = gebVar3.C2.convert_stars;
                            j3 = e;
                            j4 = gebVar3.R1;
                        }
                    }
                    int max = Math.max(1, (((int) kq7.w1(gebVar3.a).r4.M3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(gebVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gebVar3.K0, gebVar3.getContext());
                    String M0 = qo6.M0(2131750104, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = an.X2(qo6.G(max, "Gift2ConvertText2", (zfe.C(n) || n == j) ? qo6.M0(2131744402, null) : dm3.s(n), qo6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j4;
                    final long j9 = j3;
                    final long j10 = j2;
                    alertDialog$Builder.j(qo6.M0(2131750111, null), new ve() { // from class: ccb
                        @Override // ve
                        public final void o(df dfVar2, int i8) {
                            geb gebVar4 = geb.this;
                            t4c t4cVar = t12;
                            long j11 = j8;
                            long j12 = j9;
                            long j13 = j10;
                            gebVar4.getClass();
                            df dfVar3 = new df(3, null, a.b);
                            dfVar3.r(500L);
                            bdd bddVar = new bdd();
                            bddVar.stargift = t4cVar;
                            ConnectionsManager.getInstance(gebVar4.a).sendRequest(bddVar, new sab(gebVar4, dfVar3, j11, j12, j13));
                        }
                    });
                    g19.z(null, 2131752532, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                hr2[] hr2VarArr = gebVar.x3;
                z71 z71Var4 = gebVar.e2;
                if (gebVar.c3.b == 1 && !gebVar.L) {
                    t4c t13 = gebVar.t1();
                    vh7 vh7Var3 = gebVar.E2;
                    if (vh7Var3 != null) {
                        TLRPC.MessageAction messageAction3 = vh7Var3.k.action;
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
                        TL_stars.SavedStarGift savedStarGift3 = gebVar.C2;
                        if (savedStarGift3 != null) {
                            long j12 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j12 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(gebVar.a).getCurrentTime();
                    if (gebVar.u3 != null) {
                        for (int i8 = 0; i8 < gebVar.u3.size(); i8++) {
                            g9cVar = (g9c) gebVar.u3.get(i8);
                            if (g9cVar.date >= currentTime2) {
                                i3 = i8;
                                if (gebVar.w3 != null) {
                                    for (int i9 = 0; i9 < gebVar.w3.invoice.prices.size(); i9++) {
                                        j5 += gebVar.w3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j13 = j5;
                                if (i3 > 0 && !gebVar.v3) {
                                    gebVar.v3 = true;
                                    if (gebVar.u3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            gebVar.u3.remove(0);
                                        }
                                    }
                                    sdd sddVar = new sdd();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = kq7.w1(gebVar.a).n1(gebVar.R1);
                                        sddVar.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = gebVar.t2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = t13;
                                        sddVar.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = nz0.u(gebVar.K0, false);
                                    if (u != null) {
                                        l2c l2cVar = new l2c();
                                        sddVar.theme_params = l2cVar;
                                        l2cVar.data = u.toString();
                                    }
                                    ConnectionsManager.getInstance(gebVar.a).sendRequest(sddVar, new dcb(gebVar, b4));
                                }
                                if (z3) {
                                    z71Var4.i(wib.c1(qo6.a0(null, null, 2131749743, Long.valueOf(j13)), 1.13f, hr2VarArr), true, true);
                                } else {
                                    z71Var4.i(wib.c1(qo6.a0(null, null, 2131749944, Long.valueOf(j13)), 1.13f, hr2VarArr), true, true);
                                }
                                eebVar = gebVar.n2;
                                if (eebVar != null) {
                                    eebVar.U0(j13);
                                }
                                if (g9cVar == null) {
                                    int i11 = g9cVar.date - currentTime2;
                                    String h0 = i11 < 86400 ? an.h0(i11, false, true) : qo6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    hp hpVar = z71Var4.e;
                                    hpVar.E = false;
                                    hpVar.F = true;
                                    hpVar.G = true;
                                    hpVar.H = false;
                                    hpVar.I = false;
                                    z71Var4.g(qo6.a0(null, null, 2131749742, h0), true);
                                    an.i3(gebVar.y3, 1000L);
                                    break;
                                } else {
                                    z71Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    g9cVar = null;
                    i3 = -1;
                    if (gebVar.w3 != null) {
                    }
                    long j132 = j5;
                    if (i3 > 0) {
                        gebVar.v3 = true;
                        if (gebVar.u3 != null) {
                        }
                        sdd sddVar2 = new sdd();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = nz0.u(gebVar.K0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(gebVar.a).sendRequest(sddVar2, new dcb(gebVar, b4));
                    }
                    if (z3) {
                    }
                    eebVar = gebVar.n2;
                    if (eebVar != null) {
                    }
                    if (g9cVar == null) {
                    }
                }
                break;
            case 16:
                gebVar.onBackPressed();
                break;
            case 17:
                TL_stars.SavedStarGift savedStarGift4 = gebVar.C2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    igb C2 = sgb.v(gebVar.a, false).C(gebVar.R1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = gebVar.C2;
                        C2.n(savedStarGift5, savedStarGift5.unsaved);
                    }
                    xed xedVar2 = new xed();
                    xedVar2.stargift = gebVar.t1();
                    xedVar2.unsave = gebVar.C2.unsaved;
                    ConnectionsManager.getInstance(gebVar.a).sendRequest(xedVar2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = gebVar.C2;
                boolean z6 = savedStarGift6.pinned_to_top;
                if (((jgb) gebVar.D2).r(savedStarGift6, !z6, false)) {
                    new nb9(gebVar.getContext(), gebVar.R1, gebVar.C2, gebVar.K0, new uab(gebVar, b3)).show();
                    break;
                } else if (z6) {
                    sw2.v(null, 2131749746, gebVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    gebVar.j().I(R.raw.ic_pin, qo6.M0(2131749953, null), qo6.M0(2131749954, null)).j();
                    break;
                }
            case 18:
                gebVar.f2();
                break;
            case 19:
                gebVar.W1();
                break;
            case 20:
                gebVar.V1();
                break;
            case 21:
                gebVar.X1();
                break;
            case 22:
                long p1 = gebVar.p1();
                if (p1 != 0) {
                    gebVar.Y1(p1);
                    break;
                }
                break;
            case 23:
                geb gebVar4 = this.b;
                t4c t14 = gebVar4.t1();
                if (t14 != null) {
                    long e2 = mfe.h(gebVar4.a).e();
                    vh7 vh7Var4 = gebVar4.E2;
                    if (vh7Var4 != null && (message2 = vh7Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = dm3.n(peer3);
                            }
                            long j14 = e2;
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, gebVar4.K0, gebVar4.getContext());
                            String M02 = qo6.M0(2131750096, null);
                            df dfVar2 = alertDialog$Builder2.a;
                            dfVar2.V = M02;
                            dfVar2.X = qo6.M0(2131750095, null);
                            alertDialog$Builder2.j(qo6.M0(2131751521, null), new hv0((Object) gebVar4, (Object) t14, j14, (byte) 9));
                            alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (gebVar4.C2 != null) {
                        e2 = gebVar4.R1;
                        long j142 = e2;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, gebVar4.K0, gebVar4.getContext());
                        String M022 = qo6.M0(2131750096, null);
                        df dfVar22 = alertDialog$Builder22.a;
                        dfVar22.V = M022;
                        dfVar22.X = qo6.M0(2131750095, null);
                        alertDialog$Builder22.j(qo6.M0(2131751521, null), new hv0((Object) gebVar4, (Object) t14, j142, (byte) 9));
                        alertDialog$Builder22.g(qo6.M0(2131752532, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                gebVar.T1(true);
                break;
            case 25:
                gebVar.Q1();
                break;
            case 26:
                gebVar.N1();
                break;
            case 27:
                gebVar.y2();
                break;
            case 28:
                gebVar.w2();
                break;
            default:
                gebVar.dismiss();
                e T2 = LaunchActivity.T();
                TL_stars.TL_starGiftUnique A1 = gebVar.A1();
                if (T2 != null && A1 != null) {
                    zp3 zp3Var = new zp3(kl4.k(4, "onlySelect", "dialogsType", true));
                    zp3Var.H2 = new fl8(gebVar, A1, zp3Var, b2);
                    T2.presentFragment(zp3Var);
                    break;
                }
                break;
        }
    }
}
