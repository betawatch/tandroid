// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ e c;

    public /* synthetic */ pg(byte b, String str, e eVar) {
        this.a = b;
        this.b = str;
        this.c = eVar;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        e eVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
                    intent.putExtra("sms_body", uv2.r(eVar.getCurrentAccount()).s(1));
                    eVar.getParentActivity().startActivityForResult(intent, 500);
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                try {
                    eVar.getParentActivity().startActivityForResult(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str)), 500);
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
        }
    }
}
