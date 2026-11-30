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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ozb extends k99 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ rzb r;

    public ozb(rzb rzbVar) {
        this.r = rzbVar;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.b() >= this.f && na9Var.b() < this.h;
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

    @Override // r99
    public final int b() {
        return this.c;
    }

    @Override // r99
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

    @Override // r99
    public final void f() {
        E();
        super.f();
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        View view = na9Var.a;
        int i2 = this.e;
        rzb rzbVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(rzbVar.F);
        }
        if (d(i) == 4) {
            zd5 zd5Var = (zd5) view;
            TLRPC.Chat chat = (TLRPC.Chat) rzbVar.f.get(i - this.f);
            zd5Var.e(chat, chat.title, (String) rzbVar.h.get(i - this.f), i != this.h - 1);
            zd5Var.c(rzbVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            szb szbVar = new szb(context);
            ImageView imageView = new ImageView(context);
            int i2 = pqb.m9;
            nrb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            me4.w(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            szbVar.addView(textView, que.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            szbVar.a = textView2;
            nrb.X(textView2, pqb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            szbVar.addView(textView2, que.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(gl.M(12.0f));
            textPaint.setTypeface(gl.o());
            c81 c81Var = new c81(context, new Paint(1), textPaint);
            c81Var.setWillNotDraw(false);
            c81Var.addView(imageView, que.e(-2, -2, 1));
            szbVar.addView(c81Var, que.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(sc6.M0(2131743686, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            rzb rzbVar = this.r;
            rzbVar.y = szbVar;
            int i3 = rzbVar.H;
            rzbVar.y.setMessageText(i3 == 0 ? sc6.M0(2131743683, null) : i3 == 1 ? sc6.M0(2131743684, null) : sc6.M0(2131743685, null));
            z99 z99Var = new z99(-1, -2);
            ((ViewGroup.MarginLayoutParams) z99Var).bottomMargin = gl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) z99Var).topMargin = gl.M(23.0f);
            rzbVar.y.setLayoutParams(z99Var);
            view = szbVar;
        } else if (i == 2) {
            efa efaVar = new efa(viewGroup.getContext(), (ck9) null);
            Drawable W0 = pqb.W0(viewGroup.getContext(), R.drawable.greydivider, pqb.b7);
            int i4 = pqb.a7;
            ColorDrawable colorDrawable = new ColorDrawable(pqb.w0(null, i4, false));
            in2 in2Var = new in2(colorDrawable, W0);
            in2Var.x = true;
            efaVar.setBackground(in2Var);
            nrb.x(efaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = efaVar;
        } else if (i != 3) {
            view = i != 5 ? new zd5(viewGroup.getContext(), 1, 0, false) : new c34(viewGroup.getContext(), gl.M(12.0f));
        } else {
            kg5 kg5Var = new kg5(viewGroup.getContext(), pqb.L6, 21, 8, false, null);
            kg5Var.setHeight(54);
            kg5Var.setText(sc6.M0(2131748956, null));
            view = kg5Var;
        }
        return new v89(view);
    }
}
