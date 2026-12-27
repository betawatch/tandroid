// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class je2 extends on9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ie2 f;
    public final /* synthetic */ ke2 h;

    public je2(ke2 ke2Var, Context context) {
        this.h = ke2Var;
        this.c = context;
    }

    @Override // un9
    public final void A(qo9 qo9Var) {
        View view = qo9Var.a;
        if (view instanceof qw6) {
            ((qw6) view).a();
        }
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f != 1;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        ke2 ke2Var = this.h;
        if (ke2Var.R) {
            this.d = arrayList;
            this.e = arrayList2;
            if (ke2Var.b.getAdapter() == ke2Var.e) {
                ke2Var.d.c();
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
            iv3 iv3Var = Utilities.g;
            ie2 ie2Var = new ie2(this, str, (byte) 0);
            this.f = ie2Var;
            iv3Var.c(ie2Var, 300L);
        }
    }

    @Override // un9
    public final int b() {
        return this.d.size();
    }

    @Override // un9
    public final int d(int i) {
        return 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = xg2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        qw6 qw6Var = (qw6) qo9Var.a;
        qw6Var.setTag(Integer.valueOf(i));
        qw6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        qw6 qw6Var = new qw6(6, 2, null, this.c, false);
        hrd.h(fqd.X5, null, qw6Var);
        return new zm9(qw6Var);
    }
}
