// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getPollVotes;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jn9 {
    public final int a;
    public final TLRPC.InputPeer b;
    public final int c;
    public final byte[] d;
    public final h99 e;
    public final kyc f;
    public String g;
    public boolean h;
    public boolean i;
    public final ArrayList j = new ArrayList();

    public jn9(int i, TLRPC.InputPeer inputPeer, int i2, byte[] bArr, h99 h99Var, kyc kycVar) {
        this.a = i;
        this.b = inputPeer;
        this.c = i2;
        this.d = bArr;
        this.e = h99Var;
        this.f = kycVar;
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
        ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_messages_getPollVotes, new oc((byte) 0), new en9(this, b));
    }
}
