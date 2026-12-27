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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;

    public /* synthetic */ n9b(hdb hdbVar, byte b) {
        this.a = b;
        this.b = hdbVar;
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
        ocb ocbVar;
        String str;
        LinearLayout linearLayout;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        jfb C;
        TLRPC.Message message;
        long j;
        int i2;
        long n;
        long j2;
        long j3;
        long j4;
        String str2;
        boolean z3;
        y7c y7cVar;
        int i3;
        fdb fdbVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 14;
        byte b3 = 0;
        byte b4 = 1;
        long j5 = 0;
        hdb hdbVar = this.b;
        switch (b) {
            case 0:
                ddb ddbVar = hdbVar.Z1;
                y71 y71Var = hdbVar.e2;
                pcb pcbVar = hdbVar.M2.h;
                ImageReceiver imageReceiver = (pcbVar == null || (ocbVar = pcbVar.c) == null) ? null : ((rcb) ocbVar).d;
                vg0 vg0Var = ddbVar.d[0];
                if (imageReceiver != null && vg0Var != null && vg0Var.getImageReceiver() != null) {
                    qi9 x = imageReceiver.x();
                    qi9 x2 = vg0Var.getImageReceiver().x();
                    if (x2 != null) {
                        if (x != null) {
                            x2.P(false, x.p());
                        }
                    } else if (x != null) {
                        imageReceiver.f();
                        vg0Var.setImageDrawable(x);
                    }
                }
                ddbVar.b.setAlpha(1.0f);
                ddbVar.c.setAlpha(0.0f);
                if (!hdbVar.o2 || hdbVar.T1 == null || hdbVar.D2 == null || hdbVar.v1() < 0 || hdbVar.D2.b(hdbVar.v1()) < 0) {
                    y71Var.setFilled(true);
                    y71Var.i(oo6.M0(2131747396, null), true, true);
                    y71Var.g(null, true);
                    y71Var.setOnClickListener(new k9b(hdbVar, (byte) 16));
                    break;
                } else {
                    y71Var.setFilled(false);
                    int b5 = hdbVar.D2.b(hdbVar.v1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) oo6.M0(2131749721, null));
                    Object obj = hdbVar.D2.get(b5);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new ao(document, y71Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    y71Var.i(spannableStringBuilder, r5, r5);
                    y71Var.g(null, r5);
                    y71Var.setOnClickListener(new m9b(hdbVar, b5, r5));
                    break;
                }
                break;
            case 1:
                if (hdbVar.q1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(hdbVar.q1().title);
                    sb.append(" #");
                    str = cz6.l(hdbVar.q1().num, ',', sb);
                } else {
                    str = "";
                }
                p51 I = hdbVar.j().I(R.raw.gift_upgrade, oo6.M0(2131749715, null), an.X2(oo6.a0(null, null, 2131749716, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                gs4 gs4Var = hdbVar.U1;
                if (gs4Var != null) {
                    gs4Var.c(true);
                    break;
                }
                break;
            case 2:
                hdbVar.m1.B0(((hdb) hdbVar.S2.d).R2.length - 1);
                break;
            case 3:
                hdbVar.dismiss();
                break;
            case 4:
                if (hdbVar.w3 != null) {
                    long j6 = 0;
                    for (int i4 = 0; i4 < hdbVar.w3.invoice.prices.size(); i4++) {
                        j6 += hdbVar.w3.invoice.prices.get(i4).amount;
                    }
                    Context context = hdbVar.getContext();
                    ArrayList arrayList = hdbVar.t3;
                    bqd bqdVar = hdbVar.K0;
                    fdb fdbVar2 = new fdb(context, bqdVar);
                    fdbVar2.U1 = arrayList;
                    float f = fdbVar2.v0 / an.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(fdbVar2.getContext(), R.drawable.star, 0, 0, bqdVar);
                    fdbVar2.V1 = limitPreviewView;
                    float f2 = 14.0f;
                    limitPreviewView.setTranslationY(-an.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = hyg.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout2 = fdbVar2.R1;
                    linearLayout2.addView(limitPreviewView, s);
                    fdbVar2.U0(j6);
                    int i5 = fqd.A6;
                    TextView b6 = q7h.b(context, 20.0f, i5, true, null);
                    dd9.p(b6, 17, null, 2131749734);
                    fdbVar2.setTitle(oo6.M0(2131749734, null));
                    linearLayout2.addView(b6, hyg.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b7 = q7h.b(context, 14.0f, i5, false, null);
                    dd9.p(b7, 17, null, 2131749735);
                    linearLayout2.addView(b7, hyg.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(fdbVar2.a).getCurrentTime();
                    nld nldVar = new nld(context, bqdVar);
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
                                    y7c y7cVar2 = (y7c) obj2;
                                    Date date = new Date(y7cVar2.date * 1000);
                                    nldVar.g(oo6.D0().o0().format(date) + ", " + oo6.D0().p0().format(date), xhb.j1(false, "⭐️ ".concat(oo6.E((int) y7cVar2.upgrade_stars, ',')), 0.8f, null), null, null);
                                }
                            }
                            float f4 = f + f3;
                            linearLayout3.addView(nldVar, hyg.s(-1, -2, 7, f4, 16.0f, f4, 15.0f));
                            TextView b8 = q7h.b(context, 12.0f, fqd.s6, false, null);
                            dd9.p(b8, 17, null, 2131749737);
                            linearLayout3.addView(b8, hyg.t(-1, -2, 17, 32, 0, 32, 15));
                            float f5 = fdbVar2.v0 / an.p;
                            FrameLayout frameLayout = new FrameLayout(fdbVar2.getContext());
                            fdbVar2.S1 = frameLayout;
                            hrd.h(fqd.b5, fdbVar2.K0, frameLayout);
                            View view = new View(fdbVar2.getContext());
                            hrd.h(fqd.X6, fdbVar2.K0, view);
                            fdbVar2.S1.addView(view, hyg.a(-1.0f, 1.0f / an.p, 55));
                            y71 y71Var2 = new y71(fdbVar2.K0, fdbVar2.getContext(), true);
                            fdbVar2.T1 = y71Var2;
                            float f6 = f5 + 16.0f;
                            fdbVar2.S1.addView(y71Var2, hyg.d(-1, 48.0f, q28.D1, f6, 16.0f, f6, 16.0f));
                            fdbVar2.b.addView(fdbVar2.S1, hyg.e(-1, -2, 87));
                            pn9 pn9Var = fdbVar2.m1;
                            pn9Var.setPadding(pn9Var.getPaddingLeft(), pn9Var.getPaddingTop(), pn9Var.getPaddingRight(), an.M(80.0f) + pn9Var.getPaddingBottom());
                            fdbVar2.T1.i(hdb.k2(oo6.M0(2131743337, null)), false, true);
                            fdbVar2.T1.setOnClickListener(new nsa(fdbVar2, (byte) 12));
                            hdbVar.n2 = fdbVar2;
                            fdbVar2.show();
                            break;
                        } else {
                            if (currentTime <= ((y7c) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((y7c) arrayList.get(i)).date)) {
                                linearLayout = linearLayout2;
                                Date date2 = new Date(r12.date * 1000);
                                nldVar.g(oo6.D0().o0().format(date2) + ", " + oo6.D0().p0().format(date2), xhb.j1(false, "⭐️ ".concat(oo6.E((int) r12.upgrade_stars, ',')), 0.8f, null), null, null);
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
                hdbVar.dismiss();
                if (T != null) {
                    T.presentFragment(new zjd());
                    break;
                }
                break;
            case 6:
                hdbVar.dismiss();
                break;
            case 7:
                new w09((e) new hx0(hdbVar, b2), 12, false).show();
                break;
            case 8:
                ba9 ba9Var = hdbVar.o3;
                if (ba9Var != null) {
                    ba9Var.run();
                }
                hdbVar.dismiss();
                break;
            case 9:
                ba9 ba9Var2 = hdbVar.o3;
                if (ba9Var2 != null) {
                    ba9Var2.run();
                }
                hdbVar.dismiss();
                break;
            case 10:
                new xp5(hdbVar.getContext()).show();
                break;
            case 11:
                ba9 ba9Var3 = hdbVar.o3;
                if (ba9Var3 != null) {
                    ba9Var3.run();
                }
                hdbVar.dismiss();
                break;
            case 12:
                hdb hdbVar2 = this.b;
                y71 y71Var3 = hdbVar2.e2;
                if (!y71Var3.U) {
                    m3c t1 = hdbVar2.t1();
                    hh7 hh7Var = hdbVar2.E2;
                    if (hh7Var == null || (message = hh7Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = hdbVar2.C2;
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
                    y71Var3.setLoading(true);
                    ndd nddVar = new ndd();
                    nddVar.unsave = z5;
                    nddVar.stargift = t1;
                    if (hdbVar2.C2 == null || (C = tfb.v(hdbVar2.a, false).C(hdbVar2.R1, false)) == null) {
                        z2 = false;
                    } else {
                        C.n(hdbVar2.C2, nddVar.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(hdbVar2.a).sendRequest(nddVar, new ld7(hdbVar2, z2, document3, z5, nddVar));
                    break;
                }
                break;
            case 13:
                hdbVar.e2.setLoading(false);
                hdbVar.D2(0, true, null);
                break;
            case 14:
                final hdb hdbVar3 = this.b;
                long e = aee.h(hdbVar3.a).e();
                final m3c t12 = hdbVar3.t1();
                if (t12 != null) {
                    hh7 hh7Var2 = hdbVar3.E2;
                    if (hh7Var2 != null) {
                        i2 = hh7Var2.k.date;
                        boolean a4 = hh7Var2.a4();
                        TLRPC.Message message3 = hdbVar3.E2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                long n2 = peer != null ? cm3.n(peer) : a4 ? hh7.E0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? cm3.n(peer2) : a4 ? e : hh7.E0(hdbVar3.E2.k);
                                j = 2666000;
                                j2 = tL_messageActionStarGift2.convert_stars;
                                long j7 = n2;
                                j3 = e;
                                j4 = j7;
                            }
                        }
                    } else {
                        j = 2666000;
                        TL_stars.SavedStarGift savedStarGift2 = hdbVar3.C2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : cm3.n(savedStarGift2.from_id);
                            j2 = hdbVar3.C2.convert_stars;
                            j3 = e;
                            j4 = hdbVar3.R1;
                        }
                    }
                    int max = Math.max(1, (((int) wp7.w1(hdbVar3.a).r4.L3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(hdbVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hdbVar3.K0, hdbVar3.getContext());
                    String M0 = oo6.M0(2131750104, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = an.X2(oo6.G(max, "Gift2ConvertText2", (nee.C(n) || n == j) ? oo6.M0(2131744402, null) : cm3.s(n), oo6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j4;
                    final long j9 = j3;
                    final long j10 = j2;
                    alertDialog$Builder.j(oo6.M0(2131750111, null), new ve() { // from class: dbb
                        @Override // ve
                        public final void o(df dfVar2, int i8) {
                            hdb hdbVar4 = hdb.this;
                            m3c m3cVar = t12;
                            long j11 = j8;
                            long j12 = j9;
                            long j13 = j10;
                            hdbVar4.getClass();
                            df dfVar3 = new df(3, null, a.b);
                            dfVar3.r(500L);
                            rbd rbdVar = new rbd();
                            rbdVar.stargift = m3cVar;
                            ConnectionsManager.getInstance(hdbVar4.a).sendRequest(rbdVar, new t9b(hdbVar4, dfVar3, j11, j12, j13));
                        }
                    });
                    g09.z(null, 2131752532, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                gr2[] gr2VarArr = hdbVar.x3;
                y71 y71Var4 = hdbVar.e2;
                if (hdbVar.c3.b == 1 && !hdbVar.L) {
                    m3c t13 = hdbVar.t1();
                    hh7 hh7Var3 = hdbVar.E2;
                    if (hh7Var3 != null) {
                        TLRPC.MessageAction messageAction3 = hh7Var3.k.action;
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
                        TL_stars.SavedStarGift savedStarGift3 = hdbVar.C2;
                        if (savedStarGift3 != null) {
                            long j12 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j12 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(hdbVar.a).getCurrentTime();
                    if (hdbVar.u3 != null) {
                        for (int i8 = 0; i8 < hdbVar.u3.size(); i8++) {
                            y7cVar = (y7c) hdbVar.u3.get(i8);
                            if (y7cVar.date >= currentTime2) {
                                i3 = i8;
                                if (hdbVar.w3 != null) {
                                    for (int i9 = 0; i9 < hdbVar.w3.invoice.prices.size(); i9++) {
                                        j5 += hdbVar.w3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j13 = j5;
                                if (i3 > 0 && !hdbVar.v3) {
                                    hdbVar.v3 = true;
                                    if (hdbVar.u3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            hdbVar.u3.remove(0);
                                        }
                                    }
                                    icd icdVar = new icd();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = wp7.w1(hdbVar.a).n1(hdbVar.R1);
                                        icdVar.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = hdbVar.t2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = t13;
                                        icdVar.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = nz0.u(hdbVar.K0, false);
                                    if (u != null) {
                                        e1c e1cVar = new e1c();
                                        icdVar.theme_params = e1cVar;
                                        e1cVar.data = u.toString();
                                    }
                                    ConnectionsManager.getInstance(hdbVar.a).sendRequest(icdVar, new ebb(hdbVar, b4));
                                }
                                if (z3) {
                                    y71Var4.i(xhb.c1(oo6.a0(null, null, 2131749743, Long.valueOf(j13)), 1.13f, gr2VarArr), true, true);
                                } else {
                                    y71Var4.i(xhb.c1(oo6.a0(null, null, 2131749944, Long.valueOf(j13)), 1.13f, gr2VarArr), true, true);
                                }
                                fdbVar = hdbVar.n2;
                                if (fdbVar != null) {
                                    fdbVar.U0(j13);
                                }
                                if (y7cVar == null) {
                                    int i11 = y7cVar.date - currentTime2;
                                    String h0 = i11 < 86400 ? an.h0(i11, false, true) : oo6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    hp hpVar = y71Var4.e;
                                    hpVar.E = false;
                                    hpVar.F = true;
                                    hpVar.G = true;
                                    hpVar.H = false;
                                    hpVar.I = false;
                                    y71Var4.g(oo6.a0(null, null, 2131749742, h0), true);
                                    an.i3(hdbVar.y3, 1000L);
                                    break;
                                } else {
                                    y71Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    y7cVar = null;
                    i3 = -1;
                    if (hdbVar.w3 != null) {
                    }
                    long j132 = j5;
                    if (i3 > 0) {
                        hdbVar.v3 = true;
                        if (hdbVar.u3 != null) {
                        }
                        icd icdVar2 = new icd();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = nz0.u(hdbVar.K0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(hdbVar.a).sendRequest(icdVar2, new ebb(hdbVar, b4));
                    }
                    if (z3) {
                    }
                    fdbVar = hdbVar.n2;
                    if (fdbVar != null) {
                    }
                    if (y7cVar == null) {
                    }
                }
                break;
            case 16:
                hdbVar.onBackPressed();
                break;
            case 17:
                TL_stars.SavedStarGift savedStarGift4 = hdbVar.C2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    jfb C2 = tfb.v(hdbVar.a, false).C(hdbVar.R1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = hdbVar.C2;
                        C2.n(savedStarGift5, savedStarGift5.unsaved);
                    }
                    ndd nddVar2 = new ndd();
                    nddVar2.stargift = hdbVar.t1();
                    nddVar2.unsave = hdbVar.C2.unsaved;
                    ConnectionsManager.getInstance(hdbVar.a).sendRequest(nddVar2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = hdbVar.C2;
                boolean z6 = savedStarGift6.pinned_to_top;
                if (((kfb) hdbVar.D2).r(savedStarGift6, !z6, false)) {
                    new oa9(hdbVar.getContext(), hdbVar.R1, hdbVar.C2, hdbVar.K0, new v9b(hdbVar, b3)).show();
                    break;
                } else if (z6) {
                    rw2.v(null, 2131749746, hdbVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    hdbVar.j().I(R.raw.ic_pin, oo6.M0(2131749953, null), oo6.M0(2131749954, null)).j();
                    break;
                }
            case 18:
                hdbVar.f2();
                break;
            case 19:
                hdbVar.W1();
                break;
            case 20:
                hdbVar.V1();
                break;
            case 21:
                hdbVar.X1();
                break;
            case 22:
                long p1 = hdbVar.p1();
                if (p1 != 0) {
                    hdbVar.Y1(p1);
                    break;
                }
                break;
            case 23:
                hdb hdbVar4 = this.b;
                m3c t14 = hdbVar4.t1();
                if (t14 != null) {
                    long e2 = aee.h(hdbVar4.a).e();
                    hh7 hh7Var4 = hdbVar4.E2;
                    if (hh7Var4 != null && (message2 = hh7Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = cm3.n(peer3);
                            }
                            long j14 = e2;
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, hdbVar4.K0, hdbVar4.getContext());
                            String M02 = oo6.M0(2131750096, null);
                            df dfVar2 = alertDialog$Builder2.a;
                            dfVar2.V = M02;
                            dfVar2.X = oo6.M0(2131750095, null);
                            alertDialog$Builder2.j(oo6.M0(2131751521, null), new hv0((Object) hdbVar4, (Object) t14, j14, (byte) 9));
                            alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (hdbVar4.C2 != null) {
                        e2 = hdbVar4.R1;
                        long j142 = e2;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, hdbVar4.K0, hdbVar4.getContext());
                        String M022 = oo6.M0(2131750096, null);
                        df dfVar22 = alertDialog$Builder22.a;
                        dfVar22.V = M022;
                        dfVar22.X = oo6.M0(2131750095, null);
                        alertDialog$Builder22.j(oo6.M0(2131751521, null), new hv0((Object) hdbVar4, (Object) t14, j142, (byte) 9));
                        alertDialog$Builder22.g(oo6.M0(2131752532, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                hdbVar.T1(true);
                break;
            case 25:
                hdbVar.Q1();
                break;
            case 26:
                hdbVar.N1();
                break;
            case 27:
                hdbVar.y2();
                break;
            case 28:
                hdbVar.w2();
                break;
            default:
                hdbVar.dismiss();
                e T2 = LaunchActivity.T();
                TL_stars.TL_starGiftUnique A1 = hdbVar.A1();
                if (T2 != null && A1 != null) {
                    yp3 yp3Var = new yp3(jl4.k(4, "onlySelect", "dialogsType", true));
                    yp3Var.H2 = new ek8(hdbVar, A1, yp3Var, b2);
                    T2.presentFragment(yp3Var);
                    break;
                }
                break;
        }
    }
}
