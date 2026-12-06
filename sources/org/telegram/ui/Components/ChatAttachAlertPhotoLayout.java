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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class ChatAttachAlertPhotoLayout extends p22 implements ut7 {
    public static boolean J1;
    public static final ArrayList K1 = new ArrayList();
    public static final HashMap L1 = new HashMap();
    public static final ArrayList M1 = new ArrayList();
    public static int N1 = -1;
    public static final mx4 O1 = new mx4((byte) 0);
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
    public final x62 K;
    public boolean K0;
    public final rs L;
    public boolean L0;
    public final m72 M;
    public float M0;
    public final c72 N;
    public float N0;
    public final TextView O;
    public boolean O0;
    public final Drawable P;
    public boolean P0;
    public final x62 Q;
    public final Rect Q0;
    public final ds0 R;
    public float R0;
    public final m72 S;
    public boolean S0;
    public final j54 T;
    public boolean T0;
    public final if9 U;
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
    public h72 e0;
    public int e1;
    public final i72 f0;
    public pw4 f1;
    public final f72 g0;
    public pw4 g1;
    public final ImageView[] h0;
    public ArrayList h1;
    public boolean i0;
    public tx4 i1;
    public final float[] j0;
    public tx4 j1;
    public final int[] k0;
    public final k62 k1;
    public float l0;
    public final j72 l1;
    public float m0;
    public boolean m1;
    public boolean n0;
    public final c8 n1;
    public boolean o0;
    public final c8 o1;
    public boolean p0;
    public final c8 p1;
    public float q0;
    public final c8 q1;
    public final int[] r0;
    public final c8 r1;
    public int s0;
    public final la7 s1;
    public u62 t0;
    public final boolean t1;
    public final DecelerateInterpolator u0;
    public final io u1;
    public final ld v0;
    public boolean v1;
    public final ShutterButton w0;
    public final a72 w1;
    public final dcd x0;
    public final ph x1;
    public AnimatorSet y0;
    public ct6 y1;
    public Runnable z0;
    public final k62 z1;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatAttachAlertPhotoLayout(b32 b32Var, Context context, boolean z, boolean z2, nvb nvbVar) {
        super(b32Var, nvbVar, context);
        this.h0 = new ImageView[2];
        this.j0 = new float[2];
        this.k0 = new int[2];
        byte b = 5;
        this.r0 = new int[5];
        this.u0 = new DecelerateInterpolator(1.5f);
        this.A0 = null;
        this.Q0 = new Rect();
        int M = ul.M(80.0f);
        this.W0 = M;
        this.X0 = M;
        byte b2 = 3;
        this.Y0 = (byte) 3;
        this.k1 = new k62(this, (byte) 4);
        j72 j72Var = new j72(this);
        this.l1 = j72Var;
        final byte b3 = 1;
        this.m1 = true;
        this.u1 = new io((int[]) null);
        this.w1 = new a72(this);
        this.z1 = new k62(this, b);
        this.t1 = z;
        this.J = z2;
        ArrayList arrayList = xx4.a().c;
        if (!arrayList.contains(j72Var)) {
            arrayList.add(j72Var);
        }
        yt7.e().b(this, yt7.q4);
        zy zyVar = b32Var.b;
        b32 b32Var2 = this.d;
        byte b4 = 0;
        this.v1 = b32Var2.Z1 != 0;
        c72 c72Var = new c72(this, context, b32Var2.g2.x(), nvbVar, (byte) 0);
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
        int i = svb.j5;
        qwb.X(textView, i, nvbVar);
        textView.setText(fg6.M0(2131752196, null));
        textView.setTypeface(ul.o());
        Drawable e = f10.e(context, R.drawable.ic_arrow_drop_down);
        this.P = e;
        qwb.x(this, e, i, nvbVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, ul.M(10.0f), 0);
        c72Var.addView(textView, n0f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.E(true);
        j0(false);
        la7 la7Var = new la7(context, R.raw.position_below, fg6.M0(2131752534, null), R.raw.position_above, fg6.M0(2131752533, null), nvbVar);
        this.s1 = la7Var;
        la7Var.a(!this.d.h1, false);
        this.r1 = this.d.q2.e(7, R.drawable.msg_view_file, fg6.M0(2131753942, null));
        this.d.q2.a(5);
        this.d.q2.e(4, R.drawable.msg_openin, fg6.M0(2131747471, null));
        this.o1 = this.d.q2.e(1, R.drawable.msg_filehq, fg6.M0(2131745258, null));
        this.d.q2.e(0, R.drawable.msg_ungroup, fg6.M0(2131745257, null));
        this.d.q2.a(6);
        this.n1 = this.d.q2.e(3, R.drawable.msg_spoiler, fg6.M0(2131751112, null));
        this.p1 = this.d.q2.e(2, R.drawable.menu_quality_hd, fg6.M0(2131745294, null));
        t7 t7Var = this.d.q2;
        t7Var.q();
        la7Var.setMinimumWidth(ul.M(196.0f));
        la7Var.setTag(8);
        t7Var.b.addView(la7Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) la7Var.getLayoutParams();
        if (fg6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = ul.M(48.0f);
        la7Var.setLayoutParams(layoutParams);
        la7Var.setOnClickListener(new u6(t7Var, b2));
        this.q1 = this.d.q2.e(9, R.drawable.menu_feature_paid, fg6.M0(2131747405, null));
        this.d.q2.setFitSubItems(true);
        x62 x62Var = new x62(this, context, nvbVar, b3);
        this.Q = x62Var;
        x62Var.setFastScrollEnabled(1);
        x62Var.setFastScrollVisible(true);
        x62Var.getFastScroll().setAlpha(0.0f);
        x62Var.getFastScroll().a = false;
        x62Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        x62Var.getFastScroll().setClipToOutline(true);
        x62Var.getFastScroll().i0 = this.d.N0();
        m72 m72Var = new m72(this, context, z2);
        this.S = m72Var;
        x62Var.setAdapter(m72Var);
        ve9 b5 = x62Var.getRecycledViewPool().b(0);
        b5.b = (byte) 64;
        ArrayList arrayList2 = b5.a;
        while (arrayList2.size() > 64) {
            xg4.v(1, arrayList2);
        }
        this.Q.i(new k72(this));
        x62 x62Var2 = this.Q;
        i72 i72Var = new i72(this, x62Var2);
        this.f0 = i72Var;
        x62Var2.i(i72Var);
        m72 m72Var2 = this.S;
        for (int i2 = 0; i2 < 8; i2++) {
            m72Var2.h.add(m72Var2.L());
        }
        m72Var2.getClass();
        this.Q.setClipToPadding(false);
        this.Q.setItemAnimator(null);
        this.Q.setLayoutAnimation(null);
        this.Q.setVerticalScrollBarEnabled(false);
        qwb.H(this.Q, svb.A5, nvbVar);
        addView(this.Q, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 0.0f, 0.0f, -48.0f));
        this.Q.setOnScrollListener(new d72(this, b4));
        byte b6 = 2;
        ds0 ds0Var = new ds0(this, this.W0, b6);
        this.R = ds0Var;
        ds0Var.O = new gs1(this, b6);
        this.Q.setLayoutManager(ds0Var);
        x62 x62Var3 = this.Q;
        ph phVar = new ph(this, z2, nvbVar, b);
        this.x1 = phVar;
        x62Var3.setOnItemClickListener(phVar);
        this.Q.setOnItemLongClickListener(new l62(this, b6));
        if9 if9Var = new if9(new v35(this, (byte) 16));
        this.U = if9Var;
        this.Q.F.add(if9Var);
        setBlur3Capture(this.Q);
        this.n = true;
        j54 j54Var = new j54(context, nvbVar);
        this.T = j54Var;
        j54Var.setText(fg6.M0(2131747859, null));
        j54Var.setOnTouchListener(null);
        j54Var.setTextSize(16);
        addView(j54Var, n0f.c(-2.0f, -1));
        if (this.m1) {
            j54Var.b();
        } else {
            j54Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        f72 f72Var = new f72(context, paint);
        this.g0 = f72Var;
        ul.V3(f72Var, false, 1.0f, true, false);
        f72Var.setBackgroundResource(R.drawable.system);
        f72Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        f72Var.setTextSize(1, 15.0f);
        f72Var.setTypeface(ul.o());
        f72Var.setAlpha(0.0f);
        f72Var.setTextColor(-1);
        f72Var.setPadding(ul.M(24.0f), ul.M(5.0f), ul.M(10.0f), ul.M(5.0f));
        zyVar.addView(f72Var, n0f.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        ld ldVar = new ld((byte) 11, context, (Object) this);
        this.v0 = ldVar;
        ldVar.setVisibility(8);
        ldVar.setAlpha(0.0f);
        zyVar.addView(ldVar, n0f.e(-1, yt7.J1, 83));
        TextView textView2 = new TextView(context);
        this.B0 = textView2;
        textView2.setBackgroundResource(R.drawable.photos_rounded);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(ul.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.photos_arrow, 0);
        textView2.setCompoundDrawablePadding(ul.M(4.0f));
        textView2.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        zyVar.addView(textView2, n0f.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: j62
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h72 h72Var;
                h72 h72Var2;
                byte b7 = b3;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b7) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (h72Var = chatAttachAlertPhotoLayout.e0) != null && h72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, ul.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, -ul.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(n63.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView));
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
                        if (!chatAttachAlertPhotoLayout.E0 && (h72Var2 = chatAttachAlertPhotoLayout.e0) != null && h72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new w62(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        dcd dcdVar = new dcd(context);
        this.x0 = dcdVar;
        dcdVar.setVisibility(8);
        dcdVar.setAlpha(0.0f);
        zyVar.addView(dcdVar, n0f.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        dcdVar.setDelegate(new l62(this, (byte) 3));
        ShutterButton shutterButton = new ShutterButton(context);
        shutterButton.b = new DecelerateInterpolator();
        shutterButton.x = new jra(shutterButton, b3);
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
        shutterButton.f = bsa.a;
        this.w0 = shutterButton;
        ldVar.addView(shutterButton, n0f.e(84, 84, 17));
        shutterButton.setDelegate(new v62(this, nvbVar, zyVar));
        shutterButton.setFocusable(true);
        shutterButton.setContentDescription(fg6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ldVar.addView(imageView, n0f.e(48, 48, 21));
        final byte b7 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: j62
            public final /* synthetic */ ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h72 h72Var;
                h72 h72Var2;
                byte b72 = b7;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                byte b8 = 0;
                switch (b72) {
                    case 0:
                        boolean z3 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (h72Var = chatAttachAlertPhotoLayout.e0) != null && h72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, ul.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, -ul.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(n63.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView2));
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
                        if (!chatAttachAlertPhotoLayout.E0 && (h72Var2 = chatAttachAlertPhotoLayout.e0) != null && h72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new w62(chatAttachAlertPhotoLayout, b8));
                            duration.start();
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setContentDescription(fg6.M0(2131754747, null));
        int i3 = 0;
        while (i3 < b7) {
            this.h0[i3] = new ImageView(context);
            this.h0[i3].setScaleType(ImageView.ScaleType.CENTER);
            this.h0[i3].setVisibility(4);
            this.v0.addView(this.h0[i3], n0f.e(48, 48, 51));
            ImageView imageView2 = this.h0[i3];
            final Object[] objArr = null == true ? 1 : 0;
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: j62
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    h72 h72Var;
                    h72 h72Var2;
                    byte b72 = objArr;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    byte b8 = 0;
                    switch (b72) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.J1;
                            if (!chatAttachAlertPhotoLayout.i0 && (h72Var = chatAttachAlertPhotoLayout.e0) != null && h72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, ul.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property, -ul.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView22, (Property<ImageView, Float>) property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(n63.f);
                                    animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView22));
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
                            if (!chatAttachAlertPhotoLayout.E0 && (h72Var2 = chatAttachAlertPhotoLayout.e0) != null && h72Var2.isInited()) {
                                chatAttachAlertPhotoLayout.o0 = false;
                                chatAttachAlertPhotoLayout.e0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, (Property<ImageView, Float>) View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new w62(chatAttachAlertPhotoLayout, b8));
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
        textView3.setText(fg6.M0(2131743865, null));
        textView3.setShadowLayer(ul.M(3.33333f), 0.0f, ul.M(0.666f), 1275068416);
        textView3.setPadding(ul.M(6.0f), 0, ul.M(6.0f), 0);
        this.v0.addView(textView3, n0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        x62 x62Var4 = new x62(this, context, nvbVar, null == true ? 1 : 0);
        this.K = x62Var4;
        x62Var4.setVerticalScrollBarEnabled(true);
        m72 m72Var3 = new m72(this, context, false);
        this.M = m72Var3;
        x62Var4.setAdapter(m72Var3);
        for (int i4 = 0; i4 < 8; i4++) {
            m72Var3.h.add(m72Var3.L());
        }
        x62Var4.setClipToPadding(false);
        x62Var4.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        x62Var4.setItemAnimator(null);
        x62Var4.setLayoutAnimation(null);
        x62Var4.setOverScrollMode(2);
        x62Var4.setVisibility(4);
        x62Var4.setAlpha(0.0f);
        zyVar.addView(x62Var4, n0f.c(80.0f, -1));
        rs rsVar = new rs((byte) 3, null == true ? 1 : 0, null == true ? 1 : 0);
        this.L = rsVar;
        x62Var4.setLayoutManager(rsVar);
        x62Var4.setOnItemClickListener(new m5((byte) 2));
    }

    public static void H0(ImageView imageView, String str) {
        str.getClass();
        switch (str) {
            case "on":
                imageView.setImageResource(R.drawable.flash_on);
                imageView.setContentDescription(fg6.M0(2131754909, null));
                break;
            case "off":
                imageView.setImageResource(R.drawable.flash_off);
                imageView.setContentDescription(fg6.M0(2131754910, null));
                break;
            case "auto":
                imageView.setImageResource(R.drawable.flash_auto);
                imageView.setContentDescription(fg6.M0(2131754911, null));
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
            if (entry.getValue() instanceof ct6) {
                ct6 ct6Var = (ct6) entry.getValue();
                if (ct6Var.d() && ct6Var.i()) {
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
            if (!TextUtils.isEmpty(obj instanceof ct6 ? ((ct6) obj).a : obj instanceof gt6 ? ((gt6) obj).I : null)) {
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
            if ((entry.getValue() instanceof ct6) && ((ct6) entry.getValue()).d()) {
                return true;
            }
        }
        return false;
    }

    public static void x0() {
        if (xx4.a().d == null) {
            MediaController.R();
        }
    }

    public final void A0(boolean z) {
        h72 h72Var;
        h72 h72Var2 = this.e0;
        if (h72Var2 == null || this.d0 != null) {
            return;
        }
        b32 b32Var = this.d;
        if (b32Var.N) {
            return;
        }
        h72Var2.initTexture();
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
        x62 x62Var = this.K;
        if (isEmpty) {
            textView2.setVisibility(4);
            x62Var.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            x62Var.setVisibility(0);
        }
        if (b32Var.j0().w && isFocusable()) {
            b32Var.j0().l();
        }
        dcd dcdVar = this.x0;
        dcdVar.setVisibility(0);
        dcdVar.setAlpha(0.0f);
        ld ldVar = this.v0;
        ldVar.setVisibility(0);
        ldVar.setTag(null);
        int[] iArr = this.r0;
        iArr[0] = 0;
        int i2 = this.W0;
        iArr[1] = i2;
        int M = ul.M(2.0f) + (i2 << 1);
        byte b = 2;
        iArr[2] = M;
        this.C1 = 0.0f;
        this.B1 = true;
        h72 h72Var3 = this.e0;
        if (h72Var3 != null) {
            h72Var3.setFpsLimit(-1);
        }
        b32Var.j(this);
        ul.k3(b32Var, false);
        setAlertKeepScreenOn(true);
        x62 x62Var2 = this.Q;
        ImageView[] imageViewArr = this.h0;
        if (z) {
            setCameraOpenProgress(0.0f);
            this.p0 = true;
            if (x62Var2 != null) {
                x62Var2.invalidate();
            }
            this.u1.d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(ldVar, (Property<ld, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(x62Var, (Property<x62, Float>) property, 1.0f));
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
            animatorSet.setInterpolator(n63.f);
            animatorSet.addListener(new w62(this, b));
            animatorSet.start();
        } else {
            setCameraOpenProgress(1.0f);
            ldVar.setAlpha(1.0f);
            textView2.setAlpha(1.0f);
            x62Var.setAlpha(1.0f);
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
            b32Var.d3.e0();
            h72 h72Var4 = this.e0;
            if (h72Var4 != null) {
                h72Var4.setSystemUiVisibility(1028);
            }
        }
        this.n0 = true;
        i72 i72Var = this.f0;
        if (i72Var != null) {
            i72Var.e = -1;
        }
        h72 h72Var5 = this.e0;
        if (h72Var5 != null) {
            h72Var5.setImportantForAccessibility(2);
        }
        x62Var2.setImportantForAccessibility(4);
        x62Var2.invalidate();
        if (wc6.e(360928) || (h72Var = this.e0) == null || !h72Var.isInited()) {
            return;
        }
        this.e0.showTexture(true, z);
    }

    @Override // p22
    public final void B() {
        h72 h72Var = this.e0;
        if (h72Var != null) {
            h72Var.setVisibility(8);
        }
        for (Map.Entry entry : L1.entrySet()) {
            if (entry.getValue() instanceof ct6) {
                ((ct6) entry.getValue()).getClass();
            }
        }
        this.S.f();
    }

    public final void B0() {
        if (fma.u0) {
            A0(true);
            return;
        }
        b32 b32Var = this.d;
        v22 v22Var = b32Var.d3;
        if (v22Var != null) {
            v22Var.C0(0, false, true, 0, 0, 0L, b32Var.w0(), false, 0L);
        }
    }

    @Override // p22
    public final void C() {
        this.c0 = true;
        byte b = 0;
        boolean z = ((this.d.I1 instanceof u72) || this.n0) ? false : true;
        if (!z) {
            x62 x62Var = this.Q;
            int childCount = x62Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                if (x62Var.getChildAt(i) instanceof me8) {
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
        ViewPropertyAnimator withEndAction = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(n63.j).withEndAction(new k62(this, b));
        this.H1 = withEndAction;
        withEndAction.start();
        if (!z) {
            D0();
            return;
        }
        h72 h72Var = this.e0;
        v0(true);
        if (h72Var != null) {
            h72Var.setVisibility(4);
        }
    }

    public final void C0(ct6 ct6Var, boolean z, boolean z2) {
        int i;
        gw1 gw1Var;
        gw1 gw1Var2;
        int i2;
        List<Object> list;
        ArrayList arrayList = K1;
        b32 b32Var = this.d;
        if (ct6Var != null) {
            int i3 = ct6Var.C;
            arrayList.add(ct6Var);
            L1.put(Integer.valueOf(i3), ct6Var);
            M1.add(Integer.valueOf(i3));
            b32Var.m1(0);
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
                arrayList2.add(ct6Var);
                i2 = 0;
                list = arrayList2;
            } else {
                List<Object> allPhotosArray = getAllPhotosArray();
                i2 = arrayList.size() - 1;
                list = allPhotosArray;
            }
            List<Object> list2 = list;
            gs5 gs5Var = b32Var.R0;
            if (gs5Var != null && ct6Var != null) {
                gs5Var.e = ct6Var.b;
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
    public final void D(float f) {
        h72 h72Var = this.e0;
        if (h72Var != null) {
            h72Var.setAlpha(f);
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

    public final void D0() {
        try {
            if (this.e0 != null) {
                CameraController.getInstance().stopPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void E0() {
        if (this.d.W0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.h0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(n63.f).start();
        }
        ViewPropertyAnimator duration = this.D0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        n63 n63Var = n63.f;
        duration.setInterpolator(n63Var).start();
        this.C0.animate().alpha(1.0f).setDuration(150L).setInterpolator(n63Var).start();
        ul.T3(this.g0, false);
        ul.r(this.t0);
        this.t0 = null;
        ul.M3(ul.X(getContext()));
    }

    public final void F0() {
        try {
            j0(false);
            if (this.e0 != null) {
                CameraController.getInstance().startPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            if4.g(e, true);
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

    @Override // p22
    public final void H(boolean z) {
        k0();
        h72 h72Var = this.e0;
        if (h72Var != null) {
            h72Var.invalidateOutline();
            this.e0.invalidate();
        }
    }

    @Override // p22
    public final void I(int i) {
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
            this.s1.a(!b32Var.h1, true);
            ata ataVar = b32Var.h2;
            if (ataVar != null) {
                ataVar.w(true);
            }
            t7 t7Var = b32Var.q2;
            if (t7Var != null) {
                t7Var.p();
                return;
            }
            return;
        }
        if ((i == 0 || i == 1) && b32Var.W2 > 0 && M1.size() > 1 && (h0 = b32Var.h0()) != null && !se2.N(h0) && h0.slowmode_enabled) {
            xj.L(getContext(), fg6.M0(2131744983, null), fg6.M0(2131744975, null), null, null, this.c).o();
            return;
        }
        nvb nvbVar = this.c;
        HashMap hashMap = L1;
        final byte b = 0;
        if (i == 0) {
            k97 k97Var = b32Var.L2;
            org.telegram.ui.ActionBar.e eVar = b32Var.k1;
            if (k97Var == null && (eVar instanceof gw1) && ((gw1) eVar).W7()) {
                xj.I(getContext(), ((gw1) eVar).a(), new l62(this, b), nvbVar);
                return;
            } else {
                xj.X(b32Var.N2, b32Var.k0(), b32Var.f0() + hashMap.size(), new mkc(this) { // from class: m62
                    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                    {
                        this.b = this;
                    }

                    @Override // mkc
                    public final void a(Object obj) {
                        byte b2 = b;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                        Long l = (Long) obj;
                        switch (b2) {
                            case 0:
                                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                                b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                                b32Var2.C();
                                b32Var2.d3.C0(7, false, true, 0, 0, 0L, b32Var2.w0(), false, l.longValue());
                                break;
                            default:
                                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                                b32 b32Var3 = chatAttachAlertPhotoLayout.d;
                                b32Var3.C();
                                b32Var3.d3.C0(4, true, true, 0, 0, 0L, b32Var3.w0(), false, l.longValue());
                                break;
                        }
                    }
                });
                return;
            }
        }
        if (i == 1) {
            k97 k97Var2 = b32Var.L2;
            org.telegram.ui.ActionBar.e eVar2 = b32Var.k1;
            if (k97Var2 == null && (eVar2 instanceof gw1) && ((gw1) eVar2).W7()) {
                xj.I(getContext(), ((gw1) eVar2).a(), new l62(this, c4 == true ? 1 : 0), nvbVar);
                return;
            }
            int i2 = b32Var.N2;
            long k0 = b32Var.k0();
            int f0 = b32Var.f0() + hashMap.size();
            final char c5 = c3 == true ? 1 : 0;
            xj.X(i2, k0, f0, new mkc(this) { // from class: m62
                public final /* synthetic */ ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override // mkc
                public final void a(Object obj) {
                    byte b2 = c5;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    Long l = (Long) obj;
                    switch (b2) {
                        case 0:
                            boolean z3 = ChatAttachAlertPhotoLayout.J1;
                            b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                            b32Var2.C();
                            b32Var2.d3.C0(7, false, true, 0, 0, 0L, b32Var2.w0(), false, l.longValue());
                            break;
                        default:
                            boolean z4 = ChatAttachAlertPhotoLayout.J1;
                            b32 b32Var3 = chatAttachAlertPhotoLayout.d;
                            b32Var3.C();
                            b32Var3.d3.C0(4, true, true, 0, 0, 0L, b32Var3.w0(), false, l.longValue());
                            break;
                    }
                }
            });
            return;
        }
        m72 m72Var = this.S;
        x62 x62Var = this.Q;
        if (i == 3) {
            u72 u72Var = b32Var.w1;
            if (u72Var != null) {
                u72Var.g0();
            }
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((ct6) ((Map.Entry) it.next()).getValue()).M) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            final boolean z3 = !z2;
            ul.f3(new Runnable(this) { // from class: n62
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
                            b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.n1;
                            c8Var.setText(fg6.M0(z4 ? 2131751388 : 2131751112, null));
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
                            boolean z6 = ChatAttachAlertPhotoLayout.J1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.p1;
                            c8Var2.setText(fg6.M0(z4 ? 2131745293 : 2131745294, null));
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
                if (entry.getValue() instanceof ct6) {
                    ct6 ct6Var = (ct6) entry.getValue();
                    ct6Var.M = z3;
                    ct6Var.R = false;
                    arrayList.add(Integer.valueOf(ct6Var.C));
                }
            }
            x62Var.N(new o62(b, arrayList, z3));
            if (b32Var.H1 != this) {
                m72Var.f();
            }
            u72 u72Var2 = b32Var.w1;
            if (u72Var2 != null) {
                u72Var2.M.invalidate();
                return;
            }
            return;
        }
        if (i == 2) {
            u72 u72Var3 = b32Var.w1;
            if (u72Var3 != null) {
                u72Var3.g0();
            }
            Iterator it2 = hashMap.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((ct6) ((Map.Entry) it2.next()).getValue()).c()) {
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
            ul.f3(new Runnable(this) { // from class: n62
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
                            b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                            c8 c8Var = chatAttachAlertPhotoLayout.n1;
                            c8Var.setText(fg6.M0(z42 ? 2131751388 : 2131751112, null));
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
                            boolean z6 = ChatAttachAlertPhotoLayout.J1;
                            c8 c8Var2 = chatAttachAlertPhotoLayout.p1;
                            c8Var2.setText(fg6.M0(z42 ? 2131745293 : 2131745294, null));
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
                if (entry2.getValue() instanceof ct6) {
                    ct6 ct6Var2 = (ct6) entry2.getValue();
                    ct6Var2.z = Boolean.valueOf(z4);
                    ct6Var2.R = false;
                    arrayList2.add(Integer.valueOf(ct6Var2.C));
                }
            }
            x62Var.N(new o62(c == true ? 1 : 0, arrayList2, z4));
            if (b32Var.H1 != this) {
                m72Var.f();
            }
            u72 u72Var4 = b32Var.w1;
            if (u72Var4 != null) {
                u72Var4.M.invalidate();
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
                c7b.k1(getContext(), getStarsPrice(), true, new c(this, (byte) 28), this.c);
                return;
            }
            if (i >= 10) {
                pw4 pw4Var = (pw4) this.h1.get(i - 10);
                this.f1 = pw4Var;
                pw4 pw4Var2 = this.g1;
                TextView textView = this.O;
                if (pw4Var == pw4Var2) {
                    textView.setText(fg6.M0(2131752196, null));
                } else {
                    textView.setText(pw4Var.c);
                }
                b32Var.E(true);
                m72Var.f();
                this.M.f();
                this.R.g1(0, -(x62Var.getPaddingTop() - getTopScrollOffset()));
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
                byte b2 = b32Var.Z1;
                org.telegram.ui.ActionBar.e eVar3 = b32Var.k1;
                if (b2 != 0) {
                    eVar3.startActivityForResult(createChooser, 14);
                } else {
                    eVar3.startActivityForResult(createChooser, 1);
                }
            } else {
                Intent intent3 = new Intent("android.intent.action.PICK");
                intent3.setType("image/*");
                byte b3 = b32Var.Z1;
                org.telegram.ui.ActionBar.e eVar4 = b32Var.k1;
                if (b3 != 0) {
                    eVar4.startActivityForResult(intent3, 14);
                } else {
                    eVar4.startActivityForResult(intent3, 1);
                }
            }
            b32Var.W(true);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void I0(int i, final boolean z) {
        PhotoViewer r0 = PhotoViewer.r0();
        if (i == -1) {
            i = r0.O4;
        }
        AbstractList abstractList = r0.g7;
        if (abstractList == null || abstractList.isEmpty() || i >= abstractList.size() || !(abstractList.get(i) instanceof ct6) || !((ct6) abstractList.get(i)).M) {
            return;
        }
        final ct6 ct6Var = (ct6) abstractList.get(i);
        this.Q.N(new pv2() { // from class: r62
            @Override // pv2
            public final void accept(Object obj) {
                View view = (View) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof se8) {
                    se8 se8Var = (se8) view;
                    if (se8Var.getPhotoEntry() == ct6Var) {
                        se8Var.d(z, Float.valueOf(250.0f));
                        se8Var.g(ChatAttachAlertPhotoLayout.this.getStarsPrice(), ChatAttachAlertPhotoLayout.L1.size() > 1);
                    }
                }
            }
        });
    }

    public final boolean J0() {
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
    public final void K() {
        b32 b32Var = this.d;
        j0(b32Var != null && (b32Var.k1 instanceof gw1));
    }

    public final void K0(tc0 tc0Var, TLRPC.VideoSize videoSize, long j) {
        b32 b32Var = this.d;
        rc0 rc0Var = new rc0(b32Var.V0, b32Var.R0);
        gs5 gs5Var = b32Var.R0;
        rc0Var.R = gs5Var == null || gs5Var.c != 2;
        b32Var.k1.presentFragment(rc0Var);
        if (tc0Var != null) {
            rc0Var.q0(tc0Var);
        }
        if (videoSize != null) {
            rc0Var.r0(videoSize);
        }
        if (j != 0) {
            rc0Var.p0(j);
        }
        rc0Var.J = new l11((Object) this, (Object) rc0Var, (byte) 25);
    }

    @Override // p22
    public final void L() {
        ShutterButton shutterButton = this.w0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.c1;
        h72 h72Var = this.e0;
        bsa bsaVar = bsa.a;
        bsa bsaVar2 = bsa.b;
        if (z) {
            if (h72Var != null && shutterButton.getState() == bsaVar2) {
                shutterButton.a(bsaVar);
            }
            this.c1 = false;
            return;
        }
        if (h72Var != null && shutterButton.getState() == bsaVar2) {
            E0();
            CameraController.getInstance().stopVideoRecording(this.e0.getCameraSession(), false);
            shutterButton.a(bsaVar);
        }
        if (this.n0) {
            p0(false);
        }
        v0(true);
    }

    public final void L0() {
        b32 b32Var = this.d;
        if (!b32Var.g3 && this.H0 && CameraView.isCameraAllowed()) {
            if (this.e0 == null) {
                boolean z = !wc6.e(360928);
                Context context = getContext();
                Boolean bool = this.A0;
                h72 h72Var = new h72(this, context, bool != null ? bool.booleanValue() : b32Var.Y2, z);
                this.e0 = h72Var;
                org.telegram.ui.ActionBar.e eVar = b32Var.k1;
                h72Var.setRecordFile(ul.t0((eVar instanceof gw1) && ((gw1) eVar).z()));
                this.e0.setFocusable(true);
                this.e0.setFpsLimit(30);
                this.e0.setOutlineProvider(new fm0(this, (byte) 4));
                this.e0.setClipToOutline(true);
                this.e0.setContentDescription(fg6.M0(2131754847, null));
                zy zyVar = b32Var.b;
                h72 h72Var2 = this.e0;
                int indexOfChild = zyVar.indexOfChild(b32Var.d) + 1;
                int i = this.W0;
                zyVar.addView(h72Var2, indexOfChild, new FrameLayout.LayoutParams(i, i));
                this.e0.setDelegate(new b72(this));
                this.e0.setAlpha(this.H0 ? 1.0f : 0.2f);
                this.e0.setEnabled(this.H0);
                if (this.c0) {
                    this.e0.setVisibility(8);
                }
                if (!this.n0) {
                    k0();
                }
                x62 x62Var = this.Q;
                if (x62Var != null) {
                    x62Var.invalidate();
                }
                invalidate();
            }
            dcd dcdVar = this.x0;
            if (dcdVar != null) {
                dcdVar.b(false, 0.0f);
                this.N0 = 0.0f;
            }
            if (this.n0) {
                return;
            }
            this.e0.setTranslationX(this.j0[0]);
        }
    }

    public final void M0(boolean z) {
        dcd dcdVar = this.x0;
        byte b = 1;
        if (dcdVar.getTag() != null && z) {
            Runnable runnable = this.z0;
            if (runnable != null) {
                ul.r(runnable);
            }
            k62 k62Var = new k62(this, b);
            this.z0 = k62Var;
            ul.f3(k62Var, 2000L);
            return;
        }
        if (dcdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.y0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            dcdVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.y0 = animatorSet2;
            animatorSet2.setDuration(180L);
            this.y0.playTogether(ObjectAnimator.ofFloat(dcdVar, (Property<dcd, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.y0.addListener(new w62(this, b));
            this.y0.start();
            if (z) {
                k62 k62Var2 = new k62(this, (byte) 2);
                this.z0 = k62Var2;
                ul.f3(k62Var2, 2000L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00e8, code lost:
    
        if (r3.getPaddingBottom() != (ul.M(48.0f) + r9.f)) goto L31;
     */
    @Override // p22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(int i, int i2) {
        this.d1 = true;
        byte b = this.Y0;
        b32 b32Var = this.d;
        byte b2 = 3;
        if (b32Var.m()) {
            this.Y0 = (byte) 4;
        } else if (b32Var.o()) {
            this.Y0 = (byte) 4;
        } else {
            this.Y0 = (byte) 3;
        }
        this.I1 = ul.M(48.0f) + b32Var.T.e;
        x62 x62Var = this.Q;
        ((FrameLayout.LayoutParams) x62Var.getLayoutParams()).topMargin = -this.I1;
        int M = (i - ul.M(4.0f)) - ul.M(4.0f);
        byte b3 = this.Y0;
        int i3 = M / b3;
        this.W0 = i3;
        if (this.X0 != i3 || b != b3) {
            this.X0 = i3;
            ul.e3(new k62(this, b2));
        }
        this.R.x1(Math.max(1, ((this.Y0 - 1) * ul.M(2.0f)) + (this.W0 * this.Y0)));
        m72 m72Var = this.S;
        int ceil = (int) Math.ceil((m72Var.b() - 1) / this.Y0);
        int M2 = this.b1 ? ul.M(400.0f) : to9.y(2.0f, ceil - 1, this.W0 * ceil);
        int N0 = b32Var.N0();
        int e = ez6.e(6.0f, xg4.f(i2, M2, N0, b32Var.T.e) - ul.M(12.0f), 0);
        if (this.V != e) {
            this.V = e;
            m72Var.f();
        }
        int M3 = (((b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) + N0) - ul.M(52.0f)) + this.I1;
        if (M3 < 0) {
            M3 = 0;
        }
        if (x62Var.getPaddingTop() == M3) {
        }
        x62Var.setPadding(ul.M(2.0f), M3, ul.M(2.0f), ul.M(48.0f) + this.f);
        this.O.setTextSize(17.0f);
        this.d1 = false;
    }

    public final void N0() {
        List list;
        c72 c72Var = this.N;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c72Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.H0) {
            if (this.i1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean J0 = J0();
                tx4 tx4Var = this.i1;
                list = J0 ? tx4Var.h : tx4Var.i;
            }
            ArrayList arrayList = new ArrayList(list);
            this.h1 = arrayList;
            Collections.sort(arrayList, new n01(list, (byte) 2));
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
                pw4 pw4Var = (pw4) this.h1.get(i);
                vc vcVar = new vc(getContext(), O1.a(pw4Var.d), pw4Var.c, pw4Var.e.length, this.c);
                c72Var.getPopupLayout().addView(vcVar);
                vcVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
            }
        }
        this.d.E(true);
    }

    @Override // p22
    public final void O() {
        b32 b32Var = this.d;
        if (!b32Var.isShowing() || b32Var.N || PhotoViewer.r0().V0()) {
            return;
        }
        j0(false);
    }

    public final void O0() {
        x62 x62Var = this.Q;
        if (x62Var != null) {
            for (int i = 0; i < x62Var.getChildCount(); i++) {
                View childAt = x62Var.getChildAt(i);
                if (childAt instanceof se8) {
                    ((se8) childAt).a.invalidate();
                }
            }
        }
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
        b32 b32Var = this.d;
        if (i > 1) {
            k97 k97Var = b32Var.L2;
            t7 t7Var = b32Var.q2;
            if (k97Var == null) {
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
                    c8 c8Var = this.o1;
                    if (i <= 1) {
                        b32Var.q2.S(5);
                        b32Var.q2.S(7);
                        c8Var.setText(fg6.M0(2131745308, null));
                    } else {
                        b32Var.q2.u(5);
                        b32Var.q2.u(7);
                        if (i != 0) {
                            c8Var.setText(fg6.M0(2131745309, null));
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
                                                CharSequence charSequence = ((ct6) selectedPhotos.get(selectedPhotosOrder.get(i6))).a;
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
                                            if ((eVar instanceof gw1) && se2.V(((gw1) eVar).e) && (chatFull = ((gw1) eVar).s8) != null && chatFull.paid_media_allowed) {
                                                z5 = true;
                                                if (z3) {
                                                    String M0 = fg6.M0(2131751112, null);
                                                    c8 c8Var2 = this.n1;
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
                                                        c8 c8Var3 = this.p1;
                                                        if (selectedPhotosHighQualityCount > 0) {
                                                            c8Var3.setText(fg6.M0(2131745293, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_sd);
                                                        } else {
                                                            c8Var3.setText(fg6.M0(2131745294, null));
                                                            c8Var3.setIcon(R.drawable.menu_quality_hd);
                                                        }
                                                        t7Var2.S(2);
                                                    } else {
                                                        t7Var2.u(2);
                                                    }
                                                }
                                                la7 la7Var = this.s1;
                                                if (z4) {
                                                    la7Var.setVisibility(8);
                                                } else {
                                                    la7Var.setVisibility(0);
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
                                                c8 c8Var4 = this.q1;
                                                if (c8Var4 != null) {
                                                    long starsPrice = getStarsPrice();
                                                    if (starsPrice > j) {
                                                        c8Var4.setText(fg6.M0(2131747403, null));
                                                        c8Var4.setSubtext(fg6.G((int) starsPrice, "Stars", new Object[0]));
                                                    } else {
                                                        c8Var4.setText(fg6.M0(2131747405, null));
                                                        c8Var4.setSubtext(null);
                                                    }
                                                }
                                                this.Q.N(new i62(b));
                                                b32Var.q2.S(9);
                                                return;
                                            }
                                        }
                                        z5 = false;
                                        if (z3) {
                                        }
                                        if (b32Var != null) {
                                        }
                                        la7 la7Var2 = this.s1;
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
                                        la7 la7Var22 = this.s1;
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
                                la7 la7Var222 = this.s1;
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
                        la7 la7Var2222 = this.s1;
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
                    la7 la7Var22222 = this.s1;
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
                    c8 c8Var5 = this.o1;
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
                        la7 la7Var222222 = this.s1;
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
                    la7 la7Var2222222 = this.s1;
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
            c8 c8Var52 = this.o1;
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
            la7 la7Var22222222 = this.s1;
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
        c8 c8Var522 = this.o1;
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
        la7 la7Var222222222 = this.s1;
        if (z4) {
        }
        if (z3) {
        }
        b32Var.q2.S(6);
        if (z5) {
        }
    }

    public final void P0() {
        ArrayList arrayList;
        if (this.d.k1 instanceof gw1) {
            x62 x62Var = this.Q;
            int childCount = x62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = M1;
                if (i >= childCount) {
                    break;
                }
                View childAt = x62Var.getChildAt(i);
                if (childAt instanceof se8) {
                    se8 se8Var = (se8) childAt;
                    ct6 t0 = t0(((Integer) se8Var.getTag()).intValue());
                    if (t0 != null) {
                        se8Var.setNum(arrayList.indexOf(Integer.valueOf(t0.C)));
                    }
                }
                i++;
            }
            x62 x62Var2 = this.K;
            int childCount2 = x62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = x62Var2.getChildAt(i2);
                if (childAt2 instanceof se8) {
                    se8 se8Var2 = (se8) childAt2;
                    ct6 t02 = t0(((Integer) se8Var2.getTag()).intValue());
                    if (t02 != null) {
                        se8Var2.setNum(arrayList.indexOf(Integer.valueOf(t02.C)));
                    }
                }
            }
        }
    }

    @Override // p22
    public final boolean Q(int i) {
        if (!this.n0) {
            return false;
        }
        if (i != 24 && i != 25 && i != 79 && i != 85) {
            return false;
        }
        ((v62) this.w0.getDelegate()).a();
        return true;
    }

    public final void Q0() {
        ArrayList arrayList;
        m72 m72Var;
        HashMap hashMap;
        b32 b32Var = this.d;
        org.telegram.ui.ActionBar.e eVar = b32Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = b32Var.k1;
        if (eVar instanceof gw1) {
            x62 x62Var = this.Q;
            int childCount = x62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = M1;
                m72Var = this.S;
                hashMap = L1;
                if (i >= childCount) {
                    break;
                }
                View childAt = x62Var.getChildAt(i);
                if (childAt instanceof se8) {
                    se8 se8Var = (se8) childAt;
                    int S = RecyclerView.S(childAt);
                    if (m72Var.f && S > this.Y0) {
                        S--;
                    }
                    if (m72Var.d && this.f1 == this.g1) {
                        S--;
                    }
                    ct6 t0 = t0(S);
                    se8Var.setHasSpoiler(t0 != null && t0.M);
                    se8Var.setHighQuality(t0 != null && t0.c());
                    if ((eVar2 instanceof gw1) && b32Var.X2) {
                        se8Var.c(t0 != null ? arrayList.indexOf(Integer.valueOf(t0.C)) : -1, t0 != null && hashMap.containsKey(Integer.valueOf(t0.C)), true);
                    } else {
                        se8Var.c(-1, t0 != null && hashMap.containsKey(Integer.valueOf(t0.C)), true);
                    }
                }
                i++;
            }
            x62 x62Var2 = this.K;
            int childCount2 = x62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = x62Var2.getChildAt(i2);
                if (childAt2 instanceof se8) {
                    se8 se8Var2 = (se8) childAt2;
                    int S2 = RecyclerView.S(childAt2);
                    if (m72Var.f && S2 > this.Y0) {
                        S2--;
                    }
                    if (m72Var.d && this.f1 == this.g1) {
                        S2--;
                    }
                    ct6 t02 = t0(S2);
                    se8Var2.setHasSpoiler(t02 != null && t02.M);
                    se8Var2.setHighQuality(t02 != null && t02.c());
                    if ((eVar2 instanceof gw1) && b32Var.X2) {
                        se8Var2.c(t02 != null ? arrayList.indexOf(Integer.valueOf(t02.C)) : -1, t02 != null && hashMap.containsKey(Integer.valueOf(t02.C)), true);
                    } else {
                        se8Var2.c(-1, t02 != null && hashMap.containsKey(Integer.valueOf(t02.C)), true);
                    }
                }
            }
        }
    }

    public final void R0(boolean z) {
        TextView textView = this.B0;
        if (textView != null) {
            b32 b32Var = this.d;
            byte b = b32Var.Z1;
            iy0 iy0Var = b32Var.v2;
            if (b != 0 || b32Var.c2 || b32Var.I0) {
                return;
            }
            HashMap hashMap = L1;
            Iterator it = hashMap.entrySet().iterator();
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                if (((ct6) ((Map.Entry) it.next()).getValue()).b) {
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
                textView.setText(fg6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    iy0Var.setText(fg6.G(max, "PhotosSelected", new Object[0]));
                }
            } else if (z3) {
                textView.setText(fg6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    iy0Var.setText(fg6.G(max, "MediaSelected", new Object[0]));
                }
            } else {
                textView.setText(fg6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                if (max != this.b0 || z) {
                    iy0Var.setText(fg6.G(max, "VideosSelected", new Object[0]));
                }
            }
            b32Var.N0 = max > 1;
            b32Var.E(true);
            this.b0 = max;
        }
    }

    @Override // p22
    public final void T(p22 p22Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.H1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.N.setVisibility(0);
        boolean z = p22Var instanceof u72;
        TextView textView = this.O;
        if (z) {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(n63.j);
            this.H1 = interpolator;
            interpolator.start();
        } else {
            o0();
            textView.setAlpha(1.0f);
        }
        b32 b32Var = this.d;
        b32Var.g2.setTitle("");
        b32Var.E(true);
        if (!z) {
            this.R.g1(0, 0);
        }
        k0();
        F0();
    }

    @Override // p22
    public final void U() {
        this.c0 = false;
        h72 h72Var = this.e0;
        if (h72Var != null) {
            h72Var.setVisibility(0);
        }
        if (this.G0) {
            this.G0 = false;
            j0(true);
        }
    }

    @Override // p22
    public final void V() {
        this.Q.C0(0);
    }

    @Override // p22
    public final void b0(ar arVar) {
        arVar.d(this.p0 || this.n0 || !this.S.e || this.a1 || this.b1);
        h72 h72Var = this.e0;
        arVar.d((h72Var == null || !h72Var.isInited() || this.c0) ? false : true);
        arVar.d(this.e0 != null);
    }

    @Override // p22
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
                if (obj3 instanceof ct6) {
                    ct6 clone = ((ct6) obj3).clone();
                    CharSequence[] charSequenceArr = {editable};
                    clone.n = yw6.d0(uic.t0).Y(charSequenceArr, false, true);
                    clone.a = charSequenceArr[0];
                    obj = clone;
                } else {
                    boolean z = obj3 instanceof gt6;
                    obj = obj3;
                    if (z) {
                        gt6 clone2 = ((gt6) obj3).clone();
                        CharSequence[] charSequenceArr2 = {editable};
                        clone2.n = yw6.d0(uic.t0).Y(charSequenceArr2, false, true);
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
    public final boolean d() {
        return !this.n0;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.q4) {
            j0(false);
        }
    }

    @Override // p22
    public final boolean e() {
        Iterator it = L1.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof ct6) {
                if (((ct6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof gt6) && ((gt6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(ct6 ct6Var, int i) {
        Integer valueOf = Integer.valueOf(ct6Var.C);
        HashMap hashMap = L1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = M1;
        if (containsKey) {
            ct6Var.N = 0L;
            ct6Var.M = false;
            ct6Var.O = null;
            ct6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            R0(false);
            P0();
            if (i >= 0) {
                ct6Var.e();
                this.w1.X(i);
            }
            return indexOf;
        }
        ct6Var.N = getStarsPrice();
        ct6Var.M = getStarsPrice() > 0;
        ct6Var.R = false;
        if (u0()) {
            ct6Var.O = Boolean.valueOf(!h0());
        }
        ct6Var.z = Boolean.valueOf(ct6Var.c());
        boolean l0 = l0(true);
        hashMap.put(valueOf, ct6Var);
        arrayList.add(valueOf);
        if (l0) {
            Q0();
            return -1;
        }
        R0(true);
        return -1;
    }

    @Override // p22
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, rectF, this.Q, true);
        h(canvas, rectF, this.T, false);
    }

    public final void f0() {
        h72 h72Var = this.e0;
        if (h72Var != null) {
            if (!this.n0) {
                h72Var.setTranslationX(this.j0[0]);
            }
            int i = this.W0;
            int M = ul.M(2.0f) + (i << 1);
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
            ul.e3(new kz1(this, layoutParams, (byte) 20));
        }
    }

    /* JADX WARN: Type inference failed for: r2v13, types: [int[], java.io.Serializable] */
    public final void g0() {
        sw4 sw4Var;
        int i;
        int i2;
        pw4 pw4Var;
        pw4 pw4Var2;
        if (this.j1 == null) {
            return;
        }
        if (PhotoViewer.r0().V0() && !MediaController.Z1) {
            ul.f3(this.k1, 500L);
            return;
        }
        tx4 tx4Var = this.j1;
        io ioVar = null;
        this.j1 = null;
        pw4 pw4Var3 = this.f1;
        boolean z = pw4Var3 == this.g1;
        m72 m72Var = this.S;
        Object[] O = m72Var.O();
        ds0 ds0Var = this.R;
        int K0 = ds0Var.K0();
        View m = K0 != -1 ? ds0Var.m(K0) : null;
        x62 x62Var = this.Q;
        if (m != null) {
            i = pe9.y(m) - x62Var.getPaddingTop();
            if (K0 < O.length) {
                Object obj = O[K0];
                if ((obj instanceof sw4) && (pw4Var2 = this.f1) != null) {
                    sw4[] sw4VarArr = pw4Var2.e;
                    if (sw4VarArr.length > 0 && obj != sw4VarArr[0]) {
                        sw4Var = (sw4) obj;
                    }
                }
            }
            sw4Var = null;
        } else {
            sw4Var = null;
            i = 0;
            K0 = -1;
        }
        this.i1 = tx4Var;
        O1.c(tx4Var, new p32((byte) 8));
        pw4 pw4Var4 = tx4Var == null ? null : J0() ? tx4Var.e : tx4Var.f;
        this.g1 = pw4Var4;
        pw4 pw4Var5 = this.f1;
        b32 b32Var = this.d;
        if (pw4Var5 == null || z || (b32Var != null && b32Var.H0)) {
            this.f1 = pw4Var4;
        } else {
            pw4 d = tx4Var.d(pw4Var5);
            this.f1 = d != null ? d : this.g1;
            if (d == null) {
                this.O.setText(fg6.M0(2131752196, null));
            }
        }
        this.m1 = false;
        this.T.c();
        boolean z2 = pw4Var3 != null && (pw4Var = this.f1) != null && pw4Var3.a == pw4Var.a && pw4Var3.b == pw4Var.b;
        boolean z3 = x62Var.H && b32Var.isShowing() && b32Var.H1 == this;
        if (z2 && z3) {
            sw4[] sw4VarArr2 = pw4Var3.e;
            sw4[] sw4VarArr3 = this.f1.e;
            qw4 qw4Var = new qw4();
            qw4Var.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= sw4VarArr2.length && i4 >= sw4VarArr3.length) {
                    break;
                }
                if (i3 < sw4VarArr2.length && i4 < sw4VarArr3.length) {
                    sw4 sw4Var2 = sw4VarArr2[i3];
                    sw4 sw4Var3 = sw4VarArr3[i4];
                    if (sw4Var2 != sw4Var3) {
                        int a = sw4.a(sw4Var2, sw4Var3);
                        if (a == 0) {
                            if (!sw4Var2.c(sw4Var3)) {
                                qw4Var.a(2, i4, 1);
                            }
                        } else if (a < 0) {
                            qw4Var.a(0, i4, 1);
                            i3++;
                        } else {
                            qw4Var.a(1, i4, 1);
                            i4++;
                        }
                    }
                    i3++;
                    i4++;
                } else if (i3 < sw4VarArr2.length) {
                    qw4Var.a(0, i4, sw4VarArr2.length - i3);
                    i3 = sw4VarArr2.length;
                } else {
                    qw4Var.a(1, i4, sw4VarArr3.length - i4);
                    i4 = sw4VarArr3.length;
                }
            }
            ioVar = new io(qw4Var.a, qw4Var.b, qw4Var.c, (int[]) qw4Var.e);
        }
        Object[] O2 = m72Var.O();
        if (ioVar == null || ioVar.d + ioVar.e > 300) {
            i2 = 0;
            m72Var.f();
        } else {
            i2 = 0;
            p48.a(new z62(O, O2), false).c(m72Var);
            m72Var.m(0, m72Var.b());
        }
        if (K0 != -1 && z2 && z3) {
            if (sw4Var != null) {
                while (true) {
                    if (i2 >= O2.length) {
                        break;
                    }
                    Object obj2 = O2[i2];
                    if (obj2 instanceof sw4) {
                        sw4 sw4Var4 = (sw4) obj2;
                        if (sw4Var4.a == sw4Var.a && sw4Var4.c == sw4Var.c) {
                            K0 = i2;
                            break;
                        }
                    }
                    i2++;
                }
            }
            if (K0 < O2.length) {
                ds0Var.g1(K0, i);
            }
        }
        this.M.f();
        N0();
    }

    public List<Object> getAllPhotosArray() {
        pw4 pw4Var = this.f1;
        ArrayList arrayList = K1;
        return pw4Var != null ? new ix4(arrayList, this.f1.e, O1) : !arrayList.isEmpty() ? arrayList : new ArrayList(0);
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
        x62 x62Var = this.Q;
        int childCount = x62Var.getChildCount();
        j54 j54Var = this.T;
        if (childCount <= 0) {
            x62Var.setTopGlowOffset(x62Var.getPaddingTop());
            j54Var.setTranslationY(0.0f);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = x62Var.getChildAt(0);
        md9 md9Var = (md9) x62Var.H(childAt);
        int top = childAt.getTop() - this.I1;
        int M = ul.M(7.0f);
        if (top < ul.M(7.0f) || md9Var == null || md9Var.b() != 0) {
            top = M;
        }
        j54Var.setTranslationY(x62Var.getTranslationY() + ((((getMeasuredHeight() - top) - ul.M(50.0f)) - j54Var.getMeasuredHeight()) / 2.0f) + top);
        x62Var.setTopGlowOffset(top);
        return top;
    }

    @Override // p22
    public int getFirstOffset() {
        return ul.M(56.0f) + getListTopPadding();
    }

    @Override // p22
    public w22 getHeaderSpec() {
        w22 headerSpec = super.getHeaderSpec();
        k62 k62Var = null;
        TextView textView = this.O;
        headerSpec.a = textView != null ? textView.getText() : null;
        ArrayList arrayList = this.h1;
        if (arrayList != null && !arrayList.isEmpty()) {
            k62Var = this.z1;
        }
        headerSpec.b = k62Var;
        this.d.c0(headerSpec, false);
        return headerSpec;
    }

    @Override // p22
    public int getListTopPadding() {
        return this.Q.getPaddingTop();
    }

    @Override // p22
    public int getSelectedItemsCount() {
        return M1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return L1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : L1.values()) {
            if (obj instanceof ct6) {
                ct6 ct6Var = (ct6) obj;
                if (!ct6Var.b && ct6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : L1.values()) {
            if (obj instanceof ct6) {
                ct6 ct6Var = (ct6) obj;
                if (ct6Var.c() && !ct6Var.b && ct6Var.s == null) {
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
            return ((ct6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    @Override // p22
    public final void i() {
        boolean z = this.t1;
        int i = z ? svb.Wg : svb.j5;
        int i2 = svb.c7;
        nvb nvbVar = this.c;
        this.T.setTextColor(svb.w0(i2, nvbVar));
        int i3 = svb.A5;
        x62 x62Var = this.Q;
        qwb.H(x62Var, i3, nvbVar);
        x62Var.L(0);
        qwb.X(this.O, i, nvbVar);
        int w0 = svb.w0(z ? svb.Wg : svb.E8, nvbVar);
        c72 c72Var = this.N;
        c72Var.O(w0, false);
        c72Var.O(svb.w0(z ? svb.Wg : svb.E8, nvbVar), true);
        c72Var.I(svb.w0(z ? svb.Yg : svb.G8, nvbVar));
        svb.C1(svb.w0(i, nvbVar), this.P);
    }

    @Override // p22
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.T);
    }

    public final void j0(boolean z) {
        m72 m72Var;
        b32 b32Var = this.d;
        boolean z2 = b32Var.W0;
        org.telegram.ui.ActionBar.e eVar = b32Var.k1;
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
        if (fma.u0) {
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
                if (z || fma.K0) {
                    CameraController.getInstance().initCamera(null);
                }
                z5 = CameraController.getInstance().isCameraInitied();
                this.Z0 = z5;
            }
        } else {
            this.Z0 = false;
        }
        if ((z3 != z5 || z4 != this.a1) && (m72Var = this.S) != null) {
            m72Var.f();
        }
        if (b32Var.W0 || !b32Var.isShowing() || !this.Z0 || b32Var.f.b == 0 || this.n0) {
            return;
        }
        L0();
    }

    public final void k0() {
        ef9 L;
        float[] fArr;
        if (PhotoViewer.C0() && PhotoViewer.r0().o5 != null && PhotoViewer.r0().o5.W) {
            return;
        }
        h72 h72Var = this.e0;
        if (h72Var != null) {
            h72Var.invalidateOutline();
        }
        int i = this.Y0 - 1;
        x62 x62Var = this.Q;
        ef9 L2 = x62Var.L(i);
        if (L2 != null) {
            L2.a.invalidateOutline();
        }
        if ((!this.S.d || !this.Z0 || this.f1 != this.g1) && (L = x62Var.L(0)) != null) {
            L.a.invalidateOutline();
        }
        h72 h72Var2 = this.e0;
        if (h72Var2 != null) {
            h72Var2.invalidate();
        }
        b32 b32Var = this.d;
        f72 f72Var = this.g0;
        if (f72Var != null) {
            ((ViewGroup.MarginLayoutParams) f72Var.getLayoutParams()).topMargin = ul.M(2.0f) + b32Var.T.c;
        }
        if (this.Z0) {
            int childCount = x62Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.j0;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = x62Var.getChildAt(i2);
                if (!(childAt instanceof me8)) {
                    i2++;
                } else if (childAt.isAttachedToWindow()) {
                    float y = getY() + x62Var.getY() + childAt.getY();
                    float y2 = b32Var.d.getY() + y;
                    float x = (b32Var.d.getX() + (getX() + (x62Var.getX() + childAt.getX()))) - b32Var.T.b;
                    b32Var.T();
                    dz dzVar = b32Var.f3;
                    float f = dzVar.F > 0.0f ? dzVar.E : dzVar.u;
                    rc1 rc1Var = b32Var.G4;
                    if (rc1Var != null && rc1Var.g()) {
                        f = Math.max(f, b32Var.G4.e() + b32Var.G4.getY());
                    }
                    float f2 = y < f ? f - y : 0.0f;
                    if (f2 != this.l0) {
                        this.l0 = f2;
                        h72 h72Var3 = this.e0;
                        if (h72Var3 != null) {
                            h72Var3.invalidateOutline();
                            this.e0.invalidate();
                        }
                    }
                    float f3 = dzVar.H > 0.0f ? dzVar.G : dzVar.e;
                    rc1 rc1Var2 = b32Var.G4;
                    if (rc1Var2 != null) {
                        f3 -= rc1Var2.d() - ul.M(6.0f);
                    }
                    if (childAt.getMeasuredHeight() + y > f3) {
                        this.m0 = Math.min(-ul.M(5.0f), y - f3) + childAt.getMeasuredHeight();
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
                h72 h72Var4 = this.e0;
                if (h72Var4 != null) {
                    h72Var4.invalidateOutline();
                    this.e0.invalidate();
                }
            }
            fArr[0] = ul.M(-400.0f);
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
                if (!(obj instanceof ct6)) {
                    break;
                }
                e0((ct6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean m0(ct6 ct6Var) {
        boolean z = this.I0;
        nvb nvbVar = this.c;
        b32 b32Var = this.d;
        if (z || !ct6Var.b) {
            if (this.J0 || ct6Var.b) {
                return false;
            }
            if (!b32Var.L()) {
                pvb.x(null, 2131749306, new h41(b32Var.y2, nvbVar), null);
                return true;
            }
        } else if (!b32Var.L()) {
            pvb.x(null, 2131749302, new h41(b32Var.y2, nvbVar), null);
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
        String M0 = fg6.M0(2131751112, null);
        c8 c8Var = this.n1;
        c8Var.setText(M0);
        c8Var.setAnimatedIcon(R.raw.photo_spoiler);
        this.d.q2.S(1);
        HashMap hashMap = L1;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((ct6) ((Map.Entry) it.next()).getValue()).e();
            }
            hashMap.clear();
            M1.clear();
        }
        ArrayList arrayList = K1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ct6 ct6Var = (ct6) arrayList.get(i);
                new File(ct6Var.I).delete();
                if (ct6Var.h != null) {
                    new File(ct6Var.h).delete();
                }
                if (ct6Var.c != null) {
                    new File(ct6Var.c).delete();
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
            m72 m72Var = this.S;
            if (m72Var != null) {
                m72Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        k0();
    }

    public final void p0(boolean z) {
        h72 h72Var;
        if (this.E0 || this.e0 == null) {
            return;
        }
        int i = this.W0;
        int[] iArr = this.r0;
        iArr[1] = i;
        iArr[2] = ul.M(2.0f) + (i << 1);
        Runnable runnable = this.z0;
        if (runnable != null) {
            ul.r(runnable);
            this.z0 = null;
        }
        ul.k3(this.d, ((double) ul.B(svb.w0(svb.a7, this.c))) > 0.721d);
        TextView textView = this.B0;
        x62 x62Var = this.K;
        ld ldVar = this.v0;
        x62 x62Var2 = this.Q;
        ImageView[] imageViewArr = this.h0;
        dcd dcdVar = this.x0;
        if (z) {
            this.C1 = this.e0.getTranslationY();
            this.p0 = true;
            if (x62Var2 != null) {
                x62Var2.invalidate();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(ldVar, (Property<ld, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(dcdVar, (Property<dcd, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f));
            arrayList.add(ObjectAnimator.ofFloat(x62Var, (Property<x62, Float>) property, 0.0f));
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
            animatorSet.setInterpolator(n63.f);
            animatorSet.addListener(new w62(this, (byte) 3));
            animatorSet.start();
        } else {
            this.B1 = false;
            setAlertKeepScreenOn(false);
            setCameraOpenProgress(0.0f);
            iArr[0] = 0;
            setCameraOpenProgress(0.0f);
            ldVar.setAlpha(0.0f);
            ldVar.setVisibility(8);
            dcdVar.setAlpha(0.0f);
            dcdVar.setTag(null);
            dcdVar.setVisibility(8);
            x62Var.setAlpha(0.0f);
            textView.setAlpha(0.0f);
            x62Var.setVisibility(8);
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
            h72 h72Var2 = this.e0;
            if (h72Var2 != null) {
                h72Var2.setFpsLimit(30);
                this.e0.setSystemUiVisibility(1024);
            }
            if (x62Var2 != null) {
                x62Var2.invalidate();
            }
        }
        h72 h72Var3 = this.e0;
        if (h72Var3 != null) {
            h72Var3.setImportantForAccessibility(0);
        }
        x62Var2.setImportantForAccessibility(0);
        if (wc6.e(360928) || (h72Var = this.e0) == null) {
            return;
        }
        h72Var.showTexture(false, z);
    }

    public final float q0(View view) {
        b32 b32Var = this.d;
        dz dzVar = b32Var.f3;
        return ul.T1(b32Var.d.getY() + (dzVar.H > 0.0f ? dzVar.G : dzVar.e), b32Var.b.getHeight(), this.q0) - view.getY();
    }

    @Override // p22
    public final int r() {
        return 1;
    }

    public final float r0(View view) {
        b32 b32Var = this.d;
        dz dzVar = b32Var.f3;
        return ul.T1(b32Var.d.getY() + (dzVar.F > 0.0f ? dzVar.E : dzVar.u), 0.0f, this.q0) - view.getY();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.d1) {
            return;
        }
        super.requestLayout();
    }

    public final se8 s0(int i) {
        x62 x62Var = this.Q;
        int childCount = x62Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = x62Var.getChildAt(i2);
            if (childAt.getTop() < x62Var.getMeasuredHeight() - this.d.i0() && (childAt instanceof se8)) {
                se8 se8Var = (se8) childAt;
                if (se8Var.getImageView().getTag() != null && ((Integer) se8Var.getImageView().getTag()).intValue() == i) {
                    return se8Var;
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
        b32 b32Var = this.d;
        b32Var.getClass();
        zy zyVar = b32Var.b;
        float width = zyVar.getWidth();
        float height = zyVar.getHeight();
        float[] fArr = this.j0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.C1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
        float textureHeight = this.e0.getTextureHeight(f2, f3) / this.e0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.B1;
        h72 h72Var = this.e0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            h72Var.getTextureView().setScaleX(f10);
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
            h72Var.getTextureView().setScaleX(1.0f);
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
                ct6 ct6Var = (ct6) ((Map.Entry) it.next()).getValue();
                ct6Var.N = j;
                ct6Var.M = j > 0;
                ct6Var.R = false;
            }
        }
        P(getSelectedItemsCount());
        if (l0(false)) {
            Q0();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        b32 b32Var = this.d;
        if (b32Var.E == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            x62 x62Var = this.Q;
            int childCount = x62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = x62Var.getChildAt(i);
                if (childAt instanceof se8) {
                    se8 se8Var = (se8) childAt;
                    float f3 = 1.0f + f2;
                    se8Var.getCheckBox().setScaleX(f3);
                    se8Var.getCheckBox().setScaleY(f3);
                }
            }
        }
        super.setTranslationY(f);
        b32Var.d.invalidate();
        invalidate();
    }

    @Override // p22
    public final void t() {
        k0();
        invalidate();
    }

    public final ct6 t0(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = K1;
        int size = arrayList.size();
        if (i < size) {
            return (ct6) arrayList.get(i);
        }
        int i2 = i - size;
        pw4 pw4Var = this.f1;
        if (pw4Var == null) {
            return null;
        }
        sw4[] sw4VarArr = pw4Var.e;
        if (i2 < sw4VarArr.length) {
            return O1.a(sw4VarArr[i2]);
        }
        return null;
    }

    @Override // p22
    public final void u() {
        k0();
        h72 h72Var = this.e0;
        if (h72Var != null) {
            h72Var.invalidateOutline();
            this.e0.invalidate();
        }
        invalidate();
    }

    @Override // p22
    public final boolean v(MotionEvent motionEvent) {
        h72 h72Var;
        if (!this.p0) {
            if (this.n0 && motionEvent != null) {
                boolean z = this.S0;
                dcd dcdVar = this.x0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.Q0;
                    dcdVar.getHitRect(rect);
                    if (dcdVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    x62 x62Var = this.K;
                    TextView textView = this.B0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.h0;
                    ld ldVar = this.v0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.O0 && motionEvent.getPointerCount() == 2 && !this.U0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (this.P0) {
                                if (this.e0 != null) {
                                    float M = (hypot - this.M0) / ul.M(100.0f);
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
                                    dcdVar.b(false, f);
                                    this.d.d.invalidate();
                                    this.e0.setZoom(this.N0);
                                    M0(true);
                                    return true;
                                }
                            } else if (Math.abs(hypot - this.M0) >= ul.b1(false, 0.4f)) {
                                this.M0 = hypot;
                                this.P0 = true;
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f3 = y - this.R0;
                            if (this.T0) {
                                if (Math.abs(f3) > ul.b1(false, 0.4f)) {
                                    this.T0 = false;
                                    this.U0 = true;
                                    return true;
                                }
                            } else if (this.U0 && (h72Var = this.e0) != null) {
                                h72Var.setTranslationY(h72Var.getTranslationY() + f3);
                                this.R0 = y;
                                dcdVar.setTag(null);
                                Runnable runnable = this.z0;
                                if (runnable != null) {
                                    ul.r(runnable);
                                    this.z0 = null;
                                }
                                if (ldVar.getTag() == null) {
                                    ldVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(ldVar, (Property<ld, Float>) property, 0.0f), ObjectAnimator.ofFloat(dcdVar, (Property<dcd, Float>) property, 0.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(x62Var, (Property<x62, Float>) property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(n63.f);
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
                            h72 h72Var2 = this.e0;
                            if (h72Var2 != null) {
                                if (Math.abs(h72Var2.getTranslationY()) > this.e0.getMeasuredHeight() / 6.0f) {
                                    p0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.e0, (Property<h72, Float>) View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(ldVar, (Property<ld, Float>) property, 1.0f), ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(x62Var, (Property<x62, Float>) property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.u0);
                                animatorSet2.start();
                                ldVar.setTag(null);
                                return true;
                            }
                        } else {
                            h72 h72Var3 = this.e0;
                            if (h72Var3 != null && !this.P0) {
                                h72Var3.getLocationOnScreen(this.k0);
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
        i72 i72Var = this.f0;
        i72Var.j();
        i72Var.e = -1;
        h72 h72Var = this.e0;
        h72Var.setDelegate(null);
        h72Var.destroy(z, null);
        AnimatorSet animatorSet = this.d0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d0 = null;
        }
        this.e0 = null;
        ul.f3(new kz1(this, h72Var, (byte) 19), 300L);
        this.o0 = false;
    }

    @Override // p22
    public final void w() {
        yt7.e().n(this, yt7.q4);
        xx4.a().c(this.l1);
        ul.r(this.k1);
        this.j1 = null;
    }

    public final boolean w0() {
        Activity X = ul.X(getContext());
        if (X == null) {
            X = this.d.k1.getParentActivity();
        }
        if (X != null) {
            return Build.VERSION.SDK_INT >= 33 ? (X.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && X.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true : X.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
        }
        return true;
    }

    @Override // p22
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

    @Override // p22
    public final void y(int i) {
        v0((i == 0 || i == 2) ? false : true);
    }

    public final int y0() {
        b32 b32Var = this.d;
        org.telegram.ui.ActionBar.e eVar = b32Var.k1;
        return ((eVar instanceof gw1) && ((gw1) eVar).g4 == 5) ? eVar.getMessagesController().n4.s0.f() - ((gw1) b32Var.k1).M6.size() : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:22|(1:24)|(1:29)|(6:31|(5:33|(1:35)|36|(1:38)|(1:40))|98|42|(1:97)|46)(1:99)|(1:96)(1:51)|52|53|54|55|(4:57|58|(2:60|61)|63)|64|65|66|67|68|69) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (iq1.u(r13) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015e, code lost:
    
        if4.g(r0, true);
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
        b32 b32Var = this.d;
        boolean z = b32Var.W0;
        org.telegram.ui.ActionBar.e eVar = b32Var.k1;
        if (z) {
            return;
        }
        J1 = true;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        if (i == 0) {
            PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.c);
            PhotoViewer r0 = PhotoViewer.r0();
            int i4 = b32Var.W2;
            boolean z2 = b32Var.X2;
            r0.h = i4;
            r0.n = z2;
            Pair O0 = ul.O0(str);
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
                    ct6 ct6Var = new ct6(i6, str, ((Integer) O0.first).intValue(), false, i5, i3);
                    ct6Var.m(O0);
                    ct6Var.L = true;
                    C0(ct6Var, false, true);
                    return;
                }
            } catch (Exception unused2) {
                i2 = 0;
            }
            int i52 = i2;
            int i62 = N1;
            N1 = i62 - 1;
            ct6 ct6Var2 = new ct6(i62, str, ((Integer) O0.first).intValue(), false, i52, i3);
            ct6Var2.m(O0);
            ct6Var2.L = true;
            C0(ct6Var2, false, true);
            return;
        }
        if (i == 2) {
            if (j21.a) {
                if4.b("pic path " + str);
            }
            if (intent != null && str != null && iq1.u(str)) {
                intent = null;
            }
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null) {
                    if (j21.a) {
                        if4.b("video record uri " + data.toString());
                    }
                    str2 = ul.T0(data);
                    if (j21.a) {
                        if4.b("resolved path = " + str2);
                    }
                    if (str2 != null) {
                    }
                }
                str2 = str;
                if (!(eVar instanceof gw1) || !((gw1) eVar).z()) {
                    ul.e(str);
                }
                str3 = null;
            } else {
                str2 = null;
                str3 = str;
            }
            String str4 = (str2 == null && str3 != null && iq1.u(str3)) ? str3 : str2;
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
                if4.g(e2, true);
            }
            try {
                mediaMetadataRetriever.setDataSource(str4);
                r13 = mediaMetadataRetriever.extractMetadata(9) != null ? (int) Math.ceil(Long.parseLong(r0) / 1000.0f) : 0L;
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                e = e3;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                if4.g(e, true);
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                Bitmap q = vea.q(1, str4);
                File file = new File(df4.A(4), "-2147483648_" + fma.p() + ".jpg");
                q.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file));
                fma.x();
                int i7 = N1;
                N1 = i7 - 1;
                ct6 ct6Var3 = new ct6(i7, str4, 0, true, q.getWidth(), q.getHeight());
                ct6Var3.E = (int) r13;
                ct6Var3.c = file.getAbsolutePath();
                C0(ct6Var3, false, true);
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
                    if4.g(e4, true);
                    throw th;
                }
            }
            Bitmap q2 = vea.q(1, str4);
            File file2 = new File(df4.A(4), "-2147483648_" + fma.p() + ".jpg");
            q2.compress(Bitmap.CompressFormat.JPEG, 55, new FileOutputStream(file2));
            fma.x();
            int i72 = N1;
            N1 = i72 - 1;
            ct6 ct6Var32 = new ct6(i72, str4, 0, true, q2.getWidth(), q2.getHeight());
            ct6Var32.E = (int) r13;
            ct6Var32.c = file2.getAbsolutePath();
            C0(ct6Var32, false, true);
        }
    }
}
