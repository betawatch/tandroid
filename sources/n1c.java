// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n1c extends LinearLayout implements qrb {
    public final trb a;
    public final de0 b;
    public final v86 c;
    public final v86 d;
    public int e;
    public int f;

    public n1c(Context context, trb trbVar) {
        super(context);
        this.e = 90;
        this.a = trbVar;
        setOrientation(1);
        de0 de0Var = new de0(context);
        this.b = de0Var;
        de0Var.getImageReceiver().N(1);
        de0Var.getImageReceiver().M(1);
        de0Var.setOnClickListener(new iwa(this, (byte) 21));
        addView(de0Var, rwe.t(90, 90, 17, 0, 9, 0, 9));
        v86 v86Var = new v86(context, null);
        this.c = v86Var;
        v86Var.setTextSize(1, 20.0f);
        v86Var.setGravity(17);
        v86Var.setTypeface(hl.o());
        v86Var.setTextAlignment(4);
        addView(v86Var, rwe.t(-1, -2, 17, 48, 0, 48, 10));
        v86 v86Var2 = new v86(context, null);
        this.d = v86Var2;
        v86Var2.setTextSize(1, 14.0f);
        v86Var2.setGravity(17);
        v86Var2.setTextAlignment(4);
        addView(v86Var2, rwe.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        v86 v86Var = this.c;
        v86Var.setText(charSequence);
        v86Var.setVisibility(0);
        v86 v86Var2 = this.d;
        v86Var2.setText(charSequence2);
        v86Var2.setMaxWidth(ni5.a(charSequence2, v86Var2.getPaint()));
        v86Var2.requestLayout();
        updateColors();
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.Xc));
        hashSet.add(Integer.valueOf(xrb.B6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            p59 p59Var = new p59(i, hl.M(90.0f), hl.M(90.0f));
            de0 de0Var = this.b;
            de0Var.setImageDrawable(p59Var);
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
        v86 v86Var = this.d;
        v86Var.setText(charSequence);
        v86Var.setMaxWidth(ni5.a(charSequence, v86Var.getPaint()));
        v86Var.requestLayout();
        updateColors();
    }

    @Override // qrb
    public final void updateColors() {
        int i = xrb.G6;
        trb trbVar = this.a;
        int v0 = xrb.v0(i, trbVar);
        v86 v86Var = this.c;
        v86Var.setTextColor(v0);
        int i2 = xrb.Xc;
        v86Var.setLinkTextColor(xrb.v0(i2, trbVar));
        if (v86Var.getVisibility() != 0) {
            i = xrb.B6;
        }
        int v02 = xrb.v0(i, trbVar);
        v86 v86Var2 = this.d;
        v86Var2.setTextColor(v02);
        v86Var2.setLinkTextColor(xrb.v0(i2, trbVar));
        int i3 = this.e;
        this.b.setLayoutParams(rwe.t(i3, i3, 17, 0, v86Var.getVisibility() == 0 ? 0 : 9, 0, 9));
    }
}
