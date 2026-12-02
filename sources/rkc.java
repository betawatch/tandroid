// default package

import android.media.AudioRecordingConfiguration;
import java.io.InputStream;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rkc implements md, z1d {
    public final /* synthetic */ byte a;

    public /* synthetic */ rkc(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioRecordingConfiguration b(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static /* synthetic */ void c() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void d(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static /* synthetic */ void e(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static /* synthetic */ void f(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void g(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    @Override // z1d
    public final InputStream a() {
        return a.b.getResources().openRawResource(R.raw.default_pattern);
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 4:
                pdVar.dismiss();
                break;
            default:
                pdVar.dismiss();
                break;
        }
    }
}
