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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class od7 extends FrameLayout implements tw7, h0c {
    public static final ld7 n;
    public static final ld7 r;
    public final int a;
    public final mf0 b;
    public final xxa c;
    public final TextView d;
    public final ad0 e;
    public final vdb f;
    public TLObject h;

    static {
        int i = p0c.s6;
        n = new ld7(R.drawable.msg_mini_checks, i);
        r = new ld7(R.drawable.mini_checklist_done_outline, i);
    }

    public od7(Context context) {
        super(context);
        this.a = znc.t0;
        this.e = new ad0((k0c) null);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(18.0f));
        xxa xxaVar = new xxa(context);
        this.c = xxaVar;
        xxaVar.setTextSize(16);
        xxaVar.setEllipsizeByGradient(!wi6.a0);
        xxaVar.setImportantForAccessibility(2);
        r1c.W(xxaVar, p0c.y8, null);
        xxaVar.setGravity(wi6.a0 ? 5 : 3);
        this.f = new vdb(this);
        xxaVar.setDrawablePadding(bm.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        r1c.X(textView, p0c.s6, null);
        textView.setGravity(wi6.a0 ? 5 : 3);
        if (wi6.a0) {
            addView(mf0Var, n6f.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(xxaVar, n6f.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, n6f.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
        } else {
            addView(mf0Var, n6f.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            addView(xxaVar, n6f.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
            addView(textView, n6f.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
        }
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        this.h = tLObject;
        om a = this.f.a(tLObject, p0c.v0(null, p0c.t9, false), false);
        xxa xxaVar = this.c;
        xxaVar.i(a);
        if (tLObject != null) {
            ad0 ad0Var = this.e;
            ad0Var.o(tLObject);
            this.b.n(gu5.m(this.a, 1, tLObject), "50_50", ad0Var, tLObject);
            xxaVar.l(yx2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            xxaVar.setTranslationY(bm.M(9.0f));
        } else {
            textView.setText(TextUtils.concat((z ? r : n).a(getContext(), null), wi6.O(i)));
            textView.setVisibility(0);
            xxaVar.setTranslationY(0.0f);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.t9));
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.u5) {
            TLRPC.User user = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            TLRPC.User user2 = tLObject instanceof TLRPC.User ? (TLRPC.User) tLObject : null;
            if (user2 == null || user == null || user2.id != user.id) {
                return;
            }
            this.h = user;
            this.c.i(this.f.a(user, p0c.v0(null, p0c.t9, false), true));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        xw7.f(this.a).b(this, xw7.u5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        xw7.f(this.a).n(this, xw7.u5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = wi6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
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

    @Override // h0c
    public final void updateColors() {
        vdb vdbVar = this.f;
        if (vdbVar != null) {
            try {
                om omVar = vdbVar.a;
                if (omVar != null) {
                    int v0 = p0c.v0(null, p0c.t9, false);
                    Integer num = omVar.G;
                    if (num == null || num.intValue() == v0) {
                        return;
                    }
                    omVar.k(Integer.valueOf(v0));
                    xxa xxaVar = this.c;
                    if (xxaVar != null) {
                        xxaVar.invalidate();
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }
}
