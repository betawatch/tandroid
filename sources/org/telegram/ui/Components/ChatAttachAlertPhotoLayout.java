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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class ChatAttachAlertPhotoLayout extends k22 implements as7 {
    public static boolean J1;
    public static final ArrayList K1 = new ArrayList();
    public static final HashMap L1 = new HashMap();
    public static final ArrayList M1 = new ArrayList();
    public static int N1 = -1;
    public static final xw4 O1 = new xw4((byte) 0);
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
    public final s62 K;
    public boolean K0;
    public final ls L;
    public boolean L0;
    public final h72 M;
    public float M0;
    public final x62 N;
    public float N0;
    public final TextView O;
    public boolean O0;
    public final Drawable P;
    public boolean P0;
    public final s62 Q;
    public final Rect Q0;
    public final xr0 R;
    public float R0;
    public final h72 S;
    public boolean S0;
    public final e54 T;
    public boolean T0;
    public final td9 U;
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
    public c72 e0;
    public int e1;
    public final d72 f0;
    public bw4 f1;
    public final a72 g0;
    public bw4 g1;
    public final ImageView[] h0;
    public ArrayList h1;
    public boolean i0;
    public ex4 i1;
    public final float[] j0;
    public ex4 j1;
    public final int[] k0;
    public final f62 k1;
    public float l0;
    public final e72 l1;
    public float m0;
    public boolean m1;
    public boolean n0;
    public final a8 n1;
    public boolean o0;
    public final a8 o1;
    public boolean p0;
    public final a8 p1;
    public float q0;
    public final a8 q1;
    public final int[] r0;
    public final a8 r1;
    public int s0;
    public final u97 s1;
    public p62 t0;
    public final boolean t1;
    public final DecelerateInterpolator u0;
    public final bo u1;
    public final gd v0;
    public boolean v1;
    public final ShutterButton w0;
    public final v62 w1;
    public final jad x0;
    public final ih x1;
    public AnimatorSet y0;
    public ls6 y1;
    public Runnable z0;
    public final f62 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatAttachAlertPhotoLayout(w22 w22Var, Context context, boolean z, boolean z2, stb stbVar) {
        super(w22Var, stbVar, context);
        this.h0 = new ImageView[2];
        this.j0 = new float[2];
        this.k0 = new int[2];
        byte b = 5;
        this.r0 = new int[5];
        this.u0 = new DecelerateInterpolator(1.5f);
        this.A0 = null;
        this.Q0 = new Rect();
        int M = ol.M(80.0f);
        this.W0 = M;
        this.X0 = M;
        byte b2 = 3;
        this.Y0 = (byte) 3;
        this.k1 = new f62(this, (byte) 4);
        e72 e72Var = new e72(this);
        this.l1 = e72Var;
        final byte b3 = 1;
        this.m1 = true;
        this.u1 = new bo((int[]) null);
        this.w1 = new v62(this);
        this.z1 = new f62(this, b);
        this.t1 = z;
        this.J = z2;
        ArrayList arrayList = ix4.a().c;
        if (!arrayList.contains(e72Var)) {
            arrayList.add(e72Var);
        }
        es7.e().b(this, es7.o4);
        ty tyVar = w22Var.b;
        w22 w22Var2 = this.d;
        byte b4 = 0;
        this.v1 = w22Var2.Z1 != 0;
        x62 x62Var = new x62(this, context, w22Var2.g2.w(), stbVar, (byte) 0);
        this.N = x62Var;
        x62Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = xtb.j5;
        vub.X(textView, i, stbVar);
        textView.setText(pf6.M0(2131752195, null));
        textView.setTypeface(ol.o());
        Drawable e = z00.e(context, R.drawable.ic_arrow_drop_down);
        this.P = e;
        vub.x(this, e, i, stbVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, ol.M(10.0f), 0);
        x62Var.addView(textView, tye.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.E(true);
        j0(false);
        u97 u97Var = new u97(context, R.raw.position_below, pf6.M0(2131752533, null), R.raw.position_above, pf6.M0(2131752532, null), stbVar);
        this.s1 = u97Var;
        u97Var.a(!this.d.h1, false);
        this.r1 = this.d.q2.e(7, R.drawable.msg_view_file, pf6.M0(2131753942, null));
        this.d.q2.a(5);
        this.d.q2.e(4, R.drawable.msg_openin, pf6.M0(2131747510, null));
        this.o1 = this.d.q2.e(1, R.drawable.msg_filehq, pf6.M0(2131745300, null));
        this.d.q2.e(0, R.drawable.msg_ungroup, pf6.M0(2131745299, null));
        this.d.q2.a(6);
        this.n1 = this.d.q2.e(3, R.drawable.msg_spoiler, pf6.M0(2131751111, null));
        this.p1 = this.d.q2.e(2, R.drawable.menu_quality_hd, pf6.M0(2131745336, null));
        r7 r7Var = this.d.q2;
        r7Var.q();
        u97Var.setMinimumWidth(ol.M(196.0f));
        u97Var.setTag(8);
        r7Var.b.addView(u97Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) u97Var.getLayoutParams();
        if (pf6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = ol.M(48.0f);
        u97Var.setLayoutParams(layoutParams);
        u97Var.setOnClickListener(new s6(r7Var, b2));
        this.q1 = this.d.q2.e(9, R.drawable.menu_feature_paid, pf6.M0(2131747444, null));
        this.d.q2.setFitSubItems(true);
        s62 s62Var = new s62(this, context, stbVar, b3);
        this.Q = s62Var;
        s62Var.setFastScrollEnabled(1);
        s62Var.setFastScrollVisible(true);
        s62Var.getFastScroll().setAlpha(0.0f);
        s62Var.getFastScroll().a = false;
        s62Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        s62Var.getFastScroll().setClipToOutline(true);
        s62Var.getFastScroll().i0 = this.d.N0();
        h72 h72Var = new h72(this, context, z2);
        this.S = h72Var;
        s62Var.setAdapter(h72Var);
        gd9 b5 = s62Var.getRecycledViewPool().b(0);
        b5.b = (byte) 64;
        ArrayList arrayList2 = b5.a;
        while (arrayList2.size() > 64) {
            jg4.v(1, arrayList2);
        }
        this.Q.i(new f72(this));
        s62 s62Var2 = this.Q;
        d72 d72Var = new d72(this, s62Var2);
        this.f0 = d72Var;
        s62Var2.i(d72Var);
        h72 h72Var2 = this.S;
        for (int i2 = 0; i2 < 8; i2++) {
            h72Var2.h.add(h72Var2.L());
        }
        h72Var2.getClass();
        this.Q.setClipToPadding(false);
        this.Q.setItemAnimator(null);
        this.Q.setLayoutAnimation(null);
        this.Q.setVerticalScrollBarEnabled(false);
        vub.H(this.Q, xtb.A5, stbVar);
        addView(this.Q, tye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.Q.setOnScrollListener(new y62(this, b4));
        byte b6 = 2;
        xr0 xr0Var = new xr0(this, this.W0, b6);
        this.R = xr0Var;
        xr0Var.O = new as1(this, b6);
        this.Q.setLayoutManager(xr0Var);
        s62 s62Var3 = this.Q;
        ih ihVar = new ih(this, z2, stbVar, b);
        this.x1 = ihVar;
        s62Var3.setOnItemClickListener(ihVar);
        this.Q.setOnItemLongClickListener(new g62(this, b6));
        td9 td9Var = new td9(new if9(this, (byte) 18));
        this.U = td9Var;
        this.Q.F.add(td9Var);
        setBlur3Capture(this.Q);
        this.n = true;
        e54 e54Var = new e54(context, stbVar);
        this.T = e54Var;
        e54Var.setText(pf6.M0(2131747898, null));
        e54Var.setOnTouchListener(null);
        e54Var.setTextSize(16);
        addView(e54Var, tye.c(-2.0f, -1));
        if (this.m1) {
            e54Var.b();
        } else {
            e54Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        a72 a72Var = new a72(context, paint);
        this.g0 = a72Var;
        ol.U3(a72Var, false, 1.0f, true, false);
        a72Var.setBackgroundResource(R.drawable.system);
        a72Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        a72Var.setTextSize(1, 15.0f);
        a72Var.setTypeface(ol.o());
        a72Var.setAlpha(0.0f);
        a72Var.setTextColor(-1);
        a72Var.setPadding(ol.M(24.0f), ol.M(5.0f), ol.M(10.0f), ol.M(5.0f));
        tyVar.addView(a72Var, tye.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        gd gdVar = new gd((byte) 11, context, (Object) this);
        this.v0 = gdVar;
        gdVar.setVisibility(8);
        gdVar.setAlpha(0.0f);
        tyVar.addView(gdVar, tye.e(-1, es7.J1, 83));
        TextView textView2 = new TextView(context);
        this.B0 = textView2;
        textView2.setBackgroundResource(R.drawable.photos_rounded);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(ol.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.photos_arrow, 0);
        textView2.setCompoundDrawablePadding(ol.M(4.0f));
        textView2.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        tyVar.addView(textView2, tye.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: e62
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
                        boolean z3 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (c72Var = chatAttachAlertPhotoLayout.e0) != null && c72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, ol.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, -ol.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(j63.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView));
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
                        if (!chatAttachAlertPhotoLayout.E0 && (c72Var2 = chatAttachAlertPhotoLayout.e0) != null && c72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new r62(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        jad jadVar = new jad(context);
        this.x0 = jadVar;
        jadVar.setVisibility(8);
        jadVar.setAlpha(0.0f);
        tyVar.addView(jadVar, tye.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        jadVar.setDelegate(new g62(this, (byte) 3));
        ShutterButton shutterButton = new ShutterButton(context);
        shutterButton.b = new DecelerateInterpolator();
        shutterButton.x = new ppa(shutterButton, b3);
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
        shutterButton.f = iqa.a;
        this.w0 = shutterButton;
        gdVar.addView(shutterButton, tye.e(84, 84, 17));
        shutterButton.setDelegate(new q62(this, stbVar, tyVar));
        shutterButton.setFocusable(true);
        shutterButton.setContentDescription(pf6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        gdVar.addView(imageView, tye.e(48, 48, 21));
        final byte b7 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: e62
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
                        boolean z3 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (c72Var = chatAttachAlertPhotoLayout.e0) != null && c72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, ol.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, -ol.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(j63.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView2));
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
                        if (!chatAttachAlertPhotoLayout.E0 && (c72Var2 = chatAttachAlertPhotoLayout.e0) != null && c72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new r62(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setContentDescription(pf6.M0(2131754747, null));
        int i3 = 0;
        while (i3 < b7) {
            this.h0[i3] = new ImageView(context);
            this.h0[i3].setScaleType(ImageView.ScaleType.CENTER);
            this.h0[i3].setVisibility(4);
            this.v0.addView(this.h0[i3], tye.e(48, 48, 51));
            ImageView imageView2 = this.h0[i3];
            final Object[] objArr = null == true ? 1 : 0;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: e62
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
                            boolean z3 = ChatAttachAlertPhotoLayout.J1;
                            if (!chatAttachAlertPhotoLayout.i0 && (c72Var = chatAttachAlertPhotoLayout.e0) != null && c72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, ol.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property, -ol.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(j63.f);
                                    animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView22));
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
                            if (!chatAttachAlertPhotoLayout.E0 && (c72Var2 = chatAttachAlertPhotoLayout.e0) != null && c72Var2.isInited()) {
                                chatAttachAlertPhotoLayout.o0 = false;
                                chatAttachAlertPhotoLayout.e0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new r62(chatAttachAlertPhotoLayout, b8));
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
        textView3.setText(pf6.M0(2131743909, null));
        textView3.setShadowLayer(ol.M(3.33333f), 0.0f, ol.M(0.666f), 1275068416);
        textView3.setPadding(ol.M(6.0f), 0, ol.M(6.0f), 0);
        this.v0.addView(textView3, tye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        s62 s62Var4 = new s62(this, context, stbVar, null == true ? 1 : 0);
        this.K = s62Var4;
        s62Var4.setVerticalScrollBarEnabled(true);
        h72 h72Var3 = new h72(this, context, false);
        this.M = h72Var3;
        s62Var4.setAdapter(h72Var3);
        for (int i4 = 0; i4 < 8; i4++) {
            h72Var3.h.add(h72Var3.L());
        }
        s62Var4.setClipToPadding(false);
        s62Var4.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        s62Var4.setItemAnimator(null);
        s62Var4.setLayoutAnimation(null);
        s62Var4.setOverScrollMode(2);
        s62Var4.setVisibility(4);
        s62Var4.setAlpha(0.0f);
        tyVar.addView(s62Var4, tye.c(80.0f, -1));
        ls lsVar = new ls((byte) 3, null == true ? 1 : 0, null == true ? 1 : 0);
        this.L = lsVar;
        s62Var4.setLayoutManager(lsVar);
        s62Var4.setOnItemClickListener(new m5((byte) 2));
    }

    public static void H0(ImageView imageView, String str) {
        str.getClass();
        switch (str) {
            case "on":
                imageView.setImageResource(R.drawable.flash_on);
                imageView.setContentDescription(pf6.M0(2131754909, null));
                break;
            case "off":
                imageView.setImageResource(R.drawable.flash_off);
                imageView.setContentDescription(pf6.M0(2131754910, null));
                break;
            case "auto":
                imageView.setImageResource(R.drawable.flash_auto);
                imageView.setContentDescription(pf6.M0(2131754911, null));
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
            if (entry.getValue() instanceof ls6) {
                ls6 ls6Var = (ls6) entry.getValue();
                if (ls6Var.d() && ls6Var.i()) {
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
            if (!TextUtils.isEmpty(obj instanceof ls6 ? ((ls6) obj).a : obj instanceof ps6 ? ((ps6) obj).I : null)) {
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
            if ((entry.getValue() instanceof ls6) && ((ls6) entry.getValue()).d()) {
                return true;
            }
        }
        return false;
    }

    public static void x0() {
        if (ix4.a().d == null) {
            MediaController.Q();
        }
    }

    @Override // k22
    public final void A() {
        c72 c72Var = this.e0;
        if (c72Var != null) {
            c72Var.setVisibility(8);
        }
        for (Map.Entry entry : L1.entrySet()) {
            if (entry.getValue() instanceof ls6) {
                ((ls6) entry.getValue()).getClass();
            }
        }
        this.S.f();
    }

    public final void A0(boolean z) {
        c72 c72Var;
        c72 c72Var2 = this.e0;
        if (c72Var2 == null || this.d0 != null) {
            return;
        }
        w22 w22Var = this.d;
        if (w22Var.N) {
            return;
        }
        c72Var2.initTexture();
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
        s62 s62Var = this.K;
        if (isEmpty) {
            textView2.setVisibility(4);
            s62Var.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            s62Var.setVisibility(0);
        }
        if (w22Var.j0().w && isFocusable()) {
            w22Var.j0().l();
        }
        jad jadVar = this.x0;
        jadVar.setVisibility(0);
        jadVar.setAlpha(0.0f);
        gd gdVar = this.v0;
        gdVar.setVisibility(0);
        gdVar.setTag(null);
        int[] iArr = this.r0;
        iArr[0] = 0;
        int i2 = this.W0;
        iArr[1] = i2;
        int M = ol.M(2.0f) + (i2 << 1);
        byte b = 2;
        iArr[2] = M;
        this.C1 = 0.0f;
        this.B1 = true;
        c72 c72Var3 = this.e0;
        if (c72Var3 != null) {
            c72Var3.setFpsLimit(-1);
        }
        w22Var.j(this);
        ol.j3(w22Var, false);
        setAlertKeepScreenOn(true);
        s62 s62Var2 = this.Q;
        ImageView[] imageViewArr = this.h0;
        if (z) {
            setCameraOpenProgress(0.0f);
            this.p0 = true;
            if (s62Var2 != null) {
                s62Var2.invalidate();
            }
            this.u1.d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(gdVar, (Property<gd, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(s62Var, (Property<s62, Float>) property, 1.0f));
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
            animatorSet.setInterpolator(j63.f);
            animatorSet.addListener(new r62(this, b));
            animatorSet.start();
        } else {
            setCameraOpenProgress(1.0f);
            gdVar.setAlpha(1.0f);
            textView2.setAlpha(1.0f);
            s62Var.setAlpha(1.0f);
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
            w22Var.d3.b0();
            c72 c72Var4 = this.e0;
            if (c72Var4 != null) {
                c72Var4.setSystemUiVisibility(1028);
            }
        }
        this.n0 = true;
        d72 d72Var = this.f0;
        if (d72Var != null) {
            d72Var.e = -1;
        }
        c72 c72Var5 = this.e0;
        if (c72Var5 != null) {
            c72Var5.setImportantForAccessibility(2);
        }
        s62Var2.setImportantForAccessibility(4);
        s62Var2.invalidate();
        if (gc6.e(360928) || (c72Var = this.e0) == null || !c72Var.isInited()) {
            return;
        }
        this.e0.showTexture(true, z);
    }

    @Override // k22
    public final void B() {
        this.c0 = true;
        byte b = 0;
        boolean z = ((this.d.I1 instanceof p72) || this.n0) ? false : true;
        if (!z) {
            s62 s62Var = this.Q;
            int childCount = s62Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                if (s62Var.getChildAt(i) instanceof xc8) {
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
        ViewPropertyAnimator withEndAction = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63.j).withEndAction(new f62(this, b));
        this.H1 = withEndAction;
        withEndAction.start();
        if (!z) {
            D0();
            return;
        }
        c72 c72Var = this.e0;
        v0(true);
        if (c72Var != null) {
            c72Var.setVisibility(4);
        }
    }

    public final void B0() {
        if (mka.u0) {
            A0(true);
            return;
        }
        w22 w22Var = this.d;
        q22 q22Var = w22Var.d3;
        if (q22Var != null) {
            q22Var.t0(0, false, true, 0, 0, 0L, w22Var.w0(), false, 0L);
        }
    }

    @Override // k22
    public final void C(float f) {
        c72 c72Var = this.e0;
        if (c72Var != null) {
            c72Var.setAlpha(f);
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

    public final void C0(ls6 ls6Var, boolean z, boolean z2) {
        int i;
        bw1 bw1Var;
        bw1 bw1Var2;
        int i2;
        List<Object> list;
        ArrayList arrayList = K1;
        w22 w22Var = this.d;
        if (ls6Var != null) {
            int i3 = ls6Var.C;
            arrayList.add(ls6Var);
            L1.put(Integer.valueOf(i3), ls6Var);
            M1.add(Integer.valueOf(i3));
            w22Var.m1(0);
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
        org.telegram.ui.ActionBar.e eVar = w22Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = w22Var.k1;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        if (eVar != null) {
            PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.c);
            PhotoViewer.r0().U1(w22Var);
            PhotoViewer r0 = PhotoViewer.r0();
            int i4 = w22Var.W2;
            boolean z3 = w22Var.X2;
            r0.h = i4;
            r0.n = z3;
            if (w22Var.G0 && w22Var.H0) {
                bw1Var = (bw1) eVar2;
                i = 11;
            } else {
                if (w22Var.Z1 != 0) {
                    i = 1;
                } else if (eVar2 instanceof bw1) {
                    bw1Var = (bw1) eVar2;
                    i = 2;
                } else {
                    i = 5;
                }
                bw1Var = null;
            }
            boolean z4 = w22Var.I0;
            if (z4) {
                i = 13;
                bw1Var2 = null;
            } else {
                bw1Var2 = bw1Var;
            }
            int i5 = i;
            if (w22Var.Z1 != 0 || z4) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(ls6Var);
                i2 = 0;
                list = arrayList2;
            } else {
                List<Object> allPhotosArray = getAllPhotosArray();
                i2 = arrayList.size() - 1;
                list = allPhotosArray;
            }
            List<Object> list2 = list;
            rr5 rr5Var = w22Var.R0;
            if (rr5Var != null && ls6Var != null) {
                rr5Var.e = ls6Var.b;
            }
            PhotoViewer.r0().o1(list2, i2, i5, false, new t62(this, z), bw1Var2);
            PhotoViewer.r0().G1(w22Var.R0);
            if (w22Var.H0) {
                PhotoViewer.r0().V(null, null, false, w22Var.K0);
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
            ve4.g(e, true);
        }
    }

    public final void E0() {
        if (this.d.W0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.h0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(j63.f).start();
        }
        ViewPropertyAnimator duration = this.D0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        j63 j63Var = j63.f;
        duration.setInterpolator(j63Var).start();
        this.C0.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63Var).start();
        ol.S3(this.g0, false);
        ol.r(this.t0);
        this.t0 = null;
        ol.L3(ol.X(getContext()));
    }

    public final void F0() {
        try {
            j0(false);
            if (this.e0 != null) {
                CameraController.getInstance().startPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            ve4.g(e, true);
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

    @Override // k22
    public final void I(boolean z) {
        k0();
        c72 c72Var = this.e0;
        if (c72Var != null) {
            c72Var.invalidateOutline();
            this.e0.invalidate();
        }
    }

    public final void I0(int i, final boolean z) {
        PhotoViewer r0 = PhotoViewer.r0();
        if (i == -1) {
            i = r0.O4;
        }
        AbstractList abstractList = r0.g7;
        if (abstractList == null || abstractList.isEmpty() || i >= abstractList.size() || !(abstractList.get(i) instanceof ls6) || !((ls6) abstractList.get(i)).M) {
            return;
        }
        final ls6 ls6Var = (ls6) abstractList.get(i);
        this.Q.N(new lv2() { // from class: m62
            @Override // lv2
            public final void accept(Object obj) {
                View view = (View) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof dd8) {
                    dd8 dd8Var = (dd8) view;
                    if (dd8Var.getPhotoEntry() == ls6Var) {
                        dd8Var.d(z, Float.valueOf(250.0f));
                        dd8Var.g(ChatAttachAlertPhotoLayout.this.getStarsPrice(), ChatAttachAlertPhotoLayout.L1.size() > 1);
                    }
                }
            }
        });
    }

    @Override // k22
    public final void J(int i) {
        TLRPC.Chat h0;
        boolean z;
        boolean z2;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        w22 w22Var = this.d;
        if (i == 8) {
            w22Var.T0(!w22Var.h1, true);
            this.s1.a(!w22Var.h1, true);
            bra braVar = w22Var.h2;
            if (braVar != null) {
                braVar.v(true);
            }
            r7 r7Var = w22Var.q2;
            if (r7Var != null) {
                r7Var.p();
                return;
            }
            return;
        }
        if ((i == 0 || i == 1) && w22Var.W2 > 0 && M1.size() > 1 && (h0 = w22Var.h0()) != null && !ne2.N(h0) && h0.slowmode_enabled) {
            qj.L(getContext(), pf6.M0(2131745025, null), pf6.M0(2131745017, null), null, null, this.c).o();
            return;
        }
        stb stbVar = this.c;
        HashMap hashMap = L1;
        final byte b = 0;
        if (i == 0) {
            t87 t87Var = w22Var.L2;
            org.telegram.ui.ActionBar.e eVar = w22Var.k1;
            if (t87Var == null && (eVar instanceof bw1) && ((bw1) eVar).W7()) {
                qj.I(getContext(), ((bw1) eVar).a(), new g62(this, b), stbVar);
                return;
            } else {
                qj.X(w22Var.N2, w22Var.k0(), w22Var.f0() + hashMap.size(), new qic(this) { // from class: h62
                    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                    {
                        this.b = this;
                    }

                    @Override // qic
                    public final void a(Object obj) {
                        byte b2 = b;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                        Long l = (Long) obj;
                        switch (b2) {
                            case 0:
                                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                                w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                                w22Var2.B();
                                w22Var2.d3.t0(7, false, true, 0, 0, 0L, w22Var2.w0(), false, l.longValue());
                                break;
                            default:
                                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                                w22 w22Var3 = chatAttachAlertPhotoLayout.d;
                                w22Var3.B();
                                w22Var3.d3.t0(4, true, true, 0, 0, 0L, w22Var3.w0(), false, l.longValue());
                                break;
                        }
                    }
                });
                return;
            }
        }
        if (i == 1) {
            t87 t87Var2 = w22Var.L2;
            org.telegram.ui.ActionBar.e eVar2 = w22Var.k1;
            if (t87Var2 == null && (eVar2 instanceof bw1) && ((bw1) eVar2).W7()) {
                qj.I(getContext(), ((bw1) eVar2).a(), new g62(this, c4 == true ? 1 : 0), stbVar);
                return;
            }
            int i2 = w22Var.N2;
            long k0 = w22Var.k0();
            int f0 = w22Var.f0() + hashMap.size();
            final char c5 = c3 == true ? 1 : 0;
            qj.X(i2, k0, f0, new qic(this) { // from class: h62
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // qic
                public final void a(Object obj) {
                    byte b2 = c5;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    Long l = (Long) obj;
                    switch (b2) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.J1;
                            w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                            w22Var2.B();
                            w22Var2.d3.t0(7, false, true, 0, 0, 0L, w22Var2.w0(), false, l.longValue());
                            break;
                        default:
                            boolean z4 = ChatAttachAlertPhotoLayout.J1;
                            w22 w22Var3 = chatAttachAlertPhotoLayout.d;
                            w22Var3.B();
                            w22Var3.d3.t0(4, true, true, 0, 0, 0L, w22Var3.w0(), false, l.longValue());
                            break;
                    }
                }
            });
            return;
        }
        h72 h72Var = this.S;
        s62 s62Var = this.Q;
        if (i == 3) {
            p72 p72Var = w22Var.w1;
            if (p72Var != null) {
                p72Var.g0();
            }
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((ls6) ((Map.Entry) it.next()).getValue()).M) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            final boolean z3 = !z2;
            ol.e3(new Runnable(this) { // from class: i62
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
                            w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                            a8 a8Var = chatAttachAlertPhotoLayout.n1;
                            a8Var.setText(pf6.M0(z4 ? 2131751387 : 2131751111, null));
                            if (!z4) {
                                a8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                w22Var2.q2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    w22Var2.q2.S(6);
                                    break;
                                }
                            } else {
                                a8Var.setIcon(R.drawable.msg_spoiler_off);
                                w22Var2.q2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    w22Var2.q2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.J1;
                            a8 a8Var2 = chatAttachAlertPhotoLayout.p1;
                            a8Var2.setText(pf6.M0(z4 ? 2131745335 : 2131745336, null));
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
                if (entry.getValue() instanceof ls6) {
                    ls6 ls6Var = (ls6) entry.getValue();
                    ls6Var.M = z3;
                    ls6Var.R = false;
                    arrayList.add(Integer.valueOf(ls6Var.C));
                }
            }
            s62Var.N(new j62(b, arrayList, z3));
            if (w22Var.H1 != this) {
                h72Var.f();
            }
            p72 p72Var2 = w22Var.w1;
            if (p72Var2 != null) {
                p72Var2.M.invalidate();
                return;
            }
            return;
        }
        if (i == 2) {
            p72 p72Var3 = w22Var.w1;
            if (p72Var3 != null) {
                p72Var3.g0();
            }
            Iterator it2 = hashMap.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((ls6) ((Map.Entry) it2.next()).getValue()).c()) {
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
            ol.e3(new Runnable(this) { // from class: i62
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
                            w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                            a8 a8Var = chatAttachAlertPhotoLayout.n1;
                            a8Var.setText(pf6.M0(z42 ? 2131751387 : 2131751111, null));
                            if (!z42) {
                                a8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                w22Var2.q2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    w22Var2.q2.S(6);
                                    break;
                                }
                            } else {
                                a8Var.setIcon(R.drawable.msg_spoiler_off);
                                w22Var2.q2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    w22Var2.q2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.J1;
                            a8 a8Var2 = chatAttachAlertPhotoLayout.p1;
                            a8Var2.setText(pf6.M0(z42 ? 2131745335 : 2131745336, null));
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
                if (entry2.getValue() instanceof ls6) {
                    ls6 ls6Var2 = (ls6) entry2.getValue();
                    ls6Var2.z = Boolean.valueOf(z4);
                    ls6Var2.R = false;
                    arrayList2.add(Integer.valueOf(ls6Var2.C));
                }
            }
            s62Var.N(new j62(c == true ? 1 : 0, arrayList2, z4));
            if (w22Var.H1 != this) {
                h72Var.f();
            }
            p72 p72Var4 = w22Var.w1;
            if (p72Var4 != null) {
                p72Var4.M.invalidate();
                return;
            }
            return;
        }
        if (i != 4) {
            if (i == 7) {
                w22Var.s1(w22Var.H1 != w22Var.w1);
                return;
            }
            if (i == 9) {
                f5b.k1(getContext(), getStarsPrice(), true, new c(this, (byte) 28), this.c);
                return;
            }
            if (i >= 10) {
                bw4 bw4Var = (bw4) this.h1.get(i - 10);
                this.f1 = bw4Var;
                bw4 bw4Var2 = this.g1;
                TextView textView = this.O;
                if (bw4Var == bw4Var2) {
                    textView.setText(pf6.M0(2131752195, null));
                } else {
                    textView.setText(bw4Var.c);
                }
                w22Var.E(true);
                h72Var.f();
                this.M.f();
                this.R.g1(0, -(s62Var.getPaddingTop() - getTopScrollOffset()));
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
                byte b2 = w22Var.Z1;
                org.telegram.ui.ActionBar.e eVar3 = w22Var.k1;
                if (b2 != 0) {
                    eVar3.startActivityForResult(createChooser, 14);
                } else {
                    eVar3.startActivityForResult(createChooser, 1);
                }
            } else {
                Intent intent3 = new Intent("android.intent.action.PICK");
                intent3.setType("image/*");
                byte b3 = w22Var.Z1;
                org.telegram.ui.ActionBar.e eVar4 = w22Var.k1;
                if (b3 != 0) {
                    eVar4.startActivityForResult(intent3, 14);
                } else {
                    eVar4.startActivityForResult(intent3, 1);
                }
            }
            w22Var.W(true);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final boolean J0() {
        if (this.K0) {
            return true;
        }
        w22 w22Var = this.d;
        if (w22Var.G0) {
            return false;
        }
        return (w22Var.k1 instanceof bw1) || w22Var.c2 || w22Var.Z1 == 2;
    }

    @Override // k22
    public final void K() {
        w22 w22Var = this.d;
        j0(w22Var != null && (w22Var.k1 instanceof bw1));
    }

    public final void K0(nc0 nc0Var, TLRPC.VideoSize videoSize, long j) {
        w22 w22Var = this.d;
        lc0 lc0Var = new lc0(w22Var.V0, w22Var.R0);
        rr5 rr5Var = w22Var.R0;
        lc0Var.R = rr5Var == null || rr5Var.c != 2;
        w22Var.k1.presentFragment(lc0Var);
        if (nc0Var != null) {
            lc0Var.q0(nc0Var);
        }
        if (videoSize != null) {
            lc0Var.r0(videoSize);
        }
        if (j != 0) {
            lc0Var.p0(j);
        }
        lc0Var.J = new f11((Object) this, (Object) lc0Var, (byte) 25);
    }

    @Override // k22
    public final void L() {
        ShutterButton shutterButton = this.w0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.c1;
        c72 c72Var = this.e0;
        iqa iqaVar = iqa.a;
        iqa iqaVar2 = iqa.b;
        if (z) {
            if (c72Var != null && shutterButton.getState() == iqaVar2) {
                shutterButton.a(iqaVar);
            }
            this.c1 = false;
            return;
        }
        if (c72Var != null && shutterButton.getState() == iqaVar2) {
            E0();
            CameraController.getInstance().stopVideoRecording(this.e0.getCameraSession(), false);
            shutterButton.a(iqaVar);
        }
        if (this.n0) {
            p0(false);
        }
        v0(true);
    }

    public final void L0() {
        w22 w22Var = this.d;
        if (!w22Var.g3 && this.H0 && CameraView.isCameraAllowed()) {
            if (this.e0 == null) {
                boolean z = !gc6.e(360928);
                Context context = getContext();
                Boolean bool = this.A0;
                c72 c72Var = new c72(this, context, bool != null ? bool.booleanValue() : w22Var.Y2, z);
                this.e0 = c72Var;
                org.telegram.ui.ActionBar.e eVar = w22Var.k1;
                c72Var.setRecordFile(ol.t0((eVar instanceof bw1) && ((bw1) eVar).y()));
                this.e0.setFocusable(true);
                this.e0.setFpsLimit(30);
                this.e0.setOutlineProvider(new am0(this, (byte) 4));
                this.e0.setClipToOutline(true);
                this.e0.setContentDescription(pf6.M0(2131754847, null));
                ty tyVar = w22Var.b;
                c72 c72Var2 = this.e0;
                int indexOfChild = tyVar.indexOfChild(w22Var.d) + 1;
                int i = this.W0;
                tyVar.addView(c72Var2, indexOfChild, new FrameLayout.LayoutParams(i, i));
                this.e0.setDelegate(new w62(this));
                this.e0.setAlpha(this.H0 ? 1.0f : 0.2f);
                this.e0.setEnabled(this.H0);
                if (this.c0) {
                    this.e0.setVisibility(8);
                }
                if (!this.n0) {
                    k0();
                }
                s62 s62Var = this.Q;
                if (s62Var != null) {
                    s62Var.invalidate();
                }
                invalidate();
            }
            jad jadVar = this.x0;
            if (jadVar != null) {
                jadVar.b(false, 0.0f);
                this.N0 = 0.0f;
            }
            if (this.n0) {
                return;
            }
            this.e0.setTranslationX(this.j0[0]);
        }
    }

    public final void M0(boolean z) {
        jad jadVar = this.x0;
        byte b = 1;
        if (jadVar.getTag() != null && z) {
            Runnable runnable = this.z0;
            if (runnable != null) {
                ol.r(runnable);
            }
            f62 f62Var = new f62(this, b);
            this.z0 = f62Var;
            ol.e3(f62Var, 2000L);
            return;
        }
        if (jadVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.y0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            jadVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.y0 = animatorSet2;
            animatorSet2.setDuration(180L);
            this.y0.playTogether(ObjectAnimator.ofFloat(jadVar, (Property<jad, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.y0.addListener(new r62(this, b));
            this.y0.start();
            if (z) {
                f62 f62Var2 = new f62(this, (byte) 2);
                this.z0 = f62Var2;
                ol.e3(f62Var2, 2000L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00e8, code lost:
    
        if (r3.getPaddingBottom() != (ol.M(48.0f) + r9.f)) goto L31;
     */
    @Override // k22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(int i, int i2) {
        this.d1 = true;
        byte b = this.Y0;
        w22 w22Var = this.d;
        byte b2 = 3;
        if (w22Var.m()) {
            this.Y0 = (byte) 4;
        } else if (w22Var.o()) {
            this.Y0 = (byte) 4;
        } else {
            this.Y0 = (byte) 3;
        }
        this.I1 = ol.M(48.0f) + w22Var.T.e;
        s62 s62Var = this.Q;
        ((FrameLayout.LayoutParams) s62Var.getLayoutParams()).topMargin = -this.I1;
        int M = (i - ol.M(4.0f)) - ol.M(4.0f);
        byte b3 = this.Y0;
        int i3 = M / b3;
        this.W0 = i3;
        if (this.X0 != i3 || b != b3) {
            this.X0 = i3;
            ol.d3(new f62(this, b2));
        }
        this.R.x1(Math.max(1, ((this.Y0 - 1) * ol.M(2.0f)) + (this.W0 * this.Y0)));
        h72 h72Var = this.S;
        int ceil = (int) Math.ceil((h72Var.b() - 1) / this.Y0);
        int M2 = this.b1 ? ol.M(400.0f) : dn9.y(2.0f, ceil - 1, this.W0 * ceil);
        int N0 = w22Var.N0();
        int e = ny6.e(6.0f, jg4.f(i2, M2, N0, w22Var.T.e) - ol.M(12.0f), 0);
        if (this.V != e) {
            this.V = e;
            h72Var.f();
        }
        int M3 = (((w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) + N0) - ol.M(52.0f)) + this.I1;
        if (M3 < 0) {
            M3 = 0;
        }
        if (s62Var.getPaddingTop() == M3) {
        }
        s62Var.setPadding(ol.M(2.0f), M3, ol.M(2.0f), ol.M(48.0f) + this.f);
        this.O.setTextSize(17.0f);
        this.d1 = false;
    }

    public final void N0() {
        List list;
        x62 x62Var = this.N;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = x62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.H0) {
            if (this.i1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean J0 = J0();
                ex4 ex4Var = this.i1;
                list = J0 ? ex4Var.h : ex4Var.i;
            }
            ArrayList arrayList = new ArrayList(list);
            this.h1 = arrayList;
            Collections.sort(arrayList, new h01(list, (byte) 2));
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
                bw4 bw4Var = (bw4) this.h1.get(i);
                sc scVar = new sc(getContext(), O1.a(bw4Var.d), bw4Var.c, bw4Var.e.length, this.c);
                x62Var.getPopupLayout().addView(scVar);
                scVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
            }
        }
        this.d.E(true);
    }

    @Override // k22
    public final void O() {
        w22 w22Var = this.d;
        if (!w22Var.isShowing() || w22Var.N || PhotoViewer.r0().V0()) {
            return;
        }
        j0(false);
    }

    public final void O0() {
        s62 s62Var = this.Q;
        if (s62Var != null) {
            for (int i = 0; i < s62Var.getChildCount(); i++) {
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof dd8) {
                    ((dd8) childAt).a.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
    
        if (((bw1) r2).y() == false) goto L45;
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
        w22 w22Var = this.d;
        if (i > 1) {
            t87 t87Var = w22Var.L2;
            r7 r7Var = w22Var.q2;
            if (t87Var == null) {
                if (getStarsPrice() <= 0) {
                    r7Var.S(0);
                    z = true;
                } else {
                    r7Var.u(0);
                    z = false;
                }
                if (!this.L0 || getStarsPrice() > 0) {
                    r7Var.u(1);
                    z2 = false;
                    if (i != 0) {
                        w22Var.q2.u(4);
                    }
                    a8 a8Var = this.o1;
                    if (i <= 1) {
                        w22Var.q2.S(5);
                        w22Var.q2.S(7);
                        a8Var.setText(pf6.M0(2131745350, null));
                    } else {
                        w22Var.q2.u(5);
                        w22Var.q2.u(7);
                        if (i != 0) {
                            a8Var.setText(pf6.M0(2131745351, null));
                        }
                    }
                    if (i > 0 && getStarsPrice() <= 0) {
                        if (w22Var != null) {
                            org.telegram.ui.ActionBar.e eVar2 = w22Var.k1;
                            if (eVar2 instanceof bw1) {
                            }
                        }
                        z3 = true;
                        if (i > 0 || w22Var == null) {
                            j = 0;
                        } else {
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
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
                                                CharSequence charSequence = ((ls6) selectedPhotos.get(selectedPhotosOrder.get(i6))).a;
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
                                    if (z6 && (w22Var.k1 instanceof bw1)) {
                                        z4 = true;
                                        if (i > 0 && w22Var != null) {
                                            eVar = w22Var.k1;
                                            if ((eVar instanceof bw1) && ne2.V(((bw1) eVar).e) && (chatFull = ((bw1) eVar).s8) != null && chatFull.paid_media_allowed) {
                                                z5 = true;
                                                if (z3) {
                                                    String M0 = pf6.M0(2131751111, null);
                                                    a8 a8Var2 = this.n1;
                                                    a8Var2.setText(M0);
                                                    a8Var2.setAnimatedIcon(R.raw.photo_spoiler);
                                                    w22Var.q2.u(3);
                                                } else if (w22Var != null) {
                                                    w22Var.q2.S(3);
                                                }
                                                if (w22Var != null) {
                                                    r7 r7Var2 = w22Var.q2;
                                                    if (getSelectedPhotosCount() == i) {
                                                        int selectedPhotosHighQualityCount = getSelectedPhotosHighQualityCount();
                                                        a8 a8Var3 = this.p1;
                                                        if (selectedPhotosHighQualityCount > 0) {
                                                            a8Var3.setText(pf6.M0(2131745335, null));
                                                            a8Var3.setIcon(R.drawable.menu_quality_sd);
                                                        } else {
                                                            a8Var3.setText(pf6.M0(2131745336, null));
                                                            a8Var3.setIcon(R.drawable.menu_quality_hd);
                                                        }
                                                        r7Var2.S(2);
                                                    } else {
                                                        r7Var2.u(2);
                                                    }
                                                }
                                                u97 u97Var = this.s1;
                                                if (z4) {
                                                    u97Var.setVisibility(8);
                                                } else {
                                                    u97Var.setVisibility(0);
                                                }
                                                if ((!z3 || z4) && (z2 || z)) {
                                                    w22Var.q2.S(6);
                                                } else {
                                                    w22Var.q2.u(6);
                                                }
                                                if (z5) {
                                                    w22Var.q2.u(9);
                                                    return;
                                                }
                                                a8 a8Var4 = this.q1;
                                                if (a8Var4 != null) {
                                                    long starsPrice = getStarsPrice();
                                                    if (starsPrice > j) {
                                                        a8Var4.setText(pf6.M0(2131747442, null));
                                                        a8Var4.setSubtext(pf6.G((int) starsPrice, "Stars", new Object[0]));
                                                    } else {
                                                        a8Var4.setText(pf6.M0(2131747444, null));
                                                        a8Var4.setSubtext(null);
                                                    }
                                                }
                                                this.Q.N(new d62(b));
                                                w22Var.q2.S(9);
                                                return;
                                            }
                                        }
                                        z5 = false;
                                        if (z3) {
                                        }
                                        if (w22Var != null) {
                                        }
                                        u97 u97Var2 = this.s1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        w22Var.q2.S(6);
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
                                    eVar = w22Var.k1;
                                    if (eVar instanceof bw1) {
                                        z5 = true;
                                        if (z3) {
                                        }
                                        if (w22Var != null) {
                                        }
                                        u97 u97Var22 = this.s1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        w22Var.q2.S(6);
                                        if (z5) {
                                        }
                                    }
                                }
                                z5 = false;
                                if (z3) {
                                }
                                if (w22Var != null) {
                                }
                                u97 u97Var222 = this.s1;
                                if (z4) {
                                }
                                if (z3) {
                                }
                                w22Var.q2.S(6);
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
                        u97 u97Var2222 = this.s1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        w22Var.q2.S(6);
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
                    u97 u97Var22222 = this.s1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    w22Var.q2.S(6);
                    if (z5) {
                    }
                } else {
                    r7Var.S(1);
                    z2 = true;
                    if (i != 0) {
                    }
                    a8 a8Var5 = this.o1;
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
                        u97 u97Var222222 = this.s1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        w22Var.q2.S(6);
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
                    u97 u97Var2222222 = this.s1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    w22Var.q2.S(6);
                    if (z5) {
                    }
                }
            }
        }
        r7 r7Var3 = w22Var.q2;
        r7 r7Var4 = w22Var.q2;
        r7Var3.u(0);
        if (i == 0) {
            r7Var4.S(4);
            r7Var4.u(1);
        } else if (this.L0 && getStarsPrice() <= 0 && w22Var.L2 == null) {
            r7Var4.S(1);
            z = false;
            z2 = true;
            if (i != 0) {
            }
            a8 a8Var52 = this.o1;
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
            u97 u97Var22222222 = this.s1;
            if (z4) {
            }
            if (z3) {
            }
            w22Var.q2.S(6);
            if (z5) {
            }
        } else {
            r7Var4.u(1);
        }
        z = false;
        z2 = false;
        if (i != 0) {
        }
        a8 a8Var522 = this.o1;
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
        u97 u97Var222222222 = this.s1;
        if (z4) {
        }
        if (z3) {
        }
        w22Var.q2.S(6);
        if (z5) {
        }
    }

    public final void P0() {
        ArrayList arrayList;
        if (this.d.k1 instanceof bw1) {
            s62 s62Var = this.Q;
            int childCount = s62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = M1;
                if (i >= childCount) {
                    break;
                }
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof dd8) {
                    dd8 dd8Var = (dd8) childAt;
                    ls6 t0 = t0(((Integer) dd8Var.getTag()).intValue());
                    if (t0 != null) {
                        dd8Var.setNum(arrayList.indexOf(Integer.valueOf(t0.C)));
                    }
                }
                i++;
            }
            s62 s62Var2 = this.K;
            int childCount2 = s62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = s62Var2.getChildAt(i2);
                if (childAt2 instanceof dd8) {
                    dd8 dd8Var2 = (dd8) childAt2;
                    ls6 t02 = t0(((Integer) dd8Var2.getTag()).intValue());
                    if (t02 != null) {
                        dd8Var2.setNum(arrayList.indexOf(Integer.valueOf(t02.C)));
                    }
                }
            }
        }
    }

    @Override // k22
    public final boolean Q(int i) {
        if (!this.n0) {
            return false;
        }
        if (i != 24 && i != 25 && i != 79 && i != 85) {
            return false;
        }
        ((q62) this.w0.getDelegate()).a();
        return true;
    }

    public final void Q0() {
        ArrayList arrayList;
        h72 h72Var;
        HashMap hashMap;
        w22 w22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = w22Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = w22Var.k1;
        if (eVar instanceof bw1) {
            s62 s62Var = this.Q;
            int childCount = s62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = M1;
                h72Var = this.S;
                hashMap = L1;
                if (i >= childCount) {
                    break;
                }
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof dd8) {
                    dd8 dd8Var = (dd8) childAt;
                    int S = RecyclerView.S(childAt);
                    if (h72Var.f && S > this.Y0) {
                        S--;
                    }
                    if (h72Var.d && this.f1 == this.g1) {
                        S--;
                    }
                    ls6 t0 = t0(S);
                    dd8Var.setHasSpoiler(t0 != null && t0.M);
                    dd8Var.setHighQuality(t0 != null && t0.c());
                    if ((eVar2 instanceof bw1) && w22Var.X2) {
                        dd8Var.c(t0 != null ? arrayList.indexOf(Integer.valueOf(t0.C)) : -1, t0 != null && hashMap.containsKey(Integer.valueOf(t0.C)), true);
                    } else {
                        dd8Var.c(-1, t0 != null && hashMap.containsKey(Integer.valueOf(t0.C)), true);
                    }
                }
                i++;
            }
            s62 s62Var2 = this.K;
            int childCount2 = s62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = s62Var2.getChildAt(i2);
                if (childAt2 instanceof dd8) {
                    dd8 dd8Var2 = (dd8) childAt2;
                    int S2 = RecyclerView.S(childAt2);
                    if (h72Var.f && S2 > this.Y0) {
                        S2--;
                    }
                    if (h72Var.d && this.f1 == this.g1) {
                        S2--;
                    }
                    ls6 t02 = t0(S2);
                    dd8Var2.setHasSpoiler(t02 != null && t02.M);
                    dd8Var2.setHighQuality(t02 != null && t02.c());
                    if ((eVar2 instanceof bw1) && w22Var.X2) {
                        dd8Var2.c(t02 != null ? arrayList.indexOf(Integer.valueOf(t02.C)) : -1, t02 != null && hashMap.containsKey(Integer.valueOf(t02.C)), true);
                    } else {
                        dd8Var2.c(-1, t02 != null && hashMap.containsKey(Integer.valueOf(t02.C)), true);
                    }
                }
            }
        }
    }

    public final void R0(boolean z) {
        TextView textView = this.B0;
        if (textView != null) {
            w22 w22Var = this.d;
            byte b = w22Var.Z1;
            cy0 cy0Var = w22Var.v2;
            if (b != 0 || w22Var.c2 || w22Var.I0) {
                return;
            }
            HashMap hashMap = L1;
            Iterator it = hashMap.entrySet().iterator();
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                if (((ls6) ((Map.Entry) it.next()).getValue()).b) {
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
                textView.setText(pf6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    cy0Var.setText(pf6.G(max, "PhotosSelected", new Object[0]));
                }
            } else if (z3) {
                textView.setText(pf6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    cy0Var.setText(pf6.G(max, "MediaSelected", new Object[0]));
                }
            } else {
                textView.setText(pf6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    cy0Var.setText(pf6.G(max, "VideosSelected", new Object[0]));
                }
            }
            w22Var.N0 = max > 1;
            w22Var.E(true);
            this.b0 = max;
        }
    }

    @Override // k22
    public final void T(k22 k22Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.H1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.N.setVisibility(0);
        boolean z = k22Var instanceof p72;
        TextView textView = this.O;
        if (z) {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63.j);
            this.H1 = interpolator;
            interpolator.start();
        } else {
            o0();
            textView.setAlpha(1.0f);
        }
        w22 w22Var = this.d;
        w22Var.g2.setTitle("");
        w22Var.E(true);
        if (!z) {
            this.R.g1(0, 0);
        }
        k0();
        F0();
    }

    @Override // k22
    public final void U() {
        this.c0 = false;
        c72 c72Var = this.e0;
        if (c72Var != null) {
            c72Var.setVisibility(0);
        }
        if (this.G0) {
            this.G0 = false;
            j0(true);
        }
    }

    @Override // k22
    public final void V() {
        this.Q.C0(0);
    }

    @Override // k22
    public final void b0(uq uqVar) {
        uqVar.d(this.p0 || this.n0 || !this.S.e || this.a1 || this.b1);
        c72 c72Var = this.e0;
        uqVar.d((c72Var == null || !c72Var.isInited() || this.c0) ? false : true);
        uqVar.d(this.e0 != null);
    }

    @Override // k22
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
                if (obj3 instanceof ls6) {
                    ls6 clone = ((ls6) obj3).clone();
                    CharSequence[] charSequenceArr = {editable};
                    clone.n = hw6.d0(ygc.t0).Y(charSequenceArr, false, true);
                    clone.a = charSequenceArr[0];
                    obj = clone;
                } else {
                    boolean z = obj3 instanceof ps6;
                    obj = obj3;
                    if (z) {
                        ps6 clone2 = ((ps6) obj3).clone();
                        CharSequence[] charSequenceArr2 = {editable};
                        clone2.n = hw6.d0(ygc.t0).Y(charSequenceArr2, false, true);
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
    public final boolean d() {
        return !this.n0;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.o4) {
            j0(false);
        }
    }

    @Override // k22
    public final boolean e() {
        Iterator it = L1.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof ls6) {
                if (((ls6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof ps6) && ((ps6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(ls6 ls6Var, int i) {
        Integer valueOf = Integer.valueOf(ls6Var.C);
        HashMap hashMap = L1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = M1;
        if (containsKey) {
            ls6Var.N = 0L;
            ls6Var.M = false;
            ls6Var.O = null;
            ls6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            R0(false);
            P0();
            if (i >= 0) {
                ls6Var.e();
                this.w1.X(i);
            }
            return indexOf;
        }
        ls6Var.N = getStarsPrice();
        ls6Var.M = getStarsPrice() > 0;
        ls6Var.R = false;
        if (u0()) {
            ls6Var.O = Boolean.valueOf(!h0());
        }
        ls6Var.z = Boolean.valueOf(ls6Var.c());
        boolean l0 = l0(true);
        hashMap.put(valueOf, ls6Var);
        arrayList.add(valueOf);
        if (l0) {
            Q0();
            return -1;
        }
        R0(true);
        return -1;
    }

    @Override // k22
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, rectF, this.Q, true);
        h(canvas, rectF, this.T, false);
    }

    public final void f0() {
        c72 c72Var = this.e0;
        if (c72Var != null) {
            if (!this.n0) {
                c72Var.setTranslationX(this.j0[0]);
            }
            int i = this.W0;
            int M = ol.M(2.0f) + (i << 1);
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
            ol.d3(new fz1(this, layoutParams, (byte) 20));
        }
    }

    /* JADX WARN: Type inference failed for: r2v13, types: [int[], java.io.Serializable] */
    public final void g0() {
        ew4 ew4Var;
        int i;
        int i2;
        bw4 bw4Var;
        bw4 bw4Var2;
        if (this.j1 == null) {
            return;
        }
        if (PhotoViewer.r0().V0() && !MediaController.Z1) {
            ol.e3(this.k1, 500L);
            return;
        }
        ex4 ex4Var = this.j1;
        bo boVar = null;
        this.j1 = null;
        bw4 bw4Var3 = this.f1;
        boolean z = bw4Var3 == this.g1;
        h72 h72Var = this.S;
        Object[] O = h72Var.O();
        xr0 xr0Var = this.R;
        int K0 = xr0Var.K0();
        View m = K0 != -1 ? xr0Var.m(K0) : null;
        s62 s62Var = this.Q;
        if (m != null) {
            i = ad9.y(m) - s62Var.getPaddingTop();
            if (K0 < O.length) {
                Object obj = O[K0];
                if ((obj instanceof ew4) && (bw4Var2 = this.f1) != null) {
                    ew4[] ew4VarArr = bw4Var2.e;
                    if (ew4VarArr.length > 0 && obj != ew4VarArr[0]) {
                        ew4Var = (ew4) obj;
                    }
                }
            }
            ew4Var = null;
        } else {
            ew4Var = null;
            i = 0;
            K0 = -1;
        }
        this.i1 = ex4Var;
        O1.c(ex4Var, new k32((byte) 8));
        bw4 bw4Var4 = ex4Var == null ? null : J0() ? ex4Var.e : ex4Var.f;
        this.g1 = bw4Var4;
        bw4 bw4Var5 = this.f1;
        w22 w22Var = this.d;
        if (bw4Var5 == null || z || (w22Var != null && w22Var.H0)) {
            this.f1 = bw4Var4;
        } else {
            bw4 d = ex4Var.d(bw4Var5);
            this.f1 = d != null ? d : this.g1;
            if (d == null) {
                this.O.setText(pf6.M0(2131752195, null));
            }
        }
        this.m1 = false;
        this.T.c();
        boolean z2 = bw4Var3 != null && (bw4Var = this.f1) != null && bw4Var3.a == bw4Var.a && bw4Var3.b == bw4Var.b;
        boolean z3 = s62Var.H && w22Var.isShowing() && w22Var.H1 == this;
        if (z2 && z3) {
            ew4[] ew4VarArr2 = bw4Var3.e;
            ew4[] ew4VarArr3 = this.f1.e;
            cw4 cw4Var = new cw4();
            cw4Var.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= ew4VarArr2.length && i4 >= ew4VarArr3.length) {
                    break;
                }
                if (i3 < ew4VarArr2.length && i4 < ew4VarArr3.length) {
                    ew4 ew4Var2 = ew4VarArr2[i3];
                    ew4 ew4Var3 = ew4VarArr3[i4];
                    if (ew4Var2 != ew4Var3) {
                        int a = ew4.a(ew4Var2, ew4Var3);
                        if (a == 0) {
                            if (!ew4Var2.c(ew4Var3)) {
                                cw4Var.a(2, i4, 1);
                            }
                        } else if (a < 0) {
                            cw4Var.a(0, i4, 1);
                            i3++;
                        } else {
                            cw4Var.a(1, i4, 1);
                            i4++;
                        }
                    }
                    i3++;
                    i4++;
                } else if (i3 < ew4VarArr2.length) {
                    cw4Var.a(0, i4, ew4VarArr2.length - i3);
                    i3 = ew4VarArr2.length;
                } else {
                    cw4Var.a(1, i4, ew4VarArr3.length - i4);
                    i4 = ew4VarArr3.length;
                }
            }
            boVar = new bo(cw4Var.a, cw4Var.b, cw4Var.c, (int[]) cw4Var.e);
        }
        Object[] O2 = h72Var.O();
        if (boVar == null || boVar.d + boVar.e > 300) {
            i2 = 0;
            h72Var.f();
        } else {
            i2 = 0;
            b38.a(new u62(O, O2), false).c(h72Var);
            h72Var.m(0, h72Var.b());
        }
        if (K0 != -1 && z2 && z3) {
            if (ew4Var != null) {
                while (true) {
                    if (i2 >= O2.length) {
                        break;
                    }
                    Object obj2 = O2[i2];
                    if (obj2 instanceof ew4) {
                        ew4 ew4Var4 = (ew4) obj2;
                        if (ew4Var4.a == ew4Var.a && ew4Var4.c == ew4Var.c) {
                            K0 = i2;
                            break;
                        }
                    }
                    i2++;
                }
            }
            if (K0 < O2.length) {
                xr0Var.g1(K0, i);
            }
        }
        this.M.f();
        N0();
    }

    public List<Object> getAllPhotosArray() {
        bw4 bw4Var = this.f1;
        ArrayList arrayList = K1;
        return bw4Var != null ? new tw4(arrayList, this.f1.e, O1) : !arrayList.isEmpty() ? arrayList : new ArrayList(0);
    }

    @Override // k22
    public int getButtonsHideOffset() {
        return this.d.N0() + super.getButtonsHideOffset();
    }

    public float getCameraOpenProgress() {
        return this.q0;
    }

    @Override // k22
    public int getCurrentItemTop() {
        s62 s62Var = this.Q;
        int childCount = s62Var.getChildCount();
        e54 e54Var = this.T;
        if (childCount <= 0) {
            s62Var.setTopGlowOffset(s62Var.getPaddingTop());
            e54Var.setTranslationY(0.0f);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = s62Var.getChildAt(0);
        wb9 wb9Var = (wb9) s62Var.H(childAt);
        int top = childAt.getTop() - this.I1;
        int M = ol.M(7.0f);
        if (top < ol.M(7.0f) || wb9Var == null || wb9Var.b() != 0) {
            top = M;
        }
        e54Var.setTranslationY(s62Var.getTranslationY() + ((((getMeasuredHeight() - top) - ol.M(50.0f)) - e54Var.getMeasuredHeight()) / 2.0f) + top);
        s62Var.setTopGlowOffset(top);
        return top;
    }

    @Override // k22
    public int getFirstOffset() {
        return ol.M(56.0f) + getListTopPadding();
    }

    @Override // k22
    public r22 getHeaderSpec() {
        r22 headerSpec = super.getHeaderSpec();
        f62 f62Var = null;
        TextView textView = this.O;
        headerSpec.a = textView != null ? textView.getText() : null;
        ArrayList arrayList = this.h1;
        if (arrayList != null && !arrayList.isEmpty()) {
            f62Var = this.z1;
        }
        headerSpec.b = f62Var;
        this.d.c0(headerSpec, false);
        return headerSpec;
    }

    @Override // k22
    public int getListTopPadding() {
        return this.Q.getPaddingTop();
    }

    @Override // k22
    public int getSelectedItemsCount() {
        return M1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return L1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : L1.values()) {
            if (obj instanceof ls6) {
                ls6 ls6Var = (ls6) obj;
                if (!ls6Var.b && ls6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : L1.values()) {
            if (obj instanceof ls6) {
                ls6 ls6Var = (ls6) obj;
                if (ls6Var.c() && !ls6Var.b && ls6Var.s == null) {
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
            return ((ls6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    @Override // k22
    public final void i() {
        boolean z = this.t1;
        int i = z ? xtb.Yg : xtb.j5;
        int i2 = xtb.c7;
        stb stbVar = this.c;
        this.T.setTextColor(xtb.v0(i2, stbVar));
        int i3 = xtb.A5;
        s62 s62Var = this.Q;
        vub.H(s62Var, i3, stbVar);
        s62Var.L(0);
        vub.X(this.O, i, stbVar);
        int v0 = xtb.v0(z ? xtb.Yg : xtb.E8, stbVar);
        x62 x62Var = this.N;
        x62Var.O(v0, false);
        x62Var.O(xtb.v0(z ? xtb.Yg : xtb.E8, stbVar), true);
        x62Var.I(xtb.v0(z ? xtb.ah : xtb.G8, stbVar));
        xtb.A1(xtb.v0(i, stbVar), this.P);
    }

    @Override // k22
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.T);
    }

    public final void j0(boolean z) {
        h72 h72Var;
        w22 w22Var = this.d;
        boolean z2 = w22Var.W0;
        org.telegram.ui.ActionBar.e eVar = w22Var.k1;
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
        if (mka.u0) {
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
                if (z || mka.K0) {
                    CameraController.getInstance().initCamera(null);
                }
                z5 = CameraController.getInstance().isCameraInitied();
                this.Z0 = z5;
            }
        } else {
            this.Z0 = false;
        }
        if ((z3 != z5 || z4 != this.a1) && (h72Var = this.S) != null) {
            h72Var.f();
        }
        if (w22Var.W0 || !w22Var.isShowing() || !this.Z0 || w22Var.f.b == 0 || this.n0) {
            return;
        }
        L0();
    }

    public final void k0() {
        pd9 L;
        float[] fArr;
        if (PhotoViewer.C0() && PhotoViewer.r0().o5 != null && PhotoViewer.r0().o5.W) {
            return;
        }
        c72 c72Var = this.e0;
        if (c72Var != null) {
            c72Var.invalidateOutline();
        }
        int i = this.Y0 - 1;
        s62 s62Var = this.Q;
        pd9 L2 = s62Var.L(i);
        if (L2 != null) {
            L2.a.invalidateOutline();
        }
        if ((!this.S.d || !this.Z0 || this.f1 != this.g1) && (L = s62Var.L(0)) != null) {
            L.a.invalidateOutline();
        }
        c72 c72Var2 = this.e0;
        if (c72Var2 != null) {
            c72Var2.invalidate();
        }
        w22 w22Var = this.d;
        a72 a72Var = this.g0;
        if (a72Var != null) {
            ((ViewGroup.MarginLayoutParams) a72Var.getLayoutParams()).topMargin = ol.M(2.0f) + w22Var.T.c;
        }
        if (this.Z0) {
            int childCount = s62Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.j0;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = s62Var.getChildAt(i2);
                if (!(childAt instanceof xc8)) {
                    i2++;
                } else if (childAt.isAttachedToWindow()) {
                    float y = getY() + s62Var.getY() + childAt.getY();
                    float y2 = w22Var.d.getY() + y;
                    float x = (w22Var.d.getX() + (getX() + (s62Var.getX() + childAt.getX()))) - w22Var.T.b;
                    w22Var.T();
                    xy xyVar = w22Var.f3;
                    float f = xyVar.F > 0.0f ? xyVar.E : xyVar.u;
                    lc1 lc1Var = w22Var.G4;
                    if (lc1Var != null && lc1Var.g()) {
                        f = Math.max(f, w22Var.G4.e() + w22Var.G4.getY());
                    }
                    float f2 = y < f ? f - y : 0.0f;
                    if (f2 != this.l0) {
                        this.l0 = f2;
                        c72 c72Var3 = this.e0;
                        if (c72Var3 != null) {
                            c72Var3.invalidateOutline();
                            this.e0.invalidate();
                        }
                    }
                    float f3 = xyVar.H > 0.0f ? xyVar.G : xyVar.e;
                    lc1 lc1Var2 = w22Var.G4;
                    if (lc1Var2 != null) {
                        f3 -= lc1Var2.d() - ol.M(6.0f);
                    }
                    if (childAt.getMeasuredHeight() + y > f3) {
                        this.m0 = Math.min(-ol.M(5.0f), y - f3) + childAt.getMeasuredHeight();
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
                c72 c72Var4 = this.e0;
                if (c72Var4 != null) {
                    c72Var4.invalidateOutline();
                    this.e0.invalidate();
                }
            }
            fArr[0] = ol.M(-400.0f);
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
                if (!(obj instanceof ls6)) {
                    break;
                }
                e0((ls6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean m0(ls6 ls6Var) {
        boolean z = this.I0;
        stb stbVar = this.c;
        w22 w22Var = this.d;
        if (z || !ls6Var.b) {
            if (this.J0 || ls6Var.b) {
                return false;
            }
            if (!w22Var.L()) {
                utb.x(null, 2131749305, new b41(w22Var.y2, stbVar), null);
                return true;
            }
        } else if (!w22Var.L()) {
            utb.x(null, 2131749301, new b41(w22Var.y2, stbVar), null);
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
        String M0 = pf6.M0(2131751111, null);
        a8 a8Var = this.n1;
        a8Var.setText(M0);
        a8Var.setAnimatedIcon(R.raw.photo_spoiler);
        this.d.q2.S(1);
        HashMap hashMap = L1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((ls6) ((Map.Entry) it.next()).getValue()).e();
            }
            hashMap.clear();
            M1.clear();
        }
        ArrayList arrayList = K1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ls6 ls6Var = (ls6) arrayList.get(i);
                new File(ls6Var.I).delete();
                if (ls6Var.h != null) {
                    new File(ls6Var.h).delete();
                }
                if (ls6Var.c != null) {
                    new File(ls6Var.c).delete();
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
            h72 h72Var = this.S;
            if (h72Var != null) {
                h72Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        k0();
    }

    public final void p0(boolean z) {
        c72 c72Var;
        if (this.E0 || this.e0 == null) {
            return;
        }
        int i = this.W0;
        int[] iArr = this.r0;
        iArr[1] = i;
        iArr[2] = ol.M(2.0f) + (i << 1);
        Runnable runnable = this.z0;
        if (runnable != null) {
            ol.r(runnable);
            this.z0 = null;
        }
        ol.j3(this.d, ((double) ol.B(xtb.v0(xtb.a7, this.c))) > 0.721d);
        TextView textView = this.B0;
        s62 s62Var = this.K;
        gd gdVar = this.v0;
        s62 s62Var2 = this.Q;
        ImageView[] imageViewArr = this.h0;
        jad jadVar = this.x0;
        if (z) {
            this.C1 = this.e0.getTranslationY();
            this.p0 = true;
            if (s62Var2 != null) {
                s62Var2.invalidate();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(gdVar, (Property<gd, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(jadVar, (Property<jad, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(s62Var, (Property<s62, Float>) property, 0.0f));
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
            animatorSet.setInterpolator(j63.f);
            animatorSet.addListener(new r62(this, (byte) 3));
            animatorSet.start();
        } else {
            this.B1 = false;
            setAlertKeepScreenOn(false);
            setCameraOpenProgress(0.0f);
            iArr[0] = 0;
            setCameraOpenProgress(0.0f);
            gdVar.setAlpha(0.0f);
            gdVar.setVisibility(8);
            jadVar.setAlpha(0.0f);
            jadVar.setTag(null);
            jadVar.setVisibility(8);
            s62Var.setAlpha(0.0f);
            textView.setAlpha(0.0f);
            s62Var.setVisibility(8);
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
            c72 c72Var2 = this.e0;
            if (c72Var2 != null) {
                c72Var2.setFpsLimit(30);
                this.e0.setSystemUiVisibility(1024);
            }
            if (s62Var2 != null) {
                s62Var2.invalidate();
            }
        }
        c72 c72Var3 = this.e0;
        if (c72Var3 != null) {
            c72Var3.setImportantForAccessibility(0);
        }
        s62Var2.setImportantForAccessibility(0);
        if (gc6.e(360928) || (c72Var = this.e0) == null) {
            return;
        }
        c72Var.showTexture(false, z);
    }

    @Override // k22
    public final int q() {
        return 1;
    }

    public final float q0(View view) {
        w22 w22Var = this.d;
        xy xyVar = w22Var.f3;
        return ol.S1(w22Var.d.getY() + (xyVar.H > 0.0f ? xyVar.G : xyVar.e), w22Var.b.getHeight(), this.q0) - view.getY();
    }

    public final float r0(View view) {
        w22 w22Var = this.d;
        xy xyVar = w22Var.f3;
        return ol.S1(w22Var.d.getY() + (xyVar.F > 0.0f ? xyVar.E : xyVar.u), 0.0f, this.q0) - view.getY();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.d1) {
            return;
        }
        super.requestLayout();
    }

    @Override // k22
    public final void s() {
        k0();
        invalidate();
    }

    public final dd8 s0(int i) {
        s62 s62Var = this.Q;
        int childCount = s62Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = s62Var.getChildAt(i2);
            if (childAt.getTop() < s62Var.getMeasuredHeight() - this.d.i0() && (childAt instanceof dd8)) {
                dd8 dd8Var = (dd8) childAt;
                if (dd8Var.getImageView().getTag() != null && ((Integer) dd8Var.getImageView().getTag()).intValue() == i) {
                    return dd8Var;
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
        w22 w22Var = this.d;
        w22Var.getClass();
        ty tyVar = w22Var.b;
        float width = tyVar.getWidth();
        float height = tyVar.getHeight();
        float[] fArr = this.j0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.C1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
        float textureHeight = this.e0.getTextureHeight(f2, f3) / this.e0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.B1;
        c72 c72Var = this.e0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            c72Var.getTextureView().setScaleX(f10);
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
            c72Var.getTextureView().setScaleX(1.0f);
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
                ls6 ls6Var = (ls6) ((Map.Entry) it.next()).getValue();
                ls6Var.N = j;
                ls6Var.M = j > 0;
                ls6Var.R = false;
            }
        }
        P(getSelectedItemsCount());
        if (l0(false)) {
            Q0();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        w22 w22Var = this.d;
        if (w22Var.E == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            s62 s62Var = this.Q;
            int childCount = s62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof dd8) {
                    dd8 dd8Var = (dd8) childAt;
                    float f3 = 1.0f + f2;
                    dd8Var.getCheckBox().setScaleX(f3);
                    dd8Var.getCheckBox().setScaleY(f3);
                }
            }
        }
        super.setTranslationY(f);
        w22Var.d.invalidate();
        invalidate();
    }

    @Override // k22
    public final void t() {
        k0();
        c72 c72Var = this.e0;
        if (c72Var != null) {
            c72Var.invalidateOutline();
            this.e0.invalidate();
        }
        invalidate();
    }

    public final ls6 t0(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = K1;
        int size = arrayList.size();
        if (i < size) {
            return (ls6) arrayList.get(i);
        }
        int i2 = i - size;
        bw4 bw4Var = this.f1;
        if (bw4Var == null) {
            return null;
        }
        ew4[] ew4VarArr = bw4Var.e;
        if (i2 < ew4VarArr.length) {
            return O1.a(ew4VarArr[i2]);
        }
        return null;
    }

    @Override // k22
    public final boolean u(MotionEvent motionEvent) {
        c72 c72Var;
        if (!this.p0) {
            if (this.n0 && motionEvent != null) {
                boolean z = this.S0;
                jad jadVar = this.x0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.Q0;
                    jadVar.getHitRect(rect);
                    if (jadVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    s62 s62Var = this.K;
                    TextView textView = this.B0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.h0;
                    gd gdVar = this.v0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.O0 && motionEvent.getPointerCount() == 2 && !this.U0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (this.P0) {
                                if (this.e0 != null) {
                                    float M = (hypot - this.M0) / ol.M(100.0f);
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
                                    jadVar.b(false, f);
                                    this.d.d.invalidate();
                                    this.e0.setZoom(this.N0);
                                    M0(true);
                                    return true;
                                }
                            } else if (Math.abs(hypot - this.M0) >= ol.a1(false, 0.4f)) {
                                this.M0 = hypot;
                                this.P0 = true;
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f3 = y - this.R0;
                            if (this.T0) {
                                if (Math.abs(f3) > ol.a1(false, 0.4f)) {
                                    this.T0 = false;
                                    this.U0 = true;
                                    return true;
                                }
                            } else if (this.U0 && (c72Var = this.e0) != null) {
                                c72Var.setTranslationY(c72Var.getTranslationY() + f3);
                                this.R0 = y;
                                jadVar.setTag(null);
                                Runnable runnable = this.z0;
                                if (runnable != null) {
                                    ol.r(runnable);
                                    this.z0 = null;
                                }
                                if (gdVar.getTag() == null) {
                                    gdVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(gdVar, (Property<gd, Float>) property, 0.0f), ObjectAnimator.ofFloat(jadVar, (Property<jad, Float>) property, 0.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(s62Var, (Property<s62, Float>) property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(j63.f);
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
                            c72 c72Var2 = this.e0;
                            if (c72Var2 != null) {
                                if (Math.abs(c72Var2.getTranslationY()) > this.e0.getMeasuredHeight() / 6.0f) {
                                    p0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.e0, (Property<c72, Float>) View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(gdVar, (Property<gd, Float>) property, 1.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(s62Var, (Property<s62, Float>) property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.u0);
                                animatorSet2.start();
                                gdVar.setTag(null);
                                return true;
                            }
                        } else {
                            c72 c72Var3 = this.e0;
                            if (c72Var3 != null && !this.P0) {
                                c72Var3.getLocationOnScreen(this.k0);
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

    @Override // k22
    public final void v() {
        es7.e().n(this, es7.o4);
        ix4.a().c(this.l1);
        ol.r(this.k1);
        this.j1 = null;
    }

    public final void v0(boolean z) {
        if (!this.Z0 || this.e0 == null) {
            return;
        }
        G0();
        d72 d72Var = this.f0;
        d72Var.j();
        d72Var.e = -1;
        c72 c72Var = this.e0;
        c72Var.setDelegate(null);
        c72Var.destroy(z, null);
        AnimatorSet animatorSet = this.d0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d0 = null;
        }
        this.e0 = null;
        ol.e3(new fz1(this, c72Var, (byte) 19), 300L);
        this.o0 = false;
    }

    @Override // k22
    public final boolean w() {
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

    public final boolean w0() {
        Activity X = ol.X(getContext());
        if (X == null) {
            X = this.d.k1.getParentActivity();
        }
        if (X != null) {
            return Build.VERSION.SDK_INT >= 33 ? (X.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && X.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true : X.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
        }
        return true;
    }

    @Override // k22
    public final void x(int i) {
        v0((i == 0 || i == 2) ? false : true);
    }

    public final int y0() {
        w22 w22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = w22Var.k1;
        return ((eVar instanceof bw1) && ((bw1) eVar).g4 == 5) ? eVar.getMessagesController().l4.q0.f() - ((bw1) w22Var.k1).M6.size() : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:22|(1:24)|(1:29)|(6:31|(5:33|(1:35)|36|(1:38)|(1:40))|98|42|(1:97)|46)(1:99)|(1:96)(1:51)|52|53|54|55|(4:57|58|(2:60|61)|63)|64|65|66|67|68|69) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (cq1.t(r13) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015e, code lost:
    
        ve4.g(r0, true);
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
        w22 w22Var = this.d;
        boolean z = w22Var.W0;
        org.telegram.ui.ActionBar.e eVar = w22Var.k1;
        if (z) {
            return;
        }
        J1 = true;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        if (i == 0) {
            PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.c);
            PhotoViewer r0 = PhotoViewer.r0();
            int i4 = w22Var.W2;
            boolean z2 = w22Var.X2;
            r0.h = i4;
            r0.n = z2;
            Pair O0 = ol.O0(str);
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
                    ls6 ls6Var = new ls6(i6, str, ((Integer) O0.first).intValue(), false, i5, i3);
                    ls6Var.m(O0);
                    ls6Var.L = true;
                    C0(ls6Var, false, true);
                    return;
                }
            } catch (Exception unused2) {
                i2 = 0;
            }
            int i52 = i2;
            int i62 = N1;
            N1 = i62 - 1;
            ls6 ls6Var2 = new ls6(i62, str, ((Integer) O0.first).intValue(), false, i52, i3);
            ls6Var2.m(O0);
            ls6Var2.L = true;
            C0(ls6Var2, false, true);
            return;
        }
        if (i == 2) {
            if (d21.a) {
                ve4.b("pic path " + str);
            }
            if (intent != null && str != null && cq1.t(str)) {
                intent = null;
            }
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    if (d21.a) {
                        ve4.b("video record uri " + data.toString());
                    }
                    str2 = ol.T0(data);
                    if (d21.a) {
                        ve4.b("resolved path = " + str2);
                    }
                    if (str2 != null) {
                    }
                }
                str2 = str;
                if (!(eVar instanceof bw1) || !((bw1) eVar).y()) {
                    ol.e(str);
                }
                str3 = null;
            } else {
                str2 = null;
                str3 = str;
            }
            String str4 = (str2 == null && str3 != null && cq1.t(str3)) ? str3 : str2;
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
                ve4.g(e2, true);
            }
            try {
                mediaMetadataRetriever.setDataSource(str4);
                r13 = mediaMetadataRetriever.extractMetadata(9) != null ? (int) Math.ceil(Long.parseLong(r0) / 1000.0f) : 0L;
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                e = e3;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                ve4.g(e, true);
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                Bitmap q = dda.q(1, str4);
                File file = new File(qe4.A(4), "-2147483648_" + mka.p() + ".jpg");
                q.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file));
                mka.x();
                int i7 = N1;
                N1 = i7 - 1;
                ls6 ls6Var3 = new ls6(i7, str4, 0, true, q.getWidth(), q.getHeight());
                ls6Var3.E = (int) r13;
                ls6Var3.c = file.getAbsolutePath();
                C0(ls6Var3, false, true);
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
                    ve4.g(e4, true);
                    throw th;
                }
            }
            Bitmap q2 = dda.q(1, str4);
            File file2 = new File(qe4.A(4), "-2147483648_" + mka.p() + ".jpg");
            q2.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file2));
            mka.x();
            int i72 = N1;
            N1 = i72 - 1;
            ls6 ls6Var32 = new ls6(i72, str4, 0, true, q2.getWidth(), q2.getHeight());
            ls6Var32.E = (int) r13;
            ls6Var32.c = file2.getAbsolutePath();
            C0(ls6Var32, false, true);
        }
    }
}
