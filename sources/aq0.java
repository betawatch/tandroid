// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class aq0 extends lc9 {
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    public final void E(am6 am6Var) {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        for (int i = 0; i < am6Var.m(); i++) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) am6Var.n(i);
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

    @Override // sc9
    public final int b() {
        return this.c.size();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        zp0 zp0Var = (zp0) pd9Var.a;
        String str = (String) this.c.get(i);
        if (((Boolean) this.e.get(i)).booleanValue()) {
            mo2 mo2Var = new mo2(R.drawable.mini_ephemeral_hidden_14, 0);
            mo2Var.a(xtb.A6);
            mo2Var.n = 1;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.append((CharSequence) " *");
            spannableStringBuilder.setSpan(mo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            zp0Var.a.setText(spannableStringBuilder);
        } else {
            zp0Var.a.setText(str);
        }
        zp0Var.b.setText((CharSequence) this.d.get(i));
        zp0Var.c = str;
    }
}
