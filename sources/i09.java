// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i09 extends mrf {
    public boolean a;
    public final /* synthetic */ uja b;

    public i09(uja ujaVar) {
        this.b = ujaVar;
    }

    @Override // mrf
    public final void a(ArrayList arrayList) {
        uja ujaVar = this.b;
        trf trfVar = ujaVar.b;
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
        int f = f(trfVar.getCurrentPosition());
        ujaVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            trfVar.g(0.0f, i2, i2);
        }
    }

    @Override // mrf
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // mrf
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // mrf
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // mrf
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((m8b) this.b.c.h.get(i - 1)).a;
    }

    @Override // mrf
    public final CharSequence g(int i) {
        if (i == 0) {
            return rf6.M0(2131744204, null);
        }
        if (!this.a || i != e() - 1) {
            return ((m8b) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) rf6.M0(2131744225, null));
        fn2 fn2Var = new fn2(R.drawable.poll_add_plus, 0);
        fn2Var.K = 0.8f;
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // mrf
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
}
