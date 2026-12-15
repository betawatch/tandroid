// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jdb extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new jdb());
    }

    @Override // yhc
    public final void a(ag9 ag9Var, View view, zhc zhcVar) {
        kdb kdbVar = (kdb) view;
        boolean z = false;
        kdbVar.b(zhcVar != null && zhcVar.e, true);
        if ((ag9Var instanceof pjc) && ((pjc) ag9Var).l3) {
            z = true;
        }
        kdbVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // yhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        int i = kjcVar.f;
        kdb kdbVar = (kdb) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) zhcVar.H;
        boolean z2 = false;
        kdbVar.d(tL_messages_stickerSet, z, false);
        kdbVar.b(zhcVar.e, false);
        kdbVar.c(pjcVar.l3);
        kdbVar.setOnOptionsClick(zhcVar.E);
        kdbVar.E.setOnClickListener(zhcVar.F);
        kdbVar.F.setOnClickListener(zhcVar.F);
        kdbVar.G.setOnClickListener(zhcVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean D0 = my6.d0(i).D0(tL_messages_stickerSet.set.id, true);
        boolean p = wkc.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (xa7.o3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = D0 ? 4 : 3;
            } else if (D0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            kdbVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        kdbVar.e(i2);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        kdb kdbVar = new kdb(context, 1);
        if (ag9Var instanceof pjc) {
            kdbVar.setOnReorderButtonTouchListener(new h8((pjc) ag9Var, kdbVar, (byte) 7));
        }
        return kdbVar;
    }
}
