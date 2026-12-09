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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm1 b;

    public /* synthetic */ im1(pm1 pm1Var, byte b) {
        this.a = b;
        this.b = pm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        pa7 pa7Var;
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletTransaction wallettransaction2;
        im1 im1Var;
        switch (this.a) {
            case 0:
                mm1 mm1Var = this.b.f1;
                e v = mm1Var != null ? mm1Var.v() : null;
                if (v == null) {
                    v = LaunchActivity.S();
                }
                if (v != null) {
                    v.presentFragment(new ozc());
                    break;
                }
                break;
            case 1:
                pm1 pm1Var = this.b;
                if (pm1Var.S() && (pa7Var = pm1Var.P0) != null && pa7Var.k != null) {
                    c D = c.D(pm1Var.H);
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) pa7Var.k.action;
                    boolean z = pa7Var.P3() && pa7Var.k.send_state == 2;
                    boolean z2 = pa7Var.P3() && pa7Var.k.send_state == 1;
                    pm1Var.playSoundEffect(0);
                    TLRPC.Message message = pa7Var.k;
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
                                                wallettransaction.incoming = !pa7Var.P3();
                                                wallettransaction.comment = tL_messageActionGramTransfer.comment;
                                                wallettransaction.comment_encrypted = tL_messageActionGramTransfer.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = tL_messageActionGramTransfer.comment_encrypted_preparing;
                                                wallettransaction.amount = tL_messageActionGramTransfer.amount;
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !bkc.C(pa7.B0(pa7Var.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = pa7.B0(pa7Var.k);
                                                } else {
                                                    TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = new TL_wallet.walletTransactionPeerOnramp();
                                                    wallettransactionpeeronramp.provider_name = tL_messageActionGramTransfer.onramp_provider_name;
                                                    wallettransactionpeeronramp.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransaction.peer = wallettransactionpeeronramp;
                                                }
                                                wallettransaction.preview = true;
                                                wallettransaction.date = pa7Var.k.date;
                                            }
                                        }
                                        wallettransaction2 = wallettransaction;
                                        im1Var = new im1(pm1Var, (byte) 0);
                                        if (!pm1Var.P0.P3() || !xi7.s1(pm1Var.H).x3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            ozc.L0(pm1Var.getContext(), pm1Var.H, wallettransaction2, null, null, null, im1Var, pm1Var.g1);
                                            break;
                                        } else {
                                            xi7.s1(pm1Var.H).w4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = pm1Var.getContext();
                                            int i2 = pm1Var.H;
                                            iwb iwbVar = pm1Var.g1;
                                            vy0 h = op9.h(1, iwbVar, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = bm.M(16.0f);
                                            int i3 = nwb.h5;
                                            Drawable b0 = nwb.b0(M, nwb.w0(i3, iwbVar));
                                            hxb M2 = lxb.M(i3);
                                            frameLayout.setBackground(b0);
                                            lxb.j(frameLayout, b0, M2, null, iwbVar);
                                            frameLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, k1f.c(-2.0f, -1));
                                            linearLayout.addView(new v0d(dv7.E1, context, false), k1f.t(dv7.E1, dv7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(kh6.M0(2131742699, null));
                                            lxb.X(textView, nwb.j5, iwbVar);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(bm.q1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView m = js8.m(linearLayout, textView, k1f.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            double d = xi7.s1(i2).n4.k.i;
                                            m.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? kh6.M0(2131742698, null) : kh6.a0(null, null, 2131742697, c.w(1000000000L, false), String.format(kh6.D0().y, "%.2f", Double.valueOf(d))));
                                            lxb.X(m, nwb.r5, iwbVar);
                                            m.setTextSize(1, 14.0f);
                                            m.setGravity(17);
                                            m.setLineSpacing(bm.M(1.0f), 1.0f);
                                            linearLayout.addView(m, k1f.t(-1, -2, 1, 0, 0, 0, 24));
                                            hzc hzcVar = new hzc(context, iwbVar);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131742696, null));
                                            wo2 wo2Var = new wo2(R.drawable.mini_attach, 2);
                                            wo2Var.c(bm.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(wo2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new wo2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            hzcVar.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
                                            hzcVar.a(R.drawable.wallet_intro_telegram, kh6.M0(2131742586, null), spannableStringBuilder);
                                            ImageView imageView = hzcVar.b;
                                            int i4 = nwb.n6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            lxb.s(imageView, i4, iwbVar, mode);
                                            linearLayout.addView(hzcVar, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            hzc hzcVar2 = new hzc(context, iwbVar);
                                            hzcVar2.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
                                            hzcVar2.a(R.drawable.wallet_intro_trade, kh6.M0(2131742493, null), kh6.M0(2131742694, null));
                                            lxb.s(hzcVar2.b, i4, iwbVar, mode);
                                            linearLayout.addView(hzcVar2, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            hzc hzcVar3 = new hzc(context, iwbVar);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kh6.M0(2131742695, null));
                                            wo2 wo2Var2 = new wo2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(wo2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new wo2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i5 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new wo2(R.drawable.wallet_intro_arrow, 2), indexOf5, i5, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i5);
                                            }
                                            hzcVar3.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
                                            hzcVar3.a(R.drawable.wallet_intro_store, kh6.M0(2131742513, null), spannableStringBuilder2);
                                            lxb.s(hzcVar3.b, nwb.n6, iwbVar, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(hzcVar3, k1f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            l61 i6 = kwb.i(24, iwbVar, context, true);
                                            i6.setText(kh6.M0(2131742684, null));
                                            linearLayout.addView(i6, k1f.t(-1, 48, 1, 0, 0, 0, 0));
                                            w7f.b(i6, 0.02f, 1.1f);
                                            h.N = frameLayout;
                                            vy0[] vy0VarArr = {h};
                                            vy0VarArr[0].n0(true);
                                            vy0VarArr[0].G();
                                            i6.setOnClickListener(new g5(vy0VarArr, (byte) 8));
                                            vy0VarArr[0].show();
                                            vy0VarArr[0].n(new cw0(pm1Var, wallettransaction2, im1Var, (byte) 23));
                                            break;
                                        }
                                    }
                                }
                            }
                            if (pa7Var.k.random_id != 0) {
                                ArrayList arrayList = D.p;
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj = arrayList.get(i7);
                                    i7++;
                                    wallettransaction = (TL_wallet.walletTransaction) obj;
                                    ArrayList arrayList2 = arrayList;
                                    if (wallettransaction.random_id != pa7Var.k.random_id) {
                                        arrayList = arrayList2;
                                    } else {
                                        if (wallettransaction == null) {
                                        }
                                        wallettransaction2 = wallettransaction;
                                        im1Var = new im1(pm1Var, (byte) 0);
                                        if (!pm1Var.P0.P3()) {
                                        }
                                        ozc.L0(pm1Var.getContext(), pm1Var.H, wallettransaction2, null, null, null, im1Var, pm1Var.g1);
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    wallettransaction2 = wallettransaction;
                    im1Var = new im1(pm1Var, (byte) 0);
                    if (!pm1Var.P0.P3()) {
                    }
                    ozc.L0(pm1Var.getContext(), pm1Var.H, wallettransaction2, null, null, null, im1Var, pm1Var.g1);
                }
                break;
            case 2:
                this.b.T();
                break;
            case 3:
                pm1 pm1Var2 = this.b;
                mm1 mm1Var2 = pm1Var2.f1;
                if (mm1Var2 != null) {
                    mm1Var2.W(pm1Var2);
                    break;
                }
                break;
            case 4:
                pm1 pm1Var3 = this.b;
                pm1Var3.post(new im1(pm1Var3, (byte) 6));
                break;
            case 5:
                this.b.requestLayout();
                break;
            case 6:
                pm1 pm1Var4 = this.b;
                pm1Var4.G = false;
                pm1Var4.getMessageObject().N0 = true;
                pm1Var4.s1.f.clear();
                pm1Var4.invalidate();
                break;
            default:
                this.b.invalidate();
                break;
        }
    }
}
