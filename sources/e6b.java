// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e6b extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new e6b());
    }

    @Override // sac
    public final void a(l99 l99Var, View view, tac tacVar) {
        f6b f6bVar = (f6b) view;
        boolean z = false;
        f6bVar.b(tacVar != null && tacVar.e, true);
        if ((l99Var instanceof hcc) && ((hcc) l99Var).k3) {
            z = true;
        }
        f6bVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // sac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        int i = cccVar.f;
        f6b f6bVar = (f6b) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tacVar.H;
        boolean z2 = false;
        f6bVar.d(tL_messages_stickerSet, z, false);
        f6bVar.b(tacVar.e, false);
        f6bVar.c(hccVar.k3);
        f6bVar.setOnOptionsClick(tacVar.E);
        f6bVar.E.setOnClickListener(tacVar.F);
        f6bVar.F.setOnClickListener(tacVar.F);
        f6bVar.G.setOnClickListener(tacVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean D0 = ot6.d0(i).D0(tL_messages_stickerSet.set.id, true);
        boolean p = pdc.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (y57.m3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = D0 ? 4 : 3;
            } else if (D0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            f6bVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        f6bVar.e(i2);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        f6b f6bVar = new f6b(context, 1);
        if (l99Var instanceof hcc) {
            f6bVar.setOnReorderButtonTouchListener(new f8((hcc) l99Var, f6bVar, (byte) 7));
        }
        return f6bVar;
    }
}
