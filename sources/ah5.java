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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah5 implements gfc {
    public final /* synthetic */ byte a = 1;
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

    public /* synthetic */ ah5(LinearLayout linearLayout, ssc sscVar, kqb kqbVar, int i, TextView textView, um7[] um7VarArr, xlb xlbVar, bfc bfcVar, Context context, TextView[] textViewArr, SpannableString[] spannableStringArr) {
        this.c = linearLayout;
        this.d = sscVar;
        this.e = kqbVar;
        this.b = i;
        this.f = textView;
        this.g = um7VarArr;
        this.h = xlbVar;
        this.i = bfcVar;
        this.j = context;
        this.k = textViewArr;
        this.l = spannableStringArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x04d1, code lost:
    
        if (r1.preview == false) goto L205;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04f4  */
    /* JADX WARN: Type inference failed for: r11v7, types: [isc] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.lang.String, wlb[], z41[]] */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5, types: [xlb] */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r3v18, types: [hsc] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.String, wlb[], z41[]] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [xlb] */
    /* JADX WARN: Type inference failed for: r9v8, types: [xlb] */
    @Override // gfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        Context context;
        SpannableString[] spannableStringArr;
        long j;
        boolean z;
        um7 um7Var;
        ky0 ky0Var;
        int i;
        isc iscVar;
        ?? r9;
        ?? r16;
        long j2;
        Context context2;
        long j3;
        ?? r7;
        fv7 c;
        ?? r15;
        um7 um7Var2;
        ky0 ky0Var2;
        int i2;
        char c2;
        um7 um7Var3;
        ky0 ky0Var3;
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
                qa6 qa6Var = (qa6) obj7;
                yc ycVar = (yc) viewGroup;
                yc ycVar2 = (yc) obj5;
                yc ycVar3 = (yc) obj4;
                bh5 bh5Var = (bh5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((d51) view).i(b2b.Y0(false, sc6.a0(null, null, 2131744805, sc6.E(intValue, ',')), (fn2[]) obj8), true, true);
                qa6Var.g = jArr[0];
                ((la6) obj6).set(qa6Var);
                int intValue2 = num.intValue();
                int i3 = this.b;
                int b2 = ch5.b(i3, intValue2, 0);
                int b3 = ch5.b(i3, num.intValue(), 1);
                int b4 = ch5.b(i3, num.intValue(), 2);
                ((hn) ycVar.b).c(b2 >= 60 ? sc6.a0(null, null, 2131745026, Integer.valueOf(b2 / 60)) : sc6.a0(null, null, 2131745024, Integer.valueOf(b2)), true, true);
                ((hn) ycVar2.b).c(sc6.E(b3, ','), true, true);
                ((hn) ycVar3.b).c(sc6.E(b4, ','), true, true);
                bh5Var.f(ch5.b(i3, num.intValue(), 3), ch5.b(i3, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                ssc sscVar = (ssc) view;
                final kqb kqbVar = (kqb) obj8;
                TextView textView = (TextView) obj7;
                final um7[] um7VarArr = (um7[]) obj6;
                xlb xlbVar = (xlb) viewGroup;
                bfc bfcVar = (bfc) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr = (TextView[]) obj3;
                SpannableString[] spannableStringArr2 = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                final byte b5 = 1;
                boolean z2 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                boolean z3 = wallettransaction.pending || wallettransaction.failed;
                boolean z4 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof mlc) && ((mlc) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z5 = wallettransaction.key_change;
                int i4 = this.b;
                boolean z6 = z4;
                if (z5) {
                    context = context3;
                    spannableStringArr = spannableStringArr2;
                    j = abs2;
                    z = z2;
                    if (z6 && (um7Var = um7VarArr[0]) != null && (ky0Var = um7Var.o1) != null) {
                        ky0Var.setTitle(c.p("Grams", c.u(c.s(abs, false), 0.75f), 2131749253));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        nrb.X(sscVar, z3 ? pqb.z6 : pqb.Fi, kqbVar);
                        SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                        context = context3;
                        u.insert(0, (CharSequence) (z2 ? "+" : "–"));
                        if (z3) {
                            spannableStringArr = spannableStringArr2;
                            j = abs2;
                        } else {
                            spannableStringArr = spannableStringArr2;
                            j = abs2;
                            u.setSpan(new ForegroundColorSpan(pqb.v0(z2 ? pqb.lk : pqb.G6, kqbVar)), 0, u.length(), 33);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) c.p("Grams", u, 2131749253));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, u);
                        int length = u.length() + indexOf;
                        if (indexOf > 0) {
                            z = z2;
                            i2 = 33;
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), 0, indexOf, 33);
                        } else {
                            z = z2;
                            i2 = 33;
                        }
                        if (indexOf >= 0 && length < spannableStringBuilder.length()) {
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), length, spannableStringBuilder.length(), i2);
                        }
                        sscVar.setText(spannableStringBuilder);
                        CharSequence q = c.C(i4).q(abs, false);
                        if (z3) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? sc6.M0(2131742765, null) : hdc.a(textView, sc6.M0(2131742637, null)));
                            c2 = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(pqb.v0(wallettransaction.failed ? pqb.p7 : pqb.n6, kqbVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(sc6.V(null, null, 2131742610, q, spannableStringBuilder2));
                        } else {
                            c2 = 0;
                            textView.setText(q);
                        }
                        if (z6 && (um7Var3 = um7VarArr[c2]) != null && (ky0Var3 = um7Var3.o1) != null) {
                            ky0Var3.setTitle(c.p("Grams", u, 2131749253));
                        }
                    } else {
                        context = context3;
                        spannableStringArr = spannableStringArr2;
                        j = abs2;
                        z = z2;
                        if (z6 && (um7Var2 = um7VarArr[0]) != null && (ky0Var2 = um7Var2.o1) != null) {
                            ky0Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? sc6.M0(2131742819, null) : wallettransaction.nft.name);
                        }
                    }
                }
                xlbVar.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
                if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer;
                    TLRPC.User X1 = ce7.s1(i4).X1(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (X1 != null && !cec.C(X1.id)) {
                        xlbVar.n(z ? sc6.M0(2131742638, null) : sc6.M0(2131742663, null), i4, wallettransactionpeeruser.user_id, new nvb((Object) bfcVar, (Object) um7VarArr, (Object) wallettransactionpeeruser, (byte) 24), sc6.M0(2131742645, null), bfcVar != null ? null : new fmc(um7VarArr, X1, (byte) 17));
                    }
                    xlb xlbVar2 = xlbVar;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        xlbVar2.j(sc6.M0(2131742772, null), wallettransactionpeeruser.domain, new nvb((Object) um7VarArr, (Object) X1, (Object) wallettransactionpeeruser, (byte) 25));
                    }
                    i = i4;
                    r9 = xlbVar2;
                } else {
                    xlb xlbVar3 = xlbVar;
                    if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (ce7.s1(i4).M0(Long.valueOf(walletTransactionPeer.channel_id)) != null) {
                            xlbVar3.o(z ? sc6.M0(2131742638, null) : sc6.M0(2131742663, null), i4, -walletTransactionPeer.channel_id, new nvb((Object) bfcVar, (Object) um7VarArr, (Object) walletTransactionPeer, (byte) 26));
                        }
                        i = i4;
                        r9 = xlbVar3;
                        if (!TextUtils.isEmpty(walletTransactionPeer.domain)) {
                            r9 = xlbVar3;
                            if (!TextUtils.isEmpty(walletTransactionPeer.address)) {
                                xlbVar3.j(sc6.M0(2131742772, null), walletTransactionPeer.domain, new Runnable() { // from class: hsc
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = walletTransactionPeer;
                                        um7[] um7VarArr2 = um7VarArr;
                                        final byte b7 = 0;
                                        switch (b6) {
                                            case 0:
                                                final byte b8 = 1;
                                                um7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: lsc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b8;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    zwc zwcVar = new zwc(walletTransactionPeer3.address);
                                                                    zwcVar.z0(walletTransactionPeer3.domain);
                                                                    S.presentFragment(zwcVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new zwc(walletTransactionPeer3.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                um7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                um7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: lsc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b7;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    zwc zwcVar = new zwc(walletTransactionPeer3.address);
                                                                    zwcVar.z0(walletTransactionPeer3.domain);
                                                                    S.presentFragment(zwcVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new zwc(walletTransactionPeer3.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                um7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                r9 = xlbVar3;
                            }
                        }
                    } else {
                        i = i4;
                        r9 = xlbVar3;
                        if (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer;
                            r9 = xlbVar3;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    xlbVar3.j(z ? sc6.M0(2131742638, null) : sc6.M0(2131742663, null), wallettransactionpeeraddress.domain, new jc((byte) 10));
                                    r9 = xlbVar3;
                                } else {
                                    String M0 = z ? sc6.M0(2131742638, null) : sc6.M0(2131742663, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b6 = 0;
                                    Runnable runnable = new Runnable() { // from class: isc
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            um7[] um7VarArr2 = um7VarArr;
                                            final byte b8 = 0;
                                            switch (b7) {
                                                case 0:
                                                    um7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ksc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b9 = b8;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b9) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        zwc zwcVar = new zwc(wallettransactionpeeraddress3.address);
                                                                        zwcVar.z0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(zwcVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        zwc zwcVar2 = new zwc(wallettransactionpeeraddress3.address);
                                                                        zwcVar2.z0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(zwcVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    um7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    final byte b9 = 1;
                                                    um7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ksc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b92 = b9;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b92) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        zwc zwcVar = new zwc(wallettransactionpeeraddress3.address);
                                                                        zwcVar.z0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(zwcVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        zwc zwcVar2 = new zwc(wallettransactionpeeraddress3.address);
                                                                        zwcVar2.z0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(zwcVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    um7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = sc6.M0(2131742645, null);
                                    if (bfcVar != null) {
                                        iscVar = null;
                                    } else {
                                        final byte b7 = 1;
                                        iscVar = new Runnable() { // from class: isc
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b7;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                um7[] um7VarArr2 = um7VarArr;
                                                final byte b8 = 0;
                                                switch (b72) {
                                                    case 0:
                                                        um7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ksc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b8;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            zwc zwcVar = new zwc(wallettransactionpeeraddress3.address);
                                                                            zwcVar.z0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(zwcVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            zwc zwcVar2 = new zwc(wallettransactionpeeraddress3.address);
                                                                            zwcVar2.z0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(zwcVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        um7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        final byte b9 = 1;
                                                        um7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ksc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b9;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            zwc zwcVar = new zwc(wallettransactionpeeraddress3.address);
                                                                            zwcVar.z0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(zwcVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            zwc zwcVar2 = new zwc(wallettransactionpeeraddress3.address);
                                                                            zwcVar2.z0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(zwcVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        um7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    xlbVar3.i(M0, str, runnable, M02, iscVar);
                                    r9 = xlbVar3;
                                }
                            }
                        }
                    }
                }
                if (!(wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) || (c = fv7.c(wallettransaction)) == null) {
                    r16 = r9;
                    j2 = 0;
                } else {
                    String str2 = c.l;
                    int i5 = c.j;
                    long j4 = c.f;
                    j2 = 0;
                    r9.g(sc6.M0(2131742693, null), c.e(), null, null);
                    boolean z7 = c.a == 9;
                    if (j4 > 0) {
                        r15 = 0;
                        r9.g(sc6.M0(z7 ? 2131749490 : 2131749488, null), ev7.j(j4), null, null);
                    } else {
                        r15 = 0;
                    }
                    if (z7 && c.i > 0) {
                        r9.g(sc6.M0(2131749489, r15), ev7.k(c.i), r15, r15);
                    }
                    if (i5 > 0) {
                        r9.g(sc6.M0(2131749492, r15), sc6.Q(i5), r15, r15);
                    }
                    if (c.k) {
                        r9.g(sc6.M0(2131749494, r15), ev7.j(c.h), r15, r15);
                    }
                    if (str2 != null) {
                        final byte b8 = 0;
                        xlb xlbVar4 = r9;
                        xlbVar4.k(sc6.M0(c.m, r15), otc.m0(str2, new Runnable() { // from class: jsc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b9 = b8;
                                kqb kqbVar2 = kqbVar;
                                um7[] um7VarArr2 = um7VarArr;
                                switch (b9) {
                                    case 0:
                                        new e31(um7VarArr2[0].F, kqbVar2).Q(R.raw.copy, 36, sc6.M0(2131742844, null)).k(false);
                                        break;
                                    default:
                                        new e31(um7VarArr2[0].F, kqbVar2).Q(R.raw.copy, 36, sc6.M0(2131742844, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                        r16 = xlbVar4;
                    } else {
                        r16 = r9;
                    }
                }
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                boolean z8 = walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser;
                if (z8 || (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress)) {
                    final byte b9 = 1;
                    final byte b10 = 0;
                    r16.k(sc6.M0(2131742846, null), otc.m0(walletTransactionPeer2.address, new Runnable() { // from class: jsc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b92 = b9;
                            kqb kqbVar2 = kqbVar;
                            um7[] um7VarArr2 = um7VarArr;
                            switch (b92) {
                                case 0:
                                    new e31(um7VarArr2[0].F, kqbVar2).Q(R.raw.copy, 36, sc6.M0(2131742844, null)).k(false);
                                    break;
                                default:
                                    new e31(um7VarArr2[0].F, kqbVar2).Q(R.raw.copy, 36, sc6.M0(2131742844, null)).k(false);
                                    break;
                            }
                        }
                    }), 14, null, bfcVar == null && !(z8 && ce7.s1(i).X1(Long.valueOf(walletTransactionPeer2.user_id)) != null && !cec.C(walletTransactionPeer2.user_id)) && TextUtils.isEmpty(walletTransactionPeer2.domain) && !TextUtils.isEmpty(walletTransactionPeer2.address) ? sc6.M0(2131742645, null) : null, new Runnable() { // from class: hsc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b10;
                            final TL_wallet.WalletTransactionPeer walletTransactionPeer22 = walletTransactionPeer2;
                            um7[] um7VarArr2 = um7VarArr;
                            final byte b72 = 0;
                            switch (b62) {
                                case 0:
                                    final byte b82 = 1;
                                    um7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: lsc
                                        @Override // android.content.DialogInterface.OnDismissListener
                                        public final void onDismiss(DialogInterface dialogInterface) {
                                            byte b92 = b82;
                                            TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer22;
                                            switch (b92) {
                                                case 0:
                                                    e S = LaunchActivity.S();
                                                    if (S != null) {
                                                        zwc zwcVar = new zwc(walletTransactionPeer3.address);
                                                        zwcVar.z0(walletTransactionPeer3.domain);
                                                        S.presentFragment(zwcVar);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        S2.presentFragment(new zwc(walletTransactionPeer3.address));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    um7VarArr2[0].dismiss();
                                    break;
                                default:
                                    um7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: lsc
                                        @Override // android.content.DialogInterface.OnDismissListener
                                        public final void onDismiss(DialogInterface dialogInterface) {
                                            byte b92 = b72;
                                            TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer22;
                                            switch (b92) {
                                                case 0:
                                                    e S = LaunchActivity.S();
                                                    if (S != null) {
                                                        zwc zwcVar = new zwc(walletTransactionPeer3.address);
                                                        zwcVar.z0(walletTransactionPeer3.domain);
                                                        S.presentFragment(zwcVar);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        S2.presentFragment(new zwc(walletTransactionPeer3.address));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    um7VarArr2[0].dismiss();
                                    break;
                            }
                        }
                    });
                }
                ?? r92 = r16;
                if (j <= j2) {
                    context2 = context;
                    j3 = j;
                    if (wallettransaction.nft == null) {
                        break;
                    }
                    TextView textView2 = new TextView(context2);
                    textViewArr[0] = textView2;
                    textView2.setGravity(16);
                    textViewArr[0].setIncludeFontPadding(false);
                    textViewArr[0].setTextSize(1, 14.0f);
                    nrb.X(textViewArr[0], !z3 ? pqb.z6 : pqb.G6, kqbVar);
                    if (wallettransaction.preview) {
                    }
                    textViewArr[0].setText(otc.n0(i, j3, kqbVar));
                    r7 = 0;
                    r92.d(textViewArr[0], sc6.M0(2131742763, null));
                } else if (wallettransaction.gasless) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                    fn2 fn2Var = new fn2(R.drawable.wallet_gram_small, 2);
                    fn2Var.d = false;
                    fn2Var.c(gl.M(16.0f));
                    float M = gl.M(1.0f);
                    fn2Var.r = 0.0f;
                    fn2Var.s = M;
                    spannableStringBuilder3.setSpan(fn2Var, 0, 1, 33);
                    spannableStringBuilder3.append((CharSequence) sc6.M0(2131742760, null));
                    r92.f(sc6.M0(2131742763, null), spannableStringBuilder3, "?", new y87((Object) context, (Object) kqbVar, i, j, (byte) 21), null);
                    r7 = 0;
                } else {
                    context2 = context;
                    j3 = j;
                    TextView textView22 = new TextView(context2);
                    textViewArr[0] = textView22;
                    textView22.setGravity(16);
                    textViewArr[0].setIncludeFontPadding(false);
                    textViewArr[0].setTextSize(1, 14.0f);
                    nrb.X(textViewArr[0], !z3 ? pqb.z6 : pqb.G6, kqbVar);
                    if (wallettransaction.preview || j > j2) {
                        textViewArr[0].setText(otc.n0(i, j3, kqbVar));
                    } else {
                        if (spannableStringArr[0] == null) {
                            SpannableString spannableString = new SpannableString(sc6.M0(2131748525, null));
                            spannableStringArr[0] = spannableString;
                            spannableString.setSpan(new cc6(gl.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                        }
                        textViewArr[0].setText(spannableStringArr[0]);
                    }
                    r7 = 0;
                    r92.d(textViewArr[0], sc6.M0(2131742763, null));
                }
                if (wallettransaction.date != 0) {
                    r92.g(sc6.M0(2131742787, r7), sc6.Q(wallettransaction.date), r7, r7);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ah5(long[] jArr, d51 d51Var, fn2[] fn2VarArr, qa6 qa6Var, la6 la6Var, int i, yc ycVar, yc ycVar2, yc ycVar3, bh5 bh5Var, boolean[] zArr) {
        this.c = jArr;
        this.d = d51Var;
        this.e = fn2VarArr;
        this.f = qa6Var;
        this.g = la6Var;
        this.b = i;
        this.h = ycVar;
        this.i = ycVar2;
        this.j = ycVar3;
        this.k = bh5Var;
        this.l = zArr;
    }
}
