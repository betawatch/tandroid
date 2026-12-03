// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class o3c extends LinearLayout implements otb {
    public final rtb a;
    public final af0 b;
    public final ma6 c;
    public final ma6 d;
    public int e;
    public int f;

    public o3c(Context context, rtb rtbVar) {
        super(context);
        this.e = 90;
        this.a = rtbVar;
        setOrientation(1);
        af0 af0Var = new af0(context);
        this.b = af0Var;
        af0Var.getImageReceiver().N(1);
        af0Var.getImageReceiver().M(1);
        af0Var.setOnClickListener(new fya(this, (byte) 21));
        addView(af0Var, sye.t(90, 90, 17, 0, 9, 0, 9));
        ma6 ma6Var = new ma6(context, null);
        this.c = ma6Var;
        ma6Var.setTextSize(1, 20.0f);
        ma6Var.setGravity(17);
        ma6Var.setTypeface(ol.o());
        ma6Var.setTextAlignment(4);
        addView(ma6Var, sye.t(-1, -2, 17, 48, 0, 48, 10));
        ma6 ma6Var2 = new ma6(context, null);
        this.d = ma6Var2;
        ma6Var2.setTextSize(1, 14.0f);
        ma6Var2.setGravity(17);
        ma6Var2.setTextAlignment(4);
        addView(ma6Var2, sye.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        ma6 ma6Var = this.c;
        ma6Var.setText(charSequence);
        ma6Var.setVisibility(0);
        ma6 ma6Var2 = this.d;
        ma6Var2.setText(charSequence2);
        ma6Var2.setMaxWidth(ek5.a(charSequence2, ma6Var2.getPaint()));
        ma6Var2.requestLayout();
        updateColors();
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.Xc));
        hashSet.add(Integer.valueOf(wtb.B6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            k79 k79Var = new k79(i, ol.M(90.0f), ol.M(90.0f));
            af0 af0Var = this.b;
            af0Var.setImageDrawable(k79Var);
            af0Var.getImageReceiver().M(2);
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
            af0 af0Var = this.b;
            af0Var.b();
            this.f = i;
            af0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        ma6 ma6Var = this.d;
        ma6Var.setText(charSequence);
        ma6Var.setMaxWidth(ek5.a(charSequence, ma6Var.getPaint()));
        ma6Var.requestLayout();
        updateColors();
    }

    @Override // otb
    public final void updateColors() {
        int i = wtb.G6;
        rtb rtbVar = this.a;
        int v0 = wtb.v0(i, rtbVar);
        ma6 ma6Var = this.c;
        ma6Var.setTextColor(v0);
        int i2 = wtb.Xc;
        ma6Var.setLinkTextColor(wtb.v0(i2, rtbVar));
        if (ma6Var.getVisibility() != 0) {
            i = wtb.B6;
        }
        int v02 = wtb.v0(i, rtbVar);
        ma6 ma6Var2 = this.d;
        ma6Var2.setTextColor(v02);
        ma6Var2.setLinkTextColor(wtb.v0(i2, rtbVar));
        int i3 = this.e;
        this.b.setLayoutParams(sye.t(i3, i3, 17, 0, ma6Var.getVisibility() == 0 ? 0 : 9, 0, 9));
    }
}
