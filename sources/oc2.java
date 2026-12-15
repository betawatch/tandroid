// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class oc2 extends zf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public nc2 f;
    public final /* synthetic */ pc2 h;

    public oc2(pc2 pc2Var, Context context) {
        this.h = pc2Var;
        this.c = context;
    }

    @Override // fg9
    public final void A(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof cq6) {
            ((cq6) view).a();
        }
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f != 1;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        pc2 pc2Var = this.h;
        if (pc2Var.O) {
            this.d = arrayList;
            this.e = arrayList2;
            if (pc2Var.b.getAdapter() == pc2Var.e) {
                pc2Var.d.c();
            }
            super.f();
        }
    }

    public final void F(String str) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        if (TextUtils.isEmpty(str)) {
            this.d.clear();
            this.e.clear();
            super.f();
        } else {
            qr3 qr3Var = Utilities.g;
            nc2 nc2Var = new nc2(this, str, (byte) 0);
            this.f = nc2Var;
            qr3Var.c(nc2Var, 300L);
        }
    }

    @Override // fg9
    public final int b() {
        return this.d.size();
    }

    @Override // fg9
    public final int d(int i) {
        return 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = bf2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        cq6 cq6Var = (cq6) bh9Var.a;
        cq6Var.setTag(Integer.valueOf(i));
        cq6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        cq6 cq6Var = new cq6(this.c, 6, 2, false, null);
        xyb.h(vxb.X5, null, cq6Var);
        return new kf9(cq6Var);
    }
}
