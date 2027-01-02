// default package

import android.media.AudioRecordingConfiguration;
import java.io.InputStream;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class o4g implements p4g, te {
    public static /* bridge */ /* synthetic */ AudioRecordingConfiguration b(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static /* synthetic */ void c(String str) {
        throw new UnsupportedOperationException(str);
    }

    @Override // p4g
    public final InputStream a() {
        return a.b.getResources().openRawResource(R.raw.default_pattern);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        bfVar.dismiss();
    }
}
