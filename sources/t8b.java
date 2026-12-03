// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t8b extends af0 implements zr7 {
    public final int H;
    public int I;
    public String J;

    public t8b(Context context, int i) {
        super(context);
        this.J = "tg_placeholders_android";
        this.H = i;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.y0) {
            if (this.J.equals((String) objArr[0])) {
                v();
            }
        }
    }

    @Override // af0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        ds7.f(this.H).b(this, ds7.y0);
    }

    @Override // af0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.H).n(this, ds7.y0);
    }

    public void setStickerNum(int i) {
        if (this.I != i) {
            this.I = i;
            v();
        }
    }

    public void setStickerPackName(String str) {
        this.J = str;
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
        bmb d;
        int i = this.H;
        TLRPC.TL_messages_stickerSet q0 = gw6.d0(i).q0(this.J);
        if (q0 == null) {
            q0 = gw6.d0(i).o0(this.J);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null) {
            int size = tL_messages_stickerSet.documents.size();
            int i2 = this.I;
            if (size > i2) {
                document = tL_messages_stickerSet.documents.get(i2);
                d = document != null ? mr3.d(document.thumbs, wtb.c7, 0.2f, false) : null;
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                if (document == null) {
                    o(cr5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
                    return;
                } else {
                    this.a.f();
                    gw6.d0(i).e1(this.J, false, tL_messages_stickerSet == null);
                    return;
                }
            }
        }
        document = null;
        d = document != null ? mr3.d(document.thumbs, wtb.c7, 0.2f, false) : null;
        if (d != null) {
        }
        if (document == null) {
        }
    }
}
