// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class t73 extends bp6 {
    public final /* synthetic */ int e;
    public final /* synthetic */ nqb f;
    public final /* synthetic */ bqb[] h;
    public final /* synthetic */ AnimatorSet[] n;
    public final /* synthetic */ DataAutoDownloadActivity r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t73(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, nqb nqbVar, bqb[] bqbVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = nqbVar;
        this.h = bqbVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        cub.X(textView, etb.j5, null);
        zo8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((ue6.a0 ? 5 : 3) | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        addView(textView, vxe.d(-1, -1.0f, (ue6.a0 ? 5 : 3) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        cub.X(textView2, etb.n5, null);
        zo8.w(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity((ue6.a0 ? 3 : 5) | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, vxe.d(-2, -1.0f, (ue6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        nz0 nz0Var = new nz0(activity);
        this.c = nz0Var;
        nz0Var.setReportChanges(true);
        nz0Var.setDelegate(new th4(this, (byte) 17));
        nz0Var.setImportantForAccessibility(2);
        addView(nz0Var, vxe.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(nz0Var.getSeekBarAccessibilityDelegate());
    }
}
