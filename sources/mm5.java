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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm5 implements zmc {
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

    public /* synthetic */ mm5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
    /* JADX WARN: Type inference failed for: r10v10, types: [mtb] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v22, types: [java.lang.String, k61[], ltb[]] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.lang.String, k61[], ltb[]] */
    /* JADX WARN: Type inference failed for: r16v4, types: [mtb] */
    /* JADX WARN: Type inference failed for: r3v35, types: [c0d] */
    /* JADX WARN: Type inference failed for: r7v13, types: [e0d] */
    @Override // zmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        yr7 yr7Var;
        sz0 sz0Var;
        yr7 yr7Var2;
        sz0 sz0Var2;
        int i2;
        char c;
        yr7 yr7Var3;
        sz0 sz0Var3;
        int i3;
        e0d e0dVar;
        mtb mtbVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r11;
        x18 c2;
        ?? r14;
        yr7 yr7Var4;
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
                gg6 gg6Var = (gg6) obj7;
                kd kdVar = (kd) viewGroup;
                kd kdVar2 = (kd) obj5;
                kd kdVar3 = (kd) obj4;
                nm5 nm5Var = (nm5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((o61) view).i(k9b.a1(false, ii6.a0(null, null, 2131744716, ii6.E(intValue, ',')), (ip2[]) obj8), true, true);
                gg6Var.g = jArr[0];
                ((bg6) obj6).set(gg6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = om5.b(i4, intValue2, 0);
                int b3 = om5.b(i4, num.intValue(), 1);
                int b4 = om5.b(i4, num.intValue(), 2);
                ((jo) kdVar.b).c(b2 >= 60 ? ii6.a0(null, null, 2131744940, Integer.valueOf(b2 / 60)) : ii6.a0(null, null, 2131744938, Integer.valueOf(b2)), true, true);
                ((jo) kdVar2.b).c(ii6.E(b3, ','), true, true);
                ((jo) kdVar3.b).c(ii6.E(b4, ','), true, true);
                nm5Var.f(om5.b(i4, num.intValue(), 3), om5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                n0d n0dVar = (n0d) view;
                TextView textView = (TextView) obj8;
                final yr7[] yr7VarArr = (yr7[]) obj7;
                final ayb aybVar = (ayb) obj6;
                mtb mtbVar2 = (mtb) viewGroup;
                umc umcVar = (umc) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                final byte b5 = 1;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof ftc) && ((ftc) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                n0dVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(ii6.M0(2131742481, null));
                    if (z6 && (yr7Var4 = yr7VarArr[0]) != null && (sz0Var4 = yr7Var4.k1) != null) {
                        sz0Var4.setTitle(ii6.M0(2131742495, null));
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
                    if (z6 && (yr7Var = yr7VarArr[0]) != null && (sz0Var = yr7Var.k1) != null) {
                        sz0Var.setTitle(c.p("Grams", c.u(c.s(abs, false), 0.75f), 2131749228));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        gzb.X(n0dVar, z5 ? eyb.t6 : eyb.xi, aybVar);
                        i = i5;
                        SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                        u.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            u.setSpan(new ForegroundColorSpan(eyb.u0(z4 ? eyb.dk : eyb.A6, aybVar)), 0, u.length(), 33);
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
                        n0dVar.setText(spannableStringBuilder);
                        CharSequence q = c.D(i).q(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? ii6.M0(2131742675, null) : xkc.a(textView, ii6.M0(2131742547, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(eyb.u0(wallettransaction.failed ? eyb.j7 : eyb.h6, aybVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(ii6.V(null, null, 2131742458, q, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(q);
                        }
                        if (z6 && (yr7Var3 = yr7VarArr[c]) != null && (sz0Var3 = yr7Var3.k1) != null) {
                            sz0Var3.setTitle(c.p("Grams", u, 2131749228));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (yr7Var2 = yr7VarArr[0]) != null && (sz0Var2 = yr7Var2.k1) != null) {
                            sz0Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? ii6.M0(2131742729, null) : wallettransaction.nft.name);
                        }
                    }
                }
                mtbVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (X1 != null && !tlc.C(X1.id)) {
                        mtbVar2.n(z ? ii6.M0(2131742548, null) : ii6.M0(2131742573, null), i, wallettransactionpeeruser.user_id, new hub(umcVar, yr7VarArr, wallettransactionpeeruser, (byte) 29), ii6.M0(2131742555, null), umcVar != null ? null : new iwc(yr7VarArr, X1, (byte) 11));
                    }
                    mtb mtbVar3 = mtbVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        mtbVar3.j(ii6.M0(2131742682, null), wallettransactionpeeruser.domain, new d0d(yr7VarArr, X1, wallettransactionpeeruser, (byte) 0));
                    }
                    i3 = i;
                    mtbVar = mtbVar3;
                } else {
                    mtb mtbVar4 = mtbVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (mj7.s1(i).M0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            mtbVar4.o(z ? ii6.M0(2131742548, null) : ii6.M0(2131742573, null), i, -walletTransactionPeer2.channel_id, new d0d(umcVar, yr7VarArr, walletTransactionPeer2));
                        }
                        i3 = i;
                        mtbVar = mtbVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            mtbVar = mtbVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                mtbVar4.j(ii6.M0(2131742682, null), walletTransactionPeer2.domain, new Runnable() { // from class: c0d
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        yr7[] yr7VarArr2 = yr7VarArr;
                                        final byte b7 = 0;
                                        switch (b6) {
                                            case 0:
                                                final byte b8 = 1;
                                                yr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: g0d
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b8;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    v4d v4dVar = new v4d(walletTransactionPeer4.address);
                                                                    v4dVar.B0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(v4dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new v4d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                yr7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                yr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: g0d
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b7;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    v4d v4dVar = new v4d(walletTransactionPeer4.address);
                                                                    v4dVar.B0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(v4dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new v4d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                yr7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                mtbVar = mtbVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        mtbVar = mtbVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            mtbVar = mtbVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    mtbVar4.j(z ? ii6.M0(2131742548, null) : ii6.M0(2131742573, null), wallettransactionpeeraddress.domain, new vc((byte) 10));
                                    mtbVar = mtbVar4;
                                } else {
                                    String M0 = z ? ii6.M0(2131742548, null) : ii6.M0(2131742573, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b6 = 0;
                                    Runnable runnable = new Runnable() { // from class: e0d
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            yr7[] yr7VarArr2 = yr7VarArr;
                                            final byte b8 = 0;
                                            switch (b7) {
                                                case 0:
                                                    yr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: qzc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b9 = b8;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b9) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        v4d v4dVar = new v4d(wallettransactionpeeraddress3.address);
                                                                        v4dVar.B0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(v4dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        v4d v4dVar2 = new v4d(wallettransactionpeeraddress3.address);
                                                                        v4dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(v4dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    yr7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    final byte b9 = 1;
                                                    yr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: qzc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b92 = b9;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b92) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        v4d v4dVar = new v4d(wallettransactionpeeraddress3.address);
                                                                        v4dVar.B0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(v4dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        v4d v4dVar2 = new v4d(wallettransactionpeeraddress3.address);
                                                                        v4dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(v4dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    yr7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = ii6.M0(2131742555, null);
                                    if (umcVar != null) {
                                        e0dVar = null;
                                    } else {
                                        final byte b7 = 1;
                                        e0dVar = new Runnable() { // from class: e0d
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b7;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                yr7[] yr7VarArr2 = yr7VarArr;
                                                final byte b8 = 0;
                                                switch (b72) {
                                                    case 0:
                                                        yr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: qzc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b8;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            v4d v4dVar = new v4d(wallettransactionpeeraddress3.address);
                                                                            v4dVar.B0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(v4dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            v4d v4dVar2 = new v4d(wallettransactionpeeraddress3.address);
                                                                            v4dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(v4dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        yr7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        final byte b9 = 1;
                                                        yr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: qzc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b9;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            v4d v4dVar = new v4d(wallettransactionpeeraddress3.address);
                                                                            v4dVar.B0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(v4dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            v4d v4dVar2 = new v4d(wallettransactionpeeraddress3.address);
                                                                            v4dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(v4dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        yr7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    mtbVar4.i(M0, str, runnable, M02, e0dVar);
                                    mtbVar = mtbVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = x18.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    mtbVar.g(ii6.M0(2131742603, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r14 = 0;
                        mtbVar.g(ii6.M0(z8 ? 2131749465 : 2131749463, null), w18.l(j2), null, null);
                    } else {
                        r14 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        mtbVar.g(ii6.M0(2131749464, r14), w18.m(c2.i), r14, r14);
                    }
                    if (i6 > 0) {
                        mtbVar.g(ii6.M0(2131749467, r14), ii6.Q(i6), r14, r14);
                    }
                    if (c2.k) {
                        mtbVar.g(ii6.M0(2131749469, r14), w18.l(c2.h), r14, r14);
                    }
                    if (str2 != null) {
                        final byte b8 = 0;
                        mtbVar.k(ii6.M0(c2.m, r14), k1d.p0(str2, new Runnable() { // from class: f0d
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b9 = b8;
                                ayb aybVar2 = aybVar;
                                yr7[] yr7VarArr2 = yr7VarArr;
                                switch (b9) {
                                    case 0:
                                        new m41(yr7VarArr2[0].E, aybVar2).Q(R.raw.copy, 36, ii6.M0(2131742754, null)).k(false);
                                        break;
                                    default:
                                        new m41(yr7VarArr2[0].E, aybVar2).Q(R.raw.copy, 36, ii6.M0(2131742754, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    m95 c3 = m95.c(i3);
                    mtbVar.g(ii6.M0(2131742499, null), ii6.M0(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? 2131742508 : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? 2131742506 : 2131742507, null), null, null);
                    if ((wallettransaction.peer instanceof l95) || (!wallettransaction.pending && c3.d(wallettransaction))) {
                        context2 = context;
                        s0d s0dVar = new s0d(context2, c3);
                        s0dVar.setGravity(16);
                        s0dVar.setIncludeFontPadding(false);
                        s0dVar.setTextSize(1, 14.0f);
                        gzb.X(s0dVar, eyb.A6, aybVar);
                        mtbVar.d(s0dVar, ii6.M0(2131742496, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b9 = 1;
                            final byte b10 = 0;
                            mtbVar.k(ii6.M0(2131742756, null), k1d.p0(walletTransactionPeer.address, new Runnable() { // from class: f0d
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b92 = b9;
                                    ayb aybVar2 = aybVar;
                                    yr7[] yr7VarArr2 = yr7VarArr;
                                    switch (b92) {
                                        case 0:
                                            new m41(yr7VarArr2[0].E, aybVar2).Q(R.raw.copy, 36, ii6.M0(2131742754, null)).k(false);
                                            break;
                                        default:
                                            new m41(yr7VarArr2[0].E, aybVar2).Q(R.raw.copy, 36, ii6.M0(2131742754, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(umcVar != null && !(!z3 && mj7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !tlc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? ii6.M0(2131742555, null) : null, new Runnable() { // from class: c0d
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b10;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    yr7[] yr7VarArr2 = yr7VarArr;
                                    final byte b72 = 0;
                                    switch (b62) {
                                        case 0:
                                            final byte b82 = 1;
                                            yr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: g0d
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b82;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                v4d v4dVar = new v4d(walletTransactionPeer4.address);
                                                                v4dVar.B0(walletTransactionPeer4.domain);
                                                                S.presentFragment(v4dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new v4d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            yr7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            yr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: g0d
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b72;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                v4d v4dVar = new v4d(walletTransactionPeer4.address);
                                                                v4dVar.B0(walletTransactionPeer4.domain);
                                                                S.presentFragment(v4dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new v4d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            yr7VarArr2[0].dismiss();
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
                            gzb.X(textViewArr[0], !z2 ? eyb.t6 : eyb.A6, aybVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(k1d.q0(i3, j, aybVar));
                            r11 = 0;
                            mtbVar.d(textViewArr[0], ii6.M0(2131742673, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            ip2 ip2Var = new ip2(R.drawable.wallet_gram_small, 2);
                            ip2Var.d = false;
                            ip2Var.c(bm.M(16.0f));
                            float M = bm.M(1.0f);
                            ip2Var.r = 0.0f;
                            ip2Var.s = M;
                            spannableStringBuilder3.setSpan(ip2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) ii6.M0(2131742670, null));
                            mtbVar.f(ii6.M0(2131742673, null), spannableStringBuilder3, "?", new he7((Object) context2, (Object) aybVar, i3, abs2, (byte) 21), null);
                            r11 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            gzb.X(textViewArr[0], !z2 ? eyb.t6 : eyb.A6, aybVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(k1d.q0(i3, j, aybVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(ii6.M0(2131748497, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new rh6(bm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r11 = 0;
                            mtbVar.d(textViewArr[0], ii6.M0(2131742673, null));
                        }
                        if (wallettransaction.date == 0) {
                            mtbVar.g(ii6.M0(2131742697, r11), ii6.Q(wallettransaction.date), r11, r11);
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
                mtbVar.k(ii6.M0(2131742756, null), k1d.p0(walletTransactionPeer.address, new Runnable() { // from class: f0d
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b922 = b92;
                        ayb aybVar2 = aybVar;
                        yr7[] yr7VarArr2 = yr7VarArr;
                        switch (b922) {
                            case 0:
                                new m41(yr7VarArr2[0].E, aybVar2).Q(R.raw.copy, 36, ii6.M0(2131742754, null)).k(false);
                                break;
                            default:
                                new m41(yr7VarArr2[0].E, aybVar2).Q(R.raw.copy, 36, ii6.M0(2131742754, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(umcVar != null && !(!z3 && mj7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !tlc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? ii6.M0(2131742555, null) : null, new Runnable() { // from class: c0d
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b62 = b102;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        yr7[] yr7VarArr2 = yr7VarArr;
                        final byte b72 = 0;
                        switch (b62) {
                            case 0:
                                final byte b82 = 1;
                                yr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: g0d
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b82;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    v4d v4dVar = new v4d(walletTransactionPeer4.address);
                                                    v4dVar.B0(walletTransactionPeer4.domain);
                                                    S.presentFragment(v4dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new v4d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                yr7VarArr2[0].dismiss();
                                break;
                            default:
                                yr7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: g0d
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b72;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    v4d v4dVar = new v4d(walletTransactionPeer4.address);
                                                    v4dVar.B0(walletTransactionPeer4.domain);
                                                    S.presentFragment(v4dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new v4d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                yr7VarArr2[0].dismiss();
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
