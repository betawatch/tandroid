// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fka implements a38 {
    public final int a;
    public final TLRPC.Chat b;
    public TLRPC.ChannelParticipantsFilter c;
    public boolean f;
    public boolean h;
    public boolean r;
    public boolean s;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public int n = -1;

    public fka(int i, long j, TLRPC.ChannelParticipantsFilter channelParticipantsFilter) {
        this.a = i;
        this.b = kq7.w1(i).O0(Long.valueOf(j));
        TLRPC.ChatFull P0 = kq7.w1(i).P0(j);
        this.c = channelParticipantsFilter;
        if (P0 == null) {
            if (!this.s) {
                this.s = true;
                e38.f(i).b(this, e38.V);
            }
            kq7.w1(i).j3(0, j, false);
        }
    }

    public final void a() {
        if (this.s) {
            this.s = false;
            int i = this.a;
            e38.f(i).n(this, e38.V);
            if (this.n >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.n, true);
                this.n = -1;
            }
            this.f = false;
        }
    }

    public final void b() {
        if (this.f || this.h) {
            return;
        }
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = this.c;
        if ((channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) && TextUtils.isEmpty(channelParticipantsFilter.q)) {
            return;
        }
        this.f = true;
        TLRPC.Chat chat = this.b;
        if (yg2.T(chat)) {
            wyc wycVar = new wyc();
            wycVar.channel = kq7.k1(chat);
            wycVar.filter = this.c;
            wycVar.limit = 30;
            byte b = 0;
            wycVar.offset = this.r ? 0 : this.d.size();
            ConnectionsManager.getInstance(this.a).sendRequestTyped(wycVar, new oc(b), new hz8(this, (byte) 19));
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.V) {
            long j = ((TLRPC.ChatFull) objArr[0]).id;
            TLRPC.Chat chat = this.b;
            if (j == chat.id && !yg2.T(chat) && this.f) {
                this.f = false;
                b();
            }
        }
    }
}
