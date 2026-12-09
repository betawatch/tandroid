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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl5 implements glc {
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

    public /* synthetic */ pl5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
    /* JADX WARN: Type inference failed for: r10v9, types: [iyc] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [urb] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13, types: [h61[], java.lang.String, trb[]] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v6, types: [h61[], java.lang.String, trb[]] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r16v4, types: [urb] */
    /* JADX WARN: Type inference failed for: r3v34, types: [hyc] */
    @Override // glc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        lr7 lr7Var;
        sz0 sz0Var;
        lr7 lr7Var2;
        sz0 sz0Var2;
        int i2;
        char c;
        lr7 lr7Var3;
        sz0 sz0Var3;
        int i3;
        iyc iycVar;
        urb urbVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r14;
        c18 c2;
        ?? r142;
        lr7 lr7Var4;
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
                if6 if6Var = (if6) obj7;
                kd kdVar = (kd) viewGroup;
                kd kdVar2 = (kd) obj5;
                kd kdVar3 = (kd) obj4;
                ql5 ql5Var = (ql5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((l61) view).i(y7b.Z0(false, kh6.a0(null, null, 2131744746, kh6.E(intValue, ',')), (wo2[]) obj8), true, true);
                if6Var.g = jArr[0];
                ((df6) obj6).set(if6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = rl5.b(i4, intValue2, 0);
                int b3 = rl5.b(i4, num.intValue(), 1);
                int b4 = rl5.b(i4, num.intValue(), 2);
                ((io) kdVar.b).c(b2 >= 60 ? kh6.a0(null, null, 2131744970, Integer.valueOf(b2 / 60)) : kh6.a0(null, null, 2131744968, Integer.valueOf(b2)), true, true);
                ((io) kdVar2.b).c(kh6.E(b3, ','), true, true);
                ((io) kdVar3.b).c(kh6.E(b4, ','), true, true);
                ql5Var.f(rl5.b(i4, num.intValue(), 3), rl5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                ryc rycVar = (ryc) view;
                TextView textView = (TextView) obj8;
                final lr7[] lr7VarArr = (lr7[]) obj7;
                final iwb iwbVar = (iwb) obj6;
                urb urbVar2 = (urb) viewGroup;
                blc blcVar = (blc) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                final byte b5 = 1;
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof mrc) && ((mrc) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                rycVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(kh6.M0(2131742515, null));
                    if (z6 && (lr7Var4 = lr7VarArr[0]) != null && (sz0Var4 = lr7Var4.k1) != null) {
                        sz0Var4.setTitle(kh6.M0(2131742529, null));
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
                    if (z6 && (lr7Var = lr7VarArr[0]) != null && (sz0Var = lr7Var.k1) != null) {
                        sz0Var.setTitle(c.p("Grams", c.u(c.s(abs, false), 0.75f), 2131749245));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        lxb.X(rycVar, z5 ? nwb.z6 : nwb.Di, iwbVar);
                        i = i5;
                        SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                        u.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            u.setSpan(new ForegroundColorSpan(nwb.w0(z4 ? nwb.jk : nwb.G6, iwbVar)), 0, u.length(), 33);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) c.p("Grams", u, 2131749245));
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
                        rycVar.setText(spannableStringBuilder);
                        CharSequence q = c.D(i).q(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? kh6.M0(2131742706, null) : fjc.a(textView, kh6.M0(2131742578, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(nwb.w0(wallettransaction.failed ? nwb.p7 : nwb.n6, iwbVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(kh6.V(null, null, 2131742492, q, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(q);
                        }
                        if (z6 && (lr7Var3 = lr7VarArr[c]) != null && (sz0Var3 = lr7Var3.k1) != null) {
                            sz0Var3.setTitle(c.p("Grams", u, 2131749245));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (lr7Var2 = lr7VarArr[0]) != null && (sz0Var2 = lr7Var2.k1) != null) {
                            sz0Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? kh6.M0(2131742760, null) : wallettransaction.nft.name);
                        }
                    }
                }
                urbVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                byte b6 = 10;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (X1 != null && !bkc.C(X1.id)) {
                        urbVar2.n(z ? kh6.M0(2131742579, null) : kh6.M0(2131742604, null), i, wallettransactionpeeruser.user_id, new izb((Object) blcVar, (Object) lr7VarArr, (Object) wallettransactionpeeruser, (byte) 26), kh6.M0(2131742586, null), blcVar != null ? null : new gwc(lr7VarArr, X1, b6));
                    }
                    urb urbVar3 = urbVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        urbVar3.j(kh6.M0(2131742713, null), wallettransactionpeeruser.domain, new izb((Object) lr7VarArr, (Object) X1, (Object) wallettransactionpeeruser, (byte) 27));
                    }
                    i3 = i;
                    urbVar = urbVar3;
                } else {
                    urb urbVar4 = urbVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (xi7.s1(i).M0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            urbVar4.o(z ? kh6.M0(2131742579, null) : kh6.M0(2131742604, null), i, -walletTransactionPeer2.channel_id, new izb((Object) blcVar, (Object) lr7VarArr, (Object) walletTransactionPeer2, (byte) 28));
                        }
                        i3 = i;
                        urbVar = urbVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            urbVar = urbVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                urbVar4.j(kh6.M0(2131742713, null), walletTransactionPeer2.domain, new Runnable() { // from class: hyc
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        lr7[] lr7VarArr2 = lr7VarArr;
                                        final byte b8 = 0;
                                        switch (b7) {
                                            case 0:
                                                final byte b9 = 1;
                                                lr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: kyc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b10 = b9;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b10) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    a3d a3dVar = new a3d(walletTransactionPeer4.address);
                                                                    a3dVar.A0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(a3dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new a3d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                lr7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                lr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: kyc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b10 = b8;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b10) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    a3d a3dVar = new a3d(walletTransactionPeer4.address);
                                                                    a3dVar.A0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(a3dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new a3d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                lr7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                urbVar = urbVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        urbVar = urbVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            urbVar = urbVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    urbVar4.j(z ? kh6.M0(2131742579, null) : kh6.M0(2131742604, null), wallettransactionpeeraddress.domain, new vc((byte) 10));
                                    urbVar = urbVar4;
                                } else {
                                    String M0 = z ? kh6.M0(2131742579, null) : kh6.M0(2131742604, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b7 = 0;
                                    Runnable runnable = new Runnable() { // from class: iyc
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            lr7[] lr7VarArr2 = lr7VarArr;
                                            final byte b9 = 0;
                                            switch (b8) {
                                                case 0:
                                                    lr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vxc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b10 = b9;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b10) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        a3d a3dVar = new a3d(wallettransactionpeeraddress3.address);
                                                                        a3dVar.A0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(a3dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        a3d a3dVar2 = new a3d(wallettransactionpeeraddress3.address);
                                                                        a3dVar2.A0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(a3dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    lr7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    final byte b10 = 1;
                                                    lr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vxc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b102 = b10;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b102) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        a3d a3dVar = new a3d(wallettransactionpeeraddress3.address);
                                                                        a3dVar.A0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(a3dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        a3d a3dVar2 = new a3d(wallettransactionpeeraddress3.address);
                                                                        a3dVar2.A0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(a3dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    lr7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = kh6.M0(2131742586, null);
                                    if (blcVar != null) {
                                        iycVar = null;
                                    } else {
                                        final byte b8 = 1;
                                        iycVar = new Runnable() { // from class: iyc
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b82 = b8;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                lr7[] lr7VarArr2 = lr7VarArr;
                                                final byte b9 = 0;
                                                switch (b82) {
                                                    case 0:
                                                        lr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vxc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b102 = b9;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b102) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            a3d a3dVar = new a3d(wallettransactionpeeraddress3.address);
                                                                            a3dVar.A0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(a3dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            a3d a3dVar2 = new a3d(wallettransactionpeeraddress3.address);
                                                                            a3dVar2.A0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(a3dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        lr7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        final byte b10 = 1;
                                                        lr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vxc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b102 = b10;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b102) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            a3d a3dVar = new a3d(wallettransactionpeeraddress3.address);
                                                                            a3dVar.A0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(a3dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            a3d a3dVar2 = new a3d(wallettransactionpeeraddress3.address);
                                                                            a3dVar2.A0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(a3dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        lr7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    urbVar4.i(M0, str, runnable, M02, iycVar);
                                    urbVar = urbVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = c18.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    urbVar.g(kh6.M0(2131742634, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r142 = 0;
                        urbVar.g(kh6.M0(z8 ? 2131749482 : 2131749480, null), b18.k(j2), null, null);
                    } else {
                        r142 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        urbVar.g(kh6.M0(2131749481, r142), b18.l(c2.i), r142, r142);
                    }
                    if (i6 > 0) {
                        urbVar.g(kh6.M0(2131749484, r142), kh6.Q(i6), r142, r142);
                    }
                    if (c2.k) {
                        urbVar.g(kh6.M0(2131749486, r142), b18.k(c2.h), r142, r142);
                    }
                    if (str2 != null) {
                        final byte b9 = 0;
                        urbVar.k(kh6.M0(c2.m, r142), ozc.o0(str2, new Runnable() { // from class: jyc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b10 = b9;
                                iwb iwbVar2 = iwbVar;
                                lr7[] lr7VarArr2 = lr7VarArr;
                                switch (b10) {
                                    case 0:
                                        new m41(lr7VarArr2[0].E, iwbVar2).Q(R.raw.copy, 36, kh6.M0(2131742785, null)).k(false);
                                        break;
                                    default:
                                        new m41(lr7VarArr2[0].E, iwbVar2).Q(R.raw.copy, 36, kh6.M0(2131742785, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    t85 c3 = t85.c(i3);
                    urbVar.g(kh6.M0(2131742533, null), kh6.M0(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? 2131742539 : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? 2131742537 : 2131742538, null), null, null);
                    if ((wallettransaction.peer instanceof s85) || (!wallettransaction.pending && c3.d(wallettransaction))) {
                        context2 = context;
                        wyc wycVar = new wyc(context2, c3);
                        wycVar.setGravity(16);
                        wycVar.setIncludeFontPadding(false);
                        wycVar.setTextSize(1, 14.0f);
                        lxb.X(wycVar, nwb.G6, iwbVar);
                        urbVar.d(wycVar, kh6.M0(2131742530, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b10 = 1;
                            final byte b11 = 0;
                            urbVar.k(kh6.M0(2131742787, null), ozc.o0(walletTransactionPeer.address, new Runnable() { // from class: jyc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b102 = b10;
                                    iwb iwbVar2 = iwbVar;
                                    lr7[] lr7VarArr2 = lr7VarArr;
                                    switch (b102) {
                                        case 0:
                                            new m41(lr7VarArr2[0].E, iwbVar2).Q(R.raw.copy, 36, kh6.M0(2131742785, null)).k(false);
                                            break;
                                        default:
                                            new m41(lr7VarArr2[0].E, iwbVar2).Q(R.raw.copy, 36, kh6.M0(2131742785, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(blcVar != null && !(!z3 && xi7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !bkc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? kh6.M0(2131742586, null) : null, new Runnable() { // from class: hyc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b72 = b11;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    lr7[] lr7VarArr2 = lr7VarArr;
                                    final byte b82 = 0;
                                    switch (b72) {
                                        case 0:
                                            final byte b92 = 1;
                                            lr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: kyc
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b102 = b92;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b102) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                a3d a3dVar = new a3d(walletTransactionPeer4.address);
                                                                a3dVar.A0(walletTransactionPeer4.domain);
                                                                S.presentFragment(a3dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new a3d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            lr7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            lr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: kyc
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b102 = b82;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b102) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                a3d a3dVar = new a3d(walletTransactionPeer4.address);
                                                                a3dVar.A0(walletTransactionPeer4.domain);
                                                                S.presentFragment(a3dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new a3d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            lr7VarArr2[0].dismiss();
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
                            lxb.X(textViewArr[0], !z2 ? nwb.z6 : nwb.G6, iwbVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(ozc.p0(i3, j, iwbVar));
                            r14 = 0;
                            urbVar.d(textViewArr[0], kh6.M0(2131742704, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            wo2 wo2Var = new wo2(R.drawable.wallet_gram_small, 2);
                            wo2Var.d = false;
                            wo2Var.c(bm.M(16.0f));
                            float M = bm.M(1.0f);
                            wo2Var.r = 0.0f;
                            wo2Var.s = M;
                            spannableStringBuilder3.setSpan(wo2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) kh6.M0(2131742701, null));
                            urbVar.f(kh6.M0(2131742704, null), spannableStringBuilder3, "?", new sd7((Object) context2, (Object) iwbVar, i3, abs2, (byte) 21), null);
                            r14 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            lxb.X(textViewArr[0], !z2 ? nwb.z6 : nwb.G6, iwbVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(ozc.p0(i3, j, iwbVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(kh6.M0(2131748514, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new tg6(bm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r14 = 0;
                            urbVar.d(textViewArr[0], kh6.M0(2131742704, null));
                        }
                        if (wallettransaction.date == 0) {
                            urbVar.g(kh6.M0(2131742728, r14), kh6.Q(wallettransaction.date), r14, r14);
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
                urbVar.k(kh6.M0(2131742787, null), ozc.o0(walletTransactionPeer.address, new Runnable() { // from class: jyc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b1022 = b102;
                        iwb iwbVar2 = iwbVar;
                        lr7[] lr7VarArr2 = lr7VarArr;
                        switch (b1022) {
                            case 0:
                                new m41(lr7VarArr2[0].E, iwbVar2).Q(R.raw.copy, 36, kh6.M0(2131742785, null)).k(false);
                                break;
                            default:
                                new m41(lr7VarArr2[0].E, iwbVar2).Q(R.raw.copy, 36, kh6.M0(2131742785, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(blcVar != null && !(!z3 && xi7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !bkc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? kh6.M0(2131742586, null) : null, new Runnable() { // from class: hyc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b72 = b112;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        lr7[] lr7VarArr2 = lr7VarArr;
                        final byte b82 = 0;
                        switch (b72) {
                            case 0:
                                final byte b92 = 1;
                                lr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: kyc
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1022 = b92;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1022) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    a3d a3dVar = new a3d(walletTransactionPeer4.address);
                                                    a3dVar.A0(walletTransactionPeer4.domain);
                                                    S.presentFragment(a3dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new a3d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                lr7VarArr2[0].dismiss();
                                break;
                            default:
                                lr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: kyc
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1022 = b82;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1022) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    a3d a3dVar = new a3d(walletTransactionPeer4.address);
                                                    a3dVar.A0(walletTransactionPeer4.domain);
                                                    S.presentFragment(a3dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new a3d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                lr7VarArr2[0].dismiss();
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
