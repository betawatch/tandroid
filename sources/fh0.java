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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                oz1 oz1Var = chatActivityEnterView.Y0;
                if (oz1Var != null && (currentPage = oz1Var.getCurrentPage()) != this.b) {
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
                hg2 hg2Var = (hg2) obj;
                vf9 layoutManager = hg2Var.u1.getLayoutManager();
                if (layoutManager != null) {
                    int min = i > hg2Var.I1 ? Math.min(i + 1, hg2Var.p1.d.size() - 1) : Math.max(i - 1, 0);
                    cg2 cg2Var = hg2Var.z1;
                    cg2Var.a = min;
                    layoutManager.v0(cg2Var);
                }
                hg2Var.I1 = i;
                break;
            case 3:
                int i2 = this.b;
                v78 v78Var = (v78) obj;
                if (((fh0) v78Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) v78Var.b).get(i2);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) v78Var.c).get(i2);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    v78Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) v78Var.e).playTogether(arrayList);
                    ((AnimatorSet) v78Var.e).addListener(new gx7(this, (byte) 7));
                    ((AnimatorSet) v78Var.e).start();
                    break;
                }
                break;
            case 4:
                kna knaVar = (kna) obj;
                if (knaVar.a && knaVar.getParent() != null && this.b == knaVar.c) {
                    knaVar.a = false;
                    try {
                        knaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i3 = knaVar.h;
                    if (i3 >= 0) {
                        knaVar.y.e(((CharSequence) knaVar.I.get(i3)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    knaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    break;
                }
                break;
            case 5:
                ((e4g) obj).b(this.b);
                break;
            default:
                ((yii) obj).H.b(this.b);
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
