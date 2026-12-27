// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pp4 extends d01 implements m28 {
    public static final /* synthetic */ int v1 = 0;
    public int k1;
    public final cw l1;
    public final la2 m1;
    public final TextView n1;
    public AnimatorSet o1;
    public final View p1;
    public int q1;
    public boolean r1;
    public nq2 s1;
    public final ArrayList t1;
    public final ArrayList u1;

    public pp4(yp3 yp3Var, ArrayList arrayList) {
        super(yp3Var.getParentActivity(), false);
        D();
        this.u1 = arrayList;
        this.t1 = new ArrayList(yp3Var.getMessagesController().L0);
        int i = 0;
        while (true) {
            byte b = 1;
            if (i >= this.t1.size()) {
                Activity parentActivity = yp3Var.getParentActivity();
                me2 me2Var = new me2(this, parentActivity);
                this.b = me2Var;
                me2Var.setWillNotDraw(false);
                ViewGroup viewGroup = this.b;
                int i2 = this.v0;
                viewGroup.setPadding(i2, 0, i2, 0);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, an.i1(), 51);
                layoutParams.topMargin = an.M(48.0f);
                View view = new View(parentActivity);
                this.p1 = view;
                hrd.h(fqd.P5, null, view);
                view.setAlpha(0.0f);
                view.setVisibility(4);
                view.setTag(1);
                this.b.addView(view, layoutParams);
                cw cwVar = new cw((byte) 20, (Context) parentActivity, (Object) this);
                this.l1 = cwVar;
                cwVar.setTag(14);
                getContext();
                cwVar.setLayoutManager(new vh6(1, false));
                la2 la2Var = new la2(this, parentActivity, (byte) 4);
                this.m1 = la2Var;
                cwVar.setAdapter(la2Var);
                cwVar.setVerticalScrollBarEnabled(false);
                cwVar.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
                cwVar.setClipToPadding(false);
                hrd.l(cwVar, 21, fqd.u5, null);
                cwVar.setOnScrollListener(new ss2(this, (byte) 14));
                cwVar.setOnItemClickListener(new to4(this, b));
                this.b.addView(cwVar, hyg.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
                TextView textView = new TextView(parentActivity);
                this.n1 = textView;
                textView.setLines(1);
                textView.setSingleLine(true);
                hrd.X(textView, fqd.d5, null);
                textView.setTextSize(1, 20.0f);
                hrd.G(textView, fqd.e5, null);
                hrd.C(textView, fqd.f5, null);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setPadding(an.M(24.0f), 0, an.M(24.0f), 0);
                textView.setGravity(16);
                textView.setText(oo6.M0(2131750716, null));
                textView.setTypeface(an.o());
                this.b.addView(textView, hyg.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
                q28.e().b(this, q28.r4);
                return;
            }
            if (((cp7) this.t1.get(i)).d()) {
                this.t1.remove(i);
                i--;
            }
            i++;
        }
    }

    public static ArrayList z0(e eVar, cp7 cp7Var, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (cm3.B(longValue)) {
                TLRPC.EncryptedChat c1 = eVar.getMessagesController().c1(Integer.valueOf((int) (longValue & 4294967295L)));
                if (c1 != null) {
                    longValue = c1.user_id;
                    if (arrayList2.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (cp7Var != null) {
                if (z) {
                    if (cp7Var.h.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else if (cp7Var.i.contains(Long.valueOf(longValue))) {
                    continue;
                }
            }
            arrayList2.add(Long.valueOf(longValue));
            if (z2) {
                break;
            }
        }
        return arrayList2;
    }

    public final void A0(boolean z) {
        Integer num;
        View view = this.p1;
        Object tag = view.getTag();
        if (z) {
            if (tag == null) {
                return;
            } else {
                num = null;
            }
        } else if (tag != null) {
            return;
        } else {
            num = 1;
        }
        view.setTag(num);
        byte b = 0;
        if (z) {
            view.setVisibility(0);
        }
        AnimatorSet animatorSet = this.o1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.o1 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.o1.setDuration(150L);
        this.o1.addListener(new op4(b, this, z));
        this.o1.start();
    }

    public final void B0() {
        cw cwVar = this.l1;
        int childCount = cwVar.getChildCount();
        View view = this.p1;
        TextView textView = this.n1;
        if (childCount <= 0) {
            int paddingTop = cwVar.getPaddingTop();
            this.q1 = paddingTop;
            cwVar.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.q1);
            view.setTranslationY(this.q1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = cwVar.getChildAt(0);
        zm9 zm9Var = (zm9) cwVar.J(childAt);
        int top = childAt.getTop();
        if (top < 0 || zm9Var == null || zm9Var.b() != 0) {
            A0(true);
        } else {
            A0(false);
            i = top;
        }
        if (this.q1 != i) {
            this.q1 = i;
            cwVar.setTopGlowOffset(i);
            textView.setTranslationY(this.q1);
            view.setTranslationY(this.q1);
            this.b.invalidate();
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.r4) {
            an.e0(this.l1, new wo0((byte) 11));
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        q28.e().n(this, q28.r4);
    }

    @Override // d01
    public final void m0() {
        super.m0();
        cw cwVar = this.l1;
        if (cwVar != null) {
            try {
                int u0 = fqd.u0(fqd.xi, this.K0);
                if (u0 != this.k1) {
                    this.k1 = u0;
                    for (int i = 0; i < cwVar.getChildCount(); i++) {
                        View childAt = cwVar.getChildAt(i);
                        if ((childAt instanceof xz0) && ((xz0) childAt).getTextView() != null) {
                            ((xz0) childAt).getTextView().setEmojiColor(u0);
                        }
                    }
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    @Override // d01
    public final boolean z() {
        return false;
    }
}
