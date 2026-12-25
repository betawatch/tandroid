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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pk2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qk2 b;

    public /* synthetic */ pk2(qk2 qk2Var, byte b) {
        this.a = b;
        this.b = qk2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        qh7 messageObject;
        TL_wallet.walletTransaction wallettransaction;
        pk2 pk2Var;
        byte b = this.a;
        qk2 qk2Var = this.b;
        switch (b) {
            case 0:
                if (qk2Var.k0() && (messageObject = qk2Var.getMessageObject()) != null && messageObject.k != null) {
                    c F = c.F(qk2Var.getCurrentAccount());
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageObject.k.action;
                    byte b2 = 1;
                    boolean z = messageObject.a4() && messageObject.k.send_state == 2;
                    boolean z2 = messageObject.a4() && messageObject.k.send_state == 1;
                    qk2Var.playSoundEffect(0);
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
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !lvc.C(qh7.E0(messageObject.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = qh7.E0(messageObject.k);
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
                                        pk2Var = new pk2(qk2Var, b2);
                                        if (!messageObject.a4() || !cq7.w1(qk2Var.getCurrentAccount()).A3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            ycd.V0(qk2Var.getContext(), qk2Var.getCurrentAccount(), wallettransaction, null, null, null, pk2Var, qk2Var.getResourcesProvider());
                                            break;
                                        } else {
                                            cq7.w1(qk2Var.getCurrentAccount()).B4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = qk2Var.getContext();
                                            int currentAccount = qk2Var.getCurrentAccount();
                                            z6c resourcesProvider = qk2Var.getResourcesProvider();
                                            h01 h = hd9.h(1, resourcesProvider, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = cn.M(16.0f);
                                            int i2 = d7c.b5;
                                            Drawable Z = d7c.Z(M, d7c.u0(i2, resourcesProvider));
                                            b8c M2 = f8c.M(i2);
                                            frameLayout.setBackground(Z);
                                            f8c.j(frameLayout, Z, M2, null, resourcesProvider);
                                            frameLayout.setPadding(cn.M(36.0f), 0, cn.M(36.0f), cn.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, eff.c(-2.0f, -1));
                                            linearLayout.addView(new ded(v28.E1, context, false), eff.t(v28.E1, v28.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(uo6.M0(2131742558, null));
                                            f8c.X(textView, d7c.d5, resourcesProvider);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(cn.r1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView l = hd9.l(linearLayout, textView, eff.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
                                            double d = cq7.w1(currentAccount).r4.k.i;
                                            l.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? uo6.M0(2131742557, null) : uo6.a0(null, null, 2131742556, c.y(1000000000L, false), String.format(uo6.D0().y, "%.2f", Double.valueOf(d))));
                                            f8c.X(l, d7c.l5, resourcesProvider);
                                            l.setTextSize(1, 14.0f);
                                            l.setGravity(17);
                                            l.setLineSpacing(cn.M(1.0f), 1.0f);
                                            linearLayout.addView(l, eff.t(-1, -2, 1, 0, 0, 0, 24));
                                            qcd qcdVar = new qcd(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131742555, null));
                                            nr2 nr2Var = new nr2(R.drawable.mini_attach, 2);
                                            nr2Var.c(cn.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(nr2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new nr2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            qcdVar.setPadding(cn.M(0.0f), cn.M(8.0f), cn.M(0.0f), cn.M(8.0f));
                                            qcdVar.a(R.drawable.wallet_intro_telegram, uo6.M0(2131742444, null), spannableStringBuilder);
                                            ImageView imageView = qcdVar.b;
                                            int i3 = d7c.h6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            f8c.s(imageView, i3, resourcesProvider, mode);
                                            linearLayout.addView(qcdVar, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            qcd qcdVar2 = new qcd(context, resourcesProvider);
                                            qcdVar2.setPadding(cn.M(0.0f), cn.M(8.0f), cn.M(0.0f), cn.M(8.0f));
                                            qcdVar2.a(R.drawable.wallet_intro_trade, uo6.M0(2131742348, null), uo6.M0(2131742553, null));
                                            f8c.s(qcdVar2.b, i3, resourcesProvider, mode);
                                            linearLayout.addView(qcdVar2, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            qcd qcdVar3 = new qcd(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(uo6.M0(2131742554, null));
                                            nr2 nr2Var2 = new nr2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(nr2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new nr2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i4 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new nr2(R.drawable.wallet_intro_arrow, 2), indexOf5, i4, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i4);
                                            }
                                            qcdVar3.setPadding(cn.M(0.0f), cn.M(8.0f), cn.M(0.0f), cn.M(8.0f));
                                            qcdVar3.a(R.drawable.wallet_intro_store, uo6.M0(2131742368, null), spannableStringBuilder2);
                                            f8c.s(qcdVar3.b, d7c.h6, resourcesProvider, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(qcdVar3, eff.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            d81 g = bxb.g(24, resourcesProvider, context, true);
                                            g.setText(uo6.M0(2131742543, null));
                                            linearLayout.addView(g, eff.t(-1, 48, 1, 0, 0, 0, 0));
                                            slf.b(g, 0.02f, 1.1f);
                                            h.Q = frameLayout;
                                            h01[] h01VarArr = {h};
                                            h01VarArr[0].n0(true);
                                            h01VarArr[0].E();
                                            g.setOnClickListener(new g5(h01VarArr, (byte) 9));
                                            h01VarArr[0].show();
                                            h01VarArr[0].m(new hr1(qk2Var, wallettransaction2, pk2Var, (byte) 21));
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
                                        pk2Var = new pk2(qk2Var, b2);
                                        if (!messageObject.a4()) {
                                        }
                                        ycd.V0(qk2Var.getContext(), qk2Var.getCurrentAccount(), wallettransaction, null, null, null, pk2Var, qk2Var.getResourcesProvider());
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    pk2Var = new pk2(qk2Var, b2);
                    if (!messageObject.a4()) {
                    }
                    ycd.V0(qk2Var.getContext(), qk2Var.getCurrentAccount(), wallettransaction, null, null, null, pk2Var, qk2Var.getResourcesProvider());
                }
                break;
            case 1:
                e x = qk2Var.getDelegate() != null ? qk2Var.getDelegate().x() : null;
                if (x == null) {
                    x = LaunchActivity.T();
                }
                if (x != null) {
                    x.presentFragment(new ycd());
                    break;
                }
                break;
            default:
                qk2Var.invalidate();
                break;
        }
    }
}
