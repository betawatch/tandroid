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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jg0 implements Runnable {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Object c;

    public jg0(ChatActivityEnterView chatActivityEnterView) {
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
                mg0 mg0Var = (mg0) obj;
                if (mg0Var.a && mg0Var.getParent() != null && this.b == mg0Var.c) {
                    mg0Var.a = false;
                    if (mg0Var.p()) {
                        try {
                            mg0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        mg0Var.onTouchEvent(obtain);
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
                jg2 jg2Var = (jg2) obj;
                pe9 layoutManager = jg2Var.r1.getLayoutManager();
                if (layoutManager != null) {
                    int min = i > jg2Var.F1 ? Math.min(i + 1, jg2Var.m1.d.size() - 1) : Math.max(i - 1, 0);
                    eg2 eg2Var = jg2Var.w1;
                    eg2Var.a = min;
                    layoutManager.v0(eg2Var);
                }
                jg2Var.F1 = i;
                break;
            case 3:
                int i2 = this.b;
                q58 q58Var = (q58) obj;
                if (((jg0) q58Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) q58Var.b).get(i2);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) q58Var.c).get(i2);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    q58Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) q58Var.e).playTogether(arrayList);
                    ((AnimatorSet) q58Var.e).addListener(new m58(this, b2));
                    ((AnimatorSet) q58Var.e).start();
                    break;
                }
                break;
            case 4:
                kma kmaVar = (kma) obj;
                if (kmaVar.a && kmaVar.getParent() != null && this.b == kmaVar.c) {
                    kmaVar.a = false;
                    try {
                        kmaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i3 = kmaVar.h;
                    if (i3 >= 0) {
                        kmaVar.y.c(((CharSequence) kmaVar.F.get(i3)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    kmaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    break;
                }
                break;
            case 5:
                ((xed) obj).b(this.b);
                break;
            default:
                ((auf) obj).H.b(this.b);
                break;
        }
    }

    public /* synthetic */ jg0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public /* synthetic */ jg0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
