// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q39 extends erc {
    public boolean a;
    public final /* synthetic */ koa b;

    public q39(koa koaVar) {
        this.b = koaVar;
    }

    @Override // erc
    public final void a(ArrayList arrayList) {
        koa koaVar = this.b;
        lrc lrcVar = koaVar.b;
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
        int f = f(lrcVar.getCurrentPosition());
        koaVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            lrcVar.f(0.0f, i2, i2);
        }
    }

    @Override // erc
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // erc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // erc
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // erc
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((leb) this.b.c.h.get(i - 1)).a;
    }

    @Override // erc
    public final CharSequence g(int i) {
        if (i == 0) {
            return kh6.M0(2131744376, null);
        }
        if (!this.a || i != e() - 1) {
            return ((leb) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) kh6.M0(2131744397, null));
        wo2 wo2Var = new wo2(R.drawable.poll_add_plus, 0);
        wo2Var.H = 0.8f;
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // erc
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

    @Override // erc
    public final void b(View view, int i, int i2) {
    }
}
