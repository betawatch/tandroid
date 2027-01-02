// default package

import android.os.SystemClock;
import android.util.Pair;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class mz3 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mz3(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // xjf
    public final void a(Object obj) {
        int i;
        long j;
        byte b = this.a;
        long j2 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ResultCallback resultCallback = (ResultCallback) obj2;
                b4g b4gVar = (b4g) obj;
                if (resultCallback != null) {
                    resultCallback.onComplete(new Pair(Long.valueOf(j2), b4gVar));
                    break;
                }
                break;
            case 1:
                l0b l0bVar = (l0b) obj2;
                umd umdVar = (umd) obj;
                if (umdVar != null) {
                    jq7.f(yhf.w0).d(new ft9((Object) l0bVar, (Object) umdVar, this.b, (byte) 5));
                    break;
                }
                break;
            case 2:
                e7b e7bVar = (e7b) obj2;
                mhd mhdVar = (mhd) obj;
                bf bfVar = e7bVar.K;
                if (bfVar != null) {
                    bfVar.b(350L);
                    e7bVar.K = null;
                }
                if (mhdVar != null && !mhdVar.participants.isEmpty()) {
                    ynb ynbVar = new ynb();
                    while (i < mhdVar.participants.size()) {
                        TLRPC.ChannelParticipant channelParticipant = mhdVar.participants.get(i);
                        rnb rnbVar = new rnb();
                        ylc ylcVar = channelParticipant.peer;
                        if (ylcVar != null) {
                            j = pth.n(ylcVar);
                            i = j < 0 ? i + 1 : 0;
                        } else {
                            j = channelParticipant.user_id;
                        }
                        rnbVar.user_id = j;
                        ynbVar.participants.add(rnbVar);
                    }
                    e7bVar.e(j2, ynbVar);
                    break;
                }
                break;
            default:
                pm.i3(new nsf((twf) obj2, (String) obj, (byte) 6), Math.max(0L, (j2 + 1200) - SystemClock.uptimeMillis()));
                break;
        }
    }
}
