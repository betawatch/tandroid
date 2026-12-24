// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sb3 extends xz6 {
    public final /* synthetic */ int e;
    public final /* synthetic */ s5c f;
    public final /* synthetic */ g5c[] h;
    public final /* synthetic */ AnimatorSet[] n;
    public final /* synthetic */ DataAutoDownloadActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb3(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, s5c s5cVar, g5c[] g5cVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = s5cVar;
        this.h = g5cVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        n9c.X(textView, l8c.d5, null);
        j19.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((xo6.a0 ? 5 : 3) | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        addView(textView, mgf.d(-1, -1.0f, (xo6.a0 ? 5 : 3) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        n9c.X(textView2, l8c.h5, null);
        j19.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity((xo6.a0 ? 3 : 5) | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, mgf.d(-2, -1.0f, (xo6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        a21 a21Var = new a21(activity);
        this.c = a21Var;
        a21Var.setReportChanges(true);
        a21Var.setDelegate(new up4(this, (byte) 18));
        a21Var.setImportantForAccessibility(2);
        addView(a21Var, mgf.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(a21Var.getSeekBarAccessibilityDelegate());
    }
}
