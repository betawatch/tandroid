// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d0a extends Dialog implements ov7, VoIPService.StateListener {
    public static d0a Q0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final View E;
    public int E0;
    public final cva F;
    public long F0;
    public final LinearLayout G;
    public boolean G0;
    public final cj2 H;
    public boolean H0;
    public final cj2 I;
    public boolean I0;
    public final UndoView J;
    public boolean J0;
    public final lva K;
    public yz9 K0;
    public final t03 L;
    public final kz9 L0;
    public final jva M;
    public final kz9 M0;
    public final c8 N;
    public final kz9 N0;
    public final c8 O;
    public final kz9 O0;
    public final c8 P;
    public final sz9 P0;
    public final c8 Q;
    public vw5 R;
    public boolean S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public final kz9 Z;
    public final LaunchActivity a;
    public boolean a0;
    public final k5 b;
    public float b0;
    public final ze2 c;
    public float c0;
    public TLRPC.Chat d;
    public int d0;
    public final s83 e;
    public int e0;
    public final c0a f;
    public int f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public float i0;
    public float j0;
    public ValueAnimator k0;
    public nza l0;
    public boolean m0;
    public final TextureView n;
    public boolean n0;
    public float o0;
    public ValueAnimator p0;
    public final kz9 q0;
    public final m45 r;
    public Surface r0;
    public final a0a s;
    public boolean s0;
    public float t0;
    public boolean u0;
    public boolean v0;
    public final RadialProgressView w;
    public boolean w0;
    public final TextView x;
    public float x0;
    public final View y;
    public ValueAnimator y0;
    public int z0;

    /* JADX WARN: Multi-variable type inference failed */
    public d0a(LaunchActivity launchActivity, k5 k5Var, ze2 ze2Var, TLRPC.Chat chat) {
        super(launchActivity, R.style.TransparentDialog);
        s83 s83Var = new s83();
        this.e = s83Var;
        m45 m45Var = new m45();
        this.r = m45Var;
        this.L = new t03(this);
        this.R = vw5.e;
        this.Z = new kz9(this, (byte) 6);
        this.h0 = bm.M(5.0f);
        this.n0 = true;
        this.o0 = 1.0f;
        this.q0 = new kz9(this, (byte) 7);
        this.F0 = -1L;
        this.L0 = new kz9(this, (byte) 1);
        this.M0 = new kz9(this, (byte) 2);
        this.N0 = new kz9(this, (byte) 3);
        this.O0 = new kz9(this, (byte) 4);
        this.P0 = new sz9(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = ze2Var;
        this.d = chat;
        ArrayList arrayList = ze2Var.f;
        final byte b = 0;
        if (!arrayList.isEmpty() && ((af2) arrayList.get(0)).c > 0.0f) {
            this.t0 = ((af2) arrayList.get(0)).c;
        }
        c0a c0aVar = new c0a(this, launchActivity);
        this.f = c0aVar;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new tz9(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: lz9
            public final /* synthetic */ d0a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                d0a d0aVar = this.b;
                switch (b2) {
                    case 0:
                        kz9 kz9Var = d0aVar.Z;
                        if (!d0aVar.g()) {
                            if (!d0aVar.T) {
                                d0aVar.m(true, true);
                                break;
                            } else {
                                d0aVar.k(!d0aVar.n0, true);
                                break;
                            }
                        } else if (!d0aVar.a0) {
                            d0aVar.a0 = true;
                            bm.g3(kz9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            d0aVar.a0 = false;
                            bm.r(kz9Var);
                            d0aVar.l(!d0aVar.W, true);
                            break;
                        }
                    case 1:
                        d0aVar.j();
                        d0aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = d0aVar.a;
                        d0aVar.j();
                        if (d0aVar.v0) {
                            if (!d0aVar.g()) {
                                if (!bm.R1()) {
                                    if (d0aVar.S == d0aVar.h()) {
                                        d0aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(d0aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    d0aVar.m(true, true);
                                    break;
                                }
                            } else {
                                d0aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        d0aVar.j();
                        vf5.g1(d0aVar.getContext(), new kz9(d0aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new uz9(this));
        frameLayout.addView(textureView, j3f.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(bm.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, j3f.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(hp2.o(-1, sv7.h3));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, j3f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        c0aVar.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{hp2.o(-16777216, sv7.h3), hp2.o(-16777216, sv7.m1), 0}));
        c0aVar.addView(view);
        View view2 = new View(launchActivity);
        this.E = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{hp2.o(-16777216, sv7.h3), hp2.o(-16777216, sv7.m1), 0}));
        c0aVar.addView(view2);
        cva cvaVar = new cva(launchActivity, s83Var);
        this.F = cvaVar;
        cvaVar.setOccupyStatusBar(false);
        cvaVar.setForceSkipTouches(true);
        cvaVar.setTitleColor(-1);
        cvaVar.setSubtitleColor(hp2.o(-1, sv7.I2));
        cvaVar.c0(-1, false);
        cvaVar.b0(hp2.o(-1, 42), false);
        cvaVar.setBackButtonImage(R.drawable.ic_ab_back);
        j55 j55Var = new j55();
        j55Var.a(-14933463);
        byte b2 = 11;
        j55 j55Var2 = j55Var;
        if (Build.VERSION.SDK_INT >= 31) {
            a0a a0aVar = new a0a(new un9(c0aVar, b2));
            this.s = a0aVar;
            j55Var2 = a0aVar;
        }
        vz9 vz9Var = new vz9(j55Var2, j55Var2, j55Var2);
        m45Var.i(c0aVar);
        vz9Var.j = m45Var;
        vz9Var.k = true;
        es esVar = new es(this, (byte) 6);
        xm0 xm0Var = new xm0(s83Var);
        byte b3 = 12;
        xm0Var.e = new un9(esVar, b3);
        xm0Var.d(0, 0);
        xm0Var.c(0, 0);
        xm0Var.b(0, 0);
        cvaVar.a0 = vz9Var;
        cvaVar.b0 = xm0Var;
        cvaVar.B();
        lva lvaVar = new lva(launchActivity);
        this.K = lvaVar;
        lvaVar.setOnShownChanged(new jn0((byte) 24));
        cvaVar.setMenuOverlayProvider(new gh0(this, (byte) 6));
        iva D = cvaVar.D();
        D.a(1, R.drawable.msg_voice_pip).setContentDescription(ii6.M0(2131754803, null));
        boolean W = bf2.W(chat);
        jva a = D.a(2, R.drawable.ic_ab_other);
        this.M = a;
        a.setContentDescription(ii6.M0(2131754834, null));
        this.N = a.e(9, R.drawable.msg_link, ii6.M0(2131742891, null));
        this.O = a.e(10, R.drawable.msg_edit, ii6.M0(W ? 2131743039 : 2131742938, null));
        this.P = a.e(11, R.drawable.msg_voice_unmuted, ii6.M0(2131742902, null));
        c8 e = a.e(12, R.drawable.msg_cancel, ii6.M0(W ? 2131743035 : 2131742934, null));
        this.Q = e;
        int u0 = eyb.u0(eyb.k7, s83Var);
        e.d(u0, u0);
        cvaVar.setActionBarMenuOnItemClick(new wz9(this));
        c0aVar.addView(cvaVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        es esVar2 = new es(this, (byte) 6);
        xm0 xm0Var2 = new xm0(s83Var);
        xm0Var2.e = new un9(esVar2, b3);
        xm0Var2.d(0, 0);
        xm0Var2.c(0, 0);
        xm0Var2.b(0, 0);
        cj2 cj2Var = new cj2(launchActivity, R.drawable.msg_voiceshare, vz9Var, xm0Var2, ii6.M0(2131742991, null));
        this.H = cj2Var;
        final byte b4 = 1;
        cj2Var.setOnClickListener(new View.OnClickListener(this) { // from class: lz9
            public final /* synthetic */ d0a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                d0a d0aVar = this.b;
                switch (b22) {
                    case 0:
                        kz9 kz9Var = d0aVar.Z;
                        if (!d0aVar.g()) {
                            if (!d0aVar.T) {
                                d0aVar.m(true, true);
                                break;
                            } else {
                                d0aVar.k(!d0aVar.n0, true);
                                break;
                            }
                        } else if (!d0aVar.a0) {
                            d0aVar.a0 = true;
                            bm.g3(kz9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            d0aVar.a0 = false;
                            bm.r(kz9Var);
                            d0aVar.l(!d0aVar.W, true);
                            break;
                        }
                    case 1:
                        d0aVar.j();
                        d0aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = d0aVar.a;
                        d0aVar.j();
                        if (d0aVar.v0) {
                            if (!d0aVar.g()) {
                                if (!bm.R1()) {
                                    if (d0aVar.S == d0aVar.h()) {
                                        d0aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(d0aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    d0aVar.m(true, true);
                                    break;
                                }
                            } else {
                                d0aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        d0aVar.j();
                        vf5.g1(d0aVar.getContext(), new kz9(d0aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        es esVar3 = new es(this, (byte) 6);
        xm0 xm0Var3 = new xm0(s83Var);
        xm0Var3.e = new un9(esVar3, b3);
        xm0Var3.d(0, 0);
        xm0Var3.c(0, 0);
        xm0Var3.b(0, 0);
        cj2 cj2Var2 = new cj2(launchActivity, R.drawable.voice_expand, vz9Var, xm0Var3, ii6.M0(2131742932, null));
        this.I = cj2Var2;
        final byte b5 = 2;
        cj2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: lz9
            public final /* synthetic */ d0a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                d0a d0aVar = this.b;
                switch (b22) {
                    case 0:
                        kz9 kz9Var = d0aVar.Z;
                        if (!d0aVar.g()) {
                            if (!d0aVar.T) {
                                d0aVar.m(true, true);
                                break;
                            } else {
                                d0aVar.k(!d0aVar.n0, true);
                                break;
                            }
                        } else if (!d0aVar.a0) {
                            d0aVar.a0 = true;
                            bm.g3(kz9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            d0aVar.a0 = false;
                            bm.r(kz9Var);
                            d0aVar.l(!d0aVar.W, true);
                            break;
                        }
                    case 1:
                        d0aVar.j();
                        d0aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = d0aVar.a;
                        d0aVar.j();
                        if (d0aVar.v0) {
                            if (!d0aVar.g()) {
                                if (!bm.R1()) {
                                    if (d0aVar.S == d0aVar.h()) {
                                        d0aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(d0aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    d0aVar.m(true, true);
                                    break;
                                }
                            } else {
                                d0aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        d0aVar.j();
                        vf5.g1(d0aVar.getContext(), new kz9(d0aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        nz9 nz9Var = new nz9(hp2.o(hp2.k(eyb.v0(null, eyb.mh, false), -14933463), sv7.U2));
        xm0 xm0Var4 = new xm0(s83Var);
        xm0Var4.e = new un9(nz9Var, b3);
        xm0Var4.d(0, 0);
        xm0Var4.c(0, 0);
        xm0Var4.b(0, 0);
        cj2 cj2Var3 = new cj2(launchActivity, R.drawable.msg_voiceclose, vz9Var, xm0Var4, ii6.M0(2131742918, null));
        final byte b6 = 3;
        cj2Var3.setOnClickListener(new View.OnClickListener(this) { // from class: lz9
            public final /* synthetic */ d0a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                d0a d0aVar = this.b;
                switch (b22) {
                    case 0:
                        kz9 kz9Var = d0aVar.Z;
                        if (!d0aVar.g()) {
                            if (!d0aVar.T) {
                                d0aVar.m(true, true);
                                break;
                            } else {
                                d0aVar.k(!d0aVar.n0, true);
                                break;
                            }
                        } else if (!d0aVar.a0) {
                            d0aVar.a0 = true;
                            bm.g3(kz9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            d0aVar.a0 = false;
                            bm.r(kz9Var);
                            d0aVar.l(!d0aVar.W, true);
                            break;
                        }
                    case 1:
                        d0aVar.j();
                        d0aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = d0aVar.a;
                        d0aVar.j();
                        if (d0aVar.v0) {
                            if (!d0aVar.g()) {
                                if (!bm.R1()) {
                                    if (d0aVar.S == d0aVar.h()) {
                                        d0aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(d0aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    d0aVar.m(true, true);
                                    break;
                                }
                            } else {
                                d0aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        d0aVar.j();
                        vf5.g1(d0aVar.getContext(), new kz9(d0aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        linearLayout.addView(cj2Var, j3f.o(sv7.o1, 92));
        linearLayout.addView(cj2Var2, j3f.o(sv7.o1, 92));
        linearLayout.addView(cj2Var3, j3f.o(sv7.o1, 92));
        c0aVar.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.J = undoView;
        c0aVar.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        c0aVar.addView(lvaVar, new FrameLayout.LayoutParams(-1, -1));
        qz9 qz9Var = new qz9(this);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(c0aVar, qz9Var);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = sharedInstance != null && sharedInstance.getCallState() == 3;
        this.v0 = z;
        this.x0 = z ? 1.0f : 0.0f;
        s();
    }

    public static int b(int i, Bitmap bitmap) {
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = i; i5 < i + 2; i5++) {
            for (int i6 = 0; i6 < 4; i6++) {
                int pixel = bitmap.getPixel(i6, i5);
                i2 += Color.red(pixel);
                i3 += Color.green(pixel);
                i4 += Color.blue(pixel);
            }
        }
        return Color.rgb(i2 / 8, i3 / 8, i4 / 8);
    }

    public static void o(de deVar) {
        deVar.k(eyb.v0(null, eyb.dh, false));
        deVar.show();
        deVar.p(eyb.v0(null, eyb.Wg, false));
    }

    public final void a(float f) {
        this.o0 = f;
        int i = f <= 0.0f ? 4 : 0;
        cva cvaVar = this.F;
        cvaVar.setAlpha(f);
        cvaVar.setVisibility(i);
        LinearLayout linearLayout = this.G;
        linearLayout.setAlpha(f);
        linearLayout.setVisibility(i);
        float f2 = f * this.U;
        View view = this.y;
        view.setAlpha(f2);
        View view2 = this.E;
        view2.setAlpha(f2);
        view.setVisibility(f2 <= 0.0f ? 4 : 0);
        view2.setVisibility(f2 <= 0.0f ? 4 : 0);
    }

    public final AlertDialog$Builder c() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.e, getContext());
        alertDialog$Builder.a.J = eyb.Yg;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(eyb.Q(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = eyb.Wg;
        editTextBoldCursor.setTextColor(eyb.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(eyb.v0(null, eyb.Xg, false));
        editTextBoldCursor.setCursorColor(eyb.v0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, j3f.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String M0;
        int i3 = sv7.x2;
        byte b = 1;
        ze2 ze2Var = this.c;
        if (i == i3) {
            if (ze2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (ze2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                } else {
                    s();
                    return;
                }
            }
            return;
        }
        if (i == sv7.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == ze2Var.c) {
                s();
                return;
            }
            return;
        }
        if (i != sv7.O0) {
            if (i == sv7.E2 && VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == 6) {
            String str = (String) objArr[1];
            boolean W = bf2.W(this.d);
            if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                M0 = ii6.M0(W ? 2131743006 : 2131742873, null);
            } else if ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                M0 = ii6.M0(W ? 2131743032 : 2131742924, null);
            } else {
                M0 = o40.l(new StringBuilder(ii6.M0(2131751064, null)), "\n", str);
            }
            AlertDialog$Builder c = c();
            de deVar = c.a;
            deVar.S = ii6.M0(2131742860, null);
            deVar.U = M0;
            c.j(ii6.M0(2131747473, null), null);
            c.i(new oz9(this, b));
            try {
                o(deVar);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.J0) {
            return;
        }
        this.J0 = true;
        bm.r(this.q0);
        byte b = 0;
        this.a0 = false;
        bm.r(this.Z);
        bm.r(this.M0);
        bm.r(this.N0);
        bm.r(this.O0);
        yz9 yz9Var = this.K0;
        if (yz9Var != null) {
            yz9Var.dismiss();
        }
        kz9 kz9Var = new kz9(this, b);
        c0a c0aVar = this.f;
        d0a d0aVar = c0aVar.P;
        d0aVar.H0 = true;
        d0aVar.u();
        if (d0aVar.T || c0aVar.getHeight() == 0) {
            c0aVar.animate().alpha(0.0f).setDuration(150L).withEndAction(kz9Var).start();
        } else {
            c0aVar.a(c0aVar.getHeight() - d0aVar.e0, 250L, kz9Var);
        }
    }

    public final void e() {
        this.K.a(false);
        this.r.i(null);
        this.J0 = true;
        bm.r(this.q0);
        this.a0 = false;
        bm.r(this.Z);
        bm.r(this.M0);
        bm.r(this.N0);
        bm.r(this.O0);
        if (Q0 == this) {
            Q0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        sv7.f(i).n(this, sv7.x2);
        sv7.f(i2).n(this, sv7.O0);
        sv7.f(i2).n(this, sv7.V);
        sv7.e().n(this, sv7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        kz9 kz9Var = this.L0;
        LaunchActivity launchActivity = this.a;
        launchActivity.a1.remove(kz9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        vf5.p5 = false;
        sv7.e().k(sv7.G2, new Object[0]);
        dh5.k(launchActivity);
    }

    public final void f() {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        if (this.d == null) {
            return;
        }
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        mj7 s1 = mj7.s1(i);
        String K = bf2.K(this.d, false);
        if (bf2.t0(this.d)) {
            String o = TextUtils.isEmpty(K) ? null : e37.o(s1.P2, "/", K, new StringBuilder());
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            ze2 ze2Var = this.c;
            exportgroupcallinvite.call = ze2Var.h(ze2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new ds7(this, o, (byte) 17));
            return;
        }
        if (!TextUtils.isEmpty(K)) {
            i(e37.o(s1.P2, "/", K, new StringBuilder()), true);
            return;
        }
        TLRPC.ChatFull N0 = s1.N0(this.d.id);
        if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
            i(N0.exported_invite.link, true);
            return;
        }
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.peer = mj7.l1(this.d);
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new ds7(this, N0, (byte) 18));
    }

    public final boolean g() {
        if (this.T) {
            return bm.R1() || this.S == h();
        }
        return false;
    }

    public final boolean h() {
        float f = this.t0;
        if (f <= 0.0f) {
            f = 1.7777778f;
        }
        return f >= 1.0f;
    }

    public final void i(String str, boolean z) {
        String str2;
        if (this.J0 || TextUtils.isEmpty(str) || this.K0 != null) {
            return;
        }
        byte b = 0;
        if (z) {
            str2 = ii6.a0(null, null, bf2.W(this.d) ? 2131743034 : 2131742926, str);
        } else {
            str2 = str;
        }
        yz9 yz9Var = new yz9(this, getContext(), str2, str);
        this.K0 = yz9Var;
        yz9Var.j2 = new jv8(this, (byte) 10);
        yz9Var.setOnDismissListener(new oz9(this, b));
        this.K0.show();
    }

    public final void j() {
        kz9 kz9Var = this.q0;
        bm.r(kz9Var);
        if (this.T && this.n0 && !this.J0) {
            bm.g3(kz9Var, 3000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(boolean z, boolean z2) {
        bm.r(this.q0);
        byte b = 1;
        if (!this.T) {
            z = true;
        }
        if (this.n0 != z) {
            this.n0 = z;
            if (!z) {
                this.K.a(false);
            }
            t();
        }
        ValueAnimator valueAnimator = this.p0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.p0 = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (z2) {
            float f2 = this.o0;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.p0 = ofFloat;
                ofFloat.setDuration(200L);
                this.p0.setInterpolator(f73.f);
                this.p0.addUpdateListener(new mz9(this, b));
                this.p0.addListener(new xz9(this, (byte) 2));
                this.p0.start();
                if (z) {
                    return;
                }
                j();
                return;
            }
        }
        a(f);
        if (z) {
        }
    }

    public final void l(boolean z, boolean z2) {
        this.W = z;
        ValueAnimator valueAnimator = this.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Y = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (z2) {
            float f2 = this.X;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.Y = ofFloat;
                ofFloat.setDuration(250L);
                this.Y.setInterpolator(f73.f);
                this.Y.addUpdateListener(new mz9(this, (byte) 2));
                this.Y.addListener(new xz9(this, (byte) 0));
                this.Y.start();
                return;
            }
        }
        if (this.X != f) {
            this.X = f;
            this.f.requestLayout();
        }
    }

    public final void m(boolean z, boolean z2) {
        if (this.T == z) {
            return;
        }
        this.T = z;
        byte b = 0;
        this.a0 = false;
        bm.r(this.Z);
        if (!z) {
            l(false, z2);
        }
        c0a c0aVar = this.f;
        c0aVar.i();
        this.K.a(false);
        ValueAnimator valueAnimator = this.V;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2 || c0aVar.getWidth() <= 0) {
            n(f);
        } else {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, f);
            this.V = ofFloat;
            ofFloat.setDuration(250L);
            this.V.setInterpolator(f73.f);
            this.V.addUpdateListener(new mz9(this, b));
            this.V.addListener(new xz9(this, (byte) 1));
            this.V.start();
        }
        k(true, false);
        r();
        t();
    }

    public final void n(float f) {
        this.U = f;
        this.F.g0();
        rm0 rm0Var = (rm0) this.H.c;
        rm0Var.updateColors();
        rm0Var.invalidateSelf();
        rm0 rm0Var2 = (rm0) this.I.c;
        rm0Var2.updateColors();
        rm0Var2.invalidateSelf();
        u();
        a(this.o0);
        c0a c0aVar = this.f;
        c0aVar.requestLayout();
        c0aVar.invalidate();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        lva lvaVar = this.K;
        if (lvaVar.I) {
            lvaVar.a(true);
        } else if (!this.T) {
            dismiss();
        } else {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        c0a c0aVar = this.f;
        setContentView(c0aVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = o21.a;
        attributes.flags = i | (-2147278464);
        bm.i2();
        bm.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        c0aVar.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        mef.a(window);
        this.m0 = (this.a.getWindow().getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0;
        lx8 lx8Var = new lx8(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        qef tddVar = i3 >= 35 ? new tdd(window, lx8Var) : i3 >= 30 ? new sdd(window, lx8Var) : i3 >= 26 ? new rdd(window, lx8Var) : new qdd(window, lx8Var);
        tddVar.d();
        tddVar.f();
        t();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        if (i == 11) {
            dismiss();
        } else {
            p();
        }
    }

    public final void p() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        byte b = 3;
        boolean z = this.u0 || (sharedInstance != null && sharedInstance.getCallState() == 3);
        if (this.v0 != z) {
            this.v0 = z;
            ValueAnimator valueAnimator = this.y0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x0, z ? 1.0f : 0.0f);
            this.y0 = ofFloat;
            ofFloat.setDuration(300L);
            this.y0.addUpdateListener(new mz9(this, b));
            this.y0.start();
        }
        r();
    }

    public final void q() {
        if (this.J0) {
            return;
        }
        ze2 ze2Var = this.c;
        boolean z = ze2Var.w;
        c8 c8Var = this.P;
        if (!z) {
            c8Var.setSubtext(null);
        } else {
            c8Var.setSubtext(bm.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - ze2Var.b.record_start_date, false, false));
            bm.g3(this.O0, 1000L);
        }
    }

    public final void r() {
        boolean g = g();
        int i = g ? R.drawable.voice_minimize : R.drawable.voice_expand;
        String M0 = ii6.M0(!this.v0 ? 2131742946 : g ? 2131742914 : 2131742932, null);
        cj2 cj2Var = this.I;
        ((ImageView) cj2Var.b).setImageResource(i);
        ((TextView) cj2Var.d).setText(M0);
        cj2Var.setContentDescription(M0);
        boolean z = this.v0;
        ((ImageView) cj2Var.b).setEnabled(z);
        cj2Var.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void s() {
        String str;
        mj7 s1 = mj7.s1(this.b.a);
        ze2 ze2Var = this.c;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(ze2Var.c));
        if (M0 != null) {
            this.d = M0;
        }
        if (TextUtils.isEmpty(ze2Var.b.title)) {
            TLRPC.Chat chat = this.d;
            str = chat != null ? chat.title : "";
        } else {
            str = ze2Var.b.title;
        }
        cva cvaVar = this.F;
        if (!TextUtils.equals(cvaVar.getTitle(), str)) {
            cvaVar.setTitle(str);
        }
        if (cvaVar.getTitleTextView() != null && (cvaVar.getTitleTextView().getRightDrawable() == null || this.w0 != ze2Var.w)) {
            this.w0 = ze2Var.w;
            cvaVar.getTitleTextView().i(null);
            cvaVar.getTitleTextView().i(this.L);
        }
        boolean z = false;
        cvaVar.setSubtitle(ii6.G(ze2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = bf2.w(14, this.d);
        boolean z2 = bf2.t0(this.d) || bf2.y(3, this.d);
        this.N.setVisibility(z2 ? 0 : 8);
        this.O.setVisibility(w ? 0 : 8);
        int i = w ? 0 : 8;
        c8 c8Var = this.P;
        c8Var.setVisibility(i);
        this.Q.setVisibility(w ? 0 : 8);
        this.M.setVisibility((w || z2) ? 0 : 8);
        c8Var.setText(ii6.M0(ze2Var.w ? 2131742877 : 2131742902, null));
        if (bf2.t0(this.d) || (bf2.N(this.d) && bf2.w(3, this.d))) {
            z = true;
        }
        cj2 cj2Var = this.H;
        ((ImageView) cj2Var.b).setEnabled(z);
        cj2Var.setAlpha(z ? 1.0f : 0.5f);
        bm.r(this.O0);
        q();
        p();
    }

    @Override // android.app.Dialog
    public final void show() {
        hn8 hn8Var;
        super.show();
        k5 k5Var = this.b;
        sv7.f(k5Var.a).a(this, sv7.x2);
        sv7.f(k5Var.a).a(this, sv7.O0);
        sv7.f(k5Var.a).a(this, sv7.V);
        sv7.e().a(this, sv7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.a1.add(this.L0);
        h0a h0aVar = h0a.w;
        if (h0aVar != null && (hn8Var = h0aVar.a) != null && hn8Var.g()) {
            h0a h0aVar2 = h0a.w;
            if (h0aVar2.a != null) {
                fn8 fn8Var = h0aVar2.e;
                h0aVar2.e = null;
                h0aVar2.b.a = null;
                h0aVar2.a.a(new uo9(h0aVar2, fn8Var, (byte) 3));
                bm.f3(new ln6((byte) 22));
            }
        }
        vf5.p5 = true;
        sv7.e().k(sv7.G2, new Object[0]);
        dh5.k(this.a);
        this.f.O = true;
        v();
        s();
        bm.g3(this.M0, 15000L);
        bm.g3(this.N0, 2000L);
    }

    public final void t() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        lx8 lx8Var = new lx8(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        qef tddVar = i >= 35 ? new tdd(window, lx8Var) : i >= 30 ? new sdd(window, lx8Var) : i >= 26 ? new rdd(window, lx8Var) : new qdd(window, lx8Var);
        tddVar.e(!this.T && this.m0 && this.f.g() > this.R.b / 2);
        if (!g() || this.n0) {
            tddVar.g();
        } else {
            tddVar.a();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        if (!this.J0 && !this.H0) {
            c0a c0aVar = this.f;
            if (c0aVar.isShown() && c0aVar.getAlpha() >= 1.0f && c0aVar.getTranslationY() == 0.0f && (this.U >= 1.0f || c0aVar.g() <= 0)) {
                z = true;
                if (z != this.G0 || (findViewById = this.a.findViewById(android.R.id.content)) == null) {
                }
                this.G0 = z;
                findViewById.setVisibility(z ? 4 : 0);
                return;
            }
        }
        z = false;
        if (z != this.G0) {
        }
    }

    public final void v() {
        u();
        boolean z = (this.r0 == null || this.I0 || this.J0 || !this.f.isShown()) ? false : true;
        if (z != this.s0) {
            if (z) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    this.s0 = true;
                    sharedInstance.setRtmpStreamVideoOutput(this.P0, null);
                    return;
                }
                return;
            }
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (!this.s0 || sharedInstance2 == null) {
                this.s0 = false;
            } else {
                this.s0 = false;
                sharedInstance2.setRtmpStreamVideoOutput(null, null);
            }
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
