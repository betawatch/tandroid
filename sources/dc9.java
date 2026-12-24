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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class dc9 extends LinearLayout implements h0c {
    public final /* synthetic */ byte a = 0;
    public final k0c b;
    public final TextView c;
    public final View d;
    public final TextView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc9(Activity activity, int i, long j, String str, k0c k0cVar) {
        super(activity);
        byte b = 0;
        setOrientation(1);
        this.b = k0cVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(bm.M(1.66f), 1.0f);
        textView.setGravity(17);
        cc9 cc9Var = new cc9(activity, b);
        this.d = cc9Var;
        cc9Var.setTextAlignment(4);
        cc9Var.setGravity(17);
        cc9Var.setTextSize(1, 12.0f);
        cc9Var.setLineSpacing(bm.M(2.0f), 1.0f);
        cc9Var.setGravity(1);
        fd9 fd9Var = new fd9(activity);
        fd9Var.setScaleType(ImageView.ScaleType.CENTER);
        fd9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        cc9Var.setMaxWidth(bm.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            fd9Var.setImageResource(R.drawable.large_greeting);
            textView.setText(wi6.M0(2131742270, null));
            cc9Var.setText(wi6.M0(2131742271, null));
            cc9Var.setMaxWidth(Math.min(bm.M(160.0f), in5.a(cc9Var.getText(), cc9Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            fd9Var.setImageResource(R.drawable.large_greeting);
            textView.setText(wi6.M0(2131752740, null));
            cc9Var.setText(wi6.M0(2131752741, null));
            cc9Var.setMaxWidth(Math.min(bm.M(160.0f), in5.a(cc9Var.getText(), cc9Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            fd9Var.setImageResource(R.drawable.large_away);
            textView.setText(wi6.M0(2131752808, null));
            cc9Var.setText(wi6.M0(2131752809, null));
            cc9Var.setMaxWidth(Math.min(bm.M(160.0f), in5.a(cc9Var.getText(), cc9Var.getPaint())));
        } else {
            if (i == 5) {
                fd9Var.setImageResource(R.drawable.large_quickreplies);
                ac9 c = bc9.f(znc.t0).c(j);
                String str2 = c == null ? str : c.b;
                textView.setText(wi6.M0(2131752642, null));
                cc9Var.setMaxWidth(bm.M(208.0f));
                cc9Var.setTextAlignment(2);
                cc9Var.setGravity(3);
                cc9Var.setText(bm.W2(wi6.a0(null, null, 2131752644, str2)));
                cc9Var.setPadding(bm.M(28.0f), 0, 0, 0);
                cc9 cc9Var2 = new cc9(activity, b);
                this.e = cc9Var2;
                cc9Var2.setMaxWidth(bm.M(208.0f));
                cc9Var2.setTextAlignment(2);
                cc9Var2.setGravity(3);
                cc9Var2.setTextSize(1, 13.0f);
                cc9Var2.setText(bm.W2(wi6.M0(2131752643, null)));
                cc9Var2.setPadding(bm.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(fd9Var, o6f.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, o6f.t(-2, -2, 49, 20, 0, 20, 6));
        addView(cc9Var, o6f.t(-2, -2, 49, i3, 0, i3, ((cc9) this.e) == null ? 19 : 9));
        View view = (cc9) this.e;
        if (view != null) {
            addView(view, o6f.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                break;
            default:
                hashSet.add(Integer.valueOf(p0c.A6));
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // h0c
    public final void updateColors() {
        byte b = this.a;
        TextView textView = this.e;
        TextView textView2 = this.c;
        k0c k0cVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                cc9 cc9Var = (cc9) view;
                if (textView2 != null && cc9Var != null) {
                    int i = p0c.Tc;
                    textView2.setTextColor(p0c.u0(i, k0cVar));
                    cc9Var.setTextColor(p0c.u0(i, k0cVar));
                    cc9 cc9Var2 = (cc9) textView;
                    if (cc9Var2 != null) {
                        cc9Var2.setTextColor(p0c.u0(i, k0cVar));
                        break;
                    }
                }
                break;
            default:
                int i2 = p0c.A6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(p0c.u0(i2, k0cVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(p0c.u0(i2, k0cVar));
                textView.setTextColor(p0c.p1(0.75f, p0c.u0(i2, k0cVar)));
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public dc9(Context context, dq9 dq9Var, k0c k0cVar) {
        super(context);
        this.b = k0cVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, o6f.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, o6f.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), o6f.p(0, -2, 1.0f, xw7.D1));
        addView(textView2, o6f.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(dq9Var.a);
        textView.setText(dq9Var.b);
        textView2.setText((CharSequence) dq9Var.c.get(0));
        updateColors();
    }
}
