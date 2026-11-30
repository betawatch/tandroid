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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gf0 implements Runnable {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Object c;

    public gf0(ChatActivityEnterView chatActivityEnterView) {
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
                jf0 jf0Var = (jf0) obj;
                if (jf0Var.a && jf0Var.getParent() != null && this.b == jf0Var.c) {
                    jf0Var.a = false;
                    if (jf0Var.q()) {
                        try {
                            jf0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        jf0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                py1 py1Var = chatActivityEnterView.V0;
                if (py1Var != null && (currentPage = py1Var.getCurrentPage()) != this.b) {
                    this.b = currentPage;
                    boolean z = chatActivityEnterView.m4;
                    boolean z2 = currentPage == 1 || currentPage == 2;
                    chatActivityEnterView.m4 = z2;
                    boolean z3 = chatActivityEnterView.n4;
                    chatActivityEnterView.n4 = currentPage == 0;
                    if (chatActivityEnterView.o4) {
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Z1(currentPage != 0 ? 1 : 2, true);
                            chatActivityEnterView.Q();
                        } else if (!z2) {
                            chatActivityEnterView.a2(false, true, false, true);
                        }
                    }
                    if (z != chatActivityEnterView.m4 || z3 != chatActivityEnterView.n4) {
                        chatActivityEnterView.P(true);
                        break;
                    }
                }
                break;
            case 2:
                int i = this.b;
                xe2 xe2Var = (xe2) obj;
                y99 layoutManager = xe2Var.v1.getLayoutManager();
                if (layoutManager != null) {
                    int min = i > xe2Var.J1 ? Math.min(i + 1, xe2Var.q1.d.size() - 1) : Math.max(i - 1, 0);
                    se2 se2Var = xe2Var.A1;
                    se2Var.a = min;
                    layoutManager.v0(se2Var);
                }
                xe2Var.J1 = i;
                break;
            case 3:
                int i2 = this.b;
                z08 z08Var = (z08) obj;
                if (((gf0) z08Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) z08Var.b).get(i2);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) z08Var.c).get(i2);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    z08Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) z08Var.e).playTogether(arrayList);
                    ((AnimatorSet) z08Var.e).addListener(new yd5((Object) this, (byte) 25));
                    ((AnimatorSet) z08Var.e).start();
                    break;
                }
                break;
            case 4:
                pha phaVar = (pha) obj;
                if (phaVar.a && phaVar.getParent() != null && this.b == phaVar.c) {
                    phaVar.a = false;
                    try {
                        phaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i3 = phaVar.h;
                    if (i3 >= 0) {
                        phaVar.y.c(((CharSequence) phaVar.F.get(i3)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    phaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    break;
                }
                break;
            case 5:
                ((i9d) obj).b(this.b);
                break;
            default:
                ((lof) obj).H.b(this.b);
                break;
        }
    }

    public /* synthetic */ gf0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public /* synthetic */ gf0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
