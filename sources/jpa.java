// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jpa extends jf9 {
    public final Context c;
    public vub d;
    public ArrayList e;
    public final /* synthetic */ uqa f;

    public jpa(uqa uqaVar, Context context) {
        this.f = uqaVar;
        this.c = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override // of9
    public final int b() {
        vub vubVar = this.d;
        if (vubVar != null && vubVar.participants.participants.isEmpty()) {
            return 1;
        }
        vub vubVar2 = this.d;
        if (vubVar2 != null) {
            return vubVar2.participants.participants.size();
        }
        return 0;
    }

    @Override // of9
    public final int d(int i) {
        vub vubVar = this.d;
        return (vubVar == null || !vubVar.participants.participants.isEmpty()) ? 21 : 20;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        uqa uqaVar = this.f;
        e eVar = uqaVar.k1;
        View view = kg9Var.a;
        if (view instanceof y5f) {
            y5f y5fVar = (y5f) view;
            boolean isEmpty = this.e.isEmpty();
            vub vubVar = this.d;
            TLRPC.ChatParticipant chatParticipant = !isEmpty ? vubVar.participants.participants.get(((Integer) this.e.get(i)).intValue()) : vubVar.participants.participants.get(i);
            if (chatParticipant != null) {
                if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                    TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                    String str2 = channelParticipant.rank;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = ki6.M0(2131752356, "ChannelCreator");
                        }
                        z5 = true;
                        z6 = true;
                        z4 = false;
                    } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = ki6.M0(2131752457, "ChannelAdmin");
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
                            str3 = ki6.M0(2131752356, "ChannelCreator");
                        }
                        str = str3;
                        z = true;
                        z2 = true;
                        z3 = false;
                    } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        if (TextUtils.isEmpty(str3)) {
                            str3 = ki6.M0(2131752457, "ChannelAdmin");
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
                qzc b2 = eVar.getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
                y5fVar.a(str, z, z2, n6f.D(b2) && pe2.h(eVar.getMessagesController().O0(Long.valueOf(-uqaVar.c1))), new sz5(this, b2, str, z, z2, z3, (byte) 2));
                y5fVar.e(b2, null, null, i != this.d.participants.participants.size() - 1);
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        uqa uqaVar = this.f;
        if (i == 20) {
            nj G = uqa.G(7, uqaVar.c1, uqaVar.u1, this.c);
            G.setLayoutParams(new wf9(-1, -1));
            return new ue9(G);
        }
        y5f y5fVar = new y5f(9, 0, uqaVar.u1, this.c, true, false);
        y5fVar.setLayoutParams(new wf9(-1, -2));
        return new ue9(y5fVar);
    }
}
