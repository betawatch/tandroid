// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class tl3 extends ncc {
    public final int Q;
    public final int R;
    public final boolean S;
    public final sl3 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public boolean X;
    public boolean Y;
    public final SpannableStringBuilder Z;
    public int a0;
    public int b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public int f0;
    public int g0;
    public String h0;
    public final ol3 i0;
    public boolean j0;
    public final gl3 k0;

    public tl3(u99 u99Var, Context context, int i, int i2, boolean z, wqb wqbVar) {
        super(u99Var, context, i, 0, true, null, wqbVar);
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.i0 = new ol3(this, (byte) 0);
        this.j0 = true;
        this.k0 = new gl3(this, (byte) 1);
        this.w = new q92(this, (byte) 19);
        this.Q = i;
        this.R = i2;
        this.S = z;
        this.T = new sl3(i, new ol3(this, (byte) 1));
        this.Z = hm.D2(hm.N2(nd6.M0(2131754138, null), -1, 0, new hf0(this, wqbVar, context), null), true);
        O(false);
        iu6.d0(i).P0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.h0);
        u99 u99Var = this.d;
        if (isEmpty) {
            if (!this.j0) {
                if (u99Var != null) {
                    for (int i = 0; i < u99Var.getChildCount(); i++) {
                        if (!(u99Var.getChildAt(i) instanceof xl4)) {
                        }
                    }
                }
            }
            this.T.a();
            break;
        }
        if (this.e0 && !this.c0 && u99Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= u99Var.getChildCount()) {
                    break;
                }
                if (!(u99Var.getChildAt(i2) instanceof xl4)) {
                    i2++;
                } else if (this.e0 && !this.c0 && !TextUtils.isEmpty(this.h0)) {
                    X(true);
                }
            }
        }
        this.j0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(boolean z) {
        this.c0 = true;
        int i = this.g0 + 1;
        this.g0 = i;
        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = new TLRPC.TL_messages_searchGlobal();
        tL_messages_searchGlobal.broadcasts_only = false;
        int i2 = this.R;
        if (i2 != 0) {
            tL_messages_searchGlobal.flags |= 1;
            tL_messages_searchGlobal.folder_id = i2;
        }
        tL_messages_searchGlobal.q = this.h0;
        tL_messages_searchGlobal.limit = 25;
        tL_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        int i3 = this.Q;
        if (z) {
            ArrayList arrayList = this.W;
            if (!arrayList.isEmpty()) {
                s67 s67Var = (s67) b10.g(1, arrayList);
                tL_messages_searchGlobal.offset_rate = this.f0;
                tL_messages_searchGlobal.offset_id = s67Var.e1();
                if (s67Var.k.peer_id == null) {
                    tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                } else {
                    tL_messages_searchGlobal.offset_peer = ye7.t1(i3).n1(s67Var.k.peer_id);
                }
                hm.d3(new pt1(this, i, tL_messages_searchGlobal, z, (byte) 2), !z ? 800L : 0L);
                if (z) {
                    this.d0 = true;
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.limit = 30;
                    tL_contacts_search.bots = true;
                    tL_contacts_search.q = this.h0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(tL_contacts_search, new lc((byte) 0), new wf2(this, tL_contacts_search, (byte) 13));
                    return;
                }
                return;
            }
        }
        tL_messages_searchGlobal.offset_rate = 0;
        tL_messages_searchGlobal.offset_id = 0;
        tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        hm.d3(new pt1(this, i, tL_messages_searchGlobal, z, (byte) 2), !z ? 800L : 0L);
        if (z) {
        }
    }
}
