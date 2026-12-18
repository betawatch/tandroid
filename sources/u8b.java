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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class u8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;

    public /* synthetic */ u8b(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x018d, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0179, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x018f, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f2  */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        ?? r5;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        wbb wbbVar;
        String str;
        int i;
        boolean z2;
        boolean z3;
        TLRPC.Document document2;
        boolean z4;
        qeb C;
        TLRPC.Message message;
        int i2;
        long n;
        final long j;
        long j2;
        long j3;
        long j4;
        String str2;
        boolean z5;
        long j5;
        TL_stars.StarGiftUpgradePrice starGiftUpgradePrice;
        int i3;
        ncb ncbVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 1;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                long j6 = pcbVar.R1;
                if (j6 >= 0) {
                    bundle.putLong("user_id", j6);
                } else {
                    bundle.putLong("chat_id", -j6);
                }
                if (j6 == ztc.h(pcbVar.a).e()) {
                    z = true;
                    bundle.putBoolean("my_profile", true);
                } else {
                    z = true;
                }
                bundle.putBoolean("open_gifts", z);
                bundle.putBoolean("open_gifts_upgradable", z);
                pcb.e2(new ProfileActivity(bundle, null));
                break;
            case 1:
                lcb lcbVar = pcbVar.Z1;
                f71 f71Var = pcbVar.e2;
                xbb xbbVar = pcbVar.M2.h;
                ImageReceiver imageReceiver = (xbbVar == null || (wbbVar = xbbVar.c) == null) ? null : ((zbb) wbbVar).d;
                xf0 xf0Var = lcbVar.d[0];
                if (imageReceiver != null && xf0Var != null && xf0Var.getImageReceiver() != null) {
                    bi9 x = imageReceiver.x();
                    bi9 x2 = xf0Var.getImageReceiver().x();
                    if (x2 != null) {
                        if (x != null) {
                            x2.P(false, x.p());
                        }
                    } else if (x != null) {
                        imageReceiver.f();
                        xf0Var.setImageDrawable(x);
                    }
                }
                lcbVar.b.setAlpha(1.0f);
                lcbVar.c.setAlpha(0.0f);
                if (!pcbVar.o2 || pcbVar.T1 == null || pcbVar.D2 == null || pcbVar.t1() < 0 || pcbVar.D2.b(pcbVar.t1()) < 0) {
                    f71Var.setFilled(true);
                    f71Var.i(on6.M0(2131747437, null), true, true);
                    f71Var.g(null, true);
                    f71Var.setOnClickListener(new v8b(pcbVar, (byte) 13));
                    break;
                } else {
                    f71Var.setFilled(false);
                    int b3 = pcbVar.D2.b(pcbVar.t1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) on6.M0(2131749768, null));
                    Object obj = pcbVar.D2.get(b3);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new cn(document, f71Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    f71Var.i(spannableStringBuilder, r5, r5);
                    f71Var.g(null, r5);
                    f71Var.setOnClickListener(new w8b(pcbVar, b3, r5));
                    break;
                }
                break;
            case 2:
                if (pcbVar.o1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(pcbVar.o1().title);
                    sb.append(" #");
                    str = ny6.k(pcbVar.o1().num, ',', sb);
                } else {
                    str = "";
                }
                w41 I = pcbVar.j().I(R.raw.gift_upgrade, on6.M0(2131749762, null), cm.V2(on6.a0(null, null, 2131749763, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                jr4 jr4Var = pcbVar.U1;
                if (jr4Var != null) {
                    jr4Var.c(true);
                    break;
                }
                break;
            case 3:
                pcbVar.m1.B0(((pcb) pcbVar.S2.d).R2.length - 1);
                break;
            case 4:
                pcbVar.dismiss();
                break;
            case 5:
                if (pcbVar.u3 != null) {
                    long j7 = 0;
                    for (int i4 = 0; i4 < pcbVar.u3.invoice.prices.size(); i4++) {
                        j7 += pcbVar.u3.invoice.prices.get(i4).amount;
                    }
                    Context context = pcbVar.getContext();
                    ArrayList arrayList = pcbVar.r3;
                    f6c f6cVar = pcbVar.K0;
                    ncb ncbVar2 = new ncb(context, f6cVar);
                    ncbVar2.U1 = arrayList;
                    float f = ncbVar2.v0 / cm.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(ncbVar2.getContext(), R.drawable.star, 0, 0, f6cVar);
                    ncbVar2.V1 = limitPreviewView;
                    float f2 = 14.0f;
                    limitPreviewView.setTranslationY(-cm.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = zdf.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = ncbVar2.R1;
                    linearLayout.addView(limitPreviewView, s);
                    ncbVar2.T0(j7);
                    int i5 = j6c.A6;
                    TextView b4 = ymf.b(context, 20.0f, i5, true, null);
                    le9.q(b4, 17, null, 2131749781);
                    ncbVar2.setTitle(on6.M0(2131749781, null));
                    linearLayout.addView(b4, zdf.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b5 = ymf.b(context, 14.0f, i5, false, null);
                    le9.q(b5, 17, null, 2131749782);
                    linearLayout.addView(b5, zdf.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(ncbVar2.a).getCurrentTime();
                    q1c q1cVar = new q1c(context, f6cVar);
                    int i6 = 0;
                    boolean z6 = false;
                    while (true) {
                        float f3 = f2;
                        if (i6 >= arrayList.size()) {
                            if (!z6) {
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj2 = arrayList.get(i7);
                                    i7++;
                                    TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2 = (TL_stars.StarGiftUpgradePrice) obj2;
                                    Date date = new Date(starGiftUpgradePrice2.date * 1000);
                                    q1cVar.g(on6.D0().o0().format(date) + ", " + on6.D0().p0().format(date), fhb.j1(false, "⭐️ ".concat(on6.E((int) starGiftUpgradePrice2.upgrade_stars, ',')), 0.8f, null), null, null);
                                }
                            }
                            float f4 = f + f3;
                            linearLayout.addView(q1cVar, zdf.s(-1, -2, 7, f4, 16.0f, f4, 15.0f));
                            TextView b6 = ymf.b(context, 12.0f, j6c.s6, false, null);
                            le9.q(b6, 17, null, 2131749784);
                            linearLayout.addView(b6, zdf.t(-1, -2, 17, 32, 0, 32, 15));
                            float f5 = ncbVar2.v0 / cm.p;
                            FrameLayout frameLayout = new FrameLayout(ncbVar2.getContext());
                            ncbVar2.S1 = frameLayout;
                            m7c.h(j6c.b5, ncbVar2.K0, frameLayout);
                            View view = new View(ncbVar2.getContext());
                            m7c.h(j6c.X6, ncbVar2.K0, view);
                            ncbVar2.S1.addView(view, zdf.a(-1.0f, 1.0f / cm.p, 55));
                            f71 f71Var2 = new f71(ncbVar2.K0, ncbVar2.getContext(), true);
                            ncbVar2.T1 = f71Var2;
                            float f6 = f5 + 16.0f;
                            ncbVar2.S1.addView(f71Var2, zdf.d(-1, 48.0f, v18.D1, f6, 16.0f, f6, 16.0f));
                            ncbVar2.b.addView(ncbVar2.S1, zdf.e(-1, -2, 87));
                            bn9 bn9Var = ncbVar2.m1;
                            bn9Var.setPadding(bn9Var.getPaddingLeft(), bn9Var.getPaddingTop(), bn9Var.getPaddingRight(), cm.M(80.0f) + bn9Var.getPaddingBottom());
                            ncbVar2.T1.i(pcb.h2(on6.M0(2131743410, null)), false, true);
                            ncbVar2.T1.setOnClickListener(new wya(ncbVar2, (byte) 9));
                            pcbVar.n2 = ncbVar2;
                            ncbVar2.show();
                            break;
                        } else {
                            if (currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i)).date)) {
                                Date date2 = new Date(r15.date * 1000);
                                q1cVar.g(on6.D0().o0().format(date2) + ", " + on6.D0().p0().format(date2), fhb.j1(false, "⭐️ ".concat(on6.E((int) r15.upgrade_stars, ',')), 0.8f, null), null, null);
                                z6 = true;
                            }
                            i6++;
                            f2 = f3;
                        }
                    }
                }
                break;
            case 6:
                e S = LaunchActivity.S();
                pcbVar.dismiss();
                if (S != null) {
                    S.presentFragment(new c0c());
                    break;
                }
                break;
            case 7:
                pcbVar.dismiss();
                break;
            case 8:
                new pd4(pcbVar.getContext()).show();
                break;
            case 9:
                new m09((e) new nw0(pcbVar, (byte) 14), 12, false).show();
                break;
            case 10:
                q99 q99Var = pcbVar.m3;
                if (q99Var != null) {
                    q99Var.run();
                }
                pcbVar.dismiss();
                break;
            case 11:
                q99 q99Var2 = pcbVar.m3;
                if (q99Var2 != null) {
                    q99Var2.run();
                }
                pcbVar.dismiss();
                break;
            case 12:
                q99 q99Var3 = pcbVar.m3;
                if (q99Var3 != null) {
                    q99Var3.run();
                }
                pcbVar.dismiss();
                break;
            case 13:
                pcb pcbVar2 = this.b;
                f71 f71Var3 = pcbVar2.e2;
                if (!f71Var3.U) {
                    TL_stars.InputSavedStarGift r1 = pcbVar2.r1();
                    ug7 ug7Var = pcbVar2.E2;
                    if (ug7Var == null || (message = ug7Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = pcbVar2.C2;
                        if (savedStarGift != null) {
                            z2 = true;
                            z3 = !savedStarGift.unsaved;
                            document2 = savedStarGift.gift.getDocument();
                        }
                    } else {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                            z3 = tL_messageActionStarGift.saved;
                            document2 = tL_messageActionStarGift.gift.getDocument();
                        } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                            z3 = tL_messageActionStarGiftUnique.saved;
                            document2 = tL_messageActionStarGiftUnique.gift.getDocument();
                        }
                        z2 = true;
                    }
                    TLRPC.Document document3 = document2;
                    f71Var3.setLoading(z2);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.unsave = z3;
                    savestargift.stargift = r1;
                    if (pcbVar2.C2 == null || (C = afb.v(pcbVar2.a, false).C(pcbVar2.R1, false)) == null) {
                        z4 = false;
                    } else {
                        C.n(pcbVar2.C2, savestargift.unsave);
                        z4 = true;
                    }
                    ConnectionsManager.getInstance(pcbVar2.a).sendRequest(savestargift, new uc7(pcbVar2, z4, document3, z3, savestargift));
                    break;
                }
                break;
            case 14:
                pcbVar.e2.setLoading(false);
                pcbVar.z2(0, true, null);
                break;
            case 15:
                final pcb pcbVar3 = this.b;
                final long e = ztc.h(pcbVar3.a).e();
                final TL_stars.InputSavedStarGift r12 = pcbVar3.r1();
                if (r12 != null) {
                    ug7 ug7Var2 = pcbVar3.E2;
                    if (ug7Var2 != null) {
                        i2 = ug7Var2.k.date;
                        boolean T3 = ug7Var2.T3();
                        TLRPC.Message message3 = pcbVar3.E2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                long n2 = peer != null ? gl3.n(peer) : T3 ? ug7.B0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? gl3.n(peer2) : T3 ? e : ug7.B0(pcbVar3.E2.k);
                                j = tL_messageActionStarGift2.convert_stars;
                                j3 = n2;
                                j2 = 2666000;
                            }
                        }
                    } else {
                        TL_stars.SavedStarGift savedStarGift2 = pcbVar3.C2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : gl3.n(savedStarGift2.from_id);
                            j = pcbVar3.C2.convert_stars;
                            j2 = 2666000;
                            j3 = pcbVar3.R1;
                        }
                    }
                    int max = Math.max(1, (((int) ep7.s1(pcbVar3.a).q4.F3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(pcbVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pcbVar3.K0, pcbVar3.getContext());
                    String M0 = on6.M0(2131750151, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = cm.V2(on6.G(max, "Gift2ConvertText2", (muc.C(n) || n == j2) ? on6.M0(2131744473, null) : gl3.s(n), on6.H(',', "Gift2ConvertStars", (int) j)));
                    final long j8 = j3;
                    alertDialog$Builder.j(on6.M0(2131750158, null), new wd() { // from class: nab
                        @Override // wd
                        public final void p(ee eeVar2, int i8) {
                            pcb pcbVar4 = pcb.this;
                            TL_stars.InputSavedStarGift inputSavedStarGift = r12;
                            long j9 = j8;
                            long j10 = e;
                            long j11 = j;
                            pcbVar4.getClass();
                            ee eeVar3 = new ee(3, null, a.b);
                            eeVar3.r(500L);
                            TL_stars.convertStarGift convertstargift = new TL_stars.convertStarGift();
                            convertstargift.stargift = inputSavedStarGift;
                            ConnectionsManager.getInstance(pcbVar4.a).sendRequest(convertstargift, new e9b(pcbVar4, eeVar3, j9, j10, j11));
                        }
                    });
                    wz8.z(null, 2131752564, alertDialog$Builder, null);
                    break;
                }
                break;
            case 16:
                mq2[] mq2VarArr = pcbVar.v3;
                f71 f71Var4 = pcbVar.e2;
                if (pcbVar.a3.b == 1 && !pcbVar.L) {
                    TL_stars.InputSavedStarGift r13 = pcbVar.r1();
                    ug7 ug7Var3 = pcbVar.E2;
                    if (ug7Var3 != null) {
                        TLRPC.MessageAction messageAction3 = ug7Var3.k.action;
                        if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction3;
                            j4 = 0;
                            long j9 = tL_messageActionStarGift3.upgrade_stars;
                            str2 = tL_messageActionStarGift3.prepaid_upgrade_hash;
                            if (j9 <= 0) {
                                break;
                            }
                            z5 = false;
                        }
                    } else {
                        j4 = 0;
                        TL_stars.SavedStarGift savedStarGift3 = pcbVar.C2;
                        if (savedStarGift3 != null) {
                            long j10 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j10 <= 0) {
                                break;
                            }
                            z5 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(pcbVar.a).getCurrentTime();
                    if (pcbVar.s3 != null) {
                        j5 = j4;
                        for (int i8 = 0; i8 < pcbVar.s3.size(); i8++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) pcbVar.s3.get(i8);
                            if (starGiftUpgradePrice.date >= currentTime2) {
                                i3 = i8;
                                if (pcbVar.u3 != null) {
                                    for (int i9 = 0; i9 < pcbVar.u3.invoice.prices.size(); i9++) {
                                        j5 += pcbVar.u3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j11 = j5;
                                if (i3 > 0 && !pcbVar.t3) {
                                    pcbVar.t3 = true;
                                    if (pcbVar.s3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            pcbVar.s3.remove(0);
                                        }
                                    }
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ep7.s1(pcbVar.a).j1(pcbVar.R1);
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = pcbVar.t2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = r13;
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = ty0.u(pcbVar.K0, false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                        tL_payments_getPaymentForm.flags |= 1;
                                    }
                                    ConnectionsManager.getInstance(pcbVar.a).sendRequest(tL_payments_getPaymentForm, new oab(pcbVar, b2));
                                }
                                if (z5) {
                                    f71Var4.i(fhb.c1(on6.a0(null, null, 2131749790, Long.valueOf(j11)), 1.13f, mq2VarArr), true, true);
                                } else {
                                    f71Var4.i(fhb.c1(on6.a0(null, null, 2131749991, Long.valueOf(j11)), 1.13f, mq2VarArr), true, true);
                                }
                                ncbVar = pcbVar.n2;
                                if (ncbVar != null) {
                                    ncbVar.T0(j11);
                                }
                                if (starGiftUpgradePrice == null) {
                                    int i11 = starGiftUpgradePrice.date - currentTime2;
                                    String h0 = i11 < 86400 ? cm.h0(i11, false, true) : on6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    jo joVar = f71Var4.e;
                                    joVar.E = false;
                                    joVar.F = true;
                                    joVar.G = true;
                                    joVar.H = false;
                                    joVar.I = false;
                                    f71Var4.g(on6.a0(null, null, 2131749789, h0), true);
                                    cm.g3(pcbVar.w3, 1000L);
                                    break;
                                } else {
                                    f71Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    } else {
                        j5 = j4;
                    }
                    starGiftUpgradePrice = null;
                    i3 = -1;
                    if (pcbVar.u3 != null) {
                    }
                    long j112 = j5;
                    if (i3 > 0) {
                        pcbVar.t3 = true;
                        if (pcbVar.s3 != null) {
                        }
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = ty0.u(pcbVar.K0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(pcbVar.a).sendRequest(tL_payments_getPaymentForm2, new oab(pcbVar, b2));
                    }
                    if (z5) {
                    }
                    ncbVar = pcbVar.n2;
                    if (ncbVar != null) {
                    }
                    if (starGiftUpgradePrice == null) {
                    }
                }
                break;
            case 17:
                pcbVar.onBackPressed();
                break;
            case 18:
                TL_stars.SavedStarGift savedStarGift4 = pcbVar.C2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    qeb C2 = afb.v(pcbVar.a, false).C(pcbVar.R1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = pcbVar.C2;
                        C2.n(savedStarGift5, savedStarGift5.unsaved);
                    }
                    TL_stars.saveStarGift savestargift2 = new TL_stars.saveStarGift();
                    savestargift2.stargift = pcbVar.r1();
                    savestargift2.unsave = pcbVar.C2.unsaved;
                    ConnectionsManager.getInstance(pcbVar.a).sendRequest(savestargift2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = pcbVar.C2;
                boolean z7 = savedStarGift6.pinned_to_top;
                if (((reb) pcbVar.D2).r(savedStarGift6, !z7, false)) {
                    new da9(pcbVar.getContext(), pcbVar.R1, pcbVar.C2, pcbVar.K0, new h9b(pcbVar, b2)).show();
                    break;
                } else if (z7) {
                    xv2.v(null, 2131749793, pcbVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    pcbVar.j().I(R.raw.ic_pin, on6.M0(2131750000, null), on6.M0(2131750001, null)).j();
                    break;
                }
            case 19:
                pcbVar.d2();
                break;
            case 20:
                pcbVar.U1();
                break;
            case 21:
                pcbVar.T1();
                break;
            case 22:
                pcbVar.V1();
                break;
            case 23:
                long n1 = pcbVar.n1();
                if (n1 != 0) {
                    pcbVar.W1(n1);
                    break;
                }
                break;
            case 24:
                pcb pcbVar4 = this.b;
                TL_stars.InputSavedStarGift r14 = pcbVar4.r1();
                if (r14 != null) {
                    long e2 = ztc.h(pcbVar4.a).e();
                    ug7 ug7Var4 = pcbVar4.E2;
                    if (ug7Var4 != null && (message2 = ug7Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = gl3.n(peer3);
                            }
                            long j12 = e2;
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, pcbVar4.K0, pcbVar4.getContext());
                            String M02 = on6.M0(2131750143, null);
                            ee eeVar2 = alertDialog$Builder2.a;
                            eeVar2.V = M02;
                            eeVar2.X = on6.M0(2131750142, null);
                            alertDialog$Builder2.j(on6.M0(2131751557, null), new mu0((Object) pcbVar4, (Object) r14, j12, (byte) 9));
                            alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (pcbVar4.C2 != null) {
                        e2 = pcbVar4.R1;
                        long j122 = e2;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, pcbVar4.K0, pcbVar4.getContext());
                        String M022 = on6.M0(2131750143, null);
                        ee eeVar22 = alertDialog$Builder22.a;
                        eeVar22.V = M022;
                        eeVar22.X = on6.M0(2131750142, null);
                        alertDialog$Builder22.j(on6.M0(2131751557, null), new mu0((Object) pcbVar4, (Object) r14, j122, (byte) 9));
                        alertDialog$Builder22.g(on6.M0(2131752564, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 25:
                pcbVar.R1(true);
                break;
            case 26:
                pcbVar.O1();
                break;
            case 27:
                pcbVar.L1();
                break;
            case 28:
                pcbVar.u2();
                break;
            default:
                pcbVar.s2();
                break;
        }
    }
}
