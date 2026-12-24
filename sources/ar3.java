// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class ar3 extends suc {
    public final int T;
    public final int U;
    public final ArrayList V;
    public final ArrayList W;
    public final ArrayList X;
    public final ArrayList Y;
    public boolean Z;
    public boolean a0;
    public final ArrayList b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public int f0;
    public int g0;
    public String h0;
    public final kg3 i0;

    public ar3(uo9 uo9Var, Activity activity, int i, int i2) {
        super(uo9Var, activity, i, 0, false, null, null);
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.b0 = new ArrayList();
        nfa nfaVar = (nfa) this;
        this.i0 = new kg3(nfaVar, (byte) 15);
        this.w = new pc2(nfaVar, (byte) 20);
        this.T = i;
        this.U = i2;
        O(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(boolean z) {
        this.c0 = true;
        int i = this.g0 + 1;
        this.g0 = i;
        TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = new TLMethod_messages_searchGlobal();
        tLMethod_messages_searchGlobal.broadcasts_only = true;
        int i2 = this.U;
        if (i2 != 0) {
            tLMethod_messages_searchGlobal.flags |= 1;
            tLMethod_messages_searchGlobal.folder_id = i2;
        }
        tLMethod_messages_searchGlobal.q = this.h0;
        tLMethod_messages_searchGlobal.limit = 25;
        tLMethod_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        int i3 = this.T;
        if (z) {
            ArrayList arrayList = this.V;
            if (!arrayList.isEmpty()) {
                fi7 fi7Var = (fi7) y50.g(1, arrayList);
                tLMethod_messages_searchGlobal.offset_rate = this.f0;
                tLMethod_messages_searchGlobal.offset_id = fi7Var.i1();
                if (fi7Var.k.peer_id == null) {
                    tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                } else {
                    tLMethod_messages_searchGlobal.offset_peer = pq7.v1(i3).p1(fi7Var.k.peer_id);
                }
                cn.h3(new mv1(this, i, tLMethod_messages_searchGlobal, z, (byte) 4), !z ? 800L : 0L);
                if (z) {
                    this.d0 = true;
                    TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                    tLMethod_contacts_search.limit = 20;
                    tLMethod_contacts_search.broadcasts = true;
                    tLMethod_contacts_search.q = this.h0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(tLMethod_contacts_search, new oc((byte) 0), new ej2(this, tLMethod_contacts_search, (byte) 13));
                    return;
                }
                return;
            }
        }
        tLMethod_messages_searchGlobal.offset_rate = 0;
        tLMethod_messages_searchGlobal.offset_id = 0;
        tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        cn.h3(new mv1(this, i, tLMethod_messages_searchGlobal, z, (byte) 4), !z ? 800L : 0L);
        if (z) {
        }
    }

    public final void X() {
        ArrayList arrayList = new ArrayList();
        int i = this.T;
        ArrayList arrayList2 = pq7.v1(i).y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-((TLRPC.Dialog) obj).id));
            if (N0 != null && hh2.V(N0) && hh2.t0(N0) && !hh2.r0(N0)) {
                arrayList.add(N0);
                if (arrayList.size() >= 100) {
                    break;
                }
            }
        }
        ArrayList arrayList3 = this.b0;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
    }
}
