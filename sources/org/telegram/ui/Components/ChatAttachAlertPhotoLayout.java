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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ChatAttachAlertPhotoLayout extends t02 implements fq7 {
    public static boolean T1;
    public static final ArrayList U1 = new ArrayList();
    public static final HashMap V1 = new HashMap();
    public static final ArrayList W1 = new ArrayList();
    public static int X1 = -1;
    public static final kg4 Y1 = new kg4((byte) 3);
    public final qcg A0;
    public final c8 A1;
    public AnimatorSet B0;
    public final j67 B1;
    public Runnable C0;
    public final boolean C1;
    public Boolean D0;
    public final ep D1;
    public final TextView E0;
    public boolean E1;
    public final TextView F0;
    public final d52 F1;
    public final ImageView G0;
    public final mi G1;
    public boolean H0;
    public vp6 H1;
    public boolean I0;
    public final n42 I1;
    public boolean J0;
    public ObjectAnimator J1;
    public boolean K0;
    public boolean K1;
    public boolean L0;
    public float L1;
    public final boolean M;
    public boolean M0;
    public float M1;
    public final a52 N;
    public boolean N0;
    public float N1;
    public final nt O;
    public boolean O0;
    public float O1;
    public final p52 P;
    public float P0;
    public float P1;
    public final f52 Q;
    public float Q0;
    public int Q1;
    public final TextView R;
    public boolean R0;
    public ViewPropertyAnimator R1;
    public final Drawable S;
    public boolean S0;
    public int S1;
    public final a52 T;
    public final Rect T0;
    public final b22 U;
    public float U0;
    public final p52 V;
    public boolean V0;
    public final q24 W;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public int Z0;
    public final d99 a0;
    public int a1;
    public int b0;
    public final b12 b1;
    public boolean c0;
    public int c1;
    public byte d0;
    public final f95 d1;
    public int e0;
    public final j95 e1;
    public boolean f0;
    public final b12 f1;
    public AnimatorSet g0;
    public int g1;
    public k52 h0;
    public int h1;
    public final l52 i0;
    public boolean i1;
    public final i52 j0;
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
    public cu4 o1;
    public float p0;
    public cu4 p1;
    public boolean q0;
    public ArrayList q1;
    public boolean r0;
    public ev4 r1;
    public boolean s0;
    public ev4 s1;
    public float t0;
    public final n42 t1;
    public final int[] u0;
    public final m52 u1;
    public int v0;
    public boolean v1;
    public x42 w0;
    public final c8 w1;
    public final DecelerateInterpolator x0;
    public final c8 x1;
    public final ke y0;
    public final c8 y1;
    public final ShutterButton z0;
    public final c8 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatAttachAlertPhotoLayout(f12 f12Var, Context context, boolean z, boolean z2, ave aveVar) {
        super(f12Var, aveVar, context);
        this.k0 = new ImageView[2];
        this.m0 = new float[2];
        this.n0 = new int[2];
        byte b = 5;
        this.u0 = new int[5];
        this.x0 = new DecelerateInterpolator(1.5f);
        this.D0 = null;
        this.T0 = new Rect();
        this.Z0 = pm.M(80.0f);
        byte b2 = 3;
        this.a1 = 3;
        this.b1 = new b12();
        this.f1 = new b12();
        byte b3 = 4;
        this.t1 = new n42(this, b3);
        m52 m52Var = new m52(this);
        this.u1 = m52Var;
        final byte b4 = 1;
        this.v1 = true;
        this.D1 = new ep((int[]) null);
        this.F1 = new d52(this);
        this.I1 = new n42(this, b);
        byte b5 = 0;
        this.Q1 = 0;
        this.C1 = z;
        this.M = z2;
        ArrayList arrayList = iv4.a().c;
        if (!arrayList.contains(m52Var)) {
            arrayList.add(m52Var);
        }
        jq7.e().b(this, jq7.u4);
        pz pzVar = f12Var.b;
        f12 f12Var2 = this.d;
        this.E1 = f12Var2.c2 != 0;
        f52 f52Var = new f52(this, context, f12Var2.j2.y(), aveVar, (byte) 0);
        this.Q = f52Var;
        f52Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.R = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = eve.d5;
        fwe.X(textView, i, aveVar);
        textView.setText(md6.M0(2131752162, null));
        textView.setTypeface(pm.o());
        Drawable e = b50.e(context, R.drawable.ic_arrow_drop_down);
        this.S = e;
        fwe.x(this, e, i, aveVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, pm.M(10.0f), 0);
        f52Var.addView(textView, f2i.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.D(true);
        l0(false);
        j67 j67Var = new j67(context, R.raw.position_below, md6.M0(2131752503, null), R.raw.position_above, md6.M0(2131752502, null), aveVar);
        this.B1 = j67Var;
        j67Var.a(!this.d.k1, false);
        this.A1 = this.d.t2.e(7, R.drawable.msg_view_file, md6.M0(2131753910, null));
        this.d.t2.a(5);
        this.d.t2.e(4, R.drawable.msg_openin, md6.M0(2131747328, null));
        this.x1 = this.d.t2.e(1, R.drawable.msg_filehq, md6.M0(2131745108, null));
        this.d.t2.e(0, R.drawable.msg_ungroup, md6.M0(2131745107, null));
        this.d.t2.a(6);
        this.w1 = this.d.t2.e(3, R.drawable.msg_spoiler, md6.M0(2131751077, null));
        this.y1 = this.d.t2.e(2, R.drawable.menu_quality_hd, md6.M0(2131745144, null));
        t7 t7Var = this.d.t2;
        t7Var.q();
        j67Var.setMinimumWidth(pm.M(196.0f));
        byte b6 = 8;
        j67Var.setTag(8);
        t7Var.b.addView(j67Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) j67Var.getLayoutParams();
        if (md6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = pm.M(48.0f);
        j67Var.setLayoutParams(layoutParams);
        j67Var.setOnClickListener(new v6(t7Var, b2));
        this.z1 = this.d.t2.e(9, R.drawable.menu_feature_paid, md6.M0(2131747262, null));
        this.d.t2.setFitSubItems(true);
        a52 a52Var = new a52(this, context, aveVar, b4);
        this.T = a52Var;
        a52Var.setFastScrollEnabled(1);
        a52Var.setFastScrollVisible(true);
        a52Var.getFastScroll().setAlpha(0.0f);
        a52Var.getFastScroll().a = false;
        a52Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        a52Var.getFastScroll().setClipToOutline(true);
        a52Var.getFastScroll().l0 = this.d.N0();
        p52 p52Var = new p52(this, context, z2);
        this.V = p52Var;
        a52Var.setAdapter(p52Var);
        a52Var.j(new g52(this, b5));
        q89 b7 = a52Var.getRecycledViewPool().b(0);
        b7.b = (byte) 120;
        ArrayList arrayList2 = b7.a;
        while (arrayList2.size() > 120) {
            vd4.w(1, arrayList2);
        }
        this.T.i(new n52(this));
        this.T.i(new ys(this.b1, b6));
        a52 a52Var2 = this.T;
        l52 l52Var = new l52(this, a52Var2);
        this.i0 = l52Var;
        a52Var2.i(l52Var);
        p52 p52Var2 = this.V;
        for (int i2 = 0; i2 < 8; i2++) {
            p52Var2.h.add(p52Var2.M());
        }
        p52Var2.getClass();
        this.T.setClipToPadding(false);
        this.T.setItemAnimator(null);
        this.T.setLayoutAnimation(null);
        this.T.setVerticalScrollBarEnabled(false);
        fwe.H(this.T, eve.u5, aveVar);
        addView(this.T, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.T.setOnScrollListener(new x91(this, b4));
        b22 b22Var = new b22(this, this.a1, b4);
        this.U = b22Var;
        b22Var.O = new rv(this, b3);
        this.T.setLayoutManager(b22Var);
        a52 a52Var3 = this.T;
        mi miVar = new mi(this, z2, aveVar, b);
        this.G1 = miVar;
        a52Var3.setOnItemClickListener(miVar);
        this.T.setOnItemLongClickListener(new o42(this, (byte) 2));
        d99 d99Var = new d99(new mm9((Object) this, (byte) 21));
        this.a0 = d99Var;
        this.T.k(d99Var);
        a52 a52Var4 = this.T;
        pk6 pk6Var = new pk6(this, (byte) 20);
        int[] iArr = new int[5];
        for (int i3 = 0; i3 < 5; i3++) {
            iArr[i3] = 2 + i3;
        }
        f95 f95Var = new f95(a52Var4, pk6Var, new h95(iArr));
        this.d1 = f95Var;
        a52 a52Var5 = this.T;
        this.e1 = new j95(a52Var5, f95Var, new t25(this));
        a52Var5.k(f95Var.d);
        setBlur3Capture(this.T);
        this.n = true;
        q24 q24Var = new q24(context, aveVar);
        this.W = q24Var;
        q24Var.setText(md6.M0(2131747716, null));
        q24Var.setOnTouchListener(null);
        q24Var.setTextSize(16);
        addView(q24Var, f2i.c(-2.0f, -1));
        if (this.v1) {
            q24Var.b();
        } else {
            q24Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        i52 i52Var = new i52(context, paint);
        this.j0 = i52Var;
        pm.Y3(i52Var, false, 1.0f, true, false);
        i52Var.setBackgroundResource(R.drawable.system);
        i52Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        i52Var.setTextSize(1, 15.0f);
        i52Var.setTypeface(pm.o());
        i52Var.setAlpha(0.0f);
        i52Var.setTextColor(-1);
        i52Var.setPadding(pm.M(24.0f), pm.M(5.0f), pm.M(10.0f), pm.M(5.0f));
        pzVar.addView(i52Var, f2i.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        ke keVar = new ke((byte) 12, context, (Object) this);
        this.y0 = keVar;
        keVar.setVisibility(8);
        keVar.setAlpha(0.0f);
        pzVar.addView(keVar, f2i.e(-1, jq7.J1, 83));
        TextView textView2 = new TextView(context);
        this.E0 = textView2;
        textView2.setBackgroundResource(R.drawable.photos_rounded);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(pm.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.photos_arrow, 0);
        textView2.setCompoundDrawablePadding(pm.M(4.0f));
        textView2.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        pzVar.addView(textView2, f2i.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: m42
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                k52 k52Var;
                k52 k52Var2;
                byte b8 = b4;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b9 = 0;
                switch (b8) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (k52Var = chatAttachAlertPhotoLayout.h0) != null && k52Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, pm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, -pm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(q33.f);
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
                        if (!chatAttachAlertPhotoLayout.H0 && (k52Var2 = chatAttachAlertPhotoLayout.h0) != null && k52Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new z42(chatAttachAlertPhotoLayout, b9));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        qcg qcgVar = new qcg(context);
        this.A0 = qcgVar;
        qcgVar.setVisibility(8);
        qcgVar.setAlpha(0.0f);
        pzVar.addView(qcgVar, f2i.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        qcgVar.setDelegate(new o42(this, (byte) 3));
        ShutterButton shutterButton = new ShutterButton(context);
        shutterButton.b = new DecelerateInterpolator();
        shutterButton.x = new wq9(shutterButton, (byte) 7);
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
        shutterButton.f = lia.a;
        this.z0 = shutterButton;
        keVar.addView(shutterButton, f2i.e(84, 84, 17));
        shutterButton.setDelegate(new y42(this, aveVar, pzVar));
        shutterButton.setFocusable(true);
        shutterButton.setContentDescription(md6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.G0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        keVar.addView(imageView, f2i.e(48, 48, 21));
        final byte b8 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: m42
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                k52 k52Var;
                k52 k52Var2;
                byte b82 = b8;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b9 = 0;
                switch (b82) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (k52Var = chatAttachAlertPhotoLayout.h0) != null && k52Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, pm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, -pm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(q33.f);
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
                        if (!chatAttachAlertPhotoLayout.H0 && (k52Var2 = chatAttachAlertPhotoLayout.h0) != null && k52Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new z42(chatAttachAlertPhotoLayout, b9));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setContentDescription(md6.M0(2131754747, null));
        int i4 = 0;
        while (i4 < b8) {
            this.k0[i4] = new ImageView(context);
            this.k0[i4].setScaleType(ImageView.ScaleType.CENTER);
            this.k0[i4].setVisibility(4);
            this.y0.addView(this.k0[i4], f2i.e(48, 48, 51));
            ImageView imageView2 = this.k0[i4];
            final Object[] objArr = null == true ? 1 : 0;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: m42
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    k52 k52Var;
                    k52 k52Var2;
                    byte b82 = objArr;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    byte b9 = 0;
                    switch (b82) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.T1;
                            if (!chatAttachAlertPhotoLayout.l0 && (k52Var = chatAttachAlertPhotoLayout.h0) != null && k52Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, pm.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property, -pm.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(q33.f);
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
                            if (!chatAttachAlertPhotoLayout.H0 && (k52Var2 = chatAttachAlertPhotoLayout.h0) != null && k52Var2.isInited()) {
                                chatAttachAlertPhotoLayout.r0 = false;
                                chatAttachAlertPhotoLayout.h0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new z42(chatAttachAlertPhotoLayout, b9));
                                duration.start();
                                break;
                            }
                            break;
                    }
                }
            });
            this.k0[i4].setContentDescription("flash mode " + i4);
            i4++;
            b8 = 2;
        }
        TextView textView3 = new TextView(context);
        this.F0 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setText(md6.M0(2131743621, null));
        textView3.setShadowLayer(pm.M(3.33333f), 0.0f, pm.M(0.666f), 1275068416);
        textView3.setPadding(pm.M(6.0f), 0, pm.M(6.0f), 0);
        this.y0.addView(textView3, f2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        a52 a52Var6 = new a52(this, context, aveVar, null == true ? 1 : 0);
        this.N = a52Var6;
        a52Var6.setVerticalScrollBarEnabled(true);
        p52 p52Var3 = new p52(this, context, false);
        this.P = p52Var3;
        a52Var6.setAdapter(p52Var3);
        for (int i5 = 0; i5 < 8; i5++) {
            p52Var3.h.add(p52Var3.M());
        }
        a52Var6.setClipToPadding(false);
        a52Var6.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        a52Var6.setItemAnimator(null);
        a52Var6.setLayoutAnimation(null);
        a52Var6.setOverScrollMode(2);
        a52Var6.setVisibility(4);
        a52Var6.setAlpha(0.0f);
        pzVar.addView(a52Var6, f2i.c(80.0f, -1));
        nt ntVar = new nt((byte) 3, null == true ? 1 : 0, null == true ? 1 : 0);
        this.O = ntVar;
        a52Var6.setLayoutManager(ntVar);
        a52Var6.setOnItemClickListener(new n5((byte) 2));
    }

    public static void D0() {
        if (iv4.a().d == null) {
            MediaController.M();
        }
    }

    public static void N0(ImageView imageView, String str) {
        str.getClass();
        switch (str) {
            case "on":
                imageView.setImageResource(R.drawable.flash_on);
                imageView.setContentDescription(md6.M0(2131754909, null));
                break;
            case "off":
                imageView.setImageResource(R.drawable.flash_off);
                imageView.setContentDescription(md6.M0(2131754910, null));
                break;
            case "auto":
                imageView.setImageResource(R.drawable.flash_auto);
                imageView.setContentDescription(md6.M0(2131754911, null));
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
            if (entry.getValue() instanceof vp6) {
                vp6 vp6Var = (vp6) entry.getValue();
                if (vp6Var.d() && vp6Var.i()) {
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
            if (!TextUtils.isEmpty(obj instanceof vp6 ? ((vp6) obj).a : obj instanceof zp6 ? ((zp6) obj).I : null)) {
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
            if ((entry.getValue() instanceof vp6) && ((vp6) entry.getValue()).d()) {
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
        l52 l52Var = this.i0;
        l52Var.m();
        l52Var.e = -1;
        k52 k52Var = this.h0;
        k52Var.setDelegate(null);
        k52Var.destroy(z, null);
        AnimatorSet animatorSet = this.g0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.g0 = null;
        }
        this.h0 = null;
        pm.i3(new nx1(this, k52Var, (byte) 20), 300L);
        this.r0 = false;
    }

    @Override // t02
    public final void B() {
        k52 k52Var = this.h0;
        if (k52Var != null) {
            k52Var.setVisibility(8);
        }
        for (Map.Entry entry : V1.entrySet()) {
            if (entry.getValue() instanceof vp6) {
                ((vp6) entry.getValue()).getClass();
            }
        }
        this.V.f();
    }

    public final boolean B0() {
        Activity X = pm.X(getContext());
        if (X == null) {
            X = this.d.n1.getParentActivity();
        }
        if (X != null) {
            return Build.VERSION.SDK_INT >= 33 ? (X.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && X.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true : X.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
        }
        return true;
    }

    @Override // t02
    public final void C() {
        f95 f95Var = this.d1;
        if (f95Var != null) {
            f95Var.c();
        }
        this.f0 = true;
        byte b = 0;
        boolean z = ((this.d.L1 instanceof x52) || this.q0) ? false : true;
        if (!z) {
            a52 a52Var = this.T;
            int childCount = a52Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                if (a52Var.getChildAt(i) instanceof ka8) {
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
        ViewPropertyAnimator withEndAction = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(q33.j).withEndAction(new n42(this, b));
        this.R1 = withEndAction;
        withEndAction.start();
        if (!z) {
            J0();
            return;
        }
        k52 k52Var = this.h0;
        A0(true);
        if (k52Var != null) {
            k52Var.setVisibility(4);
        }
    }

    public final boolean C0() {
        f95 f95Var = this.d1;
        return f95Var != null && f95Var.g();
    }

    @Override // t02
    public final void D(float f) {
        k52 k52Var = this.h0;
        if (k52Var != null) {
            k52Var.setAlpha(f);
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
        f12 f12Var = this.d;
        org.telegram.ui.ActionBar.e eVar = f12Var.n1;
        return ((eVar instanceof ku1) && ((ku1) eVar).k4 == 5) ? eVar.getMessagesController().r4.z0.f() - ((ku1) f12Var.n1).R6.size() : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:22|(1:24)|(1:29)|(6:31|(5:33|(1:35)|36|(1:38)|(1:40))|98|42|(1:97)|46)(1:99)|(1:96)(1:51)|52|53|54|55|(4:57|58|(2:60|61)|63)|64|65|66|67|68|69) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (op1.u(r13) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015e, code lost:
    
        xc4.g(r0, true);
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
        f12 f12Var = this.d;
        boolean z = f12Var.Z0;
        org.telegram.ui.ActionBar.e eVar = f12Var.n1;
        if (z) {
            return;
        }
        T1 = true;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        if (i == 0) {
            PhotoViewer.s0().U1(eVar.getParentActivity(), null, this.c);
            PhotoViewer s0 = PhotoViewer.s0();
            int i4 = f12Var.Z2;
            boolean z2 = f12Var.a3;
            s0.h = i4;
            s0.n = z2;
            Pair P0 = pm.P0(str);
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
                    vp6 vp6Var = new vp6(i6, str, ((Integer) P0.first).intValue(), false, i5, i3);
                    vp6Var.m(P0);
                    vp6Var.L = true;
                    I0(vp6Var, false, true);
                    return;
                }
            } catch (Exception unused2) {
                i2 = 0;
            }
            int i52 = i2;
            int i62 = X1;
            X1 = i62 - 1;
            vp6 vp6Var2 = new vp6(i62, str, ((Integer) P0.first).intValue(), false, i52, i3);
            vp6Var2.m(P0);
            vp6Var2.L = true;
            I0(vp6Var2, false, true);
            return;
        }
        if (i == 2) {
            if (i21.a) {
                xc4.b("pic path " + str);
            }
            if (intent != null && str != null && op1.u(str)) {
                intent = null;
            }
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    if (i21.a) {
                        xc4.b("video record uri " + data.toString());
                    }
                    str2 = pm.V0(data);
                    if (i21.a) {
                        xc4.b("resolved path = " + str2);
                    }
                    if (str2 != null) {
                    }
                }
                str2 = str;
                if (!(eVar instanceof ku1) || !((ku1) eVar).B()) {
                    pm.e(str);
                }
                str3 = null;
            } else {
                str2 = null;
                str3 = str;
            }
            String str4 = (str2 == null && str3 != null && op1.u(str3)) ? str3 : str2;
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
                xc4.g(e2, true);
            }
            try {
                mediaMetadataRetriever.setDataSource(str4);
                r13 = mediaMetadataRetriever.extractMetadata(9) != null ? (int) Math.ceil(Long.parseLong(r0) / 1000.0f) : 0L;
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                e = e3;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                xc4.g(e, true);
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                Bitmap q = u6a.q(1, str4);
                File file = new File(sc4.B(4), "-2147483648_" + yda.p() + ".jpg");
                q.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file));
                yda.z();
                int i7 = X1;
                X1 = i7 - 1;
                vp6 vp6Var3 = new vp6(i7, str4, 0, true, q.getWidth(), q.getHeight());
                vp6Var3.E = (int) r13;
                vp6Var3.c = file.getAbsolutePath();
                I0(vp6Var3, false, true);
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
                    xc4.g(e4, true);
                    throw th;
                }
            }
            Bitmap q2 = u6a.q(1, str4);
            File file2 = new File(sc4.B(4), "-2147483648_" + yda.p() + ".jpg");
            q2.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file2));
            yda.z();
            int i72 = X1;
            X1 = i72 - 1;
            vp6 vp6Var32 = new vp6(i72, str4, 0, true, q2.getWidth(), q2.getHeight());
            vp6Var32.E = (int) r13;
            vp6Var32.c = file2.getAbsolutePath();
            I0(vp6Var32, false, true);
        }
    }

    public final void G0(boolean z) {
        k52 k52Var;
        k52 k52Var2 = this.h0;
        if (k52Var2 == null || this.g0 != null) {
            return;
        }
        f12 f12Var = this.d;
        if (f12Var.Q) {
            return;
        }
        k52Var2.initTexture();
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
        a52 a52Var = this.N;
        if (isEmpty) {
            textView2.setVisibility(4);
            a52Var.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            a52Var.setVisibility(0);
        }
        if (f12Var.j0().w && isFocusable()) {
            f12Var.j0().l();
        }
        qcg qcgVar = this.A0;
        qcgVar.setVisibility(0);
        qcgVar.setAlpha(0.0f);
        ke keVar = this.y0;
        keVar.setVisibility(0);
        keVar.setTag(null);
        int[] iArr = this.u0;
        iArr[0] = 0;
        int i2 = this.Z0;
        iArr[1] = i2;
        byte b = 2;
        iArr[2] = (i2 << 1) + this.b1.b;
        this.L1 = 0.0f;
        this.K1 = true;
        k52 k52Var3 = this.h0;
        if (k52Var3 != null) {
            k52Var3.setFpsLimit(-1);
        }
        f12Var.j(this);
        pm.n3(f12Var, false);
        setAlertKeepScreenOn(true);
        a52 a52Var2 = this.T;
        ImageView[] imageViewArr = this.k0;
        if (z) {
            setCameraOpenProgress(0.0f);
            this.s0 = true;
            if (a52Var2 != null) {
                a52Var2.invalidate();
            }
            this.D1.d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(keVar, (Property<ke, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(a52Var, (Property<a52, Float>) property, 1.0f));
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
            animatorSet.setInterpolator(q33.f);
            animatorSet.addListener(new z42(this, b));
            animatorSet.start();
        } else {
            setCameraOpenProgress(1.0f);
            keVar.setAlpha(1.0f);
            textView2.setAlpha(1.0f);
            a52Var.setAlpha(1.0f);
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
            f12Var.g3.d1();
            k52 k52Var4 = this.h0;
            if (k52Var4 != null) {
                k52Var4.setSystemUiVisibility(1028);
            }
        }
        this.q0 = true;
        l52 l52Var = this.i0;
        if (l52Var != null) {
            l52Var.e = -1;
        }
        k52 k52Var5 = this.h0;
        if (k52Var5 != null) {
            k52Var5.setImportantForAccessibility(2);
        }
        a52Var2.setImportantForAccessibility(4);
        a52Var2.invalidate();
        if (a3i.e(360928) || (k52Var = this.h0) == null || !k52Var.isInited()) {
            return;
        }
        this.h0.showTexture(true, z);
    }

    @Override // t02
    public final void H(boolean z) {
        m0();
        k52 k52Var = this.h0;
        if (k52Var != null) {
            k52Var.invalidateOutline();
            this.h0.invalidate();
        }
    }

    public final void H0() {
        if (yda.t0) {
            G0(true);
            return;
        }
        f12 f12Var = this.d;
        z02 z02Var = f12Var.g3;
        if (z02Var != null) {
            z02Var.T1(0, false, true, 0, 0, 0L, f12Var.w0(), false, 0L);
        }
    }

    @Override // t02
    public final void I(int i) {
        jlb h0;
        boolean z;
        boolean z2;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        f12 f12Var = this.d;
        if (i == 8) {
            f12Var.T0(!f12Var.k1, true);
            this.B1.a(!f12Var.k1, true);
            sja sjaVar = f12Var.k2;
            if (sjaVar != null) {
                sjaVar.x(true);
            }
            t7 t7Var = f12Var.t2;
            if (t7Var != null) {
                t7Var.p();
                return;
            }
            return;
        }
        if ((i == 0 || i == 1) && f12Var.Z2 > 0 && W1.size() > 1 && (h0 = f12Var.h0()) != null && !lc2.N(h0) && h0.slowmode_enabled) {
            sk.L(getContext(), md6.M0(2131744802, null), md6.M0(2131744794, null), null, null, this.c).o();
            return;
        }
        ave aveVar = this.c;
        HashMap hashMap = V1;
        final byte b = 0;
        if (i == 0) {
            n57 n57Var = f12Var.O2;
            org.telegram.ui.ActionBar.e eVar = f12Var.n1;
            if (n57Var == null && (eVar instanceof ku1) && ((ku1) eVar).f8()) {
                sk.I(getContext(), ((ku1) eVar).a(), new o42(this, b), aveVar);
                return;
            } else {
                sk.X(f12Var.Q2, f12Var.k0(), f12Var.e0() + hashMap.size(), new xjf(this) { // from class: p42
                    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                    {
                        this.b = this;
                    }

                    @Override // xjf
                    public final void a(Object obj) {
                        byte b2 = b;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                        Long l = (Long) obj;
                        switch (b2) {
                            case 0:
                                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                                f12 f12Var2 = chatAttachAlertPhotoLayout.d;
                                f12Var2.B();
                                f12Var2.g3.T1(7, false, true, 0, 0, 0L, f12Var2.w0(), false, l.longValue());
                                break;
                            default:
                                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                                f12 f12Var3 = chatAttachAlertPhotoLayout.d;
                                f12Var3.B();
                                f12Var3.g3.T1(4, true, true, 0, 0, 0L, f12Var3.w0(), false, l.longValue());
                                break;
                        }
                    }
                });
                return;
            }
        }
        if (i == 1) {
            n57 n57Var2 = f12Var.O2;
            org.telegram.ui.ActionBar.e eVar2 = f12Var.n1;
            if (n57Var2 == null && (eVar2 instanceof ku1) && ((ku1) eVar2).f8()) {
                sk.I(getContext(), ((ku1) eVar2).a(), new o42(this, c4 == true ? 1 : 0), aveVar);
                return;
            }
            int i2 = f12Var.Q2;
            long k0 = f12Var.k0();
            int e0 = f12Var.e0() + hashMap.size();
            final char c5 = c3 == true ? 1 : 0;
            sk.X(i2, k0, e0, new xjf(this) { // from class: p42
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // xjf
                public final void a(Object obj) {
                    byte b2 = c5;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    Long l = (Long) obj;
                    switch (b2) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.T1;
                            f12 f12Var2 = chatAttachAlertPhotoLayout.d;
                            f12Var2.B();
                            f12Var2.g3.T1(7, false, true, 0, 0, 0L, f12Var2.w0(), false, l.longValue());
                            break;
                        default:
                            boolean z4 = ChatAttachAlertPhotoLayout.T1;
                            f12 f12Var3 = chatAttachAlertPhotoLayout.d;
                            f12Var3.B();
                            f12Var3.g3.T1(4, true, true, 0, 0, 0L, f12Var3.w0(), false, l.longValue());
                            break;
                    }
                }
            });
            return;
        }
        p52 p52Var = this.V;
        a52 a52Var = this.T;
        if (i == 3) {
            x52 x52Var = f12Var.z1;
            if (x52Var != null) {
                x52Var.h0();
            }
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((vp6) ((Map.Entry) it.next()).getValue()).M) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            final boolean z3 = !z2;
            pm.i3(new Runnable(this) { // from class: q42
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
                            f12 f12Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.w1;
                            c8Var.setText(md6.M0(z4 ? 2131751353 : 2131751077, null));
                            if (!z4) {
                                c8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                f12Var2.t2.T(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    f12Var2.t2.T(6);
                                    break;
                                }
                            } else {
                                c8Var.setIcon(R.drawable.msg_spoiler_off);
                                f12Var2.t2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    f12Var2.t2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.y1;
                            c8Var2.setText(md6.M0(z4 ? 2131745143 : 2131745144, null));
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
                if (entry.getValue() instanceof vp6) {
                    vp6 vp6Var = (vp6) entry.getValue();
                    vp6Var.M = z3;
                    vp6Var.R = false;
                    arrayList.add(Integer.valueOf(vp6Var.C));
                }
            }
            a52Var.P(new r42(arrayList, z3, b));
            if (f12Var.K1 != this) {
                p52Var.f();
            }
            x52 x52Var2 = f12Var.z1;
            if (x52Var2 != null) {
                x52Var2.P.invalidate();
                return;
            }
            return;
        }
        if (i == 2) {
            x52 x52Var3 = f12Var.z1;
            if (x52Var3 != null) {
                x52Var3.h0();
            }
            Iterator it2 = hashMap.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((vp6) ((Map.Entry) it2.next()).getValue()).c()) {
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
            pm.i3(new Runnable(this) { // from class: q42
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
                            f12 f12Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.w1;
                            c8Var.setText(md6.M0(z42 ? 2131751353 : 2131751077, null));
                            if (!z42) {
                                c8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                f12Var2.t2.T(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    f12Var2.t2.T(6);
                                    break;
                                }
                            } else {
                                c8Var.setIcon(R.drawable.msg_spoiler_off);
                                f12Var2.t2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    f12Var2.t2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.y1;
                            c8Var2.setText(md6.M0(z42 ? 2131745143 : 2131745144, null));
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
                if (entry2.getValue() instanceof vp6) {
                    vp6 vp6Var2 = (vp6) entry2.getValue();
                    vp6Var2.z = Boolean.valueOf(z4);
                    vp6Var2.R = false;
                    arrayList2.add(Integer.valueOf(vp6Var2.C));
                }
            }
            a52Var.P(new r42(arrayList2, z4, c == true ? 1 : 0));
            if (f12Var.K1 != this) {
                p52Var.f();
            }
            x52 x52Var4 = f12Var.z1;
            if (x52Var4 != null) {
                x52Var4.P.invalidate();
                return;
            }
            return;
        }
        if (i != 4) {
            if (i == 7) {
                f12Var.s1(f12Var.K1 != f12Var.z1);
                return;
            }
            if (i == 9) {
                oxa.s1(getContext(), getStarsPrice(), true, new d(this, (byte) 28), this.c);
                return;
            }
            if (i >= 10) {
                f95 f95Var = this.d1;
                if (f95Var != null) {
                    f95Var.c();
                }
                cu4 cu4Var = (cu4) this.q1.get(i - 10);
                this.o1 = cu4Var;
                cu4 cu4Var2 = this.p1;
                TextView textView = this.R;
                if (cu4Var == cu4Var2) {
                    textView.setText(md6.M0(2131752162, null));
                } else {
                    textView.setText(cu4Var.c);
                }
                f12Var.D(true);
                p52Var.f();
                this.P.f();
                this.U.g1(0, -(a52Var.getPaddingTop() - getTopScrollOffset()));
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
                byte b2 = f12Var.c2;
                org.telegram.ui.ActionBar.e eVar3 = f12Var.n1;
                if (b2 != 0) {
                    eVar3.startActivityForResult(createChooser, 14);
                } else {
                    eVar3.startActivityForResult(createChooser, 1);
                }
            } else {
                Intent intent3 = new Intent("android.intent.action.PICK");
                intent3.setType("image/*");
                byte b3 = f12Var.c2;
                org.telegram.ui.ActionBar.e eVar4 = f12Var.n1;
                if (b3 != 0) {
                    eVar4.startActivityForResult(intent3, 14);
                } else {
                    eVar4.startActivityForResult(intent3, 1);
                }
            }
            f12Var.V(true);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void I0(vp6 vp6Var, boolean z, boolean z2) {
        int i;
        ku1 ku1Var;
        ku1 ku1Var2;
        int i2;
        List<Object> list;
        ArrayList arrayList = U1;
        f12 f12Var = this.d;
        if (vp6Var != null) {
            int i3 = vp6Var.C;
            arrayList.add(vp6Var);
            V1.put(Integer.valueOf(i3), vp6Var);
            W1.add(Integer.valueOf(i3));
            f12Var.m1(0);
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
        org.telegram.ui.ActionBar.e eVar = f12Var.n1;
        org.telegram.ui.ActionBar.e eVar2 = f12Var.n1;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        if (eVar != null) {
            PhotoViewer.s0().U1(eVar.getParentActivity(), null, this.c);
            PhotoViewer.s0().V1(f12Var);
            PhotoViewer s0 = PhotoViewer.s0();
            int i4 = f12Var.Z2;
            boolean z3 = f12Var.a3;
            s0.h = i4;
            s0.n = z3;
            if (f12Var.J0 && f12Var.K0) {
                ku1Var = (ku1) eVar2;
                i = 11;
            } else {
                if (f12Var.c2 != 0) {
                    i = 1;
                } else if (eVar2 instanceof ku1) {
                    ku1Var = (ku1) eVar2;
                    i = 2;
                } else {
                    i = 5;
                }
                ku1Var = null;
            }
            boolean z4 = f12Var.L0;
            if (z4) {
                i = 13;
                ku1Var2 = null;
            } else {
                ku1Var2 = ku1Var;
            }
            int i5 = i;
            if (f12Var.c2 != 0 || z4) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(vp6Var);
                i2 = 0;
                list = arrayList2;
            } else {
                List<Object> allPhotosArray = getAllPhotosArray();
                i2 = arrayList.size() - 1;
                list = allPhotosArray;
            }
            List<Object> list2 = list;
            hp5 hp5Var = f12Var.U0;
            if (hp5Var != null && vp6Var != null) {
                hp5Var.e = vp6Var.b;
            }
            PhotoViewer.s0().p1(list2, i2, i5, false, new b52(this, z), ku1Var2);
            PhotoViewer.s0().H1(f12Var.U0);
            if (f12Var.K0) {
                PhotoViewer.s0().V(null, null, false, f12Var.N0);
                PhotoViewer.s0().v1();
            }
        }
    }

    @Override // t02
    public final void J() {
        f12 f12Var = this.d;
        l0(f12Var != null && (f12Var.n1 instanceof ku1));
    }

    public final void J0() {
        try {
            if (this.h0 != null) {
                CameraController.getInstance().stopPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void K0() {
        if (this.d.Z0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.k0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(q33.f).start();
        }
        ViewPropertyAnimator duration = this.G0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        q33 q33Var = q33.f;
        duration.setInterpolator(q33Var).start();
        this.F0.animate().alpha(1.0f).setDuration(150L).setInterpolator(q33Var).start();
        pm.W3(this.j0, false);
        pm.r(this.w0);
        this.w0 = null;
        pm.P3(pm.X(getContext()));
    }

    @Override // t02
    public final void L() {
        f95 f95Var = this.d1;
        if (f95Var != null) {
            f95Var.c();
        }
        ShutterButton shutterButton = this.z0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.l1;
        k52 k52Var = this.h0;
        lia liaVar = lia.a;
        lia liaVar2 = lia.b;
        if (z) {
            if (k52Var != null && shutterButton.getState() == liaVar2) {
                shutterButton.a(liaVar);
            }
            this.l1 = false;
            return;
        }
        if (k52Var != null && shutterButton.getState() == liaVar2) {
            K0();
            CameraController.getInstance().stopVideoRecording(this.h0.getCameraSession(), false);
            shutterButton.a(liaVar);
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
            xc4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e9, code lost:
    
        if (r2.getPaddingRight() == r0) goto L42;
     */
    @Override // t02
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
        f12 f12Var = this.d;
        if (!C0) {
            this.a1 = Math.max(2, Math.min(6, ((f12Var.m() || f12Var.o()) ? 4 : 3) + rd7.g1().getInt("attachGridColumnsChange", 0)));
        }
        this.S1 = pm.M(48.0f) + f12Var.W.e;
        a52 a52Var = this.T;
        ((FrameLayout.LayoutParams) a52Var.getLayoutParams()).topMargin = -this.S1;
        int M = pm.M(2.0f);
        int i4 = this.a1;
        int t0 = t0(i4);
        b12 b12Var = this.b1;
        b12Var.e(i, M, i4, t0);
        this.Z0 = b12Var.c;
        if (i3 != this.a1) {
            pm.h3(new n42(this, b));
        }
        this.U.x1(this.a1);
        int N0 = f12Var.N0();
        int y0 = y0(this.a1, this.Z0, i2);
        if (this.b0 != y0 && !C0()) {
            this.b0 = y0;
            this.V.f();
        }
        int M2 = (((f12Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) + N0) - pm.M(52.0f)) + this.S1;
        if (M2 < 0) {
            M2 = 0;
        }
        int i5 = b12Var.d;
        int i6 = b12Var.e;
        if (a52Var.getPaddingTop() == M2) {
            if (a52Var.getPaddingBottom() == pm.M(48.0f) + this.f) {
                if (a52Var.getPaddingLeft() == i5) {
                }
            }
        }
        a52Var.setPadding(i5, M2, i6, pm.M(48.0f) + this.f);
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

    @Override // t02
    public final void N() {
        f12 f12Var = this.d;
        if (!f12Var.isShowing() || f12Var.Q || PhotoViewer.s0().W0()) {
            return;
        }
        l0(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
    
        if (((ku1) r2).B() == false) goto L45;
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
    @Override // t02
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
        nlb nlbVar;
        boolean z6;
        byte b = 0;
        f12 f12Var = this.d;
        if (i > 1) {
            n57 n57Var = f12Var.O2;
            t7 t7Var = f12Var.t2;
            if (n57Var == null) {
                if (getStarsPrice() <= 0) {
                    t7Var.T(0);
                    z = true;
                } else {
                    t7Var.u(0);
                    z = false;
                }
                if (!this.O0 || getStarsPrice() > 0) {
                    t7Var.u(1);
                    z2 = false;
                    if (i != 0) {
                        f12Var.t2.u(4);
                    }
                    c8 c8Var = this.x1;
                    if (i <= 1) {
                        f12Var.t2.T(5);
                        f12Var.t2.T(7);
                        c8Var.setText(md6.M0(2131745158, null));
                    } else {
                        f12Var.t2.u(5);
                        f12Var.t2.u(7);
                        if (i != 0) {
                            c8Var.setText(md6.M0(2131745159, null));
                        }
                    }
                    if (i > 0 && getStarsPrice() <= 0) {
                        if (f12Var != null) {
                            org.telegram.ui.ActionBar.e eVar2 = f12Var.n1;
                            if (eVar2 instanceof ku1) {
                            }
                        }
                        z3 = true;
                        if (i > 0 || f12Var == null) {
                            j = 0;
                        } else {
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f12Var.s1;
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
                                                CharSequence charSequence = ((vp6) selectedPhotos.get(selectedPhotosOrder.get(i6))).a;
                                                String charSequence2 = charSequence == null ? "" : charSequence.toString();
                                                if (f12Var.j0() != null && TextUtils.isEmpty(charSequence2) && i5 == 0) {
                                                    charSequence2 = f12Var.j0().getText().toString();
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
                                    if (z6 && (f12Var.n1 instanceof ku1)) {
                                        z4 = true;
                                        if (i > 0 && f12Var != null) {
                                            eVar = f12Var.n1;
                                            if ((eVar instanceof ku1) && lc2.V(((ku1) eVar).e) && (nlbVar = ((ku1) eVar).y8) != null && nlbVar.paid_media_allowed) {
                                                z5 = true;
                                                if (z3) {
                                                    String M0 = md6.M0(2131751077, null);
                                                    c8 c8Var2 = this.w1;
                                                    c8Var2.setText(M0);
                                                    c8Var2.setAnimatedIcon(R.raw.photo_spoiler);
                                                    f12Var.t2.u(3);
                                                } else if (f12Var != null) {
                                                    f12Var.t2.T(3);
                                                }
                                                if (f12Var != null) {
                                                    t7 t7Var2 = f12Var.t2;
                                                    if (getSelectedPhotosCount() == i) {
                                                        int selectedPhotosHighQualityCount = getSelectedPhotosHighQualityCount();
                                                        c8 c8Var3 = this.y1;
                                                        if (selectedPhotosHighQualityCount > 0) {
                                                            c8Var3.setText(md6.M0(2131745143, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_sd);
                                                        } else {
                                                            c8Var3.setText(md6.M0(2131745144, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_hd);
                                                        }
                                                        t7Var2.T(2);
                                                    } else {
                                                        t7Var2.u(2);
                                                    }
                                                }
                                                j67 j67Var = this.B1;
                                                if (z4) {
                                                    j67Var.setVisibility(8);
                                                } else {
                                                    j67Var.setVisibility(0);
                                                }
                                                if ((!z3 || z4) && (z2 || z)) {
                                                    f12Var.t2.T(6);
                                                } else {
                                                    f12Var.t2.u(6);
                                                }
                                                if (z5) {
                                                    f12Var.t2.u(9);
                                                    return;
                                                }
                                                c8 c8Var4 = this.z1;
                                                if (c8Var4 != null) {
                                                    long starsPrice = getStarsPrice();
                                                    if (starsPrice > j) {
                                                        c8Var4.setText(md6.M0(2131747260, null));
                                                        c8Var4.setSubtext(md6.G((int) starsPrice, "Stars", new Object[0]));
                                                    } else {
                                                        c8Var4.setText(md6.M0(2131747262, null));
                                                        c8Var4.setSubtext(null);
                                                    }
                                                }
                                                this.T.P(new l42(b));
                                                f12Var.t2.T(9);
                                                return;
                                            }
                                        }
                                        z5 = false;
                                        if (z3) {
                                        }
                                        if (f12Var != null) {
                                        }
                                        j67 j67Var2 = this.B1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        f12Var.t2.T(6);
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
                                    eVar = f12Var.n1;
                                    if (eVar instanceof ku1) {
                                        z5 = true;
                                        if (z3) {
                                        }
                                        if (f12Var != null) {
                                        }
                                        j67 j67Var22 = this.B1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        f12Var.t2.T(6);
                                        if (z5) {
                                        }
                                    }
                                }
                                z5 = false;
                                if (z3) {
                                }
                                if (f12Var != null) {
                                }
                                j67 j67Var222 = this.B1;
                                if (z4) {
                                }
                                if (z3) {
                                }
                                f12Var.t2.T(6);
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
                        if (f12Var != null) {
                        }
                        j67 j67Var2222 = this.B1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        f12Var.t2.T(6);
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
                    if (f12Var != null) {
                    }
                    j67 j67Var22222 = this.B1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    f12Var.t2.T(6);
                    if (z5) {
                    }
                } else {
                    t7Var.T(1);
                    z2 = true;
                    if (i != 0) {
                    }
                    c8 c8Var5 = this.x1;
                    if (i <= 1) {
                    }
                    if (i > 0) {
                        if (f12Var != null) {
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
                        if (f12Var != null) {
                        }
                        j67 j67Var222222 = this.B1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        f12Var.t2.T(6);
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
                    if (f12Var != null) {
                    }
                    j67 j67Var2222222 = this.B1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    f12Var.t2.T(6);
                    if (z5) {
                    }
                }
            }
        }
        t7 t7Var3 = f12Var.t2;
        t7 t7Var4 = f12Var.t2;
        t7Var3.u(0);
        if (i == 0) {
            t7Var4.T(4);
            t7Var4.u(1);
        } else if (this.O0 && getStarsPrice() <= 0 && f12Var.O2 == null) {
            t7Var4.T(1);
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
            if (f12Var != null) {
            }
            j67 j67Var22222222 = this.B1;
            if (z4) {
            }
            if (z3) {
            }
            f12Var.t2.T(6);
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
        if (f12Var != null) {
        }
        j67 j67Var222222222 = this.B1;
        if (z4) {
        }
        if (z3) {
        }
        f12Var.t2.T(6);
        if (z5) {
        }
    }

    public final void O0(int i, final boolean z) {
        PhotoViewer s0 = PhotoViewer.s0();
        if (i == -1) {
            i = s0.R4;
        }
        AbstractList abstractList = s0.j7;
        if (abstractList == null || abstractList.isEmpty() || i >= abstractList.size() || !(abstractList.get(i) instanceof vp6) || !((vp6) abstractList.get(i)).M) {
            return;
        }
        final vp6 vp6Var = (vp6) abstractList.get(i);
        this.T.P(new dt2() { // from class: u42
            @Override // dt2
            public final void accept(Object obj) {
                View view = (View) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof qa8) {
                    qa8 qa8Var = (qa8) view;
                    if (qa8Var.getPhotoEntry() == vp6Var) {
                        qa8Var.g(z, Float.valueOf(250.0f));
                        qa8Var.j(ChatAttachAlertPhotoLayout.this.getStarsPrice(), ChatAttachAlertPhotoLayout.V1.size() > 1);
                    }
                }
            }
        });
    }

    @Override // t02
    public final boolean P(int i) {
        if (!this.q0) {
            return false;
        }
        if (i != 24 && i != 25 && i != 79 && i != 85) {
            return false;
        }
        ((y42) this.z0.getDelegate()).a();
        return true;
    }

    public final boolean P0() {
        if (this.N0) {
            return true;
        }
        f12 f12Var = this.d;
        if (f12Var.J0) {
            return false;
        }
        return (f12Var.n1 instanceof ku1) || f12Var.f2 || f12Var.c2 == 2;
    }

    public final void Q0(ld0 ld0Var, hbd hbdVar, long j) {
        f12 f12Var = this.d;
        kd0 kd0Var = new kd0(f12Var.Y0, f12Var.U0);
        hp5 hp5Var = f12Var.U0;
        kd0Var.T = hp5Var == null || hp5Var.c != 2;
        f12Var.n1.presentFragment(kd0Var);
        if (ld0Var != null) {
            kd0Var.z0(ld0Var);
        }
        if (hbdVar != null) {
            kd0Var.A0(hbdVar);
        }
        if (j != 0) {
            kd0Var.y0(j);
        }
        kd0Var.L = new j11((Object) this, (Object) kd0Var, (byte) 25);
    }

    public final void R0() {
        f12 f12Var = this.d;
        if (!f12Var.j3 && this.K0 && CameraView.isCameraAllowed()) {
            if (this.h0 == null) {
                boolean z = !a3i.e(360928);
                Context context = getContext();
                Boolean bool = this.D0;
                k52 k52Var = new k52(this, context, bool != null ? bool.booleanValue() : f12Var.b3, z);
                this.h0 = k52Var;
                org.telegram.ui.ActionBar.e eVar = f12Var.n1;
                k52Var.setRecordFile(pm.t0((eVar instanceof ku1) && ((ku1) eVar).B()));
                this.h0.setFocusable(true);
                this.h0.setFpsLimit(30);
                this.h0.setOutlineProvider(new tm0(this, (byte) 4));
                this.h0.setClipToOutline(true);
                this.h0.setContentDescription(md6.M0(2131754847, null));
                pz pzVar = f12Var.b;
                k52 k52Var2 = this.h0;
                int indexOfChild = pzVar.indexOfChild(f12Var.d) + 1;
                int i = this.Z0;
                pzVar.addView(k52Var2, indexOfChild, new FrameLayout.LayoutParams(i, i));
                this.h0.setDelegate(new e52(this));
                this.h0.setAlpha(this.K0 ? 1.0f : 0.2f);
                this.h0.setEnabled(this.K0);
                if (this.f0) {
                    this.h0.setVisibility(8);
                }
                if (!this.q0) {
                    m0();
                }
                a52 a52Var = this.T;
                if (a52Var != null) {
                    a52Var.invalidate();
                }
                invalidate();
            }
            qcg qcgVar = this.A0;
            if (qcgVar != null) {
                qcgVar.b(false, 0.0f);
                this.Q0 = 0.0f;
            }
            if (this.q0) {
                return;
            }
            this.h0.setTranslationX(this.m0[0]);
        }
    }

    public final void S0(boolean z) {
        qcg qcgVar = this.A0;
        byte b = 1;
        if (qcgVar.getTag() != null && z) {
            Runnable runnable = this.C0;
            if (runnable != null) {
                pm.r(runnable);
            }
            n42 n42Var = new n42(this, b);
            this.C0 = n42Var;
            pm.i3(n42Var, 2000L);
            return;
        }
        if (qcgVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.B0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            qcgVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.B0 = animatorSet2;
            animatorSet2.setDuration(180L);
            this.B0.playTogether(ObjectAnimator.ofFloat(qcgVar, (Property<qcg, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.B0.addListener(new z42(this, b));
            this.B0.start();
            if (z) {
                n42 n42Var2 = new n42(this, (byte) 2);
                this.C0 = n42Var2;
                pm.i3(n42Var2, 2000L);
            }
        }
    }

    @Override // t02
    public final void T(t02 t02Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.R1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.Q.setVisibility(0);
        boolean z = t02Var instanceof x52;
        TextView textView = this.R;
        if (z) {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(q33.j);
            this.R1 = interpolator;
            interpolator.start();
        } else {
            q0();
            textView.setAlpha(1.0f);
        }
        f12 f12Var = this.d;
        f12Var.j2.setTitle("");
        f12Var.D(true);
        if (!z) {
            this.U.g1(0, 0);
        }
        m0();
        L0();
    }

    public final void T0() {
        k79 k79Var;
        a52 a52Var = this.T;
        if (a52Var.getScrollState() != 0 || a52Var.isLayoutRequested()) {
            return;
        }
        f12 f12Var = this.d;
        int q0 = f12Var.q0();
        int i = f12Var.s;
        if (((f12Var.i3.b[0] - i) - q0) + i >= f12Var.N0() || (k79Var = (k79) a52Var.N(0)) == null) {
            return;
        }
        View view = k79Var.a;
        if (view.getTop() > getTopScrollOffset()) {
            a52Var.C0(0, view.getTop() - getTopScrollOffset(), null);
        }
    }

    @Override // t02
    public final void U() {
        this.f0 = false;
        k52 k52Var = this.h0;
        if (k52Var != null) {
            k52Var.setVisibility(0);
        }
        if (this.J0) {
            this.J0 = false;
            l0(true);
        }
    }

    public final void U0() {
        List list;
        f52 f52Var = this.Q;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = f52Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.K0) {
            if (this.r1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean P0 = P0();
                ev4 ev4Var = this.r1;
                list = P0 ? ev4Var.h : ev4Var.i;
            }
            ArrayList arrayList = new ArrayList(list);
            this.q1 = arrayList;
            Collections.sort(arrayList, new l01(list, (byte) 2));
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
                cu4 cu4Var = (cu4) this.q1.get(i);
                vd vdVar = new vd(getContext(), Y1.b0(cu4Var.d), cu4Var.c, cu4Var.e.length, this.c);
                f52Var.getPopupLayout().addView(vdVar);
                vdVar.setOnClickListener(new v0(this, i + 10, (byte) 4));
            }
        }
        this.d.D(true);
    }

    @Override // t02
    public final void V() {
        this.T.E0(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(View view, float f) {
        if (view instanceof c95) {
            if (!C0()) {
                ((c95) view).a(1.0f, f);
            } else if (view.getWidth() > 0) {
                ((c95) view).a(this.d1.c.B / view.getWidth(), f);
            }
        }
    }

    public final void W0() {
        float s0 = s0();
        a52 a52Var = this.T;
        int childCount = a52Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            V0(a52Var.getChildAt(i), s0);
        }
    }

    public final void X0() {
        a52 a52Var = this.T;
        if (a52Var != null) {
            for (int i = 0; i < a52Var.getChildCount(); i++) {
                View childAt = a52Var.getChildAt(i);
                if (childAt instanceof qa8) {
                    ((qa8) childAt).a.invalidate();
                }
            }
        }
    }

    public final void Y0() {
        ArrayList arrayList;
        if (this.d.n1 instanceof ku1) {
            a52 a52Var = this.T;
            int childCount = a52Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = W1;
                if (i >= childCount) {
                    break;
                }
                View childAt = a52Var.getChildAt(i);
                if (childAt instanceof qa8) {
                    qa8 qa8Var = (qa8) childAt;
                    vp6 x0 = x0(((Integer) qa8Var.getTag()).intValue());
                    if (x0 != null) {
                        qa8Var.setNum(arrayList.indexOf(Integer.valueOf(x0.C)));
                    }
                }
                i++;
            }
            a52 a52Var2 = this.N;
            int childCount2 = a52Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = a52Var2.getChildAt(i2);
                if (childAt2 instanceof qa8) {
                    qa8 qa8Var2 = (qa8) childAt2;
                    vp6 x02 = x0(((Integer) qa8Var2.getTag()).intValue());
                    if (x02 != null) {
                        qa8Var2.setNum(arrayList.indexOf(Integer.valueOf(x02.C)));
                    }
                }
            }
        }
    }

    public final void Z0() {
        ArrayList arrayList;
        p52 p52Var;
        HashMap hashMap;
        f12 f12Var = this.d;
        org.telegram.ui.ActionBar.e eVar = f12Var.n1;
        org.telegram.ui.ActionBar.e eVar2 = f12Var.n1;
        if (eVar instanceof ku1) {
            a52 a52Var = this.T;
            int childCount = a52Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = W1;
                p52Var = this.V;
                hashMap = V1;
                if (i >= childCount) {
                    break;
                }
                View childAt = a52Var.getChildAt(i);
                if (childAt instanceof qa8) {
                    qa8 qa8Var = (qa8) childAt;
                    int U = RecyclerView.U(childAt);
                    if (p52Var.f && U > this.a1) {
                        U--;
                    }
                    if (p52Var.d && this.o1 == this.p1) {
                        U--;
                    }
                    vp6 x0 = x0(U);
                    qa8Var.setHasSpoiler(x0 != null && x0.M);
                    qa8Var.setHighQuality(x0 != null && x0.c());
                    if ((eVar2 instanceof ku1) && f12Var.a3) {
                        qa8Var.e(x0 != null ? arrayList.indexOf(Integer.valueOf(x0.C)) : -1, x0 != null && hashMap.containsKey(Integer.valueOf(x0.C)), true);
                    } else {
                        qa8Var.e(-1, x0 != null && hashMap.containsKey(Integer.valueOf(x0.C)), true);
                    }
                }
                i++;
            }
            a52 a52Var2 = this.N;
            int childCount2 = a52Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = a52Var2.getChildAt(i2);
                if (childAt2 instanceof qa8) {
                    qa8 qa8Var2 = (qa8) childAt2;
                    int U2 = RecyclerView.U(childAt2);
                    if (p52Var.f && U2 > this.a1) {
                        U2--;
                    }
                    if (p52Var.d && this.o1 == this.p1) {
                        U2--;
                    }
                    vp6 x02 = x0(U2);
                    qa8Var2.setHasSpoiler(x02 != null && x02.M);
                    qa8Var2.setHighQuality(x02 != null && x02.c());
                    if ((eVar2 instanceof ku1) && f12Var.a3) {
                        qa8Var2.e(x02 != null ? arrayList.indexOf(Integer.valueOf(x02.C)) : -1, x02 != null && hashMap.containsKey(Integer.valueOf(x02.C)), true);
                    } else {
                        qa8Var2.e(-1, x02 != null && hashMap.containsKey(Integer.valueOf(x02.C)), true);
                    }
                }
            }
        }
    }

    public final void a1(boolean z) {
        TextView textView = this.E0;
        if (textView != null) {
            f12 f12Var = this.d;
            byte b = f12Var.c2;
            fy0 fy0Var = f12Var.y2;
            if (b != 0 || f12Var.f2 || f12Var.L0) {
                return;
            }
            HashMap hashMap = V1;
            Iterator it = hashMap.entrySet().iterator();
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                if (((vp6) ((Map.Entry) it.next()).getValue()).b) {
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
                textView.setText(md6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    fy0Var.setText(md6.G(max, "PhotosSelected", new Object[0]));
                }
            } else if (z3) {
                textView.setText(md6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    fy0Var.setText(md6.G(max, "MediaSelected", new Object[0]));
                }
            } else {
                textView.setText(md6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    fy0Var.setText(md6.G(max, "VideosSelected", new Object[0]));
                }
            }
            f12Var.Q0 = max > 1;
            f12Var.D(true);
            this.e0 = max;
        }
    }

    @Override // t02
    public final void b0(wr wrVar) {
        wrVar.d(this.s0 || this.q0 || !this.V.e || this.j1 || this.k1);
        k52 k52Var = this.h0;
        wrVar.d((k52Var == null || !k52Var.isInited() || this.f0) ? false : true);
        wrVar.d(this.h0 != null);
    }

    public final int b1(View view) {
        z89 W;
        p52 p52Var;
        int Q;
        if (!(view.getLayoutParams() instanceof l89) || (W = this.T.W(view)) == null) {
            return TLObject.FLAG_31;
        }
        int i = W.f;
        if (i == 0) {
            int b = W.b();
            return (b == -1 || (Q = (p52Var = this.V).Q(b)) < 0 || Q >= p52Var.s - p52Var.r) ? TLObject.FLAG_31 : Q;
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

    @Override // t02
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
                if (obj3 instanceof vp6) {
                    vp6 clone = ((vp6) obj3).clone();
                    CharSequence[] charSequenceArr = {editable};
                    clone.n = ut6.e0(yhf.w0).Z(charSequenceArr, false, true);
                    clone.a = charSequenceArr[0];
                    obj = clone;
                } else {
                    boolean z = obj3 instanceof zp6;
                    obj = obj3;
                    if (z) {
                        zp6 clone2 = ((zp6) obj3).clone();
                        CharSequence[] charSequenceArr2 = {editable};
                        clone2.n = ut6.e0(yhf.w0).Z(charSequenceArr2, false, true);
                        clone2.I = charSequenceArr2[0];
                        obj = clone2;
                    }
                }
                hashMap.put(obj2, obj);
            }
            i++;
        }
    }

    @Override // t02
    public final boolean d() {
        return !this.q0;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.u4) {
            l0(false);
        }
    }

    @Override // t02
    public final boolean e() {
        Iterator it = V1.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof vp6) {
                if (((vp6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof zp6) && ((zp6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(vp6 vp6Var, int i) {
        Integer valueOf = Integer.valueOf(vp6Var.C);
        HashMap hashMap = V1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = W1;
        if (containsKey) {
            vp6Var.N = 0L;
            vp6Var.M = false;
            vp6Var.O = null;
            vp6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            a1(false);
            Y0();
            if (i >= 0) {
                vp6Var.e();
                this.F1.X(i);
            }
            return indexOf;
        }
        vp6Var.N = getStarsPrice();
        vp6Var.M = getStarsPrice() > 0;
        vp6Var.R = false;
        if (z0()) {
            vp6Var.O = Boolean.valueOf(!j0());
        }
        vp6Var.z = Boolean.valueOf(vp6Var.c());
        boolean n0 = n0(true);
        hashMap.put(valueOf, vp6Var);
        arrayList.add(valueOf);
        if (n0) {
            Z0();
            return -1;
        }
        a1(true);
        return -1;
    }

    @Override // t02
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, rectF, this.T, true);
        h(canvas, rectF, this.W, false);
    }

    public final void g0(float f) {
        ObjectAnimator objectAnimator = this.J1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        a52 a52Var = this.T;
        h79 fastScroll = a52Var.getFastScroll();
        if (f > 0.0f) {
            fastScroll.setIsVisible(this.V.E(a52Var));
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<h79, Float>) View.ALPHA, fastScroll.getAlpha(), f);
        this.J1 = ofFloat;
        ofFloat.setDuration(100L);
        this.J1.start();
    }

    public List<Object> getAllPhotosArray() {
        cu4 cu4Var = this.o1;
        ArrayList arrayList = U1;
        return cu4Var != null ? new uu4(arrayList, this.o1.e, Y1) : !arrayList.isEmpty() ? arrayList : new ArrayList(0);
    }

    @Override // t02
    public int getButtonsHideOffset() {
        return this.d.N0() + super.getButtonsHideOffset();
    }

    public float getCameraOpenProgress() {
        return this.t0;
    }

    @Override // t02
    public int getCurrentItemTop() {
        if (C0()) {
            return this.Q1;
        }
        a52 a52Var = this.T;
        int childCount = a52Var.getChildCount();
        q24 q24Var = this.W;
        if (childCount <= 0) {
            int paddingTop = a52Var.getPaddingTop();
            this.Q1 = paddingTop;
            a52Var.setTopGlowOffset(paddingTop);
            q24Var.setTranslationY(0.0f);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = a52Var.getChildAt(0);
        k79 k79Var = (k79) a52Var.J(childAt);
        int top = childAt.getTop() - this.S1;
        int M = pm.M(7.0f);
        if (top < pm.M(7.0f) || k79Var == null || k79Var.b() != 0) {
            top = M;
        }
        q24Var.setTranslationY(a52Var.getTranslationY() + ((((getMeasuredHeight() - top) - pm.M(50.0f)) - q24Var.getMeasuredHeight()) / 2.0f) + top);
        a52Var.setTopGlowOffset(top);
        this.Q1 = top;
        return top;
    }

    @Override // t02
    public int getFirstOffset() {
        return pm.M(56.0f) + getListTopPadding();
    }

    @Override // t02
    public a12 getHeaderSpec() {
        a12 headerSpec = super.getHeaderSpec();
        n42 n42Var = null;
        TextView textView = this.R;
        headerSpec.a = textView != null ? textView.getText() : null;
        ArrayList arrayList = this.q1;
        if (arrayList != null && !arrayList.isEmpty()) {
            n42Var = this.I1;
        }
        headerSpec.b = n42Var;
        this.d.b0(headerSpec, false);
        return headerSpec;
    }

    @Override // t02
    public int getListTopPadding() {
        return this.T.getPaddingTop();
    }

    @Override // t02
    public int getSelectedItemsCount() {
        return W1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return V1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof vp6) {
                vp6 vp6Var = (vp6) obj;
                if (!vp6Var.b && vp6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof vp6) {
                vp6 vp6Var = (vp6) obj;
                if (vp6Var.c() && !vp6Var.b && vp6Var.s == null) {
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
            return ((vp6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    public final void h0() {
        int i;
        k52 k52Var = this.h0;
        if (k52Var != null) {
            if (!this.q0) {
                k52Var.setTranslationX(this.m0[0]);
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
            pm.h3(new nx1(this, layoutParams, (byte) 21));
        }
    }

    @Override // t02
    public final void i() {
        boolean z = this.C1;
        int i = z ? eve.Qg : eve.d5;
        int i2 = eve.W6;
        ave aveVar = this.c;
        this.W.setTextColor(eve.u0(i2, aveVar));
        int i3 = eve.u5;
        a52 a52Var = this.T;
        fwe.H(a52Var, i3, aveVar);
        a52Var.N(0);
        fwe.X(this.R, i, aveVar);
        int u0 = eve.u0(z ? eve.Qg : eve.y8, aveVar);
        f52 f52Var = this.Q;
        f52Var.P(u0, false);
        f52Var.P(eve.u0(z ? eve.Qg : eve.y8, aveVar), true);
        f52Var.J(eve.u0(z ? eve.Sg : eve.A8, aveVar));
        eve.B1(eve.u0(i, aveVar), this.S);
        int i4 = this.d.i4;
        int childCount = a52Var.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = a52Var.getChildAt(i5);
            if (childAt instanceof qa8) {
                ((qa8) childAt).setUnderColor(i4);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [int[], java.io.Serializable] */
    public final void i0() {
        fu4 fu4Var;
        int i;
        int i2;
        cu4 cu4Var;
        cu4 cu4Var2;
        if (this.s1 == null) {
            return;
        }
        if (PhotoViewer.s0().W0() && !MediaController.Q1) {
            pm.i3(this.t1, 500L);
            return;
        }
        ev4 ev4Var = this.s1;
        ep epVar = null;
        this.s1 = null;
        cu4 cu4Var3 = this.o1;
        boolean z = cu4Var3 == this.p1;
        p52 p52Var = this.V;
        Object[] P = p52Var.P();
        b22 b22Var = this.U;
        int K0 = b22Var.K0();
        View m = K0 != -1 ? b22Var.m(K0) : null;
        a52 a52Var = this.T;
        if (m != null) {
            i = k89.y(m) - a52Var.getPaddingTop();
            if (K0 < P.length) {
                Object obj = P[K0];
                if ((obj instanceof fu4) && (cu4Var2 = this.o1) != null) {
                    fu4[] fu4VarArr = cu4Var2.e;
                    if (fu4VarArr.length > 0 && obj != fu4VarArr[0]) {
                        fu4Var = (fu4) obj;
                    }
                }
            }
            fu4Var = null;
        } else {
            fu4Var = null;
            i = 0;
            K0 = -1;
        }
        this.r1 = ev4Var;
        Y1.o0(ev4Var, new nw1((byte) 11));
        cu4 cu4Var4 = ev4Var == null ? null : P0() ? ev4Var.e : ev4Var.f;
        this.p1 = cu4Var4;
        cu4 cu4Var5 = this.o1;
        f12 f12Var = this.d;
        if (cu4Var5 == null || z || (f12Var != null && f12Var.K0)) {
            this.o1 = cu4Var4;
        } else {
            cu4 d = ev4Var.d(cu4Var5);
            this.o1 = d != null ? d : this.p1;
            if (d == null) {
                this.R.setText(md6.M0(2131752162, null));
            }
        }
        this.v1 = false;
        this.W.c();
        boolean z2 = cu4Var3 != null && (cu4Var = this.o1) != null && cu4Var3.a == cu4Var.a && cu4Var3.b == cu4Var.b;
        boolean z3 = a52Var.K && f12Var.isShowing() && f12Var.K1 == this;
        if (z2 && z3) {
            fu4[] fu4VarArr2 = cu4Var3.e;
            fu4[] fu4VarArr3 = this.o1.e;
            du4 du4Var = new du4();
            du4Var.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= fu4VarArr2.length && i4 >= fu4VarArr3.length) {
                    break;
                }
                if (i3 < fu4VarArr2.length && i4 < fu4VarArr3.length) {
                    fu4 fu4Var2 = fu4VarArr2[i3];
                    fu4 fu4Var3 = fu4VarArr3[i4];
                    if (fu4Var2 != fu4Var3) {
                        int a = fu4.a(fu4Var2, fu4Var3);
                        if (a == 0) {
                            if (!fu4Var2.c(fu4Var3)) {
                                du4Var.a(2, i4, 1);
                            }
                        } else if (a < 0) {
                            du4Var.a(0, i4, 1);
                            i3++;
                        } else {
                            du4Var.a(1, i4, 1);
                            i4++;
                        }
                    }
                    i3++;
                    i4++;
                } else if (i3 < fu4VarArr2.length) {
                    du4Var.a(0, i4, fu4VarArr2.length - i3);
                    i3 = fu4VarArr2.length;
                } else {
                    du4Var.a(1, i4, fu4VarArr3.length - i4);
                    i4 = fu4VarArr3.length;
                }
            }
            epVar = new ep(du4Var.a, du4Var.b, du4Var.c, (int[]) du4Var.e);
        }
        Object[] P2 = p52Var.P();
        if (epVar == null || epVar.d + epVar.e > 300) {
            i2 = 0;
            p52Var.f();
        } else {
            i2 = 0;
            vp7.a(new c52(P, P2), false).c(p52Var);
            p52Var.m(0, p52Var.b());
        }
        if (K0 != -1 && z2 && z3 && !C0()) {
            if (fu4Var != null) {
                while (true) {
                    if (i2 >= P2.length) {
                        break;
                    }
                    Object obj2 = P2[i2];
                    if ((obj2 instanceof fu4) && ((fu4) obj2).d(fu4Var)) {
                        K0 = i2;
                        break;
                    }
                    i2++;
                }
            }
            if (K0 < P2.length) {
                b22Var.g1(K0, i);
            }
        }
        this.P.f();
        U0();
    }

    @Override // t02
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.W);
    }

    public final void l0(boolean z) {
        p52 p52Var;
        f12 f12Var = this.d;
        boolean z2 = f12Var.Z0;
        org.telegram.ui.ActionBar.e eVar = f12Var.n1;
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
        if (yda.t0) {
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
                if (z || yda.L0) {
                    CameraController.getInstance().initCamera(null);
                }
                z5 = CameraController.getInstance().isCameraInitied();
                this.i1 = z5;
            }
        } else {
            this.i1 = false;
        }
        if ((z3 != z5 || z4 != this.j1) && (p52Var = this.V) != null) {
            p52Var.f();
        }
        if (f12Var.Z0 || !f12Var.isShowing() || !this.i1 || f12Var.f.b == 0 || this.q0) {
            return;
        }
        R0();
    }

    public final void m0() {
        z89 N;
        float[] fArr;
        if (PhotoViewer.D0() && PhotoViewer.s0().r5 != null && PhotoViewer.s0().r5.c0) {
            return;
        }
        k52 k52Var = this.h0;
        if (k52Var != null) {
            k52Var.invalidateOutline();
        }
        int i = this.a1 - 1;
        a52 a52Var = this.T;
        z89 N2 = a52Var.N(i);
        if (N2 != null) {
            N2.a.invalidateOutline();
        }
        if ((!this.V.d || !this.i1 || this.o1 != this.p1) && (N = a52Var.N(0)) != null) {
            N.a.invalidateOutline();
        }
        k52 k52Var2 = this.h0;
        if (k52Var2 != null) {
            k52Var2.invalidate();
        }
        f12 f12Var = this.d;
        i52 i52Var = this.j0;
        if (i52Var != null) {
            ((ViewGroup.MarginLayoutParams) i52Var.getLayoutParams()).topMargin = pm.M(2.0f) + f12Var.W.c;
        }
        if (this.i1) {
            int childCount = a52Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.m0;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = a52Var.getChildAt(i2);
                if (!(childAt instanceof ka8)) {
                    i2++;
                } else if (childAt.isAttachedToWindow()) {
                    float y = getY() + a52Var.getY() + childAt.getY();
                    float y2 = f12Var.d.getY() + y;
                    float x = (f12Var.d.getX() + (getX() + (a52Var.getX() + childAt.getX()))) - f12Var.W.b;
                    f12Var.S();
                    tz tzVar = f12Var.i3;
                    float f = tzVar.F > 0.0f ? tzVar.E : tzVar.u;
                    gc1 gc1Var = f12Var.J4;
                    if (gc1Var != null && gc1Var.g()) {
                        f = Math.max(f, f12Var.J4.e() + f12Var.J4.getY());
                    }
                    float f2 = y < f ? f - y : 0.0f;
                    if (f2 != this.o0) {
                        this.o0 = f2;
                        k52 k52Var3 = this.h0;
                        if (k52Var3 != null) {
                            k52Var3.invalidateOutline();
                            this.h0.invalidate();
                        }
                    }
                    float f3 = tzVar.H > 0.0f ? tzVar.G : tzVar.e;
                    gc1 gc1Var2 = f12Var.J4;
                    if (gc1Var2 != null) {
                        f3 -= gc1Var2.d() - pm.M(6.0f);
                    }
                    float measuredHeight = childAt.getMeasuredHeight() + this.b1.b;
                    if (y + measuredHeight > f3) {
                        this.p0 = Math.min(-pm.M(5.0f), y - f3) + measuredHeight;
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
                k52 k52Var4 = this.h0;
                if (k52Var4 != null) {
                    k52Var4.invalidateOutline();
                    this.h0.invalidate();
                }
            }
            fArr[0] = pm.M(-400.0f);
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
                if (!(obj instanceof vp6)) {
                    break;
                }
                e0((vp6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean o0(vp6 vp6Var) {
        boolean z = this.L0;
        ave aveVar = this.c;
        f12 f12Var = this.d;
        if (z || !vp6Var.b) {
            if (this.M0 || vp6Var.b) {
                return false;
            }
            if (!f12Var.J()) {
                dja.u(null, 2131749201, new d41(f12Var.B2, aveVar), null);
                return true;
            }
        } else if (!f12Var.J()) {
            dja.u(null, 2131749197, new d41(f12Var.B2, aveVar), null);
            return true;
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.n1 != i5) {
            this.n1 = i5;
            p52 p52Var = this.V;
            if (p52Var != null) {
                p52Var.f();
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
        String M0 = md6.M0(2131751077, null);
        c8 c8Var = this.w1;
        c8Var.setText(M0);
        c8Var.setAnimatedIcon(R.raw.photo_spoiler);
        this.d.t2.T(1);
        HashMap hashMap = V1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((vp6) ((Map.Entry) it.next()).getValue()).e();
            }
            hashMap.clear();
            W1.clear();
        }
        ArrayList arrayList = U1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                vp6 vp6Var = (vp6) arrayList.get(i);
                new File(vp6Var.I).delete();
                if (vp6Var.h != null) {
                    new File(vp6Var.h).delete();
                }
                if (vp6Var.c != null) {
                    new File(vp6Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.V.f();
        this.P.f();
    }

    @Override // t02
    public final int r() {
        return 1;
    }

    public final void r0(boolean z) {
        k52 k52Var;
        if (this.H0 || this.h0 == null) {
            return;
        }
        int i = this.Z0;
        int[] iArr = this.u0;
        iArr[1] = i;
        iArr[2] = (i << 1) + this.b1.b;
        Runnable runnable = this.C0;
        if (runnable != null) {
            pm.r(runnable);
            this.C0 = null;
        }
        pm.n3(this.d, ((double) pm.B(eve.u0(eve.U6, this.c))) > 0.721d);
        TextView textView = this.E0;
        a52 a52Var = this.N;
        ke keVar = this.y0;
        a52 a52Var2 = this.T;
        ImageView[] imageViewArr = this.k0;
        qcg qcgVar = this.A0;
        if (z) {
            this.L1 = this.h0.getTranslationY();
            this.s0 = true;
            if (a52Var2 != null) {
                a52Var2.invalidate();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(keVar, (Property<ke, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(qcgVar, (Property<qcg, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(a52Var, (Property<a52, Float>) property, 0.0f));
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
            animatorSet.setInterpolator(q33.f);
            animatorSet.addListener(new z42(this, (byte) 3));
            animatorSet.start();
        } else {
            this.K1 = false;
            setAlertKeepScreenOn(false);
            setCameraOpenProgress(0.0f);
            iArr[0] = 0;
            setCameraOpenProgress(0.0f);
            keVar.setAlpha(0.0f);
            keVar.setVisibility(8);
            qcgVar.setAlpha(0.0f);
            qcgVar.setTag(null);
            qcgVar.setVisibility(8);
            a52Var.setAlpha(0.0f);
            textView.setAlpha(0.0f);
            a52Var.setVisibility(8);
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
            k52 k52Var2 = this.h0;
            if (k52Var2 != null) {
                k52Var2.setFpsLimit(30);
                this.h0.setSystemUiVisibility(1024);
            }
            if (a52Var2 != null) {
                a52Var2.invalidate();
            }
        }
        k52 k52Var3 = this.h0;
        if (k52Var3 != null) {
            k52Var3.setImportantForAccessibility(0);
        }
        a52Var2.setImportantForAccessibility(0);
        if (a3i.e(360928) || (k52Var = this.h0) == null) {
            return;
        }
        k52Var.showTexture(false, z);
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
        h95 h95Var = this.d1.c;
        return pm.V1(h95Var.v >= 5 ? 0.85f : 1.0f, h95Var.w >= 5 ? 0.85f : 1.0f, h95Var.G);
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
        f12 f12Var = this.d;
        f12Var.getClass();
        pz pzVar = f12Var.b;
        float width = pzVar.getWidth();
        float height = pzVar.getHeight();
        float[] fArr = this.m0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.L1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h0.getLayoutParams();
        float textureHeight = this.h0.getTextureHeight(f2, f3) / this.h0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.K1;
        k52 k52Var = this.h0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            k52Var.getTextureView().setScaleX(f10);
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
            k52Var.getTextureView().setScaleX(1.0f);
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
                vp6 vp6Var = (vp6) ((Map.Entry) it.next()).getValue();
                vp6Var.N = j;
                vp6Var.M = j > 0;
                vp6Var.R = false;
            }
        }
        O(getSelectedItemsCount());
        if (n0(false)) {
            Z0();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        f12 f12Var = this.d;
        if (f12Var.H == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            a52 a52Var = this.T;
            int childCount = a52Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = a52Var.getChildAt(i);
                if (childAt instanceof qa8) {
                    ((qa8) childAt).setMarkPulse(1.0f + f2);
                }
            }
        }
        super.setTranslationY(f);
        f12Var.d.invalidate();
        invalidate();
    }

    @Override // t02
    public final void t() {
        m0();
        invalidate();
    }

    public final int t0(int i) {
        int i2 = this.g1;
        int M = pm.M(2.0f);
        int M2 = pm.M(2.0f);
        int max = Math.max(1, i);
        return Math.max(Math.min(1, M2), Math.min(M2, Math.round(Math.max(0, (Math.max(0, i2 - (Math.max(M, M2) << 1)) - ((max - 1) * M2)) / max) * 0.017857144f)));
    }

    @Override // t02
    public final void u() {
        m0();
        k52 k52Var = this.h0;
        if (k52Var != null) {
            k52Var.invalidateOutline();
            this.h0.invalidate();
        }
        invalidate();
    }

    public final float u0(View view) {
        f12 f12Var = this.d;
        tz tzVar = f12Var.i3;
        return pm.V1(f12Var.d.getY() + (tzVar.H > 0.0f ? tzVar.G : tzVar.e), f12Var.b.getHeight(), this.t0) - view.getY();
    }

    @Override // t02
    public final boolean v(MotionEvent motionEvent) {
        k52 k52Var;
        if (!this.s0) {
            if (this.q0 && motionEvent != null) {
                boolean z = this.V0;
                qcg qcgVar = this.A0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.T0;
                    qcgVar.getHitRect(rect);
                    if (qcgVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    a52 a52Var = this.N;
                    TextView textView = this.E0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.k0;
                    ke keVar = this.y0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.R0 && motionEvent.getPointerCount() == 2 && !this.X0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (this.S0) {
                                if (this.h0 != null) {
                                    float M = (hypot - this.P0) / pm.M(100.0f);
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
                                    qcgVar.b(false, f);
                                    this.d.d.invalidate();
                                    this.h0.setZoom(this.Q0);
                                    S0(true);
                                    return true;
                                }
                            } else if (Math.abs(hypot - this.P0) >= pm.d1(false, 0.4f)) {
                                this.P0 = hypot;
                                this.S0 = true;
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f3 = y - this.U0;
                            if (this.W0) {
                                if (Math.abs(f3) > pm.d1(false, 0.4f)) {
                                    this.W0 = false;
                                    this.X0 = true;
                                    return true;
                                }
                            } else if (this.X0 && (k52Var = this.h0) != null) {
                                k52Var.setTranslationY(k52Var.getTranslationY() + f3);
                                this.U0 = y;
                                qcgVar.setTag(null);
                                Runnable runnable = this.C0;
                                if (runnable != null) {
                                    pm.r(runnable);
                                    this.C0 = null;
                                }
                                if (keVar.getTag() == null) {
                                    keVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(keVar, (Property<ke, Float>) property, 0.0f), ObjectAnimator.ofFloat(qcgVar, (Property<qcg, Float>) property, 0.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(a52Var, (Property<a52, Float>) property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(q33.f);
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
                            k52 k52Var2 = this.h0;
                            if (k52Var2 != null) {
                                if (Math.abs(k52Var2.getTranslationY()) > this.h0.getMeasuredHeight() / 6.0f) {
                                    r0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<k52, Float>) View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(keVar, (Property<ke, Float>) property, 1.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(a52Var, (Property<a52, Float>) property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.x0);
                                animatorSet2.start();
                                keVar.setTag(null);
                                return true;
                            }
                        } else {
                            k52 k52Var3 = this.h0;
                            if (k52Var3 != null && !this.S0) {
                                k52Var3.getLocationOnScreen(this.n0);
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
        f12 f12Var = this.d;
        tz tzVar = f12Var.i3;
        return pm.V1(f12Var.d.getY() + (tzVar.F > 0.0f ? tzVar.E : tzVar.u), 0.0f, this.t0) - view.getY();
    }

    @Override // t02
    public final void w() {
        jq7.e().n(this, jq7.u4);
        iv4.a().c(this.u1);
        pm.r(this.t1);
        this.s1 = null;
    }

    public final qa8 w0(int i) {
        a52 a52Var = this.T;
        int childCount = a52Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = a52Var.getChildAt(i2);
            if (childAt.getTop() < a52Var.getMeasuredHeight() - this.d.i0() && (childAt instanceof qa8)) {
                qa8 qa8Var = (qa8) childAt;
                if (qa8Var.getImageView().getTag() != null && ((Integer) qa8Var.getImageView().getTag()).intValue() == i) {
                    return qa8Var;
                }
            }
        }
        return null;
    }

    @Override // t02
    public final boolean x() {
        if (this.s0) {
            return true;
        }
        if (this.q0) {
            r0(true);
            return true;
        }
        f95 f95Var = this.d1;
        if (f95Var != null) {
            f95Var.c();
        }
        A0(true);
        return false;
    }

    public final vp6 x0(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = U1;
        int size = arrayList.size();
        if (i < size) {
            return (vp6) arrayList.get(i);
        }
        int i2 = i - size;
        cu4 cu4Var = this.o1;
        if (cu4Var == null) {
            return null;
        }
        fu4[] fu4VarArr = cu4Var.e;
        if (i2 < fu4VarArr.length) {
            return Y1.b0(fu4VarArr[i2]);
        }
        return null;
    }

    @Override // t02
    public final void y(int i) {
        A0((i == 0 || i == 2) ? false : true);
    }

    public final int y0(int i, int i2, int i3) {
        int t0;
        if (this.k1) {
            t0 = pm.M(400.0f);
        } else {
            p52 p52Var = this.V;
            int b = p52Var.b() - 1;
            if (this.K0 && !this.k1 && p52Var.e && !this.j1) {
                int i4 = p52Var.s;
                b = i4 + (i4 <= i ? 0 : 1);
            }
            t0 = (t0(i) + i2) * ((int) Math.ceil(b / i));
        }
        boolean z = this.r;
        f12 f12Var = this.d;
        return Math.max(0, (((i3 - (z ? 0 : f12Var.W.c)) - this.f) - (pm.M(6.0f) + f12Var.N0())) - t0);
    }
}
