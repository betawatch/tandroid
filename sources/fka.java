// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fka extends k99 {
    public final Context c;
    public TLRPC.ChatFull d;
    public ArrayList e;
    public final /* synthetic */ sla f;

    public fka(sla slaVar, Context context) {
        this.f = slaVar;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override // r99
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

    @Override // r99
    public final int d(int i) {
        TLRPC.ChatFull chatFull = this.d;
        return (chatFull == null || !chatFull.participants.participants.isEmpty()) ? 21 : 20;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        sla slaVar = this.f;
        e eVar = slaVar.y1;
        View view = na9Var.a;
        if (view instanceof mdc) {
            mdc mdcVar = (mdc) view;
            boolean isEmpty = this.e.isEmpty();
            TLRPC.ChatFull chatFull = this.d;
            TLRPC.ChatParticipant chatParticipant = !isEmpty ? chatFull.participants.participants.get(((Integer) this.e.get(i)).intValue()) : chatFull.participants.participants.get(i);
            if (chatParticipant != null) {
                if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                    TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                    String str2 = channelParticipant.rank;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = sc6.M0(2131752389, "ChannelCreator");
                        }
                        z5 = true;
                        z6 = true;
                        z4 = false;
                    } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = sc6.M0(2131752487, "ChannelAdmin");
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
                            str3 = sc6.M0(2131752389, "ChannelCreator");
                        }
                        str = str3;
                        z = true;
                        z2 = true;
                        z3 = false;
                    } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        if (TextUtils.isEmpty(str3)) {
                            str3 = sc6.M0(2131752487, "ChannelAdmin");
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
                mdcVar.a(str, z, z2, cec.D(X1) && fd2.h(eVar.getMessagesController().M0(Long.valueOf(-slaVar.m1))), new rt5(this, X1, str, z, z2, z3, (byte) 2));
                mdcVar.d(X1, null, null, i != this.d.participants.participants.size() - 1);
            }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        sla slaVar = this.f;
        if (i == 20) {
            bi G = sla.G(7, slaVar.m1, slaVar.I1, this.c);
            G.setLayoutParams(new z99(-1, -1));
            return new v89(G);
        }
        mdc mdcVar = new mdc(9, 0, slaVar.I1, this.c, true, false);
        mdcVar.setLayoutParams(new z99(-1, -2));
        return new v89(mdcVar);
    }
}
