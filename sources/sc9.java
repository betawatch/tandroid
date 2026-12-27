// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sc9 extends xoe {
    public boolean a;
    public final /* synthetic */ xya b;

    public sc9(xya xyaVar) {
        this.b = xyaVar;
    }

    @Override // xoe
    public final void a(ArrayList arrayList) {
        xya xyaVar = this.b;
        epe epeVar = xyaVar.b;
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
        int f = f(epeVar.getCurrentPosition());
        xyaVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            epeVar.g(0.0f, i2, i2);
        }
    }

    @Override // xoe
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // xoe
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // xoe
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // xoe
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((gpb) this.b.c.h.get(i - 1)).a;
    }

    @Override // xoe
    public final CharSequence g(int i) {
        if (i == 0) {
            return qo6.M0(2131744239, null);
        }
        if (!this.a || i != e() - 1) {
            return ((gpb) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) qo6.M0(2131744260, null));
        hr2 hr2Var = new hr2(R.drawable.poll_add_plus, 0);
        hr2Var.K = 0.8f;
        spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // xoe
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

    @Override // xoe
    public final void b(View view, int i, int i2) {
    }
}
