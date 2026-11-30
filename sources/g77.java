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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g77 extends FrameLayout implements ap7, hqb {
    public static final d77 n;
    public static final d77 r;
    public final int a;
    public final de0 b;
    public final qoa c;
    public final TextView d;
    public final rb0 e;
    public final q4b f;
    public TLObject h;

    static {
        int i = pqb.y6;
        n = new d77(R.drawable.msg_mini_checks, i);
        r = new d77(R.drawable.mini_checklist_done_outline, i);
    }

    public g77(Context context) {
        super(context);
        this.a = pdc.t0;
        this.e = new rb0((kqb) null);
        de0 de0Var = new de0(context);
        this.b = de0Var;
        de0Var.setRoundRadius(gl.M(18.0f));
        qoa qoaVar = new qoa(context);
        this.c = qoaVar;
        qoaVar.setTextSize(16);
        qoaVar.setEllipsizeByGradient(!sc6.a0);
        qoaVar.setImportantForAccessibility(2);
        nrb.W(qoaVar, pqb.E8, null);
        qoaVar.setGravity(sc6.a0 ? 5 : 3);
        this.f = new q4b(this);
        qoaVar.setDrawablePadding(gl.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        nrb.X(textView, pqb.y6, null);
        textView.setGravity(sc6.a0 ? 5 : 3);
        if (sc6.a0) {
            addView(de0Var, que.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(qoaVar, que.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, que.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
        } else {
            addView(de0Var, que.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            addView(qoaVar, que.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
            addView(textView, que.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
        }
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        this.h = tLObject;
        tl a = this.f.a(tLObject, pqb.w0(null, pqb.z9, false), false);
        qoa qoaVar = this.c;
        qoaVar.i(a);
        if (tLObject != null) {
            rb0 rb0Var = this.e;
            rb0Var.o(tLObject);
            this.b.n(io5.m(this.a, 1, tLObject), "50_50", rb0Var, tLObject);
            qoaVar.l(uv2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            qoaVar.setTranslationY(gl.M(9.0f));
        } else {
            textView.setText(TextUtils.concat((z ? r : n).a(getContext(), null), sc6.O(i)));
            textView.setVisibility(0);
            qoaVar.setTranslationY(0.0f);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.z9));
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.p5) {
            TLRPC.User user = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            TLRPC.User user2 = tLObject instanceof TLRPC.User ? (TLRPC.User) tLObject : null;
            if (user2 == null || user == null || user2.id != user.id) {
                return;
            }
            this.h = user;
            this.c.i(this.f.a(user, pqb.w0(null, pqb.z9, false), true));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        ep7.f(this.a).b(this, ep7.p5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        ep7.f(this.a).n(this, ep7.p5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = sc6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = b00.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
    }

    @Override // hqb
    public final void updateColors() {
        q4b q4bVar = this.f;
        if (q4bVar != null) {
            try {
                tl tlVar = q4bVar.a;
                if (tlVar != null) {
                    int w0 = pqb.w0(null, pqb.z9, false);
                    Integer num = tlVar.G;
                    if (num == null || num.intValue() == w0) {
                        return;
                    }
                    tlVar.k(Integer.valueOf(w0));
                    qoa qoaVar = this.c;
                    if (qoaVar != null) {
                        qoaVar.invalidate();
                    }
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }
}
