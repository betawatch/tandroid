// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class poa extends sd9 {
    public final Context c;
    public TLRPC.ChatFull d;
    public ArrayList e;
    public final /* synthetic */ bqa f;

    public poa(bqa bqaVar, Context context) {
        this.f = bqaVar;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override // yd9
    public final int b() {
        TLRPC.ChatFull chatFull = this.d;
        if (chatFull != null && chatFull.participants.participants.isEmpty()) {
            return 1;
        }
        TLRPC.ChatFull chatFull2 = this.d;
        if (chatFull2 != null) {
            return chatFull2.participants.participants.size();
        }
        return 0;
    }

    @Override // yd9
    public final int d(int i) {
        TLRPC.ChatFull chatFull = this.d;
        return (chatFull == null || !chatFull.participants.participants.isEmpty()) ? 21 : 20;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        bqa bqaVar = this.f;
        e eVar = bqaVar.y1;
        View view = ue9Var.a;
        if (view instanceof kic) {
            kic kicVar = (kic) view;
            boolean isEmpty = this.e.isEmpty();
            TLRPC.ChatFull chatFull = this.d;
            TLRPC.ChatParticipant chatParticipant = !isEmpty ? chatFull.participants.participants.get(((Integer) this.e.get(i)).intValue()) : chatFull.participants.participants.get(i);
            if (chatParticipant != null) {
                if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                    TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                    String str2 = channelParticipant.rank;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = ag6.M0(2131752389, "ChannelCreator");
                        }
                        z5 = true;
                        z6 = true;
                        z4 = false;
                    } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = ag6.M0(2131752487, "ChannelAdmin");
                        }
                        z4 = channelParticipant.promoted_by == eVar.getUserConfig().e();
                        z5 = true;
                        z6 = false;
                    } else {
                        z4 = false;
                        z5 = false;
                        z6 = false;
                    }
                    boolean z7 = z6;
                    z3 = z4;
                    z = z5;
                    z2 = z7;
                    str = str2;
                } else {
                    String str3 = chatParticipant.rank;
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                        if (TextUtils.isEmpty(str3)) {
                            str3 = ag6.M0(2131752389, "ChannelCreator");
                        }
                        str = str3;
                        z = true;
                        z2 = true;
                        z3 = false;
                    } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        if (TextUtils.isEmpty(str3)) {
                            str3 = ag6.M0(2131752487, "ChannelAdmin");
                        }
                        z3 = chatParticipant.inviter_id == eVar.getUserConfig().e();
                        str = str3;
                        z = true;
                        z2 = false;
                    } else {
                        str = str3;
                        z = false;
                        z2 = false;
                        z3 = false;
                    }
                }
                TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                kicVar.a(str, z, z2, bjc.D(X1) && ne2.h(eVar.getMessagesController().M0(Long.valueOf(-bqaVar.m1))), new vw5(this, X1, str, z, z2, z3, (byte) 2));
                kicVar.d(X1, null, null, i != this.d.participants.participants.size() - 1);
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        bqa bqaVar = this.f;
        if (i == 20) {
            ki H = bqa.H(7, bqaVar.m1, bqaVar.I1, this.c);
            H.setLayoutParams(new ge9(-1, -1));
            return new dd9(H);
        }
        kic kicVar = new kic(9, 0, bqaVar.I1, this.c, true, false);
        kicVar.setLayoutParams(new ge9(-1, -2));
        return new dd9(kicVar);
    }
}
