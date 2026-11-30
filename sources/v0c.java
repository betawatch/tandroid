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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v0c extends qa9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ y0c r;

    public v0c(y0c y0cVar) {
        this.r = y0cVar;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.b() >= this.f && ub9Var.b() < this.h;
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

    @Override // xa9
    public final int b() {
        return this.c;
    }

    @Override // xa9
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

    @Override // xa9
    public final void f() {
        E();
        super.f();
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        View view = ub9Var.a;
        int i2 = this.e;
        y0c y0cVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(y0cVar.F);
        }
        if (d(i) == 4) {
            df5 df5Var = (df5) view;
            TLRPC.Chat chat = (TLRPC.Chat) y0cVar.f.get(i - this.f);
            df5Var.e(chat, chat.title, (String) y0cVar.h.get(i - this.f), i != this.h - 1);
            df5Var.c(y0cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            z0c z0cVar = new z0c(context);
            ImageView imageView = new ImageView(context);
            int i2 = xrb.m9;
            vsb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            se4.x(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            z0cVar.addView(textView, rwe.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            z0cVar.a = textView2;
            vsb.X(textView2, xrb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            z0cVar.addView(textView2, rwe.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(hl.M(12.0f));
            textPaint.setTypeface(hl.o());
            c81 c81Var = new c81(context, new Paint(1), textPaint);
            c81Var.setWillNotDraw(false);
            c81Var.addView(imageView, rwe.e(-2, -2, 1));
            z0cVar.addView(c81Var, rwe.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(xd6.M0(2131743686, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            y0c y0cVar = this.r;
            y0cVar.y = z0cVar;
            int i3 = y0cVar.H;
            y0cVar.y.setMessageText(i3 == 0 ? xd6.M0(2131743683, null) : i3 == 1 ? xd6.M0(2131743684, null) : xd6.M0(2131743685, null));
            gb9 gb9Var = new gb9(-1, -2);
            ((ViewGroup.MarginLayoutParams) gb9Var).bottomMargin = hl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) gb9Var).topMargin = hl.M(23.0f);
            y0cVar.y.setLayoutParams(gb9Var);
            view = z0cVar;
        } else if (i == 2) {
            kga kgaVar = new kga(viewGroup.getContext(), (jl9) null);
            Drawable W0 = xrb.W0(viewGroup.getContext(), R.drawable.greydivider, xrb.b7);
            int i4 = xrb.a7;
            ColorDrawable colorDrawable = new ColorDrawable(xrb.w0(null, i4, false));
            jn2 jn2Var = new jn2(colorDrawable, W0);
            jn2Var.x = true;
            kgaVar.setBackground(jn2Var);
            vsb.x(kgaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = kgaVar;
        } else if (i != 3) {
            view = i != 5 ? new df5(viewGroup.getContext(), 1, 0, false) : new f34(viewGroup.getContext(), hl.M(12.0f));
        } else {
            oh5 oh5Var = new oh5(viewGroup.getContext(), xrb.L6, 21, 8, false, null);
            oh5Var.setHeight(54);
            oh5Var.setText(xd6.M0(2131748956, null));
            view = oh5Var;
        }
        return new ba9(view);
    }
}
