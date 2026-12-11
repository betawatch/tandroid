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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mm1 b;

    public /* synthetic */ fm1(mm1 mm1Var, byte b) {
        this.a = b;
        this.b = mm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ca7 ca7Var;
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletTransaction wallettransaction2;
        fm1 fm1Var;
        switch (this.a) {
            case 0:
                jm1 jm1Var = this.b.f1;
                e v = jm1Var != null ? jm1Var.v() : null;
                if (v == null) {
                    v = LaunchActivity.S();
                }
                if (v != null) {
                    v.presentFragment(new hzc());
                    break;
                }
                break;
            case 1:
                mm1 mm1Var = this.b;
                if (mm1Var.S() && (ca7Var = mm1Var.P0) != null && ca7Var.k != null) {
                    c D = c.D(mm1Var.H);
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) ca7Var.k.action;
                    boolean z = ca7Var.P3() && ca7Var.k.send_state == 2;
                    boolean z2 = ca7Var.P3() && ca7Var.k.send_state == 1;
                    mm1Var.playSoundEffect(0);
                    TLRPC.Message message = ca7Var.k;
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
                                                wallettransaction.incoming = !ca7Var.P3();
                                                wallettransaction.comment = tL_messageActionGramTransfer.comment;
                                                wallettransaction.comment_encrypted = tL_messageActionGramTransfer.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = tL_messageActionGramTransfer.comment_encrypted_preparing;
                                                wallettransaction.amount = tL_messageActionGramTransfer.amount;
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !rjc.C(ca7.B0(ca7Var.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = ca7.B0(ca7Var.k);
                                                } else {
                                                    TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = new TL_wallet.walletTransactionPeerOnramp();
                                                    wallettransactionpeeronramp.provider_name = tL_messageActionGramTransfer.onramp_provider_name;
                                                    wallettransactionpeeronramp.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransaction.peer = wallettransactionpeeronramp;
                                                }
                                                wallettransaction.preview = true;
                                                wallettransaction.date = ca7Var.k.date;
                                            }
                                        }
                                        wallettransaction2 = wallettransaction;
                                        fm1Var = new fm1(mm1Var, (byte) 0);
                                        if (!mm1Var.P0.P3() || !li7.s1(mm1Var.H).x3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            hzc.M0(mm1Var.getContext(), mm1Var.H, wallettransaction2, null, null, null, fm1Var, mm1Var.g1);
                                            break;
                                        } else {
                                            li7.s1(mm1Var.H).w4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = mm1Var.getContext();
                                            int i2 = mm1Var.H;
                                            ewb ewbVar = mm1Var.g1;
                                            vy0 h = gp9.h(1, ewbVar, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = am.M(16.0f);
                                            int i3 = jwb.h5;
                                            Drawable b0 = jwb.b0(M, jwb.w0(i3, ewbVar));
                                            dxb M2 = hxb.M(i3);
                                            frameLayout.setBackground(b0);
                                            hxb.j(frameLayout, b0, M2, null, ewbVar);
                                            frameLayout.setPadding(am.M(36.0f), 0, am.M(36.0f), am.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, b1f.c(-2.0f, -1));
                                            linearLayout.addView(new m0d(ru7.E1, context, false), b1f.t(ru7.E1, ru7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(jh6.M0(2131742685, null));
                                            hxb.X(textView, jwb.j5, ewbVar);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(am.q1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView m = zr8.m(linearLayout, textView, b1f.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            double d = li7.s1(i2).n4.k.i;
                                            m.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? jh6.M0(2131742684, null) : jh6.a0(null, null, 2131742683, c.w(1000000000L, false), String.format(jh6.D0().y, "%.2f", Double.valueOf(d))));
                                            hxb.X(m, jwb.r5, ewbVar);
                                            m.setTextSize(1, 14.0f);
                                            m.setGravity(17);
                                            m.setLineSpacing(am.M(1.0f), 1.0f);
                                            linearLayout.addView(m, b1f.t(-1, -2, 1, 0, 0, 0, 24));
                                            azc azcVar = new azc(context, ewbVar);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131742682, null));
                                            wo2 wo2Var = new wo2(R.drawable.mini_attach, 2);
                                            wo2Var.c(am.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(wo2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new wo2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            azcVar.setPadding(am.M(0.0f), am.M(8.0f), am.M(0.0f), am.M(8.0f));
                                            azcVar.a(R.drawable.wallet_intro_telegram, jh6.M0(2131742572, null), spannableStringBuilder);
                                            ImageView imageView = azcVar.b;
                                            int i4 = jwb.n6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            hxb.s(imageView, i4, ewbVar, mode);
                                            linearLayout.addView(azcVar, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            azc azcVar2 = new azc(context, ewbVar);
                                            azcVar2.setPadding(am.M(0.0f), am.M(8.0f), am.M(0.0f), am.M(8.0f));
                                            azcVar2.a(R.drawable.wallet_intro_trade, jh6.M0(2131742479, null), jh6.M0(2131742680, null));
                                            hxb.s(azcVar2.b, i4, ewbVar, mode);
                                            linearLayout.addView(azcVar2, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            azc azcVar3 = new azc(context, ewbVar);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jh6.M0(2131742681, null));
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
                                            azcVar3.setPadding(am.M(0.0f), am.M(8.0f), am.M(0.0f), am.M(8.0f));
                                            azcVar3.a(R.drawable.wallet_intro_store, jh6.M0(2131742499, null), spannableStringBuilder2);
                                            hxb.s(azcVar3.b, jwb.n6, ewbVar, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(azcVar3, b1f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            l61 i6 = gwb.i(24, ewbVar, context, true);
                                            i6.setText(jh6.M0(2131742670, null));
                                            linearLayout.addView(i6, b1f.t(-1, 48, 1, 0, 0, 0, 0));
                                            n7f.b(i6, 0.02f, 1.1f);
                                            h.N = frameLayout;
                                            vy0[] vy0VarArr = {h};
                                            vy0VarArr[0].n0(true);
                                            vy0VarArr[0].F();
                                            i6.setOnClickListener(new g5(vy0VarArr, (byte) 8));
                                            vy0VarArr[0].show();
                                            vy0VarArr[0].n(new xw0(mm1Var, wallettransaction2, fm1Var, (byte) 22));
                                            break;
                                        }
                                    }
                                }
                            }
                            if (ca7Var.k.random_id != 0) {
                                ArrayList arrayList = D.p;
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj = arrayList.get(i7);
                                    i7++;
                                    wallettransaction = (TL_wallet.walletTransaction) obj;
                                    ArrayList arrayList2 = arrayList;
                                    if (wallettransaction.random_id != ca7Var.k.random_id) {
                                        arrayList = arrayList2;
                                    } else {
                                        if (wallettransaction == null) {
                                        }
                                        wallettransaction2 = wallettransaction;
                                        fm1Var = new fm1(mm1Var, (byte) 0);
                                        if (!mm1Var.P0.P3()) {
                                        }
                                        hzc.M0(mm1Var.getContext(), mm1Var.H, wallettransaction2, null, null, null, fm1Var, mm1Var.g1);
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    wallettransaction2 = wallettransaction;
                    fm1Var = new fm1(mm1Var, (byte) 0);
                    if (!mm1Var.P0.P3()) {
                    }
                    hzc.M0(mm1Var.getContext(), mm1Var.H, wallettransaction2, null, null, null, fm1Var, mm1Var.g1);
                }
                break;
            case 2:
                this.b.T();
                break;
            case 3:
                mm1 mm1Var2 = this.b;
                jm1 jm1Var2 = mm1Var2.f1;
                if (jm1Var2 != null) {
                    jm1Var2.W(mm1Var2);
                    break;
                }
                break;
            case 4:
                mm1 mm1Var3 = this.b;
                mm1Var3.post(new fm1(mm1Var3, (byte) 6));
                break;
            case 5:
                this.b.requestLayout();
                break;
            case 6:
                mm1 mm1Var4 = this.b;
                mm1Var4.G = false;
                mm1Var4.getMessageObject().N0 = true;
                mm1Var4.s1.f.clear();
                mm1Var4.invalidate();
                break;
            default:
                this.b.invalidate();
                break;
        }
    }
}
