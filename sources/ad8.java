// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ad8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ ad8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x01df, code lost:
    
        if (r3.startsWith("https://" + rd7.w1(r0.X).S2) == false) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x044f  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        qf8 qf8Var;
        float f;
        float f2;
        int i;
        a9c a9cVar;
        byte b = this.a;
        String str = null;
        byte b2 = 2;
        float f3 = 0.0f;
        final byte b3 = 0;
        final PhotoViewer photoViewer = this.b;
        final byte b4 = 1;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.m9;
                if (photoViewer.r6 == null) {
                    bd8 bd8Var = new bd8(photoViewer, b4);
                    if (photoViewer.M2) {
                        bd8Var.run();
                        break;
                    } else {
                        float stateOrientation = photoViewer.U2 - photoViewer.G1.b.getStateOrientation();
                        if (Math.abs(stateOrientation) > 180.0f) {
                            stateOrientation = stateOrientation < 0.0f ? stateOrientation + 360.0f : -(360.0f - stateOrientation);
                        }
                        photoViewer.L(stateOrientation, photoViewer.G1.b.getStateMirror(), bd8Var);
                        break;
                    }
                }
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                if (photoViewer.w4 == 1) {
                    h33 h33Var = photoViewer.G1.b;
                    t23 t23Var = h33Var.K;
                    if (t23Var.a.isInProgress() || t23Var.h || h33Var.a.i0) {
                    }
                }
                photoViewer.e();
                photoViewer.p2(0);
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.m9;
                float f4 = -photoViewer.G1.b.getStateOrientation();
                if (Math.abs(f4) > 180.0f) {
                    f4 = f4 < 0.0f ? f4 + 360.0f : -(360.0f - f4);
                }
                photoViewer.L(f4, photoViewer.G1.b.getStateMirror(), new lc8(photoViewer, b4));
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.m9;
                if (!photoViewer.i2 && !photoViewer.L0()) {
                    photoViewer.W1();
                    break;
                }
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.m9;
                if (!photoViewer.L0() && (qf8Var = photoViewer.d) != null && qf8Var.d() != null && !photoViewer.d.d().isEmpty()) {
                    photoViewer.B2(!photoViewer.O, true);
                    break;
                }
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.m9;
                photoViewer.Z0(true);
                photoViewer.v(0, true);
                break;
            case 6:
                Drawable[] drawableArr7 = PhotoViewer.m9;
                n57 n57Var = photoViewer.V4;
                if (n57Var == null || !n57Var.E4()) {
                    if (photoViewer.J.y0.a()) {
                        photoViewer.J2();
                        photoViewer.s0.V(null, null);
                        break;
                    }
                } else {
                    n57 n57Var2 = photoViewer.V4;
                    if (n57Var2 != null && n57Var2.E4() && photoViewer.s0.getAlpha() > 0.5f) {
                        final int i2 = photoViewer.V4.K1;
                        final e53 e53Var = new e53();
                        uv5 J = uv5.J(photoViewer.i0, e53Var, photoViewer.s0, true);
                        J.d0(0.0f, -pm.M(46.0f));
                        J.Y(5);
                        n57 n57Var3 = photoViewer.V4;
                        if (n57Var3.W0 == null && n57Var3.X0 == null) {
                            String str2 = n57Var3.T0;
                            if (str2 != null) {
                                break;
                            }
                            if (!yhf.h(i2).p() && !rd7.w1(photoViewer.X).R3() && !photoViewer.V4.b1) {
                                J.b(R.drawable.msg_block2, md6.M0(2131748965, null), new Runnable() { // from class: qc8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        e53 e53Var2 = e53Var;
                                        int i3 = i2;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b5) {
                                            case 0:
                                                Drawable[] drawableArr8 = PhotoViewer.m9;
                                                if (!yhf.h(i3).p()) {
                                                    new gn8(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new d41(photoViewer2.i0, e53Var2).c(md6.M0(2131754481, null)).j();
                                                    rd7.w1(i3).o0(true);
                                                    e eVar = photoViewer2.o4;
                                                    if (eVar instanceof ku1) {
                                                        ku1 ku1Var = (ku1) eVar;
                                                        ku1Var.lb(photoViewer2.V4);
                                                        ku1Var.nb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr9 = PhotoViewer.m9;
                                                if (!yhf.h(i3).p()) {
                                                    new gn8(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new d41(photoViewer2.i0, e53Var2).c(md6.M0(2131754481, null)).j();
                                                    rd7.w1(i3).o0(true);
                                                    e eVar2 = photoViewer2.o4;
                                                    if (eVar2 instanceof ku1) {
                                                        ku1 ku1Var2 = (ku1) eVar2;
                                                        ku1Var2.lb(photoViewer2.V4);
                                                        ku1Var2.nb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.V4.b1) {
                                J.b(R.drawable.msg_info, md6.M0(2131754939, null), new j58(photoViewer, e53Var, (byte) 9), false);
                                if ((photoViewer.o4 instanceof ku1) && !rd7.w1(i2).R3()) {
                                    J.k();
                                    J.b(R.drawable.msg_cancel, md6.M0(2131745851, null), new Runnable() { // from class: qc8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b5 = b4;
                                            e53 e53Var2 = e53Var;
                                            int i3 = i2;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b5) {
                                                case 0:
                                                    Drawable[] drawableArr8 = PhotoViewer.m9;
                                                    if (!yhf.h(i3).p()) {
                                                        new gn8(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new d41(photoViewer2.i0, e53Var2).c(md6.M0(2131754481, null)).j();
                                                        rd7.w1(i3).o0(true);
                                                        e eVar = photoViewer2.o4;
                                                        if (eVar instanceof ku1) {
                                                            ku1 ku1Var = (ku1) eVar;
                                                            ku1Var.lb(photoViewer2.V4);
                                                            ku1Var.nb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr9 = PhotoViewer.m9;
                                                    if (!yhf.h(i3).p()) {
                                                        new gn8(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new d41(photoViewer2.i0, e53Var2).c(md6.M0(2131754481, null)).j();
                                                        rd7.w1(i3).o0(true);
                                                        e eVar2 = photoViewer2.o4;
                                                        if (eVar2 instanceof ku1) {
                                                            ku1 ku1Var2 = (ku1) eVar2;
                                                            ku1Var2.lb(photoViewer2.V4);
                                                            ku1Var2.nb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            if (J.A() > 0) {
                                J.c0();
                                break;
                            }
                        }
                        uv5 M = J.M();
                        c8 c8Var = new c8(0, e53Var, photoViewer.I, true, false);
                        c8Var.setItemHeight(44);
                        c8Var.k(md6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                        c8Var.getTextView().setPadding(md6.a0 ? 0 : pm.M(40.0f), 0, md6.a0 ? pm.M(40.0f) : 0, 0);
                        c8Var.setOnClickListener(new xn1(J, b2));
                        M.r(c8Var, f2i.o(-1, -2));
                        M.r(new l8(photoViewer.I, e53Var), f2i.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str3 = photoViewer.V4.T0;
                        if (str3 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(pm.L0(str3, false), rd7.w1(photoViewer.X).S2)) {
                                TextView textView = new TextView(photoViewer.I);
                                fwe.X(textView, eve.Rc, e53Var);
                                textView.setTextSize(1, 14.0f);
                                f2 = 10.0f;
                                textView.setPadding(pm.M(18.0f), pm.M(10.0f), pm.M(18.0f), pm.M(10.0f));
                                textView.setMaxWidth(pm.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.V4.T0);
                                textView.setText(i4h.x(parse, null, null, i4h.a(parse.getHost()), null));
                                int i3 = eve.C5;
                                km9 W = eve.W(photoViewer.z0(i3), 0, photoViewer.V4.X0 == null ? 6 : 0);
                                bwe M2 = fwe.M(i3);
                                textView.setBackground(W);
                                fwe.j(textView, W, null, M2, e53Var);
                                textView.setOnClickListener(new iv5(photoViewer, J));
                                textView.setOnLongClickListener(new u0(photoViewer, e53Var, (byte) 7));
                                arrayList.add(textView);
                                if (photoViewer.V4.W0 != null) {
                                    TextView textView2 = new TextView(photoViewer.I);
                                    fwe.X(textView2, eve.y8, e53Var);
                                    textView2.setTextSize(1, 14.0f);
                                    textView2.setPadding(pm.M(18.0f), pm.M(f2), pm.M(18.0f), pm.M(f2));
                                    textView2.setMaxWidth(pm.M(f));
                                    textView2.setText(photoViewer.V4.W0);
                                    int i4 = eve.C5;
                                    km9 W2 = eve.W(photoViewer.z0(i4), 0, photoViewer.V4.X0 == null ? 6 : 0);
                                    bwe M3 = fwe.M(i4);
                                    textView2.setBackground(W2);
                                    fwe.j(textView2, W2, null, M3, e53Var);
                                    textView2.setOnClickListener(new View.OnClickListener() { // from class: pc8
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            byte b5 = b3;
                                            e53 e53Var2 = e53Var;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b5) {
                                                case 0:
                                                    Drawable[] drawableArr8 = PhotoViewer.m9;
                                                    if (pm.g(photoViewer2.V4.W0)) {
                                                        new d41(r21.a(photoViewer2.I), e53Var2).i(md6.M0(2131743545, null)).j();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr9 = PhotoViewer.m9;
                                                    if (pm.g(photoViewer2.V4.X0)) {
                                                        new d41(r21.a(photoViewer2.I), e53Var2).i(md6.M0(2131743545, null)).j();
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
                                    fwe.X(textView3, eve.y8, e53Var);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setPadding(pm.M(18.0f), pm.M(f2), pm.M(18.0f), pm.M(f2));
                                    textView3.setMaxWidth(pm.M(f));
                                    textView3.setText(photoViewer.V4.X0);
                                    int i5 = eve.C5;
                                    km9 W3 = eve.W(photoViewer.z0(i5), 0, 6);
                                    bwe M4 = fwe.M(i5);
                                    textView3.setBackground(W3);
                                    fwe.j(textView3, W3, null, M4, e53Var);
                                    textView3.setOnClickListener(new View.OnClickListener() { // from class: pc8
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            byte b5 = b4;
                                            e53 e53Var2 = e53Var;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b5) {
                                                case 0:
                                                    Drawable[] drawableArr8 = PhotoViewer.m9;
                                                    if (pm.g(photoViewer2.V4.W0)) {
                                                        new d41(r21.a(photoViewer2.I), e53Var2).i(md6.M0(2131743545, null)).j();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr9 = PhotoViewer.m9;
                                                    if (pm.g(photoViewer2.V4.X0)) {
                                                        new d41(r21.a(photoViewer2.I), e53Var2).i(md6.M0(2131743545, null)).j();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    arrayList.add(textView3);
                                }
                                for (i = 0; i < arrayList.size(); i++) {
                                    View view2 = (View) arrayList.get(i);
                                    if (i > 0) {
                                        FrameLayout frameLayout = new FrameLayout(photoViewer.I);
                                        fwe.h(eve.X6, e53Var, frameLayout);
                                        LinearLayout.LayoutParams o = f2i.o(-1, 1);
                                        o.height = 1;
                                        M.r(frameLayout, o);
                                    }
                                    M.r(view2, f2i.o(-1, -2));
                                }
                                J.b(R.drawable.msg_channel, md6.M0(2131744665, null), new x20(J, M, (byte) 8), false);
                                if (!yhf.h(i2).p()) {
                                    J.b(R.drawable.msg_block2, md6.M0(2131748965, null), new Runnable() { // from class: qc8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b5 = b3;
                                            e53 e53Var2 = e53Var;
                                            int i32 = i2;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b5) {
                                                case 0:
                                                    Drawable[] drawableArr8 = PhotoViewer.m9;
                                                    if (!yhf.h(i32).p()) {
                                                        new gn8(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new d41(photoViewer2.i0, e53Var2).c(md6.M0(2131754481, null)).j();
                                                        rd7.w1(i32).o0(true);
                                                        e eVar = photoViewer2.o4;
                                                        if (eVar instanceof ku1) {
                                                            ku1 ku1Var = (ku1) eVar;
                                                            ku1Var.lb(photoViewer2.V4);
                                                            ku1Var.nb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr9 = PhotoViewer.m9;
                                                    if (!yhf.h(i32).p()) {
                                                        new gn8(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new d41(photoViewer2.i0, e53Var2).c(md6.M0(2131754481, null)).j();
                                                        rd7.w1(i32).o0(true);
                                                        e eVar2 = photoViewer2.o4;
                                                        if (eVar2 instanceof ku1) {
                                                            ku1 ku1Var2 = (ku1) eVar2;
                                                            ku1Var2.lb(photoViewer2.V4);
                                                            ku1Var2.nb(photoViewer2.V4);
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
                                if (J.A() > 0) {
                                }
                            }
                        } else {
                            f = 300.0f;
                        }
                        f2 = 10.0f;
                        if (photoViewer.V4.W0 != null) {
                        }
                        if (photoViewer.V4.X0 != null) {
                        }
                        while (i < arrayList.size()) {
                        }
                        J.b(R.drawable.msg_channel, md6.M0(2131744665, null), new x20(J, M, (byte) 8), false);
                        if (!yhf.h(i2).p()) {
                        }
                        if (photoViewer.V4.b1) {
                        }
                        if (J.A() > 0) {
                        }
                    }
                }
                break;
            case 7:
                Drawable[] drawableArr8 = PhotoViewer.m9;
                n57 n57Var4 = photoViewer.V4;
                if (n57Var4 != null && n57Var4.P2(true)) {
                    qg2 qg2Var = photoViewer.N0;
                    n57 n57Var5 = photoViewer.V4;
                    LinearLayout linearLayout = (LinearLayout) qg2Var.c;
                    if (n57Var5 != null && (a9cVar = n57Var5.k) != null && a9cVar.media != null && n57Var5.P2(true)) {
                        int i6 = n57Var5.K1;
                        fec fecVar = n57Var5.k.media;
                        ArrayList X = aof.X(i6, fecVar.document, fecVar.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i7 = 0;
                        while (i7 < X.size()) {
                            xnf xnfVar = (xnf) X.get(i7);
                            znf a = xnfVar.a();
                            String concat = md6.a0(str, str, 2131745982, Integer.valueOf(xnfVar.b())).concat(xnfVar.a ? " (" + md6.M0(2131745981, str) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                spannableStringBuilder.append(pm.j0(a.g.size, false, false));
                                spannableStringBuilder.append(md6.M0(2131745985, str));
                            } else {
                                SpannableString spannableString = new SpannableString("s ");
                                jm2 jm2Var = new jm2(R.drawable.msg_mini_arrow_mediabold, 0);
                                jm2Var.w = 90.0f;
                                float M5 = pm.M(1.0f);
                                jm2Var.r = f3;
                                jm2Var.s = M5;
                                jm2Var.K = 0.85f;
                                spannableString.setSpan(jm2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(pm.j0(a.g.size, false, false));
                            }
                            c8 c = t7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new b0(qg2Var, n57Var5, xnfVar, (byte) 24));
                            c.setSelectorColor(268435455);
                            i7++;
                            str = null;
                            f3 = 0.0f;
                        }
                        photoViewer.x0.b();
                        break;
                    }
                }
                s30 s30Var = photoViewer.J;
                if (s30Var != null && s30Var.getActionBarMenuOnItemClick() != null) {
                    photoViewer.J.getActionBarMenuOnItemClick().b(2);
                    photoViewer.s0.V(null, null);
                    break;
                }
                break;
            case 8:
                Drawable[] drawableArr9 = PhotoViewer.m9;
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
            default:
                Drawable[] drawableArr10 = PhotoViewer.m9;
                photoViewer.s0.p();
                photoViewer.A(false, false);
                Activity activity2 = photoViewer.H;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).v0(new ena(), false, true);
                    break;
                }
                break;
        }
    }
}
