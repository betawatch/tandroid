// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class v29 extends zsc {
    public final /* synthetic */ int a;
    public final /* synthetic */ cyb b;
    public final /* synthetic */ opa c;

    public v29(opa opaVar, int i, cyb cybVar) {
        this.c = opaVar;
        this.a = i;
        this.b = cybVar;
    }

    @Override // zsc
    public final void a(ArrayList arrayList) {
        opa opaVar = this.c;
        w6b w6bVar = opaVar.e;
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
        w6bVar.l(arrayList2);
        i39 currentPage = opaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? w6bVar.f(currentPage.e.d) + 1 : 0;
            opaVar.n.g(0.0f, f, f);
        }
    }

    @Override // zsc
    public final void b(View view, int i, int i2) {
        x6b x6bVar;
        boolean z;
        i39 i39Var = (i39) view;
        opa opaVar = this.c;
        w6b w6bVar = opaVar.e;
        if (i2 == 0) {
            x6bVar = opaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                w6bVar.getClass();
            } else if (i3 < w6bVar.d().size()) {
                x6bVar = w6bVar.e(((TL_stars.TL_starGiftCollection) w6bVar.d().get(i3)).collection_id);
                z = true;
            }
            x6bVar = null;
            z = true;
        }
        i39Var.d = z;
        i39Var.e = x6bVar;
        if (x6bVar != null) {
            x6bVar.a();
        }
        i39Var.g(false);
        LinearLayout linearLayout = i39Var.E;
        if (linearLayout != null) {
            linearLayout.setVisibility(i39Var.a.e.h() ? 0 : 8);
        }
        i39Var.setVisibleHeight(opaVar.W);
        i39Var.setHasTabs(!w6bVar.d().isEmpty());
    }

    @Override // zsc
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // zsc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        cyb cybVar = this.b;
        opa opaVar = this.c;
        i39 i39Var = new i39(opaVar, i2, cybVar);
        o45 o45Var = opaVar.P;
        if (o45Var != null) {
            o45Var.b(i39Var.f);
        }
        return i39Var;
    }

    @Override // zsc
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // zsc
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // zsc
    public final CharSequence g(int i) {
        if (i == 0) {
            return ki6.M0(2131750197, null);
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

    @Override // zsc
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
