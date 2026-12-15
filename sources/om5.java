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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class om5 implements cnc {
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

    public /* synthetic */ om5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0577, code lost:
    
        if (r1.preview == false) goto L237;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04f0  */
    /* JADX WARN: Type inference failed for: r10v10, types: [ptb] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v22, types: [java.lang.String, k61[], otb[]] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.lang.String, k61[], otb[]] */
    /* JADX WARN: Type inference failed for: r16v4, types: [ptb] */
    /* JADX WARN: Type inference failed for: r3v35, types: [e0d] */
    /* JADX WARN: Type inference failed for: r7v13, types: [g0d] */
    @Override // cnc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        as7 as7Var;
        sz0 sz0Var;
        as7 as7Var2;
        sz0 sz0Var2;
        int i2;
        char c;
        as7 as7Var3;
        sz0 sz0Var3;
        int i3;
        g0d g0dVar;
        ptb ptbVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r11;
        z18 c2;
        ?? r14;
        as7 as7Var4;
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
                ig6 ig6Var = (ig6) obj7;
                kd kdVar = (kd) viewGroup;
                kd kdVar2 = (kd) obj5;
                kd kdVar3 = (kd) obj4;
                pm5 pm5Var = (pm5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((o61) view).i(m9b.a1(false, ki6.a0(null, null, 2131744716, ki6.E(intValue, ',')), (ip2[]) obj8), true, true);
                ig6Var.g = jArr[0];
                ((dg6) obj6).set(ig6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = qm5.b(i4, intValue2, 0);
                int b3 = qm5.b(i4, num.intValue(), 1);
                int b4 = qm5.b(i4, num.intValue(), 2);
                ((jo) kdVar.b).c(b2 >= 60 ? ki6.a0(null, null, 2131744940, Integer.valueOf(b2 / 60)) : ki6.a0(null, null, 2131744938, Integer.valueOf(b2)), true, true);
                ((jo) kdVar2.b).c(ki6.E(b3, ','), true, true);
                ((jo) kdVar3.b).c(ki6.E(b4, ','), true, true);
                pm5Var.f(qm5.b(i4, num.intValue(), 3), qm5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                p0d p0dVar = (p0d) view;
                TextView textView = (TextView) obj8;
                final as7[] as7VarArr = (as7[]) obj7;
                final cyb cybVar = (cyb) obj6;
                ptb ptbVar2 = (ptb) viewGroup;
                xmc xmcVar = (xmc) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                final byte b5 = 1;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof htc) && ((htc) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                p0dVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(ki6.M0(2131742481, null));
                    if (z6 && (as7Var4 = as7VarArr[0]) != null && (sz0Var4 = as7Var4.k1) != null) {
                        sz0Var4.setTitle(ki6.M0(2131742495, null));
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
                    if (z6 && (as7Var = as7VarArr[0]) != null && (sz0Var = as7Var.k1) != null) {
                        sz0Var.setTitle(c.p("Grams", c.u(c.s(abs, false), 0.75f), 2131749228));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        izb.X(p0dVar, z5 ? gyb.t6 : gyb.xi, cybVar);
                        i = i5;
                        SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                        u.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            u.setSpan(new ForegroundColorSpan(gyb.u0(z4 ? gyb.dk : gyb.A6, cybVar)), 0, u.length(), 33);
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
                        p0dVar.setText(spannableStringBuilder);
                        CharSequence q = c.D(i).q(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? ki6.M0(2131742675, null) : zkc.a(textView, ki6.M0(2131742547, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(gyb.u0(wallettransaction.failed ? gyb.j7 : gyb.h6, cybVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(ki6.V(null, null, 2131742458, q, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(q);
                        }
                        if (z6 && (as7Var3 = as7VarArr[c]) != null && (sz0Var3 = as7Var3.k1) != null) {
                            sz0Var3.setTitle(c.p("Grams", u, 2131749228));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (as7Var2 = as7VarArr[0]) != null && (sz0Var2 = as7Var2.k1) != null) {
                            sz0Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? ki6.M0(2131742729, null) : wallettransaction.nft.name);
                        }
                    }
                }
                ptbVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (X1 != null && !wlc.C(X1.id)) {
                        ptbVar2.n(z ? ki6.M0(2131742548, null) : ki6.M0(2131742573, null), i, wallettransactionpeeruser.user_id, new jub(xmcVar, as7VarArr, wallettransactionpeeruser, (byte) 29), ki6.M0(2131742555, null), xmcVar != null ? null : new kwc(as7VarArr, X1, (byte) 11));
                    }
                    ptb ptbVar3 = ptbVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        ptbVar3.j(ki6.M0(2131742682, null), wallettransactionpeeruser.domain, new f0d(as7VarArr, X1, wallettransactionpeeruser, (byte) 0));
                    }
                    i3 = i;
                    ptbVar = ptbVar3;
                } else {
                    ptb ptbVar4 = ptbVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (oj7.s1(i).M0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            ptbVar4.o(z ? ki6.M0(2131742548, null) : ki6.M0(2131742573, null), i, -walletTransactionPeer2.channel_id, new f0d(xmcVar, as7VarArr, walletTransactionPeer2));
                        }
                        i3 = i;
                        ptbVar = ptbVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            ptbVar = ptbVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                ptbVar4.j(ki6.M0(2131742682, null), walletTransactionPeer2.domain, new Runnable() { // from class: e0d
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        as7[] as7VarArr2 = as7VarArr;
                                        final byte b7 = 0;
                                        switch (b6) {
                                            case 0:
                                                final byte b8 = 1;
                                                as7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i0d
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b8;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    x4d x4dVar = new x4d(walletTransactionPeer4.address);
                                                                    x4dVar.B0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(x4dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new x4d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                as7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                as7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i0d
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b7;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    x4d x4dVar = new x4d(walletTransactionPeer4.address);
                                                                    x4dVar.B0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(x4dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new x4d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                as7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                ptbVar = ptbVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        ptbVar = ptbVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            ptbVar = ptbVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    ptbVar4.j(z ? ki6.M0(2131742548, null) : ki6.M0(2131742573, null), wallettransactionpeeraddress.domain, new vc((byte) 10));
                                    ptbVar = ptbVar4;
                                } else {
                                    String M0 = z ? ki6.M0(2131742548, null) : ki6.M0(2131742573, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b6 = 0;
                                    Runnable runnable = new Runnable() { // from class: g0d
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            as7[] as7VarArr2 = as7VarArr;
                                            final byte b8 = 0;
                                            switch (b7) {
                                                case 0:
                                                    as7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: szc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b9 = b8;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b9) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        x4d x4dVar = new x4d(wallettransactionpeeraddress3.address);
                                                                        x4dVar.B0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(x4dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        x4d x4dVar2 = new x4d(wallettransactionpeeraddress3.address);
                                                                        x4dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(x4dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    as7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    final byte b9 = 1;
                                                    as7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: szc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b92 = b9;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b92) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        x4d x4dVar = new x4d(wallettransactionpeeraddress3.address);
                                                                        x4dVar.B0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(x4dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        x4d x4dVar2 = new x4d(wallettransactionpeeraddress3.address);
                                                                        x4dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(x4dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    as7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = ki6.M0(2131742555, null);
                                    if (xmcVar != null) {
                                        g0dVar = null;
                                    } else {
                                        final byte b7 = 1;
                                        g0dVar = new Runnable() { // from class: g0d
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b7;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                as7[] as7VarArr2 = as7VarArr;
                                                final byte b8 = 0;
                                                switch (b72) {
                                                    case 0:
                                                        as7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: szc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b8;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            x4d x4dVar = new x4d(wallettransactionpeeraddress3.address);
                                                                            x4dVar.B0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(x4dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            x4d x4dVar2 = new x4d(wallettransactionpeeraddress3.address);
                                                                            x4dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(x4dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        as7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        final byte b9 = 1;
                                                        as7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: szc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b9;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            x4d x4dVar = new x4d(wallettransactionpeeraddress3.address);
                                                                            x4dVar.B0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(x4dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            x4d x4dVar2 = new x4d(wallettransactionpeeraddress3.address);
                                                                            x4dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(x4dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        as7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    ptbVar4.i(M0, str, runnable, M02, g0dVar);
                                    ptbVar = ptbVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = z18.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    ptbVar.g(ki6.M0(2131742603, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r14 = 0;
                        ptbVar.g(ki6.M0(z8 ? 2131749465 : 2131749463, null), y18.l(j2), null, null);
                    } else {
                        r14 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        ptbVar.g(ki6.M0(2131749464, r14), y18.m(c2.i), r14, r14);
                    }
                    if (i6 > 0) {
                        ptbVar.g(ki6.M0(2131749467, r14), ki6.Q(i6), r14, r14);
                    }
                    if (c2.k) {
                        ptbVar.g(ki6.M0(2131749469, r14), y18.l(c2.h), r14, r14);
                    }
                    if (str2 != null) {
                        final byte b8 = 0;
                        ptbVar.k(ki6.M0(c2.m, r14), m1d.p0(str2, new Runnable() { // from class: h0d
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b9 = b8;
                                cyb cybVar2 = cybVar;
                                as7[] as7VarArr2 = as7VarArr;
                                switch (b9) {
                                    case 0:
                                        new m41(as7VarArr2[0].E, cybVar2).Q(R.raw.copy, 36, ki6.M0(2131742754, null)).k(false);
                                        break;
                                    default:
                                        new m41(as7VarArr2[0].E, cybVar2).Q(R.raw.copy, 36, ki6.M0(2131742754, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    o95 c3 = o95.c(i3);
                    ptbVar.g(ki6.M0(2131742499, null), ki6.M0(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? 2131742508 : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? 2131742506 : 2131742507, null), null, null);
                    if ((wallettransaction.peer instanceof n95) || (!wallettransaction.pending && c3.d(wallettransaction))) {
                        context2 = context;
                        u0d u0dVar = new u0d(context2, c3);
                        u0dVar.setGravity(16);
                        u0dVar.setIncludeFontPadding(false);
                        u0dVar.setTextSize(1, 14.0f);
                        izb.X(u0dVar, gyb.A6, cybVar);
                        ptbVar.d(u0dVar, ki6.M0(2131742496, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b9 = 1;
                            final byte b10 = 0;
                            ptbVar.k(ki6.M0(2131742756, null), m1d.p0(walletTransactionPeer.address, new Runnable() { // from class: h0d
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b92 = b9;
                                    cyb cybVar2 = cybVar;
                                    as7[] as7VarArr2 = as7VarArr;
                                    switch (b92) {
                                        case 0:
                                            new m41(as7VarArr2[0].E, cybVar2).Q(R.raw.copy, 36, ki6.M0(2131742754, null)).k(false);
                                            break;
                                        default:
                                            new m41(as7VarArr2[0].E, cybVar2).Q(R.raw.copy, 36, ki6.M0(2131742754, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(xmcVar != null && !(!z3 && oj7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !wlc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? ki6.M0(2131742555, null) : null, new Runnable() { // from class: e0d
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b10;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    as7[] as7VarArr2 = as7VarArr;
                                    final byte b72 = 0;
                                    switch (b62) {
                                        case 0:
                                            final byte b82 = 1;
                                            as7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i0d
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b82;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                x4d x4dVar = new x4d(walletTransactionPeer4.address);
                                                                x4dVar.B0(walletTransactionPeer4.domain);
                                                                S.presentFragment(x4dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new x4d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            as7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            as7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i0d
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b72;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                x4d x4dVar = new x4d(walletTransactionPeer4.address);
                                                                x4dVar.B0(walletTransactionPeer4.domain);
                                                                S.presentFragment(x4dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new x4d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            as7VarArr2[0].dismiss();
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
                            izb.X(textViewArr[0], !z2 ? gyb.t6 : gyb.A6, cybVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(m1d.q0(i3, j, cybVar));
                            r11 = 0;
                            ptbVar.d(textViewArr[0], ki6.M0(2131742673, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            ip2 ip2Var = new ip2(R.drawable.wallet_gram_small, 2);
                            ip2Var.d = false;
                            ip2Var.c(bm.M(16.0f));
                            float M = bm.M(1.0f);
                            ip2Var.r = 0.0f;
                            ip2Var.s = M;
                            spannableStringBuilder3.setSpan(ip2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) ki6.M0(2131742670, null));
                            ptbVar.f(ki6.M0(2131742673, null), spannableStringBuilder3, "?", new je7((Object) context2, (Object) cybVar, i3, abs2, (byte) 21), null);
                            r11 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            izb.X(textViewArr[0], !z2 ? gyb.t6 : gyb.A6, cybVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(m1d.q0(i3, j, cybVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(ki6.M0(2131748497, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new th6(bm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r11 = 0;
                            ptbVar.d(textViewArr[0], ki6.M0(2131742673, null));
                        }
                        if (wallettransaction.date == 0) {
                            ptbVar.g(ki6.M0(2131742697, r11), ki6.Q(wallettransaction.date), r11, r11);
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
                ptbVar.k(ki6.M0(2131742756, null), m1d.p0(walletTransactionPeer.address, new Runnable() { // from class: h0d
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b922 = b92;
                        cyb cybVar2 = cybVar;
                        as7[] as7VarArr2 = as7VarArr;
                        switch (b922) {
                            case 0:
                                new m41(as7VarArr2[0].E, cybVar2).Q(R.raw.copy, 36, ki6.M0(2131742754, null)).k(false);
                                break;
                            default:
                                new m41(as7VarArr2[0].E, cybVar2).Q(R.raw.copy, 36, ki6.M0(2131742754, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(xmcVar != null && !(!z3 && oj7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !wlc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? ki6.M0(2131742555, null) : null, new Runnable() { // from class: e0d
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b62 = b102;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        as7[] as7VarArr2 = as7VarArr;
                        final byte b72 = 0;
                        switch (b62) {
                            case 0:
                                final byte b82 = 1;
                                as7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i0d
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b82;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    x4d x4dVar = new x4d(walletTransactionPeer4.address);
                                                    x4dVar.B0(walletTransactionPeer4.domain);
                                                    S.presentFragment(x4dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new x4d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                as7VarArr2[0].dismiss();
                                break;
                            default:
                                as7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i0d
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b72;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    x4d x4dVar = new x4d(walletTransactionPeer4.address);
                                                    x4dVar.B0(walletTransactionPeer4.domain);
                                                    S.presentFragment(x4dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new x4d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                as7VarArr2[0].dismiss();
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
