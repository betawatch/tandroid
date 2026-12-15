// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class h49 extends nsc {
    public boolean a;
    public final /* synthetic */ mpa b;

    public h49(mpa mpaVar) {
        this.b = mpaVar;
    }

    @Override // nsc
    public final void a(ArrayList arrayList) {
        mpa mpaVar = this.b;
        usc uscVar = mpaVar.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Integer num = (Integer) obj;
            int intValue = num.intValue();
            if (intValue != -1 && intValue != -2 && intValue != 0) {
                arrayList2.add(num);
            }
        }
        int f = f(uscVar.getCurrentPosition());
        mpaVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            uscVar.g(0.0f, i2, i2);
        }
    }

    @Override // nsc
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // nsc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // nsc
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // nsc
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((sfb) this.b.c.h.get(i - 1)).a;
    }

    @Override // nsc
    public final CharSequence g(int i) {
        if (i == 0) {
            return fi6.M0(2131744346, null);
        }
        if (!this.a || i != e() - 1) {
            return ((sfb) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) fi6.M0(2131744367, null));
        ip2 ip2Var = new ip2(R.drawable.poll_add_plus, 0);
        ip2Var.H = 0.8f;
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // nsc
    public final int h(int i) {
        if (this.a && i == e() - 1) {
            return -1;
        }
        return i;
    }

    public final int i(int i) {
        if (i == 0) {
            return 0;
        }
        int c = this.b.c.c(i);
        if (c == -1) {
            return -1;
        }
        return c + 1;
    }

    @Override // nsc
    public final void b(View view, int i, int i2) {
    }
}
