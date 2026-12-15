// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lc7 extends FrameLayout implements ov7, xxb {
    public static final ic7 n;
    public static final ic7 r;
    public final int a;
    public final mf0 b;
    public final wva c;
    public final TextView d;
    public final ad0 e;
    public final zbb f;
    public TLObject h;

    static {
        int i = eyb.s6;
        n = new ic7(R.drawable.msg_mini_checks, i);
        r = new ic7(R.drawable.mini_checklist_done_outline, i);
    }

    public lc7(Context context) {
        super(context);
        this.a = glc.t0;
        this.e = new ad0((ayb) null);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(18.0f));
        wva wvaVar = new wva(context);
        this.c = wvaVar;
        wvaVar.setTextSize(16);
        wvaVar.setEllipsizeByGradient(!ii6.a0);
        wvaVar.setImportantForAccessibility(2);
        gzb.W(wvaVar, eyb.y8, null);
        wvaVar.setGravity(ii6.a0 ? 5 : 3);
        this.f = new zbb(this);
        wvaVar.setDrawablePadding(bm.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        gzb.X(textView, eyb.s6, null);
        textView.setGravity(ii6.a0 ? 5 : 3);
        if (ii6.a0) {
            addView(mf0Var, j3f.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(wvaVar, j3f.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, j3f.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
        } else {
            addView(mf0Var, j3f.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            addView(wvaVar, j3f.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
            addView(textView, j3f.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
        }
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        this.h = tLObject;
        om a = this.f.a(tLObject, eyb.v0(null, eyb.t9, false), false);
        wva wvaVar = this.c;
        wvaVar.i(a);
        if (tLObject != null) {
            ad0 ad0Var = this.e;
            ad0Var.o(tLObject);
            this.b.n(tt5.m(this.a, 1, tLObject), "50_50", ad0Var, tLObject);
            wvaVar.l(by2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            wvaVar.setTranslationY(bm.M(9.0f));
        } else {
            textView.setText(TextUtils.concat((z ? r : n).a(getContext(), null), ii6.O(i)));
            textView.setVisibility(0);
            wvaVar.setTranslationY(0.0f);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.t9));
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.r5) {
            TLRPC.User user = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            TLRPC.User user2 = tLObject instanceof TLRPC.User ? (TLRPC.User) tLObject : null;
            if (user2 == null || user == null || user2.id != user.id) {
                return;
            }
            this.h = user;
            this.c.i(this.f.a(user, eyb.v0(null, eyb.t9, false), true));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        sv7.f(this.a).b(this, sv7.r5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        sv7.f(this.a).n(this, sv7.r5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = ii6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder m = o40.m(a0, " ");
            m.append((Object) textView.getText());
            a0 = m.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
    }

    @Override // xxb
    public final void updateColors() {
        zbb zbbVar = this.f;
        if (zbbVar != null) {
            try {
                om omVar = zbbVar.a;
                if (omVar != null) {
                    int v0 = eyb.v0(null, eyb.t9, false);
                    Integer num = omVar.G;
                    if (num == null || num.intValue() == v0) {
                        return;
                    }
                    omVar.k(Integer.valueOf(v0));
                    wva wvaVar = this.c;
                    if (wvaVar != null) {
                        wvaVar.invalidate();
                    }
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }
}
