// default package

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mx4 extends t30 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ Context I;
    public final /* synthetic */ FragmentContextView J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mx4(FragmentContextView fragmentContextView, Context context, Context context2, byte b) {
        super(context);
        this.H = b;
        this.J = fragmentContextView;
        this.I = context2;
    }

    @Override // t30
    public final TextView a() {
        byte b = this.H;
        FragmentContextView fragmentContextView = this.J;
        Context context = this.I;
        switch (b) {
            case 0:
                TextView textView = new TextView(context);
                textView.setMaxLines(1);
                textView.setLines(1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setTextSize(1, 15.0f);
                textView.setGravity(19);
                f6c f6cVar = fragmentContextView.t0;
                int i = fragmentContextView.a0;
                if (i == 0 || i == 2) {
                    textView.setGravity(19);
                    textView.setTypeface(Typeface.DEFAULT);
                    textView.setTextSize(1, 15.0f);
                } else if (i == 4) {
                    textView.setGravity(51);
                    m7c.X(textView, j6c.n7, f6cVar);
                    textView.setTypeface(cm.o());
                    textView.setTextSize(1, 15.0f);
                } else if (i == 1 || i == 3) {
                    textView.setGravity(19);
                    m7c.X(textView, j6c.u7, f6cVar);
                    textView.setTypeface(cm.o());
                    textView.setTextSize(1, 14.0f);
                }
                return textView;
            default:
                TextView textView2 = new TextView(context);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(3);
                textView2.setTextSize(1, 13.0f);
                m7c.X(textView2, j6c.r7, fragmentContextView.t0);
                return textView2;
        }
    }
}
