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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ah0 implements Runnable {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Object c;

    public ah0(ChatActivityEnterView chatActivityEnterView) {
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
                ch0 ch0Var = (ch0) obj;
                if (ch0Var.a && ch0Var.getParent() != null && this.b == ch0Var.c) {
                    ch0Var.a = false;
                    if (ch0Var.p()) {
                        try {
                            ch0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        ch0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                s02 s02Var = chatActivityEnterView.Y0;
                if (s02Var != null && (currentPage = s02Var.getCurrentPage()) != this.b) {
                    this.b = currentPage;
                    boolean z = chatActivityEnterView.p4;
                    boolean z2 = currentPage == 1 || currentPage == 2;
                    chatActivityEnterView.p4 = z2;
                    boolean z3 = chatActivityEnterView.q4;
                    chatActivityEnterView.q4 = currentPage == 0;
                    if (chatActivityEnterView.r4) {
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.b2(currentPage != 0 ? 1 : 2, true);
                            chatActivityEnterView.R();
                        } else if (!z2) {
                            chatActivityEnterView.c2(false, true, false, true);
                        }
                    }
                    if (z != chatActivityEnterView.p4 || z3 != chatActivityEnterView.q4) {
                        chatActivityEnterView.P(true);
                        break;
                    }
                }
                break;
            case 2:
                int i = this.b;
                yh2 yh2Var = (yh2) obj;
                nn9 layoutManager = yh2Var.u1.getLayoutManager();
                if (layoutManager != null) {
                    int min = i > yh2Var.I1 ? Math.min(i + 1, yh2Var.p1.d.size() - 1) : Math.max(i - 1, 0);
                    th2 th2Var = yh2Var.z1;
                    th2Var.a = min;
                    layoutManager.v0(th2Var);
                }
                yh2Var.I1 = i;
                break;
            case 3:
                int i2 = this.b;
                he8 he8Var = (he8) obj;
                if (((ah0) he8Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) he8Var.b).get(i2);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) he8Var.c).get(i2);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    he8Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) he8Var.e).playTogether(arrayList);
                    ((AnimatorSet) he8Var.e).addListener(new ra8(this, (byte) 4));
                    ((AnimatorSet) he8Var.e).start();
                    break;
                }
                break;
            case 4:
                mwa mwaVar = (mwa) obj;
                if (mwaVar.a && mwaVar.getParent() != null && this.b == mwaVar.c) {
                    mwaVar.a = false;
                    try {
                        mwaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i3 = mwaVar.h;
                    if (i3 >= 0) {
                        mwaVar.y.c(((CharSequence) mwaVar.I.get(i3)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    mwaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    break;
                }
                break;
            case 5:
                ((bsd) obj).b(this.b);
                break;
            default:
                ((y6g) obj).H.b(this.b);
                break;
        }
    }

    public /* synthetic */ ah0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public /* synthetic */ ah0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
