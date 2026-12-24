// default package

import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamChannels;
import org.telegram.tlgen.TLMethod_upload_getFile;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class o11 {
    public final int a;
    public final TLRPC.InputGroupCall b;
    public final int c;
    public final boolean d;
    public final Executor e;
    public final gh9 f;

    public o11(int i, TLRPC.InputGroupCall inputGroupCall, int i2, boolean z, Executor executor, gh9 gh9Var) {
        this.a = i;
        this.b = inputGroupCall;
        this.c = i2;
        this.d = z;
        this.e = executor;
        this.f = gh9Var;
    }

    public final qh a(w01 w01Var, v01 v01Var) {
        TLMethod_upload_getFile tLMethod_upload_getFile = new TLMethod_upload_getFile();
        TLRPC.TL_inputGroupCallStream tL_inputGroupCallStream = new TLRPC.TL_inputGroupCallStream();
        tL_inputGroupCallStream.call = this.b;
        tL_inputGroupCallStream.time_ms = w01Var.c;
        tL_inputGroupCallStream.scale = 0;
        int i = w01Var.b;
        if (i != 0) {
            tL_inputGroupCallStream.flags |= 1;
            tL_inputGroupCallStream.video_channel = i;
            tL_inputGroupCallStream.video_quality = w01Var.d;
        }
        tLMethod_upload_getFile.location = tL_inputGroupCallStream;
        tLMethod_upload_getFile.offset = 0L;
        tLMethod_upload_getFile.limit = i != 0 ? TLObject.FLAG_19 : 131072;
        return new qh(this, ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_upload_getFile, new n11(this, v01Var, (byte) 0), 2, 2, this.c), (byte) 2);
    }

    public final void b(j01 j01Var) {
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            this.e.execute(new hu(j01Var, ConnectionsManager.getInstance(i).getCurrentTimeMillis(), (byte) 4));
        } else {
            TLMethod_phone_getGroupCallStreamChannels tLMethod_phone_getGroupCallStreamChannels = new TLMethod_phone_getGroupCallStreamChannels();
            tLMethod_phone_getGroupCallStreamChannels.call = this.b;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_phone_getGroupCallStreamChannels, new o(this, j01Var, (byte) 29), 2, 2, this.c);
        }
    }
}
