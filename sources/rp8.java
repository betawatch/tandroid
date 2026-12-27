// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ rp8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        cke ckeVar;
        int i2;
        Bitmap bitmap;
        Bitmap bitmap2;
        y61 y61Var;
        hh7 hh7Var;
        wj7 b;
        ys8 ys8Var;
        byte b2 = 3;
        byte b3 = 2;
        char c = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.e();
                photoViewer.p2(0);
                break;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (!photoViewer2.M1.a()) {
                    photoViewer2.p2(0);
                    break;
                } else {
                    Activity activity = photoViewer2.H;
                    if (activity != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer2.z2, activity);
                        alertDialog$Builder.a.X = oo6.M0(2131751328, "DiscardChanges");
                        alertDialog$Builder.a.V = oo6.M0(R.string.AppName, "AppName");
                        alertDialog$Builder.j(oo6.M0(2131747396, "OK"), new xp8(photoViewer2));
                        alertDialog$Builder.g(oo6.M0(2131752532, "Cancel"), null);
                        photoViewer2.c2(alertDialog$Builder);
                        break;
                    }
                }
                break;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.i9;
                photoViewer3.i8 = photoViewer3.k8;
                photoViewer3.N();
                photoViewer3.i2(false);
                photoViewer3.y1(2);
                break;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.i9;
                Object obj = photoViewer4.j7.get(photoViewer4.R4);
                if (obj instanceof y07) {
                    ((y07) obj).s = photoViewer4.m0();
                }
                photoViewer4.i2(false);
                photoViewer4.y1(2);
                break;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.i9;
                hh7 hh7Var2 = photoViewer5.V4;
                if (hh7Var2 != null && hh7Var2.C4()) {
                    e eVar = photoViewer5.o4;
                    if (eVar instanceof qx1) {
                        ((qx1) eVar).ja(photoViewer5.V4, false, true);
                    }
                    photoViewer5.B(true, false);
                    String str = photoViewer5.V4.T0;
                    if (str != null) {
                        Context context = LaunchActivity.N1;
                        if (context == null) {
                            context = photoViewer5.I;
                        }
                        f31.t(context, Uri.parse(str), true, false, false, null, null, false, wp7.w1(photoViewer5.X).r4.Q2.f, false, false);
                        break;
                    }
                }
                break;
            case 5:
                PhotoViewer photoViewer6 = this.b;
                Drawable[] drawableArr6 = PhotoViewer.i9;
                photoViewer6.x5.m(false, true);
                photoViewer6.y5.m(false, true);
                photoViewer6.p2(0);
                break;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.i9;
                photoViewer7.x5.m(false, true);
                photoViewer7.y5.m(false, true);
                photoViewer7.e();
                photoViewer7.p2(0);
                break;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.i9;
                photoViewer8.G1(false, 0, 0, false, false, false);
                break;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.i9;
                photoViewer9.p2(5);
                break;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.i9;
                photoViewer10.z();
                break;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.i9;
                if (!photoViewer11.s5.b.U && (i = photoViewer11.R4) >= 0 && i < photoViewer11.j7.size() && (photoViewer11.j7.get(photoViewer11.R4) instanceof f17)) {
                    f17 f17Var = (f17) photoViewer11.j7.get(photoViewer11.R4);
                    long time = photoViewer11.s5.getTime();
                    String y0 = PhotoViewer.y0();
                    photoViewer11.s5.b.setLoading(true);
                    Utilities.e.b(new dn7((Object) photoViewer11, (Object) y0, (Object) f17Var, time, (byte) 28));
                    break;
                }
                break;
            case 11:
                final PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.i9;
                if (!photoViewer12.L0()) {
                    photoViewer12.r = !photoViewer12.r;
                    ArrayList arrayList = photoViewer12.l1;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            ((ls5) obj2).f(true);
                        }
                    }
                    if (photoViewer12.r) {
                        final ls5 ls5Var = new ls5(photoViewer12.H, 3);
                        ls5Var.r(true);
                        ls5Var.v(oo6.M0(2131751132, null));
                        ls5Var.h = ls5.a(ls5Var.getText(), ls5Var.getTextPaint());
                        ls5Var.setPadding(an.M(6.0f), 0, an.M(6.0f), 0);
                        ls5Var.p(0.0f, 22.0f);
                        ls5Var.u0 = new Runnable() { // from class: pp8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                ls5 ls5Var2 = ls5Var;
                                PhotoViewer photoViewer13 = photoViewer12;
                                switch (b5) {
                                    case 0:
                                        Drawable[] drawableArr13 = PhotoViewer.i9;
                                        ArrayList arrayList2 = photoViewer13.l1;
                                        if (arrayList2 != null) {
                                            arrayList2.remove(ls5Var2);
                                            break;
                                        }
                                        break;
                                    default:
                                        Drawable[] drawableArr14 = PhotoViewer.i9;
                                        ArrayList arrayList3 = photoViewer13.l1;
                                        if (arrayList3 != null) {
                                            arrayList3.remove(ls5Var2);
                                        }
                                        ArrayList arrayList4 = photoViewer13.m1;
                                        if (arrayList4 != null) {
                                            arrayList4.remove(ls5Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        if (photoViewer12.l1 == null) {
                            photoViewer12.l1 = new ArrayList();
                        }
                        photoViewer12.i0.addView(ls5Var, hyg.e(-1, q28.d3, 83));
                        photoViewer12.l1.add(ls5Var);
                        ls5Var.y();
                    }
                    photoViewer12.K2();
                    photoViewer12.Q2();
                    if (photoViewer12.r) {
                        CheckBox checkBox = photoViewer12.R0;
                        if (!checkBox.y) {
                            checkBox.callOnClick();
                            break;
                        }
                    }
                    Object obj3 = photoViewer12.j7.get(photoViewer12.R4);
                    if (obj3 instanceof y07) {
                        ((y07) obj3).s = photoViewer12.m0();
                        break;
                    }
                }
                break;
            case 12:
                final PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.i9;
                boolean V0 = photoViewer13.V0();
                boolean z = !V0;
                int i4 = photoViewer13.R4;
                if (i4 >= 0 && i4 < photoViewer13.j7.size()) {
                    Object obj4 = photoViewer13.j7.get(photoViewer13.R4);
                    if (obj4 instanceof f17) {
                        ((f17) obj4).O = Boolean.valueOf(z);
                        SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                        pwa.e1 = V0;
                        edit.putBoolean("photoLiveDefault", V0).apply();
                        ys8 ys8Var2 = photoViewer13.d;
                        if (ys8Var2 != null) {
                            ys8Var2.m();
                        }
                    }
                }
                photoViewer13.j1.a(!photoViewer13.V0(), true);
                photoViewer13.c8.animate().alpha(photoViewer13.V0() ? 0.45f : 1.0f).start();
                if (photoViewer13.V0() && (ckeVar = photoViewer13.J2) != null) {
                    ckeVar.f0();
                }
                photoViewer13.i0.invalidate();
                if (photoViewer13.l1 == null) {
                    photoViewer13.l1 = new ArrayList();
                }
                if (photoViewer13.m1 == null) {
                    photoViewer13.m1 = new ArrayList();
                }
                ArrayList arrayList2 = photoViewer13.l1;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj5 = arrayList2.get(i5);
                    i5++;
                    ((ls5) obj5).f(true);
                }
                final ls5 ls5Var2 = new ls5(photoViewer13.H, 3);
                ls5Var2.v(an.X2(oo6.M0(photoViewer13.V0() ? 2131748475 : 2131748474, null)));
                ls5Var2.setPadding(an.M(6.0f), 0, an.M(6.0f), an.M(6.0f));
                ls5Var2.p(0.0f, 28.0f);
                final char c2 = c == true ? 1 : 0;
                ls5Var2.u0 = new Runnable() { // from class: pp8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = c2;
                        ls5 ls5Var22 = ls5Var2;
                        PhotoViewer photoViewer132 = photoViewer13;
                        switch (b5) {
                            case 0:
                                Drawable[] drawableArr132 = PhotoViewer.i9;
                                ArrayList arrayList22 = photoViewer132.l1;
                                if (arrayList22 != null) {
                                    arrayList22.remove(ls5Var22);
                                    break;
                                }
                                break;
                            default:
                                Drawable[] drawableArr14 = PhotoViewer.i9;
                                ArrayList arrayList3 = photoViewer132.l1;
                                if (arrayList3 != null) {
                                    arrayList3.remove(ls5Var22);
                                }
                                ArrayList arrayList4 = photoViewer132.m1;
                                if (arrayList4 != null) {
                                    arrayList4.remove(ls5Var22);
                                    break;
                                }
                                break;
                        }
                    }
                };
                photoViewer13.i0.addView(ls5Var2, hyg.e(-1, q28.d3, 83));
                photoViewer13.l1.add(ls5Var2);
                photoViewer13.m1.add(ls5Var2);
                ls5Var2.y();
                break;
            case 13:
                PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.i9;
                if (photoViewer14.d != null && !photoViewer14.L0()) {
                    photoViewer14.d.n();
                    photoViewer14.B(true, false);
                    break;
                }
                break;
            case 14:
                PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.i9;
                if (photoViewer15.d != null && !photoViewer15.L0()) {
                    photoViewer15.d.n();
                    photoViewer15.B(true, false);
                    break;
                }
                break;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.i9;
                if (!photoViewer16.F7) {
                    ms8 ms8Var = photoViewer16.v5;
                    if (!ms8Var.U && ms8Var.r0 != 1 && (i2 = photoViewer16.R4) >= 0 && i2 < photoViewer16.j7.size() && !photoViewer16.r5.c0) {
                        y07 y07Var = (y07) photoViewer16.j7.get(photoViewer16.R4);
                        boolean isEmpty = TextUtils.isEmpty(y07Var.i);
                        boolean z2 = !isEmpty;
                        ms8 ms8Var2 = photoViewer16.v5;
                        byte b5 = ms8Var2.r0;
                        if (b5 != 0) {
                            if (b5 != 2) {
                                photoViewer16.r5.l();
                                photoViewer16.r5.getThanosEffect();
                                vlb vlbVar = photoViewer16.r5;
                                vlbVar.P = false;
                                vlbVar.I = null;
                                ImageReceiver imageReceiver = photoViewer16.E4;
                                if (isEmpty || (bitmap = vlbVar.O) == null) {
                                    bitmap = vlbVar.M;
                                }
                                imageReceiver.e0(bitmap);
                                photoViewer16.v5.setCutOutState(true);
                                photoViewer16.h2(false, true);
                                photoViewer16.e();
                                break;
                            } else {
                                ms8Var2.setCutOutState(true);
                                photoViewer16.h2(false, true);
                                photoViewer16.r5.g();
                                photoViewer16.i0.invalidate();
                                break;
                            }
                        } else {
                            ms8Var2.setCancelState(true);
                            vlb vlbVar2 = photoViewer16.r5;
                            l82 l82Var = new l82(photoViewer16, z2, y07Var, b2);
                            vlbVar2.getClass();
                            byte b6 = 26;
                            vlbVar2.setOnClickListener(new o59(vlbVar2, l82Var, b6));
                            TextView textView = vlbVar2.Q;
                            textView.setText(oo6.M0(2131745231, null));
                            textView.animate().cancel();
                            textView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(c93.h).start();
                            ValueAnimator valueAnimator = vlbVar2.R;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            vlbVar2.U = vlbVar2.V;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            vlbVar2.R = ofFloat;
                            ofFloat.addUpdateListener(new gfa(vlbVar2, b6));
                            vlbVar2.R.setRepeatCount(-1);
                            vlbVar2.R.setRepeatMode(1);
                            vlbVar2.R.setDuration(2400L);
                            vlbVar2.R.setInterpolator(new LinearInterpolator());
                            vlbVar2.R.start();
                            photoViewer16.i0.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 16:
                PhotoViewer photoViewer17 = this.b;
                Drawable[] drawableArr17 = PhotoViewer.i9;
                photoViewer17.x5.m(true, true);
                photoViewer17.y5.m(false, true);
                vlb vlbVar3 = photoViewer17.r5;
                if (vlbVar3 != null) {
                    vlbVar3.setOutlineVisible(false);
                }
                photoViewer17.Q1 = true;
                as8 as8Var = photoViewer17.R1;
                if (as8Var != null) {
                    as8Var.setEraser(true);
                }
                photoViewer17.p2(4);
                break;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.i9;
                photoViewer18.x5.m(false, true);
                photoViewer18.y5.m(true, true);
                vlb vlbVar4 = photoViewer18.r5;
                if (vlbVar4 != null) {
                    vlbVar4.setOutlineVisible(false);
                }
                photoViewer18.Q1 = false;
                as8 as8Var2 = photoViewer18.R1;
                if (as8Var2 != null) {
                    as8Var2.setEraser(false);
                }
                photoViewer18.p2(4);
                break;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.i9;
                as8 as8Var3 = photoViewer19.R1;
                if (as8Var3 != null) {
                    zbe zbeVar = as8Var3.b;
                    if (zbeVar.a()) {
                        zbeVar.c();
                        break;
                    }
                }
                photoViewer19.p2(0);
                photoViewer19.r5.l();
                boolean isEmpty2 = TextUtils.isEmpty(((y07) photoViewer19.j7.get(photoViewer19.R4)).i);
                vlb vlbVar5 = photoViewer19.r5;
                if (vlbVar5 != null && !vlbVar5.K) {
                    vlbVar5.P = false;
                    vlbVar5.I = null;
                }
                ImageReceiver imageReceiver2 = photoViewer19.E4;
                if (isEmpty2 || (bitmap2 = vlbVar5.O) == null) {
                    bitmap2 = vlbVar5.M;
                }
                imageReceiver2.e0(bitmap2);
                vlb vlbVar6 = photoViewer19.r5;
                if (vlbVar6 == null || !vlbVar6.K) {
                    photoViewer19.v5.setCutOutState(true);
                }
                photoViewer19.l2(true, true);
                break;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.i9;
                if (photoViewer20.r5 != null) {
                    photoViewer20.A5.m(!r14.x0, true);
                    photoViewer20.r5.setOutlineVisible((!photoViewer20.A5.x0 || photoViewer20.x5.x0 || photoViewer20.y5.x0) ? false : true);
                    break;
                }
                break;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.i9;
                qx1 qx1Var = photoViewer21.n4;
                if (qx1Var != null && (hh7Var = qx1Var.M5) != null && hh7Var.D5() && !xg2.z(photoViewer21.X, 24, hh7.E0(photoViewer21.n4.M5.k))) {
                    if (photoViewer21.o4 == null || (b = photoViewer21.n4.D5) == null) {
                        b = wj7.b(photoViewer21.n4.M5.k.suggested_post);
                    }
                    if (!tfb.R(photoViewer21.X, b.a)) {
                        qx1 qx1Var2 = photoViewer21.n4;
                        if (qx1Var2 != null) {
                            qx1Var2.Lc(b);
                            break;
                        }
                    }
                }
                if (!photoViewer21.Y1.o()) {
                    qx1 qx1Var3 = photoViewer21.n4;
                    if (qx1Var3 == null || !qx1Var3.f8() || ((y61Var = photoViewer21.n4.c2) != null && y61Var.O2 != null)) {
                        photoViewer21.G1(true, 0, 0, false, false, false);
                        break;
                    } else {
                        photoViewer21.j2();
                        break;
                    }
                } else {
                    ip ipVar = photoViewer21.Y1.w;
                    float f = -photoViewer21.a2;
                    photoViewer21.a2 = f;
                    an.F3(f, ipVar, null);
                    oz0.H.a();
                    if (!wp7.w1(photoViewer21.X).T3() && wp7.w1(photoViewer21.X).r4.x1.f() > photoViewer21.Y1.getCodePointCount()) {
                        photoViewer21.d2(photoViewer21.i0);
                        break;
                    }
                }
                break;
            case 21:
                PhotoViewer photoViewer22 = this.b;
                Drawable[] drawableArr22 = PhotoViewer.i9;
                photoViewer22.a.a(false, true);
                break;
            case 22:
                PhotoViewer photoViewer23 = this.b;
                Drawable[] drawableArr23 = PhotoViewer.i9;
                if (photoViewer23.H != null && (ys8Var = photoViewer23.d) != null) {
                    ys8Var.W();
                    photoViewer23.B(true, false);
                    break;
                }
                break;
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.i9;
                photoViewer24.m();
                if (!photoViewer24.L0()) {
                    if (photoViewer24.v1) {
                        if (photoViewer24.u8) {
                            TextureView textureView = photoViewer24.F2;
                            if (textureView instanceof zhe) {
                                zhe zheVar = (zhe) textureView;
                                if (zheVar.getVideoWidth() <= 0 || zheVar.getVideoHeight() <= 0) {
                                }
                            }
                        }
                    }
                    photoViewer24.p2(1);
                    break;
                }
                break;
            case 24:
                PhotoViewer photoViewer25 = this.b;
                Drawable[] drawableArr25 = PhotoViewer.i9;
                photoViewer25.K(-90.0f, false, null);
                break;
            case 25:
                PhotoViewer photoViewer26 = this.b;
                Drawable[] drawableArr26 = PhotoViewer.i9;
                photoViewer26.J();
                break;
            case 26:
                PhotoViewer photoViewer27 = this.b;
                Drawable[] drawableArr27 = PhotoViewer.i9;
                photoViewer27.m();
                if (!photoViewer27.L0()) {
                    if (photoViewer27.v1) {
                        if (photoViewer27.u8) {
                            TextureView textureView2 = photoViewer27.F2;
                            if (textureView2 instanceof zhe) {
                                zhe zheVar2 = (zhe) textureView2;
                                if (zheVar2.getVideoWidth() <= 0 || zheVar2.getVideoHeight() <= 0) {
                                }
                            }
                        }
                    }
                    photoViewer27.p2(3);
                    break;
                }
                break;
            case 27:
                PhotoViewer photoViewer28 = this.b;
                Drawable[] drawableArr28 = PhotoViewer.i9;
                if (view.getAlpha() >= 0.9f) {
                    photoViewer28.m();
                    if (!photoViewer28.L0()) {
                        if (photoViewer28.v1) {
                            if (photoViewer28.u8) {
                                TextureView textureView3 = photoViewer28.F2;
                                if (textureView3 instanceof zhe) {
                                    zhe zheVar3 = (zhe) textureView3;
                                    if (zheVar3.getVideoWidth() <= 0 || zheVar3.getVideoHeight() <= 0) {
                                    }
                                }
                            }
                        }
                        photoViewer28.p2(2);
                        break;
                    }
                }
                break;
            case 28:
                PhotoViewer photoViewer29 = this.b;
                Drawable[] drawableArr29 = PhotoViewer.i9;
                if (photoViewer29.r6 == null) {
                    qp8 qp8Var = new qp8(photoViewer29, b3);
                    if (!photoViewer29.M2) {
                        float stateOrientation = photoViewer29.U2 - photoViewer29.G1.b.getStateOrientation();
                        if (Math.abs(stateOrientation) > 180.0f) {
                            stateOrientation = stateOrientation < 0.0f ? stateOrientation + 360.0f : -(360.0f - stateOrientation);
                        }
                        photoViewer29.K(stateOrientation, photoViewer29.G1.b.getStateMirror(), qp8Var);
                        break;
                    } else {
                        qp8Var.run();
                        break;
                    }
                }
                break;
            default:
                PhotoViewer photoViewer30 = this.b;
                Drawable[] drawableArr30 = PhotoViewer.i9;
                if (photoViewer30.w4 == 1) {
                    t83 t83Var = photoViewer30.G1.b;
                    f83 f83Var = t83Var.K;
                    if (f83Var.a.isInProgress() || f83Var.h || t83Var.a.i0) {
                    }
                }
                photoViewer30.e();
                photoViewer30.p2(0);
                break;
        }
    }
}
