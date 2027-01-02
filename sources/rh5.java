// default package

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class rh5 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ View d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ ViewGroup h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ rh5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.a = b;
        this.c = obj;
        this.d = view;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.b = i;
        this.h = viewGroup;
        this.i = obj5;
        this.j = obj6;
        this.k = obj7;
        this.l = obj8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0581, code lost:
    
        if (r1.preview == false) goto L237;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04f9  */
    /* JADX WARN: Type inference failed for: r10v10, types: [rqe] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v21, types: [a61[], java.lang.String, qqe[]] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [a61[], java.lang.String, qqe[]] */
    /* JADX WARN: Type inference failed for: r7v13, types: [pyf] */
    @Override // xjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        qm7 qm7Var;
        kz0 kz0Var;
        qm7 qm7Var2;
        kz0 kz0Var2;
        int i2;
        char c;
        qm7 qm7Var3;
        kz0 kz0Var3;
        int i3;
        rqe rqeVar;
        Context context2;
        hcd hcdVar;
        boolean z3;
        boolean z4;
        long j;
        ?? r11;
        xw7 c2;
        ?? r14;
        qm7 qm7Var4;
        kz0 kz0Var4;
        byte b = this.a;
        Object obj2 = this.l;
        Object obj3 = this.k;
        Object obj4 = this.j;
        Object obj5 = this.i;
        ViewGroup viewGroup = this.h;
        Object obj6 = this.g;
        Object obj7 = this.f;
        Object obj8 = this.e;
        View view = this.d;
        Object obj9 = this.c;
        switch (b) {
            case 0:
                long[] jArr = (long[]) obj9;
                wa6 wa6Var = (wa6) obj7;
                ke keVar = (ke) viewGroup;
                ke keVar2 = (ke) obj5;
                ke keVar3 = (ke) obj4;
                i00 i00Var = (i00) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((e61) view).i(oxa.h1(false, md6.a0(null, null, 2131744573, md6.E(intValue, ',')), (jm2[]) obj8), true, true);
                wa6Var.g = jArr[0];
                ((ra6) obj6).set(wa6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = czh.b(i4, intValue2, 0);
                int b3 = czh.b(i4, num.intValue(), 1);
                int b4 = czh.b(i4, num.intValue(), 2);
                ((xo) keVar.b).c(b2 >= 60 ? md6.a0(null, null, 2131744798, Integer.valueOf(b2 / 60)) : md6.a0(null, null, 2131744796, Integer.valueOf(b2)), true, true);
                ((xo) keVar2.b).c(md6.E(b3, ','), true, true);
                ((xo) keVar3.b).c(md6.E(b4, ','), true, true);
                i00Var.f(czh.b(i4, num.intValue(), 3), czh.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                wyf wyfVar = (wyf) view;
                TextView textView = (TextView) obj8;
                final qm7[] qm7VarArr = (qm7[]) obj7;
                final ave aveVar = (ave) obj6;
                rqe rqeVar2 = (rqe) viewGroup;
                sjf sjfVar = (sjf) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                boolean z5 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                final byte b5 = 1;
                boolean z6 = wallettransaction.pending || wallettransaction.failed;
                boolean z7 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof srf) && ((srf) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z8 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof mcd);
                wyfVar.setVisibility(z8 ? 8 : 0);
                int i5 = this.b;
                if (z8) {
                    textView.setText(md6.M0(2131742271, null));
                    if (z7 && (qm7Var4 = qm7VarArr[0]) != null && (kz0Var4 = qm7Var4.n1) != null) {
                        kz0Var4.setTitle(md6.M0(2131742285, null));
                    }
                    i = i5;
                    textViewArr = textViewArr2;
                    context = context3;
                    z = z5;
                    z2 = z6;
                } else if (wallettransaction.key_change) {
                    i = i5;
                    textViewArr = textViewArr2;
                    context = context3;
                    z = z5;
                    z2 = z6;
                    if (z7 && (qm7Var = qm7VarArr[0]) != null && (kz0Var = qm7Var.n1) != null) {
                        kz0Var.setTitle(c.r("Grams", c.w(c.u(abs, false), 0.75f), 2131749149));
                    }
                } else {
                    bvd bvdVar = wallettransaction.nft;
                    if (bvdVar == null) {
                        fwe.X(wyfVar, z6 ? eve.t6 : eve.xi, aveVar);
                        i = i5;
                        SpannableStringBuilder w = c.w(c.u(abs, false), 0.75f);
                        w.insert(0, (CharSequence) (z5 ? "+" : "–"));
                        if (z6) {
                            textViewArr = textViewArr2;
                            z = z5;
                        } else {
                            textViewArr = textViewArr2;
                            z = z5;
                            w.setSpan(new ForegroundColorSpan(eve.u0(z5 ? eve.dk : eve.A6, aveVar)), 0, w.length(), 33);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) c.r("Grams", w, 2131749149));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, w);
                        int length = w.length() + indexOf;
                        if (indexOf > 0) {
                            z2 = z6;
                            context = context3;
                            i2 = 33;
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), 0, indexOf, 33);
                        } else {
                            context = context3;
                            z2 = z6;
                            i2 = 33;
                        }
                        if (indexOf >= 0 && length < spannableStringBuilder.length()) {
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), length, spannableStringBuilder.length(), i2);
                        }
                        wyfVar.setText(spannableStringBuilder);
                        CharSequence s = c.F(i).s(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? md6.M0(2131742466, null) : phf.a(textView, md6.M0(2131742337, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(eve.u0(wallettransaction.failed ? eve.j7 : eve.h6, aveVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(md6.V(null, null, 2131742248, s, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(s);
                        }
                        if (z7 && (qm7Var3 = qm7VarArr[c]) != null && (kz0Var3 = qm7Var3.n1) != null) {
                            kz0Var3.setTitle(c.r("Grams", w, 2131749149));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z5;
                        z2 = z6;
                        if (z7 && (qm7Var2 = qm7VarArr[0]) != null && (kz0Var2 = qm7Var2.n1) != null) {
                            kz0Var2.setTitle(TextUtils.isEmpty(bvdVar.name) ? md6.M0(2131742520, null) : wallettransaction.nft.name);
                        }
                    }
                }
                rqeVar2.removeAllViews();
                hcd hcdVar2 = wallettransaction.peer;
                if (hcdVar2 instanceof pcd) {
                    pcd pcdVar = (pcd) hcdVar2;
                    w8d b22 = rd7.w1(i).b2(Long.valueOf(pcdVar.user_id));
                    if (b22 != null && !hif.C(b22.id)) {
                        rqeVar2.n(z ? md6.M0(2131742338, null) : md6.M0(2131742363, null), i, pcdVar.user_id, new gmf(sjfVar, qm7VarArr, pcdVar, (byte) 11), md6.M0(2131742345, null), sjfVar != null ? null : new nsf(qm7VarArr, b22, (byte) 18));
                    }
                    rqe rqeVar3 = rqeVar2;
                    if (!TextUtils.isEmpty(pcdVar.domain) && !TextUtils.isEmpty(pcdVar.address)) {
                        rqeVar3.j(md6.M0(2131742473, null), pcdVar.domain, new gmf(qm7VarArr, b22, pcdVar, (byte) 12));
                    }
                    i3 = i;
                    rqeVar = rqeVar3;
                } else {
                    rqe rqeVar4 = rqeVar2;
                    if (hcdVar2 instanceof jcd) {
                        jcd jcdVar = (jcd) hcdVar2;
                        if (rd7.w1(i).O0(Long.valueOf(jcdVar.channel_id)) != null) {
                            rqeVar4.o(z ? md6.M0(2131742338, null) : md6.M0(2131742363, null), i, -jcdVar.channel_id, new gmf(sjfVar, qm7VarArr, jcdVar, (byte) 13));
                        }
                        i3 = i;
                        rqeVar = rqeVar4;
                        if (!TextUtils.isEmpty(jcdVar.domain)) {
                            rqeVar = rqeVar4;
                            if (!TextUtils.isEmpty(jcdVar.address)) {
                                rqeVar4.j(md6.M0(2131742473, null), jcdVar.domain, new nsf(qm7VarArr, jcdVar, (byte) 19));
                                rqeVar = rqeVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        rqeVar = rqeVar4;
                        if (hcdVar2 instanceof icd) {
                            final icd icdVar = (icd) hcdVar2;
                            rqeVar = rqeVar4;
                            if (!TextUtils.isEmpty(icdVar.domain)) {
                                if (TextUtils.isEmpty(icdVar.address)) {
                                    rqeVar4.j(z ? md6.M0(2131742338, null) : md6.M0(2131742363, null), icdVar.domain, new ud((byte) 10));
                                    rqeVar = rqeVar4;
                                } else {
                                    final byte b6 = 0;
                                    rqeVar4.i(z ? md6.M0(2131742338, null) : md6.M0(2131742363, null), icdVar.domain, new Runnable() { // from class: pyf
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            final icd icdVar2 = icdVar;
                                            qm7[] qm7VarArr2 = qm7VarArr;
                                            final byte b8 = 0;
                                            switch (b7) {
                                                case 0:
                                                    final byte b9 = 1;
                                                    qm7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dyf
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b10 = b9;
                                                            icd icdVar3 = icdVar2;
                                                            switch (b10) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        b3g b3gVar = new b3g(icdVar3.address);
                                                                        b3gVar.I0(icdVar3.domain);
                                                                        T.presentFragment(b3gVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        b3g b3gVar2 = new b3g(icdVar3.address);
                                                                        b3gVar2.I0(icdVar3.domain);
                                                                        T2.presentFragment(b3gVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    qm7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    qm7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dyf
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b10 = b8;
                                                            icd icdVar3 = icdVar2;
                                                            switch (b10) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        b3g b3gVar = new b3g(icdVar3.address);
                                                                        b3gVar.I0(icdVar3.domain);
                                                                        T.presentFragment(b3gVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        b3g b3gVar2 = new b3g(icdVar3.address);
                                                                        b3gVar2.I0(icdVar3.domain);
                                                                        T2.presentFragment(b3gVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    qm7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131742345, null), sjfVar != null ? null : new Runnable() { // from class: pyf
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b5;
                                            final icd icdVar2 = icdVar;
                                            qm7[] qm7VarArr2 = qm7VarArr;
                                            final byte b8 = 0;
                                            switch (b7) {
                                                case 0:
                                                    final byte b9 = 1;
                                                    qm7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dyf
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b10 = b9;
                                                            icd icdVar3 = icdVar2;
                                                            switch (b10) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        b3g b3gVar = new b3g(icdVar3.address);
                                                                        b3gVar.I0(icdVar3.domain);
                                                                        T.presentFragment(b3gVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        b3g b3gVar2 = new b3g(icdVar3.address);
                                                                        b3gVar2.I0(icdVar3.domain);
                                                                        T2.presentFragment(b3gVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    qm7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    qm7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dyf
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b10 = b8;
                                                            icd icdVar3 = icdVar2;
                                                            switch (b10) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        b3g b3gVar = new b3g(icdVar3.address);
                                                                        b3gVar.I0(icdVar3.domain);
                                                                        T.presentFragment(b3gVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        b3g b3gVar2 = new b3g(icdVar3.address);
                                                                        b3gVar2.I0(icdVar3.domain);
                                                                        T2.presentFragment(b3gVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    qm7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                    rqeVar = rqeVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof kcd) && (c2 = xw7.c(wallettransaction)) != null) {
                    String str = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    rqeVar.g(md6.M0(2131742394, null), c2.e(), null, null);
                    boolean z9 = c2.a == 9;
                    if (j2 > 0) {
                        r14 = 0;
                        rqeVar.g(md6.M0(z9 ? 2131749398 : 2131749396, null), ww7.l(j2), null, null);
                    } else {
                        r14 = 0;
                    }
                    if (z9 && c2.i > 0) {
                        rqeVar.g(md6.M0(2131749397, r14), ww7.m(c2.i), r14, r14);
                    }
                    if (i6 > 0) {
                        rqeVar.g(md6.M0(2131749400, r14), md6.Q(i6), r14, r14);
                    }
                    if (c2.k) {
                        rqeVar.g(md6.M0(2131749402, r14), ww7.l(c2.h), r14, r14);
                    }
                    if (str != null) {
                        final byte b7 = 0;
                        rqeVar.k(md6.M0(c2.m, r14), szf.w0(str, new Runnable() { // from class: qyf
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b8 = b7;
                                ave aveVar2 = aveVar;
                                qm7[] qm7VarArr2 = qm7VarArr;
                                switch (b8) {
                                    case 0:
                                        new d41(qm7VarArr2[0].H, aveVar2).Q(R.raw.copy, 36, md6.M0(2131742546, null)).k(false);
                                        break;
                                    default:
                                        new d41(qm7VarArr2[0].H, aveVar2).Q(R.raw.copy, 36, md6.M0(2131742546, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                hcd hcdVar3 = wallettransaction.peer;
                if (hcdVar3 instanceof mcd) {
                    dcd dcdVar = ((mcd) hcdVar3).action;
                    l65 e = l65.e(i3);
                    rqeVar.g(md6.M0(2131742289, null), md6.M0(dcdVar == dcd.a ? 2131742298 : dcdVar == dcd.c ? 2131742296 : 2131742297, null), null, null);
                    if ((wallettransaction.peer instanceof k65) || (!wallettransaction.pending && e.g(wallettransaction))) {
                        context2 = context;
                        bzf bzfVar = new bzf(context2, e);
                        bzfVar.setGravity(16);
                        bzfVar.setIncludeFontPadding(false);
                        bzfVar.setTextSize(1, 14.0f);
                        fwe.X(bzfVar, eve.A6, aveVar);
                        rqeVar.d(bzfVar, md6.M0(2131742286, null));
                        hcdVar = wallettransaction.peer;
                        z3 = hcdVar instanceof pcd;
                        if (!z3 || (hcdVar instanceof jcd) || (hcdVar instanceof icd)) {
                            if (z3) {
                                pcd pcdVar2 = (pcd) hcdVar;
                                if (rd7.w1(i3).b2(Long.valueOf(pcdVar2.user_id)) != null && !hif.C(pcdVar2.user_id)) {
                                    z4 = true;
                                    final byte b8 = 1;
                                    rqeVar.k(md6.M0(2131742548, null), szf.w0(hcdVar.address, new Runnable() { // from class: qyf
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b8;
                                            ave aveVar2 = aveVar;
                                            qm7[] qm7VarArr2 = qm7VarArr;
                                            switch (b82) {
                                                case 0:
                                                    new d41(qm7VarArr2[0].H, aveVar2).Q(R.raw.copy, 36, md6.M0(2131742546, null)).k(false);
                                                    break;
                                                default:
                                                    new d41(qm7VarArr2[0].H, aveVar2).Q(R.raw.copy, 36, md6.M0(2131742546, null)).k(false);
                                                    break;
                                            }
                                        }
                                    }), 14, null, sjfVar != null && !z4 && TextUtils.isEmpty(hcdVar.domain) && !TextUtils.isEmpty(hcdVar.address) ? md6.M0(2131742345, null) : null, new nsf(qm7VarArr, hcdVar, (byte) 17));
                                }
                            }
                            z4 = false;
                            final byte b82 = 1;
                            rqeVar.k(md6.M0(2131742548, null), szf.w0(hcdVar.address, new Runnable() { // from class: qyf
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b822 = b82;
                                    ave aveVar2 = aveVar;
                                    qm7[] qm7VarArr2 = qm7VarArr;
                                    switch (b822) {
                                        case 0:
                                            new d41(qm7VarArr2[0].H, aveVar2).Q(R.raw.copy, 36, md6.M0(2131742546, null)).k(false);
                                            break;
                                        default:
                                            new d41(qm7VarArr2[0].H, aveVar2).Q(R.raw.copy, 36, md6.M0(2131742546, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, sjfVar != null && !z4 && TextUtils.isEmpty(hcdVar.domain) && !TextUtils.isEmpty(hcdVar.address) ? md6.M0(2131742345, null) : null, new nsf(qm7VarArr, hcdVar, (byte) 17));
                        }
                        if (abs2 > 0) {
                            j = abs2;
                            if (wallettransaction.nft == null) {
                                break;
                            }
                            TextView textView2 = new TextView(context2);
                            textViewArr[0] = textView2;
                            textView2.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            fwe.X(textViewArr[0], !z2 ? eve.t6 : eve.A6, aveVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(szf.x0(i3, j, aveVar));
                            r11 = 0;
                            rqeVar.d(textViewArr[0], md6.M0(2131742464, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            jm2 jm2Var = new jm2(R.drawable.wallet_gram_small, 2);
                            jm2Var.d = false;
                            jm2Var.c(pm.M(16.0f));
                            float M = pm.M(1.0f);
                            jm2Var.r = 0.0f;
                            jm2Var.s = M;
                            spannableStringBuilder3.setSpan(jm2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) md6.M0(2131742461, null));
                            rqeVar.f(md6.M0(2131742464, null), spannableStringBuilder3, "?", new o87((Object) context2, (Object) aveVar, i3, abs2, (byte) 22), null);
                            r11 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            fwe.X(textViewArr[0], !z2 ? eve.t6 : eve.A6, aveVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(szf.x0(i3, j, aveVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(md6.M0(2131748415, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new hc6(pm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r11 = 0;
                            rqeVar.d(textViewArr[0], md6.M0(2131742464, null));
                        }
                        if (wallettransaction.date == 0) {
                            rqeVar.g(md6.M0(2131742488, r11), md6.Q(wallettransaction.date), r11, r11);
                            break;
                        }
                    }
                }
                context2 = context;
                hcdVar = wallettransaction.peer;
                z3 = hcdVar instanceof pcd;
                if (!z3) {
                }
                if (z3) {
                }
                z4 = false;
                final byte b822 = 1;
                rqeVar.k(md6.M0(2131742548, null), szf.w0(hcdVar.address, new Runnable() { // from class: qyf
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b8222 = b822;
                        ave aveVar2 = aveVar;
                        qm7[] qm7VarArr2 = qm7VarArr;
                        switch (b8222) {
                            case 0:
                                new d41(qm7VarArr2[0].H, aveVar2).Q(R.raw.copy, 36, md6.M0(2131742546, null)).k(false);
                                break;
                            default:
                                new d41(qm7VarArr2[0].H, aveVar2).Q(R.raw.copy, 36, md6.M0(2131742546, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, sjfVar != null && !z4 && TextUtils.isEmpty(hcdVar.domain) && !TextUtils.isEmpty(hcdVar.address) ? md6.M0(2131742345, null) : null, new nsf(qm7VarArr, hcdVar, (byte) 17));
                if (abs2 > 0) {
                }
                if (wallettransaction.date == 0) {
                }
                break;
        }
    }
}
