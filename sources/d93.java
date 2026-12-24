// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class d93 extends ut6 {
    public final /* synthetic */ int e;
    public final /* synthetic */ wxb f;
    public final /* synthetic */ kxb[] h;
    public final /* synthetic */ AnimatorSet[] n;
    public final /* synthetic */ DataAutoDownloadActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d93(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, wxb wxbVar, kxb[] kxbVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = wxbVar;
        this.h = kxbVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        r1c.X(textView, p0c.d5, null);
        vu8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((wi6.a0 ? 5 : 3) | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        addView(textView, n6f.d(-1, -1.0f, (wi6.a0 ? 5 : 3) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        r1c.X(textView2, p0c.h5, null);
        vu8.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity((wi6.a0 ? 3 : 5) | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, n6f.d(-2, -1.0f, (wi6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        h01 h01Var = new h01(activity);
        this.c = h01Var;
        h01Var.setReportChanges(true);
        h01Var.setDelegate(new pr4(this, (byte) 15));
        h01Var.setImportantForAccessibility(2);
        addView(h01Var, n6f.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(h01Var.getSeekBarAccessibilityDelegate());
    }
}
