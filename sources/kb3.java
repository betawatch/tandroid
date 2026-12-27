// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kb3 extends pz6 {
    public final /* synthetic */ int e;
    public final /* synthetic */ xod f;
    public final /* synthetic */ lod[] h;
    public final /* synthetic */ AnimatorSet[] n;
    public final /* synthetic */ DataAutoDownloadActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb3(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, xod xodVar, lod[] lodVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = xodVar;
        this.h = lodVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        qsd.X(textView, ord.d5, null);
        g19.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((qo6.a0 ? 5 : 3) | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        addView(textView, tzg.d(-1, -1.0f, (qo6.a0 ? 5 : 3) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        qsd.X(textView2, ord.h5, null);
        g19.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity((qo6.a0 ? 3 : 5) | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, tzg.d(-2, -1.0f, (qo6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        u11 u11Var = new u11(activity);
        this.c = u11Var;
        u11Var.setReportChanges(true);
        u11Var.setDelegate(new zo4(this, (byte) 16));
        u11Var.setImportantForAccessibility(2);
        addView(u11Var, tzg.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(u11Var.getSeekBarAccessibilityDelegate());
    }
}
