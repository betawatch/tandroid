// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class d69 extends LinearLayout implements tue {
    public final /* synthetic */ byte a = 0;
    public final wue b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public d69(Activity activity, int i, long j, String str, wue wueVar) {
        super(activity);
        setOrientation(1);
        this.b = wueVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(pm.M(1.66f), 1.0f);
        textView.setGravity(17);
        byte b = 5;
        s47 s47Var = new s47(activity, b);
        this.d = s47Var;
        s47Var.setTextAlignment(4);
        s47Var.setGravity(17);
        s47Var.setTextSize(1, 12.0f);
        s47Var.setLineSpacing(pm.M(2.0f), 1.0f);
        s47Var.setGravity(1);
        d79 d79Var = new d79(activity);
        d79Var.setScaleType(ImageView.ScaleType.CENTER);
        d79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        s47Var.setMaxWidth(pm.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            d79Var.setImageResource(R.drawable.large_greeting);
            textView.setText(rf6.M0(2131742205, null));
            s47Var.setText(rf6.M0(2131742206, null));
            s47Var.setMaxWidth(Math.min(pm.M(160.0f), wj5.a(s47Var.getText(), s47Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            d79Var.setImageResource(R.drawable.large_greeting);
            textView.setText(rf6.M0(2131752708, null));
            s47Var.setText(rf6.M0(2131752709, null));
            s47Var.setMaxWidth(Math.min(pm.M(160.0f), wj5.a(s47Var.getText(), s47Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            d79Var.setImageResource(R.drawable.large_away);
            textView.setText(rf6.M0(2131752776, null));
            s47Var.setText(rf6.M0(2131752777, null));
            s47Var.setMaxWidth(Math.min(pm.M(160.0f), wj5.a(s47Var.getText(), s47Var.getPaint())));
        } else {
            if (i == 5) {
                d79Var.setImageResource(R.drawable.large_quickreplies);
                b69 c = c69.f(zhf.w0).c(j);
                String str2 = c == null ? str : c.b;
                textView.setText(rf6.M0(2131752610, null));
                s47Var.setMaxWidth(pm.M(208.0f));
                s47Var.setTextAlignment(2);
                s47Var.setGravity(3);
                s47Var.setText(pm.X2(rf6.a0(null, null, 2131752612, str2)));
                s47Var.setPadding(pm.M(28.0f), 0, 0, 0);
                s47 s47Var2 = new s47(activity, b);
                this.e = s47Var2;
                s47Var2.setMaxWidth(pm.M(208.0f));
                s47Var2.setTextAlignment(2);
                s47Var2.setGravity(3);
                s47Var2.setTextSize(1, 13.0f);
                s47Var2.setText(pm.X2(rf6.M0(2131752611, null)));
                s47Var2.setPadding(pm.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(d79Var, g2i.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, g2i.t(-2, -2, 49, 20, 0, 20, 6));
        addView(s47Var, g2i.t(-2, -2, 49, i3, 0, i3, ((s47) this.e) == null ? 19 : 9));
        View view = (s47) this.e;
        if (view != null) {
            addView(view, g2i.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                break;
            default:
                hashSet.add(Integer.valueOf(ave.A6));
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // tue
    public final void updateColors() {
        byte b = this.a;
        TextView textView = this.e;
        TextView textView2 = this.c;
        wue wueVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                s47 s47Var = (s47) view;
                if (textView2 != null && s47Var != null) {
                    int i = ave.Tc;
                    textView2.setTextColor(ave.u0(i, wueVar));
                    s47Var.setTextColor(ave.u0(i, wueVar));
                    s47 s47Var2 = (s47) textView;
                    if (s47Var2 != null) {
                        s47Var2.setTextColor(ave.u0(i, wueVar));
                        break;
                    }
                }
                break;
            default:
                int i2 = ave.A6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(ave.u0(i2, wueVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(ave.u0(i2, wueVar));
                textView.setTextColor(ave.q1(0.75f, ave.u0(i2, wueVar)));
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public d69(Context context, rj9 rj9Var, wue wueVar) {
        super(context);
        this.b = wueVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, g2i.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, g2i.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), g2i.p(0, -2, 1.0f, ws7.D1));
        addView(textView2, g2i.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(rj9Var.a);
        textView.setText(rj9Var.b);
        textView2.setText((CharSequence) rj9Var.c.get(0));
        updateColors();
    }
}
