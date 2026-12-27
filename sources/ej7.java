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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ej7 extends FrameLayout implements a38, hrd {
    public static final bj7 n;
    public static final bj7 r;
    public final int a;
    public final vg0 b;
    public final i5b c;
    public final TextView d;
    public final je0 e;
    public final klb f;
    public TLObject h;

    static {
        int i = ord.s6;
        n = new bj7(R.drawable.msg_mini_checks, i);
        r = new bj7(R.drawable.mini_checklist_done_outline, i);
    }

    public ej7(Context context) {
        super(context);
        this.a = mfe.w0;
        this.e = new je0((krd) null);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(18.0f));
        i5b i5bVar = new i5b(context);
        this.c = i5bVar;
        i5bVar.setTextSize(16);
        i5bVar.setEllipsizeByGradient(!qo6.a0);
        i5bVar.setImportantForAccessibility(2);
        qsd.W(i5bVar, ord.y8, null);
        i5bVar.setGravity(qo6.a0 ? 5 : 3);
        this.f = new klb(this);
        i5bVar.setDrawablePadding(an.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        qsd.X(textView, ord.s6, null);
        textView.setGravity(qo6.a0 ? 5 : 3);
        if (qo6.a0) {
            addView(vg0Var, tzg.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(i5bVar, tzg.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, tzg.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
        } else {
            addView(vg0Var, tzg.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            addView(i5bVar, tzg.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
            addView(textView, tzg.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
        }
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        this.h = tLObject;
        nn a = this.f.a(tLObject, ord.v0(null, ord.t9, false), false);
        i5b i5bVar = this.c;
        i5bVar.i(a);
        if (tLObject != null) {
            je0 je0Var = this.e;
            je0Var.o(tLObject);
            this.b.m(oz5.m(this.a, 1, tLObject), "50_50", je0Var, tLObject);
            i5bVar.l(b03.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            i5bVar.setTranslationY(an.M(9.0f));
        } else {
            textView.setText(TextUtils.concat((z ? r : n).a(getContext(), null), qo6.O(i)));
            textView.setVisibility(0);
            i5bVar.setTranslationY(0.0f);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.t9));
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.v5) {
            TLRPC.User user = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            TLRPC.User user2 = tLObject instanceof TLRPC.User ? (TLRPC.User) tLObject : null;
            if (user2 == null || user == null || user2.id != user.id) {
                return;
            }
            this.h = user;
            this.c.i(this.f.a(user, ord.v0(null, ord.t9, false), true));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        e38.f(this.a).b(this, e38.v5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        e38.f(this.a).n(this, e38.v5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = qo6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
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

    @Override // hrd
    public final void updateColors() {
        klb klbVar = this.f;
        if (klbVar != null) {
            try {
                nn nnVar = klbVar.a;
                if (nnVar != null) {
                    int v0 = ord.v0(null, ord.t9, false);
                    Integer num = nnVar.J;
                    if (num == null || num.intValue() == v0) {
                        return;
                    }
                    nnVar.k(Integer.valueOf(v0));
                    i5b i5bVar = this.c;
                    if (i5bVar != null) {
                        i5bVar.invalidate();
                    }
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }
}
