// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class bfb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public bfb(stb stbVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        jg4.w(textView, xtb.j5, stbVar, 1, 20.0f);
        addView(textView, tye.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        vub.X(textView2, xtb.q5, stbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, tye.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
