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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class q29 extends LinearLayout implements xue {
    public final /* synthetic */ byte a = 0;
    public final ave b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public q29(Activity activity, int i, long j, String str, ave aveVar) {
        super(activity);
        setOrientation(1);
        this.b = aveVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(pm.M(1.66f), 1.0f);
        textView.setGravity(17);
        byte b = 5;
        k27 k27Var = new k27(activity, b);
        this.d = k27Var;
        k27Var.setTextAlignment(4);
        k27Var.setGravity(17);
        k27Var.setTextSize(1, 12.0f);
        k27Var.setLineSpacing(pm.M(2.0f), 1.0f);
        k27Var.setGravity(1);
        p39 p39Var = new p39(activity);
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        p39Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        k27Var.setMaxWidth(pm.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            p39Var.setImageResource(R.drawable.large_greeting);
            textView.setText(md6.M0(2131742143, null));
            k27Var.setText(md6.M0(2131742144, null));
            k27Var.setMaxWidth(Math.min(pm.M(160.0f), yh5.a(k27Var.getText(), k27Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            p39Var.setImageResource(R.drawable.large_greeting);
            textView.setText(md6.M0(2131752708, null));
            k27Var.setText(md6.M0(2131752709, null));
            k27Var.setMaxWidth(Math.min(pm.M(160.0f), yh5.a(k27Var.getText(), k27Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            p39Var.setImageResource(R.drawable.large_away);
            textView.setText(md6.M0(2131752776, null));
            k27Var.setText(md6.M0(2131752777, null));
            k27Var.setMaxWidth(Math.min(pm.M(160.0f), yh5.a(k27Var.getText(), k27Var.getPaint())));
        } else {
            if (i == 5) {
                p39Var.setImageResource(R.drawable.large_quickreplies);
                o29 c = p29.f(yhf.w0).c(j);
                String str2 = c == null ? str : c.b;
                textView.setText(md6.M0(2131752610, null));
                k27Var.setMaxWidth(pm.M(208.0f));
                k27Var.setTextAlignment(2);
                k27Var.setGravity(3);
                k27Var.setText(pm.X2(md6.a0(null, null, 2131752612, str2)));
                k27Var.setPadding(pm.M(28.0f), 0, 0, 0);
                k27 k27Var2 = new k27(activity, b);
                this.e = k27Var2;
                k27Var2.setMaxWidth(pm.M(208.0f));
                k27Var2.setTextAlignment(2);
                k27Var2.setGravity(3);
                k27Var2.setTextSize(1, 13.0f);
                k27Var2.setText(pm.X2(md6.M0(2131752611, null)));
                k27Var2.setPadding(pm.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(p39Var, f2i.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, f2i.t(-2, -2, 49, 20, 0, 20, 6));
        addView(k27Var, f2i.t(-2, -2, 49, i3, 0, i3, ((k27) this.e) == null ? 19 : 9));
        View view = (k27) this.e;
        if (view != null) {
            addView(view, f2i.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                break;
            default:
                hashSet.add(Integer.valueOf(eve.A6));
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

    @Override // xue
    public final void updateColors() {
        byte b = this.a;
        TextView textView = this.e;
        TextView textView2 = this.c;
        ave aveVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                k27 k27Var = (k27) view;
                if (textView2 != null && k27Var != null) {
                    int i = eve.Tc;
                    textView2.setTextColor(eve.u0(i, aveVar));
                    k27Var.setTextColor(eve.u0(i, aveVar));
                    k27 k27Var2 = (k27) textView;
                    if (k27Var2 != null) {
                        k27Var2.setTextColor(eve.u0(i, aveVar));
                        break;
                    }
                }
                break;
            default:
                int i2 = eve.A6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(eve.u0(i2, aveVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(eve.u0(i2, aveVar));
                textView.setTextColor(eve.q1(0.75f, eve.u0(i2, aveVar)));
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public q29(Context context, uf9 uf9Var, ave aveVar) {
        super(context);
        this.b = aveVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, f2i.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, f2i.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), f2i.p(0, -2, 1.0f, jq7.D1));
        addView(textView2, f2i.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(uf9Var.a);
        textView.setText(uf9Var.b);
        textView2.setText((CharSequence) uf9Var.c.get(0));
        updateColors();
    }
}
