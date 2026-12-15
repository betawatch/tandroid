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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class i7c extends dg9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ l7c r;

    public i7c(l7c l7cVar) {
        this.r = l7cVar;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return fh9Var.b() >= this.f && fh9Var.b() < this.h;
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

    @Override // jg9
    public final int b() {
        return this.c;
    }

    @Override // jg9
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

    @Override // jg9
    public final void f() {
        E();
        super.f();
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        View view = fh9Var.a;
        int i2 = this.e;
        l7c l7cVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(l7cVar.F);
        }
        if (d(i) == 4) {
            kj5 kj5Var = (kj5) view;
            TLRPC.Chat chat = (TLRPC.Chat) l7cVar.f.get(i - this.f);
            kj5Var.e(chat, chat.title, (String) l7cVar.h.get(i - this.f), i != this.h - 1);
            kj5Var.c(l7cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            m7c m7cVar = new m7c(context);
            ImageView imageView = new ImageView(context);
            int i2 = eyb.g9;
            gzb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            zu2.s(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            m7cVar.addView(textView, j3f.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            m7cVar.a = textView2;
            gzb.X(textView2, eyb.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            m7cVar.addView(textView2, j3f.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(bm.M(12.0f));
            textPaint.setTypeface(bm.o());
            p91 p91Var = new p91(context, new Paint(1), textPaint);
            p91Var.setWillNotDraw(false);
            p91Var.addView(imageView, j3f.e(-2, -2, 1));
            m7cVar.addView(p91Var, j3f.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(ii6.M0(2131743597, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            l7c l7cVar = this.r;
            l7cVar.y = m7cVar;
            int i3 = l7cVar.H;
            l7cVar.y.setMessageText(i3 == 0 ? ii6.M0(2131743594, null) : i3 == 1 ? ii6.M0(2131743595, null) : ii6.M0(2131743596, null));
            rg9 rg9Var = new rg9(-1, -2);
            ((ViewGroup.MarginLayoutParams) rg9Var).bottomMargin = bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) rg9Var).topMargin = bm.M(23.0f);
            l7cVar.y.setLayoutParams(rg9Var);
            view = m7cVar;
        } else if (i == 2) {
            ama amaVar = new ama(viewGroup.getContext(), (qs9) null);
            Drawable W0 = eyb.W0(viewGroup.getContext(), R.drawable.greydivider, eyb.V6);
            int i4 = eyb.U6;
            ColorDrawable colorDrawable = new ColorDrawable(eyb.v0(null, i4, false));
            lp2 lp2Var = new lp2(colorDrawable, W0);
            lp2Var.x = true;
            amaVar.setBackground(lp2Var);
            gzb.x(amaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = amaVar;
        } else if (i != 3) {
            view = i != 5 ? new kj5(viewGroup.getContext(), 1, 0, false) : new u54(viewGroup.getContext(), bm.M(12.0f));
        } else {
            wl5 wl5Var = new wl5(viewGroup.getContext(), eyb.F6, 21, 8, false, null);
            wl5Var.setHeight(54);
            wl5Var.setText(ii6.M0(2131748931, null));
            view = wl5Var;
        }
        return new of9(view);
    }
}
