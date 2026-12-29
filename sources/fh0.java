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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fh0 implements Runnable {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Object c;

    public fh0(ChatActivityEnterView chatActivityEnterView) {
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
                hh0 hh0Var = (hh0) obj;
                if (hh0Var.a && hh0Var.getParent() != null && this.b == hh0Var.c) {
                    hh0Var.a = false;
                    if (hh0Var.o()) {
                        try {
                            hh0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        hh0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                pz1 pz1Var = chatActivityEnterView.Y0;
                if (pz1Var != null && (currentPage = pz1Var.getCurrentPage()) != this.b) {
                    this.b = currentPage;
                    boolean z = chatActivityEnterView.p4;
                    boolean z2 = currentPage == 1 || currentPage == 2;
                    chatActivityEnterView.p4 = z2;
                    boolean z3 = chatActivityEnterView.q4;
                    chatActivityEnterView.q4 = currentPage == 0;
                    if (chatActivityEnterView.r4) {
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(currentPage != 0 ? 1 : 2, true);
                            chatActivityEnterView.S();
                        } else if (!z2) {
                            chatActivityEnterView.g2(false, true, false, true);
                        }
                    }
                    if (z != chatActivityEnterView.p4 || z3 != chatActivityEnterView.q4) {
                        chatActivityEnterView.Q(true);
                        break;
                    }
                }
                break;
            case 2:
                int i = this.b;
                ig2 ig2Var = (ig2) obj;
                nh9 layoutManager = ig2Var.u1.getLayoutManager();
                if (layoutManager != null) {
                    int min = i > ig2Var.I1 ? Math.min(i + 1, ig2Var.p1.d.size() - 1) : Math.max(i - 1, 0);
                    dg2 dg2Var = ig2Var.z1;
                    dg2Var.a = min;
                    layoutManager.v0(dg2Var);
                }
                ig2Var.I1 = i;
                break;
            case 3:
                int i2 = this.b;
                m98 m98Var = (m98) obj;
                if (((fh0) m98Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) m98Var.b).get(i2);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) m98Var.c).get(i2);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    m98Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) m98Var.e).playTogether(arrayList);
                    ((AnimatorSet) m98Var.e).addListener(new my7(this, (byte) 7));
                    ((AnimatorSet) m98Var.e).start();
                    break;
                }
                break;
            case 4:
                fpa fpaVar = (fpa) obj;
                if (fpaVar.a && fpaVar.getParent() != null && this.b == fpaVar.c) {
                    fpaVar.a = false;
                    try {
                        fpaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i3 = fpaVar.h;
                    if (i3 >= 0) {
                        fpaVar.y.e(((CharSequence) fpaVar.I.get(i3)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    fpaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    break;
                }
                break;
            case 5:
                ((y7g) obj).b(this.b);
                break;
            default:
                ((smi) obj).H.b(this.b);
                break;
        }
    }

    public /* synthetic */ fh0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public /* synthetic */ fh0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
