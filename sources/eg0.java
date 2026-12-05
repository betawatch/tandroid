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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class eg0 implements Runnable {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Object c;

    public eg0(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 1;
        this.c = chatActivityEnterView;
        this.b = -1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int currentPage;
        byte b = this.a;
        Object obj = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                hg0 hg0Var = (hg0) obj;
                if (hg0Var.a && hg0Var.getParent() != null && this.b == hg0Var.c) {
                    hg0Var.a = false;
                    if (hg0Var.q()) {
                        try {
                            hg0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        hg0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                oz1 oz1Var = chatActivityEnterView.V0;
                if (oz1Var != null && (currentPage = oz1Var.getCurrentPage()) != this.b) {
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
                eg2 eg2Var = (eg2) obj;
                fe9 layoutManager = eg2Var.r1.getLayoutManager();
                if (layoutManager != null) {
                    int min = i > eg2Var.F1 ? Math.min(i + 1, eg2Var.m1.d.size() - 1) : Math.max(i - 1, 0);
                    zf2 zf2Var = eg2Var.w1;
                    zf2Var.a = min;
                    layoutManager.v0(zf2Var);
                }
                eg2Var.F1 = i;
                break;
            case 3:
                int i2 = this.b;
                i58 i58Var = (i58) obj;
                if (((eg0) i58Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) i58Var.b).get(i2);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) i58Var.c).get(i2);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    i58Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) i58Var.e).playTogether(arrayList);
                    ((AnimatorSet) i58Var.e).addListener(new e58(this, b2));
                    ((AnimatorSet) i58Var.e).start();
                    break;
                }
                break;
            case 4:
                yla ylaVar = (yla) obj;
                if (ylaVar.a && ylaVar.getParent() != null && this.b == ylaVar.c) {
                    ylaVar.a = false;
                    try {
                        ylaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i3 = ylaVar.h;
                    if (i3 >= 0) {
                        ylaVar.y.c(((CharSequence) ylaVar.F.get(i3)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    ylaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    break;
                }
                break;
            case 5:
                ((red) obj).b(this.b);
                break;
            default:
                ((utf) obj).H.b(this.b);
                break;
        }
    }

    public /* synthetic */ eg0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public /* synthetic */ eg0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
