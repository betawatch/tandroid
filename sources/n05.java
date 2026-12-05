// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n05 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new n05());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        w9a w9aVar = (w9a) view;
        TLRPC.Chat chat = (TLRPC.Chat) rfcVar.H;
        w9aVar.h(chat.participants_count, chat);
        w9aVar.setDivider(z);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        w9a w9aVar = new w9a(context, false, false, hvbVar, false);
        w9aVar.setCellBackgroundVisible(false);
        return w9aVar;
    }
}
