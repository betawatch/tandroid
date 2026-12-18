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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gr5 implements yvc {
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

    public /* synthetic */ gr5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0578, code lost:
    
        if (r1.preview == false) goto L237;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04f1  */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v21, types: [b71[], java.lang.String, p1c[]] */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [b71[], java.lang.String, p1c[]] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r16v4, types: [q1c] */
    /* JADX WARN: Type inference failed for: r3v28, types: [oad] */
    /* JADX WARN: Type inference failed for: r6v18, types: [pad] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [q1c] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    @Override // yvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        SpannableString[] spannableStringArr;
        TextView[] textViewArr;
        Context context;
        boolean z;
        dy7 dy7Var;
        g01 g01Var;
        dy7 dy7Var2;
        g01 g01Var2;
        boolean z2;
        int i2;
        char c;
        dy7 dy7Var3;
        g01 g01Var3;
        int i3;
        pad padVar;
        q1c q1cVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r12;
        k88 c2;
        ?? r14;
        dy7 dy7Var4;
        g01 g01Var4;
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
                ml6 ml6Var = (ml6) obj7;
                ld ldVar = (ld) viewGroup;
                ld ldVar2 = (ld) obj5;
                ld ldVar3 = (ld) obj4;
                hr5 hr5Var = (hr5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((f71) view).i(fhb.h1(false, on6.a0(null, null, 2131744680, on6.E(intValue, ',')), (mq2[]) obj8), true, true);
                ml6Var.g = jArr[0];
                ((hl6) obj6).set(ml6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = ir5.b(i4, intValue2, 0);
                int b3 = ir5.b(i4, num.intValue(), 1);
                int b4 = ir5.b(i4, num.intValue(), 2);
                ((ko) ldVar.b).c(b2 >= 60 ? on6.a0(null, null, 2131744904, Integer.valueOf(b2 / 60)) : on6.a0(null, null, 2131744902, Integer.valueOf(b2)), true, true);
                ((ko) ldVar2.b).c(on6.E(b3, ','), true, true);
                ((ko) ldVar3.b).c(on6.E(b4, ','), true, true);
                hr5Var.f(ir5.b(i4, num.intValue(), 3), ir5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                yad yadVar = (yad) view;
                TextView textView = (TextView) obj8;
                final dy7[] dy7VarArr = (dy7[]) obj7;
                final f6c f6cVar = (f6c) obj6;
                q1c q1cVar2 = (q1c) viewGroup;
                tvc tvcVar = (tvc) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr2 = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                final byte b5 = 1;
                long abs2 = Math.abs(wallettransaction.fee);
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof p3d) && ((p3d) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = z5;
                boolean z8 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                yadVar.setVisibility(z8 ? 8 : 0);
                int i5 = this.b;
                if (z8) {
                    textView.setText(on6.M0(2131742443, null));
                    if (z6 && (dy7Var4 = dy7VarArr[0]) != null && (g01Var4 = dy7Var4.n1) != null) {
                        g01Var4.setTitle(on6.M0(2131742457, null));
                    }
                    i = i5;
                    spannableStringArr = spannableStringArr2;
                    textViewArr = textViewArr2;
                    context = context3;
                    z = z4;
                } else {
                    i = i5;
                    if (wallettransaction.key_change) {
                        spannableStringArr = spannableStringArr2;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        if (z6 && (dy7Var = dy7VarArr[0]) != null && (g01Var = dy7Var.n1) != null) {
                            g01Var.setTitle(c.p("Grams", c.u(c.s(abs, false), 0.75f), 2131749192));
                        }
                    } else {
                        TL_wallet.nftItem nftitem = wallettransaction.nft;
                        if (nftitem == null) {
                            m7c.X(yadVar, z7 ? j6c.t6 : j6c.xi, f6cVar);
                            spannableStringArr = spannableStringArr2;
                            SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                            u.insert(0, (CharSequence) (z4 ? "+" : "–"));
                            if (z7) {
                                textViewArr = textViewArr2;
                                z = z4;
                            } else {
                                textViewArr = textViewArr2;
                                z = z4;
                                u.setSpan(new ForegroundColorSpan(j6c.u0(z4 ? j6c.dk : j6c.A6, f6cVar)), 0, u.length(), 33);
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) c.p("Grams", u, 2131749192));
                            int indexOf = TextUtils.indexOf(spannableStringBuilder, u);
                            int length = u.length() + indexOf;
                            if (indexOf > 0) {
                                z2 = z6;
                                context = context3;
                                i2 = 33;
                                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), 0, indexOf, 33);
                            } else {
                                context = context3;
                                z2 = z6;
                                i2 = 33;
                            }
                            if (indexOf >= 0 && length < spannableStringBuilder.length()) {
                                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), length, spannableStringBuilder.length(), i2);
                            }
                            yadVar.setText(spannableStringBuilder);
                            CharSequence q = c.D(i).q(abs, false);
                            if (z7) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? on6.M0(2131742638, null) : rtc.a(textView, on6.M0(2131742509, null)));
                                c = 0;
                                spannableStringBuilder2.setSpan(new ForegroundColorSpan(j6c.u0(wallettransaction.failed ? j6c.j7 : j6c.h6, f6cVar)), 0, spannableStringBuilder2.length(), 33);
                                textView.setText(on6.V(null, null, 2131742420, q, spannableStringBuilder2));
                            } else {
                                c = 0;
                                textView.setText(q);
                            }
                            if (z2 && (dy7Var3 = dy7VarArr[c]) != null && (g01Var3 = dy7Var3.n1) != null) {
                                g01Var3.setTitle(c.p("Grams", u, 2131749192));
                            }
                        } else {
                            spannableStringArr = spannableStringArr2;
                            textViewArr = textViewArr2;
                            context = context3;
                            z = z4;
                            if (z6 && (dy7Var2 = dy7VarArr[0]) != null && (g01Var2 = dy7Var2.n1) != null) {
                                g01Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? on6.M0(2131742692, null) : wallettransaction.nft.name);
                            }
                        }
                    }
                }
                q1cVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (X1 != null && !muc.C(X1.id)) {
                        q1cVar2.n(z ? on6.M0(2131742510, null) : on6.M0(2131742535, null), i, wallettransactionpeeruser.user_id, new i4d(tvcVar, dy7VarArr, wallettransactionpeeruser, (byte) 4), on6.M0(2131742517, null), tvcVar != null ? null : new mad(dy7VarArr, X1, (byte) 2));
                    }
                    q1c q1cVar3 = q1cVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        q1cVar3.j(on6.M0(2131742645, null), wallettransactionpeeruser.domain, new i4d(dy7VarArr, X1, wallettransactionpeeruser, (byte) 5));
                    }
                    i3 = i;
                    q1cVar = q1cVar3;
                } else {
                    q1c q1cVar4 = q1cVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (ep7.s1(i).M0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            q1cVar4.o(z ? on6.M0(2131742510, null) : on6.M0(2131742535, null), i, -walletTransactionPeer2.channel_id, new i4d(tvcVar, dy7VarArr, walletTransactionPeer2, (byte) 6));
                        }
                        i3 = i;
                        q1cVar = q1cVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            q1cVar = q1cVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                q1cVar4.j(on6.M0(2131742645, null), walletTransactionPeer2.domain, new Runnable() { // from class: oad
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        dy7[] dy7VarArr2 = dy7VarArr;
                                        final byte b7 = 0;
                                        switch (b6) {
                                            case 0:
                                                final byte b8 = 1;
                                                dy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: rad
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b8;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    ffd ffdVar = new ffd(walletTransactionPeer4.address);
                                                                    ffdVar.I0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(ffdVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new ffd(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                dy7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                dy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: rad
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b7;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e S = LaunchActivity.S();
                                                                if (S != null) {
                                                                    ffd ffdVar = new ffd(walletTransactionPeer4.address);
                                                                    ffdVar.I0(walletTransactionPeer4.domain);
                                                                    S.presentFragment(ffdVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(new ffd(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                dy7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                q1cVar = q1cVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        q1cVar = q1cVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            q1cVar = q1cVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    q1cVar4.j(z ? on6.M0(2131742510, null) : on6.M0(2131742535, null), wallettransactionpeeraddress.domain, new vc((byte) 10));
                                    q1cVar = q1cVar4;
                                } else {
                                    String M0 = z ? on6.M0(2131742510, null) : on6.M0(2131742535, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b6 = 0;
                                    Runnable runnable = new Runnable() { // from class: pad
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            dy7[] dy7VarArr2 = dy7VarArr;
                                            final byte b8 = 0;
                                            switch (b7) {
                                                case 0:
                                                    dy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cad
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b9 = b8;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b9) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        ffd ffdVar = new ffd(wallettransactionpeeraddress3.address);
                                                                        ffdVar.I0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(ffdVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        ffd ffdVar2 = new ffd(wallettransactionpeeraddress3.address);
                                                                        ffdVar2.I0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(ffdVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    dy7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    final byte b9 = 1;
                                                    dy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cad
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b92 = b9;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b92) {
                                                                case 0:
                                                                    e S = LaunchActivity.S();
                                                                    if (S != null) {
                                                                        ffd ffdVar = new ffd(wallettransactionpeeraddress3.address);
                                                                        ffdVar.I0(wallettransactionpeeraddress3.domain);
                                                                        S.presentFragment(ffdVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e S2 = LaunchActivity.S();
                                                                    if (S2 != null) {
                                                                        ffd ffdVar2 = new ffd(wallettransactionpeeraddress3.address);
                                                                        ffdVar2.I0(wallettransactionpeeraddress3.domain);
                                                                        S2.presentFragment(ffdVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    dy7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = on6.M0(2131742517, null);
                                    if (tvcVar != null) {
                                        padVar = null;
                                    } else {
                                        final byte b7 = 1;
                                        padVar = new Runnable() { // from class: pad
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b7;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                dy7[] dy7VarArr2 = dy7VarArr;
                                                final byte b8 = 0;
                                                switch (b72) {
                                                    case 0:
                                                        dy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cad
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b8;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            ffd ffdVar = new ffd(wallettransactionpeeraddress3.address);
                                                                            ffdVar.I0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(ffdVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            ffd ffdVar2 = new ffd(wallettransactionpeeraddress3.address);
                                                                            ffdVar2.I0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(ffdVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        dy7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        final byte b9 = 1;
                                                        dy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cad
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b92 = b9;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b92) {
                                                                    case 0:
                                                                        e S = LaunchActivity.S();
                                                                        if (S != null) {
                                                                            ffd ffdVar = new ffd(wallettransactionpeeraddress3.address);
                                                                            ffdVar.I0(wallettransactionpeeraddress3.domain);
                                                                            S.presentFragment(ffdVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e S2 = LaunchActivity.S();
                                                                        if (S2 != null) {
                                                                            ffd ffdVar2 = new ffd(wallettransactionpeeraddress3.address);
                                                                            ffdVar2.I0(wallettransactionpeeraddress3.domain);
                                                                            S2.presentFragment(ffdVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        dy7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    q1cVar4.i(M0, str, runnable, M02, padVar);
                                    q1cVar = q1cVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = k88.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    q1cVar.g(on6.M0(2131742566, null), c2.e(), null, null);
                    boolean z9 = c2.a == 9;
                    if (j2 > 0) {
                        r14 = 0;
                        q1cVar.g(on6.M0(z9 ? 2131749441 : 2131749439, null), j88.l(j2), null, null);
                    } else {
                        r14 = 0;
                    }
                    if (z9 && c2.i > 0) {
                        q1cVar.g(on6.M0(2131749440, r14), j88.m(c2.i), r14, r14);
                    }
                    if (i6 > 0) {
                        q1cVar.g(on6.M0(2131749443, r14), on6.Q(i6), r14, r14);
                    }
                    if (c2.k) {
                        q1cVar.g(on6.M0(2131749445, r14), j88.l(c2.h), r14, r14);
                    }
                    if (str2 != null) {
                        final byte b8 = 0;
                        q1cVar.k(on6.M0(c2.m, r14), vbd.v0(str2, new Runnable() { // from class: qad
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b9 = b8;
                                f6c f6cVar2 = f6cVar;
                                dy7[] dy7VarArr2 = dy7VarArr;
                                switch (b9) {
                                    case 0:
                                        new d51(dy7VarArr2[0].H, f6cVar2).Q(R.raw.copy, 36, on6.M0(2131742718, null)).k(false);
                                        break;
                                    default:
                                        new d51(dy7VarArr2[0].H, f6cVar2).Q(R.raw.copy, 36, on6.M0(2131742718, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    TL_wallet.WalletStakingAction walletStakingAction = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    ce5 c3 = ce5.c(i3);
                    q1cVar.g(on6.M0(2131742461, null), on6.M0(walletStakingAction instanceof TL_wallet.walletStakingActionDeposit ? 2131742470 : walletStakingAction instanceof TL_wallet.walletStakingActionWithdrawPending ? 2131742468 : 2131742469, null), null, null);
                    if ((wallettransaction.peer instanceof be5) || (!wallettransaction.pending && c3.d(wallettransaction))) {
                        context2 = context;
                        dbd dbdVar = new dbd(context2, c3);
                        dbdVar.setGravity(16);
                        dbdVar.setIncludeFontPadding(false);
                        dbdVar.setTextSize(1, 14.0f);
                        m7c.X(dbdVar, j6c.A6, f6cVar);
                        q1cVar.d(dbdVar, on6.M0(2131742458, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b9 = 1;
                            final byte b10 = 0;
                            q1cVar.k(on6.M0(2131742720, null), vbd.v0(walletTransactionPeer.address, new Runnable() { // from class: qad
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b92 = b9;
                                    f6c f6cVar2 = f6cVar;
                                    dy7[] dy7VarArr2 = dy7VarArr;
                                    switch (b92) {
                                        case 0:
                                            new d51(dy7VarArr2[0].H, f6cVar2).Q(R.raw.copy, 36, on6.M0(2131742718, null)).k(false);
                                            break;
                                        default:
                                            new d51(dy7VarArr2[0].H, f6cVar2).Q(R.raw.copy, 36, on6.M0(2131742718, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(tvcVar != null && !(!z3 && ep7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !muc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? on6.M0(2131742517, null) : null, new Runnable() { // from class: oad
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b10;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    dy7[] dy7VarArr2 = dy7VarArr;
                                    final byte b72 = 0;
                                    switch (b62) {
                                        case 0:
                                            final byte b82 = 1;
                                            dy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: rad
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b82;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                ffd ffdVar = new ffd(walletTransactionPeer4.address);
                                                                ffdVar.I0(walletTransactionPeer4.domain);
                                                                S.presentFragment(ffdVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new ffd(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            dy7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            dy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: rad
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b72;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e S = LaunchActivity.S();
                                                            if (S != null) {
                                                                ffd ffdVar = new ffd(walletTransactionPeer4.address);
                                                                ffdVar.I0(walletTransactionPeer4.domain);
                                                                S.presentFragment(ffdVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(new ffd(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            dy7VarArr2[0].dismiss();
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
                            m7c.X(textViewArr[0], !z7 ? j6c.t6 : j6c.A6, f6cVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(vbd.w0(i3, j, f6cVar));
                            r12 = 0;
                            q1cVar.d(textViewArr[0], on6.M0(2131742636, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            mq2 mq2Var = new mq2(R.drawable.wallet_gram_small, 2);
                            mq2Var.d = false;
                            mq2Var.c(cm.M(16.0f));
                            float M = cm.M(1.0f);
                            mq2Var.r = 0.0f;
                            mq2Var.s = M;
                            spannableStringBuilder3.setSpan(mq2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) on6.M0(2131742633, null));
                            q1cVar.f(on6.M0(2131742636, null), spannableStringBuilder3, "?", new zj7((Object) context2, (Object) f6cVar, i3, abs2, (byte) 22), null);
                            r12 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            m7c.X(textViewArr[0], !z7 ? j6c.t6 : j6c.A6, f6cVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(vbd.w0(i3, j, f6cVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(on6.M0(2131748461, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new xm6(cm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r12 = 0;
                            q1cVar.d(textViewArr[0], on6.M0(2131742636, null));
                        }
                        if (wallettransaction.date == 0) {
                            q1cVar.g(on6.M0(2131742660, r12), on6.Q(wallettransaction.date), r12, r12);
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
                q1cVar.k(on6.M0(2131742720, null), vbd.v0(walletTransactionPeer.address, new Runnable() { // from class: qad
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b922 = b92;
                        f6c f6cVar2 = f6cVar;
                        dy7[] dy7VarArr2 = dy7VarArr;
                        switch (b922) {
                            case 0:
                                new d51(dy7VarArr2[0].H, f6cVar2).Q(R.raw.copy, 36, on6.M0(2131742718, null)).k(false);
                                break;
                            default:
                                new d51(dy7VarArr2[0].H, f6cVar2).Q(R.raw.copy, 36, on6.M0(2131742718, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(tvcVar != null && !(!z3 && ep7.s1(i3).X1(Long.valueOf(walletTransactionPeer.user_id)) != null && !muc.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? on6.M0(2131742517, null) : null, new Runnable() { // from class: oad
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b62 = b102;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        dy7[] dy7VarArr2 = dy7VarArr;
                        final byte b72 = 0;
                        switch (b62) {
                            case 0:
                                final byte b82 = 1;
                                dy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: rad
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b82;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    ffd ffdVar = new ffd(walletTransactionPeer4.address);
                                                    ffdVar.I0(walletTransactionPeer4.domain);
                                                    S.presentFragment(ffdVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new ffd(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                dy7VarArr2[0].dismiss();
                                break;
                            default:
                                dy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: rad
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b72;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e S = LaunchActivity.S();
                                                if (S != null) {
                                                    ffd ffdVar = new ffd(walletTransactionPeer4.address);
                                                    ffdVar.I0(walletTransactionPeer4.domain);
                                                    S.presentFragment(ffdVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    S2.presentFragment(new ffd(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                dy7VarArr2[0].dismiss();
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
