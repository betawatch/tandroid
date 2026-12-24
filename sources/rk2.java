// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sk2 b;

    public /* synthetic */ rk2(sk2 sk2Var, byte b) {
        this.a = b;
        this.b = sk2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        fi7 messageObject;
        TL_wallet.walletTransaction wallettransaction;
        rk2 rk2Var;
        byte b = this.a;
        sk2 sk2Var = this.b;
        switch (b) {
            case 0:
                if (sk2Var.k0() && (messageObject = sk2Var.getMessageObject()) != null && messageObject.k != null) {
                    c F = c.F(sk2Var.getCurrentAccount());
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageObject.k.action;
                    byte b2 = 1;
                    boolean z = messageObject.a4() && messageObject.k.send_state == 2;
                    boolean z2 = messageObject.a4() && messageObject.k.send_state == 1;
                    sk2Var.playSoundEffect(0);
                    TLRPC.Message message = messageObject.k;
                    if (message != null) {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = (TLRPC.TL_messageActionGramTransfer) messageAction;
                            if (!TextUtils.isEmpty(tL_messageActionGramTransfer2.transaction_id) && F.n != null) {
                                for (int i = 0; i < F.n.c.size(); i++) {
                                    wallettransaction = (TL_wallet.walletTransaction) F.n.c.get(i);
                                    if (TextUtils.equals(wallettransaction.id, tL_messageActionGramTransfer2.transaction_id)) {
                                        if (wallettransaction == null) {
                                            if ((!z2 && !TextUtils.isEmpty(tL_messageActionGramTransfer.transaction_id)) || tL_messageActionGramTransfer.comment_encrypted_preparing) {
                                                wallettransaction = new TL_wallet.walletTransaction();
                                                wallettransaction.id = tL_messageActionGramTransfer.transaction_id;
                                                wallettransaction.failed = z;
                                                wallettransaction.pending = z2;
                                                wallettransaction.incoming = !messageObject.a4();
                                                wallettransaction.comment = tL_messageActionGramTransfer.comment;
                                                wallettransaction.comment_encrypted = tL_messageActionGramTransfer.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = tL_messageActionGramTransfer.comment_encrypted_preparing;
                                                wallettransaction.amount = tL_messageActionGramTransfer.amount;
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !uwc.C(fi7.E0(messageObject.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = fi7.E0(messageObject.k);
                                                } else {
                                                    TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = new TL_wallet.walletTransactionPeerOnramp();
                                                    wallettransactionpeeronramp.provider_name = tL_messageActionGramTransfer.onramp_provider_name;
                                                    wallettransactionpeeronramp.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransaction.peer = wallettransactionpeeronramp;
                                                }
                                                wallettransaction.preview = true;
                                                wallettransaction.date = messageObject.k.date;
                                            }
                                        }
                                        rk2Var = new rk2(sk2Var, b2);
                                        if (!messageObject.a4() || !pq7.v1(sk2Var.getCurrentAccount()).A3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            ied.T0(sk2Var.getContext(), sk2Var.getCurrentAccount(), wallettransaction, null, null, null, rk2Var, sk2Var.getResourcesProvider());
                                            break;
                                        } else {
                                            pq7.v1(sk2Var.getCurrentAccount()).A4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = sk2Var.getContext();
                                            int currentAccount = sk2Var.getCurrentAccount();
                                            h8c resourcesProvider = sk2Var.getResourcesProvider();
                                            i01 h = dg9.h(1, resourcesProvider, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = cn.M(16.0f);
                                            int i2 = l8c.b5;
                                            Drawable Z = l8c.Z(M, l8c.u0(i2, resourcesProvider));
                                            j9c M2 = n9c.M(i2);
                                            frameLayout.setBackground(Z);
                                            n9c.j(frameLayout, Z, M2, null, resourcesProvider);
                                            frameLayout.setPadding(cn.M(36.0f), 0, cn.M(36.0f), cn.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, mgf.c(-2.0f, -1));
                                            linearLayout.addView(new ofd(j38.E1, context, false), mgf.t(j38.E1, j38.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(xo6.M0(2131742555, null));
                                            n9c.X(textView, l8c.d5, resourcesProvider);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(cn.r1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView l = dg9.l(linearLayout, textView, mgf.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
                                            double d = pq7.v1(currentAccount).r4.k.i;
                                            l.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? xo6.M0(2131742554, null) : xo6.a0(null, null, 2131742553, c.y(1000000000L, false), String.format(xo6.D0().y, "%.2f", Double.valueOf(d))));
                                            n9c.X(l, l8c.l5, resourcesProvider);
                                            l.setTextSize(1, 14.0f);
                                            l.setGravity(17);
                                            l.setLineSpacing(cn.M(1.0f), 1.0f);
                                            linearLayout.addView(l, mgf.t(-1, -2, 1, 0, 0, 0, 24));
                                            bed bedVar = new bed(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131742552, null));
                                            pr2 pr2Var = new pr2(R.drawable.mini_attach, 2);
                                            pr2Var.c(cn.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(pr2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new pr2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            bedVar.setPadding(cn.M(0.0f), cn.M(8.0f), cn.M(0.0f), cn.M(8.0f));
                                            bedVar.a(R.drawable.wallet_intro_telegram, xo6.M0(2131742441, null), spannableStringBuilder);
                                            ImageView imageView = bedVar.b;
                                            int i3 = l8c.h6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            n9c.s(imageView, i3, resourcesProvider, mode);
                                            linearLayout.addView(bedVar, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            bed bedVar2 = new bed(context, resourcesProvider);
                                            bedVar2.setPadding(cn.M(0.0f), cn.M(8.0f), cn.M(0.0f), cn.M(8.0f));
                                            bedVar2.a(R.drawable.wallet_intro_trade, xo6.M0(2131742345, null), xo6.M0(2131742550, null));
                                            n9c.s(bedVar2.b, i3, resourcesProvider, mode);
                                            linearLayout.addView(bedVar2, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            bed bedVar3 = new bed(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xo6.M0(2131742551, null));
                                            pr2 pr2Var2 = new pr2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(pr2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new pr2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i4 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new pr2(R.drawable.wallet_intro_arrow, 2), indexOf5, i4, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i4);
                                            }
                                            bedVar3.setPadding(cn.M(0.0f), cn.M(8.0f), cn.M(0.0f), cn.M(8.0f));
                                            bedVar3.a(R.drawable.wallet_intro_store, xo6.M0(2131742365, null), spannableStringBuilder2);
                                            n9c.s(bedVar3.b, l8c.h6, resourcesProvider, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(bedVar3, mgf.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            f81 g = xyb.g(24, resourcesProvider, context, true);
                                            g.setText(xo6.M0(2131742540, null));
                                            linearLayout.addView(g, mgf.t(-1, 48, 1, 0, 0, 0, 0));
                                            anf.b(g, 0.02f, 1.1f);
                                            h.Q = frameLayout;
                                            i01[] i01VarArr = {h};
                                            i01VarArr[0].n0(true);
                                            i01VarArr[0].E();
                                            g.setOnClickListener(new g5(i01VarArr, (byte) 9));
                                            i01VarArr[0].show();
                                            i01VarArr[0].m(new jr1(sk2Var, wallettransaction2, rk2Var, (byte) 21));
                                            break;
                                        }
                                    }
                                }
                            }
                            if (messageObject.k.random_id != 0) {
                                ArrayList arrayList = F.p;
                                int size = arrayList.size();
                                int i5 = 0;
                                while (i5 < size) {
                                    Object obj = arrayList.get(i5);
                                    i5++;
                                    wallettransaction = (TL_wallet.walletTransaction) obj;
                                    ArrayList arrayList2 = arrayList;
                                    if (wallettransaction.random_id != messageObject.k.random_id) {
                                        arrayList = arrayList2;
                                    } else {
                                        if (wallettransaction == null) {
                                        }
                                        rk2Var = new rk2(sk2Var, b2);
                                        if (!messageObject.a4()) {
                                        }
                                        ied.T0(sk2Var.getContext(), sk2Var.getCurrentAccount(), wallettransaction, null, null, null, rk2Var, sk2Var.getResourcesProvider());
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    rk2Var = new rk2(sk2Var, b2);
                    if (!messageObject.a4()) {
                    }
                    ied.T0(sk2Var.getContext(), sk2Var.getCurrentAccount(), wallettransaction, null, null, null, rk2Var, sk2Var.getResourcesProvider());
                }
                break;
            case 1:
                e x = sk2Var.getDelegate() != null ? sk2Var.getDelegate().x() : null;
                if (x == null) {
                    x = LaunchActivity.T();
                }
                if (x != null) {
                    x.presentFragment(new ied());
                    break;
                }
                break;
            default:
                sk2Var.invalidate();
                break;
        }
    }
}
