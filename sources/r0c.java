// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r0c extends LinearLayout implements tqb {
    public final wqb a;
    public final df0 b;
    public final n86 c;
    public final n86 d;
    public int e;
    public int f;

    public r0c(Context context, wqb wqbVar) {
        super(context);
        this.e = 90;
        this.a = wqbVar;
        setOrientation(1);
        df0 df0Var = new df0(context);
        this.b = df0Var;
        df0Var.getImageReceiver().N(1);
        df0Var.getImageReceiver().M(1);
        df0Var.setOnClickListener(new ama(this, (byte) 24));
        addView(df0Var, dve.t(90, 90, 17, 0, 9, 0, 9));
        n86 n86Var = new n86(context, null);
        this.c = n86Var;
        n86Var.setTextSize(1, 20.0f);
        n86Var.setGravity(17);
        n86Var.setTypeface(hm.o());
        n86Var.setTextAlignment(4);
        addView(n86Var, dve.t(-1, -2, 17, 48, 0, 48, 10));
        n86 n86Var2 = new n86(context, null);
        this.d = n86Var2;
        n86Var2.setTextSize(1, 14.0f);
        n86Var2.setGravity(17);
        n86Var2.setTextAlignment(4);
        addView(n86Var2, dve.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        n86 n86Var = this.c;
        n86Var.setText(charSequence);
        n86Var.setVisibility(0);
        n86 n86Var2 = this.d;
        n86Var2.setText(charSequence2);
        n86Var2.setMaxWidth(ei5.a(charSequence2, n86Var2.getPaint()));
        n86Var2.requestLayout();
        updateColors();
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.Xc));
        hashSet.add(Integer.valueOf(brb.B6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            q49 q49Var = new q49(i, hm.L(90.0f), hm.L(90.0f));
            df0 df0Var = this.b;
            df0Var.setImageDrawable(q49Var);
            df0Var.getImageReceiver().M(2);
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
            df0 df0Var = this.b;
            df0Var.b();
            this.f = i;
            df0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        n86 n86Var = this.d;
        n86Var.setText(charSequence);
        n86Var.setMaxWidth(ei5.a(charSequence, n86Var.getPaint()));
        n86Var.requestLayout();
        updateColors();
    }

    @Override // tqb
    public final void updateColors() {
        int i = brb.G6;
        wqb wqbVar = this.a;
        int v0 = brb.v0(i, wqbVar);
        n86 n86Var = this.c;
        n86Var.setTextColor(v0);
        int i2 = brb.Xc;
        n86Var.setLinkTextColor(brb.v0(i2, wqbVar));
        if (n86Var.getVisibility() != 0) {
            i = brb.B6;
        }
        int v02 = brb.v0(i, wqbVar);
        n86 n86Var2 = this.d;
        n86Var2.setTextColor(v02);
        n86Var2.setLinkTextColor(brb.v0(i2, wqbVar));
        int i3 = this.e;
        this.b.setLayoutParams(dve.t(i3, i3, 17, 0, n86Var.getVisibility() == 0 ? 0 : 9, 0, 9));
    }
}
