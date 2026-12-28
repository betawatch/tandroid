// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class abb extends cg0 implements uv7 {
    public final int K;
    public int L;
    public String M;

    public abb(Context context, int i) {
        super(context);
        this.M = "tg_placeholders_android";
        this.K = i;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.A0) {
            if (this.M.equals((String) objArr[0])) {
                v();
            }
        }
    }

    @Override // cg0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        yv7.f(this.K).b(this, yv7.A0);
    }

    @Override // cg0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.K).n(this, yv7.A0);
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
        lob d;
        int i = this.K;
        TLRPC.TL_messages_stickerSet r0 = sy6.e0(i).r0(this.M);
        if (r0 == null) {
            r0 = sy6.e0(i).p0(this.M);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet != null) {
            int size = tL_messages_stickerSet.documents.size();
            int i2 = this.L;
            if (size > i2) {
                document = tL_messages_stickerSet.documents.get(i2);
                d = document != null ? at3.d(document.thumbs, aje.W6, 0.2f, false) : null;
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                if (document == null) {
                    o(yt5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
                    return;
                } else {
                    this.a.f();
                    sy6.e0(i).f1(this.M, false, tL_messages_stickerSet == null);
                    return;
                }
            }
        }
        document = null;
        d = document != null ? at3.d(document.thumbs, aje.W6, 0.2f, false) : null;
        if (d != null) {
        }
        if (document == null) {
        }
    }
}
