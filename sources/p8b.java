// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class p8b extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new p8b());
    }

    @Override // edc
    public final void a(tb9 tb9Var, View view, fdc fdcVar) {
        q8b q8bVar = (q8b) view;
        boolean z = false;
        q8bVar.b(fdcVar != null && fdcVar.e, true);
        if ((tb9Var instanceof tec) && ((tec) tb9Var).k3) {
            z = true;
        }
        q8bVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // edc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        int i = oecVar.f;
        q8b q8bVar = (q8b) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) fdcVar.H;
        boolean z2 = false;
        q8bVar.d(tL_messages_stickerSet, z, false);
        q8bVar.b(fdcVar.e, false);
        q8bVar.c(tecVar.k3);
        q8bVar.setOnOptionsClick(fdcVar.E);
        q8bVar.E.setOnClickListener(fdcVar.F);
        q8bVar.F.setOnClickListener(fdcVar.F);
        q8bVar.G.setOnClickListener(fdcVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean D0 = ov6.d0(i).D0(tL_messages_stickerSet.set.id, true);
        boolean p = bgc.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (a87.m3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = D0 ? 4 : 3;
            } else if (D0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            q8bVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        q8bVar.e(i2);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        q8b q8bVar = new q8b(context, 1);
        if (tb9Var instanceof tec) {
            q8bVar.setOnReorderButtonTouchListener(new f8((tec) tb9Var, q8bVar, (byte) 7));
        }
        return q8bVar;
    }
}
