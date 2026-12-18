// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fb9 extends h3d {
    public boolean a;
    public final /* synthetic */ pxa b;

    public fb9(pxa pxaVar) {
        this.b = pxaVar;
    }

    @Override // h3d
    public final void a(ArrayList arrayList) {
        pxa pxaVar = this.b;
        o3d o3dVar = pxaVar.b;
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
        int f = f(o3dVar.getCurrentPosition());
        pxaVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            o3dVar.g(0.0f, i2, i2);
        }
    }

    @Override // h3d
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // h3d
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // h3d
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // h3d
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((pnb) this.b.c.h.get(i - 1)).a;
    }

    @Override // h3d
    public final CharSequence g(int i) {
        if (i == 0) {
            return on6.M0(2131744310, null);
        }
        if (!this.a || i != e() - 1) {
            return ((pnb) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) on6.M0(2131744331, null));
        mq2 mq2Var = new mq2(R.drawable.poll_add_plus, 0);
        mq2Var.K = 0.8f;
        spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // h3d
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

    @Override // h3d
    public final void b(View view, int i, int i2) {
    }
}
