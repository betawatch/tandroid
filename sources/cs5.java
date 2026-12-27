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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cs5 implements ege {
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

    public /* synthetic */ cs5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
    /* JADX WARN: Type inference failed for: r11v10, types: [vue] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v18, types: [java.lang.String, mld[], u71[]] */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [nld] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.String, mld[], u71[]] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r16v4, types: [nld] */
    /* JADX WARN: Type inference failed for: r3v22, types: [uue] */
    @Override // ege
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        xy7 xy7Var;
        a11 a11Var;
        xy7 xy7Var2;
        a11 a11Var2;
        int i2;
        char c;
        xy7 xy7Var3;
        a11 a11Var3;
        int i3;
        vue vueVar;
        nld nldVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r11;
        x88 c2;
        ?? r14;
        xy7 xy7Var4;
        a11 a11Var4;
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
                mm6 mm6Var = (mm6) obj7;
                me meVar = (me) viewGroup;
                me meVar2 = (me) obj5;
                me meVar3 = (me) obj4;
                ds5 ds5Var = (ds5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((y71) view).i(xhb.h1(false, oo6.a0(null, null, 2131744609, oo6.E(intValue, ',')), (gr2[]) obj8), true, true);
                mm6Var.g = jArr[0];
                ((hm6) obj6).set(mm6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = es5.b(i4, intValue2, 0);
                int b3 = es5.b(i4, num.intValue(), 1);
                int b4 = es5.b(i4, num.intValue(), 2);
                ((ip) meVar.b).c(b2 >= 60 ? oo6.a0(null, null, 2131744833, Integer.valueOf(b2 / 60)) : oo6.a0(null, null, 2131744831, Integer.valueOf(b2)), true, true);
                ((ip) meVar2.b).c(oo6.E(b3, ','), true, true);
                ((ip) meVar3.b).c(oo6.E(b4, ','), true, true);
                ds5Var.f(es5.b(i4, num.intValue(), 3), es5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                dve dveVar = (dve) view;
                TextView textView = (TextView) obj8;
                final xy7[] xy7VarArr = (xy7[]) obj7;
                final bqd bqdVar = (bqd) obj6;
                nld nldVar2 = (nld) viewGroup;
                zfe zfeVar = (zfe) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                final byte b5 = 1;
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof qne) && ((qne) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                dveVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(oo6.M0(2131742370, null));
                    if (z6 && (xy7Var4 = xy7VarArr[0]) != null && (a11Var4 = xy7Var4.n1) != null) {
                        a11Var4.setTitle(oo6.M0(2131742384, null));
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
                    if (z6 && (xy7Var = xy7VarArr[0]) != null && (a11Var = xy7Var.n1) != null) {
                        a11Var.setTitle(c.r("Grams", c.w(c.u(abs, false), 0.75f), 2131749149));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        hrd.X(dveVar, z5 ? fqd.t6 : fqd.xi, bqdVar);
                        i = i5;
                        SpannableStringBuilder w = c.w(c.u(abs, false), 0.75f);
                        w.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            w.setSpan(new ForegroundColorSpan(fqd.u0(z4 ? fqd.dk : fqd.A6, bqdVar)), 0, w.length(), 33);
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
                        dveVar.setText(spannableStringBuilder);
                        CharSequence s = c.F(i).s(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? oo6.M0(2131742565, null) : sde.a(textView, oo6.M0(2131742436, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(fqd.u0(wallettransaction.failed ? fqd.j7 : fqd.h6, bqdVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(oo6.V(null, null, 2131742347, s, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(s);
                        }
                        if (z6 && (xy7Var3 = xy7VarArr[c]) != null && (a11Var3 = xy7Var3.n1) != null) {
                            a11Var3.setTitle(c.r("Grams", w, 2131749149));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (xy7Var2 = xy7VarArr[0]) != null && (a11Var2 = xy7Var2.n1) != null) {
                            a11Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? oo6.M0(2131742619, null) : wallettransaction.nft.name);
                        }
                    }
                }
                nldVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                byte b6 = 9;
                byte b7 = 10;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    TLRPC.User b22 = wp7.w1(i).b2(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (b22 != null && !nee.C(b22.id)) {
                        nldVar2.n(z ? oo6.M0(2131742437, null) : oo6.M0(2131742462, null), i, wallettransactionpeeruser.user_id, new nke(zfeVar, xy7VarArr, wallettransactionpeeruser, b6), oo6.M0(2131742444, null), zfeVar != null ? null : new pse(xy7VarArr, b22, b7));
                    }
                    nld nldVar3 = nldVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        nldVar3.j(oo6.M0(2131742572, null), wallettransactionpeeruser.domain, new nke(xy7VarArr, b22, wallettransactionpeeruser, b7));
                    }
                    i3 = i;
                    nldVar = nldVar3;
                } else {
                    nld nldVar4 = nldVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (wp7.w1(i).O0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            nldVar4.o(z ? oo6.M0(2131742437, null) : oo6.M0(2131742462, null), i, -walletTransactionPeer2.channel_id, new nke(zfeVar, xy7VarArr, walletTransactionPeer2, (byte) 11));
                        }
                        i3 = i;
                        nldVar = nldVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            nldVar = nldVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                nldVar4.j(oo6.M0(2131742572, null), walletTransactionPeer2.domain, new Runnable() { // from class: uue
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        xy7[] xy7VarArr2 = xy7VarArr;
                                        final byte b9 = 0;
                                        switch (b8) {
                                            case 0:
                                                final byte b10 = 1;
                                                xy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: iue
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b11 = b10;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b11) {
                                                            case 0:
                                                                e T = LaunchActivity.T();
                                                                if (T != null) {
                                                                    nze nzeVar = new nze(walletTransactionPeer4.address);
                                                                    nzeVar.I0(walletTransactionPeer4.domain);
                                                                    T.presentFragment(nzeVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(new nze(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                xy7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                xy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: iue
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b11 = b9;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b11) {
                                                            case 0:
                                                                e T = LaunchActivity.T();
                                                                if (T != null) {
                                                                    nze nzeVar = new nze(walletTransactionPeer4.address);
                                                                    nzeVar.I0(walletTransactionPeer4.domain);
                                                                    T.presentFragment(nzeVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(new nze(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                xy7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                nldVar = nldVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        nldVar = nldVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            nldVar = nldVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    nldVar4.j(z ? oo6.M0(2131742437, null) : oo6.M0(2131742462, null), wallettransactionpeeraddress.domain, new wd((byte) 10));
                                    nldVar = nldVar4;
                                } else {
                                    String M0 = z ? oo6.M0(2131742437, null) : oo6.M0(2131742462, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b8 = 0;
                                    Runnable runnable = new Runnable() { // from class: vue
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b8;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            xy7[] xy7VarArr2 = xy7VarArr;
                                            final byte b10 = 0;
                                            switch (b9) {
                                                case 0:
                                                    final byte b11 = 1;
                                                    xy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: hue
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b12 = b11;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b12) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        nze nzeVar = new nze(wallettransactionpeeraddress3.address);
                                                                        nzeVar.I0(wallettransactionpeeraddress3.domain);
                                                                        T.presentFragment(nzeVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        nze nzeVar2 = new nze(wallettransactionpeeraddress3.address);
                                                                        nzeVar2.I0(wallettransactionpeeraddress3.domain);
                                                                        T2.presentFragment(nzeVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    xy7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    xy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: hue
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b12 = b10;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b12) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        nze nzeVar = new nze(wallettransactionpeeraddress3.address);
                                                                        nzeVar.I0(wallettransactionpeeraddress3.domain);
                                                                        T.presentFragment(nzeVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        nze nzeVar2 = new nze(wallettransactionpeeraddress3.address);
                                                                        nzeVar2.I0(wallettransactionpeeraddress3.domain);
                                                                        T2.presentFragment(nzeVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    xy7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = oo6.M0(2131742444, null);
                                    if (zfeVar != null) {
                                        vueVar = null;
                                    } else {
                                        final byte b9 = 1;
                                        vueVar = new Runnable() { // from class: vue
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b92 = b9;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                xy7[] xy7VarArr2 = xy7VarArr;
                                                final byte b10 = 0;
                                                switch (b92) {
                                                    case 0:
                                                        final byte b11 = 1;
                                                        xy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: hue
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b12 = b11;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b12) {
                                                                    case 0:
                                                                        e T = LaunchActivity.T();
                                                                        if (T != null) {
                                                                            nze nzeVar = new nze(wallettransactionpeeraddress3.address);
                                                                            nzeVar.I0(wallettransactionpeeraddress3.domain);
                                                                            T.presentFragment(nzeVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e T2 = LaunchActivity.T();
                                                                        if (T2 != null) {
                                                                            nze nzeVar2 = new nze(wallettransactionpeeraddress3.address);
                                                                            nzeVar2.I0(wallettransactionpeeraddress3.domain);
                                                                            T2.presentFragment(nzeVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        xy7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        xy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: hue
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b12 = b10;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b12) {
                                                                    case 0:
                                                                        e T = LaunchActivity.T();
                                                                        if (T != null) {
                                                                            nze nzeVar = new nze(wallettransactionpeeraddress3.address);
                                                                            nzeVar.I0(wallettransactionpeeraddress3.domain);
                                                                            T.presentFragment(nzeVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e T2 = LaunchActivity.T();
                                                                        if (T2 != null) {
                                                                            nze nzeVar2 = new nze(wallettransactionpeeraddress3.address);
                                                                            nzeVar2.I0(wallettransactionpeeraddress3.domain);
                                                                            T2.presentFragment(nzeVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        xy7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    nldVar4.i(M0, str, runnable, M02, vueVar);
                                    nldVar = nldVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = x88.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    nldVar.g(oo6.M0(2131742493, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r14 = 0;
                        nldVar.g(oo6.M0(z8 ? 2131749398 : 2131749396, null), w88.l(j2), null, null);
                    } else {
                        r14 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        nldVar.g(oo6.M0(2131749397, r14), w88.m(c2.i), r14, r14);
                    }
                    if (i6 > 0) {
                        nldVar.g(oo6.M0(2131749400, r14), oo6.Q(i6), r14, r14);
                    }
                    if (c2.k) {
                        nldVar.g(oo6.M0(2131749402, r14), w88.l(c2.h), r14, r14);
                    }
                    if (str2 != null) {
                        final byte b10 = 0;
                        nldVar.k(oo6.M0(c2.m, r14), bwe.w0(str2, new Runnable() { // from class: wue
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b11 = b10;
                                bqd bqdVar2 = bqdVar;
                                xy7[] xy7VarArr2 = xy7VarArr;
                                switch (b11) {
                                    case 0:
                                        new w51(xy7VarArr2[0].H, bqdVar2).Q(R.raw.copy, 36, oo6.M0(2131742645, null)).k(false);
                                        break;
                                    default:
                                        new w51(xy7VarArr2[0].H, bqdVar2).Q(R.raw.copy, 36, oo6.M0(2131742645, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    hfc hfcVar = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    bf5 e = bf5.e(i3);
                    nldVar.g(oo6.M0(2131742388, null), oo6.M0(hfcVar == hfc.a ? 2131742397 : hfcVar == hfc.c ? 2131742395 : 2131742396, null), null, null);
                    if ((wallettransaction.peer instanceof af5) || (!wallettransaction.pending && e.g(wallettransaction))) {
                        context2 = context;
                        ive iveVar = new ive(context2, e);
                        iveVar.setGravity(16);
                        iveVar.setIncludeFontPadding(false);
                        iveVar.setTextSize(1, 14.0f);
                        hrd.X(iveVar, fqd.A6, bqdVar);
                        nldVar.d(iveVar, oo6.M0(2131742385, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b11 = 1;
                            final byte b12 = 0;
                            nldVar.k(oo6.M0(2131742647, null), bwe.w0(walletTransactionPeer.address, new Runnable() { // from class: wue
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b112 = b11;
                                    bqd bqdVar2 = bqdVar;
                                    xy7[] xy7VarArr2 = xy7VarArr;
                                    switch (b112) {
                                        case 0:
                                            new w51(xy7VarArr2[0].H, bqdVar2).Q(R.raw.copy, 36, oo6.M0(2131742645, null)).k(false);
                                            break;
                                        default:
                                            new w51(xy7VarArr2[0].H, bqdVar2).Q(R.raw.copy, 36, oo6.M0(2131742645, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(zfeVar != null && !(!z3 && wp7.w1(i3).b2(Long.valueOf(walletTransactionPeer.user_id)) != null && !nee.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? oo6.M0(2131742444, null) : null, new Runnable() { // from class: uue
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b12;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    xy7[] xy7VarArr2 = xy7VarArr;
                                    final byte b92 = 0;
                                    switch (b82) {
                                        case 0:
                                            final byte b102 = 1;
                                            xy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: iue
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b112 = b102;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b112) {
                                                        case 0:
                                                            e T = LaunchActivity.T();
                                                            if (T != null) {
                                                                nze nzeVar = new nze(walletTransactionPeer4.address);
                                                                nzeVar.I0(walletTransactionPeer4.domain);
                                                                T.presentFragment(nzeVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(new nze(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            xy7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            xy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: iue
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b112 = b92;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b112) {
                                                        case 0:
                                                            e T = LaunchActivity.T();
                                                            if (T != null) {
                                                                nze nzeVar = new nze(walletTransactionPeer4.address);
                                                                nzeVar.I0(walletTransactionPeer4.domain);
                                                                T.presentFragment(nzeVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(new nze(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            xy7VarArr2[0].dismiss();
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
                            hrd.X(textViewArr[0], !z2 ? fqd.t6 : fqd.A6, bqdVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(bwe.x0(i3, j, bqdVar));
                            r11 = 0;
                            nldVar.d(textViewArr[0], oo6.M0(2131742563, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            gr2 gr2Var = new gr2(R.drawable.wallet_gram_small, 2);
                            gr2Var.d = false;
                            gr2Var.c(an.M(16.0f));
                            float M = an.M(1.0f);
                            gr2Var.r = 0.0f;
                            gr2Var.s = M;
                            spannableStringBuilder3.setSpan(gr2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) oo6.M0(2131742560, null));
                            nldVar.f(oo6.M0(2131742563, null), spannableStringBuilder3, "?", new kk7((Object) context2, (Object) bqdVar, i3, abs2, (byte) 22), null);
                            r11 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            hrd.X(textViewArr[0], !z2 ? fqd.t6 : fqd.A6, bqdVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(bwe.x0(i3, j, bqdVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(oo6.M0(2131748418, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new xn6(an.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r11 = 0;
                            nldVar.d(textViewArr[0], oo6.M0(2131742563, null));
                        }
                        if (wallettransaction.date == 0) {
                            nldVar.g(oo6.M0(2131742587, r11), oo6.Q(wallettransaction.date), r11, r11);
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
                nldVar.k(oo6.M0(2131742647, null), bwe.w0(walletTransactionPeer.address, new Runnable() { // from class: wue
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b1122 = b112;
                        bqd bqdVar2 = bqdVar;
                        xy7[] xy7VarArr2 = xy7VarArr;
                        switch (b1122) {
                            case 0:
                                new w51(xy7VarArr2[0].H, bqdVar2).Q(R.raw.copy, 36, oo6.M0(2131742645, null)).k(false);
                                break;
                            default:
                                new w51(xy7VarArr2[0].H, bqdVar2).Q(R.raw.copy, 36, oo6.M0(2131742645, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(zfeVar != null && !(!z3 && wp7.w1(i3).b2(Long.valueOf(walletTransactionPeer.user_id)) != null && !nee.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? oo6.M0(2131742444, null) : null, new Runnable() { // from class: uue
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b82 = b122;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        xy7[] xy7VarArr2 = xy7VarArr;
                        final byte b92 = 0;
                        switch (b82) {
                            case 0:
                                final byte b102 = 1;
                                xy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: iue
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1122 = b102;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1122) {
                                            case 0:
                                                e T = LaunchActivity.T();
                                                if (T != null) {
                                                    nze nzeVar = new nze(walletTransactionPeer4.address);
                                                    nzeVar.I0(walletTransactionPeer4.domain);
                                                    T.presentFragment(nzeVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    T2.presentFragment(new nze(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                xy7VarArr2[0].dismiss();
                                break;
                            default:
                                xy7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: iue
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b1122 = b92;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b1122) {
                                            case 0:
                                                e T = LaunchActivity.T();
                                                if (T != null) {
                                                    nze nzeVar = new nze(walletTransactionPeer4.address);
                                                    nzeVar.I0(walletTransactionPeer4.domain);
                                                    T.presentFragment(nzeVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    T2.presentFragment(new nze(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                xy7VarArr2[0].dismiss();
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
