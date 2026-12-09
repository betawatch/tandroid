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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m5c extends gf9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ p5c r;

    public m5c(p5c p5cVar) {
        this.r = p5cVar;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.b() >= this.f && ig9Var.b() < this.h;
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

    @Override // mf9
    public final int b() {
        return this.c;
    }

    @Override // mf9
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

    @Override // mf9
    public final void f() {
        E();
        super.f();
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        View view = ig9Var.a;
        int i2 = this.e;
        p5c p5cVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(p5cVar.F);
        }
        if (d(i) == 4) {
            ni5 ni5Var = (ni5) view;
            TLRPC.Chat chat = (TLRPC.Chat) p5cVar.f.get(i - this.f);
            ni5Var.e(chat, chat.title, (String) p5cVar.h.get(i - this.f), i != this.h - 1);
            ni5Var.c(p5cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            q5c q5cVar = new q5c(context);
            ImageView imageView = new ImageView(context);
            int i2 = nwb.m9;
            lxb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            bh4.w(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            q5cVar.addView(textView, k1f.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            q5cVar.a = textView2;
            lxb.X(textView2, nwb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            q5cVar.addView(textView2, k1f.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(bm.M(12.0f));
            textPaint.setTypeface(bm.o());
            m91 m91Var = new m91(context, new Paint(1), textPaint);
            m91Var.setWillNotDraw(false);
            m91Var.addView(imageView, k1f.e(-2, -2, 1));
            q5cVar.addView(m91Var, k1f.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(kh6.M0(2131743627, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            p5c p5cVar = this.r;
            p5cVar.y = q5cVar;
            int i3 = p5cVar.H;
            p5cVar.y.setMessageText(i3 == 0 ? kh6.M0(2131743624, null) : i3 == 1 ? kh6.M0(2131743625, null) : kh6.M0(2131743626, null));
            uf9 uf9Var = new uf9(-1, -2);
            ((ViewGroup.MarginLayoutParams) uf9Var).bottomMargin = bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) uf9Var).topMargin = bm.M(23.0f);
            p5cVar.y.setLayoutParams(uf9Var);
            view = q5cVar;
        } else if (i == 2) {
            ska skaVar = new ska(viewGroup.getContext(), (op9) null);
            Drawable X0 = nwb.X0(viewGroup.getContext(), R.drawable.greydivider, nwb.b7);
            int i4 = nwb.a7;
            ColorDrawable colorDrawable = new ColorDrawable(nwb.x0(null, i4, false));
            zo2 zo2Var = new zo2(colorDrawable, X0);
            zo2Var.x = true;
            skaVar.setBackground(zo2Var);
            lxb.x(skaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = skaVar;
        } else if (i != 3) {
            view = i != 5 ? new ni5(viewGroup.getContext(), 1, 0, false) : new f54(viewGroup.getContext(), bm.M(12.0f));
        } else {
            zk5 zk5Var = new zk5(viewGroup.getContext(), nwb.L6, 21, 8, false, null);
            zk5Var.setHeight(54);
            zk5Var.setText(kh6.M0(2131748948, null));
            view = zk5Var;
        }
        return new re9(view);
    }
}
