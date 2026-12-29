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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d1a extends Dialog implements ax7, VoIPService.StateListener {
    public static d1a T0;
    public float A0;
    public ValueAnimator B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public final View H;
    public int H0;
    public final gva I;
    public long I0;
    public final LinearLayout J;
    public boolean J0;
    public final ni2 K;
    public boolean K0;
    public final ni2 L;
    public boolean L0;
    public final UndoView M;
    public boolean M0;
    public final pva N;
    public y0a N0;
    public final zz2 O;
    public final n0a O0;
    public final nva P;
    public final n0a P0;
    public final a8 Q;
    public final n0a Q0;
    public final a8 R;
    public final n0a R0;
    public final a8 S;
    public final v0a S0;
    public final a8 T;
    public ex5 U;
    public boolean V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public boolean Z;
    public final LaunchActivity a;
    public float a0;
    public final j5 b;
    public ValueAnimator b0;
    public final oe2 c;
    public final n0a c0;
    public bxb d;
    public boolean d0;
    public final y73 e;
    public float e0;
    public final c1a f;
    public float f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public float l0;
    public float m0;
    public final TextureView n;
    public ValueAnimator n0;
    public sza o0;
    public boolean p0;
    public boolean q0;
    public final d65 r;
    public float r0;
    public final a1a s;
    public ValueAnimator s0;
    public final n0a t0;
    public Surface u0;
    public boolean v0;
    public final RadialProgressView w;
    public float w0;
    public final TextView x;
    public boolean x0;
    public final View y;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public d1a(LaunchActivity launchActivity, j5 j5Var, oe2 oe2Var, bxb bxbVar) {
        super(launchActivity, R.style.TransparentDialog);
        y73 y73Var = new y73();
        this.e = y73Var;
        d65 d65Var = new d65();
        this.r = d65Var;
        this.O = new zz2(this);
        this.U = ex5.e;
        this.c0 = new n0a(this, (byte) 2);
        this.k0 = nm.M(5.0f);
        boolean z = true;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        this.q0 = true;
        this.r0 = 1.0f;
        this.t0 = new n0a(this, (byte) 4);
        this.I0 = -1L;
        this.O0 = new n0a(this, (byte) 5);
        this.P0 = new n0a(this, (byte) 6);
        this.Q0 = new n0a(this, (byte) 7);
        this.R0 = new n0a(this, true ? 1 : 0);
        this.S0 = new v0a(this);
        this.a = launchActivity;
        this.b = j5Var;
        this.c = oe2Var;
        this.d = bxbVar;
        ArrayList arrayList = oe2Var.f;
        final byte b = 0;
        if (!arrayList.isEmpty() && ((pe2) arrayList.get(0)).c > 0.0f) {
            this.w0 = ((pe2) arrayList.get(0)).c;
        }
        c1a c1aVar = new c1a(this, launchActivity);
        this.f = c1aVar;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new cn0(this, (byte) 9));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: o0a
            public final /* synthetic */ d1a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                d1a d1aVar = this.b;
                switch (b2) {
                    case 0:
                        n0a n0aVar = d1aVar.c0;
                        if (!d1aVar.g()) {
                            if (!d1aVar.W) {
                                d1aVar.m(true, true);
                                break;
                            } else {
                                d1aVar.k(!d1aVar.q0, true);
                                break;
                            }
                        } else if (!d1aVar.d0) {
                            d1aVar.d0 = true;
                            nm.i3(n0aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            d1aVar.d0 = false;
                            nm.r(n0aVar);
                            d1aVar.l(!d1aVar.Z, true);
                            break;
                        }
                    case 1:
                        d1aVar.j();
                        d1aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = d1aVar.a;
                        d1aVar.j();
                        if (d1aVar.y0) {
                            if (!d1aVar.g()) {
                                if (!nm.S1()) {
                                    if (d1aVar.V == d1aVar.h()) {
                                        d1aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(d1aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    d1aVar.m(true, true);
                                    break;
                                }
                            } else {
                                d1aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        d1aVar.j();
                        og5.h1(d1aVar.getContext(), new n0a(d1aVar, (byte) 3), false, false);
                        break;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new zy5(this, (byte) 3));
        frameLayout.addView(textureView, euh.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(nm.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, euh.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(so2.p(-1, ex7.h3));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, euh.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        c1aVar.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{so2.p(-16777216, ex7.h3), so2.p(-16777216, ex7.m1), 0}));
        c1aVar.addView(view);
        View view2 = new View(launchActivity);
        this.H = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{so2.p(-16777216, ex7.h3), so2.p(-16777216, ex7.m1), 0}));
        c1aVar.addView(view2);
        gva gvaVar = new gva(launchActivity, y73Var);
        this.I = gvaVar;
        gvaVar.setOccupyStatusBar(false);
        gvaVar.setForceSkipTouches(true);
        gvaVar.setTitleColor(-1);
        gvaVar.setSubtitleColor(so2.p(-1, ex7.I2));
        gvaVar.e0(-1, false);
        gvaVar.d0(so2.p(-1, 42), false);
        gvaVar.setBackButtonImage(R.drawable.ic_ab_back);
        a75 a75Var = new a75();
        a75Var.a(-14933463);
        a75 a75Var2 = a75Var;
        if (Build.VERSION.SDK_INT >= 31) {
            a1a a1aVar = new a1a(new o79((Object) c1aVar, (byte) 19));
            this.s = a1aVar;
            a75Var2 = a1aVar;
        }
        w0a w0aVar = new w0a(a75Var2, a75Var2, a75Var2);
        d65Var.i(c1aVar);
        w0aVar.j = d65Var;
        w0aVar.k = true;
        a09 a09Var = new a09(this, z4 ? 1 : 0);
        nn0 nn0Var = new nn0(y73Var);
        byte b2 = 20;
        nn0Var.e = new o79(a09Var, b2);
        nn0Var.f(0, 0);
        nn0Var.e(0, 0);
        nn0Var.d(0, 0);
        gvaVar.d0 = w0aVar;
        gvaVar.e0 = nn0Var;
        gvaVar.C();
        pva pvaVar = new pva(launchActivity);
        this.N = pvaVar;
        pvaVar.setOnShownChanged(new ao0((byte) 25));
        gvaVar.setMenuOverlayProvider(new wh0(this, (byte) 6));
        mva E = gvaVar.E();
        E.a(1, R.drawable.msg_voice_pip).setContentDescription(fj6.M0(2131754803, null));
        boolean W = qe2.W(bxbVar);
        nva a = E.a(2, R.drawable.ic_ab_other);
        this.P = a;
        a.setContentDescription(fj6.M0(2131754834, null));
        this.Q = a.e(9, R.drawable.msg_link, fj6.M0(2131742747, null));
        this.R = a.e(10, R.drawable.msg_edit, fj6.M0(W ? 2131742895 : 2131742794, null));
        this.S = a.e(11, R.drawable.msg_voice_unmuted, fj6.M0(2131742758, null));
        a8 e = a.e(12, R.drawable.msg_cancel, fj6.M0(W ? 2131742891 : 2131742790, null));
        this.T = e;
        int u0 = yle.u0(yle.k7, y73Var);
        e.d(u0, u0);
        gvaVar.setActionBarMenuOnItemClick(new sv8(this, (byte) 14));
        c1aVar.addView(gvaVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.J = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        a09 a09Var2 = new a09(this, z3 ? 1 : 0);
        nn0 nn0Var2 = new nn0(y73Var);
        nn0Var2.e = new o79(a09Var2, b2);
        nn0Var2.f(0, 0);
        nn0Var2.e(0, 0);
        nn0Var2.d(0, 0);
        ni2 ni2Var = new ni2(launchActivity, R.drawable.msg_voiceshare, w0aVar, nn0Var2, fj6.M0(2131742847, null));
        this.K = ni2Var;
        final boolean z5 = z2 ? 1 : 0;
        ni2Var.setOnClickListener(new View.OnClickListener(this) { // from class: o0a
            public final /* synthetic */ d1a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = z5;
                d1a d1aVar = this.b;
                switch (b22) {
                    case 0:
                        n0a n0aVar = d1aVar.c0;
                        if (!d1aVar.g()) {
                            if (!d1aVar.W) {
                                d1aVar.m(true, true);
                                break;
                            } else {
                                d1aVar.k(!d1aVar.q0, true);
                                break;
                            }
                        } else if (!d1aVar.d0) {
                            d1aVar.d0 = true;
                            nm.i3(n0aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            d1aVar.d0 = false;
                            nm.r(n0aVar);
                            d1aVar.l(!d1aVar.Z, true);
                            break;
                        }
                    case 1:
                        d1aVar.j();
                        d1aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = d1aVar.a;
                        d1aVar.j();
                        if (d1aVar.y0) {
                            if (!d1aVar.g()) {
                                if (!nm.S1()) {
                                    if (d1aVar.V == d1aVar.h()) {
                                        d1aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(d1aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    d1aVar.m(true, true);
                                    break;
                                }
                            } else {
                                d1aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        d1aVar.j();
                        og5.h1(d1aVar.getContext(), new n0a(d1aVar, (byte) 3), false, false);
                        break;
                }
            }
        });
        a09 a09Var3 = new a09(this, z ? 1 : 0);
        nn0 nn0Var3 = new nn0(y73Var);
        nn0Var3.e = new o79(a09Var3, b2);
        nn0Var3.f(0, 0);
        nn0Var3.e(0, 0);
        nn0Var3.d(0, 0);
        ni2 ni2Var2 = new ni2(launchActivity, R.drawable.voice_expand, w0aVar, nn0Var3, fj6.M0(2131742788, null));
        this.L = ni2Var2;
        final byte b3 = 2;
        ni2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: o0a
            public final /* synthetic */ d1a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                d1a d1aVar = this.b;
                switch (b22) {
                    case 0:
                        n0a n0aVar = d1aVar.c0;
                        if (!d1aVar.g()) {
                            if (!d1aVar.W) {
                                d1aVar.m(true, true);
                                break;
                            } else {
                                d1aVar.k(!d1aVar.q0, true);
                                break;
                            }
                        } else if (!d1aVar.d0) {
                            d1aVar.d0 = true;
                            nm.i3(n0aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            d1aVar.d0 = false;
                            nm.r(n0aVar);
                            d1aVar.l(!d1aVar.Z, true);
                            break;
                        }
                    case 1:
                        d1aVar.j();
                        d1aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = d1aVar.a;
                        d1aVar.j();
                        if (d1aVar.y0) {
                            if (!d1aVar.g()) {
                                if (!nm.S1()) {
                                    if (d1aVar.V == d1aVar.h()) {
                                        d1aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(d1aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    d1aVar.m(true, true);
                                    break;
                                }
                            } else {
                                d1aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        d1aVar.j();
                        og5.h1(d1aVar.getContext(), new n0a(d1aVar, (byte) 3), false, false);
                        break;
                }
            }
        });
        r0a r0aVar = new r0a(so2.p(so2.l(yle.v0(null, yle.mh, false), -14933463), ex7.U2));
        nn0 nn0Var4 = new nn0(y73Var);
        nn0Var4.e = new o79(r0aVar, b2);
        nn0Var4.f(0, 0);
        nn0Var4.e(0, 0);
        nn0Var4.d(0, 0);
        ni2 ni2Var3 = new ni2(launchActivity, R.drawable.msg_voiceclose, w0aVar, nn0Var4, fj6.M0(2131742774, null));
        final byte b4 = 3;
        ni2Var3.setOnClickListener(new View.OnClickListener(this) { // from class: o0a
            public final /* synthetic */ d1a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                d1a d1aVar = this.b;
                switch (b22) {
                    case 0:
                        n0a n0aVar = d1aVar.c0;
                        if (!d1aVar.g()) {
                            if (!d1aVar.W) {
                                d1aVar.m(true, true);
                                break;
                            } else {
                                d1aVar.k(!d1aVar.q0, true);
                                break;
                            }
                        } else if (!d1aVar.d0) {
                            d1aVar.d0 = true;
                            nm.i3(n0aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            d1aVar.d0 = false;
                            nm.r(n0aVar);
                            d1aVar.l(!d1aVar.Z, true);
                            break;
                        }
                    case 1:
                        d1aVar.j();
                        d1aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = d1aVar.a;
                        d1aVar.j();
                        if (d1aVar.y0) {
                            if (!d1aVar.g()) {
                                if (!nm.S1()) {
                                    if (d1aVar.V == d1aVar.h()) {
                                        d1aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(d1aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    d1aVar.m(true, true);
                                    break;
                                }
                            } else {
                                d1aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        d1aVar.j();
                        og5.h1(d1aVar.getContext(), new n0a(d1aVar, (byte) 3), false, false);
                        break;
                }
            }
        });
        linearLayout.addView(ni2Var, euh.o(ex7.o1, 92));
        linearLayout.addView(ni2Var2, euh.o(ex7.o1, 92));
        linearLayout.addView(ni2Var3, euh.o(ex7.o1, 92));
        c1aVar.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.M = undoView;
        c1aVar.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        c1aVar.addView(pvaVar, new FrameLayout.LayoutParams(-1, -1));
        t0a t0aVar = new t0a(this);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(c1aVar, t0aVar);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z6 = sharedInstance != null && sharedInstance.getCallState() == 3;
        this.y0 = z6;
        this.A0 = z6 ? 1.0f : 0.0f;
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

    public static void o(ze zeVar) {
        zeVar.k(yle.v0(null, yle.dh, false));
        zeVar.show();
        zeVar.p(yle.v0(null, yle.Wg, false));
    }

    public final void a(float f) {
        this.r0 = f;
        int i = f <= 0.0f ? 4 : 0;
        gva gvaVar = this.I;
        gvaVar.setAlpha(f);
        gvaVar.setVisibility(i);
        LinearLayout linearLayout = this.J;
        linearLayout.setAlpha(f);
        linearLayout.setVisibility(i);
        float f2 = f * this.X;
        View view = this.y;
        view.setAlpha(f2);
        View view2 = this.H;
        view2.setAlpha(f2);
        view.setVisibility(f2 <= 0.0f ? 4 : 0);
        view2.setVisibility(f2 <= 0.0f ? 4 : 0);
    }

    public final AlertDialog$Builder c() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.e, getContext());
        alertDialog$Builder.a.M = yle.Yg;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(yle.R(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = yle.Wg;
        editTextBoldCursor.setTextColor(yle.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(yle.v0(null, yle.Xg, false));
        editTextBoldCursor.setCursorColor(yle.v0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, nm.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, euh.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String M0;
        int i3 = ex7.x2;
        oe2 oe2Var = this.c;
        if (i == i3) {
            if (oe2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (oe2Var.b instanceof b4c) {
                    dismiss();
                    return;
                } else {
                    s();
                    return;
                }
            }
            return;
        }
        byte b = 0;
        if (i == ex7.V) {
            if (((dxb) objArr[0]).id == oe2Var.c) {
                s();
                return;
            }
            return;
        }
        if (i != ex7.O0) {
            if (i == ex7.E2 && VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == 6) {
            String str = (String) objArr[1];
            boolean W = qe2.W(this.d);
            if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                M0 = fj6.M0(W ? 2131742862 : 2131742729, null);
            } else if ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                M0 = fj6.M0(W ? 2131742888 : 2131742780, null);
            } else {
                M0 = h50.k(new StringBuilder(fj6.M0(2131751028, null)), "\n", str);
            }
            AlertDialog$Builder c = c();
            ze zeVar = c.a;
            zeVar.V = fj6.M0(2131742716, null);
            zeVar.X = M0;
            c.j(fj6.M0(2131747363, null), null);
            c.i(new q0a(this, b));
            try {
                o(zeVar);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.M0) {
            return;
        }
        this.M0 = true;
        nm.r(this.t0);
        byte b = 0;
        this.d0 = false;
        nm.r(this.c0);
        nm.r(this.P0);
        nm.r(this.Q0);
        nm.r(this.R0);
        y0a y0aVar = this.N0;
        if (y0aVar != null) {
            y0aVar.dismiss();
        }
        n0a n0aVar = new n0a(this, b);
        c1a c1aVar = this.f;
        d1a d1aVar = c1aVar.S;
        d1aVar.K0 = true;
        d1aVar.u();
        if (d1aVar.W || c1aVar.getHeight() == 0) {
            c1aVar.animate().alpha(0.0f).setDuration(150L).withEndAction(n0aVar).start();
        } else {
            c1aVar.a(c1aVar.getHeight() - d1aVar.h0, 250L, n0aVar);
        }
    }

    public final void e() {
        this.N.a(false);
        this.r.i(null);
        this.M0 = true;
        nm.r(this.t0);
        this.d0 = false;
        nm.r(this.c0);
        nm.r(this.P0);
        nm.r(this.Q0);
        nm.r(this.R0);
        if (T0 == this) {
            T0 = null;
        }
        v();
        j5 j5Var = this.b;
        int i = j5Var.a;
        int i2 = j5Var.a;
        ex7.f(i).n(this, ex7.x2);
        ex7.f(i2).n(this, ex7.O0);
        ex7.f(i2).n(this, ex7.V);
        ex7.e().n(this, ex7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        n0a n0aVar = this.O0;
        LaunchActivity launchActivity = this.a;
        launchActivity.d1.remove(n0aVar);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        og5.s5 = false;
        ex7.e().k(ex7.G2, new Object[0]);
        th5.k(launchActivity);
    }

    public final void f() {
        o2c o2cVar;
        if (this.d == null) {
            return;
        }
        j5 j5Var = this.b;
        int i = j5Var.a;
        int i2 = j5Var.a;
        mk7 w1 = mk7.w1(i);
        String K = qe2.K(this.d, false);
        if (qe2.t0(this.d)) {
            String q = TextUtils.isEmpty(K) ? null : zt6.q(w1.S2, "/", K, new StringBuilder());
            uae uaeVar = new uae();
            oe2 oe2Var = this.c;
            uaeVar.call = oe2Var.h(oe2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(uaeVar, new se7(this, q, (byte) 20));
            return;
        }
        if (!TextUtils.isEmpty(K)) {
            i(zt6.q(w1.S2, "/", K, new StringBuilder()), true);
            return;
        }
        dxb P0 = w1.P0(this.d.id);
        if (P0 != null && (o2cVar = P0.exported_invite) != null && !TextUtils.isEmpty(o2cVar.link)) {
            i(P0.exported_invite.link, true);
            return;
        }
        zzd zzdVar = new zzd();
        zzdVar.peer = mk7.o1(this.d);
        ConnectionsManager.getInstance(i2).sendRequest(zzdVar, new se7(this, P0, (byte) 21));
    }

    public final boolean g() {
        if (this.W) {
            return nm.S1() || this.V == h();
        }
        return false;
    }

    public final boolean h() {
        float f = this.w0;
        if (f <= 0.0f) {
            f = 1.7777778f;
        }
        return f >= 1.0f;
    }

    public final void i(String str, boolean z) {
        String str2;
        if (this.M0 || TextUtils.isEmpty(str) || this.N0 != null) {
            return;
        }
        byte b = 1;
        if (z) {
            str2 = fj6.a0(null, null, qe2.W(this.d) ? 2131742890 : 2131742782, str);
        } else {
            str2 = str;
        }
        y0a y0aVar = new y0a(this, getContext(), str2, str);
        this.N0 = y0aVar;
        y0aVar.m2 = new hj8((Object) this, (byte) 12);
        y0aVar.setOnDismissListener(new q0a(this, b));
        this.N0.show();
    }

    public final void j() {
        n0a n0aVar = this.t0;
        nm.r(n0aVar);
        if (this.W && this.q0 && !this.M0) {
            nm.i3(n0aVar, 3000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(boolean z, boolean z2) {
        nm.r(this.t0);
        if (!this.W) {
            z = true;
        }
        if (this.q0 != z) {
            this.q0 = z;
            if (!z) {
                this.N.a(false);
            }
            t();
        }
        ValueAnimator valueAnimator = this.s0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.s0 = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (z2) {
            float f2 = this.r0;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.s0 = ofFloat;
                ofFloat.setDuration(200L);
                this.s0.setInterpolator(i63.f);
                this.s0.addUpdateListener(new p0a(this, (byte) 2));
                this.s0.addListener(new x0a(this, (byte) 2));
                this.s0.start();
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
        this.Z = z;
        ValueAnimator valueAnimator = this.b0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b0 = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (z2) {
            float f2 = this.a0;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.b0 = ofFloat;
                ofFloat.setDuration(250L);
                this.b0.setInterpolator(i63.f);
                this.b0.addUpdateListener(new p0a(this, (byte) 3));
                this.b0.addListener(new x0a(this, (byte) 0));
                this.b0.start();
                return;
            }
        }
        if (this.a0 != f) {
            this.a0 = f;
            this.f.requestLayout();
        }
    }

    public final void m(boolean z, boolean z2) {
        if (this.W == z) {
            return;
        }
        this.W = z;
        byte b = 0;
        this.d0 = false;
        nm.r(this.c0);
        if (!z) {
            l(false, z2);
        }
        c1a c1aVar = this.f;
        c1aVar.i();
        this.N.a(false);
        ValueAnimator valueAnimator = this.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Y = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2 || c1aVar.getWidth() <= 0) {
            n(f);
        } else {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X, f);
            this.Y = ofFloat;
            ofFloat.setDuration(250L);
            this.Y.setInterpolator(i63.f);
            this.Y.addUpdateListener(new p0a(this, b));
            this.Y.addListener(new x0a(this, (byte) 1));
            this.Y.start();
        }
        k(true, false);
        r();
        t();
    }

    public final void n(float f) {
        this.X = f;
        this.I.i0();
        in0 in0Var = (in0) this.K.c;
        in0Var.updateColors();
        in0Var.invalidateSelf();
        in0 in0Var2 = (in0) this.L.c;
        in0Var2.updateColors();
        in0Var2.invalidateSelf();
        u();
        a(this.r0);
        c1a c1aVar = this.f;
        c1aVar.requestLayout();
        c1aVar.invalidate();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        pva pvaVar = this.N;
        if (pvaVar.L) {
            pvaVar.a(true);
        } else if (!this.W) {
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
        c1a c1aVar = this.f;
        setContentView(c1aVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = z21.a;
        attributes.flags = i | (-2147278464);
        nm.j2();
        nm.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        c1aVar.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        h6i.a(window);
        this.p0 = (this.a.getWindow().getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0;
        v87 v87Var = new v87(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        k6i f4gVar = i3 >= 35 ? new f4g(window, v87Var) : i3 >= 30 ? new e4g(window, v87Var) : i3 >= 26 ? new d4g(window, v87Var) : new c4g(window, v87Var);
        f4gVar.d();
        f4gVar.f();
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
        byte b = 1;
        boolean z = this.x0 || (sharedInstance != null && sharedInstance.getCallState() == 3);
        if (this.y0 != z) {
            this.y0 = z;
            ValueAnimator valueAnimator = this.B0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.A0, z ? 1.0f : 0.0f);
            this.B0 = ofFloat;
            ofFloat.setDuration(300L);
            this.B0.addUpdateListener(new p0a(this, b));
            this.B0.start();
        }
        r();
    }

    public final void q() {
        if (this.M0) {
            return;
        }
        oe2 oe2Var = this.c;
        boolean z = oe2Var.w;
        a8 a8Var = this.S;
        if (!z) {
            a8Var.setSubtext(null);
        } else {
            a8Var.setSubtext(nm.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - oe2Var.b.record_start_date, false, false));
            nm.i3(this.R0, 1000L);
        }
    }

    public final void r() {
        boolean g = g();
        int i = g ? R.drawable.voice_minimize : R.drawable.voice_expand;
        String M0 = fj6.M0(!this.y0 ? 2131742802 : g ? 2131742770 : 2131742788, null);
        ni2 ni2Var = this.L;
        ((ImageView) ni2Var.b).setImageResource(i);
        ((TextView) ni2Var.d).setText(M0);
        ni2Var.setContentDescription(M0);
        boolean z = this.y0;
        ((ImageView) ni2Var.b).setEnabled(z);
        ni2Var.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void s() {
        String str;
        mk7 w1 = mk7.w1(this.b.a);
        oe2 oe2Var = this.c;
        bxb O0 = w1.O0(Long.valueOf(oe2Var.c));
        if (O0 != null) {
            this.d = O0;
        }
        if (TextUtils.isEmpty(oe2Var.b.title)) {
            bxb bxbVar = this.d;
            str = bxbVar != null ? bxbVar.title : "";
        } else {
            str = oe2Var.b.title;
        }
        gva gvaVar = this.I;
        if (!TextUtils.equals(gvaVar.getTitle(), str)) {
            gvaVar.setTitle(str);
        }
        if (gvaVar.getTitleTextView() != null && (gvaVar.getTitleTextView().getRightDrawable() == null || this.z0 != oe2Var.w)) {
            this.z0 = oe2Var.w;
            gvaVar.getTitleTextView().i(null);
            gvaVar.getTitleTextView().i(this.O);
        }
        boolean z = false;
        gvaVar.setSubtitle(fj6.G(oe2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = qe2.w(14, this.d);
        boolean z2 = qe2.t0(this.d) || qe2.y(3, this.d);
        this.Q.setVisibility(z2 ? 0 : 8);
        this.R.setVisibility(w ? 0 : 8);
        int i = w ? 0 : 8;
        a8 a8Var = this.S;
        a8Var.setVisibility(i);
        this.T.setVisibility(w ? 0 : 8);
        this.P.setVisibility((w || z2) ? 0 : 8);
        a8Var.setText(fj6.M0(oe2Var.w ? 2131742733 : 2131742758, null));
        if (qe2.t0(this.d) || (qe2.N(this.d) && qe2.w(3, this.d))) {
            z = true;
        }
        ni2 ni2Var = this.K;
        ((ImageView) ni2Var.b).setEnabled(z);
        ni2Var.setAlpha(z ? 1.0f : 0.5f);
        nm.r(this.R0);
        q();
        p();
    }

    @Override // android.app.Dialog
    public final void show() {
        po8 po8Var;
        super.show();
        j5 j5Var = this.b;
        ex7.f(j5Var.a).a(this, ex7.x2);
        ex7.f(j5Var.a).a(this, ex7.O0);
        ex7.f(j5Var.a).a(this, ex7.V);
        ex7.e().a(this, ex7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.d1.add(this.O0);
        h1a h1aVar = h1a.w;
        if (h1aVar != null && (po8Var = h1aVar.a) != null && po8Var.g()) {
            h1a h1aVar2 = h1a.w;
            if (h1aVar2.a != null) {
                no8 no8Var = h1aVar2.e;
                h1aVar2.e = null;
                h1aVar2.b.a = null;
                h1aVar2.a.a(new yn9(h1aVar2, no8Var, (byte) 4));
                nm.h3(new ln6((byte) 24));
            }
        }
        og5.s5 = true;
        ex7.e().k(ex7.G2, new Object[0]);
        th5.k(this.a);
        this.f.R = true;
        v();
        s();
        nm.i3(this.P0, 15000L);
        nm.i3(this.Q0, 2000L);
    }

    public final void t() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        v87 v87Var = new v87(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        k6i f4gVar = i >= 35 ? new f4g(window, v87Var) : i >= 30 ? new e4g(window, v87Var) : i >= 26 ? new d4g(window, v87Var) : new c4g(window, v87Var);
        f4gVar.e(!this.W && this.p0 && this.f.g() > this.U.b / 2);
        if (!g() || this.q0) {
            f4gVar.g();
        } else {
            f4gVar.a();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        if (!this.M0 && !this.K0) {
            c1a c1aVar = this.f;
            if (c1aVar.isShown() && c1aVar.getAlpha() >= 1.0f && c1aVar.getTranslationY() == 0.0f && (this.X >= 1.0f || c1aVar.g() <= 0)) {
                z = true;
                if (z != this.J0 || (findViewById = this.a.findViewById(android.R.id.content)) == null) {
                }
                this.J0 = z;
                findViewById.setVisibility(z ? 4 : 0);
                return;
            }
        }
        z = false;
        if (z != this.J0) {
        }
    }

    public final void v() {
        u();
        boolean z = (this.u0 == null || this.L0 || this.M0 || !this.f.isShown()) ? false : true;
        if (z != this.v0) {
            if (z) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    this.v0 = true;
                    sharedInstance.setRtmpStreamVideoOutput(this.S0, null);
                    return;
                }
                return;
            }
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (!this.v0 || sharedInstance2 == null) {
                this.v0 = false;
            } else {
                this.v0 = false;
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
