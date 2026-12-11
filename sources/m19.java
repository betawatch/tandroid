// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class m19 extends uqc {
    public final /* synthetic */ int a;
    public final /* synthetic */ ewb b;
    public final /* synthetic */ aoa c;

    public m19(aoa aoaVar, int i, ewb ewbVar) {
        this.c = aoaVar;
        this.a = i;
        this.b = ewbVar;
    }

    @Override // uqc
    public final void a(ArrayList arrayList) {
        aoa aoaVar = this.c;
        e5b e5bVar = aoaVar.e;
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
        e5bVar.l(arrayList2);
        z19 currentPage = aoaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? e5bVar.f(currentPage.e.d) + 1 : 0;
            aoaVar.n.g(0.0f, f, f);
        }
    }

    @Override // uqc
    public final void b(View view, int i, int i2) {
        f5b f5bVar;
        boolean z;
        z19 z19Var = (z19) view;
        aoa aoaVar = this.c;
        e5b e5bVar = aoaVar.e;
        if (i2 == 0) {
            f5bVar = aoaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                e5bVar.getClass();
            } else if (i3 < e5bVar.d().size()) {
                f5bVar = e5bVar.e(((TL_stars.TL_starGiftCollection) e5bVar.d().get(i3)).collection_id);
                z = true;
            }
            f5bVar = null;
            z = true;
        }
        z19Var.d = z;
        z19Var.e = f5bVar;
        if (f5bVar != null) {
            f5bVar.a();
        }
        z19Var.g(false);
        LinearLayout linearLayout = z19Var.E;
        if (linearLayout != null) {
            linearLayout.setVisibility(z19Var.a.e.h() ? 0 : 8);
        }
        z19Var.setVisibleHeight(aoaVar.W);
        z19Var.setHasTabs(!e5bVar.d().isEmpty());
    }

    @Override // uqc
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // uqc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        ewb ewbVar = this.b;
        aoa aoaVar = this.c;
        z19 z19Var = new z19(aoaVar, i2, ewbVar);
        y35 y35Var = aoaVar.P;
        if (y35Var != null) {
            y35Var.b(z19Var.f);
        }
        return z19Var;
    }

    @Override // uqc
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // uqc
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // uqc
    public final CharSequence g(int i) {
        if (i == 0) {
            return jh6.M0(2131750201, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(am.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new an(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder.insert(0, (CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    @Override // uqc
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
