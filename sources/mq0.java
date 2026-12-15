// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mq0 extends cg9 {
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    public final void E(to6 to6Var) {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        for (int i = 0; i < to6Var.m(); i++) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) to6Var.n(i);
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

    @Override // ig9
    public final int b() {
        return this.c.size();
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        lq0 lq0Var = (lq0) eh9Var.a;
        String str = (String) this.c.get(i);
        if (((Boolean) this.e.get(i)).booleanValue()) {
            ip2 ip2Var = new ip2(R.drawable.mini_ephemeral_hidden_14, 0);
            ip2Var.a(cyb.u6);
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
