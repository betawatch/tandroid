// default package

import android.net.Uri;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class av implements qjf {
    public final /* synthetic */ l a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ fv d;

    public /* synthetic */ av(l lVar, String str, boolean[] zArr, fv fvVar) {
        this.a = lVar;
        this.b = str;
        this.c = zArr;
        this.d = fvVar;
    }

    @Override // qjf
    public final Object run() {
        String str = this.b;
        if (!j4h.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        l lVar = this.a;
        fv fvVar = this.d;
        if (fvVar != null) {
            fvVar.c = new cf2(lVar, fvVar, (byte) 27);
        } else {
            wx wxVar = lVar.O;
            if (wxVar != null) {
                wxVar.a(true);
            }
        }
        j4h.t(lVar.P, Uri.parse(str), true, true, false, fvVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
