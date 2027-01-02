// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class iv8 extends krf {
    public final /* synthetic */ int a;
    public final /* synthetic */ ave b;
    public final /* synthetic */ cfa c;

    public iv8(cfa cfaVar, int i, ave aveVar) {
        this.c = cfaVar;
        this.a = i;
        this.b = aveVar;
    }

    @Override // krf
    public final void a(ArrayList arrayList) {
        cfa cfaVar = this.c;
        dva dvaVar = cfaVar.e;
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
        dvaVar.l(arrayList2);
        uv8 currentPage = cfaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? dvaVar.f(currentPage.e.d) + 1 : 0;
            cfaVar.n.g(0.0f, f, f);
        }
    }

    @Override // krf
    public final void b(View view, int i, int i2) {
        eva evaVar;
        boolean z;
        uv8 uv8Var = (uv8) view;
        cfa cfaVar = this.c;
        dva dvaVar = cfaVar.e;
        if (i2 == 0) {
            evaVar = cfaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                dvaVar.getClass();
            } else if (i3 < dvaVar.d().size()) {
                evaVar = dvaVar.e(((hxc) dvaVar.d().get(i3)).collection_id);
                z = true;
            }
            evaVar = null;
            z = true;
        }
        uv8Var.d = z;
        uv8Var.e = evaVar;
        if (evaVar != null) {
            evaVar.a();
        }
        uv8Var.g(false);
        LinearLayout linearLayout = uv8Var.H;
        if (linearLayout != null) {
            linearLayout.setVisibility(uv8Var.a.e.h() ? 0 : 8);
        }
        uv8Var.setVisibleHeight(cfaVar.c0);
        uv8Var.setHasTabs(!dvaVar.d().isEmpty());
    }

    @Override // krf
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // krf
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        ave aveVar = this.b;
        cfa cfaVar = this.c;
        uv8 uv8Var = new uv8(cfaVar, i2, aveVar);
        n15 n15Var = cfaVar.S;
        if (n15Var != null) {
            n15Var.b(uv8Var.f);
        }
        return uv8Var;
    }

    @Override // krf
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // krf
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((hxc) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // krf
    public final CharSequence g(int i) {
        if (i == 0) {
            return md6.M0(2131750126, null);
        }
        hxc hxcVar = (hxc) this.c.e.d().get(i - 1);
        if (hxcVar == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hxcVar.title);
        if (hxcVar.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(pm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new pn(hxcVar.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder.insert(0, (CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    @Override // krf
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
