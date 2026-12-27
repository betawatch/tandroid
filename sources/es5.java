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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class es5 implements qhe {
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

    public /* synthetic */ es5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
    /* JADX WARN: Type inference failed for: r10v9, types: [jwe] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [wmd] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13, types: [java.lang.String, v71[], vmd[]] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.String, v71[], vmd[]] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r16v4, types: [wmd] */
    /* JADX WARN: Type inference failed for: r3v34, types: [iwe] */
    @Override // qhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        lz7 lz7Var;
        a11 a11Var;
        lz7 lz7Var2;
        a11 a11Var2;
        int i2;
        char c;
        lz7 lz7Var3;
        a11 a11Var3;
        int i3;
        jwe jweVar;
        wmd wmdVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r14;
        v98 c2;
        ?? r142;
        lz7 lz7Var4;
        a11 a11Var4;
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
                om6 om6Var = (om6) obj7;
                me meVar = (me) viewGroup;
                me meVar2 = (me) obj5;
                me meVar3 = (me) obj4;
                fs5 fs5Var = (fs5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((z71) view).i(wib.h1(false, qo6.a0(null, null, 2131744609, qo6.E(intValue, ',')), (hr2[]) obj8), true, true);
                om6Var.g = jArr[0];
                ((jm6) obj6).set(om6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = gs5.b(i4, intValue2, 0);
                int b3 = gs5.b(i4, num.intValue(), 1);
                int b4 = gs5.b(i4, num.intValue(), 2);
                ((ip) meVar.b).c(b2 >= 60 ? qo6.a0(null, null, 2131744833, Integer.valueOf(b2 / 60)) : qo6.a0(null, null, 2131744831, Integer.valueOf(b2)), true, true);
                ((ip) meVar2.b).c(qo6.E(b3, ','), true, true);
                ((ip) meVar3.b).c(qo6.E(b4, ','), true, true);
                fs5Var.f(gs5.b(i4, num.intValue(), 3), gs5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                rwe rweVar = (rwe) view;
                TextView textView = (TextView) obj8;
                final lz7[] lz7VarArr = (lz7[]) obj7;
                final krd krdVar = (krd) obj6;
                wmd wmdVar2 = (wmd) viewGroup;
                lhe lheVar = (lhe) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                final byte b5 = 1;
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof fpe) && ((fpe) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                rweVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(qo6.M0(2131742370, null));
                    if (z6 && (lz7Var4 = lz7VarArr[0]) != null && (a11Var4 = lz7Var4.n1) != null) {
                        a11Var4.setTitle(qo6.M0(2131742384, null));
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
                    if (z6 && (lz7Var = lz7VarArr[0]) != null && (a11Var = lz7Var.n1) != null) {
                        a11Var.setTitle(c.r("Grams", c.w(c.u(abs, false), 0.75f), 2131749149));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        qsd.X(rweVar, z5 ? ord.t6 : ord.xi, krdVar);
                        i = i5;
                        SpannableStringBuilder w = c.w(c.u(abs, false), 0.75f);
                        w.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            w.setSpan(new ForegroundColorSpan(ord.u0(z4 ? ord.dk : ord.A6, krdVar)), 0, w.length(), 33);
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
                        rweVar.setText(spannableStringBuilder);
                        CharSequence s = c.F(i).s(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? qo6.M0(2131742565, null) : efe.a(textView, qo6.M0(2131742436, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(ord.u0(wallettransaction.failed ? ord.j7 : ord.h6, krdVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(qo6.V(null, null, 2131742347, s, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(s);
                        }
                        if (z6 && (lz7Var3 = lz7VarArr[c]) != null && (a11Var3 = lz7Var3.n1) != null) {
                            a11Var3.setTitle(c.r("Grams", w, 2131749149));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (lz7Var2 = lz7VarArr[0]) != null && (a11Var2 = lz7Var2.n1) != null) {
                            a11Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? qo6.M0(2131742619, null) : wallettransaction.nft.name);
                        }
                    }
                }
                wmdVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                byte b6 = 10;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    TLRPC.User b22 = kq7.w1(i).b2(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (b22 != null && !zfe.C(b22.id)) {
                        wmdVar2.n(z ? qo6.M0(2131742437, null) : qo6.M0(2131742462, null), i, wallettransactionpeeruser.user_id, new yle(lheVar, lz7VarArr, wallettransactionpeeruser, b6), qo6.M0(2131742444, null), lheVar != null ? null : new lse(lz7VarArr, b22, (byte) 13));
                    }
                    wmd wmdVar3 = wmdVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        wmdVar3.j(qo6.M0(2131742572, null), wallettransactionpeeruser.domain, new yle(lz7VarArr, b22, wallettransactionpeeruser, (byte) 11));
                    }
                    i3 = i;
                    wmdVar = wmdVar3;
                } else {
                    wmd wmdVar4 = wmdVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (kq7.w1(i).O0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            wmdVar4.o(z ? qo6.M0(2131742437, null) : qo6.M0(2131742462, null), i, -walletTransactionPeer2.channel_id, new yle(lheVar, lz7VarArr, walletTransactionPeer2, (byte) 12));
                        }
                        i3 = i;
                        wmdVar = wmdVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            wmdVar = wmdVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                wmdVar4.j(qo6.M0(2131742572, null), walletTransactionPeer2.domain, new Runnable() { // from class: iwe
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        lz7[] lz7VarArr2 = lz7VarArr;
                                        final byte b8 = 0;
                                        switch (b7) {
                                            case 0:
                                                final byte b9 = 1;
                                                lz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: wve
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b10 = b9;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b10) {
                                                            case 0:
                                                                e T = LaunchActivity.T();
                                                                if (T != null) {
                                                                    c1f c1fVar = new c1f(walletTransactionPeer4.address);
                                                                    c1fVar.I0(walletTransactionPeer4.domain);
                                                                    T.presentFragment(c1fVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(new c1f(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                lz7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                lz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: wve
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b10 = b8;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b10) {
                                                            case 0:
                                                                e T = LaunchActivity.T();
                                                                if (T != null) {
                                                                    c1f c1fVar = new c1f(walletTransactionPeer4.address);
                                                                    c1fVar.I0(walletTransactionPeer4.domain);
                                                                    T.presentFragment(c1fVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(new c1f(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                lz7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                wmdVar = wmdVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        wmdVar = wmdVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            wmdVar = wmdVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    wmdVar4.j(z ? qo6.M0(2131742437, null) : qo6.M0(2131742462, null), wallettransactionpeeraddress.domain, new wd((byte) 10));
                                    wmdVar = wmdVar4;
                                } else {
                                    String M0 = z ? qo6.M0(2131742437, null) : qo6.M0(2131742462, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b7 = 0;
                                    Runnable runnable = new Runnable() { // from class: jwe
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            lz7[] lz7VarArr2 = lz7VarArr;
                                            final byte b9 = 0;
                                            switch (b8) {
                                                case 0:
                                                    final byte b10 = 1;
                                                    lz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vve
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b11 = b10;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b11) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        c1f c1fVar = new c1f(wallettransactionpeeraddress3.address);
                                                                        c1fVar.I0(wallettransactionpeeraddress3.domain);
                                                                        T.presentFragment(c1fVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        c1f c1fVar2 = new c1f(wallettransactionpeeraddress3.address);
                                                                        c1fVar2.I0(wallettransactionpeeraddress3.domain);
                                                                        T2.presentFragment(c1fVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    lz7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    lz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vve
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b11 = b9;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b11) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        c1f c1fVar = new c1f(wallettransactionpeeraddress3.address);
                                                                        c1fVar.I0(wallettransactionpeeraddress3.domain);
                                                                        T.presentFragment(c1fVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        c1f c1fVar2 = new c1f(wallettransactionpeeraddress3.address);
                                                                        c1fVar2.I0(wallettransactionpeeraddress3.domain);
                                                                        T2.presentFragment(c1fVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    lz7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = qo6.M0(2131742444, null);
                                    if (lheVar != null) {
                                        jweVar = null;
                                    } else {
                                        final byte b8 = 1;
                                        jweVar = new Runnable() { // from class: jwe
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b82 = b8;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                lz7[] lz7VarArr2 = lz7VarArr;
                                                final byte b9 = 0;
                                                switch (b82) {
                                                    case 0:
                                                        final byte b10 = 1;
                                                        lz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vve
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b11 = b10;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b11) {
                                                                    case 0:
                                                                        e T = LaunchActivity.T();
                                                                        if (T != null) {
                                                                            c1f c1fVar = new c1f(wallettransactionpeeraddress3.address);
                                                                            c1fVar.I0(wallettransactionpeeraddress3.domain);
                                                                            T.presentFragment(c1fVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e T2 = LaunchActivity.T();
                                                                        if (T2 != null) {
                                                                            c1f c1fVar2 = new c1f(wallettransactionpeeraddress3.address);
                                                                            c1fVar2.I0(wallettransactionpeeraddress3.domain);
                                                                            T2.presentFragment(c1fVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        lz7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        lz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vve
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b11 = b9;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b11) {
                                                                    case 0:
                                                                        e T = LaunchActivity.T();
                                                                        if (T != null) {
                                                                            c1f c1fVar = new c1f(wallettransactionpeeraddress3.address);
                                                                            c1fVar.I0(wallettransactionpeeraddress3.domain);
                                                                            T.presentFragment(c1fVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e T2 = LaunchActivity.T();
                                                                        if (T2 != null) {
                                                                            c1f c1fVar2 = new c1f(wallettransactionpeeraddress3.address);
                                                                            c1fVar2.I0(wallettransactionpeeraddress3.domain);
                                                                            T2.presentFragment(c1fVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        lz7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    wmdVar4.i(M0, str, runnable, M02, jweVar);
                                    wmdVar = wmdVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = v98.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    wmdVar.g(qo6.M0(2131742493, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r142 = 0;
                        wmdVar.g(qo6.M0(z8 ? 2131749398 : 2131749396, null), u98.l(j2), null, null);
                    } else {
                        r142 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        wmdVar.g(qo6.M0(2131749397, r142), u98.m(c2.i), r142, r142);
                    }
                    if (i6 > 0) {
                        wmdVar.g(qo6.M0(2131749400, r142), qo6.Q(i6), r142, r142);
                    }
                    if (c2.k) {
                        wmdVar.g(qo6.M0(2131749402, r142), u98.l(c2.h), r142, r142);
                    }
                    if (str2 != null) {
                        final byte b9 = 0;
                        wmdVar.k(qo6.M0(c2.m, r142), pxe.w0(str2, new Runnable() { // from class: kwe
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b10 = b9;
                                krd krdVar2 = krdVar;
                                lz7[] lz7VarArr2 = lz7VarArr;
                                switch (b10) {
                                    case 0:
                                        new x51(lz7VarArr2[0].H, krdVar2).Q(R.raw.copy, 36, qo6.M0(2131742645, null)).k(false);
                                        break;
                                    default:
                                        new x51(lz7VarArr2[0].H, krdVar2).Q(R.raw.copy, 36, qo6.M0(2131742645, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    pgc pgcVar = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    df5 e = df5.e(i3);
                    wmdVar.g(qo6.M0(2131742388, null), qo6.M0(pgcVar == pgc.a ? 2131742397 : pgcVar == pgc.c ? 2131742395 : 2131742396, null), null, null);
                    if ((wallettransaction.peer instanceof cf5) || (!wallettransaction.pending && e.g(wallettransaction))) {
                        context2 = context;
                        wwe wweVar = new wwe(context2, e);
                        wweVar.setGravity(16);
                        wweVar.setIncludeFontPadding(false);
                        wweVar.setTextSize(1, 14.0f);
                        qsd.X(wweVar, ord.A6, krdVar);
                        wmdVar.d(wweVar, qo6.M0(2131742385, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b10 = 1;
                            final byte b11 = 0;
                            wmdVar.k(qo6.M0(2131742647, null), pxe.w0(walletTransactionPeer.address, new Runnable() { // from class: kwe
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b102 = b10;
                                    krd krdVar2 = krdVar;
                                    lz7[] lz7VarArr2 = lz7VarArr;
                                    switch (b102) {
                                        case 0:
                                            new x51(lz7VarArr2[0].H, krdVar2).Q(R.raw.copy, 36, qo6.M0(2131742645, null)).k(false);
                                            break;
                                        default:
                                            new x51(lz7VarArr2[0].H, krdVar2).Q(R.raw.copy, 36, qo6.M0(2131742645, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(lheVar != null && !(!z3 && kq7.w1(i3).b2(Long.valueOf(walletTransactionPeer.user_id)) != null && !zfe.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? qo6.M0(2131742444, null) : null, new Runnable() { // from class: iwe
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b72 = b11;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    lz7[] lz7VarArr2 = lz7VarArr;
                                    final byte b82 = 0;
                                    switch (b72) {
                                        case 0:
                                            final byte b92 = 1;
                                            lz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: wve
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b102 = b92;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b102) {
                                                        case 0:
                                                            e T = LaunchActivity.T();
                                                            if (T != null) {
                                                                c1f c1fVar = new c1f(walletTransactionPeer4.address);
                                                                c1fVar.I0(walletTransactionPeer4.domain);
                                                                T.presentFragment(c1fVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(new c1f(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            lz7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            lz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: wve
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b102 = b82;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b102) {
                                                        case 0:
                                                            e T = LaunchActivity.T();
                                                            if (T != null) {
                                                                c1f c1fVar = new c1f(walletTransactionPeer4.address);
                                                                c1fVar.I0(walletTransactionPeer4.domain);
                                                                T.presentFragment(c1fVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(new c1f(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            lz7VarArr2[0].dismiss();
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
                            qsd.X(textViewArr[0], !z2 ? ord.t6 : ord.A6, krdVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(pxe.x0(i3, j, krdVar));
                            r14 = 0;
                            wmdVar.d(textViewArr[0], qo6.M0(2131742563, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            hr2 hr2Var = new hr2(R.drawable.wallet_gram_small, 2);
                            hr2Var.d = false;
                            hr2Var.c(an.M(16.0f));
                            float M = an.M(1.0f);
                            hr2Var.r = 0.0f;
                            hr2Var.s = M;
                            spannableStringBuilder3.setSpan(hr2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) qo6.M0(2131742560, null));
                            wmdVar.f(qo6.M0(2131742563, null), spannableStringBuilder3, "?", new zk7((Object) context2, (Object) krdVar, i3, abs2, (byte) 22), null);
                            r14 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            qsd.X(textViewArr[0], !z2 ? ord.t6 : ord.A6, krdVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(pxe.x0(i3, j, krdVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(qo6.M0(2131748418, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new zn6(an.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r14 = 0;
                            wmdVar.d(textViewArr[0], qo6.M0(2131742563, null));
                        }
                        if (wallettransaction.date == 0) {
                            wmdVar.g(qo6.M0(2131742587, r14), qo6.Q(wallettransaction.date), r14, r14);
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
                wmdVar.k(qo6.M0(2131742647, null), pxe.w0(walletTransactionPeer.address, new Runnable() { // from class: kwe
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b1022 = b102;
                        krd krdVar2 = krdVar;
                        lz7[] lz7VarArr2 = lz7VarArr;
                        switch (b1022) {
                            case 0:
                                new x51(lz7VarArr2[0].H, krdVar2).Q(R.raw.copy, 36, qo6.M0(2131742645, null)).k(false);
                                break;
                            default:
                                new x51(lz7VarArr2[0].H, krdVar2).Q(R.raw.copy, 36, qo6.M0(2131742645, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(lheVar != null && !(!z3 && kq7.w1(i3).b2(Long.valueOf(walletTransactionPeer.user_id)) != null && !zfe.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? qo6.M0(2131742444, null) : null, new Runnable() { // from class: iwe
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b72 = b112;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        lz7[] lz7VarArr2 = lz7VarArr;
                        final byte b82 = 0;
                        switch (b72) {
                            case 0:
                                final byte b92 = 1;
                                lz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: wve
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1022 = b92;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1022) {
                                            case 0:
                                                e T = LaunchActivity.T();
                                                if (T != null) {
                                                    c1f c1fVar = new c1f(walletTransactionPeer4.address);
                                                    c1fVar.I0(walletTransactionPeer4.domain);
                                                    T.presentFragment(c1fVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    T2.presentFragment(new c1f(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                lz7VarArr2[0].dismiss();
                                break;
                            default:
                                lz7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: wve
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1022 = b82;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1022) {
                                            case 0:
                                                e T = LaunchActivity.T();
                                                if (T != null) {
                                                    c1f c1fVar = new c1f(walletTransactionPeer4.address);
                                                    c1fVar.I0(walletTransactionPeer4.domain);
                                                    T.presentFragment(c1fVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    T2.presentFragment(new c1f(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                lz7VarArr2[0].dismiss();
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
