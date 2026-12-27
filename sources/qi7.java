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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qi7 extends FrameLayout implements m28, ypd {
    public static final ni7 n;
    public static final ni7 r;
    public final int a;
    public final vg0 b;
    public final j4b c;
    public final TextView d;
    public final je0 e;
    public final lkb f;
    public TLObject h;

    static {
        int i = fqd.s6;
        n = new ni7(R.drawable.msg_mini_checks, i);
        r = new ni7(R.drawable.mini_checklist_done_outline, i);
    }

    public qi7(Context context) {
        super(context);
        this.a = aee.w0;
        this.e = new je0((bqd) null);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(18.0f));
        j4b j4bVar = new j4b(context);
        this.c = j4bVar;
        j4bVar.setTextSize(16);
        j4bVar.setEllipsizeByGradient(!oo6.a0);
        j4bVar.setImportantForAccessibility(2);
        hrd.W(j4bVar, fqd.y8, null);
        j4bVar.setGravity(oo6.a0 ? 5 : 3);
        this.f = new lkb(this);
        j4bVar.setDrawablePadding(an.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        hrd.X(textView, fqd.s6, null);
        textView.setGravity(oo6.a0 ? 5 : 3);
        if (oo6.a0) {
            addView(vg0Var, hyg.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(j4bVar, hyg.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, hyg.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
        } else {
            addView(vg0Var, hyg.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            addView(j4bVar, hyg.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
            addView(textView, hyg.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
        }
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        this.h = tLObject;
        nn a = this.f.a(tLObject, fqd.v0(null, fqd.t9, false), false);
        j4b j4bVar = this.c;
        j4bVar.i(a);
        if (tLObject != null) {
            je0 je0Var = this.e;
            je0Var.o(tLObject);
            this.b.m(mz5.m(this.a, 1, tLObject), "50_50", je0Var, tLObject);
            j4bVar.l(a03.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            j4bVar.setTranslationY(an.M(9.0f));
        } else {
            textView.setText(TextUtils.concat((z ? r : n).a(getContext(), null), oo6.O(i)));
            textView.setVisibility(0);
            j4bVar.setTranslationY(0.0f);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.t9));
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.v5) {
            TLRPC.User user = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            TLRPC.User user2 = tLObject instanceof TLRPC.User ? (TLRPC.User) tLObject : null;
            if (user2 == null || user == null || user2.id != user.id) {
                return;
            }
            this.h = user;
            this.c.i(this.f.a(user, fqd.v0(null, fqd.t9, false), true));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        q28.f(this.a).b(this, q28.v5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        q28.f(this.a).n(this, q28.v5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = oo6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = w50.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
        lkb lkbVar = this.f;
        if (lkbVar != null) {
            try {
                nn nnVar = lkbVar.a;
                if (nnVar != null) {
                    int v0 = fqd.v0(null, fqd.t9, false);
                    Integer num = nnVar.J;
                    if (num == null || num.intValue() == v0) {
                        return;
                    }
                    nnVar.k(Integer.valueOf(v0));
                    j4b j4bVar = this.c;
                    if (j4bVar != null) {
                        j4bVar.invalidate();
                    }
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }
}
