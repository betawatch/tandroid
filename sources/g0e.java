// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g0e extends LinearLayout implements ypd {
    public final bqd a;
    public final vg0 b;
    public final nj6 c;
    public final nj6 d;
    public int e;
    public int f;

    public g0e(Context context, bqd bqdVar) {
        super(context);
        this.e = 90;
        this.a = bqdVar;
        setOrientation(1);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.getImageReceiver().M(1);
        vg0Var.getImageReceiver().L(1);
        vg0Var.setOnClickListener(new nsa(this, (byte) 29));
        addView(vg0Var, hyg.t(90, 90, 17, 0, 9, 0, 9));
        nj6 nj6Var = new nj6(context, null);
        this.c = nj6Var;
        nj6Var.setTextSize(1, 20.0f);
        nj6Var.setGravity(17);
        nj6Var.setTypeface(an.o());
        nj6Var.setTextAlignment(4);
        addView(nj6Var, hyg.t(-1, -2, 17, 48, 0, 48, 10));
        nj6 nj6Var2 = new nj6(context, null);
        this.d = nj6Var2;
        nj6Var2.setTextSize(1, 14.0f);
        nj6Var2.setGravity(17);
        nj6Var2.setTextAlignment(4);
        addView(nj6Var2, hyg.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        nj6 nj6Var = this.c;
        nj6Var.setText(charSequence);
        nj6Var.setVisibility(0);
        nj6 nj6Var2 = this.d;
        nj6Var2.setText(charSequence2);
        nj6Var2.setMaxWidth(ls5.a(charSequence2, nj6Var2.getPaint()));
        nj6Var2.requestLayout();
        updateColors();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.Rc));
        hashSet.add(Integer.valueOf(fqd.v6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            qi9 qi9Var = new qi9(i, an.M(90.0f), an.M(90.0f));
            vg0 vg0Var = this.b;
            vg0Var.setImageDrawable(qi9Var);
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
        nj6 nj6Var = this.d;
        nj6Var.setText(charSequence);
        nj6Var.setMaxWidth(ls5.a(charSequence, nj6Var.getPaint()));
        nj6Var.requestLayout();
        updateColors();
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.A6;
        bqd bqdVar = this.a;
        int u0 = fqd.u0(i, bqdVar);
        nj6 nj6Var = this.c;
        nj6Var.setTextColor(u0);
        int i2 = fqd.Rc;
        nj6Var.setLinkTextColor(fqd.u0(i2, bqdVar));
        if (nj6Var.getVisibility() != 0) {
            i = fqd.v6;
        }
        int u02 = fqd.u0(i, bqdVar);
        nj6 nj6Var2 = this.d;
        nj6Var2.setTextColor(u02);
        nj6Var2.setLinkTextColor(fqd.u0(i2, bqdVar));
        int i3 = this.e;
        this.b.setLayoutParams(hyg.t(i3, i3, 17, 0, nj6Var.getVisibility() == 0 ? 0 : 9, 0, 9));
    }
}
