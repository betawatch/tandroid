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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qf0 implements Runnable {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Object c;

    public qf0(ChatActivityEnterView chatActivityEnterView) {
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
                tf0 tf0Var = (tf0) obj;
                if (tf0Var.a && tf0Var.getParent() != null && this.b == tf0Var.c) {
                    tf0Var.a = false;
                    if (tf0Var.q()) {
                        try {
                            tf0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        tf0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                bz1 bz1Var = chatActivityEnterView.V0;
                if (bz1Var != null && (currentPage = bz1Var.getCurrentPage()) != this.b) {
                    this.b = currentPage;
                    boolean z = chatActivityEnterView.m4;
                    boolean z2 = currentPage == 1 || currentPage == 2;
                    chatActivityEnterView.m4 = z2;
                    boolean z3 = chatActivityEnterView.n4;
                    chatActivityEnterView.n4 = currentPage == 0;
                    if (chatActivityEnterView.o4) {
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Z1(currentPage != 0 ? 1 : 2, true);
                            chatActivityEnterView.R();
                        } else if (!z2) {
                            chatActivityEnterView.a2(false, true, false, true);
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
                rf2 rf2Var = (rf2) obj;
                jc9 layoutManager = rf2Var.r1.getLayoutManager();
                if (layoutManager != null) {
                    int min = i > rf2Var.F1 ? Math.min(i + 1, rf2Var.m1.d.size() - 1) : Math.max(i - 1, 0);
                    mf2 mf2Var = rf2Var.w1;
                    mf2Var.a = min;
                    layoutManager.v0(mf2Var);
                }
                rf2Var.F1 = i;
                break;
            case 3:
                int i2 = this.b;
                j38 j38Var = (j38) obj;
                if (((qf0) j38Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) j38Var.b).get(i2);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) j38Var.c).get(i2);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    j38Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) j38Var.e).playTogether(arrayList);
                    ((AnimatorSet) j38Var.e).addListener(new gd5((Object) this, (byte) 27));
                    ((AnimatorSet) j38Var.e).start();
                    break;
                }
                break;
            case 4:
                aka akaVar = (aka) obj;
                if (akaVar.a && akaVar.getParent() != null && this.b == akaVar.c) {
                    akaVar.a = false;
                    try {
                        akaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i3 = akaVar.h;
                    if (i3 >= 0) {
                        akaVar.y.c(((CharSequence) akaVar.F.get(i3)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    akaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    break;
                }
                break;
            case 5:
                ((dcd) obj).b(this.b);
                break;
            default:
                ((frf) obj).H.b(this.b);
                break;
        }
    }

    public /* synthetic */ qf0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public /* synthetic */ qf0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
