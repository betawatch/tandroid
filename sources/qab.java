// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qab extends gf0 implements ut7 {
    public final int H;
    public int I;
    public String J;

    public qab(Context context, int i) {
        super(context);
        this.J = "tg_placeholders_android";
        this.H = i;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.A0) {
            if (this.J.equals((String) objArr[0])) {
                v();
            }
        }
    }

    @Override // gf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        yt7.f(this.H).b(this, yt7.A0);
    }

    @Override // gf0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.H).n(this, yt7.A0);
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
        xnb d;
        int i = this.H;
        TLRPC.TL_messages_stickerSet q0 = yw6.d0(i).q0(this.J);
        if (q0 == null) {
            q0 = yw6.d0(i).o0(this.J);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null) {
            int size = tL_messages_stickerSet.documents.size();
            int i2 = this.I;
            if (size > i2) {
                document = tL_messages_stickerSet.documents.get(i2);
                d = document != null ? sr3.d(document.thumbs, svb.c7, 0.2f, false) : null;
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                if (document == null) {
                    o(sr5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
                    return;
                } else {
                    this.a.f();
                    yw6.d0(i).e1(this.J, false, tL_messages_stickerSet == null);
                    return;
                }
            }
        }
        document = null;
        d = document != null ? sr3.d(document.thumbs, svb.c7, 0.2f, false) : null;
        if (d != null) {
        }
        if (document == null) {
        }
    }
}
