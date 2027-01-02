// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s0b extends vf0 implements fq7 {
    public final int K;
    public int L;
    public String M;

    public s0b(Context context, int i) {
        super(context);
        this.M = "tg_placeholders_android";
        this.K = i;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.A0) {
            if (this.M.equals((String) objArr[0])) {
                v();
            }
        }
    }

    @Override // vf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        jq7.f(this.K).b(this, jq7.A0);
    }

    @Override // vf0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.K).n(this, jq7.A0);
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
        dsb dsbVar;
        aeb f;
        int i = this.K;
        jpd r0 = ut6.e0(i).r0(this.M);
        if (r0 == null) {
            r0 = ut6.e0(i).p0(this.M);
        }
        jpd jpdVar = r0;
        if (jpdVar != null) {
            int size = jpdVar.documents.size();
            int i2 = this.L;
            if (size > i2) {
                dsbVar = jpdVar.documents.get(i2);
                f = dsbVar != null ? iuh.f(dsbVar.thumbs, eve.W6, 0.2f, false) : null;
                if (f != null) {
                    f.d = 512;
                    f.e = 512;
                }
                if (dsbVar == null) {
                    n(vo5.b(dsbVar), "130_130", "tgs", f, jpdVar);
                    return;
                } else {
                    this.a.f();
                    ut6.e0(i).f1(this.M, false, jpdVar == null);
                    return;
                }
            }
        }
        dsbVar = null;
        f = dsbVar != null ? iuh.f(dsbVar.thumbs, eve.W6, 0.2f, false) : null;
        if (f != null) {
        }
        if (dsbVar == null) {
        }
    }
}
