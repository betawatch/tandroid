// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class he0 implements Runnable {
    public final /* synthetic */ e92 a;

    public he0(e92 e92Var) {
        this.a = e92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gn gnVar;
        e92 e92Var = this.a;
        an.i3(e92Var.H, 1000L);
        TLRPC.TL_emojiList tL_emojiList = e92Var.n;
        if (tL_emojiList == null || tL_emojiList.document_id.isEmpty() || e92Var.x != 1.0f) {
            return;
        }
        if (e92Var.y || ((gnVar = e92Var.b.k) != null && gnVar.B())) {
            int i = e92Var.w + 1;
            e92Var.w = i;
            e92Var.s++;
            if (i > tL_emojiList.document_id.size() - 1) {
                e92Var.w = 0;
            }
            if (e92Var.s > 6) {
                e92Var.s = 0;
            }
            pn pnVar = new pn(4, e92Var.r, tL_emojiList.document_id.get(e92Var.w).longValue());
            e92Var.a = pnVar;
            e92Var.d.setAnimatedEmojiDrawable(pnVar);
            int[] iArr = ge0.i0[e92Var.s];
            int i2 = iArr[0];
            int i3 = iArr[1];
            int i4 = iArr[2];
            int i5 = iArr[3];
            cd5 cd5Var = new cd5();
            e92Var.f = cd5Var;
            cd5Var.d(i2, i3, i4, i5);
            e92Var.x = 0.0f;
            e92Var.b();
            e92Var.invalidate();
        }
    }
}
