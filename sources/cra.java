// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cra extends bh9 {
    public final Context c;
    public dxb d;
    public ArrayList e;
    public final /* synthetic */ nsa f;

    public cra(nsa nsaVar, Context context) {
        this.f = nsaVar;
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    @Override // gh9
    public final int b() {
        dxb dxbVar = this.d;
        if (dxbVar != null && dxbVar.participants.participants.isEmpty()) {
            return 1;
        }
        dxb dxbVar2 = this.d;
        if (dxbVar2 != null) {
            return dxbVar2.participants.participants.size();
        }
        return 0;
    }

    @Override // gh9
    public final int d(int i) {
        dxb dxbVar = this.d;
        return (dxbVar == null || !dxbVar.participants.participants.isEmpty()) ? 21 : 20;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        nsa nsaVar = this.f;
        e eVar = nsaVar.k1;
        View view = ci9Var.a;
        if (view instanceof q9f) {
            q9f q9fVar = (q9f) view;
            boolean isEmpty = this.e.isEmpty();
            dxb dxbVar = this.d;
            TLRPC.ChatParticipant chatParticipant = !isEmpty ? dxbVar.participants.participants.get(((Integer) this.e.get(i)).intValue()) : dxbVar.participants.participants.get(i);
            if (chatParticipant != null) {
                if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                    TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                    String str2 = channelParticipant.rank;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = fj6.M0(2131752356, "ChannelCreator");
                        }
                        z5 = true;
                        z6 = true;
                        z4 = false;
                    } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = fj6.M0(2131752457, "ChannelAdmin");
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
                            str3 = fj6.M0(2131752356, "ChannelCreator");
                        }
                        str = str3;
                        z = true;
                        z2 = true;
                        z3 = false;
                    } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        if (TextUtils.isEmpty(str3)) {
                            str3 = fj6.M0(2131752457, "ChannelAdmin");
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
                k2d b2 = eVar.getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
                q9fVar.a(str, z, z2, faf.D(b2) && qe2.h(eVar.getMessagesController().O0(Long.valueOf(-nsaVar.c1))), new tz5(this, b2, str, z, z2, z3, (byte) 2));
                q9fVar.e(b2, null, null, i != this.d.participants.participants.size() - 1);
            }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.f;
        if (i == 20) {
            nj G = nsa.G(7, nsaVar.c1, nsaVar.u1, this.c);
            G.setLayoutParams(new oh9(-1, -1));
            return new mg9(G);
        }
        q9f q9fVar = new q9f(9, 0, nsaVar.u1, this.c, true, false);
        q9fVar.setLayoutParams(new oh9(-1, -2));
        return new mg9(q9fVar);
    }
}
