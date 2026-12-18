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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    /* JADX WARN: Multi-variable type inference failed */
    public s(PhotoViewer photoViewer, int i) {
        this.b = photoViewer;
        this.a = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ps8 ps8Var;
        PhotoViewer photoViewer = this.b;
        byte b = photoViewer.w4;
        if (b == 1) {
            photoViewer.G1.a();
            z73 z73Var = photoViewer.G1.b;
            z73Var.d = null;
            z73Var.N = false;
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
                pj4.g(e, true);
            }
            photoViewer.M1 = null;
        } else if (b == 3) {
            photoViewer.P1.i0(false);
            try {
                photoViewer.i0.removeView(photoViewer.P1.getView());
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
            photoViewer.P1 = null;
        } else if (b == 4) {
            photoViewer.S1 = true;
            photoViewer.i0.invalidate();
            photoViewer.i0.post(new ik8(this, photoViewer.R1, (byte) 11));
            photoViewer.R1 = null;
            photoViewer.x5.m(false, true);
            photoViewer.y5.m(false, true);
        } else if (b == 5) {
            photoViewer.s5.setVisibility(8);
            ws8 ws8Var = photoViewer.s5;
            ws8Var.d = null;
            ws8Var.a.o(false, null, 0L, 0.0f);
        }
        photoViewer.r6 = null;
        byte b2 = photoViewer.w4;
        photoViewer.w4 = this.a;
        photoViewer.c0().P.b(photoViewer.w4 != 0);
        k96 k96Var = photoViewer.O1;
        if (k96Var != null) {
            k96Var.b(photoViewer.w4 != 3);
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
            float z1 = photoViewer.z1(false);
            photoViewer.g6 = z1;
            photoViewer.c6 = z1;
            photoViewer.I2(z1);
            photoViewer.e6 = 0.0f;
            photoViewer.f6 = 0.0f;
        }
        photoViewer.q6 = -1;
        photoViewer.i0.invalidate();
        a0 a0Var = photoViewer.l7;
        if (a0Var != null) {
            PhotoViewer photoViewer2 = a0Var.d;
            photoViewer2.d = a0Var.c;
            WindowManager.LayoutParams layoutParams = photoViewer2.h0;
            layoutParams.flags = -2147286784;
            layoutParams.softInputMode = v18.u4;
            photoViewer2.k0.setFocusable(false);
            photoViewer2.i0.setFocusable(false);
            photoViewer2.P0.setAlpha(v18.d4);
            photoViewer2.i0.setAlpha(1.0f);
            PhotoViewer photoViewer3 = a0Var.d;
            ArrayList arrayList = a0Var.b;
            int i = a0Var.a;
            photoViewer3.d1(null, null, null, null, arrayList, null, null, i, a0Var.c.M((ug7) arrayList.get(i), null, a0Var.a, true, false));
            photoViewer.l7 = null;
            cs8 cs8Var = new cs8();
            cs8Var.c = false;
            photoViewer.u2(false, false, cs8Var);
            photoViewer.u2(true, true, cs8Var);
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList2 = new ArrayList();
        iq0 iq0Var = photoViewer.T0;
        Property property = View.TRANSLATION_Y;
        arrayList2.add(ObjectAnimator.ofFloat(iq0Var, (Property<iq0, Float>) property, 0.0f));
        iq0 iq0Var2 = photoViewer.T0;
        Property property2 = View.ALPHA;
        arrayList2.add(ObjectAnimator.ofFloat(iq0Var2, (Property<iq0, Float>) property2, 1.0f));
        dlb dlbVar = photoViewer.r5;
        if (dlbVar != null) {
            arrayList2.add(ObjectAnimator.ofFloat(dlbVar, (Property<dlb, Float>) property2, 1.0f));
        }
        ar8 ar8Var = photoViewer.u5;
        if (ar8Var != null) {
            arrayList2.add(ObjectAnimator.ofFloat(ar8Var, (Property<ar8, Float>) property2, 1.0f));
        }
        arrayList2.add(ObjectAnimator.ofFloat(photoViewer.W0, (Property<ln3, Float>) property, 0.0f));
        if (photoViewer.g2 != 1) {
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.J, (Property<o30, Float>) property, 0.0f));
        }
        if (photoViewer.m2) {
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.U1, (Property<hs8, Float>) property, 0.0f));
        }
        int i2 = photoViewer.g2;
        if (i2 == 0 || i2 == 4) {
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.R0, (Property<CheckBox, Float>) property2, 1.0f));
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.S0, (Property<PhotoViewer.CounterView, Float>) property2, 1.0f));
        } else if (i2 == 1) {
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.G1, (Property<tn8, Float>) property2, 1.0f));
        }
        if (photoViewer.i1.getTag() != null) {
            photoViewer.i1.setVisibility(photoViewer.h2 ? 8 : 0);
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.i1, (Property<e7, Float>) property2, 1.0f));
        }
        if (photoViewer.j1.getTag() != null) {
            photoViewer.j1.setVisibility((!photoViewer.h2 && photoViewer.L4 && ((ps8Var = photoViewer.d) == null || ps8Var.O())) ? 0 : 8);
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.j1, (Property<sl6, Float>) property2, 1.0f));
        }
        if (photoViewer.k1.getTag() != null) {
            photoViewer.k1.setVisibility(photoViewer.h2 ? 8 : 0);
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.k1, (Property<wq8, Float>) property2, 1.0f));
        }
        View view = photoViewer.n0;
        if (view != null) {
            view.setVisibility(0);
            arrayList2.add(ObjectAnimator.ofFloat(photoViewer.n0, (Property<View, Float>) property2, 1.0f));
        }
        animatorSet.playTogether(arrayList2);
        animatorSet.setDuration(200L);
        animatorSet.addListener(new r(this, b2));
        animatorSet.start();
    }
}
