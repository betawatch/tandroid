// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class n83 extends rs6 {
    public final /* synthetic */ int e;
    public final /* synthetic */ jge f;
    public final /* synthetic */ xfe[] h;
    public final /* synthetic */ AnimatorSet[] n;
    public final /* synthetic */ DataAutoDownloadActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n83(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, jge jgeVar, xfe[] xfeVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = jgeVar;
        this.h = xfeVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        cke.X(textView, aje.d5, null);
        vs8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((ki6.a0 ? 5 : 3) | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        addView(textView, nqh.d(-1, -1.0f, (ki6.a0 ? 5 : 3) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        cke.X(textView2, aje.h5, null);
        vs8.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity((ki6.a0 ? 3 : 5) | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, nqh.d(-2, -1.0f, (ki6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        s01 s01Var = new s01(activity);
        this.c = s01Var;
        s01Var.setReportChanges(true);
        s01Var.setDelegate(new bf3(this, (byte) 20));
        s01Var.setImportantForAccessibility(2);
        addView(s01Var, nqh.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(s01Var.getSeekBarAccessibilityDelegate());
    }
}
