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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s4c extends be9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ v4c r;

    public s4c(v4c v4cVar) {
        this.r = v4cVar;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.b() >= this.f && ef9Var.b() < this.h;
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

    @Override // ie9
    public final int b() {
        return this.c;
    }

    @Override // ie9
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

    @Override // ie9
    public final void f() {
        E();
        super.f();
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        View view = ef9Var.a;
        int i2 = this.e;
        v4c v4cVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(v4cVar.F);
        }
        if (d(i) == 4) {
            jh5 jh5Var = (jh5) view;
            TLRPC.Chat chat = (TLRPC.Chat) v4cVar.f.get(i - this.f);
            jh5Var.e(chat, chat.title, (String) v4cVar.h.get(i - this.f), i != this.h - 1);
            jh5Var.c(v4cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            w4c w4cVar = new w4c(context);
            ImageView imageView = new ImageView(context);
            int i2 = svb.m9;
            qwb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            xg4.w(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            w4cVar.addView(textView, n0f.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            w4cVar.a = textView2;
            qwb.X(textView2, svb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            w4cVar.addView(textView2, n0f.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(ul.M(12.0f));
            textPaint.setTypeface(ul.o());
            g91 g91Var = new g91(context, new Paint(1), textPaint);
            g91Var.setWillNotDraw(false);
            g91Var.addView(imageView, n0f.e(-2, -2, 1));
            w4cVar.addView(g91Var, n0f.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(fg6.M0(2131743636, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            v4c v4cVar = this.r;
            v4cVar.y = w4cVar;
            int i3 = v4cVar.H;
            v4cVar.y.setMessageText(i3 == 0 ? fg6.M0(2131743633, null) : i3 == 1 ? fg6.M0(2131743634, null) : fg6.M0(2131743635, null));
            qe9 qe9Var = new qe9(-1, -2);
            ((ViewGroup.MarginLayoutParams) qe9Var).bottomMargin = ul.M(16.0f);
            ((ViewGroup.MarginLayoutParams) qe9Var).topMargin = ul.M(23.0f);
            v4cVar.y.setLayoutParams(qe9Var);
            view = w4cVar;
        } else if (i == 2) {
            xja xjaVar = new xja(viewGroup.getContext(), (to9) null);
            Drawable X0 = svb.X0(viewGroup.getContext(), R.drawable.greydivider, svb.b7);
            int i4 = svb.a7;
            ColorDrawable colorDrawable = new ColorDrawable(svb.x0(null, i4, false));
            uo2 uo2Var = new uo2(colorDrawable, X0);
            uo2Var.x = true;
            xjaVar.setBackground(uo2Var);
            qwb.x(xjaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = xjaVar;
        } else if (i != 3) {
            view = i != 5 ? new jh5(viewGroup.getContext(), 1, 0, false) : new b54(viewGroup.getContext(), ul.M(12.0f));
        } else {
            vj5 vj5Var = new vj5(viewGroup.getContext(), svb.L6, 21, 8, false, null);
            vj5Var.setHeight(54);
            vj5Var.setText(fg6.M0(2131748957, null));
            view = vj5Var;
        }
        return new md9(view);
    }
}
