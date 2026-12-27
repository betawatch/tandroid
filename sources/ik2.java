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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ik2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jk2 b;

    public /* synthetic */ ik2(jk2 jk2Var, byte b) {
        this.a = b;
        this.b = jk2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        vh7 messageObject;
        TL_wallet.walletTransaction wallettransaction;
        ik2 ik2Var;
        byte b = this.a;
        jk2 jk2Var = this.b;
        switch (b) {
            case 0:
                if (jk2Var.l0() && (messageObject = jk2Var.getMessageObject()) != null && messageObject.k != null) {
                    c F = c.F(jk2Var.getCurrentAccount());
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageObject.k.action;
                    byte b2 = 1;
                    boolean z = messageObject.a4() && messageObject.k.send_state == 2;
                    boolean z2 = messageObject.a4() && messageObject.k.send_state == 1;
                    jk2Var.playSoundEffect(0);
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
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !zfe.C(vh7.E0(messageObject.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = vh7.E0(messageObject.k);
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
                                        ik2Var = new ik2(jk2Var, b2);
                                        if (!messageObject.a4() || !kq7.w1(jk2Var.getCurrentAccount()).A3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            pxe.V0(jk2Var.getContext(), jk2Var.getCurrentAccount(), wallettransaction, null, null, null, ik2Var, jk2Var.getResourcesProvider());
                                            break;
                                        } else {
                                            kq7.w1(jk2Var.getCurrentAccount()).C4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = jk2Var.getContext();
                                            int currentAccount = jk2Var.getCurrentAccount();
                                            krd resourcesProvider = jk2Var.getResourcesProvider();
                                            d01 h = de9.h(1, resourcesProvider, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = an.M(16.0f);
                                            int i2 = ord.b5;
                                            Drawable Z = ord.Z(M, ord.u0(i2, resourcesProvider));
                                            msd M2 = qsd.M(i2);
                                            frameLayout.setBackground(Z);
                                            qsd.j(frameLayout, Z, M2, null, resourcesProvider);
                                            frameLayout.setPadding(an.M(36.0f), 0, an.M(36.0f), an.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, tzg.c(-2.0f, -1));
                                            linearLayout.addView(new vye(e38.E1, context, false), tzg.t(e38.E1, e38.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(qo6.M0(2131742558, null));
                                            qsd.X(textView, ord.d5, resourcesProvider);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(an.r1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView l = de9.l(linearLayout, textView, tzg.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
                                            double d = kq7.w1(currentAccount).r4.k.i;
                                            l.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? qo6.M0(2131742557, null) : qo6.a0(null, null, 2131742556, c.y(1000000000L, false), String.format(qo6.D0().y, "%.2f", Double.valueOf(d))));
                                            qsd.X(l, ord.l5, resourcesProvider);
                                            l.setTextSize(1, 14.0f);
                                            l.setGravity(17);
                                            l.setLineSpacing(an.M(1.0f), 1.0f);
                                            linearLayout.addView(l, tzg.t(-1, -2, 1, 0, 0, 0, 24));
                                            hxe hxeVar = new hxe(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131742555, null));
                                            hr2 hr2Var = new hr2(R.drawable.mini_attach, 2);
                                            hr2Var.c(an.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(hr2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new hr2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            hxeVar.setPadding(an.M(0.0f), an.M(8.0f), an.M(0.0f), an.M(8.0f));
                                            hxeVar.a(R.drawable.wallet_intro_telegram, qo6.M0(2131742444, null), spannableStringBuilder);
                                            ImageView imageView = hxeVar.b;
                                            int i3 = ord.h6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            qsd.s(imageView, i3, resourcesProvider, mode);
                                            linearLayout.addView(hxeVar, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            hxe hxeVar2 = new hxe(context, resourcesProvider);
                                            hxeVar2.setPadding(an.M(0.0f), an.M(8.0f), an.M(0.0f), an.M(8.0f));
                                            hxeVar2.a(R.drawable.wallet_intro_trade, qo6.M0(2131742348, null), qo6.M0(2131742553, null));
                                            qsd.s(hxeVar2.b, i3, resourcesProvider, mode);
                                            linearLayout.addView(hxeVar2, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            hxe hxeVar3 = new hxe(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qo6.M0(2131742554, null));
                                            hr2 hr2Var2 = new hr2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(hr2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new hr2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i4 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new hr2(R.drawable.wallet_intro_arrow, 2), indexOf5, i4, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i4);
                                            }
                                            hxeVar3.setPadding(an.M(0.0f), an.M(8.0f), an.M(0.0f), an.M(8.0f));
                                            hxeVar3.a(R.drawable.wallet_intro_store, qo6.M0(2131742368, null), spannableStringBuilder2);
                                            qsd.s(hxeVar3.b, ord.h6, resourcesProvider, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(hxeVar3, tzg.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            z71 g = ayb.g(24, resourcesProvider, context, true);
                                            g.setText(qo6.M0(2131742543, null));
                                            linearLayout.addView(g, tzg.t(-1, 48, 1, 0, 0, 0, 0));
                                            m6h.b(g, 0.02f, 1.1f);
                                            h.Q = frameLayout;
                                            d01[] d01VarArr = {h};
                                            d01VarArr[0].o0(true);
                                            d01VarArr[0].D();
                                            g.setOnClickListener(new g5(d01VarArr, (byte) 9));
                                            d01VarArr[0].show();
                                            d01VarArr[0].m(new dr1(jk2Var, wallettransaction2, ik2Var, (byte) 21));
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
                                        ik2Var = new ik2(jk2Var, b2);
                                        if (!messageObject.a4()) {
                                        }
                                        pxe.V0(jk2Var.getContext(), jk2Var.getCurrentAccount(), wallettransaction, null, null, null, ik2Var, jk2Var.getResourcesProvider());
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    ik2Var = new ik2(jk2Var, b2);
                    if (!messageObject.a4()) {
                    }
                    pxe.V0(jk2Var.getContext(), jk2Var.getCurrentAccount(), wallettransaction, null, null, null, ik2Var, jk2Var.getResourcesProvider());
                }
                break;
            case 1:
                e y = jk2Var.getDelegate() != null ? jk2Var.getDelegate().y() : null;
                if (y == null) {
                    y = LaunchActivity.T();
                }
                if (y != null) {
                    y.presentFragment(new pxe());
                    break;
                }
                break;
            default:
                jk2Var.invalidate();
                break;
        }
    }
}
