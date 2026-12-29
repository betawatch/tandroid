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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ChatAttachAlertPhotoLayout extends k22 implements ax7 {
    public static boolean T1;
    public static final ArrayList U1 = new ArrayList();
    public static final HashMap V1 = new HashMap();
    public static final ArrayList W1 = new ArrayList();
    public static int X1 = -1;
    public static final nk4 Y1 = new nk4((byte) 3);
    public final e5g A0;
    public final a8 A1;
    public AnimatorSet B0;
    public final bd7 B1;
    public Runnable C0;
    public final boolean C1;
    public Boolean D0;
    public final cp D1;
    public final TextView E0;
    public boolean E1;
    public final TextView F0;
    public final u62 F1;
    public final ImageView G0;
    public final ii G1;
    public boolean H0;
    public bw6 H1;
    public boolean I0;
    public final e62 I1;
    public boolean J0;
    public ObjectAnimator J1;
    public boolean K0;
    public boolean K1;
    public boolean L0;
    public float L1;
    public final boolean M;
    public boolean M0;
    public float M1;
    public final r62 N;
    public boolean N0;
    public float N1;
    public final lt O;
    public boolean O0;
    public float O1;
    public final h72 P;
    public float P0;
    public float P1;
    public final w62 Q;
    public float Q0;
    public int Q1;
    public final TextView R;
    public boolean R0;
    public ViewPropertyAnimator R1;
    public final Drawable S;
    public boolean S0;
    public int S1;
    public final r62 T;
    public final Rect T0;
    public final s32 U;
    public float U0;
    public final h72 V;
    public boolean V0;
    public final h64 W;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public int Z0;
    public final gi9 a0;
    public int a1;
    public int b0;
    public final s22 b1;
    public boolean c0;
    public int c1;
    public byte d0;
    public final vd5 d1;
    public int e0;
    public final zd5 e1;
    public boolean f0;
    public final s22 f1;
    public AnimatorSet g0;
    public int g1;
    public c72 h0;
    public int h1;
    public final d72 i0;
    public boolean i1;
    public final a72 j0;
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
    public my4 o1;
    public float p0;
    public my4 p1;
    public boolean q0;
    public ArrayList q1;
    public boolean r0;
    public oz4 r1;
    public boolean s0;
    public oz4 s1;
    public float t0;
    public final e62 t1;
    public final int[] u0;
    public final e72 u1;
    public int v0;
    public boolean v1;
    public o62 w0;
    public final a8 w1;
    public final DecelerateInterpolator x0;
    public final a8 x1;
    public final ie y0;
    public final a8 y1;
    public final ShutterButton z0;
    public final a8 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatAttachAlertPhotoLayout(w22 w22Var, Context context, boolean z, boolean z2, ule uleVar) {
        super(w22Var, uleVar, context);
        this.k0 = new ImageView[2];
        this.m0 = new float[2];
        this.n0 = new int[2];
        byte b = 5;
        this.u0 = new int[5];
        this.x0 = new DecelerateInterpolator(1.5f);
        this.D0 = null;
        this.T0 = new Rect();
        this.Z0 = nm.M(80.0f);
        byte b2 = 3;
        this.a1 = 3;
        this.b1 = new s22();
        this.f1 = new s22();
        this.t1 = new e62(this, (byte) 4);
        e72 e72Var = new e72(this);
        this.u1 = e72Var;
        final byte b3 = 1;
        this.v1 = true;
        this.D1 = new cp((int[]) null);
        this.F1 = new u62(this);
        this.I1 = new e62(this, b);
        byte b4 = 0;
        this.Q1 = 0;
        this.C1 = z;
        this.M = z2;
        ArrayList arrayList = sz4.a().c;
        if (!arrayList.contains(e72Var)) {
            arrayList.add(e72Var);
        }
        ex7.e().b(this, ex7.u4);
        uz uzVar = w22Var.b;
        w22 w22Var2 = this.d;
        this.E1 = w22Var2.c2 != 0;
        w62 w62Var = new w62(this, context, w22Var2.j2.y(), uleVar, (byte) 0);
        this.Q = w62Var;
        w62Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.R = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = yle.d5;
        ane.X(textView, i, uleVar);
        textView.setText(fj6.M0(2131752162, null));
        textView.setTypeface(nm.o());
        Drawable e = h50.e(context, R.drawable.ic_arrow_drop_down);
        this.S = e;
        ane.x(this, e, i, uleVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, nm.M(10.0f), 0);
        w62Var.addView(textView, euh.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.D(true);
        l0(false);
        bd7 bd7Var = new bd7(context, R.raw.position_below, fj6.M0(2131752503, null), R.raw.position_above, fj6.M0(2131752502, null), uleVar);
        this.B1 = bd7Var;
        bd7Var.a(!this.d.k1, false);
        byte b5 = 7;
        this.A1 = this.d.t2.e(7, R.drawable.msg_view_file, fj6.M0(2131753910, null));
        this.d.t2.a(5);
        this.d.t2.e(4, R.drawable.msg_openin, fj6.M0(2131747328, null));
        this.x1 = this.d.t2.e(1, R.drawable.msg_filehq, fj6.M0(2131745108, null));
        this.d.t2.e(0, R.drawable.msg_ungroup, fj6.M0(2131745107, null));
        this.d.t2.a(6);
        this.w1 = this.d.t2.e(3, R.drawable.msg_spoiler, fj6.M0(2131751077, null));
        this.y1 = this.d.t2.e(2, R.drawable.menu_quality_hd, fj6.M0(2131745144, null));
        r7 r7Var = this.d.t2;
        r7Var.q();
        bd7Var.setMinimumWidth(nm.M(196.0f));
        bd7Var.setTag(8);
        r7Var.b.addView(bd7Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) bd7Var.getLayoutParams();
        if (fj6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = nm.M(48.0f);
        bd7Var.setLayoutParams(layoutParams);
        bd7Var.setOnClickListener(new t6(r7Var, b2));
        this.z1 = this.d.t2.e(9, R.drawable.menu_feature_paid, fj6.M0(2131747262, null));
        this.d.t2.setFitSubItems(true);
        r62 r62Var = new r62(this, context, uleVar, b3);
        this.T = r62Var;
        r62Var.setFastScrollEnabled(1);
        r62Var.setFastScrollVisible(true);
        r62Var.getFastScroll().setAlpha(0.0f);
        r62Var.getFastScroll().a = false;
        r62Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        r62Var.getFastScroll().setClipToOutline(true);
        r62Var.getFastScroll().l0 = this.d.N0();
        h72 h72Var = new h72(this, context, z2);
        this.V = h72Var;
        r62Var.setAdapter(h72Var);
        r62Var.j(new x62(this, b4));
        th9 b6 = r62Var.getRecycledViewPool().b(0);
        b6.b = (byte) 120;
        ArrayList arrayList2 = b6.a;
        while (arrayList2.size() > 120) {
            sh4.v(1, arrayList2);
        }
        this.T.i(new f72(this));
        this.T.i(new ws(this.b1, b5));
        r62 r62Var2 = this.T;
        d72 d72Var = new d72(this, r62Var2);
        this.i0 = d72Var;
        r62Var2.i(d72Var);
        h72 h72Var2 = this.V;
        for (int i2 = 0; i2 < 8; i2++) {
            h72Var2.h.add(h72Var2.M());
        }
        h72Var2.getClass();
        this.T.setClipToPadding(false);
        this.T.setItemAnimator(null);
        this.T.setLayoutAnimation(null);
        this.T.setVerticalScrollBarEnabled(false);
        ane.H(this.T, yle.u5, uleVar);
        addView(this.T, euh.d(-1, -1.0f, ex7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.T.setOnScrollListener(new y62(this, null == true ? 1 : 0));
        s32 s32Var = new s32(this, this.a1, b3);
        this.U = s32Var;
        s32Var.O = new ts0(this, b2);
        this.T.setLayoutManager(s32Var);
        r62 r62Var3 = this.T;
        ii iiVar = new ii(this, z2, uleVar, b);
        this.G1 = iiVar;
        r62Var3.setOnItemClickListener(iiVar);
        this.T.setOnItemLongClickListener(new f62(this, (byte) 2));
        gi9 gi9Var = new gi9(new kq6(this, (byte) 20));
        this.a0 = gi9Var;
        this.T.k(gi9Var);
        r62 r62Var4 = this.T;
        sw9 sw9Var = new sw9((Object) this, (byte) 21);
        int[] iArr = new int[5];
        for (int i3 = 0; i3 < 5; i3++) {
            iArr[i3] = 2 + i3;
        }
        vd5 vd5Var = new vd5(r62Var4, sw9Var, new xd5(iArr));
        this.d1 = vd5Var;
        r62 r62Var5 = this.T;
        this.e1 = new zd5(r62Var5, vd5Var, new oag(this));
        r62Var5.k(vd5Var.d);
        setBlur3Capture(this.T);
        this.n = true;
        h64 h64Var = new h64(context, uleVar);
        this.W = h64Var;
        h64Var.setText(fj6.M0(2131747716, null));
        h64Var.setOnTouchListener(null);
        h64Var.setTextSize(16);
        addView(h64Var, euh.c(-2.0f, -1));
        if (this.v1) {
            h64Var.b();
        } else {
            h64Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        a72 a72Var = new a72(context, paint);
        this.j0 = a72Var;
        nm.Y3(a72Var, false, 1.0f, true, false);
        a72Var.setBackgroundResource(R.drawable.system);
        a72Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        a72Var.setTextSize(1, 15.0f);
        a72Var.setTypeface(nm.o());
        a72Var.setAlpha(0.0f);
        a72Var.setTextColor(-1);
        a72Var.setPadding(nm.M(24.0f), nm.M(5.0f), nm.M(10.0f), nm.M(5.0f));
        uzVar.addView(a72Var, euh.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        ie ieVar = new ie((byte) 12, context, (Object) this);
        this.y0 = ieVar;
        ieVar.setVisibility(8);
        ieVar.setAlpha(0.0f);
        uzVar.addView(ieVar, euh.e(-1, ex7.J1, 83));
        TextView textView2 = new TextView(context);
        this.E0 = textView2;
        textView2.setBackgroundResource(R.drawable.photos_rounded);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(nm.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.photos_arrow, 0);
        textView2.setCompoundDrawablePadding(nm.M(4.0f));
        textView2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        uzVar.addView(textView2, euh.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: d62
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c72 c72Var;
                c72 c72Var2;
                byte b7 = b3;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b7) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (c72Var = chatAttachAlertPhotoLayout.h0) != null && c72Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, nm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, -nm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(i63.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView));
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
                        if (!chatAttachAlertPhotoLayout.H0 && (c72Var2 = chatAttachAlertPhotoLayout.h0) != null && c72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new q62(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        e5g e5gVar = new e5g(context);
        this.A0 = e5gVar;
        e5gVar.setVisibility(8);
        e5gVar.setAlpha(0.0f);
        uzVar.addView(e5gVar, euh.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        e5gVar.setDelegate(new f62(this, (byte) 3));
        ShutterButton shutterButton = new ShutterButton(context);
        shutterButton.b = new DecelerateInterpolator();
        shutterButton.x = new oca((Object) shutterButton, (byte) 4);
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
        this.z0 = shutterButton;
        ieVar.addView(shutterButton, euh.e(84, 84, 17));
        shutterButton.setDelegate(new p62(this, uleVar, uzVar));
        shutterButton.setFocusable(true);
        shutterButton.setContentDescription(fj6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.G0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ieVar.addView(imageView, euh.e(48, 48, 21));
        final byte b7 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: d62
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c72 c72Var;
                c72 c72Var2;
                byte b72 = b7;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b72) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (c72Var = chatAttachAlertPhotoLayout.h0) != null && c72Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, nm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, -nm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(i63.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView2));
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
                        if (!chatAttachAlertPhotoLayout.H0 && (c72Var2 = chatAttachAlertPhotoLayout.h0) != null && c72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new q62(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setContentDescription(fj6.M0(2131754747, null));
        int i4 = 0;
        while (i4 < b7) {
            this.k0[i4] = new ImageView(context);
            this.k0[i4].setScaleType(ImageView.ScaleType.CENTER);
            this.k0[i4].setVisibility(4);
            this.y0.addView(this.k0[i4], euh.e(48, 48, 51));
            ImageView imageView2 = this.k0[i4];
            final Object[] objArr = null == true ? 1 : 0;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: d62
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c72 c72Var;
                    c72 c72Var2;
                    byte b72 = objArr;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    byte b8 = 0;
                    switch (b72) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.T1;
                            if (!chatAttachAlertPhotoLayout.l0 && (c72Var = chatAttachAlertPhotoLayout.h0) != null && c72Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, nm.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property, -nm.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(i63.f);
                                    animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView22));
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
                            if (!chatAttachAlertPhotoLayout.H0 && (c72Var2 = chatAttachAlertPhotoLayout.h0) != null && c72Var2.isInited()) {
                                chatAttachAlertPhotoLayout.r0 = false;
                                chatAttachAlertPhotoLayout.h0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new q62(chatAttachAlertPhotoLayout, b8));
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
        textView3.setText(fj6.M0(2131743685, null));
        textView3.setShadowLayer(nm.M(3.33333f), 0.0f, nm.M(0.666f), 1275068416);
        textView3.setPadding(nm.M(6.0f), 0, nm.M(6.0f), 0);
        this.y0.addView(textView3, euh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        r62 r62Var6 = new r62(this, context, uleVar, null == true ? 1 : 0);
        this.N = r62Var6;
        r62Var6.setVerticalScrollBarEnabled(true);
        h72 h72Var3 = new h72(this, context, false);
        this.P = h72Var3;
        r62Var6.setAdapter(h72Var3);
        for (int i5 = 0; i5 < 8; i5++) {
            h72Var3.h.add(h72Var3.M());
        }
        r62Var6.setClipToPadding(false);
        r62Var6.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        r62Var6.setItemAnimator(null);
        r62Var6.setLayoutAnimation(null);
        r62Var6.setOverScrollMode(2);
        r62Var6.setVisibility(4);
        r62Var6.setAlpha(0.0f);
        uzVar.addView(r62Var6, euh.c(80.0f, -1));
        lt ltVar = new lt((byte) 3, null == true ? 1 : 0, null == true ? 1 : 0);
        this.O = ltVar;
        r62Var6.setLayoutManager(ltVar);
        r62Var6.setOnItemClickListener(new l5((byte) 2));
    }

    public static void D0() {
        if (sz4.a().d == null) {
            MediaController.M();
        }
    }

    public static void N0(ImageView imageView, String str) {
        str.getClass();
        switch (str) {
            case "on":
                imageView.setImageResource(R.drawable.flash_on);
                imageView.setContentDescription(fj6.M0(2131754909, null));
                break;
            case "off":
                imageView.setImageResource(R.drawable.flash_off);
                imageView.setContentDescription(fj6.M0(2131754910, null));
                break;
            case "auto":
                imageView.setImageResource(R.drawable.flash_auto);
                imageView.setContentDescription(fj6.M0(2131754911, null));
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
            if (entry.getValue() instanceof bw6) {
                bw6 bw6Var = (bw6) entry.getValue();
                if (bw6Var.d() && bw6Var.i()) {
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
            if (!TextUtils.isEmpty(obj instanceof bw6 ? ((bw6) obj).a : obj instanceof fw6 ? ((fw6) obj).I : null)) {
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
            if ((entry.getValue() instanceof bw6) && ((bw6) entry.getValue()).d()) {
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
        d72 d72Var = this.i0;
        d72Var.m();
        d72Var.e = -1;
        c72 c72Var = this.h0;
        c72Var.setDelegate(null);
        c72Var.destroy(z, null);
        AnimatorSet animatorSet = this.g0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.g0 = null;
        }
        this.h0 = null;
        nm.i3(new bz1(this, c72Var, (byte) 20), 300L);
        this.r0 = false;
    }

    @Override // k22
    public final void B() {
        c72 c72Var = this.h0;
        if (c72Var != null) {
            c72Var.setVisibility(8);
        }
        for (Map.Entry entry : V1.entrySet()) {
            if (entry.getValue() instanceof bw6) {
                ((bw6) entry.getValue()).getClass();
            }
        }
        this.V.f();
    }

    public final boolean B0() {
        Activity X = nm.X(getContext());
        if (X == null) {
            X = this.d.n1.getParentActivity();
        }
        if (X != null) {
            return Build.VERSION.SDK_INT >= 33 ? (X.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && X.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true : X.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
        }
        return true;
    }

    @Override // k22
    public final void C() {
        vd5 vd5Var = this.d1;
        if (vd5Var != null) {
            vd5Var.c();
        }
        this.f0 = true;
        byte b = 0;
        boolean z = ((this.d.L1 instanceof p72) || this.q0) ? false : true;
        if (!z) {
            r62 r62Var = this.T;
            int childCount = r62Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                if (r62Var.getChildAt(i) instanceof xh8) {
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
        ViewPropertyAnimator withEndAction = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(i63.j).withEndAction(new e62(this, b));
        this.R1 = withEndAction;
        withEndAction.start();
        if (!z) {
            J0();
            return;
        }
        c72 c72Var = this.h0;
        A0(true);
        if (c72Var != null) {
            c72Var.setVisibility(4);
        }
    }

    public final boolean C0() {
        vd5 vd5Var = this.d1;
        return vd5Var != null && vd5Var.g();
    }

    @Override // k22
    public final void D(float f) {
        c72 c72Var = this.h0;
        if (c72Var != null) {
            c72Var.setAlpha(f);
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
        w22 w22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = w22Var.n1;
        return ((eVar instanceof yv1) && ((yv1) eVar).k4 == 5) ? eVar.getMessagesController().r4.z0.f() - ((yv1) w22Var.n1).R6.size() : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:22|(1:24)|(1:29)|(6:31|(5:33|(1:35)|36|(1:38)|(1:40))|98|42|(1:97)|46)(1:99)|(1:96)(1:51)|52|53|54|55|(4:57|58|(2:60|61)|63)|64|65|66|67|68|69) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (oq1.u(r13) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015e, code lost:
    
        ug4.g(r0, true);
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
        w22 w22Var = this.d;
        boolean z = w22Var.Z0;
        org.telegram.ui.ActionBar.e eVar = w22Var.n1;
        if (z) {
            return;
        }
        T1 = true;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        if (i == 0) {
            PhotoViewer.s0().U1(eVar.getParentActivity(), null, this.c);
            PhotoViewer s0 = PhotoViewer.s0();
            int i4 = w22Var.Z2;
            boolean z2 = w22Var.a3;
            s0.h = i4;
            s0.n = z2;
            Pair P0 = nm.P0(str);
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
                    bw6 bw6Var = new bw6(i6, str, ((Integer) P0.first).intValue(), false, i5, i3);
                    bw6Var.m(P0);
                    bw6Var.L = true;
                    I0(bw6Var, false, true);
                    return;
                }
            } catch (Exception unused2) {
                i2 = 0;
            }
            int i52 = i2;
            int i62 = X1;
            X1 = i62 - 1;
            bw6 bw6Var2 = new bw6(i62, str, ((Integer) P0.first).intValue(), false, i52, i3);
            bw6Var2.m(P0);
            bw6Var2.L = true;
            I0(bw6Var2, false, true);
            return;
        }
        if (i == 2) {
            if (z21.a) {
                ug4.b("pic path " + str);
            }
            if (intent != null && str != null && oq1.u(str)) {
                intent = null;
            }
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    if (z21.a) {
                        ug4.b("video record uri " + data.toString());
                    }
                    str2 = nm.V0(data);
                    if (z21.a) {
                        ug4.b("resolved path = " + str2);
                    }
                    if (str2 != null) {
                    }
                }
                str2 = str;
                if (!(eVar instanceof yv1) || !((yv1) eVar).C()) {
                    nm.e(str);
                }
                str3 = null;
            } else {
                str2 = null;
                str3 = str;
            }
            String str4 = (str2 == null && str3 != null && oq1.u(str3)) ? str3 : str2;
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
                ug4.g(e2, true);
            }
            try {
                mediaMetadataRetriever.setDataSource(str4);
                r13 = mediaMetadataRetriever.extractMetadata(9) != null ? (int) Math.ceil(Long.parseLong(r0) / 1000.0f) : 0L;
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                e = e3;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                ug4.g(e, true);
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                Bitmap q = oha.q(1, str4);
                File file = new File(pg4.B(4), "-2147483648_" + apa.p() + ".jpg");
                q.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file));
                apa.z();
                int i7 = X1;
                X1 = i7 - 1;
                bw6 bw6Var3 = new bw6(i7, str4, 0, true, q.getWidth(), q.getHeight());
                bw6Var3.E = (int) r13;
                bw6Var3.c = file.getAbsolutePath();
                I0(bw6Var3, false, true);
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
                    ug4.g(e4, true);
                    throw th;
                }
            }
            Bitmap q2 = oha.q(1, str4);
            File file2 = new File(pg4.B(4), "-2147483648_" + apa.p() + ".jpg");
            q2.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file2));
            apa.z();
            int i72 = X1;
            X1 = i72 - 1;
            bw6 bw6Var32 = new bw6(i72, str4, 0, true, q2.getWidth(), q2.getHeight());
            bw6Var32.E = (int) r13;
            bw6Var32.c = file2.getAbsolutePath();
            I0(bw6Var32, false, true);
        }
    }

    public final void G0(boolean z) {
        c72 c72Var;
        c72 c72Var2 = this.h0;
        if (c72Var2 == null || this.g0 != null) {
            return;
        }
        w22 w22Var = this.d;
        if (w22Var.Q) {
            return;
        }
        c72Var2.initTexture();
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
        r62 r62Var = this.N;
        if (isEmpty) {
            textView2.setVisibility(4);
            r62Var.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            r62Var.setVisibility(0);
        }
        if (w22Var.j0().w && isFocusable()) {
            w22Var.j0().l();
        }
        e5g e5gVar = this.A0;
        e5gVar.setVisibility(0);
        e5gVar.setAlpha(0.0f);
        ie ieVar = this.y0;
        ieVar.setVisibility(0);
        ieVar.setTag(null);
        int[] iArr = this.u0;
        iArr[0] = 0;
        int i2 = this.Z0;
        iArr[1] = i2;
        byte b = 2;
        iArr[2] = (i2 << 1) + this.b1.b;
        this.L1 = 0.0f;
        this.K1 = true;
        c72 c72Var3 = this.h0;
        if (c72Var3 != null) {
            c72Var3.setFpsLimit(-1);
        }
        w22Var.j(this);
        nm.n3(w22Var, false);
        setAlertKeepScreenOn(true);
        r62 r62Var2 = this.T;
        ImageView[] imageViewArr = this.k0;
        if (z) {
            setCameraOpenProgress(0.0f);
            this.s0 = true;
            if (r62Var2 != null) {
                r62Var2.invalidate();
            }
            this.D1.d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(ieVar, (Property<ie, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(r62Var, (Property<r62, Float>) property, 1.0f));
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
            animatorSet.setInterpolator(i63.f);
            animatorSet.addListener(new q62(this, b));
            animatorSet.start();
        } else {
            setCameraOpenProgress(1.0f);
            ieVar.setAlpha(1.0f);
            textView2.setAlpha(1.0f);
            r62Var.setAlpha(1.0f);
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
            w22Var.g3.B0();
            c72 c72Var4 = this.h0;
            if (c72Var4 != null) {
                c72Var4.setSystemUiVisibility(1028);
            }
        }
        this.q0 = true;
        d72 d72Var = this.i0;
        if (d72Var != null) {
            d72Var.e = -1;
        }
        c72 c72Var5 = this.h0;
        if (c72Var5 != null) {
            c72Var5.setImportantForAccessibility(2);
        }
        r62Var2.setImportantForAccessibility(4);
        r62Var2.invalidate();
        if (tuh.e(360928) || (c72Var = this.h0) == null || !c72Var.isInited()) {
            return;
        }
        this.h0.showTexture(true, z);
    }

    public final void H0() {
        if (apa.t0) {
            G0(true);
            return;
        }
        w22 w22Var = this.d;
        q22 q22Var = w22Var.g3;
        if (q22Var != null) {
            q22Var.r1(0, false, true, 0, 0, 0L, w22Var.w0(), false, 0L);
        }
    }

    @Override // k22
    public final void I(boolean z) {
        m0();
        c72 c72Var = this.h0;
        if (c72Var != null) {
            c72Var.invalidateOutline();
            this.h0.invalidate();
        }
    }

    public final void I0(bw6 bw6Var, boolean z, boolean z2) {
        int i;
        yv1 yv1Var;
        yv1 yv1Var2;
        int i2;
        List<Object> list;
        ArrayList arrayList = U1;
        w22 w22Var = this.d;
        if (bw6Var != null) {
            int i3 = bw6Var.C;
            arrayList.add(bw6Var);
            V1.put(Integer.valueOf(i3), bw6Var);
            W1.add(Integer.valueOf(i3));
            w22Var.m1(0);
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
        org.telegram.ui.ActionBar.e eVar = w22Var.n1;
        org.telegram.ui.ActionBar.e eVar2 = w22Var.n1;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        if (eVar != null) {
            PhotoViewer.s0().U1(eVar.getParentActivity(), null, this.c);
            PhotoViewer.s0().V1(w22Var);
            PhotoViewer s0 = PhotoViewer.s0();
            int i4 = w22Var.Z2;
            boolean z3 = w22Var.a3;
            s0.h = i4;
            s0.n = z3;
            if (w22Var.J0 && w22Var.K0) {
                yv1Var = (yv1) eVar2;
                i = 11;
            } else {
                if (w22Var.c2 != 0) {
                    i = 1;
                } else if (eVar2 instanceof yv1) {
                    yv1Var = (yv1) eVar2;
                    i = 2;
                } else {
                    i = 5;
                }
                yv1Var = null;
            }
            boolean z4 = w22Var.L0;
            if (z4) {
                i = 13;
                yv1Var2 = null;
            } else {
                yv1Var2 = yv1Var;
            }
            int i5 = i;
            if (w22Var.c2 != 0 || z4) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bw6Var);
                i2 = 0;
                list = arrayList2;
            } else {
                List<Object> allPhotosArray = getAllPhotosArray();
                i2 = arrayList.size() - 1;
                list = allPhotosArray;
            }
            List<Object> list2 = list;
            ou5 ou5Var = w22Var.U0;
            if (ou5Var != null && bw6Var != null) {
                ou5Var.e = bw6Var.b;
            }
            PhotoViewer.s0().p1(list2, i2, i5, false, new s62(this, z), yv1Var2);
            PhotoViewer.s0().H1(w22Var.U0);
            if (w22Var.K0) {
                PhotoViewer.s0().U(null, null, false, w22Var.N0);
                PhotoViewer.s0().v1();
            }
        }
    }

    @Override // k22
    public final void J(int i) {
        bxb h0;
        boolean z;
        boolean z2;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        w22 w22Var = this.d;
        if (i == 8) {
            w22Var.T0(!w22Var.k1, true);
            this.B1.a(!w22Var.k1, true);
            gva gvaVar = w22Var.k2;
            if (gvaVar != null) {
                gvaVar.x(true);
            }
            r7 r7Var = w22Var.t2;
            if (r7Var != null) {
                r7Var.p();
                return;
            }
            return;
        }
        if ((i == 0 || i == 1) && w22Var.Z2 > 0 && W1.size() > 1 && (h0 = w22Var.h0()) != null && !qe2.N(h0) && h0.slowmode_enabled) {
            qk.L(getContext(), fj6.M0(2131744804, null), fj6.M0(2131744796, null), null, null, this.c).o();
            return;
        }
        ule uleVar = this.c;
        HashMap hashMap = V1;
        final byte b = 0;
        if (i == 0) {
            dc7 dc7Var = w22Var.O2;
            org.telegram.ui.ActionBar.e eVar = w22Var.n1;
            if (dc7Var == null && (eVar instanceof yv1) && ((yv1) eVar).f8()) {
                qk.I(getContext(), ((yv1) eVar).a(), new f62(this, b), uleVar);
                return;
            } else {
                qk.X(w22Var.Q2, w22Var.k0(), w22Var.f0() + hashMap.size(), new ubf(this) { // from class: g62
                    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                    {
                        this.b = this;
                    }

                    @Override // ubf
                    public final void a(Object obj) {
                        byte b2 = b;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                        Long l = (Long) obj;
                        switch (b2) {
                            case 0:
                                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                                w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                                w22Var2.B();
                                w22Var2.g3.r1(7, false, true, 0, 0, 0L, w22Var2.w0(), false, l.longValue());
                                break;
                            default:
                                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                                w22 w22Var3 = chatAttachAlertPhotoLayout.d;
                                w22Var3.B();
                                w22Var3.g3.r1(4, true, true, 0, 0, 0L, w22Var3.w0(), false, l.longValue());
                                break;
                        }
                    }
                });
                return;
            }
        }
        if (i == 1) {
            dc7 dc7Var2 = w22Var.O2;
            org.telegram.ui.ActionBar.e eVar2 = w22Var.n1;
            if (dc7Var2 == null && (eVar2 instanceof yv1) && ((yv1) eVar2).f8()) {
                qk.I(getContext(), ((yv1) eVar2).a(), new f62(this, c4 == true ? 1 : 0), uleVar);
                return;
            }
            int i2 = w22Var.Q2;
            long k0 = w22Var.k0();
            int f0 = w22Var.f0() + hashMap.size();
            final char c5 = c3 == true ? 1 : 0;
            qk.X(i2, k0, f0, new ubf(this) { // from class: g62
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // ubf
                public final void a(Object obj) {
                    byte b2 = c5;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    Long l = (Long) obj;
                    switch (b2) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.T1;
                            w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                            w22Var2.B();
                            w22Var2.g3.r1(7, false, true, 0, 0, 0L, w22Var2.w0(), false, l.longValue());
                            break;
                        default:
                            boolean z4 = ChatAttachAlertPhotoLayout.T1;
                            w22 w22Var3 = chatAttachAlertPhotoLayout.d;
                            w22Var3.B();
                            w22Var3.g3.r1(4, true, true, 0, 0, 0L, w22Var3.w0(), false, l.longValue());
                            break;
                    }
                }
            });
            return;
        }
        h72 h72Var = this.V;
        r62 r62Var = this.T;
        if (i == 3) {
            p72 p72Var = w22Var.z1;
            if (p72Var != null) {
                p72Var.h0();
            }
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((bw6) ((Map.Entry) it.next()).getValue()).M) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            final boolean z3 = !z2;
            nm.i3(new Runnable(this) { // from class: h62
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
                            w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                            a8 a8Var = chatAttachAlertPhotoLayout.w1;
                            a8Var.setText(fj6.M0(z4 ? 2131751353 : 2131751077, null));
                            if (!z4) {
                                a8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                w22Var2.t2.T(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    w22Var2.t2.T(6);
                                    break;
                                }
                            } else {
                                a8Var.setIcon(R.drawable.msg_spoiler_off);
                                w22Var2.t2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    w22Var2.t2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                            a8 a8Var2 = chatAttachAlertPhotoLayout.y1;
                            a8Var2.setText(fj6.M0(z4 ? 2131745143 : 2131745144, null));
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
                if (entry.getValue() instanceof bw6) {
                    bw6 bw6Var = (bw6) entry.getValue();
                    bw6Var.M = z3;
                    bw6Var.R = false;
                    arrayList.add(Integer.valueOf(bw6Var.C));
                }
            }
            r62Var.P(new i62(arrayList, z3, b));
            if (w22Var.K1 != this) {
                h72Var.f();
            }
            p72 p72Var2 = w22Var.z1;
            if (p72Var2 != null) {
                p72Var2.P.invalidate();
                return;
            }
            return;
        }
        if (i == 2) {
            p72 p72Var3 = w22Var.z1;
            if (p72Var3 != null) {
                p72Var3.h0();
            }
            Iterator it2 = hashMap.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((bw6) ((Map.Entry) it2.next()).getValue()).c()) {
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
            nm.i3(new Runnable(this) { // from class: h62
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
                            w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                            a8 a8Var = chatAttachAlertPhotoLayout.w1;
                            a8Var.setText(fj6.M0(z42 ? 2131751353 : 2131751077, null));
                            if (!z42) {
                                a8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                w22Var2.t2.T(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    w22Var2.t2.T(6);
                                    break;
                                }
                            } else {
                                a8Var.setIcon(R.drawable.msg_spoiler_off);
                                w22Var2.t2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    w22Var2.t2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                            a8 a8Var2 = chatAttachAlertPhotoLayout.y1;
                            a8Var2.setText(fj6.M0(z42 ? 2131745143 : 2131745144, null));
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
                if (entry2.getValue() instanceof bw6) {
                    bw6 bw6Var2 = (bw6) entry2.getValue();
                    bw6Var2.z = Boolean.valueOf(z4);
                    bw6Var2.R = false;
                    arrayList2.add(Integer.valueOf(bw6Var2.C));
                }
            }
            r62Var.P(new i62(arrayList2, z4, c == true ? 1 : 0));
            if (w22Var.K1 != this) {
                h72Var.f();
            }
            p72 p72Var4 = w22Var.z1;
            if (p72Var4 != null) {
                p72Var4.P.invalidate();
                return;
            }
            return;
        }
        if (i != 4) {
            if (i == 7) {
                w22Var.s1(w22Var.K1 != w22Var.z1);
                return;
            }
            if (i == 9) {
                l9b.s1(getContext(), getStarsPrice(), true, new d(this, (byte) 28), this.c);
                return;
            }
            if (i >= 10) {
                vd5 vd5Var = this.d1;
                if (vd5Var != null) {
                    vd5Var.c();
                }
                my4 my4Var = (my4) this.q1.get(i - 10);
                this.o1 = my4Var;
                my4 my4Var2 = this.p1;
                TextView textView = this.R;
                if (my4Var == my4Var2) {
                    textView.setText(fj6.M0(2131752162, null));
                } else {
                    textView.setText(my4Var.c);
                }
                w22Var.D(true);
                h72Var.f();
                this.P.f();
                this.U.g1(0, -(r62Var.getPaddingTop() - getTopScrollOffset()));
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
                byte b2 = w22Var.c2;
                org.telegram.ui.ActionBar.e eVar3 = w22Var.n1;
                if (b2 != 0) {
                    eVar3.startActivityForResult(createChooser, 14);
                } else {
                    eVar3.startActivityForResult(createChooser, 1);
                }
            } else {
                Intent intent3 = new Intent("android.intent.action.PICK");
                intent3.setType("image/*");
                byte b3 = w22Var.c2;
                org.telegram.ui.ActionBar.e eVar4 = w22Var.n1;
                if (b3 != 0) {
                    eVar4.startActivityForResult(intent3, 14);
                } else {
                    eVar4.startActivityForResult(intent3, 1);
                }
            }
            w22Var.W(true);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void J0() {
        try {
            if (this.h0 != null) {
                CameraController.getInstance().stopPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // k22
    public final void K() {
        w22 w22Var = this.d;
        l0(w22Var != null && (w22Var.n1 instanceof yv1));
    }

    public final void K0() {
        if (this.d.Z0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.k0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(i63.f).start();
        }
        ViewPropertyAnimator duration = this.G0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        i63 i63Var = i63.f;
        duration.setInterpolator(i63Var).start();
        this.F0.animate().alpha(1.0f).setDuration(150L).setInterpolator(i63Var).start();
        nm.W3(this.j0, false);
        nm.r(this.w0);
        this.w0 = null;
        nm.P3(nm.X(getContext()));
    }

    @Override // k22
    public final void L() {
        vd5 vd5Var = this.d1;
        if (vd5Var != null) {
            vd5Var.c();
        }
        ShutterButton shutterButton = this.z0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.l1;
        c72 c72Var = this.h0;
        zta ztaVar = zta.a;
        zta ztaVar2 = zta.b;
        if (z) {
            if (c72Var != null && shutterButton.getState() == ztaVar2) {
                shutterButton.a(ztaVar);
            }
            this.l1 = false;
            return;
        }
        if (c72Var != null && shutterButton.getState() == ztaVar2) {
            K0();
            CameraController.getInstance().stopVideoRecording(this.h0.getCameraSession(), false);
            shutterButton.a(ztaVar);
        }
        if (this.q0) {
            r0(false);
        }
        A0(true);
    }

    public final void L0() {
        try {
            l0(false);
            if (this.h0 != null) {
                CameraController.getInstance().startPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e9, code lost:
    
        if (r2.getPaddingRight() == r0) goto L42;
     */
    @Override // k22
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
        w22 w22Var = this.d;
        if (!C0) {
            this.a1 = Math.max(2, Math.min(6, ((w22Var.m() || w22Var.o()) ? 4 : 3) + mk7.g1().getInt("attachGridColumnsChange", 0)));
        }
        this.S1 = nm.M(48.0f) + w22Var.W.e;
        r62 r62Var = this.T;
        ((FrameLayout.LayoutParams) r62Var.getLayoutParams()).topMargin = -this.S1;
        int M = nm.M(2.0f);
        int i4 = this.a1;
        int t0 = t0(i4);
        s22 s22Var = this.b1;
        s22Var.b(i, M, i4, t0);
        this.Z0 = s22Var.c;
        if (i3 != this.a1) {
            nm.h3(new e62(this, b));
        }
        this.U.x1(this.a1);
        int N0 = w22Var.N0();
        int y0 = y0(this.a1, this.Z0, i2);
        if (this.b0 != y0 && !C0()) {
            this.b0 = y0;
            this.V.f();
        }
        int M2 = (((w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) + N0) - nm.M(52.0f)) + this.S1;
        if (M2 < 0) {
            M2 = 0;
        }
        int i5 = s22Var.d;
        int i6 = s22Var.e;
        if (r62Var.getPaddingTop() == M2) {
            if (r62Var.getPaddingBottom() == nm.M(48.0f) + this.f) {
                if (r62Var.getPaddingLeft() == i5) {
                }
            }
        }
        r62Var.setPadding(i5, M2, i6, nm.M(48.0f) + this.f);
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

    @Override // k22
    public final void N() {
        w22 w22Var = this.d;
        if (!w22Var.isShowing() || w22Var.Q || PhotoViewer.s0().W0()) {
            return;
        }
        l0(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
    
        if (((yv1) r2).C() == false) goto L45;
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
    @Override // k22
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
        dxb dxbVar;
        boolean z6;
        byte b = 0;
        w22 w22Var = this.d;
        if (i > 1) {
            dc7 dc7Var = w22Var.O2;
            r7 r7Var = w22Var.t2;
            if (dc7Var == null) {
                if (getStarsPrice() <= 0) {
                    r7Var.T(0);
                    z = true;
                } else {
                    r7Var.u(0);
                    z = false;
                }
                if (!this.O0 || getStarsPrice() > 0) {
                    r7Var.u(1);
                    z2 = false;
                    if (i != 0) {
                        w22Var.t2.u(4);
                    }
                    a8 a8Var = this.x1;
                    if (i <= 1) {
                        w22Var.t2.T(5);
                        w22Var.t2.T(7);
                        a8Var.setText(fj6.M0(2131745158, null));
                    } else {
                        w22Var.t2.u(5);
                        w22Var.t2.u(7);
                        if (i != 0) {
                            a8Var.setText(fj6.M0(2131745159, null));
                        }
                    }
                    if (i > 0 && getStarsPrice() <= 0) {
                        if (w22Var != null) {
                            org.telegram.ui.ActionBar.e eVar2 = w22Var.n1;
                            if (eVar2 instanceof yv1) {
                            }
                        }
                        z3 = true;
                        if (i > 0 || w22Var == null) {
                            j = 0;
                        } else {
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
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
                                                CharSequence charSequence = ((bw6) selectedPhotos.get(selectedPhotosOrder.get(i6))).a;
                                                String charSequence2 = charSequence == null ? "" : charSequence.toString();
                                                if (w22Var.j0() != null && TextUtils.isEmpty(charSequence2) && i5 == 0) {
                                                    charSequence2 = w22Var.j0().getText().toString();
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
                                    if (z6 && (w22Var.n1 instanceof yv1)) {
                                        z4 = true;
                                        if (i > 0 && w22Var != null) {
                                            eVar = w22Var.n1;
                                            if ((eVar instanceof yv1) && qe2.V(((yv1) eVar).e) && (dxbVar = ((yv1) eVar).y8) != null && dxbVar.paid_media_allowed) {
                                                z5 = true;
                                                if (z3) {
                                                    String M0 = fj6.M0(2131751077, null);
                                                    a8 a8Var2 = this.w1;
                                                    a8Var2.setText(M0);
                                                    a8Var2.setAnimatedIcon(R.raw.photo_spoiler);
                                                    w22Var.t2.u(3);
                                                } else if (w22Var != null) {
                                                    w22Var.t2.T(3);
                                                }
                                                if (w22Var != null) {
                                                    r7 r7Var2 = w22Var.t2;
                                                    if (getSelectedPhotosCount() == i) {
                                                        int selectedPhotosHighQualityCount = getSelectedPhotosHighQualityCount();
                                                        a8 a8Var3 = this.y1;
                                                        if (selectedPhotosHighQualityCount > 0) {
                                                            a8Var3.setText(fj6.M0(2131745143, null));
                                                            a8Var3.setIcon(R.drawable.menu_quality_sd);
                                                        } else {
                                                            a8Var3.setText(fj6.M0(2131745144, null));
                                                            a8Var3.setIcon(R.drawable.menu_quality_hd);
                                                        }
                                                        r7Var2.T(2);
                                                    } else {
                                                        r7Var2.u(2);
                                                    }
                                                }
                                                bd7 bd7Var = this.B1;
                                                if (z4) {
                                                    bd7Var.setVisibility(8);
                                                } else {
                                                    bd7Var.setVisibility(0);
                                                }
                                                if ((!z3 || z4) && (z2 || z)) {
                                                    w22Var.t2.T(6);
                                                } else {
                                                    w22Var.t2.u(6);
                                                }
                                                if (z5) {
                                                    w22Var.t2.u(9);
                                                    return;
                                                }
                                                a8 a8Var4 = this.z1;
                                                if (a8Var4 != null) {
                                                    long starsPrice = getStarsPrice();
                                                    if (starsPrice > j) {
                                                        a8Var4.setText(fj6.M0(2131747260, null));
                                                        a8Var4.setSubtext(fj6.G((int) starsPrice, "Stars", new Object[0]));
                                                    } else {
                                                        a8Var4.setText(fj6.M0(2131747262, null));
                                                        a8Var4.setSubtext(null);
                                                    }
                                                }
                                                this.T.P(new c62(b));
                                                w22Var.t2.T(9);
                                                return;
                                            }
                                        }
                                        z5 = false;
                                        if (z3) {
                                        }
                                        if (w22Var != null) {
                                        }
                                        bd7 bd7Var2 = this.B1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        w22Var.t2.T(6);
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
                                    eVar = w22Var.n1;
                                    if (eVar instanceof yv1) {
                                        z5 = true;
                                        if (z3) {
                                        }
                                        if (w22Var != null) {
                                        }
                                        bd7 bd7Var22 = this.B1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        w22Var.t2.T(6);
                                        if (z5) {
                                        }
                                    }
                                }
                                z5 = false;
                                if (z3) {
                                }
                                if (w22Var != null) {
                                }
                                bd7 bd7Var222 = this.B1;
                                if (z4) {
                                }
                                if (z3) {
                                }
                                w22Var.t2.T(6);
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
                        if (w22Var != null) {
                        }
                        bd7 bd7Var2222 = this.B1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        w22Var.t2.T(6);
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
                    if (w22Var != null) {
                    }
                    bd7 bd7Var22222 = this.B1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    w22Var.t2.T(6);
                    if (z5) {
                    }
                } else {
                    r7Var.T(1);
                    z2 = true;
                    if (i != 0) {
                    }
                    a8 a8Var5 = this.x1;
                    if (i <= 1) {
                    }
                    if (i > 0) {
                        if (w22Var != null) {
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
                        if (w22Var != null) {
                        }
                        bd7 bd7Var222222 = this.B1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        w22Var.t2.T(6);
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
                    if (w22Var != null) {
                    }
                    bd7 bd7Var2222222 = this.B1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    w22Var.t2.T(6);
                    if (z5) {
                    }
                }
            }
        }
        r7 r7Var3 = w22Var.t2;
        r7 r7Var4 = w22Var.t2;
        r7Var3.u(0);
        if (i == 0) {
            r7Var4.T(4);
            r7Var4.u(1);
        } else if (this.O0 && getStarsPrice() <= 0 && w22Var.O2 == null) {
            r7Var4.T(1);
            z = false;
            z2 = true;
            if (i != 0) {
            }
            a8 a8Var52 = this.x1;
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
            if (w22Var != null) {
            }
            bd7 bd7Var22222222 = this.B1;
            if (z4) {
            }
            if (z3) {
            }
            w22Var.t2.T(6);
            if (z5) {
            }
        } else {
            r7Var4.u(1);
        }
        z = false;
        z2 = false;
        if (i != 0) {
        }
        a8 a8Var522 = this.x1;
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
        if (w22Var != null) {
        }
        bd7 bd7Var222222222 = this.B1;
        if (z4) {
        }
        if (z3) {
        }
        w22Var.t2.T(6);
        if (z5) {
        }
    }

    public final void O0(int i, final boolean z) {
        PhotoViewer s0 = PhotoViewer.s0();
        if (i == -1) {
            i = s0.R4;
        }
        AbstractList abstractList = s0.j7;
        if (abstractList == null || abstractList.isEmpty() || i >= abstractList.size() || !(abstractList.get(i) instanceof bw6) || !((bw6) abstractList.get(i)).M) {
            return;
        }
        final bw6 bw6Var = (bw6) abstractList.get(i);
        this.T.P(new pv2() { // from class: l62
            @Override // pv2
            public final void accept(Object obj) {
                View view = (View) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof ei8) {
                    ei8 ei8Var = (ei8) view;
                    if (ei8Var.getPhotoEntry() == bw6Var) {
                        ei8Var.g(z, Float.valueOf(250.0f));
                        ei8Var.j(ChatAttachAlertPhotoLayout.this.getStarsPrice(), ChatAttachAlertPhotoLayout.V1.size() > 1);
                    }
                }
            }
        });
    }

    @Override // k22
    public final boolean P(int i) {
        if (!this.q0) {
            return false;
        }
        if (i != 24 && i != 25 && i != 79 && i != 85) {
            return false;
        }
        ((p62) this.z0.getDelegate()).a();
        return true;
    }

    public final boolean P0() {
        if (this.N0) {
            return true;
        }
        w22 w22Var = this.d;
        if (w22Var.J0) {
            return false;
        }
        return (w22Var.n1 instanceof yv1) || w22Var.f2 || w22Var.c2 == 2;
    }

    public final void Q0(rd0 rd0Var, TLRPC.VideoSize videoSize, long j) {
        w22 w22Var = this.d;
        qd0 qd0Var = new qd0(w22Var.Y0, w22Var.U0);
        ou5 ou5Var = w22Var.U0;
        qd0Var.T = ou5Var == null || ou5Var.c != 2;
        w22Var.n1.presentFragment(qd0Var);
        if (rd0Var != null) {
            qd0Var.z0(rd0Var);
        }
        if (videoSize != null) {
            qd0Var.A0(videoSize);
        }
        if (j != 0) {
            qd0Var.y0(j);
        }
        qd0Var.L = new z11((Object) this, (Object) qd0Var, (byte) 25);
    }

    public final void R0() {
        w22 w22Var = this.d;
        if (!w22Var.j3 && this.K0 && CameraView.isCameraAllowed()) {
            if (this.h0 == null) {
                boolean z = !tuh.e(360928);
                Context context = getContext();
                Boolean bool = this.D0;
                c72 c72Var = new c72(this, context, bool != null ? bool.booleanValue() : w22Var.b3, z);
                this.h0 = c72Var;
                org.telegram.ui.ActionBar.e eVar = w22Var.n1;
                c72Var.setRecordFile(nm.t0((eVar instanceof yv1) && ((yv1) eVar).C()));
                this.h0.setFocusable(true);
                this.h0.setFpsLimit(30);
                this.h0.setOutlineProvider(new cn0(this, (byte) 4));
                this.h0.setClipToOutline(true);
                this.h0.setContentDescription(fj6.M0(2131754847, null));
                uz uzVar = w22Var.b;
                c72 c72Var2 = this.h0;
                int indexOfChild = uzVar.indexOfChild(w22Var.d) + 1;
                int i = this.Z0;
                uzVar.addView(c72Var2, indexOfChild, new FrameLayout.LayoutParams(i, i));
                this.h0.setDelegate(new v62(this));
                this.h0.setAlpha(this.K0 ? 1.0f : 0.2f);
                this.h0.setEnabled(this.K0);
                if (this.f0) {
                    this.h0.setVisibility(8);
                }
                if (!this.q0) {
                    m0();
                }
                r62 r62Var = this.T;
                if (r62Var != null) {
                    r62Var.invalidate();
                }
                invalidate();
            }
            e5g e5gVar = this.A0;
            if (e5gVar != null) {
                e5gVar.b(false, 0.0f);
                this.Q0 = 0.0f;
            }
            if (this.q0) {
                return;
            }
            this.h0.setTranslationX(this.m0[0]);
        }
    }

    public final void S0(boolean z) {
        e5g e5gVar = this.A0;
        byte b = 1;
        if (e5gVar.getTag() != null && z) {
            Runnable runnable = this.C0;
            if (runnable != null) {
                nm.r(runnable);
            }
            e62 e62Var = new e62(this, b);
            this.C0 = e62Var;
            nm.i3(e62Var, 2000L);
            return;
        }
        if (e5gVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.B0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            e5gVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.B0 = animatorSet2;
            animatorSet2.setDuration(180L);
            this.B0.playTogether(ObjectAnimator.ofFloat(e5gVar, (Property<e5g, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.B0.addListener(new q62(this, b));
            this.B0.start();
            if (z) {
                e62 e62Var2 = new e62(this, (byte) 2);
                this.C0 = e62Var2;
                nm.i3(e62Var2, 2000L);
            }
        }
    }

    @Override // k22
    public final void T(k22 k22Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.R1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.Q.setVisibility(0);
        boolean z = k22Var instanceof p72;
        TextView textView = this.R;
        if (z) {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(i63.j);
            this.R1 = interpolator;
            interpolator.start();
        } else {
            q0();
            textView.setAlpha(1.0f);
        }
        w22 w22Var = this.d;
        w22Var.j2.setTitle("");
        w22Var.D(true);
        if (!z) {
            this.U.g1(0, 0);
        }
        m0();
        L0();
    }

    public final void T0() {
        mg9 mg9Var;
        r62 r62Var = this.T;
        if (r62Var.getScrollState() != 0 || r62Var.isLayoutRequested()) {
            return;
        }
        w22 w22Var = this.d;
        int q0 = w22Var.q0();
        int i = w22Var.s;
        if (((w22Var.i3.b[0] - i) - q0) + i >= w22Var.N0() || (mg9Var = (mg9) r62Var.N(0)) == null) {
            return;
        }
        View view = mg9Var.a;
        if (view.getTop() > getTopScrollOffset()) {
            r62Var.C0(0, view.getTop() - getTopScrollOffset(), null);
        }
    }

    @Override // k22
    public final void U() {
        this.f0 = false;
        c72 c72Var = this.h0;
        if (c72Var != null) {
            c72Var.setVisibility(0);
        }
        if (this.J0) {
            this.J0 = false;
            l0(true);
        }
    }

    public final void U0() {
        List list;
        w62 w62Var = this.Q;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = w62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.K0) {
            if (this.r1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean P0 = P0();
                oz4 oz4Var = this.r1;
                list = P0 ? oz4Var.h : oz4Var.i;
            }
            ArrayList arrayList = new ArrayList(list);
            this.q1 = arrayList;
            Collections.sort(arrayList, new b11(list, (byte) 2));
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
                my4 my4Var = (my4) this.q1.get(i);
                td tdVar = new td(getContext(), Y1.I1(my4Var.d), my4Var.c, my4Var.e.length, this.c);
                w62Var.getPopupLayout().addView(tdVar);
                tdVar.setOnClickListener(new v0(this, i + 10, (byte) 4));
            }
        }
        this.d.D(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(View view, float f) {
        if (view instanceof sd5) {
            if (!C0()) {
                ((sd5) view).a(1.0f, f);
            } else if (view.getWidth() > 0) {
                ((sd5) view).a(this.d1.c.B / view.getWidth(), f);
            }
        }
    }

    @Override // k22
    public final void W() {
        this.T.E0(0);
    }

    public final void W0() {
        float s0 = s0();
        r62 r62Var = this.T;
        int childCount = r62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            V0(r62Var.getChildAt(i), s0);
        }
    }

    public final void X0() {
        r62 r62Var = this.T;
        if (r62Var != null) {
            for (int i = 0; i < r62Var.getChildCount(); i++) {
                View childAt = r62Var.getChildAt(i);
                if (childAt instanceof ei8) {
                    ((ei8) childAt).a.invalidate();
                }
            }
        }
    }

    public final void Y0() {
        ArrayList arrayList;
        if (this.d.n1 instanceof yv1) {
            r62 r62Var = this.T;
            int childCount = r62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = W1;
                if (i >= childCount) {
                    break;
                }
                View childAt = r62Var.getChildAt(i);
                if (childAt instanceof ei8) {
                    ei8 ei8Var = (ei8) childAt;
                    bw6 x0 = x0(((Integer) ei8Var.getTag()).intValue());
                    if (x0 != null) {
                        ei8Var.setNum(arrayList.indexOf(Integer.valueOf(x0.C)));
                    }
                }
                i++;
            }
            r62 r62Var2 = this.N;
            int childCount2 = r62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = r62Var2.getChildAt(i2);
                if (childAt2 instanceof ei8) {
                    ei8 ei8Var2 = (ei8) childAt2;
                    bw6 x02 = x0(((Integer) ei8Var2.getTag()).intValue());
                    if (x02 != null) {
                        ei8Var2.setNum(arrayList.indexOf(Integer.valueOf(x02.C)));
                    }
                }
            }
        }
    }

    public final void Z0() {
        ArrayList arrayList;
        h72 h72Var;
        HashMap hashMap;
        w22 w22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = w22Var.n1;
        org.telegram.ui.ActionBar.e eVar2 = w22Var.n1;
        if (eVar instanceof yv1) {
            r62 r62Var = this.T;
            int childCount = r62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = W1;
                h72Var = this.V;
                hashMap = V1;
                if (i >= childCount) {
                    break;
                }
                View childAt = r62Var.getChildAt(i);
                if (childAt instanceof ei8) {
                    ei8 ei8Var = (ei8) childAt;
                    int U = RecyclerView.U(childAt);
                    if (h72Var.f && U > this.a1) {
                        U--;
                    }
                    if (h72Var.d && this.o1 == this.p1) {
                        U--;
                    }
                    bw6 x0 = x0(U);
                    ei8Var.setHasSpoiler(x0 != null && x0.M);
                    ei8Var.setHighQuality(x0 != null && x0.c());
                    if ((eVar2 instanceof yv1) && w22Var.a3) {
                        ei8Var.e(x0 != null ? arrayList.indexOf(Integer.valueOf(x0.C)) : -1, x0 != null && hashMap.containsKey(Integer.valueOf(x0.C)), true);
                    } else {
                        ei8Var.e(-1, x0 != null && hashMap.containsKey(Integer.valueOf(x0.C)), true);
                    }
                }
                i++;
            }
            r62 r62Var2 = this.N;
            int childCount2 = r62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = r62Var2.getChildAt(i2);
                if (childAt2 instanceof ei8) {
                    ei8 ei8Var2 = (ei8) childAt2;
                    int U2 = RecyclerView.U(childAt2);
                    if (h72Var.f && U2 > this.a1) {
                        U2--;
                    }
                    if (h72Var.d && this.o1 == this.p1) {
                        U2--;
                    }
                    bw6 x02 = x0(U2);
                    ei8Var2.setHasSpoiler(x02 != null && x02.M);
                    ei8Var2.setHighQuality(x02 != null && x02.c());
                    if ((eVar2 instanceof yv1) && w22Var.a3) {
                        ei8Var2.e(x02 != null ? arrayList.indexOf(Integer.valueOf(x02.C)) : -1, x02 != null && hashMap.containsKey(Integer.valueOf(x02.C)), true);
                    } else {
                        ei8Var2.e(-1, x02 != null && hashMap.containsKey(Integer.valueOf(x02.C)), true);
                    }
                }
            }
        }
    }

    public final void a1(boolean z) {
        TextView textView = this.E0;
        if (textView != null) {
            w22 w22Var = this.d;
            byte b = w22Var.c2;
            vy0 vy0Var = w22Var.y2;
            if (b != 0 || w22Var.f2 || w22Var.L0) {
                return;
            }
            HashMap hashMap = V1;
            Iterator it = hashMap.entrySet().iterator();
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                if (((bw6) ((Map.Entry) it.next()).getValue()).b) {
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
                textView.setText(fj6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    vy0Var.setText(fj6.G(max, "PhotosSelected", new Object[0]));
                }
            } else if (z3) {
                textView.setText(fj6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    vy0Var.setText(fj6.G(max, "MediaSelected", new Object[0]));
                }
            } else {
                textView.setText(fj6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    vy0Var.setText(fj6.G(max, "VideosSelected", new Object[0]));
                }
            }
            w22Var.Q0 = max > 1;
            w22Var.D(true);
            this.e0 = max;
        }
    }

    public final int b1(View view) {
        ci9 W;
        h72 h72Var;
        int Q;
        if (!(view.getLayoutParams() instanceof oh9) || (W = this.T.W(view)) == null) {
            return TLObject.FLAG_31;
        }
        int i = W.f;
        if (i == 0) {
            int b = W.b();
            return (b == -1 || (Q = (h72Var = this.V).Q(b)) < 0 || Q >= h72Var.s - h72Var.r) ? TLObject.FLAG_31 : Q;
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

    @Override // k22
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
                if (obj3 instanceof bw6) {
                    bw6 clone = ((bw6) obj3).clone();
                    CharSequence[] charSequenceArr = {editable};
                    clone.n = zz6.e0(t9f.w0).Z(charSequenceArr, false, true);
                    clone.a = charSequenceArr[0];
                    obj = clone;
                } else {
                    boolean z = obj3 instanceof fw6;
                    obj = obj3;
                    if (z) {
                        fw6 clone2 = ((fw6) obj3).clone();
                        CharSequence[] charSequenceArr2 = {editable};
                        clone2.n = zz6.e0(t9f.w0).Z(charSequenceArr2, false, true);
                        clone2.I = charSequenceArr2[0];
                        obj = clone2;
                    }
                }
                hashMap.put(obj2, obj);
            }
            i++;
        }
    }

    @Override // k22
    public final void c0(ur urVar) {
        urVar.d(this.s0 || this.q0 || !this.V.e || this.j1 || this.k1);
        c72 c72Var = this.h0;
        urVar.d((c72Var == null || !c72Var.isInited() || this.f0) ? false : true);
        urVar.d(this.h0 != null);
    }

    @Override // k22
    public final boolean d() {
        return !this.q0;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.u4) {
            l0(false);
        }
    }

    @Override // k22
    public final boolean e() {
        Iterator it = V1.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof bw6) {
                if (((bw6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof fw6) && ((fw6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // k22
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, rectF, this.T, true);
        h(canvas, rectF, this.W, false);
    }

    public final int f0(bw6 bw6Var, int i) {
        Integer valueOf = Integer.valueOf(bw6Var.C);
        HashMap hashMap = V1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = W1;
        if (containsKey) {
            bw6Var.N = 0L;
            bw6Var.M = false;
            bw6Var.O = null;
            bw6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            a1(false);
            Y0();
            if (i >= 0) {
                bw6Var.e();
                this.F1.X(i);
            }
            return indexOf;
        }
        bw6Var.N = getStarsPrice();
        bw6Var.M = getStarsPrice() > 0;
        bw6Var.R = false;
        if (z0()) {
            bw6Var.O = Boolean.valueOf(!j0());
        }
        bw6Var.z = Boolean.valueOf(bw6Var.c());
        boolean n0 = n0(true);
        hashMap.put(valueOf, bw6Var);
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
        r62 r62Var = this.T;
        jg9 fastScroll = r62Var.getFastScroll();
        if (f > 0.0f) {
            fastScroll.setIsVisible(this.V.E(r62Var));
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<jg9, Float>) View.ALPHA, fastScroll.getAlpha(), f);
        this.J1 = ofFloat;
        ofFloat.setDuration(100L);
        this.J1.start();
    }

    public List<Object> getAllPhotosArray() {
        my4 my4Var = this.o1;
        ArrayList arrayList = U1;
        return my4Var != null ? new ez4(arrayList, this.o1.e, Y1) : !arrayList.isEmpty() ? arrayList : new ArrayList(0);
    }

    @Override // k22
    public int getButtonsHideOffset() {
        return this.d.N0() + super.getButtonsHideOffset();
    }

    public float getCameraOpenProgress() {
        return this.t0;
    }

    @Override // k22
    public int getCurrentItemTop() {
        if (C0()) {
            return this.Q1;
        }
        r62 r62Var = this.T;
        int childCount = r62Var.getChildCount();
        h64 h64Var = this.W;
        if (childCount <= 0) {
            int paddingTop = r62Var.getPaddingTop();
            this.Q1 = paddingTop;
            r62Var.setTopGlowOffset(paddingTop);
            h64Var.setTranslationY(0.0f);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = r62Var.getChildAt(0);
        mg9 mg9Var = (mg9) r62Var.J(childAt);
        int top = childAt.getTop() - this.S1;
        int M = nm.M(7.0f);
        if (top < nm.M(7.0f) || mg9Var == null || mg9Var.b() != 0) {
            top = M;
        }
        h64Var.setTranslationY(r62Var.getTranslationY() + ((((getMeasuredHeight() - top) - nm.M(50.0f)) - h64Var.getMeasuredHeight()) / 2.0f) + top);
        r62Var.setTopGlowOffset(top);
        this.Q1 = top;
        return top;
    }

    @Override // k22
    public int getFirstOffset() {
        return nm.M(56.0f) + getListTopPadding();
    }

    @Override // k22
    public r22 getHeaderSpec() {
        r22 headerSpec = super.getHeaderSpec();
        e62 e62Var = null;
        TextView textView = this.R;
        headerSpec.a = textView != null ? textView.getText() : null;
        ArrayList arrayList = this.q1;
        if (arrayList != null && !arrayList.isEmpty()) {
            e62Var = this.I1;
        }
        headerSpec.b = e62Var;
        this.d.c0(headerSpec, false);
        return headerSpec;
    }

    @Override // k22
    public int getListTopPadding() {
        return this.T.getPaddingTop();
    }

    @Override // k22
    public int getSelectedItemsCount() {
        return W1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return V1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof bw6) {
                bw6 bw6Var = (bw6) obj;
                if (!bw6Var.b && bw6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof bw6) {
                bw6 bw6Var = (bw6) obj;
                if (bw6Var.c() && !bw6Var.b && bw6Var.s == null) {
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
            return ((bw6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    public final void h0() {
        int i;
        c72 c72Var = this.h0;
        if (c72Var != null) {
            if (!this.q0) {
                c72Var.setTranslationX(this.m0[0]);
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
            nm.h3(new bz1(this, layoutParams, (byte) 21));
        }
    }

    @Override // k22
    public final void i() {
        boolean z = this.C1;
        int i = z ? yle.Qg : yle.d5;
        int i2 = yle.W6;
        ule uleVar = this.c;
        this.W.setTextColor(yle.u0(i2, uleVar));
        int i3 = yle.u5;
        r62 r62Var = this.T;
        ane.H(r62Var, i3, uleVar);
        r62Var.N(0);
        ane.X(this.R, i, uleVar);
        int u0 = yle.u0(z ? yle.Qg : yle.y8, uleVar);
        w62 w62Var = this.Q;
        w62Var.P(u0, false);
        w62Var.P(yle.u0(z ? yle.Qg : yle.y8, uleVar), true);
        w62Var.J(yle.u0(z ? yle.Sg : yle.A8, uleVar));
        yle.B1(yle.u0(i, uleVar), this.S);
        int i4 = this.d.i4;
        int childCount = r62Var.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = r62Var.getChildAt(i5);
            if (childAt instanceof ei8) {
                ((ei8) childAt).setUnderColor(i4);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [int[], java.io.Serializable] */
    public final void i0() {
        py4 py4Var;
        int i;
        int i2;
        my4 my4Var;
        my4 my4Var2;
        if (this.s1 == null) {
            return;
        }
        if (PhotoViewer.s0().W0() && !MediaController.Q1) {
            nm.i3(this.t1, 500L);
            return;
        }
        oz4 oz4Var = this.s1;
        cp cpVar = null;
        this.s1 = null;
        my4 my4Var3 = this.o1;
        boolean z = my4Var3 == this.p1;
        h72 h72Var = this.V;
        Object[] P = h72Var.P();
        s32 s32Var = this.U;
        int K0 = s32Var.K0();
        View m = K0 != -1 ? s32Var.m(K0) : null;
        r62 r62Var = this.T;
        if (m != null) {
            i = nh9.y(m) - r62Var.getPaddingTop();
            if (K0 < P.length) {
                Object obj = P[K0];
                if ((obj instanceof py4) && (my4Var2 = this.o1) != null) {
                    py4[] py4VarArr = my4Var2.e;
                    if (py4VarArr.length > 0 && obj != py4VarArr[0]) {
                        py4Var = (py4) obj;
                    }
                }
            }
            py4Var = null;
        } else {
            py4Var = null;
            i = 0;
            K0 = -1;
        }
        this.r1 = oz4Var;
        Y1.q2(oz4Var, new ay1((byte) 11));
        my4 my4Var4 = oz4Var == null ? null : P0() ? oz4Var.e : oz4Var.f;
        this.p1 = my4Var4;
        my4 my4Var5 = this.o1;
        w22 w22Var = this.d;
        if (my4Var5 == null || z || (w22Var != null && w22Var.K0)) {
            this.o1 = my4Var4;
        } else {
            my4 d = oz4Var.d(my4Var5);
            this.o1 = d != null ? d : this.p1;
            if (d == null) {
                this.R.setText(fj6.M0(2131752162, null));
            }
        }
        this.v1 = false;
        this.W.c();
        boolean z2 = my4Var3 != null && (my4Var = this.o1) != null && my4Var3.a == my4Var.a && my4Var3.b == my4Var.b;
        boolean z3 = r62Var.K && w22Var.isShowing() && w22Var.K1 == this;
        if (z2 && z3) {
            py4[] py4VarArr2 = my4Var3.e;
            py4[] py4VarArr3 = this.o1.e;
            ny4 ny4Var = new ny4();
            ny4Var.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= py4VarArr2.length && i4 >= py4VarArr3.length) {
                    break;
                }
                if (i3 < py4VarArr2.length && i4 < py4VarArr3.length) {
                    py4 py4Var2 = py4VarArr2[i3];
                    py4 py4Var3 = py4VarArr3[i4];
                    if (py4Var2 != py4Var3) {
                        int a = py4.a(py4Var2, py4Var3);
                        if (a == 0) {
                            if (!py4Var2.c(py4Var3)) {
                                ny4Var.a(2, i4, 1);
                            }
                        } else if (a < 0) {
                            ny4Var.a(0, i4, 1);
                            i3++;
                        } else {
                            ny4Var.a(1, i4, 1);
                            i4++;
                        }
                    }
                    i3++;
                    i4++;
                } else if (i3 < py4VarArr2.length) {
                    ny4Var.a(0, i4, py4VarArr2.length - i3);
                    i3 = py4VarArr2.length;
                } else {
                    ny4Var.a(1, i4, py4VarArr3.length - i4);
                    i4 = py4VarArr3.length;
                }
            }
            cpVar = new cp(ny4Var.a, ny4Var.b, ny4Var.c, (int[]) ny4Var.e);
        }
        Object[] P2 = h72Var.P();
        if (cpVar == null || cpVar.d + cpVar.e > 300) {
            i2 = 0;
            h72Var.f();
        } else {
            i2 = 0;
            p88.a(new t62(P, P2), false).c(h72Var);
            h72Var.m(0, h72Var.b());
        }
        if (K0 != -1 && z2 && z3 && !C0()) {
            if (py4Var != null) {
                while (true) {
                    if (i2 >= P2.length) {
                        break;
                    }
                    Object obj2 = P2[i2];
                    if ((obj2 instanceof py4) && ((py4) obj2).d(py4Var)) {
                        K0 = i2;
                        break;
                    }
                    i2++;
                }
            }
            if (K0 < P2.length) {
                s32Var.g1(K0, i);
            }
        }
        this.P.f();
        U0();
    }

    @Override // k22
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.W);
    }

    public final void l0(boolean z) {
        h72 h72Var;
        w22 w22Var = this.d;
        boolean z2 = w22Var.Z0;
        org.telegram.ui.ActionBar.e eVar = w22Var.n1;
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
        if (apa.t0) {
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
                if (z || apa.L0) {
                    CameraController.getInstance().initCamera(null);
                }
                z5 = CameraController.getInstance().isCameraInitied();
                this.i1 = z5;
            }
        } else {
            this.i1 = false;
        }
        if ((z3 != z5 || z4 != this.j1) && (h72Var = this.V) != null) {
            h72Var.f();
        }
        if (w22Var.Z0 || !w22Var.isShowing() || !this.i1 || w22Var.f.b == 0 || this.q0) {
            return;
        }
        R0();
    }

    public final void m0() {
        ci9 N;
        float[] fArr;
        if (PhotoViewer.D0() && PhotoViewer.s0().r5 != null && PhotoViewer.s0().r5.c0) {
            return;
        }
        c72 c72Var = this.h0;
        if (c72Var != null) {
            c72Var.invalidateOutline();
        }
        int i = this.a1 - 1;
        r62 r62Var = this.T;
        ci9 N2 = r62Var.N(i);
        if (N2 != null) {
            N2.a.invalidateOutline();
        }
        if ((!this.V.d || !this.i1 || this.o1 != this.p1) && (N = r62Var.N(0)) != null) {
            N.a.invalidateOutline();
        }
        c72 c72Var2 = this.h0;
        if (c72Var2 != null) {
            c72Var2.invalidate();
        }
        w22 w22Var = this.d;
        a72 a72Var = this.j0;
        if (a72Var != null) {
            ((ViewGroup.MarginLayoutParams) a72Var.getLayoutParams()).topMargin = nm.M(2.0f) + w22Var.W.c;
        }
        if (this.i1) {
            int childCount = r62Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.m0;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = r62Var.getChildAt(i2);
                if (!(childAt instanceof xh8)) {
                    i2++;
                } else if (childAt.isAttachedToWindow()) {
                    float y = getY() + r62Var.getY() + childAt.getY();
                    float y2 = w22Var.d.getY() + y;
                    float x = (w22Var.d.getX() + (getX() + (r62Var.getX() + childAt.getX()))) - w22Var.W.b;
                    w22Var.S();
                    yz yzVar = w22Var.i3;
                    float f = yzVar.F > 0.0f ? yzVar.E : yzVar.u;
                    bd1 bd1Var = w22Var.J4;
                    if (bd1Var != null && bd1Var.g()) {
                        f = Math.max(f, w22Var.J4.e() + w22Var.J4.getY());
                    }
                    float f2 = y < f ? f - y : 0.0f;
                    if (f2 != this.o0) {
                        this.o0 = f2;
                        c72 c72Var3 = this.h0;
                        if (c72Var3 != null) {
                            c72Var3.invalidateOutline();
                            this.h0.invalidate();
                        }
                    }
                    float f3 = yzVar.H > 0.0f ? yzVar.G : yzVar.e;
                    bd1 bd1Var2 = w22Var.J4;
                    if (bd1Var2 != null) {
                        f3 -= bd1Var2.d() - nm.M(6.0f);
                    }
                    float measuredHeight = childAt.getMeasuredHeight() + this.b1.b;
                    if (y + measuredHeight > f3) {
                        this.p0 = Math.min(-nm.M(5.0f), y - f3) + measuredHeight;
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
                c72 c72Var4 = this.h0;
                if (c72Var4 != null) {
                    c72Var4.invalidateOutline();
                    this.h0.invalidate();
                }
            }
            fArr[0] = nm.M(-400.0f);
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
                if (!(obj instanceof bw6)) {
                    break;
                }
                f0((bw6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean o0(bw6 bw6Var) {
        boolean z = this.L0;
        ule uleVar = this.c;
        w22 w22Var = this.d;
        if (z || !bw6Var.b) {
            if (this.M0 || bw6Var.b) {
                return false;
            }
            if (!w22Var.K()) {
                mob.w(null, 2131749201, new v41(w22Var.B2, uleVar), null);
                return true;
            }
        } else if (!w22Var.K()) {
            mob.w(null, 2131749197, new v41(w22Var.B2, uleVar), null);
            return true;
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.n1 != i5) {
            this.n1 = i5;
            h72 h72Var = this.V;
            if (h72Var != null) {
                h72Var.f();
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
        String M0 = fj6.M0(2131751077, null);
        a8 a8Var = this.w1;
        a8Var.setText(M0);
        a8Var.setAnimatedIcon(R.raw.photo_spoiler);
        this.d.t2.T(1);
        HashMap hashMap = V1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((bw6) ((Map.Entry) it.next()).getValue()).e();
            }
            hashMap.clear();
            W1.clear();
        }
        ArrayList arrayList = U1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                bw6 bw6Var = (bw6) arrayList.get(i);
                new File(bw6Var.I).delete();
                if (bw6Var.h != null) {
                    new File(bw6Var.h).delete();
                }
                if (bw6Var.c != null) {
                    new File(bw6Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.V.f();
        this.P.f();
    }

    @Override // k22
    public final int r() {
        return 1;
    }

    public final void r0(boolean z) {
        c72 c72Var;
        if (this.H0 || this.h0 == null) {
            return;
        }
        int i = this.Z0;
        int[] iArr = this.u0;
        iArr[1] = i;
        iArr[2] = (i << 1) + this.b1.b;
        Runnable runnable = this.C0;
        if (runnable != null) {
            nm.r(runnable);
            this.C0 = null;
        }
        nm.n3(this.d, ((double) nm.B(yle.u0(yle.U6, this.c))) > 0.721d);
        TextView textView = this.E0;
        r62 r62Var = this.N;
        ie ieVar = this.y0;
        r62 r62Var2 = this.T;
        ImageView[] imageViewArr = this.k0;
        e5g e5gVar = this.A0;
        if (z) {
            this.L1 = this.h0.getTranslationY();
            this.s0 = true;
            if (r62Var2 != null) {
                r62Var2.invalidate();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(ieVar, (Property<ie, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(e5gVar, (Property<e5g, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(r62Var, (Property<r62, Float>) property, 0.0f));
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
            animatorSet.setInterpolator(i63.f);
            animatorSet.addListener(new q62(this, (byte) 3));
            animatorSet.start();
        } else {
            this.K1 = false;
            setAlertKeepScreenOn(false);
            setCameraOpenProgress(0.0f);
            iArr[0] = 0;
            setCameraOpenProgress(0.0f);
            ieVar.setAlpha(0.0f);
            ieVar.setVisibility(8);
            e5gVar.setAlpha(0.0f);
            e5gVar.setTag(null);
            e5gVar.setVisibility(8);
            r62Var.setAlpha(0.0f);
            textView.setAlpha(0.0f);
            r62Var.setVisibility(8);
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
            c72 c72Var2 = this.h0;
            if (c72Var2 != null) {
                c72Var2.setFpsLimit(30);
                this.h0.setSystemUiVisibility(1024);
            }
            if (r62Var2 != null) {
                r62Var2.invalidate();
            }
        }
        c72 c72Var3 = this.h0;
        if (c72Var3 != null) {
            c72Var3.setImportantForAccessibility(0);
        }
        r62Var2.setImportantForAccessibility(0);
        if (tuh.e(360928) || (c72Var = this.h0) == null) {
            return;
        }
        c72Var.showTexture(false, z);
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
        xd5 xd5Var = this.d1.c;
        return nm.V1(xd5Var.v >= 5 ? 0.85f : 1.0f, xd5Var.w >= 5 ? 0.85f : 1.0f, xd5Var.G);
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
        w22 w22Var = this.d;
        w22Var.getClass();
        uz uzVar = w22Var.b;
        float width = uzVar.getWidth();
        float height = uzVar.getHeight();
        float[] fArr = this.m0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.L1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h0.getLayoutParams();
        float textureHeight = this.h0.getTextureHeight(f2, f3) / this.h0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.K1;
        c72 c72Var = this.h0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            c72Var.getTextureView().setScaleX(f10);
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
            c72Var.getTextureView().setScaleX(1.0f);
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
                bw6 bw6Var = (bw6) ((Map.Entry) it.next()).getValue();
                bw6Var.N = j;
                bw6Var.M = j > 0;
                bw6Var.R = false;
            }
        }
        O(getSelectedItemsCount());
        if (n0(false)) {
            Z0();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        w22 w22Var = this.d;
        if (w22Var.H == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            r62 r62Var = this.T;
            int childCount = r62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = r62Var.getChildAt(i);
                if (childAt instanceof ei8) {
                    ((ei8) childAt).setMarkPulse(1.0f + f2);
                }
            }
        }
        super.setTranslationY(f);
        w22Var.d.invalidate();
        invalidate();
    }

    @Override // k22
    public final void t() {
        m0();
        invalidate();
    }

    public final int t0(int i) {
        int i2 = this.g1;
        int M = nm.M(2.0f);
        int M2 = nm.M(2.0f);
        int max = Math.max(1, i);
        return Math.max(Math.min(1, M2), Math.min(M2, Math.round(Math.max(0, (Math.max(0, i2 - (Math.max(M, M2) << 1)) - ((max - 1) * M2)) / max) * 0.017857144f)));
    }

    @Override // k22
    public final void u() {
        m0();
        c72 c72Var = this.h0;
        if (c72Var != null) {
            c72Var.invalidateOutline();
            this.h0.invalidate();
        }
        invalidate();
    }

    public final float u0(View view) {
        w22 w22Var = this.d;
        yz yzVar = w22Var.i3;
        return nm.V1(w22Var.d.getY() + (yzVar.H > 0.0f ? yzVar.G : yzVar.e), w22Var.b.getHeight(), this.t0) - view.getY();
    }

    @Override // k22
    public final boolean v(MotionEvent motionEvent) {
        c72 c72Var;
        if (!this.s0) {
            if (this.q0 && motionEvent != null) {
                boolean z = this.V0;
                e5g e5gVar = this.A0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.T0;
                    e5gVar.getHitRect(rect);
                    if (e5gVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    r62 r62Var = this.N;
                    TextView textView = this.E0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.k0;
                    ie ieVar = this.y0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.R0 && motionEvent.getPointerCount() == 2 && !this.X0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (this.S0) {
                                if (this.h0 != null) {
                                    float M = (hypot - this.P0) / nm.M(100.0f);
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
                                    e5gVar.b(false, f);
                                    this.d.d.invalidate();
                                    this.h0.setZoom(this.Q0);
                                    S0(true);
                                    return true;
                                }
                            } else if (Math.abs(hypot - this.P0) >= nm.d1(false, 0.4f)) {
                                this.P0 = hypot;
                                this.S0 = true;
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f3 = y - this.U0;
                            if (this.W0) {
                                if (Math.abs(f3) > nm.d1(false, 0.4f)) {
                                    this.W0 = false;
                                    this.X0 = true;
                                    return true;
                                }
                            } else if (this.X0 && (c72Var = this.h0) != null) {
                                c72Var.setTranslationY(c72Var.getTranslationY() + f3);
                                this.U0 = y;
                                e5gVar.setTag(null);
                                Runnable runnable = this.C0;
                                if (runnable != null) {
                                    nm.r(runnable);
                                    this.C0 = null;
                                }
                                if (ieVar.getTag() == null) {
                                    ieVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(ieVar, (Property<ie, Float>) property, 0.0f), ObjectAnimator.ofFloat(e5gVar, (Property<e5g, Float>) property, 0.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(r62Var, (Property<r62, Float>) property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(i63.f);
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
                            c72 c72Var2 = this.h0;
                            if (c72Var2 != null) {
                                if (Math.abs(c72Var2.getTranslationY()) > this.h0.getMeasuredHeight() / 6.0f) {
                                    r0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<c72, Float>) View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(ieVar, (Property<ie, Float>) property, 1.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(r62Var, (Property<r62, Float>) property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.x0);
                                animatorSet2.start();
                                ieVar.setTag(null);
                                return true;
                            }
                        } else {
                            c72 c72Var3 = this.h0;
                            if (c72Var3 != null && !this.S0) {
                                c72Var3.getLocationOnScreen(this.n0);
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
        w22 w22Var = this.d;
        yz yzVar = w22Var.i3;
        return nm.V1(w22Var.d.getY() + (yzVar.F > 0.0f ? yzVar.E : yzVar.u), 0.0f, this.t0) - view.getY();
    }

    @Override // k22
    public final void w() {
        ex7.e().n(this, ex7.u4);
        sz4.a().c(this.u1);
        nm.r(this.t1);
        this.s1 = null;
    }

    public final ei8 w0(int i) {
        r62 r62Var = this.T;
        int childCount = r62Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = r62Var.getChildAt(i2);
            if (childAt.getTop() < r62Var.getMeasuredHeight() - this.d.i0() && (childAt instanceof ei8)) {
                ei8 ei8Var = (ei8) childAt;
                if (ei8Var.getImageView().getTag() != null && ((Integer) ei8Var.getImageView().getTag()).intValue() == i) {
                    return ei8Var;
                }
            }
        }
        return null;
    }

    @Override // k22
    public final boolean x() {
        if (this.s0) {
            return true;
        }
        if (this.q0) {
            r0(true);
            return true;
        }
        vd5 vd5Var = this.d1;
        if (vd5Var != null) {
            vd5Var.c();
        }
        A0(true);
        return false;
    }

    public final bw6 x0(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = U1;
        int size = arrayList.size();
        if (i < size) {
            return (bw6) arrayList.get(i);
        }
        int i2 = i - size;
        my4 my4Var = this.o1;
        if (my4Var == null) {
            return null;
        }
        py4[] py4VarArr = my4Var.e;
        if (i2 < py4VarArr.length) {
            return Y1.I1(py4VarArr[i2]);
        }
        return null;
    }

    @Override // k22
    public final void y(int i) {
        A0((i == 0 || i == 2) ? false : true);
    }

    public final int y0(int i, int i2, int i3) {
        int t0;
        if (this.k1) {
            t0 = nm.M(400.0f);
        } else {
            h72 h72Var = this.V;
            int b = h72Var.b() - 1;
            if (this.K0 && !this.k1 && h72Var.e && !this.j1) {
                int i4 = h72Var.s;
                b = i4 + (i4 <= i ? 0 : 1);
            }
            t0 = (t0(i) + i2) * ((int) Math.ceil(b / i));
        }
        boolean z = this.r;
        w22 w22Var = this.d;
        return Math.max(0, (((i3 - (z ? 0 : w22Var.W.c)) - this.f) - (nm.M(6.0f) + w22Var.N0())) - t0);
    }
}
