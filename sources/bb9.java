// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bb9 extends r5d {
    public final /* synthetic */ int a;
    public final /* synthetic */ h8c b;
    public final /* synthetic */ dza c;

    public bb9(dza dzaVar, int i, h8c h8cVar) {
        this.c = dzaVar;
        this.a = i;
        this.b = h8cVar;
    }

    @Override // r5d
    public final void a(ArrayList arrayList) {
        dza dzaVar = this.c;
        ogb ogbVar = dzaVar.e;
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
        ogbVar.l(arrayList2);
        ob9 currentPage = dzaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? ogbVar.f(currentPage.e.d) + 1 : 0;
            dzaVar.n.g(0.0f, f, f);
        }
    }

    @Override // r5d
    public final void b(View view, int i, int i2) {
        pgb pgbVar;
        boolean z;
        ob9 ob9Var = (ob9) view;
        dza dzaVar = this.c;
        ogb ogbVar = dzaVar.e;
        if (i2 == 0) {
            pgbVar = dzaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                ogbVar.getClass();
            } else if (i3 < ogbVar.d().size()) {
                pgbVar = ogbVar.e(((TL_stars.TL_starGiftCollection) ogbVar.d().get(i3)).collection_id);
                z = true;
            }
            pgbVar = null;
            z = true;
        }
        ob9Var.d = z;
        ob9Var.e = pgbVar;
        if (pgbVar != null) {
            pgbVar.a();
        }
        ob9Var.g(false);
        LinearLayout linearLayout = ob9Var.H;
        if (linearLayout != null) {
            linearLayout.setVisibility(ob9Var.a.e.h() ? 0 : 8);
        }
        ob9Var.setVisibleHeight(dzaVar.c0);
        ob9Var.setHasTabs(!ogbVar.d().isEmpty());
    }

    @Override // r5d
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // r5d
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        h8c h8cVar = this.b;
        dza dzaVar = this.c;
        ob9 ob9Var = new ob9(dzaVar, i2, h8cVar);
        ka5 ka5Var = dzaVar.S;
        if (ka5Var != null) {
            ka5Var.b(ob9Var.f);
        }
        return ob9Var;
    }

    @Override // r5d
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // r5d
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // r5d
    public final CharSequence g(int i) {
        if (i == 0) {
            return xo6.M0(2131750127, null);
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

    @Override // r5d
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
