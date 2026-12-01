// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bna extends tb9 {
    public final Context c;
    public vba e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ foa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public bna(foa foaVar, Context context, int i) {
        this.w = foaVar;
        this.c = context;
        this.r = i;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final z77 E(int i) {
        return i < this.d.size() ? (z77) this.d.get(i) : (z77) this.f.get(i - this.d.size());
    }

    public final void F(final int i, long j, long j2, final String str) {
        e eVar = this.w.y1;
        if (bh3.B(j)) {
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
        final int i3 = this.n + 1;
        this.n = i3;
        this.s++;
        this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new RequestDelegate() { // from class: ana
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                ArrayList arrayList = new ArrayList();
                bna bnaVar = bna.this;
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i4 = 0; i4 < messages_messages.messages.size(); i4++) {
                        TLRPC.Message message = messages_messages.messages.get(i4);
                        int i5 = i;
                        if (i5 == 0 || message.id <= i5) {
                            arrayList.add(new z77(bnaVar.w.y1.getCurrentAccount(), message, false, true));
                        }
                    }
                }
                gl.d3(new dka(bnaVar, i3, arrayList, str, (byte) 3));
            }
        }, 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        vba vbaVar = this.e;
        if (vbaVar != null) {
            gl.r(vbaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        foa foaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                foaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            zma[] zmaVarArr = foaVar.n0;
            if (i >= zmaVarArr.length) {
                vba vbaVar2 = new vba((Object) this, (Object) str, (byte) 12);
                this.e = vbaVar2;
                gl.e3(vbaVar2, 300L);
                return;
            } else {
                zma zmaVar = zmaVarArr[i];
                if (zmaVar.F == this.r) {
                    zmaVar.w.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // cc9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // cc9
    public final int d(int i) {
        return 24;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        View view = zc9Var.a;
        foa foaVar = this.w;
        long j = foaVar.m1;
        SparseArray[] sparseArrayArr = foaVar.c1;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof yja) {
                yja yjaVar = (yja) view;
                z77 E = E(i);
                yjaVar.c(E, i != b() - 1);
                if (foaVar.F1) {
                    yjaVar.b(sparseArrayArr[(z77.B0(E.k) > j ? 1 : (z77.B0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.e1()) >= 0, !foaVar.e1);
                    return;
                } else {
                    yjaVar.b(false, !foaVar.e1);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof uja)) {
                uja ujaVar = (uja) view;
                z77 E2 = E(i);
                ujaVar.f(E2, i != b() - 1);
                if (foaVar.F1) {
                    ujaVar.e(sparseArrayArr[(z77.B0(E2.k) > j ? 1 : (z77.B0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.e1()) >= 0, !foaVar.e1);
                    return;
                } else {
                    ujaVar.e(false, !foaVar.e1);
                    return;
                }
            }
            return;
        }
        if (view instanceof bka) {
            bka bkaVar = (bka) view;
            z77 E3 = E(i);
            bkaVar.E = i != b() - 1;
            bkaVar.e();
            bkaVar.c0 = E3;
            bkaVar.requestLayout();
            if (foaVar.F1) {
                bkaVar.f(sparseArrayArr[(z77.B0(E3.k) > j ? 1 : (z77.B0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.e1()) >= 0, !foaVar.e1);
            } else {
                bkaVar.f(false, !foaVar.e1);
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        FrameLayout ti4Var;
        foa foaVar = this.w;
        atb atbVar = foaVar.I1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            ti4Var = new yja(0, atbVar, context);
        } else if (b == 4) {
            ti4Var = new ti4(this, context, atbVar, b2);
        } else {
            bka bkaVar = new bka(0, atbVar, context);
            bkaVar.setDelegate(foaVar.W1);
            ti4Var = bkaVar;
        }
        ti4Var.setLayoutParams(new lc9(-1, -2));
        return new eb9(ti4Var);
    }
}
