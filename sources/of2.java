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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class of2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pf2 b;

    public /* synthetic */ of2(pf2 pf2Var, byte b) {
        this.a = b;
        this.b = pf2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        n57 messageObject;
        TL_wallet.walletTransaction wallettransaction;
        of2 of2Var;
        byte b = this.a;
        pf2 pf2Var = this.b;
        switch (b) {
            case 0:
                if (pf2Var.k0() && (messageObject = pf2Var.getMessageObject()) != null && messageObject.k != null) {
                    c F = c.F(pf2Var.getCurrentAccount());
                    rac racVar = (rac) messageObject.k.action;
                    byte b2 = 1;
                    boolean z = messageObject.c4() && messageObject.k.send_state == 2;
                    boolean z2 = messageObject.c4() && messageObject.k.send_state == 1;
                    pf2Var.playSoundEffect(0);
                    a9c a9cVar = messageObject.k;
                    if (a9cVar != null) {
                        b9c b9cVar = a9cVar.action;
                        if (b9cVar instanceof rac) {
                            rac racVar2 = (rac) b9cVar;
                            if (!TextUtils.isEmpty(racVar2.transaction_id) && F.n != null) {
                                for (int i = 0; i < F.n.c.size(); i++) {
                                    wallettransaction = (TL_wallet.walletTransaction) F.n.c.get(i);
                                    if (TextUtils.equals(wallettransaction.id, racVar2.transaction_id)) {
                                        if (wallettransaction == null) {
                                            if ((!z2 && !TextUtils.isEmpty(racVar.transaction_id)) || racVar.comment_encrypted_preparing) {
                                                wallettransaction = new TL_wallet.walletTransaction();
                                                wallettransaction.id = racVar.transaction_id;
                                                wallettransaction.failed = z;
                                                wallettransaction.pending = z2;
                                                wallettransaction.incoming = !messageObject.c4();
                                                wallettransaction.comment = racVar.comment;
                                                wallettransaction.comment_encrypted = racVar.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = racVar.comment_encrypted_preparing;
                                                wallettransaction.amount = racVar.amount;
                                                if (TextUtils.isEmpty(racVar.onramp_provider_name) || !hif.C(n57.E0(messageObject.k))) {
                                                    pcd pcdVar = new pcd();
                                                    pcdVar.address = racVar.peer_address;
                                                    pcdVar.user_id = n57.E0(messageObject.k);
                                                    wallettransaction.peer = pcdVar;
                                                } else {
                                                    lcd lcdVar = new lcd();
                                                    lcdVar.provider_name = racVar.onramp_provider_name;
                                                    lcdVar.address = racVar.peer_address;
                                                    wallettransaction.peer = lcdVar;
                                                }
                                                wallettransaction.preview = true;
                                                wallettransaction.date = messageObject.k.date;
                                            }
                                        }
                                        of2Var = new of2(pf2Var, b2);
                                        if (!messageObject.c4() || !rd7.w1(pf2Var.getCurrentAccount()).A3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            szf.V0(pf2Var.getContext(), pf2Var.getCurrentAccount(), wallettransaction, null, null, null, of2Var, pf2Var.getResourcesProvider());
                                            break;
                                        } else {
                                            rd7.w1(pf2Var.getCurrentAccount()).A4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = pf2Var.getContext();
                                            int currentAccount = pf2Var.getCurrentAccount();
                                            ave resourcesProvider = pf2Var.getResourcesProvider();
                                            ny0 g = s98.g(1, resourcesProvider, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = pm.M(16.0f);
                                            int i2 = eve.b5;
                                            Drawable Z = eve.Z(M, eve.u0(i2, resourcesProvider));
                                            bwe M2 = fwe.M(i2);
                                            frameLayout.setBackground(Z);
                                            fwe.j(frameLayout, Z, M2, null, resourcesProvider);
                                            frameLayout.setPadding(pm.M(36.0f), 0, pm.M(36.0f), pm.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, f2i.c(-2.0f, -1));
                                            linearLayout.addView(new x0g(jq7.E1, context, false), f2i.t(jq7.E1, jq7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(md6.M0(2131742459, null));
                                            fwe.X(textView, eve.d5, resourcesProvider);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(pm.r1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView i3 = dja.i(linearLayout, textView, f2i.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
                                            double d = rd7.w1(currentAccount).r4.k.i;
                                            i3.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? md6.M0(2131742458, null) : md6.a0(null, null, 2131742457, c.y(1000000000L, false), String.format(md6.D0().y, "%.2f", Double.valueOf(d))));
                                            fwe.X(i3, eve.l5, resourcesProvider);
                                            i3.setTextSize(1, 14.0f);
                                            i3.setGravity(17);
                                            i3.setLineSpacing(pm.M(1.0f), 1.0f);
                                            linearLayout.addView(i3, f2i.t(-1, -2, 1, 0, 0, 0, 24));
                                            kzf kzfVar = new kzf(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131742456, null));
                                            jm2 jm2Var = new jm2(R.drawable.mini_attach, 2);
                                            jm2Var.c(pm.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(jm2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new jm2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            kzfVar.setPadding(pm.M(0.0f), pm.M(8.0f), pm.M(0.0f), pm.M(8.0f));
                                            kzfVar.a(R.drawable.wallet_intro_telegram, md6.M0(2131742345, null), spannableStringBuilder);
                                            ImageView imageView = kzfVar.b;
                                            int i4 = eve.h6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            fwe.s(imageView, i4, resourcesProvider, mode);
                                            linearLayout.addView(kzfVar, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            kzf kzfVar2 = new kzf(context, resourcesProvider);
                                            kzfVar2.setPadding(pm.M(0.0f), pm.M(8.0f), pm.M(0.0f), pm.M(8.0f));
                                            kzfVar2.a(R.drawable.wallet_intro_trade, md6.M0(2131742249, null), md6.M0(2131742454, null));
                                            fwe.s(kzfVar2.b, i4, resourcesProvider, mode);
                                            linearLayout.addView(kzfVar2, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            kzf kzfVar3 = new kzf(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(md6.M0(2131742455, null));
                                            jm2 jm2Var2 = new jm2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(jm2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new jm2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i5 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new jm2(R.drawable.wallet_intro_arrow, 2), indexOf5, i5, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i5);
                                            }
                                            kzfVar3.setPadding(pm.M(0.0f), pm.M(8.0f), pm.M(0.0f), pm.M(8.0f));
                                            kzfVar3.a(R.drawable.wallet_intro_store, md6.M0(2131742269, null), spannableStringBuilder2);
                                            fwe.s(kzfVar3.b, eve.h6, resourcesProvider, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(kzfVar3, f2i.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            e61 g2 = dja.g(24, resourcesProvider, context, true);
                                            g2.setText(md6.M0(2131742444, null));
                                            linearLayout.addView(g2, f2i.t(-1, 48, 1, 0, 0, 0, 0));
                                            bai.b(g2, 0.02f, 1.1f);
                                            g.Q = frameLayout;
                                            ny0[] ny0VarArr = {g};
                                            ny0VarArr[0].o0(true);
                                            ny0VarArr[0].D();
                                            g2.setOnClickListener(new i5(ny0VarArr, (byte) 9));
                                            ny0VarArr[0].show();
                                            ny0VarArr[0].m(new jo1(pf2Var, wallettransaction2, of2Var, (byte) 22));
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
                                        of2Var = new of2(pf2Var, b2);
                                        if (!messageObject.c4()) {
                                        }
                                        szf.V0(pf2Var.getContext(), pf2Var.getCurrentAccount(), wallettransaction, null, null, null, of2Var, pf2Var.getResourcesProvider());
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    of2Var = new of2(pf2Var, b2);
                    if (!messageObject.c4()) {
                    }
                    szf.V0(pf2Var.getContext(), pf2Var.getCurrentAccount(), wallettransaction, null, null, null, of2Var, pf2Var.getResourcesProvider());
                }
                break;
            case 1:
                e B = pf2Var.getDelegate() != null ? pf2Var.getDelegate().B() : null;
                if (B == null) {
                    B = LaunchActivity.T();
                }
                if (B != null) {
                    B.presentFragment(new szf());
                    break;
                }
                break;
            default:
                pf2Var.invalidate();
                break;
        }
    }
}
