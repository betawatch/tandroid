// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jb3 extends bz6 {
    public final /* synthetic */ int e;
    public final /* synthetic */ ond f;
    public final /* synthetic */ cnd[] h;
    public final /* synthetic */ AnimatorSet[] n;
    public final /* synthetic */ DataAutoDownloadActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb3(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, ond ondVar, cnd[] cndVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = ondVar;
        this.h = cndVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        hrd.X(textView, fqd.d5, null);
        g09.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((oo6.a0 ? 5 : 3) | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        addView(textView, hyg.d(-1, -1.0f, (oo6.a0 ? 5 : 3) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        hrd.X(textView2, fqd.h5, null);
        g09.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity((oo6.a0 ? 3 : 5) | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, hyg.d(-2, -1.0f, (oo6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        t11 t11Var = new t11(activity);
        this.c = t11Var;
        t11Var.setReportChanges(true);
        t11Var.setDelegate(new yo4(this, (byte) 16));
        t11Var.setImportantForAccessibility(2);
        addView(t11Var, hyg.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(t11Var.getSeekBarAccessibilityDelegate());
    }
}
