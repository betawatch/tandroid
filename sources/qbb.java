// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qbb extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new qbb());
    }

    @Override // c3f
    public final void a(kf9 kf9Var, View view, d3f d3fVar) {
        rbb rbbVar = (rbb) view;
        boolean z = false;
        rbbVar.b(d3fVar != null && d3fVar.e, true);
        if ((kf9Var instanceof t4f) && ((t4f) kf9Var).n3) {
            z = true;
        }
        rbbVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // c3f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        int i = o4fVar.f;
        rbb rbbVar = (rbb) view;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) d3fVar.H;
        boolean z2 = false;
        rbbVar.d(tL_messages_stickerSet, z, false);
        rbbVar.b(d3fVar.e, false);
        rbbVar.c(t4fVar.n3);
        rbbVar.setOnOptionsClick(d3fVar.E);
        rbbVar.H.setOnClickListener(d3fVar.F);
        rbbVar.I.setOnClickListener(d3fVar.F);
        rbbVar.J.setOnClickListener(d3fVar.F);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            return;
        }
        int i2 = 1;
        boolean E0 = sy6.e0(i).E0(tL_messages_stickerSet.set.id, true);
        boolean p = b6f.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                if (xa7.z3(tL_messages_stickerSet.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = E0 ? 4 : 3;
            } else if (E0 && !tL_messages_stickerSet.set.official) {
                i2 = 2;
            }
            rbbVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        rbbVar.e(i2);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        rbb rbbVar = new rbb(context, 1);
        if (kf9Var instanceof t4f) {
            rbbVar.setOnReorderButtonTouchListener(new f8((t4f) kf9Var, rbbVar, (byte) 7));
        }
        return rbbVar;
    }
}
