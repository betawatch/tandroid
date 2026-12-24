// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class k49 extends gwc {
    public final /* synthetic */ int a;
    public final /* synthetic */ k0c b;
    public final /* synthetic */ mra c;

    public k49(mra mraVar, int i, k0c k0cVar) {
        this.c = mraVar;
        this.a = i;
        this.b = k0cVar;
    }

    @Override // gwc
    public final void a(ArrayList arrayList) {
        mra mraVar = this.c;
        q8b q8bVar = mraVar.e;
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
        q8bVar.l(arrayList2);
        x49 currentPage = mraVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? q8bVar.f(currentPage.e.d) + 1 : 0;
            mraVar.n.g(0.0f, f, f);
        }
    }

    @Override // gwc
    public final void b(View view, int i, int i2) {
        r8b r8bVar;
        boolean z;
        x49 x49Var = (x49) view;
        mra mraVar = this.c;
        q8b q8bVar = mraVar.e;
        if (i2 == 0) {
            r8bVar = mraVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                q8bVar.getClass();
            } else if (i3 < q8bVar.d().size()) {
                r8bVar = q8bVar.e(((TL_stars.TL_starGiftCollection) q8bVar.d().get(i3)).collection_id);
                z = true;
            }
            r8bVar = null;
            z = true;
        }
        x49Var.d = z;
        x49Var.e = r8bVar;
        if (r8bVar != null) {
            r8bVar.a();
        }
        x49Var.g(false);
        LinearLayout linearLayout = x49Var.E;
        if (linearLayout != null) {
            linearLayout.setVisibility(x49Var.a.e.h() ? 0 : 8);
        }
        x49Var.setVisibleHeight(mraVar.W);
        x49Var.setHasTabs(!q8bVar.d().isEmpty());
    }

    @Override // gwc
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // gwc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        k0c k0cVar = this.b;
        mra mraVar = this.c;
        x49 x49Var = new x49(mraVar, i2, k0cVar);
        x45 x45Var = mraVar.P;
        if (x45Var != null) {
            x45Var.b(x49Var.f);
        }
        return x49Var;
    }

    @Override // gwc
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // gwc
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // gwc
    public final CharSequence g(int i) {
        if (i == 0) {
            return wi6.M0(2131750160, null);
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

    @Override // gwc
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
