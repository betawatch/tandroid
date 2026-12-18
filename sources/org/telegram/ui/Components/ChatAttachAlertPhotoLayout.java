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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ChatAttachAlertPhotoLayout extends r32 implements r18 {
    public static boolean T1;
    public static final ArrayList U1 = new ArrayList();
    public static final HashMap V1 = new HashMap();
    public static final ArrayList W1 = new ArrayList();
    public static int X1 = -1;
    public static final br4 Y1 = new br4((byte) 2);
    public final fpd A0;
    public final c8 A1;
    public AnimatorSet B0;
    public final uh7 B1;
    public Runnable C0;
    public final boolean C1;
    public Boolean D0;
    public final ro D1;
    public final TextView E0;
    public boolean E1;
    public final TextView F0;
    public final d82 F1;
    public final ImageView G0;
    public final wh G1;
    public boolean H0;
    public p07 H1;
    public boolean I0;
    public final n72 I1;
    public boolean J0;
    public ObjectAnimator J1;
    public boolean K0;
    public boolean K1;
    public boolean L0;
    public float L1;
    public final boolean M;
    public boolean M0;
    public float M1;
    public final a82 N;
    public boolean N0;
    public float N1;
    public final zs O;
    public boolean O0;
    public float O1;
    public final q82 P;
    public float P0;
    public float P1;
    public final f82 Q;
    public float Q0;
    public int Q1;
    public final TextView R;
    public boolean R0;
    public ViewPropertyAnimator R1;
    public final Drawable S;
    public boolean S0;
    public int S1;
    public final a82 T;
    public final Rect T0;
    public final z42 U;
    public float U0;
    public final q82 V;
    public boolean V0;
    public final v84 W;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public int Z0;
    public final go9 a0;
    public int a1;
    public int b0;
    public final z32 b1;
    public boolean c0;
    public int c1;
    public byte d0;
    public final zg5 d1;
    public int e0;
    public final dh5 e1;
    public boolean f0;
    public final z32 f1;
    public AnimatorSet g0;
    public int g1;
    public l82 h0;
    public int h1;
    public final m82 i0;
    public boolean i1;
    public final j82 j0;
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
    public n15 o1;
    public float p0;
    public n15 p1;
    public boolean q0;
    public ArrayList q1;
    public boolean r0;
    public p25 r1;
    public boolean s0;
    public p25 s1;
    public float t0;
    public final n72 t1;
    public final int[] u0;
    public final n82 u1;
    public int v0;
    public boolean v1;
    public x72 w0;
    public final c8 w1;
    public final DecelerateInterpolator x0;
    public final c8 x1;
    public final ld y0;
    public final c8 y1;
    public final ShutterButton z0;
    public final c8 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatAttachAlertPhotoLayout(d42 d42Var, Context context, boolean z, boolean z2, f6c f6cVar) {
        super(d42Var, f6cVar, context);
        this.k0 = new ImageView[2];
        this.m0 = new float[2];
        this.n0 = new int[2];
        byte b = 5;
        this.u0 = new int[5];
        this.x0 = new DecelerateInterpolator(1.5f);
        this.D0 = null;
        this.T0 = new Rect();
        this.Z0 = cm.M(80.0f);
        byte b2 = 3;
        this.a1 = 3;
        this.b1 = new z32();
        this.f1 = new z32();
        this.t1 = new n72(this, (byte) 4);
        n82 n82Var = new n82(this);
        this.u1 = n82Var;
        final byte b3 = 1;
        this.v1 = true;
        this.D1 = new ro((int[]) null);
        this.F1 = new d82(this);
        this.I1 = new n72(this, b);
        byte b4 = 0;
        this.Q1 = 0;
        this.C1 = z;
        this.M = z2;
        ArrayList arrayList = t25.a().c;
        if (!arrayList.contains(n82Var)) {
            arrayList.add(n82Var);
        }
        v18.e().b(this, v18.q4);
        jz jzVar = d42Var.b;
        d42 d42Var2 = this.d;
        this.E1 = d42Var2.c2 != 0;
        f82 f82Var = new f82(this, context, d42Var2.j2.w(), f6cVar, (byte) 0);
        this.Q = f82Var;
        f82Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.R = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = j6c.d5;
        m7c.X(textView, i, f6cVar);
        textView.setText(on6.M0(2131752197, null));
        textView.setTypeface(cm.o());
        Drawable e = y40.e(context, R.drawable.ic_arrow_drop_down);
        this.S = e;
        m7c.x(this, e, i, f6cVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, cm.M(10.0f), 0);
        f82Var.addView(textView, zdf.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.D(true);
        k0(false);
        uh7 uh7Var = new uh7(context, R.raw.position_below, on6.M0(2131752535, null), R.raw.position_above, on6.M0(2131752534, null), f6cVar);
        this.B1 = uh7Var;
        uh7Var.a(!this.d.k1, false);
        byte b5 = 7;
        this.A1 = this.d.t2.e(7, R.drawable.msg_view_file, on6.M0(2131753942, null));
        this.d.t2.a(5);
        this.d.t2.e(4, R.drawable.msg_openin, on6.M0(2131747402, null));
        this.x1 = this.d.t2.e(1, R.drawable.msg_filehq, on6.M0(2131745183, null));
        this.d.t2.e(0, R.drawable.msg_ungroup, on6.M0(2131745182, null));
        this.d.t2.a(6);
        this.w1 = this.d.t2.e(3, R.drawable.msg_spoiler, on6.M0(2131751113, null));
        this.y1 = this.d.t2.e(2, R.drawable.menu_quality_hd, on6.M0(2131745219, null));
        t7 t7Var = this.d.t2;
        t7Var.q();
        uh7Var.setMinimumWidth(cm.M(196.0f));
        uh7Var.setTag(8);
        t7Var.b.addView(uh7Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) uh7Var.getLayoutParams();
        if (on6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = cm.M(48.0f);
        uh7Var.setLayoutParams(layoutParams);
        uh7Var.setOnClickListener(new u6(t7Var, b2));
        this.z1 = this.d.t2.e(9, R.drawable.menu_feature_paid, on6.M0(2131747336, null));
        this.d.t2.setFitSubItems(true);
        a82 a82Var = new a82(this, context, f6cVar, b3);
        this.T = a82Var;
        a82Var.setFastScrollEnabled(1);
        a82Var.setFastScrollVisible(true);
        a82Var.getFastScroll().setAlpha(0.0f);
        a82Var.getFastScroll().a = false;
        a82Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        a82Var.getFastScroll().setClipToOutline(true);
        a82Var.getFastScroll().l0 = this.d.N0();
        q82 q82Var = new q82(this, context, z2);
        this.V = q82Var;
        a82Var.setAdapter(q82Var);
        a82Var.j(new g82(this, b4));
        tn9 b6 = a82Var.getRecycledViewPool().b(0);
        b6.b = (byte) 120;
        ArrayList arrayList2 = b6.a;
        while (arrayList2.size() > 120) {
            nk4.v(1, arrayList2);
        }
        this.T.i(new o82(this));
        this.T.i(new ls(this.b1, b5));
        a82 a82Var2 = this.T;
        m82 m82Var = new m82(this, a82Var2);
        this.i0 = m82Var;
        a82Var2.i(m82Var);
        q82 q82Var2 = this.V;
        for (int i2 = 0; i2 < 8; i2++) {
            q82Var2.h.add(q82Var2.M());
        }
        q82Var2.getClass();
        this.T.setClipToPadding(false);
        this.T.setItemAnimator(null);
        this.T.setLayoutAnimation(null);
        this.T.setVerticalScrollBarEnabled(false);
        m7c.H(this.T, j6c.u5, f6cVar);
        addView(this.T, zdf.d(-1, -1.0f, v18.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.T.setOnScrollListener(new h82(this, null == true ? 1 : 0));
        z42 z42Var = new z42(this, this.a1, b3);
        this.U = z42Var;
        z42Var.O = new ws0(this, b2);
        this.T.setLayoutManager(z42Var);
        a82 a82Var3 = this.T;
        wh whVar = new wh(this, z2, f6cVar, b);
        this.G1 = whVar;
        a82Var3.setOnItemClickListener(whVar);
        this.T.setOnItemLongClickListener(new o72(this, (byte) 2));
        go9 go9Var = new go9(new uu6(this));
        this.a0 = go9Var;
        this.T.k(go9Var);
        a82 a82Var4 = this.T;
        y2a y2aVar = new y2a((Object) this, (byte) 22);
        int[] iArr = new int[5];
        for (int i3 = 0; i3 < 5; i3++) {
            iArr[i3] = 2 + i3;
        }
        zg5 zg5Var = new zg5(a82Var4, y2aVar, new bh5(iArr));
        this.d1 = zg5Var;
        a82 a82Var5 = this.T;
        this.e1 = new dh5(a82Var5, zg5Var, new sud((Object) this, (byte) 19));
        a82Var5.k(zg5Var.d);
        setBlur3Capture(this.T);
        this.n = true;
        v84 v84Var = new v84(context, f6cVar);
        this.W = v84Var;
        v84Var.setText(on6.M0(2131747790, null));
        v84Var.setOnTouchListener(null);
        v84Var.setTextSize(16);
        addView(v84Var, zdf.c(-2.0f, -1));
        if (this.v1) {
            v84Var.b();
        } else {
            v84Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        j82 j82Var = new j82(context, paint);
        this.j0 = j82Var;
        cm.W3(j82Var, false, 1.0f, true, false);
        j82Var.setBackgroundResource(R.drawable.system);
        j82Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        j82Var.setTextSize(1, 15.0f);
        j82Var.setTypeface(cm.o());
        j82Var.setAlpha(0.0f);
        j82Var.setTextColor(-1);
        j82Var.setPadding(cm.M(24.0f), cm.M(5.0f), cm.M(10.0f), cm.M(5.0f));
        jzVar.addView(j82Var, zdf.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        ld ldVar = new ld((byte) 11, context, (Object) this);
        this.y0 = ldVar;
        ldVar.setVisibility(8);
        ldVar.setAlpha(0.0f);
        jzVar.addView(ldVar, zdf.e(-1, v18.J1, 83));
        TextView textView2 = new TextView(context);
        this.E0 = textView2;
        textView2.setBackgroundResource(R.drawable.photos_rounded);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(cm.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.photos_arrow, 0);
        textView2.setCompoundDrawablePadding(cm.M(4.0f));
        textView2.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        jzVar.addView(textView2, zdf.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: m72
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l82 l82Var;
                l82 l82Var2;
                byte b7 = b3;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b7) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (l82Var = chatAttachAlertPhotoLayout.h0) != null && l82Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, cm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, -cm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(i83.f);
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
                        if (!chatAttachAlertPhotoLayout.H0 && (l82Var2 = chatAttachAlertPhotoLayout.h0) != null && l82Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new z72(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        fpd fpdVar = new fpd(context);
        this.A0 = fpdVar;
        fpdVar.setVisibility(8);
        fpdVar.setAlpha(0.0f);
        jzVar.addView(fpdVar, zdf.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        fpdVar.setDelegate(new o72(this, (byte) 3));
        ShutterButton shutterButton = new ShutterButton(context);
        shutterButton.b = new DecelerateInterpolator();
        shutterButton.x = new x1b((Object) shutterButton, (byte) (null == true ? 1 : 0));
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
        shutterButton.f = z1b.a;
        this.z0 = shutterButton;
        ldVar.addView(shutterButton, zdf.e(84, 84, 17));
        shutterButton.setDelegate(new y72(this, f6cVar, jzVar));
        shutterButton.setFocusable(true);
        shutterButton.setContentDescription(on6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.G0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ldVar.addView(imageView, zdf.e(48, 48, 21));
        final byte b7 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: m72
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l82 l82Var;
                l82 l82Var2;
                byte b72 = b7;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b72) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (l82Var = chatAttachAlertPhotoLayout.h0) != null && l82Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, cm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, -cm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(i83.f);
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
                        if (!chatAttachAlertPhotoLayout.H0 && (l82Var2 = chatAttachAlertPhotoLayout.h0) != null && l82Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new z72(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setContentDescription(on6.M0(2131754747, null));
        int i4 = 0;
        while (i4 < b7) {
            this.k0[i4] = new ImageView(context);
            this.k0[i4].setScaleType(ImageView.ScaleType.CENTER);
            this.k0[i4].setVisibility(4);
            this.y0.addView(this.k0[i4], zdf.e(48, 48, 51));
            ImageView imageView2 = this.k0[i4];
            final Object[] objArr = null == true ? 1 : 0;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: m72
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l82 l82Var;
                    l82 l82Var2;
                    byte b72 = objArr;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    byte b8 = 0;
                    switch (b72) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.T1;
                            if (!chatAttachAlertPhotoLayout.l0 && (l82Var = chatAttachAlertPhotoLayout.h0) != null && l82Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, cm.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property, -cm.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(i83.f);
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
                            if (!chatAttachAlertPhotoLayout.H0 && (l82Var2 = chatAttachAlertPhotoLayout.h0) != null && l82Var2.isInited()) {
                                chatAttachAlertPhotoLayout.r0 = false;
                                chatAttachAlertPhotoLayout.h0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new z72(chatAttachAlertPhotoLayout, b8));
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
        textView3.setText(on6.M0(2131743790, null));
        textView3.setShadowLayer(cm.M(3.33333f), 0.0f, cm.M(0.666f), 1275068416);
        textView3.setPadding(cm.M(6.0f), 0, cm.M(6.0f), 0);
        this.y0.addView(textView3, zdf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        a82 a82Var6 = new a82(this, context, f6cVar, null == true ? 1 : 0);
        this.N = a82Var6;
        a82Var6.setVerticalScrollBarEnabled(true);
        q82 q82Var3 = new q82(this, context, false);
        this.P = q82Var3;
        a82Var6.setAdapter(q82Var3);
        for (int i5 = 0; i5 < 8; i5++) {
            q82Var3.h.add(q82Var3.M());
        }
        a82Var6.setClipToPadding(false);
        a82Var6.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        a82Var6.setItemAnimator(null);
        a82Var6.setLayoutAnimation(null);
        a82Var6.setOverScrollMode(2);
        a82Var6.setVisibility(4);
        a82Var6.setAlpha(0.0f);
        jzVar.addView(a82Var6, zdf.c(80.0f, -1));
        zs zsVar = new zs((byte) 3, null == true ? 1 : 0, null == true ? 1 : 0);
        this.O = zsVar;
        a82Var6.setLayoutManager(zsVar);
        a82Var6.setOnItemClickListener(new m5((byte) 2));
    }

    public static void D0() {
        if (t25.a().d == null) {
            MediaController.M();
        }
    }

    public static void N0(ImageView imageView, String str) {
        str.getClass();
        switch (str) {
            case "on":
                imageView.setImageResource(R.drawable.flash_on);
                imageView.setContentDescription(on6.M0(2131754909, null));
                break;
            case "off":
                imageView.setImageResource(R.drawable.flash_off);
                imageView.setContentDescription(on6.M0(2131754910, null));
                break;
            case "auto":
                imageView.setImageResource(R.drawable.flash_auto);
                imageView.setContentDescription(on6.M0(2131754911, null));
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
            if (entry.getValue() instanceof p07) {
                p07 p07Var = (p07) entry.getValue();
                if (p07Var.d() && p07Var.i()) {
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
            if (!TextUtils.isEmpty(obj instanceof p07 ? ((p07) obj).a : obj instanceof t07 ? ((t07) obj).I : null)) {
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

    public static boolean y0() {
        HashMap hashMap = V1;
        if (hashMap.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if ((entry.getValue() instanceof p07) && ((p07) entry.getValue()).d()) {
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
        m82 m82Var = this.i0;
        m82Var.m();
        m82Var.e = -1;
        l82 l82Var = this.h0;
        l82Var.setDelegate(null);
        l82Var.destroy(z, null);
        AnimatorSet animatorSet = this.g0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.g0 = null;
        }
        this.h0 = null;
        cm.g3(new e02(this, l82Var, (byte) 19), 300L);
        this.r0 = false;
    }

    @Override // r32
    public final void B() {
        l82 l82Var = this.h0;
        if (l82Var != null) {
            l82Var.setVisibility(8);
        }
        for (Map.Entry entry : V1.entrySet()) {
            if (entry.getValue() instanceof p07) {
                ((p07) entry.getValue()).getClass();
            }
        }
        this.V.f();
    }

    public final boolean B0() {
        Activity X = cm.X(getContext());
        if (X == null) {
            X = this.d.n1.getParentActivity();
        }
        if (X != null) {
            return Build.VERSION.SDK_INT >= 33 ? (X.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && X.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true : X.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
        }
        return true;
    }

    @Override // r32
    public final void C() {
        zg5 zg5Var = this.d1;
        if (zg5Var != null) {
            zg5Var.c();
        }
        this.f0 = true;
        byte b = 0;
        boolean z = ((this.d.L1 instanceof y82) || this.q0) ? false : true;
        if (!z) {
            a82 a82Var = this.T;
            int childCount = a82Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                if (a82Var.getChildAt(i) instanceof gn8) {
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
        ViewPropertyAnimator withEndAction = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(i83.j).withEndAction(new n72(this, b));
        this.R1 = withEndAction;
        withEndAction.start();
        if (!z) {
            J0();
            return;
        }
        l82 l82Var = this.h0;
        A0(true);
        if (l82Var != null) {
            l82Var.setVisibility(4);
        }
    }

    public final boolean C0() {
        zg5 zg5Var = this.d1;
        return zg5Var != null && zg5Var.g();
    }

    @Override // r32
    public final void D(float f) {
        l82 l82Var = this.h0;
        if (l82Var != null) {
            l82Var.setAlpha(f);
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
        d42 d42Var = this.d;
        org.telegram.ui.ActionBar.e eVar = d42Var.n1;
        return ((eVar instanceof zw1) && ((zw1) eVar).j4 == 5) ? eVar.getMessagesController().q4.t0.f() - ((zw1) d42Var.n1).P6.size() : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:22|(1:24)|(1:29)|(6:31|(5:33|(1:35)|36|(1:38)|(1:40))|98|42|(1:97)|46)(1:99)|(1:96)(1:51)|52|53|54|55|(4:57|58|(2:60|61)|63)|64|65|66|67|68|69) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (fr1.t(r13) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015e, code lost:
    
        pj4.g(r0, true);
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
        d42 d42Var = this.d;
        boolean z = d42Var.Z0;
        org.telegram.ui.ActionBar.e eVar = d42Var.n1;
        if (z) {
            return;
        }
        T1 = true;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        if (i == 0) {
            PhotoViewer.q0().T1(eVar.getParentActivity(), null, this.c);
            PhotoViewer q0 = PhotoViewer.q0();
            int i4 = d42Var.Z2;
            boolean z2 = d42Var.a3;
            q0.h = i4;
            q0.n = z2;
            Pair O0 = cm.O0(str);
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
                    p07 p07Var = new p07(i6, str, ((Integer) O0.first).intValue(), false, i5, i3);
                    p07Var.m(O0);
                    p07Var.L = true;
                    I0(p07Var, false, true);
                    return;
                }
            } catch (Exception unused2) {
                i2 = 0;
            }
            int i52 = i2;
            int i62 = X1;
            X1 = i62 - 1;
            p07 p07Var2 = new p07(i62, str, ((Integer) O0.first).intValue(), false, i52, i3);
            p07Var2.m(O0);
            p07Var2.L = true;
            I0(p07Var2, false, true);
            return;
        }
        if (i == 2) {
            if (g31.a) {
                pj4.b("pic path " + str);
            }
            if (intent != null && str != null && fr1.t(str)) {
                intent = null;
            }
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    if (g31.a) {
                        pj4.b("video record uri " + data.toString());
                    }
                    str2 = cm.U0(data);
                    if (g31.a) {
                        pj4.b("resolved path = " + str2);
                    }
                    if (str2 != null) {
                    }
                }
                str2 = str;
                if (!(eVar instanceof zw1) || !((zw1) eVar).B()) {
                    cm.e(str);
                }
                str3 = null;
            } else {
                str2 = null;
                str3 = str;
            }
            String str4 = (str2 == null && str3 != null && fr1.t(str3)) ? str3 : str2;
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
                pj4.g(e2, true);
            }
            try {
                mediaMetadataRetriever.setDataSource(str4);
                r13 = mediaMetadataRetriever.extractMetadata(9) != null ? (int) Math.ceil(Long.parseLong(r0) / 1000.0f) : 0L;
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                e = e3;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                pj4.g(e, true);
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                Bitmap q = noa.q(1, str4);
                File file = new File(kj4.A(4), "-2147483648_" + hwa.p() + ".jpg");
                q.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file));
                hwa.x();
                int i7 = X1;
                X1 = i7 - 1;
                p07 p07Var3 = new p07(i7, str4, 0, true, q.getWidth(), q.getHeight());
                p07Var3.E = (int) r13;
                p07Var3.c = file.getAbsolutePath();
                I0(p07Var3, false, true);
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
                    pj4.g(e4, true);
                    throw th;
                }
            }
            Bitmap q2 = noa.q(1, str4);
            File file2 = new File(kj4.A(4), "-2147483648_" + hwa.p() + ".jpg");
            q2.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file2));
            hwa.x();
            int i72 = X1;
            X1 = i72 - 1;
            p07 p07Var32 = new p07(i72, str4, 0, true, q2.getWidth(), q2.getHeight());
            p07Var32.E = (int) r13;
            p07Var32.c = file2.getAbsolutePath();
            I0(p07Var32, false, true);
        }
    }

    public final void G0(boolean z) {
        l82 l82Var;
        l82 l82Var2 = this.h0;
        if (l82Var2 == null || this.g0 != null) {
            return;
        }
        d42 d42Var = this.d;
        if (d42Var.Q) {
            return;
        }
        l82Var2.initTexture();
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
        a82 a82Var = this.N;
        if (isEmpty) {
            textView2.setVisibility(4);
            a82Var.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            a82Var.setVisibility(0);
        }
        if (d42Var.i0().w && isFocusable()) {
            d42Var.i0().l();
        }
        fpd fpdVar = this.A0;
        fpdVar.setVisibility(0);
        fpdVar.setAlpha(0.0f);
        ld ldVar = this.y0;
        ldVar.setVisibility(0);
        ldVar.setTag(null);
        int[] iArr = this.u0;
        iArr[0] = 0;
        int i2 = this.Z0;
        iArr[1] = i2;
        byte b = 2;
        iArr[2] = (i2 << 1) + this.b1.b;
        this.L1 = 0.0f;
        this.K1 = true;
        l82 l82Var3 = this.h0;
        if (l82Var3 != null) {
            l82Var3.setFpsLimit(-1);
        }
        d42Var.j(this);
        cm.l3(d42Var, false);
        setAlertKeepScreenOn(true);
        a82 a82Var2 = this.T;
        ImageView[] imageViewArr = this.k0;
        if (z) {
            setCameraOpenProgress(0.0f);
            this.s0 = true;
            if (a82Var2 != null) {
                a82Var2.invalidate();
            }
            this.D1.d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(ldVar, (Property<ld, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(a82Var, (Property<a82, Float>) property, 1.0f));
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
            animatorSet.setInterpolator(i83.f);
            animatorSet.addListener(new z72(this, b));
            animatorSet.start();
        } else {
            setCameraOpenProgress(1.0f);
            ldVar.setAlpha(1.0f);
            textView2.setAlpha(1.0f);
            a82Var.setAlpha(1.0f);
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
            d42Var.g3.s0();
            l82 l82Var4 = this.h0;
            if (l82Var4 != null) {
                l82Var4.setSystemUiVisibility(1028);
            }
        }
        this.q0 = true;
        m82 m82Var = this.i0;
        if (m82Var != null) {
            m82Var.e = -1;
        }
        l82 l82Var5 = this.h0;
        if (l82Var5 != null) {
            l82Var5.setImportantForAccessibility(2);
        }
        a82Var2.setImportantForAccessibility(4);
        a82Var2.invalidate();
        if (fk6.e(360928) || (l82Var = this.h0) == null || !l82Var.isInited()) {
            return;
        }
        this.h0.showTexture(true, z);
    }

    @Override // r32
    public final void H(boolean z) {
        l0();
        l82 l82Var = this.h0;
        if (l82Var != null) {
            l82Var.invalidateOutline();
            this.h0.invalidate();
        }
    }

    public final void H0() {
        if (hwa.u0) {
            G0(true);
            return;
        }
        d42 d42Var = this.d;
        x32 x32Var = d42Var.g3;
        if (x32Var != null) {
            x32Var.G0(0, false, true, 0, 0, 0L, d42Var.v0(), false, 0L);
        }
    }

    @Override // r32
    public final void I(int i) {
        TLRPC.Chat g0;
        boolean z;
        boolean z2;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        d42 d42Var = this.d;
        if (i == 8) {
            d42Var.T0(!d42Var.k1, true);
            this.B1.a(!d42Var.k1, true);
            z2b z2bVar = d42Var.k2;
            if (z2bVar != null) {
                z2bVar.v(true);
            }
            t7 t7Var = d42Var.t2;
            if (t7Var != null) {
                t7Var.p();
                return;
            }
            return;
        }
        if ((i == 0 || i == 1) && d42Var.Z2 > 0 && W1.size() > 1 && (g0 = d42Var.g0()) != null && !dg2.N(g0) && g0.slowmode_enabled) {
            ek.L(getContext(), on6.M0(2131744908, null), on6.M0(2131744900, null), null, null, this.c).o();
            return;
        }
        f6c f6cVar = this.c;
        HashMap hashMap = V1;
        final byte b = 0;
        if (i == 0) {
            ug7 ug7Var = d42Var.O2;
            org.telegram.ui.ActionBar.e eVar = d42Var.n1;
            if (ug7Var == null && (eVar instanceof zw1) && ((zw1) eVar).a8()) {
                ek.I(getContext(), ((zw1) eVar).a(), new o72(this, b), f6cVar);
                return;
            } else {
                ek.X(d42Var.Q2, d42Var.j0(), d42Var.e0() + hashMap.size(), new yvc(this) { // from class: p72
                    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                    {
                        this.b = this;
                    }

                    @Override // yvc
                    public final void a(Object obj) {
                        byte b2 = b;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                        Long l = (Long) obj;
                        switch (b2) {
                            case 0:
                                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                                d42 d42Var2 = chatAttachAlertPhotoLayout.d;
                                d42Var2.B();
                                d42Var2.g3.G0(7, false, true, 0, 0, 0L, d42Var2.v0(), false, l.longValue());
                                break;
                            default:
                                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                                d42 d42Var3 = chatAttachAlertPhotoLayout.d;
                                d42Var3.B();
                                d42Var3.g3.G0(4, true, true, 0, 0, 0L, d42Var3.v0(), false, l.longValue());
                                break;
                        }
                    }
                });
                return;
            }
        }
        if (i == 1) {
            ug7 ug7Var2 = d42Var.O2;
            org.telegram.ui.ActionBar.e eVar2 = d42Var.n1;
            if (ug7Var2 == null && (eVar2 instanceof zw1) && ((zw1) eVar2).a8()) {
                ek.I(getContext(), ((zw1) eVar2).a(), new o72(this, c4 == true ? 1 : 0), f6cVar);
                return;
            }
            int i2 = d42Var.Q2;
            long j0 = d42Var.j0();
            int e0 = d42Var.e0() + hashMap.size();
            final char c5 = c3 == true ? 1 : 0;
            ek.X(i2, j0, e0, new yvc(this) { // from class: p72
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // yvc
                public final void a(Object obj) {
                    byte b2 = c5;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    Long l = (Long) obj;
                    switch (b2) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.T1;
                            d42 d42Var2 = chatAttachAlertPhotoLayout.d;
                            d42Var2.B();
                            d42Var2.g3.G0(7, false, true, 0, 0, 0L, d42Var2.v0(), false, l.longValue());
                            break;
                        default:
                            boolean z4 = ChatAttachAlertPhotoLayout.T1;
                            d42 d42Var3 = chatAttachAlertPhotoLayout.d;
                            d42Var3.B();
                            d42Var3.g3.G0(4, true, true, 0, 0, 0L, d42Var3.v0(), false, l.longValue());
                            break;
                    }
                }
            });
            return;
        }
        q82 q82Var = this.V;
        a82 a82Var = this.T;
        if (i == 3) {
            y82 y82Var = d42Var.z1;
            if (y82Var != null) {
                y82Var.g0();
            }
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((p07) ((Map.Entry) it.next()).getValue()).M) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            final boolean z3 = !z2;
            cm.g3(new Runnable(this) { // from class: q72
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
                            d42 d42Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.w1;
                            c8Var.setText(on6.M0(z4 ? 2131751389 : 2131751113, null));
                            if (!z4) {
                                c8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                d42Var2.t2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    d42Var2.t2.S(6);
                                    break;
                                }
                            } else {
                                c8Var.setIcon(R.drawable.msg_spoiler_off);
                                d42Var2.t2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    d42Var2.t2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.y1;
                            c8Var2.setText(on6.M0(z4 ? 2131745218 : 2131745219, null));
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
                if (entry.getValue() instanceof p07) {
                    p07 p07Var = (p07) entry.getValue();
                    p07Var.M = z3;
                    p07Var.R = false;
                    arrayList.add(Integer.valueOf(p07Var.C));
                }
            }
            a82Var.P(new r72(b, arrayList, z3));
            if (d42Var.K1 != this) {
                q82Var.f();
            }
            y82 y82Var2 = d42Var.z1;
            if (y82Var2 != null) {
                y82Var2.P.invalidate();
                return;
            }
            return;
        }
        if (i == 2) {
            y82 y82Var3 = d42Var.z1;
            if (y82Var3 != null) {
                y82Var3.g0();
            }
            Iterator it2 = hashMap.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((p07) ((Map.Entry) it2.next()).getValue()).c()) {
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
            cm.g3(new Runnable(this) { // from class: q72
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
                            d42 d42Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.w1;
                            c8Var.setText(on6.M0(z42 ? 2131751389 : 2131751113, null));
                            if (!z42) {
                                c8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                d42Var2.t2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    d42Var2.t2.S(6);
                                    break;
                                }
                            } else {
                                c8Var.setIcon(R.drawable.msg_spoiler_off);
                                d42Var2.t2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    d42Var2.t2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.y1;
                            c8Var2.setText(on6.M0(z42 ? 2131745218 : 2131745219, null));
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
                if (entry2.getValue() instanceof p07) {
                    p07 p07Var2 = (p07) entry2.getValue();
                    p07Var2.z = Boolean.valueOf(z4);
                    p07Var2.R = false;
                    arrayList2.add(Integer.valueOf(p07Var2.C));
                }
            }
            a82Var.P(new r72(c == true ? 1 : 0, arrayList2, z4));
            if (d42Var.K1 != this) {
                q82Var.f();
            }
            y82 y82Var4 = d42Var.z1;
            if (y82Var4 != null) {
                y82Var4.P.invalidate();
                return;
            }
            return;
        }
        if (i != 4) {
            if (i == 7) {
                d42Var.s1(d42Var.K1 != d42Var.z1);
                return;
            }
            if (i == 9) {
                fhb.s1(getContext(), getStarsPrice(), true, new c(this, (byte) 28), this.c);
                return;
            }
            if (i >= 10) {
                zg5 zg5Var = this.d1;
                if (zg5Var != null) {
                    zg5Var.c();
                }
                n15 n15Var = (n15) this.q1.get(i - 10);
                this.o1 = n15Var;
                n15 n15Var2 = this.p1;
                TextView textView = this.R;
                if (n15Var == n15Var2) {
                    textView.setText(on6.M0(2131752197, null));
                } else {
                    textView.setText(n15Var.c);
                }
                d42Var.D(true);
                q82Var.f();
                this.P.f();
                this.U.g1(0, -(a82Var.getPaddingTop() - getTopScrollOffset()));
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
                byte b2 = d42Var.c2;
                org.telegram.ui.ActionBar.e eVar3 = d42Var.n1;
                if (b2 != 0) {
                    eVar3.startActivityForResult(createChooser, 14);
                } else {
                    eVar3.startActivityForResult(createChooser, 1);
                }
            } else {
                Intent intent3 = new Intent("android.intent.action.PICK");
                intent3.setType("image/*");
                byte b3 = d42Var.c2;
                org.telegram.ui.ActionBar.e eVar4 = d42Var.n1;
                if (b3 != 0) {
                    eVar4.startActivityForResult(intent3, 14);
                } else {
                    eVar4.startActivityForResult(intent3, 1);
                }
            }
            d42Var.V(true);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void I0(p07 p07Var, boolean z, boolean z2) {
        int i;
        zw1 zw1Var;
        zw1 zw1Var2;
        int i2;
        List<Object> list;
        ArrayList arrayList = U1;
        d42 d42Var = this.d;
        if (p07Var != null) {
            int i3 = p07Var.C;
            arrayList.add(p07Var);
            V1.put(Integer.valueOf(i3), p07Var);
            W1.add(Integer.valueOf(i3));
            d42Var.m1(0);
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
        org.telegram.ui.ActionBar.e eVar = d42Var.n1;
        org.telegram.ui.ActionBar.e eVar2 = d42Var.n1;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        if (eVar != null) {
            PhotoViewer.q0().T1(eVar.getParentActivity(), null, this.c);
            PhotoViewer.q0().U1(d42Var);
            PhotoViewer q0 = PhotoViewer.q0();
            int i4 = d42Var.Z2;
            boolean z3 = d42Var.a3;
            q0.h = i4;
            q0.n = z3;
            if (d42Var.J0 && d42Var.K0) {
                zw1Var = (zw1) eVar2;
                i = 11;
            } else {
                if (d42Var.c2 != 0) {
                    i = 1;
                } else if (eVar2 instanceof zw1) {
                    zw1Var = (zw1) eVar2;
                    i = 2;
                } else {
                    i = 5;
                }
                zw1Var = null;
            }
            boolean z4 = d42Var.L0;
            if (z4) {
                i = 13;
                zw1Var2 = null;
            } else {
                zw1Var2 = zw1Var;
            }
            int i5 = i;
            if (d42Var.c2 != 0 || z4) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(p07Var);
                i2 = 0;
                list = arrayList2;
            } else {
                List<Object> allPhotosArray = getAllPhotosArray();
                i2 = arrayList.size() - 1;
                list = allPhotosArray;
            }
            List<Object> list2 = list;
            dz5 dz5Var = d42Var.U0;
            if (dz5Var != null && p07Var != null) {
                dz5Var.e = p07Var.b;
            }
            PhotoViewer.q0().o1(list2, i2, i5, false, new b82(this, z), zw1Var2);
            PhotoViewer.q0().G1(d42Var.U0);
            if (d42Var.K0) {
                PhotoViewer.q0().U(null, null, false, d42Var.N0);
                PhotoViewer.q0().u1();
            }
        }
    }

    @Override // r32
    public final void J() {
        d42 d42Var = this.d;
        k0(d42Var != null && (d42Var.n1 instanceof zw1));
    }

    public final void J0() {
        try {
            if (this.h0 != null) {
                CameraController.getInstance().stopPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // r32
    public final void K() {
        zg5 zg5Var = this.d1;
        if (zg5Var != null) {
            zg5Var.c();
        }
        ShutterButton shutterButton = this.z0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.l1;
        l82 l82Var = this.h0;
        z1b z1bVar = z1b.a;
        z1b z1bVar2 = z1b.b;
        if (z) {
            if (l82Var != null && shutterButton.getState() == z1bVar2) {
                shutterButton.a(z1bVar);
            }
            this.l1 = false;
            return;
        }
        if (l82Var != null && shutterButton.getState() == z1bVar2) {
            K0();
            CameraController.getInstance().stopVideoRecording(this.h0.getCameraSession(), false);
            shutterButton.a(z1bVar);
        }
        if (this.q0) {
            q0(false);
        }
        A0(true);
    }

    public final void K0() {
        if (this.d.Z0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.k0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(i83.f).start();
        }
        ViewPropertyAnimator duration = this.G0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        i83 i83Var = i83.f;
        duration.setInterpolator(i83Var).start();
        this.F0.animate().alpha(1.0f).setDuration(150L).setInterpolator(i83Var).start();
        cm.U3(this.j0, false);
        cm.r(this.w0);
        this.w0 = null;
        cm.N3(cm.X(getContext()));
    }

    public final void L0() {
        try {
            k0(false);
            if (this.h0 != null) {
                CameraController.getInstance().startPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e9, code lost:
    
        if (r2.getPaddingRight() == r0) goto L42;
     */
    @Override // r32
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
        d42 d42Var = this.d;
        if (!C0) {
            this.a1 = Math.max(2, Math.min(6, ((d42Var.m() || d42Var.o()) ? 4 : 3) + ep7.e1().getInt("attachGridColumnsChange", 0)));
        }
        this.S1 = cm.M(48.0f) + d42Var.W.e;
        a82 a82Var = this.T;
        ((FrameLayout.LayoutParams) a82Var.getLayoutParams()).topMargin = -this.S1;
        int M = cm.M(2.0f);
        int i4 = this.a1;
        int s0 = s0(i4);
        z32 z32Var = this.b1;
        z32Var.b(i, M, i4, s0);
        this.Z0 = z32Var.c;
        if (i3 != this.a1) {
            cm.f3(new n72(this, b));
        }
        this.U.x1(this.a1);
        int N0 = d42Var.N0();
        int x0 = x0(this.a1, this.Z0, i2);
        if (this.b0 != x0 && !C0()) {
            this.b0 = x0;
            this.V.f();
        }
        int M2 = (((d42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) + N0) - cm.M(52.0f)) + this.S1;
        if (M2 < 0) {
            M2 = 0;
        }
        int i5 = z32Var.d;
        int i6 = z32Var.e;
        if (a82Var.getPaddingTop() == M2) {
            if (a82Var.getPaddingBottom() == cm.M(48.0f) + this.f) {
                if (a82Var.getPaddingLeft() == i5) {
                }
            }
        }
        a82Var.setPadding(i5, M2, i6, cm.M(48.0f) + this.f);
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

    @Override // r32
    public final void N() {
        d42 d42Var = this.d;
        if (!d42Var.isShowing() || d42Var.Q || PhotoViewer.q0().V0()) {
            return;
        }
        k0(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
    
        if (((zw1) r2).B() == false) goto L45;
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
    @Override // r32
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
        d42 d42Var = this.d;
        if (i > 1) {
            ug7 ug7Var = d42Var.O2;
            t7 t7Var = d42Var.t2;
            if (ug7Var == null) {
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
                        d42Var.t2.u(4);
                    }
                    c8 c8Var = this.x1;
                    if (i <= 1) {
                        d42Var.t2.S(5);
                        d42Var.t2.S(7);
                        c8Var.setText(on6.M0(2131745233, null));
                    } else {
                        d42Var.t2.u(5);
                        d42Var.t2.u(7);
                        if (i != 0) {
                            c8Var.setText(on6.M0(2131745234, null));
                        }
                    }
                    if (i > 0 && getStarsPrice() <= 0) {
                        if (d42Var != null) {
                            org.telegram.ui.ActionBar.e eVar2 = d42Var.n1;
                            if (eVar2 instanceof zw1) {
                            }
                        }
                        z3 = true;
                        if (i > 0 || d42Var == null) {
                            j = 0;
                        } else {
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var.s1;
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
                                                CharSequence charSequence = ((p07) selectedPhotos.get(selectedPhotosOrder.get(i6))).a;
                                                String charSequence2 = charSequence == null ? "" : charSequence.toString();
                                                if (d42Var.i0() != null && TextUtils.isEmpty(charSequence2) && i5 == 0) {
                                                    charSequence2 = d42Var.i0().getText().toString();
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
                                    if (z6 && (d42Var.n1 instanceof zw1)) {
                                        z4 = true;
                                        if (i > 0 && d42Var != null) {
                                            eVar = d42Var.n1;
                                            if ((eVar instanceof zw1) && dg2.V(((zw1) eVar).e) && (chatFull = ((zw1) eVar).v8) != null && chatFull.paid_media_allowed) {
                                                z5 = true;
                                                if (z3) {
                                                    String M0 = on6.M0(2131751113, null);
                                                    c8 c8Var2 = this.w1;
                                                    c8Var2.setText(M0);
                                                    c8Var2.setAnimatedIcon(R.raw.photo_spoiler);
                                                    d42Var.t2.u(3);
                                                } else if (d42Var != null) {
                                                    d42Var.t2.S(3);
                                                }
                                                if (d42Var != null) {
                                                    t7 t7Var2 = d42Var.t2;
                                                    if (getSelectedPhotosCount() == i) {
                                                        int selectedPhotosHighQualityCount = getSelectedPhotosHighQualityCount();
                                                        c8 c8Var3 = this.y1;
                                                        if (selectedPhotosHighQualityCount > 0) {
                                                            c8Var3.setText(on6.M0(2131745218, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_sd);
                                                        } else {
                                                            c8Var3.setText(on6.M0(2131745219, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_hd);
                                                        }
                                                        t7Var2.S(2);
                                                    } else {
                                                        t7Var2.u(2);
                                                    }
                                                }
                                                uh7 uh7Var = this.B1;
                                                if (z4) {
                                                    uh7Var.setVisibility(8);
                                                } else {
                                                    uh7Var.setVisibility(0);
                                                }
                                                if ((!z3 || z4) && (z2 || z)) {
                                                    d42Var.t2.S(6);
                                                } else {
                                                    d42Var.t2.u(6);
                                                }
                                                if (z5) {
                                                    d42Var.t2.u(9);
                                                    return;
                                                }
                                                c8 c8Var4 = this.z1;
                                                if (c8Var4 != null) {
                                                    long starsPrice = getStarsPrice();
                                                    if (starsPrice > j) {
                                                        c8Var4.setText(on6.M0(2131747334, null));
                                                        c8Var4.setSubtext(on6.G((int) starsPrice, "Stars", new Object[0]));
                                                    } else {
                                                        c8Var4.setText(on6.M0(2131747336, null));
                                                        c8Var4.setSubtext(null);
                                                    }
                                                }
                                                this.T.P(new l72(b));
                                                d42Var.t2.S(9);
                                                return;
                                            }
                                        }
                                        z5 = false;
                                        if (z3) {
                                        }
                                        if (d42Var != null) {
                                        }
                                        uh7 uh7Var2 = this.B1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        d42Var.t2.S(6);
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
                                    eVar = d42Var.n1;
                                    if (eVar instanceof zw1) {
                                        z5 = true;
                                        if (z3) {
                                        }
                                        if (d42Var != null) {
                                        }
                                        uh7 uh7Var22 = this.B1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        d42Var.t2.S(6);
                                        if (z5) {
                                        }
                                    }
                                }
                                z5 = false;
                                if (z3) {
                                }
                                if (d42Var != null) {
                                }
                                uh7 uh7Var222 = this.B1;
                                if (z4) {
                                }
                                if (z3) {
                                }
                                d42Var.t2.S(6);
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
                        if (d42Var != null) {
                        }
                        uh7 uh7Var2222 = this.B1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        d42Var.t2.S(6);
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
                    if (d42Var != null) {
                    }
                    uh7 uh7Var22222 = this.B1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    d42Var.t2.S(6);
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
                        if (d42Var != null) {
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
                        if (d42Var != null) {
                        }
                        uh7 uh7Var222222 = this.B1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        d42Var.t2.S(6);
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
                    if (d42Var != null) {
                    }
                    uh7 uh7Var2222222 = this.B1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    d42Var.t2.S(6);
                    if (z5) {
                    }
                }
            }
        }
        t7 t7Var3 = d42Var.t2;
        t7 t7Var4 = d42Var.t2;
        t7Var3.u(0);
        if (i == 0) {
            t7Var4.S(4);
            t7Var4.u(1);
        } else if (this.O0 && getStarsPrice() <= 0 && d42Var.O2 == null) {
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
            if (d42Var != null) {
            }
            uh7 uh7Var22222222 = this.B1;
            if (z4) {
            }
            if (z3) {
            }
            d42Var.t2.S(6);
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
        if (d42Var != null) {
        }
        uh7 uh7Var222222222 = this.B1;
        if (z4) {
        }
        if (z3) {
        }
        d42Var.t2.S(6);
        if (z5) {
        }
    }

    public final void O0(int i, final boolean z) {
        PhotoViewer q0 = PhotoViewer.q0();
        if (i == -1) {
            i = q0.R4;
        }
        AbstractList abstractList = q0.j7;
        if (abstractList == null || abstractList.isEmpty() || i >= abstractList.size() || !(abstractList.get(i) instanceof p07) || !((p07) abstractList.get(i)).M) {
            return;
        }
        final p07 p07Var = (p07) abstractList.get(i);
        this.T.P(new lx2() { // from class: u72
            @Override // lx2
            public final void accept(Object obj) {
                View view = (View) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof mn8) {
                    mn8 mn8Var = (mn8) view;
                    if (mn8Var.getPhotoEntry() == p07Var) {
                        mn8Var.g(z, Float.valueOf(250.0f));
                        mn8Var.j(ChatAttachAlertPhotoLayout.this.getStarsPrice(), ChatAttachAlertPhotoLayout.V1.size() > 1);
                    }
                }
            }
        });
    }

    @Override // r32
    public final boolean P(int i) {
        if (!this.q0) {
            return false;
        }
        if (i != 24 && i != 25 && i != 79 && i != 85) {
            return false;
        }
        ((y72) this.z0.getDelegate()).a();
        return true;
    }

    public final boolean P0() {
        if (this.N0) {
            return true;
        }
        d42 d42Var = this.d;
        if (d42Var.J0) {
            return false;
        }
        return (d42Var.n1 instanceof zw1) || d42Var.f2 || d42Var.c2 == 2;
    }

    public final void Q0(kd0 kd0Var, TLRPC.VideoSize videoSize, long j) {
        d42 d42Var = this.d;
        id0 id0Var = new id0(d42Var.Y0, d42Var.U0);
        dz5 dz5Var = d42Var.U0;
        id0Var.T = dz5Var == null || dz5Var.c != 2;
        d42Var.n1.presentFragment(id0Var);
        if (kd0Var != null) {
            id0Var.y0(kd0Var);
        }
        if (videoSize != null) {
            id0Var.A0(videoSize);
        }
        if (j != 0) {
            id0Var.x0(j);
        }
        id0Var.L = new g21((Object) this, (Object) id0Var, (byte) 25);
    }

    public final void R0() {
        d42 d42Var = this.d;
        if (!d42Var.j3 && this.K0 && CameraView.isCameraAllowed()) {
            if (this.h0 == null) {
                boolean z = !fk6.e(360928);
                Context context = getContext();
                Boolean bool = this.D0;
                l82 l82Var = new l82(this, context, bool != null ? bool.booleanValue() : d42Var.b3, z);
                this.h0 = l82Var;
                org.telegram.ui.ActionBar.e eVar = d42Var.n1;
                l82Var.setRecordFile(cm.t0((eVar instanceof zw1) && ((zw1) eVar).B()));
                this.h0.setFocusable(true);
                this.h0.setFpsLimit(30);
                this.h0.setOutlineProvider(new bn0(this, (byte) 4));
                this.h0.setClipToOutline(true);
                this.h0.setContentDescription(on6.M0(2131754847, null));
                jz jzVar = d42Var.b;
                l82 l82Var2 = this.h0;
                int indexOfChild = jzVar.indexOfChild(d42Var.d) + 1;
                int i = this.Z0;
                jzVar.addView(l82Var2, indexOfChild, new FrameLayout.LayoutParams(i, i));
                this.h0.setDelegate(new e82(this));
                this.h0.setAlpha(this.K0 ? 1.0f : 0.2f);
                this.h0.setEnabled(this.K0);
                if (this.f0) {
                    this.h0.setVisibility(8);
                }
                if (!this.q0) {
                    l0();
                }
                a82 a82Var = this.T;
                if (a82Var != null) {
                    a82Var.invalidate();
                }
                invalidate();
            }
            fpd fpdVar = this.A0;
            if (fpdVar != null) {
                fpdVar.b(false, 0.0f);
                this.Q0 = 0.0f;
            }
            if (this.q0) {
                return;
            }
            this.h0.setTranslationX(this.m0[0]);
        }
    }

    public final void S0(boolean z) {
        fpd fpdVar = this.A0;
        byte b = 1;
        if (fpdVar.getTag() != null && z) {
            Runnable runnable = this.C0;
            if (runnable != null) {
                cm.r(runnable);
            }
            n72 n72Var = new n72(this, b);
            this.C0 = n72Var;
            cm.g3(n72Var, 2000L);
            return;
        }
        if (fpdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.B0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            fpdVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.B0 = animatorSet2;
            animatorSet2.setDuration(180L);
            this.B0.playTogether(ObjectAnimator.ofFloat(fpdVar, (Property<fpd, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.B0.addListener(new z72(this, b));
            this.B0.start();
            if (z) {
                n72 n72Var2 = new n72(this, (byte) 2);
                this.C0 = n72Var2;
                cm.g3(n72Var2, 2000L);
            }
        }
    }

    @Override // r32
    public final void T(r32 r32Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.R1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.Q.setVisibility(0);
        boolean z = r32Var instanceof y82;
        TextView textView = this.R;
        if (z) {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(i83.j);
            this.R1 = interpolator;
            interpolator.start();
        } else {
            p0();
            textView.setAlpha(1.0f);
        }
        d42 d42Var = this.d;
        d42Var.j2.setTitle("");
        d42Var.D(true);
        if (!z) {
            this.U.g1(0, 0);
        }
        l0();
        L0();
    }

    public final void T0() {
        lm9 lm9Var;
        a82 a82Var = this.T;
        if (a82Var.getScrollState() != 0 || a82Var.isLayoutRequested()) {
            return;
        }
        d42 d42Var = this.d;
        int p0 = d42Var.p0();
        int i = d42Var.s;
        if (((d42Var.i3.b[0] - i) - p0) + i >= d42Var.N0() || (lm9Var = (lm9) a82Var.N(0)) == null) {
            return;
        }
        View view = lm9Var.a;
        if (view.getTop() > getTopScrollOffset()) {
            a82Var.C0(0, view.getTop() - getTopScrollOffset(), null);
        }
    }

    @Override // r32
    public final void U() {
        this.f0 = false;
        l82 l82Var = this.h0;
        if (l82Var != null) {
            l82Var.setVisibility(0);
        }
        if (this.J0) {
            this.J0 = false;
            k0(true);
        }
    }

    public final void U0() {
        List list;
        f82 f82Var = this.Q;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = f82Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.K0) {
            if (this.r1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean P0 = P0();
                p25 p25Var = this.r1;
                list = P0 ? p25Var.h : p25Var.i;
            }
            ArrayList arrayList = new ArrayList(list);
            this.q1 = arrayList;
            Collections.sort(arrayList, new i11(list, (byte) 2));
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
                n15 n15Var = (n15) this.q1.get(i);
                wc wcVar = new wc(getContext(), Y1.A(n15Var.d), n15Var.c, n15Var.e.length, this.c);
                f82Var.getPopupLayout().addView(wcVar);
                wcVar.setOnClickListener(new v0(this, i + 10, (byte) 4));
            }
        }
        this.d.D(true);
    }

    @Override // r32
    public final void V() {
        this.T.E0(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(View view, float f) {
        if (view instanceof wg5) {
            if (!C0()) {
                ((wg5) view).a(1.0f, f);
            } else if (view.getWidth() > 0) {
                ((wg5) view).a(this.d1.c.B / view.getWidth(), f);
            }
        }
    }

    public final void W0() {
        float r0 = r0();
        a82 a82Var = this.T;
        int childCount = a82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            V0(a82Var.getChildAt(i), r0);
        }
    }

    public final void X0() {
        a82 a82Var = this.T;
        if (a82Var != null) {
            for (int i = 0; i < a82Var.getChildCount(); i++) {
                View childAt = a82Var.getChildAt(i);
                if (childAt instanceof mn8) {
                    ((mn8) childAt).a.invalidate();
                }
            }
        }
    }

    public final void Y0() {
        ArrayList arrayList;
        if (this.d.n1 instanceof zw1) {
            a82 a82Var = this.T;
            int childCount = a82Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = W1;
                if (i >= childCount) {
                    break;
                }
                View childAt = a82Var.getChildAt(i);
                if (childAt instanceof mn8) {
                    mn8 mn8Var = (mn8) childAt;
                    p07 w0 = w0(((Integer) mn8Var.getTag()).intValue());
                    if (w0 != null) {
                        mn8Var.setNum(arrayList.indexOf(Integer.valueOf(w0.C)));
                    }
                }
                i++;
            }
            a82 a82Var2 = this.N;
            int childCount2 = a82Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = a82Var2.getChildAt(i2);
                if (childAt2 instanceof mn8) {
                    mn8 mn8Var2 = (mn8) childAt2;
                    p07 w02 = w0(((Integer) mn8Var2.getTag()).intValue());
                    if (w02 != null) {
                        mn8Var2.setNum(arrayList.indexOf(Integer.valueOf(w02.C)));
                    }
                }
            }
        }
    }

    public final void Z0() {
        ArrayList arrayList;
        q82 q82Var;
        HashMap hashMap;
        d42 d42Var = this.d;
        org.telegram.ui.ActionBar.e eVar = d42Var.n1;
        org.telegram.ui.ActionBar.e eVar2 = d42Var.n1;
        if (eVar instanceof zw1) {
            a82 a82Var = this.T;
            int childCount = a82Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = W1;
                q82Var = this.V;
                hashMap = V1;
                if (i >= childCount) {
                    break;
                }
                View childAt = a82Var.getChildAt(i);
                if (childAt instanceof mn8) {
                    mn8 mn8Var = (mn8) childAt;
                    int U = RecyclerView.U(childAt);
                    if (q82Var.f && U > this.a1) {
                        U--;
                    }
                    if (q82Var.d && this.o1 == this.p1) {
                        U--;
                    }
                    p07 w0 = w0(U);
                    mn8Var.setHasSpoiler(w0 != null && w0.M);
                    mn8Var.setHighQuality(w0 != null && w0.c());
                    if ((eVar2 instanceof zw1) && d42Var.a3) {
                        mn8Var.e(w0 != null ? arrayList.indexOf(Integer.valueOf(w0.C)) : -1, w0 != null && hashMap.containsKey(Integer.valueOf(w0.C)), true);
                    } else {
                        mn8Var.e(-1, w0 != null && hashMap.containsKey(Integer.valueOf(w0.C)), true);
                    }
                }
                i++;
            }
            a82 a82Var2 = this.N;
            int childCount2 = a82Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = a82Var2.getChildAt(i2);
                if (childAt2 instanceof mn8) {
                    mn8 mn8Var2 = (mn8) childAt2;
                    int U2 = RecyclerView.U(childAt2);
                    if (q82Var.f && U2 > this.a1) {
                        U2--;
                    }
                    if (q82Var.d && this.o1 == this.p1) {
                        U2--;
                    }
                    p07 w02 = w0(U2);
                    mn8Var2.setHasSpoiler(w02 != null && w02.M);
                    mn8Var2.setHighQuality(w02 != null && w02.c());
                    if ((eVar2 instanceof zw1) && d42Var.a3) {
                        mn8Var2.e(w02 != null ? arrayList.indexOf(Integer.valueOf(w02.C)) : -1, w02 != null && hashMap.containsKey(Integer.valueOf(w02.C)), true);
                    } else {
                        mn8Var2.e(-1, w02 != null && hashMap.containsKey(Integer.valueOf(w02.C)), true);
                    }
                }
            }
        }
    }

    public final void a1(boolean z) {
        TextView textView = this.E0;
        if (textView != null) {
            d42 d42Var = this.d;
            byte b = d42Var.c2;
            bz0 bz0Var = d42Var.y2;
            if (b != 0 || d42Var.f2 || d42Var.L0) {
                return;
            }
            HashMap hashMap = V1;
            Iterator it = hashMap.entrySet().iterator();
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                if (((p07) ((Map.Entry) it.next()).getValue()).b) {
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
                textView.setText(on6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    bz0Var.setText(on6.G(max, "PhotosSelected", new Object[0]));
                }
            } else if (z3) {
                textView.setText(on6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    bz0Var.setText(on6.G(max, "MediaSelected", new Object[0]));
                }
            } else {
                textView.setText(on6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    bz0Var.setText(on6.G(max, "VideosSelected", new Object[0]));
                }
            }
            d42Var.Q0 = max > 1;
            d42Var.D(true);
            this.e0 = max;
        }
    }

    @Override // r32
    public final void b0(jr jrVar) {
        jrVar.d(this.s0 || this.q0 || !this.V.e || this.j1 || this.k1);
        l82 l82Var = this.h0;
        jrVar.d((l82Var == null || !l82Var.isInited() || this.f0) ? false : true);
        jrVar.d(this.h0 != null);
    }

    public final int b1(View view) {
        co9 W;
        q82 q82Var;
        int Q;
        if (!(view.getLayoutParams() instanceof on9) || (W = this.T.W(view)) == null) {
            return TLObject.FLAG_31;
        }
        int i = W.f;
        if (i == 0) {
            int b = W.b();
            return (b == -1 || (Q = (q82Var = this.V).Q(b)) < 0 || Q >= q82Var.s - q82Var.r) ? TLObject.FLAG_31 : Q;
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

    @Override // r32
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
                if (obj3 instanceof p07) {
                    p07 clone = ((p07) obj3).clone();
                    CharSequence[] charSequenceArr = {editable};
                    clone.n = l47.d0(ztc.w0).Y(charSequenceArr, false, true);
                    clone.a = charSequenceArr[0];
                    obj = clone;
                } else {
                    boolean z = obj3 instanceof t07;
                    obj = obj3;
                    if (z) {
                        t07 clone2 = ((t07) obj3).clone();
                        CharSequence[] charSequenceArr2 = {editable};
                        clone2.n = l47.d0(ztc.w0).Y(charSequenceArr2, false, true);
                        clone2.I = charSequenceArr2[0];
                        obj = clone2;
                    }
                }
                hashMap.put(obj2, obj);
            }
            i++;
        }
    }

    @Override // r32
    public final boolean d() {
        return !this.q0;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.q4) {
            k0(false);
        }
    }

    @Override // r32
    public final boolean e() {
        Iterator it = V1.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof p07) {
                if (((p07) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof t07) && ((t07) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(p07 p07Var, int i) {
        Integer valueOf = Integer.valueOf(p07Var.C);
        HashMap hashMap = V1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = W1;
        if (containsKey) {
            p07Var.N = 0L;
            p07Var.M = false;
            p07Var.O = null;
            p07Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            a1(false);
            Y0();
            if (i >= 0) {
                p07Var.e();
                this.F1.X(i);
            }
            return indexOf;
        }
        p07Var.N = getStarsPrice();
        p07Var.M = getStarsPrice() > 0;
        p07Var.R = false;
        if (y0()) {
            p07Var.O = Boolean.valueOf(!i0());
        }
        p07Var.z = Boolean.valueOf(p07Var.c());
        boolean m0 = m0(true);
        hashMap.put(valueOf, p07Var);
        arrayList.add(valueOf);
        if (m0) {
            Z0();
            return -1;
        }
        a1(true);
        return -1;
    }

    @Override // r32
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, rectF, this.T, true);
        h(canvas, rectF, this.W, false);
    }

    public final void f0(float f) {
        ObjectAnimator objectAnimator = this.J1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        a82 a82Var = this.T;
        im9 fastScroll = a82Var.getFastScroll();
        if (f > 0.0f) {
            fastScroll.setIsVisible(this.V.E(a82Var));
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<im9, Float>) View.ALPHA, fastScroll.getAlpha(), f);
        this.J1 = ofFloat;
        ofFloat.setDuration(100L);
        this.J1.start();
    }

    public final void g0() {
        int i;
        l82 l82Var = this.h0;
        if (l82Var != null) {
            if (!this.q0) {
                l82Var.setTranslationX(this.m0[0]);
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
            cm.f3(new e02(this, layoutParams, (byte) 20));
        }
    }

    public List<Object> getAllPhotosArray() {
        n15 n15Var = this.o1;
        ArrayList arrayList = U1;
        return n15Var != null ? new f25(arrayList, this.o1.e, Y1) : !arrayList.isEmpty() ? arrayList : new ArrayList(0);
    }

    @Override // r32
    public int getButtonsHideOffset() {
        return this.d.N0() + super.getButtonsHideOffset();
    }

    public float getCameraOpenProgress() {
        return this.t0;
    }

    @Override // r32
    public int getCurrentItemTop() {
        if (C0()) {
            return this.Q1;
        }
        a82 a82Var = this.T;
        int childCount = a82Var.getChildCount();
        v84 v84Var = this.W;
        if (childCount <= 0) {
            int paddingTop = a82Var.getPaddingTop();
            this.Q1 = paddingTop;
            a82Var.setTopGlowOffset(paddingTop);
            v84Var.setTranslationY(0.0f);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = a82Var.getChildAt(0);
        lm9 lm9Var = (lm9) a82Var.J(childAt);
        int top = childAt.getTop() - this.S1;
        int M = cm.M(7.0f);
        if (top < cm.M(7.0f) || lm9Var == null || lm9Var.b() != 0) {
            top = M;
        }
        v84Var.setTranslationY(a82Var.getTranslationY() + ((((getMeasuredHeight() - top) - cm.M(50.0f)) - v84Var.getMeasuredHeight()) / 2.0f) + top);
        a82Var.setTopGlowOffset(top);
        this.Q1 = top;
        return top;
    }

    @Override // r32
    public int getFirstOffset() {
        return cm.M(56.0f) + getListTopPadding();
    }

    @Override // r32
    public y32 getHeaderSpec() {
        y32 headerSpec = super.getHeaderSpec();
        n72 n72Var = null;
        TextView textView = this.R;
        headerSpec.a = textView != null ? textView.getText() : null;
        ArrayList arrayList = this.q1;
        if (arrayList != null && !arrayList.isEmpty()) {
            n72Var = this.I1;
        }
        headerSpec.b = n72Var;
        this.d.b0(headerSpec, false);
        return headerSpec;
    }

    @Override // r32
    public int getListTopPadding() {
        return this.T.getPaddingTop();
    }

    @Override // r32
    public int getSelectedItemsCount() {
        return W1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return V1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof p07) {
                p07 p07Var = (p07) obj;
                if (!p07Var.b && p07Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof p07) {
                p07 p07Var = (p07) obj;
                if (p07Var.c() && !p07Var.b && p07Var.s == null) {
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
            return ((p07) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [int[], java.io.Serializable] */
    public final void h0() {
        q15 q15Var;
        int i;
        int i2;
        n15 n15Var;
        n15 n15Var2;
        if (this.s1 == null) {
            return;
        }
        if (PhotoViewer.q0().V0() && !MediaController.Q1) {
            cm.g3(this.t1, 500L);
            return;
        }
        p25 p25Var = this.s1;
        ro roVar = null;
        this.s1 = null;
        n15 n15Var3 = this.o1;
        boolean z = n15Var3 == this.p1;
        q82 q82Var = this.V;
        Object[] P = q82Var.P();
        z42 z42Var = this.U;
        int K0 = z42Var.K0();
        View m = K0 != -1 ? z42Var.m(K0) : null;
        a82 a82Var = this.T;
        if (m != null) {
            i = nn9.y(m) - a82Var.getPaddingTop();
            if (K0 < P.length) {
                Object obj = P[K0];
                if ((obj instanceof q15) && (n15Var2 = this.o1) != null) {
                    q15[] q15VarArr = n15Var2.e;
                    if (q15VarArr.length > 0 && obj != q15VarArr[0]) {
                        q15Var = (q15) obj;
                    }
                }
            }
            q15Var = null;
        } else {
            q15Var = null;
            i = 0;
            K0 = -1;
        }
        this.r1 = p25Var;
        Y1.D(p25Var, new dz1((byte) 11));
        n15 n15Var4 = p25Var == null ? null : P0() ? p25Var.e : p25Var.f;
        this.p1 = n15Var4;
        n15 n15Var5 = this.o1;
        d42 d42Var = this.d;
        if (n15Var5 == null || z || (d42Var != null && d42Var.K0)) {
            this.o1 = n15Var4;
        } else {
            n15 d = p25Var.d(n15Var5);
            this.o1 = d != null ? d : this.p1;
            if (d == null) {
                this.R.setText(on6.M0(2131752197, null));
            }
        }
        this.v1 = false;
        this.W.c();
        boolean z2 = n15Var3 != null && (n15Var = this.o1) != null && n15Var3.a == n15Var.a && n15Var3.b == n15Var.b;
        boolean z3 = a82Var.K && d42Var.isShowing() && d42Var.K1 == this;
        if (z2 && z3) {
            q15[] q15VarArr2 = n15Var3.e;
            q15[] q15VarArr3 = this.o1.e;
            o15 o15Var = new o15();
            o15Var.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= q15VarArr2.length && i4 >= q15VarArr3.length) {
                    break;
                }
                if (i3 < q15VarArr2.length && i4 < q15VarArr3.length) {
                    q15 q15Var2 = q15VarArr2[i3];
                    q15 q15Var3 = q15VarArr3[i4];
                    if (q15Var2 != q15Var3) {
                        int a = q15.a(q15Var2, q15Var3);
                        if (a == 0) {
                            if (!q15Var2.c(q15Var3)) {
                                o15Var.a(2, i4, 1);
                            }
                        } else if (a < 0) {
                            o15Var.a(0, i4, 1);
                            i3++;
                        } else {
                            o15Var.a(1, i4, 1);
                            i4++;
                        }
                    }
                    i3++;
                    i4++;
                } else if (i3 < q15VarArr2.length) {
                    o15Var.a(0, i4, q15VarArr2.length - i3);
                    i3 = q15VarArr2.length;
                } else {
                    o15Var.a(1, i4, q15VarArr3.length - i4);
                    i4 = q15VarArr3.length;
                }
            }
            roVar = new ro(o15Var.a, o15Var.b, o15Var.c, (int[]) o15Var.e);
        }
        Object[] P2 = q82Var.P();
        if (roVar == null || roVar.d + roVar.e > 300) {
            i2 = 0;
            q82Var.f();
        } else {
            i2 = 0;
            h18.a(new c82(P, P2), false).c(q82Var);
            q82Var.m(0, q82Var.b());
        }
        if (K0 != -1 && z2 && z3 && !C0()) {
            if (q15Var != null) {
                while (true) {
                    if (i2 >= P2.length) {
                        break;
                    }
                    Object obj2 = P2[i2];
                    if ((obj2 instanceof q15) && ((q15) obj2).d(q15Var)) {
                        K0 = i2;
                        break;
                    }
                    i2++;
                }
            }
            if (K0 < P2.length) {
                z42Var.g1(K0, i);
            }
        }
        this.P.f();
        U0();
    }

    @Override // r32
    public final void i() {
        boolean z = this.C1;
        int i = z ? j6c.Qg : j6c.d5;
        int i2 = j6c.W6;
        f6c f6cVar = this.c;
        this.W.setTextColor(j6c.u0(i2, f6cVar));
        int i3 = j6c.u5;
        a82 a82Var = this.T;
        m7c.H(a82Var, i3, f6cVar);
        a82Var.N(0);
        m7c.X(this.R, i, f6cVar);
        int u0 = j6c.u0(z ? j6c.Qg : j6c.y8, f6cVar);
        f82 f82Var = this.Q;
        f82Var.O(u0, false);
        f82Var.O(j6c.u0(z ? j6c.Qg : j6c.y8, f6cVar), true);
        f82Var.I(j6c.u0(z ? j6c.Sg : j6c.A8, f6cVar));
        j6c.A1(j6c.u0(i, f6cVar), this.S);
        int i4 = this.d.i4;
        int childCount = a82Var.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = a82Var.getChildAt(i5);
            if (childAt instanceof mn8) {
                ((mn8) childAt).setUnderColor(i4);
            }
        }
    }

    @Override // r32
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.W);
    }

    public final void k0(boolean z) {
        q82 q82Var;
        d42 d42Var = this.d;
        boolean z2 = d42Var.Z0;
        org.telegram.ui.ActionBar.e eVar = d42Var.n1;
        if (z2 || !this.M) {
            return;
        }
        boolean z3 = this.i1;
        boolean z4 = this.j1;
        org.telegram.ui.ActionBar.e Q = eVar == null ? LaunchActivity.Q() : eVar;
        if (Q == null || Q.getParentActivity() == null) {
            return;
        }
        boolean z5 = false;
        if (hwa.u0) {
            boolean z6 = Q.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0;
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
                if (z || hwa.L0) {
                    CameraController.getInstance().initCamera(null);
                }
                z5 = CameraController.getInstance().isCameraInitied();
                this.i1 = z5;
            }
        } else {
            this.i1 = false;
        }
        if ((z3 != z5 || z4 != this.j1) && (q82Var = this.V) != null) {
            q82Var.f();
        }
        if (d42Var.Z0 || !d42Var.isShowing() || !this.i1 || d42Var.f.b == 0 || this.q0) {
            return;
        }
        R0();
    }

    public final void l0() {
        co9 N;
        float[] fArr;
        if (PhotoViewer.C0() && PhotoViewer.q0().r5 != null && PhotoViewer.q0().r5.c0) {
            return;
        }
        l82 l82Var = this.h0;
        if (l82Var != null) {
            l82Var.invalidateOutline();
        }
        int i = this.a1 - 1;
        a82 a82Var = this.T;
        co9 N2 = a82Var.N(i);
        if (N2 != null) {
            N2.a.invalidateOutline();
        }
        if ((!this.V.d || !this.i1 || this.o1 != this.p1) && (N = a82Var.N(0)) != null) {
            N.a.invalidateOutline();
        }
        l82 l82Var2 = this.h0;
        if (l82Var2 != null) {
            l82Var2.invalidate();
        }
        d42 d42Var = this.d;
        j82 j82Var = this.j0;
        if (j82Var != null) {
            ((ViewGroup.MarginLayoutParams) j82Var.getLayoutParams()).topMargin = cm.M(2.0f) + d42Var.W.c;
        }
        if (this.i1) {
            int childCount = a82Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.m0;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = a82Var.getChildAt(i2);
                if (!(childAt instanceof gn8)) {
                    i2++;
                } else if (childAt.isAttachedToWindow()) {
                    float y = getY() + a82Var.getY() + childAt.getY();
                    float y2 = d42Var.d.getY() + y;
                    float x = (d42Var.d.getX() + (getX() + (a82Var.getX() + childAt.getX()))) - d42Var.W.b;
                    d42Var.S();
                    nz nzVar = d42Var.i3;
                    float f = nzVar.F > 0.0f ? nzVar.E : nzVar.u;
                    qd1 qd1Var = d42Var.J4;
                    if (qd1Var != null && qd1Var.g()) {
                        f = Math.max(f, d42Var.J4.e() + d42Var.J4.getY());
                    }
                    float f2 = y < f ? f - y : 0.0f;
                    if (f2 != this.o0) {
                        this.o0 = f2;
                        l82 l82Var3 = this.h0;
                        if (l82Var3 != null) {
                            l82Var3.invalidateOutline();
                            this.h0.invalidate();
                        }
                    }
                    float f3 = nzVar.H > 0.0f ? nzVar.G : nzVar.e;
                    qd1 qd1Var2 = d42Var.J4;
                    if (qd1Var2 != null) {
                        f3 -= qd1Var2.d() - cm.M(6.0f);
                    }
                    float measuredHeight = childAt.getMeasuredHeight() + this.b1.b;
                    if (y + measuredHeight > f3) {
                        this.p0 = Math.min(-cm.M(5.0f), y - f3) + measuredHeight;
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
                l82 l82Var4 = this.h0;
                if (l82Var4 != null) {
                    l82Var4.invalidateOutline();
                    this.h0.invalidate();
                }
            }
            fArr[0] = cm.M(-400.0f);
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
                if (!(obj instanceof p07)) {
                    break;
                }
                e0((p07) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean n0(p07 p07Var) {
        boolean z = this.L0;
        f6c f6cVar = this.c;
        d42 d42Var = this.d;
        if (z || !p07Var.b) {
            if (this.M0 || p07Var.b) {
                return false;
            }
            if (!d42Var.J()) {
                cyb.v(null, 2131749244, new d51(d42Var.B2, f6cVar), null);
                return true;
            }
        } else if (!d42Var.J()) {
            cyb.v(null, 2131749240, new d51(d42Var.B2, f6cVar), null);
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
            q82 q82Var = this.V;
            if (q82Var != null) {
                q82Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        l0();
    }

    public final void p0() {
        String M0 = on6.M0(2131751113, null);
        c8 c8Var = this.w1;
        c8Var.setText(M0);
        c8Var.setAnimatedIcon(R.raw.photo_spoiler);
        this.d.t2.S(1);
        HashMap hashMap = V1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((p07) ((Map.Entry) it.next()).getValue()).e();
            }
            hashMap.clear();
            W1.clear();
        }
        ArrayList arrayList = U1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                p07 p07Var = (p07) arrayList.get(i);
                new File(p07Var.I).delete();
                if (p07Var.h != null) {
                    new File(p07Var.h).delete();
                }
                if (p07Var.c != null) {
                    new File(p07Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.V.f();
        this.P.f();
    }

    public final void q0(boolean z) {
        l82 l82Var;
        if (this.H0 || this.h0 == null) {
            return;
        }
        int i = this.Z0;
        int[] iArr = this.u0;
        iArr[1] = i;
        iArr[2] = (i << 1) + this.b1.b;
        Runnable runnable = this.C0;
        if (runnable != null) {
            cm.r(runnable);
            this.C0 = null;
        }
        cm.l3(this.d, ((double) cm.B(j6c.u0(j6c.U6, this.c))) > 0.721d);
        TextView textView = this.E0;
        a82 a82Var = this.N;
        ld ldVar = this.y0;
        a82 a82Var2 = this.T;
        ImageView[] imageViewArr = this.k0;
        fpd fpdVar = this.A0;
        if (z) {
            this.L1 = this.h0.getTranslationY();
            this.s0 = true;
            if (a82Var2 != null) {
                a82Var2.invalidate();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(ldVar, (Property<ld, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(fpdVar, (Property<fpd, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(a82Var, (Property<a82, Float>) property, 0.0f));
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
            animatorSet.setInterpolator(i83.f);
            animatorSet.addListener(new z72(this, (byte) 3));
            animatorSet.start();
        } else {
            this.K1 = false;
            setAlertKeepScreenOn(false);
            setCameraOpenProgress(0.0f);
            iArr[0] = 0;
            setCameraOpenProgress(0.0f);
            ldVar.setAlpha(0.0f);
            ldVar.setVisibility(8);
            fpdVar.setAlpha(0.0f);
            fpdVar.setTag(null);
            fpdVar.setVisibility(8);
            a82Var.setAlpha(0.0f);
            textView.setAlpha(0.0f);
            a82Var.setVisibility(8);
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
            l82 l82Var2 = this.h0;
            if (l82Var2 != null) {
                l82Var2.setFpsLimit(30);
                this.h0.setSystemUiVisibility(1024);
            }
            if (a82Var2 != null) {
                a82Var2.invalidate();
            }
        }
        l82 l82Var3 = this.h0;
        if (l82Var3 != null) {
            l82Var3.setImportantForAccessibility(0);
        }
        a82Var2.setImportantForAccessibility(0);
        if (fk6.e(360928) || (l82Var = this.h0) == null) {
            return;
        }
        l82Var.showTexture(false, z);
    }

    @Override // r32
    public final int r() {
        return 1;
    }

    public final float r0() {
        if (!C0()) {
            return this.a1 >= 5 ? 0.85f : 1.0f;
        }
        bh5 bh5Var = this.d1.c;
        return cm.U1(bh5Var.v >= 5 ? 0.85f : 1.0f, bh5Var.w >= 5 ? 0.85f : 1.0f, bh5Var.G);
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
        int M = cm.M(2.0f);
        int M2 = cm.M(2.0f);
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
        d42 d42Var = this.d;
        d42Var.getClass();
        jz jzVar = d42Var.b;
        float width = jzVar.getWidth();
        float height = jzVar.getHeight();
        float[] fArr = this.m0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.L1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h0.getLayoutParams();
        float textureHeight = this.h0.getTextureHeight(f2, f3) / this.h0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.K1;
        l82 l82Var = this.h0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            l82Var.getTextureView().setScaleX(f10);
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
            l82Var.getTextureView().setScaleX(1.0f);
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
                p07 p07Var = (p07) ((Map.Entry) it.next()).getValue();
                p07Var.N = j;
                p07Var.M = j > 0;
                p07Var.R = false;
            }
        }
        O(getSelectedItemsCount());
        if (m0(false)) {
            Z0();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        d42 d42Var = this.d;
        if (d42Var.H == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            a82 a82Var = this.T;
            int childCount = a82Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = a82Var.getChildAt(i);
                if (childAt instanceof mn8) {
                    ((mn8) childAt).setMarkPulse(1.0f + f2);
                }
            }
        }
        super.setTranslationY(f);
        d42Var.d.invalidate();
        invalidate();
    }

    @Override // r32
    public final void t() {
        l0();
        invalidate();
    }

    public final float t0(View view) {
        d42 d42Var = this.d;
        nz nzVar = d42Var.i3;
        return cm.U1(d42Var.d.getY() + (nzVar.H > 0.0f ? nzVar.G : nzVar.e), d42Var.b.getHeight(), this.t0) - view.getY();
    }

    @Override // r32
    public final void u() {
        l0();
        l82 l82Var = this.h0;
        if (l82Var != null) {
            l82Var.invalidateOutline();
            this.h0.invalidate();
        }
        invalidate();
    }

    public final float u0(View view) {
        d42 d42Var = this.d;
        nz nzVar = d42Var.i3;
        return cm.U1(d42Var.d.getY() + (nzVar.F > 0.0f ? nzVar.E : nzVar.u), 0.0f, this.t0) - view.getY();
    }

    @Override // r32
    public final boolean v(MotionEvent motionEvent) {
        l82 l82Var;
        if (!this.s0) {
            if (this.q0 && motionEvent != null) {
                boolean z = this.V0;
                fpd fpdVar = this.A0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.T0;
                    fpdVar.getHitRect(rect);
                    if (fpdVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    a82 a82Var = this.N;
                    TextView textView = this.E0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.k0;
                    ld ldVar = this.y0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.R0 && motionEvent.getPointerCount() == 2 && !this.X0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (this.S0) {
                                if (this.h0 != null) {
                                    float M = (hypot - this.P0) / cm.M(100.0f);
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
                                    fpdVar.b(false, f);
                                    this.d.d.invalidate();
                                    this.h0.setZoom(this.Q0);
                                    S0(true);
                                    return true;
                                }
                            } else if (Math.abs(hypot - this.P0) >= cm.c1(false, 0.4f)) {
                                this.P0 = hypot;
                                this.S0 = true;
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f3 = y - this.U0;
                            if (this.W0) {
                                if (Math.abs(f3) > cm.c1(false, 0.4f)) {
                                    this.W0 = false;
                                    this.X0 = true;
                                    return true;
                                }
                            } else if (this.X0 && (l82Var = this.h0) != null) {
                                l82Var.setTranslationY(l82Var.getTranslationY() + f3);
                                this.U0 = y;
                                fpdVar.setTag(null);
                                Runnable runnable = this.C0;
                                if (runnable != null) {
                                    cm.r(runnable);
                                    this.C0 = null;
                                }
                                if (ldVar.getTag() == null) {
                                    ldVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(ldVar, (Property<ld, Float>) property, 0.0f), ObjectAnimator.ofFloat(fpdVar, (Property<fpd, Float>) property, 0.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(a82Var, (Property<a82, Float>) property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(i83.f);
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
                            l82 l82Var2 = this.h0;
                            if (l82Var2 != null) {
                                if (Math.abs(l82Var2.getTranslationY()) > this.h0.getMeasuredHeight() / 6.0f) {
                                    q0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<l82, Float>) View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(ldVar, (Property<ld, Float>) property, 1.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(a82Var, (Property<a82, Float>) property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.x0);
                                animatorSet2.start();
                                ldVar.setTag(null);
                                return true;
                            }
                        } else {
                            l82 l82Var3 = this.h0;
                            if (l82Var3 != null && !this.S0) {
                                l82Var3.getLocationOnScreen(this.n0);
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

    public final mn8 v0(int i) {
        a82 a82Var = this.T;
        int childCount = a82Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = a82Var.getChildAt(i2);
            if (childAt.getTop() < a82Var.getMeasuredHeight() - this.d.h0() && (childAt instanceof mn8)) {
                mn8 mn8Var = (mn8) childAt;
                if (mn8Var.getImageView().getTag() != null && ((Integer) mn8Var.getImageView().getTag()).intValue() == i) {
                    return mn8Var;
                }
            }
        }
        return null;
    }

    @Override // r32
    public final void w() {
        v18.e().n(this, v18.q4);
        t25.a().c(this.u1);
        cm.r(this.t1);
        this.s1 = null;
    }

    public final p07 w0(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = U1;
        int size = arrayList.size();
        if (i < size) {
            return (p07) arrayList.get(i);
        }
        int i2 = i - size;
        n15 n15Var = this.o1;
        if (n15Var == null) {
            return null;
        }
        q15[] q15VarArr = n15Var.e;
        if (i2 < q15VarArr.length) {
            return Y1.A(q15VarArr[i2]);
        }
        return null;
    }

    @Override // r32
    public final boolean x() {
        if (this.s0) {
            return true;
        }
        if (this.q0) {
            q0(true);
            return true;
        }
        zg5 zg5Var = this.d1;
        if (zg5Var != null) {
            zg5Var.c();
        }
        A0(true);
        return false;
    }

    public final int x0(int i, int i2, int i3) {
        int s0;
        if (this.k1) {
            s0 = cm.M(400.0f);
        } else {
            q82 q82Var = this.V;
            int b = q82Var.b() - 1;
            if (this.K0 && !this.k1 && q82Var.e && !this.j1) {
                int i4 = q82Var.s;
                b = i4 + (i4 <= i ? 0 : 1);
            }
            s0 = (s0(i) + i2) * ((int) Math.ceil(b / i));
        }
        boolean z = this.r;
        d42 d42Var = this.d;
        return Math.max(0, (((i3 - (z ? 0 : d42Var.W.c)) - this.f) - (cm.M(6.0f) + d42Var.N0())) - s0);
    }

    @Override // r32
    public final void y(int i) {
        A0((i == 0 || i == 2) ? false : true);
    }
}
