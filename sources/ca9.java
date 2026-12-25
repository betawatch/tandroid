// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ca9 extends g4d {
    public final /* synthetic */ int a;
    public final /* synthetic */ z6c b;
    public final /* synthetic */ dya c;

    public ca9(dya dyaVar, int i, z6c z6cVar) {
        this.c = dyaVar;
        this.a = i;
        this.b = z6cVar;
    }

    @Override // g4d
    public final void a(ArrayList arrayList) {
        dya dyaVar = this.c;
        pfb pfbVar = dyaVar.e;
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
        pfbVar.l(arrayList2);
        pa9 currentPage = dyaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? pfbVar.f(currentPage.e.d) + 1 : 0;
            dyaVar.n.g(0.0f, f, f);
        }
    }

    @Override // g4d
    public final void b(View view, int i, int i2) {
        qfb qfbVar;
        boolean z;
        pa9 pa9Var = (pa9) view;
        dya dyaVar = this.c;
        pfb pfbVar = dyaVar.e;
        if (i2 == 0) {
            qfbVar = dyaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                pfbVar.getClass();
            } else if (i3 < pfbVar.d().size()) {
                qfbVar = pfbVar.e(((TL_stars.TL_starGiftCollection) pfbVar.d().get(i3)).collection_id);
                z = true;
            }
            qfbVar = null;
            z = true;
        }
        pa9Var.d = z;
        pa9Var.e = qfbVar;
        if (qfbVar != null) {
            qfbVar.a();
        }
        pa9Var.g(false);
        LinearLayout linearLayout = pa9Var.H;
        if (linearLayout != null) {
            linearLayout.setVisibility(pa9Var.a.e.h() ? 0 : 8);
        }
        pa9Var.setVisibleHeight(dyaVar.c0);
        pa9Var.setHasTabs(!pfbVar.d().isEmpty());
    }

    @Override // g4d
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // g4d
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        z6c z6cVar = this.b;
        dya dyaVar = this.c;
        pa9 pa9Var = new pa9(dyaVar, i2, z6cVar);
        ia5 ia5Var = dyaVar.S;
        if (ia5Var != null) {
            ia5Var.b(pa9Var.f);
        }
        return pa9Var;
    }

    @Override // g4d
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // g4d
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // g4d
    public final CharSequence g(int i) {
        if (i == 0) {
            return uo6.M0(2131750126, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(cn.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new co(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder.insert(0, (CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    @Override // g4d
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
