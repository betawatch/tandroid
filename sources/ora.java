// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ora extends fg9 {
    public final Context c;
    public dra e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ tsa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public ora(tsa tsaVar, Context context, int i) {
        this.w = tsaVar;
        this.c = context;
        this.r = i;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final db7 E(int i) {
        return i < this.d.size() ? (db7) this.d.get(i) : (db7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.y1;
        if (si3.B(j)) {
            return;
        }
        if (this.h != 0) {
            eVar.getConnectionsManager().cancelRequest(this.h, true);
            this.h = 0;
            this.s--;
        }
        if (str == null || str.length() == 0) {
            this.f.clear();
            this.n = 0;
            f();
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = 50;
        tL_messages_search.offset_id = i;
        byte b = this.r;
        if (b == 1) {
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterDocument();
        } else if (b == 3) {
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterUrl();
        } else if (b == 4) {
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterMusic();
        }
        tL_messages_search.q = str;
        tL_messages_search.peer = eVar.getMessagesController().j1(j);
        if (j2 != 0) {
            long e = eVar.getUserConfig().e();
            int i2 = tL_messages_search.flags;
            if (j == e) {
                tL_messages_search.flags = i2 | 4;
                tL_messages_search.saved_peer_id = eVar.getMessagesController().j1(j2);
            } else {
                tL_messages_search.flags = i2 | 2;
                tL_messages_search.top_msg_id = (int) j2;
            }
        }
        if (tL_messages_search.peer == null) {
            return;
        }
        int i3 = this.n + 1;
        this.n = i3;
        this.s++;
        this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new bg7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        dra draVar = this.e;
        if (draVar != null) {
            bm.r(draVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        tsa tsaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                tsaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            nra[] nraVarArr = tsaVar.n0;
            if (i >= nraVarArr.length) {
                dra draVar2 = new dra(this, str, (byte) 1);
                this.e = draVar2;
                bm.g3(draVar2, 300L);
                return;
            } else {
                nra nraVar = nraVarArr[i];
                if (nraVar.F == this.r) {
                    nraVar.w.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // lg9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // lg9
    public final int d(int i) {
        return 24;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        View view = hh9Var.a;
        tsa tsaVar = this.w;
        long j = tsaVar.m1;
        SparseArray[] sparseArrayArr = tsaVar.c1;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof loa) {
                loa loaVar = (loa) view;
                db7 E = E(i);
                loaVar.c(E, i != b() - 1);
                if (tsaVar.F1) {
                    loaVar.b(sparseArrayArr[(db7.B0(E.k) > j ? 1 : (db7.B0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.f1()) >= 0, !tsaVar.e1);
                    return;
                } else {
                    loaVar.b(false, !tsaVar.e1);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof hoa)) {
                hoa hoaVar = (hoa) view;
                db7 E2 = E(i);
                hoaVar.f(E2, i != b() - 1);
                if (tsaVar.F1) {
                    hoaVar.e(sparseArrayArr[(db7.B0(E2.k) > j ? 1 : (db7.B0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.f1()) >= 0, !tsaVar.e1);
                    return;
                } else {
                    hoaVar.e(false, !tsaVar.e1);
                    return;
                }
            }
            return;
        }
        if (view instanceof ooa) {
            ooa ooaVar = (ooa) view;
            db7 E3 = E(i);
            ooaVar.E = i != b() - 1;
            ooaVar.e();
            ooaVar.c0 = E3;
            ooaVar.requestLayout();
            if (tsaVar.F1) {
                ooaVar.f(sparseArrayArr[(db7.B0(E3.k) > j ? 1 : (db7.B0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.f1()) >= 0, !tsaVar.e1);
            } else {
                ooaVar.f(false, !tsaVar.e1);
            }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        FrameLayout tk4Var;
        tsa tsaVar = this.w;
        cyb cybVar = tsaVar.I1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            tk4Var = new loa(0, cybVar, context);
        } else if (b == 4) {
            tk4Var = new tk4(this, context, cybVar, b2);
        } else {
            ooa ooaVar = new ooa(0, cybVar, context);
            ooaVar.setDelegate(tsaVar.Y1);
            tk4Var = ooaVar;
        }
        tk4Var.setLayoutParams(new tg9(-1, -2));
        return new qf9(tk4Var);
    }
}
