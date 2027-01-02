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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c4f extends z79 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ e4f r;

    public c4f(e4f e4fVar) {
        this.r = e4fVar;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return z89Var.b() >= this.f && z89Var.b() < this.h;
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

    @Override // d89
    public final int b() {
        return this.c;
    }

    @Override // d89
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

    @Override // d89
    public final void f() {
        E();
        super.f();
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        View view = z89Var.a;
        int i2 = this.e;
        e4f e4fVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(e4fVar.I);
        }
        if (d(i) == 4) {
            xe5 xe5Var = (xe5) view;
            jlb jlbVar = (jlb) e4fVar.f.get(i - this.f);
            xe5Var.e(jlbVar, jlbVar.title, (String) e4fVar.h.get(i - this.f), i != this.h - 1);
            xe5Var.c(e4fVar.x.contains(Long.valueOf(jlbVar.id)), false);
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            f4f f4fVar = new f4f(context);
            ImageView imageView = new ImageView(context);
            int i2 = eve.g9;
            fwe.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            vd4.x(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            f4fVar.addView(textView, f2i.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            f4fVar.a = textView2;
            fwe.X(textView2, eve.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            f4fVar.addView(textView2, f2i.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(pm.M(12.0f));
            textPaint.setTypeface(pm.o());
            a10 a10Var = new a10(context, new Paint(1), textPaint);
            a10Var.setWillNotDraw(false);
            a10Var.addView(imageView, f2i.e(-2, -2, 1));
            f4fVar.addView(a10Var, f2i.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(md6.M0(2131743390, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            e4f e4fVar = this.r;
            e4fVar.y = f4fVar;
            int i3 = e4fVar.K;
            e4fVar.y.setMessageText(i3 == 0 ? md6.M0(2131743387, null) : i3 == 1 ? md6.M0(2131743388, null) : md6.M0(2131743389, null));
            l89 l89Var = new l89(-1, -2);
            ((ViewGroup.MarginLayoutParams) l89Var).bottomMargin = pm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) l89Var).topMargin = pm.M(23.0f);
            e4fVar.y.setLayoutParams(l89Var);
            view = f4fVar;
        } else if (i == 2) {
            uba ubaVar = new uba(viewGroup.getContext(), (s98) null);
            Drawable Y0 = eve.Y0(viewGroup.getContext(), R.drawable.greydivider, eve.V6);
            int i4 = eve.U6;
            ColorDrawable colorDrawable = new ColorDrawable(eve.v0(null, i4, false));
            mm2 mm2Var = new mm2(colorDrawable, Y0);
            mm2Var.x = true;
            ubaVar.setBackground(mm2Var);
            fwe.x(ubaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = ubaVar;
        } else if (i != 3) {
            view = i != 5 ? new xe5(viewGroup.getContext(), 1, 0, false) : new i24(viewGroup.getContext(), pm.M(12.0f));
        } else {
            bh5 bh5Var = new bh5(viewGroup.getContext(), eve.F6, 21, 8, false, null);
            bh5Var.setHeight(54);
            bh5Var.setText(md6.M0(2131748852, null));
            view = bh5Var;
        }
        return new k79(view);
    }
}
