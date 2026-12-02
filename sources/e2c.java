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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class e2c extends tb9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ h2c r;

    public e2c(h2c h2cVar) {
        this.r = h2cVar;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.b() >= this.f && zc9Var.b() < this.h;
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

    @Override // cc9
    public final int b() {
        return this.c;
    }

    @Override // cc9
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

    @Override // cc9
    public final void f() {
        E();
        super.f();
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        View view = zc9Var.a;
        int i2 = this.e;
        h2c h2cVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(h2cVar.F);
        }
        if (d(i) == 4) {
            ag5 ag5Var = (ag5) view;
            TLRPC.Chat chat = (TLRPC.Chat) h2cVar.f.get(i - this.f);
            ag5Var.e(chat, chat.title, (String) h2cVar.h.get(i - this.f), i != this.h - 1);
            ag5Var.c(h2cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            i2c i2cVar = new i2c(context);
            ImageView imageView = new ImageView(context);
            int i2 = etb.m9;
            cub.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            nf4.x(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            i2cVar.addView(textView, vxe.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            i2cVar.a = textView2;
            cub.X(textView2, etb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            i2cVar.addView(textView2, vxe.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(gl.M(12.0f));
            textPaint.setTypeface(gl.o());
            o81 o81Var = new o81(context, new Paint(1), textPaint);
            o81Var.setWillNotDraw(false);
            o81Var.addView(imageView, vxe.e(-2, -2, 1));
            i2cVar.addView(o81Var, vxe.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(ue6.M0(2131743681, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            h2c h2cVar = this.r;
            h2cVar.y = i2cVar;
            int i3 = h2cVar.H;
            h2cVar.y.setMessageText(i3 == 0 ? ue6.M0(2131743678, null) : i3 == 1 ? ue6.M0(2131743679, null) : ue6.M0(2131743680, null));
            lc9 lc9Var = new lc9(-1, -2);
            ((ViewGroup.MarginLayoutParams) lc9Var).bottomMargin = gl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) lc9Var).topMargin = gl.M(23.0f);
            h2cVar.y.setLayoutParams(lc9Var);
            view = i2cVar;
        } else if (i == 2) {
            pha phaVar = new pha(viewGroup.getContext(), (nm9) null);
            Drawable W0 = etb.W0(viewGroup.getContext(), R.drawable.greydivider, etb.b7);
            int i4 = etb.a7;
            ColorDrawable colorDrawable = new ColorDrawable(etb.w0(null, i4, false));
            co2 co2Var = new co2(colorDrawable, W0);
            co2Var.x = true;
            phaVar.setBackground(co2Var);
            cub.x(phaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = phaVar;
        } else if (i != 3) {
            view = i != 5 ? new ag5(viewGroup.getContext(), 1, 0, false) : new b44(viewGroup.getContext(), gl.M(12.0f));
        } else {
            li5 li5Var = new li5(viewGroup.getContext(), etb.L6, 21, 8, false, null);
            li5Var.setHeight(54);
            li5Var.setText(ue6.M0(2131748956, null));
            view = li5Var;
        }
        return new eb9(view);
    }
}
