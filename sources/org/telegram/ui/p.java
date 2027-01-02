package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.WindowManager;
import java.util.ArrayList;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    /* JADX WARN: Multi-variable type inference failed */
    public p(PhotoViewer photoViewer, int i) {
        this.b = photoViewer;
        this.a = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        qf8 qf8Var;
        PhotoViewer photoViewer = this.b;
        byte b = photoViewer.w4;
        if (b == 1) {
            photoViewer.G1.a();
            h33 h33Var = photoViewer.G1.b;
            h33Var.d = null;
            h33Var.N = false;
            photoViewer.Y0.setVisibility(8);
            photoViewer.G1.setVisibility(8);
            CropAreaView cropAreaView = photoViewer.G1.b.a;
            cropAreaView.r0 = 0.0f;
            cropAreaView.s0 = 1.0f;
            cropAreaView.t0 = 0.0f;
            cropAreaView.u0 = 0.0f;
            cropAreaView.invalidate();
        } else if (b == 2) {
            try {
                photoViewer.i0.removeView(photoViewer.M1);
            } catch (Exception e) {
                xc4.g(e, true);
            }
            photoViewer.M1 = null;
        } else if (b == 3) {
            photoViewer.P1.i0(false);
            try {
                photoViewer.i0.removeView(photoViewer.P1.getView());
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
            photoViewer.P1 = null;
        } else if (b == 4) {
            photoViewer.S1 = true;
            photoViewer.i0.invalidate();
            photoViewer.i0.post(new j58(this, photoViewer.R1, (byte) 16));
            photoViewer.R1 = null;
            photoViewer.x5.m(false, true);
            photoViewer.y5.m(false, true);
        } else if (b == 5) {
            photoViewer.s5.setVisibility(8);
            xf8 xf8Var = photoViewer.s5;
            xf8Var.d = null;
            xf8Var.a.u(false, null, 0L, 0.0f);
        }
        photoViewer.r6 = null;
        byte b2 = photoViewer.w4;
        photoViewer.w4 = this.a;
        photoViewer.d0().P.b(photoViewer.w4 != 0);
        bz5 bz5Var = photoViewer.O1;
        if (bz5Var != null) {
            bz5Var.b(photoViewer.w4 != 3);
        }
        if (photoViewer.w4 != 3) {
            photoViewer.b6 = 0.0f;
        }
        if (photoViewer.g2 == 1) {
            photoViewer.G1.setVisibility(0);
        }
        if (photoViewer.g2 == 11 && (b2 == 3 || b2 == 2 || b2 == 1 || b2 == 4)) {
            photoViewer.e6 = photoViewer.j6;
            photoViewer.f6 = photoViewer.k6;
            photoViewer.g6 = photoViewer.l6;
            photoViewer.h6 = photoViewer.m6;
        } else {
            float A1 = photoViewer.A1(false);
            photoViewer.g6 = A1;
            photoViewer.c6 = A1;
            photoViewer.K2(A1);
            photoViewer.e6 = 0.0f;
            photoViewer.f6 = 0.0f;
        }
        photoViewer.q6 = -1;
        photoViewer.i0.invalidate();
        x xVar = photoViewer.l7;
        if (xVar != null) {
            PhotoViewer photoViewer2 = xVar.d;
            photoViewer2.d = xVar.c;
            WindowManager.LayoutParams layoutParams = photoViewer2.h0;
            layoutParams.flags = -2147286784;
            layoutParams.softInputMode = jq7.u4;
            photoViewer2.k0.setFocusable(false);
            photoViewer2.i0.setFocusable(false);
            photoViewer2.P0.setAlpha(jq7.d4);
            photoViewer2.i0.setAlpha(1.0f);
            PhotoViewer photoViewer3 = xVar.d;
            ArrayList arrayList = xVar.b;
            int i = xVar.a;
            photoViewer3.e1(null, null, null, null, arrayList, null, null, i, xVar.c.M((n57) arrayList.get(i), null, xVar.a, true, false));
            photoViewer.l7 = null;
            ef8 ef8Var = new ef8();
            ef8Var.c = false;
            photoViewer.v2(false, false, ef8Var);
            photoViewer.v2(true, true, ef8Var);
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList2 = new ArrayList();
        up0 up0Var = photoViewer.T0;
        Property property = View.TRANSLATION_Y;
        arrayList2.add(ObjectAnimator.ofFloat(up0Var, (Property<up0, Float>) property, 0.0f));
        up0 up0Var2 = photoViewer.T0;
        Property property2 = View.ALPHA;
        arrayList2.add(ObjectAnimator.ofFloat(up0Var2, (Property<up0, Float>) property2, 1.0f));
        e1b e1bVar = photoViewer.r5;
        if (e1bVar != null) {
            arrayList2.add(ObjectAnimator.ofFloat(e1bVar, (Property<e1b, Float>) property2, 1.0f));
        }
        de8 de8Var = photoViewer.u5;
        if (de8Var != null) {
            arrayList2.add(ObjectAnimator.ofFloat(de8Var, (Property<de8, Float>) property2, 1.0f));
        }
        arrayList2.add(ObjectAnimator.ofFloat(photoViewer.W0, (Property<si3, Float>) property, 0.0f));
        if (photoViewer.g2 != 1) {
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.J, (Property<s30, Float>) property, 0.0f));
        }
        if (photoViewer.m2) {
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.U1, (Property<jf8, Float>) property, 0.0f));
        }
        int i2 = photoViewer.g2;
        if (i2 == 0 || i2 == 4) {
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.R0, (Property<CheckBox, Float>) property2, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.S0, (Property<PhotoViewer.CounterView, Float>) property2, 1.0f));
        } else if (i2 == 1) {
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.G1, (Property<xa8, Float>) property2, 1.0f));
        }
        if (photoViewer.i1.getTag() != null) {
            photoViewer.i1.setVisibility(photoViewer.h2 ? 8 : 0);
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.i1, (Property<e7, Float>) property2, 1.0f));
        }
        if (photoViewer.j1.getTag() != null) {
            photoViewer.j1.setVisibility((!photoViewer.h2 && photoViewer.L4 && ((qf8Var = photoViewer.d) == null || qf8Var.O())) ? 0 : 8);
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.j1, (Property<cb6, Float>) property2, 1.0f));
        }
        if (photoViewer.k1.getTag() != null) {
            photoViewer.k1.setVisibility(photoViewer.h2 ? 8 : 0);
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.k1, (Property<ae8, Float>) property2, 1.0f));
        }
        View view = photoViewer.n0;
        if (view != null) {
            view.setVisibility(0);
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.n0, (Property<View, Float>) property2, 1.0f));
        }
        animatorSet.playTogether(arrayList2);
        animatorSet.setDuration(200L);
        animatorSet.addListener(new o(this, b2));
        animatorSet.start();
    }
}
