// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class skb extends xf0 implements r18 {
    public final int K;
    public int L;
    public String M;

    public skb(Context context, int i) {
        super(context);
        this.M = "tg_placeholders_android";
        this.K = i;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.A0) {
            if (this.M.equals((String) objArr[0])) {
                v();
            }
        }
    }

    @Override // xf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        v18.f(this.K).b(this, v18.A0);
    }

    @Override // xf0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.K).n(this, v18.A0);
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
        oyb d;
        int i = this.K;
        TLRPC.TL_messages_stickerSet q0 = l47.d0(i).q0(this.M);
        if (q0 == null) {
            q0 = l47.d0(i).o0(this.M);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null) {
            int size = tL_messages_stickerSet.documents.size();
            int i2 = this.L;
            if (size > i2) {
                document = tL_messages_stickerSet.documents.get(i2);
                d = document != null ? av3.d(document.thumbs, j6c.W6, 0.2f, false) : null;
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                if (document == null) {
                    o(qy5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
                    return;
                } else {
                    this.a.f();
                    l47.d0(i).e1(this.M, false, tL_messages_stickerSet == null);
                    return;
                }
            }
        }
        document = null;
        d = document != null ? av3.d(document.thumbs, j6c.W6, 0.2f, false) : null;
        if (d != null) {
        }
        if (document == null) {
        }
    }
}
