// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gq0 extends be9 {
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    public final void E(qm6 qm6Var) {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        for (int i = 0; i < qm6Var.m(); i++) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) qm6Var.n(i);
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

    @Override // ie9
    public final int b() {
        return this.c.size();
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        fq0 fq0Var = (fq0) ef9Var.a;
        String str = (String) this.c.get(i);
        if (((Boolean) this.e.get(i)).booleanValue()) {
            ro2 ro2Var = new ro2(R.drawable.mini_ephemeral_hidden_14, 0);
            ro2Var.a(svb.A6);
            ro2Var.n = 1;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.append((CharSequence) " *");
            spannableStringBuilder.setSpan(ro2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            fq0Var.a.setText(spannableStringBuilder);
        } else {
            fq0Var.a.setText(str);
        }
        fq0Var.b.setText((CharSequence) this.d.get(i));
        fq0Var.c = str;
    }
}
