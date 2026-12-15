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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class k7c extends fg9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ n7c r;

    public k7c(n7c n7cVar) {
        this.r = n7cVar;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.b() >= this.f && hh9Var.b() < this.h;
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

    @Override // lg9
    public final int b() {
        return this.c;
    }

    @Override // lg9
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

    @Override // lg9
    public final void f() {
        E();
        super.f();
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        View view = hh9Var.a;
        int i2 = this.e;
        n7c n7cVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(n7cVar.F);
        }
        if (d(i) == 4) {
            mj5 mj5Var = (mj5) view;
            TLRPC.Chat chat = (TLRPC.Chat) n7cVar.f.get(i - this.f);
            mj5Var.e(chat, chat.title, (String) n7cVar.h.get(i - this.f), i != this.h - 1);
            mj5Var.c(n7cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            o7c o7cVar = new o7c(context);
            ImageView imageView = new ImageView(context);
            int i2 = gyb.g9;
            izb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            zu2.s(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            o7cVar.addView(textView, l3f.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            o7cVar.a = textView2;
            izb.X(textView2, gyb.a9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            o7cVar.addView(textView2, l3f.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(bm.M(12.0f));
            textPaint.setTypeface(bm.o());
            p91 p91Var = new p91(context, new Paint(1), textPaint);
            p91Var.setWillNotDraw(false);
            p91Var.addView(imageView, l3f.e(-2, -2, 1));
            o7cVar.addView(p91Var, l3f.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(ki6.M0(2131743597, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            n7c n7cVar = this.r;
            n7cVar.y = o7cVar;
            int i3 = n7cVar.H;
            n7cVar.y.setMessageText(i3 == 0 ? ki6.M0(2131743594, null) : i3 == 1 ? ki6.M0(2131743595, null) : ki6.M0(2131743596, null));
            tg9 tg9Var = new tg9(-1, -2);
            ((ViewGroup.MarginLayoutParams) tg9Var).bottomMargin = bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) tg9Var).topMargin = bm.M(23.0f);
            n7cVar.y.setLayoutParams(tg9Var);
            view = o7cVar;
        } else if (i == 2) {
            cma cmaVar = new cma(viewGroup.getContext(), (ss9) null);
            Drawable W0 = gyb.W0(viewGroup.getContext(), R.drawable.greydivider, gyb.V6);
            int i4 = gyb.U6;
            ColorDrawable colorDrawable = new ColorDrawable(gyb.v0(null, i4, false));
            lp2 lp2Var = new lp2(colorDrawable, W0);
            lp2Var.x = true;
            cmaVar.setBackground(lp2Var);
            izb.x(cmaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = cmaVar;
        } else if (i != 3) {
            view = i != 5 ? new mj5(viewGroup.getContext(), 1, 0, false) : new u54(viewGroup.getContext(), bm.M(12.0f));
        } else {
            yl5 yl5Var = new yl5(viewGroup.getContext(), gyb.F6, 21, 8, false, null);
            yl5Var.setHeight(54);
            yl5Var.setText(ki6.M0(2131748931, null));
            view = yl5Var;
        }
        return new qf9(view);
    }
}
