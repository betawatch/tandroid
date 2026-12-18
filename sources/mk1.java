// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mk1 extends e implements r18, ez5 {
    public int A0;
    public TLRPC.FileLocation H;
    public String I;
    public LinearLayout J;
    public qq5 K;
    public EditTextBoldCursor L;
    public boolean M;
    public bi9 N;
    public t1 O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public gh6 T;
    public hi9 U;
    public hi9 V;
    public r3c W;
    public r3c X;
    public ah1 Y;
    public qq5 Z;
    public c3b a;
    public int a0;
    public cfa b;
    public String b0;
    public kk1 c;
    public m21 c0;
    public aua d;
    public boolean d0;
    public gd0 e;
    public boolean e0;
    public ea1 f;
    public boolean f0;
    public TLRPC.TL_chatInviteExported g0;
    public ik1 h;
    public boolean h0;
    public r3c i0;
    public final ArrayList j0;
    public tm6 k0;
    public final int l0;
    public final long m0;
    public AnimatorSet n;
    public boolean n0;
    public final Boolean o0;
    public TLRPC.InputFile p0;
    public TLRPC.InputFile q0;
    public jk1 r;
    public TLRPC.VideoSize r0;
    public final ld0 s;
    public String s0;
    public double t0;
    public boolean u0;
    public boolean v0;
    public final fz5 w;
    public Integer w0;
    public EditTextBoldCursor x;
    public rvc x0;
    public TLRPC.FileLocation y;
    public ee y0;
    public final dk1 z0;

    public mk1(Bundle bundle) {
        super(bundle);
        this.j0 = new ArrayList();
        byte b = 1;
        this.n0 = true;
        byte b2 = 0;
        this.z0 = new dk1(this, b2);
        int i = bundle.getInt("step", 0);
        this.l0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.o0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new ld0((f6c) null);
            this.w = new fz5(1, true, true);
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new ek1(this, b));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.n0 = z;
            this.e0 = !z;
            if (!z && !this.h0) {
                this.h0 = true;
                t0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new ek1(this, b2));
            }
        }
        this.m0 = bundle.getLong("chat_id", 0L);
    }

    @Override // ez5
    public final boolean A() {
        return false;
    }

    @Override // ez5
    public final void M(float f) {
        jk1 jk1Var = this.r;
        if (jk1Var == null) {
            return;
        }
        jk1Var.setProgress(f);
    }

    @Override // ez5
    public final void U(boolean z, boolean z2) {
        jk1 jk1Var = this.r;
        if (jk1Var == null) {
            return;
        }
        jk1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.b7));
        hashSet.add(Integer.valueOf(j6c.a7));
        hashSet.add(Integer.valueOf(j6c.F6));
    }

    @Override // ez5
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cm.f3(new hk1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        kk1 kk1Var;
        final mk1 mk1Var = this;
        kk1 kk1Var2 = mk1Var.c;
        if (kk1Var2 != null) {
            kk1Var2.q();
        }
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        char c5 = 1;
        char c6 = 1;
        mk1Var.setHasOwnBackground(true);
        mk1Var.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        mk1Var.simpleActionBar.setActionBarMenuOnItemClick(new u8(mk1Var, (byte) 23));
        z2b z2bVar = mk1Var.simpleActionBar;
        int i = mk1Var.l0;
        mk1Var.a = z2bVar.B(1, on6.M0(i == 0 ? 2131751712 : mk1Var.x0 == null ? 2131747860 : 2131751313, null), null, null);
        t1 t1Var = new t1(context, (byte) 9);
        mk1Var.O = t1Var;
        t1Var.setOrientation(1);
        final byte b = 0;
        cfa cfaVar = new cfa(context, mk1Var.O, mk1Var.resourceProvider, false);
        mk1Var.b = cfaVar;
        cfaVar.setFillViewport(true);
        mk1Var.b.setDrawBackground(true);
        mk1Var.b.setOverScrollMode(0);
        mk1Var.b.addView(mk1Var.O, new FrameLayout.LayoutParams(-1, -2));
        byte b2 = 2;
        if (i == 0) {
            mk1Var.simpleActionBar.setTitle(on6.M0(2131747961, null));
            f01 f01Var = new f01(mk1Var, context, c6 == true ? 1 : 0);
            f01Var.setOnTouchListener(new s8((byte) 24));
            f01Var.addView(mk1Var.b, zdf.g());
            mk1Var.fragmentView = f01Var;
            FrameLayout frameLayout = new FrameLayout(context);
            mk1Var.O.addView(frameLayout, zdf.o(-1, -2));
            gd0 gd0Var = new gd0(b2, context, mk1Var);
            mk1Var.e = gd0Var;
            gd0Var.setRoundRadius(cm.M(32.0f));
            ld0 ld0Var = mk1Var.s;
            ld0Var.j(5L, null, null, null);
            mk1Var.e.setImageDrawable(ld0Var);
            gd0 gd0Var2 = mk1Var.e;
            boolean z = on6.a0;
            frameLayout.addView(gd0Var2, zdf.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            ea1 ea1Var = new ea1((Object) mk1Var, context, (Object) paint, (byte) (c5 == true ? 1 : 0));
            mk1Var.f = ea1Var;
            ea1Var.setContentDescription(on6.M0(2131752171, null));
            ea1 ea1Var2 = mk1Var.f;
            boolean z2 = on6.a0;
            frameLayout.addView(ea1Var2, zdf.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
            mk1Var.f.setOnClickListener(new fk1(mk1Var, c4 == true ? 1 : 0));
            mk1Var.N = new bi9(R.raw.camera, cm.M(60.0f), cm.M(60.0f), false, null);
            ik1 ik1Var = new ik1(b, context, mk1Var);
            mk1Var.h = ik1Var;
            ik1Var.setScaleType(ImageView.ScaleType.CENTER);
            mk1Var.h.setAnimation(mk1Var.N);
            mk1Var.h.setEnabled(false);
            mk1Var.h.setClickable(false);
            mk1Var.h.setPadding(cm.M(0.0f), 0, 0, cm.M(1.0f));
            ik1 ik1Var2 = mk1Var.h;
            boolean z3 = on6.a0;
            frameLayout.addView(ik1Var2, zdf.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
            jk1 jk1Var = new jk1(mk1Var, context, b);
            mk1Var.r = jk1Var;
            jk1Var.setSize(cm.M(30.0f));
            mk1Var.r.setProgressColor(-1);
            mk1Var.r.setNoProgress(false);
            jk1 jk1Var2 = mk1Var.r;
            boolean z4 = on6.a0;
            frameLayout.addView(jk1Var2, zdf.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
            mk1Var.p0(false, false);
            kk1 kk1Var3 = new kk1(context, f01Var, mk1Var, 0, false, null, (byte) 0);
            mk1Var = mk1Var;
            mk1Var.c = kk1Var3;
            kk1Var3.N = true;
            kk1Var3.setHint(on6.M0(2131751083, null));
            String str = mk1Var.I;
            if (str != null) {
                mk1Var.c.setText(str);
                mk1Var.I = null;
            }
            mk1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            mk1Var.c.getEditText().setSingleLine(true);
            mk1Var.c.getEditText().setImeOptions(5);
            mk1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(mk1Var) { // from class: gk1
                public final /* synthetic */ mk1 b;

                {
                    this.b = mk1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                    byte b3 = b;
                    mk1 mk1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i2 == 5 && !TextUtils.isEmpty(mk1Var2.c.getEditText().getText())) {
                                mk1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i2 == 6) {
                                mk1Var2.o0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            mk1Var.c.getEditText().addTextChangedListener(new lk1(mk1Var, b));
            kk1 kk1Var4 = mk1Var.c;
            boolean z5 = on6.a0;
            frameLayout.addView(kk1Var4, zdf.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
            mk1Var.O.addView(new aua(context, (le9) null), zdf.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            mk1Var.O.addView(frameLayout2, zdf.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            mk1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            m7c.D(mk1Var.x, j6c.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = mk1Var.x;
            int i2 = j6c.A6;
            m7c.X(editTextBoldCursor2, i2, null);
            mk1Var.x.setBackgroundDrawable(null);
            mk1Var.x.setPadding(0, 0, 0, cm.M(6.0f));
            mk1Var.x.setGravity(on6.a0 ? 5 : 3);
            mk1Var.x.setInputType(180225);
            mk1Var.x.setImeOptions(6);
            mk1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(v18.E1)});
            mk1Var.x.setHint(on6.M0(2131751418, null));
            m7c.v(mk1Var.x, i2, null);
            mk1Var.x.setCursorSize(cm.M(20.0f));
            mk1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(mk1Var.x, zdf.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            EditTextBoldCursor editTextBoldCursor3 = mk1Var.x;
            final char c7 = c3 == true ? 1 : 0;
            editTextBoldCursor3.setOnEditorActionListener(new TextView.OnEditorActionListener(mk1Var) { // from class: gk1
                public final /* synthetic */ mk1 b;

                {
                    this.b = mk1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i22, KeyEvent keyEvent) {
                    byte b3 = c7;
                    mk1 mk1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i22 == 5 && !TextUtils.isEmpty(mk1Var2.c.getEditText().getText())) {
                                mk1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i22 == 6) {
                                mk1Var2.o0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            r3c r3cVar = new r3c(context, mk1Var.resourceProvider);
            mk1Var.X = r3cVar;
            r3cVar.setText(on6.M0(2131751421, null));
            mk1Var.O.addView(mk1Var.X, zdf.o(-1, -2));
            c3b c3bVar = mk1Var.a;
            if (c3bVar != null && i == 0 && (kk1Var = mk1Var.c) != null) {
                c3bVar.a(kk1Var.a.length() > 0, false);
            }
        } else if (i == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(mk1Var.b, zdf.g());
            mk1Var.fragmentView = frameLayout3;
            ep7 messagesController = mk1Var.getMessagesController();
            long j = mk1Var.m0;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            boolean z6 = M0 != null && (!dg2.T(M0) || dg2.n0(M0));
            mk1Var.M = z6;
            mk1Var.simpleActionBar.setTitle(on6.M0(z6 ? 2131749085 : 2131752257, null));
            qq5 qq5Var = new qq5(context, 23);
            mk1Var.K = qq5Var;
            qq5Var.setHeight(46);
            mk1Var.K.setText(on6.M0(mk1Var.M ? 2131749076 : 2131752235, null));
            mk1Var.O.addView(mk1Var.K);
            LinearLayout linearLayout = new LinearLayout(context);
            mk1Var.J = linearLayout;
            linearLayout.setOrientation(1);
            mk1Var.O.addView(mk1Var.J, zdf.o(-1, -2));
            mk1Var.U = new hi9(context, false);
            Boolean bool = mk1Var.o0;
            if (bool != null && !bool.booleanValue()) {
                mk1Var.e0 = true;
            }
            boolean z7 = mk1Var.M;
            hi9 hi9Var = mk1Var.U;
            if (z7) {
                hi9Var.b(on6.M0(2131748320, null), on6.M0(2131748319, null), false, !mk1Var.e0);
            } else {
                hi9Var.b(on6.M0(2131752282, null), on6.M0(2131752279, null), false, !mk1Var.e0);
            }
            mk1Var.U.setOnClickListener(new fk1(mk1Var, b2));
            if (bool == null || bool.booleanValue()) {
                mk1Var.J.addView(mk1Var.U, zdf.o(-1, -2));
            }
            mk1Var.V = new hi9(context, false);
            if (bool != null && bool.booleanValue()) {
                mk1Var.e0 = false;
            }
            boolean z8 = mk1Var.M;
            hi9 hi9Var2 = mk1Var.V;
            if (z8) {
                hi9Var2.b(on6.M0(2131748323, null), on6.M0(2131748322, null), false, mk1Var.e0);
            } else {
                hi9Var2.b(on6.M0(2131752293, null), on6.M0(2131752292, null), false, mk1Var.e0);
            }
            mk1Var.V.setOnClickListener(new fk1(mk1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                mk1Var.J.addView(mk1Var.V, zdf.o(-1, -2));
            }
            aua auaVar = new aua(context, (le9) null);
            mk1Var.d = auaVar;
            mk1Var.O.addView(auaVar, zdf.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            mk1Var.Q = linearLayout2;
            linearLayout2.setOrientation(1);
            mk1Var.O.addView(mk1Var.Q, zdf.o(-1, -2));
            qq5 qq5Var2 = new qq5(context, 23);
            mk1Var.Z = qq5Var2;
            mk1Var.Q.addView(qq5Var2);
            LinearLayout linearLayout3 = new LinearLayout(context);
            mk1Var.R = linearLayout3;
            linearLayout3.setOrientation(0);
            mk1Var.Q.addView(mk1Var.R, zdf.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            mk1Var.L = editTextBoldCursor4;
            editTextBoldCursor4.setText(ep7.s1(mk1Var.currentAccount).S2 + "/");
            mk1Var.L.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = mk1Var.L;
            int i3 = j6c.B6;
            m7c.D(editTextBoldCursor5, i3, null);
            EditTextBoldCursor editTextBoldCursor6 = mk1Var.L;
            int i4 = j6c.A6;
            m7c.X(editTextBoldCursor6, i4, null);
            mk1Var.L.setMaxLines(1);
            mk1Var.L.setLines(1);
            mk1Var.L.setEnabled(false);
            mk1Var.L.setBackgroundDrawable(null);
            mk1Var.L.setPadding(0, 0, 0, 0);
            mk1Var.L.setSingleLine(true);
            mk1Var.L.setInputType(163840);
            mk1Var.L.setImeOptions(6);
            mk1Var.R.addView(mk1Var.L, zdf.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            mk1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            m7c.D(mk1Var.x, i3, null);
            m7c.X(mk1Var.x, i4, null);
            mk1Var.x.setMaxLines(1);
            mk1Var.x.setLines(1);
            mk1Var.x.setBackgroundDrawable(null);
            mk1Var.x.setPadding(0, 0, 0, 0);
            mk1Var.x.setSingleLine(true);
            mk1Var.x.setInputType(163872);
            mk1Var.x.setImeOptions(6);
            mk1Var.x.setHint(on6.M0(2131752225, null));
            m7c.v(mk1Var.x, i4, null);
            mk1Var.x.setCursorSize(cm.M(20.0f));
            mk1Var.x.setCursorWidth(1.5f);
            mk1Var.R.addView(mk1Var.x, zdf.o(-1, 36));
            mk1Var.x.addTextChangedListener(new lk1(mk1Var, c2 == true ? 1 : 0));
            LinearLayout linearLayout4 = new LinearLayout(context);
            mk1Var.S = linearLayout4;
            linearLayout4.setOrientation(1);
            mk1Var.Q.addView(mk1Var.S, zdf.o(-1, -2));
            gh6 gh6Var = new gh6(context, mk1Var, null, true, dg2.T(mk1Var.getMessagesController().M0(Long.valueOf(j))));
            mk1Var.T = gh6Var;
            gh6Var.b(true);
            mk1Var.T.e(0, null, false);
            mk1Var.S.addView(mk1Var.T);
            ah1 ah1Var = new ah1((byte) (c == true ? 1 : 0), context, (Object) mk1Var);
            mk1Var.Y = ah1Var;
            m7c.G(ah1Var, j6c.D6, null);
            m7c.C(mk1Var.Y, j6c.E6, null);
            mk1Var.Y.setTextSize(1, 15.0f);
            mk1Var.Y.setGravity(on6.a0 ? 5 : 3);
            mk1Var.Y.setVisibility(8);
            mk1Var.Y.setPadding(cm.M(3.0f), 0, cm.M(3.0f), 0);
            mk1Var.Q.addView(mk1Var.Y, zdf.t(-2, -2, on6.a0 ? 5 : 3, 20, 3, 20, 7));
            r3c r3cVar2 = new r3c(context, mk1Var.resourceProvider);
            mk1Var.W = r3cVar2;
            mk1Var.O.addView(r3cVar2, zdf.o(-1, -2));
            tm6 tm6Var = new tm6(context);
            mk1Var.k0 = tm6Var;
            mk1Var.O.addView(tm6Var, zdf.o(-1, -2));
            LinearLayout linearLayout5 = new LinearLayout(context);
            mk1Var.P = linearLayout5;
            linearLayout5.setOrientation(1);
            mk1Var.O.addView(mk1Var.P, zdf.o(-1, -2));
            r3c r3cVar3 = new r3c(context, mk1Var.resourceProvider);
            mk1Var.i0 = r3cVar3;
            mk1Var.O.addView(r3cVar3, zdf.o(-1, -2));
            mk1Var.t0();
        }
        return mk1Var.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.U) {
            ee eeVar = this.y0;
            if (eeVar != null) {
                try {
                    eeVar.dismiss();
                    this.y0 = null;
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
            s0(false);
            this.v0 = false;
            return;
        }
        if (i == v18.T) {
            ee eeVar2 = this.y0;
            if (eeVar2 != null) {
                try {
                    eeVar2.dismiss();
                    this.y0 = null;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
            }
            long longValue = ((Long) objArr[0]).longValue();
            Bundle bundle = new Bundle();
            bundle.putInt("step", 1);
            bundle.putLong("chat_id", longValue);
            bundle.putBoolean("canCreatePublic", this.n0);
            Boolean bool = this.o0;
            if (bool != null) {
                bundle.putBoolean("forcePublic", bool.booleanValue());
            }
            if (this.p0 != null || this.q0 != null || this.r0 != null) {
                ep7.s1(this.currentAccount).z(longValue, null, this.p0, this.q0, this.r0, this.t0, this.s0, this.y, this.H, null);
            }
            mk1 mk1Var = new mk1(bundle);
            mk1Var.x0 = this.x0;
            presentFragment(mk1Var, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        fz5 fz5Var = this.w;
        if (fz5Var == null || !fz5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        fz5 fz5Var = this.w;
        return (fz5Var == null || dialog != fz5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // ez5
    public final boolean f() {
        return true;
    }

    @Override // ez5
    public final qs8 getCloseIntoObject() {
        return null;
    }

    @Override // ez5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final cfa getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        kk1 kk1Var = this.c;
        int i = j6c.e6;
        arrayList.add(new o7c(kk1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        kk1 kk1Var2 = this.c;
        int i2 = j6c.f6;
        arrayList.add(new o7c(kk1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        LinearLayout linearLayout = this.S;
        int i3 = j6c.c6;
        arrayList.add(new o7c(linearLayout, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.k0, 0, new Class[]{tm6.class}, new String[]{"progressBar"}, (Drawable[]) null, (n7c) null, j6c.b6));
        arrayList.add(new o7c(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.V, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        return arrayList;
    }

    public final void i0() {
        int v0 = j6c.v0(null, j6c.O7, false) + ((j6c.v0(null, j6c.N7, false) + ((j6c.v0(null, j6c.M7, false) + ((j6c.v0(null, j6c.L7, false) + ((j6c.v0(null, j6c.K7, false) + ((j6c.v0(null, j6c.J7, false) + ((j6c.v0(null, j6c.I7, false) + (j6c.v0(null, j6c.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (v0 != this.A0) {
            this.A0 = v0;
            LinearLayout linearLayout = this.P;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.P.getChildAt(i);
                    if (childAt instanceof nb) {
                        nb nbVar = (nb) childAt;
                        nbVar.d.p(nbVar.f);
                        nbVar.a.invalidate();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(String str) {
        if (str == null || str.length() <= 0) {
            this.Y.setVisibility(8);
        } else {
            this.Y.setVisibility(0);
        }
        m21 m21Var = this.c0;
        if (m21Var != null) {
            cm.r(m21Var);
            this.c0 = null;
            this.b0 = null;
            if (this.a0 != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.a0, true);
            }
        }
        this.d0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.Y.setText(on6.M0(2131748591, null));
                ah1 ah1Var = this.Y;
                int i = j6c.j7;
                ah1Var.setTag(Integer.valueOf(i));
                m7c.X(this.Y, i, null);
                return;
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (i2 == 0 && charAt >= '0' && charAt <= '9') {
                    this.Y.setText(on6.M0(2131748587, null));
                    ah1 ah1Var2 = this.Y;
                    int i3 = j6c.j7;
                    ah1Var2.setTag(Integer.valueOf(i3));
                    m7c.X(this.Y, i3, null);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.Y.setText(on6.M0(2131748591, null));
                    ah1 ah1Var3 = this.Y;
                    int i4 = j6c.j7;
                    ah1Var3.setTag(Integer.valueOf(i4));
                    m7c.X(this.Y, i4, null);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            this.Y.setText(on6.M0(2131748589, null));
            ah1 ah1Var4 = this.Y;
            int i5 = j6c.j7;
            ah1Var4.setTag(Integer.valueOf(i5));
            m7c.X(this.Y, i5, null);
            return;
        }
        int length = str.length();
        ah1 ah1Var5 = this.Y;
        if (length > 32) {
            ah1Var5.setText(on6.M0(2131748590, null));
            ah1 ah1Var6 = this.Y;
            int i6 = j6c.j7;
            ah1Var6.setTag(Integer.valueOf(i6));
            m7c.X(this.Y, i6, null);
            return;
        }
        ah1Var5.setText(on6.M0(2131748604, null));
        ah1 ah1Var7 = this.Y;
        int i7 = j6c.z6;
        ah1Var7.setTag(Integer.valueOf(i7));
        m7c.X(this.Y, i7, null);
        this.b0 = str;
        m21 m21Var2 = new m21(this, str, (byte) 29);
        this.c0 = m21Var2;
        cm.g3(m21Var2, 300L);
    }

    public final /* synthetic */ void k0(String str) {
        TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
        tL_channels_checkUsername.username = str;
        tL_channels_checkUsername.channel = ep7.s1(this.currentAccount).h1(this.m0);
        this.a0 = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new ep0((Object) this, (Object) str, (Object) tL_channels_checkUsername, (byte) 14), 2);
    }

    public final /* synthetic */ void l0(TLRPC.Chat chat) {
        TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
        tL_channels_updateUsername.channel = ep7.i1(chat);
        tL_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_updateUsername, new ek1(this, (byte) 2), 64);
    }

    public final void m0(View view) {
        TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(R.string.AppName, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            eeVar.X = cm.V2(on6.a0("RevokeLinkAlert", null, 2131745625, ep7.s1(i).S2 + "/" + dg2.K(currentChannel, false), currentChannel.title));
        } else {
            eeVar.X = cm.V2(on6.a0("RevokeLinkAlertChannel", null, 2131745624, ep7.s1(i).S2 + "/" + dg2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.j(on6.M0(2131745627, null), new g21((Object) this, (Object) currentChannel, (byte) 10));
        showDialog(eeVar);
    }

    public final /* synthetic */ void n0(ee eeVar) {
        this.v0 = false;
        this.u0 = false;
        if (this.w0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.w0.intValue(), true);
            this.w0 = null;
        }
        s0(false);
        eeVar.dismiss();
    }

    public final void o0() {
        dk1 dk1Var = this.z0;
        int i = this.l0;
        if (i == 0) {
            if (getParentActivity() != null) {
                if (this.v0) {
                    q0();
                    return;
                }
                if (this.c.a.length() == 0) {
                    Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator != null) {
                        vibrator.vibrate(200L);
                    }
                    cm.C3(this.c);
                    return;
                }
                this.v0 = true;
                cm.g3(dk1Var, 200L);
                if (this.w.g()) {
                    this.u0 = true;
                    return;
                } else {
                    this.w0 = Integer.valueOf(ep7.s1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    return;
                }
            }
            return;
        }
        if (i == 1) {
            boolean z = this.e0;
            long j = this.m0;
            if (z) {
                rvc rvcVar = this.x0;
                if (rvcVar != null) {
                    rvcVar.a(this, Long.valueOf(j));
                }
            } else {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = on6.M0(2131752280, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = on6.M0(2131752281, null);
                    alertDialog$Builder.j(on6.M0(2131752000, null), null);
                    showDialog(eeVar);
                    return;
                }
                if (!this.d0) {
                    Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator2 != null) {
                        vibrator2.vibrate(200L);
                    }
                    cm.C3(this.Y);
                    return;
                }
                cm.g3(dk1Var, 200L);
                ep7 s1 = ep7.s1(this.currentAccount);
                String str = this.b0;
                dk1 dk1Var2 = new dk1(this, (byte) 3);
                dk1 dk1Var3 = new dk1(this, (byte) 4);
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                long j2 = this.m0;
                tL_channels_updateUsername.channel = s1.h1(j2);
                tL_channels_updateUsername.username = str;
                s1.getConnectionsManager().sendRequest(tL_channels_updateUsername, new dm7(s1, j2, str, dk1Var2, this, tL_channels_updateUsername, dk1Var3), 64);
            }
            if (this.x0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new xn5(bundle), true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        fz5 fz5Var = this.w;
        if (fz5Var != null) {
            fz5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        kk1 kk1Var = this.c;
        if (kk1Var == null || !kk1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        kk1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.T);
        v18.f(this.currentAccount).b(this, v18.U);
        if (this.l0 == 1 && !this.f0 && this.g0 == null) {
            ep7 messagesController = getMessagesController();
            long j = this.m0;
            TLRPC.ChatFull N0 = messagesController.N0(j);
            if (N0 != null) {
                this.g0 = N0.exported_invite;
            }
            if (this.g0 == null) {
                this.f0 = true;
                TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
                tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-j);
                tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
                tL_messages_getExportedChatInvites.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getExportedChatInvites, new ek1(this, (byte) 3));
            }
        }
        fz5 fz5Var = this.w;
        if (fz5Var != null) {
            fz5Var.a = this;
            fz5Var.b = this;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.w0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.w0.intValue(), true);
            this.w0 = null;
        }
        v18.f(this.currentAccount).n(this, v18.T);
        v18.f(this.currentAccount).n(this, v18.U);
        fz5 fz5Var = this.w;
        if (fz5Var != null) {
            fz5Var.c();
        }
        cm.B2(getParentActivity(), this.classGuid);
        kk1 kk1Var = this.c;
        if (kk1Var != null) {
            kk1Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        kk1 kk1Var = this.c;
        if (kk1Var != null) {
            kk1Var.u();
        }
        fz5 fz5Var = this.w;
        if (fz5Var != null) {
            fz5Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        fz5 fz5Var = this.w;
        if (fz5Var != null) {
            fz5Var.j(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        kk1 kk1Var = this.c;
        if (kk1Var != null) {
            kk1Var.v();
        }
        cm.Y2(getParentActivity(), this.classGuid);
        fz5 fz5Var = this.w;
        if (fz5Var != null) {
            fz5Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            i0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            tm6 tm6Var = this.k0;
            if (tm6Var == null || tm6Var.getChildCount() <= 0 || !(this.k0.getChildAt(0) instanceof RadialProgressView)) {
                return;
            }
            ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(j6c.v0(null, j6c.b6, false));
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.l0 == 1) {
            return;
        }
        this.c.requestFocus();
        kk1 kk1Var = this.c;
        sz3 sz3Var = kk1Var.a;
        sz3Var.requestFocus();
        xz3 xz3Var = kk1Var.T;
        if (xz3Var != null) {
            ((d42) ((sud) xz3Var).b).v(sz3Var);
        } else {
            cm.H3(sz3Var);
        }
    }

    public final void p0(boolean z, boolean z2) {
        if (this.h == null) {
            return;
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        if (!z2) {
            ik1 ik1Var = this.h;
            if (z) {
                ik1Var.setAlpha(1.0f);
                this.h.setVisibility(4);
                this.r.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            }
            ik1Var.setAlpha(1.0f);
            this.h.setVisibility(0);
            this.r.setAlpha(0.0f);
            this.r.setVisibility(4);
            return;
        }
        this.n = new AnimatorSet();
        if (z) {
            this.r.setVisibility(0);
            AnimatorSet animatorSet2 = this.n;
            ik1 ik1Var2 = this.h;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ik1Var2, (Property<ik1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<jk1, Float>) property, 1.0f));
        } else {
            if (this.h.getVisibility() != 0) {
                this.h.setAlpha(0.0f);
            }
            this.h.setVisibility(0);
            AnimatorSet animatorSet3 = this.n;
            ik1 ik1Var3 = this.h;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(ik1Var3, (Property<ik1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<jk1, Float>) property2, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new a8((byte) 12, (Object) this, z));
        this.n.start();
    }

    public final void q0() {
        if (this.y0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(2131744356, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131744357, null);
        alertDialog$Builder.j(on6.M0(2131742731, null), null);
        alertDialog$Builder.g(on6.M0(2131744365, null), new wf1((Object) this, (byte) 2));
        this.y0 = alertDialog$Builder.o();
    }

    public final void r0() {
        if (getParentActivity() == null) {
            return;
        }
        ig6 ig6Var = new ig6(2, this.currentAccount, null, getParentActivity(), this);
        ig6Var.p2 = true;
        ig6Var.B2 = new dk1(this, (byte) 2);
        showDialog(ig6Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.l0 == 0) {
            fz5 fz5Var = this.w;
            if (fz5Var != null) {
                fz5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                kk1 kk1Var = this.c;
                if (kk1Var != null) {
                    kk1Var.setText(string);
                } else {
                    this.I = string;
                }
            }
        }
    }

    public final void s0(boolean z) {
        if (!z) {
            cm.r(this.z0);
        }
        c3b c3bVar = this.a;
        if (c3bVar != null) {
            c3bVar.b(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.l0 == 0) {
            fz5 fz5Var = this.w;
            if (fz5Var != null && (str = fz5Var.f) != null) {
                bundle.putString("path", str);
            }
            kk1 kk1Var = this.c;
            if (kk1Var != null) {
                String obj = kk1Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    public final void t0() {
        if (this.d == null) {
            return;
        }
        int i = 8;
        if (this.e0 || this.n0) {
            r3c r3cVar = this.W;
            int i2 = j6c.v6;
            r3cVar.setTag(Integer.valueOf(i2));
            m7c.X(this.W.getTextView(), i2, null);
            this.d.setVisibility(0);
            this.i0.setVisibility(8);
            this.P.setVisibility(8);
            this.Q.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z = this.M;
            r3c r3cVar2 = this.W;
            boolean z2 = this.e0;
            if (z) {
                r3cVar2.setText(on6.M0(z2 ? 2131748321 : 2131748318, null));
                this.Z.setText(this.e0 ? on6.M0(2131752369, null) : on6.M0(2131752351, null));
            } else {
                r3cVar2.setText(on6.M0(z2 ? 2131752291 : 2131752226, null));
                this.Z.setText(this.e0 ? on6.M0(2131752369, null) : on6.M0(2131752351, null));
            }
            this.R.setVisibility(this.e0 ? 8 : 0);
            this.S.setVisibility(this.e0 ? 0 : 8);
            this.Q.setPadding(0, 0, 0, this.e0 ? 0 : cm.M(7.0f));
            gh6 gh6Var = this.T;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.g0;
            gh6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            ah1 ah1Var = this.Y;
            if (!this.e0 && ah1Var.length() != 0) {
                i = 0;
            }
            ah1Var.setVisibility(i);
        } else {
            this.W.setText(on6.M0(2131752508, null));
            r3c r3cVar3 = this.W;
            int i3 = j6c.j7;
            r3cVar3.setTag(Integer.valueOf(i3));
            m7c.X(this.W.getTextView(), i3, null);
            this.Q.setVisibility(8);
            this.d.setVisibility(8);
            boolean z3 = this.h0;
            tm6 tm6Var = this.k0;
            if (z3) {
                tm6Var.setVisibility(0);
                this.P.setVisibility(8);
                this.i0.setVisibility(8);
            } else {
                tm6Var.setVisibility(8);
                this.P.setVisibility(0);
                this.i0.setVisibility(0);
            }
        }
        this.U.a(!this.e0);
        this.V.a(this.e0);
        this.x.clearFocus();
        cm.w1(this.x);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // ez5
    public final void a0() {
    }
}
