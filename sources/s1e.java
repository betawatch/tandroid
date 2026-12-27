// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class s1e extends LinearLayout implements hrd {
    public final krd a;
    public final vg0 b;
    public final pj6 c;
    public final pj6 d;
    public int e;
    public int f;

    public s1e(Context context, krd krdVar) {
        super(context);
        this.e = 90;
        this.a = krdVar;
        setOrientation(1);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.getImageReceiver().M(1);
        vg0Var.getImageReceiver().L(1);
        vg0Var.setOnClickListener(new nta(this, (byte) 29));
        addView(vg0Var, tzg.t(90, 90, 17, 0, 9, 0, 9));
        pj6 pj6Var = new pj6(context, null);
        this.c = pj6Var;
        pj6Var.setTextSize(1, 20.0f);
        pj6Var.setGravity(17);
        pj6Var.setTypeface(an.o());
        pj6Var.setTextAlignment(4);
        addView(pj6Var, tzg.t(-1, -2, 17, 48, 0, 48, 10));
        pj6 pj6Var2 = new pj6(context, null);
        this.d = pj6Var2;
        pj6Var2.setTextSize(1, 14.0f);
        pj6Var2.setGravity(17);
        pj6Var2.setTextAlignment(4);
        addView(pj6Var2, tzg.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        pj6 pj6Var = this.c;
        pj6Var.setText(charSequence);
        pj6Var.setVisibility(0);
        pj6 pj6Var2 = this.d;
        pj6Var2.setText(charSequence2);
        pj6Var2.setMaxWidth(ns5.a(charSequence2, pj6Var2.getPaint()));
        pj6Var2.requestLayout();
        updateColors();
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.Rc));
        hashSet.add(Integer.valueOf(ord.v6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            qj9 qj9Var = new qj9(i, an.M(90.0f), an.M(90.0f));
            vg0 vg0Var = this.b;
            vg0Var.setImageDrawable(qj9Var);
            vg0Var.getImageReceiver().L(2);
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
            vg0 vg0Var = this.b;
            vg0Var.c();
            this.f = i;
            vg0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        pj6 pj6Var = this.d;
        pj6Var.setText(charSequence);
        pj6Var.setMaxWidth(ns5.a(charSequence, pj6Var.getPaint()));
        pj6Var.requestLayout();
        updateColors();
    }

    @Override // hrd
    public final void updateColors() {
        int i = ord.A6;
        krd krdVar = this.a;
        int u0 = ord.u0(i, krdVar);
        pj6 pj6Var = this.c;
        pj6Var.setTextColor(u0);
        int i2 = ord.Rc;
        pj6Var.setLinkTextColor(ord.u0(i2, krdVar));
        if (pj6Var.getVisibility() != 0) {
            i = ord.v6;
        }
        int u02 = ord.u0(i, krdVar);
        pj6 pj6Var2 = this.d;
        pj6Var2.setTextColor(u02);
        pj6Var2.setLinkTextColor(ord.u0(i2, krdVar));
        int i3 = this.e;
        this.b.setLayoutParams(tzg.t(i3, i3, 17, 0, pj6Var.getVisibility() == 0 ? 0 : 9, 0, 9));
    }
}
