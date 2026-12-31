// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class iyf implements te, wjf, xjf {
    public final /* synthetic */ wzf a;

    public /* synthetic */ iyf(wzf wzfVar) {
        this.a = wzfVar;
    }

    @Override // xjf
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(affVar, view));
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.i0((aff) obj, (View) obj2);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        wzf wzfVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            wzfVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
