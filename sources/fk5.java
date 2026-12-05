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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk5 implements fkc {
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

    public /* synthetic */ fk5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
    /* JADX WARN: Type inference failed for: r10v10, types: [rqb] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v22, types: [java.lang.String, qqb[], x51[]] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.lang.String, qqb[], x51[]] */
    /* JADX WARN: Type inference failed for: r16v4, types: [rqb] */
    /* JADX WARN: Type inference failed for: r3v35, types: [hxc] */
    /* JADX WARN: Type inference failed for: r7v13, types: [jxc] */
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        xp7 xp7Var;
        iz0 iz0Var;
        xp7 xp7Var2;
        iz0 iz0Var2;
        int i2;
        char c;
        xp7 xp7Var3;
        iz0 iz0Var3;
        int i3;
        jxc jxcVar;
        rqb rqbVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r11;
        qz7 c2;
        ?? r14;
        xp7 xp7Var4;
        iz0 iz0Var4;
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
                yd6 yd6Var = (yd6) obj7;
                hd hdVar = (hd) viewGroup;
                hd hdVar2 = (hd) obj5;
                hd hdVar3 = (hd) obj4;
                gk5 gk5Var = (gk5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((b61) view).i(t6b.Z0(false, ag6.a0(null, null, 2131744754, ag6.E(intValue, ',')), (no2[]) obj8), true, true);
                yd6Var.g = jArr[0];
                ((td6) obj6).set(yd6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = hk5.b(i4, intValue2, 0);
                int b3 = hk5.b(i4, num.intValue(), 1);
                int b4 = hk5.b(i4, num.intValue(), 2);
                ((vn) hdVar.b).c(b2 >= 60 ? ag6.a0(null, null, 2131744978, Integer.valueOf(b2 / 60)) : ag6.a0(null, null, 2131744976, Integer.valueOf(b2)), true, true);
                ((vn) hdVar2.b).c(ag6.E(b3, ','), true, true);
                ((vn) hdVar3.b).c(ag6.E(b4, ','), true, true);
                gk5Var.f(hk5.b(i4, num.intValue(), 3), hk5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                sxc sxcVar = (sxc) view;
                TextView textView = (TextView) obj8;
                final xp7[] xp7VarArr = (xp7[]) obj7;
                final hvb hvbVar = (hvb) obj6;
                rqb rqbVar2 = (rqb) viewGroup;
                akc akcVar = (akc) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                final byte b5 = 1;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof mqc) && ((mqc) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                sxcVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(ag6.M0(2131742523, null));
                    if (z6 && (xp7Var4 = xp7VarArr[0]) != null && (iz0Var4 = xp7Var4.k1) != null) {
                        iz0Var4.setTitle(ag6.M0(2131742537, null));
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
                    if (z6 && (xp7Var = xp7VarArr[0]) != null && (iz0Var = xp7Var.k1) != null) {
                        iz0Var.setTitle(c.p("Grams", c.u(c.s(abs, false), 0.75f), 2131749253));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        jwb.X(sxcVar, z5 ? lvb.z6 : lvb.Fi, hvbVar);
                        i = i5;
                        SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                        u.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            u.setSpan(new ForegroundColorSpan(lvb.v0(z4 ? lvb.lk : lvb.G6, hvbVar)), 0, u.length(), 33);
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
                        sxcVar.setText(spannableStringBuilder);
                        CharSequence q = c.D(i).q(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? ag6.M0(2131742714, null) : fic.a(textView, ag6.M0(2131742586, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(lvb.v0(wallettransaction.failed ? lvb.p7 : lvb.n6, hvbVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(ag6.V(null, null, 2131742500, q, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(q);
                        }
                        if (z6 && (xp7Var3 = xp7VarArr[c]) != null && (iz0Var3 = xp7Var3.k1) != null) {
                            iz0Var3.setTitle(c.p("Grams", u, 2131749253));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (xp7Var2 = xp7VarArr[0]) != null && (iz0Var2 = xp7Var2.k1) != null) {
                            iz0Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? ag6.M0(2131742768, null) : wallettransaction.nft.name);
                        }
                    }
                }
                rqbVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (X1 != null && !bjc.C(X1.id)) {
                        rqbVar2.n(z ? ag6.M0(2131742587, null) : ag6.M0(2131742612, null), i, wallettransactionpeeruser.user_id, new hyb((Object) akcVar, (Object) xp7VarArr, (Object) wallettransactionpeeruser, (byte) 26), ag6.M0(2131742594, null), akcVar != null ? null : new ixc(xp7VarArr, X1, (byte) 0));
                    }
                    rqb rqbVar3 = rqbVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        rqbVar3.j(ag6.M0(2131742721, null), wallettransactionpeeruser.domain, new hyb((Object) xp7VarArr, (Object) X1, (Object) wallettransactionpeeruser, (byte) 27));
                    }
                    i3 = i;
                    rqbVar = rqbVar3;
                } else {
                    rqb rqbVar4 = rqbVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (kh7.s1(i).M0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            rqbVar4.o(z ? ag6.M0(2131742587, null) : ag6.M0(2131742612, null), i, -walletTransactionPeer2.channel_id, new hyb((Object) akcVar, (Object) xp7VarArr, (Object) walletTransactionPeer2, (byte) 28));
                        }
                        i3 = i;
                        rqbVar = rqbVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            rqbVar = rqbVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                rqbVar4.j(ag6.M0(2131742721, null), walletTransactionPeer2.domain, new Runnable() { // from class: hxc
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        xp7[] xp7VarArr2 = xp7VarArr;
                                        final byte b7 = 0;
                                        switch (b6) {
                                            case 0:
                                                final byte b8 = 1;
                                                xp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: lxc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b8;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    x1d x1dVar = new x1d(walletTransactionPeer4.address);
                                                                    x1dVar.A0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(x1dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new x1d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                xp7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                xp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: lxc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b7;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    x1d x1dVar = new x1d(walletTransactionPeer4.address);
                                                                    x1dVar.A0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(x1dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new x1d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                xp7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                rqbVar = rqbVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        rqbVar = rqbVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            rqbVar = rqbVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    rqbVar4.j(z ? ag6.M0(2131742587, null) : ag6.M0(2131742612, null), wallettransactionpeeraddress.domain, new sc((byte) 10));
                                    rqbVar = rqbVar4;
                                } else {
                                    String M0 = z ? ag6.M0(2131742587, null) : ag6.M0(2131742612, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b6 = 0;
                                    Runnable runnable = new Runnable() { // from class: jxc
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            xp7[] xp7VarArr2 = xp7VarArr;
                                            final byte b8 = 0;
                                            switch (b7) {
                                                case 0:
                                                    xp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vwc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b9 = b8;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b9) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        x1d x1dVar = new x1d(wallettransactionpeeraddress3.address);
                                                                        x1dVar.A0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(x1dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        x1d x1dVar2 = new x1d(wallettransactionpeeraddress3.address);
                                                                        x1dVar2.A0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(x1dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    xp7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    final byte b9 = 1;
                                                    xp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vwc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b92 = b9;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b92) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        x1d x1dVar = new x1d(wallettransactionpeeraddress3.address);
                                                                        x1dVar.A0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(x1dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        x1d x1dVar2 = new x1d(wallettransactionpeeraddress3.address);
                                                                        x1dVar2.A0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(x1dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    xp7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = ag6.M0(2131742594, null);
                                    if (akcVar != null) {
                                        jxcVar = null;
                                    } else {
                                        final byte b7 = 1;
                                        jxcVar = new Runnable() { // from class: jxc
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b7;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                xp7[] xp7VarArr2 = xp7VarArr;
                                                final byte b8 = 0;
                                                switch (b72) {
                                                    case 0:
                                                        xp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vwc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b8;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            x1d x1dVar = new x1d(wallettransactionpeeraddress3.address);
                                                                            x1dVar.A0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(x1dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            x1d x1dVar2 = new x1d(wallettransactionpeeraddress3.address);
                                                                            x1dVar2.A0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(x1dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        xp7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        final byte b9 = 1;
                                                        xp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vwc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b9;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            x1d x1dVar = new x1d(wallettransactionpeeraddress3.address);
                                                                            x1dVar.A0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(x1dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            x1d x1dVar2 = new x1d(wallettransactionpeeraddress3.address);
                                                                            x1dVar2.A0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(x1dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        xp7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    rqbVar4.i(M0, str, runnable, M02, jxcVar);
                                    rqbVar = rqbVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = qz7.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    rqbVar.g(ag6.M0(2131742642, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r14 = 0;
                        rqbVar.g(ag6.M0(z8 ? 2131749490 : 2131749488, null), pz7.k(j2), null, null);
                    } else {
                        r14 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        rqbVar.g(ag6.M0(2131749489, r14), pz7.l(c2.i), r14, r14);
                    }
                    if (i6 > 0) {
                        rqbVar.g(ag6.M0(2131749492, r14), ag6.Q(i6), r14, r14);
                    }
                    if (c2.k) {
                        rqbVar.g(ag6.M0(2131749494, r14), pz7.k(c2.h), r14, r14);
                    }
                    if (str2 != null) {
                        final byte b8 = 0;
                        rqbVar.k(ag6.M0(c2.m, r14), pyc.o0(str2, new Runnable() { // from class: kxc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b9 = b8;
                                hvb hvbVar2 = hvbVar;
                                xp7[] xp7VarArr2 = xp7VarArr;
                                switch (b9) {
                                    case 0:
                                        new c41(xp7VarArr2[0].E, hvbVar2).Q(R.raw.copy, 36, ag6.M0(2131742793, null)).k(false);
                                        break;
                                    default:
                                        new c41(xp7VarArr2[0].E, hvbVar2).Q(R.raw.copy, 36, ag6.M0(2131742793, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    i75 c3 = i75.c(i3);
                    rqbVar.g(ag6.M0(2131742541, null), ag6.M0(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? 2131742547 : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? 2131742545 : 2131742546, null), null, null);
                    if ((wallettransaction.peer instanceof h75) || (!wallettransaction.pending && c3.d(wallettransaction))) {
                        context2 = context;
                        xxc xxcVar = new xxc(context2, c3);
                        xxcVar.setGravity(16);
                        xxcVar.setIncludeFontPadding(false);
                        xxcVar.setTextSize(1, 14.0f);
                        jwb.X(xxcVar, lvb.G6, hvbVar);
                        rqbVar.d(xxcVar, ag6.M0(2131742538, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b9 = 1;
                            final byte b10 = 0;
                            rqbVar.k(ag6.M0(2131742795, null), pyc.o0(walletTransactionPeer.address, new Runnable() { // from class: kxc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b92 = b9;
                                    hvb hvbVar2 = hvbVar;
                                    xp7[] xp7VarArr2 = xp7VarArr;
                                    switch (b92) {
                                        case 0:
                                            new c41(xp7VarArr2[0].E, hvbVar2).Q(R.raw.copy, 36, ag6.M0(2131742793, null)).k(false);
                                            break;
                                        default:
                                            new c41(xp7VarArr2[0].E, hvbVar2).Q(R.raw.copy, 36, ag6.M0(2131742793, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(akcVar != null && !(!z3 && kh7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !bjc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? ag6.M0(2131742594, null) : null, new Runnable() { // from class: hxc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b10;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    xp7[] xp7VarArr2 = xp7VarArr;
                                    final byte b72 = 0;
                                    switch (b62) {
                                        case 0:
                                            final byte b82 = 1;
                                            xp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: lxc
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b82;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                x1d x1dVar = new x1d(walletTransactionPeer4.address);
                                                                x1dVar.A0(walletTransactionPeer4.domain);
                                                                S.presentFragment(x1dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new x1d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            xp7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            xp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: lxc
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b72;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                x1d x1dVar = new x1d(walletTransactionPeer4.address);
                                                                x1dVar.A0(walletTransactionPeer4.domain);
                                                                S.presentFragment(x1dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new x1d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            xp7VarArr2[0].dismiss();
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
                            jwb.X(textViewArr[0], !z2 ? lvb.z6 : lvb.G6, hvbVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(pyc.p0(i3, j, hvbVar));
                            r11 = 0;
                            rqbVar.d(textViewArr[0], ag6.M0(2131742712, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            no2 no2Var = new no2(R.drawable.wallet_gram_small, 2);
                            no2Var.d = false;
                            no2Var.c(pl.M(16.0f));
                            float M = pl.M(1.0f);
                            no2Var.r = 0.0f;
                            no2Var.s = M;
                            spannableStringBuilder3.setSpan(no2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) ag6.M0(2131742709, null));
                            rqbVar.f(ag6.M0(2131742712, null), spannableStringBuilder3, "?", new fc7((Object) context2, (Object) hvbVar, i3, abs2, (byte) 21), null);
                            r11 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            jwb.X(textViewArr[0], !z2 ? lvb.z6 : lvb.G6, hvbVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(pyc.p0(i3, j, hvbVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(ag6.M0(2131748522, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new jf6(pl.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r11 = 0;
                            rqbVar.d(textViewArr[0], ag6.M0(2131742712, null));
                        }
                        if (wallettransaction.date == 0) {
                            rqbVar.g(ag6.M0(2131742736, r11), ag6.Q(wallettransaction.date), r11, r11);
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
                rqbVar.k(ag6.M0(2131742795, null), pyc.o0(walletTransactionPeer.address, new Runnable() { // from class: kxc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b922 = b92;
                        hvb hvbVar2 = hvbVar;
                        xp7[] xp7VarArr2 = xp7VarArr;
                        switch (b922) {
                            case 0:
                                new c41(xp7VarArr2[0].E, hvbVar2).Q(R.raw.copy, 36, ag6.M0(2131742793, null)).k(false);
                                break;
                            default:
                                new c41(xp7VarArr2[0].E, hvbVar2).Q(R.raw.copy, 36, ag6.M0(2131742793, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(akcVar != null && !(!z3 && kh7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !bjc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? ag6.M0(2131742594, null) : null, new Runnable() { // from class: hxc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b62 = b102;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        xp7[] xp7VarArr2 = xp7VarArr;
                        final byte b72 = 0;
                        switch (b62) {
                            case 0:
                                final byte b82 = 1;
                                xp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: lxc
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b82;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    x1d x1dVar = new x1d(walletTransactionPeer4.address);
                                                    x1dVar.A0(walletTransactionPeer4.domain);
                                                    S.presentFragment(x1dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new x1d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                xp7VarArr2[0].dismiss();
                                break;
                            default:
                                xp7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: lxc
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b72;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    x1d x1dVar = new x1d(walletTransactionPeer4.address);
                                                    x1dVar.A0(walletTransactionPeer4.domain);
                                                    S.presentFragment(x1dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new x1d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                xp7VarArr2[0].dismiss();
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
