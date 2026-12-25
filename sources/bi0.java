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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bi0 implements Runnable {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Object c;

    public bi0(ChatActivityEnterView chatActivityEnterView) {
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
                di0 di0Var = (di0) obj;
                if (di0Var.a && di0Var.getParent() != null && this.b == di0Var.c) {
                    di0Var.a = false;
                    if (di0Var.l()) {
                        try {
                            di0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        di0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                o12 o12Var = chatActivityEnterView.Y0;
                if (o12Var != null && (currentPage = o12Var.getCurrentPage()) != this.b) {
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
                        chatActivityEnterView.R(true);
                        break;
                    }
                }
                break;
            case 2:
                int i = this.b;
                aj2 aj2Var = (aj2) obj;
                go9 layoutManager = aj2Var.u1.getLayoutManager();
                if (layoutManager != null) {
                    int min = i > aj2Var.I1 ? Math.min(i + 1, aj2Var.p1.d.size() - 1) : Math.max(i - 1, 0);
                    ui2 ui2Var = aj2Var.z1;
                    ui2Var.a = min;
                    layoutManager.v0(ui2Var);
                }
                aj2Var.I1 = i;
                break;
            case 3:
                int i2 = this.b;
                ve8 ve8Var = (ve8) obj;
                if (((bi0) ve8Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) ve8Var.b).get(i2);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) ve8Var.c).get(i2);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    ve8Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) ve8Var.e).playTogether(arrayList);
                    ((AnimatorSet) ve8Var.e).addListener(new a58(this, (byte) 6));
                    ((AnimatorSet) ve8Var.e).start();
                    break;
                }
                break;
            case 4:
                cxa cxaVar = (cxa) obj;
                if (cxaVar.a && cxaVar.getParent() != null && this.b == cxaVar.c) {
                    cxaVar.a = false;
                    try {
                        cxaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i3 = cxaVar.h;
                    if (i3 >= 0) {
                        cxaVar.y.c(((CharSequence) cxaVar.I.get(i3)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    cxaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    break;
                }
                break;
            case 5:
                ((ftd) obj).b(this.b);
                break;
            default:
                ((b8g) obj).H.b(this.b);
                break;
        }
    }

    public /* synthetic */ bi0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public /* synthetic */ bi0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
