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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol5 implements xkc {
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

    public /* synthetic */ ol5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
    /* JADX WARN: Type inference failed for: r10v9, types: [ayc] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [qrb] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13, types: [h61[], java.lang.String, prb[]] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v6, types: [h61[], java.lang.String, prb[]] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r16v4, types: [qrb] */
    /* JADX WARN: Type inference failed for: r3v34, types: [zxc] */
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        yq7 yq7Var;
        sz0 sz0Var;
        yq7 yq7Var2;
        sz0 sz0Var2;
        int i2;
        char c;
        yq7 yq7Var3;
        sz0 sz0Var3;
        int i3;
        ayc aycVar;
        qrb qrbVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r14;
        r08 c2;
        ?? r142;
        yq7 yq7Var4;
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
                hf6 hf6Var = (hf6) obj7;
                jd jdVar = (jd) viewGroup;
                jd jdVar2 = (jd) obj5;
                jd jdVar3 = (jd) obj4;
                pl5 pl5Var = (pl5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((l61) view).i(t7b.a1(false, jh6.a0(null, null, 2131744732, jh6.E(intValue, ',')), (wo2[]) obj8), true, true);
                hf6Var.g = jArr[0];
                ((cf6) obj6).set(hf6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = ql5.b(i4, intValue2, 0);
                int b3 = ql5.b(i4, num.intValue(), 1);
                int b4 = ql5.b(i4, num.intValue(), 2);
                ((io) jdVar.b).c(b2 >= 60 ? jh6.a0(null, null, 2131744956, Integer.valueOf(b2 / 60)) : jh6.a0(null, null, 2131744954, Integer.valueOf(b2)), true, true);
                ((io) jdVar2.b).c(jh6.E(b3, ','), true, true);
                ((io) jdVar3.b).c(jh6.E(b4, ','), true, true);
                pl5Var.f(ql5.b(i4, num.intValue(), 3), ql5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                jyc jycVar = (jyc) view;
                TextView textView = (TextView) obj8;
                final yq7[] yq7VarArr = (yq7[]) obj7;
                final ewb ewbVar = (ewb) obj6;
                qrb qrbVar2 = (qrb) viewGroup;
                skc skcVar = (skc) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                final byte b5 = 1;
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof crc) && ((crc) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                jycVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(jh6.M0(2131742501, null));
                    if (z6 && (yq7Var4 = yq7VarArr[0]) != null && (sz0Var4 = yq7Var4.k1) != null) {
                        sz0Var4.setTitle(jh6.M0(2131742515, null));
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
                    if (z6 && (yq7Var = yq7VarArr[0]) != null && (sz0Var = yq7Var.k1) != null) {
                        sz0Var.setTitle(c.p("Grams", c.u(c.s(abs, false), 0.75f), 2131749237));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        hxb.X(jycVar, z5 ? jwb.z6 : jwb.Di, ewbVar);
                        i = i5;
                        SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                        u.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            u.setSpan(new ForegroundColorSpan(jwb.w0(z4 ? jwb.jk : jwb.G6, ewbVar)), 0, u.length(), 33);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) c.p("Grams", u, 2131749237));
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
                        jycVar.setText(spannableStringBuilder);
                        CharSequence q = c.D(i).q(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? jh6.M0(2131742692, null) : vic.a(textView, jh6.M0(2131742564, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(jwb.w0(wallettransaction.failed ? jwb.p7 : jwb.n6, ewbVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(jh6.V(null, null, 2131742478, q, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(q);
                        }
                        if (z6 && (yq7Var3 = yq7VarArr[c]) != null && (sz0Var3 = yq7Var3.k1) != null) {
                            sz0Var3.setTitle(c.p("Grams", u, 2131749237));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (yq7Var2 = yq7VarArr[0]) != null && (sz0Var2 = yq7Var2.k1) != null) {
                            sz0Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? jh6.M0(2131742746, null) : wallettransaction.nft.name);
                        }
                    }
                }
                qrbVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                byte b6 = 10;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (X1 != null && !rjc.C(X1.id)) {
                        qrbVar2.n(z ? jh6.M0(2131742565, null) : jh6.M0(2131742590, null), i, wallettransactionpeeruser.user_id, new ezb(skcVar, yq7VarArr, wallettransactionpeeruser, (byte) 27), jh6.M0(2131742572, null), skcVar != null ? null : new xvc(yq7VarArr, X1, b6));
                    }
                    qrb qrbVar3 = qrbVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        qrbVar3.j(jh6.M0(2131742699, null), wallettransactionpeeruser.domain, new ezb(yq7VarArr, X1, wallettransactionpeeruser, (byte) 28));
                    }
                    i3 = i;
                    qrbVar = qrbVar3;
                } else {
                    qrb qrbVar4 = qrbVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (li7.s1(i).M0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            qrbVar4.o(z ? jh6.M0(2131742565, null) : jh6.M0(2131742590, null), i, -walletTransactionPeer2.channel_id, new ezb(skcVar, yq7VarArr, walletTransactionPeer2, (byte) 29));
                        }
                        i3 = i;
                        qrbVar = qrbVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            qrbVar = qrbVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                qrbVar4.j(jh6.M0(2131742699, null), walletTransactionPeer2.domain, new Runnable() { // from class: zxc
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        yq7[] yq7VarArr2 = yq7VarArr;
                                        final byte b8 = 0;
                                        switch (b7) {
                                            case 0:
                                                final byte b9 = 1;
                                                yq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cyc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b10 = b9;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b10) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    p2d p2dVar = new p2d(walletTransactionPeer4.address);
                                                                    p2dVar.B0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(p2dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new p2d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                yq7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                yq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cyc
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b10 = b8;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b10) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    p2d p2dVar = new p2d(walletTransactionPeer4.address);
                                                                    p2dVar.B0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(p2dVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new p2d(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                yq7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                qrbVar = qrbVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        qrbVar = qrbVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            qrbVar = qrbVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    qrbVar4.j(z ? jh6.M0(2131742565, null) : jh6.M0(2131742590, null), wallettransactionpeeraddress.domain, new uc((byte) 10));
                                    qrbVar = qrbVar4;
                                } else {
                                    String M0 = z ? jh6.M0(2131742565, null) : jh6.M0(2131742590, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b7 = 0;
                                    Runnable runnable = new Runnable() { // from class: ayc
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            yq7[] yq7VarArr2 = yq7VarArr;
                                            final byte b9 = 0;
                                            switch (b8) {
                                                case 0:
                                                    yq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: mxc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b10 = b9;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b10) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        p2d p2dVar = new p2d(wallettransactionpeeraddress3.address);
                                                                        p2dVar.B0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(p2dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        p2d p2dVar2 = new p2d(wallettransactionpeeraddress3.address);
                                                                        p2dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(p2dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    yq7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    final byte b10 = 1;
                                                    yq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: mxc
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b102 = b10;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b102) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        p2d p2dVar = new p2d(wallettransactionpeeraddress3.address);
                                                                        p2dVar.B0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(p2dVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        p2d p2dVar2 = new p2d(wallettransactionpeeraddress3.address);
                                                                        p2dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(p2dVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    yq7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = jh6.M0(2131742572, null);
                                    if (skcVar != null) {
                                        aycVar = null;
                                    } else {
                                        final byte b8 = 1;
                                        aycVar = new Runnable() { // from class: ayc
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b82 = b8;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                yq7[] yq7VarArr2 = yq7VarArr;
                                                final byte b9 = 0;
                                                switch (b82) {
                                                    case 0:
                                                        yq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: mxc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b102 = b9;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b102) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            p2d p2dVar = new p2d(wallettransactionpeeraddress3.address);
                                                                            p2dVar.B0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(p2dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            p2d p2dVar2 = new p2d(wallettransactionpeeraddress3.address);
                                                                            p2dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(p2dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        yq7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        final byte b10 = 1;
                                                        yq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: mxc
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b102 = b10;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b102) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            p2d p2dVar = new p2d(wallettransactionpeeraddress3.address);
                                                                            p2dVar.B0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(p2dVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            p2d p2dVar2 = new p2d(wallettransactionpeeraddress3.address);
                                                                            p2dVar2.B0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(p2dVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        yq7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    qrbVar4.i(M0, str, runnable, M02, aycVar);
                                    qrbVar = qrbVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = r08.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    qrbVar.g(jh6.M0(2131742620, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r142 = 0;
                        qrbVar.g(jh6.M0(z8 ? 2131749474 : 2131749472, null), q08.l(j2), null, null);
                    } else {
                        r142 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        qrbVar.g(jh6.M0(2131749473, r142), q08.m(c2.i), r142, r142);
                    }
                    if (i6 > 0) {
                        qrbVar.g(jh6.M0(2131749476, r142), jh6.Q(i6), r142, r142);
                    }
                    if (c2.k) {
                        qrbVar.g(jh6.M0(2131749478, r142), q08.l(c2.h), r142, r142);
                    }
                    if (str2 != null) {
                        final byte b9 = 0;
                        qrbVar.k(jh6.M0(c2.m, r142), hzc.p0(str2, new Runnable() { // from class: byc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b10 = b9;
                                ewb ewbVar2 = ewbVar;
                                yq7[] yq7VarArr2 = yq7VarArr;
                                switch (b10) {
                                    case 0:
                                        new m41(yq7VarArr2[0].E, ewbVar2).Q(R.raw.copy, 36, jh6.M0(2131742771, null)).k(false);
                                        break;
                                    default:
                                        new m41(yq7VarArr2[0].E, ewbVar2).Q(R.raw.copy, 36, jh6.M0(2131742771, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    s85 c3 = s85.c(i3);
                    qrbVar.g(jh6.M0(2131742519, null), jh6.M0(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? 2131742525 : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? 2131742523 : 2131742524, null), null, null);
                    if ((wallettransaction.peer instanceof r85) || (!wallettransaction.pending && c3.d(wallettransaction))) {
                        context2 = context;
                        pyc pycVar = new pyc(context2, c3);
                        pycVar.setGravity(16);
                        pycVar.setIncludeFontPadding(false);
                        pycVar.setTextSize(1, 14.0f);
                        hxb.X(pycVar, jwb.G6, ewbVar);
                        qrbVar.d(pycVar, jh6.M0(2131742516, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b10 = 1;
                            final byte b11 = 0;
                            qrbVar.k(jh6.M0(2131742773, null), hzc.p0(walletTransactionPeer.address, new Runnable() { // from class: byc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b102 = b10;
                                    ewb ewbVar2 = ewbVar;
                                    yq7[] yq7VarArr2 = yq7VarArr;
                                    switch (b102) {
                                        case 0:
                                            new m41(yq7VarArr2[0].E, ewbVar2).Q(R.raw.copy, 36, jh6.M0(2131742771, null)).k(false);
                                            break;
                                        default:
                                            new m41(yq7VarArr2[0].E, ewbVar2).Q(R.raw.copy, 36, jh6.M0(2131742771, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(skcVar != null && !(!z3 && li7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !rjc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? jh6.M0(2131742572, null) : null, new Runnable() { // from class: zxc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b72 = b11;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    yq7[] yq7VarArr2 = yq7VarArr;
                                    final byte b82 = 0;
                                    switch (b72) {
                                        case 0:
                                            final byte b92 = 1;
                                            yq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cyc
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b102 = b92;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b102) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                p2d p2dVar = new p2d(walletTransactionPeer4.address);
                                                                p2dVar.B0(walletTransactionPeer4.domain);
                                                                S.presentFragment(p2dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new p2d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            yq7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            yq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cyc
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b102 = b82;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b102) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                p2d p2dVar = new p2d(walletTransactionPeer4.address);
                                                                p2dVar.B0(walletTransactionPeer4.domain);
                                                                S.presentFragment(p2dVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new p2d(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            yq7VarArr2[0].dismiss();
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
                            hxb.X(textViewArr[0], !z2 ? jwb.z6 : jwb.G6, ewbVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(hzc.q0(i3, j, ewbVar));
                            r14 = 0;
                            qrbVar.d(textViewArr[0], jh6.M0(2131742690, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            wo2 wo2Var = new wo2(R.drawable.wallet_gram_small, 2);
                            wo2Var.d = false;
                            wo2Var.c(am.M(16.0f));
                            float M = am.M(1.0f);
                            wo2Var.r = 0.0f;
                            wo2Var.s = M;
                            spannableStringBuilder3.setSpan(wo2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) jh6.M0(2131742687, null));
                            qrbVar.f(jh6.M0(2131742690, null), spannableStringBuilder3, "?", new gd7((Object) context2, (Object) ewbVar, i3, abs2, (byte) 21), null);
                            r14 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            hxb.X(textViewArr[0], !z2 ? jwb.z6 : jwb.G6, ewbVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(hzc.q0(i3, j, ewbVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(jh6.M0(2131748506, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new sg6(am.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r14 = 0;
                            qrbVar.d(textViewArr[0], jh6.M0(2131742690, null));
                        }
                        if (wallettransaction.date == 0) {
                            qrbVar.g(jh6.M0(2131742714, r14), jh6.Q(wallettransaction.date), r14, r14);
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
                qrbVar.k(jh6.M0(2131742773, null), hzc.p0(walletTransactionPeer.address, new Runnable() { // from class: byc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b1022 = b102;
                        ewb ewbVar2 = ewbVar;
                        yq7[] yq7VarArr2 = yq7VarArr;
                        switch (b1022) {
                            case 0:
                                new m41(yq7VarArr2[0].E, ewbVar2).Q(R.raw.copy, 36, jh6.M0(2131742771, null)).k(false);
                                break;
                            default:
                                new m41(yq7VarArr2[0].E, ewbVar2).Q(R.raw.copy, 36, jh6.M0(2131742771, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(skcVar != null && !(!z3 && li7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !rjc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? jh6.M0(2131742572, null) : null, new Runnable() { // from class: zxc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b72 = b112;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        yq7[] yq7VarArr2 = yq7VarArr;
                        final byte b82 = 0;
                        switch (b72) {
                            case 0:
                                final byte b92 = 1;
                                yq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cyc
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1022 = b92;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1022) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    p2d p2dVar = new p2d(walletTransactionPeer4.address);
                                                    p2dVar.B0(walletTransactionPeer4.domain);
                                                    S.presentFragment(p2dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new p2d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                yq7VarArr2[0].dismiss();
                                break;
                            default:
                                yq7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cyc
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1022 = b82;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1022) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    p2d p2dVar = new p2d(walletTransactionPeer4.address);
                                                    p2dVar.B0(walletTransactionPeer4.domain);
                                                    S.presentFragment(p2dVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new p2d(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                yq7VarArr2[0].dismiss();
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
