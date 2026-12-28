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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pm5 implements d8f {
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

    public /* synthetic */ pm5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0575, code lost:
    
        if (r1.preview == false) goto L239;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04ee  */
    /* JADX WARN: Type inference failed for: r11v10, types: [wmf] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v18, types: [java.lang.String, mee[], r61[]] */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [nee] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.String, mee[], r61[]] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r16v4, types: [nee] */
    /* JADX WARN: Type inference failed for: r3v22, types: [vmf] */
    @Override // d8f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        fs7 fs7Var;
        a01 a01Var;
        fs7 fs7Var2;
        a01 a01Var2;
        int i2;
        char c;
        fs7 fs7Var3;
        a01 a01Var3;
        int i3;
        wmf wmfVar;
        nee neeVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r11;
        e28 c2;
        ?? r14;
        fs7 fs7Var4;
        a01 a01Var4;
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
                ie ieVar = (ie) viewGroup;
                ie ieVar2 = (ie) obj5;
                ie ieVar3 = (ie) obj4;
                qm5 qm5Var = (qm5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((v61) view).i(s7b.h1(false, ki6.a0(null, null, 2131744609, ki6.E(intValue, ',')), (so2[]) obj8), true, true);
                ig6Var.g = jArr[0];
                ((dg6) obj6).set(ig6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = rm5.b(i4, intValue2, 0);
                int b3 = rm5.b(i4, num.intValue(), 1);
                int b4 = rm5.b(i4, num.intValue(), 2);
                ((vo) ieVar.b).c(b2 >= 60 ? ki6.a0(null, null, 2131744833, Integer.valueOf(b2 / 60)) : ki6.a0(null, null, 2131744831, Integer.valueOf(b2)), true, true);
                ((vo) ieVar2.b).c(ki6.E(b3, ','), true, true);
                ((vo) ieVar3.b).c(ki6.E(b4, ','), true, true);
                qm5Var.f(rm5.b(i4, num.intValue(), 3), rm5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                enf enfVar = (enf) view;
                TextView textView = (TextView) obj8;
                final fs7[] fs7VarArr = (fs7[]) obj7;
                final wie wieVar = (wie) obj6;
                nee neeVar2 = (nee) viewGroup;
                y7f y7fVar = (y7f) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                final byte b5 = 1;
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof tff) && ((tff) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                enfVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(ki6.M0(2131742370, null));
                    if (z6 && (fs7Var4 = fs7VarArr[0]) != null && (a01Var4 = fs7Var4.n1) != null) {
                        a01Var4.setTitle(ki6.M0(2131742384, null));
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
                    if (z6 && (fs7Var = fs7VarArr[0]) != null && (a01Var = fs7Var.n1) != null) {
                        a01Var.setTitle(c.r("Grams", c.w(c.u(abs, false), 0.75f), 2131749149));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        cke.X(enfVar, z5 ? aje.t6 : aje.xi, wieVar);
                        i = i5;
                        SpannableStringBuilder w = c.w(c.u(abs, false), 0.75f);
                        w.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            w.setSpan(new ForegroundColorSpan(aje.u0(z4 ? aje.dk : aje.A6, wieVar)), 0, w.length(), 33);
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
                        enfVar.setText(spannableStringBuilder);
                        CharSequence s = c.F(i).s(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? ki6.M0(2131742565, null) : u5f.a(textView, ki6.M0(2131742436, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(aje.u0(wallettransaction.failed ? aje.j7 : aje.h6, wieVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(ki6.V(null, null, 2131742347, s, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(s);
                        }
                        if (z6 && (fs7Var3 = fs7VarArr[c]) != null && (a01Var3 = fs7Var3.n1) != null) {
                            a01Var3.setTitle(c.r("Grams", w, 2131749149));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (fs7Var2 = fs7VarArr[0]) != null && (a01Var2 = fs7Var2.n1) != null) {
                            a01Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? ki6.M0(2131742619, null) : wallettransaction.nft.name);
                        }
                    }
                }
                neeVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                byte b6 = 9;
                byte b7 = 10;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    qzc b22 = gj7.w1(i).b2(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (b22 != null && !n6f.C(b22.id)) {
                        neeVar2.n(z ? ki6.M0(2131742437, null) : ki6.M0(2131742462, null), i, wallettransactionpeeruser.user_id, new ocf(y7fVar, fs7VarArr, wallettransactionpeeruser, b6), ki6.M0(2131742444, null), y7fVar != null ? null : new qkf(fs7VarArr, b22, b7));
                    }
                    nee neeVar3 = neeVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        neeVar3.j(ki6.M0(2131742572, null), wallettransactionpeeruser.domain, new ocf(fs7VarArr, b22, wallettransactionpeeruser, b7));
                    }
                    i3 = i;
                    neeVar = neeVar3;
                } else {
                    nee neeVar4 = neeVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (gj7.w1(i).O0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            neeVar4.o(z ? ki6.M0(2131742437, null) : ki6.M0(2131742462, null), i, -walletTransactionPeer2.channel_id, new ocf(y7fVar, fs7VarArr, walletTransactionPeer2, (byte) 11));
                        }
                        i3 = i;
                        neeVar = neeVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            neeVar = neeVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                neeVar4.j(ki6.M0(2131742572, null), walletTransactionPeer2.domain, new Runnable() { // from class: vmf
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        fs7[] fs7VarArr2 = fs7VarArr;
                                        final byte b9 = 0;
                                        switch (b8) {
                                            case 0:
                                                final byte b10 = 1;
                                                fs7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: jmf
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b11 = b10;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b11) {
                                                            case 0:
                                                                e T = LaunchActivity.T();
                                                                if (T != null) {
                                                                    nrf nrfVar = new nrf(walletTransactionPeer4.address);
                                                                    nrfVar.I0(walletTransactionPeer4.domain);
                                                                    T.presentFragment(nrfVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(new nrf(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                fs7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                fs7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: jmf
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b11 = b9;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b11) {
                                                            case 0:
                                                                e T = LaunchActivity.T();
                                                                if (T != null) {
                                                                    nrf nrfVar = new nrf(walletTransactionPeer4.address);
                                                                    nrfVar.I0(walletTransactionPeer4.domain);
                                                                    T.presentFragment(nrfVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(new nrf(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                fs7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                neeVar = neeVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        neeVar = neeVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            neeVar = neeVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    neeVar4.j(z ? ki6.M0(2131742437, null) : ki6.M0(2131742462, null), wallettransactionpeeraddress.domain, new sd((byte) 10));
                                    neeVar = neeVar4;
                                } else {
                                    String M0 = z ? ki6.M0(2131742437, null) : ki6.M0(2131742462, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b8 = 0;
                                    Runnable runnable = new Runnable() { // from class: wmf
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b8;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            fs7[] fs7VarArr2 = fs7VarArr;
                                            final byte b10 = 0;
                                            switch (b9) {
                                                case 0:
                                                    final byte b11 = 1;
                                                    fs7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: imf
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b12 = b11;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b12) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        nrf nrfVar = new nrf(wallettransactionpeeraddress3.address);
                                                                        nrfVar.I0(wallettransactionpeeraddress3.domain);
                                                                        T.presentFragment(nrfVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        nrf nrfVar2 = new nrf(wallettransactionpeeraddress3.address);
                                                                        nrfVar2.I0(wallettransactionpeeraddress3.domain);
                                                                        T2.presentFragment(nrfVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    fs7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    fs7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: imf
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b12 = b10;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b12) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        nrf nrfVar = new nrf(wallettransactionpeeraddress3.address);
                                                                        nrfVar.I0(wallettransactionpeeraddress3.domain);
                                                                        T.presentFragment(nrfVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        nrf nrfVar2 = new nrf(wallettransactionpeeraddress3.address);
                                                                        nrfVar2.I0(wallettransactionpeeraddress3.domain);
                                                                        T2.presentFragment(nrfVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    fs7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = ki6.M0(2131742444, null);
                                    if (y7fVar != null) {
                                        wmfVar = null;
                                    } else {
                                        final byte b9 = 1;
                                        wmfVar = new Runnable() { // from class: wmf
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b92 = b9;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                fs7[] fs7VarArr2 = fs7VarArr;
                                                final byte b10 = 0;
                                                switch (b92) {
                                                    case 0:
                                                        final byte b11 = 1;
                                                        fs7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: imf
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b12 = b11;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b12) {
                                                                    case 0:
                                                                        e T = LaunchActivity.T();
                                                                        if (T != null) {
                                                                            nrf nrfVar = new nrf(wallettransactionpeeraddress3.address);
                                                                            nrfVar.I0(wallettransactionpeeraddress3.domain);
                                                                            T.presentFragment(nrfVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e T2 = LaunchActivity.T();
                                                                        if (T2 != null) {
                                                                            nrf nrfVar2 = new nrf(wallettransactionpeeraddress3.address);
                                                                            nrfVar2.I0(wallettransactionpeeraddress3.domain);
                                                                            T2.presentFragment(nrfVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        fs7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        fs7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: imf
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b12 = b10;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b12) {
                                                                    case 0:
                                                                        e T = LaunchActivity.T();
                                                                        if (T != null) {
                                                                            nrf nrfVar = new nrf(wallettransactionpeeraddress3.address);
                                                                            nrfVar.I0(wallettransactionpeeraddress3.domain);
                                                                            T.presentFragment(nrfVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e T2 = LaunchActivity.T();
                                                                        if (T2 != null) {
                                                                            nrf nrfVar2 = new nrf(wallettransactionpeeraddress3.address);
                                                                            nrfVar2.I0(wallettransactionpeeraddress3.domain);
                                                                            T2.presentFragment(nrfVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        fs7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    neeVar4.i(M0, str, runnable, M02, wmfVar);
                                    neeVar = neeVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = e28.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    neeVar.g(ki6.M0(2131742493, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r14 = 0;
                        neeVar.g(ki6.M0(z8 ? 2131749398 : 2131749396, null), d28.l(j2), null, null);
                    } else {
                        r14 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        neeVar.g(ki6.M0(2131749397, r14), d28.m(c2.i), r14, r14);
                    }
                    if (i6 > 0) {
                        neeVar.g(ki6.M0(2131749400, r14), ki6.Q(i6), r14, r14);
                    }
                    if (c2.k) {
                        neeVar.g(ki6.M0(2131749402, r14), d28.l(c2.h), r14, r14);
                    }
                    if (str2 != null) {
                        final byte b10 = 0;
                        neeVar.k(ki6.M0(c2.m, r14), cof.w0(str2, new Runnable() { // from class: xmf
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b11 = b10;
                                wie wieVar2 = wieVar;
                                fs7[] fs7VarArr2 = fs7VarArr;
                                switch (b11) {
                                    case 0:
                                        new u41(fs7VarArr2[0].H, wieVar2).Q(R.raw.copy, 36, ki6.M0(2131742645, null)).k(false);
                                        break;
                                    default:
                                        new u41(fs7VarArr2[0].H, wieVar2).Q(R.raw.copy, 36, ki6.M0(2131742645, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    z1d z1dVar = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    za5 e = za5.e(i3);
                    neeVar.g(ki6.M0(2131742388, null), ki6.M0(z1dVar == z1d.a ? 2131742397 : z1dVar == z1d.c ? 2131742395 : 2131742396, null), null, null);
                    if ((wallettransaction.peer instanceof ya5) || (!wallettransaction.pending && e.g(wallettransaction))) {
                        context2 = context;
                        jnf jnfVar = new jnf(context2, e);
                        jnfVar.setGravity(16);
                        jnfVar.setIncludeFontPadding(false);
                        jnfVar.setTextSize(1, 14.0f);
                        cke.X(jnfVar, aje.A6, wieVar);
                        neeVar.d(jnfVar, ki6.M0(2131742385, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b11 = 1;
                            final byte b12 = 0;
                            neeVar.k(ki6.M0(2131742647, null), cof.w0(walletTransactionPeer.address, new Runnable() { // from class: xmf
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b112 = b11;
                                    wie wieVar2 = wieVar;
                                    fs7[] fs7VarArr2 = fs7VarArr;
                                    switch (b112) {
                                        case 0:
                                            new u41(fs7VarArr2[0].H, wieVar2).Q(R.raw.copy, 36, ki6.M0(2131742645, null)).k(false);
                                            break;
                                        default:
                                            new u41(fs7VarArr2[0].H, wieVar2).Q(R.raw.copy, 36, ki6.M0(2131742645, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(y7fVar != null && !(!z3 && gj7.w1(i3).b2(Long.valueOf(walletTransactionPeer.user_id)) != null && !n6f.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? ki6.M0(2131742444, null) : null, new Runnable() { // from class: vmf
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b12;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    fs7[] fs7VarArr2 = fs7VarArr;
                                    final byte b92 = 0;
                                    switch (b82) {
                                        case 0:
                                            final byte b102 = 1;
                                            fs7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: jmf
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b112 = b102;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b112) {
                                                        case 0:
                                                            e T = LaunchActivity.T();
                                                            if (T != null) {
                                                                nrf nrfVar = new nrf(walletTransactionPeer4.address);
                                                                nrfVar.I0(walletTransactionPeer4.domain);
                                                                T.presentFragment(nrfVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(new nrf(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            fs7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            fs7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: jmf
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b112 = b92;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b112) {
                                                        case 0:
                                                            e T = LaunchActivity.T();
                                                            if (T != null) {
                                                                nrf nrfVar = new nrf(walletTransactionPeer4.address);
                                                                nrfVar.I0(walletTransactionPeer4.domain);
                                                                T.presentFragment(nrfVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(new nrf(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            fs7VarArr2[0].dismiss();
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
                            cke.X(textViewArr[0], !z2 ? aje.t6 : aje.A6, wieVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(cof.x0(i3, j, wieVar));
                            r11 = 0;
                            neeVar.d(textViewArr[0], ki6.M0(2131742563, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            so2 so2Var = new so2(R.drawable.wallet_gram_small, 2);
                            so2Var.d = false;
                            so2Var.c(nm.M(16.0f));
                            float M = nm.M(1.0f);
                            so2Var.r = 0.0f;
                            so2Var.s = M;
                            spannableStringBuilder3.setSpan(so2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) ki6.M0(2131742560, null));
                            neeVar.f(ki6.M0(2131742563, null), spannableStringBuilder3, "?", new xd7((Object) context2, (Object) wieVar, i3, abs2, (byte) 22), null);
                            r11 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            cke.X(textViewArr[0], !z2 ? aje.t6 : aje.A6, wieVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(cof.x0(i3, j, wieVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(ki6.M0(2131748418, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new th6(nm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r11 = 0;
                            neeVar.d(textViewArr[0], ki6.M0(2131742563, null));
                        }
                        if (wallettransaction.date == 0) {
                            neeVar.g(ki6.M0(2131742587, r11), ki6.Q(wallettransaction.date), r11, r11);
                            break;
                        }
                    }
                }
                context2 = context;
                walletTransactionPeer = wallettransaction.peer;
                z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                if (!z3) {
                }
                final byte b112 = 1;
                final byte b122 = 0;
                neeVar.k(ki6.M0(2131742647, null), cof.w0(walletTransactionPeer.address, new Runnable() { // from class: xmf
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b1122 = b112;
                        wie wieVar2 = wieVar;
                        fs7[] fs7VarArr2 = fs7VarArr;
                        switch (b1122) {
                            case 0:
                                new u41(fs7VarArr2[0].H, wieVar2).Q(R.raw.copy, 36, ki6.M0(2131742645, null)).k(false);
                                break;
                            default:
                                new u41(fs7VarArr2[0].H, wieVar2).Q(R.raw.copy, 36, ki6.M0(2131742645, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(y7fVar != null && !(!z3 && gj7.w1(i3).b2(Long.valueOf(walletTransactionPeer.user_id)) != null && !n6f.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? ki6.M0(2131742444, null) : null, new Runnable() { // from class: vmf
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b82 = b122;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        fs7[] fs7VarArr2 = fs7VarArr;
                        final byte b92 = 0;
                        switch (b82) {
                            case 0:
                                final byte b102 = 1;
                                fs7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: jmf
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1122 = b102;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1122) {
                                            case 0:
                                                e T = LaunchActivity.T();
                                                if (T != null) {
                                                    nrf nrfVar = new nrf(walletTransactionPeer4.address);
                                                    nrfVar.I0(walletTransactionPeer4.domain);
                                                    T.presentFragment(nrfVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    T2.presentFragment(new nrf(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                fs7VarArr2[0].dismiss();
                                break;
                            default:
                                fs7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: jmf
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1122 = b92;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1122) {
                                            case 0:
                                                e T = LaunchActivity.T();
                                                if (T != null) {
                                                    nrf nrfVar = new nrf(walletTransactionPeer4.address);
                                                    nrfVar.I0(walletTransactionPeer4.domain);
                                                    T.presentFragment(nrfVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    T2.presentFragment(new nrf(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                fs7VarArr2[0].dismiss();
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
