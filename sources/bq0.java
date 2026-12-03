// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class bq0 extends lc9 {
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    public final void E(bm6 bm6Var) {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        for (int i = 0; i < bm6Var.m(); i++) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) bm6Var.n(i);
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
        aq0 aq0Var = (aq0) pd9Var.a;
        String str = (String) this.c.get(i);
        if (((Boolean) this.e.get(i)).booleanValue()) {
            no2 no2Var = new no2(R.drawable.mini_ephemeral_hidden_14, 0);
            no2Var.a(wtb.A6);
            no2Var.n = 1;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.append((CharSequence) " *");
            spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            aq0Var.a.setText(spannableStringBuilder);
        } else {
            aq0Var.a.setText(str);
        }
        aq0Var.b.setText((CharSequence) this.d.get(i));
        aq0Var.c = str;
    }
}
