// default package

import android.media.AudioRecordingConfiguration;
import java.io.InputStream;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class bid implements cid, we {
    public static /* bridge */ /* synthetic */ AudioRecordingConfiguration b(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static /* synthetic */ void c(String str) {
        throw new UnsupportedOperationException(str);
    }

    @Override // cid
    public final InputStream a() {
        return a.b.getResources().openRawResource(R.raw.default_pattern);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        efVar.dismiss();
    }
}
