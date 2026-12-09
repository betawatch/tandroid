package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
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
import android.view.ViewOutlineProvider;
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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class ChatAttachAlertPhotoLayout extends t22 implements zu7 {
    public static boolean J1;
    public static final ArrayList K1 = new ArrayList();
    public static final HashMap L1 = new HashMap();
    public static final ArrayList M1 = new ArrayList();
    public static int N1 = -1;
    public static final tm4 O1 = new tm4((byte) 3);
    public Boolean A0;
    public ObjectAnimator A1;
    public final TextView B0;
    public boolean B1;
    public final TextView C0;
    public float C1;
    public final ImageView D0;
    public float D1;
    public boolean E0;
    public float E1;
    public boolean F0;
    public float F1;
    public boolean G0;
    public float G1;
    public boolean H0;
    public ViewPropertyAnimator H1;
    public boolean I0;
    public int I1;
    public final boolean J;
    public boolean J0;
    public final b72 K;
    public boolean K0;
    public final xs L;
    public boolean L0;
    public final q72 M;
    public float M0;
    public final g72 N;
    public float N0;
    public final TextView O;
    public boolean O0;
    public final Drawable P;
    public boolean P0;
    public final b72 Q;
    public final Rect Q0;
    public final is0 R;
    public float R0;
    public final q72 S;
    public boolean S0;
    public final n54 T;
    public boolean T0;
    public final mg9 U;
    public boolean U0;
    public int V;
    public boolean V0;
    public boolean W;
    public int W0;
    public int X0;
    public byte Y0;
    public boolean Z0;
    public byte a0;
    public boolean a1;
    public int b0;
    public boolean b1;
    public boolean c0;
    public boolean c1;
    public AnimatorSet d0;
    public boolean d1;
    public l72 e0;
    public int e1;
    public final m72 f0;
    public uw4 f1;
    public final j72 g0;
    public uw4 g1;
    public final ImageView[] h0;
    public ArrayList h1;
    public boolean i0;
    public xx4 i1;
    public final float[] j0;
    public xx4 j1;
    public final int[] k0;
    public final o62 k1;
    public float l0;
    public final n72 l1;
    public float m0;
    public boolean m1;
    public boolean n0;
    public final c8 n1;
    public boolean o0;
    public final c8 o1;
    public boolean p0;
    public final c8 p1;
    public float q0;
    public final c8 q1;
    public final int[] r0;
    public final c8 r1;
    public int s0;
    public final qb7 s1;
    public y62 t0;
    public final boolean t1;
    public final DecelerateInterpolator u0;
    public final po u1;
    public final kd v0;
    public boolean v1;
    public final ShutterButton w0;
    public final e72 w1;
    public final wcd x0;
    public final vh x1;
    public AnimatorSet y0;
    public hu6 y1;
    public Runnable z0;
    public final o62 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatAttachAlertPhotoLayout(f32 f32Var, Context context, boolean z, boolean z2, iwb iwbVar) {
        super(f32Var, iwbVar, context);
        this.h0 = new ImageView[2];
        this.j0 = new float[2];
        this.k0 = new int[2];
        byte b = 5;
        this.r0 = new int[5];
        this.u0 = new DecelerateInterpolator(1.5f);
        this.A0 = null;
        this.Q0 = new Rect();
        int M = bm.M(80.0f);
        this.W0 = M;
        this.X0 = M;
        byte b2 = 3;
        this.Y0 = (byte) 3;
        this.k1 = new o62(this, (byte) 4);
        n72 n72Var = new n72(this);
        this.l1 = n72Var;
        final byte b3 = 1;
        this.m1 = true;
        this.u1 = new po((int[]) null);
        this.w1 = new e72(this);
        this.z1 = new o62(this, b);
        this.t1 = z;
        this.J = z2;
        ArrayList arrayList = by4.a().c;
        if (!arrayList.contains(n72Var)) {
            arrayList.add(n72Var);
        }
        dv7.e().b(this, dv7.q4);
        fz fzVar = f32Var.b;
        f32 f32Var2 = this.d;
        byte b4 = 0;
        this.v1 = f32Var2.Z1 != 0;
        g72 g72Var = new g72(this, context, f32Var2.g2.x(), iwbVar, (byte) 0);
        this.N = g72Var;
        g72Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = nwb.j5;
        lxb.X(textView, i, iwbVar);
        textView.setText(kh6.M0(2131752196, null));
        textView.setTypeface(bm.o());
        Drawable e = k10.e(context, R.drawable.ic_arrow_drop_down);
        this.P = e;
        lxb.x(this, e, i, iwbVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, bm.M(10.0f), 0);
        g72Var.addView(textView, k1f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.F(true);
        j0(false);
        qb7 qb7Var = new qb7(context, R.raw.position_below, kh6.M0(2131752534, null), R.raw.position_above, kh6.M0(2131752533, null), iwbVar);
        this.s1 = qb7Var;
        qb7Var.a(!this.d.h1, false);
        this.r1 = this.d.q2.e(7, R.drawable.msg_view_file, kh6.M0(2131753942, null));
        this.d.q2.a(5);
        this.d.q2.e(4, R.drawable.msg_openin, kh6.M0(2131747462, null));
        this.o1 = this.d.q2.e(1, R.drawable.msg_filehq, kh6.M0(2131745249, null));
        this.d.q2.e(0, R.drawable.msg_ungroup, kh6.M0(2131745248, null));
        this.d.q2.a(6);
        this.n1 = this.d.q2.e(3, R.drawable.msg_spoiler, kh6.M0(2131751112, null));
        this.p1 = this.d.q2.e(2, R.drawable.menu_quality_hd, kh6.M0(2131745285, null));
        t7 t7Var = this.d.q2;
        t7Var.q();
        qb7Var.setMinimumWidth(bm.M(196.0f));
        qb7Var.setTag(8);
        t7Var.b.addView(qb7Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) qb7Var.getLayoutParams();
        if (kh6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = bm.M(48.0f);
        qb7Var.setLayoutParams(layoutParams);
        qb7Var.setOnClickListener(new u6(t7Var, b2));
        this.q1 = this.d.q2.e(9, R.drawable.menu_feature_paid, kh6.M0(2131747396, null));
        this.d.q2.setFitSubItems(true);
        b72 b72Var = new b72(this, context, iwbVar, b3);
        this.Q = b72Var;
        b72Var.setFastScrollEnabled(1);
        b72Var.setFastScrollVisible(true);
        b72Var.getFastScroll().setAlpha(0.0f);
        b72Var.getFastScroll().a = false;
        b72Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        b72Var.getFastScroll().setClipToOutline(true);
        b72Var.getFastScroll().i0 = this.d.N0();
        q72 q72Var = new q72(this, context, z2);
        this.S = q72Var;
        b72Var.setAdapter(q72Var);
        zf9 b5 = b72Var.getRecycledViewPool().b(0);
        b5.b = (byte) 64;
        ArrayList arrayList2 = b5.a;
        while (arrayList2.size() > 64) {
            bh4.v(1, arrayList2);
        }
        this.Q.i(new o72(this));
        b72 b72Var2 = this.Q;
        m72 m72Var = new m72(this, b72Var2);
        this.f0 = m72Var;
        b72Var2.i(m72Var);
        q72 q72Var2 = this.S;
        for (int i2 = 0; i2 < 8; i2++) {
            q72Var2.h.add(q72Var2.L());
        }
        q72Var2.getClass();
        this.Q.setClipToPadding(false);
        this.Q.setItemAnimator(null);
        this.Q.setLayoutAnimation(null);
        this.Q.setVerticalScrollBarEnabled(false);
        lxb.H(this.Q, nwb.A5, iwbVar);
        addView(this.Q, k1f.d(-1, -1.0f, dv7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.Q.setOnScrollListener(new h72(this, b4));
        byte b6 = 2;
        is0 is0Var = new is0(this, this.W0, b6);
        this.R = is0Var;
        is0Var.O = new ls1(this, b6);
        this.Q.setLayoutManager(is0Var);
        b72 b72Var3 = this.Q;
        vh vhVar = new vh(this, z2, iwbVar, b);
        this.x1 = vhVar;
        b72Var3.setOnItemClickListener(vhVar);
        this.Q.setOnItemLongClickListener(new p62(this, b6));
        mg9 mg9Var = new mg9(new a55(this, (byte) 16));
        this.U = mg9Var;
        this.Q.F.add(mg9Var);
        setBlur3Capture(this.Q);
        this.n = true;
        n54 n54Var = new n54(context, iwbVar);
        this.T = n54Var;
        n54Var.setText(kh6.M0(2131747850, null));
        n54Var.setOnTouchListener(null);
        n54Var.setTextSize(16);
        addView(n54Var, k1f.c(-2.0f, -1));
        if (this.m1) {
            n54Var.b();
        } else {
            n54Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        j72 j72Var = new j72(context, paint);
        this.g0 = j72Var;
        bm.W3(j72Var, false, 1.0f, true, false);
        j72Var.setBackgroundResource(R.drawable.system);
        j72Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        j72Var.setTextSize(1, 15.0f);
        j72Var.setTypeface(bm.o());
        j72Var.setAlpha(0.0f);
        j72Var.setTextColor(-1);
        j72Var.setPadding(bm.M(24.0f), bm.M(5.0f), bm.M(10.0f), bm.M(5.0f));
        fzVar.addView(j72Var, k1f.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        kd kdVar = new kd((byte) 11, context, (Object) this);
        this.v0 = kdVar;
        kdVar.setVisibility(8);
        kdVar.setAlpha(0.0f);
        fzVar.addView(kdVar, k1f.e(-1, dv7.J1, 83));
        TextView textView2 = new TextView(context);
        this.B0 = textView2;
        textView2.setBackgroundResource(R.drawable.photos_rounded);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(bm.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.photos_arrow, 0);
        textView2.setCompoundDrawablePadding(bm.M(4.0f));
        textView2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        fzVar.addView(textView2, k1f.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: n62
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l72 l72Var;
                l72 l72Var2;
                byte b7 = b3;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b7) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (l72Var = chatAttachAlertPhotoLayout.e0) != null && l72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
                            String currentFlashMode = chatAttachAlertPhotoLayout.e0.getCameraSession().getCurrentFlashMode();
                            String nextFlashMode = chatAttachAlertPhotoLayout.e0.getCameraSession().getNextFlashMode();
                            if (!currentFlashMode.equals(nextFlashMode)) {
                                chatAttachAlertPhotoLayout.e0.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                chatAttachAlertPhotoLayout.i0 = true;
                                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
                                ImageView imageView = imageViewArr[0];
                                if (imageView == view) {
                                    imageView = imageViewArr[1];
                                }
                                imageView.setVisibility(0);
                                ChatAttachAlertPhotoLayout.H0(imageView, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, bm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, -bm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(t63.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView));
                                animatorSet.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        boolean z4 = ChatAttachAlertPhotoLayout.J1;
                        if (chatAttachAlertPhotoLayout.e0 != null) {
                            chatAttachAlertPhotoLayout.C0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                            break;
                        }
                        break;
                    default:
                        boolean z5 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.E0 && (l72Var2 = chatAttachAlertPhotoLayout.e0) != null && l72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new a72(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        wcd wcdVar = new wcd(context);
        this.x0 = wcdVar;
        wcdVar.setVisibility(8);
        wcdVar.setAlpha(0.0f);
        fzVar.addView(wcdVar, k1f.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        wcdVar.setDelegate(new p62(this, (byte) 3));
        ShutterButton shutterButton = new ShutterButton(context);
        shutterButton.b = new DecelerateInterpolator();
        shutterButton.x = new fsa(shutterButton, b3);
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
        shutterButton.f = xsa.a;
        this.w0 = shutterButton;
        kdVar.addView(shutterButton, k1f.e(84, 84, 17));
        shutterButton.setDelegate(new z62(this, iwbVar, fzVar));
        shutterButton.setFocusable(true);
        shutterButton.setContentDescription(kh6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        kdVar.addView(imageView, k1f.e(48, 48, 21));
        final byte b7 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: n62
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l72 l72Var;
                l72 l72Var2;
                byte b72 = b7;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b72) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (l72Var = chatAttachAlertPhotoLayout.e0) != null && l72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
                            String currentFlashMode = chatAttachAlertPhotoLayout.e0.getCameraSession().getCurrentFlashMode();
                            String nextFlashMode = chatAttachAlertPhotoLayout.e0.getCameraSession().getNextFlashMode();
                            if (!currentFlashMode.equals(nextFlashMode)) {
                                chatAttachAlertPhotoLayout.e0.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                chatAttachAlertPhotoLayout.i0 = true;
                                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
                                ImageView imageView2 = imageViewArr[0];
                                if (imageView2 == view) {
                                    imageView2 = imageViewArr[1];
                                }
                                imageView2.setVisibility(0);
                                ChatAttachAlertPhotoLayout.H0(imageView2, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, bm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, -bm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(t63.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView2));
                                animatorSet.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        boolean z4 = ChatAttachAlertPhotoLayout.J1;
                        if (chatAttachAlertPhotoLayout.e0 != null) {
                            chatAttachAlertPhotoLayout.C0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                            break;
                        }
                        break;
                    default:
                        boolean z5 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.E0 && (l72Var2 = chatAttachAlertPhotoLayout.e0) != null && l72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new a72(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setContentDescription(kh6.M0(2131754747, null));
        int i3 = 0;
        while (i3 < b7) {
            this.h0[i3] = new ImageView(context);
            this.h0[i3].setScaleType(ImageView.ScaleType.CENTER);
            this.h0[i3].setVisibility(4);
            this.v0.addView(this.h0[i3], k1f.e(48, 48, 51));
            ImageView imageView2 = this.h0[i3];
            final Object[] objArr = null == true ? 1 : 0;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: n62
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l72 l72Var;
                    l72 l72Var2;
                    byte b72 = objArr;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    byte b8 = 0;
                    switch (b72) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.J1;
                            if (!chatAttachAlertPhotoLayout.i0 && (l72Var = chatAttachAlertPhotoLayout.e0) != null && l72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
                                String currentFlashMode = chatAttachAlertPhotoLayout.e0.getCameraSession().getCurrentFlashMode();
                                String nextFlashMode = chatAttachAlertPhotoLayout.e0.getCameraSession().getNextFlashMode();
                                if (!currentFlashMode.equals(nextFlashMode)) {
                                    chatAttachAlertPhotoLayout.e0.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                    chatAttachAlertPhotoLayout.i0 = true;
                                    ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
                                    ImageView imageView22 = imageViewArr[0];
                                    if (imageView22 == view) {
                                        imageView22 = imageViewArr[1];
                                    }
                                    imageView22.setVisibility(0);
                                    ChatAttachAlertPhotoLayout.H0(imageView22, nextFlashMode);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    Property property = View.TRANSLATION_Y;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, bm.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property, -bm.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(t63.f);
                                    animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView22));
                                    animatorSet.start();
                                    break;
                                }
                            }
                            break;
                        case 1:
                            boolean z4 = ChatAttachAlertPhotoLayout.J1;
                            if (chatAttachAlertPhotoLayout.e0 != null) {
                                chatAttachAlertPhotoLayout.C0(null, false, false);
                                CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                                break;
                            }
                            break;
                        default:
                            boolean z5 = ChatAttachAlertPhotoLayout.J1;
                            if (!chatAttachAlertPhotoLayout.E0 && (l72Var2 = chatAttachAlertPhotoLayout.e0) != null && l72Var2.isInited()) {
                                chatAttachAlertPhotoLayout.o0 = false;
                                chatAttachAlertPhotoLayout.e0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new a72(chatAttachAlertPhotoLayout, b8));
                                duration.start();
                                break;
                            }
                            break;
                    }
                }
            });
            this.h0[i3].setContentDescription("flash mode " + i3);
            i3++;
            b7 = 2;
        }
        TextView textView3 = new TextView(context);
        this.C0 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setText(kh6.M0(2131743856, null));
        textView3.setShadowLayer(bm.M(3.33333f), 0.0f, bm.M(0.666f), 1275068416);
        textView3.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        this.v0.addView(textView3, k1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        b72 b72Var4 = new b72(this, context, iwbVar, null == true ? 1 : 0);
        this.K = b72Var4;
        b72Var4.setVerticalScrollBarEnabled(true);
        q72 q72Var3 = new q72(this, context, false);
        this.M = q72Var3;
        b72Var4.setAdapter(q72Var3);
        for (int i4 = 0; i4 < 8; i4++) {
            q72Var3.h.add(q72Var3.L());
        }
        b72Var4.setClipToPadding(false);
        b72Var4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        b72Var4.setItemAnimator(null);
        b72Var4.setLayoutAnimation(null);
        b72Var4.setOverScrollMode(2);
        b72Var4.setVisibility(4);
        b72Var4.setAlpha(0.0f);
        fzVar.addView(b72Var4, k1f.c(80.0f, -1));
        xs xsVar = new xs((byte) 3, null == true ? 1 : 0, null == true ? 1 : 0);
        this.L = xsVar;
        b72Var4.setLayoutManager(xsVar);
        b72Var4.setOnItemClickListener(new m5((byte) 2));
    }

    public static void H0(ImageView imageView, String str) {
        str.getClass();
        switch (str) {
            case "on":
                imageView.setImageResource(R.drawable.flash_on);
                imageView.setContentDescription(kh6.M0(2131754909, null));
                break;
            case "off":
                imageView.setImageResource(R.drawable.flash_off);
                imageView.setContentDescription(kh6.M0(2131754910, null));
                break;
            case "auto":
                imageView.setImageResource(R.drawable.flash_auto);
                imageView.setContentDescription(kh6.M0(2131754911, null));
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopScrollOffset() {
        return this.d.l0() + this.I1;
    }

    public static boolean h0() {
        HashMap hashMap = L1;
        if (hashMap.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (entry.getValue() instanceof hu6) {
                hu6 hu6Var = (hu6) entry.getValue();
                if (hu6Var.d() && hu6Var.i()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean i0() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = M1;
            if (i >= arrayList.size()) {
                break;
            }
            Object obj = L1.get(arrayList.get(i));
            if (!TextUtils.isEmpty(obj instanceof hu6 ? ((hu6) obj).a : obj instanceof lu6 ? ((lu6) obj).I : null)) {
                i2++;
            }
            i++;
        }
        return i2 <= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlertKeepScreenOn(boolean z) {
        Window window = this.d.getWindow();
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

    public static boolean u0() {
        HashMap hashMap = L1;
        if (hashMap.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if ((entry.getValue() instanceof hu6) && ((hu6) entry.getValue()).d()) {
                return true;
            }
        }
        return false;
    }

    public static void x0() {
        if (by4.a().d == null) {
            MediaController.R();
        }
    }

    public final void A0(boolean z) {
        l72 l72Var;
        l72 l72Var2 = this.e0;
        if (l72Var2 == null || this.d0 != null) {
            return;
        }
        f32 f32Var = this.d;
        if (f32Var.N) {
            return;
        }
        l72Var2.initTexture();
        boolean J0 = J0();
        int i = 0;
        TextView textView = this.C0;
        if (J0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        boolean isEmpty = K1.isEmpty();
        TextView textView2 = this.B0;
        b72 b72Var = this.K;
        if (isEmpty) {
            textView2.setVisibility(4);
            b72Var.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            b72Var.setVisibility(0);
        }
        if (f32Var.j0().w && isFocusable()) {
            f32Var.j0().l();
        }
        wcd wcdVar = this.x0;
        wcdVar.setVisibility(0);
        wcdVar.setAlpha(0.0f);
        kd kdVar = this.v0;
        kdVar.setVisibility(0);
        kdVar.setTag(null);
        int[] iArr = this.r0;
        iArr[0] = 0;
        int i2 = this.W0;
        iArr[1] = i2;
        int M = bm.M(2.0f) + (i2 << 1);
        byte b = 2;
        iArr[2] = M;
        this.C1 = 0.0f;
        this.B1 = true;
        l72 l72Var3 = this.e0;
        if (l72Var3 != null) {
            l72Var3.setFpsLimit(-1);
        }
        f32Var.j(this);
        bm.l3(f32Var, false);
        setAlertKeepScreenOn(true);
        b72 b72Var2 = this.Q;
        ImageView[] imageViewArr = this.h0;
        if (z) {
            setCameraOpenProgress(0.0f);
            this.p0 = true;
            if (b72Var2 != null) {
                b72Var2.invalidate();
            }
            this.u1.d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(kdVar, (Property<kd, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(b72Var, (Property<b72, Float>) property, 1.0f));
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
            animatorSet.setInterpolator(t63.f);
            animatorSet.addListener(new a72(this, b));
            animatorSet.start();
        } else {
            setCameraOpenProgress(1.0f);
            kdVar.setAlpha(1.0f);
            textView2.setAlpha(1.0f);
            b72Var.setAlpha(1.0f);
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
            f32Var.d3.I();
            l72 l72Var4 = this.e0;
            if (l72Var4 != null) {
                l72Var4.setSystemUiVisibility(1028);
            }
        }
        this.n0 = true;
        m72 m72Var = this.f0;
        if (m72Var != null) {
            m72Var.e = -1;
        }
        l72 l72Var5 = this.e0;
        if (l72Var5 != null) {
            l72Var5.setImportantForAccessibility(2);
        }
        b72Var2.setImportantForAccessibility(4);
        b72Var2.invalidate();
        if (be6.e(360928) || (l72Var = this.e0) == null || !l72Var.isInited()) {
            return;
        }
        this.e0.showTexture(true, z);
    }

    @Override // t22
    public final void B() {
        l72 l72Var = this.e0;
        if (l72Var != null) {
            l72Var.setVisibility(8);
        }
        for (Map.Entry entry : L1.entrySet()) {
            if (entry.getValue() instanceof hu6) {
                ((hu6) entry.getValue()).getClass();
            }
        }
        this.S.f();
    }

    public final void B0() {
        if (bna.u0) {
            A0(true);
            return;
        }
        f32 f32Var = this.d;
        z22 z22Var = f32Var.d3;
        if (z22Var != null) {
            z22Var.x0(0, false, true, 0, 0, 0L, f32Var.w0(), false, 0L);
        }
    }

    @Override // t22
    public final void C() {
        this.c0 = true;
        byte b = 0;
        boolean z = ((this.d.I1 instanceof y72) || this.n0) ? false : true;
        if (!z) {
            b72 b72Var = this.Q;
            int childCount = b72Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                if (b72Var.getChildAt(i) instanceof rf8) {
                    G0();
                    break;
                } else {
                    this.f0.j();
                    i++;
                }
            }
        }
        ViewPropertyAnimator viewPropertyAnimator = this.H1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator withEndAction = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(t63.j).withEndAction(new o62(this, b));
        this.H1 = withEndAction;
        withEndAction.start();
        if (!z) {
            D0();
            return;
        }
        l72 l72Var = this.e0;
        v0(true);
        if (l72Var != null) {
            l72Var.setVisibility(4);
        }
    }

    public final void C0(hu6 hu6Var, boolean z, boolean z2) {
        int i;
        kw1 kw1Var;
        kw1 kw1Var2;
        int i2;
        List<Object> list;
        ArrayList arrayList = K1;
        f32 f32Var = this.d;
        if (hu6Var != null) {
            int i3 = hu6Var.C;
            arrayList.add(hu6Var);
            L1.put(Integer.valueOf(i3), hu6Var);
            M1.add(Integer.valueOf(i3));
            f32Var.m1(0);
            this.S.f();
            this.M.f();
            if (!z2 && arrayList.size() > 1) {
                R0(false);
                if (this.e0 != null) {
                    this.x0.b(false, 0.0f);
                    this.N0 = 0.0f;
                    this.e0.setZoom(0.0f);
                    CameraController.getInstance().startPreview(this.e0.getCameraSessionObject());
                    return;
                }
                return;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.F0 = true;
        org.telegram.ui.ActionBar.e eVar = f32Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = f32Var.k1;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        if (eVar != null) {
            PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.c);
            PhotoViewer.r0().U1(f32Var);
            PhotoViewer r0 = PhotoViewer.r0();
            int i4 = f32Var.W2;
            boolean z3 = f32Var.X2;
            r0.h = i4;
            r0.n = z3;
            if (f32Var.G0 && f32Var.H0) {
                kw1Var = (kw1) eVar2;
                i = 11;
            } else {
                if (f32Var.Z1 != 0) {
                    i = 1;
                } else if (eVar2 instanceof kw1) {
                    kw1Var = (kw1) eVar2;
                    i = 2;
                } else {
                    i = 5;
                }
                kw1Var = null;
            }
            boolean z4 = f32Var.I0;
            if (z4) {
                i = 13;
                kw1Var2 = null;
            } else {
                kw1Var2 = kw1Var;
            }
            int i5 = i;
            if (f32Var.Z1 != 0 || z4) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(hu6Var);
                i2 = 0;
                list = arrayList2;
            } else {
                List<Object> allPhotosArray = getAllPhotosArray();
                i2 = arrayList.size() - 1;
                list = allPhotosArray;
            }
            List<Object> list2 = list;
            kt5 kt5Var = f32Var.R0;
            if (kt5Var != null && hu6Var != null) {
                kt5Var.e = hu6Var.b;
            }
            PhotoViewer.r0().o1(list2, i2, i5, false, new c72(this, z), kw1Var2);
            PhotoViewer.r0().G1(f32Var.R0);
            if (f32Var.H0) {
                PhotoViewer.r0().V(null, null, false, f32Var.K0);
                PhotoViewer.r0().u1();
            }
        }
    }

    public final void D0() {
        try {
            if (this.e0 != null) {
                CameraController.getInstance().stopPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // t22
    public final void E(float f) {
        l72 l72Var = this.e0;
        if (l72Var != null) {
            l72Var.setAlpha(f);
            if (f != 0.0f && this.e0.getVisibility() != 0) {
                this.e0.setVisibility(0);
            } else {
                if (f != 0.0f || this.e0.getVisibility() == 4) {
                    return;
                }
                this.e0.setVisibility(4);
            }
        }
    }

    public final void E0() {
        if (this.d.W0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.h0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(t63.f).start();
        }
        ViewPropertyAnimator duration = this.D0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        t63 t63Var = t63.f;
        duration.setInterpolator(t63Var).start();
        this.C0.animate().alpha(1.0f).setDuration(150L).setInterpolator(t63Var).start();
        bm.U3(this.g0, false);
        bm.r(this.t0);
        this.t0 = null;
        bm.N3(bm.X(getContext()));
    }

    public final void F0() {
        try {
            j0(false);
            if (this.e0 != null) {
                CameraController.getInstance().startPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void G0() {
        if (this.o0) {
            try {
                Bitmap bitmap = this.e0.getTextureView().getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), this.e0.getMatrix(), true);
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

    @Override // t22
    public final void I(boolean z) {
        k0();
        l72 l72Var = this.e0;
        if (l72Var != null) {
            l72Var.invalidateOutline();
            this.e0.invalidate();
        }
    }

    public final void I0(int i, final boolean z) {
        PhotoViewer r0 = PhotoViewer.r0();
        if (i == -1) {
            i = r0.O4;
        }
        AbstractList abstractList = r0.g7;
        if (abstractList == null || abstractList.isEmpty() || i >= abstractList.size() || !(abstractList.get(i) instanceof hu6) || !((hu6) abstractList.get(i)).M) {
            return;
        }
        final hu6 hu6Var = (hu6) abstractList.get(i);
        this.Q.N(new vv2() { // from class: v62
            @Override // vv2
            public final void accept(Object obj) {
                View view = (View) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof xf8) {
                    xf8 xf8Var = (xf8) view;
                    if (xf8Var.getPhotoEntry() == hu6Var) {
                        xf8Var.d(z, Float.valueOf(250.0f));
                        xf8Var.g(ChatAttachAlertPhotoLayout.this.getStarsPrice(), ChatAttachAlertPhotoLayout.L1.size() > 1);
                    }
                }
            }
        });
    }

    @Override // t22
    public final void J(int i) {
        TLRPC.Chat h0;
        boolean z;
        boolean z2;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        f32 f32Var = this.d;
        if (i == 8) {
            f32Var.T0(!f32Var.h1, true);
            this.s1.a(!f32Var.h1, true);
            xta xtaVar = f32Var.h2;
            if (xtaVar != null) {
                xtaVar.w(true);
            }
            t7 t7Var = f32Var.q2;
            if (t7Var != null) {
                t7Var.p();
                return;
            }
            return;
        }
        if ((i == 0 || i == 1) && f32Var.W2 > 0 && M1.size() > 1 && (h0 = f32Var.h0()) != null && !we2.N(h0) && h0.slowmode_enabled) {
            dk.L(getContext(), kh6.M0(2131744974, null), kh6.M0(2131744966, null), null, null, this.c).o();
            return;
        }
        iwb iwbVar = this.c;
        HashMap hashMap = L1;
        final byte b = 0;
        if (i == 0) {
            pa7 pa7Var = f32Var.L2;
            org.telegram.ui.ActionBar.e eVar = f32Var.k1;
            if (pa7Var == null && (eVar instanceof kw1) && ((kw1) eVar).W7()) {
                dk.I(getContext(), ((kw1) eVar).a(), new p62(this, b), iwbVar);
                return;
            } else {
                dk.X(f32Var.N2, f32Var.k0(), f32Var.f0() + hashMap.size(), new glc(this) { // from class: q62
                    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                    {
                        this.b = this;
                    }

                    @Override // glc
                    public final void a(Object obj) {
                        byte b2 = b;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                        Long l = (Long) obj;
                        switch (b2) {
                            case 0:
                                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                                f32 f32Var2 = chatAttachAlertPhotoLayout.d;
                                f32Var2.C();
                                f32Var2.d3.x0(7, false, true, 0, 0, 0L, f32Var2.w0(), false, l.longValue());
                                break;
                            default:
                                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                                f32 f32Var3 = chatAttachAlertPhotoLayout.d;
                                f32Var3.C();
                                f32Var3.d3.x0(4, true, true, 0, 0, 0L, f32Var3.w0(), false, l.longValue());
                                break;
                        }
                    }
                });
                return;
            }
        }
        if (i == 1) {
            pa7 pa7Var2 = f32Var.L2;
            org.telegram.ui.ActionBar.e eVar2 = f32Var.k1;
            if (pa7Var2 == null && (eVar2 instanceof kw1) && ((kw1) eVar2).W7()) {
                dk.I(getContext(), ((kw1) eVar2).a(), new p62(this, c4 == true ? 1 : 0), iwbVar);
                return;
            }
            int i2 = f32Var.N2;
            long k0 = f32Var.k0();
            int f0 = f32Var.f0() + hashMap.size();
            final char c5 = c3 == true ? 1 : 0;
            dk.X(i2, k0, f0, new glc(this) { // from class: q62
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // glc
                public final void a(Object obj) {
                    byte b2 = c5;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    Long l = (Long) obj;
                    switch (b2) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.J1;
                            f32 f32Var2 = chatAttachAlertPhotoLayout.d;
                            f32Var2.C();
                            f32Var2.d3.x0(7, false, true, 0, 0, 0L, f32Var2.w0(), false, l.longValue());
                            break;
                        default:
                            boolean z4 = ChatAttachAlertPhotoLayout.J1;
                            f32 f32Var3 = chatAttachAlertPhotoLayout.d;
                            f32Var3.C();
                            f32Var3.d3.x0(4, true, true, 0, 0, 0L, f32Var3.w0(), false, l.longValue());
                            break;
                    }
                }
            });
            return;
        }
        q72 q72Var = this.S;
        b72 b72Var = this.Q;
        if (i == 3) {
            y72 y72Var = f32Var.w1;
            if (y72Var != null) {
                y72Var.g0();
            }
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((hu6) ((Map.Entry) it.next()).getValue()).M) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            final boolean z3 = !z2;
            bm.g3(new Runnable(this) { // from class: r62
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
                            boolean z5 = ChatAttachAlertPhotoLayout.J1;
                            f32 f32Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.n1;
                            c8Var.setText(kh6.M0(z4 ? 2131751388 : 2131751112, null));
                            if (!z4) {
                                c8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                f32Var2.q2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    f32Var2.q2.S(6);
                                    break;
                                }
                            } else {
                                c8Var.setIcon(R.drawable.msg_spoiler_off);
                                f32Var2.q2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    f32Var2.q2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.J1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.p1;
                            c8Var2.setText(kh6.M0(z4 ? 2131745284 : 2131745285, null));
                            if (!z4) {
                                c8Var2.setIcon(R.drawable.menu_quality_hd);
                                break;
                            } else {
                                c8Var2.setIcon(R.drawable.menu_quality_sd);
                                break;
                            }
                    }
                }
            }, 200L);
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : hashMap.entrySet()) {
                if (entry.getValue() instanceof hu6) {
                    hu6 hu6Var = (hu6) entry.getValue();
                    hu6Var.M = z3;
                    hu6Var.R = false;
                    arrayList.add(Integer.valueOf(hu6Var.C));
                }
            }
            b72Var.N(new s62(b, arrayList, z3));
            if (f32Var.H1 != this) {
                q72Var.f();
            }
            y72 y72Var2 = f32Var.w1;
            if (y72Var2 != null) {
                y72Var2.M.invalidate();
                return;
            }
            return;
        }
        if (i == 2) {
            y72 y72Var3 = f32Var.w1;
            if (y72Var3 != null) {
                y72Var3.g0();
            }
            Iterator it2 = hashMap.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((hu6) ((Map.Entry) it2.next()).getValue()).c()) {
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
            bm.g3(new Runnable(this) { // from class: r62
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
                            boolean z5 = ChatAttachAlertPhotoLayout.J1;
                            f32 f32Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.n1;
                            c8Var.setText(kh6.M0(z42 ? 2131751388 : 2131751112, null));
                            if (!z42) {
                                c8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                f32Var2.q2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    f32Var2.q2.S(6);
                                    break;
                                }
                            } else {
                                c8Var.setIcon(R.drawable.msg_spoiler_off);
                                f32Var2.q2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    f32Var2.q2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.J1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.p1;
                            c8Var2.setText(kh6.M0(z42 ? 2131745284 : 2131745285, null));
                            if (!z42) {
                                c8Var2.setIcon(R.drawable.menu_quality_hd);
                                break;
                            } else {
                                c8Var2.setIcon(R.drawable.menu_quality_sd);
                                break;
                            }
                    }
                }
            }, 200L);
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry2 : hashMap.entrySet()) {
                if (entry2.getValue() instanceof hu6) {
                    hu6 hu6Var2 = (hu6) entry2.getValue();
                    hu6Var2.z = Boolean.valueOf(z4);
                    hu6Var2.R = false;
                    arrayList2.add(Integer.valueOf(hu6Var2.C));
                }
            }
            b72Var.N(new s62(c == true ? 1 : 0, arrayList2, z4));
            if (f32Var.H1 != this) {
                q72Var.f();
            }
            y72 y72Var4 = f32Var.w1;
            if (y72Var4 != null) {
                y72Var4.M.invalidate();
                return;
            }
            return;
        }
        if (i != 4) {
            if (i == 7) {
                f32Var.s1(f32Var.H1 != f32Var.w1);
                return;
            }
            if (i == 9) {
                y7b.k1(getContext(), getStarsPrice(), true, new c(this, (byte) 28), this.c);
                return;
            }
            if (i >= 10) {
                uw4 uw4Var = (uw4) this.h1.get(i - 10);
                this.f1 = uw4Var;
                uw4 uw4Var2 = this.g1;
                TextView textView = this.O;
                if (uw4Var == uw4Var2) {
                    textView.setText(kh6.M0(2131752196, null));
                } else {
                    textView.setText(uw4Var.c);
                }
                f32Var.F(true);
                q72Var.f();
                this.M.f();
                this.R.g1(0, -(b72Var.getPaddingTop() - getTopScrollOffset()));
                return;
            }
            return;
        }
        try {
            if (J0()) {
                Intent intent = new Intent();
                intent.setType("video/*");
                intent.setAction("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
                Intent intent2 = new Intent("android.intent.action.PICK");
                intent2.setType("image/*");
                Intent createChooser = Intent.createChooser(intent2, null);
                createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
                byte b2 = f32Var.Z1;
                org.telegram.ui.ActionBar.e eVar3 = f32Var.k1;
                if (b2 != 0) {
                    eVar3.startActivityForResult(createChooser, 14);
                } else {
                    eVar3.startActivityForResult(createChooser, 1);
                }
            } else {
                Intent intent3 = new Intent("android.intent.action.PICK");
                intent3.setType("image/*");
                byte b3 = f32Var.Z1;
                org.telegram.ui.ActionBar.e eVar4 = f32Var.k1;
                if (b3 != 0) {
                    eVar4.startActivityForResult(intent3, 14);
                } else {
                    eVar4.startActivityForResult(intent3, 1);
                }
            }
            f32Var.W(true);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final boolean J0() {
        if (this.K0) {
            return true;
        }
        f32 f32Var = this.d;
        if (f32Var.G0) {
            return false;
        }
        return (f32Var.k1 instanceof kw1) || f32Var.c2 || f32Var.Z1 == 2;
    }

    @Override // t22
    public final void K() {
        f32 f32Var = this.d;
        j0(f32Var != null && (f32Var.k1 instanceof kw1));
    }

    public final void K0(yc0 yc0Var, TLRPC.VideoSize videoSize, long j) {
        f32 f32Var = this.d;
        wc0 wc0Var = new wc0(f32Var.V0, f32Var.R0);
        kt5 kt5Var = f32Var.R0;
        wc0Var.R = kt5Var == null || kt5Var.c != 2;
        f32Var.k1.presentFragment(wc0Var);
        if (yc0Var != null) {
            wc0Var.q0(yc0Var);
        }
        if (videoSize != null) {
            wc0Var.r0(videoSize);
        }
        if (j != 0) {
            wc0Var.p0(j);
        }
        wc0Var.J = new q11((Object) this, (Object) wc0Var, (byte) 25);
    }

    @Override // t22
    public final void L() {
        ShutterButton shutterButton = this.w0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.c1;
        l72 l72Var = this.e0;
        xsa xsaVar = xsa.a;
        xsa xsaVar2 = xsa.b;
        if (z) {
            if (l72Var != null && shutterButton.getState() == xsaVar2) {
                shutterButton.a(xsaVar);
            }
            this.c1 = false;
            return;
        }
        if (l72Var != null && shutterButton.getState() == xsaVar2) {
            E0();
            CameraController.getInstance().stopVideoRecording(this.e0.getCameraSession(), false);
            shutterButton.a(xsaVar);
        }
        if (this.n0) {
            p0(false);
        }
        v0(true);
    }

    public final void L0() {
        f32 f32Var = this.d;
        if (!f32Var.g3 && this.H0 && CameraView.isCameraAllowed()) {
            if (this.e0 == null) {
                boolean z = !be6.e(360928);
                Context context = getContext();
                Boolean bool = this.A0;
                l72 l72Var = new l72(this, context, bool != null ? bool.booleanValue() : f32Var.Y2, z);
                this.e0 = l72Var;
                org.telegram.ui.ActionBar.e eVar = f32Var.k1;
                l72Var.setRecordFile(bm.t0((eVar instanceof kw1) && ((kw1) eVar).z()));
                this.e0.setFocusable(true);
                this.e0.setFpsLimit(30);
                this.e0.setOutlineProvider(new km0(this, (byte) 4));
                this.e0.setClipToOutline(true);
                this.e0.setContentDescription(kh6.M0(2131754847, null));
                fz fzVar = f32Var.b;
                l72 l72Var2 = this.e0;
                int indexOfChild = fzVar.indexOfChild(f32Var.d) + 1;
                int i = this.W0;
                fzVar.addView(l72Var2, indexOfChild, new FrameLayout.LayoutParams(i, i));
                this.e0.setDelegate(new f72(this));
                this.e0.setAlpha(this.H0 ? 1.0f : 0.2f);
                this.e0.setEnabled(this.H0);
                if (this.c0) {
                    this.e0.setVisibility(8);
                }
                if (!this.n0) {
                    k0();
                }
                b72 b72Var = this.Q;
                if (b72Var != null) {
                    b72Var.invalidate();
                }
                invalidate();
            }
            wcd wcdVar = this.x0;
            if (wcdVar != null) {
                wcdVar.b(false, 0.0f);
                this.N0 = 0.0f;
            }
            if (this.n0) {
                return;
            }
            this.e0.setTranslationX(this.j0[0]);
        }
    }

    public final void M0(boolean z) {
        wcd wcdVar = this.x0;
        byte b = 1;
        if (wcdVar.getTag() != null && z) {
            Runnable runnable = this.z0;
            if (runnable != null) {
                bm.r(runnable);
            }
            o62 o62Var = new o62(this, b);
            this.z0 = o62Var;
            bm.g3(o62Var, 2000L);
            return;
        }
        if (wcdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.y0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            wcdVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.y0 = animatorSet2;
            animatorSet2.setDuration(180L);
            this.y0.playTogether(ObjectAnimator.ofFloat(wcdVar, (Property<wcd, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.y0.addListener(new a72(this, b));
            this.y0.start();
            if (z) {
                o62 o62Var2 = new o62(this, (byte) 2);
                this.z0 = o62Var2;
                bm.g3(o62Var2, 2000L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00e8, code lost:
    
        if (r3.getPaddingBottom() != (bm.M(48.0f) + r9.f)) goto L31;
     */
    @Override // t22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(int i, int i2) {
        this.d1 = true;
        byte b = this.Y0;
        f32 f32Var = this.d;
        byte b2 = 3;
        if (f32Var.m()) {
            this.Y0 = (byte) 4;
        } else if (f32Var.o()) {
            this.Y0 = (byte) 4;
        } else {
            this.Y0 = (byte) 3;
        }
        this.I1 = bm.M(48.0f) + f32Var.T.e;
        b72 b72Var = this.Q;
        ((FrameLayout.LayoutParams) b72Var.getLayoutParams()).topMargin = -this.I1;
        int M = (i - bm.M(4.0f)) - bm.M(4.0f);
        byte b3 = this.Y0;
        int i3 = M / b3;
        this.W0 = i3;
        if (this.X0 != i3 || b != b3) {
            this.X0 = i3;
            bm.f3(new o62(this, b2));
        }
        this.R.x1(Math.max(1, ((this.Y0 - 1) * bm.M(2.0f)) + (this.W0 * this.Y0)));
        q72 q72Var = this.S;
        int ceil = (int) Math.ceil((q72Var.b() - 1) / this.Y0);
        int M2 = this.b1 ? bm.M(400.0f) : op9.y(2.0f, ceil - 1, this.W0 * ceil);
        int N0 = f32Var.N0();
        int e = j07.e(6.0f, bh4.f(i2, M2, N0, f32Var.T.e) - bm.M(12.0f), 0);
        if (this.V != e) {
            this.V = e;
            q72Var.f();
        }
        int M3 = (((f32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) + N0) - bm.M(52.0f)) + this.I1;
        if (M3 < 0) {
            M3 = 0;
        }
        if (b72Var.getPaddingTop() == M3) {
        }
        b72Var.setPadding(bm.M(2.0f), M3, bm.M(2.0f), bm.M(48.0f) + this.f);
        this.O.setTextSize(17.0f);
        this.d1 = false;
    }

    public final void N0() {
        List list;
        g72 g72Var = this.N;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = g72Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.H0) {
            if (this.i1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean J0 = J0();
                xx4 xx4Var = this.i1;
                list = J0 ? xx4Var.h : xx4Var.i;
            }
            ArrayList arrayList = new ArrayList(list);
            this.h1 = arrayList;
            Collections.sort(arrayList, new s01(list, (byte) 2));
        } else {
            this.h1 = new ArrayList();
        }
        boolean isEmpty = this.h1.isEmpty();
        TextView textView = this.O;
        if (isEmpty) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.P, (Drawable) null);
            int size = this.h1.size();
            for (int i = 0; i < size; i++) {
                uw4 uw4Var = (uw4) this.h1.get(i);
                wc wcVar = new wc(getContext(), O1.S(uw4Var.d), uw4Var.c, uw4Var.e.length, this.c);
                g72Var.getPopupLayout().addView(wcVar);
                wcVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
            }
        }
        this.d.F(true);
    }

    @Override // t22
    public final void O() {
        f32 f32Var = this.d;
        if (!f32Var.isShowing() || f32Var.N || PhotoViewer.r0().V0()) {
            return;
        }
        j0(false);
    }

    public final void O0() {
        b72 b72Var = this.Q;
        if (b72Var != null) {
            for (int i = 0; i < b72Var.getChildCount(); i++) {
                View childAt = b72Var.getChildAt(i);
                if (childAt instanceof xf8) {
                    ((xf8) childAt).a.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
    
        if (((kw1) r2).z() == false) goto L45;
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
    @Override // t22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(int i) {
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
        f32 f32Var = this.d;
        if (i > 1) {
            pa7 pa7Var = f32Var.L2;
            t7 t7Var = f32Var.q2;
            if (pa7Var == null) {
                if (getStarsPrice() <= 0) {
                    t7Var.S(0);
                    z = true;
                } else {
                    t7Var.u(0);
                    z = false;
                }
                if (!this.L0 || getStarsPrice() > 0) {
                    t7Var.u(1);
                    z2 = false;
                    if (i != 0) {
                        f32Var.q2.u(4);
                    }
                    c8 c8Var = this.o1;
                    if (i <= 1) {
                        f32Var.q2.S(5);
                        f32Var.q2.S(7);
                        c8Var.setText(kh6.M0(2131745299, null));
                    } else {
                        f32Var.q2.u(5);
                        f32Var.q2.u(7);
                        if (i != 0) {
                            c8Var.setText(kh6.M0(2131745300, null));
                        }
                    }
                    if (i > 0 && getStarsPrice() <= 0) {
                        if (f32Var != null) {
                            org.telegram.ui.ActionBar.e eVar2 = f32Var.k1;
                            if (eVar2 instanceof kw1) {
                            }
                        }
                        z3 = true;
                        if (i > 0 || f32Var == null) {
                            j = 0;
                        } else {
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var.p1;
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
                                                CharSequence charSequence = ((hu6) selectedPhotos.get(selectedPhotosOrder.get(i6))).a;
                                                String charSequence2 = charSequence == null ? "" : charSequence.toString();
                                                if (f32Var.j0() != null && TextUtils.isEmpty(charSequence2) && i5 == 0) {
                                                    charSequence2 = f32Var.j0().getText().toString();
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
                                    if (z6 && (f32Var.k1 instanceof kw1)) {
                                        z4 = true;
                                        if (i > 0 && f32Var != null) {
                                            eVar = f32Var.k1;
                                            if ((eVar instanceof kw1) && we2.V(((kw1) eVar).e) && (chatFull = ((kw1) eVar).s8) != null && chatFull.paid_media_allowed) {
                                                z5 = true;
                                                if (z3) {
                                                    String M0 = kh6.M0(2131751112, null);
                                                    c8 c8Var2 = this.n1;
                                                    c8Var2.setText(M0);
                                                    c8Var2.setAnimatedIcon(R.raw.photo_spoiler);
                                                    f32Var.q2.u(3);
                                                } else if (f32Var != null) {
                                                    f32Var.q2.S(3);
                                                }
                                                if (f32Var != null) {
                                                    t7 t7Var2 = f32Var.q2;
                                                    if (getSelectedPhotosCount() == i) {
                                                        int selectedPhotosHighQualityCount = getSelectedPhotosHighQualityCount();
                                                        c8 c8Var3 = this.p1;
                                                        if (selectedPhotosHighQualityCount > 0) {
                                                            c8Var3.setText(kh6.M0(2131745284, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_sd);
                                                        } else {
                                                            c8Var3.setText(kh6.M0(2131745285, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_hd);
                                                        }
                                                        t7Var2.S(2);
                                                    } else {
                                                        t7Var2.u(2);
                                                    }
                                                }
                                                qb7 qb7Var = this.s1;
                                                if (z4) {
                                                    qb7Var.setVisibility(8);
                                                } else {
                                                    qb7Var.setVisibility(0);
                                                }
                                                if ((!z3 || z4) && (z2 || z)) {
                                                    f32Var.q2.S(6);
                                                } else {
                                                    f32Var.q2.u(6);
                                                }
                                                if (z5) {
                                                    f32Var.q2.u(9);
                                                    return;
                                                }
                                                c8 c8Var4 = this.q1;
                                                if (c8Var4 != null) {
                                                    long starsPrice = getStarsPrice();
                                                    if (starsPrice > j) {
                                                        c8Var4.setText(kh6.M0(2131747394, null));
                                                        c8Var4.setSubtext(kh6.G((int) starsPrice, "Stars", new Object[0]));
                                                    } else {
                                                        c8Var4.setText(kh6.M0(2131747396, null));
                                                        c8Var4.setSubtext(null);
                                                    }
                                                }
                                                this.Q.N(new m62(b));
                                                f32Var.q2.S(9);
                                                return;
                                            }
                                        }
                                        z5 = false;
                                        if (z3) {
                                        }
                                        if (f32Var != null) {
                                        }
                                        qb7 qb7Var2 = this.s1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        f32Var.q2.S(6);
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
                                    eVar = f32Var.k1;
                                    if (eVar instanceof kw1) {
                                        z5 = true;
                                        if (z3) {
                                        }
                                        if (f32Var != null) {
                                        }
                                        qb7 qb7Var22 = this.s1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        f32Var.q2.S(6);
                                        if (z5) {
                                        }
                                    }
                                }
                                z5 = false;
                                if (z3) {
                                }
                                if (f32Var != null) {
                                }
                                qb7 qb7Var222 = this.s1;
                                if (z4) {
                                }
                                if (z3) {
                                }
                                f32Var.q2.S(6);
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
                        if (f32Var != null) {
                        }
                        qb7 qb7Var2222 = this.s1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        f32Var.q2.S(6);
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
                    if (f32Var != null) {
                    }
                    qb7 qb7Var22222 = this.s1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    f32Var.q2.S(6);
                    if (z5) {
                    }
                } else {
                    t7Var.S(1);
                    z2 = true;
                    if (i != 0) {
                    }
                    c8 c8Var5 = this.o1;
                    if (i <= 1) {
                    }
                    if (i > 0) {
                        if (f32Var != null) {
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
                        if (f32Var != null) {
                        }
                        qb7 qb7Var222222 = this.s1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        f32Var.q2.S(6);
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
                    if (f32Var != null) {
                    }
                    qb7 qb7Var2222222 = this.s1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    f32Var.q2.S(6);
                    if (z5) {
                    }
                }
            }
        }
        t7 t7Var3 = f32Var.q2;
        t7 t7Var4 = f32Var.q2;
        t7Var3.u(0);
        if (i == 0) {
            t7Var4.S(4);
            t7Var4.u(1);
        } else if (this.L0 && getStarsPrice() <= 0 && f32Var.L2 == null) {
            t7Var4.S(1);
            z = false;
            z2 = true;
            if (i != 0) {
            }
            c8 c8Var52 = this.o1;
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
            if (f32Var != null) {
            }
            qb7 qb7Var22222222 = this.s1;
            if (z4) {
            }
            if (z3) {
            }
            f32Var.q2.S(6);
            if (z5) {
            }
        } else {
            t7Var4.u(1);
        }
        z = false;
        z2 = false;
        if (i != 0) {
        }
        c8 c8Var522 = this.o1;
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
        if (f32Var != null) {
        }
        qb7 qb7Var222222222 = this.s1;
        if (z4) {
        }
        if (z3) {
        }
        f32Var.q2.S(6);
        if (z5) {
        }
    }

    public final void P0() {
        ArrayList arrayList;
        if (this.d.k1 instanceof kw1) {
            b72 b72Var = this.Q;
            int childCount = b72Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = M1;
                if (i >= childCount) {
                    break;
                }
                View childAt = b72Var.getChildAt(i);
                if (childAt instanceof xf8) {
                    xf8 xf8Var = (xf8) childAt;
                    hu6 t0 = t0(((Integer) xf8Var.getTag()).intValue());
                    if (t0 != null) {
                        xf8Var.setNum(arrayList.indexOf(Integer.valueOf(t0.C)));
                    }
                }
                i++;
            }
            b72 b72Var2 = this.K;
            int childCount2 = b72Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = b72Var2.getChildAt(i2);
                if (childAt2 instanceof xf8) {
                    xf8 xf8Var2 = (xf8) childAt2;
                    hu6 t02 = t0(((Integer) xf8Var2.getTag()).intValue());
                    if (t02 != null) {
                        xf8Var2.setNum(arrayList.indexOf(Integer.valueOf(t02.C)));
                    }
                }
            }
        }
    }

    @Override // t22
    public final boolean Q(int i) {
        if (!this.n0) {
            return false;
        }
        if (i != 24 && i != 25 && i != 79 && i != 85) {
            return false;
        }
        ((z62) this.w0.getDelegate()).a();
        return true;
    }

    public final void Q0() {
        ArrayList arrayList;
        q72 q72Var;
        HashMap hashMap;
        f32 f32Var = this.d;
        org.telegram.ui.ActionBar.e eVar = f32Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = f32Var.k1;
        if (eVar instanceof kw1) {
            b72 b72Var = this.Q;
            int childCount = b72Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = M1;
                q72Var = this.S;
                hashMap = L1;
                if (i >= childCount) {
                    break;
                }
                View childAt = b72Var.getChildAt(i);
                if (childAt instanceof xf8) {
                    xf8 xf8Var = (xf8) childAt;
                    int S = RecyclerView.S(childAt);
                    if (q72Var.f && S > this.Y0) {
                        S--;
                    }
                    if (q72Var.d && this.f1 == this.g1) {
                        S--;
                    }
                    hu6 t0 = t0(S);
                    xf8Var.setHasSpoiler(t0 != null && t0.M);
                    xf8Var.setHighQuality(t0 != null && t0.c());
                    if ((eVar2 instanceof kw1) && f32Var.X2) {
                        xf8Var.c(t0 != null ? arrayList.indexOf(Integer.valueOf(t0.C)) : -1, t0 != null && hashMap.containsKey(Integer.valueOf(t0.C)), true);
                    } else {
                        xf8Var.c(-1, t0 != null && hashMap.containsKey(Integer.valueOf(t0.C)), true);
                    }
                }
                i++;
            }
            b72 b72Var2 = this.K;
            int childCount2 = b72Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = b72Var2.getChildAt(i2);
                if (childAt2 instanceof xf8) {
                    xf8 xf8Var2 = (xf8) childAt2;
                    int S2 = RecyclerView.S(childAt2);
                    if (q72Var.f && S2 > this.Y0) {
                        S2--;
                    }
                    if (q72Var.d && this.f1 == this.g1) {
                        S2--;
                    }
                    hu6 t02 = t0(S2);
                    xf8Var2.setHasSpoiler(t02 != null && t02.M);
                    xf8Var2.setHighQuality(t02 != null && t02.c());
                    if ((eVar2 instanceof kw1) && f32Var.X2) {
                        xf8Var2.c(t02 != null ? arrayList.indexOf(Integer.valueOf(t02.C)) : -1, t02 != null && hashMap.containsKey(Integer.valueOf(t02.C)), true);
                    } else {
                        xf8Var2.c(-1, t02 != null && hashMap.containsKey(Integer.valueOf(t02.C)), true);
                    }
                }
            }
        }
    }

    public final void R0(boolean z) {
        TextView textView = this.B0;
        if (textView != null) {
            f32 f32Var = this.d;
            byte b = f32Var.Z1;
            ny0 ny0Var = f32Var.v2;
            if (b != 0 || f32Var.c2 || f32Var.I0) {
                return;
            }
            HashMap hashMap = L1;
            Iterator it = hashMap.entrySet().iterator();
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                if (((hu6) ((Map.Entry) it.next()).getValue()).b) {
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
                textView.setText(kh6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    ny0Var.setText(kh6.G(max, "PhotosSelected", new Object[0]));
                }
            } else if (z3) {
                textView.setText(kh6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    ny0Var.setText(kh6.G(max, "MediaSelected", new Object[0]));
                }
            } else {
                textView.setText(kh6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    ny0Var.setText(kh6.G(max, "VideosSelected", new Object[0]));
                }
            }
            f32Var.N0 = max > 1;
            f32Var.F(true);
            this.b0 = max;
        }
    }

    @Override // t22
    public final void T(t22 t22Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.H1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.N.setVisibility(0);
        boolean z = t22Var instanceof y72;
        TextView textView = this.O;
        if (z) {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(t63.j);
            this.H1 = interpolator;
            interpolator.start();
        } else {
            o0();
            textView.setAlpha(1.0f);
        }
        f32 f32Var = this.d;
        f32Var.g2.setTitle("");
        f32Var.F(true);
        if (!z) {
            this.R.g1(0, 0);
        }
        k0();
        F0();
    }

    @Override // t22
    public final void U() {
        this.c0 = false;
        l72 l72Var = this.e0;
        if (l72Var != null) {
            l72Var.setVisibility(0);
        }
        if (this.G0) {
            this.G0 = false;
            j0(true);
        }
    }

    @Override // t22
    public final void V() {
        this.Q.C0(0);
    }

    @Override // t22
    public final void b0(hr hrVar) {
        hrVar.d(this.p0 || this.n0 || !this.S.e || this.a1 || this.b1);
        l72 l72Var = this.e0;
        hrVar.d((l72Var == null || !l72Var.isInited() || this.c0) ? false : true);
        hrVar.d(this.e0 != null);
    }

    @Override // t22
    public final void c(Editable editable) {
        Object obj;
        int i = 0;
        while (true) {
            ArrayList arrayList = M1;
            if (i >= arrayList.size()) {
                return;
            }
            if (i == 0) {
                Object obj2 = arrayList.get(i);
                HashMap hashMap = L1;
                Object obj3 = hashMap.get(obj2);
                if (obj3 instanceof hu6) {
                    hu6 clone = ((hu6) obj3).clone();
                    CharSequence[] charSequenceArr = {editable};
                    clone.n = dy6.d0(njc.t0).Y(charSequenceArr, false, true);
                    clone.a = charSequenceArr[0];
                    obj = clone;
                } else {
                    boolean z = obj3 instanceof lu6;
                    obj = obj3;
                    if (z) {
                        lu6 clone2 = ((lu6) obj3).clone();
                        CharSequence[] charSequenceArr2 = {editable};
                        clone2.n = dy6.d0(njc.t0).Y(charSequenceArr2, false, true);
                        clone2.I = charSequenceArr2[0];
                        obj = clone2;
                    }
                }
                hashMap.put(obj2, obj);
            }
            i++;
        }
    }

    @Override // t22
    public final boolean d() {
        return !this.n0;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.q4) {
            j0(false);
        }
    }

    @Override // t22
    public final boolean e() {
        Iterator it = L1.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof hu6) {
                if (((hu6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof lu6) && ((lu6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(hu6 hu6Var, int i) {
        Integer valueOf = Integer.valueOf(hu6Var.C);
        HashMap hashMap = L1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = M1;
        if (containsKey) {
            hu6Var.N = 0L;
            hu6Var.M = false;
            hu6Var.O = null;
            hu6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            R0(false);
            P0();
            if (i >= 0) {
                hu6Var.e();
                this.w1.X(i);
            }
            return indexOf;
        }
        hu6Var.N = getStarsPrice();
        hu6Var.M = getStarsPrice() > 0;
        hu6Var.R = false;
        if (u0()) {
            hu6Var.O = Boolean.valueOf(!h0());
        }
        hu6Var.z = Boolean.valueOf(hu6Var.c());
        boolean l0 = l0(true);
        hashMap.put(valueOf, hu6Var);
        arrayList.add(valueOf);
        if (l0) {
            Q0();
            return -1;
        }
        R0(true);
        return -1;
    }

    @Override // t22
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, rectF, this.Q, true);
        h(canvas, rectF, this.T, false);
    }

    public final void f0() {
        l72 l72Var = this.e0;
        if (l72Var != null) {
            if (!this.n0) {
                l72Var.setTranslationX(this.j0[0]);
            }
            int i = this.W0;
            int M = bm.M(2.0f) + (i << 1);
            if (this.n0) {
                return;
            }
            this.e0.setClipTop((int) this.l0);
            this.e0.setClipBottom((int) this.m0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
            if (layoutParams.height == M && layoutParams.width == i) {
                return;
            }
            layoutParams.width = i;
            layoutParams.height = M;
            this.e0.setLayoutParams(layoutParams);
            bm.f3(new kz1(this, layoutParams, (byte) 21));
        }
    }

    /* JADX WARN: Type inference failed for: r2v13, types: [int[], java.io.Serializable] */
    public final void g0() {
        xw4 xw4Var;
        int i;
        int i2;
        uw4 uw4Var;
        uw4 uw4Var2;
        if (this.j1 == null) {
            return;
        }
        if (PhotoViewer.r0().V0() && !MediaController.Z1) {
            bm.g3(this.k1, 500L);
            return;
        }
        xx4 xx4Var = this.j1;
        po poVar = null;
        this.j1 = null;
        uw4 uw4Var3 = this.f1;
        boolean z = uw4Var3 == this.g1;
        q72 q72Var = this.S;
        Object[] O = q72Var.O();
        is0 is0Var = this.R;
        int K0 = is0Var.K0();
        View m = K0 != -1 ? is0Var.m(K0) : null;
        b72 b72Var = this.Q;
        if (m != null) {
            i = tf9.y(m) - b72Var.getPaddingTop();
            if (K0 < O.length) {
                Object obj = O[K0];
                if ((obj instanceof xw4) && (uw4Var2 = this.f1) != null) {
                    xw4[] xw4VarArr = uw4Var2.e;
                    if (xw4VarArr.length > 0 && obj != xw4VarArr[0]) {
                        xw4Var = (xw4) obj;
                    }
                }
            }
            xw4Var = null;
        } else {
            xw4Var = null;
            i = 0;
            K0 = -1;
        }
        this.i1 = xx4Var;
        O1.d0(xx4Var, new t32((byte) 8));
        uw4 uw4Var4 = xx4Var == null ? null : J0() ? xx4Var.e : xx4Var.f;
        this.g1 = uw4Var4;
        uw4 uw4Var5 = this.f1;
        f32 f32Var = this.d;
        if (uw4Var5 == null || z || (f32Var != null && f32Var.H0)) {
            this.f1 = uw4Var4;
        } else {
            uw4 d = xx4Var.d(uw4Var5);
            this.f1 = d != null ? d : this.g1;
            if (d == null) {
                this.O.setText(kh6.M0(2131752196, null));
            }
        }
        this.m1 = false;
        this.T.c();
        boolean z2 = uw4Var3 != null && (uw4Var = this.f1) != null && uw4Var3.a == uw4Var.a && uw4Var3.b == uw4Var.b;
        boolean z3 = b72Var.H && f32Var.isShowing() && f32Var.H1 == this;
        if (z2 && z3) {
            xw4[] xw4VarArr2 = uw4Var3.e;
            xw4[] xw4VarArr3 = this.f1.e;
            vw4 vw4Var = new vw4();
            vw4Var.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= xw4VarArr2.length && i4 >= xw4VarArr3.length) {
                    break;
                }
                if (i3 < xw4VarArr2.length && i4 < xw4VarArr3.length) {
                    xw4 xw4Var2 = xw4VarArr2[i3];
                    xw4 xw4Var3 = xw4VarArr3[i4];
                    if (xw4Var2 != xw4Var3) {
                        int a = xw4.a(xw4Var2, xw4Var3);
                        if (a == 0) {
                            if (!xw4Var2.c(xw4Var3)) {
                                vw4Var.a(2, i4, 1);
                            }
                        } else if (a < 0) {
                            vw4Var.a(0, i4, 1);
                            i3++;
                        } else {
                            vw4Var.a(1, i4, 1);
                            i4++;
                        }
                    }
                    i3++;
                    i4++;
                } else if (i3 < xw4VarArr2.length) {
                    vw4Var.a(0, i4, xw4VarArr2.length - i3);
                    i3 = xw4VarArr2.length;
                } else {
                    vw4Var.a(1, i4, xw4VarArr3.length - i4);
                    i4 = xw4VarArr3.length;
                }
            }
            poVar = new po(vw4Var.a, vw4Var.b, vw4Var.c, (int[]) vw4Var.e);
        }
        Object[] O2 = q72Var.O();
        if (poVar == null || poVar.d + poVar.e > 300) {
            i2 = 0;
            q72Var.f();
        } else {
            i2 = 0;
            x58.a(new d72(O, O2), false).c(q72Var);
            q72Var.m(0, q72Var.b());
        }
        if (K0 != -1 && z2 && z3) {
            if (xw4Var != null) {
                while (true) {
                    if (i2 >= O2.length) {
                        break;
                    }
                    Object obj2 = O2[i2];
                    if (obj2 instanceof xw4) {
                        xw4 xw4Var4 = (xw4) obj2;
                        if (xw4Var4.a == xw4Var.a && xw4Var4.c == xw4Var.c) {
                            K0 = i2;
                            break;
                        }
                    }
                    i2++;
                }
            }
            if (K0 < O2.length) {
                is0Var.g1(K0, i);
            }
        }
        this.M.f();
        N0();
    }

    public List<Object> getAllPhotosArray() {
        uw4 uw4Var = this.f1;
        ArrayList arrayList = K1;
        return uw4Var != null ? new nx4(arrayList, this.f1.e, O1) : !arrayList.isEmpty() ? arrayList : new ArrayList(0);
    }

    @Override // t22
    public int getButtonsHideOffset() {
        return this.d.N0() + super.getButtonsHideOffset();
    }

    public float getCameraOpenProgress() {
        return this.q0;
    }

    @Override // t22
    public int getCurrentItemTop() {
        b72 b72Var = this.Q;
        int childCount = b72Var.getChildCount();
        n54 n54Var = this.T;
        if (childCount <= 0) {
            b72Var.setTopGlowOffset(b72Var.getPaddingTop());
            n54Var.setTranslationY(0.0f);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = b72Var.getChildAt(0);
        re9 re9Var = (re9) b72Var.H(childAt);
        int top = childAt.getTop() - this.I1;
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || re9Var == null || re9Var.b() != 0) {
            top = M;
        }
        n54Var.setTranslationY(b72Var.getTranslationY() + ((((getMeasuredHeight() - top) - bm.M(50.0f)) - n54Var.getMeasuredHeight()) / 2.0f) + top);
        b72Var.setTopGlowOffset(top);
        return top;
    }

    @Override // t22
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override // t22
    public a32 getHeaderSpec() {
        a32 headerSpec = super.getHeaderSpec();
        o62 o62Var = null;
        TextView textView = this.O;
        headerSpec.a = textView != null ? textView.getText() : null;
        ArrayList arrayList = this.h1;
        if (arrayList != null && !arrayList.isEmpty()) {
            o62Var = this.z1;
        }
        headerSpec.b = o62Var;
        this.d.c0(headerSpec, false);
        return headerSpec;
    }

    @Override // t22
    public int getListTopPadding() {
        return this.Q.getPaddingTop();
    }

    @Override // t22
    public int getSelectedItemsCount() {
        return M1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return L1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : L1.values()) {
            if (obj instanceof hu6) {
                hu6 hu6Var = (hu6) obj;
                if (!hu6Var.b && hu6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : L1.values()) {
            if (obj instanceof hu6) {
                hu6 hu6Var = (hu6) obj;
                if (hu6Var.c() && !hu6Var.b && hu6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public ArrayList<Object> getSelectedPhotosOrder() {
        return M1;
    }

    public long getStarsPrice() {
        Iterator it = L1.entrySet().iterator();
        if (it.hasNext()) {
            return ((hu6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    @Override // t22
    public final void i() {
        boolean z = this.t1;
        int i = z ? nwb.Wg : nwb.j5;
        int i2 = nwb.c7;
        iwb iwbVar = this.c;
        this.T.setTextColor(nwb.w0(i2, iwbVar));
        int i3 = nwb.A5;
        b72 b72Var = this.Q;
        lxb.H(b72Var, i3, iwbVar);
        b72Var.L(0);
        lxb.X(this.O, i, iwbVar);
        int w0 = nwb.w0(z ? nwb.Wg : nwb.E8, iwbVar);
        g72 g72Var = this.N;
        g72Var.O(w0, false);
        g72Var.O(nwb.w0(z ? nwb.Wg : nwb.E8, iwbVar), true);
        g72Var.I(nwb.w0(z ? nwb.Yg : nwb.G8, iwbVar));
        nwb.C1(nwb.w0(i, iwbVar), this.P);
    }

    @Override // t22
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.T);
    }

    public final void j0(boolean z) {
        q72 q72Var;
        f32 f32Var = this.d;
        boolean z2 = f32Var.W0;
        org.telegram.ui.ActionBar.e eVar = f32Var.k1;
        if (z2 || !this.J) {
            return;
        }
        boolean z3 = this.Z0;
        boolean z4 = this.a1;
        org.telegram.ui.ActionBar.e Q = eVar == null ? LaunchActivity.Q() : eVar;
        if (Q == null || Q.getParentActivity() == null) {
            return;
        }
        boolean z5 = false;
        if (bna.u0) {
            boolean z6 = Q.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0;
            this.a1 = z6;
            if (z6) {
                if (z) {
                    try {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE"}, 17);
                    } catch (Exception unused) {
                    }
                }
                this.Z0 = false;
            } else {
                if (z || bna.K0) {
                    CameraController.getInstance().initCamera(null);
                }
                z5 = CameraController.getInstance().isCameraInitied();
                this.Z0 = z5;
            }
        } else {
            this.Z0 = false;
        }
        if ((z3 != z5 || z4 != this.a1) && (q72Var = this.S) != null) {
            q72Var.f();
        }
        if (f32Var.W0 || !f32Var.isShowing() || !this.Z0 || f32Var.f.b == 0 || this.n0) {
            return;
        }
        L0();
    }

    public final void k0() {
        ig9 L;
        float[] fArr;
        if (PhotoViewer.C0() && PhotoViewer.r0().o5 != null && PhotoViewer.r0().o5.W) {
            return;
        }
        l72 l72Var = this.e0;
        if (l72Var != null) {
            l72Var.invalidateOutline();
        }
        int i = this.Y0 - 1;
        b72 b72Var = this.Q;
        ig9 L2 = b72Var.L(i);
        if (L2 != null) {
            L2.a.invalidateOutline();
        }
        if ((!this.S.d || !this.Z0 || this.f1 != this.g1) && (L = b72Var.L(0)) != null) {
            L.a.invalidateOutline();
        }
        l72 l72Var2 = this.e0;
        if (l72Var2 != null) {
            l72Var2.invalidate();
        }
        f32 f32Var = this.d;
        j72 j72Var = this.g0;
        if (j72Var != null) {
            ((ViewGroup.MarginLayoutParams) j72Var.getLayoutParams()).topMargin = bm.M(2.0f) + f32Var.T.c;
        }
        if (this.Z0) {
            int childCount = b72Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.j0;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = b72Var.getChildAt(i2);
                if (!(childAt instanceof rf8)) {
                    i2++;
                } else if (childAt.isAttachedToWindow()) {
                    float y = getY() + b72Var.getY() + childAt.getY();
                    float y2 = f32Var.d.getY() + y;
                    float x = (f32Var.d.getX() + (getX() + (b72Var.getX() + childAt.getX()))) - f32Var.T.b;
                    f32Var.T();
                    jz jzVar = f32Var.f3;
                    float f = jzVar.F > 0.0f ? jzVar.E : jzVar.u;
                    wc1 wc1Var = f32Var.G4;
                    if (wc1Var != null && wc1Var.g()) {
                        f = Math.max(f, f32Var.G4.e() + f32Var.G4.getY());
                    }
                    float f2 = y < f ? f - y : 0.0f;
                    if (f2 != this.l0) {
                        this.l0 = f2;
                        l72 l72Var3 = this.e0;
                        if (l72Var3 != null) {
                            l72Var3.invalidateOutline();
                            this.e0.invalidate();
                        }
                    }
                    float f3 = jzVar.H > 0.0f ? jzVar.G : jzVar.e;
                    wc1 wc1Var2 = f32Var.G4;
                    if (wc1Var2 != null) {
                        f3 -= wc1Var2.d() - bm.M(6.0f);
                    }
                    if (childAt.getMeasuredHeight() + y > f3) {
                        this.m0 = Math.min(-bm.M(5.0f), y - f3) + childAt.getMeasuredHeight();
                    } else {
                        this.m0 = 0.0f;
                    }
                    fArr[0] = x;
                    fArr[1] = y2;
                    f0();
                    return;
                }
            }
            if (this.l0 != 0.0f) {
                this.l0 = 0.0f;
                l72 l72Var4 = this.e0;
                if (l72Var4 != null) {
                    l72Var4.invalidateOutline();
                    this.e0.invalidate();
                }
            }
            fArr[0] = bm.M(-400.0f);
            fArr[1] = 0.0f;
            f0();
        }
    }

    public final boolean l0(boolean z) {
        if (getStarsPrice() <= 0) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            HashMap hashMap = L1;
            if (hashMap.size() <= 10 - (z ? 1 : 0)) {
                break;
            }
            ArrayList arrayList = M1;
            if (!arrayList.isEmpty()) {
                Object obj = hashMap.get(arrayList.get(0));
                if (!(obj instanceof hu6)) {
                    break;
                }
                e0((hu6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean m0(hu6 hu6Var) {
        boolean z = this.I0;
        iwb iwbVar = this.c;
        f32 f32Var = this.d;
        if (z || !hu6Var.b) {
            if (this.J0 || hu6Var.b) {
                return false;
            }
            if (!f32Var.L()) {
                kwb.x(null, 2131749297, new m41(f32Var.y2, iwbVar), null);
                return true;
            }
        } else if (!f32Var.L()) {
            kwb.x(null, 2131749293, new m41(f32Var.y2, iwbVar), null);
            return true;
        }
        return true;
    }

    public final void n0() {
        if (this.b1) {
            boolean w0 = w0();
            this.b1 = w0;
            if (!w0) {
                x0();
            }
            this.S.f();
            this.M.f();
        }
    }

    public final void o0() {
        String M0 = kh6.M0(2131751112, null);
        c8 c8Var = this.n1;
        c8Var.setText(M0);
        c8Var.setAnimatedIcon(R.raw.photo_spoiler);
        this.d.q2.S(1);
        HashMap hashMap = L1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((hu6) ((Map.Entry) it.next()).getValue()).e();
            }
            hashMap.clear();
            M1.clear();
        }
        ArrayList arrayList = K1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                hu6 hu6Var = (hu6) arrayList.get(i);
                new File(hu6Var.I).delete();
                if (hu6Var.h != null) {
                    new File(hu6Var.h).delete();
                }
                if (hu6Var.c != null) {
                    new File(hu6Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.S.f();
        this.M.f();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.e1 != i5) {
            this.e1 = i5;
            q72 q72Var = this.S;
            if (q72Var != null) {
                q72Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        k0();
    }

    public final void p0(boolean z) {
        l72 l72Var;
        if (this.E0 || this.e0 == null) {
            return;
        }
        int i = this.W0;
        int[] iArr = this.r0;
        iArr[1] = i;
        iArr[2] = bm.M(2.0f) + (i << 1);
        Runnable runnable = this.z0;
        if (runnable != null) {
            bm.r(runnable);
            this.z0 = null;
        }
        bm.l3(this.d, ((double) bm.B(nwb.w0(nwb.a7, this.c))) > 0.721d);
        TextView textView = this.B0;
        b72 b72Var = this.K;
        kd kdVar = this.v0;
        b72 b72Var2 = this.Q;
        ImageView[] imageViewArr = this.h0;
        wcd wcdVar = this.x0;
        if (z) {
            this.C1 = this.e0.getTranslationY();
            this.p0 = true;
            if (b72Var2 != null) {
                b72Var2.invalidate();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(kdVar, (Property<kd, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(wcdVar, (Property<wcd, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(b72Var, (Property<b72, Float>) property, 0.0f));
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
            this.u1.d();
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(t63.f);
            animatorSet.addListener(new a72(this, (byte) 3));
            animatorSet.start();
        } else {
            this.B1 = false;
            setAlertKeepScreenOn(false);
            setCameraOpenProgress(0.0f);
            iArr[0] = 0;
            setCameraOpenProgress(0.0f);
            kdVar.setAlpha(0.0f);
            kdVar.setVisibility(8);
            wcdVar.setAlpha(0.0f);
            wcdVar.setTag(null);
            wcdVar.setVisibility(8);
            b72Var.setAlpha(0.0f);
            textView.setAlpha(0.0f);
            b72Var.setVisibility(8);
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
            this.n0 = false;
            l72 l72Var2 = this.e0;
            if (l72Var2 != null) {
                l72Var2.setFpsLimit(30);
                this.e0.setSystemUiVisibility(1024);
            }
            if (b72Var2 != null) {
                b72Var2.invalidate();
            }
        }
        l72 l72Var3 = this.e0;
        if (l72Var3 != null) {
            l72Var3.setImportantForAccessibility(0);
        }
        b72Var2.setImportantForAccessibility(0);
        if (be6.e(360928) || (l72Var = this.e0) == null) {
            return;
        }
        l72Var.showTexture(false, z);
    }

    @Override // t22
    public final int q() {
        return 1;
    }

    public final float q0(View view) {
        f32 f32Var = this.d;
        jz jzVar = f32Var.f3;
        return bm.U1(f32Var.d.getY() + (jzVar.H > 0.0f ? jzVar.G : jzVar.e), f32Var.b.getHeight(), this.q0) - view.getY();
    }

    public final float r0(View view) {
        f32 f32Var = this.d;
        jz jzVar = f32Var.f3;
        return bm.U1(f32Var.d.getY() + (jzVar.F > 0.0f ? jzVar.E : jzVar.u), 0.0f, this.q0) - view.getY();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.d1) {
            return;
        }
        super.requestLayout();
    }

    @Override // t22
    public final void s() {
        k0();
        invalidate();
    }

    public final xf8 s0(int i) {
        b72 b72Var = this.Q;
        int childCount = b72Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = b72Var.getChildAt(i2);
            if (childAt.getTop() < b72Var.getMeasuredHeight() - this.d.i0() && (childAt instanceof xf8)) {
                xf8 xf8Var = (xf8) childAt;
                if (xf8Var.getImageView().getTag() != null && ((Integer) xf8Var.getImageView().getTag()).intValue() == i) {
                    return xf8Var;
                }
            }
        }
        return null;
    }

    public void setCameraOpenProgress(float f) {
        int i;
        int i2;
        if (this.e0 == null) {
            return;
        }
        this.q0 = f;
        int[] iArr = this.r0;
        float f2 = iArr[1];
        float f3 = iArr[2];
        f32 f32Var = this.d;
        f32Var.getClass();
        fz fzVar = f32Var.b;
        float width = fzVar.getWidth();
        float height = fzVar.getHeight();
        float[] fArr = this.j0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.C1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
        float textureHeight = this.e0.getTextureHeight(f2, f3) / this.e0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.B1;
        l72 l72Var = this.e0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            l72Var.getTextureView().setScaleX(f10);
            this.e0.getTextureView().setScaleY(f10);
            float f11 = f4 * f9;
            this.e0.setTranslationX(((0.0f * f) + f11) - (((1.0f - ((f8 * f9) + f)) * width) / 2.0f));
            float f12 = f5 * f9;
            this.e0.setTranslationY(((f6 * f) + f12) - (((1.0f - ((f7 * f9) + f)) * height) / 2.0f));
            this.D1 = f12 - this.e0.getTranslationY();
            this.E1 = (height * f) + (((f5 + f3) * f9) - this.e0.getTranslationY());
            this.G1 = f11 - this.e0.getTranslationX();
            this.F1 = (width * f) + (((f4 + f2) * f9) - this.e0.getTranslationX());
        } else {
            i = (int) f2;
            i2 = (int) f3;
            l72Var.getTextureView().setScaleX(1.0f);
            this.e0.getTextureView().setScaleY(1.0f);
            this.D1 = 0.0f;
            this.E1 = height;
            this.G1 = 0.0f;
            this.F1 = width;
            this.e0.setTranslationX(f4);
            this.e0.setTranslationY(f5);
        }
        if (layoutParams.width != i || layoutParams.height != i2) {
            layoutParams.width = i;
            layoutParams.height = i2;
            this.e0.requestLayout();
        }
        this.e0.invalidateOutline();
        this.e0.invalidate();
    }

    public void setCheckCameraWhenShown(boolean z) {
        this.G0 = z;
    }

    public void setIncludeVideosInGallery(boolean z) {
        this.K0 = z;
    }

    public void setStarsPrice(long j) {
        HashMap hashMap = L1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                hu6 hu6Var = (hu6) ((Map.Entry) it.next()).getValue();
                hu6Var.N = j;
                hu6Var.M = j > 0;
                hu6Var.R = false;
            }
        }
        P(getSelectedItemsCount());
        if (l0(false)) {
            Q0();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        f32 f32Var = this.d;
        if (f32Var.E == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            b72 b72Var = this.Q;
            int childCount = b72Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = b72Var.getChildAt(i);
                if (childAt instanceof xf8) {
                    xf8 xf8Var = (xf8) childAt;
                    float f3 = 1.0f + f2;
                    xf8Var.getCheckBox().setScaleX(f3);
                    xf8Var.getCheckBox().setScaleY(f3);
                }
            }
        }
        super.setTranslationY(f);
        f32Var.d.invalidate();
        invalidate();
    }

    public final hu6 t0(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = K1;
        int size = arrayList.size();
        if (i < size) {
            return (hu6) arrayList.get(i);
        }
        int i2 = i - size;
        uw4 uw4Var = this.f1;
        if (uw4Var == null) {
            return null;
        }
        xw4[] xw4VarArr = uw4Var.e;
        if (i2 < xw4VarArr.length) {
            return O1.S(xw4VarArr[i2]);
        }
        return null;
    }

    @Override // t22
    public final void u() {
        k0();
        l72 l72Var = this.e0;
        if (l72Var != null) {
            l72Var.invalidateOutline();
            this.e0.invalidate();
        }
        invalidate();
    }

    @Override // t22
    public final boolean v(MotionEvent motionEvent) {
        l72 l72Var;
        if (!this.p0) {
            if (this.n0 && motionEvent != null) {
                boolean z = this.S0;
                wcd wcdVar = this.x0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.Q0;
                    wcdVar.getHitRect(rect);
                    if (wcdVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        if (!this.E0 && !this.U0) {
                            if (motionEvent.getPointerCount() == 2) {
                                this.M0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                this.O0 = true;
                            } else {
                                this.T0 = true;
                                this.R0 = motionEvent.getY();
                                this.O0 = false;
                            }
                            this.P0 = false;
                            this.S0 = true;
                            return true;
                        }
                    }
                } else if (this.S0) {
                    int actionMasked = motionEvent.getActionMasked();
                    b72 b72Var = this.K;
                    TextView textView = this.B0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.h0;
                    kd kdVar = this.v0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.O0 && motionEvent.getPointerCount() == 2 && !this.U0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (this.P0) {
                                if (this.e0 != null) {
                                    float M = (hypot - this.M0) / bm.M(100.0f);
                                    this.M0 = hypot;
                                    float f2 = this.N0 + M;
                                    this.N0 = f2;
                                    if (f2 < 0.0f) {
                                        this.N0 = 0.0f;
                                        f = 0.0f;
                                    } else if (f2 > 1.0f) {
                                        this.N0 = 1.0f;
                                    } else {
                                        f = f2;
                                    }
                                    wcdVar.b(false, f);
                                    this.d.d.invalidate();
                                    this.e0.setZoom(this.N0);
                                    M0(true);
                                    return true;
                                }
                            } else if (Math.abs(hypot - this.M0) >= bm.c1(false, 0.4f)) {
                                this.M0 = hypot;
                                this.P0 = true;
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f3 = y - this.R0;
                            if (this.T0) {
                                if (Math.abs(f3) > bm.c1(false, 0.4f)) {
                                    this.T0 = false;
                                    this.U0 = true;
                                    return true;
                                }
                            } else if (this.U0 && (l72Var = this.e0) != null) {
                                l72Var.setTranslationY(l72Var.getTranslationY() + f3);
                                this.R0 = y;
                                wcdVar.setTag(null);
                                Runnable runnable = this.z0;
                                if (runnable != null) {
                                    bm.r(runnable);
                                    this.z0 = null;
                                }
                                if (kdVar.getTag() == null) {
                                    kdVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(kdVar, (Property<kd, Float>) property, 0.0f), ObjectAnimator.ofFloat(wcdVar, (Property<wcd, Float>) property, 0.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(b72Var, (Property<b72, Float>) property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(t63.f);
                                    animatorSet.start();
                                    return true;
                                }
                            }
                        }
                    } else if (motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 6) {
                        this.S0 = false;
                        this.O0 = false;
                        if (this.U0) {
                            this.U0 = false;
                            l72 l72Var2 = this.e0;
                            if (l72Var2 != null) {
                                if (Math.abs(l72Var2.getTranslationY()) > this.e0.getMeasuredHeight() / 6.0f) {
                                    p0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.e0, (Property<l72, Float>) View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(kdVar, (Property<kd, Float>) property, 1.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(b72Var, (Property<b72, Float>) property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.u0);
                                animatorSet2.start();
                                kdVar.setTag(null);
                                return true;
                            }
                        } else {
                            l72 l72Var3 = this.e0;
                            if (l72Var3 != null && !this.P0) {
                                l72Var3.getLocationOnScreen(this.k0);
                                this.e0.focusToPoint((int) (motionEvent.getRawX() - r5[0]), (int) (motionEvent.getRawY() - r5[1]));
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void v0(boolean z) {
        if (!this.Z0 || this.e0 == null) {
            return;
        }
        G0();
        m72 m72Var = this.f0;
        m72Var.j();
        m72Var.e = -1;
        l72 l72Var = this.e0;
        l72Var.setDelegate(null);
        l72Var.destroy(z, null);
        AnimatorSet animatorSet = this.d0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d0 = null;
        }
        this.e0 = null;
        bm.g3(new kz1(this, l72Var, (byte) 20), 300L);
        this.o0 = false;
    }

    @Override // t22
    public final void w() {
        dv7.e().n(this, dv7.q4);
        by4.a().c(this.l1);
        bm.r(this.k1);
        this.j1 = null;
    }

    public final boolean w0() {
        Activity X = bm.X(getContext());
        if (X == null) {
            X = this.d.k1.getParentActivity();
        }
        if (X != null) {
            return Build.VERSION.SDK_INT >= 33 ? (X.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && X.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true : X.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
        }
        return true;
    }

    @Override // t22
    public final boolean x() {
        if (this.p0) {
            return true;
        }
        if (this.n0) {
            p0(true);
            return true;
        }
        v0(true);
        return false;
    }

    @Override // t22
    public final void y(int i) {
        v0((i == 0 || i == 2) ? false : true);
    }

    public final int y0() {
        f32 f32Var = this.d;
        org.telegram.ui.ActionBar.e eVar = f32Var.k1;
        return ((eVar instanceof kw1) && ((kw1) eVar).g4 == 5) ? eVar.getMessagesController().n4.s0.f() - ((kw1) f32Var.k1).M6.size() : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:22|(1:24)|(1:29)|(6:31|(5:33|(1:35)|36|(1:38)|(1:40))|98|42|(1:97)|46)(1:99)|(1:96)(1:51)|52|53|54|55|(4:57|58|(2:60|61)|63)|64|65|66|67|68|69) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (nq1.u(r13) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015e, code lost:
    
        mf4.g(r0, true);
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x0127 -> B:62:0x012b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(int i, Intent intent, String str) {
        String str2;
        String str3;
        Throwable th;
        MediaMetadataRetriever mediaMetadataRetriever;
        int i2;
        int i3;
        f32 f32Var = this.d;
        boolean z = f32Var.W0;
        org.telegram.ui.ActionBar.e eVar = f32Var.k1;
        if (z) {
            return;
        }
        J1 = true;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        if (i == 0) {
            PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.c);
            PhotoViewer r0 = PhotoViewer.r0();
            int i4 = f32Var.W2;
            boolean z2 = f32Var.X2;
            r0.h = i4;
            r0.n = z2;
            Pair O0 = bm.O0(str);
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
                    int i6 = N1;
                    N1 = i6 - 1;
                    hu6 hu6Var = new hu6(i6, str, ((Integer) O0.first).intValue(), false, i5, i3);
                    hu6Var.m(O0);
                    hu6Var.L = true;
                    C0(hu6Var, false, true);
                    return;
                }
            } catch (Exception unused2) {
                i2 = 0;
            }
            int i52 = i2;
            int i62 = N1;
            N1 = i62 - 1;
            hu6 hu6Var2 = new hu6(i62, str, ((Integer) O0.first).intValue(), false, i52, i3);
            hu6Var2.m(O0);
            hu6Var2.L = true;
            C0(hu6Var2, false, true);
            return;
        }
        if (i == 2) {
            if (o21.a) {
                mf4.b("pic path " + str);
            }
            if (intent != null && str != null && nq1.u(str)) {
                intent = null;
            }
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    if (o21.a) {
                        mf4.b("video record uri " + data.toString());
                    }
                    str2 = bm.U0(data);
                    if (o21.a) {
                        mf4.b("resolved path = " + str2);
                    }
                    if (str2 != null) {
                    }
                }
                str2 = str;
                if (!(eVar instanceof kw1) || !((kw1) eVar).z()) {
                    bm.e(str);
                }
                str3 = null;
            } else {
                str2 = null;
                str3 = str;
            }
            String str4 = (str2 == null && str3 != null && nq1.u(str3)) ? str3 : str2;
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
                mf4.g(e2, true);
            }
            try {
                mediaMetadataRetriever.setDataSource(str4);
                r13 = mediaMetadataRetriever.extractMetadata(9) != null ? (int) Math.ceil(Long.parseLong(r0) / 1000.0f) : 0L;
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                e = e3;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                mf4.g(e, true);
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                Bitmap q = qfa.q(1, str4);
                File file = new File(hf4.A(4), "-2147483648_" + bna.p() + ".jpg");
                q.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file));
                bna.x();
                int i7 = N1;
                N1 = i7 - 1;
                hu6 hu6Var3 = new hu6(i7, str4, 0, true, q.getWidth(), q.getHeight());
                hu6Var3.E = (int) r13;
                hu6Var3.c = file.getAbsolutePath();
                C0(hu6Var3, false, true);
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
                    mf4.g(e4, true);
                    throw th;
                }
            }
            Bitmap q2 = qfa.q(1, str4);
            File file2 = new File(hf4.A(4), "-2147483648_" + bna.p() + ".jpg");
            q2.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file2));
            bna.x();
            int i72 = N1;
            N1 = i72 - 1;
            hu6 hu6Var32 = new hu6(i72, str4, 0, true, q2.getWidth(), q2.getHeight());
            hu6Var32.E = (int) r13;
            hu6Var32.c = file2.getAbsolutePath();
            C0(hu6Var32, false, true);
        }
    }
}
