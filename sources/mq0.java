// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mq0 extends fg9 {
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    public final void E(wo6 wo6Var) {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        for (int i = 0; i < wo6Var.m(); i++) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) wo6Var.n(i);
            for (int i2 = 0; i2 < botInfo.commands.size(); i2++) {
                TLRPC.BotCommand botCommand = botInfo.commands.get(i2);
                if (botCommand != null && botCommand.command != null) {
                    arrayList.add("/" + botCommand.command);
                    arrayList2.add(botCommand.description);
                    arrayList3.add(Boolean.valueOf(botCommand.ephemeral));
                }
            }
        }
        f();
    }

    @Override // lg9
    public final int b() {
        return this.c.size();
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        lq0 lq0Var = (lq0) hh9Var.a;
        String str = (String) this.c.get(i);
        if (((Boolean) this.e.get(i)).booleanValue()) {
            ip2 ip2Var = new ip2(R.drawable.mini_ephemeral_hidden_14, 0);
            ip2Var.a(gyb.u6);
            ip2Var.n = 1;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.append((CharSequence) " *");
            spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            lq0Var.a.setText(spannableStringBuilder);
        } else {
            lq0Var.a.setText(str);
        }
        lq0Var.b.setText((CharSequence) this.d.get(i));
        lq0Var.c = str;
    }
}
