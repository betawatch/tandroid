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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        a87 a87Var;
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
                    w.presentFragment(new cwc());
                    break;
                }
                break;
            case 1:
                rl1 rl1Var = this.b;
                if (rl1Var.T() && (a87Var = rl1Var.Q0) != null && a87Var.k != null) {
                    c D = c.D(rl1Var.I);
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) a87Var.k.action;
                    boolean z = a87Var.O3() && a87Var.k.send_state == 2;
                    boolean z2 = a87Var.O3() && a87Var.k.send_state == 1;
                    rl1Var.playSoundEffect(0);
                    TLRPC.Message message = a87Var.k;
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
                                                wallettransaction.incoming = !a87Var.O3();
                                                wallettransaction.comment = tL_messageActionGramTransfer.comment;
                                                wallettransaction.comment_encrypted = tL_messageActionGramTransfer.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = tL_messageActionGramTransfer.comment_encrypted_preparing;
                                                wallettransaction.amount = tL_messageActionGramTransfer.amount;
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !ogc.C(a87.B0(a87Var.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = a87.B0(a87Var.k);
                                                } else {
                                                    TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = new TL_wallet.walletTransactionPeerOnramp();
                                                    wallettransactionpeeronramp.provider_name = tL_messageActionGramTransfer.onramp_provider_name;
                                                    wallettransactionpeeronramp.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransaction.peer = wallettransactionpeeronramp;
                                                }
                                                wallettransaction.preview = true;
                                                wallettransaction.date = a87Var.k.date;
                                            }
                                        }
                                        wallettransaction2 = wallettransaction;
                                        kl1Var = new kl1(rl1Var, (byte) 0);
                                        if (!rl1Var.Q0.O3() || !fg7.s1(rl1Var.I).v3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            cwc.K0(rl1Var.getContext(), rl1Var.I, wallettransaction2, null, null, null, kl1Var, rl1Var.h1);
                                            break;
                                        } else {
                                            fg7.s1(rl1Var.I).v4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = rl1Var.getContext();
                                            int i2 = rl1Var.I;
                                            ysb ysbVar = rl1Var.h1;
                                            yx0 h = mm9.h(1, ysbVar, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = gl.M(16.0f);
                                            int i3 = ctb.h5;
                                            Drawable b0 = ctb.b0(M, ctb.v0(i3, ysbVar));
                                            wtb M2 = aub.M(i3);
                                            frameLayout.setBackground(b0);
                                            aub.j(frameLayout, b0, M2, null, ysbVar);
                                            frameLayout.setPadding(gl.M(36.0f), 0, gl.M(36.0f), gl.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, uxe.c(-2.0f, -1));
                                            linearLayout.addView(new ixc(nr7.E1, context, false), uxe.t(nr7.E1, nr7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(ve6.M0(2131742758, null));
                                            aub.X(textView, ctb.j5, ysbVar);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(gl.o1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView m = yo8.m(linearLayout, textView, uxe.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            double d = fg7.s1(i2).l4.k.i;
                                            m.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? ve6.M0(2131742757, null) : ve6.a0(null, null, 2131742756, c.w(1000000000L, false), String.format(ve6.D0().y, "%.2f", Double.valueOf(d))));
                                            aub.X(m, ctb.r5, ysbVar);
                                            m.setTextSize(1, 14.0f);
                                            m.setGravity(17);
                                            m.setLineSpacing(gl.M(1.0f), 1.0f);
                                            linearLayout.addView(m, uxe.t(-1, -2, 1, 0, 0, 0, 24));
                                            vvc vvcVar = new vvc(context, ysbVar);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131742755, null));
                                            zn2 zn2Var = new zn2(R.drawable.mini_attach, 2);
                                            zn2Var.c(gl.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(zn2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new zn2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            vvcVar.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
                                            vvcVar.a(R.drawable.wallet_intro_telegram, ve6.M0(2131742645, null), spannableStringBuilder);
                                            ImageView imageView = vvcVar.b;
                                            int i4 = ctb.n6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            aub.s(imageView, i4, ysbVar, mode);
                                            linearLayout.addView(vvcVar, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            vvc vvcVar2 = new vvc(context, ysbVar);
                                            vvcVar2.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
                                            vvcVar2.a(R.drawable.wallet_intro_trade, ve6.M0(2131742552, null), ve6.M0(2131742753, null));
                                            aub.s(vvcVar2.b, i4, ysbVar, mode);
                                            linearLayout.addView(vvcVar2, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            vvc vvcVar3 = new vvc(context, ysbVar);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ve6.M0(2131742754, null));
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
                                            vvcVar3.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
                                            vvcVar3.a(R.drawable.wallet_intro_store, ve6.M0(2131742572, null), spannableStringBuilder2);
                                            aub.s(vvcVar3.b, ctb.n6, ysbVar, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(vvcVar3, uxe.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            o51 i6 = nsb.i(24, ysbVar, context, true);
                                            i6.setText(ve6.M0(2131742743, null));
                                            linearLayout.addView(i6, uxe.t(-1, 48, 1, 0, 0, 0, 0));
                                            f4f.b(i6, 0.02f, 1.1f);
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
                            if (a87Var.k.random_id != 0) {
                                ArrayList arrayList = D.p;
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj = arrayList.get(i7);
                                    i7++;
                                    wallettransaction = (TL_wallet.walletTransaction) obj;
                                    ArrayList arrayList2 = arrayList;
                                    if (wallettransaction.random_id != a87Var.k.random_id) {
                                        arrayList = arrayList2;
                                    } else {
                                        if (wallettransaction == null) {
                                        }
                                        wallettransaction2 = wallettransaction;
                                        kl1Var = new kl1(rl1Var, (byte) 0);
                                        if (!rl1Var.Q0.O3()) {
                                        }
                                        cwc.K0(rl1Var.getContext(), rl1Var.I, wallettransaction2, null, null, null, kl1Var, rl1Var.h1);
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
                    cwc.K0(rl1Var.getContext(), rl1Var.I, wallettransaction2, null, null, null, kl1Var, rl1Var.h1);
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
