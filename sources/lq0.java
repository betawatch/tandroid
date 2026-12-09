// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lq0 extends gf9 {
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    public final void E(wn6 wn6Var) {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        for (int i = 0; i < wn6Var.m(); i++) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) wn6Var.n(i);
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

    @Override // mf9
    public final int b() {
        return this.c.size();
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        kq0 kq0Var = (kq0) ig9Var.a;
        String str = (String) this.c.get(i);
        if (((Boolean) this.e.get(i)).booleanValue()) {
            wo2 wo2Var = new wo2(R.drawable.mini_ephemeral_hidden_14, 0);
            wo2Var.a(nwb.A6);
            wo2Var.n = 1;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.append((CharSequence) " *");
            spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            kq0Var.a.setText(spannableStringBuilder);
        } else {
            kq0Var.a.setText(str);
        }
        kq0Var.b.setText((CharSequence) this.d.get(i));
        kq0Var.c = str;
    }
}
