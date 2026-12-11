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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uy9 extends Dialog implements nu7, VoIPService.StateListener {
    public static uy9 Q0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final View E;
    public int E0;
    public final qta F;
    public long F0;
    public final LinearLayout G;
    public boolean G0;
    public final qi2 H;
    public boolean H0;
    public final qi2 I;
    public boolean I0;
    public final UndoView J;
    public boolean J0;
    public final zta K;
    public py9 K0;
    public final g03 L;
    public final by9 L0;
    public final xta M;
    public final by9 M0;
    public final c8 N;
    public final by9 N0;
    public final c8 O;
    public final by9 O0;
    public final c8 P;
    public final jy9 P0;
    public final c8 Q;
    public xv5 R;
    public boolean S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public final by9 Z;
    public final LaunchActivity a;
    public boolean a0;
    public final k5 b;
    public float b0;
    public final te2 c;
    public float c0;
    public TLRPC.Chat d;
    public int d0;
    public final e83 e;
    public int e0;
    public final ty9 f;
    public int f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public float i0;
    public float j0;
    public ValueAnimator k0;
    public zxa l0;
    public boolean m0;
    public final TextureView n;
    public boolean n0;
    public float o0;
    public ValueAnimator p0;
    public final by9 q0;
    public final y35 r;
    public Surface r0;
    public final ry9 s;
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
    public uy9(LaunchActivity launchActivity, k5 k5Var, te2 te2Var, TLRPC.Chat chat) {
        super(launchActivity, R.style.TransparentDialog);
        e83 e83Var = new e83();
        this.e = e83Var;
        y35 y35Var = new y35();
        this.r = y35Var;
        this.L = new g03(this);
        this.R = xv5.e;
        this.Z = new by9(this, (byte) 6);
        this.h0 = am.M(5.0f);
        this.n0 = true;
        this.o0 = 1.0f;
        this.q0 = new by9(this, (byte) 7);
        this.F0 = -1L;
        this.L0 = new by9(this, (byte) 1);
        this.M0 = new by9(this, (byte) 2);
        this.N0 = new by9(this, (byte) 3);
        this.O0 = new by9(this, (byte) 4);
        this.P0 = new jy9(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = te2Var;
        this.d = chat;
        ArrayList arrayList = te2Var.f;
        final byte b = 0;
        if (!arrayList.isEmpty() && ((ue2) arrayList.get(0)).c > 0.0f) {
            this.t0 = ((ue2) arrayList.get(0)).c;
        }
        ty9 ty9Var = new ty9(this, launchActivity);
        this.f = ty9Var;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new ky9(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: cy9
            public final /* synthetic */ uy9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                uy9 uy9Var = this.b;
                switch (b2) {
                    case 0:
                        by9 by9Var = uy9Var.Z;
                        if (!uy9Var.g()) {
                            if (!uy9Var.T) {
                                uy9Var.m(true, true);
                                break;
                            } else {
                                uy9Var.k(!uy9Var.n0, true);
                                break;
                            }
                        } else if (!uy9Var.a0) {
                            uy9Var.a0 = true;
                            am.g3(by9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            uy9Var.a0 = false;
                            am.r(by9Var);
                            uy9Var.l(!uy9Var.W, true);
                            break;
                        }
                    case 1:
                        uy9Var.j();
                        uy9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = uy9Var.a;
                        uy9Var.j();
                        if (uy9Var.v0) {
                            if (!uy9Var.g()) {
                                if (!am.R1()) {
                                    if (uy9Var.S == uy9Var.h()) {
                                        uy9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(uy9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    uy9Var.m(true, true);
                                    break;
                                }
                            } else {
                                uy9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        uy9Var.j();
                        xe5.g1(uy9Var.getContext(), new by9(uy9Var, (byte) 5), false, false);
                        break;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new ly9(this));
        frameLayout.addView(textureView, b1f.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(am.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, b1f.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(vo2.o(-1, ru7.h3));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, b1f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        ty9Var.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{vo2.o(-16777216, ru7.h3), vo2.o(-16777216, ru7.m1), 0}));
        ty9Var.addView(view);
        View view2 = new View(launchActivity);
        this.E = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{vo2.o(-16777216, ru7.h3), vo2.o(-16777216, ru7.m1), 0}));
        ty9Var.addView(view2);
        qta qtaVar = new qta(launchActivity, e83Var);
        this.F = qtaVar;
        qtaVar.setOccupyStatusBar(false);
        qtaVar.setForceSkipTouches(true);
        qtaVar.setTitleColor(-1);
        qtaVar.setSubtitleColor(vo2.o(-1, ru7.I2));
        qtaVar.d0(-1, false);
        qtaVar.c0(vo2.o(-1, 42), false);
        qtaVar.setBackButtonImage(R.drawable.ic_ab_back);
        s45 s45Var = new s45();
        s45Var.a(-14933463);
        byte b2 = 12;
        s45 s45Var2 = s45Var;
        if (Build.VERSION.SDK_INT >= 31) {
            ry9 ry9Var = new ry9(new hj9(ty9Var, b2));
            this.s = ry9Var;
            s45Var2 = ry9Var;
        }
        my9 my9Var = new my9(s45Var2, s45Var2, s45Var2);
        y35Var.i(ty9Var);
        my9Var.j = y35Var;
        my9Var.k = true;
        ds dsVar = new ds(this, (byte) 6);
        xm0 xm0Var = new xm0(e83Var);
        byte b3 = 13;
        xm0Var.e = new hj9(dsVar, b3);
        xm0Var.d(0, 0);
        xm0Var.c(0, 0);
        xm0Var.b(0, 0);
        qtaVar.a0 = my9Var;
        qtaVar.b0 = xm0Var;
        qtaVar.B();
        zta ztaVar = new zta(launchActivity);
        this.K = ztaVar;
        ztaVar.setOnShownChanged(new jn0((byte) 24));
        qtaVar.setMenuOverlayProvider(new gh0(this, (byte) 6));
        wta D = qtaVar.D();
        D.a(1, R.drawable.msg_voice_pip).setContentDescription(jh6.M0(2131754803, null));
        boolean W = ve2.W(chat);
        xta a = D.a(2, R.drawable.ic_ab_other);
        this.M = a;
        a.setContentDescription(jh6.M0(2131754834, null));
        this.N = a.e(9, R.drawable.msg_link, jh6.M0(2131742908, null));
        this.O = a.e(10, R.drawable.msg_edit, jh6.M0(W ? 2131743056 : 2131742955, null));
        this.P = a.e(11, R.drawable.msg_voice_unmuted, jh6.M0(2131742919, null));
        c8 e = a.e(12, R.drawable.msg_cancel, jh6.M0(W ? 2131743052 : 2131742951, null));
        this.Q = e;
        int w0 = jwb.w0(jwb.q7, e83Var);
        e.d(w0, w0);
        qtaVar.setActionBarMenuOnItemClick(new ny9(this));
        ty9Var.addView(qtaVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        ds dsVar2 = new ds(this, (byte) 6);
        xm0 xm0Var2 = new xm0(e83Var);
        xm0Var2.e = new hj9(dsVar2, b3);
        xm0Var2.d(0, 0);
        xm0Var2.c(0, 0);
        xm0Var2.b(0, 0);
        qi2 qi2Var = new qi2(launchActivity, R.drawable.msg_voiceshare, my9Var, xm0Var2, jh6.M0(2131743008, null));
        this.H = qi2Var;
        final byte b4 = 1;
        qi2Var.setOnClickListener(new View.OnClickListener(this) { // from class: cy9
            public final /* synthetic */ uy9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                uy9 uy9Var = this.b;
                switch (b22) {
                    case 0:
                        by9 by9Var = uy9Var.Z;
                        if (!uy9Var.g()) {
                            if (!uy9Var.T) {
                                uy9Var.m(true, true);
                                break;
                            } else {
                                uy9Var.k(!uy9Var.n0, true);
                                break;
                            }
                        } else if (!uy9Var.a0) {
                            uy9Var.a0 = true;
                            am.g3(by9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            uy9Var.a0 = false;
                            am.r(by9Var);
                            uy9Var.l(!uy9Var.W, true);
                            break;
                        }
                    case 1:
                        uy9Var.j();
                        uy9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = uy9Var.a;
                        uy9Var.j();
                        if (uy9Var.v0) {
                            if (!uy9Var.g()) {
                                if (!am.R1()) {
                                    if (uy9Var.S == uy9Var.h()) {
                                        uy9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(uy9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    uy9Var.m(true, true);
                                    break;
                                }
                            } else {
                                uy9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        uy9Var.j();
                        xe5.g1(uy9Var.getContext(), new by9(uy9Var, (byte) 5), false, false);
                        break;
                }
            }
        });
        ds dsVar3 = new ds(this, (byte) 6);
        xm0 xm0Var3 = new xm0(e83Var);
        xm0Var3.e = new hj9(dsVar3, b3);
        xm0Var3.d(0, 0);
        xm0Var3.c(0, 0);
        xm0Var3.b(0, 0);
        qi2 qi2Var2 = new qi2(launchActivity, R.drawable.voice_expand, my9Var, xm0Var3, jh6.M0(2131742949, null));
        this.I = qi2Var2;
        final byte b5 = 2;
        qi2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: cy9
            public final /* synthetic */ uy9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                uy9 uy9Var = this.b;
                switch (b22) {
                    case 0:
                        by9 by9Var = uy9Var.Z;
                        if (!uy9Var.g()) {
                            if (!uy9Var.T) {
                                uy9Var.m(true, true);
                                break;
                            } else {
                                uy9Var.k(!uy9Var.n0, true);
                                break;
                            }
                        } else if (!uy9Var.a0) {
                            uy9Var.a0 = true;
                            am.g3(by9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            uy9Var.a0 = false;
                            am.r(by9Var);
                            uy9Var.l(!uy9Var.W, true);
                            break;
                        }
                    case 1:
                        uy9Var.j();
                        uy9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = uy9Var.a;
                        uy9Var.j();
                        if (uy9Var.v0) {
                            if (!uy9Var.g()) {
                                if (!am.R1()) {
                                    if (uy9Var.S == uy9Var.h()) {
                                        uy9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(uy9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    uy9Var.m(true, true);
                                    break;
                                }
                            } else {
                                uy9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        uy9Var.j();
                        xe5.g1(uy9Var.getContext(), new by9(uy9Var, (byte) 5), false, false);
                        break;
                }
            }
        });
        ey9 ey9Var = new ey9(vo2.o(vo2.k(jwb.x0(null, jwb.sh, false), -14933463), ru7.U2));
        xm0 xm0Var4 = new xm0(e83Var);
        xm0Var4.e = new hj9(ey9Var, b3);
        xm0Var4.d(0, 0);
        xm0Var4.c(0, 0);
        xm0Var4.b(0, 0);
        qi2 qi2Var3 = new qi2(launchActivity, R.drawable.msg_voiceclose, my9Var, xm0Var4, jh6.M0(2131742935, null));
        final byte b6 = 3;
        qi2Var3.setOnClickListener(new View.OnClickListener(this) { // from class: cy9
            public final /* synthetic */ uy9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                uy9 uy9Var = this.b;
                switch (b22) {
                    case 0:
                        by9 by9Var = uy9Var.Z;
                        if (!uy9Var.g()) {
                            if (!uy9Var.T) {
                                uy9Var.m(true, true);
                                break;
                            } else {
                                uy9Var.k(!uy9Var.n0, true);
                                break;
                            }
                        } else if (!uy9Var.a0) {
                            uy9Var.a0 = true;
                            am.g3(by9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            uy9Var.a0 = false;
                            am.r(by9Var);
                            uy9Var.l(!uy9Var.W, true);
                            break;
                        }
                    case 1:
                        uy9Var.j();
                        uy9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = uy9Var.a;
                        uy9Var.j();
                        if (uy9Var.v0) {
                            if (!uy9Var.g()) {
                                if (!am.R1()) {
                                    if (uy9Var.S == uy9Var.h()) {
                                        uy9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(uy9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    uy9Var.m(true, true);
                                    break;
                                }
                            } else {
                                uy9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        uy9Var.j();
                        xe5.g1(uy9Var.getContext(), new by9(uy9Var, (byte) 5), false, false);
                        break;
                }
            }
        });
        linearLayout.addView(qi2Var, b1f.o(ru7.o1, 92));
        linearLayout.addView(qi2Var2, b1f.o(ru7.o1, 92));
        linearLayout.addView(qi2Var3, b1f.o(ru7.o1, 92));
        ty9Var.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.J = undoView;
        ty9Var.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        ty9Var.addView(ztaVar, new FrameLayout.LayoutParams(-1, -1));
        hy9 hy9Var = new hy9(this);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(ty9Var, hy9Var);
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

    public static void o(ce ceVar) {
        ceVar.k(jwb.x0(null, jwb.jh, false));
        ceVar.show();
        ceVar.p(jwb.x0(null, jwb.ch, false));
    }

    public final void a(float f) {
        this.o0 = f;
        int i = f <= 0.0f ? 4 : 0;
        qta qtaVar = this.F;
        qtaVar.setAlpha(f);
        qtaVar.setVisibility(i);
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
        alertDialog$Builder.a.J = jwb.eh;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(jwb.T(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = jwb.ch;
        editTextBoldCursor.setTextColor(jwb.x0(null, i, false));
        editTextBoldCursor.setHintTextColor(jwb.x0(null, jwb.dh, false));
        editTextBoldCursor.setCursorColor(jwb.x0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(am.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, am.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, b1f.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String M0;
        int i3 = ru7.x2;
        byte b = 1;
        te2 te2Var = this.c;
        if (i == i3) {
            if (te2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (te2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                } else {
                    s();
                    return;
                }
            }
            return;
        }
        if (i == ru7.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == te2Var.c) {
                s();
                return;
            }
            return;
        }
        if (i != ru7.O0) {
            if (i == ru7.E2 && VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == 6) {
            String str = (String) objArr[1];
            boolean W = ve2.W(this.d);
            if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                M0 = jh6.M0(W ? 2131743023 : 2131742890, null);
            } else if ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                M0 = jh6.M0(W ? 2131743049 : 2131742941, null);
            } else {
                M0 = j10.k(new StringBuilder(jh6.M0(2131751064, null)), "\n", str);
            }
            AlertDialog$Builder c = c();
            ce ceVar = c.a;
            ceVar.S = jh6.M0(2131742877, null);
            ceVar.U = M0;
            c.j(jh6.M0(2131747489, null), null);
            c.i(new fy9(this, b));
            try {
                o(ceVar);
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
        am.r(this.q0);
        byte b = 0;
        this.a0 = false;
        am.r(this.Z);
        am.r(this.M0);
        am.r(this.N0);
        am.r(this.O0);
        py9 py9Var = this.K0;
        if (py9Var != null) {
            py9Var.dismiss();
        }
        by9 by9Var = new by9(this, b);
        ty9 ty9Var = this.f;
        uy9 uy9Var = ty9Var.P;
        uy9Var.H0 = true;
        uy9Var.u();
        if (uy9Var.T || ty9Var.getHeight() == 0) {
            ty9Var.animate().alpha(0.0f).setDuration(150L).withEndAction(by9Var).start();
        } else {
            ty9Var.a(ty9Var.getHeight() - uy9Var.e0, 250L, by9Var);
        }
    }

    public final void e() {
        this.K.a(false);
        this.r.i(null);
        this.J0 = true;
        am.r(this.q0);
        this.a0 = false;
        am.r(this.Z);
        am.r(this.M0);
        am.r(this.N0);
        am.r(this.O0);
        if (Q0 == this) {
            Q0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        ru7.f(i).n(this, ru7.x2);
        ru7.f(i2).n(this, ru7.O0);
        ru7.f(i2).n(this, ru7.V);
        ru7.e().n(this, ru7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        by9 by9Var = this.L0;
        LaunchActivity launchActivity = this.a;
        launchActivity.a1.remove(by9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        xe5.p5 = false;
        ru7.e().k(ru7.G2, new Object[0]);
        fg5.k(launchActivity);
    }

    public final void f() {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        if (this.d == null) {
            return;
        }
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        li7 s1 = li7.s1(i);
        String K = ve2.K(this.d, false);
        if (ve2.t0(this.d)) {
            String o = TextUtils.isEmpty(K) ? null : xz6.o(s1.P2, "/", K, new StringBuilder());
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            te2 te2Var = this.c;
            exportgroupcallinvite.call = te2Var.h(te2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new dr7(this, o, (byte) 17));
            return;
        }
        if (!TextUtils.isEmpty(K)) {
            i(xz6.o(s1.P2, "/", K, new StringBuilder()), true);
            return;
        }
        TLRPC.ChatFull N0 = s1.N0(this.d.id);
        if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
            i(N0.exported_invite.link, true);
            return;
        }
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.peer = li7.l1(this.d);
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new dr7(this, N0, (byte) 18));
    }

    public final boolean g() {
        if (this.T) {
            return am.R1() || this.S == h();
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
            str2 = jh6.a0(null, null, ve2.W(this.d) ? 2131743051 : 2131742943, str);
        } else {
            str2 = str;
        }
        py9 py9Var = new py9(this, getContext(), str2, str);
        this.K0 = py9Var;
        py9Var.j2 = new q79(this, (byte) 8);
        py9Var.setOnDismissListener(new fy9(this, b));
        this.K0.show();
    }

    public final void j() {
        by9 by9Var = this.q0;
        am.r(by9Var);
        if (this.T && this.n0 && !this.J0) {
            am.g3(by9Var, 3000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(boolean z, boolean z2) {
        am.r(this.q0);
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
                this.p0.setInterpolator(r63.f);
                this.p0.addUpdateListener(new dy9(this, b));
                this.p0.addListener(new oy9(this, (byte) 2));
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
                this.Y.setInterpolator(r63.f);
                this.Y.addUpdateListener(new dy9(this, (byte) 2));
                this.Y.addListener(new oy9(this, (byte) 0));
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
        am.r(this.Z);
        if (!z) {
            l(false, z2);
        }
        ty9 ty9Var = this.f;
        ty9Var.i();
        this.K.a(false);
        ValueAnimator valueAnimator = this.V;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2 || ty9Var.getWidth() <= 0) {
            n(f);
        } else {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, f);
            this.V = ofFloat;
            ofFloat.setDuration(250L);
            this.V.setInterpolator(r63.f);
            this.V.addUpdateListener(new dy9(this, b));
            this.V.addListener(new oy9(this, (byte) 1));
            this.V.start();
        }
        k(true, false);
        r();
        t();
    }

    public final void n(float f) {
        this.U = f;
        this.F.h0();
        rm0 rm0Var = (rm0) this.H.c;
        rm0Var.updateColors();
        rm0Var.invalidateSelf();
        rm0 rm0Var2 = (rm0) this.I.c;
        rm0Var2.updateColors();
        rm0Var2.invalidateSelf();
        u();
        a(this.o0);
        ty9 ty9Var = this.f;
        ty9Var.requestLayout();
        ty9Var.invalidate();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        zta ztaVar = this.K;
        if (ztaVar.I) {
            ztaVar.a(true);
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
        ty9 ty9Var = this.f;
        setContentView(ty9Var, layoutParams);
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
        am.i2();
        am.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        ty9Var.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        fcf.a(window);
        this.m0 = (this.a.getWindow().getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0;
        q79 q79Var = new q79(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        kcf obdVar = i3 >= 35 ? new obd(window, q79Var) : i3 >= 30 ? new nbd(window, q79Var) : i3 >= 26 ? new mbd(window, q79Var) : new lbd(window, q79Var);
        obdVar.d();
        obdVar.f();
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
            this.y0.addUpdateListener(new dy9(this, b));
            this.y0.start();
        }
        r();
    }

    public final void q() {
        if (this.J0) {
            return;
        }
        te2 te2Var = this.c;
        boolean z = te2Var.w;
        c8 c8Var = this.P;
        if (!z) {
            c8Var.setSubtext(null);
        } else {
            c8Var.setSubtext(am.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - te2Var.b.record_start_date, false, false));
            am.g3(this.O0, 1000L);
        }
    }

    public final void r() {
        boolean g = g();
        int i = g ? R.drawable.voice_minimize : R.drawable.voice_expand;
        String M0 = jh6.M0(!this.v0 ? 2131742963 : g ? 2131742931 : 2131742949, null);
        qi2 qi2Var = this.I;
        ((ImageView) qi2Var.b).setImageResource(i);
        ((TextView) qi2Var.d).setText(M0);
        qi2Var.setContentDescription(M0);
        boolean z = this.v0;
        ((ImageView) qi2Var.b).setEnabled(z);
        qi2Var.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void s() {
        String str;
        li7 s1 = li7.s1(this.b.a);
        te2 te2Var = this.c;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(te2Var.c));
        if (M0 != null) {
            this.d = M0;
        }
        if (TextUtils.isEmpty(te2Var.b.title)) {
            TLRPC.Chat chat = this.d;
            str = chat != null ? chat.title : "";
        } else {
            str = te2Var.b.title;
        }
        qta qtaVar = this.F;
        if (!TextUtils.equals(qtaVar.getTitle(), str)) {
            qtaVar.setTitle(str);
        }
        if (qtaVar.getTitleTextView() != null && (qtaVar.getTitleTextView().getRightDrawable() == null || this.w0 != te2Var.w)) {
            this.w0 = te2Var.w;
            qtaVar.getTitleTextView().i(null);
            qtaVar.getTitleTextView().i(this.L);
        }
        boolean z = false;
        qtaVar.setSubtitle(jh6.G(te2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = ve2.w(14, this.d);
        boolean z2 = ve2.t0(this.d) || ve2.y(3, this.d);
        this.N.setVisibility(z2 ? 0 : 8);
        this.O.setVisibility(w ? 0 : 8);
        int i = w ? 0 : 8;
        c8 c8Var = this.P;
        c8Var.setVisibility(i);
        this.Q.setVisibility(w ? 0 : 8);
        this.M.setVisibility((w || z2) ? 0 : 8);
        c8Var.setText(jh6.M0(te2Var.w ? 2131742894 : 2131742919, null));
        if (ve2.t0(this.d) || (ve2.N(this.d) && ve2.w(3, this.d))) {
            z = true;
        }
        qi2 qi2Var = this.H;
        ((ImageView) qi2Var.b).setEnabled(z);
        qi2Var.setAlpha(z ? 1.0f : 0.5f);
        am.r(this.O0);
        q();
        p();
    }

    @Override // android.app.Dialog
    public final void show() {
        dm8 dm8Var;
        super.show();
        k5 k5Var = this.b;
        ru7.f(k5Var.a).a(this, ru7.x2);
        ru7.f(k5Var.a).a(this, ru7.O0);
        ru7.f(k5Var.a).a(this, ru7.V);
        ru7.e().a(this, ru7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.a1.add(this.L0);
        yy9 yy9Var = yy9.w;
        if (yy9Var != null && (dm8Var = yy9Var.a) != null && dm8Var.g()) {
            yy9 yy9Var2 = yy9.w;
            if (yy9Var2.a != null) {
                bm8 bm8Var = yy9Var2.e;
                yy9Var2.e = null;
                yy9Var2.b.a = null;
                yy9Var2.a.a(new yn9(yy9Var2, bm8Var, (byte) 2));
                am.f3(new km6((byte) 23));
            }
        }
        xe5.p5 = true;
        ru7.e().k(ru7.G2, new Object[0]);
        fg5.k(this.a);
        this.f.O = true;
        v();
        s();
        am.g3(this.M0, 15000L);
        am.g3(this.N0, 2000L);
    }

    public final void t() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        q79 q79Var = new q79(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        kcf obdVar = i >= 35 ? new obd(window, q79Var) : i >= 30 ? new nbd(window, q79Var) : i >= 26 ? new mbd(window, q79Var) : new lbd(window, q79Var);
        obdVar.e(!this.T && this.m0 && this.f.g() > this.R.b / 2);
        if (!g() || this.n0) {
            obdVar.g();
        } else {
            obdVar.a();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        if (!this.J0 && !this.H0) {
            ty9 ty9Var = this.f;
            if (ty9Var.isShown() && ty9Var.getAlpha() >= 1.0f && ty9Var.getTranslationY() == 0.0f && (this.U >= 1.0f || ty9Var.g() <= 0)) {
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
