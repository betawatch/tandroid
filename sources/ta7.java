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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ta7 extends FrameLayout implements ut7, kvb {
    public static final qa7 n;
    public static final qa7 r;
    public final int a;
    public final gf0 b;
    public final tta c;
    public final TextView d;
    public final uc0 e;
    public final r9b f;
    public TLObject h;

    static {
        int i = svb.y6;
        n = new qa7(R.drawable.msg_mini_checks, i);
        r = new qa7(R.drawable.mini_checklist_done_outline, i);
    }

    public ta7(Context context) {
        super(context);
        this.a = uic.t0;
        this.e = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.b = gf0Var;
        gf0Var.setRoundRadius(ul.M(18.0f));
        tta ttaVar = new tta(context);
        this.c = ttaVar;
        ttaVar.setTextSize(16);
        ttaVar.setEllipsizeByGradient(!fg6.a0);
        ttaVar.setImportantForAccessibility(2);
        qwb.W(ttaVar, svb.E8, null);
        ttaVar.setGravity(fg6.a0 ? 5 : 3);
        this.f = new r9b(this);
        ttaVar.setDrawablePadding(ul.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        qwb.X(textView, svb.y6, null);
        textView.setGravity(fg6.a0 ? 5 : 3);
        if (fg6.a0) {
            addView(gf0Var, n0f.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(ttaVar, n0f.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, n0f.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
        } else {
            addView(gf0Var, n0f.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            addView(ttaVar, n0f.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
            addView(textView, n0f.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
        }
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        this.h = tLObject;
        hm a = this.f.a(tLObject, svb.x0(null, svb.z9, false), false);
        tta ttaVar = this.c;
        ttaVar.i(a);
        if (tLObject != null) {
            uc0 uc0Var = this.e;
            uc0Var.o(tLObject);
            this.b.n(sr5.m(this.a, 1, tLObject), "50_50", uc0Var, tLObject);
            ttaVar.l(nx2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            ttaVar.setTranslationY(ul.M(9.0f));
        } else {
            textView.setText(TextUtils.concat((z ? r : n).a(getContext(), null), fg6.O(i)));
            textView.setVisibility(0);
            ttaVar.setTranslationY(0.0f);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.z9));
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.r5) {
            TLRPC.User user = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            TLRPC.User user2 = tLObject instanceof TLRPC.User ? (TLRPC.User) tLObject : null;
            if (user2 == null || user == null || user2.id != user.id) {
                return;
            }
            this.h = user;
            this.c.i(this.f.a(user, svb.x0(null, svb.z9, false), true));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        yt7.f(this.a).b(this, yt7.r5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        yt7.f(this.a).n(this, yt7.r5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = fg6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = f10.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30));
    }

    @Override // kvb
    public final void updateColors() {
        r9b r9bVar = this.f;
        if (r9bVar != null) {
            try {
                hm hmVar = r9bVar.a;
                if (hmVar != null) {
                    int x0 = svb.x0(null, svb.z9, false);
                    Integer num = hmVar.G;
                    if (num == null || num.intValue() == x0) {
                        return;
                    }
                    hmVar.k(Integer.valueOf(x0));
                    tta ttaVar = this.c;
                    if (ttaVar != null) {
                        ttaVar.invalidate();
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }
}
