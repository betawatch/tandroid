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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class g5c extends xe9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ j5c r;

    public g5c(j5c j5cVar) {
        this.r = j5cVar;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.b() >= this.f && zf9Var.b() < this.h;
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

    @Override // df9
    public final int b() {
        return this.c;
    }

    @Override // df9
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

    @Override // df9
    public final void f() {
        E();
        super.f();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        View view = zf9Var.a;
        int i2 = this.e;
        j5c j5cVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(j5cVar.F);
        }
        if (d(i) == 4) {
            mi5 mi5Var = (mi5) view;
            TLRPC.Chat chat = (TLRPC.Chat) j5cVar.f.get(i - this.f);
            mi5Var.e(chat, chat.title, (String) j5cVar.h.get(i - this.f), i != this.h - 1);
            mi5Var.c(j5cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            k5c k5cVar = new k5c(context);
            ImageView imageView = new ImageView(context);
            int i2 = jwb.m9;
            hxb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            ah4.w(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            k5cVar.addView(textView, b1f.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            k5cVar.a = textView2;
            hxb.X(textView2, jwb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            k5cVar.addView(textView2, b1f.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(am.M(12.0f));
            textPaint.setTypeface(am.o());
            m91 m91Var = new m91(context, new Paint(1), textPaint);
            m91Var.setWillNotDraw(false);
            m91Var.addView(imageView, b1f.e(-2, -2, 1));
            k5cVar.addView(m91Var, b1f.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(jh6.M0(2131743613, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            j5c j5cVar = this.r;
            j5cVar.y = k5cVar;
            int i3 = j5cVar.H;
            j5cVar.y.setMessageText(i3 == 0 ? jh6.M0(2131743610, null) : i3 == 1 ? jh6.M0(2131743611, null) : jh6.M0(2131743612, null));
            lf9 lf9Var = new lf9(-1, -2);
            ((ViewGroup.MarginLayoutParams) lf9Var).bottomMargin = am.M(16.0f);
            ((ViewGroup.MarginLayoutParams) lf9Var).topMargin = am.M(23.0f);
            j5cVar.y.setLayoutParams(lf9Var);
            view = k5cVar;
        } else if (i == 2) {
            mka mkaVar = new mka(viewGroup.getContext(), (gp9) null);
            Drawable X0 = jwb.X0(viewGroup.getContext(), R.drawable.greydivider, jwb.b7);
            int i4 = jwb.a7;
            ColorDrawable colorDrawable = new ColorDrawable(jwb.x0(null, i4, false));
            zo2 zo2Var = new zo2(colorDrawable, X0);
            zo2Var.x = true;
            mkaVar.setBackground(zo2Var);
            hxb.x(mkaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = mkaVar;
        } else if (i != 3) {
            view = i != 5 ? new mi5(viewGroup.getContext(), 1, 0, false) : new d54(viewGroup.getContext(), am.M(12.0f));
        } else {
            yk5 yk5Var = new yk5(viewGroup.getContext(), jwb.L6, 21, 8, false, null);
            yk5Var.setHeight(54);
            yk5Var.setText(jh6.M0(2131748940, null));
            view = yk5Var;
        }
        return new ie9(view);
    }
}
