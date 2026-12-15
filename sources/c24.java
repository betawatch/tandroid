// default package

import android.os.SystemClock;
import android.util.Pair;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c24 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c24(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xmc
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
                x5d x5dVar = (x5d) obj;
                if (resultCallback != null) {
                    resultCallback.onComplete(new Pair(Long.valueOf(j2), x5dVar));
                    break;
                }
                break;
            case 1:
                qcb qcbVar = (qcb) obj2;
                TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups = (TLRPC.TL_messages_emojiGroups) obj;
                if (tL_messages_emojiGroups != null) {
                    rv7.f(dlc.t0).d(new hw6((Object) qcbVar, (Object) tL_messages_emojiGroups, this.b, (byte) 29));
                    break;
                }
                break;
            case 2:
                sjb sjbVar = (sjb) obj2;
                TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) obj;
                de deVar = sjbVar.H;
                if (deVar != null) {
                    deVar.b(350L);
                    sjbVar.H = null;
                }
                if (tL_channels_channelParticipants != null && !tL_channels_channelParticipants.participants.isEmpty()) {
                    TLRPC.TL_chatParticipants tL_chatParticipants = new TLRPC.TL_chatParticipants();
                    while (i < tL_channels_channelParticipants.participants.size()) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        TLRPC.Peer peer = channelParticipant.peer;
                        if (peer != null) {
                            j = si3.n(peer);
                            i = j < 0 ? i + 1 : 0;
                        } else {
                            j = channelParticipant.user_id;
                        }
                        tL_chatParticipant.user_id = j;
                        tL_chatParticipants.participants.add(tL_chatParticipant);
                    }
                    sjbVar.e(j2, tL_chatParticipants);
                    break;
                }
                break;
            default:
                bm.g3(new xxc((fyc) obj2, (String) obj, objArr == true ? 1 : 0), Math.max(0L, (j2 + 1200) - SystemClock.uptimeMillis()));
                break;
        }
    }
}
