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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class ChatAttachAlertPhotoLayout extends m42 implements r28 {
    public static boolean T1;
    public static final ArrayList U1 = new ArrayList();
    public static final HashMap V1 = new HashMap();
    public static final ArrayList W1 = new ArrayList();
    public static int X1 = -1;
    public static final sp4 Y1 = new sp4((byte) 4);
    public final lqd A0;
    public final c8 A1;
    public AnimatorSet B0;
    public final ri7 B1;
    public Runnable C0;
    public final boolean C1;
    public Boolean D0;
    public final rp D1;
    public final TextView E0;
    public boolean E1;
    public final TextView F0;
    public final y82 F1;
    public final ImageView G0;
    public final wi G1;
    public boolean H0;
    public l17 H1;
    public boolean I0;
    public final i82 I1;
    public boolean J0;
    public ObjectAnimator J1;
    public boolean K0;
    public boolean K1;
    public boolean L0;
    public float L1;
    public final boolean M;
    public boolean M0;
    public float M1;
    public final v82 N;
    public boolean N0;
    public float N1;
    public final au O;
    public boolean O0;
    public float O1;
    public final l92 P;
    public float P0;
    public float P1;
    public final a92 Q;
    public float Q0;
    public int Q1;
    public final TextView R;
    public boolean R0;
    public ViewPropertyAnimator R1;
    public final Drawable S;
    public boolean S0;
    public int S1;
    public final v82 T;
    public final Rect T0;
    public final u52 U;
    public float U0;
    public final l92 V;
    public boolean V0;
    public final aa4 W;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public int Z0;
    public final zo9 a0;
    public int a1;
    public int b0;
    public final u42 b1;
    public boolean c0;
    public int c1;
    public byte d0;
    public final ci5 d1;
    public int e0;
    public final gi5 e1;
    public boolean f0;
    public final u42 f1;
    public AnimatorSet g0;
    public int g1;
    public g92 h0;
    public int h1;
    public final h92 i0;
    public boolean i1;
    public final e92 j0;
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
    public p25 o1;
    public float p0;
    public p25 p1;
    public boolean q0;
    public ArrayList q1;
    public boolean r0;
    public r35 r1;
    public boolean s0;
    public r35 s1;
    public float t0;
    public final i82 t1;
    public final int[] u0;
    public final i92 u1;
    public int v0;
    public boolean v1;
    public s82 w0;
    public final c8 w1;
    public final DecelerateInterpolator x0;
    public final c8 x1;
    public final me y0;
    public final c8 y1;
    public final ShutterButton z0;
    public final c8 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatAttachAlertPhotoLayout(y42 y42Var, Context context, boolean z, boolean z2, z6c z6cVar) {
        super(y42Var, z6cVar, context);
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
        this.b1 = new u42();
        this.f1 = new u42();
        this.t1 = new i82(this, (byte) 4);
        i92 i92Var = new i92(this);
        this.u1 = i92Var;
        final byte b3 = 1;
        this.v1 = true;
        this.D1 = new rp((int[]) null);
        this.F1 = new y82(this);
        this.I1 = new i82(this, b);
        byte b4 = 0;
        this.Q1 = 0;
        this.C1 = z;
        this.M = z2;
        ArrayList arrayList = v35.a().c;
        if (!arrayList.contains(i92Var)) {
            arrayList.add(i92Var);
        }
        v28.e().b(this, v28.u4);
        l00 l00Var = y42Var.b;
        y42 y42Var2 = this.d;
        this.E1 = y42Var2.c2 != 0;
        a92 a92Var = new a92(this, context, y42Var2.j2.z(), z6cVar, (byte) 0);
        this.Q = a92Var;
        a92Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.R = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = d7c.d5;
        f8c.X(textView, i, z6cVar);
        textView.setText(uo6.M0(2131752162, null));
        textView.setTypeface(cn.o());
        Drawable e = y50.e(context, R.drawable.ic_arrow_drop_down);
        this.S = e;
        f8c.x(this, e, i, z6cVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, cn.M(10.0f), 0);
        a92Var.addView(textView, eff.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.E(true);
        k0(false);
        ri7 ri7Var = new ri7(context, R.raw.position_below, uo6.M0(2131752503, null), R.raw.position_above, uo6.M0(2131752502, null), z6cVar);
        this.B1 = ri7Var;
        ri7Var.a(!this.d.k1, false);
        byte b5 = 7;
        this.A1 = this.d.t2.e(7, R.drawable.msg_view_file, uo6.M0(2131753910, null));
        this.d.t2.a(5);
        this.d.t2.e(4, R.drawable.msg_openin, uo6.M0(2131747361, null));
        this.x1 = this.d.t2.e(1, R.drawable.msg_filehq, uo6.M0(2131745141, null));
        this.d.t2.e(0, R.drawable.msg_ungroup, uo6.M0(2131745140, null));
        this.d.t2.a(6);
        this.w1 = this.d.t2.e(3, R.drawable.msg_spoiler, uo6.M0(2131751077, null));
        this.y1 = this.d.t2.e(2, R.drawable.menu_quality_hd, uo6.M0(2131745177, null));
        t7 t7Var = this.d.t2;
        t7Var.q();
        ri7Var.setMinimumWidth(cn.M(196.0f));
        ri7Var.setTag(8);
        t7Var.b.addView(ri7Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ri7Var.getLayoutParams();
        if (uo6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = cn.M(48.0f);
        ri7Var.setLayoutParams(layoutParams);
        ri7Var.setOnClickListener(new u6(t7Var, b2));
        this.z1 = this.d.t2.e(9, R.drawable.menu_feature_paid, uo6.M0(2131747295, null));
        this.d.t2.setFitSubItems(true);
        v82 v82Var = new v82(this, context, z6cVar, b3);
        this.T = v82Var;
        v82Var.setFastScrollEnabled(1);
        v82Var.setFastScrollVisible(true);
        v82Var.getFastScroll().setAlpha(0.0f);
        v82Var.getFastScroll().a = false;
        v82Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        v82Var.getFastScroll().setClipToOutline(true);
        v82Var.getFastScroll().l0 = this.d.N0();
        l92 l92Var = new l92(this, context, z2);
        this.V = l92Var;
        v82Var.setAdapter(l92Var);
        v82Var.j(new b92(this, b4));
        mo9 b6 = v82Var.getRecycledViewPool().b(0);
        b6.b = (byte) 120;
        ArrayList arrayList2 = b6.a;
        while (arrayList2.size() > 120) {
            pl4.v(1, arrayList2);
        }
        this.T.i(new j92(this));
        this.T.i(new mt(this.b1, b5));
        v82 v82Var2 = this.T;
        h92 h92Var = new h92(this, v82Var2);
        this.i0 = h92Var;
        v82Var2.i(h92Var);
        l92 l92Var2 = this.V;
        for (int i2 = 0; i2 < 8; i2++) {
            l92Var2.h.add(l92Var2.M());
        }
        l92Var2.getClass();
        this.T.setClipToPadding(false);
        this.T.setItemAnimator(null);
        this.T.setLayoutAnimation(null);
        this.T.setVerticalScrollBarEnabled(false);
        f8c.H(this.T, d7c.u5, z6cVar);
        addView(this.T, eff.d(-1, -1.0f, v28.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.T.setOnScrollListener(new c92(this, null == true ? 1 : 0));
        u52 u52Var = new u52(this, this.a1, b3);
        this.U = u52Var;
        u52Var.O = new vt0(this, b2);
        this.T.setLayoutManager(u52Var);
        v82 v82Var3 = this.T;
        wi wiVar = new wi(this, z2, z6cVar, b);
        this.G1 = wiVar;
        v82Var3.setOnItemClickListener(wiVar);
        this.T.setOnItemLongClickListener(new j82(this, (byte) 2));
        zo9 zo9Var = new zo9(new bw6(this));
        this.a0 = zo9Var;
        this.T.k(zo9Var);
        v82 v82Var4 = this.T;
        m3a m3aVar = new m3a((Object) this, (byte) 22);
        int[] iArr = new int[5];
        for (int i3 = 0; i3 < 5; i3++) {
            iArr[i3] = 2 + i3;
        }
        ci5 ci5Var = new ci5(v82Var4, m3aVar, new ei5(iArr));
        this.d1 = ci5Var;
        v82 v82Var5 = this.T;
        this.e1 = new gi5(v82Var5, ci5Var, new wvd((Object) this, (byte) 19));
        v82Var5.k(ci5Var.d);
        setBlur3Capture(this.T);
        this.n = true;
        aa4 aa4Var = new aa4(context, z6cVar);
        this.W = aa4Var;
        aa4Var.setText(uo6.M0(2131747749, null));
        aa4Var.setOnTouchListener(null);
        aa4Var.setTextSize(16);
        addView(aa4Var, eff.c(-2.0f, -1));
        if (this.v1) {
            aa4Var.b();
        } else {
            aa4Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        e92 e92Var = new e92(context, paint);
        this.j0 = e92Var;
        cn.X3(e92Var, false, 1.0f, true, false);
        e92Var.setBackgroundResource(R.drawable.system);
        e92Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        e92Var.setTextSize(1, 15.0f);
        e92Var.setTypeface(cn.o());
        e92Var.setAlpha(0.0f);
        e92Var.setTextColor(-1);
        e92Var.setPadding(cn.M(24.0f), cn.M(5.0f), cn.M(10.0f), cn.M(5.0f));
        l00Var.addView(e92Var, eff.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        me meVar = new me((byte) 11, context, (Object) this);
        this.y0 = meVar;
        meVar.setVisibility(8);
        meVar.setAlpha(0.0f);
        l00Var.addView(meVar, eff.e(-1, v28.J1, 83));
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
        l00Var.addView(textView2, eff.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: h82
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g92 g92Var;
                g92 g92Var2;
                byte b7 = b3;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b7) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (g92Var = chatAttachAlertPhotoLayout.h0) != null && g92Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                animatorSet.setInterpolator(k93.f);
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
                        if (!chatAttachAlertPhotoLayout.H0 && (g92Var2 = chatAttachAlertPhotoLayout.h0) != null && g92Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new u82(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        lqd lqdVar = new lqd(context);
        this.A0 = lqdVar;
        lqdVar.setVisibility(8);
        lqdVar.setAlpha(0.0f);
        l00Var.addView(lqdVar, eff.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        lqdVar.setDelegate(new j82(this, (byte) 3));
        ShutterButton shutterButton = new ShutterButton(context);
        shutterButton.b = new DecelerateInterpolator();
        shutterButton.x = new l2b((Object) shutterButton, (byte) (null == true ? 1 : 0));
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
        shutterButton.f = n2b.a;
        this.z0 = shutterButton;
        meVar.addView(shutterButton, eff.e(84, 84, 17));
        shutterButton.setDelegate(new t82(this, z6cVar, l00Var));
        shutterButton.setFocusable(true);
        shutterButton.setContentDescription(uo6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.G0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        meVar.addView(imageView, eff.e(48, 48, 21));
        final byte b7 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: h82
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g92 g92Var;
                g92 g92Var2;
                byte b72 = b7;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b72) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (g92Var = chatAttachAlertPhotoLayout.h0) != null && g92Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                animatorSet.setInterpolator(k93.f);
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
                        if (!chatAttachAlertPhotoLayout.H0 && (g92Var2 = chatAttachAlertPhotoLayout.h0) != null && g92Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new u82(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setContentDescription(uo6.M0(2131754747, null));
        int i4 = 0;
        while (i4 < b7) {
            this.k0[i4] = new ImageView(context);
            this.k0[i4].setScaleType(ImageView.ScaleType.CENTER);
            this.k0[i4].setVisibility(4);
            this.y0.addView(this.k0[i4], eff.e(48, 48, 51));
            ImageView imageView2 = this.k0[i4];
            final Object[] objArr = null == true ? 1 : 0;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: h82
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g92 g92Var;
                    g92 g92Var2;
                    byte b72 = objArr;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    byte b8 = 0;
                    switch (b72) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.T1;
                            if (!chatAttachAlertPhotoLayout.l0 && (g92Var = chatAttachAlertPhotoLayout.h0) != null && g92Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                    animatorSet.setInterpolator(k93.f);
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
                            if (!chatAttachAlertPhotoLayout.H0 && (g92Var2 = chatAttachAlertPhotoLayout.h0) != null && g92Var2.isInited()) {
                                chatAttachAlertPhotoLayout.r0 = false;
                                chatAttachAlertPhotoLayout.h0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new u82(chatAttachAlertPhotoLayout, b8));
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
        textView3.setText(uo6.M0(2131743719, null));
        textView3.setShadowLayer(cn.M(3.33333f), 0.0f, cn.M(0.666f), 1275068416);
        textView3.setPadding(cn.M(6.0f), 0, cn.M(6.0f), 0);
        this.y0.addView(textView3, eff.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        v82 v82Var6 = new v82(this, context, z6cVar, null == true ? 1 : 0);
        this.N = v82Var6;
        v82Var6.setVerticalScrollBarEnabled(true);
        l92 l92Var3 = new l92(this, context, false);
        this.P = l92Var3;
        v82Var6.setAdapter(l92Var3);
        for (int i5 = 0; i5 < 8; i5++) {
            l92Var3.h.add(l92Var3.M());
        }
        v82Var6.setClipToPadding(false);
        v82Var6.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        v82Var6.setItemAnimator(null);
        v82Var6.setLayoutAnimation(null);
        v82Var6.setOverScrollMode(2);
        v82Var6.setVisibility(4);
        v82Var6.setAlpha(0.0f);
        l00Var.addView(v82Var6, eff.c(80.0f, -1));
        au auVar = new au((byte) 3, null == true ? 1 : 0, null == true ? 1 : 0);
        this.O = auVar;
        v82Var6.setLayoutManager(auVar);
        v82Var6.setOnItemClickListener(new m5((byte) 2));
    }

    public static void D0() {
        if (v35.a().d == null) {
            MediaController.M();
        }
    }

    public static void N0(ImageView imageView, String str) {
        str.getClass();
        switch (str) {
            case "on":
                imageView.setImageResource(R.drawable.flash_on);
                imageView.setContentDescription(uo6.M0(2131754909, null));
                break;
            case "off":
                imageView.setImageResource(R.drawable.flash_off);
                imageView.setContentDescription(uo6.M0(2131754910, null));
                break;
            case "auto":
                imageView.setImageResource(R.drawable.flash_auto);
                imageView.setContentDescription(uo6.M0(2131754911, null));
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
            if (entry.getValue() instanceof l17) {
                l17 l17Var = (l17) entry.getValue();
                if (l17Var.d() && l17Var.i()) {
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
            if (!TextUtils.isEmpty(obj instanceof l17 ? ((l17) obj).a : obj instanceof p17 ? ((p17) obj).I : null)) {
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
            if ((entry.getValue() instanceof l17) && ((l17) entry.getValue()).d()) {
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
        h92 h92Var = this.i0;
        h92Var.m();
        h92Var.e = -1;
        g92 g92Var = this.h0;
        g92Var.setDelegate(null);
        g92Var.destroy(z, null);
        AnimatorSet animatorSet = this.g0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.g0 = null;
        }
        this.h0 = null;
        cn.h3(new a12(this, g92Var, (byte) 20), 300L);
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

    @Override // m42
    public final void C() {
        g92 g92Var = this.h0;
        if (g92Var != null) {
            g92Var.setVisibility(8);
        }
        for (Map.Entry entry : V1.entrySet()) {
            if (entry.getValue() instanceof l17) {
                ((l17) entry.getValue()).getClass();
            }
        }
        this.V.f();
    }

    public final boolean C0() {
        ci5 ci5Var = this.d1;
        return ci5Var != null && ci5Var.g();
    }

    @Override // m42
    public final void D() {
        ci5 ci5Var = this.d1;
        if (ci5Var != null) {
            ci5Var.c();
        }
        this.f0 = true;
        byte b = 0;
        boolean z = ((this.d.L1 instanceof t92) || this.q0) ? false : true;
        if (!z) {
            v82 v82Var = this.T;
            int childCount = v82Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                if (v82Var.getChildAt(i) instanceof sn8) {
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
        ViewPropertyAnimator withEndAction = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(k93.j).withEndAction(new i82(this, b));
        this.R1 = withEndAction;
        withEndAction.start();
        if (!z) {
            J0();
            return;
        }
        g92 g92Var = this.h0;
        A0(true);
        if (g92Var != null) {
            g92Var.setVisibility(4);
        }
    }

    @Override // m42
    public final void E(float f) {
        g92 g92Var = this.h0;
        if (g92Var != null) {
            g92Var.setAlpha(f);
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
        y42 y42Var = this.d;
        org.telegram.ui.ActionBar.e eVar = y42Var.n1;
        return ((eVar instanceof wx1) && ((wx1) eVar).k4 == 5) ? eVar.getMessagesController().r4.x0.f() - ((wx1) y42Var.n1).Q6.size() : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:22|(1:24)|(1:29)|(6:31|(5:33|(1:35)|36|(1:38)|(1:40))|98|42|(1:97)|46)(1:99)|(1:96)(1:51)|52|53|54|55|(4:57|58|(2:60|61)|63)|64|65|66|67|68|69) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (bs1.t(r13) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015e, code lost:
    
        rk4.g(r0, true);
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
        y42 y42Var = this.d;
        boolean z = y42Var.Z0;
        org.telegram.ui.ActionBar.e eVar = y42Var.n1;
        if (z) {
            return;
        }
        T1 = true;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        if (i == 0) {
            PhotoViewer.r0().U1(eVar.getParentActivity(), null, this.c);
            PhotoViewer r0 = PhotoViewer.r0();
            int i4 = y42Var.Z2;
            boolean z2 = y42Var.a3;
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
                    l17 l17Var = new l17(i6, str, ((Integer) P0.first).intValue(), false, i5, i3);
                    l17Var.m(P0);
                    l17Var.L = true;
                    I0(l17Var, false, true);
                    return;
                }
            } catch (Exception unused2) {
                i2 = 0;
            }
            int i52 = i2;
            int i62 = X1;
            X1 = i62 - 1;
            l17 l17Var2 = new l17(i62, str, ((Integer) P0.first).intValue(), false, i52, i3);
            l17Var2.m(P0);
            l17Var2.L = true;
            I0(l17Var2, false, true);
            return;
        }
        if (i == 2) {
            if (e41.a) {
                rk4.b("pic path " + str);
            }
            if (intent != null && str != null && bs1.t(str)) {
                intent = null;
            }
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    if (e41.a) {
                        rk4.b("video record uri " + data.toString());
                    }
                    str2 = cn.V0(data);
                    if (e41.a) {
                        rk4.b("resolved path = " + str2);
                    }
                    if (str2 != null) {
                    }
                }
                str2 = str;
                if (!(eVar instanceof wx1) || !((wx1) eVar).B()) {
                    cn.e(str);
                }
                str3 = null;
            } else {
                str2 = null;
                str3 = str;
            }
            String str4 = (str2 == null && str3 != null && bs1.t(str3)) ? str3 : str2;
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
                rk4.g(e2, true);
            }
            try {
                mediaMetadataRetriever.setDataSource(str4);
                r13 = mediaMetadataRetriever.extractMetadata(9) != null ? (int) Math.ceil(Long.parseLong(r0) / 1000.0f) : 0L;
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                e = e3;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                rk4.g(e, true);
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                Bitmap q = epa.q(1, str4);
                File file = new File(mk4.B(4), "-2147483648_" + xwa.p() + ".jpg");
                q.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file));
                xwa.z();
                int i7 = X1;
                X1 = i7 - 1;
                l17 l17Var3 = new l17(i7, str4, 0, true, q.getWidth(), q.getHeight());
                l17Var3.E = (int) r13;
                l17Var3.c = file.getAbsolutePath();
                I0(l17Var3, false, true);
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
                    rk4.g(e4, true);
                    throw th;
                }
            }
            Bitmap q2 = epa.q(1, str4);
            File file2 = new File(mk4.B(4), "-2147483648_" + xwa.p() + ".jpg");
            q2.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file2));
            xwa.z();
            int i72 = X1;
            X1 = i72 - 1;
            l17 l17Var32 = new l17(i72, str4, 0, true, q2.getWidth(), q2.getHeight());
            l17Var32.E = (int) r13;
            l17Var32.c = file2.getAbsolutePath();
            I0(l17Var32, false, true);
        }
    }

    public final void G0(boolean z) {
        g92 g92Var;
        g92 g92Var2 = this.h0;
        if (g92Var2 == null || this.g0 != null) {
            return;
        }
        y42 y42Var = this.d;
        if (y42Var.Q) {
            return;
        }
        g92Var2.initTexture();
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
        v82 v82Var = this.N;
        if (isEmpty) {
            textView2.setVisibility(4);
            v82Var.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            v82Var.setVisibility(0);
        }
        if (y42Var.i0().w && isFocusable()) {
            y42Var.i0().l();
        }
        lqd lqdVar = this.A0;
        lqdVar.setVisibility(0);
        lqdVar.setAlpha(0.0f);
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
        g92 g92Var3 = this.h0;
        if (g92Var3 != null) {
            g92Var3.setFpsLimit(-1);
        }
        y42Var.j(this);
        cn.m3(y42Var, false);
        setAlertKeepScreenOn(true);
        v82 v82Var2 = this.T;
        ImageView[] imageViewArr = this.k0;
        if (z) {
            setCameraOpenProgress(0.0f);
            this.s0 = true;
            if (v82Var2 != null) {
                v82Var2.invalidate();
            }
            this.D1.d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(meVar, (Property<me, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(v82Var, (Property<v82, Float>) property, 1.0f));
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
            animatorSet.setInterpolator(k93.f);
            animatorSet.addListener(new u82(this, b));
            animatorSet.start();
        } else {
            setCameraOpenProgress(1.0f);
            meVar.setAlpha(1.0f);
            textView2.setAlpha(1.0f);
            v82Var.setAlpha(1.0f);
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
            y42Var.g3.j0();
            g92 g92Var4 = this.h0;
            if (g92Var4 != null) {
                g92Var4.setSystemUiVisibility(1028);
            }
        }
        this.q0 = true;
        h92 h92Var = this.i0;
        if (h92Var != null) {
            h92Var.e = -1;
        }
        g92 g92Var5 = this.h0;
        if (g92Var5 != null) {
            g92Var5.setImportantForAccessibility(2);
        }
        v82Var2.setImportantForAccessibility(4);
        v82Var2.invalidate();
        if (ml6.e(360928) || (g92Var = this.h0) == null || !g92Var.isInited()) {
            return;
        }
        this.h0.showTexture(true, z);
    }

    public final void H0() {
        if (xwa.t0) {
            G0(true);
            return;
        }
        y42 y42Var = this.d;
        s42 s42Var = y42Var.g3;
        if (s42Var != null) {
            s42Var.I0(0, false, true, 0, 0, 0L, y42Var.w0(), false, 0L);
        }
    }

    @Override // m42
    public final void I(boolean z) {
        l0();
        g92 g92Var = this.h0;
        if (g92Var != null) {
            g92Var.invalidateOutline();
            this.h0.invalidate();
        }
    }

    public final void I0(l17 l17Var, boolean z, boolean z2) {
        int i;
        wx1 wx1Var;
        wx1 wx1Var2;
        int i2;
        List<Object> list;
        ArrayList arrayList = U1;
        y42 y42Var = this.d;
        if (l17Var != null) {
            int i3 = l17Var.C;
            arrayList.add(l17Var);
            V1.put(Integer.valueOf(i3), l17Var);
            W1.add(Integer.valueOf(i3));
            y42Var.m1(0);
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
        org.telegram.ui.ActionBar.e eVar = y42Var.n1;
        org.telegram.ui.ActionBar.e eVar2 = y42Var.n1;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        if (eVar != null) {
            PhotoViewer.r0().U1(eVar.getParentActivity(), null, this.c);
            PhotoViewer.r0().V1(y42Var);
            PhotoViewer r0 = PhotoViewer.r0();
            int i4 = y42Var.Z2;
            boolean z3 = y42Var.a3;
            r0.h = i4;
            r0.n = z3;
            if (y42Var.J0 && y42Var.K0) {
                wx1Var = (wx1) eVar2;
                i = 11;
            } else {
                if (y42Var.c2 != 0) {
                    i = 1;
                } else if (eVar2 instanceof wx1) {
                    wx1Var = (wx1) eVar2;
                    i = 2;
                } else {
                    i = 5;
                }
                wx1Var = null;
            }
            boolean z4 = y42Var.L0;
            if (z4) {
                i = 13;
                wx1Var2 = null;
            } else {
                wx1Var2 = wx1Var;
            }
            int i5 = i;
            if (y42Var.c2 != 0 || z4) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(l17Var);
                i2 = 0;
                list = arrayList2;
            } else {
                List<Object> allPhotosArray = getAllPhotosArray();
                i2 = arrayList.size() - 1;
                list = allPhotosArray;
            }
            List<Object> list2 = list;
            g06 g06Var = y42Var.U0;
            if (g06Var != null && l17Var != null) {
                g06Var.e = l17Var.b;
            }
            PhotoViewer.r0().p1(list2, i2, i5, false, new w82(this, z), wx1Var2);
            PhotoViewer.r0().H1(y42Var.U0);
            if (y42Var.K0) {
                PhotoViewer.r0().V(null, null, false, y42Var.N0);
                PhotoViewer.r0().v1();
            }
        }
    }

    @Override // m42
    public final void J(int i) {
        TLRPC.Chat g0;
        boolean z;
        boolean z2;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        y42 y42Var = this.d;
        if (i == 8) {
            y42Var.T0(!y42Var.k1, true);
            this.B1.a(!y42Var.k1, true);
            v3b v3bVar = y42Var.k2;
            if (v3bVar != null) {
                v3bVar.y(true);
            }
            t7 t7Var = y42Var.t2;
            if (t7Var != null) {
                t7Var.p();
                return;
            }
            return;
        }
        if ((i == 0 || i == 1) && y42Var.Z2 > 0 && W1.size() > 1 && (g0 = y42Var.g0()) != null && !fh2.N(g0) && g0.slowmode_enabled) {
            el.L(getContext(), uo6.M0(2131744837, null), uo6.M0(2131744829, null), null, null, this.c).o();
            return;
        }
        z6c z6cVar = this.c;
        HashMap hashMap = V1;
        final byte b = 0;
        if (i == 0) {
            qh7 qh7Var = y42Var.O2;
            org.telegram.ui.ActionBar.e eVar = y42Var.n1;
            if (qh7Var == null && (eVar instanceof wx1) && ((wx1) eVar).c8()) {
                el.I(getContext(), ((wx1) eVar).a(), new j82(this, b), z6cVar);
                return;
            } else {
                el.X(y42Var.Q2, y42Var.j0(), y42Var.e0() + hashMap.size(), new cxc(this) { // from class: k82
                    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                    {
                        this.b = this;
                    }

                    @Override // cxc
                    public final void a(Object obj) {
                        byte b2 = b;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                        Long l = (Long) obj;
                        switch (b2) {
                            case 0:
                                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                                y42 y42Var2 = chatAttachAlertPhotoLayout.d;
                                y42Var2.C();
                                y42Var2.g3.I0(7, false, true, 0, 0, 0L, y42Var2.w0(), false, l.longValue());
                                break;
                            default:
                                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                                y42 y42Var3 = chatAttachAlertPhotoLayout.d;
                                y42Var3.C();
                                y42Var3.g3.I0(4, true, true, 0, 0, 0L, y42Var3.w0(), false, l.longValue());
                                break;
                        }
                    }
                });
                return;
            }
        }
        if (i == 1) {
            qh7 qh7Var2 = y42Var.O2;
            org.telegram.ui.ActionBar.e eVar2 = y42Var.n1;
            if (qh7Var2 == null && (eVar2 instanceof wx1) && ((wx1) eVar2).c8()) {
                el.I(getContext(), ((wx1) eVar2).a(), new j82(this, c4 == true ? 1 : 0), z6cVar);
                return;
            }
            int i2 = y42Var.Q2;
            long j0 = y42Var.j0();
            int e0 = y42Var.e0() + hashMap.size();
            final char c5 = c3 == true ? 1 : 0;
            el.X(i2, j0, e0, new cxc(this) { // from class: k82
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // cxc
                public final void a(Object obj) {
                    byte b2 = c5;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    Long l = (Long) obj;
                    switch (b2) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.T1;
                            y42 y42Var2 = chatAttachAlertPhotoLayout.d;
                            y42Var2.C();
                            y42Var2.g3.I0(7, false, true, 0, 0, 0L, y42Var2.w0(), false, l.longValue());
                            break;
                        default:
                            boolean z4 = ChatAttachAlertPhotoLayout.T1;
                            y42 y42Var3 = chatAttachAlertPhotoLayout.d;
                            y42Var3.C();
                            y42Var3.g3.I0(4, true, true, 0, 0, 0L, y42Var3.w0(), false, l.longValue());
                            break;
                    }
                }
            });
            return;
        }
        l92 l92Var = this.V;
        v82 v82Var = this.T;
        if (i == 3) {
            t92 t92Var = y42Var.z1;
            if (t92Var != null) {
                t92Var.g0();
            }
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((l17) ((Map.Entry) it.next()).getValue()).M) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            final boolean z3 = !z2;
            cn.h3(new Runnable(this) { // from class: l82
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
                            y42 y42Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.w1;
                            c8Var.setText(uo6.M0(z4 ? 2131751353 : 2131751077, null));
                            if (!z4) {
                                c8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                y42Var2.t2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    y42Var2.t2.S(6);
                                    break;
                                }
                            } else {
                                c8Var.setIcon(R.drawable.msg_spoiler_off);
                                y42Var2.t2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    y42Var2.t2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.y1;
                            c8Var2.setText(uo6.M0(z4 ? 2131745176 : 2131745177, null));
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
                if (entry.getValue() instanceof l17) {
                    l17 l17Var = (l17) entry.getValue();
                    l17Var.M = z3;
                    l17Var.R = false;
                    arrayList.add(Integer.valueOf(l17Var.C));
                }
            }
            v82Var.P(new m82(b, arrayList, z3));
            if (y42Var.K1 != this) {
                l92Var.f();
            }
            t92 t92Var2 = y42Var.z1;
            if (t92Var2 != null) {
                t92Var2.P.invalidate();
                return;
            }
            return;
        }
        if (i == 2) {
            t92 t92Var3 = y42Var.z1;
            if (t92Var3 != null) {
                t92Var3.g0();
            }
            Iterator it2 = hashMap.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((l17) ((Map.Entry) it2.next()).getValue()).c()) {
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
            cn.h3(new Runnable(this) { // from class: l82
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
                            y42 y42Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.w1;
                            c8Var.setText(uo6.M0(z42 ? 2131751353 : 2131751077, null));
                            if (!z42) {
                                c8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                y42Var2.t2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    y42Var2.t2.S(6);
                                    break;
                                }
                            } else {
                                c8Var.setIcon(R.drawable.msg_spoiler_off);
                                y42Var2.t2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    y42Var2.t2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.y1;
                            c8Var2.setText(uo6.M0(z42 ? 2131745176 : 2131745177, null));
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
                if (entry2.getValue() instanceof l17) {
                    l17 l17Var2 = (l17) entry2.getValue();
                    l17Var2.z = Boolean.valueOf(z4);
                    l17Var2.R = false;
                    arrayList2.add(Integer.valueOf(l17Var2.C));
                }
            }
            v82Var.P(new m82(c == true ? 1 : 0, arrayList2, z4));
            if (y42Var.K1 != this) {
                l92Var.f();
            }
            t92 t92Var4 = y42Var.z1;
            if (t92Var4 != null) {
                t92Var4.P.invalidate();
                return;
            }
            return;
        }
        if (i != 4) {
            if (i == 7) {
                y42Var.s1(y42Var.K1 != y42Var.z1);
                return;
            }
            if (i == 9) {
                eib.s1(getContext(), getStarsPrice(), true, new c(this, (byte) 28), this.c);
                return;
            }
            if (i >= 10) {
                ci5 ci5Var = this.d1;
                if (ci5Var != null) {
                    ci5Var.c();
                }
                p25 p25Var = (p25) this.q1.get(i - 10);
                this.o1 = p25Var;
                p25 p25Var2 = this.p1;
                TextView textView = this.R;
                if (p25Var == p25Var2) {
                    textView.setText(uo6.M0(2131752162, null));
                } else {
                    textView.setText(p25Var.c);
                }
                y42Var.E(true);
                l92Var.f();
                this.P.f();
                this.U.g1(0, -(v82Var.getPaddingTop() - getTopScrollOffset()));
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
                byte b2 = y42Var.c2;
                org.telegram.ui.ActionBar.e eVar3 = y42Var.n1;
                if (b2 != 0) {
                    eVar3.startActivityForResult(createChooser, 14);
                } else {
                    eVar3.startActivityForResult(createChooser, 1);
                }
            } else {
                Intent intent3 = new Intent("android.intent.action.PICK");
                intent3.setType("image/*");
                byte b3 = y42Var.c2;
                org.telegram.ui.ActionBar.e eVar4 = y42Var.n1;
                if (b3 != 0) {
                    eVar4.startActivityForResult(intent3, 14);
                } else {
                    eVar4.startActivityForResult(intent3, 1);
                }
            }
            y42Var.V(true);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void J0() {
        try {
            if (this.h0 != null) {
                CameraController.getInstance().stopPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // m42
    public final void K() {
        y42 y42Var = this.d;
        k0(y42Var != null && (y42Var.n1 instanceof wx1));
    }

    public final void K0() {
        if (this.d.Z0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.k0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(k93.f).start();
        }
        ViewPropertyAnimator duration = this.G0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        k93 k93Var = k93.f;
        duration.setInterpolator(k93Var).start();
        this.F0.animate().alpha(1.0f).setDuration(150L).setInterpolator(k93Var).start();
        cn.V3(this.j0, false);
        cn.r(this.w0);
        this.w0 = null;
        cn.O3(cn.X(getContext()));
    }

    @Override // m42
    public final void L() {
        ci5 ci5Var = this.d1;
        if (ci5Var != null) {
            ci5Var.c();
        }
        ShutterButton shutterButton = this.z0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.l1;
        g92 g92Var = this.h0;
        n2b n2bVar = n2b.a;
        n2b n2bVar2 = n2b.b;
        if (z) {
            if (g92Var != null && shutterButton.getState() == n2bVar2) {
                shutterButton.a(n2bVar);
            }
            this.l1 = false;
            return;
        }
        if (g92Var != null && shutterButton.getState() == n2bVar2) {
            K0();
            CameraController.getInstance().stopVideoRecording(this.h0.getCameraSession(), false);
            shutterButton.a(n2bVar);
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
            rk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e9, code lost:
    
        if (r2.getPaddingRight() == r0) goto L42;
     */
    @Override // m42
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
        y42 y42Var = this.d;
        if (!C0) {
            this.a1 = Math.max(2, Math.min(6, ((y42Var.m() || y42Var.o()) ? 4 : 3) + cq7.g1().getInt("attachGridColumnsChange", 0)));
        }
        this.S1 = cn.M(48.0f) + y42Var.W.e;
        v82 v82Var = this.T;
        ((FrameLayout.LayoutParams) v82Var.getLayoutParams()).topMargin = -this.S1;
        int M = cn.M(2.0f);
        int i4 = this.a1;
        int s0 = s0(i4);
        u42 u42Var = this.b1;
        u42Var.b(i, M, i4, s0);
        this.Z0 = u42Var.c;
        if (i3 != this.a1) {
            cn.g3(new i82(this, b));
        }
        this.U.x1(this.a1);
        int N0 = y42Var.N0();
        int y0 = y0(this.a1, this.Z0, i2);
        if (this.b0 != y0 && !C0()) {
            this.b0 = y0;
            this.V.f();
        }
        int M2 = (((y42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) + N0) - cn.M(52.0f)) + this.S1;
        if (M2 < 0) {
            M2 = 0;
        }
        int i5 = u42Var.d;
        int i6 = u42Var.e;
        if (v82Var.getPaddingTop() == M2) {
            if (v82Var.getPaddingBottom() == cn.M(48.0f) + this.f) {
                if (v82Var.getPaddingLeft() == i5) {
                }
            }
        }
        v82Var.setPadding(i5, M2, i6, cn.M(48.0f) + this.f);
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

    @Override // m42
    public final void N() {
        y42 y42Var = this.d;
        if (!y42Var.isShowing() || y42Var.Q || PhotoViewer.r0().W0()) {
            return;
        }
        k0(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
    
        if (((wx1) r2).B() == false) goto L45;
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
    @Override // m42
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
        y42 y42Var = this.d;
        if (i > 1) {
            qh7 qh7Var = y42Var.O2;
            t7 t7Var = y42Var.t2;
            if (qh7Var == null) {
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
                        y42Var.t2.u(4);
                    }
                    c8 c8Var = this.x1;
                    if (i <= 1) {
                        y42Var.t2.S(5);
                        y42Var.t2.S(7);
                        c8Var.setText(uo6.M0(2131745191, null));
                    } else {
                        y42Var.t2.u(5);
                        y42Var.t2.u(7);
                        if (i != 0) {
                            c8Var.setText(uo6.M0(2131745192, null));
                        }
                    }
                    if (i > 0 && getStarsPrice() <= 0) {
                        if (y42Var != null) {
                            org.telegram.ui.ActionBar.e eVar2 = y42Var.n1;
                            if (eVar2 instanceof wx1) {
                            }
                        }
                        z3 = true;
                        if (i > 0 || y42Var == null) {
                            j = 0;
                        } else {
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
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
                                                CharSequence charSequence = ((l17) selectedPhotos.get(selectedPhotosOrder.get(i6))).a;
                                                String charSequence2 = charSequence == null ? "" : charSequence.toString();
                                                if (y42Var.i0() != null && TextUtils.isEmpty(charSequence2) && i5 == 0) {
                                                    charSequence2 = y42Var.i0().getText().toString();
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
                                    if (z6 && (y42Var.n1 instanceof wx1)) {
                                        z4 = true;
                                        if (i > 0 && y42Var != null) {
                                            eVar = y42Var.n1;
                                            if ((eVar instanceof wx1) && fh2.V(((wx1) eVar).e) && (chatFull = ((wx1) eVar).x8) != null && chatFull.paid_media_allowed) {
                                                z5 = true;
                                                if (z3) {
                                                    String M0 = uo6.M0(2131751077, null);
                                                    c8 c8Var2 = this.w1;
                                                    c8Var2.setText(M0);
                                                    c8Var2.setAnimatedIcon(R.raw.photo_spoiler);
                                                    y42Var.t2.u(3);
                                                } else if (y42Var != null) {
                                                    y42Var.t2.S(3);
                                                }
                                                if (y42Var != null) {
                                                    t7 t7Var2 = y42Var.t2;
                                                    if (getSelectedPhotosCount() == i) {
                                                        int selectedPhotosHighQualityCount = getSelectedPhotosHighQualityCount();
                                                        c8 c8Var3 = this.y1;
                                                        if (selectedPhotosHighQualityCount > 0) {
                                                            c8Var3.setText(uo6.M0(2131745176, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_sd);
                                                        } else {
                                                            c8Var3.setText(uo6.M0(2131745177, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_hd);
                                                        }
                                                        t7Var2.S(2);
                                                    } else {
                                                        t7Var2.u(2);
                                                    }
                                                }
                                                ri7 ri7Var = this.B1;
                                                if (z4) {
                                                    ri7Var.setVisibility(8);
                                                } else {
                                                    ri7Var.setVisibility(0);
                                                }
                                                if ((!z3 || z4) && (z2 || z)) {
                                                    y42Var.t2.S(6);
                                                } else {
                                                    y42Var.t2.u(6);
                                                }
                                                if (z5) {
                                                    y42Var.t2.u(9);
                                                    return;
                                                }
                                                c8 c8Var4 = this.z1;
                                                if (c8Var4 != null) {
                                                    long starsPrice = getStarsPrice();
                                                    if (starsPrice > j) {
                                                        c8Var4.setText(uo6.M0(2131747293, null));
                                                        c8Var4.setSubtext(uo6.G((int) starsPrice, "Stars", new Object[0]));
                                                    } else {
                                                        c8Var4.setText(uo6.M0(2131747295, null));
                                                        c8Var4.setSubtext(null);
                                                    }
                                                }
                                                this.T.P(new g82(b));
                                                y42Var.t2.S(9);
                                                return;
                                            }
                                        }
                                        z5 = false;
                                        if (z3) {
                                        }
                                        if (y42Var != null) {
                                        }
                                        ri7 ri7Var2 = this.B1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        y42Var.t2.S(6);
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
                                    eVar = y42Var.n1;
                                    if (eVar instanceof wx1) {
                                        z5 = true;
                                        if (z3) {
                                        }
                                        if (y42Var != null) {
                                        }
                                        ri7 ri7Var22 = this.B1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        y42Var.t2.S(6);
                                        if (z5) {
                                        }
                                    }
                                }
                                z5 = false;
                                if (z3) {
                                }
                                if (y42Var != null) {
                                }
                                ri7 ri7Var222 = this.B1;
                                if (z4) {
                                }
                                if (z3) {
                                }
                                y42Var.t2.S(6);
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
                        if (y42Var != null) {
                        }
                        ri7 ri7Var2222 = this.B1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        y42Var.t2.S(6);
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
                    if (y42Var != null) {
                    }
                    ri7 ri7Var22222 = this.B1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    y42Var.t2.S(6);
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
                        if (y42Var != null) {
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
                        if (y42Var != null) {
                        }
                        ri7 ri7Var222222 = this.B1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        y42Var.t2.S(6);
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
                    if (y42Var != null) {
                    }
                    ri7 ri7Var2222222 = this.B1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    y42Var.t2.S(6);
                    if (z5) {
                    }
                }
            }
        }
        t7 t7Var3 = y42Var.t2;
        t7 t7Var4 = y42Var.t2;
        t7Var3.u(0);
        if (i == 0) {
            t7Var4.S(4);
            t7Var4.u(1);
        } else if (this.O0 && getStarsPrice() <= 0 && y42Var.O2 == null) {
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
            if (y42Var != null) {
            }
            ri7 ri7Var22222222 = this.B1;
            if (z4) {
            }
            if (z3) {
            }
            y42Var.t2.S(6);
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
        if (y42Var != null) {
        }
        ri7 ri7Var222222222 = this.B1;
        if (z4) {
        }
        if (z3) {
        }
        y42Var.t2.S(6);
        if (z5) {
        }
    }

    public final void O0(int i, final boolean z) {
        PhotoViewer r0 = PhotoViewer.r0();
        if (i == -1) {
            i = r0.R4;
        }
        AbstractList abstractList = r0.j7;
        if (abstractList == null || abstractList.isEmpty() || i >= abstractList.size() || !(abstractList.get(i) instanceof l17) || !((l17) abstractList.get(i)).M) {
            return;
        }
        final l17 l17Var = (l17) abstractList.get(i);
        this.T.P(new my2() { // from class: p82
            @Override // my2
            public final void accept(Object obj) {
                View view = (View) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof yn8) {
                    yn8 yn8Var = (yn8) view;
                    if (yn8Var.getPhotoEntry() == l17Var) {
                        yn8Var.g(z, Float.valueOf(250.0f));
                        yn8Var.j(ChatAttachAlertPhotoLayout.this.getStarsPrice(), ChatAttachAlertPhotoLayout.V1.size() > 1);
                    }
                }
            }
        });
    }

    @Override // m42
    public final boolean P(int i) {
        if (!this.q0) {
            return false;
        }
        if (i != 24 && i != 25 && i != 79 && i != 85) {
            return false;
        }
        ((t82) this.z0.getDelegate()).a();
        return true;
    }

    public final boolean P0() {
        if (this.N0) {
            return true;
        }
        y42 y42Var = this.d;
        if (y42Var.J0) {
            return false;
        }
        return (y42Var.n1 instanceof wx1) || y42Var.f2 || y42Var.c2 == 2;
    }

    public final void Q0(ke0 ke0Var, TLRPC.VideoSize videoSize, long j) {
        y42 y42Var = this.d;
        ie0 ie0Var = new ie0(y42Var.Y0, y42Var.U0);
        g06 g06Var = y42Var.U0;
        ie0Var.T = g06Var == null || g06Var.c != 2;
        y42Var.n1.presentFragment(ie0Var);
        if (ke0Var != null) {
            ie0Var.z0(ke0Var);
        }
        if (videoSize != null) {
            ie0Var.A0(videoSize);
        }
        if (j != 0) {
            ie0Var.y0(j);
        }
        ie0Var.L = new e31((Object) this, (Object) ie0Var, (byte) 25);
    }

    public final void R0() {
        y42 y42Var = this.d;
        if (!y42Var.j3 && this.K0 && CameraView.isCameraAllowed()) {
            if (this.h0 == null) {
                boolean z = !ml6.e(360928);
                Context context = getContext();
                Boolean bool = this.D0;
                g92 g92Var = new g92(this, context, bool != null ? bool.booleanValue() : y42Var.b3, z);
                this.h0 = g92Var;
                org.telegram.ui.ActionBar.e eVar = y42Var.n1;
                g92Var.setRecordFile(cn.t0((eVar instanceof wx1) && ((wx1) eVar).B()));
                this.h0.setFocusable(true);
                this.h0.setFpsLimit(30);
                this.h0.setOutlineProvider(new bo0(this, (byte) 4));
                this.h0.setClipToOutline(true);
                this.h0.setContentDescription(uo6.M0(2131754847, null));
                l00 l00Var = y42Var.b;
                g92 g92Var2 = this.h0;
                int indexOfChild = l00Var.indexOfChild(y42Var.d) + 1;
                int i = this.Z0;
                l00Var.addView(g92Var2, indexOfChild, new FrameLayout.LayoutParams(i, i));
                this.h0.setDelegate(new z82(this));
                this.h0.setAlpha(this.K0 ? 1.0f : 0.2f);
                this.h0.setEnabled(this.K0);
                if (this.f0) {
                    this.h0.setVisibility(8);
                }
                if (!this.q0) {
                    l0();
                }
                v82 v82Var = this.T;
                if (v82Var != null) {
                    v82Var.invalidate();
                }
                invalidate();
            }
            lqd lqdVar = this.A0;
            if (lqdVar != null) {
                lqdVar.b(false, 0.0f);
                this.Q0 = 0.0f;
            }
            if (this.q0) {
                return;
            }
            this.h0.setTranslationX(this.m0[0]);
        }
    }

    public final void S0(boolean z) {
        lqd lqdVar = this.A0;
        byte b = 1;
        if (lqdVar.getTag() != null && z) {
            Runnable runnable = this.C0;
            if (runnable != null) {
                cn.r(runnable);
            }
            i82 i82Var = new i82(this, b);
            this.C0 = i82Var;
            cn.h3(i82Var, 2000L);
            return;
        }
        if (lqdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.B0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            lqdVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.B0 = animatorSet2;
            animatorSet2.setDuration(180L);
            this.B0.playTogether(ObjectAnimator.ofFloat(lqdVar, (Property<lqd, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.B0.addListener(new u82(this, b));
            this.B0.start();
            if (z) {
                i82 i82Var2 = new i82(this, (byte) 2);
                this.C0 = i82Var2;
                cn.h3(i82Var2, 2000L);
            }
        }
    }

    @Override // m42
    public final void T(m42 m42Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.R1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.Q.setVisibility(0);
        boolean z = m42Var instanceof t92;
        TextView textView = this.R;
        if (z) {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(k93.j);
            this.R1 = interpolator;
            interpolator.start();
        } else {
            p0();
            textView.setAlpha(1.0f);
        }
        y42 y42Var = this.d;
        y42Var.j2.setTitle("");
        y42Var.E(true);
        if (!z) {
            this.U.g1(0, 0);
        }
        l0();
        L0();
    }

    public final void T0() {
        en9 en9Var;
        v82 v82Var = this.T;
        if (v82Var.getScrollState() != 0 || v82Var.isLayoutRequested()) {
            return;
        }
        y42 y42Var = this.d;
        int p0 = y42Var.p0();
        int i = y42Var.s;
        if (((y42Var.i3.b[0] - i) - p0) + i >= y42Var.N0() || (en9Var = (en9) v82Var.N(0)) == null) {
            return;
        }
        View view = en9Var.a;
        if (view.getTop() > getTopScrollOffset()) {
            v82Var.C0(0, view.getTop() - getTopScrollOffset(), null);
        }
    }

    @Override // m42
    public final void U() {
        this.f0 = false;
        g92 g92Var = this.h0;
        if (g92Var != null) {
            g92Var.setVisibility(0);
        }
        if (this.J0) {
            this.J0 = false;
            k0(true);
        }
    }

    public final void U0() {
        List list;
        a92 a92Var = this.Q;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = a92Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.K0) {
            if (this.r1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean P0 = P0();
                r35 r35Var = this.r1;
                list = P0 ? r35Var.h : r35Var.i;
            }
            ArrayList arrayList = new ArrayList(list);
            this.q1 = arrayList;
            Collections.sort(arrayList, new g21(list, (byte) 2));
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
                p25 p25Var = (p25) this.q1.get(i);
                xd xdVar = new xd(getContext(), Y1.B(p25Var.d), p25Var.c, p25Var.e.length, this.c);
                a92Var.getPopupLayout().addView(xdVar);
                xdVar.setOnClickListener(new v0(this, i + 10, (byte) 4));
            }
        }
        this.d.E(true);
    }

    @Override // m42
    public final void V() {
        this.T.E0(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(View view, float f) {
        if (view instanceof zh5) {
            if (!C0()) {
                ((zh5) view).a(1.0f, f);
            } else if (view.getWidth() > 0) {
                ((zh5) view).a(this.d1.c.B / view.getWidth(), f);
            }
        }
    }

    public final void W0() {
        float r0 = r0();
        v82 v82Var = this.T;
        int childCount = v82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            V0(v82Var.getChildAt(i), r0);
        }
    }

    public final void X0() {
        v82 v82Var = this.T;
        if (v82Var != null) {
            for (int i = 0; i < v82Var.getChildCount(); i++) {
                View childAt = v82Var.getChildAt(i);
                if (childAt instanceof yn8) {
                    ((yn8) childAt).a.invalidate();
                }
            }
        }
    }

    public final void Y0() {
        ArrayList arrayList;
        if (this.d.n1 instanceof wx1) {
            v82 v82Var = this.T;
            int childCount = v82Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = W1;
                if (i >= childCount) {
                    break;
                }
                View childAt = v82Var.getChildAt(i);
                if (childAt instanceof yn8) {
                    yn8 yn8Var = (yn8) childAt;
                    l17 x0 = x0(((Integer) yn8Var.getTag()).intValue());
                    if (x0 != null) {
                        yn8Var.setNum(arrayList.indexOf(Integer.valueOf(x0.C)));
                    }
                }
                i++;
            }
            v82 v82Var2 = this.N;
            int childCount2 = v82Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = v82Var2.getChildAt(i2);
                if (childAt2 instanceof yn8) {
                    yn8 yn8Var2 = (yn8) childAt2;
                    l17 x02 = x0(((Integer) yn8Var2.getTag()).intValue());
                    if (x02 != null) {
                        yn8Var2.setNum(arrayList.indexOf(Integer.valueOf(x02.C)));
                    }
                }
            }
        }
    }

    public final void Z0() {
        ArrayList arrayList;
        l92 l92Var;
        HashMap hashMap;
        y42 y42Var = this.d;
        org.telegram.ui.ActionBar.e eVar = y42Var.n1;
        org.telegram.ui.ActionBar.e eVar2 = y42Var.n1;
        if (eVar instanceof wx1) {
            v82 v82Var = this.T;
            int childCount = v82Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = W1;
                l92Var = this.V;
                hashMap = V1;
                if (i >= childCount) {
                    break;
                }
                View childAt = v82Var.getChildAt(i);
                if (childAt instanceof yn8) {
                    yn8 yn8Var = (yn8) childAt;
                    int U = RecyclerView.U(childAt);
                    if (l92Var.f && U > this.a1) {
                        U--;
                    }
                    if (l92Var.d && this.o1 == this.p1) {
                        U--;
                    }
                    l17 x0 = x0(U);
                    yn8Var.setHasSpoiler(x0 != null && x0.M);
                    yn8Var.setHighQuality(x0 != null && x0.c());
                    if ((eVar2 instanceof wx1) && y42Var.a3) {
                        yn8Var.e(x0 != null ? arrayList.indexOf(Integer.valueOf(x0.C)) : -1, x0 != null && hashMap.containsKey(Integer.valueOf(x0.C)), true);
                    } else {
                        yn8Var.e(-1, x0 != null && hashMap.containsKey(Integer.valueOf(x0.C)), true);
                    }
                }
                i++;
            }
            v82 v82Var2 = this.N;
            int childCount2 = v82Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = v82Var2.getChildAt(i2);
                if (childAt2 instanceof yn8) {
                    yn8 yn8Var2 = (yn8) childAt2;
                    int U2 = RecyclerView.U(childAt2);
                    if (l92Var.f && U2 > this.a1) {
                        U2--;
                    }
                    if (l92Var.d && this.o1 == this.p1) {
                        U2--;
                    }
                    l17 x02 = x0(U2);
                    yn8Var2.setHasSpoiler(x02 != null && x02.M);
                    yn8Var2.setHighQuality(x02 != null && x02.c());
                    if ((eVar2 instanceof wx1) && y42Var.a3) {
                        yn8Var2.e(x02 != null ? arrayList.indexOf(Integer.valueOf(x02.C)) : -1, x02 != null && hashMap.containsKey(Integer.valueOf(x02.C)), true);
                    } else {
                        yn8Var2.e(-1, x02 != null && hashMap.containsKey(Integer.valueOf(x02.C)), true);
                    }
                }
            }
        }
    }

    public final void a1(boolean z) {
        TextView textView = this.E0;
        if (textView != null) {
            y42 y42Var = this.d;
            byte b = y42Var.c2;
            zz0 zz0Var = y42Var.y2;
            if (b != 0 || y42Var.f2 || y42Var.L0) {
                return;
            }
            HashMap hashMap = V1;
            Iterator it = hashMap.entrySet().iterator();
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                if (((l17) ((Map.Entry) it.next()).getValue()).b) {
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
                textView.setText(uo6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    zz0Var.setText(uo6.G(max, "PhotosSelected", new Object[0]));
                }
            } else if (z3) {
                textView.setText(uo6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    zz0Var.setText(uo6.G(max, "MediaSelected", new Object[0]));
                }
            } else {
                textView.setText(uo6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                if (max != this.e0 || z) {
                    zz0Var.setText(uo6.G(max, "VideosSelected", new Object[0]));
                }
            }
            y42Var.Q0 = max > 1;
            y42Var.E(true);
            this.e0 = max;
        }
    }

    @Override // m42
    public final void b0(js jsVar) {
        jsVar.d(this.s0 || this.q0 || !this.V.e || this.j1 || this.k1);
        g92 g92Var = this.h0;
        jsVar.d((g92Var == null || !g92Var.isInited() || this.f0) ? false : true);
        jsVar.d(this.h0 != null);
    }

    public final int b1(View view) {
        vo9 W;
        l92 l92Var;
        int Q;
        if (!(view.getLayoutParams() instanceof ho9) || (W = this.T.W(view)) == null) {
            return TLObject.FLAG_31;
        }
        int i = W.f;
        if (i == 0) {
            int b = W.b();
            return (b == -1 || (Q = (l92Var = this.V).Q(b)) < 0 || Q >= l92Var.s - l92Var.r) ? TLObject.FLAG_31 : Q;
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

    @Override // m42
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
                if (obj3 instanceof l17) {
                    l17 clone = ((l17) obj3).clone();
                    CharSequence[] charSequenceArr = {editable};
                    clone.n = i57.e0(yuc.w0).Z(charSequenceArr, false, true);
                    clone.a = charSequenceArr[0];
                    obj = clone;
                } else {
                    boolean z = obj3 instanceof p17;
                    obj = obj3;
                    if (z) {
                        p17 clone2 = ((p17) obj3).clone();
                        CharSequence[] charSequenceArr2 = {editable};
                        clone2.n = i57.e0(yuc.w0).Z(charSequenceArr2, false, true);
                        clone2.I = charSequenceArr2[0];
                        obj = clone2;
                    }
                }
                hashMap.put(obj2, obj);
            }
            i++;
        }
    }

    @Override // m42
    public final boolean d() {
        return !this.q0;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.u4) {
            k0(false);
        }
    }

    @Override // m42
    public final boolean e() {
        Iterator it = V1.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof l17) {
                if (((l17) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof p17) && ((p17) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(l17 l17Var, int i) {
        Integer valueOf = Integer.valueOf(l17Var.C);
        HashMap hashMap = V1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = W1;
        if (containsKey) {
            l17Var.N = 0L;
            l17Var.M = false;
            l17Var.O = null;
            l17Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            a1(false);
            Y0();
            if (i >= 0) {
                l17Var.e();
                this.F1.X(i);
            }
            return indexOf;
        }
        l17Var.N = getStarsPrice();
        l17Var.M = getStarsPrice() > 0;
        l17Var.R = false;
        if (z0()) {
            l17Var.O = Boolean.valueOf(!i0());
        }
        l17Var.z = Boolean.valueOf(l17Var.c());
        boolean m0 = m0(true);
        hashMap.put(valueOf, l17Var);
        arrayList.add(valueOf);
        if (m0) {
            Z0();
            return -1;
        }
        a1(true);
        return -1;
    }

    @Override // m42
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, rectF, this.T, true);
        h(canvas, rectF, this.W, false);
    }

    public final void f0(float f) {
        ObjectAnimator objectAnimator = this.J1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        v82 v82Var = this.T;
        bn9 fastScroll = v82Var.getFastScroll();
        if (f > 0.0f) {
            fastScroll.setIsVisible(this.V.E(v82Var));
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<bn9, Float>) View.ALPHA, fastScroll.getAlpha(), f);
        this.J1 = ofFloat;
        ofFloat.setDuration(100L);
        this.J1.start();
    }

    public final void g0() {
        int i;
        g92 g92Var = this.h0;
        if (g92Var != null) {
            if (!this.q0) {
                g92Var.setTranslationX(this.m0[0]);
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
            cn.g3(new a12(this, layoutParams, (byte) 21));
        }
    }

    public List<Object> getAllPhotosArray() {
        p25 p25Var = this.o1;
        ArrayList arrayList = U1;
        return p25Var != null ? new h35(arrayList, this.o1.e, Y1) : !arrayList.isEmpty() ? arrayList : new ArrayList(0);
    }

    @Override // m42
    public int getButtonsHideOffset() {
        return this.d.N0() + super.getButtonsHideOffset();
    }

    public float getCameraOpenProgress() {
        return this.t0;
    }

    @Override // m42
    public int getCurrentItemTop() {
        if (C0()) {
            return this.Q1;
        }
        v82 v82Var = this.T;
        int childCount = v82Var.getChildCount();
        aa4 aa4Var = this.W;
        if (childCount <= 0) {
            int paddingTop = v82Var.getPaddingTop();
            this.Q1 = paddingTop;
            v82Var.setTopGlowOffset(paddingTop);
            aa4Var.setTranslationY(0.0f);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = v82Var.getChildAt(0);
        en9 en9Var = (en9) v82Var.J(childAt);
        int top = childAt.getTop() - this.S1;
        int M = cn.M(7.0f);
        if (top < cn.M(7.0f) || en9Var == null || en9Var.b() != 0) {
            top = M;
        }
        aa4Var.setTranslationY(v82Var.getTranslationY() + ((((getMeasuredHeight() - top) - cn.M(50.0f)) - aa4Var.getMeasuredHeight()) / 2.0f) + top);
        v82Var.setTopGlowOffset(top);
        this.Q1 = top;
        return top;
    }

    @Override // m42
    public int getFirstOffset() {
        return cn.M(56.0f) + getListTopPadding();
    }

    @Override // m42
    public t42 getHeaderSpec() {
        t42 headerSpec = super.getHeaderSpec();
        i82 i82Var = null;
        TextView textView = this.R;
        headerSpec.a = textView != null ? textView.getText() : null;
        ArrayList arrayList = this.q1;
        if (arrayList != null && !arrayList.isEmpty()) {
            i82Var = this.I1;
        }
        headerSpec.b = i82Var;
        this.d.b0(headerSpec, false);
        return headerSpec;
    }

    @Override // m42
    public int getListTopPadding() {
        return this.T.getPaddingTop();
    }

    @Override // m42
    public int getSelectedItemsCount() {
        return W1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return V1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof l17) {
                l17 l17Var = (l17) obj;
                if (!l17Var.b && l17Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof l17) {
                l17 l17Var = (l17) obj;
                if (l17Var.c() && !l17Var.b && l17Var.s == null) {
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
            return ((l17) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [int[], java.io.Serializable] */
    public final void h0() {
        s25 s25Var;
        int i;
        int i2;
        p25 p25Var;
        p25 p25Var2;
        if (this.s1 == null) {
            return;
        }
        if (PhotoViewer.r0().W0() && !MediaController.Q1) {
            cn.h3(this.t1, 500L);
            return;
        }
        r35 r35Var = this.s1;
        rp rpVar = null;
        this.s1 = null;
        p25 p25Var3 = this.o1;
        boolean z = p25Var3 == this.p1;
        l92 l92Var = this.V;
        Object[] P = l92Var.P();
        u52 u52Var = this.U;
        int K0 = u52Var.K0();
        View m = K0 != -1 ? u52Var.m(K0) : null;
        v82 v82Var = this.T;
        if (m != null) {
            i = go9.y(m) - v82Var.getPaddingTop();
            if (K0 < P.length) {
                Object obj = P[K0];
                if ((obj instanceof s25) && (p25Var2 = this.o1) != null) {
                    s25[] s25VarArr = p25Var2.e;
                    if (s25VarArr.length > 0 && obj != s25VarArr[0]) {
                        s25Var = (s25) obj;
                    }
                }
            }
            s25Var = null;
        } else {
            s25Var = null;
            i = 0;
            K0 = -1;
        }
        this.r1 = r35Var;
        Y1.E(r35Var, new zz1((byte) 11));
        p25 p25Var4 = r35Var == null ? null : P0() ? r35Var.e : r35Var.f;
        this.p1 = p25Var4;
        p25 p25Var5 = this.o1;
        y42 y42Var = this.d;
        if (p25Var5 == null || z || (y42Var != null && y42Var.K0)) {
            this.o1 = p25Var4;
        } else {
            p25 d = r35Var.d(p25Var5);
            this.o1 = d != null ? d : this.p1;
            if (d == null) {
                this.R.setText(uo6.M0(2131752162, null));
            }
        }
        this.v1 = false;
        this.W.c();
        boolean z2 = p25Var3 != null && (p25Var = this.o1) != null && p25Var3.a == p25Var.a && p25Var3.b == p25Var.b;
        boolean z3 = v82Var.K && y42Var.isShowing() && y42Var.K1 == this;
        if (z2 && z3) {
            s25[] s25VarArr2 = p25Var3.e;
            s25[] s25VarArr3 = this.o1.e;
            q25 q25Var = new q25();
            q25Var.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= s25VarArr2.length && i4 >= s25VarArr3.length) {
                    break;
                }
                if (i3 < s25VarArr2.length && i4 < s25VarArr3.length) {
                    s25 s25Var2 = s25VarArr2[i3];
                    s25 s25Var3 = s25VarArr3[i4];
                    if (s25Var2 != s25Var3) {
                        int a = s25.a(s25Var2, s25Var3);
                        if (a == 0) {
                            if (!s25Var2.c(s25Var3)) {
                                q25Var.a(2, i4, 1);
                            }
                        } else if (a < 0) {
                            q25Var.a(0, i4, 1);
                            i3++;
                        } else {
                            q25Var.a(1, i4, 1);
                            i4++;
                        }
                    }
                    i3++;
                    i4++;
                } else if (i3 < s25VarArr2.length) {
                    q25Var.a(0, i4, s25VarArr2.length - i3);
                    i3 = s25VarArr2.length;
                } else {
                    q25Var.a(1, i4, s25VarArr3.length - i4);
                    i4 = s25VarArr3.length;
                }
            }
            rpVar = new rp(q25Var.a, q25Var.b, q25Var.c, (int[]) q25Var.e);
        }
        Object[] P2 = l92Var.P();
        if (rpVar == null || rpVar.d + rpVar.e > 300) {
            i2 = 0;
            l92Var.f();
        } else {
            i2 = 0;
            wd8.a(new x82(P, P2), false).c(l92Var);
            l92Var.m(0, l92Var.b());
        }
        if (K0 != -1 && z2 && z3 && !C0()) {
            if (s25Var != null) {
                while (true) {
                    if (i2 >= P2.length) {
                        break;
                    }
                    Object obj2 = P2[i2];
                    if ((obj2 instanceof s25) && ((s25) obj2).d(s25Var)) {
                        K0 = i2;
                        break;
                    }
                    i2++;
                }
            }
            if (K0 < P2.length) {
                u52Var.g1(K0, i);
            }
        }
        this.P.f();
        U0();
    }

    @Override // m42
    public final void i() {
        boolean z = this.C1;
        int i = z ? d7c.Qg : d7c.d5;
        int i2 = d7c.W6;
        z6c z6cVar = this.c;
        this.W.setTextColor(d7c.u0(i2, z6cVar));
        int i3 = d7c.u5;
        v82 v82Var = this.T;
        f8c.H(v82Var, i3, z6cVar);
        v82Var.N(0);
        f8c.X(this.R, i, z6cVar);
        int u0 = d7c.u0(z ? d7c.Qg : d7c.y8, z6cVar);
        a92 a92Var = this.Q;
        a92Var.O(u0, false);
        a92Var.O(d7c.u0(z ? d7c.Qg : d7c.y8, z6cVar), true);
        a92Var.I(d7c.u0(z ? d7c.Sg : d7c.A8, z6cVar));
        d7c.B1(d7c.u0(i, z6cVar), this.S);
        int i4 = this.d.i4;
        int childCount = v82Var.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = v82Var.getChildAt(i5);
            if (childAt instanceof yn8) {
                ((yn8) childAt).setUnderColor(i4);
            }
        }
    }

    @Override // m42
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.W);
    }

    public final void k0(boolean z) {
        l92 l92Var;
        y42 y42Var = this.d;
        boolean z2 = y42Var.Z0;
        org.telegram.ui.ActionBar.e eVar = y42Var.n1;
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
        if (xwa.t0) {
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
                if (z || xwa.L0) {
                    CameraController.getInstance().initCamera(null);
                }
                z5 = CameraController.getInstance().isCameraInitied();
                this.i1 = z5;
            }
        } else {
            this.i1 = false;
        }
        if ((z3 != z5 || z4 != this.j1) && (l92Var = this.V) != null) {
            l92Var.f();
        }
        if (y42Var.Z0 || !y42Var.isShowing() || !this.i1 || y42Var.f.b == 0 || this.q0) {
            return;
        }
        R0();
    }

    public final void l0() {
        vo9 N;
        float[] fArr;
        if (PhotoViewer.D0() && PhotoViewer.r0().r5 != null && PhotoViewer.r0().r5.c0) {
            return;
        }
        g92 g92Var = this.h0;
        if (g92Var != null) {
            g92Var.invalidateOutline();
        }
        int i = this.a1 - 1;
        v82 v82Var = this.T;
        vo9 N2 = v82Var.N(i);
        if (N2 != null) {
            N2.a.invalidateOutline();
        }
        if ((!this.V.d || !this.i1 || this.o1 != this.p1) && (N = v82Var.N(0)) != null) {
            N.a.invalidateOutline();
        }
        g92 g92Var2 = this.h0;
        if (g92Var2 != null) {
            g92Var2.invalidate();
        }
        y42 y42Var = this.d;
        e92 e92Var = this.j0;
        if (e92Var != null) {
            ((ViewGroup.MarginLayoutParams) e92Var.getLayoutParams()).topMargin = cn.M(2.0f) + y42Var.W.c;
        }
        if (this.i1) {
            int childCount = v82Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.m0;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = v82Var.getChildAt(i2);
                if (!(childAt instanceof sn8)) {
                    i2++;
                } else if (childAt.isAttachedToWindow()) {
                    float y = getY() + v82Var.getY() + childAt.getY();
                    float y2 = y42Var.d.getY() + y;
                    float x = (y42Var.d.getX() + (getX() + (v82Var.getX() + childAt.getX()))) - y42Var.W.b;
                    y42Var.S();
                    p00 p00Var = y42Var.i3;
                    float f = p00Var.F > 0.0f ? p00Var.E : p00Var.u;
                    ne1 ne1Var = y42Var.J4;
                    if (ne1Var != null && ne1Var.g()) {
                        f = Math.max(f, y42Var.J4.e() + y42Var.J4.getY());
                    }
                    float f2 = y < f ? f - y : 0.0f;
                    if (f2 != this.o0) {
                        this.o0 = f2;
                        g92 g92Var3 = this.h0;
                        if (g92Var3 != null) {
                            g92Var3.invalidateOutline();
                            this.h0.invalidate();
                        }
                    }
                    float f3 = p00Var.H > 0.0f ? p00Var.G : p00Var.e;
                    ne1 ne1Var2 = y42Var.J4;
                    if (ne1Var2 != null) {
                        f3 -= ne1Var2.d() - cn.M(6.0f);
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
                g92 g92Var4 = this.h0;
                if (g92Var4 != null) {
                    g92Var4.invalidateOutline();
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
                if (!(obj instanceof l17)) {
                    break;
                }
                e0((l17) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean n0(l17 l17Var) {
        boolean z = this.L0;
        z6c z6cVar = this.c;
        y42 y42Var = this.d;
        if (z || !l17Var.b) {
            if (this.M0 || l17Var.b) {
                return false;
            }
            if (!y42Var.K()) {
                bxb.v(null, 2131749201, new b61(y42Var.B2, z6cVar), null);
                return true;
            }
        } else if (!y42Var.K()) {
            bxb.v(null, 2131749197, new b61(y42Var.B2, z6cVar), null);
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
            l92 l92Var = this.V;
            if (l92Var != null) {
                l92Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        l0();
    }

    public final void p0() {
        String M0 = uo6.M0(2131751077, null);
        c8 c8Var = this.w1;
        c8Var.setText(M0);
        c8Var.setAnimatedIcon(R.raw.photo_spoiler);
        this.d.t2.S(1);
        HashMap hashMap = V1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((l17) ((Map.Entry) it.next()).getValue()).e();
            }
            hashMap.clear();
            W1.clear();
        }
        ArrayList arrayList = U1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                l17 l17Var = (l17) arrayList.get(i);
                new File(l17Var.I).delete();
                if (l17Var.h != null) {
                    new File(l17Var.h).delete();
                }
                if (l17Var.c != null) {
                    new File(l17Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.V.f();
        this.P.f();
    }

    public final void q0(boolean z) {
        g92 g92Var;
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
        cn.m3(this.d, ((double) cn.B(d7c.u0(d7c.U6, this.c))) > 0.721d);
        TextView textView = this.E0;
        v82 v82Var = this.N;
        me meVar = this.y0;
        v82 v82Var2 = this.T;
        ImageView[] imageViewArr = this.k0;
        lqd lqdVar = this.A0;
        if (z) {
            this.L1 = this.h0.getTranslationY();
            this.s0 = true;
            if (v82Var2 != null) {
                v82Var2.invalidate();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(meVar, (Property<me, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(lqdVar, (Property<lqd, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(v82Var, (Property<v82, Float>) property, 0.0f));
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
            animatorSet.setInterpolator(k93.f);
            animatorSet.addListener(new u82(this, (byte) 3));
            animatorSet.start();
        } else {
            this.K1 = false;
            setAlertKeepScreenOn(false);
            setCameraOpenProgress(0.0f);
            iArr[0] = 0;
            setCameraOpenProgress(0.0f);
            meVar.setAlpha(0.0f);
            meVar.setVisibility(8);
            lqdVar.setAlpha(0.0f);
            lqdVar.setTag(null);
            lqdVar.setVisibility(8);
            v82Var.setAlpha(0.0f);
            textView.setAlpha(0.0f);
            v82Var.setVisibility(8);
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
            g92 g92Var2 = this.h0;
            if (g92Var2 != null) {
                g92Var2.setFpsLimit(30);
                this.h0.setSystemUiVisibility(1024);
            }
            if (v82Var2 != null) {
                v82Var2.invalidate();
            }
        }
        g92 g92Var3 = this.h0;
        if (g92Var3 != null) {
            g92Var3.setImportantForAccessibility(0);
        }
        v82Var2.setImportantForAccessibility(0);
        if (ml6.e(360928) || (g92Var = this.h0) == null) {
            return;
        }
        g92Var.showTexture(false, z);
    }

    @Override // m42
    public final int r() {
        return 1;
    }

    public final float r0() {
        if (!C0()) {
            return this.a1 >= 5 ? 0.85f : 1.0f;
        }
        ei5 ei5Var = this.d1.c;
        return cn.V1(ei5Var.v >= 5 ? 0.85f : 1.0f, ei5Var.w >= 5 ? 0.85f : 1.0f, ei5Var.G);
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
        y42 y42Var = this.d;
        y42Var.getClass();
        l00 l00Var = y42Var.b;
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
        g92 g92Var = this.h0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            g92Var.getTextureView().setScaleX(f10);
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
            g92Var.getTextureView().setScaleX(1.0f);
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
                l17 l17Var = (l17) ((Map.Entry) it.next()).getValue();
                l17Var.N = j;
                l17Var.M = j > 0;
                l17Var.R = false;
            }
        }
        O(getSelectedItemsCount());
        if (m0(false)) {
            Z0();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        y42 y42Var = this.d;
        if (y42Var.H == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            v82 v82Var = this.T;
            int childCount = v82Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = v82Var.getChildAt(i);
                if (childAt instanceof yn8) {
                    ((yn8) childAt).setMarkPulse(1.0f + f2);
                }
            }
        }
        super.setTranslationY(f);
        y42Var.d.invalidate();
        invalidate();
    }

    @Override // m42
    public final void t() {
        l0();
        invalidate();
    }

    public final float t0(View view) {
        y42 y42Var = this.d;
        p00 p00Var = y42Var.i3;
        return cn.V1(y42Var.d.getY() + (p00Var.H > 0.0f ? p00Var.G : p00Var.e), y42Var.b.getHeight(), this.t0) - view.getY();
    }

    @Override // m42
    public final void u() {
        l0();
        g92 g92Var = this.h0;
        if (g92Var != null) {
            g92Var.invalidateOutline();
            this.h0.invalidate();
        }
        invalidate();
    }

    @Override // m42
    public final boolean v(MotionEvent motionEvent) {
        g92 g92Var;
        if (!this.s0) {
            if (this.q0 && motionEvent != null) {
                boolean z = this.V0;
                lqd lqdVar = this.A0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.T0;
                    lqdVar.getHitRect(rect);
                    if (lqdVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    v82 v82Var = this.N;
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
                                    lqdVar.b(false, f);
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
                            } else if (this.X0 && (g92Var = this.h0) != null) {
                                g92Var.setTranslationY(g92Var.getTranslationY() + f3);
                                this.U0 = y;
                                lqdVar.setTag(null);
                                Runnable runnable = this.C0;
                                if (runnable != null) {
                                    cn.r(runnable);
                                    this.C0 = null;
                                }
                                if (meVar.getTag() == null) {
                                    meVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(meVar, (Property<me, Float>) property, 0.0f), ObjectAnimator.ofFloat(lqdVar, (Property<lqd, Float>) property, 0.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(v82Var, (Property<v82, Float>) property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(k93.f);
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
                            g92 g92Var2 = this.h0;
                            if (g92Var2 != null) {
                                if (Math.abs(g92Var2.getTranslationY()) > this.h0.getMeasuredHeight() / 6.0f) {
                                    q0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<g92, Float>) View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(meVar, (Property<me, Float>) property, 1.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(v82Var, (Property<v82, Float>) property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.x0);
                                animatorSet2.start();
                                meVar.setTag(null);
                                return true;
                            }
                        } else {
                            g92 g92Var3 = this.h0;
                            if (g92Var3 != null && !this.S0) {
                                g92Var3.getLocationOnScreen(this.n0);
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
        y42 y42Var = this.d;
        p00 p00Var = y42Var.i3;
        return cn.V1(y42Var.d.getY() + (p00Var.F > 0.0f ? p00Var.E : p00Var.u), 0.0f, this.t0) - view.getY();
    }

    public final yn8 w0(int i) {
        v82 v82Var = this.T;
        int childCount = v82Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = v82Var.getChildAt(i2);
            if (childAt.getTop() < v82Var.getMeasuredHeight() - this.d.h0() && (childAt instanceof yn8)) {
                yn8 yn8Var = (yn8) childAt;
                if (yn8Var.getImageView().getTag() != null && ((Integer) yn8Var.getImageView().getTag()).intValue() == i) {
                    return yn8Var;
                }
            }
        }
        return null;
    }

    @Override // m42
    public final void x() {
        v28.e().n(this, v28.u4);
        v35.a().c(this.u1);
        cn.r(this.t1);
        this.s1 = null;
    }

    public final l17 x0(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = U1;
        int size = arrayList.size();
        if (i < size) {
            return (l17) arrayList.get(i);
        }
        int i2 = i - size;
        p25 p25Var = this.o1;
        if (p25Var == null) {
            return null;
        }
        s25[] s25VarArr = p25Var.e;
        if (i2 < s25VarArr.length) {
            return Y1.B(s25VarArr[i2]);
        }
        return null;
    }

    @Override // m42
    public final boolean y() {
        if (this.s0) {
            return true;
        }
        if (this.q0) {
            q0(true);
            return true;
        }
        ci5 ci5Var = this.d1;
        if (ci5Var != null) {
            ci5Var.c();
        }
        A0(true);
        return false;
    }

    public final int y0(int i, int i2, int i3) {
        int s0;
        if (this.k1) {
            s0 = cn.M(400.0f);
        } else {
            l92 l92Var = this.V;
            int b = l92Var.b() - 1;
            if (this.K0 && !this.k1 && l92Var.e && !this.j1) {
                int i4 = l92Var.s;
                b = i4 + (i4 <= i ? 0 : 1);
            }
            s0 = (s0(i) + i2) * ((int) Math.ceil(b / i));
        }
        boolean z = this.r;
        y42 y42Var = this.d;
        return Math.max(0, (((i3 - (z ? 0 : y42Var.W.c)) - this.f) - (cn.M(6.0f) + y42Var.N0())) - s0);
    }

    @Override // m42
    public final void z(int i) {
        A0((i == 0 || i == 2) ? false : true);
    }
}
