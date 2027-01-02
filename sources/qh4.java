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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qh4 extends ny0 implements fq7 {
    public static final /* synthetic */ int v1 = 0;
    public int k1;
    public final pv l1;
    public final st m1;
    public final TextView n1;
    public AnimatorSet o1;
    public final View p1;
    public int q1;
    public boolean r1;
    public ql2 s1;
    public final ArrayList t1;
    public final ArrayList u1;

    public qh4(dk3 dk3Var, ArrayList arrayList) {
        super(dk3Var.getParentActivity(), false);
        D();
        this.u1 = arrayList;
        this.t1 = new ArrayList(dk3Var.getMessagesController().L0);
        int i = 0;
        while (true) {
            byte b = 1;
            if (i >= this.t1.size()) {
                Activity parentActivity = dk3Var.getParentActivity();
                da2 da2Var = new da2(this, parentActivity);
                this.b = da2Var;
                da2Var.setWillNotDraw(false);
                ViewGroup viewGroup = this.b;
                int i2 = this.v0;
                viewGroup.setPadding(i2, 0, i2, 0);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1(), 51);
                layoutParams.topMargin = pm.M(48.0f);
                View view = new View(parentActivity);
                this.p1 = view;
                fwe.h(eve.P5, null, view);
                view.setAlpha(0.0f);
                view.setVisibility(4);
                view.setTag(1);
                this.b.addView(view, layoutParams);
                pv pvVar = new pv((byte) 20, (Context) parentActivity, (Object) this);
                this.l1 = pvVar;
                pvVar.setTag(14);
                getContext();
                pvVar.setLayoutManager(new h66(1, false));
                st stVar = new st((byte) 8, (Context) parentActivity, (Object) this);
                this.m1 = stVar;
                pvVar.setAdapter(stVar);
                pvVar.setVerticalScrollBarEnabled(false);
                pvVar.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
                pvVar.setClipToPadding(false);
                fwe.l(pvVar, 21, eve.u5, null);
                pvVar.setOnScrollListener(new un2(this, (byte) 15));
                pvVar.setOnItemClickListener(new ah4(this, b));
                this.b.addView(pvVar, f2i.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
                TextView textView = new TextView(parentActivity);
                this.n1 = textView;
                textView.setLines(1);
                textView.setSingleLine(true);
                fwe.X(textView, eve.d5, null);
                textView.setTextSize(1, 20.0f);
                fwe.G(textView, eve.e5, null);
                fwe.C(textView, eve.f5, null);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setPadding(pm.M(24.0f), 0, pm.M(24.0f), 0);
                textView.setGravity(16);
                textView.setText(md6.M0(2131750716, null));
                textView.setTypeface(pm.o());
                this.b.addView(textView, f2i.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
                jq7.e().b(this, jq7.r4);
                return;
            }
            if (((xc7) this.t1.get(i)).d()) {
                this.t1.remove(i);
                i--;
            }
            i++;
        }
    }

    public static ArrayList z0(e eVar, xc7 xc7Var, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (pth.B(longValue)) {
                eub c1 = eVar.getMessagesController().c1(Integer.valueOf((int) (longValue & 4294967295L)));
                if (c1 != null) {
                    longValue = c1.user_id;
                    if (arrayList2.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (xc7Var != null) {
                if (z) {
                    if (xc7Var.h.contains(Long.valueOf(longValue))) {
                        continue;
                    }
                } else if (xc7Var.i.contains(Long.valueOf(longValue))) {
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
        this.o1.addListener(new ph4(this, z, b));
        this.o1.start();
    }

    public final void B0() {
        pv pvVar = this.l1;
        int childCount = pvVar.getChildCount();
        View view = this.p1;
        TextView textView = this.n1;
        if (childCount <= 0) {
            int paddingTop = pvVar.getPaddingTop();
            this.q1 = paddingTop;
            pvVar.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.q1);
            view.setTranslationY(this.q1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = pvVar.getChildAt(0);
        k79 k79Var = (k79) pvVar.J(childAt);
        int top = childAt.getTop();
        if (top < 0 || k79Var == null || k79Var.b() != 0) {
            A0(true);
        } else {
            A0(false);
            i = top;
        }
        if (this.q1 != i) {
            this.q1 = i;
            pvVar.setTopGlowOffset(i);
            textView.setTranslationY(this.q1);
            view.setTranslationY(this.q1);
            this.b.invalidate();
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.r4) {
            pm.e0(this.l1, new rn0((byte) 11));
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        jq7.e().n(this, jq7.r4);
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        pv pvVar = this.l1;
        if (pvVar != null) {
            try {
                int u0 = eve.u0(eve.xi, this.K0);
                if (u0 != this.k1) {
                    this.k1 = u0;
                    for (int i = 0; i < pvVar.getChildCount(); i++) {
                        View childAt = pvVar.getChildAt(i);
                        if ((childAt instanceof hy0) && ((hy0) childAt).getTextView() != null) {
                            ((hy0) childAt).getTextView().setEmojiColor(u0);
                        }
                    }
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }
}
