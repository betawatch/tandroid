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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li2 b;

    public /* synthetic */ ki2(li2 li2Var, byte b) {
        this.a = b;
        this.b = li2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        bb7 messageObject;
        TL_wallet.walletTransaction wallettransaction;
        ki2 ki2Var;
        byte b = this.a;
        li2 li2Var = this.b;
        switch (b) {
            case 0:
                if (li2Var.l0() && (messageObject = li2Var.getMessageObject()) != null && messageObject.k != null) {
                    c D = c.D(li2Var.getCurrentAccount());
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageObject.k.action;
                    byte b2 = 1;
                    boolean z = messageObject.Q3() && messageObject.k.send_state == 2;
                    boolean z2 = messageObject.Q3() && messageObject.k.send_state == 1;
                    li2Var.playSoundEffect(0);
                    TLRPC.Message message = messageObject.k;
                    if (message != null) {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = (TLRPC.TL_messageActionGramTransfer) messageAction;
                            if (!TextUtils.isEmpty(tL_messageActionGramTransfer2.transaction_id) && D.n != null) {
                                for (int i = 0; i < D.n.c.size(); i++) {
                                    wallettransaction = (TL_wallet.walletTransaction) D.n.c.get(i);
                                    if (TextUtils.equals(wallettransaction.id, tL_messageActionGramTransfer2.transaction_id)) {
                                        if (wallettransaction == null) {
                                            if ((!z2 && !TextUtils.isEmpty(tL_messageActionGramTransfer.transaction_id)) || tL_messageActionGramTransfer.comment_encrypted_preparing) {
                                                wallettransaction = new TL_wallet.walletTransaction();
                                                wallettransaction.id = tL_messageActionGramTransfer.transaction_id;
                                                wallettransaction.failed = z;
                                                wallettransaction.pending = z2;
                                                wallettransaction.incoming = !messageObject.Q3();
                                                wallettransaction.comment = tL_messageActionGramTransfer.comment;
                                                wallettransaction.comment_encrypted = tL_messageActionGramTransfer.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = tL_messageActionGramTransfer.comment_encrypted_preparing;
                                                wallettransaction.amount = tL_messageActionGramTransfer.amount;
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !tlc.C(bb7.B0(messageObject.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = bb7.B0(messageObject.k);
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
                                        ki2Var = new ki2(li2Var, b2);
                                        if (!messageObject.Q3() || !mj7.s1(li2Var.getCurrentAccount()).x3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            k1d.M0(li2Var.getContext(), li2Var.getCurrentAccount(), wallettransaction, null, null, null, ki2Var, li2Var.getResourcesProvider());
                                            break;
                                        } else {
                                            mj7.s1(li2Var.getCurrentAccount()).w4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = li2Var.getContext();
                                            int currentAccount = li2Var.getCurrentAccount();
                                            ayb resourcesProvider = li2Var.getResourcesProvider();
                                            vy0 g = qs9.g(1, resourcesProvider, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = bm.M(16.0f);
                                            int i2 = eyb.b5;
                                            Drawable Y = eyb.Y(M, eyb.u0(i2, resourcesProvider));
                                            czb M2 = gzb.M(i2);
                                            frameLayout.setBackground(Y);
                                            gzb.j(frameLayout, Y, M2, null, resourcesProvider);
                                            frameLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, j3f.c(-2.0f, -1));
                                            linearLayout.addView(new q2d(sv7.E1, context, false), j3f.t(sv7.E1, sv7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(ii6.M0(2131742668, null));
                                            gzb.X(textView, eyb.d5, resourcesProvider);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(bm.q1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView m = dt8.m(linearLayout, textView, j3f.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
                                            double d = mj7.s1(currentAccount).n4.k.i;
                                            m.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? ii6.M0(2131742667, null) : ii6.a0(null, null, 2131742666, c.w(1000000000L, false), String.format(ii6.D0().y, "%.2f", Double.valueOf(d))));
                                            gzb.X(m, eyb.l5, resourcesProvider);
                                            m.setTextSize(1, 14.0f);
                                            m.setGravity(17);
                                            m.setLineSpacing(bm.M(1.0f), 1.0f);
                                            linearLayout.addView(m, j3f.t(-1, -2, 1, 0, 0, 0, 24));
                                            d1d d1dVar = new d1d(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131742665, null));
                                            ip2 ip2Var = new ip2(R.drawable.mini_attach, 2);
                                            ip2Var.c(bm.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(ip2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new ip2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            d1dVar.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
                                            d1dVar.a(R.drawable.wallet_intro_telegram, ii6.M0(2131742555, null), spannableStringBuilder);
                                            ImageView imageView = d1dVar.b;
                                            int i3 = eyb.h6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            gzb.s(imageView, i3, resourcesProvider, mode);
                                            linearLayout.addView(d1dVar, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            d1d d1dVar2 = new d1d(context, resourcesProvider);
                                            d1dVar2.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
                                            d1dVar2.a(R.drawable.wallet_intro_trade, ii6.M0(2131742459, null), ii6.M0(2131742663, null));
                                            gzb.s(d1dVar2.b, i3, resourcesProvider, mode);
                                            linearLayout.addView(d1dVar2, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            d1d d1dVar3 = new d1d(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ii6.M0(2131742664, null));
                                            ip2 ip2Var2 = new ip2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(ip2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new ip2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i4 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new ip2(R.drawable.wallet_intro_arrow, 2), indexOf5, i4, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i4);
                                            }
                                            d1dVar3.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
                                            d1dVar3.a(R.drawable.wallet_intro_store, ii6.M0(2131742479, null), spannableStringBuilder2);
                                            gzb.s(d1dVar3.b, eyb.h6, resourcesProvider, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(d1dVar3, j3f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            o61 i5 = l4c.i(24, resourcesProvider, context, true);
                                            i5.setText(ii6.M0(2131742653, null));
                                            linearLayout.addView(i5, j3f.t(-1, 48, 1, 0, 0, 0, 0));
                                            t9f.b(i5, 0.02f, 1.1f);
                                            g.N = frameLayout;
                                            vy0[] vy0VarArr = {g};
                                            vy0VarArr[0].n0(true);
                                            vy0VarArr[0].G();
                                            i5.setOnClickListener(new g5(vy0VarArr, (byte) 9));
                                            vy0VarArr[0].show();
                                            vy0VarArr[0].n(new ip1(li2Var, wallettransaction2, ki2Var, (byte) 20));
                                            break;
                                        }
                                    }
                                }
                            }
                            if (messageObject.k.random_id != 0) {
                                ArrayList arrayList = D.p;
                                int size = arrayList.size();
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj = arrayList.get(i6);
                                    i6++;
                                    wallettransaction = (TL_wallet.walletTransaction) obj;
                                    ArrayList arrayList2 = arrayList;
                                    if (wallettransaction.random_id != messageObject.k.random_id) {
                                        arrayList = arrayList2;
                                    } else {
                                        if (wallettransaction == null) {
                                        }
                                        ki2Var = new ki2(li2Var, b2);
                                        if (!messageObject.Q3()) {
                                        }
                                        k1d.M0(li2Var.getContext(), li2Var.getCurrentAccount(), wallettransaction, null, null, null, ki2Var, li2Var.getResourcesProvider());
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    ki2Var = new ki2(li2Var, b2);
                    if (!messageObject.Q3()) {
                    }
                    k1d.M0(li2Var.getContext(), li2Var.getCurrentAccount(), wallettransaction, null, null, null, ki2Var, li2Var.getResourcesProvider());
                }
                break;
            case 1:
                e v = li2Var.getDelegate() != null ? li2Var.getDelegate().v() : null;
                if (v == null) {
                    v = LaunchActivity.S();
                }
                if (v != null) {
                    v.presentFragment(new k1d());
                    break;
                }
                break;
            default:
                li2Var.invalidate();
                break;
        }
    }
}
