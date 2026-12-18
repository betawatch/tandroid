// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jgc extends LinearLayout implements c6c {
    public final f6c a;
    public final xf0 b;
    public final mi6 c;
    public final mi6 d;
    public int e;
    public int f;

    public jgc(Context context, f6c f6cVar) {
        super(context);
        this.e = 90;
        this.a = f6cVar;
        setOrientation(1);
        xf0 xf0Var = new xf0(context);
        this.b = xf0Var;
        xf0Var.getImageReceiver().M(1);
        xf0Var.getImageReceiver().L(1);
        xf0Var.setOnClickListener(new wya(this, (byte) 26));
        addView(xf0Var, zdf.t(90, 90, 17, 0, 9, 0, 9));
        mi6 mi6Var = new mi6(context, null);
        this.c = mi6Var;
        mi6Var.setTextSize(1, 20.0f);
        mi6Var.setGravity(17);
        mi6Var.setTypeface(cm.o());
        mi6Var.setTextAlignment(4);
        addView(mi6Var, zdf.t(-1, -2, 17, 48, 0, 48, 10));
        mi6 mi6Var2 = new mi6(context, null);
        this.d = mi6Var2;
        mi6Var2.setTextSize(1, 14.0f);
        mi6Var2.setGravity(17);
        mi6Var2.setTextAlignment(4);
        addView(mi6Var2, zdf.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        mi6 mi6Var = this.c;
        mi6Var.setText(charSequence);
        mi6Var.setVisibility(0);
        mi6 mi6Var2 = this.d;
        mi6Var2.setText(charSequence2);
        mi6Var2.setMaxWidth(pr5.a(charSequence2, mi6Var2.getPaint()));
        mi6Var2.requestLayout();
        updateColors();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.Rc));
        hashSet.add(Integer.valueOf(j6c.v6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            bi9 bi9Var = new bi9(i, cm.M(90.0f), cm.M(90.0f));
            xf0 xf0Var = this.b;
            xf0Var.setImageDrawable(bi9Var);
            xf0Var.getImageReceiver().L(2);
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
            xf0 xf0Var = this.b;
            xf0Var.c();
            this.f = i;
            xf0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        mi6 mi6Var = this.d;
        mi6Var.setText(charSequence);
        mi6Var.setMaxWidth(pr5.a(charSequence, mi6Var.getPaint()));
        mi6Var.requestLayout();
        updateColors();
    }

    @Override // c6c
    public final void updateColors() {
        int i = j6c.A6;
        f6c f6cVar = this.a;
        int u0 = j6c.u0(i, f6cVar);
        mi6 mi6Var = this.c;
        mi6Var.setTextColor(u0);
        int i2 = j6c.Rc;
        mi6Var.setLinkTextColor(j6c.u0(i2, f6cVar));
        if (mi6Var.getVisibility() != 0) {
            i = j6c.v6;
        }
        int u02 = j6c.u0(i, f6cVar);
        mi6 mi6Var2 = this.d;
        mi6Var2.setTextColor(u02);
        mi6Var2.setLinkTextColor(j6c.u0(i2, f6cVar));
        int i3 = this.e;
        this.b.setLayoutParams(zdf.t(i3, i3, 17, 0, mi6Var.getVisibility() == 0 ? 0 : 9, 0, 9));
    }
}
