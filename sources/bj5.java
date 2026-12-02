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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj5 implements vhc {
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

    public /* synthetic */ bj5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
    /* JADX WARN: Type inference failed for: r10v10, types: [lob] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v22, types: [java.lang.String, k51[], kob[]] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.lang.String, k51[], kob[]] */
    /* JADX WARN: Type inference failed for: r16v4, types: [lob] */
    /* JADX WARN: Type inference failed for: r3v35, types: [wuc] */
    /* JADX WARN: Type inference failed for: r7v13, types: [xuc] */
    @Override // vhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        wo7 wo7Var;
        vy0 vy0Var;
        wo7 wo7Var2;
        vy0 vy0Var2;
        int i2;
        char c;
        wo7 wo7Var3;
        vy0 vy0Var3;
        int i3;
        xuc xucVar;
        lob lobVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r11;
        rx7 c2;
        ?? r14;
        wo7 wo7Var4;
        vy0 vy0Var4;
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
                sc6 sc6Var = (sc6) obj7;
                yc ycVar = (yc) viewGroup;
                yc ycVar2 = (yc) obj5;
                yc ycVar3 = (yc) obj4;
                cj5 cj5Var = (cj5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((o51) view).i(m4b.Z0(false, ue6.a0(null, null, 2131744800, ue6.E(intValue, ',')), (zn2[]) obj8), true, true);
                sc6Var.g = jArr[0];
                ((nc6) obj6).set(sc6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = dj5.b(i4, intValue2, 0);
                int b3 = dj5.b(i4, num.intValue(), 1);
                int b4 = dj5.b(i4, num.intValue(), 2);
                ((hn) ycVar.b).c(b2 >= 60 ? ue6.a0(null, null, 2131745021, Integer.valueOf(b2 / 60)) : ue6.a0(null, null, 2131745019, Integer.valueOf(b2)), true, true);
                ((hn) ycVar2.b).c(ue6.E(b3, ','), true, true);
                ((hn) ycVar3.b).c(ue6.E(b4, ','), true, true);
                cj5Var.f(dj5.b(i4, num.intValue(), 3), dj5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                gvc gvcVar = (gvc) view;
                TextView textView = (TextView) obj8;
                final wo7[] wo7VarArr = (wo7[]) obj7;
                final atb atbVar = (atb) obj6;
                lob lobVar2 = (lob) viewGroup;
                qhc qhcVar = (qhc) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                final byte b5 = 1;
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof boc) && ((boc) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                gvcVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(ue6.M0(2131742569, null));
                    if (z6 && (wo7Var4 = wo7VarArr[0]) != null && (vy0Var4 = wo7Var4.k1) != null) {
                        vy0Var4.setTitle(ue6.M0(2131742583, null));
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
                    if (z6 && (wo7Var = wo7VarArr[0]) != null && (vy0Var = wo7Var.k1) != null) {
                        vy0Var.setTitle(c.p("Grams", c.u(c.s(abs, false), 0.75f), 2131749253));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        cub.X(gvcVar, z5 ? etb.z6 : etb.Fi, atbVar);
                        i = i5;
                        SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                        u.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            u.setSpan(new ForegroundColorSpan(etb.v0(z4 ? etb.lk : etb.G6, atbVar)), 0, u.length(), 33);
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
                        gvcVar.setText(spannableStringBuilder);
                        CharSequence q = c.D(i).q(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? ue6.M0(2131742760, null) : vfc.a(textView, ue6.M0(2131742632, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(etb.v0(wallettransaction.failed ? etb.p7 : etb.n6, atbVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(ue6.V(null, null, 2131742546, q, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(q);
                        }
                        if (z6 && (wo7Var3 = wo7VarArr[c]) != null && (vy0Var3 = wo7Var3.k1) != null) {
                            vy0Var3.setTitle(c.p("Grams", u, 2131749253));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (wo7Var2 = wo7VarArr[0]) != null && (vy0Var2 = wo7Var2.k1) != null) {
                            vy0Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? ue6.M0(2131742814, null) : wallettransaction.nft.name);
                        }
                    }
                }
                lobVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (X1 != null && !rgc.C(X1.id)) {
                        lobVar2.n(z ? ue6.M0(2131742633, null) : ue6.M0(2131742658, null), i, wallettransactionpeeruser.user_id, new byb((Object) qhcVar, (Object) wo7VarArr, (Object) wallettransactionpeeruser, (byte) 24), ue6.M0(2131742640, null), qhcVar != null ? null : new olc(wo7VarArr, X1, (byte) 19));
                    }
                    lob lobVar3 = lobVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        lobVar3.j(ue6.M0(2131742767, null), wallettransactionpeeruser.domain, new byb((Object) wo7VarArr, (Object) X1, (Object) wallettransactionpeeruser, (byte) 25));
                    }
                    i3 = i;
                    lobVar = lobVar3;
                } else {
                    lob lobVar4 = lobVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (fg7.s1(i).M0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            lobVar4.o(z ? ue6.M0(2131742633, null) : ue6.M0(2131742658, null), i, -walletTransactionPeer2.channel_id, new byb((Object) qhcVar, (Object) wo7VarArr, (Object) walletTransactionPeer2, (byte) 26));
                        }
                        i3 = i;
                        lobVar = lobVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            lobVar = lobVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                lobVar4.j(ue6.M0(2131742767, null), walletTransactionPeer2.domain, new Runnable() { // from class: wuc
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        wo7[] wo7VarArr2 = wo7VarArr;
                                        final byte b7 = 0;
                                        switch (b6) {
                                            case 0:
                                                final byte b8 = 1;
                                                wo7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: zuc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b8;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    pzc pzcVar = new pzc(walletTransactionPeer4.address);
                                                                    pzcVar.A0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(pzcVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new pzc(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                wo7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                wo7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: zuc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b7;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    pzc pzcVar = new pzc(walletTransactionPeer4.address);
                                                                    pzcVar.A0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(pzcVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new pzc(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                wo7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                lobVar = lobVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        lobVar = lobVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            lobVar = lobVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    lobVar4.j(z ? ue6.M0(2131742633, null) : ue6.M0(2131742658, null), wallettransactionpeeraddress.domain, new jc((byte) 10));
                                    lobVar = lobVar4;
                                } else {
                                    String M0 = z ? ue6.M0(2131742633, null) : ue6.M0(2131742658, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b6 = 0;
                                    Runnable runnable = new Runnable() { // from class: xuc
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            wo7[] wo7VarArr2 = wo7VarArr;
                                            final byte b8 = 0;
                                            switch (b7) {
                                                case 0:
                                                    wo7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: kuc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b9 = b8;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b9) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        pzc pzcVar = new pzc(wallettransactionpeeraddress3.address);
                                                                        pzcVar.A0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(pzcVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        pzc pzcVar2 = new pzc(wallettransactionpeeraddress3.address);
                                                                        pzcVar2.A0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(pzcVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    wo7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    final byte b9 = 1;
                                                    wo7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: kuc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b92 = b9;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b92) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        pzc pzcVar = new pzc(wallettransactionpeeraddress3.address);
                                                                        pzcVar.A0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(pzcVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        pzc pzcVar2 = new pzc(wallettransactionpeeraddress3.address);
                                                                        pzcVar2.A0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(pzcVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    wo7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = ue6.M0(2131742640, null);
                                    if (qhcVar != null) {
                                        xucVar = null;
                                    } else {
                                        final byte b7 = 1;
                                        xucVar = new Runnable() { // from class: xuc
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b7;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                wo7[] wo7VarArr2 = wo7VarArr;
                                                final byte b8 = 0;
                                                switch (b72) {
                                                    case 0:
                                                        wo7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: kuc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b8;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            pzc pzcVar = new pzc(wallettransactionpeeraddress3.address);
                                                                            pzcVar.A0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(pzcVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            pzc pzcVar2 = new pzc(wallettransactionpeeraddress3.address);
                                                                            pzcVar2.A0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(pzcVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        wo7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        final byte b9 = 1;
                                                        wo7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: kuc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b9;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            pzc pzcVar = new pzc(wallettransactionpeeraddress3.address);
                                                                            pzcVar.A0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(pzcVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            pzc pzcVar2 = new pzc(wallettransactionpeeraddress3.address);
                                                                            pzcVar2.A0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(pzcVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        wo7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    lobVar4.i(M0, str, runnable, M02, xucVar);
                                    lobVar = lobVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = rx7.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    lobVar.g(ue6.M0(2131742688, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r14 = 0;
                        lobVar.g(ue6.M0(z8 ? 2131749490 : 2131749488, null), qx7.j(j2), null, null);
                    } else {
                        r14 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        lobVar.g(ue6.M0(2131749489, r14), qx7.k(c2.i), r14, r14);
                    }
                    if (i6 > 0) {
                        lobVar.g(ue6.M0(2131749492, r14), ue6.Q(i6), r14, r14);
                    }
                    if (c2.k) {
                        lobVar.g(ue6.M0(2131749494, r14), qx7.j(c2.h), r14, r14);
                    }
                    if (str2 != null) {
                        final byte b8 = 0;
                        lobVar.k(ue6.M0(c2.m, r14), dwc.o0(str2, new Runnable() { // from class: yuc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b9 = b8;
                                atb atbVar2 = atbVar;
                                wo7[] wo7VarArr2 = wo7VarArr;
                                switch (b9) {
                                    case 0:
                                        new p31(wo7VarArr2[0].E, atbVar2).Q(R.raw.copy, 36, ue6.M0(2131742839, null)).k(false);
                                        break;
                                    default:
                                        new p31(wo7VarArr2[0].E, atbVar2).Q(R.raw.copy, 36, ue6.M0(2131742839, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    e65 c3 = e65.c(i3);
                    lobVar.g(ue6.M0(2131742587, null), ue6.M0(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? 2131742593 : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? 2131742591 : 2131742592, null), null, null);
                    if ((wallettransaction.peer instanceof d65) || (!wallettransaction.pending && c3.d(wallettransaction))) {
                        context2 = context;
                        lvc lvcVar = new lvc(context2, c3);
                        lvcVar.setGravity(16);
                        lvcVar.setIncludeFontPadding(false);
                        lvcVar.setTextSize(1, 14.0f);
                        cub.X(lvcVar, etb.G6, atbVar);
                        lobVar.d(lvcVar, ue6.M0(2131742584, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b9 = 1;
                            final byte b10 = 0;
                            lobVar.k(ue6.M0(2131742841, null), dwc.o0(walletTransactionPeer.address, new Runnable() { // from class: yuc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b92 = b9;
                                    atb atbVar2 = atbVar;
                                    wo7[] wo7VarArr2 = wo7VarArr;
                                    switch (b92) {
                                        case 0:
                                            new p31(wo7VarArr2[0].E, atbVar2).Q(R.raw.copy, 36, ue6.M0(2131742839, null)).k(false);
                                            break;
                                        default:
                                            new p31(wo7VarArr2[0].E, atbVar2).Q(R.raw.copy, 36, ue6.M0(2131742839, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(qhcVar != null && !(!z3 && fg7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !rgc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? ue6.M0(2131742640, null) : null, new Runnable() { // from class: wuc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b10;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    wo7[] wo7VarArr2 = wo7VarArr;
                                    final byte b72 = 0;
                                    switch (b62) {
                                        case 0:
                                            final byte b82 = 1;
                                            wo7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: zuc
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b82;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                pzc pzcVar = new pzc(walletTransactionPeer4.address);
                                                                pzcVar.A0(walletTransactionPeer4.domain);
                                                                S.presentFragment(pzcVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new pzc(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            wo7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            wo7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: zuc
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b72;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                pzc pzcVar = new pzc(walletTransactionPeer4.address);
                                                                pzcVar.A0(walletTransactionPeer4.domain);
                                                                S.presentFragment(pzcVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new pzc(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            wo7VarArr2[0].dismiss();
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
                            cub.X(textViewArr[0], !z2 ? etb.z6 : etb.G6, atbVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(dwc.p0(i3, j, atbVar));
                            r11 = 0;
                            lobVar.d(textViewArr[0], ue6.M0(2131742758, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            zn2 zn2Var = new zn2(R.drawable.wallet_gram_small, 2);
                            zn2Var.d = false;
                            zn2Var.c(gl.M(16.0f));
                            float M = gl.M(1.0f);
                            zn2Var.r = 0.0f;
                            zn2Var.s = M;
                            spannableStringBuilder3.setSpan(zn2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) ue6.M0(2131742755, null));
                            lobVar.f(ue6.M0(2131742758, null), spannableStringBuilder3, "?", new bb7((Object) context2, (Object) atbVar, i3, abs2, (byte) 21), null);
                            r11 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            cub.X(textViewArr[0], !z2 ? etb.z6 : etb.G6, atbVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(dwc.p0(i3, j, atbVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(ue6.M0(2131748522, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new de6(gl.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r11 = 0;
                            lobVar.d(textViewArr[0], ue6.M0(2131742758, null));
                        }
                        if (wallettransaction.date == 0) {
                            lobVar.g(ue6.M0(2131742782, r11), ue6.Q(wallettransaction.date), r11, r11);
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
                lobVar.k(ue6.M0(2131742841, null), dwc.o0(walletTransactionPeer.address, new Runnable() { // from class: yuc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b922 = b92;
                        atb atbVar2 = atbVar;
                        wo7[] wo7VarArr2 = wo7VarArr;
                        switch (b922) {
                            case 0:
                                new p31(wo7VarArr2[0].E, atbVar2).Q(R.raw.copy, 36, ue6.M0(2131742839, null)).k(false);
                                break;
                            default:
                                new p31(wo7VarArr2[0].E, atbVar2).Q(R.raw.copy, 36, ue6.M0(2131742839, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(qhcVar != null && !(!z3 && fg7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !rgc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? ue6.M0(2131742640, null) : null, new Runnable() { // from class: wuc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b62 = b102;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        wo7[] wo7VarArr2 = wo7VarArr;
                        final byte b72 = 0;
                        switch (b62) {
                            case 0:
                                final byte b82 = 1;
                                wo7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: zuc
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b82;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    pzc pzcVar = new pzc(walletTransactionPeer4.address);
                                                    pzcVar.A0(walletTransactionPeer4.domain);
                                                    S.presentFragment(pzcVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new pzc(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                wo7VarArr2[0].dismiss();
                                break;
                            default:
                                wo7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: zuc
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b72;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    pzc pzcVar = new pzc(walletTransactionPeer4.address);
                                                    pzcVar.A0(walletTransactionPeer4.domain);
                                                    S.presentFragment(pzcVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new pzc(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                wo7VarArr2[0].dismiss();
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
