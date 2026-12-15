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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gc7 extends FrameLayout implements kv7, oxb {
    public static final dc7 n;
    public static final dc7 r;
    public final int a;
    public final mf0 b;
    public final sva c;
    public final TextView d;
    public final ad0 e;
    public final vbb f;
    public TLObject h;

    static {
        int i = vxb.s6;
        n = new dc7(R.drawable.msg_mini_checks, i);
        r = new dc7(R.drawable.mini_checklist_done_outline, i);
    }

    public gc7(Context context) {
        super(context);
        this.a = wkc.t0;
        this.e = new ad0((rxb) null);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(18.0f));
        sva svaVar = new sva(context);
        this.c = svaVar;
        svaVar.setTextSize(16);
        svaVar.setEllipsizeByGradient(!fi6.a0);
        svaVar.setImportantForAccessibility(2);
        xyb.W(svaVar, vxb.y8, null);
        svaVar.setGravity(fi6.a0 ? 5 : 3);
        this.f = new vbb(this);
        svaVar.setDrawablePadding(bm.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        xyb.X(textView, vxb.s6, null);
        textView.setGravity(fi6.a0 ? 5 : 3);
        if (fi6.a0) {
            addView(mf0Var, x2f.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(svaVar, x2f.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, x2f.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
        } else {
            addView(mf0Var, x2f.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            addView(svaVar, x2f.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
            addView(textView, x2f.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
        }
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        this.h = tLObject;
        om a = this.f.a(tLObject, vxb.v0(null, vxb.t9, false), false);
        sva svaVar = this.c;
        svaVar.i(a);
        if (tLObject != null) {
            ad0 ad0Var = this.e;
            ad0Var.o(tLObject);
            this.b.n(qt5.m(this.a, 1, tLObject), "50_50", ad0Var, tLObject);
            svaVar.l(by2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            svaVar.setTranslationY(bm.M(9.0f));
        } else {
            textView.setText(TextUtils.concat((z ? r : n).a(getContext(), null), fi6.O(i)));
            textView.setVisibility(0);
            svaVar.setTranslationY(0.0f);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.t9));
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.r5) {
            TLRPC.User user = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            TLRPC.User user2 = tLObject instanceof TLRPC.User ? (TLRPC.User) tLObject : null;
            if (user2 == null || user == null || user2.id != user.id) {
                return;
            }
            this.h = user;
            this.c.i(this.f.a(user, vxb.v0(null, vxb.t9, false), true));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        ov7.f(this.a).b(this, ov7.r5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        ov7.f(this.a).n(this, ov7.r5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = fi6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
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

    @Override // oxb
    public final void updateColors() {
        vbb vbbVar = this.f;
        if (vbbVar != null) {
            try {
                om omVar = vbbVar.a;
                if (omVar != null) {
                    int v0 = vxb.v0(null, vxb.t9, false);
                    Integer num = omVar.G;
                    if (num == null || num.intValue() == v0) {
                        return;
                    }
                    omVar.k(Integer.valueOf(v0));
                    sva svaVar = this.c;
                    if (svaVar != null) {
                        svaVar.invalidate();
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }
}
