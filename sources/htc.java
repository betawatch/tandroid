// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class htc implements fd, lgc, mgc {
    public final /* synthetic */ zuc a;

    public /* synthetic */ htc(zuc zucVar) {
        this.a = zucVar;
    }

    @Override // mgc
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.b0(accVar, view));
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.a0((acc) obj, (View) obj2);
    }

    @Override // fd
    public final void u(id idVar, int i) {
        zuc zucVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            zucVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
