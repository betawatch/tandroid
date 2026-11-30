package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class ChatAttachAlertPhotoLayout extends k12 implements hq7 {
    public static boolean x1;
    public boolean A0;
    public float B0;
    public float C0;
    public boolean D0;
    public final Drawable E;
    public boolean E0;
    public final n52 F;
    public final Rect F0;
    public final ar0 G;
    public float G0;
    public final b62 H;
    public boolean H0;
    public final n34 I;
    public boolean I0;
    public final yb9 J;
    public boolean J0;
    public int K;
    public boolean K0;
    public boolean L;
    public int L0;
    public byte M;
    public int M0;
    public int N;
    public byte N0;
    public boolean O;
    public boolean O0;
    public AnimatorSet P;
    public boolean P0;
    public x52 Q;
    public boolean Q0;
    public final y52 R;
    public boolean R0;
    public final v52 S;
    public boolean S0;
    public final ImageView[] T;
    public int T0;
    public boolean U;
    public lu4 U0;
    public final float[] V;
    public lu4 V0;
    public final int[] W;
    public ArrayList W0;
    public nv4 X0;
    public nv4 Y0;
    public final e52 Z0;
    public float a0;
    public final z52 a1;
    public float b0;
    public float b1;
    public boolean c0;
    public boolean c1;
    public boolean d0;
    public final a8 d1;
    public boolean e0;
    public final a8 e1;
    public float f0;
    public final a8 f1;
    public final int[] g0;
    public final a8 g1;
    public int h0;
    public final a8 h1;
    public k52 i0;
    public final a87 i1;
    public final DecelerateInterpolator j0;
    public final boolean j1;
    public final zc k0;
    public final pn k1;
    public final ShutterButton l0;
    public boolean l1;
    public final g8d m0;
    public final q52 m1;
    public final boolean n;
    public AnimatorSet n0;
    public final bh n1;
    public Runnable o0;
    public uq6 o1;
    public Boolean p0;
    public boolean p1;
    public final TextView q0;
    public float q1;
    public final n52 r;
    public final TextView r0;
    public float r1;
    public final zr s;
    public final ImageView s0;
    public float s1;
    public boolean t0;
    public float t1;
    public boolean u0;
    public float u1;
    public boolean v0;
    public ViewPropertyAnimator v1;
    public final b62 w;
    public boolean w0;
    public int w1;
    public final s52 x;
    public boolean x0;
    public final TextView y;
    public boolean y0;
    public boolean z0;
    public static final ArrayList y1 = new ArrayList();
    public static final HashMap z1 = new HashMap();
    public static final ArrayList A1 = new ArrayList();
    public static int B1 = -1;
    public static final zh4 C1 = new zh4((byte) 4);

    /* JADX WARN: Multi-variable type inference failed */
    public ChatAttachAlertPhotoLayout(s12 s12Var, Context context, boolean z, boolean z2, trb trbVar) {
        super(s12Var, trbVar, context);
        final byte b = 2;
        this.T = new ImageView[2];
        this.V = new float[2];
        this.W = new int[2];
        byte b2 = 5;
        this.g0 = new int[5];
        this.j0 = new DecelerateInterpolator(1.5f);
        this.p0 = null;
        this.F0 = new Rect();
        int M = hl.M(80.0f);
        this.L0 = M;
        this.M0 = M;
        byte b3 = 3;
        this.N0 = (byte) 3;
        this.Z0 = new e52(this, b2);
        z52 z52Var = new z52(this);
        this.a1 = z52Var;
        final byte b4 = 1;
        this.c1 = true;
        this.k1 = new pn((int[]) null);
        this.m1 = new q52(this);
        this.j1 = z;
        this.n = z2;
        ArrayList arrayList = rv4.a().c;
        if (!arrayList.contains(z52Var)) {
            arrayList.add(z52Var);
        }
        lq7.e().b(this, lq7.o4);
        ex0 ex0Var = s12Var.c;
        s12 s12Var2 = this.b;
        byte b5 = 0;
        this.l1 = s12Var2.N2 != 0;
        s52 s52Var = new s52(this, context, s12Var2.U2.t(), trbVar, (byte) 0);
        this.x = s52Var;
        s52Var.setSubMenuOpenSide(1);
        FrameLayout.LayoutParams d = rwe.d(-2, -1.0f, 51, 60.0f, 0.0f, 40.0f, 0.0f);
        d.topMargin = hl.m;
        this.b.U2.addView(s52Var, 0, d);
        s52Var.setOnClickListener(new View.OnClickListener(this) { // from class: z42
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x52 x52Var;
                x52 x52Var2;
                byte b6 = b4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b7 = 0;
                switch (b6) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.x1;
                        if (!chatAttachAlertPhotoLayout.U && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.isInited() && chatAttachAlertPhotoLayout.c0) {
                            String currentFlashMode = chatAttachAlertPhotoLayout.Q.getCameraSession().getCurrentFlashMode();
                            String nextFlashMode = chatAttachAlertPhotoLayout.Q.getCameraSession().getNextFlashMode();
                            if (!currentFlashMode.equals(nextFlashMode)) {
                                chatAttachAlertPhotoLayout.Q.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                chatAttachAlertPhotoLayout.U = true;
                                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.T;
                                ImageView imageView = imageViewArr[0];
                                if (imageView == view) {
                                    imageView = imageViewArr[1];
                                }
                                imageView.setVisibility(0);
                                ChatAttachAlertPhotoLayout.s0(imageView, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, hl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, -hl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(v43.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView));
                                animatorSet.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        boolean z4 = ChatAttachAlertPhotoLayout.x1;
                        chatAttachAlertPhotoLayout.x.U(null, null);
                        break;
                    case 2:
                        boolean z5 = ChatAttachAlertPhotoLayout.x1;
                        if (chatAttachAlertPhotoLayout.Q != null) {
                            chatAttachAlertPhotoLayout.n0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.Q.getCameraSessionObject());
                            break;
                        }
                        break;
                    default:
                        boolean z6 = ChatAttachAlertPhotoLayout.x1;
                        if (!chatAttachAlertPhotoLayout.t0 && (x52Var2 = chatAttachAlertPhotoLayout.Q) != null && x52Var2.isInited()) {
                            chatAttachAlertPhotoLayout.d0 = false;
                            chatAttachAlertPhotoLayout.Q.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new m52(chatAttachAlertPhotoLayout, b7));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = xrb.j5;
        vsb.X(textView, i, trbVar);
        textView.setText(xd6.M0(2131752195, null));
        textView.setTypeface(hl.o());
        Drawable e = b00.e(context, R.drawable.ic_arrow_drop_down);
        this.E = e;
        vsb.x(this, e, i, trbVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, hl.M(10.0f), 0);
        s52Var.addView(textView, rwe.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        V(false);
        a87 a87Var = new a87(context, R.raw.position_below, xd6.M0(2131752533, null), R.raw.position_above, xd6.M0(2131752532, null), trbVar);
        this.i1 = a87Var;
        a87Var.a(!this.b.W1, false);
        this.h1 = this.b.X2.e(7, R.drawable.msg_view_file, xd6.M0(2131753942, null));
        this.b.X2.a(5);
        this.b.X2.e(4, R.drawable.msg_openin, xd6.M0(2131747515, null));
        this.e1 = this.b.X2.e(1, R.drawable.msg_filehq, xd6.M0(2131745305, null));
        this.b.X2.e(0, R.drawable.msg_ungroup, xd6.M0(2131745304, null));
        this.b.X2.a(6);
        this.d1 = this.b.X2.e(3, R.drawable.msg_spoiler, xd6.M0(2131751111, null));
        this.f1 = this.b.X2.e(2, R.drawable.menu_quality_hd, xd6.M0(2131745341, null));
        r7 r7Var = this.b.X2;
        r7Var.q();
        a87Var.setMinimumWidth(hl.M(196.0f));
        a87Var.setTag(8);
        r7Var.b.addView(a87Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a87Var.getLayoutParams();
        if (xd6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = hl.M(48.0f);
        a87Var.setLayoutParams(layoutParams);
        a87Var.setOnClickListener(new s6(r7Var, b3));
        this.g1 = this.b.X2.e(9, R.drawable.menu_feature_paid, xd6.M0(2131747449, null));
        this.b.X2.setFitSubItems(true);
        n52 n52Var = new n52(this, context, trbVar, b4);
        this.F = n52Var;
        n52Var.setFastScrollEnabled(1);
        n52Var.setFastScrollVisible(true);
        n52Var.getFastScroll().setAlpha(0.0f);
        n52Var.getFastScroll().a = false;
        n52Var.getFastScroll().i0 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
        b62 b62Var = new b62(this, context, z2);
        this.H = b62Var;
        n52Var.setAdapter(b62Var);
        lb9 b6 = n52Var.getRecycledViewPool().b(0);
        b6.b = (byte) 64;
        ArrayList arrayList2 = b6.a;
        while (arrayList2.size() > 64) {
            se4.w(1, arrayList2);
        }
        n52 n52Var2 = this.F;
        y52 y52Var = new y52(this, n52Var2);
        this.R = y52Var;
        n52Var2.i(y52Var);
        b62 b62Var2 = this.H;
        for (int i2 = 0; i2 < 8; i2++) {
            b62Var2.h.add(b62Var2.L());
        }
        b62Var2.getClass();
        this.F.setClipToPadding(false);
        this.F.setItemAnimator(null);
        this.F.setLayoutAnimation(null);
        this.F.setVerticalScrollBarEnabled(false);
        vsb.H(this.F, xrb.A5, trbVar);
        addView(this.F, rwe.d(-1, -1.0f, lq7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.F.setOnScrollListener(new t52(this, b5));
        ar0 ar0Var = new ar0(this, this.L0, b);
        this.G = ar0Var;
        ar0Var.O = new cr1(this, b);
        this.F.setLayoutManager(ar0Var);
        n52 n52Var3 = this.F;
        bh bhVar = new bh(this, z2, trbVar, b2);
        this.n1 = bhVar;
        n52Var3.setOnItemClickListener(bhVar);
        this.F.setOnItemLongClickListener(new a52(this, b));
        yb9 yb9Var = new yb9(new rq9((Object) this, (byte) 20));
        this.J = yb9Var;
        this.F.F.add(yb9Var);
        setBlur3Capture(this.F);
        this.d = this.F;
        this.f = true;
        n34 n34Var = new n34(context, trbVar);
        this.I = n34Var;
        n34Var.setText(xd6.M0(2131747903, null));
        n34Var.setOnTouchListener(null);
        n34Var.setTextSize(16);
        addView(n34Var, rwe.c(-2.0f, -1));
        if (this.c1) {
            n34Var.b();
        } else {
            n34Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        v52 v52Var = new v52(context, paint);
        this.S = v52Var;
        hl.U3(v52Var, false, 1.0f, true, false);
        v52Var.setBackgroundResource(R.drawable.system);
        v52Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        v52Var.setTextSize(1, 15.0f);
        v52Var.setTypeface(hl.o());
        v52Var.setAlpha(0.0f);
        v52Var.setTextColor(-1);
        v52Var.setPadding(hl.M(24.0f), hl.M(5.0f), hl.M(10.0f), hl.M(5.0f));
        ex0Var.addView(v52Var, rwe.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        zc zcVar = new zc((byte) 11, context, (Object) this);
        this.k0 = zcVar;
        zcVar.setVisibility(8);
        zcVar.setAlpha(0.0f);
        ex0Var.addView(zcVar, rwe.e(-1, lq7.J1, 83));
        TextView textView2 = new TextView(context);
        this.q0 = textView2;
        textView2.setBackgroundResource(R.drawable.photos_rounded);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(hl.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.photos_arrow, 0);
        textView2.setCompoundDrawablePadding(hl.M(4.0f));
        textView2.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        ex0Var.addView(textView2, rwe.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: z42
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x52 x52Var;
                x52 x52Var2;
                byte b62 = b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b7 = 0;
                switch (b62) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.x1;
                        if (!chatAttachAlertPhotoLayout.U && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.isInited() && chatAttachAlertPhotoLayout.c0) {
                            String currentFlashMode = chatAttachAlertPhotoLayout.Q.getCameraSession().getCurrentFlashMode();
                            String nextFlashMode = chatAttachAlertPhotoLayout.Q.getCameraSession().getNextFlashMode();
                            if (!currentFlashMode.equals(nextFlashMode)) {
                                chatAttachAlertPhotoLayout.Q.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                chatAttachAlertPhotoLayout.U = true;
                                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.T;
                                ImageView imageView = imageViewArr[0];
                                if (imageView == view) {
                                    imageView = imageViewArr[1];
                                }
                                imageView.setVisibility(0);
                                ChatAttachAlertPhotoLayout.s0(imageView, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, hl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, -hl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(v43.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView));
                                animatorSet.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        boolean z4 = ChatAttachAlertPhotoLayout.x1;
                        chatAttachAlertPhotoLayout.x.U(null, null);
                        break;
                    case 2:
                        boolean z5 = ChatAttachAlertPhotoLayout.x1;
                        if (chatAttachAlertPhotoLayout.Q != null) {
                            chatAttachAlertPhotoLayout.n0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.Q.getCameraSessionObject());
                            break;
                        }
                        break;
                    default:
                        boolean z6 = ChatAttachAlertPhotoLayout.x1;
                        if (!chatAttachAlertPhotoLayout.t0 && (x52Var2 = chatAttachAlertPhotoLayout.Q) != null && x52Var2.isInited()) {
                            chatAttachAlertPhotoLayout.d0 = false;
                            chatAttachAlertPhotoLayout.Q.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new m52(chatAttachAlertPhotoLayout, b7));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        g8d g8dVar = new g8d(context);
        this.m0 = g8dVar;
        g8dVar.setVisibility(8);
        g8dVar.setAlpha(0.0f);
        ex0Var.addView(g8dVar, rwe.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        g8dVar.setDelegate(new a52(this, (byte) 3));
        ShutterButton shutterButton = new ShutterButton(context);
        shutterButton.b = new DecelerateInterpolator();
        shutterButton.x = new wk7(shutterButton, (byte) 29);
        shutterButton.a = shutterButton.getResources().getDrawable(R.drawable.camera_btn);
        Paint paint2 = new Paint(1);
        shutterButton.c = paint2;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        paint2.setColor(-1);
        Paint paint3 = new Paint(1);
        shutterButton.d = paint3;
        paint3.setStyle(style);
        paint3.setColor(-3324089);
        shutterButton.f = koa.a;
        this.l0 = shutterButton;
        zcVar.addView(shutterButton, rwe.e(84, 84, 17));
        shutterButton.setDelegate(new l52(this, trbVar, ex0Var));
        shutterButton.setFocusable(true);
        shutterButton.setContentDescription(xd6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.s0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        zcVar.addView(imageView, rwe.e(48, 48, 21));
        final byte b7 = 3;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: z42
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x52 x52Var;
                x52 x52Var2;
                byte b62 = b7;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b72 = 0;
                switch (b62) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.x1;
                        if (!chatAttachAlertPhotoLayout.U && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.isInited() && chatAttachAlertPhotoLayout.c0) {
                            String currentFlashMode = chatAttachAlertPhotoLayout.Q.getCameraSession().getCurrentFlashMode();
                            String nextFlashMode = chatAttachAlertPhotoLayout.Q.getCameraSession().getNextFlashMode();
                            if (!currentFlashMode.equals(nextFlashMode)) {
                                chatAttachAlertPhotoLayout.Q.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                chatAttachAlertPhotoLayout.U = true;
                                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.T;
                                ImageView imageView2 = imageViewArr[0];
                                if (imageView2 == view) {
                                    imageView2 = imageViewArr[1];
                                }
                                imageView2.setVisibility(0);
                                ChatAttachAlertPhotoLayout.s0(imageView2, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, hl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, -hl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(v43.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView2));
                                animatorSet.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        boolean z4 = ChatAttachAlertPhotoLayout.x1;
                        chatAttachAlertPhotoLayout.x.U(null, null);
                        break;
                    case 2:
                        boolean z5 = ChatAttachAlertPhotoLayout.x1;
                        if (chatAttachAlertPhotoLayout.Q != null) {
                            chatAttachAlertPhotoLayout.n0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.Q.getCameraSessionObject());
                            break;
                        }
                        break;
                    default:
                        boolean z6 = ChatAttachAlertPhotoLayout.x1;
                        if (!chatAttachAlertPhotoLayout.t0 && (x52Var2 = chatAttachAlertPhotoLayout.Q) != null && x52Var2.isInited()) {
                            chatAttachAlertPhotoLayout.d0 = false;
                            chatAttachAlertPhotoLayout.Q.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new m52(chatAttachAlertPhotoLayout, b72));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setContentDescription(xd6.M0(2131754747, null));
        for (int i3 = 0; i3 < 2; i3++) {
            this.T[i3] = new ImageView(context);
            this.T[i3].setScaleType(ImageView.ScaleType.CENTER);
            this.T[i3].setVisibility(4);
            this.k0.addView(this.T[i3], rwe.e(48, 48, 51));
            ImageView imageView2 = this.T[i3];
            final Object[] objArr = null == true ? 1 : 0;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: z42
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    x52 x52Var;
                    x52 x52Var2;
                    byte b62 = objArr;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    byte b72 = 0;
                    switch (b62) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.x1;
                            if (!chatAttachAlertPhotoLayout.U && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.isInited() && chatAttachAlertPhotoLayout.c0) {
                                String currentFlashMode = chatAttachAlertPhotoLayout.Q.getCameraSession().getCurrentFlashMode();
                                String nextFlashMode = chatAttachAlertPhotoLayout.Q.getCameraSession().getNextFlashMode();
                                if (!currentFlashMode.equals(nextFlashMode)) {
                                    chatAttachAlertPhotoLayout.Q.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                    chatAttachAlertPhotoLayout.U = true;
                                    ImageView[] imageViewArr = chatAttachAlertPhotoLayout.T;
                                    ImageView imageView22 = imageViewArr[0];
                                    if (imageView22 == view) {
                                        imageView22 = imageViewArr[1];
                                    }
                                    imageView22.setVisibility(0);
                                    ChatAttachAlertPhotoLayout.s0(imageView22, nextFlashMode);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    Property property = View.TRANSLATION_Y;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, hl.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property, -hl.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(v43.f);
                                    animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView22));
                                    animatorSet.start();
                                    break;
                                }
                            }
                            break;
                        case 1:
                            boolean z4 = ChatAttachAlertPhotoLayout.x1;
                            chatAttachAlertPhotoLayout.x.U(null, null);
                            break;
                        case 2:
                            boolean z5 = ChatAttachAlertPhotoLayout.x1;
                            if (chatAttachAlertPhotoLayout.Q != null) {
                                chatAttachAlertPhotoLayout.n0(null, false, false);
                                CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.Q.getCameraSessionObject());
                                break;
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.x1;
                            if (!chatAttachAlertPhotoLayout.t0 && (x52Var2 = chatAttachAlertPhotoLayout.Q) != null && x52Var2.isInited()) {
                                chatAttachAlertPhotoLayout.d0 = false;
                                chatAttachAlertPhotoLayout.Q.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new m52(chatAttachAlertPhotoLayout, b72));
                                duration.start();
                                break;
                            }
                            break;
                    }
                }
            });
            this.T[i3].setContentDescription("flash mode " + i3);
        }
        TextView textView3 = new TextView(context);
        this.r0 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setText(xd6.M0(2131743915, null));
        textView3.setShadowLayer(hl.M(3.33333f), 0.0f, hl.M(0.666f), 1275068416);
        textView3.setPadding(hl.M(6.0f), 0, hl.M(6.0f), 0);
        this.k0.addView(textView3, rwe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        n52 n52Var4 = new n52(this, context, trbVar, null == true ? 1 : 0);
        this.r = n52Var4;
        n52Var4.setVerticalScrollBarEnabled(true);
        b62 b62Var3 = new b62(this, context, false);
        this.w = b62Var3;
        n52Var4.setAdapter(b62Var3);
        for (int i4 = 0; i4 < 8; i4++) {
            b62Var3.h.add(b62Var3.L());
        }
        n52Var4.setClipToPadding(false);
        n52Var4.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        n52Var4.setItemAnimator(null);
        n52Var4.setLayoutAnimation(null);
        n52Var4.setOverScrollMode(2);
        n52Var4.setVisibility(4);
        n52Var4.setAlpha(0.0f);
        ex0Var.addView(n52Var4, rwe.c(80.0f, -1));
        zr zrVar = new zr((byte) 3, null == true ? 1 : 0, null == true ? 1 : 0);
        this.s = zrVar;
        n52Var4.setLayoutManager(zrVar);
        n52Var4.setOnItemClickListener(new m5(b));
    }

    public static boolean T() {
        HashMap hashMap = z1;
        if (hashMap.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (entry.getValue() instanceof uq6) {
                uq6 uq6Var = (uq6) entry.getValue();
                if (uq6Var.d() && uq6Var.i()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean U() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = A1;
            if (i >= arrayList.size()) {
                break;
            }
            Object obj = z1.get(arrayList.get(i));
            if (!TextUtils.isEmpty(obj instanceof uq6 ? ((uq6) obj).a : obj instanceof yq6 ? ((yq6) obj).I : null)) {
                i2++;
            }
            i++;
        }
        return i2 <= 1;
    }

    public static boolean f0() {
        HashMap hashMap = z1;
        if (hashMap.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if ((entry.getValue() instanceof uq6) && ((uq6) entry.getValue()).d()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopScrollOffset() {
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hl.M(7.0f) + this.w1;
    }

    public static void i0() {
        if (rv4.a().d == null) {
            MediaController.R();
        }
    }

    public static void s0(ImageView imageView, String str) {
        str.getClass();
        switch (str) {
            case "on":
                imageView.setImageResource(R.drawable.flash_on);
                imageView.setContentDescription(xd6.M0(2131754909, null));
                break;
            case "off":
                imageView.setImageResource(R.drawable.flash_off);
                imageView.setContentDescription(xd6.M0(2131754910, null));
                break;
            case "auto":
                imageView.setImageResource(R.drawable.flash_auto);
                imageView.setContentDescription(xd6.M0(2131754911, null));
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlertKeepScreenOn(boolean z) {
        Window window = this.b.getWindow();
        if (window != null) {
            View peekDecorView = window.peekDecorView();
            if (peekDecorView == null || peekDecorView.isAttachedToWindow()) {
                if (z) {
                    window.addFlags(128);
                } else {
                    window.clearFlags(128);
                }
            }
        }
    }

    @Override // k12
    public final void A() {
        ShutterButton shutterButton = this.l0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.R0;
        x52 x52Var = this.Q;
        koa koaVar = koa.a;
        koa koaVar2 = koa.b;
        if (z) {
            if (x52Var != null && shutterButton.getState() == koaVar2) {
                shutterButton.a(koaVar);
            }
            this.R0 = false;
            return;
        }
        if (x52Var != null && shutterButton.getState() == koaVar2) {
            p0();
            CameraController.getInstance().stopVideoRecording(this.Q.getCameraSession(), false);
            shutterButton.a(koaVar);
        }
        if (this.c0) {
            c0(false);
        }
        g0(true);
    }

    public final void A0() {
        ArrayList arrayList;
        if (this.b.Z1 instanceof cv1) {
            n52 n52Var = this.F;
            int childCount = n52Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = A1;
                if (i >= childCount) {
                    break;
                }
                View childAt = n52Var.getChildAt(i);
                if (childAt instanceof ib8) {
                    ib8 ib8Var = (ib8) childAt;
                    uq6 e0 = e0(((Integer) ib8Var.getTag()).intValue());
                    if (e0 != null) {
                        ib8Var.setNum(arrayList.indexOf(Integer.valueOf(e0.C)));
                    }
                }
                i++;
            }
            n52 n52Var2 = this.r;
            int childCount2 = n52Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = n52Var2.getChildAt(i2);
                if (childAt2 instanceof ib8) {
                    ib8 ib8Var2 = (ib8) childAt2;
                    uq6 e02 = e0(((Integer) ib8Var2.getTag()).intValue());
                    if (e02 != null) {
                        ib8Var2.setNum(arrayList.indexOf(Integer.valueOf(e02.C)));
                    }
                }
            }
        }
    }

    public final void B0() {
        ArrayList arrayList;
        b62 b62Var;
        HashMap hashMap;
        s12 s12Var = this.b;
        org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
        org.telegram.ui.ActionBar.e eVar2 = s12Var.Z1;
        if (eVar instanceof cv1) {
            n52 n52Var = this.F;
            int childCount = n52Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = A1;
                b62Var = this.H;
                hashMap = z1;
                if (i >= childCount) {
                    break;
                }
                View childAt = n52Var.getChildAt(i);
                if (childAt instanceof ib8) {
                    ib8 ib8Var = (ib8) childAt;
                    int S = RecyclerView.S(childAt);
                    if (b62Var.f && S > this.N0) {
                        S--;
                    }
                    if (b62Var.d && this.U0 == this.V0) {
                        S--;
                    }
                    uq6 e0 = e0(S);
                    ib8Var.setHasSpoiler(e0 != null && e0.M);
                    ib8Var.setHighQuality(e0 != null && e0.c());
                    if ((eVar2 instanceof cv1) && s12Var.Q3) {
                        ib8Var.b(e0 != null ? arrayList.indexOf(Integer.valueOf(e0.C)) : -1, e0 != null && hashMap.containsKey(Integer.valueOf(e0.C)), true);
                    } else {
                        ib8Var.b(-1, e0 != null && hashMap.containsKey(Integer.valueOf(e0.C)), true);
                    }
                }
                i++;
            }
            n52 n52Var2 = this.r;
            int childCount2 = n52Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = n52Var2.getChildAt(i2);
                if (childAt2 instanceof ib8) {
                    ib8 ib8Var2 = (ib8) childAt2;
                    int S2 = RecyclerView.S(childAt2);
                    if (b62Var.f && S2 > this.N0) {
                        S2--;
                    }
                    if (b62Var.d && this.U0 == this.V0) {
                        S2--;
                    }
                    uq6 e02 = e0(S2);
                    ib8Var2.setHasSpoiler(e02 != null && e02.M);
                    ib8Var2.setHighQuality(e02 != null && e02.c());
                    if ((eVar2 instanceof cv1) && s12Var.Q3) {
                        ib8Var2.b(e02 != null ? arrayList.indexOf(Integer.valueOf(e02.C)) : -1, e02 != null && hashMap.containsKey(Integer.valueOf(e02.C)), true);
                    } else {
                        ib8Var2.b(-1, e02 != null && hashMap.containsKey(Integer.valueOf(e02.C)), true);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00da  */
    @Override // k12
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2) {
        int y;
        int i3;
        int M;
        this.S0 = true;
        byte b = this.N0;
        byte b2 = 4;
        if (hl.P1()) {
            this.N0 = (byte) 4;
        } else {
            Point point = hl.q;
            if (point.x > point.y) {
                this.N0 = (byte) 4;
            } else {
                this.N0 = (byte) 3;
            }
        }
        this.w1 = hl.M(48.0f) + hl.n;
        n52 n52Var = this.F;
        ((FrameLayout.LayoutParams) n52Var.getLayoutParams()).topMargin = -this.w1;
        int M2 = (i - hl.M(4.0f)) - hl.M(4.0f);
        byte b3 = this.N0;
        int i4 = M2 / b3;
        this.L0 = i4;
        if (this.M0 != i4 || b != b3) {
            this.M0 = i4;
            hl.d3(new e52(this, b2));
        }
        this.G.x1(Math.max(1, ((this.N0 - 1) * hl.M(2.0f)) + (this.L0 * this.N0)));
        b62 b62Var = this.H;
        int ceil = (int) Math.ceil((b62Var.b() - 1) / this.N0);
        if (this.Q0) {
            y = hl.M(400.0f);
        } else {
            y = jl9.y(2.0f, ceil - 1, this.L0 * ceil);
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
        int e = uv6.e(6.0f, se4.f(i2, y, currentActionBarHeight, hl.n) - hl.M(12.0f), 0);
        if (this.K != e) {
            this.K = e;
            b62Var.f();
        }
        if (!hl.P1()) {
            Point point2 = hl.q;
            if (point2.x > point2.y) {
                i3 = (int) (i2 / 3.5f);
                M = ((i3 + currentActionBarHeight) - hl.M(52.0f)) + this.w1;
                if (M < 0) {
                    M = 0;
                }
                if (n52Var.getPaddingTop() == M || n52Var.getPaddingBottom() != this.e) {
                    n52Var.setPadding(hl.M(2.0f), M, hl.M(2.0f), hl.M(48.0f) + this.e);
                }
                this.y.setTextSize(17.0f);
                this.S0 = false;
            }
        }
        i3 = (i2 / 5) << 1;
        M = ((i3 + currentActionBarHeight) - hl.M(52.0f)) + this.w1;
        if (M < 0) {
        }
        if (n52Var.getPaddingTop() == M) {
        }
        n52Var.setPadding(hl.M(2.0f), M, hl.M(2.0f), hl.M(48.0f) + this.e);
        this.y.setTextSize(17.0f);
        this.S0 = false;
    }

    public final void C0(boolean z) {
        TextView textView = this.q0;
        if (textView != null) {
            s12 s12Var = this.b;
            byte b = s12Var.N2;
            TextView textView2 = s12Var.g3;
            if (b != 0 || s12Var.Q2 || s12Var.B1) {
                return;
            }
            HashMap hashMap = z1;
            Iterator it = hashMap.entrySet().iterator();
            boolean z2 = false;
            boolean z3 = false;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((uq6) ((Map.Entry) it.next()).getValue()).b) {
                    z2 = true;
                } else {
                    z3 = true;
                }
                if (z2 && z3) {
                    break;
                }
            }
            int max = Math.max(1, hashMap.size());
            if (!z2) {
                textView.setText(xd6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                if (max != this.N || z) {
                    textView2.setText(xd6.G(max, "PhotosSelected", new Object[0]));
                }
            } else if (z3) {
                textView.setText(xd6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                if (max != this.N || z) {
                    textView2.setText(xd6.G(max, "MediaSelected", new Object[0]));
                }
            } else {
                textView.setText(xd6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                if (max != this.N || z) {
                    textView2.setText(xd6.G(max, "VideosSelected", new Object[0]));
                }
            }
            boolean z4 = max > 1;
            s12Var.G1 = z4;
            s12Var.j3.setVisibility((!z4 || s12Var.N2 == 2) ? 8 : 0);
            this.N = max;
        }
    }

    @Override // k12
    public final void D() {
        s12 s12Var = this.b;
        if (!s12Var.isShowing() || s12Var.J || PhotoViewer.r0().V0()) {
            return;
        }
        V(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
    
        if (((cv1) r2).x() == false) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0156 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01fb  */
    @Override // k12
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        boolean z5;
        org.telegram.ui.ActionBar.e eVar;
        TLRPC.ChatFull chatFull;
        boolean z6;
        byte b = 0;
        s12 s12Var = this.b;
        if (i > 1) {
            a77 a77Var = s12Var.E3;
            r7 r7Var = s12Var.X2;
            if (a77Var == null) {
                if (getStarsPrice() <= 0) {
                    r7Var.S(0);
                    z = true;
                } else {
                    r7Var.u(0);
                    z = false;
                }
                if (!this.A0 || getStarsPrice() > 0) {
                    r7Var.u(1);
                    z2 = false;
                    if (i != 0) {
                        s12Var.X2.u(4);
                    }
                    a8 a8Var = this.e1;
                    if (i <= 1) {
                        s12Var.X2.S(5);
                        s12Var.X2.S(7);
                        a8Var.setText(xd6.M0(2131745355, null));
                    } else {
                        s12Var.X2.u(5);
                        s12Var.X2.u(7);
                        if (i != 0) {
                            a8Var.setText(xd6.M0(2131745356, null));
                        }
                    }
                    if (i > 0 && getStarsPrice() <= 0) {
                        if (s12Var != null) {
                            org.telegram.ui.ActionBar.e eVar2 = s12Var.Z1;
                            if (eVar2 instanceof cv1) {
                            }
                        }
                        z3 = true;
                        if (i > 0 || s12Var == null) {
                            j = 0;
                        } else {
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                            if (chatAttachAlertPhotoLayout != null) {
                                HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
                                ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                                if (!selectedPhotos.isEmpty()) {
                                    j = 0;
                                    int i2 = 0;
                                    z6 = false;
                                    loop0: while (true) {
                                        int i3 = i2;
                                        if (i2 >= Math.ceil(selectedPhotos.size() / 10.0f)) {
                                            break;
                                        }
                                        int i4 = i3 * 10;
                                        int min = Math.min(10, selectedPhotos.size() - i4);
                                        Utilities.b.nextLong();
                                        for (int i5 = 0; i5 < min; i5++) {
                                            int i6 = i4 + i5;
                                            if (i6 < selectedPhotosOrder.size()) {
                                                CharSequence charSequence = ((uq6) selectedPhotos.get(selectedPhotosOrder.get(i6))).a;
                                                String charSequence2 = charSequence == null ? "" : charSequence.toString();
                                                if (s12Var.V0() != null && TextUtils.isEmpty(charSequence2) && i5 == 0) {
                                                    charSequence2 = s12Var.V0().getText().toString();
                                                }
                                                if (TextUtils.isEmpty(charSequence2)) {
                                                    continue;
                                                } else if (z6) {
                                                    break loop0;
                                                } else {
                                                    z6 = true;
                                                }
                                            }
                                        }
                                        i2 = i3 + 1;
                                    }
                                    z6 = false;
                                    if (z6 && (s12Var.Z1 instanceof cv1)) {
                                        z4 = true;
                                        if (i > 0 && s12Var != null) {
                                            eVar = s12Var.Z1;
                                            if ((eVar instanceof cv1) && gd2.V(((cv1) eVar).e) && (chatFull = ((cv1) eVar).s8) != null && chatFull.paid_media_allowed) {
                                                z5 = true;
                                                if (z3) {
                                                    String M0 = xd6.M0(2131751111, null);
                                                    a8 a8Var2 = this.d1;
                                                    a8Var2.setText(M0);
                                                    a8Var2.setAnimatedIcon(R.raw.photo_spoiler);
                                                    s12Var.X2.u(3);
                                                } else if (s12Var != null) {
                                                    s12Var.X2.S(3);
                                                }
                                                if (s12Var != null) {
                                                    r7 r7Var2 = s12Var.X2;
                                                    if (getSelectedPhotosCount() == i) {
                                                        int selectedPhotosHighQualityCount = getSelectedPhotosHighQualityCount();
                                                        a8 a8Var3 = this.f1;
                                                        if (selectedPhotosHighQualityCount > 0) {
                                                            a8Var3.setText(xd6.M0(2131745340, null));
                                                            a8Var3.setIcon(R.drawable.menu_quality_sd);
                                                        } else {
                                                            a8Var3.setText(xd6.M0(2131745341, null));
                                                            a8Var3.setIcon(R.drawable.menu_quality_hd);
                                                        }
                                                        r7Var2.S(2);
                                                    } else {
                                                        r7Var2.u(2);
                                                    }
                                                }
                                                a87 a87Var = this.i1;
                                                if (z4) {
                                                    a87Var.setVisibility(8);
                                                } else {
                                                    a87Var.setVisibility(0);
                                                }
                                                if ((!z3 || z4) && (z2 || z)) {
                                                    s12Var.X2.S(6);
                                                } else {
                                                    s12Var.X2.u(6);
                                                }
                                                if (z5) {
                                                    s12Var.X2.u(9);
                                                    return;
                                                }
                                                a8 a8Var4 = this.g1;
                                                if (a8Var4 != null) {
                                                    long starsPrice = getStarsPrice();
                                                    if (starsPrice > j) {
                                                        a8Var4.setText(xd6.M0(2131747447, null));
                                                        a8Var4.setSubtext(xd6.G((int) starsPrice, "Stars", new Object[0]));
                                                    } else {
                                                        a8Var4.setText(xd6.M0(2131747449, null));
                                                        a8Var4.setSubtext(null);
                                                    }
                                                }
                                                this.F.N(new y42(b));
                                                s12Var.X2.S(9);
                                                return;
                                            }
                                        }
                                        z5 = false;
                                        if (z3) {
                                        }
                                        if (s12Var != null) {
                                        }
                                        a87 a87Var2 = this.i1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        s12Var.X2.S(6);
                                        if (z5) {
                                        }
                                    }
                                }
                            }
                            j = 0;
                            z6 = false;
                            if (z6) {
                                z4 = true;
                                if (i > 0) {
                                    eVar = s12Var.Z1;
                                    if (eVar instanceof cv1) {
                                        z5 = true;
                                        if (z3) {
                                        }
                                        if (s12Var != null) {
                                        }
                                        a87 a87Var22 = this.i1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        s12Var.X2.S(6);
                                        if (z5) {
                                        }
                                    }
                                }
                                z5 = false;
                                if (z3) {
                                }
                                if (s12Var != null) {
                                }
                                a87 a87Var222 = this.i1;
                                if (z4) {
                                }
                                if (z3) {
                                }
                                s12Var.X2.S(6);
                                if (z5) {
                                }
                            }
                        }
                        z4 = false;
                        if (i > 0) {
                        }
                        z5 = false;
                        if (z3) {
                        }
                        if (s12Var != null) {
                        }
                        a87 a87Var2222 = this.i1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        s12Var.X2.S(6);
                        if (z5) {
                        }
                    }
                    z3 = false;
                    if (i > 0) {
                    }
                    j = 0;
                    z4 = false;
                    if (i > 0) {
                    }
                    z5 = false;
                    if (z3) {
                    }
                    if (s12Var != null) {
                    }
                    a87 a87Var22222 = this.i1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    s12Var.X2.S(6);
                    if (z5) {
                    }
                } else {
                    r7Var.S(1);
                    z2 = true;
                    if (i != 0) {
                    }
                    a8 a8Var5 = this.e1;
                    if (i <= 1) {
                    }
                    if (i > 0) {
                        if (s12Var != null) {
                        }
                        z3 = true;
                        if (i > 0) {
                        }
                        j = 0;
                        z4 = false;
                        if (i > 0) {
                        }
                        z5 = false;
                        if (z3) {
                        }
                        if (s12Var != null) {
                        }
                        a87 a87Var222222 = this.i1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        s12Var.X2.S(6);
                        if (z5) {
                        }
                    }
                    z3 = false;
                    if (i > 0) {
                    }
                    j = 0;
                    z4 = false;
                    if (i > 0) {
                    }
                    z5 = false;
                    if (z3) {
                    }
                    if (s12Var != null) {
                    }
                    a87 a87Var2222222 = this.i1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    s12Var.X2.S(6);
                    if (z5) {
                    }
                }
            }
        }
        r7 r7Var3 = s12Var.X2;
        r7 r7Var4 = s12Var.X2;
        r7Var3.u(0);
        if (i == 0) {
            r7Var4.S(4);
            r7Var4.u(1);
        } else if (this.A0 && getStarsPrice() <= 0 && s12Var.E3 == null) {
            r7Var4.S(1);
            z = false;
            z2 = true;
            if (i != 0) {
            }
            a8 a8Var52 = this.e1;
            if (i <= 1) {
            }
            if (i > 0) {
            }
            z3 = false;
            if (i > 0) {
            }
            j = 0;
            z4 = false;
            if (i > 0) {
            }
            z5 = false;
            if (z3) {
            }
            if (s12Var != null) {
            }
            a87 a87Var22222222 = this.i1;
            if (z4) {
            }
            if (z3) {
            }
            s12Var.X2.S(6);
            if (z5) {
            }
        } else {
            r7Var4.u(1);
        }
        z = false;
        z2 = false;
        if (i != 0) {
        }
        a8 a8Var522 = this.e1;
        if (i <= 1) {
        }
        if (i > 0) {
        }
        z3 = false;
        if (i > 0) {
        }
        j = 0;
        z4 = false;
        if (i > 0) {
        }
        z5 = false;
        if (z3) {
        }
        if (s12Var != null) {
        }
        a87 a87Var222222222 = this.i1;
        if (z4) {
        }
        if (z3) {
        }
        s12Var.X2.S(6);
        if (z5) {
        }
    }

    @Override // k12
    public final boolean G(int i) {
        if (!this.c0) {
            return false;
        }
        if (i != 24 && i != 25 && i != 79 && i != 85) {
            return false;
        }
        ((l52) this.l0.getDelegate()).a();
        return true;
    }

    @Override // k12
    public final void H(k12 k12Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.v1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.x.setVisibility(0);
        boolean z = k12Var instanceof j62;
        TextView textView = this.y;
        if (z) {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(v43.j);
            this.v1 = interpolator;
            interpolator.start();
        } else {
            b0();
            textView.setAlpha(1.0f);
        }
        this.b.U2.setTitle("");
        this.G.g1(0, 0);
        if (z) {
            this.F.post(new gy1(this, k12Var, (byte) 19));
        }
        W();
        q0();
    }

    @Override // k12
    public final void I() {
        this.O = false;
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.setVisibility(0);
        }
        if (this.v0) {
            this.v0 = false;
            V(true);
        }
    }

    @Override // k12
    public final void J() {
        this.F.B0(0);
    }

    public final int Q(uq6 uq6Var, int i) {
        Integer valueOf = Integer.valueOf(uq6Var.C);
        HashMap hashMap = z1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = A1;
        if (containsKey) {
            uq6Var.N = 0L;
            uq6Var.M = false;
            uq6Var.O = null;
            uq6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            C0(false);
            A0();
            if (i >= 0) {
                uq6Var.e();
                this.m1.X(i);
            }
            return indexOf;
        }
        uq6Var.N = getStarsPrice();
        uq6Var.M = getStarsPrice() > 0;
        uq6Var.R = false;
        if (f0()) {
            uq6Var.O = Boolean.valueOf(!T());
        }
        uq6Var.z = Boolean.valueOf(uq6Var.c());
        boolean Y = Y(true);
        hashMap.put(valueOf, uq6Var);
        arrayList.add(valueOf);
        if (Y) {
            B0();
            return -1;
        }
        C0(true);
        return -1;
    }

    public final void R() {
        x52 x52Var = this.Q;
        if (x52Var != null) {
            if (!this.c0) {
                x52Var.setTranslationX(this.V[0]);
            }
            int i = this.L0;
            int M = hl.M(2.0f) + (i << 1);
            if (this.c0) {
                return;
            }
            this.Q.setClipTop((int) this.a0);
            this.Q.setClipBottom((int) this.b0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
            if (layoutParams.height == M && layoutParams.width == i) {
                return;
            }
            layoutParams.width = i;
            layoutParams.height = M;
            this.Q.setLayoutParams(layoutParams);
            hl.d3(new gy1(this, layoutParams, (byte) 20));
        }
    }

    /* JADX WARN: Type inference failed for: r2v13, types: [int[], java.io.Serializable] */
    public final void S() {
        ou4 ou4Var;
        int i;
        int i2;
        lu4 lu4Var;
        lu4 lu4Var2;
        if (this.Y0 == null) {
            return;
        }
        if (PhotoViewer.r0().V0() && !MediaController.Z1) {
            hl.e3(this.Z0, 500L);
            return;
        }
        nv4 nv4Var = this.Y0;
        pn pnVar = null;
        this.Y0 = null;
        lu4 lu4Var3 = this.U0;
        boolean z = lu4Var3 == this.V0;
        b62 b62Var = this.H;
        Object[] N = b62Var.N();
        ar0 ar0Var = this.G;
        int K0 = ar0Var.K0();
        View m = K0 != -1 ? ar0Var.m(K0) : null;
        n52 n52Var = this.F;
        if (m != null) {
            i = fb9.y(m) - n52Var.getPaddingTop();
            if (K0 < N.length) {
                Object obj = N[K0];
                if ((obj instanceof ou4) && (lu4Var2 = this.U0) != null) {
                    ou4[] ou4VarArr = lu4Var2.e;
                    if (ou4VarArr.length > 0 && obj != ou4VarArr[0]) {
                        ou4Var = (ou4) obj;
                    }
                }
            }
            ou4Var = null;
        } else {
            ou4Var = null;
            i = 0;
            K0 = -1;
        }
        this.X0 = nv4Var;
        C1.Z(nv4Var, new h22((byte) 8));
        lu4 lu4Var4 = nv4Var == null ? null : u0() ? nv4Var.e : nv4Var.f;
        this.V0 = lu4Var4;
        lu4 lu4Var5 = this.U0;
        s12 s12Var = this.b;
        if (lu4Var5 == null || z || (s12Var != null && s12Var.A1)) {
            this.U0 = lu4Var4;
        } else {
            lu4 c = nv4Var.c(lu4Var5);
            this.U0 = c != null ? c : this.V0;
            if (c == null) {
                this.y.setText(xd6.M0(2131752195, null));
            }
        }
        this.c1 = false;
        this.I.c();
        boolean z2 = lu4Var3 != null && (lu4Var = this.U0) != null && lu4Var3.a == lu4Var.a && lu4Var3.b == lu4Var.b;
        boolean z3 = n52Var.H && s12Var.isShowing() && s12Var.v2 == this;
        if (z2 && z3) {
            ou4[] ou4VarArr2 = lu4Var3.e;
            ou4[] ou4VarArr3 = this.U0.e;
            mu4 mu4Var = new mu4();
            mu4Var.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= ou4VarArr2.length && i4 >= ou4VarArr3.length) {
                    break;
                }
                if (i3 < ou4VarArr2.length && i4 < ou4VarArr3.length) {
                    ou4 ou4Var2 = ou4VarArr2[i3];
                    ou4 ou4Var3 = ou4VarArr3[i4];
                    if (ou4Var2 != ou4Var3) {
                        int a = ou4.a(ou4Var2, ou4Var3);
                        if (a == 0) {
                            if (!ou4Var2.c(ou4Var3)) {
                                mu4Var.a(2, i4, 1);
                            }
                        } else if (a < 0) {
                            mu4Var.a(0, i4, 1);
                            i3++;
                        } else {
                            mu4Var.a(1, i4, 1);
                            i4++;
                        }
                    }
                    i3++;
                    i4++;
                } else if (i3 < ou4VarArr2.length) {
                    mu4Var.a(0, i4, ou4VarArr2.length - i3);
                    i3 = ou4VarArr2.length;
                } else {
                    mu4Var.a(1, i4, ou4VarArr3.length - i4);
                    i4 = ou4VarArr3.length;
                }
            }
            pnVar = new pn(mu4Var.a, mu4Var.b, mu4Var.c, (int[]) mu4Var.e);
        }
        Object[] N2 = b62Var.N();
        if (pnVar == null || pnVar.d + pnVar.e > 300) {
            i2 = 0;
            b62Var.f();
        } else {
            i2 = 0;
            g18.a(new p52(N, N2), false).c(b62Var);
            b62Var.l(0, b62Var.b());
        }
        if (K0 != -1 && z2 && z3) {
            if (ou4Var != null) {
                while (true) {
                    if (i2 >= N2.length) {
                        break;
                    }
                    Object obj2 = N2[i2];
                    if (obj2 instanceof ou4) {
                        ou4 ou4Var4 = (ou4) obj2;
                        if (ou4Var4.a == ou4Var.a && ou4Var4.c == ou4Var.c) {
                            K0 = i2;
                            break;
                        }
                    }
                    i2++;
                }
            }
            if (K0 < N2.length) {
                ar0Var.g1(K0, i);
            }
        }
        this.w.f();
        y0();
    }

    public final void V(boolean z) {
        b62 b62Var;
        s12 s12Var = this.b;
        boolean z2 = s12Var.P1;
        org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
        if (z2 || !this.n) {
            return;
        }
        boolean z3 = this.O0;
        boolean z4 = this.P0;
        org.telegram.ui.ActionBar.e Q = eVar == null ? LaunchActivity.Q() : eVar;
        if (Q == null || Q.getParentActivity() == null) {
            return;
        }
        boolean z5 = false;
        if (qia.v0) {
            boolean z6 = Q.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0;
            this.P0 = z6;
            if (z6) {
                if (z) {
                    try {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE"}, 17);
                    } catch (Exception unused) {
                    }
                }
                this.O0 = false;
            } else {
                if (z || qia.L0) {
                    CameraController.getInstance().initCamera(null);
                }
                z5 = CameraController.getInstance().isCameraInitied();
                this.O0 = z5;
            }
        } else {
            this.O0 = false;
        }
        if ((z3 != z5 || z4 != this.P0) && (b62Var = this.H) != null) {
            b62Var.f();
        }
        if (s12Var.P1 || !s12Var.isShowing() || !this.O0 || ((Paint) s12Var.Z.b).getAlpha() == 0 || this.c0) {
            return;
        }
        w0();
    }

    public final void W() {
        ub9 L;
        float[] fArr;
        if (PhotoViewer.C0() && PhotoViewer.r0().o5 != null && PhotoViewer.r0().o5.W) {
            return;
        }
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.invalidateOutline();
        }
        int i = this.N0 - 1;
        n52 n52Var = this.F;
        ub9 L2 = n52Var.L(i);
        if (L2 != null) {
            L2.a.invalidateOutline();
        }
        if ((!this.H.d || !this.O0 || this.U0 != this.V0) && (L = n52Var.L(0)) != null) {
            L.a.invalidateOutline();
        }
        x52 x52Var2 = this.Q;
        if (x52Var2 != null) {
            x52Var2.invalidate();
        }
        v52 v52Var = this.S;
        if (v52Var != null) {
            ((ViewGroup.MarginLayoutParams) v52Var.getLayoutParams()).topMargin = getRootWindowInsets() == null ? hl.M(16.0f) : getRootWindowInsets().getSystemWindowInsetTop() + hl.M(2.0f);
        }
        if (this.O0) {
            int childCount = n52Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.V;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = n52Var.getChildAt(i2);
                if (!(childAt instanceof cb8)) {
                    i2++;
                } else if (childAt.isAttachedToWindow()) {
                    float y = getY() + n52Var.getY() + childAt.getY();
                    s12 s12Var = this.b;
                    ViewGroup viewGroup = s12Var.b;
                    r02 r02Var = s12Var.v3;
                    q02 q02Var = s12Var.L2;
                    float y2 = viewGroup.getY() + y;
                    float x = (s12Var.b.getX() + (getX() + (n52Var.getX() + childAt.getX()))) - getRootWindowInsets().getSystemWindowInsetLeft();
                    float alpha = (q02Var.getAlpha() * q02Var.getMeasuredHeight()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (!s12Var.a2 ? hl.m : 0);
                    ob1 ob1Var = s12Var.B4;
                    if (ob1Var != null && ob1Var.g()) {
                        alpha = Math.max(alpha, (s12Var.B4.e() + s12Var.B4.getY()) - s12Var.i4);
                    }
                    float f = y < alpha ? alpha - y : 0.0f;
                    if (f != this.a0) {
                        this.a0 = f;
                        x52 x52Var3 = this.Q;
                        if (x52Var3 != null) {
                            x52Var3.invalidateOutline();
                            this.Q.invalidate();
                        }
                    }
                    float translationY = (int) (r02Var.getTranslationY() + (s12Var.b.getMeasuredHeight() - r02Var.getMeasuredHeight()));
                    ob1 ob1Var2 = s12Var.B4;
                    if (ob1Var2 != null) {
                        translationY -= ob1Var2.d() - hl.M(6.0f);
                    }
                    if (childAt.getMeasuredHeight() + y > translationY) {
                        this.b0 = Math.min(-hl.M(5.0f), y - translationY) + childAt.getMeasuredHeight();
                    } else {
                        this.b0 = 0.0f;
                    }
                    fArr[0] = x;
                    fArr[1] = y2;
                    R();
                    return;
                }
            }
            if (this.a0 != 0.0f) {
                this.a0 = 0.0f;
                x52 x52Var4 = this.Q;
                if (x52Var4 != null) {
                    x52Var4.invalidateOutline();
                    this.Q.invalidate();
                }
            }
            fArr[0] = hl.M(-400.0f);
            fArr[1] = 0.0f;
            R();
        }
    }

    public final boolean Y(boolean z) {
        if (getStarsPrice() <= 0) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            HashMap hashMap = z1;
            if (hashMap.size() <= 10 - (z ? 1 : 0)) {
                break;
            }
            ArrayList arrayList = A1;
            if (!arrayList.isEmpty()) {
                Object obj = hashMap.get(arrayList.get(0));
                if (!(obj instanceof uq6)) {
                    break;
                }
                Q((uq6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean Z(uq6 uq6Var) {
        boolean z = this.x0;
        trb trbVar = this.a;
        s12 s12Var = this.b;
        if (z || !uq6Var.b) {
            if (this.y0 || uq6Var.b) {
                return false;
            }
            if (!s12Var.G0()) {
                irb.y(null, 2131749305, new e31(s12Var.o3, trbVar), null);
                return true;
            }
        } else if (!s12Var.G0()) {
            irb.y(null, 2131749301, new e31(s12Var.o3, trbVar), null);
            return true;
        }
        return true;
    }

    @Override // k12
    public final void a(Editable editable) {
        Object obj;
        int i = 0;
        while (true) {
            ArrayList arrayList = A1;
            if (i >= arrayList.size()) {
                return;
            }
            if (i == 0) {
                Object obj2 = arrayList.get(i);
                HashMap hashMap = z1;
                Object obj3 = hashMap.get(obj2);
                if (obj3 instanceof uq6) {
                    uq6 clone = ((uq6) obj3).clone();
                    CharSequence[] charSequenceArr = {editable};
                    clone.n = qu6.d0(wec.t0).Y(charSequenceArr, false, true);
                    clone.a = charSequenceArr[0];
                    obj = clone;
                } else {
                    boolean z = obj3 instanceof yq6;
                    obj = obj3;
                    if (z) {
                        yq6 clone2 = ((yq6) obj3).clone();
                        CharSequence[] charSequenceArr2 = {editable};
                        clone2.n = qu6.d0(wec.t0).Y(charSequenceArr2, false, true);
                        clone2.I = charSequenceArr2[0];
                        obj = clone2;
                    }
                }
                hashMap.put(obj2, obj);
            }
            i++;
        }
    }

    public final void a0() {
        if (this.Q0) {
            boolean h0 = h0();
            this.Q0 = h0;
            if (!h0) {
                i0();
            }
            this.H.f();
            this.w.f();
        }
    }

    @Override // k12
    public final boolean b() {
        return !this.c0;
    }

    public final void b0() {
        String M0 = xd6.M0(2131751111, null);
        a8 a8Var = this.d1;
        a8Var.setText(M0);
        a8Var.setAnimatedIcon(R.raw.photo_spoiler);
        this.b.X2.S(1);
        HashMap hashMap = z1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((uq6) ((Map.Entry) it.next()).getValue()).e();
            }
            hashMap.clear();
            A1.clear();
        }
        ArrayList arrayList = y1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                uq6 uq6Var = (uq6) arrayList.get(i);
                new File(uq6Var.I).delete();
                if (uq6Var.h != null) {
                    new File(uq6Var.h).delete();
                }
                if (uq6Var.c != null) {
                    new File(uq6Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.H.f();
        this.w.f();
    }

    @Override // k12
    public final boolean c() {
        Iterator it = z1.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof uq6) {
                if (((uq6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof yq6) && ((yq6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final void c0(boolean z) {
        x52 x52Var;
        if (this.t0 || this.Q == null) {
            return;
        }
        int i = this.L0;
        int[] iArr = this.g0;
        iArr[1] = i;
        iArr[2] = hl.M(2.0f) + (i << 1);
        Runnable runnable = this.o0;
        if (runnable != null) {
            hl.r(runnable);
            this.o0 = null;
        }
        hl.j3(this.b, ((double) hl.B(xrb.v0(xrb.a7, this.a))) > 0.721d);
        TextView textView = this.q0;
        n52 n52Var = this.r;
        zc zcVar = this.k0;
        n52 n52Var2 = this.F;
        ImageView[] imageViewArr = this.T;
        g8d g8dVar = this.m0;
        if (z) {
            this.q1 = this.Q.getTranslationY();
            this.e0 = true;
            if (n52Var2 != null) {
                n52Var2.invalidate();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(zcVar, (Property<zc, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(g8dVar, (Property<g8d, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(n52Var, (Property<n52, Float>) property, 0.0f));
            int i2 = 0;
            while (true) {
                if (i2 >= 2) {
                    break;
                }
                if (imageViewArr[i2].getVisibility() == 0) {
                    arrayList.add(ObjectAnimator.ofFloat(imageViewArr[i2], (Property<ImageView, Float>) property, 0.0f));
                    break;
                }
                i2++;
            }
            this.k1.d();
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(v43.f);
            animatorSet.addListener(new m52(this, (byte) 3));
            animatorSet.start();
        } else {
            this.p1 = false;
            setAlertKeepScreenOn(false);
            setCameraOpenProgress(0.0f);
            iArr[0] = 0;
            setCameraOpenProgress(0.0f);
            zcVar.setAlpha(0.0f);
            zcVar.setVisibility(8);
            g8dVar.setAlpha(0.0f);
            g8dVar.setTag(null);
            g8dVar.setVisibility(8);
            n52Var.setAlpha(0.0f);
            textView.setAlpha(0.0f);
            n52Var.setVisibility(8);
            int i3 = 0;
            while (true) {
                if (i3 >= 2) {
                    break;
                }
                if (imageViewArr[i3].getVisibility() == 0) {
                    imageViewArr[i3].setAlpha(0.0f);
                    break;
                }
                i3++;
            }
            this.c0 = false;
            x52 x52Var2 = this.Q;
            if (x52Var2 != null) {
                x52Var2.setFpsLimit(30);
                this.Q.setSystemUiVisibility(1024);
            }
            if (n52Var2 != null) {
                n52Var2.invalidate();
            }
        }
        x52 x52Var3 = this.Q;
        if (x52Var3 != null) {
            x52Var3.setImportantForAccessibility(0);
        }
        n52Var2.setImportantForAccessibility(0);
        if (oa6.e(360928) || (x52Var = this.Q) == null) {
            return;
        }
        x52Var.showTexture(false, z);
    }

    @Override // k12
    public final void d() {
        boolean z = this.j1;
        int i = z ? xrb.Yg : xrb.j5;
        int i2 = xrb.c7;
        trb trbVar = this.a;
        this.I.setTextColor(xrb.v0(i2, trbVar));
        int i3 = xrb.A5;
        n52 n52Var = this.F;
        vsb.H(n52Var, i3, trbVar);
        n52Var.L(0);
        vsb.X(this.y, i, trbVar);
        int v0 = xrb.v0(z ? xrb.Yg : xrb.E8, trbVar);
        s52 s52Var = this.x;
        s52Var.O(v0, false);
        s52Var.O(xrb.v0(z ? xrb.Yg : xrb.E8, trbVar), true);
        s52Var.I(xrb.v0(z ? xrb.ah : xrb.G8, trbVar));
        xrb.A1(xrb.v0(i, trbVar), this.E);
    }

    public final ib8 d0(int i) {
        n52 n52Var = this.F;
        int childCount = n52Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = n52Var.getChildAt(i2);
            if (childAt.getTop() < n52Var.getMeasuredHeight() - this.b.U0() && (childAt instanceof ib8)) {
                ib8 ib8Var = (ib8) childAt;
                if (ib8Var.getImageView().getTag() != null && ((Integer) ib8Var.getImageView().getTag()).intValue() == i) {
                    return ib8Var;
                }
            }
        }
        return null;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.o4) {
            V(false);
        }
    }

    public final uq6 e0(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = y1;
        int size = arrayList.size();
        if (i < size) {
            return (uq6) arrayList.get(i);
        }
        int i2 = i - size;
        lu4 lu4Var = this.U0;
        if (lu4Var == null) {
            return null;
        }
        ou4[] ou4VarArr = lu4Var.e;
        if (i2 < ou4VarArr.length) {
            return C1.M(ou4VarArr[i2]);
        }
        return null;
    }

    public final void g0(boolean z) {
        if (!this.O0 || this.Q == null) {
            return;
        }
        r0();
        this.R.i();
        this.Q.destroy(z, null);
        AnimatorSet animatorSet = this.P;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.P = null;
        }
        hl.e3(new e52(this, (byte) 0), 300L);
        this.d0 = false;
    }

    public List<Object> getAllPhotosArray() {
        lu4 lu4Var = this.U0;
        ArrayList arrayList = y1;
        return lu4Var != null ? new dv4(arrayList, this.U0.e, C1) : !arrayList.isEmpty() ? arrayList : new ArrayList(0);
    }

    @Override // k12
    public int getButtonsHideOffset() {
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + super.getButtonsHideOffset();
    }

    public float getCameraOpenProgress() {
        return this.f0;
    }

    @Override // k12
    public int getCurrentItemTop() {
        n52 n52Var = this.F;
        int childCount = n52Var.getChildCount();
        n34 n34Var = this.I;
        if (childCount <= 0) {
            n52Var.setTopGlowOffset(n52Var.getPaddingTop());
            n34Var.setTranslationY(0.0f);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = n52Var.getChildAt(0);
        ba9 ba9Var = (ba9) n52Var.H(childAt);
        int top = childAt.getTop() - this.w1;
        int M = hl.M(7.0f);
        if (top < hl.M(7.0f) || ba9Var == null || ba9Var.b() != 0) {
            top = M;
        }
        n34Var.setTranslationY(((((getMeasuredHeight() - top) - hl.M(50.0f)) - n34Var.getMeasuredHeight()) / 2.0f) + top);
        n52Var.setTopGlowOffset(top);
        return top;
    }

    @Override // k12
    public int getFirstOffset() {
        return hl.M(56.0f) + getListTopPadding();
    }

    @Override // k12
    public int getListTopPadding() {
        return this.F.getPaddingTop();
    }

    @Override // k12
    public int getSelectedItemsCount() {
        return A1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return z1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : z1.values()) {
            if (obj instanceof uq6) {
                uq6 uq6Var = (uq6) obj;
                if (!uq6Var.b && uq6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : z1.values()) {
            if (obj instanceof uq6) {
                uq6 uq6Var = (uq6) obj;
                if (uq6Var.c() && !uq6Var.b && uq6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public ArrayList<Object> getSelectedPhotosOrder() {
        return A1;
    }

    public long getStarsPrice() {
        Iterator it = z1.entrySet().iterator();
        if (it.hasNext()) {
            return ((uq6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    public final boolean h0() {
        Activity X = hl.X(getContext());
        if (X == null) {
            X = this.b.Z1.getParentActivity();
        }
        if (X != null) {
            return Build.VERSION.SDK_INT >= 33 ? (X.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && X.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true : X.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
        }
        return true;
    }

    @Override // k12
    public final int j() {
        return 1;
    }

    public final int j0() {
        s12 s12Var = this.b;
        org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
        return ((eVar instanceof cv1) && ((cv1) eVar).g4 == 5) ? eVar.getMessagesController().l4.q0.f() - ((cv1) s12Var.Z1).M6.size() : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:22|(1:24)|(1:29)|(6:31|(5:33|(1:35)|36|(1:38)|(1:40))|98|42|(1:97)|46)(1:99)|(1:96)(1:51)|52|53|54|55|(4:57|58|(2:60|61)|63)|64|65|66|67|68|69) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (dp1.t(r13) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015e, code lost:
    
        ed4.g(r0, true);
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x0127 -> B:62:0x012b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0(int i, Intent intent, String str) {
        String str2;
        String str3;
        Throwable th;
        MediaMetadataRetriever mediaMetadataRetriever;
        int i2;
        int i3;
        s12 s12Var = this.b;
        boolean z = s12Var.P1;
        org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
        if (z) {
            return;
        }
        x1 = true;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        if (i == 0) {
            PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.a);
            PhotoViewer r0 = PhotoViewer.r0();
            int i4 = s12Var.P3;
            boolean z2 = s12Var.Q3;
            r0.h = i4;
            r0.n = z2;
            Pair O0 = hl.O0(str);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(new File(str).getAbsolutePath(), options);
                i2 = options.outWidth;
                try {
                    i3 = options.outHeight;
                } catch (Exception unused) {
                    i3 = 0;
                    int i5 = i2;
                    int i6 = B1;
                    B1 = i6 - 1;
                    uq6 uq6Var = new uq6(i6, str, ((Integer) O0.first).intValue(), false, i5, i3);
                    uq6Var.m(O0);
                    uq6Var.L = true;
                    n0(uq6Var, false, true);
                    return;
                }
            } catch (Exception unused2) {
                i2 = 0;
            }
            int i52 = i2;
            int i62 = B1;
            B1 = i62 - 1;
            uq6 uq6Var2 = new uq6(i62, str, ((Integer) O0.first).intValue(), false, i52, i3);
            uq6Var2.m(O0);
            uq6Var2.L = true;
            n0(uq6Var2, false, true);
            return;
        }
        if (i == 2) {
            if (g11.a) {
                ed4.b("pic path " + str);
            }
            if (intent != null && str != null && dp1.t(str)) {
                intent = null;
            }
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    if (g11.a) {
                        ed4.b("video record uri " + data.toString());
                    }
                    str2 = hl.T0(data);
                    if (g11.a) {
                        ed4.b("resolved path = " + str2);
                    }
                    if (str2 != null) {
                    }
                }
                str2 = str;
                if (!(eVar instanceof cv1) || !((cv1) eVar).x()) {
                    hl.e(str);
                }
                str3 = null;
            } else {
                str2 = null;
                str3 = str;
            }
            String str4 = (str2 == null && str3 != null && dp1.t(str3)) ? str3 : str2;
            try {
                try {
                    try {
                        mediaMetadataRetriever = new MediaMetadataRetriever();
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
            try {
                mediaMetadataRetriever.setDataSource(str4);
                r13 = mediaMetadataRetriever.extractMetadata(9) != null ? (int) Math.ceil(Long.parseLong(r0) / 1000.0f) : 0L;
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                e = e3;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                ed4.g(e, true);
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                Bitmap q = kba.q(1, str4);
                File file = new File(zc4.A(4), "-2147483648_" + qia.p() + ".jpg");
                q.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file));
                qia.x();
                int i7 = B1;
                B1 = i7 - 1;
                uq6 uq6Var3 = new uq6(i7, str4, 0, true, q.getWidth(), q.getHeight());
                uq6Var3.E = (int) r13;
                uq6Var3.c = file.getAbsolutePath();
                n0(uq6Var3, false, true);
            } catch (Throwable th3) {
                th = th3;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                if (mediaMetadataRetriever2 == null) {
                    throw th;
                }
                try {
                    mediaMetadataRetriever2.release();
                    throw th;
                } catch (Exception e4) {
                    ed4.g(e4, true);
                    throw th;
                }
            }
            Bitmap q2 = kba.q(1, str4);
            File file2 = new File(zc4.A(4), "-2147483648_" + qia.p() + ".jpg");
            q2.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file2));
            qia.x();
            int i72 = B1;
            B1 = i72 - 1;
            uq6 uq6Var32 = new uq6(i72, str4, 0, true, q2.getWidth(), q2.getHeight());
            uq6Var32.E = (int) r13;
            uq6Var32.c = file2.getAbsolutePath();
            n0(uq6Var32, false, true);
        }
    }

    @Override // k12
    public final void l() {
        W();
        invalidate();
    }

    public final void l0(boolean z) {
        x52 x52Var;
        x52 x52Var2 = this.Q;
        if (x52Var2 == null || this.P != null) {
            return;
        }
        s12 s12Var = this.b;
        if (s12Var.J) {
            return;
        }
        x52Var2.initTexture();
        boolean u0 = u0();
        int i = 0;
        TextView textView = this.r0;
        if (u0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        boolean isEmpty = y1.isEmpty();
        TextView textView2 = this.q0;
        n52 n52Var = this.r;
        if (isEmpty) {
            textView2.setVisibility(4);
            n52Var.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            n52Var.setVisibility(0);
        }
        if (s12Var.V0().w && isFocusable()) {
            s12Var.V0().d();
        }
        g8d g8dVar = this.m0;
        g8dVar.setVisibility(0);
        g8dVar.setAlpha(0.0f);
        zc zcVar = this.k0;
        zcVar.setVisibility(0);
        zcVar.setTag(null);
        int[] iArr = this.g0;
        iArr[0] = 0;
        int i2 = this.L0;
        iArr[1] = i2;
        int M = hl.M(2.0f) + (i2 << 1);
        byte b = 2;
        iArr[2] = M;
        this.q1 = 0.0f;
        this.p1 = true;
        x52 x52Var3 = this.Q;
        if (x52Var3 != null) {
            x52Var3.setFpsLimit(-1);
        }
        hl.u1(this);
        hl.j3(s12Var, false);
        setAlertKeepScreenOn(true);
        n52 n52Var2 = this.F;
        ImageView[] imageViewArr = this.T;
        if (z) {
            setCameraOpenProgress(0.0f);
            this.e0 = true;
            if (n52Var2 != null) {
                n52Var2.invalidate();
            }
            this.k1.d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(zcVar, (Property<zc, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(n52Var, (Property<n52, Float>) property, 1.0f));
            int i3 = 0;
            while (true) {
                if (i3 >= 2) {
                    break;
                }
                if (imageViewArr[i3].getVisibility() == 0) {
                    arrayList.add(ObjectAnimator.ofFloat(imageViewArr[i3], (Property<ImageView, Float>) property, 1.0f));
                    break;
                }
                i3++;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            animatorSet.setDuration(350L);
            animatorSet.setInterpolator(v43.f);
            animatorSet.addListener(new m52(this, b));
            animatorSet.start();
        } else {
            setCameraOpenProgress(1.0f);
            zcVar.setAlpha(1.0f);
            textView2.setAlpha(1.0f);
            n52Var.setAlpha(1.0f);
            while (true) {
                if (i >= 2) {
                    break;
                }
                if (imageViewArr[i].getVisibility() == 0) {
                    imageViewArr[i].setAlpha(1.0f);
                    break;
                }
                i++;
            }
            s12Var.W3.m0();
            x52 x52Var4 = this.Q;
            if (x52Var4 != null) {
                x52Var4.setSystemUiVisibility(1028);
            }
        }
        this.c0 = true;
        x52 x52Var5 = this.Q;
        if (x52Var5 != null) {
            x52Var5.setImportantForAccessibility(2);
        }
        n52Var2.setImportantForAccessibility(4);
        n52Var2.invalidate();
        if (oa6.e(360928) || (x52Var = this.Q) == null || !x52Var.isInited()) {
            return;
        }
        this.Q.showTexture(true, z);
    }

    @Override // k12
    public final void m(float f) {
        this.b1 = f;
        W();
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.invalidateOutline();
            this.Q.invalidate();
        }
        invalidate();
    }

    public final void m0() {
        if (qia.v0) {
            l0(true);
            return;
        }
        s12 s12Var = this.b;
        q12 q12Var = s12Var.W3;
        if (q12Var != null) {
            q12Var.H0(0, false, true, 0, 0, 0L, s12Var.b1(), false, 0L);
        }
    }

    public final void n0(uq6 uq6Var, boolean z, boolean z2) {
        int i;
        cv1 cv1Var;
        cv1 cv1Var2;
        int i2;
        List<Object> list;
        ArrayList arrayList = y1;
        s12 s12Var = this.b;
        if (uq6Var != null) {
            int i3 = uq6Var.C;
            arrayList.add(uq6Var);
            z1.put(Integer.valueOf(i3), uq6Var);
            A1.add(Integer.valueOf(i3));
            s12Var.G1(0);
            this.H.f();
            this.w.f();
            if (!z2 && arrayList.size() > 1) {
                C0(false);
                if (this.Q != null) {
                    this.m0.b(false, 0.0f);
                    this.C0 = 0.0f;
                    this.Q.setZoom(0.0f);
                    CameraController.getInstance().startPreview(this.Q.getCameraSessionObject());
                    return;
                }
                return;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.u0 = true;
        org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
        org.telegram.ui.ActionBar.e eVar2 = s12Var.Z1;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        if (eVar != null) {
            PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.a);
            PhotoViewer.r0().U1(s12Var);
            PhotoViewer r0 = PhotoViewer.r0();
            int i4 = s12Var.P3;
            boolean z3 = s12Var.Q3;
            r0.h = i4;
            r0.n = z3;
            if (s12Var.z1 && s12Var.A1) {
                cv1Var = (cv1) eVar2;
                i = 11;
            } else {
                if (s12Var.N2 != 0) {
                    i = 1;
                } else if (eVar2 instanceof cv1) {
                    cv1Var = (cv1) eVar2;
                    i = 2;
                } else {
                    i = 5;
                }
                cv1Var = null;
            }
            boolean z4 = s12Var.B1;
            if (z4) {
                i = 13;
                cv1Var2 = null;
            } else {
                cv1Var2 = cv1Var;
            }
            int i5 = i;
            if (s12Var.N2 != 0 || z4) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(uq6Var);
                i2 = 0;
                list = arrayList2;
            } else {
                List<Object> allPhotosArray = getAllPhotosArray();
                i2 = arrayList.size() - 1;
                list = allPhotosArray;
            }
            List<Object> list2 = list;
            aq5 aq5Var = s12Var.K1;
            if (aq5Var != null && uq6Var != null) {
                aq5Var.e = uq6Var.b;
            }
            PhotoViewer.r0().o1(list2, i2, i5, false, new o52(this, z), cv1Var2);
            PhotoViewer.r0().G1(s12Var.K1);
            if (s12Var.A1) {
                PhotoViewer.r0().U(null, null, false, s12Var.D1);
                PhotoViewer.r0().u1();
            }
        }
    }

    @Override // k12
    public final boolean o(MotionEvent motionEvent) {
        x52 x52Var;
        if (!this.e0) {
            if (this.c0 && motionEvent != null) {
                boolean z = this.H0;
                g8d g8dVar = this.m0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.F0;
                    g8dVar.getHitRect(rect);
                    if (g8dVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        if (!this.t0 && !this.J0) {
                            if (motionEvent.getPointerCount() == 2) {
                                this.B0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                this.D0 = true;
                            } else {
                                this.I0 = true;
                                this.G0 = motionEvent.getY();
                                this.D0 = false;
                            }
                            this.E0 = false;
                            this.H0 = true;
                            return true;
                        }
                    }
                } else if (this.H0) {
                    int actionMasked = motionEvent.getActionMasked();
                    n52 n52Var = this.r;
                    TextView textView = this.q0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.T;
                    zc zcVar = this.k0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.D0 && motionEvent.getPointerCount() == 2 && !this.J0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (this.E0) {
                                if (this.Q != null) {
                                    float M = (hypot - this.B0) / hl.M(100.0f);
                                    this.B0 = hypot;
                                    float f2 = this.C0 + M;
                                    this.C0 = f2;
                                    if (f2 < 0.0f) {
                                        this.C0 = 0.0f;
                                        f = 0.0f;
                                    } else if (f2 > 1.0f) {
                                        this.C0 = 1.0f;
                                    } else {
                                        f = f2;
                                    }
                                    g8dVar.b(false, f);
                                    this.b.b.invalidate();
                                    this.Q.setZoom(this.C0);
                                    x0(true);
                                    return true;
                                }
                            } else if (Math.abs(hypot - this.B0) >= hl.a1(false, 0.4f)) {
                                this.B0 = hypot;
                                this.E0 = true;
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f3 = y - this.G0;
                            if (this.I0) {
                                if (Math.abs(f3) > hl.a1(false, 0.4f)) {
                                    this.I0 = false;
                                    this.J0 = true;
                                    return true;
                                }
                            } else if (this.J0 && (x52Var = this.Q) != null) {
                                x52Var.setTranslationY(x52Var.getTranslationY() + f3);
                                this.G0 = y;
                                g8dVar.setTag(null);
                                Runnable runnable = this.o0;
                                if (runnable != null) {
                                    hl.r(runnable);
                                    this.o0 = null;
                                }
                                if (zcVar.getTag() == null) {
                                    zcVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(zcVar, (Property<zc, Float>) property, 0.0f), ObjectAnimator.ofFloat(g8dVar, (Property<g8d, Float>) property, 0.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(n52Var, (Property<n52, Float>) property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(v43.f);
                                    animatorSet.start();
                                    return true;
                                }
                            }
                        }
                    } else if (motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 6) {
                        this.H0 = false;
                        this.D0 = false;
                        if (this.J0) {
                            this.J0 = false;
                            x52 x52Var2 = this.Q;
                            if (x52Var2 != null) {
                                if (Math.abs(x52Var2.getTranslationY()) > this.Q.getMeasuredHeight() / 6.0f) {
                                    c0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.Q, (Property<x52, Float>) View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(zcVar, (Property<zc, Float>) property, 1.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(n52Var, (Property<n52, Float>) property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.j0);
                                animatorSet2.start();
                                zcVar.setTag(null);
                                return true;
                            }
                        } else {
                            x52 x52Var3 = this.Q;
                            if (x52Var3 != null && !this.E0) {
                                x52Var3.getLocationOnScreen(this.W);
                                this.Q.focusToPoint((int) (motionEvent.getRawX() - r5[0]), (int) (motionEvent.getRawY() - r5[1]));
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void o0() {
        try {
            if (this.Q != null) {
                CameraController.getInstance().stopPreview(this.Q.getCameraSessionObject());
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.T0 != i5) {
            this.T0 = i5;
            b62 b62Var = this.H;
            if (b62Var != null) {
                b62Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        W();
    }

    @Override // k12
    public final void p() {
        lq7.e().n(this, lq7.o4);
        rv4.a().c(this.a1);
        hl.r(this.Z0);
        this.Y0 = null;
    }

    public final void p0() {
        if (this.b.P1) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.T[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(v43.f).start();
        }
        ViewPropertyAnimator duration = this.s0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        v43 v43Var = v43.f;
        duration.setInterpolator(v43Var).start();
        this.r0.animate().alpha(1.0f).setDuration(150L).setInterpolator(v43Var).start();
        hl.S3(this.S, false);
        hl.r(this.i0);
        this.i0 = null;
        hl.L3(hl.X(getContext()));
    }

    @Override // k12
    public final boolean q() {
        if (this.e0) {
            return true;
        }
        if (this.c0) {
            c0(true);
            return true;
        }
        g0(true);
        return false;
    }

    public final void q0() {
        try {
            V(false);
            if (this.Q != null) {
                CameraController.getInstance().startPreview(this.Q.getCameraSessionObject());
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // k12
    public final void r(int i) {
        g0((i == 0 || i == 2) ? false : true);
    }

    public final void r0() {
        if (this.d0) {
            try {
                Bitmap bitmap = this.Q.getTextureView().getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), this.Q.getMatrix(), true);
                    bitmap.recycle();
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 80, (int) (createBitmap.getHeight() / (createBitmap.getWidth() / 80.0f)), true);
                    if (createScaledBitmap != null) {
                        if (createScaledBitmap != createBitmap) {
                            createBitmap.recycle();
                        }
                        Utilities.blurBitmap(createScaledBitmap, 7);
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(org.telegram.messenger.a.h(), "cthumb.jpg"));
                        createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        createScaledBitmap.recycle();
                        fileOutputStream.close();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.S0) {
            return;
        }
        super.requestLayout();
    }

    public void setCameraOpenProgress(float f) {
        int i;
        int i2;
        if (this.Q == null) {
            return;
        }
        this.f0 = f;
        int[] iArr = this.g0;
        float f2 = iArr[1];
        float f3 = iArr[2];
        int i3 = hl.q.x;
        s12 s12Var = this.b;
        float width = s12Var.c.getWidth();
        float height = s12Var.c.getHeight();
        float[] fArr = this.V;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.q1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
        float textureHeight = this.Q.getTextureHeight(f2, f3) / this.Q.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.p1;
        x52 x52Var = this.Q;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            x52Var.getTextureView().setScaleX(f10);
            this.Q.getTextureView().setScaleY(f10);
            float f11 = f4 * f9;
            this.Q.setTranslationX(((0.0f * f) + f11) - (((1.0f - ((f8 * f9) + f)) * width) / 2.0f));
            float f12 = f5 * f9;
            this.Q.setTranslationY(((f6 * f) + f12) - (((1.0f - ((f7 * f9) + f)) * height) / 2.0f));
            this.r1 = f12 - this.Q.getTranslationY();
            this.s1 = (height * f) + (((f5 + f3) * f9) - this.Q.getTranslationY());
            this.u1 = f11 - this.Q.getTranslationX();
            this.t1 = (width * f) + (((f4 + f2) * f9) - this.Q.getTranslationX());
        } else {
            i = (int) f2;
            i2 = (int) f3;
            x52Var.getTextureView().setScaleX(1.0f);
            this.Q.getTextureView().setScaleY(1.0f);
            this.r1 = 0.0f;
            this.s1 = height;
            this.u1 = 0.0f;
            this.t1 = width;
            this.Q.setTranslationX(f4);
            this.Q.setTranslationY(f5);
        }
        if (layoutParams.width != i || layoutParams.height != i2) {
            layoutParams.width = i;
            layoutParams.height = i2;
            this.Q.requestLayout();
        }
        this.Q.invalidateOutline();
        this.Q.invalidate();
    }

    public void setCheckCameraWhenShown(boolean z) {
        this.v0 = z;
    }

    public void setIncludeVideosInGallery(boolean z) {
        this.z0 = z;
    }

    public void setStarsPrice(long j) {
        HashMap hashMap = z1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                uq6 uq6Var = (uq6) ((Map.Entry) it.next()).getValue();
                uq6Var.N = j;
                uq6Var.M = j > 0;
                uq6Var.R = false;
            }
        }
        E(getSelectedItemsCount());
        if (Y(false)) {
            B0();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        s12 s12Var = this.b;
        if (s12Var.B0 == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            n52 n52Var = this.F;
            int childCount = n52Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = n52Var.getChildAt(i);
                if (childAt instanceof ib8) {
                    ib8 ib8Var = (ib8) childAt;
                    float f3 = 1.0f + f2;
                    ib8Var.getCheckBox().setScaleX(f3);
                    ib8Var.getCheckBox().setScaleY(f3);
                }
            }
        }
        super.setTranslationY(f);
        s12Var.b.invalidate();
        invalidate();
    }

    @Override // k12
    public final void t() {
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.setVisibility(8);
        }
        for (Map.Entry entry : z1.entrySet()) {
            if (entry.getValue() instanceof uq6) {
                ((uq6) entry.getValue()).getClass();
            }
        }
        this.H.f();
    }

    public final void t0(int i, final boolean z) {
        PhotoViewer r0 = PhotoViewer.r0();
        if (i == -1) {
            i = r0.O4;
        }
        AbstractList abstractList = r0.g7;
        if (abstractList == null || abstractList.isEmpty() || i >= abstractList.size() || !(abstractList.get(i) instanceof uq6) || !((uq6) abstractList.get(i)).M) {
            return;
        }
        final uq6 uq6Var = (uq6) abstractList.get(i);
        this.F.N(new yt2() { // from class: h52
            @Override // yt2
            public final void accept(Object obj) {
                View view = (View) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.x1;
                if (view instanceof ib8) {
                    ib8 ib8Var = (ib8) view;
                    if (ib8Var.getPhotoEntry() == uq6Var) {
                        ib8Var.c(z, Float.valueOf(250.0f));
                        ib8Var.f(ChatAttachAlertPhotoLayout.this.getStarsPrice(), ChatAttachAlertPhotoLayout.z1.size() > 1);
                    }
                }
            }
        });
    }

    @Override // k12
    public final void u() {
        byte b = 1;
        this.O = true;
        n52 n52Var = this.F;
        int childCount = n52Var.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            if (n52Var.getChildAt(i) instanceof cb8) {
                r0();
                break;
            } else {
                this.R.i();
                i++;
            }
        }
        ViewPropertyAnimator viewPropertyAnimator = this.v1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator withEndAction = this.y.animate().alpha(0.0f).setDuration(150L).setInterpolator(v43.j).withEndAction(new e52(this, b));
        this.v1 = withEndAction;
        withEndAction.start();
        o0();
    }

    public final boolean u0() {
        if (this.z0) {
            return true;
        }
        s12 s12Var = this.b;
        if (s12Var.z1) {
            return false;
        }
        return (s12Var.Z1 instanceof cv1) || s12Var.Q2 || s12Var.N2 == 2;
    }

    @Override // k12
    public final void v(float f) {
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.setAlpha(f);
            if (f != 0.0f && this.Q.getVisibility() != 0) {
                this.Q.setVisibility(0);
            } else {
                if (f != 0.0f || this.Q.getVisibility() == 4) {
                    return;
                }
                this.Q.setVisibility(4);
            }
        }
    }

    public final void v0(qb0 qb0Var, TLRPC.VideoSize videoSize, long j) {
        s12 s12Var = this.b;
        ob0 ob0Var = new ob0(s12Var.O1, s12Var.K1);
        aq5 aq5Var = s12Var.K1;
        ob0Var.R = aq5Var == null || aq5Var.c != 2;
        s12Var.Z1.presentFragment(ob0Var);
        if (qb0Var != null) {
            ob0Var.p0(qb0Var);
        }
        if (videoSize != null) {
            ob0Var.q0(videoSize);
        }
        if (j != 0) {
            ob0Var.o0(j);
        }
        ob0Var.J = new i01((Object) this, (Object) ob0Var, (byte) 25);
    }

    @Override // k12
    public final void w(int i) {
        TLRPC.Chat T0;
        boolean z;
        boolean z2;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        s12 s12Var = this.b;
        if (i == 8) {
            s12Var.r1(!s12Var.W1, true);
            this.i1.a(!s12Var.W1, true);
            return;
        }
        if ((i == 0 || i == 1) && s12Var.P3 > 0 && A1.size() > 1 && (T0 = s12Var.T0()) != null && !gd2.N(T0) && T0.slowmode_enabled) {
            jj.L(getContext(), xd6.M0(2131745030, null), xd6.M0(2131745022, null), null, null, this.a).o();
            return;
        }
        trb trbVar = this.a;
        HashMap hashMap = z1;
        final byte b = 0;
        if (i == 0) {
            a77 a77Var = s12Var.E3;
            org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
            if (a77Var == null && (eVar instanceof cv1) && ((cv1) eVar).V7()) {
                jj.J(getContext(), ((cv1) eVar).a(), new a52(this, b), trbVar);
                return;
            } else {
                jj.X(s12Var.G3, s12Var.W0(), s12Var.S0() + hashMap.size(), new ngc(this) { // from class: b52
                    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                    {
                        this.b = this;
                    }

                    @Override // ngc
                    public final void a(Object obj) {
                        byte b2 = b;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                        Long l = (Long) obj;
                        switch (b2) {
                            case 0:
                                boolean z3 = ChatAttachAlertPhotoLayout.x1;
                                s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                                s12Var2.F0();
                                s12Var2.W3.H0(7, false, true, 0, 0, 0L, s12Var2.b1(), false, l.longValue());
                                break;
                            default:
                                boolean z4 = ChatAttachAlertPhotoLayout.x1;
                                s12 s12Var3 = chatAttachAlertPhotoLayout.b;
                                s12Var3.F0();
                                s12Var3.W3.H0(4, true, true, 0, 0, 0L, s12Var3.b1(), false, l.longValue());
                                break;
                        }
                    }
                });
                return;
            }
        }
        if (i == 1) {
            a77 a77Var2 = s12Var.E3;
            org.telegram.ui.ActionBar.e eVar2 = s12Var.Z1;
            if (a77Var2 == null && (eVar2 instanceof cv1) && ((cv1) eVar2).V7()) {
                jj.J(getContext(), ((cv1) eVar2).a(), new a52(this, c4 == true ? 1 : 0), trbVar);
                return;
            }
            int i2 = s12Var.G3;
            long W0 = s12Var.W0();
            int S0 = s12Var.S0() + hashMap.size();
            final char c5 = c3 == true ? 1 : 0;
            jj.X(i2, W0, S0, new ngc(this) { // from class: b52
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // ngc
                public final void a(Object obj) {
                    byte b2 = c5;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    Long l = (Long) obj;
                    switch (b2) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.x1;
                            s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                            s12Var2.F0();
                            s12Var2.W3.H0(7, false, true, 0, 0, 0L, s12Var2.b1(), false, l.longValue());
                            break;
                        default:
                            boolean z4 = ChatAttachAlertPhotoLayout.x1;
                            s12 s12Var3 = chatAttachAlertPhotoLayout.b;
                            s12Var3.F0();
                            s12Var3.W3.H0(4, true, true, 0, 0, 0L, s12Var3.b1(), false, l.longValue());
                            break;
                    }
                }
            });
            return;
        }
        b62 b62Var = this.H;
        n52 n52Var = this.F;
        if (i == 3) {
            j62 j62Var = s12Var.k2;
            if (j62Var != null) {
                j62Var.O();
            }
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((uq6) ((Map.Entry) it.next()).getValue()).M) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            final boolean z3 = !z2;
            hl.e3(new Runnable(this) { // from class: c52
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z4 = z3;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    switch (b2) {
                        case 0:
                            boolean z5 = ChatAttachAlertPhotoLayout.x1;
                            s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                            a8 a8Var = chatAttachAlertPhotoLayout.d1;
                            a8Var.setText(xd6.M0(z4 ? 2131751387 : 2131751111, null));
                            if (!z4) {
                                a8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                s12Var2.X2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    s12Var2.X2.S(6);
                                    break;
                                }
                            } else {
                                a8Var.setIcon(R.drawable.msg_spoiler_off);
                                s12Var2.X2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    s12Var2.X2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.x1;
                            a8 a8Var2 = chatAttachAlertPhotoLayout.f1;
                            a8Var2.setText(xd6.M0(z4 ? 2131745340 : 2131745341, null));
                            if (!z4) {
                                a8Var2.setIcon(R.drawable.menu_quality_hd);
                                break;
                            } else {
                                a8Var2.setIcon(R.drawable.menu_quality_sd);
                                break;
                            }
                    }
                }
            }, 200L);
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : hashMap.entrySet()) {
                if (entry.getValue() instanceof uq6) {
                    uq6 uq6Var = (uq6) entry.getValue();
                    uq6Var.M = z3;
                    uq6Var.R = false;
                    arrayList.add(Integer.valueOf(uq6Var.C));
                }
            }
            n52Var.N(new d52(b, arrayList, z3));
            if (s12Var.v2 != this) {
                b62Var.f();
            }
            j62 j62Var2 = s12Var.k2;
            if (j62Var2 != null) {
                j62Var2.w.invalidate();
                return;
            }
            return;
        }
        if (i == 2) {
            j62 j62Var3 = s12Var.k2;
            if (j62Var3 != null) {
                j62Var3.O();
            }
            Iterator it2 = hashMap.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((uq6) ((Map.Entry) it2.next()).getValue()).c()) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            final boolean z4 = !z;
            final char c6 = c2 == true ? 1 : 0;
            hl.e3(new Runnable(this) { // from class: c52
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = c6;
                    boolean z42 = z4;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    switch (b2) {
                        case 0:
                            boolean z5 = ChatAttachAlertPhotoLayout.x1;
                            s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                            a8 a8Var = chatAttachAlertPhotoLayout.d1;
                            a8Var.setText(xd6.M0(z42 ? 2131751387 : 2131751111, null));
                            if (!z42) {
                                a8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                s12Var2.X2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    s12Var2.X2.S(6);
                                    break;
                                }
                            } else {
                                a8Var.setIcon(R.drawable.msg_spoiler_off);
                                s12Var2.X2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    s12Var2.X2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.x1;
                            a8 a8Var2 = chatAttachAlertPhotoLayout.f1;
                            a8Var2.setText(xd6.M0(z42 ? 2131745340 : 2131745341, null));
                            if (!z42) {
                                a8Var2.setIcon(R.drawable.menu_quality_hd);
                                break;
                            } else {
                                a8Var2.setIcon(R.drawable.menu_quality_sd);
                                break;
                            }
                    }
                }
            }, 200L);
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry2 : hashMap.entrySet()) {
                if (entry2.getValue() instanceof uq6) {
                    uq6 uq6Var2 = (uq6) entry2.getValue();
                    uq6Var2.z = Boolean.valueOf(z4);
                    uq6Var2.R = false;
                    arrayList2.add(Integer.valueOf(uq6Var2.C));
                }
            }
            n52Var.N(new d52(c == true ? 1 : 0, arrayList2, z4));
            if (s12Var.v2 != this) {
                b62Var.f();
            }
            j62 j62Var4 = s12Var.k2;
            if (j62Var4 != null) {
                j62Var4.w.invalidate();
                return;
            }
            return;
        }
        if (i != 4) {
            if (i == 7) {
                s12Var.K1(s12Var.v2 != s12Var.k2);
                return;
            }
            if (i == 9) {
                h3b.j1(getContext(), getStarsPrice(), true, new c(this, (byte) 28), this.a);
                return;
            }
            if (i >= 10) {
                lu4 lu4Var = (lu4) this.W0.get(i - 10);
                this.U0 = lu4Var;
                lu4 lu4Var2 = this.V0;
                TextView textView = this.y;
                if (lu4Var == lu4Var2) {
                    textView.setText(xd6.M0(2131752195, null));
                } else {
                    textView.setText(lu4Var.c);
                }
                b62Var.f();
                this.w.f();
                this.G.g1(0, -(n52Var.getPaddingTop() - getTopScrollOffset()));
                return;
            }
            return;
        }
        try {
            if (u0()) {
                Intent intent = new Intent();
                intent.setType("video/*");
                intent.setAction("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
                Intent intent2 = new Intent("android.intent.action.PICK");
                intent2.setType("image/*");
                Intent createChooser = Intent.createChooser(intent2, null);
                createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
                byte b2 = s12Var.N2;
                org.telegram.ui.ActionBar.e eVar3 = s12Var.Z1;
                if (b2 != 0) {
                    eVar3.startActivityForResult(createChooser, 14);
                } else {
                    eVar3.startActivityForResult(createChooser, 1);
                }
            } else {
                Intent intent3 = new Intent("android.intent.action.PICK");
                intent3.setType("image/*");
                byte b3 = s12Var.N2;
                org.telegram.ui.ActionBar.e eVar4 = s12Var.Z1;
                if (b3 != 0) {
                    eVar4.startActivityForResult(intent3, 14);
                } else {
                    eVar4.startActivityForResult(intent3, 1);
                }
            }
            s12Var.a(true);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void w0() {
        s12 s12Var = this.b;
        if (!s12Var.c4 && this.w0 && CameraView.isCameraAllowed()) {
            if (this.Q == null) {
                boolean z = !oa6.e(360928);
                Context context = getContext();
                Boolean bool = this.p0;
                x52 x52Var = new x52(this, context, bool != null ? bool.booleanValue() : s12Var.R3, z);
                this.Q = x52Var;
                org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
                x52Var.setRecordFile(hl.t0((eVar instanceof cv1) && ((cv1) eVar).x()));
                this.Q.setFocusable(true);
                this.Q.setFpsLimit(30);
                this.Q.setOutlineProvider(new dl0(this, (byte) 4));
                this.Q.setClipToOutline(true);
                this.Q.setContentDescription(xd6.M0(2131754847, null));
                ex0 ex0Var = s12Var.c;
                x52 x52Var2 = this.Q;
                int i = this.L0;
                ex0Var.addView(x52Var2, 1, new FrameLayout.LayoutParams(i, i));
                this.Q.setDelegate(new r52(this));
                this.Q.setAlpha(this.w0 ? 1.0f : 0.2f);
                this.Q.setEnabled(this.w0);
                if (this.O) {
                    this.Q.setVisibility(8);
                }
                if (!this.c0) {
                    W();
                }
                n52 n52Var = this.F;
                if (n52Var != null) {
                    n52Var.invalidate();
                }
                invalidate();
            }
            g8d g8dVar = this.m0;
            if (g8dVar != null) {
                g8dVar.b(false, 0.0f);
                this.C0 = 0.0f;
            }
            if (this.c0) {
                return;
            }
            this.Q.setTranslationX(this.V[0]);
        }
    }

    @Override // k12
    public final void x() {
        s12 s12Var = this.b;
        V(s12Var != null && (s12Var.Z1 instanceof cv1));
    }

    public final void x0(boolean z) {
        g8d g8dVar = this.m0;
        if (g8dVar.getTag() != null && z) {
            Runnable runnable = this.o0;
            if (runnable != null) {
                hl.r(runnable);
            }
            e52 e52Var = new e52(this, (byte) 2);
            this.o0 = e52Var;
            hl.e3(e52Var, 2000L);
            return;
        }
        if (g8dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.n0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            byte b = 1;
            g8dVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.n0 = animatorSet2;
            animatorSet2.setDuration(180L);
            this.n0.playTogether(ObjectAnimator.ofFloat(g8dVar, (Property<g8d, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.n0.addListener(new m52(this, b));
            this.n0.start();
            if (z) {
                e52 e52Var2 = new e52(this, (byte) 3);
                this.o0 = e52Var2;
                hl.e3(e52Var2, 2000L);
            }
        }
    }

    public final void y0() {
        List list;
        s52 s52Var = this.x;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = s52Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.w0) {
            if (this.X0 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean u0 = u0();
                nv4 nv4Var = this.X0;
                list = u0 ? nv4Var.h : nv4Var.i;
            }
            ArrayList arrayList = new ArrayList(list);
            this.W0 = arrayList;
            Collections.sort(arrayList, new kz0(list, (byte) 2));
        } else {
            this.W0 = new ArrayList();
        }
        boolean isEmpty = this.W0.isEmpty();
        TextView textView = this.y;
        if (isEmpty) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.E, (Drawable) null);
        int size = this.W0.size();
        for (int i = 0; i < size; i++) {
            lu4 lu4Var = (lu4) this.W0.get(i);
            lc lcVar = new lc(getContext(), C1.M(lu4Var.d), lu4Var.c, lu4Var.e.length, this.a);
            s52Var.getPopupLayout().addView(lcVar);
            lcVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
        }
    }

    @Override // k12
    public final void z(int i, boolean z) {
        W();
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.invalidateOutline();
            this.Q.invalidate();
        }
    }

    public final void z0() {
        n52 n52Var = this.F;
        if (n52Var != null) {
            for (int i = 0; i < n52Var.getChildCount(); i++) {
                View childAt = n52Var.getChildAt(i);
                if (childAt instanceof ib8) {
                    ((ib8) childAt).a.invalidate();
                }
            }
        }
    }
}
