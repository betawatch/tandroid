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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class js5 implements cxc {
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

    public /* synthetic */ js5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0575, code lost:
    
        if (r1.preview == false) goto L239;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04ee  */
    /* JADX WARN: Type inference failed for: r11v10, types: [sbd] */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v21, types: [java.lang.String, k2c[], z71[]] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [l2c] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.String, k2c[], z71[]] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r16v4, types: [l2c] */
    /* JADX WARN: Type inference failed for: r3v35, types: [rbd] */
    @Override // cxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        az7 az7Var;
        f11 f11Var;
        az7 az7Var2;
        f11 f11Var2;
        int i2;
        char c;
        az7 az7Var3;
        f11 f11Var3;
        int i3;
        sbd sbdVar;
        l2c l2cVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r11;
        c98 c2;
        ?? r14;
        az7 az7Var4;
        f11 f11Var4;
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
                sm6 sm6Var = (sm6) obj7;
                me meVar = (me) viewGroup;
                me meVar2 = (me) obj5;
                me meVar3 = (me) obj4;
                ks5 ks5Var = (ks5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((d81) view).i(eib.h1(false, uo6.a0(null, null, 2131744609, uo6.E(intValue, ',')), (nr2[]) obj8), true, true);
                sm6Var.g = jArr[0];
                ((nm6) obj6).set(sm6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = ls5.b(i4, intValue2, 0);
                int b3 = ls5.b(i4, num.intValue(), 1);
                int b4 = ls5.b(i4, num.intValue(), 2);
                ((kp) meVar.b).c(b2 >= 60 ? uo6.a0(null, null, 2131744833, Integer.valueOf(b2 / 60)) : uo6.a0(null, null, 2131744831, Integer.valueOf(b2)), true, true);
                ((kp) meVar2.b).c(uo6.E(b3, ','), true, true);
                ((kp) meVar3.b).c(uo6.E(b4, ','), true, true);
                ks5Var.f(ls5.b(i4, num.intValue(), 3), ls5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                acd acdVar = (acd) view;
                TextView textView = (TextView) obj8;
                final az7[] az7VarArr = (az7[]) obj7;
                final z6c z6cVar = (z6c) obj6;
                l2c l2cVar2 = (l2c) viewGroup;
                xwc xwcVar = (xwc) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                final byte b5 = 1;
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof o4d) && ((o4d) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                acdVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(uo6.M0(2131742370, null));
                    if (z6 && (az7Var4 = az7VarArr[0]) != null && (f11Var4 = az7Var4.n1) != null) {
                        f11Var4.setTitle(uo6.M0(2131742384, null));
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
                    if (z6 && (az7Var = az7VarArr[0]) != null && (f11Var = az7Var.n1) != null) {
                        f11Var.setTitle(c.r("Grams", c.w(c.u(abs, false), 0.75f), 2131749149));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        f8c.X(acdVar, z5 ? d7c.t6 : d7c.xi, z6cVar);
                        i = i5;
                        SpannableStringBuilder w = c.w(c.u(abs, false), 0.75f);
                        w.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            w.setSpan(new ForegroundColorSpan(d7c.u0(z4 ? d7c.dk : d7c.A6, z6cVar)), 0, w.length(), 33);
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
                        acdVar.setText(spannableStringBuilder);
                        CharSequence s = c.F(i).s(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? uo6.M0(2131742565, null) : quc.a(textView, uo6.M0(2131742436, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(d7c.u0(wallettransaction.failed ? d7c.j7 : d7c.h6, z6cVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(uo6.V(null, null, 2131742347, s, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(s);
                        }
                        if (z6 && (az7Var3 = az7VarArr[c]) != null && (f11Var3 = az7Var3.n1) != null) {
                            f11Var3.setTitle(c.r("Grams", w, 2131749149));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (az7Var2 = az7VarArr[0]) != null && (f11Var2 = az7Var2.n1) != null) {
                            f11Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? uo6.M0(2131742619, null) : wallettransaction.nft.name);
                        }
                    }
                }
                l2cVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                byte b6 = 10;
                byte b7 = 11;
                byte b8 = 9;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    TLRPC.User b22 = cq7.w1(i).b2(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (b22 != null && !lvc.C(b22.id)) {
                        l2cVar2.n(z ? uo6.M0(2131742437, null) : uo6.M0(2131742462, null), i, wallettransactionpeeruser.user_id, new l1d(xwcVar, az7VarArr, wallettransactionpeeruser, b8), uo6.M0(2131742444, null), xwcVar != null ? null : new l9d(az7VarArr, b22, b7));
                    }
                    l2c l2cVar3 = l2cVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        l2cVar3.j(uo6.M0(2131742572, null), wallettransactionpeeruser.domain, new l1d(az7VarArr, b22, wallettransactionpeeruser, b6));
                    }
                    i3 = i;
                    l2cVar = l2cVar3;
                } else {
                    l2c l2cVar4 = l2cVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (cq7.w1(i).O0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            l2cVar4.o(z ? uo6.M0(2131742437, null) : uo6.M0(2131742462, null), i, -walletTransactionPeer2.channel_id, new l1d(xwcVar, az7VarArr, walletTransactionPeer2, b7));
                        }
                        i3 = i;
                        l2cVar = l2cVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            l2cVar = l2cVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                l2cVar4.j(uo6.M0(2131742572, null), walletTransactionPeer2.domain, new Runnable() { // from class: rbd
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b9 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        az7[] az7VarArr2 = az7VarArr;
                                        final byte b10 = 0;
                                        switch (b9) {
                                            case 0:
                                                final byte b11 = 1;
                                                az7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fbd
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b12 = b11;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b12) {
                                                            case 0:
                                                                e T = LaunchActivity.T();
                                                                if (T != null) {
                                                                    kgd kgdVar = new kgd(walletTransactionPeer4.address);
                                                                    kgdVar.I0(walletTransactionPeer4.domain);
                                                                    T.presentFragment(kgdVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(new kgd(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                az7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                az7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fbd
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b12 = b10;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b12) {
                                                            case 0:
                                                                e T = LaunchActivity.T();
                                                                if (T != null) {
                                                                    kgd kgdVar = new kgd(walletTransactionPeer4.address);
                                                                    kgdVar.I0(walletTransactionPeer4.domain);
                                                                    T.presentFragment(kgdVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(new kgd(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                az7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                l2cVar = l2cVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        l2cVar = l2cVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            l2cVar = l2cVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    l2cVar4.j(z ? uo6.M0(2131742437, null) : uo6.M0(2131742462, null), wallettransactionpeeraddress.domain, new wd((byte) 10));
                                    l2cVar = l2cVar4;
                                } else {
                                    String M0 = z ? uo6.M0(2131742437, null) : uo6.M0(2131742462, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b9 = 0;
                                    Runnable runnable = new Runnable() { // from class: sbd
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b9;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            az7[] az7VarArr2 = az7VarArr;
                                            final byte b11 = 0;
                                            switch (b10) {
                                                case 0:
                                                    final byte b12 = 1;
                                                    az7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ebd
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b13 = b12;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b13) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        kgd kgdVar = new kgd(wallettransactionpeeraddress3.address);
                                                                        kgdVar.I0(wallettransactionpeeraddress3.domain);
                                                                        T.presentFragment(kgdVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        kgd kgdVar2 = new kgd(wallettransactionpeeraddress3.address);
                                                                        kgdVar2.I0(wallettransactionpeeraddress3.domain);
                                                                        T2.presentFragment(kgdVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    az7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    az7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ebd
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b13 = b11;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b13) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        kgd kgdVar = new kgd(wallettransactionpeeraddress3.address);
                                                                        kgdVar.I0(wallettransactionpeeraddress3.domain);
                                                                        T.presentFragment(kgdVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        kgd kgdVar2 = new kgd(wallettransactionpeeraddress3.address);
                                                                        kgdVar2.I0(wallettransactionpeeraddress3.domain);
                                                                        T2.presentFragment(kgdVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    az7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = uo6.M0(2131742444, null);
                                    if (xwcVar != null) {
                                        sbdVar = null;
                                    } else {
                                        final byte b10 = 1;
                                        sbdVar = new Runnable() { // from class: sbd
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b102 = b10;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                az7[] az7VarArr2 = az7VarArr;
                                                final byte b11 = 0;
                                                switch (b102) {
                                                    case 0:
                                                        final byte b12 = 1;
                                                        az7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ebd
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b13 = b12;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b13) {
                                                                    case 0:
                                                                        e T = LaunchActivity.T();
                                                                        if (T != null) {
                                                                            kgd kgdVar = new kgd(wallettransactionpeeraddress3.address);
                                                                            kgdVar.I0(wallettransactionpeeraddress3.domain);
                                                                            T.presentFragment(kgdVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e T2 = LaunchActivity.T();
                                                                        if (T2 != null) {
                                                                            kgd kgdVar2 = new kgd(wallettransactionpeeraddress3.address);
                                                                            kgdVar2.I0(wallettransactionpeeraddress3.domain);
                                                                            T2.presentFragment(kgdVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        az7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        az7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ebd
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b13 = b11;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b13) {
                                                                    case 0:
                                                                        e T = LaunchActivity.T();
                                                                        if (T != null) {
                                                                            kgd kgdVar = new kgd(wallettransactionpeeraddress3.address);
                                                                            kgdVar.I0(wallettransactionpeeraddress3.domain);
                                                                            T.presentFragment(kgdVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e T2 = LaunchActivity.T();
                                                                        if (T2 != null) {
                                                                            kgd kgdVar2 = new kgd(wallettransactionpeeraddress3.address);
                                                                            kgdVar2.I0(wallettransactionpeeraddress3.domain);
                                                                            T2.presentFragment(kgdVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        az7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    l2cVar4.i(M0, str, runnable, M02, sbdVar);
                                    l2cVar = l2cVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = c98.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    l2cVar.g(uo6.M0(2131742493, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r14 = 0;
                        l2cVar.g(uo6.M0(z8 ? 2131749398 : 2131749396, null), b98.l(j2), null, null);
                    } else {
                        r14 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        l2cVar.g(uo6.M0(2131749397, r14), b98.m(c2.i), r14, r14);
                    }
                    if (i6 > 0) {
                        l2cVar.g(uo6.M0(2131749400, r14), uo6.Q(i6), r14, r14);
                    }
                    if (c2.k) {
                        l2cVar.g(uo6.M0(2131749402, r14), b98.l(c2.h), r14, r14);
                    }
                    if (str2 != null) {
                        final byte b11 = 0;
                        l2cVar.k(uo6.M0(c2.m, r14), ycd.w0(str2, new Runnable() { // from class: tbd
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b12 = b11;
                                z6c z6cVar2 = z6cVar;
                                az7[] az7VarArr2 = az7VarArr;
                                switch (b12) {
                                    case 0:
                                        new b61(az7VarArr2[0].H, z6cVar2).Q(R.raw.copy, 36, uo6.M0(2131742645, null)).k(false);
                                        break;
                                    default:
                                        new b61(az7VarArr2[0].H, z6cVar2).Q(R.raw.copy, 36, uo6.M0(2131742645, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    hf5 e = hf5.e(i3);
                    l2cVar.g(uo6.M0(2131742388, null), uo6.M0(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? 2131742397 : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? 2131742395 : 2131742396, null), null, null);
                    if ((wallettransaction.peer instanceof gf5) || (!wallettransaction.pending && e.g(wallettransaction))) {
                        context2 = context;
                        fcd fcdVar = new fcd(context2, e);
                        fcdVar.setGravity(16);
                        fcdVar.setIncludeFontPadding(false);
                        fcdVar.setTextSize(1, 14.0f);
                        f8c.X(fcdVar, d7c.A6, z6cVar);
                        l2cVar.d(fcdVar, uo6.M0(2131742385, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b12 = 1;
                            final byte b13 = 0;
                            l2cVar.k(uo6.M0(2131742647, null), ycd.w0(walletTransactionPeer.address, new Runnable() { // from class: tbd
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b122 = b12;
                                    z6c z6cVar2 = z6cVar;
                                    az7[] az7VarArr2 = az7VarArr;
                                    switch (b122) {
                                        case 0:
                                            new b61(az7VarArr2[0].H, z6cVar2).Q(R.raw.copy, 36, uo6.M0(2131742645, null)).k(false);
                                            break;
                                        default:
                                            new b61(az7VarArr2[0].H, z6cVar2).Q(R.raw.copy, 36, uo6.M0(2131742645, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(xwcVar != null && !(!z3 && cq7.w1(i3).b2(Long.valueOf(walletTransactionPeer.user_id)) != null && !lvc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? uo6.M0(2131742444, null) : null, new Runnable() { // from class: rbd
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b92 = b13;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    az7[] az7VarArr2 = az7VarArr;
                                    final byte b102 = 0;
                                    switch (b92) {
                                        case 0:
                                            final byte b112 = 1;
                                            az7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fbd
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b122 = b112;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b122) {
                                                        case 0:
                                                            e T = LaunchActivity.T();
                                                            if (T != null) {
                                                                kgd kgdVar = new kgd(walletTransactionPeer4.address);
                                                                kgdVar.I0(walletTransactionPeer4.domain);
                                                                T.presentFragment(kgdVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(new kgd(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            az7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            az7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fbd
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b122 = b102;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b122) {
                                                        case 0:
                                                            e T = LaunchActivity.T();
                                                            if (T != null) {
                                                                kgd kgdVar = new kgd(walletTransactionPeer4.address);
                                                                kgdVar.I0(walletTransactionPeer4.domain);
                                                                T.presentFragment(kgdVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(new kgd(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            az7VarArr2[0].dismiss();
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
                            f8c.X(textViewArr[0], !z2 ? d7c.t6 : d7c.A6, z6cVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(ycd.x0(i3, j, z6cVar));
                            r11 = 0;
                            l2cVar.d(textViewArr[0], uo6.M0(2131742563, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            nr2 nr2Var = new nr2(R.drawable.wallet_gram_small, 2);
                            nr2Var.d = false;
                            nr2Var.c(cn.M(16.0f));
                            float M = cn.M(1.0f);
                            nr2Var.r = 0.0f;
                            nr2Var.s = M;
                            spannableStringBuilder3.setSpan(nr2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) uo6.M0(2131742560, null));
                            l2cVar.f(uo6.M0(2131742563, null), spannableStringBuilder3, "?", new vk7((Object) context2, (Object) z6cVar, i3, abs2, (byte) 22), null);
                            r11 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            f8c.X(textViewArr[0], !z2 ? d7c.t6 : d7c.A6, z6cVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(ycd.x0(i3, j, z6cVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(uo6.M0(2131748418, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new do6(cn.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r11 = 0;
                            l2cVar.d(textViewArr[0], uo6.M0(2131742563, null));
                        }
                        if (wallettransaction.date == 0) {
                            l2cVar.g(uo6.M0(2131742587, r11), uo6.Q(wallettransaction.date), r11, r11);
                            break;
                        }
                    }
                }
                context2 = context;
                walletTransactionPeer = wallettransaction.peer;
                z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                if (!z3) {
                }
                final byte b122 = 1;
                final byte b132 = 0;
                l2cVar.k(uo6.M0(2131742647, null), ycd.w0(walletTransactionPeer.address, new Runnable() { // from class: tbd
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b1222 = b122;
                        z6c z6cVar2 = z6cVar;
                        az7[] az7VarArr2 = az7VarArr;
                        switch (b1222) {
                            case 0:
                                new b61(az7VarArr2[0].H, z6cVar2).Q(R.raw.copy, 36, uo6.M0(2131742645, null)).k(false);
                                break;
                            default:
                                new b61(az7VarArr2[0].H, z6cVar2).Q(R.raw.copy, 36, uo6.M0(2131742645, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(xwcVar != null && !(!z3 && cq7.w1(i3).b2(Long.valueOf(walletTransactionPeer.user_id)) != null && !lvc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? uo6.M0(2131742444, null) : null, new Runnable() { // from class: rbd
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b92 = b132;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        az7[] az7VarArr2 = az7VarArr;
                        final byte b102 = 0;
                        switch (b92) {
                            case 0:
                                final byte b112 = 1;
                                az7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fbd
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1222 = b112;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1222) {
                                            case 0:
                                                e T = LaunchActivity.T();
                                                if (T != null) {
                                                    kgd kgdVar = new kgd(walletTransactionPeer4.address);
                                                    kgdVar.I0(walletTransactionPeer4.domain);
                                                    T.presentFragment(kgdVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    T2.presentFragment(new kgd(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                az7VarArr2[0].dismiss();
                                break;
                            default:
                                az7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fbd
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1222 = b102;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1222) {
                                            case 0:
                                                e T = LaunchActivity.T();
                                                if (T != null) {
                                                    kgd kgdVar = new kgd(walletTransactionPeer4.address);
                                                    kgdVar.I0(walletTransactionPeer4.domain);
                                                    T.presentFragment(kgdVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    T2.presentFragment(new kgd(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                az7VarArr2[0].dismiss();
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
