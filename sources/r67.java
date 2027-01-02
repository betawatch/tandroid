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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r67 extends FrameLayout implements fq7, xue {
    public static final o67 n;
    public static final o67 r;
    public final int a;
    public final vf0 b;
    public final nka c;
    public final TextView d;
    public final md0 e;
    public final u38 f;
    public TLObject h;

    static {
        int i = eve.s6;
        n = new o67(R.drawable.msg_mini_checks, i);
        r = new o67(R.drawable.mini_checklist_done_outline, i);
    }

    public r67(Context context) {
        super(context);
        this.a = yhf.w0;
        this.e = new md0((ave) null);
        vf0 vf0Var = new vf0(context);
        this.b = vf0Var;
        vf0Var.setRoundRadius(pm.M(18.0f));
        nka nkaVar = new nka(context);
        this.c = nkaVar;
        nkaVar.setTextSize(16);
        nkaVar.setEllipsizeByGradient(!md6.a0);
        nkaVar.setImportantForAccessibility(2);
        fwe.W(nkaVar, eve.y8, null);
        nkaVar.setGravity(md6.a0 ? 5 : 3);
        this.f = new u38(this);
        nkaVar.setDrawablePadding(pm.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        fwe.X(textView, eve.s6, null);
        textView.setGravity(md6.a0 ? 5 : 3);
        if (md6.a0) {
            addView(vf0Var, f2i.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(nkaVar, f2i.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, f2i.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
        } else {
            addView(vf0Var, f2i.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            addView(nkaVar, f2i.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
            addView(textView, f2i.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
        }
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        this.h = tLObject;
        cn s0 = this.f.s0(tLObject, eve.v0(null, eve.t9, false), false);
        nka nkaVar = this.c;
        nkaVar.i(s0);
        if (tLObject != null) {
            md0 md0Var = this.e;
            md0Var.q(tLObject);
            this.b.m(vo5.m(this.a, 1, tLObject), "50_50", md0Var, tLObject);
            nkaVar.l(wu2.p(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            nkaVar.setTranslationY(pm.M(9.0f));
        } else {
            textView.setText(TextUtils.concat((z ? r : n).a(getContext(), null), md6.O(i)));
            textView.setVisibility(0);
            nkaVar.setTranslationY(0.0f);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.t9));
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.v5) {
            w8d w8dVar = (w8d) objArr[0];
            TLObject tLObject = this.h;
            w8d w8dVar2 = tLObject instanceof w8d ? (w8d) tLObject : null;
            if (w8dVar2 == null || w8dVar == null || w8dVar2.id != w8dVar.id) {
                return;
            }
            this.h = w8dVar;
            this.c.i(this.f.s0(w8dVar, eve.v0(null, eve.t9, false), true));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((cn) this.f.b).a();
        jq7.f(this.a).b(this, jq7.v5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((cn) this.f.b).b();
        jq7.f(this.a).n(this, jq7.v5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = md6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = b50.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        u38 u38Var = this.f;
        if (u38Var != null) {
            try {
                cn cnVar = (cn) u38Var.b;
                if (cnVar != null) {
                    int v0 = eve.v0(null, eve.t9, false);
                    Integer num = cnVar.J;
                    if (num == null || num.intValue() == v0) {
                        return;
                    }
                    cnVar.k(Integer.valueOf(v0));
                    nka nkaVar = this.c;
                    if (nkaVar != null) {
                        nkaVar.invalidate();
                    }
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }
}
