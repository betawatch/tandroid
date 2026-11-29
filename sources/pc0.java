// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pc0 implements Runnable {
    public final /* synthetic */ w62 a;

    public pc0(w62 w62Var) {
        this.a = w62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nm nmVar;
        w62 w62Var = this.a;
        hm.d3(w62Var.E, 1000L);
        TLRPC.TL_emojiList tL_emojiList = w62Var.n;
        if (tL_emojiList == null || tL_emojiList.document_id.isEmpty() || w62Var.x != 1.0f) {
            return;
        }
        if (w62Var.y || ((nmVar = w62Var.b.k) != null && nmVar.C())) {
            int i = w62Var.w + 1;
            w62Var.w = i;
            w62Var.s++;
            if (i > tL_emojiList.document_id.size() - 1) {
                w62Var.w = 0;
            }
            if (w62Var.s > 6) {
                w62Var.s = 0;
            }
            wm wmVar = new wm(4, w62Var.r, tL_emojiList.document_id.get(w62Var.w).longValue());
            w62Var.a = wmVar;
            w62Var.d.setAnimatedEmojiDrawable(wmVar);
            int[] iArr = oc0.d0[w62Var.s];
            int i2 = iArr[0];
            int i3 = iArr[1];
            int i4 = iArr[2];
            int i5 = iArr[3];
            g35 g35Var = new g35();
            w62Var.f = g35Var;
            g35Var.d(i2, i3, i4, i5);
            w62Var.x = 0.0f;
            w62Var.b();
            w62Var.invalidate();
        }
    }
}
