// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class e09 extends dqc {
    public final /* synthetic */ int a;
    public final /* synthetic */ hvb b;
    public final /* synthetic */ ana c;

    public e09(ana anaVar, int i, hvb hvbVar) {
        this.c = anaVar;
        this.a = i;
        this.b = hvbVar;
    }

    @Override // dqc
    public final void a(ArrayList arrayList) {
        ana anaVar = this.c;
        e4b e4bVar = anaVar.e;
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
        e4bVar.l(arrayList2);
        s09 currentPage = anaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? e4bVar.f(currentPage.e.d) + 1 : 0;
            anaVar.n.f(0.0f, f, f);
        }
    }

    @Override // dqc
    public final void b(View view, int i, int i2) {
        f4b f4bVar;
        boolean z;
        s09 s09Var = (s09) view;
        ana anaVar = this.c;
        e4b e4bVar = anaVar.e;
        if (i2 == 0) {
            f4bVar = anaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                e4bVar.getClass();
            } else if (i3 < e4bVar.d().size()) {
                f4bVar = e4bVar.e(((TL_stars.TL_starGiftCollection) e4bVar.d().get(i3)).collection_id);
                z = true;
            }
            f4bVar = null;
            z = true;
        }
        s09Var.d = z;
        s09Var.e = f4bVar;
        if (f4bVar != null) {
            f4bVar.a();
        }
        s09Var.g(false);
        LinearLayout linearLayout = s09Var.E;
        if (linearLayout != null) {
            linearLayout.setVisibility(s09Var.a.e.h() ? 0 : 8);
        }
        s09Var.setVisibleHeight(anaVar.V);
        s09Var.setHasTabs(!e4bVar.d().isEmpty());
    }

    @Override // dqc
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // dqc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        hvb hvbVar = this.b;
        ana anaVar = this.c;
        s09 s09Var = new s09(anaVar, i2, hvbVar);
        n25 n25Var = anaVar.O;
        if (n25Var != null) {
            n25Var.b(s09Var.f);
        }
        return s09Var;
    }

    @Override // dqc
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // dqc
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // dqc
    public final CharSequence g(int i) {
        if (i == 0) {
            return ag6.M0(2131750199, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(pl.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new pm(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder.insert(0, (CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    @Override // dqc
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
