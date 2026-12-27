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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qp4 extends d01 implements a38 {
    public static final /* synthetic */ int v1 = 0;
    public int k1;
    public final cw l1;
    public final ma2 m1;
    public final TextView n1;
    public AnimatorSet o1;
    public final View p1;
    public int q1;
    public boolean r1;
    public oq2 s1;
    public final ArrayList t1;
    public final ArrayList u1;

    public qp4(zp3 zp3Var, ArrayList arrayList) {
        super(zp3Var.getParentActivity(), false);
        D();
        this.u1 = arrayList;
        this.t1 = new ArrayList(zp3Var.getMessagesController().L0);
        int i = 0;
        while (true) {
            byte b = 1;
            if (i >= this.t1.size()) {
                Activity parentActivity = zp3Var.getParentActivity();
                ne2 ne2Var = new ne2(this, parentActivity);
                this.b = ne2Var;
                ne2Var.setWillNotDraw(false);
                ViewGroup viewGroup = this.b;
                int i2 = this.v0;
                viewGroup.setPadding(i2, 0, i2, 0);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, an.i1(), 51);
                layoutParams.topMargin = an.M(48.0f);
                View view = new View(parentActivity);
                this.p1 = view;
                qsd.h(ord.P5, null, view);
                view.setAlpha(0.0f);
                view.setVisibility(4);
                view.setTag(1);
                this.b.addView(view, layoutParams);
                cw cwVar = new cw((byte) 20, (Context) parentActivity, (Object) this);
                this.l1 = cwVar;
                cwVar.setTag(14);
                getContext();
                cwVar.setLayoutManager(new xh6(1, false));
                ma2 ma2Var = new ma2(this, parentActivity, (byte) 4);
                this.m1 = ma2Var;
                cwVar.setAdapter(ma2Var);
                cwVar.setVerticalScrollBarEnabled(false);
                cwVar.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
                cwVar.setClipToPadding(false);
                qsd.l(cwVar, 21, ord.u5, null);
                cwVar.setOnScrollListener(new ts2(this, (byte) 14));
                cwVar.setOnItemClickListener(new uo4(this, b));
                this.b.addView(cwVar, tzg.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
                TextView textView = new TextView(parentActivity);
                this.n1 = textView;
                textView.setLines(1);
                textView.setSingleLine(true);
                qsd.X(textView, ord.d5, null);
                textView.setTextSize(1, 20.0f);
                qsd.G(textView, ord.e5, null);
                qsd.C(textView, ord.f5, null);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setPadding(an.M(24.0f), 0, an.M(24.0f), 0);
                textView.setGravity(16);
                textView.setText(qo6.M0(2131750716, null));
                textView.setTypeface(an.o());
                this.b.addView(textView, tzg.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
                e38.e().b(this, e38.r4);
                return;
            }
            if (((qp7) this.t1.get(i)).d()) {
                this.t1.remove(i);
                i--;
            }
            i++;
        }
    }

    public static ArrayList z0(e eVar, qp7 qp7Var, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (dm3.B(longValue)) {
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
            if (qp7Var != null) {
                if (z) {
                    if (qp7Var.h.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else if (qp7Var.i.contains(Long.valueOf(longValue))) {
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
        this.o1.addListener(new pp4(b, this, z));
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
        yn9 yn9Var = (yn9) cwVar.J(childAt);
        int top = childAt.getTop();
        if (top < 0 || yn9Var == null || yn9Var.b() != 0) {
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

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.r4) {
            an.e0(this.l1, new wo0((byte) 11));
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        e38.e().n(this, e38.r4);
    }

    @Override // d01
    public final void m0() {
        super.m0();
        cw cwVar = this.l1;
        if (cwVar != null) {
            try {
                int u0 = ord.u0(ord.xi, this.K0);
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
                mk4.g(e, true);
            }
        }
    }

    @Override // d01
    public final boolean z() {
        return false;
    }
}
