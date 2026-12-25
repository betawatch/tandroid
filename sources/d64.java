// default package

import android.os.SystemClock;
import android.util.Pair;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class d64 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d64(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cxc
    public final void a(Object obj) {
        int i;
        long j;
        byte b = this.a;
        Object[] objArr = 0;
        long j2 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ResultCallback resultCallback = (ResultCallback) obj2;
                ohd ohdVar = (ohd) obj;
                if (resultCallback != null) {
                    resultCallback.onComplete(new Pair(Long.valueOf(j2), ohdVar));
                    break;
                }
                break;
            case 1:
                jlb jlbVar = (jlb) obj2;
                TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups = (TLRPC.TL_messages_emojiGroups) obj;
                if (tL_messages_emojiGroups != null) {
                    v28.f(yuc.w0).d(new wxa((Object) jlbVar, (Object) tL_messages_emojiGroups, this.b, (byte) 4));
                    break;
                }
                break;
            case 2:
                ssb ssbVar = (ssb) obj2;
                TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) obj;
                ef efVar = ssbVar.K;
                if (efVar != null) {
                    efVar.b(350L);
                    ssbVar.K = null;
                }
                if (tL_channels_channelParticipants != null && !tL_channels_channelParticipants.participants.isEmpty()) {
                    TLRPC.TL_chatParticipants tL_chatParticipants = new TLRPC.TL_chatParticipants();
                    while (i < tL_channels_channelParticipants.participants.size()) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        TLRPC.Peer peer = channelParticipant.peer;
                        if (peer != null) {
                            j = im3.n(peer);
                            i = j < 0 ? i + 1 : 0;
                        } else {
                            j = channelParticipant.user_id;
                        }
                        tL_chatParticipant.user_id = j;
                        tL_chatParticipants.participants.add(tL_chatParticipant);
                    }
                    ssbVar.e(j2, tL_chatParticipants);
                    break;
                }
                break;
            default:
                cn.h3(new l9d((u9d) obj2, (String) obj, objArr == true ? 1 : 0), Math.max(0L, (j2 + 1200) - SystemClock.uptimeMillis()));
                break;
        }
    }
}
