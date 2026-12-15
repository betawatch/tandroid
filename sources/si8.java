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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ si8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        xpc xpcVar;
        int i2;
        Bitmap bitmap;
        Bitmap bitmap2;
        o51 o51Var;
        db7 db7Var;
        sd7 b;
        am8 am8Var;
        byte b2 = 3;
        byte b3 = 2;
        char c = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.e();
                photoViewer.o2(0);
                break;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (!photoViewer2.J1.a()) {
                    photoViewer2.o2(0);
                    break;
                } else {
                    Activity activity = photoViewer2.E;
                    if (activity != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer2.w2, activity);
                        alertDialog$Builder.a.U = ki6.M0(2131751364, "DiscardChanges");
                        alertDialog$Builder.a.S = ki6.M0(R.string.AppName, "AppName");
                        alertDialog$Builder.j(ki6.M0(2131747473, "OK"), new yi8(photoViewer2));
                        alertDialog$Builder.g(ki6.M0(2131752564, "Cancel"), null);
                        photoViewer2.b2(alertDialog$Builder);
                        break;
                    }
                }
                break;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.f9;
                photoViewer3.f8 = photoViewer3.h8;
                photoViewer3.O();
                photoViewer3.h2(false);
                photoViewer3.x1(2);
                break;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.f9;
                Object obj = photoViewer4.g7.get(photoViewer4.O4);
                if (obj instanceof ou6) {
                    ((ou6) obj).s = photoViewer4.l0();
                }
                photoViewer4.h2(false);
                photoViewer4.x1(2);
                break;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.f9;
                db7 db7Var2 = photoViewer5.S4;
                if (db7Var2 != null && db7Var2.s4()) {
                    e eVar = photoViewer5.l4;
                    if (eVar instanceof gw1) {
                        ((gw1) eVar).V9(photoViewer5.S4, false, true);
                    }
                    photoViewer5.A(true, false);
                    String str = photoViewer5.S4.T0;
                    if (str != null) {
                        Context context = LaunchActivity.I1;
                        if (context == null) {
                            context = photoViewer5.F;
                        }
                        v11.t(context, Uri.parse(str), true, false, false, null, null, false, oj7.s1(photoViewer5.U).n4.J2.f, false, false);
                        break;
                    }
                }
                break;
            case 5:
                PhotoViewer photoViewer6 = this.b;
                Drawable[] drawableArr6 = PhotoViewer.f9;
                photoViewer6.u5.m(false, true);
                photoViewer6.v5.m(false, true);
                photoViewer6.o2(0);
                break;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.f9;
                photoViewer7.u5.m(false, true);
                photoViewer7.v5.m(false, true);
                photoViewer7.e();
                photoViewer7.o2(0);
                break;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.f9;
                photoViewer8.F1(false, 0, 0, false, false, false);
                break;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.f9;
                photoViewer9.o2(5);
                break;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.f9;
                photoViewer10.z();
                break;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.f9;
                if (!photoViewer11.p5.b.R && (i = photoViewer11.O4) >= 0 && i < photoViewer11.g7.size() && (photoViewer11.g7.get(photoViewer11.O4) instanceof wu6)) {
                    wu6 wu6Var = (wu6) photoViewer11.g7.get(photoViewer11.O4);
                    long time = photoViewer11.p5.getTime();
                    String x0 = PhotoViewer.x0();
                    photoViewer11.p5.b.setLoading(true);
                    Utilities.e.b(new ug7((Object) photoViewer11, (Object) x0, (Object) wu6Var, time, (byte) 28));
                    break;
                }
                break;
            case 11:
                final PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.f9;
                if (!photoViewer12.K0()) {
                    photoViewer12.r = !photoViewer12.r;
                    ArrayList arrayList = photoViewer12.i1;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            ((xm5) obj2).f(true);
                        }
                    }
                    if (photoViewer12.r) {
                        final xm5 xm5Var = new xm5(photoViewer12.E, 3);
                        xm5Var.q(true);
                        xm5Var.u(ki6.M0(2131751168, null));
                        xm5Var.h = xm5.a(xm5Var.getText(), xm5Var.getTextPaint());
                        xm5Var.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
                        xm5Var.o(0.0f, 22.0f);
                        xm5Var.r0 = new Runnable() { // from class: qi8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                xm5 xm5Var2 = xm5Var;
                                PhotoViewer photoViewer13 = photoViewer12;
                                switch (b5) {
                                    case 0:
                                        Drawable[] drawableArr13 = PhotoViewer.f9;
                                        ArrayList arrayList2 = photoViewer13.i1;
                                        if (arrayList2 != null) {
                                            arrayList2.remove(xm5Var2);
                                            break;
                                        }
                                        break;
                                    default:
                                        Drawable[] drawableArr14 = PhotoViewer.f9;
                                        ArrayList arrayList3 = photoViewer13.i1;
                                        if (arrayList3 != null) {
                                            arrayList3.remove(xm5Var2);
                                        }
                                        ArrayList arrayList4 = photoViewer13.j1;
                                        if (arrayList4 != null) {
                                            arrayList4.remove(xm5Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        if (photoViewer12.i1 == null) {
                            photoViewer12.i1 = new ArrayList();
                        }
                        photoViewer12.f0.addView(xm5Var, l3f.e(-1, uv7.d3, 83));
                        photoViewer12.i1.add(xm5Var);
                        xm5Var.w();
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
                    if (obj3 instanceof ou6) {
                        ((ou6) obj3).s = photoViewer12.l0();
                        break;
                    }
                }
                break;
            case 12:
                final PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.f9;
                boolean U0 = photoViewer13.U0();
                boolean z = !U0;
                int i4 = photoViewer13.O4;
                if (i4 >= 0 && i4 < photoViewer13.g7.size()) {
                    Object obj4 = photoViewer13.g7.get(photoViewer13.O4);
                    if (obj4 instanceof wu6) {
                        ((wu6) obj4).O = Boolean.valueOf(z);
                        SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                        joa.e1 = U0;
                        edit.putBoolean("photoLiveDefault", U0).apply();
                        am8 am8Var2 = photoViewer13.d;
                        if (am8Var2 != null) {
                            am8Var2.m();
                        }
                    }
                }
                photoViewer13.g1.a(!photoViewer13.U0(), true);
                photoViewer13.Z7.animate().alpha(photoViewer13.U0() ? 0.45f : 1.0f).start();
                if (photoViewer13.U0() && (xpcVar = photoViewer13.G2) != null) {
                    xpcVar.f0();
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
                    ((xm5) obj5).f(true);
                }
                final xm5 xm5Var2 = new xm5(photoViewer13.E, 3);
                xm5Var2.u(bm.V2(ki6.M0(photoViewer13.U0() ? 2131748554 : 2131748553, null)));
                xm5Var2.setPadding(bm.M(6.0f), 0, bm.M(6.0f), bm.M(6.0f));
                xm5Var2.o(0.0f, 28.0f);
                final char c2 = c == true ? 1 : 0;
                xm5Var2.r0 = new Runnable() { // from class: qi8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = c2;
                        xm5 xm5Var22 = xm5Var2;
                        PhotoViewer photoViewer132 = photoViewer13;
                        switch (b5) {
                            case 0:
                                Drawable[] drawableArr132 = PhotoViewer.f9;
                                ArrayList arrayList22 = photoViewer132.i1;
                                if (arrayList22 != null) {
                                    arrayList22.remove(xm5Var22);
                                    break;
                                }
                                break;
                            default:
                                Drawable[] drawableArr14 = PhotoViewer.f9;
                                ArrayList arrayList3 = photoViewer132.i1;
                                if (arrayList3 != null) {
                                    arrayList3.remove(xm5Var22);
                                }
                                ArrayList arrayList4 = photoViewer132.j1;
                                if (arrayList4 != null) {
                                    arrayList4.remove(xm5Var22);
                                    break;
                                }
                                break;
                        }
                    }
                };
                photoViewer13.f0.addView(xm5Var2, l3f.e(-1, uv7.d3, 83));
                photoViewer13.i1.add(xm5Var2);
                photoViewer13.j1.add(xm5Var2);
                xm5Var2.w();
                break;
            case 13:
                PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.f9;
                if (photoViewer14.d != null && !photoViewer14.K0()) {
                    photoViewer14.d.n();
                    photoViewer14.A(true, false);
                    break;
                }
                break;
            case 14:
                PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.f9;
                if (photoViewer15.d != null && !photoViewer15.K0()) {
                    photoViewer15.d.n();
                    photoViewer15.A(true, false);
                    break;
                }
                break;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.f9;
                if (!photoViewer16.C7) {
                    ol8 ol8Var = photoViewer16.s5;
                    if (!ol8Var.R && ol8Var.o0 != 1 && (i2 = photoViewer16.O4) >= 0 && i2 < photoViewer16.g7.size() && !photoViewer16.o5.W) {
                        ou6 ou6Var = (ou6) photoViewer16.g7.get(photoViewer16.O4);
                        boolean isEmpty = TextUtils.isEmpty(ou6Var.i);
                        boolean z2 = !isEmpty;
                        ol8 ol8Var2 = photoViewer16.s5;
                        byte b5 = ol8Var2.o0;
                        if (b5 != 0) {
                            if (b5 != 2) {
                                photoViewer16.o5.l();
                                photoViewer16.o5.getThanosEffect();
                                ldb ldbVar = photoViewer16.o5;
                                ldbVar.M = false;
                                ldbVar.F = null;
                                ImageReceiver imageReceiver = photoViewer16.B4;
                                if (isEmpty || (bitmap = ldbVar.L) == null) {
                                    bitmap = ldbVar.J;
                                }
                                imageReceiver.f0(bitmap);
                                photoViewer16.s5.setCutOutState(true);
                                photoViewer16.g2(false, true);
                                photoViewer16.e();
                                break;
                            } else {
                                ol8Var2.setCutOutState(true);
                                photoViewer16.g2(false, true);
                                photoViewer16.o5.g();
                                photoViewer16.f0.invalidate();
                                break;
                            }
                        } else {
                            ol8Var2.setCancelState(true);
                            ldb ldbVar2 = photoViewer16.o5;
                            u62 u62Var = new u62(photoViewer16, z2, ou6Var, b2);
                            ldbVar2.getClass();
                            ldbVar2.setOnClickListener(new ny8(ldbVar2, u62Var, (byte) 26));
                            TextView textView = ldbVar2.N;
                            textView.setText(ki6.M0(2131745309, null));
                            textView.animate().cancel();
                            textView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(f73.h).start();
                            ValueAnimator valueAnimator = ldbVar2.O;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            ldbVar2.R = ldbVar2.S;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ldbVar2.O = ofFloat;
                            ofFloat.addUpdateListener(new gaa(ldbVar2, (byte) 23));
                            ldbVar2.O.setRepeatCount(-1);
                            ldbVar2.O.setRepeatMode(1);
                            ldbVar2.O.setDuration(2400L);
                            ldbVar2.O.setInterpolator(new LinearInterpolator());
                            ldbVar2.O.start();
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
                ldb ldbVar3 = photoViewer17.o5;
                if (ldbVar3 != null) {
                    ldbVar3.setOutlineVisible(false);
                }
                photoViewer17.N1 = true;
                al8 al8Var = photoViewer17.O1;
                if (al8Var != null) {
                    al8Var.setEraser(true);
                }
                photoViewer17.o2(4);
                break;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.f9;
                photoViewer18.u5.m(false, true);
                photoViewer18.v5.m(true, true);
                ldb ldbVar4 = photoViewer18.o5;
                if (ldbVar4 != null) {
                    ldbVar4.setOutlineVisible(false);
                }
                photoViewer18.N1 = false;
                al8 al8Var2 = photoViewer18.O1;
                if (al8Var2 != null) {
                    al8Var2.setEraser(false);
                }
                photoViewer18.o2(4);
                break;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.f9;
                al8 al8Var3 = photoViewer19.O1;
                if (al8Var3 != null) {
                    kjc kjcVar = al8Var3.b;
                    if (kjcVar.a()) {
                        kjcVar.c();
                        break;
                    }
                }
                photoViewer19.o2(0);
                photoViewer19.o5.l();
                boolean isEmpty2 = TextUtils.isEmpty(((ou6) photoViewer19.g7.get(photoViewer19.O4)).i);
                ldb ldbVar5 = photoViewer19.o5;
                if (ldbVar5 != null && !ldbVar5.H) {
                    ldbVar5.M = false;
                    ldbVar5.F = null;
                }
                ImageReceiver imageReceiver2 = photoViewer19.B4;
                if (isEmpty2 || (bitmap2 = ldbVar5.L) == null) {
                    bitmap2 = ldbVar5.J;
                }
                imageReceiver2.f0(bitmap2);
                ldb ldbVar6 = photoViewer19.o5;
                if (ldbVar6 == null || !ldbVar6.H) {
                    photoViewer19.s5.setCutOutState(true);
                }
                photoViewer19.k2(true, true);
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
                gw1 gw1Var = photoViewer21.k4;
                if (gw1Var != null && (db7Var = gw1Var.H5) != null && db7Var.t5() && !bf2.z(photoViewer21.U, 24, db7.B0(photoViewer21.k4.H5.k))) {
                    if (photoViewer21.l4 == null || (b = photoViewer21.k4.y5) == null) {
                        b = sd7.b(photoViewer21.k4.H5.k.suggested_post);
                    }
                    if (!g7b.R(photoViewer21.U, b.a)) {
                        gw1 gw1Var2 = photoViewer21.k4;
                        if (gw1Var2 != null) {
                            gw1Var2.vc(b);
                            break;
                        }
                    }
                }
                if (!photoViewer21.V1.o()) {
                    gw1 gw1Var3 = photoViewer21.k4;
                    if (gw1Var3 == null || !gw1Var3.T7() || ((o51Var = photoViewer21.k4.Y1) != null && o51Var.L2 != null)) {
                        photoViewer21.F1(true, 0, 0, false, false, false);
                        break;
                    } else {
                        photoViewer21.i2();
                        break;
                    }
                } else {
                    jo joVar = photoViewer21.V1.w;
                    float f = -photoViewer21.X1;
                    photoViewer21.X1 = f;
                    bm.D3(f, joVar, null);
                    gy0.E.a();
                    if (!oj7.s1(photoViewer21.U).N3() && oj7.s1(photoViewer21.U).n4.q1.f() > photoViewer21.V1.getCodePointCount()) {
                        photoViewer21.c2(photoViewer21.f0);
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
                if (photoViewer23.E != null && (am8Var = photoViewer23.d) != null) {
                    am8Var.W();
                    photoViewer23.A(true, false);
                    break;
                }
                break;
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.f9;
                photoViewer24.l();
                if (!photoViewer24.K0()) {
                    if (photoViewer24.s1) {
                        if (photoViewer24.r8) {
                            TextureView textureView = photoViewer24.C2;
                            if (textureView instanceof xoc) {
                                xoc xocVar = (xoc) textureView;
                                if (xocVar.getVideoWidth() <= 0 || xocVar.getVideoHeight() <= 0) {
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
                photoViewer27.l();
                if (!photoViewer27.K0()) {
                    if (photoViewer27.s1) {
                        if (photoViewer27.r8) {
                            TextureView textureView2 = photoViewer27.C2;
                            if (textureView2 instanceof xoc) {
                                xoc xocVar2 = (xoc) textureView2;
                                if (xocVar2.getVideoWidth() <= 0 || xocVar2.getVideoHeight() <= 0) {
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
                Drawable[] drawableArr28 = PhotoViewer.f9;
                if (view.getAlpha() >= 0.9f) {
                    photoViewer28.l();
                    if (!photoViewer28.K0()) {
                        if (photoViewer28.s1) {
                            if (photoViewer28.r8) {
                                TextureView textureView3 = photoViewer28.C2;
                                if (textureView3 instanceof xoc) {
                                    xoc xocVar3 = (xoc) textureView3;
                                    if (xocVar3.getVideoWidth() <= 0 || xocVar3.getVideoHeight() <= 0) {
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
                Drawable[] drawableArr29 = PhotoViewer.f9;
                if (photoViewer29.o6 == null) {
                    ri8 ri8Var = new ri8(photoViewer29, b3);
                    if (!photoViewer29.J2) {
                        float stateOrientation = photoViewer29.R2 - photoViewer29.D1.b.getStateOrientation();
                        if (Math.abs(stateOrientation) > 180.0f) {
                            stateOrientation = stateOrientation < 0.0f ? stateOrientation + 360.0f : -(360.0f - stateOrientation);
                        }
                        photoViewer29.L(stateOrientation, photoViewer29.D1.b.getStateMirror(), ri8Var);
                        break;
                    } else {
                        ri8Var.run();
                        break;
                    }
                }
                break;
            default:
                PhotoViewer photoViewer30 = this.b;
                Drawable[] drawableArr30 = PhotoViewer.f9;
                if (photoViewer30.t4 == 1) {
                    w63 w63Var = photoViewer30.D1.b;
                    i63 i63Var = w63Var.H;
                    if (i63Var.a.isInProgress() || i63Var.h || w63Var.a.f0) {
                    }
                }
                photoViewer30.e();
                photoViewer30.o2(0);
                break;
        }
    }
}
