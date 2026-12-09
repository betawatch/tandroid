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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dz9 extends Dialog implements zu7, VoIPService.StateListener {
    public static dz9 Q0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final View E;
    public int E0;
    public final xta F;
    public long F0;
    public final LinearLayout G;
    public boolean G0;
    public final qi2 H;
    public boolean H0;
    public final qi2 I;
    public boolean I0;
    public final UndoView J;
    public boolean J0;
    public final gua K;
    public yy9 K0;
    public final j03 L;
    public final ky9 L0;
    public final eua M;
    public final ky9 M0;
    public final c8 N;
    public final ky9 N0;
    public final c8 O;
    public final ky9 O0;
    public final c8 P;
    public final sy9 P0;
    public final c8 Q;
    public yv5 R;
    public boolean S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public final ky9 Z;
    public final LaunchActivity a;
    public boolean a0;
    public final k5 b;
    public float b0;
    public final ue2 c;
    public float c0;
    public TLRPC.Chat d;
    public int d0;
    public final g83 e;
    public int e0;
    public final cz9 f;
    public int f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public float i0;
    public float j0;
    public ValueAnimator k0;
    public fya l0;
    public boolean m0;
    public final TextureView n;
    public boolean n0;
    public float o0;
    public ValueAnimator p0;
    public final ky9 q0;
    public final y35 r;
    public Surface r0;
    public final az9 s;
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
    public dz9(LaunchActivity launchActivity, k5 k5Var, ue2 ue2Var, TLRPC.Chat chat) {
        super(launchActivity, R.style.TransparentDialog);
        g83 g83Var = new g83();
        this.e = g83Var;
        y35 y35Var = new y35();
        this.r = y35Var;
        this.L = new j03(this);
        this.R = yv5.e;
        this.Z = new ky9(this, (byte) 6);
        this.h0 = bm.M(5.0f);
        this.n0 = true;
        this.o0 = 1.0f;
        this.q0 = new ky9(this, (byte) 7);
        this.F0 = -1L;
        this.L0 = new ky9(this, (byte) 1);
        this.M0 = new ky9(this, (byte) 2);
        this.N0 = new ky9(this, (byte) 3);
        this.O0 = new ky9(this, (byte) 4);
        this.P0 = new sy9(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = ue2Var;
        this.d = chat;
        ArrayList arrayList = ue2Var.f;
        final byte b = 0;
        if (!arrayList.isEmpty() && ((ve2) arrayList.get(0)).c > 0.0f) {
            this.t0 = ((ve2) arrayList.get(0)).c;
        }
        cz9 cz9Var = new cz9(this, launchActivity);
        this.f = cz9Var;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new ty9(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ly9
            public final /* synthetic */ dz9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                dz9 dz9Var = this.b;
                switch (b2) {
                    case 0:
                        ky9 ky9Var = dz9Var.Z;
                        if (!dz9Var.g()) {
                            if (!dz9Var.T) {
                                dz9Var.m(true, true);
                                break;
                            } else {
                                dz9Var.k(!dz9Var.n0, true);
                                break;
                            }
                        } else if (!dz9Var.a0) {
                            dz9Var.a0 = true;
                            bm.g3(ky9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            dz9Var.a0 = false;
                            bm.r(ky9Var);
                            dz9Var.l(!dz9Var.W, true);
                            break;
                        }
                    case 1:
                        dz9Var.j();
                        dz9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = dz9Var.a;
                        dz9Var.j();
                        if (dz9Var.v0) {
                            if (!dz9Var.g()) {
                                if (!bm.R1()) {
                                    if (dz9Var.S == dz9Var.h()) {
                                        dz9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(dz9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    dz9Var.m(true, true);
                                    break;
                                }
                            } else {
                                dz9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        dz9Var.j();
                        xe5.g1(dz9Var.getContext(), new ky9(dz9Var, (byte) 5), false, false);
                        break;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new uy9(this));
        frameLayout.addView(textureView, k1f.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(bm.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, k1f.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(vo2.o(-1, dv7.h3));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, k1f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        cz9Var.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{vo2.o(-16777216, dv7.h3), vo2.o(-16777216, dv7.m1), 0}));
        cz9Var.addView(view);
        View view2 = new View(launchActivity);
        this.E = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{vo2.o(-16777216, dv7.h3), vo2.o(-16777216, dv7.m1), 0}));
        cz9Var.addView(view2);
        xta xtaVar = new xta(launchActivity, g83Var);
        this.F = xtaVar;
        xtaVar.setOccupyStatusBar(false);
        xtaVar.setForceSkipTouches(true);
        xtaVar.setTitleColor(-1);
        xtaVar.setSubtitleColor(vo2.o(-1, dv7.I2));
        xtaVar.d0(-1, false);
        xtaVar.c0(vo2.o(-1, 42), false);
        xtaVar.setBackButtonImage(R.drawable.ic_ab_back);
        s45 s45Var = new s45();
        s45Var.a(-14933463);
        byte b2 = 12;
        s45 s45Var2 = s45Var;
        if (Build.VERSION.SDK_INT >= 31) {
            az9 az9Var = new az9(new qj9(cz9Var, b2));
            this.s = az9Var;
            s45Var2 = az9Var;
        }
        vy9 vy9Var = new vy9(s45Var2, s45Var2, s45Var2);
        y35Var.i(cz9Var);
        vy9Var.j = y35Var;
        vy9Var.k = true;
        ds dsVar = new ds(this, (byte) 6);
        wm0 wm0Var = new wm0(g83Var);
        byte b3 = 13;
        wm0Var.e = new qj9(dsVar, b3);
        wm0Var.d(0, 0);
        wm0Var.c(0, 0);
        wm0Var.b(0, 0);
        xtaVar.a0 = vy9Var;
        xtaVar.b0 = wm0Var;
        xtaVar.B();
        gua guaVar = new gua(launchActivity);
        this.K = guaVar;
        guaVar.setOnShownChanged(new jn0((byte) 25));
        xtaVar.setMenuOverlayProvider(new gh0(this, (byte) 6));
        dua E = xtaVar.E();
        E.a(1, R.drawable.msg_voice_pip).setContentDescription(kh6.M0(2131754803, null));
        boolean W = we2.W(chat);
        eua a = E.a(2, R.drawable.ic_ab_other);
        this.M = a;
        a.setContentDescription(kh6.M0(2131754834, null));
        this.N = a.e(9, R.drawable.msg_link, kh6.M0(2131742922, null));
        this.O = a.e(10, R.drawable.msg_edit, kh6.M0(W ? 2131743070 : 2131742969, null));
        this.P = a.e(11, R.drawable.msg_voice_unmuted, kh6.M0(2131742933, null));
        c8 e = a.e(12, R.drawable.msg_cancel, kh6.M0(W ? 2131743066 : 2131742965, null));
        this.Q = e;
        int w0 = nwb.w0(nwb.q7, g83Var);
        e.d(w0, w0);
        xtaVar.setActionBarMenuOnItemClick(new wy9(this));
        cz9Var.addView(xtaVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        ds dsVar2 = new ds(this, (byte) 6);
        wm0 wm0Var2 = new wm0(g83Var);
        wm0Var2.e = new qj9(dsVar2, b3);
        wm0Var2.d(0, 0);
        wm0Var2.c(0, 0);
        wm0Var2.b(0, 0);
        qi2 qi2Var = new qi2(launchActivity, R.drawable.msg_voiceshare, vy9Var, wm0Var2, kh6.M0(2131743022, null));
        this.H = qi2Var;
        final byte b4 = 1;
        qi2Var.setOnClickListener(new View.OnClickListener(this) { // from class: ly9
            public final /* synthetic */ dz9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                dz9 dz9Var = this.b;
                switch (b22) {
                    case 0:
                        ky9 ky9Var = dz9Var.Z;
                        if (!dz9Var.g()) {
                            if (!dz9Var.T) {
                                dz9Var.m(true, true);
                                break;
                            } else {
                                dz9Var.k(!dz9Var.n0, true);
                                break;
                            }
                        } else if (!dz9Var.a0) {
                            dz9Var.a0 = true;
                            bm.g3(ky9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            dz9Var.a0 = false;
                            bm.r(ky9Var);
                            dz9Var.l(!dz9Var.W, true);
                            break;
                        }
                    case 1:
                        dz9Var.j();
                        dz9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = dz9Var.a;
                        dz9Var.j();
                        if (dz9Var.v0) {
                            if (!dz9Var.g()) {
                                if (!bm.R1()) {
                                    if (dz9Var.S == dz9Var.h()) {
                                        dz9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(dz9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    dz9Var.m(true, true);
                                    break;
                                }
                            } else {
                                dz9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        dz9Var.j();
                        xe5.g1(dz9Var.getContext(), new ky9(dz9Var, (byte) 5), false, false);
                        break;
                }
            }
        });
        ds dsVar3 = new ds(this, (byte) 6);
        wm0 wm0Var3 = new wm0(g83Var);
        wm0Var3.e = new qj9(dsVar3, b3);
        wm0Var3.d(0, 0);
        wm0Var3.c(0, 0);
        wm0Var3.b(0, 0);
        qi2 qi2Var2 = new qi2(launchActivity, R.drawable.voice_expand, vy9Var, wm0Var3, kh6.M0(2131742963, null));
        this.I = qi2Var2;
        final byte b5 = 2;
        qi2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ly9
            public final /* synthetic */ dz9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                dz9 dz9Var = this.b;
                switch (b22) {
                    case 0:
                        ky9 ky9Var = dz9Var.Z;
                        if (!dz9Var.g()) {
                            if (!dz9Var.T) {
                                dz9Var.m(true, true);
                                break;
                            } else {
                                dz9Var.k(!dz9Var.n0, true);
                                break;
                            }
                        } else if (!dz9Var.a0) {
                            dz9Var.a0 = true;
                            bm.g3(ky9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            dz9Var.a0 = false;
                            bm.r(ky9Var);
                            dz9Var.l(!dz9Var.W, true);
                            break;
                        }
                    case 1:
                        dz9Var.j();
                        dz9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = dz9Var.a;
                        dz9Var.j();
                        if (dz9Var.v0) {
                            if (!dz9Var.g()) {
                                if (!bm.R1()) {
                                    if (dz9Var.S == dz9Var.h()) {
                                        dz9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(dz9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    dz9Var.m(true, true);
                                    break;
                                }
                            } else {
                                dz9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        dz9Var.j();
                        xe5.g1(dz9Var.getContext(), new ky9(dz9Var, (byte) 5), false, false);
                        break;
                }
            }
        });
        ny9 ny9Var = new ny9(vo2.o(vo2.k(nwb.x0(null, nwb.sh, false), -14933463), dv7.U2));
        wm0 wm0Var4 = new wm0(g83Var);
        wm0Var4.e = new qj9(ny9Var, b3);
        wm0Var4.d(0, 0);
        wm0Var4.c(0, 0);
        wm0Var4.b(0, 0);
        qi2 qi2Var3 = new qi2(launchActivity, R.drawable.msg_voiceclose, vy9Var, wm0Var4, kh6.M0(2131742949, null));
        final byte b6 = 3;
        qi2Var3.setOnClickListener(new View.OnClickListener(this) { // from class: ly9
            public final /* synthetic */ dz9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                dz9 dz9Var = this.b;
                switch (b22) {
                    case 0:
                        ky9 ky9Var = dz9Var.Z;
                        if (!dz9Var.g()) {
                            if (!dz9Var.T) {
                                dz9Var.m(true, true);
                                break;
                            } else {
                                dz9Var.k(!dz9Var.n0, true);
                                break;
                            }
                        } else if (!dz9Var.a0) {
                            dz9Var.a0 = true;
                            bm.g3(ky9Var, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            dz9Var.a0 = false;
                            bm.r(ky9Var);
                            dz9Var.l(!dz9Var.W, true);
                            break;
                        }
                    case 1:
                        dz9Var.j();
                        dz9Var.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = dz9Var.a;
                        dz9Var.j();
                        if (dz9Var.v0) {
                            if (!dz9Var.g()) {
                                if (!bm.R1()) {
                                    if (dz9Var.S == dz9Var.h()) {
                                        dz9Var.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(dz9Var.h() ? 6 : 1);
                                    break;
                                } else {
                                    dz9Var.m(true, true);
                                    break;
                                }
                            } else {
                                dz9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        dz9Var.j();
                        xe5.g1(dz9Var.getContext(), new ky9(dz9Var, (byte) 5), false, false);
                        break;
                }
            }
        });
        linearLayout.addView(qi2Var, k1f.o(dv7.o1, 92));
        linearLayout.addView(qi2Var2, k1f.o(dv7.o1, 92));
        linearLayout.addView(qi2Var3, k1f.o(dv7.o1, 92));
        cz9Var.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.J = undoView;
        cz9Var.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        cz9Var.addView(guaVar, new FrameLayout.LayoutParams(-1, -1));
        qy9 qy9Var = new qy9(this);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(cz9Var, qy9Var);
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
        deVar.k(nwb.x0(null, nwb.jh, false));
        deVar.show();
        deVar.p(nwb.x0(null, nwb.ch, false));
    }

    public final void a(float f) {
        this.o0 = f;
        int i = f <= 0.0f ? 4 : 0;
        xta xtaVar = this.F;
        xtaVar.setAlpha(f);
        xtaVar.setVisibility(i);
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
        alertDialog$Builder.a.J = nwb.eh;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(nwb.T(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = nwb.ch;
        editTextBoldCursor.setTextColor(nwb.x0(null, i, false));
        editTextBoldCursor.setHintTextColor(nwb.x0(null, nwb.dh, false));
        editTextBoldCursor.setCursorColor(nwb.x0(null, i, false));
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
        linearLayout.addView(editTextBoldCursor, k1f.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String M0;
        int i3 = dv7.x2;
        byte b = 1;
        ue2 ue2Var = this.c;
        if (i == i3) {
            if (ue2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (ue2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                } else {
                    s();
                    return;
                }
            }
            return;
        }
        if (i == dv7.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == ue2Var.c) {
                s();
                return;
            }
            return;
        }
        if (i != dv7.O0) {
            if (i == dv7.E2 && VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == 6) {
            String str = (String) objArr[1];
            boolean W = we2.W(this.d);
            if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                M0 = kh6.M0(W ? 2131743037 : 2131742904, null);
            } else if ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                M0 = kh6.M0(W ? 2131743063 : 2131742955, null);
            } else {
                M0 = k10.k(new StringBuilder(kh6.M0(2131751063, null)), "\n", str);
            }
            AlertDialog$Builder c = c();
            de deVar = c.a;
            deVar.S = kh6.M0(2131742891, null);
            deVar.U = M0;
            c.j(kh6.M0(2131747497, null), null);
            c.i(new oy9(this, b));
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
        yy9 yy9Var = this.K0;
        if (yy9Var != null) {
            yy9Var.dismiss();
        }
        ky9 ky9Var = new ky9(this, b);
        cz9 cz9Var = this.f;
        dz9 dz9Var = cz9Var.P;
        dz9Var.H0 = true;
        dz9Var.u();
        if (dz9Var.T || cz9Var.getHeight() == 0) {
            cz9Var.animate().alpha(0.0f).setDuration(150L).withEndAction(ky9Var).start();
        } else {
            cz9Var.a(cz9Var.getHeight() - dz9Var.e0, 250L, ky9Var);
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
        dv7.f(i).n(this, dv7.x2);
        dv7.f(i2).n(this, dv7.O0);
        dv7.f(i2).n(this, dv7.V);
        dv7.e().n(this, dv7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        ky9 ky9Var = this.L0;
        LaunchActivity launchActivity = this.a;
        launchActivity.a1.remove(ky9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        xe5.p5 = false;
        dv7.e().k(dv7.G2, new Object[0]);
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
        xi7 s1 = xi7.s1(i);
        String K = we2.K(this.d, false);
        if (we2.t0(this.d)) {
            String o = TextUtils.isEmpty(K) ? null : j07.o(s1.P2, "/", K, new StringBuilder());
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            ue2 ue2Var = this.c;
            exportgroupcallinvite.call = ue2Var.h(ue2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new qr7(this, o, (byte) 18));
            return;
        }
        if (!TextUtils.isEmpty(K)) {
            i(j07.o(s1.P2, "/", K, new StringBuilder()), true);
            return;
        }
        TLRPC.ChatFull N0 = s1.N0(this.d.id);
        if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
            i(N0.exported_invite.link, true);
            return;
        }
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.peer = xi7.l1(this.d);
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new qr7(this, N0, (byte) 19));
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
            str2 = kh6.a0(null, null, we2.W(this.d) ? 2131743065 : 2131742957, str);
        } else {
            str2 = str;
        }
        yy9 yy9Var = new yy9(this, getContext(), str2, str);
        this.K0 = yy9Var;
        yy9Var.j2 = new sm9((Object) this, (byte) 4);
        yy9Var.setOnDismissListener(new oy9(this, b));
        this.K0.show();
    }

    public final void j() {
        ky9 ky9Var = this.q0;
        bm.r(ky9Var);
        if (this.T && this.n0 && !this.J0) {
            bm.g3(ky9Var, 3000L);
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
                this.p0.setInterpolator(t63.f);
                this.p0.addUpdateListener(new my9(this, b));
                this.p0.addListener(new xy9(this, (byte) 2));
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
                this.Y.setInterpolator(t63.f);
                this.Y.addUpdateListener(new my9(this, (byte) 2));
                this.Y.addListener(new xy9(this, (byte) 0));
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
        cz9 cz9Var = this.f;
        cz9Var.i();
        this.K.a(false);
        ValueAnimator valueAnimator = this.V;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2 || cz9Var.getWidth() <= 0) {
            n(f);
        } else {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, f);
            this.V = ofFloat;
            ofFloat.setDuration(250L);
            this.V.setInterpolator(t63.f);
            this.V.addUpdateListener(new my9(this, b));
            this.V.addListener(new xy9(this, (byte) 1));
            this.V.start();
        }
        k(true, false);
        r();
        t();
    }

    public final void n(float f) {
        this.U = f;
        this.F.h0();
        qm0 qm0Var = (qm0) this.H.c;
        qm0Var.updateColors();
        qm0Var.invalidateSelf();
        qm0 qm0Var2 = (qm0) this.I.c;
        qm0Var2.updateColors();
        qm0Var2.invalidateSelf();
        u();
        a(this.o0);
        cz9 cz9Var = this.f;
        cz9Var.requestLayout();
        cz9Var.invalidate();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        gua guaVar = this.K;
        if (guaVar.I) {
            guaVar.a(true);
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
        cz9 cz9Var = this.f;
        setContentView(cz9Var, layoutParams);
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
        cz9Var.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        ncf.a(window);
        this.m0 = (this.a.getWindow().getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0;
        sm9 sm9Var = new sm9(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        scf wbdVar = i3 >= 35 ? new wbd(window, sm9Var) : i3 >= 30 ? new vbd(window, sm9Var) : i3 >= 26 ? new ubd(window, sm9Var) : new tbd(window, sm9Var);
        wbdVar.d();
        wbdVar.f();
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
            this.y0.addUpdateListener(new my9(this, b));
            this.y0.start();
        }
        r();
    }

    public final void q() {
        if (this.J0) {
            return;
        }
        ue2 ue2Var = this.c;
        boolean z = ue2Var.w;
        c8 c8Var = this.P;
        if (!z) {
            c8Var.setSubtext(null);
        } else {
            c8Var.setSubtext(bm.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - ue2Var.b.record_start_date, false, false));
            bm.g3(this.O0, 1000L);
        }
    }

    public final void r() {
        boolean g = g();
        int i = g ? R.drawable.voice_minimize : R.drawable.voice_expand;
        String M0 = kh6.M0(!this.v0 ? 2131742977 : g ? 2131742945 : 2131742963, null);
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
        xi7 s1 = xi7.s1(this.b.a);
        ue2 ue2Var = this.c;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(ue2Var.c));
        if (M0 != null) {
            this.d = M0;
        }
        if (TextUtils.isEmpty(ue2Var.b.title)) {
            TLRPC.Chat chat = this.d;
            str = chat != null ? chat.title : "";
        } else {
            str = ue2Var.b.title;
        }
        xta xtaVar = this.F;
        if (!TextUtils.equals(xtaVar.getTitle(), str)) {
            xtaVar.setTitle(str);
        }
        if (xtaVar.getTitleTextView() != null && (xtaVar.getTitleTextView().getRightDrawable() == null || this.w0 != ue2Var.w)) {
            this.w0 = ue2Var.w;
            xtaVar.getTitleTextView().i(null);
            xtaVar.getTitleTextView().i(this.L);
        }
        boolean z = false;
        xtaVar.setSubtitle(kh6.G(ue2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = we2.w(14, this.d);
        boolean z2 = we2.t0(this.d) || we2.y(3, this.d);
        this.N.setVisibility(z2 ? 0 : 8);
        this.O.setVisibility(w ? 0 : 8);
        int i = w ? 0 : 8;
        c8 c8Var = this.P;
        c8Var.setVisibility(i);
        this.Q.setVisibility(w ? 0 : 8);
        this.M.setVisibility((w || z2) ? 0 : 8);
        c8Var.setText(kh6.M0(ue2Var.w ? 2131742908 : 2131742933, null));
        if (we2.t0(this.d) || (we2.N(this.d) && we2.w(3, this.d))) {
            z = true;
        }
        qi2 qi2Var = this.H;
        ((ImageView) qi2Var.b).setEnabled(z);
        qi2Var.setAlpha(z ? 1.0f : 0.5f);
        bm.r(this.O0);
        q();
        p();
    }

    @Override // android.app.Dialog
    public final void show() {
        nm8 nm8Var;
        super.show();
        k5 k5Var = this.b;
        dv7.f(k5Var.a).a(this, dv7.x2);
        dv7.f(k5Var.a).a(this, dv7.O0);
        dv7.f(k5Var.a).a(this, dv7.V);
        dv7.e().a(this, dv7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.a1.add(this.L0);
        hz9 hz9Var = hz9.w;
        byte b = 1;
        if (hz9Var != null && (nm8Var = hz9Var.a) != null && nm8Var.g()) {
            hz9 hz9Var2 = hz9.w;
            if (hz9Var2.a != null) {
                lm8 lm8Var = hz9Var2.e;
                hz9Var2.e = null;
                hz9Var2.b.a = null;
                hz9Var2.a.a(new jp9(hz9Var2, lm8Var, b));
                bm.f3(new lm6((byte) 23));
            }
        }
        xe5.p5 = true;
        dv7.e().k(dv7.G2, new Object[0]);
        fg5.k(this.a);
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
        sm9 sm9Var = new sm9(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        scf wbdVar = i >= 35 ? new wbd(window, sm9Var) : i >= 30 ? new vbd(window, sm9Var) : i >= 26 ? new ubd(window, sm9Var) : new tbd(window, sm9Var);
        wbdVar.e(!this.T && this.m0 && this.f.g() > this.R.b / 2);
        if (!g() || this.n0) {
            wbdVar.g();
        } else {
            wbdVar.a();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        if (!this.J0 && !this.H0) {
            cz9 cz9Var = this.f;
            if (cz9Var.isShown() && cz9Var.getAlpha() >= 1.0f && cz9Var.getTranslationY() == 0.0f && (this.U >= 1.0f || cz9Var.g() <= 0)) {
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
