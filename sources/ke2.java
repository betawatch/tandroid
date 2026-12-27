// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ke2 extends no9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public je2 f;
    public final /* synthetic */ le2 h;

    public ke2(le2 le2Var, Context context) {
        this.h = le2Var;
        this.c = context;
    }

    @Override // to9
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof sw6) {
            ((sw6) view).a();
        }
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f != 1;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        le2 le2Var = this.h;
        if (le2Var.R) {
            this.d = arrayList;
            this.e = arrayList2;
            if (le2Var.b.getAdapter() == le2Var.e) {
                le2Var.d.c();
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
            jv3 jv3Var = Utilities.g;
            je2 je2Var = new je2(this, str, (byte) 0);
            this.f = je2Var;
            jv3Var.c(je2Var, 300L);
        }
    }

    @Override // to9
    public final int b() {
        return this.d.size();
    }

    @Override // to9
    public final int d(int i) {
        return 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = yg2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        sw6 sw6Var = (sw6) pp9Var.a;
        sw6Var.setTag(Integer.valueOf(i));
        sw6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        sw6 sw6Var = new sw6(6, 2, null, this.c, false);
        qsd.h(ord.X5, null, sw6Var);
        return new yn9(sw6Var);
    }
}
