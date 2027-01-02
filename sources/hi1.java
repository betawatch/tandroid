// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi1 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki1 b;

    public /* synthetic */ hi1(ki1 ki1Var, byte b) {
        this.a = b;
        this.b = ki1Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        ki1 ki1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof zxe) {
                    view.setBackgroundColor(eve.u0(eve.c5, ki1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof zxe) {
                    zxe zxeVar = (zxe) view;
                    zxeVar.setFallbackWallpaper(zxeVar.K.a.b ? null : ki1Var.w);
                    break;
                }
                break;
        }
    }
}
