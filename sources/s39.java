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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s39 extends LinearLayout implements tqb {
    public final /* synthetic */ byte a = 0;
    public final wqb b;
    public final TextView c;
    public final View d;
    public final TextView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s39(Activity activity, int i, long j, String str, wqb wqbVar) {
        super(activity);
        byte b = 0;
        setOrientation(1);
        this.b = wqbVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hm.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(hm.L(1.66f), 1.0f);
        textView.setGravity(17);
        r39 r39Var = new r39(activity, b);
        this.d = r39Var;
        r39Var.setTextAlignment(4);
        r39Var.setGravity(17);
        r39Var.setTextSize(1, 12.0f);
        r39Var.setLineSpacing(hm.L(2.0f), 1.0f);
        r39Var.setGravity(1);
        t49 t49Var = new t49(activity);
        t49Var.setScaleType(ImageView.ScaleType.CENTER);
        t49Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        r39Var.setMaxWidth(hm.L(160.0f));
        int i2 = 22;
        if (i == 9) {
            t49Var.setImageResource(R.drawable.large_greeting);
            textView.setText(nd6.M0(2131742495, null));
            r39Var.setText(nd6.M0(2131742496, null));
            r39Var.setMaxWidth(Math.min(hm.L(160.0f), ei5.a(r39Var.getText(), r39Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            t49Var.setImageResource(R.drawable.large_greeting);
            textView.setText(nd6.M0(2131752714, null));
            r39Var.setText(nd6.M0(2131752715, null));
            r39Var.setMaxWidth(Math.min(hm.L(160.0f), ei5.a(r39Var.getText(), r39Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            t49Var.setImageResource(R.drawable.large_away);
            textView.setText(nd6.M0(2131752782, null));
            r39Var.setText(nd6.M0(2131752783, null));
            r39Var.setMaxWidth(Math.min(hm.L(160.0f), ei5.a(r39Var.getText(), r39Var.getPaint())));
        } else {
            if (i == 5) {
                t49Var.setImageResource(R.drawable.large_quickreplies);
                p39 c = q39.f(aec.t0).c(j);
                String str2 = c == null ? str : c.b;
                textView.setText(nd6.M0(2131752616, null));
                r39Var.setMaxWidth(hm.L(208.0f));
                r39Var.setTextAlignment(2);
                r39Var.setGravity(3);
                r39Var.setText(hm.S2(nd6.a0(null, null, 2131752618, str2)));
                r39Var.setPadding(hm.L(28.0f), 0, 0, 0);
                r39 r39Var2 = new r39(activity, b);
                this.e = r39Var2;
                r39Var2.setMaxWidth(hm.L(208.0f));
                r39Var2.setTextAlignment(2);
                r39Var2.setGravity(3);
                r39Var2.setTextSize(1, 13.0f);
                r39Var2.setText(hm.S2(nd6.M0(2131752617, null)));
                r39Var2.setPadding(hm.L(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(t49Var, dve.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, dve.t(-2, -2, 49, 20, 0, 20, 6));
        addView(r39Var, dve.t(-2, -2, 49, i3, 0, i3, ((r39) this.e) == null ? 19 : 9));
        View view = (r39) this.e;
        if (view != null) {
            addView(view, dve.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                break;
            default:
                hashSet.add(Integer.valueOf(brb.G6));
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // tqb
    public final void updateColors() {
        byte b = this.a;
        TextView textView = this.e;
        TextView textView2 = this.c;
        wqb wqbVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                r39 r39Var = (r39) view;
                if (textView2 != null && r39Var != null) {
                    int i = brb.Zc;
                    textView2.setTextColor(brb.v0(i, wqbVar));
                    r39Var.setTextColor(brb.v0(i, wqbVar));
                    r39 r39Var2 = (r39) textView;
                    if (r39Var2 != null) {
                        r39Var2.setTextColor(brb.v0(i, wqbVar));
                        break;
                    }
                }
                break;
            default:
                int i2 = brb.G6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(brb.v0(i2, wqbVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(brb.v0(i2, wqbVar));
                textView.setTextColor(brb.p1(0.75f, brb.v0(i2, wqbVar)));
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public s39(Context context, ci9 ci9Var, wqb wqbVar) {
        super(context);
        this.b = wqbVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, dve.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, dve.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), dve.p(0, -2, 1.0f, op7.D1));
        addView(textView2, dve.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(ci9Var.a);
        textView.setText(ci9Var.b);
        textView2.setText((CharSequence) ci9Var.c.get(0));
        updateColors();
    }
}
