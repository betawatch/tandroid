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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ik2 b;

    public /* synthetic */ hk2(ik2 ik2Var, byte b) {
        this.a = b;
        this.b = ik2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        hh7 messageObject;
        TL_wallet.walletTransaction wallettransaction;
        hk2 hk2Var;
        byte b = this.a;
        ik2 ik2Var = this.b;
        switch (b) {
            case 0:
                if (ik2Var.l0() && (messageObject = ik2Var.getMessageObject()) != null && messageObject.k != null) {
                    c F = c.F(ik2Var.getCurrentAccount());
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageObject.k.action;
                    byte b2 = 1;
                    boolean z = messageObject.a4() && messageObject.k.send_state == 2;
                    boolean z2 = messageObject.a4() && messageObject.k.send_state == 1;
                    ik2Var.playSoundEffect(0);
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
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !nee.C(hh7.E0(messageObject.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = hh7.E0(messageObject.k);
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
                                        hk2Var = new hk2(ik2Var, b2);
                                        if (!messageObject.a4() || !wp7.w1(ik2Var.getCurrentAccount()).A3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            bwe.V0(ik2Var.getContext(), ik2Var.getCurrentAccount(), wallettransaction, null, null, null, hk2Var, ik2Var.getResourcesProvider());
                                            break;
                                        } else {
                                            wp7.w1(ik2Var.getCurrentAccount()).C4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = ik2Var.getContext();
                                            int currentAccount = ik2Var.getCurrentAccount();
                                            bqd resourcesProvider = ik2Var.getResourcesProvider();
                                            d01 h = dd9.h(1, resourcesProvider, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = an.M(16.0f);
                                            int i2 = fqd.b5;
                                            Drawable Z = fqd.Z(M, fqd.u0(i2, resourcesProvider));
                                            drd M2 = hrd.M(i2);
                                            frameLayout.setBackground(Z);
                                            hrd.j(frameLayout, Z, M2, null, resourcesProvider);
                                            frameLayout.setPadding(an.M(36.0f), 0, an.M(36.0f), an.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, hyg.c(-2.0f, -1));
                                            linearLayout.addView(new gxe(q28.E1, context, false), hyg.t(q28.E1, q28.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(oo6.M0(2131742558, null));
                                            hrd.X(textView, fqd.d5, resourcesProvider);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(an.r1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView l = dd9.l(linearLayout, textView, hyg.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
                                            double d = wp7.w1(currentAccount).r4.k.i;
                                            l.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? oo6.M0(2131742557, null) : oo6.a0(null, null, 2131742556, c.y(1000000000L, false), String.format(oo6.D0().y, "%.2f", Double.valueOf(d))));
                                            hrd.X(l, fqd.l5, resourcesProvider);
                                            l.setTextSize(1, 14.0f);
                                            l.setGravity(17);
                                            l.setLineSpacing(an.M(1.0f), 1.0f);
                                            linearLayout.addView(l, hyg.t(-1, -2, 1, 0, 0, 0, 24));
                                            tve tveVar = new tve(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131742555, null));
                                            gr2 gr2Var = new gr2(R.drawable.mini_attach, 2);
                                            gr2Var.c(an.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(gr2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new gr2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            tveVar.setPadding(an.M(0.0f), an.M(8.0f), an.M(0.0f), an.M(8.0f));
                                            tveVar.a(R.drawable.wallet_intro_telegram, oo6.M0(2131742444, null), spannableStringBuilder);
                                            ImageView imageView = tveVar.b;
                                            int i3 = fqd.h6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            hrd.s(imageView, i3, resourcesProvider, mode);
                                            linearLayout.addView(tveVar, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            tve tveVar2 = new tve(context, resourcesProvider);
                                            tveVar2.setPadding(an.M(0.0f), an.M(8.0f), an.M(0.0f), an.M(8.0f));
                                            tveVar2.a(R.drawable.wallet_intro_trade, oo6.M0(2131742348, null), oo6.M0(2131742553, null));
                                            hrd.s(tveVar2.b, i3, resourcesProvider, mode);
                                            linearLayout.addView(tveVar2, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            tve tveVar3 = new tve(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(oo6.M0(2131742554, null));
                                            gr2 gr2Var2 = new gr2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(gr2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new gr2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i4 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new gr2(R.drawable.wallet_intro_arrow, 2), indexOf5, i4, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i4);
                                            }
                                            tveVar3.setPadding(an.M(0.0f), an.M(8.0f), an.M(0.0f), an.M(8.0f));
                                            tveVar3.a(R.drawable.wallet_intro_store, oo6.M0(2131742368, null), spannableStringBuilder2);
                                            hrd.s(tveVar3.b, fqd.h6, resourcesProvider, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(tveVar3, hyg.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            y71 g = uwb.g(24, resourcesProvider, context, true);
                                            g.setText(oo6.M0(2131742543, null));
                                            linearLayout.addView(g, hyg.t(-1, 48, 1, 0, 0, 0, 0));
                                            y4h.b(g, 0.02f, 1.1f);
                                            h.Q = frameLayout;
                                            d01[] d01VarArr = {h};
                                            d01VarArr[0].o0(true);
                                            d01VarArr[0].D();
                                            g.setOnClickListener(new g5(d01VarArr, (byte) 9));
                                            d01VarArr[0].show();
                                            d01VarArr[0].m(new cr1(ik2Var, wallettransaction2, hk2Var, (byte) 21));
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
                                        hk2Var = new hk2(ik2Var, b2);
                                        if (!messageObject.a4()) {
                                        }
                                        bwe.V0(ik2Var.getContext(), ik2Var.getCurrentAccount(), wallettransaction, null, null, null, hk2Var, ik2Var.getResourcesProvider());
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    hk2Var = new hk2(ik2Var, b2);
                    if (!messageObject.a4()) {
                    }
                    bwe.V0(ik2Var.getContext(), ik2Var.getCurrentAccount(), wallettransaction, null, null, null, hk2Var, ik2Var.getResourcesProvider());
                }
                break;
            case 1:
                e y = ik2Var.getDelegate() != null ? ik2Var.getDelegate().y() : null;
                if (y == null) {
                    y = LaunchActivity.T();
                }
                if (y != null) {
                    y.presentFragment(new bwe());
                    break;
                }
                break;
            default:
                ik2Var.invalidate();
                break;
        }
    }
}
