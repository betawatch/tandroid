// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kq0 extends ai9 {
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    public final void E(kp6 kp6Var) {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        for (int i = 0; i < kp6Var.m(); i++) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) kp6Var.n(i);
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

    @Override // gi9
    public final int b() {
        return this.c.size();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        jq0 jq0Var = (jq0) cj9Var.a;
        String str = (String) this.c.get(i);
        if (((Boolean) this.e.get(i)).booleanValue()) {
            gp2 gp2Var = new gp2(R.drawable.mini_ephemeral_hidden_14, 0);
            gp2Var.a(p0c.u6);
            gp2Var.n = 1;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.append((CharSequence) " *");
            spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            jq0Var.a.setText(spannableStringBuilder);
        } else {
            jq0Var.a.setText(str);
        }
        jq0Var.b.setText((CharSequence) this.d.get(i));
        jq0Var.c = str;
    }
}
