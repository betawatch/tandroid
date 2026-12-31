// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class gkb {
    public static void a(ksb ksbVar, long j, String str) {
        TLRPC.ChannelParticipant channelParticipant;
        if (ksbVar.user_id == j) {
            ksbVar.rank = TextUtils.isEmpty(str) ? null : str;
            if (!(ksbVar instanceof TLRPC.TL_chatChannelParticipant) || (channelParticipant = ((TLRPC.TL_chatChannelParticipant) ksbVar).channelParticipant) == null) {
                return;
            }
            channelParticipant.rank = str;
        }
    }
}
