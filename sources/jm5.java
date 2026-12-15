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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm5 implements qmc {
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

    public /* synthetic */ jm5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0576, code lost:
    
        if (r1.preview == false) goto L239;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04ef  */
    /* JADX WARN: Type inference failed for: r10v9, types: [tzc] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [ctb] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13, types: [btb[], java.lang.String, k61[]] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v6, types: [btb[], java.lang.String, k61[]] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r16v4, types: [ctb] */
    /* JADX WARN: Type inference failed for: r3v34, types: [rzc] */
    @Override // qmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        ur7 ur7Var;
        sz0 sz0Var;
        ur7 ur7Var2;
        sz0 sz0Var2;
        int i2;
        char c;
        ur7 ur7Var3;
        sz0 sz0Var3;
        int i3;
        tzc tzcVar;
        ctb ctbVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r14;
        t18 c2;
        ?? r142;
        ur7 ur7Var4;
        sz0 sz0Var4;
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
                dg6 dg6Var = (dg6) obj7;
                kd kdVar = (kd) viewGroup;
                kd kdVar2 = (kd) obj5;
                kd kdVar3 = (kd) obj4;
                km5 km5Var = (km5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((o61) view).i(g9b.a1(false, fi6.a0(null, null, 2131744716, fi6.E(intValue, ',')), (ip2[]) obj8), true, true);
                dg6Var.g = jArr[0];
                ((yf6) obj6).set(dg6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = lm5.b(i4, intValue2, 0);
                int b3 = lm5.b(i4, num.intValue(), 1);
                int b4 = lm5.b(i4, num.intValue(), 2);
                ((jo) kdVar.b).c(b2 >= 60 ? fi6.a0(null, null, 2131744940, Integer.valueOf(b2 / 60)) : fi6.a0(null, null, 2131744938, Integer.valueOf(b2)), true, true);
                ((jo) kdVar2.b).c(fi6.E(b3, ','), true, true);
                ((jo) kdVar3.b).c(fi6.E(b4, ','), true, true);
                km5Var.f(lm5.b(i4, num.intValue(), 3), lm5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                c0d c0dVar = (c0d) view;
                TextView textView = (TextView) obj8;
                final ur7[] ur7VarArr = (ur7[]) obj7;
                final rxb rxbVar = (rxb) obj6;
                ctb ctbVar2 = (ctb) viewGroup;
                lmc lmcVar = (lmc) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                final byte b5 = 1;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof vsc) && ((vsc) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                c0dVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(fi6.M0(2131742481, null));
                    if (z6 && (ur7Var4 = ur7VarArr[0]) != null && (sz0Var4 = ur7Var4.k1) != null) {
                        sz0Var4.setTitle(fi6.M0(2131742495, null));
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
                    if (z6 && (ur7Var = ur7VarArr[0]) != null && (sz0Var = ur7Var.k1) != null) {
                        sz0Var.setTitle(c.p("Grams", c.u(c.s(abs, false), 0.75f), 2131749228));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        xyb.X(c0dVar, z5 ? vxb.t6 : vxb.xi, rxbVar);
                        i = i5;
                        SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                        u.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            u.setSpan(new ForegroundColorSpan(vxb.u0(z4 ? vxb.dk : vxb.A6, rxbVar)), 0, u.length(), 33);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) c.p("Grams", u, 2131749228));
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
                        c0dVar.setText(spannableStringBuilder);
                        CharSequence q = c.D(i).q(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? fi6.M0(2131742675, null) : okc.a(textView, fi6.M0(2131742547, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(vxb.u0(wallettransaction.failed ? vxb.j7 : vxb.h6, rxbVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(fi6.V(null, null, 2131742458, q, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(q);
                        }
                        if (z6 && (ur7Var3 = ur7VarArr[c]) != null && (sz0Var3 = ur7Var3.k1) != null) {
                            sz0Var3.setTitle(c.p("Grams", u, 2131749228));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (ur7Var2 = ur7VarArr[0]) != null && (sz0Var2 = ur7Var2.k1) != null) {
                            sz0Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? fi6.M0(2131742729, null) : wallettransaction.nft.name);
                        }
                    }
                }
                ctbVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                byte b6 = 10;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (X1 != null && !klc.C(X1.id)) {
                        ctbVar2.n(z ? fi6.M0(2131742548, null) : fi6.M0(2131742573, null), i, wallettransactionpeeruser.user_id, new ytb(lmcVar, ur7VarArr, wallettransactionpeeruser, (byte) 29), fi6.M0(2131742555, null), lmcVar != null ? null : new qxc(ur7VarArr, X1, b6));
                    }
                    ctb ctbVar3 = ctbVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        ctbVar3.j(fi6.M0(2131742682, null), wallettransactionpeeruser.domain, new szc(ur7VarArr, X1, wallettransactionpeeruser, (byte) 0));
                    }
                    i3 = i;
                    ctbVar = ctbVar3;
                } else {
                    ctb ctbVar4 = ctbVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (ij7.s1(i).M0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            ctbVar4.o(z ? fi6.M0(2131742548, null) : fi6.M0(2131742573, null), i, -walletTransactionPeer2.channel_id, new szc(lmcVar, ur7VarArr, walletTransactionPeer2));
                        }
                        i3 = i;
                        ctbVar = ctbVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            ctbVar = ctbVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                ctbVar4.j(fi6.M0(2131742682, null), walletTransactionPeer2.domain, new Runnable() { // from class: rzc
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        ur7[] ur7VarArr2 = ur7VarArr;
                                        final byte b8 = 0;
                                        switch (b7) {
                                            case 0:
                                                final byte b9 = 1;
                                                ur7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vzc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b10 = b9;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b10) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    j4d j4dVar = new j4d(walletTransactionPeer4.address);
                                                                    j4dVar.B0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(j4dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new j4d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                ur7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                ur7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vzc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b10 = b8;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b10) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    j4d j4dVar = new j4d(walletTransactionPeer4.address);
                                                                    j4dVar.B0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(j4dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new j4d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                ur7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                ctbVar = ctbVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        ctbVar = ctbVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            ctbVar = ctbVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    ctbVar4.j(z ? fi6.M0(2131742548, null) : fi6.M0(2131742573, null), wallettransactionpeeraddress.domain, new vc((byte) 10));
                                    ctbVar = ctbVar4;
                                } else {
                                    String M0 = z ? fi6.M0(2131742548, null) : fi6.M0(2131742573, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b7 = 0;
                                    Runnable runnable = new Runnable() { // from class: tzc
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            ur7[] ur7VarArr2 = ur7VarArr;
                                            final byte b9 = 0;
                                            switch (b8) {
                                                case 0:
                                                    ur7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fzc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b10 = b9;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b10) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        j4d j4dVar = new j4d(wallettransactionpeeraddress3.address);
                                                                        j4dVar.B0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(j4dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        j4d j4dVar2 = new j4d(wallettransactionpeeraddress3.address);
                                                                        j4dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(j4dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    ur7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    final byte b10 = 1;
                                                    ur7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fzc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b102 = b10;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b102) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        j4d j4dVar = new j4d(wallettransactionpeeraddress3.address);
                                                                        j4dVar.B0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(j4dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        j4d j4dVar2 = new j4d(wallettransactionpeeraddress3.address);
                                                                        j4dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(j4dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    ur7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = fi6.M0(2131742555, null);
                                    if (lmcVar != null) {
                                        tzcVar = null;
                                    } else {
                                        final byte b8 = 1;
                                        tzcVar = new Runnable() { // from class: tzc
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b82 = b8;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                ur7[] ur7VarArr2 = ur7VarArr;
                                                final byte b9 = 0;
                                                switch (b82) {
                                                    case 0:
                                                        ur7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fzc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b102 = b9;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b102) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            j4d j4dVar = new j4d(wallettransactionpeeraddress3.address);
                                                                            j4dVar.B0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(j4dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            j4d j4dVar2 = new j4d(wallettransactionpeeraddress3.address);
                                                                            j4dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(j4dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        ur7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        final byte b10 = 1;
                                                        ur7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fzc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b102 = b10;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b102) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            j4d j4dVar = new j4d(wallettransactionpeeraddress3.address);
                                                                            j4dVar.B0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(j4dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            j4d j4dVar2 = new j4d(wallettransactionpeeraddress3.address);
                                                                            j4dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(j4dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        ur7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    ctbVar4.i(M0, str, runnable, M02, tzcVar);
                                    ctbVar = ctbVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = t18.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    ctbVar.g(fi6.M0(2131742603, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r142 = 0;
                        ctbVar.g(fi6.M0(z8 ? 2131749465 : 2131749463, null), s18.l(j2), null, null);
                    } else {
                        r142 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        ctbVar.g(fi6.M0(2131749464, r142), s18.m(c2.i), r142, r142);
                    }
                    if (i6 > 0) {
                        ctbVar.g(fi6.M0(2131749467, r142), fi6.Q(i6), r142, r142);
                    }
                    if (c2.k) {
                        ctbVar.g(fi6.M0(2131749469, r142), s18.l(c2.h), r142, r142);
                    }
                    if (str2 != null) {
                        final byte b9 = 0;
                        ctbVar.k(fi6.M0(c2.m, r142), z0d.p0(str2, new Runnable() { // from class: uzc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b10 = b9;
                                rxb rxbVar2 = rxbVar;
                                ur7[] ur7VarArr2 = ur7VarArr;
                                switch (b10) {
                                    case 0:
                                        new m41(ur7VarArr2[0].E, rxbVar2).Q(R.raw.copy, 36, fi6.M0(2131742754, null)).k(false);
                                        break;
                                    default:
                                        new m41(ur7VarArr2[0].E, rxbVar2).Q(R.raw.copy, 36, fi6.M0(2131742754, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    j95 c3 = j95.c(i3);
                    ctbVar.g(fi6.M0(2131742499, null), fi6.M0(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? 2131742508 : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? 2131742506 : 2131742507, null), null, null);
                    if ((wallettransaction.peer instanceof i95) || (!wallettransaction.pending && c3.d(wallettransaction))) {
                        context2 = context;
                        h0d h0dVar = new h0d(context2, c3);
                        h0dVar.setGravity(16);
                        h0dVar.setIncludeFontPadding(false);
                        h0dVar.setTextSize(1, 14.0f);
                        xyb.X(h0dVar, vxb.A6, rxbVar);
                        ctbVar.d(h0dVar, fi6.M0(2131742496, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b10 = 1;
                            final byte b11 = 0;
                            ctbVar.k(fi6.M0(2131742756, null), z0d.p0(walletTransactionPeer.address, new Runnable() { // from class: uzc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b102 = b10;
                                    rxb rxbVar2 = rxbVar;
                                    ur7[] ur7VarArr2 = ur7VarArr;
                                    switch (b102) {
                                        case 0:
                                            new m41(ur7VarArr2[0].E, rxbVar2).Q(R.raw.copy, 36, fi6.M0(2131742754, null)).k(false);
                                            break;
                                        default:
                                            new m41(ur7VarArr2[0].E, rxbVar2).Q(R.raw.copy, 36, fi6.M0(2131742754, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(lmcVar != null && !(!z3 && ij7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !klc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? fi6.M0(2131742555, null) : null, new Runnable() { // from class: rzc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b72 = b11;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    ur7[] ur7VarArr2 = ur7VarArr;
                                    final byte b82 = 0;
                                    switch (b72) {
                                        case 0:
                                            final byte b92 = 1;
                                            ur7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vzc
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b102 = b92;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b102) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                j4d j4dVar = new j4d(walletTransactionPeer4.address);
                                                                j4dVar.B0(walletTransactionPeer4.domain);
                                                                S.presentFragment(j4dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new j4d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            ur7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            ur7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vzc
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b102 = b82;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b102) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                j4d j4dVar = new j4d(walletTransactionPeer4.address);
                                                                j4dVar.B0(walletTransactionPeer4.domain);
                                                                S.presentFragment(j4dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new j4d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            ur7VarArr2[0].dismiss();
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
                            xyb.X(textViewArr[0], !z2 ? vxb.t6 : vxb.A6, rxbVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(z0d.q0(i3, j, rxbVar));
                            r14 = 0;
                            ctbVar.d(textViewArr[0], fi6.M0(2131742673, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            ip2 ip2Var = new ip2(R.drawable.wallet_gram_small, 2);
                            ip2Var.d = false;
                            ip2Var.c(bm.M(16.0f));
                            float M = bm.M(1.0f);
                            ip2Var.r = 0.0f;
                            ip2Var.s = M;
                            spannableStringBuilder3.setSpan(ip2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) fi6.M0(2131742670, null));
                            ctbVar.f(fi6.M0(2131742673, null), spannableStringBuilder3, "?", new de7((Object) context2, (Object) rxbVar, i3, abs2, (byte) 21), null);
                            r14 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            xyb.X(textViewArr[0], !z2 ? vxb.t6 : vxb.A6, rxbVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(z0d.q0(i3, j, rxbVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(fi6.M0(2131748497, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new oh6(bm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r14 = 0;
                            ctbVar.d(textViewArr[0], fi6.M0(2131742673, null));
                        }
                        if (wallettransaction.date == 0) {
                            ctbVar.g(fi6.M0(2131742697, r14), fi6.Q(wallettransaction.date), r14, r14);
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
                ctbVar.k(fi6.M0(2131742756, null), z0d.p0(walletTransactionPeer.address, new Runnable() { // from class: uzc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b1022 = b102;
                        rxb rxbVar2 = rxbVar;
                        ur7[] ur7VarArr2 = ur7VarArr;
                        switch (b1022) {
                            case 0:
                                new m41(ur7VarArr2[0].E, rxbVar2).Q(R.raw.copy, 36, fi6.M0(2131742754, null)).k(false);
                                break;
                            default:
                                new m41(ur7VarArr2[0].E, rxbVar2).Q(R.raw.copy, 36, fi6.M0(2131742754, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(lmcVar != null && !(!z3 && ij7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !klc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? fi6.M0(2131742555, null) : null, new Runnable() { // from class: rzc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b72 = b112;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        ur7[] ur7VarArr2 = ur7VarArr;
                        final byte b82 = 0;
                        switch (b72) {
                            case 0:
                                final byte b92 = 1;
                                ur7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vzc
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1022 = b92;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1022) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    j4d j4dVar = new j4d(walletTransactionPeer4.address);
                                                    j4dVar.B0(walletTransactionPeer4.domain);
                                                    S.presentFragment(j4dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new j4d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                ur7VarArr2[0].dismiss();
                                break;
                            default:
                                ur7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vzc
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1022 = b82;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1022) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    j4d j4dVar = new j4d(walletTransactionPeer4.address);
                                                    j4dVar.B0(walletTransactionPeer4.domain);
                                                    S.presentFragment(j4dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new j4d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                ur7VarArr2[0].dismiss();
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
