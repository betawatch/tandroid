// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jd0 implements Runnable {
    public final /* synthetic */ p82 a;

    public jd0(p82 p82Var) {
        this.a = p82Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        im imVar;
        p82 p82Var = this.a;
        cm.g3(p82Var.H, 1000L);
        TLRPC.TL_emojiList tL_emojiList = p82Var.n;
        if (tL_emojiList == null || tL_emojiList.document_id.isEmpty() || p82Var.x != 1.0f) {
            return;
        }
        if (p82Var.y || ((imVar = p82Var.b.k) != null && imVar.B())) {
            int i = p82Var.w + 1;
            p82Var.w = i;
            p82Var.s++;
            if (i > tL_emojiList.document_id.size() - 1) {
                p82Var.w = 0;
            }
            if (p82Var.s > 6) {
                p82Var.s = 0;
            }
            rm rmVar = new rm(4, p82Var.r, tL_emojiList.document_id.get(p82Var.w).longValue());
            p82Var.a = rmVar;
            p82Var.d.setAnimatedEmojiDrawable(rmVar);
            int[] iArr = id0.i0[p82Var.s];
            int i2 = iArr[0];
            int i3 = iArr[1];
            int i4 = iArr[2];
            int i5 = iArr[3];
            ac5 ac5Var = new ac5();
            p82Var.f = ac5Var;
            ac5Var.d(i2, i3, i4, i5);
            p82Var.x = 0.0f;
            p82Var.b();
            p82Var.invalidate();
        }
    }
}
