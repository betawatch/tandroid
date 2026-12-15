// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pg0 implements Runnable {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Object c;

    public pg0(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 1;
        this.c = chatActivityEnterView;
        this.b = -1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int currentPage;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                rg0 rg0Var = (rg0) obj;
                if (rg0Var.a && rg0Var.getParent() != null && this.b == rg0Var.c) {
                    rg0Var.a = false;
                    if (rg0Var.o()) {
                        try {
                            rg0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        rg0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                tz1 tz1Var = chatActivityEnterView.V0;
                if (tz1Var != null && (currentPage = tz1Var.getCurrentPage()) != this.b) {
                    this.b = currentPage;
                    boolean z = chatActivityEnterView.m4;
                    boolean z2 = currentPage == 1 || currentPage == 2;
                    chatActivityEnterView.m4 = z2;
                    boolean z3 = chatActivityEnterView.n4;
                    chatActivityEnterView.n4 = currentPage == 0;
                    if (chatActivityEnterView.o4) {
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Y1(currentPage != 0 ? 1 : 2, true);
                            chatActivityEnterView.R();
                        } else if (!z2) {
                            chatActivityEnterView.Z1(false, true, false, true);
                        }
                    }
                    if (z != chatActivityEnterView.m4 || z3 != chatActivityEnterView.n4) {
                        chatActivityEnterView.Q(true);
                        break;
                    }
                }
                break;
            case 2:
                int i = this.b;
                vg2 vg2Var = (vg2) obj;
                pg9 layoutManager = vg2Var.r1.getLayoutManager();
                if (layoutManager != null) {
                    int min = i > vg2Var.F1 ? Math.min(i + 1, vg2Var.m1.d.size() - 1) : Math.max(i - 1, 0);
                    qg2 qg2Var = vg2Var.w1;
                    qg2Var.a = min;
                    layoutManager.v0(qg2Var);
                }
                vg2Var.F1 = i;
                break;
            case 3:
                int i2 = this.b;
                o78 o78Var = (o78) obj;
                if (((pg0) o78Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) o78Var.b).get(i2);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) o78Var.c).get(i2);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    o78Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) o78Var.e).playTogether(arrayList);
                    ((AnimatorSet) o78Var.e).addListener(new b48(this, (byte) 4));
                    ((AnimatorSet) o78Var.e).start();
                    break;
                }
                break;
            case 4:
                loa loaVar = (loa) obj;
                if (loaVar.a && loaVar.getParent() != null && this.b == loaVar.c) {
                    loaVar.a = false;
                    try {
                        loaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i3 = loaVar.h;
                    if (i3 >= 0) {
                        loaVar.y.c(((CharSequence) loaVar.F.get(i3)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    loaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    break;
                }
                break;
            case 5:
                ((khd) obj).b(this.b);
                break;
            default:
                ((owf) obj).H.b(this.b);
                break;
        }
    }

    public /* synthetic */ pg0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public /* synthetic */ pg0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
