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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class ChatAttachAlertPhotoLayout extends o42 implements f38 {
    public static boolean T1;
    public static final ArrayList U1 = new ArrayList();
    public static final HashMap V1 = new HashMap();
    public static final ArrayList W1 = new ArrayList();
    public static int X1 = -1;
    public static final up4 Y1 = new up4((byte) 4);
    public final urd A0;
    public final c8 A1;
    public AnimatorSet B0;
    public final fj7 B1;
    public Runnable C0;
    public final boolean C1;
    public Boolean D0;
    public final rp D1;
    public final TextView E0;
    public boolean E1;
    public final TextView F0;
    public final a92 F1;
    public final ImageView G0;
    public final wi G1;
    public boolean H0;
    public a27 H1;
    public boolean I0;
    public final k82 I1;
    public boolean J0;
    public ObjectAnimator J1;
    public boolean K0;
    public boolean K1;
    public boolean L0;
    public float L1;
    public final boolean M;
    public boolean M0;
    public float M1;
    public final x82 N;
    public boolean N0;
    public float N1;
    public final au O;
    public boolean O0;
    public float O1;
    public final n92 P;
    public float P0;
    public float P1;
    public final c92 Q;
    public float Q0;
    public int Q1;
    public final TextView R;
    public boolean R0;
    public ViewPropertyAnimator R1;
    public final Drawable S;
    public boolean S0;
    public int S1;
    public final x82 T;
    public final Rect T0;
    public final w52 U;
    public float U0;
    public final n92 V;
    public boolean V0;
    public final ca4 W;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public int Z0;
    public final zp9 a0;
    public int a1;
    public int b0;
    public final w42 b1;
    public boolean c0;
    public int c1;
    public byte d0;
    public final gi5 d1;
    public int e0;
    public final ki5 e1;
    public boolean f0;
    public final w42 f1;
    public AnimatorSet g0;
    public int g1;
    public i92 h0;
    public int h1;
    public final j92 i0;
    public boolean i1;
    public final g92 j0;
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
    public r25 o1;
    public float p0;
    public r25 p1;
    public boolean q0;
    public ArrayList q1;
    public boolean r0;
    public t35 r1;
    public boolean s0;
    public t35 s1;
    public float t0;
    public final k82 t1;
    public final int[] u0;
    public final k92 u1;
    public int v0;
    public boolean v1;
    public u82 w0;
    public final c8 w1;
    public final DecelerateInterpolator x0;
    public final c8 x1;
    public final me y0;
    public final c8 y1;
    public final ShutterButton z0;
    public final c8 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatAttachAlertPhotoLayout(a52 a52Var, Context context, boolean z, boolean z2, h8c h8cVar) {
        super(a52Var, h8cVar, context);
        this.k0 = new ImageView[2];
        this.m0 = new float[2];
        this.n0 = new int[2];
        byte b = 5;
        this.u0 = new int[5];
        this.x0 = new DecelerateInterpolator(1.5f);
        this.D0 = null;
        this.T0 = new Rect();
        this.Z0 = cn.M(80.0f);
        byte b2 = 3;
        this.a1 = 3;
        this.b1 = new w42();
        this.f1 = new w42();
        this.t1 = new k82(this, (byte) 4);
        k92 k92Var = new k92(this);
        this.u1 = k92Var;
        final byte b3 = 1;
        this.v1 = true;
        this.D1 = new rp((int[]) null);
        this.F1 = new a92(this);
        this.I1 = new k82(this, b);
        byte b4 = 0;
        this.Q1 = 0;
        this.C1 = z;
        this.M = z2;
        ArrayList arrayList = x35.a().c;
        if (!arrayList.contains(k92Var)) {
            arrayList.add(k92Var);
        }
        j38.e().b(this, j38.u4);
        l00 l00Var = a52Var.b;
        a52 a52Var2 = this.d;
        this.E1 = a52Var2.c2 != 0;
        c92 c92Var = new c92(this, context, a52Var2.j2.y(), h8cVar, (byte) 0);
        this.Q = c92Var;
        c92Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.R = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = l8c.d5;
        n9c.X(textView, i, h8cVar);
        textView.setText(xo6.M0(2131752162, null));
        textView.setTypeface(cn.o());
        Drawable e = y50.e(context, R.drawable.ic_arrow_drop_down);
        this.S = e;
        n9c.x(this, e, i, h8cVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, cn.M(10.0f), 0);
        c92Var.addView(textView, mgf.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.E(true);
        k0(false);
        fj7 fj7Var = new fj7(context, R.raw.position_below, xo6.M0(2131752503, null), R.raw.position_above, xo6.M0(2131752502, null), h8cVar);
        this.B1 = fj7Var;
        fj7Var.a(!this.d.k1, false);
        byte b5 = 7;
        this.A1 = this.d.t2.e(7, R.drawable.msg_view_file, xo6.M0(2131753910, null));
        this.d.t2.a(5);
        this.d.t2.e(4, R.drawable.msg_openin, xo6.M0(2131747358, null));
        this.x1 = this.d.t2.e(1, R.drawable.msg_filehq, xo6.M0(2131745138, null));
        this.d.t2.e(0, R.drawable.msg_ungroup, xo6.M0(2131745137, null));
        this.d.t2.a(6);
        this.w1 = this.d.t2.e(3, R.drawable.msg_spoiler, xo6.M0(2131751077, null));
        this.y1 = this.d.t2.e(2, R.drawable.menu_quality_hd, xo6.M0(2131745174, null));
        t7 t7Var = this.d.t2;
        t7Var.q();
        fj7Var.setMinimumWidth(cn.M(196.0f));
        fj7Var.setTag(8);
        t7Var.b.addView(fj7Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) fj7Var.getLayoutParams();
        if (xo6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = cn.M(48.0f);
        fj7Var.setLayoutParams(layoutParams);
        fj7Var.setOnClickListener(new u6(t7Var, b2));
        this.z1 = this.d.t2.e(9, R.drawable.menu_feature_paid, xo6.M0(2131747292, null));
        this.d.t2.setFitSubItems(true);
        x82 x82Var = new x82(this, context, h8cVar, b3);
        this.T = x82Var;
        x82Var.setFastScrollEnabled(1);
        x82Var.setFastScrollVisible(true);
        x82Var.getFastScroll().setAlpha(0.0f);
        x82Var.getFastScroll().a = false;
        x82Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        x82Var.getFastScroll().setClipToOutline(true);
        x82Var.getFastScroll().l0 = this.d.N0();
        n92 n92Var = new n92(this, context, z2);
        this.V = n92Var;
        x82Var.setAdapter(n92Var);
        x82Var.j(new d92(this, b4));
        mp9 b6 = x82Var.getRecycledViewPool().b(0);
        b6.b = (byte) 120;
        ArrayList arrayList2 = b6.a;
        while (arrayList2.size() > 120) {
            rl4.v(1, arrayList2);
        }
        this.T.i(new l92(this));
        this.T.i(new mt(this.b1, b5));
        x82 x82Var2 = this.T;
        j92 j92Var = new j92(this, x82Var2);
        this.i0 = j92Var;
        x82Var2.i(j92Var);
        n92 n92Var2 = this.V;
        for (int i2 = 0; i2 < 8; i2++) {
            n92Var2.h.add(n92Var2.M());
        }
        n92Var2.getClass();
        this.T.setClipToPadding(false);
        this.T.setItemAnimator(null);
        this.T.setLayoutAnimation(null);
        this.T.setVerticalScrollBarEnabled(false);
        n9c.H(this.T, l8c.u5, h8cVar);
        addView(this.T, mgf.d(-1, -1.0f, j38.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.T.setOnScrollListener(new e92(this, null == true ? 1 : 0));
        w52 w52Var = new w52(this, this.a1, b3);
        this.U = w52Var;
        w52Var.O = new wt0(this, b2);
        this.T.setLayoutManager(w52Var);
        x82 x82Var3 = this.T;
        wi wiVar = new wi(this, z2, h8cVar, b);
        this.G1 = wiVar;
        x82Var3.setOnItemClickListener(wiVar);
        this.T.setOnItemLongClickListener(new l82(this, (byte) 2));
        zp9 zp9Var = new zp9(new ew6(this));
        this.a0 = zp9Var;
        this.T.k(zp9Var);
        x82 x82Var4 = this.T;
        n4a n4aVar = new n4a((Object) this, (byte) 22);
        int[] iArr = new int[5];
        for (int i3 = 0; i3 < 5; i3++) {
            iArr[i3] = 2 + i3;
        }
        gi5 gi5Var = new gi5(x82Var4, n4aVar, new ii5(iArr));
        this.d1 = gi5Var;
        x82 x82Var5 = this.T;
        this.e1 = new ki5(x82Var5, gi5Var, new fxd((Object) this, (byte) 19));
        x82Var5.k(gi5Var.d);
        setBlur3Capture(this.T);
        this.n = true;
        ca4 ca4Var = new ca4(context, h8cVar);
        this.W = ca4Var;
        ca4Var.setText(xo6.M0(2131747746, null));
        ca4Var.setOnTouchListener(null);
        ca4Var.setTextSize(16);
        addView(ca4Var, mgf.c(-2.0f, -1));
        if (this.v1) {
            ca4Var.b();
        } else {
            ca4Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        g92 g92Var = new g92(context, paint);
        this.j0 = g92Var;
        cn.X3(g92Var, false, 1.0f, true, false);
        g92Var.setBackgroundResource(R.drawable.system);
        g92Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        g92Var.setTextSize(1, 15.0f);
        g92Var.setTypeface(cn.o());
        g92Var.setAlpha(0.0f);
        g92Var.setTextColor(-1);
        g92Var.setPadding(cn.M(24.0f), cn.M(5.0f), cn.M(10.0f), cn.M(5.0f));
        l00Var.addView(g92Var, mgf.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        me meVar = new me((byte) 11, context, (Object) this);
        this.y0 = meVar;
        meVar.setVisibility(8);
        meVar.setAlpha(0.0f);
        l00Var.addView(meVar, mgf.e(-1, j38.J1, 83));
        TextView textView2 = new TextView(context);
        this.E0 = textView2;
        textView2.setBackgroundResource(R.drawable.photos_rounded);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(cn.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.photos_arrow, 0);
        textView2.setCompoundDrawablePadding(cn.M(4.0f));
        textView2.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        l00Var.addView(textView2, mgf.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: j82
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i92 i92Var;
                i92 i92Var2;
                byte b7 = b3;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b7) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (i92Var = chatAttachAlertPhotoLayout.h0) != null && i92Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, cn.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, -cn.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(m93.f);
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
                        if (!chatAttachAlertPhotoLayout.H0 && (i92Var2 = chatAttachAlertPhotoLayout.h0) != null && i92Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new w82(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        urd urdVar = new urd(context);
        this.A0 = urdVar;
        urdVar.setVisibility(8);
        urdVar.setAlpha(0.0f);
        l00Var.addView(urdVar, mgf.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        urdVar.setDelegate(new l82(this, (byte) 3));
        ShutterButton shutterButton = new ShutterButton(context);
        shutterButton.b = new DecelerateInterpolator();
        shutterButton.x = new l3b((Object) shutterButton, (byte) (null == true ? 1 : 0));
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
        shutterButton.f = n3b.a;
        this.z0 = shutterButton;
        meVar.addView(shutterButton, mgf.e(84, 84, 17));
        shutterButton.setDelegate(new v82(this, h8cVar, l00Var));
        shutterButton.setFocusable(true);
        shutterButton.setContentDescription(xo6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.G0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        meVar.addView(imageView, mgf.e(48, 48, 21));
        final byte b7 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: j82
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i92 i92Var;
                i92 i92Var2;
                byte b72 = b7;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b72) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (i92Var = chatAttachAlertPhotoLayout.h0) != null && i92Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, cn.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, -cn.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(m93.f);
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
                        if (!chatAttachAlertPhotoLayout.H0 && (i92Var2 = chatAttachAlertPhotoLayout.h0) != null && i92Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new w82(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setContentDescription(xo6.M0(2131754747, null));
        int i4 = 0;
        while (i4 < b7) {
            this.k0[i4] = new ImageView(context);
            this.k0[i4].setScaleType(ImageView.ScaleType.CENTER);
            this.k0[i4].setVisibility(4);
            this.y0.addView(this.k0[i4], mgf.e(48, 48, 51));
            ImageView imageView2 = this.k0[i4];
            final Object[] objArr = null == true ? 1 : 0;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: j82
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i92 i92Var;
                    i92 i92Var2;
                    byte b72 = objArr;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    byte b8 = 0;
                    switch (b72) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.T1;
                            if (!chatAttachAlertPhotoLayout.l0 && (i92Var = chatAttachAlertPhotoLayout.h0) != null && i92Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, cn.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property, -cn.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(m93.f);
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
                            if (!chatAttachAlertPhotoLayout.H0 && (i92Var2 = chatAttachAlertPhotoLayout.h0) != null && i92Var2.isInited()) {
                                chatAttachAlertPhotoLayout.r0 = false;
                                chatAttachAlertPhotoLayout.h0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new w82(chatAttachAlertPhotoLayout, b8));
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
        textView3.setText(xo6.M0(2131743716, null));
        textView3.setShadowLayer(cn.M(3.33333f), 0.0f, cn.M(0.666f), 1275068416);
        textView3.setPadding(cn.M(6.0f), 0, cn.M(6.0f), 0);
        this.y0.addView(textView3, mgf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        x82 x82Var6 = new x82(this, context, h8cVar, null == true ? 1 : 0);
        this.N = x82Var6;
        x82Var6.setVerticalScrollBarEnabled(true);
        n92 n92Var3 = new n92(this, context, false);
        this.P = n92Var3;
        x82Var6.setAdapter(n92Var3);
        for (int i5 = 0; i5 < 8; i5++) {
            n92Var3.h.add(n92Var3.M());
        }
        x82Var6.setClipToPadding(false);
        x82Var6.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        x82Var6.setItemAnimator(null);
        x82Var6.setLayoutAnimation(null);
        x82Var6.setOverScrollMode(2);
        x82Var6.setVisibility(4);
        x82Var6.setAlpha(0.0f);
        l00Var.addView(x82Var6, mgf.c(80.0f, -1));
        au auVar = new au((byte) 3, null == true ? 1 : 0, null == true ? 1 : 0);
        this.O = auVar;
        x82Var6.setLayoutManager(auVar);
        x82Var6.setOnItemClickListener(new m5((byte) 2));
    }

    public static void D0() {
        if (x35.a().d == null) {
            MediaController.M();
        }
    }

    public static void N0(ImageView imageView, String str) {
        str.getClass();
        switch (str) {
            case "on":
                imageView.setImageResource(R.drawable.flash_on);
                imageView.setContentDescription(xo6.M0(2131754909, null));
                break;
            case "off":
                imageView.setImageResource(R.drawable.flash_off);
                imageView.setContentDescription(xo6.M0(2131754910, null));
                break;
            case "auto":
                imageView.setImageResource(R.drawable.flash_auto);
                imageView.setContentDescription(xo6.M0(2131754911, null));
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopScrollOffset() {
        return this.d.k0() + this.S1;
    }

    public static boolean i0() {
        HashMap hashMap = V1;
        if (hashMap.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (entry.getValue() instanceof a27) {
                a27 a27Var = (a27) entry.getValue();
                if (a27Var.d() && a27Var.i()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean j0() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = W1;
            if (i >= arrayList.size()) {
                break;
            }
            Object obj = V1.get(arrayList.get(i));
            if (!TextUtils.isEmpty(obj instanceof a27 ? ((a27) obj).a : obj instanceof e27 ? ((e27) obj).I : null)) {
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
            if ((entry.getValue() instanceof a27) && ((a27) entry.getValue()).d()) {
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
        j92 j92Var = this.i0;
        j92Var.m();
        j92Var.e = -1;
        i92 i92Var = this.h0;
        i92Var.setDelegate(null);
        i92Var.destroy(z, null);
        AnimatorSet animatorSet = this.g0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.g0 = null;
        }
        this.h0 = null;
        cn.h3(new c12(this, i92Var, (byte) 20), 300L);
        this.r0 = false;
    }

    public final boolean B0() {
        Activity X = cn.X(getContext());
        if (X == null) {
            X = this.d.n1.getParentActivity();
        }
        if (X != null) {
            return Build.VERSION.SDK_INT >= 33 ? (X.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && X.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true : X.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
        }
        return true;
    }

    @Override // o42
    public final void C() {
        i92 i92Var = this.h0;
        if (i92Var != null) {
            i92Var.setVisibility(8);
        }
        for (Map.Entry entry : V1.entrySet()) {
            if (entry.getValue() instanceof a27) {
                ((a27) entry.getValue()).getClass();
            }
        }
        this.V.f();
    }

    public final boolean C0() {
        gi5 gi5Var = this.d1;
        return gi5Var != null && gi5Var.g();
    }

    @Override // o42
    public final void D() {
        gi5 gi5Var = this.d1;
        if (gi5Var != null) {
            gi5Var.c();
        }
        this.f0 = true;
        byte b = 0;
        boolean z = ((this.d.L1 instanceof v92) || this.q0) ? false : true;
        if (!z) {
            x82 x82Var = this.T;
            int childCount = x82Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                if (x82Var.getChildAt(i) instanceof so8) {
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
        ViewPropertyAnimator withEndAction = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(m93.j).withEndAction(new k82(this, b));
        this.R1 = withEndAction;
        withEndAction.start();
        if (!z) {
            J0();
            return;
        }
        i92 i92Var = this.h0;
        A0(true);
        if (i92Var != null) {
            i92Var.setVisibility(4);
        }
    }

    @Override // o42
    public final void E(float f) {
        i92 i92Var = this.h0;
        if (i92Var != null) {
            i92Var.setAlpha(f);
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
        a52 a52Var = this.d;
        org.telegram.ui.ActionBar.e eVar = a52Var.n1;
        return ((eVar instanceof yx1) && ((yx1) eVar).k4 == 5) ? eVar.getMessagesController().r4.x0.f() - ((yx1) a52Var.n1).Q6.size() : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:22|(1:24)|(1:29)|(6:31|(5:33|(1:35)|36|(1:38)|(1:40))|98|42|(1:97)|46)(1:99)|(1:96)(1:51)|52|53|54|55|(4:57|58|(2:60|61)|63)|64|65|66|67|68|69) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (ds1.t(r13) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015e, code lost:
    
        tk4.g(r0, true);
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
        a52 a52Var = this.d;
        boolean z = a52Var.Z0;
        org.telegram.ui.ActionBar.e eVar = a52Var.n1;
        if (z) {
            return;
        }
        T1 = true;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        if (i == 0) {
            PhotoViewer.r0().U1(eVar.getParentActivity(), null, this.c);
            PhotoViewer r0 = PhotoViewer.r0();
            int i4 = a52Var.Z2;
            boolean z2 = a52Var.a3;
            r0.h = i4;
            r0.n = z2;
            Pair P0 = cn.P0(str);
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
                    a27 a27Var = new a27(i6, str, ((Integer) P0.first).intValue(), false, i5, i3);
                    a27Var.m(P0);
                    a27Var.L = true;
                    I0(a27Var, false, true);
                    return;
                }
            } catch (Exception unused2) {
                i2 = 0;
            }
            int i52 = i2;
            int i62 = X1;
            X1 = i62 - 1;
            a27 a27Var2 = new a27(i62, str, ((Integer) P0.first).intValue(), false, i52, i3);
            a27Var2.m(P0);
            a27Var2.L = true;
            I0(a27Var2, false, true);
            return;
        }
        if (i == 2) {
            if (g41.a) {
                tk4.b("pic path " + str);
            }
            if (intent != null && str != null && ds1.t(str)) {
                intent = null;
            }
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    if (g41.a) {
                        tk4.b("video record uri " + data.toString());
                    }
                    str2 = cn.V0(data);
                    if (g41.a) {
                        tk4.b("resolved path = " + str2);
                    }
                    if (str2 != null) {
                    }
                }
                str2 = str;
                if (!(eVar instanceof yx1) || !((yx1) eVar).B()) {
                    cn.e(str);
                }
                str3 = null;
            } else {
                str2 = null;
                str3 = str;
            }
            String str4 = (str2 == null && str3 != null && ds1.t(str3)) ? str3 : str2;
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
                tk4.g(e2, true);
            }
            try {
                mediaMetadataRetriever.setDataSource(str4);
                r13 = mediaMetadataRetriever.extractMetadata(9) != null ? (int) Math.ceil(Long.parseLong(r0) / 1000.0f) : 0L;
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                e = e3;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                tk4.g(e, true);
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                Bitmap q = eqa.q(1, str4);
                File file = new File(ok4.B(4), "-2147483648_" + yxa.p() + ".jpg");
                q.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file));
                yxa.z();
                int i7 = X1;
                X1 = i7 - 1;
                a27 a27Var3 = new a27(i7, str4, 0, true, q.getWidth(), q.getHeight());
                a27Var3.E = (int) r13;
                a27Var3.c = file.getAbsolutePath();
                I0(a27Var3, false, true);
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
                    tk4.g(e4, true);
                    throw th;
                }
            }
            Bitmap q2 = eqa.q(1, str4);
            File file2 = new File(ok4.B(4), "-2147483648_" + yxa.p() + ".jpg");
            q2.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file2));
            yxa.z();
            int i72 = X1;
            X1 = i72 - 1;
            a27 a27Var32 = new a27(i72, str4, 0, true, q2.getWidth(), q2.getHeight());
            a27Var32.E = (int) r13;
            a27Var32.c = file2.getAbsolutePath();
            I0(a27Var32, false, true);
        }
    }

    public final void G0(boolean z) {
        i92 i92Var;
        i92 i92Var2 = this.h0;
        if (i92Var2 == null || this.g0 != null) {
            return;
        }
        a52 a52Var = this.d;
        if (a52Var.Q) {
            return;
        }
        i92Var2.initTexture();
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
        x82 x82Var = this.N;
        if (isEmpty) {
            textView2.setVisibility(4);
            x82Var.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            x82Var.setVisibility(0);
        }
        if (a52Var.i0().w && isFocusable()) {
            a52Var.i0().l();
        }
        urd urdVar = this.A0;
        urdVar.setVisibility(0);
        urdVar.setAlpha(0.0f);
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
        i92 i92Var3 = this.h0;
        if (i92Var3 != null) {
            i92Var3.setFpsLimit(-1);
        }
        a52Var.j(this);
        cn.m3(a52Var, false);
        setAlertKeepScreenOn(true);
        x82 x82Var2 = this.T;
        ImageView[] imageViewArr = this.k0;
        if (z) {
            setCameraOpenProgress(0.0f);
            this.s0 = true;
            if (x82Var2 != null) {
                x82Var2.invalidate();
            }
            this.D1.d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(meVar, (Property<me, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(x82Var, (Property<x82, Float>) property, 1.0f));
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
            animatorSet.setInterpolator(m93.f);
            animatorSet.addListener(new w82(this, b));
            animatorSet.start();
        } else {
            setCameraOpenProgress(1.0f);
            meVar.setAlpha(1.0f);
            textView2.setAlpha(1.0f);
            x82Var.setAlpha(1.0f);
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
            a52Var.g3.k0();
            i92 i92Var4 = this.h0;
            if (i92Var4 != null) {
                i92Var4.setSystemUiVisibility(1028);
            }
        }
        this.q0 = true;
        j92 j92Var = this.i0;
        if (j92Var != null) {
            j92Var.e = -1;
        }
        i92 i92Var5 = this.h0;
        if (i92Var5 != null) {
            i92Var5.setImportantForAccessibility(2);
        }
        x82Var2.setImportantForAccessibility(4);
        x82Var2.invalidate();
        if (ol6.e(360928) || (i92Var = this.h0) == null || !i92Var.isInited()) {
            return;
        }
        this.h0.showTexture(true, z);
    }

    public final void H0() {
        if (yxa.t0) {
            G0(true);
            return;
        }
        a52 a52Var = this.d;
        u42 u42Var = a52Var.g3;
        if (u42Var != null) {
            u42Var.J0(0, false, true, 0, 0, 0L, a52Var.w0(), false, 0L);
        }
    }

    @Override // o42
    public final void I(boolean z) {
        l0();
        i92 i92Var = this.h0;
        if (i92Var != null) {
            i92Var.invalidateOutline();
            this.h0.invalidate();
        }
    }

    public final void I0(a27 a27Var, boolean z, boolean z2) {
        int i;
        yx1 yx1Var;
        yx1 yx1Var2;
        int i2;
        List<Object> list;
        ArrayList arrayList = U1;
        a52 a52Var = this.d;
        if (a27Var != null) {
            int i3 = a27Var.C;
            arrayList.add(a27Var);
            V1.put(Integer.valueOf(i3), a27Var);
            W1.add(Integer.valueOf(i3));
            a52Var.m1(0);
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
        org.telegram.ui.ActionBar.e eVar = a52Var.n1;
        org.telegram.ui.ActionBar.e eVar2 = a52Var.n1;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        if (eVar != null) {
            PhotoViewer.r0().U1(eVar.getParentActivity(), null, this.c);
            PhotoViewer.r0().V1(a52Var);
            PhotoViewer r0 = PhotoViewer.r0();
            int i4 = a52Var.Z2;
            boolean z3 = a52Var.a3;
            r0.h = i4;
            r0.n = z3;
            if (a52Var.J0 && a52Var.K0) {
                yx1Var = (yx1) eVar2;
                i = 11;
            } else {
                if (a52Var.c2 != 0) {
                    i = 1;
                } else if (eVar2 instanceof yx1) {
                    yx1Var = (yx1) eVar2;
                    i = 2;
                } else {
                    i = 5;
                }
                yx1Var = null;
            }
            boolean z4 = a52Var.L0;
            if (z4) {
                i = 13;
                yx1Var2 = null;
            } else {
                yx1Var2 = yx1Var;
            }
            int i5 = i;
            if (a52Var.c2 != 0 || z4) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(a27Var);
                i2 = 0;
                list = arrayList2;
            } else {
                List<Object> allPhotosArray = getAllPhotosArray();
                i2 = arrayList.size() - 1;
                list = allPhotosArray;
            }
            List<Object> list2 = list;
            k06 k06Var = a52Var.U0;
            if (k06Var != null && a27Var != null) {
                k06Var.e = a27Var.b;
            }
            PhotoViewer.r0().p1(list2, i2, i5, false, new y82(this, z), yx1Var2);
            PhotoViewer.r0().H1(a52Var.U0);
            if (a52Var.K0) {
                PhotoViewer.r0().V(null, null, false, a52Var.N0);
                PhotoViewer.r0().v1();
            }
        }
    }

    @Override // o42
    public final void J(int i) {
        TLRPC.Chat g0;
        boolean z;
        boolean z2;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        a52 a52Var = this.d;
        if (i == 8) {
            a52Var.T0(!a52Var.k1, true);
            this.B1.a(!a52Var.k1, true);
            v4b v4bVar = a52Var.k2;
            if (v4bVar != null) {
                v4bVar.x(true);
            }
            t7 t7Var = a52Var.t2;
            if (t7Var != null) {
                t7Var.p();
                return;
            }
            return;
        }
        if ((i == 0 || i == 1) && a52Var.Z2 > 0 && W1.size() > 1 && (g0 = a52Var.g0()) != null && !hh2.N(g0) && g0.slowmode_enabled) {
            el.L(getContext(), xo6.M0(2131744834, null), xo6.M0(2131744826, null), null, null, this.c).o();
            return;
        }
        h8c h8cVar = this.c;
        HashMap hashMap = V1;
        final byte b = 0;
        if (i == 0) {
            fi7 fi7Var = a52Var.O2;
            org.telegram.ui.ActionBar.e eVar = a52Var.n1;
            if (fi7Var == null && (eVar instanceof yx1) && ((yx1) eVar).b8()) {
                el.I(getContext(), ((yx1) eVar).a(), new l82(this, b), h8cVar);
                return;
            } else {
                el.X(a52Var.Q2, a52Var.j0(), a52Var.e0() + hashMap.size(), new kyc(this) { // from class: m82
                    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                    {
                        this.b = this;
                    }

                    @Override // kyc
                    public final void a(Object obj) {
                        byte b2 = b;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                        Long l = (Long) obj;
                        switch (b2) {
                            case 0:
                                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                                a52 a52Var2 = chatAttachAlertPhotoLayout.d;
                                a52Var2.C();
                                a52Var2.g3.J0(7, false, true, 0, 0, 0L, a52Var2.w0(), false, l.longValue());
                                break;
                            default:
                                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                                a52 a52Var3 = chatAttachAlertPhotoLayout.d;
                                a52Var3.C();
                                a52Var3.g3.J0(4, true, true, 0, 0, 0L, a52Var3.w0(), false, l.longValue());
                                break;
                        }
                    }
                });
                return;
            }
        }
        if (i == 1) {
            fi7 fi7Var2 = a52Var.O2;
            org.telegram.ui.ActionBar.e eVar2 = a52Var.n1;
            if (fi7Var2 == null && (eVar2 instanceof yx1) && ((yx1) eVar2).b8()) {
                el.I(getContext(), ((yx1) eVar2).a(), new l82(this, c4 == true ? 1 : 0), h8cVar);
                return;
            }
            int i2 = a52Var.Q2;
            long j0 = a52Var.j0();
            int e0 = a52Var.e0() + hashMap.size();
            final char c5 = c3 == true ? 1 : 0;
            el.X(i2, j0, e0, new kyc(this) { // from class: m82
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // kyc
                public final void a(Object obj) {
                    byte b2 = c5;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    Long l = (Long) obj;
                    switch (b2) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.T1;
                            a52 a52Var2 = chatAttachAlertPhotoLayout.d;
                            a52Var2.C();
                            a52Var2.g3.J0(7, false, true, 0, 0, 0L, a52Var2.w0(), false, l.longValue());
                            break;
                        default:
                            boolean z4 = ChatAttachAlertPhotoLayout.T1;
                            a52 a52Var3 = chatAttachAlertPhotoLayout.d;
                            a52Var3.C();
                            a52Var3.g3.J0(4, true, true, 0, 0, 0L, a52Var3.w0(), false, l.longValue());
                            break;
                    }
                }
            });
            return;
        }
        n92 n92Var = this.V;
        x82 x82Var = this.T;
        if (i == 3) {
            v92 v92Var = a52Var.z1;
            if (v92Var != null) {
                v92Var.g0();
            }
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((a27) ((Map.Entry) it.next()).getValue()).M) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            final boolean z3 = !z2;
            cn.h3(new Runnable(this) { // from class: n82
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
                            a52 a52Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.w1;
                            c8Var.setText(xo6.M0(z4 ? 2131751353 : 2131751077, null));
                            if (!z4) {
                                c8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                a52Var2.t2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    a52Var2.t2.S(6);
                                    break;
                                }
                            } else {
                                c8Var.setIcon(R.drawable.msg_spoiler_off);
                                a52Var2.t2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    a52Var2.t2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.y1;
                            c8Var2.setText(xo6.M0(z4 ? 2131745173 : 2131745174, null));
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
                if (entry.getValue() instanceof a27) {
                    a27 a27Var = (a27) entry.getValue();
                    a27Var.M = z3;
                    a27Var.R = false;
                    arrayList.add(Integer.valueOf(a27Var.C));
                }
            }
            x82Var.P(new o82(b, arrayList, z3));
            if (a52Var.K1 != this) {
                n92Var.f();
            }
            v92 v92Var2 = a52Var.z1;
            if (v92Var2 != null) {
                v92Var2.P.invalidate();
                return;
            }
            return;
        }
        if (i == 2) {
            v92 v92Var3 = a52Var.z1;
            if (v92Var3 != null) {
                v92Var3.g0();
            }
            Iterator it2 = hashMap.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((a27) ((Map.Entry) it2.next()).getValue()).c()) {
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
            cn.h3(new Runnable(this) { // from class: n82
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
                            a52 a52Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.w1;
                            c8Var.setText(xo6.M0(z42 ? 2131751353 : 2131751077, null));
                            if (!z42) {
                                c8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                a52Var2.t2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    a52Var2.t2.S(6);
                                    break;
                                }
                            } else {
                                c8Var.setIcon(R.drawable.msg_spoiler_off);
                                a52Var2.t2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    a52Var2.t2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.y1;
                            c8Var2.setText(xo6.M0(z42 ? 2131745173 : 2131745174, null));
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
                if (entry2.getValue() instanceof a27) {
                    a27 a27Var2 = (a27) entry2.getValue();
                    a27Var2.z = Boolean.valueOf(z4);
                    a27Var2.R = false;
                    arrayList2.add(Integer.valueOf(a27Var2.C));
                }
            }
            x82Var.P(new o82(c == true ? 1 : 0, arrayList2, z4));
            if (a52Var.K1 != this) {
                n92Var.f();
            }
            v92 v92Var4 = a52Var.z1;
            if (v92Var4 != null) {
                v92Var4.P.invalidate();
                return;
            }
            return;
        }
        if (i != 4) {
            if (i == 7) {
                a52Var.s1(a52Var.K1 != a52Var.z1);
                return;
            }
            if (i == 9) {
                djb.s1(getContext(), getStarsPrice(), true, new c(this, (byte) 28), this.c);
                return;
            }
            if (i >= 10) {
                gi5 gi5Var = this.d1;
                if (gi5Var != null) {
                    gi5Var.c();
                }
                r25 r25Var = (r25) this.q1.get(i - 10);
                this.o1 = r25Var;
                r25 r25Var2 = this.p1;
                TextView textView = this.R;
                if (r25Var == r25Var2) {
                    textView.setText(xo6.M0(2131752162, null));
                } else {
                    textView.setText(r25Var.c);
                }
                a52Var.E(true);
                n92Var.f();
                this.P.f();
                this.U.g1(0, -(x82Var.getPaddingTop() - getTopScrollOffset()));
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
                byte b2 = a52Var.c2;
                org.telegram.ui.ActionBar.e eVar3 = a52Var.n1;
                if (b2 != 0) {
                    eVar3.startActivityForResult(createChooser, 14);
                } else {
                    eVar3.startActivityForResult(createChooser, 1);
                }
            } else {
                Intent intent3 = new Intent("android.intent.action.PICK");
                intent3.setType("image/*");
                byte b3 = a52Var.c2;
                org.telegram.ui.ActionBar.e eVar4 = a52Var.n1;
                if (b3 != 0) {
                    eVar4.startActivityForResult(intent3, 14);
                } else {
                    eVar4.startActivityForResult(intent3, 1);
                }
            }
            a52Var.V(true);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void J0() {
        try {
            if (this.h0 != null) {
                CameraController.getInstance().stopPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // o42
    public final void K() {
        a52 a52Var = this.d;
        k0(a52Var != null && (a52Var.n1 instanceof yx1));
    }

    public final void K0() {
        if (this.d.Z0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.k0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(m93.f).start();
        }
        ViewPropertyAnimator duration = this.G0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        m93 m93Var = m93.f;
        duration.setInterpolator(m93Var).start();
        this.F0.animate().alpha(1.0f).setDuration(150L).setInterpolator(m93Var).start();
        cn.V3(this.j0, false);
        cn.r(this.w0);
        this.w0 = null;
        cn.O3(cn.X(getContext()));
    }

    @Override // o42
    public final void L() {
        gi5 gi5Var = this.d1;
        if (gi5Var != null) {
            gi5Var.c();
        }
        ShutterButton shutterButton = this.z0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.l1;
        i92 i92Var = this.h0;
        n3b n3bVar = n3b.a;
        n3b n3bVar2 = n3b.b;
        if (z) {
            if (i92Var != null && shutterButton.getState() == n3bVar2) {
                shutterButton.a(n3bVar);
            }
            this.l1 = false;
            return;
        }
        if (i92Var != null && shutterButton.getState() == n3bVar2) {
            K0();
            CameraController.getInstance().stopVideoRecording(this.h0.getCameraSession(), false);
            shutterButton.a(n3bVar);
        }
        if (this.q0) {
            q0(false);
        }
        A0(true);
    }

    public final void L0() {
        try {
            k0(false);
            if (this.h0 != null) {
                CameraController.getInstance().startPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e9, code lost:
    
        if (r2.getPaddingRight() == r0) goto L42;
     */
    @Override // o42
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M(int i, int i2) {
        this.m1 = true;
        if (C0() && (i != this.g1 || i2 != this.h1)) {
            this.d1.c();
        }
        this.g1 = i;
        this.h1 = i2;
        int i3 = this.a1;
        boolean C0 = C0();
        byte b = 3;
        a52 a52Var = this.d;
        if (!C0) {
            this.a1 = Math.max(2, Math.min(6, ((a52Var.m() || a52Var.o()) ? 4 : 3) + pq7.f1().getInt("attachGridColumnsChange", 0)));
        }
        this.S1 = cn.M(48.0f) + a52Var.W.e;
        x82 x82Var = this.T;
        ((FrameLayout.LayoutParams) x82Var.getLayoutParams()).topMargin = -this.S1;
        int M = cn.M(2.0f);
        int i4 = this.a1;
        int s0 = s0(i4);
        w42 w42Var = this.b1;
        w42Var.b(i, M, i4, s0);
        this.Z0 = w42Var.c;
        if (i3 != this.a1) {
            cn.g3(new k82(this, b));
        }
        this.U.x1(this.a1);
        int N0 = a52Var.N0();
        int y0 = y0(this.a1, this.Z0, i2);
        if (this.b0 != y0 && !C0()) {
            this.b0 = y0;
            this.V.f();
        }
        int M2 = (((a52Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) + N0) - cn.M(52.0f)) + this.S1;
        if (M2 < 0) {
            M2 = 0;
        }
        int i5 = w42Var.d;
        int i6 = w42Var.e;
        if (x82Var.getPaddingTop() == M2) {
            if (x82Var.getPaddingBottom() == cn.M(48.0f) + this.f) {
                if (x82Var.getPaddingLeft() == i5) {
                }
            }
        }
        x82Var.setPadding(i5, M2, i6, cn.M(48.0f) + this.f);
        this.R.setTextSize(17.0f);
        this.m1 = false;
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

    @Override // o42
    public final void N() {
        a52 a52Var = this.d;
        if (!a52Var.isShowing() || a52Var.Q || PhotoViewer.r0().W0()) {
            return;
        }
        k0(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
    
        if (((yx1) r2).B() == false) goto L45;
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
    @Override // o42
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O(int i) {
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
        a52 a52Var = this.d;
        if (i > 1) {
            fi7 fi7Var = a52Var.O2;
            t7 t7Var = a52Var.t2;
            if (fi7Var == null) {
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
                        a52Var.t2.u(4);
                    }
                    c8 c8Var = this.x1;
                    if (i <= 1) {
                        a52Var.t2.S(5);
                        a52Var.t2.S(7);
                        c8Var.setText(xo6.M0(2131745188, null));
                    } else {
                        a52Var.t2.u(5);
                        a52Var.t2.u(7);
                        if (i != 0) {
                            c8Var.setText(xo6.M0(2131745189, null));
                        }
                    }
                    if (i > 0 && getStarsPrice() <= 0) {
                        if (a52Var != null) {
                            org.telegram.ui.ActionBar.e eVar2 = a52Var.n1;
                            if (eVar2 instanceof yx1) {
                            }
                        }
                        z3 = true;
                        if (i > 0 || a52Var == null) {
                            j = 0;
                        } else {
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var.s1;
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
                                                CharSequence charSequence = ((a27) selectedPhotos.get(selectedPhotosOrder.get(i6))).a;
                                                String charSequence2 = charSequence == null ? "" : charSequence.toString();
                                                if (a52Var.i0() != null && TextUtils.isEmpty(charSequence2) && i5 == 0) {
                                                    charSequence2 = a52Var.i0().getText().toString();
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
                                    if (z6 && (a52Var.n1 instanceof yx1)) {
                                        z4 = true;
                                        if (i > 0 && a52Var != null) {
                                            eVar = a52Var.n1;
                                            if ((eVar instanceof yx1) && hh2.V(((yx1) eVar).e) && (chatFull = ((yx1) eVar).x8) != null && chatFull.paid_media_allowed) {
                                                z5 = true;
                                                if (z3) {
                                                    String M0 = xo6.M0(2131751077, null);
                                                    c8 c8Var2 = this.w1;
                                                    c8Var2.setText(M0);
                                                    c8Var2.setAnimatedIcon(R.raw.photo_spoiler);
                                                    a52Var.t2.u(3);
                                                } else if (a52Var != null) {
                                                    a52Var.t2.S(3);
                                                }
                                                if (a52Var != null) {
                                                    t7 t7Var2 = a52Var.t2;
                                                    if (getSelectedPhotosCount() == i) {
                                                        int selectedPhotosHighQualityCount = getSelectedPhotosHighQualityCount();
                                                        c8 c8Var3 = this.y1;
                                                        if (selectedPhotosHighQualityCount > 0) {
                                                            c8Var3.setText(xo6.M0(2131745173, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_sd);
                                                        } else {
                                                            c8Var3.setText(xo6.M0(2131745174, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_hd);
                                                        }
                                                        t7Var2.S(2);
                                                    } else {
                                                        t7Var2.u(2);
                                                    }
                                                }
                                                fj7 fj7Var = this.B1;
                                                if (z4) {
                                                    fj7Var.setVisibility(8);
                                                } else {
                                                    fj7Var.setVisibility(0);
                                                }
                                                if ((!z3 || z4) && (z2 || z)) {
                                                    a52Var.t2.S(6);
                                                } else {
                                                    a52Var.t2.u(6);
                                                }
                                                if (z5) {
                                                    a52Var.t2.u(9);
                                                    return;
                                                }
                                                c8 c8Var4 = this.z1;
                                                if (c8Var4 != null) {
                                                    long starsPrice = getStarsPrice();
                                                    if (starsPrice > j) {
                                                        c8Var4.setText(xo6.M0(2131747290, null));
                                                        c8Var4.setSubtext(xo6.G((int) starsPrice, "Stars", new Object[0]));
                                                    } else {
                                                        c8Var4.setText(xo6.M0(2131747292, null));
                                                        c8Var4.setSubtext(null);
                                                    }
                                                }
                                                this.T.P(new i82(b));
                                                a52Var.t2.S(9);
                                                return;
                                            }
                                        }
                                        z5 = false;
                                        if (z3) {
                                        }
                                        if (a52Var != null) {
                                        }
                                        fj7 fj7Var2 = this.B1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        a52Var.t2.S(6);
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
                                    eVar = a52Var.n1;
                                    if (eVar instanceof yx1) {
                                        z5 = true;
                                        if (z3) {
                                        }
                                        if (a52Var != null) {
                                        }
                                        fj7 fj7Var22 = this.B1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        a52Var.t2.S(6);
                                        if (z5) {
                                        }
                                    }
                                }
                                z5 = false;
                                if (z3) {
                                }
                                if (a52Var != null) {
                                }
                                fj7 fj7Var222 = this.B1;
                                if (z4) {
                                }
                                if (z3) {
                                }
                                a52Var.t2.S(6);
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
                        if (a52Var != null) {
                        }
                        fj7 fj7Var2222 = this.B1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        a52Var.t2.S(6);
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
                    if (a52Var != null) {
                    }
                    fj7 fj7Var22222 = this.B1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    a52Var.t2.S(6);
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
                        if (a52Var != null) {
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
                        if (a52Var != null) {
                        }
                        fj7 fj7Var222222 = this.B1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        a52Var.t2.S(6);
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
                    if (a52Var != null) {
                    }
                    fj7 fj7Var2222222 = this.B1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    a52Var.t2.S(6);
                    if (z5) {
                    }
                }
            }
        }
        t7 t7Var3 = a52Var.t2;
        t7 t7Var4 = a52Var.t2;
        t7Var3.u(0);
        if (i == 0) {
            t7Var4.S(4);
            t7Var4.u(1);
        } else if (this.O0 && getStarsPrice() <= 0 && a52Var.O2 == null) {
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
            if (a52Var != null) {
            }
            fj7 fj7Var22222222 = this.B1;
            if (z4) {
            }
            if (z3) {
            }
            a52Var.t2.S(6);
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
        if (a52Var != null) {
        }
        fj7 fj7Var222222222 = this.B1;
        if (z4) {
        }
        if (z3) {
        }
        a52Var.t2.S(6);
        if (z5) {
        }
    }

    public final void O0(int i, final boolean z) {
        PhotoViewer r0 = PhotoViewer.r0();
        if (i == -1) {
            i = r0.R4;
        }
        AbstractList abstractList = r0.j7;
        if (abstractList == null || abstractList.isEmpty() || i >= abstractList.size() || !(abstractList.get(i) instanceof a27) || !((a27) abstractList.get(i)).M) {
            return;
        }
        final a27 a27Var = (a27) abstractList.get(i);
        this.T.P(new oy2() { // from class: r82
            @Override // oy2
            public final void accept(Object obj) {
                View view = (View) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof yo8) {
                    yo8 yo8Var = (yo8) view;
                    if (yo8Var.getPhotoEntry() == a27Var) {
                        yo8Var.g(z, Float.valueOf(250.0f));
                        yo8Var.j(ChatAttachAlertPhotoLayout.this.getStarsPrice(), ChatAttachAlertPhotoLayout.V1.size() > 1);
                    }
                }
            }
        });
    }

    @Override // o42
    public final boolean P(int i) {
        if (!this.q0) {
            return false;
        }
        if (i != 24 && i != 25 && i != 79 && i != 85) {
            return false;
        }
        ((v82) this.z0.getDelegate()).a();
        return true;
    }

    public final boolean P0() {
        if (this.N0) {
            return true;
        }
        a52 a52Var = this.d;
        if (a52Var.J0) {
            return false;
        }
        return (a52Var.n1 instanceof yx1) || a52Var.f2 || a52Var.c2 == 2;
    }

    public final void Q0(ke0 ke0Var, TLRPC.VideoSize videoSize, long j) {
        a52 a52Var = this.d;
        ie0 ie0Var = new ie0(a52Var.Y0, a52Var.U0);
        k06 k06Var = a52Var.U0;
        ie0Var.T = k06Var == null || k06Var.c != 2;
        a52Var.n1.presentFragment(ie0Var);
        if (ke0Var != null) {
            ie0Var.z0(ke0Var);
        }
        if (videoSize != null) {
            ie0Var.A0(videoSize);
        }
        if (j != 0) {
            ie0Var.y0(j);
        }
        ie0Var.L = new g31((Object) this, (Object) ie0Var, (byte) 25);
    }

    public final void R0() {
        a52 a52Var = this.d;
        if (!a52Var.j3 && this.K0 && CameraView.isCameraAllowed()) {
            if (this.h0 == null) {
                boolean z = !ol6.e(360928);
                Context context = getContext();
                Boolean bool = this.D0;
                i92 i92Var = new i92(this, context, bool != null ? bool.booleanValue() : a52Var.b3, z);
                this.h0 = i92Var;
                org.telegram.ui.ActionBar.e eVar = a52Var.n1;
                i92Var.setRecordFile(cn.t0((eVar instanceof yx1) && ((yx1) eVar).B()));
                this.h0.setFocusable(true);
                this.h0.setFpsLimit(30);
                this.h0.setOutlineProvider(new co0(this, (byte) 4));
                this.h0.setClipToOutline(true);
                this.h0.setContentDescription(xo6.M0(2131754847, null));
                l00 l00Var = a52Var.b;
                i92 i92Var2 = this.h0;
                int indexOfChild = l00Var.indexOfChild(a52Var.d) + 1;
                int i = this.Z0;
                l00Var.addView(i92Var2, indexOfChild, new FrameLayout.LayoutParams(i, i));
                this.h0.setDelegate(new b92(this));
                this.h0.setAlpha(this.K0 ? 1.0f : 0.2f);
                this.h0.setEnabled(this.K0);
                if (this.f0) {
                    this.h0.setVisibility(8);
                }
                if (!this.q0) {
                    l0();
                }
                x82 x82Var = this.T;
                if (x82Var != null) {
                    x82Var.invalidate();
                }
                invalidate();
            }
            urd urdVar = this.A0;
            if (urdVar != null) {
                urdVar.b(false, 0.0f);
                this.Q0 = 0.0f;
            }
            if (this.q0) {
                return;
            }
            this.h0.setTranslationX(this.m0[0]);
        }
    }

    public final void S0(boolean z) {
        urd urdVar = this.A0;
        byte b = 1;
        if (urdVar.getTag() != null && z) {
            Runnable runnable = this.C0;
            if (runnable != null) {
                cn.r(runnable);
            }
            k82 k82Var = new k82(this, b);
            this.C0 = k82Var;
            cn.h3(k82Var, 2000L);
            return;
        }
        if (urdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.B0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            urdVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.B0 = animatorSet2;
            animatorSet2.setDuration(180L);
            this.B0.playTogether(ObjectAnimator.ofFloat(urdVar, (Property<urd, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.B0.addListener(new w82(this, b));
            this.B0.start();
            if (z) {
                k82 k82Var2 = new k82(this, (byte) 2);
                this.C0 = k82Var2;
                cn.h3(k82Var2, 2000L);
            }
        }
    }

    @Override // o42
    public final void T(o42 o42Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.R1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.Q.setVisibility(0);
        boolean z = o42Var instanceof v92;
        TextView textView = this.R;
        if (z) {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(m93.j);
            this.R1 = interpolator;
            interpolator.start();
        } else {
            p0();
            textView.setAlpha(1.0f);
        }
        a52 a52Var = this.d;
        a52Var.j2.setTitle("");
        a52Var.E(true);
        if (!z) {
            this.U.g1(0, 0);
        }
        l0();
        L0();
    }

    public final void T0() {
        eo9 eo9Var;
        x82 x82Var = this.T;
        if (x82Var.getScrollState() != 0 || x82Var.isLayoutRequested()) {
            return;
        }
        a52 a52Var = this.d;
        int p0 = a52Var.p0();
        int i = a52Var.s;
        if (((a52Var.i3.b[0] - i) - p0) + i >= a52Var.N0() || (eo9Var = (eo9) x82Var.N(0)) == null) {
            return;
        }
        View view = eo9Var.a;
        if (view.getTop() > getTopScrollOffset()) {
            x82Var.C0(0, view.getTop() - getTopScrollOffset(), null);
        }
    }

    @Override // o42
    public final void U() {
        this.f0 = false;
        i92 i92Var = this.h0;
        if (i92Var != null) {
            i92Var.setVisibility(0);
        }
        if (this.J0) {
            this.J0 = false;
            k0(true);
        }
    }

    public final void U0() {
        List list;
        c92 c92Var = this.Q;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c92Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.K0) {
            if (this.r1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean P0 = P0();
                t35 t35Var = this.r1;
                list = P0 ? t35Var.h : t35Var.i;
            }
            ArrayList arrayList = new ArrayList(list);
            this.q1 = arrayList;
            Collections.sort(arrayList, new i21(list, (byte) 2));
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
                r25 r25Var = (r25) this.q1.get(i);
                xd xdVar = new xd(getContext(), Y1.B(r25Var.d), r25Var.c, r25Var.e.length, this.c);
                c92Var.getPopupLayout().addView(xdVar);
                xdVar.setOnClickListener(new v0(this, i + 10, (byte) 4));
            }
        }
        this.d.E(true);
    }

    @Override // o42
    public final void V() {
        this.T.E0(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(View view, float f) {
        if (view instanceof di5) {
            if (!C0()) {
                ((di5) view).a(1.0f, f);
            } else if (view.getWidth() > 0) {
                ((di5) view).a(this.d1.c.B / view.getWidth(), f);
            }
        }
    }

    public final void W0() {
        float r0 = r0();
        x82 x82Var = this.T;
        int childCount = x82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            V0(x82Var.getChildAt(i), r0);
        }
    }

    public final void X0() {
        x82 x82Var = this.T;
        if (x82Var != null) {
            for (int i = 0; i < x82Var.getChildCount(); i++) {
                View childAt = x82Var.getChildAt(i);
                if (childAt instanceof yo8) {
                    ((yo8) childAt).a.invalidate();
                }
            }
        }
    }

    public final void Y0() {
        ArrayList arrayList;
        if (this.d.n1 instanceof yx1) {
            x82 x82Var = this.T;
            int childCount = x82Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = W1;
                if (i >= childCount) {
                    break;
                }
                View childAt = x82Var.getChildAt(i);
                if (childAt instanceof yo8) {
                    yo8 yo8Var = (yo8) childAt;
                    a27 x0 = x0(((Integer) yo8Var.getTag()).intValue());
                    if (x0 != null) {
                        yo8Var.setNum(arrayList.indexOf(Integer.valueOf(x0.C)));
                    }
                }
                i++;
            }
            x82 x82Var2 = this.N;
            int childCount2 = x82Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = x82Var2.getChildAt(i2);
                if (childAt2 instanceof yo8) {
                    yo8 yo8Var2 = (yo8) childAt2;
                    a27 x02 = x0(((Integer) yo8Var2.getTag()).intValue());
                    if (x02 != null) {
                        yo8Var2.setNum(arrayList.indexOf(Integer.valueOf(x02.C)));
                    }
                }
            }
        }
    }

    public final void Z0() {
        ArrayList arrayList;
        n92 n92Var;
        HashMap hashMap;
        a52 a52Var = this.d;
        org.telegram.ui.ActionBar.e eVar = a52Var.n1;
        org.telegram.ui.ActionBar.e eVar2 = a52Var.n1;
        if (eVar instanceof yx1) {
            x82 x82Var = this.T;
            int childCount = x82Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = W1;
                n92Var = this.V;
                hashMap = V1;
                if (i >= childCount) {
                    break;
                }
                View childAt = x82Var.getChildAt(i);
                if (childAt instanceof yo8) {
                    yo8 yo8Var = (yo8) childAt;
                    int U = RecyclerView.U(childAt);
                    if (n92Var.f && U > this.a1) {
                        U--;
                    }
                    if (n92Var.d && this.o1 == this.p1) {
                        U--;
                    }
                    a27 x0 = x0(U);
                    yo8Var.setHasSpoiler(x0 != null && x0.M);
                    yo8Var.setHighQuality(x0 != null && x0.c());
                    if ((eVar2 instanceof yx1) && a52Var.a3) {
                        yo8Var.e(x0 != null ? arrayList.indexOf(Integer.valueOf(x0.C)) : -1, x0 != null && hashMap.containsKey(Integer.valueOf(x0.C)), true);
                    } else {
                        yo8Var.e(-1, x0 != null && hashMap.containsKey(Integer.valueOf(x0.C)), true);
                    }
                }
                i++;
            }
            x82 x82Var2 = this.N;
            int childCount2 = x82Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = x82Var2.getChildAt(i2);
                if (childAt2 instanceof yo8) {
                    yo8 yo8Var2 = (yo8) childAt2;
                    int U2 = RecyclerView.U(childAt2);
                    if (n92Var.f && U2 > this.a1) {
                        U2--;
                    }
                    if (n92Var.d && this.o1 == this.p1) {
                        U2--;
                    }
                    a27 x02 = x0(U2);
                    yo8Var2.setHasSpoiler(x02 != null && x02.M);
                    yo8Var2.setHighQuality(x02 != null && x02.c());
                    if ((eVar2 instanceof yx1) && a52Var.a3) {
                        yo8Var2.e(x02 != null ? arrayList.indexOf(Integer.valueOf(x02.C)) : -1, x02 != null && hashMap.containsKey(Integer.valueOf(x02.C)), true);
                    } else {
                        yo8Var2.e(-1, x02 != null && hashMap.containsKey(Integer.valueOf(x02.C)), true);
                    }
                }
            }
        }
    }

    public final void a1(boolean z) {
        TextView textView = this.E0;
        if (textView != null) {
            a52 a52Var = this.d;
            byte b = a52Var.c2;
            a01 a01Var = a52Var.y2;
            if (b != 0 || a52Var.f2 || a52Var.L0) {
                return;
            }
            HashMap hashMap = V1;
            Iterator it = hashMap.entrySet().iterator();
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                if (((a27) ((Map.Entry) it.next()).getValue()).b) {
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
                textView.setText(xo6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    a01Var.setText(xo6.G(max, "PhotosSelected", new Object[0]));
                }
            } else if (z3) {
                textView.setText(xo6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    a01Var.setText(xo6.G(max, "MediaSelected", new Object[0]));
                }
            } else {
                textView.setText(xo6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    a01Var.setText(xo6.G(max, "VideosSelected", new Object[0]));
                }
            }
            a52Var.Q0 = max > 1;
            a52Var.E(true);
            this.e0 = max;
        }
    }

    @Override // o42
    public final void b0(js jsVar) {
        jsVar.d(this.s0 || this.q0 || !this.V.e || this.j1 || this.k1);
        i92 i92Var = this.h0;
        jsVar.d((i92Var == null || !i92Var.isInited() || this.f0) ? false : true);
        jsVar.d(this.h0 != null);
    }

    public final int b1(View view) {
        vp9 W;
        n92 n92Var;
        int Q;
        if (!(view.getLayoutParams() instanceof hp9) || (W = this.T.W(view)) == null) {
            return TLObject.FLAG_31;
        }
        int i = W.f;
        if (i == 0) {
            int b = W.b();
            return (b == -1 || (Q = (n92Var = this.V).Q(b)) < 0 || Q >= n92Var.s - n92Var.r) ? TLObject.FLAG_31 : Q;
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

    @Override // o42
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
                if (obj3 instanceof a27) {
                    a27 clone = ((a27) obj3).clone();
                    CharSequence[] charSequenceArr = {editable};
                    clone.n = x57.e0(hwc.w0).Z(charSequenceArr, false, true);
                    clone.a = charSequenceArr[0];
                    obj = clone;
                } else {
                    boolean z = obj3 instanceof e27;
                    obj = obj3;
                    if (z) {
                        e27 clone2 = ((e27) obj3).clone();
                        CharSequence[] charSequenceArr2 = {editable};
                        clone2.n = x57.e0(hwc.w0).Z(charSequenceArr2, false, true);
                        clone2.I = charSequenceArr2[0];
                        obj = clone2;
                    }
                }
                hashMap.put(obj2, obj);
            }
            i++;
        }
    }

    @Override // o42
    public final boolean d() {
        return !this.q0;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.u4) {
            k0(false);
        }
    }

    @Override // o42
    public final boolean e() {
        Iterator it = V1.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof a27) {
                if (((a27) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof e27) && ((e27) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(a27 a27Var, int i) {
        Integer valueOf = Integer.valueOf(a27Var.C);
        HashMap hashMap = V1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = W1;
        if (containsKey) {
            a27Var.N = 0L;
            a27Var.M = false;
            a27Var.O = null;
            a27Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            a1(false);
            Y0();
            if (i >= 0) {
                a27Var.e();
                this.F1.X(i);
            }
            return indexOf;
        }
        a27Var.N = getStarsPrice();
        a27Var.M = getStarsPrice() > 0;
        a27Var.R = false;
        if (z0()) {
            a27Var.O = Boolean.valueOf(!i0());
        }
        a27Var.z = Boolean.valueOf(a27Var.c());
        boolean m0 = m0(true);
        hashMap.put(valueOf, a27Var);
        arrayList.add(valueOf);
        if (m0) {
            Z0();
            return -1;
        }
        a1(true);
        return -1;
    }

    @Override // o42
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, rectF, this.T, true);
        h(canvas, rectF, this.W, false);
    }

    public final void f0(float f) {
        ObjectAnimator objectAnimator = this.J1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        x82 x82Var = this.T;
        bo9 fastScroll = x82Var.getFastScroll();
        if (f > 0.0f) {
            fastScroll.setIsVisible(this.V.E(x82Var));
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<bo9, Float>) View.ALPHA, fastScroll.getAlpha(), f);
        this.J1 = ofFloat;
        ofFloat.setDuration(100L);
        this.J1.start();
    }

    public final void g0() {
        int i;
        i92 i92Var = this.h0;
        if (i92Var != null) {
            if (!this.q0) {
                i92Var.setTranslationX(this.m0[0]);
            }
            int i2 = this.Z0;
            int i3 = (i2 << 1) + this.b1.b;
            if (C0() && (i = this.d1.c.d[2]) > i2) {
                i3 = s0(2) + (i << 1);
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
            cn.g3(new c12(this, layoutParams, (byte) 21));
        }
    }

    public List<Object> getAllPhotosArray() {
        r25 r25Var = this.o1;
        ArrayList arrayList = U1;
        return r25Var != null ? new j35(arrayList, this.o1.e, Y1) : !arrayList.isEmpty() ? arrayList : new ArrayList(0);
    }

    @Override // o42
    public int getButtonsHideOffset() {
        return this.d.N0() + super.getButtonsHideOffset();
    }

    public float getCameraOpenProgress() {
        return this.t0;
    }

    @Override // o42
    public int getCurrentItemTop() {
        if (C0()) {
            return this.Q1;
        }
        x82 x82Var = this.T;
        int childCount = x82Var.getChildCount();
        ca4 ca4Var = this.W;
        if (childCount <= 0) {
            int paddingTop = x82Var.getPaddingTop();
            this.Q1 = paddingTop;
            x82Var.setTopGlowOffset(paddingTop);
            ca4Var.setTranslationY(0.0f);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = x82Var.getChildAt(0);
        eo9 eo9Var = (eo9) x82Var.J(childAt);
        int top = childAt.getTop() - this.S1;
        int M = cn.M(7.0f);
        if (top < cn.M(7.0f) || eo9Var == null || eo9Var.b() != 0) {
            top = M;
        }
        ca4Var.setTranslationY(x82Var.getTranslationY() + ((((getMeasuredHeight() - top) - cn.M(50.0f)) - ca4Var.getMeasuredHeight()) / 2.0f) + top);
        x82Var.setTopGlowOffset(top);
        this.Q1 = top;
        return top;
    }

    @Override // o42
    public int getFirstOffset() {
        return cn.M(56.0f) + getListTopPadding();
    }

    @Override // o42
    public v42 getHeaderSpec() {
        v42 headerSpec = super.getHeaderSpec();
        k82 k82Var = null;
        TextView textView = this.R;
        headerSpec.a = textView != null ? textView.getText() : null;
        ArrayList arrayList = this.q1;
        if (arrayList != null && !arrayList.isEmpty()) {
            k82Var = this.I1;
        }
        headerSpec.b = k82Var;
        this.d.b0(headerSpec, false);
        return headerSpec;
    }

    @Override // o42
    public int getListTopPadding() {
        return this.T.getPaddingTop();
    }

    @Override // o42
    public int getSelectedItemsCount() {
        return W1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return V1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof a27) {
                a27 a27Var = (a27) obj;
                if (!a27Var.b && a27Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof a27) {
                a27 a27Var = (a27) obj;
                if (a27Var.c() && !a27Var.b && a27Var.s == null) {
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
            return ((a27) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [int[], java.io.Serializable] */
    public final void h0() {
        u25 u25Var;
        int i;
        int i2;
        r25 r25Var;
        r25 r25Var2;
        if (this.s1 == null) {
            return;
        }
        if (PhotoViewer.r0().W0() && !MediaController.Q1) {
            cn.h3(this.t1, 500L);
            return;
        }
        t35 t35Var = this.s1;
        rp rpVar = null;
        this.s1 = null;
        r25 r25Var3 = this.o1;
        boolean z = r25Var3 == this.p1;
        n92 n92Var = this.V;
        Object[] P = n92Var.P();
        w52 w52Var = this.U;
        int K0 = w52Var.K0();
        View m = K0 != -1 ? w52Var.m(K0) : null;
        x82 x82Var = this.T;
        if (m != null) {
            i = gp9.y(m) - x82Var.getPaddingTop();
            if (K0 < P.length) {
                Object obj = P[K0];
                if ((obj instanceof u25) && (r25Var2 = this.o1) != null) {
                    u25[] u25VarArr = r25Var2.e;
                    if (u25VarArr.length > 0 && obj != u25VarArr[0]) {
                        u25Var = (u25) obj;
                    }
                }
            }
            u25Var = null;
        } else {
            u25Var = null;
            i = 0;
            K0 = -1;
        }
        this.r1 = t35Var;
        Y1.E(t35Var, new b02((byte) 11));
        r25 r25Var4 = t35Var == null ? null : P0() ? t35Var.e : t35Var.f;
        this.p1 = r25Var4;
        r25 r25Var5 = this.o1;
        a52 a52Var = this.d;
        if (r25Var5 == null || z || (a52Var != null && a52Var.K0)) {
            this.o1 = r25Var4;
        } else {
            r25 d = t35Var.d(r25Var5);
            this.o1 = d != null ? d : this.p1;
            if (d == null) {
                this.R.setText(xo6.M0(2131752162, null));
            }
        }
        this.v1 = false;
        this.W.c();
        boolean z2 = r25Var3 != null && (r25Var = this.o1) != null && r25Var3.a == r25Var.a && r25Var3.b == r25Var.b;
        boolean z3 = x82Var.K && a52Var.isShowing() && a52Var.K1 == this;
        if (z2 && z3) {
            u25[] u25VarArr2 = r25Var3.e;
            u25[] u25VarArr3 = this.o1.e;
            s25 s25Var = new s25();
            s25Var.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= u25VarArr2.length && i4 >= u25VarArr3.length) {
                    break;
                }
                if (i3 < u25VarArr2.length && i4 < u25VarArr3.length) {
                    u25 u25Var2 = u25VarArr2[i3];
                    u25 u25Var3 = u25VarArr3[i4];
                    if (u25Var2 != u25Var3) {
                        int a = u25.a(u25Var2, u25Var3);
                        if (a == 0) {
                            if (!u25Var2.c(u25Var3)) {
                                s25Var.a(2, i4, 1);
                            }
                        } else if (a < 0) {
                            s25Var.a(0, i4, 1);
                            i3++;
                        } else {
                            s25Var.a(1, i4, 1);
                            i4++;
                        }
                    }
                    i3++;
                    i4++;
                } else if (i3 < u25VarArr2.length) {
                    s25Var.a(0, i4, u25VarArr2.length - i3);
                    i3 = u25VarArr2.length;
                } else {
                    s25Var.a(1, i4, u25VarArr3.length - i4);
                    i4 = u25VarArr3.length;
                }
            }
            rpVar = new rp(s25Var.a, s25Var.b, s25Var.c, (int[]) s25Var.e);
        }
        Object[] P2 = n92Var.P();
        if (rpVar == null || rpVar.d + rpVar.e > 300) {
            i2 = 0;
            n92Var.f();
        } else {
            i2 = 0;
            v28.a(new z82(P, P2), false).c(n92Var);
            n92Var.m(0, n92Var.b());
        }
        if (K0 != -1 && z2 && z3 && !C0()) {
            if (u25Var != null) {
                while (true) {
                    if (i2 >= P2.length) {
                        break;
                    }
                    Object obj2 = P2[i2];
                    if ((obj2 instanceof u25) && ((u25) obj2).d(u25Var)) {
                        K0 = i2;
                        break;
                    }
                    i2++;
                }
            }
            if (K0 < P2.length) {
                w52Var.g1(K0, i);
            }
        }
        this.P.f();
        U0();
    }

    @Override // o42
    public final void i() {
        boolean z = this.C1;
        int i = z ? l8c.Qg : l8c.d5;
        int i2 = l8c.W6;
        h8c h8cVar = this.c;
        this.W.setTextColor(l8c.u0(i2, h8cVar));
        int i3 = l8c.u5;
        x82 x82Var = this.T;
        n9c.H(x82Var, i3, h8cVar);
        x82Var.N(0);
        n9c.X(this.R, i, h8cVar);
        int u0 = l8c.u0(z ? l8c.Qg : l8c.y8, h8cVar);
        c92 c92Var = this.Q;
        c92Var.O(u0, false);
        c92Var.O(l8c.u0(z ? l8c.Qg : l8c.y8, h8cVar), true);
        c92Var.I(l8c.u0(z ? l8c.Sg : l8c.A8, h8cVar));
        l8c.B1(l8c.u0(i, h8cVar), this.S);
        int i4 = this.d.i4;
        int childCount = x82Var.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = x82Var.getChildAt(i5);
            if (childAt instanceof yo8) {
                ((yo8) childAt).setUnderColor(i4);
            }
        }
    }

    @Override // o42
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.W);
    }

    public final void k0(boolean z) {
        n92 n92Var;
        a52 a52Var = this.d;
        boolean z2 = a52Var.Z0;
        org.telegram.ui.ActionBar.e eVar = a52Var.n1;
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
        if (yxa.t0) {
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
                if (z || yxa.L0) {
                    CameraController.getInstance().initCamera(null);
                }
                z5 = CameraController.getInstance().isCameraInitied();
                this.i1 = z5;
            }
        } else {
            this.i1 = false;
        }
        if ((z3 != z5 || z4 != this.j1) && (n92Var = this.V) != null) {
            n92Var.f();
        }
        if (a52Var.Z0 || !a52Var.isShowing() || !this.i1 || a52Var.f.b == 0 || this.q0) {
            return;
        }
        R0();
    }

    public final void l0() {
        vp9 N;
        float[] fArr;
        if (PhotoViewer.D0() && PhotoViewer.r0().r5 != null && PhotoViewer.r0().r5.c0) {
            return;
        }
        i92 i92Var = this.h0;
        if (i92Var != null) {
            i92Var.invalidateOutline();
        }
        int i = this.a1 - 1;
        x82 x82Var = this.T;
        vp9 N2 = x82Var.N(i);
        if (N2 != null) {
            N2.a.invalidateOutline();
        }
        if ((!this.V.d || !this.i1 || this.o1 != this.p1) && (N = x82Var.N(0)) != null) {
            N.a.invalidateOutline();
        }
        i92 i92Var2 = this.h0;
        if (i92Var2 != null) {
            i92Var2.invalidate();
        }
        a52 a52Var = this.d;
        g92 g92Var = this.j0;
        if (g92Var != null) {
            ((ViewGroup.MarginLayoutParams) g92Var.getLayoutParams()).topMargin = cn.M(2.0f) + a52Var.W.c;
        }
        if (this.i1) {
            int childCount = x82Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.m0;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = x82Var.getChildAt(i2);
                if (!(childAt instanceof so8)) {
                    i2++;
                } else if (childAt.isAttachedToWindow()) {
                    float y = getY() + x82Var.getY() + childAt.getY();
                    float y2 = a52Var.d.getY() + y;
                    float x = (a52Var.d.getX() + (getX() + (x82Var.getX() + childAt.getX()))) - a52Var.W.b;
                    a52Var.S();
                    p00 p00Var = a52Var.i3;
                    float f = p00Var.F > 0.0f ? p00Var.E : p00Var.u;
                    pe1 pe1Var = a52Var.J4;
                    if (pe1Var != null && pe1Var.g()) {
                        f = Math.max(f, a52Var.J4.e() + a52Var.J4.getY());
                    }
                    float f2 = y < f ? f - y : 0.0f;
                    if (f2 != this.o0) {
                        this.o0 = f2;
                        i92 i92Var3 = this.h0;
                        if (i92Var3 != null) {
                            i92Var3.invalidateOutline();
                            this.h0.invalidate();
                        }
                    }
                    float f3 = p00Var.H > 0.0f ? p00Var.G : p00Var.e;
                    pe1 pe1Var2 = a52Var.J4;
                    if (pe1Var2 != null) {
                        f3 -= pe1Var2.d() - cn.M(6.0f);
                    }
                    float measuredHeight = childAt.getMeasuredHeight() + this.b1.b;
                    if (y + measuredHeight > f3) {
                        this.p0 = Math.min(-cn.M(5.0f), y - f3) + measuredHeight;
                    } else {
                        this.p0 = 0.0f;
                    }
                    fArr[0] = x;
                    fArr[1] = y2;
                    g0();
                    return;
                }
            }
            if (this.o0 != 0.0f) {
                this.o0 = 0.0f;
                i92 i92Var4 = this.h0;
                if (i92Var4 != null) {
                    i92Var4.invalidateOutline();
                    this.h0.invalidate();
                }
            }
            fArr[0] = cn.M(-400.0f);
            fArr[1] = 0.0f;
            g0();
        }
    }

    public final boolean m0(boolean z) {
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
                if (!(obj instanceof a27)) {
                    break;
                }
                e0((a27) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean n0(a27 a27Var) {
        boolean z = this.L0;
        h8c h8cVar = this.c;
        a52 a52Var = this.d;
        if (z || !a27Var.b) {
            if (this.M0 || a27Var.b) {
                return false;
            }
            if (!a52Var.K()) {
                xyb.v(null, 2131749198, new d61(a52Var.B2, h8cVar), null);
                return true;
            }
        } else if (!a52Var.K()) {
            xyb.v(null, 2131749194, new d61(a52Var.B2, h8cVar), null);
            return true;
        }
        return true;
    }

    public final void o0() {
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

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.n1 != i5) {
            this.n1 = i5;
            n92 n92Var = this.V;
            if (n92Var != null) {
                n92Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        l0();
    }

    public final void p0() {
        String M0 = xo6.M0(2131751077, null);
        c8 c8Var = this.w1;
        c8Var.setText(M0);
        c8Var.setAnimatedIcon(R.raw.photo_spoiler);
        this.d.t2.S(1);
        HashMap hashMap = V1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((a27) ((Map.Entry) it.next()).getValue()).e();
            }
            hashMap.clear();
            W1.clear();
        }
        ArrayList arrayList = U1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                a27 a27Var = (a27) arrayList.get(i);
                new File(a27Var.I).delete();
                if (a27Var.h != null) {
                    new File(a27Var.h).delete();
                }
                if (a27Var.c != null) {
                    new File(a27Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.V.f();
        this.P.f();
    }

    public final void q0(boolean z) {
        i92 i92Var;
        if (this.H0 || this.h0 == null) {
            return;
        }
        int i = this.Z0;
        int[] iArr = this.u0;
        iArr[1] = i;
        iArr[2] = (i << 1) + this.b1.b;
        Runnable runnable = this.C0;
        if (runnable != null) {
            cn.r(runnable);
            this.C0 = null;
        }
        cn.m3(this.d, ((double) cn.B(l8c.u0(l8c.U6, this.c))) > 0.721d);
        TextView textView = this.E0;
        x82 x82Var = this.N;
        me meVar = this.y0;
        x82 x82Var2 = this.T;
        ImageView[] imageViewArr = this.k0;
        urd urdVar = this.A0;
        if (z) {
            this.L1 = this.h0.getTranslationY();
            this.s0 = true;
            if (x82Var2 != null) {
                x82Var2.invalidate();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(meVar, (Property<me, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(urdVar, (Property<urd, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(x82Var, (Property<x82, Float>) property, 0.0f));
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
            animatorSet.setInterpolator(m93.f);
            animatorSet.addListener(new w82(this, (byte) 3));
            animatorSet.start();
        } else {
            this.K1 = false;
            setAlertKeepScreenOn(false);
            setCameraOpenProgress(0.0f);
            iArr[0] = 0;
            setCameraOpenProgress(0.0f);
            meVar.setAlpha(0.0f);
            meVar.setVisibility(8);
            urdVar.setAlpha(0.0f);
            urdVar.setTag(null);
            urdVar.setVisibility(8);
            x82Var.setAlpha(0.0f);
            textView.setAlpha(0.0f);
            x82Var.setVisibility(8);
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
            i92 i92Var2 = this.h0;
            if (i92Var2 != null) {
                i92Var2.setFpsLimit(30);
                this.h0.setSystemUiVisibility(1024);
            }
            if (x82Var2 != null) {
                x82Var2.invalidate();
            }
        }
        i92 i92Var3 = this.h0;
        if (i92Var3 != null) {
            i92Var3.setImportantForAccessibility(0);
        }
        x82Var2.setImportantForAccessibility(0);
        if (ol6.e(360928) || (i92Var = this.h0) == null) {
            return;
        }
        i92Var.showTexture(false, z);
    }

    @Override // o42
    public final int r() {
        return 1;
    }

    public final float r0() {
        if (!C0()) {
            return this.a1 >= 5 ? 0.85f : 1.0f;
        }
        ii5 ii5Var = this.d1.c;
        return cn.V1(ii5Var.v >= 5 ? 0.85f : 1.0f, ii5Var.w >= 5 ? 0.85f : 1.0f, ii5Var.G);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m1) {
            return;
        }
        super.requestLayout();
    }

    public final int s0(int i) {
        int i2 = this.g1;
        int M = cn.M(2.0f);
        int M2 = cn.M(2.0f);
        int max = Math.max(1, i);
        return Math.max(Math.min(1, M2), Math.min(M2, Math.round(Math.max(0, (Math.max(0, i2 - (Math.max(M, M2) << 1)) - ((max - 1) * M2)) / max) * 0.017857144f)));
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
        a52 a52Var = this.d;
        a52Var.getClass();
        l00 l00Var = a52Var.b;
        float width = l00Var.getWidth();
        float height = l00Var.getHeight();
        float[] fArr = this.m0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.L1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h0.getLayoutParams();
        float textureHeight = this.h0.getTextureHeight(f2, f3) / this.h0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.K1;
        i92 i92Var = this.h0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            i92Var.getTextureView().setScaleX(f10);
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
            i92Var.getTextureView().setScaleX(1.0f);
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
                a27 a27Var = (a27) ((Map.Entry) it.next()).getValue();
                a27Var.N = j;
                a27Var.M = j > 0;
                a27Var.R = false;
            }
        }
        O(getSelectedItemsCount());
        if (m0(false)) {
            Z0();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        a52 a52Var = this.d;
        if (a52Var.H == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            x82 x82Var = this.T;
            int childCount = x82Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = x82Var.getChildAt(i);
                if (childAt instanceof yo8) {
                    ((yo8) childAt).setMarkPulse(1.0f + f2);
                }
            }
        }
        super.setTranslationY(f);
        a52Var.d.invalidate();
        invalidate();
    }

    @Override // o42
    public final void t() {
        l0();
        invalidate();
    }

    public final float t0(View view) {
        a52 a52Var = this.d;
        p00 p00Var = a52Var.i3;
        return cn.V1(a52Var.d.getY() + (p00Var.H > 0.0f ? p00Var.G : p00Var.e), a52Var.b.getHeight(), this.t0) - view.getY();
    }

    @Override // o42
    public final void u() {
        l0();
        i92 i92Var = this.h0;
        if (i92Var != null) {
            i92Var.invalidateOutline();
            this.h0.invalidate();
        }
        invalidate();
    }

    public final float u0(View view) {
        a52 a52Var = this.d;
        p00 p00Var = a52Var.i3;
        return cn.V1(a52Var.d.getY() + (p00Var.F > 0.0f ? p00Var.E : p00Var.u), 0.0f, this.t0) - view.getY();
    }

    @Override // o42
    public final boolean v(MotionEvent motionEvent) {
        i92 i92Var;
        if (!this.s0) {
            if (this.q0 && motionEvent != null) {
                boolean z = this.V0;
                urd urdVar = this.A0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.T0;
                    urdVar.getHitRect(rect);
                    if (urdVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    x82 x82Var = this.N;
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
                                    float M = (hypot - this.P0) / cn.M(100.0f);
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
                                    urdVar.b(false, f);
                                    this.d.d.invalidate();
                                    this.h0.setZoom(this.Q0);
                                    S0(true);
                                    return true;
                                }
                            } else if (Math.abs(hypot - this.P0) >= cn.d1(false, 0.4f)) {
                                this.P0 = hypot;
                                this.S0 = true;
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f3 = y - this.U0;
                            if (this.W0) {
                                if (Math.abs(f3) > cn.d1(false, 0.4f)) {
                                    this.W0 = false;
                                    this.X0 = true;
                                    return true;
                                }
                            } else if (this.X0 && (i92Var = this.h0) != null) {
                                i92Var.setTranslationY(i92Var.getTranslationY() + f3);
                                this.U0 = y;
                                urdVar.setTag(null);
                                Runnable runnable = this.C0;
                                if (runnable != null) {
                                    cn.r(runnable);
                                    this.C0 = null;
                                }
                                if (meVar.getTag() == null) {
                                    meVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(meVar, (Property<me, Float>) property, 0.0f), ObjectAnimator.ofFloat(urdVar, (Property<urd, Float>) property, 0.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(x82Var, (Property<x82, Float>) property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(m93.f);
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
                            i92 i92Var2 = this.h0;
                            if (i92Var2 != null) {
                                if (Math.abs(i92Var2.getTranslationY()) > this.h0.getMeasuredHeight() / 6.0f) {
                                    q0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<i92, Float>) View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(meVar, (Property<me, Float>) property, 1.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(x82Var, (Property<x82, Float>) property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.x0);
                                animatorSet2.start();
                                meVar.setTag(null);
                                return true;
                            }
                        } else {
                            i92 i92Var3 = this.h0;
                            if (i92Var3 != null && !this.S0) {
                                i92Var3.getLocationOnScreen(this.n0);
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

    public final yo8 w0(int i) {
        x82 x82Var = this.T;
        int childCount = x82Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = x82Var.getChildAt(i2);
            if (childAt.getTop() < x82Var.getMeasuredHeight() - this.d.h0() && (childAt instanceof yo8)) {
                yo8 yo8Var = (yo8) childAt;
                if (yo8Var.getImageView().getTag() != null && ((Integer) yo8Var.getImageView().getTag()).intValue() == i) {
                    return yo8Var;
                }
            }
        }
        return null;
    }

    @Override // o42
    public final void x() {
        j38.e().n(this, j38.u4);
        x35.a().c(this.u1);
        cn.r(this.t1);
        this.s1 = null;
    }

    public final a27 x0(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = U1;
        int size = arrayList.size();
        if (i < size) {
            return (a27) arrayList.get(i);
        }
        int i2 = i - size;
        r25 r25Var = this.o1;
        if (r25Var == null) {
            return null;
        }
        u25[] u25VarArr = r25Var.e;
        if (i2 < u25VarArr.length) {
            return Y1.B(u25VarArr[i2]);
        }
        return null;
    }

    @Override // o42
    public final boolean y() {
        if (this.s0) {
            return true;
        }
        if (this.q0) {
            q0(true);
            return true;
        }
        gi5 gi5Var = this.d1;
        if (gi5Var != null) {
            gi5Var.c();
        }
        A0(true);
        return false;
    }

    public final int y0(int i, int i2, int i3) {
        int s0;
        if (this.k1) {
            s0 = cn.M(400.0f);
        } else {
            n92 n92Var = this.V;
            int b = n92Var.b() - 1;
            if (this.K0 && !this.k1 && n92Var.e && !this.j1) {
                int i4 = n92Var.s;
                b = i4 + (i4 <= i ? 0 : 1);
            }
            s0 = (s0(i) + i2) * ((int) Math.ceil(b / i));
        }
        boolean z = this.r;
        a52 a52Var = this.d;
        return Math.max(0, (((i3 - (z ? 0 : a52Var.W.c)) - this.f) - (cn.M(6.0f) + a52Var.N0())) - s0);
    }

    @Override // o42
    public final void z(int i) {
        A0((i == 0 || i == 2) ? false : true);
    }
}
