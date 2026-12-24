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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class ChatAttachAlertPhotoLayout extends i22 implements tw7 {
    public static boolean Q1;
    public static final ArrayList R1 = new ArrayList();
    public static final HashMap S1 = new HashMap();
    public static final ArrayList T1 = new ArrayList();
    public static int U1 = -1;
    public static final en4 V1 = new en4((byte) 2);
    public Boolean A0;
    public final qo A1;
    public final TextView B0;
    public boolean B1;
    public final TextView C0;
    public final v62 C1;
    public final ImageView D0;
    public final vh D1;
    public boolean E0;
    public xv6 E1;
    public boolean F0;
    public final f62 F1;
    public boolean G0;
    public ObjectAnimator G1;
    public boolean H0;
    public boolean H1;
    public boolean I0;
    public float I1;
    public final boolean J;
    public boolean J0;
    public float J1;
    public final s62 K;
    public boolean K0;
    public float K1;
    public final ys L;
    public boolean L0;
    public float L1;
    public final i72 M;
    public float M0;
    public float M1;
    public final x62 N;
    public float N0;
    public int N1;
    public final TextView O;
    public boolean O0;
    public ViewPropertyAnimator O1;
    public final Drawable P;
    public boolean P0;
    public int P1;
    public final s62 Q;
    public final Rect Q0;
    public final r32 R;
    public float R0;
    public final i72 S;
    public boolean S0;
    public final a64 T;
    public boolean T0;
    public final gj9 U;
    public boolean U0;
    public int V;
    public boolean V0;
    public boolean W;
    public int W0;
    public int X0;
    public final q22 Y0;
    public int Z0;
    public byte a0;
    public final pc5 a1;
    public int b0;
    public final tc5 b1;
    public boolean c0;
    public final q22 c1;
    public AnimatorSet d0;
    public int d1;
    public d72 e0;
    public int e1;
    public final e72 f0;
    public boolean f1;
    public final b72 g0;
    public boolean g1;
    public final ImageView[] h0;
    public boolean h1;
    public boolean i0;
    public boolean i1;
    public final float[] j0;
    public boolean j1;
    public final int[] k0;
    public int k1;
    public float l0;
    public px4 l1;
    public float m0;
    public px4 m1;
    public boolean n0;
    public ArrayList n1;
    public boolean o0;
    public sy4 o1;
    public boolean p0;
    public sy4 p1;
    public float q0;
    public final f62 q1;
    public final int[] r0;
    public final f72 r1;
    public int s0;
    public boolean s1;
    public p62 t0;
    public final c8 t1;
    public final DecelerateInterpolator u0;
    public final c8 u1;
    public final kd v0;
    public final c8 v1;
    public final ShutterButton w0;
    public final c8 w1;
    public final eid x0;
    public final c8 x1;
    public AnimatorSet y0;
    public final gd7 y1;
    public Runnable z0;
    public final boolean z1;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatAttachAlertPhotoLayout(u22 u22Var, Context context, boolean z, boolean z2, k0c k0cVar) {
        super(u22Var, k0cVar, context);
        this.h0 = new ImageView[2];
        this.j0 = new float[2];
        this.k0 = new int[2];
        byte b = 5;
        this.r0 = new int[5];
        this.u0 = new DecelerateInterpolator(1.5f);
        this.A0 = null;
        this.Q0 = new Rect();
        this.W0 = bm.M(80.0f);
        byte b2 = 3;
        this.X0 = 3;
        this.Y0 = new q22();
        this.c1 = new q22();
        this.q1 = new f62(this, (byte) 4);
        f72 f72Var = new f72(this);
        this.r1 = f72Var;
        final byte b3 = 1;
        this.s1 = true;
        this.A1 = new qo((int[]) null);
        this.C1 = new v62(this);
        this.F1 = new f62(this, b);
        byte b4 = 0;
        this.N1 = 0;
        this.z1 = z;
        this.J = z2;
        ArrayList arrayList = wy4.a().c;
        if (!arrayList.contains(f72Var)) {
            arrayList.add(f72Var);
        }
        xw7.e().b(this, xw7.t4);
        ez ezVar = u22Var.b;
        u22 u22Var2 = this.d;
        this.B1 = u22Var2.Z1 != 0;
        x62 x62Var = new x62(this, context, u22Var2.g2.w(), k0cVar, (byte) 0);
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
        int i = p0c.d5;
        r1c.X(textView, i, k0cVar);
        textView.setText(wi6.M0(2131752194, null));
        textView.setTypeface(bm.o());
        Drawable e = o40.e(context, R.drawable.ic_arrow_drop_down);
        this.P = e;
        r1c.x(this, e, i, k0cVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, bm.M(10.0f), 0);
        x62Var.addView(textView, o6f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.E(true);
        k0(false);
        gd7 gd7Var = new gd7(context, R.raw.position_below, wi6.M0(2131752535, null), R.raw.position_above, wi6.M0(2131752534, null), k0cVar);
        this.y1 = gd7Var;
        gd7Var.a(!this.d.h1, false);
        byte b5 = 7;
        this.x1 = this.d.q2.e(7, R.drawable.msg_view_file, wi6.M0(2131753942, null));
        this.d.q2.a(5);
        this.d.q2.e(4, R.drawable.msg_openin, wi6.M0(2131747389, null));
        this.u1 = this.d.q2.e(1, R.drawable.msg_filehq, wi6.M0(2131745169, null));
        this.d.q2.e(0, R.drawable.msg_ungroup, wi6.M0(2131745168, null));
        this.d.q2.a(6);
        this.t1 = this.d.q2.e(3, R.drawable.msg_spoiler, wi6.M0(2131751110, null));
        this.v1 = this.d.q2.e(2, R.drawable.menu_quality_hd, wi6.M0(2131745205, null));
        t7 t7Var = this.d.q2;
        t7Var.q();
        gd7Var.setMinimumWidth(bm.M(196.0f));
        gd7Var.setTag(8);
        t7Var.b.addView(gd7Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) gd7Var.getLayoutParams();
        if (wi6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = bm.M(48.0f);
        gd7Var.setLayoutParams(layoutParams);
        gd7Var.setOnClickListener(new u6(t7Var, b2));
        this.w1 = this.d.q2.e(9, R.drawable.menu_feature_paid, wi6.M0(2131747323, null));
        this.d.q2.setFitSubItems(true);
        s62 s62Var = new s62(this, context, k0cVar, b3);
        this.Q = s62Var;
        s62Var.setFastScrollEnabled(1);
        s62Var.setFastScrollVisible(true);
        s62Var.getFastScroll().setAlpha(0.0f);
        s62Var.getFastScroll().a = false;
        s62Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        s62Var.getFastScroll().setClipToOutline(true);
        s62Var.getFastScroll().i0 = this.d.N0();
        i72 i72Var = new i72(this, context, z2);
        this.S = i72Var;
        s62Var.setAdapter(i72Var);
        s62Var.j(new y62(this, b4));
        ti9 b6 = s62Var.getRecycledViewPool().b(0);
        b6.b = (byte) 120;
        ArrayList arrayList2 = b6.a;
        while (arrayList2.size() > 120) {
            ho4.v(1, arrayList2);
        }
        this.Q.i(new g72(this));
        this.Q.i(new ks(this.Y0, b5));
        s62 s62Var2 = this.Q;
        e72 e72Var = new e72(this, s62Var2);
        this.f0 = e72Var;
        s62Var2.i(e72Var);
        i72 i72Var2 = this.S;
        for (int i2 = 0; i2 < 8; i2++) {
            i72Var2.h.add(i72Var2.M());
        }
        i72Var2.getClass();
        this.Q.setClipToPadding(false);
        this.Q.setItemAnimator(null);
        this.Q.setLayoutAnimation(null);
        this.Q.setVerticalScrollBarEnabled(false);
        r1c.H(this.Q, p0c.u5, k0cVar);
        addView(this.Q, o6f.d(-1, -1.0f, xw7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.Q.setOnScrollListener(new z62(this, null == true ? 1 : 0));
        r32 r32Var = new r32(this, this.X0, b3);
        this.R = r32Var;
        r32Var.O = new es0(this, b2);
        this.Q.setLayoutManager(r32Var);
        s62 s62Var3 = this.Q;
        vh vhVar = new vh(this, z2, k0cVar, b);
        this.D1 = vhVar;
        s62Var3.setOnItemClickListener(vhVar);
        this.Q.setOnItemLongClickListener(new g62(this, (byte) 2));
        gj9 gj9Var = new gj9(new cq6(this, (byte) 15));
        this.U = gj9Var;
        this.Q.k(gj9Var);
        s62 s62Var4 = this.Q;
        vx9 vx9Var = new vx9((Object) this, (byte) 23);
        int[] iArr = new int[5];
        for (int i3 = 0; i3 < 5; i3++) {
            iArr[i3] = 2 + i3;
        }
        pc5 pc5Var = new pc5(s62Var4, vx9Var, new rc5(iArr));
        this.a1 = pc5Var;
        s62 s62Var5 = this.Q;
        this.b1 = new tc5(s62Var5, pc5Var, new mnd((Object) this, (byte) 19));
        s62Var5.k(pc5Var.d);
        setBlur3Capture(this.Q);
        this.n = true;
        a64 a64Var = new a64(context, k0cVar);
        this.T = a64Var;
        a64Var.setText(wi6.M0(2131747777, null));
        a64Var.setOnTouchListener(null);
        a64Var.setTextSize(16);
        addView(a64Var, o6f.c(-2.0f, -1));
        if (this.s1) {
            a64Var.b();
        } else {
            a64Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        b72 b72Var = new b72(context, paint);
        this.g0 = b72Var;
        bm.X3(b72Var, false, 1.0f, true, false);
        b72Var.setBackgroundResource(R.drawable.system);
        b72Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        b72Var.setTextSize(1, 15.0f);
        b72Var.setTypeface(bm.o());
        b72Var.setAlpha(0.0f);
        b72Var.setTextColor(-1);
        b72Var.setPadding(bm.M(24.0f), bm.M(5.0f), bm.M(10.0f), bm.M(5.0f));
        ezVar.addView(b72Var, o6f.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        kd kdVar = new kd((byte) 11, context, (Object) this);
        this.v0 = kdVar;
        kdVar.setVisibility(8);
        kdVar.setAlpha(0.0f);
        ezVar.addView(kdVar, o6f.e(-1, xw7.J1, 83));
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
        ezVar.addView(textView2, o6f.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: e62
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d72 d72Var;
                d72 d72Var2;
                byte b7 = b3;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b7) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.Q1;
                        if (!chatAttachAlertPhotoLayout.i0 && (d72Var = chatAttachAlertPhotoLayout.e0) != null && d72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ChatAttachAlertPhotoLayout.N0(imageView, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, bm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, -bm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(a73.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView));
                                animatorSet.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        boolean z4 = ChatAttachAlertPhotoLayout.Q1;
                        if (chatAttachAlertPhotoLayout.e0 != null) {
                            chatAttachAlertPhotoLayout.I0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                            break;
                        }
                        break;
                    default:
                        boolean z5 = ChatAttachAlertPhotoLayout.Q1;
                        if (!chatAttachAlertPhotoLayout.E0 && (d72Var2 = chatAttachAlertPhotoLayout.e0) != null && d72Var2.isInited()) {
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
        eid eidVar = new eid(context);
        this.x0 = eidVar;
        eidVar.setVisibility(8);
        eidVar.setAlpha(0.0f);
        ezVar.addView(eidVar, o6f.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        eidVar.setDelegate(new g62(this, (byte) 3));
        ShutterButton shutterButton = new ShutterButton(context);
        shutterButton.b = new DecelerateInterpolator();
        shutterButton.x = new uva((Object) shutterButton, (byte) (null == true ? 1 : 0));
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
        shutterButton.f = wva.a;
        this.w0 = shutterButton;
        kdVar.addView(shutterButton, o6f.e(84, 84, 17));
        shutterButton.setDelegate(new q62(this, k0cVar, ezVar));
        shutterButton.setFocusable(true);
        shutterButton.setContentDescription(wi6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        kdVar.addView(imageView, o6f.e(48, 48, 21));
        final byte b7 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: e62
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d72 d72Var;
                d72 d72Var2;
                byte b72 = b7;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b72) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.Q1;
                        if (!chatAttachAlertPhotoLayout.i0 && (d72Var = chatAttachAlertPhotoLayout.e0) != null && d72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ChatAttachAlertPhotoLayout.N0(imageView2, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, bm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, -bm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(a73.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView2));
                                animatorSet.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        boolean z4 = ChatAttachAlertPhotoLayout.Q1;
                        if (chatAttachAlertPhotoLayout.e0 != null) {
                            chatAttachAlertPhotoLayout.I0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                            break;
                        }
                        break;
                    default:
                        boolean z5 = ChatAttachAlertPhotoLayout.Q1;
                        if (!chatAttachAlertPhotoLayout.E0 && (d72Var2 = chatAttachAlertPhotoLayout.e0) != null && d72Var2.isInited()) {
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
        imageView.setContentDescription(wi6.M0(2131754747, null));
        int i4 = 0;
        while (i4 < b7) {
            this.h0[i4] = new ImageView(context);
            this.h0[i4].setScaleType(ImageView.ScaleType.CENTER);
            this.h0[i4].setVisibility(4);
            this.v0.addView(this.h0[i4], o6f.e(48, 48, 51));
            ImageView imageView2 = this.h0[i4];
            final Object[] objArr = null == true ? 1 : 0;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: e62
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d72 d72Var;
                    d72 d72Var2;
                    byte b72 = objArr;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    byte b8 = 0;
                    switch (b72) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.Q1;
                            if (!chatAttachAlertPhotoLayout.i0 && (d72Var = chatAttachAlertPhotoLayout.e0) != null && d72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                    ChatAttachAlertPhotoLayout.N0(imageView22, nextFlashMode);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    Property property = View.TRANSLATION_Y;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, bm.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property, -bm.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(a73.f);
                                    animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView22));
                                    animatorSet.start();
                                    break;
                                }
                            }
                            break;
                        case 1:
                            boolean z4 = ChatAttachAlertPhotoLayout.Q1;
                            if (chatAttachAlertPhotoLayout.e0 != null) {
                                chatAttachAlertPhotoLayout.I0(null, false, false);
                                CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                                break;
                            }
                            break;
                        default:
                            boolean z5 = ChatAttachAlertPhotoLayout.Q1;
                            if (!chatAttachAlertPhotoLayout.E0 && (d72Var2 = chatAttachAlertPhotoLayout.e0) != null && d72Var2.isInited()) {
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
            this.h0[i4].setContentDescription("flash mode " + i4);
            i4++;
            b7 = 2;
        }
        TextView textView3 = new TextView(context);
        this.C0 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setText(wi6.M0(2131743747, null));
        textView3.setShadowLayer(bm.M(3.33333f), 0.0f, bm.M(0.666f), 1275068416);
        textView3.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        this.v0.addView(textView3, o6f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        s62 s62Var6 = new s62(this, context, k0cVar, null == true ? 1 : 0);
        this.K = s62Var6;
        s62Var6.setVerticalScrollBarEnabled(true);
        i72 i72Var3 = new i72(this, context, false);
        this.M = i72Var3;
        s62Var6.setAdapter(i72Var3);
        for (int i5 = 0; i5 < 8; i5++) {
            i72Var3.h.add(i72Var3.M());
        }
        s62Var6.setClipToPadding(false);
        s62Var6.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        s62Var6.setItemAnimator(null);
        s62Var6.setLayoutAnimation(null);
        s62Var6.setOverScrollMode(2);
        s62Var6.setVisibility(4);
        s62Var6.setAlpha(0.0f);
        ezVar.addView(s62Var6, o6f.c(80.0f, -1));
        ys ysVar = new ys((byte) 3, null == true ? 1 : 0, null == true ? 1 : 0);
        this.L = ysVar;
        s62Var6.setLayoutManager(ysVar);
        s62Var6.setOnItemClickListener(new m5((byte) 2));
    }

    public static void D0() {
        if (wy4.a().d == null) {
            MediaController.M();
        }
    }

    public static void N0(ImageView imageView, String str) {
        str.getClass();
        switch (str) {
            case "on":
                imageView.setImageResource(R.drawable.flash_on);
                imageView.setContentDescription(wi6.M0(2131754909, null));
                break;
            case "off":
                imageView.setImageResource(R.drawable.flash_off);
                imageView.setContentDescription(wi6.M0(2131754910, null));
                break;
            case "auto":
                imageView.setImageResource(R.drawable.flash_auto);
                imageView.setContentDescription(wi6.M0(2131754911, null));
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopScrollOffset() {
        return this.d.k0() + this.P1;
    }

    public static boolean i0() {
        HashMap hashMap = S1;
        if (hashMap.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (entry.getValue() instanceof xv6) {
                xv6 xv6Var = (xv6) entry.getValue();
                if (xv6Var.d() && xv6Var.i()) {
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
            ArrayList arrayList = T1;
            if (i >= arrayList.size()) {
                break;
            }
            Object obj = S1.get(arrayList.get(i));
            if (!TextUtils.isEmpty(obj instanceof xv6 ? ((xv6) obj).a : obj instanceof bw6 ? ((bw6) obj).I : null)) {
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
        HashMap hashMap = S1;
        if (hashMap.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if ((entry.getValue() instanceof xv6) && ((xv6) entry.getValue()).d()) {
                return true;
            }
        }
        return false;
    }

    public final void A0(boolean z) {
        if (!this.f1 || this.e0 == null) {
            return;
        }
        M0();
        e72 e72Var = this.f0;
        e72Var.m();
        e72Var.e = -1;
        d72 d72Var = this.e0;
        d72Var.setDelegate(null);
        d72Var.destroy(z, null);
        AnimatorSet animatorSet = this.d0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d0 = null;
        }
        this.e0 = null;
        bm.h3(new dz1(this, d72Var, (byte) 18), 300L);
        this.o0 = false;
    }

    public final boolean B0() {
        Activity X = bm.X(getContext());
        if (X == null) {
            X = this.d.k1.getParentActivity();
        }
        if (X != null) {
            return Build.VERSION.SDK_INT >= 33 ? (X.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && X.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true : X.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
        }
        return true;
    }

    @Override // i22
    public final void C() {
        d72 d72Var = this.e0;
        if (d72Var != null) {
            d72Var.setVisibility(8);
        }
        for (Map.Entry entry : S1.entrySet()) {
            if (entry.getValue() instanceof xv6) {
                ((xv6) entry.getValue()).getClass();
            }
        }
        this.S.f();
    }

    public final boolean C0() {
        pc5 pc5Var = this.a1;
        return pc5Var != null && pc5Var.g();
    }

    @Override // i22
    public final void D() {
        pc5 pc5Var = this.a1;
        if (pc5Var != null) {
            pc5Var.c();
        }
        this.c0 = true;
        byte b = 0;
        boolean z = ((this.d.I1 instanceof q72) || this.n0) ? false : true;
        if (!z) {
            s62 s62Var = this.Q;
            int childCount = s62Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                if (s62Var.getChildAt(i) instanceof fi8) {
                    M0();
                    break;
                } else {
                    this.f0.m();
                    i++;
                }
            }
        }
        ViewPropertyAnimator viewPropertyAnimator = this.O1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator withEndAction = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(a73.j).withEndAction(new f62(this, b));
        this.O1 = withEndAction;
        withEndAction.start();
        if (!z) {
            J0();
            return;
        }
        d72 d72Var = this.e0;
        A0(true);
        if (d72Var != null) {
            d72Var.setVisibility(4);
        }
    }

    @Override // i22
    public final void E(float f) {
        d72 d72Var = this.e0;
        if (d72Var != null) {
            d72Var.setAlpha(f);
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

    public final int E0() {
        u22 u22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = u22Var.k1;
        return ((eVar instanceof zv1) && ((zv1) eVar).h4 == 5) ? eVar.getMessagesController().n4.x0.f() - ((zv1) u22Var.k1).N6.size() : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:22|(1:24)|(1:29)|(6:31|(5:33|(1:35)|36|(1:38)|(1:40))|98|42|(1:97)|46)(1:99)|(1:96)(1:51)|52|53|54|55|(4:57|58|(2:60|61)|63)|64|65|66|67|68|69) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (xr1.u(r13) != false) goto L37;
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
    public final void F0(int i, Intent intent, String str) {
        String str2;
        String str3;
        Throwable th;
        MediaMetadataRetriever mediaMetadataRetriever;
        int i2;
        int i3;
        u22 u22Var = this.d;
        boolean z = u22Var.W0;
        org.telegram.ui.ActionBar.e eVar = u22Var.k1;
        if (z) {
            return;
        }
        Q1 = true;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        if (i == 0) {
            PhotoViewer.s0().U1(eVar.getParentActivity(), null, this.c);
            PhotoViewer s0 = PhotoViewer.s0();
            int i4 = u22Var.W2;
            boolean z2 = u22Var.X2;
            s0.h = i4;
            s0.n = z2;
            Pair P0 = bm.P0(str);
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
                    int i6 = U1;
                    U1 = i6 - 1;
                    xv6 xv6Var = new xv6(i6, str, ((Integer) P0.first).intValue(), false, i5, i3);
                    xv6Var.m(P0);
                    xv6Var.L = true;
                    I0(xv6Var, false, true);
                    return;
                }
            } catch (Exception unused2) {
                i2 = 0;
            }
            int i52 = i2;
            int i62 = U1;
            U1 = i62 - 1;
            xv6 xv6Var2 = new xv6(i62, str, ((Integer) P0.first).intValue(), false, i52, i3);
            xv6Var2.m(P0);
            xv6Var2.L = true;
            I0(xv6Var2, false, true);
            return;
        }
        if (i == 2) {
            if (l21.a) {
                zf4.b("pic path " + str);
            }
            if (intent != null && str != null && xr1.u(str)) {
                intent = null;
            }
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    if (l21.a) {
                        zf4.b("video record uri " + data.toString());
                    }
                    str2 = bm.V0(data);
                    if (l21.a) {
                        zf4.b("resolved path = " + str2);
                    }
                    if (str2 != null) {
                    }
                }
                str2 = str;
                if (!(eVar instanceof zv1) || !((zv1) eVar).z()) {
                    bm.e(str);
                }
                str3 = null;
            } else {
                str2 = null;
                str3 = str;
            }
            String str4 = (str2 == null && str3 != null && xr1.u(str3)) ? str3 : str2;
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
                Bitmap q = pia.q(1, str4);
                File file = new File(uf4.B(4), "-2147483648_" + hqa.p() + ".jpg");
                q.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file));
                hqa.z();
                int i7 = U1;
                U1 = i7 - 1;
                xv6 xv6Var3 = new xv6(i7, str4, 0, true, q.getWidth(), q.getHeight());
                xv6Var3.E = (int) r13;
                xv6Var3.c = file.getAbsolutePath();
                I0(xv6Var3, false, true);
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
            Bitmap q2 = pia.q(1, str4);
            File file2 = new File(uf4.B(4), "-2147483648_" + hqa.p() + ".jpg");
            q2.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file2));
            hqa.z();
            int i72 = U1;
            U1 = i72 - 1;
            xv6 xv6Var32 = new xv6(i72, str4, 0, true, q2.getWidth(), q2.getHeight());
            xv6Var32.E = (int) r13;
            xv6Var32.c = file2.getAbsolutePath();
            I0(xv6Var32, false, true);
        }
    }

    public final void G0(boolean z) {
        d72 d72Var;
        d72 d72Var2 = this.e0;
        if (d72Var2 == null || this.d0 != null) {
            return;
        }
        u22 u22Var = this.d;
        if (u22Var.N) {
            return;
        }
        d72Var2.initTexture();
        boolean P0 = P0();
        int i = 0;
        TextView textView = this.C0;
        if (P0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        boolean isEmpty = R1.isEmpty();
        TextView textView2 = this.B0;
        s62 s62Var = this.K;
        if (isEmpty) {
            textView2.setVisibility(4);
            s62Var.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            s62Var.setVisibility(0);
        }
        if (u22Var.i0().w && isFocusable()) {
            u22Var.i0().l();
        }
        eid eidVar = this.x0;
        eidVar.setVisibility(0);
        eidVar.setAlpha(0.0f);
        kd kdVar = this.v0;
        kdVar.setVisibility(0);
        kdVar.setTag(null);
        int[] iArr = this.r0;
        iArr[0] = 0;
        int i2 = this.W0;
        iArr[1] = i2;
        byte b = 2;
        iArr[2] = (i2 << 1) + this.Y0.b;
        this.I1 = 0.0f;
        this.H1 = true;
        d72 d72Var3 = this.e0;
        if (d72Var3 != null) {
            d72Var3.setFpsLimit(-1);
        }
        u22Var.j(this);
        bm.m3(u22Var, false);
        setAlertKeepScreenOn(true);
        s62 s62Var2 = this.Q;
        ImageView[] imageViewArr = this.h0;
        if (z) {
            setCameraOpenProgress(0.0f);
            this.p0 = true;
            if (s62Var2 != null) {
                s62Var2.invalidate();
            }
            this.A1.d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(kdVar, (Property<kd, Float>) property, 1.0f));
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
            animatorSet.setInterpolator(a73.f);
            animatorSet.addListener(new r62(this, b));
            animatorSet.start();
        } else {
            setCameraOpenProgress(1.0f);
            kdVar.setAlpha(1.0f);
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
            u22Var.d3.T();
            d72 d72Var4 = this.e0;
            if (d72Var4 != null) {
                d72Var4.setSystemUiVisibility(1028);
            }
        }
        this.n0 = true;
        e72 e72Var = this.f0;
        if (e72Var != null) {
            e72Var.e = -1;
        }
        d72 d72Var5 = this.e0;
        if (d72Var5 != null) {
            d72Var5.setImportantForAccessibility(2);
        }
        s62Var2.setImportantForAccessibility(4);
        s62Var2.invalidate();
        if (nf6.e(360928) || (d72Var = this.e0) == null || !d72Var.isInited()) {
            return;
        }
        this.e0.showTexture(true, z);
    }

    public final void H0() {
        if (hqa.t0) {
            G0(true);
            return;
        }
        u22 u22Var = this.d;
        o22 o22Var = u22Var.d3;
        if (o22Var != null) {
            o22Var.E0(0, false, true, 0, 0, 0L, u22Var.w0(), false, 0L);
        }
    }

    @Override // i22
    public final void I(boolean z) {
        l0();
        d72 d72Var = this.e0;
        if (d72Var != null) {
            d72Var.invalidateOutline();
            this.e0.invalidate();
        }
    }

    public final void I0(xv6 xv6Var, boolean z, boolean z2) {
        int i;
        zv1 zv1Var;
        zv1 zv1Var2;
        int i2;
        List<Object> list;
        ArrayList arrayList = R1;
        u22 u22Var = this.d;
        if (xv6Var != null) {
            int i3 = xv6Var.C;
            arrayList.add(xv6Var);
            S1.put(Integer.valueOf(i3), xv6Var);
            T1.add(Integer.valueOf(i3));
            u22Var.m1(0);
            this.S.f();
            this.M.f();
            if (!z2 && arrayList.size() > 1) {
                a1(false);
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
        org.telegram.ui.ActionBar.e eVar = u22Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = u22Var.k1;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        if (eVar != null) {
            PhotoViewer.s0().U1(eVar.getParentActivity(), null, this.c);
            PhotoViewer.s0().V1(u22Var);
            PhotoViewer s0 = PhotoViewer.s0();
            int i4 = u22Var.W2;
            boolean z3 = u22Var.X2;
            s0.h = i4;
            s0.n = z3;
            if (u22Var.G0 && u22Var.H0) {
                zv1Var = (zv1) eVar2;
                i = 11;
            } else {
                if (u22Var.Z1 != 0) {
                    i = 1;
                } else if (eVar2 instanceof zv1) {
                    zv1Var = (zv1) eVar2;
                    i = 2;
                } else {
                    i = 5;
                }
                zv1Var = null;
            }
            boolean z4 = u22Var.I0;
            if (z4) {
                i = 13;
                zv1Var2 = null;
            } else {
                zv1Var2 = zv1Var;
            }
            int i5 = i;
            if (u22Var.Z1 != 0 || z4) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(xv6Var);
                i2 = 0;
                list = arrayList2;
            } else {
                List<Object> allPhotosArray = getAllPhotosArray();
                i2 = arrayList.size() - 1;
                list = allPhotosArray;
            }
            List<Object> list2 = list;
            tu5 tu5Var = u22Var.R0;
            if (tu5Var != null && xv6Var != null) {
                tu5Var.e = xv6Var.b;
            }
            PhotoViewer.s0().p1(list2, i2, i5, false, new t62(this, z), zv1Var2);
            PhotoViewer.s0().H1(u22Var.R0);
            if (u22Var.H0) {
                PhotoViewer.s0().V(null, null, false, u22Var.K0);
                PhotoViewer.s0().v1();
            }
        }
    }

    @Override // i22
    public final void J(int i) {
        TLRPC.Chat g0;
        boolean z;
        boolean z2;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        u22 u22Var = this.d;
        if (i == 8) {
            u22Var.T0(!u22Var.h1, true);
            this.y1.a(!u22Var.h1, true);
            dxa dxaVar = u22Var.h2;
            if (dxaVar != null) {
                dxaVar.v(true);
            }
            t7 t7Var = u22Var.q2;
            if (t7Var != null) {
                t7Var.p();
                return;
            }
            return;
        }
        if ((i == 0 || i == 1) && u22Var.W2 > 0 && T1.size() > 1 && (g0 = u22Var.g0()) != null && !bf2.N(g0) && g0.slowmode_enabled) {
            dk.L(getContext(), wi6.M0(2131744865, null), wi6.M0(2131744857, null), null, null, this.c).o();
            return;
        }
        k0c k0cVar = this.c;
        HashMap hashMap = S1;
        final byte b = 0;
        if (i == 0) {
            fc7 fc7Var = u22Var.L2;
            org.telegram.ui.ActionBar.e eVar = u22Var.k1;
            if (fc7Var == null && (eVar instanceof zv1) && ((zv1) eVar).U7()) {
                dk.I(getContext(), ((zv1) eVar).a(), new g62(this, b), k0cVar);
                return;
            } else {
                dk.X(u22Var.N2, u22Var.j0(), u22Var.e0() + hashMap.size(), new cqc(this) { // from class: h62
                    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                    {
                        this.b = this;
                    }

                    @Override // cqc
                    public final void a(Object obj) {
                        byte b2 = b;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                        Long l = (Long) obj;
                        switch (b2) {
                            case 0:
                                boolean z3 = ChatAttachAlertPhotoLayout.Q1;
                                u22 u22Var2 = chatAttachAlertPhotoLayout.d;
                                u22Var2.C();
                                u22Var2.d3.E0(7, false, true, 0, 0, 0L, u22Var2.w0(), false, l.longValue());
                                break;
                            default:
                                boolean z4 = ChatAttachAlertPhotoLayout.Q1;
                                u22 u22Var3 = chatAttachAlertPhotoLayout.d;
                                u22Var3.C();
                                u22Var3.d3.E0(4, true, true, 0, 0, 0L, u22Var3.w0(), false, l.longValue());
                                break;
                        }
                    }
                });
                return;
            }
        }
        if (i == 1) {
            fc7 fc7Var2 = u22Var.L2;
            org.telegram.ui.ActionBar.e eVar2 = u22Var.k1;
            if (fc7Var2 == null && (eVar2 instanceof zv1) && ((zv1) eVar2).U7()) {
                dk.I(getContext(), ((zv1) eVar2).a(), new g62(this, c4 == true ? 1 : 0), k0cVar);
                return;
            }
            int i2 = u22Var.N2;
            long j0 = u22Var.j0();
            int e0 = u22Var.e0() + hashMap.size();
            final char c5 = c3 == true ? 1 : 0;
            dk.X(i2, j0, e0, new cqc(this) { // from class: h62
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // cqc
                public final void a(Object obj) {
                    byte b2 = c5;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    Long l = (Long) obj;
                    switch (b2) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.Q1;
                            u22 u22Var2 = chatAttachAlertPhotoLayout.d;
                            u22Var2.C();
                            u22Var2.d3.E0(7, false, true, 0, 0, 0L, u22Var2.w0(), false, l.longValue());
                            break;
                        default:
                            boolean z4 = ChatAttachAlertPhotoLayout.Q1;
                            u22 u22Var3 = chatAttachAlertPhotoLayout.d;
                            u22Var3.C();
                            u22Var3.d3.E0(4, true, true, 0, 0, 0L, u22Var3.w0(), false, l.longValue());
                            break;
                    }
                }
            });
            return;
        }
        i72 i72Var = this.S;
        s62 s62Var = this.Q;
        if (i == 3) {
            q72 q72Var = u22Var.w1;
            if (q72Var != null) {
                q72Var.g0();
            }
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((xv6) ((Map.Entry) it.next()).getValue()).M) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            final boolean z3 = !z2;
            bm.h3(new Runnable(this) { // from class: i62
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
                            boolean z5 = ChatAttachAlertPhotoLayout.Q1;
                            u22 u22Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.t1;
                            c8Var.setText(wi6.M0(z4 ? 2131751386 : 2131751110, null));
                            if (!z4) {
                                c8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                u22Var2.q2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    u22Var2.q2.S(6);
                                    break;
                                }
                            } else {
                                c8Var.setIcon(R.drawable.msg_spoiler_off);
                                u22Var2.q2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    u22Var2.q2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.Q1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.v1;
                            c8Var2.setText(wi6.M0(z4 ? 2131745204 : 2131745205, null));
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
                if (entry.getValue() instanceof xv6) {
                    xv6 xv6Var = (xv6) entry.getValue();
                    xv6Var.M = z3;
                    xv6Var.R = false;
                    arrayList.add(Integer.valueOf(xv6Var.C));
                }
            }
            s62Var.P(new j62(b, arrayList, z3));
            if (u22Var.H1 != this) {
                i72Var.f();
            }
            q72 q72Var2 = u22Var.w1;
            if (q72Var2 != null) {
                q72Var2.M.invalidate();
                return;
            }
            return;
        }
        if (i == 2) {
            q72 q72Var3 = u22Var.w1;
            if (q72Var3 != null) {
                q72Var3.g0();
            }
            Iterator it2 = hashMap.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((xv6) ((Map.Entry) it2.next()).getValue()).c()) {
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
            bm.h3(new Runnable(this) { // from class: i62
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
                            boolean z5 = ChatAttachAlertPhotoLayout.Q1;
                            u22 u22Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.t1;
                            c8Var.setText(wi6.M0(z42 ? 2131751386 : 2131751110, null));
                            if (!z42) {
                                c8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                u22Var2.q2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    u22Var2.q2.S(6);
                                    break;
                                }
                            } else {
                                c8Var.setIcon(R.drawable.msg_spoiler_off);
                                u22Var2.q2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    u22Var2.q2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.Q1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.v1;
                            c8Var2.setText(wi6.M0(z42 ? 2131745204 : 2131745205, null));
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
                if (entry2.getValue() instanceof xv6) {
                    xv6 xv6Var2 = (xv6) entry2.getValue();
                    xv6Var2.z = Boolean.valueOf(z4);
                    xv6Var2.R = false;
                    arrayList2.add(Integer.valueOf(xv6Var2.C));
                }
            }
            s62Var.P(new j62(c == true ? 1 : 0, arrayList2, z4));
            if (u22Var.H1 != this) {
                i72Var.f();
            }
            q72 q72Var4 = u22Var.w1;
            if (q72Var4 != null) {
                q72Var4.M.invalidate();
                return;
            }
            return;
        }
        if (i != 4) {
            if (i == 7) {
                u22Var.s1(u22Var.H1 != u22Var.w1);
                return;
            }
            if (i == 9) {
                fbb.l1(getContext(), getStarsPrice(), true, new c(this, (byte) 28), this.c);
                return;
            }
            if (i >= 10) {
                pc5 pc5Var = this.a1;
                if (pc5Var != null) {
                    pc5Var.c();
                }
                px4 px4Var = (px4) this.n1.get(i - 10);
                this.l1 = px4Var;
                px4 px4Var2 = this.m1;
                TextView textView = this.O;
                if (px4Var == px4Var2) {
                    textView.setText(wi6.M0(2131752194, null));
                } else {
                    textView.setText(px4Var.c);
                }
                u22Var.E(true);
                i72Var.f();
                this.M.f();
                this.R.g1(0, -(s62Var.getPaddingTop() - getTopScrollOffset()));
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
                byte b2 = u22Var.Z1;
                org.telegram.ui.ActionBar.e eVar3 = u22Var.k1;
                if (b2 != 0) {
                    eVar3.startActivityForResult(createChooser, 14);
                } else {
                    eVar3.startActivityForResult(createChooser, 1);
                }
            } else {
                Intent intent3 = new Intent("android.intent.action.PICK");
                intent3.setType("image/*");
                byte b3 = u22Var.Z1;
                org.telegram.ui.ActionBar.e eVar4 = u22Var.k1;
                if (b3 != 0) {
                    eVar4.startActivityForResult(intent3, 14);
                } else {
                    eVar4.startActivityForResult(intent3, 1);
                }
            }
            u22Var.V(true);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void J0() {
        try {
            if (this.e0 != null) {
                CameraController.getInstance().stopPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // i22
    public final void K() {
        u22 u22Var = this.d;
        k0(u22Var != null && (u22Var.k1 instanceof zv1));
    }

    public final void K0() {
        if (this.d.W0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.h0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(a73.f).start();
        }
        ViewPropertyAnimator duration = this.D0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        a73 a73Var = a73.f;
        duration.setInterpolator(a73Var).start();
        this.C0.animate().alpha(1.0f).setDuration(150L).setInterpolator(a73Var).start();
        bm.V3(this.g0, false);
        bm.r(this.t0);
        this.t0 = null;
        bm.O3(bm.X(getContext()));
    }

    public final void L0() {
        try {
            k0(false);
            if (this.e0 != null) {
                CameraController.getInstance().startPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // i22
    public final void M() {
        pc5 pc5Var = this.a1;
        if (pc5Var != null) {
            pc5Var.c();
        }
        ShutterButton shutterButton = this.w0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.i1;
        d72 d72Var = this.e0;
        wva wvaVar = wva.a;
        wva wvaVar2 = wva.b;
        if (z) {
            if (d72Var != null && shutterButton.getState() == wvaVar2) {
                shutterButton.a(wvaVar);
            }
            this.i1 = false;
            return;
        }
        if (d72Var != null && shutterButton.getState() == wvaVar2) {
            K0();
            CameraController.getInstance().stopVideoRecording(this.e0.getCameraSession(), false);
            shutterButton.a(wvaVar);
        }
        if (this.n0) {
            r0(false);
        }
        A0(true);
    }

    public final void M0() {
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
    @Override // i22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(int i, int i2) {
        this.j1 = true;
        if (C0() && (i != this.d1 || i2 != this.e1)) {
            this.a1.c();
        }
        this.d1 = i;
        this.e1 = i2;
        int i3 = this.X0;
        boolean C0 = C0();
        byte b = 3;
        u22 u22Var = this.d;
        if (!C0) {
            this.X0 = Math.max(2, Math.min(6, ((u22Var.m() || u22Var.o()) ? 4 : 3) + pk7.e1().getInt("attachGridColumnsChange", 0)));
        }
        this.P1 = bm.M(48.0f) + u22Var.T.e;
        s62 s62Var = this.Q;
        ((FrameLayout.LayoutParams) s62Var.getLayoutParams()).topMargin = -this.P1;
        int M = bm.M(2.0f);
        int i4 = this.X0;
        int t0 = t0(i4);
        q22 q22Var = this.Y0;
        q22Var.b(i, M, i4, t0);
        this.W0 = q22Var.c;
        if (i3 != this.X0) {
            bm.g3(new f62(this, b));
        }
        this.R.x1(this.X0);
        int N0 = u22Var.N0();
        int y0 = y0(this.X0, this.W0, i2);
        if (this.V != y0 && !C0()) {
            this.V = y0;
            this.S.f();
        }
        int M2 = (((u22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) + N0) - bm.M(52.0f)) + this.P1;
        if (M2 < 0) {
            M2 = 0;
        }
        int i5 = q22Var.d;
        int i6 = q22Var.e;
        if (s62Var.getPaddingTop() == M2) {
            if (s62Var.getPaddingBottom() == bm.M(48.0f) + this.f) {
                if (s62Var.getPaddingLeft() == i5) {
                }
            }
        }
        s62Var.setPadding(i5, M2, i6, bm.M(48.0f) + this.f);
        this.O.setTextSize(17.0f);
        this.j1 = false;
    }

    @Override // i22
    public final void O() {
        u22 u22Var = this.d;
        if (!u22Var.isShowing() || u22Var.N || PhotoViewer.s0().W0()) {
            return;
        }
        k0(false);
    }

    public final void O0(int i, final boolean z) {
        PhotoViewer s0 = PhotoViewer.s0();
        if (i == -1) {
            i = s0.O4;
        }
        AbstractList abstractList = s0.g7;
        if (abstractList == null || abstractList.isEmpty() || i >= abstractList.size() || !(abstractList.get(i) instanceof xv6) || !((xv6) abstractList.get(i)).M) {
            return;
        }
        final xv6 xv6Var = (xv6) abstractList.get(i);
        this.Q.P(new dw2() { // from class: m62
            @Override // dw2
            public final void accept(Object obj) {
                View view = (View) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.Q1;
                if (view instanceof li8) {
                    li8 li8Var = (li8) view;
                    if (li8Var.getPhotoEntry() == xv6Var) {
                        li8Var.g(z, Float.valueOf(250.0f));
                        li8Var.j(ChatAttachAlertPhotoLayout.this.getStarsPrice(), ChatAttachAlertPhotoLayout.S1.size() > 1);
                    }
                }
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
    
        if (((zv1) r2).z() == false) goto L45;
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
    @Override // i22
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
        u22 u22Var = this.d;
        if (i > 1) {
            fc7 fc7Var = u22Var.L2;
            t7 t7Var = u22Var.q2;
            if (fc7Var == null) {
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
                        u22Var.q2.u(4);
                    }
                    c8 c8Var = this.u1;
                    if (i <= 1) {
                        u22Var.q2.S(5);
                        u22Var.q2.S(7);
                        c8Var.setText(wi6.M0(2131745219, null));
                    } else {
                        u22Var.q2.u(5);
                        u22Var.q2.u(7);
                        if (i != 0) {
                            c8Var.setText(wi6.M0(2131745220, null));
                        }
                    }
                    if (i > 0 && getStarsPrice() <= 0) {
                        if (u22Var != null) {
                            org.telegram.ui.ActionBar.e eVar2 = u22Var.k1;
                            if (eVar2 instanceof zv1) {
                            }
                        }
                        z3 = true;
                        if (i > 0 || u22Var == null) {
                            j = 0;
                        } else {
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u22Var.p1;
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
                                                CharSequence charSequence = ((xv6) selectedPhotos.get(selectedPhotosOrder.get(i6))).a;
                                                String charSequence2 = charSequence == null ? "" : charSequence.toString();
                                                if (u22Var.i0() != null && TextUtils.isEmpty(charSequence2) && i5 == 0) {
                                                    charSequence2 = u22Var.i0().getText().toString();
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
                                    if (z6 && (u22Var.k1 instanceof zv1)) {
                                        z4 = true;
                                        if (i > 0 && u22Var != null) {
                                            eVar = u22Var.k1;
                                            if ((eVar instanceof zv1) && bf2.V(((zv1) eVar).e) && (chatFull = ((zv1) eVar).u8) != null && chatFull.paid_media_allowed) {
                                                z5 = true;
                                                if (z3) {
                                                    String M0 = wi6.M0(2131751110, null);
                                                    c8 c8Var2 = this.t1;
                                                    c8Var2.setText(M0);
                                                    c8Var2.setAnimatedIcon(R.raw.photo_spoiler);
                                                    u22Var.q2.u(3);
                                                } else if (u22Var != null) {
                                                    u22Var.q2.S(3);
                                                }
                                                if (u22Var != null) {
                                                    t7 t7Var2 = u22Var.q2;
                                                    if (getSelectedPhotosCount() == i) {
                                                        int selectedPhotosHighQualityCount = getSelectedPhotosHighQualityCount();
                                                        c8 c8Var3 = this.v1;
                                                        if (selectedPhotosHighQualityCount > 0) {
                                                            c8Var3.setText(wi6.M0(2131745204, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_sd);
                                                        } else {
                                                            c8Var3.setText(wi6.M0(2131745205, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_hd);
                                                        }
                                                        t7Var2.S(2);
                                                    } else {
                                                        t7Var2.u(2);
                                                    }
                                                }
                                                gd7 gd7Var = this.y1;
                                                if (z4) {
                                                    gd7Var.setVisibility(8);
                                                } else {
                                                    gd7Var.setVisibility(0);
                                                }
                                                if ((!z3 || z4) && (z2 || z)) {
                                                    u22Var.q2.S(6);
                                                } else {
                                                    u22Var.q2.u(6);
                                                }
                                                if (z5) {
                                                    u22Var.q2.u(9);
                                                    return;
                                                }
                                                c8 c8Var4 = this.w1;
                                                if (c8Var4 != null) {
                                                    long starsPrice = getStarsPrice();
                                                    if (starsPrice > j) {
                                                        c8Var4.setText(wi6.M0(2131747321, null));
                                                        c8Var4.setSubtext(wi6.G((int) starsPrice, "Stars", new Object[0]));
                                                    } else {
                                                        c8Var4.setText(wi6.M0(2131747323, null));
                                                        c8Var4.setSubtext(null);
                                                    }
                                                }
                                                this.Q.P(new d62(b));
                                                u22Var.q2.S(9);
                                                return;
                                            }
                                        }
                                        z5 = false;
                                        if (z3) {
                                        }
                                        if (u22Var != null) {
                                        }
                                        gd7 gd7Var2 = this.y1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        u22Var.q2.S(6);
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
                                    eVar = u22Var.k1;
                                    if (eVar instanceof zv1) {
                                        z5 = true;
                                        if (z3) {
                                        }
                                        if (u22Var != null) {
                                        }
                                        gd7 gd7Var22 = this.y1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        u22Var.q2.S(6);
                                        if (z5) {
                                        }
                                    }
                                }
                                z5 = false;
                                if (z3) {
                                }
                                if (u22Var != null) {
                                }
                                gd7 gd7Var222 = this.y1;
                                if (z4) {
                                }
                                if (z3) {
                                }
                                u22Var.q2.S(6);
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
                        if (u22Var != null) {
                        }
                        gd7 gd7Var2222 = this.y1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        u22Var.q2.S(6);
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
                    if (u22Var != null) {
                    }
                    gd7 gd7Var22222 = this.y1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    u22Var.q2.S(6);
                    if (z5) {
                    }
                } else {
                    t7Var.S(1);
                    z2 = true;
                    if (i != 0) {
                    }
                    c8 c8Var5 = this.u1;
                    if (i <= 1) {
                    }
                    if (i > 0) {
                        if (u22Var != null) {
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
                        if (u22Var != null) {
                        }
                        gd7 gd7Var222222 = this.y1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        u22Var.q2.S(6);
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
                    if (u22Var != null) {
                    }
                    gd7 gd7Var2222222 = this.y1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    u22Var.q2.S(6);
                    if (z5) {
                    }
                }
            }
        }
        t7 t7Var3 = u22Var.q2;
        t7 t7Var4 = u22Var.q2;
        t7Var3.u(0);
        if (i == 0) {
            t7Var4.S(4);
            t7Var4.u(1);
        } else if (this.L0 && getStarsPrice() <= 0 && u22Var.L2 == null) {
            t7Var4.S(1);
            z = false;
            z2 = true;
            if (i != 0) {
            }
            c8 c8Var52 = this.u1;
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
            if (u22Var != null) {
            }
            gd7 gd7Var22222222 = this.y1;
            if (z4) {
            }
            if (z3) {
            }
            u22Var.q2.S(6);
            if (z5) {
            }
        } else {
            t7Var4.u(1);
        }
        z = false;
        z2 = false;
        if (i != 0) {
        }
        c8 c8Var522 = this.u1;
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
        if (u22Var != null) {
        }
        gd7 gd7Var222222222 = this.y1;
        if (z4) {
        }
        if (z3) {
        }
        u22Var.q2.S(6);
        if (z5) {
        }
    }

    public final boolean P0() {
        if (this.K0) {
            return true;
        }
        u22 u22Var = this.d;
        if (u22Var.G0) {
            return false;
        }
        return (u22Var.k1 instanceof zv1) || u22Var.c2 || u22Var.Z1 == 2;
    }

    @Override // i22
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

    public final void Q0(zc0 zc0Var, TLRPC.VideoSize videoSize, long j) {
        u22 u22Var = this.d;
        xc0 xc0Var = new xc0(u22Var.V0, u22Var.R0);
        tu5 tu5Var = u22Var.R0;
        xc0Var.Q = tu5Var == null || tu5Var.c != 2;
        u22Var.k1.presentFragment(xc0Var);
        if (zc0Var != null) {
            xc0Var.s0(zc0Var);
        }
        if (videoSize != null) {
            xc0Var.t0(videoSize);
        }
        if (j != 0) {
            xc0Var.r0(j);
        }
        xc0Var.I = new n11((Object) this, (Object) xc0Var, (byte) 25);
    }

    public final void R0() {
        u22 u22Var = this.d;
        if (!u22Var.g3 && this.H0 && CameraView.isCameraAllowed()) {
            if (this.e0 == null) {
                boolean z = !nf6.e(360928);
                Context context = getContext();
                Boolean bool = this.A0;
                d72 d72Var = new d72(this, context, bool != null ? bool.booleanValue() : u22Var.Y2, z);
                this.e0 = d72Var;
                org.telegram.ui.ActionBar.e eVar = u22Var.k1;
                d72Var.setRecordFile(bm.t0((eVar instanceof zv1) && ((zv1) eVar).z()));
                this.e0.setFocusable(true);
                this.e0.setFpsLimit(30);
                this.e0.setOutlineProvider(new km0(this, (byte) 4));
                this.e0.setClipToOutline(true);
                this.e0.setContentDescription(wi6.M0(2131754847, null));
                ez ezVar = u22Var.b;
                d72 d72Var2 = this.e0;
                int indexOfChild = ezVar.indexOfChild(u22Var.d) + 1;
                int i = this.W0;
                ezVar.addView(d72Var2, indexOfChild, new FrameLayout.LayoutParams(i, i));
                this.e0.setDelegate(new w62(this));
                this.e0.setAlpha(this.H0 ? 1.0f : 0.2f);
                this.e0.setEnabled(this.H0);
                if (this.c0) {
                    this.e0.setVisibility(8);
                }
                if (!this.n0) {
                    l0();
                }
                s62 s62Var = this.Q;
                if (s62Var != null) {
                    s62Var.invalidate();
                }
                invalidate();
            }
            eid eidVar = this.x0;
            if (eidVar != null) {
                eidVar.b(false, 0.0f);
                this.N0 = 0.0f;
            }
            if (this.n0) {
                return;
            }
            this.e0.setTranslationX(this.j0[0]);
        }
    }

    public final void S0(boolean z) {
        eid eidVar = this.x0;
        byte b = 1;
        if (eidVar.getTag() != null && z) {
            Runnable runnable = this.z0;
            if (runnable != null) {
                bm.r(runnable);
            }
            f62 f62Var = new f62(this, b);
            this.z0 = f62Var;
            bm.h3(f62Var, 2000L);
            return;
        }
        if (eidVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.y0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            eidVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.y0 = animatorSet2;
            animatorSet2.setDuration(180L);
            this.y0.playTogether(ObjectAnimator.ofFloat(eidVar, (Property<eid, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.y0.addListener(new r62(this, b));
            this.y0.start();
            if (z) {
                f62 f62Var2 = new f62(this, (byte) 2);
                this.z0 = f62Var2;
                bm.h3(f62Var2, 2000L);
            }
        }
    }

    @Override // i22
    public final void T(i22 i22Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.O1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.N.setVisibility(0);
        boolean z = i22Var instanceof q72;
        TextView textView = this.O;
        if (z) {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(a73.j);
            this.O1 = interpolator;
            interpolator.start();
        } else {
            q0();
            textView.setAlpha(1.0f);
        }
        u22 u22Var = this.d;
        u22Var.g2.setTitle("");
        u22Var.E(true);
        if (!z) {
            this.R.g1(0, 0);
        }
        l0();
        L0();
    }

    public final void T0() {
        lh9 lh9Var;
        s62 s62Var = this.Q;
        if (s62Var.getScrollState() != 0 || s62Var.isLayoutRequested()) {
            return;
        }
        u22 u22Var = this.d;
        int q0 = u22Var.q0();
        int i = u22Var.s;
        if (((u22Var.f3.b[0] - i) - q0) + i >= u22Var.N0() || (lh9Var = (lh9) s62Var.N(0)) == null) {
            return;
        }
        View view = lh9Var.a;
        if (view.getTop() > getTopScrollOffset()) {
            s62Var.C0(0, view.getTop() - getTopScrollOffset(), null);
        }
    }

    @Override // i22
    public final void U() {
        this.c0 = false;
        d72 d72Var = this.e0;
        if (d72Var != null) {
            d72Var.setVisibility(0);
        }
        if (this.G0) {
            this.G0 = false;
            k0(true);
        }
    }

    public final void U0() {
        List list;
        x62 x62Var = this.N;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = x62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.H0) {
            if (this.o1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean P0 = P0();
                sy4 sy4Var = this.o1;
                list = P0 ? sy4Var.h : sy4Var.i;
            }
            ArrayList arrayList = new ArrayList(list);
            this.n1 = arrayList;
            Collections.sort(arrayList, new p01(list, (byte) 2));
        } else {
            this.n1 = new ArrayList();
        }
        boolean isEmpty = this.n1.isEmpty();
        TextView textView = this.O;
        if (isEmpty) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.P, (Drawable) null);
            int size = this.n1.size();
            for (int i = 0; i < size; i++) {
                px4 px4Var = (px4) this.n1.get(i);
                wc wcVar = new wc(getContext(), V1.I(px4Var.d), px4Var.c, px4Var.e.length, this.c);
                x62Var.getPopupLayout().addView(wcVar);
                wcVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
            }
        }
        this.d.E(true);
    }

    @Override // i22
    public final void V() {
        this.Q.E0(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(View view, float f) {
        if (view instanceof mc5) {
            if (!C0()) {
                ((mc5) view).a(1.0f, f);
            } else if (view.getWidth() > 0) {
                ((mc5) view).a(this.a1.c.B / view.getWidth(), f);
            }
        }
    }

    public final void W0() {
        float s0 = s0();
        s62 s62Var = this.Q;
        int childCount = s62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            V0(s62Var.getChildAt(i), s0);
        }
    }

    public final void X0() {
        s62 s62Var = this.Q;
        if (s62Var != null) {
            for (int i = 0; i < s62Var.getChildCount(); i++) {
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof li8) {
                    ((li8) childAt).a.invalidate();
                }
            }
        }
    }

    public final void Y0() {
        ArrayList arrayList;
        if (this.d.k1 instanceof zv1) {
            s62 s62Var = this.Q;
            int childCount = s62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = T1;
                if (i >= childCount) {
                    break;
                }
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof li8) {
                    li8 li8Var = (li8) childAt;
                    xv6 x0 = x0(((Integer) li8Var.getTag()).intValue());
                    if (x0 != null) {
                        li8Var.setNum(arrayList.indexOf(Integer.valueOf(x0.C)));
                    }
                }
                i++;
            }
            s62 s62Var2 = this.K;
            int childCount2 = s62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = s62Var2.getChildAt(i2);
                if (childAt2 instanceof li8) {
                    li8 li8Var2 = (li8) childAt2;
                    xv6 x02 = x0(((Integer) li8Var2.getTag()).intValue());
                    if (x02 != null) {
                        li8Var2.setNum(arrayList.indexOf(Integer.valueOf(x02.C)));
                    }
                }
            }
        }
    }

    public final void Z0() {
        ArrayList arrayList;
        i72 i72Var;
        HashMap hashMap;
        u22 u22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = u22Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = u22Var.k1;
        if (eVar instanceof zv1) {
            s62 s62Var = this.Q;
            int childCount = s62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = T1;
                i72Var = this.S;
                hashMap = S1;
                if (i >= childCount) {
                    break;
                }
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof li8) {
                    li8 li8Var = (li8) childAt;
                    int U = RecyclerView.U(childAt);
                    if (i72Var.f && U > this.X0) {
                        U--;
                    }
                    if (i72Var.d && this.l1 == this.m1) {
                        U--;
                    }
                    xv6 x0 = x0(U);
                    li8Var.setHasSpoiler(x0 != null && x0.M);
                    li8Var.setHighQuality(x0 != null && x0.c());
                    if ((eVar2 instanceof zv1) && u22Var.X2) {
                        li8Var.e(x0 != null ? arrayList.indexOf(Integer.valueOf(x0.C)) : -1, x0 != null && hashMap.containsKey(Integer.valueOf(x0.C)), true);
                    } else {
                        li8Var.e(-1, x0 != null && hashMap.containsKey(Integer.valueOf(x0.C)), true);
                    }
                }
                i++;
            }
            s62 s62Var2 = this.K;
            int childCount2 = s62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = s62Var2.getChildAt(i2);
                if (childAt2 instanceof li8) {
                    li8 li8Var2 = (li8) childAt2;
                    int U2 = RecyclerView.U(childAt2);
                    if (i72Var.f && U2 > this.X0) {
                        U2--;
                    }
                    if (i72Var.d && this.l1 == this.m1) {
                        U2--;
                    }
                    xv6 x02 = x0(U2);
                    li8Var2.setHasSpoiler(x02 != null && x02.M);
                    li8Var2.setHighQuality(x02 != null && x02.c());
                    if ((eVar2 instanceof zv1) && u22Var.X2) {
                        li8Var2.e(x02 != null ? arrayList.indexOf(Integer.valueOf(x02.C)) : -1, x02 != null && hashMap.containsKey(Integer.valueOf(x02.C)), true);
                    } else {
                        li8Var2.e(-1, x02 != null && hashMap.containsKey(Integer.valueOf(x02.C)), true);
                    }
                }
            }
        }
    }

    public final void a1(boolean z) {
        TextView textView = this.B0;
        if (textView != null) {
            u22 u22Var = this.d;
            byte b = u22Var.Z1;
            jy0 jy0Var = u22Var.v2;
            if (b != 0 || u22Var.c2 || u22Var.I0) {
                return;
            }
            HashMap hashMap = S1;
            Iterator it = hashMap.entrySet().iterator();
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                if (((xv6) ((Map.Entry) it.next()).getValue()).b) {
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
                textView.setText(wi6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    jy0Var.setText(wi6.G(max, "PhotosSelected", new Object[0]));
                }
            } else if (z3) {
                textView.setText(wi6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    jy0Var.setText(wi6.G(max, "MediaSelected", new Object[0]));
                }
            } else {
                textView.setText(wi6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    jy0Var.setText(wi6.G(max, "VideosSelected", new Object[0]));
                }
            }
            u22Var.N0 = max > 1;
            u22Var.E(true);
            this.b0 = max;
        }
    }

    @Override // i22
    public final void b0(ir irVar) {
        irVar.d(this.p0 || this.n0 || !this.S.e || this.g1 || this.h1);
        d72 d72Var = this.e0;
        irVar.d((d72Var == null || !d72Var.isInited() || this.c0) ? false : true);
        irVar.d(this.e0 != null);
    }

    public final int b1(View view) {
        cj9 W;
        i72 i72Var;
        int Q;
        if (!(view.getLayoutParams() instanceof oi9) || (W = this.Q.W(view)) == null) {
            return TLObject.FLAG_31;
        }
        int i = W.f;
        if (i == 0) {
            int b = W.b();
            return (b == -1 || (Q = (i72Var = this.S).Q(b)) < 0 || Q >= i72Var.s - i72Var.r) ? TLObject.FLAG_31 : Q;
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

    @Override // i22
    public final void c(Editable editable) {
        Object obj;
        int i = 0;
        while (true) {
            ArrayList arrayList = T1;
            if (i >= arrayList.size()) {
                return;
            }
            if (i == 0) {
                Object obj2 = arrayList.get(i);
                HashMap hashMap = S1;
                Object obj3 = hashMap.get(obj2);
                if (obj3 instanceof xv6) {
                    xv6 clone = ((xv6) obj3).clone();
                    CharSequence[] charSequenceArr = {editable};
                    clone.n = uz6.e0(znc.t0).Z(charSequenceArr, false, true);
                    clone.a = charSequenceArr[0];
                    obj = clone;
                } else {
                    boolean z = obj3 instanceof bw6;
                    obj = obj3;
                    if (z) {
                        bw6 clone2 = ((bw6) obj3).clone();
                        CharSequence[] charSequenceArr2 = {editable};
                        clone2.n = uz6.e0(znc.t0).Z(charSequenceArr2, false, true);
                        clone2.I = charSequenceArr2[0];
                        obj = clone2;
                    }
                }
                hashMap.put(obj2, obj);
            }
            i++;
        }
    }

    @Override // i22
    public final boolean d() {
        return !this.n0;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.t4) {
            k0(false);
        }
    }

    @Override // i22
    public final boolean e() {
        Iterator it = S1.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof xv6) {
                if (((xv6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof bw6) && ((bw6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(xv6 xv6Var, int i) {
        Integer valueOf = Integer.valueOf(xv6Var.C);
        HashMap hashMap = S1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = T1;
        if (containsKey) {
            xv6Var.N = 0L;
            xv6Var.M = false;
            xv6Var.O = null;
            xv6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            a1(false);
            Y0();
            if (i >= 0) {
                xv6Var.e();
                this.C1.X(i);
            }
            return indexOf;
        }
        xv6Var.N = getStarsPrice();
        xv6Var.M = getStarsPrice() > 0;
        xv6Var.R = false;
        if (z0()) {
            xv6Var.O = Boolean.valueOf(!i0());
        }
        xv6Var.z = Boolean.valueOf(xv6Var.c());
        boolean m0 = m0(true);
        hashMap.put(valueOf, xv6Var);
        arrayList.add(valueOf);
        if (m0) {
            Z0();
            return -1;
        }
        a1(true);
        return -1;
    }

    @Override // i22
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, rectF, this.Q, true);
        h(canvas, rectF, this.T, false);
    }

    public final void f0(float f) {
        ObjectAnimator objectAnimator = this.G1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        s62 s62Var = this.Q;
        ih9 fastScroll = s62Var.getFastScroll();
        if (f > 0.0f) {
            fastScroll.setIsVisible(this.S.E(s62Var));
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<ih9, Float>) View.ALPHA, fastScroll.getAlpha(), f);
        this.G1 = ofFloat;
        ofFloat.setDuration(100L);
        this.G1.start();
    }

    public final void g0() {
        int i;
        d72 d72Var = this.e0;
        if (d72Var != null) {
            if (!this.n0) {
                d72Var.setTranslationX(this.j0[0]);
            }
            int i2 = this.W0;
            int i3 = (i2 << 1) + this.Y0.b;
            if (C0() && (i = this.a1.c.d[2]) > i2) {
                i3 = t0(2) + (i << 1);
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
            bm.g3(new dz1(this, layoutParams, (byte) 19));
        }
    }

    public List<Object> getAllPhotosArray() {
        px4 px4Var = this.l1;
        ArrayList arrayList = R1;
        return px4Var != null ? new iy4(arrayList, this.l1.e, V1) : !arrayList.isEmpty() ? arrayList : new ArrayList(0);
    }

    @Override // i22
    public int getButtonsHideOffset() {
        return this.d.N0() + super.getButtonsHideOffset();
    }

    public float getCameraOpenProgress() {
        return this.q0;
    }

    @Override // i22
    public int getCurrentItemTop() {
        if (C0()) {
            return this.N1;
        }
        s62 s62Var = this.Q;
        int childCount = s62Var.getChildCount();
        a64 a64Var = this.T;
        if (childCount <= 0) {
            int paddingTop = s62Var.getPaddingTop();
            this.N1 = paddingTop;
            s62Var.setTopGlowOffset(paddingTop);
            a64Var.setTranslationY(0.0f);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = s62Var.getChildAt(0);
        lh9 lh9Var = (lh9) s62Var.J(childAt);
        int top = childAt.getTop() - this.P1;
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || lh9Var == null || lh9Var.b() != 0) {
            top = M;
        }
        a64Var.setTranslationY(s62Var.getTranslationY() + ((((getMeasuredHeight() - top) - bm.M(50.0f)) - a64Var.getMeasuredHeight()) / 2.0f) + top);
        s62Var.setTopGlowOffset(top);
        this.N1 = top;
        return top;
    }

    @Override // i22
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override // i22
    public p22 getHeaderSpec() {
        p22 headerSpec = super.getHeaderSpec();
        f62 f62Var = null;
        TextView textView = this.O;
        headerSpec.a = textView != null ? textView.getText() : null;
        ArrayList arrayList = this.n1;
        if (arrayList != null && !arrayList.isEmpty()) {
            f62Var = this.F1;
        }
        headerSpec.b = f62Var;
        this.d.b0(headerSpec, false);
        return headerSpec;
    }

    @Override // i22
    public int getListTopPadding() {
        return this.Q.getPaddingTop();
    }

    @Override // i22
    public int getSelectedItemsCount() {
        return T1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return S1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : S1.values()) {
            if (obj instanceof xv6) {
                xv6 xv6Var = (xv6) obj;
                if (!xv6Var.b && xv6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : S1.values()) {
            if (obj instanceof xv6) {
                xv6 xv6Var = (xv6) obj;
                if (xv6Var.c() && !xv6Var.b && xv6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public ArrayList<Object> getSelectedPhotosOrder() {
        return T1;
    }

    public long getStarsPrice() {
        Iterator it = S1.entrySet().iterator();
        if (it.hasNext()) {
            return ((xv6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [int[], java.io.Serializable] */
    public final void h0() {
        sx4 sx4Var;
        int i;
        int i2;
        px4 px4Var;
        px4 px4Var2;
        if (this.p1 == null) {
            return;
        }
        if (PhotoViewer.s0().W0() && !MediaController.N1) {
            bm.h3(this.q1, 500L);
            return;
        }
        sy4 sy4Var = this.p1;
        qo qoVar = null;
        this.p1 = null;
        px4 px4Var3 = this.l1;
        boolean z = px4Var3 == this.m1;
        i72 i72Var = this.S;
        Object[] P = i72Var.P();
        r32 r32Var = this.R;
        int K0 = r32Var.K0();
        View m = K0 != -1 ? r32Var.m(K0) : null;
        s62 s62Var = this.Q;
        if (m != null) {
            i = ni9.y(m) - s62Var.getPaddingTop();
            if (K0 < P.length) {
                Object obj = P[K0];
                if ((obj instanceof sx4) && (px4Var2 = this.l1) != null) {
                    sx4[] sx4VarArr = px4Var2.e;
                    if (sx4VarArr.length > 0 && obj != sx4VarArr[0]) {
                        sx4Var = (sx4) obj;
                    }
                }
            }
            sx4Var = null;
        } else {
            sx4Var = null;
            i = 0;
            K0 = -1;
        }
        this.o1 = sy4Var;
        V1.Y(sy4Var, new i32((byte) 8));
        px4 px4Var4 = sy4Var == null ? null : P0() ? sy4Var.e : sy4Var.f;
        this.m1 = px4Var4;
        px4 px4Var5 = this.l1;
        u22 u22Var = this.d;
        if (px4Var5 == null || z || (u22Var != null && u22Var.H0)) {
            this.l1 = px4Var4;
        } else {
            px4 d = sy4Var.d(px4Var5);
            this.l1 = d != null ? d : this.m1;
            if (d == null) {
                this.O.setText(wi6.M0(2131752194, null));
            }
        }
        this.s1 = false;
        this.T.c();
        boolean z2 = px4Var3 != null && (px4Var = this.l1) != null && px4Var3.a == px4Var.a && px4Var3.b == px4Var.b;
        boolean z3 = s62Var.H && u22Var.isShowing() && u22Var.H1 == this;
        if (z2 && z3) {
            sx4[] sx4VarArr2 = px4Var3.e;
            sx4[] sx4VarArr3 = this.l1.e;
            qx4 qx4Var = new qx4();
            qx4Var.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= sx4VarArr2.length && i4 >= sx4VarArr3.length) {
                    break;
                }
                if (i3 < sx4VarArr2.length && i4 < sx4VarArr3.length) {
                    sx4 sx4Var2 = sx4VarArr2[i3];
                    sx4 sx4Var3 = sx4VarArr3[i4];
                    if (sx4Var2 != sx4Var3) {
                        int a = sx4.a(sx4Var2, sx4Var3);
                        if (a == 0) {
                            if (!sx4Var2.c(sx4Var3)) {
                                qx4Var.a(2, i4, 1);
                            }
                        } else if (a < 0) {
                            qx4Var.a(0, i4, 1);
                            i3++;
                        } else {
                            qx4Var.a(1, i4, 1);
                            i4++;
                        }
                    }
                    i3++;
                    i4++;
                } else if (i3 < sx4VarArr2.length) {
                    qx4Var.a(0, i4, sx4VarArr2.length - i3);
                    i3 = sx4VarArr2.length;
                } else {
                    qx4Var.a(1, i4, sx4VarArr3.length - i4);
                    i4 = sx4VarArr3.length;
                }
            }
            qoVar = new qo(qx4Var.a, qx4Var.b, qx4Var.c, (int[]) qx4Var.e);
        }
        Object[] P2 = i72Var.P();
        if (qoVar == null || qoVar.d + qoVar.e > 300) {
            i2 = 0;
            i72Var.f();
        } else {
            i2 = 0;
            kw7.a(new u62(P, P2), false).c(i72Var);
            i72Var.m(0, i72Var.b());
        }
        if (K0 != -1 && z2 && z3 && !C0()) {
            if (sx4Var != null) {
                while (true) {
                    if (i2 >= P2.length) {
                        break;
                    }
                    Object obj2 = P2[i2];
                    if ((obj2 instanceof sx4) && ((sx4) obj2).d(sx4Var)) {
                        K0 = i2;
                        break;
                    }
                    i2++;
                }
            }
            if (K0 < P2.length) {
                r32Var.g1(K0, i);
            }
        }
        this.M.f();
        U0();
    }

    @Override // i22
    public final void i() {
        boolean z = this.z1;
        int i = z ? p0c.Qg : p0c.d5;
        int i2 = p0c.W6;
        k0c k0cVar = this.c;
        this.T.setTextColor(p0c.u0(i2, k0cVar));
        int i3 = p0c.u5;
        s62 s62Var = this.Q;
        r1c.H(s62Var, i3, k0cVar);
        s62Var.N(0);
        r1c.X(this.O, i, k0cVar);
        int u0 = p0c.u0(z ? p0c.Qg : p0c.y8, k0cVar);
        x62 x62Var = this.N;
        x62Var.O(u0, false);
        x62Var.O(p0c.u0(z ? p0c.Qg : p0c.y8, k0cVar), true);
        x62Var.I(p0c.u0(z ? p0c.Sg : p0c.A8, k0cVar));
        p0c.A1(p0c.u0(i, k0cVar), this.P);
        int i4 = this.d.f4;
        int childCount = s62Var.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = s62Var.getChildAt(i5);
            if (childAt instanceof li8) {
                ((li8) childAt).setUnderColor(i4);
            }
        }
    }

    @Override // i22
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.T);
    }

    public final void k0(boolean z) {
        i72 i72Var;
        u22 u22Var = this.d;
        boolean z2 = u22Var.W0;
        org.telegram.ui.ActionBar.e eVar = u22Var.k1;
        if (z2 || !this.J) {
            return;
        }
        boolean z3 = this.f1;
        boolean z4 = this.g1;
        org.telegram.ui.ActionBar.e R = eVar == null ? LaunchActivity.R() : eVar;
        if (R == null || R.getParentActivity() == null) {
            return;
        }
        boolean z5 = false;
        if (hqa.t0) {
            boolean z6 = R.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0;
            this.g1 = z6;
            if (z6) {
                if (z) {
                    try {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE"}, 17);
                    } catch (Exception unused) {
                    }
                }
                this.f1 = false;
            } else {
                if (z || hqa.M0) {
                    CameraController.getInstance().initCamera(null);
                }
                z5 = CameraController.getInstance().isCameraInitied();
                this.f1 = z5;
            }
        } else {
            this.f1 = false;
        }
        if ((z3 != z5 || z4 != this.g1) && (i72Var = this.S) != null) {
            i72Var.f();
        }
        if (u22Var.W0 || !u22Var.isShowing() || !this.f1 || u22Var.f.b == 0 || this.n0) {
            return;
        }
        R0();
    }

    public final void l0() {
        cj9 N;
        float[] fArr;
        if (PhotoViewer.D0() && PhotoViewer.s0().o5 != null && PhotoViewer.s0().o5.W) {
            return;
        }
        d72 d72Var = this.e0;
        if (d72Var != null) {
            d72Var.invalidateOutline();
        }
        int i = this.X0 - 1;
        s62 s62Var = this.Q;
        cj9 N2 = s62Var.N(i);
        if (N2 != null) {
            N2.a.invalidateOutline();
        }
        if ((!this.S.d || !this.f1 || this.l1 != this.m1) && (N = s62Var.N(0)) != null) {
            N.a.invalidateOutline();
        }
        d72 d72Var2 = this.e0;
        if (d72Var2 != null) {
            d72Var2.invalidate();
        }
        u22 u22Var = this.d;
        b72 b72Var = this.g0;
        if (b72Var != null) {
            ((ViewGroup.MarginLayoutParams) b72Var.getLayoutParams()).topMargin = bm.M(2.0f) + u22Var.T.c;
        }
        if (this.f1) {
            int childCount = s62Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.j0;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = s62Var.getChildAt(i2);
                if (!(childAt instanceof fi8)) {
                    i2++;
                } else if (childAt.isAttachedToWindow()) {
                    float y = getY() + s62Var.getY() + childAt.getY();
                    float y2 = u22Var.d.getY() + y;
                    float x = (u22Var.d.getX() + (getX() + (s62Var.getX() + childAt.getX()))) - u22Var.T.b;
                    u22Var.S();
                    iz izVar = u22Var.f3;
                    float f = izVar.F > 0.0f ? izVar.E : izVar.u;
                    wc1 wc1Var = u22Var.G4;
                    if (wc1Var != null && wc1Var.g()) {
                        f = Math.max(f, u22Var.G4.e() + u22Var.G4.getY());
                    }
                    float f2 = y < f ? f - y : 0.0f;
                    if (f2 != this.l0) {
                        this.l0 = f2;
                        d72 d72Var3 = this.e0;
                        if (d72Var3 != null) {
                            d72Var3.invalidateOutline();
                            this.e0.invalidate();
                        }
                    }
                    float f3 = izVar.H > 0.0f ? izVar.G : izVar.e;
                    wc1 wc1Var2 = u22Var.G4;
                    if (wc1Var2 != null) {
                        f3 -= wc1Var2.d() - bm.M(6.0f);
                    }
                    float measuredHeight = childAt.getMeasuredHeight() + this.Y0.b;
                    if (y + measuredHeight > f3) {
                        this.m0 = Math.min(-bm.M(5.0f), y - f3) + measuredHeight;
                    } else {
                        this.m0 = 0.0f;
                    }
                    fArr[0] = x;
                    fArr[1] = y2;
                    g0();
                    return;
                }
            }
            if (this.l0 != 0.0f) {
                this.l0 = 0.0f;
                d72 d72Var4 = this.e0;
                if (d72Var4 != null) {
                    d72Var4.invalidateOutline();
                    this.e0.invalidate();
                }
            }
            fArr[0] = bm.M(-400.0f);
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
            HashMap hashMap = S1;
            if (hashMap.size() <= 10 - (z ? 1 : 0)) {
                break;
            }
            ArrayList arrayList = T1;
            if (!arrayList.isEmpty()) {
                Object obj = hashMap.get(arrayList.get(0));
                if (!(obj instanceof xv6)) {
                    break;
                }
                e0((xv6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean n0(xv6 xv6Var) {
        boolean z = this.I0;
        k0c k0cVar = this.c;
        u22 u22Var = this.d;
        if (z || !xv6Var.b) {
            if (this.J0 || xv6Var.b) {
                return false;
            }
            if (!u22Var.K()) {
                m0c.x(null, 2131749231, new j41(u22Var.y2, k0cVar), null);
                return true;
            }
        } else if (!u22Var.K()) {
            m0c.x(null, 2131749227, new j41(u22Var.y2, k0cVar), null);
            return true;
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.k1 != i5) {
            this.k1 = i5;
            i72 i72Var = this.S;
            if (i72Var != null) {
                i72Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        l0();
    }

    public final void p0() {
        if (this.h1) {
            boolean B0 = B0();
            this.h1 = B0;
            if (!B0) {
                D0();
            }
            this.S.f();
            this.M.f();
        }
    }

    public final void q0() {
        String M0 = wi6.M0(2131751110, null);
        c8 c8Var = this.t1;
        c8Var.setText(M0);
        c8Var.setAnimatedIcon(R.raw.photo_spoiler);
        this.d.q2.S(1);
        HashMap hashMap = S1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((xv6) ((Map.Entry) it.next()).getValue()).e();
            }
            hashMap.clear();
            T1.clear();
        }
        ArrayList arrayList = R1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                xv6 xv6Var = (xv6) arrayList.get(i);
                new File(xv6Var.I).delete();
                if (xv6Var.h != null) {
                    new File(xv6Var.h).delete();
                }
                if (xv6Var.c != null) {
                    new File(xv6Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.S.f();
        this.M.f();
    }

    @Override // i22
    public final int r() {
        return 1;
    }

    public final void r0(boolean z) {
        d72 d72Var;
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
        bm.m3(this.d, ((double) bm.B(p0c.u0(p0c.U6, this.c))) > 0.721d);
        TextView textView = this.B0;
        s62 s62Var = this.K;
        kd kdVar = this.v0;
        s62 s62Var2 = this.Q;
        ImageView[] imageViewArr = this.h0;
        eid eidVar = this.x0;
        if (z) {
            this.I1 = this.e0.getTranslationY();
            this.p0 = true;
            if (s62Var2 != null) {
                s62Var2.invalidate();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(kdVar, (Property<kd, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(eidVar, (Property<eid, Float>) property, 0.0f));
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
            this.A1.d();
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(a73.f);
            animatorSet.addListener(new r62(this, (byte) 3));
            animatorSet.start();
        } else {
            this.H1 = false;
            setAlertKeepScreenOn(false);
            setCameraOpenProgress(0.0f);
            iArr[0] = 0;
            setCameraOpenProgress(0.0f);
            kdVar.setAlpha(0.0f);
            kdVar.setVisibility(8);
            eidVar.setAlpha(0.0f);
            eidVar.setTag(null);
            eidVar.setVisibility(8);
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
            d72 d72Var2 = this.e0;
            if (d72Var2 != null) {
                d72Var2.setFpsLimit(30);
                this.e0.setSystemUiVisibility(1024);
            }
            if (s62Var2 != null) {
                s62Var2.invalidate();
            }
        }
        d72 d72Var3 = this.e0;
        if (d72Var3 != null) {
            d72Var3.setImportantForAccessibility(0);
        }
        s62Var2.setImportantForAccessibility(0);
        if (nf6.e(360928) || (d72Var = this.e0) == null) {
            return;
        }
        d72Var.showTexture(false, z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j1) {
            return;
        }
        super.requestLayout();
    }

    public final float s0() {
        if (!C0()) {
            return this.X0 >= 5 ? 0.85f : 1.0f;
        }
        rc5 rc5Var = this.a1.c;
        return bm.V1(rc5Var.v >= 5 ? 0.85f : 1.0f, rc5Var.w >= 5 ? 0.85f : 1.0f, rc5Var.G);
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
        u22 u22Var = this.d;
        u22Var.getClass();
        ez ezVar = u22Var.b;
        float width = ezVar.getWidth();
        float height = ezVar.getHeight();
        float[] fArr = this.j0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.I1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
        float textureHeight = this.e0.getTextureHeight(f2, f3) / this.e0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.H1;
        d72 d72Var = this.e0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            d72Var.getTextureView().setScaleX(f10);
            this.e0.getTextureView().setScaleY(f10);
            float f11 = f4 * f9;
            this.e0.setTranslationX(((0.0f * f) + f11) - (((1.0f - ((f8 * f9) + f)) * width) / 2.0f));
            float f12 = f5 * f9;
            this.e0.setTranslationY(((f6 * f) + f12) - (((1.0f - ((f7 * f9) + f)) * height) / 2.0f));
            this.J1 = f12 - this.e0.getTranslationY();
            this.K1 = (height * f) + (((f5 + f3) * f9) - this.e0.getTranslationY());
            this.M1 = f11 - this.e0.getTranslationX();
            this.L1 = (width * f) + (((f4 + f2) * f9) - this.e0.getTranslationX());
        } else {
            i = (int) f2;
            i2 = (int) f3;
            d72Var.getTextureView().setScaleX(1.0f);
            this.e0.getTextureView().setScaleY(1.0f);
            this.J1 = 0.0f;
            this.K1 = height;
            this.M1 = 0.0f;
            this.L1 = width;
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
        HashMap hashMap = S1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                xv6 xv6Var = (xv6) ((Map.Entry) it.next()).getValue();
                xv6Var.N = j;
                xv6Var.M = j > 0;
                xv6Var.R = false;
            }
        }
        P(getSelectedItemsCount());
        if (m0(false)) {
            Z0();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        u22 u22Var = this.d;
        if (u22Var.E == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            s62 s62Var = this.Q;
            int childCount = s62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof li8) {
                    ((li8) childAt).setMarkPulse(1.0f + f2);
                }
            }
        }
        super.setTranslationY(f);
        u22Var.d.invalidate();
        invalidate();
    }

    @Override // i22
    public final void t() {
        l0();
        invalidate();
    }

    public final int t0(int i) {
        int i2 = this.d1;
        int M = bm.M(2.0f);
        int M2 = bm.M(2.0f);
        int max = Math.max(1, i);
        return Math.max(Math.min(1, M2), Math.min(M2, Math.round(Math.max(0, (Math.max(0, i2 - (Math.max(M, M2) << 1)) - ((max - 1) * M2)) / max) * 0.017857144f)));
    }

    @Override // i22
    public final void u() {
        l0();
        d72 d72Var = this.e0;
        if (d72Var != null) {
            d72Var.invalidateOutline();
            this.e0.invalidate();
        }
        invalidate();
    }

    public final float u0(View view) {
        u22 u22Var = this.d;
        iz izVar = u22Var.f3;
        return bm.V1(u22Var.d.getY() + (izVar.H > 0.0f ? izVar.G : izVar.e), u22Var.b.getHeight(), this.q0) - view.getY();
    }

    @Override // i22
    public final boolean v(MotionEvent motionEvent) {
        d72 d72Var;
        if (!this.p0) {
            if (this.n0 && motionEvent != null) {
                boolean z = this.S0;
                eid eidVar = this.x0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.Q0;
                    eidVar.getHitRect(rect);
                    if (eidVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                                    eidVar.b(false, f);
                                    this.d.d.invalidate();
                                    this.e0.setZoom(this.N0);
                                    S0(true);
                                    return true;
                                }
                            } else if (Math.abs(hypot - this.M0) >= bm.d1(false, 0.4f)) {
                                this.M0 = hypot;
                                this.P0 = true;
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f3 = y - this.R0;
                            if (this.T0) {
                                if (Math.abs(f3) > bm.d1(false, 0.4f)) {
                                    this.T0 = false;
                                    this.U0 = true;
                                    return true;
                                }
                            } else if (this.U0 && (d72Var = this.e0) != null) {
                                d72Var.setTranslationY(d72Var.getTranslationY() + f3);
                                this.R0 = y;
                                eidVar.setTag(null);
                                Runnable runnable = this.z0;
                                if (runnable != null) {
                                    bm.r(runnable);
                                    this.z0 = null;
                                }
                                if (kdVar.getTag() == null) {
                                    kdVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(kdVar, (Property<kd, Float>) property, 0.0f), ObjectAnimator.ofFloat(eidVar, (Property<eid, Float>) property, 0.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(s62Var, (Property<s62, Float>) property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(a73.f);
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
                            d72 d72Var2 = this.e0;
                            if (d72Var2 != null) {
                                if (Math.abs(d72Var2.getTranslationY()) > this.e0.getMeasuredHeight() / 6.0f) {
                                    r0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.e0, (Property<d72, Float>) View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(kdVar, (Property<kd, Float>) property, 1.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(s62Var, (Property<s62, Float>) property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.u0);
                                animatorSet2.start();
                                kdVar.setTag(null);
                                return true;
                            }
                        } else {
                            d72 d72Var3 = this.e0;
                            if (d72Var3 != null && !this.P0) {
                                d72Var3.getLocationOnScreen(this.k0);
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
        u22 u22Var = this.d;
        iz izVar = u22Var.f3;
        return bm.V1(u22Var.d.getY() + (izVar.F > 0.0f ? izVar.E : izVar.u), 0.0f, this.q0) - view.getY();
    }

    @Override // i22
    public final void w() {
        xw7.e().n(this, xw7.t4);
        wy4.a().c(this.r1);
        bm.r(this.q1);
        this.p1 = null;
    }

    public final li8 w0(int i) {
        s62 s62Var = this.Q;
        int childCount = s62Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = s62Var.getChildAt(i2);
            if (childAt.getTop() < s62Var.getMeasuredHeight() - this.d.h0() && (childAt instanceof li8)) {
                li8 li8Var = (li8) childAt;
                if (li8Var.getImageView().getTag() != null && ((Integer) li8Var.getImageView().getTag()).intValue() == i) {
                    return li8Var;
                }
            }
        }
        return null;
    }

    @Override // i22
    public final boolean x() {
        if (this.p0) {
            return true;
        }
        if (this.n0) {
            r0(true);
            return true;
        }
        pc5 pc5Var = this.a1;
        if (pc5Var != null) {
            pc5Var.c();
        }
        A0(true);
        return false;
    }

    public final xv6 x0(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = R1;
        int size = arrayList.size();
        if (i < size) {
            return (xv6) arrayList.get(i);
        }
        int i2 = i - size;
        px4 px4Var = this.l1;
        if (px4Var == null) {
            return null;
        }
        sx4[] sx4VarArr = px4Var.e;
        if (i2 < sx4VarArr.length) {
            return V1.I(sx4VarArr[i2]);
        }
        return null;
    }

    public final int y0(int i, int i2, int i3) {
        int t0;
        if (this.h1) {
            t0 = bm.M(400.0f);
        } else {
            i72 i72Var = this.S;
            int b = i72Var.b() - 1;
            if (this.H0 && !this.h1 && i72Var.e && !this.g1) {
                int i4 = i72Var.s;
                b = i4 + (i4 <= i ? 0 : 1);
            }
            t0 = (t0(i) + i2) * ((int) Math.ceil(b / i));
        }
        boolean z = this.r;
        u22 u22Var = this.d;
        return Math.max(0, (((i3 - (z ? 0 : u22Var.T.c)) - this.f) - (bm.M(6.0f) + u22Var.N0())) - t0);
    }

    @Override // i22
    public final void z(int i) {
        A0((i == 0 || i == 2) ? false : true);
    }
}
