// default package

import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class m11 {
    public final int a;
    public final TLRPC.InputGroupCall b;
    public final int c;
    public final boolean d;
    public final Executor e;
    public final am9 f;

    public m11(int i, TLRPC.InputGroupCall inputGroupCall, int i2, boolean z, Executor executor, am9 am9Var) {
        this.a = i;
        this.b = inputGroupCall;
        this.c = i2;
        this.d = z;
        this.e = executor;
        this.f = am9Var;
    }

    public final kh a(u01 u01Var, t01 t01Var) {
        TLRPC.TL_upload_getFile tL_upload_getFile = new TLRPC.TL_upload_getFile();
        TLRPC.TL_inputGroupCallStream tL_inputGroupCallStream = new TLRPC.TL_inputGroupCallStream();
        tL_inputGroupCallStream.call = this.b;
        tL_inputGroupCallStream.time_ms = u01Var.c;
        tL_inputGroupCallStream.scale = 0;
        int i = u01Var.b;
        if (i != 0) {
            tL_inputGroupCallStream.flags |= 1;
            tL_inputGroupCallStream.video_channel = i;
            tL_inputGroupCallStream.video_quality = u01Var.d;
        }
        tL_upload_getFile.location = tL_inputGroupCallStream;
        tL_upload_getFile.offset = 0L;
        tL_upload_getFile.limit = i != 0 ? TLObject.FLAG_19 : 131072;
        return new kh(this, ConnectionsManager.getInstance(this.a).sendRequest(tL_upload_getFile, new l11(this, t01Var, (byte) 0), 2, 2, this.c), (byte) 2);
    }

    public final void b(h01 h01Var) {
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            this.e.execute(new bu(h01Var, ConnectionsManager.getInstance(i).getCurrentTimeMillis(), (byte) 4));
        } else {
            TL_phone.getGroupCallStreamChannels getgroupcallstreamchannels = new TL_phone.getGroupCallStreamChannels();
            getgroupcallstreamchannels.call = this.b;
            ConnectionsManager.getInstance(i).sendRequest(getgroupcallstreamchannels, new o(this, h01Var, (byte) 29), 2, 2, this.c);
        }
    }
}
