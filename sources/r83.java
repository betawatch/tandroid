// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class r83 extends mq6 {
    public final /* synthetic */ int e;
    public final /* synthetic */ atb f;
    public final /* synthetic */ osb[] h;
    public final /* synthetic */ AnimatorSet[] n;
    public final /* synthetic */ DataAutoDownloadActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r83(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, atb atbVar, osb[] osbVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = atbVar;
        this.h = osbVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        qwb.X(textView, svb.j5, null);
        er8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((fg6.a0 ? 5 : 3) | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        addView(textView, n0f.d(-1, -1.0f, (fg6.a0 ? 5 : 3) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        qwb.X(textView2, svb.n5, null);
        er8.w(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity((fg6.a0 ? 3 : 5) | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, n0f.d(-2, -1.0f, (fg6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        f01 f01Var = new f01(activity);
        this.c = f01Var;
        f01Var.setReportChanges(true);
        f01Var.setDelegate(new kt4(this, (byte) 13));
        f01Var.setImportantForAccessibility(2);
        addView(f01Var, n0f.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(f01Var.getSeekBarAccessibilityDelegate());
    }
}
