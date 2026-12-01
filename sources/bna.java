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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bna extends sb9 {
    public final Context c;
    public bca e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ eoa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public bna(eoa eoaVar, Context context, int i) {
        this.w = eoaVar;
        this.c = context;
        this.r = i;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final a87 E(int i) {
        return i < this.d.size() ? (a87) this.d.get(i) : (a87) this.f.get(i - this.d.size());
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
                            arrayList.add(new a87(bnaVar.w.y1.getCurrentAccount(), message, false, true));
                        }
                    }
                }
                gl.d3(new qka((byte) 2, i3, str, bnaVar, arrayList));
            }
        }, 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        bca bcaVar = this.e;
        if (bcaVar != null) {
            gl.r(bcaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        eoa eoaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                eoaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            zma[] zmaVarArr = eoaVar.n0;
            if (i >= zmaVarArr.length) {
                bca bcaVar2 = new bca((Object) this, (Object) str, (byte) 11);
                this.e = bcaVar2;
                gl.e3(bcaVar2, 300L);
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

    @Override // bc9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // bc9
    public final int d(int i) {
        return 24;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        View view = yc9Var.a;
        eoa eoaVar = this.w;
        long j = eoaVar.m1;
        SparseArray[] sparseArrayArr = eoaVar.c1;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof xja) {
                xja xjaVar = (xja) view;
                a87 E = E(i);
                xjaVar.c(E, i != b() - 1);
                if (eoaVar.F1) {
                    xjaVar.b(sparseArrayArr[(a87.B0(E.k) > j ? 1 : (a87.B0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.e1()) >= 0, !eoaVar.e1);
                    return;
                } else {
                    xjaVar.b(false, !eoaVar.e1);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof tja)) {
                tja tjaVar = (tja) view;
                a87 E2 = E(i);
                tjaVar.f(E2, i != b() - 1);
                if (eoaVar.F1) {
                    tjaVar.e(sparseArrayArr[(a87.B0(E2.k) > j ? 1 : (a87.B0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.e1()) >= 0, !eoaVar.e1);
                    return;
                } else {
                    tjaVar.e(false, !eoaVar.e1);
                    return;
                }
            }
            return;
        }
        if (view instanceof aka) {
            aka akaVar = (aka) view;
            a87 E3 = E(i);
            akaVar.E = i != b() - 1;
            akaVar.e();
            akaVar.c0 = E3;
            akaVar.requestLayout();
            if (eoaVar.F1) {
                akaVar.f(sparseArrayArr[(a87.B0(E3.k) > j ? 1 : (a87.B0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.e1()) >= 0, !eoaVar.e1);
            } else {
                akaVar.f(false, !eoaVar.e1);
            }
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        FrameLayout ui4Var;
        eoa eoaVar = this.w;
        ysb ysbVar = eoaVar.I1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            ui4Var = new xja(0, ysbVar, context);
        } else if (b == 4) {
            ui4Var = new ui4(this, context, ysbVar, b2);
        } else {
            aka akaVar = new aka(0, ysbVar, context);
            akaVar.setDelegate(eoaVar.W1);
            ui4Var = akaVar;
        }
        ui4Var.setLayoutParams(new kc9(-1, -2));
        return new db9(ui4Var);
    }
}
