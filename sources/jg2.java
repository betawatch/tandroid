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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg2 b;

    public /* synthetic */ jg2(kg2 kg2Var, byte b) {
        this.a = b;
        this.b = kg2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        z77 messageObject;
        TL_wallet.walletTransaction wallettransaction;
        jg2 jg2Var;
        byte b = this.a;
        kg2 kg2Var = this.b;
        switch (b) {
            case 0:
                if (kg2Var.k0() && (messageObject = kg2Var.getMessageObject()) != null && messageObject.k != null) {
                    c F = c.F(kg2Var.getCurrentAccount());
                    xbc xbcVar = (xbc) messageObject.k.action;
                    byte b2 = 1;
                    boolean z = messageObject.c4() && messageObject.k.send_state == 2;
                    boolean z2 = messageObject.c4() && messageObject.k.send_state == 1;
                    kg2Var.playSoundEffect(0);
                    fac facVar = messageObject.k;
                    if (facVar != null) {
                        gac gacVar = facVar.action;
                        if (gacVar instanceof xbc) {
                            xbc xbcVar2 = (xbc) gacVar;
                            if (!TextUtils.isEmpty(xbcVar2.transaction_id) && F.n != null) {
                                for (int i = 0; i < F.n.c.size(); i++) {
                                    wallettransaction = (TL_wallet.walletTransaction) F.n.c.get(i);
                                    if (TextUtils.equals(wallettransaction.id, xbcVar2.transaction_id)) {
                                        if (wallettransaction == null) {
                                            if ((!z2 && !TextUtils.isEmpty(xbcVar.transaction_id)) || xbcVar.comment_encrypted_preparing) {
                                                wallettransaction = new TL_wallet.walletTransaction();
                                                wallettransaction.id = xbcVar.transaction_id;
                                                wallettransaction.failed = z;
                                                wallettransaction.pending = z2;
                                                wallettransaction.incoming = !messageObject.c4();
                                                wallettransaction.comment = xbcVar.comment;
                                                wallettransaction.comment_encrypted = xbcVar.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = xbcVar.comment_encrypted_preparing;
                                                wallettransaction.amount = xbcVar.amount;
                                                if (TextUtils.isEmpty(xbcVar.onramp_provider_name) || !iif.C(z77.E0(messageObject.k))) {
                                                    lcd lcdVar = new lcd();
                                                    wallettransaction.peer = lcdVar;
                                                    lcdVar.address = xbcVar.peer_address;
                                                    lcdVar.user_id = z77.E0(messageObject.k);
                                                } else {
                                                    hcd hcdVar = new hcd();
                                                    hcdVar.provider_name = xbcVar.onramp_provider_name;
                                                    hcdVar.address = xbcVar.peer_address;
                                                    wallettransaction.peer = hcdVar;
                                                }
                                                wallettransaction.preview = true;
                                                wallettransaction.date = messageObject.k.date;
                                            }
                                        }
                                        jg2Var = new jg2(kg2Var, b2);
                                        if (!messageObject.c4() || !gg7.w1(kg2Var.getCurrentAccount()).A3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            wzf.V0(kg2Var.getContext(), kg2Var.getCurrentAccount(), wallettransaction, null, null, null, jg2Var, kg2Var.getResourcesProvider());
                                            break;
                                        } else {
                                            gg7.w1(kg2Var.getCurrentAccount()).A4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = kg2Var.getContext();
                                            int currentAccount = kg2Var.getCurrentAccount();
                                            wue resourcesProvider = kg2Var.getResourcesProvider();
                                            sy0 g = dd8.g(1, resourcesProvider, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = pm.M(16.0f);
                                            int i2 = ave.b5;
                                            Drawable Z = ave.Z(M, ave.u0(i2, resourcesProvider));
                                            xve M2 = bwe.M(i2);
                                            frameLayout.setBackground(Z);
                                            bwe.j(frameLayout, Z, M2, null, resourcesProvider);
                                            frameLayout.setPadding(pm.M(36.0f), 0, pm.M(36.0f), pm.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, g2i.c(-2.0f, -1));
                                            linearLayout.addView(new b1g(ws7.E1, context, false), g2i.t(ws7.E1, ws7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(rf6.M0(2131742521, null));
                                            bwe.X(textView, ave.d5, resourcesProvider);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(pm.r1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView l = dd8.l(linearLayout, textView, g2i.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
                                            double d = gg7.w1(currentAccount).r4.k.i;
                                            l.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? rf6.M0(2131742520, null) : rf6.a0(null, null, 2131742519, c.y(1000000000L, false), String.format(rf6.D0().y, "%.2f", Double.valueOf(d))));
                                            bwe.X(l, ave.l5, resourcesProvider);
                                            l.setTextSize(1, 14.0f);
                                            l.setGravity(17);
                                            l.setLineSpacing(pm.M(1.0f), 1.0f);
                                            linearLayout.addView(l, g2i.t(-1, -2, 1, 0, 0, 0, 24));
                                            ozf ozfVar = new ozf(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131742518, null));
                                            fn2 fn2Var = new fn2(R.drawable.mini_attach, 2);
                                            fn2Var.c(pm.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(fn2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new fn2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            ozfVar.setPadding(pm.M(0.0f), pm.M(8.0f), pm.M(0.0f), pm.M(8.0f));
                                            ozfVar.a(R.drawable.wallet_intro_telegram, rf6.M0(2131742407, null), spannableStringBuilder);
                                            ImageView imageView = ozfVar.b;
                                            int i3 = ave.h6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            bwe.s(imageView, i3, resourcesProvider, mode);
                                            linearLayout.addView(ozfVar, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            ozf ozfVar2 = new ozf(context, resourcesProvider);
                                            ozfVar2.setPadding(pm.M(0.0f), pm.M(8.0f), pm.M(0.0f), pm.M(8.0f));
                                            ozfVar2.a(R.drawable.wallet_intro_trade, rf6.M0(2131742311, null), rf6.M0(2131742516, null));
                                            bwe.s(ozfVar2.b, i3, resourcesProvider, mode);
                                            linearLayout.addView(ozfVar2, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            ozf ozfVar3 = new ozf(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rf6.M0(2131742517, null));
                                            fn2 fn2Var2 = new fn2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(fn2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new fn2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i4 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new fn2(R.drawable.wallet_intro_arrow, 2), indexOf5, i4, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i4);
                                            }
                                            ozfVar3.setPadding(pm.M(0.0f), pm.M(8.0f), pm.M(0.0f), pm.M(8.0f));
                                            ozfVar3.a(R.drawable.wallet_intro_store, rf6.M0(2131742331, null), spannableStringBuilder2);
                                            bwe.s(ozfVar3.b, ave.h6, resourcesProvider, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(ozfVar3, g2i.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            k61 i5 = loa.i(24, resourcesProvider, context, true);
                                            i5.setText(rf6.M0(2131742506, null));
                                            linearLayout.addView(i5, g2i.t(-1, 48, 1, 0, 0, 0, 0));
                                            u8i.b(i5, 0.02f, 1.1f);
                                            g.Q = frameLayout;
                                            sy0[] sy0VarArr = {g};
                                            sy0VarArr[0].n0(true);
                                            sy0VarArr[0].D();
                                            i5.setOnClickListener(new i5(sy0VarArr, (byte) 9));
                                            sy0VarArr[0].show();
                                            sy0VarArr[0].n(new qo1(kg2Var, wallettransaction2, jg2Var, (byte) 22));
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
                                        jg2Var = new jg2(kg2Var, b2);
                                        if (!messageObject.c4()) {
                                        }
                                        wzf.V0(kg2Var.getContext(), kg2Var.getCurrentAccount(), wallettransaction, null, null, null, jg2Var, kg2Var.getResourcesProvider());
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    jg2Var = new jg2(kg2Var, b2);
                    if (!messageObject.c4()) {
                    }
                    wzf.V0(kg2Var.getContext(), kg2Var.getCurrentAccount(), wallettransaction, null, null, null, jg2Var, kg2Var.getResourcesProvider());
                }
                break;
            case 1:
                e I = kg2Var.getDelegate() != null ? kg2Var.getDelegate().I() : null;
                if (I == null) {
                    I = LaunchActivity.T();
                }
                if (I != null) {
                    I.presentFragment(new wzf());
                    break;
                }
                break;
            default:
                kg2Var.invalidate();
                break;
        }
    }
}
