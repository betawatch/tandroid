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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ChatAttachAlertPhotoLayout extends g42 implements m28 {
    public static boolean T1;
    public static final ArrayList U1 = new ArrayList();
    public static final HashMap V1 = new HashMap();
    public static final ArrayList W1 = new ArrayList();
    public static int X1 = -1;
    public static final g35 Y1 = new g35((byte) 0);
    public final l9f A0;
    public final c8 A1;
    public AnimatorSet B0;
    public final ii7 B1;
    public Runnable C0;
    public final boolean C1;
    public Boolean D0;
    public final pp D1;
    public final TextView E0;
    public boolean E1;
    public final TextView F0;
    public final s82 F1;
    public final ImageView G0;
    public final vi G1;
    public boolean H0;
    public f17 H1;
    public boolean I0;
    public final c82 I1;
    public boolean J0;
    public ObjectAnimator J1;
    public boolean K0;
    public boolean K1;
    public boolean L0;
    public float L1;
    public final boolean M;
    public boolean M0;
    public float M1;
    public final p82 N;
    public boolean N0;
    public float N1;
    public final yt O;
    public boolean O0;
    public float O1;
    public final f92 P;
    public float P0;
    public float P1;
    public final u82 Q;
    public float Q0;
    public int Q1;
    public final TextView R;
    public boolean R0;
    public ViewPropertyAnimator R1;
    public final Drawable S;
    public boolean S0;
    public int S1;
    public final p82 T;
    public final Rect T0;
    public final o52 U;
    public float U0;
    public final f92 V;
    public boolean V0;
    public final v94 W;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public int Z0;
    public final uo9 a0;
    public int a1;
    public int b0;
    public final o42 b1;
    public boolean c0;
    public int c1;
    public byte d0;
    public final vh5 d1;
    public int e0;
    public final zh5 e1;
    public boolean f0;
    public final o42 f1;
    public AnimatorSet g0;
    public int g1;
    public a92 h0;
    public int h1;
    public final b92 i0;
    public boolean i1;
    public final y82 j0;
    public boolean j1;
    public final ImageView[] k0;
    public boolean k1;
    public boolean l0;
    public boolean l1;
    public final float[] m0;
    public boolean m1;
    public final int[] n0;
    public int n1;
    public float o0;
    public k25 o1;
    public float p0;
    public k25 p1;
    public boolean q0;
    public ArrayList q1;
    public boolean r0;
    public n35 r1;
    public boolean s0;
    public n35 s1;
    public float t0;
    public final c82 t1;
    public final int[] u0;
    public final c92 u1;
    public int v0;
    public boolean v1;
    public m82 w0;
    public final c8 w1;
    public final DecelerateInterpolator x0;
    public final c8 x1;
    public final me y0;
    public final c8 y1;
    public final ShutterButton z0;
    public final c8 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatAttachAlertPhotoLayout(s42 s42Var, Context context, boolean z, boolean z2, bqd bqdVar) {
        super(s42Var, bqdVar, context);
        this.k0 = new ImageView[2];
        this.m0 = new float[2];
        this.n0 = new int[2];
        byte b = 5;
        this.u0 = new int[5];
        this.x0 = new DecelerateInterpolator(1.5f);
        this.D0 = null;
        this.T0 = new Rect();
        this.Z0 = an.M(80.0f);
        byte b2 = 3;
        this.a1 = 3;
        this.b1 = new o42();
        this.f1 = new o42();
        this.t1 = new c82(this, (byte) 4);
        c92 c92Var = new c92(this);
        this.u1 = c92Var;
        final byte b3 = 1;
        this.v1 = true;
        this.D1 = new pp((int[]) null);
        this.F1 = new s82(this);
        this.I1 = new c82(this, b);
        byte b4 = 0;
        this.Q1 = 0;
        this.C1 = z;
        this.M = z2;
        ArrayList arrayList = r35.a().c;
        if (!arrayList.contains(c92Var)) {
            arrayList.add(c92Var);
        }
        q28.e().b(this, q28.u4);
        j00 j00Var = s42Var.b;
        s42 s42Var2 = this.d;
        this.E1 = s42Var2.c2 != 0;
        u82 u82Var = new u82(this, context, s42Var2.j2.y(), bqdVar, (byte) 0);
        this.Q = u82Var;
        u82Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.R = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = fqd.d5;
        hrd.X(textView, i, bqdVar);
        textView.setText(oo6.M0(2131752162, null));
        textView.setTypeface(an.o());
        Drawable e = w50.e(context, R.drawable.ic_arrow_drop_down);
        this.S = e;
        hrd.x(this, e, i, bqdVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, an.M(10.0f), 0);
        u82Var.addView(textView, hyg.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.D(true);
        l0(false);
        ii7 ii7Var = new ii7(context, R.raw.position_below, oo6.M0(2131752503, null), R.raw.position_above, oo6.M0(2131752502, null), bqdVar);
        this.B1 = ii7Var;
        ii7Var.a(!this.d.k1, false);
        this.A1 = this.d.t2.e(7, R.drawable.msg_view_file, oo6.M0(2131753910, null));
        this.d.t2.a(5);
        this.d.t2.e(4, R.drawable.msg_openin, oo6.M0(2131747361, null));
        this.x1 = this.d.t2.e(1, R.drawable.msg_filehq, oo6.M0(2131745141, null));
        this.d.t2.e(0, R.drawable.msg_ungroup, oo6.M0(2131745140, null));
        this.d.t2.a(6);
        this.w1 = this.d.t2.e(3, R.drawable.msg_spoiler, oo6.M0(2131751077, null));
        this.y1 = this.d.t2.e(2, R.drawable.menu_quality_hd, oo6.M0(2131745177, null));
        t7 t7Var = this.d.t2;
        t7Var.q();
        ii7Var.setMinimumWidth(an.M(196.0f));
        byte b5 = 8;
        ii7Var.setTag(8);
        t7Var.b.addView(ii7Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ii7Var.getLayoutParams();
        if (oo6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = an.M(48.0f);
        ii7Var.setLayoutParams(layoutParams);
        ii7Var.setOnClickListener(new u6(t7Var, b2));
        this.z1 = this.d.t2.e(9, R.drawable.menu_feature_paid, oo6.M0(2131747295, null));
        this.d.t2.setFitSubItems(true);
        p82 p82Var = new p82(this, context, bqdVar, b3);
        this.T = p82Var;
        p82Var.setFastScrollEnabled(1);
        p82Var.setFastScrollVisible(true);
        p82Var.getFastScroll().setAlpha(0.0f);
        p82Var.getFastScroll().a = false;
        p82Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        p82Var.getFastScroll().setClipToOutline(true);
        p82Var.getFastScroll().l0 = this.d.N0();
        f92 f92Var = new f92(this, context, z2);
        this.V = f92Var;
        p82Var.setAdapter(f92Var);
        p82Var.j(new v82(this, b4));
        ho9 b6 = p82Var.getRecycledViewPool().b(0);
        b6.b = (byte) 120;
        ArrayList arrayList2 = b6.a;
        while (arrayList2.size() > 120) {
            jl4.v(1, arrayList2);
        }
        this.T.i(new d92(this));
        this.T.i(new kt(this.b1, b5));
        p82 p82Var2 = this.T;
        b92 b92Var = new b92(this, p82Var2);
        this.i0 = b92Var;
        p82Var2.i(b92Var);
        f92 f92Var2 = this.V;
        int i2 = 0;
        while (i2 < b5) {
            f92Var2.h.add(f92Var2.M());
            i2++;
            b5 = 8;
        }
        f92Var2.getClass();
        this.T.setClipToPadding(false);
        this.T.setItemAnimator(null);
        this.T.setLayoutAnimation(null);
        this.T.setVerticalScrollBarEnabled(false);
        hrd.H(this.T, fqd.u5, bqdVar);
        addView(this.T, hyg.d(-1, -1.0f, q28.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.T.setOnScrollListener(new w82(this, null == true ? 1 : 0));
        o52 o52Var = new o52(this, this.a1, b3);
        this.U = o52Var;
        o52Var.O = new rt0(this, b2);
        this.T.setLayoutManager(o52Var);
        p82 p82Var3 = this.T;
        vi viVar = new vi(this, z2, bqdVar, b);
        this.G1 = viVar;
        p82Var3.setOnItemClickListener(viVar);
        this.T.setOnItemLongClickListener(new d82(this, (byte) 2));
        uo9 uo9Var = new uo9(new vv6(this));
        this.a0 = uo9Var;
        this.T.k(uo9Var);
        p82 p82Var4 = this.T;
        h3a h3aVar = new h3a((Object) this, (byte) 22);
        int[] iArr = new int[5];
        for (int i3 = 0; i3 < 5; i3++) {
            iArr[i3] = 2 + i3;
        }
        vh5 vh5Var = new vh5(p82Var4, h3aVar, new xh5(iArr));
        this.d1 = vh5Var;
        p82 p82Var5 = this.T;
        this.e1 = new zh5(p82Var5, vh5Var, new xef((Object) this, (byte) 19));
        p82Var5.k(vh5Var.d);
        setBlur3Capture(this.T);
        this.n = true;
        v94 v94Var = new v94(context, bqdVar);
        this.W = v94Var;
        v94Var.setText(oo6.M0(2131747749, null));
        v94Var.setOnTouchListener(null);
        v94Var.setTextSize(16);
        addView(v94Var, hyg.c(-2.0f, -1));
        if (this.v1) {
            v94Var.b();
        } else {
            v94Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        y82 y82Var = new y82(context, paint);
        this.j0 = y82Var;
        an.Y3(y82Var, false, 1.0f, true, false);
        y82Var.setBackgroundResource(R.drawable.system);
        y82Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        y82Var.setTextSize(1, 15.0f);
        y82Var.setTypeface(an.o());
        y82Var.setAlpha(0.0f);
        y82Var.setTextColor(-1);
        y82Var.setPadding(an.M(24.0f), an.M(5.0f), an.M(10.0f), an.M(5.0f));
        j00Var.addView(y82Var, hyg.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        me meVar = new me((byte) 11, context, (Object) this);
        this.y0 = meVar;
        meVar.setVisibility(8);
        meVar.setAlpha(0.0f);
        j00Var.addView(meVar, hyg.e(-1, q28.J1, 83));
        TextView textView2 = new TextView(context);
        this.E0 = textView2;
        textView2.setBackgroundResource(R.drawable.photos_rounded);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(an.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.photos_arrow, 0);
        textView2.setCompoundDrawablePadding(an.M(4.0f));
        textView2.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        j00Var.addView(textView2, hyg.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: b82
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a92 a92Var;
                a92 a92Var2;
                byte b7 = b3;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b7) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (a92Var = chatAttachAlertPhotoLayout.h0) != null && a92Var.isInited() && chatAttachAlertPhotoLayout.q0) {
                            String currentFlashMode = chatAttachAlertPhotoLayout.h0.getCameraSession().getCurrentFlashMode();
                            String nextFlashMode = chatAttachAlertPhotoLayout.h0.getCameraSession().getNextFlashMode();
                            if (!currentFlashMode.equals(nextFlashMode)) {
                                chatAttachAlertPhotoLayout.h0.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                chatAttachAlertPhotoLayout.l0 = true;
                                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.k0;
                                ImageView imageView = imageViewArr[0];
                                if (imageView == view) {
                                    imageView = imageViewArr[1];
                                }
                                imageView.setVisibility(0);
                                ChatAttachAlertPhotoLayout.N0(imageView, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, an.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, -an.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(c93.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView));
                                animatorSet.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        boolean z4 = ChatAttachAlertPhotoLayout.T1;
                        if (chatAttachAlertPhotoLayout.h0 != null) {
                            chatAttachAlertPhotoLayout.I0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.h0.getCameraSessionObject());
                            break;
                        }
                        break;
                    default:
                        boolean z5 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.H0 && (a92Var2 = chatAttachAlertPhotoLayout.h0) != null && a92Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new o82(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        l9f l9fVar = new l9f(context);
        this.A0 = l9fVar;
        l9fVar.setVisibility(8);
        l9fVar.setAlpha(0.0f);
        j00Var.addView(l9fVar, hyg.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        l9fVar.setDelegate(new d82(this, (byte) 3));
        ShutterButton shutterButton = new ShutterButton(context);
        shutterButton.b = new DecelerateInterpolator();
        shutterButton.x = new e2b((Object) shutterButton, (byte) (null == true ? 1 : 0));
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
        shutterButton.f = g2b.a;
        this.z0 = shutterButton;
        meVar.addView(shutterButton, hyg.e(84, 84, 17));
        shutterButton.setDelegate(new n82(this, bqdVar, j00Var));
        shutterButton.setFocusable(true);
        shutterButton.setContentDescription(oo6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.G0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        meVar.addView(imageView, hyg.e(48, 48, 21));
        final byte b7 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: b82
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a92 a92Var;
                a92 a92Var2;
                byte b72 = b7;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b72) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (a92Var = chatAttachAlertPhotoLayout.h0) != null && a92Var.isInited() && chatAttachAlertPhotoLayout.q0) {
                            String currentFlashMode = chatAttachAlertPhotoLayout.h0.getCameraSession().getCurrentFlashMode();
                            String nextFlashMode = chatAttachAlertPhotoLayout.h0.getCameraSession().getNextFlashMode();
                            if (!currentFlashMode.equals(nextFlashMode)) {
                                chatAttachAlertPhotoLayout.h0.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                chatAttachAlertPhotoLayout.l0 = true;
                                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.k0;
                                ImageView imageView2 = imageViewArr[0];
                                if (imageView2 == view) {
                                    imageView2 = imageViewArr[1];
                                }
                                imageView2.setVisibility(0);
                                ChatAttachAlertPhotoLayout.N0(imageView2, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, an.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, -an.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(c93.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView2));
                                animatorSet.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        boolean z4 = ChatAttachAlertPhotoLayout.T1;
                        if (chatAttachAlertPhotoLayout.h0 != null) {
                            chatAttachAlertPhotoLayout.I0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.h0.getCameraSessionObject());
                            break;
                        }
                        break;
                    default:
                        boolean z5 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.H0 && (a92Var2 = chatAttachAlertPhotoLayout.h0) != null && a92Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new o82(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setContentDescription(oo6.M0(2131754747, null));
        int i4 = 0;
        while (i4 < b7) {
            this.k0[i4] = new ImageView(context);
            this.k0[i4].setScaleType(ImageView.ScaleType.CENTER);
            this.k0[i4].setVisibility(4);
            this.y0.addView(this.k0[i4], hyg.e(48, 48, 51));
            ImageView imageView2 = this.k0[i4];
            final Object[] objArr = null == true ? 1 : 0;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: b82
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a92 a92Var;
                    a92 a92Var2;
                    byte b72 = objArr;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    byte b8 = 0;
                    switch (b72) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.T1;
                            if (!chatAttachAlertPhotoLayout.l0 && (a92Var = chatAttachAlertPhotoLayout.h0) != null && a92Var.isInited() && chatAttachAlertPhotoLayout.q0) {
                                String currentFlashMode = chatAttachAlertPhotoLayout.h0.getCameraSession().getCurrentFlashMode();
                                String nextFlashMode = chatAttachAlertPhotoLayout.h0.getCameraSession().getNextFlashMode();
                                if (!currentFlashMode.equals(nextFlashMode)) {
                                    chatAttachAlertPhotoLayout.h0.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                    chatAttachAlertPhotoLayout.l0 = true;
                                    ImageView[] imageViewArr = chatAttachAlertPhotoLayout.k0;
                                    ImageView imageView22 = imageViewArr[0];
                                    if (imageView22 == view) {
                                        imageView22 = imageViewArr[1];
                                    }
                                    imageView22.setVisibility(0);
                                    ChatAttachAlertPhotoLayout.N0(imageView22, nextFlashMode);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    Property property = View.TRANSLATION_Y;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, an.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property, -an.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(c93.f);
                                    animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView22));
                                    animatorSet.start();
                                    break;
                                }
                            }
                            break;
                        case 1:
                            boolean z4 = ChatAttachAlertPhotoLayout.T1;
                            if (chatAttachAlertPhotoLayout.h0 != null) {
                                chatAttachAlertPhotoLayout.I0(null, false, false);
                                CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.h0.getCameraSessionObject());
                                break;
                            }
                            break;
                        default:
                            boolean z5 = ChatAttachAlertPhotoLayout.T1;
                            if (!chatAttachAlertPhotoLayout.H0 && (a92Var2 = chatAttachAlertPhotoLayout.h0) != null && a92Var2.isInited()) {
                                chatAttachAlertPhotoLayout.r0 = false;
                                chatAttachAlertPhotoLayout.h0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new o82(chatAttachAlertPhotoLayout, b8));
                                duration.start();
                                break;
                            }
                            break;
                    }
                }
            });
            this.k0[i4].setContentDescription("flash mode " + i4);
            i4++;
            b7 = 2;
        }
        TextView textView3 = new TextView(context);
        this.F0 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setText(oo6.M0(2131743719, null));
        textView3.setShadowLayer(an.M(3.33333f), 0.0f, an.M(0.666f), 1275068416);
        textView3.setPadding(an.M(6.0f), 0, an.M(6.0f), 0);
        this.y0.addView(textView3, hyg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        p82 p82Var6 = new p82(this, context, bqdVar, null == true ? 1 : 0);
        this.N = p82Var6;
        p82Var6.setVerticalScrollBarEnabled(true);
        f92 f92Var3 = new f92(this, context, false);
        this.P = f92Var3;
        p82Var6.setAdapter(f92Var3);
        for (int i5 = 0; i5 < 8; i5++) {
            f92Var3.h.add(f92Var3.M());
        }
        p82Var6.setClipToPadding(false);
        p82Var6.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        p82Var6.setItemAnimator(null);
        p82Var6.setLayoutAnimation(null);
        p82Var6.setOverScrollMode(2);
        p82Var6.setVisibility(4);
        p82Var6.setAlpha(0.0f);
        j00Var.addView(p82Var6, hyg.c(80.0f, -1));
        yt ytVar = new yt((byte) 3, null == true ? 1 : 0, null == true ? 1 : 0);
        this.O = ytVar;
        p82Var6.setLayoutManager(ytVar);
        p82Var6.setOnItemClickListener(new m5((byte) 2));
    }

    public static void D0() {
        if (r35.a().d == null) {
            MediaController.M();
        }
    }

    public static void N0(ImageView imageView, String str) {
        str.getClass();
        switch (str) {
            case "on":
                imageView.setImageResource(R.drawable.flash_on);
                imageView.setContentDescription(oo6.M0(2131754909, null));
                break;
            case "off":
                imageView.setImageResource(R.drawable.flash_off);
                imageView.setContentDescription(oo6.M0(2131754910, null));
                break;
            case "auto":
                imageView.setImageResource(R.drawable.flash_auto);
                imageView.setContentDescription(oo6.M0(2131754911, null));
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopScrollOffset() {
        return this.d.l0() + this.S1;
    }

    public static boolean j0() {
        HashMap hashMap = V1;
        if (hashMap.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (entry.getValue() instanceof f17) {
                f17 f17Var = (f17) entry.getValue();
                if (f17Var.d() && f17Var.i()) {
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
            ArrayList arrayList = W1;
            if (i >= arrayList.size()) {
                break;
            }
            Object obj = V1.get(arrayList.get(i));
            if (!TextUtils.isEmpty(obj instanceof f17 ? ((f17) obj).a : obj instanceof j17 ? ((j17) obj).I : null)) {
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

    public static boolean z0() {
        HashMap hashMap = V1;
        if (hashMap.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if ((entry.getValue() instanceof f17) && ((f17) entry.getValue()).d()) {
                return true;
            }
        }
        return false;
    }

    public final void A0(boolean z) {
        if (!this.i1 || this.h0 == null) {
            return;
        }
        M0();
        b92 b92Var = this.i0;
        b92Var.m();
        b92Var.e = -1;
        a92 a92Var = this.h0;
        a92Var.setDelegate(null);
        a92Var.destroy(z, null);
        AnimatorSet animatorSet = this.g0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.g0 = null;
        }
        this.h0 = null;
        an.i3(new u02(this, a92Var, (byte) 20), 300L);
        this.r0 = false;
    }

    @Override // g42
    public final void B() {
        a92 a92Var = this.h0;
        if (a92Var != null) {
            a92Var.setVisibility(8);
        }
        for (Map.Entry entry : V1.entrySet()) {
            if (entry.getValue() instanceof f17) {
                ((f17) entry.getValue()).getClass();
            }
        }
        this.V.f();
    }

    public final boolean B0() {
        Activity X = an.X(getContext());
        if (X == null) {
            X = this.d.n1.getParentActivity();
        }
        if (X != null) {
            return Build.VERSION.SDK_INT >= 33 ? (X.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && X.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true : X.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
        }
        return true;
    }

    @Override // g42
    public final void C() {
        vh5 vh5Var = this.d1;
        if (vh5Var != null) {
            vh5Var.c();
        }
        this.f0 = true;
        byte b = 0;
        boolean z = ((this.d.L1 instanceof n92) || this.q0) ? false : true;
        if (!z) {
            p82 p82Var = this.T;
            int childCount = p82Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                if (p82Var.getChildAt(i) instanceof on8) {
                    M0();
                    break;
                } else {
                    this.i0.m();
                    i++;
                }
            }
        }
        ViewPropertyAnimator viewPropertyAnimator = this.R1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator withEndAction = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(c93.j).withEndAction(new c82(this, b));
        this.R1 = withEndAction;
        withEndAction.start();
        if (!z) {
            J0();
            return;
        }
        a92 a92Var = this.h0;
        A0(true);
        if (a92Var != null) {
            a92Var.setVisibility(4);
        }
    }

    public final boolean C0() {
        vh5 vh5Var = this.d1;
        return vh5Var != null && vh5Var.g();
    }

    @Override // g42
    public final void D(float f) {
        a92 a92Var = this.h0;
        if (a92Var != null) {
            a92Var.setAlpha(f);
            if (f != 0.0f && this.h0.getVisibility() != 0) {
                this.h0.setVisibility(0);
            } else {
                if (f != 0.0f || this.h0.getVisibility() == 4) {
                    return;
                }
                this.h0.setVisibility(4);
            }
        }
    }

    public final int E0() {
        s42 s42Var = this.d;
        org.telegram.ui.ActionBar.e eVar = s42Var.n1;
        return ((eVar instanceof qx1) && ((qx1) eVar).k4 == 5) ? eVar.getMessagesController().r4.y0.f() - ((qx1) s42Var.n1).R6.size() : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:22|(1:24)|(1:29)|(6:31|(5:33|(1:35)|36|(1:38)|(1:40))|98|42|(1:97)|46)(1:99)|(1:96)(1:51)|52|53|54|55|(4:57|58|(2:60|61)|63)|64|65|66|67|68|69) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (wr1.t(r13) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015e, code lost:
    
        lk4.g(r0, true);
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x0127 -> B:62:0x012b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(int i, Intent intent, String str) {
        String str2;
        String str3;
        Throwable th;
        MediaMetadataRetriever mediaMetadataRetriever;
        int i2;
        int i3;
        s42 s42Var = this.d;
        boolean z = s42Var.Z0;
        org.telegram.ui.ActionBar.e eVar = s42Var.n1;
        if (z) {
            return;
        }
        T1 = true;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        if (i == 0) {
            PhotoViewer.s0().U1(eVar.getParentActivity(), null, this.c);
            PhotoViewer s0 = PhotoViewer.s0();
            int i4 = s42Var.Z2;
            boolean z2 = s42Var.a3;
            s0.h = i4;
            s0.n = z2;
            Pair P0 = an.P0(str);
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
                    int i6 = X1;
                    X1 = i6 - 1;
                    f17 f17Var = new f17(i6, str, ((Integer) P0.first).intValue(), false, i5, i3);
                    f17Var.m(P0);
                    f17Var.L = true;
                    I0(f17Var, false, true);
                    return;
                }
            } catch (Exception unused2) {
                i2 = 0;
            }
            int i52 = i2;
            int i62 = X1;
            X1 = i62 - 1;
            f17 f17Var2 = new f17(i62, str, ((Integer) P0.first).intValue(), false, i52, i3);
            f17Var2.m(P0);
            f17Var2.L = true;
            I0(f17Var2, false, true);
            return;
        }
        if (i == 2) {
            if (z31.a) {
                lk4.b("pic path " + str);
            }
            if (intent != null && str != null && wr1.t(str)) {
                intent = null;
            }
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    if (z31.a) {
                        lk4.b("video record uri " + data.toString());
                    }
                    str2 = an.V0(data);
                    if (z31.a) {
                        lk4.b("resolved path = " + str2);
                    }
                    if (str2 != null) {
                    }
                }
                str2 = str;
                if (!(eVar instanceof qx1) || !((qx1) eVar).B()) {
                    an.e(str);
                }
                str3 = null;
            } else {
                str2 = null;
                str3 = str;
            }
            String str4 = (str2 == null && str3 != null && wr1.t(str3)) ? str3 : str2;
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
                lk4.g(e2, true);
            }
            try {
                mediaMetadataRetriever.setDataSource(str4);
                r13 = mediaMetadataRetriever.extractMetadata(9) != null ? (int) Math.ceil(Long.parseLong(r0) / 1000.0f) : 0L;
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                e = e3;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                lk4.g(e, true);
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                Bitmap q = xoa.q(1, str4);
                File file = new File(gk4.B(4), "-2147483648_" + pwa.p() + ".jpg");
                q.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file));
                pwa.z();
                int i7 = X1;
                X1 = i7 - 1;
                f17 f17Var3 = new f17(i7, str4, 0, true, q.getWidth(), q.getHeight());
                f17Var3.E = (int) r13;
                f17Var3.c = file.getAbsolutePath();
                I0(f17Var3, false, true);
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
                    lk4.g(e4, true);
                    throw th;
                }
            }
            Bitmap q2 = xoa.q(1, str4);
            File file2 = new File(gk4.B(4), "-2147483648_" + pwa.p() + ".jpg");
            q2.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file2));
            pwa.z();
            int i72 = X1;
            X1 = i72 - 1;
            f17 f17Var32 = new f17(i72, str4, 0, true, q2.getWidth(), q2.getHeight());
            f17Var32.E = (int) r13;
            f17Var32.c = file2.getAbsolutePath();
            I0(f17Var32, false, true);
        }
    }

    public final void G0(boolean z) {
        a92 a92Var;
        a92 a92Var2 = this.h0;
        if (a92Var2 == null || this.g0 != null) {
            return;
        }
        s42 s42Var = this.d;
        if (s42Var.Q) {
            return;
        }
        a92Var2.initTexture();
        boolean P0 = P0();
        int i = 0;
        TextView textView = this.F0;
        if (P0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        boolean isEmpty = U1.isEmpty();
        TextView textView2 = this.E0;
        p82 p82Var = this.N;
        if (isEmpty) {
            textView2.setVisibility(4);
            p82Var.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            p82Var.setVisibility(0);
        }
        if (s42Var.j0().w && isFocusable()) {
            s42Var.j0().l();
        }
        l9f l9fVar = this.A0;
        l9fVar.setVisibility(0);
        l9fVar.setAlpha(0.0f);
        me meVar = this.y0;
        meVar.setVisibility(0);
        meVar.setTag(null);
        int[] iArr = this.u0;
        iArr[0] = 0;
        int i2 = this.Z0;
        iArr[1] = i2;
        byte b = 2;
        iArr[2] = (i2 << 1) + this.b1.b;
        this.L1 = 0.0f;
        this.K1 = true;
        a92 a92Var3 = this.h0;
        if (a92Var3 != null) {
            a92Var3.setFpsLimit(-1);
        }
        s42Var.j(this);
        an.n3(s42Var, false);
        setAlertKeepScreenOn(true);
        p82 p82Var2 = this.T;
        ImageView[] imageViewArr = this.k0;
        if (z) {
            setCameraOpenProgress(0.0f);
            this.s0 = true;
            if (p82Var2 != null) {
                p82Var2.invalidate();
            }
            this.D1.d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(meVar, (Property<me, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(p82Var, (Property<p82, Float>) property, 1.0f));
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
            animatorSet.setInterpolator(c93.f);
            animatorSet.addListener(new o82(this, b));
            animatorSet.start();
        } else {
            setCameraOpenProgress(1.0f);
            meVar.setAlpha(1.0f);
            textView2.setAlpha(1.0f);
            p82Var.setAlpha(1.0f);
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
            s42Var.g3.l0();
            a92 a92Var4 = this.h0;
            if (a92Var4 != null) {
                a92Var4.setSystemUiVisibility(1028);
            }
        }
        this.q0 = true;
        b92 b92Var = this.i0;
        if (b92Var != null) {
            b92Var.e = -1;
        }
        a92 a92Var5 = this.h0;
        if (a92Var5 != null) {
            a92Var5.setImportantForAccessibility(2);
        }
        p82Var2.setImportantForAccessibility(4);
        p82Var2.invalidate();
        if (gl6.e(360928) || (a92Var = this.h0) == null || !a92Var.isInited()) {
            return;
        }
        this.h0.showTexture(true, z);
    }

    @Override // g42
    public final void H(boolean z) {
        m0();
        a92 a92Var = this.h0;
        if (a92Var != null) {
            a92Var.invalidateOutline();
            this.h0.invalidate();
        }
    }

    public final void H0() {
        if (pwa.t0) {
            G0(true);
            return;
        }
        s42 s42Var = this.d;
        m42 m42Var = s42Var.g3;
        if (m42Var != null) {
            m42Var.I0(0, false, true, 0, 0, 0L, s42Var.w0(), false, 0L);
        }
    }

    @Override // g42
    public final void I(int i) {
        TLRPC.Chat h0;
        boolean z;
        boolean z2;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        s42 s42Var = this.d;
        if (i == 8) {
            s42Var.T0(!s42Var.k1, true);
            this.B1.a(!s42Var.k1, true);
            o3b o3bVar = s42Var.k2;
            if (o3bVar != null) {
                o3bVar.x(true);
            }
            t7 t7Var = s42Var.t2;
            if (t7Var != null) {
                t7Var.p();
                return;
            }
            return;
        }
        if ((i == 0 || i == 1) && s42Var.Z2 > 0 && W1.size() > 1 && (h0 = s42Var.h0()) != null && !xg2.N(h0) && h0.slowmode_enabled) {
            dl.L(getContext(), oo6.M0(2131744837, null), oo6.M0(2131744829, null), null, null, this.c).o();
            return;
        }
        bqd bqdVar = this.c;
        HashMap hashMap = V1;
        final byte b = 0;
        if (i == 0) {
            hh7 hh7Var = s42Var.O2;
            org.telegram.ui.ActionBar.e eVar = s42Var.n1;
            if (hh7Var == null && (eVar instanceof qx1) && ((qx1) eVar).f8()) {
                dl.I(getContext(), ((qx1) eVar).a(), new d82(this, b), bqdVar);
                return;
            } else {
                dl.X(s42Var.Q2, s42Var.k0(), s42Var.f0() + hashMap.size(), new ege(this) { // from class: e82
                    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                    {
                        this.b = this;
                    }

                    @Override // ege
                    public final void a(Object obj) {
                        byte b2 = b;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                        Long l = (Long) obj;
                        switch (b2) {
                            case 0:
                                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                                s42 s42Var2 = chatAttachAlertPhotoLayout.d;
                                s42Var2.B();
                                s42Var2.g3.I0(7, false, true, 0, 0, 0L, s42Var2.w0(), false, l.longValue());
                                break;
                            default:
                                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                                s42 s42Var3 = chatAttachAlertPhotoLayout.d;
                                s42Var3.B();
                                s42Var3.g3.I0(4, true, true, 0, 0, 0L, s42Var3.w0(), false, l.longValue());
                                break;
                        }
                    }
                });
                return;
            }
        }
        if (i == 1) {
            hh7 hh7Var2 = s42Var.O2;
            org.telegram.ui.ActionBar.e eVar2 = s42Var.n1;
            if (hh7Var2 == null && (eVar2 instanceof qx1) && ((qx1) eVar2).f8()) {
                dl.I(getContext(), ((qx1) eVar2).a(), new d82(this, c4 == true ? 1 : 0), bqdVar);
                return;
            }
            int i2 = s42Var.Q2;
            long k0 = s42Var.k0();
            int f0 = s42Var.f0() + hashMap.size();
            final char c5 = c3 == true ? 1 : 0;
            dl.X(i2, k0, f0, new ege(this) { // from class: e82
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // ege
                public final void a(Object obj) {
                    byte b2 = c5;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    Long l = (Long) obj;
                    switch (b2) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.T1;
                            s42 s42Var2 = chatAttachAlertPhotoLayout.d;
                            s42Var2.B();
                            s42Var2.g3.I0(7, false, true, 0, 0, 0L, s42Var2.w0(), false, l.longValue());
                            break;
                        default:
                            boolean z4 = ChatAttachAlertPhotoLayout.T1;
                            s42 s42Var3 = chatAttachAlertPhotoLayout.d;
                            s42Var3.B();
                            s42Var3.g3.I0(4, true, true, 0, 0, 0L, s42Var3.w0(), false, l.longValue());
                            break;
                    }
                }
            });
            return;
        }
        f92 f92Var = this.V;
        p82 p82Var = this.T;
        if (i == 3) {
            n92 n92Var = s42Var.z1;
            if (n92Var != null) {
                n92Var.h0();
            }
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((f17) ((Map.Entry) it.next()).getValue()).M) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            final boolean z3 = !z2;
            an.i3(new Runnable(this) { // from class: f82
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
                            boolean z5 = ChatAttachAlertPhotoLayout.T1;
                            s42 s42Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.w1;
                            c8Var.setText(oo6.M0(z4 ? 2131751353 : 2131751077, null));
                            if (!z4) {
                                c8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                s42Var2.t2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    s42Var2.t2.S(6);
                                    break;
                                }
                            } else {
                                c8Var.setIcon(R.drawable.msg_spoiler_off);
                                s42Var2.t2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    s42Var2.t2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.y1;
                            c8Var2.setText(oo6.M0(z4 ? 2131745176 : 2131745177, null));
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
                if (entry.getValue() instanceof f17) {
                    f17 f17Var = (f17) entry.getValue();
                    f17Var.M = z3;
                    f17Var.R = false;
                    arrayList.add(Integer.valueOf(f17Var.C));
                }
            }
            p82Var.P(new g82(b, arrayList, z3));
            if (s42Var.K1 != this) {
                f92Var.f();
            }
            n92 n92Var2 = s42Var.z1;
            if (n92Var2 != null) {
                n92Var2.P.invalidate();
                return;
            }
            return;
        }
        if (i == 2) {
            n92 n92Var3 = s42Var.z1;
            if (n92Var3 != null) {
                n92Var3.h0();
            }
            Iterator it2 = hashMap.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((f17) ((Map.Entry) it2.next()).getValue()).c()) {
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
            an.i3(new Runnable(this) { // from class: f82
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
                            boolean z5 = ChatAttachAlertPhotoLayout.T1;
                            s42 s42Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.w1;
                            c8Var.setText(oo6.M0(z42 ? 2131751353 : 2131751077, null));
                            if (!z42) {
                                c8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                s42Var2.t2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    s42Var2.t2.S(6);
                                    break;
                                }
                            } else {
                                c8Var.setIcon(R.drawable.msg_spoiler_off);
                                s42Var2.t2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    s42Var2.t2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.y1;
                            c8Var2.setText(oo6.M0(z42 ? 2131745176 : 2131745177, null));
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
                if (entry2.getValue() instanceof f17) {
                    f17 f17Var2 = (f17) entry2.getValue();
                    f17Var2.z = Boolean.valueOf(z4);
                    f17Var2.R = false;
                    arrayList2.add(Integer.valueOf(f17Var2.C));
                }
            }
            p82Var.P(new g82(c == true ? 1 : 0, arrayList2, z4));
            if (s42Var.K1 != this) {
                f92Var.f();
            }
            n92 n92Var4 = s42Var.z1;
            if (n92Var4 != null) {
                n92Var4.P.invalidate();
                return;
            }
            return;
        }
        if (i != 4) {
            if (i == 7) {
                s42Var.s1(s42Var.K1 != s42Var.z1);
                return;
            }
            if (i == 9) {
                xhb.s1(getContext(), getStarsPrice(), true, new d(this, (byte) 28), this.c);
                return;
            }
            if (i >= 10) {
                vh5 vh5Var = this.d1;
                if (vh5Var != null) {
                    vh5Var.c();
                }
                k25 k25Var = (k25) this.q1.get(i - 10);
                this.o1 = k25Var;
                k25 k25Var2 = this.p1;
                TextView textView = this.R;
                if (k25Var == k25Var2) {
                    textView.setText(oo6.M0(2131752162, null));
                } else {
                    textView.setText(k25Var.c);
                }
                s42Var.D(true);
                f92Var.f();
                this.P.f();
                this.U.g1(0, -(p82Var.getPaddingTop() - getTopScrollOffset()));
                return;
            }
            return;
        }
        try {
            if (P0()) {
                Intent intent = new Intent();
                intent.setType("video/*");
                intent.setAction("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
                Intent intent2 = new Intent("android.intent.action.PICK");
                intent2.setType("image/*");
                Intent createChooser = Intent.createChooser(intent2, null);
                createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
                byte b2 = s42Var.c2;
                org.telegram.ui.ActionBar.e eVar3 = s42Var.n1;
                if (b2 != 0) {
                    eVar3.startActivityForResult(createChooser, 14);
                } else {
                    eVar3.startActivityForResult(createChooser, 1);
                }
            } else {
                Intent intent3 = new Intent("android.intent.action.PICK");
                intent3.setType("image/*");
                byte b3 = s42Var.c2;
                org.telegram.ui.ActionBar.e eVar4 = s42Var.n1;
                if (b3 != 0) {
                    eVar4.startActivityForResult(intent3, 14);
                } else {
                    eVar4.startActivityForResult(intent3, 1);
                }
            }
            s42Var.V(true);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void I0(f17 f17Var, boolean z, boolean z2) {
        int i;
        qx1 qx1Var;
        qx1 qx1Var2;
        int i2;
        List<Object> list;
        ArrayList arrayList = U1;
        s42 s42Var = this.d;
        if (f17Var != null) {
            int i3 = f17Var.C;
            arrayList.add(f17Var);
            V1.put(Integer.valueOf(i3), f17Var);
            W1.add(Integer.valueOf(i3));
            s42Var.m1(0);
            this.V.f();
            this.P.f();
            if (!z2 && arrayList.size() > 1) {
                a1(false);
                if (this.h0 != null) {
                    this.A0.b(false, 0.0f);
                    this.Q0 = 0.0f;
                    this.h0.setZoom(0.0f);
                    CameraController.getInstance().startPreview(this.h0.getCameraSessionObject());
                    return;
                }
                return;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.I0 = true;
        org.telegram.ui.ActionBar.e eVar = s42Var.n1;
        org.telegram.ui.ActionBar.e eVar2 = s42Var.n1;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        if (eVar != null) {
            PhotoViewer.s0().U1(eVar.getParentActivity(), null, this.c);
            PhotoViewer.s0().V1(s42Var);
            PhotoViewer s0 = PhotoViewer.s0();
            int i4 = s42Var.Z2;
            boolean z3 = s42Var.a3;
            s0.h = i4;
            s0.n = z3;
            if (s42Var.J0 && s42Var.K0) {
                qx1Var = (qx1) eVar2;
                i = 11;
            } else {
                if (s42Var.c2 != 0) {
                    i = 1;
                } else if (eVar2 instanceof qx1) {
                    qx1Var = (qx1) eVar2;
                    i = 2;
                } else {
                    i = 5;
                }
                qx1Var = null;
            }
            boolean z4 = s42Var.L0;
            if (z4) {
                i = 13;
                qx1Var2 = null;
            } else {
                qx1Var2 = qx1Var;
            }
            int i5 = i;
            if (s42Var.c2 != 0 || z4) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(f17Var);
                i2 = 0;
                list = arrayList2;
            } else {
                List<Object> allPhotosArray = getAllPhotosArray();
                i2 = arrayList.size() - 1;
                list = allPhotosArray;
            }
            List<Object> list2 = list;
            a06 a06Var = s42Var.U0;
            if (a06Var != null && f17Var != null) {
                a06Var.e = f17Var.b;
            }
            PhotoViewer.s0().p1(list2, i2, i5, false, new q82(this, z), qx1Var2);
            PhotoViewer.s0().H1(s42Var.U0);
            if (s42Var.K0) {
                PhotoViewer.s0().V(null, null, false, s42Var.N0);
                PhotoViewer.s0().v1();
            }
        }
    }

    @Override // g42
    public final void J() {
        s42 s42Var = this.d;
        l0(s42Var != null && (s42Var.n1 instanceof qx1));
    }

    public final void J0() {
        try {
            if (this.h0 != null) {
                CameraController.getInstance().stopPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // g42
    public final void K() {
        vh5 vh5Var = this.d1;
        if (vh5Var != null) {
            vh5Var.c();
        }
        ShutterButton shutterButton = this.z0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.l1;
        a92 a92Var = this.h0;
        g2b g2bVar = g2b.a;
        g2b g2bVar2 = g2b.b;
        if (z) {
            if (a92Var != null && shutterButton.getState() == g2bVar2) {
                shutterButton.a(g2bVar);
            }
            this.l1 = false;
            return;
        }
        if (a92Var != null && shutterButton.getState() == g2bVar2) {
            K0();
            CameraController.getInstance().stopVideoRecording(this.h0.getCameraSession(), false);
            shutterButton.a(g2bVar);
        }
        if (this.q0) {
            r0(false);
        }
        A0(true);
    }

    public final void K0() {
        if (this.d.Z0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.k0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(c93.f).start();
        }
        ViewPropertyAnimator duration = this.G0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        c93 c93Var = c93.f;
        duration.setInterpolator(c93Var).start();
        this.F0.animate().alpha(1.0f).setDuration(150L).setInterpolator(c93Var).start();
        an.W3(this.j0, false);
        an.r(this.w0);
        this.w0 = null;
        an.P3(an.X(getContext()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e9, code lost:
    
        if (r2.getPaddingRight() == r0) goto L42;
     */
    @Override // g42
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L(int i, int i2) {
        this.m1 = true;
        if (C0() && (i != this.g1 || i2 != this.h1)) {
            this.d1.c();
        }
        this.g1 = i;
        this.h1 = i2;
        int i3 = this.a1;
        boolean C0 = C0();
        byte b = 3;
        s42 s42Var = this.d;
        if (!C0) {
            this.a1 = Math.max(2, Math.min(6, ((s42Var.m() || s42Var.o()) ? 4 : 3) + wp7.g1().getInt("attachGridColumnsChange", 0)));
        }
        this.S1 = an.M(48.0f) + s42Var.W.e;
        p82 p82Var = this.T;
        ((FrameLayout.LayoutParams) p82Var.getLayoutParams()).topMargin = -this.S1;
        int M = an.M(2.0f);
        int i4 = this.a1;
        int t0 = t0(i4);
        o42 o42Var = this.b1;
        o42Var.b(i, M, i4, t0);
        this.Z0 = o42Var.c;
        if (i3 != this.a1) {
            an.h3(new c82(this, b));
        }
        this.U.x1(this.a1);
        int N0 = s42Var.N0();
        int y0 = y0(this.a1, this.Z0, i2);
        if (this.b0 != y0 && !C0()) {
            this.b0 = y0;
            this.V.f();
        }
        int M2 = (((s42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) + N0) - an.M(52.0f)) + this.S1;
        if (M2 < 0) {
            M2 = 0;
        }
        int i5 = o42Var.d;
        int i6 = o42Var.e;
        if (p82Var.getPaddingTop() == M2) {
            if (p82Var.getPaddingBottom() == an.M(48.0f) + this.f) {
                if (p82Var.getPaddingLeft() == i5) {
                }
            }
        }
        p82Var.setPadding(i5, M2, i6, an.M(48.0f) + this.f);
        this.R.setTextSize(17.0f);
        this.m1 = false;
    }

    public final void L0() {
        try {
            l0(false);
            if (this.h0 != null) {
                CameraController.getInstance().startPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // g42
    public final void M() {
        s42 s42Var = this.d;
        if (!s42Var.isShowing() || s42Var.Q || PhotoViewer.s0().W0()) {
            return;
        }
        l0(false);
    }

    public final void M0() {
        if (this.r0) {
            try {
                Bitmap bitmap = this.h0.getTextureView().getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), this.h0.getMatrix(), true);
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

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
    
        if (((qx1) r2).B() == false) goto L45;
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
    @Override // g42
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(int i) {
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
        s42 s42Var = this.d;
        if (i > 1) {
            hh7 hh7Var = s42Var.O2;
            t7 t7Var = s42Var.t2;
            if (hh7Var == null) {
                if (getStarsPrice() <= 0) {
                    t7Var.S(0);
                    z = true;
                } else {
                    t7Var.u(0);
                    z = false;
                }
                if (!this.O0 || getStarsPrice() > 0) {
                    t7Var.u(1);
                    z2 = false;
                    if (i != 0) {
                        s42Var.t2.u(4);
                    }
                    c8 c8Var = this.x1;
                    if (i <= 1) {
                        s42Var.t2.S(5);
                        s42Var.t2.S(7);
                        c8Var.setText(oo6.M0(2131745191, null));
                    } else {
                        s42Var.t2.u(5);
                        s42Var.t2.u(7);
                        if (i != 0) {
                            c8Var.setText(oo6.M0(2131745192, null));
                        }
                    }
                    if (i > 0 && getStarsPrice() <= 0) {
                        if (s42Var != null) {
                            org.telegram.ui.ActionBar.e eVar2 = s42Var.n1;
                            if (eVar2 instanceof qx1) {
                            }
                        }
                        z3 = true;
                        if (i > 0 || s42Var == null) {
                            j = 0;
                        } else {
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s42Var.s1;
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
                                                CharSequence charSequence = ((f17) selectedPhotos.get(selectedPhotosOrder.get(i6))).a;
                                                String charSequence2 = charSequence == null ? "" : charSequence.toString();
                                                if (s42Var.j0() != null && TextUtils.isEmpty(charSequence2) && i5 == 0) {
                                                    charSequence2 = s42Var.j0().getText().toString();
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
                                    if (z6 && (s42Var.n1 instanceof qx1)) {
                                        z4 = true;
                                        if (i > 0 && s42Var != null) {
                                            eVar = s42Var.n1;
                                            if ((eVar instanceof qx1) && xg2.V(((qx1) eVar).e) && (chatFull = ((qx1) eVar).y8) != null && chatFull.paid_media_allowed) {
                                                z5 = true;
                                                if (z3) {
                                                    String M0 = oo6.M0(2131751077, null);
                                                    c8 c8Var2 = this.w1;
                                                    c8Var2.setText(M0);
                                                    c8Var2.setAnimatedIcon(R.raw.photo_spoiler);
                                                    s42Var.t2.u(3);
                                                } else if (s42Var != null) {
                                                    s42Var.t2.S(3);
                                                }
                                                if (s42Var != null) {
                                                    t7 t7Var2 = s42Var.t2;
                                                    if (getSelectedPhotosCount() == i) {
                                                        int selectedPhotosHighQualityCount = getSelectedPhotosHighQualityCount();
                                                        c8 c8Var3 = this.y1;
                                                        if (selectedPhotosHighQualityCount > 0) {
                                                            c8Var3.setText(oo6.M0(2131745176, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_sd);
                                                        } else {
                                                            c8Var3.setText(oo6.M0(2131745177, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_hd);
                                                        }
                                                        t7Var2.S(2);
                                                    } else {
                                                        t7Var2.u(2);
                                                    }
                                                }
                                                ii7 ii7Var = this.B1;
                                                if (z4) {
                                                    ii7Var.setVisibility(8);
                                                } else {
                                                    ii7Var.setVisibility(0);
                                                }
                                                if ((!z3 || z4) && (z2 || z)) {
                                                    s42Var.t2.S(6);
                                                } else {
                                                    s42Var.t2.u(6);
                                                }
                                                if (z5) {
                                                    s42Var.t2.u(9);
                                                    return;
                                                }
                                                c8 c8Var4 = this.z1;
                                                if (c8Var4 != null) {
                                                    long starsPrice = getStarsPrice();
                                                    if (starsPrice > j) {
                                                        c8Var4.setText(oo6.M0(2131747293, null));
                                                        c8Var4.setSubtext(oo6.G((int) starsPrice, "Stars", new Object[0]));
                                                    } else {
                                                        c8Var4.setText(oo6.M0(2131747295, null));
                                                        c8Var4.setSubtext(null);
                                                    }
                                                }
                                                this.T.P(new a82(b));
                                                s42Var.t2.S(9);
                                                return;
                                            }
                                        }
                                        z5 = false;
                                        if (z3) {
                                        }
                                        if (s42Var != null) {
                                        }
                                        ii7 ii7Var2 = this.B1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        s42Var.t2.S(6);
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
                                    eVar = s42Var.n1;
                                    if (eVar instanceof qx1) {
                                        z5 = true;
                                        if (z3) {
                                        }
                                        if (s42Var != null) {
                                        }
                                        ii7 ii7Var22 = this.B1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        s42Var.t2.S(6);
                                        if (z5) {
                                        }
                                    }
                                }
                                z5 = false;
                                if (z3) {
                                }
                                if (s42Var != null) {
                                }
                                ii7 ii7Var222 = this.B1;
                                if (z4) {
                                }
                                if (z3) {
                                }
                                s42Var.t2.S(6);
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
                        if (s42Var != null) {
                        }
                        ii7 ii7Var2222 = this.B1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        s42Var.t2.S(6);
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
                    if (s42Var != null) {
                    }
                    ii7 ii7Var22222 = this.B1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    s42Var.t2.S(6);
                    if (z5) {
                    }
                } else {
                    t7Var.S(1);
                    z2 = true;
                    if (i != 0) {
                    }
                    c8 c8Var5 = this.x1;
                    if (i <= 1) {
                    }
                    if (i > 0) {
                        if (s42Var != null) {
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
                        if (s42Var != null) {
                        }
                        ii7 ii7Var222222 = this.B1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        s42Var.t2.S(6);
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
                    if (s42Var != null) {
                    }
                    ii7 ii7Var2222222 = this.B1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    s42Var.t2.S(6);
                    if (z5) {
                    }
                }
            }
        }
        t7 t7Var3 = s42Var.t2;
        t7 t7Var4 = s42Var.t2;
        t7Var3.u(0);
        if (i == 0) {
            t7Var4.S(4);
            t7Var4.u(1);
        } else if (this.O0 && getStarsPrice() <= 0 && s42Var.O2 == null) {
            t7Var4.S(1);
            z = false;
            z2 = true;
            if (i != 0) {
            }
            c8 c8Var52 = this.x1;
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
            if (s42Var != null) {
            }
            ii7 ii7Var22222222 = this.B1;
            if (z4) {
            }
            if (z3) {
            }
            s42Var.t2.S(6);
            if (z5) {
            }
        } else {
            t7Var4.u(1);
        }
        z = false;
        z2 = false;
        if (i != 0) {
        }
        c8 c8Var522 = this.x1;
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
        if (s42Var != null) {
        }
        ii7 ii7Var222222222 = this.B1;
        if (z4) {
        }
        if (z3) {
        }
        s42Var.t2.S(6);
        if (z5) {
        }
    }

    @Override // g42
    public final boolean O(int i) {
        if (!this.q0) {
            return false;
        }
        if (i != 24 && i != 25 && i != 79 && i != 85) {
            return false;
        }
        ((n82) this.z0.getDelegate()).a();
        return true;
    }

    public final void O0(int i, final boolean z) {
        PhotoViewer s0 = PhotoViewer.s0();
        if (i == -1) {
            i = s0.R4;
        }
        AbstractList abstractList = s0.j7;
        if (abstractList == null || abstractList.isEmpty() || i >= abstractList.size() || !(abstractList.get(i) instanceof f17) || !((f17) abstractList.get(i)).M) {
            return;
        }
        final f17 f17Var = (f17) abstractList.get(i);
        this.T.P(new fy2() { // from class: j82
            @Override // fy2
            public final void accept(Object obj) {
                View view = (View) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof un8) {
                    un8 un8Var = (un8) view;
                    if (un8Var.getPhotoEntry() == f17Var) {
                        un8Var.g(z, Float.valueOf(250.0f));
                        un8Var.j(ChatAttachAlertPhotoLayout.this.getStarsPrice(), ChatAttachAlertPhotoLayout.V1.size() > 1);
                    }
                }
            }
        });
    }

    public final boolean P0() {
        if (this.N0) {
            return true;
        }
        s42 s42Var = this.d;
        if (s42Var.J0) {
            return false;
        }
        return (s42Var.n1 instanceof qx1) || s42Var.f2 || s42Var.c2 == 2;
    }

    public final void Q0(ie0 ie0Var, TLRPC.VideoSize videoSize, long j) {
        s42 s42Var = this.d;
        ge0 ge0Var = new ge0(s42Var.Y0, s42Var.U0);
        a06 a06Var = s42Var.U0;
        ge0Var.T = a06Var == null || a06Var.c != 2;
        s42Var.n1.presentFragment(ge0Var);
        if (ie0Var != null) {
            ge0Var.z0(ie0Var);
        }
        if (videoSize != null) {
            ge0Var.A0(videoSize);
        }
        if (j != 0) {
            ge0Var.y0(j);
        }
        ge0Var.L = new z21((Object) this, (Object) ge0Var, (byte) 25);
    }

    public final void R0() {
        s42 s42Var = this.d;
        if (!s42Var.j3 && this.K0 && CameraView.isCameraAllowed()) {
            if (this.h0 == null) {
                boolean z = !gl6.e(360928);
                Context context = getContext();
                Boolean bool = this.D0;
                a92 a92Var = new a92(this, context, bool != null ? bool.booleanValue() : s42Var.b3, z);
                this.h0 = a92Var;
                org.telegram.ui.ActionBar.e eVar = s42Var.n1;
                a92Var.setRecordFile(an.t0((eVar instanceof qx1) && ((qx1) eVar).B()));
                this.h0.setFocusable(true);
                this.h0.setFpsLimit(30);
                this.h0.setOutlineProvider(new yn0(this, (byte) 4));
                this.h0.setClipToOutline(true);
                this.h0.setContentDescription(oo6.M0(2131754847, null));
                j00 j00Var = s42Var.b;
                a92 a92Var2 = this.h0;
                int indexOfChild = j00Var.indexOfChild(s42Var.d) + 1;
                int i = this.Z0;
                j00Var.addView(a92Var2, indexOfChild, new FrameLayout.LayoutParams(i, i));
                this.h0.setDelegate(new t82(this));
                this.h0.setAlpha(this.K0 ? 1.0f : 0.2f);
                this.h0.setEnabled(this.K0);
                if (this.f0) {
                    this.h0.setVisibility(8);
                }
                if (!this.q0) {
                    m0();
                }
                p82 p82Var = this.T;
                if (p82Var != null) {
                    p82Var.invalidate();
                }
                invalidate();
            }
            l9f l9fVar = this.A0;
            if (l9fVar != null) {
                l9fVar.b(false, 0.0f);
                this.Q0 = 0.0f;
            }
            if (this.q0) {
                return;
            }
            this.h0.setTranslationX(this.m0[0]);
        }
    }

    public final void S0(boolean z) {
        l9f l9fVar = this.A0;
        byte b = 1;
        if (l9fVar.getTag() != null && z) {
            Runnable runnable = this.C0;
            if (runnable != null) {
                an.r(runnable);
            }
            c82 c82Var = new c82(this, b);
            this.C0 = c82Var;
            an.i3(c82Var, 2000L);
            return;
        }
        if (l9fVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.B0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            l9fVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.B0 = animatorSet2;
            animatorSet2.setDuration(180L);
            this.B0.playTogether(ObjectAnimator.ofFloat(l9fVar, (Property<l9f, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.B0.addListener(new o82(this, b));
            this.B0.start();
            if (z) {
                c82 c82Var2 = new c82(this, (byte) 2);
                this.C0 = c82Var2;
                an.i3(c82Var2, 2000L);
            }
        }
    }

    @Override // g42
    public final void T(g42 g42Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.R1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.Q.setVisibility(0);
        boolean z = g42Var instanceof n92;
        TextView textView = this.R;
        if (z) {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(c93.j);
            this.R1 = interpolator;
            interpolator.start();
        } else {
            q0();
            textView.setAlpha(1.0f);
        }
        s42 s42Var = this.d;
        s42Var.j2.setTitle("");
        s42Var.D(true);
        if (!z) {
            this.U.g1(0, 0);
        }
        m0();
        L0();
    }

    public final void T0() {
        zm9 zm9Var;
        p82 p82Var = this.T;
        if (p82Var.getScrollState() != 0 || p82Var.isLayoutRequested()) {
            return;
        }
        s42 s42Var = this.d;
        int q0 = s42Var.q0();
        int i = s42Var.s;
        if (((s42Var.i3.b[0] - i) - q0) + i >= s42Var.N0() || (zm9Var = (zm9) p82Var.N(0)) == null) {
            return;
        }
        View view = zm9Var.a;
        if (view.getTop() > getTopScrollOffset()) {
            p82Var.C0(0, view.getTop() - getTopScrollOffset(), null);
        }
    }

    @Override // g42
    public final void U() {
        this.f0 = false;
        a92 a92Var = this.h0;
        if (a92Var != null) {
            a92Var.setVisibility(0);
        }
        if (this.J0) {
            this.J0 = false;
            l0(true);
        }
    }

    public final void U0() {
        List list;
        u82 u82Var = this.Q;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = u82Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.K0) {
            if (this.r1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean P0 = P0();
                n35 n35Var = this.r1;
                list = P0 ? n35Var.h : n35Var.i;
            }
            ArrayList arrayList = new ArrayList(list);
            this.q1 = arrayList;
            Collections.sort(arrayList, new b21(list, (byte) 2));
        } else {
            this.q1 = new ArrayList();
        }
        boolean isEmpty = this.q1.isEmpty();
        TextView textView = this.R;
        if (isEmpty) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.S, (Drawable) null);
            int size = this.q1.size();
            for (int i = 0; i < size; i++) {
                k25 k25Var = (k25) this.q1.get(i);
                xd xdVar = new xd(getContext(), Y1.a(k25Var.d), k25Var.c, k25Var.e.length, this.c);
                u82Var.getPopupLayout().addView(xdVar);
                xdVar.setOnClickListener(new v0(this, i + 10, (byte) 4));
            }
        }
        this.d.D(true);
    }

    @Override // g42
    public final void V() {
        this.T.E0(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(View view, float f) {
        if (view instanceof sh5) {
            if (!C0()) {
                ((sh5) view).a(1.0f, f);
            } else if (view.getWidth() > 0) {
                ((sh5) view).a(this.d1.c.B / view.getWidth(), f);
            }
        }
    }

    public final void W0() {
        float s0 = s0();
        p82 p82Var = this.T;
        int childCount = p82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            V0(p82Var.getChildAt(i), s0);
        }
    }

    public final void X0() {
        p82 p82Var = this.T;
        if (p82Var != null) {
            for (int i = 0; i < p82Var.getChildCount(); i++) {
                View childAt = p82Var.getChildAt(i);
                if (childAt instanceof un8) {
                    ((un8) childAt).a.invalidate();
                }
            }
        }
    }

    public final void Y0() {
        ArrayList arrayList;
        if (this.d.n1 instanceof qx1) {
            p82 p82Var = this.T;
            int childCount = p82Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = W1;
                if (i >= childCount) {
                    break;
                }
                View childAt = p82Var.getChildAt(i);
                if (childAt instanceof un8) {
                    un8 un8Var = (un8) childAt;
                    f17 x0 = x0(((Integer) un8Var.getTag()).intValue());
                    if (x0 != null) {
                        un8Var.setNum(arrayList.indexOf(Integer.valueOf(x0.C)));
                    }
                }
                i++;
            }
            p82 p82Var2 = this.N;
            int childCount2 = p82Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = p82Var2.getChildAt(i2);
                if (childAt2 instanceof un8) {
                    un8 un8Var2 = (un8) childAt2;
                    f17 x02 = x0(((Integer) un8Var2.getTag()).intValue());
                    if (x02 != null) {
                        un8Var2.setNum(arrayList.indexOf(Integer.valueOf(x02.C)));
                    }
                }
            }
        }
    }

    public final void Z0() {
        ArrayList arrayList;
        f92 f92Var;
        HashMap hashMap;
        s42 s42Var = this.d;
        org.telegram.ui.ActionBar.e eVar = s42Var.n1;
        org.telegram.ui.ActionBar.e eVar2 = s42Var.n1;
        if (eVar instanceof qx1) {
            p82 p82Var = this.T;
            int childCount = p82Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = W1;
                f92Var = this.V;
                hashMap = V1;
                if (i >= childCount) {
                    break;
                }
                View childAt = p82Var.getChildAt(i);
                if (childAt instanceof un8) {
                    un8 un8Var = (un8) childAt;
                    int U = RecyclerView.U(childAt);
                    if (f92Var.f && U > this.a1) {
                        U--;
                    }
                    if (f92Var.d && this.o1 == this.p1) {
                        U--;
                    }
                    f17 x0 = x0(U);
                    un8Var.setHasSpoiler(x0 != null && x0.M);
                    un8Var.setHighQuality(x0 != null && x0.c());
                    if ((eVar2 instanceof qx1) && s42Var.a3) {
                        un8Var.e(x0 != null ? arrayList.indexOf(Integer.valueOf(x0.C)) : -1, x0 != null && hashMap.containsKey(Integer.valueOf(x0.C)), true);
                    } else {
                        un8Var.e(-1, x0 != null && hashMap.containsKey(Integer.valueOf(x0.C)), true);
                    }
                }
                i++;
            }
            p82 p82Var2 = this.N;
            int childCount2 = p82Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = p82Var2.getChildAt(i2);
                if (childAt2 instanceof un8) {
                    un8 un8Var2 = (un8) childAt2;
                    int U2 = RecyclerView.U(childAt2);
                    if (f92Var.f && U2 > this.a1) {
                        U2--;
                    }
                    if (f92Var.d && this.o1 == this.p1) {
                        U2--;
                    }
                    f17 x02 = x0(U2);
                    un8Var2.setHasSpoiler(x02 != null && x02.M);
                    un8Var2.setHighQuality(x02 != null && x02.c());
                    if ((eVar2 instanceof qx1) && s42Var.a3) {
                        un8Var2.e(x02 != null ? arrayList.indexOf(Integer.valueOf(x02.C)) : -1, x02 != null && hashMap.containsKey(Integer.valueOf(x02.C)), true);
                    } else {
                        un8Var2.e(-1, x02 != null && hashMap.containsKey(Integer.valueOf(x02.C)), true);
                    }
                }
            }
        }
    }

    public final void a1(boolean z) {
        TextView textView = this.E0;
        if (textView != null) {
            s42 s42Var = this.d;
            byte b = s42Var.c2;
            vz0 vz0Var = s42Var.y2;
            if (b != 0 || s42Var.f2 || s42Var.L0) {
                return;
            }
            HashMap hashMap = V1;
            Iterator it = hashMap.entrySet().iterator();
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                if (((f17) ((Map.Entry) it.next()).getValue()).b) {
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
                textView.setText(oo6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    vz0Var.setText(oo6.G(max, "PhotosSelected", new Object[0]));
                }
            } else if (z3) {
                textView.setText(oo6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    vz0Var.setText(oo6.G(max, "MediaSelected", new Object[0]));
                }
            } else {
                textView.setText(oo6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    vz0Var.setText(oo6.G(max, "VideosSelected", new Object[0]));
                }
            }
            s42Var.Q0 = max > 1;
            s42Var.D(true);
            this.e0 = max;
        }
    }

    @Override // g42
    public final void b0(hs hsVar) {
        hsVar.d(this.s0 || this.q0 || !this.V.e || this.j1 || this.k1);
        a92 a92Var = this.h0;
        hsVar.d((a92Var == null || !a92Var.isInited() || this.f0) ? false : true);
        hsVar.d(this.h0 != null);
    }

    public final int b1(View view) {
        qo9 W;
        f92 f92Var;
        int Q;
        if (!(view.getLayoutParams() instanceof co9) || (W = this.T.W(view)) == null) {
            return TLObject.FLAG_31;
        }
        int i = W.f;
        if (i == 0) {
            int b = W.b();
            return (b == -1 || (Q = (f92Var = this.V).Q(b)) < 0 || Q >= f92Var.s - f92Var.r) ? TLObject.FLAG_31 : Q;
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

    @Override // g42
    public final void c(Editable editable) {
        Object obj;
        int i = 0;
        while (true) {
            ArrayList arrayList = W1;
            if (i >= arrayList.size()) {
                return;
            }
            if (i == 0) {
                Object obj2 = arrayList.get(i);
                HashMap hashMap = V1;
                Object obj3 = hashMap.get(obj2);
                if (obj3 instanceof f17) {
                    f17 clone = ((f17) obj3).clone();
                    CharSequence[] charSequenceArr = {editable};
                    clone.n = c57.e0(aee.w0).Z(charSequenceArr, false, true);
                    clone.a = charSequenceArr[0];
                    obj = clone;
                } else {
                    boolean z = obj3 instanceof j17;
                    obj = obj3;
                    if (z) {
                        j17 clone2 = ((j17) obj3).clone();
                        CharSequence[] charSequenceArr2 = {editable};
                        clone2.n = c57.e0(aee.w0).Z(charSequenceArr2, false, true);
                        clone2.I = charSequenceArr2[0];
                        obj = clone2;
                    }
                }
                hashMap.put(obj2, obj);
            }
            i++;
        }
    }

    @Override // g42
    public final boolean d() {
        return !this.q0;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.u4) {
            l0(false);
        }
    }

    @Override // g42
    public final boolean e() {
        Iterator it = V1.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof f17) {
                if (((f17) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof j17) && ((j17) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // g42
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, rectF, this.T, true);
        h(canvas, rectF, this.W, false);
    }

    public final int f0(f17 f17Var, int i) {
        Integer valueOf = Integer.valueOf(f17Var.C);
        HashMap hashMap = V1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = W1;
        if (containsKey) {
            f17Var.N = 0L;
            f17Var.M = false;
            f17Var.O = null;
            f17Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            a1(false);
            Y0();
            if (i >= 0) {
                f17Var.e();
                this.F1.X(i);
            }
            return indexOf;
        }
        f17Var.N = getStarsPrice();
        f17Var.M = getStarsPrice() > 0;
        f17Var.R = false;
        if (z0()) {
            f17Var.O = Boolean.valueOf(!j0());
        }
        f17Var.z = Boolean.valueOf(f17Var.c());
        boolean n0 = n0(true);
        hashMap.put(valueOf, f17Var);
        arrayList.add(valueOf);
        if (n0) {
            Z0();
            return -1;
        }
        a1(true);
        return -1;
    }

    public final void g0(float f) {
        ObjectAnimator objectAnimator = this.J1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        p82 p82Var = this.T;
        wm9 fastScroll = p82Var.getFastScroll();
        if (f > 0.0f) {
            fastScroll.setIsVisible(this.V.E(p82Var));
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<wm9, Float>) View.ALPHA, fastScroll.getAlpha(), f);
        this.J1 = ofFloat;
        ofFloat.setDuration(100L);
        this.J1.start();
    }

    public List<Object> getAllPhotosArray() {
        k25 k25Var = this.o1;
        ArrayList arrayList = U1;
        return k25Var != null ? new c35(arrayList, this.o1.e, Y1) : !arrayList.isEmpty() ? arrayList : new ArrayList(0);
    }

    @Override // g42
    public int getButtonsHideOffset() {
        return this.d.N0() + super.getButtonsHideOffset();
    }

    public float getCameraOpenProgress() {
        return this.t0;
    }

    @Override // g42
    public int getCurrentItemTop() {
        if (C0()) {
            return this.Q1;
        }
        p82 p82Var = this.T;
        int childCount = p82Var.getChildCount();
        v94 v94Var = this.W;
        if (childCount <= 0) {
            int paddingTop = p82Var.getPaddingTop();
            this.Q1 = paddingTop;
            p82Var.setTopGlowOffset(paddingTop);
            v94Var.setTranslationY(0.0f);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = p82Var.getChildAt(0);
        zm9 zm9Var = (zm9) p82Var.J(childAt);
        int top = childAt.getTop() - this.S1;
        int M = an.M(7.0f);
        if (top < an.M(7.0f) || zm9Var == null || zm9Var.b() != 0) {
            top = M;
        }
        v94Var.setTranslationY(p82Var.getTranslationY() + ((((getMeasuredHeight() - top) - an.M(50.0f)) - v94Var.getMeasuredHeight()) / 2.0f) + top);
        p82Var.setTopGlowOffset(top);
        this.Q1 = top;
        return top;
    }

    @Override // g42
    public int getFirstOffset() {
        return an.M(56.0f) + getListTopPadding();
    }

    @Override // g42
    public n42 getHeaderSpec() {
        n42 headerSpec = super.getHeaderSpec();
        c82 c82Var = null;
        TextView textView = this.R;
        headerSpec.a = textView != null ? textView.getText() : null;
        ArrayList arrayList = this.q1;
        if (arrayList != null && !arrayList.isEmpty()) {
            c82Var = this.I1;
        }
        headerSpec.b = c82Var;
        this.d.b0(headerSpec, false);
        return headerSpec;
    }

    @Override // g42
    public int getListTopPadding() {
        return this.T.getPaddingTop();
    }

    @Override // g42
    public int getSelectedItemsCount() {
        return W1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return V1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof f17) {
                f17 f17Var = (f17) obj;
                if (!f17Var.b && f17Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof f17) {
                f17 f17Var = (f17) obj;
                if (f17Var.c() && !f17Var.b && f17Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public ArrayList<Object> getSelectedPhotosOrder() {
        return W1;
    }

    public long getStarsPrice() {
        Iterator it = V1.entrySet().iterator();
        if (it.hasNext()) {
            return ((f17) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    public final void h0() {
        int i;
        a92 a92Var = this.h0;
        if (a92Var != null) {
            if (!this.q0) {
                a92Var.setTranslationX(this.m0[0]);
            }
            int i2 = this.Z0;
            int i3 = (i2 << 1) + this.b1.b;
            if (C0() && (i = this.d1.c.d[2]) > i2) {
                i3 = t0(2) + (i << 1);
                i2 = i;
            }
            if (this.q0) {
                return;
            }
            this.h0.setClipTop((int) this.o0);
            this.h0.setClipBottom((int) this.p0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h0.getLayoutParams();
            if (layoutParams.height == i3 && layoutParams.width == i2) {
                return;
            }
            layoutParams.width = i2;
            layoutParams.height = i3;
            this.h0.setLayoutParams(layoutParams);
            an.h3(new u02(this, layoutParams, (byte) 21));
        }
    }

    @Override // g42
    public final void i() {
        boolean z = this.C1;
        int i = z ? fqd.Qg : fqd.d5;
        int i2 = fqd.W6;
        bqd bqdVar = this.c;
        this.W.setTextColor(fqd.u0(i2, bqdVar));
        int i3 = fqd.u5;
        p82 p82Var = this.T;
        hrd.H(p82Var, i3, bqdVar);
        p82Var.N(0);
        hrd.X(this.R, i, bqdVar);
        int u0 = fqd.u0(z ? fqd.Qg : fqd.y8, bqdVar);
        u82 u82Var = this.Q;
        u82Var.O(u0, false);
        u82Var.O(fqd.u0(z ? fqd.Qg : fqd.y8, bqdVar), true);
        u82Var.I(fqd.u0(z ? fqd.Sg : fqd.A8, bqdVar));
        fqd.B1(fqd.u0(i, bqdVar), this.S);
        int i4 = this.d.i4;
        int childCount = p82Var.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = p82Var.getChildAt(i5);
            if (childAt instanceof un8) {
                ((un8) childAt).setUnderColor(i4);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [int[], java.io.Serializable] */
    public final void i0() {
        n25 n25Var;
        int i;
        int i2;
        k25 k25Var;
        k25 k25Var2;
        if (this.s1 == null) {
            return;
        }
        if (PhotoViewer.s0().W0() && !MediaController.Q1) {
            an.i3(this.t1, 500L);
            return;
        }
        n35 n35Var = this.s1;
        pp ppVar = null;
        this.s1 = null;
        k25 k25Var3 = this.o1;
        boolean z = k25Var3 == this.p1;
        f92 f92Var = this.V;
        Object[] P = f92Var.P();
        o52 o52Var = this.U;
        int K0 = o52Var.K0();
        View m = K0 != -1 ? o52Var.m(K0) : null;
        p82 p82Var = this.T;
        if (m != null) {
            i = bo9.y(m) - p82Var.getPaddingTop();
            if (K0 < P.length) {
                Object obj = P[K0];
                if ((obj instanceof n25) && (k25Var2 = this.o1) != null) {
                    n25[] n25VarArr = k25Var2.e;
                    if (n25VarArr.length > 0 && obj != n25VarArr[0]) {
                        n25Var = (n25) obj;
                    }
                }
            }
            n25Var = null;
        } else {
            n25Var = null;
            i = 0;
            K0 = -1;
        }
        this.r1 = n35Var;
        Y1.c(n35Var, new tz1((byte) 11));
        k25 k25Var4 = n35Var == null ? null : P0() ? n35Var.e : n35Var.f;
        this.p1 = k25Var4;
        k25 k25Var5 = this.o1;
        s42 s42Var = this.d;
        if (k25Var5 == null || z || (s42Var != null && s42Var.K0)) {
            this.o1 = k25Var4;
        } else {
            k25 d = n35Var.d(k25Var5);
            this.o1 = d != null ? d : this.p1;
            if (d == null) {
                this.R.setText(oo6.M0(2131752162, null));
            }
        }
        this.v1 = false;
        this.W.c();
        boolean z2 = k25Var3 != null && (k25Var = this.o1) != null && k25Var3.a == k25Var.a && k25Var3.b == k25Var.b;
        boolean z3 = p82Var.K && s42Var.isShowing() && s42Var.K1 == this;
        if (z2 && z3) {
            n25[] n25VarArr2 = k25Var3.e;
            n25[] n25VarArr3 = this.o1.e;
            l25 l25Var = new l25();
            l25Var.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= n25VarArr2.length && i4 >= n25VarArr3.length) {
                    break;
                }
                if (i3 < n25VarArr2.length && i4 < n25VarArr3.length) {
                    n25 n25Var2 = n25VarArr2[i3];
                    n25 n25Var3 = n25VarArr3[i4];
                    if (n25Var2 != n25Var3) {
                        int a = n25.a(n25Var2, n25Var3);
                        if (a == 0) {
                            if (!n25Var2.c(n25Var3)) {
                                l25Var.a(2, i4, 1);
                            }
                        } else if (a < 0) {
                            l25Var.a(0, i4, 1);
                            i3++;
                        } else {
                            l25Var.a(1, i4, 1);
                            i4++;
                        }
                    }
                    i3++;
                    i4++;
                } else if (i3 < n25VarArr2.length) {
                    l25Var.a(0, i4, n25VarArr2.length - i3);
                    i3 = n25VarArr2.length;
                } else {
                    l25Var.a(1, i4, n25VarArr3.length - i4);
                    i4 = n25VarArr3.length;
                }
            }
            ppVar = new pp(l25Var.a, l25Var.b, l25Var.c, (int[]) l25Var.e);
        }
        Object[] P2 = f92Var.P();
        if (ppVar == null || ppVar.d + ppVar.e > 300) {
            i2 = 0;
            f92Var.f();
        } else {
            i2 = 0;
            oae.b(new r82(P, P2), false).c(f92Var);
            f92Var.m(0, f92Var.b());
        }
        if (K0 != -1 && z2 && z3 && !C0()) {
            if (n25Var != null) {
                while (true) {
                    if (i2 >= P2.length) {
                        break;
                    }
                    Object obj2 = P2[i2];
                    if ((obj2 instanceof n25) && ((n25) obj2).d(n25Var)) {
                        K0 = i2;
                        break;
                    }
                    i2++;
                }
            }
            if (K0 < P2.length) {
                o52Var.g1(K0, i);
            }
        }
        this.P.f();
        U0();
    }

    @Override // g42
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.W);
    }

    public final void l0(boolean z) {
        f92 f92Var;
        s42 s42Var = this.d;
        boolean z2 = s42Var.Z0;
        org.telegram.ui.ActionBar.e eVar = s42Var.n1;
        if (z2 || !this.M) {
            return;
        }
        boolean z3 = this.i1;
        boolean z4 = this.j1;
        org.telegram.ui.ActionBar.e R = eVar == null ? LaunchActivity.R() : eVar;
        if (R == null || R.getParentActivity() == null) {
            return;
        }
        boolean z5 = false;
        if (pwa.t0) {
            boolean z6 = R.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0;
            this.j1 = z6;
            if (z6) {
                if (z) {
                    try {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE"}, 17);
                    } catch (Exception unused) {
                    }
                }
                this.i1 = false;
            } else {
                if (z || pwa.L0) {
                    CameraController.getInstance().initCamera(null);
                }
                z5 = CameraController.getInstance().isCameraInitied();
                this.i1 = z5;
            }
        } else {
            this.i1 = false;
        }
        if ((z3 != z5 || z4 != this.j1) && (f92Var = this.V) != null) {
            f92Var.f();
        }
        if (s42Var.Z0 || !s42Var.isShowing() || !this.i1 || s42Var.f.b == 0 || this.q0) {
            return;
        }
        R0();
    }

    public final void m0() {
        qo9 N;
        float[] fArr;
        if (PhotoViewer.D0() && PhotoViewer.s0().r5 != null && PhotoViewer.s0().r5.c0) {
            return;
        }
        a92 a92Var = this.h0;
        if (a92Var != null) {
            a92Var.invalidateOutline();
        }
        int i = this.a1 - 1;
        p82 p82Var = this.T;
        qo9 N2 = p82Var.N(i);
        if (N2 != null) {
            N2.a.invalidateOutline();
        }
        if ((!this.V.d || !this.i1 || this.o1 != this.p1) && (N = p82Var.N(0)) != null) {
            N.a.invalidateOutline();
        }
        a92 a92Var2 = this.h0;
        if (a92Var2 != null) {
            a92Var2.invalidate();
        }
        s42 s42Var = this.d;
        y82 y82Var = this.j0;
        if (y82Var != null) {
            ((ViewGroup.MarginLayoutParams) y82Var.getLayoutParams()).topMargin = an.M(2.0f) + s42Var.W.c;
        }
        if (this.i1) {
            int childCount = p82Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.m0;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = p82Var.getChildAt(i2);
                if (!(childAt instanceof on8)) {
                    i2++;
                } else if (childAt.isAttachedToWindow()) {
                    float y = getY() + p82Var.getY() + childAt.getY();
                    float y2 = s42Var.d.getY() + y;
                    float x = (s42Var.d.getX() + (getX() + (p82Var.getX() + childAt.getX()))) - s42Var.W.b;
                    s42Var.S();
                    n00 n00Var = s42Var.i3;
                    float f = n00Var.F > 0.0f ? n00Var.E : n00Var.u;
                    ie1 ie1Var = s42Var.J4;
                    if (ie1Var != null && ie1Var.g()) {
                        f = Math.max(f, s42Var.J4.e() + s42Var.J4.getY());
                    }
                    float f2 = y < f ? f - y : 0.0f;
                    if (f2 != this.o0) {
                        this.o0 = f2;
                        a92 a92Var3 = this.h0;
                        if (a92Var3 != null) {
                            a92Var3.invalidateOutline();
                            this.h0.invalidate();
                        }
                    }
                    float f3 = n00Var.H > 0.0f ? n00Var.G : n00Var.e;
                    ie1 ie1Var2 = s42Var.J4;
                    if (ie1Var2 != null) {
                        f3 -= ie1Var2.d() - an.M(6.0f);
                    }
                    float measuredHeight = childAt.getMeasuredHeight() + this.b1.b;
                    if (y + measuredHeight > f3) {
                        this.p0 = Math.min(-an.M(5.0f), y - f3) + measuredHeight;
                    } else {
                        this.p0 = 0.0f;
                    }
                    fArr[0] = x;
                    fArr[1] = y2;
                    h0();
                    return;
                }
            }
            if (this.o0 != 0.0f) {
                this.o0 = 0.0f;
                a92 a92Var4 = this.h0;
                if (a92Var4 != null) {
                    a92Var4.invalidateOutline();
                    this.h0.invalidate();
                }
            }
            fArr[0] = an.M(-400.0f);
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
            HashMap hashMap = V1;
            if (hashMap.size() <= 10 - (z ? 1 : 0)) {
                break;
            }
            ArrayList arrayList = W1;
            if (!arrayList.isEmpty()) {
                Object obj = hashMap.get(arrayList.get(0));
                if (!(obj instanceof f17)) {
                    break;
                }
                f0((f17) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean o0(f17 f17Var) {
        boolean z = this.L0;
        bqd bqdVar = this.c;
        s42 s42Var = this.d;
        if (z || !f17Var.b) {
            if (this.M0 || f17Var.b) {
                return false;
            }
            if (!s42Var.J()) {
                uwb.v(null, 2131749201, new w51(s42Var.B2, bqdVar), null);
                return true;
            }
        } else if (!s42Var.J()) {
            uwb.v(null, 2131749197, new w51(s42Var.B2, bqdVar), null);
            return true;
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.n1 != i5) {
            this.n1 = i5;
            f92 f92Var = this.V;
            if (f92Var != null) {
                f92Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        m0();
    }

    public final void p0() {
        if (this.k1) {
            boolean B0 = B0();
            this.k1 = B0;
            if (!B0) {
                D0();
            }
            this.V.f();
            this.P.f();
        }
    }

    public final void q0() {
        String M0 = oo6.M0(2131751077, null);
        c8 c8Var = this.w1;
        c8Var.setText(M0);
        c8Var.setAnimatedIcon(R.raw.photo_spoiler);
        this.d.t2.S(1);
        HashMap hashMap = V1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((f17) ((Map.Entry) it.next()).getValue()).e();
            }
            hashMap.clear();
            W1.clear();
        }
        ArrayList arrayList = U1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                f17 f17Var = (f17) arrayList.get(i);
                new File(f17Var.I).delete();
                if (f17Var.h != null) {
                    new File(f17Var.h).delete();
                }
                if (f17Var.c != null) {
                    new File(f17Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.V.f();
        this.P.f();
    }

    @Override // g42
    public final int r() {
        return 1;
    }

    public final void r0(boolean z) {
        a92 a92Var;
        if (this.H0 || this.h0 == null) {
            return;
        }
        int i = this.Z0;
        int[] iArr = this.u0;
        iArr[1] = i;
        iArr[2] = (i << 1) + this.b1.b;
        Runnable runnable = this.C0;
        if (runnable != null) {
            an.r(runnable);
            this.C0 = null;
        }
        an.n3(this.d, ((double) an.B(fqd.u0(fqd.U6, this.c))) > 0.721d);
        TextView textView = this.E0;
        p82 p82Var = this.N;
        me meVar = this.y0;
        p82 p82Var2 = this.T;
        ImageView[] imageViewArr = this.k0;
        l9f l9fVar = this.A0;
        if (z) {
            this.L1 = this.h0.getTranslationY();
            this.s0 = true;
            if (p82Var2 != null) {
                p82Var2.invalidate();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(meVar, (Property<me, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(l9fVar, (Property<l9f, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(p82Var, (Property<p82, Float>) property, 0.0f));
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
            this.D1.d();
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(c93.f);
            animatorSet.addListener(new o82(this, (byte) 3));
            animatorSet.start();
        } else {
            this.K1 = false;
            setAlertKeepScreenOn(false);
            setCameraOpenProgress(0.0f);
            iArr[0] = 0;
            setCameraOpenProgress(0.0f);
            meVar.setAlpha(0.0f);
            meVar.setVisibility(8);
            l9fVar.setAlpha(0.0f);
            l9fVar.setTag(null);
            l9fVar.setVisibility(8);
            p82Var.setAlpha(0.0f);
            textView.setAlpha(0.0f);
            p82Var.setVisibility(8);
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
            this.q0 = false;
            a92 a92Var2 = this.h0;
            if (a92Var2 != null) {
                a92Var2.setFpsLimit(30);
                this.h0.setSystemUiVisibility(1024);
            }
            if (p82Var2 != null) {
                p82Var2.invalidate();
            }
        }
        a92 a92Var3 = this.h0;
        if (a92Var3 != null) {
            a92Var3.setImportantForAccessibility(0);
        }
        p82Var2.setImportantForAccessibility(0);
        if (gl6.e(360928) || (a92Var = this.h0) == null) {
            return;
        }
        a92Var.showTexture(false, z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m1) {
            return;
        }
        super.requestLayout();
    }

    public final float s0() {
        if (!C0()) {
            return this.a1 >= 5 ? 0.85f : 1.0f;
        }
        xh5 xh5Var = this.d1.c;
        return an.V1(xh5Var.v >= 5 ? 0.85f : 1.0f, xh5Var.w >= 5 ? 0.85f : 1.0f, xh5Var.G);
    }

    public void setCameraOpenProgress(float f) {
        int i;
        int i2;
        if (this.h0 == null) {
            return;
        }
        this.t0 = f;
        int[] iArr = this.u0;
        float f2 = iArr[1];
        float f3 = iArr[2];
        s42 s42Var = this.d;
        s42Var.getClass();
        j00 j00Var = s42Var.b;
        float width = j00Var.getWidth();
        float height = j00Var.getHeight();
        float[] fArr = this.m0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.L1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h0.getLayoutParams();
        float textureHeight = this.h0.getTextureHeight(f2, f3) / this.h0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.K1;
        a92 a92Var = this.h0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            a92Var.getTextureView().setScaleX(f10);
            this.h0.getTextureView().setScaleY(f10);
            float f11 = f4 * f9;
            this.h0.setTranslationX(((0.0f * f) + f11) - (((1.0f - ((f8 * f9) + f)) * width) / 2.0f));
            float f12 = f5 * f9;
            this.h0.setTranslationY(((f6 * f) + f12) - (((1.0f - ((f7 * f9) + f)) * height) / 2.0f));
            this.M1 = f12 - this.h0.getTranslationY();
            this.N1 = (height * f) + (((f5 + f3) * f9) - this.h0.getTranslationY());
            this.P1 = f11 - this.h0.getTranslationX();
            this.O1 = (width * f) + (((f4 + f2) * f9) - this.h0.getTranslationX());
        } else {
            i = (int) f2;
            i2 = (int) f3;
            a92Var.getTextureView().setScaleX(1.0f);
            this.h0.getTextureView().setScaleY(1.0f);
            this.M1 = 0.0f;
            this.N1 = height;
            this.P1 = 0.0f;
            this.O1 = width;
            this.h0.setTranslationX(f4);
            this.h0.setTranslationY(f5);
        }
        if (layoutParams.width != i || layoutParams.height != i2) {
            layoutParams.width = i;
            layoutParams.height = i2;
            this.h0.requestLayout();
        }
        this.h0.invalidateOutline();
        this.h0.invalidate();
    }

    public void setCheckCameraWhenShown(boolean z) {
        this.J0 = z;
    }

    public void setIncludeVideosInGallery(boolean z) {
        this.N0 = z;
    }

    public void setStarsPrice(long j) {
        HashMap hashMap = V1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                f17 f17Var = (f17) ((Map.Entry) it.next()).getValue();
                f17Var.N = j;
                f17Var.M = j > 0;
                f17Var.R = false;
            }
        }
        N(getSelectedItemsCount());
        if (n0(false)) {
            Z0();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        s42 s42Var = this.d;
        if (s42Var.H == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            p82 p82Var = this.T;
            int childCount = p82Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = p82Var.getChildAt(i);
                if (childAt instanceof un8) {
                    ((un8) childAt).setMarkPulse(1.0f + f2);
                }
            }
        }
        super.setTranslationY(f);
        s42Var.d.invalidate();
        invalidate();
    }

    @Override // g42
    public final void t() {
        m0();
        invalidate();
    }

    public final int t0(int i) {
        int i2 = this.g1;
        int M = an.M(2.0f);
        int M2 = an.M(2.0f);
        int max = Math.max(1, i);
        return Math.max(Math.min(1, M2), Math.min(M2, Math.round(Math.max(0, (Math.max(0, i2 - (Math.max(M, M2) << 1)) - ((max - 1) * M2)) / max) * 0.017857144f)));
    }

    @Override // g42
    public final void u() {
        m0();
        a92 a92Var = this.h0;
        if (a92Var != null) {
            a92Var.invalidateOutline();
            this.h0.invalidate();
        }
        invalidate();
    }

    public final float u0(View view) {
        s42 s42Var = this.d;
        n00 n00Var = s42Var.i3;
        return an.V1(s42Var.d.getY() + (n00Var.H > 0.0f ? n00Var.G : n00Var.e), s42Var.b.getHeight(), this.t0) - view.getY();
    }

    @Override // g42
    public final boolean v(MotionEvent motionEvent) {
        a92 a92Var;
        if (!this.s0) {
            if (this.q0 && motionEvent != null) {
                boolean z = this.V0;
                l9f l9fVar = this.A0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.T0;
                    l9fVar.getHitRect(rect);
                    if (l9fVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        if (!this.H0 && !this.X0) {
                            if (motionEvent.getPointerCount() == 2) {
                                this.P0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                this.R0 = true;
                            } else {
                                this.W0 = true;
                                this.U0 = motionEvent.getY();
                                this.R0 = false;
                            }
                            this.S0 = false;
                            this.V0 = true;
                            return true;
                        }
                    }
                } else if (this.V0) {
                    int actionMasked = motionEvent.getActionMasked();
                    p82 p82Var = this.N;
                    TextView textView = this.E0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.k0;
                    me meVar = this.y0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.R0 && motionEvent.getPointerCount() == 2 && !this.X0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (this.S0) {
                                if (this.h0 != null) {
                                    float M = (hypot - this.P0) / an.M(100.0f);
                                    this.P0 = hypot;
                                    float f2 = this.Q0 + M;
                                    this.Q0 = f2;
                                    if (f2 < 0.0f) {
                                        this.Q0 = 0.0f;
                                        f = 0.0f;
                                    } else if (f2 > 1.0f) {
                                        this.Q0 = 1.0f;
                                    } else {
                                        f = f2;
                                    }
                                    l9fVar.b(false, f);
                                    this.d.d.invalidate();
                                    this.h0.setZoom(this.Q0);
                                    S0(true);
                                    return true;
                                }
                            } else if (Math.abs(hypot - this.P0) >= an.d1(false, 0.4f)) {
                                this.P0 = hypot;
                                this.S0 = true;
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f3 = y - this.U0;
                            if (this.W0) {
                                if (Math.abs(f3) > an.d1(false, 0.4f)) {
                                    this.W0 = false;
                                    this.X0 = true;
                                    return true;
                                }
                            } else if (this.X0 && (a92Var = this.h0) != null) {
                                a92Var.setTranslationY(a92Var.getTranslationY() + f3);
                                this.U0 = y;
                                l9fVar.setTag(null);
                                Runnable runnable = this.C0;
                                if (runnable != null) {
                                    an.r(runnable);
                                    this.C0 = null;
                                }
                                if (meVar.getTag() == null) {
                                    meVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(meVar, (Property<me, Float>) property, 0.0f), ObjectAnimator.ofFloat(l9fVar, (Property<l9f, Float>) property, 0.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(p82Var, (Property<p82, Float>) property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(c93.f);
                                    animatorSet.start();
                                    return true;
                                }
                            }
                        }
                    } else if (motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 6) {
                        this.V0 = false;
                        this.R0 = false;
                        if (this.X0) {
                            this.X0 = false;
                            a92 a92Var2 = this.h0;
                            if (a92Var2 != null) {
                                if (Math.abs(a92Var2.getTranslationY()) > this.h0.getMeasuredHeight() / 6.0f) {
                                    r0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<a92, Float>) View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(meVar, (Property<me, Float>) property, 1.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(p82Var, (Property<p82, Float>) property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.x0);
                                animatorSet2.start();
                                meVar.setTag(null);
                                return true;
                            }
                        } else {
                            a92 a92Var3 = this.h0;
                            if (a92Var3 != null && !this.S0) {
                                a92Var3.getLocationOnScreen(this.n0);
                                this.h0.focusToPoint((int) (motionEvent.getRawX() - r5[0]), (int) (motionEvent.getRawY() - r5[1]));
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
        s42 s42Var = this.d;
        n00 n00Var = s42Var.i3;
        return an.V1(s42Var.d.getY() + (n00Var.F > 0.0f ? n00Var.E : n00Var.u), 0.0f, this.t0) - view.getY();
    }

    @Override // g42
    public final void w() {
        q28.e().n(this, q28.u4);
        r35.a().c(this.u1);
        an.r(this.t1);
        this.s1 = null;
    }

    public final un8 w0(int i) {
        p82 p82Var = this.T;
        int childCount = p82Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = p82Var.getChildAt(i2);
            if (childAt.getTop() < p82Var.getMeasuredHeight() - this.d.i0() && (childAt instanceof un8)) {
                un8 un8Var = (un8) childAt;
                if (un8Var.getImageView().getTag() != null && ((Integer) un8Var.getImageView().getTag()).intValue() == i) {
                    return un8Var;
                }
            }
        }
        return null;
    }

    @Override // g42
    public final boolean x() {
        if (this.s0) {
            return true;
        }
        if (this.q0) {
            r0(true);
            return true;
        }
        vh5 vh5Var = this.d1;
        if (vh5Var != null) {
            vh5Var.c();
        }
        A0(true);
        return false;
    }

    public final f17 x0(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = U1;
        int size = arrayList.size();
        if (i < size) {
            return (f17) arrayList.get(i);
        }
        int i2 = i - size;
        k25 k25Var = this.o1;
        if (k25Var == null) {
            return null;
        }
        n25[] n25VarArr = k25Var.e;
        if (i2 < n25VarArr.length) {
            return Y1.a(n25VarArr[i2]);
        }
        return null;
    }

    @Override // g42
    public final void y(int i) {
        A0((i == 0 || i == 2) ? false : true);
    }

    public final int y0(int i, int i2, int i3) {
        int t0;
        if (this.k1) {
            t0 = an.M(400.0f);
        } else {
            f92 f92Var = this.V;
            int b = f92Var.b() - 1;
            if (this.K0 && !this.k1 && f92Var.e && !this.j1) {
                int i4 = f92Var.s;
                b = i4 + (i4 <= i ? 0 : 1);
            }
            t0 = (t0(i) + i2) * ((int) Math.ceil(b / i));
        }
        boolean z = this.r;
        s42 s42Var = this.d;
        return Math.max(0, (((i3 - (z ? 0 : s42Var.W.c)) - this.f) - (an.M(6.0f) + s42Var.N0())) - t0);
    }
}
