// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class k49 extends vsc {
    public boolean a;
    public final /* synthetic */ ppa b;

    public k49(ppa ppaVar) {
        this.b = ppaVar;
    }

    @Override // vsc
    public final void a(ArrayList arrayList) {
        ppa ppaVar = this.b;
        ctc ctcVar = ppaVar.b;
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
        int f = f(ctcVar.getCurrentPosition());
        ppaVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            ctcVar.g(0.0f, i2, i2);
        }
    }

    @Override // vsc
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // vsc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // vsc
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // vsc
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((vfb) this.b.c.h.get(i - 1)).a;
    }

    @Override // vsc
    public final CharSequence g(int i) {
        if (i == 0) {
            return hi6.M0(2131744346, null);
        }
        if (!this.a || i != e() - 1) {
            return ((vfb) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) hi6.M0(2131744367, null));
        ip2 ip2Var = new ip2(R.drawable.poll_add_plus, 0);
        ip2Var.H = 0.8f;
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // vsc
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

    @Override // vsc
    public final void b(View view, int i, int i2) {
    }
}
