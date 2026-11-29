// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bw8 extends plc {
    public final /* synthetic */ int a;
    public final /* synthetic */ wqb b;
    public final /* synthetic */ xia c;

    public bw8(xia xiaVar, int i, wqb wqbVar) {
        this.c = xiaVar;
        this.a = i;
        this.b = wqbVar;
    }

    @Override // plc
    public final void a(ArrayList arrayList) {
        xia xiaVar = this.c;
        uv8 uv8Var = xiaVar.R;
        uza uzaVar = xiaVar.e;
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
        uzaVar.getClass();
        HashMap hashMap = new HashMap();
        ArrayList arrayList3 = uzaVar.e;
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
        uzaVar.j();
        qw8 currentPage = xiaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? uzaVar.f(currentPage.e.d) + 1 : 0;
            xiaVar.n.f(0.0f, f, f);
        }
        hm.r(uv8Var);
        hm.d3(uv8Var, 1000L);
    }

    @Override // plc
    public final void b(View view, int i, int i2) {
        vza vzaVar;
        boolean z;
        qw8 qw8Var = (qw8) view;
        xia xiaVar = this.c;
        uza uzaVar = xiaVar.e;
        if (i2 == 0) {
            vzaVar = xiaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                uzaVar.getClass();
            } else if (i3 < uzaVar.d().size()) {
                vzaVar = uzaVar.e(((TL_stars.TL_starGiftCollection) uzaVar.d().get(i3)).collection_id);
                z = true;
            }
            vzaVar = null;
            z = true;
        }
        qw8Var.d = z;
        qw8Var.e = vzaVar;
        if (vzaVar != null) {
            vzaVar.a();
        }
        qw8Var.f(false);
        LinearLayout linearLayout = qw8Var.E;
        if (linearLayout != null) {
            linearLayout.setVisibility(qw8Var.a.e.h() ? 0 : 8);
        }
        qw8Var.setVisibleHeight(xiaVar.U);
        qw8Var.setHasTabs(!uzaVar.d().isEmpty());
    }

    @Override // plc
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // plc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        wqb wqbVar = this.b;
        xia xiaVar = this.c;
        qw8 qw8Var = new qw8(xiaVar, i2, wqbVar);
        o05 o05Var = xiaVar.O;
        if (o05Var != null) {
            o05Var.b(qw8Var.f);
        }
        return qw8Var;
    }

    @Override // plc
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // plc
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // plc
    public final CharSequence g(int i) {
        if (i == 0) {
            return nd6.M0(2131750175, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(hm.L(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new hn(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder.insert(0, (CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    @Override // plc
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
