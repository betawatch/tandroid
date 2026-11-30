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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ei5 implements ngc {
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

    public /* synthetic */ ei5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
    /* JADX WARN: Type inference failed for: r10v10, types: [fnb] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v22, types: [enb[], java.lang.String, z41[]] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [enb[], java.lang.String, z41[]] */
    /* JADX WARN: Type inference failed for: r16v4, types: [fnb] */
    /* JADX WARN: Type inference failed for: r3v35, types: [stc] */
    /* JADX WARN: Type inference failed for: r7v13, types: [ttc] */
    @Override // ngc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        wn7 wn7Var;
        ky0 ky0Var;
        wn7 wn7Var2;
        ky0 ky0Var2;
        int i2;
        char c;
        wn7 wn7Var3;
        ky0 ky0Var3;
        int i3;
        ttc ttcVar;
        fnb fnbVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r11;
        mw7 c2;
        ?? r14;
        wn7 wn7Var4;
        ky0 ky0Var4;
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
                vb6 vb6Var = (vb6) obj7;
                zc zcVar = (zc) viewGroup;
                zc zcVar2 = (zc) obj5;
                zc zcVar3 = (zc) obj4;
                fi5 fi5Var = (fi5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((d51) view).i(h3b.Y0(false, xd6.a0(null, null, 2131744805, xd6.E(intValue, ',')), (gn2[]) obj8), true, true);
                vb6Var.g = jArr[0];
                ((qb6) obj6).set(vb6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = gi5.b(i4, intValue2, 0);
                int b3 = gi5.b(i4, num.intValue(), 1);
                int b4 = gi5.b(i4, num.intValue(), 2);
                ((in) zcVar.b).c(b2 >= 60 ? xd6.a0(null, null, 2131745026, Integer.valueOf(b2 / 60)) : xd6.a0(null, null, 2131745024, Integer.valueOf(b2)), true, true);
                ((in) zcVar2.b).c(xd6.E(b3, ','), true, true);
                ((in) zcVar3.b).c(xd6.E(b4, ','), true, true);
                fi5Var.f(gi5.b(i4, num.intValue(), 3), gi5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                cuc cucVar = (cuc) view;
                TextView textView = (TextView) obj8;
                final wn7[] wn7VarArr = (wn7[]) obj7;
                final trb trbVar = (trb) obj6;
                fnb fnbVar2 = (fnb) viewGroup;
                igc igcVar = (igc) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                final byte b5 = 1;
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof umc) && ((umc) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                cucVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(xd6.M0(2131742574, null));
                    if (z6 && (wn7Var4 = wn7VarArr[0]) != null && (ky0Var4 = wn7Var4.o1) != null) {
                        ky0Var4.setTitle(xd6.M0(2131742588, null));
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
                    if (z6 && (wn7Var = wn7VarArr[0]) != null && (ky0Var = wn7Var.o1) != null) {
                        ky0Var.setTitle(c.p("Grams", c.u(c.s(abs, false), 0.75f), 2131749253));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        vsb.X(cucVar, z5 ? xrb.z6 : xrb.Fi, trbVar);
                        i = i5;
                        SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                        u.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            u.setSpan(new ForegroundColorSpan(xrb.v0(z4 ? xrb.lk : xrb.G6, trbVar)), 0, u.length(), 33);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) c.p("Grams", u, 2131749253));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, u);
                        int length = u.length() + indexOf;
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
                        cucVar.setText(spannableStringBuilder);
                        CharSequence q = c.D(i).q(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? xd6.M0(2131742765, null) : oec.a(textView, xd6.M0(2131742637, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(xrb.v0(wallettransaction.failed ? xrb.p7 : xrb.n6, trbVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(xd6.V(null, null, 2131742551, q, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(q);
                        }
                        if (z6 && (wn7Var3 = wn7VarArr[c]) != null && (ky0Var3 = wn7Var3.o1) != null) {
                            ky0Var3.setTitle(c.p("Grams", u, 2131749253));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (wn7Var2 = wn7VarArr[0]) != null && (ky0Var2 = wn7Var2.o1) != null) {
                            ky0Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? xd6.M0(2131742819, null) : wallettransaction.nft.name);
                        }
                    }
                }
                fnbVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (X1 != null && !jfc.C(X1.id)) {
                        fnbVar2.n(z ? xd6.M0(2131742638, null) : xd6.M0(2131742663, null), i, wallettransactionpeeruser.user_id, new twb((Object) igcVar, (Object) wn7VarArr, (Object) wallettransactionpeeruser, (byte) 24), xd6.M0(2131742645, null), igcVar != null ? null : new nnc(wn7VarArr, X1, (byte) 18));
                    }
                    fnb fnbVar3 = fnbVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        fnbVar3.j(xd6.M0(2131742772, null), wallettransactionpeeruser.domain, new twb((Object) wn7VarArr, (Object) X1, (Object) wallettransactionpeeruser, (byte) 25));
                    }
                    i3 = i;
                    fnbVar = fnbVar3;
                } else {
                    fnb fnbVar4 = fnbVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (ef7.s1(i).M0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            fnbVar4.o(z ? xd6.M0(2131742638, null) : xd6.M0(2131742663, null), i, -walletTransactionPeer2.channel_id, new twb((Object) igcVar, (Object) wn7VarArr, (Object) walletTransactionPeer2, (byte) 26));
                        }
                        i3 = i;
                        fnbVar = fnbVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            fnbVar = fnbVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                fnbVar4.j(xd6.M0(2131742772, null), walletTransactionPeer2.domain, new Runnable() { // from class: stc
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        wn7[] wn7VarArr2 = wn7VarArr;
                                        final byte b7 = 0;
                                        switch (b6) {
                                            case 0:
                                                final byte b8 = 1;
                                                wn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vtc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b8;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    kyc kycVar = new kyc(walletTransactionPeer4.address);
                                                                    kycVar.z0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(kycVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new kyc(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                wn7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                wn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vtc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b7;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    kyc kycVar = new kyc(walletTransactionPeer4.address);
                                                                    kycVar.z0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(kycVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new kyc(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                wn7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                fnbVar = fnbVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        fnbVar = fnbVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            fnbVar = fnbVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    fnbVar4.j(z ? xd6.M0(2131742638, null) : xd6.M0(2131742663, null), wallettransactionpeeraddress.domain, new kc((byte) 10));
                                    fnbVar = fnbVar4;
                                } else {
                                    String M0 = z ? xd6.M0(2131742638, null) : xd6.M0(2131742663, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b6 = 0;
                                    Runnable runnable = new Runnable() { // from class: ttc
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            wn7[] wn7VarArr2 = wn7VarArr;
                                            final byte b8 = 0;
                                            switch (b7) {
                                                case 0:
                                                    wn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ftc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b9 = b8;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b9) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        kyc kycVar = new kyc(wallettransactionpeeraddress3.address);
                                                                        kycVar.z0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(kycVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        kyc kycVar2 = new kyc(wallettransactionpeeraddress3.address);
                                                                        kycVar2.z0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(kycVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    wn7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    final byte b9 = 1;
                                                    wn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ftc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b92 = b9;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b92) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        kyc kycVar = new kyc(wallettransactionpeeraddress3.address);
                                                                        kycVar.z0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(kycVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        kyc kycVar2 = new kyc(wallettransactionpeeraddress3.address);
                                                                        kycVar2.z0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(kycVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    wn7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = xd6.M0(2131742645, null);
                                    if (igcVar != null) {
                                        ttcVar = null;
                                    } else {
                                        final byte b7 = 1;
                                        ttcVar = new Runnable() { // from class: ttc
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b7;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                wn7[] wn7VarArr2 = wn7VarArr;
                                                final byte b8 = 0;
                                                switch (b72) {
                                                    case 0:
                                                        wn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ftc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b8;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            kyc kycVar = new kyc(wallettransactionpeeraddress3.address);
                                                                            kycVar.z0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(kycVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            kyc kycVar2 = new kyc(wallettransactionpeeraddress3.address);
                                                                            kycVar2.z0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(kycVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        wn7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        final byte b9 = 1;
                                                        wn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ftc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b9;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            kyc kycVar = new kyc(wallettransactionpeeraddress3.address);
                                                                            kycVar.z0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(kycVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            kyc kycVar2 = new kyc(wallettransactionpeeraddress3.address);
                                                                            kycVar2.z0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(kycVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        wn7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    fnbVar4.i(M0, str, runnable, M02, ttcVar);
                                    fnbVar = fnbVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = mw7.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    fnbVar.g(xd6.M0(2131742693, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r14 = 0;
                        fnbVar.g(xd6.M0(z8 ? 2131749490 : 2131749488, null), lw7.j(j2), null, null);
                    } else {
                        r14 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        fnbVar.g(xd6.M0(2131749489, r14), lw7.k(c2.i), r14, r14);
                    }
                    if (i6 > 0) {
                        fnbVar.g(xd6.M0(2131749492, r14), xd6.Q(i6), r14, r14);
                    }
                    if (c2.k) {
                        fnbVar.g(xd6.M0(2131749494, r14), lw7.j(c2.h), r14, r14);
                    }
                    if (str2 != null) {
                        final byte b8 = 0;
                        fnbVar.k(xd6.M0(c2.m, r14), zuc.n0(str2, new Runnable() { // from class: utc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b9 = b8;
                                trb trbVar2 = trbVar;
                                wn7[] wn7VarArr2 = wn7VarArr;
                                switch (b9) {
                                    case 0:
                                        new e31(wn7VarArr2[0].F, trbVar2).Q(R.raw.copy, 36, xd6.M0(2131742844, null)).k(false);
                                        break;
                                    default:
                                        new e31(wn7VarArr2[0].F, trbVar2).Q(R.raw.copy, 36, xd6.M0(2131742844, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    h55 c3 = h55.c(i3);
                    fnbVar.g(xd6.M0(2131742592, null), xd6.M0(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? 2131742598 : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? 2131742596 : 2131742597, null), null, null);
                    if ((wallettransaction.peer instanceof g55) || (!wallettransaction.pending && c3.d(wallettransaction))) {
                        context2 = context;
                        huc hucVar = new huc(context2, c3);
                        hucVar.setGravity(16);
                        hucVar.setIncludeFontPadding(false);
                        hucVar.setTextSize(1, 14.0f);
                        vsb.X(hucVar, xrb.G6, trbVar);
                        fnbVar.d(hucVar, xd6.M0(2131742589, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b9 = 1;
                            final byte b10 = 0;
                            fnbVar.k(xd6.M0(2131742846, null), zuc.n0(walletTransactionPeer.address, new Runnable() { // from class: utc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b92 = b9;
                                    trb trbVar2 = trbVar;
                                    wn7[] wn7VarArr2 = wn7VarArr;
                                    switch (b92) {
                                        case 0:
                                            new e31(wn7VarArr2[0].F, trbVar2).Q(R.raw.copy, 36, xd6.M0(2131742844, null)).k(false);
                                            break;
                                        default:
                                            new e31(wn7VarArr2[0].F, trbVar2).Q(R.raw.copy, 36, xd6.M0(2131742844, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(igcVar != null && !(!z3 && ef7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !jfc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? xd6.M0(2131742645, null) : null, new Runnable() { // from class: stc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b10;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    wn7[] wn7VarArr2 = wn7VarArr;
                                    final byte b72 = 0;
                                    switch (b62) {
                                        case 0:
                                            final byte b82 = 1;
                                            wn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vtc
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b82;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                kyc kycVar = new kyc(walletTransactionPeer4.address);
                                                                kycVar.z0(walletTransactionPeer4.domain);
                                                                S.presentFragment(kycVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new kyc(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            wn7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            wn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vtc
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b72;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                kyc kycVar = new kyc(walletTransactionPeer4.address);
                                                                kycVar.z0(walletTransactionPeer4.domain);
                                                                S.presentFragment(kycVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new kyc(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            wn7VarArr2[0].dismiss();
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
                            vsb.X(textViewArr[0], !z2 ? xrb.z6 : xrb.G6, trbVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(zuc.o0(i3, j, trbVar));
                            r11 = 0;
                            fnbVar.d(textViewArr[0], xd6.M0(2131742763, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            gn2 gn2Var = new gn2(R.drawable.wallet_gram_small, 2);
                            gn2Var.d = false;
                            gn2Var.c(hl.M(16.0f));
                            float M = hl.M(1.0f);
                            gn2Var.r = 0.0f;
                            gn2Var.s = M;
                            spannableStringBuilder3.setSpan(gn2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) xd6.M0(2131742760, null));
                            fnbVar.f(xd6.M0(2131742763, null), spannableStringBuilder3, "?", new aa7((Object) context2, (Object) trbVar, i3, abs2, (byte) 21), null);
                            r11 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            vsb.X(textViewArr[0], !z2 ? xrb.z6 : xrb.G6, trbVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(zuc.o0(i3, j, trbVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(xd6.M0(2131748525, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new gd6(hl.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r11 = 0;
                            fnbVar.d(textViewArr[0], xd6.M0(2131742763, null));
                        }
                        if (wallettransaction.date == 0) {
                            fnbVar.g(xd6.M0(2131742787, r11), xd6.Q(wallettransaction.date), r11, r11);
                            break;
                        }
                    }
                }
                context2 = context;
                walletTransactionPeer = wallettransaction.peer;
                z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                if (!z3) {
                }
                final byte b92 = 1;
                final byte b102 = 0;
                fnbVar.k(xd6.M0(2131742846, null), zuc.n0(walletTransactionPeer.address, new Runnable() { // from class: utc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b922 = b92;
                        trb trbVar2 = trbVar;
                        wn7[] wn7VarArr2 = wn7VarArr;
                        switch (b922) {
                            case 0:
                                new e31(wn7VarArr2[0].F, trbVar2).Q(R.raw.copy, 36, xd6.M0(2131742844, null)).k(false);
                                break;
                            default:
                                new e31(wn7VarArr2[0].F, trbVar2).Q(R.raw.copy, 36, xd6.M0(2131742844, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(igcVar != null && !(!z3 && ef7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !jfc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? xd6.M0(2131742645, null) : null, new Runnable() { // from class: stc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b62 = b102;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        wn7[] wn7VarArr2 = wn7VarArr;
                        final byte b72 = 0;
                        switch (b62) {
                            case 0:
                                final byte b82 = 1;
                                wn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vtc
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b82;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    kyc kycVar = new kyc(walletTransactionPeer4.address);
                                                    kycVar.z0(walletTransactionPeer4.domain);
                                                    S.presentFragment(kycVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new kyc(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                wn7VarArr2[0].dismiss();
                                break;
                            default:
                                wn7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vtc
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b72;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    kyc kycVar = new kyc(walletTransactionPeer4.address);
                                                    kycVar.z0(walletTransactionPeer4.domain);
                                                    S.presentFragment(kycVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new kyc(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                wn7VarArr2[0].dismiss();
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
