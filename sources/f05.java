// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class f05 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new f05());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        p8a p8aVar = (p8a) view;
        TLRPC.Chat chat = (TLRPC.Chat) cecVar.H;
        p8aVar.h(chat.participants_count, chat);
        p8aVar.setDivider(z);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        p8a p8aVar = new p8a(context, false, false, stbVar, false);
        p8aVar.setCellBackgroundVisible(false);
        return p8aVar;
    }
}
