// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ql6 extends LinearLayout implements fq7 {
    public final vf0 a;
    public final int b;

    public ql6(Context context) {
        super(context);
        this.b = yhf.w0;
        setPadding(0, pm.M(12.0f), 0, pm.M(12.0f));
        setOrientation(1);
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        addView(vf0Var, f2i.t(jq7.o1, jq7.o1, 49, 0, 2, 0, 0));
    }

    public final void a() {
        int i = this.b;
        jpd r0 = ut6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = ut6.e0(i).p0("tg_placeholders_android");
        }
        jpd jpdVar = r0;
        if (jpdVar == null || jpdVar.documents.size() < 4) {
            ut6.e0(i).f1("tg_placeholders_android", false, jpdVar == null);
        } else {
            dsb dsbVar = jpdVar.documents.get(3);
            this.a.n(vo5.b(dsbVar), "104_104", "tgs", iuh.e(dsbVar, eve.U6, 1.0f, null), jpdVar);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        jq7.f(this.b).b(this, jq7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.b).n(this, jq7.A0);
    }
}
