// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pmb extends yg0 implements f38 {
    public final int K;
    public int L;
    public String M;

    public pmb(Context context, int i) {
        super(context);
        this.M = "tg_placeholders_android";
        this.K = i;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.A0) {
            if (this.M.equals((String) objArr[0])) {
                v();
            }
        }
    }

    @Override // yg0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        j38.f(this.K).b(this, j38.A0);
    }

    @Override // yg0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.K).n(this, j38.A0);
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
        q0c d;
        int i = this.K;
        TLRPC.TL_messages_stickerSet r0 = x57.e0(i).r0(this.M);
        if (r0 == null) {
            r0 = x57.e0(i).p0(this.M);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet != null) {
            int size = tL_messages_stickerSet.documents.size();
            int i2 = this.L;
            if (size > i2) {
                document = tL_messages_stickerSet.documents.get(i2);
                d = document != null ? hw3.d(document.thumbs, l8c.W6, 0.2f, false) : null;
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                if (document == null) {
                    o(xz5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
                    return;
                } else {
                    this.a.f();
                    x57.e0(i).f1(this.M, false, tL_messages_stickerSet == null);
                    return;
                }
            }
        }
        document = null;
        d = document != null ? hw3.d(document.thumbs, l8c.W6, 0.2f, false) : null;
        if (d != null) {
        }
        if (document == null) {
        }
    }
}
