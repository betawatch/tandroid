// default package

import android.os.SystemClock;
import android.util.Pair;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v24 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v24(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // d8f
    public final void a(Object obj) {
        int i;
        long j;
        byte b = this.a;
        long j2 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ResultCallback resultCallback = (ResultCallback) obj2;
                qsf qsfVar = (qsf) obj;
                if (resultCallback != null) {
                    resultCallback.onComplete(new Pair(Long.valueOf(j2), qsfVar));
                    break;
                }
                break;
            case 1:
                tab tabVar = (tab) obj2;
                obd obdVar = (obd) obj;
                if (obdVar != null) {
                    yv7.f(b6f.w0).d(new eoa((Object) tabVar, (Object) obdVar, this.b, (byte) 4));
                    break;
                }
                break;
            case 2:
                xhb xhbVar = (xhb) obj2;
                m6d m6dVar = (m6d) obj;
                ze zeVar = xhbVar.K;
                if (zeVar != null) {
                    zeVar.b(350L);
                    xhbVar.K = null;
                }
                if (m6dVar != null && !m6dVar.participants.isEmpty()) {
                    mwb mwbVar = new mwb();
                    while (i < m6dVar.participants.size()) {
                        TLRPC.ChannelParticipant channelParticipant = m6dVar.participants.get(i);
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        cic cicVar = channelParticipant.peer;
                        if (cicVar != null) {
                            j = fj3.n(cicVar);
                            i = j < 0 ? i + 1 : 0;
                        } else {
                            j = channelParticipant.user_id;
                        }
                        tL_chatParticipant.user_id = j;
                        mwbVar.participants.add(tL_chatParticipant);
                    }
                    xhbVar.e(j2, mwbVar);
                    break;
                }
                break;
            default:
                nm.i3(new g7f(obj2, (String) obj, (byte) 29), Math.max(0L, (j2 + 1200) - SystemClock.uptimeMillis()));
                break;
        }
    }
}
