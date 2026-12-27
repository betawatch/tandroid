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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class sh9 extends LinearLayout implements ypd {
    public final /* synthetic */ byte a = 0;
    public final bqd b;
    public final TextView c;
    public final View d;
    public final TextView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh9(Activity activity, int i, long j, String str, bqd bqdVar) {
        super(activity);
        byte b = 0;
        setOrientation(1);
        this.b = bqdVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(an.M(1.66f), 1.0f);
        textView.setGravity(17);
        rh9 rh9Var = new rh9(activity, b);
        this.d = rh9Var;
        rh9Var.setTextAlignment(4);
        rh9Var.setGravity(17);
        rh9Var.setTextSize(1, 12.0f);
        rh9Var.setLineSpacing(an.M(2.0f), 1.0f);
        rh9Var.setGravity(1);
        ti9 ti9Var = new ti9(activity);
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        ti9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        rh9Var.setMaxWidth(an.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            ti9Var.setImageResource(R.drawable.large_greeting);
            textView.setText(oo6.M0(2131742242, null));
            rh9Var.setText(oo6.M0(2131742243, null));
            rh9Var.setMaxWidth(Math.min(an.M(160.0f), ls5.a(rh9Var.getText(), rh9Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            ti9Var.setImageResource(R.drawable.large_greeting);
            textView.setText(oo6.M0(2131752708, null));
            rh9Var.setText(oo6.M0(2131752709, null));
            rh9Var.setMaxWidth(Math.min(an.M(160.0f), ls5.a(rh9Var.getText(), rh9Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            ti9Var.setImageResource(R.drawable.large_away);
            textView.setText(oo6.M0(2131752776, null));
            rh9Var.setText(oo6.M0(2131752777, null));
            rh9Var.setMaxWidth(Math.min(an.M(160.0f), ls5.a(rh9Var.getText(), rh9Var.getPaint())));
        } else {
            if (i == 5) {
                ti9Var.setImageResource(R.drawable.large_quickreplies);
                ph9 c = qh9.f(aee.w0).c(j);
                String str2 = c == null ? str : c.b;
                textView.setText(oo6.M0(2131752610, null));
                rh9Var.setMaxWidth(an.M(208.0f));
                rh9Var.setTextAlignment(2);
                rh9Var.setGravity(3);
                rh9Var.setText(an.X2(oo6.a0(null, null, 2131752612, str2)));
                rh9Var.setPadding(an.M(28.0f), 0, 0, 0);
                rh9 rh9Var2 = new rh9(activity, b);
                this.e = rh9Var2;
                rh9Var2.setMaxWidth(an.M(208.0f));
                rh9Var2.setTextAlignment(2);
                rh9Var2.setGravity(3);
                rh9Var2.setTextSize(1, 13.0f);
                rh9Var2.setText(an.X2(oo6.M0(2131752611, null)));
                rh9Var2.setPadding(an.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(ti9Var, hyg.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, hyg.t(-2, -2, 49, 20, 0, 20, 6));
        addView(rh9Var, hyg.t(-2, -2, 49, i3, 0, i3, ((rh9) this.e) == null ? 19 : 9));
        View view = (rh9) this.e;
        if (view != null) {
            addView(view, hyg.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                break;
            default:
                hashSet.add(Integer.valueOf(fqd.A6));
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // ypd
    public final void updateColors() {
        byte b = this.a;
        TextView textView = this.e;
        TextView textView2 = this.c;
        bqd bqdVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                rh9 rh9Var = (rh9) view;
                if (textView2 != null && rh9Var != null) {
                    int i = fqd.Tc;
                    textView2.setTextColor(fqd.u0(i, bqdVar));
                    rh9Var.setTextColor(fqd.u0(i, bqdVar));
                    rh9 rh9Var2 = (rh9) textView;
                    if (rh9Var2 != null) {
                        rh9Var2.setTextColor(fqd.u0(i, bqdVar));
                        break;
                    }
                }
                break;
            default:
                int i2 = fqd.A6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(fqd.u0(i2, bqdVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(fqd.u0(i2, bqdVar));
                textView.setTextColor(fqd.q1(0.75f, fqd.u0(i2, bqdVar)));
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public sh9(Context context, rv9 rv9Var, bqd bqdVar) {
        super(context);
        this.b = bqdVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, hyg.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, hyg.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), hyg.p(0, -2, 1.0f, q28.D1));
        addView(textView2, hyg.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(rv9Var.a);
        textView.setText(rv9Var.b);
        textView2.setText((CharSequence) rv9Var.c.get(0));
        updateColors();
    }
}
