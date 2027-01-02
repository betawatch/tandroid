// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class fyf implements te, vjf, wjf {
    public final /* synthetic */ szf a;

    public /* synthetic */ fyf(szf szfVar) {
        this.a = szfVar;
    }

    @Override // wjf
    public final Boolean f(zef zefVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.i0(zefVar, view));
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.h0((zef) obj, (View) obj2);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        szf szfVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            szfVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
