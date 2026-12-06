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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hy9 extends Dialog implements ut7, VoIPService.StateListener {
    public static hy9 Q0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final View E;
    public int E0;
    public final ata F;
    public long F0;
    public final LinearLayout G;
    public boolean G0;
    public final mi2 H;
    public boolean H0;
    public final mi2 I;
    public boolean I0;
    public final UndoView J;
    public boolean J0;
    public final jta K;
    public cy9 K0;
    public final e03 L;
    public final ox9 L0;
    public final hta M;
    public final ox9 M0;
    public final c8 N;
    public final ox9 N0;
    public final c8 O;
    public final ox9 O0;
    public final c8 P;
    public final wx9 P0;
    public final c8 Q;
    public uu5 R;
    public boolean S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public final ox9 Z;
    public final LaunchActivity a;
    public boolean a0;
    public final k5 b;
    public float b0;
    public final qe2 c;
    public float c0;
    public TLRPC.Chat d;
    public int d0;
    public final b83 e;
    public int e0;
    public final gy9 f;
    public int f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public float i0;
    public float j0;
    public ValueAnimator k0;
    public jxa l0;
    public boolean m0;
    public final TextureView n;
    public boolean n0;
    public float o0;
    public ValueAnimator p0;
    public final ox9 q0;
    public final t25 r;
    public Surface r0;
    public final ey9 s;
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
    public hy9(LaunchActivity launchActivity, k5 k5Var, qe2 qe2Var, TLRPC.Chat chat) {
        super(launchActivity, R.style.TransparentDialog);
        b83 b83Var = new b83();
        this.e = b83Var;
        t25 t25Var = new t25();
        this.r = t25Var;
        this.L = new e03(this);
        this.R = uu5.e;
        this.Z = new ox9(this, (byte) 6);
        this.h0 = ul.M(5.0f);
        this.n0 = true;
        this.o0 = 1.0f;
        this.q0 = new ox9(this, (byte) 7);
        this.F0 = -1L;
        this.L0 = new ox9(this, (byte) 1);
        this.M0 = new ox9(this, (byte) 2);
        this.N0 = new ox9(this, (byte) 3);
        this.O0 = new ox9(this, (byte) 4);
        this.P0 = new wx9(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = qe2Var;
        this.d = chat;
        ArrayList arrayList = qe2Var.f;
        final byte b = 0;
        if (!arrayList.isEmpty() && ((re2) arrayList.get(0)).c > 0.0f) {
            this.t0 = ((re2) arrayList.get(0)).c;
        }
        gy9 gy9Var = new gy9(this, launchActivity);
        this.f = gy9Var;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new xx9(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: px9
            public final /* synthetic */ hy9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                hy9 hy9Var = this.b;
                switch (b2) {
                    case 0:
                        ox9 ox9Var = hy9Var.Z;
                        if (!hy9Var.g()) {
                            if (!hy9Var.T) {
                                hy9Var.m(true, true);
                                break;
                            } else {
                                hy9Var.k(!hy9Var.n0, true);
                                break;
                            }
                        } else if (!hy9Var.a0) {
                            hy9Var.a0 = true;
                            ul.f3(ox9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            hy9Var.a0 = false;
                            ul.r(ox9Var);
                            hy9Var.l(!hy9Var.W, true);
                            break;
                        }
                    case 1:
                        hy9Var.j();
                        hy9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = hy9Var.a;
                        hy9Var.j();
                        if (hy9Var.v0) {
                            if (!hy9Var.g()) {
                                if (!ul.Q1()) {
                                    if (hy9Var.S == hy9Var.h()) {
                                        hy9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(hy9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    hy9Var.m(true, true);
                                    break;
                                }
                            } else {
                                hy9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        hy9Var.j();
                        td5.g1(hy9Var.getContext(), new ox9(hy9Var, (byte) 5), false, false);
                        break;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new yx9(this));
        frameLayout.addView(textureView, n0f.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(ul.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, n0f.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(qo2.o(-1, yt7.h3));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, n0f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        gy9Var.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{qo2.o(-16777216, yt7.h3), qo2.o(-16777216, yt7.m1), 0}));
        gy9Var.addView(view);
        View view2 = new View(launchActivity);
        this.E = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{qo2.o(-16777216, yt7.h3), qo2.o(-16777216, yt7.m1), 0}));
        gy9Var.addView(view2);
        ata ataVar = new ata(launchActivity, b83Var);
        this.F = ataVar;
        ataVar.setOccupyStatusBar(false);
        ataVar.setForceSkipTouches(true);
        ataVar.setTitleColor(-1);
        ataVar.setSubtitleColor(qo2.o(-1, yt7.I2));
        ataVar.d0(-1, false);
        ataVar.c0(qo2.o(-1, 42), false);
        ataVar.setBackButtonImage(R.drawable.ic_ab_back);
        n35 n35Var = new n35();
        n35Var.a(-14933463);
        byte b2 = 11;
        n35 n35Var2 = n35Var;
        if (Build.VERSION.SDK_INT >= 31) {
            ey9 ey9Var = new ey9(new am9(gy9Var, b2));
            this.s = ey9Var;
            n35Var2 = ey9Var;
        }
        zx9 zx9Var = new zx9(n35Var2, n35Var2, n35Var2);
        t25Var.i(gy9Var);
        zx9Var.j = t25Var;
        zx9Var.k = true;
        wr wrVar = new wr(this, (byte) 6);
        rm0 rm0Var = new rm0(b83Var);
        byte b3 = 12;
        rm0Var.e = new am9(wrVar, b3);
        rm0Var.d(0, 0);
        rm0Var.c(0, 0);
        rm0Var.b(0, 0);
        ataVar.a0 = zx9Var;
        ataVar.b0 = rm0Var;
        ataVar.B();
        jta jtaVar = new jta(launchActivity);
        this.K = jtaVar;
        jtaVar.setOnShownChanged(new en0((byte) 25));
        ataVar.setMenuOverlayProvider(new bh0(this, (byte) 6));
        gta D = ataVar.D();
        D.a(1, R.drawable.msg_voice_pip).setContentDescription(fg6.M0(2131754803, null));
        boolean W = se2.W(chat);
        hta a = D.a(2, R.drawable.ic_ab_other);
        this.M = a;
        a.setContentDescription(fg6.M0(2131754834, null));
        this.N = a.e(9, R.drawable.msg_link, fg6.M0(2131742931, null));
        this.O = a.e(10, R.drawable.msg_edit, fg6.M0(W ? 2131743079 : 2131742978, null));
        this.P = a.e(11, R.drawable.msg_voice_unmuted, fg6.M0(2131742942, null));
        c8 e = a.e(12, R.drawable.msg_cancel, fg6.M0(W ? 2131743075 : 2131742974, null));
        this.Q = e;
        int w0 = svb.w0(svb.q7, b83Var);
        e.d(w0, w0);
        ataVar.setActionBarMenuOnItemClick(new ay9(this));
        gy9Var.addView(ataVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        wr wrVar2 = new wr(this, (byte) 6);
        rm0 rm0Var2 = new rm0(b83Var);
        rm0Var2.e = new am9(wrVar2, b3);
        rm0Var2.d(0, 0);
        rm0Var2.c(0, 0);
        rm0Var2.b(0, 0);
        mi2 mi2Var = new mi2(launchActivity, R.drawable.msg_voiceshare, zx9Var, rm0Var2, fg6.M0(2131743031, null));
        this.H = mi2Var;
        final byte b4 = 1;
        mi2Var.setOnClickListener(new View.OnClickListener(this) { // from class: px9
            public final /* synthetic */ hy9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                hy9 hy9Var = this.b;
                switch (b22) {
                    case 0:
                        ox9 ox9Var = hy9Var.Z;
                        if (!hy9Var.g()) {
                            if (!hy9Var.T) {
                                hy9Var.m(true, true);
                                break;
                            } else {
                                hy9Var.k(!hy9Var.n0, true);
                                break;
                            }
                        } else if (!hy9Var.a0) {
                            hy9Var.a0 = true;
                            ul.f3(ox9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            hy9Var.a0 = false;
                            ul.r(ox9Var);
                            hy9Var.l(!hy9Var.W, true);
                            break;
                        }
                    case 1:
                        hy9Var.j();
                        hy9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = hy9Var.a;
                        hy9Var.j();
                        if (hy9Var.v0) {
                            if (!hy9Var.g()) {
                                if (!ul.Q1()) {
                                    if (hy9Var.S == hy9Var.h()) {
                                        hy9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(hy9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    hy9Var.m(true, true);
                                    break;
                                }
                            } else {
                                hy9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        hy9Var.j();
                        td5.g1(hy9Var.getContext(), new ox9(hy9Var, (byte) 5), false, false);
                        break;
                }
            }
        });
        wr wrVar3 = new wr(this, (byte) 6);
        rm0 rm0Var3 = new rm0(b83Var);
        rm0Var3.e = new am9(wrVar3, b3);
        rm0Var3.d(0, 0);
        rm0Var3.c(0, 0);
        rm0Var3.b(0, 0);
        mi2 mi2Var2 = new mi2(launchActivity, R.drawable.voice_expand, zx9Var, rm0Var3, fg6.M0(2131742972, null));
        this.I = mi2Var2;
        final byte b5 = 2;
        mi2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: px9
            public final /* synthetic */ hy9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                hy9 hy9Var = this.b;
                switch (b22) {
                    case 0:
                        ox9 ox9Var = hy9Var.Z;
                        if (!hy9Var.g()) {
                            if (!hy9Var.T) {
                                hy9Var.m(true, true);
                                break;
                            } else {
                                hy9Var.k(!hy9Var.n0, true);
                                break;
                            }
                        } else if (!hy9Var.a0) {
                            hy9Var.a0 = true;
                            ul.f3(ox9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            hy9Var.a0 = false;
                            ul.r(ox9Var);
                            hy9Var.l(!hy9Var.W, true);
                            break;
                        }
                    case 1:
                        hy9Var.j();
                        hy9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = hy9Var.a;
                        hy9Var.j();
                        if (hy9Var.v0) {
                            if (!hy9Var.g()) {
                                if (!ul.Q1()) {
                                    if (hy9Var.S == hy9Var.h()) {
                                        hy9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(hy9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    hy9Var.m(true, true);
                                    break;
                                }
                            } else {
                                hy9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        hy9Var.j();
                        td5.g1(hy9Var.getContext(), new ox9(hy9Var, (byte) 5), false, false);
                        break;
                }
            }
        });
        rx9 rx9Var = new rx9(qo2.o(qo2.k(svb.x0(null, svb.sh, false), -14933463), yt7.U2));
        rm0 rm0Var4 = new rm0(b83Var);
        rm0Var4.e = new am9(rx9Var, b3);
        rm0Var4.d(0, 0);
        rm0Var4.c(0, 0);
        rm0Var4.b(0, 0);
        mi2 mi2Var3 = new mi2(launchActivity, R.drawable.msg_voiceclose, zx9Var, rm0Var4, fg6.M0(2131742958, null));
        final byte b6 = 3;
        mi2Var3.setOnClickListener(new View.OnClickListener(this) { // from class: px9
            public final /* synthetic */ hy9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                hy9 hy9Var = this.b;
                switch (b22) {
                    case 0:
                        ox9 ox9Var = hy9Var.Z;
                        if (!hy9Var.g()) {
                            if (!hy9Var.T) {
                                hy9Var.m(true, true);
                                break;
                            } else {
                                hy9Var.k(!hy9Var.n0, true);
                                break;
                            }
                        } else if (!hy9Var.a0) {
                            hy9Var.a0 = true;
                            ul.f3(ox9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            hy9Var.a0 = false;
                            ul.r(ox9Var);
                            hy9Var.l(!hy9Var.W, true);
                            break;
                        }
                    case 1:
                        hy9Var.j();
                        hy9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = hy9Var.a;
                        hy9Var.j();
                        if (hy9Var.v0) {
                            if (!hy9Var.g()) {
                                if (!ul.Q1()) {
                                    if (hy9Var.S == hy9Var.h()) {
                                        hy9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(hy9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    hy9Var.m(true, true);
                                    break;
                                }
                            } else {
                                hy9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        hy9Var.j();
                        td5.g1(hy9Var.getContext(), new ox9(hy9Var, (byte) 5), false, false);
                        break;
                }
            }
        });
        linearLayout.addView(mi2Var, n0f.o(yt7.o1, 92));
        linearLayout.addView(mi2Var2, n0f.o(yt7.o1, 92));
        linearLayout.addView(mi2Var3, n0f.o(yt7.o1, 92));
        gy9Var.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.J = undoView;
        gy9Var.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        gy9Var.addView(jtaVar, new FrameLayout.LayoutParams(-1, -1));
        ux9 ux9Var = new ux9(this);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(gy9Var, ux9Var);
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

    public static void o(wd wdVar) {
        wdVar.m(svb.x0(null, svb.jh, false));
        wdVar.show();
        wdVar.r(svb.x0(null, svb.ch, false));
    }

    public final void a(float f) {
        this.o0 = f;
        int i = f <= 0.0f ? 4 : 0;
        ata ataVar = this.F;
        ataVar.setAlpha(f);
        ataVar.setVisibility(i);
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
        alertDialog$Builder.a.J = svb.eh;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(svb.T(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = svb.ch;
        editTextBoldCursor.setTextColor(svb.x0(null, i, false));
        editTextBoldCursor.setHintTextColor(svb.x0(null, svb.dh, false));
        editTextBoldCursor.setCursorColor(svb.x0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(ul.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, ul.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, n0f.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String M0;
        int i3 = yt7.x2;
        byte b = 1;
        qe2 qe2Var = this.c;
        if (i == i3) {
            if (qe2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (qe2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                } else {
                    s();
                    return;
                }
            }
            return;
        }
        if (i == yt7.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == qe2Var.c) {
                s();
                return;
            }
            return;
        }
        if (i != yt7.O0) {
            if (i == yt7.E2 && VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == 6) {
            String str = (String) objArr[1];
            boolean W = se2.W(this.d);
            if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                M0 = fg6.M0(W ? 2131743046 : 2131742913, null);
            } else if ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                M0 = fg6.M0(W ? 2131743072 : 2131742964, null);
            } else {
                M0 = f10.k(new StringBuilder(fg6.M0(2131751063, null)), "\n", str);
            }
            AlertDialog$Builder c = c();
            wd wdVar = c.a;
            wdVar.S = fg6.M0(2131742900, null);
            wdVar.U = M0;
            c.j(fg6.M0(2131747506, null), null);
            c.i(new sx9(this, b));
            try {
                o(wdVar);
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
        ul.r(this.q0);
        byte b = 0;
        this.a0 = false;
        ul.r(this.Z);
        ul.r(this.M0);
        ul.r(this.N0);
        ul.r(this.O0);
        cy9 cy9Var = this.K0;
        if (cy9Var != null) {
            cy9Var.dismiss();
        }
        ox9 ox9Var = new ox9(this, b);
        gy9 gy9Var = this.f;
        hy9 hy9Var = gy9Var.P;
        hy9Var.H0 = true;
        hy9Var.u();
        if (hy9Var.T || gy9Var.getHeight() == 0) {
            gy9Var.animate().alpha(0.0f).setDuration(150L).withEndAction(ox9Var).start();
        } else {
            gy9Var.a(gy9Var.getHeight() - hy9Var.e0, 250L, ox9Var);
        }
    }

    public final void e() {
        this.K.a(false);
        this.r.i(null);
        this.J0 = true;
        ul.r(this.q0);
        this.a0 = false;
        ul.r(this.Z);
        ul.r(this.M0);
        ul.r(this.N0);
        ul.r(this.O0);
        if (Q0 == this) {
            Q0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        yt7.f(i).n(this, yt7.x2);
        yt7.f(i2).n(this, yt7.O0);
        yt7.f(i2).n(this, yt7.V);
        yt7.e().n(this, yt7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        ox9 ox9Var = this.L0;
        LaunchActivity launchActivity = this.a;
        launchActivity.a1.remove(ox9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        td5.p5 = false;
        yt7.e().k(yt7.G2, new Object[0]);
        af5.k(launchActivity);
    }

    public final void f() {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        if (this.d == null) {
            return;
        }
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        qh7 s1 = qh7.s1(i);
        String K = se2.K(this.d, false);
        if (se2.t0(this.d)) {
            String o = TextUtils.isEmpty(K) ? null : ez6.o(s1.P2, "/", K, new StringBuilder());
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            qe2 qe2Var = this.c;
            exportgroupcallinvite.call = qe2Var.h(qe2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new iq7(this, o, (byte) 18));
            return;
        }
        if (!TextUtils.isEmpty(K)) {
            i(ez6.o(s1.P2, "/", K, new StringBuilder()), true);
            return;
        }
        TLRPC.ChatFull N0 = s1.N0(this.d.id);
        if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
            i(N0.exported_invite.link, true);
            return;
        }
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.peer = qh7.l1(this.d);
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new iq7(this, N0, (byte) 19));
    }

    public final boolean g() {
        if (this.T) {
            return ul.Q1() || this.S == h();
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
            str2 = fg6.a0(null, null, se2.W(this.d) ? 2131743074 : 2131742966, str);
        } else {
            str2 = str;
        }
        cy9 cy9Var = new cy9(this, getContext(), str2, str);
        this.K0 = cy9Var;
        cy9Var.j2 = new cp8(this, (byte) 11);
        cy9Var.setOnDismissListener(new sx9(this, b));
        this.K0.show();
    }

    public final void j() {
        ox9 ox9Var = this.q0;
        ul.r(ox9Var);
        if (this.T && this.n0 && !this.J0) {
            ul.f3(ox9Var, 3000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(boolean z, boolean z2) {
        ul.r(this.q0);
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
                this.p0.setInterpolator(n63.f);
                this.p0.addUpdateListener(new qx9(this, b));
                this.p0.addListener(new by9(this, (byte) 2));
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
                this.Y.setInterpolator(n63.f);
                this.Y.addUpdateListener(new qx9(this, (byte) 2));
                this.Y.addListener(new by9(this, (byte) 0));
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
        ul.r(this.Z);
        if (!z) {
            l(false, z2);
        }
        gy9 gy9Var = this.f;
        gy9Var.i();
        this.K.a(false);
        ValueAnimator valueAnimator = this.V;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2 || gy9Var.getWidth() <= 0) {
            n(f);
        } else {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, f);
            this.V = ofFloat;
            ofFloat.setDuration(250L);
            this.V.setInterpolator(n63.f);
            this.V.addUpdateListener(new qx9(this, b));
            this.V.addListener(new by9(this, (byte) 1));
            this.V.start();
        }
        k(true, false);
        r();
        t();
    }

    public final void n(float f) {
        this.U = f;
        this.F.h0();
        lm0 lm0Var = (lm0) this.H.c;
        lm0Var.updateColors();
        lm0Var.invalidateSelf();
        lm0 lm0Var2 = (lm0) this.I.c;
        lm0Var2.updateColors();
        lm0Var2.invalidateSelf();
        u();
        a(this.o0);
        gy9 gy9Var = this.f;
        gy9Var.requestLayout();
        gy9Var.invalidate();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        jta jtaVar = this.K;
        if (jtaVar.I) {
            jtaVar.a(true);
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
        gy9 gy9Var = this.f;
        setContentView(gy9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = j21.a;
        attributes.flags = i | (-2147278464);
        ul.h2();
        ul.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        gy9Var.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        tbf.a(window);
        this.m0 = (this.a.getWindow().getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0;
        cp8 cp8Var = new cp8(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        xbf ebdVar = i3 >= 35 ? new ebd(window, cp8Var) : i3 >= 30 ? new cbd(window, cp8Var) : i3 >= 26 ? new bbd(window, cp8Var) : new abd(window, cp8Var);
        ebdVar.b();
        ebdVar.d();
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
            this.y0.addUpdateListener(new qx9(this, b));
            this.y0.start();
        }
        r();
    }

    public final void q() {
        if (this.J0) {
            return;
        }
        qe2 qe2Var = this.c;
        boolean z = qe2Var.w;
        c8 c8Var = this.P;
        if (!z) {
            c8Var.setSubtext(null);
        } else {
            c8Var.setSubtext(ul.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - qe2Var.b.record_start_date, false, false));
            ul.f3(this.O0, 1000L);
        }
    }

    public final void r() {
        boolean g = g();
        int i = g ? R.drawable.voice_minimize : R.drawable.voice_expand;
        String M0 = fg6.M0(!this.v0 ? 2131742986 : g ? 2131742954 : 2131742972, null);
        mi2 mi2Var = this.I;
        ((ImageView) mi2Var.b).setImageResource(i);
        ((TextView) mi2Var.d).setText(M0);
        mi2Var.setContentDescription(M0);
        boolean z = this.v0;
        ((ImageView) mi2Var.b).setEnabled(z);
        mi2Var.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void s() {
        String str;
        qh7 s1 = qh7.s1(this.b.a);
        qe2 qe2Var = this.c;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(qe2Var.c));
        if (M0 != null) {
            this.d = M0;
        }
        if (TextUtils.isEmpty(qe2Var.b.title)) {
            TLRPC.Chat chat = this.d;
            str = chat != null ? chat.title : "";
        } else {
            str = qe2Var.b.title;
        }
        ata ataVar = this.F;
        if (!TextUtils.equals(ataVar.getTitle(), str)) {
            ataVar.setTitle(str);
        }
        if (ataVar.getTitleTextView() != null && (ataVar.getTitleTextView().getRightDrawable() == null || this.w0 != qe2Var.w)) {
            this.w0 = qe2Var.w;
            ataVar.getTitleTextView().i(null);
            ataVar.getTitleTextView().i(this.L);
        }
        boolean z = false;
        ataVar.setSubtitle(fg6.G(qe2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = se2.w(14, this.d);
        boolean z2 = se2.t0(this.d) || se2.y(3, this.d);
        this.N.setVisibility(z2 ? 0 : 8);
        this.O.setVisibility(w ? 0 : 8);
        int i = w ? 0 : 8;
        c8 c8Var = this.P;
        c8Var.setVisibility(i);
        this.Q.setVisibility(w ? 0 : 8);
        this.M.setVisibility((w || z2) ? 0 : 8);
        c8Var.setText(fg6.M0(qe2Var.w ? 2131742917 : 2131742942, null));
        if (se2.t0(this.d) || (se2.N(this.d) && se2.w(3, this.d))) {
            z = true;
        }
        mi2 mi2Var = this.H;
        ((ImageView) mi2Var.b).setEnabled(z);
        mi2Var.setAlpha(z ? 1.0f : 0.5f);
        ul.r(this.O0);
        q();
        p();
    }

    @Override // android.app.Dialog
    public final void show() {
        gl8 gl8Var;
        super.show();
        k5 k5Var = this.b;
        yt7.f(k5Var.a).a(this, yt7.x2);
        yt7.f(k5Var.a).a(this, yt7.O0);
        yt7.f(k5Var.a).a(this, yt7.V);
        yt7.e().a(this, yt7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.a1.add(this.L0);
        my9 my9Var = my9.w;
        byte b = 0;
        if (my9Var != null && (gl8Var = my9Var.a) != null && gl8Var.g()) {
            my9 my9Var2 = my9.w;
            if (my9Var2.a != null) {
                el8 el8Var = my9Var2.e;
                my9Var2.e = null;
                my9Var2.b.a = null;
                my9Var2.a.a(new iy9(my9Var2, el8Var, b));
                ul.e3(new hl6((byte) 22));
            }
        }
        td5.p5 = true;
        yt7.e().k(yt7.G2, new Object[0]);
        af5.k(this.a);
        this.f.O = true;
        v();
        s();
        ul.f3(this.M0, 15000L);
        ul.f3(this.N0, 2000L);
    }

    public final void t() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        cp8 cp8Var = new cp8(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        xbf ebdVar = i >= 35 ? new ebd(window, cp8Var) : i >= 30 ? new cbd(window, cp8Var) : i >= 26 ? new bbd(window, cp8Var) : new abd(window, cp8Var);
        ebdVar.c(!this.T && this.m0 && this.f.g() > this.R.b / 2);
        if (!g() || this.n0) {
            ebdVar.e();
        } else {
            ebdVar.a();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        if (!this.J0 && !this.H0) {
            gy9 gy9Var = this.f;
            if (gy9Var.isShown() && gy9Var.getAlpha() >= 1.0f && gy9Var.getTranslationY() == 0.0f && (this.U >= 1.0f || gy9Var.g() <= 0)) {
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
