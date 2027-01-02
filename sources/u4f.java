// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u4f extends LinearLayout implements xue {
    public final ave a;
    public final vf0 b;
    public final x76 c;
    public final x76 d;
    public int e;
    public int f;

    public u4f(Context context, ave aveVar) {
        super(context);
        this.e = 90;
        this.a = aveVar;
        setOrientation(1);
        vf0 vf0Var = new vf0(context);
        this.b = vf0Var;
        vf0Var.getImageReceiver().M(1);
        vf0Var.getImageReceiver().L(1);
        vf0Var.setOnClickListener(new t4f(this, (byte) 0));
        addView(vf0Var, f2i.t(90, 90, 17, 0, 9, 0, 9));
        x76 x76Var = new x76(context, null);
        this.c = x76Var;
        x76Var.setTextSize(1, 20.0f);
        x76Var.setGravity(17);
        x76Var.setTypeface(pm.o());
        x76Var.setTextAlignment(4);
        addView(x76Var, f2i.t(-1, -2, 17, 48, 0, 48, 10));
        x76 x76Var2 = new x76(context, null);
        this.d = x76Var2;
        x76Var2.setTextSize(1, 14.0f);
        x76Var2.setGravity(17);
        x76Var2.setTextAlignment(4);
        addView(x76Var2, f2i.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        x76 x76Var = this.c;
        x76Var.setText(charSequence);
        x76Var.setVisibility(0);
        x76 x76Var2 = this.d;
        x76Var2.setText(charSequence2);
        x76Var2.setMaxWidth(yh5.a(charSequence2, x76Var2.getPaint()));
        x76Var2.requestLayout();
        updateColors();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.Rc));
        hashSet.add(Integer.valueOf(eve.v6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            n39 n39Var = new n39(i, pm.M(90.0f), pm.M(90.0f));
            vf0 vf0Var = this.b;
            vf0Var.setImageDrawable(n39Var);
            vf0Var.getImageReceiver().L(2);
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
            vf0 vf0Var = this.b;
            vf0Var.c();
            this.f = i;
            vf0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        x76 x76Var = this.d;
        x76Var.setText(charSequence);
        x76Var.setMaxWidth(yh5.a(charSequence, x76Var.getPaint()));
        x76Var.requestLayout();
        updateColors();
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.A6;
        ave aveVar = this.a;
        int u0 = eve.u0(i, aveVar);
        x76 x76Var = this.c;
        x76Var.setTextColor(u0);
        int i2 = eve.Rc;
        x76Var.setLinkTextColor(eve.u0(i2, aveVar));
        if (x76Var.getVisibility() != 0) {
            i = eve.v6;
        }
        int u02 = eve.u0(i, aveVar);
        x76 x76Var2 = this.d;
        x76Var2.setTextColor(u02);
        x76Var2.setLinkTextColor(eve.u0(i2, aveVar));
        int i3 = this.e;
        this.b.setLayoutParams(f2i.t(i3, i3, 17, 0, x76Var.getVisibility() == 0 ? 0 : 9, 0, 9));
    }
}
