// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class n49 extends zsc {
    public boolean a;
    public final /* synthetic */ spa b;

    public n49(spa spaVar) {
        this.b = spaVar;
    }

    @Override // zsc
    public final void a(ArrayList arrayList) {
        spa spaVar = this.b;
        gtc gtcVar = spaVar.b;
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
        int f = f(gtcVar.getCurrentPosition());
        spaVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            gtcVar.g(0.0f, i2, i2);
        }
    }

    @Override // zsc
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // zsc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // zsc
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // zsc
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((yfb) this.b.c.h.get(i - 1)).a;
    }

    @Override // zsc
    public final CharSequence g(int i) {
        if (i == 0) {
            return ki6.M0(2131744346, null);
        }
        if (!this.a || i != e() - 1) {
            return ((yfb) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) ki6.M0(2131744367, null));
        ip2 ip2Var = new ip2(R.drawable.poll_add_plus, 0);
        ip2Var.H = 0.8f;
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // zsc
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

    @Override // zsc
    public final void b(View view, int i, int i2) {
    }
}
