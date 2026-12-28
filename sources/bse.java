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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bse extends jf9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ dse r;

    public bse(dse dseVar) {
        this.r = dseVar;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return kg9Var.b() >= this.f && kg9Var.b() < this.h;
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

    @Override // of9
    public final int b() {
        return this.c;
    }

    @Override // of9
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

    @Override // of9
    public final void f() {
        E();
        super.f();
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        View view = kg9Var.a;
        int i2 = this.e;
        dse dseVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(dseVar.I);
        }
        if (d(i) == 4) {
            qj5 qj5Var = (qj5) view;
            tub tubVar = (tub) dseVar.f.get(i - this.f);
            qj5Var.e(tubVar, tubVar.title, (String) dseVar.h.get(i - this.f), i != this.h - 1);
            qj5Var.c(dseVar.x.contains(Long.valueOf(tubVar.id)), false);
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            ese eseVar = new ese(context);
            ImageView imageView = new ImageView(context);
            int i2 = aje.g9;
            cke.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            rh4.w(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            eseVar.addView(textView, nqh.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            eseVar.a = textView2;
            cke.X(textView2, aje.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            eseVar.addView(textView2, nqh.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(nm.M(12.0f));
            textPaint.setTypeface(nm.o());
            u91 u91Var = new u91(context, new Paint(1), textPaint);
            u91Var.setWillNotDraw(false);
            u91Var.addView(imageView, nqh.e(-2, -2, 1));
            eseVar.addView(u91Var, nqh.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(ki6.M0(2131743488, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            dse dseVar = this.r;
            dseVar.y = eseVar;
            int i3 = dseVar.K;
            dseVar.y.setMessageText(i3 == 0 ? ki6.M0(2131743485, null) : i3 == 1 ? ki6.M0(2131743486, null) : ki6.M0(2131743487, null));
            wf9 wf9Var = new wf9(-1, -2);
            ((ViewGroup.MarginLayoutParams) wf9Var).bottomMargin = nm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) wf9Var).topMargin = nm.M(23.0f);
            dseVar.y.setLayoutParams(wf9Var);
            view = eseVar;
        } else if (i == 2) {
            yka ykaVar = new yka(viewGroup.getContext(), (g59) null);
            Drawable Y0 = aje.Y0(viewGroup.getContext(), R.drawable.greydivider, aje.V6);
            int i4 = aje.U6;
            ColorDrawable colorDrawable = new ColorDrawable(aje.v0(null, i4, false));
            vo2 vo2Var = new vo2(colorDrawable, Y0);
            vo2Var.x = true;
            ykaVar.setBackground(vo2Var);
            cke.x(ykaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = ykaVar;
        } else if (i != 3) {
            view = i != 5 ? new qj5(viewGroup.getContext(), 1, 0, false) : new y54(viewGroup.getContext(), nm.M(12.0f));
        } else {
            zl5 zl5Var = new zl5(viewGroup.getContext(), aje.F6, 21, 8, false, null);
            zl5Var.setHeight(54);
            zl5Var.setText(ki6.M0(2131748852, null));
            view = zl5Var;
        }
        return new ue9(view);
    }
}
