// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class t29 extends xsc {
    public final /* synthetic */ int a;
    public final /* synthetic */ ayb b;
    public final /* synthetic */ mpa c;

    public t29(mpa mpaVar, int i, ayb aybVar) {
        this.c = mpaVar;
        this.a = i;
        this.b = aybVar;
    }

    @Override // xsc
    public final void a(ArrayList arrayList) {
        mpa mpaVar = this.c;
        u6b u6bVar = mpaVar.e;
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
        u6bVar.l(arrayList2);
        g39 currentPage = mpaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? u6bVar.f(currentPage.e.d) + 1 : 0;
            mpaVar.n.g(0.0f, f, f);
        }
    }

    @Override // xsc
    public final void b(View view, int i, int i2) {
        v6b v6bVar;
        boolean z;
        g39 g39Var = (g39) view;
        mpa mpaVar = this.c;
        u6b u6bVar = mpaVar.e;
        if (i2 == 0) {
            v6bVar = mpaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                u6bVar.getClass();
            } else if (i3 < u6bVar.d().size()) {
                v6bVar = u6bVar.e(((TL_stars.TL_starGiftCollection) u6bVar.d().get(i3)).collection_id);
                z = true;
            }
            v6bVar = null;
            z = true;
        }
        g39Var.d = z;
        g39Var.e = v6bVar;
        if (v6bVar != null) {
            v6bVar.a();
        }
        g39Var.g(false);
        LinearLayout linearLayout = g39Var.E;
        if (linearLayout != null) {
            linearLayout.setVisibility(g39Var.a.e.h() ? 0 : 8);
        }
        g39Var.setVisibleHeight(mpaVar.W);
        g39Var.setHasTabs(!u6bVar.d().isEmpty());
    }

    @Override // xsc
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // xsc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        ayb aybVar = this.b;
        mpa mpaVar = this.c;
        g39 g39Var = new g39(mpaVar, i2, aybVar);
        m45 m45Var = mpaVar.P;
        if (m45Var != null) {
            m45Var.b(g39Var.f);
        }
        return g39Var;
    }

    @Override // xsc
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // xsc
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // xsc
    public final CharSequence g(int i) {
        if (i == 0) {
            return ii6.M0(2131750197, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(bm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new bn(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder.insert(0, (CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    @Override // xsc
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
