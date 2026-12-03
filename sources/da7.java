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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class da7 extends FrameLayout implements as7, ptb {
    public static final aa7 n;
    public static final aa7 r;
    public final int a;
    public final bf0 b;
    public final ura c;
    public final TextView d;
    public final pc0 e;
    public final v7b f;
    public TLObject h;

    static {
        int i = wtb.y6;
        n = new aa7(R.drawable.msg_mini_checks, i);
        r = new aa7(R.drawable.mini_checklist_done_outline, i);
    }

    public da7(Context context) {
        super(context);
        this.a = ygc.t0;
        this.e = new pc0((stb) null);
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.setRoundRadius(pl.M(18.0f));
        ura uraVar = new ura(context);
        this.c = uraVar;
        uraVar.setTextSize(16);
        uraVar.setEllipsizeByGradient(!qf6.a0);
        uraVar.setImportantForAccessibility(2);
        uub.W(uraVar, wtb.E8, null);
        uraVar.setGravity(qf6.a0 ? 5 : 3);
        this.f = new v7b(this);
        uraVar.setDrawablePadding(pl.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        uub.X(textView, wtb.y6, null);
        textView.setGravity(qf6.a0 ? 5 : 3);
        if (qf6.a0) {
            addView(bf0Var, sye.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(uraVar, sye.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, sye.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
        } else {
            addView(bf0Var, sye.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            addView(uraVar, sye.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
            addView(textView, sye.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
        }
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        this.h = tLObject;
        cm a = this.f.a(tLObject, wtb.w0(null, wtb.z9, false), false);
        ura uraVar = this.c;
        uraVar.i(a);
        if (tLObject != null) {
            pc0 pc0Var = this.e;
            pc0Var.o(tLObject);
            this.b.n(er5.m(this.a, 1, tLObject), "50_50", pc0Var, tLObject);
            uraVar.l(jx2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            uraVar.setTranslationY(pl.M(9.0f));
        } else {
            textView.setText(TextUtils.concat((z ? r : n).a(getContext(), null), qf6.O(i)));
            textView.setVisibility(0);
            uraVar.setTranslationY(0.0f);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.z9));
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.p5) {
            TLRPC.User user = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            TLRPC.User user2 = tLObject instanceof TLRPC.User ? (TLRPC.User) tLObject : null;
            if (user2 == null || user == null || user2.id != user.id) {
                return;
            }
            this.h = user;
            this.c.i(this.f.a(user, wtb.w0(null, wtb.z9, false), true));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        es7.f(this.a).b(this, es7.p5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        es7.f(this.a).n(this, es7.p5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = qf6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = a10.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        v7b v7bVar = this.f;
        if (v7bVar != null) {
            try {
                cm cmVar = v7bVar.a;
                if (cmVar != null) {
                    int w0 = wtb.w0(null, wtb.z9, false);
                    Integer num = cmVar.G;
                    if (num == null || num.intValue() == w0) {
                        return;
                    }
                    cmVar.k(Integer.valueOf(w0));
                    ura uraVar = this.c;
                    if (uraVar != null) {
                        uraVar.invalidate();
                    }
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
