// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tb9 extends ine {
    public boolean a;
    public final /* synthetic */ yxa b;

    public tb9(yxa yxaVar) {
        this.b = yxaVar;
    }

    @Override // ine
    public final void a(ArrayList arrayList) {
        yxa yxaVar = this.b;
        pne pneVar = yxaVar.b;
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
        int f = f(pneVar.getCurrentPosition());
        yxaVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            pneVar.g(0.0f, i2, i2);
        }
    }

    @Override // ine
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // ine
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // ine
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // ine
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((hob) this.b.c.h.get(i - 1)).a;
    }

    @Override // ine
    public final CharSequence g(int i) {
        if (i == 0) {
            return oo6.M0(2131744239, null);
        }
        if (!this.a || i != e() - 1) {
            return ((hob) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) oo6.M0(2131744260, null));
        gr2 gr2Var = new gr2(R.drawable.poll_add_plus, 0);
        gr2Var.K = 0.8f;
        spannableStringBuilder.setSpan(gr2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // ine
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

    @Override // ine
    public final void b(View view, int i, int i2) {
    }
}
