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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class r7a extends Dialog implements r18, VoIPService.StateListener {
    public static r7a T0;
    public float A0;
    public ValueAnimator B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public final View H;
    public int H0;
    public final z2b I;
    public long I0;
    public final LinearLayout J;
    public boolean J0;
    public final fk2 K;
    public boolean K0;
    public final fk2 L;
    public boolean L0;
    public final UndoView M;
    public boolean M0;
    public final i3b N;
    public m7a N0;
    public final y13 O;
    public final y6a O0;
    public final g3b P;
    public final y6a P0;
    public final c8 Q;
    public final y6a Q0;
    public final c8 R;
    public final y6a R0;
    public final c8 S;
    public final g7a S0;
    public final c8 T;
    public u16 U;
    public boolean V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public boolean Z;
    public final LaunchActivity a;
    public float a0;
    public final k5 b;
    public ValueAnimator b0;
    public final bg2 c;
    public final y6a c0;
    public TLRPC.Chat d;
    public boolean d0;
    public final y93 e;
    public float e0;
    public final q7a f;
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
    public j7b o0;
    public boolean p0;
    public boolean q0;
    public final b95 r;
    public float r0;
    public final o7a s;
    public ValueAnimator s0;
    public final y6a t0;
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
    public r7a(LaunchActivity launchActivity, k5 k5Var, bg2 bg2Var, TLRPC.Chat chat) {
        super(launchActivity, R.style.TransparentDialog);
        y93 y93Var = new y93();
        this.e = y93Var;
        b95 b95Var = new b95();
        this.r = b95Var;
        this.O = new y13(this);
        this.U = u16.e;
        this.c0 = new y6a(this, (byte) 6);
        this.k0 = cm.M(5.0f);
        boolean z = true;
        this.q0 = true;
        this.r0 = 1.0f;
        this.t0 = new y6a(this, (byte) 7);
        this.I0 = -1L;
        this.O0 = new y6a(this, true ? 1 : 0);
        this.P0 = new y6a(this, (byte) 2);
        this.Q0 = new y6a(this, (byte) 3);
        this.R0 = new y6a(this, (byte) 4);
        this.S0 = new g7a(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = bg2Var;
        this.d = chat;
        ArrayList arrayList = bg2Var.f;
        final byte b = 0;
        if (!arrayList.isEmpty() && ((cg2) arrayList.get(0)).c > 0.0f) {
            this.w0 = ((cg2) arrayList.get(0)).c;
        }
        q7a q7aVar = new q7a(this, launchActivity);
        this.f = q7aVar;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new h7a(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: z6a
            public final /* synthetic */ r7a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                r7a r7aVar = this.b;
                switch (b2) {
                    case 0:
                        y6a y6aVar = r7aVar.c0;
                        if (!r7aVar.g()) {
                            if (!r7aVar.W) {
                                r7aVar.m(true, true);
                                break;
                            } else {
                                r7aVar.k(!r7aVar.q0, true);
                                break;
                            }
                        } else if (!r7aVar.d0) {
                            r7aVar.d0 = true;
                            cm.g3(y6aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            r7aVar.d0 = false;
                            cm.r(y6aVar);
                            r7aVar.l(!r7aVar.Z, true);
                            break;
                        }
                    case 1:
                        r7aVar.j();
                        r7aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = r7aVar.a;
                        r7aVar.j();
                        if (r7aVar.y0) {
                            if (!r7aVar.g()) {
                                if (!cm.R1()) {
                                    if (r7aVar.V == r7aVar.h()) {
                                        r7aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(r7aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    r7aVar.m(true, true);
                                    break;
                                }
                            } else {
                                r7aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        r7aVar.j();
                        rk5.g1(r7aVar.getContext(), new y6a(r7aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new i7a(this));
        frameLayout.addView(textureView, zdf.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(cm.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, zdf.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(lq2.o(-1, v18.h3));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, zdf.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        q7aVar.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{lq2.o(-16777216, v18.h3), lq2.o(-16777216, v18.m1), 0}));
        q7aVar.addView(view);
        View view2 = new View(launchActivity);
        this.H = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{lq2.o(-16777216, v18.h3), lq2.o(-16777216, v18.m1), 0}));
        q7aVar.addView(view2);
        z2b z2bVar = new z2b(launchActivity, y93Var);
        this.I = z2bVar;
        z2bVar.setOccupyStatusBar(false);
        z2bVar.setForceSkipTouches(true);
        z2bVar.setTitleColor(-1);
        z2bVar.setSubtitleColor(lq2.o(-1, v18.I2));
        z2bVar.b0(-1, false);
        z2bVar.a0(lq2.o(-1, 42), false);
        z2bVar.setBackButtonImage(R.drawable.ic_ab_back);
        y95 y95Var = new y95();
        y95Var.a(-14933463);
        y95 y95Var2 = y95Var;
        if (Build.VERSION.SDK_INT >= 31) {
            o7a o7aVar = new o7a(new dp9((Object) q7aVar, (byte) 13));
            this.s = o7aVar;
            y95Var2 = o7aVar;
        }
        j7a j7aVar = new j7a(y95Var2, y95Var2, y95Var2);
        b95Var.i(q7aVar);
        j7aVar.j = b95Var;
        j7aVar.k = true;
        fs fsVar = new fs(this, (byte) 6);
        nn0 nn0Var = new nn0(y93Var);
        byte b2 = 14;
        nn0Var.e = new dp9(fsVar, b2);
        nn0Var.d(0, 0);
        nn0Var.c(0, 0);
        nn0Var.b(0, 0);
        z2bVar.d0 = j7aVar;
        z2bVar.e0 = nn0Var;
        z2bVar.A();
        i3b i3bVar = new i3b(launchActivity);
        this.N = i3bVar;
        i3bVar.setOnShownChanged(new ao0((byte) 24));
        z2bVar.setMenuOverlayProvider(new rh0(this, (byte) 6));
        f3b C = z2bVar.C();
        C.a(1, R.drawable.msg_voice_pip).setContentDescription(on6.M0(2131754803, null));
        boolean W = dg2.W(chat);
        g3b a = C.a(2, R.drawable.ic_ab_other);
        this.P = a;
        a.setContentDescription(on6.M0(2131754834, null));
        this.Q = a.e(9, R.drawable.msg_link, on6.M0(2131742855, null));
        this.R = a.e(10, R.drawable.msg_edit, on6.M0(W ? 2131743003 : 2131742902, null));
        this.S = a.e(11, R.drawable.msg_voice_unmuted, on6.M0(2131742866, null));
        c8 e = a.e(12, R.drawable.msg_cancel, on6.M0(W ? 2131742999 : 2131742898, null));
        this.T = e;
        int u0 = j6c.u0(j6c.k7, y93Var);
        e.d(u0, u0);
        z2bVar.setActionBarMenuOnItemClick(new k7a(this));
        q7aVar.addView(z2bVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.J = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        fs fsVar2 = new fs(this, (byte) 6);
        nn0 nn0Var2 = new nn0(y93Var);
        nn0Var2.e = new dp9(fsVar2, b2);
        nn0Var2.d(0, 0);
        nn0Var2.c(0, 0);
        nn0Var2.b(0, 0);
        fk2 fk2Var = new fk2(launchActivity, R.drawable.msg_voiceshare, j7aVar, nn0Var2, on6.M0(2131742955, null));
        this.K = fk2Var;
        final boolean z2 = z ? 1 : 0;
        fk2Var.setOnClickListener(new View.OnClickListener(this) { // from class: z6a
            public final /* synthetic */ r7a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = z2;
                r7a r7aVar = this.b;
                switch (b22) {
                    case 0:
                        y6a y6aVar = r7aVar.c0;
                        if (!r7aVar.g()) {
                            if (!r7aVar.W) {
                                r7aVar.m(true, true);
                                break;
                            } else {
                                r7aVar.k(!r7aVar.q0, true);
                                break;
                            }
                        } else if (!r7aVar.d0) {
                            r7aVar.d0 = true;
                            cm.g3(y6aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            r7aVar.d0 = false;
                            cm.r(y6aVar);
                            r7aVar.l(!r7aVar.Z, true);
                            break;
                        }
                    case 1:
                        r7aVar.j();
                        r7aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = r7aVar.a;
                        r7aVar.j();
                        if (r7aVar.y0) {
                            if (!r7aVar.g()) {
                                if (!cm.R1()) {
                                    if (r7aVar.V == r7aVar.h()) {
                                        r7aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(r7aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    r7aVar.m(true, true);
                                    break;
                                }
                            } else {
                                r7aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        r7aVar.j();
                        rk5.g1(r7aVar.getContext(), new y6a(r7aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        fs fsVar3 = new fs(this, (byte) 6);
        nn0 nn0Var3 = new nn0(y93Var);
        nn0Var3.e = new dp9(fsVar3, b2);
        nn0Var3.d(0, 0);
        nn0Var3.c(0, 0);
        nn0Var3.b(0, 0);
        fk2 fk2Var2 = new fk2(launchActivity, R.drawable.voice_expand, j7aVar, nn0Var3, on6.M0(2131742896, null));
        this.L = fk2Var2;
        final byte b3 = 2;
        fk2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: z6a
            public final /* synthetic */ r7a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                r7a r7aVar = this.b;
                switch (b22) {
                    case 0:
                        y6a y6aVar = r7aVar.c0;
                        if (!r7aVar.g()) {
                            if (!r7aVar.W) {
                                r7aVar.m(true, true);
                                break;
                            } else {
                                r7aVar.k(!r7aVar.q0, true);
                                break;
                            }
                        } else if (!r7aVar.d0) {
                            r7aVar.d0 = true;
                            cm.g3(y6aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            r7aVar.d0 = false;
                            cm.r(y6aVar);
                            r7aVar.l(!r7aVar.Z, true);
                            break;
                        }
                    case 1:
                        r7aVar.j();
                        r7aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = r7aVar.a;
                        r7aVar.j();
                        if (r7aVar.y0) {
                            if (!r7aVar.g()) {
                                if (!cm.R1()) {
                                    if (r7aVar.V == r7aVar.h()) {
                                        r7aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(r7aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    r7aVar.m(true, true);
                                    break;
                                }
                            } else {
                                r7aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        r7aVar.j();
                        rk5.g1(r7aVar.getContext(), new y6a(r7aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        b7a b7aVar = new b7a(lq2.o(lq2.k(j6c.v0(null, j6c.mh, false), -14933463), v18.U2));
        nn0 nn0Var4 = new nn0(y93Var);
        nn0Var4.e = new dp9(b7aVar, b2);
        nn0Var4.d(0, 0);
        nn0Var4.c(0, 0);
        nn0Var4.b(0, 0);
        fk2 fk2Var3 = new fk2(launchActivity, R.drawable.msg_voiceclose, j7aVar, nn0Var4, on6.M0(2131742882, null));
        final byte b4 = 3;
        fk2Var3.setOnClickListener(new View.OnClickListener(this) { // from class: z6a
            public final /* synthetic */ r7a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                r7a r7aVar = this.b;
                switch (b22) {
                    case 0:
                        y6a y6aVar = r7aVar.c0;
                        if (!r7aVar.g()) {
                            if (!r7aVar.W) {
                                r7aVar.m(true, true);
                                break;
                            } else {
                                r7aVar.k(!r7aVar.q0, true);
                                break;
                            }
                        } else if (!r7aVar.d0) {
                            r7aVar.d0 = true;
                            cm.g3(y6aVar, ViewConfiguration.getDoubleTapTimeout());
                            break;
                        } else {
                            r7aVar.d0 = false;
                            cm.r(y6aVar);
                            r7aVar.l(!r7aVar.Z, true);
                            break;
                        }
                    case 1:
                        r7aVar.j();
                        r7aVar.f();
                        break;
                    case 2:
                        LaunchActivity launchActivity2 = r7aVar.a;
                        r7aVar.j();
                        if (r7aVar.y0) {
                            if (!r7aVar.g()) {
                                if (!cm.R1()) {
                                    if (r7aVar.V == r7aVar.h()) {
                                        r7aVar.m(true, true);
                                    }
                                    launchActivity2.setRequestedOrientation(r7aVar.h() ? 6 : 1);
                                    break;
                                } else {
                                    r7aVar.m(true, true);
                                    break;
                                }
                            } else {
                                r7aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                break;
                            }
                        }
                        break;
                    default:
                        r7aVar.j();
                        rk5.g1(r7aVar.getContext(), new y6a(r7aVar, (byte) 5), false, false);
                        break;
                }
            }
        });
        linearLayout.addView(fk2Var, zdf.o(v18.o1, 92));
        linearLayout.addView(fk2Var2, zdf.o(v18.o1, 92));
        linearLayout.addView(fk2Var3, zdf.o(v18.o1, 92));
        q7aVar.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.M = undoView;
        q7aVar.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        q7aVar.addView(i3bVar, new FrameLayout.LayoutParams(-1, -1));
        e7a e7aVar = new e7a(this);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(q7aVar, e7aVar);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z3 = sharedInstance != null && sharedInstance.getCallState() == 3;
        this.y0 = z3;
        this.A0 = z3 ? 1.0f : 0.0f;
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

    public static void o(ee eeVar) {
        eeVar.k(j6c.v0(null, j6c.dh, false));
        eeVar.show();
        eeVar.p(j6c.v0(null, j6c.Wg, false));
    }

    public final void a(float f) {
        this.r0 = f;
        int i = f <= 0.0f ? 4 : 0;
        z2b z2bVar = this.I;
        z2bVar.setAlpha(f);
        z2bVar.setVisibility(i);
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
        alertDialog$Builder.a.M = j6c.Yg;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(j6c.Q(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = j6c.Wg;
        editTextBoldCursor.setTextColor(j6c.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(j6c.v0(null, j6c.Xg, false));
        editTextBoldCursor.setCursorColor(j6c.v0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(cm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, cm.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, zdf.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String M0;
        int i3 = v18.x2;
        byte b = 1;
        bg2 bg2Var = this.c;
        if (i == i3) {
            if (bg2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (bg2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                } else {
                    s();
                    return;
                }
            }
            return;
        }
        if (i == v18.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == bg2Var.c) {
                s();
                return;
            }
            return;
        }
        if (i != v18.O0) {
            if (i == v18.E2 && VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (((Integer) objArr[0]).intValue() == 6) {
            String str = (String) objArr[1];
            boolean W = dg2.W(this.d);
            if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                M0 = on6.M0(W ? 2131742970 : 2131742837, null);
            } else if ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                M0 = on6.M0(W ? 2131742996 : 2131742888, null);
            } else {
                M0 = y40.k(new StringBuilder(on6.M0(2131751064, null)), "\n", str);
            }
            AlertDialog$Builder c = c();
            ee eeVar = c.a;
            eeVar.V = on6.M0(2131742824, null);
            eeVar.X = M0;
            c.j(on6.M0(2131747437, null), null);
            c.i(new c7a(this, b));
            try {
                o(eeVar);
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
        cm.r(this.t0);
        byte b = 0;
        this.d0 = false;
        cm.r(this.c0);
        cm.r(this.P0);
        cm.r(this.Q0);
        cm.r(this.R0);
        m7a m7aVar = this.N0;
        if (m7aVar != null) {
            m7aVar.dismiss();
        }
        y6a y6aVar = new y6a(this, b);
        q7a q7aVar = this.f;
        r7a r7aVar = q7aVar.S;
        r7aVar.K0 = true;
        r7aVar.u();
        if (r7aVar.W || q7aVar.getHeight() == 0) {
            q7aVar.animate().alpha(0.0f).setDuration(150L).withEndAction(y6aVar).start();
        } else {
            q7aVar.a(q7aVar.getHeight() - r7aVar.h0, 250L, y6aVar);
        }
    }

    public final void e() {
        this.N.a(false);
        this.r.i(null);
        this.M0 = true;
        cm.r(this.t0);
        this.d0 = false;
        cm.r(this.c0);
        cm.r(this.P0);
        cm.r(this.Q0);
        cm.r(this.R0);
        if (T0 == this) {
            T0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        v18.f(i).n(this, v18.x2);
        v18.f(i2).n(this, v18.O0);
        v18.f(i2).n(this, v18.V);
        v18.e().n(this, v18.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        y6a y6aVar = this.O0;
        LaunchActivity launchActivity = this.a;
        launchActivity.d1.remove(y6aVar);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        rk5.s5 = false;
        v18.e().k(v18.G2, new Object[0]);
        yl5.k(launchActivity);
    }

    public final void f() {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        if (this.d == null) {
            return;
        }
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        ep7 s1 = ep7.s1(i);
        String K = dg2.K(this.d, false);
        if (dg2.t0(this.d)) {
            String o = TextUtils.isEmpty(K) ? null : ny6.o(s1.S2, "/", K, new StringBuilder());
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            bg2 bg2Var = this.c;
            exportgroupcallinvite.call = bg2Var.h(bg2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new ym7(this, o, (byte) 18));
            return;
        }
        if (!TextUtils.isEmpty(K)) {
            i(ny6.o(s1.S2, "/", K, new StringBuilder()), true);
            return;
        }
        TLRPC.ChatFull N0 = s1.N0(this.d.id);
        if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
            i(N0.exported_invite.link, true);
            return;
        }
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.peer = ep7.l1(this.d);
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new ym7(this, N0, (byte) 19));
    }

    public final boolean g() {
        if (this.W) {
            return cm.R1() || this.V == h();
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
            str2 = on6.a0(null, null, dg2.W(this.d) ? 2131742998 : 2131742890, str);
        } else {
            str2 = str;
        }
        m7a m7aVar = new m7a(this, getContext(), str2, str);
        this.N0 = m7aVar;
        m7aVar.m2 = new it8(this, (byte) 12);
        m7aVar.setOnDismissListener(new c7a(this, b));
        this.N0.show();
    }

    public final void j() {
        y6a y6aVar = this.t0;
        cm.r(y6aVar);
        if (this.W && this.q0 && !this.M0) {
            cm.g3(y6aVar, 3000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(boolean z, boolean z2) {
        cm.r(this.t0);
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
                this.s0.setInterpolator(i83.f);
                this.s0.addUpdateListener(new a7a(this, b));
                this.s0.addListener(new l7a(this, (byte) 2));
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
                this.b0.setInterpolator(i83.f);
                this.b0.addUpdateListener(new a7a(this, (byte) 2));
                this.b0.addListener(new l7a(this, (byte) 0));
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
        cm.r(this.c0);
        if (!z) {
            l(false, z2);
        }
        q7a q7aVar = this.f;
        q7aVar.i();
        this.N.a(false);
        ValueAnimator valueAnimator = this.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Y = null;
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2 || q7aVar.getWidth() <= 0) {
            n(f);
        } else {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X, f);
            this.Y = ofFloat;
            ofFloat.setDuration(250L);
            this.Y.setInterpolator(i83.f);
            this.Y.addUpdateListener(new a7a(this, b));
            this.Y.addListener(new l7a(this, (byte) 1));
            this.Y.start();
        }
        k(true, false);
        r();
        t();
    }

    public final void n(float f) {
        this.X = f;
        this.I.f0();
        hn0 hn0Var = (hn0) this.K.c;
        hn0Var.updateColors();
        hn0Var.invalidateSelf();
        hn0 hn0Var2 = (hn0) this.L.c;
        hn0Var2.updateColors();
        hn0Var2.invalidateSelf();
        u();
        a(this.r0);
        q7a q7aVar = this.f;
        q7aVar.requestLayout();
        q7aVar.invalidate();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        i3b i3bVar = this.N;
        if (i3bVar.L) {
            i3bVar.a(true);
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
        q7a q7aVar = this.f;
        setContentView(q7aVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = g31.a;
        attributes.flags = i | (-2147278464);
        cm.i2();
        cm.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        q7aVar.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        kpf.a(window);
        this.p0 = (this.a.getWindow().getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0;
        kf8 kf8Var = new kf8(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        opf godVar = i3 >= 35 ? new god(window, kf8Var) : i3 >= 30 ? new fod(window, kf8Var) : i3 >= 26 ? new eod(window, kf8Var) : new dod(window, kf8Var);
        godVar.d();
        godVar.f();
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
            this.B0.addUpdateListener(new a7a(this, b));
            this.B0.start();
        }
        r();
    }

    public final void q() {
        if (this.M0) {
            return;
        }
        bg2 bg2Var = this.c;
        boolean z = bg2Var.w;
        c8 c8Var = this.S;
        if (!z) {
            c8Var.setSubtext(null);
        } else {
            c8Var.setSubtext(cm.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - bg2Var.b.record_start_date, false, false));
            cm.g3(this.R0, 1000L);
        }
    }

    public final void r() {
        boolean g = g();
        int i = g ? R.drawable.voice_minimize : R.drawable.voice_expand;
        String M0 = on6.M0(!this.y0 ? 2131742910 : g ? 2131742878 : 2131742896, null);
        fk2 fk2Var = this.L;
        ((ImageView) fk2Var.b).setImageResource(i);
        ((TextView) fk2Var.d).setText(M0);
        fk2Var.setContentDescription(M0);
        boolean z = this.y0;
        ((ImageView) fk2Var.b).setEnabled(z);
        fk2Var.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void s() {
        String str;
        ep7 s1 = ep7.s1(this.b.a);
        bg2 bg2Var = this.c;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(bg2Var.c));
        if (M0 != null) {
            this.d = M0;
        }
        if (TextUtils.isEmpty(bg2Var.b.title)) {
            TLRPC.Chat chat = this.d;
            str = chat != null ? chat.title : "";
        } else {
            str = bg2Var.b.title;
        }
        z2b z2bVar = this.I;
        if (!TextUtils.equals(z2bVar.getTitle(), str)) {
            z2bVar.setTitle(str);
        }
        if (z2bVar.getTitleTextView() != null && (z2bVar.getTitleTextView().getRightDrawable() == null || this.z0 != bg2Var.w)) {
            this.z0 = bg2Var.w;
            z2bVar.getTitleTextView().i(null);
            z2bVar.getTitleTextView().i(this.O);
        }
        boolean z = false;
        z2bVar.setSubtitle(on6.G(bg2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = dg2.w(14, this.d);
        boolean z2 = dg2.t0(this.d) || dg2.y(3, this.d);
        this.Q.setVisibility(z2 ? 0 : 8);
        this.R.setVisibility(w ? 0 : 8);
        int i = w ? 0 : 8;
        c8 c8Var = this.S;
        c8Var.setVisibility(i);
        this.T.setVisibility(w ? 0 : 8);
        this.P.setVisibility((w || z2) ? 0 : 8);
        c8Var.setText(on6.M0(bg2Var.w ? 2131742841 : 2131742866, null));
        if (dg2.t0(this.d) || (dg2.N(this.d) && dg2.w(3, this.d))) {
            z = true;
        }
        fk2 fk2Var = this.K;
        ((ImageView) fk2Var.b).setEnabled(z);
        fk2Var.setAlpha(z ? 1.0f : 0.5f);
        cm.r(this.R0);
        q();
        p();
    }

    @Override // android.app.Dialog
    public final void show() {
        zt8 zt8Var;
        super.show();
        k5 k5Var = this.b;
        v18.f(k5Var.a).a(this, v18.x2);
        v18.f(k5Var.a).a(this, v18.O0);
        v18.f(k5Var.a).a(this, v18.V);
        v18.e().a(this, v18.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.d1.add(this.O0);
        v7a v7aVar = v7a.w;
        if (v7aVar != null && (zt8Var = v7aVar.a) != null && zt8Var.g()) {
            v7a v7aVar2 = v7a.w;
            if (v7aVar2.a != null) {
                xt8 xt8Var = v7aVar2.e;
                v7aVar2.e = null;
                v7aVar2.b.a = null;
                v7aVar2.a.a(new tv9(v7aVar2, xt8Var, (byte) 3));
                cm.f3(new us6((byte) 22));
            }
        }
        rk5.s5 = true;
        v18.e().k(v18.G2, new Object[0]);
        yl5.k(this.a);
        this.f.R = true;
        v();
        s();
        cm.g3(this.P0, 15000L);
        cm.g3(this.Q0, 2000L);
    }

    public final void t() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        kf8 kf8Var = new kf8(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        opf godVar = i >= 35 ? new god(window, kf8Var) : i >= 30 ? new fod(window, kf8Var) : i >= 26 ? new eod(window, kf8Var) : new dod(window, kf8Var);
        godVar.e(!this.W && this.p0 && this.f.g() > this.U.b / 2);
        if (!g() || this.q0) {
            godVar.g();
        } else {
            godVar.a();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        if (!this.M0 && !this.K0) {
            q7a q7aVar = this.f;
            if (q7aVar.isShown() && q7aVar.getAlpha() >= 1.0f && q7aVar.getTranslationY() == 0.0f && (this.X >= 1.0f || q7aVar.g() <= 0)) {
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
