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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl1 b;

    public /* synthetic */ kl1(rl1 rl1Var, byte b) {
        this.a = b;
        this.b = rl1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        z77 z77Var;
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletTransaction wallettransaction2;
        kl1 kl1Var;
        switch (this.a) {
            case 0:
                ol1 ol1Var = this.b.g1;
                e w = ol1Var != null ? ol1Var.w() : null;
                if (w == null) {
                    w = LaunchActivity.S();
                }
                if (w != null) {
                    w.presentFragment(new dwc());
                    break;
                }
                break;
            case 1:
                rl1 rl1Var = this.b;
                if (rl1Var.T() && (z77Var = rl1Var.Q0) != null && z77Var.k != null) {
                    c D = c.D(rl1Var.I);
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) z77Var.k.action;
                    boolean z = z77Var.O3() && z77Var.k.send_state == 2;
                    boolean z2 = z77Var.O3() && z77Var.k.send_state == 1;
                    rl1Var.playSoundEffect(0);
                    TLRPC.Message message = z77Var.k;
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
                                                wallettransaction.incoming = !z77Var.O3();
                                                wallettransaction.comment = tL_messageActionGramTransfer.comment;
                                                wallettransaction.comment_encrypted = tL_messageActionGramTransfer.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = tL_messageActionGramTransfer.comment_encrypted_preparing;
                                                wallettransaction.amount = tL_messageActionGramTransfer.amount;
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !rgc.C(z77.B0(z77Var.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = z77.B0(z77Var.k);
                                                } else {
                                                    TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = new TL_wallet.walletTransactionPeerOnramp();
                                                    wallettransactionpeeronramp.provider_name = tL_messageActionGramTransfer.onramp_provider_name;
                                                    wallettransactionpeeronramp.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransaction.peer = wallettransactionpeeronramp;
                                                }
                                                wallettransaction.preview = true;
                                                wallettransaction.date = z77Var.k.date;
                                            }
                                        }
                                        wallettransaction2 = wallettransaction;
                                        kl1Var = new kl1(rl1Var, (byte) 0);
                                        if (!rl1Var.Q0.O3() || !fg7.s1(rl1Var.I).v3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            dwc.L0(rl1Var.getContext(), rl1Var.I, wallettransaction2, null, null, null, kl1Var, rl1Var.h1);
                                            break;
                                        } else {
                                            fg7.s1(rl1Var.I).v4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = rl1Var.getContext();
                                            int i2 = rl1Var.I;
                                            atb atbVar = rl1Var.h1;
                                            yx0 h = nm9.h(1, atbVar, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = gl.M(16.0f);
                                            int i3 = etb.h5;
                                            Drawable b0 = etb.b0(M, etb.v0(i3, atbVar));
                                            ytb M2 = cub.M(i3);
                                            frameLayout.setBackground(b0);
                                            cub.j(frameLayout, b0, M2, null, atbVar);
                                            frameLayout.setPadding(gl.M(36.0f), 0, gl.M(36.0f), gl.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, vxe.c(-2.0f, -1));
                                            linearLayout.addView(new jxc(or7.E1, context, false), vxe.t(or7.E1, or7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(ue6.M0(2131742753, null));
                                            cub.X(textView, etb.j5, atbVar);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(gl.o1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView m = zo8.m(linearLayout, textView, vxe.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            double d = fg7.s1(i2).l4.k.i;
                                            m.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? ue6.M0(2131742752, null) : ue6.a0(null, null, 2131742751, c.w(1000000000L, false), String.format(ue6.D0().y, "%.2f", Double.valueOf(d))));
                                            cub.X(m, etb.r5, atbVar);
                                            m.setTextSize(1, 14.0f);
                                            m.setGravity(17);
                                            m.setLineSpacing(gl.M(1.0f), 1.0f);
                                            linearLayout.addView(m, vxe.t(-1, -2, 1, 0, 0, 0, 24));
                                            wvc wvcVar = new wvc(context, atbVar);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131742750, null));
                                            zn2 zn2Var = new zn2(R.drawable.mini_attach, 2);
                                            zn2Var.c(gl.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(zn2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new zn2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            wvcVar.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
                                            wvcVar.a(R.drawable.wallet_intro_telegram, ue6.M0(2131742640, null), spannableStringBuilder);
                                            ImageView imageView = wvcVar.b;
                                            int i4 = etb.n6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            cub.s(imageView, i4, atbVar, mode);
                                            linearLayout.addView(wvcVar, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            wvc wvcVar2 = new wvc(context, atbVar);
                                            wvcVar2.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
                                            wvcVar2.a(R.drawable.wallet_intro_trade, ue6.M0(2131742547, null), ue6.M0(2131742748, null));
                                            cub.s(wvcVar2.b, i4, atbVar, mode);
                                            linearLayout.addView(wvcVar2, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            wvc wvcVar3 = new wvc(context, atbVar);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ue6.M0(2131742749, null));
                                            zn2 zn2Var2 = new zn2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(zn2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new zn2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i5 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new zn2(R.drawable.wallet_intro_arrow, 2), indexOf5, i5, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i5);
                                            }
                                            wvcVar3.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
                                            wvcVar3.a(R.drawable.wallet_intro_store, ue6.M0(2131742567, null), spannableStringBuilder2);
                                            cub.s(wvcVar3.b, etb.n6, atbVar, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(wvcVar3, vxe.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            o51 i6 = psb.i(24, atbVar, context, true);
                                            i6.setText(ue6.M0(2131742738, null));
                                            linearLayout.addView(i6, vxe.t(-1, 48, 1, 0, 0, 0, 0));
                                            g4f.b(i6, 0.02f, 1.1f);
                                            h.N = frameLayout;
                                            yx0[] yx0VarArr = {h};
                                            yx0VarArr[0].n0(true);
                                            yx0VarArr[0].G();
                                            i6.setOnClickListener(new g5(yx0VarArr, (byte) 8));
                                            yx0VarArr[0].show();
                                            yx0VarArr[0].n(new fv0(rl1Var, wallettransaction2, kl1Var, (byte) 23));
                                            break;
                                        }
                                    }
                                }
                            }
                            if (z77Var.k.random_id != 0) {
                                ArrayList arrayList = D.p;
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj = arrayList.get(i7);
                                    i7++;
                                    wallettransaction = (TL_wallet.walletTransaction) obj;
                                    ArrayList arrayList2 = arrayList;
                                    if (wallettransaction.random_id != z77Var.k.random_id) {
                                        arrayList = arrayList2;
                                    } else {
                                        if (wallettransaction == null) {
                                        }
                                        wallettransaction2 = wallettransaction;
                                        kl1Var = new kl1(rl1Var, (byte) 0);
                                        if (!rl1Var.Q0.O3()) {
                                        }
                                        dwc.L0(rl1Var.getContext(), rl1Var.I, wallettransaction2, null, null, null, kl1Var, rl1Var.h1);
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    wallettransaction2 = wallettransaction;
                    kl1Var = new kl1(rl1Var, (byte) 0);
                    if (!rl1Var.Q0.O3()) {
                    }
                    dwc.L0(rl1Var.getContext(), rl1Var.I, wallettransaction2, null, null, null, kl1Var, rl1Var.h1);
                }
                break;
            case 2:
                this.b.U();
                break;
            case 3:
                rl1 rl1Var2 = this.b;
                ol1 ol1Var2 = rl1Var2.g1;
                if (ol1Var2 != null) {
                    ol1Var2.b0(rl1Var2);
                    break;
                }
                break;
            case 4:
                rl1 rl1Var3 = this.b;
                rl1Var3.post(new kl1(rl1Var3, (byte) 6));
                break;
            case 5:
                this.b.requestLayout();
                break;
            case 6:
                rl1 rl1Var4 = this.b;
                rl1Var4.H = false;
                rl1Var4.getMessageObject().N0 = true;
                rl1Var4.t1.f.clear();
                rl1Var4.invalidate();
                break;
            default:
                this.b.invalidate();
                break;
        }
    }
}
