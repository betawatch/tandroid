// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class f39 extends uqc {
    public boolean a;
    public final /* synthetic */ doa b;

    public f39(doa doaVar) {
        this.b = doaVar;
    }

    @Override // uqc
    public final void a(ArrayList arrayList) {
        doa doaVar = this.b;
        brc brcVar = doaVar.b;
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
        int f = f(brcVar.getCurrentPosition());
        doaVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            brcVar.g(0.0f, i2, i2);
        }
    }

    @Override // uqc
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // uqc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // uqc
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // uqc
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((geb) this.b.c.h.get(i - 1)).a;
    }

    @Override // uqc
    public final CharSequence g(int i) {
        if (i == 0) {
            return jh6.M0(2131744362, null);
        }
        if (!this.a || i != e() - 1) {
            return ((geb) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) jh6.M0(2131744383, null));
        wo2 wo2Var = new wo2(R.drawable.poll_add_plus, 0);
        wo2Var.H = 0.8f;
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // uqc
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

    @Override // uqc
    public final void b(View view, int i, int i2) {
    }
}
