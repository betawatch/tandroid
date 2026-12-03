// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bc2 extends kc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ac2 f;
    public final /* synthetic */ cc2 h;

    public bc2(cc2 cc2Var, Context context) {
        this.h = cc2Var;
        this.c = context;
    }

    @Override // rc9
    public final void A(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof kn6) {
            ((kn6) view).a();
        }
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f != 1;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        cc2 cc2Var = this.h;
        if (cc2Var.O) {
            this.d = arrayList;
            this.e = arrayList2;
            if (cc2Var.b.getAdapter() == cc2Var.e) {
                cc2Var.d.c();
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
            uq3 uq3Var = Utilities.g;
            ac2 ac2Var = new ac2(this, str, (byte) 0);
            this.f = ac2Var;
            uq3Var.d(ac2Var, 300L);
        }
    }

    @Override // rc9
    public final int b() {
        return this.d.size();
    }

    @Override // rc9
    public final int d(int i) {
        return 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = ne2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        kn6 kn6Var = (kn6) od9Var.a;
        kn6Var.setTag(Integer.valueOf(i));
        kn6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        kn6 kn6Var = new kn6(this.c, 6, 2, false, null);
        uub.h(wtb.d6, null, kn6Var);
        return new vb9(kn6Var);
    }
}
