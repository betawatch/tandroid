// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class p09 extends ooc {
    public boolean a;
    public final /* synthetic */ vla b;

    public p09(vla vlaVar) {
        this.b = vlaVar;
    }

    @Override // ooc
    public final void a(ArrayList arrayList) {
        vla vlaVar = this.b;
        voc vocVar = vlaVar.b;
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
        int f = f(vocVar.getCurrentPosition());
        vlaVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            vocVar.f(0.0f, i2, i2);
        }
    }

    @Override // ooc
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // ooc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // ooc
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // ooc
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((rbb) this.b.c.h.get(i - 1)).a;
    }

    @Override // ooc
    public final CharSequence g(int i) {
        if (i == 0) {
            return qf6.M0(2131744426, null);
        }
        if (!this.a || i != e() - 1) {
            return ((rbb) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) qf6.M0(2131744447, null));
        no2 no2Var = new no2(R.drawable.poll_add_plus, 0);
        no2Var.H = 0.8f;
        spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // ooc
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

    @Override // ooc
    public final void b(View view, int i, int i2) {
    }
}
