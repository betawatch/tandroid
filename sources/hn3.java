// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class hn3 extends jmc {
    public final int Q;
    public final int R;
    public final ArrayList S;
    public final ArrayList T;
    public final ArrayList U;
    public final ArrayList V;
    public boolean W;
    public boolean X;
    public final ArrayList Y;
    public boolean Z;
    public boolean a0;
    public boolean b0;
    public int c0;
    public int d0;
    public String e0;
    public final uf3 f0;

    public hn3(bi9 bi9Var, Activity activity, int i, int i2) {
        super(bi9Var, activity, i, 0, false, null, null);
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.Y = new ArrayList();
        d8a d8aVar = (d8a) this;
        this.f0 = new uf3(d8aVar, (byte) 12);
        this.w = new ka2(d8aVar, (byte) 20);
        this.Q = i;
        this.R = i2;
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
        this.Z = true;
        int i = this.d0 + 1;
        this.d0 = i;
        TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = new TLMethod_messages_searchGlobal();
        tLMethod_messages_searchGlobal.broadcasts_only = true;
        int i2 = this.R;
        if (i2 != 0) {
            tLMethod_messages_searchGlobal.flags |= 1;
            tLMethod_messages_searchGlobal.folder_id = i2;
        }
        tLMethod_messages_searchGlobal.q = this.e0;
        tLMethod_messages_searchGlobal.limit = 25;
        tLMethod_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        int i3 = this.Q;
        if (z) {
            ArrayList arrayList = this.S;
            if (!arrayList.isEmpty()) {
                fc7 fc7Var = (fc7) o40.h(1, arrayList);
                tLMethod_messages_searchGlobal.offset_rate = this.c0;
                tLMethod_messages_searchGlobal.offset_id = fc7Var.i1();
                if (fc7Var.k.peer_id == null) {
                    tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                } else {
                    tLMethod_messages_searchGlobal.offset_peer = pk7.u1(i3).o1(fc7Var.k.peer_id);
                }
                bm.h3(new pt1(this, i, tLMethod_messages_searchGlobal, z, (byte) 4), !z ? 800L : 0L);
                if (z) {
                    this.a0 = true;
                    TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                    tLMethod_contacts_search.limit = 20;
                    tLMethod_contacts_search.broadcasts = true;
                    tLMethod_contacts_search.q = this.e0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(tLMethod_contacts_search, new tc((byte) 0), new xg2(this, tLMethod_contacts_search, (byte) 11));
                    return;
                }
                return;
            }
        }
        tLMethod_messages_searchGlobal.offset_rate = 0;
        tLMethod_messages_searchGlobal.offset_id = 0;
        tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        bm.h3(new pt1(this, i, tLMethod_messages_searchGlobal, z, (byte) 4), !z ? 800L : 0L);
        if (z) {
        }
    }

    public final void X() {
        ArrayList arrayList = new ArrayList();
        int i = this.Q;
        ArrayList arrayList2 = pk7.u1(i).y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-((TLRPC.Dialog) obj).id));
            if (M0 != null && bf2.V(M0) && bf2.t0(M0) && !bf2.r0(M0)) {
                arrayList.add(M0);
                if (arrayList.size() >= 100) {
                    break;
                }
            }
        }
        ArrayList arrayList3 = this.Y;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
    }
}
