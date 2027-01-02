// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kzf extends FrameLayout implements xue {
    public final ave a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public kzf(Context context, ave aveVar) {
        super(context);
        this.a = aveVar;
        setPadding(pm.M(36.0f), pm.M(8.0f), pm.M(36.0f), pm.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, f2i.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, f2i.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        sr2.s(textView, 1, 14.0f);
        TextView i = dja.i(linearLayout, textView, f2i.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = i;
        i.setTextSize(1, 14.0f);
        linearLayout.addView(i, f2i.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.t6));
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.A6;
        ave aveVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(eve.u0(i, aveVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(eve.u0(i, aveVar));
        this.d.setTextColor(eve.u0(eve.t6, aveVar));
    }
}
