// default package

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pq6 extends LinearLayout implements ov7 {
    public final mf0 a;
    public final int b;

    public pq6(Context context) {
        super(context);
        this.b = glc.t0;
        setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
        setOrientation(1);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        addView(mf0Var, j3f.t(sv7.o1, sv7.o1, 49, 0, 2, 0, 0));
    }

    public final void a() {
        int i = this.b;
        TLRPC.TL_messages_stickerSet q0 = qy6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = qy6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() < 4) {
            qy6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
        } else {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(tt5.b(document), "104_104", "tgs", ls3.f(document, eyb.U6, 1.0f, null), tL_messages_stickerSet);
        }
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        sv7.f(this.b).b(this, sv7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.b).n(this, sv7.A0);
    }
}
