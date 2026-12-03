// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mc0 implements Runnable {
    public final /* synthetic */ g72 a;

    public mc0(g72 g72Var) {
        this.a = g72Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ul ulVar;
        g72 g72Var = this.a;
        ol.e3(g72Var.E, 1000L);
        TLRPC.TL_emojiList tL_emojiList = g72Var.n;
        if (tL_emojiList == null || tL_emojiList.document_id.isEmpty() || g72Var.x != 1.0f) {
            return;
        }
        if (g72Var.y || ((ulVar = g72Var.b.k) != null && ulVar.C())) {
            int i = g72Var.w + 1;
            g72Var.w = i;
            g72Var.s++;
            if (i > tL_emojiList.document_id.size() - 1) {
                g72Var.w = 0;
            }
            if (g72Var.s > 6) {
                g72Var.s = 0;
            }
            dm dmVar = new dm(4, g72Var.r, tL_emojiList.document_id.get(g72Var.w).longValue());
            g72Var.a = dmVar;
            g72Var.d.setAnimatedEmojiDrawable(dmVar);
            int[] iArr = lc0.d0[g72Var.s];
            int i2 = iArr[0];
            int i3 = iArr[1];
            int i4 = iArr[2];
            int i5 = iArr[3];
            x45 x45Var = new x45();
            g72Var.f = x45Var;
            x45Var.d(i2, i3, i4, i5);
            g72Var.x = 0.0f;
            g72Var.b();
            g72Var.invalidate();
        }
    }
}
