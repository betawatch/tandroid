// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ob2 extends sb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public nb2 f;
    public final /* synthetic */ pb2 h;

    public ob2(pb2 pb2Var, Context context) {
        this.h = pb2Var;
        this.c = context;
    }

    @Override // bc9
    public final void A(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof sm6) {
            ((sm6) view).a();
        }
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f != 1;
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
            aq3 aq3Var = Utilities.g;
            nb2 nb2Var = new nb2(this, str, (byte) 0);
            this.f = nb2Var;
            aq3Var.d(nb2Var, 300L);
        }
    }

    @Override // bc9
    public final int b() {
        return this.d.size();
    }

    @Override // bc9
    public final int d(int i) {
        return 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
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
        sm6 sm6Var = (sm6) yc9Var.a;
        sm6Var.setTag(Integer.valueOf(i));
        sm6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        sm6 sm6Var = new sm6(this.c, 6, 2, false, null);
        aub.h(ctb.d6, null, sm6Var);
        return new db9(sm6Var);
    }
}
