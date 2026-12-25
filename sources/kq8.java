// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ kq8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0212, code lost:
    
        if (r5.startsWith("https://" + cq7.w1(r0.X).S2) == false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x043d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        ct8 ct8Var;
        float f;
        int i;
        TLRPC.Message message;
        x0d x0dVar;
        byte b = this.a;
        byte b2 = 24;
        float f2 = 0.0f;
        byte b3 = 2;
        final byte b4 = 0;
        final PhotoViewer photoViewer = this.b;
        int i2 = 1;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                float f3 = -photoViewer.G1.b.getStateOrientation();
                if (Math.abs(f3) > 180.0f) {
                    f3 = f3 < 0.0f ? f3 + 360.0f : -(360.0f - f3);
                }
                photoViewer.L(f3, photoViewer.G1.b.getStateMirror(), new vp8(photoViewer, (byte) 27));
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (!photoViewer.i2 && !photoViewer.L0()) {
                    photoViewer.W1();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                if (!photoViewer.L0() && (ct8Var = photoViewer.d) != null && ct8Var.d() != null && !photoViewer.d.d().isEmpty()) {
                    photoViewer.B2(!photoViewer.O, true);
                    break;
                }
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.i9;
                photoViewer.Z0(true);
                photoViewer.x(0, true);
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.i9;
                qh7 qh7Var = photoViewer.V4;
                if (qh7Var == null || !qh7Var.C4()) {
                    if (photoViewer.J.y0.a()) {
                        photoViewer.s0.U(null, null);
                        break;
                    }
                } else {
                    qh7 qh7Var2 = photoViewer.V4;
                    if (qh7Var2 != null && qh7Var2.C4() && photoViewer.s0.getAlpha() > 0.5f) {
                        final int i3 = photoViewer.V4.K1;
                        final ab3 ab3Var = new ab3();
                        d76 J = d76.J(photoViewer.i0, ab3Var, photoViewer.s0, true);
                        J.d0(0.0f, -cn.M(46.0f));
                        J.Y(5);
                        qh7 qh7Var3 = photoViewer.V4;
                        if (qh7Var3.W0 == null && qh7Var3.X0 == null) {
                            String str = qh7Var3.T0;
                            if (str != null) {
                                break;
                            }
                            if (!yuc.h(i3).p() && !cq7.w1(photoViewer.X).S3() && !photoViewer.V4.b1) {
                                J.b(R.drawable.msg_block2, uo6.M0(2131748965, null), new Runnable() { // from class: aq8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        ab3 ab3Var2 = ab3Var;
                                        int i4 = i3;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b5) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.i9;
                                                if (!yuc.h(i4).p()) {
                                                    new a19(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new b61(photoViewer2.i0, ab3Var2).c(uo6.M0(2131754481, null)).j();
                                                    cq7.w1(i4).o0(true);
                                                    e eVar = photoViewer2.o4;
                                                    if (eVar instanceof wx1) {
                                                        wx1 wx1Var = (wx1) eVar;
                                                        wx1Var.ib(photoViewer2.V4);
                                                        wx1Var.kb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.i9;
                                                if (!yuc.h(i4).p()) {
                                                    new a19(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new b61(photoViewer2.i0, ab3Var2).c(uo6.M0(2131754481, null)).j();
                                                    cq7.w1(i4).o0(true);
                                                    e eVar2 = photoViewer2.o4;
                                                    if (eVar2 instanceof wx1) {
                                                        wx1 wx1Var2 = (wx1) eVar2;
                                                        wx1Var2.ib(photoViewer2.V4);
                                                        wx1Var2.kb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.V4.b1) {
                                J.b(R.drawable.msg_info, uo6.M0(2131754939, null), new vk8(photoViewer, ab3Var, (byte) 4), false);
                                if ((photoViewer.o4 instanceof wx1) && !cq7.w1(i3).S3()) {
                                    J.k();
                                    final byte b5 = 1;
                                    J.b(R.drawable.msg_cancel, uo6.M0(2131745884, null), new Runnable() { // from class: aq8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b52 = b5;
                                            ab3 ab3Var2 = ab3Var;
                                            int i4 = i3;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b52) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.i9;
                                                    if (!yuc.h(i4).p()) {
                                                        new a19(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new b61(photoViewer2.i0, ab3Var2).c(uo6.M0(2131754481, null)).j();
                                                        cq7.w1(i4).o0(true);
                                                        e eVar = photoViewer2.o4;
                                                        if (eVar instanceof wx1) {
                                                            wx1 wx1Var = (wx1) eVar;
                                                            wx1Var.ib(photoViewer2.V4);
                                                            wx1Var.kb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.i9;
                                                    if (!yuc.h(i4).p()) {
                                                        new a19(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new b61(photoViewer2.i0, ab3Var2).c(uo6.M0(2131754481, null)).j();
                                                        cq7.w1(i4).o0(true);
                                                        e eVar2 = photoViewer2.o4;
                                                        if (eVar2 instanceof wx1) {
                                                            wx1 wx1Var2 = (wx1) eVar2;
                                                            wx1Var2.ib(photoViewer2.V4);
                                                            wx1Var2.kb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            if (J.A() <= 0) {
                                J.c0();
                                break;
                            }
                        }
                        d76 M = J.M();
                        c8 c8Var = new c8(0, ab3Var, photoViewer.I, true, false);
                        c8Var.setItemHeight(44);
                        c8Var.k(uo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                        c8Var.getTextView().setPadding(uo6.a0 ? 0 : cn.M(40.0f), 0, uo6.a0 ? cn.M(40.0f) : 0, 0);
                        c8Var.setOnClickListener(new hq1(J, b3));
                        M.r(c8Var, eff.o(-1, -2));
                        M.r(new l8(photoViewer.I, ab3Var), eff.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str2 = photoViewer.V4.T0;
                        if (str2 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(cn.L0(str2, false), cq7.w1(photoViewer.X).S2)) {
                                TextView textView = new TextView(photoViewer.I);
                                f8c.X(textView, d7c.Rc, ab3Var);
                                textView.setTextSize(1, 14.0f);
                                textView.setPadding(cn.M(18.0f), cn.M(10.0f), cn.M(18.0f), cn.M(10.0f));
                                textView.setMaxWidth(cn.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.V4.T0);
                                textView.setText(k31.x(parse, null, null, k31.a(parse.getHost()), null));
                                int i4 = d7c.C5;
                                k3a W = d7c.W(photoViewer.z0(i4), 0, photoViewer.V4.X0 == null ? 6 : 0);
                                b8c M2 = f8c.M(i4);
                                textView.setBackground(W);
                                f8c.j(textView, W, null, M2, ab3Var);
                                textView.setOnClickListener(new o46(photoViewer, J, b2));
                                textView.setOnLongClickListener(new u0(photoViewer, ab3Var, (byte) 7));
                                arrayList.add(textView);
                            }
                        } else {
                            f = 300.0f;
                        }
                        if (photoViewer.V4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.I);
                            f8c.X(textView2, d7c.y8, ab3Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(cn.M(18.0f), cn.M(10.0f), cn.M(18.0f), cn.M(10.0f));
                            textView2.setMaxWidth(cn.M(f));
                            textView2.setText(photoViewer.V4.W0);
                            int i5 = d7c.C5;
                            k3a W2 = d7c.W(photoViewer.z0(i5), 0, photoViewer.V4.X0 == null ? 6 : 0);
                            b8c M3 = f8c.M(i5);
                            textView2.setBackground(W2);
                            f8c.j(textView2, W2, null, M3, ab3Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: zp8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b4;
                                    ab3 ab3Var2 = ab3Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (cn.g(photoViewer2.V4.W0)) {
                                                new b61(n41.a(photoViewer2.I), ab3Var2).i(uo6.M0(2131743643, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (cn.g(photoViewer2.V4.X0)) {
                                                new b61(n41.a(photoViewer2.I), ab3Var2).i(uo6.M0(2131743643, null)).j();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            arrayList.add(textView2);
                        }
                        if (photoViewer.V4.X0 != null) {
                            TextView textView3 = new TextView(photoViewer.I);
                            f8c.X(textView3, d7c.y8, ab3Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(cn.M(18.0f), cn.M(10.0f), cn.M(18.0f), cn.M(10.0f));
                            textView3.setMaxWidth(cn.M(f));
                            textView3.setText(photoViewer.V4.X0);
                            int i6 = d7c.C5;
                            k3a W3 = d7c.W(photoViewer.z0(i6), 0, 6);
                            b8c M4 = f8c.M(i6);
                            textView3.setBackground(W3);
                            f8c.j(textView3, W3, null, M4, ab3Var);
                            final byte b6 = 1;
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: zp8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b62 = b6;
                                    ab3 ab3Var2 = ab3Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b62) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (cn.g(photoViewer2.V4.W0)) {
                                                new b61(n41.a(photoViewer2.I), ab3Var2).i(uo6.M0(2131743643, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (cn.g(photoViewer2.V4.X0)) {
                                                new b61(n41.a(photoViewer2.I), ab3Var2).i(uo6.M0(2131743643, null)).j();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            arrayList.add(textView3);
                        }
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            View view2 = (View) arrayList.get(i7);
                            if (i7 > 0) {
                                FrameLayout frameLayout = new FrameLayout(photoViewer.I);
                                f8c.h(d7c.X6, ab3Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = eff.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, eff.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, uo6.M0(2131744701, null), new u30(J, M, (byte) 8), false);
                        if (!yuc.h(i3).p()) {
                            J.b(R.drawable.msg_block2, uo6.M0(2131748965, null), new Runnable() { // from class: aq8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b4;
                                    ab3 ab3Var2 = ab3Var;
                                    int i42 = i3;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b52) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (!yuc.h(i42).p()) {
                                                new a19(photoViewer2.o4, 3, true).show();
                                                break;
                                            } else {
                                                new b61(photoViewer2.i0, ab3Var2).c(uo6.M0(2131754481, null)).j();
                                                cq7.w1(i42).o0(true);
                                                e eVar = photoViewer2.o4;
                                                if (eVar instanceof wx1) {
                                                    wx1 wx1Var = (wx1) eVar;
                                                    wx1Var.ib(photoViewer2.V4);
                                                    wx1Var.kb(photoViewer2.V4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (!yuc.h(i42).p()) {
                                                new a19(photoViewer2.o4, 3, true).show();
                                                break;
                                            } else {
                                                new b61(photoViewer2.i0, ab3Var2).c(uo6.M0(2131754481, null)).j();
                                                cq7.w1(i42).o0(true);
                                                e eVar2 = photoViewer2.o4;
                                                if (eVar2 instanceof wx1) {
                                                    wx1 wx1Var2 = (wx1) eVar2;
                                                    wx1Var2.ib(photoViewer2.V4);
                                                    wx1Var2.kb(photoViewer2.V4);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, false);
                        }
                        if (photoViewer.V4.b1) {
                        }
                        if (J.A() <= 0) {
                        }
                    }
                }
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.i9;
                qh7 qh7Var4 = photoViewer.V4;
                if (qh7Var4 != null && qh7Var4.N2(true)) {
                    rl2 rl2Var = photoViewer.N0;
                    qh7 qh7Var5 = photoViewer.V4;
                    LinearLayout linearLayout = rl2Var.b;
                    if (qh7Var5 != null && (message = qh7Var5.k) != null && message.media != null && qh7Var5.N2(true)) {
                        int i8 = qh7Var5.K1;
                        TLRPC.MessageMedia messageMedia = qh7Var5.k.media;
                        ArrayList X = a1d.X(i8, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i9 = 0;
                        while (i9 < X.size()) {
                            x0d x0dVar2 = (x0d) X.get(i9);
                            z0d a = x0dVar2.a();
                            Object[] objArr = new Object[i2];
                            objArr[0] = Integer.valueOf(x0dVar2.b());
                            String concat = uo6.a0(null, null, 2131746015, objArr).concat(x0dVar2.a ? " (" + uo6.M0(2131746014, null) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                x0dVar = x0dVar2;
                                spannableStringBuilder.append(cn.j0(a.g.size, false, false));
                                spannableStringBuilder.append(uo6.M0(2131746018, null));
                            } else {
                                x0dVar = x0dVar2;
                                SpannableString spannableString = new SpannableString("s ");
                                nr2 nr2Var = new nr2(R.drawable.msg_mini_arrow_mediabold, 0);
                                nr2Var.w = 90.0f;
                                float M5 = cn.M(1.0f);
                                nr2Var.r = f2;
                                nr2Var.s = M5;
                                nr2Var.K = 0.85f;
                                spannableString.setSpan(nr2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(cn.j0(a.g.size, false, false));
                            }
                            c8 c = t7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new b0(rl2Var, qh7Var5, x0dVar, b2));
                            c.setSelectorColor(268435455);
                            i9++;
                            f2 = 0.0f;
                            i2 = 1;
                        }
                        photoViewer.x0.b();
                        break;
                    }
                }
                p40 p40Var = photoViewer.J;
                if (p40Var != null && p40Var.getActionBarMenuOnItemClick() != null) {
                    photoViewer.J.getActionBarMenuOnItemClick().b(2);
                    photoViewer.s0.U(null, null);
                    break;
                }
                break;
            case 6:
                Drawable[] drawableArr7 = PhotoViewer.i9;
                Activity activity = photoViewer.H;
                if (activity != null) {
                    photoViewer.c4 = false;
                    photoViewer.b4 = (byte) 2;
                    if (photoViewer.a4 == -10) {
                        photoViewer.a4 = activity.getRequestedOrientation();
                    }
                    photoViewer.H.setRequestedOrientation(1);
                    break;
                }
                break;
            case 7:
                Drawable[] drawableArr8 = PhotoViewer.i9;
                photoViewer.s0.p();
                photoViewer.C(false, false);
                Activity activity2 = photoViewer.H;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).v0(new h7b(), false, true);
                    break;
                }
                break;
            default:
                Drawable[] drawableArr9 = PhotoViewer.i9;
                Activity activity3 = photoViewer.H;
                if (activity3 != null) {
                    photoViewer.c4 = false;
                    photoViewer.b4 = (byte) 1;
                    if (photoViewer.a4 == -10) {
                        photoViewer.a4 = activity3.getRequestedOrientation();
                    }
                    int rotation = ((WindowManager) photoViewer.H.getSystemService("window")).getDefaultDisplay().getRotation();
                    Activity activity4 = photoViewer.H;
                    if (rotation == 3) {
                        activity4.setRequestedOrientation(8);
                    } else {
                        activity4.setRequestedOrientation(0);
                    }
                    photoViewer.u2(false, false);
                    break;
                }
                break;
        }
    }
}
