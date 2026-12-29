// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cve extends bh9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ eve r;

    public cve(eve eveVar) {
        this.r = eveVar;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.b() >= this.f && ci9Var.b() < this.h;
    }

    public final void E() {
        this.e = -1;
        this.f = -1;
        this.h = -1;
        this.n = -1;
        this.c = 2;
        this.d = true;
        ArrayList arrayList = this.r.f;
        if (arrayList.isEmpty()) {
            return;
        }
        int i = this.c;
        int i2 = i + 1;
        this.e = i;
        int i3 = i + 2;
        this.c = i3;
        this.f = i2;
        int size = (arrayList.size() - 1) + i3;
        this.h = size;
        this.c = size + 1;
        this.n = size;
    }

    @Override // gh9
    public final int b() {
        return this.c;
    }

    @Override // gh9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == this.d) {
            return 2;
        }
        if (i == this.e) {
            return 3;
        }
        return i == this.n ? 5 : 4;
    }

    @Override // gh9
    public final void f() {
        E();
        super.f();
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        View view = ci9Var.a;
        int i2 = this.e;
        eve eveVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(eveVar.I);
        }
        if (d(i) == 4) {
            sj5 sj5Var = (sj5) view;
            bxb bxbVar = (bxb) eveVar.f.get(i - this.f);
            sj5Var.e(bxbVar, bxbVar.title, (String) eveVar.h.get(i - this.f), i != this.h - 1);
            sj5Var.c(eveVar.x.contains(Long.valueOf(bxbVar.id)), false);
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            fve fveVar = new fve(context);
            ImageView imageView = new ImageView(context);
            int i2 = yle.g9;
            ane.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            sh4.w(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            fveVar.addView(textView, euh.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            fveVar.a = textView2;
            ane.X(textView2, yle.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            fveVar.addView(textView2, euh.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(nm.M(12.0f));
            textPaint.setTypeface(nm.o());
            v91 v91Var = new v91(context, new Paint(1), textPaint);
            v91Var.setWillNotDraw(false);
            v91Var.addView(imageView, euh.e(-2, -2, 1));
            fveVar.addView(v91Var, euh.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(fj6.M0(2131743454, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            eve eveVar = this.r;
            eveVar.y = fveVar;
            int i3 = eveVar.K;
            eveVar.y.setMessageText(i3 == 0 ? fj6.M0(2131743451, null) : i3 == 1 ? fj6.M0(2131743452, null) : fj6.M0(2131743453, null));
            oh9 oh9Var = new oh9(-1, -2);
            ((ViewGroup.MarginLayoutParams) oh9Var).bottomMargin = nm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) oh9Var).topMargin = nm.M(23.0f);
            eveVar.y.setLayoutParams(oh9Var);
            view = fveVar;
        } else if (i == 2) {
            tma tmaVar = new tma(viewGroup.getContext(), (y69) null);
            Drawable Y0 = yle.Y0(viewGroup.getContext(), R.drawable.greydivider, yle.V6);
            int i4 = yle.U6;
            ColorDrawable colorDrawable = new ColorDrawable(yle.v0(null, i4, false));
            wo2 wo2Var = new wo2(colorDrawable, Y0);
            wo2Var.x = true;
            tmaVar.setBackground(wo2Var);
            ane.x(tmaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = tmaVar;
        } else if (i != 3) {
            view = i != 5 ? new sj5(viewGroup.getContext(), 1, 0, false) : new z54(viewGroup.getContext(), nm.M(12.0f));
        } else {
            bm5 bm5Var = new bm5(viewGroup.getContext(), yle.F6, 21, 8, false, null);
            bm5Var.setHeight(54);
            bm5Var.setText(fj6.M0(2131748852, null));
            view = bm5Var;
        }
        return new mg9(view);
    }
}
