// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sv8 extends elc {
    public final /* synthetic */ int a;
    public final /* synthetic */ kqb b;
    public final /* synthetic */ pia c;

    public sv8(pia piaVar, int i, kqb kqbVar) {
        this.c = piaVar;
        this.a = i;
        this.b = kqbVar;
    }

    @Override // elc
    public final void a(ArrayList arrayList) {
        pia piaVar = this.c;
        lv8 lv8Var = piaVar.R;
        mza mzaVar = piaVar.e;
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
        mzaVar.getClass();
        HashMap hashMap = new HashMap();
        ArrayList arrayList3 = mzaVar.e;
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
        mzaVar.j();
        gw8 currentPage = piaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? mzaVar.f(currentPage.e.d) + 1 : 0;
            piaVar.n.f(0.0f, f, f);
        }
        gl.r(lv8Var);
        gl.e3(lv8Var, 1000L);
    }

    @Override // elc
    public final void b(View view, int i, int i2) {
        nza nzaVar;
        boolean z;
        gw8 gw8Var = (gw8) view;
        pia piaVar = this.c;
        mza mzaVar = piaVar.e;
        if (i2 == 0) {
            nzaVar = piaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                mzaVar.getClass();
            } else if (i3 < mzaVar.d().size()) {
                nzaVar = mzaVar.e(((TL_stars.TL_starGiftCollection) mzaVar.d().get(i3)).collection_id);
                z = true;
            }
            nzaVar = null;
            z = true;
        }
        gw8Var.d = z;
        gw8Var.e = nzaVar;
        if (nzaVar != null) {
            nzaVar.a();
        }
        gw8Var.f(false);
        LinearLayout linearLayout = gw8Var.E;
        if (linearLayout != null) {
            linearLayout.setVisibility(gw8Var.a.e.h() ? 0 : 8);
        }
        gw8Var.setVisibleHeight(piaVar.U);
        gw8Var.setHasTabs(!mzaVar.d().isEmpty());
    }

    @Override // elc
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // elc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        kqb kqbVar = this.b;
        pia piaVar = this.c;
        gw8 gw8Var = new gw8(piaVar, i2, kqbVar);
        sz4 sz4Var = piaVar.O;
        if (sz4Var != null) {
            sz4Var.b(gw8Var.f);
        }
        return gw8Var;
    }

    @Override // elc
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // elc
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // elc
    public final CharSequence g(int i) {
        if (i == 0) {
            return sc6.M0(2131750199, null);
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

    @Override // elc
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
