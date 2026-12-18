// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class tp3 extends ksc {
    public final int T;
    public final int U;
    public final boolean V;
    public final sp3 W;
    public final ArrayList X;
    public final ArrayList Y;
    public final ArrayList Z;
    public boolean a0;
    public boolean b0;
    public final SpannableStringBuilder c0;
    public int d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public int i0;
    public int j0;
    public String k0;
    public final op3 l0;
    public boolean m0;
    public final gp3 n0;

    public tp3(bn9 bn9Var, Context context, int i, int i2, boolean z, f6c f6cVar) {
        super(bn9Var, context, i, 0, true, null, f6cVar);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.l0 = new op3(this, (byte) 0);
        this.m0 = true;
        this.n0 = new gp3(this, (byte) 1);
        this.w = new ob2(this, (byte) 19);
        this.T = i;
        this.U = i2;
        this.V = z;
        this.W = new sp3(i, new op3(this, (byte) 1));
        this.c0 = cm.G2(cm.Q2(on6.M0(2131754162, null), -1, 0, new bg0(this, f6cVar, context), null), true);
        O(false);
        l47.d0(i).P0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.k0);
        bn9 bn9Var = this.d;
        if (isEmpty) {
            if (!this.m0) {
                if (bn9Var != null) {
                    for (int i = 0; i < bn9Var.getChildCount(); i++) {
                        if (!(bn9Var.getChildAt(i) instanceof js4)) {
                        }
                    }
                }
            }
            this.W.a();
            break;
        }
        if (this.h0 && !this.f0 && bn9Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= bn9Var.getChildCount()) {
                    break;
                }
                if (!(bn9Var.getChildAt(i2) instanceof js4)) {
                    i2++;
                } else if (this.h0 && !this.f0 && !TextUtils.isEmpty(this.k0)) {
                    X(true);
                }
            }
        }
        this.m0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(boolean z) {
        this.f0 = true;
        int i = this.j0 + 1;
        this.j0 = i;
        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = new TLRPC.TL_messages_searchGlobal();
        tL_messages_searchGlobal.broadcasts_only = false;
        int i2 = this.U;
        if (i2 != 0) {
            tL_messages_searchGlobal.flags |= 1;
            tL_messages_searchGlobal.folder_id = i2;
        }
        tL_messages_searchGlobal.q = this.k0;
        tL_messages_searchGlobal.limit = 25;
        tL_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        int i3 = this.T;
        if (z) {
            ArrayList arrayList = this.Z;
            if (!arrayList.isEmpty()) {
                ug7 ug7Var = (ug7) y40.g(1, arrayList);
                tL_messages_searchGlobal.offset_rate = this.i0;
                tL_messages_searchGlobal.offset_id = ug7Var.f1();
                if (ug7Var.k.peer_id == null) {
                    tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                } else {
                    tL_messages_searchGlobal.offset_peer = ep7.s1(i3).m1(ug7Var.k.peer_id);
                }
                cm.g3(new ou1(this, i, tL_messages_searchGlobal, z, (byte) 3), !z ? 800L : 0L);
                if (z) {
                    this.g0 = true;
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.limit = 30;
                    tL_contacts_search.bots = true;
                    tL_contacts_search.q = this.k0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(tL_contacts_search, new tc((byte) 0), new ai2(this, tL_contacts_search, (byte) 10));
                    return;
                }
                return;
            }
        }
        tL_messages_searchGlobal.offset_rate = 0;
        tL_messages_searchGlobal.offset_id = 0;
        tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        cm.g3(new ou1(this, i, tL_messages_searchGlobal, z, (byte) 3), !z ? 800L : 0L);
        if (z) {
        }
    }
}
