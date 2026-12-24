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
import org.telegram.tlgen.TLMethod_messages_exportChatInvite;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f9a extends Dialog implements f38, VoIPService.StateListener {
    public static f9a T0;
    public float A0;
    public ValueAnimator B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public final View H;
    public int H0;
    public final v4b I;
    public long I0;
    public final LinearLayout J;
    public boolean J0;
    public final il2 K;
    public boolean K0;
    public final il2 L;
    public boolean L0;
    public final UndoView M;
    public boolean M0;
    public final e5b N;
    public a9a N0;
    public final a33 O;
    public final m8a O0;
    public final c5b P;
    public final m8a P0;
    public final c8 Q;
    public final m8a Q0;
    public final c8 R;
    public final m8a R0;
    public final c8 S;
    public final u8a S0;
    public final c8 T;
    public b36 U;
    public boolean V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public boolean Z;
    public final LaunchActivity a;
    public float a0;
    public final k5 b;
    public ValueAnimator b0;
    public final fh2 c;
    public final m8a c0;
    public TLRPC.Chat d;
    public boolean d0;
    public final cb3 e;
    public float e0;
    public final e9a f;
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
    public g9b o0;
    public boolean p0;
    public boolean q0;
    public final ka5 r;
    public float r0;
    public final c9a s;
    public ValueAnimator s0;
    public final m8a t0;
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
    public f9a(LaunchActivity launchActivity, k5 k5Var, fh2 fh2Var, TLRPC.Chat chat) {
        super(launchActivity, R.style.TransparentDialog);
        cb3 cb3Var = new cb3();
        this.e = cb3Var;
        ka5 ka5Var = new ka5();
        this.r = ka5Var;
        this.O = new a33(this);
        this.U = b36.e;
        this.c0 = new m8a(this, (byte) 6);
        this.k0 = cn.M(5.0f);
        boolean z = true;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        this.q0 = true;
        this.r0 = 1.0f;
        this.t0 = new m8a(this, (byte) 7);
        this.I0 = -1L;
        this.O0 = new m8a(this, true ? 1 : 0);
        this.P0 = new m8a(this, (byte) 2);
        this.Q0 = new m8a(this, (byte) 3);
        this.R0 = new m8a(this, (byte) 4);
        this.S0 = new u8a(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = fh2Var;
        this.d = chat;
        ArrayList arrayList = fh2Var.f;
        final byte b = 0;
        if (!arrayList.isEmpty() && ((gh2) arrayList.get(0)).c > 0.0f) {
            this.w0 = ((gh2) arrayList.get(0)).c;
        }
        e9a e9aVar = new e9a(this, launchActivity);
        this.f = e9aVar;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new v8a(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: n8a
            public final /* synthetic */ f9a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                f9a f9aVar = this.b;
                switch (b2) {
                    case 0:
                        m8a m8aVar = f9aVar.c0;
                        if (!f9aVar.g()) {
                            if (!f9aVar.W) {
                                f9aVar.m(true, true);
                                break;
                            } else {
                                f9aVar.k(!f9aVar.q0, true);
                                break;
                            }
                        } else if (!f9aVar.d0) {
                            f9aVar.d0 = true;
                            cn.h3(m8aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            f9aVar.d0 = false;
                            cn.r(m8aVar);
                            f9aVar.l(!f9aVar.Z, true);
                            break;
                        }
                    case 1:
                        f9aVar.j();
                        f9aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = f9aVar.a;
                        f9aVar.j();
                        if (f9aVar.y0) {
                            if (!f9aVar.g()) {
                                if (!cn.S1()) {
                                    if (f9aVar.V == f9aVar.h()) {
                                        f9aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(f9aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    f9aVar.m(true, true);
                                    break;
                                }
                            } else {
                                f9aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        f9aVar.j();
                        yl5.h1(f9aVar.getContext(), new m8a(f9aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new w8a(this));
        frameLayout.addView(textureView, mgf.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(cn.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, mgf.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(or2.p(-1, j38.h3));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, mgf.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        e9aVar.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{or2.p(-16777216, j38.h3), or2.p(-16777216, j38.m1), 0}));
        e9aVar.addView(view);
        View view2 = new View(launchActivity);
        this.H = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{or2.p(-16777216, j38.h3), or2.p(-16777216, j38.m1), 0}));
        e9aVar.addView(view2);
        v4b v4bVar = new v4b(launchActivity, cb3Var);
        this.I = v4bVar;
        v4bVar.setOccupyStatusBar(false);
        v4bVar.setForceSkipTouches(true);
        v4bVar.setTitleColor(-1);
        v4bVar.setSubtitleColor(or2.p(-1, j38.I2));
        v4bVar.c0(-1, false);
        v4bVar.b0(or2.p(-1, 42), false);
        v4bVar.setBackButtonImage(R.drawable.ic_ab_back);
        hb5 hb5Var = new hb5();
        hb5Var.a(-14933463);
        hb5 hb5Var2 = hb5Var;
        if (Build.VERSION.SDK_INT >= 31) {
            c9a c9aVar = new c9a(new jk9((Object) e9aVar, (byte) 16));
            this.s = c9aVar;
            hb5Var2 = c9aVar;
        }
        x8a x8aVar = new x8a(hb5Var2, hb5Var2, hb5Var2);
        ka5Var.i(e9aVar);
        x8aVar.j = ka5Var;
        x8aVar.k = true;
        b79 b79Var = new b79(this, z4 ? 1 : 0);
        no0 no0Var = new no0(cb3Var);
        no0Var.e = new jk9((Object) b79Var, (byte) 17);
        no0Var.f(0, 0);
        no0Var.e(0, 0);
        no0Var.d(0, 0);
        v4bVar.d0 = x8aVar;
        v4bVar.e0 = no0Var;
        v4bVar.C();
        e5b e5bVar = new e5b(launchActivity);
        this.N = e5bVar;
        e5bVar.setOnShownChanged(new ap0((byte) 24));
        v4bVar.setMenuOverlayProvider(new si0(this, (byte) 6));
        b5b E = v4bVar.E();
        E.a(1, R.drawable.msg_voice_pip).setContentDescription(xo6.M0(2131754803, null));
        boolean W = hh2.W(chat);
        c5b a = E.a(2, R.drawable.ic_ab_other);
        this.P = a;
        a.setContentDescription(xo6.M0(2131754834, null));
        this.Q = a.e(9, R.drawable.msg_link, xo6.M0(2131742779, null));
        this.R = a.e(10, R.drawable.msg_edit, xo6.M0(W ? 2131742927 : 2131742826, null));
        this.S = a.e(11, R.drawable.msg_voice_unmuted, xo6.M0(2131742790, null));
        c8 e = a.e(12, R.drawable.msg_cancel, xo6.M0(W ? 2131742923 : 2131742822, null));
        this.T = e;
        int u0 = l8c.u0(l8c.k7, cb3Var);
        e.d(u0, u0);
        v4bVar.setActionBarMenuOnItemClick(new y8a(this));
        e9aVar.addView(v4bVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.J = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        b79 b79Var2 = new b79(this, z3 ? 1 : 0);
        no0 no0Var2 = new no0(cb3Var);
        no0Var2.e = new jk9((Object) b79Var2, (byte) 17);
        no0Var2.f(0, 0);
        no0Var2.e(0, 0);
        no0Var2.d(0, 0);
        il2 il2Var = new il2(launchActivity, R.drawable.msg_voiceshare, x8aVar, no0Var2, xo6.M0(2131742879, null));
        this.K = il2Var;
        final boolean z5 = z2 ? 1 : 0;
        il2Var.setOnClickListener(new View.OnClickListener(this) { // from class: n8a
            public final /* synthetic */ f9a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = z5;
                f9a f9aVar = this.b;
                switch (b2) {
                    case 0:
                        m8a m8aVar = f9aVar.c0;
                        if (!f9aVar.g()) {
                            if (!f9aVar.W) {
                                f9aVar.m(true, true);
                                break;
                            } else {
                                f9aVar.k(!f9aVar.q0, true);
                                break;
                            }
                        } else if (!f9aVar.d0) {
                            f9aVar.d0 = true;
                            cn.h3(m8aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            f9aVar.d0 = false;
                            cn.r(m8aVar);
                            f9aVar.l(!f9aVar.Z, true);
                            break;
                        }
                    case 1:
                        f9aVar.j();
                        f9aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = f9aVar.a;
                        f9aVar.j();
                        if (f9aVar.y0) {
                            if (!f9aVar.g()) {
                                if (!cn.S1()) {
                                    if (f9aVar.V == f9aVar.h()) {
                                        f9aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(f9aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    f9aVar.m(true, true);
                                    break;
                                }
                            } else {
                                f9aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        f9aVar.j();
                        yl5.h1(f9aVar.getContext(), new m8a(f9aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        b79 b79Var3 = new b79(this, z ? 1 : 0);
        no0 no0Var3 = new no0(cb3Var);
        no0Var3.e = new jk9((Object) b79Var3, (byte) 17);
        no0Var3.f(0, 0);
        no0Var3.e(0, 0);
        no0Var3.d(0, 0);
        il2 il2Var2 = new il2(launchActivity, R.drawable.voice_expand, x8aVar, no0Var3, xo6.M0(2131742820, null));
        this.L = il2Var2;
        final byte b2 = 2;
        il2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: n8a
            public final /* synthetic */ f9a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                f9a f9aVar = this.b;
                switch (b22) {
                    case 0:
                        m8a m8aVar = f9aVar.c0;
                        if (!f9aVar.g()) {
                            if (!f9aVar.W) {
                                f9aVar.m(true, true);
                                break;
                            } else {
                                f9aVar.k(!f9aVar.q0, true);
                                break;
                            }
                        } else if (!f9aVar.d0) {
                            f9aVar.d0 = true;
                            cn.h3(m8aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            f9aVar.d0 = false;
                            cn.r(m8aVar);
                            f9aVar.l(!f9aVar.Z, true);
                            break;
                        }
                    case 1:
                        f9aVar.j();
                        f9aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = f9aVar.a;
                        f9aVar.j();
                        if (f9aVar.y0) {
                            if (!f9aVar.g()) {
                                if (!cn.S1()) {
                                    if (f9aVar.V == f9aVar.h()) {
                                        f9aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(f9aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    f9aVar.m(true, true);
                                    break;
                                }
                            } else {
                                f9aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        f9aVar.j();
                        yl5.h1(f9aVar.getContext(), new m8a(f9aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        p8a p8aVar = new p8a(or2.p(or2.l(l8c.v0(null, l8c.mh, false), -14933463), j38.U2));
        no0 no0Var4 = new no0(cb3Var);
        no0Var4.e = new jk9((Object) p8aVar, (byte) 17);
        no0Var4.f(0, 0);
        no0Var4.e(0, 0);
        no0Var4.d(0, 0);
        il2 il2Var3 = new il2(launchActivity, R.drawable.msg_voiceclose, x8aVar, no0Var4, xo6.M0(2131742806, null));
        final byte b3 = 3;
        il2Var3.setOnClickListener(new View.OnClickListener(this) { // from class: n8a
            public final /* synthetic */ f9a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                f9a f9aVar = this.b;
                switch (b22) {
                    case 0:
                        m8a m8aVar = f9aVar.c0;
                        if (!f9aVar.g()) {
                            if (!f9aVar.W) {
                                f9aVar.m(true, true);
                                break;
                            } else {
                                f9aVar.k(!f9aVar.q0, true);
                                break;
                            }
                        } else if (!f9aVar.d0) {
                            f9aVar.d0 = true;
                            cn.h3(m8aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            f9aVar.d0 = false;
                            cn.r(m8aVar);
                            f9aVar.l(!f9aVar.Z, true);
                            break;
                        }
                    case 1:
                        f9aVar.j();
                        f9aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = f9aVar.a;
                        f9aVar.j();
                        if (f9aVar.y0) {
                            if (!f9aVar.g()) {
                                if (!cn.S1()) {
                                    if (f9aVar.V == f9aVar.h()) {
                                        f9aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(f9aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    f9aVar.m(true, true);
                                    break;
                                }
                            } else {
                                f9aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        f9aVar.j();
                        yl5.h1(f9aVar.getContext(), new m8a(f9aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        linearLayout.addView(il2Var, mgf.o(j38.o1, 92));
        linearLayout.addView(il2Var2, mgf.o(j38.o1, 92));
        linearLayout.addView(il2Var3, mgf.o(j38.o1, 92));
        e9aVar.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.M = undoView;
        e9aVar.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        e9aVar.addView(e5bVar, new FrameLayout.LayoutParams(-1, -1));
        s8a s8aVar = new s8a(this);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(e9aVar, s8aVar);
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

    public static void o(ef efVar) {
        efVar.k(l8c.v0(null, l8c.dh, false));
        efVar.show();
        efVar.p(l8c.v0(null, l8c.Wg, false));
    }

    public final void a(float f) {
        this.r0 = f;
        int i = f <= 0.0f ? 4 : 0;
        v4b v4bVar = this.I;
        v4bVar.setAlpha(f);
        v4bVar.setVisibility(i);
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
        alertDialog$Builder.a.M = l8c.Yg;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(l8c.R(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = l8c.Wg;
        editTextBoldCursor.setTextColor(l8c.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(l8c.v0(null, l8c.Xg, false));
        editTextBoldCursor.setCursorColor(l8c.v0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, cn.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, mgf.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String M0;
        int i3 = j38.x2;
        byte b = 1;
        fh2 fh2Var = this.c;
        if (i == i3) {
            if (fh2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (fh2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                } else {
                    s();
                    return;
                }
            }
            return;
        }
        if (i == j38.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == fh2Var.c) {
                s();
                return;
            }
            return;
        }
        if (i != j38.O0) {
            if (i == j38.E2 && VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == 6) {
            String str = (String) objArr[1];
            boolean W = hh2.W(this.d);
            if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                M0 = xo6.M0(W ? 2131742894 : 2131742761, null);
            } else if ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                M0 = xo6.M0(W ? 2131742920 : 2131742812, null);
            } else {
                M0 = y50.k(new StringBuilder(xo6.M0(2131751028, null)), "\n", str);
            }
            AlertDialog$Builder c = c();
            ef efVar = c.a;
            efVar.V = xo6.M0(2131742748, null);
            efVar.X = M0;
            c.j(xo6.M0(2131747393, null), null);
            c.i(new q8a(this, b));
            try {
                o(efVar);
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
        cn.r(this.t0);
        byte b = 0;
        this.d0 = false;
        cn.r(this.c0);
        cn.r(this.P0);
        cn.r(this.Q0);
        cn.r(this.R0);
        a9a a9aVar = this.N0;
        if (a9aVar != null) {
            a9aVar.dismiss();
        }
        m8a m8aVar = new m8a(this, b);
        e9a e9aVar = this.f;
        f9a f9aVar = e9aVar.S;
        f9aVar.K0 = true;
        f9aVar.u();
        if (f9aVar.W || e9aVar.getHeight() == 0) {
            e9aVar.animate().alpha(0.0f).setDuration(150L).withEndAction(m8aVar).start();
        } else {
            e9aVar.a(e9aVar.getHeight() - f9aVar.h0, 250L, m8aVar);
        }
    }

    public final void e() {
        this.N.a(false);
        this.r.i(null);
        this.M0 = true;
        cn.r(this.t0);
        this.d0 = false;
        cn.r(this.c0);
        cn.r(this.P0);
        cn.r(this.Q0);
        cn.r(this.R0);
        if (T0 == this) {
            T0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        j38.f(i).n(this, j38.x2);
        j38.f(i2).n(this, j38.O0);
        j38.f(i2).n(this, j38.V);
        j38.e().n(this, j38.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        m8a m8aVar = this.O0;
        LaunchActivity launchActivity = this.a;
        launchActivity.d1.remove(m8aVar);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        yl5.s5 = false;
        j38.e().k(j38.G2, new Object[0]);
        fn5.k(launchActivity);
    }

    public final void f() {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        if (this.d == null) {
            return;
        }
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        pq7 v1 = pq7.v1(i);
        String K = hh2.K(this.d, false);
        if (hh2.t0(this.d)) {
            String o = TextUtils.isEmpty(K) ? null : yz6.o(v1.S2, "/", K, new StringBuilder());
            TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
            fh2 fh2Var = this.c;
            tLMethod_phone_exportGroupCallInvite.call = fh2Var.h(fh2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_exportGroupCallInvite, new al7(this, o, (byte) 20));
            return;
        }
        if (!TextUtils.isEmpty(K)) {
            i(yz6.o(v1.S2, "/", K, new StringBuilder()), true);
            return;
        }
        TLRPC.ChatFull O0 = v1.O0(this.d.id);
        if (O0 != null && (tL_chatInviteExported = O0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
            i(O0.exported_invite.link, true);
            return;
        }
        TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
        tLMethod_messages_exportChatInvite.peer = pq7.o1(this.d);
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_exportChatInvite, new al7(this, O0, (byte) 21));
    }

    public final boolean g() {
        if (this.W) {
            return cn.S1() || this.V == h();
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
        byte b = 0;
        if (z) {
            str2 = xo6.a0(null, null, hh2.W(this.d) ? 2131742922 : 2131742814, str);
        } else {
            str2 = str;
        }
        a9a a9aVar = new a9a(this, getContext(), str2, str);
        this.N0 = a9aVar;
        a9aVar.m2 = new dw8(this, (byte) 13);
        a9aVar.setOnDismissListener(new q8a(this, b));
        this.N0.show();
    }

    public final void j() {
        m8a m8aVar = this.t0;
        cn.r(m8aVar);
        if (this.W && this.q0 && !this.M0) {
            cn.h3(m8aVar, 3000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(boolean z, boolean z2) {
        cn.r(this.t0);
        byte b = 1;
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
                this.s0.setInterpolator(m93.f);
                this.s0.addUpdateListener(new o8a(this, b));
                this.s0.addListener(new z8a(this, (byte) 2));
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
                this.b0.setInterpolator(m93.f);
                this.b0.addUpdateListener(new o8a(this, (byte) 2));
                this.b0.addListener(new z8a(this, (byte) 0));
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
        cn.r(this.c0);
        if (!z) {
            l(false, z2);
        }
        e9a e9aVar = this.f;
        e9aVar.i();
        this.N.a(false);
        ValueAnimator valueAnimator = this.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Y = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2 || e9aVar.getWidth() <= 0) {
            n(f);
        } else {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X, f);
            this.Y = ofFloat;
            ofFloat.setDuration(250L);
            this.Y.setInterpolator(m93.f);
            this.Y.addUpdateListener(new o8a(this, b));
            this.Y.addListener(new z8a(this, (byte) 1));
            this.Y.start();
        }
        k(true, false);
        r();
        t();
    }

    public final void n(float f) {
        this.X = f;
        this.I.g0();
        io0 io0Var = (io0) this.K.c;
        io0Var.updateColors();
        io0Var.invalidateSelf();
        io0 io0Var2 = (io0) this.L.c;
        io0Var2.updateColors();
        io0Var2.invalidateSelf();
        u();
        a(this.r0);
        e9a e9aVar = this.f;
        e9aVar.requestLayout();
        e9aVar.invalidate();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        e5b e5bVar = this.N;
        if (e5bVar.L) {
            e5bVar.a(true);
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
        e9a e9aVar = this.f;
        setContentView(e9aVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = g41.a;
        attributes.flags = i | (-2147278464);
        cn.j2();
        cn.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        e9aVar.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        xrf.a(window);
        this.p0 = (this.a.getWindow().getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0;
        eg9 eg9Var = new eg9(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        bsf vqdVar = i3 >= 35 ? new vqd(window, eg9Var) : i3 >= 30 ? new uqd(window, eg9Var) : i3 >= 26 ? new tqd(window, eg9Var) : new sqd(window, eg9Var);
        vqdVar.d();
        vqdVar.f();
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
            this.B0.addUpdateListener(new o8a(this, b));
            this.B0.start();
        }
        r();
    }

    public final void q() {
        if (this.M0) {
            return;
        }
        fh2 fh2Var = this.c;
        boolean z = fh2Var.w;
        c8 c8Var = this.S;
        if (!z) {
            c8Var.setSubtext(null);
        } else {
            c8Var.setSubtext(cn.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - fh2Var.b.record_start_date, false, false));
            cn.h3(this.R0, 1000L);
        }
    }

    public final void r() {
        boolean g = g();
        int i = g ? R.drawable.voice_minimize : R.drawable.voice_expand;
        String M0 = xo6.M0(!this.y0 ? 2131742834 : g ? 2131742802 : 2131742820, null);
        il2 il2Var = this.L;
        ((ImageView) il2Var.b).setImageResource(i);
        ((TextView) il2Var.d).setText(M0);
        il2Var.setContentDescription(M0);
        boolean z = this.y0;
        ((ImageView) il2Var.b).setEnabled(z);
        il2Var.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void s() {
        String str;
        pq7 v1 = pq7.v1(this.b.a);
        fh2 fh2Var = this.c;
        TLRPC.Chat N0 = v1.N0(Long.valueOf(fh2Var.c));
        if (N0 != null) {
            this.d = N0;
        }
        if (TextUtils.isEmpty(fh2Var.b.title)) {
            TLRPC.Chat chat = this.d;
            str = chat != null ? chat.title : "";
        } else {
            str = fh2Var.b.title;
        }
        v4b v4bVar = this.I;
        if (!TextUtils.equals(v4bVar.getTitle(), str)) {
            v4bVar.setTitle(str);
        }
        if (v4bVar.getTitleTextView() != null && (v4bVar.getTitleTextView().getRightDrawable() == null || this.z0 != fh2Var.w)) {
            this.z0 = fh2Var.w;
            v4bVar.getTitleTextView().i(null);
            v4bVar.getTitleTextView().i(this.O);
        }
        boolean z = false;
        v4bVar.setSubtitle(xo6.G(fh2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = hh2.w(14, this.d);
        boolean z2 = hh2.t0(this.d) || hh2.y(3, this.d);
        this.Q.setVisibility(z2 ? 0 : 8);
        this.R.setVisibility(w ? 0 : 8);
        int i = w ? 0 : 8;
        c8 c8Var = this.S;
        c8Var.setVisibility(i);
        this.T.setVisibility(w ? 0 : 8);
        this.P.setVisibility((w || z2) ? 0 : 8);
        c8Var.setText(xo6.M0(fh2Var.w ? 2131742765 : 2131742790, null));
        if (hh2.t0(this.d) || (hh2.N(this.d) && hh2.w(3, this.d))) {
            z = true;
        }
        il2 il2Var = this.K;
        ((ImageView) il2Var.b).setEnabled(z);
        il2Var.setAlpha(z ? 1.0f : 0.5f);
        cn.r(this.R0);
        q();
        p();
    }

    @Override // android.app.Dialog
    public final void show() {
        lv8 lv8Var;
        super.show();
        k5 k5Var = this.b;
        j38.f(k5Var.a).a(this, j38.x2);
        j38.f(k5Var.a).a(this, j38.O0);
        j38.f(k5Var.a).a(this, j38.V);
        j38.e().a(this, j38.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.d1.add(this.O0);
        j9a j9aVar = j9a.w;
        if (j9aVar != null && (lv8Var = j9aVar.a) != null && lv8Var.g()) {
            j9a j9aVar2 = j9a.w;
            if (j9aVar2.a != null) {
                jv8 jv8Var = j9aVar2.e;
                j9aVar2.e = null;
                j9aVar2.b.a = null;
                j9aVar2.a.a(new vh9(j9aVar2, jv8Var, (byte) 6));
                cn.g3(new hz6((byte) 21));
            }
        }
        yl5.s5 = true;
        j38.e().k(j38.G2, new Object[0]);
        fn5.k(this.a);
        this.f.R = true;
        v();
        s();
        cn.h3(this.P0, 15000L);
        cn.h3(this.Q0, 2000L);
    }

    public final void t() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        eg9 eg9Var = new eg9(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        bsf vqdVar = i >= 35 ? new vqd(window, eg9Var) : i >= 30 ? new uqd(window, eg9Var) : i >= 26 ? new tqd(window, eg9Var) : new sqd(window, eg9Var);
        vqdVar.e(!this.W && this.p0 && this.f.g() > this.U.b / 2);
        if (!g() || this.q0) {
            vqdVar.g();
        } else {
            vqdVar.a();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        if (!this.M0 && !this.K0) {
            e9a e9aVar = this.f;
            if (e9aVar.isShown() && e9aVar.getAlpha() >= 1.0f && e9aVar.getTranslationY() == 0.0f && (this.X >= 1.0f || e9aVar.g() <= 0)) {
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
