// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class o09 extends kqc {
    public final /* synthetic */ int a;
    public final /* synthetic */ nvb b;
    public final /* synthetic */ mna c;

    public o09(mna mnaVar, int i, nvb nvbVar) {
        this.c = mnaVar;
        this.a = i;
        this.b = nvbVar;
    }

    @Override // kqc
    public final void a(ArrayList arrayList) {
        mna mnaVar = this.c;
        n4b n4bVar = mnaVar.e;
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
        n4bVar.l(arrayList2);
        b19 currentPage = mnaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? n4bVar.f(currentPage.e.d) + 1 : 0;
            mnaVar.n.f(0.0f, f, f);
        }
    }

    @Override // kqc
    public final void b(View view, int i, int i2) {
        o4b o4bVar;
        boolean z;
        b19 b19Var = (b19) view;
        mna mnaVar = this.c;
        n4b n4bVar = mnaVar.e;
        if (i2 == 0) {
            o4bVar = mnaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                n4bVar.getClass();
            } else if (i3 < n4bVar.d().size()) {
                o4bVar = n4bVar.e(((TL_stars.TL_starGiftCollection) n4bVar.d().get(i3)).collection_id);
                z = true;
            }
            o4bVar = null;
            z = true;
        }
        b19Var.d = z;
        b19Var.e = o4bVar;
        if (o4bVar != null) {
            o4bVar.a();
        }
        b19Var.g(false);
        LinearLayout linearLayout = b19Var.E;
        if (linearLayout != null) {
            linearLayout.setVisibility(b19Var.a.e.h() ? 0 : 8);
        }
        b19Var.setVisibleHeight(mnaVar.W);
        b19Var.setHasTabs(!n4bVar.d().isEmpty());
    }

    @Override // kqc
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // kqc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        nvb nvbVar = this.b;
        mna mnaVar = this.c;
        b19 b19Var = new b19(mnaVar, i2, nvbVar);
        t25 t25Var = mnaVar.P;
        if (t25Var != null) {
            t25Var.b(b19Var.f);
        }
        return b19Var;
    }

    @Override // kqc
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // kqc
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // kqc
    public final CharSequence g(int i) {
        if (i == 0) {
            return fg6.M0(2131750200, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(ul.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new um(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder.insert(0, (CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    @Override // kqc
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
