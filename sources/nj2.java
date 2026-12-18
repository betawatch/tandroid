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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj2 b;

    public /* synthetic */ nj2(oj2 oj2Var, byte b) {
        this.a = b;
        this.b = oj2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ug7 messageObject;
        TL_wallet.walletTransaction wallettransaction;
        nj2 nj2Var;
        byte b = this.a;
        oj2 oj2Var = this.b;
        switch (b) {
            case 0:
                if (oj2Var.l0() && (messageObject = oj2Var.getMessageObject()) != null && messageObject.k != null) {
                    c D = c.D(oj2Var.getCurrentAccount());
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageObject.k.action;
                    byte b2 = 1;
                    boolean z = messageObject.T3() && messageObject.k.send_state == 2;
                    boolean z2 = messageObject.T3() && messageObject.k.send_state == 1;
                    oj2Var.playSoundEffect(0);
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
                                                wallettransaction.incoming = !messageObject.T3();
                                                wallettransaction.comment = tL_messageActionGramTransfer.comment;
                                                wallettransaction.comment_encrypted = tL_messageActionGramTransfer.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = tL_messageActionGramTransfer.comment_encrypted_preparing;
                                                wallettransaction.amount = tL_messageActionGramTransfer.amount;
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !muc.C(ug7.B0(messageObject.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = ug7.B0(messageObject.k);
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
                                        nj2Var = new nj2(oj2Var, b2);
                                        if (!messageObject.T3() || !ep7.s1(oj2Var.getCurrentAccount()).A3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            vbd.T0(oj2Var.getContext(), oj2Var.getCurrentAccount(), wallettransaction, null, null, null, nj2Var, oj2Var.getResourcesProvider());
                                            break;
                                        } else {
                                            ep7.s1(oj2Var.getCurrentAccount()).w4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = oj2Var.getContext();
                                            int currentAccount = oj2Var.getCurrentAccount();
                                            f6c resourcesProvider = oj2Var.getResourcesProvider();
                                            jz0 i2 = le9.i(1, resourcesProvider, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = cm.M(16.0f);
                                            int i3 = j6c.b5;
                                            Drawable Y = j6c.Y(M, j6c.u0(i3, resourcesProvider));
                                            i7c M2 = m7c.M(i3);
                                            frameLayout.setBackground(Y);
                                            m7c.j(frameLayout, Y, M2, null, resourcesProvider);
                                            frameLayout.setPadding(cm.M(36.0f), 0, cm.M(36.0f), cm.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, zdf.c(-2.0f, -1));
                                            linearLayout.addView(new add(v18.E1, context, false), zdf.t(v18.E1, v18.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(on6.M0(2131742631, null));
                                            m7c.X(textView, j6c.d5, resourcesProvider);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(cm.q1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView m = wz8.m(linearLayout, textView, zdf.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
                                            double d = ep7.s1(currentAccount).q4.k.i;
                                            m.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? on6.M0(2131742630, null) : on6.a0(null, null, 2131742629, c.w(1000000000L, false), String.format(on6.D0().y, "%.2f", Double.valueOf(d))));
                                            m7c.X(m, j6c.l5, resourcesProvider);
                                            m.setTextSize(1, 14.0f);
                                            m.setGravity(17);
                                            m.setLineSpacing(cm.M(1.0f), 1.0f);
                                            linearLayout.addView(m, zdf.t(-1, -2, 1, 0, 0, 0, 24));
                                            obd obdVar = new obd(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131742628, null));
                                            mq2 mq2Var = new mq2(R.drawable.mini_attach, 2);
                                            mq2Var.c(cm.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(mq2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new mq2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            obdVar.setPadding(cm.M(0.0f), cm.M(8.0f), cm.M(0.0f), cm.M(8.0f));
                                            obdVar.a(R.drawable.wallet_intro_telegram, on6.M0(2131742517, null), spannableStringBuilder);
                                            ImageView imageView = obdVar.b;
                                            int i4 = j6c.h6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            m7c.s(imageView, i4, resourcesProvider, mode);
                                            linearLayout.addView(obdVar, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            obd obdVar2 = new obd(context, resourcesProvider);
                                            obdVar2.setPadding(cm.M(0.0f), cm.M(8.0f), cm.M(0.0f), cm.M(8.0f));
                                            obdVar2.a(R.drawable.wallet_intro_trade, on6.M0(2131742421, null), on6.M0(2131742626, null));
                                            m7c.s(obdVar2.b, i4, resourcesProvider, mode);
                                            linearLayout.addView(obdVar2, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            obd obdVar3 = new obd(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(on6.M0(2131742627, null));
                                            mq2 mq2Var2 = new mq2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(mq2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new mq2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i5 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new mq2(R.drawable.wallet_intro_arrow, 2), indexOf5, i5, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i5);
                                            }
                                            obdVar3.setPadding(cm.M(0.0f), cm.M(8.0f), cm.M(0.0f), cm.M(8.0f));
                                            obdVar3.a(R.drawable.wallet_intro_store, on6.M0(2131742441, null), spannableStringBuilder2);
                                            m7c.s(obdVar3.b, j6c.h6, resourcesProvider, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(obdVar3, zdf.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            f71 f = cyb.f(24, resourcesProvider, context, true);
                                            f.setText(on6.M0(2131742616, null));
                                            linearLayout.addView(f, zdf.t(-1, 48, 1, 0, 0, 0, 0));
                                            nkf.b(f, 0.02f, 1.1f);
                                            i2.Q = frameLayout;
                                            jz0[] jz0VarArr = {i2};
                                            jz0VarArr[0].m0(true);
                                            jz0VarArr[0].D();
                                            f.setOnClickListener(new g5(jz0VarArr, (byte) 9));
                                            jz0VarArr[0].show();
                                            jz0VarArr[0].m(new hq1(oj2Var, wallettransaction2, nj2Var, (byte) 20));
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
                                        nj2Var = new nj2(oj2Var, b2);
                                        if (!messageObject.T3()) {
                                        }
                                        vbd.T0(oj2Var.getContext(), oj2Var.getCurrentAccount(), wallettransaction, null, null, null, nj2Var, oj2Var.getResourcesProvider());
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    nj2Var = new nj2(oj2Var, b2);
                    if (!messageObject.T3()) {
                    }
                    vbd.T0(oj2Var.getContext(), oj2Var.getCurrentAccount(), wallettransaction, null, null, null, nj2Var, oj2Var.getResourcesProvider());
                }
                break;
            case 1:
                e B = oj2Var.getDelegate() != null ? oj2Var.getDelegate().B() : null;
                if (B == null) {
                    B = LaunchActivity.S();
                }
                if (B != null) {
                    B.presentFragment(new vbd());
                    break;
                }
                break;
            default:
                oj2Var.invalidate();
                break;
        }
    }
}
