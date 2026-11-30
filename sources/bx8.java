// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bx8 extends mmc {
    public final /* synthetic */ int a;
    public final /* synthetic */ trb b;
    public final /* synthetic */ wja c;

    public bx8(wja wjaVar, int i, trb trbVar) {
        this.c = wjaVar;
        this.a = i;
        this.b = trbVar;
    }

    @Override // mmc
    public final void a(ArrayList arrayList) {
        wja wjaVar = this.c;
        uw8 uw8Var = wjaVar.R;
        t0b t0bVar = wjaVar.e;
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
        t0bVar.getClass();
        HashMap hashMap = new HashMap();
        ArrayList arrayList3 = t0bVar.e;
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
        t0bVar.j();
        px8 currentPage = wjaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? t0bVar.f(currentPage.e.d) + 1 : 0;
            wjaVar.n.f(0.0f, f, f);
        }
        hl.r(uw8Var);
        hl.e3(uw8Var, 1000L);
    }

    @Override // mmc
    public final void b(View view, int i, int i2) {
        v0b v0bVar;
        boolean z;
        px8 px8Var = (px8) view;
        wja wjaVar = this.c;
        t0b t0bVar = wjaVar.e;
        if (i2 == 0) {
            v0bVar = wjaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                t0bVar.getClass();
            } else if (i3 < t0bVar.d().size()) {
                v0bVar = t0bVar.e(((TL_stars.TL_starGiftCollection) t0bVar.d().get(i3)).collection_id);
                z = true;
            }
            v0bVar = null;
            z = true;
        }
        px8Var.d = z;
        px8Var.e = v0bVar;
        if (v0bVar != null) {
            v0bVar.a();
        }
        px8Var.f(false);
        LinearLayout linearLayout = px8Var.E;
        if (linearLayout != null) {
            linearLayout.setVisibility(px8Var.a.e.h() ? 0 : 8);
        }
        px8Var.setVisibleHeight(wjaVar.U);
        px8Var.setHasTabs(!t0bVar.d().isEmpty());
    }

    @Override // mmc
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // mmc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        trb trbVar = this.b;
        wja wjaVar = this.c;
        px8 px8Var = new px8(wjaVar, i2, trbVar);
        n05 n05Var = wjaVar.O;
        if (n05Var != null) {
            n05Var.b(px8Var.f);
        }
        return px8Var;
    }

    @Override // mmc
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // mmc
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // mmc
    public final CharSequence g(int i) {
        if (i == 0) {
            return xd6.M0(2131750199, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(hl.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new hm(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder.insert(0, (CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    @Override // mmc
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
