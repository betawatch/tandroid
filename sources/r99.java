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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class r99 extends LinearLayout implements tie {
    public final /* synthetic */ byte a = 0;
    public final wie b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public r99(Activity activity, int i, long j, String str, wie wieVar) {
        super(activity);
        setOrientation(1);
        this.b = wieVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(nm.M(1.66f), 1.0f);
        textView.setGravity(17);
        byte b = 5;
        l77 l77Var = new l77(activity, b);
        this.d = l77Var;
        l77Var.setTextAlignment(4);
        l77Var.setGravity(17);
        l77Var.setTextSize(1, 12.0f);
        l77Var.setLineSpacing(nm.M(2.0f), 1.0f);
        l77Var.setGravity(1);
        sa9 sa9Var = new sa9(activity);
        sa9Var.setScaleType(ImageView.ScaleType.CENTER);
        sa9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        l77Var.setMaxWidth(nm.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            sa9Var.setImageResource(R.drawable.large_greeting);
            textView.setText(ki6.M0(2131742242, null));
            l77Var.setText(ki6.M0(2131742243, null));
            l77Var.setMaxWidth(Math.min(nm.M(160.0f), ym5.a(l77Var.getText(), l77Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            sa9Var.setImageResource(R.drawable.large_greeting);
            textView.setText(ki6.M0(2131752708, null));
            l77Var.setText(ki6.M0(2131752709, null));
            l77Var.setMaxWidth(Math.min(nm.M(160.0f), ym5.a(l77Var.getText(), l77Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            sa9Var.setImageResource(R.drawable.large_away);
            textView.setText(ki6.M0(2131752776, null));
            l77Var.setText(ki6.M0(2131752777, null));
            l77Var.setMaxWidth(Math.min(nm.M(160.0f), ym5.a(l77Var.getText(), l77Var.getPaint())));
        } else {
            if (i == 5) {
                sa9Var.setImageResource(R.drawable.large_quickreplies);
                p99 c = q99.f(b6f.w0).c(j);
                String str2 = c == null ? str : c.b;
                textView.setText(ki6.M0(2131752610, null));
                l77Var.setMaxWidth(nm.M(208.0f));
                l77Var.setTextAlignment(2);
                l77Var.setGravity(3);
                l77Var.setText(nm.X2(ki6.a0(null, null, 2131752612, str2)));
                l77Var.setPadding(nm.M(28.0f), 0, 0, 0);
                l77 l77Var2 = new l77(activity, b);
                this.e = l77Var2;
                l77Var2.setMaxWidth(nm.M(208.0f));
                l77Var2.setTextAlignment(2);
                l77Var2.setGravity(3);
                l77Var2.setTextSize(1, 13.0f);
                l77Var2.setText(nm.X2(ki6.M0(2131752611, null)));
                l77Var2.setPadding(nm.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(sa9Var, nqh.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, nqh.t(-2, -2, 49, 20, 0, 20, 6));
        addView(l77Var, nqh.t(-2, -2, 49, i3, 0, i3, ((l77) this.e) == null ? 19 : 9));
        View view = (l77) this.e;
        if (view != null) {
            addView(view, nqh.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                break;
            default:
                hashSet.add(Integer.valueOf(aje.A6));
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // tie
    public final void updateColors() {
        byte b = this.a;
        TextView textView = this.e;
        TextView textView2 = this.c;
        wie wieVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                l77 l77Var = (l77) view;
                if (textView2 != null && l77Var != null) {
                    int i = aje.Tc;
                    textView2.setTextColor(aje.u0(i, wieVar));
                    l77Var.setTextColor(aje.u0(i, wieVar));
                    l77 l77Var2 = (l77) textView;
                    if (l77Var2 != null) {
                        l77Var2.setTextColor(aje.u0(i, wieVar));
                        break;
                    }
                }
                break;
            default:
                int i2 = aje.A6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(aje.u0(i2, wieVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(aje.u0(i2, wieVar));
                textView.setTextColor(aje.q1(0.75f, aje.u0(i2, wieVar)));
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public r99(Context context, ln9 ln9Var, wie wieVar) {
        super(context);
        this.b = wieVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, nqh.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, nqh.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), nqh.p(0, -2, 1.0f, yv7.D1));
        addView(textView2, nqh.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(ln9Var.a);
        textView.setText(ln9Var.b);
        textView2.setText((CharSequence) ln9Var.c.get(0));
        updateColors();
    }
}
