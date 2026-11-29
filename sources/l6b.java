// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l6b extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new l6b());
    }

    @Override // dbc
    public final void a(u99 u99Var, View view, ebc ebcVar) {
        m6b m6bVar = (m6b) view;
        boolean z = false;
        m6bVar.b(ebcVar != null && ebcVar.e, true);
        if ((u99Var instanceof scc) && ((scc) u99Var).k3) {
            z = true;
        }
        m6bVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // dbc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        int i = nccVar.f;
        m6b m6bVar = (m6b) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) ebcVar.H;
        boolean z2 = false;
        m6bVar.d(tL_messages_stickerSet, z, false);
        m6bVar.b(ebcVar.e, false);
        m6bVar.c(sccVar.k3);
        m6bVar.setOnOptionsClick(ebcVar.E);
        m6bVar.E.setOnClickListener(ebcVar.F);
        m6bVar.F.setOnClickListener(ebcVar.F);
        m6bVar.G.setOnClickListener(ebcVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean D0 = iu6.d0(i).D0(tL_messages_stickerSet.set.id, true);
        boolean p = aec.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (s67.m3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = D0 ? 4 : 3;
            } else if (D0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            m6bVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        m6bVar.e(i2);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        m6b m6bVar = new m6b(context, 1);
        if (u99Var instanceof scc) {
            m6bVar.setOnReorderButtonTouchListener(new f8((scc) u99Var, m6bVar, (byte) 7));
        }
        return m6bVar;
    }
}
