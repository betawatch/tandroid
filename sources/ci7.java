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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ci7 extends FrameLayout implements r18, c6c {
    public static final zh7 n;
    public static final zh7 r;
    public final int a;
    public final xf0 b;
    public final t3b c;
    public final TextView d;
    public final ld0 e;
    public final tjb f;
    public TLObject h;

    static {
        int i = j6c.s6;
        n = new zh7(R.drawable.msg_mini_checks, i);
        r = new zh7(R.drawable.mini_checklist_done_outline, i);
    }

    public ci7(Context context) {
        super(context);
        this.a = ztc.w0;
        this.e = new ld0((f6c) null);
        xf0 xf0Var = new xf0(context);
        this.b = xf0Var;
        xf0Var.setRoundRadius(cm.M(18.0f));
        t3b t3bVar = new t3b(context);
        this.c = t3bVar;
        t3bVar.setTextSize(16);
        t3bVar.setEllipsizeByGradient(!on6.a0);
        t3bVar.setImportantForAccessibility(2);
        m7c.W(t3bVar, j6c.y8, null);
        t3bVar.setGravity(on6.a0 ? 5 : 3);
        this.f = new tjb(this);
        t3bVar.setDrawablePadding(cm.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        m7c.X(textView, j6c.s6, null);
        textView.setGravity(on6.a0 ? 5 : 3);
        if (on6.a0) {
            addView(xf0Var, zdf.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(t3bVar, zdf.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, zdf.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
        } else {
            addView(xf0Var, zdf.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            addView(t3bVar, zdf.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
            addView(textView, zdf.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
        }
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        this.h = tLObject;
        pm a = this.f.a(tLObject, j6c.v0(null, j6c.t9, false), false);
        t3b t3bVar = this.c;
        t3bVar.i(a);
        if (tLObject != null) {
            ld0 ld0Var = this.e;
            ld0Var.o(tLObject);
            this.b.m(qy5.m(this.a, 1, tLObject), "50_50", ld0Var, tLObject);
            t3bVar.l(gz2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            t3bVar.setTranslationY(cm.M(9.0f));
        } else {
            textView.setText(TextUtils.concat((z ? r : n).a(getContext(), null), on6.O(i)));
            textView.setVisibility(0);
            t3bVar.setTranslationY(0.0f);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.t9));
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.r5) {
            TLRPC.User user = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            TLRPC.User user2 = tLObject instanceof TLRPC.User ? (TLRPC.User) tLObject : null;
            if (user2 == null || user == null || user2.id != user.id) {
                return;
            }
            this.h = user;
            this.c.i(this.f.a(user, j6c.v0(null, j6c.t9, false), true));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        v18.f(this.a).b(this, v18.r5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        v18.f(this.a).n(this, v18.r5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = on6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = y40.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30));
    }

    @Override // c6c
    public final void updateColors() {
        tjb tjbVar = this.f;
        if (tjbVar != null) {
            try {
                pm pmVar = tjbVar.a;
                if (pmVar != null) {
                    int v0 = j6c.v0(null, j6c.t9, false);
                    Integer num = pmVar.J;
                    if (num == null || num.intValue() == v0) {
                        return;
                    }
                    pmVar.k(Integer.valueOf(v0));
                    t3b t3bVar = this.c;
                    if (t3bVar != null) {
                        t3bVar.invalidate();
                    }
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }
}
