// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rd2 extends an9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public qd2 f;
    public final /* synthetic */ sd2 h;

    public rd2(sd2 sd2Var, Context context) {
        this.h = sd2Var;
        this.c = context;
    }

    @Override // gn9
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof ov6) {
            ((ov6) view).a();
        }
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f != 1;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        sd2 sd2Var = this.h;
        if (sd2Var.R) {
            this.d = arrayList;
            this.e = arrayList2;
            if (sd2Var.b.getAdapter() == sd2Var.e) {
                sd2Var.d.c();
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
            iu3 iu3Var = Utilities.g;
            qd2 qd2Var = new qd2(this, str, (byte) 0);
            this.f = qd2Var;
            iu3Var.c(qd2Var, 300L);
        }
    }

    @Override // gn9
    public final int b() {
        return this.d.size();
    }

    @Override // gn9
    public final int d(int i) {
        return 0;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = dg2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        ov6 ov6Var = (ov6) co9Var.a;
        ov6Var.setTag(Integer.valueOf(i));
        ov6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        ov6 ov6Var = new ov6(this.c, 6, 2, false, null);
        m7c.h(j6c.X5, null, ov6Var);
        return new lm9(ov6Var);
    }
}
