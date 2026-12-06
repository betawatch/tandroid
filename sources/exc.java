// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class exc implements td, kkc, lkc {
    public final /* synthetic */ wyc a;

    public /* synthetic */ exc(wyc wycVar) {
        this.a = wycVar;
    }

    @Override // lkc
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(yfcVar, view));
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((yfc) obj, (View) obj2);
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        wyc wycVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            wycVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
