// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hta extends ai9 {
    public final Context c;
    public qma e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ kua w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public hta(kua kuaVar, Context context, int i) {
        this.w = kuaVar;
        this.c = context;
        this.r = i;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final fc7 E(int i) {
        return i < this.d.size() ? (fc7) this.d.get(i) : (fc7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.h1;
        if (qi3.B(j)) {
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
        TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
        tLMethod_messages_search.limit = 50;
        tLMethod_messages_search.offset_id = i;
        byte b = this.r;
        if (b == 1) {
            tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterDocument();
        } else if (b == 3) {
            tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterUrl();
        } else if (b == 4) {
            tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterMusic();
        }
        tLMethod_messages_search.q = str;
        tLMethod_messages_search.peer = eVar.getMessagesController().l1(j);
        if (j2 != 0) {
            long e = eVar.getUserConfig().e();
            int i2 = tLMethod_messages_search.flags;
            if (j == e) {
                tLMethod_messages_search.flags = i2 | 4;
                tLMethod_messages_search.saved_peer_id = eVar.getMessagesController().l1(j2);
            } else {
                tLMethod_messages_search.flags = i2 | 2;
                tLMethod_messages_search.top_msg_id = (int) j2;
            }
        }
        if (tLMethod_messages_search.peer == null) {
            return;
        }
        int i3 = this.n + 1;
        this.n = i3;
        this.s++;
        this.h = eVar.getConnectionsManager().sendRequest(tLMethod_messages_search, new fh7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        qma qmaVar = this.e;
        if (qmaVar != null) {
            bm.r(qmaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        kua kuaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                kuaVar.h1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            gta[] gtaVarArr = kuaVar.V;
            if (i >= gtaVarArr.length) {
                qma qmaVar2 = new qma((Object) this, (Object) str, (byte) 6);
                this.e = qmaVar2;
                bm.h3(qmaVar2, 300L);
                return;
            } else {
                gta gtaVar = gtaVarArr[i];
                if (gtaVar.y == this.r) {
                    gtaVar.r.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // gi9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // gi9
    public final int d(int i) {
        return 24;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        View view = cj9Var.a;
        kua kuaVar = this.w;
        long j = kuaVar.Z0;
        SparseArray[] sparseArrayArr = kuaVar.P0;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof jqa) {
                jqa jqaVar = (jqa) view;
                fc7 E = E(i);
                jqaVar.c(E, i != b() - 1);
                if (kuaVar.o1) {
                    jqaVar.b(sparseArrayArr[(fc7.E0(E.k) > j ? 1 : (fc7.E0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.i1()) >= 0, !kuaVar.R0);
                    return;
                } else {
                    jqaVar.b(false, !kuaVar.R0);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof fqa)) {
                fqa fqaVar = (fqa) view;
                fc7 E2 = E(i);
                fqaVar.f(E2, i != b() - 1);
                if (kuaVar.o1) {
                    fqaVar.e(sparseArrayArr[(fc7.E0(E2.k) > j ? 1 : (fc7.E0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.i1()) >= 0, !kuaVar.R0);
                    return;
                } else {
                    fqaVar.e(false, !kuaVar.R0);
                    return;
                }
            }
            return;
        }
        if (view instanceof mqa) {
            mqa mqaVar = (mqa) view;
            fc7 E3 = E(i);
            mqaVar.E = i != b() - 1;
            mqaVar.e();
            mqaVar.c0 = E3;
            mqaVar.requestLayout();
            if (kuaVar.o1) {
                mqaVar.f(sparseArrayArr[(fc7.E0(E3.k) > j ? 1 : (fc7.E0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.i1()) >= 0, !kuaVar.R0);
            } else {
                mqaVar.f(false, !kuaVar.R0);
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout pk4Var;
        kua kuaVar = this.w;
        k0c k0cVar = kuaVar.r1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            pk4Var = new jqa(0, k0cVar, context);
        } else if (b == 4) {
            pk4Var = new pk4(this, context, k0cVar, b2);
        } else {
            mqa mqaVar = new mqa(0, k0cVar, context);
            mqaVar.setDelegate(kuaVar.G1);
            pk4Var = mqaVar;
        }
        pk4Var.setLayoutParams(new oi9(-1, -2));
        return new lh9(pk4Var);
    }
}
