// default package

import android.net.Uri;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class av implements pjf {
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

    @Override // pjf
    public final Object run() {
        String str = this.b;
        if (!i4h.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        l lVar = this.a;
        fv fvVar = this.d;
        if (fvVar != null) {
            fvVar.c = new he2(lVar, fvVar, (byte) 27);
        } else {
            wx wxVar = lVar.O;
            if (wxVar != null) {
                wxVar.a(true);
            }
        }
        i4h.t(lVar.P, Uri.parse(str), true, true, false, fvVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
