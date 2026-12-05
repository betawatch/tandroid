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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class l4c extends sd9 {
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    public final /* synthetic */ o4c r;

    public l4c(o4c o4cVar) {
        this.r = o4cVar;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.b() >= this.f && ue9Var.b() < this.h;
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

    @Override // yd9
    public final int b() {
        return this.c;
    }

    @Override // yd9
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

    @Override // yd9
    public final void f() {
        E();
        super.f();
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        View view = ue9Var.a;
        int i2 = this.e;
        o4c o4cVar = this.r;
        if (i < i2 || i2 <= 0) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(o4cVar.F);
        }
        if (d(i) == 4) {
            dh5 dh5Var = (dh5) view;
            TLRPC.Chat chat = (TLRPC.Chat) o4cVar.f.get(i - this.f);
            dh5Var.e(chat, chat.title, (String) o4cVar.h.get(i - this.f), i != this.h - 1);
            dh5Var.c(o4cVar.x.contains(Long.valueOf(chat.id)), false);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i == 1) {
            Context context = viewGroup.getContext();
            p4c p4cVar = new p4c(context);
            ImageView imageView = new ImageView(context);
            int i2 = lvb.m9;
            jwb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(context);
            tg4.x(textView, i2, null, 1, 20.0f);
            textView.setGravity(17);
            p4cVar.addView(textView, j0f.d(-1, -2.0f, 51, 52.0f, 75.0f, 52.0f, 0.0f));
            TextView textView2 = new TextView(context);
            p4cVar.a = textView2;
            jwb.X(textView2, lvb.g9, null);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            p4cVar.addView(textView2, j0f.d(-1, -2.0f, 51, 36.0f, 110.0f, 36.0f, 0.0f));
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(pl.M(12.0f));
            textPaint.setTypeface(pl.o());
            b91 b91Var = new b91(context, new Paint(1), textPaint);
            b91Var.setWillNotDraw(false);
            b91Var.addView(imageView, j0f.e(-2, -2, 1));
            p4cVar.addView(b91Var, j0f.d(-2, -2.0f, 49, 0.0f, 12.0f, 0.0f, 6.0f));
            textView.setText(ag6.M0(2131743635, null));
            imageView.setImageResource(R.drawable.groups_limit1);
            o4c o4cVar = this.r;
            o4cVar.y = p4cVar;
            int i3 = o4cVar.H;
            o4cVar.y.setMessageText(i3 == 0 ? ag6.M0(2131743632, null) : i3 == 1 ? ag6.M0(2131743633, null) : ag6.M0(2131743634, null));
            ge9 ge9Var = new ge9(-1, -2);
            ((ViewGroup.MarginLayoutParams) ge9Var).bottomMargin = pl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) ge9Var).topMargin = pl.M(23.0f);
            o4cVar.y.setLayoutParams(ge9Var);
            view = p4cVar;
        } else if (i == 2) {
            mja mjaVar = new mja(viewGroup.getContext(), (io9) null);
            Drawable W0 = lvb.W0(viewGroup.getContext(), R.drawable.greydivider, lvb.b7);
            int i4 = lvb.a7;
            ColorDrawable colorDrawable = new ColorDrawable(lvb.w0(null, i4, false));
            qo2 qo2Var = new qo2(colorDrawable, W0);
            qo2Var.x = true;
            mjaVar.setBackground(qo2Var);
            jwb.x(mjaVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
            view = mjaVar;
        } else if (i != 3) {
            view = i != 5 ? new dh5(viewGroup.getContext(), 1, 0, false) : new x44(viewGroup.getContext(), pl.M(12.0f));
        } else {
            pj5 pj5Var = new pj5(viewGroup.getContext(), lvb.L6, 21, 8, false, null);
            pj5Var.setHeight(54);
            pj5Var.setText(ag6.M0(2131748956, null));
            view = pj5Var;
        }
        return new dd9(view);
    }
}
