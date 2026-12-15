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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nc7 extends FrameLayout implements qv7, zxb {
    public static final kc7 n;
    public static final kc7 r;
    public final int a;
    public final mf0 b;
    public final yva c;
    public final TextView d;
    public final ad0 e;
    public final bcb f;
    public TLObject h;

    static {
        int i = gyb.s6;
        n = new kc7(R.drawable.msg_mini_checks, i);
        r = new kc7(R.drawable.mini_checklist_done_outline, i);
    }

    public nc7(Context context) {
        super(context);
        this.a = ilc.t0;
        this.e = new ad0((cyb) null);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(18.0f));
        yva yvaVar = new yva(context);
        this.c = yvaVar;
        yvaVar.setTextSize(16);
        yvaVar.setEllipsizeByGradient(!ki6.a0);
        yvaVar.setImportantForAccessibility(2);
        izb.W(yvaVar, gyb.y8, null);
        yvaVar.setGravity(ki6.a0 ? 5 : 3);
        this.f = new bcb(this);
        yvaVar.setDrawablePadding(bm.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        izb.X(textView, gyb.s6, null);
        textView.setGravity(ki6.a0 ? 5 : 3);
        if (ki6.a0) {
            addView(mf0Var, l3f.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(yvaVar, l3f.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, l3f.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
        } else {
            addView(mf0Var, l3f.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            addView(yvaVar, l3f.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
            addView(textView, l3f.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
        }
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        this.h = tLObject;
        om a = this.f.a(tLObject, gyb.v0(null, gyb.t9, false), false);
        yva yvaVar = this.c;
        yvaVar.i(a);
        if (tLObject != null) {
            ad0 ad0Var = this.e;
            ad0Var.o(tLObject);
            this.b.n(vt5.m(this.a, 1, tLObject), "50_50", ad0Var, tLObject);
            yvaVar.l(by2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            yvaVar.setTranslationY(bm.M(9.0f));
        } else {
            textView.setText(TextUtils.concat((z ? r : n).a(getContext(), null), ki6.O(i)));
            textView.setVisibility(0);
            yvaVar.setTranslationY(0.0f);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.t9));
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.r5) {
            TLRPC.User user = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            TLRPC.User user2 = tLObject instanceof TLRPC.User ? (TLRPC.User) tLObject : null;
            if (user2 == null || user == null || user2.id != user.id) {
                return;
            }
            this.h = user;
            this.c.i(this.f.a(user, gyb.v0(null, gyb.t9, false), true));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        uv7.f(this.a).b(this, uv7.r5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        uv7.f(this.a).n(this, uv7.r5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = ki6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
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

    @Override // zxb
    public final void updateColors() {
        bcb bcbVar = this.f;
        if (bcbVar != null) {
            try {
                om omVar = bcbVar.a;
                if (omVar != null) {
                    int v0 = gyb.v0(null, gyb.t9, false);
                    Integer num = omVar.G;
                    if (num == null || num.intValue() == v0) {
                        return;
                    }
                    omVar.k(Integer.valueOf(v0));
                    yva yvaVar = this.c;
                    if (yvaVar != null) {
                        yvaVar.invalidate();
                    }
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }
}
