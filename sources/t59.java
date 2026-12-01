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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t59 extends LinearLayout implements vsb {
    public final /* synthetic */ byte a = 0;
    public final ysb b;
    public final TextView c;
    public final View d;
    public final TextView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t59(Activity activity, int i, long j, String str, ysb ysbVar) {
        super(activity);
        byte b = 0;
        setOrientation(1);
        this.b = ysbVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(gl.M(1.66f), 1.0f);
        textView.setGravity(17);
        s59 s59Var = new s59(activity, b);
        this.d = s59Var;
        s59Var.setTextAlignment(4);
        s59Var.setGravity(17);
        s59Var.setTextSize(1, 12.0f);
        s59Var.setLineSpacing(gl.M(2.0f), 1.0f);
        s59Var.setGravity(1);
        u69 u69Var = new u69(activity);
        u69Var.setScaleType(ImageView.ScaleType.CENTER);
        u69Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        s59Var.setMaxWidth(gl.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            u69Var.setImageResource(R.drawable.large_greeting);
            textView.setText(ve6.M0(2131742446, null));
            s59Var.setText(ve6.M0(2131742447, null));
            s59Var.setMaxWidth(Math.min(gl.M(160.0f), lj5.a(s59Var.getText(), s59Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            u69Var.setImageResource(R.drawable.large_greeting);
            textView.setText(ve6.M0(2131752738, null));
            s59Var.setText(ve6.M0(2131752739, null));
            s59Var.setMaxWidth(Math.min(gl.M(160.0f), lj5.a(s59Var.getText(), s59Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            u69Var.setImageResource(R.drawable.large_away);
            textView.setText(ve6.M0(2131752806, null));
            s59Var.setText(ve6.M0(2131752807, null));
            s59Var.setMaxWidth(Math.min(gl.M(160.0f), lj5.a(s59Var.getText(), s59Var.getPaint())));
        } else {
            if (i == 5) {
                u69Var.setImageResource(R.drawable.large_quickreplies);
                q59 c = r59.f(bgc.t0).c(j);
                String str2 = c == null ? str : c.b;
                textView.setText(ve6.M0(2131752640, null));
                s59Var.setMaxWidth(gl.M(208.0f));
                s59Var.setTextAlignment(2);
                s59Var.setGravity(3);
                s59Var.setText(gl.T2(ve6.a0(null, null, 2131752642, str2)));
                s59Var.setPadding(gl.M(28.0f), 0, 0, 0);
                s59 s59Var2 = new s59(activity, b);
                this.e = s59Var2;
                s59Var2.setMaxWidth(gl.M(208.0f));
                s59Var2.setTextAlignment(2);
                s59Var2.setGravity(3);
                s59Var2.setTextSize(1, 13.0f);
                s59Var2.setText(gl.T2(ve6.M0(2131752641, null)));
                s59Var2.setPadding(gl.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(u69Var, uxe.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, uxe.t(-2, -2, 49, 20, 0, 20, 6));
        addView(s59Var, uxe.t(-2, -2, 49, i3, 0, i3, ((s59) this.e) == null ? 19 : 9));
        View view = (s59) this.e;
        if (view != null) {
            addView(view, uxe.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                break;
            default:
                hashSet.add(Integer.valueOf(ctb.G6));
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // vsb
    public final void updateColors() {
        byte b = this.a;
        TextView textView = this.e;
        TextView textView2 = this.c;
        ysb ysbVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                s59 s59Var = (s59) view;
                if (textView2 != null && s59Var != null) {
                    int i = ctb.Zc;
                    textView2.setTextColor(ctb.v0(i, ysbVar));
                    s59Var.setTextColor(ctb.v0(i, ysbVar));
                    s59 s59Var2 = (s59) textView;
                    if (s59Var2 != null) {
                        s59Var2.setTextColor(ctb.v0(i, ysbVar));
                        break;
                    }
                }
                break;
            default:
                int i2 = ctb.G6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(ctb.v0(i2, ysbVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(ctb.v0(i2, ysbVar));
                textView.setTextColor(ctb.p1(0.75f, ctb.v0(i2, ysbVar)));
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public t59(Context context, ek9 ek9Var, ysb ysbVar) {
        super(context);
        this.b = ysbVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, uxe.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, uxe.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), uxe.p(0, -2, 1.0f, nr7.D1));
        addView(textView2, uxe.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(ek9Var.a);
        textView.setText(ek9Var.b);
        textView2.setText((CharSequence) ek9Var.c.get(0));
        updateColors();
    }
}
