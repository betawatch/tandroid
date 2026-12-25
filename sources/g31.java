// default package

import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamChannels;
import org.telegram.tlgen.TLMethod_upload_getFile;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class g31 {
    public final int a;
    public final TLRPC.InputGroupCall b;
    public final int c;
    public final boolean d;
    public final Executor e;
    public final zj9 f;

    public g31(int i, TLRPC.InputGroupCall inputGroupCall, int i2, boolean z, Executor executor, zj9 zj9Var) {
        this.a = i;
        this.b = inputGroupCall;
        this.c = i2;
        this.d = z;
        this.e = executor;
        this.f = zj9Var;
    }

    public final ri a(n21 n21Var, m21 m21Var) {
        TLMethod_upload_getFile tLMethod_upload_getFile = new TLMethod_upload_getFile();
        TLRPC.TL_inputGroupCallStream tL_inputGroupCallStream = new TLRPC.TL_inputGroupCallStream();
        tL_inputGroupCallStream.call = this.b;
        tL_inputGroupCallStream.time_ms = n21Var.c;
        tL_inputGroupCallStream.scale = 0;
        int i = n21Var.b;
        if (i != 0) {
            tL_inputGroupCallStream.flags |= 1;
            tL_inputGroupCallStream.video_channel = i;
            tL_inputGroupCallStream.video_quality = n21Var.d;
        }
        tLMethod_upload_getFile.location = tL_inputGroupCallStream;
        tLMethod_upload_getFile.offset = 0L;
        tLMethod_upload_getFile.limit = i != 0 ? TLObject.FLAG_19 : 131072;
        return new ri(this, ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_upload_getFile, new e31(this, m21Var, (byte) 0), 2, 2, this.c), (byte) 2);
    }

    public final void b(a21 a21Var) {
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            this.e.execute(new jv(a21Var, ConnectionsManager.getInstance(i).getCurrentTimeMillis(), (byte) 4));
        } else {
            TLMethod_phone_getGroupCallStreamChannels tLMethod_phone_getGroupCallStreamChannels = new TLMethod_phone_getGroupCallStreamChannels();
            tLMethod_phone_getGroupCallStreamChannels.call = this.b;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_phone_getGroupCallStreamChannels, new n(this, a21Var, (byte) 29), 2, 2, this.c);
        }
    }
}
