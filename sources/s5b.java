// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s5b extends wf0 implements ss7 {
    public final int K;
    public int L;
    public String M;

    public s5b(Context context, int i) {
        super(context);
        this.M = "tg_placeholders_android";
        this.K = i;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.A0) {
            if (this.M.equals((String) objArr[0])) {
                v();
            }
        }
    }

    @Override // wf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        ws7.f(this.K).b(this, ws7.A0);
    }

    @Override // wf0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.K).n(this, ws7.A0);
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
        ijb d;
        int i = this.K;
        dpd r0 = cw6.e0(i).r0(this.M);
        if (r0 == null) {
            r0 = cw6.e0(i).p0(this.M);
        }
        dpd dpdVar = r0;
        if (dpdVar != null) {
            int size = dpdVar.documents.size();
            int i2 = this.L;
            if (size > i2) {
                document = dpdVar.documents.get(i2);
                d = document != null ? lr3.d(document.thumbs, ave.W6, 0.2f, false) : null;
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                if (document == null) {
                    o(tq5.c(document), "130_130", "tgs", d, dpdVar);
                    return;
                } else {
                    this.a.f();
                    cw6.e0(i).f1(this.M, false, dpdVar == null);
                    return;
                }
            }
        }
        document = null;
        d = document != null ? lr3.d(document.thumbs, ave.W6, 0.2f, false) : null;
        if (d != null) {
        }
        if (document == null) {
        }
    }
}
