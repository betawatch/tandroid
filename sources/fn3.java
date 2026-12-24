// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class fn3 extends jmc {
    public final int Q;
    public final int R;
    public final boolean S;
    public final en3 T;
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
    public final bn3 i0;
    public boolean j0;
    public final zh3 k0;

    public fn3(bi9 bi9Var, Context context, int i, int i2, boolean z, k0c k0cVar) {
        super(bi9Var, context, i, 0, true, null, k0cVar);
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.i0 = new bn3(this, (byte) 0);
        this.j0 = true;
        this.k0 = new zh3(this, (byte) 2);
        this.w = new ka2(this, (byte) 19);
        this.Q = i;
        this.R = i2;
        this.S = z;
        this.T = new en3(i, new bn3(this, (byte) 1));
        this.Z = bm.H2(bm.R2(wi6.M0(2131754162, null), -1, 0, new qf0(this, k0cVar, context), null), true);
        O(false);
        uz6.e0(i).Q0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.h0);
        bi9 bi9Var = this.d;
        if (isEmpty) {
            if (!this.j0) {
                if (bi9Var != null) {
                    for (int i = 0; i < bi9Var.getChildCount(); i++) {
                        if (!(bi9Var.getChildAt(i) instanceof po4)) {
                        }
                    }
                }
            }
            this.T.a();
            break;
        }
        if (this.e0 && !this.c0 && bi9Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= bi9Var.getChildCount()) {
                    break;
                }
                if (!(bi9Var.getChildAt(i2) instanceof po4)) {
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
        TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = new TLMethod_messages_searchGlobal();
        tLMethod_messages_searchGlobal.broadcasts_only = false;
        int i2 = this.R;
        if (i2 != 0) {
            tLMethod_messages_searchGlobal.flags |= 1;
            tLMethod_messages_searchGlobal.folder_id = i2;
        }
        tLMethod_messages_searchGlobal.q = this.h0;
        tLMethod_messages_searchGlobal.limit = 25;
        tLMethod_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        int i3 = this.Q;
        if (z) {
            ArrayList arrayList = this.W;
            if (!arrayList.isEmpty()) {
                fc7 fc7Var = (fc7) o40.h(1, arrayList);
                tLMethod_messages_searchGlobal.offset_rate = this.f0;
                tLMethod_messages_searchGlobal.offset_id = fc7Var.i1();
                if (fc7Var.k.peer_id == null) {
                    tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                } else {
                    tLMethod_messages_searchGlobal.offset_peer = pk7.u1(i3).o1(fc7Var.k.peer_id);
                }
                bm.h3(new pt1(this, i, tLMethod_messages_searchGlobal, z, (byte) 3), !z ? 800L : 0L);
                if (z) {
                    this.d0 = true;
                    TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                    tLMethod_contacts_search.limit = 30;
                    tLMethod_contacts_search.bots = true;
                    tLMethod_contacts_search.q = this.h0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(tLMethod_contacts_search, new tc((byte) 0), new xg2(this, tLMethod_contacts_search, (byte) 10));
                    return;
                }
                return;
            }
        }
        tLMethod_messages_searchGlobal.offset_rate = 0;
        tLMethod_messages_searchGlobal.offset_id = 0;
        tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        bm.h3(new pt1(this, i, tLMethod_messages_searchGlobal, z, (byte) 3), !z ? 800L : 0L);
        if (z) {
        }
    }
}
