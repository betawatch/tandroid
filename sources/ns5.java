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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ns5 implements kyc {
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

    public /* synthetic */ ns5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0579, code lost:
    
        if (r1.preview == false) goto L239;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04f2  */
    /* JADX WARN: Type inference failed for: r10v4, types: [bdd] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14, types: [r3c] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14, types: [b81[], java.lang.String, q3c[]] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v7, types: [b81[], java.lang.String, q3c[]] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r16v4, types: [r3c] */
    /* JADX WARN: Type inference failed for: r3v31, types: [add] */
    @Override // kyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        oz7 oz7Var;
        g11 g11Var;
        oz7 oz7Var2;
        g11 g11Var2;
        int i2;
        char c;
        oz7 oz7Var3;
        g11 g11Var3;
        int i3;
        bdd bddVar;
        r3c r3cVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r14;
        aa8 c2;
        ?? r142;
        oz7 oz7Var4;
        g11 g11Var4;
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
                vm6 vm6Var = (vm6) obj7;
                me meVar = (me) viewGroup;
                me meVar2 = (me) obj5;
                me meVar3 = (me) obj4;
                os5 os5Var = (os5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((f81) view).i(djb.h1(false, xo6.a0(null, null, 2131744606, xo6.E(intValue, ',')), (pr2[]) obj8), true, true);
                vm6Var.g = jArr[0];
                ((qm6) obj6).set(vm6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = ps5.b(i4, intValue2, 0);
                int b3 = ps5.b(i4, num.intValue(), 1);
                int b4 = ps5.b(i4, num.intValue(), 2);
                ((kp) meVar.b).c(b2 >= 60 ? xo6.a0(null, null, 2131744830, Integer.valueOf(b2 / 60)) : xo6.a0(null, null, 2131744828, Integer.valueOf(b2)), true, true);
                ((kp) meVar2.b).c(xo6.E(b3, ','), true, true);
                ((kp) meVar3.b).c(xo6.E(b4, ','), true, true);
                os5Var.f(ps5.b(i4, num.intValue(), 3), ps5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                ldd lddVar = (ldd) view;
                TextView textView = (TextView) obj8;
                final oz7[] oz7VarArr = (oz7[]) obj7;
                final h8c h8cVar = (h8c) obj6;
                r3c r3cVar2 = (r3c) viewGroup;
                fyc fycVar = (fyc) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                final byte b5 = 1;
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof z5d) && ((z5d) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                lddVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(xo6.M0(2131742367, null));
                    if (z6 && (oz7Var4 = oz7VarArr[0]) != null && (g11Var4 = oz7Var4.n1) != null) {
                        g11Var4.setTitle(xo6.M0(2131742381, null));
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
                    if (z6 && (oz7Var = oz7VarArr[0]) != null && (g11Var = oz7Var.n1) != null) {
                        g11Var.setTitle(c.r("Grams", c.w(c.u(abs, false), 0.75f), 2131749146));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        n9c.X(lddVar, z5 ? l8c.t6 : l8c.xi, h8cVar);
                        i = i5;
                        SpannableStringBuilder w = c.w(c.u(abs, false), 0.75f);
                        w.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            w.setSpan(new ForegroundColorSpan(l8c.u0(z4 ? l8c.dk : l8c.A6, h8cVar)), 0, w.length(), 33);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) c.r("Grams", w, 2131749146));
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
                        lddVar.setText(spannableStringBuilder);
                        CharSequence s = c.F(i).s(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? xo6.M0(2131742562, null) : zvc.a(textView, xo6.M0(2131742433, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(l8c.u0(wallettransaction.failed ? l8c.j7 : l8c.h6, h8cVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(xo6.V(null, null, 2131742344, s, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(s);
                        }
                        if (z6 && (oz7Var3 = oz7VarArr[c]) != null && (g11Var3 = oz7Var3.n1) != null) {
                            g11Var3.setTitle(c.r("Grams", w, 2131749146));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (oz7Var2 = oz7VarArr[0]) != null && (g11Var2 = oz7Var2.n1) != null) {
                            g11Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? xo6.M0(2131742616, null) : wallettransaction.nft.name);
                        }
                    }
                }
                r3cVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(wallettransactionpeeruser.user_id));
                    byte b6 = 13;
                    if (a2 != null && !uwc.C(a2.id)) {
                        r3cVar2.n(z ? xo6.M0(2131742434, null) : xo6.M0(2131742459, null), i, wallettransactionpeeruser.user_id, new d0d(fycVar, oz7VarArr, wallettransactionpeeruser, (byte) 12), xo6.M0(2131742441, null), fycVar != null ? null : new a9d(oz7VarArr, a2, b6));
                    }
                    r3c r3cVar3 = r3cVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        r3cVar3.j(xo6.M0(2131742569, null), wallettransactionpeeruser.domain, new d0d(oz7VarArr, a2, wallettransactionpeeruser, b6));
                    }
                    i3 = i;
                    r3cVar = r3cVar3;
                } else {
                    r3c r3cVar4 = r3cVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (pq7.v1(i).N0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            r3cVar4.o(z ? xo6.M0(2131742434, null) : xo6.M0(2131742459, null), i, -walletTransactionPeer2.channel_id, new d0d(fycVar, oz7VarArr, walletTransactionPeer2, (byte) 14));
                        }
                        i3 = i;
                        r3cVar = r3cVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            r3cVar = r3cVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                r3cVar4.j(xo6.M0(2131742569, null), walletTransactionPeer2.domain, new Runnable() { // from class: add
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        oz7[] oz7VarArr2 = oz7VarArr;
                                        final byte b8 = 0;
                                        switch (b7) {
                                            case 0:
                                                final byte b9 = 1;
                                                oz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: edd
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b10 = b9;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b10) {
                                                            case 0:
                                                                e T = LaunchActivity.T();
                                                                if (T != null) {
                                                                    thd thdVar = new thd(walletTransactionPeer4.address);
                                                                    thdVar.I0(walletTransactionPeer4.domain);
                                                                    T.presentFragment(thdVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(new thd(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                oz7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                oz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: edd
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b10 = b8;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b10) {
                                                            case 0:
                                                                e T = LaunchActivity.T();
                                                                if (T != null) {
                                                                    thd thdVar = new thd(walletTransactionPeer4.address);
                                                                    thdVar.I0(walletTransactionPeer4.domain);
                                                                    T.presentFragment(thdVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(new thd(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                oz7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                r3cVar = r3cVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        r3cVar = r3cVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            r3cVar = r3cVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    r3cVar4.j(z ? xo6.M0(2131742434, null) : xo6.M0(2131742459, null), wallettransactionpeeraddress.domain, new wd((byte) 10));
                                    r3cVar = r3cVar4;
                                } else {
                                    String M0 = z ? xo6.M0(2131742434, null) : xo6.M0(2131742459, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b7 = 0;
                                    Runnable runnable = new Runnable() { // from class: bdd
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            oz7[] oz7VarArr2 = oz7VarArr;
                                            final byte b9 = 0;
                                            switch (b8) {
                                                case 0:
                                                    oz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ocd
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b10 = b9;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b10) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        thd thdVar = new thd(wallettransactionpeeraddress3.address);
                                                                        thdVar.I0(wallettransactionpeeraddress3.domain);
                                                                        T.presentFragment(thdVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        thd thdVar2 = new thd(wallettransactionpeeraddress3.address);
                                                                        thdVar2.I0(wallettransactionpeeraddress3.domain);
                                                                        T2.presentFragment(thdVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    oz7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    final byte b10 = 1;
                                                    oz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ocd
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b102 = b10;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b102) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        thd thdVar = new thd(wallettransactionpeeraddress3.address);
                                                                        thdVar.I0(wallettransactionpeeraddress3.domain);
                                                                        T.presentFragment(thdVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        thd thdVar2 = new thd(wallettransactionpeeraddress3.address);
                                                                        thdVar2.I0(wallettransactionpeeraddress3.domain);
                                                                        T2.presentFragment(thdVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    oz7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = xo6.M0(2131742441, null);
                                    if (fycVar != null) {
                                        bddVar = null;
                                    } else {
                                        final byte b8 = 1;
                                        bddVar = new Runnable() { // from class: bdd
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b82 = b8;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                oz7[] oz7VarArr2 = oz7VarArr;
                                                final byte b9 = 0;
                                                switch (b82) {
                                                    case 0:
                                                        oz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ocd
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b102 = b9;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b102) {
                                                                    case 0:
                                                                        e T = LaunchActivity.T();
                                                                        if (T != null) {
                                                                            thd thdVar = new thd(wallettransactionpeeraddress3.address);
                                                                            thdVar.I0(wallettransactionpeeraddress3.domain);
                                                                            T.presentFragment(thdVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e T2 = LaunchActivity.T();
                                                                        if (T2 != null) {
                                                                            thd thdVar2 = new thd(wallettransactionpeeraddress3.address);
                                                                            thdVar2.I0(wallettransactionpeeraddress3.domain);
                                                                            T2.presentFragment(thdVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        oz7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        final byte b10 = 1;
                                                        oz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ocd
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b102 = b10;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b102) {
                                                                    case 0:
                                                                        e T = LaunchActivity.T();
                                                                        if (T != null) {
                                                                            thd thdVar = new thd(wallettransactionpeeraddress3.address);
                                                                            thdVar.I0(wallettransactionpeeraddress3.domain);
                                                                            T.presentFragment(thdVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e T2 = LaunchActivity.T();
                                                                        if (T2 != null) {
                                                                            thd thdVar2 = new thd(wallettransactionpeeraddress3.address);
                                                                            thdVar2.I0(wallettransactionpeeraddress3.domain);
                                                                            T2.presentFragment(thdVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        oz7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    r3cVar4.i(M0, str, runnable, M02, bddVar);
                                    r3cVar = r3cVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = aa8.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    r3cVar.g(xo6.M0(2131742490, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r142 = 0;
                        r3cVar.g(xo6.M0(z8 ? 2131749395 : 2131749393, null), z98.l(j2), null, null);
                    } else {
                        r142 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        r3cVar.g(xo6.M0(2131749394, r142), z98.m(c2.i), r142, r142);
                    }
                    if (i6 > 0) {
                        r3cVar.g(xo6.M0(2131749397, r142), xo6.Q(i6), r142, r142);
                    }
                    if (c2.k) {
                        r3cVar.g(xo6.M0(2131749399, r142), z98.l(c2.h), r142, r142);
                    }
                    if (str2 != null) {
                        final byte b9 = 0;
                        r3cVar.k(xo6.M0(c2.m, r142), ied.w0(str2, new Runnable() { // from class: cdd
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b10 = b9;
                                h8c h8cVar2 = h8cVar;
                                oz7[] oz7VarArr2 = oz7VarArr;
                                switch (b10) {
                                    case 0:
                                        new d61(oz7VarArr2[0].H, h8cVar2).Q(R.raw.copy, 36, xo6.M0(2131742642, null)).k(false);
                                        break;
                                    default:
                                        new d61(oz7VarArr2[0].H, h8cVar2).Q(R.raw.copy, 36, xo6.M0(2131742642, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    lf5 e = lf5.e(i3);
                    r3cVar.g(xo6.M0(2131742385, null), xo6.M0(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? 2131742394 : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? 2131742392 : 2131742393, null), null, null);
                    if ((wallettransaction.peer instanceof kf5) || (!wallettransaction.pending && e.g(wallettransaction))) {
                        context2 = context;
                        qdd qddVar = new qdd(context2, e);
                        qddVar.setGravity(16);
                        qddVar.setIncludeFontPadding(false);
                        qddVar.setTextSize(1, 14.0f);
                        n9c.X(qddVar, l8c.A6, h8cVar);
                        r3cVar.d(qddVar, xo6.M0(2131742382, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b10 = 1;
                            final byte b11 = 0;
                            r3cVar.k(xo6.M0(2131742644, null), ied.w0(walletTransactionPeer.address, new Runnable() { // from class: cdd
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b102 = b10;
                                    h8c h8cVar2 = h8cVar;
                                    oz7[] oz7VarArr2 = oz7VarArr;
                                    switch (b102) {
                                        case 0:
                                            new d61(oz7VarArr2[0].H, h8cVar2).Q(R.raw.copy, 36, xo6.M0(2131742642, null)).k(false);
                                            break;
                                        default:
                                            new d61(oz7VarArr2[0].H, h8cVar2).Q(R.raw.copy, 36, xo6.M0(2131742642, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(fycVar != null && !(!z3 && pq7.v1(i3).a2(Long.valueOf(walletTransactionPeer.user_id)) != null && !uwc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? xo6.M0(2131742441, null) : null, new Runnable() { // from class: add
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b72 = b11;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    oz7[] oz7VarArr2 = oz7VarArr;
                                    final byte b82 = 0;
                                    switch (b72) {
                                        case 0:
                                            final byte b92 = 1;
                                            oz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: edd
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b102 = b92;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b102) {
                                                        case 0:
                                                            e T = LaunchActivity.T();
                                                            if (T != null) {
                                                                thd thdVar = new thd(walletTransactionPeer4.address);
                                                                thdVar.I0(walletTransactionPeer4.domain);
                                                                T.presentFragment(thdVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(new thd(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            oz7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            oz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: edd
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b102 = b82;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b102) {
                                                        case 0:
                                                            e T = LaunchActivity.T();
                                                            if (T != null) {
                                                                thd thdVar = new thd(walletTransactionPeer4.address);
                                                                thdVar.I0(walletTransactionPeer4.domain);
                                                                T.presentFragment(thdVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(new thd(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            oz7VarArr2[0].dismiss();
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
                            n9c.X(textViewArr[0], !z2 ? l8c.t6 : l8c.A6, h8cVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(ied.x0(i3, j, h8cVar));
                            r14 = 0;
                            r3cVar.d(textViewArr[0], xo6.M0(2131742560, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            pr2 pr2Var = new pr2(R.drawable.wallet_gram_small, 2);
                            pr2Var.d = false;
                            pr2Var.c(cn.M(16.0f));
                            float M = cn.M(1.0f);
                            pr2Var.r = 0.0f;
                            pr2Var.s = M;
                            spannableStringBuilder3.setSpan(pr2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) xo6.M0(2131742557, null));
                            r3cVar.f(xo6.M0(2131742560, null), spannableStringBuilder3, "?", new ll7((Object) context2, (Object) h8cVar, i3, abs2, (byte) 22), null);
                            r14 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            n9c.X(textViewArr[0], !z2 ? l8c.t6 : l8c.A6, h8cVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(ied.x0(i3, j, h8cVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(xo6.M0(2131748415, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new go6(cn.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r14 = 0;
                            r3cVar.d(textViewArr[0], xo6.M0(2131742560, null));
                        }
                        if (wallettransaction.date == 0) {
                            r3cVar.g(xo6.M0(2131742584, r14), xo6.Q(wallettransaction.date), r14, r14);
                            break;
                        }
                    }
                }
                context2 = context;
                walletTransactionPeer = wallettransaction.peer;
                z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                if (!z3) {
                }
                final byte b102 = 1;
                final byte b112 = 0;
                r3cVar.k(xo6.M0(2131742644, null), ied.w0(walletTransactionPeer.address, new Runnable() { // from class: cdd
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b1022 = b102;
                        h8c h8cVar2 = h8cVar;
                        oz7[] oz7VarArr2 = oz7VarArr;
                        switch (b1022) {
                            case 0:
                                new d61(oz7VarArr2[0].H, h8cVar2).Q(R.raw.copy, 36, xo6.M0(2131742642, null)).k(false);
                                break;
                            default:
                                new d61(oz7VarArr2[0].H, h8cVar2).Q(R.raw.copy, 36, xo6.M0(2131742642, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(fycVar != null && !(!z3 && pq7.v1(i3).a2(Long.valueOf(walletTransactionPeer.user_id)) != null && !uwc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? xo6.M0(2131742441, null) : null, new Runnable() { // from class: add
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b72 = b112;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        oz7[] oz7VarArr2 = oz7VarArr;
                        final byte b82 = 0;
                        switch (b72) {
                            case 0:
                                final byte b92 = 1;
                                oz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: edd
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1022 = b92;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1022) {
                                            case 0:
                                                e T = LaunchActivity.T();
                                                if (T != null) {
                                                    thd thdVar = new thd(walletTransactionPeer4.address);
                                                    thdVar.I0(walletTransactionPeer4.domain);
                                                    T.presentFragment(thdVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    T2.presentFragment(new thd(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                oz7VarArr2[0].dismiss();
                                break;
                            default:
                                oz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: edd
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1022 = b82;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1022) {
                                            case 0:
                                                e T = LaunchActivity.T();
                                                if (T != null) {
                                                    thd thdVar = new thd(walletTransactionPeer4.address);
                                                    thdVar.I0(walletTransactionPeer4.domain);
                                                    T.presentFragment(thdVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    T2.presentFragment(new thd(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                oz7VarArr2[0].dismiss();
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
