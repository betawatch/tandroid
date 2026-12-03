// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class m83 extends vp6 {
    public final /* synthetic */ int e;
    public final /* synthetic */ grb f;
    public final /* synthetic */ uqb[] h;
    public final /* synthetic */ AnimatorSet[] n;
    public final /* synthetic */ DataAutoDownloadActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m83(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, grb grbVar, uqb[] uqbVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = grbVar;
        this.h = uqbVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        vub.X(textView, xtb.j5, null);
        op8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((pf6.a0 ? 5 : 3) | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        addView(textView, tye.d(-1, -1.0f, (pf6.a0 ? 5 : 3) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        vub.X(textView2, xtb.n5, null);
        op8.w(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity((pf6.a0 ? 3 : 5) | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, tye.d(-2, -1.0f, (pf6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        zz0 zz0Var = new zz0(activity);
        this.c = zz0Var;
        zz0Var.setReportChanges(true);
        zz0Var.setDelegate(new co4(this, (byte) 15));
        zz0Var.setImportantForAccessibility(2);
        addView(zz0Var, tye.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(zz0Var.getSeekBarAccessibilityDelegate());
    }
}
