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
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class ChatAttachAlertPhotoLayout extends p22 implements kv7 {
    public static boolean W1;
    public static final ArrayList X1 = new ArrayList();
    public static final HashMap Y1 = new HashMap();
    public static final ArrayList Z1 = new ArrayList();
    public static int a2 = -1;
    public static final pd3 b2 = new pd3((byte) 9);
    public Boolean A0;
    public final c8 A1;
    public final TextView B0;
    public final c8 B1;
    public final TextView C0;
    public final c8 C1;
    public final ImageView D0;
    public final c8 D1;
    public boolean E0;
    public final xb7 E1;
    public boolean F0;
    public final boolean F1;
    public boolean G0;
    public final qo G1;
    public boolean H0;
    public boolean H1;
    public boolean I0;
    public final a72 I1;
    public final boolean J;
    public boolean J0;
    public final vh J1;
    public final cv K;
    public boolean K0;
    public qu6 K1;
    public final ys L;
    public boolean L0;
    public final l62 L1;
    public final n72 M;
    public float M0;
    public ObjectAnimator M1;
    public final c72 N;
    public float N0;
    public boolean N1;
    public final TextView O;
    public boolean O0;
    public float O1;
    public final Drawable P;
    public boolean P0;
    public float P1;
    public final x20 Q;
    public final Rect Q0;
    public float Q1;
    public final js0 R;
    public float R0;
    public float R1;
    public final n72 S;
    public boolean S0;
    public float S1;
    public final z54 T;
    public boolean T0;
    public int T1;
    public final fh9 U;
    public boolean U0;
    public ViewPropertyAnimator U1;
    public int V;
    public boolean V0;
    public int V1;
    public boolean W;
    public int W0;
    public int X0;
    public final x22 Y0;
    public int Z0;
    public byte a0;
    public final dc5 a1;
    public int b0;
    public final x22 b1;
    public boolean c0;
    public final float[] c1;
    public AnimatorSet d0;
    public final float[] d1;
    public i72 e0;
    private Path e1;
    public final j72 f0;
    public Paint f1;
    public final g72 g0;
    public Paint g1;
    public final ImageView[] h0;
    public final float[] h1;
    public boolean i0;
    public int i1;
    public final float[] j0;
    public int j1;
    public final int[] k0;
    public int k1;
    public float l0;
    public boolean l1;
    public float m0;
    public boolean m1;
    public boolean n0;
    public boolean n1;
    public boolean o0;
    public boolean o1;
    public boolean p0;
    public boolean p1;
    public float q0;
    public int q1;
    public final int[] r0;
    public fx4 r1;
    public int s0;
    public fx4 s1;
    public v62 t0;
    public ArrayList t1;
    public final DecelerateInterpolator u0;
    public jy4 u1;
    public final kd v0;
    public jy4 v1;
    public final ShutterButton w0;
    public final l62 w1;
    public final hed x0;
    public final k72 x1;
    public AnimatorSet y0;
    public boolean y1;
    public Runnable z0;
    public final c8 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatAttachAlertPhotoLayout(b32 b32Var, Context context, boolean z, boolean z2, rxb rxbVar) {
        super(b32Var, rxbVar, context);
        this.h0 = new ImageView[2];
        this.j0 = new float[2];
        this.k0 = new int[2];
        byte b = 5;
        this.r0 = new int[5];
        this.u0 = new DecelerateInterpolator(1.5f);
        this.A0 = null;
        this.Q0 = new Rect();
        this.W0 = bm.M(80.0f);
        byte b3 = 3;
        this.X0 = 3;
        this.Y0 = new x22();
        this.b1 = new x22();
        this.c1 = new float[8];
        this.d1 = new float[4];
        this.h1 = new float[3];
        this.w1 = new l62(this, (byte) 4);
        k72 k72Var = new k72(this);
        this.x1 = k72Var;
        final byte b4 = 1;
        this.y1 = true;
        this.G1 = new qo((int[]) null);
        this.I1 = new a72(this);
        this.L1 = new l62(this, b);
        byte b5 = 0;
        this.T1 = 0;
        this.F1 = z;
        this.J = z2;
        ArrayList arrayList = ny4.a().c;
        if (!arrayList.contains(k72Var)) {
            arrayList.add(k72Var);
        }
        ov7.e().b(this, ov7.q4);
        ez ezVar = b32Var.b;
        b32 b32Var2 = this.d;
        this.H1 = b32Var2.Z1 != 0;
        c72 c72Var = new c72(this, context, b32Var2.g2.x(), rxbVar, (byte) 0);
        this.N = c72Var;
        c72Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = vxb.d5;
        xyb.X(textView, i, rxbVar);
        textView.setText(fi6.M0(2131752197, null));
        textView.setTypeface(bm.o());
        Drawable e = o40.e(context, R.drawable.ic_arrow_drop_down);
        this.P = e;
        xyb.x(this, e, i, rxbVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, bm.M(10.0f), 0);
        c72Var.addView(textView, x2f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.E(true);
        l0(false);
        xb7 xb7Var = new xb7(context, R.raw.position_below, fi6.M0(2131752535, null), R.raw.position_above, fi6.M0(2131752534, null), rxbVar);
        this.E1 = xb7Var;
        xb7Var.a(!this.d.h1, false);
        this.D1 = this.d.q2.e(7, R.drawable.msg_view_file, fi6.M0(2131753942, null));
        this.d.q2.a(5);
        this.d.q2.e(4, R.drawable.msg_openin, fi6.M0(2131747438, null));
        this.A1 = this.d.q2.e(1, R.drawable.msg_filehq, fi6.M0(2131745219, null));
        this.d.q2.e(0, R.drawable.msg_ungroup, fi6.M0(2131745218, null));
        byte b6 = 6;
        this.d.q2.a(6);
        this.z1 = this.d.q2.e(3, R.drawable.msg_spoiler, fi6.M0(2131751113, null));
        this.B1 = this.d.q2.e(2, R.drawable.menu_quality_hd, fi6.M0(2131745255, null));
        t7 t7Var = this.d.q2;
        t7Var.q();
        xb7Var.setMinimumWidth(bm.M(196.0f));
        xb7Var.setTag(8);
        t7Var.b.addView(xb7Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) xb7Var.getLayoutParams();
        if (fi6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = bm.M(48.0f);
        xb7Var.setLayoutParams(layoutParams);
        xb7Var.setOnClickListener(new u6(t7Var, b3));
        this.C1 = this.d.q2.e(9, R.drawable.menu_feature_paid, fi6.M0(2131747372, null));
        this.d.q2.setFitSubItems(true);
        x20 x20Var = new x20(this, context, rxbVar);
        this.Q = x20Var;
        x20Var.setFastScrollEnabled(1);
        x20Var.setFastScrollVisible(true);
        x20Var.getFastScroll().setAlpha(0.0f);
        x20Var.getFastScroll().a = false;
        x20Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        x20Var.getFastScroll().setClipToOutline(true);
        x20Var.getFastScroll().i0 = this.d.N0();
        n72 n72Var = new n72(this, context, z2);
        this.S = n72Var;
        x20Var.setAdapter(n72Var);
        x20Var.j(new d72(this, b5));
        sg9 b7 = x20Var.getRecycledViewPool().b(0);
        b7.b = (byte) 120;
        ArrayList arrayList2 = b7.a;
        while (arrayList2.size() > 120) {
            go4.v(1, arrayList2);
        }
        this.Q.i(new l72(this));
        this.Q.i(new ks(this.Y0, b6));
        x20 x20Var2 = this.Q;
        j72 j72Var = new j72(this, x20Var2);
        this.f0 = j72Var;
        x20Var2.i(j72Var);
        n72 n72Var2 = this.S;
        int i2 = 0;
        for (int i3 = 8; i2 < i3; i3 = 8) {
            n72Var2.h.add(n72Var2.M());
            i2++;
        }
        n72Var2.getClass();
        this.Q.setClipToPadding(false);
        this.Q.setItemAnimator(null);
        this.Q.setLayoutAnimation(null);
        this.Q.setVerticalScrollBarEnabled(false);
        xyb.H(this.Q, vxb.u5, rxbVar);
        addView(this.Q, x2f.d(-1, -1.0f, ov7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.Q.setOnScrollListener(new e72(this, null == true ? 1 : 0));
        byte b8 = 2;
        js0 js0Var = new js0(this, this.X0, b8);
        this.R = js0Var;
        js0Var.O = new is1(this, b8);
        this.Q.setLayoutManager(js0Var);
        x20 x20Var3 = this.Q;
        vh vhVar = new vh(this, z2, rxbVar, b);
        this.J1 = vhVar;
        x20Var3.setOnItemClickListener(vhVar);
        this.Q.setOnItemLongClickListener(new m62(this, b8));
        fh9 fh9Var = new fh9(new ui9(this));
        this.U = fh9Var;
        this.Q.F.add(fh9Var);
        dc5 dc5Var = new dc5(this.Q, new rjd(this));
        this.a1 = dc5Var;
        this.Q.F.add(dc5Var.d);
        setBlur3Capture(this.Q);
        this.n = true;
        z54 z54Var = new z54(context, rxbVar);
        this.T = z54Var;
        z54Var.setText(fi6.M0(2131747826, null));
        z54Var.setOnTouchListener(null);
        z54Var.setTextSize(16);
        addView(z54Var, x2f.c(-2.0f, -1));
        if (this.y1) {
            z54Var.b();
        } else {
            z54Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        g72 g72Var = new g72(context, paint);
        this.g0 = g72Var;
        bm.W3(g72Var, false, 1.0f, true, false);
        g72Var.setBackgroundResource(R.drawable.system);
        g72Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        g72Var.setTextSize(1, 15.0f);
        g72Var.setTypeface(bm.o());
        g72Var.setAlpha(0.0f);
        g72Var.setTextColor(-1);
        g72Var.setPadding(bm.M(24.0f), bm.M(5.0f), bm.M(10.0f), bm.M(5.0f));
        ezVar.addView(g72Var, x2f.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        kd kdVar = new kd((byte) 11, context, (Object) this);
        this.v0 = kdVar;
        kdVar.setVisibility(8);
        kdVar.setAlpha(0.0f);
        ezVar.addView(kdVar, x2f.e(-1, ov7.J1, 83));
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
        ezVar.addView(textView2, x2f.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: k62
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i72 i72Var;
                i72 i72Var2;
                byte b9 = b4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b10 = 0;
                switch (b9) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.W1;
                        if (!chatAttachAlertPhotoLayout.i0 && (i72Var = chatAttachAlertPhotoLayout.e0) != null && i72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ChatAttachAlertPhotoLayout.O0(imageView, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, bm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, -bm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(f73.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView));
                                animatorSet.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        boolean z4 = ChatAttachAlertPhotoLayout.W1;
                        if (chatAttachAlertPhotoLayout.e0 != null) {
                            chatAttachAlertPhotoLayout.J0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                            break;
                        }
                        break;
                    default:
                        boolean z5 = ChatAttachAlertPhotoLayout.W1;
                        if (!chatAttachAlertPhotoLayout.E0 && (i72Var2 = chatAttachAlertPhotoLayout.e0) != null && i72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new x62(chatAttachAlertPhotoLayout, b10));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        hed hedVar = new hed(context);
        this.x0 = hedVar;
        hedVar.setVisibility(8);
        hedVar.setAlpha(0.0f);
        ezVar.addView(hedVar, x2f.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        hedVar.setDelegate(new m62(this, b3));
        ShutterButton shutterButton = new ShutterButton(context);
        shutterButton.b = new DecelerateInterpolator();
        shutterButton.x = new xta((Object) shutterButton, (byte) (null == true ? 1 : 0));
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
        shutterButton.f = zta.a;
        this.w0 = shutterButton;
        kdVar.addView(shutterButton, x2f.e(84, 84, 17));
        shutterButton.setDelegate(new w62(this, rxbVar, ezVar));
        shutterButton.setFocusable(true);
        shutterButton.setContentDescription(fi6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        kdVar.addView(imageView, x2f.e(48, 48, 21));
        final byte b9 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: k62
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i72 i72Var;
                i72 i72Var2;
                byte b92 = b9;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b10 = 0;
                switch (b92) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.W1;
                        if (!chatAttachAlertPhotoLayout.i0 && (i72Var = chatAttachAlertPhotoLayout.e0) != null && i72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ChatAttachAlertPhotoLayout.O0(imageView2, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, bm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, -bm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(f73.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView2));
                                animatorSet.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        boolean z4 = ChatAttachAlertPhotoLayout.W1;
                        if (chatAttachAlertPhotoLayout.e0 != null) {
                            chatAttachAlertPhotoLayout.J0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                            break;
                        }
                        break;
                    default:
                        boolean z5 = ChatAttachAlertPhotoLayout.W1;
                        if (!chatAttachAlertPhotoLayout.E0 && (i72Var2 = chatAttachAlertPhotoLayout.e0) != null && i72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new x62(chatAttachAlertPhotoLayout, b10));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setContentDescription(fi6.M0(2131754747, null));
        int i4 = 0;
        while (i4 < b9) {
            this.h0[i4] = new ImageView(context);
            this.h0[i4].setScaleType(ImageView.ScaleType.CENTER);
            this.h0[i4].setVisibility(4);
            this.v0.addView(this.h0[i4], x2f.e(48, 48, 51));
            ImageView imageView2 = this.h0[i4];
            final Object[] objArr = null == true ? 1 : 0;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: k62
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i72 i72Var;
                    i72 i72Var2;
                    byte b92 = objArr;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    byte b10 = 0;
                    switch (b92) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.W1;
                            if (!chatAttachAlertPhotoLayout.i0 && (i72Var = chatAttachAlertPhotoLayout.e0) != null && i72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                    ChatAttachAlertPhotoLayout.O0(imageView22, nextFlashMode);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    Property property = View.TRANSLATION_Y;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, bm.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property, -bm.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(f73.f);
                                    animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView22));
                                    animatorSet.start();
                                    break;
                                }
                            }
                            break;
                        case 1:
                            boolean z4 = ChatAttachAlertPhotoLayout.W1;
                            if (chatAttachAlertPhotoLayout.e0 != null) {
                                chatAttachAlertPhotoLayout.J0(null, false, false);
                                CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                                break;
                            }
                            break;
                        default:
                            boolean z5 = ChatAttachAlertPhotoLayout.W1;
                            if (!chatAttachAlertPhotoLayout.E0 && (i72Var2 = chatAttachAlertPhotoLayout.e0) != null && i72Var2.isInited()) {
                                chatAttachAlertPhotoLayout.o0 = false;
                                chatAttachAlertPhotoLayout.e0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new x62(chatAttachAlertPhotoLayout, b10));
                                duration.start();
                                break;
                            }
                            break;
                    }
                }
            });
            this.h0[i4].setContentDescription("flash mode " + i4);
            i4++;
            b9 = 2;
        }
        TextView textView3 = new TextView(context);
        this.C0 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setText(fi6.M0(2131743826, null));
        textView3.setShadowLayer(bm.M(3.33333f), 0.0f, bm.M(0.666f), 1275068416);
        textView3.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        this.v0.addView(textView3, x2f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        cv cvVar = new cv(this, context, rxbVar, (byte) 10);
        this.K = cvVar;
        cvVar.setVerticalScrollBarEnabled(true);
        n72 n72Var3 = new n72(this, context, false);
        this.M = n72Var3;
        cvVar.setAdapter(n72Var3);
        for (int i5 = 0; i5 < 8; i5++) {
            n72Var3.h.add(n72Var3.M());
        }
        cvVar.setClipToPadding(false);
        cvVar.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        cvVar.setItemAnimator(null);
        cvVar.setLayoutAnimation(null);
        cvVar.setOverScrollMode(2);
        cvVar.setVisibility(4);
        cvVar.setAlpha(0.0f);
        ezVar.addView(cvVar, x2f.c(80.0f, -1));
        ys ysVar = new ys(b3, null == true ? 1 : 0, null == true ? 1 : 0);
        this.L = ysVar;
        cvVar.setLayoutManager(ysVar);
        cvVar.setOnItemClickListener(new m5((byte) 2));
    }

    public static boolean A0() {
        HashMap hashMap = Y1;
        if (hashMap.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if ((entry.getValue() instanceof qu6) && ((qu6) entry.getValue()).d()) {
                return true;
            }
        }
        return false;
    }

    public static void E0() {
        if (ny4.a().d == null) {
            MediaController.M();
        }
    }

    public static void O0(ImageView imageView, String str) {
        str.getClass();
        switch (str) {
            case "on":
                imageView.setImageResource(R.drawable.flash_on);
                imageView.setContentDescription(fi6.M0(2131754909, null));
                break;
            case "off":
                imageView.setImageResource(R.drawable.flash_off);
                imageView.setContentDescription(fi6.M0(2131754910, null));
                break;
            case "auto":
                imageView.setImageResource(R.drawable.flash_auto);
                imageView.setContentDescription(fi6.M0(2131754911, null));
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopScrollOffset() {
        return this.d.l0() + this.V1;
    }

    public static boolean j0() {
        HashMap hashMap = Y1;
        if (hashMap.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (entry.getValue() instanceof qu6) {
                qu6 qu6Var = (qu6) entry.getValue();
                if (qu6Var.d() && qu6Var.i()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean k0() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = Z1;
            if (i >= arrayList.size()) {
                break;
            }
            Object obj = Y1.get(arrayList.get(i));
            if (!TextUtils.isEmpty(obj instanceof qu6 ? ((qu6) obj).a : obj instanceof uu6 ? ((uu6) obj).I : null)) {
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

    public final void B0(boolean z) {
        if (!this.l1 || this.e0 == null) {
            return;
        }
        N0();
        j72 j72Var = this.f0;
        j72Var.m();
        j72Var.e = -1;
        i72 i72Var = this.e0;
        i72Var.setDelegate(null);
        i72Var.destroy(z, null);
        AnimatorSet animatorSet = this.d0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d0 = null;
        }
        this.e0 = null;
        bm.g3(new kz1(this, i72Var, (byte) 18), 300L);
        this.o0 = false;
    }

    @Override // p22
    public final void C() {
        i72 i72Var = this.e0;
        if (i72Var != null) {
            i72Var.setVisibility(8);
        }
        for (Map.Entry entry : Y1.entrySet()) {
            if (entry.getValue() instanceof qu6) {
                ((qu6) entry.getValue()).getClass();
            }
        }
        this.S.f();
    }

    public final boolean C0() {
        Activity X = bm.X(getContext());
        if (X == null) {
            X = this.d.k1.getParentActivity();
        }
        if (X != null) {
            return Build.VERSION.SDK_INT >= 33 ? (X.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && X.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true : X.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
        }
        return true;
    }

    @Override // p22
    public final void D() {
        dc5 dc5Var = this.a1;
        if (dc5Var != null) {
            dc5Var.b();
        }
        this.c0 = true;
        byte b = 0;
        boolean z = ((this.d.I1 instanceof v72) || this.n0) ? false : true;
        if (!z) {
            x20 x20Var = this.Q;
            int childCount = x20Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                if (x20Var.getChildAt(i) instanceof kg8) {
                    N0();
                    break;
                } else {
                    this.f0.m();
                    i++;
                }
            }
        }
        ViewPropertyAnimator viewPropertyAnimator = this.U1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator withEndAction = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73.j).withEndAction(new l62(this, b));
        this.U1 = withEndAction;
        withEndAction.start();
        if (!z) {
            K0();
            return;
        }
        i72 i72Var = this.e0;
        B0(true);
        if (i72Var != null) {
            i72Var.setVisibility(4);
        }
    }

    public final boolean D0() {
        dc5 dc5Var = this.a1;
        return (dc5Var == null || dc5Var.e == 0) ? false : true;
    }

    @Override // p22
    public final void E(float f) {
        i72 i72Var = this.e0;
        if (i72Var != null) {
            i72Var.setAlpha(f);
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

    public final int F0() {
        b32 b32Var = this.d;
        org.telegram.ui.ActionBar.e eVar = b32Var.k1;
        return ((eVar instanceof gw1) && ((gw1) eVar).g4 == 5) ? eVar.getMessagesController().n4.s0.f() - ((gw1) b32Var.k1).M6.size() : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:22|(1:24)|(1:29)|(6:31|(5:33|(1:35)|36|(1:38)|(1:40))|98|42|(1:97)|46)(1:99)|(1:96)(1:51)|52|53|54|55|(4:57|58|(2:60|61)|63)|64|65|66|67|68|69) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (ds1.u(r13) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015e, code lost:
    
        zf4.g(r0, true);
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x0127 -> B:62:0x012b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G0(int i, Intent intent, String str) {
        String str2;
        String str3;
        Throwable th;
        MediaMetadataRetriever mediaMetadataRetriever;
        int i2;
        int i3;
        b32 b32Var = this.d;
        boolean z = b32Var.W0;
        org.telegram.ui.ActionBar.e eVar = b32Var.k1;
        if (z) {
            return;
        }
        W1 = true;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        if (i == 0) {
            PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.c);
            PhotoViewer r0 = PhotoViewer.r0();
            int i4 = b32Var.W2;
            boolean z2 = b32Var.X2;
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
                    int i6 = a2;
                    a2 = i6 - 1;
                    qu6 qu6Var = new qu6(i6, str, ((Integer) O0.first).intValue(), false, i5, i3);
                    qu6Var.m(O0);
                    qu6Var.L = true;
                    J0(qu6Var, false, true);
                    return;
                }
            } catch (Exception unused2) {
                i2 = 0;
            }
            int i52 = i2;
            int i62 = a2;
            a2 = i62 - 1;
            qu6 qu6Var2 = new qu6(i62, str, ((Integer) O0.first).intValue(), false, i52, i3);
            qu6Var2.m(O0);
            qu6Var2.L = true;
            J0(qu6Var2, false, true);
            return;
        }
        if (i == 2) {
            if (o21.a) {
                zf4.b("pic path " + str);
            }
            if (intent != null && str != null && ds1.u(str)) {
                intent = null;
            }
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    if (o21.a) {
                        zf4.b("video record uri " + data.toString());
                    }
                    str2 = bm.U0(data);
                    if (o21.a) {
                        zf4.b("resolved path = " + str2);
                    }
                    if (str2 != null) {
                    }
                }
                str2 = str;
                if (!(eVar instanceof gw1) || !((gw1) eVar).z()) {
                    bm.e(str);
                }
                str3 = null;
            } else {
                str2 = null;
                str3 = str;
            }
            String str4 = (str2 == null && str3 != null && ds1.u(str3)) ? str3 : str2;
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
                zf4.g(e2, true);
            }
            try {
                mediaMetadataRetriever.setDataSource(str4);
                r13 = mediaMetadataRetriever.extractMetadata(9) != null ? (int) Math.ceil(Long.parseLong(r0) / 1000.0f) : 0L;
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                e = e3;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                zf4.g(e, true);
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                Bitmap q = nga.q(1, str4);
                File file = new File(uf4.A(4), "-2147483648_" + doa.p() + ".jpg");
                q.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file));
                doa.x();
                int i7 = a2;
                a2 = i7 - 1;
                qu6 qu6Var3 = new qu6(i7, str4, 0, true, q.getWidth(), q.getHeight());
                qu6Var3.E = (int) r13;
                qu6Var3.c = file.getAbsolutePath();
                J0(qu6Var3, false, true);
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
                    zf4.g(e4, true);
                    throw th;
                }
            }
            Bitmap q2 = nga.q(1, str4);
            File file2 = new File(uf4.A(4), "-2147483648_" + doa.p() + ".jpg");
            q2.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file2));
            doa.x();
            int i72 = a2;
            a2 = i72 - 1;
            qu6 qu6Var32 = new qu6(i72, str4, 0, true, q2.getWidth(), q2.getHeight());
            qu6Var32.E = (int) r13;
            qu6Var32.c = file2.getAbsolutePath();
            J0(qu6Var32, false, true);
        }
    }

    public final void H0(boolean z) {
        i72 i72Var;
        i72 i72Var2 = this.e0;
        if (i72Var2 == null || this.d0 != null) {
            return;
        }
        b32 b32Var = this.d;
        if (b32Var.N) {
            return;
        }
        i72Var2.initTexture();
        boolean Q0 = Q0();
        int i = 0;
        TextView textView = this.C0;
        if (Q0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        boolean isEmpty = X1.isEmpty();
        TextView textView2 = this.B0;
        cv cvVar = this.K;
        if (isEmpty) {
            textView2.setVisibility(4);
            cvVar.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            cvVar.setVisibility(0);
        }
        if (b32Var.j0().w && isFocusable()) {
            b32Var.j0().l();
        }
        hed hedVar = this.x0;
        hedVar.setVisibility(0);
        hedVar.setAlpha(0.0f);
        kd kdVar = this.v0;
        kdVar.setVisibility(0);
        kdVar.setTag(null);
        int[] iArr = this.r0;
        iArr[0] = 0;
        int i2 = this.W0;
        iArr[1] = i2;
        byte b = 2;
        iArr[2] = (i2 << 1) + this.Y0.b;
        this.O1 = 0.0f;
        this.N1 = true;
        i72 i72Var3 = this.e0;
        if (i72Var3 != null) {
            i72Var3.setFpsLimit(-1);
        }
        b32Var.j(this);
        bm.l3(b32Var, false);
        setAlertKeepScreenOn(true);
        x20 x20Var = this.Q;
        ImageView[] imageViewArr = this.h0;
        if (z) {
            setCameraOpenProgress(0.0f);
            this.p0 = true;
            if (x20Var != null) {
                x20Var.invalidate();
            }
            this.G1.d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(kdVar, (Property<kd, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(cvVar, (Property<cv, Float>) property, 1.0f));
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
            animatorSet.setInterpolator(f73.f);
            animatorSet.addListener(new x62(this, b));
            animatorSet.start();
        } else {
            setCameraOpenProgress(1.0f);
            kdVar.setAlpha(1.0f);
            textView2.setAlpha(1.0f);
            cvVar.setAlpha(1.0f);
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
            b32Var.d3.M0();
            i72 i72Var4 = this.e0;
            if (i72Var4 != null) {
                i72Var4.setSystemUiVisibility(1028);
            }
        }
        this.n0 = true;
        j72 j72Var = this.f0;
        if (j72Var != null) {
            j72Var.e = -1;
        }
        i72 i72Var5 = this.e0;
        if (i72Var5 != null) {
            i72Var5.setImportantForAccessibility(2);
        }
        x20Var.setImportantForAccessibility(4);
        x20Var.invalidate();
        if (we6.e(360928) || (i72Var = this.e0) == null || !i72Var.isInited()) {
            return;
        }
        this.e0.showTexture(true, z);
    }

    public final void I0() {
        if (doa.u0) {
            H0(true);
            return;
        }
        b32 b32Var = this.d;
        v22 v22Var = b32Var.d3;
        if (v22Var != null) {
            v22Var.C1(0, false, true, 0, 0, 0L, b32Var.w0(), false, 0L);
        }
    }

    @Override // p22
    public final void J(boolean z) {
        m0();
        i72 i72Var = this.e0;
        if (i72Var != null) {
            i72Var.invalidateOutline();
            this.e0.invalidate();
        }
    }

    public final void J0(qu6 qu6Var, boolean z, boolean z2) {
        int i;
        gw1 gw1Var;
        gw1 gw1Var2;
        int i2;
        List<Object> list;
        ArrayList arrayList = X1;
        b32 b32Var = this.d;
        if (qu6Var != null) {
            int i3 = qu6Var.C;
            arrayList.add(qu6Var);
            Y1.put(Integer.valueOf(i3), qu6Var);
            Z1.add(Integer.valueOf(i3));
            b32Var.m1(0);
            this.S.f();
            this.M.f();
            if (!z2 && arrayList.size() > 1) {
                b1(false);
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
        org.telegram.ui.ActionBar.e eVar = b32Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = b32Var.k1;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        if (eVar != null) {
            PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.c);
            PhotoViewer.r0().U1(b32Var);
            PhotoViewer r0 = PhotoViewer.r0();
            int i4 = b32Var.W2;
            boolean z3 = b32Var.X2;
            r0.h = i4;
            r0.n = z3;
            if (b32Var.G0 && b32Var.H0) {
                gw1Var = (gw1) eVar2;
                i = 11;
            } else {
                if (b32Var.Z1 != 0) {
                    i = 1;
                } else if (eVar2 instanceof gw1) {
                    gw1Var = (gw1) eVar2;
                    i = 2;
                } else {
                    i = 5;
                }
                gw1Var = null;
            }
            boolean z4 = b32Var.I0;
            if (z4) {
                i = 13;
                gw1Var2 = null;
            } else {
                gw1Var2 = gw1Var;
            }
            int i5 = i;
            if (b32Var.Z1 != 0 || z4) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(qu6Var);
                i2 = 0;
                list = arrayList2;
            } else {
                List<Object> allPhotosArray = getAllPhotosArray();
                i2 = arrayList.size() - 1;
                list = allPhotosArray;
            }
            List<Object> list2 = list;
            eu5 eu5Var = b32Var.R0;
            if (eu5Var != null && qu6Var != null) {
                eu5Var.e = qu6Var.b;
            }
            PhotoViewer.r0().o1(list2, i2, i5, false, new y62(this, z), gw1Var2);
            PhotoViewer.r0().G1(b32Var.R0);
            if (b32Var.H0) {
                PhotoViewer.r0().V(null, null, false, b32Var.K0);
                PhotoViewer.r0().u1();
            }
        }
    }

    @Override // p22
    public final void K(int i) {
        TLRPC.Chat h0;
        boolean z;
        boolean z2;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        b32 b32Var = this.d;
        if (i == 8) {
            b32Var.T0(!b32Var.h1, true);
            this.E1.a(!b32Var.h1, true);
            yua yuaVar = b32Var.h2;
            if (yuaVar != null) {
                yuaVar.v(true);
            }
            t7 t7Var = b32Var.q2;
            if (t7Var != null) {
                t7Var.p();
                return;
            }
            return;
        }
        if ((i == 0 || i == 1) && b32Var.W2 > 0 && Z1.size() > 1 && (h0 = b32Var.h0()) != null && !bf2.N(h0) && h0.slowmode_enabled) {
            dk.L(getContext(), fi6.M0(2131744944, null), fi6.M0(2131744936, null), null, null, this.c).o();
            return;
        }
        rxb rxbVar = this.c;
        HashMap hashMap = Y1;
        final byte b = 0;
        if (i == 0) {
            xa7 xa7Var = b32Var.L2;
            org.telegram.ui.ActionBar.e eVar = b32Var.k1;
            if (xa7Var == null && (eVar instanceof gw1) && ((gw1) eVar).T7()) {
                dk.I(getContext(), ((gw1) eVar).a(), new m62(this, b), rxbVar);
                return;
            } else {
                dk.X(b32Var.N2, b32Var.k0(), b32Var.f0() + hashMap.size(), new qmc(this) { // from class: n62
                    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                    {
                        this.b = this;
                    }

                    @Override // qmc
                    public final void a(Object obj) {
                        byte b3 = b;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                        Long l = (Long) obj;
                        switch (b3) {
                            case 0:
                                boolean z3 = ChatAttachAlertPhotoLayout.W1;
                                b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                                b32Var2.C();
                                b32Var2.d3.C1(7, false, true, 0, 0, 0L, b32Var2.w0(), false, l.longValue());
                                break;
                            default:
                                boolean z4 = ChatAttachAlertPhotoLayout.W1;
                                b32 b32Var3 = chatAttachAlertPhotoLayout.d;
                                b32Var3.C();
                                b32Var3.d3.C1(4, true, true, 0, 0, 0L, b32Var3.w0(), false, l.longValue());
                                break;
                        }
                    }
                });
                return;
            }
        }
        if (i == 1) {
            xa7 xa7Var2 = b32Var.L2;
            org.telegram.ui.ActionBar.e eVar2 = b32Var.k1;
            if (xa7Var2 == null && (eVar2 instanceof gw1) && ((gw1) eVar2).T7()) {
                dk.I(getContext(), ((gw1) eVar2).a(), new m62(this, c4 == true ? 1 : 0), rxbVar);
                return;
            }
            int i2 = b32Var.N2;
            long k0 = b32Var.k0();
            int f0 = b32Var.f0() + hashMap.size();
            final char c5 = c3 == true ? 1 : 0;
            dk.X(i2, k0, f0, new qmc(this) { // from class: n62
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // qmc
                public final void a(Object obj) {
                    byte b3 = c5;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    Long l = (Long) obj;
                    switch (b3) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.W1;
                            b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                            b32Var2.C();
                            b32Var2.d3.C1(7, false, true, 0, 0, 0L, b32Var2.w0(), false, l.longValue());
                            break;
                        default:
                            boolean z4 = ChatAttachAlertPhotoLayout.W1;
                            b32 b32Var3 = chatAttachAlertPhotoLayout.d;
                            b32Var3.C();
                            b32Var3.d3.C1(4, true, true, 0, 0, 0L, b32Var3.w0(), false, l.longValue());
                            break;
                    }
                }
            });
            return;
        }
        n72 n72Var = this.S;
        x20 x20Var = this.Q;
        if (i == 3) {
            v72 v72Var = b32Var.w1;
            if (v72Var != null) {
                v72Var.h0();
            }
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((qu6) ((Map.Entry) it.next()).getValue()).M) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            final boolean z3 = !z2;
            bm.g3(new Runnable(this) { // from class: o62
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z4 = z3;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    switch (b3) {
                        case 0:
                            boolean z5 = ChatAttachAlertPhotoLayout.W1;
                            b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.z1;
                            c8Var.setText(fi6.M0(z4 ? 2131751389 : 2131751113, null));
                            if (!z4) {
                                c8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                b32Var2.q2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    b32Var2.q2.S(6);
                                    break;
                                }
                            } else {
                                c8Var.setIcon(R.drawable.msg_spoiler_off);
                                b32Var2.q2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    b32Var2.q2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.W1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.B1;
                            c8Var2.setText(fi6.M0(z4 ? 2131745254 : 2131745255, null));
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
                if (entry.getValue() instanceof qu6) {
                    qu6 qu6Var = (qu6) entry.getValue();
                    qu6Var.M = z3;
                    qu6Var.R = false;
                    arrayList.add(Integer.valueOf(qu6Var.C));
                }
            }
            x20Var.O(new p62(b, arrayList, z3));
            if (b32Var.H1 != this) {
                n72Var.f();
            }
            v72 v72Var2 = b32Var.w1;
            if (v72Var2 != null) {
                v72Var2.M.invalidate();
                return;
            }
            return;
        }
        if (i == 2) {
            v72 v72Var3 = b32Var.w1;
            if (v72Var3 != null) {
                v72Var3.h0();
            }
            Iterator it2 = hashMap.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((qu6) ((Map.Entry) it2.next()).getValue()).c()) {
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
            bm.g3(new Runnable(this) { // from class: o62
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = c6;
                    boolean z42 = z4;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    switch (b3) {
                        case 0:
                            boolean z5 = ChatAttachAlertPhotoLayout.W1;
                            b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.z1;
                            c8Var.setText(fi6.M0(z42 ? 2131751389 : 2131751113, null));
                            if (!z42) {
                                c8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                b32Var2.q2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    b32Var2.q2.S(6);
                                    break;
                                }
                            } else {
                                c8Var.setIcon(R.drawable.msg_spoiler_off);
                                b32Var2.q2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    b32Var2.q2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.W1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.B1;
                            c8Var2.setText(fi6.M0(z42 ? 2131745254 : 2131745255, null));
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
                if (entry2.getValue() instanceof qu6) {
                    qu6 qu6Var2 = (qu6) entry2.getValue();
                    qu6Var2.z = Boolean.valueOf(z4);
                    qu6Var2.R = false;
                    arrayList2.add(Integer.valueOf(qu6Var2.C));
                }
            }
            x20Var.O(new p62(c == true ? 1 : 0, arrayList2, z4));
            if (b32Var.H1 != this) {
                n72Var.f();
            }
            v72 v72Var4 = b32Var.w1;
            if (v72Var4 != null) {
                v72Var4.M.invalidate();
                return;
            }
            return;
        }
        if (i != 4) {
            if (i == 7) {
                b32Var.s1(b32Var.H1 != b32Var.w1);
                return;
            }
            if (i == 9) {
                g9b.l1(getContext(), getStarsPrice(), true, new c(this, (byte) 28), this.c);
                return;
            }
            if (i >= 10) {
                dc5 dc5Var = this.a1;
                if (dc5Var != null) {
                    dc5Var.b();
                }
                fx4 fx4Var = (fx4) this.t1.get(i - 10);
                this.r1 = fx4Var;
                fx4 fx4Var2 = this.s1;
                TextView textView = this.O;
                if (fx4Var == fx4Var2) {
                    textView.setText(fi6.M0(2131752197, null));
                } else {
                    textView.setText(fx4Var.c);
                }
                b32Var.E(true);
                n72Var.f();
                this.M.f();
                this.R.g1(0, -(x20Var.getPaddingTop() - getTopScrollOffset()));
                return;
            }
            return;
        }
        try {
            if (Q0()) {
                Intent intent = new Intent();
                intent.setType("video/*");
                intent.setAction("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
                Intent intent2 = new Intent("android.intent.action.PICK");
                intent2.setType("image/*");
                Intent createChooser = Intent.createChooser(intent2, null);
                createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
                byte b3 = b32Var.Z1;
                org.telegram.ui.ActionBar.e eVar3 = b32Var.k1;
                if (b3 != 0) {
                    eVar3.startActivityForResult(createChooser, 14);
                } else {
                    eVar3.startActivityForResult(createChooser, 1);
                }
            } else {
                Intent intent3 = new Intent("android.intent.action.PICK");
                intent3.setType("image/*");
                byte b4 = b32Var.Z1;
                org.telegram.ui.ActionBar.e eVar4 = b32Var.k1;
                if (b4 != 0) {
                    eVar4.startActivityForResult(intent3, 14);
                } else {
                    eVar4.startActivityForResult(intent3, 1);
                }
            }
            b32Var.W(true);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void K0() {
        try {
            if (this.e0 != null) {
                CameraController.getInstance().stopPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // p22
    public final void L() {
        b32 b32Var = this.d;
        l0(b32Var != null && (b32Var.k1 instanceof gw1));
    }

    public final void L0() {
        if (this.d.W0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.h0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(f73.f).start();
        }
        ViewPropertyAnimator duration = this.D0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        f73 f73Var = f73.f;
        duration.setInterpolator(f73Var).start();
        this.C0.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
        bm.U3(this.g0, false);
        bm.r(this.t0);
        this.t0 = null;
        bm.N3(bm.X(getContext()));
    }

    public final void M0() {
        try {
            l0(false);
            if (this.e0 != null) {
                CameraController.getInstance().startPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // p22
    public final void N() {
        dc5 dc5Var = this.a1;
        if (dc5Var != null) {
            dc5Var.b();
        }
        ShutterButton shutterButton = this.w0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.o1;
        i72 i72Var = this.e0;
        zta ztaVar = zta.a;
        zta ztaVar2 = zta.b;
        if (z) {
            if (i72Var != null && shutterButton.getState() == ztaVar2) {
                shutterButton.a(ztaVar);
            }
            this.o1 = false;
            return;
        }
        if (i72Var != null && shutterButton.getState() == ztaVar2) {
            L0();
            CameraController.getInstance().stopVideoRecording(this.e0.getCameraSession(), false);
            shutterButton.a(ztaVar);
        }
        if (this.n0) {
            r0(false);
        }
        B0(true);
    }

    public final void N0() {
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

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e9, code lost:
    
        if (r2.getPaddingRight() == r0) goto L42;
     */
    @Override // p22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O(int i, int i2) {
        this.p1 = true;
        if (D0() && (i != this.j1 || i2 != this.k1)) {
            this.a1.b();
        }
        this.j1 = i;
        this.k1 = i2;
        int i3 = this.X0;
        boolean D0 = D0();
        byte b = 3;
        b32 b32Var = this.d;
        if (!D0) {
            this.X0 = Math.max(2, Math.min(6, ((b32Var.m() || b32Var.o()) ? 4 : 3) + ij7.e1().getInt("attachGridColumnsChange", 0)));
        }
        this.V1 = bm.M(48.0f) + b32Var.T.e;
        x20 x20Var = this.Q;
        ((FrameLayout.LayoutParams) x20Var.getLayoutParams()).topMargin = -this.V1;
        int M = bm.M(2.0f);
        int i4 = this.X0;
        int u0 = u0(i4);
        x22 x22Var = this.Y0;
        x22Var.b(i, M, i4, u0);
        this.W0 = x22Var.c;
        if (i3 != this.X0) {
            bm.f3(new l62(this, b));
        }
        this.R.x1(this.X0);
        int N0 = b32Var.N0();
        int z0 = z0(this.X0, this.W0, i2);
        if (this.V != z0 && !D0()) {
            this.V = z0;
            this.S.f();
        }
        int M2 = (((b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) + N0) - bm.M(52.0f)) + this.V1;
        if (M2 < 0) {
            M2 = 0;
        }
        int i5 = x22Var.d;
        int i6 = x22Var.e;
        if (x20Var.getPaddingTop() == M2) {
            if (x20Var.getPaddingBottom() == bm.M(48.0f) + this.f) {
                if (x20Var.getPaddingLeft() == i5) {
                }
            }
        }
        x20Var.setPadding(i5, M2, i6, bm.M(48.0f) + this.f);
        this.O.setTextSize(17.0f);
        this.p1 = false;
    }

    @Override // p22
    public final void P() {
        b32 b32Var = this.d;
        if (!b32Var.isShowing() || b32Var.N || PhotoViewer.r0().V0()) {
            return;
        }
        l0(false);
    }

    public final void P0(int i, final boolean z) {
        PhotoViewer r0 = PhotoViewer.r0();
        if (i == -1) {
            i = r0.O4;
        }
        AbstractList abstractList = r0.g7;
        if (abstractList == null || abstractList.isEmpty() || i >= abstractList.size() || !(abstractList.get(i) instanceof qu6) || !((qu6) abstractList.get(i)).M) {
            return;
        }
        final qu6 qu6Var = (qu6) abstractList.get(i);
        this.Q.O(new fw2() { // from class: s62
            @Override // fw2
            public final void accept(Object obj) {
                View view = (View) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.W1;
                if (view instanceof qg8) {
                    qg8 qg8Var = (qg8) view;
                    if (qg8Var.getPhotoEntry() == qu6Var) {
                        qg8Var.f(z, Float.valueOf(250.0f));
                        qg8Var.i(ChatAttachAlertPhotoLayout.this.getStarsPrice(), ChatAttachAlertPhotoLayout.Y1.size() > 1);
                    }
                }
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
    
        if (((gw1) r2).z() == false) goto L45;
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
    @Override // p22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q(int i) {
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
        b32 b32Var = this.d;
        if (i > 1) {
            xa7 xa7Var = b32Var.L2;
            t7 t7Var = b32Var.q2;
            if (xa7Var == null) {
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
                        b32Var.q2.u(4);
                    }
                    c8 c8Var = this.A1;
                    if (i <= 1) {
                        b32Var.q2.S(5);
                        b32Var.q2.S(7);
                        c8Var.setText(fi6.M0(2131745269, null));
                    } else {
                        b32Var.q2.u(5);
                        b32Var.q2.u(7);
                        if (i != 0) {
                            c8Var.setText(fi6.M0(2131745270, null));
                        }
                    }
                    if (i > 0 && getStarsPrice() <= 0) {
                        if (b32Var != null) {
                            org.telegram.ui.ActionBar.e eVar2 = b32Var.k1;
                            if (eVar2 instanceof gw1) {
                            }
                        }
                        z3 = true;
                        if (i > 0 || b32Var == null) {
                            j = 0;
                        } else {
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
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
                                                CharSequence charSequence = ((qu6) selectedPhotos.get(selectedPhotosOrder.get(i6))).a;
                                                String charSequence2 = charSequence == null ? "" : charSequence.toString();
                                                if (b32Var.j0() != null && TextUtils.isEmpty(charSequence2) && i5 == 0) {
                                                    charSequence2 = b32Var.j0().getText().toString();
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
                                    if (z6 && (b32Var.k1 instanceof gw1)) {
                                        z4 = true;
                                        if (i > 0 && b32Var != null) {
                                            eVar = b32Var.k1;
                                            if ((eVar instanceof gw1) && bf2.V(((gw1) eVar).e) && (chatFull = ((gw1) eVar).s8) != null && chatFull.paid_media_allowed) {
                                                z5 = true;
                                                if (z3) {
                                                    String M0 = fi6.M0(2131751113, null);
                                                    c8 c8Var2 = this.z1;
                                                    c8Var2.setText(M0);
                                                    c8Var2.setAnimatedIcon(R.raw.photo_spoiler);
                                                    b32Var.q2.u(3);
                                                } else if (b32Var != null) {
                                                    b32Var.q2.S(3);
                                                }
                                                if (b32Var != null) {
                                                    t7 t7Var2 = b32Var.q2;
                                                    if (getSelectedPhotosCount() == i) {
                                                        int selectedPhotosHighQualityCount = getSelectedPhotosHighQualityCount();
                                                        c8 c8Var3 = this.B1;
                                                        if (selectedPhotosHighQualityCount > 0) {
                                                            c8Var3.setText(fi6.M0(2131745254, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_sd);
                                                        } else {
                                                            c8Var3.setText(fi6.M0(2131745255, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_hd);
                                                        }
                                                        t7Var2.S(2);
                                                    } else {
                                                        t7Var2.u(2);
                                                    }
                                                }
                                                xb7 xb7Var = this.E1;
                                                if (z4) {
                                                    xb7Var.setVisibility(8);
                                                } else {
                                                    xb7Var.setVisibility(0);
                                                }
                                                if ((!z3 || z4) && (z2 || z)) {
                                                    b32Var.q2.S(6);
                                                } else {
                                                    b32Var.q2.u(6);
                                                }
                                                if (z5) {
                                                    b32Var.q2.u(9);
                                                    return;
                                                }
                                                c8 c8Var4 = this.C1;
                                                if (c8Var4 != null) {
                                                    long starsPrice = getStarsPrice();
                                                    if (starsPrice > j) {
                                                        c8Var4.setText(fi6.M0(2131747370, null));
                                                        c8Var4.setSubtext(fi6.G((int) starsPrice, "Stars", new Object[0]));
                                                    } else {
                                                        c8Var4.setText(fi6.M0(2131747372, null));
                                                        c8Var4.setSubtext(null);
                                                    }
                                                }
                                                this.Q.O(new j62(b));
                                                b32Var.q2.S(9);
                                                return;
                                            }
                                        }
                                        z5 = false;
                                        if (z3) {
                                        }
                                        if (b32Var != null) {
                                        }
                                        xb7 xb7Var2 = this.E1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        b32Var.q2.S(6);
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
                                    eVar = b32Var.k1;
                                    if (eVar instanceof gw1) {
                                        z5 = true;
                                        if (z3) {
                                        }
                                        if (b32Var != null) {
                                        }
                                        xb7 xb7Var22 = this.E1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        b32Var.q2.S(6);
                                        if (z5) {
                                        }
                                    }
                                }
                                z5 = false;
                                if (z3) {
                                }
                                if (b32Var != null) {
                                }
                                xb7 xb7Var222 = this.E1;
                                if (z4) {
                                }
                                if (z3) {
                                }
                                b32Var.q2.S(6);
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
                        if (b32Var != null) {
                        }
                        xb7 xb7Var2222 = this.E1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        b32Var.q2.S(6);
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
                    if (b32Var != null) {
                    }
                    xb7 xb7Var22222 = this.E1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    b32Var.q2.S(6);
                    if (z5) {
                    }
                } else {
                    t7Var.S(1);
                    z2 = true;
                    if (i != 0) {
                    }
                    c8 c8Var5 = this.A1;
                    if (i <= 1) {
                    }
                    if (i > 0) {
                        if (b32Var != null) {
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
                        if (b32Var != null) {
                        }
                        xb7 xb7Var222222 = this.E1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        b32Var.q2.S(6);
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
                    if (b32Var != null) {
                    }
                    xb7 xb7Var2222222 = this.E1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    b32Var.q2.S(6);
                    if (z5) {
                    }
                }
            }
        }
        t7 t7Var3 = b32Var.q2;
        t7 t7Var4 = b32Var.q2;
        t7Var3.u(0);
        if (i == 0) {
            t7Var4.S(4);
            t7Var4.u(1);
        } else if (this.L0 && getStarsPrice() <= 0 && b32Var.L2 == null) {
            t7Var4.S(1);
            z = false;
            z2 = true;
            if (i != 0) {
            }
            c8 c8Var52 = this.A1;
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
            if (b32Var != null) {
            }
            xb7 xb7Var22222222 = this.E1;
            if (z4) {
            }
            if (z3) {
            }
            b32Var.q2.S(6);
            if (z5) {
            }
        } else {
            t7Var4.u(1);
        }
        z = false;
        z2 = false;
        if (i != 0) {
        }
        c8 c8Var522 = this.A1;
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
        if (b32Var != null) {
        }
        xb7 xb7Var222222222 = this.E1;
        if (z4) {
        }
        if (z3) {
        }
        b32Var.q2.S(6);
        if (z5) {
        }
    }

    public final boolean Q0() {
        if (this.K0) {
            return true;
        }
        b32 b32Var = this.d;
        if (b32Var.G0) {
            return false;
        }
        return (b32Var.k1 instanceof gw1) || b32Var.c2 || b32Var.Z1 == 2;
    }

    @Override // p22
    public final boolean R(int i) {
        if (!this.n0) {
            return false;
        }
        if (i != 24 && i != 25 && i != 79 && i != 85) {
            return false;
        }
        ((w62) this.w0.getDelegate()).a();
        return true;
    }

    public final void R0(zc0 zc0Var, TLRPC.VideoSize videoSize, long j) {
        b32 b32Var = this.d;
        xc0 xc0Var = new xc0(b32Var.V0, b32Var.R0);
        eu5 eu5Var = b32Var.R0;
        xc0Var.Q = eu5Var == null || eu5Var.c != 2;
        b32Var.k1.presentFragment(xc0Var);
        if (zc0Var != null) {
            xc0Var.s0(zc0Var);
        }
        if (videoSize != null) {
            xc0Var.t0(videoSize);
        }
        if (j != 0) {
            xc0Var.r0(j);
        }
        xc0Var.I = new q11((Object) this, (Object) xc0Var, (byte) 25);
    }

    public final void S0() {
        b32 b32Var = this.d;
        if (!b32Var.g3 && this.H0 && CameraView.isCameraAllowed()) {
            if (this.e0 == null) {
                boolean z = !we6.e(360928);
                Context context = getContext();
                Boolean bool = this.A0;
                i72 i72Var = new i72(this, context, bool != null ? bool.booleanValue() : b32Var.Y2, z);
                this.e0 = i72Var;
                org.telegram.ui.ActionBar.e eVar = b32Var.k1;
                i72Var.setRecordFile(bm.t0((eVar instanceof gw1) && ((gw1) eVar).z()));
                this.e0.setFocusable(true);
                this.e0.setFpsLimit(30);
                this.e0.setOutlineProvider(new lm0(this, (byte) 4));
                this.e0.setClipToOutline(true);
                this.e0.setContentDescription(fi6.M0(2131754847, null));
                ez ezVar = b32Var.b;
                i72 i72Var2 = this.e0;
                int indexOfChild = ezVar.indexOfChild(b32Var.d) + 1;
                int i = this.W0;
                ezVar.addView(i72Var2, indexOfChild, new FrameLayout.LayoutParams(i, i));
                this.e0.setDelegate(new b72(this));
                this.e0.setAlpha(this.H0 ? 1.0f : 0.2f);
                this.e0.setEnabled(this.H0);
                if (this.c0) {
                    this.e0.setVisibility(8);
                }
                if (!this.n0) {
                    m0();
                }
                x20 x20Var = this.Q;
                if (x20Var != null) {
                    x20Var.invalidate();
                }
                invalidate();
            }
            hed hedVar = this.x0;
            if (hedVar != null) {
                hedVar.b(false, 0.0f);
                this.N0 = 0.0f;
            }
            if (this.n0) {
                return;
            }
            this.e0.setTranslationX(this.j0[0]);
        }
    }

    public final void T0(boolean z) {
        hed hedVar = this.x0;
        byte b = 1;
        if (hedVar.getTag() != null && z) {
            Runnable runnable = this.z0;
            if (runnable != null) {
                bm.r(runnable);
            }
            l62 l62Var = new l62(this, b);
            this.z0 = l62Var;
            bm.g3(l62Var, 2000L);
            return;
        }
        if (hedVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.y0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            hedVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.y0 = animatorSet2;
            animatorSet2.setDuration(180L);
            this.y0.playTogether(ObjectAnimator.ofFloat(hedVar, (Property<hed, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.y0.addListener(new x62(this, b));
            this.y0.start();
            if (z) {
                l62 l62Var2 = new l62(this, (byte) 2);
                this.z0 = l62Var2;
                bm.g3(l62Var2, 2000L);
            }
        }
    }

    @Override // p22
    public final void U(p22 p22Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.U1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.N.setVisibility(0);
        boolean z = p22Var instanceof v72;
        TextView textView = this.O;
        if (z) {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73.j);
            this.U1 = interpolator;
            interpolator.start();
        } else {
            q0();
            textView.setAlpha(1.0f);
        }
        b32 b32Var = this.d;
        b32Var.g2.setTitle("");
        b32Var.E(true);
        if (!z) {
            this.R.g1(0, 0);
        }
        m0();
        M0();
    }

    public final void U0() {
        kf9 kf9Var;
        x20 x20Var = this.Q;
        if (x20Var.getScrollState() != 0 || x20Var.isLayoutRequested()) {
            return;
        }
        b32 b32Var = this.d;
        int q0 = b32Var.q0();
        int i = b32Var.s;
        if (((b32Var.f3.b[0] - i) - q0) + i >= b32Var.N0() || (kf9Var = (kf9) x20Var.M(0)) == null) {
            return;
        }
        View view = kf9Var.a;
        if (view.getTop() > getTopScrollOffset()) {
            x20Var.B0(0, view.getTop() - getTopScrollOffset(), null);
        }
    }

    @Override // p22
    public final void V() {
        this.c0 = false;
        i72 i72Var = this.e0;
        if (i72Var != null) {
            i72Var.setVisibility(0);
        }
        if (this.G0) {
            this.G0 = false;
            l0(true);
        }
    }

    public final void V0() {
        List list;
        c72 c72Var = this.N;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c72Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.H0) {
            if (this.u1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean Q0 = Q0();
                jy4 jy4Var = this.u1;
                list = Q0 ? jy4Var.h : jy4Var.i;
            }
            ArrayList arrayList = new ArrayList(list);
            this.t1 = arrayList;
            Collections.sort(arrayList, new s01(list, (byte) 2));
        } else {
            this.t1 = new ArrayList();
        }
        boolean isEmpty = this.t1.isEmpty();
        TextView textView = this.O;
        if (isEmpty) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.P, (Drawable) null);
            int size = this.t1.size();
            for (int i = 0; i < size; i++) {
                fx4 fx4Var = (fx4) this.t1.get(i);
                wc wcVar = new wc(getContext(), b2.B(fx4Var.d), fx4Var.c, fx4Var.e.length, this.c);
                c72Var.getPopupLayout().addView(wcVar);
                wcVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
            }
        }
        this.d.E(true);
    }

    @Override // p22
    public final void W() {
        this.Q.D0(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W0(View view, float f) {
        if (view instanceof bc5) {
            if (!D0()) {
                ((qg8) ((bc5) view)).j(1.0f, f);
            } else if (view.getWidth() > 0) {
                ((qg8) ((bc5) view)).j(this.a1.c.w / view.getWidth(), f);
            }
        }
    }

    public final void X0() {
        float s0 = s0();
        x20 x20Var = this.Q;
        int childCount = x20Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            W0(x20Var.getChildAt(i), s0);
        }
    }

    public final void Y0() {
        x20 x20Var = this.Q;
        if (x20Var != null) {
            for (int i = 0; i < x20Var.getChildCount(); i++) {
                View childAt = x20Var.getChildAt(i);
                if (childAt instanceof qg8) {
                    ((qg8) childAt).a.invalidate();
                }
            }
        }
    }

    public final void Z0() {
        ArrayList arrayList;
        if (this.d.k1 instanceof gw1) {
            x20 x20Var = this.Q;
            int childCount = x20Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = Z1;
                if (i >= childCount) {
                    break;
                }
                View childAt = x20Var.getChildAt(i);
                if (childAt instanceof qg8) {
                    qg8 qg8Var = (qg8) childAt;
                    qu6 y0 = y0(((Integer) qg8Var.getTag()).intValue());
                    if (y0 != null) {
                        qg8Var.setNum(arrayList.indexOf(Integer.valueOf(y0.C)));
                    }
                }
                i++;
            }
            cv cvVar = this.K;
            int childCount2 = cvVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = cvVar.getChildAt(i2);
                if (childAt2 instanceof qg8) {
                    qg8 qg8Var2 = (qg8) childAt2;
                    qu6 y02 = y0(((Integer) qg8Var2.getTag()).intValue());
                    if (y02 != null) {
                        qg8Var2.setNum(arrayList.indexOf(Integer.valueOf(y02.C)));
                    }
                }
            }
        }
    }

    public final void a1() {
        ArrayList arrayList;
        n72 n72Var;
        HashMap hashMap;
        b32 b32Var = this.d;
        org.telegram.ui.ActionBar.e eVar = b32Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = b32Var.k1;
        if (eVar instanceof gw1) {
            x20 x20Var = this.Q;
            int childCount = x20Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = Z1;
                n72Var = this.S;
                hashMap = Y1;
                if (i >= childCount) {
                    break;
                }
                View childAt = x20Var.getChildAt(i);
                if (childAt instanceof qg8) {
                    qg8 qg8Var = (qg8) childAt;
                    int T = RecyclerView.T(childAt);
                    if (n72Var.f && T > this.X0) {
                        T--;
                    }
                    if (n72Var.d && this.r1 == this.s1) {
                        T--;
                    }
                    qu6 y0 = y0(T);
                    qg8Var.setHasSpoiler(y0 != null && y0.M);
                    qg8Var.setHighQuality(y0 != null && y0.c());
                    if ((eVar2 instanceof gw1) && b32Var.X2) {
                        qg8Var.d(y0 != null ? arrayList.indexOf(Integer.valueOf(y0.C)) : -1, y0 != null && hashMap.containsKey(Integer.valueOf(y0.C)), true);
                    } else {
                        qg8Var.d(-1, y0 != null && hashMap.containsKey(Integer.valueOf(y0.C)), true);
                    }
                }
                i++;
            }
            cv cvVar = this.K;
            int childCount2 = cvVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = cvVar.getChildAt(i2);
                if (childAt2 instanceof qg8) {
                    qg8 qg8Var2 = (qg8) childAt2;
                    int T2 = RecyclerView.T(childAt2);
                    if (n72Var.f && T2 > this.X0) {
                        T2--;
                    }
                    if (n72Var.d && this.r1 == this.s1) {
                        T2--;
                    }
                    qu6 y02 = y0(T2);
                    qg8Var2.setHasSpoiler(y02 != null && y02.M);
                    qg8Var2.setHighQuality(y02 != null && y02.c());
                    if ((eVar2 instanceof gw1) && b32Var.X2) {
                        qg8Var2.d(y02 != null ? arrayList.indexOf(Integer.valueOf(y02.C)) : -1, y02 != null && hashMap.containsKey(Integer.valueOf(y02.C)), true);
                    } else {
                        qg8Var2.d(-1, y02 != null && hashMap.containsKey(Integer.valueOf(y02.C)), true);
                    }
                }
            }
        }
    }

    public final void b1(boolean z) {
        TextView textView = this.B0;
        if (textView != null) {
            b32 b32Var = this.d;
            byte b = b32Var.Z1;
            ny0 ny0Var = b32Var.v2;
            if (b != 0 || b32Var.c2 || b32Var.I0) {
                return;
            }
            HashMap hashMap = Y1;
            Iterator it = hashMap.entrySet().iterator();
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                if (((qu6) ((Map.Entry) it.next()).getValue()).b) {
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
                textView.setText(fi6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    ny0Var.setText(fi6.G(max, "PhotosSelected", new Object[0]));
                }
            } else if (z3) {
                textView.setText(fi6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    ny0Var.setText(fi6.G(max, "MediaSelected", new Object[0]));
                }
            } else {
                textView.setText(fi6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    ny0Var.setText(fi6.G(max, "VideosSelected", new Object[0]));
                }
            }
            b32Var.N0 = max > 1;
            b32Var.E(true);
            this.b0 = max;
        }
    }

    @Override // p22
    public final void c(Editable editable) {
        Object obj;
        int i = 0;
        while (true) {
            ArrayList arrayList = Z1;
            if (i >= arrayList.size()) {
                return;
            }
            if (i == 0) {
                Object obj2 = arrayList.get(i);
                HashMap hashMap = Y1;
                Object obj3 = hashMap.get(obj2);
                if (obj3 instanceof qu6) {
                    qu6 clone = ((qu6) obj3).clone();
                    CharSequence[] charSequenceArr = {editable};
                    clone.n = my6.d0(wkc.t0).Y(charSequenceArr, false, true);
                    clone.a = charSequenceArr[0];
                    obj = clone;
                } else {
                    boolean z = obj3 instanceof uu6;
                    obj = obj3;
                    if (z) {
                        uu6 clone2 = ((uu6) obj3).clone();
                        CharSequence[] charSequenceArr2 = {editable};
                        clone2.n = my6.d0(wkc.t0).Y(charSequenceArr2, false, true);
                        clone2.I = charSequenceArr2[0];
                        obj = clone2;
                    }
                }
                hashMap.put(obj2, obj);
            }
            i++;
        }
    }

    @Override // p22
    public final void c0(ir irVar) {
        irVar.d(this.p0 || this.n0 || !this.S.e || this.m1 || this.n1);
        i72 i72Var = this.e0;
        irVar.d((i72Var == null || !i72Var.isInited() || this.c0) ? false : true);
        irVar.d(this.e0 != null);
    }

    public final int c1(View view) {
        bh9 V;
        n72 n72Var;
        int Q;
        if (!(view.getLayoutParams() instanceof ng9) || (V = this.Q.V(view)) == null) {
            return TLObject.FLAG_31;
        }
        int i = V.f;
        if (i == 0) {
            int b = V.b();
            return (b == -1 || (Q = (n72Var = this.S).Q(b)) < 0 || Q >= n72Var.s - n72Var.r) ? TLObject.FLAG_31 : Q;
        }
        if (i == 1) {
            return -1;
        }
        if (i == 4) {
            return -3;
        }
        if (i == 8) {
            return -2;
        }
        return TLObject.FLAG_31;
    }

    @Override // p22
    public final boolean d() {
        return !this.n0;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.q4) {
            l0(false);
        }
    }

    @Override // p22
    public final boolean e() {
        Iterator it = Y1.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof qu6) {
                if (((qu6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof uu6) && ((uu6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // p22
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, rectF, this.Q, true);
        h(canvas, rectF, this.T, false);
    }

    public final int f0(qu6 qu6Var, int i) {
        Integer valueOf = Integer.valueOf(qu6Var.C);
        HashMap hashMap = Y1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = Z1;
        if (containsKey) {
            qu6Var.N = 0L;
            qu6Var.M = false;
            qu6Var.O = null;
            qu6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            b1(false);
            Z0();
            if (i >= 0) {
                qu6Var.e();
                this.I1.X(i);
            }
            return indexOf;
        }
        qu6Var.N = getStarsPrice();
        qu6Var.M = getStarsPrice() > 0;
        qu6Var.R = false;
        if (A0()) {
            qu6Var.O = Boolean.valueOf(!j0());
        }
        qu6Var.z = Boolean.valueOf(qu6Var.c());
        boolean n0 = n0(true);
        hashMap.put(valueOf, qu6Var);
        arrayList.add(valueOf);
        if (n0) {
            a1();
            return -1;
        }
        b1(true);
        return -1;
    }

    public final void g0(float f) {
        ObjectAnimator objectAnimator = this.M1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        x20 x20Var = this.Q;
        hf9 fastScroll = x20Var.getFastScroll();
        if (f > 0.0f) {
            fastScroll.setIsVisible(this.S.E(x20Var));
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<hf9, Float>) View.ALPHA, fastScroll.getAlpha(), f);
        this.M1 = ofFloat;
        ofFloat.setDuration(100L);
        this.M1.start();
    }

    public List<Object> getAllPhotosArray() {
        fx4 fx4Var = this.r1;
        ArrayList arrayList = X1;
        return fx4Var != null ? new zx4(arrayList, this.r1.e, b2) : !arrayList.isEmpty() ? arrayList : new ArrayList(0);
    }

    @Override // p22
    public int getButtonsHideOffset() {
        return this.d.N0() + super.getButtonsHideOffset();
    }

    public float getCameraOpenProgress() {
        return this.q0;
    }

    @Override // p22
    public int getCurrentItemTop() {
        if (D0()) {
            return this.T1;
        }
        x20 x20Var = this.Q;
        int childCount = x20Var.getChildCount();
        z54 z54Var = this.T;
        if (childCount <= 0) {
            int paddingTop = x20Var.getPaddingTop();
            this.T1 = paddingTop;
            x20Var.setTopGlowOffset(paddingTop);
            z54Var.setTranslationY(0.0f);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = x20Var.getChildAt(0);
        kf9 kf9Var = (kf9) x20Var.I(childAt);
        int top = childAt.getTop() - this.V1;
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || kf9Var == null || kf9Var.b() != 0) {
            top = M;
        }
        z54Var.setTranslationY(x20Var.getTranslationY() + ((((getMeasuredHeight() - top) - bm.M(50.0f)) - z54Var.getMeasuredHeight()) / 2.0f) + top);
        x20Var.setTopGlowOffset(top);
        this.T1 = top;
        return top;
    }

    @Override // p22
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override // p22
    public w22 getHeaderSpec() {
        w22 headerSpec = super.getHeaderSpec();
        l62 l62Var = null;
        TextView textView = this.O;
        headerSpec.a = textView != null ? textView.getText() : null;
        ArrayList arrayList = this.t1;
        if (arrayList != null && !arrayList.isEmpty()) {
            l62Var = this.L1;
        }
        headerSpec.b = l62Var;
        this.d.c0(headerSpec, false);
        return headerSpec;
    }

    @Override // p22
    public int getListTopPadding() {
        return this.Q.getPaddingTop();
    }

    @Override // p22
    public int getSelectedItemsCount() {
        return Z1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return Y1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : Y1.values()) {
            if (obj instanceof qu6) {
                qu6 qu6Var = (qu6) obj;
                if (!qu6Var.b && qu6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : Y1.values()) {
            if (obj instanceof qu6) {
                qu6 qu6Var = (qu6) obj;
                if (qu6Var.c() && !qu6Var.b && qu6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public ArrayList<Object> getSelectedPhotosOrder() {
        return Z1;
    }

    public long getStarsPrice() {
        Iterator it = Y1.entrySet().iterator();
        if (it.hasNext()) {
            return ((qu6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    public final void h0() {
        int i;
        i72 i72Var = this.e0;
        if (i72Var != null) {
            if (!this.n0) {
                i72Var.setTranslationX(this.j0[0]);
            }
            int i2 = this.W0;
            int i3 = (i2 << 1) + this.Y0.b;
            if (D0() && (i = this.a1.c.a[2]) > i2) {
                i3 = u0(2) + (i << 1);
                i2 = i;
            }
            if (this.n0) {
                return;
            }
            this.e0.setClipTop((int) this.l0);
            this.e0.setClipBottom((int) this.m0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
            if (layoutParams.height == i3 && layoutParams.width == i2) {
                return;
            }
            layoutParams.width = i2;
            layoutParams.height = i3;
            this.e0.setLayoutParams(layoutParams);
            bm.f3(new kz1(this, layoutParams, (byte) 19));
        }
    }

    @Override // p22
    public final void i() {
        boolean z = this.F1;
        int i = z ? vxb.Qg : vxb.d5;
        int i2 = vxb.W6;
        rxb rxbVar = this.c;
        this.T.setTextColor(vxb.u0(i2, rxbVar));
        int i3 = vxb.u5;
        x20 x20Var = this.Q;
        xyb.H(x20Var, i3, rxbVar);
        x20Var.M(0);
        xyb.X(this.O, i, rxbVar);
        int u0 = vxb.u0(z ? vxb.Qg : vxb.y8, rxbVar);
        c72 c72Var = this.N;
        c72Var.O(u0, false);
        c72Var.O(vxb.u0(z ? vxb.Qg : vxb.y8, rxbVar), true);
        c72Var.I(vxb.u0(z ? vxb.Sg : vxb.A8, rxbVar));
        vxb.A1(vxb.u0(i, rxbVar), this.P);
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [int[], java.io.Serializable] */
    public final void i0() {
        ix4 ix4Var;
        int i;
        int i2;
        fx4 fx4Var;
        fx4 fx4Var2;
        if (this.v1 == null) {
            return;
        }
        if (PhotoViewer.r0().V0() && !MediaController.M1) {
            bm.g3(this.w1, 500L);
            return;
        }
        jy4 jy4Var = this.v1;
        qo qoVar = null;
        this.v1 = null;
        fx4 fx4Var3 = this.r1;
        boolean z = fx4Var3 == this.s1;
        n72 n72Var = this.S;
        Object[] P = n72Var.P();
        js0 js0Var = this.R;
        int K0 = js0Var.K0();
        View m = K0 != -1 ? js0Var.m(K0) : null;
        x20 x20Var = this.Q;
        if (m != null) {
            i = mg9.y(m) - x20Var.getPaddingTop();
            if (K0 < P.length) {
                Object obj = P[K0];
                if ((obj instanceof ix4) && (fx4Var2 = this.r1) != null) {
                    ix4[] ix4VarArr = fx4Var2.e;
                    if (ix4VarArr.length > 0 && obj != ix4VarArr[0]) {
                        ix4Var = (ix4) obj;
                    }
                }
            }
            ix4Var = null;
        } else {
            ix4Var = null;
            i = 0;
            K0 = -1;
        }
        this.u1 = jy4Var;
        b2.P(jy4Var, new p32((byte) 8));
        fx4 fx4Var4 = jy4Var == null ? null : Q0() ? jy4Var.e : jy4Var.f;
        this.s1 = fx4Var4;
        fx4 fx4Var5 = this.r1;
        b32 b32Var = this.d;
        if (fx4Var5 == null || z || (b32Var != null && b32Var.H0)) {
            this.r1 = fx4Var4;
        } else {
            fx4 d = jy4Var.d(fx4Var5);
            this.r1 = d != null ? d : this.s1;
            if (d == null) {
                this.O.setText(fi6.M0(2131752197, null));
            }
        }
        this.y1 = false;
        this.T.c();
        boolean z2 = fx4Var3 != null && (fx4Var = this.r1) != null && fx4Var3.a == fx4Var.a && fx4Var3.b == fx4Var.b;
        boolean z3 = x20Var.H && b32Var.isShowing() && b32Var.H1 == this;
        if (z2 && z3) {
            ix4[] ix4VarArr2 = fx4Var3.e;
            ix4[] ix4VarArr3 = this.r1.e;
            gx4 gx4Var = new gx4();
            gx4Var.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= ix4VarArr2.length && i4 >= ix4VarArr3.length) {
                    break;
                }
                if (i3 < ix4VarArr2.length && i4 < ix4VarArr3.length) {
                    ix4 ix4Var2 = ix4VarArr2[i3];
                    ix4 ix4Var3 = ix4VarArr3[i4];
                    if (ix4Var2 != ix4Var3) {
                        int a = ix4.a(ix4Var2, ix4Var3);
                        if (a == 0) {
                            if (!ix4Var2.c(ix4Var3)) {
                                gx4Var.a(2, i4, 1);
                            }
                        } else if (a < 0) {
                            gx4Var.a(0, i4, 1);
                            i3++;
                        } else {
                            gx4Var.a(1, i4, 1);
                            i4++;
                        }
                    }
                    i3++;
                    i4++;
                } else if (i3 < ix4VarArr2.length) {
                    gx4Var.a(0, i4, ix4VarArr2.length - i3);
                    i3 = ix4VarArr2.length;
                } else {
                    gx4Var.a(1, i4, ix4VarArr3.length - i4);
                    i4 = ix4VarArr3.length;
                }
            }
            qoVar = new qo(gx4Var.a, gx4Var.b, gx4Var.c, (int[]) gx4Var.e);
        }
        Object[] P2 = n72Var.P();
        if (qoVar == null || qoVar.d + qoVar.e > 300) {
            i2 = 0;
            n72Var.f();
        } else {
            i2 = 0;
            n68.a(new z62(P, P2), false).c(n72Var);
            n72Var.m(0, n72Var.b());
        }
        if (K0 != -1 && z2 && z3 && !D0()) {
            if (ix4Var != null) {
                while (true) {
                    if (i2 >= P2.length) {
                        break;
                    }
                    Object obj2 = P2[i2];
                    if ((obj2 instanceof ix4) && ((ix4) obj2).d(ix4Var)) {
                        K0 = i2;
                        break;
                    }
                    i2++;
                }
            }
            if (K0 < P2.length) {
                js0Var.g1(K0, i);
            }
        }
        this.M.f();
        V0();
    }

    @Override // p22
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.T);
    }

    public final void l0(boolean z) {
        n72 n72Var;
        b32 b32Var = this.d;
        boolean z2 = b32Var.W0;
        org.telegram.ui.ActionBar.e eVar = b32Var.k1;
        if (z2 || !this.J) {
            return;
        }
        boolean z3 = this.l1;
        boolean z4 = this.m1;
        org.telegram.ui.ActionBar.e Q = eVar == null ? LaunchActivity.Q() : eVar;
        if (Q == null || Q.getParentActivity() == null) {
            return;
        }
        boolean z5 = false;
        if (doa.u0) {
            boolean z6 = Q.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0;
            this.m1 = z6;
            if (z6) {
                if (z) {
                    try {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE"}, 17);
                    } catch (Exception unused) {
                    }
                }
                this.l1 = false;
            } else {
                if (z || doa.L0) {
                    CameraController.getInstance().initCamera(null);
                }
                z5 = CameraController.getInstance().isCameraInitied();
                this.l1 = z5;
            }
        } else {
            this.l1 = false;
        }
        if ((z3 != z5 || z4 != this.m1) && (n72Var = this.S) != null) {
            n72Var.f();
        }
        if (b32Var.W0 || !b32Var.isShowing() || !this.l1 || b32Var.f.b == 0 || this.n0) {
            return;
        }
        S0();
    }

    public final void m0() {
        bh9 M;
        float[] fArr;
        if (PhotoViewer.C0() && PhotoViewer.r0().o5 != null && PhotoViewer.r0().o5.W) {
            return;
        }
        i72 i72Var = this.e0;
        if (i72Var != null) {
            i72Var.invalidateOutline();
        }
        int i = this.X0 - 1;
        x20 x20Var = this.Q;
        bh9 M2 = x20Var.M(i);
        if (M2 != null) {
            M2.a.invalidateOutline();
        }
        if ((!this.S.d || !this.l1 || this.r1 != this.s1) && (M = x20Var.M(0)) != null) {
            M.a.invalidateOutline();
        }
        i72 i72Var2 = this.e0;
        if (i72Var2 != null) {
            i72Var2.invalidate();
        }
        b32 b32Var = this.d;
        g72 g72Var = this.g0;
        if (g72Var != null) {
            ((ViewGroup.MarginLayoutParams) g72Var.getLayoutParams()).topMargin = bm.M(2.0f) + b32Var.T.c;
        }
        if (this.l1) {
            int childCount = x20Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.j0;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = x20Var.getChildAt(i2);
                if (!(childAt instanceof kg8)) {
                    i2++;
                } else if (childAt.isAttachedToWindow()) {
                    float y = getY() + x20Var.getY() + childAt.getY();
                    float y2 = b32Var.d.getY() + y;
                    float x = (b32Var.d.getX() + (getX() + (x20Var.getX() + childAt.getX()))) - b32Var.T.b;
                    b32Var.T();
                    iz izVar = b32Var.f3;
                    float f = izVar.F > 0.0f ? izVar.E : izVar.u;
                    zc1 zc1Var = b32Var.G4;
                    if (zc1Var != null && zc1Var.g()) {
                        f = Math.max(f, b32Var.G4.e() + b32Var.G4.getY());
                    }
                    float f2 = y < f ? f - y : 0.0f;
                    if (f2 != this.l0) {
                        this.l0 = f2;
                        i72 i72Var3 = this.e0;
                        if (i72Var3 != null) {
                            i72Var3.invalidateOutline();
                            this.e0.invalidate();
                        }
                    }
                    float f3 = izVar.H > 0.0f ? izVar.G : izVar.e;
                    zc1 zc1Var2 = b32Var.G4;
                    if (zc1Var2 != null) {
                        f3 -= zc1Var2.d() - bm.M(6.0f);
                    }
                    float measuredHeight = childAt.getMeasuredHeight() + this.Y0.b;
                    if (y + measuredHeight > f3) {
                        this.m0 = Math.min(-bm.M(5.0f), y - f3) + measuredHeight;
                    } else {
                        this.m0 = 0.0f;
                    }
                    fArr[0] = x;
                    fArr[1] = y2;
                    h0();
                    return;
                }
            }
            if (this.l0 != 0.0f) {
                this.l0 = 0.0f;
                i72 i72Var4 = this.e0;
                if (i72Var4 != null) {
                    i72Var4.invalidateOutline();
                    this.e0.invalidate();
                }
            }
            fArr[0] = bm.M(-400.0f);
            fArr[1] = 0.0f;
            h0();
        }
    }

    public final boolean n0(boolean z) {
        if (getStarsPrice() <= 0) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            HashMap hashMap = Y1;
            if (hashMap.size() <= 10 - (z ? 1 : 0)) {
                break;
            }
            ArrayList arrayList = Z1;
            if (!arrayList.isEmpty()) {
                Object obj = hashMap.get(arrayList.get(0));
                if (!(obj instanceof qu6)) {
                    break;
                }
                f0((qu6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean o0(qu6 qu6Var) {
        boolean z = this.I0;
        rxb rxbVar = this.c;
        b32 b32Var = this.d;
        if (z || !qu6Var.b) {
            if (this.J0 || qu6Var.b) {
                return false;
            }
            if (!b32Var.L()) {
                c4c.x(null, 2131749280, new m41(b32Var.y2, rxbVar), null);
                return true;
            }
        } else if (!b32Var.L()) {
            c4c.x(null, 2131749276, new m41(b32Var.y2, rxbVar), null);
            return true;
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.q1 != i5) {
            this.q1 = i5;
            n72 n72Var = this.S;
            if (n72Var != null) {
                n72Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        m0();
    }

    public final void p0() {
        if (this.n1) {
            boolean C0 = C0();
            this.n1 = C0;
            if (!C0) {
                E0();
            }
            this.S.f();
            this.M.f();
        }
    }

    public final void q0() {
        String M0 = fi6.M0(2131751113, null);
        c8 c8Var = this.z1;
        c8Var.setText(M0);
        c8Var.setAnimatedIcon(R.raw.photo_spoiler);
        this.d.q2.S(1);
        HashMap hashMap = Y1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((qu6) ((Map.Entry) it.next()).getValue()).e();
            }
            hashMap.clear();
            Z1.clear();
        }
        ArrayList arrayList = X1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                qu6 qu6Var = (qu6) arrayList.get(i);
                new File(qu6Var.I).delete();
                if (qu6Var.h != null) {
                    new File(qu6Var.h).delete();
                }
                if (qu6Var.c != null) {
                    new File(qu6Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.S.f();
        this.M.f();
    }

    @Override // p22
    public final int r() {
        return 1;
    }

    public final void r0(boolean z) {
        i72 i72Var;
        if (this.E0 || this.e0 == null) {
            return;
        }
        int i = this.W0;
        int[] iArr = this.r0;
        iArr[1] = i;
        iArr[2] = (i << 1) + this.Y0.b;
        Runnable runnable = this.z0;
        if (runnable != null) {
            bm.r(runnable);
            this.z0 = null;
        }
        bm.l3(this.d, ((double) bm.B(vxb.u0(vxb.U6, this.c))) > 0.721d);
        TextView textView = this.B0;
        cv cvVar = this.K;
        kd kdVar = this.v0;
        x20 x20Var = this.Q;
        ImageView[] imageViewArr = this.h0;
        hed hedVar = this.x0;
        if (z) {
            this.O1 = this.e0.getTranslationY();
            this.p0 = true;
            if (x20Var != null) {
                x20Var.invalidate();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(kdVar, (Property<kd, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(hedVar, (Property<hed, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(cvVar, (Property<cv, Float>) property, 0.0f));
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
            this.G1.d();
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(f73.f);
            animatorSet.addListener(new x62(this, (byte) 3));
            animatorSet.start();
        } else {
            this.N1 = false;
            setAlertKeepScreenOn(false);
            setCameraOpenProgress(0.0f);
            iArr[0] = 0;
            setCameraOpenProgress(0.0f);
            kdVar.setAlpha(0.0f);
            kdVar.setVisibility(8);
            hedVar.setAlpha(0.0f);
            hedVar.setTag(null);
            hedVar.setVisibility(8);
            cvVar.setAlpha(0.0f);
            textView.setAlpha(0.0f);
            cvVar.setVisibility(8);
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
            i72 i72Var2 = this.e0;
            if (i72Var2 != null) {
                i72Var2.setFpsLimit(30);
                this.e0.setSystemUiVisibility(1024);
            }
            if (x20Var != null) {
                x20Var.invalidate();
            }
        }
        i72 i72Var3 = this.e0;
        if (i72Var3 != null) {
            i72Var3.setImportantForAccessibility(0);
        }
        x20Var.setImportantForAccessibility(0);
        if (we6.e(360928) || (i72Var = this.e0) == null) {
            return;
        }
        i72Var.showTexture(false, z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.p1) {
            return;
        }
        super.requestLayout();
    }

    public final float s0() {
        if (!D0()) {
            return this.X0 >= 5 ? 0.85f : 1.0f;
        }
        fc5 fc5Var = this.a1.c;
        int i = fc5Var.r;
        return bm.U1(i >= 5 ? 0.85f : 1.0f, i + 1 >= 5 ? 0.85f : 1.0f, fc5Var.z);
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
        b32 b32Var = this.d;
        b32Var.getClass();
        ez ezVar = b32Var.b;
        float width = ezVar.getWidth();
        float height = ezVar.getHeight();
        float[] fArr = this.j0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.O1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
        float textureHeight = this.e0.getTextureHeight(f2, f3) / this.e0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.N1;
        i72 i72Var = this.e0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            i72Var.getTextureView().setScaleX(f10);
            this.e0.getTextureView().setScaleY(f10);
            float f11 = f4 * f9;
            this.e0.setTranslationX(((0.0f * f) + f11) - (((1.0f - ((f8 * f9) + f)) * width) / 2.0f));
            float f12 = f5 * f9;
            this.e0.setTranslationY(((f6 * f) + f12) - (((1.0f - ((f7 * f9) + f)) * height) / 2.0f));
            this.P1 = f12 - this.e0.getTranslationY();
            this.Q1 = (height * f) + (((f5 + f3) * f9) - this.e0.getTranslationY());
            this.S1 = f11 - this.e0.getTranslationX();
            this.R1 = (width * f) + (((f4 + f2) * f9) - this.e0.getTranslationX());
        } else {
            i = (int) f2;
            i2 = (int) f3;
            i72Var.getTextureView().setScaleX(1.0f);
            this.e0.getTextureView().setScaleY(1.0f);
            this.P1 = 0.0f;
            this.Q1 = height;
            this.S1 = 0.0f;
            this.R1 = width;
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
        HashMap hashMap = Y1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                qu6 qu6Var = (qu6) ((Map.Entry) it.next()).getValue();
                qu6Var.N = j;
                qu6Var.M = j > 0;
                qu6Var.R = false;
            }
        }
        Q(getSelectedItemsCount());
        if (n0(false)) {
            a1();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        b32 b32Var = this.d;
        if (b32Var.E == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            x20 x20Var = this.Q;
            int childCount = x20Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = x20Var.getChildAt(i);
                if (childAt instanceof qg8) {
                    ((qg8) childAt).setMarkPulse(1.0f + f2);
                }
            }
        }
        super.setTranslationY(f);
        b32Var.d.invalidate();
        invalidate();
    }

    @Override // p22
    public final void t() {
        m0();
        invalidate();
    }

    public final void t0(Canvas canvas, boolean z, int i) {
        Paint paint;
        fc5 fc5Var = this.a1.c;
        int M = bm.M(16.0f);
        float f = fc5Var.A;
        int i2 = i == 0 ? fc5Var.v : 0;
        float f2 = fc5Var.y;
        float f3 = (i2 * f2) + f;
        float[] fArr = this.h1;
        fArr[0] = f3;
        fArr[1] = ((i == 0 ? fc5Var.u : 0) * f2) + fc5Var.B;
        fArr[2] = ((fc5Var.c(i) * fc5Var.y) + f3) - fc5Var.x;
        float f4 = fArr[1];
        float f5 = M;
        if (f4 + f5 < 0.0f || f4 > this.Q.getHeight()) {
            return;
        }
        if (this.e1 == null || this.i1 != M) {
            this.i1 = M;
            Path path = new Path();
            this.e1 = path;
            path.moveTo(0.0f, 0.0f);
            this.e1.lineTo(f5, 0.0f);
            float f6 = M << 1;
            this.e1.arcTo(new RectF(0.0f, 0.0f, f6, f6), 270.0f, -90.0f, false);
            this.e1.close();
            this.f1 = new Paint(1);
            Paint paint2 = new Paint(1);
            this.g1 = paint2;
            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        if (z) {
            paint = this.g1;
        } else {
            paint = this.f1;
            paint.setColor(this.d.f4);
        }
        float e = fc5Var.e();
        int[] iArr = fc5Var.d;
        int i3 = fc5Var.r;
        float g = fc5.g(iArr[i3], iArr[i3 + 1], fc5Var.z) + e;
        float max = Math.max(fArr[0], e);
        float min = Math.min(fArr[2], g);
        canvas.save();
        canvas.translate(max, f4);
        canvas.drawPath(this.e1, paint);
        canvas.restore();
        canvas.save();
        canvas.translate(min, f4);
        canvas.scale(-1.0f, 1.0f);
        canvas.drawPath(this.e1, paint);
        canvas.restore();
    }

    @Override // p22
    public final void u() {
        m0();
        i72 i72Var = this.e0;
        if (i72Var != null) {
            i72Var.invalidateOutline();
            this.e0.invalidate();
        }
        invalidate();
    }

    public final int u0(int i) {
        int i2 = this.j1;
        int M = bm.M(2.0f);
        int M2 = bm.M(2.0f);
        int max = Math.max(1, i);
        return Math.max(Math.min(1, M2), Math.min(M2, Math.round(Math.max(0, (Math.max(0, i2 - (Math.max(M, M2) << 1)) - ((max - 1) * M2)) / max) * 0.017857144f)));
    }

    @Override // p22
    public final boolean v(MotionEvent motionEvent) {
        i72 i72Var;
        if (!this.p0) {
            if (this.n0 && motionEvent != null) {
                boolean z = this.S0;
                hed hedVar = this.x0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.Q0;
                    hedVar.getHitRect(rect);
                    if (hedVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    cv cvVar = this.K;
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
                                    hedVar.b(false, f);
                                    this.d.d.invalidate();
                                    this.e0.setZoom(this.N0);
                                    T0(true);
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
                            } else if (this.U0 && (i72Var = this.e0) != null) {
                                i72Var.setTranslationY(i72Var.getTranslationY() + f3);
                                this.R0 = y;
                                hedVar.setTag(null);
                                Runnable runnable = this.z0;
                                if (runnable != null) {
                                    bm.r(runnable);
                                    this.z0 = null;
                                }
                                if (kdVar.getTag() == null) {
                                    kdVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(kdVar, (Property<kd, Float>) property, 0.0f), ObjectAnimator.ofFloat(hedVar, (Property<hed, Float>) property, 0.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(cvVar, (Property<cv, Float>) property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(f73.f);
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
                            i72 i72Var2 = this.e0;
                            if (i72Var2 != null) {
                                if (Math.abs(i72Var2.getTranslationY()) > this.e0.getMeasuredHeight() / 6.0f) {
                                    r0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.e0, (Property<i72, Float>) View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(kdVar, (Property<kd, Float>) property, 1.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(cvVar, (Property<cv, Float>) property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.u0);
                                animatorSet2.start();
                                kdVar.setTag(null);
                                return true;
                            }
                        } else {
                            i72 i72Var3 = this.e0;
                            if (i72Var3 != null && !this.P0) {
                                i72Var3.getLocationOnScreen(this.k0);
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

    public final float v0(View view) {
        b32 b32Var = this.d;
        iz izVar = b32Var.f3;
        return bm.U1(b32Var.d.getY() + (izVar.H > 0.0f ? izVar.G : izVar.e), b32Var.b.getHeight(), this.q0) - view.getY();
    }

    public final float w0(View view) {
        b32 b32Var = this.d;
        iz izVar = b32Var.f3;
        return bm.U1(b32Var.d.getY() + (izVar.F > 0.0f ? izVar.E : izVar.u), 0.0f, this.q0) - view.getY();
    }

    @Override // p22
    public final void x() {
        ov7.e().n(this, ov7.q4);
        ny4.a().c(this.x1);
        bm.r(this.w1);
        this.v1 = null;
    }

    public final qg8 x0(int i) {
        x20 x20Var = this.Q;
        int childCount = x20Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = x20Var.getChildAt(i2);
            if (childAt.getTop() < x20Var.getMeasuredHeight() - this.d.i0() && (childAt instanceof qg8)) {
                qg8 qg8Var = (qg8) childAt;
                if (qg8Var.getImageView().getTag() != null && ((Integer) qg8Var.getImageView().getTag()).intValue() == i) {
                    return qg8Var;
                }
            }
        }
        return null;
    }

    @Override // p22
    public final boolean y() {
        if (this.p0) {
            return true;
        }
        if (this.n0) {
            r0(true);
            return true;
        }
        dc5 dc5Var = this.a1;
        if (dc5Var != null) {
            dc5Var.b();
        }
        B0(true);
        return false;
    }

    public final qu6 y0(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = X1;
        int size = arrayList.size();
        if (i < size) {
            return (qu6) arrayList.get(i);
        }
        int i2 = i - size;
        fx4 fx4Var = this.r1;
        if (fx4Var == null) {
            return null;
        }
        ix4[] ix4VarArr = fx4Var.e;
        if (i2 < ix4VarArr.length) {
            return b2.B(ix4VarArr[i2]);
        }
        return null;
    }

    @Override // p22
    public final void z(int i) {
        B0((i == 0 || i == 2) ? false : true);
    }

    public final int z0(int i, int i2, int i3) {
        int u0;
        if (this.n1) {
            u0 = bm.M(400.0f);
        } else {
            n72 n72Var = this.S;
            int b = n72Var.b() - 1;
            if (this.H0 && !this.n1 && n72Var.e && !this.m1) {
                int i4 = n72Var.s;
                b = i4 + (i4 <= i ? 0 : 1);
            }
            u0 = (u0(i) + i2) * ((int) Math.ceil(b / i));
        }
        boolean z = this.r;
        b32 b32Var = this.d;
        return Math.max(0, (((i3 - (z ? 0 : b32Var.T.c)) - this.f) - (bm.M(6.0f) + b32Var.N0())) - u0);
    }
}
