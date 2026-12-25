// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d85 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new d85());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        qka qkaVar = (qka) view;
        qkaVar.setUser((TLRPC.User) yrcVar.H);
        CharSequence charSequence = yrcVar.n;
        if (charSequence != null) {
            qkaVar.setSubtitle(charSequence);
            qkaVar.setSubtitleColorKey(d7c.l5);
        }
        qkaVar.setOptions(yrcVar.E);
        qkaVar.setDivider(z);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        qka qkaVar = new qka(context, false, false, z6cVar, false);
        qkaVar.setCellBackgroundVisible(false);
        return qkaVar;
    }
}
