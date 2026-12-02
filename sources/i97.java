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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class i97 extends FrameLayout implements kr7, xsb {
    public static final f97 n;
    public static final f97 r;
    public final int a;
    public final ne0 b;
    public final era c;
    public final TextView d;
    public final bc0 e;
    public final c7b f;
    public TLObject h;

    static {
        int i = etb.y6;
        n = new f97(R.drawable.msg_mini_checks, i);
        r = new f97(R.drawable.mini_checklist_done_outline, i);
    }

    public i97(Context context) {
        super(context);
        this.a = dgc.t0;
        this.e = new bc0((atb) null);
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(18.0f));
        era eraVar = new era(context);
        this.c = eraVar;
        eraVar.setTextSize(16);
        eraVar.setEllipsizeByGradient(!ue6.a0);
        eraVar.setImportantForAccessibility(2);
        cub.W(eraVar, etb.E8, null);
        eraVar.setGravity(ue6.a0 ? 5 : 3);
        this.f = new c7b(this);
        eraVar.setDrawablePadding(gl.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        cub.X(textView, etb.y6, null);
        textView.setGravity(ue6.a0 ? 5 : 3);
        if (ue6.a0) {
            addView(ne0Var, vxe.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(eraVar, vxe.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, vxe.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
        } else {
            addView(ne0Var, vxe.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            addView(eraVar, vxe.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
            addView(textView, vxe.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
        }
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        this.h = tLObject;
        tl a = this.f.a(tLObject, etb.w0(null, etb.z9, false), false);
        era eraVar = this.c;
        eraVar.i(a);
        if (tLObject != null) {
            bc0 bc0Var = this.e;
            bc0Var.o(tLObject);
            this.b.n(iq5.m(this.a, 1, tLObject), "50_50", bc0Var, tLObject);
            eraVar.l(pw2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            eraVar.setTranslationY(gl.M(9.0f));
        } else {
            textView.setText(TextUtils.concat((z ? r : n).a(getContext(), null), ue6.O(i)));
            textView.setVisibility(0);
            eraVar.setTranslationY(0.0f);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.z9));
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.p5) {
            TLRPC.User user = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            TLRPC.User user2 = tLObject instanceof TLRPC.User ? (TLRPC.User) tLObject : null;
            if (user2 == null || user == null || user2.id != user.id) {
                return;
            }
            this.h = user;
            this.c.i(this.f.a(user, etb.w0(null, etb.z9, false), true));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        or7.f(this.a).b(this, or7.p5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        or7.f(this.a).n(this, or7.p5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = ue6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = m00.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
    }

    @Override // xsb
    public final void updateColors() {
        c7b c7bVar = this.f;
        if (c7bVar != null) {
            try {
                tl tlVar = c7bVar.a;
                if (tlVar != null) {
                    int w0 = etb.w0(null, etb.z9, false);
                    Integer num = tlVar.G;
                    if (num == null || num.intValue() == w0) {
                        return;
                    }
                    tlVar.k(Integer.valueOf(w0));
                    era eraVar = this.c;
                    if (eraVar != null) {
                        eraVar.invalidate();
                    }
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }
}
