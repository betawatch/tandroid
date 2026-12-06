// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class k5c extends LinearLayout implements kvb {
    public final nvb a;
    public final gf0 b;
    public final db6 c;
    public final db6 d;
    public int e;
    public int f;

    public k5c(Context context, nvb nvbVar) {
        super(context);
        this.e = 90;
        this.a = nvbVar;
        setOrientation(1);
        gf0 gf0Var = new gf0(context);
        this.b = gf0Var;
        gf0Var.getImageReceiver().N(1);
        gf0Var.getImageReceiver().M(1);
        gf0Var.setOnClickListener(new mya(this, (byte) 22));
        addView(gf0Var, n0f.t(90, 90, 17, 0, 9, 0, 9));
        db6 db6Var = new db6(context, null);
        this.c = db6Var;
        db6Var.setTextSize(1, 20.0f);
        db6Var.setGravity(17);
        db6Var.setTypeface(ul.o());
        db6Var.setTextAlignment(4);
        addView(db6Var, n0f.t(-1, -2, 17, 48, 0, 48, 10));
        db6 db6Var2 = new db6(context, null);
        this.d = db6Var2;
        db6Var2.setTextSize(1, 14.0f);
        db6Var2.setGravity(17);
        db6Var2.setTextAlignment(4);
        addView(db6Var2, n0f.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        db6 db6Var = this.c;
        db6Var.setText(charSequence);
        db6Var.setVisibility(0);
        db6 db6Var2 = this.d;
        db6Var2.setText(charSequence2);
        db6Var2.setMaxWidth(uk5.a(charSequence2, db6Var2.getPaint()));
        db6Var2.requestLayout();
        updateColors();
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.Xc));
        hashSet.add(Integer.valueOf(svb.B6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            d99 d99Var = new d99(i, ul.M(90.0f), ul.M(90.0f));
            gf0 gf0Var = this.b;
            gf0Var.setImageDrawable(d99Var);
            gf0Var.getImageReceiver().M(2);
        }
    }

    public void setEmojiSize(int i) {
        if (this.e != i) {
            this.e = i;
            updateColors();
        }
    }

    public void setEmojiStatic(int i) {
        if (this.f != i) {
            gf0 gf0Var = this.b;
            gf0Var.c();
            this.f = i;
            gf0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        db6 db6Var = this.d;
        db6Var.setText(charSequence);
        db6Var.setMaxWidth(uk5.a(charSequence, db6Var.getPaint()));
        db6Var.requestLayout();
        updateColors();
    }

    @Override // kvb
    public final void updateColors() {
        int i = svb.G6;
        nvb nvbVar = this.a;
        int w0 = svb.w0(i, nvbVar);
        db6 db6Var = this.c;
        db6Var.setTextColor(w0);
        int i2 = svb.Xc;
        db6Var.setLinkTextColor(svb.w0(i2, nvbVar));
        if (db6Var.getVisibility() != 0) {
            i = svb.B6;
        }
        int w02 = svb.w0(i, nvbVar);
        db6 db6Var2 = this.d;
        db6Var2.setTextColor(w02);
        db6Var2.setLinkTextColor(svb.w0(i2, nvbVar));
        int i3 = this.e;
        this.b.setLayoutParams(n0f.t(i3, i3, 17, 0, db6Var.getVisibility() == 0 ? 0 : 9, 0, 9));
    }
}
