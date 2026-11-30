// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g0c extends LinearLayout implements hqb {
    public final kqb a;
    public final de0 b;
    public final s76 c;
    public final s76 d;
    public int e;
    public int f;

    public g0c(Context context, kqb kqbVar) {
        super(context);
        this.e = 90;
        this.a = kqbVar;
        setOrientation(1);
        de0 de0Var = new de0(context);
        this.b = de0Var;
        de0Var.getImageReceiver().N(1);
        de0Var.getImageReceiver().M(1);
        de0Var.setOnClickListener(new ava(this, (byte) 21));
        addView(de0Var, que.t(90, 90, 17, 0, 9, 0, 9));
        s76 s76Var = new s76(context, null);
        this.c = s76Var;
        s76Var.setTextSize(1, 20.0f);
        s76Var.setGravity(17);
        s76Var.setTypeface(gl.o());
        s76Var.setTextAlignment(4);
        addView(s76Var, que.t(-1, -2, 17, 48, 0, 48, 10));
        s76 s76Var2 = new s76(context, null);
        this.d = s76Var2;
        s76Var2.setTextSize(1, 14.0f);
        s76Var2.setGravity(17);
        s76Var2.setTextAlignment(4);
        addView(s76Var2, que.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        s76 s76Var = this.c;
        s76Var.setText(charSequence);
        s76Var.setVisibility(0);
        s76 s76Var2 = this.d;
        s76Var2.setText(charSequence2);
        s76Var2.setMaxWidth(jh5.a(charSequence2, s76Var2.getPaint()));
        s76Var2.requestLayout();
        updateColors();
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.Xc));
        hashSet.add(Integer.valueOf(pqb.B6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            j49 j49Var = new j49(i, gl.M(90.0f), gl.M(90.0f));
            de0 de0Var = this.b;
            de0Var.setImageDrawable(j49Var);
            de0Var.getImageReceiver().M(2);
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
            de0 de0Var = this.b;
            de0Var.b();
            this.f = i;
            de0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        s76 s76Var = this.d;
        s76Var.setText(charSequence);
        s76Var.setMaxWidth(jh5.a(charSequence, s76Var.getPaint()));
        s76Var.requestLayout();
        updateColors();
    }

    @Override // hqb
    public final void updateColors() {
        int i = pqb.G6;
        kqb kqbVar = this.a;
        int v0 = pqb.v0(i, kqbVar);
        s76 s76Var = this.c;
        s76Var.setTextColor(v0);
        int i2 = pqb.Xc;
        s76Var.setLinkTextColor(pqb.v0(i2, kqbVar));
        if (s76Var.getVisibility() != 0) {
            i = pqb.B6;
        }
        int v02 = pqb.v0(i, kqbVar);
        s76 s76Var2 = this.d;
        s76Var2.setTextColor(v02);
        s76Var2.setLinkTextColor(pqb.v0(i2, kqbVar));
        int i3 = this.e;
        this.b.setLayoutParams(que.t(i3, i3, 17, 0, s76Var.getVisibility() == 0 ? 0 : 9, 0, 9));
    }
}
