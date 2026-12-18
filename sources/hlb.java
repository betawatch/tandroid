// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hlb extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new hlb());
    }

    @Override // yqc
    public final void a(bn9 bn9Var, View view, zqc zqcVar) {
        ilb ilbVar = (ilb) view;
        boolean z = false;
        ilbVar.b(zqcVar != null && zqcVar.e, true);
        if ((bn9Var instanceof qsc) && ((qsc) bn9Var).o3) {
            z = true;
        }
        ilbVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // yqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        int i = kscVar.f;
        ilb ilbVar = (ilb) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) zqcVar.H;
        boolean z2 = false;
        ilbVar.d(tL_messages_stickerSet, z, false);
        ilbVar.b(zqcVar.e, false);
        ilbVar.c(qscVar.o3);
        ilbVar.setOnOptionsClick(zqcVar.E);
        ilbVar.H.setOnClickListener(zqcVar.F);
        ilbVar.I.setOnClickListener(zqcVar.F);
        ilbVar.J.setOnClickListener(zqcVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean D0 = l47.d0(i).D0(tL_messages_stickerSet.set.id, true);
        boolean p = ztc.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (ug7.r3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = D0 ? 4 : 3;
            } else if (D0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            ilbVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        ilbVar.e(i2);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        ilb ilbVar = new ilb(context, 1);
        if (bn9Var instanceof qsc) {
            ilbVar.setOnReorderButtonTouchListener(new h8((qsc) bn9Var, ilbVar, (byte) 7));
        }
        return ilbVar;
    }
}
