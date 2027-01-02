// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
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
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kc8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ kc8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j5b j5bVar;
        int i;
        aof aofVar;
        int i2;
        Bitmap bitmap;
        Bitmap bitmap2;
        f51 f51Var;
        n57 n57Var;
        s77 b;
        qf8 qf8Var;
        byte b2 = 3;
        char c = 1;
        final byte b3 = 0;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.e();
                photoViewer.p2(0);
                break;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                if (!photoViewer2.M1.a()) {
                    photoViewer2.p2(0);
                    break;
                } else {
                    Activity activity = photoViewer2.H;
                    if (activity != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer2.z2, activity);
                        alertDialog$Builder.a.X = md6.M0(2131751328, "DiscardChanges");
                        alertDialog$Builder.a.V = md6.M0(R.string.AppName, "AppName");
                        alertDialog$Builder.j(md6.M0(2131747363, "OK"), new sc8(photoViewer2));
                        alertDialog$Builder.g(md6.M0(2131752532, "Cancel"), null);
                        photoViewer2.c2(alertDialog$Builder);
                        break;
                    }
                }
                break;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.m9;
                cof cofVar = photoViewer3.o7;
                if (cofVar != null && cofVar.d && LocalTranslate.h() && (j5bVar = cofVar.b) != null && j5bVar.B() != null) {
                    rlf rlfVar = photoViewer3.v7;
                    j5b j5bVar2 = photoViewer3.o7.b;
                    String B = j5bVar2 == null ? null : j5bVar2.B();
                    cof cofVar2 = photoViewer3.o7;
                    cofVar2.getClass();
                    String d = cof.d();
                    j5b j5bVar3 = cofVar2.b;
                    String B2 = j5bVar3 == null ? null : j5bVar3.B();
                    if (d == null || d.equals(B2)) {
                        d = null;
                    }
                    rlfVar.a = B;
                    ContextThemeWrapper contextThemeWrapper = (ContextThemeWrapper) rlfVar.f;
                    xc6.q();
                    LinearLayout linearLayout = (LinearLayout) rlfVar.c;
                    linearLayout.removeAllViews();
                    LinearLayout linearLayout2 = (LinearLayout) rlfVar.d;
                    linearLayout2.removeAllViews();
                    gj3 gj3Var = (gj3) rlfVar.e;
                    gj3Var.scrollTo(0, 0);
                    ArrayList arrayList = (ArrayList) rlfVar.i;
                    arrayList.clear();
                    ArrayList arrayList2 = (ArrayList) rlfVar.j;
                    arrayList2.clear();
                    c8 a = rlfVar.a(linearLayout, md6.M0(2131742940, null));
                    boolean z = d == null;
                    a.d(-328966, -328966);
                    int i3 = 268435455;
                    a.setSelectorColor(268435455);
                    a.setChecked(z);
                    String H0 = B == null ? null : qaf.H0(B, null, null);
                    if (H0 != null) {
                        a.setSubtext(qaf.B0(H0));
                        TextView textView = a.b;
                        if (textView != null) {
                            textView.setPadding(0, 0, 0, 0);
                            a.setSubtextColor(-1711276033);
                        }
                    }
                    a.setOnClickListener(new t4f(rlfVar, (byte) 4));
                    View frameLayout = new FrameLayout(contextThemeWrapper);
                    frameLayout.setMinimumWidth(pm.M(196.0f));
                    frameLayout.setBackgroundColor(-15198184);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, pm.M(8.0f));
                    if (md6.a0) {
                        layoutParams.gravity = 5;
                    }
                    linearLayout.addView(frameLayout, layoutParams);
                    linearLayout.addView(gj3Var, new LinearLayout.LayoutParams(-1, -2));
                    String[] k0 = yte.k0(contextThemeWrapper, yhf.w0);
                    int length = k0.length;
                    int i4 = 0;
                    while (i4 < length) {
                        String str = k0[i4];
                        if (!str.equals(B)) {
                            String B0 = qaf.B0(qaf.H0(str, null, null));
                            c8 a2 = rlfVar.a(linearLayout2, B0);
                            qaf.O0(a2, str, B0);
                            boolean equals = str.equals(d);
                            a2.d(-328966, -328966);
                            a2.setSelectorColor(i3);
                            a2.setChecked(equals);
                            a2.setOnClickListener(new ppe(rlfVar, str, (byte) 15));
                            arrayList.add(a2);
                            arrayList2.add(str);
                        }
                        i4++;
                        i3 = 268435455;
                    }
                    rlfVar.c();
                    photoViewer3.u7.b();
                    break;
                }
                break;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.m9;
                Activity activity2 = photoViewer4.H;
                if (activity2 != null) {
                    photoViewer4.c4 = false;
                    photoViewer4.b4 = (byte) 1;
                    if (photoViewer4.a4 == -10) {
                        photoViewer4.a4 = activity2.getRequestedOrientation();
                    }
                    int rotation = ((WindowManager) photoViewer4.H.getSystemService("window")).getDefaultDisplay().getRotation();
                    Activity activity3 = photoViewer4.H;
                    if (rotation == 3) {
                        activity3.setRequestedOrientation(8);
                    } else {
                        activity3.setRequestedOrientation(0);
                    }
                    photoViewer4.u2(false, false);
                    break;
                }
                break;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.m9;
                n57 n57Var2 = photoViewer5.V4;
                if (n57Var2 != null && n57Var2.E4()) {
                    e eVar = photoViewer5.o4;
                    if (eVar instanceof ku1) {
                        ((ku1) eVar).ja(photoViewer5.V4, false, true);
                    }
                    photoViewer5.A(true, false);
                    String str2 = photoViewer5.V4.T0;
                    if (str2 != null) {
                        Context context = LaunchActivity.N1;
                        if (context == null) {
                            context = photoViewer5.I;
                        }
                        i4h.t(context, Uri.parse(str2), true, false, false, null, null, false, rd7.w1(photoViewer5.X).r4.S2.f, false, false);
                        break;
                    }
                }
                break;
            case 5:
                PhotoViewer photoViewer6 = this.b;
                Drawable[] drawableArr6 = PhotoViewer.m9;
                photoViewer6.m8 = photoViewer6.o8;
                photoViewer6.O();
                photoViewer6.i2(false);
                photoViewer6.y1(2);
                break;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.m9;
                photoViewer7.x5.m(false, true);
                photoViewer7.y5.m(false, true);
                photoViewer7.p2(0);
                break;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.m9;
                photoViewer8.x5.m(false, true);
                photoViewer8.y5.m(false, true);
                photoViewer8.e();
                photoViewer8.p2(0);
                break;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.m9;
                Object obj = photoViewer9.j7.get(photoViewer9.R4);
                if (obj instanceof pp6) {
                    ((pp6) obj).s = photoViewer9.m0();
                }
                photoViewer9.i2(false);
                photoViewer9.y1(2);
                break;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.m9;
                photoViewer10.G1(false, 0, 0, false, false, false);
                break;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.m9;
                photoViewer11.z();
                break;
            case 11:
                PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.m9;
                photoViewer12.p2(5);
                break;
            case 12:
                PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.m9;
                if (!photoViewer13.s5.b.U && (i = photoViewer13.R4) >= 0 && i < photoViewer13.j7.size() && (photoViewer13.j7.get(photoViewer13.R4) instanceof vp6)) {
                    vp6 vp6Var = (vp6) photoViewer13.j7.get(photoViewer13.R4);
                    long time = photoViewer13.s5.getTime();
                    String y0 = PhotoViewer.y0();
                    photoViewer13.s5.b.setLoading(true);
                    Utilities.e.b(new qa7((Object) photoViewer13, (Object) y0, (Object) vp6Var, time, (byte) 28));
                    break;
                }
                break;
            case 13:
                final PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.m9;
                if (!photoViewer14.L0()) {
                    photoViewer14.r = !photoViewer14.r;
                    ArrayList arrayList3 = photoViewer14.l1;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj2 = arrayList3.get(i5);
                            i5++;
                            ((yh5) obj2).f(true);
                        }
                    }
                    if (photoViewer14.r) {
                        final yh5 yh5Var = new yh5(photoViewer14.H, 3);
                        yh5Var.r(true);
                        yh5Var.v(md6.M0(2131751132, null));
                        yh5Var.h = yh5.a(yh5Var.getText(), yh5Var.getTextPaint());
                        yh5Var.setPadding(pm.M(6.0f), 0, pm.M(6.0f), 0);
                        yh5Var.p(0.0f, 22.0f);
                        final char c2 = c == true ? 1 : 0;
                        yh5Var.u0 = new Runnable() { // from class: oc8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = c2;
                                yh5 yh5Var2 = yh5Var;
                                PhotoViewer photoViewer15 = photoViewer14;
                                switch (b4) {
                                    case 0:
                                        Drawable[] drawableArr15 = PhotoViewer.m9;
                                        ArrayList arrayList4 = photoViewer15.l1;
                                        if (arrayList4 != null) {
                                            arrayList4.remove(yh5Var2);
                                        }
                                        ArrayList arrayList5 = photoViewer15.m1;
                                        if (arrayList5 != null) {
                                            arrayList5.remove(yh5Var2);
                                            break;
                                        }
                                        break;
                                    default:
                                        Drawable[] drawableArr16 = PhotoViewer.m9;
                                        ArrayList arrayList6 = photoViewer15.l1;
                                        if (arrayList6 != null) {
                                            arrayList6.remove(yh5Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        if (photoViewer14.l1 == null) {
                            photoViewer14.l1 = new ArrayList();
                        }
                        photoViewer14.i0.addView(yh5Var, f2i.e(-1, jq7.d3, 83));
                        photoViewer14.l1.add(yh5Var);
                        yh5Var.y();
                    }
                    photoViewer14.L2();
                    photoViewer14.R2();
                    if (photoViewer14.r) {
                        CheckBox checkBox = photoViewer14.R0;
                        if (!checkBox.y) {
                            checkBox.callOnClick();
                            break;
                        }
                    }
                    Object obj3 = photoViewer14.j7.get(photoViewer14.R4);
                    if (obj3 instanceof pp6) {
                        ((pp6) obj3).s = photoViewer14.m0();
                        break;
                    }
                }
                break;
            case 14:
                final PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.m9;
                boolean V0 = photoViewer15.V0();
                boolean z2 = !V0;
                int i6 = photoViewer15.R4;
                if (i6 >= 0 && i6 < photoViewer15.j7.size()) {
                    Object obj4 = photoViewer15.j7.get(photoViewer15.R4);
                    if (obj4 instanceof vp6) {
                        ((vp6) obj4).O = Boolean.valueOf(z2);
                        SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                        yda.e1 = V0;
                        edit.putBoolean("photoLiveDefault", V0).apply();
                        qf8 qf8Var2 = photoViewer15.d;
                        if (qf8Var2 != null) {
                            qf8Var2.m();
                        }
                    }
                }
                photoViewer15.j1.a(!photoViewer15.V0(), true);
                photoViewer15.g8.animate().alpha(photoViewer15.V0() ? 0.45f : 1.0f).start();
                if (photoViewer15.V0() && (aofVar = photoViewer15.J2) != null) {
                    aofVar.f0();
                }
                photoViewer15.i0.invalidate();
                if (photoViewer15.l1 == null) {
                    photoViewer15.l1 = new ArrayList();
                }
                if (photoViewer15.m1 == null) {
                    photoViewer15.m1 = new ArrayList();
                }
                ArrayList arrayList4 = photoViewer15.l1;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj5 = arrayList4.get(i7);
                    i7++;
                    ((yh5) obj5).f(true);
                }
                final yh5 yh5Var2 = new yh5(photoViewer15.H, 3);
                yh5Var2.v(pm.X2(md6.M0(photoViewer15.V0() ? 2131748472 : 2131748471, null)));
                yh5Var2.setPadding(pm.M(6.0f), 0, pm.M(6.0f), pm.M(6.0f));
                yh5Var2.p(0.0f, 28.0f);
                yh5Var2.u0 = new Runnable() { // from class: oc8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        yh5 yh5Var22 = yh5Var2;
                        PhotoViewer photoViewer152 = photoViewer15;
                        switch (b4) {
                            case 0:
                                Drawable[] drawableArr152 = PhotoViewer.m9;
                                ArrayList arrayList42 = photoViewer152.l1;
                                if (arrayList42 != null) {
                                    arrayList42.remove(yh5Var22);
                                }
                                ArrayList arrayList5 = photoViewer152.m1;
                                if (arrayList5 != null) {
                                    arrayList5.remove(yh5Var22);
                                    break;
                                }
                                break;
                            default:
                                Drawable[] drawableArr16 = PhotoViewer.m9;
                                ArrayList arrayList6 = photoViewer152.l1;
                                if (arrayList6 != null) {
                                    arrayList6.remove(yh5Var22);
                                    break;
                                }
                                break;
                        }
                    }
                };
                photoViewer15.i0.addView(yh5Var2, f2i.e(-1, jq7.d3, 83));
                photoViewer15.l1.add(yh5Var2);
                photoViewer15.m1.add(yh5Var2);
                yh5Var2.y();
                break;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.m9;
                if (photoViewer16.d != null && !photoViewer16.L0()) {
                    photoViewer16.d.n();
                    photoViewer16.A(true, false);
                    break;
                }
                break;
            case 16:
                PhotoViewer photoViewer17 = this.b;
                Drawable[] drawableArr17 = PhotoViewer.m9;
                if (photoViewer17.d != null && !photoViewer17.L0()) {
                    photoViewer17.d.n();
                    photoViewer17.A(true, false);
                    break;
                }
                break;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.m9;
                if (!photoViewer18.J7) {
                    ff8 ff8Var = photoViewer18.v5;
                    if (!ff8Var.U && ff8Var.r0 != 1 && (i2 = photoViewer18.R4) >= 0 && i2 < photoViewer18.j7.size() && !photoViewer18.r5.c0) {
                        pp6 pp6Var = (pp6) photoViewer18.j7.get(photoViewer18.R4);
                        boolean isEmpty = TextUtils.isEmpty(pp6Var.i);
                        boolean z3 = !isEmpty;
                        ff8 ff8Var2 = photoViewer18.v5;
                        byte b4 = ff8Var2.r0;
                        if (b4 != 0) {
                            if (b4 != 2) {
                                photoViewer18.r5.l();
                                photoViewer18.r5.getThanosEffect();
                                e1b e1bVar = photoViewer18.r5;
                                e1bVar.P = false;
                                e1bVar.I = null;
                                ImageReceiver imageReceiver = photoViewer18.E4;
                                if (isEmpty || (bitmap = e1bVar.O) == null) {
                                    bitmap = e1bVar.M;
                                }
                                imageReceiver.d0(bitmap);
                                photoViewer18.v5.setCutOutState(true);
                                photoViewer18.h2(false, true);
                                photoViewer18.e();
                                break;
                            } else {
                                ff8Var2.setCutOutState(true);
                                photoViewer18.h2(false, true);
                                photoViewer18.r5.g();
                                photoViewer18.i0.invalidate();
                                break;
                            }
                        } else {
                            ff8Var2.setCancelState(true);
                            e1b e1bVar2 = photoViewer18.r5;
                            w42 w42Var = new w42(photoViewer18, z3, pp6Var, b2);
                            e1bVar2.getClass();
                            e1bVar2.setOnClickListener(new pr8(e1bVar2, w42Var, (byte) 25));
                            TextView textView2 = e1bVar2.Q;
                            textView2.setText(md6.M0(2131745198, null));
                            textView2.animate().cancel();
                            textView2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(q33.h).start();
                            ValueAnimator valueAnimator = e1bVar2.R;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            e1bVar2.U = e1bVar2.V;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            e1bVar2.R = ofFloat;
                            ofFloat.addUpdateListener(new vx9(e1bVar2, (byte) 26));
                            e1bVar2.R.setRepeatCount(-1);
                            e1bVar2.R.setRepeatMode(1);
                            e1bVar2.R.setDuration(2400L);
                            e1bVar2.R.setInterpolator(new LinearInterpolator());
                            e1bVar2.R.start();
                            photoViewer18.i0.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.m9;
                photoViewer19.x5.m(true, true);
                photoViewer19.y5.m(false, true);
                e1b e1bVar3 = photoViewer19.r5;
                if (e1bVar3 != null) {
                    e1bVar3.setOutlineVisible(false);
                }
                photoViewer19.Q1 = true;
                te8 te8Var = photoViewer19.R1;
                if (te8Var != null) {
                    te8Var.setEraser(true);
                }
                photoViewer19.p2(4);
                break;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.m9;
                photoViewer20.x5.m(false, true);
                photoViewer20.y5.m(true, true);
                e1b e1bVar4 = photoViewer20.r5;
                if (e1bVar4 != null) {
                    e1bVar4.setOutlineVisible(false);
                }
                photoViewer20.Q1 = false;
                te8 te8Var2 = photoViewer20.R1;
                if (te8Var2 != null) {
                    te8Var2.setEraser(false);
                }
                photoViewer20.p2(4);
                break;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.m9;
                te8 te8Var3 = photoViewer21.R1;
                if (te8Var3 != null) {
                    yff yffVar = te8Var3.b;
                    if (yffVar.a()) {
                        yffVar.c();
                        break;
                    }
                }
                photoViewer21.p2(0);
                photoViewer21.r5.l();
                boolean isEmpty2 = TextUtils.isEmpty(((pp6) photoViewer21.j7.get(photoViewer21.R4)).i);
                e1b e1bVar5 = photoViewer21.r5;
                if (e1bVar5 != null && !e1bVar5.K) {
                    e1bVar5.P = false;
                    e1bVar5.I = null;
                }
                ImageReceiver imageReceiver2 = photoViewer21.E4;
                if (isEmpty2 || (bitmap2 = e1bVar5.O) == null) {
                    bitmap2 = e1bVar5.M;
                }
                imageReceiver2.d0(bitmap2);
                e1b e1bVar6 = photoViewer21.r5;
                if (e1bVar6 == null || !e1bVar6.K) {
                    photoViewer21.v5.setCutOutState(true);
                }
                photoViewer21.l2(true, true);
                break;
            case 21:
                PhotoViewer photoViewer22 = this.b;
                Drawable[] drawableArr22 = PhotoViewer.m9;
                if (photoViewer22.r5 != null) {
                    photoViewer22.A5.m(!r1.x0, true);
                    photoViewer22.r5.setOutlineVisible((!photoViewer22.A5.x0 || photoViewer22.x5.x0 || photoViewer22.y5.x0) ? false : true);
                    break;
                }
                break;
            case 22:
                PhotoViewer photoViewer23 = this.b;
                Drawable[] drawableArr23 = PhotoViewer.m9;
                ku1 ku1Var = photoViewer23.n4;
                if (ku1Var != null && (n57Var = ku1Var.M5) != null && n57Var.F5() && !lc2.z(photoViewer23.X, 24, n57.E0(photoViewer23.n4.M5.k))) {
                    if (photoViewer23.o4 == null || (b = photoViewer23.n4.D5) == null) {
                        b = s77.b(photoViewer23.n4.M5.k.suggested_post);
                    }
                    if (!nva.R(photoViewer23.X, b.a)) {
                        ku1 ku1Var2 = photoViewer23.n4;
                        if (ku1Var2 != null) {
                            ku1Var2.Nc(b);
                            break;
                        }
                    }
                }
                if (!photoViewer23.Y1.o()) {
                    ku1 ku1Var3 = photoViewer23.n4;
                    if (ku1Var3 == null || !ku1Var3.f8() || ((f51Var = photoViewer23.n4.c2) != null && f51Var.O2 != null)) {
                        photoViewer23.G1(true, 0, 0, false, false, false);
                        break;
                    } else {
                        photoViewer23.j2();
                        break;
                    }
                } else {
                    xo xoVar = photoViewer23.Y1.w;
                    float f = -photoViewer23.a2;
                    photoViewer23.a2 = f;
                    pm.F3(f, xoVar, null);
                    yx0.H.a();
                    if (!rd7.w1(photoViewer23.X).R3() && rd7.w1(photoViewer23.X).r4.z1.f() > photoViewer23.Y1.getCodePointCount()) {
                        photoViewer23.d2(photoViewer23.i0);
                        break;
                    }
                }
                break;
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.m9;
                photoViewer24.a.a(false, true);
                break;
            case 24:
                PhotoViewer photoViewer25 = this.b;
                Drawable[] drawableArr25 = PhotoViewer.m9;
                if (photoViewer25.H != null && (qf8Var = photoViewer25.d) != null) {
                    qf8Var.W();
                    photoViewer25.A(true, false);
                    break;
                }
                break;
            case 25:
                PhotoViewer photoViewer26 = this.b;
                Drawable[] drawableArr26 = PhotoViewer.m9;
                photoViewer26.m();
                if (!photoViewer26.L0()) {
                    if (photoViewer26.v1) {
                        if (photoViewer26.y8) {
                            TextureView textureView = photoViewer26.F2;
                            if (textureView instanceof xlf) {
                                xlf xlfVar = (xlf) textureView;
                                if (xlfVar.getVideoWidth() <= 0 || xlfVar.getVideoHeight() <= 0) {
                                }
                            }
                        }
                    }
                    photoViewer26.p2(1);
                    break;
                }
                break;
            case 26:
                PhotoViewer photoViewer27 = this.b;
                Drawable[] drawableArr27 = PhotoViewer.m9;
                photoViewer27.L(-90.0f, false, null);
                break;
            case 27:
                PhotoViewer photoViewer28 = this.b;
                Drawable[] drawableArr28 = PhotoViewer.m9;
                photoViewer28.J();
                break;
            case 28:
                PhotoViewer photoViewer29 = this.b;
                Drawable[] drawableArr29 = PhotoViewer.m9;
                photoViewer29.m();
                if (!photoViewer29.L0()) {
                    if (photoViewer29.v1) {
                        if (photoViewer29.y8) {
                            TextureView textureView2 = photoViewer29.F2;
                            if (textureView2 instanceof xlf) {
                                xlf xlfVar2 = (xlf) textureView2;
                                if (xlfVar2.getVideoWidth() <= 0 || xlfVar2.getVideoHeight() <= 0) {
                                }
                            }
                        }
                    }
                    photoViewer29.p2(3);
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer30 = this.b;
                Drawable[] drawableArr30 = PhotoViewer.m9;
                if (view.getAlpha() >= 0.9f) {
                    photoViewer30.m();
                    if (!photoViewer30.L0()) {
                        if (photoViewer30.v1) {
                            if (photoViewer30.y8) {
                                TextureView textureView3 = photoViewer30.F2;
                                if (textureView3 instanceof xlf) {
                                    xlf xlfVar3 = (xlf) textureView3;
                                    if (xlfVar3.getVideoWidth() <= 0 || xlfVar3.getVideoHeight() <= 0) {
                                    }
                                }
                            }
                        }
                        photoViewer30.p2(2);
                        break;
                    }
                }
                break;
        }
    }
}
