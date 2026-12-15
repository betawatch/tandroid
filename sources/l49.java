// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class l49 extends xsc {
    public boolean a;
    public final /* synthetic */ qpa b;

    public l49(qpa qpaVar) {
        this.b = qpaVar;
    }

    @Override // xsc
    public final void a(ArrayList arrayList) {
        qpa qpaVar = this.b;
        etc etcVar = qpaVar.b;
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
        int f = f(etcVar.getCurrentPosition());
        qpaVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            etcVar.g(0.0f, i2, i2);
        }
    }

    @Override // xsc
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // xsc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // xsc
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // xsc
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((wfb) this.b.c.h.get(i - 1)).a;
    }

    @Override // xsc
    public final CharSequence g(int i) {
        if (i == 0) {
            return ii6.M0(2131744346, null);
        }
        if (!this.a || i != e() - 1) {
            return ((wfb) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) ii6.M0(2131744367, null));
        ip2 ip2Var = new ip2(R.drawable.poll_add_plus, 0);
        ip2Var.H = 0.8f;
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // xsc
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

    @Override // xsc
    public final void b(View view, int i, int i2) {
    }
}
