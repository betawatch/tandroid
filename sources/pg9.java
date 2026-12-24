// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getPollVotes;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pg9 {
    public final int a;
    public final TLRPC.InputPeer b;
    public final int c;
    public final byte[] d;
    public final j69 e;
    public final cqc f;
    public String g;
    public boolean h;
    public boolean i;
    public final ArrayList j = new ArrayList();

    public pg9(int i, TLRPC.InputPeer inputPeer, int i2, byte[] bArr, j69 j69Var, cqc cqcVar) {
        this.a = i;
        this.b = inputPeer;
        this.c = i2;
        this.d = bArr;
        this.e = j69Var;
        this.f = cqcVar;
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
        ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_messages_getPollVotes, new tc((byte) 0), new kg9(this, b));
    }
}
