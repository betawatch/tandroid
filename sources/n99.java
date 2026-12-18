// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class n99 extends h3d {
    public final /* synthetic */ int a;
    public final /* synthetic */ f6c b;
    public final /* synthetic */ mxa c;

    public n99(mxa mxaVar, int i, f6c f6cVar) {
        this.c = mxaVar;
        this.a = i;
        this.b = f6cVar;
    }

    @Override // h3d
    public final void a(ArrayList arrayList) {
        mxa mxaVar = this.c;
        qeb qebVar = mxaVar.e;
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
        qebVar.l(arrayList2);
        aa9 currentPage = mxaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? qebVar.f(currentPage.e.d) + 1 : 0;
            mxaVar.n.g(0.0f, f, f);
        }
    }

    @Override // h3d
    public final void b(View view, int i, int i2) {
        reb rebVar;
        boolean z;
        aa9 aa9Var = (aa9) view;
        mxa mxaVar = this.c;
        qeb qebVar = mxaVar.e;
        if (i2 == 0) {
            rebVar = mxaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                qebVar.getClass();
            } else if (i3 < qebVar.d().size()) {
                rebVar = qebVar.e(((TL_stars.TL_starGiftCollection) qebVar.d().get(i3)).collection_id);
                z = true;
            }
            rebVar = null;
            z = true;
        }
        aa9Var.d = z;
        aa9Var.e = rebVar;
        if (rebVar != null) {
            rebVar.a();
        }
        aa9Var.g(false);
        LinearLayout linearLayout = aa9Var.H;
        if (linearLayout != null) {
            linearLayout.setVisibility(aa9Var.a.e.h() ? 0 : 8);
        }
        aa9Var.setVisibleHeight(mxaVar.c0);
        aa9Var.setHasTabs(!qebVar.d().isEmpty());
    }

    @Override // h3d
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // h3d
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        f6c f6cVar = this.b;
        mxa mxaVar = this.c;
        aa9 aa9Var = new aa9(mxaVar, i2, f6cVar);
        b95 b95Var = mxaVar.S;
        if (b95Var != null) {
            b95Var.b(aa9Var.f);
        }
        return aa9Var;
    }

    @Override // h3d
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // h3d
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // h3d
    public final CharSequence g(int i) {
        if (i == 0) {
            return on6.M0(2131750173, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(cm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new cn(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder.insert(0, (CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    @Override // h3d
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
