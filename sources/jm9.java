// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getPollVotes;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jm9 {
    public final int a;
    public final TLRPC.InputPeer b;
    public final int c;
    public final byte[] d;
    public final s69 e;
    public final cxc f;
    public String g;
    public boolean h;
    public boolean i;
    public final ArrayList j = new ArrayList();

    public jm9(int i, TLRPC.InputPeer inputPeer, int i2, byte[] bArr, s69 s69Var, cxc cxcVar) {
        this.a = i;
        this.b = inputPeer;
        this.c = i2;
        this.d = bArr;
        this.e = s69Var;
        this.f = cxcVar;
    }

    public final void a() {
        if (this.h || this.i) {
            return;
        }
        byte b = 1;
        this.i = true;
        TLMethod_messages_getPollVotes tLMethod_messages_getPollVotes = new TLMethod_messages_getPollVotes();
        String str = this.g;
        tLMethod_messages_getPollVotes.limit = str != null ? 10 : 15;
        tLMethod_messages_getPollVotes.peer = this.b;
        tLMethod_messages_getPollVotes.id = this.c;
        tLMethod_messages_getPollVotes.option = this.d;
        tLMethod_messages_getPollVotes.offset = str;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_messages_getPollVotes, new oc((byte) 0), new em9(this, b));
    }
}
