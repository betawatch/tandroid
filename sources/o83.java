// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class o83 extends yt6 {
    public final /* synthetic */ int e;
    public final /* synthetic */ fje f;
    public final /* synthetic */ tie[] h;
    public final /* synthetic */ AnimatorSet[] n;
    public final /* synthetic */ DataAutoDownloadActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o83(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, fje fjeVar, tie[] tieVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = fjeVar;
        this.h = tieVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        ane.X(textView, yle.d5, null);
        nu8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((fj6.a0 ? 5 : 3) | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        addView(textView, euh.d(-1, -1.0f, (fj6.a0 ? 5 : 3) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        ane.X(textView2, yle.h5, null);
        nu8.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity((fj6.a0 ? 3 : 5) | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, euh.d(-2, -1.0f, (fj6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        t01 t01Var = new t01(activity);
        this.c = t01Var;
        t01Var.setReportChanges(true);
        t01Var.setDelegate(new cf3(this, (byte) 20));
        t01Var.setImportantForAccessibility(2);
        addView(t01Var, euh.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(t01Var.getSeekBarAccessibilityDelegate());
    }
}
