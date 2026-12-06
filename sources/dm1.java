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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ km1 b;

    public /* synthetic */ dm1(km1 km1Var, byte b) {
        this.a = b;
        this.b = km1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        k97 k97Var;
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletTransaction wallettransaction2;
        dm1 dm1Var;
        switch (this.a) {
            case 0:
                hm1 hm1Var = this.b.f1;
                e v = hm1Var != null ? hm1Var.v() : null;
                if (v == null) {
                    v = LaunchActivity.S();
                }
                if (v != null) {
                    v.presentFragment(new wyc());
                    break;
                }
                break;
            case 1:
                km1 km1Var = this.b;
                if (km1Var.U() && (k97Var = km1Var.P0) != null && k97Var.k != null) {
                    c D = c.D(km1Var.H);
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) k97Var.k.action;
                    boolean z = k97Var.P3() && k97Var.k.send_state == 2;
                    boolean z2 = k97Var.P3() && k97Var.k.send_state == 1;
                    km1Var.playSoundEffect(0);
                    TLRPC.Message message = k97Var.k;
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
                                                wallettransaction.incoming = !k97Var.P3();
                                                wallettransaction.comment = tL_messageActionGramTransfer.comment;
                                                wallettransaction.comment_encrypted = tL_messageActionGramTransfer.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = tL_messageActionGramTransfer.comment_encrypted_preparing;
                                                wallettransaction.amount = tL_messageActionGramTransfer.amount;
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !ijc.C(k97.B0(k97Var.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = k97.B0(k97Var.k);
                                                } else {
                                                    TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = new TL_wallet.walletTransactionPeerOnramp();
                                                    wallettransactionpeeronramp.provider_name = tL_messageActionGramTransfer.onramp_provider_name;
                                                    wallettransactionpeeronramp.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransaction.peer = wallettransactionpeeronramp;
                                                }
                                                wallettransaction.preview = true;
                                                wallettransaction.date = k97Var.k.date;
                                            }
                                        }
                                        wallettransaction2 = wallettransaction;
                                        dm1Var = new dm1(km1Var, (byte) 0);
                                        if (!km1Var.P0.P3() || !qh7.s1(km1Var.H).x3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            wyc.L0(km1Var.getContext(), km1Var.H, wallettransaction2, null, null, null, dm1Var, km1Var.g1);
                                            break;
                                        } else {
                                            qh7.s1(km1Var.H).w4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = km1Var.getContext();
                                            int i2 = km1Var.H;
                                            nvb nvbVar = km1Var.g1;
                                            qy0 h = to9.h(1, nvbVar, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = ul.M(16.0f);
                                            int i3 = svb.h5;
                                            Drawable b0 = svb.b0(M, svb.w0(i3, nvbVar));
                                            mwb M2 = qwb.M(i3);
                                            frameLayout.setBackground(b0);
                                            qwb.j(frameLayout, b0, M2, null, nvbVar);
                                            frameLayout.setPadding(ul.M(36.0f), 0, ul.M(36.0f), ul.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, n0f.c(-2.0f, -1));
                                            linearLayout.addView(new c0d(yt7.E1, context, false), n0f.t(yt7.E1, yt7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(fg6.M0(2131742708, null));
                                            qwb.X(textView, svb.j5, nvbVar);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(ul.p1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView m = er8.m(linearLayout, textView, n0f.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            double d = qh7.s1(i2).n4.k.i;
                                            m.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? fg6.M0(2131742707, null) : fg6.a0(null, null, 2131742706, c.w(1000000000L, false), String.format(fg6.D0().y, "%.2f", Double.valueOf(d))));
                                            qwb.X(m, svb.r5, nvbVar);
                                            m.setTextSize(1, 14.0f);
                                            m.setGravity(17);
                                            m.setLineSpacing(ul.M(1.0f), 1.0f);
                                            linearLayout.addView(m, n0f.t(-1, -2, 1, 0, 0, 0, 24));
                                            pyc pycVar = new pyc(context, nvbVar);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131742705, null));
                                            ro2 ro2Var = new ro2(R.drawable.mini_attach, 2);
                                            ro2Var.c(ul.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(ro2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new ro2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            pycVar.setPadding(ul.M(0.0f), ul.M(8.0f), ul.M(0.0f), ul.M(8.0f));
                                            pycVar.a(R.drawable.wallet_intro_telegram, fg6.M0(2131742595, null), spannableStringBuilder);
                                            ImageView imageView = pycVar.b;
                                            int i4 = svb.n6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            qwb.s(imageView, i4, nvbVar, mode);
                                            linearLayout.addView(pycVar, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            pyc pycVar2 = new pyc(context, nvbVar);
                                            pycVar2.setPadding(ul.M(0.0f), ul.M(8.0f), ul.M(0.0f), ul.M(8.0f));
                                            pycVar2.a(R.drawable.wallet_intro_trade, fg6.M0(2131742502, null), fg6.M0(2131742703, null));
                                            qwb.s(pycVar2.b, i4, nvbVar, mode);
                                            linearLayout.addView(pycVar2, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            pyc pycVar3 = new pyc(context, nvbVar);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fg6.M0(2131742704, null));
                                            ro2 ro2Var2 = new ro2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(ro2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new ro2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i5 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new ro2(R.drawable.wallet_intro_arrow, 2), indexOf5, i5, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i5);
                                            }
                                            pycVar3.setPadding(ul.M(0.0f), ul.M(8.0f), ul.M(0.0f), ul.M(8.0f));
                                            pycVar3.a(R.drawable.wallet_intro_store, fg6.M0(2131742522, null), spannableStringBuilder2);
                                            qwb.s(pycVar3.b, svb.n6, nvbVar, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(pycVar3, n0f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            g61 i6 = pvb.i(24, nvbVar, context, true);
                                            i6.setText(fg6.M0(2131742693, null));
                                            linearLayout.addView(i6, n0f.t(-1, 48, 1, 0, 0, 0, 0));
                                            b7f.b(i6, 0.02f, 1.1f);
                                            h.N = frameLayout;
                                            qy0[] qy0VarArr = {h};
                                            qy0VarArr[0].n0(true);
                                            qy0VarArr[0].F();
                                            i6.setOnClickListener(new g5(qy0VarArr, (byte) 8));
                                            qy0VarArr[0].show();
                                            qy0VarArr[0].n(new xv0(km1Var, wallettransaction2, dm1Var, (byte) 23));
                                            break;
                                        }
                                    }
                                }
                            }
                            if (k97Var.k.random_id != 0) {
                                ArrayList arrayList = D.p;
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj = arrayList.get(i7);
                                    i7++;
                                    wallettransaction = (TL_wallet.walletTransaction) obj;
                                    ArrayList arrayList2 = arrayList;
                                    if (wallettransaction.random_id != k97Var.k.random_id) {
                                        arrayList = arrayList2;
                                    } else {
                                        if (wallettransaction == null) {
                                        }
                                        wallettransaction2 = wallettransaction;
                                        dm1Var = new dm1(km1Var, (byte) 0);
                                        if (!km1Var.P0.P3()) {
                                        }
                                        wyc.L0(km1Var.getContext(), km1Var.H, wallettransaction2, null, null, null, dm1Var, km1Var.g1);
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    wallettransaction2 = wallettransaction;
                    dm1Var = new dm1(km1Var, (byte) 0);
                    if (!km1Var.P0.P3()) {
                    }
                    wyc.L0(km1Var.getContext(), km1Var.H, wallettransaction2, null, null, null, dm1Var, km1Var.g1);
                }
                break;
            case 2:
                this.b.V();
                break;
            case 3:
                km1 km1Var2 = this.b;
                hm1 hm1Var2 = km1Var2.f1;
                if (hm1Var2 != null) {
                    hm1Var2.W(km1Var2);
                    break;
                }
                break;
            case 4:
                km1 km1Var3 = this.b;
                km1Var3.post(new dm1(km1Var3, (byte) 6));
                break;
            case 5:
                this.b.requestLayout();
                break;
            case 6:
                km1 km1Var4 = this.b;
                km1Var4.G = false;
                km1Var4.getMessageObject().N0 = true;
                km1Var4.s1.f.clear();
                km1Var4.invalidate();
                break;
            default:
                this.b.invalidate();
                break;
        }
    }
}
