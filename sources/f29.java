// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class f29 extends kqc {
    public boolean a;
    public final /* synthetic */ pna b;

    public f29(pna pnaVar) {
        this.b = pnaVar;
    }

    @Override // kqc
    public final void a(ArrayList arrayList) {
        pna pnaVar = this.b;
        sqc sqcVar = pnaVar.b;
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
        int f = f(sqcVar.getCurrentPosition());
        pnaVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            sqcVar.f(0.0f, i2, i2);
        }
    }

    @Override // kqc
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // kqc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // kqc
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // kqc
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((pdb) this.b.c.h.get(i - 1)).a;
    }

    @Override // kqc
    public final CharSequence g(int i) {
        if (i == 0) {
            return fg6.M0(2131744385, null);
        }
        if (!this.a || i != e() - 1) {
            return ((pdb) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) fg6.M0(2131744406, null));
        ro2 ro2Var = new ro2(R.drawable.poll_add_plus, 0);
        ro2Var.H = 0.8f;
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // kqc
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

    @Override // kqc
    public final void b(View view, int i, int i2) {
    }
}
