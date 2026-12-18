// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cr0 extends an9 {
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;

    @Override // an9
    public final boolean D(co9 co9Var) {
        return true;
    }

    public final void E(cu6 cu6Var) {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        for (int i = 0; i < cu6Var.m(); i++) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) cu6Var.n(i);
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

    @Override // gn9
    public final int b() {
        return this.c.size();
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        br0 br0Var = (br0) co9Var.a;
        String str = (String) this.c.get(i);
        if (((Boolean) this.e.get(i)).booleanValue()) {
            mq2 mq2Var = new mq2(R.drawable.mini_ephemeral_hidden_14, 0);
            mq2Var.a(j6c.u6);
            mq2Var.n = 1;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.append((CharSequence) " *");
            spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            br0Var.a.setText(spannableStringBuilder);
        } else {
            br0Var.a.setText(str);
        }
        br0Var.b.setText((CharSequence) this.d.get(i));
        br0Var.c = str;
    }
}
