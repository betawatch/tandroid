// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class i93 extends os6 {
    public final /* synthetic */ int e;
    public final /* synthetic */ mvb f;
    public final /* synthetic */ avb[] h;
    public final /* synthetic */ AnimatorSet[] n;
    public final /* synthetic */ DataAutoDownloadActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i93(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, mvb mvbVar, avb[] avbVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = mvbVar;
        this.h = avbVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        ezb.X(textView, cyb.d5, null);
        ct8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((hi6.a0 ? 5 : 3) | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        addView(textView, h3f.d(-1, -1.0f, (hi6.a0 ? 5 : 3) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        ezb.X(textView2, cyb.h5, null);
        ct8.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity((hi6.a0 ? 3 : 5) | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, h3f.d(-2, -1.0f, (hi6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        k01 k01Var = new k01(activity);
        this.c = k01Var;
        k01Var.setReportChanges(true);
        k01Var.setDelegate(new wl4(this, (byte) 17));
        k01Var.setImportantForAccessibility(2);
        addView(k01Var, h3f.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(k01Var.getSeekBarAccessibilityDelegate());
    }
}
