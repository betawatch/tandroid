// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jdb extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new jdb());
    }

    @Override // u6f
    public final void a(ch9 ch9Var, View view, v6f v6fVar) {
        kdb kdbVar = (kdb) view;
        boolean z = false;
        kdbVar.b(v6fVar != null && v6fVar.e, true);
        if ((ch9Var instanceof l8f) && ((l8f) ch9Var).n3) {
            z = true;
        }
        kdbVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // u6f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        int i = f8fVar.f;
        kdb kdbVar = (kdb) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) v6fVar.H;
        boolean z2 = false;
        kdbVar.d(tL_messages_stickerSet, z, false);
        kdbVar.b(v6fVar.e, false);
        kdbVar.c(l8fVar.n3);
        kdbVar.setOnOptionsClick(v6fVar.E);
        kdbVar.H.setOnClickListener(v6fVar.F);
        kdbVar.I.setOnClickListener(v6fVar.F);
        kdbVar.J.setOnClickListener(v6fVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean E0 = zz6.e0(i).E0(tL_messages_stickerSet.set.id, true);
        boolean p = t9f.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (dc7.A3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = E0 ? 4 : 3;
            } else if (E0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            kdbVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        kdbVar.e(i2);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        kdb kdbVar = new kdb(context, 1);
        if (ch9Var instanceof l8f) {
            kdbVar.setOnReorderButtonTouchListener(new f8((l8f) ch9Var, kdbVar, (byte) 7));
        }
        return kdbVar;
    }
}
