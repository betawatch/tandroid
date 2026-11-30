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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gd8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ gd8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        jjc jjcVar;
        int i2;
        Bitmap bitmap;
        Bitmap bitmap2;
        g41 g41Var;
        a77 a77Var;
        k97 b;
        mg8 mg8Var;
        byte b2 = 24;
        byte b3 = 3;
        byte b4 = 2;
        char c = 1;
        final byte b5 = 0;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.e();
                photoViewer.o2(0);
                break;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (!photoViewer2.J1.a()) {
                    photoViewer2.o2(0);
                    break;
                } else {
                    Activity activity = photoViewer2.E;
                    if (activity != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer2.w2, activity);
                        alertDialog$Builder.a.U = xd6.M0(2131751362, "DiscardChanges");
                        alertDialog$Builder.a.S = xd6.M0(R.string.AppName, "AppName");
                        alertDialog$Builder.j(xd6.M0(2131747550, "OK"), new md8(photoViewer2));
                        alertDialog$Builder.g(xd6.M0(2131752562, "Cancel"), null);
                        photoViewer2.b2(alertDialog$Builder);
                        break;
                    }
                }
                break;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer3.e8 = photoViewer3.g8;
                photoViewer3.N();
                photoViewer3.h2(false);
                photoViewer3.x1(2);
                break;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                Object obj = photoViewer4.g7.get(photoViewer4.O4);
                if (obj instanceof nq6) {
                    ((nq6) obj).s = photoViewer4.l0();
                }
                photoViewer4.h2(false);
                photoViewer4.x1(2);
                break;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                a77 a77Var2 = photoViewer5.S4;
                if (a77Var2 != null && a77Var2.q4()) {
                    e eVar = photoViewer5.l4;
                    if (eVar instanceof cv1) {
                        ((cv1) eVar).X9(photoViewer5.S4, false, true);
                    }
                    photoViewer5.z(true, false);
                    String str = photoViewer5.S4.T0;
                    if (str != null) {
                        Context context = LaunchActivity.H1;
                        if (context == null) {
                            context = photoViewer5.F;
                        }
                        n01.t(context, Uri.parse(str), true, false, false, null, null, false, ef7.s1(photoViewer5.U).l4.J2.f, false, false);
                        break;
                    }
                }
                break;
            case 5:
                PhotoViewer photoViewer6 = this.b;
                Drawable[] drawableArr6 = PhotoViewer.e9;
                photoViewer6.u5.m(false, true);
                photoViewer6.v5.m(false, true);
                photoViewer6.o2(0);
                break;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.e9;
                photoViewer7.u5.m(false, true);
                photoViewer7.v5.m(false, true);
                photoViewer7.e();
                photoViewer7.o2(0);
                break;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.e9;
                photoViewer8.F1(false, 0, 0, false, false, false);
                break;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.e9;
                photoViewer9.o2(5);
                break;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.e9;
                photoViewer10.y();
                break;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.e9;
                if (!photoViewer11.p5.b.R && (i = photoViewer11.O4) >= 0 && i < photoViewer11.g7.size() && (photoViewer11.g7.get(photoViewer11.O4) instanceof uq6)) {
                    uq6 uq6Var = (uq6) photoViewer11.g7.get(photoViewer11.O4);
                    long time = photoViewer11.p5.getTime();
                    String x0 = PhotoViewer.x0();
                    photoViewer11.p5.b.setLoading(true);
                    Utilities.e.c(new lc7((Object) photoViewer11, (Object) x0, (Object) uq6Var, time, (byte) 28));
                    break;
                }
                break;
            case 11:
                final PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.e9;
                if (!photoViewer12.K0()) {
                    photoViewer12.r = !photoViewer12.r;
                    ArrayList arrayList = photoViewer12.i1;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            ((ni5) obj2).f(true);
                        }
                    }
                    if (photoViewer12.r) {
                        final ni5 ni5Var = new ni5(photoViewer12.E, 3);
                        ni5Var.q(true);
                        ni5Var.u(xd6.M0(2131751166, null));
                        ni5Var.h = ni5.a(ni5Var.getText(), ni5Var.getTextPaint());
                        ni5Var.setPadding(hl.M(6.0f), 0, hl.M(6.0f), 0);
                        ni5Var.o(0.0f, 22.0f);
                        ni5Var.r0 = new Runnable() { // from class: ed8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b6 = b5;
                                ni5 ni5Var2 = ni5Var;
                                PhotoViewer photoViewer13 = photoViewer12;
                                switch (b6) {
                                    case 0:
                                        Drawable[] drawableArr13 = PhotoViewer.e9;
                                        ArrayList arrayList2 = photoViewer13.i1;
                                        if (arrayList2 != null) {
                                            arrayList2.remove(ni5Var2);
                                            break;
                                        }
                                        break;
                                    default:
                                        Drawable[] drawableArr14 = PhotoViewer.e9;
                                        ArrayList arrayList3 = photoViewer13.i1;
                                        if (arrayList3 != null) {
                                            arrayList3.remove(ni5Var2);
                                        }
                                        ArrayList arrayList4 = photoViewer13.j1;
                                        if (arrayList4 != null) {
                                            arrayList4.remove(ni5Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        if (photoViewer12.i1 == null) {
                            photoViewer12.i1 = new ArrayList();
                        }
                        photoViewer12.f0.addView(ni5Var, rwe.e(-1, lq7.d3, 83));
                        photoViewer12.i1.add(ni5Var);
                        ni5Var.w();
                    }
                    photoViewer12.J2();
                    photoViewer12.P2();
                    if (photoViewer12.r) {
                        CheckBox checkBox = photoViewer12.O0;
                        if (!checkBox.y) {
                            checkBox.callOnClick();
                            break;
                        }
                    }
                    Object obj3 = photoViewer12.g7.get(photoViewer12.O4);
                    if (obj3 instanceof nq6) {
                        ((nq6) obj3).s = photoViewer12.l0();
                        break;
                    }
                }
                break;
            case 12:
                final PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.e9;
                boolean U0 = photoViewer13.U0();
                boolean z = !U0;
                int i4 = photoViewer13.O4;
                if (i4 >= 0 && i4 < photoViewer13.g7.size()) {
                    Object obj4 = photoViewer13.g7.get(photoViewer13.O4);
                    if (obj4 instanceof uq6) {
                        ((uq6) obj4).O = Boolean.valueOf(z);
                        SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                        qia.e1 = U0;
                        edit.putBoolean("photoLiveDefault", U0).apply();
                        mg8 mg8Var2 = photoViewer13.d;
                        if (mg8Var2 != null) {
                            mg8Var2.m();
                        }
                    }
                }
                photoViewer13.g1.a(!photoViewer13.U0(), true);
                photoViewer13.Y7.animate().alpha(photoViewer13.U0() ? 0.45f : 1.0f).start();
                if (photoViewer13.U0() && (jjcVar = photoViewer13.G2) != null) {
                    jjcVar.f0();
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
                    ((ni5) obj5).f(true);
                }
                final ni5 ni5Var2 = new ni5(photoViewer13.E, 3);
                ni5Var2.u(hl.T2(xd6.M0(photoViewer13.U0() ? 2131748582 : 2131748581, null)));
                ni5Var2.setPadding(hl.M(6.0f), 0, hl.M(6.0f), hl.M(6.0f));
                ni5Var2.o(0.0f, 28.0f);
                final char c2 = c == true ? 1 : 0;
                ni5Var2.r0 = new Runnable() { // from class: ed8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = c2;
                        ni5 ni5Var22 = ni5Var2;
                        PhotoViewer photoViewer132 = photoViewer13;
                        switch (b6) {
                            case 0:
                                Drawable[] drawableArr132 = PhotoViewer.e9;
                                ArrayList arrayList22 = photoViewer132.i1;
                                if (arrayList22 != null) {
                                    arrayList22.remove(ni5Var22);
                                    break;
                                }
                                break;
                            default:
                                Drawable[] drawableArr14 = PhotoViewer.e9;
                                ArrayList arrayList3 = photoViewer132.i1;
                                if (arrayList3 != null) {
                                    arrayList3.remove(ni5Var22);
                                }
                                ArrayList arrayList4 = photoViewer132.j1;
                                if (arrayList4 != null) {
                                    arrayList4.remove(ni5Var22);
                                    break;
                                }
                                break;
                        }
                    }
                };
                photoViewer13.f0.addView(ni5Var2, rwe.e(-1, lq7.d3, 83));
                photoViewer13.i1.add(ni5Var2);
                photoViewer13.j1.add(ni5Var2);
                ni5Var2.w();
                break;
            case 13:
                PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.e9;
                if (photoViewer14.d != null && !photoViewer14.K0()) {
                    photoViewer14.d.n();
                    photoViewer14.z(true, false);
                    break;
                }
                break;
            case 14:
                PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.e9;
                if (photoViewer15.d != null && !photoViewer15.K0()) {
                    photoViewer15.d.n();
                    photoViewer15.z(true, false);
                    break;
                }
                break;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.e9;
                if (!photoViewer16.B7) {
                    ag8 ag8Var = photoViewer16.s5;
                    if (!ag8Var.R && ag8Var.o0 != 1 && (i2 = photoViewer16.O4) >= 0 && i2 < photoViewer16.g7.size() && !photoViewer16.o5.W) {
                        nq6 nq6Var = (nq6) photoViewer16.g7.get(photoViewer16.O4);
                        boolean isEmpty = TextUtils.isEmpty(nq6Var.i);
                        boolean z2 = !isEmpty;
                        ag8 ag8Var2 = photoViewer16.s5;
                        byte b6 = ag8Var2.o0;
                        if (b6 != 0) {
                            if (b6 != 2) {
                                photoViewer16.o5.l();
                                photoViewer16.o5.getThanosEffect();
                                g7b g7bVar = photoViewer16.o5;
                                g7bVar.M = false;
                                g7bVar.F = null;
                                ImageReceiver imageReceiver = photoViewer16.B4;
                                if (isEmpty || (bitmap = g7bVar.L) == null) {
                                    bitmap = g7bVar.J;
                                }
                                imageReceiver.f0(bitmap);
                                photoViewer16.s5.setCutOutState(true);
                                photoViewer16.g2(false, true);
                                photoViewer16.e();
                                break;
                            } else {
                                ag8Var2.setCutOutState(true);
                                photoViewer16.g2(false, true);
                                photoViewer16.o5.g();
                                photoViewer16.f0.invalidate();
                                break;
                            }
                        } else {
                            ag8Var2.setCancelState(true);
                            g7b g7bVar2 = photoViewer16.o5;
                            j52 j52Var = new j52(photoViewer16, z2, nq6Var, b3);
                            g7bVar2.getClass();
                            g7bVar2.setOnClickListener(new b19(g7bVar2, j52Var, b2));
                            TextView textView = g7bVar2.N;
                            textView.setText(xd6.M0(2131745395, null));
                            textView.animate().cancel();
                            textView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(v43.h).start();
                            ValueAnimator valueAnimator = g7bVar2.O;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            g7bVar2.R = g7bVar2.S;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            g7bVar2.O = ofFloat;
                            ofFloat.addUpdateListener(new opa(g7bVar2, (byte) 12));
                            g7bVar2.O.setRepeatCount(-1);
                            g7bVar2.O.setRepeatMode(1);
                            g7bVar2.O.setDuration(2400L);
                            g7bVar2.O.setInterpolator(new LinearInterpolator());
                            g7bVar2.O.start();
                            photoViewer16.f0.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 16:
                PhotoViewer photoViewer17 = this.b;
                Drawable[] drawableArr17 = PhotoViewer.e9;
                photoViewer17.u5.m(true, true);
                photoViewer17.v5.m(false, true);
                g7b g7bVar3 = photoViewer17.o5;
                if (g7bVar3 != null) {
                    g7bVar3.setOutlineVisible(false);
                }
                photoViewer17.N1 = true;
                of8 of8Var = photoViewer17.O1;
                if (of8Var != null) {
                    of8Var.setEraser(true);
                }
                photoViewer17.o2(4);
                break;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.e9;
                photoViewer18.u5.m(false, true);
                photoViewer18.v5.m(true, true);
                g7b g7bVar4 = photoViewer18.o5;
                if (g7bVar4 != null) {
                    g7bVar4.setOutlineVisible(false);
                }
                photoViewer18.N1 = false;
                of8 of8Var2 = photoViewer18.O1;
                if (of8Var2 != null) {
                    of8Var2.setEraser(false);
                }
                photoViewer18.o2(4);
                break;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.e9;
                of8 of8Var3 = photoViewer19.O1;
                if (of8Var3 != null) {
                    zcc zccVar = of8Var3.b;
                    if (zccVar.a()) {
                        zccVar.c();
                        break;
                    }
                }
                photoViewer19.o2(0);
                photoViewer19.o5.l();
                boolean isEmpty2 = TextUtils.isEmpty(((nq6) photoViewer19.g7.get(photoViewer19.O4)).i);
                g7b g7bVar5 = photoViewer19.o5;
                if (g7bVar5 != null && !g7bVar5.H) {
                    g7bVar5.M = false;
                    g7bVar5.F = null;
                }
                ImageReceiver imageReceiver2 = photoViewer19.B4;
                if (isEmpty2 || (bitmap2 = g7bVar5.L) == null) {
                    bitmap2 = g7bVar5.J;
                }
                imageReceiver2.f0(bitmap2);
                g7b g7bVar6 = photoViewer19.o5;
                if (g7bVar6 == null || !g7bVar6.H) {
                    photoViewer19.s5.setCutOutState(true);
                }
                photoViewer19.k2(true, true);
                break;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.e9;
                if (photoViewer20.o5 != null) {
                    photoViewer20.x5.m(!r15.u0, true);
                    photoViewer20.o5.setOutlineVisible((!photoViewer20.x5.u0 || photoViewer20.u5.u0 || photoViewer20.v5.u0) ? false : true);
                    break;
                }
                break;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.e9;
                cv1 cv1Var = photoViewer21.k4;
                if (cv1Var != null && (a77Var = cv1Var.H5) != null && a77Var.o5() && !gd2.z(photoViewer21.U, 24, a77.B0(photoViewer21.k4.H5.k))) {
                    if (photoViewer21.l4 == null || (b = photoViewer21.k4.y5) == null) {
                        b = k97.b(photoViewer21.k4.H5.k.suggested_post);
                    }
                    if (!e1b.R(photoViewer21.U, b.a)) {
                        cv1 cv1Var2 = photoViewer21.k4;
                        if (cv1Var2 != null) {
                            cv1Var2.vc(b);
                            break;
                        }
                    }
                }
                if (!photoViewer21.V1.o()) {
                    cv1 cv1Var3 = photoViewer21.k4;
                    if (cv1Var3 == null || !cv1Var3.V7() || ((g41Var = photoViewer21.k4.Y1) != null && g41Var.E3 != null)) {
                        photoViewer21.F1(true, 0, 0, false, false, false);
                        break;
                    } else {
                        photoViewer21.i2();
                        break;
                    }
                } else {
                    in inVar = photoViewer21.V1.w;
                    float f = -photoViewer21.X1;
                    photoViewer21.X1 = f;
                    hl.B3(f, inVar, null);
                    yw0.E.a();
                    if (!ef7.s1(photoViewer21.U).M3() && ef7.s1(photoViewer21.U).l4.q1.f() > photoViewer21.V1.getCodePointCount()) {
                        photoViewer21.c2(photoViewer21.f0);
                        break;
                    }
                }
                break;
            case 21:
                PhotoViewer photoViewer22 = this.b;
                Drawable[] drawableArr22 = PhotoViewer.e9;
                photoViewer22.a.a(false, true);
                break;
            case 22:
                PhotoViewer photoViewer23 = this.b;
                Drawable[] drawableArr23 = PhotoViewer.e9;
                if (photoViewer23.E != null && (mg8Var = photoViewer23.d) != null) {
                    mg8Var.W();
                    photoViewer23.z(true, false);
                    break;
                }
                break;
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.e9;
                photoViewer24.l();
                if (!photoViewer24.K0()) {
                    if (photoViewer24.s1) {
                        if (photoViewer24.q8) {
                            TextureView textureView = photoViewer24.C2;
                            if (textureView instanceof jic) {
                                jic jicVar = (jic) textureView;
                                if (jicVar.getVideoWidth() <= 0 || jicVar.getVideoHeight() <= 0) {
                                }
                            }
                        }
                    }
                    photoViewer24.o2(1);
                    break;
                }
                break;
            case 24:
                PhotoViewer photoViewer25 = this.b;
                Drawable[] drawableArr25 = PhotoViewer.e9;
                photoViewer25.K(-90.0f, false, null);
                break;
            case 25:
                PhotoViewer photoViewer26 = this.b;
                Drawable[] drawableArr26 = PhotoViewer.e9;
                photoViewer26.J();
                break;
            case 26:
                PhotoViewer photoViewer27 = this.b;
                Drawable[] drawableArr27 = PhotoViewer.e9;
                photoViewer27.l();
                if (!photoViewer27.K0()) {
                    if (photoViewer27.s1) {
                        if (photoViewer27.q8) {
                            TextureView textureView2 = photoViewer27.C2;
                            if (textureView2 instanceof jic) {
                                jic jicVar2 = (jic) textureView2;
                                if (jicVar2.getVideoWidth() <= 0 || jicVar2.getVideoHeight() <= 0) {
                                }
                            }
                        }
                    }
                    photoViewer27.o2(3);
                    break;
                }
                break;
            case 27:
                PhotoViewer photoViewer28 = this.b;
                Drawable[] drawableArr28 = PhotoViewer.e9;
                if (view.getAlpha() >= 0.9f) {
                    photoViewer28.l();
                    if (!photoViewer28.K0()) {
                        if (photoViewer28.s1) {
                            if (photoViewer28.q8) {
                                TextureView textureView3 = photoViewer28.C2;
                                if (textureView3 instanceof jic) {
                                    jic jicVar3 = (jic) textureView3;
                                    if (jicVar3.getVideoWidth() <= 0 || jicVar3.getVideoHeight() <= 0) {
                                    }
                                }
                            }
                        }
                        photoViewer28.o2(2);
                        break;
                    }
                }
                break;
            case 28:
                PhotoViewer photoViewer29 = this.b;
                Drawable[] drawableArr29 = PhotoViewer.e9;
                if (photoViewer29.o6 == null) {
                    fd8 fd8Var = new fd8(photoViewer29, b4);
                    if (!photoViewer29.J2) {
                        float stateOrientation = photoViewer29.R2 - photoViewer29.D1.b.getStateOrientation();
                        if (Math.abs(stateOrientation) > 180.0f) {
                            stateOrientation = stateOrientation < 0.0f ? stateOrientation + 360.0f : -(360.0f - stateOrientation);
                        }
                        photoViewer29.K(stateOrientation, photoViewer29.D1.b.getStateMirror(), fd8Var);
                        break;
                    } else {
                        fd8Var.run();
                        break;
                    }
                }
                break;
            default:
                PhotoViewer photoViewer30 = this.b;
                Drawable[] drawableArr30 = PhotoViewer.e9;
                if (photoViewer30.t4 == 1) {
                    m43 m43Var = photoViewer30.D1.b;
                    y33 y33Var = m43Var.H;
                    if (y33Var.a.isInProgress() || y33Var.h || m43Var.a.f0) {
                    }
                }
                photoViewer30.e();
                photoViewer30.o2(0);
                break;
        }
    }
}
