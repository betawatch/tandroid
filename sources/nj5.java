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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class nj5 implements yjf {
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

    public /* synthetic */ nj5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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

    /* JADX WARN: Code restructure failed: missing block: B:131:0x057a, code lost:
    
        if (r1.preview == false) goto L237;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04f3  */
    /* JADX WARN: Type inference failed for: r10v10, types: [mqe] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v22, types: [g61[], java.lang.String, lqe[]] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [g61[], java.lang.String, lqe[]] */
    /* JADX WARN: Type inference failed for: r16v4, types: [mqe] */
    /* JADX WARN: Type inference failed for: r3v35, types: [syf] */
    /* JADX WARN: Type inference failed for: r7v13, types: [tyf] */
    @Override // yjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        ep7 ep7Var;
        pz0 pz0Var;
        ep7 ep7Var2;
        pz0 pz0Var2;
        int i2;
        char c;
        ep7 ep7Var3;
        pz0 pz0Var3;
        int i3;
        tyf tyfVar;
        mqe mqeVar;
        Context context2;
        final dcd dcdVar;
        boolean z3;
        long j;
        ?? r11;
        nz7 c2;
        ?? r14;
        ep7 ep7Var4;
        pz0 pz0Var4;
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
                yc6 yc6Var = (yc6) obj7;
                ke keVar = (ke) viewGroup;
                ke keVar2 = (ke) obj5;
                ke keVar3 = (ke) obj4;
                oj5 oj5Var = (oj5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((k61) view).i(n2b.h1(false, rf6.a0(null, null, 2131744574, rf6.E(intValue, ',')), (fn2[]) obj8), true, true);
                yc6Var.g = jArr[0];
                ((tc6) obj6).set(yc6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = pj5.b(i4, intValue2, 0);
                int b3 = pj5.b(i4, num.intValue(), 1);
                int b4 = pj5.b(i4, num.intValue(), 2);
                ((xo) keVar.b).c(b2 >= 60 ? rf6.a0(null, null, 2131744798, Integer.valueOf(b2 / 60)) : rf6.a0(null, null, 2131744796, Integer.valueOf(b2)), true, true);
                ((xo) keVar2.b).c(rf6.E(b3, ','), true, true);
                ((xo) keVar3.b).c(rf6.E(b4, ','), true, true);
                oj5Var.f(pj5.b(i4, num.intValue(), 3), pj5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                azf azfVar = (azf) view;
                TextView textView = (TextView) obj8;
                final ep7[] ep7VarArr = (ep7[]) obj7;
                final wue wueVar = (wue) obj6;
                mqe mqeVar2 = (mqe) viewGroup;
                tjf tjfVar = (tjf) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                final byte b5 = 1;
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof urf) && ((urf) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof icd);
                azfVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(rf6.M0(2131742333, null));
                    if (z6 && (ep7Var4 = ep7VarArr[0]) != null && (pz0Var4 = ep7Var4.n1) != null) {
                        pz0Var4.setTitle(rf6.M0(2131742347, null));
                    }
                    i = i5;
                    textViewArr = textViewArr2;
                    context = context3;
                    z = z4;
                    z2 = z5;
                } else if (wallettransaction.key_change) {
                    i = i5;
                    textViewArr = textViewArr2;
                    context = context3;
                    z = z4;
                    z2 = z5;
                    if (z6 && (ep7Var = ep7VarArr[0]) != null && (pz0Var = ep7Var.n1) != null) {
                        pz0Var.setTitle(c.r("Grams", c.w(c.u(abs, false), 0.75f), 2131749149));
                    }
                } else {
                    wud wudVar = wallettransaction.nft;
                    if (wudVar == null) {
                        bwe.X(azfVar, z5 ? ave.t6 : ave.xi, wueVar);
                        i = i5;
                        SpannableStringBuilder w = c.w(c.u(abs, false), 0.75f);
                        w.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            w.setSpan(new ForegroundColorSpan(ave.u0(z4 ? ave.dk : ave.A6, wueVar)), 0, w.length(), 33);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) c.r("Grams", w, 2131749149));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, w);
                        int length = w.length() + indexOf;
                        if (indexOf > 0) {
                            z2 = z5;
                            context = context3;
                            i2 = 33;
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), 0, indexOf, 33);
                        } else {
                            context = context3;
                            z2 = z5;
                            i2 = 33;
                        }
                        if (indexOf >= 0 && length < spannableStringBuilder.length()) {
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), length, spannableStringBuilder.length(), i2);
                        }
                        azfVar.setText(spannableStringBuilder);
                        CharSequence s = c.F(i).s(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? rf6.M0(2131742528, null) : qhf.a(textView, rf6.M0(2131742399, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(ave.u0(wallettransaction.failed ? ave.j7 : ave.h6, wueVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(rf6.V(null, null, 2131742310, s, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(s);
                        }
                        if (z6 && (ep7Var3 = ep7VarArr[c]) != null && (pz0Var3 = ep7Var3.n1) != null) {
                            pz0Var3.setTitle(c.r("Grams", w, 2131749149));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (ep7Var2 = ep7VarArr[0]) != null && (pz0Var2 = ep7Var2.n1) != null) {
                            pz0Var2.setTitle(TextUtils.isEmpty(wudVar.name) ? rf6.M0(2131742582, null) : wallettransaction.nft.name);
                        }
                    }
                }
                mqeVar2.removeAllViews();
                final dcd dcdVar2 = wallettransaction.peer;
                if (dcdVar2 instanceof lcd) {
                    lcd lcdVar = (lcd) dcdVar2;
                    s8d b22 = gg7.w1(i).b2(Long.valueOf(lcdVar.user_id));
                    if (b22 != null && !iif.C(b22.id)) {
                        mqeVar2.n(z ? rf6.M0(2131742400, null) : rf6.M0(2131742425, null), i, lcdVar.user_id, new gmf(tjfVar, ep7VarArr, lcdVar, (byte) 11), rf6.M0(2131742407, null), tjfVar != null ? null : new psf(ep7VarArr, b22, (byte) 17));
                    }
                    mqe mqeVar3 = mqeVar2;
                    if (!TextUtils.isEmpty(lcdVar.domain) && !TextUtils.isEmpty(lcdVar.address)) {
                        mqeVar3.j(rf6.M0(2131742535, null), lcdVar.domain, new gmf(ep7VarArr, b22, lcdVar, (byte) 12));
                    }
                    i3 = i;
                    mqeVar = mqeVar3;
                } else {
                    mqe mqeVar4 = mqeVar2;
                    if (dcdVar2 instanceof fcd) {
                        if (gg7.w1(i).O0(Long.valueOf(dcdVar2.channel_id)) != null) {
                            mqeVar4.o(z ? rf6.M0(2131742400, null) : rf6.M0(2131742425, null), i, -dcdVar2.channel_id, new gmf(tjfVar, ep7VarArr, dcdVar2, (byte) 13));
                        }
                        i3 = i;
                        mqeVar = mqeVar4;
                        if (!TextUtils.isEmpty(dcdVar2.domain)) {
                            mqeVar = mqeVar4;
                            if (!TextUtils.isEmpty(dcdVar2.address)) {
                                mqeVar4.j(rf6.M0(2131742535, null), dcdVar2.domain, new Runnable() { // from class: syf
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        final dcd dcdVar3 = dcdVar2;
                                        ep7[] ep7VarArr2 = ep7VarArr;
                                        final byte b7 = 0;
                                        switch (b6) {
                                            case 0:
                                                final byte b8 = 1;
                                                ep7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: gyf
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b8;
                                                        dcd dcdVar4 = dcdVar3;
                                                        switch (b9) {
                                                            case 0:
                                                                e T = LaunchActivity.T();
                                                                if (T != null) {
                                                                    e3g e3gVar = new e3g(dcdVar4.address);
                                                                    e3gVar.I0(dcdVar4.domain);
                                                                    T.presentFragment(e3gVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(new e3g(dcdVar4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                ep7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                ep7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: gyf
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b7;
                                                        dcd dcdVar4 = dcdVar3;
                                                        switch (b9) {
                                                            case 0:
                                                                e T = LaunchActivity.T();
                                                                if (T != null) {
                                                                    e3g e3gVar = new e3g(dcdVar4.address);
                                                                    e3gVar.I0(dcdVar4.domain);
                                                                    T.presentFragment(e3gVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(new e3g(dcdVar4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                ep7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                mqeVar = mqeVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        mqeVar = mqeVar4;
                        if (dcdVar2 instanceof ecd) {
                            final ecd ecdVar = (ecd) dcdVar2;
                            mqeVar = mqeVar4;
                            if (!TextUtils.isEmpty(ecdVar.domain)) {
                                if (TextUtils.isEmpty(ecdVar.address)) {
                                    mqeVar4.j(z ? rf6.M0(2131742400, null) : rf6.M0(2131742425, null), ecdVar.domain, new ud((byte) 10));
                                    mqeVar = mqeVar4;
                                } else {
                                    String M0 = z ? rf6.M0(2131742400, null) : rf6.M0(2131742425, null);
                                    String str = ecdVar.domain;
                                    final byte b6 = 0;
                                    Runnable runnable = new Runnable() { // from class: tyf
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            final ecd ecdVar2 = ecdVar;
                                            ep7[] ep7VarArr2 = ep7VarArr;
                                            final byte b8 = 0;
                                            switch (b7) {
                                                case 0:
                                                    final byte b9 = 1;
                                                    ep7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fyf
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b10 = b9;
                                                            ecd ecdVar3 = ecdVar2;
                                                            switch (b10) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        e3g e3gVar = new e3g(ecdVar3.address);
                                                                        e3gVar.I0(ecdVar3.domain);
                                                                        T.presentFragment(e3gVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        e3g e3gVar2 = new e3g(ecdVar3.address);
                                                                        e3gVar2.I0(ecdVar3.domain);
                                                                        T2.presentFragment(e3gVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    ep7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    ep7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fyf
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b10 = b8;
                                                            ecd ecdVar3 = ecdVar2;
                                                            switch (b10) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        e3g e3gVar = new e3g(ecdVar3.address);
                                                                        e3gVar.I0(ecdVar3.domain);
                                                                        T.presentFragment(e3gVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        e3g e3gVar2 = new e3g(ecdVar3.address);
                                                                        e3gVar2.I0(ecdVar3.domain);
                                                                        T2.presentFragment(e3gVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    ep7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = rf6.M0(2131742407, null);
                                    if (tjfVar != null) {
                                        tyfVar = null;
                                    } else {
                                        final byte b7 = 1;
                                        tyfVar = new Runnable() { // from class: tyf
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b7;
                                                final ecd ecdVar2 = ecdVar;
                                                ep7[] ep7VarArr2 = ep7VarArr;
                                                final byte b8 = 0;
                                                switch (b72) {
                                                    case 0:
                                                        final byte b9 = 1;
                                                        ep7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fyf
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b10 = b9;
                                                                ecd ecdVar3 = ecdVar2;
                                                                switch (b10) {
                                                                    case 0:
                                                                        e T = LaunchActivity.T();
                                                                        if (T != null) {
                                                                            e3g e3gVar = new e3g(ecdVar3.address);
                                                                            e3gVar.I0(ecdVar3.domain);
                                                                            T.presentFragment(e3gVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e T2 = LaunchActivity.T();
                                                                        if (T2 != null) {
                                                                            e3g e3gVar2 = new e3g(ecdVar3.address);
                                                                            e3gVar2.I0(ecdVar3.domain);
                                                                            T2.presentFragment(e3gVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        ep7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        ep7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fyf
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b10 = b8;
                                                                ecd ecdVar3 = ecdVar2;
                                                                switch (b10) {
                                                                    case 0:
                                                                        e T = LaunchActivity.T();
                                                                        if (T != null) {
                                                                            e3g e3gVar = new e3g(ecdVar3.address);
                                                                            e3gVar.I0(ecdVar3.domain);
                                                                            T.presentFragment(e3gVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e T2 = LaunchActivity.T();
                                                                        if (T2 != null) {
                                                                            e3g e3gVar2 = new e3g(ecdVar3.address);
                                                                            e3gVar2.I0(ecdVar3.domain);
                                                                            T2.presentFragment(e3gVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        ep7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    mqeVar4.i(M0, str, runnable, M02, tyfVar);
                                    mqeVar = mqeVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof gcd) && (c2 = nz7.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    mqeVar.g(rf6.M0(2131742456, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r14 = 0;
                        mqeVar.g(rf6.M0(z8 ? 2131749398 : 2131749396, null), mz7.l(j2), null, null);
                    } else {
                        r14 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        mqeVar.g(rf6.M0(2131749397, r14), mz7.m(c2.i), r14, r14);
                    }
                    if (i6 > 0) {
                        mqeVar.g(rf6.M0(2131749400, r14), rf6.Q(i6), r14, r14);
                    }
                    if (c2.k) {
                        mqeVar.g(rf6.M0(2131749402, r14), mz7.l(c2.h), r14, r14);
                    }
                    if (str2 != null) {
                        final byte b8 = 0;
                        mqeVar.k(rf6.M0(c2.m, r14), wzf.v0(str2, new Runnable() { // from class: uyf
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b9 = b8;
                                wue wueVar2 = wueVar;
                                ep7[] ep7VarArr2 = ep7VarArr;
                                switch (b9) {
                                    case 0:
                                        new j41(ep7VarArr2[0].H, wueVar2).Q(R.raw.copy, 36, rf6.M0(2131742608, null)).k(false);
                                        break;
                                    default:
                                        new j41(ep7VarArr2[0].H, wueVar2).Q(R.raw.copy, 36, rf6.M0(2131742608, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                dcd dcdVar3 = wallettransaction.peer;
                if (dcdVar3 instanceof icd) {
                    zbd zbdVar = ((icd) dcdVar3).action;
                    h85 e = h85.e(i3);
                    mqeVar.g(rf6.M0(2131742351, null), rf6.M0(zbdVar == zbd.a ? 2131742360 : zbdVar == zbd.c ? 2131742358 : 2131742359, null), null, null);
                    if ((wallettransaction.peer instanceof g85) || (!wallettransaction.pending && e.g(wallettransaction))) {
                        context2 = context;
                        fzf fzfVar = new fzf(context2, e);
                        fzfVar.setGravity(16);
                        fzfVar.setIncludeFontPadding(false);
                        fzfVar.setTextSize(1, 14.0f);
                        bwe.X(fzfVar, ave.A6, wueVar);
                        mqeVar.d(fzfVar, rf6.M0(2131742348, null));
                        dcdVar = wallettransaction.peer;
                        z3 = dcdVar instanceof lcd;
                        if (!z3 || (dcdVar instanceof fcd) || (dcdVar instanceof ecd)) {
                            final byte b9 = 1;
                            final byte b10 = 0;
                            mqeVar.k(rf6.M0(2131742610, null), wzf.v0(dcdVar.address, new Runnable() { // from class: uyf
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b92 = b9;
                                    wue wueVar2 = wueVar;
                                    ep7[] ep7VarArr2 = ep7VarArr;
                                    switch (b92) {
                                        case 0:
                                            new j41(ep7VarArr2[0].H, wueVar2).Q(R.raw.copy, 36, rf6.M0(2131742608, null)).k(false);
                                            break;
                                        default:
                                            new j41(ep7VarArr2[0].H, wueVar2).Q(R.raw.copy, 36, rf6.M0(2131742608, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(tjfVar != null && !(!z3 && gg7.w1(i3).b2(Long.valueOf(dcdVar.user_id)) != null && !iif.C(dcdVar.user_id)) && TextUtils.isEmpty(dcdVar.domain) && !TextUtils.isEmpty(dcdVar.address)) ? rf6.M0(2131742407, null) : null, new Runnable() { // from class: syf
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b10;
                                    final dcd dcdVar32 = dcdVar;
                                    ep7[] ep7VarArr2 = ep7VarArr;
                                    final byte b72 = 0;
                                    switch (b62) {
                                        case 0:
                                            final byte b82 = 1;
                                            ep7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: gyf
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b82;
                                                    dcd dcdVar4 = dcdVar32;
                                                    switch (b92) {
                                                        case 0:
                                                            e T = LaunchActivity.T();
                                                            if (T != null) {
                                                                e3g e3gVar = new e3g(dcdVar4.address);
                                                                e3gVar.I0(dcdVar4.domain);
                                                                T.presentFragment(e3gVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(new e3g(dcdVar4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            ep7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            ep7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: gyf
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b72;
                                                    dcd dcdVar4 = dcdVar32;
                                                    switch (b92) {
                                                        case 0:
                                                            e T = LaunchActivity.T();
                                                            if (T != null) {
                                                                e3g e3gVar = new e3g(dcdVar4.address);
                                                                e3gVar.I0(dcdVar4.domain);
                                                                T.presentFragment(e3gVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(new e3g(dcdVar4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            ep7VarArr2[0].dismiss();
                                            break;
                                    }
                                }
                            });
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
                            bwe.X(textViewArr[0], !z2 ? ave.t6 : ave.A6, wueVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(wzf.w0(i3, j, wueVar));
                            r11 = 0;
                            mqeVar.d(textViewArr[0], rf6.M0(2131742526, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            fn2 fn2Var = new fn2(R.drawable.wallet_gram_small, 2);
                            fn2Var.d = false;
                            fn2Var.c(pm.M(16.0f));
                            float M = pm.M(1.0f);
                            fn2Var.r = 0.0f;
                            fn2Var.s = M;
                            spannableStringBuilder3.setSpan(fn2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) rf6.M0(2131742523, null));
                            mqeVar.f(rf6.M0(2131742526, null), spannableStringBuilder3, "?", new bb7((Object) context2, (Object) wueVar, i3, abs2, (byte) 22), null);
                            r11 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            bwe.X(textViewArr[0], !z2 ? ave.t6 : ave.A6, wueVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(wzf.w0(i3, j, wueVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(rf6.M0(2131748415, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new je6(pm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r11 = 0;
                            mqeVar.d(textViewArr[0], rf6.M0(2131742526, null));
                        }
                        if (wallettransaction.date == 0) {
                            mqeVar.g(rf6.M0(2131742550, r11), rf6.Q(wallettransaction.date), r11, r11);
                            break;
                        }
                    }
                }
                context2 = context;
                dcdVar = wallettransaction.peer;
                z3 = dcdVar instanceof lcd;
                if (!z3) {
                }
                final byte b92 = 1;
                final byte b102 = 0;
                mqeVar.k(rf6.M0(2131742610, null), wzf.v0(dcdVar.address, new Runnable() { // from class: uyf
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b922 = b92;
                        wue wueVar2 = wueVar;
                        ep7[] ep7VarArr2 = ep7VarArr;
                        switch (b922) {
                            case 0:
                                new j41(ep7VarArr2[0].H, wueVar2).Q(R.raw.copy, 36, rf6.M0(2131742608, null)).k(false);
                                break;
                            default:
                                new j41(ep7VarArr2[0].H, wueVar2).Q(R.raw.copy, 36, rf6.M0(2131742608, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(tjfVar != null && !(!z3 && gg7.w1(i3).b2(Long.valueOf(dcdVar.user_id)) != null && !iif.C(dcdVar.user_id)) && TextUtils.isEmpty(dcdVar.domain) && !TextUtils.isEmpty(dcdVar.address)) ? rf6.M0(2131742407, null) : null, new Runnable() { // from class: syf
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b62 = b102;
                        final dcd dcdVar32 = dcdVar;
                        ep7[] ep7VarArr2 = ep7VarArr;
                        final byte b72 = 0;
                        switch (b62) {
                            case 0:
                                final byte b82 = 1;
                                ep7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: gyf
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b82;
                                        dcd dcdVar4 = dcdVar32;
                                        switch (b922) {
                                            case 0:
                                                e T = LaunchActivity.T();
                                                if (T != null) {
                                                    e3g e3gVar = new e3g(dcdVar4.address);
                                                    e3gVar.I0(dcdVar4.domain);
                                                    T.presentFragment(e3gVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    T2.presentFragment(new e3g(dcdVar4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                ep7VarArr2[0].dismiss();
                                break;
                            default:
                                ep7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: gyf
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b72;
                                        dcd dcdVar4 = dcdVar32;
                                        switch (b922) {
                                            case 0:
                                                e T = LaunchActivity.T();
                                                if (T != null) {
                                                    e3g e3gVar = new e3g(dcdVar4.address);
                                                    e3gVar.I0(dcdVar4.domain);
                                                    T.presentFragment(e3gVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    T2.presentFragment(new e3g(dcdVar4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                ep7VarArr2[0].dismiss();
                                break;
                        }
                    }
                });
                if (abs2 > 0) {
                }
                if (wallettransaction.date == 0) {
                }
                break;
        }
    }
}
