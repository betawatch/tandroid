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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class rm5 implements ubf {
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

    public /* synthetic */ rm5(Object obj, View view, Object obj2, Object obj3, Object obj4, int i, ViewGroup viewGroup, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
    /* JADX WARN: Type inference failed for: r10v10, types: [jhe] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v22, types: [ihe[], java.lang.String, s61[]] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [ihe[], java.lang.String, s61[]] */
    /* JADX WARN: Type inference failed for: r16v4, types: [jhe] */
    /* JADX WARN: Type inference failed for: r3v35, types: [pqf] */
    /* JADX WARN: Type inference failed for: r7v13, types: [qqf] */
    @Override // ubf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        TextView[] textViewArr;
        Context context;
        boolean z;
        boolean z2;
        kt7 kt7Var;
        a01 a01Var;
        kt7 kt7Var2;
        a01 a01Var2;
        int i2;
        char c;
        kt7 kt7Var3;
        a01 a01Var3;
        int i3;
        qqf qqfVar;
        jhe jheVar;
        Context context2;
        final TL_wallet.WalletTransactionPeer walletTransactionPeer;
        boolean z3;
        long j;
        ?? r11;
        w38 c2;
        ?? r14;
        kt7 kt7Var4;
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
                mg6 mg6Var = (mg6) obj7;
                ie ieVar = (ie) viewGroup;
                ie ieVar2 = (ie) obj5;
                ie ieVar3 = (ie) obj4;
                sm5 sm5Var = (sm5) obj3;
                boolean[] zArr = (boolean[]) obj2;
                Integer num = (Integer) obj;
                long intValue = num.intValue();
                jArr[0] = intValue;
                ((w61) view).i(l9b.h1(false, fj6.a0(null, null, 2131744576, fj6.E(intValue, ',')), (to2[]) obj8), true, true);
                mg6Var.g = jArr[0];
                ((hg6) obj6).set(mg6Var);
                int intValue2 = num.intValue();
                int i4 = this.b;
                int b2 = tm5.b(i4, intValue2, 0);
                int b3 = tm5.b(i4, num.intValue(), 1);
                int b4 = tm5.b(i4, num.intValue(), 2);
                ((vo) ieVar.b).c(b2 >= 60 ? fj6.a0(null, null, 2131744800, Integer.valueOf(b2 / 60)) : fj6.a0(null, null, 2131744798, Integer.valueOf(b2)), true, true);
                ((vo) ieVar2.b).c(fj6.E(b3, ','), true, true);
                ((vo) ieVar3.b).c(fj6.E(b4, ','), true, true);
                sm5Var.f(tm5.b(i4, num.intValue(), 3), tm5.b(i4, num.intValue(), 4), !zArr[0]);
                zArr[0] = false;
                break;
            default:
                LinearLayout linearLayout = (LinearLayout) obj9;
                yqf yqfVar = (yqf) view;
                TextView textView = (TextView) obj8;
                final kt7[] kt7VarArr = (kt7[]) obj7;
                final ule uleVar = (ule) obj6;
                jhe jheVar2 = (jhe) viewGroup;
                pbf pbfVar = (pbf) obj5;
                Context context3 = (Context) obj4;
                TextView[] textViewArr2 = (TextView[]) obj3;
                SpannableString[] spannableStringArr = (SpannableString[]) obj2;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                long abs = Math.abs(wallettransaction.amount);
                boolean z4 = wallettransaction.incoming;
                long abs2 = Math.abs(wallettransaction.fee);
                final byte b5 = 1;
                boolean z5 = wallettransaction.pending || wallettransaction.failed;
                boolean z6 = ((linearLayout.getParent() instanceof View) && (linearLayout.getParent().getParent() instanceof qjf) && ((qjf) linearLayout.getParent().getParent()).getViewPages()[0] != linearLayout.getParent()) ? false : true;
                boolean z7 = wallettransaction.amount == 0 && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking);
                yqfVar.setVisibility(z7 ? 8 : 0);
                int i5 = this.b;
                if (z7) {
                    textView.setText(fj6.M0(2131742335, null));
                    if (z6 && (kt7Var4 = kt7VarArr[0]) != null && (a01Var4 = kt7Var4.n1) != null) {
                        a01Var4.setTitle(fj6.M0(2131742349, null));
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
                    if (z6 && (kt7Var = kt7VarArr[0]) != null && (a01Var = kt7Var.n1) != null) {
                        a01Var.setTitle(c.r("Grams", c.w(c.u(abs, false), 0.75f), 2131749149));
                    }
                } else {
                    TL_wallet.nftItem nftitem = wallettransaction.nft;
                    if (nftitem == null) {
                        ane.X(yqfVar, z5 ? yle.t6 : yle.xi, uleVar);
                        i = i5;
                        SpannableStringBuilder w = c.w(c.u(abs, false), 0.75f);
                        w.insert(0, (CharSequence) (z4 ? "+" : "–"));
                        if (z5) {
                            textViewArr = textViewArr2;
                            z = z4;
                        } else {
                            textViewArr = textViewArr2;
                            z = z4;
                            w.setSpan(new ForegroundColorSpan(yle.u0(z4 ? yle.dk : yle.A6, uleVar)), 0, w.length(), 33);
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
                        yqfVar.setText(spannableStringBuilder);
                        CharSequence s = c.F(i).s(abs, false);
                        if (z2) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wallettransaction.failed ? fj6.M0(2131742530, null) : m9f.a(textView, fj6.M0(2131742401, null)));
                            c = 0;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(yle.u0(wallettransaction.failed ? yle.j7 : yle.h6, uleVar)), 0, spannableStringBuilder2.length(), 33);
                            textView.setText(fj6.V(null, null, 2131742312, s, spannableStringBuilder2));
                        } else {
                            c = 0;
                            textView.setText(s);
                        }
                        if (z6 && (kt7Var3 = kt7VarArr[c]) != null && (a01Var3 = kt7Var3.n1) != null) {
                            a01Var3.setTitle(c.r("Grams", w, 2131749149));
                        }
                    } else {
                        i = i5;
                        textViewArr = textViewArr2;
                        context = context3;
                        z = z4;
                        z2 = z5;
                        if (z6 && (kt7Var2 = kt7VarArr[0]) != null && (a01Var2 = kt7Var2.n1) != null) {
                            a01Var2.setTitle(TextUtils.isEmpty(nftitem.name) ? fj6.M0(2131742584, null) : wallettransaction.nft.name);
                        }
                    }
                }
                jheVar2.removeAllViews();
                final TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction.peer;
                if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerUser) {
                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) walletTransactionPeer2;
                    k2d b22 = mk7.w1(i).b2(Long.valueOf(wallettransactionpeeruser.user_id));
                    if (b22 != null && !faf.C(b22.id)) {
                        jheVar2.n(z ? fj6.M0(2131742402, null) : fj6.M0(2131742427, null), i, wallettransactionpeeruser.user_id, new def(pbfVar, kt7VarArr, wallettransactionpeeruser, (byte) 11), fj6.M0(2131742409, null), pbfVar != null ? null : new lkf(kt7VarArr, b22, (byte) 17));
                    }
                    jhe jheVar3 = jheVar2;
                    if (!TextUtils.isEmpty(wallettransactionpeeruser.domain) && !TextUtils.isEmpty(wallettransactionpeeruser.address)) {
                        jheVar3.j(fj6.M0(2131742537, null), wallettransactionpeeruser.domain, new def(kt7VarArr, b22, wallettransactionpeeruser, (byte) 12));
                    }
                    i3 = i;
                    jheVar = jheVar3;
                } else {
                    jhe jheVar4 = jheVar2;
                    if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerChannel) {
                        if (mk7.w1(i).O0(Long.valueOf(walletTransactionPeer2.channel_id)) != null) {
                            jheVar4.o(z ? fj6.M0(2131742402, null) : fj6.M0(2131742427, null), i, -walletTransactionPeer2.channel_id, new def(pbfVar, kt7VarArr, walletTransactionPeer2, (byte) 13));
                        }
                        i3 = i;
                        jheVar = jheVar4;
                        if (!TextUtils.isEmpty(walletTransactionPeer2.domain)) {
                            jheVar = jheVar4;
                            if (!TextUtils.isEmpty(walletTransactionPeer2.address)) {
                                jheVar4.j(fj6.M0(2131742537, null), walletTransactionPeer2.domain, new Runnable() { // from class: pqf
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        final TL_wallet.WalletTransactionPeer walletTransactionPeer3 = walletTransactionPeer2;
                                        kt7[] kt7VarArr2 = kt7VarArr;
                                        final byte b7 = 0;
                                        switch (b6) {
                                            case 0:
                                                final byte b8 = 1;
                                                kt7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dqf
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b8;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e T = LaunchActivity.T();
                                                                if (T != null) {
                                                                    gvf gvfVar = new gvf(walletTransactionPeer4.address);
                                                                    gvfVar.I0(walletTransactionPeer4.domain);
                                                                    T.presentFragment(gvfVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(new gvf(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                kt7VarArr2[0].dismiss();
                                                break;
                                            default:
                                                kt7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dqf
                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final void onDismiss(DialogInterface dialogInterface) {
                                                        byte b9 = b7;
                                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer3;
                                                        switch (b9) {
                                                            case 0:
                                                                e T = LaunchActivity.T();
                                                                if (T != null) {
                                                                    gvf gvfVar = new gvf(walletTransactionPeer4.address);
                                                                    gvfVar.I0(walletTransactionPeer4.domain);
                                                                    T.presentFragment(gvfVar);
                                                                    break;
                                                                }
                                                                break;
                                                            default:
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(new gvf(walletTransactionPeer4.address));
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                kt7VarArr2[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                jheVar = jheVar4;
                            }
                        }
                    } else {
                        i3 = i;
                        jheVar = jheVar4;
                        if (walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) {
                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = (TL_wallet.walletTransactionPeerAddress) walletTransactionPeer2;
                            jheVar = jheVar4;
                            if (!TextUtils.isEmpty(wallettransactionpeeraddress.domain)) {
                                if (TextUtils.isEmpty(wallettransactionpeeraddress.address)) {
                                    jheVar4.j(z ? fj6.M0(2131742402, null) : fj6.M0(2131742427, null), wallettransactionpeeraddress.domain, new sd((byte) 10));
                                    jheVar = jheVar4;
                                } else {
                                    String M0 = z ? fj6.M0(2131742402, null) : fj6.M0(2131742427, null);
                                    String str = wallettransactionpeeraddress.domain;
                                    final byte b6 = 0;
                                    Runnable runnable = new Runnable() { // from class: qqf
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                            kt7[] kt7VarArr2 = kt7VarArr;
                                            final byte b8 = 0;
                                            switch (b7) {
                                                case 0:
                                                    final byte b9 = 1;
                                                    kt7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cqf
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b10 = b9;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b10) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        gvf gvfVar = new gvf(wallettransactionpeeraddress3.address);
                                                                        gvfVar.I0(wallettransactionpeeraddress3.domain);
                                                                        T.presentFragment(gvfVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        gvf gvfVar2 = new gvf(wallettransactionpeeraddress3.address);
                                                                        gvfVar2.I0(wallettransactionpeeraddress3.domain);
                                                                        T2.presentFragment(gvfVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    kt7VarArr2[0].dismiss();
                                                    break;
                                                default:
                                                    kt7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cqf
                                                        @Override // android.content.DialogInterface.OnDismissListener
                                                        public final void onDismiss(DialogInterface dialogInterface) {
                                                            byte b10 = b8;
                                                            TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                            switch (b10) {
                                                                case 0:
                                                                    e T = LaunchActivity.T();
                                                                    if (T != null) {
                                                                        gvf gvfVar = new gvf(wallettransactionpeeraddress3.address);
                                                                        gvfVar.I0(wallettransactionpeeraddress3.domain);
                                                                        T.presentFragment(gvfVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    e T2 = LaunchActivity.T();
                                                                    if (T2 != null) {
                                                                        gvf gvfVar2 = new gvf(wallettransactionpeeraddress3.address);
                                                                        gvfVar2.I0(wallettransactionpeeraddress3.domain);
                                                                        T2.presentFragment(gvfVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    kt7VarArr2[0].dismiss();
                                                    break;
                                            }
                                        }
                                    };
                                    String M02 = fj6.M0(2131742409, null);
                                    if (pbfVar != null) {
                                        qqfVar = null;
                                    } else {
                                        final byte b7 = 1;
                                        qqfVar = new Runnable() { // from class: qqf
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b7;
                                                final TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress2 = wallettransactionpeeraddress;
                                                kt7[] kt7VarArr2 = kt7VarArr;
                                                final byte b8 = 0;
                                                switch (b72) {
                                                    case 0:
                                                        final byte b9 = 1;
                                                        kt7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cqf
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b10 = b9;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b10) {
                                                                    case 0:
                                                                        e T = LaunchActivity.T();
                                                                        if (T != null) {
                                                                            gvf gvfVar = new gvf(wallettransactionpeeraddress3.address);
                                                                            gvfVar.I0(wallettransactionpeeraddress3.domain);
                                                                            T.presentFragment(gvfVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e T2 = LaunchActivity.T();
                                                                        if (T2 != null) {
                                                                            gvf gvfVar2 = new gvf(wallettransactionpeeraddress3.address);
                                                                            gvfVar2.I0(wallettransactionpeeraddress3.domain);
                                                                            T2.presentFragment(gvfVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        kt7VarArr2[0].dismiss();
                                                        break;
                                                    default:
                                                        kt7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cqf
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b10 = b8;
                                                                TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress3 = wallettransactionpeeraddress2;
                                                                switch (b10) {
                                                                    case 0:
                                                                        e T = LaunchActivity.T();
                                                                        if (T != null) {
                                                                            gvf gvfVar = new gvf(wallettransactionpeeraddress3.address);
                                                                            gvfVar.I0(wallettransactionpeeraddress3.domain);
                                                                            T.presentFragment(gvfVar);
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        e T2 = LaunchActivity.T();
                                                                        if (T2 != null) {
                                                                            gvf gvfVar2 = new gvf(wallettransactionpeeraddress3.address);
                                                                            gvfVar2.I0(wallettransactionpeeraddress3.domain);
                                                                            T2.presentFragment(gvfVar2);
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        kt7VarArr2[0].dismiss();
                                                        break;
                                                }
                                            }
                                        };
                                    }
                                    jheVar4.i(M0, str, runnable, M02, qqfVar);
                                    jheVar = jheVar4;
                                }
                            }
                        }
                    }
                }
                if ((wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift) && (c2 = w38.c(wallettransaction)) != null) {
                    String str2 = c2.l;
                    int i6 = c2.j;
                    long j2 = c2.f;
                    jheVar.g(fj6.M0(2131742458, null), c2.e(), null, null);
                    boolean z8 = c2.a == 9;
                    if (j2 > 0) {
                        r14 = 0;
                        jheVar.g(fj6.M0(z8 ? 2131749398 : 2131749396, null), v38.l(j2), null, null);
                    } else {
                        r14 = 0;
                    }
                    if (z8 && c2.i > 0) {
                        jheVar.g(fj6.M0(2131749397, r14), v38.m(c2.i), r14, r14);
                    }
                    if (i6 > 0) {
                        jheVar.g(fj6.M0(2131749400, r14), fj6.Q(i6), r14, r14);
                    }
                    if (c2.k) {
                        jheVar.g(fj6.M0(2131749402, r14), v38.l(c2.h), r14, r14);
                    }
                    if (str2 != null) {
                        final byte b8 = 0;
                        jheVar.k(fj6.M0(c2.m, r14), wrf.w0(str2, new Runnable() { // from class: rqf
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b9 = b8;
                                ule uleVar2 = uleVar;
                                kt7[] kt7VarArr2 = kt7VarArr;
                                switch (b9) {
                                    case 0:
                                        new v41(kt7VarArr2[0].H, uleVar2).Q(R.raw.copy, 36, fj6.M0(2131742610, null)).k(false);
                                        break;
                                    default:
                                        new v41(kt7VarArr2[0].H, uleVar2).Q(R.raw.copy, 36, fj6.M0(2131742610, null)).k(false);
                                        break;
                                }
                            }
                        }), 14, null, null, null);
                    }
                }
                TL_wallet.WalletTransactionPeer walletTransactionPeer3 = wallettransaction.peer;
                if (walletTransactionPeer3 instanceof TL_wallet.walletTransactionPeerStaking) {
                    t4d t4dVar = ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer3).action;
                    bb5 e = bb5.e(i3);
                    jheVar.g(fj6.M0(2131742353, null), fj6.M0(t4dVar == t4d.a ? 2131742362 : t4dVar == t4d.c ? 2131742360 : 2131742361, null), null, null);
                    if ((wallettransaction.peer instanceof ab5) || (!wallettransaction.pending && e.g(wallettransaction))) {
                        context2 = context;
                        drf drfVar = new drf(context2, e);
                        drfVar.setGravity(16);
                        drfVar.setIncludeFontPadding(false);
                        drfVar.setTextSize(1, 14.0f);
                        ane.X(drfVar, yle.A6, uleVar);
                        jheVar.d(drfVar, fj6.M0(2131742350, null));
                        walletTransactionPeer = wallettransaction.peer;
                        z3 = walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser;
                        if (!z3 || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerChannel) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerAddress)) {
                            final byte b9 = 1;
                            final byte b10 = 0;
                            jheVar.k(fj6.M0(2131742612, null), wrf.w0(walletTransactionPeer.address, new Runnable() { // from class: rqf
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b92 = b9;
                                    ule uleVar2 = uleVar;
                                    kt7[] kt7VarArr2 = kt7VarArr;
                                    switch (b92) {
                                        case 0:
                                            new v41(kt7VarArr2[0].H, uleVar2).Q(R.raw.copy, 36, fj6.M0(2131742610, null)).k(false);
                                            break;
                                        default:
                                            new v41(kt7VarArr2[0].H, uleVar2).Q(R.raw.copy, 36, fj6.M0(2131742610, null)).k(false);
                                            break;
                                    }
                                }
                            }), 14, null, !(pbfVar != null && !(!z3 && mk7.w1(i3).b2(Long.valueOf(walletTransactionPeer.user_id)) != null && !faf.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? fj6.M0(2131742409, null) : null, new Runnable() { // from class: pqf
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b10;
                                    final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                                    kt7[] kt7VarArr2 = kt7VarArr;
                                    final byte b72 = 0;
                                    switch (b62) {
                                        case 0:
                                            final byte b82 = 1;
                                            kt7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dqf
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b82;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e T = LaunchActivity.T();
                                                            if (T != null) {
                                                                gvf gvfVar = new gvf(walletTransactionPeer4.address);
                                                                gvfVar.I0(walletTransactionPeer4.domain);
                                                                T.presentFragment(gvfVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(new gvf(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            kt7VarArr2[0].dismiss();
                                            break;
                                        default:
                                            kt7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dqf
                                                @Override // android.content.DialogInterface.OnDismissListener
                                                public final void onDismiss(DialogInterface dialogInterface) {
                                                    byte b92 = b72;
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                                    switch (b92) {
                                                        case 0:
                                                            e T = LaunchActivity.T();
                                                            if (T != null) {
                                                                gvf gvfVar = new gvf(walletTransactionPeer4.address);
                                                                gvfVar.I0(walletTransactionPeer4.domain);
                                                                T.presentFragment(gvfVar);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(new gvf(walletTransactionPeer4.address));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            kt7VarArr2[0].dismiss();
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
                            ane.X(textViewArr[0], !z2 ? yle.t6 : yle.A6, uleVar);
                            if (wallettransaction.preview) {
                            }
                            textViewArr[0].setText(wrf.x0(i3, j, uleVar));
                            r11 = 0;
                            jheVar.d(textViewArr[0], fj6.M0(2131742528, null));
                        } else if (wallettransaction.gasless) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                            to2 to2Var = new to2(R.drawable.wallet_gram_small, 2);
                            to2Var.d = false;
                            to2Var.c(nm.M(16.0f));
                            float M = nm.M(1.0f);
                            to2Var.r = 0.0f;
                            to2Var.s = M;
                            spannableStringBuilder3.setSpan(to2Var, 0, 1, 33);
                            spannableStringBuilder3.append((CharSequence) fj6.M0(2131742525, null));
                            jheVar.f(fj6.M0(2131742528, null), spannableStringBuilder3, "?", new ef7((Object) context2, (Object) uleVar, i3, abs2, (byte) 22), null);
                            r11 = 0;
                        } else {
                            j = abs2;
                            TextView textView22 = new TextView(context2);
                            textViewArr[0] = textView22;
                            textView22.setGravity(16);
                            textViewArr[0].setIncludeFontPadding(false);
                            textViewArr[0].setTextSize(1, 14.0f);
                            ane.X(textViewArr[0], !z2 ? yle.t6 : yle.A6, uleVar);
                            if (wallettransaction.preview || abs2 > 0) {
                                textViewArr[0].setText(wrf.x0(i3, j, uleVar));
                            } else {
                                if (spannableStringArr[0] == null) {
                                    SpannableString spannableString = new SpannableString(fj6.M0(2131748415, null));
                                    spannableStringArr[0] = spannableString;
                                    spannableString.setSpan(new xh6(nm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                                }
                                textViewArr[0].setText(spannableStringArr[0]);
                            }
                            r11 = 0;
                            jheVar.d(textViewArr[0], fj6.M0(2131742528, null));
                        }
                        if (wallettransaction.date == 0) {
                            jheVar.g(fj6.M0(2131742552, r11), fj6.Q(wallettransaction.date), r11, r11);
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
                jheVar.k(fj6.M0(2131742612, null), wrf.w0(walletTransactionPeer.address, new Runnable() { // from class: rqf
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b922 = b92;
                        ule uleVar2 = uleVar;
                        kt7[] kt7VarArr2 = kt7VarArr;
                        switch (b922) {
                            case 0:
                                new v41(kt7VarArr2[0].H, uleVar2).Q(R.raw.copy, 36, fj6.M0(2131742610, null)).k(false);
                                break;
                            default:
                                new v41(kt7VarArr2[0].H, uleVar2).Q(R.raw.copy, 36, fj6.M0(2131742610, null)).k(false);
                                break;
                        }
                    }
                }), 14, null, !(pbfVar != null && !(!z3 && mk7.w1(i3).b2(Long.valueOf(walletTransactionPeer.user_id)) != null && !faf.C(walletTransactionPeer.user_id)) && TextUtils.isEmpty(walletTransactionPeer.domain) && !TextUtils.isEmpty(walletTransactionPeer.address)) ? fj6.M0(2131742409, null) : null, new Runnable() { // from class: pqf
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b62 = b102;
                        final TL_wallet.WalletTransactionPeer walletTransactionPeer32 = walletTransactionPeer;
                        kt7[] kt7VarArr2 = kt7VarArr;
                        final byte b72 = 0;
                        switch (b62) {
                            case 0:
                                final byte b82 = 1;
                                kt7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dqf
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b82;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e T = LaunchActivity.T();
                                                if (T != null) {
                                                    gvf gvfVar = new gvf(walletTransactionPeer4.address);
                                                    gvfVar.I0(walletTransactionPeer4.domain);
                                                    T.presentFragment(gvfVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    T2.presentFragment(new gvf(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                kt7VarArr2[0].dismiss();
                                break;
                            default:
                                kt7VarArr2[0].setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dqf
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b922 = b72;
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer4 = walletTransactionPeer32;
                                        switch (b922) {
                                            case 0:
                                                e T = LaunchActivity.T();
                                                if (T != null) {
                                                    gvf gvfVar = new gvf(walletTransactionPeer4.address);
                                                    gvfVar.I0(walletTransactionPeer4.domain);
                                                    T.presentFragment(gvfVar);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    T2.presentFragment(new gvf(walletTransactionPeer4.address));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                kt7VarArr2[0].dismiss();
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
