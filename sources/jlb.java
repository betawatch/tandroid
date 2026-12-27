// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jlb extends vg0 implements m28 {
    public final int K;
    public int L;
    public String M;

    public jlb(Context context, int i) {
        super(context);
        this.M = "tg_placeholders_android";
        this.K = i;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.A0) {
            if (this.M.equals((String) objArr[0])) {
                v();
            }
        }
    }

    @Override // vg0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        q28.f(this.K).b(this, q28.A0);
    }

    @Override // vg0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.K).n(this, q28.A0);
    }

    public void setStickerNum(int i) {
        if (this.L != i) {
            this.L = i;
            v();
        }
    }

    public void setStickerPackName(String str) {
        this.M = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v() {
        TLRPC.Document document;
        czb d;
        int i = this.K;
        TLRPC.TL_messages_stickerSet r0 = c57.e0(i).r0(this.M);
        if (r0 == null) {
            r0 = c57.e0(i).p0(this.M);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet != null) {
            int size = tL_messages_stickerSet.documents.size();
            int i2 = this.L;
            if (size > i2) {
                document = tL_messages_stickerSet.documents.get(i2);
                d = document != null ? aw3.d(document.thumbs, fqd.W6, 0.2f, false) : null;
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                if (document == null) {
                    o(mz5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
                    return;
                } else {
                    this.a.f();
                    c57.e0(i).f1(this.M, false, tL_messages_stickerSet == null);
                    return;
                }
            }
        }
        document = null;
        d = document != null ? aw3.d(document.thumbs, fqd.W6, 0.2f, false) : null;
        if (d != null) {
        }
        if (document == null) {
        }
    }
}
