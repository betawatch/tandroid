// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ey8 extends pnc {
    public final /* synthetic */ int a;
    public final /* synthetic */ ysb b;
    public final /* synthetic */ bla c;

    public ey8(bla blaVar, int i, ysb ysbVar) {
        this.c = blaVar;
        this.a = i;
        this.b = ysbVar;
    }

    @Override // pnc
    public final void a(ArrayList arrayList) {
        bla blaVar = this.c;
        xx8 xx8Var = blaVar.R;
        x1b x1bVar = blaVar.e;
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
        x1bVar.getClass();
        HashMap hashMap = new HashMap();
        ArrayList arrayList3 = x1bVar.e;
        int size2 = arrayList3.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList3.get(i2);
            i2++;
            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
            hashMap.put(Integer.valueOf(tL_starGiftCollection.collection_id), tL_starGiftCollection);
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList2.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            Integer num2 = (Integer) obj3;
            num2.getClass();
            TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) hashMap.get(num2);
            if (tL_starGiftCollection2 != null) {
                arrayList4.add(tL_starGiftCollection2);
            }
        }
        arrayList3.clear();
        arrayList3.addAll(arrayList4);
        x1bVar.j();
        sy8 currentPage = blaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? x1bVar.f(currentPage.e.d) + 1 : 0;
            blaVar.n.f(0.0f, f, f);
        }
        gl.r(xx8Var);
        gl.e3(xx8Var, 1000L);
    }

    @Override // pnc
    public final void b(View view, int i, int i2) {
        z1b z1bVar;
        boolean z;
        sy8 sy8Var = (sy8) view;
        bla blaVar = this.c;
        x1b x1bVar = blaVar.e;
        if (i2 == 0) {
            z1bVar = blaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                x1bVar.getClass();
            } else if (i3 < x1bVar.d().size()) {
                z1bVar = x1bVar.e(((TL_stars.TL_starGiftCollection) x1bVar.d().get(i3)).collection_id);
                z = true;
            }
            z1bVar = null;
            z = true;
        }
        sy8Var.d = z;
        sy8Var.e = z1bVar;
        if (z1bVar != null) {
            z1bVar.a();
        }
        sy8Var.f(false);
        LinearLayout linearLayout = sy8Var.E;
        if (linearLayout != null) {
            linearLayout.setVisibility(sy8Var.a.e.h() ? 0 : 8);
        }
        sy8Var.setVisibleHeight(blaVar.U);
        sy8Var.setHasTabs(!x1bVar.d().isEmpty());
    }

    @Override // pnc
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // pnc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        ysb ysbVar = this.b;
        bla blaVar = this.c;
        sy8 sy8Var = new sy8(blaVar, i2, ysbVar);
        k15 k15Var = blaVar.O;
        if (k15Var != null) {
            k15Var.b(sy8Var.f);
        }
        return sy8Var;
    }

    @Override // pnc
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // pnc
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // pnc
    public final CharSequence g(int i) {
        if (i == 0) {
            return ve6.M0(2131750199, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(gl.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new gm(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder.insert(0, (CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    @Override // pnc
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
