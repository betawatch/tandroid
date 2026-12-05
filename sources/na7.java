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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class na7 extends FrameLayout implements nt7, evb {
    public static final ka7 n;
    public static final ka7 r;
    public final int a;
    public final bf0 b;
    public final gta c;
    public final TextView d;
    public final pc0 e;
    public final i9b f;
    public TLObject h;

    static {
        int i = lvb.y6;
        n = new ka7(R.drawable.msg_mini_checks, i);
        r = new ka7(R.drawable.mini_checklist_done_outline, i);
    }

    public na7(Context context) {
        super(context);
        this.a = nic.t0;
        this.e = new pc0((hvb) null);
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.setRoundRadius(pl.M(18.0f));
        gta gtaVar = new gta(context);
        this.c = gtaVar;
        gtaVar.setTextSize(16);
        gtaVar.setEllipsizeByGradient(!ag6.a0);
        gtaVar.setImportantForAccessibility(2);
        jwb.W(gtaVar, lvb.E8, null);
        gtaVar.setGravity(ag6.a0 ? 5 : 3);
        this.f = new i9b(this);
        gtaVar.setDrawablePadding(pl.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        jwb.X(textView, lvb.y6, null);
        textView.setGravity(ag6.a0 ? 5 : 3);
        if (ag6.a0) {
            addView(bf0Var, j0f.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(gtaVar, j0f.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, j0f.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
        } else {
            addView(bf0Var, j0f.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            addView(gtaVar, j0f.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
            addView(textView, j0f.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
        }
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        this.h = tLObject;
        cm a = this.f.a(tLObject, lvb.w0(null, lvb.z9, false), false);
        gta gtaVar = this.c;
        gtaVar.i(a);
        if (tLObject != null) {
            pc0 pc0Var = this.e;
            pc0Var.o(tLObject);
            this.b.n(lr5.m(this.a, 1, tLObject), "50_50", pc0Var, tLObject);
            gtaVar.l(ix2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            gtaVar.setTranslationY(pl.M(9.0f));
        } else {
            textView.setText(TextUtils.concat((z ? r : n).a(getContext(), null), ag6.O(i)));
            textView.setVisibility(0);
            gtaVar.setTranslationY(0.0f);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.z9));
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.r5) {
            TLRPC.User user = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            TLRPC.User user2 = tLObject instanceof TLRPC.User ? (TLRPC.User) tLObject : null;
            if (user2 == null || user == null || user2.id != user.id) {
                return;
            }
            this.h = user;
            this.c.i(this.f.a(user, lvb.w0(null, lvb.z9, false), true));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        rt7.f(this.a).b(this, rt7.r5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        rt7.f(this.a).n(this, rt7.r5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = ag6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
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

    @Override // evb
    public final void updateColors() {
        i9b i9bVar = this.f;
        if (i9bVar != null) {
            try {
                cm cmVar = i9bVar.a;
                if (cmVar != null) {
                    int w0 = lvb.w0(null, lvb.z9, false);
                    Integer num = cmVar.G;
                    if (num == null || num.intValue() == w0) {
                        return;
                    }
                    cmVar.k(Integer.valueOf(w0));
                    gta gtaVar = this.c;
                    if (gtaVar != null) {
                        gtaVar.invalidate();
                    }
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }
}
