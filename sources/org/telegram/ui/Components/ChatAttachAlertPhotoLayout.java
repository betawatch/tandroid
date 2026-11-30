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
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class ChatAttachAlertPhotoLayout extends k12 implements ap7 {
    public static boolean t1;
    public static final ArrayList u1 = new ArrayList();
    public static final HashMap v1 = new HashMap();
    public static final ArrayList w1 = new ArrayList();
    public static int x1 = -1;
    public boolean A0;
    public float B0;
    public float C0;
    public boolean D0;
    public final Drawable E;
    public boolean E0;
    public final o52 F;
    public final Rect F0;
    public final ar0 G;
    public float G0;
    public final a62 H;
    public boolean H0;
    public final k34 I;
    public boolean I0;
    public final ra9 J;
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
    public hp6 U0;
    public final float[] V;
    public hp6 V0;
    public final int[] W;
    public ArrayList W0;
    public float X0;
    public boolean Y0;
    public final a8 Z0;
    public float a0;
    public final a8 a1;
    public float b0;
    public final a8 b1;
    public boolean c0;
    public final a8 c1;
    public boolean d0;
    public final a8 d1;
    public boolean e0;
    public final y67 e1;
    public float f0;
    public final boolean f1;
    public final int[] g0;
    public final on g1;
    public int h0;
    public boolean h1;
    public l52 i0;
    public final r52 i1;
    public final DecelerateInterpolator j0;
    public final ah j1;
    public final yc k0;
    public rp6 k1;
    public final ShutterButton l0;
    public boolean l1;
    public final o6d m0;
    public float m1;
    public final boolean n;
    public AnimatorSet n0;
    public float n1;
    public Runnable o0;
    public float o1;
    public Boolean p0;
    public float p1;
    public final TextView q0;
    public float q1;
    public final o52 r;
    public final TextView r0;
    public ViewPropertyAnimator r1;
    public final zr s;
    public final ImageView s0;
    public int s1;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public final a62 w;
    public boolean w0;
    public final s52 x;
    public boolean x0;
    public final TextView y;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatAttachAlertPhotoLayout(s12 s12Var, Context context, boolean z, boolean z2, kqb kqbVar) {
        super(s12Var, kqbVar, context);
        final byte b = 2;
        this.T = new ImageView[2];
        this.V = new float[2];
        this.W = new int[2];
        byte b2 = 5;
        this.g0 = new int[5];
        this.j0 = new DecelerateInterpolator(1.5f);
        this.p0 = null;
        this.F0 = new Rect();
        int M = gl.M(80.0f);
        this.L0 = M;
        this.M0 = M;
        byte b3 = 3;
        this.N0 = (byte) 3;
        final byte b4 = 1;
        this.Y0 = true;
        this.g1 = new on(null);
        this.i1 = new r52(this);
        this.f1 = z;
        this.n = z2;
        ep7.e().b(this, ep7.r2);
        ep7.e().b(this, ep7.o4);
        ex0 ex0Var = s12Var.c;
        s12 s12Var2 = this.b;
        byte b5 = 0;
        this.h1 = s12Var2.N2 != 0;
        s52 s52Var = new s52(this, context, s12Var2.U2.u(), kqbVar, (byte) 0);
        this.x = s52Var;
        s52Var.setSubMenuOpenSide(1);
        FrameLayout.LayoutParams d = que.d(-2, -1.0f, 51, 60.0f, 0.0f, 40.0f, 0.0f);
        d.topMargin = gl.m;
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
                byte b6 = b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b7 = 0;
                switch (b6) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.t1;
                        if (!chatAttachAlertPhotoLayout.t0 && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.isInited()) {
                            chatAttachAlertPhotoLayout.d0 = false;
                            chatAttachAlertPhotoLayout.Q.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new n52(chatAttachAlertPhotoLayout, b7));
                            duration.start();
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = ChatAttachAlertPhotoLayout.t1;
                        if (!chatAttachAlertPhotoLayout.U && (x52Var2 = chatAttachAlertPhotoLayout.Q) != null && x52Var2.isInited() && chatAttachAlertPhotoLayout.c0) {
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
                                ChatAttachAlertPhotoLayout.q0(imageView, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, gl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, -gl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(t43.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView));
                                animatorSet.start();
                                break;
                            }
                        }
                        break;
                    case 2:
                        boolean z5 = ChatAttachAlertPhotoLayout.t1;
                        chatAttachAlertPhotoLayout.x.U(null, null);
                        break;
                    default:
                        boolean z6 = ChatAttachAlertPhotoLayout.t1;
                        if (chatAttachAlertPhotoLayout.Q != null) {
                            chatAttachAlertPhotoLayout.l0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.Q.getCameraSessionObject());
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
        int i = pqb.j5;
        nrb.X(textView, i, kqbVar);
        textView.setText(sc6.M0(2131752195, null));
        textView.setTypeface(gl.o());
        Drawable e = b00.e(context, R.drawable.ic_arrow_drop_down);
        this.E = e;
        nrb.x(this, e, i, kqbVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, gl.M(10.0f), 0);
        s52Var.addView(textView, que.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        U(false);
        y67 y67Var = new y67(context, R.raw.position_below, sc6.M0(2131752533, null), R.raw.position_above, sc6.M0(2131752532, null), kqbVar);
        this.e1 = y67Var;
        y67Var.a(!this.b.W1, false);
        this.d1 = this.b.X2.e(7, R.drawable.msg_view_file, sc6.M0(2131753942, null));
        this.b.X2.a(5);
        this.b.X2.e(4, R.drawable.msg_openin, sc6.M0(2131747515, null));
        this.a1 = this.b.X2.e(1, R.drawable.msg_filehq, sc6.M0(2131745305, null));
        this.b.X2.e(0, R.drawable.msg_ungroup, sc6.M0(2131745304, null));
        this.b.X2.a(6);
        this.Z0 = this.b.X2.e(3, R.drawable.msg_spoiler, sc6.M0(2131751111, null));
        this.b1 = this.b.X2.e(2, R.drawable.menu_quality_hd, sc6.M0(2131745341, null));
        r7 r7Var = this.b.X2;
        r7Var.q();
        y67Var.setMinimumWidth(gl.M(196.0f));
        y67Var.setTag(8);
        r7Var.b.addView(y67Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) y67Var.getLayoutParams();
        if (sc6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = gl.M(48.0f);
        y67Var.setLayoutParams(layoutParams);
        y67Var.setOnClickListener(new s6(r7Var, b3));
        this.c1 = this.b.X2.e(9, R.drawable.menu_feature_paid, sc6.M0(2131747449, null));
        this.b.X2.setFitSubItems(true);
        o52 o52Var = new o52(this, context, kqbVar, b4);
        this.F = o52Var;
        o52Var.setFastScrollEnabled(1);
        o52Var.setFastScrollVisible(true);
        o52Var.getFastScroll().setAlpha(0.0f);
        o52Var.getFastScroll().a = false;
        o52Var.getFastScroll().i0 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
        a62 a62Var = new a62(this, context, z2);
        this.H = a62Var;
        o52Var.setAdapter(a62Var);
        ea9 b6 = o52Var.getRecycledViewPool().b(0);
        b6.b = (byte) 64;
        ArrayList arrayList = b6.a;
        while (arrayList.size() > 64) {
            me4.v(1, arrayList);
        }
        o52 o52Var2 = this.F;
        y52 y52Var = new y52(this, o52Var2);
        this.R = y52Var;
        o52Var2.i(y52Var);
        a62 a62Var2 = this.H;
        for (int i2 = 0; i2 < 8; i2++) {
            a62Var2.h.add(a62Var2.L());
        }
        a62Var2.getClass();
        this.F.setClipToPadding(false);
        this.F.setItemAnimator(null);
        this.F.setLayoutAnimation(null);
        this.F.setVerticalScrollBarEnabled(false);
        nrb.H(this.F, pqb.A5, kqbVar);
        addView(this.F, que.d(-1, -1.0f, ep7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.F.setOnScrollListener(new t52(this, b5));
        ar0 ar0Var = new ar0(this, this.L0, b);
        this.G = ar0Var;
        ar0Var.O = new cr1(this, b);
        this.F.setLayoutManager(ar0Var);
        o52 o52Var3 = this.F;
        ah ahVar = new ah(this, z2, kqbVar, b2);
        this.j1 = ahVar;
        o52Var3.setOnItemClickListener(ahVar);
        this.F.setOnItemLongClickListener(new a52(this, b));
        ra9 ra9Var = new ra9(new kp9((Object) this, (byte) 19));
        this.J = ra9Var;
        this.F.F.add(ra9Var);
        setBlur3Capture(this.F);
        this.d = this.F;
        this.f = true;
        k34 k34Var = new k34(context, kqbVar);
        this.I = k34Var;
        k34Var.setText(sc6.M0(2131747903, null));
        k34Var.setOnTouchListener(null);
        k34Var.setTextSize(16);
        addView(k34Var, que.c(-2.0f, -1));
        if (this.Y0) {
            k34Var.b();
        } else {
            k34Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        v52 v52Var = new v52(context, paint);
        this.S = v52Var;
        gl.U3(v52Var, false, 1.0f, true, false);
        v52Var.setBackgroundResource(R.drawable.system);
        v52Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        v52Var.setTextSize(1, 15.0f);
        v52Var.setTypeface(gl.o());
        v52Var.setAlpha(0.0f);
        v52Var.setTextColor(-1);
        v52Var.setPadding(gl.M(24.0f), gl.M(5.0f), gl.M(10.0f), gl.M(5.0f));
        ex0Var.addView(v52Var, que.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        yc ycVar = new yc((byte) 11, context, (Object) this);
        this.k0 = ycVar;
        ycVar.setVisibility(8);
        ycVar.setAlpha(0.0f);
        ex0Var.addView(ycVar, que.e(-1, ep7.J1, 83));
        TextView textView2 = new TextView(context);
        this.q0 = textView2;
        textView2.setBackgroundResource(R.drawable.photos_rounded);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(gl.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.photos_arrow, 0);
        textView2.setCompoundDrawablePadding(gl.M(4.0f));
        textView2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        ex0Var.addView(textView2, que.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        final byte b7 = 3;
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: z42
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
                        boolean z3 = ChatAttachAlertPhotoLayout.t1;
                        if (!chatAttachAlertPhotoLayout.t0 && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.isInited()) {
                            chatAttachAlertPhotoLayout.d0 = false;
                            chatAttachAlertPhotoLayout.Q.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new n52(chatAttachAlertPhotoLayout, b72));
                            duration.start();
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = ChatAttachAlertPhotoLayout.t1;
                        if (!chatAttachAlertPhotoLayout.U && (x52Var2 = chatAttachAlertPhotoLayout.Q) != null && x52Var2.isInited() && chatAttachAlertPhotoLayout.c0) {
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
                                ChatAttachAlertPhotoLayout.q0(imageView, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, gl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, -gl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(t43.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView));
                                animatorSet.start();
                                break;
                            }
                        }
                        break;
                    case 2:
                        boolean z5 = ChatAttachAlertPhotoLayout.t1;
                        chatAttachAlertPhotoLayout.x.U(null, null);
                        break;
                    default:
                        boolean z6 = ChatAttachAlertPhotoLayout.t1;
                        if (chatAttachAlertPhotoLayout.Q != null) {
                            chatAttachAlertPhotoLayout.l0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.Q.getCameraSessionObject());
                            break;
                        }
                        break;
                }
            }
        });
        o6d o6dVar = new o6d(context);
        this.m0 = o6dVar;
        o6dVar.setVisibility(8);
        o6dVar.setAlpha(0.0f);
        ex0Var.addView(o6dVar, que.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        o6dVar.setDelegate(new a52(this, (byte) 3));
        ShutterButton shutterButton = new ShutterButton(context);
        shutterButton.b = new DecelerateInterpolator();
        shutterButton.x = new uj7(shutterButton, (byte) 29);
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
        shutterButton.f = dna.a;
        this.l0 = shutterButton;
        ycVar.addView(shutterButton, que.e(84, 84, 17));
        shutterButton.setDelegate(new m52(this, kqbVar, ex0Var));
        shutterButton.setFocusable(true);
        shutterButton.setContentDescription(sc6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.s0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ycVar.addView(imageView, que.e(48, 48, 21));
        final Object[] objArr = null == true ? 1 : 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: z42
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
                        boolean z3 = ChatAttachAlertPhotoLayout.t1;
                        if (!chatAttachAlertPhotoLayout.t0 && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.isInited()) {
                            chatAttachAlertPhotoLayout.d0 = false;
                            chatAttachAlertPhotoLayout.Q.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new n52(chatAttachAlertPhotoLayout, b72));
                            duration.start();
                            break;
                        }
                        break;
                    case 1:
                        boolean z4 = ChatAttachAlertPhotoLayout.t1;
                        if (!chatAttachAlertPhotoLayout.U && (x52Var2 = chatAttachAlertPhotoLayout.Q) != null && x52Var2.isInited() && chatAttachAlertPhotoLayout.c0) {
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
                                ChatAttachAlertPhotoLayout.q0(imageView2, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, gl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, -gl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(t43.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView2));
                                animatorSet.start();
                                break;
                            }
                        }
                        break;
                    case 2:
                        boolean z5 = ChatAttachAlertPhotoLayout.t1;
                        chatAttachAlertPhotoLayout.x.U(null, null);
                        break;
                    default:
                        boolean z6 = ChatAttachAlertPhotoLayout.t1;
                        if (chatAttachAlertPhotoLayout.Q != null) {
                            chatAttachAlertPhotoLayout.l0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.Q.getCameraSessionObject());
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setContentDescription(sc6.M0(2131754747, null));
        for (int i3 = 0; i3 < 2; i3++) {
            this.T[i3] = new ImageView(context);
            this.T[i3].setScaleType(ImageView.ScaleType.CENTER);
            this.T[i3].setVisibility(4);
            this.k0.addView(this.T[i3], que.e(48, 48, 51));
            this.T[i3].setOnClickListener(new View.OnClickListener(this) { // from class: z42
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    x52 x52Var;
                    x52 x52Var2;
                    byte b62 = b4;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    byte b72 = 0;
                    switch (b62) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.t1;
                            if (!chatAttachAlertPhotoLayout.t0 && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.isInited()) {
                                chatAttachAlertPhotoLayout.d0 = false;
                                chatAttachAlertPhotoLayout.Q.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new n52(chatAttachAlertPhotoLayout, b72));
                                duration.start();
                                break;
                            }
                            break;
                        case 1:
                            boolean z4 = ChatAttachAlertPhotoLayout.t1;
                            if (!chatAttachAlertPhotoLayout.U && (x52Var2 = chatAttachAlertPhotoLayout.Q) != null && x52Var2.isInited() && chatAttachAlertPhotoLayout.c0) {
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
                                    ChatAttachAlertPhotoLayout.q0(imageView2, nextFlashMode);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    Property property = View.TRANSLATION_Y;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, gl.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, -gl.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(t43.f);
                                    animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView2));
                                    animatorSet.start();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            boolean z5 = ChatAttachAlertPhotoLayout.t1;
                            chatAttachAlertPhotoLayout.x.U(null, null);
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.t1;
                            if (chatAttachAlertPhotoLayout.Q != null) {
                                chatAttachAlertPhotoLayout.l0(null, false, false);
                                CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.Q.getCameraSessionObject());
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
        textView3.setText(sc6.M0(2131743915, null));
        textView3.setShadowLayer(gl.M(3.33333f), 0.0f, gl.M(0.666f), 1275068416);
        textView3.setPadding(gl.M(6.0f), 0, gl.M(6.0f), 0);
        this.k0.addView(textView3, que.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        o52 o52Var4 = new o52(this, context, kqbVar, null == true ? 1 : 0);
        this.r = o52Var4;
        o52Var4.setVerticalScrollBarEnabled(true);
        a62 a62Var3 = new a62(this, context, false);
        this.w = a62Var3;
        o52Var4.setAdapter(a62Var3);
        for (int i4 = 0; i4 < 8; i4++) {
            a62Var3.h.add(a62Var3.L());
        }
        o52Var4.setClipToPadding(false);
        o52Var4.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        o52Var4.setItemAnimator(null);
        o52Var4.setLayoutAnimation(null);
        o52Var4.setOverScrollMode(2);
        o52Var4.setVisibility(4);
        o52Var4.setAlpha(0.0f);
        ex0Var.addView(o52Var4, que.c(80.0f, -1));
        zr zrVar = new zr((byte) 3, null == true ? 1 : 0, null == true ? 1 : 0);
        this.s = zrVar;
        o52Var4.setLayoutManager(zrVar);
        o52Var4.setOnItemClickListener(new m5(b));
    }

    public static boolean S() {
        HashMap hashMap = v1;
        if (hashMap.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (entry.getValue() instanceof rp6) {
                rp6 rp6Var = (rp6) entry.getValue();
                if (rp6Var.d() && rp6Var.j()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean T() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = w1;
            if (i >= arrayList.size()) {
                break;
            }
            Object obj = v1.get(arrayList.get(i));
            if (!TextUtils.isEmpty(obj instanceof rp6 ? ((rp6) obj).a : obj instanceof vp6 ? ((vp6) obj).I : null)) {
                i2++;
            }
            i++;
        }
        return i2 <= 1;
    }

    public static boolean d0() {
        HashMap hashMap = v1;
        if (hashMap.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if ((entry.getValue() instanceof rp6) && ((rp6) entry.getValue()).d()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopScrollOffset() {
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + gl.M(7.0f) + this.s1;
    }

    public static void q0(ImageView imageView, String str) {
        str.getClass();
        switch (str) {
            case "on":
                imageView.setImageResource(R.drawable.flash_on);
                imageView.setContentDescription(sc6.M0(2131754909, null));
                break;
            case "off":
                imageView.setImageResource(R.drawable.flash_off);
                imageView.setContentDescription(sc6.M0(2131754910, null));
                break;
            case "auto":
                imageView.setImageResource(R.drawable.flash_auto);
                imageView.setContentDescription(sc6.M0(2131754911, null));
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
    public final void A(int i, boolean z) {
        V();
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.invalidateOutline();
            this.Q.invalidate();
        }
    }

    public final void A0() {
        ArrayList arrayList;
        a62 a62Var;
        HashMap hashMap;
        s12 s12Var = this.b;
        org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
        org.telegram.ui.ActionBar.e eVar2 = s12Var.Z1;
        if (eVar instanceof cv1) {
            o52 o52Var = this.F;
            int childCount = o52Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = w1;
                a62Var = this.H;
                hashMap = v1;
                if (i >= childCount) {
                    break;
                }
                View childAt = o52Var.getChildAt(i);
                if (childAt instanceof ba8) {
                    ba8 ba8Var = (ba8) childAt;
                    int S = RecyclerView.S(childAt);
                    if (a62Var.f && S > this.N0) {
                        S--;
                    }
                    if (a62Var.d && this.U0 == this.V0) {
                        S--;
                    }
                    rp6 c0 = c0(S);
                    ba8Var.setHasSpoiler(c0 != null && c0.M);
                    ba8Var.setHighQuality(c0 != null && c0.c());
                    if ((eVar2 instanceof cv1) && s12Var.Q3) {
                        ba8Var.b(c0 != null ? arrayList.indexOf(Integer.valueOf(c0.C)) : -1, c0 != null && hashMap.containsKey(Integer.valueOf(c0.C)), true);
                    } else {
                        ba8Var.b(-1, c0 != null && hashMap.containsKey(Integer.valueOf(c0.C)), true);
                    }
                }
                i++;
            }
            o52 o52Var2 = this.r;
            int childCount2 = o52Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = o52Var2.getChildAt(i2);
                if (childAt2 instanceof ba8) {
                    ba8 ba8Var2 = (ba8) childAt2;
                    int S2 = RecyclerView.S(childAt2);
                    if (a62Var.f && S2 > this.N0) {
                        S2--;
                    }
                    if (a62Var.d && this.U0 == this.V0) {
                        S2--;
                    }
                    rp6 c02 = c0(S2);
                    ba8Var2.setHasSpoiler(c02 != null && c02.M);
                    ba8Var2.setHighQuality(c02 != null && c02.c());
                    if ((eVar2 instanceof cv1) && s12Var.Q3) {
                        ba8Var2.b(c02 != null ? arrayList.indexOf(Integer.valueOf(c02.C)) : -1, c02 != null && hashMap.containsKey(Integer.valueOf(c02.C)), true);
                    } else {
                        ba8Var2.b(-1, c02 != null && hashMap.containsKey(Integer.valueOf(c02.C)), true);
                    }
                }
            }
        }
    }

    @Override // k12
    public final void B() {
        ShutterButton shutterButton = this.l0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.R0;
        x52 x52Var = this.Q;
        dna dnaVar = dna.a;
        dna dnaVar2 = dna.b;
        if (z) {
            if (x52Var != null && shutterButton.getState() == dnaVar2) {
                shutterButton.a(dnaVar);
            }
            this.R0 = false;
            return;
        }
        if (x52Var != null && shutterButton.getState() == dnaVar2) {
            n0();
            CameraController.getInstance().stopVideoRecording(this.Q.getCameraSession(), false);
            shutterButton.a(dnaVar);
        }
        if (this.c0) {
            a0(false);
        }
        e0(true);
    }

    public final void B0(boolean z) {
        TextView textView = this.q0;
        if (textView != null) {
            s12 s12Var = this.b;
            byte b = s12Var.N2;
            TextView textView2 = s12Var.g3;
            if (b != 0 || s12Var.Q2 || s12Var.B1) {
                return;
            }
            HashMap hashMap = v1;
            Iterator it = hashMap.entrySet().iterator();
            boolean z2 = false;
            boolean z3 = false;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((rp6) ((Map.Entry) it.next()).getValue()).b) {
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
                textView.setText(sc6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                if (max != this.N || z) {
                    textView2.setText(sc6.G(max, "PhotosSelected", new Object[0]));
                }
            } else if (z3) {
                textView.setText(sc6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                if (max != this.N || z) {
                    textView2.setText(sc6.G(max, "MediaSelected", new Object[0]));
                }
            } else {
                textView.setText(sc6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                if (max != this.N || z) {
                    textView2.setText(sc6.G(max, "VideosSelected", new Object[0]));
                }
            }
            boolean z4 = max > 1;
            s12Var.G1 = z4;
            s12Var.j3.setVisibility((!z4 || s12Var.N2 == 2) ? 8 : 0);
            this.N = max;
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
        if (gl.P1()) {
            this.N0 = (byte) 4;
        } else {
            Point point = gl.q;
            if (point.x > point.y) {
                this.N0 = (byte) 4;
            } else {
                this.N0 = (byte) 3;
            }
        }
        this.s1 = gl.M(48.0f) + gl.n;
        o52 o52Var = this.F;
        ((FrameLayout.LayoutParams) o52Var.getLayoutParams()).topMargin = -this.s1;
        int M2 = (i - gl.M(4.0f)) - gl.M(4.0f);
        byte b3 = this.N0;
        int i4 = M2 / b3;
        this.L0 = i4;
        if (this.M0 != i4 || b != b3) {
            this.M0 = i4;
            gl.d3(new e52(this, b2));
        }
        this.G.x1(Math.max(1, ((this.N0 - 1) * gl.M(2.0f)) + (this.L0 * this.N0)));
        a62 a62Var = this.H;
        int ceil = (int) Math.ceil((a62Var.b() - 1) / this.N0);
        if (this.Q0) {
            y = gl.M(400.0f);
        } else {
            y = ck9.y(2.0f, ceil - 1, this.L0 * ceil);
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
        int e = uv6.e(6.0f, me4.f(i2, y, currentActionBarHeight, gl.n) - gl.M(12.0f), 0);
        if (this.K != e) {
            this.K = e;
            a62Var.f();
        }
        if (!gl.P1()) {
            Point point2 = gl.q;
            if (point2.x > point2.y) {
                i3 = (int) (i2 / 3.5f);
                M = ((i3 + currentActionBarHeight) - gl.M(52.0f)) + this.s1;
                if (M < 0) {
                    M = 0;
                }
                if (o52Var.getPaddingTop() == M || o52Var.getPaddingBottom() != this.e) {
                    o52Var.setPadding(gl.M(2.0f), M, gl.M(2.0f), gl.M(48.0f) + this.e);
                }
                this.y.setTextSize(17.0f);
                this.S0 = false;
            }
        }
        i3 = (i2 / 5) << 1;
        M = ((i3 + currentActionBarHeight) - gl.M(52.0f)) + this.s1;
        if (M < 0) {
        }
        if (o52Var.getPaddingTop() == M) {
        }
        o52Var.setPadding(gl.M(2.0f), M, gl.M(2.0f), gl.M(48.0f) + this.e);
        this.y.setTextSize(17.0f);
        this.S0 = false;
    }

    @Override // k12
    public final void D() {
        s12 s12Var = this.b;
        if (!s12Var.isShowing() || s12Var.J || PhotoViewer.q0().V0()) {
            return;
        }
        U(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
    
        if (((cv1) r2).y() == false) goto L45;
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
            y57 y57Var = s12Var.E3;
            r7 r7Var = s12Var.X2;
            if (y57Var == null) {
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
                    a8 a8Var = this.a1;
                    if (i <= 1) {
                        s12Var.X2.S(5);
                        s12Var.X2.S(7);
                        a8Var.setText(sc6.M0(2131745355, null));
                    } else {
                        s12Var.X2.u(5);
                        s12Var.X2.u(7);
                        if (i != 0) {
                            a8Var.setText(sc6.M0(2131745356, null));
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
                                                CharSequence charSequence = ((rp6) selectedPhotos.get(selectedPhotosOrder.get(i6))).a;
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
                                            if ((eVar instanceof cv1) && fd2.V(((cv1) eVar).e) && (chatFull = ((cv1) eVar).r8) != null && chatFull.paid_media_allowed) {
                                                z5 = true;
                                                if (z3) {
                                                    String M0 = sc6.M0(2131751111, null);
                                                    a8 a8Var2 = this.Z0;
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
                                                        a8 a8Var3 = this.b1;
                                                        if (selectedPhotosHighQualityCount > 0) {
                                                            a8Var3.setText(sc6.M0(2131745340, null));
                                                            a8Var3.setIcon(R.drawable.menu_quality_sd);
                                                        } else {
                                                            a8Var3.setText(sc6.M0(2131745341, null));
                                                            a8Var3.setIcon(R.drawable.menu_quality_hd);
                                                        }
                                                        r7Var2.S(2);
                                                    } else {
                                                        r7Var2.u(2);
                                                    }
                                                }
                                                y67 y67Var = this.e1;
                                                if (z4) {
                                                    y67Var.setVisibility(8);
                                                } else {
                                                    y67Var.setVisibility(0);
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
                                                a8 a8Var4 = this.c1;
                                                if (a8Var4 != null) {
                                                    long starsPrice = getStarsPrice();
                                                    if (starsPrice > j) {
                                                        a8Var4.setText(sc6.M0(2131747447, null));
                                                        a8Var4.setSubtext(sc6.G((int) starsPrice, "Stars", new Object[0]));
                                                    } else {
                                                        a8Var4.setText(sc6.M0(2131747449, null));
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
                                        y67 y67Var2 = this.e1;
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
                                        y67 y67Var22 = this.e1;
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
                                y67 y67Var222 = this.e1;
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
                        y67 y67Var2222 = this.e1;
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
                    y67 y67Var22222 = this.e1;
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
                    a8 a8Var5 = this.a1;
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
                        y67 y67Var222222 = this.e1;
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
                    y67 y67Var2222222 = this.e1;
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
            a8 a8Var52 = this.a1;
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
            y67 y67Var22222222 = this.e1;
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
        a8 a8Var522 = this.a1;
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
        y67 y67Var222222222 = this.e1;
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
        ((m52) this.l0.getDelegate()).a();
        return true;
    }

    @Override // k12
    public final void H(k12 k12Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.r1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.x.setVisibility(0);
        boolean z = k12Var instanceof i62;
        TextView textView = this.y;
        if (z) {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43.j);
            this.r1 = interpolator;
            interpolator.start();
        } else {
            Z();
            textView.setAlpha(1.0f);
        }
        this.b.U2.setTitle("");
        this.G.g1(0, 0);
        if (z) {
            this.F.post(new gy1(this, k12Var, (byte) 19));
        }
        V();
        o0();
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
            U(true);
        }
    }

    @Override // k12
    public final void J() {
        this.F.B0(0);
    }

    public final int Q(rp6 rp6Var, int i) {
        Integer valueOf = Integer.valueOf(rp6Var.C);
        HashMap hashMap = v1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = w1;
        if (containsKey) {
            rp6Var.N = 0L;
            rp6Var.M = false;
            rp6Var.O = null;
            rp6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            B0(false);
            z0();
            if (i >= 0) {
                rp6Var.e();
                this.i1.X(i);
            }
            return indexOf;
        }
        rp6Var.N = getStarsPrice();
        rp6Var.M = getStarsPrice() > 0;
        rp6Var.R = false;
        if (d0()) {
            rp6Var.O = Boolean.valueOf(!S());
        }
        rp6Var.z = Boolean.valueOf(rp6Var.c());
        boolean W = W(true);
        hashMap.put(valueOf, rp6Var);
        arrayList.add(valueOf);
        if (W) {
            A0();
            return -1;
        }
        B0(true);
        return -1;
    }

    public final void R() {
        x52 x52Var = this.Q;
        if (x52Var != null) {
            if (!this.c0) {
                x52Var.setTranslationX(this.V[0]);
            }
            int i = this.L0;
            int M = gl.M(2.0f) + (i << 1);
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
            gl.d3(new gy1(this, layoutParams, (byte) 20));
        }
    }

    public final void U(boolean z) {
        a62 a62Var;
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
        if (kha.v0) {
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
                if (z || kha.L0) {
                    CameraController.getInstance().initCamera(null);
                }
                z5 = CameraController.getInstance().isCameraInitied();
                this.O0 = z5;
            }
        } else {
            this.O0 = false;
        }
        if ((z3 != z5 || z4 != this.P0) && (a62Var = this.H) != null) {
            a62Var.f();
        }
        if (s12Var.P1 || !s12Var.isShowing() || !this.O0 || ((Paint) s12Var.Z.b).getAlpha() == 0 || this.c0) {
            return;
        }
        u0();
    }

    public final void V() {
        na9 L;
        float[] fArr;
        if (PhotoViewer.C0() && PhotoViewer.q0().o5 != null && PhotoViewer.q0().o5.W) {
            return;
        }
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.invalidateOutline();
        }
        int i = this.N0 - 1;
        o52 o52Var = this.F;
        na9 L2 = o52Var.L(i);
        if (L2 != null) {
            L2.a.invalidateOutline();
        }
        if ((!this.H.d || !this.O0 || this.U0 != this.V0) && (L = o52Var.L(0)) != null) {
            L.a.invalidateOutline();
        }
        x52 x52Var2 = this.Q;
        if (x52Var2 != null) {
            x52Var2.invalidate();
        }
        v52 v52Var = this.S;
        if (v52Var != null) {
            ((ViewGroup.MarginLayoutParams) v52Var.getLayoutParams()).topMargin = getRootWindowInsets() == null ? gl.M(16.0f) : getRootWindowInsets().getSystemWindowInsetTop() + gl.M(2.0f);
        }
        if (this.O0) {
            int childCount = o52Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.V;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = o52Var.getChildAt(i2);
                if (!(childAt instanceof v98)) {
                    i2++;
                } else if (childAt.isAttachedToWindow()) {
                    float y = getY() + o52Var.getY() + childAt.getY();
                    s12 s12Var = this.b;
                    ViewGroup viewGroup = s12Var.b;
                    r02 r02Var = s12Var.v3;
                    q02 q02Var = s12Var.L2;
                    float y2 = viewGroup.getY() + y;
                    float x = (s12Var.b.getX() + (getX() + (o52Var.getX() + childAt.getX()))) - getRootWindowInsets().getSystemWindowInsetLeft();
                    float alpha = (q02Var.getAlpha() * q02Var.getMeasuredHeight()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (!s12Var.a2 ? gl.m : 0);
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
                        translationY -= ob1Var2.d() - gl.M(6.0f);
                    }
                    if (childAt.getMeasuredHeight() + y > translationY) {
                        this.b0 = Math.min(-gl.M(5.0f), y - translationY) + childAt.getMeasuredHeight();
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
            fArr[0] = gl.M(-400.0f);
            fArr[1] = 0.0f;
            R();
        }
    }

    public final boolean W(boolean z) {
        if (getStarsPrice() <= 0) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            HashMap hashMap = v1;
            if (hashMap.size() <= 10 - (z ? 1 : 0)) {
                break;
            }
            ArrayList arrayList = w1;
            if (!arrayList.isEmpty()) {
                Object obj = hashMap.get(arrayList.get(0));
                if (!(obj instanceof rp6)) {
                    break;
                }
                Q((rp6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean X(rp6 rp6Var) {
        boolean z = this.x0;
        kqb kqbVar = this.a;
        s12 s12Var = this.b;
        if (z || !rp6Var.b) {
            if (this.y0 || rp6Var.b) {
                return false;
            }
            if (!s12Var.G0()) {
                mqb.x(null, 2131749305, new e31(s12Var.o3, kqbVar), null);
                return true;
            }
        } else if (!s12Var.G0()) {
            mqb.x(null, 2131749301, new e31(s12Var.o3, kqbVar), null);
            return true;
        }
        return true;
    }

    public final void Y() {
        if (this.Q0) {
            boolean f0 = f0();
            this.Q0 = f0;
            if (!f0) {
                g0();
            }
            this.H.f();
            this.w.f();
        }
    }

    public final void Z() {
        String M0 = sc6.M0(2131751111, null);
        a8 a8Var = this.Z0;
        a8Var.setText(M0);
        a8Var.setAnimatedIcon(R.raw.photo_spoiler);
        this.b.X2.S(1);
        HashMap hashMap = v1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((rp6) ((Map.Entry) it.next()).getValue()).e();
            }
            hashMap.clear();
            w1.clear();
        }
        ArrayList arrayList = u1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                rp6 rp6Var = (rp6) arrayList.get(i);
                new File(rp6Var.I).delete();
                if (rp6Var.h != null) {
                    new File(rp6Var.h).delete();
                }
                if (rp6Var.c != null) {
                    new File(rp6Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.H.f();
        this.w.f();
    }

    @Override // k12
    public final void a(Editable editable) {
        Object obj;
        int i = 0;
        while (true) {
            ArrayList arrayList = w1;
            if (i >= arrayList.size()) {
                return;
            }
            if (i == 0) {
                Object obj2 = arrayList.get(i);
                HashMap hashMap = v1;
                Object obj3 = hashMap.get(obj2);
                if (obj3 instanceof rp6) {
                    rp6 clone = ((rp6) obj3).clone();
                    CharSequence[] charSequenceArr = {editable};
                    clone.n = ot6.d0(pdc.t0).Y(charSequenceArr, false, true);
                    clone.a = charSequenceArr[0];
                    obj = clone;
                } else {
                    boolean z = obj3 instanceof vp6;
                    obj = obj3;
                    if (z) {
                        vp6 clone2 = ((vp6) obj3).clone();
                        CharSequence[] charSequenceArr2 = {editable};
                        clone2.n = ot6.d0(pdc.t0).Y(charSequenceArr2, false, true);
                        clone2.I = charSequenceArr2[0];
                        obj = clone2;
                    }
                }
                hashMap.put(obj2, obj);
            }
            i++;
        }
    }

    public final void a0(boolean z) {
        x52 x52Var;
        if (this.t0 || this.Q == null) {
            return;
        }
        int i = this.L0;
        int[] iArr = this.g0;
        iArr[1] = i;
        iArr[2] = gl.M(2.0f) + (i << 1);
        Runnable runnable = this.o0;
        if (runnable != null) {
            gl.r(runnable);
            this.o0 = null;
        }
        gl.j3(this.b, ((double) gl.B(pqb.v0(pqb.a7, this.a))) > 0.721d);
        TextView textView = this.q0;
        o52 o52Var = this.r;
        yc ycVar = this.k0;
        o52 o52Var2 = this.F;
        ImageView[] imageViewArr = this.T;
        o6d o6dVar = this.m0;
        if (z) {
            this.m1 = this.Q.getTranslationY();
            this.e0 = true;
            if (o52Var2 != null) {
                o52Var2.invalidate();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(ycVar, (Property<yc, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(o6dVar, (Property<o6d, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(o52Var, (Property<o52, Float>) property, 0.0f));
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
            this.g1.d();
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(t43.f);
            animatorSet.addListener(new n52(this, (byte) 3));
            animatorSet.start();
        } else {
            this.l1 = false;
            setAlertKeepScreenOn(false);
            setCameraOpenProgress(0.0f);
            iArr[0] = 0;
            setCameraOpenProgress(0.0f);
            ycVar.setAlpha(0.0f);
            ycVar.setVisibility(8);
            o6dVar.setAlpha(0.0f);
            o6dVar.setTag(null);
            o6dVar.setVisibility(8);
            o52Var.setAlpha(0.0f);
            textView.setAlpha(0.0f);
            o52Var.setVisibility(8);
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
            if (o52Var2 != null) {
                o52Var2.invalidate();
            }
        }
        x52 x52Var3 = this.Q;
        if (x52Var3 != null) {
            x52Var3.setImportantForAccessibility(0);
        }
        o52Var2.setImportantForAccessibility(0);
        if (l96.e(360928) || (x52Var = this.Q) == null) {
            return;
        }
        x52Var.showTexture(false, z);
    }

    @Override // k12
    public final boolean b() {
        return !this.c0;
    }

    public final ba8 b0(int i) {
        o52 o52Var = this.F;
        int childCount = o52Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = o52Var.getChildAt(i2);
            if (childAt.getTop() < o52Var.getMeasuredHeight() - this.b.U0() && (childAt instanceof ba8)) {
                ba8 ba8Var = (ba8) childAt;
                if (ba8Var.getImageView().getTag() != null && ((Integer) ba8Var.getImageView().getTag()).intValue() == i) {
                    return ba8Var;
                }
            }
        }
        return null;
    }

    @Override // k12
    public final boolean c() {
        Iterator it = v1.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof rp6) {
                if (((rp6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof vp6) && ((vp6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final rp6 c0(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = u1;
        int size = arrayList.size();
        if (i < size) {
            return (rp6) arrayList.get(i);
        }
        int i2 = i - size;
        hp6 hp6Var = this.U0;
        if (hp6Var == null || i2 >= hp6Var.e.size()) {
            return null;
        }
        return (rp6) this.U0.e.get(i2);
    }

    @Override // k12
    public final void d() {
        boolean z = this.f1;
        int i = z ? pqb.Yg : pqb.j5;
        int i2 = pqb.c7;
        kqb kqbVar = this.a;
        this.I.setTextColor(pqb.v0(i2, kqbVar));
        int i3 = pqb.A5;
        o52 o52Var = this.F;
        nrb.H(o52Var, i3, kqbVar);
        o52Var.L(0);
        nrb.X(this.y, i, kqbVar);
        int v0 = pqb.v0(z ? pqb.Yg : pqb.E8, kqbVar);
        s52 s52Var = this.x;
        s52Var.O(v0, false);
        s52Var.O(pqb.v0(z ? pqb.Yg : pqb.E8, kqbVar), true);
        s52Var.I(pqb.v0(z ? pqb.ah : pqb.G8, kqbVar));
        pqb.A1(pqb.v0(i, kqbVar), this.E);
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hp6 hp6Var;
        s12 s12Var;
        if (i != ep7.r2) {
            if (i == ep7.o4) {
                U(false);
                return;
            }
            return;
        }
        a62 a62Var = this.H;
        if (a62Var != null) {
            if (s0()) {
                hp6Var = MediaController.a2;
                this.V0 = hp6Var;
            } else {
                hp6Var = MediaController.b2;
                this.V0 = hp6Var;
            }
            if (this.U0 == null || ((s12Var = this.b) != null && s12Var.A1)) {
                this.U0 = hp6Var;
            } else if (s0()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= MediaController.c2.size()) {
                        break;
                    }
                    hp6 hp6Var2 = (hp6) MediaController.c2.get(i3);
                    int i4 = hp6Var2.a;
                    hp6 hp6Var3 = this.U0;
                    if (i4 == hp6Var3.a && hp6Var2.b == hp6Var3.b) {
                        this.U0 = hp6Var2;
                        break;
                    }
                    i3++;
                }
            }
            this.Y0 = false;
            this.I.c();
            a62Var.f();
            this.w.f();
            ArrayList arrayList = w1;
            if (!arrayList.isEmpty() && this.V0 != null) {
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    Integer num = (Integer) arrayList.get(i5);
                    HashMap hashMap = v1;
                    Object obj = hashMap.get(num);
                    rp6 rp6Var = (rp6) this.V0.f.get(num.intValue());
                    if (rp6Var != null) {
                        if (obj instanceof rp6) {
                            rp6Var.g((rp6) obj);
                        }
                        hashMap.put(num, rp6Var);
                    }
                }
            }
            x0();
        }
    }

    public final void e0(boolean z) {
        if (!this.O0 || this.Q == null) {
            return;
        }
        p0();
        this.R.i();
        this.Q.destroy(z, null);
        AnimatorSet animatorSet = this.P;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.P = null;
        }
        gl.e3(new e52(this, (byte) 0), 300L);
        this.d0 = false;
    }

    public final boolean f0() {
        Activity X = gl.X(getContext());
        if (X == null) {
            X = this.b.Z1.getParentActivity();
        }
        if (X != null) {
            return Build.VERSION.SDK_INT >= 33 ? (X.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && X.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true : X.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
        }
        return true;
    }

    public final void g0() {
        if ((s0() ? MediaController.a2 : MediaController.b2) == null) {
            MediaController.R(0);
        }
    }

    public ArrayList<Object> getAllPhotosArray() {
        hp6 hp6Var = this.U0;
        ArrayList<Object> arrayList = u1;
        if (hp6Var == null) {
            return !arrayList.isEmpty() ? arrayList : new ArrayList<>(0);
        }
        if (arrayList.isEmpty()) {
            return this.U0.e;
        }
        ArrayList<Object> arrayList2 = new ArrayList<>(arrayList.size() + this.U0.e.size());
        arrayList2.addAll(arrayList);
        arrayList2.addAll(this.U0.e);
        return arrayList2;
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
        o52 o52Var = this.F;
        int childCount = o52Var.getChildCount();
        k34 k34Var = this.I;
        if (childCount <= 0) {
            o52Var.setTopGlowOffset(o52Var.getPaddingTop());
            k34Var.setTranslationY(0.0f);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = o52Var.getChildAt(0);
        v89 v89Var = (v89) o52Var.H(childAt);
        int top = childAt.getTop() - this.s1;
        int M = gl.M(7.0f);
        if (top < gl.M(7.0f) || v89Var == null || v89Var.b() != 0) {
            top = M;
        }
        k34Var.setTranslationY(((((getMeasuredHeight() - top) - gl.M(50.0f)) - k34Var.getMeasuredHeight()) / 2.0f) + top);
        o52Var.setTopGlowOffset(top);
        return top;
    }

    @Override // k12
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override // k12
    public int getListTopPadding() {
        return this.F.getPaddingTop();
    }

    @Override // k12
    public int getSelectedItemsCount() {
        return w1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return v1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : v1.values()) {
            if (obj instanceof rp6) {
                rp6 rp6Var = (rp6) obj;
                if (!rp6Var.b && rp6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : v1.values()) {
            if (obj instanceof rp6) {
                rp6 rp6Var = (rp6) obj;
                if (rp6Var.c() && !rp6Var.b && rp6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public ArrayList<Object> getSelectedPhotosOrder() {
        return w1;
    }

    public long getStarsPrice() {
        Iterator it = v1.entrySet().iterator();
        if (it.hasNext()) {
            return ((rp6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    public final int h0() {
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
    
        yc4.g(r0, true);
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x0127 -> B:62:0x012b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i0(int i, Intent intent, String str) {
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
        t1 = true;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        if (i == 0) {
            PhotoViewer.q0().T1(eVar.getParentActivity(), null, this.a);
            PhotoViewer q0 = PhotoViewer.q0();
            int i4 = s12Var.P3;
            boolean z2 = s12Var.Q3;
            q0.h = i4;
            q0.n = z2;
            Pair O0 = gl.O0(str);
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
                    int i6 = x1;
                    x1 = i6 - 1;
                    rp6 rp6Var = new rp6(i6, str, ((Integer) O0.first).intValue(), false, i5, i3);
                    rp6Var.n(O0);
                    rp6Var.L = true;
                    l0(rp6Var, false, true);
                    return;
                }
            } catch (Exception unused2) {
                i2 = 0;
            }
            int i52 = i2;
            int i62 = x1;
            x1 = i62 - 1;
            rp6 rp6Var2 = new rp6(i62, str, ((Integer) O0.first).intValue(), false, i52, i3);
            rp6Var2.n(O0);
            rp6Var2.L = true;
            l0(rp6Var2, false, true);
            return;
        }
        if (i == 2) {
            if (g11.a) {
                yc4.b("pic path " + str);
            }
            if (intent != null && str != null && dp1.t(str)) {
                intent = null;
            }
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    if (g11.a) {
                        yc4.b("video record uri " + data.toString());
                    }
                    str2 = gl.T0(data);
                    if (g11.a) {
                        yc4.b("resolved path = " + str2);
                    }
                    if (str2 != null) {
                    }
                }
                str2 = str;
                if (!(eVar instanceof cv1) || !((cv1) eVar).y()) {
                    gl.e(str);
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
                yc4.g(e2, true);
            }
            try {
                mediaMetadataRetriever.setDataSource(str4);
                r13 = mediaMetadataRetriever.extractMetadata(9) != null ? (int) Math.ceil(Long.parseLong(r0) / 1000.0f) : 0L;
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                e = e3;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                yc4.g(e, true);
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                Bitmap q = eaa.q(1, str4);
                File file = new File(tc4.A(4), "-2147483648_" + kha.p() + ".jpg");
                q.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file));
                kha.x();
                int i7 = x1;
                x1 = i7 - 1;
                rp6 rp6Var3 = new rp6(i7, str4, 0, true, q.getWidth(), q.getHeight());
                rp6Var3.E = (int) r13;
                rp6Var3.c = file.getAbsolutePath();
                l0(rp6Var3, false, true);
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
                    yc4.g(e4, true);
                    throw th;
                }
            }
            Bitmap q2 = eaa.q(1, str4);
            File file2 = new File(tc4.A(4), "-2147483648_" + kha.p() + ".jpg");
            q2.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file2));
            kha.x();
            int i72 = x1;
            x1 = i72 - 1;
            rp6 rp6Var32 = new rp6(i72, str4, 0, true, q2.getWidth(), q2.getHeight());
            rp6Var32.E = (int) r13;
            rp6Var32.c = file2.getAbsolutePath();
            l0(rp6Var32, false, true);
        }
    }

    @Override // k12
    public final int j() {
        return 1;
    }

    public final void j0(boolean z) {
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
        boolean s0 = s0();
        int i = 0;
        TextView textView = this.r0;
        if (s0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        boolean isEmpty = u1.isEmpty();
        TextView textView2 = this.q0;
        o52 o52Var = this.r;
        if (isEmpty) {
            textView2.setVisibility(4);
            o52Var.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            o52Var.setVisibility(0);
        }
        if (s12Var.V0().w && isFocusable()) {
            s12Var.V0().d();
        }
        o6d o6dVar = this.m0;
        o6dVar.setVisibility(0);
        o6dVar.setAlpha(0.0f);
        yc ycVar = this.k0;
        ycVar.setVisibility(0);
        ycVar.setTag(null);
        int[] iArr = this.g0;
        iArr[0] = 0;
        int i2 = this.L0;
        iArr[1] = i2;
        int M = gl.M(2.0f) + (i2 << 1);
        byte b = 2;
        iArr[2] = M;
        this.m1 = 0.0f;
        this.l1 = true;
        x52 x52Var3 = this.Q;
        if (x52Var3 != null) {
            x52Var3.setFpsLimit(-1);
        }
        gl.u1(this);
        gl.j3(s12Var, false);
        setAlertKeepScreenOn(true);
        o52 o52Var2 = this.F;
        ImageView[] imageViewArr = this.T;
        if (z) {
            setCameraOpenProgress(0.0f);
            this.e0 = true;
            if (o52Var2 != null) {
                o52Var2.invalidate();
            }
            this.g1.d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(ycVar, (Property<yc, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(o52Var, (Property<o52, Float>) property, 1.0f));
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
            animatorSet.setInterpolator(t43.f);
            animatorSet.addListener(new n52(this, b));
            animatorSet.start();
        } else {
            setCameraOpenProgress(1.0f);
            ycVar.setAlpha(1.0f);
            textView2.setAlpha(1.0f);
            o52Var.setAlpha(1.0f);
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
            s12Var.W3.V();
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
        o52Var2.setImportantForAccessibility(4);
        o52Var2.invalidate();
        if (l96.e(360928) || (x52Var = this.Q) == null || !x52Var.isInited()) {
            return;
        }
        this.Q.showTexture(true, z);
    }

    public final void k0() {
        if (kha.v0) {
            j0(true);
            return;
        }
        s12 s12Var = this.b;
        q12 q12Var = s12Var.W3;
        if (q12Var != null) {
            q12Var.z0(0, false, true, 0, 0, 0L, s12Var.b1(), false, 0L);
        }
    }

    @Override // k12
    public final void l() {
        V();
        invalidate();
    }

    public final void l0(rp6 rp6Var, boolean z, boolean z2) {
        int i;
        cv1 cv1Var;
        cv1 cv1Var2;
        ArrayList<Object> arrayList;
        int i2;
        ArrayList arrayList2 = u1;
        s12 s12Var = this.b;
        if (rp6Var != null) {
            int i3 = rp6Var.C;
            arrayList2.add(rp6Var);
            v1.put(Integer.valueOf(i3), rp6Var);
            w1.add(Integer.valueOf(i3));
            s12Var.G1(0);
            this.H.f();
            this.w.f();
            if (!z2 && arrayList2.size() > 1) {
                B0(false);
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
        if (arrayList2.isEmpty()) {
            return;
        }
        this.u0 = true;
        org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
        org.telegram.ui.ActionBar.e eVar2 = s12Var.Z1;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        if (eVar != null) {
            PhotoViewer.q0().T1(eVar.getParentActivity(), null, this.a);
            PhotoViewer.q0().U1(s12Var);
            PhotoViewer q0 = PhotoViewer.q0();
            int i4 = s12Var.P3;
            boolean z3 = s12Var.Q3;
            q0.h = i4;
            q0.n = z3;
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
                arrayList = new ArrayList<>();
                arrayList.add(rp6Var);
                i2 = 0;
            } else {
                arrayList = getAllPhotosArray();
                i2 = arrayList2.size() - 1;
            }
            ArrayList<Object> arrayList3 = arrayList;
            wo5 wo5Var = s12Var.K1;
            if (wo5Var != null && rp6Var != null) {
                wo5Var.e = rp6Var.b;
            }
            PhotoViewer.q0().o1(arrayList3, i2, i5, false, new p52(this, z), cv1Var2);
            PhotoViewer.q0().G1(s12Var.K1);
            if (s12Var.A1) {
                PhotoViewer.q0().U(null, null, false, s12Var.D1);
                PhotoViewer.q0().u1();
            }
        }
    }

    @Override // k12
    public final void m(float f) {
        this.X0 = f;
        V();
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.invalidateOutline();
            this.Q.invalidate();
        }
        invalidate();
    }

    public final void m0() {
        try {
            if (this.Q != null) {
                CameraController.getInstance().stopPreview(this.Q.getCameraSessionObject());
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void n0() {
        if (this.b.P1) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.T[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(t43.f).start();
        }
        ViewPropertyAnimator duration = this.s0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        t43 t43Var = t43.f;
        duration.setInterpolator(t43Var).start();
        this.r0.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
        gl.S3(this.S, false);
        gl.r(this.i0);
        this.i0 = null;
        gl.L3(gl.X(getContext()));
    }

    @Override // k12
    public final boolean o(MotionEvent motionEvent) {
        x52 x52Var;
        if (!this.e0) {
            if (this.c0 && motionEvent != null) {
                boolean z = this.H0;
                o6d o6dVar = this.m0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.F0;
                    o6dVar.getHitRect(rect);
                    if (o6dVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    o52 o52Var = this.r;
                    TextView textView = this.q0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.T;
                    yc ycVar = this.k0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.D0 && motionEvent.getPointerCount() == 2 && !this.J0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (this.E0) {
                                if (this.Q != null) {
                                    float M = (hypot - this.B0) / gl.M(100.0f);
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
                                    o6dVar.b(false, f);
                                    this.b.b.invalidate();
                                    this.Q.setZoom(this.C0);
                                    w0(true);
                                    return true;
                                }
                            } else if (Math.abs(hypot - this.B0) >= gl.a1(false, 0.4f)) {
                                this.B0 = hypot;
                                this.E0 = true;
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f3 = y - this.G0;
                            if (this.I0) {
                                if (Math.abs(f3) > gl.a1(false, 0.4f)) {
                                    this.I0 = false;
                                    this.J0 = true;
                                    return true;
                                }
                            } else if (this.J0 && (x52Var = this.Q) != null) {
                                x52Var.setTranslationY(x52Var.getTranslationY() + f3);
                                this.G0 = y;
                                o6dVar.setTag(null);
                                Runnable runnable = this.o0;
                                if (runnable != null) {
                                    gl.r(runnable);
                                    this.o0 = null;
                                }
                                if (ycVar.getTag() == null) {
                                    ycVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(ycVar, (Property<yc, Float>) property, 0.0f), ObjectAnimator.ofFloat(o6dVar, (Property<o6d, Float>) property, 0.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(o52Var, (Property<o52, Float>) property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(t43.f);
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
                                    a0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.Q, (Property<x52, Float>) View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(ycVar, (Property<yc, Float>) property, 1.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(o52Var, (Property<o52, Float>) property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.j0);
                                animatorSet2.start();
                                ycVar.setTag(null);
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
            U(false);
            if (this.Q != null) {
                CameraController.getInstance().startPreview(this.Q.getCameraSessionObject());
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.T0 != i5) {
            this.T0 = i5;
            a62 a62Var = this.H;
            if (a62Var != null) {
                a62Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        V();
    }

    @Override // k12
    public final void p() {
        ep7.e().n(this, ep7.o4);
        ep7.e().n(this, ep7.r2);
    }

    public final void p0() {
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

    @Override // k12
    public final boolean q() {
        if (this.e0) {
            return true;
        }
        if (this.c0) {
            a0(true);
            return true;
        }
        e0(true);
        return false;
    }

    @Override // k12
    public final void r(int i) {
        e0((i == 0 || i == 2) ? false : true);
    }

    public final void r0(int i, final boolean z) {
        PhotoViewer q0 = PhotoViewer.q0();
        if (i == -1) {
            i = q0.O4;
        }
        ArrayList arrayList = q0.f7;
        if (arrayList == null || arrayList.isEmpty() || i >= arrayList.size() || !(arrayList.get(i) instanceof rp6) || !((rp6) arrayList.get(i)).M) {
            return;
        }
        final rp6 rp6Var = (rp6) arrayList.get(i);
        this.F.N(new yt2() { // from class: h52
            @Override // yt2
            public final void accept(Object obj) {
                View view = (View) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.t1;
                if (view instanceof ba8) {
                    ba8 ba8Var = (ba8) view;
                    if (ba8Var.getPhotoEntry() == rp6Var) {
                        ba8Var.c(z, Float.valueOf(250.0f));
                        ba8Var.f(ChatAttachAlertPhotoLayout.this.getStarsPrice(), ChatAttachAlertPhotoLayout.v1.size() > 1);
                    }
                }
            }
        });
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.S0) {
            return;
        }
        super.requestLayout();
    }

    public final boolean s0() {
        if (this.z0) {
            return true;
        }
        s12 s12Var = this.b;
        if (s12Var.z1) {
            return false;
        }
        return (s12Var.Z1 instanceof cv1) || s12Var.Q2 || s12Var.N2 == 2;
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
        int i3 = gl.q.x;
        s12 s12Var = this.b;
        float width = s12Var.c.getWidth();
        float height = s12Var.c.getHeight();
        float[] fArr = this.V;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.m1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
        float textureHeight = this.Q.getTextureHeight(f2, f3) / this.Q.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.l1;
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
            this.n1 = f12 - this.Q.getTranslationY();
            this.o1 = (height * f) + (((f5 + f3) * f9) - this.Q.getTranslationY());
            this.q1 = f11 - this.Q.getTranslationX();
            this.p1 = (width * f) + (((f4 + f2) * f9) - this.Q.getTranslationX());
        } else {
            i = (int) f2;
            i2 = (int) f3;
            x52Var.getTextureView().setScaleX(1.0f);
            this.Q.getTextureView().setScaleY(1.0f);
            this.n1 = 0.0f;
            this.o1 = height;
            this.q1 = 0.0f;
            this.p1 = width;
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
        HashMap hashMap = v1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                rp6 rp6Var = (rp6) ((Map.Entry) it.next()).getValue();
                rp6Var.N = j;
                rp6Var.M = j > 0;
                rp6Var.R = false;
            }
        }
        E(getSelectedItemsCount());
        if (W(false)) {
            A0();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        s12 s12Var = this.b;
        if (s12Var.B0 == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            o52 o52Var = this.F;
            int childCount = o52Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = o52Var.getChildAt(i);
                if (childAt instanceof ba8) {
                    ba8 ba8Var = (ba8) childAt;
                    float f3 = 1.0f + f2;
                    ba8Var.getCheckBox().setScaleX(f3);
                    ba8Var.getCheckBox().setScaleY(f3);
                }
            }
        }
        super.setTranslationY(f);
        s12Var.b.invalidate();
        invalidate();
    }

    public final void t0(qb0 qb0Var, TLRPC.VideoSize videoSize, long j) {
        s12 s12Var = this.b;
        ob0 ob0Var = new ob0(s12Var.O1, s12Var.K1);
        wo5 wo5Var = s12Var.K1;
        ob0Var.R = wo5Var == null || wo5Var.c != 2;
        s12Var.Z1.presentFragment(ob0Var);
        if (qb0Var != null) {
            ob0Var.o0(qb0Var);
        }
        if (videoSize != null) {
            ob0Var.p0(videoSize);
        }
        if (j != 0) {
            ob0Var.n0(j);
        }
        ob0Var.J = new i01((Object) this, (Object) ob0Var, (byte) 25);
    }

    @Override // k12
    public final void u() {
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.setVisibility(8);
        }
        for (Map.Entry entry : v1.entrySet()) {
            if (entry.getValue() instanceof rp6) {
                ((rp6) entry.getValue()).getClass();
            }
        }
        this.H.f();
    }

    public final void u0() {
        s12 s12Var = this.b;
        if (!s12Var.c4 && this.w0 && CameraView.isCameraAllowed()) {
            if (this.Q == null) {
                boolean z = !l96.e(360928);
                Context context = getContext();
                Boolean bool = this.p0;
                x52 x52Var = new x52(this, context, bool != null ? bool.booleanValue() : s12Var.R3, z);
                this.Q = x52Var;
                org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
                x52Var.setRecordFile(gl.t0((eVar instanceof cv1) && ((cv1) eVar).y()));
                this.Q.setFocusable(true);
                this.Q.setFpsLimit(30);
                this.Q.setOutlineProvider(new dl0(this, (byte) 4));
                this.Q.setClipToOutline(true);
                this.Q.setContentDescription(sc6.M0(2131754847, null));
                ex0 ex0Var = s12Var.c;
                x52 x52Var2 = this.Q;
                int i = this.L0;
                ex0Var.addView(x52Var2, 1, new FrameLayout.LayoutParams(i, i));
                this.Q.setDelegate(new q52(this));
                this.Q.setAlpha(this.w0 ? 1.0f : 0.2f);
                this.Q.setEnabled(this.w0);
                if (this.O) {
                    this.Q.setVisibility(8);
                }
                if (!this.c0) {
                    V();
                }
                o52 o52Var = this.F;
                if (o52Var != null) {
                    o52Var.invalidate();
                }
                invalidate();
            }
            o6d o6dVar = this.m0;
            if (o6dVar != null) {
                o6dVar.b(false, 0.0f);
                this.C0 = 0.0f;
            }
            if (this.c0) {
                return;
            }
            this.Q.setTranslationX(this.V[0]);
        }
    }

    @Override // k12
    public final void v() {
        byte b = 1;
        this.O = true;
        o52 o52Var = this.F;
        int childCount = o52Var.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            if (o52Var.getChildAt(i) instanceof v98) {
                p0();
                break;
            } else {
                this.R.i();
                i++;
            }
        }
        ViewPropertyAnimator viewPropertyAnimator = this.r1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator withEndAction = this.y.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43.j).withEndAction(new e52(this, b));
        this.r1 = withEndAction;
        withEndAction.start();
        m0();
    }

    @Override // k12
    public final void w(float f) {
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

    public final void w0(boolean z) {
        o6d o6dVar = this.m0;
        if (o6dVar.getTag() != null && z) {
            Runnable runnable = this.o0;
            if (runnable != null) {
                gl.r(runnable);
            }
            e52 e52Var = new e52(this, (byte) 2);
            this.o0 = e52Var;
            gl.e3(e52Var, 2000L);
            return;
        }
        if (o6dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.n0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            byte b = 1;
            o6dVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.n0 = animatorSet2;
            animatorSet2.setDuration(180L);
            this.n0.playTogether(ObjectAnimator.ofFloat(o6dVar, (Property<o6d, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.n0.addListener(new n52(this, b));
            this.n0.start();
            if (z) {
                e52 e52Var2 = new e52(this, (byte) 3);
                this.o0 = e52Var2;
                gl.e3(e52Var2, 2000L);
            }
        }
    }

    @Override // k12
    public final void x(int i) {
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
            this.e1.a(!s12Var.W1, true);
            return;
        }
        if ((i == 0 || i == 1) && s12Var.P3 > 0 && w1.size() > 1 && (T0 = s12Var.T0()) != null && !fd2.N(T0) && T0.slowmode_enabled) {
            ij.L(getContext(), sc6.M0(2131745030, null), sc6.M0(2131745022, null), null, null, this.a).o();
            return;
        }
        kqb kqbVar = this.a;
        HashMap hashMap = v1;
        final byte b = 0;
        if (i == 0) {
            y57 y57Var = s12Var.E3;
            org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
            if (y57Var == null && (eVar instanceof cv1) && ((cv1) eVar).W7()) {
                ij.J(getContext(), ((cv1) eVar).a(), new a52(this, b), kqbVar);
                return;
            } else {
                ij.X(s12Var.G3, s12Var.W0(), s12Var.S0() + hashMap.size(), new gfc(this) { // from class: b52
                    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                    {
                        this.b = this;
                    }

                    @Override // gfc
                    public final void a(Object obj) {
                        byte b2 = b;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                        Long l = (Long) obj;
                        switch (b2) {
                            case 0:
                                boolean z3 = ChatAttachAlertPhotoLayout.t1;
                                s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                                s12Var2.F0();
                                s12Var2.W3.z0(7, false, true, 0, 0, 0L, s12Var2.b1(), false, l.longValue());
                                break;
                            default:
                                boolean z4 = ChatAttachAlertPhotoLayout.t1;
                                s12 s12Var3 = chatAttachAlertPhotoLayout.b;
                                s12Var3.F0();
                                s12Var3.W3.z0(4, true, true, 0, 0, 0L, s12Var3.b1(), false, l.longValue());
                                break;
                        }
                    }
                });
                return;
            }
        }
        if (i == 1) {
            y57 y57Var2 = s12Var.E3;
            org.telegram.ui.ActionBar.e eVar2 = s12Var.Z1;
            if (y57Var2 == null && (eVar2 instanceof cv1) && ((cv1) eVar2).W7()) {
                ij.J(getContext(), ((cv1) eVar2).a(), new a52(this, c4 == true ? 1 : 0), kqbVar);
                return;
            }
            int i2 = s12Var.G3;
            long W0 = s12Var.W0();
            int S0 = s12Var.S0() + hashMap.size();
            final char c5 = c3 == true ? 1 : 0;
            ij.X(i2, W0, S0, new gfc(this) { // from class: b52
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // gfc
                public final void a(Object obj) {
                    byte b2 = c5;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    Long l = (Long) obj;
                    switch (b2) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.t1;
                            s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                            s12Var2.F0();
                            s12Var2.W3.z0(7, false, true, 0, 0, 0L, s12Var2.b1(), false, l.longValue());
                            break;
                        default:
                            boolean z4 = ChatAttachAlertPhotoLayout.t1;
                            s12 s12Var3 = chatAttachAlertPhotoLayout.b;
                            s12Var3.F0();
                            s12Var3.W3.z0(4, true, true, 0, 0, 0L, s12Var3.b1(), false, l.longValue());
                            break;
                    }
                }
            });
            return;
        }
        a62 a62Var = this.H;
        o52 o52Var = this.F;
        if (i == 3) {
            i62 i62Var = s12Var.k2;
            if (i62Var != null) {
                i62Var.O();
            }
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((rp6) ((Map.Entry) it.next()).getValue()).M) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            final boolean z3 = !z2;
            gl.e3(new Runnable(this) { // from class: c52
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
                            boolean z5 = ChatAttachAlertPhotoLayout.t1;
                            s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                            a8 a8Var = chatAttachAlertPhotoLayout.Z0;
                            a8Var.setText(sc6.M0(z4 ? 2131751387 : 2131751111, null));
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
                            boolean z6 = ChatAttachAlertPhotoLayout.t1;
                            a8 a8Var2 = chatAttachAlertPhotoLayout.b1;
                            a8Var2.setText(sc6.M0(z4 ? 2131745340 : 2131745341, null));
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
                if (entry.getValue() instanceof rp6) {
                    rp6 rp6Var = (rp6) entry.getValue();
                    rp6Var.M = z3;
                    rp6Var.R = false;
                    arrayList.add(Integer.valueOf(rp6Var.C));
                }
            }
            o52Var.N(new d52(b, arrayList, z3));
            if (s12Var.v2 != this) {
                a62Var.f();
            }
            i62 i62Var2 = s12Var.k2;
            if (i62Var2 != null) {
                i62Var2.w.invalidate();
                return;
            }
            return;
        }
        if (i == 2) {
            i62 i62Var3 = s12Var.k2;
            if (i62Var3 != null) {
                i62Var3.O();
            }
            Iterator it2 = hashMap.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((rp6) ((Map.Entry) it2.next()).getValue()).c()) {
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
            gl.e3(new Runnable(this) { // from class: c52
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
                            boolean z5 = ChatAttachAlertPhotoLayout.t1;
                            s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                            a8 a8Var = chatAttachAlertPhotoLayout.Z0;
                            a8Var.setText(sc6.M0(z42 ? 2131751387 : 2131751111, null));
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
                            boolean z6 = ChatAttachAlertPhotoLayout.t1;
                            a8 a8Var2 = chatAttachAlertPhotoLayout.b1;
                            a8Var2.setText(sc6.M0(z42 ? 2131745340 : 2131745341, null));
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
                if (entry2.getValue() instanceof rp6) {
                    rp6 rp6Var2 = (rp6) entry2.getValue();
                    rp6Var2.z = Boolean.valueOf(z4);
                    rp6Var2.R = false;
                    arrayList2.add(Integer.valueOf(rp6Var2.C));
                }
            }
            o52Var.N(new d52(c == true ? 1 : 0, arrayList2, z4));
            if (s12Var.v2 != this) {
                a62Var.f();
            }
            i62 i62Var4 = s12Var.k2;
            if (i62Var4 != null) {
                i62Var4.w.invalidate();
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
                b2b.j1(getContext(), getStarsPrice(), true, new c(this, (byte) 28), this.a);
                return;
            }
            if (i >= 10) {
                hp6 hp6Var = (hp6) this.W0.get(i - 10);
                this.U0 = hp6Var;
                hp6 hp6Var2 = this.V0;
                TextView textView = this.y;
                if (hp6Var == hp6Var2) {
                    textView.setText(sc6.M0(2131752195, null));
                } else {
                    textView.setText(hp6Var.c);
                }
                a62Var.f();
                this.w.f();
                this.G.g1(0, -(o52Var.getPaddingTop() - getTopScrollOffset()));
                return;
            }
            return;
        }
        try {
            if (s0()) {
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
            yc4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x0() {
        s52 s52Var = this.x;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = s52Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        Object[] objArr = 0;
        if (this.w0) {
            ArrayList arrayList = s0() ? MediaController.c2 : MediaController.d2;
            ArrayList arrayList2 = new ArrayList(arrayList);
            this.W0 = arrayList2;
            Collections.sort(arrayList2, new i52(arrayList, objArr == true ? 1 : 0));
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
            hp6 hp6Var = (hp6) this.W0.get(i);
            kc kcVar = new kc(getContext(), hp6Var.d, hp6Var.c, hp6Var.e.size(), this.a);
            s52Var.getPopupLayout().addView(kcVar);
            kcVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
        }
    }

    @Override // k12
    public final void y() {
        s12 s12Var = this.b;
        U(s12Var != null && (s12Var.Z1 instanceof cv1));
    }

    public final void y0() {
        o52 o52Var = this.F;
        if (o52Var != null) {
            for (int i = 0; i < o52Var.getChildCount(); i++) {
                View childAt = o52Var.getChildAt(i);
                if (childAt instanceof ba8) {
                    ((ba8) childAt).a.invalidate();
                }
            }
        }
    }

    public final void z0() {
        ArrayList arrayList;
        if (this.b.Z1 instanceof cv1) {
            o52 o52Var = this.F;
            int childCount = o52Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = w1;
                if (i >= childCount) {
                    break;
                }
                View childAt = o52Var.getChildAt(i);
                if (childAt instanceof ba8) {
                    ba8 ba8Var = (ba8) childAt;
                    rp6 c0 = c0(((Integer) ba8Var.getTag()).intValue());
                    if (c0 != null) {
                        ba8Var.setNum(arrayList.indexOf(Integer.valueOf(c0.C)));
                    }
                }
                i++;
            }
            o52 o52Var2 = this.r;
            int childCount2 = o52Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = o52Var2.getChildAt(i2);
                if (childAt2 instanceof ba8) {
                    ba8 ba8Var2 = (ba8) childAt2;
                    rp6 c02 = c0(((Integer) ba8Var2.getTag()).intValue());
                    if (c02 != null) {
                        ba8Var2.setNum(arrayList.indexOf(Integer.valueOf(c02.C)));
                    }
                }
            }
        }
    }
}
