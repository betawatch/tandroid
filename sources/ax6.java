// default package

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ax6 extends LinearLayout implements m28 {
    public final vg0 a;
    public final int b;

    public ax6(Context context) {
        super(context);
        this.b = aee.w0;
        setPadding(0, an.M(12.0f), 0, an.M(12.0f));
        setOrientation(1);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        addView(vg0Var, hyg.t(q28.o1, q28.o1, 49, 0, 2, 0, 0));
    }

    public final void a() {
        int i = this.b;
        TLRPC.TL_messages_stickerSet r0 = c57.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = c57.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() < 4) {
            c57.e0(i).f1("tg_placeholders_android", false, tL_messages_stickerSet == null);
        } else {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(mz5.b(document), "104_104", "tgs", aw3.f(document, fqd.U6, 1.0f, null), tL_messages_stickerSet);
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        q28.f(this.b).b(this, q28.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.b).n(this, q28.A0);
    }
}
