// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nka extends qb9 {
    public final Context c;
    public lqb d;
    public ArrayList e;
    public final /* synthetic */ tla f;

    public nka(tla tlaVar, Context context) {
        this.f = tlaVar;
        this.c = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    @Override // vb9
    public final int b() {
        lqb lqbVar = this.d;
        if (lqbVar != null && lqbVar.participants.participants.isEmpty()) {
            return 1;
        }
        lqb lqbVar2 = this.d;
        if (lqbVar2 != null) {
            return lqbVar2.participants.participants.size();
        }
        return 0;
    }

    @Override // vb9
    public final int d(int i) {
        lqb lqbVar = this.d;
        return (lqbVar == null || !lqbVar.participants.participants.isEmpty()) ? 21 : 20;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        tla tlaVar = this.f;
        e eVar = tlaVar.k1;
        View view = rc9Var.a;
        if (view instanceof whf) {
            whf whfVar = (whf) view;
            boolean isEmpty = this.e.isEmpty();
            lqb lqbVar = this.d;
            ksb ksbVar = !isEmpty ? lqbVar.participants.participants.get(((Integer) this.e.get(i)).intValue()) : lqbVar.participants.participants.get(i);
            if (ksbVar != null) {
                if (ksbVar instanceof TLRPC.TL_chatChannelParticipant) {
                    TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) ksbVar).channelParticipant;
                    String str2 = channelParticipant.rank;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = rf6.M0(2131752356, "ChannelCreator");
                        }
                        z5 = true;
                        z6 = true;
                        z4 = false;
                    } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = rf6.M0(2131752457, "ChannelAdmin");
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
                    String str3 = ksbVar.rank;
                    if (ksbVar instanceof osb) {
                        if (TextUtils.isEmpty(str3)) {
                            str3 = rf6.M0(2131752356, "ChannelCreator");
                        }
                        str = str3;
                        z = true;
                        z2 = true;
                        z3 = false;
                    } else if (ksbVar instanceof msb) {
                        if (TextUtils.isEmpty(str3)) {
                            str3 = rf6.M0(2131752457, "ChannelAdmin");
                        }
                        z3 = ksbVar.inviter_id == eVar.getUserConfig().e();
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
                s8d b2 = eVar.getMessagesController().b2(Long.valueOf(ksbVar.user_id));
                whfVar.a(str, z, z2, iif.D(b2) && gd2.h(eVar.getMessagesController().O0(Long.valueOf(-tlaVar.c1))), new iw5(this, b2, str, z, z2, z3, (byte) 2));
                whfVar.e(b2, null, null, i != this.d.participants.participants.size() - 1);
            }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        tla tlaVar = this.f;
        if (i == 20) {
            pj G = tla.G(7, tlaVar.c1, tlaVar.u1, this.c);
            G.setLayoutParams(new dc9(-1, -1));
            return new bb9(G);
        }
        whf whfVar = new whf(9, 0, tlaVar.u1, this.c, true, false);
        whfVar.setLayoutParams(new dc9(-1, -2));
        return new bb9(whfVar);
    }
}
