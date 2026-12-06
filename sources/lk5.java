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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk5 implements mkc {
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

    public /* synthetic */ lk5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
    
        if (r1.preview == false) goto L237;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04f2  */
    /* JADX WARN: Type inference failed for: r10v10, types: [zqb] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v22, types: [c61[], java.lang.String, yqb[]] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [c61[], java.lang.String, yqb[]] */
    /* JADX WARN: Type inference failed for: r16v4, types: [zqb] */
    /* JADX WARN: Type inference failed for: r3v35, types: [oxc] */
    /* JADX WARN: Type inference failed for: r7v13, types: [qxc] */
    @Override // mkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        dq7 dq7Var;
        nz0 nz0Var;
        dq7 dq7Var2;
        nz0 nz0Var2;
        int i2;
        char c;
        dq7 dq7Var3;
        nz0 nz0Var3;
        int i3;
        qxc qxcVar;
        zqb zqbVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r11;
        xz7 c2;
        ?? r14;
        dq7 dq7Var4;
        nz0 nz0Var4;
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
                de6 de6Var = (de6) obj7;
                ld ldVar = (ld) viewGroup;
                ld ldVar2 = (ld) obj5;
                ld ldVar3 = (ld) obj4;
                mk5 mk5Var = (mk5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((g61) view).i(c7b.Z0(false, fg6.a0(null, null, 2131744755, fg6.E(intValue, ',')), (ro2[]) obj8), true, true);
                de6Var.g = jArr[0];
                ((yd6) obj6).set(de6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = nk5.b(i4, intValue2, 0);
                int b3 = nk5.b(i4, num.intValue(), 1);
                int b4 = nk5.b(i4, num.intValue(), 2);
                ((ao) ldVar.b).c(b2 >= 60 ? fg6.a0(null, null, 2131744979, Integer.valueOf(b2 / 60)) : fg6.a0(null, null, 2131744977, Integer.valueOf(b2)), true, true);
                ((ao) ldVar2.b).c(fg6.E(b3, ','), true, true);
                ((ao) ldVar3.b).c(fg6.E(b4, ','), true, true);
                mk5Var.f(nk5.b(i4, num.intValue(), 3), nk5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                zxc zxcVar = (zxc) view;
                TextView textView = (TextView) obj8;
                final dq7[] dq7VarArr = (dq7[]) obj7;
                final nvb nvbVar = (nvb) obj6;
                zqb zqbVar2 = (zqb) viewGroup;
                hkc hkcVar = (hkc) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                final byte b5 = 1;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof tqc) && ((tqc) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                zxcVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(fg6.M0(2131742524, null));
                    if (z6 && (dq7Var4 = dq7VarArr[0]) != null && (nz0Var4 = dq7Var4.k1) != null) {
                        nz0Var4.setTitle(fg6.M0(2131742538, null));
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
                    if (z6 && (dq7Var = dq7VarArr[0]) != null && (nz0Var = dq7Var.k1) != null) {
                        nz0Var.setTitle(c.p("Grams", c.u(c.s(abs, false), 0.75f), 2131749254));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        qwb.X(zxcVar, z5 ? svb.z6 : svb.Di, nvbVar);
                        i = i5;
                        SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                        u.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            u.setSpan(new ForegroundColorSpan(svb.w0(z4 ? svb.jk : svb.G6, nvbVar)), 0, u.length(), 33);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) c.p("Grams", u, 2131749254));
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
                        zxcVar.setText(spannableStringBuilder);
                        CharSequence q = c.D(i).q(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? fg6.M0(2131742715, null) : mic.a(textView, fg6.M0(2131742587, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(svb.w0(wallettransaction.failed ? svb.p7 : svb.n6, nvbVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(fg6.V(null, null, 2131742501, q, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(q);
                        }
                        if (z6 && (dq7Var3 = dq7VarArr[c]) != null && (nz0Var3 = dq7Var3.k1) != null) {
                            nz0Var3.setTitle(c.p("Grams", u, 2131749254));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (dq7Var2 = dq7VarArr[0]) != null && (nz0Var2 = dq7Var2.k1) != null) {
                            nz0Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? fg6.M0(2131742769, null) : wallettransaction.nft.name);
                        }
                    }
                }
                zqbVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (X1 != null && !ijc.C(X1.id)) {
                        zqbVar2.n(z ? fg6.M0(2131742588, null) : fg6.M0(2131742613, null), i, wallettransactionpeeruser.user_id, new oyb((Object) hkcVar, (Object) dq7VarArr, (Object) wallettransactionpeeruser, (byte) 26), fg6.M0(2131742595, null), hkcVar != null ? null : new pxc(dq7VarArr, X1, (byte) 0));
                    }
                    zqb zqbVar3 = zqbVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        zqbVar3.j(fg6.M0(2131742722, null), wallettransactionpeeruser.domain, new oyb((Object) dq7VarArr, (Object) X1, (Object) wallettransactionpeeruser, (byte) 27));
                    }
                    i3 = i;
                    zqbVar = zqbVar3;
                } else {
                    zqb zqbVar4 = zqbVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (qh7.s1(i).M0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            zqbVar4.o(z ? fg6.M0(2131742588, null) : fg6.M0(2131742613, null), i, -walletTransactionPeer2.channel_id, new oyb((Object) hkcVar, (Object) dq7VarArr, (Object) walletTransactionPeer2, (byte) 28));
                        }
                        i3 = i;
                        zqbVar = zqbVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            zqbVar = zqbVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                zqbVar4.j(fg6.M0(2131742722, null), walletTransactionPeer2.domain, new Runnable() { // from class: oxc
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        dq7[] dq7VarArr2 = dq7VarArr;
                                        final byte b7 = 0;
                                        switch (b6) {
                                            case 0:
                                                final byte b8 = 1;
                                                dq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: sxc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b8;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    e2d e2dVar = new e2d(walletTransactionPeer4.address);
                                                                    e2dVar.A0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(e2dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new e2d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                dq7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                dq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: sxc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b7;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    e2d e2dVar = new e2d(walletTransactionPeer4.address);
                                                                    e2dVar.A0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(e2dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new e2d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                dq7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                zqbVar = zqbVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        zqbVar = zqbVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            zqbVar = zqbVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    zqbVar4.j(z ? fg6.M0(2131742588, null) : fg6.M0(2131742613, null), wallettransactionpeeraddress.domain, new uc((byte) 10));
                                    zqbVar = zqbVar4;
                                } else {
                                    String M0 = z ? fg6.M0(2131742588, null) : fg6.M0(2131742613, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b6 = 0;
                                    Runnable runnable = new Runnable() { // from class: qxc
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            dq7[] dq7VarArr2 = dq7VarArr;
                                            final byte b8 = 0;
                                            switch (b7) {
                                                case 0:
                                                    dq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cxc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b9 = b8;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b9) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        e2d e2dVar = new e2d(wallettransactionpeeraddress3.address);
                                                                        e2dVar.A0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(e2dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        e2d e2dVar2 = new e2d(wallettransactionpeeraddress3.address);
                                                                        e2dVar2.A0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(e2dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    dq7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    final byte b9 = 1;
                                                    dq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cxc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b92 = b9;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b92) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        e2d e2dVar = new e2d(wallettransactionpeeraddress3.address);
                                                                        e2dVar.A0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(e2dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        e2d e2dVar2 = new e2d(wallettransactionpeeraddress3.address);
                                                                        e2dVar2.A0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(e2dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    dq7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = fg6.M0(2131742595, null);
                                    if (hkcVar != null) {
                                        qxcVar = null;
                                    } else {
                                        final byte b7 = 1;
                                        qxcVar = new Runnable() { // from class: qxc
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b7;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                dq7[] dq7VarArr2 = dq7VarArr;
                                                final byte b8 = 0;
                                                switch (b72) {
                                                    case 0:
                                                        dq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cxc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b8;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            e2d e2dVar = new e2d(wallettransactionpeeraddress3.address);
                                                                            e2dVar.A0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(e2dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            e2d e2dVar2 = new e2d(wallettransactionpeeraddress3.address);
                                                                            e2dVar2.A0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(e2dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        dq7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        final byte b9 = 1;
                                                        dq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cxc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b9;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            e2d e2dVar = new e2d(wallettransactionpeeraddress3.address);
                                                                            e2dVar.A0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(e2dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            e2d e2dVar2 = new e2d(wallettransactionpeeraddress3.address);
                                                                            e2dVar2.A0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(e2dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        dq7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    zqbVar4.i(M0, str, runnable, M02, qxcVar);
                                    zqbVar = zqbVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = xz7.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    zqbVar.g(fg6.M0(2131742643, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r14 = 0;
                        zqbVar.g(fg6.M0(z8 ? 2131749491 : 2131749489, null), wz7.k(j2), null, null);
                    } else {
                        r14 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        zqbVar.g(fg6.M0(2131749490, r14), wz7.l(c2.i), r14, r14);
                    }
                    if (i6 > 0) {
                        zqbVar.g(fg6.M0(2131749493, r14), fg6.Q(i6), r14, r14);
                    }
                    if (c2.k) {
                        zqbVar.g(fg6.M0(2131749495, r14), wz7.k(c2.h), r14, r14);
                    }
                    if (str2 != null) {
                        final byte b8 = 0;
                        zqbVar.k(fg6.M0(c2.m, r14), wyc.o0(str2, new Runnable() { // from class: rxc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b9 = b8;
                                nvb nvbVar2 = nvbVar;
                                dq7[] dq7VarArr2 = dq7VarArr;
                                switch (b9) {
                                    case 0:
                                        new h41(dq7VarArr2[0].E, nvbVar2).Q(R.raw.copy, 36, fg6.M0(2131742794, null)).k(false);
                                        break;
                                    default:
                                        new h41(dq7VarArr2[0].E, nvbVar2).Q(R.raw.copy, 36, fg6.M0(2131742794, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    o75 c3 = o75.c(i3);
                    zqbVar.g(fg6.M0(2131742542, null), fg6.M0(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? 2131742548 : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? 2131742546 : 2131742547, null), null, null);
                    if ((wallettransaction.peer instanceof n75) || (!wallettransaction.pending && c3.d(wallettransaction))) {
                        context2 = context;
                        eyc eycVar = new eyc(context2, c3);
                        eycVar.setGravity(16);
                        eycVar.setIncludeFontPadding(false);
                        eycVar.setTextSize(1, 14.0f);
                        qwb.X(eycVar, svb.G6, nvbVar);
                        zqbVar.d(eycVar, fg6.M0(2131742539, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b9 = 1;
                            final byte b10 = 0;
                            zqbVar.k(fg6.M0(2131742796, null), wyc.o0(walletTransactionPeer.address, new Runnable() { // from class: rxc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b92 = b9;
                                    nvb nvbVar2 = nvbVar;
                                    dq7[] dq7VarArr2 = dq7VarArr;
                                    switch (b92) {
                                        case 0:
                                            new h41(dq7VarArr2[0].E, nvbVar2).Q(R.raw.copy, 36, fg6.M0(2131742794, null)).k(false);
                                            break;
                                        default:
                                            new h41(dq7VarArr2[0].E, nvbVar2).Q(R.raw.copy, 36, fg6.M0(2131742794, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(hkcVar != null && !(!z3 && qh7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !ijc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? fg6.M0(2131742595, null) : null, new Runnable() { // from class: oxc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b10;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    dq7[] dq7VarArr2 = dq7VarArr;
                                    final byte b72 = 0;
                                    switch (b62) {
                                        case 0:
                                            final byte b82 = 1;
                                            dq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: sxc
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b82;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                e2d e2dVar = new e2d(walletTransactionPeer4.address);
                                                                e2dVar.A0(walletTransactionPeer4.domain);
                                                                S.presentFragment(e2dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new e2d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            dq7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            dq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: sxc
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b72;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                e2d e2dVar = new e2d(walletTransactionPeer4.address);
                                                                e2dVar.A0(walletTransactionPeer4.domain);
                                                                S.presentFragment(e2dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new e2d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            dq7VarArr2[0].dismiss();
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
                            qwb.X(textViewArr[0], !z2 ? svb.z6 : svb.G6, nvbVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(wyc.p0(i3, j, nvbVar));
                            r11 = 0;
                            zqbVar.d(textViewArr[0], fg6.M0(2131742713, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            ro2 ro2Var = new ro2(R.drawable.wallet_gram_small, 2);
                            ro2Var.d = false;
                            ro2Var.c(ul.M(16.0f));
                            float M = ul.M(1.0f);
                            ro2Var.r = 0.0f;
                            ro2Var.s = M;
                            spannableStringBuilder3.setSpan(ro2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) fg6.M0(2131742710, null));
                            zqbVar.f(fg6.M0(2131742713, null), spannableStringBuilder3, "?", new nc7((Object) context2, (Object) nvbVar, i3, abs2, (byte) 21), null);
                            r11 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            qwb.X(textViewArr[0], !z2 ? svb.z6 : svb.G6, nvbVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(wyc.p0(i3, j, nvbVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(fg6.M0(2131748523, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new of6(ul.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r11 = 0;
                            zqbVar.d(textViewArr[0], fg6.M0(2131742713, null));
                        }
                        if (wallettransaction.date == 0) {
                            zqbVar.g(fg6.M0(2131742737, r11), fg6.Q(wallettransaction.date), r11, r11);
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
                zqbVar.k(fg6.M0(2131742796, null), wyc.o0(walletTransactionPeer.address, new Runnable() { // from class: rxc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b922 = b92;
                        nvb nvbVar2 = nvbVar;
                        dq7[] dq7VarArr2 = dq7VarArr;
                        switch (b922) {
                            case 0:
                                new h41(dq7VarArr2[0].E, nvbVar2).Q(R.raw.copy, 36, fg6.M0(2131742794, null)).k(false);
                                break;
                            default:
                                new h41(dq7VarArr2[0].E, nvbVar2).Q(R.raw.copy, 36, fg6.M0(2131742794, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(hkcVar != null && !(!z3 && qh7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !ijc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? fg6.M0(2131742595, null) : null, new Runnable() { // from class: oxc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b62 = b102;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        dq7[] dq7VarArr2 = dq7VarArr;
                        final byte b72 = 0;
                        switch (b62) {
                            case 0:
                                final byte b82 = 1;
                                dq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: sxc
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b82;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    e2d e2dVar = new e2d(walletTransactionPeer4.address);
                                                    e2dVar.A0(walletTransactionPeer4.domain);
                                                    S.presentFragment(e2dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new e2d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                dq7VarArr2[0].dismiss();
                                break;
                            default:
                                dq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: sxc
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b72;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    e2d e2dVar = new e2d(walletTransactionPeer4.address);
                                                    e2dVar.A0(walletTransactionPeer4.domain);
                                                    S.presentFragment(e2dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new e2d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                dq7VarArr2[0].dismiss();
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
