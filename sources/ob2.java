// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ob2 extends tb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public nb2 f;
    public final /* synthetic */ pb2 h;

    public ob2(pb2 pb2Var, Context context) {
        this.h = pb2Var;
        this.c = context;
    }

    @Override // cc9
    public final void A(zc9 zc9Var) {
        View view = zc9Var.a;
        if (view instanceof rm6) {
            ((rm6) view).a();
        }
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f != 1;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        pb2 pb2Var = this.h;
        if (pb2Var.O) {
            this.d = arrayList;
            this.e = arrayList2;
            if (pb2Var.b.getAdapter() == pb2Var.e) {
                pb2Var.d.c();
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
            zp3 zp3Var = Utilities.g;
            nb2 nb2Var = new nb2(this, str, (byte) 0);
            this.f = nb2Var;
            zp3Var.d(nb2Var, 300L);
        }
    }

    @Override // cc9
    public final int b() {
        return this.d.size();
    }

    @Override // cc9
    public final int d(int i) {
        return 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = ae2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        rm6 rm6Var = (rm6) zc9Var.a;
        rm6Var.setTag(Integer.valueOf(i));
        rm6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        rm6 rm6Var = new rm6(this.c, 6, 2, false, null);
        cub.h(etb.d6, null, rm6Var);
        return new eb9(rm6Var);
    }
}
