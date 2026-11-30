// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dp0 extends k99 {
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    public final void E(ej6 ej6Var) {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        for (int i = 0; i < ej6Var.m(); i++) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) ej6Var.n(i);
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

    @Override // r99
    public final int b() {
        return this.c.size();
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        cp0 cp0Var = (cp0) na9Var.a;
        String str = (String) this.c.get(i);
        if (((Boolean) this.e.get(i)).booleanValue()) {
            fn2 fn2Var = new fn2(R.drawable.mini_ephemeral_hidden_14, 0);
            fn2Var.a(pqb.A6);
            fn2Var.n = 1;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.append((CharSequence) " *");
            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            cp0Var.a.setText(spannableStringBuilder);
        } else {
            cp0Var.a.setText(str);
        }
        cp0Var.b.setText((CharSequence) this.d.get(i));
        cp0Var.c = str;
    }
}
