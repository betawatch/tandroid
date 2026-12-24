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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ hk8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        ctc ctcVar;
        int i2;
        Bitmap bitmap;
        Bitmap bitmap2;
        l51 l51Var;
        fc7 fc7Var;
        te7 b;
        qn8 qn8Var;
        byte b2 = 3;
        byte b3 = 2;
        char c = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.e();
                photoViewer.p2(0);
                break;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (!photoViewer2.J1.a()) {
                    photoViewer2.p2(0);
                    break;
                } else {
                    Activity activity = photoViewer2.E;
                    if (activity != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer2.w2, activity);
                        alertDialog$Builder.a.U = wi6.M0(2131751361, "DiscardChanges");
                        alertDialog$Builder.a.S = wi6.M0(R.string.AppName, "AppName");
                        alertDialog$Builder.j(wi6.M0(2131747424, "OK"), new nk8(photoViewer2));
                        alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), null);
                        photoViewer2.c2(alertDialog$Builder);
                        break;
                    }
                }
                break;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.f9;
                photoViewer3.f8 = photoViewer3.h8;
                photoViewer3.O();
                photoViewer3.i2(false);
                photoViewer3.y1(2);
                break;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.f9;
                Object obj = photoViewer4.g7.get(photoViewer4.O4);
                if (obj instanceof pv6) {
                    ((pv6) obj).s = photoViewer4.l0();
                }
                photoViewer4.i2(false);
                photoViewer4.y1(2);
                break;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.f9;
                fc7 fc7Var2 = photoViewer5.S4;
                if (fc7Var2 != null && fc7Var2.A4()) {
                    e eVar = photoViewer5.l4;
                    if (eVar instanceof zv1) {
                        ((zv1) eVar).X9(photoViewer5.S4, false, true);
                    }
                    photoViewer5.C(true, false);
                    String str = photoViewer5.S4.T0;
                    if (str != null) {
                        Context context = LaunchActivity.L1;
                        if (context == null) {
                            context = photoViewer5.F;
                        }
                        s11.t(context, Uri.parse(str), true, false, false, null, null, false, pk7.u1(photoViewer5.U).n4.P2.f, false, false);
                        break;
                    }
                }
                break;
            case 5:
                PhotoViewer photoViewer6 = this.b;
                Drawable[] drawableArr6 = PhotoViewer.f9;
                photoViewer6.u5.m(false, true);
                photoViewer6.v5.m(false, true);
                photoViewer6.p2(0);
                break;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.f9;
                photoViewer7.u5.m(false, true);
                photoViewer7.v5.m(false, true);
                photoViewer7.e();
                photoViewer7.p2(0);
                break;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.f9;
                photoViewer8.G1(false, 0, 0, false, false, false);
                break;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.f9;
                photoViewer9.p2(5);
                break;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.f9;
                photoViewer10.B();
                break;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.f9;
                if (!photoViewer11.p5.b.R && (i = photoViewer11.O4) >= 0 && i < photoViewer11.g7.size() && (photoViewer11.g7.get(photoViewer11.O4) instanceof xv6)) {
                    xv6 xv6Var = (xv6) photoViewer11.g7.get(photoViewer11.O4);
                    long time = photoViewer11.p5.getTime();
                    String y0 = PhotoViewer.y0();
                    photoViewer11.p5.b.setLoading(true);
                    Utilities.e.b(new ph7((Object) photoViewer11, (Object) y0, (Object) xv6Var, time, (byte) 28));
                    break;
                }
                break;
            case 11:
                final PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.f9;
                if (!photoViewer12.L0()) {
                    photoViewer12.r = !photoViewer12.r;
                    ArrayList arrayList = photoViewer12.i1;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            ((in5) obj2).f(true);
                        }
                    }
                    if (photoViewer12.r) {
                        final in5 in5Var = new in5(photoViewer12.E, 3);
                        in5Var.q(true);
                        in5Var.u(wi6.M0(2131751165, null));
                        in5Var.h = in5.a(in5Var.getText(), in5Var.getTextPaint());
                        in5Var.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
                        in5Var.o(0.0f, 22.0f);
                        in5Var.r0 = new Runnable() { // from class: fk8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                in5 in5Var2 = in5Var;
                                PhotoViewer photoViewer13 = photoViewer12;
                                switch (b5) {
                                    case 0:
                                        Drawable[] drawableArr13 = PhotoViewer.f9;
                                        ArrayList arrayList2 = photoViewer13.i1;
                                        if (arrayList2 != null) {
                                            arrayList2.remove(in5Var2);
                                            break;
                                        }
                                        break;
                                    default:
                                        Drawable[] drawableArr14 = PhotoViewer.f9;
                                        ArrayList arrayList3 = photoViewer13.i1;
                                        if (arrayList3 != null) {
                                            arrayList3.remove(in5Var2);
                                        }
                                        ArrayList arrayList4 = photoViewer13.j1;
                                        if (arrayList4 != null) {
                                            arrayList4.remove(in5Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        if (photoViewer12.i1 == null) {
                            photoViewer12.i1 = new ArrayList();
                        }
                        photoViewer12.f0.addView(in5Var, n6f.e(-1, xw7.d3, 83));
                        photoViewer12.i1.add(in5Var);
                        in5Var.x();
                    }
                    photoViewer12.K2();
                    photoViewer12.Q2();
                    if (photoViewer12.r) {
                        CheckBox checkBox = photoViewer12.O0;
                        if (!checkBox.y) {
                            checkBox.callOnClick();
                            break;
                        }
                    }
                    Object obj3 = photoViewer12.g7.get(photoViewer12.O4);
                    if (obj3 instanceof pv6) {
                        ((pv6) obj3).s = photoViewer12.l0();
                        break;
                    }
                }
                break;
            case 12:
                final PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.f9;
                boolean V0 = photoViewer13.V0();
                boolean z = !V0;
                int i4 = photoViewer13.O4;
                if (i4 >= 0 && i4 < photoViewer13.g7.size()) {
                    Object obj4 = photoViewer13.g7.get(photoViewer13.O4);
                    if (obj4 instanceof xv6) {
                        ((xv6) obj4).O = Boolean.valueOf(z);
                        SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                        hqa.f1 = V0;
                        edit.putBoolean("photoLiveDefault", V0).apply();
                        qn8 qn8Var2 = photoViewer13.d;
                        if (qn8Var2 != null) {
                            qn8Var2.m();
                        }
                    }
                }
                photoViewer13.g1.a(!photoViewer13.V0(), true);
                photoViewer13.Z7.animate().alpha(photoViewer13.V0() ? 0.45f : 1.0f).start();
                if (photoViewer13.V0() && (ctcVar = photoViewer13.G2) != null) {
                    ctcVar.f0();
                }
                photoViewer13.f0.invalidate();
                if (photoViewer13.i1 == null) {
                    photoViewer13.i1 = new ArrayList();
                }
                if (photoViewer13.j1 == null) {
                    photoViewer13.j1 = new ArrayList();
                }
                ArrayList arrayList2 = photoViewer13.i1;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj5 = arrayList2.get(i5);
                    i5++;
                    ((in5) obj5).f(true);
                }
                final in5 in5Var2 = new in5(photoViewer13.E, 3);
                in5Var2.u(bm.W2(wi6.M0(photoViewer13.V0() ? 2131748505 : 2131748504, null)));
                in5Var2.setPadding(bm.M(6.0f), 0, bm.M(6.0f), bm.M(6.0f));
                in5Var2.o(0.0f, 28.0f);
                final char c2 = c == true ? 1 : 0;
                in5Var2.r0 = new Runnable() { // from class: fk8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = c2;
                        in5 in5Var22 = in5Var2;
                        PhotoViewer photoViewer132 = photoViewer13;
                        switch (b5) {
                            case 0:
                                Drawable[] drawableArr132 = PhotoViewer.f9;
                                ArrayList arrayList22 = photoViewer132.i1;
                                if (arrayList22 != null) {
                                    arrayList22.remove(in5Var22);
                                    break;
                                }
                                break;
                            default:
                                Drawable[] drawableArr14 = PhotoViewer.f9;
                                ArrayList arrayList3 = photoViewer132.i1;
                                if (arrayList3 != null) {
                                    arrayList3.remove(in5Var22);
                                }
                                ArrayList arrayList4 = photoViewer132.j1;
                                if (arrayList4 != null) {
                                    arrayList4.remove(in5Var22);
                                    break;
                                }
                                break;
                        }
                    }
                };
                photoViewer13.f0.addView(in5Var2, n6f.e(-1, xw7.d3, 83));
                photoViewer13.i1.add(in5Var2);
                photoViewer13.j1.add(in5Var2);
                in5Var2.x();
                break;
            case 13:
                PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.f9;
                if (photoViewer14.d != null && !photoViewer14.L0()) {
                    photoViewer14.d.n();
                    photoViewer14.C(true, false);
                    break;
                }
                break;
            case 14:
                PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.f9;
                if (photoViewer15.d != null && !photoViewer15.L0()) {
                    photoViewer15.d.n();
                    photoViewer15.C(true, false);
                    break;
                }
                break;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.f9;
                if (!photoViewer16.C7) {
                    en8 en8Var = photoViewer16.s5;
                    if (!en8Var.R && en8Var.o0 != 1 && (i2 = photoViewer16.O4) >= 0 && i2 < photoViewer16.g7.size() && !photoViewer16.o5.W) {
                        pv6 pv6Var = (pv6) photoViewer16.g7.get(photoViewer16.O4);
                        boolean isEmpty = TextUtils.isEmpty(pv6Var.i);
                        boolean z2 = !isEmpty;
                        en8 en8Var2 = photoViewer16.s5;
                        byte b5 = en8Var2.o0;
                        if (b5 != 0) {
                            if (b5 != 2) {
                                photoViewer16.o5.l();
                                photoViewer16.o5.getThanosEffect();
                                gfb gfbVar = photoViewer16.o5;
                                gfbVar.M = false;
                                gfbVar.F = null;
                                ImageReceiver imageReceiver = photoViewer16.B4;
                                if (isEmpty || (bitmap = gfbVar.L) == null) {
                                    bitmap = gfbVar.J;
                                }
                                imageReceiver.d0(bitmap);
                                photoViewer16.s5.setCutOutState(true);
                                photoViewer16.h2(false, true);
                                photoViewer16.e();
                                break;
                            } else {
                                en8Var2.setCutOutState(true);
                                photoViewer16.h2(false, true);
                                photoViewer16.o5.g();
                                photoViewer16.f0.invalidate();
                                break;
                            }
                        } else {
                            en8Var2.setCancelState(true);
                            gfb gfbVar2 = photoViewer16.o5;
                            o62 o62Var = new o62(photoViewer16, z2, pv6Var, b2);
                            gfbVar2.getClass();
                            gfbVar2.setOnClickListener(new b09(gfbVar2, o62Var, (byte) 26));
                            TextView textView = gfbVar2.N;
                            textView.setText(wi6.M0(2131745259, null));
                            textView.animate().cancel();
                            textView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(a73.h).start();
                            ValueAnimator valueAnimator = gfbVar2.O;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            gfbVar2.R = gfbVar2.S;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            gfbVar2.O = ofFloat;
                            ofFloat.addUpdateListener(new bca(gfbVar2, (byte) 23));
                            gfbVar2.O.setRepeatCount(-1);
                            gfbVar2.O.setRepeatMode(1);
                            gfbVar2.O.setDuration(2400L);
                            gfbVar2.O.setInterpolator(new LinearInterpolator());
                            gfbVar2.O.start();
                            photoViewer16.f0.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 16:
                PhotoViewer photoViewer17 = this.b;
                Drawable[] drawableArr17 = PhotoViewer.f9;
                photoViewer17.u5.m(true, true);
                photoViewer17.v5.m(false, true);
                gfb gfbVar3 = photoViewer17.o5;
                if (gfbVar3 != null) {
                    gfbVar3.setOutlineVisible(false);
                }
                photoViewer17.N1 = true;
                rm8 rm8Var = photoViewer17.O1;
                if (rm8Var != null) {
                    rm8Var.setEraser(true);
                }
                photoViewer17.p2(4);
                break;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.f9;
                photoViewer18.u5.m(false, true);
                photoViewer18.v5.m(true, true);
                gfb gfbVar4 = photoViewer18.o5;
                if (gfbVar4 != null) {
                    gfbVar4.setOutlineVisible(false);
                }
                photoViewer18.N1 = false;
                rm8 rm8Var2 = photoViewer18.O1;
                if (rm8Var2 != null) {
                    rm8Var2.setEraser(false);
                }
                photoViewer18.p2(4);
                break;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.f9;
                rm8 rm8Var3 = photoViewer19.O1;
                if (rm8Var3 != null) {
                    ylc ylcVar = rm8Var3.b;
                    if (ylcVar.a()) {
                        ylcVar.c();
                        break;
                    }
                }
                photoViewer19.p2(0);
                photoViewer19.o5.l();
                boolean isEmpty2 = TextUtils.isEmpty(((pv6) photoViewer19.g7.get(photoViewer19.O4)).i);
                gfb gfbVar5 = photoViewer19.o5;
                if (gfbVar5 != null && !gfbVar5.H) {
                    gfbVar5.M = false;
                    gfbVar5.F = null;
                }
                ImageReceiver imageReceiver2 = photoViewer19.B4;
                if (isEmpty2 || (bitmap2 = gfbVar5.L) == null) {
                    bitmap2 = gfbVar5.J;
                }
                imageReceiver2.d0(bitmap2);
                gfb gfbVar6 = photoViewer19.o5;
                if (gfbVar6 == null || !gfbVar6.H) {
                    photoViewer19.s5.setCutOutState(true);
                }
                photoViewer19.l2(true, true);
                break;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.f9;
                if (photoViewer20.o5 != null) {
                    photoViewer20.x5.m(!r14.u0, true);
                    photoViewer20.o5.setOutlineVisible((!photoViewer20.x5.u0 || photoViewer20.u5.u0 || photoViewer20.v5.u0) ? false : true);
                    break;
                }
                break;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.f9;
                zv1 zv1Var = photoViewer21.k4;
                if (zv1Var != null && (fc7Var = zv1Var.I5) != null && fc7Var.B5() && !bf2.z(photoViewer21.U, 24, fc7.E0(photoViewer21.k4.I5.k))) {
                    if (photoViewer21.l4 == null || (b = photoViewer21.k4.z5) == null) {
                        b = te7.b(photoViewer21.k4.I5.k.suggested_post);
                    }
                    if (!a9b.R(photoViewer21.U, b.a)) {
                        zv1 zv1Var2 = photoViewer21.k4;
                        if (zv1Var2 != null) {
                            zv1Var2.yc(b);
                            break;
                        }
                    }
                }
                if (!photoViewer21.V1.o()) {
                    zv1 zv1Var3 = photoViewer21.k4;
                    if (zv1Var3 == null || !zv1Var3.U7() || ((l51Var = photoViewer21.k4.Z1) != null && l51Var.L2 != null)) {
                        photoViewer21.G1(true, 0, 0, false, false, false);
                        break;
                    } else {
                        photoViewer21.j2();
                        break;
                    }
                } else {
                    jo joVar = photoViewer21.V1.w;
                    float f = -photoViewer21.X1;
                    photoViewer21.X1 = f;
                    bm.E3(f, joVar, null);
                    cy0.E.a();
                    if (!pk7.u1(photoViewer21.U).P3() && pk7.u1(photoViewer21.U).n4.w1.f() > photoViewer21.V1.getCodePointCount()) {
                        photoViewer21.d2(photoViewer21.f0);
                        break;
                    }
                }
                break;
            case 21:
                PhotoViewer photoViewer22 = this.b;
                Drawable[] drawableArr22 = PhotoViewer.f9;
                photoViewer22.a.a(false, true);
                break;
            case 22:
                PhotoViewer photoViewer23 = this.b;
                Drawable[] drawableArr23 = PhotoViewer.f9;
                if (photoViewer23.E != null && (qn8Var = photoViewer23.d) != null) {
                    qn8Var.W();
                    photoViewer23.C(true, false);
                    break;
                }
                break;
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.f9;
                photoViewer24.m();
                if (!photoViewer24.L0()) {
                    if (photoViewer24.s1) {
                        if (photoViewer24.r8) {
                            TextureView textureView = photoViewer24.C2;
                            if (textureView instanceof bsc) {
                                bsc bscVar = (bsc) textureView;
                                if (bscVar.getVideoWidth() <= 0 || bscVar.getVideoHeight() <= 0) {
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
                Drawable[] drawableArr25 = PhotoViewer.f9;
                photoViewer25.L(-90.0f, false, null);
                break;
            case 25:
                PhotoViewer photoViewer26 = this.b;
                Drawable[] drawableArr26 = PhotoViewer.f9;
                photoViewer26.K();
                break;
            case 26:
                PhotoViewer photoViewer27 = this.b;
                Drawable[] drawableArr27 = PhotoViewer.f9;
                photoViewer27.m();
                if (!photoViewer27.L0()) {
                    if (photoViewer27.s1) {
                        if (photoViewer27.r8) {
                            TextureView textureView2 = photoViewer27.C2;
                            if (textureView2 instanceof bsc) {
                                bsc bscVar2 = (bsc) textureView2;
                                if (bscVar2.getVideoWidth() <= 0 || bscVar2.getVideoHeight() <= 0) {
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
                Drawable[] drawableArr28 = PhotoViewer.f9;
                if (view.getAlpha() >= 0.9f) {
                    photoViewer28.m();
                    if (!photoViewer28.L0()) {
                        if (photoViewer28.s1) {
                            if (photoViewer28.r8) {
                                TextureView textureView3 = photoViewer28.C2;
                                if (textureView3 instanceof bsc) {
                                    bsc bscVar3 = (bsc) textureView3;
                                    if (bscVar3.getVideoWidth() <= 0 || bscVar3.getVideoHeight() <= 0) {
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
                Drawable[] drawableArr29 = PhotoViewer.f9;
                if (photoViewer29.o6 == null) {
                    gk8 gk8Var = new gk8(photoViewer29, b3);
                    if (!photoViewer29.J2) {
                        float stateOrientation = photoViewer29.R2 - photoViewer29.D1.b.getStateOrientation();
                        if (Math.abs(stateOrientation) > 180.0f) {
                            stateOrientation = stateOrientation < 0.0f ? stateOrientation + 360.0f : -(360.0f - stateOrientation);
                        }
                        photoViewer29.L(stateOrientation, photoViewer29.D1.b.getStateMirror(), gk8Var);
                        break;
                    } else {
                        gk8Var.run();
                        break;
                    }
                }
                break;
            default:
                PhotoViewer photoViewer30 = this.b;
                Drawable[] drawableArr30 = PhotoViewer.f9;
                if (photoViewer30.t4 == 1) {
                    r63 r63Var = photoViewer30.D1.b;
                    d63 d63Var = r63Var.H;
                    if (d63Var.a.isInProgress() || d63Var.h || r63Var.a.f0) {
                    }
                }
                photoViewer30.e();
                photoViewer30.p2(0);
                break;
        }
    }
}
