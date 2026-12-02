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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class ChatAttachAlertPhotoLayout extends x12 implements kr7 {
    public static boolean J1;
    public static final ArrayList K1 = new ArrayList();
    public static final HashMap L1 = new HashMap();
    public static final ArrayList M1 = new ArrayList();
    public static int N1 = -1;
    public static final eo3 O1 = new eo3((byte) 6);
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
    public final f62 K;
    public boolean K0;
    public final yr L;
    public boolean L0;
    public final u62 M;
    public float M0;
    public final k62 N;
    public float N0;
    public final TextView O;
    public boolean O0;
    public final Drawable P;
    public boolean P0;
    public final f62 Q;
    public final Rect Q0;
    public final lr0 R;
    public float R0;
    public final u62 S;
    public boolean S0;
    public final j44 T;
    public boolean T0;
    public final dd9 U;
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
    public p62 e0;
    public int e1;
    public final q62 f0;
    public hv4 f1;
    public final n62 g0;
    public hv4 g1;
    public final ImageView[] h0;
    public ArrayList h1;
    public boolean i0;
    public jw4 i1;
    public final float[] j0;
    public jw4 j1;
    public final int[] k0;
    public final s52 k1;
    public float l0;
    public final r62 l1;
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
    public final a97 s1;
    public c62 t0;
    public final boolean t1;
    public final DecelerateInterpolator u0;
    public final on u1;
    public final yc v0;
    public boolean v1;
    public final ShutterButton w0;
    public final i62 w1;
    public final k9d x0;
    public final ah x1;
    public AnimatorSet y0;
    public rr6 y1;
    public Runnable z0;
    public final s52 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatAttachAlertPhotoLayout(j22 j22Var, Context context, boolean z, boolean z2, atb atbVar) {
        super(j22Var, atbVar, context);
        this.h0 = new ImageView[2];
        this.j0 = new float[2];
        this.k0 = new int[2];
        byte b = 5;
        this.r0 = new int[5];
        this.u0 = new DecelerateInterpolator(1.5f);
        this.A0 = null;
        this.Q0 = new Rect();
        int M = gl.M(80.0f);
        this.W0 = M;
        this.X0 = M;
        byte b2 = 3;
        this.Y0 = (byte) 3;
        this.k1 = new s52(this, (byte) 4);
        r62 r62Var = new r62(this);
        this.l1 = r62Var;
        final byte b3 = 1;
        this.m1 = true;
        this.u1 = new on((int[]) null);
        this.w1 = new i62(this);
        this.z1 = new s52(this, b);
        this.t1 = z;
        this.J = z2;
        ArrayList arrayList = nw4.a().c;
        if (!arrayList.contains(r62Var)) {
            arrayList.add(r62Var);
        }
        or7.e().b(this, or7.o4);
        gy gyVar = j22Var.b;
        j22 j22Var2 = this.d;
        byte b4 = 0;
        this.v1 = j22Var2.Z1 != 0;
        k62 k62Var = new k62(this, context, j22Var2.g2.x(), atbVar, (byte) 0);
        this.N = k62Var;
        k62Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = etb.j5;
        cub.X(textView, i, atbVar);
        textView.setText(ue6.M0(2131752195, null));
        textView.setTypeface(gl.o());
        Drawable e = m00.e(context, R.drawable.ic_arrow_drop_down);
        this.P = e;
        cub.x(this, e, i, atbVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, gl.M(10.0f), 0);
        k62Var.addView(textView, vxe.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.F(true);
        j0(false);
        a97 a97Var = new a97(context, R.raw.position_below, ue6.M0(2131752533, null), R.raw.position_above, ue6.M0(2131752532, null), atbVar);
        this.s1 = a97Var;
        a97Var.a(!this.d.h1, false);
        this.r1 = this.d.q2.e(7, R.drawable.msg_view_file, ue6.M0(2131753942, null));
        this.d.q2.a(5);
        this.d.q2.e(4, R.drawable.msg_openin, ue6.M0(2131747510, null));
        this.o1 = this.d.q2.e(1, R.drawable.msg_filehq, ue6.M0(2131745300, null));
        this.d.q2.e(0, R.drawable.msg_ungroup, ue6.M0(2131745299, null));
        this.d.q2.a(6);
        this.n1 = this.d.q2.e(3, R.drawable.msg_spoiler, ue6.M0(2131751111, null));
        this.p1 = this.d.q2.e(2, R.drawable.menu_quality_hd, ue6.M0(2131745336, null));
        r7 r7Var = this.d.q2;
        r7Var.q();
        a97Var.setMinimumWidth(gl.M(196.0f));
        a97Var.setTag(8);
        r7Var.b.addView(a97Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a97Var.getLayoutParams();
        if (ue6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = gl.M(48.0f);
        a97Var.setLayoutParams(layoutParams);
        a97Var.setOnClickListener(new s6(r7Var, b2));
        this.q1 = this.d.q2.e(9, R.drawable.menu_feature_paid, ue6.M0(2131747444, null));
        this.d.q2.setFitSubItems(true);
        f62 f62Var = new f62(this, context, atbVar, b3);
        this.Q = f62Var;
        f62Var.setFastScrollEnabled(1);
        f62Var.setFastScrollVisible(true);
        f62Var.getFastScroll().setAlpha(0.0f);
        f62Var.getFastScroll().a = false;
        f62Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        f62Var.getFastScroll().setClipToOutline(true);
        f62Var.getFastScroll().i0 = this.d.N0();
        u62 u62Var = new u62(this, context, z2);
        this.S = u62Var;
        f62Var.setAdapter(u62Var);
        qc9 b5 = f62Var.getRecycledViewPool().b(0);
        b5.b = (byte) 64;
        ArrayList arrayList2 = b5.a;
        while (arrayList2.size() > 64) {
            nf4.w(1, arrayList2);
        }
        this.Q.i(new s62(this));
        f62 f62Var2 = this.Q;
        q62 q62Var = new q62(this, f62Var2);
        this.f0 = q62Var;
        f62Var2.i(q62Var);
        u62 u62Var2 = this.S;
        for (int i2 = 0; i2 < 8; i2++) {
            u62Var2.h.add(u62Var2.L());
        }
        u62Var2.getClass();
        this.Q.setClipToPadding(false);
        this.Q.setItemAnimator(null);
        this.Q.setLayoutAnimation(null);
        this.Q.setVerticalScrollBarEnabled(false);
        cub.H(this.Q, etb.A5, atbVar);
        addView(this.Q, vxe.d(-1, -1.0f, or7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.Q.setOnScrollListener(new l62(this, b4));
        byte b6 = 2;
        lr0 lr0Var = new lr0(this, this.W0, b6);
        this.R = lr0Var;
        lr0Var.O = new nr1(this, b6);
        this.Q.setLayoutManager(lr0Var);
        f62 f62Var3 = this.Q;
        ah ahVar = new ah(this, z2, atbVar, b);
        this.x1 = ahVar;
        f62Var3.setOnItemClickListener(ahVar);
        this.Q.setOnItemLongClickListener(new t52(this, b6));
        dd9 dd9Var = new dd9(new xl6(this, (byte) 18));
        this.U = dd9Var;
        this.Q.F.add(dd9Var);
        setBlur3Capture(this.Q);
        this.n = true;
        j44 j44Var = new j44(context, atbVar);
        this.T = j44Var;
        j44Var.setText(ue6.M0(2131747898, null));
        j44Var.setOnTouchListener(null);
        j44Var.setTextSize(16);
        addView(j44Var, vxe.c(-2.0f, -1));
        if (this.m1) {
            j44Var.b();
        } else {
            j44Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        n62 n62Var = new n62(context, paint);
        this.g0 = n62Var;
        gl.U3(n62Var, false, 1.0f, true, false);
        n62Var.setBackgroundResource(R.drawable.system);
        n62Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        n62Var.setTextSize(1, 15.0f);
        n62Var.setTypeface(gl.o());
        n62Var.setAlpha(0.0f);
        n62Var.setTextColor(-1);
        n62Var.setPadding(gl.M(24.0f), gl.M(5.0f), gl.M(10.0f), gl.M(5.0f));
        gyVar.addView(n62Var, vxe.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        yc ycVar = new yc((byte) 11, context, (Object) this);
        this.v0 = ycVar;
        ycVar.setVisibility(8);
        ycVar.setAlpha(0.0f);
        gyVar.addView(ycVar, vxe.e(-1, or7.J1, 83));
        TextView textView2 = new TextView(context);
        this.B0 = textView2;
        textView2.setBackgroundResource(R.drawable.photos_rounded);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(gl.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.photos_arrow, 0);
        textView2.setCompoundDrawablePadding(gl.M(4.0f));
        textView2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        gyVar.addView(textView2, vxe.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: r52
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p62 p62Var;
                p62 p62Var2;
                byte b7 = b3;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b7) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (p62Var = chatAttachAlertPhotoLayout.e0) != null && p62Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, gl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, -gl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(q53.f);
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
                        if (!chatAttachAlertPhotoLayout.E0 && (p62Var2 = chatAttachAlertPhotoLayout.e0) != null && p62Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new e62(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        k9d k9dVar = new k9d(context);
        this.x0 = k9dVar;
        k9dVar.setVisibility(8);
        k9dVar.setAlpha(0.0f);
        gyVar.addView(k9dVar, vxe.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        k9dVar.setDelegate(new t52(this, (byte) 3));
        ShutterButton shutterButton = new ShutterButton(context);
        shutterButton.b = new DecelerateInterpolator();
        shutterButton.x = new apa(shutterButton, b3);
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
        shutterButton.f = spa.a;
        this.w0 = shutterButton;
        ycVar.addView(shutterButton, vxe.e(84, 84, 17));
        shutterButton.setDelegate(new d62(this, atbVar, gyVar));
        shutterButton.setFocusable(true);
        shutterButton.setContentDescription(ue6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ycVar.addView(imageView, vxe.e(48, 48, 21));
        final byte b7 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: r52
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p62 p62Var;
                p62 p62Var2;
                byte b72 = b7;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b72) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (p62Var = chatAttachAlertPhotoLayout.e0) != null && p62Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, gl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, -gl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(q53.f);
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
                        if (!chatAttachAlertPhotoLayout.E0 && (p62Var2 = chatAttachAlertPhotoLayout.e0) != null && p62Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new e62(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setContentDescription(ue6.M0(2131754747, null));
        int i3 = 0;
        while (i3 < b7) {
            this.h0[i3] = new ImageView(context);
            this.h0[i3].setScaleType(ImageView.ScaleType.CENTER);
            this.h0[i3].setVisibility(4);
            this.v0.addView(this.h0[i3], vxe.e(48, 48, 51));
            ImageView imageView2 = this.h0[i3];
            final Object[] objArr = null == true ? 1 : 0;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: r52
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    p62 p62Var;
                    p62 p62Var2;
                    byte b72 = objArr;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    byte b8 = 0;
                    switch (b72) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.J1;
                            if (!chatAttachAlertPhotoLayout.i0 && (p62Var = chatAttachAlertPhotoLayout.e0) != null && p62Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, gl.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property, -gl.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(q53.f);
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
                            if (!chatAttachAlertPhotoLayout.E0 && (p62Var2 = chatAttachAlertPhotoLayout.e0) != null && p62Var2.isInited()) {
                                chatAttachAlertPhotoLayout.o0 = false;
                                chatAttachAlertPhotoLayout.e0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new e62(chatAttachAlertPhotoLayout, b8));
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
        textView3.setText(ue6.M0(2131743910, null));
        textView3.setShadowLayer(gl.M(3.33333f), 0.0f, gl.M(0.666f), 1275068416);
        textView3.setPadding(gl.M(6.0f), 0, gl.M(6.0f), 0);
        this.v0.addView(textView3, vxe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        f62 f62Var4 = new f62(this, context, atbVar, null == true ? 1 : 0);
        this.K = f62Var4;
        f62Var4.setVerticalScrollBarEnabled(true);
        u62 u62Var3 = new u62(this, context, false);
        this.M = u62Var3;
        f62Var4.setAdapter(u62Var3);
        for (int i4 = 0; i4 < 8; i4++) {
            u62Var3.h.add(u62Var3.L());
        }
        f62Var4.setClipToPadding(false);
        f62Var4.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        f62Var4.setItemAnimator(null);
        f62Var4.setLayoutAnimation(null);
        f62Var4.setOverScrollMode(2);
        f62Var4.setVisibility(4);
        f62Var4.setAlpha(0.0f);
        gyVar.addView(f62Var4, vxe.c(80.0f, -1));
        yr yrVar = new yr((byte) 3, null == true ? 1 : 0, null == true ? 1 : 0);
        this.L = yrVar;
        f62Var4.setLayoutManager(yrVar);
        f62Var4.setOnItemClickListener(new m5((byte) 2));
    }

    public static void H0(ImageView imageView, String str) {
        str.getClass();
        switch (str) {
            case "on":
                imageView.setImageResource(R.drawable.flash_on);
                imageView.setContentDescription(ue6.M0(2131754909, null));
                break;
            case "off":
                imageView.setImageResource(R.drawable.flash_off);
                imageView.setContentDescription(ue6.M0(2131754910, null));
                break;
            case "auto":
                imageView.setImageResource(R.drawable.flash_auto);
                imageView.setContentDescription(ue6.M0(2131754911, null));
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
            if (entry.getValue() instanceof rr6) {
                rr6 rr6Var = (rr6) entry.getValue();
                if (rr6Var.d() && rr6Var.i()) {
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
            if (!TextUtils.isEmpty(obj instanceof rr6 ? ((rr6) obj).a : obj instanceof vr6 ? ((vr6) obj).I : null)) {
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
            if ((entry.getValue() instanceof rr6) && ((rr6) entry.getValue()).d()) {
                return true;
            }
        }
        return false;
    }

    public static void x0() {
        if (nw4.a().d == null) {
            MediaController.R();
        }
    }

    public final void A0(boolean z) {
        p62 p62Var;
        p62 p62Var2 = this.e0;
        if (p62Var2 == null || this.d0 != null) {
            return;
        }
        j22 j22Var = this.d;
        if (j22Var.N) {
            return;
        }
        p62Var2.initTexture();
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
        f62 f62Var = this.K;
        if (isEmpty) {
            textView2.setVisibility(4);
            f62Var.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            f62Var.setVisibility(0);
        }
        if (j22Var.j0().w && isFocusable()) {
            j22Var.j0().l();
        }
        k9d k9dVar = this.x0;
        k9dVar.setVisibility(0);
        k9dVar.setAlpha(0.0f);
        yc ycVar = this.v0;
        ycVar.setVisibility(0);
        ycVar.setTag(null);
        int[] iArr = this.r0;
        iArr[0] = 0;
        int i2 = this.W0;
        iArr[1] = i2;
        int M = gl.M(2.0f) + (i2 << 1);
        byte b = 2;
        iArr[2] = M;
        this.C1 = 0.0f;
        this.B1 = true;
        p62 p62Var3 = this.e0;
        if (p62Var3 != null) {
            p62Var3.setFpsLimit(-1);
        }
        j22Var.j(this);
        gl.j3(j22Var, false);
        setAlertKeepScreenOn(true);
        f62 f62Var2 = this.Q;
        ImageView[] imageViewArr = this.h0;
        if (z) {
            setCameraOpenProgress(0.0f);
            this.p0 = true;
            if (f62Var2 != null) {
                f62Var2.invalidate();
            }
            this.u1.d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(ycVar, (Property<yc, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(f62Var, (Property<f62, Float>) property, 1.0f));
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
            animatorSet.setInterpolator(q53.f);
            animatorSet.addListener(new e62(this, b));
            animatorSet.start();
        } else {
            setCameraOpenProgress(1.0f);
            ycVar.setAlpha(1.0f);
            textView2.setAlpha(1.0f);
            f62Var.setAlpha(1.0f);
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
            j22Var.d3.b0();
            p62 p62Var4 = this.e0;
            if (p62Var4 != null) {
                p62Var4.setSystemUiVisibility(1028);
            }
        }
        this.n0 = true;
        q62 q62Var = this.f0;
        if (q62Var != null) {
            q62Var.e = -1;
        }
        p62 p62Var5 = this.e0;
        if (p62Var5 != null) {
            p62Var5.setImportantForAccessibility(2);
        }
        f62Var2.setImportantForAccessibility(4);
        f62Var2.invalidate();
        if (mb6.e(360928) || (p62Var = this.e0) == null || !p62Var.isInited()) {
            return;
        }
        this.e0.showTexture(true, z);
    }

    @Override // x12
    public final void B() {
        p62 p62Var = this.e0;
        if (p62Var != null) {
            p62Var.setVisibility(8);
        }
        for (Map.Entry entry : L1.entrySet()) {
            if (entry.getValue() instanceof rr6) {
                ((rr6) entry.getValue()).getClass();
            }
        }
        this.S.f();
    }

    public final void B0() {
        if (wja.v0) {
            A0(true);
            return;
        }
        j22 j22Var = this.d;
        d22 d22Var = j22Var.d3;
        if (d22Var != null) {
            d22Var.z0(0, false, true, 0, 0, 0L, j22Var.w0(), false, 0L);
        }
    }

    @Override // x12
    public final void C() {
        this.c0 = true;
        byte b = 0;
        boolean z = ((this.d.I1 instanceof c72) || this.n0) ? false : true;
        if (!z) {
            f62 f62Var = this.Q;
            int childCount = f62Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                if (f62Var.getChildAt(i) instanceof hc8) {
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
        ViewPropertyAnimator withEndAction = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(q53.j).withEndAction(new s52(this, b));
        this.H1 = withEndAction;
        withEndAction.start();
        if (!z) {
            D0();
            return;
        }
        p62 p62Var = this.e0;
        v0(true);
        if (p62Var != null) {
            p62Var.setVisibility(4);
        }
    }

    public final void C0(rr6 rr6Var, boolean z, boolean z2) {
        int i;
        ov1 ov1Var;
        ov1 ov1Var2;
        int i2;
        List<Object> list;
        ArrayList arrayList = K1;
        j22 j22Var = this.d;
        if (rr6Var != null) {
            int i3 = rr6Var.C;
            arrayList.add(rr6Var);
            L1.put(Integer.valueOf(i3), rr6Var);
            M1.add(Integer.valueOf(i3));
            j22Var.m1(0);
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
        org.telegram.ui.ActionBar.e eVar = j22Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = j22Var.k1;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        if (eVar != null) {
            PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.c);
            PhotoViewer.r0().U1(j22Var);
            PhotoViewer r0 = PhotoViewer.r0();
            int i4 = j22Var.W2;
            boolean z3 = j22Var.X2;
            r0.h = i4;
            r0.n = z3;
            if (j22Var.G0 && j22Var.H0) {
                ov1Var = (ov1) eVar2;
                i = 11;
            } else {
                if (j22Var.Z1 != 0) {
                    i = 1;
                } else if (eVar2 instanceof ov1) {
                    ov1Var = (ov1) eVar2;
                    i = 2;
                } else {
                    i = 5;
                }
                ov1Var = null;
            }
            boolean z4 = j22Var.I0;
            if (z4) {
                i = 13;
                ov1Var2 = null;
            } else {
                ov1Var2 = ov1Var;
            }
            int i5 = i;
            if (j22Var.Z1 != 0 || z4) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(rr6Var);
                i2 = 0;
                list = arrayList2;
            } else {
                List<Object> allPhotosArray = getAllPhotosArray();
                i2 = arrayList.size() - 1;
                list = allPhotosArray;
            }
            List<Object> list2 = list;
            wq5 wq5Var = j22Var.R0;
            if (wq5Var != null && rr6Var != null) {
                wq5Var.e = rr6Var.b;
            }
            PhotoViewer.r0().o1(list2, i2, i5, false, new g62(this, z), ov1Var2);
            PhotoViewer.r0().G1(j22Var.R0);
            if (j22Var.H0) {
                PhotoViewer.r0().V(null, null, false, j22Var.K0);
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
            zd4.g(e, true);
        }
    }

    @Override // x12
    public final void E(float f) {
        p62 p62Var = this.e0;
        if (p62Var != null) {
            p62Var.setAlpha(f);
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
            this.h0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(q53.f).start();
        }
        ViewPropertyAnimator duration = this.D0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        q53 q53Var = q53.f;
        duration.setInterpolator(q53Var).start();
        this.C0.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
        gl.S3(this.g0, false);
        gl.r(this.t0);
        this.t0 = null;
        gl.L3(gl.X(getContext()));
    }

    public final void F0() {
        try {
            j0(false);
            if (this.e0 != null) {
                CameraController.getInstance().startPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            zd4.g(e, true);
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

    @Override // x12
    public final void I(boolean z) {
        k0();
        p62 p62Var = this.e0;
        if (p62Var != null) {
            p62Var.invalidateOutline();
            this.e0.invalidate();
        }
    }

    public final void I0(int i, final boolean z) {
        PhotoViewer r0 = PhotoViewer.r0();
        if (i == -1) {
            i = r0.O4;
        }
        AbstractList abstractList = r0.g7;
        if (abstractList == null || abstractList.isEmpty() || i >= abstractList.size() || !(abstractList.get(i) instanceof rr6) || !((rr6) abstractList.get(i)).M) {
            return;
        }
        final rr6 rr6Var = (rr6) abstractList.get(i);
        this.Q.N(new su2() { // from class: z52
            @Override // su2
            public final void accept(Object obj) {
                View view = (View) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof nc8) {
                    nc8 nc8Var = (nc8) view;
                    if (nc8Var.getPhotoEntry() == rr6Var) {
                        nc8Var.d(z, Float.valueOf(250.0f));
                        nc8Var.g(ChatAttachAlertPhotoLayout.this.getStarsPrice(), ChatAttachAlertPhotoLayout.L1.size() > 1);
                    }
                }
            }
        });
    }

    @Override // x12
    public final void J(int i) {
        TLRPC.Chat h0;
        boolean z;
        boolean z2;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        j22 j22Var = this.d;
        if (i == 8) {
            j22Var.T0(!j22Var.h1, true);
            this.s1.a(!j22Var.h1, true);
            lqa lqaVar = j22Var.h2;
            if (lqaVar != null) {
                lqaVar.w(true);
            }
            r7 r7Var = j22Var.q2;
            if (r7Var != null) {
                r7Var.p();
                return;
            }
            return;
        }
        if ((i == 0 || i == 1) && j22Var.W2 > 0 && M1.size() > 1 && (h0 = j22Var.h0()) != null && !ae2.N(h0) && h0.slowmode_enabled) {
            ij.L(getContext(), ue6.M0(2131745025, null), ue6.M0(2131745017, null), null, null, this.c).o();
            return;
        }
        atb atbVar = this.c;
        HashMap hashMap = L1;
        final byte b = 0;
        if (i == 0) {
            z77 z77Var = j22Var.L2;
            org.telegram.ui.ActionBar.e eVar = j22Var.k1;
            if (z77Var == null && (eVar instanceof ov1) && ((ov1) eVar).W7()) {
                ij.I(getContext(), ((ov1) eVar).a(), new t52(this, b), atbVar);
                return;
            } else {
                ij.X(j22Var.N2, j22Var.k0(), j22Var.f0() + hashMap.size(), new vhc(this) { // from class: u52
                    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                    {
                        this.b = this;
                    }

                    @Override // vhc
                    public final void a(Object obj) {
                        byte b2 = b;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                        Long l = (Long) obj;
                        switch (b2) {
                            case 0:
                                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                                j22 j22Var2 = chatAttachAlertPhotoLayout.d;
                                j22Var2.C();
                                j22Var2.d3.z0(7, false, true, 0, 0, 0L, j22Var2.w0(), false, l.longValue());
                                break;
                            default:
                                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                                j22 j22Var3 = chatAttachAlertPhotoLayout.d;
                                j22Var3.C();
                                j22Var3.d3.z0(4, true, true, 0, 0, 0L, j22Var3.w0(), false, l.longValue());
                                break;
                        }
                    }
                });
                return;
            }
        }
        if (i == 1) {
            z77 z77Var2 = j22Var.L2;
            org.telegram.ui.ActionBar.e eVar2 = j22Var.k1;
            if (z77Var2 == null && (eVar2 instanceof ov1) && ((ov1) eVar2).W7()) {
                ij.I(getContext(), ((ov1) eVar2).a(), new t52(this, c4 == true ? 1 : 0), atbVar);
                return;
            }
            int i2 = j22Var.N2;
            long k0 = j22Var.k0();
            int f0 = j22Var.f0() + hashMap.size();
            final char c5 = c3 == true ? 1 : 0;
            ij.X(i2, k0, f0, new vhc(this) { // from class: u52
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // vhc
                public final void a(Object obj) {
                    byte b2 = c5;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    Long l = (Long) obj;
                    switch (b2) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.J1;
                            j22 j22Var2 = chatAttachAlertPhotoLayout.d;
                            j22Var2.C();
                            j22Var2.d3.z0(7, false, true, 0, 0, 0L, j22Var2.w0(), false, l.longValue());
                            break;
                        default:
                            boolean z4 = ChatAttachAlertPhotoLayout.J1;
                            j22 j22Var3 = chatAttachAlertPhotoLayout.d;
                            j22Var3.C();
                            j22Var3.d3.z0(4, true, true, 0, 0, 0L, j22Var3.w0(), false, l.longValue());
                            break;
                    }
                }
            });
            return;
        }
        u62 u62Var = this.S;
        f62 f62Var = this.Q;
        if (i == 3) {
            c72 c72Var = j22Var.w1;
            if (c72Var != null) {
                c72Var.g0();
            }
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((rr6) ((Map.Entry) it.next()).getValue()).M) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            final boolean z3 = !z2;
            gl.e3(new Runnable(this) { // from class: v52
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
                            j22 j22Var2 = chatAttachAlertPhotoLayout.d;
                            a8 a8Var = chatAttachAlertPhotoLayout.n1;
                            a8Var.setText(ue6.M0(z4 ? 2131751387 : 2131751111, null));
                            if (!z4) {
                                a8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                j22Var2.q2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    j22Var2.q2.S(6);
                                    break;
                                }
                            } else {
                                a8Var.setIcon(R.drawable.msg_spoiler_off);
                                j22Var2.q2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    j22Var2.q2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.J1;
                            a8 a8Var2 = chatAttachAlertPhotoLayout.p1;
                            a8Var2.setText(ue6.M0(z4 ? 2131745335 : 2131745336, null));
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
                if (entry.getValue() instanceof rr6) {
                    rr6 rr6Var = (rr6) entry.getValue();
                    rr6Var.M = z3;
                    rr6Var.R = false;
                    arrayList.add(Integer.valueOf(rr6Var.C));
                }
            }
            f62Var.N(new w52(b, arrayList, z3));
            if (j22Var.H1 != this) {
                u62Var.f();
            }
            c72 c72Var2 = j22Var.w1;
            if (c72Var2 != null) {
                c72Var2.M.invalidate();
                return;
            }
            return;
        }
        if (i == 2) {
            c72 c72Var3 = j22Var.w1;
            if (c72Var3 != null) {
                c72Var3.g0();
            }
            Iterator it2 = hashMap.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((rr6) ((Map.Entry) it2.next()).getValue()).c()) {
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
            gl.e3(new Runnable(this) { // from class: v52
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
                            j22 j22Var2 = chatAttachAlertPhotoLayout.d;
                            a8 a8Var = chatAttachAlertPhotoLayout.n1;
                            a8Var.setText(ue6.M0(z42 ? 2131751387 : 2131751111, null));
                            if (!z42) {
                                a8Var.setAnimatedIcon(R.raw.photo_spoiler);
                                j22Var2.q2.S(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    j22Var2.q2.S(6);
                                    break;
                                }
                            } else {
                                a8Var.setIcon(R.drawable.msg_spoiler_off);
                                j22Var2.q2.u(1);
                                if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                    j22Var2.q2.u(6);
                                    break;
                                }
                            }
                            break;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.J1;
                            a8 a8Var2 = chatAttachAlertPhotoLayout.p1;
                            a8Var2.setText(ue6.M0(z42 ? 2131745335 : 2131745336, null));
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
                if (entry2.getValue() instanceof rr6) {
                    rr6 rr6Var2 = (rr6) entry2.getValue();
                    rr6Var2.z = Boolean.valueOf(z4);
                    rr6Var2.R = false;
                    arrayList2.add(Integer.valueOf(rr6Var2.C));
                }
            }
            f62Var.N(new w52(c == true ? 1 : 0, arrayList2, z4));
            if (j22Var.H1 != this) {
                u62Var.f();
            }
            c72 c72Var4 = j22Var.w1;
            if (c72Var4 != null) {
                c72Var4.M.invalidate();
                return;
            }
            return;
        }
        if (i != 4) {
            if (i == 7) {
                j22Var.s1(j22Var.H1 != j22Var.w1);
                return;
            }
            if (i == 9) {
                m4b.k1(getContext(), getStarsPrice(), true, new c(this, (byte) 28), this.c);
                return;
            }
            if (i >= 10) {
                hv4 hv4Var = (hv4) this.h1.get(i - 10);
                this.f1 = hv4Var;
                hv4 hv4Var2 = this.g1;
                TextView textView = this.O;
                if (hv4Var == hv4Var2) {
                    textView.setText(ue6.M0(2131752195, null));
                } else {
                    textView.setText(hv4Var.c);
                }
                j22Var.F(true);
                u62Var.f();
                this.M.f();
                this.R.g1(0, -(f62Var.getPaddingTop() - getTopScrollOffset()));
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
                byte b2 = j22Var.Z1;
                org.telegram.ui.ActionBar.e eVar3 = j22Var.k1;
                if (b2 != 0) {
                    eVar3.startActivityForResult(createChooser, 14);
                } else {
                    eVar3.startActivityForResult(createChooser, 1);
                }
            } else {
                Intent intent3 = new Intent("android.intent.action.PICK");
                intent3.setType("image/*");
                byte b3 = j22Var.Z1;
                org.telegram.ui.ActionBar.e eVar4 = j22Var.k1;
                if (b3 != 0) {
                    eVar4.startActivityForResult(intent3, 14);
                } else {
                    eVar4.startActivityForResult(intent3, 1);
                }
            }
            j22Var.W(true);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final boolean J0() {
        if (this.K0) {
            return true;
        }
        j22 j22Var = this.d;
        if (j22Var.G0) {
            return false;
        }
        return (j22Var.k1 instanceof ov1) || j22Var.c2 || j22Var.Z1 == 2;
    }

    @Override // x12
    public final void K() {
        j22 j22Var = this.d;
        j0(j22Var != null && (j22Var.k1 instanceof ov1));
    }

    public final void K0(ac0 ac0Var, TLRPC.VideoSize videoSize, long j) {
        j22 j22Var = this.d;
        yb0 yb0Var = new yb0(j22Var.V0, j22Var.R0);
        wq5 wq5Var = j22Var.R0;
        yb0Var.R = wq5Var == null || wq5Var.c != 2;
        j22Var.k1.presentFragment(yb0Var);
        if (ac0Var != null) {
            yb0Var.q0(ac0Var);
        }
        if (videoSize != null) {
            yb0Var.r0(videoSize);
        }
        if (j != 0) {
            yb0Var.p0(j);
        }
        yb0Var.J = new t01((Object) this, (Object) yb0Var, (byte) 25);
    }

    @Override // x12
    public final void L() {
        ShutterButton shutterButton = this.w0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.c1;
        p62 p62Var = this.e0;
        spa spaVar = spa.a;
        spa spaVar2 = spa.b;
        if (z) {
            if (p62Var != null && shutterButton.getState() == spaVar2) {
                shutterButton.a(spaVar);
            }
            this.c1 = false;
            return;
        }
        if (p62Var != null && shutterButton.getState() == spaVar2) {
            E0();
            CameraController.getInstance().stopVideoRecording(this.e0.getCameraSession(), false);
            shutterButton.a(spaVar);
        }
        if (this.n0) {
            p0(false);
        }
        v0(true);
    }

    public final void L0() {
        j22 j22Var = this.d;
        if (!j22Var.g3 && this.H0 && CameraView.isCameraAllowed()) {
            if (this.e0 == null) {
                boolean z = !mb6.e(360928);
                Context context = getContext();
                Boolean bool = this.A0;
                p62 p62Var = new p62(this, context, bool != null ? bool.booleanValue() : j22Var.Y2, z);
                this.e0 = p62Var;
                org.telegram.ui.ActionBar.e eVar = j22Var.k1;
                p62Var.setRecordFile(gl.t0((eVar instanceof ov1) && ((ov1) eVar).y()));
                this.e0.setFocusable(true);
                this.e0.setFpsLimit(30);
                this.e0.setOutlineProvider(new ol0(this, (byte) 4));
                this.e0.setClipToOutline(true);
                this.e0.setContentDescription(ue6.M0(2131754847, null));
                gy gyVar = j22Var.b;
                p62 p62Var2 = this.e0;
                int indexOfChild = gyVar.indexOfChild(j22Var.d) + 1;
                int i = this.W0;
                gyVar.addView(p62Var2, indexOfChild, new FrameLayout.LayoutParams(i, i));
                this.e0.setDelegate(new j62(this));
                this.e0.setAlpha(this.H0 ? 1.0f : 0.2f);
                this.e0.setEnabled(this.H0);
                if (this.c0) {
                    this.e0.setVisibility(8);
                }
                if (!this.n0) {
                    k0();
                }
                f62 f62Var = this.Q;
                if (f62Var != null) {
                    f62Var.invalidate();
                }
                invalidate();
            }
            k9d k9dVar = this.x0;
            if (k9dVar != null) {
                k9dVar.b(false, 0.0f);
                this.N0 = 0.0f;
            }
            if (this.n0) {
                return;
            }
            this.e0.setTranslationX(this.j0[0]);
        }
    }

    public final void M0(boolean z) {
        k9d k9dVar = this.x0;
        byte b = 1;
        if (k9dVar.getTag() != null && z) {
            Runnable runnable = this.z0;
            if (runnable != null) {
                gl.r(runnable);
            }
            s52 s52Var = new s52(this, b);
            this.z0 = s52Var;
            gl.e3(s52Var, 2000L);
            return;
        }
        if (k9dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.y0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            k9dVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.y0 = animatorSet2;
            animatorSet2.setDuration(180L);
            this.y0.playTogether(ObjectAnimator.ofFloat(k9dVar, (Property<k9d, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.y0.addListener(new e62(this, b));
            this.y0.start();
            if (z) {
                s52 s52Var2 = new s52(this, (byte) 2);
                this.z0 = s52Var2;
                gl.e3(s52Var2, 2000L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00e8, code lost:
    
        if (r3.getPaddingBottom() != (gl.M(48.0f) + r9.f)) goto L31;
     */
    @Override // x12
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(int i, int i2) {
        this.d1 = true;
        byte b = this.Y0;
        j22 j22Var = this.d;
        byte b2 = 3;
        if (j22Var.m()) {
            this.Y0 = (byte) 4;
        } else if (j22Var.o()) {
            this.Y0 = (byte) 4;
        } else {
            this.Y0 = (byte) 3;
        }
        this.I1 = gl.M(48.0f) + j22Var.T.e;
        f62 f62Var = this.Q;
        ((FrameLayout.LayoutParams) f62Var.getLayoutParams()).topMargin = -this.I1;
        int M = (i - gl.M(4.0f)) - gl.M(4.0f);
        byte b3 = this.Y0;
        int i3 = M / b3;
        this.W0 = i3;
        if (this.X0 != i3 || b != b3) {
            this.X0 = i3;
            gl.d3(new s52(this, b2));
        }
        this.R.x1(Math.max(1, ((this.Y0 - 1) * gl.M(2.0f)) + (this.W0 * this.Y0)));
        u62 u62Var = this.S;
        int ceil = (int) Math.ceil((u62Var.b() - 1) / this.Y0);
        int M2 = this.b1 ? gl.M(400.0f) : nm9.y(2.0f, ceil - 1, this.W0 * ceil);
        int N0 = j22Var.N0();
        int e = rw6.e(6.0f, nf4.f(i2, M2, N0, j22Var.T.e) - gl.M(12.0f), 0);
        if (this.V != e) {
            this.V = e;
            u62Var.f();
        }
        int M3 = (((j22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) + N0) - gl.M(52.0f)) + this.I1;
        if (M3 < 0) {
            M3 = 0;
        }
        if (f62Var.getPaddingTop() == M3) {
        }
        f62Var.setPadding(gl.M(2.0f), M3, gl.M(2.0f), gl.M(48.0f) + this.f);
        this.O.setTextSize(17.0f);
        this.d1 = false;
    }

    public final void N0() {
        List list;
        k62 k62Var = this.N;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = k62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.H0) {
            if (this.i1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean J0 = J0();
                jw4 jw4Var = this.i1;
                list = J0 ? jw4Var.h : jw4Var.i;
            }
            ArrayList arrayList = new ArrayList(list);
            this.h1 = arrayList;
            Collections.sort(arrayList, new vz0(list, (byte) 2));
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
                hv4 hv4Var = (hv4) this.h1.get(i);
                kc kcVar = new kc(getContext(), O1.B(hv4Var.d), hv4Var.c, hv4Var.e.length, this.c);
                k62Var.getPopupLayout().addView(kcVar);
                kcVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
            }
        }
        this.d.F(true);
    }

    @Override // x12
    public final void O() {
        j22 j22Var = this.d;
        if (!j22Var.isShowing() || j22Var.N || PhotoViewer.r0().V0()) {
            return;
        }
        j0(false);
    }

    public final void O0() {
        f62 f62Var = this.Q;
        if (f62Var != null) {
            for (int i = 0; i < f62Var.getChildCount(); i++) {
                View childAt = f62Var.getChildAt(i);
                if (childAt instanceof nc8) {
                    ((nc8) childAt).a.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
    
        if (((ov1) r2).y() == false) goto L45;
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
    @Override // x12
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
        j22 j22Var = this.d;
        if (i > 1) {
            z77 z77Var = j22Var.L2;
            r7 r7Var = j22Var.q2;
            if (z77Var == null) {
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
                        j22Var.q2.u(4);
                    }
                    a8 a8Var = this.o1;
                    if (i <= 1) {
                        j22Var.q2.S(5);
                        j22Var.q2.S(7);
                        a8Var.setText(ue6.M0(2131745350, null));
                    } else {
                        j22Var.q2.u(5);
                        j22Var.q2.u(7);
                        if (i != 0) {
                            a8Var.setText(ue6.M0(2131745351, null));
                        }
                    }
                    if (i > 0 && getStarsPrice() <= 0) {
                        if (j22Var != null) {
                            org.telegram.ui.ActionBar.e eVar2 = j22Var.k1;
                            if (eVar2 instanceof ov1) {
                            }
                        }
                        z3 = true;
                        if (i > 0 || j22Var == null) {
                            j = 0;
                        } else {
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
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
                                                CharSequence charSequence = ((rr6) selectedPhotos.get(selectedPhotosOrder.get(i6))).a;
                                                String charSequence2 = charSequence == null ? "" : charSequence.toString();
                                                if (j22Var.j0() != null && TextUtils.isEmpty(charSequence2) && i5 == 0) {
                                                    charSequence2 = j22Var.j0().getText().toString();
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
                                    if (z6 && (j22Var.k1 instanceof ov1)) {
                                        z4 = true;
                                        if (i > 0 && j22Var != null) {
                                            eVar = j22Var.k1;
                                            if ((eVar instanceof ov1) && ae2.V(((ov1) eVar).e) && (chatFull = ((ov1) eVar).s8) != null && chatFull.paid_media_allowed) {
                                                z5 = true;
                                                if (z3) {
                                                    String M0 = ue6.M0(2131751111, null);
                                                    a8 a8Var2 = this.n1;
                                                    a8Var2.setText(M0);
                                                    a8Var2.setAnimatedIcon(R.raw.photo_spoiler);
                                                    j22Var.q2.u(3);
                                                } else if (j22Var != null) {
                                                    j22Var.q2.S(3);
                                                }
                                                if (j22Var != null) {
                                                    r7 r7Var2 = j22Var.q2;
                                                    if (getSelectedPhotosCount() == i) {
                                                        int selectedPhotosHighQualityCount = getSelectedPhotosHighQualityCount();
                                                        a8 a8Var3 = this.p1;
                                                        if (selectedPhotosHighQualityCount > 0) {
                                                            a8Var3.setText(ue6.M0(2131745335, null));
                                                            a8Var3.setIcon(R.drawable.menu_quality_sd);
                                                        } else {
                                                            a8Var3.setText(ue6.M0(2131745336, null));
                                                            a8Var3.setIcon(R.drawable.menu_quality_hd);
                                                        }
                                                        r7Var2.S(2);
                                                    } else {
                                                        r7Var2.u(2);
                                                    }
                                                }
                                                a97 a97Var = this.s1;
                                                if (z4) {
                                                    a97Var.setVisibility(8);
                                                } else {
                                                    a97Var.setVisibility(0);
                                                }
                                                if ((!z3 || z4) && (z2 || z)) {
                                                    j22Var.q2.S(6);
                                                } else {
                                                    j22Var.q2.u(6);
                                                }
                                                if (z5) {
                                                    j22Var.q2.u(9);
                                                    return;
                                                }
                                                a8 a8Var4 = this.q1;
                                                if (a8Var4 != null) {
                                                    long starsPrice = getStarsPrice();
                                                    if (starsPrice > j) {
                                                        a8Var4.setText(ue6.M0(2131747442, null));
                                                        a8Var4.setSubtext(ue6.G((int) starsPrice, "Stars", new Object[0]));
                                                    } else {
                                                        a8Var4.setText(ue6.M0(2131747444, null));
                                                        a8Var4.setSubtext(null);
                                                    }
                                                }
                                                this.Q.N(new q52(b));
                                                j22Var.q2.S(9);
                                                return;
                                            }
                                        }
                                        z5 = false;
                                        if (z3) {
                                        }
                                        if (j22Var != null) {
                                        }
                                        a97 a97Var2 = this.s1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        j22Var.q2.S(6);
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
                                    eVar = j22Var.k1;
                                    if (eVar instanceof ov1) {
                                        z5 = true;
                                        if (z3) {
                                        }
                                        if (j22Var != null) {
                                        }
                                        a97 a97Var22 = this.s1;
                                        if (z4) {
                                        }
                                        if (z3) {
                                        }
                                        j22Var.q2.S(6);
                                        if (z5) {
                                        }
                                    }
                                }
                                z5 = false;
                                if (z3) {
                                }
                                if (j22Var != null) {
                                }
                                a97 a97Var222 = this.s1;
                                if (z4) {
                                }
                                if (z3) {
                                }
                                j22Var.q2.S(6);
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
                        if (j22Var != null) {
                        }
                        a97 a97Var2222 = this.s1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        j22Var.q2.S(6);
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
                    if (j22Var != null) {
                    }
                    a97 a97Var22222 = this.s1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    j22Var.q2.S(6);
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
                        if (j22Var != null) {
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
                        if (j22Var != null) {
                        }
                        a97 a97Var222222 = this.s1;
                        if (z4) {
                        }
                        if (z3) {
                        }
                        j22Var.q2.S(6);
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
                    if (j22Var != null) {
                    }
                    a97 a97Var2222222 = this.s1;
                    if (z4) {
                    }
                    if (z3) {
                    }
                    j22Var.q2.S(6);
                    if (z5) {
                    }
                }
            }
        }
        r7 r7Var3 = j22Var.q2;
        r7 r7Var4 = j22Var.q2;
        r7Var3.u(0);
        if (i == 0) {
            r7Var4.S(4);
            r7Var4.u(1);
        } else if (this.L0 && getStarsPrice() <= 0 && j22Var.L2 == null) {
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
            if (j22Var != null) {
            }
            a97 a97Var22222222 = this.s1;
            if (z4) {
            }
            if (z3) {
            }
            j22Var.q2.S(6);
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
        if (j22Var != null) {
        }
        a97 a97Var222222222 = this.s1;
        if (z4) {
        }
        if (z3) {
        }
        j22Var.q2.S(6);
        if (z5) {
        }
    }

    public final void P0() {
        ArrayList arrayList;
        if (this.d.k1 instanceof ov1) {
            f62 f62Var = this.Q;
            int childCount = f62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = M1;
                if (i >= childCount) {
                    break;
                }
                View childAt = f62Var.getChildAt(i);
                if (childAt instanceof nc8) {
                    nc8 nc8Var = (nc8) childAt;
                    rr6 t0 = t0(((Integer) nc8Var.getTag()).intValue());
                    if (t0 != null) {
                        nc8Var.setNum(arrayList.indexOf(Integer.valueOf(t0.C)));
                    }
                }
                i++;
            }
            f62 f62Var2 = this.K;
            int childCount2 = f62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = f62Var2.getChildAt(i2);
                if (childAt2 instanceof nc8) {
                    nc8 nc8Var2 = (nc8) childAt2;
                    rr6 t02 = t0(((Integer) nc8Var2.getTag()).intValue());
                    if (t02 != null) {
                        nc8Var2.setNum(arrayList.indexOf(Integer.valueOf(t02.C)));
                    }
                }
            }
        }
    }

    @Override // x12
    public final boolean Q(int i) {
        if (!this.n0) {
            return false;
        }
        if (i != 24 && i != 25 && i != 79 && i != 85) {
            return false;
        }
        ((d62) this.w0.getDelegate()).a();
        return true;
    }

    public final void Q0() {
        ArrayList arrayList;
        u62 u62Var;
        HashMap hashMap;
        j22 j22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = j22Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = j22Var.k1;
        if (eVar instanceof ov1) {
            f62 f62Var = this.Q;
            int childCount = f62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = M1;
                u62Var = this.S;
                hashMap = L1;
                if (i >= childCount) {
                    break;
                }
                View childAt = f62Var.getChildAt(i);
                if (childAt instanceof nc8) {
                    nc8 nc8Var = (nc8) childAt;
                    int S = RecyclerView.S(childAt);
                    if (u62Var.f && S > this.Y0) {
                        S--;
                    }
                    if (u62Var.d && this.f1 == this.g1) {
                        S--;
                    }
                    rr6 t0 = t0(S);
                    nc8Var.setHasSpoiler(t0 != null && t0.M);
                    nc8Var.setHighQuality(t0 != null && t0.c());
                    if ((eVar2 instanceof ov1) && j22Var.X2) {
                        nc8Var.c(t0 != null ? arrayList.indexOf(Integer.valueOf(t0.C)) : -1, t0 != null && hashMap.containsKey(Integer.valueOf(t0.C)), true);
                    } else {
                        nc8Var.c(-1, t0 != null && hashMap.containsKey(Integer.valueOf(t0.C)), true);
                    }
                }
                i++;
            }
            f62 f62Var2 = this.K;
            int childCount2 = f62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = f62Var2.getChildAt(i2);
                if (childAt2 instanceof nc8) {
                    nc8 nc8Var2 = (nc8) childAt2;
                    int S2 = RecyclerView.S(childAt2);
                    if (u62Var.f && S2 > this.Y0) {
                        S2--;
                    }
                    if (u62Var.d && this.f1 == this.g1) {
                        S2--;
                    }
                    rr6 t02 = t0(S2);
                    nc8Var2.setHasSpoiler(t02 != null && t02.M);
                    nc8Var2.setHighQuality(t02 != null && t02.c());
                    if ((eVar2 instanceof ov1) && j22Var.X2) {
                        nc8Var2.c(t02 != null ? arrayList.indexOf(Integer.valueOf(t02.C)) : -1, t02 != null && hashMap.containsKey(Integer.valueOf(t02.C)), true);
                    } else {
                        nc8Var2.c(-1, t02 != null && hashMap.containsKey(Integer.valueOf(t02.C)), true);
                    }
                }
            }
        }
    }

    public final void R0(boolean z) {
        TextView textView = this.B0;
        if (textView != null) {
            j22 j22Var = this.d;
            byte b = j22Var.Z1;
            qx0 qx0Var = j22Var.v2;
            if (b != 0 || j22Var.c2 || j22Var.I0) {
                return;
            }
            HashMap hashMap = L1;
            Iterator it = hashMap.entrySet().iterator();
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                if (((rr6) ((Map.Entry) it.next()).getValue()).b) {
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
                textView.setText(ue6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    qx0Var.setText(ue6.G(max, "PhotosSelected", new Object[0]));
                }
            } else if (z3) {
                textView.setText(ue6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    qx0Var.setText(ue6.G(max, "MediaSelected", new Object[0]));
                }
            } else {
                textView.setText(ue6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    qx0Var.setText(ue6.G(max, "VideosSelected", new Object[0]));
                }
            }
            j22Var.N0 = max > 1;
            j22Var.F(true);
            this.b0 = max;
        }
    }

    @Override // x12
    public final void T(x12 x12Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.H1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.N.setVisibility(0);
        boolean z = x12Var instanceof c72;
        TextView textView = this.O;
        if (z) {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53.j);
            this.H1 = interpolator;
            interpolator.start();
        } else {
            o0();
            textView.setAlpha(1.0f);
        }
        j22 j22Var = this.d;
        j22Var.g2.setTitle("");
        j22Var.F(true);
        if (!z) {
            this.R.g1(0, 0);
        }
        k0();
        F0();
    }

    @Override // x12
    public final void U() {
        this.c0 = false;
        p62 p62Var = this.e0;
        if (p62Var != null) {
            p62Var.setVisibility(0);
        }
        if (this.G0) {
            this.G0 = false;
            j0(true);
        }
    }

    @Override // x12
    public final void V() {
        this.Q.C0(0);
    }

    @Override // x12
    public final void b0(hq hqVar) {
        hqVar.d(this.p0 || this.n0 || !this.S.e || this.a1 || this.b1);
        p62 p62Var = this.e0;
        hqVar.d((p62Var == null || !p62Var.isInited() || this.c0) ? false : true);
        hqVar.d(this.e0 != null);
    }

    @Override // x12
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
                if (obj3 instanceof rr6) {
                    rr6 clone = ((rr6) obj3).clone();
                    CharSequence[] charSequenceArr = {editable};
                    clone.n = nv6.d0(dgc.t0).Y(charSequenceArr, false, true);
                    clone.a = charSequenceArr[0];
                    obj = clone;
                } else {
                    boolean z = obj3 instanceof vr6;
                    obj = obj3;
                    if (z) {
                        vr6 clone2 = ((vr6) obj3).clone();
                        CharSequence[] charSequenceArr2 = {editable};
                        clone2.n = nv6.d0(dgc.t0).Y(charSequenceArr2, false, true);
                        clone2.I = charSequenceArr2[0];
                        obj = clone2;
                    }
                }
                hashMap.put(obj2, obj);
            }
            i++;
        }
    }

    @Override // x12
    public final boolean d() {
        return !this.n0;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.o4) {
            j0(false);
        }
    }

    @Override // x12
    public final boolean e() {
        Iterator it = L1.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof rr6) {
                if (((rr6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof vr6) && ((vr6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(rr6 rr6Var, int i) {
        Integer valueOf = Integer.valueOf(rr6Var.C);
        HashMap hashMap = L1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = M1;
        if (containsKey) {
            rr6Var.N = 0L;
            rr6Var.M = false;
            rr6Var.O = null;
            rr6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            R0(false);
            P0();
            if (i >= 0) {
                rr6Var.e();
                this.w1.X(i);
            }
            return indexOf;
        }
        rr6Var.N = getStarsPrice();
        rr6Var.M = getStarsPrice() > 0;
        rr6Var.R = false;
        if (u0()) {
            rr6Var.O = Boolean.valueOf(!h0());
        }
        rr6Var.z = Boolean.valueOf(rr6Var.c());
        boolean l0 = l0(true);
        hashMap.put(valueOf, rr6Var);
        arrayList.add(valueOf);
        if (l0) {
            Q0();
            return -1;
        }
        R0(true);
        return -1;
    }

    @Override // x12
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, rectF, this.Q, true);
        h(canvas, rectF, this.T, false);
    }

    public final void f0() {
        p62 p62Var = this.e0;
        if (p62Var != null) {
            if (!this.n0) {
                p62Var.setTranslationX(this.j0[0]);
            }
            int i = this.W0;
            int M = gl.M(2.0f) + (i << 1);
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
            gl.d3(new sy1(this, layoutParams, (byte) 20));
        }
    }

    /* JADX WARN: Type inference failed for: r2v13, types: [int[], java.io.Serializable] */
    public final void g0() {
        kv4 kv4Var;
        int i;
        int i2;
        hv4 hv4Var;
        hv4 hv4Var2;
        if (this.j1 == null) {
            return;
        }
        if (PhotoViewer.r0().V0() && !MediaController.Z1) {
            gl.e3(this.k1, 500L);
            return;
        }
        jw4 jw4Var = this.j1;
        on onVar = null;
        this.j1 = null;
        hv4 hv4Var3 = this.f1;
        boolean z = hv4Var3 == this.g1;
        u62 u62Var = this.S;
        Object[] O = u62Var.O();
        lr0 lr0Var = this.R;
        int K0 = lr0Var.K0();
        View m = K0 != -1 ? lr0Var.m(K0) : null;
        f62 f62Var = this.Q;
        if (m != null) {
            i = kc9.y(m) - f62Var.getPaddingTop();
            if (K0 < O.length) {
                Object obj = O[K0];
                if ((obj instanceof kv4) && (hv4Var2 = this.f1) != null) {
                    kv4[] kv4VarArr = hv4Var2.e;
                    if (kv4VarArr.length > 0 && obj != kv4VarArr[0]) {
                        kv4Var = (kv4) obj;
                    }
                }
            }
            kv4Var = null;
        } else {
            kv4Var = null;
            i = 0;
            K0 = -1;
        }
        this.i1 = jw4Var;
        O1.U(jw4Var, new x22((byte) 8));
        hv4 hv4Var4 = jw4Var == null ? null : J0() ? jw4Var.e : jw4Var.f;
        this.g1 = hv4Var4;
        hv4 hv4Var5 = this.f1;
        j22 j22Var = this.d;
        if (hv4Var5 == null || z || (j22Var != null && j22Var.H0)) {
            this.f1 = hv4Var4;
        } else {
            hv4 d = jw4Var.d(hv4Var5);
            this.f1 = d != null ? d : this.g1;
            if (d == null) {
                this.O.setText(ue6.M0(2131752195, null));
            }
        }
        this.m1 = false;
        this.T.c();
        boolean z2 = hv4Var3 != null && (hv4Var = this.f1) != null && hv4Var3.a == hv4Var.a && hv4Var3.b == hv4Var.b;
        boolean z3 = f62Var.H && j22Var.isShowing() && j22Var.H1 == this;
        if (z2 && z3) {
            kv4[] kv4VarArr2 = hv4Var3.e;
            kv4[] kv4VarArr3 = this.f1.e;
            iv4 iv4Var = new iv4();
            iv4Var.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= kv4VarArr2.length && i4 >= kv4VarArr3.length) {
                    break;
                }
                if (i3 < kv4VarArr2.length && i4 < kv4VarArr3.length) {
                    kv4 kv4Var2 = kv4VarArr2[i3];
                    kv4 kv4Var3 = kv4VarArr3[i4];
                    if (kv4Var2 != kv4Var3) {
                        int a = kv4.a(kv4Var2, kv4Var3);
                        if (a == 0) {
                            if (!kv4Var2.c(kv4Var3)) {
                                iv4Var.a(2, i4, 1);
                            }
                        } else if (a < 0) {
                            iv4Var.a(0, i4, 1);
                            i3++;
                        } else {
                            iv4Var.a(1, i4, 1);
                            i4++;
                        }
                    }
                    i3++;
                    i4++;
                } else if (i3 < kv4VarArr2.length) {
                    iv4Var.a(0, i4, kv4VarArr2.length - i3);
                    i3 = kv4VarArr2.length;
                } else {
                    iv4Var.a(1, i4, kv4VarArr3.length - i4);
                    i4 = kv4VarArr3.length;
                }
            }
            onVar = new on(iv4Var.a, iv4Var.b, iv4Var.c, (int[]) iv4Var.e);
        }
        Object[] O2 = u62Var.O();
        if (onVar == null || onVar.d + onVar.e > 300) {
            i2 = 0;
            u62Var.f();
        } else {
            i2 = 0;
            l28.a(new h62(O, O2), false).c(u62Var);
            u62Var.l(0, u62Var.b());
        }
        if (K0 != -1 && z2 && z3) {
            if (kv4Var != null) {
                while (true) {
                    if (i2 >= O2.length) {
                        break;
                    }
                    Object obj2 = O2[i2];
                    if (obj2 instanceof kv4) {
                        kv4 kv4Var4 = (kv4) obj2;
                        if (kv4Var4.a == kv4Var.a && kv4Var4.c == kv4Var.c) {
                            K0 = i2;
                            break;
                        }
                    }
                    i2++;
                }
            }
            if (K0 < O2.length) {
                lr0Var.g1(K0, i);
            }
        }
        this.M.f();
        N0();
    }

    public List<Object> getAllPhotosArray() {
        hv4 hv4Var = this.f1;
        ArrayList arrayList = K1;
        return hv4Var != null ? new zv4(arrayList, this.f1.e, O1) : !arrayList.isEmpty() ? arrayList : new ArrayList(0);
    }

    @Override // x12
    public int getButtonsHideOffset() {
        return this.d.N0() + super.getButtonsHideOffset();
    }

    public float getCameraOpenProgress() {
        return this.q0;
    }

    @Override // x12
    public int getCurrentItemTop() {
        f62 f62Var = this.Q;
        int childCount = f62Var.getChildCount();
        j44 j44Var = this.T;
        if (childCount <= 0) {
            f62Var.setTopGlowOffset(f62Var.getPaddingTop());
            j44Var.setTranslationY(0.0f);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = f62Var.getChildAt(0);
        eb9 eb9Var = (eb9) f62Var.H(childAt);
        int top = childAt.getTop() - this.I1;
        int M = gl.M(7.0f);
        if (top < gl.M(7.0f) || eb9Var == null || eb9Var.b() != 0) {
            top = M;
        }
        j44Var.setTranslationY(f62Var.getTranslationY() + ((((getMeasuredHeight() - top) - gl.M(50.0f)) - j44Var.getMeasuredHeight()) / 2.0f) + top);
        f62Var.setTopGlowOffset(top);
        return top;
    }

    @Override // x12
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override // x12
    public e22 getHeaderSpec() {
        e22 headerSpec = super.getHeaderSpec();
        s52 s52Var = null;
        TextView textView = this.O;
        headerSpec.a = textView != null ? textView.getText() : null;
        ArrayList arrayList = this.h1;
        if (arrayList != null && !arrayList.isEmpty()) {
            s52Var = this.z1;
        }
        headerSpec.b = s52Var;
        this.d.c0(headerSpec, false);
        return headerSpec;
    }

    @Override // x12
    public int getListTopPadding() {
        return this.Q.getPaddingTop();
    }

    @Override // x12
    public int getSelectedItemsCount() {
        return M1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return L1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : L1.values()) {
            if (obj instanceof rr6) {
                rr6 rr6Var = (rr6) obj;
                if (!rr6Var.b && rr6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : L1.values()) {
            if (obj instanceof rr6) {
                rr6 rr6Var = (rr6) obj;
                if (rr6Var.c() && !rr6Var.b && rr6Var.s == null) {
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
            return ((rr6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    @Override // x12
    public final void i() {
        boolean z = this.t1;
        int i = z ? etb.Yg : etb.j5;
        int i2 = etb.c7;
        atb atbVar = this.c;
        this.T.setTextColor(etb.v0(i2, atbVar));
        int i3 = etb.A5;
        f62 f62Var = this.Q;
        cub.H(f62Var, i3, atbVar);
        f62Var.L(0);
        cub.X(this.O, i, atbVar);
        int v0 = etb.v0(z ? etb.Yg : etb.E8, atbVar);
        k62 k62Var = this.N;
        k62Var.O(v0, false);
        k62Var.O(etb.v0(z ? etb.Yg : etb.E8, atbVar), true);
        k62Var.I(etb.v0(z ? etb.ah : etb.G8, atbVar));
        etb.A1(etb.v0(i, atbVar), this.P);
    }

    @Override // x12
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.T);
    }

    public final void j0(boolean z) {
        u62 u62Var;
        j22 j22Var = this.d;
        boolean z2 = j22Var.W0;
        org.telegram.ui.ActionBar.e eVar = j22Var.k1;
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
        if (wja.v0) {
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
                if (z || wja.L0) {
                    CameraController.getInstance().initCamera(null);
                }
                z5 = CameraController.getInstance().isCameraInitied();
                this.Z0 = z5;
            }
        } else {
            this.Z0 = false;
        }
        if ((z3 != z5 || z4 != this.a1) && (u62Var = this.S) != null) {
            u62Var.f();
        }
        if (j22Var.W0 || !j22Var.isShowing() || !this.Z0 || j22Var.f.b == 0 || this.n0) {
            return;
        }
        L0();
    }

    public final void k0() {
        zc9 L;
        float[] fArr;
        if (PhotoViewer.C0() && PhotoViewer.r0().o5 != null && PhotoViewer.r0().o5.W) {
            return;
        }
        p62 p62Var = this.e0;
        if (p62Var != null) {
            p62Var.invalidateOutline();
        }
        int i = this.Y0 - 1;
        f62 f62Var = this.Q;
        zc9 L2 = f62Var.L(i);
        if (L2 != null) {
            L2.a.invalidateOutline();
        }
        if ((!this.S.d || !this.Z0 || this.f1 != this.g1) && (L = f62Var.L(0)) != null) {
            L.a.invalidateOutline();
        }
        p62 p62Var2 = this.e0;
        if (p62Var2 != null) {
            p62Var2.invalidate();
        }
        j22 j22Var = this.d;
        n62 n62Var = this.g0;
        if (n62Var != null) {
            ((ViewGroup.MarginLayoutParams) n62Var.getLayoutParams()).topMargin = gl.M(2.0f) + j22Var.T.c;
        }
        if (this.Z0) {
            int childCount = f62Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.j0;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = f62Var.getChildAt(i2);
                if (!(childAt instanceof hc8)) {
                    i2++;
                } else if (childAt.isAttachedToWindow()) {
                    float y = getY() + f62Var.getY() + childAt.getY();
                    float y2 = j22Var.d.getY() + y;
                    float x = (j22Var.d.getX() + (getX() + (f62Var.getX() + childAt.getX()))) - j22Var.T.b;
                    j22Var.T();
                    ky kyVar = j22Var.f3;
                    float f = kyVar.F > 0.0f ? kyVar.E : kyVar.u;
                    zb1 zb1Var = j22Var.G4;
                    if (zb1Var != null && zb1Var.g()) {
                        f = Math.max(f, j22Var.G4.e() + j22Var.G4.getY());
                    }
                    float f2 = y < f ? f - y : 0.0f;
                    if (f2 != this.l0) {
                        this.l0 = f2;
                        p62 p62Var3 = this.e0;
                        if (p62Var3 != null) {
                            p62Var3.invalidateOutline();
                            this.e0.invalidate();
                        }
                    }
                    float f3 = kyVar.H > 0.0f ? kyVar.G : kyVar.e;
                    zb1 zb1Var2 = j22Var.G4;
                    if (zb1Var2 != null) {
                        f3 -= zb1Var2.d() - gl.M(6.0f);
                    }
                    if (childAt.getMeasuredHeight() + y > f3) {
                        this.m0 = Math.min(-gl.M(5.0f), y - f3) + childAt.getMeasuredHeight();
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
                p62 p62Var4 = this.e0;
                if (p62Var4 != null) {
                    p62Var4.invalidateOutline();
                    this.e0.invalidate();
                }
            }
            fArr[0] = gl.M(-400.0f);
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
                if (!(obj instanceof rr6)) {
                    break;
                }
                e0((rr6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean m0(rr6 rr6Var) {
        boolean z = this.I0;
        atb atbVar = this.c;
        j22 j22Var = this.d;
        if (z || !rr6Var.b) {
            if (this.J0 || rr6Var.b) {
                return false;
            }
            if (!j22Var.L()) {
                psb.y(null, 2131749305, new p31(j22Var.y2, atbVar), null);
                return true;
            }
        } else if (!j22Var.L()) {
            psb.y(null, 2131749301, new p31(j22Var.y2, atbVar), null);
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
        String M0 = ue6.M0(2131751111, null);
        a8 a8Var = this.n1;
        a8Var.setText(M0);
        a8Var.setAnimatedIcon(R.raw.photo_spoiler);
        this.d.q2.S(1);
        HashMap hashMap = L1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((rr6) ((Map.Entry) it.next()).getValue()).e();
            }
            hashMap.clear();
            M1.clear();
        }
        ArrayList arrayList = K1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                rr6 rr6Var = (rr6) arrayList.get(i);
                new File(rr6Var.I).delete();
                if (rr6Var.h != null) {
                    new File(rr6Var.h).delete();
                }
                if (rr6Var.c != null) {
                    new File(rr6Var.c).delete();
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
            u62 u62Var = this.S;
            if (u62Var != null) {
                u62Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        k0();
    }

    public final void p0(boolean z) {
        p62 p62Var;
        if (this.E0 || this.e0 == null) {
            return;
        }
        int i = this.W0;
        int[] iArr = this.r0;
        iArr[1] = i;
        iArr[2] = gl.M(2.0f) + (i << 1);
        Runnable runnable = this.z0;
        if (runnable != null) {
            gl.r(runnable);
            this.z0 = null;
        }
        gl.j3(this.d, ((double) gl.B(etb.v0(etb.a7, this.c))) > 0.721d);
        TextView textView = this.B0;
        f62 f62Var = this.K;
        yc ycVar = this.v0;
        f62 f62Var2 = this.Q;
        ImageView[] imageViewArr = this.h0;
        k9d k9dVar = this.x0;
        if (z) {
            this.C1 = this.e0.getTranslationY();
            this.p0 = true;
            if (f62Var2 != null) {
                f62Var2.invalidate();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(ycVar, (Property<yc, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(k9dVar, (Property<k9d, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(f62Var, (Property<f62, Float>) property, 0.0f));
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
            animatorSet.setInterpolator(q53.f);
            animatorSet.addListener(new e62(this, (byte) 3));
            animatorSet.start();
        } else {
            this.B1 = false;
            setAlertKeepScreenOn(false);
            setCameraOpenProgress(0.0f);
            iArr[0] = 0;
            setCameraOpenProgress(0.0f);
            ycVar.setAlpha(0.0f);
            ycVar.setVisibility(8);
            k9dVar.setAlpha(0.0f);
            k9dVar.setTag(null);
            k9dVar.setVisibility(8);
            f62Var.setAlpha(0.0f);
            textView.setAlpha(0.0f);
            f62Var.setVisibility(8);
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
            p62 p62Var2 = this.e0;
            if (p62Var2 != null) {
                p62Var2.setFpsLimit(30);
                this.e0.setSystemUiVisibility(1024);
            }
            if (f62Var2 != null) {
                f62Var2.invalidate();
            }
        }
        p62 p62Var3 = this.e0;
        if (p62Var3 != null) {
            p62Var3.setImportantForAccessibility(0);
        }
        f62Var2.setImportantForAccessibility(0);
        if (mb6.e(360928) || (p62Var = this.e0) == null) {
            return;
        }
        p62Var.showTexture(false, z);
    }

    @Override // x12
    public final int q() {
        return 1;
    }

    public final float q0(View view) {
        j22 j22Var = this.d;
        ky kyVar = j22Var.f3;
        return gl.S1(j22Var.d.getY() + (kyVar.H > 0.0f ? kyVar.G : kyVar.e), j22Var.b.getHeight(), this.q0) - view.getY();
    }

    public final float r0(View view) {
        j22 j22Var = this.d;
        ky kyVar = j22Var.f3;
        return gl.S1(j22Var.d.getY() + (kyVar.F > 0.0f ? kyVar.E : kyVar.u), 0.0f, this.q0) - view.getY();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.d1) {
            return;
        }
        super.requestLayout();
    }

    @Override // x12
    public final void s() {
        k0();
        invalidate();
    }

    public final nc8 s0(int i) {
        f62 f62Var = this.Q;
        int childCount = f62Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = f62Var.getChildAt(i2);
            if (childAt.getTop() < f62Var.getMeasuredHeight() - this.d.i0() && (childAt instanceof nc8)) {
                nc8 nc8Var = (nc8) childAt;
                if (nc8Var.getImageView().getTag() != null && ((Integer) nc8Var.getImageView().getTag()).intValue() == i) {
                    return nc8Var;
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
        j22 j22Var = this.d;
        j22Var.getClass();
        gy gyVar = j22Var.b;
        float width = gyVar.getWidth();
        float height = gyVar.getHeight();
        float[] fArr = this.j0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.C1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
        float textureHeight = this.e0.getTextureHeight(f2, f3) / this.e0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.B1;
        p62 p62Var = this.e0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            p62Var.getTextureView().setScaleX(f10);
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
            p62Var.getTextureView().setScaleX(1.0f);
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
                rr6 rr6Var = (rr6) ((Map.Entry) it.next()).getValue();
                rr6Var.N = j;
                rr6Var.M = j > 0;
                rr6Var.R = false;
            }
        }
        P(getSelectedItemsCount());
        if (l0(false)) {
            Q0();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        j22 j22Var = this.d;
        if (j22Var.E == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            f62 f62Var = this.Q;
            int childCount = f62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = f62Var.getChildAt(i);
                if (childAt instanceof nc8) {
                    nc8 nc8Var = (nc8) childAt;
                    float f3 = 1.0f + f2;
                    nc8Var.getCheckBox().setScaleX(f3);
                    nc8Var.getCheckBox().setScaleY(f3);
                }
            }
        }
        super.setTranslationY(f);
        j22Var.d.invalidate();
        invalidate();
    }

    @Override // x12
    public final void t() {
        k0();
        p62 p62Var = this.e0;
        if (p62Var != null) {
            p62Var.invalidateOutline();
            this.e0.invalidate();
        }
        invalidate();
    }

    public final rr6 t0(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = K1;
        int size = arrayList.size();
        if (i < size) {
            return (rr6) arrayList.get(i);
        }
        int i2 = i - size;
        hv4 hv4Var = this.f1;
        if (hv4Var == null) {
            return null;
        }
        kv4[] kv4VarArr = hv4Var.e;
        if (i2 < kv4VarArr.length) {
            return O1.B(kv4VarArr[i2]);
        }
        return null;
    }

    @Override // x12
    public final boolean u(MotionEvent motionEvent) {
        p62 p62Var;
        if (!this.p0) {
            if (this.n0 && motionEvent != null) {
                boolean z = this.S0;
                k9d k9dVar = this.x0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.Q0;
                    k9dVar.getHitRect(rect);
                    if (k9dVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    f62 f62Var = this.K;
                    TextView textView = this.B0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.h0;
                    yc ycVar = this.v0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.O0 && motionEvent.getPointerCount() == 2 && !this.U0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (this.P0) {
                                if (this.e0 != null) {
                                    float M = (hypot - this.M0) / gl.M(100.0f);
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
                                    k9dVar.b(false, f);
                                    this.d.d.invalidate();
                                    this.e0.setZoom(this.N0);
                                    M0(true);
                                    return true;
                                }
                            } else if (Math.abs(hypot - this.M0) >= gl.a1(false, 0.4f)) {
                                this.M0 = hypot;
                                this.P0 = true;
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f3 = y - this.R0;
                            if (this.T0) {
                                if (Math.abs(f3) > gl.a1(false, 0.4f)) {
                                    this.T0 = false;
                                    this.U0 = true;
                                    return true;
                                }
                            } else if (this.U0 && (p62Var = this.e0) != null) {
                                p62Var.setTranslationY(p62Var.getTranslationY() + f3);
                                this.R0 = y;
                                k9dVar.setTag(null);
                                Runnable runnable = this.z0;
                                if (runnable != null) {
                                    gl.r(runnable);
                                    this.z0 = null;
                                }
                                if (ycVar.getTag() == null) {
                                    ycVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(ycVar, (Property<yc, Float>) property, 0.0f), ObjectAnimator.ofFloat(k9dVar, (Property<k9d, Float>) property, 0.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(f62Var, (Property<f62, Float>) property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(q53.f);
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
                            p62 p62Var2 = this.e0;
                            if (p62Var2 != null) {
                                if (Math.abs(p62Var2.getTranslationY()) > this.e0.getMeasuredHeight() / 6.0f) {
                                    p0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.e0, (Property<p62, Float>) View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(ycVar, (Property<yc, Float>) property, 1.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(f62Var, (Property<f62, Float>) property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.u0);
                                animatorSet2.start();
                                ycVar.setTag(null);
                                return true;
                            }
                        } else {
                            p62 p62Var3 = this.e0;
                            if (p62Var3 != null && !this.P0) {
                                p62Var3.getLocationOnScreen(this.k0);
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
        q62 q62Var = this.f0;
        q62Var.j();
        q62Var.e = -1;
        p62 p62Var = this.e0;
        p62Var.setDelegate(null);
        p62Var.destroy(z, null);
        AnimatorSet animatorSet = this.d0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d0 = null;
        }
        this.e0 = null;
        gl.e3(new sy1(this, p62Var, (byte) 19), 300L);
        this.o0 = false;
    }

    @Override // x12
    public final void w() {
        or7.e().n(this, or7.o4);
        nw4.a().c(this.l1);
        gl.r(this.k1);
        this.j1 = null;
    }

    public final boolean w0() {
        Activity X = gl.X(getContext());
        if (X == null) {
            X = this.d.k1.getParentActivity();
        }
        if (X != null) {
            return Build.VERSION.SDK_INT >= 33 ? (X.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && X.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true : X.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
        }
        return true;
    }

    @Override // x12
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

    @Override // x12
    public final void y(int i) {
        v0((i == 0 || i == 2) ? false : true);
    }

    public final int y0() {
        j22 j22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = j22Var.k1;
        return ((eVar instanceof ov1) && ((ov1) eVar).g4 == 5) ? eVar.getMessagesController().l4.q0.f() - ((ov1) j22Var.k1).M6.size() : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:22|(1:24)|(1:29)|(6:31|(5:33|(1:35)|36|(1:38)|(1:40))|98|42|(1:97)|46)(1:99)|(1:96)(1:51)|52|53|54|55|(4:57|58|(2:60|61)|63)|64|65|66|67|68|69) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (pp1.t(r13) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015e, code lost:
    
        zd4.g(r0, true);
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
        j22 j22Var = this.d;
        boolean z = j22Var.W0;
        org.telegram.ui.ActionBar.e eVar = j22Var.k1;
        if (z) {
            return;
        }
        J1 = true;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        if (i == 0) {
            PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.c);
            PhotoViewer r0 = PhotoViewer.r0();
            int i4 = j22Var.W2;
            boolean z2 = j22Var.X2;
            r0.h = i4;
            r0.n = z2;
            Pair O0 = gl.O0(str);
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
                    rr6 rr6Var = new rr6(i6, str, ((Integer) O0.first).intValue(), false, i5, i3);
                    rr6Var.m(O0);
                    rr6Var.L = true;
                    C0(rr6Var, false, true);
                    return;
                }
            } catch (Exception unused2) {
                i2 = 0;
            }
            int i52 = i2;
            int i62 = N1;
            N1 = i62 - 1;
            rr6 rr6Var2 = new rr6(i62, str, ((Integer) O0.first).intValue(), false, i52, i3);
            rr6Var2.m(O0);
            rr6Var2.L = true;
            C0(rr6Var2, false, true);
            return;
        }
        if (i == 2) {
            if (r11.a) {
                zd4.b("pic path " + str);
            }
            if (intent != null && str != null && pp1.t(str)) {
                intent = null;
            }
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    if (r11.a) {
                        zd4.b("video record uri " + data.toString());
                    }
                    str2 = gl.T0(data);
                    if (r11.a) {
                        zd4.b("resolved path = " + str2);
                    }
                    if (str2 != null) {
                    }
                }
                str2 = str;
                if (!(eVar instanceof ov1) || !((ov1) eVar).y()) {
                    gl.e(str);
                }
                str3 = null;
            } else {
                str2 = null;
                str3 = str;
            }
            String str4 = (str2 == null && str3 != null && pp1.t(str3)) ? str3 : str2;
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
                zd4.g(e2, true);
            }
            try {
                mediaMetadataRetriever.setDataSource(str4);
                r13 = mediaMetadataRetriever.extractMetadata(9) != null ? (int) Math.ceil(Long.parseLong(r0) / 1000.0f) : 0L;
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                e = e3;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                zd4.g(e, true);
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                Bitmap q = oca.q(1, str4);
                File file = new File(ud4.A(4), "-2147483648_" + wja.p() + ".jpg");
                q.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file));
                wja.x();
                int i7 = N1;
                N1 = i7 - 1;
                rr6 rr6Var3 = new rr6(i7, str4, 0, true, q.getWidth(), q.getHeight());
                rr6Var3.E = (int) r13;
                rr6Var3.c = file.getAbsolutePath();
                C0(rr6Var3, false, true);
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
                    zd4.g(e4, true);
                    throw th;
                }
            }
            Bitmap q2 = oca.q(1, str4);
            File file2 = new File(ud4.A(4), "-2147483648_" + wja.p() + ".jpg");
            q2.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file2));
            wja.x();
            int i72 = N1;
            N1 = i72 - 1;
            rr6 rr6Var32 = new rr6(i72, str4, 0, true, q2.getWidth(), q2.getHeight());
            rr6Var32.E = (int) r13;
            rr6Var32.c = file2.getAbsolutePath();
            C0(rr6Var32, false, true);
        }
    }
}
