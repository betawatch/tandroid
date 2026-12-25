// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bs0 extends tn9 {
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    public final void E(jv6 jv6Var) {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        for (int i = 0; i < jv6Var.m(); i++) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) jv6Var.n(i);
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

    @Override // zn9
    public final int b() {
        return this.c.size();
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        as0 as0Var = (as0) vo9Var.a;
        String str = (String) this.c.get(i);
        if (((Boolean) this.e.get(i)).booleanValue()) {
            nr2 nr2Var = new nr2(R.drawable.mini_ephemeral_hidden_14, 0);
            nr2Var.a(d7c.u6);
            nr2Var.n = 1;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.append((CharSequence) " *");
            spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            as0Var.a.setText(spannableStringBuilder);
        } else {
            as0Var.a.setText(str);
        }
        as0Var.b.setText((CharSequence) this.d.get(i));
        as0Var.c = str;
    }
}
