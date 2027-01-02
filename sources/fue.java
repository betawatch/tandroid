// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fue extends OrientationHelper {
    public final /* synthetic */ hue a;

    public fue(hue hueVar) {
        this.a = hueVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        hue hueVar = this.a;
        if (hueVar.x) {
            return;
        }
        hueVar.f();
    }
}
