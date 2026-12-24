// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class g69 extends gwc {
    public boolean a;
    public final /* synthetic */ pra b;

    public g69(pra praVar) {
        this.b = praVar;
    }

    @Override // gwc
    public final void a(ArrayList arrayList) {
        pra praVar = this.b;
        nwc nwcVar = praVar.b;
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
        int f = f(nwcVar.getCurrentPosition());
        praVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            nwcVar.g(0.0f, i2, i2);
        }
    }

    @Override // gwc
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // gwc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // gwc
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // gwc
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((shb) this.b.c.h.get(i - 1)).a;
    }

    @Override // gwc
    public final CharSequence g(int i) {
        if (i == 0) {
            return wi6.M0(2131744267, null);
        }
        if (!this.a || i != e() - 1) {
            return ((shb) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) wi6.M0(2131744288, null));
        gp2 gp2Var = new gp2(R.drawable.poll_add_plus, 0);
        gp2Var.H = 0.8f;
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // gwc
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

    @Override // gwc
    public final void b(View view, int i, int i2) {
    }
}
