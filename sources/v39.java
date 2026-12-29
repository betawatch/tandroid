// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class v39 extends ijf {
    public final /* synthetic */ int a;
    public final /* synthetic */ ule b;
    public final /* synthetic */ eqa c;

    public v39(eqa eqaVar, int i, ule uleVar) {
        this.c = eqaVar;
        this.a = i;
        this.b = uleVar;
    }

    @Override // ijf
    public final void a(ArrayList arrayList) {
        eqa eqaVar = this.c;
        x6b x6bVar = eqaVar.e;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Integer num = (Integer) obj;
            int intValue = num.intValue();
            if (intValue != -1 && intValue != -2) {
                arrayList2.add(num);
            }
        }
        x6bVar.l(arrayList2);
        i49 currentPage = eqaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? x6bVar.f(currentPage.e.d) + 1 : 0;
            eqaVar.n.g(0.0f, f, f);
        }
    }

    @Override // ijf
    public final void b(View view, int i, int i2) {
        y6b y6bVar;
        boolean z;
        i49 i49Var = (i49) view;
        eqa eqaVar = this.c;
        x6b x6bVar = eqaVar.e;
        if (i2 == 0) {
            y6bVar = eqaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                x6bVar.getClass();
            } else if (i3 < x6bVar.d().size()) {
                y6bVar = x6bVar.e(((atc) x6bVar.d().get(i3)).collection_id);
                z = true;
            }
            y6bVar = null;
            z = true;
        }
        i49Var.d = z;
        i49Var.e = y6bVar;
        if (y6bVar != null) {
            y6bVar.a();
        }
        i49Var.g(false);
        LinearLayout linearLayout = i49Var.H;
        if (linearLayout != null) {
            linearLayout.setVisibility(i49Var.a.e.h() ? 0 : 8);
        }
        i49Var.setVisibleHeight(eqaVar.c0);
        i49Var.setHasTabs(!x6bVar.d().isEmpty());
    }

    @Override // ijf
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // ijf
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        ule uleVar = this.b;
        eqa eqaVar = this.c;
        i49 i49Var = new i49(eqaVar, i2, uleVar);
        d65 d65Var = eqaVar.S;
        if (d65Var != null) {
            d65Var.b(i49Var.f);
        }
        return i49Var;
    }

    @Override // ijf
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // ijf
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((atc) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // ijf
    public final CharSequence g(int i) {
        if (i == 0) {
            return fj6.M0(2131750126, null);
        }
        atc atcVar = (atc) this.c.e.d().get(i - 1);
        if (atcVar == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(atcVar.title);
        if (atcVar.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(nm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new nn(atcVar.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder.insert(0, (CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    @Override // ijf
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
