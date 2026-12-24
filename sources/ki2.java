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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        fc7 messageObject;
        TL_wallet.walletTransaction wallettransaction;
        ki2 ki2Var;
        byte b = this.a;
        li2 li2Var = this.b;
        switch (b) {
            case 0:
                if (li2Var.l0() && (messageObject = li2Var.getMessageObject()) != null && messageObject.k != null) {
                    c F = c.F(li2Var.getCurrentAccount());
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageObject.k.action;
                    byte b2 = 1;
                    boolean z = messageObject.Y3() && messageObject.k.send_state == 2;
                    boolean z2 = messageObject.Y3() && messageObject.k.send_state == 1;
                    li2Var.playSoundEffect(0);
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
                                                wallettransaction.incoming = !messageObject.Y3();
                                                wallettransaction.comment = tL_messageActionGramTransfer.comment;
                                                wallettransaction.comment_encrypted = tL_messageActionGramTransfer.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = tL_messageActionGramTransfer.comment_encrypted_preparing;
                                                wallettransaction.amount = tL_messageActionGramTransfer.amount;
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !moc.C(fc7.E0(messageObject.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = fc7.E0(messageObject.k);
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
                                        if (!messageObject.Y3() || !pk7.u1(li2Var.getCurrentAccount()).x3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            s4d.M0(li2Var.getContext(), li2Var.getCurrentAccount(), wallettransaction, null, null, null, ki2Var, li2Var.getResourcesProvider());
                                            break;
                                        } else {
                                            pk7.u1(li2Var.getCurrentAccount()).y4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = li2Var.getContext();
                                            int currentAccount = li2Var.getCurrentAccount();
                                            k0c resourcesProvider = li2Var.getResourcesProvider();
                                            ry0 g = nu9.g(1, resourcesProvider, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = bm.M(16.0f);
                                            int i2 = p0c.b5;
                                            Drawable Z = p0c.Z(M, p0c.u0(i2, resourcesProvider));
                                            n1c M2 = r1c.M(i2);
                                            frameLayout.setBackground(Z);
                                            r1c.j(frameLayout, Z, M2, null, resourcesProvider);
                                            frameLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, o6f.c(-2.0f, -1));
                                            linearLayout.addView(new y5d(xw7.E1, context, false), o6f.t(xw7.E1, xw7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(wi6.M0(2131742586, null));
                                            r1c.X(textView, p0c.d5, resourcesProvider);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(bm.r1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView j = nu9.j(linearLayout, textView, o6f.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
                                            double d = pk7.u1(currentAccount).n4.k.i;
                                            j.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? wi6.M0(2131742585, null) : wi6.a0(null, null, 2131742584, c.y(1000000000L, false), String.format(wi6.D0().y, "%.2f", Double.valueOf(d))));
                                            r1c.X(j, p0c.l5, resourcesProvider);
                                            j.setTextSize(1, 14.0f);
                                            j.setGravity(17);
                                            j.setLineSpacing(bm.M(1.0f), 1.0f);
                                            linearLayout.addView(j, o6f.t(-1, -2, 1, 0, 0, 0, 24));
                                            l4d l4dVar = new l4d(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131742583, null));
                                            gp2 gp2Var = new gp2(R.drawable.mini_attach, 2);
                                            gp2Var.c(bm.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(gp2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new gp2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            l4dVar.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
                                            l4dVar.a(R.drawable.wallet_intro_telegram, wi6.M0(2131742472, null), spannableStringBuilder);
                                            ImageView imageView = l4dVar.b;
                                            int i3 = p0c.h6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            r1c.s(imageView, i3, resourcesProvider, mode);
                                            linearLayout.addView(l4dVar, o6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            l4d l4dVar2 = new l4d(context, resourcesProvider);
                                            l4dVar2.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
                                            l4dVar2.a(R.drawable.wallet_intro_trade, wi6.M0(2131742376, null), wi6.M0(2131742581, null));
                                            r1c.s(l4dVar2.b, i3, resourcesProvider, mode);
                                            linearLayout.addView(l4dVar2, o6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            l4d l4dVar3 = new l4d(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wi6.M0(2131742582, null));
                                            gp2 gp2Var2 = new gp2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(gp2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new gp2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i4 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new gp2(R.drawable.wallet_intro_arrow, 2), indexOf5, i4, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i4);
                                            }
                                            l4dVar3.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
                                            l4dVar3.a(R.drawable.wallet_intro_store, wi6.M0(2131742396, null), spannableStringBuilder2);
                                            r1c.s(l4dVar3.b, p0c.h6, resourcesProvider, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(l4dVar3, o6f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            l61 i5 = m0c.i(24, resourcesProvider, context, true);
                                            i5.setText(wi6.M0(2131742571, null));
                                            linearLayout.addView(i5, o6f.t(-1, 48, 1, 0, 0, 0, 0));
                                            cdf.b(i5, 0.02f, 1.1f);
                                            g.N = frameLayout;
                                            ry0[] ry0VarArr = {g};
                                            ry0VarArr[0].n0(true);
                                            ry0VarArr[0].F();
                                            i5.setOnClickListener(new g5(ry0VarArr, (byte) 9));
                                            ry0VarArr[0].show();
                                            ry0VarArr[0].n(new op1(li2Var, wallettransaction2, ki2Var, (byte) 21));
                                            break;
                                        }
                                    }
                                }
                            }
                            if (messageObject.k.random_id != 0) {
                                ArrayList arrayList = F.p;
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
                                        if (!messageObject.Y3()) {
                                        }
                                        s4d.M0(li2Var.getContext(), li2Var.getCurrentAccount(), wallettransaction, null, null, null, ki2Var, li2Var.getResourcesProvider());
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    ki2Var = new ki2(li2Var, b2);
                    if (!messageObject.Y3()) {
                    }
                    s4d.M0(li2Var.getContext(), li2Var.getCurrentAccount(), wallettransaction, null, null, null, ki2Var, li2Var.getResourcesProvider());
                }
                break;
            case 1:
                e q = li2Var.getDelegate() != null ? li2Var.getDelegate().q() : null;
                if (q == null) {
                    q = LaunchActivity.T();
                }
                if (q != null) {
                    q.presentFragment(new s4d());
                    break;
                }
                break;
            default:
                li2Var.invalidate();
                break;
        }
    }
}
