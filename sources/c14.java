// default package

import android.os.SystemClock;
import android.util.Pair;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class c14 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c14(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // yjf
    public final void a(Object obj) {
        int i;
        long j;
        byte b = this.a;
        long j2 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ResultCallback resultCallback = (ResultCallback) obj2;
                e4g e4gVar = (e4g) obj;
                if (resultCallback != null) {
                    resultCallback.onComplete(new Pair(Long.valueOf(j2), e4gVar));
                    break;
                }
                break;
            case 1:
                l5b l5bVar = (l5b) obj2;
                pmd pmdVar = (pmd) obj;
                if (pmdVar != null) {
                    ws7.f(zhf.w0).d(new nx9((Object) l5bVar, (Object) pmdVar, this.b, (byte) 5));
                    break;
                }
                break;
            case 2:
                ncb ncbVar = (ncb) obj2;
                ihd ihdVar = (ihd) obj;
                bf bfVar = ncbVar.K;
                if (bfVar != null) {
                    bfVar.b(350L);
                    ncbVar.K = null;
                }
                if (ihdVar != null && !ihdVar.participants.isEmpty()) {
                    ssb ssbVar = new ssb();
                    while (i < ihdVar.participants.size()) {
                        TLRPC.ChannelParticipant channelParticipant = ihdVar.participants.get(i);
                        lsb lsbVar = new lsb();
                        bnc bncVar = channelParticipant.peer;
                        if (bncVar != null) {
                            j = nth.n(bncVar);
                            i = j < 0 ? i + 1 : 0;
                        } else {
                            j = channelParticipant.user_id;
                        }
                        lsbVar.user_id = j;
                        ssbVar.participants.add(lsbVar);
                    }
                    ncbVar.e(j2, ssbVar);
                    break;
                }
                break;
            default:
                pm.i3(new psf((vwf) obj2, (String) obj, (byte) 6), Math.max(0L, (j2 + 1200) - SystemClock.uptimeMillis()));
                break;
        }
    }
}
